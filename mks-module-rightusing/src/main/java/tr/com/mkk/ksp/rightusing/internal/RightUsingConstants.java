package tr.com.mkk.ksp.rightusing.internal;

import java.math.BigDecimal;

import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.cache.CacheUtil;

public class RightUsingConstants {

	public static final String PURPOSE_HK45 = "HK45_ISIN_SET_ACTIVE_PURPOSE";

	// PURPOSE GROUP
	public static final String PURPOSE_HK18_COUPON_UPDATE_FAILURE = "HK18_COUPON_UPDATE_FAILURE";
	public static final String PURPOSE_CANCEL_APPROVED_RIGHT_USING_INFO = "CANCEL_APPROVED_RU_INFO"; // DURUM
																										// KODU
																										// 10
																										// OLAN
																										// ISLEMLERIN
																										// IPTAL
																										// EDILMESINDE
	public static final String PURPOSE_UPDATE_RU_INFO_ENTRY = "UPDATE_RU_INFO_ENTRY";
	public static final String PURPOSE_HK24_NEW = KSPConstants.PURPOSE_HK_NEW_ALLOTMENT_RESPONSE;// "NEW_ALLOTMENT_RESPONSE";
	public static final String PURPOSE_HK24_APPROVE = "APPROVE_ALLOTMENT_RESPONSE";
	public static final String PURPOSE_HK24_CANCEL = "CANCEL_ALLOTMENT_RESPONSE";
	public static final String PURPOSE_HK24_UPDATE = KSPConstants.PURPOSE_HK_UPDATE_ALLOTMENT_RESPONSE;// "UPDATE_ALLOTMENT_RESPONSE";
	public static final String PURPOSE_HK28_NEW_CSV = "NEW_ALLOTMENT_RESPONSE_MKK_CSV";
	public static final String PURPOSE_HK28_NEW = "NEW_ALLOTMENT_RESPONSE_MKK";
	public static final String PURPOSE_HK28_NEW_ALLOTMENT_RESPONSE_NOTIF = "NEW_ALLOTMENT_RESPONSE_NOTIF";
	public static final String PURPOSE_HK28_UPDATE = "UPDATE_ALLOTMENT_RESPONSE_MKK";
	public static final String PURPOSE_HK28_APPROVE = "APPROVE_ALLOTMENT_RESPONSE_MKK";
	public static final String PURPOSE_HK28_CANCEL = "CANCEL_ALLOTMENT_RESPONSE_MKK";
	public static final String PURPOSE_NEW_MAHSUP_UW_INV = "NEW_PASS_DEDUCTION";
	public static final String PURPOSE_CANCEL_MAHSUP_UW_INV = "CANCEL_PASS_DEDUCTION";
	public static final String PURPOSE_NEW_PAY_IPTALI = "NEW_USD";
	public static final String PURPOSE_APPROVE_PAY_IPTALI = "APPROVE_USD";
	public static final String PURPOSE_CANCEL_PAY_IPTALI = "CANCEL_USD";
	public static final String PURPOSE_HK18_BATCH = "XB_HK18_BATCH";
	public static final String PURPOSE_HK20_BATCH = "XB_HK20_BATCH";
	public static final String PURPOSE_HK22_BATCH = "XB_HK22_BATCH";
	public static final String PURPOSE_HK52_BATCH = "XB_HK52_BATCH";
	public static final String PURPOSE_HK66_BATCH = "XB_HK66_BATCH";
	public static final String PURPOSE_HK128_BATCH = "XB_HK128_BATCH";
	public static final String PURPOSE_HK129_BATCH = "XB_HK129_BATCH";
	public static final String PURPOSE_HK118_BATCH = "XB_HK118_BATCH";
	public static final String PURPOSE_NEW_DIVIDENT_PAYMENT = "NEW_DIVIDEND_PAYMENT";
	public static final String PURPOSE_CANCEL_DIVIDENT_PAYMENT = "CANCEL_DIVIDEND_PAYMENT";
	public static final String PURPOSE_CONFIRM_DIVIDENT_PAYMENT = "CONFIRM_DIVIDEND_PAYMENT";
	public static final String PURPOSE_EARLY_DIVIDEND_REQUEST = "EARLY_DIVIDEND_REQUEST";
	public static final String PURPOSE_NEW_SEC_RU_WP_INVS_MT565NEWM = "NEW_SEC_RU_WP_INVS_MT565NEWM";
	public static final String PURPOSE_MT567CPRC = "MT567CPRC";
	public static final String PURPOSE_MT567EPRC = "MT567EPRC";
	public static final String PURPOSE_MT567REJT = "MT567REJT";

