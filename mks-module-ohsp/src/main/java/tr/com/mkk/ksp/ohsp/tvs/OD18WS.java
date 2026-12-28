package tr.com.mkk.ksp.ohsp.tvs;

import java.math.BigDecimal;
import java.util.ArrayList;

import tr.com.mkk.dao.util.HibernateUtil;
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
 * Ödünç sözleşme kapama web servis sınıfı
 *
 */
public class OD18WS {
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
		String messageFuncOid = spIn.getAsString(OhspConstants.MSG_FUNCTION_OID);

		if (purpose.equals(OhspConstants.PURPOSE_CONTRACT_CLOSE_OD)) {

			int orderCount = mess.getLoanBody().getMakeContractCloseArray().length;
			BigDecimal instructionIndex = new BigDecimal(1);

			String instId = "";
			try {
				instId = HibernateUtil.sequenceGenerator("SEQ_INSTRUCTION_ID");

			}
			catch (Exception e) {
				ExceptionHandler.throwException(e);
			}

			orderNo = "";
			ArrayList<String> currorderNo = new ArrayList<String>();
			for (int orderIndex = 0; orderIndex < orderCount; orderIndex++) {

				SP orderSP = new SP();

				try {
					currorderNo.add(orderIndex, orderNo);
					tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.MakeContractClose order = mess.getLoanBody()
							.getMakeContractCloseArray(orderIndex);

					orderSP.putAll(spIn);
					orderNo = order.getOrderSeqNo().toString();

					for (int i = 0; i < currorderNo.size(); i++) {
						if (orderNo.equals(currorderNo.get(i)))
							throw new KSPException(ErrorConstants.M068_errorCode, "Order No Unique olmalıdır!!!");
					}

					orderSP.put(OhspConstants.OHSP_INSTRUCTION_NO, instId);
					orderSP.put(OhspConstants.OHSP_ORDER_INDEX, orderNo);
					orderSP.put(OhspConstants.OHSP_INSTRUCTION_INDEX, instructionIndex);
					orderSP.put(OhspConstants.OHSP_VALUE_DATE, order.getValueDate().toString());
					orderSP.put(OhspConstants.OHSP_LEND_MEMBER_CODE, order.getLendInstCode().toString());
					orderSP.put(OhspConstants.OHSP_LEND_INVESTOR_ACCOUNT_NO, order.getLendInvsAccNo().toString());
					orderSP.put(OhspConstants.MSG_FUNCTION_OID, messageFuncOid);

					if (order.getBorrowInvsSubAccCode().toString().equals("SERB") || order.getBorrowInvsSubAccCode().toString().equals("OPTD")) {
						orderSP.put(OhspConstants.OHSP_LEND_INVESTOR_SUB_ACCOUNT_NO, order.getBorrowInvsSubAccCode().toString());
					}
					else
						throw new KSPException(ErrorConstants.Y008_errorCode, "Ödünç Alan Yatırımcı Alt Hesap Numarası SERB veya OPTD olmalıdır");

					orderSP.put(OhspConstants.OHSP_BORROW_MEMBER_CODE, order.getBorrowInstCode().toString());
					orderSP.put(OhspConstants.OHSP_BORROW_INVESTOR_ACCOUNT_NO, order.getBorrowInvsAccNo().toString());
					orderSP.put(OhspConstants.OHSP_MIC, order.getMIC().toString());
					orderSP.put(OhspConstants.OHSP_ISIN, order.getISIN().toString());
					orderSP.put(OhspConstants.OHSP_ADDITIONAL_DEF_CODE, order.getSecAddDef().toString());
					orderSP.put(OhspConstants.OHSP_AMOUNT, order.getAmount().toString());
					orderSP.put(OhspConstants.OHSP_CONTRACT_NUMBER, order.getContractNo().toString());
					orderSP.put(OhspConstants.OHSP_CONTRACT_DATE, order.getContractDate().toString());
					orderSP.put(OhspConstants.OHSP_CLOSE_STATUE, order.getCloseInfo().toString());

					orderSP.setServiceName(MksServiceEnum.SERVICE_CLOSE_CONTRACT_OD);
					SP spGv = ServiceExecuter.execute(orderSP);

					instructionIndex = spGv.get(OhspConstants.OHSP_INSTRUCTION_INDEX).toBigDecimal();

				}
				catch (Exception e) {
					OhspUtil.call_NOTIFICATIONInNewTx(orderSP, orderNo, new KSPException(e).getCode(), new KSPException(e).getMessage());
					ExceptionHandler.throwException(e);
				}
			}

		}
		return new SP();
	}

}
