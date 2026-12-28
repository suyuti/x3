/*
 * Created on 06.Mar.2004
 *
 * To change the template for this generated file go to
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.ivr.proxy;

import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.rightusing.message.webservice.v0001.RightUsingDocument;

public class GetRightUsingInfoWs implements KSPConstants,
		ErrorConstants {

	public static SP process(SP spIn) throws KSPException {

		String msgXml = spIn.getAsString("XML");

		tr.com.mkk.ksp.rightusing.message.webservice.v0001.RightUsingDocument.RightUsing msg = ((RightUsingDocument) Tools.unmarshal(msgXml))
				.getRightUsing();

		try {
			tr.com.mkk.ksp.rightusing.message.webservice.v0001.RightUsingDocument.RightUsing.Operations ops = msg.getOperations();
			tr.com.mkk.ksp.rightusing.message.webservice.v0001.RightUsingDocument.RightUsing.Operations.GetRightUsingInfo targetObj = ops
					.getGetRightUsingInfo();
			spIn.put("ISIN", targetObj.getISIN().toString());
		}
		catch (NullPointerException e) {
			throw new KSPException(ErrorConstants.TM456_errorCode, "Incorrect message body received.");
		}

		spIn.setServiceName(MksServiceEnum.SERVICE_HK_GET_RU_INFO_FOR_IVR);
		SP spOut = ServiceExecuter.execute(spIn);
		return spOut;
	}
}