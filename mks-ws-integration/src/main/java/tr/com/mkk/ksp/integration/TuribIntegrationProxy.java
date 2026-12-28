package tr.com.mkk.ksp.integration;

import java.util.HashMap;
import java.util.List;

import org.apache.commons.lang3.StringUtils;

import com.google.gson.internal.LinkedTreeMap;

import tr.com.mkk.ksp.common.RestClientUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPParameterConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * @author merden
 */

@Component(name = MksComponent.WS_Integration)
public class TuribIntegrationProxy {

	private static final String TVS_ELUS_ISIN_WEB_SERVICE_REST_URL 			= "TVS_ELUS_ISIN_WEB_SERVICE_REST_URL";
	private static final String TVS_ELUS_ISIN_WEB_SERVICE_CONN_TIMEOUT 		= "TVS_ELUS_ISIN_WEB_SERVICE_CONN_TIMEOUT";
	private static final String TVS_ELUS_ISIN_WEB_SERVICE_READ_TIMEOUT 		= "TVS_ELUS_ISIN_WEB_SERVICE_READ_TIMEOUT";

	private static final String ERROR_CODE 									= "errorCode";
	private static final String ERROR_MESSAGE 								= "errorMessage";
	private static final String RESULT_LIST 								= "resultList";
	
	@MksService(serviceName = MksServiceEnum.OI_TVS_ELUS_ISIN_OPERATIONS)
	public SP elusIsinOperations(SP spIn) throws KSPException {
		SP retSP = new SP();
		try {
			String logPrefix = "OI_TVS_ELUS_ISIN_OPERATIONS >> ";
			String serviceUrl = CacheUtil.getGeneralParamValue(TVS_ELUS_ISIN_WEB_SERVICE_REST_URL, "");
			int serviceConnTimeout = Integer.parseInt(CacheUtil.getGeneralParamValue(TVS_ELUS_ISIN_WEB_SERVICE_CONN_TIMEOUT, "10000"));
			int serviceReadTimeout = Integer.parseInt(CacheUtil.getGeneralParamValue(TVS_ELUS_ISIN_WEB_SERVICE_READ_TIMEOUT, "20000"));
			
			@SuppressWarnings("unchecked")
			HashMap<String, Object> requestMap = (HashMap<String, Object>)spIn.getAsObject(KSPParameterConstants.PARAM_KEY_REQUEST);
			
			retSP.put(KSPParameterConstants.PARAM_KEY_LOG_REQUEST, requestMap.toString());
			
			MkkLogger.log(MkkLevel.INFO, logPrefix + "request: " + retSP.getAsString(KSPParameterConstants.PARAM_KEY_LOG_REQUEST));
			
			HashMap<String, Object> responseMap = RestClientUtil.callPostMethod(serviceUrl, serviceConnTimeout, serviceReadTimeout, requestMap, false);

			retSP.put(KSPParameterConstants.PARAM_KEY_LOG_RESPONSE, responseMap.toString());
			
			MkkLogger.log(MkkLevel.INFO, logPrefix + "response: " + retSP.getAsString(KSPParameterConstants.PARAM_KEY_LOG_RESPONSE));
			
			String errorCode = Tools.defaultEmptyIfNull(responseMap.get(ERROR_CODE));
			String errorMessage = Tools.defaultEmptyIfNull(responseMap.get(ERROR_MESSAGE));
			
			if(StringUtils.isBlank(errorCode)) {
				List<LinkedTreeMap<String, Object>> resultList = (List<LinkedTreeMap<String, Object>>)responseMap.get(RESULT_LIST);
				if(!resultList.isEmpty()) {
					retSP.putObject(KSPParameterConstants.PARAM_KEY_RESPONSE, resultList.get(0));
				}
			}else {
				throw new KSPException(ErrorConstants.US999_errorCode, "Takasbank Elüs isin web servisi hata aldı: hata kodu: {0}, hata açıklaması: {1}", new String[] {errorCode,errorMessage});
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return retSP;
	}
}