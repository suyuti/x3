package tr.com.mkk.mks.external.client.executer;

import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.MksServiceContent;
import tr.com.mkk.ksp.common.base.MksServiceRepository;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.mks.external.client.internal.ClientConstants;

public class ClientMessageExecuter extends ExternalMessageExecuter {

	public ClientMessageExecuter(String messageChannelStr) throws KSPException {
		// Setting default msgType, msgFunction
		super(messageChannelStr, ClientConstants.DEFAULT_MSG_TYPE, ClientConstants.PURPOSE_CLIENT_OPERATION, ClientConstants.SERVICE_TYPE_CLIENT);
	}
	
	@Override
	protected void checkServicePrivilege(String serviceName) throws KSPException {
		MksServiceContent mksService = MksServiceRepository.getService(serviceName);
		if (mksService == null)
			throw new KSPException(ErrorConstants.WS030_errorCode, "[ " + serviceName + " ] servis tanımı bulunamadı.", new String[] { serviceName });
		
		// Check service is have remote access
		if (!mksService.isRemoteAccess())
			throw new KSPException(ErrorConstants.WS026_errorCode, "[ " + serviceName + " ] servisi dış kullanıma açık değildir.", new String[] { serviceName });			
	}
}