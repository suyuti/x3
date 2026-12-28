package tr.com.mkk.ksp.ohsp.tvs;

import java.math.BigDecimal;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.ohsp.internal.OhspConstants;
import tr.com.mkk.ksp.ohsp.internal.OhspUtil;
import tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument;

/**
 * İleri valörlü sözleşme bildirim iptali
 * 
 * @author mdemir
 *
 */
public class OD28WS implements KSPConstants, OhspConstants {
	private static final String CANCEL_MSG_SEQ_NO = "1";

	/**
	 * Xml message parse edilir ilgili servis çağırılır
	 * 
	 * @param spIn
	 * @return
	 * @throws Exception
	 */
	public static SP processMesssage(SP spIn) throws KSPException {

		String xmlMessage = spIn.getAsString(OhspConstants.MESSAGE_XML);
		tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage loanMessage = null;

		try {
			loanMessage = ((LoanMessageDocument) Tools.unmarshal(xmlMessage)).getLoanMessage();
		}
		catch (KSPException e) {
			OhspUtil.call_NOTIFICATIONInNewTx(spIn, "0", ErrorConstants.X001_errorCode, "Xml Format Hatası!!!");
			throw e;
		}

		String purpose = spIn.getAsString(OhspConstants.MESSAGE_PURPOSE);

		if (purpose.equals(OhspConstants.PURPOSE_CONTRACT_CANCEL)) {

			int totalOrders = loanMessage.getLoanBody().getContractCancelArray().length;
			BigDecimal instructionIndex = new BigDecimal(1);

			SP contrCancelSP = new SP();

			String instId = "";

			try {
				instId = HibernateUtil.sequenceGenerator("SEQ_INSTRUCTION_ID");
			}
			catch (Exception e) {
				ExceptionHandler.throwException(e);
			}

			try {
				contrCancelSP = new SP();

				for (int i = 0; i < totalOrders; i++) {

					tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.ContractCancel contrCancelOrder = loanMessage
							.getLoanBody().getContractCancelArray(i);

					contrCancelSP.putAll(spIn);

					contrCancelSP.put(OhspConstants.OHSP_INSTRUCTION_NO, instId);
					contrCancelSP.put(OhspConstants.OHSP_INSTRUCTION_INDEX, instructionIndex);
					contrCancelSP.put(OhspConstants.OHSP_ORDER_INDEX, CANCEL_MSG_SEQ_NO);
					contrCancelSP.put(OhspConstants.OHSP_CANCEL_MSG_ID_OID, spIn.getAsString("MESSAGE_OID"));
					contrCancelSP.put(OhspConstants.OHSP_CONTRACT_NUMBER, contrCancelOrder.getContractNo().toString());
					contrCancelSP.put(OhspConstants.OHSP_CONTRACT_DATE, contrCancelOrder.getContractDate().toString());
					contrCancelSP.setServiceName(MksServiceEnum.OD_CANCEL_CONTRACT);

					SP spResult = ServiceExecuter.execute(contrCancelSP);
					instructionIndex = spResult.get(OhspConstants.OHSP_INSTRUCTION_INDEX).toBigDecimal();
				}
			} // end try
			catch (Exception e) {
				OhspUtil.call_NOTIFICATIONInNewTx(contrCancelSP, CANCEL_MSG_SEQ_NO, new KSPException(e).getCode(), new KSPException(e).getMessage());
				ExceptionHandler.throwException(e);
			}
		}

		return new SP();
	}

}