	// HK14 Purpose Group
	public static final String PURPOSE_NEW_RU_INFO = "NEW_RU_INFO";
	public static final String PURPOSE_APPROVE_RU_INFO_ENTRY = "APPROVE_RU_INFO_ENTRY";
	public static final String PURPOSE_CANCEL_RU_INFO_ENTRY = "CANCEL_RU_INFO_ENTRY";
	public static final String PURPOSE_UPDATE_RU_INFO_IHR = "UPDATE_RU_INFO_IHR";
	public static final String PURPOSE_APPROVE_RU_INFO_ENTRY_MAIL = "APPROVE_RU_INFO_ENTRY_MAIL";

	// HK15 Purpose Group
	public static final String PURPOSE_ACCEPT_RU_INFO_ENTRY = "ACCEPT_RU_INFO_ENTRY";
	public static final String PURPOSE_REFUSE_RU_INFO_ENTRY = "REFUSE_RU_INFO_ENTRY";
	public static final String PURPOSE_APPROVE_RU_INFO = "APPROVE_RU_INFO";
	public static final String PURPOSE_UPDATE_RU_INFO = "UPDATE_RU_INFO";
	public static final String PURPOSE_APPROVE_RU_INFO_DEC = "APPROVE_RU_INFO_DEC";
	public static final String PURPOSE_APPROVE_RU_INFO_SQU = "APPROVE_RU_INFO_SQU";

	// HK58 Purpose Group
	public static final String PURPOSE_NEW_DISTINCTION_REQUEST = "NEW_DISTINCTION_REQUEST";

	// HK59 Purpose Group
	public static final String PURPOSE_DISTINCTION_REQUEST_APPROVE = "DISTINCTION_REQUEST_APPROVE";
	public static final String PURPOSE_DISTINCTION_REQUEST_CANCEL = "DISTINCTION_REQUEST_CANCEL";
	public static final String PURPOSE_DISTINCTION_REQUEST_UPDATE = "DISTINCTION_REQUEST_UPDATE";
	public static final String PURPOSE_DISTINCTION_REQUEST_CANCEL_NOTIFICATION = "DISTINCTION_REQUEST_CANCEL_NOTIFICATION";

	// HK50
	public static final String PURPOSE_DIVIDENT_PAYMENT_NOT_PAID_ENTRY = "DIVIDENT_PAYMENT_NOT_PAID_ENTRY";

	// HK51
	public static final String PURPOSE_DIVIDENT_PAYMENT_NOT_PAID_APPROVE = "DIVIDENT_PAYMENT_NOT_PAID_APPROVE";
	public static final String PURPOSE_DIVIDENT_PAYMENT_NOT_PAID_CANCEL = "DIVIDENT_PAYMENT_NOT_PAID_CANCEL";

	// HK60 Purpose Group
	public static final String PURPOSE_DISTINCTION_REQUEST_ACCEPT = "DISTINCTION_REQUEST_ACCEPT";
	public static final String PURPOSE_DISTINCTION_REQUEST_CONFIRM = "DISTINCTION_REQUEST_CONFIRM";
	public static final String PURPOSE_HK60_NOTIF_FOR_PL = "HK60_NOTIF_FOR_PL";
	public static final String PURPOSE_DISTINCTION_REQUEST_REFUSE = "DISTINCTION_REQUEST_REFUSE";
	public static final String PURPOSE_DISTINCTION_REQUEST_REFUSE_NOTIFICATION = "DISTINCTION_REQUEST_REFUSE_NOTIFICATION";

	public static final String PURPOSE_HK56_NEW_GROSS_DIVIDEND_REQUEST = "NEW_GROSS_DIVIDEND_REQUEST";
	public static final String PURPOSE_HK56_CANCEL_GROSS_DIVIDEND_REQUEST = "CANCEL_GROSS_DIVIDEND_REQUEST";
	public static final String PURPOSE_HK56_CONFIRM_GROSS_DIVIDEND_REQUEST = "CONFIRM_GROSS_DIVIDEND_REQUEST";
	public static final String PURPOSE_HK56_CONFIRM_GROSS_DIVIDEND_REQUEST_CSV = "CONFIRM_GROSS_DIVIDEND_REQUEST_CSV";
	public static final String PURPOSE_HK25_NEW = "NEW_APPROVED_ALLOTMENT_CANCEL";
	public static final String PURPOSE_HK25_APPROVE = "APROVE_APPROVED_ALLOTMENT_CANCEL";
	public static final String PURPOSE_HK25_CANCEL = "CANCEL_APPROVED_ALLOTMENT_CANCEL";

