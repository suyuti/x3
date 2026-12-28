package tr.com.mkk.ksp.pon.internal;

/**
 * Halka Arz işlemlerinde kullanılan sabitler
 * 
 * @author vdogan
 * @ex-author cparlak
 * @ex-author abaser
 * 
 */
public interface PonConstants {
	// mesajla ilgili gelen common bilgiler..
	public static final String MESSAGE_SENDER_USER = "SENDER";
	public static final String MESSAGE_SENDER_USER_TYPE = "SENDER_TYPE";
	public static final String MESSAGE_SENDER_MEMBER_CODE = "SENDER_MEMBER";
	public static final String MESSAGE_PURPOSE = "PURPOSE";
	public static final String MESSAGE_TYPE_CODE = "TYPE";
	public static final String MESSAGE_XML = "XML";

	// Servic içinde kontrol edilsin mi ? edilmesin mi?
	public static final String CHECK_FLAG_IS_FALSE = "0";

	// HA10 Genel Parametreler
	public static final String GP_HA10_PUBOFF_SEC_CLASSES = "HA10_PUBOFF_SEC_CLASSES";
	public static final String GP_HA11_SEC_TYPES_KIS = "HA11_SEC_TYPES_KIS";
	public static final String GP_HA11_SEC_TYPES_YIHR = "HA11_SEC_TYPES_YIHR";
	public static final String PURPOSE_ACCEPT_PON_NOTIF_SPK = "ACCEPT_PON_NOTIF_SPK";
	public static final String PURPOSE_ACCEPT_PON_NOTIF_KG = "ACCEPT_PON_NOTIF_KG";

	// HA18 PURPOSE GROUP
	public static final String PURPOSE_NEW_UNKNOWN_TRANSFER = "NEW_UNKNOWN_TRANSFER";
	public static final String PURPOSE_CONFIRM_UNKNOWN_TRANSFER = "CONFIRM_UNKNOWN_TRANSFER";
	public static final String PURPOSE_CANCEL_UNKNOWN_TRANSFER = "CANCEL_UNKNOWN_TRANSFER";

	// HA16 PURPOSE GROUP
	public static final String PURPOSE_CANCEL_PON_TRANSFER_ENTRY = "CANCEL_PON_TRANSFER_ENTRY";
	public static final String PURPOSE_CANCEL_PON_TRANSFER_ENTRY_CONFIRM = "CANCEL_PON_TRANSFER_ENTRY_CONFIRM";
	public static final String PURPOSE_CANCEL_PON_TRANSFER_ENTRY_CANCEL = "CANCEL_PON_TRANSFER_ENTRY_CANCEL";

	// ----------------------------------
	// HA14 Mesaj fonksiyonları
	// ----------------------------------
	public static final String PURPOSE_NEW_PON_TRANSFER = "NEW_PON_TRANSFER";
	public static final String PURPOSE_CONFIRM_PON_TRANSFER = "CONFIRM_PON_TRANSFER";
	public static final String PURPOSE_CANCEL_PON_TRANSFER = "CANCEL_PON_TRANSFER";

	// HA12 PURPOSE GROUP
	public static final String PURPOSE_TRANSFER_TO_ISSUER_POOL_ACCOUNT_PON = "TRAN_TO_ISSUER_POOL_ACC_PON";
	public static final String PURPOSE_VR_PON_NOTIF = "VR_VDK_PON_NOTIF";
	public static final String PURPOSE_OST_OPEN_PON_NOTIF = "OST_A_PON_NOTIF";
	public static final String PURPOSE_OST_CLOSE_PON_NOTIF = "OST_K_PON_NOTIF";
	public static final String PURPOSE_MAIL_PON_NOTIF = "ACCEPT_PON_NOTIF";

