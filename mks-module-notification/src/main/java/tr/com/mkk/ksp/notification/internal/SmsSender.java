package tr.com.mkk.ksp.notification.internal;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import tr.com.mkk.ksp.common.RestClientUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Notification)
public class SmsSender {

	// Service url params
	private static final String ULAK_SYNC_SMS_URL = "ULAK_SYNC_SMS_URL";
	private static final String ULAK_ASYNC_SMS_URL = "ULAK_ASYNC_SMS_URL";
	private static final String ULAK_BULK_ASYNC_SMS_URL = "ULAK_BULK_ASYNC_SMS_URL";

	// Service timeout params
	private static final String ULAK_SYNC_SMS_CONN_TIMEOUT = "ULAK_SYNC_SMS_CONN_TIMEOUT";
	private static final String ULAK_ASYNC_SMS_CONN_TIMEOUT = "ULAK_ASYNC_SMS_CONN_TIMEOUT";
	private static final String ULAK_BULK_ASYNC_SMS_CONN_TIMEOUT = "ULAK_BULK_ASYNC_SMS_CONN_TIMEOUT";

	private static final String ULAK_SYNC_SMS_READ_TIMEOUT = "ULAK_SYNC_SMS_READ_TIMEOUT";
	private static final String ULAK_ASYNC_SMS_READ_TIMEOUT = "ULAK_ASYNC_SMS_READ_TIMEOUT";
	private static final String ULAK_BULK_ASYNC_SMS_READ_TIMEOUT = "ULAK_BULK_ASYNC_SMS_READ_TIMEOUT";

	@MksService(serviceName = MksServiceEnum.NOTIFICATION_ULAK_SEND_SYNC_SMS)
	public SP sendSyncSMSMessage(SP spIn) throws KSPException {
		String phoneNumber = "";
		SP spOut = new SP();
		try {
			phoneNumber = spIn.getAsString("PHONE_NUMBER");

			String syncServiceUrl = CacheUtil.getGeneralParamValue(ULAK_SYNC_SMS_URL, "https://ulakdev.mkk.com.tr/api/sync/sms/send");
			Integer syncServiceConnTimeout = Integer.valueOf(CacheUtil.getGeneralParamValue(ULAK_SYNC_SMS_CONN_TIMEOUT, "10000"));
			Integer syncServiceReadTimeout = Integer.valueOf(CacheUtil.getGeneralParamValue(ULAK_SYNC_SMS_READ_TIMEOUT, "20000"));

			HashMap<String, Object> requestMap = generateRequestMap(spIn);
			HashMap<String, Object> responseMap = RestClientUtil.callPostMethod(syncServiceUrl, syncServiceConnTimeout, syncServiceReadTimeout, requestMap);

			spOut.put("REFERENCE_NO", (String) responseMap.get("referenceNo"));
		}
		catch (KSPException e) {
			MkkLogger.log(MkkLevel.WARN, "Senkron SMS gönderilirken hata alindi. [ " + phoneNumber + " ]", e);
			throw e;
		}

		return spOut;
	}

	@MksService(serviceName = MksServiceEnum.NOTIFICATION_ULAK_SEND_ASYNC_SMS)
	public SP sendAsyncSMSMessage(SP spIn) throws KSPException {
		String phoneNumber = "";
		SP spOut = new SP();
		try {
			phoneNumber = spIn.getAsString("PHONE_NUMBER");

			String asyncServiceUrl = CacheUtil.getGeneralParamValue(ULAK_ASYNC_SMS_URL, "https://ulakdev.mkk.com.tr/api/async/sms/send");
			Integer asyncServiceConnTimeout = Integer.valueOf(CacheUtil.getGeneralParamValue(ULAK_ASYNC_SMS_CONN_TIMEOUT, "10000"));
			Integer asyncServiceReadTimeout = Integer.valueOf(CacheUtil.getGeneralParamValue(ULAK_ASYNC_SMS_READ_TIMEOUT, "20000"));

			HashMap<String, Object> requestMap = generateRequestMap(spIn);
			HashMap<String, Object> responseMap = RestClientUtil.callPostMethod(asyncServiceUrl, asyncServiceConnTimeout, asyncServiceReadTimeout, requestMap);

			spOut.put("REFERENCE_NO", (String)responseMap.get("referenceNo"));
		}
		catch (KSPException e) {
			MkkLogger.log(MkkLevel.WARN, "ASenkron SMS gönderilirken hata alindi. [ " + phoneNumber + " ]", e);
			throw e;
		}

		return spOut;
	}

	@MksService(serviceName = MksServiceEnum.NOTIFICATION_ULAK_BULK_SEND_ASYNC_SMS)
	public SP sendBulkAsyncSMSMessage(SP spIn) throws KSPException {
		SP spOut = new SP();
		try {
			String asyncServiceUrl = CacheUtil.getGeneralParamValue(ULAK_BULK_ASYNC_SMS_URL, "https://ulakdev.mkk.com.tr/api/async/sms/sendList");
			Integer asyncServiceConnTimeout = Integer.valueOf(CacheUtil.getGeneralParamValue(ULAK_BULK_ASYNC_SMS_CONN_TIMEOUT, "10000"));
			Integer asyncServiceReadTimeout = Integer.valueOf(CacheUtil.getGeneralParamValue(ULAK_BULK_ASYNC_SMS_READ_TIMEOUT, "20000"));

			List<HashMap<String, Object>> requestMap = generateBulkRequestMap(spIn);
			HashMap<String, Object> responseMap = RestClientUtil.callPostMethod(asyncServiceUrl, asyncServiceConnTimeout, asyncServiceReadTimeout, requestMap);

			spOut.put("REFERENCE_NO", (String) responseMap.get("referenceNo"));
		}
		catch (KSPException e) {
			MkkLogger.log(MkkLevel.WARN, "ASenkron Bulk SMS gönderilirken hata alindi.", e);
			throw e;
		}

		return spOut;
	}

