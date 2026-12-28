/*
 * Created on 19.Mar.2004
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.account.internal;

/**
 * Hesap bileşenine ait işlev tanımları.
 * 
 * @author fseyhan
 */
public final class AccountConstants {

	// TH10 PURPOSE GROUP
	public static final String PURPOSE_NEW_ACCOUNT = "NEW_ACCOUNT";// "OPEN_ACC";
	public static final String PURPOSE_UPDATE_ACCOUNT = "UPDATE_ACCOUNT";// ;"UPDATE_ACC";
	public static final String PURPOSE_DELETE_ACCOUNT = "DELETE_ACCOUNT";// "DELETE_ACC";
	public static final String PURPOSE_NEW_ACCOUNT_CSV = "NEW_ACCOUNT_CSV";

	// TH12
	public static final String PURPOSE_UPDATE_ACCOUNT_CSV = "UPDATE_ACCOUNT_CSV";
	public static final String PURPOSE_UPDATE_VOB_OF_ACCOUNT = "VOB_TVS_UPDATE";
	public static final String PURPOSE_TH12_CHMBRCODE_NOTIF = "TH12_CHMBRCODE_NOTIF";
	public static final String PURPOSE_DELETE_INV_NOTIF_CHOICES = "DELETE_INV_NOTIF_CHOICES";

	// TH14 PURPOSE GROUP
	public static final String PURPOSE_NEW_MATCHING = "NEW_IDENTITY";// "NEW_MATCHING";
	public static final String PURPOSE_DELETE_MATCHING = "DELETE_MATCHING";
	public static final String PURPOSE_NEW_MATCHING_CSV = "NEW_MATCHING_CSV";
	public static final String PURPOSE_ACCOUNT_CHANGE_OP_STAT = "ACCOUNT_CHANGE_OP_STAT";

	// TH38 PURPOSE GROUP
	public static final String PURPOSE_UPDATE_INVESTOR = "UPDATE_INVESTOR";

	// TH40 PURPOSE GROUP
	public static final String PURPOSE_UPDATE_INVESTOR_CONFIRM = "UPDATE_INVESTOR_CONFIRM";
	public static final String PURPOSE_UPDATE_INVESTOR_CANCEL = "UPDATE_INVESTOR_CANCEL";

	// TH41 PURPOSE GROUP
	public static final String PURPOSE_MKK_UPDATE_INVESTOR_CONFIRM = "MKK_UPDATE_INVESTOR_CONFIRM";
	public static final String PURPOSE_MKK_UPDATE_INVESTOR_CANCEL = "MKK_UPDATE_INVESTOR_CANCEL";

	// TH16 PURPOSE GROUP
	public static final String PURPOSE_MATCHING_CONFIRM = "CONFIRM_IDENTITY";// "MATCHING_CONFIRM";
	public static final String PURPOSE_VOB_CREATE_ACCOUNT_IDENTITY = "VOB_CREATE_ACCOUNT_IDENTITY";// "MATCHING_CONFIRM";
	public static final String VOB_ADDRESS_UPDATE = "VOB_ADDRESS_UPDATE";
	public static final String VOB_INVESTOR_UPDATE = "VOB_INVESTOR_UPDATE";
	public static final String VOB_MERGE_REGNO = "VOB_MERGE_REGNO";
	public static final String PURPOSE_TH_SECTOR_SUBSECTOR_ERROR = "TH_SECTOR_SUBSECTOR_ERROR";

	public static final String PURPOSE_MATCHING_CANCEL = "CANCEL_IDENTITY";// "MATCHING_CANCEL";

	// TM34 PURPOSE GROUP
	public static final String PURPOSE_MATCHING_CONFIRM_CANCEL = "CANCEL_CONFIRMED_IDENTITY";// "MATCHING_CONFIRM_CANCEL";

	// TH20 PURPOSE GROUP
	public static final String PURPOSE_CANCEL_ACCOUNT_IDENTITY_ENTRY = "CANCEL_ACCOUNT_IDENTITY_ENTRY";// "MATCHING_CONFIRM_CANCEL";

	// TH21 PURPOSE GROUP
	public static final String PURPOSE_CANCEL_ACCOUNT_IDENTITY_APPROVE = "CANCEL_ACCOUNT_IDENTITY_APPROVE";// "MATCHING_CONFIRM_CANCEL";
	public static final String PURPOSE_VOB_CANCEL_IDENTITY = "VOB_CANCEL_IDENTITY";// "VOB_CANCEL_IDENTITY
																					// L";

	// TH22 PURPOSE GROUP
	public static final String PURPOSE_CONFIRM_TAXNO = "CONFIRM_TAXNO";

	// TH23 PURPOSE GROUP
	public static final String PURPOSE_CANCEL_TAXNO = "CANCEL_TAXNO";

