
package tr.com.mkk.ksp.member.internal;

/**
 * Üye bileşenine ait işlev tanımları.
 * 
 * @author fseyhan
 */
public final class MemberConstants {

	public static final String TURKIYE = "TR";

	// TM20 PURPOSE GROUP
	public static final String PURPOSE_NEW_MEMBER = "NEW_MEMBER";

	// PR22 PURPOSE GROUP
	public static final String PURPOSE_UPDATE_MEMBER_TYPE = "UPDATE_MEMBER_TYPE";

	// TU74 PURPOSE GROUP
	public static final String PURPOSE_CREATE_TRANSFER_YTL = "CREATE_TRANSFER_YTL";
	public static final String PURPOSE_DELETE_TRANSFER_YTL = "DELETE_TRANSFER_YTL";

	// TU78 PURPOSE GROUP
	public static final String PURPOSE_UPDATE_DIBS_TRANSFER_FLAG = "UPDATE_DIBS_TRANSFER_FLAG";

	// TU10 MSG_FUNCTION GROUP
	public static final String MSG_PURPOSE_NEW_MEMBER_ENTRY = "NEW_MEMBER_ENTRY";
	public static final String MSG_PURPOSE_UPDATE_MEMBER_ENTRY = "UPDATE_MEMBER_ENTRY";
	public static final String MSG_PURPOSE_DELETE_MEMBER_ENTRY = "DELETE_MEMBER_ENTRY";
	public static final String MSG_PURPOSE_NEW_MEMBER_APPROVE = "NEW_MEMBER_APPROVE";
	public static final String MSG_PURPOSE_NEW_MEMBER_APPROVE_PORTAL = "NEW_MEMBER_APPROVE_FOR_PORTAL";
	public static final String MSG_PURPOSE_UPDATE_MEMBER_APPROVE_PORTAL = "UPDATE_MEMBER_APPROVE_FOR_PORTAL";
	public static final String MSG_PURPOSE_DELETE_MEMBER_APPROVE_PORTAL = "DELETE_MEMBER_APPROVE_FOR_PORTAL";
	public static final String MSG_PURPOSE_MEMBER_APPROVE_PORTAL = "MEMBER_APPROVE_FOR_PORTAL";
	public static final String MSG_PURPOSE_UPDATE_MEMBER_APPROVE = "UPDATE_MEMBER_APPROVE";
	public static final String MSG_PURPOSE_DELETE_MEMBER_APPROVE = "DELETE_MEMBER_APPROVE";
	public static final String MSG_PURPOSE_CANCEL_MEMBER_ENTRY = "CANCEL_MEMBER_ENTRY";
	public static final String MSG_PURPOSE_TU12_NOTIF_EMKTCODES_UPDATE = "TU12_NOTIF_EMKTCODES_UPDATE";
	public static final String MSG_PURPOSE_TU12_EGKS_YES = "TU12_EGKS_YES";
	public static final String MSG_PURPOSE_TU12_PORTAL_YES = "TU12_PORTAL_YES";
	public static final String MSG_PURPOSE_TU12_CANCEL_MBR_PERIODICAL_NOTIF = "CANCEL_MBR_PERIODICAL_NOTIF";
	public static final String MSG_PURPOSE_UPDATE_OST_MEMBER_APPROVE = "UPDATE_OST_MEMBER_APPROVE";
	public static final String MSG_PURPOSE_UPDATE_OST_MEMBER_APPROVE_MKK = "UPDATE_OST_MEMBER_APPROVE_MKK";
	public static final String MSG_PURPOSE_UPDATE_FTYB_MEMBER_APPROVE = "UPDATE_FTYB_MEMBER_APPROVE";
	public static final String MSG_PURPOSE_UPDATE_FTYB_MEMBER_APPROVE_MKK = "UPDATE_FTYB_MEMBER_APPROVE_MKK";
	public static final String MSG_PURPOSE_TU12_MBR_TITLE_IVR_UPDATE = "TU12_MBR_TITLE_UPDATE";
	public static final String MSG_PURPOSE_TU12_MBR_TYPE_UPDATE = "TU12_MBR_TYPE_UPDATE";
	public static final String MSG_PURPOSE_UPDATE_MEMBER_MKK_NOTIF = "UPDATE_MEMBER_MKK_NOTIF";
	public static final String MSG_PURPOSE_TU12_MBR_STATUS_UPDATE = "TU12_MBR_STATUS_UPDATE";

	public static final String OP_STAT_ENTRY = "GR";
	public static final String OP_STAT_ADRES_ENTRY = "AG";
	public static final String OP_STAT_APPROVE = "ON";
	public static final String OP_STAT_CANCEL = "IP";

