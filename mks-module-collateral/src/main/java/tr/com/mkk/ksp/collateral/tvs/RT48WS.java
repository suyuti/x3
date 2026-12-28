package tr.com.mkk.ksp.collateral.tvs;

import tr.com.mkk.ksp.collateral.internal.CollateralConstants;
import tr.com.mkk.ksp.collateral.internal.CollateralUtil;
import tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * @author aaytar
 */
public class RT48WS implements ErrorConstants {

	/**
	 * Piyasalar Arası RT Aktarım İşlemlerine karşılık gelen XML mesajını işleyen fonksiyondur.
	 * 
	 * @param inSp
	 * @return outSp
	 * @throws KSPException
	 */
	public static SP processMessage(SP inSp) throws KSPException {
		SP outSp = new SP();
		SP orderRelParam = new SP();
		String xmlMessage = inSp.getAsString("XML");
		try {

			tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor pledgeLienor = ((PledgeeLienorDocument) Tools
					.unmarshal(xmlMessage)).getPledgeeLienor();

			tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody pledgeLienorBody = pledgeLienor
					.getPledgeeLienorBody();
			tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestInternalTransferOfCollateral newPl = pledgeLienorBody
					.getRequestInternalTransferOfCollateral();
			tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestInternalTransferOfCollateral.RequestPLTransfer newPlEntry = newPl
					.getRequestPLTransfer();

			orderRelParam.put("SENDER_REFERENCE", inSp.getAsString("SENDER_REFERENCE"));
			orderRelParam.setServiceName(MksServiceEnum.RT48_TRANSFER_RESPONSE);// Service
																			// Name
			orderRelParam.put("MKK_RT_FROM_MBR_CODE", newPlEntry.getSendInstCode().toString());
			orderRelParam.put("MKK_RT_FROM_ACCOUNT", newPlEntry.getPLSendAccNo().toString());// gonderen
																								// hesap
			orderRelParam.put("MKK_RT_FROM_SUBACCOUNT", newPlEntry.getPLSendSubAccNo());// gonderen
																						// hesap
			orderRelParam.put("MKK_RT_TO_MBR_CODE", newPlEntry.getCsdInstCode().toString());
			orderRelParam.put("MKK_RT_TO_ACCOUNT", newPlEntry.getCsdAccNo().toString());
			orderRelParam.put("MKK_RT_TO_SUBACCOUNT", newPlEntry.getCsdSubAccNo().toString());
			orderRelParam.put("MKK_RT_TRANSFER_ACCOUNT", newPlEntry.getNewCsdAccNo().toString());
			orderRelParam.put("MKK_RT_TRANSFER_SUBACCOUNT", newPlEntry.getNewCsdSubAccNo().toString());
			orderRelParam.put("MKK_RT_REF", null != newPlEntry.getPLRef() ? newPlEntry.getPLRef() : "");
			orderRelParam.put("MKK_RT_PL_REASON", newPlEntry.getPLReason().toString());
			orderRelParam.put("MKK_RT_PL_NEW_REASON", newPlEntry.getNewPLReason().toString());
			orderRelParam.put("MKK_RT_ORDER_NO", "1");
			orderRelParam.put("MKK_RT_MIC", newPlEntry.getMIC());// Mic
			orderRelParam.put("MKK_RT_ISIN", newPlEntry.getISIN());// Isin
			orderRelParam.put("MKK_RT_EK_TANIM", newPlEntry.getSecAddDef());// Ek
																			// Tanım
			orderRelParam.put("MKK_RT_ADET", newPlEntry.getAmount());// Adet
			orderRelParam.put("MKK_RT_MSG_ID_OID", inSp.getAsString("MESSAGE_OID"));
			orderRelParam.put("MKK_RT_MSG_FUNCTION_OID", inSp.getAsString("MSG_FUNCTION_OID"));
			orderRelParam.put("MKK_RT_MSG_ID", inSp.get("MESSAGE_ID").toString());
			orderRelParam.put("MKK_RT_SENDER", inSp.getAsString("SENDER"));
			orderRelParam.put("MKK_RT_SENDER_MEMBER", inSp.getAsString("SENDER_MEMBER"));
			orderRelParam.put("MKK_RT_TYPE", inSp.getAsString("TYPE"));
			orderRelParam.put("MKK_RT_PURPOSE", inSp.getAsString("PURPOSE"));
			orderRelParam.put("MKK_RT_VALOR_DATE", new MKKDateTime(true).toDateString());
			ServiceExecuter.executeInNewTx(orderRelParam);
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "RT48WS_ERROR: " + Tools.stackTraceToString(e));
			try {
				outSp.put("ERROR_CODE", new KSPException(e).getCode());
				outSp.put("ERROR_DETAILS", "Başarısız");
				outSp.put("PURPOSE", CollateralConstants.RT48_PURPOSE);
				outSp.put("TYPE", KSPConstants.REHIN_TEMINAT);
				outSp.put("ORDER_INDEX", "1");
				outSp.put("MESSAGE_ID", inSp.getAsString("MESSAGE_ID"));
				outSp.put("SENDER_MEMBER", inSp.getAsString("SENDER_MEMBER"));
				outSp.put("SENDER", inSp.getAsString("SENDER"));
				CollateralUtil.makeCollateralNotification(outSp);
			}
			catch (KSPException e1) {
				MkkLogger.log(MkkLevel.WARN, e1);
			}
			ExceptionHandler.throwException(e);
		}
		return outSp;
	}// end of method
}// end of class