	// TH24 PURPOSE GROUP
	public static final String PURPOSE_CANCEL_CONSTRAINT = "CANCEL_CONSTRAINT";
	public static final String PURPOSE_CONFIRM_CONSTRAINT = "CONFIRM_CONSTRAINT";

	// PR20 PURPOSE GROUP
	public static final String PURPOSE_INSERT_SUB_ACC = "INSERT_SUB_ACC";
	public static final String PURPOSE_UPDATE_SUB_ACC = "UPDATE_SUB_ACC";
	public static final String PURPOSE_DELETE_SUB_ACC = "DELETE_SUB_ACC";
	public static final String PURPOSE_NOTIFY_SUB_ACCOUNT_DEFINITION = "NOTIFY_SUB_ACCOUNT_DEFINITION";
	public static final String PURPOSE_NOTIFY_SUB_ACCOUNT_UPDATE = "NOTIFY_SUB_ACCOUNT_UPDATE";
	public static final String PURPOSE_NOTIFY_SUB_ACCOUNT_CANCELLATION = "NOTIFY_SUB_ACCOUNT_CANCELLATION";

	// TH32 PURPOSE GROUP
	public static final String PURPOSE_MALIYE_PROCESS = "MALIYE_PROCESS";

	// TH34 PURPOSE GROUP
	public static final String PURPOSE_UPDATE_ADDRESS = "UPDATE_ADDRESS";
	static final String PURPOSE_UPDATE_ADDRESS_BY_WEB = "UPDATE_ADDRESS_BY_WEB";

	// TH35 PURPOSE GROUP
	public static final String PURPOSE_TH35_UPDATE_ADDRESS = "TH35_UPDATE_ADDRESS";

	// TH40-TH48-TH58-TH66 NOTIF_INVESTOR_LOG
	static final String PURPOSE_NOTIF_INVESTOR_LOG = "NOTIF_INVESTOR_LOG";
	static final String PURPOSE_NO_NOTIF_INVESTOR_LOG = "NO_NOTIF_INVESTOR_LOG";
	public static final String PROCESS_TH40 = "TH40-Sicil Değişiklik";
	public static final String PROCESS_TH48 = "TH48-Eksik Bilgi Tamamlama";
	public static final String PROCESS_TH58 = "TH58-Sicil Değişiklik";


	// TH48 PURPOSE GROUP
	public static final String PURPOSE_KIMLIK_BILGILERI_TAMAMLAMA_CSV = "KIMLIK_BILGILERI_TAMAMLAMA_CSV";

	// TH52 PURPOSE GROUP
	public static final String PURPOSE_TH52 = "TH52_MERNIS_KPS";
	public static final String PURPOSE_NOTIFY_TOTAL_MERNIS_QUERY = "NOTIFY_TOTAL_MERNIS_QUERY";
	public static final String PURPOSE_OI_UPDATE_INVESTOR_CONFIRM = "OI_UPDATE_INVESTOR_CONFIRM";

	// TH54 PURPOSE GROUP
	public static final String PURPOSE_ACCOUNT_SEARCH_IDENTITY = "ACCOUNT_SEARCH_IDENTITY";

	// TH56 PURPOSE GROUP
	public static final String PURPOSE_NEW_MERGE_REGISTRY = "NEW_MERGE_REGISTRY";
	public static final String PURPOSE_CONFIRM_MERGE_REGISTRY = "CONFIRM_MERGE_REGISTRY";
	public static final String PURPOSE_CANCEL_MERGE_REGISTRY = "CANCEL_MERGE_REGISTRY";

	// TH58 PURPOSE GROUP
	public static final String PURPOSE_NEW_INVESTOR_MKK_UPDATE = "NEW_INVESTOR_MKK_UPDATE";
	public static final String PURPOSE_CONFIRM_INVESTOR_MKK_UPDATE = "CONFIRM_INVESTOR_MKK_UPDATE";
	public static final String PURPOSE_CANCEL_INVESTOR_MKK_UPDATE = "CANCEL_INVESTOR_MKK_UPDATE";

	// TH60 PURPOSE GROUP
	public static final String PURPOSE_ACCOUNT_UPDATE_MBR_ACC_NO_CSV = "ACCOUNT_UPDATE_MBR_ACC_NO_CSV";

	// TH64 PURPOSE GROUP
	public static final String PURPOSE_UPDATE_INVESTOR_MERNIS_VKN = "UPDATE_INVESTOR_MERNIS_VKN";

