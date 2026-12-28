package tr.com.mkk.ksp.ivr.proxy;

import tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument;
import tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account;
import tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.ConfirmInvestorAddress.ConfirmInvestorAddressRequest;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.constants.BaseConstants;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.Tools;

/**
 * 
 * @author memek
 *
 */
public class ConfirmInvestorAddressWs {

	public static SP processConfirmUpdatedInvestorAddressRequest(SP spIn) throws KSPException {
		SP serviceResult = new SP();
		try {
			String msgXml = spIn.getAsString("XML");
			Account accountMessage = ((AccountDocument) Tools.unmarshal(msgXml)).getAccount();
			if (accountMessage == null
			        || accountMessage.getOperations() == null
			        || accountMessage.getOperations().getConfirmInvestorAddress() == null
			        || accountMessage.getOperations().getConfirmInvestorAddress().getConfirmInvestorAddressRequest() == null)
				throw new KSPException(ErrorConstants.MH_F_errorCode, "Incorrect message body received.");

			ConfirmInvestorAddressRequest confirmInvestorAddressRequest = accountMessage.getOperations().getConfirmInvestorAddress().getConfirmInvestorAddressRequest();

			SP serviceSP = new SP();
			serviceSP.setServiceName(MksServiceEnum.ACCOUNT_CONFIRM_INVESTOR_ADDRESS_UPDATE_FOR_IVR);
			serviceSP.put("CHANNEL", String.valueOf(BaseConstants.CHANNEL_IVR));
			serviceSP.putAll(spIn, new String[] { KSPConstants.MESSAGE_PARAM_MESSAGE_OID });

			if (confirmInvestorAddressRequest.isSetRegistryNo())
				serviceSP.put("REGISTRY_NO", confirmInvestorAddressRequest.getRegistryNo());

			if (confirmInvestorAddressRequest.isSetInvIdentityNumber())
				serviceSP.put("MERNIS", confirmInvestorAddressRequest.getInvIdentityNumber());

			if (confirmInvestorAddressRequest.isSetConfirmationCode())
				serviceSP.put("CONFIRMATION_CODE", confirmInvestorAddressRequest.getConfirmationCode());

			ServiceExecuter.execute(serviceSP);

			serviceResult.put(KSPConstants.IVR_RETURN_ERROR_CODE, ErrorConstants._0000_errorCode);
			serviceResult.put(KSPConstants.IVR_RETURN_EXPLANATION, "Yatırımcı adres güncelleme işlemi başarılı olarak yapılmıştır");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return serviceResult;
	}
}