	private static HashMap<String, Object> generateRequestMap(SP spIn) throws KSPException {
		HashMap<String, Object> paramMap = new HashMap<>();
		try {
			MKKDateTime sysdate = new MKKDateTime();
			String phoneNumber = spIn.getAsString("PHONE_NUMBER");
			String messageContent = spIn.getAsString("MESSAGE_CONTENT");
			String categoryCode = spIn.getAsString("CATEGORY_CODE");
			String period = spIn.getAsString("PERIOD");
			String instCodeDesc = spIn.getAsString("INST_CODE_DESC");

			paramMap.put("categoryCode", categoryCode);
			paramMap.put("period", period);
			paramMap.put("instCodeDesc", instCodeDesc);
			paramMap.put("number", phoneNumber);
			paramMap.put("smsMessage", messageContent);
			paramMap.put("orderNo", "1");

			if (spIn.getSize("SERVICE_PARAM_LIST") > 0) {
				HashMap<String, String> serviceParamMap = new HashMap<>();
				for (int i = 0; i < spIn.getSize("SERVICE_PARAM_LIST"); i++)
					serviceParamMap.put(spIn.getAsString("SERVICE_PARAM_LIST", i, "PARAM_KEY"), spIn.getAsString("SERVICE_PARAM_LIST", i, "PARAM_VALUE"));

				paramMap.put("serviceParam", serviceParamMap);
			}

			if (spIn.existsAndNotBlank("TEMPLATE_CODE"))
				paramMap.put("templateCode", spIn.getAsString("TEMPLATE_CODE"));

			if (spIn.existsAndNotBlank("PREPARE_DATE"))
				paramMap.put("prepareDate", MKKDateTimeUtil.formatAsDateTimeSlash(MKKDateTimeUtil.parseMKKDateTimeFormattedString(spIn.getAsString("PREPARE_DATE"))));
			else
				paramMap.put("prepareDate", MKKDateTimeUtil.formatAsDateTimeSlash(sysdate.getDateTime()));

			if (spIn.existsAndNotBlank("SEND_START_DATE"))
				paramMap.put("sendStartDate", MKKDateTimeUtil.formatAsDateTimeSlash(MKKDateTimeUtil.parseMKKDateTimeFormattedString(spIn.getAsString("SEND_START_DATE"))));

			if (spIn.existsAndNotBlank("SEND_END_DATE"))
				paramMap.put("sendEndDate", MKKDateTimeUtil.formatAsDateTimeSlash(MKKDateTimeUtil.parseMKKDateTimeFormattedString(spIn.getAsString("SEND_END_DATE"))));
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return paramMap;
	}

	private static List<HashMap<String, Object>> generateBulkRequestMap(SP spIn) throws KSPException {
		List<HashMap<String, Object>> requestMapList = new ArrayList<>();
		HashMap<String, Object> paramMap;
		try {
			MKKDateTime sysdate = new MKKDateTime();
			for (int i = 0; i < spIn.getSize("SMS_LIST"); i++) {
				paramMap = new HashMap<>();

				String phoneNumber = spIn.getAsString("SMS_LIST", i, "PHONE_NUMBER");
				String messageContent = spIn.getAsString("SMS_LIST", i, "MESSAGE_CONTENT");
				String categoryCode = spIn.getAsString("SMS_LIST", i, "CATEGORY_CODE");
				String period = spIn.getAsString("SMS_LIST", i, "PERIOD");				
				String instCodeDesc = spIn.getAsString("SMS_LIST", i, "INST_CODE_DESC");

				paramMap.put("categoryCode", categoryCode);
				paramMap.put("period", period);
				paramMap.put("instCodeDesc", instCodeDesc);
				paramMap.put("number", phoneNumber);
				paramMap.put("smsMessage", messageContent);
				paramMap.put("orderNo", "1");

				if(spIn.existsAndNotBlank("SMS_LIST", i, "SERVICE_PARAM")) {				
					HashMap serviceParamMap = new HashMap();
					serviceParamMap.put("content", spIn.getAsString("SMS_LIST", i, "SERVICE_PARAM"));				
					paramMap.put("serviceParam", serviceParamMap);
				}
				
				if(spIn.existsAndNotBlank("SMS_LIST", i, "TEMPLATE_CODE"))
					paramMap.put("templateCode", spIn.getAsString("SMS_LIST", i, "TEMPLATE_CODE"));

				if (spIn.existsAndNotBlank("PREPARE_DATE"))
					paramMap.put("prepareDate", MKKDateTimeUtil.formatAsDateTimeSlash(MKKDateTimeUtil.parseMKKDateTimeFormattedString(spIn.getAsString("SMS_LIST", i, "PREPARE_DATE"))));
				else
					paramMap.put("prepareDate", MKKDateTimeUtil.formatAsDateTimeSlash(sysdate.getDateTime()));

				if (spIn.existsAndNotBlank("SEND_START_DATE"))
					paramMap.put("sendStartDate", MKKDateTimeUtil.formatAsDateTimeSlash(MKKDateTimeUtil.parseMKKDateTimeFormattedString(spIn.getAsString("SMS_LIST", i, "SEND_START_DATE"))));

				if (spIn.existsAndNotBlank("SEND_END_DATE"))
					paramMap.put("sendEndDate", MKKDateTimeUtil.formatAsDateTimeSlash(MKKDateTimeUtil.parseMKKDateTimeFormattedString(spIn.getAsString("SMS_LIST", i, "SEND_END_DATE"))));

				requestMapList.add(paramMap);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return requestMapList;
	}
}