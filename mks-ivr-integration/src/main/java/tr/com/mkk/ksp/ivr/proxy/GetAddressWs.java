/*
 * Created on 06.Mar.2004
 *
 * To change the template for this generated file go to
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.ivr.proxy;

import tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.constants.BaseConstants;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.util.Tools;

public class GetAddressWs implements KSPConstants,
		ErrorConstants {

	public static SP process(SP spIn) throws KSPException {

		String msgXml = spIn.getAsString("XML");

		tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account msg = ((AccountDocument) Tools.unmarshal(msgXml))
				.getAccount();

		try {
			tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations ops = msg.getOperations();
			tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.GetAddress targetObj = ops.getGetAddress();

			if (targetObj.getBy().isSetMemberCode()) {
				spIn.put("MBR_ID", targetObj.getBy().getMemberCode().toString());
			}
			else if (targetObj.getBy().isSetRegistryNo()) {
				spIn.put("REGISTRY_NO", targetObj.getBy().getRegistryNo().toString());
			}
			else if (targetObj.getBy().isSetInvIdentityNumber()) {
				spIn.put("INV_IDENTITY_NO", targetObj.getBy().getInvIdentityNumber().toString());
			}
			else {
				throw new KSPException(ErrorConstants.MH_F_errorCode, "Incorrect message body received.");
			}

			if (targetObj.isSetIsContactAddress())
				spIn.put("IS_CONTACT", targetObj.getIsContactAddress().toString());

			spIn.put("CHANNEL", String.valueOf(BaseConstants.CHANNEL_IVR));

		}
		catch (NullPointerException e) {
			throw new KSPException(ErrorConstants.MH_F_errorCode, "Incorrect message body received.");
		}

		spIn.setServiceName(MksServiceEnum.ACCOUNT_GET_INV_WEB_ADDRESS_BY_IVR);
		SP spOut = ServiceExecuter.execute(spIn);
		return spOut;
	}
}