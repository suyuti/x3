package tr.com.mkk.ksp.pon.internal;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CORE_RC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CORE_SIGN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MIC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_FUNCTION;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PREPARATION_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RECEIVED_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RECEIVER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_RECEIVER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_REFERENCE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEND_OR_RECEIVE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SIGN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_USER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_USER_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_VERSION;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_XML;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ISSUE_LIMIT_NO;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MIC;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_STAT;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.HibernateException;
import org.hibernate.LockMode;
import org.hibernate.LockOptions;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.exception.DaoException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.EntityUtil;
import tr.com.mkk.ksp.common.GeneralParamUtil;
import tr.com.mkk.ksp.common.JdbcUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.intface.KSPParameterConstants;
import tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants;
import tr.com.mkk.ksp.common.orm.Currency;
import tr.com.mkk.ksp.common.orm.ExchangeRate;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.RemoteService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.ksp.pon.orm.BoardRegistrationFeeRatio;
import tr.com.mkk.ksp.pon.orm.OverseasExpOp;
import tr.com.mkk.ksp.pon.orm.PromotionDef;
import tr.com.mkk.ksp.pon.orm.PromotionRuOwner;
import tr.com.mkk.ksp.pon.orm.PublicOfferNotification;
import tr.com.mkk.ksp.pon.orm.PublicOfferTransfer;
import tr.com.mkk.ksp.pon.orm.PublicOfferUnknownTransfer;
import tr.com.mkk.ksp.securities.orm.Isin;
import tr.com.mkk.ksp.securities.orm.IsinsMic;
import tr.com.mkk.ksp.securities.orm.LmtIssueLimit;
import tr.com.mkk.ksp.securities.orm.LmtIssueLimitsIsinRel;
import tr.com.mkk.ksp.securities.orm.LmtIssueSubLimit;
import tr.com.mkk.ksp.securities.orm.LmtOperation;
import tr.com.mkk.ksp.securities.orm.LmtSecGroupItem;
import tr.com.mkk.ksp.securities.orm.Mic;
import tr.com.mkk.ksp.securities.orm.SecType;
import tr.com.mkk.ksp.securities.orm.SecurityEntry;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * İhraç ve Dağıtım işlemlerinde kullanılan servisler için yazılmış bir sınıftır.
 * 
 * @author vdogan
 * @ex-author cparlak
 * @ex-author merden
 *
 */

@Component(name = MksComponent.Pon)
public class PonUtil {

	private static final String GENERAL_PARAM_HA_SEC_CLASSES = "HA_TRANSFERABLE_SEC_CLASSES";
	private static final String GENERAL_PARAM_HA_ACC_CLASSES_PREFIX = "HA_TRANSFERABLE_ACC_CLASSES_";
	private static final String NO_SMARTCARD_IS_PRESENT 		   = "No SmartCard is present";

	/**
	 * Verilen Kullanıcının Kullanıcı tipini getiren servisi çağırır.
	 * 
	 * @param String Kullanıcı Kodu
	 * @return String Kullanıcı tipi
	 * @throws KSPException
	 */
	public static String call_ACCESS_CONTROL_GET_DEFINED_USER(String sender) throws KSPException {

		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
		spIn.put("USER_CODE", sender);
		return ServiceExecuter.execute(spIn).getAsString("USER_TYPE");
	}

	/**
	 * Bildirim Sistemini çağıran servistir.
	 * 
	 * @param spin,orderIndex,errorCode,errorDescription
	 * @return void
	 * @throws KSPException
	 */

	public static void call_NOTIFICATION(SP spin, String orderIndex, String errorCode, String errorDescription, boolean newTx) throws KSPException {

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

	/**
	 * Verilen talimat kodunun talimat kod oid'sini getiren servisi çağırır.
	 * 
	 * @param instCode
	 * @return SP
	 * @throws KSPException
	 */
	public static SP call_FIND_INSTRUCTION_CODE_OID_FROM_CODE(String instCode) throws KSPException {
		SP instructionCodeSP = new SP();
		instructionCodeSP.setServiceName(MksServiceEnum.MKK_INST_FIND_INST_CODE);
		instructionCodeSP.put("MKK_INST_CODE", instCode);
		SP instructionCodeOutSP = ServiceExecuter.execute(instructionCodeSP);
		if (instructionCodeOutSP.isEmpty()) {
			throw new KSPException(ErrorConstants.TM258_errorCode, instCode + " ile tanımlı talimat tipi tanımlı değil.");
		}
		return instructionCodeOutSP;
	}

	/**
	 * Verilen althesap kodunun tanımlı olup olmadığını test etmek için kullanılır.
	 * 
	 * @param subAccountCode
	 * @return SP
	 * @throws KSPException
	 */
	public static SP call_GET_SUBACCOUNT_SERVICE_BY_CODE(String subAccountCode) throws KSPException {
		SP subAccountSP = new SP();
		subAccountSP.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_CODE);
		subAccountSP.put("subAccCode", subAccountCode);
		SP subAccountOutSP = ServiceExecuter.execute(subAccountSP);

		if (subAccountOutSP.isEmpty()) {
			throw new KSPException(ErrorConstants.Y001_errorCode, subAccountCode + " kodu ile tanımlı alt hesap türü bulunamadı.");
		}
		return subAccountOutSP;
	}

	/**
	 * İletilen reference numarasından PublicOfferNotification objesini geri döndürür... Sistemde kayıt bulamazsa KSPException throw eder..Değer bulamazsa null döndürmez...
	 * 
	 * @param referenceNumber
	 * @return PublicOfferNotification
	 */
	public static PublicOfferNotification getPonInfoFromRerenceNumber(BigDecimal referenceNumber) throws KSPException {
		Session session = null;
		PublicOfferNotification result = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("from PublicOfferNotification as pon " +
					"where pon.publicOfferReferenceNumber=:referenceNumber ");

			query.setParameter("referenceNumber", String.valueOf(referenceNumber));
			query.setMaxResults(1);
			query.uniqueResult();

			List it = query.list();
			if (it.isEmpty() || (it.get(0) == null)) {
				throw new KSPException(ErrorConstants.TM119_errorCode, "İlgili emrin sistemde kaydı bulunamadı");
			}

			result = (PublicOfferNotification) it.get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	
		return result;
	}

	public static OverseasExpOp getInfoFromRerenceNumber(BigDecimal referenceNumber) throws KSPException {
		Session session = null;
		OverseasExpOp result = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("from OverseasExpOp as o " +
					"where o.reference=:referenceNumber ");

			query.setParameter("referenceNumber", String.valueOf(referenceNumber));
			query.setMaxResults(1);
			query.uniqueResult();

			List it = query.list();
			if (it.isEmpty() || (it.get(0) == null)) {
				throw new KSPException(ErrorConstants.TM119_errorCode, "İlgili emrin sistemde kaydı bulunamadı");
			}

			result = (OverseasExpOp) it.get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return result;
	}

	public static OverseasExpOp getInfoFromRefNo(BigDecimal referenceNumber) throws KSPException {
		Session session = null;
		OverseasExpOp result = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("from OverseasExpOp as o " +
					"where o.reference=:refNo ");
			query.setParameter("refNo", String.valueOf(referenceNumber));
			query.setMaxResults(1);
			query.uniqueResult();

			List it = query.list();
			if (it.isEmpty() || (it.get(0) == null)) {
				throw new KSPException(ErrorConstants.TM119_errorCode, "İlgili emrin sistemde kaydı bulunamadı");
			}

			result = (OverseasExpOp) it.get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return result;
	}

	/**
	 * İletilen reference numarasından PublicOfferUnknownTransfer objesini geri döndürür... Sistemde kayıt bulamazsa KSPException throw eder..Değer bulamazsa null döndürmez...
	 * 
	 * @param referenceNumber
	 * @return PublicOfferUnknownTransfer
	 */
	public static PublicOfferUnknownTransfer getUnknownPonInfoFromReferenceNumber(BigDecimal referenceNumber) throws KSPException {

		Session session = null;
		PublicOfferUnknownTransfer result = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("from PublicOfferUnknownTransfer as pon " +
					"where pon.unknownTransferReferenceNumber=:referenceNumber ");

			query.setParameter("referenceNumber", String.valueOf(referenceNumber));

			query.setMaxResults(1);
			List it = query.list();
			if (it.isEmpty() || (it.get(0) == null)) {
				throw new KSPException(ErrorConstants.TM185_errorCode, "İlgili emrin sistemde kaydı bulunamadı");
			}

			session.flush();
			result = (PublicOfferUnknownTransfer) it.get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return result;
	}

	/**
	 * Onay durumundaki toplam İlk Halka Arz adetini MIC + ISIN + EK tanım için döndürür... Sistemde kayıt bulamazsa KSPException throw eder..Değer bulamazsa null döndürmez...
	 * 
	 * @param referenceNumber
	 * @return BigDecimal
	 */
	public static BigDecimal getPonSupplyAmount(
			String isinMicOid) throws KSPException {

		Session session = null;
		BigDecimal supplyAmount = new BigDecimal(0);
		BigDecimal result = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery(
					"select sum(pon.publicOfferAmount) from PublicOfferNotification pon where pon.isinMicOid=:isinMicOid and pon.stateCode=:stateCode");
			query.setParameter("isinMicOid", isinMicOid);
			query.setParameter("stateCode", KSPConstants.ORDER_STATUE_CONFIRM);

			List it = query.list();
			if (it.isEmpty() || (it.get(0) == null)) {
				return supplyAmount;
			}
			session.flush();
			result = (BigDecimal) it.get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return result;
	}

	/**
	 * İletilen reference numarasından PublicOfferTransfer objesini geri döndürür... Sistemde kayıt bulamazsa KSPException throw eder..Değer bulamazsa null döndürmez...
	 * 
	 * @param referenceNumber
	 * @return PublicOfferTransfer
	 */
	public static PublicOfferTransfer getPonTransferInfoFromRerenceNumber(String referenceNumber, String transferFlag) throws KSPException {

		Session session = null;
		PublicOfferTransfer result = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("from PublicOfferTransfer as pon " +
					"where pon.publicOfferReferenceNumber=:referenceNumber " +
					"and pon.transferFlag=:transferFlag");

			query.setParameter("referenceNumber", String.valueOf(referenceNumber));
			query.setParameter("transferFlag", transferFlag);

			query.setMaxResults(1);
			List it = query.list();
			if (it.isEmpty() || (it.get(0) == null)) {
				if (transferFlag.equals(PonConstants.PON_TRANSFER_NEW)) {
					throw new KSPException(ErrorConstants.TM133_errorCode, "İlgili emrin sistemde kaydı bulunamadı");
				}
				else {
					throw new KSPException(ErrorConstants.TM178_errorCode, "İlgili emrin sistemde kaydı bulunamadı");
				}
			}
			session.flush();
			result = (PublicOfferTransfer) it.get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	
		return result;
	}

