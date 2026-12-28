package tr.com.mkk.ksp.pon;

import java.math.BigDecimal;

import org.hibernate.HibernateException;
import org.hibernate.LockMode;
import org.hibernate.LockOptions;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.MessageDetailUtil;
import tr.com.mkk.ksp.common.csv.CsvReader;
import tr.com.mkk.ksp.common.date.MKKDateTime;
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
import tr.com.mkk.ksp.pon.internal.PonConstants;
import tr.com.mkk.ksp.pon.internal.PonUtil;
import tr.com.mkk.ksp.pon.orm.PublicOfferTransfer;
import tr.com.mkk.ksp.pon.orm.PublicOfferTransferLog;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * İhraç Dağıtım Talebi işlemlerinin gerçekleştirildiği sınıftır.
 * 
 * @author vdogan
 * @ex-author cparlak
 * @ex-author abaser
 * @ex-author toner
 * @author merden To change the template for this generated type comment go to
 *         Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
@Component(name = MksComponent.Pon)
public class HA14 {

	public static void validator_PON(SP spin) throws KSPException {
		if (spin.get(PonConstants.PON_OFFER_REFERENCE_NUMBER) == null) {
			throw new KSPException(ErrorConstants.TM191_errorCode, "Validation Error : Reference numarası dolu olmalıdır.");
		}
	}

