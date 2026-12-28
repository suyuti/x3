package tr.com.mkk.ksp.ivr.proxy;

import tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument;
import tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account;
import tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.UpdateInvestorAddress.UpdateInvestorAddressRequest;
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
public class UpdateInvestorAddressWs {

	public static SP processUpdateInvestorAddressRequest(SP spIn) throws KSPException {
		SP serviceResult = new SP();
		try {
			String msgXml = spIn.getAsString("XML");
			Account accountMessage = ((AccountDocument) Tools.unmarshal(msgXml)).getAccount();
			if (accountMessage == null
			        || accountMessage.getOperations() == null
			        || accountMessage.getOperations().getUpdateInvestorAddress() == null
			        || accountMessage.getOperations().getUpdateInvestorAddress().getUpdateInvestorAddressRequest() == null)
				throw new KSPException(ErrorConstants.MH_F_errorCode, "Incorrect message body received.");

			UpdateInvestorAddressRequest updateInvestorAddressRequest = accountMessage.getOperations().getUpdateInvestorAddress().getUpdateInvestorAddressRequest();

			SP serviceSP = new SP();
			serviceSP.setServiceName(MksServiceEnum.ACCOUNT_UPDATE_INVESTOR_ADDRESS_FOR_IVR);
			serviceSP.put("CHANNEL", String.valueOf(BaseConstants.CHANNEL_IVR));
			serviceSP.putAll(spIn,new String[] {KSPConstants.MESSAGE_PARAM_MESSAGE_ID, KSPConstants.MESSAGE_PARAM_MESSAGE_OID});
			
			if (updateInvestorAddressRequest.isSetRegistryNo())
				serviceSP.put("REGISTRY_NO", updateInvestorAddressRequest.getRegistryNo());

			if (updateInvestorAddressRequest.isSetInvIdentityNumber())
				serviceSP.put("MERNIS", updateInvestorAddressRequest.getInvIdentityNumber());

			if (updateInvestorAddressRequest.isSetMobileNumber())
				serviceSP.put("MOBILE", updateInvestorAddressRequest.getMobileNumber());

			if (updateInvestorAddressRequest.isSetEmail())
				serviceSP.put("EMAIL", updateInvestorAddressRequest.getEmail());
			
			ServiceExecuter.execute(serviceSP);
			
			serviceResult.put(KSPConstants.IVR_RETURN_ERROR_CODE, ErrorConstants._0000_errorCode);
			serviceResult.put(KSPConstants.IVR_RETURN_EXPLANATION, "Yatırımcı adres güncelleme talebi başarılı olarak alınmıştır");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return serviceResult;
	}
}