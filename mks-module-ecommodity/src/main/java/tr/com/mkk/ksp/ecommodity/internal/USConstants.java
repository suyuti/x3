package tr.com.mkk.ksp.ecommodity.internal;

public interface USConstants {

	/**
	 * US16, US18 Purpose Group
	 */
	public static final String PURPOSE_ELUS_US16_NEW = "ELUS_US16_NEW";
	public static final String PURPOSE_ELUS_US18_CONFIRM = "ELUS_US18_CONFIRM";
	public static final String PURPOSE_ELUS_US18_CANCEL = "ELUS_US18_CANCEL";

	/**
	 * US30 Purpose Group
	 */
	public static final String PURPOSE_ELUS_NEW_CANCEL_FROM_LD = "ELUS_NEW_CANCEL_LD";
	public static final String PURPOSE_ELUS_NEW_CANCEL_FROM_AK = "ELUS_NEW_CANCEL_AK";
	public static final String ELUS_EXPORT_CANCEL_INFO = "ELUS_EXPORT_CANCEL_INFO";

	/**
	 * US32 purpose Group
	 */
	public static final String PURPOSE_ELUS_US32_CANCEL = "ELUS_US32_CANCEL";
	public static final String PURPOSE_ELUS_US32_APPROVE = "ELUS_US32_APPROVE";
	public static final String PURPOSE_ELUS_US32_ACCEPT_LDH_NOTIF = "ELUS_US32_ACCEPT_LDH_NOTIF";

	/**
	 * US34 purpose Group
	 */
	public static final String PURPOSE_ELUS_US34_FIRST_ACCEPT_AK = "ELUS_US34_FIRST_ACCEPT_AK";
	public static final String PURPOSE_ELUS_US34_FIRST_REFUSE_AK = "ELUS_US34_FIRST_REFUSE_AK";

	/**
	 * US36 purpose Group
	 */
	public static final String PURPOSE_ELUS_US36_ACCEPT_AK = "ELUS_US36_ACCEPT_AK";
	public static final String PURPOSE_ELUS_US36_CANCEL_AK = "ELUS_US36_CANCEL_AK";
	public static final String PURPOSE_ELUS_US36_REFUSE_AK = "ELUS_US36_REFUSE_AK";
	public static final String PURPOSE_ELUS_US36_FIRST_REFUSE_AK = "ELUS_US36_FIRST_REFUSE_AK";

	/**
	 * US38 purpose Group
	 */
	public static final String PURPOSE_ELUS_US38_FIRST_ACCEPT_LD = "ELUS_US38_FIRST_ACCEPT_LD";
	public static final String PURPOSE_ELUS_US38_FIRST_REFUSE_LD = "ELUS_US38_FIRST_REFUSE_LD";
	public static final String PURPOSE_ELUS_US38_CREATE_CANCEL_FORM_MESSAGE = "ELUS_US38_CREATE_CANCEL_FORM_MESSAGE";

	/**
	 * US40 purpose Group
	 */
	public static final String PURPOSE_ELUS_US40_ACCEPT_LD = "ELUS_US40_ACCEPT_LD";
	public static final String PURPOSE_ELUS_US40_REFUSE_LD = "ELUS_US40_REFUSE_LD";
	public static final String PURPOSE_ELUS_US40_CANCEL_LD = "ELUS_US40_CANCEL_LD";

	// US42
	public static final String PURPOSE_ELUS_US42_DEPO_CONTROL = "ELUS_US42_DEPO_CONTROL";
	public static final String PURPOSE_ELUS_US42_EXCHANGE_CONTRACTS = "ELUS_US42_EXCHANGE_CONTRACTS";

	// US72
	public static final String PURPOSE_US74_LAST_DEPOSIT_DATE_NOTIF = "US74_LAST_DEPOSIT_DATE_NOTIF";

	// US86
	public static final String PURPOSE_US86_ELUS_PROCESS_EXPIRED_ISIN_TRANSFER_NOTIF = "US86_ELUS_PROCESS_EXPIRED_ISIN_TRANSFER_NOTIF";
	public static final String PURPOSE_US86_ELUS_PROCESS_EXPIRED_ISIN_TRANS_INST_NOTIF = "US86_ELUS_PROCESS_EXPIRED_ISIN_TRANS_INST_NOTIF";
	public static final String PURPOSE_US86_ELUS_UPDATE_DATE_NOTIF = "US86_ELUS_UPDATE_DATE_NOTIF";
	public static final String PURPOSE_US86_ELUS_UPDATE_DATE_NOTIF_LD = "US86_ELUS_UPDATE_DATE_NOTIF_LD";
	
	
	// US286
	public static final String PURPOSE_US286_EXPIRED_ISIN_TRANS_NOTIF = "US286_EXPIRED_ISIN_TRANS_NOTIF";
	
	// US149
	public static final String PURPOSE_US149_ELUS_EXP_ADD_TRANS = "US149_ELUS_EXP_ADD_TRANS";
	public static final String PURPOSE_US149_ELUS_EXP_ADD_TRANS_LD = "US149_ELUS_EXP_ADD_TRANS_LD";
	
	 
	// US88
	public static final String PURPOSE_US88_LAST_DEPOSIT_DATE_NOTIF = "US88_LAST_DEPOSIT_DATE_NOTIF";

	// US95
	public static final String PURPOSE_US95_ELUS_TRADE_DOCUMENT_CREATE = "US95_ELUS_TRADE_DOCUMENT_CREATE";

	// US97
	public static final String PURPOSE_US97_UPDATE_ELUS_TRADE_DOCUMENT = "US97_UPDATE_ELUS_TRADE_DOCUMENT";

	// US140
	public static final String PURPOSE_ELUS_US140_NEW_BLOCKAGE = "ELUS_US140_NEW_BLOCKAGE";
	public static final String PURPOSE_ELUS_US140_CANCEL_BLOCKAGE = "ELUS_US140_CANCEL_BLOCKAGE";

