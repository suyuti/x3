package tr.com.mkk.ksp.dibs.internal;

import tr.com.mkk.ksp.common.intface.KSPConstants;

public class DIBSConstants {

	public static final String KIYMET_KODU = "KIYMET_KODU";
	public static final String GUNBASI_MIKTARI = "GUNBASI_MIKTARI";
	public static final String DEPO_KODU = "DEPO_KODU";
	public static final String ALACAKLANDIRILAN_MIKTAR = "ALACAKLANDIRILAN_MIKTAR";
	public static final String BORCLANDIRILAN_MIKTAR = "BORCLANDIRILAN_MIKTAR";
	public static final String DONDURULMUS_MIKTAR = "DONDURULMUS_MIKTAR";
	public static final String KALAN_MIKTAR = "KALAN_MIKTAR";
	public static final String KIYMET_KODU2 = "KIYMET_KODU2";
	public static final String GUNBASI_MIKTARI2 = "GUNBASI_MIKTARI2";
	public static final String DEPO_KODU2 = "DEPO_KODU2";
	public static final String ALACAKLANDIRILAN_MIKTAR2 = "ALACAKLANDIRILAN_MIKTAR2";
	public static final String BORCLANDIRILAN_MIKTAR2 = "BORCLANDIRILAN_MIKTAR2";
	public static final String DONDURULMUS_MIKTAR2 = "DONDURULMUS_MIKTAR2";
	public static final String KALAN_MIKTAR2 = "KALAN_MIKTAR2";
	public static final String TARIH = "TARIH";
	public static final String MT10_PURPOSE_RECONCILIATION_ERROR_NOTIF = "DIBS_RECONCILIATION_ERROR_NOTIF";
	public static final String MT40_PURPOSE_DIFFERENCE_NOTIF = "MT40_PURPOSE_DIFFERENCE_NOTIF";
	public static final String MIC_XIST = "XIST";

	public static final String TM54_PURPOSE = "NEW_DIBS_ISIN";
	public static final String TM55_PURPOSE = "NEW_DIBS_COUPON";
	public static final String TM56_PURPOSE = "NEW_DIBS_UPDATE";
	public static final String TM56_INSERT_PURPOSE = "NEW_DIBS_DEFINITION";
	public static final String TM57_PURPOSE = "NEW_DIBS_PRICE";
	public static final String TM58_APPROVE_PURPOSE = "APPROVE_DIBS_UPDATE";
	public static final String TM58_APPROVE_DEFINION_PURPOSE = "APPROVE_DIBS_DEFINITON";
	public static final String TM58_CANCEL_PURPOSE = "CANCEL_DIBS_UPDATE";
	public static final String TM58_CANCEL_DEFINION_PURPOSE = "CANCEL_DIBS_DEFINITON";
	public static final String TM58_CORRECT_PURPOSE = "CORRECT_DIBS_UPDATE";
	public static final String TM64_PURPOSE = "PROCESS_HABR_GENL_FOR_REDEMPTION";

	/**
	 * DIBS_MIC : XIST
	 */
	public static final String DIBS_MIC_CODE = KSPConstants.MICS_XIST;

	/**
	 * Durum Kodu değerleri
	 */
	public static final String DIBS_DURUM_KODU_DUZELTME = "DZ";
	public static final String DIBS_DURUM_KODU_GIRIS = "GR";
	public static final String DIBS_DURUM_KODU_TANIMLAMA_GIRIS = "TG";
	public static final String DIBS_DURUM_KODU_IPTAL = "IP";
	public static final String DIBS_DURUM_KODU_ONAY = "ON";
	/**
	 * KIYMET TURU
	 */
	public static final String KT_HAZINE_BONOSU = "BONO";
	public static final String KT_DEVLET_TAHVILI = "TAHV";
	public static final String KT_HALKA_ARZ = "HARZ";
	public static final String KT_KAMU_ORTAKLIGI_SENEDI = "KOS";
	public static final String KT_GELIR_ORTAKLIGI_SENEDI = "GOS";