	/**
	 * Halka Arz Virman ONAY işlemini gerçekleştiren servis.
	 * 
	 * @param orderSP
	 * @return SP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.PON_TRANSFER_CONFIRMATION, validatorMethod = "validator_PON")
	public SP processOrder_CONFIRM_PON_TRANSFER(SP orderSP) throws KSPException {
		Session session = null;

		try {

			String orderIndex = orderSP.getAsString(PonConstants.PON_ORDER_INDEX);

			String senderUserCode = orderSP.getAsString(PonConstants.MESSAGE_SENDER_USER);
			String senderUserType = orderSP.getAsString(PonConstants.MESSAGE_SENDER_USER_TYPE);
			String senderMember = orderSP.getAsString(PonConstants.MESSAGE_SENDER_MEMBER_CODE);
			String msgType = orderSP.getAsString(PonConstants.MESSAGE_TYPE_CODE);
			String msgPurpose = orderSP.getAsString(PonConstants.MESSAGE_PURPOSE);
			String msgIdOid = orderSP.getAsString("MESSAGE_OID");

			String referenceNr = orderSP.getAsString(PonConstants.PON_OFFER_REFERENCE_NUMBER);

			SP privilage = new SP();
			privilage.put("USER_CODE", senderUserCode);
			privilage.put("MSG_TYPE", msgType);
			privilage.put("MSG_PURPOSE", msgPurpose);
			privilage.put("MBR_ID", senderMember);

			PonUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(privilage);

			PublicOfferTransfer relatedPon = PonUtil.getPonTransferInfoFromRerenceNumber(referenceNr, PonConstants.PON_TRANSFER_NEW);

			if (!relatedPon.getStateCode().equals(KSPConstants.ORDER_STATUE_ENTER))
				throw new KSPException(ErrorConstants.TM148_errorCode,
						"Onaylanmak istenen halka arz virmanının durum kodu Giriş olarak sistemde kayıtlı değil.");

			SP issuerMemberSP = new SP();
			issuerMemberSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);
			issuerMemberSP.put("MBR_OID", relatedPon.getIssuerMbrCodeOid());
			issuerMemberSP.put("USER_TYPE", senderUserType);
			issuerMemberSP.put("MSG_TYPE", msgType);
			issuerMemberSP.put("MSG_FUNCTION", msgPurpose);
			issuerMemberSP.put("SEND_OR_RECEIVE", KSPConstants.SENDER);
			SP issuerMemberSPout = ServiceExecuter.execute(issuerMemberSP);

			String senderIssuerMbrId = "";
			String senderIssuerMbrOid = "";
			if (!(null == issuerMemberSPout || issuerMemberSPout.isEmpty())) {
				senderIssuerMbrId = issuerMemberSPout.existsKey("MBR_ID") ? issuerMemberSPout.getAsString("MBR_ID") : "";
				senderIssuerMbrOid = issuerMemberSPout.existsKey("MBR_OID") ? issuerMemberSPout.getAsString("MBR_OID") : "";
			}

			if ("".equals(senderIssuerMbrId) || "".equals(senderIssuerMbrOid))
				MkkLogger.log(MkkLevel.INFO, "Gonderen ihracci kurum tanimli degil.");

			SP interMemberSP = new SP();
			interMemberSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);
			interMemberSP.put("MBR_OID", relatedPon.getMemberCodeOid());
			interMemberSP.put("USER_TYPE", senderUserType);
			interMemberSP.put("MSG_TYPE", msgType);
			interMemberSP.put("MSG_FUNCTION", msgPurpose);
			interMemberSP.put("SEND_OR_RECEIVE", KSPConstants.RECEIVER);
			SP interMemberSPout = ServiceExecuter.execute(interMemberSP);

			String receiverMbrId = "";
			String receiverMbrClassCode = "";
			if (!(null == interMemberSPout || interMemberSPout.isEmpty())) {
				receiverMbrId = interMemberSPout.existsKey("MBR_ID") ? interMemberSPout.getAsString("MBR_ID") : "";
				receiverMbrClassCode = interMemberSPout.existsKey("MBR_CLASS_CODE") ? interMemberSPout.getAsString("MBR_CLASS_CODE") : "";
			}

			if ("".equals(receiverMbrId) || "".equals(receiverMbrClassCode))
				MkkLogger.log(MkkLevel.INFO, "Alici kurum tanimli degil.");

			if (KSPConstants.IHRACCI.equals(receiverMbrClassCode)) {
				if (!receiverMbrId.equals(senderIssuerMbrId))
					throw new KSPException(ErrorConstants.IH05_errorCode,
							"Alıcı kurum İhraçcı Üye ise Alıcı kurum kodu, Gönderen ihraçcı kurum kodu ile aynı olmalıdır.");
			}

			SP issuerAccClassSP = new SP();
			issuerAccClassSP.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
			issuerAccClassSP.put("OID", relatedPon.getIssuerAccountOid());
			SP issuerAccClassSPout = ServiceExecuter.execute(issuerAccClassSP);

			String senderIssuerAccClass = "";
			if (!(null == issuerAccClassSPout || issuerAccClassSPout.isEmpty())) {
				senderIssuerAccClass = issuerAccClassSPout.existsKey("ACC_CLASS") ? issuerAccClassSPout.getAsString("ACC_CLASS") : "";
			}

			if ("".equals(senderIssuerAccClass))
				MkkLogger.log(MkkLevel.INFO, "Gonderen ihracci kuruma ait hesap tanimli degil.");

			SP accountClassSP = new SP();
			accountClassSP.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
			accountClassSP.put("OID", relatedPon.getInvestorAccountOid());
			SP accountClassSPout = ServiceExecuter.execute(accountClassSP);

			String accClassCodeReceiver = "";
			if (!(null == accountClassSPout || accountClassSPout.isEmpty()))
				accClassCodeReceiver = accountClassSPout.existsKey("ACC_CLASS") ? accountClassSPout.getAsString("ACC_CLASS") : "";

			if ("".equals(accClassCodeReceiver))
				MkkLogger.log(MkkLevel.INFO, "Alici hesaba ait hesap sinifi tanimli degil.");

			if (!"".equals(senderIssuerAccClass) && (!(senderIssuerAccClass.equals(KSPConstants.IHRACCI_HAVUZ_HESABI)
					|| senderIssuerAccClass.equals(KSPConstants.IHRACCI_STLBLR_PYLR_HSB)))) {

				SP accountSP = new SP();
				accountSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_ACCOUNT);
				accountSP.put("ACC_OID", relatedPon.getIssuerAccountOid());
				accountSP.put("USER_TYPE", senderUserType);
				accountSP.put("MSG_TYPE", msgType);
				accountSP.put("MSG_FUNCTION", msgPurpose);
				accountSP.put("SEND_OR_RECEIVE", KSPConstants.SENDER);
				ServiceExecuter.execute(accountSP);
			}

			if (!accClassCodeReceiver.equals(KSPConstants.YURTDISI_IHRAC_HESABI)) {

				SP accountSP = new SP();
				accountSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_ACCOUNT);
				accountSP.put("ACC_OID", relatedPon.getInvestorAccountOid());
				accountSP.put("USER_TYPE", senderUserType);
				accountSP.put("MSG_TYPE", msgType);
				accountSP.put("MSG_FUNCTION", msgPurpose);
				accountSP.put("SEND_OR_RECEIVE", KSPConstants.RECEIVER);
				ServiceExecuter.execute(accountSP);

			}

			SP securitySP = new SP();
			securitySP.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_ISIN_MIC);
			securitySP.put("ISIN_MIC_OID", relatedPon.getIsinMicOid());
			securitySP.put("USER_TYPE", senderUserType);
			securitySP.put("MSG_TYPE", msgType);
			securitySP.put("MSG_FUNCTION", msgPurpose);
			ServiceExecuter.execute(securitySP);

			PonUtil.controlHATransference(relatedPon.getIsinMicOid(), accClassCodeReceiver);

			if (KSPConstants.ISLEM_YAPAMAZ.equals(relatedPon.getAddDefCodeOid()))
				throw new KSPException(ErrorConstants.TM707_errorCode, "X ektanımlı bakiye aktarılamaz.");

			SP addDefCodeValidSP = new SP();
			addDefCodeValidSP.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_SEC_ADDEF);
			addDefCodeValidSP.put("ADD_DEF_OID", relatedPon.getAddDefCodeOid());
			addDefCodeValidSP.put("USER_TYPE", senderUserType);
			addDefCodeValidSP.put("MSG_TYPE", msgType);
			addDefCodeValidSP.put("MSG_FUNCTION", msgPurpose);
			addDefCodeValidSP.put("SENDER_RECEIVER", KSPConstants.SENDER);
			addDefCodeValidSP.put("MBR_ID", senderMember);
			ServiceExecuter.execute(addDefCodeValidSP);

			SP addDefCodeValidSP2 = new SP();
			addDefCodeValidSP2.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_SEC_ADDEF);
			addDefCodeValidSP2.put("ADD_DEF_OID", relatedPon.getAddDefCodeOid());
			addDefCodeValidSP2.put("USER_TYPE", senderUserType);
			addDefCodeValidSP2.put("MSG_TYPE", msgType);
			addDefCodeValidSP2.put("MSG_FUNCTION", msgPurpose);
			addDefCodeValidSP2.put("SENDER_RECEIVER", KSPConstants.RECEIVER);
			addDefCodeValidSP2.put("MBR_OID", relatedPon.getMemberCodeOid());
			ServiceExecuter.execute(addDefCodeValidSP2);

			SP isinMicSP = new SP();
			isinMicSP.setServiceName(MksServiceEnum.SECURITIES_GET_ISIN);
			isinMicSP.put("ISIN_MIC_OID", relatedPon.getIsinMicOid());

			isinMicSP = ServiceExecuter.execute(isinMicSP);
			if (isinMicSP.isEmpty())
				throw new KSPException(ErrorConstants.H022_errorCode, "Tanımsız ISIN");

			if (!isinMicSP.getAsString("MBR_ID_OID").equals(senderIssuerMbrOid)) {
				throw new KSPException(ErrorConstants.H022_errorCode, "ISIN kodu ihraçcı üye koduna ait olmalıdır");
			}

			BigDecimal issuerMemberAccountBalance;
			String serbestSubAccOid = PonUtil.call_GET_SUBACCOUNT_SERVICE_BY_CODE(KSPConstants.SERBEST).getAsString("subAccOid");

			SP issuerMemberBalanceSP = new SP();
			issuerMemberBalanceSP.setServiceName(MksServiceEnum.INSTRUCTION_GET_BALANCE);
			issuerMemberBalanceSP.put("ACCOUNT_OID", relatedPon.getIssuerAccountOid());
			issuerMemberBalanceSP.put("SUBACCOUNT_OID", serbestSubAccOid);
			issuerMemberBalanceSP.put("ISIN_MIC_OID", relatedPon.getIsinMicOid());
			issuerMemberBalanceSP.put("ADD_DEF_CODE_OID", relatedPon.getAddDefCodeOid());

			SP issuerMemberBalanceSPOut = ServiceExecuter.execute(issuerMemberBalanceSP);

			if (issuerMemberBalanceSPOut.get("BALANCE_COUNT").toInteger() == 0)
				throw new KSPException(ErrorConstants.B017_errorCode, " İhraçcı üye havuz hesabından bakiye bilgisi bulunamadı.");

			if (!issuerMemberBalanceSPOut.existsKey("BALANCE"))
				throw new KSPException(ErrorConstants.B017_errorCode, " İhraçcı üye havuz hesabından bakiye bilgisi bulunamadı.");
			else
				issuerMemberAccountBalance = new BigDecimal(issuerMemberBalanceSPOut.getAsString("BALANCE"));

			if (relatedPon.getPublicOfferAmount().compareTo(issuerMemberAccountBalance) > 0)
				throw new KSPException(ErrorConstants.B017_errorCode,
						" Virmanlanacak adet, ihraçcı üyenin hesap sınıfı 17 İHRAÇCI HAVUZ HESABI bakiyesinden küçük olmalıdır.");

			session = HibernateUtil.getSession();

			try {
				session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(relatedPon);
				session.refresh(relatedPon);
			}
			catch (HibernateException e) {
				throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu baska bir kullanici tarafindan degistirildi.");
			}

			relatedPon.setStateCode(KSPConstants.ORDER_STATUE_CONFIRM);
			PublicOfferTransferLog ponOrderLog = new PublicOfferTransferLog();
			ponOrderLog.setAddDefCodeOid(relatedPon.getAddDefCodeOid());
			ponOrderLog.setIsinMicOid(relatedPon.getIsinMicOid());
			ponOrderLog.setIssuerMbrCodeOid(relatedPon.getIssuerMbrCodeOid());
			ponOrderLog.setIssuerAccountOid(relatedPon.getIssuerAccountOid());
			ponOrderLog.setMsgIdOid(msgIdOid);
			ponOrderLog.setMsgSeqNo(new BigDecimal(orderIndex));
			ponOrderLog.setPublicOfferAmount(relatedPon.getPublicOfferAmount());
			ponOrderLog.setPublicOfferReferenceNumber(relatedPon.getPublicOfferReferenceNumber());
			ponOrderLog.setStateCode(KSPConstants.ORDER_STATUE_CONFIRM);
			ponOrderLog.setInvestorAccountOid(relatedPon.getInvestorAccountOid());
			ponOrderLog.setMemberCodeOid(relatedPon.getMemberCodeOid());
			ponOrderLog.setProcessDate(relatedPon.getProcessDate());
			ponOrderLog.setRecordStatus(KSPConstants.STATUS_ACTIVE);
			ponOrderLog.setTransferFlag(relatedPon.getTransferFlag());
			ponOrderLog.setPonTransferOid(relatedPon.getObjid());

			session.save(ponOrderLog);
			session.update(relatedPon);
			session.flush();

			PonUtil.call_NOTIFICATION(orderSP, orderIndex, ErrorConstants._0000_errorCode, "", false);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return new SP();

	}

	/**
	 * Halka Arz Virman İPTAL işlemini gerçekleştiren servis.
	 * 
	 * @param orderSP
	 * @return SP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.PON_TRANSFER_CANCEL, validatorMethod = "validator_PON")
	public SP processOrder_CANCEL_PON_TRANSFER(SP orderSP) throws KSPException {
		Session session = null;

		try {

			SP privilage = new SP();
			privilage.put("USER_CODE", orderSP.getAsString("SENDER"));
			privilage.put("MSG_TYPE", orderSP.getAsString("TYPE"));
			privilage.put("MSG_PURPOSE", orderSP.getAsString("PURPOSE"));
			privilage.put("MBR_ID", orderSP.getAsString(PonConstants.MESSAGE_SENDER_MEMBER_CODE));
			PonUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(privilage);

			PublicOfferTransfer relatedPon = PonUtil.getPonTransferInfoFromRerenceNumber(orderSP.getAsString(PonConstants.PON_OFFER_REFERENCE_NUMBER),
					PonConstants.PON_TRANSFER_NEW);

			if (!relatedPon.getStateCode().equals(KSPConstants.ORDER_STATUE_ENTER))
				throw new KSPException(ErrorConstants.TM148_errorCode,
						"Onaylanmak istenen halka arz virmanının durum kodu Giriş yada Onay olarak sistemde kayıtlı değil.");

			session = HibernateUtil.getSession();

			try {
				session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(relatedPon);
				session.refresh(relatedPon);
			}
			catch (HibernateException e) {
				throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu baska bir kullanici tarafindan degistirildi.");
			}

			relatedPon.setStateCode(KSPConstants.ORDER_STATUE_CANCEL);

			PublicOfferTransferLog ponOrderLog = new PublicOfferTransferLog();
			ponOrderLog.setAddDefCodeOid(relatedPon.getAddDefCodeOid());
			ponOrderLog.setIsinMicOid(relatedPon.getIsinMicOid());
			ponOrderLog.setIssuerMbrCodeOid(relatedPon.getIssuerMbrCodeOid());
			ponOrderLog.setIssuerAccountOid(relatedPon.getIssuerAccountOid());
			ponOrderLog.setMsgIdOid(orderSP.getAsString("MESSAGE_OID"));
			ponOrderLog.setMsgSeqNo(new BigDecimal(orderSP.getAsString(PonConstants.PON_ORDER_INDEX)));
			ponOrderLog.setPublicOfferAmount(relatedPon.getPublicOfferAmount());
			ponOrderLog.setPublicOfferReferenceNumber(relatedPon.getPublicOfferReferenceNumber());
			ponOrderLog.setStateCode(KSPConstants.ORDER_STATUE_CANCEL);
			ponOrderLog.setInvestorAccountOid(relatedPon.getInvestorAccountOid());
			ponOrderLog.setMemberCodeOid(relatedPon.getMemberCodeOid());
			ponOrderLog.setProcessDate(relatedPon.getProcessDate());
			ponOrderLog.setRecordStatus(KSPConstants.STATUS_ACTIVE);
			ponOrderLog.setTransferFlag(relatedPon.getTransferFlag());
			ponOrderLog.setPonTransferOid(relatedPon.getObjid());

			session.save(ponOrderLog);
			session.update(relatedPon);
			session.flush();

			PonUtil.call_NOTIFICATION(orderSP, orderSP.getAsString(PonConstants.PON_ORDER_INDEX), ErrorConstants._0000_errorCode, "", false);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return new SP();
	}

	/**
	 * Halka Arz Virman GİRİŞ işlemini gerçekleştiren servis.
	 * 
	 * @param orderSP
	 * @return SP
	 * @throws KSPException
	 */

