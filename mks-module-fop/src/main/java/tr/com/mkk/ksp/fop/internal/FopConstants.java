package tr.com.mkk.ksp.fop.internal;

/**
 * Free of Payments (FOP) Sabitlerinin bulunduğu sınıf.
 * 
 * @author ug-mks
 */
public interface FopConstants {

	/**
	 * OP_STATS public static final String OP_STAT_GR = "GR";
	 */
	public static final String OP_STAT_GR = "GR";

	public static final String OP_STAT_IG = "IG";
	public static final String OP_STAT_ON = "ON";
	public static final String OP_STAT_DO = "DO";
	public static final String OP_STAT_DG = "DG";
	public static final String OP_STAT_IP = "IP";
	public static final String OP_STAT_IO = "IO";

	public static final String CB_FLAG_C = "C";
	public static final String CB_FLAG_B = "B";

	public static final String KT_MSG_CHANNEL = "MSG_CHANNEL";
	public static final String KT_FROM_TVS = "FROM_TVS";
	public static final String KT_SENDER_REF = "KT_SENDER_REF";
	public static final String KT_CSV_MSG_CHANNEL = "CSV";

	// DEFAULT DEĞERLER
	public static final String KT_DEFAULT_PRIORITY = "50";
	public static final String KT_DEFAULT_CSD_PRIORITY = "0";

	// KULLANICININ ISLEMIN IKINCI ASMASI ICIN YETKISI OLUP OLMADIGI
	// PARAMETRELERI
	public static final String KT_PROCESS_TO_END_AUTH_FLAG = "KT_PROCESS_TO_END_AUTH_FLAG";
	public static final String PROCESS_TO_END_FLAG_IS_TRUE = "1";
	public static final String PROCESS_TO_END_FLAG_IS_FALSE = "0";

	/**
	 * FOP purposes
	 */
	public static final String PURPOSE_NEW_FOP_TRANSFER = "NEW_FOP_TRANS";
	public static final String PURPOSE_NEW_FOP_TRANSFER_MT578NEWM = "NEW_FOP_TRANS_MT578NEWM";
	public static final String PURPOSE_NEW_FOP_TRANSFER_MT578REMO = "NEW_FOP_TRANS_MT578REMO";
	public static final String PURPOSE_NEW_FOP_TRANSFER_MT578CANC = "NEW_FOP_TRANS_MT578CANC";
	public static final String PURPOSE_NEW_FOP_TRANSFER_MT548INST = "NEW_FOP_TRANS_MT548INST";
	public static final String PURPOSE_NEW_FOP_TRANSFER_MT548CAST = "NEW_FOP_TRANS_MT548CAST";
	public static final String PURPOSE_NEW_FOP_TRANSFER_MT544MT546 = "NEW_FOP_TRANS_MT544MT546";
	public static final String PURPOSE_EXT_INCOMING_MT535NEWM = "EXT_INCOMING_MT535NEWM";
	public static final String PURPOSE_APPROVE_FOP_TRANSFER = "APPROVE_FOP_TRANS";
	public static final String PURPOSE_CANCEL_FOP_TRANSFER = "CANCEL_FOP_TRANS";
	public static final String PURPOSE_PARAMETER_UPDATE = "PARAMETER_UPDATE";
	public static final String PURPOSE_PARAMETER_APPROVE = "PARAMETER_APPROVE";
	public static final String PURPOSE_PARAMETER_CANCEL = "PARAMETER_CANCEL";
	public static final String PURPOSE_UPDATE_ENTRY_FOP_TRANSFER = "UPDATE_ENTRY_FOP_TRANS";
	public static final String PURPOSE_CANCEL_ENTRY_FOP_TRANSFER = "CANCEL_ENTRY_FOP_TRANS";
	public static final String FOP_PURPOSE_MT548_UNMATCH = "MT548UNMATCH";
	public static final String FOP_PURPOSE_MT548_MATCH = "MT548MATCH";
	public static final String FOP_PURPOSE_MT578_ALLEGEMENT = "MT578ALLEGEMENT";
	public static final String FOP_PURPOSE_KTE22_MATCHING_ENGINE = "FOP_KTE22_MATCHING_ENGINE";

