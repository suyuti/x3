package tr.com.mkk.ksp.pon;

import java.math.BigDecimal;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.HibernateException;
import org.hibernate.LockMode;
import org.hibernate.LockOptions;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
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
 * Halka Arz Virmanının kabul-red işlemlerinin gerçekleştirildiği sınıftır.
 * 
 * @author vdogan
 * @author aaytar
 */
@Component(name = MksComponent.Pon)
public class HA15 {
	public static void validator_PON(SP spin) throws KSPException {
		if (spin.get(PonConstants.PON_OFFER_REFERENCE_NUMBER) == null) {
			throw new KSPException(ErrorConstants.TM191_errorCode, "Validation Error : Reference numarası dolu olmalıdır.");
		}
	}

	/**
	 * Halka Arz Virman Kabul işlemini gerçekleştiren servis.
	 * 
	 * @param orderSP
	 * @return SP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SERVICE_HA15_NEW_PON_DIST_ENTRY)
	public SP processOrder_ACCEPT_PON_TRANSFER(SP orderSP) throws KSPException {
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
			if (!relatedPon.getStateCode().equals(KSPConstants.ORDER_STATUE_CONFIRM))
				throw new KSPException(ErrorConstants.TM149_errorCode,
						"Onaylanmak istenen halka arz virmanının durum kodu Onay olarak sistemde kayıtlı değil.");

			SP issuerMemberSP = new SP();
			issuerMemberSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);
			issuerMemberSP.put("MBR_OID", relatedPon.getIssuerMbrCodeOid());
			issuerMemberSP.put("USER_TYPE", orderSP.getAsString(PonConstants.MESSAGE_SENDER_USER_TYPE));
			issuerMemberSP.put("MSG_TYPE", orderSP.getAsString(PonConstants.MESSAGE_TYPE_CODE));
			issuerMemberSP.put("MSG_FUNCTION", orderSP.getAsString(PonConstants.MESSAGE_PURPOSE));
			issuerMemberSP.put("SEND_OR_RECEIVE", KSPConstants.SENDER);
			issuerMemberSP = ServiceExecuter.execute(issuerMemberSP);

			String senderIssuerMbr = "";
			String senderIssuerMbrOid = "";
			if (!(null == issuerMemberSP || issuerMemberSP.isEmpty())) {
				senderIssuerMbr = issuerMemberSP.existsKey("MBR_ID") ? issuerMemberSP.getAsString("MBR_ID") : "";
				senderIssuerMbrOid = issuerMemberSP.existsKey("MBR_OID") ? issuerMemberSP.getAsString("MBR_OID") : "";
			}

			if ("".equals(senderIssuerMbr) || "".equals(senderIssuerMbrOid))
				MkkLogger.log(MkkLevel.INFO, "Gonderen ihracci kurum tanimli degil.");

			SP interMemberSP = new SP();
			interMemberSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);
			interMemberSP.put("MBR_OID", relatedPon.getMemberCodeOid());
			interMemberSP.put("USER_TYPE", orderSP.getAsString(PonConstants.MESSAGE_SENDER_USER_TYPE));
			interMemberSP.put("MSG_TYPE", orderSP.getAsString(PonConstants.MESSAGE_TYPE_CODE));
			interMemberSP.put("MSG_FUNCTION", orderSP.getAsString(PonConstants.MESSAGE_PURPOSE));
			interMemberSP.put("SEND_OR_RECEIVE", KSPConstants.RECEIVER);
			interMemberSP = ServiceExecuter.execute(interMemberSP);

			String receiverMbr = "";
			String receiverMbrClassCode = "";
			if (!(null == interMemberSP || interMemberSP.isEmpty())) {
				receiverMbr = interMemberSP.existsKey("MBR_ID") ? interMemberSP.getAsString("MBR_ID") : "";
				receiverMbrClassCode = interMemberSP.existsKey("MBR_CLASS_CODE") ? interMemberSP.getAsString("MBR_CLASS_CODE") : "";
			}

			if ("".equals(receiverMbr) || "".equals(receiverMbrClassCode))
				MkkLogger.log(MkkLevel.INFO, "Alici kurum tanimli degil.");

			if (KSPConstants.IHRACCI.equals(receiverMbrClassCode)) {
				if (!receiverMbr.equals(senderIssuerMbr))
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
				accountSP.put("USER_TYPE", orderSP.getAsString(PonConstants.MESSAGE_SENDER_USER_TYPE));
				accountSP.put("MSG_TYPE", orderSP.getAsString(PonConstants.MESSAGE_TYPE_CODE));
				accountSP.put("MSG_FUNCTION", orderSP.getAsString(PonConstants.MESSAGE_PURPOSE));
				accountSP.put("SEND_OR_RECEIVE", KSPConstants.SENDER);
				ServiceExecuter.execute(accountSP);
			}

			if (!accClassCodeReceiver.equals(KSPConstants.YURTDISI_IHRAC_HESABI)) {

				SP accountSP = new SP();
				accountSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_ACCOUNT);
				accountSP.put("ACC_OID", relatedPon.getInvestorAccountOid());
				accountSP.put("USER_TYPE", orderSP.getAsString(PonConstants.MESSAGE_SENDER_USER_TYPE));
				accountSP.put("MSG_TYPE", orderSP.getAsString(PonConstants.MESSAGE_TYPE_CODE));
				accountSP.put("MSG_FUNCTION", orderSP.getAsString(PonConstants.MESSAGE_PURPOSE));
				accountSP.put("SEND_OR_RECEIVE", KSPConstants.RECEIVER);
				ServiceExecuter.execute(accountSP);

			}

			SP securitySP = new SP();
			securitySP.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_ISIN_MIC);
			securitySP.put("ISIN_MIC_OID", relatedPon.getIsinMicOid());
			securitySP.put("USER_TYPE", orderSP.getAsString(PonConstants.MESSAGE_SENDER_USER_TYPE));
			securitySP.put("MSG_TYPE", orderSP.getAsString(PonConstants.MESSAGE_TYPE_CODE));
			securitySP.put("MSG_FUNCTION", orderSP.getAsString(PonConstants.MESSAGE_PURPOSE));
			ServiceExecuter.execute(securitySP);

			PonUtil.controlHATransference(relatedPon.getIsinMicOid(), accClassCodeReceiver);
			if (KSPConstants.ISLEM_YAPAMAZ.equals(relatedPon.getAddDefCodeOid())) {
				throw new KSPException(ErrorConstants.TM707_errorCode, "X ektanımlı bakiye aktarılamaz.");
			}

			SP addDefCodeValidSP = new SP();
			addDefCodeValidSP.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_SEC_ADDEF);
			addDefCodeValidSP.put("ADD_DEF_OID", relatedPon.getAddDefCodeOid());
			addDefCodeValidSP.put("USER_TYPE", orderSP.getAsString(PonConstants.MESSAGE_SENDER_USER_TYPE));
			addDefCodeValidSP.put("MSG_TYPE", orderSP.getAsString(PonConstants.MESSAGE_TYPE_CODE));
			addDefCodeValidSP.put("MSG_FUNCTION", orderSP.getAsString(PonConstants.MESSAGE_PURPOSE));
			addDefCodeValidSP.put("SENDER_RECEIVER", KSPConstants.SENDER);
			addDefCodeValidSP.put("MBR_ID", orderSP.getAsString(PonConstants.MESSAGE_SENDER_MEMBER_CODE));
			ServiceExecuter.execute(addDefCodeValidSP);

			SP addDefCodeValidSP2 = new SP();
			addDefCodeValidSP2.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_SEC_ADDEF);
			addDefCodeValidSP2.put("ADD_DEF_OID", relatedPon.getAddDefCodeOid());
			addDefCodeValidSP2.put("USER_TYPE", orderSP.getAsString(PonConstants.MESSAGE_SENDER_USER_TYPE));
			addDefCodeValidSP2.put("MSG_TYPE", orderSP.getAsString(PonConstants.MESSAGE_TYPE_CODE));
			addDefCodeValidSP2.put("MSG_FUNCTION", orderSP.getAsString(PonConstants.MESSAGE_PURPOSE));
			addDefCodeValidSP2.put("SENDER_RECEIVER", KSPConstants.RECEIVER);
			addDefCodeValidSP2.put("MBR_OID", relatedPon.getMemberCodeOid());
			ServiceExecuter.execute(addDefCodeValidSP2);

			SP isinMicSP = new SP();
			isinMicSP.setServiceName(MksServiceEnum.SECURITIES_GET_ISIN);
			isinMicSP.put("ISIN_MIC_OID", relatedPon.getIsinMicOid());

			isinMicSP = ServiceExecuter.execute(isinMicSP);
			if (isinMicSP.isEmpty()) {
				throw new KSPException(ErrorConstants.H022_errorCode, "Tanımsız ISIN");
			}

			if (!isinMicSP.getAsString("MBR_ID_OID").equals(senderIssuerMbrOid)) {
				throw new KSPException(ErrorConstants.H022_errorCode, "ISIN kodu ihraçcı üye koduna ait olmalıdır");
			}

			BigDecimal issuerMemberAccountBalance;
			String serbestSubAccOid = PonUtil.call_GET_SUBACCOUNT_SERVICE_BY_CODE(KSPConstants.SERBEST).getAsString("subAccOid");

			SP issuerMemberBalanceSP = new SP();
			SP issuerMemberBalanceSPOut;
			issuerMemberBalanceSP.setServiceName(MksServiceEnum.INSTRUCTION_GET_BALANCE);
			issuerMemberBalanceSP.put("ACCOUNT_OID", relatedPon.getIssuerAccountOid());
			issuerMemberBalanceSP.put("SUBACCOUNT_OID", serbestSubAccOid);
			issuerMemberBalanceSP.put("ISIN_MIC_OID", relatedPon.getIsinMicOid());
			issuerMemberBalanceSP.put("ADD_DEF_CODE_OID", relatedPon.getAddDefCodeOid());

			issuerMemberBalanceSPOut = ServiceExecuter.execute(issuerMemberBalanceSP);
			if (issuerMemberBalanceSPOut.get("BALANCE_COUNT").toInteger() == 0) {
				throw new KSPException(ErrorConstants.B017_errorCode, " İhraçcı üye havuz hesabından bakiye bilgisi bulunamadı.");
			}
			issuerMemberBalanceSP.putAll(issuerMemberBalanceSPOut);

			if (!issuerMemberBalanceSP.existsKey("BALANCE")) {
				throw new KSPException(ErrorConstants.B017_errorCode, " İhraçcı üye havuz hesabından bakiye bilgisi bulunamadı.");
			}
			else {
				issuerMemberAccountBalance = new BigDecimal(issuerMemberBalanceSP.getAsString("BALANCE"));
			}

			if (relatedPon.getPublicOfferAmount().compareTo(issuerMemberAccountBalance) > 0) {
				throw new KSPException(ErrorConstants.B017_errorCode,
						" Virmanlanacak adet, ihraçcı üyenin hesap sınıfı 17 İHRAÇCI HAVUZ HESABI bakiyesinden küçük olmalıdır.");
			}
			session = HibernateUtil.getSession();
			try {
				session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(relatedPon);
				session.refresh(relatedPon);
			}
			catch (HibernateException e) {
				throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu baska bir kullanici tarafindan degistirildi.");
			}
			relatedPon.setStateCode(KSPConstants.ORDER_STATUE_FIRST_ENTER);

			PublicOfferTransferLog ponOrderLog = new PublicOfferTransferLog();
			ponOrderLog.setAddDefCodeOid(relatedPon.getAddDefCodeOid());
			ponOrderLog.setIsinMicOid(relatedPon.getIsinMicOid());
			ponOrderLog.setIssuerMbrCodeOid(relatedPon.getIssuerMbrCodeOid());
			ponOrderLog.setIssuerAccountOid(relatedPon.getIssuerAccountOid());
			ponOrderLog.setMsgIdOid(orderSP.getAsString("MESSAGE_OID"));
			ponOrderLog.setMsgSeqNo(new BigDecimal(orderSP.getAsString(PonConstants.PON_ORDER_INDEX)));
			ponOrderLog.setPublicOfferAmount(relatedPon.getPublicOfferAmount());
			ponOrderLog.setPublicOfferReferenceNumber(relatedPon.getPublicOfferReferenceNumber());
			ponOrderLog.setStateCode(KSPConstants.ORDER_STATUE_FIRST_ENTER);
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
	 * Halka Arz Virman IADE işlemini gerçekleştiren servis.
	 * 
	 * @param orderSP
	 * @return SP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SERVICE_HA15_CANCEL_PON_DIST_ENTRY)
	public SP processOrder_REFUSE_PON_TRANSFER(SP orderSP) throws KSPException {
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
			if (!relatedPon.getStateCode().equals(KSPConstants.ORDER_STATUE_CONFIRM)) {
				throw new KSPException(ErrorConstants.TM149_errorCode,
						"Onaylanmak istenen halka arz virmanının durum kodu Onay olarak sistemde kayıtlı değil.");
			}

			session = HibernateUtil.getSession();

			try {
				session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(relatedPon);
				session.refresh(relatedPon);
			}
			catch (HibernateException e) {
				throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu baska bir kullanici tarafindan degistirildi.");
			}

			relatedPon.setStateCode(KSPConstants.ORDER_STATUE_FIRST_REFUSE);
			relatedPon.setRefuseReason(orderSP.getAsString("REFUSE_REASON"));
			PublicOfferTransferLog ponOrderLog = new PublicOfferTransferLog();
			ponOrderLog.setAddDefCodeOid(relatedPon.getAddDefCodeOid());
			ponOrderLog.setIsinMicOid(relatedPon.getIsinMicOid());
			ponOrderLog.setIssuerMbrCodeOid(relatedPon.getIssuerMbrCodeOid());
			ponOrderLog.setIssuerAccountOid(relatedPon.getIssuerAccountOid());
			ponOrderLog.setMsgIdOid(orderSP.getAsString("MESSAGE_OID"));
			ponOrderLog.setMsgSeqNo(new BigDecimal(orderSP.getAsString(PonConstants.PON_ORDER_INDEX)));
			ponOrderLog.setPublicOfferAmount(relatedPon.getPublicOfferAmount());
			ponOrderLog.setPublicOfferReferenceNumber(relatedPon.getPublicOfferReferenceNumber());
			ponOrderLog.setStateCode(KSPConstants.ORDER_STATUE_FIRST_REFUSE);
			ponOrderLog.setInvestorAccountOid(relatedPon.getInvestorAccountOid());
			ponOrderLog.setMemberCodeOid(relatedPon.getMemberCodeOid());
			ponOrderLog.setProcessDate(relatedPon.getProcessDate());
			ponOrderLog.setRecordStatus(KSPConstants.STATUS_ACTIVE);
			ponOrderLog.setTransferFlag(relatedPon.getTransferFlag());
			ponOrderLog.setPonTransferOid(relatedPon.getObjid());
			ponOrderLog.setRefuseReason(orderSP.getAsString("REFUSE_REASON"));

			session.save(ponOrderLog);
			session.update(relatedPon);
			session.flush();

			PonUtil.call_NOTIFICATION(orderSP, orderSP.getAsString(PonConstants.PON_ORDER_INDEX), ErrorConstants._0000_errorCode, "", false);
		}
		catch (KSPException e) {
			ExceptionHandler.throwException(e);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return new SP();
	}

	/**
	 * Halka Arz Virman ONAY işlemini gerçekleştiren servis.
	 * 
	 * @param orderSP
	 * @return SP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SERVICE_HA15_CONFIRM_PON_DIST_ENTRY)
	public SP processOrder_CONFIRM_PON_TRANSFER(SP orderSP) throws KSPException {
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

			SP issuerMemberSP = new SP();
			issuerMemberSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);
			issuerMemberSP.put("MBR_OID", relatedPon.getIssuerMbrCodeOid());
			issuerMemberSP.put("USER_TYPE", orderSP.getAsString(PonConstants.MESSAGE_SENDER_USER_TYPE));
			issuerMemberSP.put("MSG_TYPE", orderSP.getAsString(PonConstants.MESSAGE_TYPE_CODE));
			issuerMemberSP.put("MSG_FUNCTION", orderSP.getAsString(PonConstants.MESSAGE_PURPOSE));
			issuerMemberSP.put("SEND_OR_RECEIVE", KSPConstants.SENDER);
			issuerMemberSP = ServiceExecuter.execute(issuerMemberSP);

			String senderIssuerMbr = "";
			String senderIssuerMbrOid = "";
			if (!(null == issuerMemberSP || issuerMemberSP.isEmpty())) {
				senderIssuerMbr = issuerMemberSP.existsKey("MBR_ID") ? issuerMemberSP.getAsString("MBR_ID") : "";
				senderIssuerMbrOid = issuerMemberSP.existsKey("MBR_OID") ? issuerMemberSP.getAsString("MBR_OID") : "";
			}

			if ("".equals(senderIssuerMbr) || "".equals(senderIssuerMbrOid))
				MkkLogger.log(MkkLevel.INFO, "Gonderen ihracci kurum tanimli degil.");

			SP interMemberSP = new SP();
			interMemberSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);
			interMemberSP.put("MBR_OID", relatedPon.getMemberCodeOid());
			interMemberSP.put("USER_TYPE", orderSP.getAsString(PonConstants.MESSAGE_SENDER_USER_TYPE));
			interMemberSP.put("MSG_TYPE", orderSP.getAsString(PonConstants.MESSAGE_TYPE_CODE));
			interMemberSP.put("MSG_FUNCTION", orderSP.getAsString(PonConstants.MESSAGE_PURPOSE));
			interMemberSP.put("SEND_OR_RECEIVE", KSPConstants.RECEIVER);
			interMemberSP = ServiceExecuter.execute(interMemberSP);

			String receiverMbr = "";
			String receiverMbrClassCode = "";
			if (!(null == interMemberSP || interMemberSP.isEmpty())) {
				receiverMbr = interMemberSP.existsKey("MBR_ID") ? interMemberSP.getAsString("MBR_ID") : "";
				receiverMbrClassCode = interMemberSP.existsKey("MBR_CLASS_CODE") ? interMemberSP.getAsString("MBR_CLASS_CODE") : "";
			}

			if ("".equals(receiverMbr) || "".equals(receiverMbrClassCode))
				MkkLogger.log(MkkLevel.INFO, "Alici kurum tanimli degil.");

			if (KSPConstants.IHRACCI.equals(receiverMbrClassCode)) {
				if (!receiverMbr.equals(senderIssuerMbr))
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
				accountSP.put("USER_TYPE", orderSP.getAsString(PonConstants.MESSAGE_SENDER_USER_TYPE));
				accountSP.put("MSG_TYPE", orderSP.getAsString(PonConstants.MESSAGE_TYPE_CODE));
				accountSP.put("MSG_FUNCTION", orderSP.getAsString(PonConstants.MESSAGE_PURPOSE));
				accountSP.put("SEND_OR_RECEIVE", KSPConstants.SENDER);
				ServiceExecuter.execute(accountSP);
			}

			if (!accClassCodeReceiver.equals(KSPConstants.YURTDISI_IHRAC_HESABI)) {

				SP accountSP = new SP();
				accountSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_ACCOUNT);
				accountSP.put("ACC_OID", relatedPon.getInvestorAccountOid());
				accountSP.put("USER_TYPE", orderSP.getAsString(PonConstants.MESSAGE_SENDER_USER_TYPE));
				accountSP.put("MSG_TYPE", orderSP.getAsString(PonConstants.MESSAGE_TYPE_CODE));
				accountSP.put("MSG_FUNCTION", orderSP.getAsString(PonConstants.MESSAGE_PURPOSE));
				accountSP.put("SEND_OR_RECEIVE", KSPConstants.RECEIVER);
				ServiceExecuter.execute(accountSP);

			}

			SP securitySP = new SP();
			securitySP.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_ISIN_MIC);
			securitySP.put("ISIN_MIC_OID", relatedPon.getIsinMicOid());
			securitySP.put("USER_TYPE", orderSP.getAsString(PonConstants.MESSAGE_SENDER_USER_TYPE));
			securitySP.put("MSG_TYPE", orderSP.getAsString(PonConstants.MESSAGE_TYPE_CODE));
			securitySP.put("MSG_FUNCTION", orderSP.getAsString(PonConstants.MESSAGE_PURPOSE));
			ServiceExecuter.execute(securitySP);

			PonUtil.controlHATransference(relatedPon.getIsinMicOid(), accClassCodeReceiver);

			if (KSPConstants.ISLEM_YAPAMAZ.equals(relatedPon.getAddDefCodeOid())) {
				throw new KSPException(ErrorConstants.TM707_errorCode, "X ektanımlı bakiye aktarılamaz.");
			}

			SP addDefCodeValidSP = new SP();
			addDefCodeValidSP.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_SEC_ADDEF);
			addDefCodeValidSP.put("ADD_DEF_OID", relatedPon.getAddDefCodeOid());
			addDefCodeValidSP.put("USER_TYPE", orderSP.getAsString(PonConstants.MESSAGE_SENDER_USER_TYPE));
			addDefCodeValidSP.put("MSG_TYPE", orderSP.getAsString(PonConstants.MESSAGE_TYPE_CODE));
			addDefCodeValidSP.put("MSG_FUNCTION", orderSP.getAsString(PonConstants.MESSAGE_PURPOSE));
			addDefCodeValidSP.put("SENDER_RECEIVER", KSPConstants.SENDER);
			addDefCodeValidSP.put("MBR_ID", orderSP.getAsString(PonConstants.MESSAGE_SENDER_MEMBER_CODE));
			ServiceExecuter.execute(addDefCodeValidSP);

			SP addDefCodeValidSP2 = new SP();
			addDefCodeValidSP2.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_SEC_ADDEF);
			addDefCodeValidSP2.put("ADD_DEF_OID", relatedPon.getAddDefCodeOid());
			addDefCodeValidSP2.put("USER_TYPE", orderSP.getAsString(PonConstants.MESSAGE_SENDER_USER_TYPE));
			addDefCodeValidSP2.put("MSG_TYPE", orderSP.getAsString(PonConstants.MESSAGE_TYPE_CODE));
			addDefCodeValidSP2.put("MSG_FUNCTION", orderSP.getAsString(PonConstants.MESSAGE_PURPOSE));
			addDefCodeValidSP2.put("SENDER_RECEIVER", KSPConstants.RECEIVER);
			addDefCodeValidSP2.put("MBR_OID", relatedPon.getMemberCodeOid());
			ServiceExecuter.execute(addDefCodeValidSP2);

			SP isinMicSP = new SP();
			isinMicSP.setServiceName(MksServiceEnum.SECURITIES_GET_ISIN);
			isinMicSP.put("ISIN_MIC_OID", relatedPon.getIsinMicOid());

			isinMicSP = ServiceExecuter.execute(isinMicSP);
			if (isinMicSP.isEmpty()) {
				throw new KSPException(ErrorConstants.H022_errorCode, "Tanımsız ISIN");
			}

			if (!isinMicSP.getAsString("MBR_ID_OID").equals(senderIssuerMbrOid)) {
				throw new KSPException(ErrorConstants.H022_errorCode, "ISIN kodu ihraçcı üye koduna ait olmalıdır");
			}

			BigDecimal issuerMemberAccountBalance;
			String serbestSubAccOid = PonUtil.call_GET_SUBACCOUNT_SERVICE_BY_CODE(KSPConstants.SERBEST).getAsString("subAccOid");

			SP issuerMemberBalanceSP = new SP();
			SP issuerMemberBalanceSPOut;
			issuerMemberBalanceSP.setServiceName(MksServiceEnum.INSTRUCTION_GET_BALANCE);
			issuerMemberBalanceSP.put("ACCOUNT_OID", relatedPon.getIssuerAccountOid());
			issuerMemberBalanceSP.put("SUBACCOUNT_OID", serbestSubAccOid);
			issuerMemberBalanceSP.put("ISIN_MIC_OID", relatedPon.getIsinMicOid());
			issuerMemberBalanceSP.put("ADD_DEF_CODE_OID", relatedPon.getAddDefCodeOid());

			issuerMemberBalanceSPOut = ServiceExecuter.execute(issuerMemberBalanceSP);
			if (issuerMemberBalanceSPOut.get("BALANCE_COUNT").toInteger() == 0) {
				throw new KSPException(ErrorConstants.B017_errorCode, " İhraçcı üye havuz hesabından bakiye bilgisi bulunamadı.");
			}
			issuerMemberBalanceSP.putAll(issuerMemberBalanceSPOut);

			if (!issuerMemberBalanceSP.existsKey("BALANCE")) {
				throw new KSPException(ErrorConstants.B017_errorCode, " İhraçcı üye havuz hesabından bakiye bilgisi bulunamadı.");
			}
			else {
				issuerMemberAccountBalance = new BigDecimal(issuerMemberBalanceSP.getAsString("BALANCE"));
			}

			if (relatedPon.getPublicOfferAmount().compareTo(issuerMemberAccountBalance) > 0) {
				throw new KSPException(ErrorConstants.B017_errorCode,
						" Virmanlanacak adet, ihraçcı üyenin hesap sınıfı 17 İHRAÇCI HAVUZ HESABI bakiyesinden küçük olmalıdır.");
			}

			String serbestAltHesapOid = PonUtil.call_GET_SUBACCOUNT_SERVICE_BY_CODE(KSPConstants.SERBEST).getAsString("subAccOid");

			session = HibernateUtil.getSession();

			try {
				session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(relatedPon);
				session.refresh(relatedPon);
			}
			catch (HibernateException e) {
				throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu baska bir kullanici tarafindan degistirildi.");
			}

			if (StringUtils.equals(relatedPon.getStateCode(), KSPConstants.ORDER_STATUE_FIRST_ENTER)) {
				String instId = HibernateUtil.sequenceGenerator("SEQ_INSTRUCTION_ID");

				SP instruction = new SP();

				instruction.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);
				instruction.put("MKK_INST_ID", instId);
				instruction.put("MKK_INST_SEQ_NO", "1");
				instruction.put("MKK_INST_CODE_OID",
						(PonUtil.call_FIND_INSTRUCTION_CODE_OID_FROM_CODE(KSPConstants.ILK_HALKA_ARZ_YATIRIMCI_HESABINA_AKTARIM_TALIMATI))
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

				if (relatedPon.getMemberCodeOid() == null) {
					instruction.put("MKK_INST_TO_MEMBER_OID", relatedPon.getIssuerMbrCodeOid());
				}
				else {
					instruction.put("MKK_INST_TO_MEMBER_OID", relatedPon.getMemberCodeOid());
				}
				instruction.put("MKK_INST_FROM_ACC_OID", relatedPon.getIssuerAccountOid());
				instruction.put("MKK_INST_TO_ACC_OID", relatedPon.getInvestorAccountOid());
				instruction.put("MKK_INST_ISINMIC_OID", relatedPon.getIsinMicOid());
				instruction.put("MKK_INST_FROM_SUB_OID", serbestAltHesapOid);
				instruction.put("MKK_INST_TO_SUB_OID", serbestAltHesapOid);
				instruction.put("MKK_INST_CSD_PRIORITY", "1");
				instruction.put("MKK_INST_MSG_SEQ_NO", relatedPon.getMsgSeqNo().toString());
				instruction.put("MKK_INST_MSG_ID_OID", relatedPon.getMsgIdOid().toString());

				ServiceExecuter.execute(instruction);
				if (!StringUtils.equals(relatedPon.getStateCode(), KSPConstants.ORDER_STATUE_FIRST_REFUSE)
						&& !StringUtils.equals(relatedPon.getStateCode(), KSPConstants.ORDER_STATUE_FIRST_ENTER))
					throw new KSPException(ErrorConstants.TM843_errorCode, "İşlem yapılacak kaydın durum kodu Red Giriş veya İlk Giriş olmalıdır.");
				relatedPon.setStateCode(KSPConstants.ORDER_STATUE_ACCEPT_COMPLETED);
				orderSP.put("STATE", KSPConstants.ORDER_STATUE_ACCEPT_COMPLETED);
				orderSP.remove("REFUSE_REASON");
			}
			else if (StringUtils.equals(relatedPon.getStateCode(), KSPConstants.ORDER_STATUE_FIRST_REFUSE)) {
				relatedPon.setStateCode(KSPConstants.ORDER_STATUE_REFUSE_CONFIRM);
				orderSP.put("STATE", KSPConstants.ORDER_STATUE_REFUSE_CONFIRM);
				orderSP.put("REFUSE_REASON", relatedPon.getRefuseReason());
			}

			session.update(relatedPon);
			session.flush();

			PublicOfferTransferLog ponOrderLog = new PublicOfferTransferLog();
			ponOrderLog.setAddDefCodeOid(relatedPon.getAddDefCodeOid());
			ponOrderLog.setIsinMicOid(relatedPon.getIsinMicOid());
			ponOrderLog.setIssuerMbrCodeOid(relatedPon.getIssuerMbrCodeOid());
			ponOrderLog.setIssuerAccountOid(relatedPon.getIssuerAccountOid());
			ponOrderLog.setMsgIdOid(orderSP.getAsString("MESSAGE_OID"));
			ponOrderLog.setMsgSeqNo(new BigDecimal(orderSP.getAsString(PonConstants.PON_ORDER_INDEX)));
			ponOrderLog.setPublicOfferAmount(relatedPon.getPublicOfferAmount());
			ponOrderLog.setPublicOfferReferenceNumber(relatedPon.getPublicOfferReferenceNumber());
			ponOrderLog.setStateCode(relatedPon.getStateCode());
			ponOrderLog.setInvestorAccountOid(relatedPon.getInvestorAccountOid());
			ponOrderLog.setMemberCodeOid(relatedPon.getMemberCodeOid());
			ponOrderLog.setProcessDate(relatedPon.getProcessDate());
			ponOrderLog.setRecordStatus(KSPConstants.STATUS_ACTIVE);
			ponOrderLog.setTransferFlag(relatedPon.getTransferFlag());
			ponOrderLog.setPonTransferOid(relatedPon.getObjid());

			session.save(ponOrderLog);
			session.flush();

			PonUtil.call_NOTIFICATION(orderSP, orderSP.getAsString(PonConstants.PON_ORDER_INDEX), ErrorConstants._0000_errorCode, "", false);
		}
		catch (KSPException e) {
			ExceptionHandler.throwException(e);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return new SP();
	}

	/**
	 * Halka Arz Virman RED işlemini gerçekleştiren servis.
	 * 
	 * @param orderSP
	 * @return SP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SERVICE_HA15_CANCEL_PON_DIST_ENTRY_CONFIRM)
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

			session = HibernateUtil.getSession();
			if ((!StringUtils.equals(relatedPon.getStateCode(), KSPConstants.ORDER_STATUE_FIRST_REFUSE))
					&& (!StringUtils.equals(relatedPon.getStateCode(), KSPConstants.ORDER_STATUE_FIRST_ENTER)))
				throw new KSPException(ErrorConstants.TM843_errorCode, "İşlem yapılacak kaydın durum kodu Red Giriş veya İlk Giriş olmalıdır.");

			try {
				session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(relatedPon);
				session.refresh(relatedPon);
			}
			catch (HibernateException e) {
				throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu baska bir kullanici tarafindan degistirildi.");
			}

			relatedPon.setRefuseReason("");
			relatedPon.setStateCode(KSPConstants.ORDER_STATUE_CONFIRM);

			PublicOfferTransferLog ponOrderLog = new PublicOfferTransferLog();
			ponOrderLog.setAddDefCodeOid(relatedPon.getAddDefCodeOid());
			ponOrderLog.setIsinMicOid(relatedPon.getIsinMicOid());
			ponOrderLog.setIssuerMbrCodeOid(relatedPon.getIssuerMbrCodeOid());
			ponOrderLog.setIssuerAccountOid(relatedPon.getIssuerAccountOid());
			ponOrderLog.setMsgIdOid(orderSP.getAsString("MESSAGE_OID"));
			ponOrderLog.setMsgSeqNo(new BigDecimal(orderSP.getAsString(PonConstants.PON_ORDER_INDEX)));
			ponOrderLog.setPublicOfferAmount(relatedPon.getPublicOfferAmount());
			ponOrderLog.setPublicOfferReferenceNumber(relatedPon.getPublicOfferReferenceNumber());
			ponOrderLog.setStateCode(KSPConstants.ORDER_STATUE_CONFIRM);
			ponOrderLog.setInvestorAccountOid(relatedPon.getInvestorAccountOid());
			ponOrderLog.setMemberCodeOid(relatedPon.getMemberCodeOid());
			ponOrderLog.setProcessDate(relatedPon.getProcessDate());
			ponOrderLog.setRecordStatus(KSPConstants.STATUS_ACTIVE);
			ponOrderLog.setTransferFlag(relatedPon.getTransferFlag());
			ponOrderLog.setPonTransferOid(relatedPon.getObjid());
			ponOrderLog.setRefuseReason("");

			session.save(ponOrderLog);
			session.update(relatedPon);
			session.flush();

			PonUtil.call_NOTIFICATION(orderSP, orderSP.getAsString(PonConstants.PON_ORDER_INDEX), ErrorConstants._0000_errorCode, "", false);
		}
		catch (KSPException e) {
			ExceptionHandler.throwException(e);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return new SP();
	}
}