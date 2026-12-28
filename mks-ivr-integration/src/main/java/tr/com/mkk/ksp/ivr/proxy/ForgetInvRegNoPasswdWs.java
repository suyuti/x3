package tr.com.mkk.ksp.ivr.proxy;

import tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.util.Tools;

/**
 *  
 */
public class ForgetInvRegNoPasswdWs implements KSPConstants,
		ErrorConstants {

	public static SP process(SP spIn) throws KSPException {

		String msgXml = spIn.getAsString("XML");

		tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl msg = ((AccessControlDocument) Tools
				.unmarshal(msgXml)).getAccessControl();

		SP spOut = new SP();

		try {
			tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl.Operations ops = msg.getOperations();
			tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl.Operations.ForgetInvRegNoPasswd targetObj = ops.getForgetInvRegNoPasswd();
					
			spIn.put("REGISTRY_NO", targetObj.getRegistryNo().toString());
			spIn.put("NEW_REG_NO_PASSWD", targetObj.getForgetRegNoPasswd());
			spIn.put("CST_MEMBER_CODE", targetObj.getMemberCode());


			spIn.setServiceName(MksServiceEnum.EYATIRIMCI_WS_FORGET_INVESTOR_PASSWORD);
			spOut = ServiceExecuter.execute(spIn);

		}
		catch (KSPException e) {
			spOut.put("ERROR_CODE", e.getCode());
			spOut.put("EXPLANATION", e.getSimpleMessage());
		}
		catch (Exception e) {
			throw new KSPException(ErrorConstants.MH_F_errorCode, "Incorrect message body received.");
		}
		return spOut;
	}
}