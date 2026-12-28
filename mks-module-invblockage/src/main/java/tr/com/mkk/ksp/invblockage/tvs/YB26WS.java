/*
 * Created on 13.May.2004
 *
 * To change the template for this generated file go to
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.invblockage.tvs;

import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * 
 * @author osenkal
 *
 */
public class YB26WS {
	/**
	 * Web Servis: YB26 OTOMATIK BLOKAJ TALİMATI IPTAL
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */

	public static SP processMesssage(SP spIn) throws KSPException {
		String xmlMessage = spIn.getAsString("XML");

		tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument.InvBlockageMessage mess = ((InvBlockageMessageDocument) Tools
				.unmarshal(xmlMessage)).getInvBlockageMessage();

		tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument.InvBlockageMessage.InvBlockageBody invBlockageBody = mess
				.getInvBlockageBody();
		tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument.InvBlockageMessage.InvBlockageBody.CancelAutoBlockage cancelAutoBlockage = invBlockageBody
				.getCancelAutoBlockage();

		// Process Order
		try {
			SP spinOrder = new SP();
			spinOrder.putAll(spIn);
			spinOrder.setServiceName(MksServiceEnum.YB_CANCEL_OTO_BLOCKAGE_INSTRUCTION);

			spinOrder.put("MSG_ID", cancelAutoBlockage.getRelatedMsgId().toString());
			spinOrder.put("ORDER_INDEX", 0);
			ServiceExecuter.executeInNewTx(spinOrder);

		}
		catch (KSPException e) {
			MkkLogger.log(MkkLevel.WARN, e);
			spIn.put("ERROR_CODE", e.getCode());
			spIn.put("ERROR_DETAILS", e.getMessage());
			spIn.put("ORDER_INDEX", "0");
			spIn.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
			try {
				ServiceExecuter.execute(spIn);
			}
			catch (KSPException e1) {
				MkkLogger.log(MkkLevel.WARN, null, e);
			}
		}

		return new SP();
	}
}
