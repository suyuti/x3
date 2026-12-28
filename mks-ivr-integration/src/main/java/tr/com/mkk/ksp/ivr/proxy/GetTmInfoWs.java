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
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.ivr.util.ServiceUtil;
import tr.com.mkk.ksp.securities.message.webservice.v0001.SecuritiesDocument;

public class GetTmInfoWs implements KSPConstants,
		ErrorConstants {

	/**
	 * INPUT: ISIN OUTPUT: XISTCode, Title, ISIN, AloMKKNo,
	 * IVRSecurityDefinition
	 */
	public static SP process(SP spIn) throws KSPException {

		String msgXml = spIn.getAsString("XML");
		tr.com.mkk.ksp.securities.message.webservice.v0001.SecuritiesDocument.Securities msg = ((SecuritiesDocument) Tools.unmarshal(msgXml))
				.getSecurities();

		try {
			tr.com.mkk.ksp.securities.message.webservice.v0001.SecuritiesDocument.Securities.Operations ops = msg.getOperations();
			tr.com.mkk.ksp.securities.message.webservice.v0001.SecuritiesDocument.Securities.Operations.GetInfo targetObj = ops.getGetInfo();
			spIn.put("ISIN", targetObj.getISIN().toString());
		}
		catch (NullPointerException e) {
			throw new KSPException(ErrorConstants.TM456_errorCode, "Incorrect message body received.");
		}

		return ServiceUtil.getIsinInfoForWS(spIn);
	}
}