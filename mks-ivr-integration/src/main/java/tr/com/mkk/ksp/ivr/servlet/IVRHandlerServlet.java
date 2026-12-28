package tr.com.mkk.ksp.ivr.servlet;

/**
 */

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebInitParam;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.ksp.accesscontrol.orm.MessageChannel;
import tr.com.mkk.ksp.common.RestClientUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.BaseConstants;
import tr.com.mkk.ksp.core.model.MessageChannelModel;
import tr.com.mkk.ksp.core.model.MsgFunctionModel;
import tr.com.mkk.ksp.core.model.NotificationTemplateModel;
import tr.com.mkk.ksp.ivr.constant.IVRConstants;
import tr.com.mkk.ksp.ivr.executer.IVRMessageExecuter;
import tr.com.mkk.ksp.ivr.util.ServiceUtil;
import tr.com.mkk.ksp.notification.orm.NotificationSimpleTemplate;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@WebServlet(name = "IvrHandlerServlet", displayName = "IvrHandlerServlet", urlPatterns = "/IvrHandlerServlet", initParams = {
		@WebInitParam(name = "wl-dispatch-policy", value = "IvrHandlerServletExecuteQueue") })
public class IVRHandlerServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;

	/**
	 * Default content type: text/html; charset=utf-8
	 */
	private static final String CONTENT_TYPE = "text/html; charset=utf-8";

	/**
	 * Proces HTTP GET request.
	 * 
	 * Since GET is not supported, it just returns a "not supported" message.
	 */
	@Override
	public void doGet(HttpServletRequest request, HttpServletResponse response) {
		try {
			boolean healthCheck = Boolean.parseBoolean(request.getParameter("health"));
			
			if(healthCheck) {
				RestClientUtil.getDbHealthCheckStatus(new String[] {KSPConstants.MKKDS,KSPConstants.KEPDS,KSPConstants.QuartzDS,KSPConstants.RAPORDS,KSPConstants.ZIPRAPORDS,KSPConstants.VERADS}, response);
			}
			else {
				response.setContentType(CONTENT_TYPE);	
				PrintWriter out = response.getWriter();
				out.println("<html>                                                ");
				out.println("   <head><title>Merkezi Kayıt Kuruluşu</title></head> ");
				out.println("   <body>                                             ");
				out.println("       <h2>IVR Request Handler</h2>             ");
				out.println("       <p>HTTP POST is acceptable only</p>            ");
				out.println("   </body>                                            ");
				out.println("</html>                                               ");
			}
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "IVRHandlerServlet:doGet method failed !!", e);
		}
	}

	@Override
	public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		try {
			processIVRMessage(request, response);
		}
		catch (Throwable e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
			throw new ServletException(e);
		}
	}

	/**
	 * Expects marshaled SP in request, executes it and sets unmarshaled form of the service response SP into response.
	 * 
	 * Returns response which contains answer to the proccesed request.
	 * 
	 * If a bussiness error (<tt>KSPException</tt>) occures, following keys are returned:
	 * <p>
	 * <tt>FAULT_CODE</tt>: Error code (e.g. YB02) <br>
	 * <tt>FAULT_DESC</tt>: Error message for the error code (e.g. "Yatırımcı Sicil No Tanımlı Olmalıdır.") <br>
	 */
	public HttpServletResponse processIVRMessage(HttpServletRequest request, HttpServletResponse response) throws Exception {
		SP outgoingSP = null;
		SP faultSP = null;
		SP incomingSP = new SP();
		String errorCode = "";
		String returnMessage = "";
		String messageOid = "";
		try {
			MessageChannel channel = new MessageChannelModel().findById(String.valueOf(BaseConstants.CHANNEL_IVR));

			incomingSP.imposeFromXML(request.getInputStream());
			incomingSP.put("MSG_CHANNEL", channel.getId());

			String serviceName = incomingSP.getServiceName();

			MkkLogger.log(MkkLevel.INFO, "processIVRMessage : serviceName : " + serviceName + (StringUtils.equals(CacheUtil.getGeneralParamValue(IVRConstants.IVR_REQUEST_RESPONSE_LOGGER, "N"), KSPConstants.EVET) ? " requestMessage: " + incomingSP.convertSPToXml() : ""));

			incomingSP.put(KSPConstants.MESSAGE_PARAM_PURPOSE, serviceName);
			IVRMessageExecuter ivrMsgExec = new IVRMessageExecuter(channel.getId());
			outgoingSP = ivrMsgExec.process(incomingSP);

			if (outgoingSP.existsAndNotBlank(KSPConstants.IVR_RETURN_ERROR_CODE))
				errorCode = outgoingSP.getAsString(KSPConstants.IVR_RETURN_ERROR_CODE);

			if (outgoingSP.existsKey(KSPConstants.MESSAGE_PARAM_MESSAGE_OID))
				messageOid = outgoingSP.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID);

			returnMessage = fillIVRTemplate(outgoingSP, "");
		}
		catch (KSPException e) {
			MkkLogger.log(MkkLevel.ERROR, "processIVRMessage >> messageOid " + messageOid + " returnMessage: " + returnMessage, e);
			faultSP = new SP();
			errorCode = e.getCode();
			faultSP.put(KSPConstants.IVR_RETURN_FAULT_DESC, e.getSimpleMessage());
			faultSP.put(KSPConstants.IVR_RETURN_FAULT_CODE, errorCode);

			if (incomingSP.existsKey(KSPConstants.MESSAGE_PARAM_MESSAGE_OID))
				messageOid = incomingSP.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID);

			returnMessage = fillIVRTemplate(faultSP, "IVR_FAULT_TEMPLATE");
		}

		MkkLogger.log(MkkLevel.INFO, "processIVRMessage >> messageOid " + messageOid + (StringUtils.equals(CacheUtil.getGeneralParamValue(IVRConstants.IVR_REQUEST_RESPONSE_LOGGER, "N"), KSPConstants.EVET) ? " returnMessage: " + returnMessage : "") + " errorCode: " + errorCode);
		
		if (StringUtils.isNotEmpty(messageOid))
			ServiceUtil.updateMessage(messageOid, returnMessage, errorCode);

		response.setContentType("text/html; charset=UTF-8");
		response.getWriter().print(returnMessage);
		response.flushBuffer();

		return response;
	}


	private static String fillIVRTemplate(SP templateSP, String templateName) throws KSPException {
		NotificationSimpleTemplate template = null;

		if (StringUtils.isNotBlank(templateName))
			template = new NotificationTemplateModel().findNotificationTemplateByTemplateCode(templateName);
		else if (templateSP.existsAndNotBlank(KSPConstants.MESSAGE_PARAM_MSG_FUNCTION_OID))
			template = new NotificationTemplateModel().findNotificationTemplateByMsgFunctionOid(templateSP.getAsString(KSPConstants.MESSAGE_PARAM_MSG_FUNCTION_OID));
		else {
			template = new NotificationTemplateModel().findNotificationTemplateByMsgFunctionOid(new MsgFunctionModel().findByMsgFunction(templateSP.getAsString(KSPConstants.MESSAGE_PARAM_PURPOSE)).getObjid());	
		}

		try {
			if (null == template) {
				MkkLogger.log(MkkLevel.WARN, "fillIVRTemplate >>  TEMPLATE_ERROR: " + templateSP.convertSPToXml() + " templateName: " + templateName);
				throw new KSPException(ErrorConstants.XS010_errorCode, "Servise ait dönüş cevabı bulunamadı.");
			}
			else
				templateName = template.getTemplateCode();

			return templateSP.fillTemplate(template);
		}
		catch (KSPException e) {
			if (templateSP.existsAndNotBlank(KSPConstants.MESSAGE_PARAM_MESSAGE_OID)) {
				String messageOid = templateSP.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID);
				ServiceUtil.makeNotification(templateSP, messageOid, KSPConstants.PURPOSE_IVR_TEMPLATE_ERROR_NOTIF, KSPConstants.BILDIRIM,
				        templateSP.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_MEMBER_CODE), null, e, true);

				ServiceUtil.updateMessage(messageOid, "IVR donus mesaji olusturulamadi. (" + templateName + ") Hata : " + e.getMessage(), e.getCode());
			}
		}

		return null;
	}
}