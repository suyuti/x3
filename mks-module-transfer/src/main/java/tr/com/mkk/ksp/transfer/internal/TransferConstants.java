/*
 * Created on 28.Nis.2004
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.transfer.internal;

/**
 * Kıymet Transferi Sabitlerinin bulunduğu sınıf.
 *
 */
public interface TransferConstants {

	public static final String KT_MSG_CHANNEL = "MSG_CHANNEL";
	public static final String KT_FROM_TVS = "FROM_TVS";
	public static final String KT_SENDER_REF = "KT_SENDER_REF";
	public static final String KT_CSV_MSG_CHANNEL = "CSV";

	public static final String KT_IN_NEW_TX = "CONFIRM_ONLY";
	public static final String KT_IN_EXISTING_TX = "NEW_ENTRY_AND_CONFIRM";

	public static final String KT_PRIVILAGE_OK = "PRIVILAGE_OK";

	public static final String KT_SERVICE_NAME = "SERVICE_NAME";

	public static final String KT_TRANSFER_TYPE = "TRANSFER_TYPE";
	public static final String KT_TRANSFER_REASON = "TRANSFER_REASON";
	public static final String KT_TRANSFER_BLOCKAGE_CODE = "BLOCKAGE_CODE";
	public static final String KT_TRANSFER_EXPIRY_DATE = "EXPIRY_DATE";
	public static final String KT_TRANSFER_PARTIAL_BLOCKAGE = "PARTIAL_BLOCKAGE";
	public static final String KT_TRANSFER_PARTIAL_TRANSFER = "PARTIAL_TRANSFER";
	public static final String KT_GUARANTEE_TRANSFER = "GUARANTEE_TRANSFER";
	public static final String KT_IMMEDIATE_TRANSFER = "IMMEDIATE_TRANSFER";
	public static final String KT_PRIORITY = "PRIORITY";
	public static final String KT_PARTIAL_COMPLETED = "COMPLETED_CANCEL";

	public static final String KT_SECURITY_MIC_CODE = "MIC";
	public static final String KT_SECURITY_ISIN_CODE = "ISIN";
	public static final String KT_SECURITY_ISIN_DESC = "ISIN_DESC";
	public static final String KT_SECURITY_ADD_DEF_CODE = "SEC_ADD_DEF_CODE";
	public static final String KT_PURCHASING_DATE = "PURCHASING_DATE";
	public static final String KT_PURCHASING_COST = "PURCHASING_COST";
	public static final String KT_SENDER_INV_TAX_NO = "SEND_INVS_TAX_NO";
	public static final String KT_TAX_RATE = "TAX_RATE";
	public static final String KT_TRANSFER_AMOUNT = "TRANSFER_AMOUNT";
	public static final String KT_EXECUTED_AMOUNT = "EXECUTED_AMOUNT";

	public static final String KT16_RELATED_OBJID = "RELATED_OBJID";
	public static final String KT16_RELATED_ACC_OBJID = "RELATED_ACC_OBJID";
	public static final String KT16_RELATED_SUB_ACC_OBJID = "RELATED_SUB_ACC_OBJID";

	public static final String KT_RELATED_MESSAGE_ID = "RELATED_MESSAGE_ID";
	public static final String KT_RELATED_MESSAGE_ORDER_NO = "RELATED_MESSAGE_ORDER_NO";
	public static final String KT_CORRECTION_MSG_ID = "CORRECTION_MSG_ID";
	public static final String KT_CORRECTION_ORDER_NO = "CORRECTION_ORDER_NO";

	public static final String KT_TRANSFER_DATE = "TRANSFER_DATE";
	public static final String KT_VALOR_DATE = "VALOR_DATE";