	/**
	 * DET_CLASS_CODES
	 */
	public static final String DCC_HAZINE_BONOSU = "HB";
	public static final String DCC_DEVLET_TAHVILI = "DT";
	public static final String DCC_ALTINA_DAYALI_TAHVIL = "ADT";
	public static final String DCC_ALTINA_DAYALI_KIRA_SERTIFIKASI = "ADK";
	public static final String DCC_HAZINE_KIRA_SERTIFIKASI_TRY = "KKT";
	public static final String DCC_DOVIZLI_HAZINE_KIRA_SERTIFIKASI = "DHK";
	public static final String DCC_DOVIZLI_HAZINE_IC_BORCLANMA_SENEDI = "DHS";

	/**
	 * KIYMET TURU KODU
	 */
	public static final String KT_CODE_KIRA_SERTIFIKASI = "KIRA";

	/**
	 * PARAMETRELER
	 */
	public static final String LBL_TARIH = "TARIH";
	public static final String LBL_VERGI_ORANI = "VERGI_ORANI";
	public static final String LBL_FAIZ_ORANI = "FAIZ_ORANI";

	public static final String LBL_IHALE_TARIHI = "IHALE_TARIHI";
	public static final String LBL_IHRAC_TARIHI = "IHRAC_TARIHI";
	public static final String LBL_VADE_TARIHI = "VADE_TARIHI";
	public static final String LBL_FAIZ_ODEME_TARIHI = "FAIZ_ODEME_TARIHI";
	public static final String LBL_IHRAC_TURU = "IHRAC_TURU";
	public static final String LBL_KIYMET_TURU = "KIYMET_TURU";
	public static final String LBL_KIYMET_KODU = "KIYMET_KODU";
	public static final String LBL_KIYMET_ADI = "KIYMET_ADI";
	public static final String LBL_KIYMET_NEVI = "KIYMET_NEVI";
	public static final String LBL_KIYMET_FIYATI = "KIYMET_FIYATI";

	public static final String LBL_KUPON_SAYISI = "KUPON_SAYISI";
	public static final String LBL_KUPON_SIKLIGI = "KUPON_SIKLIGI";
	public static final String LBL_IHALE_NUMARASI = "IHALE_NUMARASI";
	public static final String LBL_IHALE_NOMINALI = "IHALE_NOMINALI";
	public static final String LBL_ITFA_KURU = "ITFA_KURU";
	public static final String LBL_DIBS_TURU = "DIBS_TURU";
	public static final String LBL_SATILAMAZLIK_GOSTERGESI = "SATILAMAZLIK_GOSTERGESI";
	public static final String LBL_FAIZ_ORANI_DEGISMEZI = "FAIZ_ORANI_DEGISMEZI";
	public static final String LBL_GECERSIZLIK_GOSTERGESI = "GECERSIZLIK_GOSTERGESI";
	public static final String LBL_BILDIRILDI_GOSTERGESI = "BILDIRILDI_GOSTERGESI";
	public static final String LBL_SILINDI_GOSTERGESI = "SILINDI_GOSTERGESI";
	public static final String LBL_DISP_SAY_GOST = "DISPONIBILITEYE_SAYILIRLIK_GOSTERGESI";

	public static final String LBL_IHALE_BASLANGIC_FIYATI = "IHALE_BASLANGIC_FIYATI";

	public static final String LBL_ACIKLAMA1 = "ACIKLAMA1";
	public static final String LBL_ACIKLAMA2 = "ACIKLAMA2";

	public static final String LBL_FIYATLANDIRMA_TABANI = "FIYATLANDIRMA_TABANI";
	public static final String LBL_FAIZ_ORANI_TURU = "FAIZ_ORANI_TURU";
	public static final String LBL_PARA_BIRIMI = "PARA_BIRIMI";

