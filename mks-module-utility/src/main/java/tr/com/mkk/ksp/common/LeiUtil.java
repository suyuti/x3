package tr.com.mkk.ksp.common;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URL;

import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.NativeQuery;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.UtilityService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.BaseConstants;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Common)
public class LeiUtil {

	private static final String entityStatusActive = "ACTIVE";

	@UtilityService
	@MksService(serviceName = MksServiceEnum.COMMONS_VALIDATE_LEI_FROM_API)
	public SP validateLei(SP spIn) throws KSPException {

		String lei = spIn.getAsString("LEI");
		String mbrId = spIn.getAsString("MBR_ID");
		String msgOid = spIn.getAsString("MESSAGE_OID");

		String legalName = "";
		if (StringUtils.equals(CacheUtil.getGeneralParamByKeyCode("LEI_BYPASS", "N").getKeyValue(), KSPConstants.HAYIR)) {
			legalName = validateLeiFromApi(lei, mbrId, msgOid);
			if (!IbanUtil.isValidLei(lei) || StringUtils.isEmpty(legalName))
				throw new KSPException(ErrorConstants.IB02_errorCode, "");
		}else {
			if (!IbanUtil.isValidLei(lei))
				throw new KSPException(ErrorConstants.IB02_errorCode, "");
		}

		return new SP().put("LEGAL_NAME", legalName).put("LEI", lei);
	}

	String validateLeiFromApi(String lei, String mbrId, String msgOid) throws KSPException {
		String result = "";
		String finalLegalName = "";
		try {
			result = callRequestForLeiApi(CacheUtil.getGeneralParamValue("LEI_API_URL", "https://dpothers.mkk.com.tr/api/v1/lei-records/") + lei);
			if (StringUtils.contains(result, lei) && StringUtils.contains(result, entityStatusActive)) {
				JsonObject jsonObject = new JsonParser().parse(result).getAsJsonObject();
				String findLei = jsonObject.getAsJsonObject("data").get("attributes").getAsJsonObject().get("lei").getAsString();
				String status = jsonObject.getAsJsonObject("data").get("attributes").getAsJsonObject().get("entity").getAsJsonObject().get("status").getAsString(); 
				if(StringUtils.equals(findLei, lei) && StringUtils.equals(status, entityStatusActive))
					finalLegalName = jsonObject.getAsJsonObject("data").get("attributes").getAsJsonObject().get("entity").getAsJsonObject().get("legalName").getAsJsonObject().get("name").getAsString();	
			}
		}
		catch (Exception e) {
			result = StringUtils.isNotBlank(result) ? result : e.getMessage();
			ExceptionHandler.throwException(e);
		}
		finally {
			callLeiLog(lei, mbrId, msgOid, result);
		}
		return finalLegalName;
	}
	
	String callRequestForLeiApi(String apiUrl) throws KSPException {
		StringBuilder outBuilder = null;
		HttpsURLConnection connection = null;
		BufferedReader bufferedReader = null;
		try {
			URL url = new URL(null, apiUrl, new sun.net.www.protocol.https.Handler());
			connection = (HttpsURLConnection) url.openConnection();
			connection.setConnectTimeout(10000);
			connection.setReadTimeout(20000);
			connection.setRequestMethod("GET");
	
			String tlsVersion = CacheUtil.getGeneralParamValue(KSPConstants.GENERAL_PARAM_TLS_VERSION, KSPConstants.DEFAULT_TLS_VERSION);
			SSLContext sslContext = SSLContext.getInstance(tlsVersion);
			sslContext.init(null, null, new java.security.SecureRandom());
			connection.setSSLSocketFactory(sslContext.getSocketFactory());
			
			connection.setRequestProperty("Accept", "application/vnd.api+json");

			outBuilder = new StringBuilder();
			bufferedReader = new BufferedReader(new InputStreamReader(connection.getInputStream(), BaseConstants.ENCODING_UTF8));
			String line = null;
			while ((line = bufferedReader.readLine()) != null)
				outBuilder.append(line);

			return outBuilder.toString();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			try {
				if (bufferedReader != null) {
					bufferedReader.close();
				}
			}
			catch (Exception ex3) {
				MkkLogger.log(MkkLevel.WARN, null, ex3);
			}

			try {
				if (connection != null)
					connection.disconnect();
			}
			catch (Exception ex2) {
				MkkLogger.log(MkkLevel.WARN, null, ex2);
			}
		}
		return "";
	}

	private static final void callLeiLog(String lei, String mbrId, String msgOid, String result) {
		try {
			SP spin = new SP();
			spin.put("LEI", lei);
			spin.put("MBR_ID", mbrId);
			spin.put("MSG_ID_OID", msgOid);
			spin.put("RESULT", result);
			spin.setServiceName(MksServiceEnum.COMMONS_VALIDATE_LEI_FROM_API_LOG);
			ServiceExecuter.executeInQueueNewTx(spin, JMSConstants.WEBLOGIC_JMS_MERNIS_MALIYE_LOG_QUEUE);
		}
		catch (KSPException kspe) {
			MkkLogger.log(MkkLevel.WARN, null, kspe);
		}
	}

	@MksService(serviceName = MksServiceEnum.COMMONS_VALIDATE_LEI_FROM_API_LOG)
	public SP log(SP spIn) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			NativeQuery<?> query = session.createSQLQuery("insert into LEI_LOGS (objid,lei,mbr_id,msg_id_oid,result) values (sys_guid(),:1,:2,:3,:4)");
			query.setParameter("1", spIn.getAsString("LEI"));
			query.setParameter("2", spIn.getAsString("MBR_ID"));
			query.setParameter("3", spIn.getAsString("MSG_ID_OID"));
			query.setParameter("4", spIn.getAsString("RESULT"));
			query.executeUpdate();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}

}