	public static final String KT_SECURITY_SENDER_MEMBER = "SENDER_MEMBER";
	public static final String KT_SECURITY_SENDER_MEMBER_ID = "SENDER_MEMBER_ID";
	public static final String KT_SECURITY_SDR_MEMBER_ID = "SDR_MEMBER_ID";
	public static final String KT_SECURITY_SDR_MEMBER_TITLE = "SDR_MEMBER_TITLE";
	public static final String KT_SECURITY_SENDER_MEMBER_REFERENCE = "SENDER_MEMBER_REF";
	public static final String KT_SECURITY_SENDER_INVESTOR_ACCOUNT_NUMBER = "SENDER_INVESTOR_ACC_NO";
	public static final String KT_SECURITY_SENDER_INVESTOR_SUB_ACCOUNT_NUMBER = "SENDER_INVESTOR_SUB_ACC_NO";
	public static final String KT_SECURITY_SENDER_INVESTOR_REFERENCE = "SENDER_INVESTOR_REF";
	public static final String KT_SECURITY_SENDER_INVESTOR_KEY = "SEC_SEND_INVS_KEY";
	public static final String KT_SECURITY_SENDER_MEMBER_DESCRIPTION = "SENDER_MEMBER_DESC";
	public static final String KT_SECURITY_SENDER_INVESTOR_DESCRIPTION = "SENDER_INVESTOR_DESC";
	public static final String KT_SECURITY_RECEIVER_MEMBER_ID = "RCV_MEMBER_ID";
	public static final String KT_SECURITY_RECEIVER_MEMBER_TITLE = "RCV_MEMBER_TITLE";
	public static final String KT_SECURITY_RECEIVER_INVESTOR_REFERENCE = "RCV_INVESTOR_REF";
	public static final String KT_SECURITY_RECEIVER_INVESTOR_ACCOUNT_NO = "RCV_INVESTOR_ACC_NO";
	public static final String KT_SECURITY_RECEIVER_INVESTOR_SUB_ACCOUNT_NO = "RCV_INVESTOR_SUB_ACC_NO";
	public static final String KT_SECURITY_RECEIVER_INVESTOR_NAME = "RCV_INVESTOR_NAME";
	public static final String KT_SECURITY_RECEIVER_INVESTOR_SURNAME = "RCV_INVESTOR_SURNAME";
	public static final String KT_SECURITY_RECEIVER_INVESTOR_TITLE = "RCV_INVESTOR_TITLE";
	public static final String KT_SECURITY_RECEIVER_INVESTOR_REGISTRATION_NUMBER = "RCV_INVESTOR_REG_NO";

	public static final String KT_STRATEGY_FROM_MEMBER_CODE = "applyingMemberCode";
	public static final String KT_STRATEGY_FOR_MEMBER_CODE = "appliedMemberCode";
	public static final String KT_STRATEGY_DOG_TRANSFER_POLICY = "DirectSecurityTransferAcceptanceStrategy";
	public static final String KT_STRATEGY_DOG_TRANSFER_CONTROL_STRATEGY = "DirectSecurityTransferAcceptanceMethodCheckStrategy";
	public static final String KT_STRATEGY_DOG_OP_LIMIT = "TransactionLimit";
	public static final String KT_STRATEGY_KUO_TRANSFER_POLICY = "CounterPartyApprovedSecurityTransferAcceptenceStrategy";
	public static final String KT_STRATEGY_KUO_TRANSFER_CONTROL_STRATEGY = "CounterPartyApprovedSecurityTransferAcceptanceMethodCheckStrategy";
	public static final String KT_STRATEGY_NAMESURNAME_VISIBLE = "DisplayMyCustomersNameInfoStrategy";
	public static final String KT_STRATEGY_KUG_TRANSFER_POLICY = "CounterPartyEnteredSecurityTransferAcceptenceStrategy";
	public static final String KT_STRATEGY_MIX_TRANSFER_POLICY = "MixedSecurityTransferAcceptenceStrategy";

	public static final String KT_FIRST_EXECUTION_TIME = "FIRST_EXECUTION_TIME";
	public static final String KT_LAST_EXECUTION_TIME = "LAST_EXECUTION_TIME";

	// DEFAULT DEĞERLER
	public static final String KT_DEFAULT_PRIORITY = "50";
	public static final String KT_DEFAULT_CSD_PRIORITY = "0";

	// KT EMİR TİPLERİ
	public static final String KT_NEW_ORDER = "N";

