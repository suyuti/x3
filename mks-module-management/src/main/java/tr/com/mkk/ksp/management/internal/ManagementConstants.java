package tr.com.mkk.ksp.management.internal;

public interface ManagementConstants {

	public static final String MESSAGE_SENDER_USER = "SENDER";
	public static final String MESSAGE_SENDER_MEMBER_CODE = "SENDER_MEMBER";

	public static final String MESSAGE_PURPOSE = "PURPOSE";

	public static final String MESSAGE_TYPE_CODE = "TYPE";

	public static final String DEAD_QUEUE_ERROR = "ER";
	public static final String DEAD_QUEUE_APPROVE = "ON";

	public static final String CACHE_MANAGER_PURPOSE = "MANAGEMENT_CACHE_RESET";
	public static final String CACHE_MANAGER_LOAD = "MANAGEMENT_UPDATE_CACHES_LOAD";
	public static final String CACHE_MANAGER_UPDATE = "MANAGEMENT_UPDATE_CACHES";

	public static final String ALL_CACHES = "ALL_CACHES";

	public static final String CACHE_VIEWER_PURPOSE = "MANAGEMENT_CACHE_VIEW";
	public static final String DQM_PROCESS_PURPOSE = "DEFERRED_QUEUE_MESSAGE_PROCESS";

	public static final String DEF_PURPOSE = "MANAGEMENT_CTRL_SMS_PROCTYPE_DEF";

	public static final String DEAD_QUEUE_PURPOSE_APPROVE = "DEAD_QUEUE_MESSAGES_APPROVE";
	public static final String DEAD_QUEUE_PURPOSE_DELETE = "DEAD_QUEUE_MESSAGES_DELETE";

	public static final String KSM_CONTROL_PURPOSE = "MANAGEMENT_KSM_CONTROL";

	public static final String USER_DEF_PURPOSE = "MANAGEMENT_MKKSMS_USER_DEF";
	public static final String REL_PURPOSE = "MANAGEMENT_MKKSMS_USER_TEMP_REL_DEF";
	public static final String SENDER_PURPOSE = "MANAGEMENT_MKKSMS_SENDER";

	public static final String AS10_PURPOSE_CREATE_TRADE_CSV = "SEND_SETTL_INFO_CSV";
	public static final String AS40_PURPOSE_CREATE_TRADE_CSV_BRUT = "SEND_SETTL_INFO_CSV_BRUT";
	public static final String AS70_PURPOSE_CREATE_TRADE_CSV_OP = "SEND_SETTL_INFO_CSV_VIP";
	public static final String AS12_PURPOSE_CORRECT_INVS_TRADE_INFO_CSV = "CORRECT_INVS_TRADE_INFO_CSV";
	public static final String AS42_PURPOSE_CORRECT_INVS_TRADE_INFO_CSV = "CORRECT_INVS_TRADE_INFO_CSV_BRUT";
	public static final String AS72_PURPOSE_CORRECT_INVS_TRADE_INFO_CSV = "CORRECT_INVS_TRADE_INFO_CSV_VIP";
	public static final String PURPOSE_TE30 = "START_SEC_DEFAULTS";

	public static final String NOTIF_CONTROL_PURPOSE = "MANAGEMENT_NOTIF_CONTROL";
	public static final String NOTIF_CONTROL_UPDATE_NOTIF_PURPOSE = "MANAGEMENT_NOTIF_CONTROL_UPDATE_NOTIF";
	public static final String NOTIF_CONTROL_SEND_NOTIF_PURPOSE = "MANAGEMENT_NOTIF_CONTROL_SEND_NOTIF";
	public static final String NOTIF_CONTROL_DELETE_NOTIF_PURPOSE = "MANAGEMENT_NOTIF_CONTROL_DELETE_NOTIF";

	public static final String QUERY_DEF_ENTRY_PURPOSE = "MANAGEMENT_NEW_QUERY";
	public static final String QUERY_DEF_UPDATE_PURPOSE = "MANAGEMENT_UPDATE_QUERY";

	public static final String QUERY_DEF_APPROVE_PURPOSE = "MANAGEMENT_APPROVE_QUERY";
	public static final String QUERY_DEF_CANCEL_PURPOSE = "MANAGEMENT_CANCEL_QUERY";
	
	public static final String QUERY_GROUP_PROCESS = "MANAGEMENT_PROCESS_QUERY_GROUP";

	public static final String QUERY_DEF_RUN_PURPOSE = "MANAGEMENT_RUN_QUERY";

	public static final String QUEUE_TEST_MESSAGE_PURPOSE = "MKK_TEST_MESSAGE";

	public static final String PURPOSE_MANAGE_UPDATE_MKS_SERVICE = "MANAGEMENT_UPDATE_MKS_SERVICE";
	public static final String PURPOSE_MANAGE_RUN_MKS_SERVICE = "MANAGEMENT_RUN_MKS_SERVICE";

	public static final String SJMS_QUEUE_PURPOSE_APPROVE = "SJMS_QUEUE_APPROVE";
	public static final String SJMS_QUEUE_OPER_CTRL = "SJMS_QUEUE_OPER_CTRL";
	public static final String PURPOSE_SJMS_QUEUE_DELETE = "SJMS_QUEUE_DELETE";

