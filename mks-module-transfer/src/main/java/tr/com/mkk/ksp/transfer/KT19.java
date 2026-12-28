package tr.com.mkk.ksp.transfer;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.accesscontrol.orm.MsgFunction;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.orm.Message;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.transfer.internal.TransferConstants;
import tr.com.mkk.ksp.transfer.internal.TransferUtil;
import tr.com.mkk.ksp.transfer.orm.MsgOrderTaxInfos;
import tr.com.mkk.ksp.transfer.orm.SecTransEntry;

@Component(name = MksComponent.Transfer)
public class KT19 {

	/**
	 * KT_ISSUER_CONFIRM Kıymet transferinde Ek tanım Bağlam ve mülküyet
	 * değişiyor ise ihraccı onayına gönderilir. Bu transferlerin ihraççı
	 * tarafından onaylanması..
	 * 
	 * @param inSP
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.KT_ISSUER_CONFIRM)
	public SP issuerConfirm(SP orderSP) throws KSPException {
		Session session;
		SP outSP = new SP();
		SP receiverMemberSP = null;
		SP receiverAccountSP = null;

		try {
			session = HibernateUtil.getSession();

			// emir no
			Long orderIndex = Long.valueOf(orderSP.getAsString("ORDER_INDEX"));

			// İlgili Emir numarası
			Long relatedOrderRowNo = Long.valueOf(orderSP.getAsString("ORDER_NO"));

			// İlgili Mesaj numarası
			String relatedMessageId = orderSP.getAsString(TransferConstants.KT_RELATED_MESSAGE_ID);

			// ilgili order bilgileri alınıyor....
			SecTransEntry cancelledOrder = TransferUtil.getTransferInformation(relatedMessageId, relatedOrderRowNo.intValue());

			MsgOrderTaxInfos msgOrderTaxInfos = TransferUtil.getMsgOrderTaxInfos(relatedMessageId, relatedOrderRowNo.intValue());
			if (msgOrderTaxInfos.getPurchasingCost() != null)
				orderSP.put(TransferConstants.KT_PURCHASING_COST, msgOrderTaxInfos.getPurchasingCost().toString());
			if (msgOrderTaxInfos.getPurchasingDate() != null)
				orderSP.put(TransferConstants.KT_PURCHASING_DATE, msgOrderTaxInfos.getPurchasingDate());
			if (msgOrderTaxInfos.getTaxRate() != null)
				orderSP.put(TransferConstants.KT_TAX_RATE, msgOrderTaxInfos.getTaxRate().toString());
			if (msgOrderTaxInfos.getSenderInvsTaxNo() != null)
				orderSP.put(TransferConstants.KT_SENDER_INV_TAX_NO, msgOrderTaxInfos.getSenderInvsTaxNo());

			// İlgili emirin durum kodu "İhraççı Onay" olmalıdır.
			if (!(cancelledOrder.getOpStat().equals(KSPConstants.ORDER_STATUE_ISSUER_CONFIRM))) {
				throw new KSPException(ErrorConstants.KT147_errorCode, relatedMessageId + " mesaj numarası ve " + relatedOrderRowNo
						+ " emir numarası ile tanımlı emir sistemde başka bir işlem statüsünde bulunmaktadır");
			}

			privilageControl(orderSP);

			cancelledOrder.setIssuerConfirmMsgIdOid(orderSP.getAsString(TransferConstants.MESSAGE_MESSAGE_OID));

			boolean mix_to_cpa_transfer = true;
			// 3 işlem tipi KARMA ise
			if (cancelledOrder.getSecTransOpType().equals(KSPConstants.TRANSFER_TYPE_MIX)) {

				// Alıcı Üye Bilgileri
				receiverMemberSP = new SP();
				receiverMemberSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
				receiverMemberSP.put("OID", cancelledOrder.getRcvMbrIdOid());
				receiverMemberSP.putAll(ServiceExecuter.execute(receiverMemberSP));

				// Alıcı Hesap Bilgileri
				receiverAccountSP = new SP();
				receiverAccountSP.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
				receiverAccountSP.put("OID", cancelledOrder.getRcvInvAccNoOid());
				receiverAccountSP.putAll(ServiceExecuter.execute(receiverAccountSP));

				String investorMatch = TransferUtil.findMatchInvestorToMessage(receiverMemberSP.getAsString("MBR_ID"),
						receiverAccountSP.getAsString("ACC_NO"), cancelledOrder.getRcvTitle(), cancelledOrder.getRcvRegNo(),
						cancelledOrder.getRcvFname(), cancelledOrder.getRcvLname(), false, false);

				if (!investorMatch.equals("Y079"))
					mix_to_cpa_transfer = false;
			}

			// işlem tipi DOG veya KARMA DOG ise transfer işlemi
			// gerçekleştirilir
			if (!mix_to_cpa_transfer || cancelledOrder.getSecTransOpType().equals(KSPConstants.TRANSFER_TYPE_DIRECT)) {

				SP instruction = new SP();
				instruction.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);
				instruction.put("MKK_INST_ID", TransferUtil.getTalimatID());
				instruction.put("MKK_INST_SEQ_NO", "1");
				instruction.put("MKK_INST_DATE", new MKKDateTime(true).toDateString());
				instruction.put("MKK_INST_TIME", new MKKDateTime(false).toTimeString());
				instruction.put("MKK_INST_ADD_DEF_CODE_OID", cancelledOrder.getAddDefCodeOid());
				instruction.put("MKK_INST_AMOUNT", cancelledOrder.getTransAmount());
				instruction.put("MKK_INST_REMAINDER", cancelledOrder.getTransAmount());
				instruction.put("MKK_INST_START_DATE", new MKKDateTime(true).toDateString());
				instruction.put("MKK_INST_START_TIME", new MKKDateTime(false).toTimeString());
				instruction.put("MKK_INST_END_DATE", new MKKDateTime(true).toDateString());
				instruction.put("MKK_INST_END_TIME", KSPConstants.DEFAULT_INST_END_TIME);
				instruction.put("MKK_INST_PRIORITY", cancelledOrder.getMbrPriority());
				instruction.put("MKK_INST_ISINMIC_OID", cancelledOrder.getIsinMicOid());
				instruction.put("MKK_INST_FROM_MEMBER_OID", cancelledOrder.getSdrMbrIdOid());
				instruction.put("MKK_INST_FROM_ACC_OID", cancelledOrder.getSdrInvAccNoOid());
				instruction.put("MKK_INST_FROM_SUB_OID",
						TransferUtil.call_GET_SUBACCOUNT_SERVICE_BY_CODE(KSPConstants.TRANSFER_EDILECEK_KIYMETLER).getAsString("subAccOid"));
				instruction.put("MKK_INST_MSG_SEQ_NO", cancelledOrder.getMsgSeqNo());
				instruction.put("MKK_INST_MSG_ID_OID", cancelledOrder.getMsgIdOid());
				instruction.put("MKK_INST_CSD_PRIORITY", TransferConstants.KT_DEFAULT_CSD_PRIORITY);
				if (cancelledOrder.getImmediateTransfer().equals(KSPConstants.TRANSFER_IS_IMMEDIATE)) {
					instruction.put("MKK_INST_STATUS", KSPConstants.ANLIK);
				}
				else {
					instruction.put("MKK_INST_STATUS", KSPConstants.ILK_GIRIS);
				}

				instruction.put("MKK_INST_CODE_OID", TransferUtil.call_FIND_INSTRUCTION_CODE_OID_FROM_CODE(KSPConstants.KIYMET_TRANSFER_TALIMATI)
						.getAsString("MKK_INST_CODE_OID"));
				instruction.put("MKK_INST_PIECED", cancelledOrder.getParcaliTrans());
				instruction.put("MKK_INST_TO_MEMBER_OID", cancelledOrder.getRcvMbrIdOid());
				instruction.put("MKK_INST_TO_ACC_OID", cancelledOrder.getRcvInvAccNoOid());
				instruction.put("MKK_INST_TO_SUB_OID", cancelledOrder.getRcvInvSubaccNoOid());

				ServiceExecuter.execute(instruction);

				cancelledOrder.setOpStat(KSPConstants.ORDER_STATUE_COMPLETED);

			}
			else {
				cancelledOrder.setOpStat(KSPConstants.ORDER_STATUE_CONFIRM);
			}

			session.update(cancelledOrder);

			orderSP.putAll(TransferUtil.getNotifiInfoForRequestTransfer(cancelledOrder.getMsgIdOid(), relatedOrderRowNo.toString()));

			// Onay işleminde gönderen üyeye bildirim yapılacak..
			createNotification(orderSP, orderIndex);

			Message message = session.get(Message.class, cancelledOrder.getMsgIdOid());

			MsgFunction msgFunction = session.get(MsgFunction.class, message.getMsgFunctionOid());

			if (!StringUtils.equals(TransferConstants.PURPOSE_NEW_TRANSFER_KRD, msgFunction.getMsgFunction())) {

				// Karşı Üye onaya gittiği için karşı üyeye bildirim yapılıyor
				orderSP.put("PURPOSE", TransferConstants.PURPOSE_REQUEST_TRANSFER);
				orderSP.put("MESSAGE_ID",
						TransferUtil.call_GET_MESSAGE(new SP().put("MESSAGE_OID", cancelledOrder.getConfirmMsgIdOid())).getAsString("MESSAGE_ID"));
				createNotification(orderSP, orderIndex);
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return outSP;
	}

	/**
	 * KT_ISSUER_REJECT Kıymet transferinde Ek tanım Bağlam ve mülküyet
	 * değişiyor ise ihraccı onayına gönderilir. Bu transferlerin ihraççı veya
	 * yatırımcı kurum tarafından reddedilmesi..
	 * 
	 * @param inSP
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.KT_ISSUER_REJECT)
	public SP issuerReject(SP orderSP) throws KSPException {
		Session session;
		SP outSP = new SP();

		try {
			session = HibernateUtil.getSession();

			// emir no
			Long orderIndex = Long.valueOf(orderSP.getAsString("ORDER_INDEX"));

			// İlgili Emir numarası
			Long relatedOrderRowNo = Long.valueOf(orderSP.getAsString("ORDER_NO"));

			// İlgili Mesaj numarası
			String relatedMessageId = orderSP.getAsString(TransferConstants.KT_RELATED_MESSAGE_ID);

			// purpuse
			String msgPurpose = orderSP.getAsString(TransferConstants.MESSAGE_PURPOSE);

			// ilgili order bilgileri alınıyor....
			SecTransEntry cancelledOrder = TransferUtil.getTransferInformation(relatedMessageId, relatedOrderRowNo.intValue());

			MsgOrderTaxInfos msgOrderTaxInfos = TransferUtil.getMsgOrderTaxInfos(relatedMessageId, relatedOrderRowNo.intValue());
			if (msgOrderTaxInfos.getPurchasingCost() != null)
				orderSP.put(TransferConstants.KT_PURCHASING_COST, msgOrderTaxInfos.getPurchasingCost().toString());
			if (msgOrderTaxInfos.getPurchasingDate() != null)
				orderSP.put(TransferConstants.KT_PURCHASING_DATE, msgOrderTaxInfos.getPurchasingDate());
			if (msgOrderTaxInfos.getTaxRate() != null)
				orderSP.put(TransferConstants.KT_TAX_RATE, msgOrderTaxInfos.getTaxRate().toString());
			if (msgOrderTaxInfos.getSenderInvsTaxNo() != null)
				orderSP.put(TransferConstants.KT_SENDER_INV_TAX_NO, msgOrderTaxInfos.getSenderInvsTaxNo());

			// İlgili emirin durum kodu "İhraççı Onay" olmalıdır.
			if (!(cancelledOrder.getOpStat().equals(KSPConstants.ORDER_STATUE_ISSUER_CONFIRM))) {
				throw new KSPException(ErrorConstants.KT147_errorCode, relatedMessageId + " mesaj numarası ve " + relatedOrderRowNo
						+ " emir numarası ile tanımlı emir sistemde başka bir işlem statüsünde bulunmaktadır");
			}

			privilageControl(orderSP);

			if (TransferConstants.PURPOSE_ISSUER_REJECT_TRANS.equals(msgPurpose)) {
				cancelledOrder.setIssuerRejectMsgIdOid(orderSP.getAsString(TransferConstants.MESSAGE_MESSAGE_OID));
				cancelledOrder.setOpStat(KSPConstants.ORDER_STATUE_ISSUER_REJECT);
			}
			else if (TransferConstants.PURPOSE_BROKERAGE_CANCEL_TRANS.equals(msgPurpose)) {
				cancelledOrder.setBrokerageCancelMsgIdOid(orderSP.getAsString(TransferConstants.MESSAGE_MESSAGE_OID));
				cancelledOrder.setOpStat(KSPConstants.ORDER_STATUE_BROKERAGE_CANCEL);
			}
			else {
				ExceptionHandler.throwCSException("Yapılacak işlem belirlenemedi!..");
			}

			TransferUtil.cancelInstructionsRelatedSecTransEntries(relatedMessageId, relatedOrderRowNo.intValue());

			session.update(cancelledOrder);

			orderSP.putAll(TransferUtil.getNotifiInfoForRequestTransfer(cancelledOrder.getMsgIdOid(), relatedOrderRowNo.toString()));
			orderSP.putAll(TransferUtil.getIssuerInfoForIssConfirmRequest(cancelledOrder.getIsinMicOid()));

			// İhraccı İptal işleminde yatırımcı kuruma, yatırımcı kurum
			// iptalinde ihraccıya bildirim yapılacak..
			createNotification(orderSP, orderIndex);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return outSP;
	}

	/**
	 * İlgili mesajı gönderenin göndermeye yetkisi var mı?
	 * 
	 * @param msgPurpose
	 * @throws KSPException
	 */
	private static void privilageControl(SP orderSP) throws KSPException {
		SP privilage = new SP();
		privilage.put("USER_CODE", orderSP.getAsString(TransferConstants.MESSAGE_SENDER_USER));
		privilage.put("MSG_TYPE", KSPConstants.KIYMET_TRANSFER);
		privilage.put("MSG_PURPOSE", orderSP.getAsString("PURPOSE"));
		privilage.put("MBR_ID", orderSP.getAsString("SENDER_MEMBER"));
		TransferUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(privilage);
	}

	private static void createNotification(SP orderSP, Long orderIndex) throws KSPException {
		SP msgFuncSP = new SP();
		msgFuncSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_MSG_FUNC);
		msgFuncSP.put("MSG_FUNC_CODE", orderSP.getAsString("PURPOSE"));
		msgFuncSP = ServiceExecuter.execute(msgFuncSP);

		orderSP.put("MSG_FUNCTION_OID", msgFuncSP.getAsString("MSG_FUNC_OID"));

		TransferUtil.call_NOTIFICATION(orderSP,
				String.valueOf(orderIndex),
		        ErrorConstants._0000_errorCode, KSPConstants.NOTIFY_SUCCESS_MESSAGE);
	}
}