package tr.com.mkk.ksp.common;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CHANNEL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CLIENT_IP;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DP_TID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EXIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LOG_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OI_LOG_API_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RETURN_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RETURN_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_REF;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SERVICE_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TID;
import static tr.com.mkk.ksp.common.intface.OILoggerConstants.CONTENT_TYPE;
import static tr.com.mkk.ksp.common.intface.OILoggerConstants.EXECUTION_TYPE_ASYNC;
import static tr.com.mkk.ksp.common.intface.OILoggerConstants.GP_OI_LOG_HANDLER_EXECUTION_TYPE;
import static tr.com.mkk.ksp.common.intface.OILoggerConstants.LOG_TYPE_ERROR;
import static tr.com.mkk.ksp.common.intface.OILoggerConstants.LOG_TYPE_INCOMING_TO_DP;
import static tr.com.mkk.ksp.common.intface.OILoggerConstants.LOG_TYPE_INCOMING_TO_MKS;
import static tr.com.mkk.ksp.common.intface.OILoggerConstants.LOG_TYPE_RETURN_FROM_DP;
import static tr.com.mkk.ksp.common.intface.OILoggerConstants.LOG_TYPE_RETURN_FROM_MKS;
import static tr.com.mkk.ksp.common.intface.OILoggerConstants.NS_OILOGGER;
import static tr.com.mkk.ksp.common.intface.OILoggerConstants.RETURN_CODE_ERROR;
import static tr.com.mkk.ksp.common.intface.OILoggerConstants.RETURN_CODE_SUCCESS;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.lang3.StringUtils;
import org.jibx.runtime.BindingDirectory;
import org.jibx.runtime.IBindingFactory;
import org.jibx.runtime.IMarshallingContext;
import org.jibx.runtime.IUnmarshallingContext;
import org.jibx.runtime.JiBXException;
import org.terracotta.modules.ehcache.wan.IllegalConfigurationException;

import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.core.util.XmlUtil;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;
import tr.com.mkk.ws.schemas.oilogger.LogRequestType;
import tr.com.mkk.ws.schemas.oilogger.LogResultType;

public class OIMessageLoggerUtil {
	
	private static IBindingFactory logRequestTypeBindingFactory = null;
	
	private OIMessageLoggerUtil() {}
	
	public static synchronized IBindingFactory getLogRequestBindingFactory() {
		if (logRequestTypeBindingFactory == null) {
			try {
				logRequestTypeBindingFactory = BindingDirectory.getFactory(LogRequestType.class);
			}
			catch (Exception e) {
				MkkLogger.log(MkkLevel.ERROR, "Cannot get Jibx Binding Factory for LogRequestType");
				throw new IllegalConfigurationException("Cannot get Jibx Binding Factory for LogRequestType");
			}
		}

		return logRequestTypeBindingFactory;
	}
	
