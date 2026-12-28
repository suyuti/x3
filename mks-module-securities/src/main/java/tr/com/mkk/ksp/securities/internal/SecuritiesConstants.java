package tr.com.mkk.ksp.securities.internal;

import java.math.BigDecimal;

import tr.com.mkk.ksp.common.intface.KSPConstants;

/**
 * Securities modül sınıfları tarafından kullanılacak olan sabit değişkenlerin tanımlandığı sınıf
 */

public class SecuritiesConstants {
	public static final int LOCK_RETRY_COUNT = 100;
	public static final int LOCK_RETRY_SLEEP = 1000; // miliseconds

	public static final String MSG_CHANNEL_CSV = "CSV";
	public static final String MSG_CHANNEL = "MSG_CHANNEL";

	public static final String PROCESS_TYPE_APPROVE = "APPROVE";
	public static final String PROCESS_TYPE_CANCEL = "CANCEL";

	// Intifa Talimat
	public static final String ITGRC_INST_CODE = "ITGRC"; // (İntifa Giriş
															// Kıymet Dönüşüm
															// Çıkış Talimatı)
	public static final String ITGRG_INST_CODE = "ITGRG"; // (İntifa Giriş
															// Kıymet Dönüşüm
															// Giriş Talimatı)
	public static final String ITIPC_INST_CODE = "ITIPC"; // (İntifa İptal
															// Kıymet Dönüşüm
															// Çıkış Talimatı)
	public static final String ITIPG_INST_CODE = "ITIPG"; // (İntifa İptal
															// Kıymet Dönüşüm
															// Giriş Talimatı)

	//
	public static final String STATUS_ACTIVE = "A";
	public static final String STATUS_DELETED = "D";
	//
	public static final String REC_STAT_AKTIF = "A";
	public static final String REC_STAT_PASIF = "P";
	//
	public static final String STAT_SILME_EKRAN = "SL";
	public static final String STAT_GIRIS = "GR";
	public static final String STAT_ONAY = "ON";
	public static final String STAT_GUNCELLEME = "GN";
	public static final String STAT_SILME = "GS"; // Silme onayı OS olur.
	public static final String STAT_IPTAL = "IP";
	public static final String STAT_GIRIS_IPTAL = "IG";
	public static final String STAT_ONAY_SILME = "OS";
	public static final String STAT_SILME_ONAY = "OS";
	public static final String STAT_SILME_GIRIS = "SG";
	public static final String STAT_SILME_IPTAL = "SI";
	public static final String STAT_GUNCELLEME_IPTAL = "GI";
	public static final String STAT_GUNCELLEME_ONAY = "GO";
	public static final String STAT_KABUL_ONAY = "KO";

	public static final String STAT_DUZELTME = "DZ";
	public static final String STAT_KUPUR_BOLME_GIRIS = "BG";
	public static final String STAT_KUPUR_BOLME_GUNCELLEME = "BD";
	public static final String STAT_KUPUR_BOLME_IPTAL = "BI";
	public static final String STAT_KUPUR_BOLME_ONAY = "BO";
	public static final String STAT_TABLO_GUNCEL_GIRIS = "GG";
	public static final String STAT_TABLO_GUNCEL_GUNCELLEME = "GD";
	public static final String STAT_TABLO_GUNCEL_IPTAL = "GI";
	public static final String STAT_TABLO_GUNCEL_ONAY = "GO";

	// mesajla ilgili gelen common bilgiler..
	public static final String MESSAGE_SENDER_USER = "SENDER";
	public static final String MESSAGE_SENDER_USER_TYPE = "SENDER_TYPE";
	public static final String MESSAGE_SENDER_MEMBER_CODE = "SENDER_MEMBER";
	public static final String MESSAGE_SENDER_REFERENCE = "SENDER_REFERENCE";

	public static final String MESSAGE_PURPOSE = "PURPOSE";
	public static final String MESSAGE_MESSAGE_ID = "MESSAGE_ID";

	public static final String MESSAGE_MESSAGE_OID = "MESSAGE_OID";
	public static final String MESSAGE_TYPE_CODE = "TYPE";

	public static final String MESSAGE_SEQUENCE_NO = "MESSAGE_SEQUENCE_NO";


	// Security Type

	public static final String SECURITY_TYPE_HAKLAR = "HK";
	public static final String SECURITY_TYPE_HISSE_SENEDI = "HS";
	public static final String SECURITY_TYPE_VADELI_ISLEMLER = "VP";
	public static final String SECURITY_TYPE_OPSIYON = "OP";
	public static final String SECURITY_TYPE_OSF = "OSF";
	public static final String SECURITY_TYPE_PSB = "PSB";
	public static final String SECURITY_TYPE_OBB = "OBB";
	public static final String SECURITY_TYPE_DBA = "DBA";
	public static final String SECURITY_TYPE_FON = "Fon";
	public static final String SECURITY_TYPE_BYF = "BYF";
	public static final String SECURITY_TYPE_SBB = "SBB";
	public static final String SECURITY_TYPE_SSB = "SSB";
	public static final String SECURITY_TYPE_KFT = "KFT";
	public static final String SECURITY_TYPE_KFB = "KFB";