	// US156
	public static final String PURPOSE_ELUS_TURIB_US156_ACCOUNT_BALANCE_CONTROL = "ELUS_TURIB_US156_ACCOUNT_BALANCE_CONTROL";
	// US Talimat Kodlar

	public static final String TBBLK = "TBBLK";

	/**
	 * Şube durum kodları
	 */
	public static final String SUBE_AKTIF = "A";

	/**
	 * İhraç tipleri
	 */
	public static final String AYNEN = "K";
	public static final String MISLEN_ACIK = "A";
	public static final String MISLEN_KAPALI = "Z";
	/**
	 * Durum Kodları
	 */
	public static final String ILK_GIRIS = "IG";
	public static final String MKK_ILK_GIRIS = "MG";
	public static final String MKK_ILK_ONAY = "MO";	
	public static final String ILK_ONAY = "IO";
	public static final String GIRIS = "GR";
	public static final String GUNCELLEME = "GN";
	public static final String ONAY = "ON";
	public static final String IPTAL = "IP";
	public static final String KABUL_GIRIS = "KG";
	public static final String KABUL_ONAY = "KO";
	public static final String RED_GIRIS = "RG";
	public static final String RED_ONAY = "RO";
	public static final String ONAY_ILK_RED = "AG";
	public static final String ONAY_RED = "AO";
	public static final String ILK_RED = "IR";
	public static final String RED_ONAY_LD = "OR";
	public static final String ONAY_IPTAL = "OI";

	/**
	 * İşlem Tipleri
	 */
	public static final String OP_TYPE_NEW = "N";
	public static final String OP_TYPE_CANCEL = "C";
	public static final String OP_TYPE_EXPORT = "E";
	public static final String OP_TYPE_DEFINITION = "T";
	public static final String OP_TYPE_UPDATE = "G";
	public static final String OP_TYPE_DEC = "D";
	public static final String OP_TYPE_INC = "I";

	public static final String CCITY_REF = "CCITY_REF";
	
	public static final String SEQ_ELUS_ISIN_ENTRY_REF_NO = "SEQ_ELUS_ISIN_ENTRY_REF_NO";
	public static final String GP_ELUS_ISIN_ENTRY_REQUEST_MIN_NO = "ELUS_ISIN_ENTRY_REQUEST_MIN_NO";
	public static final String GP_EC_EXPORT_BRANCH_SUB_CAPACITY  = "EC_EXPORT_BRANCH_SUB_CAPACITY";


	/**
	 * Process
	 */
	public static final String PROCESS_CONFIRM = "CONFIRM";
	public static final String PROCESS_CANCEL = "CANCEL";
	public static final String PROCESS_ACCEPT = "ACCEPT";
	public static final String PROCESS_REFUSE = "REFUSE";
	public static final String PROCESS_FIRST_ACCEPT = "FIRST_ACCEPT";
	public static final String PROCESS_FIRST_REFUSE = "FIRST_REFUSE";
	public static final String PROCESS_FIRST_REFUSE_FROM_ON = "FIRST_REFUSE_FROM_ON";
	public static final String PROCESS_APPROVE = "APPROVE";

	/**
	 * US06 PURPOSE GROUP
	 */
	public static final String PURPOSE_NEW_ELUS_ISIN_ENTRY = "NEW_ELUS_ISIN_ENTRY";
	public static final String PURPOSE_UPDATE_ELUS_ISIN_ENTRY = "UPDATE_ELUS_ISIN_ENTRY";
	public static final String PURPOSE_APPROVE_ELUS_ISIN_ENTRY = "APPROVE_ELUS_ISIN_ENTRY";
	public static final String PURPOSE_MKK_APPROVE_ELUS_ISIN_ENTRY = "MKK_APPROVE_ELUS_ISIN_ENTRY";
	public static final String PURPOSE_MKK_APPROVE_ELUS_ISIN_ENTRY_FOR_MG = "MKK_APPROVE_ELUS_ISIN_ENTRY_FOR_MG";	
	public static final String PURPOSE_MKK_APPROVE_ELUS_ISIN_ENTRY_FOR_MO = "MKK_APPROVE_ELUS_ISIN_ENTRY_FOR_MO";	
	public static final String PURPOSE_CANCEL_ELUS_ISIN_ENTRY = "CANCEL_ELUS_ISIN_ENTRY";
	public static final String PURPOSE_MKK_CANCEL_ELUS_ISIN_ENTRY = "MKK_CANCEL_ELUS_ISIN_ENTRY";	
	public static final String PURPOSE_LIST_ELUS_ISIN_ENTRY = "LIST_ELUS_ISIN_ENTRY";
	public static final String PURPOSE_MKK_LIST_ELUS_ISIN_ENTRY = "MKK_LIST_ELUS_ISIN_ENTRY";
	
	/**
	 * US10 PURPOSE GROUP
	 */
	public static final String CREATE_NEW_BRANCH_ADDRESS = "CREATE_NEW_BRANCH_ADDRESS";
	public static final String CREATE_NEW_BRANCH_ADDRESS_LD = "CREATE_NEW_BRANCH_ADDRESS_LD";
	public static final String CREATE_NEW_LD_YS_DETAIL = "CREATE_NEW_LD_YS_DETAIL";
	public static final String CREATE_UPDATE_LD_YS_DETAIL = "UPDATE_LD_YS_DETAIL";
	public static final String UPDATE_BRANCH_ADDRESS = "UPDATE_BRANCH_ADDRESS";
	public static final String CREATE_NEW_BRANCH_CAPACITY = "CREATE_NEW_BRANCH_CAPACITY";
	public static final String UPDATE_BRANCH_CAPACITY = "UPDATE_BRANCH_CAPACITY";
	public static final String PURPOSE_CREATE_NEW_BRANCH_SUB_CAPACITY = "CREATE_NEW_BRANCH_SUB_CAPACITY";
	public static final String PURPOSE_UPDATE_BRANCH_SUB_CAPACITY     = "UPDATE_BRANCH_SUB_CAPACITY";
	public static final String PURPOSE_GET_SUB_CAPACITY_LIST  = "GET_SUB_CAPACITY_LIST";
	
	
	/**
	 * US11 PURPOSE GROUP
	 */
	public static final String APPROVE_BRANCH = "APPROVE_BRANCH";
	public static final String REFUSE_BRANCH = "REFUSE_BRANCH";
	public static final String APPROVE_LD_YS_DETAIL = "APPROVE_LD_YS_DETAIL";
	public static final String REFUSE_LD_YS_DETAIL = "REFUSE_LD_YS_DETAIL";


