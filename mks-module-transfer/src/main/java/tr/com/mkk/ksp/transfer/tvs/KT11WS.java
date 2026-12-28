/*
 * Created on 25.Şub.2004
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.transfer.tvs;

import java.util.HashSet;
import java.util.Set;

import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.transfer.internal.TransferConstants;
import tr.com.mkk.ksp.transfer.internal.TransferUtil;
import tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument;

/**
 * @author dcopur
 *
 *         To change the template for this generated type comment go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
public class KT11WS {
	public static SP processMesssage(SP spIn) throws KSPException {

		String processToEndAuthFlag = TransferConstants.PROCESS_TO_END_FLAG_IS_TRUE;
		tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage mess = null;

		String msgXml = spIn.getAsString("XML");
		mess = ((SecurityTransferMessageDocument) Tools.unmarshal(msgXml)).getSecurityTransferMessage();

		String purpose = spIn.getAsString("PURPOSE");

		if (purpose.equals(TransferConstants.PURPOSE_TRANS_CANCEL_REQUEST)) {
			// PURPOSE SPECIFIC MESSAGE PROCESSING IF ANY....

			// PROCESS ORDERS.
			int orderCount = mess.getSecurityTransferBody().getSecurityTransfer().getCancelRequestOrderArray().length;
			// Before process each order, detect whether duplicate record
			// exists.
			try {
				Set s = new HashSet();
				for (int i = 0; i < orderCount; i++)
					if (!s.add(mess.getSecurityTransferBody().getSecurityTransfer().getCancelRequestOrderArray(i).getOrderSeqNo().toString()))
						throw new KSPException(ErrorConstants.M068_errorCode, "Aynı emir numarasına sahip iki emir olamaz");

				// Aynı mesajın emirleri tekrarlamamlıdır.
				SP sp = new SP();
				for (int j = 0; j < orderCount; j++) {
					String relMsgId = mess.getSecurityTransferBody().getSecurityTransfer().getCancelRequestOrderArray(j).getRelatedMsgId()
							.toString();
					String relOrderSeqNo = mess.getSecurityTransferBody().getSecurityTransfer().getCancelRequestOrderArray(j)
							.getRelatedOrderSeqNo().toString();
					if (!sp.existsKey(relMsgId)) {
						sp.put(relMsgId, relOrderSeqNo);
					}
					else {
						if (sp.getAsString(relMsgId).equals(relOrderSeqNo)) {
							throw new KSPException(ErrorConstants.M068_errorCode, "Aynı emir numarasına sahip iki emir olamaz");
						}
					}
				}
			}
			catch (KSPException e) {
				// Notification'a bildirim yapılacak...
				TransferUtil.call_NOTIFICATION(spIn,
						"0",
						e.getCode(),
						e.getMessage());

				ExceptionHandler.throwException(e);
			}
			catch (Exception e) {
				// Notification'a bildirim yapılacak...
				TransferUtil.call_NOTIFICATION(spIn,
						"0",
						new KSPException(e).getCode(),
						new KSPException(e).getMessage());

				ExceptionHandler.throwException(e);
			}

			// Process Each Order
			for (int orderIndex = 0; orderIndex < orderCount; orderIndex++) {

				// Mesaja ilişkin bilgiler
				SP orderSP = new SP();

				try {
					tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.CancelRequestOrder order = mess
							.getSecurityTransferBody().getSecurityTransfer().getCancelRequestOrderArray(orderIndex);

					orderSP.putAll(spIn);
					orderSP.put("ORDER_INDEX", order.getOrderSeqNo().toString());
					orderSP.put(TransferConstants.KT_RELATED_MESSAGE_ID, order.getRelatedMsgId().toString());
					orderSP.put("ORDER_NO", order.getRelatedOrderSeqNo().toString());
					if (order.getExplanation() != null) {
						orderSP.put("DESCRIPTION", order.getExplanation().toString());
					}
					// orderSP.put("AMOUNT", order.getAmount().toString());
					orderSP.put("PARTIAL_CANCEL", order.getIsCompletedPartCancel().toString());

					orderSP.put(TransferConstants.KT_PROCESS_TO_END_AUTH_FLAG, processToEndAuthFlag);
					orderSP.put(TransferConstants.KT_SERVICE_NAME, MksServiceEnum.KT_TRANSFER_CANCEL_REQUEST.toString());
					orderSP.setServiceName(MksServiceEnum.KT_WS_QUEUE);

					ServiceExecuter.executeInQueue(orderSP, JMSConstants.WEBLOGIC_JMS_TRANSFER_QUEUE);

				}

				catch (Exception e) {
					ExceptionHandler.throwException(e);
				}

			}

		}

		return new SP();
	}

}