	// CAPITAL TYPE
	public static final String KAYITLI_SERMAYE = "2";
	public static final String ESAS = "1";

	// Küpür Kaydileşme Durumu
	public static final String DEMATERIALIZATION_STAT_YES = "Y";
	public static final String DEMATERIALIZATION_STAT_NO = "N";
	public static final String DEMATERIALIZATION_STAT_UNKNOWN = "U";


	public static final String DESTRUCTION_STAT_YES = "Y";
	public static final String DESTRUCTION_STAT_NO = "N";

	public static final String PAYMENT_BAN_STAT_CANCEL = "I";

	// EK TANIMLA İLGİLİ SABİTLER
	public static final String ADD_DEF_CODE_PUBLICITY_OPEN = "Y";
	public static final String ADD_DEF_CODE_PUBLICITY_CLOSE = "N";
	public static final String ADD_DEF_CODE_PUBLICITY_X = "X";

	public static final String ADD_DEF_CODE_BAGLAM_VAR = "Y";
	public static final String ADD_DEF_CODE_BAGLAM_YOK = "N";

	public static final String ADD_DEF_CODE_HAMILINE = "H";
	public static final String ADD_DEF_CODE_NAMA = "N";

	public static final String ADD_DEF_CODE_INTIFA_YOK = "N";
	public static final String ADD_DEF_CODE_KN = "KN";

	// TAKAS GRUP KODLARI

	public static final String TAKAS_GRUP_CODE_RUCHAN = "R";
	public static final String TAKAS_GRUP_CODE_MAKBUZ = "MZ";
	public static final String TAKAS_GRUP_CODE_FON = "F";
	public static final String TAKAS_GRUP_CODE_IMTIYAZ = "I";
	public static final String TAKAS_GRUP_CODE_BORSAFON = "BF";

	public static final int ENDEKS_CODE_COLUMN = 1;
	public static final int ENDEKS_DESC_COLUMN = 2;
	public static final int ENDEKS_SEC_COLUMN = 0;

	// TM18 sabitleri
	public static final String TM18_SAVE_ISIN_ENDEKS = "S";
	public static final String TM18_UPDATE_ISIN_ENDEKS = "U";
	public static final String TM18_DELETE_ISIN_ENDEKS = "D";

	// TM10 PURPOSE GROUP
	public static final String PURPOSE_NEW_ISIN = "NEW_ISIN";

	public static final String PURPOSE_UPDATE_ISIN = "UPDATE_ISIN";
	public static final String PURPOSE_DELETE_MIC_ISIN = "DELETE_MIC_ISIN";
	public static final String PURPOSE_DELETE_ISIN = "DELETE_ISIN";
	public static final String PURPOSE_NEW_ISIN_ENDEKS = "NEW_ISIN_ENDEKS";
	public static final String PURPOSE_UPDATE_ISIN_ENDEKS = "UPDATE_ISIN_ENDEKS";
	public static final String PURPOSE_DELETE_ISIN_ENDEKS = "DELETE_ISIN_ENDEKS";

	// TM11 PURPOSE
	public static final String PURPOSE_APPROVE = "TM11_CODE_DESC_APPROVE";
	public static final String PURPOSE_CANCEL = "TM11_CODE_DESC_CANCEL";
	public static final String PURPOSE_TM11_VARANT_GUNCELLEME_ONAY = "TM11_VARANT_GUNCELLEME_ONAY";
	public static final String PURPOSE_STATEMENT_OF_MARKET_NOTIF = "STATEMENT_OF_MARKET_NOTIF";
	public static final String PURPOSE_STATEMENT_OF_MARKET_UPDATE_NOTIF = "STATEMENT_OF_MARKET_UPDATE_NOTIF";
	public static final String PURPOSE_STATEMENT_OF_MARKET_CHANGE_NOTIF = "STATEMENT_OF_MARKET_CHANGE_NOTIF";
	public static final String PURPOSE_TM11_OST_VDK_APPROVE_NOTIF = "TM11_OST_VDK_APPROVE";
	public static final String PURPOSE_EMAIL_APPROVE = "TM11_ISIN_MAIL_NOTIF";

	// TM12 PURPOSE GROUP
	public static final String PURPOSE_TM12_NEW_ISIN = "TM12_NEW_ISIN";
	public static final String PURPOSE_TM12_UPDATE_ISIN = "TM12_UPDATE_ISIN";
	public static final String PURPOSE_TM12_DELETE_ISIN = "TM12_DELETE_ISIN";
	public static final String PURPOSE_TM12_DELETE_MIC_ISIN = "TM12_DELETE_MIC_ISIN";

	// TM14 PURPOSE GROUP
	public static final String PURPOSE_NEW_ADDDEF = "NEW_ADDDEF";
	public static final String PURPOSE_UPDATE_ADDDEF = "UPDATE_ADDDEF";
	public static final String PURPOSE_DELETE_ADDDEF = "DELETE_ADDDEF";