	@MksService(serviceName = MksServiceEnum.PON_NEW_TRANSFER_ENTRY, validatorMethod = "validator_PON_NEW")
	public SP processOrder_NEW_PON_TRANSFER(SP orderSP) throws KSPException {
		Session session = null;
		try {

			String orderIndex = orderSP.getAsString(PonConstants.PON_ORDER_INDEX);

			String senderUserCode = orderSP.getAsString(PonConstants.MESSAGE_SENDER_USER);
			String senderUserType = orderSP.getAsString(PonConstants.MESSAGE_SENDER_USER_TYPE);
			String senderMember = orderSP.getAsString(PonConstants.MESSAGE_SENDER_MEMBER_CODE);
			String msgType = orderSP.getAsString(PonConstants.MESSAGE_TYPE_CODE);
			String msgPurpose = orderSP.getAsString(PonConstants.MESSAGE_PURPOSE);
			String msgIdOid = orderSP.getAsString("MESSAGE_OID");

			String senderIssuerMbrId = orderSP.getAsString(PonConstants.PON_ISSUER_MEMBER_CODE);
			String senderIssuerMbrAccNo = orderSP.getAsString(PonConstants.PON_ISSUER_ACCOUNT_NO);
			String mic = orderSP.getAsString(PonConstants.PON_MIC);
			String isin = orderSP.getAsString(PonConstants.PON_ISIN);
			String addDefCode = orderSP.getAsString(PonConstants.PON_ADDITIONAL_DEF_CODE);
			String amount = orderSP.getAsString(PonConstants.PON_OFFER_AMOUNT);
			String receiverMbrId = orderSP.getAsString(PonConstants.PON_ARACI_KURUM_KODU);
			String receiverMbrAccNo = orderSP.getAsString(PonConstants.PON_INVESTOR_ACCOUNT_NO);
			String referenceNr = orderSP.getAsString(PonConstants.PON_OFFER_REFERENCE_NUMBER);

			SP privilage = new SP();
			privilage.put("USER_CODE", senderUserCode);
			privilage.put("MSG_TYPE", msgType);
			privilage.put("MSG_PURPOSE", msgPurpose);
			privilage.put("MBR_ID", senderMember);

			PonUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(privilage);

			SP issuerMemberSP = new SP();
			issuerMemberSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);
			issuerMemberSP.put("MEMBER_ID", senderIssuerMbrId);
			issuerMemberSP.put("USER_TYPE", senderUserType);
			issuerMemberSP.put("MSG_TYPE", msgType);
			issuerMemberSP.put("MSG_FUNCTION", msgPurpose);
			issuerMemberSP.put("SEND_OR_RECEIVE", KSPConstants.SENDER);
			issuerMemberSP.put("MIC_CODE", mic);
			SP issuerMemberSPout = ServiceExecuter.execute(issuerMemberSP);

			String senderIssuerMbrOid = "";
			if (!(null == issuerMemberSPout || issuerMemberSPout.isEmpty()))
				senderIssuerMbrOid = issuerMemberSPout.existsKey("MBR_OID") ? issuerMemberSPout.getAsString("MBR_OID") : "";

			if ("".equals(senderIssuerMbrOid))
				MkkLogger.log(MkkLevel.INFO, "Gonderen ihracci kurum tanimli degil.");

			if (!senderIssuerMbrId.equals(senderMember))
				throw new KSPException(ErrorConstants.U018_errorCode, "İhraçcı Üye kodu, mesajı gönderen üye kodu ile aynı olmalıdır.");

			SP interMemberSP = new SP();
			interMemberSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);
			interMemberSP.put("MEMBER_ID", receiverMbrId);
			interMemberSP.put("USER_TYPE", senderUserType);
			interMemberSP.put("MSG_TYPE", msgType);
			interMemberSP.put("MSG_FUNCTION", msgPurpose);
			interMemberSP.put("SEND_OR_RECEIVE", KSPConstants.RECEIVER);
			interMemberSP.put("MIC_CODE", mic);