	// HK63 PURPOSE LIST
	public static final String PURPOSE_HK63_ADD_CANCEL_ENTER = "HK63_ADD_CANCEL_ENTER";
	public static final String PURPOSE_HK63_ADD_CANCEL_APPROVE = "HK63_ADD_CANCEL_APPROVE";
	public static final String PURPOSE_HK63_ADD_CANCEL_CANCEL = "HK63_ADD_CANCEL_CANCEL";

	// HK62 PURPOSE LIST
	public static final String PURPOSE_HK62_ADD_ENTER = "HK62_ADD_ENTER";
	public static final String PURPOSE_HK62_ADD_APPROVE = "HK62_ADD_APPROVE";
	public static final String PURPOSE_HK62_ADD_CANCEL = "HK62_ADD_CANCEL";

	// HK70 PURPOSE LIST
	public static final String PURPOSE_HK70_UPDATE_ENTER = "HK70_UPDATE_ENTER";
	public static final String PURPOSE_HK72_UPDATE_APPROVE = "HK72_UPDATE_APPROVE";
	public static final String PURPOSE_HK72_UPDATE_CANCEL = "HK72_UPDATE_CANCEL";

	// HK46 NOTIFICATION PURPOSE LIST
	public static final String PURPOSE_HK46_VR_SHARE_DELS_NOTIF = "VR_SHARE_DELS_NOTIF";
	public static final String PURPOSE_HK46_STOCK_SHARE_DELS_NOTIF = "STOCK_SHARE_DELS_NOTIF";
	public static final String PURPOSE_HK46_OST_A_SHARE_DELS_NOTIF = "OST_A_SHARE_DELS_NOTIF";
	public static final String PURPOSE_HK46_OST_K_SHARE_DELS_NOTIF = "OST_K_SHARE_DELS_NOTIF";

	// HK76,78 PURPOSE LIST
	public static final String PURPOSE_HK76_NEW_JOINT_INFO = "HK76_NEW_JOINT_INFO";
	public static final String PURPOSE_HK78_APPROVE_JOINT_INFO = "HK78_APPROVE_JOINT_INFO";
	public static final String PURPOSE_HK78_CANCEL_JOINT_INFO = "HK78_CANCEL_JOINT_INFO";
	public static final String PURPOSE_HK78_DELETE_JOINT_INFO = "HK78_DELETE_JOINT_INFO";

	// HK75 PURPOSE
	public static final String PURPOSE_HK75_BATCH = "XB_HK75_BATCH";
	// COUPON GROUP
	public static final String TEMETTU_KUPON = "T";
	public static final String RUCHAN_KUPON = "R";

	public static final String YURT_ICI = "YI";
	public static final String YURT_DISI = "YD";

	// OP_STAT GROUP
	public static final String GIRIS = "GR";
	public static final String ILK_GIRIS = "IG";
	public static final String IPTAL = "IP";
	public static final String ONAY = "ON";
	public static final String INQUEUE = "QB";
	public static final String HATALI = "HT";
	public static final String GIRIS_ONAY = "GO";
	public static final String KABUL_GIRIS = "KG";
	public static final String KABUL_RED = "KR";
	public static final String KABUL_ONAY = "KO";
	public static final String KABUL_IPTAL = "KI";
	public static final String KAYIT_TARIHI_ISLEMLERI_YAPILDI = "OL";
	public static final String ISLEM_TARIHI_ISLEMLERI_YAPILDI = "OK";
	public static final String R_USER_IS_OK = "OK";
	static final String RUCHAN_GROUP_CODE = "R";
	public static final String MAHSUP_EDILDI = "ME";
	public static final String IADE = "IA";
	public static final String STATE_GIRIS = "G";
	public static final String SILME_ONAY = "SO";
	public static final String KAYIT_TARIHI_HATALI = "EC";
	public static final String ISLEM_TARIHI_HATALI = "ET";
	

	// KANAL GROUP
	public static final String KANAL = "KANAL";
	public static final String KANAL_TUM_HESAPLARI_KULLAN = "KANAL_TUM_HESAPLARI_KULLAN";
	public static final String KANAL_CSV = "CSV";

