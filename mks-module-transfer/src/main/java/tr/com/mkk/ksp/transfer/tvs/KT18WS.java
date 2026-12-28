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
public class KT18WS {
	public static SP processMesssage(SP spIn) throws KSPException {
		String processToEndAuthFlag = TransferConstants.PROCESS_TO_END_FLAG_IS_TRUE;

		tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage mess = null;

		String msgXml = spIn.getAsString("XML");
		mess = ((SecurityTransferMessageDocument) Tools.unmarshal(msgXml)).getSecurityTransferMessage();

		String purpose = spIn.getAsString("PURPOSE");

		if (purpose.equals(TransferConstants.PURPOSE_ACCEPT) || purpose.equals(TransferConstants.PURPOSE_CANCEL) ||
				purpose.equals(TransferConstants.PURPOSE_CONFIRM_BETWEEN_MEMBERS_TRANS)
				|| purpose.equals(TransferConstants.PURPOSE_CONFIRM_OUTSIDE_MEMBERS_TRANS) ||
				purpose.equals(TransferConstants.PURPOSE_FIRST_ACCEPT) ||
				purpose.equals(TransferConstants.PURPOSE_FIRST_REFUSE) || purpose.equals(TransferConstants.PURPOSE_REFUSE) ||
		        purpose.equals(TransferConstants.PURPOSE_SEND_TO_UPDATE) || purpose.equals(TransferConstants.PURPOSE_SEND_TO_UPDATE_WHEN_ACCEPT_OR_REFUSE)) {
			int orderCount = mess.getSecurityTransferBody().getSecurityTransfer().getProcessTransferArray().length;
			try {
				Set s = new HashSet();
				for (int i = 0; i < orderCount; i++)
					if (!s.add(mess.getSecurityTransferBody().getSecurityTransfer().getProcessTransferArray(i).getOrderSeqNo().toString()))
						throw new KSPException(ErrorConstants.M068_errorCode, "Aynı emir numarasına sahip iki emir olamaz");
				s.clear();
				SP sp = new SP();
				// Aynı mesajın emirleri tekrarlamamlıdır.
				for (int j = 0; j < orderCount; j++) {
					String relMsgId = mess.getSecurityTransferBody().getSecurityTransfer().getProcessTransferArray(j).getRelatedMsgId()
							.toString();
					String relOrderSeqNo = mess.getSecurityTransferBody().getSecurityTransfer().getProcessTransferArray(j).getRelatedOrderSeqNo()
							.toString();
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
			catch (Exception ex) {
				KSPException e = new KSPException(ex);
				TransferUtil.call_NOTIFICATION(spIn,
						"0",
						e.getCode(),
						e.getMessage());

				ExceptionHandler.throwException(e);
			}

		}
		try {

			if (purpose.equals(TransferConstants.PURPOSE_CONFIRM_BETWEEN_MEMBERS_TRANS)
					|| purpose.equals(TransferConstants.PURPOSE_CONFIRM_OUTSIDE_MEMBERS_TRANS)) {

				int orderCount = mess.getSecurityTransferBody().getSecurityTransfer().getProcessTransferArray().length;
				try {
					Set s = new HashSet();
					for (int i = 0; i < orderCount; i++)
						if (!s.add(mess.getSecurityTransferBody().getSecurityTransfer().getProcessTransferArray(i).getOrderSeqNo().toString()))
							throw new KSPException(ErrorConstants.M068_errorCode, "Aynı emir numarasına sahip iki emir olamaz");
				}
				catch (Exception ex) {
					KSPException e = new KSPException(ex);
					TransferUtil.call_NOTIFICATION(spIn,
							"0",
							e.getCode(),
							e.getMessage());

					ExceptionHandler.throwException(e);
				}
				for (int orderIndex = 0; orderIndex < orderCount; orderIndex++) {
					SP spin = new SP();

					tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.ProcessTransfer order = mess
							.getSecurityTransferBody().getSecurityTransfer().getProcessTransferArray(orderIndex);

					spin.putAll(spIn);

					spin.put(TransferConstants.KT_RELATED_MESSAGE_ID, order.getRelatedMsgId().toString());
					spin.put("ORDER_NO", order.getRelatedOrderSeqNo().toString());
					spin.put("ORDER_INDEX", order.getOrderSeqNo().toString());

					if (order.isSetExplanation()) {
						spin.put("DESCRIPTION", order.getExplanation().toString());
					}
					else {
						spin.put("DESCRIPTION", "");
					}

					spin.put(TransferConstants.KT_PROCESS_TO_END_AUTH_FLAG, processToEndAuthFlag);
					spin.put(TransferConstants.KT_SERVICE_NAME, MksServiceEnum.KT_CONFIRM_TRANSFER.toString());
					spin.setServiceName(MksServiceEnum.KT_WS_QUEUE);

					ServiceExecuter.executeInQueue(spin, JMSConstants.WEBLOGIC_JMS_TRANSFER_QUEUE);

				}
			}
			else if (purpose.equals(TransferConstants.PURPOSE_CANCEL)) {

				// PURPOSE SPECIFIC MESSAGE PROCESSING IF ANY....

				// PROCESS ORDERS.
				int orderCount = mess.getSecurityTransferBody().getSecurityTransfer().getProcessTransferArray().length;

				for (int orderIndex = 0; orderIndex < orderCount; orderIndex++) {
					SP spin = new SP();

					tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.ProcessTransfer order = mess
							.getSecurityTransferBody().getSecurityTransfer().getProcessTransferArray(orderIndex);

					spin.put(TransferConstants.KT_RELATED_MESSAGE_ID, order.getRelatedMsgId().toString());
					spin.put("ORDER_NO", order.getOrderSeqNo().toString());
					spin.put("ORDER_INDEX", order.getOrderSeqNo().toString());

					if (order.isSetExplanation()) {
						spin.put("DESCRIPTION", order.getExplanation().toString());
					}
					else {
						spin.put("DESCRIPTION", "");
					}

					spin.putAll(spIn);

					spin.put(TransferConstants.KT_FROM_TVS, true);
					spin.put(TransferConstants.KT_PROCESS_TO_END_AUTH_FLAG, processToEndAuthFlag);
					spin.put(TransferConstants.KT_SERVICE_NAME, MksServiceEnum.KT_CANCEL_TRANSFER.toString());
					spin.setServiceName(MksServiceEnum.KT_WS_QUEUE);

					ServiceExecuter.executeInQueue(spin, JMSConstants.WEBLOGIC_JMS_TRANSFER_QUEUE);

				}
			}

			else if (purpose.equals(TransferConstants.PURPOSE_SEND_TO_UPDATE)) {

				int orderCount = mess.getSecurityTransferBody().getSecurityTransfer().getProcessTransferArray().length;

				for (int orderIndex = 0; orderIndex < orderCount; orderIndex++) {
					SP spin = new SP();

					tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.ProcessTransfer order = mess
							.getSecurityTransferBody().getSecurityTransfer().getProcessTransferArray(orderIndex);

					spin.putAll(spIn);

					spin.put(TransferConstants.KT_RELATED_MESSAGE_ID, order.getRelatedMsgId().toString());
					spin.put("ORDER_NO", order.getRelatedOrderSeqNo().toString());
					spin.put("ORDER_INDEX", order.getOrderSeqNo().toString());

					if (order.isSetExplanation()) {
						spin.put("DESCRIPTION", order.getExplanation().toString());
					}
					else {
						spin.put("DESCRIPTION", "");
					}

					spin.put(TransferConstants.KT_PROCESS_TO_END_AUTH_FLAG, processToEndAuthFlag);
					spin.put(TransferConstants.KT_SERVICE_NAME, MksServiceEnum.KT_SEND_TRANSFER_TO_UPDATE.toString());
					spin.setServiceName(MksServiceEnum.KT_WS_QUEUE);

					ServiceExecuter.executeInQueue(spin, JMSConstants.WEBLOGIC_JMS_TRANSFER_QUEUE);

				}

			}
			else if (purpose.equals(TransferConstants.PURPOSE_FIRST_ACCEPT)) {
				int orderCount = mess.getSecurityTransferBody().getSecurityTransfer().getProcessTransferArray().length;

				for (int orderIndex = 0; orderIndex < orderCount; orderIndex++) {
					SP spin = new SP();

					tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.ProcessTransfer order = mess
							.getSecurityTransferBody().getSecurityTransfer().getProcessTransferArray(orderIndex);

					spin.putAll(spIn);
					spin.put(TransferConstants.KT_RELATED_MESSAGE_ID, order.getRelatedMsgId().toString());
					spin.put("ORDER_NO", order.getRelatedOrderSeqNo().toString());
					spin.put("ORDER_INDEX", order.getOrderSeqNo().toString());

					if (order.isSetExplanation()) {
						spin.put("DESCRIPTION", order.getExplanation().toString());
					}
					else {
						spin.put("DESCRIPTION", "");
					}

					spin.put(TransferConstants.KT_FROM_TVS, true);
					spin.put(TransferConstants.KT_PROCESS_TO_END_AUTH_FLAG, processToEndAuthFlag);
					spin.put(TransferConstants.KT_SERVICE_NAME, MksServiceEnum.KT_FIRST_ACCEPT_TRANSFER.toString());
					spin.setServiceName(MksServiceEnum.KT_WS_QUEUE);

					ServiceExecuter.executeInQueue(spin, JMSConstants.WEBLOGIC_JMS_TRANSFER_QUEUE);

				}
			}
			else if (purpose.equals(TransferConstants.PURPOSE_FIRST_REFUSE)) {

				int orderCount = mess.getSecurityTransferBody().getSecurityTransfer().getProcessTransferArray().length;
				for (int orderIndex = 0; orderIndex < orderCount; orderIndex++) {
					SP spin = new SP();

					tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.ProcessTransfer order = mess
							.getSecurityTransferBody().getSecurityTransfer().getProcessTransferArray(orderIndex);

					spin.putAll(spIn);
					spin.put(TransferConstants.KT_RELATED_MESSAGE_ID, order.getRelatedMsgId().toString());
					spin.put("ORDER_NO", order.getRelatedOrderSeqNo().toString());
					spin.put("ORDER_INDEX", order.getOrderSeqNo().toString());

					if (order.isSetExplanation()) {
						spin.put("DESCRIPTION", order.getExplanation().toString());
					}
					else {
						spin.put("DESCRIPTION", "");
					}

					spin.put(TransferConstants.KT_PROCESS_TO_END_AUTH_FLAG, processToEndAuthFlag);
					spin.put(TransferConstants.KT_SERVICE_NAME, MksServiceEnum.KT_FIRST_REFUSE_TRANSFER.toString());
					spin.setServiceName(MksServiceEnum.KT_WS_QUEUE);

					ServiceExecuter.executeInQueue(spin, JMSConstants.WEBLOGIC_JMS_TRANSFER_QUEUE);

				}

			}
			else if (purpose.equals(TransferConstants.PURPOSE_ACCEPT)) {

				int orderCount = mess.getSecurityTransferBody().getSecurityTransfer().getProcessTransferArray().length;

				for (int orderIndex = 0; orderIndex < orderCount; orderIndex++) {
					SP spin = new SP();

					tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.ProcessTransfer order = mess
							.getSecurityTransferBody().getSecurityTransfer().getProcessTransferArray(orderIndex);

					spin.putAll(spIn);
					spin.put(TransferConstants.KT_RELATED_MESSAGE_ID, order.getRelatedMsgId().toString());
					spin.put("ORDER_NO", order.getRelatedOrderSeqNo().toString());
					spin.put("ORDER_INDEX", order.getOrderSeqNo().toString());
					if (order.isSetExplanation()) {
						spin.put("DESCRIPTION", order.getExplanation().toString());
					}
					else {
						spin.put("DESCRIPTION", "");
					}

					spin.put(TransferConstants.KT_FROM_TVS, true);
					spin.put(TransferConstants.KT_PROCESS_TO_END_AUTH_FLAG, processToEndAuthFlag);
					spin.put(TransferConstants.KT_SERVICE_NAME, MksServiceEnum.KT_ACCEPT_TRANSFER.toString());
					spin.setServiceName(MksServiceEnum.KT_WS_QUEUE);

					ServiceExecuter.executeInQueue(spin, JMSConstants.WEBLOGIC_JMS_TRANSFER_QUEUE);

				}
			}

			else if (purpose.equals(TransferConstants.PURPOSE_SEND_TO_UPDATE_WHEN_ACCEPT_OR_REFUSE)) {

				int orderCount = mess.getSecurityTransferBody().getSecurityTransfer().getProcessTransferArray().length;

				for (int orderIndex = 0; orderIndex < orderCount; orderIndex++) {
					SP spin = new SP();

					tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.ProcessTransfer order = mess
							.getSecurityTransferBody().getSecurityTransfer().getProcessTransferArray(orderIndex);

					spin.putAll(spIn);
					spin.put(TransferConstants.KT_RELATED_MESSAGE_ID, order.getRelatedMsgId().toString());
					spin.put("ORDER_NO", order.getRelatedOrderSeqNo().toString());
					spin.put("ORDER_INDEX", order.getOrderSeqNo().toString());

					if (order.isSetExplanation()) {
						spin.put("DESCRIPTION", order.getExplanation().toString());
					}
					else {
						spin.put("DESCRIPTION", "");
					}

					spin.put(TransferConstants.KT_PROCESS_TO_END_AUTH_FLAG, processToEndAuthFlag);
					spin.put(TransferConstants.KT_SERVICE_NAME, MksServiceEnum.KT_SEND_TRANSFER_TO_UPDATE_WHEN_ACCEPT_OR_REFUSE.toString());
					spin.setServiceName(MksServiceEnum.KT_WS_QUEUE);

					ServiceExecuter.executeInQueue(spin, JMSConstants.WEBLOGIC_JMS_TRANSFER_QUEUE);

				}

			}
			else if (purpose.equals(TransferConstants.PURPOSE_REFUSE)) {

				int orderCount = mess.getSecurityTransferBody().getSecurityTransfer().getProcessTransferArray().length;

				for (int orderIndex = 0; orderIndex < orderCount; orderIndex++) {
					SP spin = new SP();

					tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.ProcessTransfer order = mess
							.getSecurityTransferBody().getSecurityTransfer().getProcessTransferArray(orderIndex);

					spin.putAll(spIn);
					spin.put(TransferConstants.KT_RELATED_MESSAGE_ID, order.getRelatedMsgId().toString());
					spin.put("ORDER_NO", order.getRelatedOrderSeqNo().toString());
					spin.put("ORDER_INDEX", order.getOrderSeqNo().toString());

					if (order.isSetExplanation()) {
						spin.put("DESCRIPTION", order.getExplanation().toString());
					}
					else {
						spin.put("DESCRIPTION", "");
					}

					spin.put(TransferConstants.KT_PROCESS_TO_END_AUTH_FLAG, processToEndAuthFlag);
					spin.put(TransferConstants.KT_SERVICE_NAME, MksServiceEnum.KT_REFUSE_TRANSFER.toString());
					spin.setServiceName(MksServiceEnum.KT_WS_QUEUE);

					ServiceExecuter.executeInQueue(spin, JMSConstants.WEBLOGIC_JMS_TRANSFER_QUEUE);

				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}
}