	// TH96 PURPOSE GROUP
	public static final String PURPOSE_NEW_INV_ADDRESS_MKK_UPDATE = "NEW_INV_ADDRESS_MKK_UPDATE";
	public static final String PURPOSE_CONFIRM_INV_ADDRESS_MKK_UPDATE = "CONFIRM_INV_ADDRESS_MKK_UPDATE";
	public static final String PURPOSE_CANCEL_INV_ADDRESS_MKK_UPDATE = "CANCEL_INV_ADDRESS_MKK_UPDATE";

	// TH100 PURPOSE GROUP

	public static final String PURPOSE_ADD_ACC_BIC_CODES = "ADD_ACC_BIC_CODES";
	public static final String PURPOSE_DELETE_ACC_BIC_CODES = "DELETE_ACC_BIC_CODES";

	// TH104 PURPOSE GROUP
	public static final String PURPOSE_DORMANT_ACCOUNTS_ENTRY = "DORMANT_ACCOUNTS_ENTRY";
	public static final String PURPOSE_CANCEL_ACC_DORMANT_ACCOUNT = "CANCEL_ACC_DORMANT_ACCOUNT";
	public static final String PURPOSE_CANCEL_ACC_PL_BLK_DORMANT_ACCOUNT = "CANCEL_ACC_PL_BLK_DORMANT_ACCOUNT";
	public static final String PURPOSE_CANCEL_PL_BLK_DORMANT_ACCOUNT = "CANCEL_PL_BLK_DORMANT_ACCOUNT";
	public static final String PURPOSE_CANCEL_INST_DORMANT_ACCOUNT = "CANCEL_INST_DORMANT_ACCOUNT";
	public static final String PURPOSE_TH104_QUERY_INVESTOR = "TH104_QUERY_INVESTOR";
	public static final String PURPOSE_TH202_QUERY_INVESTOR_IDENTITY = "TH202_QUERY_INVESTOR_IDENTITY";
	// TH104 Hesap Hareketsizleştirme flagleri
	public static final int DEFAULT_DOR_ACC_FLAG = 0;
	public static final int ACC_DOR_ACC_FLAG = 1;
	public static final int PL_BLK_DOR_ACC_FLAG = 2;
	public static final int INST_DOR_ACC_FLAG = 4;
	// TH104 Hesap hareketsizleştirme mesajları
	public static final String PURPOSE_NOTIF_ACCOUNT_DOR_ACC = "TH104_NOTIF_ACCOUNT_DOR_ACC";
	public static final String PURPOSE_CANCEL_ACC_PL_BLK_DORMANT_ACCOUNT_NOTIF = "CANCEL_ACC_PL_BLK_DORMANT_ACCOUNT_NOTIF";
	public static final String PURPOSE_NOTIF_PL_BLK_DOR_ACC = "TH104_NOTIF_PL_BLK_DOR_ACC";
	public static final String PURPOSE_NOTIF_ACCOUNT_DOR_ACC_NO_EMAIL = "TH104_NOTIF_ACCOUNT_DOR_ACC_NO_EMAIL";
	public static final String PURPOSE_NOTIF_PL_BLK_DOR_ACC_NO_EMAIL = "TH104_NOTIF_PL_BLK_DOR_ACC_NO_EMAIL";
	public static final String PURPOSE_NOTIF_DOR_ACC_OP_TYPE_H  = "NOTIF_DOR_ACC_OP_TYPE_H";
	public static final String PURPOSE_NOTIF_DOR_ACC_CANCEL_OP_TYPE_H = "NOTIF_DOR_ACC_CANCEL_OP_TYPE_H";
	
	//TH105
	public static final String PURPOSE_UPDATE_DORMANT_ACCOUNT = "UPDATE_DORMANT_ACCOUNT";

	// TH128 Takas üye kodu güncelleme mesajları
	public static final String PURPOSE_NEW_CH_MBR_CODE_UPDATE = "NEW_CH_MBR_CODE_UPDATE";
	public static final String PURPOSE_UPDATE_CH_MBR_CODE = "UPDATE_CH_MBR_CODE";
	public static final String PURPOSE_CANCEL_CH_MBR_CODE_UPDATE = "CANCEL_CH_MBR_CODE_UPDATE";

	// TH104 PDF REPORT PURPOSE GROUP
	public static final String PURPOSE_TH104_CREATE_PDF_REPORT = "ACCOUNT_TH104_CREATE_PDF_REPORT";

	// TH26 PURPOSE GROUP
	public static final String PURPOSE_CREATE_ACCOUNT_IDENTITY = "CREATE_ACCOUNT_IDENTITY";
	public static final String PURPOSE_VOBAS_NOTIFICATION = "VOBAS_NOTIFICATION";
	public static final String PURPOSE_OI_CREATE_ACCOUNT_IDENTITY = "OI_CREATE_ACCOUNT_IDENTITY";

