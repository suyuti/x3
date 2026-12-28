package tr.com.mkk.ksp.collateral.tvs;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_EMIR_SIRA_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_EXP;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_MKK_MSJ_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_MSG_FUNCTION_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_MSG_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_MSG_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_SENDER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_SENDER_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_FUNCTION_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_INDEX;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_REFERENCE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_XML;

import tr.com.mkk.ksp.collateral.internal.CollateralConstants;
import tr.com.mkk.ksp.collateral.internal.CollateralUtil;
import tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.Tools;

/**
 * @author merden
 * @ex-author gerdogdu
 */
public class RT12WS implements ErrorConstants {

	private RT12WS() {}

	/**
	 * Girilmiş RT Bilgisinin Onay/İptal/Güncelleme Yapılması işlemine karşılık gelen XML mesajını işleyen metod.
	 * 
	 * @param inSp
	 * @return SP
	 * @throws KSPException
	 */
	public static SP processMessage(SP inSp) throws KSPException {
		SP outSp = new SP();
		SP orderRelParam = new SP();

		String xmlMessage = inSp.getAsString(PARAM_KEY_XML);
		String purpose = inSp.getAsString(PARAM_KEY_PURPOSE);

		try {
			tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor pledgeLienor = ((PledgeeLienorDocument) Tools
					.unmarshal(xmlMessage)).getPledgeeLienor();

			tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody pledgeLienorBody = pledgeLienor
					.getPledgeeLienorBody();

			if (purpose.equals(CollateralConstants.RT12_PURPOSE_CORRECTION)) {
				orderRelParam.setServiceName(MksServiceEnum.MKK_RT_NEW_PL_FIRST_CORRECTION);
				orderRelParam.put(PARAM_KEY_MKK_RT_MSG_ID, inSp.get(PARAM_KEY_MESSAGE_ID).toString());
				orderRelParam.put(PARAM_KEY_MKK_RT_SENDER, inSp.getAsString(PARAM_KEY_SENDER));
				orderRelParam.put(PARAM_KEY_MKK_RT_SENDER_MEMBER, inSp.getAsString(PARAM_KEY_SENDER_MEMBER));
				orderRelParam.put(PARAM_KEY_MKK_RT_MSG_ID_OID, inSp.getAsString(PARAM_KEY_MESSAGE_OID));
				orderRelParam.put(PARAM_KEY_MKK_RT_MSG_FUNCTION_OID, inSp.getAsString(PARAM_KEY_MSG_FUNCTION_OID));
				orderRelParam.put(PARAM_KEY_SENDER_REFERENCE, inSp.getAsString(PARAM_KEY_SENDER_REFERENCE));
				orderRelParam.put(PARAM_KEY_MKK_RT_TYPE, inSp.getAsString(PARAM_KEY_TYPE));
				orderRelParam.put(PARAM_KEY_MKK_RT_PURPOSE, inSp.getAsString(PARAM_KEY_PURPOSE));

			}
			else if (purpose.equals(CollateralConstants.RT12_PURPOSE_CANCEL)) {
				orderRelParam.setServiceName(MksServiceEnum.MKK_RT_NEW_PL_CANCEL);
				orderRelParam.put(PARAM_KEY_MKK_RT_SENDER, inSp.getAsString(PARAM_KEY_SENDER));
				orderRelParam.put(PARAM_KEY_MKK_RT_SENDER_MEMBER, inSp.getAsString(PARAM_KEY_SENDER_MEMBER));
				orderRelParam.put(PARAM_KEY_MKK_RT_MSG_ID, inSp.get(PARAM_KEY_MESSAGE_ID).toString());
				orderRelParam.put(PARAM_KEY_MKK_RT_MSG_ID_OID, inSp.getAsString(PARAM_KEY_MESSAGE_OID));
				orderRelParam.put(PARAM_KEY_MKK_RT_MSG_FUNCTION_OID, inSp.getAsString(PARAM_KEY_MSG_FUNCTION_OID));
				orderRelParam.put(PARAM_KEY_SENDER_REFERENCE, inSp.getAsString(PARAM_KEY_SENDER_REFERENCE));
				orderRelParam.put(PARAM_KEY_MKK_RT_TYPE, inSp.getAsString(PARAM_KEY_TYPE));
				orderRelParam.put(PARAM_KEY_MKK_RT_PURPOSE, inSp.getAsString(PARAM_KEY_PURPOSE));

			}
			else if (purpose.equals(CollateralConstants.RT12_PURPOSE_APPROVE)) {
				orderRelParam.setServiceName(MksServiceEnum.MKK_RT_NEW_PL_APPROVE);
				orderRelParam.put(PARAM_KEY_MKK_RT_MSG_ID, inSp.get(PARAM_KEY_MESSAGE_ID).toString());
				orderRelParam.put(PARAM_KEY_MKK_RT_SENDER, inSp.getAsString(PARAM_KEY_SENDER));
				orderRelParam.put(PARAM_KEY_MKK_RT_SENDER_MEMBER, inSp.getAsString(PARAM_KEY_SENDER_MEMBER));
				orderRelParam.put(PARAM_KEY_MKK_RT_MSG_ID_OID, inSp.getAsString(PARAM_KEY_MESSAGE_OID));
				orderRelParam.put(PARAM_KEY_MKK_RT_MSG_FUNCTION_OID, inSp.getAsString(PARAM_KEY_MSG_FUNCTION_OID));
				orderRelParam.put(PARAM_KEY_SENDER_REFERENCE, inSp.getAsString(PARAM_KEY_SENDER_REFERENCE));
				orderRelParam.put(PARAM_KEY_MKK_RT_TYPE, inSp.getAsString(PARAM_KEY_TYPE));
				orderRelParam.put(PARAM_KEY_MKK_RT_PURPOSE, inSp.getAsString(PARAM_KEY_PURPOSE));

			}
			else
				throw new KSPException(M061_errorCode, "Purpose Bulunamadı!.");

			tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ProcessPL[] processPl = pledgeLienorBody
					.getProcessPLArray();

			String cancelExp = "";
			String correctExp = "";
			for (int i = 0; i < pledgeLienorBody.getProcessPLArray().length; i++) {

				String relatedMsgId = processPl[i].getRelatedMsgId().toString();
				String relatedOrderSeqNo = processPl[i].getRelatedOrderSeqNo().toString();
				String explanation = processPl[i].getExplanation();

				orderRelParam.put(PARAM_KEY_ORDER_INDEX, i + 1);
				orderRelParam.put(PARAM_KEY_MKK_RT_MKK_MSJ_NO, relatedMsgId);
				orderRelParam.put(PARAM_KEY_MKK_RT_EMIR_SIRA_NO, relatedOrderSeqNo);
				orderRelParam.put(PARAM_KEY_MKK_RT_EXP, explanation);

				if (purpose.equals(CollateralConstants.RT12_PURPOSE_CANCEL))
					cancelExp = explanation;
				else
					correctExp = explanation;

				CollateralUtil.executeOrderForWS(orderRelParam,
				        purpose.equals(CollateralConstants.RT12_PURPOSE_APPROVE) ? CollateralConstants.RT12_PURPOSE_APPROVE_TVS : orderRelParam.getAsString(PARAM_KEY_MKK_RT_PURPOSE),
				        relatedMsgId,
				        relatedOrderSeqNo,
				        orderRelParam.getAsString(PARAM_KEY_MKK_RT_MSG_FUNCTION_OID),
				        cancelExp,
				        correctExp);
						
			} // end of for

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return outSp;
	}// end of method
}// end of class