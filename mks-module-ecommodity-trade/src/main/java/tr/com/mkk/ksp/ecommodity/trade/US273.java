package tr.com.mkk.ksp.ecommodity.trade;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RESPONSE_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RESPONSE_CODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_RESPONSE_CODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_RESPONSE_DESC;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.intface.KSPParameterConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.annotations.Component;

import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ACCOUNT_NO;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_SENDER_MEMBER;

import java.io.StringReader;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.json.Json;
import javax.json.JsonObject;
import javax.json.JsonReader;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import com.google.gson.internal.LinkedTreeMap;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.RestClientUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.ecommodity.internal.USUtil;
import tr.com.mkk.ksp.ecommodity.trade.internal.TuribTradeConstants;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.EcommodityTrade)
public class US273 implements KSPConstants {
	private static final String TVS_MKK_CONFORMITY_QUERY_WEB_SERVICE_REST_URL = "TVS_MKK_CONFORMITY_QUERY_WEB_SERVICE_REST_URL";
	private static final String TVS_MKK_CONFORMITY_QUERY_WEB_SERVICE_CONN_TIMEOUT = "TVS_MKK_CONFORMITY_QUERY_WEB_SERVICE_CONN_TIMEOUT";
	private static final String TVS_MKK_CONFORMITY_QUERY_WEB_SERVICE_READ_TIMEOUT = "TVS_MKK_CONFORMITY_QUERY_WEB_SERVICE_READ_TIMEOUT";
	private static final String TVS_AMOUNT = "TVS_AMOUNT";
	private static final String MKK_BALANCE = "MKK_BALANCE";
	private static final String DIFFERENCE_AMOUNT = "DIFFERENCE_AMOUNT";
	private static final String DESCRIPTION = "DESCRIPTION";
	private static final String BALANCE_ISIN = "BALANCE_ISIN";
	private static final String ADD_DEF_CODE = "ADD_DEF_CODE";
	/**
	 * TVS_MKK_CONFORMITY_QUERY periyodik işlemi ile takas havuz hesabındaki kıymetlerin bakiyeleri MKK ve Takas Bank
	 * tarafında kontrol edilerek,farklılık olması durumunda bilgilendirme maili iletir.
	 * 
	 * @author skilic
	 * @since 07-03-2024 DD-MM-YYYY
	 * @return spOut
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.TVS_MKK_CONFORMITY_QUERY)
	public SP checkTakasBankMkkPoolAccount(SP spIn) throws KSPException {

		SP retSP = new SP();
		SP spNotif = new SP();
		try {
			String logPrefix = "TVS_MKK_CONFORMITY_QUERY_ >> ";
			String serviceUrl = CacheUtil.getGeneralParamValue(TVS_MKK_CONFORMITY_QUERY_WEB_SERVICE_REST_URL, "https://dpmtbtest.mkk.com.tr/TuribHavuzMutabakat");
			int serviceConnTimeout = Integer.parseInt(CacheUtil.getGeneralParamValue(TVS_MKK_CONFORMITY_QUERY_WEB_SERVICE_CONN_TIMEOUT, "10000"));
			int serviceReadTimeout = Integer.parseInt( CacheUtil.getGeneralParamValue(TVS_MKK_CONFORMITY_QUERY_WEB_SERVICE_READ_TIMEOUT, "20000"));

			try (JsonReader jsonReader = Json.createReader(new StringReader("{}"))) {
			
				spNotif.putAll(spIn);
				
				JsonObject body = jsonReader.readObject();
				retSP.put(KSPParameterConstants.PARAM_KEY_LOG_REQUEST, body.toString());
				HashMap<String, Object> responseMap = RestClientUtil.callPostMethod(serviceUrl, serviceConnTimeout,
								serviceReadTimeout, body, false);
				Map<String, BigDecimal> takasMapList = new HashMap<>();
				
				int querySize = 0;
			
				Map<String, BigDecimal> mkkMapList = getMkkConformityQueryList();
				
				querySize += mkkMapList.size();
				
				if (StringUtils.equals((String) responseMap.get(QUERY_PARAM_RESPONSE_CODE), "00000")) {
					List<LinkedTreeMap<String, Object>> takasMap = (ArrayList<LinkedTreeMap<String, Object>>) responseMap.get("data");
					
					querySize += takasMap.size();
					
					for (LinkedTreeMap<String, Object> linkedTreeMap : takasMap) {
						String keyTakas = (String) linkedTreeMap.get("menkul") + "-" + (String) linkedTreeMap.get("ekTanim");
						takasMapList.put(keyTakas, BigDecimal.valueOf(((Double) linkedTreeMap.get("tutar")).doubleValue()));
					}
				}
				
				spNotif.put(PARAM_KEY_PURPOSE, TuribTradeConstants.PURPOSE_TVS_MKK_BALANCE_INFOS_COMPARISION);
				spNotif.put(PARAM_KEY_TYPE, BATCH_MSG_TYPE);
				spNotif.put(PARAM_KEY_ACC_NO, HESAP_ORG_MARKET_TTTAH);
				spNotif.put(PARAM_KEY_MEMBER, TAKASBANK_CODE);
				spNotif.put(PARAM_KEY_RESPONSE_CODE, responseMap.get(QUERY_PARAM_RESPONSE_CODE).toString());
				spNotif.put(PARAM_KEY_RESPONSE_DESC, responseMap.get(QUERY_PARAM_RESPONSE_DESC).toString());
				
				int index = 0;
				for (Map.Entry<String, BigDecimal> entry : mkkMapList.entrySet()) {
					String key = entry.getKey();
					BigDecimal valueMkk = entry.getValue();
					BigDecimal valueTakas = BigDecimal.ZERO;
					if (!takasMapList.containsKey(key)) {
						
						List<String> separationKey = isinAddDefCodeSeparation(key,"-");
						spNotif.put(PARAM_KEY_LIST, index, 	BALANCE_ISIN, separationKey.get(0));
						spNotif.put(PARAM_KEY_LIST, index, 	ADD_DEF_CODE, separationKey.get(1));
						
						spNotif.put(PARAM_KEY_LIST, index, TVS_AMOUNT, "-");
						spNotif.put(PARAM_KEY_LIST, index, MKK_BALANCE, valueMkk);
						spNotif.put(PARAM_KEY_LIST, index, DIFFERENCE_AMOUNT, valueMkk.subtract(valueTakas));
						spNotif.put(PARAM_KEY_LIST, index, DESCRIPTION, "ISIN-EK_TANIM Bulunamamıştır.");
						index++;

					} else {
						valueTakas = takasMapList.get(key);
						valueMkk = mkkMapList.get(key);
						if (valueMkk.compareTo(valueTakas) != 0) {
							List<String> separationKey = isinAddDefCodeSeparation(key,"-");
							spNotif.put(PARAM_KEY_LIST, index, 	BALANCE_ISIN, separationKey.get(0));
							spNotif.put(PARAM_KEY_LIST, index, 	ADD_DEF_CODE, separationKey.get(1));
							
							spNotif.put(PARAM_KEY_LIST, index, TVS_AMOUNT, valueTakas);
							spNotif.put(PARAM_KEY_LIST, index, MKK_BALANCE, valueMkk);
							spNotif.put(PARAM_KEY_LIST, index, DIFFERENCE_AMOUNT, valueMkk.subtract(valueTakas));
							spNotif.put(PARAM_KEY_LIST, index, DESCRIPTION, "Bakiye Farkı vardır, İncelenmelidir.");
							index++;

						}
					}
				}

				for (Map.Entry<String, BigDecimal> entry : takasMapList.entrySet()) {
					String key = entry.getKey();
					BigDecimal valueTakas = entry.getValue();
					BigDecimal valueMkk = BigDecimal.ZERO;
					if (!mkkMapList.containsKey(key)) {
						
						List<String> separationKey = isinAddDefCodeSeparation(key,"-");
						spNotif.put(PARAM_KEY_LIST, index, 	BALANCE_ISIN, separationKey.get(0));
						spNotif.put(PARAM_KEY_LIST, index, 	ADD_DEF_CODE, separationKey.get(1));
						
						spNotif.put(PARAM_KEY_LIST, index, TVS_AMOUNT, valueTakas);
						spNotif.put(PARAM_KEY_LIST, index, MKK_BALANCE, "-");
						spNotif.put(PARAM_KEY_LIST, index, DIFFERENCE_AMOUNT, valueTakas.subtract(valueMkk));
						spNotif.put(PARAM_KEY_LIST, index, DESCRIPTION, "ISIN-EK_TANIM Bulunamamıştır.");
						index++;
					}
				}
				
				
				
				if (spNotif.getSize(PARAM_KEY_LIST) > 0) {
					spNotif.put("ERROR_CODE", ErrorConstants._0000_errorCode);
					spNotif.put("ORDER_INDEX", 1);
					spNotif.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
					ServiceExecuter.executeInNewTx(spNotif);

				}

				retSP.put(JOB_QUERY_SIZE, querySize);
				retSP.put(KSPParameterConstants.PARAM_KEY_LOG_RESPONSE, responseMap.toString());
				MkkLogger.log(MkkLevel.INFO,
								logPrefix + "TAKAS -> response: " + takasMapList
												+ "MKK -> response: " + mkkMapList);

			}
		} catch (Exception e) {
			KSPException kex = new KSPException(e);
			USUtil.makeNotification(spNotif, String.valueOf(BigDecimal.ONE), kex.getCode(), kex.getMessage(), true);
			ExceptionHandler.throwException(e);
		}
		return retSP;
	}

	private List<String> isinAddDefCodeSeparation(String key, String separation) {
		 String [] isinAddDefCode = key.split(separation);
		return Arrays.asList(isinAddDefCode);
	}

	/**
	 * 
	 * @return List<Map<String, Object>>
	 * @throws KSPException
	 */
	@SuppressWarnings({ "unchecked" })
	private static final Map<String, BigDecimal> getMkkConformityQueryList() throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			StringBuilder stringQuery = new StringBuilder();
			stringQuery.append(" SELECT I.ISIN, ");
			stringQuery.append("        S.ADD_DEF_CODE, ");
			stringQuery.append("        B.BALANCE ");
			stringQuery.append("  FROM  BALANCES B, ");
			stringQuery.append("        ISINS I, ");
			stringQuery.append("        ISINS_MICS IM, ");
			stringQuery.append("        SEC_ADDITIONAL_DEFS S, ");
			stringQuery.append("        ACCS_IN_MBRS AIM, ");
			stringQuery.append("        ACCOUNTS A ");
			stringQuery.append("  WHERE B.IS_LAST = 'E' ");
			stringQuery.append("    AND TRUNC(B.CREATION_DATE ) = TRUNC(SYSDATE) ");
			stringQuery.append("    AND I.RECORD_STATUS = 'A' ");
			stringQuery.append("    AND S.RECORD_STATUS = 'A' ");
			stringQuery.append("    AND AIM.RECORD_STATUS = 'A' ");
			stringQuery.append("    AND A.RECORD_STATUS = 'A' ");
			stringQuery.append("    AND IM.RECORD_STATUS = 'A' ");
			stringQuery.append("    AND AIM.MBR_ACC_NO = :accountNo ");
			stringQuery.append("    AND AIM.MBR_ID_OID = ( SELECT objid FROM MEMBERS M WHERE M.MBR_ID = :senderMember AND M.RECORD_STATUS = 'A') ");
			stringQuery.append("    AND B.ISIN_MIC_OID = IM.OBJID ");
			stringQuery.append("    AND IM.ISIN_OID = I.OBJID ");
			stringQuery.append("    AND A.OBJID = AIM.CSD_ACC_ID_OID ");
			stringQuery.append("    AND B.CSD_ACC_ID_OID = A.OBJID ");
			stringQuery.append("    AND B.ADD_DEF_CODE_OID = S.OBJID ");

			Query<Object[]> query = session.createSQLQuery(stringQuery.toString());
			query.setParameter(QUERY_PARAM_ACCOUNT_NO, HESAP_ORG_MARKET_TTTAH);
			query.setParameter(QUERY_PARAM_SENDER_MEMBER, TAKASBANK_CODE);

			Map<String, BigDecimal> recordMap = new HashMap<>();
			List<Map<String, BigDecimal>> returnList = new ArrayList<>();

			List<Object[]> resutlList = query.list();
			for (Object[] resultSet : resutlList) {
				String keyMKK = resultSet[0] + "-" + resultSet[1];
				recordMap.put(keyMKK, (BigDecimal) resultSet[2]);
				returnList.add(recordMap);
			}
			return recordMap;
		} catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new HashMap<>();
	}
}