	public static final String OP_TYPE_BRANCH_NEW = "NEW";
	public static final String OP_TYPE_BRANCH_UPDATE = "UPDATE";
	public static final String DELETED = "D";
	public static final String SELECTION_ADDRESS = "ADDRESS";
	public static final String SELECTION_CAPACITY = "CAPACITY";
	public static final String SELECTION_DETAIL = "DETAIL";

	/**
	 * US14 PURPOSE GROUP
	 */
	public static final String PURPOSE_ELUS_US14_NEW_ISIN_DETAIL = "ELUS_US14_NEW_ISIN_DETAIL";
	public static final String GENERAL_PARAM_US14_LAST_DEPO_SEC_TYPE = "US14_LAST_DEPO_SEC_TYPE";

	/**
	 * US15 PURPOSE GROUP
	 */
	public static final String PURPOSE_ELUS_US15_APPROVE_ISIN_DETAIL = "ELUS_US15_APPROVE_ISIN_DETAIL";
	public static final String PURPOSE_ELUS_US15_CANCEL_ISIN_DETAIL = "ELUS_US15_CANCEL_ISIN_DETAIL";
	public static final String PURPOSE_EC_ISIN_DETAIL_NOTIF = "EC_ISIN_DETAIL_NOTIF";

	/**
	 * US20 PURPOSE GROUP
	 */
	public static final String PURPOSE_ELUS_NEW_EXPORT = "ELUS_NEW_EXPORT";
	public static final String PURPOSE_A_RESULT = "A_RESULT";
	public static final String PURPOSE_A_OID = "A_OID";

	/**
	 * US22 PURPOSE GROUP
	 */
	public static final String PURPOSE_ELUS_CONFIRM_NEW_EXPORT = "ELUS_CONFIRM_NEW_EXPORT";
	public static final String PURPOSE_ELUS_CANCEL_NEW_EXPORT = "ELUS_CANCEL_NEW_EXPORT";
	public static final String PURPOSE_ELUS_FORM_MESSAGE = "ELUS_FORM_MESSAGE";

	public static final String PURPOSE_ELUS_US64_ELUS_FILE_DOWN = "US64_ELUS_FILE_DOWN";
	public static final String PURPOSE_ELUS_US64_ELUS_FTP_PARAM_UPDATE = "US64_ELUS_FTP_PARAM_UPDATE";

	
	
	/**
	 * RP353 PURPOSE GROUP
	 */
	public static final String PURPOSE_ELUS_RP355_EXPORT = "ELUS_RP355_EXPORT";
	public static final String PURPOSE_ELUS_RP355_CANCEL = "ELUS_RP355_CANCEL";
	public static final String PURPOSE_ELUS_RP355_EXPORT_CANCEL_DOCUMENTS= "ELUS_RP355_EXPORT_CANCEL_DOCUMENTS";


	/**
	 * RP353 PURPOSE GROUP
	 */
	public static final String PURPOSE_ELUS_RP382_AS_BELGESI = "ELUS_RP382_AS_BELGESI";

	public static final String FROM_AK = "AK";
	public static final String FROM_LD = "LD";
	public static final String FROM_YS = "YS";

	/**
	 * İşlem nedenleri
	 */

	public static final String OP_REASON_IPTAL = "IPTAL";

	public static final String LD_MBR_TYPE_OTHER = "D";

	/**
	 * SEQUENCE NAMES
	 */

	public static final String OP_TYPE_CANCEL_SEQUENCE = "SEQ_ELUS_CANCEL_REF_NO";
	public static final String OP_TYPE_EXPORT_SEQUENCE = "SEQ_ELUS_EXPORT_REF_NO";
	public static final String ELUS_CCITY_REF_NO = "SEQ_ELUS_CCITY_REF_NO";

	/**
	 * REGULAR EXPRESSION
	 */

	// Regular Expressions
	public static final String EMAIL_REG_EX = "[a-zA-Z0-9!$%&'*+/=?^_`~-]+(?:\\.[a-zA-Z0-9!#$%&'*+/=?^_`{|}~-]+)*@(?:[a-zA-Z0-9](?:[a-zA-Z0-9-]*[a-zA-Z0-9])?\\.)+[a-zA-Z0-9](?:[a-zA-Z0-9-]*[a-zA-Z0-9])?";

	/**
	 * Alım Satım Belgeleri
	 */

	public static final String SELL_FLAG = "S";
	public static final String BUY_FLAG = "B";

	public static final String LOOK_VERA = "0";

	public static final String SUBE_ISLEM_DURUMU_PASIF = "P";
	public static final String SUBE_ISLEM_DURUMU_AKTIF = "A";
	public static final String SUBE_ISLEM_DURUMU_ASKI_IHRAC_YAPAMAZ = "C";
	public static final String SUBE_ISLEM_DURUMU_ASKI_IHRAC_IPTAL_YAPAMAZ = "G";
	public static final String SUBE_ISLEM_DURUMU_IHRAC_IPTAL = "I";


	public static String ELUS_FORM_REPORT_FILE_NAME = "ELUS_FORM.jrxml";
	public static String ELUS_CANCEL_FORM_REPORT_FILE_NAME = "ELUS_CANCEL_FORM.jrxml";

	public static String GENERAL_PARAM_TBS_NUMBER_OF_RECORDS = "TBS_NUMBER_OF_RECORDS";