	public static final String TYPE_STRING = "STRING";
	public static final String TYPE_BIGDECIMAL = "BIGDECIMAL";
	public static final String TYPE_DATE = "DATE";

	// TM54
	public static final String KEYWORD_BONO = "B";
	public static final String KEYWORD_TAHVIL = "T";
	public static final String KEYWORD_KIRA = "D";
	public static final String KEYWORD_HAZINE_USD = "01";
	public static final String KEYWORD_HAZINE_EUR = "32";
	public static final char KEYWORD_ALTINA_DAYALI = 'A';

	public static final String DIBS_TYPE_USD = "DIBSD";
	public static final String DIBS_TYPE_EUR = "DIBSE";
	public static final String DIBS_TYPE_TL = "DIBST";

	public static final String AS12_PURPOSE_APPROVE = "PROCESS_AS12_APPROVE";
	public static final String AS12_PURPOSE_CANCEL = "PROCESS_AS12_CANCEL";
	public static final String AS12_PURPOSE_UPDATE = "PROCESS_AS12_UPDATE";
	public static final String AS14_PURPOSE_UPDATE = "PROCESS_AS14_UPDATE";
	public static final String AS10_PURPOSE_BATCH_CSV = "PROCESS_AS10_BATCH_CSV";

	public static final String OP_TYPE_IHALE = "I";
	public static final String OP_TYPE_BORSA = "B";
	public static final String OP_TYPE_PORTFOY = "P";

	public static final String MSG_FUNCTION_AS10 = "DIBS_TRADE";
	public static final String MSG_FUNCTION_AS10_FORM = "DIBS_TRADE_AS10";

	public static final String DIBS_TRADE_ORDERS_OP_STAT_GIRIS = "GR";
	public static final String DIBS_TRADE_ORDERS_OP_STAT_ONAY = "ON";
	public static final String DIBS_TRADE_ORDERS_OP_STAT_IPTAL = "IP";
	public static final String DIBS_TRADE_ORDERS_OP_STAT_HATA = "HT";

	public static final String DIBS_TRADE_BATCH_GR = "GR";
	public static final String DIBS_TRADE_BATCH_OK = "OK";

	public static final String AS_FLAG_B = "B";
	public static final String AS_FLAG_S = "S";

	static final String LBL_MBR_ID = "MBR_ID";

	public static final String LBL_CSV = "CSV";
	public static final String LBL_CSV_ERROR = "CSV_ERROR_ROWS";

	public static final String LBL_MESSAGE_OID = "MESSAGE_OID";
	public static final String LBL_SENDER = "SENDER";
	public static final String LBL_SENDER_MEMBER = "SENDER_MEMBER";
	static final String LBL_USER_CODE = "USER_CODE";
	static final String LBL_MSG_TYPE = "MSG_TYPE";
	static final String LBL_MSG_PURPOSE = "MSG_PURPOSE";

	public static final String BALANCE_INCREASE = "MKK_INST_INCREASE";
	public static final String BALANCE_DECREASE = "MKK_INST_DECREASE";

	public static final String ADD_DEF_CODE_A = "A";

	public static final String DIBS_AS_BATCH_SELECT_SIZE = "DIBS_AS_BATCH_SELECT_SIZE";
	public static final String DIBS_AS_BATCH_WIDENING_SIZE = "DIBS_AS_BATCH_WIDENING_SIZE";

	public static final String ERR_YF27 = "YF27";

	// MESAJLA ILGILI ORTAK BILGILER
	public static final String DB_MESSAGE_SENDER_USER = "SENDER";
	public static final String DB_MESSAGE_SENDER_USER_TYPE = "SENDER_TYPE";
	public static final String DB_MESSAGE_SENDER_MEMBER_CODE = "SENDER_MEMBER";
	public static final String DB_MESSAGE_SENDER_REFERENCE = "SENDER_REFERENCE";