	// TM132 PURPOSE GROUP
	public static final String PURPOSE_DELETE_TM132 = "ENGINE_ISINS_MICS_DELETE";
	public static final String PURPOSE_UPDATE_TM132 = "ENGINE_ISINS_MICS_UPDATE";
	public static final String PROCESS_EIM_DELETE = "DELETE";
	public static final String PROCESS_EIM_UPDATE = "UPDATE";

	// TM136 PURPOSE GROUP
	public static final String PURPOSE_DELETE_TM136 = "TM136_DIBS_PRICE_DELETE";
	public static final String PURPOSE_UPDATE_TM136 = "TM136_DIBS_PRICE_UPDATE";
	public static final String PURPOSE_ENTRY_TM136 = "TM136_DIBS_PRICE_ENTRY";
	
	// TM138 PURPOSE GROUP

	public static final String PURPOSE_DELETE_TM138 = "TM138_ISIN_TRANSACTION_FACTOR_DELETE";
	public static final String PURPOSE_UPDATE_TM138 = "TM138_ISIN_TRANSACTION_FACTOR_UPDATE";
	public static final String PURPOSE_ENTRY_TM138 = "TM138_ISIN_TRANSACTION_FACTOR_ENTRY";
	
	// TM16 PURPOSE GROUP
	public static final String PURPOSE_UPDATE_DENOMINATION = "UPDATE_DENOMINATION";

	public static final String PURPOSE_TM16_ENTRY = "KUPUR_GUNCELLEME_GIRIS";
	public static final String PURPOSE_TM16_APP_CAN = "KUPUR_GUNCELLEME_ONAY_IPTAL";
	public static final String PURPOSE_TM16_UPDATE = "KUPUR_GUNCELLEME_DUZELTME";

	public static final String UPDATE_DENOMINATION_PURPOSE = "SECURITIES_UPDATE_DENOMINATION";

	public static final String PURPOSE_TM16_UPDATE_ALL_ENTRY = "TOPLU_GUNCELLEME_GIRIS";
	public static final String PURPOSE_TM16_UPDATE_ALL_APP_CAN = "TOPLU_GUNCELLEME_ONAY_IPTAL";
	public static final String PURPOSE_TM16_UPDATE_ALL_UPDATE = "TOPLU_GUNCELLEME_DUZELTME";

	public static final String DEMATERILIZATION_STAT_UPDATE_NOTIF = "DEMATERILIZATION_STAT_UPDATE_NOTIF";

	// TM20
	public static final String LBL_SEQUENCE = "sequence";
	public static final String VAL_SEQ_DENOMENTRY_REF_NO = "SEQ_DENOMENTRY_REF_NO";

	// TM48 PURPOSE GROUP
	public static final String PURPOSE_NEW_PRICE = "NEW_PRICE";
	public static final String PURPOSE_UPDATE_PRICE = "UPDATE_PRICE";
	public static final String PURPOSE_DELETE_PRICE = "DELETE_PRICE";
	public static final String PURPOSE_APPROVE_PRICE = "APPROVE_PRICE";
	public static final String PURPOSE_CANCEL_PRICE = "CANCEL_PRICE";

	// TM22 Küpür Giriş Onay/Iptal
	public static final String KUPUR_GIRIS = "GR";

	// Denomination Log Durumları
	public static final String LOG_PURPOSE_KUPUR_BOLME = "KB";

	public static final String LOG_PURPOSE_GUNCELLEME = "GN";
	public static final String LOG_PURPOSE_KUPUR_IMHA = "KI";
	public static final String LOG_PURPOSE_KUPUR = "KO";
	public static final String LOG_PURPOSE_KUPUR_YTM = "KY";

	public static final String LOG_STATUS_ACTIVE = "A";
	public static final String LOG_STATUS_PASIF = "P";

	// TM66-68

	public static final String PURPOSE_NEW_OST_INFO = "NEW_OST_INFO";
	public static final String PURPOSE_UPDATE_OST_INFO = "UPDATE_OST_INFO";
	public static final String PURPOSE_APPROVE_OST_INFO = "APPROVE_OST_INFO";
	public static final String PURPOSE_CANCEL_OST_INFO = "CANCEL_OST_INFO";
	public static final String PURPOSE_TM48_CSV_MAIL = "TM48_CSV_MAIL";
	public static final String OP_STAT_ENTRY = "GR";
	public static final String OP_STAT_APPROVE = "ON";
	public static final String OP_STAT_CANCEL = "IP";
	public static final String OP_STAT_GUNCELLEME_GIRIS = "GN";
	public static final String OP_STAT_SILME_GIRIS = "SG";
	public static final String OP_STAT_KABUL_ONAY = "KO";
	public static final String OP_STAT_KABUL_GIRIS = "KG";
	public static final String OP_STAT_RED_GIRIS = "RG";
	public static final String OP_STAT_RED_ONAY = "RO";
	public static final String OP_TYPE_DESC = "T";
	public static final String OP_TYPE_UPDATE = "D";
	public static final String OP_TYPE_P = "P";
	public static final String OP_TYPE_A = "A";
	public static final String OP_STAT_ENTRY_CANCEL = "IG";
	public static final String DISCOUNTED_INTEREST = "I";
	public static final String FIXED_INTEREST = "S";
	public static final String VARIABLE_INTEREST = "D";
	public static final String OST_UPDATE = "UPDATE";
	public static final String OST_NEW = "NEW";
	public static final String OST_LOAD = "LOAD";
	public static final String PURPOSE_NEW_DBA_INFO = "NEW_DBA_INFO";
	public static final String PURPOSE_UPDATE_DBA_INFO = "UPDATE_DBA_INFO";
	public static final String PURPOSE_APPROVE_DBA_INFO = "APPROVE_DBA_INFO";
	public static final String PURPOSE_CANCEL_DBA_INFO = "CANCEL_DBA_INFO";
	public static final String DBA_UPDATE = "UPDATE";
	public static final String DBA_NEW = "NEW";
	public static final String DBA_LOAD = "LOAD";
	public static final String DUZELTME = "Düzeltme";