	// MESAJLA ILGILI ORTAK BILGILER
	public static final String MESSAGE_SENDER_USER = "SENDER";
	public static final String MESSAGE_SENDER_USER_TYPE = "SENDER_TYPE";
	public static final String MESSAGE_SENDER_MEMBER_CODE = "SENDER_MEMBER";
	public static final String MESSAGE_SENDER_REFERENCE = "SENDER_REFERENCE";

	public static final String MESSAGE_PURPOSE = "PURPOSE";
	public static final String MESSAGE_MESSAGE_ID = "MESSAGE_ID";

	public static final String MESSAGE_MESSAGE_OID = "MESSAGE_OID";
	public static final String MESSAGE_TYPE_CODE = "TYPE";

	public static final String MESSAGE_FUNCTION_OID = "MSG_FUNCTION_OID";

	public static final String CHECK_FLAG = "CHECK_FLAG";
	public static final String CHECK_FLAG_IS_TRUE = "1";
	public static final String CHECK_FLAG_IS_FALSE = "0";

	// KULLANICININ ISLEMIN IKINCI ASMASI ICIN YETKISI OLUP OLMADIGI
	// PARAMETRELERI
	public static final String KT_PROCESS_TO_END_AUTH_FLAG = "KT_PROCESS_TO_END_AUTH_FLAG";
	public static final String PROCESS_TO_END_FLAG_IS_TRUE = "1";
	public static final String PROCESS_TO_END_FLAG_IS_FALSE = "0";

	public static final String KT_STATUE_TYPE = "STATUE_TYPE";

	public static final String KT_BUTTON = "BUTTON";

	public static final String KT_PARTIAL_TRANSFER_YES = "1";
	public static final String KT_PARTIAL_TRANSFER_NO = "0";

	public String EK_TANIM_BAGLAM = "B";

	// KT10 PURPOSE GROUP
	public static final String PURPOSE_NEW_TRANSFER = "NEW_TRANS";
	public static final String PURPOSE_NEW_TRANSFER_KRD = "NEW_TRANS_CREDIT";
	public static final String PURPOSE_UPDATE_TRANSFER = "UPDATE_TRANS";
	public static final String PURPOSE_NEW_TRANS_TVS_NOTIF = "NEW_TRANS_TVS_NOTIF";

	// KT11 PURPOSE GROUP
	public static final String PURPOSE_TRANS_CANCEL_REQUEST = "NEW_CANCEL_REQUEST";

	// KT18 PURPOSE GROUP
	public static final String PURPOSE_FIRST_ACCEPT = "FIRST_ACCEPT_TRANS";
	public static final String PURPOSE_FIRST_REFUSE = "FIRST_REFUSE_TRANS";
	public static final String PURPOSE_SEND_TO_UPDATE = "SEND_TRANS_TO_UPDATE";
	public static final String PURPOSE_CANCEL = "CANCEL_TRANS";
	public static final String PURPOSE_ACCEPT = "ACCEPT_TRANS";
	public static final String PURPOSE_REFUSE = "REFUSE_TRANS";
	public static final String PURPOSE_SEND_TO_UPDATE_WHEN_ACCEPT_OR_REFUSE = "TRANS_UP_ACC";
	public static final String PURPOSE_CONFIRM_BETWEEN_MEMBERS_TRANS = "CONFIRM_BETWEEN_MEMBERS_TRANS";
	public static final String PURPOSE_CONFIRM_OUTSIDE_MEMBERS_TRANS = "CONFIRM_OUTSIDE_MEMBERS_TRANS";
	public static final String PURPOSE_CONFIRM_TRANS = "CONFIRM_TRANS";
	public static final String PURPOSE_NOTIFY_SEC_TRANS_BETWEEN_DIFFERENT_INVS = "NOTIFY_SEC_TRANS_BETWEEN_DIFFERENT_INVS";
	// TVS Notif
	public static final String PURPOSE_ACCEPT_TRANS_TVS_NOTIF = "ACCEPT_TRANS_TVS_NOTIF";
	public static final String PURPOSE_FIRST_ACCEPT_TRANS_TVS_NOTIF = "FIRST_ACCEPT_TRANS_TVS_NOTIF";
	public static final String PURPOSE_CANCEL_TRANS_TVS_NOTIF = "CANCEL_TRANS_TVS_NOTIF";