	// MISCELLANEOUS
	public static final int ADD_DEF_REF_START = 3; // Ek tanimin 3ncu
													// karakterinden itibaren
													// addDef referans numarasi
													// baslar. degisme
													// ihtimaline karsilik sabit
													// olarak tanimlandi.
	public static final String RIGHT_USING_ADD_DEF = "X";
	public static final String YASAK = "Y";
	public static final String X = "X";// intifa tanimli ek tanimlarda intifa
										// harici ek tanim bulunurken 2nci
										// karakter X ise 2nci karakter ek
										// tanimdan cikarilir islemi var. bu
										// islemde X yerine baska bir harf
										// kullanilacak olursa degisiklik
										// gerektiren yerleri kolay bulabilmek
										// icin tanimlandi.
	public static final String defaultCurrency4HK24 = CacheUtil.getGeneralParamByKeyCode("HK_DEFAULT_CURRENCY").getKeyValue();// KSPConstants.YTL;

	public static final String NAMA = "N";
	public static final String HAMILINE = "H";
	public static final String DIST_FLAG_F = "F";
	public static final String DIST_FLAG_T = "T";

	public static final String AKTIF = "A";
	public static final String PASIF = "P";

	public static final int PAGE_SIZE = 250;
	public static final String nextPage = "NEXT";
	public static final String prevPage = "PREV";
	public static final String firstPage = "FIRST";
	public static final String lastPage = "LAST";
	public static final String search = "SEARCH";

	// HK50 PAYMENT TYPES
	public static final String HAVALE = "H";
	public static final String EFT = "E";
	public static final String talep_iptal = "DC";

	public static final BigDecimal DEFAULT_INSTRUCTION_PRIORITY = new BigDecimal("50");
	public static final BigDecimal HKTVB_PRIORITY = new BigDecimal("5");
	public static final BigDecimal HKIPH_PRIORITY = new BigDecimal("1");
	public static final BigDecimal HKIPT_PRIORITY = new BigDecimal("20");
	public static final BigDecimal FARK_HKIPH_PRIORITY = new BigDecimal("2");
	public static final BigDecimal FARK_HKIPT_PRIORITY = new BigDecimal("22");
	public static final BigDecimal FARK_ORCHT_PRIORITY = new BigDecimal("2");
	public static final BigDecimal FARK_ORIPT_PRIORITY = new BigDecimal("22");
	public static final int decimalPointsForRatio = 5;
	public static final int decimalPointsForAmount = 3;
	public static final int decimalPointsForCash = 2;

	static final int maxAmountLengthBeforePoint = 20;
	public static final int maxAmountLengthAfterPoint = 3;

	public static final String exitHcReason = "BEDELLI RUCHAN CIKIS";
	public static final String exitPlReason = "BEDELLI";

	public static final String sermayeAvansiEvet = "E";
	public static final String sermayeAvansiHayir = "H";

	// RP252 Constants
	public static final String SEC_TRANSFORMATION = "ST";
	public static final String RIGHT_USING = "RU";

	// HK58 DISTINCT DIVIDENT REQUEST REASONS
	public static final String BRUT_TEMETTU_TALEBININ_ILETILMEMIS_OLMASI = "A";
	public static final String YATIRIMCIYA_AIT_KIMLIK_TIPININ_TUZEL_OLMAMASI = "B";
	public static final String HESABIN_MUSTEREK_OLMASI = "C";
	public static final String YABANCI_DAR_MUKELLEF_FONA_IKTISAP_EDILMIS_KIYMETLER = "D";
	public static final String CIFTE_VERGIYI_ONLEME_ANLASMASI = "E";

	// HK49 Control Parameters
	public static final String STARTED = "S";
	public static final String FINISHED = "F";
	public static final String ERROR = "E";

	public static final String EVET = "E";

	// PROCESS_TYPE GROUP
	public static final String processTypeHK24 = "HK24";
	public static final String processTypeHK28 = "HK28";

	public static final String ERKEN_TAHSIL_PERIYODIK_DONUSUM_CIKIS = "ERKEN TAHSIL PERIYODIK DONUSUM CIKIS";
	public static final String ERKEN_TAHSIL_PERIYODIK_DONUSUM_GIRIS = "ERKEN TAHSIL PERIYODIK DONUSUM GIRIS";

	// HK62 Control parameters
	public static final String EARLY_DIV_PAYMENT_DEMAND_ENTRY = "DE";
	public static final String IHRACCI = "IH";
	public static final String AK_ADD_DEF_CODE = "AK";
	public static final String A_ADD_DEF_CODE = "A";
	public static final String X_CHAR = "X";

