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
public class RT14WS implements ErrorConstants {
	
	private RT14WS() {
		super();
	}

	/**
	 * Girilmiş RT Bilgisinin İlk Onay/İlk Red Yapılması İşlemine karşılık gelen XML mesajını işleyen metod.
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

			if (purpose.equals(CollateralConstants.RT14_PURPOSE_FIRST_REFUSE) || purpose.equals(CollateralConstants.RT14_PURPOSE_FIRST_ACCEPT)) {
				orderRelParam.setServiceName(purpose.equals(CollateralConstants.RT14_PURPOSE_FIRST_REFUSE) ? MksServiceEnum.MKK_RT_NEW_PL_FIRST_REFUSE : MksServiceEnum.MKK_RT_NEW_PL_FIRST_ACCEPT);
				orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_MSG_ID, inSp.get(KSPParameterConstants.PARAM_KEY_MESSAGE_ID).toString());
				orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_SENDER, inSp.get(KSPParameterConstants.PARAM_KEY_SENDER).toString());
				orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_SENDER_MEMBER, inSp.get(KSPParameterConstants.PARAM_KEY_SENDER_MEMBER).toString());
				orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_MSG_FUNCTION_OID, inSp.getAsString(KSPParameterConstants.PARAM_KEY_MSG_FUNCTION_OID));
				orderRelParam.put(KSPParameterConstants.PARAM_KEY_SENDER_REFERENCE, inSp.getAsString(KSPParameterConstants.PARAM_KEY_SENDER_REFERENCE));
				orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_MSG_ID_OID, inSp.getAsString(KSPParameterConstants.PARAM_KEY_MESSAGE_OID));
				orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_TYPE, inSp.getAsString(KSPParameterConstants.PARAM_KEY_TYPE));
				orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_PURPOSE, inSp.getAsString(KSPParameterConstants.PARAM_KEY_PURPOSE));
			}
			else
				throw new KSPException(M061_errorCode, "Purpose Bulunamadı!.");

			tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ProcessPL[] processPl = pledgeLienorBody
					.getProcessPLArray();

			for (int i = 0; i < processPl.length; i++) {

				String relatedMsgId = processPl[i].getRelatedMsgId().toString();
				String relatedOrderSeqNo = processPl[i].getRelatedOrderSeqNo().toString();
				String explanation = processPl[i].getExplanation();

				orderRelParam.put(KSPParameterConstants.PARAM_KEY_ORDER_INDEX, i + 1);
				orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_MKK_MSJ_NO, relatedMsgId);
				orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_EMIR_SIRA_NO, relatedOrderSeqNo);
				orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_EXP, explanation);
				
				CollateralUtil.executeOrderForWS(
						orderRelParam, 
						purpose.equals(CollateralConstants.RT14_PURPOSE_FIRST_ACCEPT) ? CollateralConstants.RT14_PURPOSE_FIRST_ACCEPT_TVS : orderRelParam.getAsString(KSPParameterConstants.PARAM_KEY_MKK_RT_PURPOSE), 
						relatedMsgId, 
						relatedOrderSeqNo, 
						!purpose.equals(CollateralConstants.RT14_PURPOSE_FIRST_ACCEPT) ? orderRelParam.getAsString(KSPParameterConstants.PARAM_KEY_MKK_RT_MSG_FUNCTION_OID) : null,
						explanation, 
						null
						);
			} // end of for
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return outSp;
	}// end of method
}// end of class