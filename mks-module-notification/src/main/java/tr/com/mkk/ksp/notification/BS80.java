package tr.com.mkk.ksp.notification;

import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

/**
 * @author merden
 *
 * 
 * 
 * @param spin
 * @throws KSPException FOP_BS80_TRANSFER_NOTIFICATION
 */
@Component(name = MksComponent.Notification)
public class BS80 {

	@MksService(serviceName = MksServiceEnum.FOP_BS80_TRANSFER_NOTIFICATION)
	public SP transferNotification(SP spin) throws KSPException {
		try {
			SP processSP = new SP();
			processSP.setServiceName(MksServiceEnum.FOP_TRANSFER_NOTIFICATION);
			processSP.put("MAX_QUERY_COUNT", spin.get("MAX_QUERY_COUNT"));
			ServiceExecuter.executeInNewTx(processSP);
			spin.put(KSPConstants.JOB_QUERY_SIZE, processSP.getIntOrZero(KSPConstants.JOB_QUERY_SIZE));

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}
}