	// mesajla ilgili gelen common bilgiler..
	public static final String MSG_CHANNEL_CSV = "CSV";
	public static final String MSG_CHANNEL = "MSG_CHANNEL";
	public static final String MESSAGE_SENDER_USER = "SENDER";
	public static final String MESSAGE_SENDER_USER_TYPE = "SENDER_TYPE";
	public static final String MESSAGE_SENDER_MEMBER_CODE = "SENDER_MEMBER";
	public static final String MESSAGE_SENDER_REFERENCE = "SENDER_REFERENCE";
	public static final String MESSAGE_PURPOSE = "PURPOSE";
	public static final String MESSAGE_MESSAGE_ID = "MESSAGE_ID";
	public static final String MESSAGE_CSV = "CSV";
	public static final String MESSAGE_MESSAGE_OID = "MESSAGE_OID";
	public static final String MESSAGE_SEQUENCE_NO = "MESSAGE_SEQUENCE_NO";
	public static final String MESSAGE_MSG_FUNCTION_OID = "MSG_FUNCTION_OID";

	public static final String DB_SCRIPT_RUN_SUCCEEDED = "S";
	public static final String OLD_BALANCE_DETAILS_SCRIPT = "OBD";
	public static final String SEC_RIGHT_CANDIDATES_SCRIPT = "SRC";

	public static final String KOMISYON_ALINDI = "E";
	public static final String KOMISYON_ALINMADI = "H";

	// HK78 OPERATION TYPES
	public static final String OP_TYPE_APPROVE = "APPROVE";
	public static final String OP_TYPE_CANCEL = "CANCEL";
	public static final String OP_TYPE_DELETE = "DELETE";

	public static final String PROCESS_TYPE_BEDELLI = "BL";
	public static final String PROCESS_TYPE_BEDELSIZ = "BS";
	public static final String PROCESS_TYPE_TEMETTU_GENEL = "TG";
	public static final String PROCESS_TYPE_TEMETTU_BRUT = "TB";
	public static final String PROCESS_TYPE_ORTAKLIK = "TO";

	public static final String PURPOSE_BIY_CA_INSERT_ERROR = "BIY_CA_INSERT_ERROR";
	public static final String PURPOSE_BIY_CA_UPDATE_ERROR = "BIY_CA_UPDATE_ERROR";
	public static final String PURPOSE_BIY_CA_CANCEL_STEP_ERROR = "BIY_CA_CANCEL_STEP_ERROR";
	public static final String PURPOSE_BIY_CA_CANCEL_PROCESS_ERROR = "BIY_CA_CANCEL_PROCESS_ERROR";
	public static final String PURPOSE_BIY_CA_UPDATE = "BIY_CA_UPDATE";
	public static final String PURPOSE_BIY_CA_UPDATE_MBR = "BIY_CA_UPDATE_MBR";
	public static final String PURPOSE_BIY_CA_STEP_CANCEL = "BIY_CA_STEP_CANCEL";
	public static final String PURPOSE_BIY_CA_PROCESS_CANCEL = "BIY_CA_PROCESS_CANCEL";
	public static final String MISSING_COUPON_COMM = "MISSING_COUPON_COMM";
	public static final String PURPOSE_STEP_CANCEL_EMAIL_BILDIRIM = "STEP_CANCEL_EMAIL_BILDIRIM";
	public static final String PURPOSE_STEP_UPDATE_EMAIL_BILDIRIM = "STEP_UPDATE_EMAIL_BILDIRIM";
	public static final String PURPOSE_PROCESS_CANCEL_EMAIL_BILDIRIM = "PROCESS_CANCEL_EMAIL_BILDIRIM";
	public static final String PURPOSE_ADD_SQUOUT_EXCEPTION = "ADD_SQUOUT_EXCEPTION";
	public static final String PURPOSE_DELETE_SQUOUT_EXCEPTION = "DELETE_SQUOUT_EXCEPTION";
	public static final String PURPOSE_APPROVE_SQUOUT_EXCEPTION = "APPROVE_SQUOUT_EXCEPTION";
	public static final String PURPOSE_CANCEL_SQUOUT_EXCEPTION = "CANCEL_SQUOUT_EXCEPTION";
	public static final String PURPOSE_SQU_OUT_EXC_MBR_NOTIF = "SQU_OUT_EXC_MBR_NOTIF";

	public static final String KAP4_PROCESS_TYPE_ADD = "A";
	public static final String KAP4_PROCESS_TYPE_UPDATE = "U";
	public static final String KAP4_PROCESS_TYPE_CANCEL = "C";

	public static final String KAP4_RU_INFO_DETAIL_WP = "KAP4_RU_INFO_DETAIL_WP";
	public static final String KAP4_RU_INFO_DETAIL_WOP = "KAP4_RU_INFO_DETAIL_WOP";
	public static final String KAP4_RU_INFO_DETAIL_WOPII = "KAP4_RU_INFO_DETAIL_WOPII";
	public static final String KAP4_RU_INFO_DETAIL_DIVIDENT = "KAP4_RU_INFO_DETAIL_DIVIDENT";
	public static final String KAP4_RU_INFO_DETAIL_DECREASE = "KAP4_RU_INFO_DETAIL_DECREASE";

