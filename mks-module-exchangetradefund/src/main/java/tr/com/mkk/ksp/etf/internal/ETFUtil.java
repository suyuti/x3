package tr.com.mkk.ksp.etf.internal;

import java.util.Date;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.ftp.FileUtil;
import tr.com.mkk.ksp.common.ftp.FtpParams;
import tr.com.mkk.ksp.common.ftp.FtpUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.exchangetradefund.orm.EtfBalance;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

public class ETFUtil implements KSPConstants, ErrorConstants, ETFConstants {

	/**
	 * Notification'a bildirim yapılacak...
	 * 
	 * @param spin
	 * @param orderIndex
	 * @param errorCode
	 * @param errorDescription
	 * @throws KSPException
	 */
	public static void call_NOTIFICATION_MAKE_NOTIFICATION(SP spin, String orderIndex, String errorCode, String errorDescription, boolean newTx)
			throws KSPException {
		SP spNotification = new SP();

		spNotification.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
		spNotification.putAll(spin);
		spNotification.put("ORDER_INDEX", orderIndex);
		spNotification.put("ERROR_CODE", errorCode);
		spNotification.put("ERROR_DETAILS", errorDescription);

		try {
			if (newTx)
				ServiceExecuter.executeInNewTx(spNotification);
			else
				ServiceExecuter.execute(spNotification);
		}
		catch (KSPException e1) {
			ExceptionHandler.throwException(e1);
		}
	}

	/*****************************************/
	/**
	 * Opsiyonel olarak göderilen alt hesaba göre güncel tarihten bir önceki
	 * güne ait kıymet türü borsa yatırım fonu olan ve üye kodu ihraccı olmayan
	 * tüm hesapların BALANCES tablosundaki bakiyelerini döner
	 * 
	 * @param subAccCodeOid
	 * @return SP
	 * @throws KSPException
	 */
	public static SP call_INSTRUCTION_GET_BALANCE_BY_SUBACCCODE_NOTIHRAC(String subAccCodeOidList, Date balanceDate) throws KSPException {
		SP spBal = new SP();
		spBal.setServiceName(MksServiceEnum.INSTRUCTION_GET_BALANCE_BY_SUBACCCODE);
		spBal.put("BALANCE_DATE", MKKDateTimeUtil.formatAsMKKDate(balanceDate));
		spBal.put("SEC_CLASS_CODE", BYF_SEC_CLASS_CODE);
		spBal.put("SUB_ACC_CODE_OID_LIST", subAccCodeOidList);
		spBal.put("NOTIHRAC", "1");

		return ServiceExecuter.execute(spBal);
	}

	/**
	 * Göderilen alt hesaba göre güncel tarihten bir önceki güne ait kıymet türü
	 * borsa yatırım fonu olan ve üye kodu ihraccı olmayan tüm hesapların
	 * OLD_BALANCES tablosundaki bakiyelerini döner
	 * 
	 * @param subAccCodeOid
	 * @param balanceDate
	 * @return SP
	 * @throws KSPException
	 */
	public static SP call_INSTRUCTION_GET_OLD_BALANCE_BY_SUBACCCODE_NOTIHRAC(String subAccCodeOid, Date balanceDate) throws KSPException {
		SP spBal = new SP();
		spBal.setServiceName(MksServiceEnum.INSTRUCTION_GET_OLD_BALANCE_BY_SUBACCCODE);
		spBal.put("BALANCE_DATE", MKKDateTimeUtil.formatAsMKKDate(balanceDate));
		spBal.put("SEC_CLASS_CODE", BYF_SEC_CLASS_CODE);
		spBal.put("SUB_ACC_CODE_OID", subAccCodeOid);
		spBal.put("NOTIHRAC", "1");

		return ServiceExecuter.execute(spBal);
	}
	/******************************************/

	/**
	 * Alt hesap kodundan alt hesap objid döner
	 * 
	 * @param subAccCode
	 * @return SP
	 * @throws KSPException
	 */
	public static String call_ACCOUNT_GET_SUBACCOUNT_FROM_CODE(String subAccCode) throws KSPException {
		SP spTemp = new SP();
		spTemp.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_CODE);
		spTemp.put("subAccCode", subAccCode);
		SP spSubAcc = ServiceExecuter.execute(spTemp);

