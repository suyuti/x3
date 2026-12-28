package tr.com.mkk.ksp.income;

import static tr.com.mkk.ksp.common.intface.KSPConstants.CSV_DELIMITER_SEMICOLON;
import static tr.com.mkk.ksp.common.intface.KSPConstants.CSV_LINE_SEPARATOR;
import static tr.com.mkk.ksp.common.intface.KSPConstants.EVET;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ERROR;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IS_RECORD;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_OID;
import static tr.com.mkk.ksp.income.internal.IncomeConstants.DEFAULT_CURRENCY_CODE;
import static tr.com.mkk.ksp.income.internal.IncomeConstants.DEFAULT_DESC_ELUS;
import static tr.com.mkk.ksp.income.internal.IncomeConstants.DEFAULT_DESC_MKS;
import static tr.com.mkk.ksp.income.internal.IncomeConstants.DEFAULT_DOMESTIC_CODE;
import static tr.com.mkk.ksp.income.internal.IncomeConstants.DEFAULT_EDIROOT;
import static tr.com.mkk.ksp.income.internal.IncomeConstants.DEFAULT_ID_TYPE_LEGEL;
import static tr.com.mkk.ksp.income.internal.IncomeConstants.DEFAULT_NOTE_ELUS;
import static tr.com.mkk.ksp.income.internal.IncomeConstants.DEFAULT_NOTE_MKS;
import static tr.com.mkk.ksp.income.internal.IncomeConstants.DEFAULT_PERSONALITY_TYPE_LEGEL;
import static tr.com.mkk.ksp.income.internal.IncomeConstants.DEFAULT_PWEDISTR;
import static tr.com.mkk.ksp.income.internal.IncomeConstants.DEFAULT_QUANTITY;
import static tr.com.mkk.ksp.income.internal.IncomeConstants.DEFAULT_QUNIT;
import static tr.com.mkk.ksp.income.internal.IncomeConstants.DEFAULT_RECEIPT_CODE_ELUS;
import static tr.com.mkk.ksp.income.internal.IncomeConstants.DEFAULT_RECEIPT_CODE_MKS;
import static tr.com.mkk.ksp.income.internal.IncomeConstants.DEFAULT_SALHEAD;
import static tr.com.mkk.ksp.income.internal.IncomeConstants.DEFAULT_SALITEM;
import static tr.com.mkk.ksp.income.internal.IncomeConstants.ERP_API_CONNECTION_TIMEOUT;
import static tr.com.mkk.ksp.income.internal.IncomeConstants.ERP_API_READ_TIMEOUT;
import static tr.com.mkk.ksp.income.internal.IncomeConstants.ERP_CONNECTION_URL;
import static tr.com.mkk.ksp.income.internal.IncomeConstants.ERP_CONNECTION_USER;
import static tr.com.mkk.ksp.income.internal.IncomeConstants.ERP_CONNECTION_USER_ELUS;
import static tr.com.mkk.ksp.income.internal.IncomeConstants.ERP_CONNECTION_USER_PASSWORD;
import static tr.com.mkk.ksp.income.internal.IncomeConstants.ERP_CONNECTION_USER_PASSWORD_ELUS;
import static tr.com.mkk.ksp.income.internal.IncomeConstants.ERP_CSV_HEADER;
import static tr.com.mkk.ksp.income.internal.IncomeConstants.ERP_LABEL_ERROR;
import static tr.com.mkk.ksp.income.internal.IncomeConstants.ERP_LABEL_ERRORCODE;
import static tr.com.mkk.ksp.income.internal.IncomeConstants.ERP_LABEL_ERRORS;
import static tr.com.mkk.ksp.income.internal.IncomeConstants.ERP_LABEL_ERRORTABLE;
import static tr.com.mkk.ksp.income.internal.IncomeConstants.ERP_LABEL_MESSAGETXT;
import static tr.com.mkk.ksp.income.internal.IncomeConstants.ERP_LABEL_MESSAGETYPE;
import static tr.com.mkk.ksp.income.internal.IncomeConstants.ERP_LABEL_RESPONSE;
import static tr.com.mkk.ksp.income.internal.IncomeConstants.ERP_LABEL_SECURITYKEY;
import static tr.com.mkk.ksp.income.internal.IncomeConstants.ERP_LABEL_SESSIONID;
import static tr.com.mkk.ksp.income.internal.IncomeConstants.ERP_LABEL_TYPE;
import static tr.com.mkk.ksp.income.internal.IncomeConstants.ERP_LOGIN_CONNECTION_TIMEOUT;
import static tr.com.mkk.ksp.income.internal.IncomeConstants.ERP_LOGIN_READ_TIMEOUT;
import static tr.com.mkk.ksp.income.internal.IncomeConstants.ERP_LOGIN_REQUEST_JSON_DEFAULT_A;
import static tr.com.mkk.ksp.income.internal.IncomeConstants.ERP_LOGIN_REQUEST_JSON_DEFAULT_C;
import static tr.com.mkk.ksp.income.internal.IncomeConstants.ERP_LOGIN_REQUEST_JSON_DEFAULT_D;
import static tr.com.mkk.ksp.income.internal.IncomeConstants.ERP_LOGIN_REQUEST_JSON_DEFAULT_L;
import static tr.com.mkk.ksp.income.internal.IncomeConstants.ERP_LOGIN_REQUEST_JSON_DEFAULT_S;
import static tr.com.mkk.ksp.income.internal.IncomeConstants.ERP_LOGIN_URL;
import static tr.com.mkk.ksp.income.internal.IncomeConstants.ERP_LOGOUT_URL;
import static tr.com.mkk.ksp.income.internal.IncomeConstants.ERP_OPERATION_MODE;
import static tr.com.mkk.ksp.income.internal.IncomeConstants.ERP_OPERATION_MODE_FTP;
import static tr.com.mkk.ksp.income.internal.IncomeConstants.ERP_OPERATION_MODE_PASSIVE;
import static tr.com.mkk.ksp.income.internal.IncomeConstants.ERP_OPERATION_MODE_WEB_SERVICE;
import static tr.com.mkk.ksp.income.internal.IncomeConstants.ERP_TERMSETTING_MANUEL;
import static tr.com.mkk.ksp.income.internal.IncomeConstants.ERP_TERM_VALUE;
import static tr.com.mkk.ksp.income.internal.IncomeConstants.GE160_NOT_FUNC_CODE;
import static tr.com.mkk.ksp.income.internal.IncomeConstants.IS_ERP_CONNECTION_WITH_SSL;
import static tr.com.mkk.ksp.income.internal.IncomeConstants.JSON_PARAM_CREDIT;
import static tr.com.mkk.ksp.income.internal.IncomeConstants.JSON_PARAM_DEPARTMAN_NO;
import static tr.com.mkk.ksp.income.internal.IncomeConstants.JSON_PARAM_IDX;
import static tr.com.mkk.ksp.income.internal.IncomeConstants.JSON_PARAM_MEMBER_TAX_NO;
import static tr.com.mkk.ksp.income.internal.IncomeConstants.JSON_PARAM_MEMBER_TITLE;
import static tr.com.mkk.ksp.income.internal.IncomeConstants.JSON_PARAM_STOCK_SERVICE_CODE;
import static tr.com.mkk.ksp.income.internal.IncomeConstants.JSON_PARAM_STOCK_SERVICE_DESC;
import static tr.com.mkk.ksp.income.internal.IncomeConstants.LABEL_BRANCHNO;
import static tr.com.mkk.ksp.income.internal.IncomeConstants.LABEL_CURRENCY;
import static tr.com.mkk.ksp.income.internal.IncomeConstants.LABEL_DUEDATE;
import static tr.com.mkk.ksp.income.internal.IncomeConstants.LABEL_ENDDATE;
import static tr.com.mkk.ksp.income.internal.IncomeConstants.LABEL_EXTEMNUM;
import static tr.com.mkk.ksp.income.internal.IncomeConstants.LABEL_IDENTITYTYPE;
import static tr.com.mkk.ksp.income.internal.IncomeConstants.LABEL_IDNUM;
import static tr.com.mkk.ksp.income.internal.IncomeConstants.LABEL_INVOICEDATE;
import static tr.com.mkk.ksp.income.internal.IncomeConstants.LABEL_INVOICEDESC;
import static tr.com.mkk.ksp.income.internal.IncomeConstants.LABEL_ISABROAD;
import static tr.com.mkk.ksp.income.internal.IncomeConstants.LABEL_MKZDOCNUM;
import static tr.com.mkk.ksp.income.internal.IncomeConstants.LABEL_MKZTERMID;
import static tr.com.mkk.ksp.income.internal.IncomeConstants.LABEL_NAMESURNAMETITLE;
import static tr.com.mkk.ksp.income.internal.IncomeConstants.LABEL_NOTE1;
import static tr.com.mkk.ksp.income.internal.IncomeConstants.LABEL_PERSONALITYTYPE;
import static tr.com.mkk.ksp.income.internal.IncomeConstants.LABEL_QUANTITY;
import static tr.com.mkk.ksp.income.internal.IncomeConstants.LABEL_QUNIT;
import static tr.com.mkk.ksp.income.internal.IncomeConstants.LABEL_RECEIPTCODE;
import static tr.com.mkk.ksp.income.internal.IncomeConstants.LABEL_SERVICEDESC;
import static tr.com.mkk.ksp.income.internal.IncomeConstants.LABEL_STARTDATE;
import static tr.com.mkk.ksp.income.internal.IncomeConstants.LABEL_STOCKSERVICECODE;
import static tr.com.mkk.ksp.income.internal.IncomeConstants.LABEL_STOCKSERVICEDESC;
import static tr.com.mkk.ksp.income.internal.IncomeConstants.LABEL_UNITPRICE;
import static tr.com.mkk.ksp.income.internal.IncomeConstants.PURPOSE_INCOME_CSV_PAYMENT_PLAN_MKS;
import static tr.com.mkk.ksp.income.internal.IncomeConstants.PURPOSE_INCOME_GET_PAYMENT_PLAN_ELUS;
import static tr.com.mkk.ksp.income.internal.IncomeConstants.PURPOSE_INCOME_GET_PAYMENT_PLAN_MKS;
import static tr.com.mkk.ksp.income.internal.IncomeConstants.PURPOSE_INCOME_PAYMENT_PLAN_LOGIN;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.temporal.TemporalAdjusters;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.query.Query;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.EntityUtil;
import tr.com.mkk.ksp.common.RestClientUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.ftp.FileUtil;
import tr.com.mkk.ksp.common.ftp.FtpParams;
import tr.com.mkk.ksp.common.ftp.FtpUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.income.internal.IncomeUtil;
import tr.com.mkk.ksp.income.orm.IncomePaymentPlanActionHistory;
import tr.com.mkk.ksp.income.orm.MkkKurumDevir;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Income)
public class GE85 {

