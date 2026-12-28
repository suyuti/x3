package tr.com.mkk.mks.rest.api.util;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.gson.Gson;
import org.apache.commons.lang3.StringUtils;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.orm.ErrorCode;
import tr.com.mkk.ksp.core.constants.BaseConstants;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.ErrorCodeModel;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;
import tr.com.mkk.mks.rest.api.v1.model.*;

import javax.ws.rs.core.Response;
import javax.ws.rs.core.Response.Status;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static tr.com.mkk.ksp.common.intface.KSPConstants.MKK_CODE;
import static tr.com.mkk.ksp.common.intface.KSPConstants.EXCLUDED_SENDER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.*;

public class ApiUtil {
	
	public static final String SUCCESS_CODE = "0000";
	public static final String SUCCESS = "Başarılı";
	public static final String GP_API_JWT_LOG_ENABLED = "API_JWT_LOG_ENABLED";
	public static final String REST = "REST";
	public static final String LINE_BREAK = "\r\n";
	public static final String DAPOS = "\"";
	public static final String REGEX_RESPONSE_CODE = "\"responseCode\":\"(.+?)\"";

	ApiUtil() {
	}

	public static MkkResponse getMkkResponse(ResponseHeader responseHeader, Exception e) {
		MkkResponse mkkResponse = new MkkResponse();
		responseHeader.setReceiverMember(StringUtils.defaultString(responseHeader.getReceiverMember(), MKK_CODE));
		mkkResponse.setResponseHeader(responseHeader);
		if (e == null) {
			mkkResponse.setResponseCode(SUCCESS_CODE);
			mkkResponse.setResponseDesc(SUCCESS);
		}
		else {
			KSPException kex = new KSPException(e);
			mkkResponse.setResponseCode(kex.getCode());
			mkkResponse.setResponseDesc(kex.getCause().getMessage());
		}
		return mkkResponse;
	}


	public static MkkFaultResponse getMkkFaultResponse(ResponseHeader responseHeader, Exception e) {
		MkkFaultResponse mkkFaultResponse = new MkkFaultResponse();
		if (responseHeader != null) {
			responseHeader.setReceiverMember(StringUtils.defaultString(responseHeader.getReceiverMember(), MKK_CODE));
			mkkFaultResponse.setResponseHeader(responseHeader);
		}
		KSPException kex = new KSPException(e);
		mkkFaultResponse.setFaultCode(kex.getCode());
		mkkFaultResponse.setFaultDesc(kex.getCause().getMessage());
		return mkkFaultResponse;
	}

	public static ResponseType getResponseType(Exception e) {
		ResponseType responseType = new ResponseType();
		if (e == null) {
			responseType.setResponseCode(ErrorConstants._0000_errorCode);
			responseType.setResponseDesc(SUCCESS);
		}
		else {
			KSPException kex = new KSPException(e);
			responseType.setResponseCode(kex.getCode());
			responseType.setResponseDesc(kex.getCause().getMessage());
		}
		return responseType;
	}
	
	public static ResponseType getResponseType(String code, String desc) {
		ResponseType responseType = new ResponseType();
		responseType.setResponseCode(code);
		responseType.setResponseDesc(desc);
		return responseType;
	}

	public static String serializeObject(Object object) throws JsonProcessingException {
		ObjectMapper om = new ObjectMapper();
		return om.writeValueAsString(object);
	}

	public static SP createMessage(RequestHeader requestHeader, ResponseHeader responseHeader, String message, ApiType api) throws KSPException {
		return createMessage(requestHeader, responseHeader, message, api, true);
	}

	public static SP createMessageAuthless(RequestHeader requestHeader, ResponseHeader responseHeader, String message, ApiType api) throws KSPException {
		return createMessage(requestHeader, responseHeader, message, api, false);
	}

