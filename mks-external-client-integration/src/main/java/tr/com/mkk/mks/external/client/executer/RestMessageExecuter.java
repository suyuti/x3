package tr.com.mkk.mks.external.client.executer;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.MksServiceContent;
import tr.com.mkk.ksp.common.base.MksServiceRepository;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.mks.external.client.internal.ClientConstants;

public class RestMessageExecuter extends ExternalMessageExecuter {

	public RestMessageExecuter(String messageChannelStr) throws KSPException {
		super(messageChannelStr, ClientConstants.DEFAULT_MSG_TYPE, ClientConstants.PURPOSE_REST_OPERATION, ClientConstants.SERVICE_TYPE_REST);
	}
	
	@Override
	protected void checkServicePrivilege(String serviceName) throws KSPException {
		MksServiceContent mksService = MksServiceRepository.getService(serviceName);
		if (mksService == null)
			throw new KSPException(ErrorConstants.WS030_errorCode, "[ " + serviceName + " ] servis tanımı bulunamadı.", new String[] { serviceName });
		
		// Check service is have rest service privilege
		if (!mksService.hasRestServicePrivilege(this.channel.getName()))
			throw new KSPException(ErrorConstants.WS031_errorCode, "[ " + serviceName + " ] servisi ilgili kanal için rest olarak kullanıma açık değildir.", new String[] { serviceName });
		
		if (StringUtils.isNotBlank(mksService.getMsgType()))
			setMsgType(mksService.getMsgType());

		if (StringUtils.isNotBlank(mksService.getMsgFunction()))
			setMsgFunction(mksService.getMsgFunction());
	}
}