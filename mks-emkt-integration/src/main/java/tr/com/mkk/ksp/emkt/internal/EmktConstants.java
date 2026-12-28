package tr.com.mkk.ksp.emkt.internal;

public interface EmktConstants {

	public static final String MKK_CODE_FOR_EMKT = "0806";
	public static final String SERVIS_ADI_HABERAL = "H";
	public static final String SERVIS_ADI_EMKTAL = "E";
	/**
	 * HaberAl mesaj kodları
	 */
	public static final String MesajKodu_HaberGenelAmacliBilgi = "H02";
	public static final String MesajKodu_GunlukAkisBildirimi = "B01";
	public static final String MesajKodu_GunSonuKiymetVarlikBildirimi = "B02";
	/**
	 * EmktAl mesaj kodları
	 */
	public static final String MesajKodu_EmktKiymetAktarimIslemi = "D06";
	public static final String MesajKodu_EmktDogrudanKiymetAlacaklandirmaIslemi = "D10";
	public static final String MesajKodu_BildirimMKKEmktKiymetİslemiBildirimi = "B85";
	public static final String MesajKodu_BildirimEmktKiymetİslemiBildirimi = "B84";
	public static final String MesajKodu_BildirimEmktHataIptalRedBildirimi = "B83";
	public static final String MesajKodu_BildirimEmktVeriGuncellendiBildirimi = "B86";
	public static final String MesajKodu_BildirimEmktKiymetGeriOdemeBildirimi = "B90";
	public static final String MesajKodu_BildirimEmktFaizGeriOdemeBildirimi = "B91";
	/**
	 * EmktSorgu mesaj kodları
	 */
	public static final String MesajKodu_KiymetBilgisiSorgusu = "M01";
	public static final String MesajKodu_KuponBilgisiSorgusu = "M02";
	public static final String MesajKodu_KiymetResmiFiyatBilgisiSorgusu = "M03";
	/**
	 * EmktGonder mesaj kodları
	 */
	public static final String MesajKodu_EmktMkkKiymetSatis = "D02";
	public static final String MesajKodu_EmktKiymetSatisİptalİslemi = "D05";
	public static final String MesajKodu_EmktKiymetAktarimIslemiGiden = "D06";
	public static final String MesajKodu_MKKBildirimIstem = "M05";

	/**
	 * EmktAl VeriGuncellendi Kodları
	 */
	public static final String VERI_GUNCELLEME_KIYMET = "K";
	public static final String VERI_GUNCELLEME_KUPON = "U";
	public static final String VERI_GUNCELLEME_RESMI_FIYAT = "F";

	public static final String BRANCH_ADD = "E";
	public static final String BRANCH_CHANGE = "D";

	public static final String PURPOSE_EMKT_NOTIFY_MESSAGE_PROCESSING_ERROR = "EMKT_NOTIFY_MESSAGE_PROCESSING_ERROR";
	public static final String PURPOSE_EM22_NEW_EMKT_BRANCH_PROCESS = "EM22_NEW_EMKT_BRANCH_PROCESS";
	public static final String PURPOSE_EM24_APPROVE_EMKT_BRANCH_PROCESS_ENTRY = "EM24_APPROVE_EMKT_BRANCH_PROCESS_ENTRY";
	public static final String PURPOSE_EM24_CANCEL_EMKT_BRANCH_PROCESS_ENTRY = "EM24_CANCEL_EMKT_BRANCH_PROCESS_ENTRY";
	public static final String PURPOSE_EM26_EMKT_SECURITIES_QUERY = "EM26_EMKT_SECURITIES_QUERY";
	public static final String PURPOSE_EMK44_EMKT_MESSAGE_QUERY = "EMK44_EMKT_MESSAGE_QUERY";
	public static final String PURPOSE_EM42_REPROCESS_RECEIVED_EMKT_MESSAGE = "EM42_REPROCESS_RECEIVED_EMKT_MESSAGE";
	public static final String PURPOSE_EM42_REPROCESS_SENT_EMKT_MESSAGE = "EM42_REPROCESS_SENT_EMKT_MESSAGE";
	public static final String PURPOSE_EM42_REQUEST_EMKT_MESSAGE = "EM42_REQUEST_EMKT_MESSAGE";
	public static final String EM42_DELETE_EMKT_MESSAGE = "EM42_DELETE_EMKT_MESSAGE";
	public static final String PURPOSE_EM54_EMKT_SECURITIES_QUERY = "EM54_EMKT_SECURITIES_QUERY";

