package tr.com.mkk.ksp.common;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SESSION_PARAM_KEY;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SESSION_PARAM_VALUE;

import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

@Component(name = MksComponent.Common)
public class AuroraSessionUtil {

	/**
	 * İlgili session parametresinin değerini döner
	 * 
	 * CAST Bulguları için kullanılmaktadır.
	 * 
	 * @param sessionParamKey
	 * @return
	 * @throws KSPException 
	 */
	public static String getAuroraSessionParameter(String sessionParamKey) throws KSPException {
		SP serviceSP = new SP();
		serviceSP.setServiceName(MksServiceEnum.COMMON_GET_AURORA_SESSION_PARAMETER);
		serviceSP.put(PARAM_KEY_SESSION_PARAM_KEY, sessionParamKey);
		
		return ServiceExecuter.execute(serviceSP).getAsString(PARAM_KEY_SESSION_PARAM_VALUE);
	}
	
	/**
	 * İlgili session parametresinin değerini döner
	 * 
	 * CAST Bulguları için kullanılmaktadır.
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.COMMON_GET_AURORA_SESSION_PARAMETER)
	public SP saveOrUpdateEntity(SP spIn) throws KSPException {
		SP spOut = new SP();
		try {
			String sessionParamKey = spIn.getAsString(PARAM_KEY_SESSION_PARAM_KEY);
				
			spOut.put(PARAM_KEY_SESSION_PARAM_VALUE, CSSession.getSession().getSessionParameter(sessionParamKey).toString());
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}
}