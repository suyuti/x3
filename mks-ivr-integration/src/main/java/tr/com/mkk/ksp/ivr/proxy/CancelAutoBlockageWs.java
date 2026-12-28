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
import tr.com.mkk.ksp.invblokage.message.webservice.v0001.InvBlokageDocument.InvBlokage.Operations.CancelAutoBlockage;

public class CancelAutoBlockageWs implements KSPConstants,
		ErrorConstants {

	/**
	 * INPUT: OUTPUT:
	 */
	public static SP process(SP spIn) throws KSPException {

		String msgXml = spIn.getAsString("XML");
		tr.com.mkk.ksp.invblokage.message.webservice.v0001.InvBlokageDocument.InvBlokage msg = ((InvBlokageDocument) Tools.unmarshal(msgXml))
				.getInvBlokage();

		SP spOut = new SP();
		try {
			tr.com.mkk.ksp.invblokage.message.webservice.v0001.InvBlokageDocument.InvBlokage.Operations ops = msg.getOperations();
			CancelAutoBlockage targetObj = ops.getCancelAutoBlockage();

			spIn.put("MSG_ID", targetObj.getRelatedMsgId().toString());
			spIn.put("ORDER_INDEX", 0);
			spIn.setServiceName(MksServiceEnum.YB_CANCEL_OTO_BLOCKAGE_INSTRUCTION);
			ServiceExecuter.executeInNewTx(spIn);

			spOut.put("ERROR_CODE", ErrorConstants._0000_errorCode);
			spOut.put("EXPLANATION", "Blokaj talimatı iptal işlemi başarılı olarak gerçekleşmiştir");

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