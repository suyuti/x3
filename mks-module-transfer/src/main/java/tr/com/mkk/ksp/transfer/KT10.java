/*
 * Created on Jan 2, 2004
 *
 */
package tr.com.mkk.ksp.transfer;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_CLASS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IS_HTR212;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IS_MKTR212;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IS_SKP112;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IS_SKO112;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_QUALIFICATION_STAT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REG_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEC_CLASS_CODE;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;

import org.apache.commons.lang3.ArrayUtils;
import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.accesscontrol.orm.MbrUser;
import tr.com.mkk.ksp.accesscontrol.orm.MsgFunction;
import tr.com.mkk.ksp.account.orm.Account;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.BaseConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.MbrUserModel;
import tr.com.mkk.ksp.core.model.MemberModel;
import tr.com.mkk.ksp.core.model.MsgFunctionModel;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.ksp.transfer.internal.TransferConstants;
import tr.com.mkk.ksp.transfer.internal.TransferReasonCodeRelations;
import tr.com.mkk.ksp.transfer.internal.TransferUtil;
import tr.com.mkk.ksp.transfer.orm.MsgOrderTaxInfos;
import tr.com.mkk.ksp.transfer.orm.SecAcceptancePolicy;
import tr.com.mkk.ksp.transfer.orm.SecTransEntry;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;
@Component(name = MksComponent.Transfer)
public class KT10 {

	@MksService(serviceName = MksServiceEnum.KT_NEW_TRANSFER)
	public SP processOrder_NEW_TRANSFER(SP spin) throws KSPException {
		SP spOut = new SP();
		String orderIndex = spin.existsAndNotBlank("ORDER_INDEX") ? spin.getAsString("ORDER_INDEX") : "0";
		try {

			if (!(spin.existsAndNotBlank(PARAM_KEY_IS_HTR212) || spin.existsAndNotBlank(PARAM_KEY_IS_MKTR212) 
					|| spin.existsAndNotBlank(PARAM_KEY_IS_SKP112) || spin.existsAndNotBlank(PARAM_KEY_IS_SKO112))) {
				// Mesaj gönderen kullanıcının yetkisi mesaj bazında aşağıdaki parametreler ile KULLANICI MESAJ YETKİ listesinden kontrol edilir.
				TransferUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(spin.getAsString(TransferConstants.MESSAGE_SENDER_USER),
						spin.getAsString(TransferConstants.KT_SECURITY_SENDER_MEMBER),
						spin.getAsString(TransferConstants.MESSAGE_TYPE_CODE),
						spin.getAsString(TransferConstants.MESSAGE_PURPOSE));				
			}
			
			SP senderUserSP = new SP();
			senderUserSP.put("USER_CODE", spin.getAsString(TransferConstants.MESSAGE_SENDER_USER));
			senderUserSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
			senderUserSP = ServiceExecuter.execute(senderUserSP);
					
			// Validate and get required parameters for Transfer
			SP transferSP = validateTransfer(spin);
			
			Member mbr = CacheHelper.getCacheByOid(senderUserSP.getAsString("MBR_ID_OID"), Member.class);
			String rcvInvestorQualificationStat = getInvestorQualificationStat(spin.getAsString(TransferConstants.KT_SECURITY_RECEIVER_MEMBER_ID), spin.getAsString(TransferConstants.KT_SECURITY_RECEIVER_INVESTOR_ACCOUNT_NO));

			if (!mbr.getMbrId().equals(KSPConstants.MKK_CODE) && StringUtils.equals(spin.getAsString(TransferConstants.KT_SECURITY_ADD_DEF_CODE), KSPConstants.EK_TANIM_KF) && rcvInvestorQualificationStat.equals(KSPConstants.HAYIR))
				throw new KSPException(ErrorConstants.KT220_errorCode, "KF ek tanımlı paylar için transfer işlemi oluşturulamaz. İhraççı Şirket ile iletişime geçebilirsiniz.");

			transferSP.putAll(spin);
			
			// Main Process
			processTransfer(transferSP);
			
			// MKS2-6505 (TVS icin NEW_TRANS_TVS_NOTIF ile bildirim cik)
			if (spin.existsKey(TransferConstants.KT_FROM_TVS))
				TransferUtil.makeTVSNotif(spin,
				        orderIndex,
				        TransferConstants.PURPOSE_NEW_TRANSFER,
				        TransferConstants.PURPOSE_NEW_TRANS_TVS_NOTIF,
				        ErrorConstants._0000_errorCode, KSPConstants.NOTIFY_SUCCESS_MESSAGE);

		}
		catch (Exception e) {
			KSPException kspExc = new KSPException(e);
			if (spin.existsKey(TransferConstants.KT_FROM_TVS)) {
				TransferUtil.call_NOTIFICATION(spin, orderIndex, kspExc.getCode(), e.getMessage());

				// TVS icin NEW_TRANS_TVS_NOTIF ile bildirim cik
				TransferUtil.makeTVSNotif(spin, orderIndex, TransferConstants.PURPOSE_NEW_TRANSFER, TransferConstants.PURPOSE_NEW_TRANS_TVS_NOTIF, kspExc.getCode(), e.getMessage());
			}

			if (spin.existsKey(TransferConstants.KT_MSG_CHANNEL) && spin.getAsString(TransferConstants.KT_MSG_CHANNEL).equals(TransferConstants.KT_CSV_MSG_CHANNEL)) {
				TransferUtil.createCSVLog(spin.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID), orderIndex, spin.getAsString("CSV_ROW"), kspExc.getCode(), true);
				TransferUtil.call_NOTIFICATION(spin, orderIndex, kspExc.getCode(), e.getMessage());
			}

			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

	@MksService(serviceName = MksServiceEnum.KT_NEW_TRANSFER_CREDIT)
	public SP processOrderNewTranferCredit(SP spin) throws KSPException {

		Session session = null;
		String msgIdOid = "";
		BigDecimal messageSequenceNumber = new BigDecimal(spin.getAsString("ORDER_INDEX"));

		try {
			msgIdOid = spin.getAsString("MESSAGE_OID");
			/**
			 * // İlgili mesajı gönderenin göndermeye yetkisi var mı? Mesaj gönderen kullanıcının yetkisi mesaj bazında aşağıdaki parametreler ile KULLANICI MESAJ YETKİ listesinden kontrol edilir.
			 * Hata kodu = "MY04” Mesaj Kodu : Kıymet Transfer Giriş, Üye Kodu :Kıymet Gönderen Üye Kodu, İşlev:Giriş
			 **/
			SP privilage = new SP();

			privilage.put("USER_CODE", spin.getAsString(TransferConstants.MESSAGE_SENDER_USER));
			privilage.put("MSG_TYPE", spin.getAsString(TransferConstants.MESSAGE_TYPE_CODE));
			privilage.put("MSG_PURPOSE", spin.getAsString(TransferConstants.MESSAGE_PURPOSE));
			privilage.put("MBR_ID", spin.getAsString(TransferConstants.KT_SECURITY_SENDER_MEMBER));

			TransferUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(privilage);

			String mic = spin.getAsString(TransferConstants.KT_SECURITY_MIC_CODE);
			String isin = spin.getAsString(TransferConstants.KT_SECURITY_ISIN_CODE);
			String sdrMbrAccNo = spin.getAsString(TransferConstants.KT_SECURITY_SENDER_INVESTOR_ACCOUNT_NUMBER);
			String rcvMbrAccNo = spin.getAsString(TransferConstants.KT_SECURITY_RECEIVER_INVESTOR_ACCOUNT_NO);

			/**
			 * ACCOUNT_VALIDATE_MEMBER OR44 Mesajı Gönderen üye Üye Geçerlilik kontrolu yapılır.
			 */
			SP senderMemberValidSP = new SP();
			senderMemberValidSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);
			senderMemberValidSP.put("MEMBER_ID", spin.getAsString(TransferConstants.KT_SECURITY_SENDER_MEMBER));
			senderMemberValidSP.put("USER_TYPE", spin.getAsString(TransferConstants.MESSAGE_SENDER_USER_TYPE));
			senderMemberValidSP.put("MSG_TYPE", spin.getAsString(TransferConstants.MESSAGE_TYPE_CODE));
			senderMemberValidSP.put("MSG_FUNCTION", spin.getAsString(TransferConstants.MESSAGE_PURPOSE));
			senderMemberValidSP.put("SEND_OR_RECEIVE", KSPConstants.SENDER);
			senderMemberValidSP.put("MIC_CODE", mic);
			SP senderMemberValidSPout = ServiceExecuter.execute(senderMemberValidSP);
			senderMemberValidSP.putAll(senderMemberValidSPout);

			/**
			 * ACCOUNT_VALIDATE_ACCOUNT OR46 Gönderen Yatırımcı Hesap Geçerlilik kontrolu yapılır.
			 */
			SP senderAccountSP = TransferUtil.validateAccount(spin.getAsString(TransferConstants.KT_SECURITY_SENDER_MEMBER_ID),
			        sdrMbrAccNo, mic,
			        spin.getAsString(TransferConstants.MESSAGE_SENDER_USER_TYPE),
			        spin.getAsString(TransferConstants.MESSAGE_TYPE_CODE),
			        spin.getAsString(TransferConstants.MESSAGE_PURPOSE),
			        KSPConstants.SENDER, null);

			/**
			 * ACCOUNT_VALIDATE_ACCOUNT OR46 Alıcı Kurum Yatırımcı Hesap Geçerlilik kontrolu yapılır.
			 */
			SP receiverAccountSP = TransferUtil.validateAccount(spin.getAsString(TransferConstants.KT_SECURITY_RECEIVER_MEMBER_ID),
			        rcvMbrAccNo, mic,
			        spin.getAsString(TransferConstants.MESSAGE_SENDER_USER_TYPE),
			        spin.getAsString(TransferConstants.MESSAGE_TYPE_CODE),
			        spin.getAsString(TransferConstants.MESSAGE_PURPOSE),
			        KSPConstants.RECEIVER, null);

			/**
			 * SECURITIES_VALIDATE_ISIN_MIC OR40 ISIN-MIC Geçerlilik kontrolu yapılır
			 */
			SP securitySP = new SP();
			SP securitySPout = null;
			securitySP.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_ISIN_MIC);
			securitySP.put("ISIN", isin);
			securitySP.put("MIC", mic);
			securitySP.put("USER_TYPE", spin.getAsString(TransferConstants.MESSAGE_SENDER_USER_TYPE));
			securitySP.put("MSG_TYPE", spin.getAsString(TransferConstants.MESSAGE_TYPE_CODE));
			securitySP.put("MSG_FUNCTION", spin.getAsString(TransferConstants.MESSAGE_PURPOSE));

			securitySPout = ServiceExecuter.execute(securitySP);
			securitySP.putAll(securitySPout);

			/**
			 * TB002 Valor tarihi güncel tarihe eşit olmalıdır.
			 */
			MKKDateTime transferDate = spin.existsAndNotBlank(TransferConstants.KT_TRANSFER_DATE) ? new MKKDateTime(spin.getAsString(TransferConstants.KT_TRANSFER_DATE)) : null;
			// Transfer Tarihi güncel tarihe eşit olmalıdır. Hata kodu= “T028”
			if (!MKKDateTimeUtil.isEqualsDate(transferDate, new MKKDateTime(true))) {
				throw new KSPException(ErrorConstants.T028_errorCode, "transfer tarihi:" + transferDate.toString() + " güncel tarihten farklıdır.");
			}

			/**
			 * Y247 : Gönderen ve alan hesap sınıfı 4 olmalıdır. 
			 * Y248 : Gönderen veya alan üye TVS olmalıdır.
			 * Y251 : Gönderen kurum kodu TVS ise; gönderen hesabın sınıfı 4 alan hesabın 1 olmalıdır.
			 * Y252 : Alan kurum kodu TVS ise; gönderen hesabın sınıfı 1 alan hesabın 4 olmalıdır.
			 */
			String[] mbrOids = controlMbrAccNo(senderAccountSP.getAsString("ACC_OID"), receiverAccountSP.getAsString("ACC_OID"), spin.getAsStringNotFound(TransferConstants.KT_TRANSFER_REASON));
			
			TransferUtil.controlOmniBus(spin.getAsString("SENDER"),senderAccountSP.getAsStringNotFound("ACC_OID"), receiverAccountSP.getAsStringNotFound("ACC_OID"), isin, true);
			
			/**
			 * KT105 Virmanlayan müşteri vergi numarası bilgisi 10 veya 11 karakterden oluşmalıdır.
			 */
			if (spin.existsKey(TransferConstants.KT_SENDER_INV_TAX_NO)) {
				if (!spin.getAsString(TransferConstants.KT_SENDER_INV_TAX_NO).matches("([0-9]{10,11})?")) {
					throw new KSPException(ErrorConstants.KT105_errorCode, "");
				}
			}

			/**
			 * KT111 Alış maliyeti bilgisi negatif olamaz
			 */
			if (spin.existsAndNotBlank(TransferConstants.KT_PURCHASING_COST)) {
				if (new BigDecimal(spin.getAsString(TransferConstants.KT_PURCHASING_COST)).compareTo(new BigDecimal(0)) < 0)
					throw new KSPException(ErrorConstants.KT111_errorCode, "");
			}

			/**
			 * TM06 Adet bilgisi girilmiş olmalıdır.
			 */
			if (spin.get(TransferConstants.KT_TRANSFER_AMOUNT) == null
			        || spin.get(TransferConstants.KT_TRANSFER_AMOUNT).toString().equals("")) {
				throw new KSPException(ErrorConstants.TM06_errorCode, "Transfer miktarı tanımlı olmalıdır.");
			}

			/**
			 * KT114 Transfer adedi negatif olamaz.
			 */
			if (new BigDecimal(spin.getAsString(TransferConstants.KT_TRANSFER_AMOUNT)).compareTo(new BigDecimal(0)) < 0)
				throw new KSPException(ErrorConstants.KT114_errorCode, "");

			/**
			 * KT112 Vergi oranı bilgisi negatif olamaz. KT113 Vergi oranı 100.00'dan büyük olamaz.
			 */
			if (spin.existsAndNotBlank(TransferConstants.KT_TAX_RATE)) {
				if (new BigDecimal(spin.getAsString(TransferConstants.KT_TAX_RATE)).compareTo(new BigDecimal(0)) < 0)
					throw new KSPException(ErrorConstants.KT112_errorCode, "");
				if (new BigDecimal(spin.getAsString(TransferConstants.KT_TAX_RATE)).compareTo(new BigDecimal(100)) == 1)
					throw new KSPException(ErrorConstants.KT113_errorCode, "");
			}

			if (!(KSPConstants.ALT_HESAP_SERBEST.equals(spin.getAsString(TransferConstants.KT_SECURITY_SENDER_INVESTOR_SUB_ACCOUNT_NUMBER)) &&
			        KSPConstants.ALT_HESAP_SERBEST.equals(spin.getAsString(TransferConstants.KT_SECURITY_RECEIVER_INVESTOR_SUB_ACCOUNT_NO))))
				throw new KSPException(ErrorConstants.KT132_errorCode, "");

			if (StringUtils.equals(spin.getAsString(TransferConstants.KT_SECURITY_RECEIVER_MEMBER_ID), KSPConstants.TAKASBANK_CODE)
			        && StringUtils.equals(TransferUtil.getSecClassCodeByIsin(isin), KSPConstants.DIBS))
				throw new KSPException(ErrorConstants.KT134_errorCode, "");

			session = HibernateUtil.getSession();
			SecTransEntry secTrans = new SecTransEntry();
			secTrans.setErrorCode(ErrorConstants._0000_errorCode);
			secTrans.setMsgSeqNo(messageSequenceNumber);
			// Kıymet Gönderen Üye -Hesap -Alt Hesap
			secTrans.setSdrMbrIdOid(mbrOids[0]);
			secTrans.setSdrInvAccNoOid(senderAccountSP.getAsString("ACC_OID"));
			SP sdrInvestorSubAccSP = TransferUtil
			        .call_GET_SUBACCOUNT_SERVICE_BY_CODE(spin.getAsString(TransferConstants.KT_SECURITY_SENDER_INVESTOR_SUB_ACCOUNT_NUMBER));
			secTrans.setSdrInvSubaccNoOid(sdrInvestorSubAccSP.getAsString("subAccOid"));

			// Kıymet Gönderilen Üye -Hesap -Alt Hesap
			secTrans.setRcvMbrIdOid(mbrOids[1]);
			secTrans.setRcvInvAccNoOid(receiverAccountSP.getAsString("ACC_OID"));
			SP receiverInvestorSubAccSP = TransferUtil
			        .call_GET_SUBACCOUNT_SERVICE_BY_CODE(spin.getAsString(TransferConstants.KT_SECURITY_RECEIVER_INVESTOR_SUB_ACCOUNT_NO));
			secTrans.setRcvInvSubaccNoOid(receiverInvestorSubAccSP.getAsString("subAccOid"));

			// Kıymet Ek tanım kodu
			SP addDefCodeSP = new SP();
			addDefCodeSP.setServiceName(MksServiceEnum.SECURITIES_GET_ADDITIONAL_DEF);
			addDefCodeSP.put("ADD_DEF_CODE", spin.getAsString(TransferConstants.KT_SECURITY_ADD_DEF_CODE));
			secTrans.setAddDefCodeOid(ServiceExecuter.execute(addDefCodeSP).getAsString("ADD_DEF_OID"));

			secTrans.setSecTransOpType(KSPConstants.TRANSFER_TYPE_DIRECT);
			// ISIN MIC
			secTrans.setIsinMicOid(securitySP.getAsString("ISIN_MIC_OID"));

			secTrans.setTransDate(transferDate.toString());
			secTrans.setValorDate(transferDate.toString());

			secTrans.setSdrMbrText(spin.getAsString(TransferConstants.KT_SECURITY_SENDER_MEMBER_DESCRIPTION));

			secTrans.setTransAmount(new BigDecimal(spin.getAsString(TransferConstants.KT_TRANSFER_AMOUNT)));
			secTrans.setTransReason(spin.existsAndNotEmpty(TransferConstants.KT_TRANSFER_REASON) ? spin.getAsString(TransferConstants.KT_TRANSFER_REASON) : KSPConstants.TRANSFER_REASON_DEVIR);
			secTrans.setBlockageCode(KSPConstants.TRANSFER_BLOCKAGE_CODE_ONLY_VALOR_DATE);
			secTrans.setParcaliBlokaj(KSPConstants.TRANSFER_IS_NOT_PARTIAL_BLOCKAGE);
			secTrans.setEarliestTime(KSPConstants.DEFAULT_INST_START_TIME);
			secTrans.setLatestTime(KSPConstants.DEFAULT_INST_END_TIME);
			secTrans.setLatestDate(transferDate.toString());
			secTrans.setParcaliTrans(KSPConstants.TRANSFER_IS_NOT_PARTIAL_TRANSFER);
			secTrans.setGuaranteed(KSPConstants.TRANSFER_IS_NOT_GUARANTEED);
			secTrans.setMbrPriority(new BigDecimal(50));

			boolean isSenderAndReceiverDiffInv = false;
			boolean isAddDefBaglam = KSPConstants.BAGLAM_VAR.equals(TransferUtil.call_SECURITIES_GET_ADDITIONAL_DEF_SERVICE_FROM_OID(secTrans.getAddDefCodeOid()).getAsString("BAGLAM"));
			if (isAddDefBaglam) {
				isSenderAndReceiverDiffInv = TransferUtil.isInvestorOfTwoAccountsDifferent(spin.getAsString(TransferConstants.KT_SECURITY_SENDER_MEMBER_ID),
				        sdrMbrAccNo, spin.getAsString(TransferConstants.KT_SECURITY_RECEIVER_MEMBER_ID), rcvMbrAccNo);
			}

			boolean sendIssuerConfirm = isAddDefBaglam && isSenderAndReceiverDiffInv;

			secTrans.setOpStat(sendIssuerConfirm ? KSPConstants.ORDER_STATUE_ISSUER_CONFIRM : KSPConstants.ORDER_STATUE_COMPLETED);
			secTrans.setMsgIdOid(msgIdOid);
			secTrans.setOrderType(KSPConstants.ORDER_TYPE_NEW_ENTER);
			secTrans.setPartialCompleted(KSPConstants.ORDER_IS_NOT_PARTIAL_COMPLETED);
			secTrans.setImmediateTransfer(KSPConstants.TRANSFER_IS_IMMEDIATE);
			secTrans.setConfirmMsgIdOid(msgIdOid);
			session.save(secTrans);

			if (spin.existsKey(TransferConstants.KT_PURCHASING_DATE) ||
			        spin.existsKey(TransferConstants.KT_PURCHASING_COST) ||
			        spin.existsKey(TransferConstants.KT_TAX_RATE) ||
			        spin.existsKey(TransferConstants.KT_SENDER_INV_TAX_NO)) {

				// Kıymet transfer bilgilerinin tutulduğu nesne
				MsgOrderTaxInfos msgOrderTaxInfos = new MsgOrderTaxInfos();

				if (spin.existsAndNotBlank(TransferConstants.KT_PURCHASING_DATE))
					msgOrderTaxInfos.setPurchasingDate(spin.getAsString(TransferConstants.KT_PURCHASING_DATE));
				if (spin.existsAndNotBlank(TransferConstants.KT_PURCHASING_COST))
					msgOrderTaxInfos.setPurchasingCost(spin.get(TransferConstants.KT_PURCHASING_COST).toBigDecimal());
				if (spin.existsAndNotBlank(TransferConstants.KT_SENDER_INV_TAX_NO))
					msgOrderTaxInfos.setSenderInvsTaxNo(spin.getAsString(TransferConstants.KT_SENDER_INV_TAX_NO));
				if (spin.existsAndNotBlank(TransferConstants.KT_TAX_RATE))
					msgOrderTaxInfos.setTaxRate(spin.get(TransferConstants.KT_TAX_RATE).toBigDecimal());
				msgOrderTaxInfos.setMsgIdOid(msgIdOid);
				msgOrderTaxInfos.setMsgSeqNo(messageSequenceNumber);
				session.save(msgOrderTaxInfos);
			}

			String instId = TransferUtil.getTalimatID();
			SP createInstructionSP = new SP();
			createInstructionSP.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);
			createInstructionSP.put("MKK_INST_ID", instId);
			createInstructionSP.put("MKK_INST_SEQ_NO", "1");// new
			// BigDecimal(orderNo)
			createInstructionSP.put("MKK_INST_CODE_OID",
			        (TransferUtil.call_FIND_INSTRUCTION_CODE_OID_FROM_CODE(KSPConstants.KIYMET_TRANSFER_TALIMATI)).getAsString("MKK_INST_CODE_OID"));
			createInstructionSP.put("MKK_INST_STATUS", KSPConstants.ANLIK);
			createInstructionSP.put("MKK_INST_DATE", new MKKDateTime(true).toDateString());
			createInstructionSP.put("MKK_INST_TIME", new MKKDateTime(false).toTimeString());
			createInstructionSP.put("MKK_INST_ADD_DEF_CODE_OID", secTrans.getAddDefCodeOid());// secAddDefOid
			createInstructionSP.put("MKK_INST_ISINMIC_OID", secTrans.getIsinMicOid());// isinMicOid
			createInstructionSP.put("MKK_INST_AMOUNT", secTrans.getTransAmount());
			createInstructionSP.put("MKK_INST_REMAINDER", secTrans.getTransAmount());
			createInstructionSP.put("MKK_INST_START_DATE", transferDate.toString());// new
			// MKKDate().toString());
			createInstructionSP.put("MKK_INST_START_TIME", KSPConstants.DEFAULT_INST_START_TIME);
			createInstructionSP.put("MKK_INST_END_DATE", transferDate.toString());// new
			// MKKDate().toString());
			createInstructionSP.put("MKK_INST_END_TIME", KSPConstants.DEFAULT_INST_END_TIME);
			createInstructionSP.put("MKK_INST_PIECED", KSPConstants.TRANSFER_IS_NOT_PARTIAL_TRANSFER);
			createInstructionSP.put("MKK_INST_PRIORITY", TransferConstants.KT_DEFAULT_PRIORITY);
			createInstructionSP.put("MKK_INST_FROM_MEMBER_OID", secTrans.getSdrMbrIdOid());
			createInstructionSP.put("MKK_INST_TO_MEMBER_OID", secTrans.getRcvMbrIdOid());
			createInstructionSP.put("MKK_INST_FROM_ACC_OID", secTrans.getSdrInvAccNoOid());
			createInstructionSP.put("MKK_INST_TO_ACC_OID", secTrans.getRcvInvAccNoOid());
			createInstructionSP.put("MKK_INST_FROM_SUB_OID", secTrans.getSdrInvSubaccNoOid());// subAccSERB
			createInstructionSP.put("MKK_INST_TO_SUB_OID", secTrans.getRcvInvSubaccNoOid());// subAccSERB
			createInstructionSP.put("MKK_INST_CSD_PRIORITY", TransferConstants.KT_DEFAULT_CSD_PRIORITY);
			createInstructionSP.put("MKK_INST_MSG_SEQ_NO", secTrans.getMsgSeqNo());
			createInstructionSP.put("MKK_INST_MSG_ID_OID", msgIdOid);