	// US142
	public static final String TUBAS_TB_NAME = "UIB";
	public static final String GENERAL_PARAM_ELUS_BLOCKAGE_SUB_ACC_CODE = "ELUS_BLOCKAGE_SUB_ACC_CODE";
	public static final String GENERAL_PARAM_US142_PACKAGE_SIZE = "US142_PACKAGE_SIZE";
	public static final String GENERAL_PARAM_US144_PACKAGE_SIZE = "US144_PACKAGE_SIZE";
	public static final String GENERAL_PARAM_US145_PACKAGE_SIZE = "US145_PACKAGE_SIZE";

	// US144
	public static final String US144_ERROR_DESC = "ERROR_DESC";
	public static final String US_PROCESS_PACKAGE_OID = "PROCESS_PACKAGE_OID";
	
	// DEFAULT DEĞERLER
	public static final String US_DEFAULT_PRIORITY = "50";
	public static final String US_DEFAULT_CSD_PRIORITY = "0";

	// US12
	public static final String PURPOSE_US12_ADD_BRANCH_USER_AUTH = "ELUS_ADD_BRANCH_USER_AUTH";
	public static final String PURPOSE_US12_REMOVE_BRANCH_USER_AUTH = "ELUS_REMOVE_BRANCH_USER_AUTH";

	// US86
	public static final String LDH = "LDH";
	
	//US06
	public static final String US_REFERENCE = "REFERENCE";
	public static final String US_BIST_CODE = "BIST_CODE";
	public static final String US_TVS_CODE = "TVS_CODE";
	public static final String US_LD_MBR_CODE = "LD_MBR_CODE";
	public static final String US_BRANCH_CODE = "BRANCH_CODE";
	public static final String US_LDMEMBER = "LDMEMBER";
	public static final String US_BRANCH = "BRANCH";
	
	public static final String US_CFI = "CFI";
	public static final String US_COMM_CLASS_OID = "COMM_CLASS_OID";
	public static final String US_COMM_CLASS = "COMM_CLASS";
	
	public static final String US_COMM_GROUP_OID = "COMM_GROUP_OID";
	public static final String US_COMM_GROUP = "COMM_GROUP";

	public static final String US_COMM_SUBGROUP_OID = "COMM_SUBGROUP_OID";
	public static final String US_COMM_SUBGROUP = "COMM_SUBGROUP";
	
	public static final String US_COMM_TYPE_OID = "COMM_TYPE_OID";
	public static final String US_COMM_TYPE = "COMM_TYPE";

	public static final String US_SEC_TYPE_CODE = "SEC_TYPE_CODE";
	public static final String US_SEC_CLASS_CODE = "SEC_CLASS_CODE";
	
	public static final String US_ENTRY_DATE = "ENTRY_DATE";
	public static final String US_APPROVE_DATE = "APPROVE_DATE";
	public static final String US_ENTRY_START_DATE = "ENTRY_START_DATE";
	public static final String US_ENTRY_END_DATE = "ENTRY_END_DATE";	
	
	public static final String US_HARVERST_DATE = "HARVERST_DATE";
	public static final String US_HARVEST_DATE  = "HARVEST_DATE";
	public static final String US_ISIN = "ISIN";
	public static final String US_ISIN_DESC = "ISIN_DESC";
	public static final String US_LAST_DEPOSIT_START_DATE = "LAST_DEPOSIT_START_DATE";
	public static final String US_LAST_DEPOSIT_END_DATE = "LAST_DEPOSIT_END_DATE";

	public static final String US_MBR_OID = "MBR_OID";
	public static final String US_ORIGIN = "ORIGIN";
	public static final String US_OBJID = "OBJID";
	public static final String US_OP_STAT = "OP_STAT";
	
	public static final String DEFAULT_CFI = "ITAXXX";
	

	public static final String US_ORDER_INDEX = "ORDER_INDEX";
	public static final String US_REFUSE_REASON = "REFUSE_REASON";
	
	public static final String PRODUCTION_DATE = "PRODUCTION_DATE";
	public static final String US06_SEC_TYPE_DATE = "US06_SEC_TYPE_DATE";
	
	
	//US08
	
	public static final String ELUS_ISIN_YENI = "Y";
	public static final String ELUS_ISIN_GUNCELLEME = "G";