	public static final String DB_MESSAGE_PURPOSE = "PURPOSE";
	public static final String DB_MESSAGE_MESSAGE_ID = "MESSAGE_ID";
	public static final String DB_MESSAGE_RELATED_MESSAGE_ID = "RELATED_MESSAGE_ID";
	public static final String DB_MESSAGE_ORDER_INDEX = "ORDER_INDEX";
	public static final String DB_MESSAGE_ORDER_NO = "ORDER_NO";

	public static final String DB_MESSAGE_MESSAGE_OID = "MESSAGE_OID";
	public static final String DB_MESSAGE_TYPE_CODE = "TYPE";

	public static final String DB_MESSAGE_FUNCTION_OID = "MSG_FUNCTION_OID";

	public static final String DB_NEW_TRANS_INCOMING = "NEW_TRANS_INCOMING";
	public static final String DB_CONFIRM_TRANS_INCOMING = "CONFIRM_TRANS_INCOMING";
	public static final String DB_SEND_TRANS_INCOMING_BACK = "SEND_TRANS_INCOMING_BACK";

	public static final String DB_NEW_TRANS_OUTGOING = "NEW_TRANS_OUTGOING";

	public static final String PURPOSE_DIBS_INCOMING_DEPOT_TRANSFER = "DIBS_INCOMING_DEPOT_TRANSFER";
	public static final String DB_PROCESS_ERROR_MESSAGE = "PROCESS_ERROR_MESSAGE";
	public static final String DB_CONFIRM_TRANS_OUTGOING = "CONFIRM_TRANS_OUTGOING";
	public static final String DB_CANCEL_TRANS_OUTGOING = "CANCEL_TRANS_OUTGOING";
	public static final String DB_SEND_TRANS_OUTGOING_TO_UPDATE = "SEND_TRANS_OUTGOING_TO_UPDATE";
	public static final String DB_PROCESS_APPROVE_D06_MESSAGE = "PROCESS_APPROVE_D06_MESSAGE";

	// SERVICE_CHOICE
	public static final String SERVICE_CHOICE_OLD = "O";
	public static final String SERVICE_CHOICE_NEW = "N";

	// DB ICIN MIC-EK TANIM SABIT DEGERLER
	public static final String DB_MIC_VALUE = "XIST";
	public static final String DB_ADD_DEF_CODE = "A";

	// TALIMAT İLE İLGİLİ
	public static final String MKK_INST_PRIORITY = "50";
	public static final String MKK_INST_CSD_PRIORITY = "0";

	public static final String DB_ALISTARIHI = "ALISTARIHI";
	public static final String DB_ALIS_TARIHI = "ALIS_TARIHI";
	public static final String DB_MIKTAR = "MIKTAR";
	public static final String DB_SISTEM_KODU = "SISTEM_KODU";
	public static final String DB_GIRIS_SAATI = "GIRIS_SAATI";
	public static final String DB_ALAN_BANKA_KODU = "ALAN_BANKA_KODU";

	public static final String DB_ALAN_SUBE_KODU = "ALAN_SUBE_KODU";
	public static final String DB_KIYMETKODU = "KIYMETKODU";
	public static final String DB_KIYMET_KODU = "KIYMET_KODU";
	public static final String DB_GIRISYAPILACAKDEPOKODU = "GIRISYAPILACAKDEPOKODU";
	public static final String DB_GIRIS_YAPILACAK_DEPO_KODU = "GIRIS_YAPILACAK_DEPO_KODU";
	public static final String DB_GONDEREN_SEHIR_KODU = "GONDEREN_SEHIR_KODU";
	public static final String DB_ALISBEDELI = "ALISBEDELI";
	public static final String DB_ALIS_BEDELI = "ALIS_BEDELI";

