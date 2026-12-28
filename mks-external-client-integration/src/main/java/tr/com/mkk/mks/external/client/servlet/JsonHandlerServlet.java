package tr.com.mkk.mks.external.client.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebInitParam;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.ksp.common.HttpUtil;
import tr.com.mkk.ksp.common.RestClientUtil;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.base.SPX;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.intface.KSPParameterConstants;
import tr.com.mkk.ksp.core.util.SPUtil;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;
import tr.com.mkk.mks.external.client.executer.ClientMessageExecuter;

@WebServlet(name = "JsonHandlerServlet", displayName = "JsonHandlerServlet", urlPatterns = "/JsonHandlerServlet", initParams = {
        @WebInitParam(name = "wl-dispatch-policy", value = "JsonHandlerServletExecuteQueue") })
public class JsonHandlerServlet extends HttpServlet {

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
				out.println("       <h2>JSON Request Handler</h2>                  ");
				out.println("       <p>HTTP POST is acceptable only</p>            ");
				out.println("   </body>                                            ");
				out.println("</html>                                               ");
				}
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "JsonHandlerServlet method failed !!", e);
		}
	}

	@Override
	public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String returnSPXJsonStr = "";
		try {
			// Get incoming Json Message
			String incomingJsonMsg = new HttpUtil().getRequestMessage(request, KSPConstants.ENCODING_UTF8);

			// Convert JSon to SPX for determining MSG_CHANNEL
			SPX incomingSPX = SPX.imposeFromJson(incomingJsonMsg);
			
			// Convert SPX to SP
			SP incomingSP = SPUtil.convert2SP(incomingSPX);

			ClientMessageExecuter clientMessageExecuter = new ClientMessageExecuter(incomingSP.getAsString(KSPConstants.MESSAGE_PARAM_MSG_CHANNEL));

			// Process message
			SP serviceResult = clientMessageExecuter.process(incomingSP, incomingJsonMsg);
			
			String messageOid = serviceResult.getAsStringNotFound(KSPConstants.MESSAGE_PARAM_MESSAGE_OID);
			
			serviceResult.remove(KSPConstants.MESSAGE_PARAM_MESSAGE_OID);
			serviceResult.remove(KSPConstants.MESSAGE_PARAM_MESSAGE_ID);

			// Convert SP to SPX
			SPX returnSPX = SPUtil.convert2SPX(serviceResult);
			returnSPX.setHeaderParameters(incomingSPX.getHeaderParameters());

			// Expose as Json
			returnSPXJsonStr = returnSPX.exposeAsJson();

			// Update message
			if (StringUtils.isNotEmpty(messageOid))
				clientMessageExecuter.updateMessage(messageOid, returnSPXJsonStr, serviceResult.getAsStringNotFound(KSPParameterConstants.PARAM_KEY_ERROR_CODE));

			// Return repsonse
			response.setContentType(KSPConstants.CONTENT_TYPE_JSON);
			response.getWriter().print(returnSPXJsonStr);
			response.flushBuffer();
		}
		catch (Exception e) {
			throw new ServletException(e);
		}
	}
}