	// US34AU Constants
	public static final String MERNIS_TAXNO = "MERNIS_TAXNO";
	public static final String MEMBER_ID = "MEMBER_ID";
	public static final String ACC_NO = "ACC_NO";
	public static final String AD_SOYAD_UNVAN = "AD_SOYAD_UNVAN";
	public static final String REF_NO = "REF_NO";
	public static final String HESAP_AD_SOYAD_UNVAN = "HESAP_AD_SOYAD_UNVAN";
	public static final String LD_MBR_ID = "LD_MBR_ID";
	public static final String BRANCH_CODE = "BRANCH_CODE";
	public static final String AK_MBR_ID = "AK_MBR_ID";
	public static final String TCKN_OR_VKN = "TCKN_OR_VKN";
	public static final String NAME_SURNAME_TITLE = "NAME_SURNAME_TITLE";
	public static final String EMAIL = "EMAIL";
	public static final String TEL = "TEL";
	public static final String ISIN = "ISIN";
	public static final String ISIN_DESC = "ISIN_DESC";
	public static final String ISIN_MIC_OID = "ISIN_MIC_OID";
	public static final String ISIN_DEF = "ISIN_DEF";
	public static final String AMOUNT = "AMOUNT";
	public static final String CUSTODY_TYPE = "CUSTODY_TYPE";
	public static final String ADD_DEF_CODE = "ADD_DEF_CODE";
	public static final String COMM_UNIT = "COMM_UNIT";
	public static final String COMM_TYPE = "COMM_TYPE";
	public static final String COMM_CLASS = "COMM_CLASS";
	public static final String COMM_GROUP = "COMM_GROUP";
	public static final String COMM_SUBGROUP = "COMM_SUBGROUP";
	public static final String LAST_DEPOSIT_DATE = "LAST_DEPOSIT_DATE";
	public static final String EXP_REG_LAST_DEPO_DATE = "EXP_REG_LAST_DEPO_DATE";
	public static final String REASON = "REASON";
	public static final String ILK_AD_SOYAD_UNVAN = "ILK_AD_SOYAD_UNVAN";
	public static final String MBR_ID = "MBR_ID";
	public static final String TABLE = "TABLE";
	public static final String CHECK = "Check";
	public static final String SELECTED = "SELECTED";
	public static final String OP_STAT = "OP_STAT";
	public static final String STARTER_MBR = "STARTER_MBR";
	public static final String OP_START_MBR_ID = "OP_START_MBR_ID";
	public static final String TITLE = "TITLE";
	public static final String EC_OPERATION_ENTRIES_OBJID = "EC_OPERATION_ENTRIES_OBJID";

	
	// US382AU Constants
	public static final String CONTENT = "CONTENT";
	public static final String FILE_NAME = "FILE_NAME";
	public static final String CORE_MESSAGE = "CORE_MESSAGE";
	public static final String CORE_INFO_MESSAGE_ID = "CORE_INFO_MESSAGE_ID";
	public static final String PATH = "PATH";
	public static final String DIRECTORY = "DIRECTORY";
	public static final String FIRST_DAY_OF_PREVIOUS_YEAR = "FIRST_DAY_OF_PREVIOUS_YEAR";
	public static final String AL_SAT_BELGE_NO_1 = "AL_SAT_BELGE_NO_1";
	public static final String AL_SAT_BELGE_NO_2 = "AL_SAT_BELGE_NO_2";
	public static final String URUN_TURU = "URUN_TURU";
	public static final String HESAP_NO = "HESAP_NO";
	public static final String UYE = "UYE";
	public static final String OP_TYPE = "OP_TYPE";
	public static final String TARIH1 = "TARIH1";
	public static final String TARIH2 = "TARIH2";
	public static final String MBR_ACC_NO = "MBR_ACC_NO";
	public static final String OP_DATE = "OP_DATE";
	public static final String ACCEPT_DATE = "ACCEPT_DATE";
	public static final String SEC_TYPE_DESC = "SEC_TYPE_DESC";
	public static final String DATE_OID = "DATE_OID";
	public static final String RP382_ELUS_ALIM_SATIM_BELGESI = "RP382_ELUS_ALIM_SATIM_BELGESI";	
	public static final String ECOMMODITY_RP382_MAX_ROW_COUNT = "ECOMMODITY_RP382_MAX_ROW_COUNT";	
	public static final String ECOMMODITY_RP382_PAGESIZE = "ECOMMODITY_RP382_PAGESIZE";
	public static final String ECOMMODITY_RP382_SELECT_ALL_ALLOWED = "ECOMMODITY_RP382_SELECT_ALL_ALLOWED";
	public static final String ELUS_IPTAL_FORM_TITLE = "ELÜS İPTAL FORMU";
	public static final String ONLY_ACTIVE = "ONLY_ACTIVE";
	public static final String COMMODITY_TYPE = "COMMODITY_TYPE";
	public static final String COMMODITY_CLASS = "COMMODITY_CLASS";
	public static final String COMMODITY_GROUP = "COMMODITY_GROUP";
	public static final String COMMODITY_SUBGROUP = "COMMODITY_SUBGROUP";
			
	//US38AU Constants
	public static final String CORE_DATA = "CORE_DATA";
	public static final String FORM_TITLE = "FORM_TITLE";
	public static final String LD_MBR_ID_TITLE = "LD_MBR_ID_TITLE";
	public static final String BRANCH_CODE_NAME = "BRANCH_CODE_NAME";
	public static final String BRANCH_ADDRESS = "BRANCH_ADDRESS";
	public static final String AK_MBR_ID_TITLE = "AK_MBR_ID_TITLE";
	public static final String NAME_TITLE = "NAME_TITLE";
	public static final String ADDRESS = "ADDRESS";
	public static final String COMM_TYPE_GROUP = "COMM_TYPE_GROUP";
	public static final String COMM_SUBGROUP_CLASS = "COMM_SUBGROUP_CLASS";
	public static final String ENTRY_USERCODE = "ENTRY_USERCODE";
	public static final String APP_USERCODE = "APP_USERCODE";
	public static final String ELUS_REF_NO = "ELUS_REF_NO";
	public static final String MBR_TITLE = "MBR_TITLE";
	public static final String OID = "OID";
	public static final String AYNEN_ELUS_REF = "AYNEN_ELUS_REF";
	public static final String ADD_DEF_OID = "ADD_DEF_OID";
	public static final String ADD_DEF_DESC = "ADD_DEF_DESC";
	public static final String FROM_ONLINE_INTEGRATION = "FROM_ONLINE_INTEGRATION";
	public static final String GUN = "GUN";
	public static final String MIKTAR = "MIKTAR";
	public static final String LIST = "LIST";
	public static final String OBJID = "OBJID";
	public static final String PROCESS_TYPE = "PROCESS_TYPE";
	public static final String DELIVERED_AMOUNT = "DELIVERED_AMOUNT";

	// US60

	public static final String TB_ORDER_SEQ = "TB_ORDER_SEQ";
	public static final String RCV_MBR_ID = "RCV_MBR_ID";
	public static final String RCV_ACC_NO = "RCV_ACC_NO";
	public static final String VL_END_TIME = "VL_END_TIME";
	public static final String SATIS_MIKTARI = "SATIS_MIKTARI";
	
	// US74

	public static final String RUN_DATE = "RUN_DATE";
	public static final String US74_DATE_COUNT = "US74_DATE_COUNT";
	public static final String SOURCE_FTP_PARAM = "SOURCE_FTP_PARAM";
	public static final String DESTINATION_FTP_PARAM = "DESTINATION_FTP_PARAM";
	public static final String TYPE = "TYPE";
	public static final String PURPOSE = "PURPOSE";

	//US64AU Constants
	
