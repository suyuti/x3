package tr.com.mkk.ksp.trade.bistech;

import swiftNetBusinessEnvelope.RequestPayloadDocument;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;
import x07.x001.x002.isoStdIso20022TechXsdSemt.SecuritiesBalanceCustodyReportV07;

public class BalanceQueryWS {

	public static SP bistechBalanceQuery(SP spin) throws KSPException {

		try {

			spin.put("ORDER_INDEX", 0);

			SecuritiesBalanceCustodyReportV07 bistechBalanceMsg = null;

			try {
				bistechBalanceMsg = ((RequestPayloadDocument) Tools.unmarshal(spin.getAsString("XML"))).getRequestPayload().getDocument2().getSctiesBalCtdyRpt();
			}
			catch (Exception e1) {
				MkkLogger.log(MkkLevel.WARN, null, e1);
				throw new KSPException(ErrorConstants.X001_errorCode, "");
			}

			SP orderSP = new SP();
			orderSP.putAll(spin);

			for (int i = 0; i < bistechBalanceMsg.getBalForAcctArray().length; i++) {

				orderSP.put("TABLE", i, "MBR_BIC_CODE", bistechBalanceMsg.getAcctSvcr().getAnyBIC());
				orderSP.put("TABLE", i, "ACC_NO", bistechBalanceMsg.getSfkpgAcct().getId());
				orderSP.put("TABLE", i, "ISIN", bistechBalanceMsg.getBalForAcctArray(i).getFinInstrmId().getISIN());
				orderSP.put("TABLE", i, "BAL_TARIH", bistechBalanceMsg.getStmtGnlDtls().getStmtDtTm().getDtTm().toString());

				if (bistechBalanceMsg.getBalForAcctArray(i).getAvlblBal().getQty().getFaceAmt() != null)
					orderSP.put("TABLE", i, "ADET", bistechBalanceMsg.getBalForAcctArray(i).getAvlblBal().getQty().getFaceAmt());
				else
					orderSP.put("TABLE", i, "ADET", bistechBalanceMsg.getBalForAcctArray(i).getAvlblBal().getQty().getUnit());
			}

			orderSP.setServiceName(MksServiceEnum.AS_NSDQ04_BISTECH_BALANCE_QUERY);
			ServiceExecuter.executeInNewTx(orderSP);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}
}// end class
