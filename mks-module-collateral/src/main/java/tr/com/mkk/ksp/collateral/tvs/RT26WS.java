package tr.com.mkk.ksp.collateral.tvs;

import tr.com.mkk.ksp.collateral.internal.CollateralConstants;
import tr.com.mkk.ksp.collateral.internal.CollateralUtil;
import tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPParameterConstants;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.Tools;

/**
 * @author merden
 * @ex-author gerdogdu
 */
public class RT26WS implements ErrorConstants {

	private RT26WS() {
		super();
	}

	/**
	 * Çıkış RT Bilgisinin Kabul Onay/Red Onay/Güncelleme Yapılması İşlemi için gönderilen XML mesajını işleyen metod.
	 * 
	 * @param inSp
	 * @return SP
	 * @throws KSPException
	 */
	public static SP processMessage(SP inSp) throws KSPException {
		SP outSp = new SP();
		SP orderRelParam = new SP();

		String xmlMessage = inSp.getAsString(KSPParameterConstants.PARAM_KEY_XML);

		try {
			String purpose = inSp.getAsString(KSPParameterConstants.PARAM_KEY_PURPOSE);

			tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor pledgeLienor = ((PledgeeLienorDocument) Tools
			        .unmarshal(xmlMessage)).getPledgeeLienor();

			tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody pledgeLienorBody = pledgeLienor
			        .getPledgeeLienorBody();

			if (purpose.equals(CollateralConstants.RT26_PURPOSE_ACCEPT)) {
				orderRelParam.setServiceName(MksServiceEnum.MKK_RT_EXIT_PL_ACCEPT);
				orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_MSG_ID_OID, inSp.getAsString(KSPParameterConstants.PARAM_KEY_MESSAGE_OID));
				orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_MSG_ID, inSp.getAsString(KSPParameterConstants.PARAM_KEY_MESSAGE_ID));
				orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_SENDER_MEMBER, inSp.getAsString(KSPParameterConstants.PARAM_KEY_SENDER_MEMBER));
				orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_SENDER, inSp.getAsString(KSPParameterConstants.PARAM_KEY_SENDER));
				orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_MSG_FUNCTION_OID, inSp.getAsString(KSPParameterConstants.PARAM_KEY_MSG_FUNCTION_OID));
				orderRelParam.put(KSPParameterConstants.PARAM_KEY_SENDER_REFERENCE, inSp.getAsString(KSPParameterConstants.PARAM_KEY_SENDER_REFERENCE));
				orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_TYPE, inSp.getAsString(KSPParameterConstants.PARAM_KEY_TYPE));
				orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_PURPOSE, inSp.getAsString(KSPParameterConstants.PARAM_KEY_PURPOSE));
			}
			else if (purpose.equals(CollateralConstants.RT26_PURPOSE_REFUSE)) {
				orderRelParam.setServiceName(MksServiceEnum.MKK_RT_EXIT_PL_REFUSE);
				orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_MSG_ID_OID, inSp.getAsString(KSPParameterConstants.PARAM_KEY_MESSAGE_OID));
				orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_MSG_ID, inSp.getAsString(KSPParameterConstants.PARAM_KEY_MESSAGE_ID));
				orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_SENDER_MEMBER, inSp.getAsString(KSPParameterConstants.PARAM_KEY_SENDER_MEMBER));
				orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_SENDER, inSp.getAsString(KSPParameterConstants.PARAM_KEY_SENDER));
				orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_MSG_ID_OID, inSp.getAsString(KSPParameterConstants.PARAM_KEY_MESSAGE_OID));
				orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_MSG_FUNCTION_OID, inSp.getAsString(KSPParameterConstants.PARAM_KEY_MSG_FUNCTION_OID));
				orderRelParam.put(KSPParameterConstants.PARAM_KEY_SENDER_REFERENCE, inSp.getAsString(KSPParameterConstants.PARAM_KEY_SENDER_REFERENCE));
				orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_TYPE, inSp.getAsString(KSPParameterConstants.PARAM_KEY_TYPE));
				orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_PURPOSE, inSp.getAsString(KSPParameterConstants.PARAM_KEY_PURPOSE));
			}
			else if (purpose.equals(CollateralConstants.RT26_PURPOSE_CORRECTION)) {
				orderRelParam.setServiceName(MksServiceEnum.MKK_RT_EXIT_PL_FINAL_CORRECTION);
				orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_MSG_ID_OID, inSp.getAsString(KSPParameterConstants.PARAM_KEY_MESSAGE_OID));
				orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_MSG_ID, inSp.getAsString(KSPParameterConstants.PARAM_KEY_MESSAGE_ID));
				orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_SENDER_MEMBER, inSp.getAsString(KSPParameterConstants.PARAM_KEY_SENDER_MEMBER));
				orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_SENDER, inSp.getAsString(KSPParameterConstants.PARAM_KEY_SENDER));
				orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_MSG_ID_OID, inSp.getAsString(KSPParameterConstants.PARAM_KEY_MESSAGE_OID));
				orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_MSG_FUNCTION_OID, inSp.getAsString(KSPParameterConstants.PARAM_KEY_MSG_FUNCTION_OID));
				orderRelParam.put(KSPParameterConstants.PARAM_KEY_SENDER_REFERENCE, inSp.getAsString(KSPParameterConstants.PARAM_KEY_SENDER_REFERENCE));
				orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_TYPE, inSp.getAsString(KSPParameterConstants.PARAM_KEY_TYPE));
				orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_PURPOSE, inSp.getAsString(KSPParameterConstants.PARAM_KEY_PURPOSE));
			}
			else
				throw new KSPException(M061_errorCode, "Purpose Bulunamadı!.");

			tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ProcessPL[] processExitPl = pledgeLienorBody
			        .getProcessPLArray();

			for (int i = 0; i < processExitPl.length; i++) {

				String relatedMsgId = processExitPl[i].getRelatedMsgId().toString();
				String relatedOrderSeqNo = processExitPl[i].getRelatedOrderSeqNo().toString();
				String explanation = processExitPl[i].getExplanation();

				orderRelParam.put(KSPParameterConstants.PARAM_KEY_ORDER_INDEX, i + 1);
				orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_MKK_MSJ_NO, relatedMsgId);
				orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_EMIR_SIRA_NO, relatedOrderSeqNo);
				orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_EXP, explanation);

				CollateralUtil.executeOrderForWS(
				        orderRelParam,
				        purpose.equals(CollateralConstants.RT26_PURPOSE_ACCEPT) ? CollateralConstants.RT26_PURPOSE_ACCEPT_TVS : orderRelParam.getAsString(KSPParameterConstants.PARAM_KEY_MKK_RT_PURPOSE),
				        relatedMsgId,
				        relatedOrderSeqNo,
				        !purpose.equals(CollateralConstants.RT26_PURPOSE_ACCEPT) ? orderRelParam.getAsString(KSPParameterConstants.PARAM_KEY_MKK_RT_MSG_FUNCTION_OID) : null,
				        purpose.equals(CollateralConstants.RT26_PURPOSE_REFUSE) ? explanation : null,
				        purpose.equals(CollateralConstants.RT26_PURPOSE_CORRECTION) ? explanation : null
				        );
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return outSp;
	}
}