	public static final String IN_PROCESS = "IN_PROCESS";
	public static final String OUT_PROCESS = "OUT_PROCESS";
	public static final String FTP_PARAM = "FTP_PARAM";
	public static final String STOCK_CODE = "STOCK_CODE";
	public static final Object GET_FTP_PARAM = "GET_FTP_PARAM";
	public static final String FILE_FILTER = "FILE_FILTER";
	public static final String FILE_PATH = "FILE_PATH";
	public static final String TICARET_BORSASI = "TICARET_BORSASI";
	public static final String DIZIN = "DIZIN";
	public static final String FILE_DATE = "FILE_DATE";
	public static final Object UPDATE_FTP_PARAM = "UPDATE_FTP_PARAM";
	public static final String FILE_DOWNLOAD_PATH = "FILE_DOWNLOAD_PATH";
	public static final Object DOWNLOAD = "DOWNLOAD";
	public static final String FILE_DOWNLOAD_FILTER = "FILE_DOWNLOAD_FILTER";
	public static final String IN_PROCESS_QUERY = "inProcess";
	public static final String STOCK_CODE_QUERY = "stockCode";
	public static final String OUT_PROCESS_QUERY = "outProcess";
	public static final String IN_FTP_PARAM_QUERY = "inFtpParam";
	public static final String OUT_FTP_PARAM_QUERY = "outFtpParam";
	public static final Object PROCESS_TYPE_STOCK = "STOCK";
	public static final Object PROCESS_TYPE_SERVICE_RESULT_FILES = "SERVICE";
	public static final Object PROCESS_TYPE_DOWLOAD_SERVICE_RESULT_FILES = "DOWNLOAD_SERVICE_RESULT";
	
	
	//US10 Constants
	
	public static final String BRANCH_STOCK = "BRANCH_STOCK";
	public static final String BRANCH_OP_STAT = "BRANCH_OP_STAT";
	public static final String BRANCH_AUTH_MBR = "BRANCH_AUTH_MBR";
	public static final String BRANCH_NAME = "BRANCH_NAME";
	public static final String BRANCH_CAPACITY = "BRANCH_CAPACITY";
	public static final String BREAK_OFF_YS = "BREAK_OFF_YS";
	public static final String BRANCH_AGENT = "BRANCH_AGENT";
	public static final String BRANCH_EMAIL = "BRANCH_EMAIL";
	public static final String BRANCH_TELNO = "BRANCH_TELNO";
	public static final String BRANCH_CITY = "BRANCH_CITY";
	public static final String BRANCH_COUNTY = "BRANCH_COUNTY";
	public static final String BRANCH_OID = "BRANCH_OID";
	public static final String MBR_OID = "MBR_OID";
	public static final String USER_TYPE = "USER_TYPE";
	public static final String USER_OID = "USER_OID";
	public static final String AUTH_LIST = "AUTH_LIST";
	public static final String SEC_TYPE = "SEC_TYPE";
	public static final String SEC_TYPE_OID = "SEC_TYPE_OID";
	public static final String CAPACITY = "CAPACITY";
	public static final String LD_CAPACITY = "LD_CAPACITY";
	public static final String LD_MEMBER = "LD_MEMBER";
	public static final String SHORT_NAME = "SHORT_NAME";
	public static final String START_DATE = "START_DATE";
	public static final String END_DATE = "END_DATE";
	public static final String MEMBER_TYPE = "MEMBER_TYPE";
	public static final String SEC_TYPE_CODES = "SEC_TYPE_CODES";
	public static final String LD_YS_DEFINITION = "LD_YS_DEFINITION";
	
	public static final String US10_ERROR_DESC = "Kapasite tanımlama işlevi için kapasite bilgisi sıfırdan farklı olmalıdır.";
	public static final String SUCCESS = "İşlem başarılı şekilde gerçekleşmiştir.";
	
	public static final String OBJID_PARAM_QUERY = "objid";	
	public static final String INST_OID_PARAM_QUERY = "instOid";
	public static final String OPSTAT_PARAM_QUERY = "opStat";
	public static final String OPTYPE_PARAM_QUERY = "opType";
	public static final String RECORD_STATUS_UPDATE_PARAM_QUERY = "recordStatusUpdate";
	public static final String INS_STAT_PARAM_QUERY = "insStat";
	public static final String CANCEL_INST_OID_PARAM_QUERY = "cancelInstOid";
	public static final String RECORD_STATUS_PARAM_QUERY = "recordStatus";
	public static final String COMMERIAL_EXCHANGE_NAME = "commercialExchangeName";


	//US11 Constants
	
	public static final String SELECTION = "SELECTION";
	public static final String BRANCHLOG_OID = "BRANCHLOG_OID";
	public static final String CAPACITY_OID = "CAPACITY_OID";
	
	public static final String US18_ERROR_DESC = "Kaydın durumu OP_STAT='GN' olmalıdır.";
	public static final String US19_ERROR_DESC = "Kaydın durumu OP_STAT='GR' olmalıdır.";

	// US40 Constants
	public static final String DAY_COUNT = "DAY_COUNT";

	// US44 Constants

	public static final String SETTLEMENT_DATE = "SETTLEMENT_DATE";
	public static final String VERA_QUEUE_NUMBER = "VERA_QUEUE_NUMBER";
	public static final String INST_OID = "INST_OID";
	public static final String COMMERCIAL_EXCHANGE_NAME = "COMMERCIAL_EXCHANGE_NAME";
	public static final String DEPOSITORY_COUNT = "DEPOSITORY_COUNT";
	public static final String TB_ORDER_SEQ_NO = "TB_ORDER_SEQ_NO";
	public static final String DEPO_ELUS_FILE_NAME = "DEPO_ELUS_FILE_NAME";
	public static final String DAY_COUNT_LIST = "DAY_COUNT_LIST";
	public static final String TODAY_STR = "TODAY_STR";
	public static final String DEPO_DAY_COUNT = "DEPO_DAY_COUNT";

	// US45 Constants