	// TH80
	public static final String PURPOSE_SICIL_SIFRE_TALEP = "SICIL_SIFRE_TALEP";
	public static final String PURPOSE_SICIL_SIFRE_GONDERI_LISTE_GUNCELLEME = "SICIL_SIFRE_GONDERI_LISTE_GUNCELLEME";

	// TH112
	public static final String PURPOSE_UPDATE_PRINT_MERGE_REGISTRY = "UPDATE_PRINT_MERGE_REGISTRY";

	// TH114
	public static final String PURPOSE_PRINT_MERGE_REGISTRY = "PRINT_MERGE_REGISTRY";
	public static final String REGISTRATION_MERGE_LETTER_DIRECTORY = "/forms/";
	public static final String REGISTRATION_MERGE_LETTER_FILE_NAME = "REGISTRATION_MERGE_LETTER.jrxml";
	public static final String FILE_TYPE_BIRLESIM = "BIRLESIM";
	public static final String SEQ_INVMERGE_POSTBARCODE = "SEQ_INVMERGE_POSTBARCODE";
			
	// TH136
	public static final String PURPOSE_TH136_CREATE = "ACCOUNT_TH136_CREATE";

	// TH132
	public static final String PURPOSE_NEW_QUALIFY_INVS = "NEW_QUALIFY_INVS";
	public static final String PURPOSE_ACCEPT_QUALIFY_INVS = "ACCEPT_QUALIFY_INVS";
	public static final String PURPOSE_NEW_DELETE_QUALIFY_INVS = "NEW_DELETE_QUALIFY_INVS";
	public static final String PURPOSE_ACCEPT_NEW_DELETE_QUALIFY_INVS = "ACCEPT_DELETE_QUALIFY_INVS";
	public static final String PURPOSE_CANCEL_QUALIFY_INVS = "CANCEL_QUALIFY_INVS";

	// TH144 Batch
	public static final String PURPOSE_TH144_UNMATCHED_JOINT_NOTIFICATION = "TH144_UNMATCHED_JOINT_NOTIF";

	// TH146 Batch
	public static final String PURPOSE_XB_TH146_BATCH_PROCESS = "XB_TH146_BATCH_PROCESS";

	public static final String PURPOSE_APPROVE_JOINT_DECL_ENTRY = "APPROVE_JOINT_DECL_ENTRY";
	public static final String PURPOSE_CANCEL_JOINT_DECL_ENTRY = "CANCEL_JOINT_DECL_ENTRY";
	public static final String PURPOSE_APPROVE_REMOVE_JOINT_DECL_ENTRY = "APPROVE_REMOVE_JOINT_DECL_ENTRY";
	public static final String PURPOSE_CANCEL_REMOVE_JOINT_DECL_ENTRY = "CANCEL_REMOVE_JOINT_DECL_ENTRY";
	public static final String PURPOSE_TH138_ADD_GRCA_JOINT_DECL_ENTRY = "TH138_ADD_GRCA_JOINT_DECL_ENTRY";

	public static final String SUBJECT_PARAM_TH104_NOTIF_ACCOUNT_DOR_ACC = "HACİZ MUTABAKAT BİLDİRİMİ";
	public static final String SUBJECT_PARAM_CANCEL_ACC_PL_BLK_DORMANT_ACCOUNT_NOTIF = "İŞLEM SONUÇ BİLDİRİMİ";
	public static final String SUBJECT_PARAM_DORMANT_ACCOUNT_OPTYPE_H_NOTIF = "HESABA TEDBİR UYGULAMA BİLDİRİMİ";
	public static final String SUBJECT_PARAM_DORMANT_ACCOUNT_OPTYPE_H_CANCEL_NOTIF = "HESABA TEDBİR KALDIRMA BİLDİRİMİ";

	// TH147
	public static final String GET_WEB_INVESTOR_ADDRESS = "GET_WEB_INVESTOR_ADDRESS";

	// TH148
	public static final String PURPOSE_TH148_NEW_INV_WO_ACC = "TH148_NEW_INV_WO_ACC";
	public static final String PURPOSE_TH148_UPDATE_INV_WO_ACC = "TH148_UPDATE_INV_WO_ACC";
	public static final String PURPOSE_TH148_APPROVE_INV_WO_ACC = "TH148_APPROVE_INV_WO_ACC";
	public static final String PURPOSE_TH148_CANCEL_INV_WO_ACC = "TH148_CANCEL_INV_WO_ACC";

	public static final String PURPOSE_TH148_CANCEL_APRROVED_INV_WO_ACC = "TH148_CANCEL_APRROVED_INV_WO_ACC";
	public static final String PURPOSE_APPROVE_TAXNO_WO_ACC = "TH148_APPROVE_TAXNO_WO_ACC";
	public static final String PURPOSE_CANCEL_TAXNO_WO_ACC = "TH148_CANCEL_TAXNO_WO_ACC";