	// PARAMS FOR KAP4 RU_INFOS

	public static final String KAP4_HK_PARAM_RU_INFO_OID = "RU_INFO_OID";
	public static final String KAP4_HK_PARAM_MBR_ID_OID = "MBR_ID_OID";
	public static final String KAP4_HK_PARAM_MBR_ID = "IHRACCI_UYE_KODU";
	public static final String KAP4_HK_PARAM_MBR_TITLE = "IHRACCI_UYE_UNVANI";
	public static final String KAP4_HK_PARAM_NEW_NOMINEE_BEARER = "NEW_NOMINEE_BEARER";
	public static final String KAP4_HK_PARAM_BANK_ACC_NO = "BANK_ACC_NO";
	public static final String KAP4_HK_PARAM_BANK_BRANCH_CODE = "BANK_BRANCH_CODE";
	public static final String KAP4_HK_PARAM_BANK_BRANCH_OID = "BANK_BRANCH_OID";
	public static final String KAP4_HK_PARAM_BANK_CODE = "BANK_CODE";
	public static final String KAP4_HK_PARAM_BANK_OID = "BANK_OID";
	public static final String KAP4_HK_PARAM_COUPON_NO = "COUPON_NO";
	public static final String KAP4_HK_PARAM_CURRENCY_CODE = "CURRENCY_CODE";
	public static final String KAP4_HK_PARAM_CURR_CODE_OID = "CURR_CODE_OID";
	public static final String KAP4_HK_PARAM_INC_AMOUNT = "INC_AMOUNT";
	public static final String KAP4_HK_PARAM_DIVIDEND_INC_AMOUNT = "DIVIDEND_INC_AMOUNT";
	public static final String KAP4_HK_PARAM_INTERNAL_INC_AMOUNT = "INTERNAL_INC_AMOUNT";
	public static final String KAP4_HK_PARAM_CAP_INC_DATE = "CAP_INC_DATE";
	public static final String KAP4_HK_PARAM_OP_STAT = "OP_STAT";
	public static final String KAP4_HK_PARAM_ISIN_MIC_OID = "ISIN_MIC_OID";
	public static final String KAP4_HK_PARAM_TRANS_DATE = "TRANS_DATE";
	public static final String KAP4_HK_PARAM_RU_ISIN_MIC_OID_WP = "RU_ISIN_MIC_OID_WP";
	public static final String KAP4_HK_PARAM_RU_ISIN_MIC_OID_WOP = "RU_ISIN_MIC_OID_WOP";
	public static final String KAP4_HK_PARAM_ISIN = "ISIN";
	public static final String KAP4_HK_PARAM_LAST_DATE = "LAST_DATE";
	public static final String KAP4_HK_PARAM_PRICE = "PRICE";
	public static final String KAP4_HK_PARAM_RATIO = "RATIO";
	public static final String KAP4_HK_PARAM_DIVIDEND_RATIO = "DIVIDEND_RATIO";
	public static final String KAP4_HK_PARAM_BRUT_RATIO = "BRUT_RATIO";
	public static final String KAP4_HK_PARAM_OTHER_RATIO = "OTHER_RATIO";
	public static final String KAP4_HK_PARAM_TEMETTU_RATIO = "TEMETTU_RATIO";
	public static final String KAP4_HK_PARAM_REF_OID = "REF_OID";
	public static final String KAP4_HK_PARAM_REF_NO = "REF_NO";
	public static final String KAP4_HK_PARAM_RUCHAN_ISIN_MIC_OID = "RUCHAN_ISIN_MIC_OID";
	public static final String KAP4_HK_PARAM_SWIFT_PEOCCESS_REF = "SWIFT_PEOCCESS_REF";
	public static final String KAP4_HK_PARAM_APPRECIATION_PROCEED = "APPRECIATION_PROCEED";
	public static final String KAP4_HK_PARAM_EMISSION_PREMIUM = "EMISSION_PREMIUM";
	public static final String KAP4_HK_PARAM_GROWTH_FUNDS = "GROWTH_FUNDS";
	public static final String KAP4_HK_PARAM_COST_INCREASED_FUND = "COST_INCREASED_FUND";
	public static final String KAP4_HK_PARAM_INFLATION_EQUITY_ADJUST = "INFLATION_EQUITY_ADJUST";
	public static final String KAP4_HK_PARAM_OTHER = "OTHER";
	public static final String KAP4_HK_PARAM_OTHER_CAPITAL_RESERVES = "OTHER_CAPITAL_RESERVES";
	public static final String KAP4_HK_PARAM_OTHER_PROFIT_RESERVES = "OTHER_PROFIT_RESERVES";
	public static final String KAP4_HK_PARAM_PROFIT_FOR_PERIOD = "PROFIT_FOR_PERIOD";
	public static final String KAP4_HK_PARAM_PROFIT_OF_PS_RP_SOLD = "PROFIT_OF_PS_RP_SOLD";
	public static final String KAP4_HK_PARAM_RETAINED_EARNINGS = "RETAINED_EARNINGS";
	public static final String KAP4_HK_PARAM_REVALUATION_FUND = "REVALUATION_FUND";
	public static final String KAP4_HK_PARAM_SPECIAL_FUNDS = "SPECIAL_FUNDS";
	public static final String KAP4_HK_PARAM_PROFIT_LAST_YEAR = "PROFIT_LAST_YEAR";
	public static final String KAP4_HK_PARAM_DEC_AMOUNT = "DEC_AMOUNT";
	public static final String KAP4_HK_PARAM_DEC_RATIO = "DEC_RATIO";
	public static final String KAP4_HK_PARAM_KAYIT_TARIHI = "KAYIT_TARIHI";
	public static final String KAP4_HK_PARAM_INSTALLMENT_NO = "INSTALLMENT_NO";
	public static final String KAP4_HK_PARAM_EVENT_ID = "EVENT_ID";
	public static final String KAP4_HK_PARAM_HAK_KULLANIM_TIPI = "HAK_KULLANIM_TIPI";
	public static final String KAP4_HK_PARAM_ANNOUNCEMENT_ID = "ANNOUNCEMENT_ID";
	public static final String KAP4_HK_PARAM_KAP_ZORUNLU_ALAN_BOSA_GUNCELLEME = "KAP_ZORUNLU_ALAN_BOSA_GUNCELLEME";
	public static final String KAP4_HK_PARAM_KAP_OBJECT_NOT_CHANGE = "KAP4_HK_PARAM_KAP_OBJECT_NOT_CHANGE";
	public static final String KAP4_HK_PARAM_SQU_OUT_NET_RATIO = "SQU_OUT_NET_RATIO";