	public static final String INS_STAT = "INS_STAT";
	public static final String CANCEL_INST_OID = "CANCEL_INST_OID";
	public static final String RECORD_STATUS = "RECORD_STATUS";
	public static final String NEW_INST_OID = "NEW_INST_OID";
	public static final String DATE = "DATE";
	public static final String TBBLK_INST_OID = "TBBLK_INST_OID";
	public static final String TBBLI_INST_OID = "TBBLI_INST_OID";
	public static final String RUN_DETAIL = "RUN_DETAIL";
	public static final String MKK_INST_OID = "MKK_INST_OID";
	public static final String MKK_INST_CODE_OID = "MKK_INST_CODE_OID";
	public static final String RUN_DESC = "RUN_DESC";
	public static final String TB_NAME = "TB_NAME";
	public static final String ORDER_SEQ_NO = "ORDER_SEQ_NO";
	public static final String CONTRACT_OID = "CONTRACT_OID";

	// US74 Constants

	public static final String MBR_ID_OID = "MBR_ID_OID";
	public static final String USER_CODE_OID = "USER_CODE_OID";
	public static final String FOLDER_NAME = "FOLDER_NAME";
	public static final String REPORT_SUBJECT = "REPORT_SUBJECT";
	

	// US84 Constants

	public static final String MKK_INST_ID = "MKK_INST_ID";
	public static final String MKK_INST_SEQ_NO = "MKK_INST_SEQ_NO";
	public static final String MKK_INST_DATE = "MKK_INST_DATE";
	public static final String MKK_INST_ADD_DEF_CODE_OID = "MKK_INST_ADD_DEF_CODE_OID";
	public static final String MKK_INST_STATUS = "MKK_INST_STATUS";
	public static final String MKK_INST_TIME = "MKK_INST_TIME";
	public static final String MKK_INST_AMOUNT = "MKK_INST_AMOUNT";
	public static final String MKK_INST_REMAINDER = "MKK_INST_REMAINDER";
	public static final String MKK_INST_START_DATE = "MKK_INST_START_DATE";
	public static final String MKK_INST_START_TIME = "MKK_INST_START_TIME";
	public static final String MKK_INST_END_DATE = "MKK_INST_END_DATE";
	public static final String MKK_INST_END_TIME = "MKK_INST_END_TIME";
	public static final String MKK_INST_PIECED = "MKK_INST_PIECED";
	public static final String MKK_INST_PRIORITY = "MKK_INST_PRIORITY";
	public static final String MKK_INST_FROM_MEMBER_OID = "MKK_INST_FROM_MEMBER_OID";
	public static final String MKK_INST_TO_MEMBER_OID = "MKK_INST_TO_MEMBER_OID";
	public static final String MKK_INST_FROM_ACC_OID = "MKK_INST_FROM_ACC_OID";
	public static final String MKK_INST_TO_ACC_OID = "MKK_INST_TO_ACC_OID";
	public static final String MKK_INST_ISINMIC_OID = "MKK_INST_ISINMIC_OID";
	public static final String MKK_INST_FROM_SUB_OID = "MKK_INST_FROM_SUB_OID";
	public static final String MKK_INST_TO_SUB_OID = "MKK_INST_TO_SUB_OID";
	public static final String MKK_INST_CSD_PRIORITY = "MKK_INST_CSD_PRIORITY";
	public static final String MKK_INST_MSG_SEQ_NO = "MKK_INST_MSG_SEQ_NO";
	public static final String MKK_INST_MSG_ID_OID = "MKK_INST_MSG_ID_OID";
	public static final String MEMBER_ID_OID = "MEMBER_ID_OID";

	// US86 Constants
	public static final String SDR_CSD_ACC_ID_OID = "SDR_CSD_ACC_ID_OID";
	public static final String SDR_MBR_ID_OID = "SDR_MBR_ID_OID";
	public static final String MKK_INST_CODE = "MKK_INST_CODE";
	public static final String EC_EXP_ISIN_TRANS_OID = "EC_EXP_ISIN_TRANS_OID";

	// US96 Constats

	public static final String CREATE_ELUS_TRADE_DOC_SETTLEMENT_DATE = "CREATE_ELUS_TRADE_DOC_SETTLEMENT_DATE";
	public static final String ELUS_TRADE_DOC_FORM_REPORT_FILE_NAME = "ELUS_TRADE_DOCUMENT_FORM.jrxml";
	public static final String ELUS_TRADE_DOC_FORM_FILE_DIRECTORY = "/forms/";

	// US98 Constants

	public static final String SEND_EMAIL_ELUS_TRADE_DOC_SETTLEMENT_DATE = "SEND_EMAIL_ELUS_TRADE_DOC_SETTLEMENT_DATE";
	public static final String ELUS_TRADE_DOC_EMAIL_SUBJECT = "ELUS_TRADE_DOC_EMAIL_SUBJECT";
	public static final String ELUS_TRADE_DOC_EMAIL_BODY = "ELUS_TRADE_DOC_EMAIL_BODY";
	public static final String ELUS_TRADE_DOC_SEND_EMAIL_PERIOD = "I";

	// US99 Constants

	public static final String PUT_FTP_ELUS_TRADE_DOC_SETTLEMENT_DATE = "PUT_FTP_ELUS_TRADE_DOC_SETTLEMENT_DATE";

	// US100 Constants

	public static final String GET_ELUS_TRADE_DOC_LIMIT = "GET_ELUS_TRADE_DOC_LIMIT";
	public static final String SEQ_PURCHASE_SALE_DOCUMENT_NO = "SEQ_PURCHASE_SALE_DOCUMENT_NO";

	// US156

	public static final String MARKET_TEVERRUK = "T";
	public static final String MARKET_SPOT = "S";
	public static final String TRTURIB = "TRTURIB";
	public static final String TRTURIS = "TRTURIS";
	
	public static final String MBR_CODES_FOR_TURIBSERVICES = "MBR_CODES_FOR_TURIBSERVICES";

	// USUtil Constants

	public static final String SEQ_INSTRUCTION_ID = "SEQ_INSTRUCTION_ID";
	public static final String ELUS_INSTRUCTION_ID = "ELUS_INSTRUCTION_ID";

	public static final String FORM_NAME_EXPORT = "ELÜS İHRAÇ FORMU";
	
	public static final String OP_TYPE_ONAY  = "ONAY";
	public static final String OP_TYPE_IPTAL = "IPTAL";

	public static final String STARTER_MBR_LD = "LD";
	public static final String STARTER_MBR_AK = "AK";