	public static final String OP_STAT_GR = "GR";
	public static final String OP_STAT_GN = "GN";

	public static final String OP_STAT_ON = "ON";
	public static final String OP_STAT_IP = "IP";
	public static final String OP_STAT_SG = "SG";
	public static final String OP_STAT_SO = "SO";
	public static final String OP_STAT_SI = "SI";
	public static final String OP_STAT_PI = "PI";

	// TU10 üye işlemleri için
	public static final String OPTYPE_GIRIS = "GI";
	public static final String OPTYPE_GUNCELLEME = "DZ";
	public static final String OPTYPE_SILME = "IP";

	// TU20 PURPOSE GROUP
	public static final String MSG_PURPOSE_TU20_NEW_MBR_ENT_FEE_NOTIFS = "TU20_NEW_MBR_ENT_FEE_NOTIFS";
	public static final String MSG_PURPOSE_TU20_UPDATE_MBR_ENT_FEE_NOTIFS = "TU20_UPDATE_MBR_ENT_FEE_NOTIFS";
	public static final String MSG_PURPOSE_TU22_ENTRY_APPROVE_MBR_ENT_FEE_NOTIFS = "TU22_ENTRY_APPROVE_MBR_ENT_FEE_NOTIFS";
	public static final String MSG_PURPOSE_TU22_UPDATE_APPROVE_MBR_ENT_FEE_NOTIFS = "TU22_UPDATE_APPROVE_MBR_ENT_FEE_NOTIFS";
	public static final String MSG_PURPOSE_TU22_ENTRY_CANCEL_MBR_ENT_FEE_NOTIFS = "TU22_ENTRY_CANCEL_MBR_ENT_FEE_NOTIFS";
	public static final String MSG_PURPOSE_TU22_UPDATE_CANCEL_MBR_ENT_FEE_NOTIFS = "TU22_UPDATE_CANCEL_MBR_ENT_FEE_NOTIFS";

	// TU84 PURPOSE GROUP
	public static final String MSG_PURPOSE_TU84_NEW_MBR_EMG_CONTACTS = "TU84_NEW_MBR_EMG_CONTACTS";
	public static final String MSG_PURPOSE_TU84_UPDATE_MBR_EMG_CONTACTS = "TU84_UPDATE_MBR_EMG_CONTACTS";
	public static final String MSG_PURPOSE_TU84_DELETE_MBR_EMG_CONTACTS = "TU84_DELETE_MBR_EMG_CONTACTS";
	public static final String MSG_PURPOSE_TU86_APPROVE_MBR_EMG_CONTACTS = "TU86_APPROVE_MBR_EMG_CONTACTS";
	public static final String MSG_PURPOSE_TU86_CANCEL_MBR_EMG_CONTACTS = "TU86_CANCEL_MBR_EMG_CONTACTS";
	public static final String MSG_PURPOSE_MBR_EGK_CONTACT_APPROVE = "MBR_EGK_CONTACT_APPROVE";
	public static final String MSG_PURPOSE_MBR_EGK_CONTACT_UPDATE = "MBR_EGK_CONTACT_UPDATE";
	public static final String MSG_PURPOSE_MBR_EGK_CONTACT_DELETE = "MBR_EGK_CONTACT_DELETE";
	public static final String OP_TYPE_ENTRY = "E";
	public static final String OP_TYPE_UPDATE = "U";
	public static final String OP_TYPE_DELETE = "D";
	public static final String OP_TYPE_C = "C";
	public static final String TYPE_FLAG_E = "E";
	public static final String TYPE_FLAG_A = "A";

	public static final String BIC_FLAG_MERKEZ = "C";
	public static final String BIC_FLAG_SUBE = "B";

	public static final String TU16_ONAY_PURPOSE = "TU16_ONAY_PURPOSE";
	public static final String TU14_GIRIS_PURPOSE = "TU14_ENTRY_PURPOSE";
	public static final String TU14_UPDATE_PURPOSE = "TU14_UPDATE_PURPOSE";
	public static final String TU16_CANCEL_PURPOSE = "TU16_CANCEL_PURPOSE";

	public static final String ACCOUNT_MR_PURPOSE = "ACCOUNT_MEMBER_RELATION";

	public static final String PROCESS_NEW_ENTRY = "E";
	public static final String PROCESS_DELETE = "S";
	public static final String PROCESS_UPDATE = "U";

	public static final String DIFFERENT = "F";
	public static final String SAME = "A";

	// TU90, TU92

	public static final String PURPOSE_TU90_NEW = "TU90_NEW_MEMBER_CODE";
	public static final String PURPOSE_TU90_DELETE = "TU90_DELETE_MEMBER_CODE";