	public static final String BISTECH_MESSAGES_PURPOSE_APPROVE = "NASDAQ_MESSAGES_APPROVE";
	public static final String BISTECH_MESSAGES_OPER_CTRL = "NASDAQ_MESSAGES_OPER_CTRL";
	public static final String BISTECH_MESSAGES_DELETE = "NASDAQ_MESSAGES_DELETE";

	public static final String ZIP_MANAGER_PURPOSE = "ZIP_DOSYA_BAKIMI";

	public static final String PURPOSE_RETRY_GETTING_KAP_MESSAGE_V3 = "RETRY_GETTING_KAP_MESSAGE_V3";

	/**
	 * Sms-gateway sabitleri
	 */
	public static final String SMS_GATEWAY_OKUNDU = "1";
	public static final String SMS_GATEWAY_GONDERILMEDI = "0";
	public static final String SMS_KEY_GENERATE_FALSE = "0";

	/**
	 * Yat?r?mc? Bildirim Kanalları Kodlar?
	 */
	public static final String CHANNEL_SMS = "SMS";

	public static final String PROCESS_TYPE_DELETE = "D";
	public static final String PURPOSE_MANAGEMENT_DELETE_MESSAGE_NOTIF = "MANAGEMENT_DELETE_MESSAGE_NOTIF";
	public static final String PURPOSE_MANAGEMENT_SEND_MESSAGE_NOTIF = "MANAGEMENT_SEND_MESSAGE_NOTIF";

	public static final String PURPOSE_MANAGEMENT_SEARCH_MESSAGES = "MANAGEMENT_SEARCH_MESSAGES";

	public static final String BISTECH_MESSAGE_STATE_READY = "T";
	public static final String SONIC_JMS_FLAG = "T";

	/*
	 * Bistech Mesajları Tekrar İşletim Ekranı
	 */
	public static final String BISTECH_MES_T = "NASDAQ_MES_T";
	public static final String BISTECH_MES_F = "NASDAQ_MES_F";
	public static final String BISTECH_MES_D = "NASDAQ_MES_D";
	public static final String BISTECH_MES_UPLOAD = "NASDAQ_MES_UPLOAD";
	
	public static final String CSV_MSG_FUNC_STATUS_ENTRY = "CSV_MSG_FUNC_STATUS_ENTRY";
	public static final String CSV_MSG_FUNC_STATUS_APPROVE = "CSV_MSG_FUNC_STATUS_APPROVE";
	
	public static final String QUERY_DEF_LENGTH_TRIM_PARAM = "QUERY_DEF_LENGTH_TRIM_PARAM";

	// General Param
	public static final String PURPOSE_GENERAL_PARAM_APP = "GENERAL_PARAM_APP";
	public static final String PURPOSE_APPROVE_GENERAL_PARAM_APP = "GENERAL_PARAM_APP_CONF";
	public static final String PURPOSE_GENERAL_PARAM_SYSTEM = "GENERAL_PARAM_SYSTEM";
	public static final String PURPOSE_APPROVE_GENERAL_PARAM_SYSTEM = "GENERAL_PARAM_SYSTEM_CONF";
	
	public static final String GENERAL_PARAM_PARAM_TYPE_SYSTEM = "S";
	public static final String GENERAL_PARAM_PARAM_TYPE_APPLICATION = "U";
	public static final String GENERAL_PARAM_CSV_STATUS_UPDATE_MSG_FUNCTIONS = "CSV_STATUS_UPDATE_MSG_FUNCTIONS";
	
	public static final String TURIB_DATAPOWER_INTEGRATION_URL = "TURIB_DATAPOWER_INTEGRATION_URL";
	public static final String MINT_DATAPOWER_INTEGRATION_URL = "MINT_DATAPOWER_INTEGRATION_URL";
	public static final String CONN_TIME_OUT_FOR_TURIB_DP_INTEGRATION = "CONN_TIME_OUT_FOR_TURIB_DP_INTEGRATION";
	public static final String CONN_TIME_OUT_FOR_MINT_DP_INTEGRATION = "CONN_TIME_OUT_FOR_MINT_DP_INTEGRATION";
	public static final String TURIB_NOTIF_TEMPLATE_CODE = "TURIB_INTEGRATION_SERVICES";
	public static final String MINT_NOTIF_TEMPLATE_CODE = "MINT_INTEGRATION_SERVICES";
	public static final String SOAP_REQUEST = "SOAP_REQUEST";
	public static final String GROUP_SERVICE_NAME = "GROUP_SERVICE_NAME";
	public static final String WSDL_NAME_LIST = "WSDL_NAME_LIST";

	// ZABBIX QUERY_DEAD_QUEUE_MESSAGES
	public static final String PURPOSE_QUERY_DEAD_QUEUE_MESSAGES = "QUERY_DEAD_QUEUE_MESSAGES";
	public String SUCCESS_MESSAGE = "BAŞARILI";
	
	/**
	 * ReportZip PURPOSE GROUP
	 */
}
