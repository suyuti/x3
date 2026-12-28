package tr.com.mkk.ksp.common;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

import javax.servlet.http.HttpServletResponse;
import javax.ws.rs.client.Client;
import javax.ws.rs.client.ClientBuilder;
import javax.ws.rs.client.Invocation.Builder;
import javax.ws.rs.client.WebTarget;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

import org.apache.commons.lang3.StringUtils;

import com.google.gson.Gson;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.intface.KSPParameterConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.BaseErrorConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Common)
public class RestClientUtil {
	
	RestClientUtil(){
		
	}
	
	public static Response restJsonCall(String url,  Object requestEntity,  boolean isPost) throws KSPException {
		
		try {
			Client client = ClientBuilder.newClient();

			WebTarget resource = client.target(url);

			Builder request = resource.request();
			request.accept(MediaType.APPLICATION_JSON);
						
			return isPost ? request.post(javax.ws.rs.client.Entity.entity(requestEntity, MediaType.APPLICATION_JSON)): request.get();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
		
	}

	public static String callGetMethod(String serviceURL, Integer connTimeout, Integer readTimeout) throws KSPException {
		String responseStr = "";
		try {
			responseStr = new HttpUtil().getStringMessageByJSON(serviceURL, connTimeout, readTimeout);
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.ERROR, "Service business error ! responseStr:" + responseStr);
			ExceptionHandler.throwException(e);
		}

		return responseStr;
	}

	public static HashMap<String, Object> callPostMethod(String serviceURL, Integer connTimeout, Integer readTimeout, Object inputObj) throws KSPException {
		return callPostMethod(serviceURL, connTimeout, readTimeout, inputObj, true);
	}
	
	@SuppressWarnings("unchecked")
	public static HashMap<String, Object> callPostMethod(String serviceURL, Integer connTimeout, Integer readTimeout, Object inputObj, boolean checkResponse) throws KSPException {
		HashMap<String, Object> responseMap = null;
		Gson gsonObj = new Gson();
		String paramJsonStr = gsonObj.toJson(inputObj);

		String responseStr = new HttpUtil().postStringMessageByJSON(serviceURL, paramJsonStr, connTimeout, readTimeout);
		if (responseStr != null) {
			try {
				responseMap = new Gson().fromJson(responseStr, HashMap.class);
			}
			catch (Exception e) {
				MkkLogger.log(MkkLevel.ERROR, "Json transform error ! responseStr:" + responseStr);
				throw new KSPException(BaseErrorConstants.RS002_errorCode, "Servis cagrimi basarisiz (POST) : " + responseStr);
			}

			if (checkResponse && !ErrorConstants._0000_errorCode.equals(responseMap.get("responseCode"))) {
				MkkLogger.log(MkkLevel.ERROR, "Service business error ! responseStr:" + responseStr);
				throw new KSPException(BaseErrorConstants.RS002_errorCode, "Servis cagrimi basarisiz (POST)");
			}
		}

		return responseMap;	
	}
	