	public static final String GENERAL_PARAM_TM66_COLLATERAL_SEC_TYPE = "TM66_COLLATERAL_SEC_TYPE";
	public static final String GENERAL_PARAM_TM66_MEMBER_LIST = "TM66_MEMBER_LIST";
	public static final String GENERAL_PARAM_TM66_STOCK_MARKET_TRADING_ORDER_EDITABLE = "STOCK_MARKET_TRADING_ORDER";
	public static final String GENERAL_PARAM_BR_MEETING_DATE_OPTIONAL_SEC_TYPES = "BR_MEETING_DATE_OPTIONAL_SEC_TYPES";
	

	// TM26-28
	public static final String PURPOSE_NEW_VARANT_INFO = "NEW_VARANT_ENTRY";
	public static final String PURPOSE_UPDATE_VARANT_INFO = "UPDATE_VARANT_ENTRY";
	public static final String PURPOSE_APPROVE_VARANT_INFO = "APPROVE_VARANT";
	public static final String PURPOSE_CANCEL_VARANT_INFO = "CANCEL_VARANT";
	public static final String VARANT_APPROVE = "APPROVE";
	public static final String VARANT_CANCEL = "CANCEL";
	public static final String VARANT_UPDATE = "UPDATE";
	public static final String VARANT_NEW = "NEW";
	public static final String VARANT_LOAD = "LOAD";
	public static final String KIYMET_ODEME = "KO";
	public static final String NAKIT_KIYMET_ODEME = "NK";
	public static final String NAKIT_ODEME = "NO";
	public static final String PURPOSE_TM28_VARANT_TANIMLAMA_GUNCELLEME_ONAY = "TM28_VARANT_TANIMLAMA_GUNCELLEME_ONAY";

	// TM72-73

	public static final String PURPOSE_NEW_SEC_NOMINEE_BEARER = "NEW_SEC_NOMINEE_BEARER";
	public static final String PURPOSE_APPROVE_SEC_NOMINEE_BEARER = "APPROVE_SEC_NOMINEE_BEARER";
	public static final String PURPOSE_CANCEL_SEC_NOMINEE_BEARER = "CANCEL_SEC_NOMINEE_BEARER";
	public static final String NEVI_OP_STAT_ENTRY = "GR";
	public static final String NEVI_OP_STAT_APPROVE = "ON";
	public static final String NEVI_OP_STAT_CANCEL = "IP";

	public static final String NEVI_OP_STAT_PASIVE = "P";
	public static final String NEVI_OP_STAT_ACTIVE = "A";

	// TM74

	public static final String PURPOSE_NEW_SEC_TRANSFER_EXEMPT = "SEC_TRANSF_EXEMPT_ENTRY";
	public static final String PURPOSE_APPROVE_SEC_TRANSFER_EXEMPT = "APPROVE_SEC_TRANSF_EXEMPT_ENTRY";
	public static final String PURPOSE_CANCEL_SEC_TRANSFER_EXEMPT = "CANCEL_SEC_TRANSF_EXEMPT_ENTRY";
	public static final String SEC_TRANSFER_EXEMPT_OP_STAT_ENTRY = "GR";
	public static final String SEC_TRANSFER_EXEMPT_OP_STAT_APPROVE = "ON";
	public static final String SEC_TRANSFER_EXEMPT_OP_STAT_CANCEL = "IP";

	// TM75
	public static final String PURPOSE_NEW_INVESTOR_EXEMPT = "NEW_INVESTOR_EXEMPT";
	public static final String PURPOSE_APPROVE_INVESTOR_EXEMPT = "APPROVE_INVESTOR_EXEMPT";
	public static final String PURPOSE_CANCEL_INVESTOR_EXEMPT = "CANCEL_INVESTOR_EXEMPT";