			SP interMemberSPout = ServiceExecuter.execute(interMemberSP);

			String receiverMbrOid = "";
			String receiverMbrClassCode = "";
			if (!(null == interMemberSPout || interMemberSPout.isEmpty())) {
				receiverMbrOid = interMemberSPout.existsKey("MBR_OID") ? interMemberSPout.getAsString("MBR_OID") : "";
				receiverMbrClassCode = interMemberSPout.existsKey("MBR_CLASS_CODE") ? interMemberSPout.getAsString("MBR_CLASS_CODE") : "";
			}

			if ("".equals(receiverMbrOid) || "".equals(receiverMbrClassCode))
				MkkLogger.log(MkkLevel.INFO, "Alici kurum tanimli degil.");

			if (KSPConstants.IHRACCI.equals(receiverMbrClassCode)) {
				if (!receiverMbrId.equals(senderIssuerMbrId))
					throw new KSPException(ErrorConstants.IH05_errorCode,
							"Alıcı kurum İhraçcı Üye ise Alıcı kurum kodu, Gönderen ihraçcı kurum kodu ile aynı olmalıdır.");
			}

			SP issuerAccClassSP = new SP();
			issuerAccClassSP.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
			issuerAccClassSP.put("MEMBER_ID", senderIssuerMbrId);
			issuerAccClassSP.put("ACC_NO", senderIssuerMbrAccNo);
			SP issuerAccClassSPout = ServiceExecuter.execute(issuerAccClassSP);

