package tr.com.mkk.ksp.ohsp.tvs;

import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.ohsp.OD30;
import tr.com.mkk.ksp.ohsp.internal.OhspConstants;
import tr.com.mkk.ksp.ohsp.internal.OhspUtil;
import tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument;

public class OD30WS implements KSPConstants, OhspConstants {

	/**
	 * Xml message parse edilir ilgili işlemi çağırılır
	 * 
	 * @param spIn
	 * @return
	 * @throws Exception
	 */
	public static SP processMesssage(SP spIn) throws KSPException {

		SP accRegSp = new SP();

		try {

			String xmlMessage = spIn.getAsString("XML");

			tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage loanMessage = ((LoanMessageDocument) Tools
					.unmarshal(xmlMessage)).getLoanMessage();

			int totalOrders = loanMessage.getLoanBody().getAccountRegistryInfosArray().length;

			for (int i = 0; i < totalOrders; i++) {

				tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.AccountRegistryInfos accRegInfo = loanMessage
						.getLoanBody().getAccountRegistryInfosArray(i);

				accRegSp.putAll(spIn);

				accRegSp.put("ACC_REG_LIST", i, "MEMBER_ID", accRegInfo.getInstCode());
				accRegSp.put("ACC_REG_LIST", i, "ACC_NO", accRegInfo.getInvsAccNo());
				accRegSp.put("ACC_REG_LIST", i, "ORDER_SEQ_NO", accRegInfo.getOrderSeqNo());

			}

			OD30.processAccRegInfo(accRegSp);

		}
		catch (Exception e) {
			OhspUtil.call_NOTIFICATIONInNewTx(spIn, "1", new KSPException(e).getCode(), new KSPException(e).getMessage());
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}
}
