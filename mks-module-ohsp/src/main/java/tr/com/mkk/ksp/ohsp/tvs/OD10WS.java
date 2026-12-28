package tr.com.mkk.ksp.ohsp.tvs;

import java.util.ArrayList;

import tr.com.mkk.ksp.common.intface.ErrorConstants;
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
 * Ödünç ön teklif giriş web servis sınıfı
 *
 */
public class OD10WS {
	/**
	 * Xml message parse edilir ilgili servis çağırılır
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	public static SP processMesssage(SP spIn) throws KSPException {

		String xmlMessage = spIn.getAsString(OhspConstants.MESSAGE_XML);
		tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage mess = null;
		String orderNo = "0";

		try {
			mess = ((LoanMessageDocument) Tools.unmarshal(xmlMessage)).getLoanMessage();
		}
		catch (KSPException e) {
			OhspUtil.call_NOTIFICATIONInNewTx(spIn, "0", ErrorConstants.X001_errorCode, "Xml Format Hatası!!!");
			throw e;
		}

		String purpose = spIn.getAsString(OhspConstants.MESSAGE_PURPOSE);

		if (purpose.equals(OhspConstants.PURPOSE_PRE_OFFER_OD)) {

			int orderCount = mess.getLoanBody().getPreOfferArray().length;

			orderNo = "";
			ArrayList currorderNo = new ArrayList();
			for (int orderIndex = 0; orderIndex < orderCount; orderIndex++) {

				SP orderSP = new SP();

				try {
					currorderNo.add(orderIndex, orderNo);
					tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.PreOffer order = mess.getLoanBody()
							.getPreOfferArray(orderIndex);

					orderSP.putAll(spIn);
					orderNo = order.getOrderSeqNo().toString();

					for (int i = 0; i < currorderNo.size(); i++) {
						if (orderNo.equals(currorderNo.get(i)))
							throw new KSPException(ErrorConstants.M068_errorCode, "Order No Unique olmalıdır!!!");
					}

					orderSP.put(OhspConstants.OHSP_ORDER_INDEX, orderNo);
					orderSP.put(OhspConstants.OHSP_VALUE_DATE, order.getValueDate().toString());
					orderSP.put(OhspConstants.OHSP_LEND_MEMBER_CODE, order.getLendInstCode().toString());
					orderSP.put(OhspConstants.OHSP_LEND_INVESTOR_ACCOUNT_NO, order.getLendInvsAccNo().toString());
					orderSP.put(OhspConstants.OHSP_LEND_INVESTOR_ACCOUNT_TYPE, order.getLendInvsAccType().toString());
					orderSP.put(OhspConstants.OHSP_MIC, order.getMIC().toString());
					orderSP.put(OhspConstants.OHSP_ISIN, order.getISIN().toString());
					orderSP.put(OhspConstants.OHSP_ADDITIONAL_DEF_CODE, order.getSecAddDef().toString());
					orderSP.put(OhspConstants.OHSP_AMOUNT, order.getAmount().toString());
					orderSP.put(OhspConstants.OHSP_MATURITY_DATE, order.getMaturityDate().toString());

					orderSP.setServiceName(MksServiceEnum.PRE_OFFER_OD);

					ServiceExecuter.executeInNewTx(orderSP);

				}
				catch (Exception e) {
					if (!spIn.existsKey("MSGFROM_MAKE_CONTRACT_OD"))
						OhspUtil.call_NOTIFICATIONInNewTx(orderSP, orderNo, new KSPException(e).getCode(), new KSPException(e).getMessage());
					ExceptionHandler.throwException(e);
				}
			}

		}
		return new SP();
	}

}
