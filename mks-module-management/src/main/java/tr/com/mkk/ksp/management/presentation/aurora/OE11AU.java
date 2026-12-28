package tr.com.mkk.ksp.management.presentation.aurora;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ALGO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_API_SERVICE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IS_POSTGRESQL_TRUE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IS_PRIVATE_KEY_TURE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IS_TOKEN_REQUEST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PASSWORD;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PEM;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RSA;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_REFERENCE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SERVICE_REQUEST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SERVICE_RESPONSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SERVICE_RESPONSE_PG;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TOKEN_RESPONSE_PG;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TOKEN_PG;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SERVICE_URL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TOKEN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TOKEN_RESPONSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TOKEN_URL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_USER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_USER_CODE;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.URI;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.security.KeyFactory;
import java.security.PrivateKey;
import java.security.interfaces.RSAPrivateCrtKey;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.RSAPublicKeySpec;
import java.text.ParseException;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.stream.Collectors;

import javax.mail.Header;
import javax.mail.internet.InternetHeaders;
import javax.net.ssl.HttpsURLConnection;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.google.gson.Gson;
import com.google.gson.internal.LinkedTreeMap;
import com.nimbusds.jose.JWSAlgorithm;
import com.nimbusds.jose.JWSHeader;
import com.nimbusds.jose.JWSObject;
import com.nimbusds.jose.JWSSigner;
import com.nimbusds.jose.JWSVerifier;
import com.nimbusds.jose.Payload;
import com.nimbusds.jose.crypto.RSASSASigner;
import com.nimbusds.jose.crypto.RSASSAVerifier;
import com.nimbusds.jose.jwk.RSAKey;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.accesscontrol.orm.MbrUser;
import tr.com.mkk.ksp.common.Base64Util;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.NotificationTemplateModel;
import tr.com.mkk.ksp.core.util.SPUtil;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.notification.orm.NotificationSimpleTemplate;
import tr.com.mkk.ksp.notification.orm.NotificationSimpleTemplate.TemplateRendererType;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;
import tr.com.mkk.oi.constants.OnlineIntegrationConstants;

public class OE11AU extends AuroraScreenUI implements OnlineIntegrationConstants {

	private static final String API_TOKEN_TEMPLATE = "API_TOKEN_TEMPLATE";

	private static final String CONTENT_TYPE_PLAIN = "text/plain; charset=UTF-8";
	private static final String CONTENT_TYPE_JSON = "application/json; charset=utf-8";

	private static final int CONN_TIMEOUT = 10000;
	private static final int READ_TIMEOUT = 20000;

	private static final String REQUEST_METHOD_POST = "POST";
	private static final String PAGE_QUERY = "PQ";


