package tr.com.mkk.ksp.core.constants;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public interface BaseConstants {

	// Mesaj Tipleri
	public static final String MKS_BASE = "MKS-SEE";
	public static final String SOAP_FAULT_MSG_TYPE = "BS";
	public static final String SOAP_FAULT_PURPOSE = "SONIC_ERROR_NOTIF";
	public static final String IBMQ_FAULT_PURPOSE = "IBMQ_ERROR_NOTIF";
	public static final String KAP_FAULT_PURPOSE = "KAP_ERROR_NOTIF";
	public static final String IVR_SYSTEM_ERROR_NOTIF_PURPOSE = "IVR_SYSTEM_ERROR_NOTIF";
	public static final String ASYNC_FAULT_PURPOSE = "ASYNC_ERROR_NOTIF";

	public static final String SD_LOGGER = "SD";

	public static final String EVET = "Y";
	public static final String HAYIR = "N";

	// SV22 PURPOSE GROUP
	public static final String PURPOSE_TAKASBANK_REALIZE = "REALIZE_SEC_TRANSFER";

	public static final String BISTECH_MESSAGE_STATE_PROCESSED = "F";
	public static final String BISTECH_MESSAGE_STATE_ERROR = "E";
	public static final String PURPOSE_BISTECH_DUPLICATE_TX_ID = "NASDAQ_DUPLICATE_TX_ID";
	public static final String PURPOSE_SESE24_REJECT_BISTECH = "SESE24_REJECT_NASDAQ"; // Nasdaq hata bildirimi
	public static final String PURPOSE_INFORM_SYSTEM_EXCEPTION = "INFORM_SYSTEM_EXCEPTION";

	// Mesaj Kanalları
	public static final int CHANNEL_SCREEN = 1;
	//public static final int CHANNEL_BFF = 2;
	public static final int CHANNEL_MOM = 3;
	public static final int CHANNEL_WEB = 14;
	public static final int CHANNEL_IVR = 5;
	public static final int CHANNEL_INTERNAL = 7;
	public static final int CHANNEL_OTHER = 8;
	public static final int CHANNEL_TEST_UNSIGNED = 9;
	public static final int CHANNEL_SMS = 13;
	public static final int CHANNEL_PORTAL = 14;
	public static final int CHANNEL_ONLINE_INTEGRATION = 15;
	public static final int CHANNEL_SWIFT = 17;
	public static final int CHANNEL_BISTECH = 22;
	public static final int CHANNEL_KAP = 23;
	public static final int CHANNEL_EYATIRIMCI = 26;
	public static final int CHANNEL_IOS = 30;
	public static final int CHANNEL_ANDROID = 31;
	public static final int CHANNEL_TURIB_INTEGRATION = 32;
	public static final int CHANNEL_MINT_INTEGRATION = 34;
		
	public static final String SOURCE_WEB = "W";
	public static final String CHANNEL_STR_WEB = "WEB";

	public static final String INSTANCE_PROD = "PROD";
	public static final String TRUE = "true";
	public static final String VERSION = "000";
	public static final String ENCODING_UTF8 = "UTF-8";
	public static final String MSG_STATE_DUPLICATE = "D";

	public static final List<String> MESSAGE_EXEC_SYSTEM_ERROR_CODES = Collections.unmodifiableList(Arrays.asList(new String[] {
			BaseErrorConstants.SYS0_errorCode,
			BaseErrorConstants.SP001_errorCode,
			BaseErrorConstants.SP002_errorCode
	}));

	// Message Param
	public static final String MESSAGE_PARAM_SENDER_USER = "SENDER";
	public static final String MESSAGE_PARAM_SENDER_USER_TYPE = "SENDER_TYPE";
	public static final String MESSAGE_PARAM_SENDER_MEMBER_CODE = "SENDER_MEMBER";
	public static final String MESSAGE_PARAM_SENDER_REFERENCE = "SENDER_REFERENCE";
	public static final String MESSAGE_PARAM_PURPOSE = "PURPOSE";
	public static final String MESSAGE_PARAM_TYPE = "TYPE";
	public static final String MESSAGE_PARAM_MESSAGE_ID = "MESSAGE_ID";
	public static final String MESSAGE_PARAM_MESSAGE_OID = "MESSAGE_OID";
	public static final String MESSAGE_PARAM_MSG_FUNCTION_OID = "MSG_FUNCTION_OID";
	public static final String MESSAGE_PARAM_ORDER_NO = "ORDER_NO";
	public static final String MESSAGE_PARAM_ORDER_INDEX = "ORDER_INDEX";

	public static final String PARAM_DONT_NOTIF = "DONT_NOTIF";

	public static final String CACHE_OPERATION_PUT = "P";
	public static final String CACHE_OPERATION_REMOVE = "R";

	public static final String COMMAND_INIT_SIGN_UTIL = "INIT_SIGN_UTIL";
	public static final String REF_DATA_KEY_SIGN_CACERTIFICATE = "PRM_MKK_SIGN_CACERTIFICATE";
	public static final String REF_DATA_KEY_EUS_SEC_TYPES_WITH_OBJID = "PRM_MKK_EUS_SEC_TYPES_WITH_OBJID";

	public String ENCODING_ISO_8859_9 = "ISO-8859-9";
	public String ENCODING_ISO_8859_1 = "ISO-8859-1";
	
	public static final String REST_API_TYPE			= "REST";
	public static final String SOAP_API_TYPE			= "SOAP";
	
	// Cache Synchronization 
	public static final String GP_MKS4_SYNCHRONIZE_CACHE_RESET = "MKS4_SYNCHRONIZE_CACHE_RESET";

}