	// HA10 PURPOSE GROUP
	public static final String PURPOSE_NEW_PON = "NEW_PON";
	public static final String PURPOSE_REFUSE_PON = "REFUSE_PON";
	public static final String PURPOSE_DELETE_PON = "DELETE_PON";
	public static final String PURPOSE_CONFIRM_PON = "CONFIRM_PON";
	public static final String PURPOSE_CONFIRM_PON_NOTIF = "CONFIRM_PON_NOTIF";
	public static final String PURPOSE_CANCEL_PON = "CANCEL_PON";
	public static final String PURPOSE_UPDATE_PON = "UPDATE_PON";
	public static final String PURPOSE_FIRST_REFUSE_PON = "FIRST_REFUSE_PON";
	public static final String PURPOSE_FIRST_ACCEPT_PON = "FIRST_ACCEPT_PON";
	public static final String PURPOSE_SPK_FIRST_REFUSE_PON = "FIRST_REFUSE_PON_SPK";
	public static final String PURPOSE_SPK_FIRST_ACCEPT_PON = "FIRST_ACCEPT_PON_SPK";
	public static final String PURPOSE_SPK_REFUSE_PON = "REFUSE_PON_SPK";
	public static final String PURPOSE_SPK_ACCEPT_PON = "ACCEPT_PON_SPK";
	public static final String PURPOSE_ACCEPT_PON = "ACCEPT_PON";

	// HA15 purpose
	public static final String PURPOSE_NEW_PON_DIST_ENTRY = "NEW_PON_DIST_ENTRY";
	public static final String PURPOSE_CANCEL_PON_DIST_ENTRY = "CANCEL_PON_DIST_ENTRY";
	public static final String PURPOSE_CONFIRM_PON_DIST_ENTRY = "CONFIRM_PON_DIST_ENTRY";
	public static final String PURPOSE_CANCEL_PON_DIST_ENTRY_CONFIRM = "CANCEL_PON_DIST_ENTRY_CONFIRM";

	// ----------------------------------
	// HA22 Mesaj fonksiyonları
	// ----------------------------------
	public static final String PURPOSE_HA22_CANCEL_NEW_PUB_OFF_TRANS_REQ = "CANCEL_NEW_PUB_OFF_TRANS_REQ";
	public static final String PURPOSE_HA22_CANCEL_APPROVE_PUB_OFF_TRANS_REQ = "CANCEL_APPROVE_PUB_OFF_TRANS_REQ";
	public static final String PURPOSE_HA22_CANCEL_FIRST_ENTER_PUB_OFF_TRANS_REQ = "CANCEL_FIRST_ENTER_PUB_OFF_TRANS_REQ";
	public static final String PURPOSE_HA22_CANCEL_FIRST_REJECT_PUB_OFF_TRANS_REQ = "CANCEL_FIRST_REJECT_PUB_OFF_TRANS_REQ";

	// HA28 PURPOSE
	public static final String PURPOSE_HA28_DISTRIBUTE_BONUS_FOR_CLOSED_ACCOUNTS = "HA28_DISTRIBUTE_BONUS_FOR_CLOSED_ACCOUNTS";

	// HA40 PURPOSE
	public static final String PURPOSE_HA40_OVERSEAS_EXP_LIMITS_IHR_GR = "OVERSEAS_EXP_LIMITS_IHR_GR";
	public static final String PURPOSE_HA40_OVERSEAS_EXP_LIMITS_IHR_ON = "OVERSEAS_EXP_LIMITS_IHR_ON";
	public static final String PURPOSE_HA40_OVERSEAS_EXP_LIMITS_IHR_IP = "OVERSEAS_EXP_LIMITS_IHR_IP";
	public static final String PURPOSE_HA40_OVERSEAS_EXP_LIMITS_MKK_KG = "OVERSEAS_EXP_LIMITS_MKK_KG";
	public static final String PURPOSE_HA40_OVERSEAS_EXP_LIMITS_MKK_KO = "OVERSEAS_EXP_LIMITS_MKK_KO";
	public static final String PURPOSE_HA40_OVERSEAS_EXP_LIMITS_MKK_IP = "OVERSEAS_EXP_LIMITS_MKK_IP";
	public static final String PURPOSE_HA40_OVERSEAS_EXP_LIMITS_MKK_IG = "OVERSEAS_EXP_LIMITS_MKK_IG";
	public static final String PURPOSE_HA40_OVERSEAS_EXP_LIMITS_MKK_IO = "OVERSEAS_EXP_LIMITS_MKK_IO";