			if (sendIssuerConfirm) {
				String ktblkOid = TransferUtil.call_FIND_INSTRUCTION_CODE_OID_FROM_CODE(KSPConstants.TRANSFER_EDILECEK_KIYMETLER_HESABINA_AKTARIM)
				        .getAsString("MKK_INST_CODE_OID");
				String tekaOid = TransferUtil.call_GET_SUBACCOUNT_SERVICE_BY_CODE(KSPConstants.TRANSFER_EDILECEK_KIYMETLER).getAsString("subAccOid");
				createInstructionSP.put("MKK_INST_CODE_OID", ktblkOid);
				createInstructionSP.put("MKK_INST_PIECED", secTrans.getParcaliBlokaj());
				createInstructionSP.put("MKK_INST_TO_MEMBER_OID", secTrans.getSdrMbrIdOid());
				createInstructionSP.put("MKK_INST_TO_ACC_OID", secTrans.getSdrInvAccNoOid());
				createInstructionSP.put("MKK_INST_TO_SUB_OID", tekaOid);
			}

			ServiceExecuter.execute(createInstructionSP);
			session.flush();

			TransferUtil.call_NOTIFICATION(spin,
			        spin.getAsString("ORDER_INDEX"),
			        ErrorConstants._0000_errorCode, KSPConstants.NOTIFY_SUCCESS_MESSAGE);

		}
		catch (Exception e) {
			TransferUtil.call_NOTIFICATION(spin,
			        spin.getAsString("ORDER_INDEX"),
					new KSPException(e).getCode(),
					new KSPException(e).getMessage());
			ExceptionHandler.throwException(e);
		}

		return null;
	}

	// TRANSFER VALIDATOR
	private SP validateTransfer(SP spin) throws KSPException {

		boolean isError = TransferUtil.checkKSPErrorForYTM(spin.getAsString(TransferConstants.KT_SECURITY_SENDER_MEMBER), spin.getAsString(TransferConstants.KT_SECURITY_RECEIVER_MEMBER_ID), spin.getAsString(TransferConstants.KT_SECURITY_SENDER_INVESTOR_ACCOUNT_NUMBER), spin.getAsStringNotFound(TransferConstants.KT_SECURITY_RECEIVER_INVESTOR_ACCOUNT_NO), spin.getAsString(TransferConstants.KT_TRANSFER_REASON), false, null);
		String userType = spin.getAsString(TransferConstants.MESSAGE_SENDER_USER_TYPE);

		if (spin.existsKey(TransferConstants.KT_CORRECTION_MSG_ID)) {
			if (spin.get(TransferConstants.KT_CORRECTION_MSG_ID) == null
					|| spin.get(TransferConstants.KT_CORRECTION_MSG_ID).toString().equals("")) {
				throw new KSPException(ErrorConstants.M036_errorCode, " Düzeltilecek mesajın ID'si tanımlanmamış.");
			}

			if (spin.get(TransferConstants.KT_CORRECTION_ORDER_NO) == null
					|| spin.get(TransferConstants.KT_CORRECTION_ORDER_NO).toString().equals("")) {
				throw new KSPException(ErrorConstants.M036_errorCode, " Düzeltilecek mesajın order no'su tanımlanmamış.");
			}
		}

		if (("Y".equals(spin.getAsString(TransferConstants.KT_TRANSFER_PARTIAL_TRANSFER).toString()) || "1".equals(spin.getAsString(TransferConstants.KT_TRANSFER_PARTIAL_TRANSFER).toString()))
				&& spin.getAsString(TransferConstants.KT_SECURITY_ADD_DEF_CODE).toString().length() > 1
				&& TransferConstants.EK_TANIM_BAGLAM.equals(spin.getAsString(TransferConstants.KT_SECURITY_ADD_DEF_CODE).toString().substring(1, 2))) {
			throw new KSPException(ErrorConstants.KT150_errorCode, "");
		}

		// Transfer tipi valid ve dolu mu?
		else if (spin.get(TransferConstants.MESSAGE_TYPE_CODE) == null
				|| spin.get(TransferConstants.MESSAGE_TYPE_CODE).toString().equals("")) {
			throw new KSPException(ErrorConstants.M056_errorCode, "Mesaj tipi tanımsız.");
		}

		// Transfer tipi valid ve dolu mu?
		else if (spin.get(TransferConstants.KT_TRANSFER_TYPE) == null
				|| spin.get(TransferConstants.KT_TRANSFER_TYPE).toString().equals("")) {
			throw new KSPException(ErrorConstants.KT67_errorCode, "Transfer tipi bilgisi dolu olmalıdır.");
		}

		else if (!(spin.get(TransferConstants.KT_TRANSFER_TYPE).toString().equals(KSPConstants.TRANSFER_TYPE_COUNTER_PARTY_APPROVED)
				|| spin.get(TransferConstants.KT_TRANSFER_TYPE).toString().equals(KSPConstants.TRANSFER_TYPE_DIRECT)
				|| spin.get(TransferConstants.KT_TRANSFER_TYPE).toString().equals(KSPConstants.TRANSFER_TYPE_MIX))) {
			throw new KSPException(ErrorConstants.KT68_errorCode,
					"Transfer tipi sistemde tanımlı olan Doğrudan, Karşı Üye Onaylı veya Karma tiplerinden biri olmalıdır.");
		}

		// Transfer tarihi valid ve dolu mu?
		else if (spin.get(TransferConstants.KT_TRANSFER_DATE) == null
				|| spin.get(TransferConstants.KT_TRANSFER_DATE).toString().equals("")) {
			throw new KSPException(ErrorConstants.KT69_errorCode, "Transfer tarihi bilgisi dolu olmalıdır.");
		}

		// Valör tarihi valid ve dolu mu?
		else if (spin.get(TransferConstants.KT_VALOR_DATE) == null
				|| spin.get(TransferConstants.KT_VALOR_DATE).toString().equals("")) {
			throw new KSPException(ErrorConstants.KT70_errorCode, "Valör tarihi bilgisi dolu olmalıdır.");
		}

		// Gönderen üye dolu mu?
		else if (spin.get(TransferConstants.KT_SECURITY_SENDER_MEMBER) == null
				|| spin.get(TransferConstants.KT_SECURITY_SENDER_MEMBER).toString().equals("")) {
			throw new KSPException(ErrorConstants.KT71_errorCode, "Gönderen üye bilgisi dolu olmalıdır.");
		}

		// Gönderen hesap dolu mu?
		else if (spin.get(TransferConstants.KT_SECURITY_SENDER_INVESTOR_ACCOUNT_NUMBER) == null
				|| spin.get(TransferConstants.KT_SECURITY_SENDER_INVESTOR_ACCOUNT_NUMBER).toString().equals("")) {
			throw new KSPException(ErrorConstants.KT72_errorCode, "Gönderen hesap bilgisi dolu olmalıdır.");
		}

		// Gönderen alt hesap dolu mu?
		else if (spin.get(TransferConstants.KT_SECURITY_SENDER_INVESTOR_SUB_ACCOUNT_NUMBER) == null
				|| spin.get(TransferConstants.KT_SECURITY_SENDER_INVESTOR_SUB_ACCOUNT_NUMBER).toString().equals("")) {
			throw new KSPException(ErrorConstants.Y009_errorCode, "Gönderen alt hesap bilgisi dolu olmalıdır.");
		}

		// Alıcı üye dolu mu?
		else if (spin.get(TransferConstants.KT_SECURITY_RECEIVER_MEMBER_ID) == null ||
				spin.getAsString(TransferConstants.KT_SECURITY_RECEIVER_MEMBER_ID).equals("")) {
			throw new KSPException(ErrorConstants.KT74_errorCode, "Alan üye bilgisi dolu olmalıdır.");
		}

		// Transfer nedeni dolu ve valid mi?
		else if (spin.get(TransferConstants.KT_TRANSFER_REASON) == null ||
				spin.getAsString(TransferConstants.KT_TRANSFER_REASON).equals("")) {
			throw new KSPException(ErrorConstants.KT75_errorCode, "Transfer nedeni dolu olmalıdır.");
		}

		// Bloke kodu dolu ve valid mi?
		else if (spin.get(TransferConstants.KT_TRANSFER_BLOCKAGE_CODE) == null ||
				spin.getAsString(TransferConstants.KT_TRANSFER_BLOCKAGE_CODE).equals("")) {
			throw new KSPException(ErrorConstants.KT77_errorCode, "Bloke nedeni dolu olmalıdır.");
		}

		else if (!(spin.get(TransferConstants.KT_TRANSFER_BLOCKAGE_CODE).toString().equals(KSPConstants.TRANSFER_BLOCKAGE_CODE_ONLY_VALOR_DATE))) {
			throw new KSPException(ErrorConstants.KT57_errorCode, "Bloke nedeni 2 olmalıdır.");
		}

		// Transfer nedeni dolu ve valid mi?
		else if (spin.get(TransferConstants.KT_TRANSFER_EXPIRY_DATE) == null ||
				spin.getAsString(TransferConstants.KT_TRANSFER_EXPIRY_DATE).equals("")) {
			throw new KSPException(ErrorConstants.KT78_errorCode, "Geçerlilik tarihi dolu olmalıdır.");
		}

		// Parçalı blokaj tanımlı ve valid mi?
		else if (spin.get(TransferConstants.KT_TRANSFER_PARTIAL_BLOCKAGE) == null ||
				spin.getAsString(TransferConstants.KT_TRANSFER_PARTIAL_BLOCKAGE).equals("")) {
			throw new KSPException(ErrorConstants.KT79_errorCode, "Parçalı blokaj tanımlı olmalıdır.");
		}

		else if (!(spin.getAsString(TransferConstants.KT_TRANSFER_PARTIAL_BLOCKAGE).equals(KSPConstants.TRANSFER_IS_PARTIAL_BLOCKAGE)
				|| spin.get(TransferConstants.KT_TRANSFER_PARTIAL_BLOCKAGE).toString().equals(KSPConstants.TRANSFER_IS_NOT_PARTIAL_BLOCKAGE))) {
			throw new KSPException(ErrorConstants.KT79_errorCode, "Parçalı blokaj tanımlı olmalıdır.");
		}

		// İlk çalıştırma zamanı dolu mu?
		else if (spin.get(TransferConstants.KT_FIRST_EXECUTION_TIME) == null ||
				spin.getAsString(TransferConstants.KT_FIRST_EXECUTION_TIME).equals("")) {
			throw new KSPException(ErrorConstants.KT80_errorCode, "İlk çalıştırma zamanı dolu olmalıdır.");
		}

		// İlk çalıştırma zamanı dolu mu?
		else if (spin.get(TransferConstants.KT_LAST_EXECUTION_TIME) == null ||
				spin.getAsString(TransferConstants.KT_LAST_EXECUTION_TIME).equals("")) {
			throw new KSPException(ErrorConstants.KT81_errorCode, "Son çalıştırma zamanı dolu olmalıdır.");
		}

		// Parçalı TRANSFER tanımlı ve valid mi?
		else if (spin.get(TransferConstants.KT_TRANSFER_PARTIAL_TRANSFER) == null ||
		        spin.getAsString(TransferConstants.KT_TRANSFER_PARTIAL_TRANSFER).equals("")) {
			throw new KSPException(ErrorConstants.KT82_errorCode, "Parçalı transfer tanımlı olmalıdır.");
		}

		else if (!(spin.getAsString(TransferConstants.KT_TRANSFER_PARTIAL_TRANSFER).equals(KSPConstants.TRANSFER_IS_PARTIAL_TRANSFER)
				|| spin.getAsString(TransferConstants.KT_TRANSFER_PARTIAL_TRANSFER).equals(KSPConstants.TRANSFER_IS_NOT_PARTIAL_TRANSFER))) {
			throw new KSPException(ErrorConstants.KT83_errorCode, "Parçalı transfer sistemde tanımlı değerlerden biri olmalıdır.");
		}

		// Öncelik tanımlı mı?
		else if (spin.get(TransferConstants.KT_PRIORITY) == null ||
				spin.getAsString(TransferConstants.KT_PRIORITY).equals("")) {
			throw new KSPException(ErrorConstants.KT86_errorCode, "Üye önceliği bilgisi tanımlı olmalıdır.");
		}
		// öncelik 10-99 arasında mı
		else if (!(Integer.parseInt(spin.getAsString(TransferConstants.KT_PRIORITY)) <= 99 &&
				Integer.parseInt(spin.getAsString(TransferConstants.KT_PRIORITY)) >= 10)) {
			throw new KSPException(ErrorConstants.KT06_errorCode, "Üye önceliği bilgisi tanımlı olmalıdır.");
		}

		// Emir numarası tanımlı mı?
		else if (spin.get("ORDER_INDEX") == null ||
				spin.getAsString("ORDER_INDEX").equals("")) {
			throw new KSPException(ErrorConstants.KT87_errorCode, "Emir numarası tanımlı olmalıdır.");
		}

		// Emir numarası tanımlı mı?
		else if (spin.get(TransferConstants.KT_SECURITY_MIC_CODE) == null
				|| spin.get(TransferConstants.KT_SECURITY_MIC_CODE).toString().equals("")) {
			throw new KSPException(ErrorConstants.H001_errorCode, "MIC tanımlı olmalıdır.");
		}

		// Emir numarası tanımlı mı?
		else if (spin.get(TransferConstants.KT_SECURITY_ISIN_CODE) == null
				|| spin.get(TransferConstants.KT_SECURITY_ISIN_CODE).toString().equals("")) {
			throw new KSPException(ErrorConstants.H001_errorCode, "ISIN tanımlı olmalıdır.");
		}

		// Emir numarası tanımlı mı?
		else if (spin.get(TransferConstants.KT_SECURITY_ADD_DEF_CODE) == null
				|| spin.get(TransferConstants.KT_SECURITY_ADD_DEF_CODE).toString().equals("")) {
			throw new KSPException(ErrorConstants.H014_errorCode, "Ek Tanım tanımlı olmalıdır.");
		}

		// Transfer miktarı tanımlı mı?
		else if (spin.get(TransferConstants.KT_TRANSFER_AMOUNT) == null
				|| spin.get(TransferConstants.KT_TRANSFER_AMOUNT).toString().equals("")) {
			throw new KSPException(ErrorConstants.KT88_errorCode, "Transfer miktarı tanımlı olmalıdır.");
		}

		// eğer transfer tipi doğrudan,mix veya karşı üye onaylı ise aşağıdaki bilgiler bulunmalıdır..
		else if (spin.get(TransferConstants.KT_TRANSFER_TYPE).toString().equals(KSPConstants.TRANSFER_TYPE_COUNTER_PARTY_APPROVED)
				|| spin.get(TransferConstants.KT_TRANSFER_TYPE).toString().equals(KSPConstants.TRANSFER_TYPE_DIRECT)
				|| spin.get(TransferConstants.KT_TRANSFER_TYPE).toString().equals(KSPConstants.TRANSFER_TYPE_MIX)) {
			// Alan hesap dolu mu?
			if (spin.get(TransferConstants.KT_SECURITY_RECEIVER_INVESTOR_ACCOUNT_NO) == null
					|| spin.get(TransferConstants.KT_SECURITY_RECEIVER_INVESTOR_ACCOUNT_NO).toString().equals("")) {
				throw new KSPException(ErrorConstants.KT89_errorCode, "Alan hesap bilgisi dolu olmalıdır.");
			}

			// Alan alt hesap dolu mu?
			if (spin.get(TransferConstants.KT_SECURITY_RECEIVER_INVESTOR_SUB_ACCOUNT_NO) == null
					|| spin.get(TransferConstants.KT_SECURITY_RECEIVER_INVESTOR_SUB_ACCOUNT_NO).toString().equals("")) {
				throw new KSPException(ErrorConstants.KT90_errorCode, "Alan alt hesap bilgisi dolu olmalıdır.");
			}
		}
		
		// Transfer nedeni ile gönderen/alan alt hesap bilgisi uyumlu mu?
		transferReasonCodeRelationControl(spin.getAsString(TransferConstants.KT_SECURITY_SENDER_INVESTOR_SUB_ACCOUNT_NUMBER),
		                                  spin.getAsStringNotFound(TransferConstants.KT_SECURITY_RECEIVER_INVESTOR_SUB_ACCOUNT_NO),
		                                  spin.getAsString(TransferConstants.KT_TRANSFER_REASON));

		if (spin.get(TransferConstants.KT_TRANSFER_TYPE).toString().equals(KSPConstants.TRANSFER_TYPE_MIX)
		        && !(spin.getAsString(TransferConstants.KT_SECURITY_SENDER_MEMBER).equals(KSPConstants.TAKASBANK_CODE)
		                || spin.getAsString(TransferConstants.KT_SECURITY_RECEIVER_MEMBER_ID).equals(KSPConstants.TAKASBANK_CODE))) {

			throw new KSPException(ErrorConstants.KT135_errorCode, "Karma işlem tipi sadece Takasbank için kullanılabilir.");
		}

		if (spin.existsAndNotEmpty(TransferConstants.KT_SECURITY_RECEIVER_INVESTOR_SUB_ACCOUNT_NO)
				&& spin.existsAndNotEmpty(TransferConstants.KT_SECURITY_SENDER_INVESTOR_SUB_ACCOUNT_NUMBER))
			if ("TAVB".equals(spin.get(TransferConstants.KT_SECURITY_RECEIVER_INVESTOR_SUB_ACCOUNT_NO).toString())
					&& "SERB".equals(spin.getAsString(TransferConstants.KT_SECURITY_SENDER_INVESTOR_SUB_ACCOUNT_NUMBER))
					&& !(KSPConstants.TRANSFER_REASON_TAV.equals(spin.getAsString(TransferConstants.KT_TRANSFER_REASON))))
				throw new KSPException(ErrorConstants.TM905_errorCode,
						"Gönderen AltHesap SERB, alan AltHesap TAVB ise Transfer nedeni 'BİST İşlemleri' olmalıdır.");

		// geçerlilik tarihi geçerli bir tarih mi
		new MKKDateTime(spin.getAsString(TransferConstants.KT_TRANSFER_EXPIRY_DATE));
		// transfer tarihi geçerli bir tarih mi
		new MKKDateTime(spin.getAsString(TransferConstants.KT_TRANSFER_DATE));
		// valör tarihi geçerli bir tarih mi
		new MKKDateTime(spin.getAsString(TransferConstants.KT_VALOR_DATE));
		// ilk gerçekleşme zamanı geçerli bir zaman mı
		new MKKDateTime(spin.getAsString(TransferConstants.KT_FIRST_EXECUTION_TIME));
		// son gerçekleşme zamanı geçerli bir zaman mı
		new MKKDateTime(spin.getAsString(TransferConstants.KT_LAST_EXECUTION_TIME));
		// alış tarihi geçerli bir tarih mi

		if(StringUtils.equals(KSPConstants.YTM_MEMBER_CODE, spin.getAsStringNotFound(TransferConstants.KT_SECURITY_RECEIVER_MEMBER_ID)) || 
				StringUtils.equals(KSPConstants.YTM_MEMBER_CODE, spin.getAsStringNotFound(TransferConstants.KT_SECURITY_SENDER_MEMBER))) {
			if (MKKDateTimeUtil.isAfterDate(new MKKDateTime(spin.getAsString(TransferConstants.KT_VALOR_DATE)), new MKKDateTime(true)))
				throw new KSPException(ErrorConstants.KT301_errorCode, "Gönderen veya Alan üye YTM ise güncel tarih girilmelidir.");
			
			if (spin.getAsString(TransferConstants.KT_TRANSFER_PARTIAL_TRANSFER).equals(KSPConstants.TRANSFER_IS_PARTIAL_TRANSFER))
				throw new KSPException(ErrorConstants.KT302_errorCode, "Gönderen veya Alan Üye YTM ise Parçalı transfer işlemi yapılamaz.");
		}

		if (spin.existsKey(TransferConstants.KT_PURCHASING_DATE)) {
			if (spin.getAsString(TransferConstants.KT_PURCHASING_DATE) != null
					&& !(spin.getAsString(TransferConstants.KT_PURCHASING_DATE).equals(""))) {
				MKKDateTime purchaseDate = new MKKDateTime(spin.getAsString(TransferConstants.KT_PURCHASING_DATE));
				if (MKKDateTimeUtil.isAfterDate(purchaseDate, new MKKDateTime(true)))
					throw new KSPException(ErrorConstants.KT140_errorCode, "Alış Tarihi güncel tarihten büyük olmamalıdır");
			}
		}

		if (!(spin.getAsString(TransferConstants.KT_IMMEDIATE_TRANSFER).equals(KSPConstants.TRANSFER_IS_IMMEDIATE)
				|| spin.getAsString(TransferConstants.KT_IMMEDIATE_TRANSFER).equals(KSPConstants.TRANSFER_IS_NOT_IMMEDIATE)))
			throw new KSPException(ErrorConstants.KT102_errorCode, "");

		if (!(spin.getAsString(TransferConstants.KT_TRANSFER_PARTIAL_TRANSFER).equals(KSPConstants.TRANSFER_IS_NOT_PARTIAL_TRANSFER)
				|| spin.getAsString(TransferConstants.KT_TRANSFER_PARTIAL_TRANSFER).equals(KSPConstants.TRANSFER_IS_PARTIAL_TRANSFER)))
			throw new KSPException(ErrorConstants.KT103_errorCode, "");

		if (new BigDecimal(spin.getAsString(TransferConstants.KT_TRANSFER_AMOUNT)).compareTo(new BigDecimal(0)) < 0)
			throw new KSPException(ErrorConstants.KT114_errorCode, "");

		if (StringUtils.equals(spin.getAsString(TransferConstants.KT_SECURITY_RECEIVER_MEMBER_ID), KSPConstants.TAKASBANK_CODE)
		        && StringUtils.equals(TransferUtil.getSecClassCodeByIsin(spin.getAsString(TransferConstants.KT_SECURITY_ISIN_CODE)), KSPConstants.DIBS))
			throw new KSPException(ErrorConstants.KT134_errorCode, "");

		if (spin.existsKey(TransferConstants.KT_SENDER_INV_TAX_NO)) {
			if (!spin.getAsString(TransferConstants.KT_SENDER_INV_TAX_NO).equals("")
					&& spin.getAsString(TransferConstants.KT_SENDER_INV_TAX_NO).length() != 10
					&& spin.getAsString(TransferConstants.KT_SENDER_INV_TAX_NO).length() != 11) {
				throw new KSPException(ErrorConstants.KT105_errorCode, "");
			}
		}

		if (spin.existsKey(TransferConstants.KT_PURCHASING_COST)) {
			if (!spin.getAsString(TransferConstants.KT_PURCHASING_COST).equals("")) {
				if (new BigDecimal(spin.getAsString(TransferConstants.KT_PURCHASING_COST)).compareTo(new BigDecimal(0)) < 0)
					throw new KSPException(ErrorConstants.KT111_errorCode, "");
			}
		}
		if (spin.existsKey(TransferConstants.KT_TAX_RATE)) {
			if (!spin.getAsString(TransferConstants.KT_TAX_RATE).equals("")) {
				try {
					new BigDecimal(spin.getAsString(TransferConstants.KT_TAX_RATE));
				}
				catch (Exception e) {
					throw new KSPException(ErrorConstants.KT109_errorCode, "");
				}
				if (new BigDecimal(spin.getAsString(TransferConstants.KT_TAX_RATE)).compareTo(new BigDecimal(0)) < 0)
					throw new KSPException(ErrorConstants.KT112_errorCode, "");
				if (new BigDecimal(spin.getAsString(TransferConstants.KT_TAX_RATE)).compareTo(new BigDecimal(100)) == 1)
					throw new KSPException(ErrorConstants.KT113_errorCode, "");
			}
		}

		String secTransOid = "";

		// UPDATE mesajları için
		if (spin.existsKey(TransferConstants.KT_CORRECTION_MSG_ID) && spin.existsKey(TransferConstants.KT_CORRECTION_ORDER_NO)) {
			String correctionMsgId = spin.getAsString(TransferConstants.KT_CORRECTION_MSG_ID);
			BigDecimal correctionMsgOrderNo = new BigDecimal(spin.getAsString(TransferConstants.KT_CORRECTION_ORDER_NO));

			SecTransEntry secTrans = TransferUtil.getTransferInformation(correctionMsgId, correctionMsgOrderNo.intValue());
			if (secTrans == null)
				throw new KSPException(ErrorConstants.M036_errorCode, " İlgili emir sistemde tanımlı değil.");
			else if (!secTrans.getOpStat().equals(KSPConstants.ORDER_STATUE_SEND_TO_UPDATE_WHEN_CONFIRMATION))
				throw new KSPException(ErrorConstants.M036_errorCode, " İlgili emir sistemde düzeltme kodul ile tanımlı değil.");

			secTransOid = secTrans.getObjid();
		}
					
		if (spin.getAsString(TransferConstants.KT_SECURITY_SENDER_MEMBER).equals(spin.getAsString(TransferConstants.KT_SECURITY_RECEIVER_MEMBER_ID))
		        && spin.get(TransferConstants.KT_SECURITY_RECEIVER_INVESTOR_ACCOUNT_NO) != null // alici hesap dolu
		        && spin.get(TransferConstants.KT_SECURITY_RECEIVER_INVESTOR_ACCOUNT_NO).toString()
						.equals(spin.get(TransferConstants.KT_SECURITY_SENDER_INVESTOR_ACCOUNT_NUMBER).toString())
		        && spin.get(TransferConstants.KT_SECURITY_RECEIVER_INVESTOR_SUB_ACCOUNT_NO) != null // alici alt hesap dolu
		        && spin.get(TransferConstants.KT_SECURITY_RECEIVER_INVESTOR_SUB_ACCOUNT_NO).toString()
						.equals(spin.get(TransferConstants.KT_SECURITY_SENDER_INVESTOR_SUB_ACCOUNT_NUMBER).toString())) {

			throw new KSPException(ErrorConstants.KT141_errorCode, "Gönderen hesap ile Alan hesap Aynı ise Gönderen Alt Hesap, Alan Alt Hesaptan farklı olmalıdır.");
		}

		if ((!TransferUtil.isIdentifyAccount(spin.getAsString("SENDER_INVESTOR_ACC_NO"), new MemberModel().findByMbrId(spin.getAsString("SENDER_MEMBER")).getObjid())
				&& "11".equals(spin.getAsString(TransferConstants.KT_TRANSFER_REASON))
				&& "".equals(spin.getAsString(TransferConstants.KT_SECURITY_RECEIVER_INVESTOR_REGISTRATION_NUMBER)))
				|| (TransferUtil.hasAccountBannedInvestor(spin.getAsString("SENDER_MEMBER"), spin.getAsString("SENDER_INVESTOR_ACC_NO")))
						&& "".equals(spin.getAsString(TransferConstants.KT_SECURITY_RECEIVER_INVESTOR_REGISTRATION_NUMBER)))
			if (isError)
				throw new KSPException(ErrorConstants.KT151_errorCode, "Kimliksiz hesaptan gerçekleştirilen transfer işlemlerinde alan sicil bilgisi iletilmesi zorunludur");

		// transfer için gereken bilgiler alınır.
		MKKDateTime dogLastExecutionTime = new MKKDateTime(CacheUtil.getGeneralParamByKeyCode(TransferConstants.DIRECT_TRANS_LAST_EXECUTION_TIME).getKeyValue());
		MKKDateTime transferDate = new MKKDateTime(spin.getAsString(TransferConstants.KT_TRANSFER_DATE));
		MKKDateTime valorDate = new MKKDateTime(spin.getAsString(TransferConstants.KT_VALOR_DATE));
		MKKDateTime expiryDate = new MKKDateTime(spin.getAsString(TransferConstants.KT_TRANSFER_EXPIRY_DATE));
		MKKDateTime earliestExecutionTime = new MKKDateTime(spin.getAsString(TransferConstants.KT_FIRST_EXECUTION_TIME));
		MKKDateTime latestExecutionTime = new MKKDateTime(spin.getAsString(TransferConstants.KT_LAST_EXECUTION_TIME));

		String orderProcessType = spin.getAsString(TransferConstants.KT_TRANSFER_TYPE);
		String senderMemberCode = spin.getAsString(TransferConstants.KT_SECURITY_SENDER_MEMBER);
		String receiverMemberCode = spin.getAsString(TransferConstants.KT_SECURITY_RECEIVER_MEMBER_ID);

		String senderInvestorAccNo = spin.getAsString(TransferConstants.KT_SECURITY_SENDER_INVESTOR_ACCOUNT_NUMBER);
		String senderInvestorSubAccNo = spin.getAsString(TransferConstants.KT_SECURITY_SENDER_INVESTOR_SUB_ACCOUNT_NUMBER);
		String mic = spin.getAsString(TransferConstants.KT_SECURITY_MIC_CODE);
		String isin = spin.getAsString(TransferConstants.KT_SECURITY_ISIN_CODE);
		BigDecimal transferAmount = new BigDecimal(spin.getAsString(TransferConstants.KT_TRANSFER_AMOUNT));
		String transferReason = spin.getAsString(TransferConstants.KT_TRANSFER_REASON);
		String transferIsPartialBlockage = spin.getAsString(TransferConstants.KT_TRANSFER_PARTIAL_BLOCKAGE);
		String transferIsPartial = spin.getAsString(TransferConstants.KT_TRANSFER_PARTIAL_TRANSFER);
		String transferIsImmediate = spin.getAsString(TransferConstants.KT_IMMEDIATE_TRANSFER);
		String mixNameStrategy = "";
		String mixType = "";

		// gelir vergisi değişkenleri
		String purchasingDate = null;
		BigDecimal purchasingCost = null;
		BigDecimal taxRate = null;
		String sdrInvsTaxNo = null;

		if (spin.existsAndNotBlank(TransferConstants.KT_PURCHASING_DATE))
			purchasingDate = spin.getAsString(TransferConstants.KT_PURCHASING_DATE);

		if (spin.existsAndNotBlank(TransferConstants.KT_PURCHASING_COST))
			purchasingCost = new BigDecimal(spin.getAsString(TransferConstants.KT_PURCHASING_COST));

		if (spin.existsAndNotBlank(TransferConstants.KT_TAX_RATE))
			taxRate = new BigDecimal(spin.getAsString(TransferConstants.KT_TAX_RATE));

		if (spin.existsAndNotBlank(TransferConstants.KT_SENDER_INV_TAX_NO))
			sdrInvsTaxNo = spin.getAsString(TransferConstants.KT_SENDER_INV_TAX_NO);

		// alan yatırımcıya ilişkin opsiyonel olabilecek bilgiler...
		String receiverInvestorAccNo = null;
		String receiverInvestorSubAccNo = "";
		String receiverInvestorName = null;
		String receiverInvestorSurname = null;
		String receiverTitle = null;
		BigDecimal receiverInvestorRegRecordNumber = new BigDecimal(-1);

		// transfer tipi KUO,DOGRUDAN ya da KARMA ise
		if (orderProcessType.equals(KSPConstants.TRANSFER_TYPE_COUNTER_PARTY_APPROVED)
		        || orderProcessType.equals(KSPConstants.TRANSFER_TYPE_DIRECT)
		        || orderProcessType.equals(KSPConstants.TRANSFER_TYPE_MIX)) {
			receiverInvestorAccNo = spin.get(TransferConstants.KT_SECURITY_RECEIVER_INVESTOR_ACCOUNT_NO).toString();
			if (receiverInvestorAccNo.equals(KSPConstants.HESAP_AKYTLHES))
				throw new KSPException(ErrorConstants.KT116_errorCode, "");

			receiverInvestorSubAccNo = spin.get(TransferConstants.KT_SECURITY_RECEIVER_INVESTOR_SUB_ACCOUNT_NO).toString();

			// eğer transfer tipi KARMA ise
			if (!(orderProcessType.equals(KSPConstants.TRANSFER_TYPE_MIX))) {
				if (spin.existsKey(TransferConstants.KT_SECURITY_RECEIVER_INVESTOR_NAME)) {
					receiverInvestorName = spin.get(TransferConstants.KT_SECURITY_RECEIVER_INVESTOR_NAME).toString();
				}
				if (spin.existsKey(TransferConstants.KT_SECURITY_RECEIVER_INVESTOR_SURNAME)) {
					receiverInvestorSurname = spin.get(TransferConstants.KT_SECURITY_RECEIVER_INVESTOR_SURNAME).toString();
				}
				if (spin.existsKey(TransferConstants.KT_SECURITY_RECEIVER_INVESTOR_TITLE)) {
					receiverTitle = spin.get(TransferConstants.KT_SECURITY_RECEIVER_INVESTOR_TITLE).toString();
				}
				if (spin.existsAndNotBlank(TransferConstants.KT_SECURITY_RECEIVER_INVESTOR_REGISTRATION_NUMBER))
					receiverInvestorRegRecordNumber = getReceiverRegistryNo(spin.getAsString(TransferConstants.KT_SECURITY_RECEIVER_INVESTOR_REGISTRATION_NUMBER));
			}
			else {
				if (spin.existsKey(TransferConstants.KT_SECURITY_RECEIVER_INVESTOR_NAME)) {
					if (!(spin.get(TransferConstants.KT_SECURITY_RECEIVER_INVESTOR_NAME) == null)) {
						receiverInvestorName = spin.get(TransferConstants.KT_SECURITY_RECEIVER_INVESTOR_NAME).toString();
					}
				}

				if (spin.existsKey(TransferConstants.KT_SECURITY_RECEIVER_INVESTOR_SURNAME)) {
					if (!(spin.get(TransferConstants.KT_SECURITY_RECEIVER_INVESTOR_SURNAME) == null)) {
						receiverInvestorSurname = spin.get(TransferConstants.KT_SECURITY_RECEIVER_INVESTOR_SURNAME).toString();
					}
				}

				if (spin.existsKey(TransferConstants.KT_SECURITY_RECEIVER_INVESTOR_TITLE)) {
					if (!(spin.get(TransferConstants.KT_SECURITY_RECEIVER_INVESTOR_TITLE) == null)) {
						receiverTitle = spin.get(TransferConstants.KT_SECURITY_RECEIVER_INVESTOR_TITLE).toString();
					}
				}

				if (spin.existsAndNotBlank(TransferConstants.KT_SECURITY_RECEIVER_INVESTOR_REGISTRATION_NUMBER))
					receiverInvestorRegRecordNumber = getReceiverRegistryNo(spin.getAsString(TransferConstants.KT_SECURITY_RECEIVER_INVESTOR_REGISTRATION_NUMBER));
			}
		}

		if ((receiverInvestorName != null && receiverInvestorName.indexOf("&") > -1) ||
		        (receiverInvestorSurname != null && receiverInvestorSurname.indexOf("&") > -1) ||
		        (receiverTitle != null && receiverTitle.indexOf("&") > -1))
			throw new KSPException(ErrorConstants.TM559_errorCode, "Ad, soyad, unvan bilgisi & karekteri içermemelidir");

		// Tarih ve Zaman Kontrolleri emir anlık ise
		if (transferIsImmediate.equals(KSPConstants.TRANSFER_IS_IMMEDIATE)) {
			// Transfer Tarihi güncel tarihe eşit olmalıdır. Hata kodu= “T028”
			if (!MKKDateTimeUtil.isEqualsDate(transferDate, new MKKDateTime(true))) {
				throw new KSPException(ErrorConstants.T028_errorCode,
				        "transfer tarihi:" + transferDate.toString() + " güncel tarihten farklıdır.");
			}
			// Transfer valör tarihi, transfer tarihine eşit veya büyük olmalıdır.Hata kodu= “T088”
			if (MKKDateTimeUtil.isBeforeDate(valorDate, transferDate)) {
				throw new KSPException(ErrorConstants.T088_errorCode, "Transfer valör tarihi, transfer tarihine eşit veya büyük olmalıdır");
			}
			// Transfer valör tarihi transfer tarihi olmalı transfer saati ise güncel saatten küçük eşit olmalıdır. Hata Kodu= “KT41”
			if (!MKKDateTimeUtil.isEqualsDate(valorDate, transferDate)) {
				throw new KSPException(ErrorConstants.KT41_errorCode, " ");
			}
			if (MKKDateTimeUtil.isAfterTime(earliestExecutionTime, new MKKDateTime(false))) {
				throw new KSPException(ErrorConstants.KT41_errorCode, "");
			}
			
			if(MKKDateTimeUtil.isAfterDate(valorDate, expiryDate))
				throw new KSPException(ErrorConstants.KT010_errorCode, "Valör başlangıç tarihi bitiş tarihinden küçük veya eşit olmalıdır.");
			
			if(MKKDateTimeUtil.isBeforeDate(valorDate,  new MKKDateTime(true)))
				throw new KSPException(ErrorConstants.KT011_errorCode, "Valör başlangıç tarihi güncel tarihten küçük olmamalıdır.");
			
			if (MKKDateTimeUtil.isBeforeTime(latestExecutionTime, new MKKDateTime(false))) {
				throw new KSPException(ErrorConstants.T005_errorCode, "");
			}
			// Anlık Emir = ‘E’ ise Parçalı Transfer =’E’ olamaz. Hata Kodu = “KT43”
			if (transferIsPartial.equals(KSPConstants.TRANSFER_IS_PARTIAL_TRANSFER)) {
				throw new KSPException(ErrorConstants.KT43_errorCode, "Anlık Emir = ‘E’ ise Parçalı Transfer =’E’ olamaz");
			}

			// Alış Tarihi güncel tarihten büyük olmamalıdır. Hata Kodu = "KT140"
			if (purchasingDate != null && purchasingDate.compareTo(new MKKDateTime(true).toDateString()) > 0) {
				throw new KSPException(ErrorConstants.KT140_errorCode, "Alış Tarihi güncel tarihten büyük olmamalıdır");
			}
		}
		// emir anlık değilse
		else if (transferIsImmediate.equals(KSPConstants.TRANSFER_IS_NOT_IMMEDIATE)) {
			if (!MKKDateTimeUtil.isEqualsDate(transferDate, new MKKDateTime(true))) {
				throw new KSPException(ErrorConstants.T028_errorCode,
				        "transfer tarihi:" + transferDate.toString() + " güncel tarihten farklıdır.");
			}

			if (MKKDateTimeUtil.isEqualsDate(expiryDate, valorDate) && MKKDateTimeUtil.isBeforeTime(latestExecutionTime, new MKKDateTime(false)))
				throw new KSPException(ErrorConstants.T005_errorCode, "");

			// Transfer valör tarihi, transfer tarihine eşit veya büyük olmalıdır.Hata kodu= “T029”
			if (MKKDateTimeUtil.isBeforeDate(valorDate, transferDate)) {
				throw new KSPException(ErrorConstants.T029_errorCode,
				        ", valör tarihi: " + valorDate.toString() + " transfer tarihinden:" + transferDate.toString() + " önce.");
			}
			
			if(MKKDateTimeUtil.isAfterDate(valorDate, expiryDate))
				throw new KSPException(ErrorConstants.KT010_errorCode, "Valör başlangıç tarihi bitiş tarihinden küçük veya eşit olmalıdır.");
			
			if(MKKDateTimeUtil.isBeforeDate(valorDate,  new MKKDateTime(true)))
				throw new KSPException(ErrorConstants.KT011_errorCode, "Valör başlangıç tarihi güncel tarihten küçük olmamalıdır.");

			// Geçerlilik tarihi + Son Gerçekleşme saati, transfer valör tarihi + En Erken Gerçekleşme saatinden büyük ya da eşit olmalıdır. Hata kodu= “F050”
			if (MKKDateTimeUtil.isBeforeTime(latestExecutionTime, earliestExecutionTime)) {
				throw new KSPException(ErrorConstants.F050_errorCode,
				        "Geçerlilik tarihi (" + expiryDate.toString() + ")+ Son Gerçekleşme saati (" + latestExecutionTime.toString()
				                + "), transfer valör tarihi (" + valorDate.toString() + ")+ En Erken Gerçekleşme saatinden ("
				                + earliestExecutionTime + ") önce.");
			}

			// Alış Tarihi güncel tarihten büyük olmamalıdır. Hata Kodu = "KT140"
			if (purchasingDate != null && purchasingDate.compareTo(new MKKDateTime(true).toDateString()) > 0) {
				throw new KSPException(ErrorConstants.KT140_errorCode, "Alış Tarihi güncel tarihten büyük olmamalıdır");
			}
		}

		// Kıymet ve ek tanım kontrolü yapılır:
		/**
		 * MIC + ISIN kontrolü yapılır. #input:ISIN,MIC,USER_TYPE,MSG_TYPE,MSG_FUNCTION output:ISIN_MIC_OID
		 */
		SP securitySP = new SP();
		SP securitySPout = null;
		securitySP.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_ISIN_MIC);
		securitySP.put("ISIN", isin);
		securitySP.put("MIC", mic);
		securitySP.put("USER_TYPE", spin.getAsString(TransferConstants.MESSAGE_SENDER_USER_TYPE));
		securitySP.put("MSG_TYPE", spin.getAsString(TransferConstants.MESSAGE_TYPE_CODE));
		securitySP.put("MSG_FUNCTION", spin.getAsString(TransferConstants.MESSAGE_PURPOSE));

		securitySPout = ServiceExecuter.execute(securitySP);
		securitySP.putAll(securitySPout);

		/**
		 * ACCOUNT_GET_MEMBER input : OID input : OID , MBR_TYPE_CODE input : MEMBER_ID input : MEMBER_ID MBR_TYPE_CODE input : MBR_TYPE_CODE output : MBR_OID, MBR_ID, MBR_OP_STAT,
		 * MBR_TYPE_CODE,MBR_CLASS_CODE
		 */
		SP senderMemberSP = new SP();
		SP senderMemberSPout = null;
		senderMemberSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
		senderMemberSP.put("MEMBER_ID", spin.getAsString(TransferConstants.KT_SECURITY_SENDER_MEMBER));

		senderMemberSPout = ServiceExecuter.execute(senderMemberSP);

		if (senderMemberSPout.isEmpty())
			throw new KSPException(ErrorConstants.U001_errorCode, "Gönderen üye MKK sisteminde tanımlı değil");

		senderMemberSP.putAll(senderMemberSPout);

		/**
		 * ACCOUNT_GET_MEMBER input : OID input : OID , MBR_TYPE_CODE input : MEMBER_ID input : MEMBER_ID MBR_TYPE_CODE input : MBR_TYPE_CODE output : MBR_OID, MBR_ID, MBR_OP_STAT,
		 * MBR_TYPE_CODE,MBR_CLASS_CODE
		 */
		SP receiverMemberSP = new SP();
		SP receiverMemberSPout = null;
		receiverMemberSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
		receiverMemberSP.put("MEMBER_ID", spin.getAsString(TransferConstants.KT_SECURITY_RECEIVER_MEMBER_ID));

		receiverMemberSPout = ServiceExecuter.execute(receiverMemberSP);
		if (receiverMemberSPout.isEmpty())
			throw new KSPException(ErrorConstants.U052_errorCode, "Alan üye MKK sisteminde tanımlı değil");

		receiverMemberSP.putAll(receiverMemberSPout);

		// Kullanıcı Limit kontrolü yapılır
		SP secSP = new SP();
		secSP.put("ISIN_MIC_OID", securitySP.getAsString("ISIN_MIC_OID"));
		secSP.setServiceName(MksServiceEnum.SECURITIES_GET_SEC_CLASS_CODE_OID_BY_ISIN_MIC_OID);
		secSP = ServiceExecuter.execute(secSP);

		// Kıymet Gönderen Üye Kodu kontrolleri yapılır.
		/**
		 * ACCOUNT_VALIDATE_MEMBER input : (MBR_OID veya MEMBER_ID) ve (USER_TYPE,MSG_TYPE, MSG_FUNCTION,SEND_OR_RECEIVE,MIC_CODE) output : MBR_OID Üye kontrol işlemleri
		 */
		SP senderMemberValidSP = new SP();
		senderMemberValidSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);
		senderMemberValidSP.put("MEMBER_ID", spin.getAsString(TransferConstants.KT_SECURITY_SENDER_MEMBER));
		senderMemberValidSP.put("USER_TYPE", spin.getAsString(TransferConstants.MESSAGE_SENDER_USER_TYPE));
		senderMemberValidSP.put("MSG_TYPE", spin.getAsString(TransferConstants.MESSAGE_TYPE_CODE));
		senderMemberValidSP.put("MSG_FUNCTION", spin.getAsString(TransferConstants.MESSAGE_PURPOSE));
		senderMemberValidSP.put("SEND_OR_RECEIVE", KSPConstants.SENDER);
		senderMemberValidSP.put("MIC_CODE", mic);

		ServiceExecuter.execute(senderMemberValidSP);

		// Kıymet Alan Üye Kodu kontrolleri yapılır.
		/**
		 * ACCOUNT_VALIDATE_MEMBER input : (MBR_OID veya MEMBER_ID) ve (USER_TYPE,MSG_TYPE, MSG_FUNCTION,SEND_OR_RECEIVE,MIC_CODE) output : MBR_OID Üye kontrol işlemleri
		 */
		SP receiverMemberValidSP = new SP();
		receiverMemberValidSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);
		receiverMemberValidSP.put("MEMBER_ID", spin.getAsString(TransferConstants.KT_SECURITY_SENDER_MEMBER));
		receiverMemberValidSP.put("USER_TYPE", spin.getAsString(TransferConstants.MESSAGE_SENDER_USER_TYPE));
		receiverMemberValidSP.put("MSG_TYPE", spin.getAsString(TransferConstants.MESSAGE_TYPE_CODE));
		receiverMemberValidSP.put("MSG_FUNCTION", spin.getAsString(TransferConstants.MESSAGE_PURPOSE));
		receiverMemberValidSP.put("SEND_OR_RECEIVE", KSPConstants.RECEIVER);
		receiverMemberValidSP.put("MIC_CODE", mic);

		ServiceExecuter.execute(receiverMemberValidSP);

		/** OR50 ABS kontrolu */
		String senderMemberOid = TransferUtil.call_ACCOUNT_GET_MEMBER(senderMemberCode, "").getAsString("MBR_OID");

		String fromCsdAccIdOid = TransferUtil.call_ACCOUNT_GET_MBRID_ACCNO(senderMemberCode, senderInvestorAccNo);
		String rcvCsdAccIdOid = "";
		SP isinSp = new SP();
		isinSp.put("ISIN", isin);
		isinSp.put("MIC", mic);
		isinSp.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
		String isinMicOid = ServiceExecuter.execute(isinSp).getAsString("ISIN_MIC_OID");
		String receiverInvAccNo = spin.existsKey(TransferConstants.KT_SECURITY_RECEIVER_INVESTOR_ACCOUNT_NO)
		        ? spin.getAsString(TransferConstants.KT_SECURITY_RECEIVER_INVESTOR_ACCOUNT_NO)
		        : "";

		if (!"".equals(receiverMemberCode) && !"".equals(receiverInvAccNo))
			rcvCsdAccIdOid = TransferUtil.call_ACCOUNT_GET_MBRID_ACCNO(receiverMemberCode, receiverInvAccNo);

		if (!fromCsdAccIdOid.equals(rcvCsdAccIdOid)) {
			SP controlSP = new SP();
			controlSP.setServiceName(MksServiceEnum.NOTIFICATION_CONTROL_OR50_FOR_ABS);
			controlSP.put("MSG_TYPE", spin.getAsString(TransferConstants.MESSAGE_TYPE_CODE));
			controlSP.put("USER_CODE", spin.getAsString(TransferConstants.MESSAGE_SENDER_USER));
			controlSP.put("FROM_MBR_ID_OID", senderMemberOid);
			controlSP.put("FROM_CSD_ACC_ID_OID", fromCsdAccIdOid);
			controlSP.put("ISIN_MIC_OID", isinMicOid);
			controlSP.put("TRANSFER_REASON", transferReason);
			if (StringUtils.isNotBlank(rcvCsdAccIdOid)) {
				String rcvMbrIdOid = TransferUtil.call_ACCOUNT_GET_MEMBER(receiverMemberCode, "").getAsString("MBR_OID");
				controlSP.put("TO_MBR_ID_OID", rcvMbrIdOid);
				controlSP.put("TO_CSD_ACC_ID_OID", rcvCsdAccIdOid);
			}

			ServiceExecuter.execute(controlSP);
		}

		SP spSecClass = TransferUtil.call_SECURITIES_GET_SEC_CLASS_CODE_OID_BY_ISIN_MIC_OID(isinMicOid);

		if (spSecClass.getAsString("SEC_CLASS_CODE").equals(KSPConstants.SECURITY_CLASS_CODE_EUS)) {

			try {
				Session session = HibernateUtil.getSession();

				Account account = session.get(Account.class, rcvCsdAccIdOid);
				if (account == null)
					throw new KSPException(ErrorConstants.Y179_errorCode, "Alan yatırımcı hesap numarası üye koduna ait olmalıdır.");

				MbrUser senderUser = new MbrUserModel().findMbrUserByMbrUsercode(spin.getAsString(TransferConstants.MESSAGE_SENDER_USER));

				boolean isTranferFromTttehToUpthemesAccount = senderInvestorAccNo.equals("TTTEH") && receiverInvestorAccNo.equals("UPTEMHES"); // Bknz: TTD-370
				boolean isTranferFromUpthemesAccount        = senderInvestorAccNo.equals("UPTEMHES") && senderMemberCode.equals(receiverMemberCode); //  Bknz: TTD-367
				
				if (StringUtils.equals(account.getAccountClass().getAccClass(), KSPConstants.LISANSLI_DEPO_HAVUZ_HESABI) &&
				        senderUser.getMbrUserType().getUserMbrType().equals(KSPConstants.MKK_KULLANICISI)) {

					String rcvMemberIdOid = TransferUtil.call_ACCOUNT_GET_MEMBER(spin.getAsString("RCV_MEMBER_ID"), "").getAsString("MBR_OID");

					SP isinDetailSP = new SP();
					isinDetailSP.setServiceName(MksServiceEnum.ELUS_GET_ISIN_LAST_DEPOSIT_DATE);
					isinDetailSP.put("ISIN", isin);
					isinDetailSP.put("MBR_ID_OID", rcvMemberIdOid);

					SP isinDetail = ServiceExecuter.execute(isinDetailSP);

					if (!isinDetail.existsKey("LAST_DEPOSIT_DATE"))
						throw new KSPException(ErrorConstants.KT215_errorCode, " Alan hesap sınıfı=LDH ise ve kıymet alan üyeye ait olmalıdır.");

					MKKDateTime today = new MKKDateTime(true);
					MKKDateTime lastDepositDate = new MKKDateTime(isinDetail.getAsString("LAST_DEPOSIT_DATE"));
					if (!(MKKDateTimeUtil.isBeforeDate(lastDepositDate, today)))
						throw new KSPException(ErrorConstants.KT152_errorCode, "Son depolama tarihi geçmiş olmalıdır.");
				}
				else if (!isTranferFromTttehToUpthemesAccount && !isTranferFromUpthemesAccount && !senderInvestorAccNo.equals("UPHATAP") && !KSPConstants.MKK_KULLANICISI.equals(userType)) { // Bknz: MKS2-6879
					SP spToInv = TransferUtil.call_ACCOUNT_GET_INVESTOR_BY_ACC_OID(rcvCsdAccIdOid);
					SP spFromInv = TransferUtil.call_ACCOUNT_GET_INVESTOR_BY_ACC_OID(fromCsdAccIdOid);
					if (spFromInv.getSize("LIST") == spToInv.getSize("LIST")) {
						String fromInv;
						String toInv;
						HashSet<String> invSet = new HashSet<>();
						for (int i = 0; i < spFromInv.getSize("LIST"); i++) {
							fromInv = spFromInv.getAsString("LIST", i, "REG_NO");
							invSet.add(fromInv);
						}

						for (int i = 0; i < spToInv.getSize("LIST"); i++) {
							toInv = spToInv.getAsString("LIST", i, "REG_NO");
							if (invSet.add(toInv)) {
								throw new KSPException(ErrorConstants.KT146_errorCode,
								        "Kıymet sınıfı 'EUS' ise gönderen ve alan hesapların yatırımcıları aynı olmalıdır.");
							}
						}
					}
					else
						throw new KSPException(ErrorConstants.KT146_errorCode,
						        "Kıymet sınıfı 'EUS' ise gönderen ve alan hesapların yatırımcıları aynı olmalıdır.");
				}
			}
			catch (Exception e) {
				ExceptionHandler.throwException(e);
			}
		}

		/**
		 * Alıcı Üye’nin türü “İhraçcı” ise; ISIN o ihraçcı üye tarafından ihrac edilmiş olmalıdır. Hata Kodu =”KT66”
		 */
		if (receiverMemberSP.getAsString("MBR_CLASS_CODE").equals(KSPConstants.IHRACCI)) {
			boolean isinBelongsToRcvMbr = false;
			SP isinMbrSP = new SP();
			isinMbrSP.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
			isinMbrSP.put("MBR_ID_OID", receiverMemberSP.getAsString("MBR_OID"));
			isinMbrSP = ServiceExecuter.execute(isinMbrSP);
			for (int i = 0; i < isinMbrSP.getSize("LIST"); i++) {
				if (isinMbrSP.get("LIST", i, "ISIN_CODE").toString().equals(isin)) {
					isinBelongsToRcvMbr = true;
					break;
				}
			}
			if (!isinBelongsToRcvMbr) {
				throw new KSPException(ErrorConstants.KT66_errorCode,
				        "Alıcı Üye’nin türü “İhraçcı” ise; ISIN o ihraçcı üye tarafından ihrac edilmiş olmalıdır.");
			}
		}

		// Kıymet Gönderen Yatırımcı Hesabı kontrolleri yapılır.
		String invRegistrationFlag = CacheUtil.getGeneralParamByKeyCode("INVESTOR_COM_RECORD", "").getKeyValue();

		boolean kimliksizHesapKisiti = false;
		if (spin.existsKey(TransferConstants.KT_SECURITY_RECEIVER_INVESTOR_REGISTRATION_NUMBER))
			kimliksizHesapKisiti = invRegistrationFlag.contains(spin.getAsString(TransferConstants.KT_SECURITY_RECEIVER_INVESTOR_REGISTRATION_NUMBER))
			        && KSPConstants.TRANSFER_REASON_MEVZUAT.equals(spin.getAsString(TransferConstants.KT_TRANSFER_REASON));

		SP senderAccountSP = new SP();
		SP receiverAccountSP = new SP();
		SP senderInvestorAccountSP = new SP();
		SP receiverInvestorAccountSP = new SP();
		SP receiverInvestorAccountSPout = null;

		try {
			senderAccountSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_ACCOUNT);
			senderAccountSP.put("MEMBER_ID", spin.getAsString(TransferConstants.KT_SECURITY_SENDER_MEMBER));
			senderAccountSP.put("ACC_NO", spin.getAsString(TransferConstants.KT_SECURITY_SENDER_INVESTOR_ACCOUNT_NUMBER));
			senderAccountSP.put("MIC_CODE", mic);
			senderAccountSP.put("USER_TYPE", spin.getAsString(TransferConstants.MESSAGE_SENDER_USER_TYPE));
			senderAccountSP.put("MSG_TYPE", spin.getAsString(TransferConstants.MESSAGE_TYPE_CODE));
			senderAccountSP.put("MSG_FUNCTION", spin.getAsString(TransferConstants.MESSAGE_PURPOSE));
			senderAccountSP.put("SEND_OR_RECEIVE", KSPConstants.SENDER);
			senderAccountSP.put("KIMLIKSIZ_HESAP_KISITI", kimliksizHesapKisiti);
			senderAccountSP.put("RCV_INVESTOR_SUB_ACC_NO", spin.getAsStringNotFound(TransferConstants.KT_SECURITY_RECEIVER_INVESTOR_SUB_ACCOUNT_NO));
			senderAccountSP.put("SENDER_INVESTOR_SUB_ACC_NO", spin.getAsString(TransferConstants.KT_SECURITY_SENDER_INVESTOR_SUB_ACCOUNT_NUMBER));
			senderAccountSP.put("DATE", expiryDate.toString());

			try {
				senderAccountSP = ServiceExecuter.execute(senderAccountSP);
			}
			catch (KSPException e) {
				if (StringUtils.equals(KSPConstants.HESAP_AKTEMHES, spin.getAsString(TransferConstants.KT_SECURITY_SENDER_INVESTOR_ACCOUNT_NUMBER))
				        && (StringUtils.equals(ErrorConstants.Y182_errorCode, e.getCode()) || StringUtils.equals(ErrorConstants.Y076_errorCode, e.getCode()))) {
					MkkLogger.log(MkkLevel.WARN, null, e);
				}
				else
					throw e;
			}


			// Kıymet Alan Yatırımcı Hesabının kontrolleri yapılır.
			receiverAccountSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_ACCOUNT);
			receiverAccountSP.put("MEMBER_ID", spin.getAsString(TransferConstants.KT_SECURITY_RECEIVER_MEMBER_ID));
			receiverAccountSP.put("ACC_NO", spin.getAsStringNotFound(TransferConstants.KT_SECURITY_RECEIVER_INVESTOR_ACCOUNT_NO));
			receiverAccountSP.put("MIC_CODE", mic);
			receiverAccountSP.put("USER_TYPE", spin.getAsString(TransferConstants.MESSAGE_SENDER_USER_TYPE));
			receiverAccountSP.put("MSG_TYPE", spin.getAsString(TransferConstants.MESSAGE_TYPE_CODE));
			receiverAccountSP.put("MSG_FUNCTION", spin.getAsString(TransferConstants.MESSAGE_PURPOSE));
			receiverAccountSP.put("SEND_OR_RECEIVE", KSPConstants.RECEIVER);
			receiverAccountSP.put("KIMLIKSIZ_HESAP_KISITI", kimliksizHesapKisiti);
			receiverAccountSP.put("RCV_INVESTOR_SUB_ACC_NO", spin.getAsStringNotFound(TransferConstants.KT_SECURITY_RECEIVER_INVESTOR_SUB_ACCOUNT_NO));
			receiverAccountSP.put("SENDER_INVESTOR_SUB_ACC_NO", spin.getAsString(TransferConstants.KT_SECURITY_SENDER_INVESTOR_SUB_ACCOUNT_NUMBER));
			receiverAccountSP.put("DATE", expiryDate.toString());

			try {
				receiverAccountSP = ServiceExecuter.execute(receiverAccountSP);
			}
			catch (KSPException e) {
				if (StringUtils.equals(KSPConstants.HESAP_AKTEMHES, spin.getAsStringNotFound(TransferConstants.KT_SECURITY_RECEIVER_INVESTOR_ACCOUNT_NO))
				        && (StringUtils.equals(ErrorConstants.Y182_errorCode, e.getCode()) || StringUtils.equals(ErrorConstants.Y076_errorCode, e.getCode()))) {
					MkkLogger.log(MkkLevel.WARN, null, e);
				}
				else
					throw e;
			}
			
		}
		catch (KSPException e) {
			TransferUtil.checkKSPErrorForYTM(spin.getAsString(TransferConstants.KT_SECURITY_SENDER_MEMBER), spin.getAsString(TransferConstants.KT_SECURITY_RECEIVER_MEMBER_ID), spin.getAsString(TransferConstants.KT_SECURITY_SENDER_INVESTOR_ACCOUNT_NUMBER), spin.getAsStringNotFound(TransferConstants.KT_SECURITY_RECEIVER_INVESTOR_ACCOUNT_NO), spin.getAsString(TransferConstants.KT_TRANSFER_REASON), false, e);
			senderAccountSP.put("ACC_OID", TransferUtil.call_ACCOUNT_GET_MBRID_ACCNO(spin.getAsString(TransferConstants.KT_SECURITY_SENDER_MEMBER), spin.getAsString(TransferConstants.KT_SECURITY_SENDER_INVESTOR_ACCOUNT_NUMBER)));
			receiverAccountSP.put("ACC_OID", TransferUtil.call_ACCOUNT_GET_MBRID_ACCNO(spin.getAsString(TransferConstants.KT_SECURITY_RECEIVER_MEMBER_ID), spin.getAsString(TransferConstants.KT_SECURITY_RECEIVER_INVESTOR_ACCOUNT_NO)));
		}
		
		senderInvestorAccountSP.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
		senderInvestorAccountSP.put("MEMBER_ID", spin.getAsString(TransferConstants.KT_SECURITY_SENDER_MEMBER));
		senderInvestorAccountSP.put("ACC_NO", spin.getAsString(TransferConstants.KT_SECURITY_SENDER_INVESTOR_ACCOUNT_NUMBER));

		senderInvestorAccountSP = ServiceExecuter.execute(senderInvestorAccountSP);

		receiverInvestorAccountSP.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
		receiverInvestorAccountSP.put("MEMBER_ID", spin.getAsString(TransferConstants.KT_SECURITY_RECEIVER_MEMBER_ID));
		receiverInvestorAccountSP.put("ACC_NO", spin.getAsStringNotFound(TransferConstants.KT_SECURITY_RECEIVER_INVESTOR_ACCOUNT_NO));

		receiverInvestorAccountSPout = ServiceExecuter.execute(receiverInvestorAccountSP);
		receiverInvestorAccountSP.putAll(receiverInvestorAccountSPout);

		// Ek Tanım Gecerlilik Kontrolu
		SP addDefCodeSP = new SP();
		addDefCodeSP.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_SEC_ADDEF);
		addDefCodeSP.put("ADD_DEF_CODE", spin.getAsString(TransferConstants.KT_SECURITY_ADD_DEF_CODE));
		addDefCodeSP.put("USER_TYPE", spin.getAsString(TransferConstants.MESSAGE_SENDER_USER_TYPE));
		addDefCodeSP.put("MSG_TYPE", spin.getAsString(TransferConstants.MESSAGE_TYPE_CODE));
		addDefCodeSP.put("MSG_FUNCTION", spin.getAsString(TransferConstants.MESSAGE_PURPOSE));
		addDefCodeSP.put("SENDER_RECEIVER", KSPConstants.SENDER);
		addDefCodeSP.put("MBR_ID", senderMemberCode);
		addDefCodeSP.put("FROM_PAGE", "KT10_PASS_U022");
		addDefCodeSP.putAll(ServiceExecuter.execute(addDefCodeSP));
		
		
		// Ek Tanım, tanımlı olmalıdır. Hata kodu= “H014”
		// #input:ADD_DEF_CODE,USER_TYPE,MSG_TYPE,MSG_FUNCTION
		// output:ADD_DEF_CODE_OID,IS_OPEN,BAN_STAT,BAGLAM,PAYMENT_BAN_STAT,TESCIL,BAN_REF_NO,ACIKLAMA
		SP addDefSP = new SP();
		SP addDefSPout = null;
		addDefSP.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_SEC_ADDEF);
		addDefSP.put("ADD_DEF_CODE", spin.getAsString(TransferConstants.KT_SECURITY_ADD_DEF_CODE));
		addDefSP.put("USER_TYPE", spin.getAsString(TransferConstants.MESSAGE_SENDER_USER_TYPE));
		addDefSP.put("MSG_TYPE", spin.getAsString(TransferConstants.MESSAGE_TYPE_CODE));
		addDefSP.put("MSG_FUNCTION", spin.getAsString(TransferConstants.MESSAGE_PURPOSE));
		addDefSP.put("SENDER_RECEIVER", KSPConstants.RECEIVER);
		addDefSP.put("MBR_ID", receiverMemberCode);
		// Gonderen hesabin hesap sinifi, parametre olarak ek tanim gecerlilik kontrolune verilecektir.
		addDefSP.put("ACCOUNT_CLASS", senderInvestorAccountSP.getAsString("ACC_CLASS"));
		addDefSPout = ServiceExecuter.execute(addDefSP);
		addDefSP.putAll(addDefSPout);
		// işlem KUG değilse gönderen ve alan hesap sınıfları kontrolü yapılır
		boolean secClassCodeIsFon = spSecClass.getAsString("SEC_CLASS_CODE").equals(KSPConstants.SECURITY_CLASS_CODE_FON);

		TransferUtil.checkSenderAndReceiverAccountClassesForKT(senderInvestorAccountSP.getAsString("ACC_CLASS"), receiverInvestorAccountSP.getAsString("ACC_CLASS"), transferReason, userType, secClassCodeIsFon);

		/**
		 * Gönderen hesap FONDEPO (Hesap Sınıfı : 31) ise kıymet türü F19-likit fon olmalıdır. Hata Kodu = "KT142"
		 */
		SP isinSP = new SP();
		isinSP.setServiceName(MksServiceEnum.SECURITIES_GET_ISIN);
		isinSP.put("ISIN", isin);
		isinSp = ServiceExecuter.execute(isinSp);

		if (KSPConstants.FON_DEPO_HESABI.equals(senderInvestorAccountSP.getAsString("ACC_CLASS")) && !"F44".equals(isinSp.getAsString("DET_CLASS_CODE"))) {
			throw new KSPException(ErrorConstants.KT142_errorCode, "");
		}

		String secTypes = CacheUtil.getGeneralParamByKeyCode(TransferConstants.GENERAL_PARAM_KT10_SEC_TYPE_CODE, "").getKeyValue();
		String[] secTypeCodes = secTypes.trim().split(",");

		if (ArrayUtils.contains(secTypeCodes, isinSp.getAsString("DET_CLASS_CODE"))) {
			throw new KSPException(ErrorConstants.KT149_errorCode, "Kıymet Türü F53 (Girişim Sermayesi Yatırım Fonu), F54 (Gayrimenkul Yatırım Fonu) ise transfer işlemi MKK onayı ile yapılabilir. ");
		}

		String rcvAccount = null;
		if (receiverInvestorAccountSP.existsKey("ACC_OID")) {
			rcvAccount = receiverInvestorAccountSP.getAsString("ACC_OID");
		}
		// bakiye kontrolü için yukarı alındı.
		SP senderInvestorSubAccSP = TransferUtil.call_GET_SUBACCOUNT_SERVICE_BY_CODE(senderInvestorSubAccNo);
		// emir anlıksa bakiye kontrolü her durumda yapılır. anlık emir seçilmişse bakiye kontrolü yapılır. Bakiye yetersiz ise işlemlere son verilir.
		if (transferIsImmediate.equals(KSPConstants.TRANSFER_IS_IMMEDIATE)) {
			SP balance = new SP();
			SP balanceOut = null;
			balance.setServiceName(MksServiceEnum.INSTRUCTION_GET_BALANCE);
			balance.put("ACCOUNT_OID", senderInvestorAccountSP.getAsString("ACC_OID"));
			balance.put("SUBACCOUNT_OID", senderInvestorSubAccSP.getAsString("subAccOid"));
			balance.put("ISINMIC_OID", securitySP.getAsString("ISIN_MIC_OID"));
			balance.put("ADD_DEF_CODE_OID", addDefCodeSP.getAsString("ADD_DEF_CODE_OID"));
			balance.put("GET_ALL_BALANCES", "");
			balance.put("BALANCE_GREATER_THAN_ZERO", "");
			balanceOut = ServiceExecuter.execute(balance);

			BigDecimal senderBalance = BigDecimal.ZERO;
			for (int j = 0; j < balanceOut.getSize("BALANCE"); j++)
				senderBalance = senderBalance.add(balanceOut.get("BALANCE", j, "BALANCE").toBigDecimal());

			if (senderBalance.compareTo(transferAmount) < 0)
				throw new KSPException(ErrorConstants.B001_errorCode, "Bakiye yetersiz");
		}

		// Eğer iki üye aynı değilse transfer kabul politikalarına bakıyorum..
		if (!(spin.existsAndNotBlank(PARAM_KEY_IS_HTR212) || spin.existsAndNotBlank(PARAM_KEY_IS_MKTR212) || spin.existsAndNotBlank(PARAM_KEY_IS_SKP112)
				|| spin.existsAndNotBlank(PARAM_KEY_IS_SKO112)) && !receiverMemberCode.equals(senderMemberCode)) {
			// Sistem alıcı kurumun, gönderen kuruma ilişkin kıymet transfer politikasını öğrenir.
			// İşlem tipinin karşı yatırımcı tarafından kabul edilip edilmeyeceğini kontrol eder.
			String transferAcceptancy = TransferUtil.isTransferTypeAcceptableByReceivingMember(orderProcessType, senderMemberCode, receiverMemberCode, rcvAccount);
			
			String rcvAccClass = receiverInvestorAccountSP.getAsString("ACC_CLASS");

			// İşlem Tipi “Doğrudan” veya “Karşı Üye Onaylı” ise Alıcı üye, gönderen Üye için AdSoyad/Takas Sicil no Kontrolü istemiş ise (Kontrol stratejisi=2)
			// Alıcı Yatırımcı AdSoyad/Takas sicil no kontrolü yapılır.
			if ((orderProcessType.equals(KSPConstants.TRANSFER_TYPE_DIRECT)
			        && transferAcceptancy.equals(KSPConstants.DIRECT_TRANSFER_ACCEPTANCE_METHOD_ACCOUNT_AND_NAME_REQUIRED))
			        || (orderProcessType.equals(KSPConstants.TRANSFER_TYPE_COUNTER_PARTY_APPROVED)
			                && transferAcceptancy.equals(KSPConstants.COUNTER_PARTY_APPROVED_TRANSFER_ACCEPTANCE_ACCOUNT_AND_NAME_REQUIRED))) {

				// Mesajda gönderilen Alıcı Yatırımcı Ad,Soyad,Ünvan veya Takas sicil no bilgisi dolu olmalıdır. Hata kodu = "F043”
				// Hesap sınıfı 7-8-9-11-19 ise bu kontrolü yapma
				if (!(rcvAccClass.equals(KSPConstants.YTRMC_FONU_ISLEMCI_SKLM_HSB) ||
				        rcvAccClass.equals(KSPConstants.PRTFY_YNTM_ISLEMCI_SKLM_HSB) ||
				        rcvAccClass.equals(KSPConstants.YTRMC_ORTK_ISLEMCI_SKLM_HSB) ||
				        rcvAccClass.equals(KSPConstants.AK_TEMERRUT_HESABI) ||
				        rcvAccClass.equals(KSPConstants.HALKA_ARZ) ||
				        rcvAccClass.equals(KSPConstants.ACENTE_ISLEMCI_SKLM_HSB))) {

					if (!(orderProcessType.equals(KSPConstants.TRANSFER_TYPE_DIRECT)
					        && transferAcceptancy.equals(KSPConstants.DIRECT_TRANSFER_ACCEPTANCE_METHOD_ACCOUNT_AND_NAME_REQUIRED)
					        && (TransferUtil.hasAutomaticTransfer(senderMemberSP.getAsString("MBR_OID"),
					                receiverMemberSP.getAsString("MBR_OID"))
					                || TransferUtil.hasAutomaticTransfer(receiverMemberSP.getAsString("MBR_OID"),
					                        senderMemberSP.getAsString("MBR_OID")))
					        && (rcvAccClass.equals(KSPConstants.AK_HATA_PORTFOY_HESABI)
					                || senderInvestorAccountSP.getAsString("ACC_CLASS").equals(KSPConstants.AK_HATA_PORTFOY_HESABI)))) {
						/**
						 * - (İşlem Tipi= "Doğrudan?) ve (Alıcı üye, gönderen Üye için AdSoyad/Takas Sicil no Kontrolü istemiş ise (Kontrol stratejisi=2)) ve Acente kurum ilişkisi bulunan üyelerin
						 * AKHATAP virmanı söz konusuyken bu kontrol yapılmamalıdır. -
						 * 
						 * AKHATAP virmani: [ (II_CI_POLICY.MBR_ID_OID = GON_UYE ve II_CI_POLICY.FOR_MBR_ID_OID = ALAN_UYE) veya (II_CI_POLICY.MBR_ID_OID = ALAN_UYE ve II_CI_POLICY.FOR_MBR_ID_OID =
						 * GON_UYE) ] ve (GON_HESAP veya ALAN_HESAP =AKHATAP)
						 * 
						 */
						if (TransferUtil.isInvestorInfoEmpty(receiverTitle, receiverInvestorRegRecordNumber, receiverInvestorName, receiverInvestorSurname)) {
							if(isError)
								throw new KSPException(ErrorConstants.F043_errorCode, " Mesajda gönderilen Alıcı Yatırımcı Ad,Soyad,Ünvan veya Takas sicil no bilgisi dolu değil.");
						}
					}
				}

			} // İşlem Tipi “Doğrudan” veya “Karşı Üye Onaylı” ise

			// İşlem Tipi “Karma” ise
			if (orderProcessType.equals(KSPConstants.TRANSFER_TYPE_MIX)) {
				// İşlem Tipi “Karma” ve AdSoyad/Takas Sicil no bilgisi dolu ise
				if (!(receiverInvestorName == null && receiverInvestorSurname == null) || receiverTitle != null) {
					mixNameStrategy = TransferUtil.findMatchInvestorToMessage(receiverMemberCode, receiverInvestorAccNo, receiverTitle,
					        receiverInvestorRegRecordNumber, receiverInvestorName, receiverInvestorSurname, false, false);
				}
				else {
					mixNameStrategy = "Y079";
				}

				if (mixNameStrategy.equals("2"))
					mixType = "1";
				else
					mixType = "2";
			}

			if (orderProcessType.equals(KSPConstants.TRANSFER_TYPE_DIRECT)) {
				if (MKKDateTimeUtil.isBeforeTime(dogLastExecutionTime, new MKKDateTime(false))) {
					throw new KSPException(ErrorConstants.KT115_errorCode, "");
				}
			}
			// emir anlık ise DOGRUDAN yada KARMA dogrudan olmalıdır.
			if (transferIsImmediate.equals(KSPConstants.TRANSFER_IS_IMMEDIATE)) {
				if (orderProcessType.equals(KSPConstants.TRANSFER_TYPE_COUNTER_PARTY_APPROVED))
					throw new KSPException(ErrorConstants.KT55_errorCode, "Emir anlık ise dogrudan olmalıdır.");

				if ((orderProcessType.equals(KSPConstants.TRANSFER_TYPE_MIX) && !mixNameStrategy.equals("2")))
					transferIsImmediate = KSPConstants.TRANSFER_IS_NOT_IMMEDIATE;
			}

			// İşlem doğrudan değilse Parçalı transfer =’E’ ise Parçalı Blokaj =’E’ olmalıdır. Hata Kodu = “KT42”
			if (!orderProcessType.equals(KSPConstants.TRANSFER_TYPE_DIRECT) && !mixNameStrategy.equals("2")
			        && transferIsPartial.equals(KSPConstants.TRANSFER_IS_PARTIAL_TRANSFER)
			        && !transferIsPartialBlockage.equals(KSPConstants.TRANSFER_IS_PARTIAL_BLOCKAGE)) {
				throw new KSPException(ErrorConstants.KT42_errorCode, "Parçalı transfer =’E’ ise Parçalı Blokaj =’E’ olmalıdır.");
			}
			// parçalı transfer hayır ise parçalı blokaj evet olamaz
			if (transferIsPartial.equals(KSPConstants.TRANSFER_IS_NOT_PARTIAL_TRANSFER)
			        && transferIsPartialBlockage.equals(KSPConstants.TRANSFER_IS_PARTIAL_BLOCKAGE)) {
				throw new KSPException(ErrorConstants.KT64_errorCode, "Parçalı transfer =’E’ ise Parçalı Blokaj =’E’ olmalıdır.");
			}

			try {
				if (KSPConstants.EVET.equals(CacheUtil.getGeneralParamValue(TransferConstants.F072_ERROR_CODE_PARAM, KSPConstants.EVET))) {
					
					if(!(rcvAccClass.equals(KSPConstants.YTRMC_FONU_ISLEMCI_SKLM_HSB) ||
							rcvAccClass.equals(KSPConstants.PRTFY_YNTM_ISLEMCI_SKLM_HSB) ||
							rcvAccClass.equals(KSPConstants.YTRMC_ORTK_ISLEMCI_SKLM_HSB) ||
							rcvAccClass.equals(KSPConstants.AK_TEMERRUT_HESABI) ||
							rcvAccClass.equals(KSPConstants.HALKA_ARZ) ||
							rcvAccClass.equals(KSPConstants.ACENTE_ISLEMCI_SKLM_HSB)||
							rcvAccClass.equals(KSPConstants.AK_HATA_PORTFOY_HESABI))) {
					
						Session session = HibernateUtil.getSession();
						StringBuilder queryBuilder = new StringBuilder();
						
						queryBuilder.append(" select secPol from SecAcceptancePolicy as secPol ");
						queryBuilder.append(" where (secPol.policyChangeDate, secPol.memberByForMbrIdOid, secPol.memberByMbrIdOid) ");
						queryBuilder.append("     in (select max(sap.policyChangeDate),sap.memberByForMbrIdOid,sap.memberByMbrIdOid from SecAcceptancePolicy as sap ");
						queryBuilder.append(" where sap.memberByForMbrIdOid = :uygulananOid and sap.memberByMbrIdOid = :uygulayanOid");
						queryBuilder.append("     and trunc(sap.policyChangeDate) < to_date(:today, 'YYYYMMDD') ");
						queryBuilder.append(" group by sap.memberByMbrIdOid, sap.memberByForMbrIdOid)");
						@SuppressWarnings("unchecked")
						Query<SecAcceptancePolicy> query = session.createQuery(queryBuilder.toString());

						query.setParameter("uygulananOid", new MemberModel().findByMbrId(spin.getAsString(TransferConstants.KT_SECURITY_SENDER_MEMBER)).getObjid());
						query.setParameter("uygulayanOid",  new MemberModel().findByMbrId(spin.getAsString(TransferConstants.KT_SECURITY_RECEIVER_MEMBER_ID)).getObjid());
						query.setParameter("today", new MKKDateTime(true).toString());
						List<SecAcceptancePolicy> resultList = query.list();

						if(!resultList.isEmpty()) {
							String logPolicy = "KT10 >> validate >> " + KSPConstants.CSV_END_OF_LINE; 
							boolean checkControl = false;
							boolean hasError = false; 
							boolean infoEmpty = TransferUtil.isInvestorInfoEmpty(receiverTitle, receiverInvestorRegRecordNumber, receiverInvestorName, receiverInvestorSurname);
							SecAcceptancePolicy policy = resultList.get(0);
							logPolicy += " SecAcceptancePolicy objid: " + policy.getObjid() + KSPConstants.CSV_END_OF_LINE;
							logPolicy += " infoEmpty: " + infoEmpty + KSPConstants.CSV_END_OF_LINE;
							logPolicy += " transferType: " + spin.getAsString(TransferConstants.KT_TRANSFER_TYPE);

							if(StringUtils.equals(spin.getAsString(TransferConstants.KT_TRANSFER_TYPE),KSPConstants.TRANSFER_TYPE_DIRECT)) {
								if(!infoEmpty && StringUtils.equals(policy.getDirectApproval(),KSPConstants.DIRECT_TRANSFER_ACCEPTANCE_METHOD_ONLY_ACCOUNT_NO_ENOUGH))
									checkControl = true;
							}
							if(StringUtils.equals(spin.getAsString(TransferConstants.KT_TRANSFER_TYPE),KSPConstants.TRANSFER_TYPE_DIRECT)) {
								if(StringUtils.equals(policy.getDirectApproval(),KSPConstants.DIRECT_TRANSFER_ACCEPTANCE_METHOD_ACCOUNT_AND_NAME_REQUIRED)) {
									if (infoEmpty) 
										hasError = true;									
									else 
										checkControl = true;
								}
							}
							if(StringUtils.equals(spin.getAsString(TransferConstants.KT_TRANSFER_TYPE),KSPConstants.TRANSFER_TYPE_COUNTER_PARTY_APPROVED)) {
								if(!infoEmpty && StringUtils.equals(policy.getKuoBorcKabul(),KSPConstants.COUNTER_PARTY_APPROVED_TRANSFER_ACCEPTANCE_ONLY_ACCOUNT_ENOUGH))
									checkControl = true;
							}
							if(StringUtils.equals(spin.getAsString(TransferConstants.KT_TRANSFER_TYPE),KSPConstants.TRANSFER_TYPE_COUNTER_PARTY_APPROVED)) {
								if(StringUtils.equals(policy.getKuoBorcKabul(),KSPConstants.COUNTER_PARTY_APPROVED_TRANSFER_ACCEPTANCE_ACCOUNT_AND_NAME_REQUIRED)) {
									if (infoEmpty) 
										hasError = true;
									else 
										checkControl = true;
								}
							}
							
							MkkLogger.log(MkkLevel.INFO, logPolicy);
							
							if(hasError) {
								throw new KSPException(ErrorConstants.F072_errorCode, " Alan  Yatırımcı Ad/Soyad/Ünvan veya MKK Sicil No bilgisi uyumlu olmalıdır.");
							}
							if(checkControl)
								TransferUtil.findMatchInvestorToMessage(receiverMemberSP.getAsString("MBR_ID"), receiverInvestorAccountSP.getAsString("ACC_NO"), receiverTitle, receiverInvestorRegRecordNumber, receiverInvestorName, receiverInvestorSurname, true,true);
						}
					}
				}
			}
			catch (Exception e) {
				ExceptionHandler.throwException(e);
			}
		} // alan ve gönderen üyenin aynı olup olmadığını kontrol eden if döngüsüne ait

		// alan ve gönderen aynı üye ise doğrudan transfer dışında transfer gelmemelidir...
		else {
			if (!(orderProcessType.equals(KSPConstants.TRANSFER_TYPE_DIRECT))) {
				throw new KSPException(ErrorConstants.KT56_errorCode, " İç virmanlar doğrudan dışında bir tipte olamaz.");
			}
		}

		boolean isInvestorOfAccountDifferent = false;
		if ((senderInvestorSubAccNo.equals(KSPConstants.YATIRIMCI_BLOKAJ) && receiverInvestorSubAccNo.equals(KSPConstants.YATIRIMCI_BLOKAJ))
		        || KSPConstants.BAGLAM_VAR.equals(addDefCodeSP.getAsString("BAGLAM"))) {
			// KUG'de karşı üye hesap numarası belli olmasığı için bu kontrol atlanmaktadır.
			isInvestorOfAccountDifferent = TransferUtil.isInvestorOfTwoAccountsDifferent(senderMemberCode, senderInvestorAccNo, receiverMemberCode, receiverInvestorAccNo);
		}

		// Gönderen ve Alan alt hesap numaraları Yatırımcı blokaj alt
		// hesabı ise
		// gönderen yatırımcı hesap numarasına ait sicil numara(lar)sı
		// alan yatırımcı hesap numasına ait
		// sicil numara(lar)sı ile aynı olmalıdır. Hata Kodu = “Y080”
		if (senderInvestorSubAccNo.equals(KSPConstants.YATIRIMCI_BLOKAJ) && receiverInvestorSubAccNo.equals(KSPConstants.YATIRIMCI_BLOKAJ) && isInvestorOfAccountDifferent) {
			throw new KSPException(ErrorConstants.Y080_errorCode, " Gönderen yatırımcı hesap numarasına ait sicil numara(lar)ı aynı değil.");
		}

		if (TransferUtil.hasAccountInvestor(senderMemberCode, senderInvestorAccNo, false) && receiverInvestorSubAccNo.equals(KSPConstants.YATIRIMCI_BLOKAJ)) {
			throw new KSPException(ErrorConstants.KT210_errorCode);
		}

		if (receiverInvestorSubAccNo.equals(KSPConstants.YATIRIMCI_BLOKAJ) && senderInvestorSubAccNo.equals(KSPConstants.SERBEST)) {
			if (TransferUtil.hasAccountInvestor(senderMemberCode, senderInvestorAccNo, true) && StringUtils.isNotBlank(spin.getAsString("RCV_INVESTOR_REG_NO"))) {

				isInvestorOfAccountDifferent = TransferUtil.isInvestorOfTwoAccountsDifferent(senderMemberCode, senderInvestorAccNo, receiverMemberCode, receiverInvestorAccNo);
				if (isInvestorOfAccountDifferent)
					throw new KSPException(ErrorConstants.KT213_errorCode);
			}
			else {
				throw new KSPException(ErrorConstants.KT213_errorCode);
			}
		}

		// Transfer Nedeni “Borsa Dışı Lot Altı Alım/Satım” ise
		if (transferReason.equals(KSPConstants.TRANSFER_REASON_OUT_OF_STOCK_EXCHANGE_TRADE)) {
			// Gönderen üye ile alan üye kodu aynı olmalı ve
			// Gönderen veya Alıcı Yatırımcı Hesaplarından birisi
			// Hesap Cinsi “Portföy” olmalıdır. Hata kodu = "TM57”
			if (!(senderMemberCode.equals(receiverMemberCode)
			        && (senderInvestorAccountSP.getAsString("ACC_CLASS").equals(KSPConstants.AK_PORTFOY_HESABI)
			                || receiverInvestorAccountSP.getAsString("ACC_CLASS").equals(KSPConstants.AK_PORTFOY_HESABI)))) {
				throw new KSPException(ErrorConstants.TM57_errorCode,
				        " Gönderen üye ile alan üye kodu aynı olmalı ve Gönderen veya Alıcı Yatırımcı Hesaplarından birisi Hesap Cinsi “Portföy” olmalıdır.");
			}
		}

		// “Halka Arz” ise Gönderen veya Alıcı Yatırımcı Hesaplarından en az birisinin Hesap Cinsi ‘Halka Arz” olmalıdır.
		if (transferReason.equals(KSPConstants.TRANSFER_REASON_HALKA_ARZ)) {
			if (!((senderInvestorAccountSP.getAsString("ACC_CLASS").equals(KSPConstants.HALKA_ARZ))
			        || (receiverInvestorAccountSP.getAsString("ACC_CLASS").equals(KSPConstants.HALKA_ARZ)))) {
				throw new KSPException(ErrorConstants.TM205_errorCode,
				        " Gönderen üye ile alan üye kodu aynı olmalı ve Gönderen veya Alıcı Yatırımcı Hesaplarından birisi Hesap Cinsi “Halka Arz” olmalıdır.");
			}

			// Kıymet Gönderen Referans Bilgisi alanı dolu olmalıdır. Hata kodu = “TM206”
			if (!spin.existsAndNotEmpty(TransferConstants.KT_SECURITY_SENDER_INVESTOR_REFERENCE))
				throw new KSPException(ErrorConstants.TM206_errorCode, " Kıymet Gönderen Referans Bilgisi alanı dolu olmalıdır.");
		}

		String receiverInvestorSubAccNoOid = "";

		SP receiverInvestorSubAccSP = TransferUtil.call_GET_SUBACCOUNT_SERVICE_BY_CODE(receiverInvestorSubAccNo);
		receiverInvestorSubAccNoOid = receiverInvestorSubAccSP.getAsString("subAccOid");
		
		if(spin.getAsStringNotFound(KSPConstants.MESSAGE_PARAM_MSG_CHANNEL).equals(String.valueOf(BaseConstants.CHANNEL_ONLINE_INTEGRATION))){	
			if(receiverInvestorSubAccNo.equals(KSPConstants.VATANDASLIK_BLOKAJ_ALT_HESABI)  &&  !senderInvestorSubAccNo.equals(KSPConstants.SERBEST))
				throw new KSPException(ErrorConstants.KT217_errorCode, " Alan Alt Hesap VTBL ise Gönderen Alt Hesap SERB olmalıdır.");
			
			if(senderInvestorSubAccNo.equals(KSPConstants.VATANDASLIK_BLOKAJ_ALT_HESABI)  &&  !receiverInvestorSubAccNo.equals(KSPConstants.SERBEST))
				throw new KSPException(ErrorConstants.KT218_errorCode, " Gönderen Alt Hesap VTBL ise Alan Alt Hesap SERB olmalıdır");
		}
		/**
		 * ACCOUNT_IS_SUB_ACC_AUTH_DEFINED input : MSG_FUNC_OID , SEND_SUB_ACC_OID , RCV_SUB_ACC_OID,IN_OUT_FLAG output : EXIST
		 */
		SP subAccAuth = new SP();
		subAccAuth.setServiceName(MksServiceEnum.ACCOUNT_IS_SUB_ACC_AUTH_DEFINED);
		subAccAuth.put("MSG_FUNC_OID", spin.getAsString("MSG_FUNCTION_OID"));
		subAccAuth.put("SEND_SUB_ACC_OID", senderInvestorSubAccSP.getAsString("subAccOid"));
		subAccAuth.put("RCV_SUB_ACC_OID", receiverInvestorSubAccSP.getAsString("subAccOid"));
		subAccAuth.put("SENDER", spin.getAsString("SENDER"));
		subAccAuth.put("SENDER_MEMBER_ID", spin.getAsString(TransferConstants.KT_SECURITY_SENDER_MEMBER));
		subAccAuth.put("RCV_MEMBER_ID", spin.getAsString(TransferConstants.KT_SECURITY_RECEIVER_MEMBER_ID));
		subAccAuth.put("SENDER_INVESTOR_ACC_NO", spin.getAsString(TransferConstants.KT_SECURITY_SENDER_INVESTOR_ACCOUNT_NUMBER));
		subAccAuth.put("RCV_INVESTOR_ACC_NO", spin.getAsStringNotFound(TransferConstants.KT_SECURITY_RECEIVER_INVESTOR_ACCOUNT_NO));

		if (senderMemberCode.equals(receiverMemberCode))
			subAccAuth.put("IN_OUT_FLAG", "I");
		else
			subAccAuth.put("IN_OUT_FLAG", "O");

		ServiceExecuter.execute(subAccAuth);

		// PRT-12049
		if (senderInvestorAccountSP.getAsString("ACC_CLASS").equals(KSPConstants.DIBS_DEPO_HESABI)
		        || receiverInvestorAccountSP.getAsString("ACC_CLASS").equals(KSPConstants.DIBS_DEPO_HESABI))
			if (!senderInvestorAccountSP.getAsString("MEMBER_ID").equals(receiverInvestorAccountSP.getAsString("MEMBER_ID")))
				throw new KSPException(ErrorConstants.KT130_errorCode,
				        "Gönderen ya da alan hesap no DBDEPO (Hesap Sınıfı : 29) ise gönderen ve alan kurum aynı olmalıdır");

		if (receiverInvestorAccountSP.getAsString("ACC_CLASS").equals(KSPConstants.DIBS_DEPO_HESABI))
			if (!secSP.getAsString("SEC_CLASS_CODE").equals(KSPConstants.SECURITY_CLASS_CODE_DIBS))
				throw new KSPException(ErrorConstants.KT144_errorCode,
				        "(Hesap Sınıfı: 29) ise transfer edilen kıymet türü DIBS (Kıymet Sınıfı:DB) olmalıdır.");

		String secClasses = CacheUtil.getGeneralParamByKeyCode(TransferConstants.GENERAL_PARAM_KT131_SEC_CLASS_CODE, "").getKeyValue();
		String[] secClassCodes = secClasses.trim().split(",");

		if (!KSPConstants.MKK_KULLANICISI.equals(userType)
		        && !KSPConstants.YTL_HAVUZ_HESABI.equals(senderInvestorAccountSP.getAsString("ACC_CLASS"))) {

			if (!KSPConstants.FON_DEPO_HESABI.equals(senderInvestorAccountSP.getAsString("ACC_CLASS"))) {
				if (ArrayUtils.contains(secClassCodes, secSP.getAsString("SEC_CLASS_CODE"))) {
					if (transferAmount.scale() != 0)
						if ((transferAmount.scale() == 1 && transferAmount.unscaledValue().longValue() % 10 != 0)
						        || (transferAmount.scale() == 2 && transferAmount.unscaledValue().longValue() % 100 != 0)
						        || (transferAmount.scale() == 3 && transferAmount.unscaledValue().longValue() % 1000 != 0)
						        || (transferAmount.scale() > 3))
							throw new KSPException(ErrorConstants.KT131_errorCode, "Virmanlanacak adet küsuratlı olamaz");
				}
			}
		}

		String digit = "";
		SP isinMicSP = new SP();
		isinMicSP.put("ISIN", isin);
		isinMicSP.put("MIC", mic);
		isinMicSP.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
		isinMicOid = ServiceExecuter.execute(isinMicSP).getAsString("ISIN_MIC_OID");
		SP crossListingIsinSP = new SP();
		crossListingIsinSP.setServiceName(MksServiceEnum.GET_CROSS_LIST_ISIN_BY_ISINMICOID);
		crossListingIsinSP.put("ISIN_MIC_OID", isinMicOid);
		crossListingIsinSP = ServiceExecuter.execute(crossListingIsinSP);
		if (!crossListingIsinSP.isEmpty()) {
			digit = crossListingIsinSP.getAsString("DIGIT");
			if (KSPConstants.DIGIT_SIFIR.equals(digit)) {
				if ((transferAmount.scale() == 1 && transferAmount.unscaledValue().longValue() % 10 != 0) ||
				        (transferAmount.scale() == 2 && transferAmount.unscaledValue().longValue() % 100 != 0) ||
				        (transferAmount.scale() == 3 && transferAmount.unscaledValue().longValue() % 1000 != 0) ||
				        (transferAmount.scale() > 3)) {
					throw new KSPException(ErrorConstants.KT143_errorCode,
					        "Cross_Listing_Isins tablosunda kıymetin digit alanı '0' ise küsüratlı işlem yapılamaz.");
				}
			}
		}
		
		// Depo Gün Azaltım Bildirim (DGAB) Kontrolleri
		makeDGABValidations(senderInvestorSubAccNo, receiverInvestorSubAccNo, senderMemberCode, senderInvestorAccNo, receiverInvAccNo, mic);

		if (secSP.getAsString("SEC_CLASS_CODE").equals(KSPConstants.SECURITY_CLASS_CODE_DIBS)) {
			if (!(senderInvestorSubAccNo.equals(KSPConstants.SERBEST) || senderInvestorSubAccNo.equals(KSPConstants.VATANDASLIK_BLOKAJ_ALT_HESABI))
			        || !(KSPConstants.SERBEST.equals(receiverInvestorSubAccNo) || KSPConstants.VATANDASLIK_BLOKAJ_ALT_HESABI.equals(receiverInvestorSubAccNo)))
				throw new KSPException(ErrorConstants.KT132_errorCode, "Gönderen ve alan alt hesap no SERB olmalıdır");

			if (!valorDate.toString().equals(new MKKDateTime(true).toDateString()))
				throw new KSPException(ErrorConstants.MB002_errorCode, "Valör tarihi güncel tarihe eşit olmalıdır");
		}

		// TVBL Alt Hesap Kontrolleri
		if ((KSPConstants.VATANDASLIK_BLOKAJ_ALT_HESABI.equals(senderInvestorSubAccNo) || KSPConstants.VATANDASLIK_BLOKAJ_ALT_HESABI.equals(receiverInvestorSubAccNo))
		        && !senderInvestorAccountSP.getAsString("ACC_OID").equals(receiverInvestorAccountSP.getAsString("ACC_OID")))
			throw new KSPException(ErrorConstants.KT219_errorCode, "Gönderen veya Alan Alt Hesap VTBL ise Günnderen ve Alan Hesap aynı olmalıdır. ");
		
			
		TransferUtil.controlOmniBus(spin.getAsString("SENDER"),senderAccountSP.getAsStringNotFound("ACC_OID"), receiverAccountSP.getAsStringNotFound("ACC_OID"), isin, true);

		// TTD-268 UPHATAP hesaptan Kıymet Tranferine izin verilmesi
		validateTransferFromUphatapAccount(senderInvestorAccountSP.getAsString(PARAM_KEY_ACC_CLASS), 
											receiverInvestorAccountSP.getAsString(PARAM_KEY_ACC_CLASS),
											senderInvestorAccountSP.getAsString(PARAM_KEY_MEMBER_ID),
											receiverInvestorAccountSP.getAsString(PARAM_KEY_MEMBER_ID),
											secSP.getAsString(PARAM_KEY_SEC_CLASS_CODE), 
											userType);
				
		SP validationResultSP = new SP();

		// Security
		validationResultSP.put("P_ADD_DEF_CODE_OID", addDefCodeSP.getAsString("ADD_DEF_CODE_OID"));
		validationResultSP.put("P_ISIN_MIC_OID", securitySP.getAsString("ISIN_MIC_OID"));

		// Sender
		validationResultSP.put("P_SENDER_MBR_OID", senderMemberSP.getAsString("MBR_OID"));
		validationResultSP.put("P_SENDER_ACC_OID", senderInvestorAccountSP.getAsString("ACC_OID"));
		validationResultSP.put("P_SENDER_SUB_ACC_OID", senderInvestorSubAccSP.getAsString("subAccOid"));
		validationResultSP.put("P_SENDER_INVS_TAX_NO", sdrInvsTaxNo);

		// Receiver
		validationResultSP.put("P_RECEIVER_MBR_OID", receiverMemberSP.getAsString("MBR_OID"));
		validationResultSP.put("P_RECEIVER_ACC_OID", receiverInvestorAccountSP.getAsString("ACC_OID"));
		validationResultSP.put("P_RECEIVER_SUB_ACC_NO_OID", receiverInvestorSubAccNoOid);
		validationResultSP.put("P_RECEIVER_REG_RECORD_NUMBER", receiverInvestorRegRecordNumber);
		validationResultSP.put("P_RECEIVER_INVESTOR_NAME", receiverInvestorName);
		validationResultSP.put("P_RECEIVER_INVESTOR_SURNAME", receiverInvestorSurname);
		validationResultSP.put("P_RECEIVER_TITLE", receiverTitle);

		// Transfer Info
		validationResultSP.put("P_TAX_RATE", taxRate);
		validationResultSP.put("P_MIX_TYPE", mixType);
		validationResultSP.put("P_PURCHASING_DATE", purchasingDate);
		validationResultSP.put("P_PURCHASING_COST", purchasingCost);
		validationResultSP.put("P_ORDER_PROCESS_TYPE", orderProcessType);
		validationResultSP.put("P_SEC_TRANS_OID", secTransOid);

		return validationResultSP;
	}

	// TRANSFER PROCESSOR
	private void processTransfer(SP spin) throws KSPException {
		String msgIdOid;
		BigDecimal messageSequenceNumber;
		try {
			msgIdOid = spin.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID);
			messageSequenceNumber = new BigDecimal(spin.getAsString("ORDER_INDEX"));

			MKKDateTime valorDate = new MKKDateTime(spin.getAsString(TransferConstants.KT_VALOR_DATE));
			MKKDateTime earliestExecutionTime = new MKKDateTime(spin.getAsString(TransferConstants.KT_FIRST_EXECUTION_TIME));
			MKKDateTime expiryDate = new MKKDateTime(spin.getAsString(TransferConstants.KT_TRANSFER_EXPIRY_DATE));
			MKKDateTime latestExecutionTime = new MKKDateTime(spin.getAsString(TransferConstants.KT_LAST_EXECUTION_TIME));
			MKKDateTime transferDate = new MKKDateTime(spin.getAsString(TransferConstants.KT_TRANSFER_DATE));

			String senderInvestorDescription = spin.getAsStringNotFound(TransferConstants.KT_SECURITY_SENDER_INVESTOR_DESCRIPTION);
			String senderMemberDescription = spin.getAsStringNotFound(TransferConstants.KT_SECURITY_SENDER_MEMBER_DESCRIPTION);
			String senderInvestorReference = spin.getAsStringNotFound(TransferConstants.KT_SECURITY_SENDER_INVESTOR_REFERENCE);

			String transferIsImmediate = spin.getAsString(TransferConstants.KT_IMMEDIATE_TRANSFER);
			String transferReason = spin.getAsString(TransferConstants.KT_TRANSFER_REASON);
			String transferBlockageCode = spin.getAsString(TransferConstants.KT_TRANSFER_BLOCKAGE_CODE);
			String transferIsPartialBlockage = spin.getAsString(TransferConstants.KT_TRANSFER_PARTIAL_BLOCKAGE);
			String transferIsPartial = spin.getAsString(TransferConstants.KT_TRANSFER_PARTIAL_TRANSFER);
			BigDecimal transferAmount = spin.get(TransferConstants.KT_TRANSFER_AMOUNT).toBigDecimal();
			BigDecimal memberPriority = spin.get(TransferConstants.KT_PRIORITY).toBigDecimal();

			// Garantili işlemin yapılmamasına karar verildiği için garantili herzaman N gelmiş gibi düşünülecek.
			String transferIsGuarantee = KSPConstants.TRANSFER_IS_NOT_GUARANTEED;
			
			String addDefCodeOid = spin.getAsString("P_ADD_DEF_CODE_OID");
			String isinMicOid = spin.getAsString("P_ISIN_MIC_OID");

			// Sender
			String senderMemberOid = spin.getAsString("P_SENDER_MBR_OID");
			String sdrInvAccNoOid = spin.getAsString("P_SENDER_ACC_OID");
			String sdrInvSubaccNoOid = spin.getAsString("P_SENDER_SUB_ACC_OID");
			String sdrInvsTaxNo = spin.getAsString("P_SENDER_INVS_TAX_NO");

			// Receiver
			String receiverMemberOid = spin.getAsString("P_RECEIVER_MBR_OID");
			String rcvInvAccNoOid = spin.getAsString("P_RECEIVER_ACC_OID");
			BigDecimal receiverInvestorRegRecordNumber = spin.get("P_RECEIVER_REG_RECORD_NUMBER").toBigDecimal();
			String receiverInvestorName = spin.getAsString("P_RECEIVER_INVESTOR_NAME");
			String receiverInvestorSurname = spin.getAsString("P_RECEIVER_INVESTOR_SURNAME");
			String receiverTitle = spin.getAsString("P_RECEIVER_TITLE");
			String receiverInvestorSubAccNoOid = spin.getAsString("P_RECEIVER_SUB_ACC_NO_OID");
			
			// Transfer Info
			String purchasingDate = spin.getAsString("P_PURCHASING_DATE");
			String mix_type = spin.getAsString("P_MIX_TYPE");
			String orderProcessType = spin.getAsString("P_ORDER_PROCESS_TYPE");

			BigDecimal taxRate = spin.existsAndNotBlank("P_TAX_RATE") ? spin.get("P_TAX_RATE").toBigDecimal() : null;
			BigDecimal purchasingCost = spin.existsAndNotBlank("P_PURCHASING_COST") ? spin.get("P_PURCHASING_COST") .toBigDecimal() : null;
			String secTransOid = spin.getAsString("P_SEC_TRANS_OID");

			Session session = HibernateUtil.getSession();

			SecTransEntry secTrans;

			// UPDATE mesajları için
			if (StringUtils.isNotBlank(secTransOid)) {
				secTrans = session.get(SecTransEntry.class, secTransOid);
			}
			else {
				secTrans = new SecTransEntry();
			}

			// Kıymet Ek tanım kodu
			secTrans.setAddDefCodeOid(addDefCodeOid);

			// Bloke Kodu
			secTrans.setBlockageCode(transferBlockageCode);

			// earliest execution time
			if (MKKDateTimeUtil.isEqualsDate(valorDate, new MKKDateTime(true)) && transferIsImmediate.equals(KSPConstants.TRANSFER_IS_NOT_IMMEDIATE)
			        && MKKDateTimeUtil.isBeforeTime(earliestExecutionTime, new MKKDateTime(false)) && spin.existsKey("CSV_ROW")) {
				secTrans.setEarliestTime(
				        MKKDateTimeUtil.addSeconds(Integer.parseInt(CacheUtil.getGeneralParamByKeyCode(TransferConstants.GENERAL_PARAM_SEC_TRANS_TIME, "60").getKeyValue())).toTimeString());
			}
			else
				secTrans.setEarliestTime(earliestExecutionTime.toString());

			// garantili transfer
			secTrans.setGuaranteed(transferIsGuarantee);

			// ISIN ve MIC değerlerini yazıyor
			secTrans.setIsinMicOid(isinMicOid);

			// Anlık emir olup olmadığının kaydı
			secTrans.setImmediateTransfer(transferIsImmediate);

			// geçerlilik tarihi
			secTrans.setLatestDate(expiryDate.toString());

			// last execution time
			secTrans.setLatestTime(latestExecutionTime.toString());

			// öncelik
			secTrans.setMbrPriority(memberPriority);

			// Kıymet Gönderen Üye Kodu
			secTrans.setSdrMbrIdOid(senderMemberOid);

			// Kıymet Gönderilen Üye Kodu
			secTrans.setRcvMbrIdOid(receiverMemberOid);

			// Mesajın Oid'si
			secTrans.setMsgIdOid(msgIdOid);

			// mesaj sequence numarası
			secTrans.setMsgSeqNo(messageSequenceNumber);

			// parçalı blokaj
			secTrans.setParcaliBlokaj(transferIsPartialBlockage);

			// parçalı transfer
			secTrans.setParcaliTrans(transferIsPartial);

			secTrans.setMixType(mix_type);

			// Kıymet gönderilen üye adı
			if (receiverInvestorName == null)
				secTrans.setRcvFname("");
			else
				secTrans.setRcvFname(receiverInvestorName);

			// Kıymet gönderilen hesap numarası
			secTrans.setRcvInvAccNoOid(rcvInvAccNoOid);

			// Kıymet gönderilen alt hesap numarası
			secTrans.setRcvInvSubaccNoOid(receiverInvestorSubAccNoOid);

			// Kıymet gönderilen üye soyadı
			if (receiverInvestorSurname == null)
				secTrans.setRcvLname("");
			else
				secTrans.setRcvLname(receiverInvestorSurname);

			// Kıymet gönderilen üye ünvanı
			if (receiverTitle == null) {
				secTrans.setRcvTitle("");
			}
			else {
				receiverTitle = receiverTitle.replaceAll("&", "-");
				secTrans.setRcvTitle(receiverTitle);
			}

			// Kıymet Gönderilen Üye Referansı
			secTrans.setRcvRef(null);

			// Takasbank kayıt numarası
			if (receiverInvestorRegRecordNumber.compareTo(new BigDecimal(-1)) == 0)
				secTrans.setRcvRegNo(new BigDecimal(-1));
			else
				secTrans.setRcvRegNo(receiverInvestorRegRecordNumber);

			// Kıymet gönderen hesap numarası
			secTrans.setSdrInvAccNoOid(sdrInvAccNoOid);

			secTrans.setSdrInvSubaccNoOid(sdrInvSubaccNoOid);

			// Kıymet gönderen yatırımcı açıklama
			secTrans.setSdrInvText(senderInvestorDescription);

			// Kıymet gönderen üye açıklama
			secTrans.setSdrMbrText(senderMemberDescription);

			// Kıymet Gönderen Üye referansı
			secTrans.setSdrRef(senderInvestorReference);

			// Kıymet Gönderen Yatırımcı referans anahtarı
			secTrans.setSdrRefKey("1");

			secTrans.setSecTransOpType(orderProcessType);

			// Transfer miktarı
			secTrans.setTransAmount(transferAmount);

			secTrans.setTransDate(transferDate.toString());

			// Transfer Nedeni
			secTrans.setTransReason(transferReason);

			secTrans.setValorDate(valorDate.toString());

			secTrans.setOrderType(KSPConstants.ORDER_TYPE_NEW_ENTER);

			secTrans.setPartialCompleted(KSPConstants.ORDER_IS_NOT_PARTIAL_COMPLETED);

			// Mesajın giriş mesajı olduğunu ifade ediyor.....
			secTrans.setOpStat(KSPConstants.ORDER_STATUE_ENTER);

			secTrans.setErrorCode(ErrorConstants._0000_errorCode);

			secTrans.setRecordStatus(KSPConstants.STATUS_ACTIVE);
			if (purchasingCost != null || purchasingDate != null || sdrInvsTaxNo != null || taxRate != null) {

				MsgOrderTaxInfos msgOrderTaxInfos;

				if (spin.existsKey(TransferConstants.KT_CORRECTION_MSG_ID) && spin.existsKey(TransferConstants.KT_CORRECTION_ORDER_NO)) {
					String correctionMsgId = spin.getAsString(TransferConstants.KT_CORRECTION_MSG_ID);
					BigDecimal correctionMsgOrderNo = new BigDecimal(spin.getAsString(TransferConstants.KT_CORRECTION_ORDER_NO));

					msgOrderTaxInfos = TransferUtil.getMsgOrderTaxInfos(correctionMsgId, correctionMsgOrderNo.intValue());
				}
				else {
					msgOrderTaxInfos = new MsgOrderTaxInfos();
				}

				if (purchasingCost != null)
					msgOrderTaxInfos.setPurchasingCost(purchasingCost);

				if (purchasingDate != null)
					if (!purchasingDate.equals(""))
						msgOrderTaxInfos.setPurchasingDate(purchasingDate);

				if (sdrInvsTaxNo != null)
					msgOrderTaxInfos.setSenderInvsTaxNo(sdrInvsTaxNo);

				if (taxRate != null)
					msgOrderTaxInfos.setTaxRate(taxRate);

				msgOrderTaxInfos.setRecordStatus(KSPConstants.STATUS_ACTIVE);
				msgOrderTaxInfos.setMsgIdOid(msgIdOid);
				msgOrderTaxInfos.setMsgSeqNo(messageSequenceNumber);

				if (spin.existsKey(TransferConstants.KT_CORRECTION_MSG_ID) && spin.existsKey(TransferConstants.KT_CORRECTION_ORDER_NO))
					if (msgOrderTaxInfos.getObjid() != null)
						session.update(msgOrderTaxInfos);
					else
						session.save(msgOrderTaxInfos);
				else
					session.save(msgOrderTaxInfos);
			}

			session.saveOrUpdate(secTrans);
			session.flush();

			HibernateUtil.evict(secTrans);

			TransferUtil.call_NOTIFICATION(spin,
			        messageSequenceNumber.toString(),
			        ErrorConstants._0000_errorCode, KSPConstants.NOTIFY_SUCCESS_MESSAGE);
			
			// mesajı gönderen işlemin yetkisinin sonuna kadar devam etmesini istemiş mi ??
			if (spin.getAsString(TransferConstants.KT_PROCESS_TO_END_AUTH_FLAG).equals(TransferConstants.PROCESS_TO_END_FLAG_IS_TRUE)) {
				// KT10 mesaji ekrandan mı geliyor?
				if (spin.existsKey(TransferConstants.KT_MSG_CHANNEL)) {
					if (spin.getAsString(TransferConstants.KT_MSG_CHANNEL).equals(String.valueOf(BaseConstants.CHANNEL_SCREEN))) {
						spin.put(TransferConstants.KT_NO_NOTIFICATION, true);
					}
				}

				try {
					// Mesajı gönderenin mesajı onaylamaya yetkisi varmı ???
					// Mesajı onaylamaya yetkisi varsa onaylamaya devam edilecek..
					String msgPurpose;
					if (secTrans.getRcvMbrIdOid().equals(secTrans.getSdrMbrIdOid()))
						msgPurpose = TransferConstants.PURPOSE_CONFIRM_BETWEEN_MEMBERS_TRANS;
					else
						msgPurpose = TransferConstants.PURPOSE_CONFIRM_OUTSIDE_MEMBERS_TRANS;

					if (!(spin.existsAndNotBlank(PARAM_KEY_IS_HTR212) || spin.existsAndNotBlank(PARAM_KEY_IS_MKTR212)
							|| spin.existsAndNotBlank(PARAM_KEY_IS_SKP112) || spin.existsAndNotBlank(PARAM_KEY_IS_SKO112))) {
						TransferUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(spin.getAsString(TransferConstants.MESSAGE_SENDER_USER),
								spin.getAsString(TransferConstants.KT_SECURITY_SENDER_MEMBER),
								spin.getAsString(TransferConstants.MESSAGE_TYPE_CODE),
								msgPurpose);
					}

					MsgFunction msgFunction = new MsgFunctionModel().findByMsgFunction(msgPurpose);
					spin.put(TransferConstants.MESSAGE_FUNCTION_OID, msgFunction.getObjid());
					spin.put(TransferConstants.KT_PRIVILAGE_OK, TransferConstants.CHECK_FLAG_IS_TRUE);

					SP orderSP = new SP();
					orderSP.putAll(spin);
					orderSP.put(TransferConstants.KT_RELATED_MESSAGE_ID, spin.getAsString(TransferConstants.MESSAGE_MESSAGE_ID));
					orderSP.put("ORDER_NO", spin.getAsString("ORDER_INDEX"));
					orderSP.put("ORDER_INDEX", spin.getAsString("ORDER_INDEX"));
					orderSP.put("DESCRIPTION", "");
					orderSP.put(TransferConstants.CHECK_FLAG, TransferConstants.CHECK_FLAG_IS_FALSE);
					orderSP.setServiceName(MksServiceEnum.KT_CONFIRM_TRANSFER);

					// sadece onay işlemi yapılıyorsa emirler ayrı transactionlarda işlenecek
					ServiceExecuter.execute(orderSP);
				}
				catch (KSPException e) {
					// Yetkisi yok demektir işlemin devamına gerek yok...
					// Yetkisi olmadığı için exception throw etmiyoruz.
					if (e.getCode().equals(ErrorConstants.MY04_errorCode)) {
						MkkLogger.log(MkkLevel.WARN, null, e);
						TransferUtil.call_NOTIFICATION(spin,
						        spin.existsAndNotBlank("ORDER_INDEX") ? spin.getAsString("ORDER_INDEX") : "0",
						        e.getCode(),
						        e.getMessage());
					}
					else {
						throw e;
					}
				}
			}
			if (spin.existsKey(TransferConstants.KT_MSG_CHANNEL)) {
				if (spin.getAsString(TransferConstants.KT_MSG_CHANNEL).equals(TransferConstants.KT_CSV_MSG_CHANNEL)) {
					String csvRow = spin.getAsString("CSV_ROW");
					TransferUtil.createCSVLog(msgIdOid, messageSequenceNumber.toString(), csvRow, ErrorConstants._0000_errorCode, false);
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	private static String[] controlMbrAccNo(String sdrAccOid, String rcvaccOid, String transReason) throws KSPException {
		String[] mbrOids = new String[2];
		boolean isTranReasonCodeTTP = TransferConstants.TRANSFER_REASON_CODE_TTP.equals(transReason);

		// Sender account controls
		SP sdrAccSP = getAccountSP(sdrAccOid);
		String sdrMbrId = sdrAccSP.getAsString("MEMBER_ID");
		String sdrAccNo = sdrAccSP.getAsString("ACC_NO");
		String sdrAccClass = sdrAccSP.getAsString("ACC_CLASS");
		
		// Receiver account controls
		SP rcvAccSP = getAccountSP(rcvaccOid);
		String rcvMbrId = rcvAccSP.getAsString("MEMBER_ID");
		String rcvAccNo = rcvAccSP.getAsString("ACC_NO");
		String rcvAccClass = rcvAccSP.getAsString("ACC_CLASS");

		if (!isTranReasonCodeTTP && !(KSPConstants.BIAS_CODE.equals(sdrMbrId) && "6".equals(sdrAccClass))) {
			if (rcvAccNo.equals(TransferConstants.ACCOUNT_NO_TATMKK)) {
				if (!("1".equals(sdrAccClass) || "3".equals(sdrAccClass) || "4".equals(sdrAccClass) || "10".equals(sdrAccClass)))
					throw new KSPException(ErrorConstants.Y260_errorCode, "Gönderen hesap sınıfı 1,3,4,10 değerlerinden biri olmalıdır.");
			}
			else if (!"4".equals(sdrAccClass))
				throw new KSPException(ErrorConstants.Y247_errorCode, "Gönderen ve alan hesap sınıfı 4 olmalıdır.");
		}

		mbrOids[0] = sdrAccSP.getAsString("MBR_ID_OID");

		if (!isTranReasonCodeTTP && !(KSPConstants.BIAS_CODE.equals(rcvMbrId) && "6".equals(rcvAccClass))) {
			if (sdrAccNo.equals(TransferConstants.ACCOUNT_NO_TATMKK)) {
				if (!("1".equals(rcvAccClass) || "3".equals(rcvAccClass) || "4".equals(rcvAccClass) || "10".equals(rcvAccClass)))
					throw new KSPException(ErrorConstants.Y260_errorCode, "Gönderen hesap sınıfı 1,3,4,10 değerlerinden biri olmalıdır.");
			}
			else if (!"4".equals(rcvAccClass))
				throw new KSPException(ErrorConstants.Y247_errorCode, "Gönderen ve alan hesap sınıfı 4 olmalıdır.");
		}
	
		if (!(KSPConstants.TAKASBANK_CODE.equals(sdrMbrId) || KSPConstants.TAKASBANK_CODE.equals(rcvMbrId)))
			throw new KSPException(ErrorConstants.Y248_errorCode, "Gönderen veya alan üye TVS olmalıdır");

		mbrOids[1] = rcvAccSP.getAsString("MBR_ID_OID");

		// TransferReasonCode = 13 (Yatırımcı - TPP Teminat Amaçlı Temlik) Controls  
		if (isTranReasonCodeTTP) {
			if (sdrMbrId.equals(KSPConstants.TAKASBANK_CODE) && !("4".equals(sdrAccClass) && "1".equals(rcvAccClass)))
				throw new KSPException(ErrorConstants.Y251_errorCode, "Gönderen kurum kodu TVS ise; gönderen hesabın sınıfı 4 alan hesabın 1 olmalıdır.");

			if (rcvMbrId.equals(KSPConstants.TAKASBANK_CODE) && !("1".equals(sdrAccClass) && "4".equals(rcvAccClass)))
				throw new KSPException(ErrorConstants.Y252_errorCode, "Alan kurum kodu TVS ise; gönderen hesabın sınıfı 1 alan hesabın 4 olmalıdır.");
		}

		return mbrOids;
	}

	private static BigDecimal getReceiverRegistryNo(String invRegNoStr) throws KSPException {
		if (invRegNoStr.length() != 8)
			throw new KSPException(ErrorConstants.KT98_errorCode, "Alıcı Takas Sicil No bilgisi nümerik olmalıdır, 8 karekterden oluşmalıdır.");

		try {
			return new BigDecimal(invRegNoStr);
		}
		catch (Exception e) {
			throw new KSPException(ErrorConstants.KT98_errorCode, "Alıcı Takas Sicil No bilgisi nümerik olmalıdır, 8 karekterden oluşmalıdır.");
		}
	}
	
	private static SP getAccountSP(String accountOid) throws KSPException {
		try {
			SP accSP = new SP();
			accSP.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
			accSP.put("OID", accountOid);
			return ServiceExecuter.execute(accSP);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return new SP();
	}

	/**
	 * Depo Gün Azaltım Bildirim (DGAB) Kontrolleri
	 * 
	 * MKS3-1878	
	 * 
	 * @param senderInvestorSubAccNo
	 * @param receiverInvestorSubAccNo
	 * @param senderInvestorAccNo
	 * @param receiverInvAccNo
	 * @param micCode
	 * @throws KSPException
	 */
	private static void makeDGABValidations(String senderInvestorSubAccNo, String receiverInvestorSubAccNo, String senderMemberCode, String senderInvestorAccNo, String receiverInvAccNo, String micCode) throws KSPException {
		if (receiverInvestorSubAccNo.equals(KSPConstants.DEPO_GUN_AZALTIM_BILDIRIMI) || senderInvestorSubAccNo.equals(KSPConstants.DEPO_GUN_AZALTIM_BILDIRIMI)) {

			if (receiverInvestorSubAccNo.equals(KSPConstants.DEPO_GUN_AZALTIM_BILDIRIMI)) {
				if (!senderInvestorSubAccNo.equals(KSPConstants.SERBEST))
					throw new KSPException(ErrorConstants.KT156_errorCode, "Alan Alt Hesap DGAB ise Gönderen Alt Hesap SERB olmalıdır.");

				if (!micCode.equals(KSPConstants.MICS_ELUS))
					throw new KSPException(ErrorConstants.KT158_errorCode, "Gönderen veya alan Alt Hesap DGAB ise Kıymet için MIC ELUS olmalıdır.");
			}
				
			if (senderInvestorSubAccNo.equals(KSPConstants.DEPO_GUN_AZALTIM_BILDIRIMI)) {
				if (!receiverInvestorSubAccNo.equals(KSPConstants.SERBEST))
					throw new KSPException(ErrorConstants.KT157_errorCode, "Gönderen Alt Hesap DGAB ise Alan Alt Hesap SERB olmalıdır");

				if (!micCode.equals(KSPConstants.MICS_ELUS))
					throw new KSPException(ErrorConstants.KT158_errorCode, "Gönderen veya alan Alt Hesap DGAB ise Kıymet için MIC ELUS olmalıdır.");
			}

			if (!senderInvestorAccNo.equals(receiverInvAccNo))
				throw new KSPException(ErrorConstants.KT159_errorCode, "Gönderen veya alan alt hesap bilgisi DGAB ise, gönderen hesap ile alan hesap aynı olmalıdır.");
			
			if (!(checkAccountBelongToExcReg(senderMemberCode, senderInvestorAccNo)))
				throw new KSPException(ErrorConstants.KT160_errorCode, "Gönderen veya Alan alt hesap DGAB ise hesap no TMO sicili ile eşleşmiş olmalıdır.");
		}
	}
	
	/**
	 * 
	 * @param senderAccClass
	 * @param receiverAccClass
	 * @param secClass
	 * @param senderMember
	 * @throws KSPException
	 */
	private void validateTransferFromUphatapAccount(String senderAccClass, String receiverAccClass, String senderMbrId, String receiverMbrId, String secClass, String userType) throws KSPException {
		try {		
			if (senderAccClass.equals(KSPConstants.URUN_PIYASASI_HATALI_PORTFOY_HESABI) && !secClass.equals(KSPConstants.SECURITY_CLASS_CODE_EUS))
				throw new KSPException(ErrorConstants.TM070_errorCode, "Gönderen hesap sınıfı 61 (UPHATAP)  ise, kıymet sınıfı ELUS olmalıdır.");
			
			if (!KSPConstants.MKK_KULLANICISI.equals(userType) 
					&& senderAccClass.equals(KSPConstants.URUN_PIYASASI_HATALI_PORTFOY_HESABI) 
					&& !senderMbrId.equals(receiverMbrId))
				throw new KSPException(ErrorConstants.TM071_errorCode, "Gönderen üyenin UPHATAP hesabından başka bir üye nezdindeki yatırımcı hesabına kıymet transferi yapılamaz.");
			
			if (!KSPConstants.MKK_KULLANICISI.equals(userType) && receiverAccClass.equals(KSPConstants.URUN_PIYASASI_HATALI_PORTFOY_HESABI))
				throw new KSPException(ErrorConstants.TM069_errorCode, "Alan hesap sınıfı 61_UPHATAP hesabı olmamalıdır.");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}
	
	private static boolean checkAccountBelongToExcReg(String mbrId, String mbrAccNo) throws KSPException {
		SP serviceSP = new SP();
		serviceSP.put(PARAM_KEY_MEMBER_ID, mbrId);
		serviceSP.put(PARAM_KEY_ACC_NO   , mbrAccNo);
		serviceSP.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_MBR_ACCNO);
		SP accountSP = ServiceExecuter.execute(serviceSP);

		List<String> elusExcRefList = CacheUtil.getGeneralParamValueAsList("ELUS_EXC_REG_INFO");

		for (int i = 0; i < accountSP.getSize(PARAM_KEY_LIST); i++) {
			if (elusExcRefList.contains(accountSP.getAsString(PARAM_KEY_LIST, i, PARAM_KEY_REG_NO)))
				return true;
		}

		return false;
	}

	private String getInvestorQualificationStat(String mbrId, String accNo) throws KSPException {
		SP serviceSP = new SP();
		serviceSP.put(PARAM_KEY_MEMBER_ID, mbrId);
		serviceSP.put(PARAM_KEY_ACC_NO, accNo);
		serviceSP.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_MBR_ACCNO);
		SP accountSP = ServiceExecuter.execute(serviceSP);

		for (int i = 0; i < accountSP.getSize(PARAM_KEY_LIST); i++) {
			if (!accountSP.getAsString(PARAM_KEY_LIST, i, PARAM_KEY_QUALIFICATION_STAT).equals(KSPConstants.EVET))
				return KSPConstants.HAYIR;
		}

		return KSPConstants.EVET;
	}
	
	private void transferReasonCodeRelationControl(String senderSubAccNo, String receiverSubAccNo, String transferReasonCode) throws KSPException {
		for (TransferReasonCodeRelations state : TransferReasonCodeRelations.values()) {
			boolean isSenderOk   = state.getSender().isEmpty() ? true : state.getSender().equals(senderSubAccNo);
			boolean isReceiverOk = state.getReceiver().isEmpty() ? true : state.getReceiver().equals(receiverSubAccNo);

			List<String> transferReasonCodes = Arrays.asList(state.getTransferReasons().split(","));

			if ((transferReasonCodes.contains(transferReasonCode) && senderSubAccNo.equals(KSPConstants.SERBEST) && receiverSubAccNo.equals(KSPConstants.SERBEST))
			        || (isSenderOk && isReceiverOk && !transferReasonCodes.contains(transferReasonCode)))
				throw new KSPException(ErrorConstants.KT165_errorCode, "Gönderen ve Alan alt hesaplar arasında işlem yapılırken transfer nedeni seçimi doğru seçilmelidir.");
		}
	}

}