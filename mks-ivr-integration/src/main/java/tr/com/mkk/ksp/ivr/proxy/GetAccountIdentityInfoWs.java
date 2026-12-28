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
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.util.Tools;

public class GetAccountIdentityInfoWs implements KSPConstants,
		ErrorConstants {

	public static SP process(SP spIn) throws KSPException {

		String msgXml = spIn.getAsString("XML");

		tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account msg = ((AccountDocument) Tools.unmarshal(msgXml))
				.getAccount();

		try {
			tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations ops = msg.getOperations();
			tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.GetAccountIdentityInfo targetObj = ops
					.getGetAccountIdentityInfo();

			if (targetObj.isSetByMemberCode()) {
				spIn.put("MBR_ID", targetObj.getByMemberCode().getMemberCode().toString());
				spIn.put("ACC_NO", targetObj.getByMemberCode().getAccountNo().toString());
			}

			else if (targetObj.isSetByRegistryNo()) {
				spIn.put("REGISTRY_NO", targetObj.getByRegistryNo().getRegistryNo().toString());
			}
			else if (targetObj.isSetByMernis()) {
				spIn.put("MERNIS_NO", targetObj.getByMernis().getMernis().toString());
			}
			else {
				throw new KSPException(ErrorConstants.MH_F_errorCode, "Incorrect message body received.");
			}
		}
		catch (NullPointerException e) {
			throw new KSPException(ErrorConstants.MH_F_errorCode, "Incorrect message body received.");
		}

		spIn.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT_IDENTITY_INFO);
		SP spOut = ServiceExecuter.execute(spIn);
		return spOut;
	}
}