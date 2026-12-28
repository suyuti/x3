package tr.com.mkk.ksp.collateral.tvs;

import tr.com.mkk.ksp.collateral.internal.CollateralConstants;
import tr.com.mkk.ksp.collateral.internal.CollateralUtil;
import tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * RT46 Web Service İçin Yazılmış Bir Sınıftır.
 * 
 * @author merden
 * @ex-author gerdogdu
 */
public class RT46WS implements ErrorConstants {

	/**
	 * Gerçekleşen İptal Satışnının Onay/Red İşlemi için gönderilen XML mesajını işleyen metod.
	 * 
	 * @param inSp
	 * @return SP
	 * @throws KSPException
	 */
	public static SP processMessage(SP inSp) throws KSPException {
		SP outSp = new SP();
		SP orderRelParam = new SP();
		String xmlMessage = inSp.getAsString("XML");

		try {
			String purpose = inSp.getAsString("PURPOSE");
			tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor pledgeLienor = ((PledgeeLienorDocument) Tools
					.unmarshal(xmlMessage)).getPledgeeLienor();
			tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody pledgeLienorBody = pledgeLienor
					.getPledgeeLienorBody();

			if (purpose.toString().equals(CollateralConstants.RT46_PURPOSE_ACCEPT)) {
				orderRelParam.setServiceName(MksServiceEnum.MKK_RT_SOLD_CANCEL_PL_ACCEPT);
				orderRelParam.put("MKK_RT_MSG_ID_OID", inSp.getAsString("MESSAGE_OID"));
				orderRelParam.put("MKK_RT_MKK_MSJ_NO", inSp.getAsString("MESSAGE_ID"));
				orderRelParam.put("MKK_RT_SENDER", inSp.get("SENDER").toString());
				orderRelParam.put("MKK_RT_SENDER_MEMBER", inSp.get("SENDER_MEMBER").toString());
				orderRelParam.put("MKK_RT_MSG_FUNCTION_OID", inSp.getAsString("MSG_FUNCTION_OID"));
				orderRelParam.put("SENDER_REFERENCE", inSp.getAsString("SENDER_REFERENCE"));
				orderRelParam.put("MKK_RT_TYPE", inSp.getAsString("TYPE"));
				orderRelParam.put("MKK_RT_PURPOSE", inSp.getAsString("PURPOSE"));
			}
			else if (purpose.toString().equals(CollateralConstants.RT46_PURPOSE_REFUSE)) {
				orderRelParam.setServiceName(MksServiceEnum.MKK_RT_SOLD_CANCEL_PL_REFUSE);
				orderRelParam.put("MKK_RT_MSG_ID_OID", inSp.getAsString("MESSAGE_OID"));
				orderRelParam.put("MKK_RT_MKK_MSG_ID", inSp.getAsString("MESSAGE_ID"));
				orderRelParam.put("MKK_RT_SENDER", inSp.get("SENDER").toString());
				orderRelParam.put("MKK_RT_SENDER_MEMBER", inSp.get("SENDER_MEMBER").toString());
				orderRelParam.put("MKK_RT_MSG_FUNCTION_OID", inSp.getAsString("MSG_FUNCTION_OID"));
				orderRelParam.put("SENDER_REFERENCE", inSp.getAsString("SENDER_REFERENCE"));
				orderRelParam.put("MKK_RT_TYPE", inSp.getAsString("TYPE"));
				orderRelParam.put("MKK_RT_PURPOSE", inSp.getAsString("PURPOSE"));
			}
			else
				throw new KSPException(M061_errorCode, "Purpose Bulunamadı!.");

			tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ProcessPL processExitPl[] = pledgeLienorBody
					.getProcessPLArray();
			String relatedMsgId = processExitPl[0].getRelatedMsgId().toString();

			orderRelParam.put("ORDER_INDEX", 1);
			orderRelParam.put("MKK_RT_MKK_MSJ_NO", relatedMsgId);

			try {
				ServiceExecuter.executeInNewTx(orderRelParam);
			}
			catch (KSPException e) {
				SP tempSp = new SP();
				tempSp.put("ERROR_CODE", e.getCode());
				tempSp.put("PURPOSE", orderRelParam.getAsString("MKK_RT_PURPOSE"));
				tempSp.put("TYPE", orderRelParam.getAsString("MKK_RT_TYPE"));
				tempSp.put("SENDER_REFERENCE", orderRelParam.getAsString("SENDER_REFERENCE"));
				tempSp.put("ORDER_INDEX", orderRelParam.getAsString("ORDER_INDEX"));
				tempSp.put("MESSAGE_OID", orderRelParam.getAsString("MKK_RT_MSG_ID_OID"));
				tempSp.put("MSG_FUNCTION_OID", orderRelParam.getAsString("MKK_RT_MSG_FUNCTION_OID"));
				tempSp.put("SENDER_MEMBER", orderRelParam.getAsString("MKK_RT_SENDER_MEMBER"));
				tempSp.put("MESAJ_NO", relatedMsgId);
				try {
					CollateralUtil.makeCollateralNotification(tempSp);
				}
				catch (KSPException e1) {
					MkkLogger.log(MkkLevel.INFO, e1);
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return outSp;
	}
}