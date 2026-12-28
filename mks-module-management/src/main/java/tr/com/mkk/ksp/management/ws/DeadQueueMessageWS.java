package tr.com.mkk.ksp.management.ws;

import static tr.com.mkk.ksp.common.intface.KspServiceParamConstants.SERVICE_KEY_DURATION;

import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.RestService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.management.DeadQueueMessage;

@Component(name = MksComponent.Management)
public class DeadQueueMessageWS  {

	@RestService(allowedChannelNames = KSPConstants.MSG_CHANNEL_STR_ZABBIX)
	@MksService(serviceName = MksServiceEnum.QUERY_DEAD_QUEUE_MESSAGES )
	public SP getQueryDeadQueueMessages(SP spIn) throws KSPException {
		SP spOut = null;
		try {
			String duration = spIn.getAsString(SERVICE_KEY_DURATION);
			int  durationLimit = Integer.parseInt(CacheUtil.getGeneralParamValue(KSPConstants.GENERAL_PARAM_QUERY_DEAD_QUEUE_MESSAGES_DURATION_LIMIT, "1441"));

			if (Integer.parseInt(duration) < durationLimit) {
				spOut = DeadQueueMessage.getDeadQueueMessage(duration);
			}
			else {
				throw new KSPException(ErrorConstants.MN24_errorCode, "Duartion max. değer aşıldı.");
			}
		}
		catch (KSPException e) {
			ExceptionHandler.throwException(e);
		}
		return spOut;
	}
}
