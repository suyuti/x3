package tr.com.mkk.ksp.redemption.internal;

import java.math.BigDecimal;

/**
 * @author okayan
 *
 */
public class RedemptionConstants {

	public static final String PURPOSE_IK14_ENTRY = "NEW_REDEMPTION_PAYMENT";
	public static final String PURPOSE_IK14_APPROVE = "CONFIRM_REDEMPTION_PAYMENT";
	public static final String PURPOSE_IK14_CORRECT = "UPDATE_REDEMPTION_PAYMENT";
	public static final String PURPOSE_IK14_CANCEL = "CANCEL_REDEMPTION_PAYMENT";
	
	public static final String PURPOSE_IK114_ENTRY = "NEW_REDEMPTION_PAYMENT";
	public static final String PURPOSE_IK114_APPROVE = "CONFIRM_REDEMPTION_PAYMENT";
	public static final String PURPOSE_IK114_CORRECT = "UPDATE_REDEMPTION_PAYMENT";
	public static final String PURPOSE_IK114_CANCEL = "CANCEL_REDEMPTION_PAYMENT";

	public static final String PURPOSE_VARANT_ITFA_BILDIRIM = "VARANT_REDEMPTION_PAYMENT_DETAIL";
	public static final String PURPOSE_FON_KUPON_BILDIRIM = "PGF_COUPON_REDEMPTION_PAYMENT_DETAIL";
	public static final String PURPOSE_FON_ITFA_BILDIRIM = "PGF_REDEMPTION_PAYMENT_DETAIL";

	public static final String PURPOSE_IK16_ENTRY = "NEW_REDEMPTION_PAYMENT_FOR_DISTRESS_ACCOUNTS";
	public static final String PURPOSE_IK16_APPROVE = "CONFIRM_REDEMPTION_PAYMENT_FOR_DISTRESS_ACCOUNTS";
	public static final String PURPOSE_IK16_CORRECT = "UPDATE_REDEMPTION_PAYMENT_FOR_DISTRESS_ACCOUNTS";

	// IK38 Purpose group
	public static final String PURPOSE_IK38_GIRIS = "NEW_VARANT_ITFA";
	public static final String PURPOSE_IK38_ONAY = "APPROVE_VARANT_ITFA";
	public static final String PURPOSE_IK38_IPTAL = "CANCEL_VARANT_ITFA";

	public static final String PURPOSE_IK40_REDEMPTION_DEMAND_ENTER_TG = "REDEMPTION_DEMAND_ENTER_TG";
	public static final String PURPOSE_IK40_REDEMPTION_DEMAND_APPROVE_TGO = "REDEMPTION_DEMAND_APPROVE_TGO";
	public static final String PURPOSE_IK40_REDEMPTION_DEMAND_CANCEL_TGO = "REDEMPTION_DEMAND_CANCEL_TGO";

	public static final String PURPOSE_IK58_NEW = "IK58_ADD_PAYMENT_POLICY";
	public static final String PURPOSE_IK58_DELETE = "IK58_DELETE_PAYMENT_POLICY";
	public static final String PURPOSE_IK58_CONFIRM = "IK58_CONFIRM_PAYMENT_POLICY";
	public static final String PURPOSE_IK58_CANCEL = "IK58_CANCEL_PAYMENT_POLICY";

	// IK08 PURPOSE GROUP
	public static final String PURPOSE_NEW_DIBS_REDEMPTION_ISIN = "NEW_DIBS_REDEMPTION_ISIN";
	public static final String PURPOSE_NEW_DIBS_REDEMPTION_AMOUNT = "NEW_DIBS_REDEMPTION_AMOUNT";
	public static final String PURPOSE_NEW_DIBS_COUPONPAYMENT_ISIN = "NEW_DIBS_COUPONPAYMENT_ISIN";
	public static final String PURPOSE_NEW_DIBS_COUPONPAYMENT_AMOUNT = "NEW_DIBS_COUPONPAYMENT_AMOUNT";

	// IK08_EMKT PURPOSE GROUP
	public static final String PURPOSE_NEW_DIBS_COUPON_PAYMENT = "NEW_DIBS_COUPON_PAYMENT";

	public static final String SEQUENCE_ODEME_BILGILERI = "SEQ_ODEME_BILGILERI_REFNO";
	public static final String SEQUENCE_ODEME_YAPILACAK_KIYMET = "SEQ_ODEME_YPLCK_KIYMET_REFNO";

	public static final String ISLEM_TURU_ITFA = "I";
	public static final String ISLEM_TURU_KUPON = "K";
	public static final String ISLEM_TURU_EK_ODEME = "O";
	public static final String ISLEM_TURU_ANAPARA = "A";
	public static final String ISLEM_TURU_ERKEN_ITFA = "E";
	public static final String ISLEM_TURU_DAGITIM = "D";
	public static final String ISLEM_TURU_TAKSITLI_ITFA = "T";