	public static final String FOP_PURPOSE_MT546SETTLE = "MT546SETTLE";
	public static final String FOP_PURPOSE_MT544SETTLE = "MT544SETTLE";
	public static final String FOP_PURPOSE_MT548_SETT_CANCEL = "MT548SETTCANCEL";
	public static final String FOP_PURPOSE_NEW_TOCREATE_INSTRUCT = "FOP_TOCREATE_INSTRUCT";
	public static final String FOP_PURPOSE_MT548_CANCEL = "MT548CANCEL";
	public static final String FOP_PURPOSE_MT540_NEW = "MT540NEWM";
	public static final String FOP_PURPOSE_MT542_NEW = "MT542NEWM";
	public static final String FOP_PURPOSE_MT548_REJECT = "MT548REJT";
	public static final String FOP_PURPOSE_MT548_CANCEL_REJECT = "MT548CREJT";
	public static final String FOP_PURPOSE_MT548_REJECT_SVE = "MT548REJT_SVE";
	public static final String FOP_PURPOSE_MT548_CANCEL_REJECT_SVE = "MT548CREJT_SVE";
	public static final String PURPOSE_MT548_MATCH_SVE = "MT548MATCH_SVE";
	public static final String PURPOSE_MT548_UNMATCH_SVE = "MT548UNMATCH_SVE";
	public static final String PURPOSE_MT578_ALLEGEMENT_SVE = "MT578ALLEGEMENT_SVE";
	public static final String FOP_PURPOSE_MT548_CANCEL_SVE = "MT548CANCEL_SVE";
	public static final String FOP_PURPOSE_MT545SETTLE_SVE = "MT545SETTLE_SVE";
	public static final String FOP_PURPOSE_MT547SETTLE_SVE = "MT547SETTLE_SVE";
	public static final String FOP_PURPOSE_MT542_NEW_SVE = "MT542NEWM_SVE";
	public static final String FOP_PURPOSE_MT540NEWM_EXT = "MT540NEWM_EXT";
	public static final String FOP_PURPOSE_MT542NEWM_EXT = "MT542NEWM_EXT";
	public static final String FOP_PURPOSE_MT540CANC_EXT = "MT540CANC_EXT";
	public static final String FOP_PURPOSE_MT542CANC_EXT = "MT542CANC_EXT";
	public static final String FOP_PURPOSE_APPROVE_EXT_CANCEL = "APPROVE_EXT_CANCEL";
	public static final String FOP_PURPOSE_BS80_TRANSFER_NOTIFICATION = "FOP_BS80_TRANSFER_NOTIFICATION";
	public static final String PURPOSE_MT535_BALANCE_NOTIF_FROM_MKK = "MT535_BALANCE_NOTIF_FROM_MKK";

	public static final String CANCEL_VALUE = "CANS";
	public static final String CANCEL_INST_VALUE = "CANI";

	public static final String STAT_ACTIVE = "A";

	public static final String FOP_SETTLED_NOTIF_00 = "00";

	public static final String GENERAL_PARAM_MT548_T2S = "MT548_T2S";
	public static final String GENERAL_PARAM_MT578_T2S = "MT578_T2S";
	public static final String MT548_T2S_TRUE = "1";
	public static final String MT578_T2S_TRUE = "1";

	public static final String BS80_PARAM_FOP_ORDER_OID = "FOP_ORDER_OID";
	public static final String BS80_PARAM_FOP_MATCHED_ORDER_OID = "FOP_MATCHED_ORDER_OID";
	public static final String BS80_PARAM_MATCHED_FOP_ORDER_OID = "MATCHED_FOP_ORDER_OID";
	public static final String BS80_PARAM_TRANSACTION_DATE = "TRANSACTION_DATE";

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

	public static final String KT_SECURITY_SENDER_MEMBER = "SENDER_MEMBER";

	public static final String KT_NO_NOTIFICATION = "NO_NOTIFICATION";

	public final static String GENERAL_PARAM_KT131_SEC_CLASS_CODE = "KT131_SEC_CLASS_CODE";

}