	// Ekranla ilgili sabitler...
	public static final String PON_AURORA_BUTTON = "BUTTON";
	public static final String PON_AURORA_BUTTON_STATE_NEW_ENTRY = "NEW";
	public static final String PON_AURORA_BUTTON_STATE_DELETE = "DELETE";
	public static final String PON_AURORA_BUTTON_STATE_REFUSE = "REFUSE";
	public static final String PON_AURORA_BUTTON_STATE_FIRST_REFUSE = "FIRST_REFUSE";
	public static final String PON_AURORA_BUTTON_STATE_ACCEPT = "ACCEPT";
	public static final String PON_AURORA_BUTTON_STATE_FIRST_ACCEPT = "FIRST_ACCEPT";
	public static final String PON_AURORA_BUTTON_STATE_CONFIRMATION = "ACCEPT";
	public static final String PON_AURORA_BUTTON_STATE_CONFIRM = "CONFIRM";
	public static final String PON_AURORA_BUTTON_STATE_CANCEL = "CANCEL";
	public static final String PON_AURORA_BUTTON_STATE_UPDATE = "UPDATE";
	public static final String PON_AURORA_BUTTON_STATE_POOL_ACCOUNT_TRANSFER = "POOL";
	public static final String PON_AURORA_PURPOSE = "PURPOSE";
	public static final String PON_AURORA_HALKA_ARZ_TIPI = "HALKA_ARZ_TIPI";
	public static final String PON_AURORA_BUTTON_RED = "RED";
	public static final String PON_AURORA_BUTTON_IADE = "IADE";
	public static final String PON_AURORA_BUTTON_KABUL = "KABUL";
	public static final String PON_AURORA_BUTTON_ONAY = "ONAY";

	public static final String PON_AURORA_TABLE = "PON_AURORA_TABLE";
	public static final String PON_STATE = "PON_STATE";
	public static final String PON_ADDITIONAL_DEF_CODE = "PON_ADDITIONAL_DEF_CODE";
	public static final String PON_ISIN = "PON_ISIN";
	public static final String PON_ISIN_DESC = "PON_ISIN_DESC";
	public static final String PON_MIC = "PON_MIC";
	public static final String PON_ISSUER_MEMBER_CODE = "PON_ISSUER_MEMBER_CODE";
	public static final String PON_ISSUER_MEMBER_CODE_DESC = "PON_ISSUER_MEMBER_CODE_DESC";
	public static final String PON_ISSUER_ACCOUNT_NO = "PON_ISSUER_ACCOUNT_NO";
	public static final String PON_OFFER_REFERENCE_NUMBER = "PON_OFFER_REFERENCE_NUMBER";
	public static final String PON_ORDER_INDEX = "PON_ORDER_INDEX";
	public static final String PON_STATE_CODE = "PON_STATE_CODE";
	public static final String PON_ARACI_KURUM_KODU = "PON_MEMBER_CODE";
	public static final String PON_ARACI_KURUM_KODU_ACIKLAMA = "PON_MEMBER_CODE_DESC";
	public static final String PON_INVESTOR_ACCOUNT_NO = "PON_INVESTOR_ACCOUNT_NO";
	public static final String PON_DEMAND_NUMBER = "PON_DEMAND_NUMBER";
	public static final String PON_REFUSE_REASON = "REFUSE_REASON";

	public static final String PON_PROCESS_DATE = "PON_PROCESS_DATE";
	public static final String PON_PROCESS_DATE_BEGIN = "PON_PROCESS_DATE_BEGIN";
	public static final String PON_PROCESS_DATE_END = "PON_PROCESS_DATE_END";
	public static final String PON_LMT_ISSUE_LIMIT  = "LMT_ISSUE_LIMIT";

	public static final String PON_OFFER_AMOUNT = "PON_OFFER_AMOUNT";
	public static final String PON_OFFER_AMOUNT_SMALL = "PON_OFFER_AMOUNT_SMALL";
	public static final String PON_OFFER_AMOUNT_BIG = "PON_OFFER_AMOUNT_BIG";
	public static final String PON_BOARD_PRICE = "PON_BOARD_PRICE";
	public static final String PON_PAID_BOARD_PRICE = "PON_PAID_BOARD_PRICE";
	public static final String PON_CURR_DATE = "PON_CURR_DATE";

	public static final String PON_OP_TYPE = "PON_OP_TYPE";
	public static final String PON_EXPLANATION = "PON_EXPLANATION";

	public static final String PON_TRANSFER_NEW = "N";
	public static final String PON_TRANSFER_CANCEL = "X";

