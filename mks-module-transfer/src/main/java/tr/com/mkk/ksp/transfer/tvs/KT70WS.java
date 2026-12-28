/*
 * Created on 25.Şub.2004
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.transfer.tvs;

import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.transfer.internal.TransferConstants;
import tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument;

/**
 * @author cparlak
 *
 *         To change the template for this generated type comment go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
public class KT70WS {

	public static SP processMesssage(SP spIn) throws KSPException {

		tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage mess = null;
		try {
			String msgXml = spIn.getAsString("XML");
			mess = ((SecurityTransferMessageDocument) Tools.unmarshal(msgXml)).getSecurityTransferMessage();

			String purpose = spIn.getAsString("PURPOSE");

			if (purpose.equals(TransferConstants.PURPOSE_INSERT_ACCEPT_STR_MBR)) {

				int orderCount = mess.getSecurityTransferBody().getMbrStrategy().getMemberStrategyArray().length;

				for (int orderIndex = 0; orderIndex < orderCount; orderIndex++) {
					SP orderSP = new SP();
					SP spGv;

					tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.MemberStrategy order = mess
							.getSecurityTransferBody().getMbrStrategy().getMemberStrategyArray(orderIndex);

					orderSP.putAll(spIn);

					orderSP.put("ORDER_INDEX", orderIndex);
					orderSP.put("applyingMemberCode", order.getInstCode().toString());
					orderSP.put("appliedMemberCode", order.getForInstCode().toString());
					orderSP.put("CounterPartyApprovedSecurityTransferAcceptenceStrategy", order.getIsCounterAppTransfer().toString());
					orderSP.put("CounterPartyEnteredSecurityTransferAcceptenceStrategy", order.getIsCounterEnteredTransfer().toString());
					orderSP.put("DirectSecurityTransferAcceptanceStrategy", order.getIsDirectTransfer().toString());
					orderSP.put("DisplayMyCustomersNameInfoStrategy", order.getIsCustomerInfoDisplay().toString());
					orderSP.put("CounterPartyApprovedSecurityTransferAcceptanceMethodCheckStrategy",
							order.getCounterAppTransferStrategy().toString());
					orderSP.put("DirectSecurityTransferAcceptanceMethodCheckStrategy", order.getDirectTransferStrategy().toString());
					orderSP.put("MixedSecurityTransferAcceptenceStrategy", order.getIsMixedTransfer().toString());
					orderSP.put("TransactionLimit", order.getDailyTransactionLimit().toString());

					orderSP.setServiceName(MksServiceEnum.PARAMETER_MEMBER_STRATEGY);
					spGv = ServiceExecuter.executeInNewTx(orderSP);

					spGv.putAll(orderSP);

				} // end for loop
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);

		}
		return new SP();

	}
}