	public static final String KAP4_SWIFT_PROCESS_REF_SORGULAMA = "KAP4_SWIFT_PROCESS_REF_SORGULAMA";

	public static final String KAP4_NOTIF_PURPOSE_KAP_YENI_KAYIT_EKLEME_MKK = "KAP_YENI_KAYIT_EKLEME_MKK";
	public static final String KAP4_NOTIF_PURPOSE_KAP_GUNCELLEME_MKK = "KAP_GUNCELLEME_MKK";
	public static final String KAP4_NOTIF_PURPOSE_KAP_ZORUNLU_ALAN_BOSA_GUNCELLEME_MKK = "KAP_ZORUNLU_ALAN_BOSA_GUNCELLEME_MKK";
	public static final String KAP4_NOTIF_PURPOSE_KAP_GERCEKLESEN_KAYIT_GUNCELLEME_MKK = "KAP_GERCEKLESEN_KAYIT_GUNCELLEME_MKK";
	public static final String KAP4_NOTIF_PURPOSE_KAP_IPTAL_MKK = "KAP_IPTAL_MKK";
	public static final String KAP4_NOTIF_PURPOSE_KAP_GERCEKLESEN_KAYIT_IPTAL_MKK = "KAP_GERCEKLESEN_KAYIT_IPTAL_MKK";
	public static final String KAP4_NOTIF_PURPOSE_KAP_GUNCELLEME_UYE = "KAP_GUNCELLEME_UYE";
	public static final String KAP4_NOTIF_PURPOSE_KAP_IPTAL_UYE = "KAP_IPTAL_UYE";

	public static final String RU_INFO_DETAIL_MAP_KEY_WITH_PRICE = "RuInfoWithPrice";
	public static final String RU_INFO_DETAIL_MAP_KEY_WITH_OUT_PRICE = "RuInfoWOPrice";
	public static final String RU_INFO_DETAIL_MAP_KEY_WITH_OUT_PRICE_II = "RuInfoWOPriceII";
	public static final String RU_INFO_DETAIL_MAP_KEY_CAP_DECREASE = "RuInfoCapDecrease";
	public static final String RU_INFO_DETAIL_MAP_KEY_DIVIDENT = "RuInfoDivident";
	public static final String RU_INFO_DETAIL_MAP_KEY_SQUEEZE_OUT = "SecRuSqueezeOut";