	@SuppressWarnings({ "null", "unchecked" })
	@AuroraService(serviceName = AuroraServiceEnum.MKK_OE11_REST_MESSAGE_CLIENT)
	public static CSBag restMessageClient(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			
			String organization = CSSession.getSession().getSessionParameter(KSPConstants.CS_SESSION_PARAM_KEY_CORE_ORGANIZATION_ID).toString();
			String userType = CSSession.getSession().getSessionParameter(KSPConstants.CS_SESSION_PARAM_KEY_CORE_USER_TYPE).toString();

			if(!(organization.equals(KSPConstants.MKK_CODE) || userType.equals(KSPConstants.MKK_KULLANICISI)))
				ExceptionHandler.throwCSException("MKK üyesinden giriş yapılmış veya MKK kullanıcısı gerekiyor.");

			SP messageSP = createMessage(inBag, PAGE_QUERY, AuroraPurposeEnum.PURPOSE_MKK_OE11_REST_MESSAGE_CLIENT.toString());
	 
			
			Map<String, String> headers = new HashMap<String, String>();
			
			
			boolean isPostgreSql = inBag.get(PARAM_KEY_IS_POSTGRESQL_TRUE).toBoolean();
			
			
			if (StringUtils.equals(inBag.get(PARAM_KEY_IS_TOKEN_REQUEST).toString(), "1")) {

				StringBuilder templateBuilder = new StringBuilder();

				templateBuilder.append("{");
				templateBuilder.append("    \"requestHeader\": {");
				templateBuilder.append("      \"senderReference\": \"$elements.SENDER_REFERENCE\",");
				templateBuilder.append("      \"senderMember\": \"$elements.SENDER_MEMBER\",");
				templateBuilder.append("      \"sender\": \"$elements.USER_CODE\"");
				templateBuilder.append("    },");
				templateBuilder.append("    \"username\": \"$elements.USER_CODE\",");
				templateBuilder.append("    \"password\": \"$elements.PASSWORD\"");
				templateBuilder.append("}");

				NotificationSimpleTemplate reqTemplate = new NotificationTemplateModel().findNotificationTemplateByTemplateCode(API_TOKEN_TEMPLATE);

				String tokenRequest = "";
				SP reqSP = SPUtil.copyCSBagToSP(inBag);

				if (!reqSP.existsAndNotBlank(PARAM_KEY_SENDER_MEMBER))
					ExceptionHandler.throwCSException("Üye Kodu Dolu Olmalıdır.");
				if (!reqSP.existsAndNotBlank(PARAM_KEY_USER_CODE))
					ExceptionHandler.throwCSException("Kullanıcı Kodu Dolu Olmalıdır.");
				if (!reqSP.existsAndNotBlank(PARAM_KEY_PASSWORD))
					ExceptionHandler.throwCSException("Paralo Girilmelidir.");

				reqSP.put(PARAM_KEY_SENDER_REFERENCE, "JWT_TOKEN_" + messageSP.getAsString(PARAM_KEY_SENDER_REFERENCE));

				if (reqTemplate != null)
					tokenRequest = reqSP.fillTemplate(reqTemplate);
				else
					tokenRequest = reqSP.fillTemplate(templateBuilder.toString(), TemplateRendererType.VELOCITY);

				String tokenUrl = inBag.get(PARAM_KEY_TOKEN_URL).toString();

				if (StringUtils.isBlank(tokenUrl))
					ExceptionHandler.throwCSException("Token Adresleri ve İstek İçeriği Girilmiş Olmalıdır. ");

				String tokenUrlPg = "";
				String tokenResponsePg = "";

				if (isPostgreSql) {
					tokenUrlPg = buildPostgreSqlServiceUrl(tokenUrl, "");
					tokenResponsePg = request(tokenUrlPg, tokenRequest, CONN_TIMEOUT, READ_TIMEOUT, CONTENT_TYPE_JSON,
									null, null, headers);
				}

				String tokenResponse = request(tokenUrl, tokenRequest, CONN_TIMEOUT, READ_TIMEOUT, CONTENT_TYPE_JSON,
								null, null, headers);

				ObjectMapper mapper = new ObjectMapper().enable(SerializationFeature.INDENT_OUTPUT);
			
				if (isPostgreSql) {
					outBag.put(PARAM_KEY_TOKEN_RESPONSE_PG, mapper.writeValueAsString(mapper.readTree(tokenResponsePg)));
				}
				outBag.put(PARAM_KEY_TOKEN_RESPONSE, mapper.writeValueAsString(mapper.readTree(tokenResponse)));

			}
			else { 

				String serviceUrl = inBag.get(PARAM_KEY_SERVICE_URL).toString();
				
				String serviceRequest = inBag.get(PARAM_KEY_SERVICE_REQUEST).toString();
				String token = inBag.get(PARAM_KEY_TOKEN).toString();
				String tokenPg = inBag.get(PARAM_KEY_TOKEN_PG).toString();
				String keyPem = inBag.get(PARAM_KEY_PEM).toString();
				String keyAlgo = inBag.get(PARAM_KEY_ALGO).toString();
				String apiService = inBag.get(PARAM_KEY_API_SERVICE).toString();
				
				
				boolean isPrivateKey = inBag.get(PARAM_KEY_IS_PRIVATE_KEY_TURE).toBoolean();
				
				String serviceUrlPg = "";
				if (isPostgreSql) {
					serviceUrlPg = buildPostgreSqlServiceUrl(serviceUrl, apiService);
				}
				
				if (StringUtils.isNotBlank(apiService))		
					serviceUrl = serviceUrl + apiService;					

				if (StringUtils.isBlank(serviceUrl))
					ExceptionHandler.throwCSException("Servis Adresi Alanı Boş Olmamalıdır.");
				if (StringUtils.isBlank(serviceRequest))
					ExceptionHandler.throwCSException("İstek Alanı Boş Olmamalıdır.");
				if (StringUtils.isBlank(token))
					ExceptionHandler.throwCSException("Token Cevap Alanı Boş Olmamalıdır.");
				if (isPostgreSql && StringUtils.isBlank(tokenPg))
					ExceptionHandler.throwCSException("Token PG Cevap Alanı Boş Olmamalıdır.");

				Map<String, Object> jwsResult = createJwsRequest(isPrivateKey,keyPem,keyAlgo,serviceRequest);

				String jwsRequest = jwsResult.get("jwsRequest").toString();
				RSAKey rsaPublicJWK = (RSAKey) jwsResult.get("rsaPublicJWK");
			 
				String  tokenStr = extractToken(token);
				String tokenStrPg ="";
				
				if (isPostgreSql) {
					tokenStrPg =extractToken(tokenPg);
				}
				
				Map<String, Object> requestMap = new Gson().fromJson(serviceRequest, HashMap.class);

				String senderMember = null;
				for (Entry<String, Object> entry : requestMap.entrySet()) {
					if (StringUtils.equals(entry.getKey(), "requestHeader")) { 
						Map<String, String> header = (LinkedTreeMap<String, String>) entry.getValue();
						senderMember = header.get("senderMember");
						break;
					}
				}

			
				if (isPrivateKey) {
					String disableSignatureValidation = CacheUtil
									.getGeneralParamByKeyCode(KSPConstants.GENERAL_PARAM_GET_SIGNATURE_PRIVATE_KEY,
													"PD94bWwgdmVyc2lvbj0iMS4wIiBlbmNvZGluZz0iVVRGLTg").getKeyValue();
				
					headers.put("DisableSignatureValidation", disableSignatureValidation);
				}
				
				String jwsResponse = request(serviceUrl,	isPrivateKey ? serviceRequest : jwsRequest , CONN_TIMEOUT, READ_TIMEOUT, CONTENT_TYPE_PLAIN, tokenStr, senderMember, headers);
				
				String jwsResponsePg ="";
				if (isPostgreSql)
					jwsResponsePg = request(serviceUrlPg, jwsRequest, CONN_TIMEOUT, READ_TIMEOUT, CONTENT_TYPE_PLAIN, tokenStrPg, senderMember, headers);
				
				
				MkkLogger.log(MkkLevel.WARN, "OE11 Response: \n" + jwsResponse + (isPostgreSql ? jwsResponsePg :"") );

				

				try {
					JWSObject jwsObjectResponse = JWSObject.parse(jwsResponse);
				
					JWSObject jwsObjectResponsePg  = null;
				
					if (isPostgreSql)
						jwsObjectResponsePg = JWSObject.parse(jwsResponsePg);

					if (rsaPublicJWK != null) {
						JWSVerifier verifier = new RSASSAVerifier(rsaPublicJWK); // verifier should be from MKK public
																					// cert.

						if (!jwsObjectResponse.verify(verifier)) {
							MkkLogger.log(MkkLevel.WARN, "Response Sign Message verification failed: \n" + jwsResponse
											+ "\n Verifier KeyID: " + rsaPublicJWK.getKeyID());
						}

						if (isPostgreSql && !jwsObjectResponsePg.verify(verifier)) {
							MkkLogger.log(MkkLevel.WARN, "Response Sign Message verification failed: \n" + jwsResponsePg
											+ "\n Verifier KeyID: " + rsaPublicJWK.getKeyID());
						}
					}
					
					MkkLogger.log(MkkLevel.INFO, "Signed Response Message: \n" + jwsResponse  + (isPostgreSql ? jwsResponsePg :""));

					ObjectMapper mapper = new ObjectMapper().enable(SerializationFeature.INDENT_OUTPUT);

					String serviceResponse = mapper.writeValueAsString(mapper.readTree(jwsObjectResponse.getPayload().toString()));
					
					if (isPostgreSql) {
					String serviceResponsePg = mapper.writeValueAsString(mapper.readTree(jwsObjectResponsePg.getPayload().toString()));
					outBag.put(PARAM_KEY_SERVICE_RESPONSE_PG, serviceResponsePg);
					}
					outBag.put(PARAM_KEY_SERVICE_RESPONSE, serviceResponse);
				 
					
				}
				catch (ParseException pe) {
					String msg = "Sistemsel bir hata oluştu.\n "
							+ "Lütfen servis adresini ve yaptığınız isteğin içeriğini kontrol ediniz.\n "
							+ "Yapılan istek servis ile uyumlu JSON formatında olmalıdır.\n Dönen cevap: \n " 
							+ jwsResponse + (isPostgreSql ? jwsResponsePg :"");
					
					ExceptionHandler.throwCSException(msg);
				}
			}
		}
		catch(KSPException e) {
			ExceptionHandler.throwCSException(e);
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.ERROR, "OE11 error: ", e);
			ExceptionHandler.throwCSException(e.getCause()!=null?e.getCause().getMessage():e.getMessage());
		}
		return outBag;
	}
 
	
	@SuppressWarnings("unchecked")
	private static String extractToken(String tokenJson) {
		try {
			if (StringUtils.isBlank(tokenJson)) {
				return "";
			}
			
			Map<String, String> tokenMap = new Gson().fromJson(tokenJson, HashMap.class);

			return tokenMap != null ? StringUtils.defaultString(tokenMap.get("token")) : "";

		} catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "Token bilgisi JSOn içeriğinden alınamadı. ", e);
		}
		return "";
	}


	private static String buildPostgreSqlServiceUrl(String serviceUrl, String apiService) {
		try {
			
			URI newUrl = null;
			URI url = new URI(serviceUrl);

			String[] segments = url.getPath().split("/");

			if (segments.length > 1) {
				segments[1] = segments[1] + "-pg";
			}

			String newPath = String.join("/", segments);

			newUrl = new URI(url.getScheme(), url.getAuthority(), newPath, url.getQuery(), url.getFragment());
			
			return newUrl.toString() + apiService;
			
		} catch (Exception e) {
			
			MkkLogger.log(MkkLevel.WARN, "PostgreSQL servis adresine dönüştürülecek URL yolu bulunamadı.", e);
			return null;
		}
	}

	private static Map<String, Object> createJwsRequest(boolean isPrivateKey, String keyPem, String keyAlgo, String serviceRequest) throws CSException {

		Map<String, Object> result = new HashMap<>();
		String jwsRequest = "";
		RSAKey rsaPublicJWK = null;
		try {
			
			

			if (!isPrivateKey) {
				
				if (StringUtils.isBlank(keyPem))
					ExceptionHandler.throwCSException("Private Key Alanı Boş Olmamalıdır.");
				if (StringUtils.isBlank(keyAlgo))
					ExceptionHandler.throwCSException("İmza Algoritması Seçili Olmalıdır.");
				
				String privateKeyPEM = keyPem.replace("-----BEGIN PRIVATE KEY-----", "")
								.replace("-----END PRIVATE KEY-----", "").replaceAll(System.lineSeparator(), "")
								.replace(" ", "");

				KeyFactory          keyFactory = KeyFactory.getInstance(PARAM_KEY_RSA);
				PKCS8EncodedKeySpec keySpec = new PKCS8EncodedKeySpec(Base64Util.decodeWithMimeDecoder(privateKeyPEM));
				PrivateKey          privateKey = keyFactory.generatePrivate(keySpec);
				RSAPrivateKey       javaRSAPrivateKey = (RSAPrivateKey) privateKey;
				RSAPrivateCrtKey    javaRSAPrivateCrtKey = (RSAPrivateCrtKey) privateKey;
				RSAPublicKeySpec    publicKeySpec = new RSAPublicKeySpec(javaRSAPrivateCrtKey.getModulus(), javaRSAPrivateCrtKey.getPublicExponent());
				RSAPublicKey        javaRSAPublicKey = (RSAPublicKey) keyFactory.generatePublic(publicKeySpec);

				RSAKey rsaJWK = new RSAKey.Builder(javaRSAPublicKey).privateKey(javaRSAPrivateKey).build();
				
				rsaPublicJWK = rsaJWK.toPublicJWK();

				// Create RSA-signer with the private key
				JWSSigner signer = new RSASSASigner(rsaJWK);

				// Prepare JWS object with simple string as payload
				JWSObject jwsObject = new JWSObject( new JWSHeader.Builder(new JWSAlgorithm(Tools.defaultIfEmpty(keyAlgo, "RS256")))
												.keyID(rsaJWK.getKeyID()).build(), new Payload(serviceRequest));

				// Compute the RSA signature
				jwsObject.sign(signer);

				jwsRequest = jwsObject.serialize();

				MkkLogger.log(MkkLevel.INFO, "Signed Request Message: \n" + jwsRequest);

			} else {
				jwsRequest = serviceRequest;
			}
		} catch (Exception e) {
			MkkLogger.log(MkkLevel.ERROR, "OE11 error: ", e);
			ExceptionHandler.throwCSException(e.getCause()!=null?e.getCause().getMessage():e.getMessage());
		}

		result.put("jwsRequest", jwsRequest);
		result.put("rsaPublicJWK", rsaPublicJWK);

		return result;
	}


	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_OE_GET_USER_AFFILIATED_MEMBERS, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_OE_GET_USER_AFFILIATED_MEMBERS)
	public static CSBag loadUserAffiliatedMembers(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			Session session = HibernateUtil.getSession();
			String senderMember = inBag.get(PARAM_KEY_SENDER_MEMBER).toString();
			String userCode = senderMember + "99%";
			StringBuilder queryBuilder = new StringBuilder();

			queryBuilder.append(" select mu ");
			queryBuilder.append("   from MbrUser mu, ");
			queryBuilder.append("        Member m ");
			queryBuilder.append("  where mu.mbrIdOid = m.objid ");
			queryBuilder.append("    and mu.opStat <> 'X' ");
			queryBuilder.append("    and mu.mbrUsercode like :userCode ");
			queryBuilder.append("    and m.mbrId = :mbrId");
			queryBuilder.append("  order by mu.mbrUsercode ");

			Query<MbrUser> query = session.createQuery(queryBuilder.toString());

			query.setParameter(QUERY_PARAM_USER_CODE, userCode);
			query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_MBR_ID, senderMember);

			List<MbrUser> list = query.list();
			MbrUser mbrUser;
			for (int i = 0; i < list.size(); i++) {
				mbrUser = list.get(i);
				outBag.put(PARAM_KEY_LIST, i, 0, mbrUser.getMbrUsercode());
				outBag.put(PARAM_KEY_LIST, i, 1, mbrUser.getMbrUsercode());
			}
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "kullancı kodlarını comboBox'a doldurmada hata alındı.", e);
			handleException(e);
		}

		return outBag;
	}

	private static String request(String serverUrl, String strMsg, int connTimeOut, int readTimeOut, String contentType, String token, String senderMember,Map<String,String> headers) throws KSPException {
		HttpsURLConnection connection = null;
		try {
			connection = getURLConnection(serverUrl, connTimeOut, readTimeOut, REQUEST_METHOD_POST, contentType, token, senderMember,headers);

			try (OutputStream httpsOutputStream = connection.getOutputStream();) {
				httpsOutputStream.write(strMsg.getBytes(StandardCharsets.UTF_8));
				httpsOutputStream.flush();
				
				try (BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(connection.getResponseCode()!=200 ? connection.getErrorStream():connection.getInputStream(), StandardCharsets.UTF_8));) {
					return bufferedReader.lines().collect(Collectors.joining(""));
				}
			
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
			catch (Exception ex2) {
				MkkLogger.log(MkkLevel.WARN, null, ex2);
			}
		}

		return null;
	}

	private static HttpsURLConnection getURLConnection(String serverUrl, int connTimeOut, int readTimeOut, String requestMethod, String contentType, String token, String senderMember, Map<String, String> headers)
	        throws IOException {
		URL url = new URL(null, serverUrl, new sun.net.www.protocol.https.Handler());
		HttpsURLConnection connection = (HttpsURLConnection) url.openConnection();
		connection.setConnectTimeout(connTimeOut);
		connection.setReadTimeout(readTimeOut);
		connection.setDoOutput(true);
		connection.setRequestMethod(requestMethod);

		InternetHeaders mimeHeaders = new InternetHeaders();
		mimeHeaders.addHeader("Content-Type", contentType);
		if (token != null) {
			mimeHeaders.addHeader("Authorization", "Bearer " + token);
			mimeHeaders.addHeader("Sender", senderMember);
		}
	if(headers != null) {
		headers.forEach((key,value)-> mimeHeaders.addHeader(key, value));
	}
		Enumeration<?> headerList = mimeHeaders.getAllHeaders();
		while (headerList.hasMoreElements()) {
			Header header = (Header) headerList.nextElement();
			connection.setRequestProperty(header.getName(), header.getValue());
			
		}

		return connection;
	}
}
