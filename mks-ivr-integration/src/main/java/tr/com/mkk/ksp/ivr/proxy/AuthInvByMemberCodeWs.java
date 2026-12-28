/*
 * Created on 06.Mar.2004
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.ivr.proxy;

import tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.util.Tools;

public class AuthInvByMemberCodeWs implements KSPConstants, ErrorConstants {

	/**
	 * INPUT: (MBR_ACC_NO, MBR_CODE, PASSWORD, TC_KIMLIK_NO) ya da (REGISTRY_NO, PASSWORD) OUTPUT: AUTHENTICATED (Y/N), RESULT_MSG
	 */
	public static SP process(SP spIn) throws KSPException {

		String msgXml = spIn.getAsString("XML");

		tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl msg = ((AccessControlDocument) Tools.unmarshal(msgXml)).getAccessControl();

		SP spOut = new SP();
		try {
			tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl.Operations ops = msg.getOperations();
			tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl.Operations.AuthInvByAccountNo targetObj = ops.getAuthInvByAccountNo();
			spIn.put("MBR_CODE", targetObj.getMemberCode().toString());
			spIn.put("MBR_ACC_NO", targetObj.getMemberAccountNo().toString());
			spIn.put("PASSWORD", targetObj.getAccountPassword().toString());
			if (targetObj.isSetInvIdentityNumber())
				spIn.put("TC_KIMLIK_NO", targetObj.getInvIdentityNumber().toString());

			// Redirect to new authenticate service
			spIn.put("MERNIS", spIn.getAsStringNotFound("TC_KIMLIK_NO"));
			spIn.setServiceName(MksServiceEnum.EYATIRIMCI_AUTHENTICATE_INVESTOR);

			spOut = ServiceExecuter.execute(spIn);
		}
		catch (KSPException e) {
			spOut.put("ERROR_CODE", e.getCode());
			spOut.put("EXPLANATION", e.getSimpleMessage());
		}
		catch (NullPointerException e) {
			throw new KSPException(ErrorConstants.MH_F_errorCode, "Incorrect message body received.");
		}

		return spOut;
	}
}