	/**
	 * Calls rest service with header parameters
	 * 
	 * @param serviceURL
	 * @param connTimeout
	 * @param readTimeout
	 * @param inputObj
	 * @param checkResponse
	 * @param headerParams
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	public static Map<String, Object> callPostMethod(String serviceURL, Integer connTimeout, Integer readTimeout, Object inputObj, Map<String, String> headerParams) throws KSPException {
		Gson gsonObj = new Gson();
		String paramJsonStr = gsonObj.toJson(inputObj);

		String responseStr = new HttpUtil().postStringMessageByJSON(serviceURL, paramJsonStr, connTimeout, readTimeout, headerParams);
		if (responseStr != null) {
			try {
				return new Gson().fromJson(responseStr, Map.class);
			}
			catch (Exception e) {
				MkkLogger.log(MkkLevel.ERROR, "Json transform error ! responseStr:" + responseStr);
				throw new KSPException(BaseErrorConstants.RS002_errorCode, "Servis çağrımı başarısız (POST) : " + responseStr);
			}
		}

		return Collections.emptyMap();	
	}
	
	@SuppressWarnings("unchecked")
	public static Map<String, Object> callPostMethodSSL(String serviceURL, Integer connTimeout, Integer readTimeout, Object inputObj, Map<String, String> headerParams) throws KSPException {
		Gson gsonObj = new Gson();
		String paramJsonStr = gsonObj.toJson(inputObj);

		String responseStr = new HttpUtil().postStringMessageByJSONWithHeader(serviceURL, paramJsonStr, connTimeout, readTimeout, headerParams);
		if (responseStr != null) {
			try {
				return new Gson().fromJson(responseStr, Map.class);
			}
			catch (Exception e) {
				MkkLogger.log(MkkLevel.ERROR, "Json transform error ! responseStr:" + responseStr);
				throw new KSPException(BaseErrorConstants.RS002_errorCode, "Servis çağrımı başarısız (POST) : " + responseStr);
			}
		}

		return Collections.emptyMap();	
	}
	
	@MksService(serviceName = MksServiceEnum.MKS_DUMMY_DB_HEALTH_CHECK)
	public static SP dummyDBHealthCheck(SP spin) throws KSPException {
		SP outSP = new SP();
		try {
			outSP.put(KSPParameterConstants.PARAM_KEY_STATUS, dbHealthCheck(spin.getAsString(KSPParameterConstants.PARAM_KEY_DATASOURCE)));
		}
		catch(Exception e) {
			ExceptionHandler.throwException(e);
		}
		return outSP;
	}
	
	protected static boolean dbHealthCheck(String dataSource) {
		boolean result = false;
		try (PreparedStatement ps = JdbcUtil.getConnection(dataSource).prepareStatement("select * from dual")){	
			result = ps.execute();
		}
		catch (SQLException e) {
			MkkLogger.log(MkkLevel.WARN, "Error occured while checking health for DataSource : " + dataSource, e);
		}
		return result;
	}
	
	public static String getDbHealthCheckStatus(String dataSource) {
		
		boolean result = false;
		try {
			result = ServiceExecuter.executeExternalInNewTx(
						new SP()
						.setServiceName(MksServiceEnum.MKS_DUMMY_DB_HEALTH_CHECK)
						.put(KSPParameterConstants.PARAM_KEY_DATASOURCE,dataSource)
					)
					.get(KSPParameterConstants.PARAM_KEY_STATUS).toBoolean();
		}
		catch (KSPException e) {
			MkkLogger.log(MkkLevel.WARN, "getDbHealthCheckStatus >> error: ", e);
			result = false;
		}		
		return  result ? "UP":"DOWN";

	}
	
	
	public static void getDbHealthCheckStatus(String[] dataSources, HttpServletResponse response) throws IOException {
		
		response.setContentType(KSPConstants.CONTENT_TYPE_JSON);
		
		StringBuilder messageBuilder = new StringBuilder();
		String status;
		for(String dataSource : dataSources) {
			status = RestClientUtil.getDbHealthCheckStatus(dataSource);
			messageBuilder.append(String.format(KSPConstants.DUMMY_HEALTH_CHECK_DB_JSON_MESSAGE, dataSource, status));
			messageBuilder.append(KSPConstants.CSV_DELIMITER);
		}		
		
		String message = String.format(KSPConstants.DUMMY_HEALTH_CHECK_JSON_MESSAGE, StringUtils.removeEnd(messageBuilder.toString(),KSPConstants.CSV_DELIMITER));
	
		PrintWriter out = response.getWriter();
		out.println(message);

	}
	
	
	@AuroraService(serviceName = AuroraServiceEnum.AURORA_DUMMY_DB_HEALTH_CHECK)
	public static CSBag auroraDummyDbHealthCheck(CSBag inBag) throws CSException {		
		CSBag outBag = new CSBag();
		try {
			outBag.put(KSPParameterConstants.PARAM_KEY_STATUS, dbHealthCheck(inBag.get(KSPParameterConstants.PARAM_KEY_DATASOURCE).toString()));
		}
		catch(Exception e) {
			ExceptionHandler.throwCSException(e);
		}
		return outBag;
		
	}
	
}