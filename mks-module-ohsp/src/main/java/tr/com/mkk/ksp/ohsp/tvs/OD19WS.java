package tr.com.mkk.ksp.ohsp.tvs;

import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.ohsp.internal.OhspConstants;
import tr.com.mkk.ksp.ohsp.internal.OhspUtil;
import tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument;

/**
 * Sözleşme temdit işlemi
 * 
 * @author abesler
 *
 */
public class OD19WS implements KSPConstants, OhspConstants {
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

		if (purpose.equals(OhspConstants.PURPOSE_RENEWAL_CONTRACT_OD)) {

			int totalOrders = loanMessage.getLoanBody().getRenewalContractArray().length;

			SP contrRenewalSP = new SP();

			try {
				contrRenewalSP = new SP();

				for (int i = 0; i < totalOrders; i++) {

					tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.RenewalContract contrRenewalOrder = loanMessage
							.getLoanBody().getRenewalContractArray(i);

					contrRenewalSP.putAll(spIn);

					contrRenewalSP.put(OhspConstants.ORDER_SEQ_NO, contrRenewalOrder.getOrderSeqNo());
					contrRenewalSP.put(OhspConstants.OHSP_RENEWED_MSG_ID_OID, spIn.getAsString("MESSAGE_OID"));
					contrRenewalSP.put(OhspConstants.OHSP_RENEWED_CONTRACT_NUMBER, contrRenewalOrder.getRenewedContractNo().toString());
					contrRenewalSP.put(OhspConstants.OHSP_RENEWED_CONTRACT_DATE, contrRenewalOrder.getRenewedContractDate().toString());
					contrRenewalSP.put(OhspConstants.OHSP_CONTRACT_NUMBER, contrRenewalOrder.getContractNo().toString());
					contrRenewalSP.put(OhspConstants.OHSP_VALUE_DATE, contrRenewalOrder.getValueDate().toString());
					contrRenewalSP.put(OhspConstants.OHSP_MATURITY_DATE, contrRenewalOrder.getMaturityDate().toString());
					contrRenewalSP.put(OhspConstants.OHSP_COMMISSION, contrRenewalOrder.getCommissionRate().toString());
					contrRenewalSP.put(OhspConstants.OHSP_AMOUNT, contrRenewalOrder.getAmount().toString());
					contrRenewalSP.setServiceName(MksServiceEnum.OD_RENEW_CONTRACT);

					ServiceExecuter.execute(contrRenewalSP);
				}
			} // end try
			catch (Exception e) {
				OhspUtil.call_NOTIFICATIONInNewTx(contrRenewalSP, contrRenewalSP.getAsString(OhspConstants.ORDER_SEQ_NO), new KSPException(e).getCode(), new KSPException(e).getMessage());
				ExceptionHandler.throwException(e);
			}
		}

		return new SP();
	}

}
