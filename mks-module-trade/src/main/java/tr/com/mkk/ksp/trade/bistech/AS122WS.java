package tr.com.mkk.ksp.trade.bistech;

import java.io.UnsupportedEncodingException;

import org.apache.commons.lang3.StringUtils;

import swiftNetBusinessEnvelope.RequestPayloadDocument;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.trade.internal.TradeConstants;
import tr.com.mkk.ksp.trade.internal.TradeUtil;
import x05.x001.x024.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionStatusAdviceV05;
import x05.x001.x025.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionConfirmationV05;

/**
 * @author aaytar
 */

public class AS122WS implements KSPConstants {

	public static SP process(SP spin) throws KSPException, UnsupportedEncodingException {

		String notifRefNo = "";
		try {
			String msgIdOID = spin.getAsString("MESSAGE_OID");
			spin.put("ORDER_INDEX", 0);
			if (StringUtils.equals(spin.getAsString("PURPOSE"), TradeConstants.BISTECH_ACK_NACK_SUCCESS_NOTIF)) {
				SecuritiesSettlementTransactionConfirmationV05 msg = ((RequestPayloadDocument) Tools.unmarshal(spin.getAsString("XML"))).getRequestPayload().getDocument4().getSctiesSttlmTxConf();
				notifRefNo = msg.getTxIdDtls().getAcctOwnrTxId();
				spin.put("ACK_STAT", KSPConstants.NOTIF_LIST_IS_CONFIRMED);
				spin.put("MSG_ID_OID", msgIdOID);
				spin.put("ACK_RCV_TIME", new MKKDateTime(false).toTimeString());
			}
			else if (StringUtils.equals(spin.getAsString("PURPOSE"), TradeConstants.BISTECH_ACK_NACK_ERROR_NOTIF)) {
				SecuritiesSettlementTransactionStatusAdviceV05 msg = ((RequestPayloadDocument) Tools.unmarshal(spin.getAsString("XML"))).getRequestPayload().getDocument8().getSctiesSttlmTxStsAdvc();
				notifRefNo = msg.getTxId().getAcctOwnrTxId();
				spin.put("NOTIF_STAT", KSPConstants.NOTIF_EXCEPTION);
				spin.put("MSG_ID_OID", msgIdOID);
			}

			spin.put("NOTIF_REF_NO", notifRefNo);
			spin.setServiceName(MksServiceEnum.SERVICE_UPDATE_NOTIF_LIST);
			ServiceExecuter.executeInNewTx(spin);

			if (StringUtils.equals(spin.getAsString("PURPOSE"), TradeConstants.BISTECH_ACK_NACK_ERROR_NOTIF))
				TradeUtil.makeSuccessNotification(spin, "", false);
		}
		catch (Exception e) {
			TradeUtil.makeErrorNotification(spin, "", true, e);
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}
}// end of class AS21WS
