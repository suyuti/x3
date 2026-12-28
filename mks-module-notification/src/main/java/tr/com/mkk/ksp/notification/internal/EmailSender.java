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
public class EmailSender {

	// Service url params
	private static final String ULAK_SYNC_EMAIL_URL = "ULAK_SYNC_EMAIL_URL";
	private static final String ULAK_ASYNC_EMAIL_URL = "ULAK_ASYNC_EMAIL_URL";
	private static final String ULAK_BULK_ASYNC_EMAIL_URL = "ULAK_BULK_ASYNC_EMAIL_URL";

	// Service timeout params
	private static final String ULAK_SYNC_EMAIL_CONN_TIMEOUT = "ULAK_SYNC_EMAIL_CONN_TIMEOUT";
	private static final String ULAK_ASYNC_EMAIL_CONN_TIMEOUT = "ULAK_ASYNC_EMAIL_CONN_TIMEOUT";
	private static final String ULAK_BULK_ASYNC_EMAIL_CONN_TIMEOUT = "ULAK_BULK_ASYNC_EMAIL_CONN_TIMEOUT";

	private static final String ULAK_SYNC_EMAIL_READ_TIMEOUT = "ULAK_SYNC_EMAIL_READ_TIMEOUT";
	private static final String ULAK_ASYNC_EMAIL_READ_TIMEOUT = "ULAK_ASYNC_EMAIL_READ_TIMEOUT";
	private static final String ULAK_BULK_ASYNC_EMAIL_READ_TIMEOUT = "ULAK_BULK_ASYNC_EMAIL_READ_TIMEOUT";

	@MksService(serviceName = MksServiceEnum.NOTIFICATION_ULAK_SEND_SYNC_EMAIL)
	public SP sendSyncEmailMessage(SP spIn) throws KSPException {
		String emailAddress = "";
		SP spOut = new SP();
		try {
			emailAddress = spIn.getAsString("EMAIL_ADDRESS");

			String syncServiceUrl = CacheUtil.getGeneralParamValue(ULAK_SYNC_EMAIL_URL, "https://ulakdev.mkk.com.tr/api/sync/email/send");
			Integer syncServiceConnTimeout = Integer.valueOf(CacheUtil.getGeneralParamValue(ULAK_SYNC_EMAIL_CONN_TIMEOUT, "10000"));
			Integer syncServiceReadTimeout = Integer.valueOf(CacheUtil.getGeneralParamValue(ULAK_SYNC_EMAIL_READ_TIMEOUT, "20000"));

			HashMap<String, Object> requestMap = generateRequestMap(spIn);
			HashMap<String, Object> responseMap = RestClientUtil.callPostMethod(syncServiceUrl, syncServiceConnTimeout, syncServiceReadTimeout, requestMap);

			spOut.put("REFERENCE_NO", (String) responseMap.get("referenceNo"));
		}
		catch (KSPException e) {
			MkkLogger.log(MkkLevel.WARN, "Senkron Email gönderilirken hata alindi. [ " + emailAddress + " ]", e);
			throw e;
		}

		return spOut;
	}