	public static final String ODEME_YAPILACAK_KIYMET_GIRIS = "GR";
	public static final String ODEME_YAPILACAK_KIYMET_OB = "OB";
	public static final String ODEME_YAPILACAK_KIYMET_ONAY = "OK";
	public static final String ODEME_YAPILACAK_KIYMET_IPTAL = "IP";

	public static final String ODEME_BILGILERI_GIRIS = "GR";
	public static final String ODEME_BILGILERI_OB = "OB";
	public static final String ODEME_BILGILERI_ONAY = "ON";
	public static final String ODEME_BILGILERI_IPTAL = "IP";
	public static final String ODEME_YAPILMAYACAK = "OY";

	public static final String HACIZLI_STOPAJ_GIRIS_ONAY = "GO";
	public static final String HACIZLI_STOPAJ_KABUL_GIRIS = "KG";
	public static final String HACIZLI_STOPAJ_KABUL_RED = "KR";
	public static final String HACIZLI_STOPAJ_KABUL_ONAYLANDI = "KO";
	public static final String HACIZLI_STOPAJ_GIRIS = "GR";
	public static final String HACIZLI_STOPAJ_IPTAL = "IP";

	public static final String TCMB_RAPOR_FLAG_TRUE = "T";
	public static final String TCMB_RAPOR_FLAG_FALSE = "F";

	static final BigDecimal DEFAULT_INSTRUCTION_PRIORITY = new BigDecimal("50");

	public static final String ACTIVE = "A";
	public static final String PASSIVE = "P";

	public static final String DIBS_HACIZLI_ITFA_KUPON_ODEME_OPTYPE_STOPAJ = "S";
	public static final String DIBS_HACIZLI_ITFA_KUPON_ODEME_OPTYPE_NONE = "N";

	public static final String STATUS_DELETED = "D";
	public static final String PURPOSE_IK36_BATCH = "XB_IK36_BATCH";

	public static final String ITFA_YONTEM_NAKIT_ODEME = "NO";
	public static final String ITFA_YONTEM_KIYMET_ODEME = "KO";
	public static final String ITFA_YONTEM_NAKIT_KIYMET_ODEME = "NK";

	public static final String PURPOSE_IK42_PROCESS_KABUL_TALEP_GIRIS = "IK42_PROCESS_KABUL_TALEP_GIRIS";
	public static final String PURPOSE_IK42_PROCESS_KABUL_TALEP_RED_GIRIS = "IK42_PROCESS_KABUL_TALEP_RED_GIRIS";
	public static final String PURPOSE_IK42_PROCESS_ONAY_KABUL_TALEP_GIRIS_ONAY = "IK42_PROCESS_ONAY_KABUL_TALEP_GIRIS_ONAY";
	public static final String PURPOSE_IK42_PROCESS_ONAY_KABUL_TALEP_GIRIS_RED = "IK42_PROCESS_ONAY_KABUL_TALEP_GIRIS_RED";
	public static final String PURPOSE_IK42_PROCESS_ONAY_RED_TALEP_GIRIS_ONAY = "IK42_PROCESS_ONAY_RED_TALEP_GIRIS_ONAY";
	public static final String PURPOSE_IK42_PROCESS_ONAY_RED_TALEP_GIRIS_RED = "IK42_PROCESS_ONAY_RED_TALEP_GIRIS_RED";
	public static final String PURPOSE_IK42_PROCESS_ONAY_RED_IPTAL_GIRIS_ONAY = "IK42_PROCESS_ONAY_RED_IPTAL_GIRIS_ONAY";

	public static final String PURPOSE_IK48_GIRIS__ONAY_IPTALI = "IK48_GIRIS__ONAY_IPTALI";
	public static final String PURPOSE_IK48_GIRIS__IPTAL_ONAYININ_IPTALI = "IK48_GIRIS__IPTAL_ONAYININ_IPTALI";
	public static final String PURPOSE_IK48_ONAY__ONAY_IPTALI = "IK48_ONAY__ONAY_IPTALI";
	public static final String PURPOSE_IK48_ONAY__IPTAL_ONAYININ_IPTALI = "IK48_ONAY__IPTAL_ONAYININ_IPTALI";
	public static final String PURPOSE_IK48_IPTAL__ONAY_IPTALI = "IK48_IPTAL__ONAY_IPTALI";
	public static final String PURPOSE_IK48_IPTAL__IPTAL_ONAYININ_IPTALI = "IK48_IPTAL__IPTAL_ONAYININ_IPTALI";

