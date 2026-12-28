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
public class KT72WS {

	public static SP processMesssage(SP spIn) throws KSPException {

		tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage mess = null;

		String msgXml = spIn.getAsString("XML");
		mess = ((SecurityTransferMessageDocument) Tools.unmarshal(msgXml)).getSecurityTransferMessage();

		String purpose = spIn.getAsString("PURPOSE");

		if (purpose.equals(TransferConstants.PURPOSE_NEW_DIRECT_TRANS_EXCEPTION)
				|| purpose.equals(TransferConstants.PURPOSE_CANCEL_DIRECT_TRANS_EXCEPTION)) {

			int orderCount = mess.getSecurityTransferBody().getMbrStrategy().getInvestorStrategyArray().length;

			for (int orderIndex = 0; orderIndex < orderCount; orderIndex++) {

				SP orderSP = new SP();
				SP spGv;

				try {
					tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.InvestorStrategy order = mess
							.getSecurityTransferBody().getMbrStrategy().getInvestorStrategyArray(orderIndex);

					orderSP.putAll(spIn);

					orderSP.put("ORDER_INDEX", orderIndex + 1);
					orderSP.put("MEMBER_ID", order.getMbrCode().toString());
					orderSP.put("FOR_MEMBER_ID", order.getForMbrCode().toString());
					orderSP.put("ACC_NO", order.getAccNo().toString());
					orderSP.setServiceName(MksServiceEnum.PARAMETER_ADD_DIRECT_TRANS_EXCP);
					spGv = ServiceExecuter.executeInNewTx(orderSP);

					spGv.putAll(orderSP);

				}
				catch (Exception e) {
					ExceptionHandler.throwException(e);
				}
			}
		}

		return new SP();
	}

}