	// TM78-79
	public static final String PURPOSE_ENTRY_CSV_DENOMINATION_DESTRUCTION = "DENOMINATION_DESTRUCTION_ENTRY_CSV";
	public static final String PURPOSE_ENTRY_DENOMINATION_DESTRUCTION = "DENOMINATION_DESTRUCTION_ENTRY";
	public static final String PURPOSE_APPROVE_DENOMINATION_DESTRUCTION = "ACCEPT_DENOMINATION_DESTRUCTION";
	public static final String PURPOSE_CANCEL_DENOMINATION_DESTRUCTION = "CANCEL_DENOMINATION_DESTRUCTION";
	public static final String PURPOSE_NEW_YTM_TRANSFER = "NEW_YTM_TRANSFER";
	public static final String PURPOSE_ACCEPT_APPROVE_YTM_TRANSFER = "ACCEPT_APPROVE_YTM_TRANSFER";
	public static final String PURPOSE_ACCEPT_YTM_TRANSFER = "ACCEPT_YTM_TRANSFER";
	public static final String PURPOSE_APPROVE_YTM_TRANSFER = "APPROVE_YTM_TRANSFER";

	public static final String DENOMINATION_DESTRUCTION_OP_STAT_ENTRY = "GR";
	public static final String DENOMINATION_DESTRUCTION_OP_STAT_APPROVE = "ON";
	public static final String DENOMINATION_DESTRUCTION_OP_STAT_CANCEL = "IP";
	public static final String DENOMINATION_DESTRUCTION_AP_FLAG_ACTIVE = "A";
	public static final String DENOMINATION_DESTRUCTION_AP_FLAG_PASSIVE = "P";

	public static final String STATE_KOD_DISI = "2";

	// TM80 PURPOSE GROUP0
	public static final String PURPOSE_NEW_SEC_OP_STATE = "CREATE_SEC_OP_STATE";
	public static final String PURPOSE_UPDATE_SEC_OP_STATE = "UPDATE_SEC_OP_STATE";
	public static final String PURPOSE_DELETE_SEC_OP_STATE = "DELETE_SEC_OP_STATE";

	// TM82 PURPOSE GROUP
	public static final String PURPOSE_APPROVE_NEW_SEC_OP_STATE = "APPROVE_NEW_SEC_OP_STATE";
	public static final String PURPOSE_CANCEL_NEW_SEC_OP_STATE = "CANCEL_NEW_SEC_OP_STATE";
	public static final String PURPOSE_APPROVE_UPDATE_SEC_OP_STATE = "APPROVE_UPDATE_SEC_OP_STATE";
	public static final String PURPOSE_CANCEL_UPDATE_SEC_OP_STATE = "CANCEL_UPDATE_SEC_OP_STATE";
	public static final String PURPOSE_APPROVE_DELETE_SEC_OP_STATE = "APPROVE_DELETE_SEC_OP_STATE";
	public static final String PURPOSE_CANCEL_DELETE_SEC_OP_STATE = "CANCEL_DELETE_SEC_OP_STATE";

	public static final String ANAPARA = "ANP";
	public static final String KUPON = "KPN";
	public static final String TUM_KIYMET = "TUM";

	// TM84 PURPOSE GROUP
	public static final String PURPOSE_STRIPED_OST_DECOMPOSITION_ENTRY = "STRIPED_OST_DECOMPOSITION_ENTRY";
	public static final String PURPOSE_STRIPED_OST_JOINING_ENTRY = "STRIPED_OST_JOINING_ENTRY";

	// TM86 PURPOSE GROUP
	public static final String PURPOSE_APPROVE_STRIPED_OST_DECOMPOSITION = "APPROVE_STRIPED_OST_DECOMPOSITION";
	public static final String PURPOSE_APPROVE_STRIPED_OST_JOINING = "APPROVE_STRIPED_OST_JOINING";
	public static final String PURPOSE_CANCEL_STRIPED_OST_DECOMPOSITION = "CANCEL_STRIPED_OST_DECOMPOSITION";
	public static final String PURPOSE_CANCEL_STRIPED_OST_JOINING = "CANCEL_STRIPED_OST_JOINING";

	public static final BigDecimal DEFAULT_INSTRUCTION_PRIORITY = new BigDecimal("50");

	// TM98 PURPOSE GROUP
	public static final String PURPOSE_TM98_CREATE_NEW_LIMIT = "CREATE_NEW_LIMIT";
	public static final String PURPOSE_TM98_UPDATE_LIMIT = "UPDATE_LIMIT";
	public static final String PURPOSE_TM98_CANCEL_LIMIT = "CANCEL_LIMIT";
	public static final String PURPOSE_TM98_APPROVE_LIMIT = "APPROVE_LIMIT";
	public static final String PURPOSE_TM98_REFUSE_LIMIT = "REFUSE_LIMIT";

	// TM108 - TM110 PURPOSE GROUP
	public static final String PROPOSE_VOTING_RIGHT_ENTRY = "VOTING_RIGHT_ENTRY";
	public static final String PROPOSE_VOTING_RIGHT_UPDATE = "VOTING_RIGHT_UPDATE";
	public static final String PROPOSE_VOTING_RIGHT_ENTRY_APPROVE = "VOTING_RIGHT_ENTRY_APPROVE";
	public static final String PROPOSE_VOTING_RIGHT_UPDATE_APPROVE = "VOTING_RIGHT_UPDATE_APPROVE";
	public static final String PROPOSE_VOTING_RIGHT_ENTRY_CANCEL = "VOTING_RIGHT_ENTRY_CANCEL";
	public static final String PROPOSE_VOTING_RIGHT_UPDATE_CANCEL = "VOTING_RIGHT_UPDATE_CANCEL";

