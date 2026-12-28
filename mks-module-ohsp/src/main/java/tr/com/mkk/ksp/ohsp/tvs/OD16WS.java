package tr.com.mkk.ksp.ohsp.tvs;

import java.math.BigDecimal;
import java.util.ArrayList;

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
 * Ödünç sözleşme gerçekleştirme sınıfı
 *
 */
public class OD16WS {
	/**
	 * Xml message parse edilir ilgili servis çağırılır
	 * 
	 * @param spIn
	 * @return
	 * @throws Exception
	 */
	public static SP processMesssage(SP spIn) throws KSPException {

		String notfMsgCode = null;
		String notfMsg = null;
		String orderNo = "0";

		String xmlMessage = spIn.getAsString(OhspConstants.MESSAGE_XML);

		tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage mess = null;
		try {
			mess = ((LoanMessageDocument) Tools.unmarshal(xmlMessage)).getLoanMessage();
		}
		catch (KSPException e) {
			OhspUtil.call_NOTIFICATIONInNewTx(spIn, "0", ErrorConstants.X001_errorCode, "Xml Format Hatası!!!");
			throw e;
		}

		String purpose = spIn.getAsString(OhspConstants.MESSAGE_PURPOSE);

		if (purpose.equals(OhspConstants.PURPOSE_MAKE_CONTRACT_OD)) {

			int orderCount = mess.getLoanBody().getMakeContractArray().length;
			BigDecimal instructionIndex = new BigDecimal(1);

			SP orderSP = new SP();
			orderNo = "";

			SP temp1SP = new SP();
			String instId = "";

			try {
				instId = HibernateUtil.sequenceGenerator("SEQ_INSTRUCTION_ID");
			}
			catch (Exception e) {
				ExceptionHandler.throwException(e);
			}

			try {
				orderNo = "";
				ArrayList currorderNo = new ArrayList();
				String orderType = "";
				int index = 0;
				for (int orderIndex = 0; orderIndex < orderCount; orderIndex++) {

					orderSP = new SP();
					currorderNo.add(orderIndex, orderNo);

					tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.MakeContract order = mess.getLoanBody()
							.getMakeContractArray(orderIndex);

					orderSP.putAll(spIn);
					orderNo = order.getOrderSeqNo().toString();
					orderType = order.getOrderType().toString();

					for (int i = 0; i < currorderNo.size(); i++) {
						if (orderNo.equals(currorderNo.get(i)))
							throw new KSPException(ErrorConstants.M068_errorCode, "Order No Unique olmalıdır!!!");
					}

					if (!(OhspConstants.OHSP_EMIR_TIPI_GERCEKLESME.equals(orderType)
							|| OhspConstants.OHSP_EMIR_TIPI_ILERI_VALORLU_SOZLESME.equals(orderType))) {

						if (index > 0)
							throw new KSPException(ErrorConstants.OD99_errorCode, "P, C, D, E emir tipi için birden fazla mesaj olmamalıdır!!!");

						orderSP.put(OhspConstants.OHSP_ORDER_INDEX, orderNo);
						orderSP.put(OhspConstants.OHSP_VALUE_DATE, order.getValueDate().toString());
						orderSP.put(OhspConstants.OHSP_MIC, order.getMIC().toString());
						orderSP.put(OhspConstants.OHSP_ISIN, order.getISIN().toString());
						orderSP.put(OhspConstants.OHSP_ADDITIONAL_DEF_CODE, order.getSecAddDef().toString());
						if (OhspConstants.OHSP_EMIR_TIPI_TALEP.equals(orderType)
								|| OhspConstants.OHSP_EMIR_TIPI_TALEP_IYILESTIRME.equals(orderType)) {

							orderSP.put(OhspConstants.OHSP_LEND_MEMBER_CODE, order.getBorrowInstCode().toString());
							orderSP.put(OhspConstants.OHSP_LEND_INVESTOR_ACCOUNT_NO, order.getBorrowInvsAccNo().toString());
							orderSP.put(OhspConstants.OHSP_LEND_INVESTOR_ACCOUNT_TYPE, order.getInvsAccType().toString());
							orderSP.put("MSGFROM_MAKE_CONTRACT_OD", "Y");
							orderSP.setServiceName(MksServiceEnum.PRE_OFFER_CONTROL_OD);
						}
						else if (OhspConstants.OHSP_EMIR_TIPI_TEKLIF_IYILESTIRME.equals(orderType)) {

							orderSP.put(OhspConstants.OHSP_LEND_MEMBER_CODE, order.getLendInstCode().toString());
							orderSP.put(OhspConstants.OHSP_LEND_INVESTOR_ACCOUNT_NO, order.getLendInvsAccNo().toString());
							orderSP.put(OhspConstants.OHSP_LEND_INVESTOR_ACCOUNT_TYPE, order.getInvsAccType().toString());
							orderSP.put("MSGFROM_MAKE_CONTRACT_OD", "Y");
							orderSP.setServiceName(MksServiceEnum.PRE_OFFER_CONTROL_OD);
						}
						else if (OhspConstants.OHSP_EMIR_TIPI_TEKLIF.equals(orderType)) {
							orderSP.put(OhspConstants.OHSP_LEND_MEMBER_CODE, order.getLendInstCode().toString());
							orderSP.put(OhspConstants.OHSP_LEND_INVESTOR_ACCOUNT_NO, order.getLendInvsAccNo().toString());
							orderSP.put(OhspConstants.OHSP_LEND_INVESTOR_ACCOUNT_TYPE, order.getInvsAccType().toString());
							orderSP.put(OhspConstants.OHSP_AMOUNT, order.getAmount().toString());
							orderSP.put(OhspConstants.OHSP_MATURITY_DATE, order.getMaturityDate().toString());
							orderSP.put("MSGFROM_MAKE_CONTRACT_OD", "Y");
							orderSP.setServiceName(MksServiceEnum.PRE_OFFER_OD);
						}

						ServiceExecuter.executeInNewTx(orderSP);

						index++;
						notfMsgCode = ErrorConstants._0000_errorCode;
						notfMsg = KSPConstants.NOTIFY_SUCCESS_MESSAGE;

						temp1SP.put("TABLO", orderIndex, "ORDER_INDEX", orderNo);
						temp1SP.put("TABLO", orderIndex, "MESSAGE_ID", spIn.get("MESSAGE_ID").toString());
						temp1SP.put("TABLO", orderIndex, "ERROR_CODE", notfMsgCode);
						temp1SP.put("TABLO", orderIndex, "ERROR_DETAILS", notfMsg);
					}
				} // end for

				currorderNo = new ArrayList();
				orderNo = "";

				for (int orderIndex = 0; orderIndex < orderCount; orderIndex++) {

					orderSP = new SP();
					currorderNo.add(orderIndex, orderNo);

					tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.MakeContract order = mess.getLoanBody()
							.getMakeContractArray(orderIndex);

					orderSP.putAll(spIn);
					orderNo = order.getOrderSeqNo().toString();
					orderType = order.getOrderType().toString();

					for (int i = 0; i < currorderNo.size(); i++) {
						if (orderNo.equals(currorderNo.get(i)))
							throw new KSPException(ErrorConstants.M068_errorCode, "Order No Unique olmalıdır!!!");
					}

					if (OhspConstants.OHSP_EMIR_TIPI_GERCEKLESME.equals(orderType)
							|| OhspConstants.OHSP_EMIR_TIPI_ILERI_VALORLU_SOZLESME.equals(orderType)) {

						orderSP.put(OhspConstants.OHSP_INSTRUCTION_NO, instId);
						orderSP.put(OhspConstants.OHSP_ORDER_INDEX, orderNo);
						orderSP.put(OhspConstants.OHSP_ORDER_TYPE, order.getOrderType().toString());
						orderSP.put(OhspConstants.OHSP_INSTRUCTION_INDEX, instructionIndex);
						orderSP.put(OhspConstants.OHSP_VALUE_DATE, order.getValueDate().toString());
						orderSP.put(OhspConstants.OHSP_LEND_MEMBER_CODE, order.getLendInstCode().toString());
						orderSP.put(OhspConstants.OHSP_LEND_INVESTOR_ACCOUNT_NO, order.getLendInvsAccNo().toString());
						orderSP.put(OhspConstants.OHSP_BORROW_MEMBER_CODE, order.getBorrowInstCode().toString());
						orderSP.put(OhspConstants.OHSP_BORROW_INVESTOR_ACCOUNT_NO, order.getBorrowInvsAccNo().toString());
						orderSP.put(OhspConstants.OHSP_MIC, order.getMIC().toString());
						orderSP.put(OhspConstants.OHSP_ISIN, order.getISIN().toString());
						orderSP.put(OhspConstants.OHSP_ADDITIONAL_DEF_CODE, order.getSecAddDef().toString());
						orderSP.put(OhspConstants.OHSP_AMOUNT, order.getAmount().toString());
						orderSP.put(OhspConstants.OHSP_CANCEL_AMOUNT, order.getCancelAmount().toString());
						orderSP.put(OhspConstants.OHSP_BLOCK_AMOUNT, order.getBlockAmount().toString());
						orderSP.put(OhspConstants.OHSP_MATURITY_DATE, order.getMaturityDate().toString());
						orderSP.put(OhspConstants.OHSP_CONTRACT_NUMBER, order.getContractNo().toString());
						orderSP.put(OhspConstants.OHSP_CONTRACT_DATE, order.getContractDate().toString());
						orderSP.put(OhspConstants.OHSP_COMMISSION, order.getCommissionRatio().toString());

						orderSP.setServiceName(MksServiceEnum.SERVICE_MAKE_CONTRACT_OD);

						SP spGv = ServiceExecuter.execute(orderSP);
						instructionIndex = spGv.get(OhspConstants.OHSP_INSTRUCTION_INDEX).toBigDecimal();
					}
				} // end for

				OhspUtil.makeNotification(orderSP, "0", ErrorConstants._0000_errorCode, KSPConstants.NOTIFY_SUCCESS_MESSAGE);

			} // end try
			catch (Exception e) {
				OhspUtil.call_NOTIFICATIONInNewTx(orderSP, orderNo, new KSPException(e).getCode(), new KSPException(e).getMessage());
				ExceptionHandler.throwException(e);
			}
		}

		return new SP();
	}

}