			String senderIssuerAccOid = "";
			String senderIssuerAccClass = "";
			if (!(null == issuerAccClassSPout || issuerAccClassSPout.isEmpty())) {
				senderIssuerAccOid = issuerAccClassSPout.existsKey("ACC_OID") ? issuerAccClassSPout.getAsString("ACC_OID") : "";
				senderIssuerAccClass = issuerAccClassSPout.existsKey("ACC_CLASS") ? issuerAccClassSPout.getAsString("ACC_CLASS") : "";
			}

			if ("".equals(senderIssuerAccOid) || "".equals(senderIssuerAccClass))
				MkkLogger.log(MkkLevel.INFO, "Gonderen ihracci kuruma ait hesap tanimli degil.");

			SP accountClassSP = new SP();
			accountClassSP.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
			accountClassSP.put("MEMBER_ID", receiverMbrId);
			accountClassSP.put("ACC_NO", receiverMbrAccNo);
			SP accountClassSPout = ServiceExecuter.execute(accountClassSP);

			String accClassCodeReceiver = "";
			String receiverAccOid = "";
			if (!(null == accountClassSPout || accountClassSPout.isEmpty())) {
				receiverAccOid = accountClassSPout.existsKey("ACC_OID") ? accountClassSPout.getAsString("ACC_OID") : "";
				accClassCodeReceiver = accountClassSPout.existsKey("ACC_CLASS") ? accountClassSPout.getAsString("ACC_CLASS") : "";
			}

			if ("".equals(receiverAccOid))
				MkkLogger.log(MkkLevel.INFO, "Alici kuruma ait hesap tanimli degil.");

			if ("".equals(accClassCodeReceiver))
				MkkLogger.log(MkkLevel.INFO, "Alici hesaba ait hesap sinifi tanimli degil.");