	// TM104-106 EMTIA PURPOSE GROUP
	public static final String PURPOSE_NEW_EMTIA_ENTRY = "NEW_EMTIA";
	public static final String PURPOSE_UPDATE_EMTIA = "UPDATE_EMTIA";
	public static final String PURPOSE_DELETE_EMTIA = "DELETE_EMTIA";
	public static final String PURPOSE_APPROVE_EMTIA = "APPROVE_EMTIA";
	public static final String PURPOSE_CANCEL_EMTIA = "CANCEL_EMTIA";

	public static final String SEC_GROUP_CODE_PREFIX = "KG";

	public static final String OP_TYPE_NEW_LIMIT = "NEW";
	public static final String OP_TYPE_UPDATE_LIMIT = "UPDATE";
	public static final String OP_TYPE_CANCEL_LIMIT = "CANCEL";
	// TM116 PURPOSE_GROUP
	public static final String PURPOSE_TM116_NEW_ENTRY = "TM116_NEW_DIST_MBR";
	public static final String PURPOSE_TM116_UPDATE_ENTRY = "TM116_UPDATE_DIST_MBR";
	public static final String PURPOSE_TM118_APPROVE_DIST_MBR_ENTRY = "TM118_APPROVE_DIST_MBR_ENTRY";
	public static final String PURPOSE_TM118_CANCEL_DIST_MBR_ENTRY = "TM118_CANCEL_DIST_MBR_ENTRY";
	public static final String PURPOSE_TM118_APPROVE_DIST_MBR_UPDATE = "TM118_APPROVE_DIST_MBR_UPDATE";
	public static final String PURPOSE_TM118_CANCEL_DIST_MBR_UPDATE = "TM118_CANCEL_DIST_MBR_UPDATE";
	public static final String PURPOSE_TM118_ACCEPT_DIST_MBR_ENTRY = "TM118_ACCEPT_DIST_MBR_ENTRY";
	public static final String PURPOSE_TM118_APPROVE_DIST_MBR_ACCEPT = "TM118_APPROVE_DIST_MBR_ACCEPT";
	public static final String PURPOSE_TM118_CANCEL_DIST_MBR_ACCEPT = "TM118_CANCEL_DIST_MBR_ACCEPT";
	public static final String PURPOSE_TM118_REFUSE_DIST_MBR_ENTRY = "TM118_REFUSE_DIST_MBR_ENTRY";
	public static final String PURPOSE_TM118_APPROVE_DIST_MBR_REFUSE = "TM118_APPROVE_DIST_MBR_REFUSE";
	public static final String PURPOSE_TM118_CANCEL_DIST_MBR_REFUSE = "TM118_CANCEL_DIST_MBR_REFUSE";
	public static final String PURPOSE_TM118_APPROVE = "NOTIFY_DIST_ACCOUNT_NUMBER";

	// TM140
	public static final String PURPOSE_TM140_IS_KAP_CHECK = "TM140_IS_KAP_CHECK";
	
	// TM100 fon işlemleri

	// purposes
	public static final String PURPOSE_NEW_TM100_REQUEST = "NEW_TM100_REQUEST";
	public static final String PURPOSE_UPDATE_TM100_REQUEST = "UPDATE_TM100_REQUEST";
	public static final String PURPOSE_DELETE_TM100_REQUEST = "DELETE_TM100_REQUEST";

	public static final String PURPOSE_CANCEL_TM102_REQUEST = "CANCEL_TM102_REQUEST";
	public static final String PURPOSE_CONFIRM_NEW_TM102_REQUEST = "CONFIRM_NEW_TM102_REQUEST";
	public static final String PURPOSE_CONFIRM_UPDATE_TM102_REQUEST = "CONFIRM_UPDATE_TM102_REQUEST";
	public static final String PURPOSE_CONFIRM_DELETE_TM102_REQUEST = "CONFIRM_DELETE_TM102_REQUEST";

	// types
	public static final String PROCESS_FON_NEW = "NEW";
	public static final String PROCESS_FON_UPDATE = "UPDATE";
	public static final String PROCESS_FON_DELETE = "DELETE";
	public static final String PROCESS_FON_CONFIRM_NEW = "CONFIRM_NEW";
	public static final String PROCESS_FON_CONFIRM_UPDATE = "CONFIRM_UPDATE";
	public static final String PROCESS_FON_CONFIRM_DELETE = "CONFIRM_DELETE";
	public static final String PROCESS_FON_CANCEL = "CANCEL";

	/**
	 * Ödeme Türleri
	 */
	public static final String ODEME_TURU_TL_ODEMELI      = "TL";
	public static final String ODEME_TURU_DOVIZ_ODEMELI   = "DO";
	public static final String ODEME_TURU_DOVIZE_ENDEKSLI = "DE";
	
	// Ödeme Yeri
	public static final String SALE_PLACE_DOMESTIC = "YI";
	public static final String SALE_PLACE_ABROAD   = "YD";
	