	protected static SP createMessage(RequestHeader requestHeader, ResponseHeader responseHeader, String message, ApiType api, boolean checkAuth) throws KSPException {
		try {
			SP spIn = new SP();

			MkkLogger.log(MkkLevel.INFO, api.getApiName() + " Sender Referece : " + requestHeader.getSenderReference() + "" + (!api.equals(ApiType.AUTH_API) ? " Request: \n " + message : ""));

			int channel = BaseConstants.CHANNEL_ONLINE_INTEGRATION;

			String username = requestHeader.getSenderMember() + "99";
            
			if (!StringUtils.startsWith(requestHeader.getSender(), username))
				throw new KSPException(ErrorConstants.MY199_errorCode, "Online servisi çalıştırmak için uygun kullanıcı bilgisi giriniz.{0}", new String[]{requestHeader.getSender()});


			MKKDateTime today = new MKKDateTime(true);
			spIn.put(PARAM_KEY_SENDER, requestHeader.getSender());
			spIn.put(PARAM_KEY_SENDER_MEMBER, requestHeader.getSenderMember());
			spIn.put(PARAM_KEY_RECEIVER, MKK_CODE);
			spIn.put(PARAM_KEY_SENDER_REFERENCE, requestHeader.getSenderReference());
			spIn.put(PARAM_KEY_VERSION, BaseConstants.VERSION);
			spIn.put(PARAM_KEY_PREPARATION_DATE, today.toString());
			spIn.put(PARAM_KEY_RECEIVED_DATE, today.toString());
			spIn.put(PARAM_KEY_PURPOSE, api.getMsgFunction());
			spIn.put(PARAM_KEY_TYPE, api.getMsgType());
			spIn.put(PARAM_KEY_XML, message);
			spIn.put(PARAM_KEY_MSG_CHANNEL, channel);
			spIn.put(PARAM_KEY_API_TYPE, REST);

			if (!checkAuth)
				spIn.put("MSG_CHECK_AUTHENTICATION", false);
			spIn.setServiceName(MksServiceEnum.ACCESS_CONTROL_PROCESS_MESSAGE);
			SP spOut = ServiceExecuter.executeInNewTx(spIn);
			responseHeader.setMessageId(spOut.getAsString(PARAM_KEY_MESSAGE_ID));
			spOut.put(PARAM_KEY_API_TYPE, REST);

			return spOut;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			responseHeader.setSenderReference(requestHeader.getSenderReference());
			responseHeader.setReceiverMember(StringUtils.defaultString(requestHeader.getSenderMember(), MKK_CODE));
		}
		return null;
	}
	
	public static SP createMessageForSgk(RequestHeader requestHeader, ResponseHeader responseHeader, String message, ApiType api, boolean checkAuth) throws KSPException {
		try {
			
			if(!EXCLUDED_SENDER.contains(requestHeader.getSender())){
				throw new KSPException(ErrorConstants.Y350_errorCode, "Gönderilen üye kodu ile sorgulama yapılamamaktadır.");
			}
			SP spIn = new SP();

			MkkLogger.log(MkkLevel.INFO, api.getApiName() + " Sender Referece : " + requestHeader.getSenderReference() + "" + (!api.equals(ApiType.AUTH_API) ? " Request: \n " + message : ""));

			int channel = BaseConstants.CHANNEL_ONLINE_INTEGRATION;

			MKKDateTime today = new MKKDateTime(true);
			spIn.put(PARAM_KEY_SENDER, requestHeader.getSender());
			spIn.put(PARAM_KEY_SENDER_MEMBER, requestHeader.getSenderMember());
			spIn.put(PARAM_KEY_RECEIVER, MKK_CODE);
			spIn.put(PARAM_KEY_SENDER_REFERENCE, requestHeader.getSenderReference());
			spIn.put(PARAM_KEY_VERSION, BaseConstants.VERSION);
			spIn.put(PARAM_KEY_PREPARATION_DATE, today.toString());
			spIn.put(PARAM_KEY_RECEIVED_DATE, today.toString());
			spIn.put(PARAM_KEY_PURPOSE, api.getMsgFunction());
			spIn.put(PARAM_KEY_TYPE, api.getMsgType());
			spIn.put(PARAM_KEY_XML, message);
			spIn.put(PARAM_KEY_MSG_CHANNEL, channel);
			spIn.put(PARAM_KEY_API_TYPE, REST);

			if (!checkAuth)
				spIn.put("MSG_CHECK_AUTHENTICATION", false);
			spIn.setServiceName(MksServiceEnum.ACCESS_CONTROL_PROCESS_MESSAGE);
			SP spOut = ServiceExecuter.executeInNewTx(spIn);
			responseHeader.setMessageId(spOut.getAsString(PARAM_KEY_MESSAGE_ID));
			spOut.put(PARAM_KEY_API_TYPE, REST);

			return spOut;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			responseHeader.setSenderReference(requestHeader.getSenderReference());
			responseHeader.setReceiverMember(StringUtils.defaultString(requestHeader.getSenderMember(), MKK_CODE));
		}
		return null;
	}

