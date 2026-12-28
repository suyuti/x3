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
public class RT42WS implements ErrorConstants {

	private RT42WS() {
		super();
	}

	/**
	 * Satış Bilgisinin Onay/İptal Yapılması İşlemi İçin gönderilen XML mesajını işleyen Bir metod.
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
			String purpose = inSp.getAsString(KSPParameterConstants.PARAM_KEY_PURPOSE);
			tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor pledgeLienor = ((PledgeeLienorDocument) Tools
			        .unmarshal(xmlMessage)).getPledgeeLienor();
			tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody pledgeLienorBody = pledgeLienor
			        .getPledgeeLienorBody();

			if (purpose.equals(CollateralConstants.RT42_PURPOSE_APPROVE) || purpose.equals(CollateralConstants.RT42_PURPOSE_CANCEL)) {
				orderRelParam.setServiceName(purpose.equals(CollateralConstants.RT42_PURPOSE_APPROVE) ? MksServiceEnum.MKK_RT_SELL_PL_APPROVE : MksServiceEnum.MKK_RT_SELL_PL_CANCEL);
				orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_SENDER, inSp.getAsString(KSPParameterConstants.PARAM_KEY_SENDER));
				orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_SENDER_MEMBER, inSp.getAsString(KSPParameterConstants.PARAM_KEY_SENDER_MEMBER));
				orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_MSG_ID_OID, inSp.getAsString(KSPParameterConstants.PARAM_KEY_MESSAGE_OID));
				orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_MSG_ID, inSp.getAsString(KSPParameterConstants.PARAM_KEY_MESSAGE_ID));
				orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_MSG_FUNCTION_OID, inSp.getAsString(KSPParameterConstants.PARAM_KEY_MSG_FUNCTION_OID));
				orderRelParam.put(KSPParameterConstants.PARAM_KEY_SENDER_REFERENCE, inSp.getAsString(KSPParameterConstants.PARAM_KEY_SENDER_REFERENCE));
				orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_TYPE, inSp.getAsString(KSPParameterConstants.PARAM_KEY_TYPE));
				orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_PURPOSE, inSp.getAsString(KSPParameterConstants.PARAM_KEY_PURPOSE));

			}
			else
				throw new KSPException(M061_errorCode, "Purpose Bulunamadı!.");

			tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ProcessPL[] processSellPl = pledgeLienorBody
			        .getProcessPLArray();

			for (int i = 0; i < processSellPl.length; i++) {
				// Related Info
				String relatedMsgId = processSellPl[i].getRelatedMsgId().toString();
				String explanation = processSellPl[i].getExplanation();

				orderRelParam.put(KSPParameterConstants.PARAM_KEY_ORDER_INDEX, 1);
				orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_MKK_MSJ_NO, relatedMsgId);
				orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_EXP, explanation);

				CollateralUtil.executeInNewTxWithNotification(
				        orderRelParam,
				        null,
				        relatedMsgId,
				        "1",
				        purpose.equals(CollateralConstants.RT42_PURPOSE_CANCEL) ? explanation : null,
				        null,
				        i
				        );
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return outSp;
	}
}