	public static final String FIELD_ADD_DEF_CODE_OID = "ADD_DEF_CODE_OID";
	public static final String FIELD_PON_OFFER_AMOUNT = "AMOUNT";
	public static final String FIELD_OP_CODE = "OP_CODE";
	public static final String FIELD_ISIN_MIC_OID = "ISINMIC";
	public static final String FIELD_PON_PROCESS_DATE = "PUB_PROCESS_DATE";

	public static final String PON_KAYDI_IHRAC = "H";
	public static final String PON_KAYDI_IHRAC_TEXT = "Kaydi İhraç";
	public static final String PON_TAHSISLI_KAYDI_IHRAC = "T";
	public static final String PON_TAHSISLI_KAYDI_IHRAC_TEXT = "Tahsisli Kaydi İhraç";
	public static final String PON_BIRLESME_IHRAC = "M";
	public static final String PON_BIRLESME_IHRAC_TEXT = "Birleşme İhraç ";
	public static final String PON_BOLUNME_IHRAC = "S";
	public static final String PON_BOLUNME_IHRAC_TEXT = "Bölünme İhraç";

	public static final String YURT_ICI = "YI";

	public static final String YURT_DISI = "YD";

	public static final String OP_STAT_CANCEL_ENTER = "GI";
	public static final String OP_STAT_CANCEL_APPROVE = "OI";

	public static final String OP_STAT_UPDATE = "GN";
	public static final String OP_STAT_CANCEL = "IP";
	public static final String OP_STAT_CONFIRM = "ON";
	public static final String OP_STAT_ACCEPT_CONFIRM = "KO";
	public static final String OP_STAT_UPDATE_MKK = "MG";
	public static final String OP_STAT_NEW = "GR";
	public static final String OP_STAT_DELETE = "X";

	// Promosyon Tipleri
	public static final String PROMOTION_TYPE_BONUS = "B";

	// Promosyon Talep Bonus Evet/Hayır
	public static final String BONUS_FLAG_EVET = "Y";
	public static final String BONUS_FLAG_HAYIR = "N";

	// promosyon istek talep tipi
	public static final String PROMOTION_REQUEST_TYPE_NORMAL = "N";
	public static final String PROMOTION_REQUEST_TYPE_DELETE = "D";

	// Promosyon sahibi talep durumu
	public static final String PROMOTION_REQUEST_FLAG_TRUE = "T";

	// HA24 - HA26 ekranlarıyla ilgili sabitler

	public static final String PROMO_AURORA_BUTTON_NEW = "NEW";
	public static final String PROMO_AURORA_BUTTON_DELETE = "DELETE";
	public static final String PROMO_AURORA_BUTTON_CONFIRM_NEW = "CONFIRM_NEW";
	public static final String PROMO_AURORA_BUTTON_CANCEL_NEW = "CANCEL_NEW";
	public static final String PROMO_AURORA_BUTTON_CONFIRM_DELETE = "CONFIRM_DELETE";
	public static final String PROMO_AURORA_BUTTON_CANCEL_DELETE = "CANCEL_DELETE";
	public static final String PROMO_AURORA_BUTTON_UPDATE = "UPDATE";
	public static final String PROMO_AURORA_TABLE = "LIST";

	public static final String PURPOSE_NEW_PROMO_REQUEST = "NEW_PROMO_REQUEST";
	public static final String PURPOSE_DELETE_PROMO_REQUEST = "DELETE_PROMO_REQUEST";

	public static final String PURPOSE_CONFIRM_NEW_PROMO_REQUEST = "CONFIRM_NEW_PROMO_REQUEST";
	public static final String PURPOSE_CONFIRM_DELETE_PROMO_REQUEST = "CONFIRM_DELETE_PROMO_REQUEST";
	public static final String PURPOSE_CANCEL_NEW_PROMO_REQUEST = "CANCEL_NEW_PROMO_REQUEST";
	public static final String PURPOSE_CANCEL_DELETE_PROMO_REQUEST = "CANCEL_DELETE_PROMO_REQUEST";

