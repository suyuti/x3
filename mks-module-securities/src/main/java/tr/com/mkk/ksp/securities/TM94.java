package tr.com.mkk.ksp.securities;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISINLIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKS_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SUCCESSISINLIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TVS_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_UNDEFINED_ISINS;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.exception.DaoException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.BigDecimalFormatter;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.ftp.FtpParams;
import tr.com.mkk.ksp.common.ftp.FtpUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.instruction.orm.Balance;
import tr.com.mkk.ksp.securities.internal.SecuritiesUtil;
import tr.com.mkk.ksp.securities.orm.Isin;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Securities)
public class TM94 {

	/**
	 * <b>Servis adi: </b>SECURITIES_TM94_BATCH <br>
	 * <b>Amac: </b> <br>
	 * <b>Spect: </b> <br>
	 * <b>Input: </b> <br>
	 * <b>Output:</b>-
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.SECURITIES_TM94_BATCH)
	public SP process(SP spIn) throws KSPException {
		SP notifSp = new SP();		
		int orderSum = 0;
		try {
			
			String fileName = new MKKDateTime(true).toDateString() + ".csv";
			File file = FtpUtil.getUniqueFileFromFTP(FtpParams.SECURITIES_TM94_PATH_STARTING, fileName, null);
			Map<String, String> tvsIsins = getTvsIsins(file);
			Session  session = HibernateUtil.getSession();
			StringBuilder sqlBuilder = new StringBuilder();
			sqlBuilder.append("    select                                       ");
			sqlBuilder.append("             isin                                ");
			sqlBuilder.append("      from                                       ");
			sqlBuilder.append("             Isin isin,                          ");
			sqlBuilder.append("             Member mbr                          ");
			sqlBuilder.append("     where                                       ");
			sqlBuilder.append("             isin.mbrIdOid = mbr.objid           ");
			sqlBuilder.append("       and   isin.detClassCode= :detClassCode    ");
			sqlBuilder.append("       and   mbr.mbrId not like :mbrId           ");
			sqlBuilder.append("  order by   isin.isin                           ");
			
			Query<Isin> query = session.createQuery(sqlBuilder.toString());
			query.setParameter("detClassCode", "F19");
			query.setParameter("mbrId", "%TEST%");
			spIn.put("MSG_FROM", spIn.get("SENDER"));
			notifSp.putAll(spIn);
			
			int index = 0;
			int successsIndex = 0;
			List<Isin> isinList = query.list();
			for(Isin isin : isinList) {
				
				orderSum++;
				MkkLogger.log(MkkLevel.INFO, "TM94 calculating for ISIN[" + isin.getIsin() + "]");
				BigDecimal amount = isin.getCapital().divide(isin.getRegValue(), RoundingMode.UP).setScale(3);
				MkkLogger.log(MkkLevel.INFO, "TM94 Capital[" + isin.getCapital() + "],RegValue[" + isin.getRegValue() + "], AMOUNT[" + amount + "]");				
				
				
				SP spBalance = new SP();
				spBalance.setServiceName(MksServiceEnum.SECURITIES_TM94_GET_BALANCE);
				spBalance.put("ISIN", isin.getIsin());
				SP spAccount = ServiceExecuter.execute(spBalance);
				List<Balance> list =  (List<Balance>) spAccount.getAsObject("BALANCE_LIST");
				
				for (int i = 0; i < list.size(); i++) {
					Balance bl = list.get(i);
					amount = amount.subtract(bl.getBalance());
				}

				BigDecimal tvsAmount = new BigDecimal(0).setScale(3);
				if (tvsIsins.containsKey(isin.getIsin())) {
					tvsAmount = new BigDecimal(	BigDecimalFormatter.getInstance().getBigDecimalCompatibleStringFromUSLocale( tvsIsins.get(isin.getIsin())));
					tvsIsins.remove(isin.getIsin());
				}
				
				MkkLogger.log(MkkLevel.INFO, "TM94 AMOUNT[" + amount + "] == [" + tvsAmount + "] TVS_AMOUNT");
				if (amount.compareTo(tvsAmount) != 0) {
					notifSp.put(PARAM_KEY_ISINLIST, index, PARAM_KEY_ISIN, isin.getIsin());
					notifSp.put(PARAM_KEY_ISINLIST, index, PARAM_KEY_MKS_AMOUNT, amount);
					notifSp.put(PARAM_KEY_ISINLIST, index++, PARAM_KEY_TVS_AMOUNT, tvsAmount);
				}
				else {
					notifSp.put(PARAM_KEY_SUCCESSISINLIST, successsIndex, PARAM_KEY_ISIN, isin.getIsin());
					notifSp.put(PARAM_KEY_SUCCESSISINLIST, successsIndex, PARAM_KEY_MKS_AMOUNT, amount);
					notifSp.put(PARAM_KEY_SUCCESSISINLIST, successsIndex++, PARAM_KEY_TVS_AMOUNT, tvsAmount);
				}
				
			}

			int undefindedIsins = 0;
			if (tvsIsins.size() > 0) {
				for (Map.Entry<String, String> entry : tvsIsins.entrySet()) {
					String isin = entry.getKey();
					notifSp.put(PARAM_KEY_UNDEFINED_ISINS, undefindedIsins, PARAM_KEY_ISIN, isin);
					notifSp.put(PARAM_KEY_UNDEFINED_ISINS, undefindedIsins++, PARAM_KEY_AMOUNT, entry.getValue());
				}
			}
			notifSp.put("DATE", new MKKDateTime(true).toDateString());
			SecuritiesUtil.call_NOTIFICATION(notifSp, String.valueOf(index), ErrorConstants._0000_errorCode, "İşlem başarılı olarak gerçekleştirilmiştir.");
			if (!file.delete())
				MkkLogger.log(MkkLevel.INFO, "File could not be deleted.");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			spIn.put(KSPConstants.JOB_QUERY_SIZE, orderSum);
		}
		
		return notifSp;
	}

	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.SECURITIES_TM94_GET_BALANCE)
	public SP getBalance(SP spin) throws KSPException, DaoException{
		
		Session session = HibernateUtil.getSession();
		try {
			String isin =  spin.getAsString("ISIN");	
			
			StringBuilder balanceSqlBuilder = new StringBuilder();
			balanceSqlBuilder.append("    select                                                     ");
			balanceSqlBuilder.append("              bl                                               ");
			balanceSqlBuilder.append("      from                                                     ");
			balanceSqlBuilder.append("              Balance  bl, AccsInMbr aim, IsinsMic im          ");
			balanceSqlBuilder.append("     where                                                     ");
			balanceSqlBuilder.append("              bl.isLast = 'E'                                  ");
		    balanceSqlBuilder.append("       and    aim.account.objid = bl.accountOid                ");
		    balanceSqlBuilder.append("       and    aim.mbrAccNo = :mbrAccNo                         ");
		    balanceSqlBuilder.append("       and    im.objid = bl.isinMicOid                         ");
		    balanceSqlBuilder.append("       and    im.isin.isin = :isin                             ");
		    balanceSqlBuilder.append("       and    im.isin.mbrIdOid = aim.memberByMbrIdOid.objid    ");
					
			Query<Balance> query2 = session.createQuery(balanceSqlBuilder.toString());
			query2.setParameter("isin", isin);
			query2.setParameter("mbrAccNo", "IHRACSAT");
			
			spin.putObject("BALANCE_LIST", query2.list());
			
			return spin;
			
		}catch(KSPException e){
			ExceptionHandler.throwException(e);
		}
		
		return null;
	}
	
	private static Map<String, String> getTvsIsins(File file) throws KSPException {
		
		Map<String, String> isinMap = new HashMap<>();
		try (BufferedReader in = new BufferedReader(new InputStreamReader(new FileInputStream(file), KSPConstants.ENCODING_UTF8))) {
			String str = null;
			while ((str = in.readLine()) != null) {
				String[] row = str.split(",");
				String isin = row[1]; 
				String amount = row[2]; 
				isinMap.put(isin, amount);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return isinMap;
	}
}