	public static final String EM28_HABER_GENEL_AMACLI_BILGI = "EM28_HABER_GENEL_AMACLI_BILGI";
	public static final String EM28_GUNLUK_AKIS_BILDIRIMI = "EM28_GUNLUK_AKIS_BILDIRIMI";
	public static final String EMKT_NOTIFY_RECEIVED_MESSAGE_ERROR = "EMKT_NOTIFY_RECEIVED_MESSAGE_ERROR";
	public static final String EMKT_NOTIFY_SENT_MESSAGE_ERROR = "EMKT_NOTIFY_SENT_MESSAGE_ERROR";
	public static final String EMKT_PROCESS_ERROR_MESSAGE = "EMKT_PROCESS_ERROR_MESSAGE";
	public static final String OP_STAT_NEW_ENTRY = "GR";
	public static final String OP_STAT_APPROVE = "ON";
	public static final String OP_STAT_OK = "OK";
	public static final String OP_STAT_CANCEL = "IP";
	public static final String OP_SERVICE_NOT_DEFINED = "SB";
	public static final String OP_STAT_TCMB_BEKLENIYOR = "MB";
	public static final String OP_STAT_EMKTGONDER_HATALI = "CH";
	public static final String OP_STAT_EMKTAL_HATALI = "MH";
	public static final String OP_STAT_GIRIS_HATALI = "GH";
	public static final String OP_STAT_CANCEL_ONAY = "OI";
	public static final String OP_STAT_IADE = "EI";
	public static final String OP_STAT_SUBE_HATALI = "SH";

	public static final String HATA_OI003 = "OI003";
	public static final String SEQ_EMKT_MESSAGE_QUERY = "SEQ_EMKT_MESSAGE_QUERY";

	public static final String EM44_MESSAGE_DATE = "EM44_MESSAGE_DATE";
	// -------------------dibsEmkt

	/**
	 * MESAJ DURUMLARI
	 */
	public static final String ILK_GIRIS = "GR"; // Giris
	public static final String ON_GIRIS = "GO"; // Servisde
	public static final String GERCEKLESTI = "OK"; // Gercektesti
	public static final String HATALI = "GH"; // Giris Hatali
	public static final String HATA_RC = "RH"; // Gonderilen Aktar iste mesaj?
												// format hatasi almis ve tersi
												// islenmistir.
	public static final String SERVIS_BULUNAMADI = "SB"; // Servis bulunamadi
															// Mesaj
															// islenmeyecektir.

	// Depo Devir Islemlerinde
	public static final String IADE_GIRIS = "IG";
	public static final String IADE_ONAY = "IO";
	public static final String CIKIS_IPTAL = "CI";

	public static final String EMKT_HEADER = "EMKT-HEDR";
	public static final String HABR_GENL = "HABR-GENL";
	public static final String HABR_GENL_GIDEN = "HABR-GENL-GIDEN";

	// DIBS ICIN MIC-EK TANIM SABIT DEGERLER
	public static final String DB_MIC_VALUE = "XIST";

	public static final String MESAJ_YONU_GELEN = "G";
	public static final String MESAJ_YONU_GIDEN = "C";

	public static final String PROCESS_DIBS_EMKT_EXEC_MSG = "DIBS_EMKT_MSG_EXEC";
	public static final String PROCESS_DIBS_FIRST_REFUSE_TRANS_INCOMING = "FIRST_REFUSE_TRANS_INCOMING";
	public static final String PROCESS_DIBS_REFUSE_TRANS_INCOMING = "REFUSE_TRANS_INCOMING";
	public static final String PROCESS_DIBS_CANCEL_REFUSAL = "CANCEL_REFUSAL";
	public static final String PROCESS_DIBS_EMKT_UPDATE_MSG = "DIBS_EMKT_UPDATE_MSG";
	public static final String PROCESS_DIBS_EMKT_EXEC_UPDATED_MSG = "DIBS_EMKT_EXEC_UPDATED_MSG";
	public static final String DIBS_EMKT_ENGINE_ERROR_NOTIF = "DIBS_EMKT_ENGINE_ERROR_NOTIF";
	public static final String DIBS_EMKT_PARSE_ERROR_NOTIF = "DIBS_EMKT_PARSE_ERROR_NOTIF";
	public static final String DIBS_EMKT_SERVICE_ERROR_NOTIF = "DIBS_EMKT_SERVICE_ERROR_NOTIF";


	public static final String STATUS_N = "N";
	public static final String WHITESPACE = " ";
	public static final int LINE_LENGTH = 50;

	// EM12 MESSAGE_PURPOSE
	public static final String PURPOSE_PROCESS_EMKT_DKAB_MESSAGE = "PROCESS_EMKT_DKAB_MESSAGE";
	public static final String KAS_ADUP_REPORT_URL = "KAS_ADUP_REPORT_URL";

}