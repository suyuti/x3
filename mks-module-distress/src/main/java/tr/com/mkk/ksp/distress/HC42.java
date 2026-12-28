package tr.com.mkk.ksp.distress;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_OID;

import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

@Component(name = MksComponent.Distress)
public class HC42 {

	/**
	 * Processes Dist Online Conformities Records on 14:00
	 * 
	 * https://confluence.mkk.com.tr/pages/viewpage.action?pageId=6520874
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.DISTRESS_HC42_MAKE_ONLINE_CONFORMITY_1400)
	public SP processMakeOnlineConformity1400(SP spIn) throws KSPException {
		SP spOut = new SP();
		int orderSum = 0;
		try {
			
			orderSum = HC40.processOnlineConformities(spIn.getAsStringNotFound(PARAM_KEY_DATE), spIn.getAsString(PARAM_KEY_MESSAGE_OID), true);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			spIn.put(KSPConstants.JOB_QUERY_SIZE, orderSum);
		}

		return spOut;
	}
}