package tr.com.mkk.ksp.generalassembly.internal;

public class GKConstants {

	public static final String GK_INFO_STATUS_CANCEL = "IP";
	public static final String GK_INFO_STATUS_CANCEL_DESC = "İptal";
	public static final String GK_INFO_STATUS_APPROVE_DESC = "Onay";

	public static final String GK_OP_STAT_GR = "GR";
	public static final String GK_OP_STAT_OS = "OS";
	public static final String GK_OP_STAT_GS = "GS";
	public static final String GK_OP_STAT_ON = "ON";
	public static final String GK_OP_STAT_IP = "IP";
	public static final String GK_OP_STAT_PT = "PT";
	public static final String FIELD_STATE = "STATE";
	public static final String FIELD_PLACE = "PLACE";
	public static final String FIELD_GK_TYPE = "GK_TYPE";
	public static final String FIELD_DEFINITION = "DEFINITION";
	public static final String FIELD_GEN_ASSL_START_DATE = "GEN_ASSL_START_DATE";
	public static final String FIELD_GEN_ASSL_START_TIME = "GEN_ASSL_START_TIME";
	public static final String GK_LAST_CHANGE_TIME = "GK_LAST_CHANGE_TIME";

	public static final String GUNCELLEME_ISLEMI = "GUNCELLEME";
	public static final String IPTAL_ISLEMI = "IPTAL";

	// GK10 PURPOSE GROUP
	public static final String PURPOSE_INSERT_GK_INFO = "INSERT_GK_INFO";
	public static final String PURPOSE_APPROVE_GK_INFO = "APPROVE_GK_INFO";
	public static final String PURPOSE_CANCEL_GK_INFO = "CANCEL_GK_INFO";
	public static final String PURPOSE_UPDATE_GK_INFO = "UPDATE_GK_INFO";
	public static final String CANCEL_ON_GK_INFO_ON_IPTAL = "CANCEL_ON_GK_INFO_ON_IPTAL";
	public static final String UPDATE_ON_GK_INFO_ON_GUNCELLEME = "UPDATE_ON_GK_INFO_ON_GUNCELLEME";
	public static final String CANCEL_ON_GK_INFO_AK = "CANCEL_ON_GK_INFO_AK";
	public static final String UPDATE_ON_GK_INFO_AK = "UPDATE_ON_GK_INFO_AK";

	// GK26 PURPOSE GROUP
	public static final String PURPOSE_GK26_BATCH = "XB_GK26_BATCH";
	public static final String PURPOSE_GK26_MKK = "GK_CONTROL_NOTIF_MKK";
	public static final String SUBJECT_GK26_NOTIFICATION = "Genel Kurul Tanımı Eksikliği";

	// GK24 PURPOSE GROUP
	public static final String GK24_GR_PURPOSE = "NEW_GK_CONTROL_INFO";
	public static final String GK24_ON_PURPOSE = "APPROVE_GK_CONTROL_INFO";
	public static final String GK24_IP_PURPOSE = "CANCEL_GK_CONTROL_INFO";

	public static final String NP = "NP";
	public final static String PROCESS_TYPE_CANCEL = "İptal";
	public final static String PROCESS_TYPE_UPDATE = "Güncelleme";
	public final static String FROM_SCREEN = "0";

	// GK TYPES
	public static final String GK_TYPE_SPCL = "3";
	public static final String GK_TYPE_XMET = "2";
	public static final String GK_TYPE_GMET = "1";
	public static final String GK_TYPE_SPCL_DESC = "İmtiyazlı";
	public static final String GK_TYPE_XMET_DESC = "Olağanüstü";
	public static final String GK_TYPE_GMET_DESC = "Olağan";

	// SWIFT NOTIF PURPOSES
	public static final String PURPOSE_MT564NEWM_MEET_GK = "MT564NEWM_MEET_GK";
	public static final String PURPOSE_MT564REPL_MEET_GK = "MT564REPL_MEET_GK";
	public static final String PURPOSE_MT564WITH_MEET_GK = "MT564WITH_MEET_GK";

	public static final String KAP4_SWIFT_PROCESS_REF_SORGULAMA = "KAP4_SWIFT_PROCESS_REF_SORGULAMA";
}