	public static final String DONE = "D";
	
	public static final String GENERAL_PARAM_US42_VL_END_TIME = "US42_VL_END_TIME";

	public static final String SELECT_CHECK_MESSAGE = "En az bir geçerli kaydı işaretleyiniz!";
	public static final String USE_ANOTHER_USER_MESSAGE = "Kayıt başka bir kullanıcı tarafından kullanılmakta.";
	public static final String DEPO_GUN = "DEPO_GUN_";
	public static final String INST_TABLE = "INST_TABLE";
	public static final String STOCK_TABLE = "STOCK_TABLE";
	public static final String DEPO_GUN_SAYISI = "DEPO_GUN_SAYISI";
	public static final String AK_MBR_TITLE = "AK_MBR_TITLE";
	public static final String LD_MBR_TITLE = "LD_MBR_TITLE";
	public static final String REFERANS_NO = "REFERANS_NO";
	public static final String MKK_INST_DONT_ADD_ELUS_BALANCE_LOG = "MKK_INST_DONT_ADD_ELUS_BALANCE_LOG";
	public static final String MKK_INST_ACC_OID = "MKK_INST_ACC_OID";
	public static final String MKK_INST_SUB_ACC_OID = "MKK_INST_SUB_ACC_OID";
	public static final String MKK_INST_ISINS_MIC_OID = "MKK_INST_ISINS_MIC_OID";
	public static final String MKK_INST_MBR_ID_OID = "MKK_INST_MBR_ID_OID";
	public static final String MKK_INST_BALANCE = "MKK_INST_BALANCE";
	public static final String DEAD_NOTIF_MESSAGE_OID = "DEAD_NOTIF_MESSAGE_OID";
	public static final String DEAD_MESSAGE_JMS_MESSAGE_ID = "DEAD_MESSAGE_JMS_MESSAGE_ID";
	public static final String DEAD_MESSAGE_PURPOSE = "DEAD_MESSAGE_PURPOSE";
	public static final String MAKE_NOTIF = "MAKE_NOTIF";
	public static final String IS_DVP_CONTACT_EXISTS = "IS_DVP_CONTACT_EXISTS";
	public static final String IS_CONTACT_DEPO_EXISTS = "IS_CONTACT_DEPO_EXISTS";
	public static final String REFERENCE_NO = "REFERENCE_NO";
	public static final String FROM_MEMBER = "FROM_MEMBER";
	public static final String RCV_MEMBER = "RCV_MEMBER";
	public static final String FROM_ACC = "FROM_ACC";
	public static final String RCV_ACC = "RCV_ACC";
	public static final String TRADE_DATE = "TRADE_DATE";
	public static final String FROM_MBR_OID = "FROM_MBR_OID";
	public static final String RCV_MBR_OID = "RCV_MBR_OID";
	public static final String FROM_ACC_OID = "FROM_ACC_OID";
	public static final String RCV_ACC_OID = "RCV_ACC_OID";
	public static final String ADD_DEF_CODE_OID = "ADD_DEF_CODE_OID";
	public static final String ERROR_CODE_OID = "ERROR_CODE_OID";
	public static final String ERROR_DESC = "ERROR_DESC";
	public static final String ERROR_OCCURED = "ERROR_OCCURED";
	
	public static final String INST_START_TIME = "000000";
	public static final String INST_END_TIME = "235900";
	
	public static final String DEFAULT_COMM_UNIT = "KG";
	
	public static final String SET_SALES_RESTRICTION_LIST_COUNT = "SET_SALES_RESTRICTION_LIST_COUNT";
	
	public static final String GP_ELUS_ISIN_WEB_SERVICE_ACTIVE = "ELUS_ISIN_WEB_SERVICE_ACTIVE";
	
	public static final String TVS_CODE_PLACE = "(   )";
	
	public static final String TVS_MULTI_ISIN_ERROR_CODE = "26";
	public static final String TVS_RESPONSE_ISIN_SUCCEED = "0";

	
	public static final int MAX_ISIN_DESC_LENGTH = 200;
	
	public static final String GP_OI_TOB_SERVICE_MAX_RESULT = "OI_TOB_SERVICE_MAX_RESULT";
	
	public static final String GENERAL_PARAM_RP418_SCREEN_REPORT_DAYS_BETWEEN_TWO_DATE 	= "RP418_SCREEN_REPORT_DAYS_BETWEEN_TWO_DATE";
	public static final String GENERAL_PARAM_RP418_ZIP_REPORT_DAYS_BETWEEN_TWO_DATE 	= "RP418_ZIP_REPORT_DAYS_BETWEEN_TWO_DATE";
	public static final String GENERAL_PARAM_RP419_SCREEN_REPORT_DAYS_BETWEEN_TWO_DATE 	= "RP419_SCREEN_REPORT_DAYS_BETWEEN_TWO_DATE";
	public static final String GENERAL_PARAM_RP419_ZIP_REPORT_DAYS_BETWEEN_TWO_DATE 	= "RP419_ZIP_REPORT_DAYS_BETWEEN_TWO_DATE";

	public static final String GP_ELUS_EXC_REG_INFO = "ELUS_EXC_REG_INFO";
	public static final String GP_ELUS_EXC_REG_SEC_TYPE = "ELUS_EXC_REG_SEC_TYPE";
	
	public static final String US86_QUERY_TYPE_ALL = "A";
	public static final String US86_QUERY_TYPE_EXCEPTIONAL = "E";
	public static final String US86_QUERY_TYPE_NOT_EXCEPTIONAL = "NE";
	
	//US262 Constants
	public static final String TVS_TTD_POOL_ACCOUNT_NUMBER = "TVS_TTD_POOL_ACCOUNT_NUMBER";
	
	// US94 Constants
	public static final String SALES_RESTR_SUB_ACC_CODES  = "SALES_RESTR_SUB_ACC_CODES";
	public static final String CANCEL_SALES_RESTR_SUB_ACC_CODES = "CANCEL_SALES_RESTR_SUB_ACC_CODES";

	
}