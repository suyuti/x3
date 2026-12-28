package tr.com.mkk.ksp.distress.internal;

import java.math.BigDecimal;

public class DistressConstants {

	public static final int TIP_KALDIR = 2;
	public static final BigDecimal ZERO = new BigDecimal(0);
	public static final BigDecimal ZERO_SCALABLE = new BigDecimal("0.000").setScale(3);
	public static final BigDecimal HUNDRED = new BigDecimal(100);

	public static final String SENDER_HC10 = "HC10";

	public static final String HC34_CSV_APP_PURPOSE = "HC_ONLINE_CONFORM_APPROVE_CSV";
	public static final String HC34_CSV_CAN_PURPOSE = "HC_ONLINE_CONFORM_CANCEL_CSV";

	public static final String HC32_MG_PURPOSE = "HC_ONLINE_CONFORM_YES_ENTER";
	public static final String HC32_MR_PURPOSE = "HC_ONLINE_CONFORM_NO_ENTER";

	public static final String HC34_APP_PURPOSE = "HC_ONLINE_CONFORM_APPROVE";
	public static final String HC34_CAN_PURPOSE = "HC_ONLINE_CONFORM_CANCEL";

	public static final String HC14_PURPOSE = "HACIZ_BAKIYE_DAGITIM";

	public static final String HC20_PURPOSE = "HC20_FIX_DIST_BALANCES";
	
	public static final String HC38_PURPOSE = "HC38_UPDATE_INFORMATIONS";

	public static final String HC44_PURPOSE = "HC_OFFICIAL_AUCTION_FORM_FILL";

	public static final String HCZWATCH_PURPOSE = "WATCH_DISTRESS_INFOS";

	public static final String HC10_PURPOSE_CREATE_NEW_ENTRY = "NEW_ATTACHMENT";

	public static final String HC10_PURPOSE_CREATE_NEW_ENTRY_CSV = "NEW_ATTACHMENT_CSV";

	public static final String HC10_PURPOSE_CANCEL = "CANCEL_ATTACHMENT";

	public static final String HC10_PURPOSE_APPROVE = "APPROVE_ATTACHMENT";

	public static final String HC12_PURPOSE_CREATE_NEW_ENTRY = "NEW_ATTACHMENT_RELEASE";

	public static final String HC12_PURPOSE_CANCEL = "CANCEL_ATTACHMENT_RELEASE";

	public static final String HC12_PURPOSE_APPROVE = "APPROVE_ATTACHMENT_RELEASE";

	public static final String HC16_PURPOSE_UPDATE_PARAMS = "UPDATE_PARAMS";

	public static final String HC66_NEW_ENTRY_PURPOSE = "HC66_NEW_ENTRY_PURPOSE";
	public static final String HC66_CANCEL_PURPOSE = "HC66_CANCEL_PURPOSE";

	public static final String PURPOSE_HC_ONLINE_CONFORM_YES_ENTER_CSV = "HC_ONLINE_CONFORM_YES_ENTER_CSV";

	public static final String PURPOSE_HC_ONLINE_CONFORM_NO_ENTER_CSV = "HC_ONLINE_CONFORM_NO_ENTER_CSV";

	static final String PURPOSE_HC_ONLINE_CONFORM_YES_ENTER = "HC_ONLINE_CONFORM_YES_ENTER";

	static final String PURPOSE_HC_ONLINE_CONFORM_NO_ENTER = "HC_ONLINE_CONFORM_NO_ENTER";

	static final String PURPOSE_HC_ONLINE_CONFORM_APPROVE = "HC_ONLINE_CONFORM_APPROVE";

	static final String PURPOSE_HC_ONLINE_CONFORM_CANCEL = "HC_ONLINE_CONFORM_CANCEL";

	public static final String STAT_HC_ONLINE_CONFORM = "MT";

	public static final String STAT_HC_ONLINE_CONFORM_YES_ENTER = "MG";

	public static final String STAT_HC_ONLINE_CONFORM_YES_APPROVE = "OG";

	public static final String STAT_HC_ONLINE_CONFORM_NO_ENTER = "MR";

	public static final String STAT_HC_ONLINE_CONFORM_NO_APPROVE = "OR";

	static final String STAT_HC_ONLINE_CONFORM_HC10 = "HC";

	public static final String OP_TYPE_G = "G";

	static final String CSV_DELIMITER = ";";

	public static final String OP_TYPE_C = "C";

	public static final char ADD_DEF_DIGIT_KAPALI = 'K';
	public static final char ADD_DEF_DIGIT_NAMA = 'N';
	public static final char ADD_DEF_DIGIT_HAMILINE = 'H';
	static final char ADD_DEF_DIGIT_NULL = '\u0000';

	public static final String OP_STAT_DIST_INFO_ENTRY = "GR";

	public static final String KARAR_IHTIYATI_TEDBIR_KIYMETE_P = "P";

	public static final String KARAR_IHTIYATI_TEDBIR_HESABA_H = "H";

	public static final String EKTANIM_KH = "KH";

	public static final String EKTANIM_KN = "KN";

	public static final String MSG_CHANNEL_CSV = "CSV";

	public static final String MSG_CHANNEL_SCREEN = "S";

	public static final String MSG_CHANNEL_EDISTRESS = "E";

	public static final String HC68_PURPOSE_VADESI_DOLAN_BAKIYE = "PURPOSE_HC68_OVERDUE_BALANCE_NOTIF";

	public static final String HC10_PRICE_NOTIF = "HC10_PRICE_NOTIF";
	
	public static final String CEVAP_MEVCUT = "2";

	public static final String DURUM_KODU_ISLENMEDI = "0";
	public static final String DURUM_KODU_ISLENDI = "1";

	// DIST_RMV_INFOS -> Dist_rmv_flag
	public static final String HACIZ_KALDIRMA_DURUM_TAMAMI = "T";
	public static final String HACIZ_KALDIRMA_DURUM_KISMI = "K";

	// DIST_RMV_INFOS -> Rmv_reason_flag
	public static final String HACIZ_KALDIRMA_NEDEN_DIGER = "A";

	public static final String HACIZ_KARARI = "A";

	public static final String KIYMETE_TEDBIR = "P";

	public static final String HESABA_TEDBIR = "H";

	public static final String IHTIYATI_HACIZ_KARARI = "C";

	public static final String E_HACIZ_KARARI_DHA_KOD = "9";

	public static final String E_SGK_HACIZ_KARARI_DHA_KOD = "12";

	public static final String HACIZ_KARARI_DHA_KOD = "2";

	public static final String HACIZ_KARARI_REHINDEN_DHA_KOD = "11";

	public static final String TEDBIR_KARARI_DHA_KOD = "3";

	public static final String REASON_HACIZ = "HACIZ";
	
	public static final String HC44_CANCEL_NOTIF_PURPOSE = "HC44_FORM_HACIZ_CANCEL_NOTIFY";
	
	
}