	public static final String SEQ_SEC_RUINFOS_RU_REFNO = "SEQ_SECRUINFOS_RUREFNO";
	
	// HK118, HK86
	public static final String PARAM_KEY_RU_INFO_OID 			= "RU_INFO_OID";
	public static final String PARAM_KEY_RU_CANDIDATE_OID 		= "RU_CANDIDATE_OID";
	public static final String PARAM_KEY_RU_DIV_NET_RATIO 		= "RU_DIV_NET_RATIO";
	public static final String PARAM_KEY_RU_DIV_GROSS_RATIO		= "RU_DIV_GROSS_RATIO";
	public static final String PARAM_KEY_UPDATE_SEC_RU_INFO		= "UPDATE_SEC_RU_INFO";
	public static final String GENERAL_PARAM_HK118_PACKAGE_SIZE = "HK118_PACKAGE_SIZE";
	public static final String PURPOSE_HK86_DOWNLOAD_AS_FILE 	= "HK86_DOWNLOAD_AS_FILE";
	public static final String PURPOSE_HK86_REPROCESS_FAILED_RECORD = "HK86_REPROCESS_FAILED_RECORD";
	
	// HK120, HK122
	public static final String PURPOSE_HK120_BATCH 					= "XB_HK120_BATCH";
	public static final String PURPOSE_HK122_BATCH 					= "XB_HK122_BATCH";
	public static final String GENERAL_PARAM_HK120_PACKAGE_SIZE 	= "HK120_PACKAGE_SIZE";
	public static final String GENERAL_PARAM_HK122_PACKAGE_SIZE 	= "HK122_PACKAGE_SIZE";
	public static final String ZERO 								= "0";
	
	public static final String PROCESS_TYPE_DESC_TEMETTU       = "Temettü";
	public static final String SEC_TYPE_DESC_OPEN              = "Açık";
	public static final String SEC_TYPE_DESC_CLOSE             = "Kapalı";
	
	public static final String PARAM_KEY_RU_AMOUNT     = "RU_AMOUNT";
	public static final String PARAM_KEY_RU_TYPE       = "RU_TYPE";
	public static final String PARAM_KEY_PAY_FLAG      = "PAY_FLAG";
	public static final String PARAM_KEY_TOTAL_PAYMENT = "TOTAL_PAYMENT";
	public static final String PARAM_KEY_TOTAL_NOT_PAY = "TOTAL_NOT_PAY";
	
	public static final String TRUE = "TRUE";
	public static final String FALSE = "FALSE";
	
	public static final String ACIK   = "A";
	public static final String KAPALI = "K";

	public static final String QUERY_PARAM_TRANS_OID     = "transOid";
	public static final String QUERY_PARAM_RU_MBR_ID_OID = "ruMbrIdOid";
	
	//US94
	public static final String JSON_PARAM_KEY_TOPLAM_TALIMAT = "toplamTalimat";
	public static final String JSON_PARAM_KEY_GERCEKLESEN_TALIMAT = "gerceklesenTalimat";
	public static final String JSON_PARAM_KEY_KALAN_TALIMAT = "kalanTalimat";
	public static final String JSON_PARAM_KEY_KALAN_KIYMET_SAYISI = "kalanKiymetSayisi";
	public static final String JSON_PARAM_KEY_KALAN_KAYIT_SAYISI = "kalanKayitSayisi";
	public static final String JSON_PARAM_KEY_ISLENMEYEN_KAYIT_SAYISI = "islenmeyenKayitSayisi";
	public static final String JSON_PARAM_KEY_ISLEM_ADI = "islemAdi";
	public static final String JSON_PARAM_KEY_KAYIT_SAYISI = "kayitSayisi";
	public static final String JSON_PARAM_KEY_ISIN = "isin";
	public static final String JSON_PARAM_KEY_SQL_REF = "sqlRef";
	public static final String JSON_PARAM_KEY_EK_TANIM = "ekTanim";
	public static final String JSON_PARAM_KEY_HK_QUERY_RESULTS = "hkQueryResults";
	public static final String JSON_PARAM_KEY_MESAJ_KODU = "mesajKodu";
	public static final String JSON_PARAM_KEY_GELIS_ZAMANI = "gelisZamani";
	public static final String JSON_PARAM_KEY_DURUM = "durum";
	public static final String JSON_PARAM_KEY_KALAN_BAKIYE_SAYISI = "kalanBakiyeSayisi";
	public static final String JSON_PARAM_KEY_DURUM_KODU = "durumKodu";
	                        
}