	// KT19 ISSUER CONFIRMATION PURPOSE GROUP
	public static final String PURPOSE_ISSUER_CONFIRM_TRANS = "ISSUER_CONFIRM_TRANS";
	public static final String PURPOSE_ISSUER_REJECT_TRANS = "ISSUER_REJECT_TRANS";
	public static final String PURPOSE_BROKERAGE_CANCEL_TRANS = "BROKERAGE_CANCEL_TRANS";
	public static final String PURPOSE_ISS_CONFIRM_REQUESTS = "ISS_CONFIRM_REQUEST";
	public static final String PURPOSE_ISS_RECEIVER_CANCEL_TRANS = "ISS_RECEIVER_CANCEL_TRANS";

	// KARSI UYENIN ONAYINA DUSEN ISLEMLERLE ILGILI YAPILAN BILDIRIMLER ICIN
	// MESAJ ISLEVLERI
	public static final String PURPOSE_REQUEST_TRANSFER = "REQUEST_TRANSFER";
	public static final String PURPOSE_REQUEST_TRANSFER_TVS_NOTIF = "REQUEST_TRANSFER_TVS_NOTIF";
	public static final String PURPOSE_REQUEST_CANCEL_TRANSFER = "REQUEST_CANCEL_TRANSFER";
	public static final String PURPOSE_CANCELLED_REQUEST_TRANSFER = "CANCELLED_REQUEST_TRANSFER";

	// KT70 PURPOSE GROUP
	public static final String PURPOSE_INSERT_ACCEPT_STR_MBR = "CHANGE_TRANS_STRATEGIES";

	// KT72 PURPOSE GROUP
	public static final String PURPOSE_NEW_DIRECT_TRANS_EXCEPTION = "ADD_DIRECT_TRANS_EXCEPTION";
	public static final String PURPOSE_CANCEL_DIRECT_TRANS_EXCEPTION = "CANCEL_DIRECT_TRANS_EXCEPTION";

	// KT82 PURPOSE GROUP
	public static final String PURPOSE_GRANT_TRANSFER_PRIVILAGE = "GRANT_TRANSFER_PRIVILAGE";
	public static final String PURPOSE_REVOKE_TRANSFER_PRIVILAGE = "REVOKE_TRANSFER_PRIVILAGE";

	public static final String KT_NO_NOTIFICATION = "NO_NOTIFICATION";

	public static final String GENERAL_PARAM_SEC_TRANS_TIME = "SEC_TRANS_TIME_PARAM";
	public static final String GENERAL_PARAM_KT10CSV_EXECUTE_SERIAL = "KT10CSV_EXECUTE_SERIAL";

	// DIRECT_TRANS_LAST_EXECUTION_TIME
	public static final String DIRECT_TRANS_LAST_EXECUTION_TIME = "DIRECT_TRANS_LAST_EXECUTION_TIME";

	public final static String GENERAL_PARAM_KT131_SEC_CLASS_CODE = "KT131_SEC_CLASS_CODE";
	public final static String GENERAL_PARAM_KT10_SEC_TYPE_CODE = "KT10_SEC_TYPE_CODE";

	public static final String FIRST_PAGE = "FIRST";
	public static final String NEXT_PAGE = "NEXT";
	public static final String PREV_PAGE = "PREV";
	public static final String LAST_PAGE = "LAST";

	public static final String KT10_PAGE_SIZE = "50";
	public static final String KT11_PAGE_SIZE = "100";
	public static final String KT16_PAGE_SIZE = "50";
	
	public static final String TRANSFER_REASON_CODE_TTP = "13";
	
	public static final String F072_ERROR_CODE_PARAM = "F072_ERROR_CODE_PARAM";
	
	public static final String PURPOSE_NOTIFY_SEC_TRANS_FOR_YTM = "NOTIFY_SEC_TRANS_FOR_YTM";
	
	public static final String GP_CSV_IS_SERIAL_FOR_KT92 = "CSV_IS_SERIAL_FOR_KT92";
	
	public static final String GP_YTM_REGISTRY_NO = "YTM_REGISTRY_NO";

	public static final String ACCOUNT_NO_TATMKK  = "TATMKK";
}