	// TH153 PURPOSE GROUP
	public static final String PURPOSE_TH153 = "TH153_MERNIS_KPS";

	// TH172
	public static final String GENERAL_PARAM_TH172_ACC_OPENING_DATE = "TH172_ACC_OPENING_DATE";
	public static final String TH172_ACC_OPENING_DATE_YES = "Y";
	public static final String TH172_ACC_OPENING_DATE_NO = "N";

	// TH176
	public static final String PURPOSE_TH176_ADDRESS_QUERY = "TH176_ADDRESS_QUERY";

	// TH178
	public static final String PURPOSE_TH178_ADDRESS_MATCHING = "TH178_ADDRESS_MATCHING";

	// TH182
	public static final String PURPOSE_TH182_ADD_ADNKS_ADDRESS = "TH182_ADD_ADNKS_ADDRESS";

	// TH182
	public static final String PURPOSE_TH185_PROCESS_ADDRESS_CHANGES = "TH185_PROCESS_ADDRESS_CHANGES";

	public static final String PURPOSE_TH186_PROCESS_MERNIS_CHANGES = "TH186_PROCESS_MERNIS_CHANGES";

	// TH188
	public static final String PURPOSE_TH188_PROCESS_UPDATE_ADDRESS = "TH188_PROCESS_UPDATE_ADDRESS";
	public static final String PURPOSE_TH188_UPDATE_ADRESS_ADNKS_ERROR = "UPDATE_ADRESS_ADNKS_ERROR";
	public static final String PURPOSE_TH188_UPDATE_ADRESS_ADNKS_CONFIRM = "UPDATE_ADRESS_ADNKS_CONFIRM";
	
	
	//TH206
	
	public static final String PURPOSE_TH206_REPROCESS = "TH206_REPROCESS_PARTIAL_MATCHING_INVESTOR";

	public static final String PURPOSE_OI_CREATE_INVESTOR = "OI_CREATE_INVESTOR";
	///////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
	// PRT-14877 issuesuyla beraber otomatik olarak açılan 27 ve 28 nolu
	/////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////// hesapların
	/////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////// otomatik
	/////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////// olmayan
	/////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////// hesap
	/////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////// olarak
	/////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////// tanımlandığı
	/////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////// için
	/////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////// üye
	/////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////// silme
	/////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////// işleminde
	/////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////// ilgili
	// hesapların otomatik açılmadığını farzederek hataya takılmasını önlemek
	/////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////// için
	/////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////// hem
	/////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////// otomatik
	/////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////// hem
	/////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////// de
	/////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////// otomatik
	/////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////// olmayan
	/////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////// hesap
	/////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////// statüsünde
	/////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////// tanımlanması
	/////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////// sağlandı.
	///////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
	public static final String NON_AUTO_ACCOUNTS = "'1','2','3','4','5','6','7','8','9','10','11','27','28','33','41','46','48','49','50','58'";

	public static final int MERNIS_REPLY_FLAG_1 = 1;
	public static final int MALIYE_MAX_QUERY_RESULT = 200;
	static final int KIMLIK_BILDIRIM_MAX_QUERY_RESULT = 200;
	public static final String MERNIS_KPS_MEMBERS_SEPERATOR = ",";

	public static final int MAX_TIC_SICIL_KAYIT_NO = 20;
	public static final int ACC_STAT_NOTIF_DURATION = 90;

	// CSV Constants
	public static final String ACCOUNT_TH12_CSV_MAX_ROW_COUNT = "ACCOUNT_TH12_CSV_MAX_ROW_COUNT";
	public static final String ACCOUNT_TH14_CSV_MAX_ROW_COUNT = "ACCOUNT_TH14_CSV_MAX_ROW_COUNT";
	public static final String ACCOUNT_TH50_DATE_CONTROL = "ACCOUNT_TH50_DATE_CONTROL";
	public static final String ACCOUNT_TH104_MAX_ROW_COUNT = "ACCOUNT_TH104_MAX_ROW_COUNT";
	public static final String ACCOUNT_TH202_MAX_ROW_COUNT = "ACCOUNT_TH202_MAX_ROW_COUNT";


	public static final String ACCOUNT_TH92_ACC_STAT_NOTIF_DURATION = "ACCOUNT_TH92_ACC_STAT_NOTIF_DURATION";

