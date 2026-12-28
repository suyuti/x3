package tr.com.mkk.turib.executer;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_API_TYPE;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import tr.com.mkk.ksp.accesscontrol.orm.MessageChannel;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.MksServiceRepository;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.intface.KSPParameterConstants;
import tr.com.mkk.ksp.core.constants.BaseConstants;
import tr.com.mkk.ksp.core.constants.BaseErrorConstants;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.MessageExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

public class TuribMessageExecuter extends MessageExecuter {

	public static final String SYSTEM_ERROR_CODE = "SYSTEM_ERROR_CODE";

	public static final String SYSTEM_ERROR_MESSAGE = "SYSTEM_ERROR_MESSAGE";

	public static final String SYSTEM_DETAILED_ERROR_MESSAGE = "SYSTEM_DETAILED_ERROR_MESSAGE";

	public TuribMessageExecuter(MessageChannel channel) {
		super();
		if (null == channel)
			throw new IllegalArgumentException("Parameter [channel] cannot be null.");
		this.channel = channel;
	}

	public TuribMessageExecuter(int channel, String executeType, String msgExecuteQueue) {
		super(channel, executeType, msgExecuteQueue);
	}

	public SP process(SP inSP) throws Exception {
		SP executionSP = null;
		SP messageSP = null;
		String senderReference = "";

		try {
			inSP.put(PARAM_KEY_API_TYPE, BaseConstants.SOAP_API_TYPE);
			senderReference = inSP.existsKey(KSPConstants.MESSAGE_PARAM_SENDER_REFERENCE) ? inSP.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_REFERENCE) : "";
			executionSP = new SP(inSP);
			executionSP.setServiceName(MksServiceEnum.valueOf(executionSP.getAsString(KSPParameterConstants.PARAM_KEY_ACTUAL_SERVICE)));
			messageSP = doAccessControl(inSP);
			executionSP.putAll(messageSP);

			SP returnSP = doActualExecution(executionSP);

			returnSP.put("RESULT", BaseErrorConstants._0000_errorCode);
			returnSP.put(KSPConstants.MESSAGE_PARAM_MESSAGE_ID, messageSP.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_ID));

