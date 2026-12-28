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
import tr.com.mkk.ksp.invblokage.message.webservice.v0001.InvBlokageDocument;

/**
 *  
 */
public class ListAutoBlockageOrdersWs implements KSPConstants, ErrorConstants {

	/**
	 * INPUT: OUTPUT:
	 */
	public static SP process(SP spIn) throws KSPException {

		String msgXml = spIn.getAsString("XML");
		tr.com.mkk.ksp.invblokage.message.webservice.v0001.InvBlokageDocument.InvBlokage msg = ((InvBlokageDocument) Tools.unmarshal(msgXml))
				.getInvBlokage();

		SP spOut;
		try {
			tr.com.mkk.ksp.invblokage.message.webservice.v0001.InvBlokageDocument.InvBlokage.Operations ops = msg.getOperations();

			tr.com.mkk.ksp.invblokage.message.webservice.v0001.InvBlokageDocument.InvBlokage.Operations.ListAutoBlockageOrders targetObj = ops
					.getListAutoBlockageOrders();
			String invsRegNo = targetObj.getInvsRegNo().toString();
			String blockageType = targetObj.isSetBlockageType() ? targetObj.getBlockageType().toString() : "";

			
			SP autoBlokageSp = new SP();
			autoBlokageSp.setServiceName(MksServiceEnum.YB_GET_ALL_AUTO_BLK);
			autoBlokageSp.put("REGISTRY_NO", invsRegNo);
			autoBlokageSp.put("BLOCKAGE_TYPE", blockageType);
			spOut = ServiceExecuter.execute(autoBlokageSp);
		}
		catch (NullPointerException e) {
			throw new KSPException(ErrorConstants.MH_F_errorCode, "Incorrect message body received.");
		}
		return spOut;
	}
}