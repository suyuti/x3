package tr.com.mkk.mks.external.client.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.annotation.WebInitParam;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.ksp.common.HttpUtil;
import tr.com.mkk.ksp.common.RestClientUtil;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.intface.KSPParameterConstants;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;
import tr.com.mkk.mks.external.client.executer.RestMessageExecuter;
import tr.com.mkk.mks.external.client.rest.model.Header;
import tr.com.mkk.mks.external.client.rest.model.RestRequest;
import tr.com.mkk.mks.external.client.rest.model.RestResponse;

@WebServlet(name = "RestHandlerServlet", displayName = "RestHandlerServlet", urlPatterns = "/RestHandlerServlet", initParams = {
        @WebInitParam(name = "wl-dispatch-policy", value = "RestHandlerServletExecuteQueue") })
public class RestHandlerServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;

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
				response.setContentType(KSPConstants.CONTENT_TYPE_TEXT);
				
				PrintWriter out = response.getWriter();
				out.println("<html>                                                ");
				out.println("   <head><title>Merkezi Kayıt Kuruluşu</title></head> ");
				out.println("   <body>                                             ");
				out.println("       <h2>Rest Request Handler</h2>                  ");
				out.println("       <p>HTTP POST is acceptable only</p>            ");
				out.println("   </body>                                            ");
				out.println("</html>                                               ");
			}
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "RestHandlerServlet method failed !!", e);
		}
	}

	@Override
	public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
		String serviceResponseStr = "";
		try {
			// Get incoming Json Message
			String incomingJsonMsg = new HttpUtil().getRequestMessage(request, KSPConstants.ENCODING_UTF8);

			// Convert JSon to RestRequest for determining MSG_CHANNEL
			RestRequest incomingRequest = RestRequest.imposeFromJson(incomingJsonMsg);
			
			// Convert SPX to SP
			SP incomingSP = incomingRequest.convert2SP();

			RestMessageExecuter clientMessageExecuter = new RestMessageExecuter(incomingSP.getAsString(KSPConstants.MESSAGE_PARAM_MSG_CHANNEL));

			// Process message
			SP serviceResult = clientMessageExecuter.process(incomingSP, incomingJsonMsg);
			
			String messageOid = serviceResult.getAsStringNotFound(KSPConstants.MESSAGE_PARAM_MESSAGE_OID);
			
			Header header = incomingRequest.getHeader();
			header.setMessageId(serviceResult.getAsStringNotFound(KSPConstants.MESSAGE_PARAM_MESSAGE_ID));
			
			serviceResult.remove(KSPConstants.MESSAGE_PARAM_MESSAGE_OID);
			serviceResult.remove(KSPConstants.MESSAGE_PARAM_MESSAGE_ID);

			// Convert SP to Json
			RestResponse restResponse = new RestResponse(incomingRequest.getHeader(), serviceResult);
			serviceResponseStr = restResponse.exposeAsJson();
			
			// Update message
			if (StringUtils.isNotEmpty(messageOid))
				clientMessageExecuter.updateMessage(messageOid, serviceResponseStr, serviceResult.getAsStringNotFound(KSPParameterConstants.PARAM_KEY_ERROR_CODE));

			// Return repsonse
			response.setStatus(200);
			response.setContentType(KSPConstants.CONTENT_TYPE_JSON);
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.ERROR, "RestHandlerServlet post method failed !!", e);
			// Return repsonse
			response.setStatus(500);
			response.setContentType(KSPConstants.CONTENT_TYPE_TEXT);
			serviceResponseStr = "Error occured while executing service !! >> " + e.getMessage();
		}
		
		try {
			response.getWriter().print(serviceResponseStr);
			response.flushBuffer();	
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.ERROR, "Error occured while writing service response !!", e);
		}
	}
}