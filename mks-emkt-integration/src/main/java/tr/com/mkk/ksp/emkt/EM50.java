package tr.com.mkk.ksp.emkt;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.BigDecimalFormatter;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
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
import tr.com.mkk.ksp.core.model.ErrorCodeModel;
import tr.com.mkk.ksp.emkt.internal.EmktUtil;
import tr.com.mkk.ksp.emkt.orm.GunlukBakiyeDagilim;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.MksEmktIntegration)
public class EM50 {
	private static final String EXTENSION = ".txt";

	/**
	 * <b>Servis adi: </b>EM50_BATCH_PROCESS <br>
	 * <b>Amac: </b>EM50 DIBS Günlük Bakiye Dağılımı Alma Batchi <br>
	 * <b>Spec: </b> https://confluence.mkk.com.tr/pages/viewpage.action?pageId=43417680 <br>
	 * <b>Input: </b> <br>
	 * <b>Output:</b>
	 * </ul>
	 * 
	 * @param spIn ...
	 * @return ...
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.EM50_BATCH_PROCESS)
	public SP process(SP spIn) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			String fileName = new MKKDateTime(true).toDateString() + "EmktMenkulKiymetDagilimi";
			List<HashMap<String, Object>> dataList = getData(fileName + EXTENSION);
			spIn.put(KSPConstants.JOB_QUERY_SIZE, dataList.size());

			Query<GunlukBakiyeDagilim> query = session.createQuery("select gb from GunlukBakiyeDagilim gb where gb.isin =:isin and trunc(gb.processDate) = :today");
			Query<GunlukBakiyeDagilim> queryII = session.createQuery("select gb from GunlukBakiyeDagilim gb where gb.isin =:isin and trunc(gb.processDate) = :today and gb.errorCodeOid = '0000' ");

			HashMap<String, Object> dataMap;
			String processDate = "";
			String isin = "";
			Date today = new MKKDateTime(true).getTime();
			BigDecimal totalNomAmount;
			BigDecimal totalTryAmount; 
			BigDecimal tcmbNomAmount;
			BigDecimal tcmbTryAmount;
			BigDecimal mkkNomAmount;
			BigDecimal mkkTryAmount; 
			BigDecimal banksNomAmount;
			BigDecimal banksTryAmount;
			String em013ErrorCodeOid = new ErrorCodeModel().findByErrorCode(ErrorConstants.EM013_errorCode).getObjid();
			String em014ErrorCodeOid = new ErrorCodeModel().findByErrorCode(ErrorConstants.EM014_errorCode).getObjid();
			
			SP isinSP;
			SP notifSP;
			GunlukBakiyeDagilim gbd = null;
			for (int i = 0; i < dataList.size(); i++) {
				dataMap = dataList.get(i);

				processDate = String.valueOf(dataMap.get("PROCESS_DATE"));
				isin = String.valueOf(dataMap.get("ISIN"));
				totalNomAmount = (BigDecimal) dataMap.get("TOTAL_NOM_AMOUNT");
				totalTryAmount = (BigDecimal) dataMap.get("TOTAL_TRY_AMOUNT");
				tcmbNomAmount = (BigDecimal) dataMap.get("TCMB_NOM_AMOUNT");
				tcmbTryAmount = (BigDecimal) dataMap.get("TCMB_TRY_AMOUNT");
				mkkNomAmount = (BigDecimal) dataMap.get("MKK_NOM_AMOUNT");
				mkkTryAmount = (BigDecimal) dataMap.get("MKK_TRY_AMOUNT");
				banksNomAmount = (BigDecimal) dataMap.get("BANKS_NOM_AMOUNT");
				banksTryAmount = (BigDecimal) dataMap.get("BANKS_TRY_AMOUNT");

				isinSP = new SP();
				isinSP.setServiceName(MksServiceEnum.SECURITIES_GET_ISIN);
				isinSP.put("ISIN", isin);
				isinSP = ServiceExecuter.execute(isinSP);

				String errorCodeOid = isinSP.existsKey("ISIN_OID") ? ErrorConstants._0000_errorCode : em013ErrorCodeOid;

				query.setParameter("isin", isin);
				query.setParameter("today", today);
				
				queryII.setParameter("isin", isin);
				queryII.setParameter("today", today);
				
				boolean isRecordExist = !query.list().isEmpty();
				boolean isRecordInserted = false;
				
				if ((isRecordExist && queryII.list().isEmpty()) || !isRecordExist) {
					gbd = new GunlukBakiyeDagilim();
					gbd.setBanksNomAmount(banksNomAmount);
					gbd.setBanksTryAmount(banksTryAmount);
					gbd.setErrorCodeOid(errorCodeOid);
					gbd.setIsin(isin);
					gbd.setMkkNomAmount(mkkNomAmount);
					gbd.setMkkTryAmount(mkkTryAmount);
					gbd.setProcessDate(MKKDateTimeUtil.parseMKKDateFormattedString(processDate));
					gbd.setProcessed("N");
					gbd.setTcmbNomAmount(tcmbNomAmount);
					gbd.setTcmbTryAmount(tcmbTryAmount);
					gbd.setTotalNomAmount(totalNomAmount);
					gbd.setTotalTryAmount(totalTryAmount);
					session.save(gbd);
					session.flush();
					isRecordInserted = true;
				}

				if (!errorCodeOid.equals(ErrorConstants._0000_errorCode)) {
					notifSP = new SP();
					notifSP.putAll(spIn);
					notifSP.remove("MSG_FUNCTION_OID");
					notifSP.put("ISIN", isin);
					EmktUtil.makeNotification(notifSP, ErrorConstants._0000_errorCode, "1", notifSP.getAsString("MESSAGE_OID"), KSPConstants.MKK_CODE,
							"DIBS_TCMB_ISIN_ERROR", KSPConstants.EMKT, "", true);
				}

				if (totalNomAmount.compareTo(tcmbNomAmount.add(mkkNomAmount).add(banksNomAmount)) != 0) {
					notifSP = new SP();
					notifSP.putAll(spIn);
					notifSP.remove("MSG_FUNCTION_OID");
					notifSP.put("ISIN", isin);
					notifSP.put("MKK_NOM", mkkNomAmount);
					notifSP.put("TCMB_NOM", tcmbNomAmount);
					notifSP.put("BANKS_NOM", banksNomAmount);
					notifSP.put("TOTAL_NOM", totalNomAmount);
					if (isRecordInserted) {
						gbd.setErrorCodeOid(em014ErrorCodeOid);
						session.update(gbd);
						session.flush();
					}
					
					EmktUtil.makeNotification(notifSP, ErrorConstants._0000_errorCode, "1", notifSP.getAsString("MESSAGE_OID"), KSPConstants.MKK_CODE,
							"DIBS_TCMB_BALANCE_ERROR", KSPConstants.EMKT, "", true);
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return new SP();
	}

	private static List<HashMap<String, Object>> getData(String fileName) throws IOException, KSPException {
		List<HashMap<String, Object>> dataList = new ArrayList<>();
		
		File file;
		try {
			file = FtpUtil.getUniqueFileFromFTP(FtpParams.EM50_BATCH, fileName, null);
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "Error occured while getting data from FTP. Filename [ " + fileName + " ] , errorMessage:" + e.getMessage());
			throw new KSPException(ErrorConstants.X007_errorCode);
		}
		
		try (BufferedReader in = new BufferedReader(new InputStreamReader(new FileInputStream(file), StandardCharsets.UTF_8))) {
			String str;
			String[] data;
			HashMap<String, Object> dataMap;
			while ((str = in.readLine()) != null) {
				data = str.split("\\|");
				dataMap = new HashMap<>();
				dataMap.put("PROCESS_DATE", data[0]);
				dataMap.put("ISIN", data[1]);
				if ((data[1]).equals("TOPLAM"))
					continue;
				
				dataMap.put("TOTAL_NOM_AMOUNT", new BigDecimal(BigDecimalFormatter.getBigDecimalCompatibleString(data[2], BigDecimalFormatter.US_LOCALE)));
				dataMap.put("TOTAL_TRY_AMOUNT", new BigDecimal(BigDecimalFormatter.getBigDecimalCompatibleString(data[3], BigDecimalFormatter.US_LOCALE)));
				dataMap.put("TCMB_NOM_AMOUNT",  new BigDecimal(BigDecimalFormatter.getBigDecimalCompatibleString(data[4], BigDecimalFormatter.US_LOCALE)));
				dataMap.put("TCMB_TRY_AMOUNT",  new BigDecimal(BigDecimalFormatter.getBigDecimalCompatibleString(data[5], BigDecimalFormatter.US_LOCALE)));
				dataMap.put("MKK_NOM_AMOUNT",   new BigDecimal(BigDecimalFormatter.getBigDecimalCompatibleString(data[6], BigDecimalFormatter.US_LOCALE)));
				dataMap.put("MKK_TRY_AMOUNT",   new BigDecimal(BigDecimalFormatter.getBigDecimalCompatibleString(data[7], BigDecimalFormatter.US_LOCALE)));
				dataMap.put("BANKS_NOM_AMOUNT", new BigDecimal(BigDecimalFormatter.getBigDecimalCompatibleString(data[8], BigDecimalFormatter.US_LOCALE)));
				dataMap.put("BANKS_TRY_AMOUNT", new BigDecimal(BigDecimalFormatter.getBigDecimalCompatibleString(data[9], BigDecimalFormatter.US_LOCALE)));
				dataList.add(dataMap);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return dataList;
	}
}