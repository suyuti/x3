/*
 * Created on 07.Nis.2005
 *
 * Window - Preferences - Java - Code Style - Code Templates
 */
package tr.com.mkk.ksp.common;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.Enumeration;
import java.util.Map;
import java.util.Map.Entry;
import java.util.stream.Collectors;

import javax.mail.Header;
import javax.mail.internet.InternetHeaders;
import javax.net.ssl.HttpsURLConnection;
import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

public class HttpUtil {

	public static final String CONTENT_TYPE_XML = "text/xml; charset=UTF-8";
	public static final String CONTENT_TYPE_JSON = "application/json; utf-8";
	public static final String CONTENT_TYPE_CSV = "text/csv; utf-8";
	
	private static final String REQUEST_METHOD_GET = "GET";
	private static final String REQUEST_METHOD_POST = "POST";


	/**
	 * Resolves message in request object.
	 */
	public synchronized String getRequestMessage(HttpServletRequest request, String charsetName) throws KSPException {
		try (InputStream inputStream       = request.getInputStream();
		     BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, charsetName));) {

			return bufferedReader.lines().collect(Collectors.joining(""));
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return "";
	}

	public static HttpsURLConnection getURLConnection(String serverURL, String contentType) throws KSPException {
		try {
			int connectionTimeOut = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode(KSPConstants.CONNECTION_TIME_OUT_FOR_URL_ON_PROXY, "36000").getKeyValue());
			int readTimeOut = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode(KSPConstants.READ_TIME_OUT_FOR_URL_ON_PROXY, "36000").getKeyValue());
			
			if(StringUtils.isEmpty(contentType))
				return getURLConnectionWithoutContentTpe(serverURL, connectionTimeOut, readTimeOut, "", "", REQUEST_METHOD_GET);
			else
				return getURLConnection(serverURL, connectionTimeOut, readTimeOut, "", "", REQUEST_METHOD_GET, contentType);
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.INFO, "getURLConnectionOnProxy >> ServerURL: " + serverURL + " baglanti kurulamadi !", e);
			ExceptionHandler.throwException(e);
		}

		return null;
	}

	// RestClientUtil - JSON
	public String getStringMessageByJSON(String serverUrl, int connTimeOut, int readTimeOut) throws KSPException {
		return getStringMessage(serverUrl, null, null, connTimeOut, readTimeOut, CONTENT_TYPE_JSON);
	}

	// RestClientUtil - JSON
	public String postStringMessageByJSON(String serverUrl, String strMsg, int connTimeOut, int readTimeOut) throws KSPException {
		return postStringMessage(serverUrl, strMsg, null, null, connTimeOut, readTimeOut, CONTENT_TYPE_JSON);
	}
	
	public String postStringMessageByJSONWithHeader(String serverUrl, String strMsg, int connTimeOut, int readTimeOut,Map<String, String> headerParams) throws KSPException {
		HttpsURLConnection connection = null;
		try {
			connection = getURLConnection(serverUrl, connTimeOut, readTimeOut, null, null, REQUEST_METHOD_POST, CONTENT_TYPE_JSON);
			connection.setRequestProperty("Content-Length", String.valueOf(strMsg.getBytes(StandardCharsets.UTF_8).length));
			
			if (headerParams != null && !headerParams.isEmpty()) {
				for (Entry<String, String> entry : headerParams.entrySet())
					connection.setRequestProperty(entry.getKey(), entry.getValue());
			}

			try (OutputStream httpsOutputStream = connection.getOutputStream();) {
				httpsOutputStream.write(strMsg.getBytes(StandardCharsets.UTF_8));
				httpsOutputStream.flush();
				
				try (BufferedReader bufferedReader  = new BufferedReader(new InputStreamReader(connection.getInputStream(), StandardCharsets.UTF_8));) {
					return bufferedReader.lines().collect(Collectors.joining(""));	
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			try {
				if(connection != null)
					connection.disconnect();
			}
			catch (Exception ex2) {
				MkkLogger.log(MkkLevel.WARN, null, ex2);
			}
		}
		
		return null;
	}
	
	/**
	 * For MKS4 Login Service calls on http 
	 * 
	 * RestClientUtil - JSON 
	 * 
	 * @param serverUrl
	 * @param jsonMessage
	 * @param connTimeOut
	 * @param readTimeOut
	 * @param headerParams
	 * @return
	 * @throws KSPException
	 */
	public String postStringMessageByJSON(String serverUrl, String jsonMessage, int connTimeOut, int readTimeOut, Map<String, String> headerParams) throws KSPException {
		HttpURLConnection connection = null;
		try {
			connection = getHttpURLConnection(serverUrl, connTimeOut, readTimeOut, REQUEST_METHOD_POST, CONTENT_TYPE_JSON);
			
			if (headerParams != null && !headerParams.isEmpty()) {
				for (Entry<String, String> entry : headerParams.entrySet())
					connection.setRequestProperty(entry.getKey(), entry.getValue());
			}

			try (OutputStream httpsOutputStream = connection.getOutputStream();) {
				httpsOutputStream.write(jsonMessage.getBytes(StandardCharsets.UTF_8));
				httpsOutputStream.flush();

				try (BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(connection.getInputStream(), StandardCharsets.UTF_8));) {
					return bufferedReader.lines().collect(Collectors.joining(""));
				}
			}
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.ERROR, "POST Servis Çağırımı Başarısız " + e);
			ExceptionHandler.throwException(e);
		}
		finally {
			try {
				if (connection != null)
					connection.disconnect();
			}
			catch (Exception ex2) {
				MkkLogger.log(MkkLevel.WARN, null, ex2);
			}
		}

		return null;
	}

	public String getStringMessage(String serverUrl, String soapAction, String channel, int connTimeOut, int readTimeOut, String contentType) throws KSPException {
		HttpsURLConnection connection = null;
		try {
			connection = getURLConnection(serverUrl, connTimeOut, readTimeOut, soapAction, channel, REQUEST_METHOD_GET, contentType);

			try (BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(connection.getInputStream(), StandardCharsets.UTF_8));) {
				return bufferedReader.lines().collect(Collectors.joining(""));
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			try {
				if (connection != null)
					connection.disconnect();
			}
			catch (Exception ex) {
				MkkLogger.log(MkkLevel.WARN, null, ex);
			}
		}

		return "";
	}

	public SP postStringMessageGetSP(String serverUrl, String strMsg, String soapAction, String channel, int timeOut) throws KSPException {
		SP resultSP = new SP();

		HttpsURLConnection connection = null;
		try {
			connection = getURLConnection(serverUrl, timeOut, timeOut, soapAction, channel, REQUEST_METHOD_POST, CONTENT_TYPE_XML);

			try (OutputStream httpsOutputStream = connection.getOutputStream();) {
				httpsOutputStream.write(strMsg.getBytes(StandardCharsets.UTF_8));
				httpsOutputStream.flush();

				resultSP.imposeFromXML(connection.getInputStream());
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			try {
				if(connection != null)
					connection.disconnect();
			}
			catch (Exception ex2) {
				MkkLogger.log(MkkLevel.WARN, null, ex2);
			}
		}

		return resultSP;
	}

	public String postStringMessage(String serverUrl, String strMsg, String soapAction, String channel, int timeOut) throws KSPException {
		return postStringMessage(serverUrl, strMsg, soapAction, channel, timeOut, timeOut);
	}

	public String postStringMessage(String serverUrl, String strMsg, String soapAction, String channel, int connTimeOut, int readTimeOut) throws KSPException {
		return postStringMessage(serverUrl, strMsg, soapAction, channel, connTimeOut, readTimeOut, CONTENT_TYPE_XML);
	}

	private String postStringMessage(String serverUrl, String strMsg, String soapAction, String channel, int connTimeOut, int readTimeOut, String contentType) throws KSPException {
		HttpsURLConnection connection = null;
		try {
			connection = getURLConnection(serverUrl, connTimeOut, readTimeOut, soapAction, channel, REQUEST_METHOD_POST, contentType);

			try (OutputStream httpsOutputStream = connection.getOutputStream();) {
				httpsOutputStream.write(strMsg.getBytes(StandardCharsets.UTF_8));
				httpsOutputStream.flush();
				
				try (BufferedReader bufferedReader  = new BufferedReader(new InputStreamReader(connection.getInputStream(), StandardCharsets.UTF_8));) {
					return bufferedReader.lines().collect(Collectors.joining(""));	
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			try {
				if(connection != null)
					connection.disconnect();
			}
			catch (Exception ex2) {
				MkkLogger.log(MkkLevel.WARN, null, ex2);
			}
		}
		
		return null;
	}

	private static HttpsURLConnection getURLConnection(String serverUrl, int connTimeOut, int readTimeOut, String soapAction, String channel, String requestMethod, String contentType) throws IOException {
		// http://my-java-planet.blogspot.com/2015/10/how-to-resolve-javalangclasscastexcepti.html
		URL url = new URL(null, serverUrl, new sun.net.www.protocol.https.Handler());

		HttpsURLConnection connection = (HttpsURLConnection) url.openConnection();
		connection.setConnectTimeout(connTimeOut);
		connection.setReadTimeout(readTimeOut);
		connection.setDoOutput(true);
		connection.setRequestMethod(requestMethod);

		InternetHeaders mimeHeaders = new InternetHeaders();
		mimeHeaders.addHeader("Content-Type", contentType);
		Enumeration<?> headers = mimeHeaders.getAllHeaders();
		while (headers.hasMoreElements()) {
			Header header = (Header) headers.nextElement();
			connection.setRequestProperty(header.getName(), header.getValue());
		}

		if (StringUtils.isNotBlank(soapAction))
			connection.setRequestProperty("SOAPAction", soapAction);

		if (StringUtils.isNotBlank(channel))
			connection.setRequestProperty("MSG_CHANNEL", channel);

		return connection;
	}
	
	private static HttpsURLConnection getURLConnectionWithoutContentTpe(String serverUrl, int connTimeOut, int readTimeOut, String soapAction, String channel, String requestMethod) throws IOException {
		// http://my-java-planet.blogspot.com/2015/10/how-to-resolve-javalangclasscastexcepti.html
		URL url = new URL(null, serverUrl, new sun.net.www.protocol.https.Handler());

		HttpsURLConnection connection = (HttpsURLConnection) url.openConnection();
		connection.setConnectTimeout(connTimeOut);
		connection.setReadTimeout(readTimeOut);
		connection.setDoOutput(true);
		connection.setRequestMethod(requestMethod);

		InternetHeaders mimeHeaders = new InternetHeaders();
		Enumeration<?> headers = mimeHeaders.getAllHeaders();
		while (headers.hasMoreElements()) {
			Header header = (Header) headers.nextElement();
			connection.setRequestProperty(header.getName(), header.getValue());
		}

		if (StringUtils.isNotBlank(soapAction))
			connection.setRequestProperty("SOAPAction", soapAction);

		if (StringUtils.isNotBlank(channel))
			connection.setRequestProperty("MSG_CHANNEL", channel);

		return connection;
	}

	/**
	 *  For MKS4 Login Service calls on http(s)
	 *   
	 *  
	 * @param serverUrl
	 * @param connTimeOut
	 * @param readTimeOut
	 * @param requestMethod
	 * @param contentType
	 * @return
	 * @throws IOException
	 */
	private static HttpURLConnection getHttpURLConnection(String serverUrl, int connTimeOut, int readTimeOut, String requestMethod, String contentType) throws IOException {
		URL url = new URL(null, serverUrl);

		HttpURLConnection connection = (HttpURLConnection) url.openConnection();
		connection.setConnectTimeout(connTimeOut);
		connection.setReadTimeout(readTimeOut);
		connection.setDoOutput(true);
		connection.setRequestMethod(requestMethod);

		InternetHeaders mimeHeaders = new InternetHeaders();
		mimeHeaders.addHeader("Content-Type", contentType);
		Enumeration<?> headers = mimeHeaders.getAllHeaders();
		while (headers.hasMoreElements()) {
			Header header = (Header) headers.nextElement();
			connection.setRequestProperty(header.getName(), header.getValue());
		}

		return connection;
	}
}