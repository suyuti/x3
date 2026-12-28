package tr.com.mkk.ksp.bankrupt.internal;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.ListIterator;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.bankrupt.orm.Bankrupt;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.member.orm.Member;

/**
 * İflas işlemlerinde kullanılan ve diğer modüllere servis olarak verilmeyen fonksiyonları içerir.
 * 
 * @author hpekgoz
 */
@Component(name = MksComponent.Bankrupt)
public class BankruptUtil implements BankruptConstants, ErrorConstants {

	/**
	 * Durum kodu, gönderilen durum koduna eşit olan iflas kayıtlarını döner.
	 * 
	 * @param stat
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	public static List<Bankrupt> getBankruptsByStat(String stat) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<Bankrupt> query = session.createQuery("select br from Bankrupt as br where br.opStat =:opStat");
			query.setParameter("opStat", stat);
			query.setMaxResults(500);// KSP-5843
			return query.list();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new ArrayList<>();
	}

	public static List<?> getTasfiye(String regNoOid, String tasfiyeTipi, String islemTipi, String kayitDurumu) throws KSPException {
		Session session = null;
		List<?> list = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select tasfiye from Tasfiye tasfiye where tasfiye.regNoOid =:regNoOid and  "
					+ "tasfiye.tasfiyeTipi =:tasfiyeTipi and tasfiye.islemTipi =:islemTipi and tasfiye.kayitDurumu =:kayitDurumu ");
			query.setParameter("regNoOid", regNoOid);
			query.setParameter("tasfiyeTipi", tasfiyeTipi);
			query.setParameter("islemTipi", islemTipi);
			query.setParameter("kayitDurumu", kayitDurumu);
			list = query.list();
			return list;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return null;
	}

	/**
	 * Referansı ve Member Id gönderilen iflas işleminin detaylarını döner.
	 * 
	 * @param bankruptRefNo
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	public static Bankrupt getBankruptByRefNoAndMbrIdOrMbrIdOid(BigDecimal bankruptRefNo, String mbrId, String mbrIdOid) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			if(StringUtils.isNotEmpty(mbrId)) {
				Member member = BankruptUtil.getMember(mbrId);
				if(member!=null)
					mbrIdOid = member.getObjid();
			}				
			
			Query<Bankrupt> query = session.createQuery("select bankrupt from Bankrupt as bankrupt where bankrupt.bankruptRefNo =:bankruptRefNo and bankrupt.mbrIdOid =: mbrIdOid");
			query.setParameter("bankruptRefNo", bankruptRefNo);
			query.setParameter("mbrIdOid", mbrIdOid);
			
			List<Bankrupt> bankruptList = query.list();
			
			if (!bankruptList.isEmpty())
				return bankruptList.get(0);				
			
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return null;
	}

	/**
	 * OID'si gönderilen hesabın mevcut bakiyelerini döner.
	 * 
	 * @param accOid
	 * @return
	 * @throws KSPException
	 */
	public static SP getAccountBalances(String accOid) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.INSTRUCTION_GET_BALANCE);
		spIn.put("GET_ALL_BALANCES", true);
		spIn.put("ACCOUNT_OID", accOid);
		spIn.put("BALANCE_GREATER_THAN_ZERO", "");
		return ServiceExecuter.execute(spIn);
	}

	/**
	 * Talimat oluşturur.
	 * 
	 * @param date
	 * @param sdrMbrOid
	 * @param rcvMbrOid
	 * @param sdrAccOid
	 * @param rcvAccOid
	 * @param sdrSubAccOid
	 * @param rcvSubAccOid
	 * @param isinMicOid
	 * @param addDefCodeOid
	 * @param amount
	 * @param instCode
	 * @param msgIdOid
	 * @param msgSeqNo
	 * @return SP
	 * @throws KSPException
	 */
	public static SP createInstruction(String date,
			String sdrMbrOid,
			String rcvMbrOid,
			String sdrAccOid,
			String rcvAccOid,
			String sdrSubAccOid,
			String rcvSubAccOid,
			String isinMicOid,
			String addDefCodeOid,
			BigDecimal amount,
			String instCode,
			String msgIdOid,
			String msgSeqNo,
			String orderIndex,
			String msgSenderMember,
			String senderReference,
			String plListOid,
			String purpose) throws KSPException {
		try {
			String talimatId = getTalimatID();
			String today = new MKKDateTime(true).toDateString();

			MKKDateTime startDate = new MKKDateTime(true);
			MKKDateTime valorDate = new MKKDateTime(date);
			if (MKKDateTimeUtil.isBeforeDate(startDate, valorDate))
				startDate = valorDate;
			String startDateStr = startDate.toDateString();

			SP instSp = new SP();
			instSp.setServiceName(MksServiceEnum.MKK_INST_FIND_INST_CODE);
			instSp.put("MKK_INST_CODE", instCode);
			instSp = ServiceExecuter.execute(instSp);
			String instCodeOid = instSp.getAsString("MKK_INST_CODE_OID");

			SP spIn = new SP();
			spIn.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);

			spIn.put("MKK_INST_ID", talimatId);
			spIn.put("MKK_INST_SEQ_NO", Integer.toString(1));
			spIn.put("MKK_INST_CODE_OID", instCodeOid);
			spIn.put("MKK_INST_DATE", today);
			spIn.put("MKK_INST_ADD_DEF_CODE_OID", addDefCodeOid);
			spIn.put("MKK_INST_STATUS", KSPConstants.ANLIK);
			spIn.put("MKK_INST_TIME", new MKKDateTime(false).toTimeString());
			spIn.put("MKK_INST_AMOUNT", amount);
			spIn.put("MKK_INST_REMAINDER", amount);
			spIn.put("MKK_INST_START_DATE", startDateStr);
			spIn.put("MKK_INST_START_TIME", KSPConstants.DEFAULT_INST_START_TIME);
			spIn.put("MKK_INST_END_DATE", startDateStr);
			spIn.put("MKK_INST_END_TIME", KSPConstants.DEFAULT_INST_END_TIME);
			spIn.put("MKK_INST_PIECED", "Y");
			spIn.put("MKK_INST_PRIORITY", new BigDecimal("50"));
			spIn.put("MKK_INST_FROM_MEMBER_OID", sdrMbrOid);
			spIn.put("MKK_INST_TO_MEMBER_OID", rcvMbrOid);
			spIn.put("MKK_INST_FROM_ACC_OID", sdrAccOid);
			spIn.put("MKK_INST_TO_ACC_OID", rcvAccOid);
			spIn.put("MKK_INST_ISINMIC_OID", isinMicOid);
			spIn.put("MKK_INST_FROM_SUB_OID", sdrSubAccOid);
			spIn.put("MKK_INST_TO_SUB_OID", rcvSubAccOid);
			spIn.put("MKK_INST_CSD_PRIORITY", new BigDecimal("0"));
			if (!msgSeqNo.equals(""))
				spIn.put("MKK_INST_MSG_SEQ_NO", msgSeqNo);
			spIn.put("MKK_INST_MSG_ID_OID", msgIdOid);

			// KSP-6807
			// Onay işlemi yapıldığı zaman bütün hareketler bildirim sistemine
			// gönderilir.
			// İflas Onayında da, İflas Kaldırma Onayında da bildirime
			// gönderilecek.
			// talimatlar sadece Onay işleminde oluşturulduğu için ve bakiye
			// hareketleri
			// sadece talimatlarla yapıldığı için bildirime gönderme işlemi
			// talimat oluşturma işlemine eklendi. şimdilik tek noktadan kontrol
			// etmesi daha kolay
			SP spNotif = new SP();

			if (purpose.equals(GRANT_BANKRUPT_REMOVE)) {

				String custodianMemberCode = null;
				SP custodianMemberCodeSP = BankruptUtil.call_ACCOUNT_GET_MEMBER(rcvMbrOid, "", "");
				if (custodianMemberCodeSP.existsKey("MBR_ID"))
					custodianMemberCode = custodianMemberCodeSP.getAsString("MBR_ID");

				spNotif.put("CUSTODIAN_MEMBER_CODE", custodianMemberCode);
				spNotif.put("ACCOUNT_NO", getAccountNoFromOid(rcvAccOid));
				spNotif.put("SUBACCOUNT_CODE", getSubAccountFromOid(rcvSubAccOid));
			}
			else {

				String custodianMemberCode = null;
				SP custodianMemberCodeSP = BankruptUtil.call_ACCOUNT_GET_MEMBER(sdrMbrOid, "", "");
				if (custodianMemberCodeSP.existsKey("MBR_ID"))
					custodianMemberCode = custodianMemberCodeSP.getAsString("MBR_ID");

				spNotif.put("CUSTODIAN_MEMBER_CODE", custodianMemberCode);
				spNotif.put("ACCOUNT_NO", getAccountNoFromOid(sdrAccOid));
				spNotif.put("SUBACCOUNT_CODE", getSubAccountFromOid(sdrSubAccOid));
			}

			SP isinMicSp = getIsinMicFromOid(isinMicOid);
			spNotif.put("MIC", isinMicSp.getAsString("MIC"));
			spNotif.put("ISIN", isinMicSp.getAsString("ISIN"));

			spNotif.put("ADD_DEF_CODE", getAddDefCode(addDefCodeOid));
			spNotif.put("BAN_AMOUNT", amount);

			if (!plListOid.equals("")) {
				SP plSp = findPlListInformationByOid(plListOid);
				String plRcvMember = null;
				SP plRcvMemberSP = BankruptUtil.call_ACCOUNT_GET_MEMBER(plSp.getAsString("RCV_MEMBER"), "", "");
				if (plRcvMemberSP.existsKey("MBR_ID"))
					plRcvMember = plRcvMemberSP.getAsString("MBR_ID");
				spNotif.put("PL_RCV_MEMBER", plRcvMember);

				String plsenderMember = null;
				SP plsenderMemberSP = BankruptUtil.call_ACCOUNT_GET_MEMBER(plSp.getAsString("SENDER_MEMBER"), "", "");
				if (plsenderMemberSP.existsKey("MBR_ID"))
					plsenderMember = plsenderMemberSP.getAsString("MBR_ID");
				spNotif.put("PL_SENDER_MEMBER", plsenderMember);

				spNotif.put("PL_SENDER_ACCOUNT", getAccountNoFromOid(plSp.getAsString("SENDER_ACCOUNT")));
				spNotif.put("PL_REASON", plSp.getAsString("REASON"));
				spNotif.put("PL_REFERENCE", plSp.getAsString("CONTRACT_NO"));
			}
			else {
				if (purpose.equals(GRANT_BANKRUPT_REMOVE))
					spNotif.put("PL_RCV_MEMBER", KSPConstants.MKK_CODE);
			}

			BankruptUtil.makeNotification(spNotif, ErrorConstants._0000_errorCode, orderIndex, msgIdOid, msgSenderMember, purpose, KSPConstants.IFLAS_TASFIYE,
					senderReference, "", false);

			return ServiceExecuter.execute(spIn);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return null;
	}

	/**
	 * Talimat oluştururken kullanılacak olan TalimatId'yi üretir.
	 * 
	 * @return
	 * @throws KSPException
	 */
	private static final String getTalimatID() throws KSPException {
		try {
			// Take Talimat Id'si
			String talimatId = HibernateUtil.sequenceGenerator("SEQ_INSTRUCTION_ID");
			return talimatId;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return null;
	}

	/**
	 * Kodu bilinen AltHesabın OID'sini bulur.
	 * 
	 * @param subAccCode
	 * @return
	 * @throws KSPException
	 */
	public static String getSubAccountFromCode(String subAccCode) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_CODE);
		spIn.put("subAccCode", subAccCode);
		SP spOut = ServiceExecuter.execute(spIn);
		if (spOut.existsKey("subAccOid"))
			return spOut.getAsString("subAccOid");
		return null;
	}



	/**
	 * Ekrandan giriş yapan kullanıcının detay bilgilerini döner.
	 * 
	 * @param userCode
	 * @return
	 * @throws KSPException
	 */
	public static SP getDefinedUser(String userCode) throws KSPException {
		SP memSp = new SP();
		memSp.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
		memSp.put("USER_CODE", userCode);
		return ServiceExecuter.execute(memSp);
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
			if (errorCode.equals(_0000_errorCode))
				ServiceExecuter.execute(spNotification);
			else
				ServiceExecuter.executeInNewTx(spNotification);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	/**
	 * Yapılan işlemleri bildirim sistemine iletir.
	 * 
	 * @param spIn
	 * @param errorCode
	 * @param orderIndex
	 * @param messageOid
	 * @param senderMember
	 * @param purpose
	 * @throws KSPException
	 */
	public static void makeNotification(SP spIn, String errorCode, String orderIndex, String messageOid, String senderMember, String purpose,
			String msgType, String senderReference, String logNote, boolean newTx) throws KSPException {
		spIn.put("RECEIVER", KSPConstants.MKK_CODE);
		spIn.put("ERROR_CODE", errorCode);
		spIn.put("ORDER_INDEX", orderIndex);
		spIn.put("MESSAGE_OID", messageOid);
		spIn.put("TYPE", msgType);
		spIn.put("PURPOSE", purpose);
		spIn.put("SENDER_MEMBER", senderMember);
		spIn.put("SENDER_REFERENCE", senderReference);
		if (!logNote.equals(""))
			spIn.put("NOTES", logNote);
		spIn.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
		if (newTx)
			ServiceExecuter.executeInNewTx(spIn);
		else
			ServiceExecuter.execute(spIn);
	}


	public static SP call_ACCOUNT_GET_MEMBER(String oid, String accOid, String mbrId) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
		if (StringUtils.isNotEmpty(oid))
			spIn.put("OID", oid);
		if (StringUtils.isNotEmpty(accOid))
			spIn.put("ACC_OID", accOid);
		if (StringUtils.isNotEmpty(mbrId))
			spIn.put("MEMBER_ID", mbrId);
		SP spOut = ServiceExecuter.execute(spIn);

		return spOut;
	}


	/**
	 * OID'si verilen bir Hesabın HesapNosunu döner.
	 * 
	 * @param accOid
	 * @return
	 * @throws KSPException
	 */
	private static final String getAccountNoFromOid(String accOid) throws KSPException {
		if (accOid == null)
			return null;
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
		spIn.put("OID", accOid);
		SP spOut = ServiceExecuter.execute(spIn);
		if (spOut.existsKey("ACC_NO"))
			return spOut.getAsString("ACC_NO");
		return null;
	}

	/**
	 * OID'si bilinen AltHesabın kodunu bulur
	 * 
	 * @param oid
	 * @return
	 * @throws KSPException
	 */
	private static final String getSubAccountFromOid(String oid) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_OID);
		spIn.put("subAccOid", oid);
		return ServiceExecuter.execute(spIn).getAsString("subAccCode");
	}

	/**
	 * isinMicOid alır ve Isin ve Mic ile ilgili detay bilgilerini içeren SP döner.
	 * 
	 * @param isinMicOid
	 * @return
	 * @throws KSPException
	 */
	private static final SP getIsinMicFromOid(String isinMicOid) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
		spIn.put("ISIN_MIC_OID", isinMicOid);
		return ServiceExecuter.execute(spIn);
	}

	/**
	 * Oid'si verilen Ek tanımın kodunu döner.
	 * 
	 * @param addDefOid
	 * @return
	 * @throws KSPException
	 */
	private static final String getAddDefCode(String addDefOid) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.SECURITIES_GET_ADDITIONAL_DEF);
		spIn.put("ADD_DEF_OID", addDefOid);
		SP spOut = ServiceExecuter.execute(spIn);
		// ADDITIONAL DEFINITION tanımlı olmalı
		if (spOut.existsKey("ADD_DEF_CODE"))
			return spOut.getAsString("ADD_DEF_CODE");
		return null;
	}

	private static final SP findPlListInformationByOid(String plListOid) throws KSPException {
		SP plSp = new SP();
		plSp.put("PL_LIST_OID", plListOid);
		plSp.setServiceName(MksServiceEnum.MKK_RT_FIND_LIST_INFORMATION_BY_OID);

		return ServiceExecuter.execute(plSp);
	}

	/**
	 * Bir hesabın, bir IsinMic, ek tanım ve alt hesap için bakiyesini döner.
	 * 
	 * @param accOid
	 * @param subAccOid
	 * @param addDefOid
	 * @param isinMicOid
	 * @return
	 * @throws KSPException
	 */
	public static SP getAccountBalance(String mbrIdOid, String accOid, String subAccOid, String addDefOid, String isinMicOid) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.INSTRUCTION_GET_BALANCE);
		spIn.put("ACCOUNT_OID", accOid);
		spIn.put("MBR_ID_OID", mbrIdOid);
		spIn.put("SUBACCOUNT_OID", subAccOid);
		spIn.put("ISIN_MIC_OID", isinMicOid);
		spIn.put("ADD_DEF_CODE_OID", addDefOid);
		return ServiceExecuter.execute(spIn);
	}

	@MksService(serviceName = MksServiceEnum.SERVICE_IF_BANKRUPT_UPDATE_REGNO)
	public SP updateBankruptsByRegNo(SP spin) throws KSPException {
		SP spout = new SP();
		Session session = null;

		String oldRegNoOid = spin.getAsString("OLD_REGISTRY_NO_OID");
		String newRegNoOid = spin.getAsString("NEW_REGISTRY_NO_OID");
		boolean update = spin.get("UPDATE").toBoolean();

		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select br from Bankrupt as br " +
					"where br.opStat in (:opStats) " +
					"and br.invOid in (:invOids)");

			String[] opStats = { IF_STATUS_GIRIS, IF_STATUS_ONAY, IFLAS_KALDIRMA_KABUL_GIRIS };
			String[] invOids = { oldRegNoOid, newRegNoOid };
			query.setParameterList("opStats", opStats);
			query.setParameterList("invOids", invOids);
			List<?> list = query.list();

			if (list.size() > 0)
				spout.put("EXIST", true);
			else
				spout.put("EXIST", false);

			if (update) {
				query = session.createQuery("select br from Bankrupt as br " +
						"where br.opStat in (:updateOpStats) " +
						"and br.invOid = :oldRegNoOid ");
				query.setParameter("oldRegNoOid", oldRegNoOid);
				String[] updateOpStats = { IF_STATUS_IPTAL, IFLAS_KALDIRMA_IPTAL, IFLAS_KALDIRMA_KABUL_ONAY, IF_STATUS_REMOVED_BANKRUPT };
				query.setParameterList("updateOpStats", updateOpStats);
				list = query.list();
				for (int i = 0; i < list.size(); i++) {
					Bankrupt bankrupt = (Bankrupt) list.get(i);
					spout.put("TABLE", i, "OBJID", bankrupt.getObjid());
					bankrupt.setInvOid(newRegNoOid);
					session.update(bankrupt);
					session.flush();
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spout;
	}

	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.SERVICE_IF_BANKRUPT_IS_INVESTOR_HAS_RECORD)
	public SP isInvestorHasRecord(SP spin) throws KSPException {
		SP spout = new SP();
		String regNoOid = spin.getAsString("INV_OID");

		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select br from Bankrupt as br ");
			queryBuilder.append( "where br.opStat not in (:opStat_remove, :opStat_close)");
			queryBuilder.append("   and br.invOid = :regnoOid ");
			queryBuilder.append("   and br.operationCode = :opCode ");
			
			Query<Bankrupt> query = session.createQuery(queryBuilder.toString());
			query.setParameter("opStat_remove", IF_STATUS_REMOVED_BANKRUPT);
			query.setParameter("opStat_close", IF_STATUS_CLOSED_BANKRUPT);
			query.setParameter("regnoOid", regNoOid);
			query.setParameter("opCode", IF_OPERATION_CODE_IFLAS);
			
			spout.put("EXIST", !query.list().isEmpty());
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	
		return spout;
	}

	/**
	 * İşlev bazında kullanıcı yetki kontrolünü yapar.
	 * 
	 * @param userCode kullanıcı tipi
	 * @param mbrId üye kodu
	 * @param msgType mesaj tipi
	 * @param msgPurpose mesaj işlevi
	 * @return
	 * @throws KSPException
	 */
	public static SP call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(String userCode, String mbrId, String msgType, String msgPurpose) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
		spIn.put("USER_CODE", userCode);
		spIn.put("MBR_ID", mbrId);
		spIn.put("MSG_TYPE", msgType);
		spIn.put("MSG_PURPOSE", msgPurpose);
		return ServiceExecuter.execute(spIn);
	}

	/**
	 * Yatırımcıya ait hesap ve üye bilgilerini bulur.
	 * 
	 * @param invOid yatırımcı sicil oid
	 * @return liste halinde yatırımcıya ait hesaplar ve yatırımcının bağlı olduğu üyeler
	 * @throws KSPException
	 */
	public static List<?> getAccMbrByInvOid(String invOid) throws KSPException {

		Session session = null;
		try {
			session = HibernateUtil.getSession();

			Query<?> query = session.createQuery("select aim.account.objid,aim.memberByMbrIdOid.objid, " +
					"aim.memberByMbrIdOid.mbrId,aim.mbrAccNo " +
					"from AccsInMbr aim ,AccountIdentity accIdentity  " +
					"where aim.account.objid = accIdentity.account.objid and " +
					"accIdentity.investor.objid = :invOid and " +
					"aim.memberByMbrIdOid.memberStatus.mbrStatusCode != :memberStatus " +
					"order by aim.memberByMbrIdOid.mbrId,aim.mbrAccNo ");

			query.setParameter("invOid", invOid);
			query.setParameter("memberStatus", KSPConstants.MEMBER_STATUS_CLOSED);
			ArrayList outList = new ArrayList();
			ListIterator listIter = query.list().listIterator();
			while (listIter.hasNext()) {
				outList.add(listIter.next());
			}

			return outList;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return null;
	}
	
	/**
	 * 
	 * @param mbrId
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	public static Member getMember(String mbrId) throws KSPException {
		Member member = null;
		
		try {
			Session session = HibernateUtil.getSession();
			Query<Member> query = session.createQuery("select mbr from Member as mbr where mbr.mbrId = :mbrId");
			query.setParameter("mbrId", mbrId);
			List<Member> list = query.list();
			
			if (!list.isEmpty())
				member = list.get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return member;
	}
	
	@SuppressWarnings("unchecked")
	public static List<String> getAccDistinctMbrIdByInvOid(String invOid, String mbrId) throws KSPException {		
		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			
			queryBuilder.append("  select distinct aim.memberByMbrIdOid.mbrId           ");
			queryBuilder.append("    from AccsInMbr aim, AccountIdentity accIdentity,   ");
			queryBuilder.append("         Member mbr                                    ");
			queryBuilder.append("   where aim.account.objid = accIdentity.account.objid ");
			queryBuilder.append("     and accIdentity.investor.objid = :invOid          ");
			queryBuilder.append("     and mbr.objid = aim.memberByMbrIdOid              ");
			
			if(StringUtils.isNotEmpty(mbrId))
				queryBuilder.append(" and mbr.mbrId = :mbrId                            ");
			
			Query<String> query = session.createQuery(queryBuilder.toString());
			query.setParameter("invOid", invOid);
			
			if(StringUtils.isNotEmpty(mbrId))
				query.setParameter("mbrId", mbrId);			
			
			return query.list();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return Collections.emptyList();
	}

}