	public static final String HESAP_IHRACH = "IHRACH";
	public static final String PURPOSE_ADD_PROMOTION_DEF = "ADD_PROMOTION_DEF";
	public static final String PURPOSE_UPDATE_PROMOTION_DEF = "UPDATE_PROMOTION_DEF";
	public static final String PURPOSE_DELETE_PROMOTION_DEF = "DELETE_PROMOTION_DEF";
	public static final String PURPOSE_CONFIRM_PROMOTION_DEF = "CONFIRM_PROMOTION_DEF";
	public static final String PURPOSE_CANCEL_PROMOTION_DEF = "CANCEL_PROMOTION_DEF";
	public static final String PURPOSE_REFUSE_REFUSED_PD = "REFUSE_REFUSED_PD";
	public static final String PURPOSE_CONFIRM_REFUSED_PD = "CONFIRM_REFUSED_PD";
	public static final String PURPOSE_REFUSE_FIRST_ACCEPT_PD = "REFUSE_FIRST_ACCEPT_PD";
	public static final String PURPOSE_ACCEPT_PD = "ACCEPT_PD";
	public static final String PURPOSE_FIRST_REFUSE_PD = "FIRST_REFUSE_PD";
	public static final String PURPOSE_FIRST_ACCEPT_PD = "FIRST_ACCEPT_PD";
	public static final String PURPOSE_MKK_UPDATE = "MKK_UPDATE";

	public static final String SEQ_PROMOTION_REFERENCE = "SEQ_PROMOTION_REFERENCE";

	public static final String ORDER_INDEX = "1";
	
	public static final String HA10_DISCOUNTS_BY_SEC_CLASS_AND_MBR_TYPE = "HA10_DISCOUNTS_BY_SEC_CLASS_AND_MBR_TYPE";
	
	// HA46 Taşınmaz Teminat Sertifikaları
	
	public static final String SEQ_ALO_MKK_CODE_TM10 = "SEQ_ALO_MKK_CODE_TM10";
	public static final String ISIN_PARAM_VALUE_RECORD_STATUS = "41";
	public static final String DET_CLASS_CODE_TTS = "TTS";
	public static final String SEC_STAT_Y = "Y";
	public static final String SEC_BAN_STAT_N = "N";
	public static final String STATE_1 = "1";
	public static final String COMMISSION_STATE_N = "N";
	public static final String NEW_VALUE_TANIMLANDI = "TANIMLANDI";
	public static final String SOURCE_TYPE_4 = "4";
	public static final String GENERAL_PARAM_HA46_CFI_CODE = "HA46_CFI_CODE";
	public static final String GENERAL_PARAM_HA46_IHRACCI_UYE_KODU = "HA46_IHRACCI_UYE_KODU";
	public static final String PURPOSE_ACCEPT_PON_NOTIF_KG_YO = "ACCEPT_PON_NOTIF_KG_YO";
	public static final String PURPOSE_ACCEPT_PON_NOTIF_SPK_YO = "ACCEPT_PON_NOTIF_SPK_YO";
	public static final String PURPOSE_HA11_OST_SPK_YIHR = "HA11_OST_SPK_YIHR";
	public static final String PURPOSE_HA11_OST_SPK_KIS = "HA11_OST_SPK_KIS";
	public static final String PURPOSE_ACCEPT_PON_NOTIF_KG_KIS = "ACCEPT_PON_NOTIF_KG_KIS";
	public static final String PURPOSE_ACCEPT_PON_NOTIF_KG_YIHR = "ACCEPT_PON_NOTIF_KG_YIHR";
	
	//HA47
	public static final String OLD_ISSUE_LIMIT_NO_OID  = "OLD_ISSUE_LIMIT_NO_OID";
	public static final String NEW_ISSUE_LIMIT_NO  = "NEW_ISSUE_LIMIT_NO";
	public static final String PURPOSE_HA47_LMT_ISSUE_UPDATE = "HA47_LMT_ISSUE_UPDATE";
	public static final String PURPOSE_HA48_LMT_ISSUE_UPDATE_APPROVE = "HA48_LMT_ISSUE_UPDATE_APPROVE";

	//HA52
	public static final String ONAY 									= "O";
	public static final String IPTAL 									= "I";
	public static final String GENERAL_PARAM_HA52_ACC_CLASSES 			= "HA52_ACC_CLASSES";
	
	//HA 50
	public static final String SENDER_FLAG 							    = "S";
	public static final String PON_ACCOUNT_CLASS 					    = "5";
	public static final String ADD_DEF_CODE_A                           = "A";
	
	//RP506
	public static final String IS_HAPPENED_TRANSFER = "IS_HAPPENED_TRANSFER";
	public static final String IS_FAULTY            = "IS_FAULTY";
	
	
}