			if (!"".equals(senderIssuerAccClass) && (!(senderIssuerAccClass.equals(KSPConstants.IHRACCI_HAVUZ_HESABI)
					|| senderIssuerAccClass.equals(KSPConstants.IHRACCI_STLBLR_PYLR_HSB)))) {

				SP accountSP = new SP();
				accountSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_ACCOUNT);
				accountSP.put("MEMBER_ID", senderIssuerMbrId);
				accountSP.put("ACC_NO", senderIssuerMbrAccNo);
				accountSP.put("USER_TYPE", senderUserType);
				accountSP.put("MSG_TYPE", msgType);
				accountSP.put("MSG_FUNCTION", msgPurpose);
				accountSP.put("SEND_OR_RECEIVE", KSPConstants.SENDER);
				ServiceExecuter.execute(accountSP);
			}

			if (!accClassCodeReceiver.equals(KSPConstants.YURTDISI_IHRAC_HESABI)) {

				SP accountSP = new SP();
				accountSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_ACCOUNT);
				accountSP.put("MEMBER_ID", receiverMbrId);
				accountSP.put("ACC_NO", receiverMbrAccNo);
				accountSP.put("USER_TYPE", senderUserType);
				accountSP.put("MSG_TYPE", msgType);
				accountSP.put("MSG_FUNCTION", msgPurpose);
				accountSP.put("SEND_OR_RECEIVE", KSPConstants.RECEIVER);
				ServiceExecuter.execute(accountSP);

			}

			SP securitySP = new SP();
			securitySP.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_ISIN_MIC);
			securitySP.put("ISIN", isin);
			securitySP.put("MIC", mic);
			securitySP.put("USER_TYPE", senderUserType);
			securitySP.put("MSG_TYPE", msgType);
			securitySP.put("MSG_FUNCTION", msgPurpose);
			securitySP = ServiceExecuter.execute(securitySP);
			String isinMicOid = securitySP.getAsString("ISIN_MIC_OID");

			PonUtil.controlHATransference(isinMicOid, accClassCodeReceiver);

			if (KSPConstants.ISLEM_YAPAMAZ.equals(addDefCode))
				throw new KSPException(ErrorConstants.TM707_errorCode, "X ektanımlı bakiye aktarılamaz.");

			SP addDefCodeValidSP = new SP();
			addDefCodeValidSP.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_SEC_ADDEF);
			addDefCodeValidSP.put("ADD_DEF_CODE", addDefCode);
			addDefCodeValidSP.put("USER_TYPE", senderUserType);
			addDefCodeValidSP.put("MSG_TYPE", msgType);
			addDefCodeValidSP.put("MSG_FUNCTION", msgPurpose);
			addDefCodeValidSP.put("SENDER_RECEIVER", KSPConstants.SENDER);
			addDefCodeValidSP.put("MBR_ID", senderIssuerMbrId);

			SP addDefCodeValidSPout = ServiceExecuter.execute(addDefCodeValidSP);

			String isAddDefOpen = addDefCodeValidSPout.getAsString("IS_OPEN");
			String addDefCodeOid = addDefCodeValidSPout.getAsString("ADD_DEF_CODE_OID");

			if (accClassCodeReceiver.equals(KSPConstants.IHRACCI_ORTAK_HESABI)) {
				if (isAddDefOpen.equals(KSPConstants.HALKA_ACIK))
					throw new KSPException(ErrorConstants.TM443_errorCode,
							"Alıcı hesabın hesap sınıfı “6-Ortak hesabı” ise ektanımın halka açıklık durumu “halka açık” olmamalıdır");
			}

			SP tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.SECURITIES_GET_ISIN);
			tempSp.put("ISIN", isin);
			SP memberISIN = ServiceExecuter.execute(tempSp);
			if (memberISIN.isEmpty()) {
				throw new KSPException(ErrorConstants.H049_errorCode, "ISIN kodu tanımlı olmalıdır", new String[] { isin });
			}
			if (!memberISIN.getAsString("MBR_ID_OID").equals(senderIssuerMbrOid)) {
				throw new KSPException(ErrorConstants.H022_errorCode, "ISIN kodu ihraçcı üye koduna ait olmalıdır");
			}

			BigDecimal issuerMemberAccountBalance;
			String serbestSubAccOid = PonUtil.call_GET_SUBACCOUNT_SERVICE_BY_CODE(KSPConstants.SERBEST).getAsString("subAccOid");

			SP issuerMemberBalanceSP = new SP();
			issuerMemberBalanceSP.setServiceName(MksServiceEnum.INSTRUCTION_GET_BALANCE);
			issuerMemberBalanceSP.put("ACCOUNT_OID", senderIssuerAccOid);
			issuerMemberBalanceSP.put("SUBACCOUNT_OID", serbestSubAccOid);
			issuerMemberBalanceSP.put("ISIN_MIC_OID", isinMicOid);
			issuerMemberBalanceSP.put("ADD_DEF_CODE_OID", addDefCodeOid);

			SP issuerMemberBalanceSPOut = ServiceExecuter.execute(issuerMemberBalanceSP);
			if (issuerMemberBalanceSPOut.get("BALANCE_COUNT").toInteger() == 0)
				throw new KSPException(ErrorConstants.B017_errorCode, " İhraçcı üye havuz hesabından bakiye bilgisi bulunamadı.");

			if (!issuerMemberBalanceSPOut.existsKey("BALANCE"))
				throw new KSPException(ErrorConstants.B017_errorCode, " İhraçcı üye havuz hesabından bakiye bilgisi bulunamadı.");
			else
				issuerMemberAccountBalance = new BigDecimal(issuerMemberBalanceSPOut.getAsString("BALANCE"));

			BigDecimal transferAmount = new BigDecimal(amount);

			if (transferAmount.compareTo(issuerMemberAccountBalance) > 0)
				throw new KSPException(ErrorConstants.B017_errorCode,
						" Virmanlanacak adet, ihraçcı üyenin hesap sınıfı 17 İHRAÇCI HAVUZ HESABI bakiyesinden küçük olmalıdır.");

			PublicOfferTransfer ponOrder = new PublicOfferTransfer();
			ponOrder.setAddDefCodeOid(addDefCodeOid);
			ponOrder.setIsinMicOid(isinMicOid);
			ponOrder.setIssuerMbrCodeOid(senderIssuerMbrOid);
			ponOrder.setIssuerAccountOid(senderIssuerAccOid);
			ponOrder.setMsgIdOid(msgIdOid);
			ponOrder.setMsgSeqNo(new BigDecimal(orderIndex));
			ponOrder.setPublicOfferAmount(new BigDecimal(amount));
			ponOrder.setPublicOfferReferenceNumber(referenceNr);
			ponOrder.setStateCode(KSPConstants.ORDER_STATUE_ENTER);
			ponOrder.setInvestorAccountOid(receiverAccOid);

			if (!"".equals(receiverMbrId))
				ponOrder.setMemberCodeOid(receiverMbrOid);

			ponOrder.setProcessDate(new MKKDateTime(true).toDateString());

			ponOrder.setRecordStatus(KSPConstants.STATUS_ACTIVE);
			ponOrder.setTransferFlag(PonConstants.PON_TRANSFER_NEW);
			session = HibernateUtil.getSession();
			session.save(ponOrder);
			session.flush();

			PublicOfferTransferLog ponOrderLog = new PublicOfferTransferLog();
			ponOrderLog.setAddDefCodeOid(ponOrder.getAddDefCodeOid());
			ponOrderLog.setIsinMicOid(ponOrder.getIsinMicOid());
			ponOrderLog.setIssuerMbrCodeOid(ponOrder.getIssuerMbrCodeOid());
			ponOrderLog.setIssuerAccountOid(ponOrder.getIssuerAccountOid());
			ponOrderLog.setMsgIdOid(msgIdOid);
			ponOrderLog.setMsgSeqNo(new BigDecimal(orderIndex));
			ponOrderLog.setPublicOfferAmount(ponOrder.getPublicOfferAmount());
			ponOrderLog.setPublicOfferReferenceNumber(ponOrder.getPublicOfferReferenceNumber());
			ponOrderLog.setStateCode(KSPConstants.ORDER_STATUE_ENTER);
			ponOrderLog.setInvestorAccountOid(ponOrder.getInvestorAccountOid());
			ponOrderLog.setMemberCodeOid(ponOrder.getMemberCodeOid());
			ponOrderLog.setProcessDate(ponOrder.getProcessDate());
			ponOrderLog.setRecordStatus(KSPConstants.STATUS_ACTIVE);
			ponOrderLog.setTransferFlag(ponOrder.getTransferFlag());
			ponOrderLog.setPonTransferOid(ponOrder.getObjid());

			session.save(ponOrderLog);
			session.flush();

			PonUtil.call_NOTIFICATION(orderSP, orderIndex, ErrorConstants._0000_errorCode, "", false);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return new SP();
	}

	public static void validator_PON_NEW(SP spin) throws KSPException {

		if (spin.get(PonConstants.PON_ADDITIONAL_DEF_CODE) == null) {
			throw new KSPException(ErrorConstants.H074_errorCode, "Validation Error : Ek tanım kodu dolu olmalıdır.");
		}

		else if (spin.get(PonConstants.PON_ISIN) == null) {
			throw new KSPException(ErrorConstants.H073_errorCode, "Validation Error : ISIN kodu dolu olmalıdır.");
		}

		else if (spin.get(PonConstants.PON_MIC) == null) {
			throw new KSPException(ErrorConstants.H002_errorCode, "Validation Error : MIC kodu dolu olmalıdır.");
		}

		else if (spin.get(PonConstants.PON_ORDER_INDEX) == null) {
			throw new KSPException(ErrorConstants.M049_errorCode, "Validation Error : Emir nunarası tanımlı olmalıdır.");
		}

		else if (spin.get(PonConstants.PON_OFFER_AMOUNT) == null) {
			throw new KSPException(ErrorConstants.TM06_errorCode, "Validation Error : Miktar dolu olmalıdır.");
		}

		else if (spin.get(PonConstants.PON_OFFER_REFERENCE_NUMBER) == null) {
			throw new KSPException(ErrorConstants.TM191_errorCode, "Validation Error : Reference numarası dolu olmalıdır.");
		}

		else if (spin.get(PonConstants.PON_INVESTOR_ACCOUNT_NO) == null) {
			throw new KSPException(ErrorConstants.Y003_errorCode, "Validation Error : Yatırımcı hesap numarası dolu olmalıdır.");
		}

	}

	/**
	 * HA14_NEW_PUB_OFF_TRANS_REQUEST_CSV HA14 Aracı kurum kıymet dönüşüm talep
	 * giriş onay csv işlemlerinin yapıldığı metot.
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.HA14_NEW_PUB_OFF_TRANS_REQUEST_CSV)
	public SP newPubOffTransRequestCSV(SP spin) throws KSPException {
		SP outSP = new SP();
		CsvReader csv = null;
		try {
			String csvStr = spin.getAsString("CSV");
			csv = CsvReader.parse(csvStr);
			spin.remove("CSV");

			SP orderSP = new SP();
			while (csv.readRecord()) {

				String csvRow = csv.getRawRecord();

				String orderIdx = csv.get(0);
				String senderIssuerMbrId = csv.get(1); // Gönderen ihraççı kurum
														// kodu
				String senderIssuerMbrAccNo = csv.get(2); // Gönderen ihraççı
															// hesap no
				String mic = csv.get(3); // mic
				String isin = csv.get(4); // isin
				String addDefCode = csv.get(5); // ektanım
				String transAmount = csv.get(6); // adet
				String receiverMbrId = csv.get(7); // Alıcı üye kodu
				String receiverMbrAccNo = csv.get(8); // Alıcı hesap numarası

				orderSP.put("SENDER_ISSUER_MBR_ID", senderIssuerMbrId);
				orderSP.put("SENDER_ISSUER_MBR_ACC_NO", senderIssuerMbrAccNo);
				orderSP.put("MIC", mic);
				orderSP.put("ISIN", isin);
				orderSP.put("ADD_DEF_CODE", addDefCode);
				orderSP.put("AMOUNT", transAmount);
				orderSP.put("RECEIVER_MBR_ID", receiverMbrId);
				orderSP.put("RECEIVER_MBR_ACC_NO", receiverMbrAccNo);
				orderSP.put("CSV_ROW", csvRow);
				orderSP.put("ORDER_INDEX", orderIdx);
				orderSP.putAll(spin);

				orderSP.setServiceName(MksServiceEnum.HA14_NEW_PUB_OFF_TRANS_REQUEST_APPROVE);
				ServiceExecuter.executeInQueue(orderSP, JMSConstants.WEBLOGIC_JMS_PON_QUEUE);
				orderSP.clear();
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
		return outSP;
	}

	/**
	 * NEW_PUB_OFF_TRANS_REQUEST_APPROVE HA14 Aracı kurum kıymet dönüşüm talep
	 * giriş ve onay işlemlerinin çağrıldığı metot.
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.HA14_NEW_PUB_OFF_TRANS_REQUEST_APPROVE)
	public SP newPubOffTransRequestApprove(SP spin) throws KSPException {

		SP outSP = new SP();
		try {
			String msgIdOid = spin.getAsString("MESSAGE_OID");
			String orderIdx = spin.getAsString("ORDER_INDEX");
			String csvRow = spin.getAsString("CSV_ROW");

			try {

				String senderUserCode = spin.getAsString("SENDER");
				String senderMbr = spin.getAsString("SENDER_MEMBER");
				String messageType = spin.getAsString("TYPE");
				String senderType = spin.getAsString("SENDER_TYPE");

				String senderIssuerMbrId = spin.getAsString("SENDER_ISSUER_MBR_ID");
				String senderIssuerMbrAccNo = spin.getAsString("SENDER_ISSUER_MBR_ACC_NO");
				String mic = spin.getAsString("MIC");
				String isin = spin.getAsString("ISIN");
				String addDefCode = spin.getAsString("ADD_DEF_CODE");
				String transAmount = spin.getAsString("AMOUNT");
				String receiverMbrId = spin.getAsString("RECEIVER_MBR_ID");
				String receiverMbrAccNo = spin.getAsString("RECEIVER_MBR_ACC_NO");

				if (!senderMbr.equals(senderIssuerMbrId))
					throw new KSPException(ErrorConstants.U018_errorCode, "Üye  kodu,mesajı gönderen üye kodu ile aynı olmalıdır.");

				SP orderNewReqSP = new SP();
				orderNewReqSP.setServiceName(MksServiceEnum.PON_NEW_TRANSFER_ENTRY);
				orderNewReqSP.put(PonConstants.PON_ISSUER_MEMBER_CODE, senderIssuerMbrId);
				orderNewReqSP.put(PonConstants.PON_ISSUER_ACCOUNT_NO, senderIssuerMbrAccNo);
				orderNewReqSP.put(PonConstants.PON_MIC, mic);
				orderNewReqSP.put(PonConstants.PON_ISIN, isin);
				orderNewReqSP.put(PonConstants.PON_ADDITIONAL_DEF_CODE, addDefCode);
				orderNewReqSP.put(PonConstants.PON_OFFER_AMOUNT, transAmount);
				orderNewReqSP.put(PonConstants.PON_ARACI_KURUM_KODU, receiverMbrId);
				orderNewReqSP.put(PonConstants.PON_INVESTOR_ACCOUNT_NO, receiverMbrAccNo);

				String refNo = PonUtil.createNewReferenceNumber();
				orderNewReqSP.put(PonConstants.PON_OFFER_REFERENCE_NUMBER, refNo);

				orderNewReqSP.put("MESSAGE_OID", msgIdOid);
				orderNewReqSP.put("PON_ORDER_INDEX", orderIdx);
				orderNewReqSP.put("SENDER", senderUserCode);
				orderNewReqSP.put("SENDER_MEMBER", senderMbr);
				orderNewReqSP.put("TYPE", messageType);
				orderNewReqSP.put("SENDER_TYPE", senderType);
				orderNewReqSP.put("PURPOSE", PonConstants.PURPOSE_NEW_PON_TRANSFER);

				validator_PON_NEW(orderNewReqSP);
				ServiceExecuter.execute(orderNewReqSP);
				MessageDetailUtil.createMessageDetailWithNewTrx(msgIdOid, orderIdx, csvRow, null);

			}
			catch (Exception ex) {
				MkkLogger.log(MkkLevel.WARN, new KSPException(ex));
				MessageDetailUtil.createMessageDetailWithNewTrx(msgIdOid, orderIdx, csvRow, new KSPException(ex));
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return outSP;
	}
}