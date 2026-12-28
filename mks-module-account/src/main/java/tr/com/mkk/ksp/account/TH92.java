package tr.com.mkk.ksp.account;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.internal.AccountConstants;
import tr.com.mkk.ksp.account.internal.AccountUtil;
import tr.com.mkk.ksp.account.orm.AccStatNotif;
import tr.com.mkk.ksp.account.orm.Investor;
import tr.com.mkk.ksp.common.MessageDetailUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.csv.CsvReader;
import tr.com.mkk.ksp.common.csv.CsvUtil;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * TH92 SİCİL BİRLEŞTİRME
 * 
 * @author okayan
 */
@Component(name = MksComponent.Account)
public class TH92 implements KSPConstants, ErrorConstants {

	/**
	 * Verilen süre içinde yatırımcının Hesap Durumu Gönderim Listesinde kayıdı olup olmadığı bilgisini verir
	 * 
	 * @param session hibernate session
	 * @param regNoOid yatırımcı sicil oid
	 * @param duration süre( gün )
	 * @return Hesap Durumu Gönderim Listesinde kaydı varsa <code>true</code> ; aksi taktirde <code>false</code>
	 * @throws KSPException
	 */
	public static boolean hasAccStatNotifRecord(String regNoOid, int duration) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select accStat from AccStatNotif as accStat " +
					"where accStat.investor.objid = :regNoOid and " +
					"trunc(accStat.accStatDate) >= to_date(:duration, 'YYYYMMDD')");
			query.setParameter("regNoOid", regNoOid);
			MKKDateTime date = MKKDateTimeUtil.addDays(-duration);
			query.setParameter("duration", date.toString());
			List list = query.list();
			if (list.size() > 0) {
				return true;
			}
			else {
				return false;
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return false;
	}

	/**
	 * CREATE_ACC_STAT_NOTIF_LIST
	 * 
	 * @param spBag girdi parametrelerini tutan HashMap nesnesi
	 * @return çıktı parametrelerini tutan HashMap nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_CREATE_ACC_STAT_NOTIF_LIST)
	public SP createAccStatList(SP spin) throws KSPException {
		Session session = null;
		String seqNo = "";
		String msgOID = "";
		String sendRef = "";
		String sendMember = "";
		String purpose = "";
		try {
			String regNo = spin.get("REG_NO").toString();
			String accStatDate = spin.getAsString("ACC_STAT_DATE");
			msgOID = spin.getAsString("MESSAGE_OID");
			sendRef = spin.getAsString("SENDER_REFERENCE");
			sendMember = spin.getAsString("SENDER_MEMBER");
			purpose = spin.getAsString("PURPOSE");
			seqNo = (spin.existsKey("ORDER_INDEX")) ? spin.getAsString("ORDER_INDEX") : "1";

			session = HibernateUtil.getSession();

			Investor inv = AccountUtil.getInvestorByRegNo(regNo);
			if (null == inv) {
				throw new KSPException(Y017_errorCode, "Yatırımcı sicil numarası tanımlı olmalıdır");
			}

			int duration = AccountConstants.ACC_STAT_NOTIF_DURATION;
			try {
				duration = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode(AccountConstants.ACCOUNT_TH92_ACC_STAT_NOTIF_DURATION).getKeyValue());
			}
			catch (Exception e) {
				MkkLogger.log(MkkLevel.WARN, "createAccStatList >> error but ignored: " + e.getMessage());
			}

			if (hasAccStatNotifRecord(inv.getObjid(), duration)) {
				throw new KSPException(TM464_errorCode,
						"HESAP DURUMU GÖNDERİM Listesinde son 90 gün içerisinde yaratılmış gönderi kaydı olmamalıdır");
			}

			AccStatNotif accStatNotif = new AccStatNotif();
			accStatNotif.setInvestor(inv);
			accStatNotif.setAccStatDate(accStatDate);
			accStatNotif.setPrintStat(KSPConstants.HAYIR);
			accStatNotif.setAccessStat(KSPConstants.HAYIR);
			session.save(accStatNotif);

			if (spin.existsKey("FROM_CSV")) {
				String csvRow = spin.getAsString("CSV_ROW");
				MessageDetailUtil.createMessageDetailWithNewTrx(msgOID, seqNo, csvRow, null);
			}
			AccountUtil.makeNotification(_0000_errorCode, seqNo, msgOID, purpose, sendRef, sendMember, spin, false);
			session.flush();
			return new SP();
		}
		catch (KSPException e) {
			if (spin.existsKey("FROM_CSV")) {
				String csvRow = spin.getAsString("CSV_ROW");
				MessageDetailUtil.createMessageDetailWithNewTrx(msgOID, seqNo, csvRow, e);
				AccountUtil.makeNotification(e.getCode(), seqNo, msgOID, purpose, sendRef, sendMember, spin, true);
			}
			ExceptionHandler.throwException(e);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return null;
	}

	/**
	 * CREATE_ACC_STAT_NOTIF_LIST_CSV
	 * 
	 * @param spBag girdi parametrelerini tutan HashMap nesnesi
	 * @return çıktı parametrelerini tutan HashMap nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_CREATE_ACC_STAT_NOTIF_LIST_CSV)
	public SP createAccStatListCSV(SP spin) throws KSPException {
		SP spout = new SP();
		String msgOID = spin.getAsString("MESSAGE_OID");
		String messageId = spin.getAsString("MESSAGE_ID");
		String sendRef = spin.getAsString("SENDER_REFERENCE");
		String sendMember = spin.getAsString("SENDER_MEMBER");
		String purpose = spin.getAsString("PURPOSE");
		String csvString = spin.getAsString("CSV");
		String sender = spin.getAsString("SENDER");
		String type = spin.getAsString("TYPE");
		String receiver = spin.getAsString("RECEIVER");
		String senderType = spin.getAsString("SENDER_TYPE");
		CsvReader csv = CsvReader.parse(csvString);
		int csvRowCount = CsvUtil.getCsvRowCount(csvString);

		AccountUtil.call_ACCESS_CONTROL_UPDATE_MESSAGE_ORDER_COUNT(msgOID, String.valueOf(csvRowCount));

		SP spService = new SP();
		spService.put("MESSAGE_OID", msgOID);
		spService.put("MESSAGE_ID", messageId);
		spService.put("SENDER", sender);
		spService.put("RECEIVER", receiver);
		spService.put("PURPOSE", purpose);
		spService.put("TYPE", type);
		spService.put("SENDER_TYPE", senderType);
		spService.put("SENDER_REFERENCE", sendRef);
		spService.put("SENDER_MEMBER", sendMember);
		try {
			while (csv.readRecord()) {
				String seqNo = csv.get(0);
				String regNo = csv.get(1);
				String accStatDate = csv.get(2);
				spService.put("CSV_ROW", csv.getRawRecord());
				spService.put("ORDER_INDEX", seqNo);
				spService.put("REG_NO", regNo);
				spService.put("ACC_STAT_DATE", accStatDate);
				spService.put("FROM_CSV", "true");
				spService.setServiceName(MksServiceEnum.ACCOUNT_CREATE_ACC_STAT_NOTIF_LIST);

				ServiceExecuter.executeInQueue(spService, JMSConstants.WEBLOGIC_JMS_ACCOUNT_QUEUE);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			if (csv != null) {
				csv.close();
			}
		}
		csv = null;
		return spout;
	}

}