	// INV_LOG_OPERATIONS
	public static final String INV_LOG_OP_TH16 = "TH16";
	public static final String INV_LOG_OP_TH40 = "TH40";
	public static final String INV_LOG_OP_TH41 = "TH41";
	public static final String INV_LOG_OP_TH48 = "TH48";
	public static final String INV_LOG_OP_TH56_OLD_INVESTOR = "TH56_1";
	public static final String INV_LOG_OP_TH56_NEW_INVESTOR = "TH56_2";
	public static final String INV_LOG_OP_TH56_CSV_OLD_INVESTOR = "CSV_TH56_1";
	public static final String INV_LOG_OP_TH56_CSV_NEW_INVESTOR = "CSV_TH56_2";
	public static final String INV_LOG_OP_TH58 = "TH58";
	public static final String INV_LOG_OP_TH64 = "TH64";
	public static final String INV_LOG_OP_TH134 = "TH134";
	public static final String INV_LOG_OP_TH148 = "TH148";
	public static final String INV_LOG_OP_UPDATE_INVESTOR_ENGINE = "UPDATE_INVESTOR_ENGINE";

	// ACC_LOG_OPERATIONS
	public static final String ACC_LOG_OP_TH12 = "TH12";
	public static final String ACC_LOG_OP_TH12CSV = "TH12CSV";
	public static final String ACC_LOG_OP_TH13 = "TH13";
	public static final String ACC_LOG_OP_TH13CSV = "TH13CSV";
	public static final String ACC_LOG_OP_TH14 = "TH14";
	public static final String ACC_LOG_OP_TH16 = "TH16";
	public static final String ACC_LOG_OP_TH18 = "TH18";
	public static final String ACC_LOG_OP_TH26 = "TH26";
	public static final String ACC_LOG_OP_TH50 = "TH50";
	public static final String ACC_LOG_OP_TH10 = "TH10";
	public static final String ACC_LOG_OP_TH10_CSV = "TH10CSV";
	public static final String ACC_LOG_OP_TH56 = "TH56";
	public static final String ACC_LOG_OP_TH56_CSV = "TH56CSV";
	public static final String ACC_LOG_OP_TH60 = "TH60";
	public static final String ACC_LOG_OP_TH60CSV = "TH60CSV";
	public static final String ACC_LOG_OP_TH104 = "TH104";
	public static final String ACC_LOG_OP_TH104_CSV = "TH104CSV";
	public static final String ACC_LOG_OP_TH104_IPTAL = "TH105";
	static final String ACC_LOG_OP_SS56 = "SS56";
	public static final String ACC_LOG_OP_TH21 = "TH21";
	public static final String ACC_LOG_OP_TH120 = "TH120";
	public static final String ACC_LOG_OP_TH27 = "TH27"; /*
															 * Hesap hareketsizlik durumunun guncellendigini belirten islem tipidir
															 */
	static final String ACC_LOG_OP_TH128 = "TH128";
	public static final String ACC_LOG_OP_VOB_TVS_UPDATE = "VOB_TVS_UPDATE";

	public static final String MERNIS_STAT_UNKNOWN = "Unknown";
	public static final String MERNIS_STAT_KPS_ERROR = "KPS Error";

	public static final String MALIYE_STAT_UNKNOWN = "Unknown";
	public static final String MALIYE_STAT_GIB_ERROR = "GIB Error";

	static final long DATE_CONVERTER_PARAMETER = 1000 * 60 * 60 * 24;

	public final static String STAT_HAYIR = "H";
	public final static String STAT_EVET = "E";
	public final static String STAT_YES = "Y";
	public final static String STAT_NO = "N";
	public final static String STAT_LIMITED = "G";
	public final static String STAT_BILINMIYOR = "B";
	public final static String STAT_SILME = "S";

	public final static String ACCOUNT_TH114_FILE_RECORD_COUNT = "ACCOUNT_TH114_FILE_RECORD_COUNT";

	public static final String OP_STAT_GR = "GR";
	public static final String OP_STAT_GN = "GN";
	public static final String OP_STAT_ON = "ON";
	public static final String OP_STAT_GO = "GO";
	public static final String OP_STAT_IP = "IP";
	public static final String OP_STAT_SG = "SG";
	public static final String OP_STAT_SL = "SL";
	public static final String OP_STAT_DZ = "DZ";
	public static final String OP_STAT_DG = "DG";
	public static final String OP_STAT_OK = "OK";

	public static final String OP_TYPE_UPDATE = "U";
	public static final String OP_TYPE_CANCEL = "C";

	public static final String AP_FLAG_A = "A";
	public static final String AP_FLAG_P = "P";

	public static final String PROCESS_TYPE_APPROVE = "APPROVE";

	static final String PRINT_MERGE_REG_SEQUENCE = "SEQ_MERGE_REG_ORDER_NO";

	// purposes
	public static final String PURPOSE_NEW_TH156_REQUEST = "NEW_TH156_REQUEST";
	public static final String PURPOSE_DELETE_TH156_REQUEST = "DELETE_TH156_REQUEST";
	public static final String PURPOSE_UPDATE_TH156_REQUEST = "UPDATE_TH156_REQUEST";