	// Ödeme Türü
	public static final String SALE_TYPE_TAHSISLI   = "E";
	public static final String SALE_TYPE_HALKAARZ   = "H";
	public static final String SALE_TYPE_NITELIKLI  = "N";
	public static final String SALE_TYPE_YD_SATIS   = "Y";
	
	public static final String TM112_FILE_NAME_PREFIX = "DB";

	// DET_CLASS_CODES
	public static final String DET_CLASS_CODE_F25 = "F25";
	public static final String DET_CLASS_CODE_F26 = "F26";
	public static final String DET_CLASS_CODE_F28 = "F28";
	public static final String DET_CLASS_CODE_BYF = "F22";
	public static final String DET_CLASS_CODE_YYF = "F51";
	public static final String DET_CLASS_CODE_TURBO_ALIM = "ATS";
	public static final String DET_CLASS_CODE_TURBO_SATIM = "STS";
	public static final String DET_CLASS_CODE_ISKONTOLU = "IS";

	// TM106 PROCESS TYPES
	public static final String PROCESS_TYPE_INSERT = "I";
	public static final String PROCESS_TYPE_UPDATE = "U";
	public static final String PROCESS_TYPE_DELETE = "D";
	public static final String PURPOSE_MT564NEWM_EXWA = "MT564NEWM_EXWA";
	public static final String PURPOSE_MT564REPL_EXWA = "MT564REPL_EXWA";
	public static final String PURPOSE_MT564NEWM_REDM = "MT564NEWM_REDM";
	public static final String PURPOSE_MT564REPL_REDM = "MT564REPL_REDM";
	public static final String PURPOSE_MT564WITH_REDM = "MT564WITH_REDM";
	public static final String PURPOSE_MT564NEWM_INTR = "MT564NEWM_INTR";
	public static final String PURPOSE_MT564REPL_INTR = "MT564REPL_INTR";
	public static final String PURPOSE_MT564WITH_INTR = "MT564WITH_INTR";
	public static final String PURPOSE_MT564NEWM_INTR_EO = "MT564NEWM_INTR_EO";
	public static final String PURPOSE_MT564REPL_INTR_EO = "MT564REPL_INTR_EO";
	public static final String PURPOSE_MT564WITH_INTR_EO = "MT564WITH_INTR_EO";
	// SEC_STAT
	public static final String SEC_STAT_Y = "Y";
	// PAGING
	public static final int PAGE_SIZE = 250;
	public static final String nextPage = "NEXT";
	public static final String prevPage = "PREV";
	public static final String firstPage = "FIRST";
	public static final String lastPage = "LAST";

	public static final String TM10_PURPOSE_UPDATE = "UPDATE_ISIN";

	static final String[] ADD_DEF_VALIDATION_MESSAGE_FUNCTIONS = {
			"NEW_SHARE",
			"NEW_BP14",
			"UPDATE_BP14",
			"DETAILAPPROVE_BP14",
			"NEW_REGISTRATION_REQUEST",
			"ACCEPT_REGISTRATION",
			"APPROVE_REGISTRATION",
			"NEW_REGISTRATION_WITHOUT_PHYSICAL_DELIVERY",
			"APPROVE_REGISTRATION_WITHOUT_PHYSICAL_DELIVERY",
			"NEW_REGISTRATION_CSV",
			"DENOMINATION_DESTRUCTION_ENTRY",
			"ACCEPT_DENOMINATION_DESTRUCTION",
			"CANCEL_DENOMINATION_DESTRUCTION",
			"DENOMINATION_DESTRUCTION_ENTRY_CSV"
	};

	static final String[] ADD_DEF_VALIDATION_BAGLAM_MESSAGE_TYPES = {
			KSPConstants.SARTLI_VIRMAN,
			KSPConstants.ILK_HALKA_ARZ,
			KSPConstants.ODUNC,
			KSPConstants.KIYMET_TRANSFER_ESLESTIRME
	};

	static final String[] ADD_DEF_VALIDATION_IHRACCI_MESSAGE_FUNCTIONS = {
			"TRAN_TO_ISSUER_POOL_ACC_PON",
			"NEW_PON_TRANSFER",
			"CONFIRM_PON_TRANSFER"
	};

	public static final String TYPE_STRING = "STRING";
	public static final String TYPE_BIGDECIMAL = "BIGDECIMAL";
	public static final String TYPE_DATE = "DATE";

	//TM49BATCH
	public static final String GENERAL_PARAM_TM49_PACKAGE_SIZE = "TM49_PACKAGE_SIZE";
	public static final String GP_WEB_TI_PRICE_STATISTICS_SERVICE_ENABLED = "WEB_TI_PRICE_STATISTICS_SERVICE_ENABLED";
	public static final String GP_MKK_TURIB_WEB_SERVICE_URL = "MKK_TURIB_WEB_SERVICE_URL";
	public static final String GP_WEB_TI_PRICE_STATISTICS_SERVICE_CALL_TYPE = "WEB_TI_PRICE_STATISTICS_SERVICE_CALL_TYPE" ;
	
