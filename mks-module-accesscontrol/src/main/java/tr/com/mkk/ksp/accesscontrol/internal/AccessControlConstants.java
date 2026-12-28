/*
 * Created on 17.Mar.2004
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.accesscontrol.internal;

/**
 * Yetki İşlemlerinde Kullanılan Sabitler
 * 
 * @author cparlak
 * 
 *         To change the template for this generated type comment go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
public interface AccessControlConstants {
	public static final String YES_FLAG = "Y";
	public static final String NO_FLAG = "N";

	public static final String OP_STAT_SUB_TYPE_CERT_TIME_OVER = "SA";
	public static final String OP_STAT_SUB_TYPE_CERT_SUSPENDED = "SS";

	// notifikasyona index bilgisi göndermek için
	public static final String YT_MESSAGE_ORDER_INDEX = "ORDER_INDEX";

	// mesajla ilgili gelen common bilgiler..
	public static final String MESSAGE_TYPE_CODE = "TYPE";

	// AUTHENTICATION CONSTANTS
	public static final String LOGIN_SUCCESS = "0";
	public static final String LOGIN_INVALID_PASSWORD = "1";
	public static final String LOGIN_INVALID_CERTIFICATE = "2";
	public static final String LOGIN_OUT_OF_DATE_CERTIFICATE = "3";
	public static final String LOGIN_CERTIFICATE_ERROR = "4";
	public static final String LOGIN_OCSP_ERROR = "5";
	public static final String LOGIN_SOURCE_MKS_2 = "2";

	// INV_AK_AUTHENTICATION CONSTANTS
	public static final String LOGIN_INVALID_MBR_OR_ACC_NO = "2";
	public static final String LOGIN_INVALID_MERNIS = "3";
	public static final String LOGIN_BLOCKED_USER = "4";
	public static final int LOGIN_SCREEN_BLOCK_USER_COUNT = 3;
	public static final String LOGIN_MOBIL_SUCCESS = "5";
	public static final String LOGIN_MOBIL_FAILED = "6";
	public static final int LOGIN_MAX_TRY_COUNT = 5;

	// INV_REG_AUTHENTICATION CONSTANTS
	public static final String LOGIN_INVALID_REG_NO = "2";

	public static final String LOGIN_SUCCEEDED = "S";
	public static final String LOGIN_FAILED = "F";

	public static final String AKTIF = "A";
	public static final String PASIF = "P";

	public static final String VALID = "V";
	public static final String INVALID = "I";

	// MS10 PURPOSE GROUP
	public static final String PURPOSE_MS10 = "MS10";

	public String FROM_POPUP = "FROM_POPUP";
	public static final String PG_PREFIX = "PG_";
	public static final String MENU_PAGE = "MENU SAYFASI ";

	// YT10 PURPOSE GROUP
	public static String PURPOSE_NEW_USER = "NEW_USER"; // G
	public static String PURPOSE_NEW_USER_YT11 = "NEW_USER_YT11"; // G	
	public static String PURPOSE_UPDATE_USER = "UPDATE_USER"; // D
	public static String PURPOSE_UPDATE_CERTIFICATE = "UPDATE_CERTIFICATE"; // D
	public static String PURPOSE_DELETE_USER = "DELETE_USER";
	public static String PURPOSE_UPDATE_USER_NOTE = "UPDATE_USER_NOTE";

	// YT13 PURPOSE GROUP
	public static String PURPOSE_APPROVE_NEW_USER = "APPROVE_NEW_USER";
	public static String PURPOSE_APPROVE_NEW_USER_MAIL = "APPROVE_NEW_USER_MAIL";
	public static String PURPOSE_APPROVE_UPDATE_USER = "APPROVE_UPDATE_USER";
	public static String PURPOSE_APPROVE_DELETE_USER = "APPROVE_DELETE_USER";
	public static String PURPOSE_REFUSE_UPDATE_USER = "REFUSE_UPDATE_USER";
	public static String PURPOSE_REFUSE_DELETE_USER = "REFUSE_DELETE_USER";
	public static String PURPOSE_APPROVE_UPDATE_USER_NOTIF = "APPROVE_UPDATE_USER_NOTIF";
	public static String PURPOSE_YT13_EGKS_YES = "YT13_EGKS_YES";

	// YT14 PURPOSE GROUP
	public static String PURPOSE_GRANT_PRIVILAGE = "GRANT_PRIVILAGE"; // G
	public static String PURPOSE_REVOKE_PRIVILAGE = "REVOKE_PRIVILAGE"; // I
	public static String PURPOSE_ASSIGN_ROLE = "ASSIGN_ROLE";
	public static final String PURPOSE_MKK_COMMON_REPORT_GENERATE_PURPOSE = "MKK_COMMON_REPORT_GENERATE_PURPOSE";
	public static final String PURPOSE_RP255 = "RP255";

	// YT15 PURPOSE GROUP
	public static String PURPOSE_APPROVE_GRANT_PRIVILEGE = "APPROVE_GRANT_PRIVILEGE"; // G
	public static String PURPOSE_APPROVE_REVOKE_PRIVILEGE = "APPROVE_REVOKE_PRIVILEGE"; // I
	public static String PURPOSE_REFUSE_GRANT_PRIVILEGE = "REFUSE_GRANT_PRIVILEGE"; // G
	public static String PURPOSE_REFUSE_REVOKE_PRIVILEGE = "REFUSE_REVOKE_PRIVILEGE"; // I


	// YT89
	public static String PURPOSE_YT89_DEPARTMENT_MSG_AUTH_NEW = "YT89_DEPARTMENT_MSG_AUTH_NEW";
	public static String PURPOSE_YT89_DEPARTMENT_MSG_AUTH_CANCEL = "YT89_DEPARTMENT_MSG_AUTH_CANCEL";

	// YT90
	public static String PURPOSE_YT90_DEPARTMENT_MSG_AUTH_APPROVE_NEW = "YT90_DEPARTMENT_MSG_AUTH_APPROVE_NEW";
	public static String PURPOSE_YT90_DEPARTMENT_MSG_AUTH_APPROVE_CANCEL = "YT90_DEPARTMENT_MSG_AUTH_APPROVE_CANCEL";


	// YT18 PURPOSE GROUP
	public static String PURPOSE_NEW_ROLE = "NEW_ROLE"; // G
	public static String PURPOSE_UPDATE_ROLE = "UPDATE_ROLE"; // D
	public static String PURPOSE_DELETE_ROLE_FOREVER = "DELETE_ROLE_FOREVER"; // R

	// YT20 MENU DEFINITION
	public static String PURPOSE_MENU_DEFINITION = "MENU_DEFINITION"; // G

	// YT26 PURPOSE GROUP
	public static String PRINT_USERNAME_PASSWORD = "PRINT_USERNAME_PASSWORD";
	public static String PRINT_MULTI_USERNAME_PASSWORD = "PRINT_MULTI_USERNAME_PASSWORD";
	public static String PURPOSE_SEND_PASSWORD = "SEND_PASSWORD";

	// YT21 PURPOSE GROUP
	public static String PURPOSE_NEW_MESSAGE = "NEW_MESSAGE"; // G
	public static String PURPOSE_UPDATE_MESSAGE = "UPDATE_MESSAGE"; // D
	public static String PURPOSE_DELETE_MESSAGE = "DELETE_MESSAGE"; // I

	// YT23 PURPOSE GROUP
	public static String PURPOSE_APPROVE_MESSAGE = "APPROVE_MESSAGE"; // G
	public static String PURPOSE_REFUSE_MESSAGE = "REFUSE_MESSAGE"; // D

	// YT24 PURPOSE GROUP
	public static String PURPOSE_CHANGE_PASSWORD = "CHANGE_PASSWORD";
	
	// YT25 PURPOSE GROUP
	public static String PURPOSE_OE_CHANGE_PASSWORD = "OE_CHANGE_PASSWORD";

	public static String PURPOSE_PASSWD_CHANGE_NOTIF = "PASSWD_CHANGE_NOTIF";

	// YT30 PURPOSE GROUP
	public static String PURPOSE_LOAD_CERTIFICATE = "LOAD_CERTIFICATE";
	public static String PURPOSE_DELETE_CERTIFICATE = "DELETE_CERTIFICATE";


	// YT34 PURPOSE GROUP
	public static String PURPOSE_LOAD_CA_CERTIFICATE = "LOAD_CA_CERTIFICATE";
	public static String PURPOSE_DELETE_CA_CERTIFICATE = "DELETE_CA_CERTIFICATE";

	// YT37 PURPOSE GROUP
	public static String PURPOSE_LOAD_OCSP_CERT = "LOAD_OCSP_CERT";

	// YT44 PURPOSE GROUP
	public static String PRINT_INV_PASSWORD = "PRINT_INV_PASSWORD";
	public static final String ACCESS_CONTROL_YT44_CSV_MAX_ROW = "ACCESS_CONTROL_YT44_CSV_MAX_ROW_COUNT";
	public static final String ACCESS_CONTROL_YT44_FILE_RECORD_COUNT = "ACCESS_CONTROL_YT44_FILE_RECORD_COUNT";

	// YT51 PURPOSE
	public static String PURPOSE_UPDATE_INVESTOR_PASSWORD_STATUS = "UPDATE_INVESTOR_PASSWORD_STATUS";

	// YT58 PURPOSE
	public static String PURPOSE_REVOKE_GROSS_PRIVILEGE = "REVOKE_GROSS_PRIVILEGE";


	// YT14-15 STATUS INFO
	public static final String STATUS_ENTER = "GR";
	public static final String STATUS_APPROVE = "ON";
	public static final String STATUS_CANCEL = "IP";
	public static final String STATUS_SG = "SG";
	public static final String STATUS_SO = "SO";


	public static final String SIRKET_YETKILISI = "1";
	public static final String YETKILI = "3";

	// YT 56 STATUS INFO
	public static final String STATUS_DELETE = "PI";

	// YT14-15 OPERATION TYPE
	public static final String OP_ENTER = "E";
	public static final String OP_CANCEL = "C";
	public static final String OP_UPDATE = "U";

	// YT66Batch OP_TYPE
	public static final String OP_BATCH_CANCEL = "PI";

	public static final String QUALIFIED = "QUALIFIED";
	public static final String ISSUER_CERT = "ISSUER_CERT";
	public static final String OCSP_CERT = "OCSP_CERT";
	public static final String CERT_SERIAL_NO = "CERT_SERIAL_NO";
	public static final String ISSUER_DN = "ISSUER_DN";
	public static final String CERT_ID_OID = "CERT_ID_OID";
	public static final String OCSP_URL = "OCSP_URL";
	public static final String OCSP_RESPONSE = "OCSP_RESPONSE";

	public static final String OCSP_CONNECTION_ERROR = "CONN_ERR";
	public static final String OCSP_VERIFICATION_ERROR = "VERIF_ERR";
	public static final String OCSP_UNKNOWN_HOST_ERROR = "UNKN_HOST";
	public static final String OCSP_UNDEFINED_ERROR = "UNDEF_ERR";
	public static final String OCSP_RESPONSE_REVOKED = "REVOKED";
	public static final String OCSP_RESPONSE_UNKNOWN = "UNKNOWN";
	public static final String OCSP_RESPONSE_INTERNAL_ERROR = "INT_ERR";
	public static final String OCSP_RESPONSE_MALFORMED_REQUEST = "MALFORMED_REQ";
	public static final String OCSP_RESPONSE_TRY_LATER = "TRY_LATER";
	public static final String OCSP_RESPONSE_SIG_REQUIRED = "SIG_REQUIRED";
	public static final String OCSP_RESPONSE_UNAUTHORIZED = "UNAUTHORIZED";

	// MBR_USER_FIELD_MAPPINGS Tablo Sabitleri
	public static final String CERT_CODE_OID = "12";
	public static final String AGENT_TYPE_OID = "2";
	public static final String OP_STAT = "3";
	public static final String REASON = "14";
	public static final String PORTAL_USER = "15";
	public static final String EGKS_USER = "16";

	public static final String MKK_KULLANICISI = "MKK";
	public static final String TCMB_KULLANICISI = "TCMB";
	public static final String KAMU_KULLANICISI = "SPK";
	public static final String TAKASBANK = "TVS";
	public static final String ARACI_KURULUS_ANA_YETKILISI = "AKA";
	public static final String ARACI_KURULUS_KULLANICISI = "AK";
	public static final String IHRACCI_ANA_YETKILISI = "IHRA";
	public static final String IHRACCI_KULLANICISI = "IHR";
	public static final String IVR_KULLANICISI = "IVR";
	public static final String WEB_KULLANICISI = "WEB";
	public static final String SMS_KULLANICISI = "SMS";
	public static final String OI_KULLANICISI = "OI";
	public static final String EKKLD_KULLANICISI = "EKKLD";
	public static final String EKKYS_KULLANICISI = "EKKYS";
	public static final String EKKUP_KULLANICISI = "EKKUP";
	public static final String EKK_KULLANICISI_DIGER = "EKKD";
	public static final String EKK_LD_ANA_KULLANICISI = "EKKLD_A";
	public static final String EKK_UP_ANA_KULLANICISI = "EKKUP_A";
	public static final String EKK_YS_ANA_KULLANICISI = "EKKYS_A";
	public static final String EKK_DIGER_ANA_KULLANICISI = "EKKD_A";
	public static final String SISTEM_KULLANICISI = "SYS";

	public static final String MERNIS = "MERNIS";
	public static final String MALIYE = "MALIYE";

	public static final String CERT_UNASSIGNED = "N";
	public static final String CERT_ASSIGNED = "Y";

	public static final String CERT_PASSIVE = "N";
	public static final String CERT_ACTIVE = "Y";

	// YT64 PURPOSE GROUP
	public static final String PURPOSE_YT64_CREATE = "ACCESS_CONTROL_YT64_CREATE";
	public static final String PURPOSE_YT64_DELETE = "ACCESS_CONTROL_YT64_DELETE";
	public static final String PURPOSE_YT64_APPROVE_CREATE = "ACCESS_CONTROL_YT64_APPROVE_CREATE";
	public static final String PURPOSE_YT64_APPROVE_DELETE = "ACCESS_CONTROL_YT64_APPROVE_DELETE";
	public static final String PURPOSE_YT64_CANCEL_CREATE = "ACCESS_CONTROL_YT64_CANCEL_CREATE";
	public static final String PURPOSE_YT64_CANCEL_DELETE = "ACCESS_CONTROL_YT64_CANCEL_DELETE";

	// YT78 DELETE USERS MBR_USER_AUTH_ENTRIES
	public static final String PURPOSE_YT78_DELETE_MBR_USER = "ACCESS_CONTROL_YT78_DELETE_MBR_USER";

	// SMS EMAIL
	public static final String SMS_GATEWAY_OKUNDU = "1";
	public static final String SMS_GATEWAY_GONDERILMEDI = "0";
	public static final String CHANNEL_EMAIL = "EMAIL";
	public static final String SMS_KEY_GENERATE_FALSE = "0";
	public static final int wrongCatchword = 10;

	// YT68 PURPOSE GROUP
	public static final String PURPOSE_XB_ACCESS_CONTROL_YT72_CHECK_CERTS = "XB_ACCESS_CONTROL_YT72_CHECK_CERTS";
	public static final String PURPOSE_YT72_OLD_CERT_VERIFY_ERROR_NOTIF = "YT72_OLD_CERT_VERIFY_ERROR_NOTIF";
	public static final String PURPOSE_YT72_WRONG_CERT_VERIFY_ERROR_NOTIF = "YT72_WRONG_CERT_VERIFY_ERROR_NOTIF";
	public static final String PURPOSE_XB_ACCESS_CONTROL_YT74_PROCESS_ON_HOLD_CERTS = "XB_ACCESS_CONTROL_YT74_PROCESS_ON_HOLD_CERTS";
	public static final String PURPOSE_YT70_CONTROL_MBRUSER_AGENTTYPE_COUNT = "YT70_CONTROL_MBRUSER_AGENTTYPE_COUNT";

	public static final String PURPOSE_EYATIRIMCI_UPDATE_INVESTOR_PASSWORD = "EYATIRIMCI_UPDATE_INVESTOR_PASSWORD";

	public static final String ISLEM_YAPAMAZ = "X";
	public static final String ISLEM_YAPABILIR = "Y";
	public static final String KULLANICI_PASIF = "N";


	public static final String PURPOSE_NOTIFY_OCSP_ERROR = "NOTIFY_OCSP_ERROR";

	public static final String PASSWORD_CHANGE_YES = "YES";
	public static final String PASSWORD_CHANGE_NO = "NO";

	public static final String PROCESS_TYPE_SERIAL = "S";
	public static final String PROCESS_TYPE_PARALLEL = "P";

	// YT14 sürecinde T ise Departman kontrolü yapılmaz, F ise yapılır
	public static final String BYPASS_YT94 = "BYPASS_YT94";
	
	public static final String TEMP_MKS_PASSWORD_TEMPLATE = "TEMP_MKS_PASSWORD";
	public static final String TEMP_MKS_PASSWORD_EMAIL_SUBJECT = "TEMP_MKS_PASSWORD_EMAIL_SUBJECT";
	public static final String YT26_MAX_MULTI_PRINT_PASSWORD_COUNT = "YT26_MAX_MULTI_PRINT_PASSWORD_COUNT";

	
	public static final String YT26_TYPE_SINGLE = "S";
	public static final String YT26_TYPE_MULTI = "M";

	// YT92
	public static final String GP_YT92_DAY_COUNT = "YT92_DAY_COUNT";
	public static final String PURPOSE_YT92_NOTIFY_EXPIRED_CERTIFICATES = "YT92_NOTIFY_EXPIRED_CERTIFICATES";
	
	// YT81
	public static final String YT81_DAY_COUNT = "YT81_DAY_COUNT";
	public static final String GP_OE_PASSWORD_TERMIN_DAYS = "GP_OE_PASSWORD_TERMIN_DAYS";
	public static final String PURPOSE_YT81_NOTIFY_EXPIRED_PASSWORDS = "YT81_NOTIFY_EXPIRED_PASSWORDS";
	
	// M080_errorCode
	public static final String EMRIN_DURUMU_BASKA_BIR_KULLANICI_TARAFINDAN_DEGISTIRILDI ="Emrin durumu baska bir kullanici tarafindan degistirildi.";
}