		return spSubAcc.get("subAccOid").toString();
	}

	/**
	 * Hesap objidsi verilen üyenin objidsini döner
	 * 
	 * @param mbrIdOid
	 * @return SP
	 * @throws KSPException
	 */
	public static SP call_ACCOUNT_GET_MEMBER_BY_OID(String mbrIdOid) throws KSPException {
		SP spTemp = new SP();
		spTemp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
		spTemp.put("OID", mbrIdOid);
		return ServiceExecuter.execute(spTemp);
	}

	public static SP call_ACCOUNT_GET_ACCOUNT(String accOid) throws KSPException {
		SP spTemp = new SP();
		spTemp.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
		spTemp.put("OID", accOid);
		return ServiceExecuter.execute(spTemp);
	}

	/**
	 * pl_list obidsi verilen rehin kaydını döner.
	 * 
	 * @param plListOid
	 * @return String
	 * @throws KSPException
	 */
	public static SP call_COLLATERAL_GET_PL_LIST_BY_OID(String plListOid) throws KSPException {
		SP spTemp = new SP();
		spTemp.setServiceName(MksServiceEnum.MKK_RT_FIND_LIST_INFORMATION_BY_OID);
		spTemp.put("PL_LIST_OID", plListOid);
		return ServiceExecuter.execute(spTemp);
	}

	/**
	 * Hesaba ait brüt temettü tablosunda (SEC_GROSS_DIVIDEND) "ON" durum
	 * kodunda kayıt olup olmadığını döner
	 * 
	 * @param csdAccIdOid
	 * @return boolean
	 * @throws KSPException
	 */
	public static boolean call_RIGHTUSING_IS_GROSSDIVIDEND_EXISTS(String csdAccIdOid) throws KSPException {
		SP spTemp = new SP();
		spTemp.setServiceName(MksServiceEnum.SERVICE_HK_IS_GROSSDIVIDEND_EXISTS);
		spTemp.put("CSD_ACC_ID_OID", csdAccIdOid);
		SP spGrossDvd = ServiceExecuter.execute(spTemp);

		return spGrossDvd.get("EXISTS").toBoolean();
	}

	/**
	 * isinmic objidsi verilen isinmic kaydını döner.
	 * 
	 * @param isinMicOid
	 * @return SP
	 * @throws KSPException
	 */
	private static final SP call_SECURITIES_GET_DEFINED_ISIN_MIC_BY_ISIN_MIC_OID(String isinMicOid) throws KSPException {
		SP spTemp = new SP();
		spTemp.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
		spTemp.put("ISIN_MIC_OID", isinMicOid);
		return ServiceExecuter.execute(spTemp);
	}

	/**
	 * ek tanım objidsi verilen ek tanım kaydını döner
	 * 
	 * @param addDefCodeOid
	 * @return SP
	 * @throws KSPException
	 */
	private static final SP call_SECURITIES_GET_ADDITIONAL_DEF_BY_ADD_DEF_CODE_OID(String addDefCodeOid) throws KSPException {
		SP spTemp = new SP();
		spTemp.setServiceName(MksServiceEnum.SECURITIES_GET_ADDITIONAL_DEF);
		spTemp.put("ADD_DEF_OID", addDefCodeOid);
		return ServiceExecuter.execute(spTemp);
	}

	/**
	 * gk_list obidsi verilen genel_kurul kaydının rehin gönderen hesabını
	 * döner.
	 * 
	 * @param balanceDate
	 * @throws KSPException
	 */
	public static void createBF16NotifByFTP(Date balanceDate) throws KSPException {


		Session session = null;

		try {
			StringBuilder buff = new StringBuilder();
			session = HibernateUtil.getSession();

			Query<?> query = session.createQuery("select etfBal from EtfBalance etfBal " +
					"where etfBal.balanceDate = to_date(:balanceDate,'YYYYMMDD') ");

			query.setParameter("balanceDate", MKKDateTimeUtil.formatAsMKKDate(balanceDate));

			List list = query.list();


			String balDate;
			String mbrId;
			String isin;
			String addDefCode;
			String grossBalance;
			String netBalance;
			String textToBuffer;

			for (int i = 0; i < list.size(); i++) {
				EtfBalance etfBalance = (EtfBalance) list.get(i);

				balDate = MKKDateTimeUtil.formatAsMKKDate(etfBalance.getBalanceDate());
				mbrId = call_ACCOUNT_GET_MEMBER_BY_OID(etfBalance.getMbrIdOid()).getAsString("MBR_ID");
				isin = call_SECURITIES_GET_DEFINED_ISIN_MIC_BY_ISIN_MIC_OID(etfBalance.getIsinMicOid()).getAsString("ISIN");
				addDefCode = call_SECURITIES_GET_ADDITIONAL_DEF_BY_ADD_DEF_CODE_OID(etfBalance.getAddDefCodeOid()).getAsString("ADD_DEF_CODE");
				grossBalance = etfBalance.getGrossBalance().toString();
				netBalance = etfBalance.getNetBalance().toString();

				textToBuffer = balDate + "," + mbrId + "," + isin + "," + addDefCode + "," + grossBalance + "," + netBalance;
				buff.append(textToBuffer + "\r\n");

			}

			if (list.size() > 0) {
				String fileName = BF16_FILE_NAME + new MKKDateTime(true).toDateString() + BYF_CSV_EXTENSION;
				String fileText = "" + buff.toString();
				
                FileUtil.writeTextToFile(fileName, fileText, null);
				FtpUtil.copyTempFileToFTP(FtpParams.FTP_HOST_TAKASBANK_SITE_BYF_BF16_PTH, fileName);
			}
			else {
				MkkLogger.log(MkkLevel.INFO, "FTP'ye atma işlemi yapılmadı.ETF_BALANCES tablosunda hiç kayıt yok.");
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	public static void createBF17NotifByFTP(Date opDate) throws KSPException {
		

		Session session = null;

		try {

			StringBuilder buff = new StringBuilder();
			session = HibernateUtil.getSession();
			MkkLogger.log(MkkLevel.INFO, "ETF_DIVIDENT_BALANCES kayıtları çekiliyor.");

			Query<?> query = session
					.createQuery("select distinct divBal.mbrId, divBal.mbrAccNo, divBal.senderMbrId, divBal.senderAccNo, divBal.opType " +
							"from EtfDividentBalance divBal " +
							"where divBal.opDate = to_date(:balanceDate,'YYYYMMDD') ");

			query.setParameter("balanceDate", MKKDateTimeUtil.formatAsMKKDate(opDate));

			List list = query.list();

			MkkLogger.log(MkkLevel.INFO, "ETF_DIVIDENT_BALANCES kayıtları çekildi. Toplam: " + list.size() + " kayıt.");

			String mbrId;
			String accNo;
			String senderMbrId;
			String senderAccNo;
			String opType;
			String textToBuffer;
			String balDate = MKKDateTimeUtil.addDays(-1).toString();
			for (int i = 0; i < list.size(); i++) {

				Object[] divBalObject = (Object[]) list.get(i);
				MkkLogger.log(MkkLevel.INFO, i + ". kayıt çekiliyor.");

				mbrId = divBalObject[0].toString();
				accNo = divBalObject[1].toString();
				if (divBalObject[2] != null)
					senderMbrId = divBalObject[2].toString();
				else
					senderMbrId = "";
				if (divBalObject[3] != null)
					senderAccNo = divBalObject[3].toString();
				else
					senderAccNo = "";
				opType = divBalObject[4].toString();

				textToBuffer = balDate + "," + mbrId + "," + accNo + "," + senderMbrId + "," + senderAccNo + "," + opType;
				MkkLogger.log(MkkLevel.INFO, i + "Dosyaya atılan kayıt: " + textToBuffer);
				buff.append(textToBuffer + "\r\n");

			}

			if (list.size() > 0) {
				String fileName = BF17_FILENAME + new MKKDateTime(true).toDateString() + BYF_CSV_EXTENSION;
				String fileText = "" + buff.toString();

				FileUtil.writeTextToFile(fileName, fileText, null);
				FtpUtil.copyTempFileToFTP(FtpParams.FTP_HOST_TAKASBANK_SITE_BYF_BF17_PATH, fileName);

			} else {
				MkkLogger.log(MkkLevel.INFO, "FTP'ye atma işlemi yapılmadı.ETF_DIV_BALANCES tablosunda hiç kayıt yok.");
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}
}