	@MksService(serviceName = MksServiceEnum.INCOME_GET_PAYMENT_PLAN_MKS)
	public SP getPaymentPlanMKS(SP spin) throws KSPException {

		SP spOut = new SP();

		try {
			String operationMode = CacheUtil.getGeneralParamValue(ERP_OPERATION_MODE, ERP_OPERATION_MODE_PASSIVE);
			String messageOid = spin.getAsString(PARAM_KEY_MESSAGE_OID);
		
			if (operationMode.equals(ERP_OPERATION_MODE_WEB_SERVICE)) {

				Map<String, String> header = loginERP(CacheUtil.getGeneralParamValue(ERP_CONNECTION_USER, "WSMKS"), CacheUtil.getGeneralParamValue(ERP_CONNECTION_USER_PASSWORD, "Mks.1234567"), messageOid);
				MkkLogger.log(MkkLevel.INFO, "ERP_CONNECTION_HEADER_MKS : ".concat(header.toString()));

				JsonObject requestBody = getRequestPaymentPlanMKS();
				MkkLogger.log(MkkLevel.INFO, "ERP_CONNECTION_REQUEST_BODY_MKS : ".concat(requestBody.toString()));

				Map<String, Object> responseBody = sendPaymentPlanPostRequest(header, requestBody, messageOid, PURPOSE_INCOME_GET_PAYMENT_PLAN_MKS);
				MkkLogger.log(MkkLevel.INFO, "ERP_CONNECTION_RESPONSE_BODY_MKS : ".concat(responseBody.toString()));
				spOut.put("ERP_CONNECTION_RESPONSE_BODY_MKS", responseBody.toString());

				Map<String, Object> logoutResponse = logoutERP(header, messageOid);
				MkkLogger.log(MkkLevel.INFO, "ERP_CONNECTION_LOGOUT_RESPONSE_BODY_MKS : ".concat(logoutResponse.toString()));

				sendNotification(responseBody, PURPOSE_INCOME_GET_PAYMENT_PLAN_MKS);

			}
			else if (operationMode.equals(ERP_OPERATION_MODE_FTP)) {
				sendPaymentPlanCSVToFTP(DEFAULT_DESC_MKS, getCSVPaymentPlanMKS(), FtpParams.FTP_ERP_MKS, messageOid, PURPOSE_INCOME_CSV_PAYMENT_PLAN_MKS);
			}

			updateMKKKurumDevirStatus(Boolean.FALSE);

		}
			
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spOut;
	}