	/** IK42 constants */
	public static final String ISLEM_TURU_IPTAL = "I";
	public static final String ISLEM_TURU_KABUL = "K";
	public static final String ISLEM_TIPI_TALEP_GIRIS = "TG";
	public static final String OP_STAT_RED_GIRIS = "RG";
	public static final String OP_STAT_GIRIS = "GR";
	public static final String OP_STAT_SILME_GIRIS = "SG";
	public static final String OP_STAT_SILME_ONAY = "SO";
	public static final String OP_STAT_GIRIS_IPTAL = "GI";
	public static final String OP_STAT_SILME_IPTAL = "SI";
	public static final String OP_STAT_KABUL_GIRIS = "KG";
	public static final String OP_STAT_IPTAL_GIRIS = "IG";
	public static final String OP_STAT_GIRIS_ONAY = "GO";
	public static final String OP_STAT_RED_ONAY = "RO";
	public static final String OP_STAT_KABUL_ONAY = "ON";
	public static final String OP_STAT_IPTAL_RED = "II";
	public static final String OP_STAT_KABUL_RED = "KI";
	public static final String PASIF = "P";
	public static final String AKTIF = "A";

	public static final String DIBS_KIYMET_ITFA = "ITFA";
	public static final String DIBS_KIYMET_KUPON = "KUPON";

	public static final String PAYMENT_TYPE_EXCHANGE_INDEXED = "2";

	public static final String PURPOSE_DIBS_RECONCILIATION_ERROR_NOTIF_FOR_REDEMPTION = "DIBS_RECONCILIATION_ERROR_NOTIF_FOR_REDEMPTION";
	public static final String PURPOSE_DIBS_RECONCILIATION_ERROR_NOTIF_FOR_COUPON_PAYMENT = "DIBS_RECONCILIATION_ERROR_NOTIF_FOR_COUPON_PAYMENT";
	public static final String PURPOSE_NOTIFY_CANCELLATION_OF_PAYMENT = "NOTIFY_CANCELLATION_OF_PAYMENT";
	public static final String PURPOSE_NOTIFY_CANCEL_OF_APPROVED_PAYMENT_CANCELLATION = "NOTIFY_CANCEL_OF_APPROVED_PAYMENT_CANCELLATION";

	public static final String IK56_EMKT_HESAP_NO_BOS = "0000000000000000";

	public static final String IK56_PRIORITY = "2";
	public static final String IK60_DEPO_KODU = "029";
	
	public static final String WARNING_INSUFFICIENT_AUTH   = "Mesajı gönderen kullanıcının yetkisi olmalıdır.";
	public static final String WARNING_NO_RECORD_SELECTED  = "Herhangi bir kayıt seçilmedi.";
	public static final String WARNING_MAX_RECORD_SELECTED  = "'dan fazla seçili kayıt ile işlem yapılamaz.";
	public static final String INFO_SUCCESS_RESULT         = "İşlem başarıyla tamamlanmıştır.";
	public static final String GP_MAX_SELECTED_ROWS_FOR_IK114  = "MAX_SELECTED_ROWS_FOR_IK114";

	
	public static final String PROCESS_TYPE_DESC_ITFA          = "ITFA";
	public static final String PROCESS_TYPE_DESC_KUPON         = "KUPON";
	public static final String PROCESS_TYPE_DESC_ERKEN_ITFA    = "ERKEN ITFA";
	public static final String PROCESS_TYPE_DESC_TAKSITLI_ITFA = "TAKSITLI ITFA";
	public static final String PROCESS_TYPE_DESC_ANUITE        = "ANUITE";
	public static final String PROCESS_TYPE_DESC_EK_ODEME      = "EK ODEME";
	public static final String PROCESS_TYPE_DESC_DAGITIM       = "DAĞITIM";
	
	public static final String OP_TYPE_ENTRY       			   = "G";
	public static final String OP_TYPE_APPROVE       		   = "O";
	
	public static final String PARAM_KEY_ODEME_TUTARI_HESAPLA  = "ODEME_TUTARI_HESAPLA";
	public static final String PARAM_KEY_ODEME_DETAY_GOSTER    = "ODEME_DETAY_GOSTER";
	public static final String PARAM_KEY_MUHABIR_DETAY_GOSTER  = "MUHABIR_DETAY_GOSTER";
	public static final String PARAM_KEY_ONAYA_GONDER          = "ONAYA_GONDER";
	public static final String PARAM_KEY_ONAY                  = "ONAY";
	public static final String PARAM_KEY_IPTAL                 = "IPTAL";
	public static final String PARAM_KEY_DUZELTME              = "DUZELTME";




}