	@MksService(serviceName = MksServiceEnum.NOTIFICATION_ULAK_SEND_ASYNC_EMAIL)
	public SP sendAsyncEmailMessage(SP spIn) throws KSPException {
		SP spOut = new SP();
		try {
			String asyncServiceUrl = CacheUtil.getGeneralParamValue(ULAK_ASYNC_EMAIL_URL, "https://ulakdev.mkk.com.tr/api/async/email/send");
			Integer asyncServiceConnTimeout = Integer.valueOf(CacheUtil.getGeneralParamValue(ULAK_ASYNC_EMAIL_CONN_TIMEOUT, "10000"));
			Integer asyncServiceReadTimeout = Integer.valueOf(CacheUtil.getGeneralParamValue(ULAK_ASYNC_EMAIL_READ_TIMEOUT, "20000"));

			HashMap<String, Object> requestMap = generateRequestMap(spIn);
			HashMap<String, Object> responseMap = RestClientUtil.callPostMethod(asyncServiceUrl, asyncServiceConnTimeout, asyncServiceReadTimeout, requestMap);

			spOut.put("REFERENCE_NO", (String)responseMap.get("referenceNo"));
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "Asenkron Email gönderilirken hata alindi", e);
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

	@MksService(serviceName = MksServiceEnum.NOTIFICATION_ULAK_SEND_BULK_ASYNC_EMAIL)
	public SP sendBulkAsyncEmailMessage(SP spIn) throws KSPException {
		SP spOut = new SP();
		try {
			String asyncServiceUrl = CacheUtil.getGeneralParamValue(ULAK_BULK_ASYNC_EMAIL_URL, "https://ulakdev.mkk.com.tr/api/async/email/sendList");
			Integer asyncServiceConnTimeout = Integer.valueOf(CacheUtil.getGeneralParamValue(ULAK_BULK_ASYNC_EMAIL_CONN_TIMEOUT, "10000"));
			Integer asyncServiceReadTimeout = Integer.valueOf(CacheUtil.getGeneralParamValue(ULAK_BULK_ASYNC_EMAIL_READ_TIMEOUT, "20000"));

			List<HashMap<String, Object>> requestMap = generateBulkRequestMap(spIn);
			HashMap<String, Object> responseMap = RestClientUtil.callPostMethod(asyncServiceUrl, asyncServiceConnTimeout, asyncServiceReadTimeout, requestMap);

			spOut.put("REFERENCE_NO", (String) responseMap.get("referenceNo"));
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "Asenkron Bulk Email gönderilirken hata alindi", e);
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

	private static HashMap<String, Object> generateRequestMap(SP spIn) throws KSPException {
		HashMap<String, Object> paramMap = new HashMap<>();
		try {
			paramMap.put("subject", spIn.getAsString("SUBJECT"));
			paramMap.put("categoryCode", spIn.getAsString("CATEGORY_CODE"));
			paramMap.put("period", spIn.getAsString("PERIOD"));
			paramMap.put("instCodeDesc", spIn.getAsString("INST_CODE_DESC"));
			paramMap.put("emailBody", spIn.getAsString("MESSAGE_CONTENT"));
			paramMap.put("emailType", "SINGLE");
			paramMap.put("orderNo", "1");

			ArrayList<String> receipentList = new ArrayList<>();
			for (int k = 0; k < spIn.getSize("RECEIPENT_LIST"); k++)
				receipentList.add(spIn.getAsString("RECEIPENT_LIST", k, "RECEIPENT_ADDRESS"));

			paramMap.put("receipentList", receipentList);

			// Attachments
			ArrayList<HashMap<String, String>> attachmentList = new ArrayList<>();
			for (int j = 0; j < spIn.getSize("ATTACH_LIST"); j++) {
				HashMap<String, String> attachMap = new HashMap<>();
				attachMap.put("fileName", spIn.getAsString("ATTACH_LIST", j, "FILE_NAME"));
				attachMap.put("fileContent", spIn.getAsString("ATTACH_LIST", j, "CONTENT"));
				attachmentList.add(attachMap);
			}
			
			paramMap.put("attachmentList", attachmentList);

			if (spIn.existsAndNotBlank("PREPARE_DATE"))
				paramMap.put("prepareDate", MKKDateTimeUtil.formatAsDateTimeSlash(new MKKDateTime(spIn.getAsString("PREPARE_DATE")).getDateTime()));
			else
				paramMap.put("prepareDate", MKKDateTimeUtil.formatAsDateTimeSlash(new MKKDateTime().getDateTime()));

			if (spIn.existsAndNotBlank("SEND_START_DATE"))
				paramMap.put("sendStartDate", MKKDateTimeUtil.formatAsDateTimeSlash(new MKKDateTime(spIn.getAsString("SEND_START_DATE")).getDateTime()));

			if (spIn.existsAndNotBlank("SEND_END_DATE"))
				paramMap.put("sendEndDate", MKKDateTimeUtil.formatAsDateTimeSlash(new MKKDateTime(spIn.getAsString("SEND_END_DATE")).getDateTime()));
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
			for (int i = 0; i < spIn.getSize("EMAIL_LIST"); i++) {
				paramMap = new HashMap<>();
				paramMap.put("subject", spIn.getAsString("EMAIL_LIST", i, "EMAIL_SUBJECT"));
				paramMap.put("categoryCode", spIn.getAsString("EMAIL_LIST", i, "CATEGORY_CODE"));
				paramMap.put("period", spIn.getAsString("EMAIL_LIST", i, "PERIOD"));
				paramMap.put("instCodeDesc", spIn.getAsString("EMAIL_LIST", i, "INST_CODE_DESC"));
				paramMap.put("emailBody", spIn.getAsString("EMAIL_LIST", i, "MESSAGE_CONTENT"));
				paramMap.put("emailType", "SINGLE");
				paramMap.put("orderNo", i + 1);

				if (spIn.existsKey("ELUS_TRADE_DOCUMENT_SEND_EMAIL")) {
					ArrayList<String> receipentList = new ArrayList<>();
					SP receipentsSP = spIn.get("EMAIL_LIST", i, "PARAM_KEY_RECEIPENTS").toSP();
					for (int k = 0; k < receipentsSP.getSize("RECEIPENT_LIST"); k++)
						receipentList.add(spIn.getAsString("RECEIPENT_LIST", k, "RECEIPENT_ADDRESS"));

					paramMap.put("receipentList", receipentList);
				}
				else {
					ArrayList<String> receipentList = new ArrayList<>();
					receipentList.add(spIn.getAsString("EMAIL_LIST", i, "TO_ADDRESS"));
					paramMap.put("receipentList", receipentList);
				}

				if (spIn.existsKey("ELUS_TRADE_DOCUMENT_SEND_EMAIL")) {
					ArrayList<HashMap<String, String>> attachmentList = new ArrayList<>();
					HashMap<String, String> attachMap = new HashMap<>();
					attachMap.put("fileName", spIn.getAsString("EMAIL_LIST", i, "FILE_NAME"));
					attachMap.put("fileContent", spIn.getAsString("EMAIL_LIST", i, "CONTENT"));
					attachmentList.add(attachMap);

					paramMap.put("attachmentList", attachmentList);
				}

				if (spIn.existsAndNotBlank("PREPARE_DATE"))
					paramMap.put("prepareDate", MKKDateTimeUtil.formatAsDateTimeSlash(MKKDateTimeUtil.parseMKKDateTimeFormattedString(spIn.getAsString("EMAIL_LIST", i, "PREPARE_DATE"))));
				else
					paramMap.put("prepareDate", MKKDateTimeUtil.formatAsDateTimeSlash(sysdate.getDateTime()));

				if (spIn.existsAndNotBlank("SEND_START_DATE"))
					paramMap.put("sendStartDate", MKKDateTimeUtil.formatAsDateTimeSlash(MKKDateTimeUtil.parseMKKDateTimeFormattedString(spIn.getAsString("EMAIL_LIST", i, "SEND_START_DATE"))));

				if (spIn.existsAndNotBlank("SEND_END_DATE"))
					paramMap.put("sendEndDate", MKKDateTimeUtil.formatAsDateTimeSlash(MKKDateTimeUtil.parseMKKDateTimeFormattedString(spIn.getAsString("EMAIL_LIST", i, "SEND_END_DATE"))));

				requestMapList.add(paramMap);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return requestMapList;
	}
}