			return returnSP;
		}
		catch (Exception ex) {
			MkkLogger.log(MkkLevel.WARN, "TURIB_REFERENCE : " + senderReference + " HATA : ", ex);
			doErrorNotification(executionSP == null ? inSP : executionSP, new KSPException(ex), senderReference, BaseConstants.SOAP_FAULT_PURPOSE, false);
			ExceptionHandler.throwException(ex);
		}

		return null;
	}

	/**
	 * Expects marshaled SP in request, executes it and sets unmarshaled form of the service response SP into response.
	 * 
	 * Returns response which contains answer to the proccesed request.
	 * 
	 * If a bussiness error (<tt>KSPException</tt>) occures, following keys are returned:
	 * <p>
	 * <tt>SYSTEM_ERROR_CODE</tt>: Error code (e.g. YB02) <br>
	 * <tt>SYSTEM_ERROR_MESSAGE</tt>: Error message for the error code (e.g. "Yatırımcı Sicil No Tanımlı Olmalıdır.") <br>
	 * <tt>SYSTEM_DETAILED_ERROR_MESSAGE</tt>: Stack trace of the exception
	 */

	public HttpServletResponse executeMessage(HttpServletRequest request, HttpServletResponse response) throws Exception {
		SP outgoingSP = null;
		SP incomingSP = new SP();
		boolean isSanitize = false;
		String senderReference = null;
		String serviceName = null;

		String requestXMLStr = "";
		try {
			requestXMLStr = Tools.convertInputStreamToString(request.getInputStream());
			
			incomingSP.imposeFromXML(requestXMLStr);
			incomingSP.put(KSPConstants.MESSAGE_PARAM_MESSAGE_CHANNEL, channel.getId());

			serviceName = incomingSP.getServiceName();
			senderReference = incomingSP.existsKey(KSPConstants.MESSAGE_PARAM_SENDER_REFERENCE) ? incomingSP.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_REFERENCE) : "";

			MkkLogger.log(MkkLevel.INFO, "TURIB_SENDER_REFERENCE:" + senderReference + "\n" +
			        "<<< 2 >>> - TURIB_HANDLER_Request: " + requestXMLStr + "\n" +
			        " SERVICE_NAME:" + serviceName);

			if (!MksServiceRepository.getService(serviceName).isOnlineService()) {
				String serviceError = "Bu servisi [ " + serviceName + " ] calistirmaya yetkiniz bulunmamaktadır";
				outgoingSP = new SP();
				outgoingSP.put(SYSTEM_ERROR_CODE, ErrorConstants.WS001_errorCode);
				outgoingSP.put(SYSTEM_ERROR_MESSAGE, serviceError);
				outgoingSP.put(SYSTEM_DETAILED_ERROR_MESSAGE, serviceError);
			}
			else {
				isSanitize = MksServiceRepository.getService(serviceName).isSanitize();
				if (channel.getId() == BaseConstants.CHANNEL_TURIB_INTEGRATION) {
					// message
					SP messageSP = new SP(incomingSP);
					messageSP.put(KSPParameterConstants.PARAM_KEY_ACTUAL_SERVICE, incomingSP.getServiceName());
					TuribMessageExecuter turibMsgExec = new TuribMessageExecuter(channel.getId(), "", "");
					outgoingSP = turibMsgExec.process(messageSP);
				}
			}
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.ERROR, "Hata alındı !!",e);
			
			outgoingSP = new SP();
			outgoingSP.put(SYSTEM_ERROR_MESSAGE, e.getMessage());
			outgoingSP.put(SYSTEM_DETAILED_ERROR_MESSAGE, Tools.stackTraceToString(e));

			if (e instanceof KSPException) {
				KSPException kspExp = (KSPException) e;
				if(kspExp.getCode().equals(BaseErrorConstants.X001_errorCode))
					MkkLogger.log(MkkLevel.WARN, "XML Format Hatası. requestXMLStr: " + requestXMLStr);
				
				outgoingSP.put(SYSTEM_ERROR_CODE, kspExp.getCode());
			}
			else {
				outgoingSP.put(SYSTEM_ERROR_CODE, ErrorConstants.SYS0_errorCode);
				outgoingSP.put(SYSTEM_DETAILED_ERROR_MESSAGE, Tools.stackTraceToString(e));
			}
		}

		String outgoingMsg = null;
		try {
			if (outgoingSP == null)
				return response;
			else {
				outgoingMsg = isSanitize ? outgoingSP.sanitize().exposeAsXML() : outgoingSP.exposeAsXML();
			}
		}
		catch (KSPException e) {
			String errorCode = "";
			String errorMsg = "";
			String detailedErrorMsg = "";
			if (outgoingSP.existsKey(SYSTEM_ERROR_MESSAGE)) {
				errorCode = outgoingSP.getAsString(SYSTEM_ERROR_CODE);
				errorMsg = outgoingSP.getAsString(SYSTEM_ERROR_MESSAGE);
				detailedErrorMsg = outgoingSP.getAsString(SYSTEM_DETAILED_ERROR_MESSAGE);
			}

			errorCode += "\n\t" + e.getCode();
			errorMsg += "\n\t" + e.getSimpleMessage();
			detailedErrorMsg += "\n\t" + Tools.stackTraceToString(e);
			outgoingSP.put(SYSTEM_ERROR_CODE, errorCode);
			outgoingSP.put(SYSTEM_ERROR_MESSAGE, errorMsg);
			outgoingSP.put(SYSTEM_DETAILED_ERROR_MESSAGE, detailedErrorMsg);
		}

		String printOut = outgoingMsg == null ? (isSanitize ? outgoingSP.sanitize().exposeAsXML() : outgoingSP.exposeAsXML()) : outgoingMsg;

		MkkLogger.log(MkkLevel.INFO, "TURIB_SENDER_REFERENCE:" + senderReference + "\n" +
		        "<<< 3 >>> - TURIB_HANDLER_Response: " + printOut + "\n" +
		        " SERVICE_NAME: " + serviceName);

		response.setContentType("text/html; charset=UTF-8");
		response.getWriter().print(printOut);
		response.flushBuffer();

		return response;
	}

}
