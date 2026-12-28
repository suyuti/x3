package tr.com.mkk.oi.servlet;

import static tr.com.mkk.ksp.common.intface.OILoggerConstants.CONTENT_TYPE;

/**
 * Title: SOAP Sample Description: Copyright: Copyright (c) 2003 Commerce One Company: Commerce One
 * 
 * @author Sen Zhang
 * @version 1.0
 */

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import tr.com.mkk.ksp.accesscontrol.orm.MessageChannel;
import tr.com.mkk.ksp.common.RestClientUtil;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.constants.BaseConstants;
import tr.com.mkk.ksp.core.model.MessageChannelModel;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;
import tr.com.mkk.oi.executer.OIMessageExecuter;
import tr.com.mkk.oi.util.ServletConstants;

public class OIHandlerServlet extends HttpServlet {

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
				response.setContentType(CONTENT_TYPE);
				
				PrintWriter out = response.getWriter();
				out.println("<html>                                                ");
				out.println("   <head><title>Merkezi Kayıt Kuruluşu</title></head> ");
				out.println("   <body>                                             ");
				out.println("       <h2>Online Integration Request Handler</h2>    ");
				out.println("       <p>HTTP POST is acceptable only</p>            ");
				out.println("   </body>                                            ");
				out.println("</html>                                               ");
			}
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "OIHandlerServlet:doGet method failed !!", e);
		}
	}

	@Override
	public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType(ServletConstants.CONTENT_TYPE);
		MessageChannel channel = new MessageChannelModel().findById(String.valueOf(BaseConstants.CHANNEL_ONLINE_INTEGRATION));
		OIMessageExecuter oiMessageExecuter = new OIMessageExecuter(channel);
		try {
			oiMessageExecuter.jibxProcessExecute(request, response);
		}
		catch (Throwable e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
			throw new ServletException(e);
		}
	}
}