	public static final String PURPOSE_CONFIRM_NEW_TH158_REQUEST = "CONFIRM_NEW_TH158_REQUEST";
	public static final String PURPOSE_CONFIRM_UPDATE_TH158_REQUEST = "CONFIRM_UPDATE_TH158_REQUEST";
	public static final String PURPOSE_CONFIRM_DELETE_TH158_REQUEST = "CONFIRM_DELETE_TH158_REQUEST";
	public static final String PURPOSE_CANCEL_TH158_REQUEST = "CANCEL_TH158_REQUEST";

	public static final String PURPOSE_CONTROL_QUALIFIED_INV = "CONTROL_QUALIFIED_INV";

	// types
	public static final String PROCESS_INSIDER_NEW = "NEW";
	public static final String PROCESS_INSIDER_DELETE = "DELETE";
	public static final String PROCESS_INSIDER_UPDATE = "UPDATE";
	public static final String PROCESS_INSIDER_CONFIRM_NEW = "CONFIRM_NEW";
	public static final String PROCESS_INSIDER_CONFIRM_DELETE = "CONFIRM_DELETE";
	public static final String PROCESS_INSIDER_CONFIRM_UPDATE = "CONFIRM_UPDATE";
	public static final String PROCESS_INSIDER_CANCEL = "CANCEL";

	// Vekalet işlemleri

	// purposes
	public static final String PURPOSE_NEW_TH160_REQUEST = "NEW_TH160_REQUEST";
	public static final String PURPOSE_DELETE_TH160_REQUEST = "DELETE_TH160_REQUEST";
	public static final String PURPOSE_UPDATE_TH160_REQUEST = "UPDATE_TH160_REQUEST";

	public static final String PURPOSE_CANCEL_TH162_REQUEST = "CANCEL_TH162_REQUEST";
	public static final String PURPOSE_CONFIRM_TH162_REQUEST = "CONFIRM_TH162_REQUEST";

	public static final String PURPOSE_PTT_KURYE_REPORT = "PTT_KURYE_REPORT";

	// types
	public static final String PROCESS_PROXY_NEW = "NEW";
	public static final String PROCESS_PROXY_DELETE = "DELETE";
	public static final String PROCESS_PROXY_UPDATE = "UPDATE";
	public static final String PROCESS_PROXY_CONFIRM_NEW = "CONFIRM_NEW";
	public static final String PROCESS_PROXY_CONFIRM_DELETE = "CONFIRM_DELETE";
	public static final String PROCESS_PROXY_CONFIRM_UPDATE = "CONFIRM_UPDATE";
	public static final String PROCESS_PROXY_CANCEL = "CANCEL";

	public static final String PROXY_OPSTAT_ACTIVE = "A";
	public static final String PROXY_OPSTAT_PASSIVE = "P";

	public static final String PROXY_OPTYPE_GIRIS = "GR";
	public static final String PROXY_OPTYPE_GUNCELLEME_GIRIS = "GN";
	public static final String PROXY_OPTYPE_SILME_GIRIS = "IP";
	public static final String PROXY_OPTYPE_ONAY = "ON";

	public static final String PROXY_OPTYPE_VEKALET_TANIMLAMA = "VT";

	public static final String PROXY_YES = "Y";
	public static final String PROXY_NO = "N";
	public static final String PROXY_BIT_TAR_NULL_VALUE = "00000000";

	public static final String PROXY_LOG_IPTAL_KAYDI = "IPTAL_KAYDI";
	public static final String PROXY_LOG_REGISTRY_NO = "REGISTRY_NO";
	public static final String PROXY_LOG_F_REGISTRY_NO = "F_REGISTRY_NO";
	public static final String PROXY_LOG_F_NAME = "F_NAME";
	public static final String PROXY_LOG_F_SURNAME = "F_SURNAME";
	public static final String PROXY_LOG_C_ACC = "C_ACC";
	public static final String PROXY_LOG_C_TRADE = "C_TRADE";
	public static final String PROXY_LOG_C_OTHER = "C_OTHER";
	public static final String PROXY_LOG_P_START_DATE = "P_START_DATE";
	public static final String PROXY_LOG_P_END_DATE = "P_END_DATE";
	public static final String PROXY_LOG_P_DESC = "P_DESC";
	public static final String TH164_COURIER_LIST_QUERY_MAX_RESULTCOUNT = "TH164_COURIER_LIST_QUERY_MAX_RESULTCOUNT";
	public static final String PURPOSE_DIVIDEND_REGISRTY_UPDATE = "DIVIDEND_REGISRTY_UPDATE";
	public static final String PURPOSE_NOTIFY_CHANGE_OF_QUALIFICATION_STAT = "NOTIFY_CHANGE_OF_QUALIFICATION_STAT";

