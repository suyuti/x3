package tr.com.mkk.ksp.transfer.tvs;

/*
 * Created on 25.Şub.2004
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
import java.util.HashSet;
import java.util.Set;

import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.BaseConstants;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.transfer.internal.TransferConstants;
import tr.com.mkk.ksp.transfer.internal.TransferUtil;
import tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

public class KT10WS {
	public static SP processMesssage(SP spIn) throws KSPException {
		// Mesaja ilişkin bilgiler
		SP orderSP = new SP();

		// mesajı göndere kişi işlemin yetkisinin sonuna kadar devam etmesini
		// istemiş mi?
		String processToEndAuthFlag = TransferConstants.PROCESS_TO_END_FLAG_IS_TRUE;

		// Get Message
		String msgXml = spIn.getAsString("XML");
		tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage mess = ((SecurityTransferMessageDocument) Tools
				.unmarshal(msgXml)).getSecurityTransferMessage();

		String purpose = spIn.getAsString("PURPOSE");
		String senderRef = spIn.existsKey(TransferConstants.KT_SENDER_REF) ? spIn.getAsString(TransferConstants.KT_SENDER_REF) : "";

		if (purpose.equals(TransferConstants.PURPOSE_NEW_TRANSFER)) {
			orderSP.putAll(spIn);
			// PURPOSE SPECIFIC MESSAGE PROCESSING IF ANY....
			// PROCESS ORDERS.
			int orderCount = mess.getSecurityTransferBody().getSecurityTransfer().getTransferEntryArray().length;

			// Before process each order, detect whether duplicate record
			// exists.
			anyDuplicateRecord(mess.getSecurityTransferBody().getSecurityTransfer(), orderSP);

			// Process Each Order
			for (int orderIndex = 0; orderIndex < orderCount; orderIndex++) {
				String orderNo = "";
				try {
					tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.TransferEntry order = mess
							.getSecurityTransferBody().getSecurityTransfer().getTransferEntryArray(orderIndex);

					// Order'dan bağımsız olarak alınan bilgiler..
					orderSP.put(TransferConstants.KT_TRANSFER_TYPE, order.getProcessType().toString());
					orderSP.put(TransferConstants.KT_TRANSFER_DATE, order.getTransferDate().toString()); // Transfer
																											// günü
																											// günün
																											// tarihi
					orderSP.put(TransferConstants.KT_VALOR_DATE, order.getValueDate().toString());
					orderSP.put(TransferConstants.KT_SECURITY_SENDER_MEMBER, order.getSendInstCode().toString());
					orderSP.put(TransferConstants.KT_SECURITY_SENDER_MEMBER_REFERENCE, order.getSendInstDesc().toString());
					orderSP.put(TransferConstants.KT_SECURITY_SENDER_INVESTOR_ACCOUNT_NUMBER, order.getSendInvsAccNo().toString());
					orderSP.put(TransferConstants.KT_SECURITY_SENDER_INVESTOR_SUB_ACCOUNT_NUMBER, order.getSendInvsSubAccNo().toString());

					if (order.isSetRcvInstRef()) {
						orderSP.put(TransferConstants.KT_SECURITY_SENDER_INVESTOR_REFERENCE, order.getSendInvsRef().toString());
					}

					if (order.isSetSendInvsRefKey()) {
						orderSP.put(TransferConstants.KT_SECURITY_SENDER_INVESTOR_KEY, order.getSendInvsRefKey().toString());
					}

					orderSP.put(TransferConstants.KT_SECURITY_SENDER_MEMBER_DESCRIPTION, order.getSendInstDesc().toString());
					orderSP.put(TransferConstants.KT_SECURITY_SENDER_INVESTOR_DESCRIPTION, order.getSendInvsDesc().toString());
					orderSP.put(TransferConstants.KT_SECURITY_RECEIVER_MEMBER_ID, order.getRcvInstCode().toString());
					if (order.isSetRcvInstRef()) {
						orderSP.put(TransferConstants.KT_SECURITY_RECEIVER_INVESTOR_REFERENCE, order.getRcvInstRef().toString());
					}

					if (order.isSetRcvInvsAccNo()) {
						orderSP.put(TransferConstants.KT_SECURITY_RECEIVER_INVESTOR_ACCOUNT_NO, order.getRcvInvsAccNo().toString());
					}

					if (order.isSetRcvInvsSubAccNo()) {
						orderSP.put(TransferConstants.KT_SECURITY_RECEIVER_INVESTOR_SUB_ACCOUNT_NO, order.getRcvInvsSubAccNo().toString());
					}

					if (order.isSetRcvInvsName()) {
						orderSP.put(TransferConstants.KT_SECURITY_RECEIVER_INVESTOR_NAME, order.getRcvInvsName().toString());
					}

					if (order.isSetRcvInvsSurname()) {
						orderSP.put(TransferConstants.KT_SECURITY_RECEIVER_INVESTOR_SURNAME, order.getRcvInvsSurname().toString());
					}

					if (order.isSetRcvInvsTitle()) {
						orderSP.put(TransferConstants.KT_SECURITY_RECEIVER_INVESTOR_TITLE, order.getRcvInvsTitle().toString());
					}

					if (order.isSetRcvInvsRegNo()) {
						orderSP.put(TransferConstants.KT_SECURITY_RECEIVER_INVESTOR_REGISTRATION_NUMBER, order.getRcvInvsRegNo().toString());
					}

					orderSP.put(TransferConstants.KT_TRANSFER_REASON, order.getReasonCode().toString());
					orderSP.put(TransferConstants.KT_TRANSFER_BLOCKAGE_CODE, order.getBlockageCode().toString());
					orderSP.put(TransferConstants.KT_TRANSFER_EXPIRY_DATE, order.getExpiryDate().toString());

					if (order.isSetIsPieceBlockage()) {
						orderSP.put(TransferConstants.KT_TRANSFER_PARTIAL_BLOCKAGE, order.getIsPieceBlockage().toString());
					}
					else {
						orderSP.put(TransferConstants.KT_TRANSFER_PARTIAL_BLOCKAGE, KSPConstants.TRANSFER_IS_NOT_PARTIAL_BLOCKAGE);
					}

					if (order.getEarliestExecutionTime().toString().equals("")) {
						orderSP.put(TransferConstants.KT_FIRST_EXECUTION_TIME, KSPConstants.DEFAULT_INST_START_TIME);
					}
					else {
						orderSP.put(TransferConstants.KT_FIRST_EXECUTION_TIME, order.getEarliestExecutionTime().toString());
					}
					if (order.getLastExecutionTime().toString().equals("")) {
						orderSP.put(TransferConstants.KT_LAST_EXECUTION_TIME, KSPConstants.DEFAULT_INST_END_TIME);
					}
					else {
						orderSP.put(TransferConstants.KT_LAST_EXECUTION_TIME, order.getLastExecutionTime().toString());
					}

					if (order.isSetIsPieceTransfer()) {
						orderSP.put(TransferConstants.KT_TRANSFER_PARTIAL_TRANSFER, order.getIsPieceTransfer().toString());
					}
					else {
						orderSP.put(TransferConstants.KT_TRANSFER_PARTIAL_TRANSFER, KSPConstants.TRANSFER_IS_NOT_PARTIAL_TRANSFER);
					}

					if (order.isSetIsGuaranteed()) {
						orderSP.put(TransferConstants.KT_GUARANTEE_TRANSFER, order.getIsGuaranteed().toString());
					}
					else {
						orderSP.put(TransferConstants.KT_GUARANTEE_TRANSFER, KSPConstants.TRANSFER_IS_NOT_GUARANTEED);
					}

					if (order.isSetIsImmediateOrder()) {
						orderSP.put(TransferConstants.KT_IMMEDIATE_TRANSFER, order.getIsImmediateOrder().toString());
					}
					else {
						orderSP.put(TransferConstants.KT_IMMEDIATE_TRANSFER, KSPConstants.TRANSFER_IS_NOT_GUARANTEED);
					}

					if (order.getPriority() == 0) {
						orderSP.put(TransferConstants.KT_PRIORITY, "50");
					}
					else {
						orderSP.put(TransferConstants.KT_PRIORITY, order.getPriority());
					}
					orderNo = order.getOrderSeqNo().toString();

					orderSP.put("ORDER_INDEX", orderNo);
					orderSP.put(TransferConstants.KT_SECURITY_MIC_CODE, order.getMIC().toString());
					orderSP.put(TransferConstants.KT_SECURITY_ISIN_CODE, order.getISIN().toString());
					orderSP.put(TransferConstants.KT_SECURITY_ADD_DEF_CODE, order.getSecAddDef().toString());
					orderSP.put(TransferConstants.KT_TRANSFER_AMOUNT, order.getAmount().toString());

					// GELİR VERGİSİ DEĞİŞKENLERİ
					if (order.isSetPurchasingDate())
						orderSP.put(TransferConstants.KT_PURCHASING_DATE, order.getPurchasingDate().toString());
					if (order.isSetPurchasingCost())
						orderSP.put(TransferConstants.KT_PURCHASING_COST, order.getPurchasingCost().toString());
					if (order.isSetSendInvsTaxNo())
						orderSP.put(TransferConstants.KT_SENDER_INV_TAX_NO, order.getSendInvsTaxNo().toString());
					if (order.isSetTaxRate())
						orderSP.put(TransferConstants.KT_TAX_RATE, order.getTaxRate().toString());

					orderSP.put(TransferConstants.KT_PROCESS_TO_END_AUTH_FLAG, processToEndAuthFlag);
					orderSP.put(TransferConstants.KT_SERVICE_NAME, MksServiceEnum.KT_NEW_TRANSFER.toString());
					orderSP.put(TransferConstants.KT_MSG_CHANNEL, String.valueOf(BaseConstants.CHANNEL_MOM));
					orderSP.put(TransferConstants.KT_FROM_TVS, true);
					orderSP.setServiceName(MksServiceEnum.KT_NEW_TRANSFER);

					ServiceExecuter.executeInNewTx(orderSP);
				}
				catch (Exception e) {
					MkkLogger.log(MkkLevel.WARN, "Error occured for senderRef : " + senderRef, e);
				}
			}
		}
		else if (TransferConstants.PURPOSE_NEW_TRANSFER_KRD.equals(purpose)) {

			orderSP.putAll(spIn);
			tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer st = mess
					.getSecurityTransferBody().getSecurityTransfer();

			anyDuplicateRecord(st, orderSP);
			processEachOrder(st, orderSP);

		}
		else if (purpose.equals(TransferConstants.PURPOSE_UPDATE_TRANSFER)) {
			// PURPOSE SPECIFIC MESSAGE PROCESSING IF ANY....
			// PROCESS ORDERS.
			int orderCount = mess.getSecurityTransferBody().getSecurityTransfer().getTransferEntryArray().length;
			// Process Each Order
			for (int orderIndex = 0; orderIndex < orderCount; orderIndex++) {
				String orderNo = "0";
				try {
					tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.TransferEntry order = mess
							.getSecurityTransferBody().getSecurityTransfer().getTransferEntryArray(orderIndex);

					orderSP.putAll(spIn);
					// Order'dan bağımsız olarak alınan bilgiler..
					orderSP.put(TransferConstants.KT_TRANSFER_TYPE, order.getProcessType().toString());
					orderSP.put(TransferConstants.KT_TRANSFER_DATE, order.getTransferDate().toString()); // Transfer
																											// günü
																											// günün
																											// tarihi
					orderSP.put(TransferConstants.KT_VALOR_DATE, order.getValueDate().toString());
					orderSP.put(TransferConstants.KT_SECURITY_SENDER_MEMBER, order.getSendInstCode().toString());
					orderSP.put(TransferConstants.KT_SECURITY_SENDER_INVESTOR_ACCOUNT_NUMBER, order.getSendInvsAccNo().toString());
					orderSP.put(TransferConstants.KT_SECURITY_SENDER_INVESTOR_SUB_ACCOUNT_NUMBER, order.getSendInvsSubAccNo().toString());

					if (order.isSetSendInvsRef()) {
						orderSP.put(TransferConstants.KT_SECURITY_SENDER_INVESTOR_REFERENCE, order.getSendInvsRef().toString());
					}

					if (order.isSetSendInvsRefKey()) {
						orderSP.put(TransferConstants.KT_SECURITY_SENDER_INVESTOR_KEY, order.getSendInvsRefKey().toString());
					}

					orderSP.put(TransferConstants.KT_SECURITY_SENDER_MEMBER_DESCRIPTION, order.getSendInstDesc().toString());
					orderSP.put(TransferConstants.KT_SECURITY_SENDER_INVESTOR_DESCRIPTION, order.getSendInvsDesc().toString());
					orderSP.put(TransferConstants.KT_SECURITY_RECEIVER_MEMBER_ID, order.getRcvInstCode().toString());
					if (order.isSetRcvInvsAccNo()) {
						orderSP.put(TransferConstants.KT_SECURITY_RECEIVER_INVESTOR_ACCOUNT_NO, order.getRcvInvsAccNo().toString());
					}

					if (order.isSetRcvInvsSubAccNo()) {
						orderSP.put(TransferConstants.KT_SECURITY_RECEIVER_INVESTOR_SUB_ACCOUNT_NO, order.getRcvInvsSubAccNo().toString());
					}

					if (order.isSetRcvInvsName()) {
						orderSP.put(TransferConstants.KT_SECURITY_RECEIVER_INVESTOR_NAME, order.getRcvInvsName().toString());
					}

					if (order.isSetRcvInvsSurname()) {
						orderSP.put(TransferConstants.KT_SECURITY_RECEIVER_INVESTOR_SURNAME, order.getRcvInvsSurname().toString());
					}

					if (order.isSetRcvInvsTitle()) {
						orderSP.put(TransferConstants.KT_SECURITY_RECEIVER_INVESTOR_TITLE, order.getRcvInvsTitle().toString());
					}

					if (order.isSetRcvInvsRegNo()) {
						orderSP.put(TransferConstants.KT_SECURITY_RECEIVER_INVESTOR_REGISTRATION_NUMBER, order.getRcvInvsRegNo().toString());
					}

					if (order.isSetRcvInstRef()) {
						orderSP.put(TransferConstants.KT_SECURITY_RECEIVER_INVESTOR_REFERENCE, order.getRcvInstRef().toString());
					}

					orderSP.put(TransferConstants.KT_TRANSFER_REASON, order.getReasonCode().toString());
					orderSP.put(TransferConstants.KT_TRANSFER_BLOCKAGE_CODE, order.getBlockageCode().toString());
					orderSP.put(TransferConstants.KT_TRANSFER_EXPIRY_DATE, order.getExpiryDate().toString());

					if (order.isSetIsPieceBlockage()) {
						orderSP.put(TransferConstants.KT_TRANSFER_PARTIAL_BLOCKAGE, order.getIsPieceBlockage().toString());
					}
					else {
						orderSP.put(TransferConstants.KT_TRANSFER_PARTIAL_BLOCKAGE, KSPConstants.TRANSFER_IS_NOT_PARTIAL_BLOCKAGE);
					}

					if (order.getEarliestExecutionTime().toString().equals("")) {
						orderSP.put(TransferConstants.KT_FIRST_EXECUTION_TIME, KSPConstants.DEFAULT_INST_START_TIME);
					}
					else {
						orderSP.put(TransferConstants.KT_FIRST_EXECUTION_TIME, order.getEarliestExecutionTime().toString());
					}
					if (order.getLastExecutionTime().toString().equals("")) {
						orderSP.put(TransferConstants.KT_LAST_EXECUTION_TIME, KSPConstants.DEFAULT_INST_END_TIME);
					}
					else {
						orderSP.put(TransferConstants.KT_LAST_EXECUTION_TIME, order.getLastExecutionTime().toString());
					}

					if (order.isSetIsPieceTransfer()) {
						orderSP.put(TransferConstants.KT_TRANSFER_PARTIAL_TRANSFER, order.getIsPieceTransfer().toString());
					}
					else {
						orderSP.put(TransferConstants.KT_TRANSFER_PARTIAL_TRANSFER, KSPConstants.TRANSFER_IS_NOT_PARTIAL_TRANSFER);
					}

					if (order.isSetIsGuaranteed()) {
						orderSP.put(TransferConstants.KT_GUARANTEE_TRANSFER, order.getIsGuaranteed().toString());
					}
					else {
						orderSP.put(TransferConstants.KT_GUARANTEE_TRANSFER, KSPConstants.TRANSFER_IS_NOT_GUARANTEED);
					}

					if (order.isSetIsImmediateOrder()) {
						orderSP.put(TransferConstants.KT_IMMEDIATE_TRANSFER, order.getIsImmediateOrder().toString());
					}
					else {
						orderSP.put(TransferConstants.KT_IMMEDIATE_TRANSFER, KSPConstants.TRANSFER_IS_NOT_GUARANTEED);
					}

					if (order.getPriority() == 0) {
						orderSP.put(TransferConstants.KT_PRIORITY, "50");
					}
					else {
						orderSP.put(TransferConstants.KT_PRIORITY, order.getPriority());
					}

					if (order.isSetRelatedMsgId()) {
						orderSP.put(TransferConstants.KT_CORRECTION_MSG_ID, order.getRelatedMsgId().toString());
					}

					if (order.isSetRelatedOrderSeqNo()) {
						orderSP.put(TransferConstants.KT_CORRECTION_ORDER_NO, order.getRelatedOrderSeqNo().toString());
					}

					orderNo = order.getOrderSeqNo().toString();
					orderSP.put("ORDER_NO", orderNo);
					orderSP.put("ORDER_INDEX", orderNo);
					orderSP.put(TransferConstants.KT_SECURITY_MIC_CODE, order.getMIC().toString());
					orderSP.put(TransferConstants.KT_SECURITY_ISIN_CODE, order.getISIN().toString());
					orderSP.put(TransferConstants.KT_SECURITY_ADD_DEF_CODE, order.getSecAddDef().toString());
					orderSP.put(TransferConstants.KT_TRANSFER_AMOUNT, order.getAmount().toString());

					// GELİR VERGİSİ DEĞİŞKENLERİ
					if (order.isSetPurchasingDate())
						orderSP.put(TransferConstants.KT_PURCHASING_DATE, order.getPurchasingDate().toString());
					if (order.isSetPurchasingCost())
						orderSP.put(TransferConstants.KT_PURCHASING_COST, order.getPurchasingCost().toString());
					if (order.isSetSendInvsTaxNo())
						orderSP.put(TransferConstants.KT_SENDER_INV_TAX_NO, order.getSendInvsTaxNo().toString());
					if (order.isSetTaxRate())
						orderSP.put(TransferConstants.KT_TAX_RATE, order.getTaxRate().toString());

					orderSP.put(TransferConstants.KT_PROCESS_TO_END_AUTH_FLAG, processToEndAuthFlag);
					orderSP.put(TransferConstants.KT_SERVICE_NAME, MksServiceEnum.KT_NEW_TRANSFER.toString());
					orderSP.setServiceName(MksServiceEnum.KT_WS_QUEUE);
					orderSP.put(TransferConstants.KT_FROM_TVS, true);

					ServiceExecuter.executeInNewTx(orderSP);
				}
				catch (Exception e) {
					MkkLogger.log(MkkLevel.WARN, "Error occured for senderRef : " + senderRef, e);
				}
			}
		}
		return new SP();
	}

	private static void processEachOrder(
			tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer st,
			SP orderSP) throws KSPException {
		int orderCount = st.getTransferEntryCreditArray().length;
		String senderRef = orderSP.existsKey(TransferConstants.KT_SENDER_REF) ? orderSP.getAsString(TransferConstants.KT_SENDER_REF) : "";
		// Process Each Order
		for (int orderIndex = 0; orderIndex < orderCount; orderIndex++) {
			String orderNo = "";
			try {
				tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.TransferEntryCredit order = st
						.getTransferEntryCreditArray(orderIndex);
				orderNo = order.getOrderSeqNo().toString();
				orderSP.put("ORDER_INDEX", orderNo);
				orderSP.put(TransferConstants.KT_TRANSFER_DATE, order.getTransferDate().toString()); // Transfer
																										// günü
																										// günün
																										// tarihi
				orderSP.put(TransferConstants.KT_SECURITY_SENDER_MEMBER_ID, order.getSendInstCode().toString());
				orderSP.put(TransferConstants.KT_SECURITY_SENDER_INVESTOR_ACCOUNT_NUMBER, order.getSendInvsAccNo().toString());
				orderSP.put(TransferConstants.KT_SECURITY_SENDER_INVESTOR_SUB_ACCOUNT_NUMBER, order.getSendInvsSubAccNo().toString());
				orderSP.put(TransferConstants.KT_SECURITY_SENDER_MEMBER_DESCRIPTION, order.getSendInstDesc().toString());
				orderSP.put(TransferConstants.KT_SECURITY_RECEIVER_MEMBER_ID, order.getRcvInstCode().toString());
				orderSP.put(TransferConstants.KT_SECURITY_RECEIVER_INVESTOR_ACCOUNT_NO, order.getRcvInvsAccNo().toString());
				orderSP.put(TransferConstants.KT_SECURITY_RECEIVER_INVESTOR_SUB_ACCOUNT_NO, order.getRcvInvsSubAccNo().toString());
				orderSP.put(TransferConstants.KT_SECURITY_MIC_CODE, order.getMIC().toString());
				orderSP.put(TransferConstants.KT_SECURITY_ISIN_CODE, order.getISIN().toString());
				orderSP.put(TransferConstants.KT_SECURITY_ADD_DEF_CODE, order.getSecAddDef().toString());
				orderSP.put(TransferConstants.KT_TRANSFER_AMOUNT, order.getAmount().toString());

				// GELİR VERGİSİ DEĞİŞKENLERİ
				if (order.isSetPurchasingDate())
					orderSP.put(TransferConstants.KT_PURCHASING_DATE, order.getPurchasingDate().toString());
				if (order.isSetPurchasingCost())
					orderSP.put(TransferConstants.KT_PURCHASING_COST, order.getPurchasingCost().toString());
				if (order.isSetSendInvsTaxNo())
					orderSP.put(TransferConstants.KT_SENDER_INV_TAX_NO, order.getSendInvsTaxNo().toString());
				if (order.isSetTaxRate())
					orderSP.put(TransferConstants.KT_TAX_RATE, order.getTaxRate().toString());

				orderSP.put(TransferConstants.KT_SERVICE_NAME, MksServiceEnum.KT_NEW_TRANSFER_CREDIT.toString());
				orderSP.put(TransferConstants.KT_MSG_CHANNEL, String.valueOf(BaseConstants.CHANNEL_MOM));

				orderSP.put(TransferConstants.KT_TRANSFER_REASON, order.getReasonCode() != null ? order.getReasonCode() : "");

				orderSP.setServiceName(MksServiceEnum.KT_NEW_TRANSFER_CREDIT);

				ServiceExecuter.executeInQueue(orderSP, JMSConstants.WEBLOGIC_JMS_TRANSFER_QUEUE);

			}
			catch (Exception e) {
				// Notification'a bildirim yapılacak...
				TransferUtil.call_NOTIFICATION(orderSP,
						"0",
						new KSPException(e).getCode(),
						new KSPException(e).getMessage());
				ExceptionHandler.throwException(e);
			}
		}
	}

	private static void anyDuplicateRecord(
			tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer securityTransferAsChoice,
			SP orderSP) throws KSPException {
		int orderCount = 0;
		tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.TransferEntry trEntries[] = null;
		tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.TransferEntryCredit trKrdEntries[] = null;
		if (securityTransferAsChoice.getTransferEntryCreditArray().length > 0) {
			orderCount = securityTransferAsChoice.getTransferEntryCreditArray().length;
			trKrdEntries = securityTransferAsChoice.getTransferEntryCreditArray();
		}
		else if (securityTransferAsChoice.getTransferEntryArray().length > 0) {
			orderCount = securityTransferAsChoice.getTransferEntryArray().length;
			trEntries = securityTransferAsChoice.getTransferEntryArray();
		}

		try {
			Set s = new HashSet();
			for (int i = 0; i < orderCount; i++)
				if (!s.add(trEntries != null ? trEntries[i].getOrderSeqNo().toString() : trKrdEntries[i].getOrderSeqNo().toString()))
					throw new KSPException(ErrorConstants.M068_errorCode, "Aynı emir numarasına sahip iki emir olamaz");
		}
		catch (KSPException e) {
			ExceptionHandler.throwException(e);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

	}
}
