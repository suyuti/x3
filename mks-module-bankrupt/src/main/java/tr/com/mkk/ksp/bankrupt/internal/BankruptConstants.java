package tr.com.mkk.ksp.bankrupt.internal;

public interface BankruptConstants {

	public static final String TS_MESSAGE_TYPE = "TS";

	// Mesaj işlemlerinde kullanılan Purpose sabitleri
	public static final String PURPOSE_TS10_ENTRY = "TS10_GIRIS";

	// TS10 Hata Kontrolleri
	public static final String TS02_ErrorCode = "TS02";
	public static final String TS03_ErrorCode = "TS03";
	public static final String TS04_ErrorCode = "TS04";
	public static final String TS05_ErrorCode = "TS05";
	public static final String TS06_ErrorCode = "TS06";
	public static final String TS011_ErrorCode = "TS11";// Sicile ait, Tasfiye
														// Tipi=TK, İşlem
														// Tipi=GR, Kayıt
														// Durumu=A tipinde bir
														// kayıt olması
														// gereklidir
	public static final String TS010_ErrorCode = "TS10";// Sicile ait, Tasfiye
														// Tipi=TS, İşlem
														// Tipi=GR, Kayıt
														// Durumu=A tipinde bir
														// kayıt olması
														// gereklidir.

	// TS10_GIRIS_CONSTANTS
	public static final String SICILNO = "SICILNO";
	public static final String ADSOYAD = "ADSOYAD";
	public static final String ACIKLAMA = "ACIKLAMA";
	public static final String BILDIREN = "BILDIREN";
	public static final String KARARTARIHI = "KARARTARIHI";
	public static final String KARARNO = "KARARNO";
	public static final String ISLEMTIPI_GR = "GR";
	public static final String ISLEMTIPI_ON = "ON";
	public static final String KAYITDURUMU = "KAYITDURUMU";
	public static final String KAYITDURUMU_A = "A";
	public static final String TASFIYETIPI = "TASFIYETIPI";
	public static final String TASFIYETIPI_TS = "TS";
	public static final String TASFIYE_RECORDSTATUS_A = "A";
	public static final String REG_NO_OID = "REGNO_OID";
	public static final String UYEKODU = "UYEKODU";
	public static final String REF_NO = "REF_NO";
	public static final String ISLEMTARIHI = "ISLEMTARIHI";

	public static final String PURPOSE_TS12_ADD_NEW_ENTRY = "TS12_ADD_NEW_ENTRY";
	public static final String PURPOSE_TS14_APPROVE_TASFIYE_GIRIS = "TS14_APPROVE_TASFIYE_GIRIS";
	public static final String PURPOSE_TS14_APPROVE_TASFIYE_KALDIRMA_GIRIS = "TS14_APPROVE_TASFIYE_KALDIRMA_GIRIS";
	public static final String PURPOSE_TS14_CANCEL_TASFIYE_KALDIRMA_GIRIS = "TS14_CANCEL_TASFIYE_KALDIRMA_GIRIS";
	public static final String PURPOSE_TS14_CANCEL_TASFIYE_GIRIS = "TS14_CANCEL_TASFIYE_GIRIS";

	// Yatırımcı İflas durum kodları(opStat)
	public static String IF_STATUS_GIRIS = "GN";// Giris code of New
	public static String IF_STATUS_IPTAL = "IN";// Iptal code of New
	public static String IF_STATUS_ONAY = "ON";// Onay code of New

	// İflas Kaldırma durum kodları(opStat)
	public static String IFLAS_KALDIRMA_KABUL_GIRIS = "GR"; // Giris code of
															// Remove
	public static String IFLAS_KALDIRMA_IPTAL = "IR"; // Iptal code of Remove
	public static String IFLAS_KALDIRMA_KABUL_ONAY = "OR";// Onay code of Remove
	public static String IF_STATUS_REMOVED_BANKRUPT = "RN";// code of Removed
															// Bankrupt

	// İflas Kapama durum kodları(opStat)
	public static String IFLAS_KAPAMA_KABUL_GIRIS = "KR"; // Giris code of
															// Remove
	public static String IFLAS_KAPAMA_IPTAL = "KI"; // Iptal code of Remove
	public static String IFLAS_KAPAMA_KABUL_ONAY = "KO";// Onay code of Remove
	public static String IF_STATUS_CLOSED_BANKRUPT = "KN";// code of Removed
															// Bankrupt

