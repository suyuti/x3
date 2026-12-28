/*
 * Created on 13.Mar.2006
 *
 * Window - Preferences - Java - Code Style - Code Templates
 */
package tr.com.mkk.ksp.rightusing;

import java.util.HashSet;
import java.util.List;

import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.csv.CsvReader;
import tr.com.mkk.ksp.common.csv.CsvUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.rightusing.internal.RightUsingConstants;
import tr.com.mkk.ksp.rightusing.internal.RightUsingUtil;
import tr.com.mkk.ksp.rightusing.orm.GrossDividend;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * @author okayan
 *
 *         Window - Preferences - Java - Code Style - Code Templates
 */
@Component(name = MksComponent.RightUsing)
public class HK56 implements ErrorConstants, KSPConstants {

	public static final int ADDRESS_LENGTH_MIN = 10;
	public static final int ADDRESS_LENGTH_MAX = 250;

	public static void getGrossDividendRequestValidator(SP inSp) throws KSPException {
	}

	public static void saveGrossDividendRequestValidator(SP inSp) throws KSPException {
	}

	/**
	 * SERVICE_HK56_GET_GROSS_DIVIDEND_REQUEST
	 * 
	 * @param spBag girdi parametrelerini tutan HashMap nesnesi
	 * @return çıktı parametrelerini tutan HashMap nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SERVICE_HK56_GET_GROSS_DIVIDEND_REQUEST, validatorMethod = "getGrossDividendRequestValidator")
	public SP getGrossDividendRequest(SP spin) throws KSPException {
		Session session = null;
		SP sp = new SP();
		try {
			String mbrId = spin.existsKey("MBR_ID") ? spin.getAsString("MBR_ID") : "";
			String accNo = spin.existsKey("ACC_NO") ? spin.getAsString("ACC_NO") : "";
			String accOid = spin.existsKey("ACC_OID") ? spin.getAsString("ACC_OID") : null;
			String opStat = spin.existsKey("OP_STAT") ? spin.getAsString("OP_STAT") : "";

			if (null == accOid) {
				if (!"".equals(mbrId) && !"".equals(accNo)) {
					SP accountSP = new SP();
					accountSP.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
					accountSP.put("MEMBER_ID", mbrId);
					accountSP.put("ACC_NO", accNo);
					accountSP = ServiceExecuter.execute(accountSP);
					accOid = accountSP.existsKey("ACC_OID") ? accountSP.getAsString("ACC_OID") : null;
				}
			}
			session = HibernateUtil.getSession();

			String sqlStr = "";
			Query<?> query = null;
			if (null != accOid) {
				sqlStr = "from GrossDividend as gd " +
						"where gd.accIdOid = :accOid " +
						("".equals(opStat) ? "" : "and gd.opStat = :opStat ") + " order by to_number(gd.refNo) asc";
				query = session.createQuery(sqlStr);
				query.setParameter("accOid", accOid);
			}
			else if (!"".equals(mbrId)) {
				sqlStr = "select gd from GrossDividend gd,AccsInMbr aim " +
						"where gd.accIdOid = aim.account.objid and " +
						"aim.memberByMbrIdOid.mbrId = :mbrId " +
						("".equals(opStat) ? "" : "and gd.opStat = :opStat ") + " order by to_number(gd.refNo) asc";
				query = session.createQuery(sqlStr);
				query.setParameter("mbrId", mbrId);
			}
			else { // mkk user
				sqlStr = "from GrossDividend as gd " +
						("".equals(opStat) ? "" : "where gd.opStat = :opStat ") + " order by to_number(gd.refNo) asc";
				query = session.createQuery(sqlStr);
			}

			if (!"".equals(opStat))
				query.setParameter("opStat", opStat);

			query.setMaxResults(1000);
			List list = query.list();
			GrossDividend gd = null;

			for (int i = 0; i < list.size(); i++) {
				gd = (GrossDividend) list.get(i);

				SP accountSP = new SP();
				accountSP.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
				accountSP.put("OID", gd.getAccIdOid());
				accountSP = ServiceExecuter.execute(accountSP);

				String countryCode = gd.getCountryCodeOid();

				String reprFlag = gd.getReprFlag();
				if ("Y".equals(reprFlag)) {
					reprFlag = "EVET";
				}
				else if ("N".equals(reprFlag)) {
					reprFlag = "HAYIR";
				}

				// hesap bilgileri
				sp.put("TABLE", i, "MBR_ID", accountSP.getAsString("MEMBER_ID"));
				sp.put("TABLE", i, "ACC_NO", accountSP.getAsString("ACC_NO"));
				sp.put("TABLE", i, "REPR_FLAG", reprFlag);
				sp.put("TABLE", i, "TAX_NO", gd.getTaxNo());
				sp.put("TABLE", i, "TAX_DEPT", gd.getTaxDept());
				sp.put("TABLE", i, "TITLE", gd.getTitle());
				sp.put("TABLE", i, "ADDRESS", gd.getAddress());
				sp.put("TABLE", i, "REPR_TITLE", gd.getReprTitle());
				sp.put("TABLE", i, "COUNTRY_CODE", countryCode);
				sp.put("TABLE", i, "REF_NO", gd.getRefNo());
				sp.put("TABLE", i, "OP_STAT", gd.getOpStat());
			}
		}
		catch (KSPException kse) {
			throw kse;
		}
		catch (Exception e) {
			throw new KSPException(e);
		}
		finally {

		}
		return sp;
	}

	/**
	 * SERVICE_HK56_UPDATE_GROSS_DIVIDEND_REQUEST_STAT
	 * 
	 * @param spBag girdi parametrelerini tutan HashMap nesnesi
	 * @return çıktı parametrelerini tutan HashMap nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SERVICE_HK56_UPDATE_GROSS_DIVIDEND_REQUEST_STAT)
	public SP updateGrossDividendReqStat(SP spin) throws KSPException {
		Session session = null;
		GrossDividend gd = null;
		String channel = spin.existsKey("MSG_CHANNEL") ? spin.getAsString("MSG_CHANNEL") : "";
		String orderIndex = "";
		String purpose = "";
		SP spNotification = new SP();
		try {
			purpose = spin.getAsString("PURPOSE");
			String sender = spin.getAsString("SENDER");
			String senderType = RightUsingUtil.getDefinedUser(sender).getAsString("USER_TYPE");
			orderIndex = spin.existsKey("ORDER_INDEX") ? spin.getAsString("ORDER_INDEX") : "1";
			String refNo = spin.getAsString("REF_NO");
			String opStat = spin.getAsString("OP_STAT");
			session = HibernateUtil.getSession();

			Query<?> query = session.createQuery("from GrossDividend as gd " +
					"where gd.refNo = :refNo");
			query.setParameter("refNo", refNo);
			List list = query.list();
			if (1 == list.size()) {
				gd = (GrossDividend) list.get(0);
			}
			else {
				throw new KSPException(HK36_errorCode, "Brüt Temettü Talep referans numarası tanımlı olmalıdır.");
			}

			SP accountSP = new SP();
			accountSP.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
			accountSP.put("OID", gd.getAccIdOid());
			accountSP = ServiceExecuter.execute(accountSP);
			String mbrId = accountSP.getAsString("MEMBER_ID");
			String accNo = accountSP.getAsString("ACC_NO");

			if (opStat.equals(BRUT_TEMETTU_ONAY)) {
				/* uye gecerlilik kontrolu yapılır */
				SP spSendParams = new SP();
				spSendParams.put("MSG_TYPE", KSPConstants.HAK_KULLANIM);
				spSendParams.put("MSG_FUNCTION", purpose);
				spSendParams.put("MEMBER_ID", mbrId);
				spSendParams.put("USER_TYPE", senderType);
				spSendParams.put("SEND_OR_RECEIVE", KSPConstants.SENDER);
				spSendParams.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);
				ServiceExecuter.execute(spSendParams);

				/* Hesap geçerlilik kontrolü yapılır. */
				SP senderAccountValidSP = new SP();
				senderAccountValidSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_ACCOUNT);
				senderAccountValidSP.put("MEMBER_ID", mbrId);
				senderAccountValidSP.put("ACC_NO", accNo);
				senderAccountValidSP.put("USER_TYPE", senderType);
				senderAccountValidSP.put("MSG_TYPE", KSPConstants.HAK_KULLANIM);
				senderAccountValidSP.put("MSG_FUNCTION", purpose);
				senderAccountValidSP.put("SEND_OR_RECEIVE", KSPConstants.RECEIVER);
				senderAccountValidSP = ServiceExecuter.execute(senderAccountValidSP);
			}

			// -- user -- acountmember yetki kontrolu --//
			if (spin.existsKey("FROM_CSV")) {
				SP checkUserHasAccessOnAccMember = new SP();
				checkUserHasAccessOnAccMember.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_PRIVALAGE_AT_MEMBER);
				checkUserHasAccessOnAccMember.put("USER_CODE", sender);

				checkUserHasAccessOnAccMember.put("MBR_ID", accountSP.getAsString("MEMBER_ID"));
				SP authSp = ServiceExecuter.execute(checkUserHasAccessOnAccMember);
				if (false == authSp.get("HAS_AUTH").toBoolean()) {
					throw new KSPException(MY28_errorCode,
							"Yetki tanımlanan kullanıcının gönderen üyede herhangi bir işlemi yapmaya yetkisi olmalıdır.");
				}
			}

			if (opStat.equals(BRUT_TEMETTU_ONAY) &&
					!gd.getOpStat().equals(BRUT_TEMETTU_GIRIS)) {
				throw new KSPException(HK38_errorCode, "Brüt Temettü Talep referans numarasına ait kaydın durumu GR= “Giriş” olmalıdır");
			}

			if (opStat.equals(BRUT_TEMETTU_IPTAL) &&
					!(gd.getOpStat().equals(BRUT_TEMETTU_GIRIS)
							|| gd.getOpStat().equals(BRUT_TEMETTU_ONAY))) {
				throw new KSPException(HK39_errorCode,
						"Brüt Temettü Talep referans numarasına ait kaydın durumu GR= “Giriş” veya ON = “Onay” olmalıdır");
			}

			SP spService = new SP();
			spService.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
			spService.put("USER_CODE", spin.getAsString("SENDER"));
			SP spOut = ServiceExecuter.execute(spService);
			String mbrUserOid = spOut.getAsString("USER_OID");

			gd.setMbrUserOid(mbrUserOid);
			gd.setOpStat(opStat);
			session.update(gd);
			session.flush();

			if (spin.existsKey("FROM_CSV")) {
				// CSV işlemi Loglanıyor
				// loglamada hata olursa hatayı yazdır ve işleme devam et.
				RightUsingUtil.logCsv(spin.getAsString("MESSAGE_OID"), orderIndex, spin.getAsString("CSV_ROW"), null);
			}

			// yapilan islem bildirim sistemine iletilir.
			// NOTIFICATION_MAKE_NOTIFICATION
			/* Yapılan işlem bildirim sistemine iletilir. */

			spNotification.put("MSG_CHANNEL", channel);
			spNotification.put("GD_REF_NO", refNo);
			spNotification.put("TYPE", KSPConstants.HAK_KULLANIM);
			spNotification.put("SENDER_REFERENCE", spin.existsKey("SENDER_REFERENCE") ? spin.getAsString("SENDER_REFERENCE") : "0");
			spNotification.put("MESSAGE_ID", spin.getAsString("MESSAGE_ID"));
			RightUsingUtil.makeNotification(spNotification, ErrorConstants._0000_errorCode, orderIndex, spin.getAsString("MESSAGE_OID"), spin.getAsString("SENDER_MEMBER"), purpose,
					KSPConstants.HAK_KULLANIM, "", false);// spIn.existsKey("NEW_TX"));
			// End of Notification

		}
		catch (Exception e) {
			try {

				if (spin.existsKey("FROM_CSV")) {
					// CSV işlemi Loglanıyor
					// loglamada hata olursa hatayı yazdır ve işleme devam et.
					RightUsingUtil.logCsv(spin.getAsString("MESSAGE_OID"), orderIndex, spin.getAsString("CSV_ROW"), new KSPException(e));
				}

				SP spNotif = new SP();
				spNotif.put("MSG_CHANNEL", channel);
				spNotif.put("TYPE", KSPConstants.HAK_KULLANIM);
				spNotif.put("SENDER_REFERENCE", spin.existsKey("SENDER_REFERENCE") ? spin.getAsString("SENDER_REFERENCE") : "0");
				spNotif.put("MESSAGE_ID", spin.getAsString("MESSAGE_ID"));
				RightUsingUtil.makeNotification(spNotif, new KSPException(e).getCode(), orderIndex, spin.getAsString("MESSAGE_OID"),
						spin.getAsString("SENDER_MEMBER"), purpose, KSPConstants.HAK_KULLANIM, "", spin.existsKey("NEW_TX"));
			}
			catch (Exception ex) {
				MkkLogger.log(MkkLevel.WARN, null, ex);
			}
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spNotification;
	}

	/**
	 * "BRÜT TEMETTÜ TALEP LİSTESİNDE" sicile bağlı hesaplardan herhangi birine ait “GR” veya “ON” durumunda kayıt var mı kotrolü SERVICE_HK56_HAS_GROSS_DIVIDEND_REQUEST
	 * 
	 * @param spBag girdi parametrelerini tutan HashMap nesnesi
	 * @return çıktı parametrelerini tutan HashMap nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SERVICE_HK56_HAS_GROSS_DIVIDEND_REQUEST)
	public SP hasGrossDividendRequest(SP spin) throws KSPException {
		SP spOut = new SP();
		spOut.put("EXISTS", false);
		Session session = null;
		try {

			session = HibernateUtil.getSession();
			String regNoOid = null;
			String accOid = null;
			if (spin.existsKey("REG_NO_OID"))
				regNoOid = spin.getAsString("REG_NO_OID");
			else if (spin.existsKey("ACCOUNT_OID"))
				accOid = spin.getAsString("ACCOUNT_OID");
			else
				return spOut;
			String sqlStr = "";
			Query<?> query = null;
			if (null != regNoOid) {
				sqlStr = "select gd from GrossDividend gd,AccountIdentity ai " +
						"where gd.accIdOid = ai.account.objid " +
						"and ai.investor.objid = :oid " +
						"and gd.opStat in (:opStat1,:opStat2)";
			}
			else {
				sqlStr = "select gd from GrossDividend gd " +
						"where gd.accIdOid = :oid " +
						"and gd.opStat in (:opStat1,:opStat2)";
			}

			query = session.createQuery(sqlStr);
			query.setParameter("oid", null != regNoOid ? regNoOid : accOid);
			query.setParameter("opStat1", BRUT_TEMETTU_GIRIS);
			query.setParameter("opStat2", BRUT_TEMETTU_ONAY);

			List list = query.list();

			if (list.size() > 0)
				spOut.put("EXISTS", true);

		}
		catch (KSPException kse) {
			throw kse;
		}
		catch (Exception e) {
			throw new KSPException(e);
		}
		finally {

		}
		return spOut;
	}

	/**
	 * SERVICE_HK56_NEW_GROSS_DIVIDEND_REQUEST_CSV
	 * 
	 * @param spBag girdi parametrelerini tutan HashMap nesnesi
	 * @return çıktı parametrelerini tutan HashMap nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SERVICE_HK56_NEW_GROSS_DIVIDEND_REQUEST_CSV)
	public SP saveGrossDividendRequestCSV(SP spin) throws KSPException {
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

		RightUsingUtil.accessControlUpdateMessageOrderCount(msgOID, csvRowCount);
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
		HashSet entrySet = new HashSet();
		try {
			while (csv.readRecord()) {
				// 1,10002313,,N,20060310,,Y,
				String seqNo = csv.get(0); // Order Index
				String mbrId = csv.get(1); // Üye Kodu
				String accNo = csv.get(2); // Hesap No
				boolean reprFlag = "Y".equals(csv.get(3)) ? true : false; // Daimi
																			// Temsilci
				String taxNo = csv.get(4); // Vergi No
				String taxDept = csv.get(5); // Vergi Dairesi
				String title = csv.get(6); // Unvan
				String reprTitle = csv.get(7); // Daimi Temsilci Unvan
				String countryCode = csv.get(8); // ülke kodu
				String address = csv.get(9); // adres

				String csvRow = csv.getRawRecord();

				if (entrySet.contains(accNo)) {
					RightUsingUtil.logCsv(msgOID, seqNo, csvRow,
							new KSPException(HK52_errorCode, "Iletilen dosya, bir hesap numarasi için birden fazla emir içeremez"));
					continue;
				}
				entrySet.add(accNo);
				spService.put("ORDER_INDEX", seqNo);
				spService.put("MBR_ID", mbrId);
				spService.put("MBR_ACC_NO", accNo);
				spService.put("REPR_FLAG", reprFlag);
				spService.put("TAX_NO", taxNo);
				spService.put("TAX_DEPT", taxDept);
				spService.put("TITLE", title);
				spService.put("REPR_TITLE", reprTitle);
				spService.put("COUNTRY_CODE", countryCode);
				spService.put("ADDRESS", address);
				spService.put("FROM_CSV", "true");
				spService.put("CSV_ROW", csvRow);
				if (spin.existsKey("APPROVE_PRIVILAGE")) {
					spService.put("APPROVE_PRIVILAGE", spin.get("APPROVE_PRIVILAGE"));
				}
				spService.setServiceName(MksServiceEnum.SERVICE_HK56_NEW_GROSS_DIVIDEND_REQUEST);

				ServiceExecuter.executeInQueue(spService, JMSConstants.WEBLOGIC_JMS_RIGHTUSING_QUEUE);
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
		return spout;
	}

	/**
	 * SERVICE_HK56_GET_GROSS_DIVIDEND_BY_ACCOUNT
	 * 
	 * @param spBag girdi parametrelerini tutan HashMap nesnesi
	 * @return çıktı parametrelerini tutan HashMap nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SERVICE_HK56_GET_GROSS_DIVIDEND_BY_ACCOUNT)
	public SP getGrossDividendByCsdAccIdOid(SP spin) throws KSPException {

		if (false == spin.existsKey("CSD_ACC_ID_OID")) {
			throw new IllegalArgumentException("CSD_ACC_ID_OID is required");
		}

		String csdIdOid = spin.getAsString("CSD_ACC_ID_OID");

		SP spOut = new SP();
		Session session = null;
		try {

			session = HibernateUtil.getSession();
			String sqlStr = "select gd from GrossDividend gd " +
					"where gd.accIdOid = :accIdOid " +
					"and gd.opStat = :opStat";

			Query<?> query = session.createQuery(sqlStr);
			query.setParameter("opStat", BRUT_TEMETTU_ONAY);
			query.setParameter("accIdOid", csdIdOid);
			query.setReadOnly(true);
			List list = query.list();
			GrossDividend gd = null;

			for (int i = 0; i < list.size(); i++) {
				gd = (GrossDividend) list.get(i);
				spOut.put("LIST", i, "TAX_NO", gd.getTaxNo());
				spOut.put("LIST", i, "OBJID", gd.getObjid());
				spOut.put("LIST", i, "CSC_ACC_ID_OID", gd.getAccIdOid());
				spOut.put("LIST", i, "ADDRESS", gd.getAddress());
				spOut.put("LIST", i, "COUNTRY_CODE_OID", gd.getCountryCodeOid());
				spOut.put("LIST", i, "MBR_USERCODE_OID", gd.getMbrUserOid());
				spOut.put("LIST", i, "GDR_REFNO", gd.getRefNo());
				spOut.put("LIST", i, "REPR_FLAG", gd.getReprFlag());
				spOut.put("LIST", i, "REPR_TITLE", gd.getReprTitle());
				spOut.put("LIST", i, "TAX_DEPT", gd.getTaxDept());
				spOut.put("LIST", i, "REPR_TITLE", gd.getTitle());
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spOut;
	}

	/**
	 * <b>Servis adi: </b>SERVICE_HK56_NEW_GROSS_DIVIDEND_REQUEST <br>
	 * <b>Amac: </b> Brüt Temettü talebi girişini yapar <br>
	 * <b>Spect: </b>Hak Kullanımları HK56 <br>
	 * <b>Input: </b>- <br>
	 * <b>Output:</b>-
	 * 
	 * @param
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SERVICE_HK56_NEW_GROSS_DIVIDEND_REQUEST, validatorMethod = "saveGrossDividendRequestValidator")
	public SP saveGrossDividendRequest(SP spIn) throws KSPException {
		Session session = null;
		String channel = spIn.existsKey("MSG_CHANNEL") ? spIn.getAsString("MSG_CHANNEL") : "";
		String orderIndex = "";
		String purpose = "";
		SP spNotification = new SP();
		try {
			purpose = spIn.getAsString("PURPOSE");
			String sender = spIn.getAsString("SENDER");
			String senderType = RightUsingUtil.getDefinedUser(sender).getAsString("USER_TYPE");
			orderIndex = spIn.existsKey("ORDER_INDEX") ? spIn.getAsString("ORDER_INDEX") : "1";
			session = HibernateUtil.getSession();

			if (!(spIn.existsAndNotBlank("MBR_ID") &&
					spIn.existsAndNotBlank("MBR_ACC_NO") &&
					spIn.existsAndNotBlank("REPR_FLAG") &&
					spIn.existsAndNotBlank("TAX_NO") &&
					spIn.existsAndNotBlank("TAX_DEPT") &&
					spIn.existsAndNotBlank("TITLE") &&
					spIn.existsAndNotBlank("ADDRESS"))) {
				throw new KSPException(HK45_errorCode,
						"Üye Kodu, Hesap No, Daimi Temsilcisi, Vergi No, Vergi Dairesi, Ünvan, Adres bilgilerinin girilmesi zorunludur");
			}

			String mbrId = spIn.getAsString("MBR_ID");
			String accNo = spIn.getAsString("MBR_ACC_NO");


			boolean reprFlag = spIn.get("REPR_FLAG").toBoolean();
			String taxNo = spIn.getAsString("TAX_NO");
			if (taxNo.length() != TAX_NO_LENGTH)
				throw new KSPException(TM297_errorCode, "“Vergi No” Bilgisi 10 karakter uzunluğunda olmalıdır");
			String taxDept = spIn.getAsString("TAX_DEPT");
			String title = spIn.getAsString("TITLE");
			String address = spIn.getAsString("ADDRESS");
			if (address.length() < ADDRESS_LENGTH_MIN || address.length() > ADDRESS_LENGTH_MAX)
				throw new KSPException(HK41_errorCode, "Adres en az 10 en fazla 250 karakter uzunluğunda olmalıdır");
			String reprTitle = spIn.existsKey("REPR_TITLE") ? spIn.getAsString("REPR_TITLE") : "";
			String countryCode = spIn.existsKey("COUNTRY_CODE") ? spIn.getAsString("COUNTRY_CODE") : "";
			String countryCodeOid = null;

			SP spService = new SP();
			spService.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
			spService.put("USER_CODE", spIn.getAsString("SENDER"));
			SP spOut = ServiceExecuter.execute(spService);
			String mbrUserOid = spOut.getAsString("USER_OID");

			if (!"".equals(countryCode)) {
				spService = new SP();
				spService.setServiceName(MksServiceEnum.ACCOUNT_GET_COUNTRY_OID);
				spService.put("COUNTRY_CODE", countryCode);
				spOut = ServiceExecuter.execute(spService);
				countryCodeOid = spOut.getAsString("COUNTRY_OID");
			}

			/* uye gecerlilik kontrolu yapılır */
			SP spSendParams = new SP();
			spSendParams.put("MSG_TYPE", KSPConstants.HAK_KULLANIM);
			spSendParams.put("MSG_FUNCTION", purpose);
			spSendParams.put("MEMBER_ID", mbrId);
			spSendParams.put("USER_TYPE", senderType);
			spSendParams.put("SEND_OR_RECEIVE", KSPConstants.SENDER);
			spSendParams.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);
			ServiceExecuter.execute(spSendParams);

			/* Hesap geçerlilik kontrolü yapılır. */
			SP senderAccountValidSP = new SP();
			senderAccountValidSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_ACCOUNT);
			senderAccountValidSP.put("MEMBER_ID", mbrId);
			senderAccountValidSP.put("ACC_NO", accNo);
			senderAccountValidSP.put("USER_TYPE", RightUsingUtil.getDefinedUser(spIn.getAsString("SENDER")).getAsString("USER_TYPE"));
			senderAccountValidSP.put("MSG_TYPE", KSPConstants.HAK_KULLANIM);
			senderAccountValidSP.put("MSG_FUNCTION", purpose);
			senderAccountValidSP.put("SEND_OR_RECEIVE", KSPConstants.RECEIVER);
			senderAccountValidSP = ServiceExecuter.execute(senderAccountValidSP);

			String accOid = senderAccountValidSP.getAsString("ACC_OID");

			Query<?> query = session.createQuery("select gd from GrossDividend as gd " +
					"where gd.accIdOid = :accOid " +
					"and gd.opStat in (:opStat1,:opStat2)");
			query.setParameter("accOid", accOid);
			query.setParameter("opStat1", BRUT_TEMETTU_GIRIS);
			query.setParameter("opStat2", BRUT_TEMETTU_ONAY);
			List list = query.list();
			if (list.size() > 0) {
				throw new KSPException(HK35_errorCode,
						"Brüt Temettü Talep listesinde mesajda iletilen üye kodu + hesap numarasına ait durum kodu GR veya ON olan bir kayıt olmamalıdır");
			}

			/* hesap eşleşmiş olmalıdır */
			SP spInvestors = new SP();
			spInvestors.put("ACC_OID", accOid);
			spInvestors.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_ACC_OID);
			spInvestors = ServiceExecuter.execute(spInvestors);

			if (0 == spInvestors.getSize("LIST")) {
				throw new KSPException(HK42_errorCode, "Hesap eşleşmiş olmalıdır.");
			}

			SP spAccount = new SP();
			spAccount.put("OID", accOid);
			spAccount.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
			spAccount = ServiceExecuter.execute(spAccount);

			if (MUSTEREK_HESAP.equals(spAccount.getAsString("ACC_JOINT"))) {
				throw new KSPException(HK33_errorCode, "Hesap müşterek olmamalıdır.");
			}

			RightUsingUtil.checkRightUseControlHK182(spInvestors.getAsString("LIST", 0, "REG_NO"));

			if (reprFlag) {
				if (!title.equals(spInvestors.getAsString("LIST", 0, "TITLE"))) {
					throw new KSPException(HK51_errorCode, "İletilen Unvan, hesap ile eşleşen sicildeki unvan ile aynı olmalıdır");
				}

				if ("".equals(reprTitle)) {
					throw new KSPException(HK44_errorCode, "");
				}

				if ("".equals(countryCode)) {
					throw new KSPException(HK43_errorCode, "");
				}
			}
			else {
				if (!(taxNo.equals(spInvestors.getAsString("LIST", 0, "TAX_NO")) &&
						title.equals(spInvestors.getAsString("LIST", 0, "TITLE")))) {
					throw new KSPException(HK49_errorCode,
							"İletilen Vergi no ve Unvan Hesap ile eşleşen sicildeki unvan ve vergi numarası ile aynı olmalıdır");
				}
				String invTaxDept = null != spInvestors.getAsString("LIST", 0, "TAX_DEPT") ? spInvestors.getAsString("LIST", 0, "TAX_DEPT") : "";
				if (!"".equals(invTaxDept) &&
						!taxDept.equals(invTaxDept)) {
					throw new KSPException(HK50_errorCode,
							"Hesap ile eşleşen sicilin vergi dairesi boş değil ise iletilen vergi dairesi ile aynı olmalıdır");
				}

				if (!"".equals(reprTitle)) {
					throw new KSPException(HK47_errorCode, "");
				}

				if (!"".equals(countryCode)) {
					throw new KSPException(HK164_errorCode, "");
				}
			}

			// daimi temsilci ise tüm yatırımcıların Uyruğu= YABANCI, mükellef
			// türü= DAR, Kimlik Tipi= TÜZEL / FON / Diğer olmalıdır.
			// for(int i = 0; i < spInvestors.getSize("LIST"); i++) {
			// müştereklik kaldırıldı tek yatırımcı olabilir

			String identityType = spInvestors.getAsString("LIST", 0, "GERCEK_TUZEL");
			String foreignFlag = spInvestors.getAsString("LIST", 0, "FOREIGN_FLAG");
			String taxPayerType = spInvestors.getAsString("LIST", 0, "TAX_PAYER_TYPE");

			boolean rllf = UYRUK_YABANCI.equals(foreignFlag) &&
					(KIMLIK_TUZEL.equals(identityType) ||
							KIMLIK_FON.equals(identityType))
					&&
					DAR_MUKELLEF.equals(taxPayerType);

			// Uyruğu= YERLİ, mükellef türü= TAM, Kimlik Tipi= TÜZEL / FON /
			// YATIRIM ORTAKLIĞI
			boolean dulft = UYRUK_YERLI.equals(foreignFlag) &&
					(KIMLIK_TUZEL.equals(identityType) ||
							KIMLIK_FON.equals(identityType) ||
							KIMLIK_YATORTK.equals(identityType))
					&&
					TAM_MUKELLEF.equals(taxPayerType);

			// Uyruğu= YABANCI, Kimlik Tipi= TÜZEL / FON olmalıdır. Hata Kodu =
			// “HK34
			boolean rulfo = UYRUK_YABANCI.equals(foreignFlag) &&
					(KIMLIK_TUZEL.equals(identityType) ||
							KIMLIK_FON.equals(identityType));

			if (rllf && !reprFlag) {
				throw new KSPException(HK37_errorCode, "");
			}

			if (reprFlag && !rllf) {
				throw new KSPException(HK40_errorCode, "");
			}

			if (!(dulft || rulfo)) {
				throw new KSPException(HK34_errorCode, "");
			}
			try {
				/* Onay icin Yetki kontrolü yapılır. */
				SP aprovePrivilage = new SP();
				aprovePrivilage.put("USER_CODE", spIn.getAsString("SENDER"));
				aprovePrivilage.put("MBR_ID", spIn.getAsString("MBR_ID"));
				aprovePrivilage.put("MSG_TYPE", spIn.getAsString("TYPE"));
				aprovePrivilage.put("MSG_PURPOSE", RightUsingConstants.PURPOSE_HK56_CONFIRM_GROSS_DIVIDEND_REQUEST);
				RightUsingUtil.askForPrivilage(aprovePrivilage);
				spIn.put("APPROVE_PRIVILAGE", true);

			}
			catch (KSPException ex) {
				MkkLogger.log(MkkLevel.WARN, null, ex);
			}
			String refNo = RightUsingUtil.generateHK56ReferenceNo();
			GrossDividend gd = new GrossDividend();
			gd.setAccIdOid(accOid);
			if (spIn.existsKey("APPROVE_PRIVILAGE") && spIn.get("APPROVE_PRIVILAGE").toBoolean()) {
				gd.setOpStat(BRUT_TEMETTU_ONAY);
				purpose = RightUsingConstants.PURPOSE_HK56_CONFIRM_GROSS_DIVIDEND_REQUEST;
				if (spIn.existsKey("FROM_CSV")) {
					purpose = RightUsingConstants.PURPOSE_HK56_CONFIRM_GROSS_DIVIDEND_REQUEST_CSV;
				}
			}
			else {
				gd.setOpStat(BRUT_TEMETTU_GIRIS);
			}

			gd.setReprFlag(reprFlag ? "Y" : "N");
			gd.setReprTitle(reprTitle);
			gd.setTitle(title);
			gd.setTaxNo(taxNo);
			gd.setTaxDept(taxDept);
			gd.setAddress(address.replaceAll("\r\n", " "));
			gd.setRefNo(refNo);
			gd.setCountryCodeOid(countryCodeOid);
			gd.setMbrUserOid(mbrUserOid);

			session.save(gd);
			session.flush();

			if (spIn.existsKey("FROM_CSV")) {
				// CSV işlemi Loglanıyor
				// loglamada hata olursa hatayı yazdır ve işleme devam et.
				RightUsingUtil.logCsv(spIn.getAsString("MESSAGE_OID"), orderIndex, spIn.getAsString("CSV_ROW"), null);
			}

			// yapilan islem bildirim sistemine iletilir.
			// NOTIFICATION_MAKE_NOTIFICATION
			/* Yapılan işlem bildirim sistemine iletilir. */

			spNotification.put("MSG_CHANNEL", channel);
			spNotification.put("GD_REF_NO", refNo);
			spNotification.put("TYPE", KSPConstants.HAK_KULLANIM);
			spNotification.put("SENDER_REFERENCE", spIn.existsKey("SENDER_REFERENCE") ? spIn.getAsString("SENDER_REFERENCE") : "0");
			spNotification.put("MESSAGE_ID", spIn.getAsString("MESSAGE_ID"));
			RightUsingUtil.makeNotification(spNotification, ErrorConstants._0000_errorCode, orderIndex, spIn.getAsString("MESSAGE_OID"), spIn.getAsString("SENDER_MEMBER"), purpose,
					KSPConstants.HAK_KULLANIM, "", false);// spIn.existsKey("NEW_TX"));
			// End of Notification
		}
		catch (Exception e) {
			try {

				if (spIn.existsKey("FROM_CSV")) {
					// CSV işlemi Loglanıyor
					// loglamada hata olursa hatayı yazdır ve işleme devam et.
					RightUsingUtil.logCsv(spIn.getAsString("MESSAGE_OID"), orderIndex, spIn.getAsString("CSV_ROW"), new KSPException(e));
				}

				SP spNotif = new SP();
				spNotif.put("MSG_CHANNEL", channel);
				spNotif.put("TYPE", KSPConstants.HAK_KULLANIM);
				spNotif.put("SENDER_REFERENCE", spIn.existsKey("SENDER_REFERENCE") ? spIn.getAsString("SENDER_REFERENCE") : "0");
				spNotif.put("MESSAGE_ID", spIn.getAsString("MESSAGE_ID"));
				RightUsingUtil.makeNotification(spNotif, new KSPException(e).getCode(), orderIndex, spIn.getAsString("MESSAGE_OID"),
						spIn.getAsString("SENDER_MEMBER"), purpose, KSPConstants.HAK_KULLANIM, "", spIn.existsKey("NEW_TX"));
			}
			catch (Exception ex) {
				MkkLogger.log(MkkLevel.WARN, null, ex);
			}
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spNotification;
	}

	public static void default_validator(SP inSp) throws KSPException {
	}
}