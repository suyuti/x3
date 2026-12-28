package tr.com.mkk.turib.servlet;

import static tr.com.mkk.ksp.common.intface.OILoggerConstants.CONTENT_TYPE;

import java.io.PrintWriter;

import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import tr.com.mkk.ksp.common.OIMessageLoggerUtil;
import tr.com.mkk.ksp.common.RestClientUtil;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

public class TuribLogHandlerServlet extends HttpServlet {
	
	private static final long serialVersionUID = 1L;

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
				out.println("       <h2>Turib Log Handler Servlet</h2>             ");
				out.println("       <p>HTTP POST is acceptable only</p>            ");
				out.println("   </body>                                            ");
				out.println("</html>                                               ");
				}
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "TuribLogHandlerServlet:doGet method failed !!", e);
		}
	}

	@Override
	public void doPost(HttpServletRequest request, HttpServletResponse response) {
		OIMessageLoggerUtil.processTuribLogRequest(request, response);
	}

}