	@MksService(serviceName = MksServiceEnum.INCOME_GET_PAYMENT_PLAN_ELUS)
	public SP getPaymentPlanELUS(SP spin) throws KSPException {

		SP spOut = new SP();
		String messageOid = spin.getAsString(PARAM_KEY_MESSAGE_OID);
		
		try {
			String operationMode = CacheUtil.getGeneralParamValue(ERP_OPERATION_MODE, ERP_OPERATION_MODE_PASSIVE);

			if (operationMode.equals(ERP_OPERATION_MODE_WEB_SERVICE)) {

				Map<String, String> header = loginERP(CacheUtil.getGeneralParamValue(ERP_CONNECTION_USER_ELUS, "WSELUS"),
				        CacheUtil.getGeneralParamValue(ERP_CONNECTION_USER_PASSWORD_ELUS, "Elus.123456"), messageOid);
				MkkLogger.log(MkkLevel.INFO, "ERP_CONNECTION_HEADER_ELUS : ".concat(header.toString()));

				JsonObject requestBody = getRequestPaymentPlanELUS();
				MkkLogger.log(MkkLevel.INFO, "ERP_CONNECTION_RESQUEST_BODY_ELUS : ".concat(requestBody.toString()));

				Map<String, Object> responseBody = sendPaymentPlanPostRequest(header, requestBody, messageOid, PURPOSE_INCOME_GET_PAYMENT_PLAN_ELUS);
				MkkLogger.log(MkkLevel.INFO, "ERP_CONNECTION_RESPONSE_BODY_ELUS : ".concat(responseBody.toString()));
				spOut.put("ERP_CONNECTION_RESPONSE_BODY_ELUS", responseBody.toString());

				Map<String, Object> logoutResponse = logoutERP(header, messageOid);
				MkkLogger.log(MkkLevel.INFO, "ERP_CONNECTION_LOGOUT_RESPONSE_BODY_ELUS : ".concat(logoutResponse.toString()));
				
				sendNotification(responseBody, PURPOSE_INCOME_GET_PAYMENT_PLAN_ELUS);
				
			}
			else if (operationMode.equals(ERP_OPERATION_MODE_FTP)) {				
				sendPaymentPlanCSVToFTP(DEFAULT_DESC_ELUS,getCSVPaymentPlanELUS(), FtpParams.FTP_ERP_ELUS,messageOid,PURPOSE_INCOME_CSV_PAYMENT_PLAN_MKS);
			}
			
			updateMKKKurumDevirStatus(Boolean.TRUE);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spOut;
	}

	private Map<String, Object> sendPaymentPlanPostRequest(Map<String, String> header, JsonObject requestBody,String messageOid, String purpose) throws KSPException {
		Map<String, Object> responseBody = new HashMap<>();
		try {
			String addSalDocMkkUrl = CacheUtil.getGeneralParamValue(ERP_CONNECTION_URL, "https://erpalfa.mkk.com.tr:8443/CaniasWebClient/rest/statefull/v1/callService/AddMKKSalDoc");
			int serviceConnTimeout = Integer.parseInt(CacheUtil.getGeneralParamValue(ERP_API_CONNECTION_TIMEOUT, "360000"));
			int serviceReadTimeout = Integer.parseInt(CacheUtil.getGeneralParamValue(ERP_API_READ_TIMEOUT, "360000"));
			if (CacheUtil.getGeneralParamValue(IS_ERP_CONNECTION_WITH_SSL, "Y").equals("Y"))
				responseBody = RestClientUtil.callPostMethodSSL(addSalDocMkkUrl, serviceConnTimeout, serviceReadTimeout, requestBody, header);
			else
				responseBody = RestClientUtil.callPostMethod(addSalDocMkkUrl, serviceConnTimeout, serviceReadTimeout, requestBody, header);
			
			createIncomePaymentPlanHistory(purpose,messageOid,requestBody.toString(),responseBody.toString(),addSalDocMkkUrl);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
			
		return responseBody;
	}
	
	private void sendPaymentPlanCSVToFTP(String mode, String csvString ,Enum<FtpParams> ftpParam,String messageOid, String purpose) throws KSPException {
		
		try {
			Map<String, String> dateMap = generateDates(CacheUtil.getGeneralParamValue(ERP_TERM_VALUE, "2025-09"), CacheUtil.getGeneralParamValue(ERP_TERMSETTING_MANUEL, "N"));
			String termKey = String.join("", mode, dateMap.get("lastDateOfPreviousMonth").replace(".", ""));
			
			String fileName = termKey + KSPConstants.FILE_EXTENSION_CSV;

			FileUtil.writeTextToFile(fileName, csvString, null);
			FtpUtil.copyTempFileToFTP(ftpParam, fileName);
			createIncomePaymentPlanHistory(purpose,messageOid,csvString,fileName,ftpParam.toString());	
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}
		
	private JsonObject getRequestPaymentPlanMKS() throws KSPException {

		JsonObject root = new JsonObject();

		try {
			Map<String, String> dateMap = generateDates(CacheUtil.getGeneralParamValue(ERP_TERM_VALUE, "2025-09"), CacheUtil.getGeneralParamValue(ERP_TERMSETTING_MANUEL, "N"));
			String termKey = String.join("", DEFAULT_DESC_MKS, dateMap.get("lastDateOfPreviousMonth").replace(".", ""));

			List<Object[]> list = getIncomeInfoMKS();

			Set<String> defaultDataSet = new HashSet<>();
			defaultDataSet.add(DEFAULT_DESC_MKS);
			defaultDataSet.add(DEFAULT_RECEIPT_CODE_MKS);
			defaultDataSet.add(DEFAULT_NOTE_MKS);

			root = generateRequestJSON(list, defaultDataSet, dateMap.get("firstDateOfPreviousMonth"), dateMap.get("lastDateOfPreviousMonth"), dateMap.get("midDateOfCurrentMonth"), termKey,
			        dateMap.get("creationTime"));

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return root;
	}
	
	private JsonObject getRequestPaymentPlanELUS() throws KSPException {

		JsonObject root = new JsonObject();

		try {
			Map<String, String> dateMap = generateDates(CacheUtil.getGeneralParamValue(ERP_TERM_VALUE, "2025-09"), CacheUtil.getGeneralParamValue(ERP_TERMSETTING_MANUEL, "N"));
			String termKey = String.join("", DEFAULT_DESC_ELUS, dateMap.get("lastDateOfPreviousMonth").replace(".", ""));
			
			List<Object[]> list = getIncomeInfoELUS();

			Set<String> defaultDataSet = new HashSet<>();
			defaultDataSet.add(DEFAULT_DESC_ELUS);
			defaultDataSet.add(DEFAULT_RECEIPT_CODE_ELUS);
			defaultDataSet.add(DEFAULT_NOTE_ELUS);

			root = generateRequestJSON(list, defaultDataSet, dateMap.get("firstDateOfPreviousMonth"), dateMap.get("lastDateOfPreviousMonth"), dateMap.get("midDateOfCurrentMonth"), termKey,
			        dateMap.get("creationTime"));

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return root;

	}
	
	private String getCSVPaymentPlanMKS() throws KSPException {

		String result = null;
		try {
			Map<String, String> dateMap = generateDates(CacheUtil.getGeneralParamValue(ERP_TERM_VALUE, "2025-09"), CacheUtil.getGeneralParamValue(ERP_TERMSETTING_MANUEL, "N"));
			String termKey = String.join("", DEFAULT_DESC_MKS, dateMap.get("lastDateOfPreviousMonth").replace(".", ""));

			List<Object[]> list = getIncomeInfoMKS();

			Set<String> defaultDataSet = new HashSet<>();
			defaultDataSet.add(DEFAULT_DESC_MKS);
			defaultDataSet.add(DEFAULT_RECEIPT_CODE_MKS);
			defaultDataSet.add(DEFAULT_NOTE_MKS);

			result = generateCSV(list, defaultDataSet, dateMap.get("firstDateOfPreviousMonth"), dateMap.get("lastDateOfPreviousMonth"), dateMap.get("midDateOfCurrentMonth"), termKey,
			        dateMap.get("creationTime"));

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return result;
	}
	
	private String getCSVPaymentPlanELUS() throws KSPException {
		String result = null;
		try {
			Map<String, String> dateMap = generateDates(CacheUtil.getGeneralParamValue(ERP_TERM_VALUE, "2025-09"), CacheUtil.getGeneralParamValue(ERP_TERMSETTING_MANUEL, "N"));
			String termKey = String.join("", DEFAULT_DESC_ELUS, dateMap.get("lastDateOfPreviousMonth").replace(".", ""));
			
			List<Object[]> list = getIncomeInfoELUS();

			Set<String> defaultDataSet = new HashSet<>();
			defaultDataSet.add(DEFAULT_DESC_ELUS);
			defaultDataSet.add(DEFAULT_RECEIPT_CODE_ELUS);
			defaultDataSet.add(DEFAULT_NOTE_ELUS);

			result = generateCSV(list, defaultDataSet, dateMap.get("firstDateOfPreviousMonth"), dateMap.get("lastDateOfPreviousMonth"), dateMap.get("midDateOfCurrentMonth"), termKey,
			        dateMap.get("creationTime"));

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return result;

	}


	@SuppressWarnings("unchecked")
	private List<Object[]> getIncomeInfoMKS() throws KSPException {
		
		List<Object[]> list = new ArrayList<>();
		try {
			Map<String, String> dateMap = generateDates(CacheUtil.getGeneralParamValue(ERP_TERM_VALUE, "2025-09"), CacheUtil.getGeneralParamValue(ERP_TERMSETTING_MANUEL, "N"));
			List<String> elusFunctionCodeList = CacheUtil.getGeneralParamValueAsList(GE160_NOT_FUNC_CODE);
			StringBuilder queryBuilder = new StringBuilder();

			queryBuilder.append("SELECT                                             ");
			queryBuilder.append("    m.TITLE              memberTitle,              ");
			queryBuilder.append("    m.TAX_NO            memberTaxNo,               ");
			queryBuilder.append("    mkd.DEPTNO          departmanNo,               ");
			queryBuilder.append("    mkd.IDX             idx,                       ");
			queryBuilder.append("    mkd.ALACAK          credit,                    ");
			queryBuilder.append("    ss.STOCKSERVICECODE stockServiceCode,          ");
			queryBuilder.append("    ss.STOCKSERVICEDESC stockServiceDesc           ");
			queryBuilder.append("FROM                                               ");
			queryBuilder.append("   MKK_KURUM_DEVIR mkd,                            ");
			queryBuilder.append("   MEMBERS m ,                                     ");
			queryBuilder.append("   INCOME_DEFS id ,                                ");
			queryBuilder.append("   STOCK_SERVICES ss                               ");
			queryBuilder.append("WHERE                                              ");
			queryBuilder.append("   mkd.ISLEM_TAR = :lastDateOfPreviousMonth        ");
			queryBuilder.append("   AND mkd.ACCNO1 = '6000'                         ");
			queryBuilder.append("   AND m.ALO_MKK_CODE = mkd.DEPTNO                 ");
			queryBuilder.append("   AND id.PERS_ACC_NO = mkd.EMPNO                  ");
			queryBuilder.append("   AND id.STOCK_SERVICE_OBJID  = ss.OBJID          ");
			queryBuilder.append("   AND mkd.RECORD_STATUS  = 'A'                    ");
			queryBuilder.append("   AND m.RECORD_STATUS    = 'A'                    ");
			queryBuilder.append("   AND ss.RECORD_STATUS   = 'A'                    ");
			queryBuilder.append("   AND id.RECORD_STATUS   = 'A'                    ");
			queryBuilder.append("   AND mkd.FUNC_CODE NOT IN (:elusFunctionCodeList)");
			queryBuilder.append("   GROUP BY m.TITLE,m.TAX_NO,mkd.DEPTNO,mkd.IDX,mkd.ALACAK,ss.STOCKSERVICECODE,ss.STOCKSERVICEDESC ");

			Query<Object[]> query = HibernateUtil.getSession().createNativeQuery(queryBuilder.toString());
			query.setParameter("lastDateOfPreviousMonth", dateMap.get("lastDateOfPreviousMonth"));
			query.setParameter("elusFunctionCodeList", elusFunctionCodeList);

			list = query.list();

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return list;
	}
	
	
	@SuppressWarnings("unchecked")
	private List<Object[]> getIncomeInfoELUS() throws KSPException {

		List<Object[]> list = new ArrayList<>();

		try {
			Map<String, String> dateMap = generateDates(CacheUtil.getGeneralParamValue(ERP_TERM_VALUE, "2025-09"), CacheUtil.getGeneralParamValue(ERP_TERMSETTING_MANUEL, "N"));
			List<String> elusFunctionCodeList = CacheUtil.getGeneralParamValueAsList(GE160_NOT_FUNC_CODE);
			StringBuilder queryBuilder = new StringBuilder();

			queryBuilder.append("SELECT                                             ");
			queryBuilder.append("    m.TITLE             memberTitle,               ");
			queryBuilder.append("    m.TAX_NO            memberTaxNo,               ");
			queryBuilder.append("    mkd.DEPTNO          departmanNo,               ");
			queryBuilder.append("    mkd.IDX             idx,                       ");
			queryBuilder.append("    mkd.ALACAK          credit,                    ");
			queryBuilder.append("    ss.STOCKSERVICECODE stockServiceCode,          ");
			queryBuilder.append("    ss.STOCKSERVICEDESC stockServiceDesc           ");
			queryBuilder.append("FROM                                               ");
			queryBuilder.append("   MKK_KURUM_DEVIR mkd,                            ");
			queryBuilder.append("   MEMBERS m ,                                     ");
			queryBuilder.append("   INCOME_DEFS id ,                                ");
			queryBuilder.append("   STOCK_SERVICES ss                               ");
			queryBuilder.append("WHERE                                              ");
			queryBuilder.append("   mkd.ISLEM_TAR = :lastDateOfPreviousMonth        ");
			queryBuilder.append("   AND m.ALO_MKK_CODE = mkd.DEPTNO                 ");
			queryBuilder.append("   AND mkd.ACCNO1 = '6000'                         ");
			queryBuilder.append("   AND id.PERS_ACC_NO = mkd.EMPNO                  ");
			queryBuilder.append("   AND id.STOCK_SERVICE_OBJID  = ss.OBJID          ");
			queryBuilder.append("   AND mkd.RECORD_STATUS  = 'A'                    ");
			queryBuilder.append("   AND m.RECORD_STATUS    = 'A'                    ");
			queryBuilder.append("   AND ss.RECORD_STATUS   = 'A'                    ");
			queryBuilder.append("   AND id.RECORD_STATUS   = 'A'                    ");
			queryBuilder.append("   AND mkd.FUNC_CODE IN (:elusFunctionCodeList)    ");
			queryBuilder.append("   GROUP BY m.TITLE,m.TAX_NO,mkd.DEPTNO,mkd.IDX,mkd.ALACAK,ss.STOCKSERVICECODE,ss.STOCKSERVICEDESC ");

			Query<Object[]> query = HibernateUtil.getSession().createNativeQuery(queryBuilder.toString());
			query.setParameter("lastDateOfPreviousMonth", dateMap.get("lastDateOfPreviousMonth"));
			query.setParameter("elusFunctionCodeList", elusFunctionCodeList);

			list = query.list();

			
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return list;

	}

	private JsonObject generateRequestJSON(List<Object[]> dataList, Set<String> defaultDataSet, String startDate, String endDate, String dueDate, String termKey, String creationDate)
	        throws KSPException {

		JsonObject root = new JsonObject();

		try {

			JsonObject ediRoot = new JsonObject();
			JsonArray salItemArray;
			Map<JsonObject, JsonArray> salMap = new HashMap<>();

			for (Object[] row : dataList) {
				Map<String, String> data = mapRow(row);
				if (!data.isEmpty()) {
					JsonObject salHead = createSalHead(data, defaultDataSet, startDate, endDate, dueDate, termKey, creationDate);
					JsonObject salItem = createSalItem(data, defaultDataSet);

					if (salMap.containsKey(salHead)) {
						salItemArray = salMap.get(salHead);
						salItemArray.add(salItem);
						salMap.put(salHead, salItemArray);
					}
					else {
						salItemArray = new JsonArray();
						salItemArray.add(salItem);
						salMap.put(salHead, salItemArray);
					}
				}
			}

			JsonArray salHeadArray = new JsonArray();
			for (Map.Entry<JsonObject, JsonArray> entry : salMap.entrySet()) {
				entry.getKey().add(DEFAULT_SALITEM, entry.getValue());
				salHeadArray.add(entry.getKey());

			}
			ediRoot.add(DEFAULT_SALHEAD, salHeadArray);
			root.add(DEFAULT_PWEDISTR, new JsonObject());
			root.getAsJsonObject(DEFAULT_PWEDISTR).add(DEFAULT_EDIROOT, ediRoot);

			return root;

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return root;

	}

	private String generateCSV(List<Object[]> dataList, Set<String> defaultDataSet, String startDate, String endDate, String dueDate, String termKey, String creationDate)
	        throws KSPException {
		StringBuilder csvStringBuffer = new StringBuilder();
		csvStringBuffer.append(ERP_CSV_HEADER);
		String desc = defaultDataSet.contains(DEFAULT_DESC_ELUS) ? DEFAULT_DESC_ELUS : DEFAULT_DESC_MKS;
		String receiptCode = defaultDataSet.contains(DEFAULT_RECEIPT_CODE_ELUS) ? DEFAULT_RECEIPT_CODE_ELUS : DEFAULT_RECEIPT_CODE_MKS;
		String note = defaultDataSet.contains(DEFAULT_NOTE_ELUS) ? DEFAULT_NOTE_ELUS : DEFAULT_NOTE_MKS;

		try {
			for (Object[] rowData : dataList) {

				Map<String, String> data = mapRow(rowData);

				if (!data.isEmpty()) {

					csvStringBuffer.append(data.get(JSON_PARAM_MEMBER_TAX_NO) + CSV_DELIMITER_SEMICOLON);
					csvStringBuffer.append(data.get(JSON_PARAM_MEMBER_TITLE) + CSV_DELIMITER_SEMICOLON);
					csvStringBuffer.append(DEFAULT_PERSONALITY_TYPE_LEGEL + CSV_DELIMITER_SEMICOLON);
					csvStringBuffer.append(DEFAULT_ID_TYPE_LEGEL + CSV_DELIMITER_SEMICOLON);
					csvStringBuffer.append(receiptCode + CSV_DELIMITER_SEMICOLON);
					csvStringBuffer.append(creationDate + CSV_DELIMITER_SEMICOLON);
					csvStringBuffer.append(startDate + CSV_DELIMITER_SEMICOLON);
					csvStringBuffer.append(endDate + CSV_DELIMITER_SEMICOLON);
					csvStringBuffer.append(dueDate + CSV_DELIMITER_SEMICOLON);
					csvStringBuffer.append(DEFAULT_CURRENCY_CODE + CSV_DELIMITER_SEMICOLON);
					csvStringBuffer.append(String.join("", termKey,StringUtils.leftPad(data.get(JSON_PARAM_DEPARTMAN_NO),6,'0')) + CSV_DELIMITER_SEMICOLON);
					csvStringBuffer.append(data.get(JSON_PARAM_DEPARTMAN_NO) + CSV_DELIMITER_SEMICOLON);
					csvStringBuffer.append(DEFAULT_DOMESTIC_CODE + CSV_DELIMITER_SEMICOLON);
					csvStringBuffer.append(termKey + CSV_DELIMITER_SEMICOLON);
					csvStringBuffer.append(data.get(JSON_PARAM_IDX) + CSV_DELIMITER_SEMICOLON);
					csvStringBuffer.append(desc + CSV_DELIMITER_SEMICOLON);
					csvStringBuffer.append(data.get(JSON_PARAM_STOCK_SERVICE_CODE) + CSV_DELIMITER_SEMICOLON);
					csvStringBuffer.append(data.get(JSON_PARAM_STOCK_SERVICE_DESC) + CSV_DELIMITER_SEMICOLON);
					csvStringBuffer.append(DEFAULT_QUANTITY + CSV_DELIMITER_SEMICOLON);
					csvStringBuffer.append(DEFAULT_QUNIT + CSV_DELIMITER_SEMICOLON);
					csvStringBuffer.append(data.get(JSON_PARAM_CREDIT).replace(".", ",") + CSV_DELIMITER_SEMICOLON);
					csvStringBuffer.append(note + CSV_DELIMITER_SEMICOLON);
					csvStringBuffer.append(CSV_LINE_SEPARATOR);

				}

			}			
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return csvStringBuffer.toString();

	}

	private Map<String, String> loginERP(String userName, String password, String messageOid) throws KSPException {

		Map<String, Object> responseMap = new HashMap<>();
		try {
			String erpLoginServiceUrl = CacheUtil.getGeneralParamValue(ERP_LOGIN_URL, "https://erpalfa.mkk.com.tr:8443/CaniasWebClient/rest/statefull/v1/login");
			int serviceConnTimeout = Integer.parseInt(CacheUtil.getGeneralParamValue(ERP_LOGIN_CONNECTION_TIMEOUT, "360000"));
			int serviceReadTimeout = Integer.parseInt(CacheUtil.getGeneralParamValue(ERP_LOGIN_READ_TIMEOUT, "360000"));
			Map<String, String> requestBody = getERPLoginRequestBody(userName, password);

			if (CacheUtil.getGeneralParamValue(IS_ERP_CONNECTION_WITH_SSL, EVET).equals(EVET))
				responseMap = RestClientUtil.callPostMethod(erpLoginServiceUrl, serviceConnTimeout, serviceReadTimeout, requestBody, false);
			else
				responseMap = RestClientUtil.callPostMethod(erpLoginServiceUrl, serviceConnTimeout, serviceReadTimeout, requestBody, null);

			responseMap.keySet().retainAll(new HashSet<>(Arrays.asList(ERP_LABEL_SESSIONID, ERP_LABEL_SECURITYKEY)));

			createIncomePaymentPlanHistory(PURPOSE_INCOME_PAYMENT_PLAN_LOGIN, messageOid, requestBody.toString(), responseMap.toString(), erpLoginServiceUrl);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return responseMap.entrySet().stream()
		        .collect(Collectors.toMap(
		                Map.Entry::getKey,
		                e -> String.valueOf(e.getValue())));
	}

	private Map<String, Object> logoutERP(Map<String, String> header, String messageOid ) throws KSPException {
		Map<String, Object> responseBody = new HashMap<>();
		try {
			String erpLogoutServiceUrl = CacheUtil.getGeneralParamValue(ERP_LOGOUT_URL, "https://erpalfa.mkk.com.tr:8443/CaniasWebClient/rest/statefull/v1/logout");
			int serviceConnTimeout = Integer.parseInt(CacheUtil.getGeneralParamValue(ERP_LOGIN_CONNECTION_TIMEOUT, "360000"));
			int serviceReadTimeout = Integer.parseInt(CacheUtil.getGeneralParamValue(ERP_LOGIN_READ_TIMEOUT, "360000"));

			if (CacheUtil.getGeneralParamValue(IS_ERP_CONNECTION_WITH_SSL,EVET).equals(EVET))
				responseBody = RestClientUtil.callPostMethodSSL(erpLogoutServiceUrl, serviceConnTimeout, serviceReadTimeout, new JsonObject(), header);
			else
				responseBody = RestClientUtil.callPostMethod(erpLogoutServiceUrl, serviceConnTimeout, serviceReadTimeout, new JsonObject(), header);
			
			createIncomePaymentPlanHistory(PURPOSE_INCOME_PAYMENT_PLAN_LOGIN ,messageOid,header.toString(),responseBody.toString(),erpLogoutServiceUrl);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return responseBody;
	}

	private Map<String, String> getERPLoginRequestBody(String userName, String password) {

		Map<String, String> bodyParams = new HashMap<>();

		bodyParams.put("C", CacheUtil.getGeneralParamValue("ERP_LOGIN_REQUEST_JSON_DEFAULT_C", ERP_LOGIN_REQUEST_JSON_DEFAULT_C));
		bodyParams.put("L", CacheUtil.getGeneralParamValue("ERP_LOGIN_REQUEST_JSON_DEFAULT_L", ERP_LOGIN_REQUEST_JSON_DEFAULT_L));
		bodyParams.put("A", CacheUtil.getGeneralParamValue("ERP_LOGIN_REQUEST_JSON_DEFAULT_A", ERP_LOGIN_REQUEST_JSON_DEFAULT_A));
		bodyParams.put("D", CacheUtil.getGeneralParamValue("ERP_LOGIN_REQUEST_JSON_DEFAULT_D", ERP_LOGIN_REQUEST_JSON_DEFAULT_D));
		bodyParams.put("S", CacheUtil.getGeneralParamValue("ERP_LOGIN_REQUEST_JSON_DEFAULT_S", ERP_LOGIN_REQUEST_JSON_DEFAULT_S));
		bodyParams.put("U", userName);
		bodyParams.put("P", password);

		return bodyParams;
	}

	private JsonObject createSalItem(Map<String, String> data, Set<String> defaultDataSet) {

		String desc = defaultDataSet.contains(DEFAULT_DESC_ELUS) ? DEFAULT_DESC_ELUS : DEFAULT_DESC_MKS;
		String note = defaultDataSet.contains(DEFAULT_NOTE_ELUS) ? DEFAULT_NOTE_ELUS : DEFAULT_NOTE_MKS;

		JsonObject item = new JsonObject();
		item.addProperty(LABEL_EXTEMNUM, data.get(JSON_PARAM_IDX));
		item.addProperty(LABEL_SERVICEDESC, desc);
		item.addProperty(LABEL_STOCKSERVICECODE, data.get(JSON_PARAM_STOCK_SERVICE_CODE));
		item.addProperty(LABEL_STOCKSERVICEDESC, data.get(JSON_PARAM_STOCK_SERVICE_DESC));
		item.addProperty(LABEL_QUANTITY, DEFAULT_QUANTITY);
		item.addProperty(LABEL_QUNIT, DEFAULT_QUNIT);
		item.addProperty(LABEL_UNITPRICE, data.get(JSON_PARAM_CREDIT));
		item.addProperty(LABEL_NOTE1, note);
		return item;
	}

	private JsonObject createSalHead(Map<String, String> data, Set<String> defaultDataSet, String startDate, String endDate, String dueDate, String termKey, String creationDate) {

		String desc = defaultDataSet.contains(DEFAULT_DESC_ELUS) ? DEFAULT_DESC_ELUS : DEFAULT_DESC_MKS;
		String receiptCode = defaultDataSet.contains(DEFAULT_RECEIPT_CODE_ELUS) ? DEFAULT_RECEIPT_CODE_ELUS : DEFAULT_RECEIPT_CODE_MKS;

		JsonObject salHead = new JsonObject();
		salHead.addProperty(LABEL_NAMESURNAMETITLE, data.get(JSON_PARAM_MEMBER_TITLE));
		salHead.addProperty(LABEL_PERSONALITYTYPE, DEFAULT_PERSONALITY_TYPE_LEGEL);
		salHead.addProperty(LABEL_IDENTITYTYPE, DEFAULT_ID_TYPE_LEGEL);
		salHead.addProperty(LABEL_IDNUM, data.get(JSON_PARAM_MEMBER_TAX_NO));
		salHead.addProperty(LABEL_RECEIPTCODE, receiptCode);
		salHead.addProperty(LABEL_INVOICEDESC, desc);
		salHead.addProperty(LABEL_INVOICEDATE, creationDate);
		salHead.addProperty(LABEL_STARTDATE, startDate);
		salHead.addProperty(LABEL_ENDDATE, endDate);
		salHead.addProperty(LABEL_DUEDATE, dueDate);
		salHead.addProperty(LABEL_CURRENCY, DEFAULT_CURRENCY_CODE);
		salHead.addProperty(LABEL_BRANCHNO, data.get(JSON_PARAM_DEPARTMAN_NO));
		salHead.addProperty(LABEL_MKZDOCNUM, String.join("", termKey, StringUtils.leftPad(data.get(JSON_PARAM_DEPARTMAN_NO),6,'0')));
		salHead.addProperty(LABEL_MKZTERMID, termKey);
		salHead.addProperty(LABEL_ISABROAD, DEFAULT_DOMESTIC_CODE);
		return salHead;
	}

	private Map<String, String> mapRow(Object[] row) {
		Map<String, String> map = new HashMap<>();

		BigDecimal credit = new BigDecimal(Objects.toString(row[4], "0").replace(",", "."));
		if (credit.compareTo(BigDecimal.ZERO) <= 0)
			return map;
		
		map.put(JSON_PARAM_MEMBER_TITLE, Tools.defaultEmptyIfNull(row[0]));
		map.put(JSON_PARAM_MEMBER_TAX_NO, Tools.defaultEmptyIfNull(row[1]));
		map.put(JSON_PARAM_DEPARTMAN_NO, Tools.defaultEmptyIfNull(row[2]));
		map.put(JSON_PARAM_IDX, Tools.defaultEmptyIfNull(row[3]));
		map.put(JSON_PARAM_CREDIT, Tools.defaultEmptyIfNull(credit));
		map.put(JSON_PARAM_STOCK_SERVICE_CODE, Tools.defaultEmptyIfNull(row[5]));
		map.put(JSON_PARAM_STOCK_SERVICE_DESC, Tools.defaultEmptyIfNull(row[6]));
		return map;
	}

	private Map<String, String> generateDates(String term, String isManuelTermSetting) {
		Map<String, String> dateList = new HashMap<>();

		LocalDate termLastDate = LocalDate.now().minusMonths(1).with(TemporalAdjusters.lastDayOfMonth());
		if (isManuelTermSetting.equals(EVET))
			termLastDate = YearMonth.parse(term).atEndOfMonth();

		dateList.put("lastDateOfPreviousMonth", new MKKDateTime(termLastDate).toDateString("."));
		dateList.put("firstDateOfPreviousMonth", new MKKDateTime(termLastDate.withDayOfMonth(1)).toDateString("."));
		dateList.put("midDateOfCurrentMonth", new MKKDateTime(termLastDate.withDayOfMonth(15).plusMonths(1)).toDateString("."));
		dateList.put("creationTime", new MKKDateTime(termLastDate).toDateString(".") + " 00:00:00");

		return dateList;

	}
	
	private SP createIncomePaymentPlanHistory(String action, String messageOid , String requestBody, String responseBody, String url) throws KSPException {
		SP spOut = new SP();
		try {
			
			IncomePaymentPlanActionHistory incomePaymentPlanActionHistory = new IncomePaymentPlanActionHistory();
			
			incomePaymentPlanActionHistory.setAction(action);
			incomePaymentPlanActionHistory.setMessageOid(messageOid);
			incomePaymentPlanActionHistory.setRecordStatus("A");
			incomePaymentPlanActionHistory.setRequestBody(requestBody);
			incomePaymentPlanActionHistory.setResponseBody(responseBody);
			incomePaymentPlanActionHistory.setStatusCode("OK");
			incomePaymentPlanActionHistory.setUrl(url);
			EntityUtil.saveOrUpdateEntity(incomePaymentPlanActionHistory);
			
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;

	}
	
	@SuppressWarnings("unchecked")
	private void sendNotification(Map<String, Object> responseBody, String msgPurpose) throws KSPException {

		SP notificationSP = new SP();
		String systemError = Optional.ofNullable(responseBody.get(ERP_LABEL_ERROR))
		        .map(Object::toString)
		        .orElse(null);

		if (!StringUtils.isBlank(systemError)) {
			notificationSP.put(PARAM_KEY_IS_RECORD, KSPConstants.EVET);
			notificationSP.put(PARAM_KEY_LIST, 0, PARAM_KEY_ERROR, systemError);
		}

		List<Map<String, Object>> errorMapList = Optional.ofNullable(responseBody)
		        .map(m -> m.get(ERP_LABEL_RESPONSE))
		        .filter(Map.class::isInstance)
		        .map(Map.class::cast)
		        .map(m -> m.get(ERP_LABEL_ERRORTABLE))
		        .filter(Map.class::isInstance)
		        .map(Map.class::cast)
		        .map(m -> m.get(ERP_LABEL_ERRORS))
		        .filter(List.class::isInstance)
		        .map(v -> (List<Map<String, Object>>) v)
		        .orElse(Collections.emptyList());

		notificationSP.put(KSPConstants.MESSAGE_PARAM_TYPE, KSPConstants.BATCH_MSG_TYPE);
		notificationSP.put(KSPConstants.MESSAGE_PARAM_PURPOSE, msgPurpose);

		int index = 0;
		for (Map<String, Object> errorMap : errorMapList) {
			if (ERP_LABEL_ERRORCODE.equals(errorMap.get(ERP_LABEL_MESSAGETYPE))) {
				notificationSP.put(PARAM_KEY_IS_RECORD, KSPConstants.EVET);
				notificationSP.put(PARAM_KEY_LIST, index, PARAM_KEY_ERROR, Objects.toString(errorMap.get(ERP_LABEL_TYPE)) + " | " + Objects.toString(errorMap.get(ERP_LABEL_MESSAGETXT)));
				index++;
			}
		}

		IncomeUtil.call_NOTIFICATION(notificationSP, ErrorConstants._0000_errorCode, "Mesaj başarıyla işlenmiştir.");
	}
	
	@SuppressWarnings("unchecked")
	private void updateMKKKurumDevirStatus(boolean isELUS) {
		try {
			String termDate = generateDates(CacheUtil.getGeneralParamValue(ERP_TERM_VALUE, "2025-09"), CacheUtil.getGeneralParamValue(ERP_TERMSETTING_MANUEL, "N")).get("lastDateOfPreviousMonth");
			List<String> elusFunctionCodeList = CacheUtil.getGeneralParamValueAsList(GE160_NOT_FUNC_CODE);
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("SELECT mkkd from MkkKurumDevir mkkd                     ");
			queryBuilder.append(" where mkkd.recordStatus='A'                            ");
			queryBuilder.append("   and mkkd.islemTar = :termDate                        ");
			queryBuilder.append("   and mkkd.accNo1='6000'                               ");
			
			if(isELUS)
				queryBuilder.append("   and mkkd.funcCode IN (:elusFunctionCodeList)     ");
			else
				queryBuilder.append("   and mkkd.funcCode NOT IN (:elusFunctionCodeList) ");
			
			Query<MkkKurumDevir> query = HibernateUtil.getSession().createQuery(queryBuilder.toString());
			query.setParameter("termDate", termDate);
			
			query.setParameter("elusFunctionCodeList", elusFunctionCodeList);
			
			List<MkkKurumDevir> mkkKurumDevirList = query.list();

			for (MkkKurumDevir mkkKurumDevir : mkkKurumDevirList) {
				mkkKurumDevir.setFuncFlag(KSPConstants.STATUS_F);
				mkkKurumDevir.setIslemTar(termDate);
				EntityUtil.saveOrUpdateEntity(mkkKurumDevir);
			}
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, e);
		}

	}

}