	// İflas Kapama durum kodları(opStat)
	public static String IFLAS_KAPAMA_IPTAL_GIRIS = "KP"; // Giris code of
															// Remove
	public static String IFLAS_KAPAMA_IPTAL_GIRIS_IPTAL = "KM"; // Iptal code of
																// Remove
	public static String IFLAS_KAPAMA_IPTAL_KABUL_ONAY = "KS";// Onay code of
																// Remove

	// İflas İşlem sabitleri(opCode)
	public static String IF_OPERATION_CODE_IFLAS = "I";
	public static String IF_OPERATION_CODE_REMOVE_IFLAS = "R";
	public static String IF_OPERATION_CODE_CLOSE_IFLAS = "C";

	// Mesaj işlemlerinde kullanılan Purpose sabitleri
	public static String IF_NEW_BANKRUPT = "NEW_BANKRUPT";
	public static String IF_CANCEL_BANKRUPT = "CANCEL_BANKRUPT";
	public static String IF_GRANT_BANKRUPT = "APPROVE_BANKRUPT";
	public static String IF_GRANT_BANKRUPT_NOTIF = "APPROVE_BANKRUPT_NOTIF";
	public static String NEW_BANKRUPT_REMOVE = "NEW_LIFT_BANKRUPT";
	public static String CANCEL_BANKRUPT_REMOVE = "CANCEL_LIFT_BANKRUPT";
	public static String GRANT_BANKRUPT_REMOVE = "APPROVE_LIFT_BANKRUPT";
	public static String GRANT_BANKRUPT_REMOVE_NOTIF = "APPROVE_LIFT_BANKRUPT_NOTIF";
	public static String NEW_BANKRUPT_CLOSE = "NEW_CLOSE_BANKRUPT";
	public static String CANCEL_BANKRUPT_CLOSE = "CANCEL_CLOSE_BANKRUPT";
	public static String GRANT_BANKRUPT_CLOSE = "APPROVE_CLOSE_BANKRUPT";
	public static String NEW_BANKRUPT_CANCEL_CLOSED = "NEW_CANCEL_CLOSED_BANKRUPT";
	public static String CANCEL_BANKRUPT_CANCEL_CLOSED = "CANCEL_NEW_CANCEL_CLOSED_BANKRUPT";
	public static String GRANT_BANKRUPT_CANCEL_CLOSED = "APPROVE_CANCEL_CLOSED_BANKRUPT";
	public static String BANKRUPT_SUSPEND_ENTRY = "BANKRUPT_SUSPEND_ENTRY";
	public static String IF_GET_GRANT_VALUES = "GET_GRANT_VALUES";

	// Investor notif
	public static String SUBJECT_NOTIF_BANKRUPT = "YATIRIMCI İFLAS İŞLEMİ";
	public static String SUBJECT_NOTIF_LIFT_BANKRUPT = "YATIRIMCI İFLAS KALDIRMA İŞLEMİ";
	public static String SUBJECT_NOTIF_CLOSE_BANKRUPT = "YATIRIMCI İFLAS KAPAMA İŞLEMİ";
	public static String SUBJECT_NOTIF_CANCEL_CLOSED_BANKRUPT = "YATIRIMCI İFLAS KAPAMA İPTALİ İŞLEMİ";

	public static String NOTIF_BANKRUPT = "NOTIF_BANKRUPT";
	public static String NOTIF_LIFT_BANKRUPT = "NOTIF_LIFT_BANKRUPT";
	public static String NOTIF_CLOSE_BANKRUPT = "NOTIF_CLOSE_BANKRUPT";
	public static String NOTIF_CANCEL_CLOSED_BANKRUPT = "NOTIF_CANCEL_CLOSED_BANKRUPT";

	// İflas transfer işlemlerinde kullanılan durum kodları
	public static String IFLAS_TRANS_GIRIS = "GR";
	public static String IFLAS_IADE = "IA";

	// Diğer sabitler
	public static String IFLAS_ACIKLAMA = "IFLAS";


}