	public static void updateMessage(String messageId, String senderRef, Response response, ApiType api) {
		String responseMessage = "";
		try {
			SP updateMessageSP = new SP();
			if(messageId != null) {
				responseMessage =  new Gson().toJson(response.getEntity());
								
				Pattern patternResponse = Pattern.compile(REGEX_RESPONSE_CODE);
				Matcher matcherResponse = patternResponse.matcher(responseMessage);
	
				String errorCode = response.getStatus() == Status.OK.getStatusCode() ? ErrorConstants._0000_errorCode : ErrorConstants.SYS0_errorCode;
				if (matcherResponse.find()) {
					errorCode = matcherResponse.group(1);
				}	
								
				updateMessageSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_UPDATE_MESSAGE);
				updateMessageSP.put(PARAM_KEY_MESSAGE_ID, messageId);
				updateMessageSP.put(PARAM_KEY_RETURN_MESSAGE, responseMessage);
				ErrorCode ec = new ErrorCodeModel().findByErrorCode(errorCode);
				updateMessageSP.put(PARAM_KEY_ERROR_CODE_OID, ec == null ?  new ErrorCodeModel().findByErrorCode(ErrorConstants.SYS0_errorCode).getObjid() : ec.getObjid());
				ServiceExecuter.executeInNewTx(updateMessageSP);
			}
			else
				MkkLogger.log(MkkLevel.WARN, "ApiUtil >> Warning,  while updating message! messageId is null senderRef: " + senderRef);
				
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "ApiUtil >> Error occured while updating message! messageId : " + messageId, e);
		}
		finally {
			MkkLogger.log(MkkLevel.INFO, String.format("%s SenderReferece : %s Response: %n%s", api.getApiName(), senderRef, responseMessage));
		}
	}

	public static void callAccessControlAskForPrivilage(String sender, String senderMember, ApiType api) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
		spIn.put(PARAM_KEY_USER_CODE, sender);
		spIn.put(PARAM_KEY_MBR_ID, senderMember);
		spIn.put(PARAM_KEY_MSG_TYPE, api.getMsgType());
		spIn.put(PARAM_KEY_MSG_PURPOSE, api.getMsgFunction());
		SP authSP = ServiceExecuter.executeInNewTx(spIn);
		if (authSP.isEmpty()) 
			throw new KSPException(ErrorConstants.MY04_errorCode, "Mesajı gönderen kullanıcının, mesaj bazında yetkisi olmalıdır.");
	}
	
	public static void callAccessControlAskForPrivilage(String sender, String senderMember, String msgType, String msgFunction) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
		spIn.put(PARAM_KEY_USER_CODE, sender);
		spIn.put(PARAM_KEY_MBR_ID, senderMember);
		spIn.put(PARAM_KEY_MSG_TYPE, msgType);
		spIn.put(PARAM_KEY_MSG_PURPOSE, msgFunction);
		SP authSP = ServiceExecuter.executeInNewTx(spIn);
		if (authSP.isEmpty()) 
			throw new KSPException(ErrorConstants.MY04_errorCode, "Mesajı gönderen kullanıcının, mesaj bazında yetkisi olmalıdır.");
	}

	public static <T> T objectsFromJson(String json, Class<T> classOfT) throws KSPException {
		try {
			ObjectMapper objectMapper = new ObjectMapper();
			
			return  objectMapper.readValue(json, classOfT);
		}
		catch (Exception e) {
			throw new KSPException(ErrorConstants.OE001_errorCode, "Erişilen mesaj içeriği JSON mesajına dönüştürülememiştir. {0}", new String[] { e.getMessage() });
		}
	}
	
	/**
	 * Convert the given object to string with each line indented by 4 spaces (except the first line).
	 */
	public static String toIndentedString(java.lang.Object o) {
		if (o == null)
			return "null";

		return o.toString().replace("\n", "\n    ");
	}

	public static boolean isObjectFilled(Object obj) {
		if (obj == null)
			return false;

		try {
			for (Method method : obj.getClass().getMethods()) {
				// Sadece "get" ile başlayan ve parametre almayan metotları al
				if (method.getName().startsWith("get") && method.getParameterCount() == 0) {
					Object value = method.invoke(obj);

					if (value != null) {
						if (value instanceof String) {
							if (!((String) value).trim().isEmpty()) {
								return true;
							}
						} else {
							return true;
						}
					}
				}
			}
		} catch (Exception e) {
			MkkLogger.log(MkkLevel.ERROR, e);
		}

		return false;
	}

}