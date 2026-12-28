package tr.com.mkk.ksp.emkt.internal;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.dibs.orm.DIBSDepoDevirListesi;
import tr.com.mkk.ksp.dibs.orm.DibsTCMBMKKBakiye;
import tr.com.mkk.ksp.emkt.orm.EMKTDetay;
import tr.com.mkk.ksp.emkt.orm.EMKTGelen;
import tr.com.mkk.ksp.emkt.orm.EMKTGiden;
import tr.com.mkk.ksp.emkt.orm.EMKTService;
import tr.com.mkk.ksp.emkt.orm.EmktDirectSecurityOps;

@Component(name = MksComponent.MksEmktIntegration)
public class EmktUtil implements ErrorConstants {

	public static SP createMessage(SP inSP, String type, String purpose, String user, String channel, String senderMember)
			throws KSPException, CSException {

		SP message = new SP();
		message.put("RECEIVER", KSPConstants.MKK_CODE);
		message.put("SENDER", user);
		message.put("SENDER_MEMBER", senderMember);
		message.put("PREPARATION_DATE", new MKKDateTime(true).toDateString());
		message.put("RECEIVED_DATE", new MKKDateTime(true).toDateString());
		message.put("SENDER_REFERENCE", "");
		message.put("PURPOSE", purpose);
		message.put("VERSION", KSPConstants.VERSION);
		message.put("TYPE", type);
		message.put("MSG_CHANNEL", channel);

		if (inSP.existsAndNotBlank("CORE_RC")) { // SmartCard present
			message.put("XML", inSP.get("CORE_RC").toString());
			message.put("SIGN", inSP.get("CORE_SIGN").toString());
		}
		else {
			message.put("XML", "No SmartCard is present");
			message.put("SIGN", "");
		}

		message.setServiceName(MksServiceEnum.ACCESS_CONTROL_PROCESS_MESSAGE);
		return message.putAll(ServiceExecuter.executeInNewTx(message));

	}

	public static void makeNotification(SP spIn, String errorCode, String orderIndex, String messageOid, String senderMember, String purpose,
			String msgType, String senderReference, boolean newTx) throws KSPException {
		spIn.put("RECEIVER", KSPConstants.MKK_CODE);
		spIn.put("ERROR_CODE", errorCode);
		spIn.put("ORDER_INDEX", orderIndex);
		spIn.put("MESSAGE_OID", messageOid);
		spIn.put("TYPE", msgType);
		spIn.put("PURPOSE", purpose);
		spIn.put("SENDER_MEMBER", senderMember);
		spIn.put("SENDER_REFERENCE", senderReference);
		spIn.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
		if (newTx)
			ServiceExecuter.executeInNewTx(spIn);
		else
			ServiceExecuter.execute(spIn);
	}



