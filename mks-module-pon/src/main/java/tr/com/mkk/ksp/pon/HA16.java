package tr.com.mkk.ksp.pon;

import java.math.BigDecimal;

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
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * İhraç Dağıtım İade İşlemlerinin gerçekleştirildiği sınıf.
 * 
 * @author cparlak
 * @author toner
 * @author merden
 * 
 */

@Component(name = MksComponent.Pon)
public class HA16 {
	public static void validator_PON(SP spin) throws KSPException {
		if (spin.get(PonConstants.PON_OFFER_REFERENCE_NUMBER) == null) {
			throw new KSPException(ErrorConstants.TM191_errorCode, "Validation Error : Reference numarası dolu olmalıdır.");
		}
	}

	/**
	 * Halka Arz İptal Virmanı ONAY işlemini gerçekleştiren servis.
	 * 
	 * @param orderSP
	 * @return SP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.CANCEL_TRANSFER_CONFIRMATION, validatorMethod = "validator_PON")
	public SP processOrder_CONFIRM_CANCEL_PON_TRANSFER(SP orderSP) throws KSPException {
		Session session = null;

		try {

			PublicOfferTransfer relatedPon = PonUtil.getPonTransferInfoFromRerenceNumber(orderSP.getAsString(PonConstants.PON_OFFER_REFERENCE_NUMBER),
					PonConstants.PON_TRANSFER_CANCEL);

			if (!relatedPon.getStateCode().equals(KSPConstants.ORDER_STATUE_ENTER))
				throw new KSPException(ErrorConstants.TM179_errorCode,
						"Onaylanmak istenen halka arz virmanının durum kodu Giriş olarak sistemde kayıtlı değil.");

			SP privilage = new SP();
			privilage.put("USER_CODE", orderSP.getAsString("SENDER"));
			privilage.put("MSG_TYPE", orderSP.getAsString("TYPE"));
			privilage.put("MSG_PURPOSE", orderSP.getAsString("PURPOSE"));
			privilage.put("MBR_ID", orderSP.getAsString(PonConstants.MESSAGE_SENDER_MEMBER_CODE));

			PonUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(privilage);

			SP issuerMemberSP = new SP();
			issuerMemberSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);
			issuerMemberSP.put("MBR_OID", relatedPon.getIssuerMbrCodeOid());
			issuerMemberSP.put("USER_TYPE", orderSP.getAsString(PonConstants.MESSAGE_SENDER_USER_TYPE));
			issuerMemberSP.put("MSG_TYPE", orderSP.getAsString(PonConstants.MESSAGE_TYPE_CODE));
			issuerMemberSP.put("MSG_FUNCTION", orderSP.getAsString(PonConstants.MESSAGE_PURPOSE));
			issuerMemberSP.put("SEND_OR_RECEIVE", KSPConstants.SENDER);

			issuerMemberSP = ServiceExecuter.execute(issuerMemberSP);

			String senderMbr = "";
			String senderMbrClassCode = "";
			if (!(null == issuerMemberSP || issuerMemberSP.isEmpty())) {
				senderMbr = issuerMemberSP.existsKey("MBR_ID") ? issuerMemberSP.getAsString("MBR_ID") : "";
				senderMbrClassCode = issuerMemberSP.existsKey("MBR_CLASS_CODE") ? issuerMemberSP.getAsString("MBR_CLASS_CODE") : "";
			}

			if ("".equals(senderMbr) || "".equals(senderMbrClassCode))
				MkkLogger.log(MkkLevel.INFO, "Gonderen kurum tanimli degil.");

			SP interMemberSP = new SP();
			interMemberSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);
			interMemberSP.put("MBR_OID", relatedPon.getMemberCodeOid());
			interMemberSP.put("USER_TYPE", orderSP.getAsString(PonConstants.MESSAGE_SENDER_USER_TYPE));
			interMemberSP.put("MSG_TYPE", orderSP.getAsString(PonConstants.MESSAGE_TYPE_CODE));
			interMemberSP.put("MSG_FUNCTION", orderSP.getAsString(PonConstants.MESSAGE_PURPOSE));
			interMemberSP.put("SEND_OR_RECEIVE", KSPConstants.RECEIVER);
			interMemberSP = ServiceExecuter.execute(interMemberSP);

			String receiverIssuerMbr = "";
			String receiverIssuerMbrOid = "";
			if (!(null == interMemberSP || interMemberSP.isEmpty())) {
				receiverIssuerMbr = interMemberSP.existsKey("MBR_ID") ? interMemberSP.getAsString("MBR_ID") : "";
				receiverIssuerMbrOid = interMemberSP.existsKey("MBR_OID") ? interMemberSP.getAsString("MBR_OID") : "";
			}

			if ("".equals(receiverIssuerMbr) || "".equals(receiverIssuerMbrOid))
				MkkLogger.log(MkkLevel.INFO, "Alici Ihracci kurum tanimli degil.");

			if (KSPConstants.IHRACCI.equals(senderMbrClassCode)) {
				if (!receiverIssuerMbr.equals(senderMbr))
					throw new KSPException(ErrorConstants.IH05_errorCode,
							"Gönderen kurum İhraçcı Üye ise Gönderen kurum kodu, Alıcı ihraçcı kurum kodu ile aynı olmalıdır.");
			}

			SP accountClassSP = new SP();
			accountClassSP.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
			accountClassSP.put("OID", relatedPon.getInvestorAccountOid());
			SP accountClassSPout = ServiceExecuter.execute(accountClassSP);

			String receiverIssuerAccClass = "";
			if (!(null == accountClassSPout || accountClassSPout.isEmpty())) {
				receiverIssuerAccClass = accountClassSPout.existsKey("ACC_CLASS") ? accountClassSPout.getAsString("ACC_CLASS") : "";
			}

			if ("".equals(receiverIssuerAccClass))
				MkkLogger.log(MkkLevel.INFO, "Alici ihracci kuruma ait hesap tanimli degil.");

			if (!"".equals(receiverIssuerAccClass)) {
				if (!(receiverIssuerAccClass.equals(KSPConstants.IHRACCI_HAVUZ_HESABI)
						|| receiverIssuerAccClass.equals(KSPConstants.IHRACCI_STLBLR_PYLR_HSB))) {
					SP accountSP = new SP();
					accountSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_ACCOUNT);
					accountSP.put("ACC_OID", relatedPon.getInvestorAccountOid());
					accountSP.put("USER_TYPE", orderSP.getAsString(PonConstants.MESSAGE_SENDER_USER_TYPE));
					accountSP.put("MSG_TYPE", orderSP.getAsString(PonConstants.MESSAGE_TYPE_CODE));
					accountSP.put("MSG_FUNCTION", orderSP.getAsString(PonConstants.MESSAGE_PURPOSE));
					accountSP.put("SEND_OR_RECEIVE", KSPConstants.RECEIVER);
					ServiceExecuter.execute(accountSP);
				}
			}
			else {
				throw new KSPException(ErrorConstants.Y315_errorCode,
						"Alıcı İhraççı hesap numarası, 17 veya 18(IHRACSAT) numaralı hesap sınıfları ise; alıcı kurumda tanımlı olmalıdır.");
			}

			SP senderAccClassSP = new SP();
			senderAccClassSP.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
			senderAccClassSP.put("OID", relatedPon.getIssuerAccountOid());
			SP senderAccClassSPout = ServiceExecuter.execute(senderAccClassSP);

			String accClassCodeSender = "";
			if (!(null == senderAccClassSPout || senderAccClassSPout.isEmpty())) {
				accClassCodeSender = senderAccClassSPout.existsKey("ACC_CLASS") ? senderAccClassSPout.getAsString("ACC_CLASS") : "";
			}

			if ("".equals(accClassCodeSender))
				MkkLogger.log(MkkLevel.INFO, "Gönderen kuruma ait hesap tanimli degil.");

			if (!relatedPon.getIssuerMbrCodeOid().equals(relatedPon.getMemberCodeOid())) {
				if (!"".equals(accClassCodeSender)) {
					if (!accClassCodeSender.equals(KSPConstants.YURTDISI_IHRAC_HESABI)) {
						SP accountSP = new SP();
						accountSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_ACCOUNT);
						accountSP.put("ACC_OID", relatedPon.getIssuerAccountOid());
						accountSP.put("USER_TYPE", orderSP.getAsString(PonConstants.MESSAGE_SENDER_USER_TYPE));
						accountSP.put("MSG_TYPE", orderSP.getAsString(PonConstants.MESSAGE_TYPE_CODE));
						accountSP.put("MSG_FUNCTION", orderSP.getAsString(PonConstants.MESSAGE_PURPOSE));
						accountSP.put("SEND_OR_RECEIVE", KSPConstants.SENDER);
						ServiceExecuter.execute(accountSP);
					}
				}
			}
			else {
				if (!accClassCodeSender.equals(KSPConstants.YURTDISI_IHRAC_HESABI)) {
					SP accountSP = new SP();
					accountSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_ACCOUNT);
					accountSP.put("ACC_OID", relatedPon.getIssuerAccountOid());
					accountSP.put("USER_TYPE", orderSP.getAsString(PonConstants.MESSAGE_SENDER_USER_TYPE));
					accountSP.put("MSG_TYPE", orderSP.getAsString(PonConstants.MESSAGE_TYPE_CODE));
					accountSP.put("MSG_FUNCTION", orderSP.getAsString(PonConstants.MESSAGE_PURPOSE));
					accountSP.put("SEND_OR_RECEIVE", KSPConstants.SENDER);
					ServiceExecuter.execute(accountSP);
				}
			}

			SP securitySP = new SP();
			securitySP.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_ISIN_MIC);
			securitySP.put("ISIN_MIC_OID", relatedPon.getIsinMicOid());
			securitySP.put("USER_TYPE", orderSP.getAsString(PonConstants.MESSAGE_SENDER_USER_TYPE));
			securitySP.put("MSG_TYPE", orderSP.getAsString(PonConstants.MESSAGE_TYPE_CODE));
			securitySP.put("MSG_FUNCTION", orderSP.getAsString(PonConstants.MESSAGE_PURPOSE));
			ServiceExecuter.execute(securitySP);

			PonUtil.controlHATransference(relatedPon.getIsinMicOid(), accClassCodeSender);

			SP addDefCodeValidSP = new SP();
			addDefCodeValidSP.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_SEC_ADDEF);
			addDefCodeValidSP.put("ADD_DEF_OID", relatedPon.getAddDefCodeOid());
			addDefCodeValidSP.put("USER_TYPE", orderSP.getAsString(PonConstants.MESSAGE_SENDER_USER_TYPE));
			addDefCodeValidSP.put("MSG_TYPE", orderSP.getAsString(PonConstants.MESSAGE_TYPE_CODE));
			addDefCodeValidSP.put("MSG_FUNCTION", orderSP.getAsString(PonConstants.MESSAGE_PURPOSE));
			addDefCodeValidSP.put("SENDER_RECEIVER", KSPConstants.SENDER);
			addDefCodeValidSP.put("MBR_ID", orderSP.getAsString(PonConstants.MESSAGE_SENDER_MEMBER_CODE));
			ServiceExecuter.execute(addDefCodeValidSP);

			SP isinMicSP = new SP();
			isinMicSP.setServiceName(MksServiceEnum.SECURITIES_GET_ISIN);
			isinMicSP.put("ISIN_MIC_OID", relatedPon.getIsinMicOid());

			isinMicSP = ServiceExecuter.execute(isinMicSP);
			if (isinMicSP.isEmpty())
				throw new KSPException(ErrorConstants.H022_errorCode, "Tanımsız ISIN");

			if (!isinMicSP.getAsString("MBR_ID_OID").equals(receiverIssuerMbrOid))
				throw new KSPException(ErrorConstants.H022_errorCode, "ISIN kodu :" + orderSP.getAsString(PonConstants.PON_ISIN)
						+ " olan kıymetin ihraçcı üyesi belirtilen üyeden farklı olarak MKK sisteminde tanımlı");

			String serbestSubAccOid = PonUtil.call_GET_SUBACCOUNT_SERVICE_BY_CODE(KSPConstants.SERBEST).getAsString("subAccOid");

			SP balanceSP = new SP();
			balanceSP.setServiceName(MksServiceEnum.INSTRUCTION_GET_BALANCE);
			balanceSP.put("ACCOUNT_OID", relatedPon.getIssuerAccountOid());
			balanceSP.put("SUBACCOUNT_OID", serbestSubAccOid);
			balanceSP.put("ISIN_MIC_OID", relatedPon.getIsinMicOid());
			balanceSP.put("ADD_DEF_CODE_OID", relatedPon.getAddDefCodeOid());
			SP balanceSPOut = ServiceExecuter.execute(balanceSP);

			if (balanceSPOut.get("BALANCE_COUNT").toInteger() == 0)
				throw new KSPException(ErrorConstants.B032_errorCode, " ");

			if (relatedPon.getPublicOfferAmount().compareTo(new BigDecimal(balanceSPOut.getAsString("BALANCE"))) > 0)
				throw new KSPException(ErrorConstants.B032_errorCode, " Virmanlanacak adet, ihraçcı hesap bakiyesinden küçük olmalıdır.");

			String serbestAltHesapOid = PonUtil.call_GET_SUBACCOUNT_SERVICE_BY_CODE(KSPConstants.SERBEST).getAsString("subAccOid");

			session = HibernateUtil.getSession();
			String instId = HibernateUtil.sequenceGenerator("SEQ_INSTRUCTION_ID");
			SP instruction = new SP();

			instruction.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);
			instruction.put("MKK_INST_ID", instId);
			instruction.put("MKK_INST_SEQ_NO", "1");
			instruction.put("MKK_INST_CODE_OID",
					(PonUtil.call_FIND_INSTRUCTION_CODE_OID_FROM_CODE(KSPConstants.ILK_HALKA_ARZ_YATIRIMCI_HESABINA_AKTARIM_TALIMATI_IPTALI))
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
			instruction.put("MKK_INST_END_TIME", new MKKDateTime(23, 59, 0, 0).toTimeString());
			instruction.put("MKK_INST_PIECED", "N");
			instruction.put("MKK_INST_PRIORITY", 50);
			instruction.put("MKK_INST_FROM_MEMBER_OID", relatedPon.getIssuerMbrCodeOid());
			instruction.put("MKK_INST_TO_MEMBER_OID", relatedPon.getMemberCodeOid());
			instruction.put("MKK_INST_FROM_ACC_OID", relatedPon.getIssuerAccountOid());
			instruction.put("MKK_INST_TO_ACC_OID", relatedPon.getInvestorAccountOid());
			instruction.put("MKK_INST_ISINMIC_OID", relatedPon.getIsinMicOid());
			instruction.put("MKK_INST_FROM_SUB_OID", serbestAltHesapOid);
			instruction.put("MKK_INST_TO_SUB_OID", serbestAltHesapOid);
			instruction.put("MKK_INST_CSD_PRIORITY", "1");
			instruction.put("MKK_INST_MSG_SEQ_NO", relatedPon.getMsgSeqNo().toString());
			instruction.put("MKK_INST_MSG_ID_OID", relatedPon.getMsgIdOid());

			ServiceExecuter.execute(instruction);

			try {
				session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(relatedPon);
				session.refresh(relatedPon);
			}
			catch (HibernateException e) {
				throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu baska bir kullanici tarafindan degistirildi.");
			}

			relatedPon.setStateCode(KSPConstants.ORDER_STATUE_CONFIRM);

			session.update(relatedPon);
			session.flush();

			orderSP.put("ISSUER_MBR_ID", senderMbr);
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
	 * Halka Arz İptal Virmanı İPTAL işlemini gerçekleştiren servis.
	 * 
	 * @param orderSP
	 * @return SP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.CANCEL_TRANSFER_CANCEL, validatorMethod = "validator_PON")
	public SP processOrder_CANCEL_PON_TRANSFER_CANCEL(SP orderSP) throws KSPException {
		Session session = null;

		try {

			SP privilage = new SP();
			privilage.put("USER_CODE", orderSP.getAsString("SENDER"));
			privilage.put("MSG_TYPE", orderSP.getAsString("TYPE"));
			privilage.put("MSG_PURPOSE", orderSP.getAsString("PURPOSE"));
			privilage.put("MBR_ID", orderSP.getAsString(PonConstants.MESSAGE_SENDER_MEMBER_CODE));

			PonUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(privilage);

			PublicOfferTransfer relatedPon = PonUtil.getPonTransferInfoFromRerenceNumber(orderSP.getAsString(PonConstants.PON_OFFER_REFERENCE_NUMBER),
					PonConstants.PON_TRANSFER_CANCEL);

			if (!relatedPon.getStateCode().equals(KSPConstants.ORDER_STATUE_ENTER))
				throw new KSPException(ErrorConstants.TM179_errorCode,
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
	 * Halka Arz İptal Virmanı GİRİŞ işlemini gerçekleştiren servis.
	 * 
	 * @param orderSP
	 * @return SP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.PON_CANCEL_TRANSFER_ENTRY, validatorMethod = "validator_PON_NEW")
	public SP processOrder_NEW_CANCEL_PON_TRANSFER(SP orderSP) throws KSPException {
		Session session = null;

		try {

			SP privilage = new SP();
			privilage.put("USER_CODE", orderSP.getAsString("SENDER"));
			privilage.put("MSG_TYPE", orderSP.getAsString("TYPE"));
			privilage.put("MSG_PURPOSE", orderSP.getAsString("PURPOSE"));
			privilage.put("MBR_ID", orderSP.getAsString("SENDER_MEMBER"));

			PonUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(privilage);

			SP issuerMemberSP = new SP();
			issuerMemberSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);
			issuerMemberSP.put("MEMBER_ID", orderSP.getAsString(PonConstants.PON_ISSUER_MEMBER_CODE));
			issuerMemberSP.put("USER_TYPE", orderSP.getAsString(PonConstants.MESSAGE_SENDER_USER_TYPE));
			issuerMemberSP.put("MSG_TYPE", orderSP.getAsString(PonConstants.MESSAGE_TYPE_CODE));
			issuerMemberSP.put("MSG_FUNCTION", orderSP.getAsString(PonConstants.MESSAGE_PURPOSE));
			issuerMemberSP.put("SEND_OR_RECEIVE", KSPConstants.SENDER);
			issuerMemberSP.put("MIC_CODE", orderSP.getAsString(PonConstants.PON_MIC));
			issuerMemberSP = ServiceExecuter.execute(issuerMemberSP);

			String senderMbr = "";
			String senderMbrOid = "";
			String senderMbrClassCode = "";
			if (!(null == issuerMemberSP || issuerMemberSP.isEmpty())) {
				senderMbr = issuerMemberSP.existsKey("MBR_ID") ? issuerMemberSP.getAsString("MBR_ID") : "";
				senderMbrOid = issuerMemberSP.existsKey("MBR_OID") ? issuerMemberSP.getAsString("MBR_OID") : "";
				senderMbrClassCode = issuerMemberSP.existsKey("MBR_CLASS_CODE") ? issuerMemberSP.getAsString("MBR_CLASS_CODE") : "";
			}

			if ("".equals(senderMbr) || "".equals(senderMbrClassCode) || "".equals(senderMbrOid))
				MkkLogger.log(MkkLevel.INFO, "Gonderen kurum tanimli degil.");

			if (!orderSP.getAsString(PonConstants.PON_ISSUER_MEMBER_CODE).equals(orderSP.getAsString("SENDER_MEMBER"))) {
				throw new KSPException(ErrorConstants.U018_errorCode, "İhraçcı Üye kodu, mesajı gönderen üye kodu ile aynı olmalıdır.");
			}

			SP interMemberSP = new SP();
			interMemberSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);
			interMemberSP.put("MEMBER_ID", orderSP.getAsString(PonConstants.PON_ARACI_KURUM_KODU));
			interMemberSP.put("USER_TYPE", orderSP.getAsString(PonConstants.MESSAGE_SENDER_USER_TYPE));
			interMemberSP.put("MSG_TYPE", orderSP.getAsString(PonConstants.MESSAGE_TYPE_CODE));
			interMemberSP.put("MSG_FUNCTION", orderSP.getAsString(PonConstants.MESSAGE_PURPOSE));
			interMemberSP.put("SEND_OR_RECEIVE", KSPConstants.RECEIVER);
			interMemberSP.put("MIC_CODE", orderSP.getAsString(PonConstants.PON_MIC));
			SP interMemberSPout = ServiceExecuter.execute(interMemberSP);

			String receiverIssuerMbr = "";
			String receiverIssuerMbrOid = "";
			if (!(null == interMemberSPout || interMemberSPout.isEmpty())) {
				receiverIssuerMbr = interMemberSPout.existsKey("MBR_ID") ? interMemberSPout.getAsString("MBR_ID") : "";
				receiverIssuerMbrOid = interMemberSPout.existsKey("MBR_OID") ? interMemberSPout.getAsString("MBR_OID") : "";
			}

			if ("".equals(receiverIssuerMbr) || "".equals(receiverIssuerMbrOid))
				MkkLogger.log(MkkLevel.INFO, "Alici Ihracci kurum tanimli degil.");

			if (KSPConstants.IHRACCI.equals(senderMbrClassCode)) {
				if (!receiverIssuerMbr.equals(senderMbr))
					throw new KSPException(ErrorConstants.IH05_errorCode,
							"Gönderen kurum İhraçcı Üye ise Gönderen kurum kodu, Alıcı ihraçcı kurum kodu ile aynı olmalıdır.");
			}

			SP accountClassSP = new SP();
			accountClassSP.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
			accountClassSP.put("MEMBER_ID", orderSP.getAsString(PonConstants.PON_ARACI_KURUM_KODU));
			accountClassSP.put("ACC_NO", orderSP.getAsString(PonConstants.PON_INVESTOR_ACCOUNT_NO));
			SP accountClassSPout = ServiceExecuter.execute(accountClassSP);

			String receiverIssuerAccClass = "";
			String receiverIssuerAccOid = "";
			if (!(null == accountClassSPout || accountClassSPout.isEmpty())) {
				receiverIssuerAccClass = accountClassSPout.existsKey("ACC_CLASS") ? accountClassSPout.getAsString("ACC_CLASS") : "";
				receiverIssuerAccOid = accountClassSPout.existsKey("ACC_OID") ? accountClassSPout.getAsString("ACC_OID") : "";
			}

			if ("".equals(receiverIssuerAccClass) || "".equals(receiverIssuerAccOid))
				MkkLogger.log(MkkLevel.INFO, "Alici ihracci kuruma ait hesap tanimli degil.");

			if (!"".equals(receiverIssuerAccClass)) {
				if (!(receiverIssuerAccClass.equals(KSPConstants.IHRACCI_HAVUZ_HESABI)
						|| receiverIssuerAccClass.equals(KSPConstants.IHRACCI_STLBLR_PYLR_HSB))) {
					SP accountSP = new SP();
					accountSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_ACCOUNT);
					accountSP.put("MEMBER_ID", orderSP.getAsString(PonConstants.PON_ARACI_KURUM_KODU));
					accountSP.put("ACC_NO", orderSP.getAsString(PonConstants.PON_INVESTOR_ACCOUNT_NO));
					accountSP.put("USER_TYPE", orderSP.getAsString(PonConstants.MESSAGE_SENDER_USER_TYPE));
					accountSP.put("MSG_TYPE", orderSP.getAsString(PonConstants.MESSAGE_TYPE_CODE));
					accountSP.put("MSG_FUNCTION", orderSP.getAsString(PonConstants.MESSAGE_PURPOSE));
					accountSP.put("SEND_OR_RECEIVE", KSPConstants.RECEIVER);

					ServiceExecuter.execute(accountSP);
				}
			}
			else {
				throw new KSPException(ErrorConstants.Y001_errorCode, "Alıcı hesap no 17 veya 18 değilse ihraçcı kurumda tanımlı olmalıdır.");
			}

			SP senderAccClassSP = new SP();
			senderAccClassSP.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
			senderAccClassSP.put("MEMBER_ID", orderSP.getAsString(PonConstants.PON_ISSUER_MEMBER_CODE));
			senderAccClassSP.put("ACC_NO", orderSP.getAsString(PonConstants.PON_ISSUER_ACCOUNT_NO));
			SP senderAccClassSPout = ServiceExecuter.execute(senderAccClassSP);

			String accClassCodeSender = "";
			String senderAccOid = "";
			if (!(null == senderAccClassSPout || senderAccClassSPout.isEmpty())) {
				accClassCodeSender = senderAccClassSPout.existsKey("ACC_CLASS") ? senderAccClassSPout.getAsString("ACC_CLASS") : "";
				senderAccOid = senderAccClassSPout.existsKey("ACC_OID") ? senderAccClassSPout.getAsString("ACC_OID") : "";
			}

			if ("".equals(accClassCodeSender) || "".equals(senderAccOid))
				MkkLogger.log(MkkLevel.INFO, "Gönderen kuruma ait hesap tanimli degil.");

			if (!orderSP.getAsString(PonConstants.PON_ISSUER_MEMBER_CODE).equals(orderSP.getAsString(PonConstants.PON_ARACI_KURUM_KODU))) {
				if (!"".equals(accClassCodeSender)) {
					if (!accClassCodeSender.equals(KSPConstants.YURTDISI_IHRAC_HESABI)) {
						SP accountSP = new SP();
						accountSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_ACCOUNT);
						accountSP.put("MEMBER_ID", orderSP.getAsString(PonConstants.PON_ISSUER_MEMBER_CODE));
						accountSP.put("ACC_NO", orderSP.getAsString(PonConstants.PON_ISSUER_ACCOUNT_NO));
						accountSP.put("USER_TYPE", orderSP.getAsString(PonConstants.MESSAGE_SENDER_USER_TYPE));
						accountSP.put("MSG_TYPE", orderSP.getAsString(PonConstants.MESSAGE_TYPE_CODE));
						accountSP.put("MSG_FUNCTION", orderSP.getAsString(PonConstants.MESSAGE_PURPOSE));
						accountSP.put("SEND_OR_RECEIVE", KSPConstants.SENDER);
						ServiceExecuter.execute(accountSP);
					}
				}
			}
			else {
				if (!accClassCodeSender.equals(KSPConstants.YURTDISI_IHRAC_HESABI)) {
					SP accountSP = new SP();
					accountSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_ACCOUNT);
					accountSP.put("MEMBER_ID", orderSP.getAsString(PonConstants.PON_ISSUER_MEMBER_CODE));
					accountSP.put("ACC_NO", orderSP.getAsString(PonConstants.PON_ISSUER_ACCOUNT_NO));
					accountSP.put("USER_TYPE", orderSP.getAsString(PonConstants.MESSAGE_SENDER_USER_TYPE));
					accountSP.put("MSG_TYPE", orderSP.getAsString(PonConstants.MESSAGE_TYPE_CODE));
					accountSP.put("MSG_FUNCTION", orderSP.getAsString(PonConstants.MESSAGE_PURPOSE));
					accountSP.put("SEND_OR_RECEIVE", KSPConstants.SENDER);
					ServiceExecuter.execute(accountSP);
				}
			}

			SP securitySP = new SP();
			securitySP.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_ISIN_MIC);
			securitySP.put("ISIN", orderSP.getAsString(PonConstants.PON_ISIN));
			securitySP.put("MIC", orderSP.getAsString(PonConstants.PON_MIC));
			securitySP.put("USER_TYPE", orderSP.getAsString(PonConstants.MESSAGE_SENDER_USER_TYPE));
			securitySP.put("MSG_TYPE", orderSP.getAsString(PonConstants.MESSAGE_TYPE_CODE));
			securitySP.put("MSG_FUNCTION", orderSP.getAsString(PonConstants.MESSAGE_PURPOSE));
			SP securitySPout = ServiceExecuter.execute(securitySP);
			String isinMicOid = securitySPout.getAsString("ISIN_MIC_OID");

			PonUtil.controlHATransference(isinMicOid, accClassCodeSender);

			SP addDefCodeValidSP = new SP();
			addDefCodeValidSP.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_SEC_ADDEF);
			addDefCodeValidSP.put("ADD_DEF_CODE", orderSP.getAsString(PonConstants.PON_ADDITIONAL_DEF_CODE));
			addDefCodeValidSP.put("USER_TYPE", orderSP.getAsString(PonConstants.MESSAGE_SENDER_USER_TYPE));
			addDefCodeValidSP.put("MSG_TYPE", orderSP.getAsString(PonConstants.MESSAGE_TYPE_CODE));
			addDefCodeValidSP.put("MSG_FUNCTION", orderSP.getAsString(PonConstants.MESSAGE_PURPOSE));
			addDefCodeValidSP.put("SENDER_RECEIVER", KSPConstants.SENDER);
			addDefCodeValidSP.put("MBR_ID", orderSP.getAsString(PonConstants.PON_ISSUER_MEMBER_CODE));
			SP addDefCodeValidSPout = ServiceExecuter.execute(addDefCodeValidSP);

			String isAddDefOpen = addDefCodeValidSPout.getAsString("IS_OPEN");
			String addDefCodeOid = addDefCodeValidSPout.getAsString("ADD_DEF_CODE_OID");

			if (receiverIssuerAccClass.equals(KSPConstants.IHRACCI_ORTAK_HESABI)) {
				if (isAddDefOpen.equals(KSPConstants.HALKA_ACIK))
					throw new KSPException(ErrorConstants.TM443_errorCode,
							"Alıcı hesabın hesap sınıfı “6-Ortak hesabı” ise ektanımın halka açıklık durumu “halka açık” olmamalıdır");
			}

			SP isinSP = new SP();
			isinSP.setServiceName(MksServiceEnum.SECURITIES_GET_ISIN);
			isinSP.put("ISIN", orderSP.getAsString(PonConstants.PON_ISIN));

			isinSP = ServiceExecuter.execute(isinSP);
			if (isinSP.isEmpty())
				throw new KSPException(ErrorConstants.H022_errorCode, "Tanımsız ISIN");

			if (!isinSP.getAsString("MBR_ID_OID").equals(receiverIssuerMbrOid))
				throw new KSPException(ErrorConstants.H022_errorCode, "ISIN kodu :" + orderSP.getAsString(PonConstants.PON_ISIN)
						+ " olan kıymetin ihraçcı üyesi belirtilen üyeden farklı olarak MKK sisteminde tanımlı");

			String serbestSubAccOid = PonUtil.call_GET_SUBACCOUNT_SERVICE_BY_CODE(KSPConstants.SERBEST).getAsString("subAccOid");

			SP balanceSP = new SP();
			balanceSP.setServiceName(MksServiceEnum.INSTRUCTION_GET_BALANCE);
			balanceSP.put("ACCOUNT_OID", senderAccOid);
			balanceSP.put("SUBACCOUNT_OID", serbestSubAccOid);
			balanceSP.put("ISIN_MIC_OID", isinMicOid);
			balanceSP.put("ADD_DEF_CODE_OID", addDefCodeOid);
			SP balanceSPOut = ServiceExecuter.execute(balanceSP);

			if (balanceSPOut.get("BALANCE_COUNT").toInteger() == 0)
				throw new KSPException(ErrorConstants.B032_errorCode, " ");

			BigDecimal transferAmount = new BigDecimal(orderSP.getAsString(PonConstants.PON_OFFER_AMOUNT));

			if (transferAmount.compareTo(new BigDecimal(balanceSPOut.getAsString("BALANCE"))) > 0) {
				throw new KSPException(ErrorConstants.B032_errorCode,
						" Virmanlanacak adet, ihraçcı üyenin hesap sınıfı 17 İHRAÇCI HAVUZ HESABI bakiyesinden küçük olmalıdır.");
			}

			PublicOfferTransfer ponOrder = new PublicOfferTransfer();
			ponOrder.setAddDefCodeOid(addDefCodeOid);
			ponOrder.setIsinMicOid(isinMicOid);
			ponOrder.setIssuerMbrCodeOid(senderMbrOid);
			ponOrder.setIssuerAccountOid(senderAccOid);
			ponOrder.setMsgIdOid(orderSP.getAsString("MESSAGE_OID"));
			ponOrder.setMsgSeqNo(new BigDecimal(orderSP.getAsString(PonConstants.PON_ORDER_INDEX)));
			ponOrder.setPublicOfferAmount(new BigDecimal(orderSP.getAsString(PonConstants.PON_OFFER_AMOUNT)));
			ponOrder.setPublicOfferReferenceNumber(orderSP.getAsString(PonConstants.PON_OFFER_REFERENCE_NUMBER));
			ponOrder.setStateCode(KSPConstants.ORDER_STATUE_ENTER);
			ponOrder.setInvestorAccountOid(receiverIssuerAccOid);
			if (orderSP.existsKey(PonConstants.PON_ARACI_KURUM_KODU))
				ponOrder.setMemberCodeOid(receiverIssuerMbrOid);

			if (orderSP.existsKey(PonConstants.PON_DEMAND_NUMBER))
				ponOrder.setDemandNumber(new BigDecimal(orderSP.getAsString(PonConstants.PON_DEMAND_NUMBER)));

			ponOrder.setProcessDate(new MKKDateTime(true).toDateString());
			ponOrder.setRecordStatus(KSPConstants.STATUS_ACTIVE);
			ponOrder.setTransferFlag(PonConstants.PON_TRANSFER_CANCEL);

			session = HibernateUtil.getSession();
			session.save(ponOrder);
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
}