	public static LogResultType processOIRestLogRequest(LogRequestType logRequest) {
		LogResultType logResult = new LogResultType();
		String tid = "";
		try {

			// save the tid
			tid = logRequest.getDpTid();

			// log service call parameters
			logServiceCall(false, logRequest);

			handleOILogRequest(logRequest);

			MkkLogger.log(MkkLevel.INFO, String.format("Request processed successfully. tid[ %s ]", tid));

			// set and write the result
			logResult.setCode(RETURN_CODE_SUCCESS);
			logResult.setDesc("Success");
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, String.format("Error processing the request. tid[ %s ]", tid), e);
			// write the error result
			logResult.setCode(RETURN_CODE_ERROR);
			logResult.setDesc(null == e.getCause() ? e.getMessage() : e.getCause().toString());
		}
		return logResult;
	}

	public static void processOILogRequest(HttpServletRequest request, HttpServletResponse response) {
		processLogRequest(request, response, false);
	}
	
	public static void processTuribLogRequest(HttpServletRequest request, HttpServletResponse response){
		processLogRequest(request, response, true);
	}
	
	public static void logServiceCall(boolean isTurib, LogRequestType logRequest) {
		String logDesc = (isTurib ? "Turib" : "OI").concat(" Service Call Log");
		StringBuilder logBuilder = new StringBuilder();
		logBuilder.append(logDesc);
		logBuilder.append("\n---------------------------------------------------------------------------------------------------\n");
		logBuilder.append(String.format(" LogType........: %s%n SenderRef......: %s%n MemberCode.....: %s%n ServiceName....: %s%n DP_TID.........: %s%n Channel........: %s%n Api............: %s%n Result.........: %s",
				                      getLogTypeDesc(logRequest.getLogType()),
				                      Tools.defaultEmptyIfNull(logRequest.getSenderRef()),
                                      Tools.defaultEmptyIfNull(logRequest.getMemberCode()),
                                      Tools.defaultEmptyIfNull(logRequest.getServiceName()),
                                      Tools.defaultEmptyIfNull(logRequest.getDpTid()),
                                      Tools.defaultEmptyIfNull(logRequest.getChannel()),
                                      Tools.defaultEmptyIfNull(logRequest.getApi()),
                                      Tools.defaultEmptyIfNull(logRequest.getReturnCode()) + " - " + Tools.defaultEmptyIfNull(logRequest.getReturnDesc())));
		logBuilder.append("\n---------------------------------------------------------------------------------------------------\n");
		logBuilder.append(StringUtils.equals(logRequest.getApi(), "REST") ?  logRequest.getMessage() : XmlUtil.formatXMLContent(logRequest.getMessage()));
		logBuilder.append("\n");
		MkkLogger.log(MkkLevel.INFO, logBuilder.toString());
	}
	
	public static void setResult(String code, String desc, OutputStream outputStream) {
		LogResultType result = new LogResultType();
		result.setCode(code);
		result.setDesc(desc);

		IMarshallingContext mctx = null;
		try {
			mctx = getLogRequestBindingFactory().createMarshallingContext();
			mctx.marshalDocument(result, StandardCharsets.UTF_8.toString(), null, outputStream);
		}
		catch (JiBXException e) {
			MkkLogger.log(MkkLevel.WARN, String.format("Error marshalling the response [code: %s] [desc: %s] !", code , desc), e);

			try {
				outputStream.write(OIMessageLoggerUtil.getLogResult(code, desc).getBytes(StandardCharsets.UTF_8));
				outputStream.flush();
			}
			catch (Exception exc) {
				MkkLogger.log(MkkLevel.WARN, String.format("Error writing the response [code: %s] [desc: %s] !", code , desc), exc);
			}
		}
	}
	
	private static void processLogRequest(HttpServletRequest request, HttpServletResponse response, boolean isTurib){
		// set response content type
		response.setContentType(CONTENT_TYPE);

		String tid = "";
		try {
			// unmarshall the request: build the LogRequestType object
			IUnmarshallingContext uctx = getLogRequestBindingFactory().createUnmarshallingContext();
			LogRequestType logRequest = (LogRequestType) uctx.unmarshalDocument(request.getInputStream(), null);

			// save the tid
			tid = logRequest.getDpTid();

			// log service call parameters
			logServiceCall(isTurib, logRequest);

			if (isTurib) {
				// handle the request only log type in (1, 4, E)
				if (LOG_TYPE_INCOMING_TO_DP.equals(logRequest.getLogType()) || LOG_TYPE_RETURN_FROM_DP.equals(logRequest.getLogType()) || LOG_TYPE_ERROR.equals(logRequest.getLogType()))
					handleTuribLogRequest(logRequest);
				else
					MkkLogger.log(MkkLevel.INFO, String.format("Message ignored and not save to DB! tid[ %s ] logType [ %s ]", tid, logRequest.getLogType()));
			}
			else {
				handleOILogRequest(logRequest);
			}

			MkkLogger.log(MkkLevel.INFO, String.format("Request processed successfully. tid[ %s ]", tid));

			// set and write the result
			setResult(RETURN_CODE_SUCCESS, "Success", response.getOutputStream());
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, String.format("Error processing the request. tid[ %s ]", tid), e);

			try {
				// write the error result
				setResult(RETURN_CODE_ERROR, null == e.getCause() ? e.getMessage() : e.getCause().toString(), response.getOutputStream());
			}
			catch (IOException ioExp) {
				MkkLogger.log(MkkLevel.ERROR, "Get IOException for response.getOutputStream() !! ", ioExp);
			}
		}
	}
	
	private static String getLogResult(String code, String desc) {
		StringBuilder logBuilder = new StringBuilder();
		logBuilder.append("<logresult xmlns=\"").append(NS_OILOGGER).append("\">")
		        .append("<code>").append(code).append("</code>")
		        .append("<desc>").append(desc).append("</desc>")
		        .append("</logresult>");

		return logBuilder.toString();
	}
	
	private static String getLogTypeDesc(String logType) {
		switch (logType) {
		case LOG_TYPE_INCOMING_TO_DP:
			return "Incoming Message to DP (1)";
		case LOG_TYPE_INCOMING_TO_MKS:
			return "Incoming Message to MKS (2)";
		case LOG_TYPE_RETURN_FROM_MKS:
			return "Incoming Message from MKS (3)";
		case LOG_TYPE_RETURN_FROM_DP:
			return "Return Message from DP (4)";
		case LOG_TYPE_ERROR:
			return "Error Message (E)";
		default:
			return logType;
		}
	}
	
	private static void handleTuribLogRequest(LogRequestType logRequest) {
		try {
			SP loggerSP = new SP();
			loggerSP.setServiceName(MksServiceEnum.TURIB_IO_MESSAGE_LOGGER);
			loggerSP.put(PARAM_KEY_CLIENT_IP    	, logRequest.getClientIP());
			loggerSP.put(PARAM_KEY_CHANNEL      	, logRequest.getChannel());
			loggerSP.put(PARAM_KEY_DP_TID       	, logRequest.getDpTid());
			loggerSP.put(PARAM_KEY_LOG_TYPE     	, logRequest.getLogType());
			loggerSP.put(PARAM_KEY_MEMBER_CODE  	, logRequest.getMemberCode());
			loggerSP.put(PARAM_KEY_MESSAGE      	, logRequest.getMessage());
			loggerSP.put(PARAM_KEY_MESSAGE_ID   	, logRequest.getMessageId());
			loggerSP.put(PARAM_KEY_SENDER_REF   	, logRequest.getSenderRef());
			loggerSP.put(PARAM_KEY_SERVICE_NAME 	, logRequest.getServiceName());
			loggerSP.put(PARAM_KEY_RETURN_CODE  	, logRequest.getReturnCode());
			loggerSP.put(PARAM_KEY_RETURN_DESC  	, logRequest.getReturnDesc());
			loggerSP.put(PARAM_KEY_OI_LOG_API_TYPE  , logRequest.getApi());


			String executeType = CacheUtil.getGeneralParamValue(GP_OI_LOG_HANDLER_EXECUTION_TYPE, EXECUTION_TYPE_ASYNC);
			if (executeType.equals(EXECUTION_TYPE_ASYNC))
				ServiceExecuter.executeTuribInQueue(loggerSP, JMSConstants.WEBLOGIC_JMS_TURIB_MESSAGES_QUEUENAME);
			else
				ServiceExecuter.executeTuribInNewTx(loggerSP);
		}
		catch (KSPException e) {
			MkkLogger.log(MkkLevel.WARN, String.format("handleTuribLogRequest >> Error occured while logging Turib OI message. tid[ %s ] ", logRequest.getDpTid()), e);
		}
	}
	
	private static void handleOILogRequest(LogRequestType logRequest) throws KSPException {
		try {
			SP param = new SP();
			param.setServiceName(MksServiceEnum.HANDLE_IO_MESSAGE);
			safeInsert(param, PARAM_KEY_CLIENT_IP    	, logRequest.getClientIP());
			safeInsert(param, PARAM_KEY_CHANNEL      	, logRequest.getChannel());
			safeInsert(param, PARAM_KEY_DP_TID       	, logRequest.getDpTid());
			safeInsert(param, PARAM_KEY_LOG_TYPE     	, logRequest.getLogType());
			safeInsert(param, PARAM_KEY_SERVICE_NAME 	, logRequest.getServiceName());
			safeInsert(param, PARAM_KEY_MEMBER_CODE  	, logRequest.getMemberCode());
			safeInsert(param, PARAM_KEY_MESSAGE      	, logRequest.getMessage());
			safeInsert(param, PARAM_KEY_MESSAGE_ID   	, logRequest.getMessageId());
			safeInsert(param, PARAM_KEY_SENDER_REF   	, logRequest.getSenderRef());
			safeInsert(param, PARAM_KEY_RETURN_CODE  	, logRequest.getReturnCode());
			safeInsert(param, PARAM_KEY_RETURN_DESC  	, logRequest.getReturnDesc());
			safeInsert(param, PARAM_KEY_OI_LOG_API_TYPE , logRequest.getApi());


			SP findSP = new SP();
			findSP.put(PARAM_KEY_TID, logRequest.getDpTid());
			findSP.setServiceName(MksServiceEnum.FIND_IO_MESSAGE);
			findSP = ServiceExecuter.executeOIInNewTx(findSP);

			if (findSP.get(PARAM_KEY_EXIST).toBoolean()) {
				MkkLogger.log(MkkLevel.DEBUG, "Message with tid " + logRequest.getDpTid() + " already exists in the db! Will set as a detail.");
				safeInsert(param, PARAM_KEY_OID, findSP.getAsString(PARAM_KEY_OID));
			}
			else {
				// first arrival of the message
				// first, save the master message
				param.setServiceName(MksServiceEnum.CREATE_IO_MESSAGE);
				SP newSP = ServiceExecuter.executeOIInNewTx(param);
				param.put(PARAM_KEY_OID, newSP.getAsString(PARAM_KEY_OID));
				param.setServiceName(MksServiceEnum.HANDLE_IO_MESSAGE);
			}

			String executeType = CacheUtil.getGeneralParamByKeyCode(GP_OI_LOG_HANDLER_EXECUTION_TYPE, EXECUTION_TYPE_ASYNC).getKeyValue();

			if (executeType.equals(EXECUTION_TYPE_ASYNC)) {
				ServiceExecuter.executeOIInQueue(param, JMSConstants.WEBLOGIC_JMS_OI_MESSAGES_QUEUENAME);
			}
			else {
				try {
					ServiceExecuter.executeOIInNewTx(param);
				}
				catch (KSPException e) {
					MkkLogger.log(MkkLevel.WARN, "handleOILogRequest >> TID:" + logRequest.getDpTid() + " has error : ", e);
				}
			}
		}
		catch (Exception ex) {
			ExceptionHandler.throwException(ex);
		}
	}
	
	private static void safeInsert(SP sp, String key, String value) {
		if (value != null)
			sp.put(key, value);
	}
}