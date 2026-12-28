/*
 * Created on 08.Eyl.2005
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.instruction;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FULL_PATH;

import java.io.FileOutputStream;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.NativeQuery;

import tr.com.mkk.dao.util.HibernateUtil;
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
import tr.com.mkk.ksp.core.conf.ConfigurationFacade;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.instruction.internal.InstructionUtil;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Instruction)
public class TM60 {
	private static final String TM60_FILE_EXTENSION = ".csv";
	
	public TM60() {
		// Do nothing 
	}
	
	@MksService(serviceName = MksServiceEnum.MKK_INST_PROCESS_TM60)
	public SP processTM60batch(SP spIn) throws KSPException {
		SP spOut = new SP();
		try {
			SP csvSp = new SP();
			csvSp.setServiceName(MksServiceEnum.MKK_INST_CREATE_TM60CSV);
			SP csvSpOut = ServiceExecuter.executeInNewTx(csvSp);

			spIn.put(KSPConstants.JOB_QUERY_SIZE, csvSp.getIntOrZero(KSPConstants.JOB_QUERY_SIZE));

			String fromFilePathWithName = csvSpOut.getAsString(PARAM_KEY_FULL_PATH);
			String fileName = MKKDateTimeUtil.formatAsMKKDateWithHour() + TM60_FILE_EXTENSION;
			
			FtpUtil.copyFileToFTP(FtpParams.FTP_HOST_TAKASBANK_SITE, fromFilePathWithName, fileName, false);

			spOut.put("RETURN", "OK");
			InstructionUtil.call_NOTIFICATION(spIn, "1", ErrorConstants._0000_errorCode, KSPConstants.METIN_BASARILI, false);

		}
		catch (Exception e) {
			InstructionUtil.call_NOTIFICATION(spIn, "1", new KSPException(e).getCode(), new KSPException(e).getMessage(), false);
			ExceptionHandler.throwException(e);
		}
		return spOut;
	}

	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.MKK_INST_CREATE_TM60CSV)
	public SP createCsvFiles(SP spin) throws KSPException {
		String date = new MKKDateTime(true).toDateString();
		String time = new MKKDateTime(false).toTimeString();
		String zipFileDestination = "";
		SP spout = new SP();
		int countRecord = 0;
		String sqlStr = generateSQLString();
			
		String fileUniqueName = MKKDateTimeUtil.formatAsMKKDateWithHour();
		String tempDir = ConfigurationFacade.getInstance().getProperty("tempFileDir");
		zipFileDestination = tempDir + "TM60_" + fileUniqueName + TM60_FILE_EXTENSION;
		
		try (FileOutputStream fos = new FileOutputStream(zipFileDestination)) {
			Session session = HibernateUtil.getSession();
			NativeQuery<Object[]> query = session.createNativeQuery(sqlStr);

			query.setParameter("balDate", date);
			query.setParameter("balTime", time.substring(0, 2));

			List<Object[]> list = query.getResultList();
			
			String exchCode = null;
			String groupCode = null;
			String str = null;
			BigDecimal totalAmount = new BigDecimal(0);
			StringBuilder csvStr = new StringBuilder();
					
			for (Object[] listItem : list) {
				
				if (!StringUtils.equals(exchCode, Tools.defaultEmptyIfNull(listItem[0])) || !StringUtils.equals(groupCode, Tools.defaultEmptyIfNull(listItem[1]))) {
					str = exchCode + "," + groupCode + ",TOPLAM," + totalAmount + "\n" + Tools.defaultEmptyIfNull(listItem[0]);
					totalAmount = new BigDecimal(0);
				}
				else {
					str = Tools.defaultEmptyIfNull(listItem[0]);
				}

				csvStr.append(str);

				for (int j = 1; j < 4; j++)
					csvStr.append("," + Tools.defaultEmptyIfNull(listItem[j]));

				csvStr.append("\n");

				totalAmount = totalAmount.add(new BigDecimal(Tools.defaultEmptyIfNull(listItem[3])));
				exchCode = Tools.defaultEmptyIfNull(listItem[0]);
				groupCode = Tools.defaultEmptyIfNull(listItem[1]);

			} 
			
			countRecord = list.size();

			str = exchCode + "," + groupCode + ",TOPLAM," + totalAmount + "\r"+ "\n";		
			csvStr.append(str);

			byte[] csvStringByteList = csvStr.toString().getBytes(StandardCharsets.UTF_8);
			fos.write(csvStringByteList);
			fos.flush();
		
			session.flush();
			
			MkkLogger.log(MkkLevel.INFO, "TM60 CSV olusturuldu. Toplam kayit sayisi : " + countRecord);

			spout.put(PARAM_KEY_FULL_PATH, zipFileDestination);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);

		}
		finally {
			spin.put(KSPConstants.JOB_QUERY_SIZE, countRecord);
		}

		return spout;
	}

	public static String generateSQLString() {
		
		StringBuilder stringQuery = new StringBuilder();
		stringQuery.append("SELECT bal.exch_code borsa_kodu, bal.group_code takas_grup_kodu, bal.mbr_id uye_kodu, bal.mbr_id_oid, SUM(bal.balance) bakiye " );
		stringQuery.append(" FROM MBR_ISIN_BALANCES bal                                                                                                   " );
		stringQuery.append("WHERE bal.BALANCE_DATE = TO_DATE(:balDate ,'yyyymmdd')                                                                        " );
		stringQuery.append("  AND bal.BALANCE_TIME = :balTime                                                                                             " );
	    stringQuery.append("GROUP BY bal.exch_code, bal.group_code, bal.mbr_id, bal.mbr_id_oid                                                            " );
		stringQuery.append("ORDER BY bal.exch_code, bal.group_code, bal.mbr_id                                                                            " );

		return stringQuery.toString();
	}
}