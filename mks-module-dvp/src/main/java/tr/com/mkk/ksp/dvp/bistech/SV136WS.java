/*
 * Created on 26.May.2004
 *
 * To change the template for this generated file go to
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.dvp.bistech;

import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * 
 * @author osenkal
 *
 *         Window - Preferences - Java - Code Style - Code Templates
 */
public class SV136WS {
	/**
	 * Web Servis : SV36 SV SÖZLEŞME İPTAL ET(ONAY-İPTAL)
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	public static SP processMessageRefuseApprove(SP spIn) throws KSPException {
		try {
			spIn.put("ORDER_INDEX", "0");
			spIn.setServiceName(MksServiceEnum.SV_SV136_CANCELCONTRACT_APPROVE_BISTECH);
			ServiceExecuter.execute(spIn);
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, e);
			spIn.put("ERROR_DETAILS_DVP", e.getMessage());

		}
		finally {
			MkkLogger.log(MkkLevel.INFO, "Referans : " + spIn.getAsString("SENDER_REFERENCE") + " SV136WS processMessage bitti!");
		}
		return new SP();
	}
}