	public static final String PURPOSE_TU92_CONFIRM = "TU92_CONFIRM_MEMBER_CODE";
	public static final String PURPOSE_TU92_CANCEL = "TU92_CANCEL_MEMBER_CODE";
	public static final String PURPOSE_TU92_DELETE_CONFIRM = "TU92_DELETE_CONFIRM_MEMBER_CODE";

	public static final String PURPOSE_TU95_UPDATE_MEMBER_BY_MERSIS = "TU95_UPDATE_MEMBER_BY_MERSIS";

	public static final String PORTFOLIO_MNG_AUTH = "PORTFOLIO_MNG_AUTH";
	public static final String TRADE_AUTH = "TRADE_AUTH";
	public static final String MARGIN_TRADING_PERM = "MARGIN_TRADING_PERM";

	public static final String MBR_CLASS_EKK = "EK";

	public static final String FIELD_MBR_ID = "mbrId";

	public static final String TU10_CHECK_MERSIS = "TU10_CHECK_MERSIS";
	public static final String PURPOSE_TU94_USER_PHONE_NUMBER_EMPTY = "TU94_USER_PHONE_NUMBER_EMPTY";
	public static final String PURPOSE_TU94_SEND_SMS_FAILURE = "TU94_SEND_SMS_FAILURE";

	// GeneralParam

	// TU14
	public static final String GENERAL_PARAM_TU14_MEMBER_IP_LIMIT_NUMBER = "TU14_MEMBER_IP_LIMIT_COUNT";

	public static final String ACL_PARAM_MBR_NOTES     = "mbrNotes";
	public static final String ACL_PARAM_MBR_MIC_DEFS  = "mbrMicDefs";
	public static final String ACL_PARAM_ISSUE_CLASSES = "issueClasses";
	public static final String BIC_PARAM_BIC_CODES     = "bicCodes";
	public static final String BIC_PARAM_BIC_CODE      = "bicCode";
	public static final String BIC_PARAM_CB_FLAG       = "cbFlag";
	public static final String BIC_PARAM_OBJID 	       = "objId";
	
	public static final String MEMBER_STATUS_DESC_AKTIF          = "Aktif";
	public static final String MEMBER_STATUS_DESC_DIGER          = "Diğer";
	public static final String MEMBER_STATUS_DESC_GECICI_KAPALI  = "Geçici Kapalı";
	public static final String MEMBER_STATUS_DESC_KAPALI         = "Kapalı";
	public static final String MEMBER_STATUS_DESC_UYELIK_IPTALI  = "Üyelik İptali";
	public static final String MEMBER_STATUS_DESC_KAYDI_SIS_CIKIS= "Kaydi Sistemden Çıkış";
	public static final String MEMBER_STATUS_DESC_IFLAS          = "İflas";
	public static final String MEMBER_STATUS_DESC_TASFIYE        = "Tasfiye";
	public static final String MEMBER_STATUS_DESC_TED_TASFIYE    = "Tedrici Tasfiye";
	public static final String MEMBER_STATUS_DESC_SART_YITIRME   = "Üyelik Şartı Yitirme";
	public static final String MEMBER_STATUS_DESC_SPK_81         = "SPK'n Md. 81";
	public static final String MEMBER_STATUS_DESC_AYRILMA_TALEBI = "Üyelikten Ayrılma Talebi";
	public static final String MEMBER_STATUS_DESC_YETKI_IPTAL    = "Yetki Belgesi İptal/Devir";
	public static final String MEMBER_STATUS_DESC_SPK            = "SPK";
	public static final String MEMBER_STATUS_DESC_ITFA           = "İtfa";
	public static final String MEMBER_STATUS_DESC_BIRLESME       = "Birleşme";
	public static final String MEMBER_STATUS_DESC_PAZARDAN_MEN   = "Pazarlardan Men";
	public static final String MEMBER_STATUS_DESC_KURUM_TALEBI   = "Kurum Talebi";
	public static final String MEMBER_STATUS_DESC_KAPALI_UYE_DEV = "Kapalı Üye Devri";
	public static final String MEMBER_STATUS_DESC_SURE_DOLMASI   = "Lisans Süresinin Dolması";
	public static final String MEMBER_STATUS_DESC_ASKIYA_ALINASI = "Lisansın Askıya Alınması";
	public static final String MEMBER_STATUS_DESC_UYE_DEGIL      = "Üye Değil - Mks Erişimi Var";
	public static final String MEMBER_STATUS_DESC_LISANS_IPTAL   = "Lisans İptali";
}