	public static final String GENERAL_PARAM_TM52_PACKAGE_SIZE = "TM52_PACKAGE_SIZE";
	public static final String GENERAL_PARAM_TM52_SEC_PRICE_PACKAGE_SIZE = "TM52_SEC_PRICE_PACKAGE_SIZE";
	public static final String GENERAL_PARAM_TM50_PERM_INST_CODE = "TM50_PERM_INST_CODE";
	
	
	public static final String CODE_QUERY_TITLE = "TITLE";
	public static final String CODE_QUERY_TAX_NO = "TAX_NO";
	public static final String CODE_QUERY_SHORT_CODE = "SHORT_CODE";
	public static final String CODE_QUERY_LONG_CODE = "LONG_CODE";
	public static final String CODE_QUERY_CODE_LIST = "CODE_LIST";
	
	
	public static final String CODE_QUERY_MAX_SIZE = "CODE_QUERY_MAX_SIZE";


	// TM114
	public static final String TAKAS_UYE = "UYE";
	public static final String TAKAS_MENKUL = "MENKUL";
	
	//TM98
	public static final String TM98_TABLE_LIMIT_SUB_LISTS = "SUB_LIMITS";
	public static final String TM98_SUB_LIMIT_PCS = "SUB_LIMIT_PCS";
	public static final String TM98_REFERENCE = "REFERENCE";
	public static final String TM98_PARENT_LIMIT = "PARENT_LIMIT";
	public static final String TM98_ISIN_MIC_OID = "ISIN_MIC_OID";
	public static final String TM98_OBJID = "OBJID";
	public static final String TM98_CHECK = "CHECK";
	
	
	public static final String SPAN_REF = "SPAN_REF";
	
	public static final String OPSTAT = "opStat";

	// Takas grup kodu eklenirken kontrelleri sağlamak için oluşturulan kıymet tipleri
	public static final String GENERAL_PARAM_TM12_SEC_TYPE_CODE_FOR_OST = "TM12_SEC_TYPE_CODE_FOR_OST";
	public static final String GENERAL_PARAM_TM12_SEC_TYPE_CODE_FOR_BONO = "TM12_SEC_TYPE_CODE_FOR_BONO";
	public static final String GENERAL_PARAM_TM12_SEC_TYPE_CODE_FOR_GMS = "TM12_SEC_TYPE_CODE_FOR_GMS";
	public static final String GENERAL_PARAM_TM12_SEC_TYPE_CODE_FOR_VK = "TM12_SEC_TYPE_CODE_FOR_VK";

	public static final String ITFA_TURU_ERKEN        = "E";
	public static final String ITFA_TURU_TAKSITLI     = "T";
	
	public static final String SUCCESS_RESULT  = "HATASIZ";
	
	//TM126
	public static final String REAL_HAK_SAHIPLIGI_TARIHI = "REAL_HAK_SAHIPLIGI_TARIHI";
	public static final String ITFA_HAK_SAHIPLIGI_TARIHI = "ITFA_HAK_SAHIPLIGI_TARIHI";
	public static final String D_SATIS					 = "D.SATIS";
	
	public static final String SUCCESS_DESC = "Mesaj başarıyla işlenmiştir.";
	
	//Parameter Constants
	public static final String PARAM_KEY_SATIS_SEKLI1             = "SATIS_SEKLI1";
	public static final String PARAM_KEY_SATIS_SEKLI2             = "SATIS_SEKLI2";
	public static final String PARAM_KEY_SATIS_SEKLI3             = "SATIS_SEKLI3";
	public static final String PARAM_KEY_SATIS_SEKLI4             = "SATIS_SEKLI4";
	public static final String PARAM_KEY_SATIS_SEKLI5             = "SATIS_SEKLI5";
	public static final String PARAM_KEY_SALE_TYPE_E              = "SALE_TYPE_E";
	public static final String PARAM_KEY_SALE_TYPE_H              = "SALE_TYPE_H";
	public static final String PARAM_KEY_SALE_TYPE_N              = "SALE_TYPE_N";
	public static final String PARAM_KEY_SALE_TYPE_Y              = "SALE_TYPE_Y";
	public static final String PARAM_KEY_SALE_TYPE_K              = "SALE_TYPE_K";
	public static final String PARAM_KEY_SOURCE_ORG               = "SOURCE_ORG";
	public static final String PARAM_KEY_FUND_USER                = "FUND_USER";
	public static final String PARAM_KEY_GREEN_SUST               = "GREEN_SUST";
	
	// TM142
	public static final String PURPOSE_TM142_BALANCE_KF_TO_KN 					= "TM142_BALANCE_KF_TO_KN";
	public static final String PURPOSE_TM142_BALANCE_KF_TO_KN_FAIL 				= "TM142_BALANCE_KF_TO_KN_FAIL";
	public static final String PURPOSE_TM142_NOT_CONVERTED_ISIN 				= "TM142_NOT_CONVERTED_ISIN";
	public static final String GP_TM142_RESTRICTION_END_DATE 					= "TM142_RESTRICTION_END_DATE";
	
}