	/**
	 * PON için verilecek reference numarasını iletir. reference numarası üretemezse -1 döndürür...
	 * 
	 * @param
	 * @return String
	 */
	public static String createNewReferenceNumber() throws KSPException {
		String talimatId = null;
		try {
			// Take Talimat Id'si
			talimatId = HibernateUtil.sequenceGenerator("SEQ_PUBLIC_OFF_REF_NO");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return talimatId;
	}

	/**
	 * PON için verilecek reference numarasını iletir. reference numarası üretemezse -1 döndürür...
	 * 
	 * @param
	 * @return String
	 */
	public static String createNewReferenceNumber(String sequenceParamName) throws KSPException {
		String sequenceValue = null;
		try {
			sequenceValue = HibernateUtil.sequenceGenerator(sequenceParamName);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return sequenceValue;
	}

	/**
	 * Mesajı gönderen kullanıcının bilgilerini yetki kontrolüne gönderir.
	 * 
	 * @param orderSP
	 * @return
	 */
	public static void call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(SP orderSP) throws KSPException {
		String userCode = orderSP.getAsString("USER_CODE");
		String msgType = orderSP.getAsString("MSG_TYPE");
		String msgPurpose = orderSP.getAsString("MSG_PURPOSE");
		String mbrId = orderSP.existsKey("MBR_ID") ? orderSP.getAsString("MBR_ID") : "";
		String mbrIdOid = orderSP.existsKey("MBR_ID_OID") ? orderSP.getAsString("MBR_ID_OID") : "";
		call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(userCode, msgType, msgPurpose, mbrId, mbrIdOid, true);

	}

	/**
	 * Mesajı gönderen kullanıcının bilgilerini yetki kontrolüne gönderir.
	 * 
	 * @param orderSP
	 * @return
	 */
	public static final SP call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(String userCode, String msgType, String msgPurpose, String mbrId, String mbrIdOid, boolean throwExc)
			throws KSPException {
		SP spout = null;
		try {
			SP message = new SP();
			message.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
			message.put("USER_CODE", userCode);
			message.put("MSG_TYPE", msgType);
			message.put("MSG_PURPOSE", msgPurpose);
			if (StringUtils.isNotEmpty(mbrIdOid))
				message.put("MBR_ID_OID", mbrIdOid);
			else if (StringUtils.isNotEmpty(mbrId))
				message.put("MBR_ID", mbrId);

			spout = ServiceExecuter.execute(message);

			if (!spout.existsKey("AUTH_ID_OID") && throwExc) {
				throw new KSPException(ErrorConstants.MY04_errorCode, "Mesajı gönderenin ilgili kurumdan bu işlemi yapmaya yetkisi yoktur");
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spout;
	}

	/**
	 * WebService Kanalından gelen Halka Arz İşlemleri için ilgili servisleri çağırır.
	 * 
	 * @param spout,orderIndex,referenceNumber,relatedOrderNo,description, serviceName,checkFlag
	 * @return
	 */

	public static void call_SERVICE_PON_FOR_WS(SP spout,
			String orderIndex,
			String referenceNumber,
			String relatedOrderNo,
			String description,
			MksServiceEnum serviceName,
			String checkFlag) throws KSPException {
		SP orderSP = new SP();
		try {
			orderSP.putAll(spout);
			orderSP.put(PonConstants.PON_ORDER_INDEX, orderIndex);
			orderSP.put(PonConstants.PON_OFFER_REFERENCE_NUMBER, referenceNumber);
			orderSP.put("DESCRIPTION", description);
			orderSP.put("CHECK_FLAG", checkFlag);
			orderSP.setServiceName(serviceName);
			ServiceExecuter.execute(orderSP);
		}
		catch (KSPException e) {
			ExceptionHandler.throwException(e);
		}
	}

	/**
	 * Web için onaylanmış Halka Arzları sunan servis input PON_ISSUER_MEMBER_CODE PON_ISIN PON_MIC PON_ADDITIONAL_DEF_CODE PON_PROCESS_DATE_END PON_PROCESS_DATE_BEGIN PON_OFFER_AMOUNT_SMALL
	 * PON_OFFER_AMOUNT_BIG
	 * 
	 * output LIST tablo yapisinda PON_OFFER_REFERENCE_NUMBER PON_ISSUER_MEMBER_CODE PON_ISIN PON_MIC PON_ADDITIONAL_DEF_CODE PON_OFFER_AMOUNT PON_PROCESS_DATE
	 */
	@RemoteService
	@MksService(serviceName = MksServiceEnum.PON_APPROVED_TRANSFER_WEB)
	public SP getOfferList(SP inBag) throws KSPException {
		SP bag = new SP();
		Session session = null;
		try {

			boolean activeIsins = inBag.existsKey("ACTIVE_ISINS_ONLY");
			session = HibernateUtil.getSession();

			Query<?> query = session.createQuery("select pon.publicOfferReferenceNumber,mb.mbrId,im.isin.isin,im.mic.mic,sad.addDefCode," +
					"pon.publicOfferAmount,pon.processDate, im.isin.capital, im.isin.regCapitalCeiling," +
					"im.exchCode, im.groupCode , pon.explanation, pon.opType,im.isin.ivrCode,sad.addDefDesc, im.isin.isinDesc " +
					"from PublicOfferNotification as pon,Member as mb,IsinsMic as im,SecAdditionalDef as sad,MbrIssueClass mic  " +
					"where pon.issuerMbrCodeOid=mb.objid " +
					"and pon.isinMicOid=im.objid " +
					"and mic.test = 'N' " +
					"and mb.objid =mic.member.objid " +
					"and pon.addDefCodeOid=sad.objid " +
					"and mb.mbrId like :issuerMbrCode " +
					"and im.isin.isin like :isin " +
					"and im.mic.mic like :mic " +
					"and sad.addDefCode like :addDefCode " +
					"and pon.stateCode in ('ON', 'KO') " +
					"and pon.processDate between to_date(:startDate,'YYYYMMDD') and to_date(:endDate,'YYYYMMDD') " +
					"and pon.publicOfferAmount between :startAmount and :endAmount " +
					(activeIsins ? " and im.secStat = :secStat " : "") +
					"order by pon.publicOfferReferenceNumber");

			query.setParameter("issuerMbrCode", inBag.get(PonConstants.PON_ISSUER_MEMBER_CODE).toString() + "%");
			query.setParameter("isin", inBag.get(PonConstants.PON_ISIN).toString() + "%");
			query.setParameter("mic", inBag.get(PonConstants.PON_MIC).toString() + "%");
			query.setParameter("addDefCode", inBag.get(PonConstants.PON_ADDITIONAL_DEF_CODE).toString() + "%");

			if (inBag.get(PonConstants.PON_PROCESS_DATE_BEGIN).toString().equals("")) {
				query.setParameter("startDate", new MKKDateTime(true).toDateString());
			}
			else {
				query.setParameter("startDate", inBag.get(PonConstants.PON_PROCESS_DATE_BEGIN).toString());
			}

			if (inBag.get(PonConstants.PON_PROCESS_DATE_END).toString().equals("")) {
				query.setParameter("endDate", new MKKDateTime(9999, 12, 31).toString());
			}
			else {
				query.setParameter("endDate", inBag.get(PonConstants.PON_PROCESS_DATE_END).toString());
			}

			if (inBag.get(PonConstants.PON_OFFER_AMOUNT_SMALL).toString().equals("")) {
				query.setParameter("startAmount", new BigDecimal(0));
			}
			else {
				query.setParameter("startAmount", inBag.get(PonConstants.PON_OFFER_AMOUNT_SMALL).toBigDecimal());
			}

			if (inBag.get(PonConstants.PON_OFFER_AMOUNT_BIG).toString().equals("")) {
				query.setParameter("endAmount", new BigDecimal(99999999));
			}
			else {
				query.setParameter("endAmount", inBag.get(PonConstants.PON_OFFER_AMOUNT_BIG).toBigDecimal());
			}

			if (activeIsins) {
				query.setParameter("secStat", KSPConstants.AKTIF);
			}

			List list = query.list();
			for (int i = 0; i < list.size(); i++) {
				Object[] row = (Object[]) list.get(i);
				bag.put("LIST", i, PonConstants.PON_OFFER_REFERENCE_NUMBER, row[0].toString());
				bag.put("LIST", i, PonConstants.PON_ISSUER_MEMBER_CODE, row[1].toString());
				bag.put("LIST", i, PonConstants.PON_ISIN, row[2] != null ? row[2].toString() : "");
				bag.put("LIST", i, PonConstants.PON_MIC, row[3] != null ? row[3].toString() : "");
				bag.put("LIST", i, PonConstants.PON_ADDITIONAL_DEF_CODE, row[4] != null ? row[4].toString() : "");
				bag.put("LIST", i, PonConstants.PON_OFFER_AMOUNT, row[5] != null ? row[5].toString() : "");
				bag.put("LIST", i, PonConstants.PON_PROCESS_DATE, row[6] != null ? row[6].toString() : "");
				bag.put("LIST", i, "CAPITAL", row[7] != null ? row[7].toString() : "");
				bag.put("LIST", i, "REG_CAPITAL_CEILING", row[8] != null ? row[8].toString() : "");
				bag.put("LIST", i, "EXCH_CODE", row[9] != null ? row[9].toString() : "");
				bag.put("LIST", i, "GROUP_CODE", row[10] != null ? row[10].toString() : "");
				bag.put("LIST", i, "DESCRIPTION", row[11] != null ? row[11].toString() : "");
				bag.put("LIST", i, "OP_TYPE", row[12] != null ? row[12].toString() : "");
				bag.put("LIST", i, "IVR_CODE", row[13] != null ? row[13].toString() : "");
				bag.put("LIST", i, "ADD_DEF_DESC", row[14] != null ? row[14].toString() : "");
				bag.put("LIST", i, "ISIN_DESC", row[15] != null ? row[15].toString() : "");
				bag.put("LIST", i, "SEC_CLASS_CODE", "");
				if (null != row[2]) {
					SP spSecClass = new SP();
					spSecClass.put("ISIN", row[2].toString());
					spSecClass.setServiceName(MksServiceEnum.SEC_GET_SEC_CLASS);
					spSecClass = ServiceExecuter.execute(spSecClass);
					bag.put("LIST", i, "SEC_CLASS_CODE", spSecClass.existsKey("SEC_CLASS_CODE") ? spSecClass.getAsString("SEC_CLASS_CODE") : "");
				}
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return bag;
	}

	/**
	 * userCode u verilen kullanıcının kullanıcı tipini döner.h
	 * 
	 * @param userCode
	 * @return
	 * @throws KSPException
	 */
	public static String getUserTypeByUserCode(String userCode) throws KSPException {
		String userType = "";
		try {
			SP temp = new SP();
			temp.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
			temp.put("USER_CODE", userCode);
			temp = ServiceExecuter.execute(temp);
			if (temp.existsKey("USER_TYPE"))
				userType = temp.getAsString("USER_TYPE");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return userType;
	}

	/**
	 * Gönderilen kıymete ve hesap sınıfına göre virman yapılabilirliği kontrol eden metot.
	 * 
	 * Virman yapılabilirlik kontrolü için önce kıymete ait kıymet sınıfının genel parametrede tanımlı kıymet sınıfları arasında olup olmadığına bakılır. Eğer tanımlıysa hesap sınıfının ilgili kıymet
	 * sınıfına ait genel parametrede tanımlanmış hesap sınıfları arasında olup olmadığına bakılır. Tanımlıysa işleme kaldığı yerden devam edilir.
	 * 
	 * @param isinMicOid kıymet kodu
	 * @param secClassCode kıymet sınıfı
	 * @return
	 * @throws KSPException
	 */
	public static void controlHATransference(String isinMicOid, String accClassCode) throws KSPException {
		// -------------------------
		// Kıymet sınıfı çekilir
		// -------------------------
		SP secClassSP = new SP();
		secClassSP.setServiceName(MksServiceEnum.SECURITIES_GET_SEC_CLASS_CODE_OID_BY_ISIN_MIC_OID);
		secClassSP.put("ISIN_MIC_OID", isinMicOid);
		SP secClassSPOut = ServiceExecuter.execute(secClassSP);

		String secClassCode = "";
		String secClassDesc = "";
		if (!(null == secClassSPOut || secClassSPOut.isEmpty())) {
			secClassCode = secClassSPOut.existsKey("SEC_CLASS_CODE") ? secClassSPOut.getAsString("SEC_CLASS_CODE") : "";
			secClassDesc = secClassSPOut.existsKey("SEC_CLASS_DESC") ? secClassSPOut.getAsString("SEC_CLASS_DESC") : "";
		}
		if ("".equals(secClassCode) || "".equals(secClassDesc))
			MkkLogger.log(MkkLevel.INFO, "Kiymet sinifi tanimli degil.");

		// ------------------------------------------------------------------------
		// Kıymet sınıfı genel parametrede tanımlıysa hesap sınıfı kontrolü
		// yapılır.
		// ------------------------------------------------------------------------
		if (GeneralParamUtil.hasKeyCodeInGeneralParam(secClassCode, GENERAL_PARAM_HA_SEC_CLASSES)) {
			// ----------------------------------------------------------------------------------------------------------------------
			// Hesap sınıfı, ilgili kıymet sınıfının genel parametresinde
			// tanımlı hesap sınıfları içindeyse işleme devam edilir
			// ----------------------------------------------------------------------------------------------------------------------
			if (!GeneralParamUtil.hasKeyCodeInGeneralParam(accClassCode, GENERAL_PARAM_HA_ACC_CLASSES_PREFIX + secClassCode)) {
				String accClassCodes = CacheUtil.getGeneralParamByKeyCode(GENERAL_PARAM_HA_ACC_CLASSES_PREFIX + secClassCode, "").getKeyValue();
				throw new KSPException(ErrorConstants.TM840_errorCode,
						"Kıymet Sınıfı (Kiymet_Sinif_Aciklama) ise Hesap Sınıfı (Hesap_Sinif_No) olmalıdır.",
						new String[] { secClassDesc, accClassCodes });
			}
		}
		else
			throw new KSPException(ErrorConstants.TM830_errorCode,
					"Kıymet Sınıfı (Kıymet Sınıf  Açıklaması) Virman yapılabilir Kıymet Sınıfları listesinde tanımlı olmalıdır.",
					new String[] { secClassDesc });
	}

	public static SP getMemberSP(String mbrId, String mbrIdOid) throws Exception {

		SP spMember = new SP();
		spMember.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);

		if (StringUtils.isNotEmpty(mbrId))
			spMember.put("MEMBER_ID", mbrId);
		else if (StringUtils.isNotEmpty(mbrIdOid))
			spMember.put("OID", mbrIdOid);

		return ServiceExecuter.execute(spMember);
	}

	public static SP getAccountSP(String csdAccIdOid) throws Exception {
		SP request = new SP();
		request.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
		request.put("OID", csdAccIdOid);
		return ServiceExecuter.execute(request);
	}

	public static SP getAccount(String memberId, String accNo) throws KSPException {
		SP accSP = new SP();
		accSP.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
		accSP.put("MEMBER_ID", memberId);
		accSP.put("ACC_NO", accNo);
		accSP = ServiceExecuter.execute(accSP);
		return accSP;
	}

	public static SP getIsinMicSP(String isinMicOid) throws Exception {
		SP request = new SP();
		request.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
		request.put("ISIN_MIC_OID", isinMicOid);
		return ServiceExecuter.execute(request);
	}

	public static SP getIsinMicSPByIsin(String isin) throws KSPException {
		SP request = new SP();
		request.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
		request.put("ISIN", isin);
		return ServiceExecuter.execute(request);
	}

	public static SP getAddDefSP(String addDefCode, String addDefOid) throws Exception {
		SP request = new SP();
		request.setServiceName(MksServiceEnum.SECURITIES_GET_ADDITIONAL_DEF);

		if (StringUtils.isNotEmpty(addDefCode))
			request.put("ADD_DEF_CODE", addDefCode);
		else if (StringUtils.isNotEmpty(addDefOid))
			request.put("ADD_DEF_OID", addDefOid);

		return ServiceExecuter.execute(request);
	}

	public static String find_PURPOSE_FOR_PON(String button) {
		String purpose = "";

		if (button.equals(PonConstants.PON_AURORA_BUTTON_STATE_NEW_ENTRY)) {
			purpose = PonConstants.PURPOSE_NEW_PON;
		}
		else if (button.equals(PonConstants.PON_AURORA_BUTTON_STATE_CONFIRM)) {
			purpose = PonConstants.PURPOSE_CONFIRM_PON;
		}
		else if (button.equals(PonConstants.PON_AURORA_BUTTON_STATE_CANCEL)) {
			purpose = PonConstants.PURPOSE_CANCEL_PON;
		}
		else if (button.equals(PonConstants.PON_AURORA_BUTTON_STATE_UPDATE)) {
			purpose = PonConstants.PURPOSE_UPDATE_PON;
		}
		else if (button.equals(PonConstants.PON_AURORA_BUTTON_STATE_DELETE)) {
			purpose = PonConstants.PURPOSE_DELETE_PON;
		}
		else if (button.equals(PonConstants.PON_AURORA_BUTTON_STATE_ACCEPT)) {
			purpose = PonConstants.PURPOSE_ACCEPT_PON;
		}
		else if (button.equals(PonConstants.PON_AURORA_BUTTON_STATE_FIRST_ACCEPT)) {
			purpose = PonConstants.PURPOSE_FIRST_ACCEPT_PON;
		}
		else if (button.equals(PonConstants.PON_AURORA_BUTTON_STATE_REFUSE)) {
			purpose = PonConstants.PURPOSE_REFUSE_PON;
		}
		else if (button.equals(PonConstants.PON_AURORA_BUTTON_STATE_FIRST_REFUSE)) {
			purpose = PonConstants.PURPOSE_FIRST_REFUSE_PON;
		}

		else if (button.equals(PonConstants.PON_AURORA_BUTTON_STATE_POOL_ACCOUNT_TRANSFER)) {
			purpose = PonConstants.PURPOSE_TRANSFER_TO_ISSUER_POOL_ACCOUNT_PON;
		}

		return purpose;

	}

	public static String find_PURPOSE_FOR_UNKNOWN_PON_TRANSFER(String button) {
		String purpose = "";

		if (button.equals(PonConstants.PON_AURORA_BUTTON_STATE_NEW_ENTRY)) {
			purpose = PonConstants.PURPOSE_NEW_UNKNOWN_TRANSFER;
		}
		else if (button.equals(PonConstants.PON_AURORA_BUTTON_STATE_CONFIRMATION)) {
			purpose = PonConstants.PURPOSE_CONFIRM_UNKNOWN_TRANSFER;
		}
		else if (button.equals(PonConstants.PON_AURORA_BUTTON_STATE_CANCEL)) {
			purpose = PonConstants.PURPOSE_CANCEL_UNKNOWN_TRANSFER;
		}
		return purpose;

	}

	public static String find_PURPOSE_FOR_PON_TRANSFER(String button, String orderType) {
		String purpose = "";

		if (orderType.equals(PonConstants.PON_TRANSFER_NEW)) {
			if (button.equals(PonConstants.PON_AURORA_BUTTON_STATE_NEW_ENTRY)) {
				purpose = PonConstants.PURPOSE_NEW_PON_TRANSFER;
			}
			else if (button.equals(PonConstants.PON_AURORA_BUTTON_STATE_CONFIRMATION)) {
				purpose = PonConstants.PURPOSE_CONFIRM_PON_TRANSFER;
			}
			else if (button.equals(PonConstants.PON_AURORA_BUTTON_STATE_CANCEL)) {
				purpose = PonConstants.PURPOSE_CANCEL_PON_TRANSFER;
			}
		}
		else {
			if (button.equals(PonConstants.PON_AURORA_BUTTON_STATE_NEW_ENTRY)) {
				purpose = PonConstants.PURPOSE_CANCEL_PON_TRANSFER_ENTRY;
			}
			else if (button.equals(PonConstants.PON_AURORA_BUTTON_STATE_CONFIRMATION)) {
				purpose = PonConstants.PURPOSE_CANCEL_PON_TRANSFER_ENTRY_CONFIRM;
			}
			else if (button.equals(PonConstants.PON_AURORA_BUTTON_STATE_CANCEL)) {
				purpose = PonConstants.PURPOSE_CANCEL_PON_TRANSFER_ENTRY_CANCEL;
			}
		}

		return purpose;

	}

	public static SP call_ACCOUNT_VALIDATE_MEMBER(String mbrId,
			String userType, String msgType, String msgFunc, String sendRcv,
			String mic) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);
		spIn.put("MEMBER_ID", mbrId);
		spIn.put("USER_TYPE", userType);
		spIn.put("MSG_TYPE", msgType);
		spIn.put("MSG_FUNCTION", msgFunc);
		spIn.put("SEND_OR_RECEIVE", sendRcv);
		spIn.put("MIC_CODE", mic);
		return ServiceExecuter.execute(spIn);
	}

	/**
	 * Gönderilen kıymet bilgilerine göre o kıymetin geçerliliğini kontrol edip ilgili kıymete ait objid'yi çeken metot.
	 * 
	 * @param isin ISIN bilgisi.
	 * @param mic MIC bilgisi.
	 * @param userType Kullanıcı tipi bilgisi.
	 * @param msgType Mesaj tipi bilgisi.
	 * @param msgFunc Mesaj fonksiyon bilgisi.
	 * @return isinOutSP İlgili ISIN'in uygunluğunu ve sistemde kaydının olup olmadığının bilgisini içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws KSPException
	 * @see tr.com.mkk.ksp.securities.internal.SecuritiesUtil#validateIsinMic(SP) Gönderilen kıymet bilgilerine göre o kıymetin geçerliliğini kontrol edip ilgili kıymete ait objid'yi çeken
	 *      metot(servis ismi : SECURITIES_VALIDATE_ISIN_MIC)
	 */
	public static SP validateISIN(String isin, String mic, String userType, String msgType, String msgFunc) throws KSPException {
		SP isinSP = new SP();
		isinSP.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_ISIN_MIC);
		isinSP.put("ISIN", isin);
		isinSP.put("MIC", mic);
		isinSP.put("USER_TYPE", userType);
		isinSP.put("MSG_TYPE", msgType);
		isinSP.put("MSG_FUNCTION", msgFunc);

		return ServiceExecuter.execute(isinSP);
	}

	@SuppressWarnings("unchecked")
	public static SP getPromotionDefs(String promoRef, String promoType) throws KSPException {
		SP spOut = new SP();
		try {
			Session session = HibernateUtil.getSession();

			String queryStr = "select pd from PromotionDef pd where pd.promotionReference =:promoRef and pd.promotionType =:promoType ";
			Query<PromotionDef> query = session.createQuery(queryStr);
			query.setParameter("promoRef", promoRef);
			query.setParameter("promoType", promoType);

			List<PromotionDef> promoDeflist = query.list();
			if(promoDeflist.isEmpty())
				throw new KSPException(ErrorConstants.HA69_errorCode, "İlgili referansa ait promosyon bilgisi bulunamamıştır");

			PromotionDef promoDef = promoDeflist.get(0);
			spOut.put("ISIN_MIC_OID", promoDef.getIsinMicOid());
			spOut.put("PROMOTION_INV_TYPES", promoDef.getPromotionInvTypes());
			spOut.put("REQUEST_START_DATE", StringUtils.defaultIfEmpty(promoDef.getRequestStartDate(), ""));
			spOut.put("REQUEST_END_DATE", StringUtils.defaultIfEmpty(promoDef.getRequestEndDate(), ""));
			spOut.put("HOLD_START_DATE", MKKDateTimeUtil.formatAsMKKDate(promoDef.getHoldStartDate()));
			spOut.put("HOLD_END_DATE", MKKDateTimeUtil.formatAsMKKDate(promoDef.getHoldEndDate()));
			spOut.put("BNS_SDR_MBR_OID", promoDef.getBonusSdrMbrIdOid());
			spOut.put("BNS_SDR_CSD_ACC_OID", promoDef.getBonusSdrCsdAccIdOid());
			spOut.put("OP_STAT", promoDef.getOpStat());

			MKKDateTime today = new MKKDateTime(true);

			if ((StringUtils.isNotEmpty(promoDef.getRequestStartDate())
					&& (MKKDateTimeUtil.isAfterDate(today, new MKKDateTime(promoDef.getRequestStartDate())) || MKKDateTimeUtil.isEqualsDate(today, new MKKDateTime(promoDef.getRequestStartDate())))) &&
					(StringUtils.isNotEmpty(promoDef.getRequestEndDate()) && (MKKDateTimeUtil.isBeforeDate(today, new MKKDateTime(promoDef.getRequestEndDate()))
							|| MKKDateTimeUtil.isEqualsDate(today, new MKKDateTime(promoDef.getRequestEndDate()))))) {
				spOut.put("IS_DATE_INTERVAL", true);
			}
			else {
				spOut.put("IS_DATE_INTERVAL", false);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spOut;
	}

	@SuppressWarnings("unchecked")
	public static SP getPromotionRuOwner(String promoRef, String registryNoOid) throws KSPException {
		SP spOut = new SP();
		try {
			Session session = HibernateUtil.getSession();

			String queryStr = "select pd from PromotionRuOwner pd where pd.promotionReference =:promoRef and pd.registryOid =:registryNoOid ";
			Query<PromotionRuOwner> query = session.createQuery(queryStr);
			query.setParameter("promoRef", promoRef);
			query.setParameter("registryNoOid", registryNoOid);

			List<PromotionRuOwner> ruOwnerlist = query.list();
			if(ruOwnerlist.isEmpty())
				throw new KSPException(ErrorConstants.HA70_errorCode, "İlgili referansa ait promosyon kullanacak kişi bilgisi bulunamamıştır");
				
			PromotionRuOwner promoRuOwner = ruOwnerlist.get(0);
			spOut.put("REGISTRY_NO_OID", promoRuOwner.getRegistryOid());
			spOut.put("AMOUNT", promoRuOwner.getAmount());
			spOut.put("REMAINDER", promoRuOwner.getRemainder());
			spOut.put("REQUEST_FLAG", promoRuOwner.getRequestFlag());
			spOut.put("PROMO_OWNER_OID", promoRuOwner.getObjid());
			spOut.put("PROMO_MAX_TALEP", promoRuOwner.getRemainder());
			spOut.put("INV_TYPE", promoRuOwner.getPromotionInvType());

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spOut;
	}

	/**
	 * issueLimitNo'su verilen kaydı getirir.
	 * 
	 * @param opStat,detClassCode, mbrIdOid
	 * @return true,false
	 * @throws Exception
	 */
	public static final SP controlAndProcessLimits(String mbrIdOid, BigDecimal amount, String isinMicOid, String islem, String msgIdOid,
			String processDate, BigDecimal boardPrice) throws KSPException {
		SP outBag = new SP();
		try {
			/**
			 * Kıymet sınıfı bilgisi bulunur.
			 */
			Session session = HibernateUtil.getSession();
			SP secClassSP = new SP();
			secClassSP.setServiceName(MksServiceEnum.SECURITIES_GET_SEC_CLASS_CODE_OID_BY_ISIN_MIC_OID);
			secClassSP.put(KSPParameterConstants.PARAM_KEY_ISIN_MIC_OID, isinMicOid);
			secClassSP = ServiceExecuter.execute(secClassSP);
			String secClassCode = secClassSP.getAsString(KSPParameterConstants.PARAM_KEY_SEC_CLASS_CODE);

			boolean existInSecTypes = PonUtil.existInSecTypes(secClassCode);

			SP isinSP = new SP();
			isinSP.setServiceName(MksServiceEnum.SECURITIES_GET_ISIN);
			isinSP.put(KSPParameterConstants.PARAM_KEY_ISIN_MIC_OID, isinMicOid);
			isinSP = ServiceExecuter.execute(isinSP);
			Isin isin = session.get(Isin.class, isinSP.getAsString(KSPParameterConstants.PARAM_KEY_ISIN_OID));
			boolean isSaleTypeExist = false;
			if (KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL.equals(secClassCode)
					|| KSPConstants.SECURITY_CLASS_CODE_VARANT.equals(secClassCode) ||
					KSPConstants.SECURITY_CLASS_CODE_VDK.equals(secClassCode)) {

				if (existInSecTypes && StringUtils.equals(KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL, secClassCode)) {
					String borsaIslemSirasi = PonUtil.getDefinedOSTDesc(isin.getObjid());
					if (StringUtils.isBlank(borsaIslemSirasi)) {
						throw new KSPException(ErrorConstants.H209_errorCode, "Kıymet bilgileri dolu olmalıdır!");
					}

					if (boardPrice.compareTo(new BigDecimal(0)) < 1 && StringUtils.equals(PonConstants.YURT_ICI, isin.getSalePlace()))
						throw new KSPException(ErrorConstants.H213_errorCode, "Kıymet özellik bilgileri dolu olmalıdır!");
				}

				/**
				 * İhraççı,Kıymet grubu bazında ON durumunda kıymet türünü içeren kayıtlar aranır.
				 */
				String queryStr = "select issueLim from LmtIssueLimit issueLim where issueLim.opStat =:opStat " +
								  " and issueLim.issuerMbrOid =:mbrIdOid and  issueLim.salePlace =:salePlace " +
								  " and to_date(:processDate,'YYYYMMDD' ) >= issueLim.startDate and to_date(:processDate,'YYYYMMDD' ) <= issueLim.endDate ";
				
				if (isin.getSalePlace().equals(PonConstants.YURT_DISI))
					queryStr = queryStr + " and issueLim.currCodeOid =:currCodeOid ";

				Query<?> query = session.createQuery(queryStr);
				query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_OP_STAT, PonConstants.OP_STAT_CONFIRM);
				query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_MBR_ID_OID, mbrIdOid);
				query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_SALE_PLACE, isin.getSalePlace());
				query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_PROCESS_DATE, processDate);
				if (isin.getSalePlace().equals(PonConstants.YURT_DISI))
					query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_CURR_CODE_OID, getIsinMicSP(isinMicOid).getAsString(KSPParameterConstants.PARAM_KEY_CURR_CODE_OID));

				List issueLimList = query.list();
				boolean secTypeFound = false;
				for (int i = 0; i < issueLimList.size(); i++) {
					LmtIssueLimit issueLim = (LmtIssueLimit) issueLimList.get(i);
					Set secGroupItems = issueLim.getSecGroup().getSecGroupItems();
					Iterator it = secGroupItems.iterator();
					LmtSecGroupItem item = null;
					SecType secType = null;
					while (it.hasNext()) {
						item = (LmtSecGroupItem) it.next();
						secType = session.get(SecType.class, item.getSecTypeOid());
						if (StringUtils.equals(secType.getSecTypeCode(), isin.getDetClassCode())) {
							secTypeFound = true;
							if (issueLim.getSaleType() != null && StringUtils.contains(issueLim.getSaleType(), isin.getSatisSekli())) {
								isSaleTypeExist = true;
								break;
							}
						}
						HibernateUtil.evict(secType);
						HibernateUtil.evict(item);
					}
				}
				if (!(secTypeFound && isSaleTypeExist))
					throw new KSPException(ErrorConstants.H203_errorCode,
							"İhraç limit tablosunda ilgili ihraçcı ve kıymet grubuna ait kayıt olmalıdır!");

				/**
				 * Kriterlere tarih bilgisi de eklenerek kayıtlar tekrar çekilir.
				 */
				String strQry = "select issueLim from LmtIssueLimit issueLim where issueLim.opStat =:opStat " +
								" and issueLim.issuerMbrOid =:mbrIdOid " +
							    " and to_date(:processDate,'YYYYMMDD' ) >= issueLim.startDate and to_date(:processDate,'YYYYMMDD' ) <= issueLim.endDate ";
				if (isin.getSalePlace().equals(PonConstants.YURT_DISI))
					strQry = strQry + " and issueLim.currCodeOid =:currCodeOid ";
					strQry = strQry + " order by issueLim.endDate asc,issueLim.issueLimitNo asc";

				Query qry = session.createQuery(strQry);
				qry.setParameter(KSPQueryParameterConstants.QUERY_PARAM_PROCESS_DATE, processDate);
				qry.setParameter(KSPQueryParameterConstants.QUERY_PARAM_OP_STAT, PonConstants.OP_STAT_CONFIRM);
				qry.setParameter(KSPQueryParameterConstants.QUERY_PARAM_MBR_ID_OID, mbrIdOid);
				if (isin.getSalePlace().equals(PonConstants.YURT_DISI))
					qry.setParameter(KSPQueryParameterConstants.QUERY_PARAM_CURR_CODE_OID, getIsinMicSP(isinMicOid).getAsString(KSPParameterConstants.PARAM_KEY_CURR_CODE_OID));

				Iterator limitIter = qry.iterate();
				BigDecimal totalRemainderLimit = new BigDecimal(0);
				/**
				 * SATIS_LIMIT tablosunda bulunan kayıtlardan kıymet türü arz edilen kıymet türüne eşit olan kayıtlar tutulur.
				 */
				List issueLmtList = new ArrayList();
				if (limitIter.hasNext()) {
					while (limitIter.hasNext()) {
						LmtIssueLimit limit = (LmtIssueLimit) limitIter.next();
						Set secGroupItem = limit.getSecGroup().getSecGroupItems();
						Iterator iter = secGroupItem.iterator();
						LmtSecGroupItem groupItem = null;
						boolean hasSecGroup = false;
						isSaleTypeExist = false;
						while (iter.hasNext()) {
							groupItem = (LmtSecGroupItem) iter.next();
							SecType secTypes = session.get(SecType.class, groupItem.getSecTypeOid());
							if (StringUtils.equals(secTypes.getSecTypeCode(), isin.getDetClassCode())) {
								hasSecGroup = true;
								if (limit.getSaleType() != null && StringUtils.contains(limit.getSaleType(), isin.getSatisSekli())
										&& StringUtils.contains(limit.getSalePlace(), isin.getSalePlace())) {
									isSaleTypeExist = true;
									break;
								}
							}
						}

						/**
						 * Kullanılan ihraç limiti hesaplanır.
						 */
						if (hasSecGroup && isSaleTypeExist) {
							/**
							 * Kıymet sınıfı OST ise ve İhraç limitinin satış limit kaydı yoksa listeye eklenmez.
							 */
							totalRemainderLimit = totalRemainderLimit.add(limit.getRemainder());
							if (KSPConstants.SECURITY_CLASS_CODE_VARANT.equals(secClassCode))
								issueLmtList.add(limit);
							else if (KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL.equals(secClassCode)
									|| KSPConstants.SECURITY_CLASS_CODE_VDK.equals(secClassCode)) {
								issueLmtList.add(limit);
								outBag.put(KSPParameterConstants.PARAM_KEY_IHRAC_TAVAN_NO, limit.getIssueLimitNo());
								outBag.put(KSPParameterConstants.PARAM_KEY_IHRAC_TAVAN_TUTARI, limit.getAmount());
							}
						}
					}

					if (totalRemainderLimit.compareTo(amount) < 0)
						throw new KSPException(ErrorConstants.H204_errorCode, "İhraç limit tablosunda işlem için yeterli limit olmalıdır!");

					if (islem.equals(PonConstants.OP_STAT_CONFIRM)) {
						if (secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_VARANT)) {
							/**
							 * arz adedi tamamlanıncaya kadar kalan ihraç limiti değeri artırılır.
							 */
							BigDecimal diff = new BigDecimal(0);
							BigDecimal remainderValue;
							for (int i = 0; i < issueLmtList.size(); i++) {
								LmtIssueLimit issueLim = (LmtIssueLimit) issueLmtList.get(i);
								remainderValue = issueLim.getRemainder();
								if (amount.compareTo(issueLim.getRemainder()) <= 0) {
									issueLim.setRemainder(issueLim.getRemainder().subtract(amount));
									EntityUtil.saveOrUpdateEntity(issueLim);
									diff = amount;
									amount = new BigDecimal(0);
								}
								else {
									diff = issueLim.getRemainder();
									issueLim.setRemainder(new BigDecimal(0));
									amount = amount.subtract(diff);
								}
								session.update(issueLim);
								if (remainderValue.compareTo(new BigDecimal(0)) > 0) {
									LmtOperation lmtOp = new LmtOperation();
									lmtOp.setAmount(diff);
									lmtOp.setIsinMicOid(isinMicOid);
									EntityUtil.saveOrUpdateEntity(issueLim);
									lmtOp.setMsgIdOid(msgIdOid);
									lmtOp.setOpDate(new MKKDateTime().getDateTime());
									EntityUtil.saveOrUpdateEntity(issueLim);
								}

								if (amount.compareTo(new BigDecimal(0)) == 0)
									break;
								else
									continue;
							}
						}
					}
				}
				else
					throw new KSPException(ErrorConstants.H208_errorCode,
							"İhraç limit tablosunda ilgili ihraçcı ve kıymet grubuna ait uygun limit başlangıç ve bitiş tarihleri arasında kayıt olmalıdır!");
			}

			if ((KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL.equals(secClassCode)
					|| KSPConstants.SECURITY_CLASS_CODE_VDK.equals(secClassCode)) && !StringUtils.equals(KSPConstants.EVET, isin.getKaydiIhrac()))
				throw new KSPException(ErrorConstants.H225_errorCode, "Kıymetin Kaydi İhraç Durumu=Evet olmalıdır.");

			session.flush();

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return outBag;
	}
	
	@SuppressWarnings("unchecked")
	public static final SP controlAndProcessLimitsForVarant(String mbrIdOid, BigDecimal amount, String isinMicOid, String msgIdOid, String processDate) throws KSPException {
		SP outBag = new SP();
		try {

			Session session = HibernateUtil.getSession();

			SP isinSP = new SP();
			isinSP.setServiceName(MksServiceEnum.SECURITIES_GET_ISIN);
			isinSP.put("ISIN_MIC_OID", isinMicOid);
			isinSP = ServiceExecuter.execute(isinSP);
			Isin isin = session.get(Isin.class, isinSP.getAsString("ISIN_OID"));
			boolean isSaleTypeExist = false;

			/**
			 * İhraççı,Kıymet grubu bazında ON durumunda kıymet türünü içeren kayıtlar aranır.
			 */
			
			StringBuilder queryBuider = new StringBuilder("");
			queryBuider.append("select issueLim from LmtIssueLimit issueLim where issueLim.opStat =:opStat " );
			queryBuider.append(" and issueLim.issuerMbrOid =:mbrIdOid and  issueLim.salePlace =:salePlace "  );
			queryBuider.append(" and to_date(:processDate,'YYYYMMDD' ) >= issueLim.startDate and to_date(:processDate,'YYYYMMDD' ) <= issueLim.endDate " );
			if (isin.getSalePlace().equals(PonConstants.YURT_DISI))
				queryBuider.append(" and issueLim.currCodeOid =:currCodeOid ");

			Query<LmtIssueLimit> query = session.createQuery(queryBuider.toString());
			query.setParameter("opStat", PonConstants.OP_STAT_CONFIRM);
			query.setParameter("mbrIdOid", mbrIdOid);
			query.setParameter("salePlace", isin.getSalePlace());
			query.setParameter("processDate", processDate);
			if (isin.getSalePlace().equals(PonConstants.YURT_DISI))
				query.setParameter("currCodeOid", getIsinMicSP(isinMicOid).getAsString("CURR_CODE_OID"));

			List<LmtIssueLimit> issueLimList = query.list();
			boolean secTypeFound = false;
			SecType secType = null;
			for(LmtIssueLimit issueLim : issueLimList) {
				for (LmtSecGroupItem groupItem : (Set<LmtSecGroupItem>)(issueLim.getSecGroup().getSecGroupItems())) {
					secType = session.get(SecType.class, groupItem.getSecTypeOid());
					if (StringUtils.equals(secType.getSecTypeCode(), isin.getDetClassCode())) {
						secTypeFound = true;
						if (StringUtils.contains(issueLim.getSaleType(), isin.getSatisSekli())) {
							isSaleTypeExist = true;
							break;
						}
					}
					HibernateUtil.evict(secType);
					HibernateUtil.evict(groupItem);
				}
			}
			if (!(secTypeFound && isSaleTypeExist))
				throw new KSPException(ErrorConstants.H203_errorCode,
						"İhraç limit tablosunda ilgili ihraçcı ve kıymet grubuna ait kayıt olmalıdır!");

			/**
			 * Kriterlere tarih bilgisi de eklenerek kayıtlar tekrar çekilir.
			 */
			queryBuider = new StringBuilder("");
			queryBuider.append("select issueLim from LmtIssueLimit issueLim where issueLim.opStat =:opStat ");
			queryBuider.append(" and issueLim.issuerMbrOid =:mbrIdOid ");
			queryBuider.append(" and to_date(:processDate,'YYYYMMDD' ) >= issueLim.startDate and to_date(:processDate,'YYYYMMDD' ) <= issueLim.endDate ");
			if (isin.getSalePlace().equals(PonConstants.YURT_DISI))
				queryBuider.append(" and issueLim.currCodeOid =:currCodeOid ");
			queryBuider.append(" order by issueLim.endDate asc,issueLim.issueLimitNo asc");

			Query<LmtIssueLimit> qry = session.createQuery(queryBuider.toString());
			qry.setParameter("processDate", processDate);
			qry.setParameter("opStat", PonConstants.OP_STAT_CONFIRM);
			qry.setParameter("mbrIdOid", mbrIdOid);
			if (isin.getSalePlace().equals(PonConstants.YURT_DISI))
				qry.setParameter("currCodeOid", getIsinMicSP(isinMicOid).getAsString("CURR_CODE_OID"));

			List<LmtIssueLimit> limitList = qry.list() ;
			BigDecimal totalRemainderLimit =  BigDecimal.ZERO;
			
			String logPrefix = "HA10 >> controlAndProcessLimitsForVarant >> msgIdOid: " + msgIdOid;
			
			MkkLogger.log(MkkLevel.INFO, logPrefix  + " limitList size: " + limitList.size() );
			
			/**
			 * SATIS_LIMIT tablosunda bulunan kayıtlardan kıymet türü arz edilen kıymet türüne eşit olan kayıtlar tutulur.
			 */
			List<LmtIssueLimit> issueLmtList = new ArrayList<>();
			if (!limitList.isEmpty()) {
				boolean hasSecGroup = false;
				for(LmtIssueLimit limit : limitList) {
					hasSecGroup = false;
					isSaleTypeExist = false;
					for (LmtSecGroupItem groupItem : (Set<LmtSecGroupItem>)(limit.getSecGroup().getSecGroupItems())) {
						secType = session.get(SecType.class, groupItem.getSecTypeOid());
						if (StringUtils.equals(secType.getSecTypeCode(), isin.getDetClassCode())) {
							hasSecGroup = true;
							if (StringUtils.contains(limit.getSaleType(), isin.getSatisSekli())
									&& StringUtils.contains(limit.getSalePlace(), isin.getSalePlace())) {
								isSaleTypeExist = true;
								break;
							}
						}
					}

					/**
					 * Kullanılan ihraç limiti hesaplanır.
					 */
					if (hasSecGroup && isSaleTypeExist) {
						totalRemainderLimit = totalRemainderLimit.add(limit.getRemainder());
						issueLmtList.add(limit);

					}
				}
				
				MkkLogger.log(MkkLevel.INFO, logPrefix + " issueLmtList size: " + issueLmtList.size() );


				if (totalRemainderLimit.compareTo(amount) < 0)
					throw new KSPException(ErrorConstants.H204_errorCode, "İhraç limit tablosunda işlem için yeterli limit olmalıdır!");

				/**
				 * arz adedi tamamlanıncaya kadar kalan ihraç limiti değeri artırılır.
				 */
				BigDecimal diff;
				BigDecimal remainderValue;
				int opIndex = 0;
				int subLimitIndex = 0;
				for (LmtIssueLimit issueLim : issueLmtList) {
					
					MkkLogger.log(MkkLevel.INFO, logPrefix  + " issueLim objid: " + issueLim.getObjid() );
							
					for(LmtIssueSubLimit subIssueLimit : issueLim.getLmtIssueSubLimits())
					{
						
						MkkLogger.log(MkkLevel.INFO, logPrefix  + " subIssueLimit objid: " + subIssueLimit.getObjid() );

						subLimitIndex++;
					
						if(StringUtils.equals(subIssueLimit.getSpanRef(), isin.getSpanRef())) {

							remainderValue = subIssueLimit.getSubLimitRemainder();
							
							MkkLogger.log(MkkLevel.INFO, logPrefix + " issueLimit: " + issueLim.getObjid() + " subIssueLimit: " + subIssueLimit.getObjid() + " isin spanRef: " + isin.getSpanRef() + " remainderValue: " + issueLim.getRemainder() + "sub remainderValue: " + remainderValue );
							
							if (remainderValue.compareTo(BigDecimal.ZERO) > 0 && issueLim.getRemainder().compareTo(BigDecimal.ZERO) > 0 ) {
								
								if (amount.compareTo(remainderValue) > 0) {
									throw new KSPException(ErrorConstants.LM119_errorCode, "Miktar kullanılabilir limete eşit ya da küçük olmalıdır.");
								}
								else {
									
									subIssueLimit.setSubLimitRemainder(remainderValue.subtract(amount));
									issueLim.setRemainder(issueLim.getRemainder().subtract(amount));
									diff = amount;
									amount = BigDecimal.ZERO;
								}
								
								session.update(subIssueLimit);
								session.update(issueLim);
								
								LmtOperation lmtOp = new LmtOperation();
								lmtOp.setAmount(diff);
								lmtOp.setIsinMicOid(isinMicOid);
								lmtOp.setIssueLimit(issueLim);
								lmtOp.setSpanRef(subIssueLimit.getSpanRef());
								lmtOp.setMsgIdOid(msgIdOid);
								lmtOp.setOpDate(new MKKDateTime().getDateTime());
								session.save(lmtOp);
								opIndex++;
								
								MkkLogger.log(MkkLevel.INFO, logPrefix + " issueLimit: " + issueLim.getObjid() + " subIssueLimit: " + subIssueLimit.getObjid() + " amount: " + diff + " remainderAmount: " + amount);
	
								if (amount.compareTo(BigDecimal.ZERO) == 0)
									break;
							}else {
								MkkLogger.log(MkkLevel.INFO, logPrefix + " issueLimit: " + issueLim.getObjid() + " subIssueLimit: " + subIssueLimit.getObjid() + " remainderValue: " + BigDecimal.ZERO);
								throw new KSPException(ErrorConstants.LM119_errorCode, "Miktar kullanılabilir limete eşit ya da küçük olmalıdır.");
							}
						}else {
							MkkLogger.log(MkkLevel.INFO, logPrefix + " issueLimit: " + issueLim.getObjid() + " subIssueLimit: " + subIssueLimit.getObjid() + " isin spanRef: " + isin.getSpanRef() + " subIssueLimit spanRef: " + subIssueLimit.getSpanRef() + " ayni degil");
						}					
					}
					
					if (amount.compareTo(BigDecimal.ZERO) == 0)
						break;
				}
				
				MkkLogger.log(MkkLevel.INFO, logPrefix +  " subLimitIndex: " + subLimitIndex + " opIndex: " + opIndex );
				
				if(opIndex == 0 || subLimitIndex == 0)
					throw new KSPException(ErrorConstants.LM116_errorCode, "Varantlar için tertip ihraç limiti geçerli olmalıdır.");

			}
			else
				throw new KSPException(ErrorConstants.H208_errorCode,
						"İhraç limit tablosunda ilgili ihraçcı ve kıymet grubuna ait uygun limit başlangıç ve bitiş tarihleri arasında kayıt olmalıdır!");
		
			session.flush();

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return outBag;
	}
	
	@SuppressWarnings("unchecked")
	public static final SP controlAndProcessLimit(String limitNo,BigDecimal amount, String isinMicOid, String islem, String msgIdOid,
	        String processDate, BigDecimal boardPrice, String currDate, boolean calculateLimit) throws KSPException {

		SP outBag = new SP();
	
		try {
			Session session = HibernateUtil.getSession();
			SP secClassSP = new SP();
			secClassSP.setServiceName(MksServiceEnum.SECURITIES_GET_SEC_CLASS_CODE_OID_BY_ISIN_MIC_OID);
			secClassSP.put(KSPParameterConstants.PARAM_KEY_ISIN_MIC_OID, isinMicOid);
			secClassSP = ServiceExecuter.execute(secClassSP);
			String secClassCode = secClassSP.getAsString(KSPParameterConstants.PARAM_KEY_SEC_CLASS_CODE);

			boolean existInSecTypes = PonUtil.existInSecTypes(secClassCode);

			SP isinSP = new SP();
			isinSP.setServiceName(MksServiceEnum.SECURITIES_GET_ISIN);
			isinSP.put(PARAM_KEY_ISIN_MIC_OID, isinMicOid);
			isinSP = ServiceExecuter.execute(isinSP);
			IsinsMic isinMic = session.get(IsinsMic.class, isinMicOid);
			Isin isin = session.get(Isin.class, isinSP.getAsString(KSPParameterConstants.PARAM_KEY_ISIN_OID));
			LmtIssueLimit lmtIssueLimit = getDefinedLimitByIssueLimitNoAndOpStat(limitNo, KSPConstants.ONAY);
			
			boolean isSaleTypeExist = isLmtSecGroupSalesTypeExist(lmtIssueLimit,isin);
	
			if (!isSaleTypeExist)
				throw new KSPException(ErrorConstants.H203_errorCode, "İhraç limit tablosunda ilgili ihraçcı ve kıymet grubuna ait kayıt olmalıdır!");

			if (KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL.equals(secClassCode)
			        || KSPConstants.SECURITY_CLASS_CODE_VARANT.equals(secClassCode) || KSPConstants.SECURITY_CLASS_CODE_VDK.equals(secClassCode)) {

				if (!StringUtils.equals(KSPConstants.ODEME_TURU_TL, isin.getOdemeTuru())) {
					outBag.put(KSPParameterConstants.PARAM_KEY_CURR_AMOUNT, amount.multiply(isin.getIhracDovizKuru()));
				}

				if (existInSecTypes && StringUtils.equals(KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL, secClassCode)) {
					String borsaIslemSirasi = PonUtil.getDefinedOSTDesc(isin.getObjid());
					if (StringUtils.isBlank(borsaIslemSirasi)) {
						throw new KSPException(ErrorConstants.H209_errorCode, "Kıymet bilgileri dolu olmalıdır!");
					}

					if (boardPrice.compareTo(new BigDecimal(0)) < 1 && StringUtils.equals(PonConstants.YURT_ICI, isin.getSalePlace()))
						throw new KSPException(ErrorConstants.H213_errorCode, "Kıymet özellik bilgileri dolu olmalıdır!");
				}

				
				if (MKKDateTimeUtil.isAfterDate(new MKKDateTime(processDate), new MKKDateTime(lmtIssueLimit.getEndDate()))
				        || MKKDateTimeUtil.isBeforeDate(new MKKDateTime(processDate), new MKKDateTime(lmtIssueLimit.getStartDate()))) {
					throw new KSPException(ErrorConstants.H208_errorCode);
				}
				BigDecimal remainderLimit;
				remainderLimit = lmtIssueLimit.getRemainder();

				BigDecimal calcAmount = new BigDecimal(0);

				String limitCurrCode = (CacheHelper.getCacheByOid(lmtIssueLimit.getCurrCodeOid(), Currency.class)).getCurrencyCode();
				String isinCurrCode = (CacheHelper.getCacheByOid(isinMic.getCurrCode(), Currency.class)).getCurrencyCode();

				if (!StringUtils.equals(lmtIssueLimit.getCurrCodeOid(), isinMic.getCurrCode())) {
					if (!limitCurrCode.equals(KSPConstants.CURR_CODE_TRY) && !isinCurrCode.equals(KSPConstants.CURR_CODE_TRY))
						if (StringUtils.isEmpty(currDate))
							throw new KSPException(ErrorConstants.H228_errorCode, "İhraç kur tarihi girilmelidir.");
				}

				if (StringUtils.equals(lmtIssueLimit.getCurrCodeOid(), isinMic.getCurrCode())) {
					calcAmount = amount;
					if (remainderLimit.compareTo(amount) < 0)
						throw new KSPException(ErrorConstants.H204_errorCode, "");
				}

				else if (!isinCurrCode.equals(KSPConstants.CURR_CODE_TRY) && limitCurrCode.equals(KSPConstants.CURR_CODE_TRY)) {
					calcAmount = amount.multiply(isin.getIhracDovizKuru());
					if (remainderLimit.compareTo(calcAmount) < 0)
						throw new KSPException(ErrorConstants.H204_errorCode, "");
				}

				else if (isinCurrCode.equals(KSPConstants.CURR_CODE_TRY) && !limitCurrCode.equals(KSPConstants.CURR_CODE_TRY)) {

					ExchangeRate exchangeRateLimit = getExchangeRateByCurrencyDateAndCurrencyCode(currDate, limitCurrCode);

					calcAmount = amount.divide(exchangeRateLimit.getBanknoteSelling(), 2, BigDecimal.ROUND_DOWN);

					if (remainderLimit.compareTo(calcAmount) < 0)
						throw new KSPException(ErrorConstants.H204_errorCode, "");
				}

				else if (!isinCurrCode.equals(KSPConstants.CURR_CODE_TRY) && !limitCurrCode.equals(KSPConstants.CURR_CODE_TRY)) {
					
					ExchangeRate exchangeRateIsin =  getExchangeRateByCurrencyDateAndCurrencyCode(currDate, isinCurrCode);
					ExchangeRate exchangeRateLimit =getExchangeRateByCurrencyDateAndCurrencyCode(currDate, limitCurrCode);

					calcAmount = amount
					        .multiply((exchangeRateIsin.getForexSelling().add(exchangeRateIsin.getForexBuying())).divide(
					                (exchangeRateLimit.getForexSelling().add(exchangeRateLimit.getForexBuying())), 4, BigDecimal.ROUND_HALF_UP))
					        .setScale(2, BigDecimal.ROUND_DOWN);

					if (remainderLimit.compareTo(calcAmount) < 0)
						throw new KSPException(ErrorConstants.H204_errorCode, "");
				}
				if (islem.equals(PonConstants.OP_STAT_CONFIRM) && (KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL.equals(secClassCode)
				        || KSPConstants.SECURITY_CLASS_CODE_VDK.equals(secClassCode)) && calculateLimit) {
					BigDecimal diff = new BigDecimal(0);
					if (calcAmount.compareTo(lmtIssueLimit.getRemainder()) <= 0) {
						lmtIssueLimit.setRemainder(lmtIssueLimit.getRemainder().subtract(calcAmount));
						session.update(lmtIssueLimit);
						diff = amount;
					}

					session.update(lmtIssueLimit);
					LmtOperation lmtOp = new LmtOperation();
					lmtOp.setAmount(diff);
					lmtOp.setIsinMicOid(isinMicOid);
					lmtOp.setIssueLimit(lmtIssueLimit);
					lmtOp.setMsgIdOid(msgIdOid);
					lmtOp.setOpDate(new MKKDateTime().getDateTime());
					session.save(lmtOp);
					
					LmtIssueLimitsIsinRel lmtIssueLimitsIsinRel = new LmtIssueLimitsIsinRel();
					lmtIssueLimitsIsinRel.setLmtIssueLimitOid(lmtIssueLimit.getObjid());
					lmtIssueLimitsIsinRel.setIsinMicOid(isinMicOid);
					session.save(lmtIssueLimitsIsinRel);
				}

				outBag.put(KSPParameterConstants.PARAM_KEY_IHRAC_TAVAN_NO, lmtIssueLimit.getIssueLimitNo());
				outBag.put(KSPParameterConstants.PARAM_KEY_IHRAC_TAVAN_TUTARI, lmtIssueLimit.getAmount());
			}
			if (PonUtil.existInSecTypes(isin.getDetClassCode()) && !StringUtils.equals(KSPConstants.EVET, isin.getKaydiIhrac()))
				throw new KSPException(ErrorConstants.H225_errorCode, "Kıymetin Kaydi İhraç Durumu=Evet olmalıdır.");

			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return outBag;
	}
	

	public static final SP controlAndProcessLimitsRel(String mbrIdOid, BigDecimal amount, String isinMicOid, String islem, String msgIdOid,
			String processDate, BigDecimal boardPrice, String currDate, boolean calculateLimit) throws KSPException {
		SP outBag = new SP();
		LmtIssueLimit lmtIssueLimit = null;
		try {
			/**
			 * Kıymet sınıfı bilgisi bulunur.
			 */

			Session session = HibernateUtil.getSession();

			SP secClassSP = new SP();
			secClassSP.setServiceName(MksServiceEnum.SECURITIES_GET_SEC_CLASS_CODE_OID_BY_ISIN_MIC_OID);
			secClassSP.put(KSPParameterConstants.PARAM_KEY_ISIN_MIC_OID, isinMicOid);
			secClassSP = ServiceExecuter.execute(secClassSP);
			String secClassCode = secClassSP.getAsString(KSPParameterConstants.PARAM_KEY_SEC_CLASS_CODE);

			boolean existInSecTypes = PonUtil.existInSecTypes(secClassCode);

			SP isinSP = new SP();
			isinSP.setServiceName(MksServiceEnum.SECURITIES_GET_ISIN);
			isinSP.put("ISIN_MIC_OID", isinMicOid);
			isinSP = ServiceExecuter.execute(isinSP);
			IsinsMic isinMic = session.get(IsinsMic.class, isinMicOid);
			Isin isin = session.get(Isin.class, isinSP.getAsString(KSPParameterConstants.PARAM_KEY_ISIN_OID));
			boolean isSaleTypeExist = false;
			if (KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL.equals(secClassCode)
					|| KSPConstants.SECURITY_CLASS_CODE_VARANT.equals(secClassCode) || KSPConstants.SECURITY_CLASS_CODE_VDK.equals(secClassCode)) {

				if (!StringUtils.equals(KSPConstants.ODEME_TURU_TL, isin.getOdemeTuru())) {
					outBag.put(KSPParameterConstants.PARAM_KEY_CURR_AMOUNT, amount.multiply(isin.getIhracDovizKuru()));
				}

				if (existInSecTypes && StringUtils.equals(KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL, secClassCode)) {
					String borsaIslemSirasi = PonUtil.getDefinedOSTDesc(isin.getObjid());
					if (StringUtils.isBlank(borsaIslemSirasi)) {
						throw new KSPException(ErrorConstants.H209_errorCode, "Kıymet bilgileri dolu olmalıdır!");
					}

					if (boardPrice.compareTo(new BigDecimal(0)) < 1 && StringUtils.equals(PonConstants.YURT_ICI, isin.getSalePlace()))
						throw new KSPException(ErrorConstants.H213_errorCode, "Kıymet özellik bilgileri dolu olmalıdır!");
				}

				Query<?> query = session.createQuery("select ll from LmtIssueLimitsIsinRel ll where ll.isinMicOid = :isinMicOid");
				query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_ISIN_MIC_OID, isinMicOid);
				List list = query.list();
				LmtIssueLimitsIsinRel lmtIssueLimitsIsinRel = null;
				if (list.size() > 0) {
					lmtIssueLimitsIsinRel = (LmtIssueLimitsIsinRel) list.get(0);
				}

				if (lmtIssueLimitsIsinRel == null) {
					/**
					 * İhraççı,Kıymet grubu bazında ON durumunda kıymet türünü içeren kayıtlar aranır.
					 */
					String queryStr = "select issueLim from LmtIssueLimit issueLim where issueLim.opStat =:opStat " +
								      " and issueLim.issuerMbrOid =:mbrIdOid and  issueLim.salePlace =:salePlace " +
							          " and to_date(:processDate,'YYYYMMDD' ) >= issueLim.startDate and to_date(:processDate,'YYYYMMDD' ) <= issueLim.endDate ";

					query = session.createQuery(queryStr);
					query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_OP_STAT, PonConstants.OP_STAT_CONFIRM);
					query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_MBR_ID_OID, mbrIdOid);
					query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_SALE_PLACE, isin.getSalePlace());
					query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_PROCESS_DATE, processDate);

					List issueLimList = query.list();
					boolean secTypeFound = false;
					for (int i = 0; i < issueLimList.size(); i++) {
						LmtIssueLimit issueLim = (LmtIssueLimit) issueLimList.get(i);
						Set secGroupItems = issueLim.getSecGroup().getSecGroupItems();
						Iterator it = secGroupItems.iterator();
						LmtSecGroupItem item = null;
						SecType secType = null;
						while (it.hasNext()) {
							item = (LmtSecGroupItem) it.next();
							secType = session.get(SecType.class, item.getSecTypeOid());
							if (StringUtils.equals(secType.getSecTypeCode(), isin.getDetClassCode())) {
								secTypeFound = true;
								if (issueLim.getSaleType() != null && StringUtils.contains(issueLim.getSaleType(), isin.getSatisSekli())) {
									isSaleTypeExist = true;
									break;
								}
							}
						}
					}
					if (!(secTypeFound && isSaleTypeExist))
						throw new KSPException(ErrorConstants.H203_errorCode,
								"İhraç limit tablosunda ilgili ihraçcı ve kıymet grubuna ait kayıt olmalıdır!");

					/**
					 * Kriterlere tarih bilgisi de eklenerek kayıtlar tekrar çekilir.
					 */
					String strQry = "select issueLim from LmtIssueLimit issueLim where issueLim.opStat =:opStat and issueLim.issuerMbrOid =:mbrIdOid "
								  + " and to_date(:processDate,'YYYYMMDD' ) >= issueLim.startDate and to_date(:processDate,'YYYYMMDD' ) <= issueLim.endDate"
							      + " and issueLim.salePlace =:salePlace ";
					strQry = strQry + "order by issueLim.issueLimitNo asc";

					Query qry = session.createQuery(strQry);
					qry.setParameter(KSPQueryParameterConstants.QUERY_PARAM_PROCESS_DATE, processDate);
					qry.setParameter(KSPQueryParameterConstants.QUERY_PARAM_OP_STAT, PonConstants.OP_STAT_CONFIRM);
					qry.setParameter(KSPQueryParameterConstants.QUERY_PARAM_MBR_ID_OID, mbrIdOid);
					qry.setParameter(KSPQueryParameterConstants.QUERY_PARAM_SALE_PLACE, isin.getSalePlace());

					Iterator limitIter = qry.iterate();
					BigDecimal remainderLimit;
					/**
					 * SATIS_LIMIT tablosunda bulunan kayıtlardan kıymet türü arz edilen kıymet türüne eşit olan kayıtlar tutulur.
					 */
					Exception exception = null;
					boolean isOperated = false;
					if (limitIter.hasNext()) {
						try {
							while (limitIter.hasNext()) {
								try {
									lmtIssueLimit = (LmtIssueLimit) limitIter.next();
									/**
									 * Kullanılan ihraç limiti hesaplanır.
									 */

									Set secGroupItem = lmtIssueLimit.getSecGroup().getSecGroupItems();
									Iterator iter = secGroupItem.iterator();
									LmtSecGroupItem groupItem = null;
									boolean hasSecGroup = false;
									isSaleTypeExist = false;
									while (iter.hasNext()) {
										groupItem = (LmtSecGroupItem) iter.next();
										SecType secTypes = session.get(SecType.class, groupItem.getSecTypeOid());
										if (StringUtils.equals(secTypes.getSecTypeCode(), isin.getDetClassCode())) {
											hasSecGroup = true;
											if (lmtIssueLimit.getSaleType() != null
													&& StringUtils.contains(lmtIssueLimit.getSaleType(), isin.getSatisSekli())) {
												isSaleTypeExist = true;
												break;
											}
										}
									}

									if (hasSecGroup && isSaleTypeExist) {
										remainderLimit = lmtIssueLimit.getRemainder();
										BigDecimal calcAmount = new BigDecimal(0);

										String limitCurrCode = CacheHelper.getCacheByOid(lmtIssueLimit.getCurrCodeOid(), Currency.class)
												.getCurrencyCode();
										String isinCurrCode = CacheHelper.getCacheByOid(isinMic.getCurrCode(), Currency.class).getCurrencyCode();

										if (!StringUtils.equals(lmtIssueLimit.getCurrCodeOid(), isinMic.getCurrCode())) {
											if (!limitCurrCode.equals(KSPConstants.CURR_CODE_TRY) && !isinCurrCode.equals(KSPConstants.CURR_CODE_TRY))
												if (StringUtils.isEmpty(currDate))
													throw new KSPException(ErrorConstants.H228_errorCode, "İhraç kur tarihi girilmelidir.");
										}

										if (StringUtils.equals(lmtIssueLimit.getCurrCodeOid(), isinMic.getCurrCode())) {
											calcAmount = amount;
											if (remainderLimit.compareTo(amount) < 0)
												throw new KSPException(ErrorConstants.H204_errorCode, "");
										}

										else if (!isinCurrCode.equals(KSPConstants.CURR_CODE_TRY) && limitCurrCode.equals(KSPConstants.CURR_CODE_TRY)) {
											calcAmount = amount.multiply(isin.getIhracDovizKuru());
											if (remainderLimit.compareTo(calcAmount) < 0)
												throw new KSPException(ErrorConstants.H204_errorCode, "");
										}

										else if (isinCurrCode.equals(KSPConstants.CURR_CODE_TRY) && !limitCurrCode.equals(KSPConstants.CURR_CODE_TRY)) {

											query = session.createQuery(
													"select er from ExchangeRate er where er.currencyDate = to_date(:currencyDate,'YYYYMMDD') and er.currency.currencyCode = :currencyCode  ");
											query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_CURRENCY_DATE, currDate);
											query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_CURRENCY_CODE, limitCurrCode);

											if (query.list().size() < 1)
												throw new KSPException(ErrorConstants.H228_errorCode, "İhraç kur tarihi girilmelidir.");

											ExchangeRate exchangeRateLimit = (ExchangeRate) query.list().get(0);

											calcAmount = amount.divide(exchangeRateLimit.getBanknoteSelling(), 2, BigDecimal.ROUND_DOWN);

											if (remainderLimit.compareTo(calcAmount) < 0)
												throw new KSPException(ErrorConstants.H204_errorCode, "");
										}

										else if (!isinCurrCode.equals(KSPConstants.CURR_CODE_TRY) && !limitCurrCode.equals(KSPConstants.CURR_CODE_TRY)) {
											query = session.createQuery(
													"select er from ExchangeRate er where er.currencyDate = to_date(:currencyDate,'YYYYMMDD') and er.currency.currencyCode = :currencyCode  ");
											query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_CURRENCY_DATE, currDate);
											query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_CURRENCY_CODE, isinCurrCode);

											if (query.list().size() < 1)
												throw new KSPException(ErrorConstants.H228_errorCode, "İhraç kur tarihi girilmelidir.");

											ExchangeRate exchangeRateIsin = (ExchangeRate) query.list().get(0);

											query = session.createQuery(
													"select er from ExchangeRate er where er.currencyDate = to_date(:currencyDate,'YYYYMMDD') and er.currency.currencyCode = :currencyCode  ");
											query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_CURRENCY_DATE, currDate);
											query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_CURRENCY_CODE, limitCurrCode);

											if (query.list().size() < 1)
												throw new KSPException(ErrorConstants.H228_errorCode, "İhraç kur tarihi girilmelidir.");

											ExchangeRate exchangeRateLimit = (ExchangeRate) query.list().get(0);

											calcAmount = amount.multiply((exchangeRateIsin.getForexSelling().add(exchangeRateIsin.getForexBuying()))
													.divide((exchangeRateLimit.getForexSelling().add(exchangeRateLimit.getForexBuying())), 4,
															BigDecimal.ROUND_HALF_UP))
													.setScale(2, BigDecimal.ROUND_DOWN);

											if (remainderLimit.compareTo(calcAmount) < 0)
												throw new KSPException(ErrorConstants.H204_errorCode, "");
										}

										if ((islem.equals(PonConstants.OP_STAT_CONFIRM) || islem.equals(PonConstants.OP_STAT_NEW))
												&& (KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL.equals(secClassCode)
														|| KSPConstants.SECURITY_CLASS_CODE_VDK.equals(secClassCode))) {
											if (calculateLimit) {
												if (islem.equals(PonConstants.OP_STAT_CONFIRM)) {
													if (calcAmount.compareTo(lmtIssueLimit.getRemainder()) <= 0) {
														lmtIssueLimit.setRemainder(lmtIssueLimit.getRemainder().subtract(calcAmount));
														EntityUtil.saveOrUpdateEntity(lmtIssueLimit);
													}
													else {
														lmtIssueLimit.setRemainder(new BigDecimal(0));
													}
													EntityUtil.saveOrUpdateEntity(lmtIssueLimit);
													LmtOperation lmtOp = new LmtOperation();
													lmtOp.setAmount(amount);
													lmtOp.setIsinMicOid(isinMicOid);
													lmtOp.setIssueLimit(lmtIssueLimit);
													lmtOp.setMsgIdOid(msgIdOid);
													lmtOp.setOpDate(new MKKDateTime().getDateTime());
													session.save(lmtOp);

													lmtIssueLimitsIsinRel = new LmtIssueLimitsIsinRel();
													lmtIssueLimitsIsinRel.setLmtIssueLimitOid(lmtIssueLimit.getObjid());
													lmtIssueLimitsIsinRel.setIsinMicOid(isinMicOid);
													session.save(lmtIssueLimitsIsinRel);
												}
												isOperated = true;
												break;
											}
											else {
												break;
											}
										}
									}

								}
								catch (Exception ex) {
									exception = ex;
									if (!limitIter.hasNext())
										ExceptionHandler.throwException(ex);
								}
							}
						}
						catch (Exception cex) {
							exception = cex;
						}

						if (exception != null && (!isOperated && (islem.equals(PonConstants.OP_STAT_CONFIRM) || islem.equals(PonConstants.OP_STAT_NEW)) && calculateLimit))
							ExceptionHandler.throwException(exception);
					}
					else
						throw new KSPException(ErrorConstants.H208_errorCode,
								"İhraç limit tablosunda ilgili ihraçcı ve kıymet grubuna ait uygun limit başlangıç ve bitiş tarihleri arasında kayıt olmalıdır!");
				}
				else {
					lmtIssueLimit = session.get(LmtIssueLimit.class, lmtIssueLimitsIsinRel.getLmtIssueLimitOid());
					if (MKKDateTimeUtil.isAfterDate(new MKKDateTime(processDate), new MKKDateTime(lmtIssueLimit.getEndDate()))
							|| MKKDateTimeUtil.isBeforeDate(new MKKDateTime(processDate), new MKKDateTime(lmtIssueLimit.getStartDate()))) {
						throw new KSPException(ErrorConstants.H208_errorCode);
					}
					BigDecimal remainderLimit;
					remainderLimit = lmtIssueLimit.getRemainder();

					BigDecimal calcAmount = new BigDecimal(0);

					String limitCurrCode = (CacheHelper.getCacheByOid(lmtIssueLimit.getCurrCodeOid(), Currency.class)).getCurrencyCode();
					String isinCurrCode = (CacheHelper.getCacheByOid(isinMic.getCurrCode(), Currency.class)).getCurrencyCode();

					if (!StringUtils.equals(lmtIssueLimit.getCurrCodeOid(), isinMic.getCurrCode())) {
						if (!limitCurrCode.equals(KSPConstants.CURR_CODE_TRY) && !isinCurrCode.equals(KSPConstants.CURR_CODE_TRY))
							if (StringUtils.isEmpty(currDate))
								throw new KSPException(ErrorConstants.H228_errorCode, "İhraç kur tarihi girilmelidir.");
					}

					if (StringUtils.equals(lmtIssueLimit.getCurrCodeOid(), isinMic.getCurrCode())) {
						calcAmount = amount;
						if (remainderLimit.compareTo(amount) < 0)
							throw new KSPException(ErrorConstants.H204_errorCode, "");
					}

					else if (!isinCurrCode.equals(KSPConstants.CURR_CODE_TRY) && limitCurrCode.equals(KSPConstants.CURR_CODE_TRY)) {
						calcAmount = amount.multiply(isin.getIhracDovizKuru());
						if (remainderLimit.compareTo(calcAmount) < 0)
							throw new KSPException(ErrorConstants.H204_errorCode, "");
					}

					else if (isinCurrCode.equals(KSPConstants.CURR_CODE_TRY) && !limitCurrCode.equals(KSPConstants.CURR_CODE_TRY)) {

						query = session.createQuery(
								"select er from ExchangeRate er where er.currencyDate = to_date(:currencyDate,'YYYYMMDD') and er.currency.currencyCode = :currencyCode  ");
						query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_CURRENCY_DATE, currDate);
						query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_CURRENCY_CODE, limitCurrCode);

						if (query.list().size() < 1)
							throw new KSPException(ErrorConstants.H228_errorCode, "İhraç kur tarihi girilmelidir.");

						ExchangeRate exchangeRateLimit = (ExchangeRate) query.list().get(0);

						calcAmount = amount.divide(exchangeRateLimit.getBanknoteSelling(), 2, BigDecimal.ROUND_DOWN);

						if (remainderLimit.compareTo(calcAmount) < 0)
							throw new KSPException(ErrorConstants.H204_errorCode, "");
					}

					else if (!isinCurrCode.equals(KSPConstants.CURR_CODE_TRY) && !limitCurrCode.equals(KSPConstants.CURR_CODE_TRY)) {
						query = session.createQuery(
								"select er from ExchangeRate er where er.currencyDate = to_date(:currencyDate,'YYYYMMDD') and er.currency.currencyCode = :currencyCode  ");
						query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_CURRENCY_DATE, currDate);
						query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_CURRENCY_CODE, isinCurrCode);

						if (query.list().size() < 1)
							throw new KSPException(ErrorConstants.H228_errorCode, "İhraç kur tarihi girilmelidir.");

						ExchangeRate exchangeRateIsin = (ExchangeRate) query.list().get(0);

						query = session.createQuery(
								"select er from ExchangeRate er where er.currencyDate = to_date(:currencyDate,'YYYYMMDD') and er.currency.currencyCode = :currencyCode  ");
						query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_CURRENCY_DATE, currDate);
						query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_CURRENCY_CODE, limitCurrCode);

						if (query.list().size() < 1)
							throw new KSPException(ErrorConstants.H228_errorCode, "İhraç kur tarihi girilmelidir.");

						ExchangeRate exchangeRateLimit = (ExchangeRate) query.list().get(0);

						calcAmount = amount
								.multiply((exchangeRateIsin.getForexSelling().add(exchangeRateIsin.getForexBuying())).divide(
										(exchangeRateLimit.getForexSelling().add(exchangeRateLimit.getForexBuying())), 4, BigDecimal.ROUND_HALF_UP))
								.setScale(2, BigDecimal.ROUND_DOWN);

						if (remainderLimit.compareTo(calcAmount) < 0)
							throw new KSPException(ErrorConstants.H204_errorCode, "");
					}
					if (islem.equals(PonConstants.OP_STAT_CONFIRM) && (KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL.equals(secClassCode)
							|| KSPConstants.SECURITY_CLASS_CODE_VDK.equals(secClassCode)) && calculateLimit) {
						BigDecimal diff = new BigDecimal(0);
						if (calcAmount.compareTo(lmtIssueLimit.getRemainder()) <= 0) {
							lmtIssueLimit.setRemainder(lmtIssueLimit.getRemainder().subtract(calcAmount));
							session.update(lmtIssueLimit);
							diff = amount;
						}

						session.update(lmtIssueLimit);
						LmtOperation lmtOp = new LmtOperation();
						lmtOp.setAmount(diff);
						lmtOp.setIsinMicOid(isinMicOid);
						lmtOp.setIssueLimit(lmtIssueLimit);
						lmtOp.setMsgIdOid(msgIdOid);
						lmtOp.setOpDate(new MKKDateTime().getDateTime());
						session.save(lmtOp);
					}
				}
				outBag.put(KSPParameterConstants.PARAM_KEY_IHRAC_TAVAN_NO, lmtIssueLimit.getIssueLimitNo());
				outBag.put(KSPParameterConstants.PARAM_KEY_IHRAC_TAVAN_TUTARI, lmtIssueLimit.getAmount());
			}

			if (PonUtil.existInSecTypes(isin.getDetClassCode()) && !StringUtils.equals(KSPConstants.EVET, isin.getKaydiIhrac()))
				throw new KSPException(ErrorConstants.H225_errorCode, "Kıymetin Kaydi İhraç Durumu=Evet olmalıdır.");

			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return outBag;
	}

	/**
	 * isinOid si verilen OSTDesc kaydının borsa işlem sırası bilgisini döner.
	 * 
	 * @param isinOid
	 * @return String borsaIslemSirasi
	 * @throws Exception
	 */
	private final static String getDefinedOSTDesc(String isinOid) throws KSPException {
		String borsaIslemSirasi = "";
		try {
			Session session = HibernateUtil.getSession();
			Query<?> query = session.createQuery(
					"select ostDesc.borsaIslemSirasi from OSTDesc ostDesc where ostDesc.isinOid =:isinOid and ostDesc.opStat='ON' order by ostDesc.opDate desc ");
			query.setParameter("isinOid", isinOid);

			Iterator it = query.iterate();
			if (it.hasNext()) {
				borsaIslemSirasi = (String) it.next();
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return borsaIslemSirasi;
	}

	/**
	 * Girilen ObjId'ye karşılık gelen yatırımcıyı döndürür
	 * 
	 * @param oid
	 * @param invStat
	 * @return
	 * @throws KSPException
	 */
	public static SP getInvestorByOid(String oid, String invStat) throws KSPException {
		SP sp = new SP();
		sp.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_OID);
		sp.put("OID", oid);
		sp.put("INV_STAT", invStat);
		return ServiceExecuter.execute(sp);
	}

	/**
	 * Girilen regNo'ya karşılık gelen yatırımcıyı döndürür
	 * 
	 * @param oid
	 * @param invStat
	 * @return
	 * @throws KSPException
	 */
	public static SP getInvestorByRegNo(String regNo, String invStat) throws KSPException {
		SP sp = new SP();
		sp.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_REGNO);
		sp.put("CRI_REG_NO", regNo);
		sp.put("INV_STAT", invStat);
		return ServiceExecuter.execute(sp);
	}

	/**
	 * Aynı günde gerçekleşen bildirimler için çağırılan servistir.
	 * 
	 * @param orderSP
	 * @return
	 * @throws KSPException
	 */
	public static SP processOrder_PON_TO_ISSUER_POOL_ACC_TODAY(SP orderSP) throws KSPException {
		Session session = null;

		try {
			session = HibernateUtil.getSession();

			PublicOfferNotification relatedPon = PonUtil
					.getPonInfoFromRerenceNumber(new BigDecimal(orderSP.getAsString(PonConstants.PON_OFFER_REFERENCE_NUMBER)));

			SP issuerMemberAccountSP = new SP();
			issuerMemberAccountSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MBRACC_BY_CLASS);
			issuerMemberAccountSP.put("MEMBER_OID", relatedPon.getIssuerMbrCodeOid());
			issuerMemberAccountSP.put("ACC_CLASS", KSPConstants.IHRACCI_HAVUZ_HESABI);
			issuerMemberAccountSP = ServiceExecuter.execute(issuerMemberAccountSP);
			if (issuerMemberAccountSP.isEmpty())
				throw new KSPException(ErrorConstants.Y171_errorCode, " İhraçcı üye havuz hesabı bulunmadı.");

			String instId = HibernateUtil.sequenceGenerator("SEQ_INSTRUCTION_ID");

			String serbestSubAccOid = PonUtil.call_GET_SUBACCOUNT_SERVICE_BY_CODE(KSPConstants.SERBEST).getAsString("subAccOid");

			SP instruction = new SP();

			instruction.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);
			instruction.put("MKK_INST_ID", instId);
			instruction.put("MKK_INST_SEQ_NO", "1");

			if (relatedPon.getOpType() != null && relatedPon.getOpType().equals(PonConstants.PON_TAHSISLI_KAYDI_IHRAC))
				instruction.put("MKK_INST_CODE_OID",
						(PonUtil.call_FIND_INSTRUCTION_CODE_OID_FROM_CODE(KSPConstants.HALKA_ARZ_TAHSIS_SERMAYE_ARTIRIM_TALIMATI))
								.getAsString("MKK_INST_CODE_OID"));
			else if (relatedPon.getOpType() != null && relatedPon.getOpType().equals(PonConstants.PON_BIRLESME_IHRAC))
				instruction.put("MKK_INST_CODE_OID",
						(PonUtil.call_FIND_INSTRUCTION_CODE_OID_FROM_CODE(KSPConstants.HALKA_ARZ_BIRLESME_IHRAC_TALIMATI))
								.getAsString("MKK_INST_CODE_OID"));
			else if (relatedPon.getOpType() != null && relatedPon.getOpType().equals(PonConstants.PON_BOLUNME_IHRAC))
				instruction.put("MKK_INST_CODE_OID", (PonUtil.call_FIND_INSTRUCTION_CODE_OID_FROM_CODE(KSPConstants.HALKA_ARZ_BOLUNME_IHRAC_TALIMATI))
						.getAsString("MKK_INST_CODE_OID"));
			else
				instruction.put("MKK_INST_CODE_OID",
						(PonUtil.call_FIND_INSTRUCTION_CODE_OID_FROM_CODE(KSPConstants.ILK_HALKA_ARZ_IHRACCI_HAVUZ_HESABINA_AKTARIM_TALIMATI))
								.getAsString("MKK_INST_CODE_OID"));

			instruction.put("MKK_INST_DATE", new MKKDateTime(true).toDateString());
			instruction.put("MKK_INST_ADD_DEF_CODE_OID", relatedPon.getAddDefCodeOid());
			instruction.put("MKK_INST_STATUS", KSPConstants.ILK_GIRIS);
			instruction.put("MKK_INST_TIME", new MKKDateTime(false).toTimeString());
			instruction.put("MKK_INST_AMOUNT", relatedPon.getPublicOfferAmount());
			instruction.put("MKK_INST_REMAINDER", relatedPon.getPublicOfferAmount());
			instruction.put("MKK_INST_START_DATE", new MKKDateTime(true).toDateString());
			instruction.put("MKK_INST_START_TIME", new MKKDateTime(false).toTimeString());
			instruction.put("MKK_INST_END_DATE", new MKKDateTime(true).toDateString());
			instruction.put("MKK_INST_END_TIME", new MKKDateTime(23, 59, 00, 0).toTimeString());
			instruction.put("MKK_INST_PIECED", "N");
			instruction.put("MKK_INST_PRIORITY", 50);
			instruction.put("MKK_INST_FROM_MEMBER_OID", relatedPon.getIssuerMbrCodeOid());
			instruction.put("MKK_INST_TO_MEMBER_OID", relatedPon.getIssuerMbrCodeOid());
			instruction.put("MKK_INST_FROM_ACC_OID", "");
			instruction.put("MKK_INST_TO_ACC_OID", issuerMemberAccountSP.getAsString("ACC_OID"));
			instruction.put("MKK_INST_ISINMIC_OID", relatedPon.getIsinMicOid());
			instruction.put("MKK_INST_FROM_SUB_OID", serbestSubAccOid);
			instruction.put("MKK_INST_TO_SUB_OID", serbestSubAccOid);
			instruction.put("MKK_INST_CSD_PRIORITY", "1");
			instruction.put("MKK_INST_MSG_SEQ_NO", relatedPon.getMsgSeqNo().toString());
			instruction.put("MKK_INST_MSG_ID_OID", relatedPon.getMsgIdOid());

			ServiceExecuter.execute(instruction);
			SP spIn = new SP();
			SP notifSp = new SP();
			spIn.put("ADD_DEF_OID", relatedPon.getAddDefCodeOid());
			spIn.setServiceName(MksServiceEnum.SECURITIES_GET_ADDITIONAL_DEF);
			spIn = ServiceExecuter.execute(spIn);
			notifSp.put("ADD_DEF_CODE", spIn.getAsString("ADD_DEF_CODE"));

			spIn.put("ISIN_MIC_OID", relatedPon.getIsinMicOid());
			spIn.setServiceName(MksServiceEnum.SECURITIES_GET_ISIN);
			spIn = ServiceExecuter.execute(spIn);
			notifSp.put("ISIN", spIn.getAsString("ISIN"));
			String isinOid = spIn.getAsString("ISIN_OID");

			spIn.put("ISIN", spIn.get("ISIN"));
			spIn = spIn.setServiceName(MksServiceEnum.SEC_GET_SEC_CLASS);
			spIn = ServiceExecuter.execute(spIn);
			String secClassCode = spIn.getAsString("SEC_CLASS_CODE");
			IsinsMic isinMic = session.get(IsinsMic.class, relatedPon.getIsinMicOid());
			notifSp.put("MIC", isinMic.getMic().getMic());

			spIn = PonUtil.getMemberSP("", relatedPon.getIssuerMbrCodeOid());
			notifSp.put("MEMBER_ID", spIn.getAsString("MBR_ID"));
			notifSp.put("AMOUNT", relatedPon.getPublicOfferAmount());
			notifSp.put("PROCESS_DATE", MKKDateTimeUtil.formatAsDateSlash(MKKDateTimeUtil.parseMKKDateFormattedString(relatedPon.getProcessDate())));

			if (StringUtils.equals(KSPConstants.SECURITY_CLASS_CODE_VDK, secClassCode)
					|| StringUtils.equals(KSPConstants.SECURITY_CLASS_CODE_VARANT, secClassCode)
					|| StringUtils.equals(KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL, secClassCode)) {
				String purpose = "";
				if (StringUtils.equals(KSPConstants.SECURITY_CLASS_CODE_VDK, secClassCode)
						|| StringUtils.equals(KSPConstants.SECURITY_CLASS_CODE_VARANT, secClassCode)) {
					purpose = PonConstants.PURPOSE_VR_PON_NOTIF;
				}
				else if (StringUtils.equals(KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL, secClassCode)) {
					String borsaIslemSirasi = PonUtil.getDefinedOSTDesc(isinOid);
					if (StringUtils.equals(KSPConstants.OST_BORSA_ISLEM_SIRASI_ACIK, borsaIslemSirasi)) {
						purpose = PonConstants.PURPOSE_OST_OPEN_PON_NOTIF;
					}
					else if (StringUtils.equals(KSPConstants.OST_BORSA_ISLEM_SIRASI_KAPALI, borsaIslemSirasi)) {
						purpose = PonConstants.PURPOSE_OST_CLOSE_PON_NOTIF;
					}
				}
				notifSp.put("MESSAGE_OID", orderSP.getAsString("MESSAGE_OID"));
				notifSp.put("PURPOSE", purpose);
				notifSp.put("MSG_FUNCTION", purpose);
				spIn.clear();
				spIn.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_MSG_FUNC);
				spIn.put("MSG_FUNC_CODE", purpose);
				notifSp.put("MSG_FUNCTION_OID", ServiceExecuter.execute(spIn).getAsString("MSG_FUNC_OID"));
				PonUtil.call_NOTIFICATION(notifSp, "", ErrorConstants._0000_errorCode, "", false);
			}
			try {
				session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(relatedPon);
				session.refresh(relatedPon);
			}
			catch (HibernateException e) {
				throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu baska bir kullanici tarafindan degistirildi.");
			}
			relatedPon.setStateCode(KSPConstants.ORDER_STATUE_COMPLETED);
			session.update(relatedPon);
			session.flush();
			notifSp.clear();
			if (StringUtils.equals(KSPConstants.SECURITY_CLASS_CODE_HS, secClassCode)
					&& StringUtils.equals(relatedPon.getOpType(), PonConstants.PON_KAYDI_IHRAC)) {
				SP spTemp = new SP();
				spTemp.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_MSG_FUNC);
				spTemp.put("MSG_FUNC_CODE", PonConstants.PURPOSE_MAIL_PON_NOTIF);
				spTemp = ServiceExecuter.execute(spTemp);
				notifSp.put("MESSAGE_OID", orderSP.getAsString("MESSAGE_OID"));
				notifSp.put("MSG_FUNCTION_OID", spTemp.getAsString("MSG_FUNC_OID"));
				notifSp.put("PURPOSE", PonConstants.PURPOSE_MAIL_PON_NOTIF);
				notifSp.put("MSG_FUNCTION", PonConstants.PURPOSE_MAIL_PON_NOTIF);
				notifSp.put("MEMBER_ID", spIn.getAsString("MBR_ID"));
				PonUtil.call_NOTIFICATION(notifSp, "", ErrorConstants._0000_errorCode, "", false);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return new SP();
	}

	public static SP calculateBoardPrice(SP spin) throws KSPException {
		Session session = null;
		SP outSP = new SP();
		outSP.put("KURUL_UCRETI", "0");
		try {
			Isin isin = null;
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select isin from Isin as isin where isin.isin =:isin");
			query.setParameter("isin", spin.get(PonConstants.PON_ISIN).toString());
			if (query.list().size() > 0) {
				isin = (Isin) query.list().get(0);
				if (StringUtils.equals(isin.getSalePlace(), PonConstants.YURT_ICI)) {
					BigDecimal kurulUcreti;
					BigDecimal girilenAdet = spin.get(PonConstants.PON_OFFER_AMOUNT).toBigDecimal();
					BigDecimal vadeOrani = new BigDecimal(0);
					BigDecimal iskontaOrani = new BigDecimal(1);
					BigDecimal ihracDovizKuru;

					SP controlSP = new SP();
					controlSP.put("SEC_TYPE_CODE", isin.getDetClassCode());
					controlSP.setServiceName(MksServiceEnum.SEC_GET_SEC_CLASS);
					controlSP = ServiceExecuter.execute(controlSP);

					if (PonUtil.existInSecTypes(isin.getDetClassCode())) {
						MKKDateTime isinVade = new MKKDateTime(isin.getVadesi());
						MKKDateTime isinVadeBaslangici = new MKKDateTime(isin.getMaturityStartDate());
						int fark = MKKDateTimeUtil.getTotalDaysBetweenTwoDate(isinVadeBaslangici, isinVade);
						vadeOrani = PonUtil.getRegistrationFeeRatio(fark, isin.getDetClassCode()).getRatio();
					}
					Member ihracciUye = session.get(Member.class, isin.getMbrIdOid());
					
					String discountParamsStr = CacheUtil.getGeneralParamValue(PonConstants.HA10_DISCOUNTS_BY_SEC_CLASS_AND_MBR_TYPE, "");
					
					boolean hasParamMatch = false;
					if(!StringUtils.isBlank(discountParamsStr)) {
						String[] discountParamList = discountParamsStr.trim().split(","); // OST/D/0.25,VDK/E/0.50
						String[] paramMap;
						for(String discountParam : discountParamList) {
							paramMap = discountParam.trim().split("/"); // OST/D/0.25
							if (StringUtils.equals(paramMap[0], controlSP.getAsString(KSPParameterConstants.PARAM_KEY_SEC_CLASS_CODE))
									&& StringUtils.contains(paramMap[1],ihracciUye.getMemberType().getMbrTypeCode())) {
								iskontaOrani = BigDecimal.ONE.subtract(BigDecimal.valueOf(Double.parseDouble(paramMap[2])));
								hasParamMatch = true;
								break;
							}
						}
					}
					if(!hasParamMatch && StringUtils.equals(KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL, controlSP.getAsString(KSPParameterConstants.PARAM_KEY_SEC_CLASS_CODE))
								&& StringUtils.contains(CacheUtil.getGeneralParamByKeyCode("DISCOUNTED_MBR_TYPES").getKeyValue(),ihracciUye.getMemberType().getMbrTypeCode())) {
						iskontaOrani = BigDecimal.ONE.subtract(new BigDecimal(CacheUtil.getGeneralParamByKeyCode("DISCOUNTED_MEMBER_RATIO").getKeyValue()));
					}

					if (StringUtils.equals(isin.getOdemeTuru(), "TL"))
						ihracDovizKuru = new BigDecimal(1);
					else
						ihracDovizKuru = isin.getIhracDovizKuru();

					kurulUcreti = girilenAdet.multiply(vadeOrani).multiply(iskontaOrani).multiply(ihracDovizKuru);
					kurulUcreti = kurulUcreti.setScale(2, BigDecimal.ROUND_HALF_UP);

					String secTypes[];
					List<?> secTypesL;
					try {
						secTypes = CacheUtil.getGeneralParamByKeyCode("SEC_TYPES_DEFINED_NON_CURRENCY", "").getKeyValue().split(",");
						secTypesL = new ArrayList(Arrays.asList(secTypes));
					}
					catch (Exception e) {
						secTypes = null;
						secTypesL = null;
					}
					if (null != secTypesL && secTypesL.contains(isin.getDetClassCode()))
						kurulUcreti = girilenAdet.multiply(vadeOrani).multiply(iskontaOrani).multiply(ihracDovizKuru).multiply(isin.getRegValue());
					else
						kurulUcreti = girilenAdet.multiply(vadeOrani).multiply(iskontaOrani).multiply(ihracDovizKuru);

					kurulUcreti = kurulUcreti.setScale(2, BigDecimal.ROUND_HALF_UP);

					outSP.put("KURUL_UCRETI", kurulUcreti.toString());
				}
			}
			else
				outSP.put("KURUL_UCRETI", "0");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return outSP;
	}

	public final static LmtIssueLimit getDefinedLimit(String issueLimNo, String issuerMbrOid, String opStat) throws KSPException {
		LmtIssueLimit issueLim = null;
		try {
			Session session = HibernateUtil.getSession();
			String queryStr = "select issueLim from LmtIssueLimit issueLim where issueLim.issueLimitNo =:issueLimNo and issueLim.issuerMbrOid = :issuerMbrOid  ";
			if (!StringUtils.isEmpty(opStat))
				queryStr += "and issueLim.opStat=:opStat";

			Query<?> query = session.createQuery(queryStr);
			query.setParameter("issuerMbrOid", issuerMbrOid);
			query.setParameter("issueLimNo", issueLimNo);
			if (!StringUtils.isEmpty(opStat))
				query.setParameter("opStat", opStat);

			List list = query.list();
			if (list.size() > 0) {
				issueLim = (LmtIssueLimit) list.get(0);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return issueLim;
	}

	public static LmtIssueLimitsIsinRel getDefinedLimitRel(String isinOid) throws KSPException {
		LmtIssueLimitsIsinRel issueLimIsinRel = null;
		try {
			Session session = HibernateUtil.getSession();
			String queryStr = "select isl from LmtIssueLimitsIsinRel isl, IsinsMic im where isl.isinMicOid = im.objid and im.isin.objid = :isinOid  ";
			Query<?> query = session.createQuery(queryStr);
			query.setParameter("isinOid", isinOid);
			List list = query.list();
			if (list.size() > 0) {
				issueLimIsinRel = (LmtIssueLimitsIsinRel) list.get(0);
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return issueLimIsinRel;
	}

	public static PromotionDef getPromotionDef(String promRef, String opStat) throws KSPException {
		PromotionDef proDef = null;
		try {
			Session session = HibernateUtil.getSession();
			Query prQuery = session
					.createQuery("select prmd from PromotionDef prmd where prmd.promotionReference=:promotionReference and prmd.opStat=:opStat ");
			prQuery.setParameter("promotionReference", promRef);
			prQuery.setParameter("opStat", opStat);

			List promDList = prQuery.list();
			if (promDList.size() > 0)
				proDef = (PromotionDef) promDList.get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return proDef;
	}

	public static SP definePromotionInvTypePieced(String promoInvTypes) throws KSPException {

		SP promoSP = new SP();
		promoInvTypes = promoInvTypes == null ? "" : promoInvTypes;
		String value[] = promoInvTypes.split(",");
		String promoInvTypesText = "";

		for (int k = 0; k < value.length; k++) {

			if (value[k].equals("DR")) {
				promoSP.put("PROMOTION_INV_TYPE_DR", true);
				promoInvTypesText = "Yerli Gerçek, ";
			}
			if (value[k].equals("DL")) {
				promoSP.put("PROMOTION_INV_TYPE_DL", true);
				promoInvTypesText = promoInvTypesText + "Yerli Tüzel, ";
			}
			if (value[k].equals("DF")) {
				promoSP.put("PROMOTION_INV_TYPE_DF", true);
				promoInvTypesText = promoInvTypesText + "Yerli Fon, ";
			}
			if (value[k].equals("DT")) {
				promoSP.put("PROMOTION_INV_TYPE_DT", true);
				promoInvTypesText = promoInvTypesText + "Yerli Yatırım Ortaklığı, ";
			}
			if (value[k].equals("DO")) {
				promoSP.put("PROMOTION_INV_TYPE_DO", true);
				promoInvTypesText = promoInvTypesText + "Yerli Diğer, ";
			}
			if (value[k].equals("RR")) {
				promoSP.put("PROMOTION_INV_TYPE_RR", true);
				promoInvTypesText = promoInvTypesText + "Yabancı Gerçek, ";
			}
			if (value[k].equals("RL")) {
				promoSP.put("PROMOTION_INV_TYPE_RL", true);
				promoInvTypesText = promoInvTypesText + "Yabancı Tüzel, ";
			}
			if (value[k].equals("RF")) {
				promoSP.put("PROMOTION_INV_TYPE_RF", true);
				promoInvTypesText = promoInvTypesText + "Yabancı Fon, ";
			}
			if (value[k].equals("RO")) {
				promoSP.put("PROMOTION_INV_TYPE_RO", true);
				promoInvTypesText = promoInvTypesText + "Yabancı Diğer, ";
			}
		}

		promoSP.put("PROMOTION_INV_TYPES_TEXT", promoInvTypesText.length() > 0 ? promoInvTypesText.substring(0, promoInvTypesText.length() - 2) : "");

		return promoSP;
	}

	public static SP call_SERVICE_DIBS_MENKULKIYMET_GET_DIBSDESC_BY_ISINOID(String isinOid) throws KSPException {
		SP spout = null;
		try {
			SP temp = new SP();
			temp.setServiceName(MksServiceEnum.DIBS_MENKULKIYMET_GET_DIBSDESC_BY_ISINOID);
			temp.put("ISIN_OID", isinOid);
			spout = ServiceExecuter.execute(temp);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spout;
	}

	public static BigDecimal getBalanceByIsinMicOid(String isinMicOid) throws SQLException  {
		BigDecimal balanceISIN = new BigDecimal(0);
		Connection conn = null;
		ResultSet result = null;
		PreparedStatement prep = null;
		try {
			conn = JdbcUtil.getConnection(KSPConstants.MKKDS);
			prep = conn.prepareStatement("select nvl(sum(b.balance), 0) as balance from Balances b where b.isin_mic_oid = ? and b.is_last = 'E' ");
			prep.setString(1, isinMicOid);
			result = prep.executeQuery();
			if (result.next())
				balanceISIN = result.getBigDecimal("balance");
		}
	
		finally {
			JdbcUtil.closeAll(conn, prep, result);
		}
		return balanceISIN;
	}

	public static boolean existInSecTypes(String detClassCode) throws KSPException  {
		boolean existInSecTypes = false;

		try {
			String secTypes = CacheUtil.getGeneralParamByKeyCode("HA10_SEC_TYPES").getKeyValue();
			String[] secTypeArray = secTypes.split(",");
			for (int i = 0; i < secTypeArray.length; i++) {
				if (StringUtils.equals(secTypeArray[i], detClassCode)) {
					existInSecTypes = true;
					break;
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return existInSecTypes;
	}

	public static boolean existInSecTypesAU(String detClassCode) throws KSPException {
		boolean existInSecTypesAU = false;

		try {
			String secTypes = CacheUtil.getGeneralParamByKeyCode("SEC_TYPES_DEFINED_NON_CURRENCY").getKeyValue();
			String[] secTypeArray = secTypes.split(",");
			for (int i = 0; i < secTypeArray.length; i++) {
				if (StringUtils.equals(secTypeArray[i], detClassCode)) {
					existInSecTypesAU = true;
					break;
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return existInSecTypesAU;
	}

	public static BoardRegistrationFeeRatio getRegistrationFeeRatio(int fark, String secTypeCode) throws KSPException {
		BoardRegistrationFeeRatio brfr = null;
		try {
			Session session = HibernateUtil.getSession();
			Query q = session.createQuery(
					"select brfr from BoardRegistrationFeeRatio brfr where brfr.secTypeCode = :secTypeCode and brfr.dayCount1 <= :fark and dayCount2 >= :fark ");
			q.setParameter("secTypeCode", secTypeCode);
			q.setParameter("fark", Integer.toString(fark));
			List list = q.list();
			if (list.size() > 0)
				brfr = (BoardRegistrationFeeRatio) list.get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return brfr;
	}

	public static String getResultMessage(SP spResult, String messageID) throws KSPException, CSException {
		return getResultMessage(spResult, messageID, false);
	}

	public static String getResultMessage(SP spResult, String messageID, boolean throwIfErrorExists) throws KSPException, CSException {
		boolean errorExists = false;

		StringBuilder messageBuilder = new StringBuilder();
		messageBuilder.append("Mesajınız ");
		messageBuilder.append(messageID);
		messageBuilder.append(" mesaj numarası ile sistemimize kaydedilmiştir.");
		messageBuilder.append("\n");

		if (spResult.existsKey("OFFER_REFERENCE_NUMBER")) {
			messageBuilder.append(spResult.getAsString("OFFER_REFERENCE_NUMBER"));
			messageBuilder.append(" referans numarasıyla sisteme kaydedilmiştir. \n");
		}

		for (int j = 1; j < spResult.getSize("LIST"); j++) {
			messageBuilder.append(j);

			if (spResult.existsKey("LIST", j, "OFFER_REFERENCE_NUMBER")) {
				messageBuilder.append(". emir  ");
				messageBuilder.append(spResult.getAsString("LIST", j, "OFFER_REFERENCE_NUMBER"));
				messageBuilder.append(" referans numarasıyla sisteme kaydedilmiştir. \n");
			}
			else {
				messageBuilder.append(". emrin sonucu  ");
			}

			messageBuilder.append(spResult.getAsString("LIST", j, "MESSAGE_ID"));
			messageBuilder.append("  ");
			messageBuilder.append(spResult.getAsString("LIST", j, "ORDER_NO"));
			messageBuilder.append("   ");
			messageBuilder.append(spResult.getAsString("LIST", j, "ERROR_CODE"));
			messageBuilder.append("   ");
			messageBuilder.append(spResult.getAsString("LIST", j, "ERROR_DETAILS"));
			messageBuilder.append("\n");

			if (!spResult.getAsString("LIST", j, "ERROR_CODE").equals(ErrorConstants._0000_errorCode))
				errorExists = true;
		}

		if (throwIfErrorExists && errorExists)
			ExceptionHandler.throwCSException(new CSException(0, messageBuilder.toString()));

		return messageBuilder.toString();
	}

	public static void checkHA65ErrorCode(String isinOid) throws KSPException {

		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select dc from VDMKCouponDesc dc where dc.isinOid = :isinOid and dc.opType = 'A' and dc.opStat <>'ON' ");
			query.setParameter("isinOid", isinOid);
			List<?> list = query.list();
			if (list.size() > 0)
				throw new KSPException(ErrorConstants.HA65_errorCode, "");

			query = session.createQuery("select dd from VDMKDesc dd where dd.isinOid = :isinOid and dd.opType='A' and dd.opStat <> 'ON' ");
			query.setParameter("isinOid", isinOid);
			list = query.list();
			if (list.size() > 0)
				throw new KSPException(ErrorConstants.HA65_errorCode, "");

			query = session.createQuery("select ostd from OSTDesc ostd where ostd.isinOid =:isinOid  and ostd.opStat <>'ON'");
			query.setParameter("isinOid", isinOid);
			list = query.list();
			if (list.size() > 0)
				throw new KSPException(ErrorConstants.HA65_errorCode, "");

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	@SuppressWarnings("unchecked")
	public static Isin getIsin(String isinKod, String isinOid) throws KSPException {
		Session session = null;
		List<Isin> isinList = null;
		String str = "";
		try {
			session = HibernateUtil.getSession();
			Isin isin = null;
			if (StringUtils.isNotEmpty(isinKod))
				str = "select isin from Isin as isin where isin.isin =:isin";
			else if (StringUtils.isNotEmpty(isinOid))
				str = "select isin from Isin isin where isin.objid = :isinOid";
			Query<Isin> query = session.createQuery(str);
			if (StringUtils.isNotEmpty(isinKod))
				query.setParameter("isin", isinKod);
			else if (StringUtils.isNotEmpty(isinOid))
				query.setParameter("isinOid", isinOid);

			query.setMaxResults(1);
			isinList = query.list();
			if (isinList.size() == 1) {
				isin = isinList.get(0);
				return isin;
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}
	
	
	@SuppressWarnings("unchecked")
	public static Mic getDefinedMic(String mic) throws KSPException {
		Session session = null;
		List<Mic> listMic = null;
		Mic mics = null;
		try {
			session = HibernateUtil.getSession();
			Query<Mic> query = session.createQuery("select mic from Mic as mic where mic.mic =:mic");
			query.setParameter("mic", mic);
			query.setMaxResults(1);
			listMic = query.list();
			if (listMic.size() == 1) {
				 mics = listMic.get(0);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return mics;
	}
	
	@SuppressWarnings("unchecked")
	public static SecurityEntry getSecurityEntry(String isin, String opStat) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			Query<SecurityEntry> query = session.createQuery(" select entry from SecurityEntry entry where entry.isin =:isin and entry.opStat= :opStat");
			query.setParameter("isin", isin);
			query.setParameter("opStat", opStat);
			List<SecurityEntry> list = query.list();
			if (!list.isEmpty())
				return  list.get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}

	@SuppressWarnings({ "unchecked" })
	public static IsinsMic getIsinsMic(String isin, String mic) throws KSPException {
		Session session = null;
		List<IsinsMic> isinMicList = null;
		IsinsMic isinMic = null;
		try {
			session = HibernateUtil.getSession();
			String str = "select isinmic from IsinsMic as isinmic where isinmic.isin.isin =:isin ";
			if (StringUtils.isNotEmpty(mic))
				str += "and isinmic.mic.mic =:mic";
			Query<IsinsMic> query = session.createQuery(str);
			query.setParameter(QUERY_PARAM_ISIN, isin);
			if (StringUtils.isNotEmpty(mic))
				query.setParameter(QUERY_PARAM_MIC, mic);
			query.setMaxResults(1);
			isinMicList = query.list();
			if (!isinMicList.isEmpty()) {
				isinMic = isinMicList.get(0);
			}
			HibernateUtil.evict(isinMic);
			return isinMic;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}
	
	/*
	 * Kodu bilinen AltHesabın OID'sini bulur.
	 * @throws KSPException
	 */
	public static String getSubAccountOidFromCode(String subAccCode) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_CODE);// "GET_SUBACCOUNT_FROM_CODE");
		spIn.put("subAccCode", subAccCode);
		SP spOut = ServiceExecuter.execute(spIn);
		if (spOut.existsKey("subAccOid"))
			return spOut.getAsString("subAccOid");
		return null;
	}
	
	
	public static SP getHcListByAccOid(String accOid) throws KSPException {
		SP outSp = new SP();

		outSp.put("MKK_HC_ACC_OID", accOid);
		outSp.setServiceName(MksServiceEnum.MKK_HC_FIND_ACC_RELATED_DISTRESS);// "MKK_HC_FIND_ACC_RELATED_DISTRESS");
		return ServiceExecuter.execute(outSp);
	}
	
	public static void exitHcTransaction(String hcListOid, String isinMicOid, String addDefCodeOid, BigDecimal amount, String reason)
			throws KSPException {
		SP distressCancelSp = new SP();
		distressCancelSp.setServiceName(MksServiceEnum.MKK_HC_EXIT_HC_TRANSACTION);// "MKK_HC_EXIT_HC_TRANSACTION");
		distressCancelSp.put("MKK_HC_LIST_OID", hcListOid);
		distressCancelSp.put("MKK_HC_ISIN_MIC_OID", isinMicOid);
		distressCancelSp.put("MKK_HC_ADD_DEF_CODE_OID", addDefCodeOid);
		distressCancelSp.put("MKK_HC_AMOUNT", amount);
		distressCancelSp.put("MKK_HC_REASON", reason);
		ServiceExecuter.execute(distressCancelSp);
	}
	
	public static boolean checkUserPrivilage(String userCode, String mbrId, String messageType, String messagePurpose) throws KSPException {
		
		SP privilage = new SP();
		privilage.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
		privilage.put(PARAM_KEY_USER_CODE, userCode);
		privilage.put(PARAM_KEY_MBR_ID, mbrId);
		privilage.put(PARAM_KEY_MSG_TYPE, messageType);
		privilage.put(PARAM_KEY_MSG_PURPOSE, messagePurpose);
		
		SP authSP = ServiceExecuter.executeInNewTx(privilage);
		
		if (authSP.isEmpty()) 
			throw new KSPException(ErrorConstants.MY04_errorCode, "Mesajı gönderen kullanıcının, mesaj bazında yetkisi olmalıdır.");
		
		return true;
	}
	
	/**
	 * 
	 * @param spIn
	 * @param t
	 * @param executeInNewTx
	 * @throws KSPException
	 */
	public static void makeNotification(SP spIn, String orderIndex, Throwable t, boolean executeInNewTx) throws KSPException {
		String errorCode = ErrorConstants._0000_errorCode;
		
		if (t != null) {
			errorCode = new KSPException(t).getCode();
			spIn.put("EXCEPTION_DETAIL", t.getMessage());
		}

		spIn.put("ERROR_CODE", errorCode);
		spIn.put("ORDER_INDEX", orderIndex != null ? orderIndex : "1");
		spIn.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);

		if (executeInNewTx)
			ServiceExecuter.executeInNewTx(spIn);
		else
			ServiceExecuter.execute(spIn);
	}
	
	/**
	 * @param 	spIn
	 * @param 	type
	 * @param 	purpose
	 * @return
	 * @throws 	KSPException
	 */
	public static SP createMessage(SP spIn, String type, String purpose) throws KSPException {
		try {
			SP messageSP = new SP();
			
			messageSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_PROCESS_MESSAGE);
			
			messageSP.putAll(spIn, 						new String[] { KSPConstants.MESSAGE_PARAM_SENDER_MEMBER_CODE, KSPConstants.MESSAGE_PARAM_SENDER_USER });
			
			messageSP.put(PARAM_KEY_RECEIVER, 			KSPConstants.MKK_CODE);
			messageSP.put(PARAM_KEY_PREPARATION_DATE, 	new MKKDateTime(true).toDateString());
			messageSP.put(PARAM_KEY_RECEIVED_DATE, 		new MKKDateTime(true).toDateString());
			messageSP.put(PARAM_KEY_VERSION, 			KSPConstants.VERSION);
			messageSP.put(PARAM_KEY_SENDER_REFERENCE, 	"");
			messageSP.put(PARAM_KEY_PURPOSE, 			purpose);
			messageSP.put(PARAM_KEY_TYPE, 				type);

			if (spIn.existsAndNotBlank(PARAM_KEY_CORE_RC)) {
				messageSP.put(PARAM_KEY_XML, 			spIn.get(PARAM_KEY_CORE_RC).toString());
				messageSP.put(PARAM_KEY_SIGN, 			spIn.get(PARAM_KEY_CORE_SIGN).toString());
			}
			else {
				messageSP.put(PARAM_KEY_XML, 			NO_SMARTCARD_IS_PRESENT);
				messageSP.put(PARAM_KEY_SIGN, 			"");
			}

			return ServiceExecuter.execute(messageSP);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return null;
	}
	
	/**
	 * 
	 * @param subAccountCode
	 * @return
	 * @throws KSPException
	 */
	public static String getSubAccountServiceByCode(String subAccountCode) throws KSPException {
		SP subAccountSP = new SP();
		
		subAccountSP.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_CODE);
		subAccountSP.put("subAccCode", subAccountCode);
		
		String subAccountOid = ServiceExecuter.execute(subAccountSP).getAsString("subAccOid");

		if (StringUtils.isEmpty(subAccountOid))
			throw new KSPException(ErrorConstants.Y001_errorCode, subAccountCode + " kodu ile tanımlı alt hesap türü bulunamadı.");
		
		return subAccountOid;		
	}
	
	/**
	 * 
	 * @param sender
	 * @param senderMember
	 * @param purpose
	 * @return
	 * @throws KSPException
	 */
	public static SP askForPrivilage(String sender, String senderMember, String purpose) throws KSPException {
		SP spin = new SP();
		
		spin.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
		spin.put(KSPParameterConstants.PARAM_KEY_USER_CODE, sender);
		spin.put(KSPParameterConstants.PARAM_KEY_MBR_ID, senderMember);
		spin.put(KSPParameterConstants.PARAM_KEY_MSG_TYPE, KSPConstants.ILK_HALKA_ARZ);
		spin.put(KSPParameterConstants.PARAM_KEY_MSG_PURPOSE, purpose);
		
		return ServiceExecuter.execute(spin);
	}
	
	/**
	 * OR46 Hesap Geçerlilik kontrolü yapar.
	 * 
	 * @param userType
	 * @param msgType
	 * @param msgFunction
	 * @param MemberID
	 * @param AccNo
	 * @param SendReceive
	 * @return
	 * @throws KSPException
	 */
	public static String validateAccount(String userType, String msgType, String msgFunction, String memberId, String accNo, String sendOrReceive) throws KSPException {
		SP accSP = new SP();
		
		accSP.put(PARAM_KEY_MEMBER_ID, memberId);
		accSP.put(PARAM_KEY_ACC_NO, accNo);
		accSP.put(PARAM_KEY_USER_TYPE, userType);
		accSP.put(PARAM_KEY_SEND_OR_RECEIVE, sendOrReceive);
		accSP.put(PARAM_KEY_MSG_TYPE, msgType);
		accSP.put(PARAM_KEY_MSG_FUNCTION, msgFunction);
		accSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_ACCOUNT);

		return ServiceExecuter.execute(accSP).getAsString(PARAM_KEY_ACC_OID);

	}
	
	public static SP getIsinMicByIsinAndMic(String isin, String mic) throws KSPException {
		SP spout = null;
		try {
			SP temp = new SP();
			temp.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
			temp.put(PARAM_KEY_ISIN, isin);
			temp.put(PARAM_KEY_MIC, mic);
			spout = ServiceExecuter.execute(temp);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spout;
	}
	
	public static SP validateAddDefCode(String sendOrReceive, String memberId,  String addDeffCode, String userType, String msgType, String msgFunction ) throws KSPException {
		SP addDefSP = new SP();
		addDefSP.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_SEC_ADDEF);
		addDefSP.put(PARAM_KEY_SENDER_RECEIVER, 	sendOrReceive);
		addDefSP.put(PARAM_KEY_MBR_ID, 		     	memberId);
		addDefSP.put(PARAM_KEY_ADD_DEF_CODE, 		addDeffCode);
		addDefSP.put(PARAM_KEY_USER_TYPE, 			userType);
		addDefSP.put(PARAM_KEY_MSG_TYPE, 			msgType);
		addDefSP.put(PARAM_KEY_MSG_FUNCTION, 		msgFunction);

		return ServiceExecuter.execute(addDefSP);
	}
	
	@SuppressWarnings("unchecked")
	private static boolean isLmtSecGroupSalesTypeExist(LmtIssueLimit lmtIssueLimit , Isin isin) throws  KSPException, DaoException {
		
		Set<LmtSecGroupItem> secGroupItems = lmtIssueLimit.getSecGroup().getSecGroupItems();
		for (LmtSecGroupItem groupItem : secGroupItems ) {
			SecType secTypes =  HibernateUtil.getSession().get(SecType.class, groupItem.getSecTypeOid());
			if (StringUtils.equals(secTypes.getSecTypeCode(), isin.getDetClassCode())) {
				if (lmtIssueLimit.getSaleType() != null && StringUtils.contains(lmtIssueLimit.getSaleType(), isin.getSatisSekli())) {
					 return true;
				}
			}
		}
		
		return false;
	}
	
	@SuppressWarnings("unchecked")
	private static ExchangeRate getExchangeRateByCurrencyDateAndCurrencyCode(String currencyDate, String currencyCode) throws DaoException, KSPException {

		StringBuilder queryString = new StringBuilder();
		queryString.append("select er from ExchangeRate                                   ");
		queryString.append(" where er.currencyDate = to_date(:currencyDate,'YYYYMMDD')    ");
		queryString.append("   and er.currency.currencyCode = :currencyCode               ");

		Query<ExchangeRate> query = HibernateUtil.getSession().createQuery(queryString.toString());
		query.setParameter("currencyDate", currencyDate);
		query.setParameter("currencyCode", currencyCode);

		if (query.list().size() < 1)
			throw new KSPException(ErrorConstants.H228_errorCode, "İhraç kur tarihi girilmelidir.");

		return (ExchangeRate) query.list().get(0);

	}
	
	@SuppressWarnings("unchecked")
	public static LmtIssueLimit getDefinedLimitByIssueLimitNoAndOpStat(String issueLimitNo, String opStat) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("  select issueLim                              ");
			queryBuilder.append("    from LmtIssueLimit issueLim                ");
			queryBuilder.append("   where issueLim.issueLimitNo =:issueLimitNo  ");

			if (!StringUtils.isEmpty(opStat))
				queryBuilder.append(" and issueLim.opStat =:opStat              ");

			Query<LmtIssueLimit> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_ISSUE_LIMIT_NO, issueLimitNo);

			if (!StringUtils.isEmpty(opStat))
				query.setParameter(QUERY_PARAM_OP_STAT, opStat);

			List<LmtIssueLimit> list = query.list();
			
			if (!list.isEmpty())
				return list.get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}

}