package tr.com.mkk.turib.servlet;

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
import tr.com.mkk.turib.executer.TuribMessageExecuter;

public class TuribHandlerServlet extends HttpServlet {
	
	public static final String CONTENT_TYPE = "text/html; charset=UTF-8";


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
				RestClientUtil.getDbHealthCheckStatus(new String[] {KSPConstants.MKKDS,KSPConstants.KEPDS,KSPConstants.QuartzDS}, response);
			}
			else {	
				response.setContentType(CONTENT_TYPE);
				PrintWriter out = response.getWriter();
				out.println("<html>                                                ");
				out.println("   <head><title>Merkezi Kayıt Kuruluşu</title></head> ");
				out.println("   <body>                                             ");
				out.println("       <h2>Turib Request Handler Servlet</h2>         ");
				out.println("       <p>HTTP POST is acceptable only</p>            ");
				out.println("   </body>                                            ");
				out.println("</html>                                               ");
				}
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "TuribHandlerServlet method failed !!", e);
		}
	}

	@Override
	public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType(CONTENT_TYPE);
		MessageChannel channel = new MessageChannelModel().findById(String.valueOf(BaseConstants.CHANNEL_TURIB_INTEGRATION));
		TuribMessageExecuter turibMessageExecuter = new TuribMessageExecuter(channel);
		try {
			turibMessageExecuter.executeMessage(request, response);
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
			throw new ServletException(e);
		}
	}
}