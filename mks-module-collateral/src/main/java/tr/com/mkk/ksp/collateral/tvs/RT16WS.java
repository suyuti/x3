package tr.com.mkk.ksp.collateral.tvs;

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
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_INDEX;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_REFERENCE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_XML;

import tr.com.mkk.ksp.collateral.internal.CollateralConstants;
import tr.com.mkk.ksp.collateral.internal.CollateralUtil;
import tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.Tools;

/**
 * @author merden
 * @ex-author gerdogdu
 */
public class RT16WS implements ErrorConstants {

	private RT16WS() {}
	
	/**
	 * Girilmiş RT Bilgisinin Kabul Onay/Red Onay/Güncelleme Yapılması İşlemine karşılık gelen XML mesajını işleyen metod.
	 * 
	 * @param inSp
	 * @return SP
	 * @throws KSPException
	 */
	public static SP processMessage(SP inSp) throws KSPException {
		SP outSp = new SP();
		SP orderRelParam = new SP();

		try {
			String purpose = inSp.getAsString(KSPConstants.MESSAGE_PARAM_PURPOSE);
			if (purpose.equals(CollateralConstants.RT16_PURPOSE_ACCEPT))
				orderRelParam.setServiceName(MksServiceEnum.MKK_RT_NEW_PL_ACCEPT);
			else if (purpose.equals(CollateralConstants.RT16_PURPOSE_REFUSE))
				orderRelParam.setServiceName(MksServiceEnum.MKK_RT_NEW_PL_REFUSE);
			else if (purpose.equals(CollateralConstants.RT16_PURPOSE_CORRECTION))
				orderRelParam.setServiceName(MksServiceEnum.MKK_RT_NEW_PL_FINAL_CORRECTION);
			else
				throw new KSPException(M061_errorCode, "Purpose Bulunamadı!.");
			
			orderRelParam.put(PARAM_KEY_MKK_RT_MSG_ID_OID      , inSp.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID));
			orderRelParam.put(PARAM_KEY_MKK_RT_MSG_ID          , inSp.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_ID));
			orderRelParam.put(PARAM_KEY_MKK_RT_SENDER          , inSp.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_USER));
			orderRelParam.put(PARAM_KEY_MKK_RT_SENDER_MEMBER   , inSp.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_MEMBER_CODE));
			orderRelParam.put(PARAM_KEY_MKK_RT_MSG_FUNCTION_OID, inSp.getAsString(KSPConstants.MESSAGE_PARAM_MSG_FUNCTION_OID));
			orderRelParam.put(PARAM_KEY_SENDER_REFERENCE       , inSp.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_REFERENCE));
			orderRelParam.put(PARAM_KEY_MKK_RT_TYPE            , inSp.getAsString(KSPConstants.MESSAGE_PARAM_TYPE));
			orderRelParam.put(PARAM_KEY_MKK_RT_PURPOSE         , inSp.getAsString(KSPConstants.MESSAGE_PARAM_PURPOSE));

			String xmlMessage = inSp.getAsString(PARAM_KEY_XML);
			tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor pledgeLienor = ((PledgeeLienorDocument) Tools.unmarshal(xmlMessage)).getPledgeeLienor();
			tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody pledgeLienorBody = pledgeLienor.getPledgeeLienorBody();
			tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ProcessPL[] processPl = pledgeLienorBody.getProcessPLArray();

			String tvsPurpose = "";
			String correctExp = "";
			String cancelExp  = "";
			String msgFunctionOid = "";
			String explanation;
			String relatedMsgId;
			String relatedOrderSeqNo;
			
			for (int i = 0; i < processPl.length; i++) {
				relatedMsgId      = processPl[i].getRelatedMsgId().toString();
				relatedOrderSeqNo = processPl[i].getRelatedOrderSeqNo().toString();
				explanation       = processPl[i].getExplanation();

				orderRelParam.put(PARAM_KEY_ORDER_INDEX, i + 1);
				orderRelParam.put(PARAM_KEY_MKK_RT_MKK_MSJ_NO, relatedMsgId);
				orderRelParam.put(PARAM_KEY_MKK_RT_EMIR_SIRA_NO, relatedOrderSeqNo);
				orderRelParam.put(PARAM_KEY_MKK_RT_EXP, explanation);

				tvsPurpose = orderRelParam.getAsString(PARAM_KEY_MKK_RT_PURPOSE);
				if(!purpose.equals(CollateralConstants.RT16_PURPOSE_ACCEPT))
					msgFunctionOid = orderRelParam.getAsString(PARAM_KEY_MKK_RT_MSG_FUNCTION_OID);
				else
					tvsPurpose = CollateralConstants.RT16_PURPOSE_ACCEPT_TVS;
					
				if (purpose.equals(CollateralConstants.RT16_PURPOSE_CORRECTION))
					correctExp = explanation;
				else
					cancelExp = explanation;
				
				CollateralUtil.executeOrderForWS(
						orderRelParam,
						tvsPurpose,
						relatedMsgId,
						relatedOrderSeqNo,
						msgFunctionOid,
						cancelExp,
						correctExp
						); 
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return outSp;
	}
}