	public static final String nextPage = "NEXT";
	public static final String prevPage = "PREV";
	public static final String firstPage = "FIRST";
	public static final String lastPage = "LAST";

	public static final String TARIH_20051018 = "20051018";
	public static final String MEMBER_CODE_SPK = "SPK";

	public static final String TH174_FILE_NAME_PREFIX = "NCMUYE_";

	public static final String ADDRESS_TYPE_HOME = "H";

	public static final String TH180_READ_FLAG = "0";
	public static final String READ = "1";
	public static final String ERROR = "9";
	public static final String PROCESS_MERGE = "M";

	public static final String BAN_TYPE_CODE_PAY_DEVIRLI_SATIS_KISITI = "3";
	public static final String BAN_TYPE_CODE_PAY_DEVIRSIZ_SATIS_KISITI = "4";
	public static final String BAN_TYPE_CODE_HALKA_ARZ_DIGER_PAY_DEVIRLI_SATIS_KISITI = "5";
	public static final String BAN_TYPE_CODE_HALKA_ARZ_DIGER_PAY_DEVIRSIZ_SATIS_KISITI = "6";

	public static final String SOURCE_TH104_C = "TH104_C";

	public static final String START_DATE = "2000-01-01T00:00:00";

	public final static String GENERAL_PARAM_TEMP_ADDRESS_ADNKS_CHECK_DAY_COUNT = "TEMP_ADDRESS_ADNKS_CHECK_DAY_COUNT";
	public final static String GENERAL_PARAM_TH34_ADNKS_CHECK_DAY_COUNT = "TH34_ADNKS_CHECK_DAY_COUNT";
	public static final String TH35_LIST_QUERY_MAX_RESULTCOUNT = "TH35_LIST_QUERY_MAX_RESULTCOUNT";
	public static final String GENERAL_PARAM_MKT_ACCOUNT_LIST = "MKT_ACCOUNT_LIST";

	public static final String GENERAL_PARAM_IVR_UPDATE_ADDRESS_SMS_MESSAGE = "IVR_UPDATE_ADDRESS_SMS_MESSAGE";
	public static final String GENERAL_PARAM_IVR_UPDATE_ADDRESS_EMAIL_MESSAGE = "IVR_UPDATE_ADDRESS_EMAIL_MESSAGE";
	public static final String GENERAL_PARAM_IVR_UPDATE_ADDRESS_SMS_TEMP_CODE = "IVR_UPDATE_ADDRESS_SMS_TEMP_CODE";
	public static final String GENERAL_PARAM_IVR_UPDATE_ADDRESS_EMAIL_TEMP_CODE = "IVR_UPDATE_ADDRESS_EMAIL_TEMP_CODE";

	
	public static final String SMS_CHANNEL = "S";
	public static final String EMAIL_CHANNEL = "E";
	
	public static final String TH192_SMS_TEMPLATE = "TH192_SMS";
	public static final String TH192_EMAIL_TEMPLATE = "TH192_EMAIL";
	public static final String TH192_EMAIL_SUBJECT = "TH192_EMAIL_SUBJECT";

	public static final String HATALI_VKN = "Hatalı VKN"; 
	public static final String HATALI_TCKN = "Aradığınız kriterlere uygun kayıt bulunamadı.";
	public static final String BILINMEYEN_HATA_TCKN = "Belirlenemeyen hata oluştu";
	
	//TH206 Constant
	public static final String HESAP_NO = "HESAP_NO"; 
	public static final String UYE_KODU = "UYE_KODU"; 
	
	public static final String GP_ACC_CLASS_LIST_WITHOUT_REGISTRY = "ACC_CLASS_LIST_WITHOUT_REGISTRY";
	
	
	public static final String TH208_MAX_ROW_COUNT = "TH208_MAX_ROW_COUNT";
	public static final String EYATIRIMCI_PENDING_TRADING_INSTRUCTIONS_MAX_ROW_COUNT = "EYATIRIMCI_PENDING_TRADING_INSTRUCTIONS_MAX_ROW_COUNT";
	public static final String EYATIRIMCI_REGISTRY_DIVIDEND_INFO_MAX_ROW_COUNT = "EYATIRIMCI_REGISTRY_DIVIDEND_INFO_MAX_ROW_COUNT";
	public static final String EYATIRIMCI_REGISTRY_DIVIDEND_INFO_MAX_LMT 	= "EYATIRIMCI_REGISTRY_DIVIDEND_INFO_MAX_LMT"; 
	
	public static final String SELECTED = "1";
	
	public static final String HESABA_TEDBIR = "H";
}
