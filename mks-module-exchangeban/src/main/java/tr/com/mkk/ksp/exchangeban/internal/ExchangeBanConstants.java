/*
 * Created on 10.Tem.2004
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.exchangeban.internal;

/**
 *
 * To change the template for this generated type comment go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
public interface ExchangeBanConstants {

	// mesajla ilgili gelen common bilgiler..
	public static final String MESSAGE_SENDER_USER = "SENDER";
	public static final String MESSAGE_SENDER_MEMBER_CODE = "SENDER_MEMBER";
	public static final String MESSAGE_PURPOSE = "PURPOSE";
	public static final String MESSAGE_MESSAGE_OID = "MESSAGE_OID";
	public static final String MESSAGE_TYPE_CODE = "TYPE";

	public static final String NOTIFY_BANNED_ID_MATCH = "NOTIFY_BANNED_ID_MATCH";

	// IY PURPOSE GROUP
	public static final String PURPOSE_IY_NEW_BAN_NOTIF_BY_EMAIL = "NEW_EXCH_BAN_NOTIF_BY_EMAIL";
	public static final String PURPOSE_IY_NEW_BAN_NOTIF_INSTR_BY_EMAIL = "NEW_EXCH_BAN_NOTIF_INSTR_BY_EMAIL";
	public static final String PURPOSE_IY_EXCH_BAN_NOTIF_FOR_SPK = "EXCH_BAN_NOTIF_FOR_SPK";
	public static final String PURPOSE_SALE_BAN_UPDATE_APPROVE = "SALE_BAN_UPDATE_APPROVE";
	public static final String PURPOSE_SALE_BAN_UPDATE_CANCEL = "SALE_BAN_UPDATE_CANCEL";
	public static final String PURPOSE_NEW_SALE_BAN_ENTRY = "NEW_SALE_BAN_ENTRY";

	////////////////////////////
	//
	// Yeni yapı purporseları
	//
	/////////////////////////////
	public static final String PURPOSE_IY_NEW_BAN_ENTRY = "NEW_EXCH_BAN_ENTRY";
	public static final String PURPOSE_IY_NEW_BAN_APPROVE = "NEW_EXCH_BAN_APPROVE";
	public static final String PURPOSE_NEW_SALE_BAN_ENTRY_APPROVE = "NEW_SALE_BAN_ENTRY_APPROVE";
	public static final String PURPOSE_IY_NEW_BAN_CANCEL = "NEW_EXCH_BAN_CANCEL";
	public static final String PURPOSE_NEW_SALE_BAN_CANCEL = "NEW_SALE_BAN_CANCEL";
	public static final String PURPOSE_SALE_BAN_CANCEL_APPROVE = "SALE_BAN_CANCEL_APPROVE";
	public static final String PURPOSE_IY_UPDATE_BAN_ENTRY = "EXCH_BAN_UPDATE_ENTRY";
	public static final String PURPOSE_SALE_BAN_UPDATE = "SALE_BAN_UPDATE";
	public static final String PURPOSE_IY_UPDATE_BAN_APPROVE = "EXCH_BAN_UPDATE_APPROVE";
	public static final String PURPOSE_IY_UPDATE_BAN_CANCEL = "EXCH_BAN_UPDATE_CANCEL";
	public static final String PURPOSE_IY_REMOVE_BAN_ENTRY = "EXCH_BAN_REMOVE_ENTRY";
	public static final String PURPOSE_IY_REMOVE_BAN_APPROVE = "EXCH_BAN_REMOVE_APPROVE";
	public static final String PURPOSE_IY_REMOVE_BAN_CANCEL = "EXCH_BAN_REMOVE_CANCEL";
	public static final String PURPOSE_IY24_EXCH_BAN_BATCH = "XB_EXCH_BAN_APPROVE_BATCH";
	public static final String PURPOSE_XB_IY24_MAIL = "XB_IY24_MAIL";
	public static final String PURPOSE_SALEABLE_BALANCE_NOTIFY_BANNED_INVESTOR = "SALEABLE_BALANCE_NOTIFY_BANNED_INVESTOR";
	public static final String PURPOSE_XB_IY26_MAIL = "XB_IY26_MAIL";
	public static final String PURPOSE_ENTRY_IY_ERROR_PURPOSE = "NEW_EXCH_BAN_ERROR_NOTIF";
	public static final String PURPOSE_REMOVE_IY_ERROR_PURPOSE = "REMOVE_EXCH_BAN_ERROR_NOTIF";
	public static final String PURPOSE_IY24_EXCH_BAN_NOTIF_FOR_SPK = "IY24_EXCH_BAN_NOTIF_FOR_SPK";
	public static final String PURPOSE_EXCH_BAN_REMOVE_NOTIF_FOR_SPK = "EXCH_BAN_REMOVE_NOTIF_FOR_SPK";
	public static final String PURPOSE_XB_EXCH_BAN_REMOVE = "XB_EXCH_BAN_REMOVE";
	public static final String PURPOSE_SALE_BAN_REMOVE_NOTIF_FOR_SPK = "SALE_BAN_REMOVE_NOTIF_FOR_SPK";
	public static final String PURPOSE_BAN_MERGE_REGISTRY_NOTIF = "BAN_MERGE_REGISTRY_NOTIF";
	public static final String PURPOSE_BAN_UPDATE_REGISTRY_NOTIF = "BAN_UPDATE_REGISTRY_NOTIF";
	public static final String PURPOSE_BAN_UPDATE_REGISTRY_NOTIF_MKK = "BAN_UPDATE_REGISTRY_NOTIF_MKK";
    public static final String PURPOSE_IY30_BATCH_BAN_INVESTOR_NOTIF = "XB_IY30_BATCH_BAN_INVESTOR_NOTIF";

	// Yasak durum kodu
	public String BAN_EXCHANGE_STATUE_YASAKLI = "Y";
	public String BAN_EXCHANGE_STATUE_YASAKSIZ = "N";

	// IY10 , IY12 ve IY14 Ekranlarından gelen bilgilerin sabitleri
	public static final String OBJID = "OBJID"; // Objid
	public static final String REGISTRY_NO_OID = "REGISTRY_NO_OID";
	public static final String REGISTRY_NO = "REGISTRY_NO"; 
	public static final String ISIN_MIC_OID = "ISIN_MIC_OID";
	public static final String MIC = "MIC";
	public static final String ISIN = "ISIN";
	public static final String FIRST_NAME = "FIRST_NAME"; // Ad
	public static final String LAST_NAME = "LAST_NAME"; // Soyad
	public static final String TITLE = "TITLE"; // Ünvan
	public static final String FATHER_NAME = "FATHER_NAME"; // Baba Adı
	public static final String MOTHER_NAME = "MOTHER_NAME"; // Anne Adı
	public static final String MERNIS = "MERNIS"; // TC Kimlik No
	public static final String BIRTH_DATE = "BIRTH_DATE"; // Doğum Tarihi
	public static final String PERSON_TYPE = "PERSON_TYPE";
	public static final String SICIL_VAR_MI = "SICIL_VAR_MI";
	public static final String YERLI_KISI_MI = "YERLI_KISI_MI";
	public static final String ORDER_INDEX = "ORDER_INDEX";
	public static final String BAN_NO_OID = "BAN_NO_OID"; // IY12 Ekranında kullanılan güncelleme yapılacak yasak kaydının OBJID!si
	public static final String BAN_DESC = "BAN_DESC"; // Yasak Tipi Açıklama
	public static final String CMB_BAN_ABOL_NO = "CMB_BAN_ABOL_NO"; // Yasak kaldırma karar no
	public static final String BAN_REMOVE_TYPE_CODE = "BAN_REMOVE_TYPE_CODE"; // Yasak kaldırma nedeni kodu oid
	public static final String COURT_ADJ_NO = "COURT_ADJ_NO"; // Yasak kaldırma mahkemesinin karar nosu
	public static final String COURT_NAME = "COURT_NAME"; // Yasak kaldırma kararını alan mahkemenin kararı
	public static final String BAN_BAL_TRANS_OP_TYPE_CODE = "BAN_BAL_TRANS_OP_TYPE"; // Yasak kaldırma bakiye işlem seçeneğinin oid'si
	public static final String BAN_REMOVE_EXPLANATION = "BAN_REMOVE_EXPLANATION"; // Yasak kaldırma açıklaması
	public static final String HAS_REGISTRY_NO = "HAS_REGISTRY_NO"; // IY14 Ekranında Ekle buttonunda taşınan parametre
	public static final String INV_OID = "INV_OID"; // Investors tablosu OBJID si
	public static final String BAN_CANCEL_DESC = "BAN_CANCEL_DESC"; // Yasak Kaldırma Açıklama
	public static final String BAN_OP_STAT = "BAN_OP_STAT"; // Yasak durum kodu
	public static final String OP_STAT = "OP_STAT"; // işlem durum kodu
	public static final String TAX_NO = "TAX_NO"; // vergi numarası

	public static final String BAN_REMOVE_TYPE_CODE_COURT_ORDER = "0"; // IY14 ekranındaki mahkeme kararı iptal tipi combo değeri
	public static final String BAN_REMOVE_TYPE_CODE_BOARD_ORDER = "1"; // IY14 ekranındaki kurul kararı iptal tipi combo değeri

	public static final String NO_BALANCE_OP = "X"; // IY14 ekranındaki bakiye işlem yapılmasın seçeneği
	// IY11 ekran sabitleri
	public static final String ADD_DEF_CODE = "ADD_DEF_CODE"; // Ek tanım
	public static final String ADD_DEF_CODE_OBJID = "ADD_DEF_CODE_OBJID"; // Ek tanım objidsi
	public static final String SUB_ACC_CODE = "SUB_ACC_CODE"; // Alt hesap
	public static final String SUB_ACC_CODE_OBJID = "SUB_ACC_CODE_OBJID"; // Alt hesap objidsi
	public static final String MBR_ID = "MBR_ID"; // Üye kodu
	public static final String ACC_NO = "ACC_NO"; // Hesap kodu
	public static final String BALANCE = "BALANCE"; // Bakiye miktarı
	public static final String MSG_ID_OID = "MSG_ID_OID"; // Mesaj objidsi
	public static final String ISIN_MIC_OBJID = "ISIN_MIC_OBJID"; // Bakiyedeki kıymetin IsinMic objidsi
	public static final String RCV_MBR_ID = "RCV_MBR_ID"; // Rehin alan üye kodu
	public static final String RCV_MBR_OBJID = "RCV_MBR_OBJID"; // Rehin alan üye objidsi
	public static final String RCV_ACC_NO = "RCV_ACC_NO"; // Rehin alan hesap kodu
	public static final String RCV_ACC_OBJID = "RCV_ACC_OBJID"; // Rehin alan hesap objidsi
	public static final String PL_LIST_OID = "PL_LIST_OID"; // Rehin tablosu objidsi
	public static final String PL_BALANCE = "PL_BALANCE"; // Rehin bakiye miktarı
	public static final String DIST_LIST_OID = "DIST_LIST_OID"; // Haciz tablosu objidsi

	// IY15 sabitleri
	public static final String BAN_BAL_TRANS_TYPE_CODE = "BAN_BAL_TRANS_TYPE_CODE"; // Yasak kaldırma bakiye işlem seçeneği
	public static final String NEW_ADD_DEF_CODE = "NEW_ADD_DEF_CODE"; // Üretilen yeni ek tanım

	// Yasak kaldırma bakiye işlem tipleri
	public static final String BAL_TRANS_TYPE_CODE_HALKA_ACIK_YAP = "A";
	public static final String BAL_TRANS_TYPE_CODE_HALKA_KAPALI_YAP = "K";
	public static final String BAL_TRANS_TYPE_CODE_BAKIYE_ISLEMI_YAPMA = "X";

	public static final String SICIL_VAR = "Y";
	public static final String SICIL_YOK = "N";
	public static final String YERLI = "Y";
	public static final String YABANCI = "N";
	public static final String GERCEK = "R";
	public static final String TUZEL = "L";
	// İşlem yasağı tipleri
	public static final String BAN_TYPE_CODE_BAKIYELERE_ISLEM_YAP = "0";
	public static final String BAN_TYPE_CODE_YASAGA_KONU_BAKIYEYE_ISLEM_YAP = "1";
	public static final String BAN_TYPE_CODE_BAKIYE_ISLEMI_YAPMA = "2";
	public static final String BAN_TYPE_CODE_PAY_DEVIRLI_SATIS_KISITI = "3";
	public static final String BAN_TYPE_CODE_PAY_DEVIRSIZ_SATIS_KISITI = "4";
	public static final String BAN_TYPE_CODE_HALKA_ARZ_DIGER_PAY_DEVIRLI_SATIS_KISITI = "5";
	public static final String BAN_TYPE_CODE_HALKA_ARZ_DIGER_PAY_DEVIRSIZ_SATIS_KISITI = "6";
	public static final String BAN_TYPE_CODE_TUM_BAKIYELERE_ISLEM_YAP = "7";
	public static final String LBL_PAY_DEVIRSIZ_SATIS_KISITI = "Pay Devirsiz Satış Kısıtı";
	public static final String LBL_PAY_DEVIRLI_SATIS_KISITI = "Pay Devirli Satış Kısıtı";
	public static final String LBL_HALKA_ARZ_DIGER_PAY_DEVIRSIZ_SATIS_KISITI = "Halka Arz/Diğer Pay Devirsiz Satış Kısıtı";
	public static final String LBL_HALKA_ARZ_DIGER_PAY_DEVIRLI_SATIS_KISITI = "Halka Arz/Diğer Pay Devirli Satış Kısıtı";

	public static final String OP_STAT_APPROVE = "ON";

	// LOGLAMA İÇİN DEĞİŞEBİLECEK ALANLAR EXCHANGE_BAN tablosu için
	public static final String EXCHANGE_BAN_PREFIX = "EB_"; // Değişen kolonun EXCHANGE_BANS tablosundan geldiğini belirten ön ek
	public static final String BAN_CANCEL_TYPE_DESC = "BAN_CANCEL_TYPE_DESC";
	public static final String BAN_CANCEL_BAL_TRANS_TYPE_DESC = "BAN_CANCEL_BAL_TRANS_TYPE_DESC";

	// Ek tanım digit değerleri
	public static final char ADD_DEF_DIGIT_KAPALI = 'K';
	public static final char ADD_DEF_DIGIT_YASAKLI = 'Y';
	public static final char ADD_DEF_DIGIT_NAMA = 'N';
	public static final char ADD_DEF_DIGIT_HAMILINE = 'H';
	public static final char ADD_DEF_DIGIT_ACIK = 'A';
	public static final char ADD_DEF_DIGIT_KULLANILMAYAN = 'X';
	public static final char ADD_DEF_DIGIT_NULL = '\u0000';
	public static final char ADD_DEF_DIGIT_SATIS_KISITI = 'Z';

	// Bakiye loglanırken işlem yasağı girişten mi kaldırmadan mı atıldığını belirtir
	public static final String OP_TYPE_ENTRY = "E"; // İşlem yasağı giriş
	public static final String OP_TYPE_REMOVE = "R"; // İşlem yasağı kaldırma

	// Sicil için VOB bilgisinin evet ya da hayır olduğu bilgisini verir
	public static final String VOB_EVET = "Y";
	public static final String EXCHANGEBAN_IS_REGISTER_VOB_YES_PURPOSE = "VOB_INVESTOR_UPDATE";
	public static final String IY_SEC_CLASS_CODES_SEPERATOR = ",";
	public static final String VAR = "VAR";
	public static final String YOK = "YOK";

	public static final String IY26_EXCHANGE_BAN_DATE_COUNT = "IY26_EXCHANGE_BAN_DATE_COUNT";
	public static final String PROCESS_MERGE = "M";

	public static final String FROM_CSV = "FROM_CSV";
	public static final String CSV_ROW = "CSV_ROW";
	public static final String ORDER_ID = "ORDER_ID";
	public static final String CSV = "CSV";

	// SP Parameter Key Constants
	public String PARAM_KEY_CH_IY11  					= "CH_IY11";
	public String PARAM_KEY_CH_IY24  					= "CH_IY24";
	public String PARAM_KEY_IS_TRANSFORMED  			= "IS_TRANSFORMED";
	public String PARAM_KEY_TRANS_FLAG  				= "TRANS_FLAG";
	public String PARAM_KEY_ERROR_T073  				= "ERROR_T073";
	public String PARAM_KEY_MBR_OBJID  					= "MBR_OBJID";
	public String PARAM_KEY_ACC_OBJID  					= "ACC_OBJID";
	public String PARAM_KEY_TRANS_BAN_REF_NO  			= "TRANS_BAN_REF_NO";		// Üretilen ek tanım referansı
	public String PARAM_KEY_EXCH_BAN_LIST  				= "EXCH_BAN_LIST";
	public String PARAM_KEY_EXCH_BAN_OID  				= "EXCH_BAN_OID";
	public String PARAM_KEY_SP_BAN_REL_ISINS  			= "SP_BAN_REL_ISINS";
	public String PARAM_KEY_SP_BAN_SEC_CLASSES  		= "SP_BAN_SEC_CLASSES";
	public String PARAM_KEY_SP_NON_BAN_SEC_CLASSES  	= "SP_NON_BAN_SEC_CLASSES";
	public String PARAM_KEY_SP_NOTIF_INSTR  			= "SP_NOTIF_INSTR";
	public String PARAM_KEY_BAN_TYPE_CODE  				= "BAN_TYPE_CODE";
	public String PARAM_KEY_BAN_REF_NO  				= "BAN_REF_NO";
	public String PARAM_KEY_BAN_TYPES  					= "BAN_TYPES";
	public String PARAM_KEY_BAN_TYPE  					= "BAN_TYPE";
	public String PARAM_KEY_BAN_START_DATE  			= "BAN_START_DATE";			// Yasak Başlangıç Tarihi
	public String PARAM_KEY_BAN_END_DATE  				= "BAN_END_DATE"; 			// Yasak BitişTarihi
	public String PARAM_KEY_SPK_KARAR_NO  				= "SPK_KARAR_NO";
	public String PARAM_KEY_CMB_BAN_ADJ_NO  			= "CMB_BAN_ADJ_NO"; 	 	// Spk Karar No
	
}