	public static final String DB_SIRA_NUMARASI = "SIRA_NUMARASI";
	public static final String DB_ALICININ_ADI_SOYADI = "ALICININ_ADI_SOYADI";
	public static final String DB_ALICININ_HESAP_NUMARASI = "ALICININ_HESAP_NUMARASI";
	public static final String DB_OBEK_TURU = "OBEK_TURU";
	public static final String DB_GONDEREN_SUBE_KODU = "GONDEREN_SUBE_KODU";
	public static final String DB_SORGU_NUMARASI = "SORGU_NUMARASI";
	public static final String DB_GONDEREN_BANKA_KODU = "GONDEREN_BANKA_KODU";

	public static final String DB_ACIKLAMA = "ACIKLAMA";
	public static final String DB_ACIKLAMA1 = "ACIKLAMA1";

	public static final String DB_ALAN_SEHIR_KODU = "ALAN_SEHIR_KODU";
	public static final String DB_SON_MESAJ_BELIRTECI = "SON_MESAJ_BELIRTECI";
	public static final String DB_ISLEM_SAATI = "ISLEM_SAATI";

	public static final String DB_CIKISYAPILACAKDEPOKODU = "CIKISYAPILACAKDEPOKODU";
	public static final String DB_CIKIS_YAPILACAK_DEPO_KODU = "CIKIS_YAPILACAK_DEPO_KODU";
	public static final String DB_ALAN_KATILIMCI_KODU_EMKT = "ALAN_KATILIMCI_KODU";
	public static final String DB_GONDEREN_KATILIMCI_KODU_EMKT = "GONDEREN_KATILIMCI_KODU";

	public static final String DB_TRANSFER_PARAMETER_HICBIRI = "0"; // 0-Gelenlerin
	                                                                // Tümü
	                                                                // DBDEPO
	                                                                // Hesabına
	                                                                // Alınsın
	public static final String DB_TRANSFER_PARAMETER_KENDI_KURUMUM_HARIC = "1"; // 1-Kendi
	                                                                            // kurumumdan
	                                                                            // gelenler
	                                                                            // hesaba
	                                                                            // diğerleri
	                                                                            // DBDEPO’ya
	                                                                            // alınsın
	public static final String DB_TRANSFER_PARAMETER_TUMU = "2"; // 2-Tüm
	                                                             // gelenler
	                                                             // hesaba
	                                                             // alınsın

	// DB EMIR DURUMLARI
	public static final String DB_STATE_GIRIS = "GR";
	public static final String DB_STATE_ONAY = "ON";
	public static final String DB_STATE_ONAY_IPTAL = "OI";
	public static final String DB_STATE_GIRIS_IADE = "GI";
	public static final String DB_STATE_IPTAL = "IP";
	public static final String DB_STATE_DUZELTME = "DZ";


	// DB GIRIS-CIKIS
	public static final String DB_DEPO_ENTRY = "G";
	public static final String DB_DEPO_EXIT = "C";

	// EMKT MASTER tablosundaki state bilgileri
	public static final String EMKT_STAT_GR = "GR";
	public static final String EMKT_STAT_CH = "CH";

	public static final String EMKT_STAT_OK = "OK";

	// Paging
	public static final int PAGE_SIZE = 100;
	public static final String nextPage = "NEXT";
	public static final String prevPage = "PREV";
	public static final String firstPage = "FIRST";
	public static final String lastPage = "LAST";

	/**
	 * EMKT MESSAGE FUNCTIONS
	 */

	public static final String AKTR_ISTE = "AKTR-ISTE";

	public static final String EMKT_HEDR = "EMKT-HEDR";
	public static final String HABR_GENL_GIDEN = "HABR-GENL-GIDEN";

	public static final String DB12_DESCRIPTION = "GELEN IADE";
	public final static String GENERAL_PARAM_SPLIT_CHARACTER = ",";

	/**
	 * MESAJ_KODLARI
	 */
	public static final String MESAJ_KODU_D06 = "D06";

}
