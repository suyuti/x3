package tr.com.mkk.ksp.notification;

import java.util.ArrayList;
import java.util.HashMap;

import tr.com.mkk.ksp.common.RestClientUtil;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeFormat;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

@Component(name = MksComponent.Notification)
public class BS60 {

	private static final String ULAK_SEND_ANNOUNCEMENT_URL = "ULAK_SEND_ANNOUNCEMENT_URL";
	private static final String ULAK_SEND_ANNOUNCEMENT_CONN_TIMEOUT = "ULAK_SEND_ANNOUNCEMENT_CONN_TIMEOUT";
	private static final String ULAK_SEND_ANNOUNCEMENT_READ_TIMEOUT = "ULAK_SEND_ANNOUNCEMENT_READ_TIMEOUT";

	@MksService(serviceName = MksServiceEnum.NOTIFICATION_SEND_ANNOUNCEMENT_TO_ULAK)
	public SP sendAnnouncementToULAK(SP spIn) throws KSPException {
		try {
			//String announcementServiceUrl = "http://localhost:7070/public/api/announcement";
			String announcementServiceUrl = CacheUtil.getGeneralParamValue(ULAK_SEND_ANNOUNCEMENT_URL, "https://ulakdev.mkk.com.tr/api/announcement");
			Integer announcementServiceConnTimeout = Integer.valueOf(CacheUtil.getGeneralParamValue(ULAK_SEND_ANNOUNCEMENT_CONN_TIMEOUT, "10000"));
			Integer announcementServiceReadTimeout = Integer.valueOf(CacheUtil.getGeneralParamValue(ULAK_SEND_ANNOUNCEMENT_READ_TIMEOUT, "20000"));

			HashMap<String, Object> requestMap = generateRequestMap(spIn);
			RestClientUtil.callPostMethod(announcementServiceUrl, announcementServiceConnTimeout, announcementServiceReadTimeout, requestMap);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	private static HashMap<String, Object> generateRequestMap(SP spIn) throws KSPException {
		HashMap<String, Object> paramMap = new HashMap<>();
		try {
			paramMap.put("announcementNo", spIn.getAsString("ANNOUNCEMENT_NO"));
			paramMap.put("announcementDate", new MKKDateTime(spIn.getAsString("ANNOUNCEMENT_DATE")).toFormatedString(MKKDateTimeFormat.Date_Slash));
			paramMap.put("messageContent", spIn.getAsString("MESSAGE_CONTENT"));
			paramMap.put("receiverMemberType", spIn.getAsString("RECEIVER_MEMBER_TYPE"));
			paramMap.put("subject", spIn.getAsString("SUBJECT"));
			paramMap.put("userName", spIn.getAsString("USER_NAME"));

			// Attachments
			ArrayList<HashMap<String, String>> attachmentList = new ArrayList<>();
			for (int j = 0; j < spIn.getSize("ATTACH_LIST"); j++) {
				HashMap<String, String> attachMap = new HashMap<>();
				attachMap.put("fileName", spIn.getAsString("ATTACH_LIST", j, "FILE_NAME"));
				attachMap.put("fileContent", spIn.getAsString("ATTACH_LIST", j, "CONTENT"));
				attachmentList.add(attachMap);
			}
			paramMap.put("attachmentList", attachmentList);

			// EmailAddressList
			ArrayList<HashMap<String, String>> emailAddressList = new ArrayList<>();
			for (int j = 0; j < spIn.getSize("EMAIL_ADDRESS_LIST"); j++) {
				HashMap<String, String> addressMap = new HashMap<>();
				addressMap.put("memberId", spIn.getAsString("EMAIL_ADDRESS_LIST", j, "MEMBER_ID"));
				addressMap.put("emailAddress", spIn.getAsString("EMAIL_ADDRESS_LIST", j, "EMAIL_ADDRESS"));
				emailAddressList.add(addressMap);
			}
			paramMap.put("memberEmailList", emailAddressList);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return paramMap;
	}
}