	public static long getMaxIstemNo(String servisAdi, String tarih) throws KSPException {
		long istemNo = 0;
		try {

			Session session = HibernateUtil.getSession();
			Query<?> query = session.createQuery(
					"select max(eg.istemNumarasi) from EMKTGelen eg where eg.servisAdi = :servisAdi and trunc(eg.tarih) = to_Date(:tarih,'yyyyMMdd')");
			query.setParameter("servisAdi", servisAdi);
			query.setParameter("tarih", tarih);
			List result = query.list();

			if (result.size() > 0 && result.get(0) != null) {
				istemNo = Long.parseLong(result.get(0).toString());
			}
			else {
				istemNo = 0;
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return istemNo;
	}

	public static boolean existsIstemNo(String servisAdi, String tarih, String istemNo) throws KSPException {
		boolean found = false;
		try {

			Session session = HibernateUtil.getSession();
			Query<EMKTGelen> query = session.createQuery(
					"select eg from EMKTGelen eg where eg.servisAdi = :servisAdi and trunc(eg.tarih) = to_Date(:tarih,'yyyyMMdd') and eg.istemNumarasi = :istemNo");
			query.setParameter("servisAdi", servisAdi);
			query.setParameter("tarih", tarih);
			query.setParameter("istemNo", Integer.parseInt(istemNo));
			List<EMKTGelen> result = query.list();
			if (result.size() > 0) {
				found = true;
			}
			else {
				found = false;
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return found;
	}

	public static boolean existsSorguNo(String servisAdi, String tarih, String sorguNo, String gonderenKatilimciKodu) throws KSPException {
		boolean found = false;
		try {

			Session session = HibernateUtil.getSession();
			Query<?> query = session.createQuery(
					"select eg from EMKTGelen eg where eg.servisAdi = :servisAdi and trunc(eg.tarih) = to_Date(:tarih,'yyyyMMdd') and eg.sorguNumarasi = :sorguNo and eg.gonderenKatilimciKodu =:gonderenKatilimciKodu");
			query.setParameter("servisAdi", servisAdi);
			query.setParameter("tarih", tarih);
			query.setParameter("sorguNo", sorguNo);
			query.setParameter("gonderenKatilimciKodu", gonderenKatilimciKodu);
			List result = query.list();

			if (result.size() > 0) {
				found = true;
			}
			else {
				found = false;
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return found;
	}

	public static EMKTService getEmktServiceByCode(String mesajKodu) throws KSPException {
		EMKTService emktService = null;
		try {
			Session session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select es from EMKTService es where es.mesajKodu =:mesajKodu and es.activation ='A' ");
			query.setParameter("mesajKodu", mesajKodu);
			if (query.list().size() > 0) {
				emktService = (EMKTService) query.list().get(0);
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return emktService;
	}

	public static EMKTDetay getEmktDetay(String emktGelenOid) throws KSPException {
		EMKTDetay emktDetay = null;
		try {
			Session session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select ed from EMKTDetay ed where ed.emktGelenOid =:emktGelenOid ");
			query.setParameter("emktGelenOid", emktGelenOid);
			if (query.list().size() > 0) {
				emktDetay = (EMKTDetay) query.list().get(0);
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return emktDetay;
	}

	@MksService(serviceName = MksServiceEnum.EMKT_PUT_SP_TO_EMKTGIDEN)
	public SP emktGiden(SP spin) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			EMKTGiden emktGiden = new EMKTGiden();
			emktGiden.setTarih(MKKDateTimeUtil.parseMKKDateFormattedString(CacheUtil.getGeneralParamByKeyCode("EMKTGONDER_YAZMA_TARIHI", new MKKDateTime(true).toDateString()).getKeyValue()));
			emktGiden.setGonderenKatilimciKodu(EmktConstants.MKK_CODE_FOR_EMKT);
			emktGiden.setGonderenSubeKodu(spin.getAsString("GONDEREN_SUBE_KODU"));
			emktGiden.setSorguNumarasi(getNewSequence(KSPConstants.SEQ_EMKT_GIDEN));
			emktGiden.setAlanKatilimciKodu(spin.getAsString("ALAN_KATILIMCI_KODU"));
			emktGiden.setAlanSubeKodu(spin.existsKey("ALAN_SUBE_KODU") ? spin.getAsString("ALAN_SUBE_KODU") : "");
			emktGiden.setOncelik(spin.getAsString("ONCELIK"));
			emktGiden.setGirisZamani(spin.existsKey("GIRIS_ZAMANI") ? spin.getAsString("GIRIS_ZAMANI") : new MKKDateTime(false).toTimeString());
			emktGiden.setIslemZamani(spin.existsKey("ISLEM_ZAMANI") ? spin.getAsString("ISLEM_ZAMANI") : new MKKDateTime(false).toTimeString());
			emktGiden.setMesajKodu(spin.getAsString("MESAJ_KODU"));
			emktGiden.setDurum(EmktConstants.OP_STAT_NEW_ENTRY);
			emktGiden.setMesajOid(spin.getAsString("MESAJ_OID"));
			emktGiden.setSvSozlesmeNo(spin.existsAndNotBlank("SV_SOZLESME_NO") ? spin.getAsString("SV_SOZLESME_NO") : "");
			emktGiden.setServisParametre(HibernateUtil.stringToClob(new String(spin.get("SERVIS_PARAMETRE").toSP().expose())));
			session.save(emktGiden);
			session.flush();

			spin.put("EMKT_GIDEN_OID", emktGiden.getObjid());

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spin;
	}

	public static String getNewSequence(String sequenceName) throws KSPException {
		String newID = "";
		try {
			newID = HibernateUtil.sequenceGenerator(sequenceName);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return newID;
	}

	/**
	 * Verilen talimat koduna karşılık oid'yi döner.
	 * 
	 * @param instCode
	 * @return
	 * @throws KSPException
	 */
	public static SP call_FIND_INSTRUCTION_CODE_OID_FROM_CODE(String instCode) throws KSPException {
		SP instructionCodeSP = new SP();
		SP instructionCodeOutSP;
		instructionCodeSP.setServiceName(MksServiceEnum.MKK_INST_FIND_INST_CODE);
		instructionCodeSP.put("MKK_INST_CODE", instCode);

		instructionCodeOutSP = ServiceExecuter.execute(instructionCodeSP);

		if (instructionCodeOutSP.isEmpty()) {
			throw new KSPException(TM258_errorCode, "instcode+ ile tanımlı talimat tipi tanımlı değil.");
		}
		return instructionCodeOutSP;
	}

	public static DIBSDepoDevirListesi getDibsDepoDevirByEmktMasterOid(String emktMasterOid) throws KSPException {
		DIBSDepoDevirListesi depoDevirListesi = null;
		try {
			Session session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select ddl from DIBSDepoDevirListesi ddl where ddl.emktMasterOid =:emktMasterOid ");
			query.setParameter("emktMasterOid", emktMasterOid);
			if (query.list().size() > 0) {
				depoDevirListesi = (DIBSDepoDevirListesi) query.list().get(0);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return depoDevirListesi;
	}

	public static String getSubAccountOid(String subAccNo) throws KSPException {
		SP subAccountSP = new SP();
		subAccountSP.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_CODE);
		subAccountSP.put("subAccCode", subAccNo);
		subAccountSP = ServiceExecuter.execute(subAccountSP);
		return subAccountSP.getAsString("subAccOid");
	}

	public static DibsTCMBMKKBakiye getTcmbRecord(String isinMicOid, String date) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("Select tcmb from DibsTCMBMKKBakiye tcmb where tcmb.isinMicOid=:isinMicOid " +
					"and tcmb.bakiyeTarihi=to_date(:date,'YYYYMMDD') ");
			query.setParameter("isinMicOid", isinMicOid);
			query.setParameter("date", date);
			List list = query.list();

			if (!list.isEmpty())
				return (DibsTCMBMKKBakiye) list.get(0);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return null;
	}

	public static SP call_IS_ISIN_DEFINED(String isin) throws KSPException {
		SP isinSp = new SP();
		isinSp.put("ISIN", isin);
		isinSp.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
		isinSp = ServiceExecuter.execute(isinSp);
		if (isinSp.getSize("ISIN_MIC") == 0)
			throw new KSPException(H001_errorCode, "MIC Kodu , ISIN kodu tanımlı olmalıdır.", new String[] { "", isin });

		return isinSp;
	}

	public static SP getIsinMicFromOid(String isinMicOid) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);// "SECURITIES_GET_DEFINED_ISIN_MIC");
		spIn.put("ISIN_MIC_OID", isinMicOid);
		return ServiceExecuter.execute(spIn); // returns
												// ISIN,MIC,ISIN_OID,MIC_OID
	}



	public static SP getAccount(String memberId, String accNo) throws KSPException {
		SP accSP = new SP();
		accSP.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
		accSP.put("MEMBER_ID", memberId);
		accSP.put("ACC_NO", accNo);
		accSP = ServiceExecuter.execute(accSP);
		return accSP;
	}

	public static SP getAccountBalance(String mbrIdOid, String isinMicOid, String accountOid, String subAccOid) throws KSPException {
		SP balanceSp = new SP();

		balanceSp.put("ACCOUNT_OID", accountOid);
		balanceSp.put("SUBACCOUNT_OID", subAccOid);
		balanceSp.put("ISIN_MIC_OID", isinMicOid);
		balanceSp.put("MBR_ID_OID", mbrIdOid);
		balanceSp.setServiceName(MksServiceEnum.INSTRUCTION_GET_BALANCE);
		balanceSp = ServiceExecuter.execute(balanceSp);

		return balanceSp;
	}

	public static String getAddDefCodeOid(String addDefCode) throws KSPException {
		SP addDefCodeSP = new SP();
		addDefCodeSP.setServiceName(MksServiceEnum.SECURITIES_GET_ADDITIONAL_DEF);
		addDefCodeSP.put("ADD_DEF_CODE", addDefCode);
		addDefCodeSP = ServiceExecuter.execute(addDefCodeSP);
		return addDefCodeSP.getAsString("ADD_DEF_OID");
	}

	/**
	 * Bildirim sistemini çağırır.
	 * 
	 * @param spin
	 * @param orderIndex
	 * @param errorCode
	 * @param errorDescription
	 */
	public static void call_NOTIFICATION(
			SP spin,
			String orderIndex,
			String errorCode,
			String errorDescription) throws KSPException {

		SP spNotification = new SP();

		spNotification.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
		spNotification.putAll(spin);
		spNotification.put("ORDER_INDEX", orderIndex);
		spNotification.put("ERROR_CODE", errorCode);
		spNotification.put("ERROR_DETAILS", errorDescription);
		if (spin.existsKey("MESSAGE_ID"))
			spNotification.put("LOG_RELATED_MSG_ID", spin.getAsString("MESSAGE_ID"));
		else
			spNotification.put("LOG_RELATED_MSG_ID", "");
		spNotification.put("LOG_RELATED_MSG_SEQ_NO", orderIndex);

		try {
			if (errorCode.equals(ErrorConstants._0000_errorCode))
				ServiceExecuter.execute(spNotification);
			else
				ServiceExecuter.executeInNewTx(spNotification);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	public static String call_GET_ADDITIONAL_DEF(String addDefCode) throws KSPException {
		SP addDefCodeSP = new SP();
		addDefCodeSP.setServiceName(MksServiceEnum.SECURITIES_GET_ADDITIONAL_DEF);
		addDefCodeSP.put("ADD_DEF_CODE", addDefCode);
		addDefCodeSP = ServiceExecuter.execute(addDefCodeSP);
		return addDefCodeSP.getAsString("ADD_DEF_OID");
	}

	public static String call_GET_SUBACCOUNT_FROM_CODE(String subAccNo) throws KSPException {
		SP subAccountSP = new SP();
		subAccountSP.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_CODE);
		subAccountSP.put("subAccCode", subAccNo);
		subAccountSP = ServiceExecuter.execute(subAccountSP);
		return subAccountSP.getAsString("subAccOid");
	}

	public static String call_GET_ACCOUNT(String memberId, String accNo) throws KSPException {
		SP accSP = new SP();
		accSP.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
		accSP.put("MEMBER_ID", memberId);
		accSP.put("ACC_NO", accNo);
		accSP = ServiceExecuter.execute(accSP);
		return accSP.getAsString("ACC_OID");
	}

	public static String call_GET_DEFINED_USER(String userCode) throws KSPException {
		SP senderUserSp = new SP();
		senderUserSp.put("USER_CODE", userCode);
		senderUserSp.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
		senderUserSp = ServiceExecuter.execute(senderUserSp);
		return senderUserSp.getAsString("USER_OID");
	}



	public static SP call_ACCOUNT_GET_MEMBER_AND_CHECK_DEFINED(String memberId) throws KSPException {
		SP memberSP = new SP();
		try {
			memberSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			memberSP.put("MEMBER_ID", memberId);
			memberSP = ServiceExecuter.execute(memberSP);
			if (!memberSP.existsKey("MBR_OID"))
				throw new KSPException(U067_errorCode, "Üye kodu tanımlı olmalıdır.", new String[] { memberId });
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return memberSP;
	}

	/**
	 * 
	 * ACCESS_CONTROL_ASK_FOR_PRIVILAGE servisini çağırır.
	 * 
	 * @param userCode
	 * @param msgType
	 * @param msgFunction
	 * @param mbrOid
	 * @return
	 * @throws KSPException
	 */
	public static boolean isUserHasEnoughPrivilage(String userCode, String msgType, String msgFunction, String mbrOid) throws KSPException {
		SP message = new SP();
		SP spout;
		boolean result = false;
		try {
			message.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
			message.put("USER_CODE", userCode);
			message.put("MSG_TYPE", msgType);
			message.put("MSG_PURPOSE", msgFunction);
			message.put("MBR_ID_OID", mbrOid);

			spout = ServiceExecuter.executeInNewTx(message);

			if (spout.existsKey("AUTH_ID_OID"))
				result = true;
			else
				throw new KSPException(ErrorConstants.MY04_errorCode, "");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return result;
	}

	/**
	 * Bildirim Sistemini çağıran servistir.
	 * 
	 * @param spin,orderIndex,errorCode,errorDescription
	 * @return void
	 * @throws KSPException
	 */

	public static void makeNotification(SP spin, String orderIndex,
			String errorCode, String errorDescription, boolean newTx) throws KSPException {

		SP spNotification = new SP();

		spNotification.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
		spNotification.putAll(spin);
		spNotification.put("ORDER_INDEX", orderIndex);
		spNotification.put("ERROR_CODE", errorCode);
		spNotification.put("ERROR_DETAILS", errorDescription);

		if (newTx)
			ServiceExecuter.executeInNewTx(spNotification);
		else
			ServiceExecuter.execute(spNotification);

	}

	public static SP call_ACCESS_CONTROL_PROCESS_MESSAGE(SP spIn, String purpose, String senderReference) throws KSPException {

		SP message = new SP();
		SP spout;
		try {
			message.setServiceName(MksServiceEnum.ACCESS_CONTROL_PROCESS_MESSAGE);
			message.put("RECEIVER", KSPConstants.MKK_CODE);
			if (spIn.existsKey("SENDER"))
				message.put("SENDER", spIn.getAsString("SENDER"));
			else
				message.put("SENDER", CSSession.getSession().getSessionParameter("CORE_USERNAME").toString());
			if (spIn.existsKey("SENDER_MEMBER"))
				message.put("SENDER_MEMBER", spIn.getAsString("SENDER_MEMBER"));
			else
				message.put("SENDER_MEMBER", CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString());
			if (spIn.existsKey("CORE_RC")) {
				message.put("XML", spIn.get("CORE_RC").toString());
				message.put("SIGN", spIn.get("CORE_SIGN").toString());
			}
			else {
				message.put("XML", "No SmartCard is present");
				message.put("SIGN", "");
			}
			message.put("PREPARATION_DATE", new MKKDateTime(true).toDateString());
			message.put("RECEIVED_DATE", new MKKDateTime(true).toDateString());
			message.put("SENDER_REFERENCE", senderReference);
			message.put("PURPOSE", purpose);
			message.put("VERSION", KSPConstants.VERSION);
			message.put("TYPE", KSPConstants.EMKT);

			spout = ServiceExecuter.executeInNewTx(message);

			message.put("MESSAGE_ID", spout.getAsString("MESSAGE_ID"));
			message.put("MESSAGE_OID", spout.getAsString("MESSAGE_OID"));
			message.put("SENDER_TYPE", spout.getAsString("SENDER_TYPE"));
			message.put("MSG_FUNCTION_OID", spout.getAsString("MSG_FUNCTION_OID"));
			message.put("MSG_CHANNEL", spout.getAsString("MSG_CHANNEL"));

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return message;
	}

	public static EmktDirectSecurityOps getEmktDirectSecurityOps(String objid) throws KSPException {
		EmktDirectSecurityOps emktDirect = null;
		try {
			Session session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select eds from EmktDirectSecurityOps eds where eds.objid = :objid ");
			query.setParameter("objid", objid);
			emktDirect = (EmktDirectSecurityOps) query.list().get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return emktDirect;
	}

}