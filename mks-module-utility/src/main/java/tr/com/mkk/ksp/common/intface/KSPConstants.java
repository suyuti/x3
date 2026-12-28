package tr.com.mkk.ksp.common.intface;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * KSP uygulamasının genelinde kullanılan sabitler.
 */
public interface KSPConstants {

	public String VERSION = "000";

	public String NOTIFY_SUCCESS_MESSAGE = "Emir başarıyla sisteme kaydedilmiştir.";

	public String SS_TABLE = "TABLE";
	public String SS_OBJECT_KEY = "$";
	public String SS_PROCESS_TYPE = "PROCESS_TYPE";
	public String SS_PROCESS_TYPE_UPDATE = "UPDATE";
	public String SS_PROCESS_TYPE_INSERT = "INSERT";
	public String SS_PROCESS_TYPE_DELETE = "DELETE";
	public String SS_PROCESS_TYPE_CANCEL = "CANCEL";
	public String SS_PROCESS_TYPE_APPROVE = "APPROVE";

	public String AU_PROCESS_TYPE_LOAD    = "LOAD";
	public String AU_PROCESS_TYPE_ADD     = "ADD";
	public String AU_PROCESS_TYPE_CREATE  = "CREATE";
	public String AU_PROCESS_TYPE_UPDATE  = "UPDATE";
	public String AU_PROCESS_TYPE_DELETE  = "DELETE";
	public String AU_PROCESS_TYPE_CANCEL  = "CANCEL";
	public String AU_PROCESS_TYPE_APPROVE = "APPROVE";
	
	public String QRTZ_TYPE_BATCH = "BATCH";
	public String QRTZ_TYPE_ENGINE = "ENGINE";
	public String QRTZ_TYPE_ENGINE_CRITICAL = "ENGINE_CRITICAL";
	public String QRTZ_TYPE_ENGINE_OI = "ENGINE_OI";
	public String ENGINE_CRITICAL = "1";
	public String ENGINE_NOT_CRITICAL = "0";
	public String ENGINE_OI = "2";

	public String DEFAULT_INST_START_TIME = "000001";
	public String DEFAULT_INST_END_TIME = "235959";

	
	// Sertifika tipleri
	public String CERTIFICATE_TYPE_KISISEL = "KİŞİSEL";
	public String CERTIFICATE_TYPE_SISTEM = "SİSTEM";

	// MBR_RELATION_TYPES
	public String MBR_REL_TYPE_HEPSI = "0";

	public String MBR_REL_TYPE_FIZIKI_TESLIM = "2";

	public String TVS_USER_TVS991 = "TVS991";

	// Mesaj Tipleri
	public String ALIM_SATIM = "AS";
	public String VIP_ALIM_SATIM = "VIP";
	public String HESAP = "TH";
	public String UYE = "TU";
	public String TEMERRUT = "TE";
	public String KIYMET_TRANSFER = "KT";
	public String KIYMET_TRANSFER_ESLESTIRME = "KTE";
	public String ILK_HALKA_ARZ = "HA";
	public String GENEL_KURUL = "GK";
	public String BILINMEYEN_PAYLAR = "BP";
	public String HAK_KULLANIM = "HK";
	public String HACIZ_ISLEMLERI = "HC";
	public String YATIRIM_FONU = "YF";
	public String BORSA_YATIRIM_FONU = "BF";
	public String TALIMAT = "RRR";
	public String SARTLI_VIRMAN = "SV";
	public String SARTLI_VIRMAN_ESLESTIRME = "SVE";
	public String GELIR_ISLEMLERI = "GE";
	public String YETKI = "YT";
	public String PAGE = "PG";
	public String KIYMET_TANIMLAMA = "TM";
	public String OPPOSE = "OP";
	public String YATIRIMCI_BLOKAJ_MESAJI = "YB";
	public String YASAK_ISLEMLERI = "IY";
	public String MANAGE = "MANAGE";
	public String DIBS = "DB";
	public String EMKT = "EM";
	public String ODUNC = "OD";
	public String REHIN_TEMINAT = "RT";
	public String SMS = "SMS";
	public String KAP = "KAP";
	public String INTIFA = "IT";
	public String BORC_ALACAK = "OI";
	public String REPORT = "REP";
	public String REPORTS = "REPORTS";
	public String ORTAK_ISLEMLER = "OR";
	public String SONIC_MSG_TYPE = "SI";
	public String BILDIRIM = "BS";
	public String INSTRUCTION = "INS";
	public String ELUS = "US";
	public String ACCOUNT = "ACCOUNT";
	public String OTHER = "OTHER";
	public String TURIB_INTEGRATION = "TI";
	public String HISSE_TERCIHLI_REPO = "HTR";
	public String IHRAC = "IH";
	public String MUTABAKAT = "MT";
	public String GUVENLIK = "GU";
	public String DIBS_KIYMET = "DTM";
	public String CASH = "MB";
	public String EGK = "EGK";
	public String MEVITAS = "MV";
	public String ITFA = "IK";
	public String IFLAS_TASFIYE = "IF";
	public String MS10_MSG_TYPE = "MS";
	public String SYSTEM_DEFINITION = "SS";
	public String BATCH_MSG_TYPE = "XB";
	public String REMOTE_CALL_LOGGER = "RCL";
	public String HAPIS = "HP";
	public String WS_MSG_TYPE = "WS";
	public String BISTECH = "NOMX";
	public String GS = "GS";
	public String COMMON_PROCESS = "CP";
	public String SECURITY = "SEC";
	public String UTIL = "UT";
	public String DARPHANE = "DS";
	public String AURORA_YETKI_KONTROL = "PQ";
	public String MENKUL_KIYMET_TERCIHLI_REPO = "MKTR";
	public String TAHHUTLU_PAY_REPO = "SKP";
	public String TAHHUTLU_KIRA_SERTIFIKASI_REPO = "SKO";


	// Duyuru İşlevleri

	public String INFO_MESSAGE_UNREAD = "0";
	public String INFO_MESSAGE_READ = "1";
	public String INFO_MESSAGE_MEMBER_STATUS_CODES = "11,21";
	public String REPORT_NOTIF_MESSAGE_SUBJECT = "Zip Raporu Çalıştırma Sonucu";
	public String REPORT_NOTIF_MESSAGE_INFO = " raporunuz hazırlanmıştır. Zip Raporu ekranından raporu bilgisayarınıza indirebilirsiniz.";

	// Mesaj İşlevleri
	public String PURPOSE_INSERT_GK_INFO = "INSERT_GK_INFO";
	public String PURPOSE_NEW_PON = "NEW_PON";
	public String PURPOSE_NEW_PON_TRANSFER = "NEW_PON_TRANSFER";
	public String PURPOSE_NEW_POOL_TO_UNKNOWN_TRANSFER = "NEW_POOL_TO_UNKNOWN_TRANSFER";
	public String PURPOSE_HK_NEW_ALLOTMENT_RESPONSE = "NEW_ALLOTMENT_RESPONSE";
	public String PURPOSE_HK_APPROVE_ALLOTMENT_RESPONSE = "APPROVE_ALLOTMENT_RESPONSE";
	public String PURPOSE_HK_NEW_ALLOTMENT_RESPONSE_CSV = "NEW_ALLOTMENT_RESPONSE_CSV";
	public String PURPOSE_HK_UPDATE_ALLOTMENT_RESPONSE = "UPDATE_ALLOTMENT_RESPONSE";
	public String PURPOSE_HK_CANCEL_ALLOTMENT_RESPONSE = "CANCEL_ALLOTMENT_RESPONSE";
	public String PURPOSE_NEW_BP14 = "NEW_BP14";
	public String PURPOSE_UPDATE_BP14 = "UPDATE_BP14";
	public String PURPOSE_DETAILAPPROVE_BP14 = "DETAILAPPROVE_BP14";
	public String PURPOSE_NEW_REGISTRATION_REQUEST = "NEW_REGISTRATION_REQUEST";
	public String PURPOSE_NEW_REGISTRATION_CSV = "NEW_REGISTRATION_CSV";
	public String PURPOSE_ACCEPT_REGISTRATION = "ACCEPT_REGISTRATION";
	public String PURPOSE_APPROVE_REGISTRATION = "APPROVE_REGISTRATION";
	public String PURPOSE_NEW_REGISTRATION_WITHOUT_PHYSICAL_DELIVERY = "NEW_REGISTRATION_WITHOUT_PHYSICAL_DELIVERY";
	public String PURPOSE_APPROVE_REGISTRATION_WITHOUT_PHYSICAL_DELIVERY = "APPROVE_REGISTRATION_WITHOUT_PHYSICAL_DELIVERY";
	public String PURPOSE_MKS_SEARCH = "MANAGEMENT_SEARCH";
	public String PURPOSE_YF36_CSV = "YF36CSV";
	public String PURPOSE_NEW_TRANSFER = "NEW_TRANS";
	public String PURPOSE_NEW_TRANSFER_CSV = "NEW_TRANS_CSV";
	public String PURPOSE_MALIYE_USER_AUTH = "MALIYE_USER_AUTH";
	public String PURPOSE_MERNIS_USER_AUTH = "MERNIS_USER_AUTH";
	public String PURPOSE_ISSUER_PAYMENT_NOTIF = "ISSUER_PAYMENT_NOTIF"; 
	public String PURPOSE_DEAD_QUEUE_MESSAGE = "XB_DEAD_QUEUE_MESSAGE";
	public String PURPOSE_US11_LD_SUSPENDED_DATE_UPDATE = "US11_LD_SUSPENDED_DATE_UPDATE";
	
	// TEFASP Mesaj İşlevleri
	public String PURPOSE_TEFASP_PUT_BLOCKAGE = "PUT_BLOCKAGE";
	public String PURPOSE_TEFASP_ISSUER_PUT_BLOCKAGE = "ISSUER_PUT_BLOCKAGE";
	public String PURPOSE_TEFASP_CANCEL_BLOCKAGE = "CANCEL_BLOCKAGE";
	public String PURPOSE_TEFASP_ISSUER_CANCEL_BLOCKAGE = "ISSUER_CANCEL_BLOCKAGE";
	public String PURPOSE_TEFASP_REALIZE_MF_TRANSFER = "REALIZE_MF_TRANSFER";
	public String PURPOSE_TEFASP_REALIZE_PGF_TRANSFER = "REALIZE_PGF_TRANSFER";

	// Sender Receiver Flag
	public String SENDER = "S";
	public String RECEIVER = "R";

	// Cinsiyet
	public String GENDER_MALE = "M";
	public String GENDER_FEMALE = "F";

	// Kıymet durumu : Aktif/Pasif
	public String PURPOSE_AKTIF = "AKTIF";
	public String PURPOSE_PASIF = "PASIF";
	public String AKTIF = "Y";
	public String PASIF = "N";
	public String INVESTOR_BANNED = "B";
	public String HEPSI = "ALL";
	public String ISLEM_YAPAMAZ = "X";
	public String ISLEM_YAPAMAZ_OST1 = "O1";
	public String ISLEM_YAPAMAZ_OST2 = "O2";
	public String ISLEM_YAPAMAZ_IA = "IA";
	public String ISLEM_YAPAMAZ_SS = "SS";
	public String ISLEM_YAPAMAZ_IP = "IP";
	public String ISLEM_YAPAMAZ_SB = "SB";
	public String ISLEM_YAPAMAZ_DG = "DG";
	public String SERTIFIKA_IPTAL_EDILMIS = "SI";
	public String SERTIFIKA_ASKIDA = "SA";
	public String DIGIT_SIFIR = "0";
	// Borç/Alacak
	public String BORC = "D";
	public String ALACAK = "C";

	// Ek Tanım Halka Açıklık durumu
	public String HALKA_ACIK = "Y";
	public String HALKA_KAPALI = "N";

	// Ek Tanım Bağlam bilgisi
	public String BAGLAM_VAR = "Y";

	// Kimlik bilgilerini İhracciya kisitlama
	public String KIMLIK_KISITLA_CONFIRM = "E";

	// Ek Tanım Yasaklılık durumu
	// MbrMicDef yasaklılık durumu
	public String BORSA_ISLEM_YASAGI = "Y";
	public String NORMAL_YASAKSIZ = "N";

	public String CURR_CODE_TRY = "TRY";
	public String CURR_CODE_TRL = "TRL";
	public String CURR_CODE_USD = "USD";
	public String CURR_CODE_EUR = "EUR";
	public String CURR_CODE_XAU = "XAU";

	// Kıymet Yasaklılık durumu
	public String KIYMET_MKK_GECICI_ISLM_YAPAMAZ = "N";
	public String KIYMET_NORMAL_ISLEM_YAPABILIR = "Y";

	// Uye - Hesap yasaklılık durumları
	public String NORMAL_ISLEM_YAPABILIR = "N";
	public String GECICI_ISLEM_YAPAMAZ = "M";
	public String IFLAS = "I";
	public String TASFIYE = "T";
	public String KIMLIKSIZ = "K"; // Hesap için
	public String ISLEM_YASAKLI = "Y";
	public String SPK_ISLEM_YASAGI = "S";

	// YAsak kaydına ait balance durumu
	public String BAKIYE_VAR = "Y";
	public String BAKIYE_YOK = "N";

	// Uye tipleri (MEMBER_TYPES)
	public String ARACI_KURUM = "1";
	public String BANKA = "2";
	public String TAKAS = "3";
	public String MKK = "8";
	public String YMSK = "YM";

	public String SPK = "10";
	public String TCMB = "TC";
	public String PORTFOY_YONETIM_SIRKETI = "PY";
	public String KATILIM_BANKASI = "KB";
	public String YATIRIM_ORTAKLIGI = "YO";
	public String VADELI_ISLEMLER_ARACILIK_SIRKETI = "VA";
	public String LISANSLI_DEPO_ISLETMESI = "LD";
	public String UPAK = "UP";
	public String YETKILI_SINFLANDIRICI = "YS";
 
	// Uye turleri (MEMBER_CLASSES)
	public String ARACI_KURULUS = "AK";
	public String IHRACCI = "IH";
	public String DIGER = "DI";
	public String EKK = "EK";
	
	public String IHRAC_TURU_OSBA = "O";
	public String IHRAC_TURU_DIBS = "D";
	public String IHRAC_TURU_VDK  = "V";

	public String MBR_CUSTD_CLASS_YABANCI_SAKLAMA = "Yabancı Saklama";
	public String MBR_CUSTD_CLASS_PORTFOY_SAKLAMA = "Portföy Saklama";
	public String MBR_CUSTD_CLASS_SAKLAMA = "Saklama";
	public String MBR_CUSTD_CLASS_DIGER = "Diğer";
	public String MBR_CUSTD_CLASS_TEST = "Test";
	public String MBR_CUSTD_CLASS_GENEL_SAKLAMA = "Genel Saklama";
	public String MBR_CUSTD_CLASS_SINIRLI_SAKLAMA = "Sınırlı Saklama";
	public String MBR_CUSTD_CLASS_ELUS_SAKLAMA = "Elüs Saklama";

	public String CUSTD_CLASS_YABANCI_SAKLAMA = "1";
	public String CUSTD_CLASS_PORTFOY_SAKLAMA = "2";
	public String CUSTD_CLASS_SAKLAMA = "3";
	public String CUSTD_CLASS_GENEL_SAKLAMA = "3";
	public String CUSTD_CLASS_SINIRLI_SAKLAMA = "6";
	public String CUSTD_CLASS_ELUS_SAKLAMA = "7";
	public String CUSTD_CLASS_DIGER_SAKLAMA = "4";
	public String CUSTD_CLASS_TEST_SAKLAMA = "5";

	// Üyelik Aidatı
	public String MBRSHIP_FEE_NORMAL = "NR";

	public String MBRSHIP_FEE_GIP_SIP = "GS";

	// Hesap Hareketlilik durumu
	public String HESAP_HAREKETLI_HAMILINE_HESAP = "EH";
	public String HESAP_HAREKETLI_SICILLI_HESAP = "ES";
	public String HESAP_HAREKETLI_KIMLIKLI_ESLESMEMIS_HESAP = "ET";
	public String HESAP_HAREKETSIZ_HESAP = "H";
	public String HESAP_HAREKETSIZ_KIMLIKSIZ_HESAP = "HG";

	// Hesap işlem durumu
	public String HESAP_ISLEM_DURUM_NORMAL = "A";
	public String HESAP_ISLEM_DURUM_KAPALI = "P";

	public String HESAP_AKYTLHES = "AKYTLHES";
	public String HESAP_AKTEMHES = "AKTEMHES";
	public String HESAP_AKTAH = "AKTAH";
	public String HESAP_AKNCH = "AKNCH";
	public String HESAP_RPTAH = "RPTAH";
	public String HESAP_UPAK_TAKAS = "UPAKTAH";
	public String HESAP_UPAK_HATA  = "UPHATAP";
	public String HESAP_ORG_MARKET_TBTAH = "TBTAH";
	public String HESAP_ORG_MARKET_TTTAH = "TTTAH";
	public String HESAP_RPNCH = "RPNCH";
	public String HESAP_TTTEH  = "TTTEH";
	public String HESAP_UPAK_TEMERRUT  = "UPTEMHES";
	public String HESAP_MRTAH = "MRTAH";
	public String HESAP_MRNCH = "MRNCH";
	public String HESAP_TPNCH = "TPNCH";
	public String HESAP_TKNCH = "TKNCH";
	public String HESAP_TPTAH = "TPTAH";
	public String HESAP_TKTAH = "TKTAH";
	public String HESAP_XTK = "XTK";

	// Hesap sınıfları
	public String YTRMC_SKLM_HSB = "1";
	public String PRTFY_YTRMC_SKLM_HSB = "2";
	public String YTRMC_FONU_SKLM_HSB = "3";
	public String AK_PORTFOY_HESABI = "4";
	public String HALKA_ARZ = "5";
	public String IHRACCI_ORTAK_HESABI = "6";
	public String ACENTE_ISLEMCI_SKLM_HSB = "7";
	public String YTRMC_FONU_ISLEMCI_SKLM_HSB = "8";
	public String PRTFY_YNTM_ISLEMCI_SKLM_HSB = "9";
	public String YTRM_ORTK_SKLM_HSB = "10";
	public String YTRMC_ORTK_ISLEMCI_SKLM_HSB = "11";
	public String AK_TAKAS_HAVUZ_HESABI = "12";
	public String AK_TEMERRUT_HAVUZ_HESABI = "13";
	public String TAKASBANK_TAKAS_HAVUZ_HESABI = "14";
	public String TAKASBANK_TEMERRUT_HAVUZ_HESABI = "15";
	public String SK_NETLESTIRME_HAVUZU = "16";
	public String IHRACCI_HAVUZ_HESABI = "17";
	public String IHRACCI_STLBLR_PYLR_HSB = "18";
	public String AK_TEMERRUT_HESABI = "19";
	public String YTL_HAVUZ_HESABI = "20";
	public String TAKASBANK_OHSP_HAVUZ_HESABI = "21";
	public String AK_HATA_PORTFOY_HESABI = "22";
	public String KAYDI_BILINMEYEN_ORTAK_HESABI = "23";
	public String FIZIKI_BILINMEYEN_ORTAK_HESABI = "24";

	public String SK_TEMERRUT_HAVUZU = "26";
	public String OZEL_SEKTOR_TAHVILI_HAVUZ_HESABI = "27";
	public String TAKASBANK_OZEL_SEKTOR_TAHVILI_TAKAS_HAVUZU = "28";
	public String TAKASBANK_REPO_TAKAS_HAVUZ_HESABI = "28";
	public String DIBS_DEPO_HESABI = "29";
	public String FON_DEPO_HESABI = "31";
	public String TEFASP = "32";
	public String IHRACCI_VARANT_SAKLAMA_HESABI = "33";
	public String OPSIYON_AK_TAKAS_HAVUZ_HESABI = "42";
	public String REPO_AK_TAKAS_HAVUZ_HESABI = "35";
	public String TAKASBANK_OPSIYON_TAKAS_HAVUZ_HESABI = "36";
	public String TAKASBANK_OPSIYON_TEMERRUT_HAVUZ_HESABI = "44";
	public String TAKASBANK_REPO_TEMERRUT_HAVUZ_HESABI = "37";
	public String OPSIYON_TEMERRUT_HAVUZ_HESABI = "45";
	public String REPO_TEMERRUT_HAVUZ_HESABI = "40";
	public String TAKASBANK_TERS_REPO_BLOKE_HESABI = "41";
	public String LISANSLI_DEPO_HAVUZ_HESABI = "43";
	public String YMSK_GLOBAL_HESAP = "46";
	public String YURTDISI_IHRAC_HESABI = "47";
	public String TBCCP_HESABI = "48";
	public String TBNCCP_HESABI = "49";
	public String TVSONBEHALF_HESABI = "50";
	public String OSBA_CCP_TEMERRÜT_HESABI = "51";
	public String OSBA_NCCP_TEMERRÜT_HESABI = "52";
	public String PAY_REPO_TEMERRÜT_HESABI = "53";
	public String TAKASBANK_PAY_REPO_TAKAS_HAVUZ_HESABI = "54";
	public String AK_NCCP_TAKAS_HAVUZ_HESABI = "56";
	public String TVSONBEHALF_NCCP_HESABI = "57";
	public String TEMINAT_VARLIKLI_IHRAC = "58";
	public String URUN_PIYASASI_ARACI_KURUM_TAKAS_HAVUZ_HESABI = "59";
	public String URUN_PIYASASI_ARACI_KURUM_TEMERRUT_HAVUZ_HESABI = "60";
	public String URUN_PIYASASI_HATALI_PORTFOY_HESABI = "61";
	
	public String RP_NCCP_TAKAS_HAVUZ_HESABI = "65";
	public String MKTR_NCCP_TAKAS_HAVUZ_HESABI = "66";
	public String MKTR_AK_TAKAS_HAVUZ_HESABI = "67";
	public String SKP_NCCP_TAKAS_HAVUZ_HESABI = "68";
	public String SKP_AK_TAKAS_HAVUZ_HESABI = "69";
	public String SK_TVS_TAKAS_HAVUZ_HESABI = "70";
	public String SK_TVS_XTK_TAKAS_HAVUZ_HESABI = "71";
	public String SKO_NCCP_TAKAS_HAVUZ_HESABI = "72";
	public String SKO_AK_TAKAS_HAVUZ_HESABI = "73";

	// Uye popup kontrolleri
	public static final String PORTFOY_SAKLAYICI_POPUP = "PORTFOY_SAKLAYICI_POPUP";
	public static final String TM_134_CSV = "TM134_CSV";
	public static final String PURPOSE_TM50_TRANSFORM_CSV = "TM50_TRANSFORM_CSV";

	// Hesap No
	public String DIBS_ACC_DBDEPO = "DBDEPO";
	public String ACC_NO_IHRACH = "IHRACH";

	
	// Hesap Açma Neden Kodu (accOpenRsnCode)
	public String NDN_KODU_NORMAL = "N";
	public String NDN_KODU_HALKA_ARZ = "H";
	public String NDN_KODU_DEVIR = "D";
	public String NDN_KODU_FON_GECIS = "FG";
	// AK Hesap İşlem Durumları
	public String GECICI = "S";
	public String NORMAL = "A";
	public String KAPALI = "P";
	// Hesap bağlantı türü (jointType)
	public String TEKIL_HESAP = "I";
	public String MUSTEREK_HESAP = "J";
	// Hesap ortaklık türleri (accPartnershipType)
	// public String ORTAKLIK_TIPI_MUSTEREK_MULKIYET = "M";
	public String ORTAKLIK_TIPI_MUTESELSIL = "T";
	public String ORTAKLIK_TIPI_ORANSAL = "O";
	// Hesap tipi (isBearedAcc)
	public String HESAP_TIPI_NAMA = "B";
	public String HESAP_TIPI_HAMILINE = "R";
	// Havuz hesabı mı
	public String HESAP_SINIFI_HAVUZ_HESABIDIR = "1";

	// KİMLİK BİLGİLERİ
	// Uyruk
	public String UYRUK_YERLI = "D";
	public String UYRUK_YABANCI = "R";
	// Kimlik Tipi
	public String KIMLIK_GERCEK = "R";
	public String KIMLIK_TUZEL = "L";
	public String KIMLIK_FON = "F";
	public String KIMLIK_YATORTK = "T";
	public String KIMLIK_DIGER = "O";

	// TempAccsInMbr kayıt durumu
	public String ESLESME_GIRIS = "GR";
	public String ESLESME_ONAY = "ON";
	public String ESLESME_GUNCELLE = "DG";
	public String ESLESME_DUZELTILECEK = "DZ";

	// InvestorUpdate kayıt durumu
	public String DEGISIKLIK_ILK_GIRIS = "IG";
	public String DEGISIKLIK_GIRIS = "GR";
	public String DEGISIKLIK_ONAY = "ON";
	public String DEGISIKLIK_TAMAM = "OK";
	public String DEGISIKLIK_IPTAL = "IP";

	public String MERNIS_SORGULANDI = "1";
	public String MERNIS_SORGULANMADI = "0";
	
	public String MERNIS_IS_NOT_BLUE_PERSON = "0";
	public String MERNIS_IS_BLUE_PERSON = "1";
	
	public String MERSIS_SORGULANDI = "OK";
	public String MERSIS_SORGULANMADI = "GR";
	public String MERSIS_SORGU_GIRIS = "GR";
	public String MERSIS_SORGU_MERSIS_NO_NULL = "NL";
	public String MERSIS_SORGU_GUNCELLEME = "GN";
	public String MERSIS_SORGU_OK = "OK";
	public String MERSIS_SORGU_HATALI = "HT";

	// InvMergeRegistry kayıt durumu
	public String SICIL_BIRLESTIRME_GIRIS = "GR";
	public String SICIL_BIRLESTIRME_ONAY = "ON";
	public String SICIL_BIRLESTIRME_IPTAL = "IP";

	// Mükellef türü
	public String DAR_MUKELLEF = "L";
	public String TAM_MUKELLEF = "U";

	// Kimlik Status
	public String MERNIS_SORULACAK = "MS";
	public String MERNIS_KABUL = "MK";
	public String MERNIS_RED = "MR";

	// Kimlik Maliye Status
	public String MALIYE_SORULACAK = "MS";
	public String MALIYE_KABUL = "MK";
	public String MALIYE_RED = "MR";

	// Ayraç - (tel ve fax alanlarının arasında kullanılır)
	public String SEPARATOR = "-";

	// Ülke Kodu
	public String TURKIYE = "TR";

	// IBAN_DELETE_CHAR
	public String IBAN_DELETE_CHAR = "0"; // csv den girildiginde IBAN alaninin
											// silinmesi gerektigini gosterir.

	// Hesap Bilgileri
	public int TAX_NO_LENGTH = 10;

	public int ACC_NO_LENGTH = 15;

	// ADRES BİLGİLERİ
	public String ADRES_IRTIBAT = "I";

	public String ADRES_WEB = "W";
	public String ADRES_ADNKS = "A";
	public String ADRES_TURU_EV = "E";
	public String ADRES_TURU_IS = "I";
	public String ADRES_TURU_DIGER = "D";
	public String ADRES_TURU_EV_AD = "EV";
	public String ADRES_TURU_IS_AD = "İŞ";
	public String ADRES_TURU_DIGER_AD = "DİĞER";
	public String ADRES_TURU_ADNKS = "A";
	public String ADRES_TURU_DUMMY = "X";

	public String TALIMAT_ONCELIK_UC = "30";
	public String TALIMAT_ONCELIK_DORT = "40";
	public String TALIMAT_ONCELIK_DORT_BES = "45";
	public String TALIMAT_ONCELIK_BES = "50";
	public String TALIMAT_ONCELIK_ALTI = "60";
	public String TALIMAT_ONCELIK_DOKSAN_DOKUZ = "99";

	public String TAKAS_AMACLI_VIRMAN_BLOKAJ_TALIMATI = "YBSAB";
	public String YATIRIM_FONU_VIRMAN_BLOKAJ_TALIMATI = "YFSAB";
	public String TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI = "YBSAC";
	public String TAKAS_AMACLI_VIRMAN_BLOKAJ_IPTALI = "YBSAI";
	public String YATIRIMCI_ALACAK_AKTARIM_TALIMATI = "YBALC";
	public String ARACI_KURUM_TAKAS_BANKA_BORCLU = "TBRCK";
	public String SAKLAMACI_KURUM_ARACI_KURUMA_BORCLU = "SKAKB";
	public String AK_SAKLAMACI_HESABI_TAKAS_HAVUZUNA_BORCLU = "IHTHB";
	public String AK_ISLEMCI_SAKLAMACI_ALACAKLI = "IHTHA";
	public String SAKLAMACI_KURUM_ALACAKLI = "SKAKA";
	public String TAKAS_HAVUZUNDAN_TEMERRUT_HAVUZUNA_AKTARIM = "TATEH";
	public String TAKAS_REPO_HAVUZUNDAN_TEMERRUT_HAVUZUNA_AKTARIM = "TATHR";
	public String TEMERRUT_HAVUZUNDAN_TAKAS_HAVUZUNA_AKTARIM = "TETAH";
	public String TAKAS_HAVUZUNDAN_TEMERRUT_HAVUZUNA_OPSIYON_AKTARIM = "TATHO";
	public String TEMERRUT_HAVUZUNDAN_TAKAS_HAVUZUNA_OPSIYON_AKTARIM = "TETHO";
	public String TAKAS_ALACAK_DAGITIMI = "TALCD";
	public String TAKAS_HESAPLARI_ALACAK_DAGITIMI = "TALTD";
	public String AK_TAKASBANK_TEMERRUT_HESABI_TAKASBANK_TEMERRUT_HAVUZU_ANLIK_SOZLESME = "STETK";
	public String AK_TAKASBANK_NCCP_TEMERRUT_HESABI_TAKASBANK_TEMERRUT_HAVUZU_ANLIK_SOZLESME = "NTEBK";
	public String AK_TAKASBANK_TEMERRUT_HESABI_TAKASBANK_TEMERRUT_HAVUZU_ANLIK = "ATETK";
	public String AK_TAKASBANK_NCCP_TEMERRUT_HESABI_TAKASBANK_TEMERRUT_HAVUZU_ANLIK = "NTETK";
	public String AK_TAKASBANK_TEMERRUT_HESABI_TAKASBANK_BRUT_TEMERRUT_HAVUZU_ANLIK = "BTETK";
	public String AK_TAKASBANK_TEMERRUT_HESABI_TAKASBANK_TEMERRUT_REPO_HAVUZU_ANLIK = "ATETR";
	public String AK_OPSIYON_TAKASBANK_TEMERRUT_HESABI_TAKASBANK_TEMERRUT_HAVUZU_ANLIK = "ATETO";
	public String AK_TEMHES_TEMERRUT_BORCU = "HTEMB";
	public String AK_TEMHES_TEMERRUT_ALACAGI_SOZLESME = "STEMA";
	public String AK_TEMHES_TEMERRUT_ALACAGI = "HTEMA";
	public String AK_ICI_YATIRIMCI_TEMERRUT_BORCU = "YTEMB";
	public String AK_ICI_YATIRIMCI_TEMERRUT_ALACAGI = "YTEMA";
	public String AK_TEMHES_BRUT_TEMERRUT_ALACAGI = "BTEMA";
	public String TEMERRUT_SOZLESME_BORC_KAPATMA = "TESBK";
	public String TEMERRUT_OPSIYON_SOZLESME_BORC_KAPATMA = "TOSBK";
	public String TEMERRUT_SOZLESME_BORC_KAPATMA_OK = "TESBO";
	public String TEMERRUT_OPSIYON_SOZLESME_BORC_KAPATMA_OK = "TOSBO";
	public String TAKAS_TEMERRUT_HAVUZU_YATIRIMCI_HESABI = "TEHYT";
	public String TAKAS_OPSIYON_TEMERRUT_HAVUZU_YATIRIMCI_HESABI = "TOHYT";
	public String KIYMET_BAKIYESININ_CIKIS_TALIMATI = "KIYDC";
	public String KIYMET_BAKIYESININ_GIRIS_TALIMATI = "KIYDG";
	public String ELUS_KIYMET_BAKIYESININ_CIKIS_TALIMATI = "ELKDC";
	public String ELUS_KIYMET_BAKIYESININ_GIRIS_TALIMATI = "ELKDG";
	public String TAKASBANK_TEMERRUT_BLOKE_ALACAK_SERB_TALIMATI = "TESRB";
	public String TAKASBANK_HISSE_REPO_TEMERRUT_BLOKE_ALACAK_SERB_TALIMATI = "TRSRB";
	public String TAKASBANK_OPSIYON_TEMERRUT_BLOKE_ALACAK_SERB_TALIMATI = "TOSRB";
	public String TRANSFER_EDILECEK_KIYMETLER_HESABINA_AKTARIM = "KTBLK";
	public String KIYMET_TRANSFER_TALIMATI = "KTTRN";
	public String HALKA_ARZ_TRANSFER_TALIMATI = "HATRN";
	public String REHIN_TEMINAT_AKTARIM_TALIMATI = "RTAKT";
	public String REHIN_TEMINAT_TRANSFER_EDIL_KIYM_HESAB_AKT_TALIMATI = "RTBLK";
	public String INST_MAKBC_MAKBG = "MAKBC-MAKBG";
	public String INST_HATDC_HATDG = "HATDC-HATDG";
	public String INST_KIYDC_KIYDG = "KIYDC-KIYDG";
	public String INST_OSBA_PAY_TERCIHLI_REPO_DONUS = "OSBHD";

	public String KIYMET_TRANSFER_TALIMATI_IPTAL_TALIMATI = "KTIPT";
	public String REHIN_TEMINAT_SATIS = "RTSAT";
	public String REHIN_TEMINAT_BLOKAJ_IPTAL_TALIMATI = "RTIPT";
	public String FON_SATIS_TALIMATI = "YFSAT";
	public String FON_ALIS_TALIMATI = "YFALS";
	public String FON_BLOKAJ_IPTAL_TALIMATI = "YFSIT";

	public String SARTLI_VIRMAN_BLOKAJINA_ALMA_TALIMATI = "SVBLK";
	public String SARTLI_VIRMAN_TRANSFER_TALIMATI = "SVTRN";
	public String REHIN_TEMINAT_CIKIS_TALIMATI = "RTCIK";

	public String ODUNC_ON_TEKLIF_BLOKAJA_ALMA_TALIMATI = "OPSPG";
	public String ODUNC_ON_TEKLIF_BLOKAJA_ALMA_TALIMAT_IPTALI = "OPSPI";
	public String ODUNC_HISSE_SENEDI_PIYASASI_TRANSFER_TALIMATI = "OPSPV";
	public String ODUNC_HISSE_SENEDI_PIYASASI_AKTARIM_TALIMATI = "OPSPA";
	public String ODUNC_HISSE_SENEDI_PIYASASI_TEMDIT_BLOKAJI = "OPBLK";
	public String ODUNC_ILERI_VALORLU_SOZLESME_IPTALI = "OPBLI";

	public String ODUNC_HISSE_SENEDI_PIYASASI_ISLEM_GERI_DONUS_TALIMATI = "OPSPK";
	public String ODUNC_HISSE_SENEDI_PIYASASI_ISLEM_BLOKAJ_IPTALI = "OPSPX";

	public String DONUSECEK_PAY_ONAY_TALIMATI = "DPONY";

	public String FIZIKSELDEN_KAYDIYE_GECIS_TALIMATI = "FZDKY";
	public String FIZIKSELDEN_KAYDIYE_GECIS_IPTAL_TALIMATI = "FZDKI";
	public String GENEL_KURUL_BLOKAJINA_ALMA_TALIMATI = "GKBLK";
	public String GENEL_KURUL_BLOKAJINDAN_CIKIS_TALIMATI = "GKCIK";
	public String ILK_HALKA_ARZ_IHRACCI_HAVUZ_HESABINA_AKTARIM_TALIMATI = "HAIBL";
	public String YATIRIMCI_BLOKAJ_GIRIS_TALIMATI = "YBLKG";
	public String YATIRIMCI_BLOKAJ_CIKIS_TALIMATI = "YBLKC";
	public String ILK_HALKA_ARZ_YATIRIMCI_HESABINA_AKTARIM_TALIMATI = "HAVGR";
	public String ILK_HALKA_ARZ_YATIRIMCI_HESABINA_AKTARIM_TALIMATI_IPTALI = "HAVIP";
	public String HAVUZ_HESABINDAN_BILINMEYEN_HESABINA_VIRMAN = "HABOH";
	public String BEDELSIZ_HAK_KULLANIM_AKTARIM_TALIMATI = "HKBDZ";
	public String HAK_KULLANIM_RUCHAN_KIYMET_GIRIS_TALIMATI = "HKRKG";
	public String HAK_KULLANIM_RUCHAN_IADE_TALIMATI = "HKRUI";
	public String HAK_KULLANIM_RUCHAN_KIYMET_CIKIS_TALIMATI = "HKRKC";
	public String TEMETTU_MAHSUP_TALIMATI = "HKMAH";
	public String SERMAYE_AZALTIM_NEDENIYLE_PAY_IPTAL_TALIMATI_HKIPH = "HKIPH";
	public String SERMAYE_AZALTIM_NEDENIYLE_PAY_IPTAL_TALIMATI_HKIPT = "HKIPT";
	public String SERMAYE_AZALTIM_RUCHAN_PAY_IPTALI = "HKRIP";
	public String SERMAYE_AZALTIM_SONRASI_SERB_TAVB_TALIMATI = "HKTVB";
	public String SARTLI_VIRMAN_TAKAS_ALACAK_DAGITIMI = "SVTAC";
	public String IFLAS_NEDENIYLE_REHIN_TEMINATTAN_SERBESTE = "IFRTS";
	public String IFLAS_IPTALI_NEDENIYLE_GIRIS = "IFIPT";
	public String IFLAS_NEDENIYLE_SERBEST = "IFSRB";
	public String KULLANILMAYAN_PAYLARIN_IPTALI = "HKKPI";
	public String SARTLI_VIRMAN_ZINCIR_SOZLESME = "SVZBL";
	public String HAK_KULLANIM_BEDELLI_KARSILIGINI_YATIRAN_YATIRIMCI_KAYIT_TALIMATI = "HKBKY";
	public String ORTAKLIKTAN_CIKARMA_NEDENIYLE_PAY_IPTAL_TALIMATI_ORCHT = "ORCHT";
	public String ORTAKLIKTAN_CIKARMA_NEDENIYLE_PAY_IPTAL_TALIMATI_ORIPT = "ORIPT";

	public String ASLI_EDIM_BLOKAJ_CIKIS_TALIMATI = "GSBLC";
	public String ASLI_EDIM_BLOKAJ_ALT_HESABI = "GSBL";

	public String BEDELLI_HAK_KULLANIM_AKTARIM_TALIMATI = "HKBDL";
	public String HAK_KULLANIM_IZ_KAYDI_GIRIS = "HKIZG";
	public String HAK_KULLANIM_IZ_KAYDI_CIKIS = "HKIZC";
	public String HAK_KULLANIM_HAVUZ_BAKIYESI_ARTIRIM = "HKHAG";
	public String HAK_KULLANIM_BEDELLI_KULLANIM_CIKIS  = "HKBDC";
	public String HAK_KULLANIM_BEDELSIZ_TALIMAT_CIKIS  = "HKBZC";

	public String HAPIS_HESABINA_AKTARILACAK_KIYMET_TALIMATI = "HPSGR";
	public String HAPIS_ISLEMINDEN_VAZGEC_TALIMATI = "HPSIP";
	public String AK_SARTLI_VIRMAN_BLOKAJINA_ALMA_TALIMATI = "SABLK";
	public String SAKLAMACI_KURUM_ARACI_KURUMA_TEMERRUT_BORCLU = "SKTEB";
	public String SAKLAMACI_KURUM_ARACI_KURUMDAN_TEMERRUT_ALACAKLI = "SKTEA";
	public String KIYMET_TRANSFERI_IPTAL_GERI_DONUS_TALIMATI = "KTITR";
	public String KIYMET_TRANSFERI_RED_TALIMATI = "KTRED";
	public String YTL_HAVUZ_HESABINA_AKTARIM = "YTAKT";
	public String SARTLI_VIRMAN_BLOKAJ_IPTAL_TALIMATI = "SVBIP";
	public String SARTLI_VIRMAN_BLOKAJ_IPTAL_BISTECH_TALIMATI = "SVBIN";
	public String SARTLI_VIRMAN_ZINCIR_IPTAL_TALIMATI = "SVZIP";

	public String HACIZ_KALDIRMA_TALIMATI = "HCKAL";
	public String HACIZ_AKTARIM_TALIMATI = "HCZKO";

	public String TAKAS_ALACAK_DAGITIMI_AMACIYLA_SVBLK = "SVBLA";
	public String SARTLI_VIRMAN_GERCEKLESTIRME_ALACAK_DAGITIMI = "SVSAC";
	public String OPOZE_HESABINA_AKTARILACAK_KIYMET_TALIMATI = "OPZGR";
	public String OPOZE_KALDIRMA_TALIMATI = "OPZIP";

	public String SARTLI_VIRMAN_NEDENIYLE_TAKAS_BORC_KAPATMA = "SVTBK";
	
	public String DARPHANE_SERTIFIKA_AKTARIM_TALIMATI = "DSAKT";
	public String DARPHANE_SERTIFIKA_BLOKAJ_IPTAL = "DSIPT";
	public String DARPHANE_SERTIFIKA_BLOKAJ_AKTARIMI = "DSBLK";


	public String BLOKAJ_IPTAL_TALIMATI = "BLIPT";
	public String ELUS_KIYMET_TBBL_SERB = "TBBLI";
	public String ELUS_US16_NEW = "ELUS_US16_NEW";
	public String HAK_KULLANIM_ONAYLI_BEDELLI_KULLANIM_TALIMATI = "HKOBI";
	public String IHALEDEN_ALIS_TALIMATI = "IHALS";
	public String IHALEDEN_SATIS_TALIMATI = "IHSAT";
	public String BORSADAN_ALIS_TALIMATI = "BRALS";
	public String BORSADAN_SATIS_TALIMATI = "BRSAT";
	public String PORTFOYDEN_ALIS_TALIMATI = "PRALS";
	public String PORTFOYDEN_SATIS_TALIMATI = "PRSAT";
	public String ITFASI_YAPILAN_KIYMET_CIKIS_TALIMATI = "ITFCK";
	public String DONUSECEK_PAY_IPTAL_TALIMATI = "DPION";
	public String DIBS_GECIS_AKTARIM_TALIMATI = "DBGEA";
	public String RT_SAKLAMA_HESABINDAN_SATIS_IPTAL_TALIMATI = "RTSAI";
	public String HALKA_ARZ_TAHSIS_SERMAYE_ARTIRIM_TALIMATI = "HATSR";
	public String HALKA_ARZ_BIRLESME_IHRAC_TALIMATI = "HABRL";
	public String HALKA_ARZ_BOLUNME_IHRAC_TALIMATI = "HABLN";
	public String ARACI_KURULUS_BIRLESIM_TALIMATI = "AKBIR";
	public String ISLEM_YASAGI_GIRIS_KIYMET_DONUSUM_CIKIS_TALIMATI = "IYGRC";
	public String ISLEM_YASAGI_GIRIS_KIYMET_DONUSUM_GIRIS_TALIMATI = "IYGRG";
	public String ISLEM_YASAGI_KALDIRMA_KIYMET_DONUSUM_CIKIS_TALIMATI = "IYKRC";
	public String ISLEM_YASAGI_KALDIRMA_KIYMET_DONUSUM_GIRIS_TALIMATI = "IYKRG";
	public String SATIS_KISITI_GIRIS_KIYMET_DONUSUM_GIRIS_TALIMATI = "SKGRG";
	public String SATIS_KISITI_GIRIS_KIYMET_DONUSUM_CIKIS_TALIMATI = "SKGRC";
	public String HALKA_ARZ_DIGER_SATIS_KISITI_GIRIS_KIYMET_DONUSUM_GIRIS_TALIMATI = "HDGRG";
	public String HALKA_ARZ_DIGER_SATIS_KISITI_GIRIS_KIYMET_DONUSUM_CIKIS_TALIMATI = "HDGRC";
	public String HALKA_ARZ_DIGER_SATIS_KISITI_KALDIRMA_KIYMET_DONUSUM_GIRIS_TALIMATI = "HDKRG";
	public String HALKA_ARZ_DIGER_SATIS_KISITI_KALDIRMA_KIYMET_DONUSUM_CIKIS_TALIMATI = "HDKRC";
	public String SATIS_KISITI_KALDIRMA_KIYMET_DONUSUM_CIKIS_TALIMATI = "SKKRC";
	public String SATIS_KISITI_KALDIRMA_KIYMET_DONUSUM_GIRIS_TALIMATI = "SKKRG";
	public String ITFA_KIYMET_AKTARIM_TALIMATI = "ITAKT";
	public String TEMETTU_ERKEN_TAHSIL_PERIYODIK_DONUSUM_CIKIS_TALIMATI = "TETPC";
	public String TEMETTU_ERKEN_TAHSIL_PERIYODIK_DONUSUM_GIRIS_TALIMATI = "TETPG";
	public String TEMETTU_ERKEN_TAHSIL_DONUSUM_IPTAL_CIKIS_TALIMATI = "TETIC";
	public String TEMETTU_ERKEN_TAHSIL_DONUSUM_IPTAL_GIRIS_TALIMATI = "TETIG";
	public String TEMETTU_ERKEN_TAHSIL_GIRIS_ISLEMI_CIKIS_TALIMATI = "TETDC";
	public String TEMETTU_ERKEN_TAHSIL_GIRIS_ISLEMI_GIRIS_TALIMATI = "TETDG";
	public String ANLIK_ERKEN_ITFA_BLOKAJ_TALIMATI = "EITBL";
	public String ANLIK_ERKEN_ITFA_BLOKAJ_CIKIS_TALIMATI = "EITBC";
	public String STRIPLI_KIYMET_AYRISTIRMA_GIRIS_TALIMATI = "STAYG";
	public String STRIPLI_KIYMET_AYRISTIRMA_CIKIS_TALIMATI = "STAYC";
	public String STRIPLI_KIYMET_BIRLESTIRME_GIRIS__TALIMATI = "STBIG";
	public String STRIPLI_KIYMET_BIRLESTIRME_CIKIS__TALIMATI = "STBIC";
	public String TEFASP_ARACI_KURUM_FON_BLOKAJINA_ALMA_TALIMATI = "FSBLK";
	public String TEFASP_ARACI_KURUM_FON_BLOKAJINDAN_CIKIS_TALIMATI = "FSBLC";
	public String TEFASP_KURUCU_FON_BLOKAJINA_ALMA_TALIMATI = "FABLK";
	public String TEFASP_KURUCU_FON_BLOKAJINDAN_CIKIS_TALIMATI = "FABLC";
	public String TEFASP_FON_ALIS = "FATRN";
	public String TEFASP_FON_SATIS = "FSTRN";
	public String TEFASP_FON_ALIS_OP = "FAOPT";
	public String TEFASP_FON_SATIS_OP = "FSOPT";	

	public String BRUT_TAKAS_AMACLI_VIRMAN_BLOKAJ_IPTALI = "BTSAI";
	public String BRUT_TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI = "BTSAC";
	public String BRUT_TAKAS_ALACAK_DAGITIMI = "TALBD";
	public String BRUT_ARACI_KURUM_TAKASBANK_BORCLU = "TBBRK";
	public String BRUT_YATIRIMCI_ALACAK_AKTARIM_TALIMATI = "BTALC";
	public String BRUT_AK_ISLEMCI_SAKLAMACI_ALACAKLI = "IHTBA";
	public String BRUT_AK_SAKLAMACI_HESABI_TAKAS_HAVUZUNA_BORCLU = "IHTBB";
	public String BRUT_SAKLAMACI_KURUM_ALACAKLI = "SKABA";
	public String BRUT_SAKLAMACI_KURUM_ARACI_KURUMA_BORCLU = "SKABB";
	public String BRUT_TAKAS_AMACLI_VIRMAN_BLOKAJ_TALIMATI = "BTSAB";
	public String OPSIYON_TAKAS_AMACLI_VIRMAN_BLOKAJ_TALIMATI = "OPSAB";
	public String OPSIYON_YATIRIMCI_ALACAK_AKTARIM_TALIMATI = "OPALC";
	public String OPSIYON_ARACI_KURUM_TAKASBANK_BORCLU = "TOBRK";
	public String OPSIYON_TAKAS_AMACLI_VIRMAN_BLOKAJ_IPTALI = "OPSAI";
	public String OPSIYON_TAKAS_ALACAK_DAGITIMI = "TALOD";
	public String HALKA_ARZ_BONUS_TALIMATI = "BONUS";
	public String TRANSFER_TO_BRUT_TALIMATI = "SRBRA";
	public String TRANSFER_TO_NET_TALIMATI = "BRSRA";
	public String ITFASI_YAPILAN_FON_CIKIS_TALIMATI = "ITFFC";
	public String REPO_TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI = "RPSAC";
	public String REPO_YATIRIMCI_ALACAK_AKTARIM_TALIMATI = "RPALC";
	public String REPO_ARACI_KURUM_TAKASBANK_BORCLU = "TRBRK";
	public String REPO_ARACI_KURUM_MAHSUP_BORC_KAPATMA = "TMBRK";
	public String MAHSUP_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI = "MHSAC";
	public String MAHSUP_ALACAK_AKTARIM_TALIMATI = "MHALC";
	public String MAHSUP_BORC_KAPAMA_TALIMATI = "MHBHR";
	public String MAHSUP_AKTARIM_TALIMATI = "MHAKT";
	public String HISSE_TERCIHLI_REPO_ALACAK_AKTARIMI = "RPALC";
	public String MKTR_TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI = "MRSAC";
	public String MKTR_YATIRIMCI_ALACAK_AKTARIM_TALIMATI = "MRALC";
	public String SKP_TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI = "TPSAC";
	public String SKP_YATIRIMCI_ALACAK_AKTARIM_TALIMATI = "TPALC";
	public String SKO_TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI = "TKSAC";
	public String SKO_YATIRIMCI_ALACAK_AKTARIM_TALIMATI = "TKALC";

	public String DIBS_TRANSFER_GELEN_IADE_TALIMATI = "DBTGI";
	public String DIBS_TRANSFER_GELEN_DEPO_DEVIR_TALIMATI_GIRIS = "DBTRG";

	public String DIBS_TRANSFER_GIDEN_DEPO_DEVIR_TALIMATI = "DBTRC";
	public String DIBS_TRANSFER_GIDEN_DEPO_DEVIR_IPTAL_TALIMATI = "DBTRI";
	public String DIBS_DEPO_CIKIS_TALIMATI = "DBDEC";
	public String DIBS_DEPO_GIRIS_TALIMATI = "DBDEG";

	public String EMKT_DOGURADAN_KIYMET_BORCLANDIRMA = "EDKBB";
	public String SARTLI_VIRMAN_ESLESTIRME_BLOKAJ_TALIMATI = "ESBLK";
	public String EMKT_SARTLI_VIRMAN_BLOKAJ_IPTAL = "ESBIP";
	public String OZEL_SEKTOR_ALACAK_DAGITIM_TALIMATI = "OSBAD";
	public String OZEL_SEKTOR_TAKAS_ALACAK_DAGITIM_TALIMATI = "OSBTD";
	public String OZEL_SEKTOR_BORC_IADE_TALIMATI = "OSBBI";
	public String OZEL_SEKTOR_GERI_DONUS_TALIMATI = "OSBRD";
	public String OZEL_SEKTOR_REPO_TALIMATI = "OSBRP";
	public String OZEL_SEKTOR_BORC_KAPAMA_TALIMATI = "OSBBK";
	public String OZEL_SEKTOR_BORC_KAPAMA_TALIMATI_OTHNC = "OSBTK";
	public String OZEL_SEKTOR_HISSE_TERCIHLI_REPO_TALIMATI = "OSBHR";
	public String GENERAL_PARAM_DEPOT_CODE_FOR_TVS = "DEPOT_CODE_FOR_TVS";
	public String GENERAL_PARAM_DEPOT_CODE_FOR_BANKS = "DEPOT_CODE_FOR_BANKS";
	public String SUKUK_PAY_ALACAK_DAGITIM_TALIMATI = "TTPAD";
	public String SUKUK_OZEL_SEKTOR_ALACAK_DAGITIM_TALIMATI = "TTOAD";
	public String SUKUK_PAY_ALACAK_DAGITIM_TALIMATI_XTK = "TTXAD";
	public String SUKUK_PAY_ALACAK_DAGITIM_TALIMATI_NCCP = "TTPND";
	public String SUKUK_OZEL_SEKTOR_ALACAK_DAGITIM_TALIMATI_NCCP = "TTOND";
	public String SUKUK_BORC_KAPAMA_TALIMATI = "TTPBK";
	public String SUKUK_OZEL_SEKTOR_BORC_KAPAMA_TALIMATI = "TTOBK";
	public String GENERAL_PARAM_GET_SIGNATURE_PRIVATE_KEY = "SIGNATURE_PRIVATE_KEY";


	// ELUS Talimatları
	public String IHRAC_TRASFER_HAVUZ_GIRIS_TALIMATI = "USIHG";
	public String IHRAC_TRASFER_HAVUZ_CIKIS_TALIMATI = "USIHC";
	public String ELUS_BLOKAJ_GIRIS_TALIMATI = "USBLG";
	public String ELUS_BLOKAJ_COZME_TALIMATI = "USBLC";
	public String ELUS_TICARET_BORSASI_BLOKAJ_TALIMATI = "TBBLK";
	public String ELUS_SARTLI_PIYASA_BLOKAJ_TALIMATI = "SBBLK";
	public String ELUS_SARTLI_PIYASA_BLOKAJ_IPTAL_TALIMATI = "SBBLI";
	public String ELUS_TURIB_BLOKAJ_TALIMATI = "UBBLK";
	public String ELUS_TURIB_BLOKAJ_SPOT_TALIMATI = "UPSAB";
	public String ELUS_TURIB_BLOKAJ_TEV_TALIMATI = "UPTAB";
	public String ELUS_TURIB_BLOKAJ_IPTAL_TALIMATI = "UBBLI";
	public String ELUS_TURIB_BLOKAJ_SPOT_IPTAL_TALIMATI = "UPSAI";
	public String ELUS_TURIB_BLOKAJ_TEV_IPTAL_TALIMATI = "UPTAI";	
	public String ELUS_IPTAL_HAVUZ_GIRIS_TALIMATI = "USIPG";
	public String ELUS_IPTAL_HAVUZ_CIKIS_TALIMATI = "USIPC";
	public String ELUS_ALIS_SATIS_TALIMATI = "USALS";
	public String ELUS_TURIB_BORC_KAPAMA_TALIMATI = "TUBCK";
	public String ELUS_TURIB_ALACAK_DAGITIM_TALIMATI = "TUALD";
	public String LRAKT = "LRAKT";
	public String LRCIK = "LRCIK";
	public String ELUS_TURIB_VIRMAN_BLOKAJ_COZME_TALIMATI     = "UPSAC";
	public String ELUS_TURIB_YATIRIMCI_ALACAK_AKTARIM_TALIMAT = "UPALC";
	public String ELUS_TURIB_ORGANIZE_PIYASA_BLOKAJ_TALIMATI  = "TUBLK";
	public String ELUS_TURIB_ORGANIZE_PIYASA_IPTAL_TALIMATI   = "TUBLI";
	public String PARALEL_ALT_HESAP_BAKIYE_AKTARIM_TALIMATI   = "PRTRN";
	public String DEPO_GUN_AZALTIM_TALIMATI          		  = "DGAPI";
	public String TURIB_BLOKAJ_IPTAL_TALIMAT                  = "UPBLI";	
	public String TURIB_BIREBIR_PIYASA_BLOKAJ_IPTAL_TALIMAT   = "SPBLI";
	public String EMKT_SARTLI_VIRMAN_BLOKAJ_TALIMATI = "ESBLK";
	public String EMKT_SARTLI_VIRMAN = "ESTRN";
	public String SEQ_EMKT_GIDEN = "SEQ_EMKT_GIDEN";

	//DS14 Darphane Sertifikaları Fiziki Teslim Talep İptal İşlemi 
	public String DSMKI = "DSMKI";
	
	// Hisse Repo Talimatları
	public String OSBA_HISSE_TERCIHLI_REPO_DONUS_TALIMATI = "OSBHD";
	public String OSBA_HISSE_TERCIHLI_REPO_BORC_IADE_TALIMATI = "OSBHI";
	public String OSBA_HISSE_TERCIHLI_REPO_DONUS_NCCP_TALIMATI = "PRNAD";
	public String SUKUK_PAY_BORC_IADE_TALIMATI = "TTPIA";
	public String SUKUK_OZEL_SEKTOR_BORC_IADE_TALIMATI = "TTOIA";


	// FOP Talimatları
	public String FOP_TRANSFER_TALIMATI = "FOPTR";
	public static final String FOP_FPCIK_TALIMAT_KODU = "FPCIK";
	public static final String FOP_FOPGR_TALIMAT_KODU = "FOPGR";
	public static final String FOP_FOPCK_TALIMAT_KODU = "FOPCK";

	// Bistech Talimatları

	public static final String TBCCB_TALIMATI = "TBCCB";
	public static final String TBTOB_TALIMATI = "TBTOB";
	public static final String TBFOB_TALIMATI = "TBFOB";

	// Gayrimenkul sertifikaları talimat kodları
	public static final String GSCBC_TALIMATI = "GSCBC";

	// FOP types
	public String FOP_TYPE_CANCEL = "C";
	public String FOP_TYPE_REJECTED = "R";
	public String FOP_TYPE_MATCH = "M";
	public String FOP_TYPE_UNMATCH = "U";
	public String FOP_TYPE_WAITING = "W";
	public String FOP_TYPE_COMPLATED = "G";
	public String FOP_TYPE_OK = "O";
	public String FOP_TYPE_X = "X";
	public String FOP_TYPE_IPTAL_YMSK = "Y";
	public String FOP_TYPE_TCMB_WAITING = "B";
	public String FOP_TYPE_SUSPEND = "S";
	public String FOP_MSG_TYPE_SELLER = "S";
	public String FOP_MSG_TYPE_BUYER = "B";
	public String FOP_MSG_TYPE_PENDING = "PE";
	public String FOP_MSG_TYPE_M = "M";

	// Talimat durumları
	public String ON_GIRIS = "GO";
	public String ILK_GIRIS = "GI";
	public String KALAN_IPTAL = "IK";
	public String TUMU_IPTAL = "IT";
	public String GERCEKLESTI = "OK";
	public String BEKLEYEN = "BK";
	public String ANLIK = "AN";
	public String ANLIK_BAKIYE_KADAR = "GK";
	public String BAKIYE_HAZIR = "BH";
	public String BAKIYE_BEKLEYEN = "BB";
	public String TALIMAT_PASIF = "TP";
	public String TALIMAT_BLOKE = "TB";
	public String SARTLI_BLOKE = "SB"; // Sartli Virman Bloke
	public String SARTLI_TAKAS = "ST"; // Sartli Virmna Takas
	public String IPTAL_BEKLEYEN = "IB"; // Sartli Virman Sözleşme iptal
	public String IF_OPSTAT_IFLAS = "IF";// iflas nedeniyle kalani iptal edilen
											// talimat

	public String INST_NOT_PIECED = "N";
	//
	public String EVET = "Y";
	public String HAYIR = "N";
	public String GECICI_IPTAL = "X";
	public String EVET_TEXT = "EVET";
	public String HAYIR_TEXT = "HAYIR";
	public String VAR = "Var";
	public String YOK = "Yok";
	public String CCP = "CCP";
	public String NCCP = "NCCP";
	
	public String MAKE_OPERATION = "P";

	// Alt hesap türleri
	public String SERBEST = "SERB";
	public String SERBEST_DESCRIPTION = "Serbest";
	public String TAV = "TAVB";
	public String SARTLI_VIRMAN_BLOKAJ = "SBLK";
	public String YATIRIMCI_BLOKAJ = "YBLK";
	public String REHIN_VERILEN_KIYMETLER = "RHNV";
	public String REHIN_ALINAN_KIYMETLER = "RHNA";
	public String TRANSFER_EDILECEK_KIYMETLER = "TEKA";
	public String ODUNC_HISSE_SENEDI_PIYASASI_ALT_HESABI = "OPSP";
	public String ODUNC_ALICI_HISSE_SENEDI_PIYASASI_ALT_HESABI = "OPTD";
	public String HACZ = "HACZ";
	public String OTO_TRANSFER = "Y";
	public String HAPIS_HESABI = "HAPS";
	public String TICARET_BORSASI_BLOKAJ_ALT_HESABI = "TBBL";
	public String VATANDASLIK_BLOKAJ_ALT_HESABI = "VTBL";
	public String OPPOSE_ALT_HESABI = "OPOZ";
	public String SERBEST_TEMERRUT_ALT_HESABI = "TEMS";
	public String BORSA_YATIRIM_FONLARI_ALT_HESABI = "FBLK";
	public String FBLK = "FBLK";
	public String ITFA_BLOKAJ = "ITBK";
	public String TEFASP_ISLEM_BLOKAJ = "PBLK";
	public String BRUT = "BRUT";
	public String ELUS_BLOKE_ALT_HESABI = "USBL";
	public String MAHSUP_BLOKE_ALT_HESABI = "MBLK";
	public String FOP_ALT_HESABI = "FPBL";
	public String ESBL_SUBACCOUNT = "ESBL";
	public String TICARET_BORSASI_BLOKAJ = "TBBL";
	public String TURIB_BLOKAJ = "ELTB";
	public String TURIB_TEV_BLOKAJ = "TLTB";
	public String HESAP_NO_OTH = "OTH";
	public String HESAP_NO_OTHNC = "OTHNC";
	public String HESAP_NO_OSTH = "OSTH";
	public String HESAP_NO_OSTHNC = "OSTHNC";
	public String HESAP_NO_TRBLH = "TRBLH";
	public String UPAK_BLOKAJ = "UPBL";
	public String SARTLI_PIYASA_BLOKAJ = "SPBL";
	public String DARPHANE_DSBL = "DSBL";
	public String DEPO_GUN_AZALTIM_BILDIRIMI = "DGAB";
	public String REPO_PAY_BLOKAJ_ALT_HESABI = "RPBL";
	public String REPO_TAKAS_BLOKE_ALT_HESAP = "MRBL";
	public String SKP_TAKAS_BLOKE_ALT_HESAP = "TPBL";
	public String SKO_TAKAS_BLOKE_ALT_HESAP = "TKBL";

	// Mesaj işlevi
	public String GIRIS = "G";

	public String IPTAL = "I";
	public String ONAY = "ON";
	public String CIKIS = "C";

	// Kullanıcı Tipi
	public String MKK_KULLANICISI = "1";
	public String TCMB_KULLANICISI = "2";
	public String KAMU_KULLANICISI = "3";
	public String TAKASBANK = "4";
	public String ARACI_KURULUS_ANA_YETKILISI = "5";
	public String ARACI_KURULUS_KULLANICISI = "6";
	public String IHRACCI_ANA_YETKILISI = "7";
	public String IHRACCI_KULLANICISI = "8";
	public String EKK_LD_ANA_KULLANICISI = "E";
	public String EKK_YS_ANA_KULLANICISI = "F";
	public String EKK_UP_ANA_KULLANICISI = "U";
	public String EKK_DIGER_ANA_KULLANICISI = "G";
	public String EKKLD_KULLANICISI = "L";
	public String EKKYS_KULLANICISI = "Y";
	public String EKKUP_KULLANICISI = "P";
	public String EKK_KULLANICISI_DIGER = "D";
	public String SISTEM_KULLANICISI = "X";
	public String ONLINE_RAPOR_KULLANICISI = "O";
	public String TURIB_KULLANICISI = "T";

	public String IVR_KULLANICISI = "I";
	public String WEB_KULLANICISI = "W";
	public String SMS_KULLANICISI = "S";
	public String OI_KULLANICISI = "O";

	public String SIRKET_YETKILISI = "1";
	public String SUNUCU_SERTIFIKASI = "5";

	// Sistemde WEB ve BATCH işlemleri için kullanılacak kullanıcı isimleri
	public String MKK_BATCH_USER = "BATCHUSER";
	public String MKK_E_DISTRESS_USER = "MKKEHACIZ";
	public String MKK_IVR_USER = "IVRUSER";
	public String EMKT_USER = "EMKTUSER";
	public String SWIFT_USER = "SWIFTUSER";
	public String EYATUSER = "EYATUSER";

	// Record Status (Veri tabanı kayıt durumu; normal kayıt = A, iptal kayıt =
	// D)
	public String STATUS_ACTIVE = "A";
	public String STATUS_DELETED = "D";
	public String STATUS_T = "T";
	public String STATUS_F = "F";

	public String ACTIVE = "A";
	public String PASSIVE = "P";
	public String TIME_RESTRICTED = "R";
	public String STARTED = "S";
	public String WORKING = "W";
	public String STOPPED = "C";

	// TRANSFERLER İLE İLGİLİ SABİT OLARAK KULLANDIĞIM DEĞERLER

	// TRANSFERLER İLE İLGİLİ SABİT OLARAK KULLANDIĞIM DEĞERLER

	// KUO, KARMA yada DOGRUDAN kabul edilmemiş
	public String TRANSFER_NOT_ACCEPTED = "N";
	
	// KUO, KARMA yada DOGRUDAN kabul edilmiş
	public String TRANSFER_ACCEPTED = "Y";

	// Karşı Üye Onaylı transferi kabul eden üyeler
	public String COUNTER_PARTY_APPROVED_TRANSFER_ACCEPTANCE = "Y";

	// Karşı Üye Girişli transferi kabul eden üyeler
	public String COUNTER_PARTY_ENTERED_TRANSFER_ACCEPTANCE = "Y";

	// Doğrudan transfer kabul yöntemleri
	// Doğrudan transferde yanlızca hesap isteyenler
	public String DIRECT_TRANSFER_ACCEPTANCE_METHOD_ONLY_ACCOUNT_NO_ENOUGH = "1";

	public String DIRECT_TRANSFER_ACCEPTANCE_METHOD_ACCOUNT_AND_NAME_REQUIRED = "2";

	// Doğrudan transferi kabul eden üyeler
	public String DIRECT_TRANSFER_ACCEPTANCE = "Y";

	// Karşı Üye Onaylı transfer kabul yöntemleri
	public String COUNTER_PARTY_APPROVED_TRANSFER_ACCEPTANCE_ONLY_ACCOUNT_ENOUGH = "1";

	public String COUNTER_PARTY_APPROVED_TRANSFER_ACCEPTANCE_ACCOUNT_AND_NAME_REQUIRED = "2";

	// Karma transferi kabul eden üyeler
	public String MIX_TRANSFER_ACCEPTANCE = "Y";

	// Yatırımcı ad soyad görünmesin
	public String INV_NOT_VISIBLE = "N";

	// Üye işlem durumu

	// Üye işlem durumu normal
	public String mbrProcessStatus_Normal = "N";

	// Üye işlem durumu yasaklı
	public String mbrProcessStatus_Banned = "Y";

	// // Transfer statülerini gösterir
	// public String transfer_enter_statue= "1");

	// Karma transferi kabul eden üyeler
	public String mixTransApp = "Y";
	
	public String mixTransNotApp = "N";

	// Müşterim görüntülensin mi ?
	public String transferPolicyInvestorVisible = "Y";

	// // Transfer tipleri
	public String TRANSFER_TYPE_DIRECT = "1";
	public String TRANSFER_TYPE_COUNTER_PARTY_APPROVED = "2";
	public String TRANSFER_TYPE_MIX = "4";

	// Transfer nedenleri
	public String TRANSFER_REASON_DEVIR = "1";
	public String TRANSFER_REASON_HIBE = "2";
	public String TRANSFER_REASON_HALKA_ARZ = "4";
	public String TRANSFER_REASON_OUT_OF_STOCK_EXCHANGE_TRADE = "5";
	public String TRANSFER_REASON_TAV = "3";
	public String TRANSFER_REASON_MIRAS = "6";
	public String TRANSFER_REASON_ODUNC = "7";
	public String TRANSFER_REASON_TEMINAT = "9";
	public String TRANSFER_REASON_TEMINAT_IADE = "10";
	public String TRANSFER_REASON_MEVZUAT = "11";
	public String TRANSFER_REASON_ODUNC_IADESI = "12";
	// 13 değeri TransferConstant içerisinde -> public static final String TRANSFER_REASON_CODE_TTP = "13";
	public String TRANSFER_REASON_PAY_REPO_BLOKAJ = "14";
	public String TRANSFER_REASON_PAY_REPO_BLOKAJ_COZME = "15";
	public String TRANSFER_REASON_MENKUL_KIYMET_TERCIHLI_PAY_REPO_BLOKAJ_ALMA = "16";
	public String TRANSFER_REASON_SKP_BLOKAJ_ALMA = "20";
	public String TRANSFER_REASON_SKO_BLOKAJ_ALMA = "21";
	public String TRANSFER_REASON_SKP_BLOKAJ_COZME = "22";
	public String TRANSFER_REASON_SKO_BLOKAJ_COZME = "23";

	// Transfer blokaj kodları
	public String TRANSFER_BLOCKAGE_CODE_ONLY_VALOR_DATE = "2";

	// Transfer parçalı blokaj kodları
	public String TRANSFER_IS_PARTIAL_BLOCKAGE = "Y";
	public String TRANSFER_IS_NOT_PARTIAL_BLOCKAGE = "N";

	// Parçalı transfer kodları
	public String TRANSFER_IS_PARTIAL_TRANSFER = "Y";
	public String TRANSFER_IS_NOT_PARTIAL_TRANSFER = "N";

	// Parçalı transfer kodları
	public String TRANSFER_IS_GUARANTEED = "Y";
	public String TRANSFER_IS_NOT_GUARANTEED = "N";

	// Anlık transfer kodları
	public String TRANSFER_IS_IMMEDIATE = "Y";
	public String TRANSFER_IS_NOT_IMMEDIATE = "N";

	// Transfer statüler

	// ORDER_TYPE
	// ilk giriş mesajı
	public String ORDER_TYPE_NEW_ENTER = "N";

	// iptal mesajı
	public String ORDER_TYPE_CANCEL = "C";

	// ORDER IS PARTIAL COMPLETED
	public String ORDER_IS_PARTIAL_COMPLETED = "Y";
	public String ORDER_IS_NOT_PARTIAL_COMPLETED = "N";

	// ilk onaydan sonraki giriş aşaması
	public String ORDER_STATUE_ENTER = "GR";
	
	public String ORDER_INDEX_1 = "1";
	
	public String EIH = "EIH";

	public String ILK_ONAY = "IO";

	// ilk giriş aşaması
	public String ORDER_STATUE_FIRST_ENTER = "IG";

	// ilk giriş sonrasında düzeltmeye dönmesi
	public String ORDER_STATUE_SEND_TO_UPDATE_WHEN_CONFIRMATION = "DZ";

	// ilk giriş sonrasında onay verilmesi
	public String ORDER_STATUE_CONFIRM = "ON";
	// ilk giriş sonrasında düzeltmeye dönen kaydın update edilmesi

	public String ORDER_STATUE_CANCEL = "IP";

	// kısmi iptal
	public String ORDER_STATUE_PARTIAL_CANCEL = "P";

	// ilk onay verilmesi
	public String ORDER_STATUE_FIRST_ACCEPT = "KG";
	public String ORDER_STATUE_SGK_FIRST_ACCEPT = "SG";

	// ilk red verilmesi
	public String ORDER_STATUE_FIRST_REFUSE = "RG";
	// red onay
	public String ORDER_STATUE_REFUSE_CONFIRM = "RD";
	// kabul onay
	public String ORDER_STATUE_COMPLETED = "KO";
	// kabul iptal
	public String ORDER_STATUE_COMPLETED_CANCEL = "KI";
	// kabul onay
	public String ORDER_STATUE_ACCEPT_COMPLETED = "OK";

	public String ORDER_STATUE_SEND_TO_UPDATE_WHEN_ACCEPT_OR_REFUSE = "DO";

	// kabul red
	public String ORDER_STATUE_REFUSE = "RO";

	// Ihraccı Onay
	public String ORDER_STATUE_ISSUER_CONFIRM = "IO";
	// Ihraccı Iptal
	public String ORDER_STATUE_ISSUER_REJECT = "IR";
	// Ihraccı onay aşamasında Yatırımcı Kurumun İptal etmesi
	public String ORDER_STATUE_BROKERAGE_CANCEL = "YI";

	// KUG hesapları girildikten gideceği statü
	public String ORDER_STATUE_COUNTER_PARTY_ACC_ENTERY_COMPLETED = "KU";

	// Üye hizmetleri
	public String mbrService_YabanciSaklama = "Y";

	public String mbrClass_Ihrac = "IH";
	public String MBR_CLASS_ARACI_KURUM = "AK";
	public String MBR_CLASS_EKK = "EK";

	public int pageSize = 20;

	// Üye statüleri (MEMBER_STATUSES
	public String MEMBER_STATUS_ACTIVE = "21"; // Aktif
	public String MEMBER_STATUS_CLOSED = "22"; // Kapalı
	public String MEMBER_STATUS_TEMP_CLOSED = "23"; // Geçici Kapalı
	public String MEMBER_STATUS_END_MEMBERSHIP = "10"; // Uyeligi Sona Ermis
	public String MEMBER_STATUS_CLOSED_OTHER = "24";
	public String MEMBER_STATUS_CANCELED = "25";// Uyelik iptali
	public String MEMBER_STATUS_NOT_MEMBER = "15";// Üye Değil MKS erişimi var

	public String MEMBER_OPSTAT_CLOSED = "M"; // Kapalı

	
	public String GROUP_CODE_I = "I";
	public String GROUP_CODE_E = "E";
	public String GROUP_CODE_Y = "Y";
	public String GROUP_CODE_MZ = "MZ";
	
	// XMarket
	public String HISSE_SENEDI_PIYASASI = "HS";
	public String TAHVIL_BONO_PIYASASI = "TB";
	public String NAKIT_PIYASASI = "NP";
	public String OPSIYON_PIYASASI = "VP";
	public String ELUS_PIYASASI = "UR";

	// GEDAV işlem durum sabitleri

	// YATIRIM FONU durum sabitleri

	public String MF_ENTER = "GR";
	public String MF_ACCEPT = "KO";
	public String MF_UPDATE = "DZ";
	public String MF_CANCEL = "IP";
	public String MF_FIRST_ACCEPT = "KG";
	public String MF_FIRST_REFUSE = "RG";
	public String MF_REFUSE = "RO";

	public String MF_APPROVE = "ON";
	public String MF_DUZELT = "DG";
	public String MF_APPROVE_COMP_CANCEL = "IG";

	public String MF_SHARE_INCREASE = "I";
	public String MF_SHARE_DECREASE = "D";

	public String BP_ENTER = "GR";
	public String BP_APPROVE = "ON";
	public String BP_LAPPROVE = "OK";
	public String BP_CANCEL = "IP";
	public String BP_ACCEPT = "KO";
	public String BP_YTM_ACCEPT = "KY";
	public String BP_REFUSE = "RO";
	public String BP_KAP = "KP";
	public String BP_CANCEL_REQUEST = "IG";// iptal giriş
	public String BP_CANCEL_REQUEST_APPROVE = "IO";
	public String BP_FIRST_ACCEPT = "KG";
	public String BP_FIRST_REFUSE = "RG";
	public String BP_NEW_REQUEST = "IG";// ilk giriş
	public String BP_CORRECTED = "DZ";
	public String BP_PERIODIC_CANCEL = "PI";
	public String BP_YTM_DESTRUCTION = "YI"; // İmha

	// Sartli virman Kaynak sabitleri
	public String DVP_SOURCE_MKK = "M";
	public String DVP_SOURCE_TAKASBANK = "T";

	public String DVP_SOURCE_SWIFT = "S";

	// Sartli virman Operation Status
	public String DVP_OPSTAT_GIRIS = "GR";

	public String DVP_OPSTAT_KABULONAY = "KO";
	public String DVP_OPSTAT_SILINDI = "SL";
	public String DVP_OPSTAT_GERCEKLESTI = "OK";
	public String DVP_DUECASH_OP_STAT_GIRIS = "1";
	public String DVP_DUECASH_OP_STAT_CIKIS = "2";

	// Sartli Virman Neden sabitler
	public String QUALIFY_INVS_GIRIS = "GR";
	public String QUALIFY_INVS_SILME_GIRIS = "SG";
	public String QUALIFY_INVS_GIRIS_ONAY = "ON";
	public String QUALIFY_INVS_SILME_ONAY = "SL";
	public String QUALIFY_INVS_IPTAL = "IP";

	// Nitelikli Yatirimci Statu kodu sabitleri
	public String DVP_REASON_SOZLESME_IPTAL = "SC";
	public String DVP_REASON_SOZLESME_GERCEKLESTIRME = "SG";
	public String DVP_REASON_BORC_KAPATMA_IADE = "SI";
	public String DVP_REASON_BORC_KAPATMA = "SB";

	// Hak kullanim
	public String RU_OPCODE_BEDELLI = "01";
	public String RU_OPCODE_BEDELSIZ = "02";
	public String RU_OPCODE_TEMETTU = "03";
	public String RU_OPCODE_AZALTIM = "05";
	public String RU_OPCODE_BEDELLI_TEMERRUT_BORC = "06";
	public String RU_OPCODE_BEDELLI_TEMERRUT_ALACAK = "07";
	public String RU_OPCODE_BEDELSIZ_TEMERRUT_BORC = "08";
	public String RU_OPCODE_BEDELSIZ_TEMERRUT_ALACAK = "09";
	public String RU_OPCODE_SERMAYE_AZALTIM_TEMERRUT_BORC = "10";
	public String RU_OPCODE_SERMAYE_AZALTIM_TEMERRUT_ALACAK = "11";
	public String RU_OPCODE_TEMETTU_MAHSUP = "12";
	public String RU_OPCODE_TEMETTU_BRUT = "15";
	public String RU_OPCODE_TEMETTU_NET = "16";
	public String RU_OPCODE_TEMETTU_FARK = "17";
	public String RU_OPCODE_ORTAKLIKTAN_CIKARMA_NET = "18";
	public String RU_OPCODE_ORTAKLIKTAN_CIKARMA_AZALTIM = "19";
	public String RU_OPCODE_PAY_DONUSUM = "20";

	// kap constants
	public static final String SUB_EVENT_TYPE_CASH_PROFIT_SHARE = "NKP";
	public static final String SUB_EVENT_TYPE_LOT_CONVERSION = "PD";
	public static final String SUB_EVENT_TYPE_CAPITAL_DESCREASE = "SAZ";
	public static final String SUB_EVENT_TYPE_CAPITAL_INCREASE_WITH_PAID = "BDLRUC";
	public static final String SUB_EVENT_TYPE_CAPITAL_INCREASE_WITHOUT_PAID = "BDLSZ";
	public static final String SUB_EVENT_TYPE_MEET = "MEET";
	public String RU_OPCODE_BEDELLI_FOR_KAP = "RHTS";
	public String RU_OPCODE_BEDELSIZ_ICKAYNAK_FOR_KAP = "BONU";
	public String RU_OPCODE_BEDELSIZ_TEMETTU_FOR_KAP = "DVSE";
	public String RU_OPCODE_TEMETTU_FOR_KAP = "DVCA";
	public String RU_OPCODE_AZALTIM_FOR_KAP = "SPLR";
	public String BP_PAY_DONUSUM_FOR_KAP = "CONV";

	// İşlem Tipleri
	public String INPUT = "I";
	public String OUTPUT = "O";

	// XML PURPOSE KODLARI

	public String TAKASBANK_CODE = "TVS";
	public String MKK_CODE = "MKK";
	public String YKF_CODE = "YKF";
	public String KVMKS_CODE = "KVMKS";
	public String TCMB_CODE = "TCMB";
	public String BBTAH = "BBTAH";
	public String ELTB = "ELTB";

	public String BIAS_CODE = "TRBIAS";
	
	public static final String YTM_MEMBER_CODE = "YTM";
	
	public String MKK_BANK_CODE = "0806";
	public String TCMB_BANK_CODE = "0778";
	public String MKK_BANK_BRANCH_CODE = "99999";
	public String TAKASBANK_EFT_CODE = "0132";
	public String MKK_MERKEZ_SUBE_KODU = "90008";

	// Yatirim Fonu batch csv isleme durumu
	public String YF_GIRIS = "GR";
	public String YF_OK = "OK";

	// Rehin Teminat batch csv isleme durumu
	public String RT_GIRIS = "GR";
	public String RT_OK = "OK";

	// Rapor tiplerini gösteren sabit
	public String ZIP_RAPOR = "Z";
	public String EKRAN_RAPOR = "S";

	// Rapor alan başlıklarını gösteren sabit
	public String REPORT_FIELD_TITLE_IGNORE = "Y";

	// Notifikasyon Mesaj durumları
	public String NOTIF_SENT = "S";
	public String NOTIF_UNSENT = "U";
	public String NOTIF_MSG_OKEY = "O";
	public String NOTIF_MSG_PARTIAL_OKEY = "P";
	public String NOTIF_MSG_RULE_NOT_FOUND = "N";
	public String NOTIF_EXCEPTION = "E";

	// Hapis işlemleri durum sabitleri

	public String HP_ENTER = "GR"; // Hapis Giriş.
	public String HP_CANCEL = "IP"; // Hapis İptal.
	public String HP_ACCEPT = "ON"; // Hapis Giriş.
	public String HPR_ENTER = "GK"; // Hapis Kaldırma Giriş.
	public String HPR_CANCEL = "IK"; // Hapis Kaldırma İptal.
	public String HPR_ACCEPT = "OK"; // Hapis Kaldırma Onay.

	// Haciz işlemleri durum sabitleri

	public String HC_CANCEL = "IP"; // Haciz İptal.

	// Genel Kurul işlemleri sabitleri

	public String MKK_GK_SIGN = "MKK_GK22_SIGNS";

	// Gelir tanimi, hesaplama donemleri
	public String GUNLUK = "G";
	public String AYLIK = "A";
	public String UC_AYLIK = "U";
	public String YILLIK = "Y";
	public String BIR_DEFALIK = "B";

	// Kullanıcı aktif-pasif durumları
	public String USER_ACTIVE = "Y";
	public String USER_PASSIVE = "N";

	// MKK Sertifika Tipleri
	public String MKK_SISTEM_SERTIFIKA = "SİSTEM";

	// Muhabir Banka Hesap tipleri
	public String TEMETTU_HESABI = "12";
	public String BEDELLI_HESABI = "13";
	public String ITFA_KUPON_HESABI = "14";
	public String HACIZLI_ITFA_KUPON_HESABI = "15";
	public String OST_ITFA_KUPON_HESABI = "16";
	public String HACIZLI_OST_ITFA_KUPON_HESABI = "17";
	public String VARANT_ITFA_KUPON_HESABI = "19";
	public String HACIZLI_VARANT_ITFA_KUPON_HESABI = "20";

	// SV22 PURPOSE GROUP
	public String PURPOSE_TAKASBANK_REALIZE = "REALIZE_SEC_TRANSFER";
	public String PURPOSE_TAKASBANK_REALIZE_BB = "REALIZE_SEC_TRANSFER_BB";

	public String TAKAS_GRUP_KODU_FON = "F";
	public String TAKAS_GRUP_KODU_MAKBUZ = "MZ";
	public String TAKAS_GRUP_KODU_ESKI = "E";
	public String TAKAS_GRUP_KODU_YENI = "Y";
	public String TAKAS_GRUP_KODU_RUCHAN = "R";
	public String TAKAS_GRUP_KODU_IMTIYAZ = "I";
	public String TAKAS_GRUP_KODU_ELUS = "US";
	public String TAKAS_GRUP_KODU_OST = "O1";
	public String TAKAS_GRUP_KODU_BONO = "BN";
	public String TAKAS_GRUP_KODU_GMS = "G";
	public String TAKAS_GRUP_KODU_BYF = "BF";
	public String TAKAS_GRUP_KODU_VK = "VK";

	// OSTDesc borsa işlem sırası kodları
	public String OST_BORSA_ISLEM_SIRASI_ACIK = "A";
	public String OST_BORSA_ISLEM_SIRASI_KAPALI = "K";

	// Kıymet Durum Kodları
	public String OPPOSE_DURUM = "O";
	public String NORMAL_DURUM = "N";
	public String IPTAL_DURUM = "X";
	public String UYARI_DURUM = "U";

	public String ENCODING_UTF8 = "UTF-8";
	public String ENCODING_ISO_8859_9 = "ISO-8859-9";
	public String ENCODING_ISO_8859_1 = "ISO-8859-1";

	public String REMOTE_CALL_LOG_XML_NODE = "//remoteCall/inputs";
	public String REMOTE_CALL_SERVICE_ATTRIBUTE = "service";
	public String REMOTE_CALL_LOG_XML_ATTRIBUTE = "@n";

	public String REMOTE_CALL_LOG_XML_PARAMETER = "LOG_MESSAGE_PURPOSE";

	public String ACK_INFO_FALSE = "F";

	public int MAX_ORDER_NO_LENGTH = 17;

	public int REPORT_DELETE_DAY_COUNT = 1;

	public String STAT_HAYIR = "H";
	public String STAT_EVET = "E";
	public String STAT_SEND_SMS = "M";
	public String STAT_SEND_EMAIL = "T";
	public String STAT_BULUNAMADI = "B";
	public String STAT_F = "F";
	public String STAT_X = "X";
	public String STAT_ERROR = "E";
	public String MOBIL_YOK = "MobilYok";
	public String EMAIL_YOK = "EmailYok";
	
	
	// SMS ve EMAIL Gönderim category
	public String CATEGORY_SIFBASE="SIFBASE";
	public String CATEGORY_SIFBAS="SIFBAS";
	public String CATEGORY_MKK_TANITIM = "MKK_TANITIM";
	
	// SMS ve EMAIL Gönderim PERIOD
	public String PERIOD_INSTANT= "INSTANT";

	public String SECURITY_CLASS_CODE_TALEP = "TLP";
	public String SECURITY_CLASS_CODE_IVR = "IVR";
	public String SECURITY_CLASS_CODE_SMS = "SMS";
	public String SECURITY_CLASS_CODE_EMAIL = "EML";
	public String SECURITY_CLASS_CODE_INV = "INV";
	public String SECURITY_CLASS_CODE_HS = "HS";
	public String SECURITY_CLASS_CODE_FON = "Fon";
	public String SECURITY_CLASS_CODE_YATIRIM_ORTAKLIGI = "O";
	public String SECURITY_CLASS_CODE_HAKLAR = "HK";
	public String SECURITY_CLASS_CODE_OPSIYONLAR = "OP";
	public String SECURITY_CLASS_CODE_VADELI_ISLEMLER = "VP";
	public String SECURITY_CLASS_CODE_DIGER = "O04";
	public String SECURITY_CLASS_CODE_BORSA_YATIRIM_FONU = "BYF";
	public String SECURITY_CLASS_CODE_DIBS = "DB";
	public String SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL = "OST";

	public String SECURITY_CLASS_CODE_VARANT = "VR";
	public String SECURITY_CLASS_CODE_VDK = "VDK";
	public String SECURITY_CLASS_CODE_EUS = "EUS";
	public String STAT_T = "T";
	public String SEC_PRICE_SOURCE_BULTEN = "2"; // default değer 1
	public String SEC_PRICE_SOURCE_TCMB = "3";
	public String SEC_PRICE_SOURCE_SCREEN = "4";
	public String SECURITY_TYPE_CODE_GMS = "GMS";
	public String SECURITY_TYPE_CODE_DDT = "DDT";
	public String SECURITY_TYPE_CODE_DHB = "DHB";
	public String SECURITY_TYPE_CODE_DKT = "DKT";
	public String SECURITY_TYPE_CODE_DOT = "DOT";
	public String SECURITY_TYPE_CODE_DOB = "DOB";
	public String SECURITY_TYPE_CODE_DOK = "DOK";
	public String SECURITY_CLASS_CODE_DBA = "DBA";

	// Rapor durumlarını gösteren sabitler
	public String DURUM_ZIP_SILINDI = "D";
	public String DURUM_ZIP_KUYRUKTA = "Q";
	public String DURUM_ZIP_CALISIYOR = "W";
	public String DURUM_ZIP_TAMAMLANDI = "O";
	public String DURUM_ZIP_BOS = "N";
	public String DURUM_ZIP_HATALI = "E";
	public String DURUM_ZIP_GIRIS = "G";
	public String DURUM_ZIP_ILERI = "P";

	// Rapor durumlarını gösteren sabitlerin açıklamaları
	public String METIN_ZIP_SILINDI = "Rapor Silindi.";
	public String METIN_ZIP_KUYRUKTA = "Çalışıyor...";
	public String METIN_ZIP_CALISIYOR = "Oluşturuluyor...";
	public String METIN_ZIP_TAMAMLANDI = "Oluşturuldu.";
	public String METIN_ZIP_BOS = "Rapor Boştur.";
	public String METIN_ZIP_HATALI = "Rapor Hatalı.";
	public String METIN_ZIP_GIRIS = "Oluşturuluyor...";
	public String METIN_BASARILI = "Başarılı.";
	public String METIN_ZIP_ILERI = "İleri Tarihli.";

	public String ZIP_MESSAGE = "Raporunuz oluşturulmaktadır, durumunu Zip Raporu Ekranından takip edebilirsiniz.";

	public String POSTDATED_ZIP_MESSAGE = "Raporunuz belirttiğiniz tarihte oluşturulacaktır, durumunu Zip Raporu Ekranından takip edebilirsiniz.";

	public String SEQ_ZIP_REPORTS = "SEQ_ZIP_REPORTS";

	public String DEFAULT_CSV_MAX_ROW_COUNT = "5000";

	public int DEFAULT_ENGINE_ISIN_MIC_PACKAGE_SIZE = 500;

	public int DEFAULT_BP12_CSV_TEVDIAT_SERTIFIKA_COUNT = 5000;
	public String DEFAULT_TH80_ARRIVAL_COUNT = "5";

	public List<?> modulNames = Collections.unmodifiableList(Arrays.asList("Common", // 0
			"AccessControl", // 1
			"Account", // 2
			"MutualFund", // 3
			"Collateral", // 4
			"ReTransfer", // 5
			"Instruction", // 6
			"Notification", // 7
			"SDD", // 8
			"Test", // 9
			"Trade", // 10
			"Transfer", // 11
			"Securities", // 12
			"GeneralAssembly", // 13
			"DVP", // 14
			"ExchangeBan", // 15
			"UnknownShare", // 16
			"Usufruct", // 17
			"OHSP", // 18
			"Pon", // 19
			"RightUsing", // 20
			"Oppose", // 21
			"Distress", // 22
			"Bankrupt", // 23
			"InvBlokage", // 24
			"Cash", // 25
			"Security", // 26
			"Retention", // 27
			"Income", // 28
			"Batch", // 29
			"Web", // 30
			"ExchangeTradeFund", // 31
			"Report", // 32
			"Management", // 33
			"Sonic", // 34
			"DibsAlimSatim", // 35
			"DibsDepoDevir", // 36
			"DibsEMKT", // 37
			"DibsIhrac", // 38
			"Redemption", // 39
			"DibsMenkulKiymet", // 40
			"DibsMutabakat", // 41
			"Mevitas"// 42
	));
	// Error, Info ve Warning mailleri atılacağı zaman kullanılacak olan Modul
	// bilgisi buradan alınacaktır.

	public String MICS_XXXX = "XXXX";
	public String MICS_XIST = "XIST";
	public String MICS_ELUS = "ELUS";

	public String OP_STAT_PASIF = "P";
	public String OP_STAT_AKTIF = "A";

	public String RAPORDS = "RaporDS"; // Raporlar için kullanılan Data Source
	public String ZIPRAPORDS = "ZipRaporDS";
	public String VERADS = "VeraDS";
	public String KEPDS = "KepDS";
	public String MKKDS = "MKKDS";
	public String QuartzDS = "QuartzDS";
	public String EDistressDS = "EDistressDS";
	public String TakasbankDS = "TakasbankDS";
	public String TakasTahvilDS = "TakasbankDS";

	// Brüt Temettü Talebi kayıt durumu
	public String BRUT_TEMETTU_GIRIS = "GR";
	public String BRUT_TEMETTU_ONAY = "ON";
	public String BRUT_TEMETTU_IPTAL = "IP";

	// MKK KURUM DEVIR AKTAR FLAG Tipleri
	public String MKD_START = "S";
	public String MKD_INSERT = "I";
	public String MKD_FINISH = "F";
	public String MKD_DELETED = "D";
	public String MKD_ERROR = "E";

	public String DIBS_MKK_DEPO_KODU = "MKK_DEPOT_CODE";
	public String DIBS_DEPOT_TRANSFER_LATEST_EXECUTION_TIME = "DEPOT_TRANSFER_LATEST_EXECUTION_TIME";

	// ODEME_TURLERI
	public String TL_ODEMELI = "TL";
	public String DOVIZ_ODEMELI = "DO";
	public String DOVIZE_ENDEKSLI = "DE";

	// EXCHANGE_BANS tablosundaki OP_STAT kolonunun alabilecegi degerler
	public String BAN_OP_STAT_YASAK_GIRIS = "GR";
	public String BAN_OP_STAT_YASAK_ONAY = "ON";
	public String BAN_OP_STAT_YASAK_GIRIS_IPTAL = "IP";
	public String BAN_OP_STAT_KALDIRMA_GIRIS = "KG";
	public String BAN_OP_STAT_KALDIRMA_ONAY = "KO";
	public String BAN_OP_STAT_KALDIRMA_IPTAL = "KI";

	// ALERT_MESSAGE PRIORITY DEGERLERI
	public String ALERT_MESSAGE_PRIORITY_HIGH = "2";
	public String ALERT_MESSAGE_PRIORITY_LOW = "1";

	public String ADDRESS_EMAIL_SEPARATOR = "|";

	public String DIBS_KIYMET_NEVI_KUPON = "KPN";

	public String GMS_KIYMET_NEVI_KUPON = "KPN";

	public String REPORT_FIELD_NUMERIC_FORMAT = "Y";
	public String REPORT_FIELD_NON_NUMERIC_FORMAT = "N";
	public String REPORT_FIELD_NUMERIC_FORMAT_PREFIX = "NONFORMATTED_";
	public int REPORT_FIELD_DEFAULT_SCALE = 3;

	public String REPORT_FIELD_PLAIN_FORMAT = "Y";
	public String REPORT_FIELD_NON_PLAIN_FORMAT = "N";

	// WEB MOBILE SERVIS SABITLERI

	public String MOBILE_SERVICES_OP_STAT_YES = "E";

	// WEB ANKET SABITLERI

	// DOR_ACC_INSTRUCTIONS OP_STAT alanı degerleri

	public String DOR_ACC_INSTRUCTIONS_OP_STAT_ENTER = "GR";
	public String DOR_ACC_INSTRUCTIONS_OP_STAT_CANCEL = "IP";

	// ACC_LOG_OPERATIONS
	public String ACC_LOG_OP_IF10 = "IF10";
	public String ACC_LOG_OP_IF12 = "IF12";
	public String ACC_LOG_OP_IF14 = "IF14";
	public String ACC_LOG_OP_IF16 = "IF16";

	public String DB_TRUE = "T";
	public String DB_FALSE = "F";

	public String EBML_TRUE = "1";
	public String EBML_FALSE = "0";
	public String EBML_COMBO_BOX_KEY = "0";
	public String EBML_COMBO_BOX_VALUE = "1";

	public String VEREN = "LEND";
	public String ALAN = "BORROW";

	public String DEFAULT_BUTTONSET_COLOR = "241,240,227";

	public final String CSV_DELIMITER = ",";
	public final String CSV_DELIMITER_SEMICOLON = ";";
	public final String CSV_LINE_SEPARATOR = "\r\n";
	public final String CSV_END_OF_LINE = "\n";
	public final String LIST_SEPARATOR = "\u2022";
	public final String REPORT_DIRECTORY = "c:/temp/";
	public final String PURPOSE_REPORT_GENERATE = "MKK_COMMON_REPORT_GENERATE_PURPOSE";
	public final String PURPOSE_RP255 = "RP255";
	public final String PURPOSE_PAGE_YT14 = "YT14";
	public final String PURPOSE_PAGE_YT24 = "YT24";

	// Regular Expressions
	public String EMAIL_REG_EX = "[a-zA-Z0-9!$%&'*+/=?^_`~-]+(?:\\.[a-zA-Z0-9!#$%&'*+/=?^_`{|}~-]+)*@(?:[a-zA-Z0-9](?:[a-zA-Z0-9-]*[a-zA-Z0-9])?\\.)+[a-zA-Z0-9](?:[a-zA-Z0-9-]*[a-zA-Z0-9])?";
	public String MOBIL_REG_EX = "^(\\d{1,4})?\\d{10}$";

	// ------------------------
	// ADRES DEĞİŞKENLERİ
	// ------------------------
	// Address/TempAddress opStat değişkenleri
	public String ADRES_GIRIS = "GR";

	public String SMS_NOTIF_SENT = "S";
	public String SMS_NOTIF_UNSENT = "U";
	public String ALT_HESAP_SERBEST = "SERB";

	public String EK_TANIM_ACIK = "A";
	public String EK_TANIM_DOLAR = "A1";
	public String EK_TANIM_EURO = "A2";
	public String EK_TANIM_KAPALI_HAMILINE = "KZ";
	public String EK_TANIM_KF = "KF";
	public static final String GP_MF_ADD_DEF_CODE_LIST = "MF_ADD_DEF_CODE_LIST"; 

	// SMS mesaj islevi sabitleri
	public String MSG_KEYWORD_YBLKAL = "YBLKAL";
	public String MSG_KEYWORD_YBLKCOZ = "YBLKCOZ";
	public String MSG_KEYWORD_ONAY = "ONAY";
	public String MSG_KEYWORD_IKAZ = "IKAZ";
	public String MSG_KEYWORD_ECAS = "ECAS";
	public String MSG_KEYWORD_RED = "RED";
	public String MSG_KEYWORD_ITIRAZ = "ITIRAZ";

	// Categories
	public static final String NOTIF_SUBJECT_YBLK = "YBLK";
	public static final String NOTIF_SUBJECT_ONAY = "ONAY";
	public static final String NOTIF_SUBJECT_IKAZ = "REAC";
	public static final String NOTIF_SUBJECT_DUYURU = "DUYURU";
	public static final String NOTIF_SUBJECT_WEB_ONAY = "COMM";
	public static final String NOTIF_SUBJECT_YATIRIMCI_BILDIRIM = "YATBIL";
	public static final String NOTIF_SUBJECT_PASSWORD = "SIFRE";
	public static final String NOTIF_SUBJECT_WRONG_PASSWORD = "HATSFR";
	public static final String NOTIF_SUBJECT_KAP_YATIRIMCI_BILDIRIM = "KAPYATBIL";
	public static final String NOTIF_SUBJECT_UPDATE_ADDRESS = "UPDATE_ADDRESS";
	public static final String NOTIF_SUBJECT_MKS = "MKS";

	public String YBSAC_T0_GECERLI = "T0";
	public String YBSAC_T2_GECERLI = "T2";
	public String BTSAC_T0_GECERLI = "T0";
	public String BTSAC_T2_GECERLI = "T2";
	public String OPSAC_T0_GECERLI = "T0";
	public String OPSAC_T3_GECERLI = "T3";

	public static final String IKAZ_AKTIF = "A";
	public static final String IKAZ_PASIF = "P";
	public static final String BILDIRIM_TALEP = "Y";
	public static final String IKAZ2_GRIS = "GR";
	public static final String IKAZ2_GUNCEL = "GN";
	public static final String IKAZ2_DEACTIF = "DE";

	// DEAD QUEUE işlemleri

	public String DEAD_QUEUE_ENTER = "GR";

	public String GENERAL_PARAM_DELIMITER = ",";

	// -----------------------------------------------
	// Temerrüt işlem tipi
	// -----------------------------------------------
	public String SEC_TYPE_ALIMSATIM = "A";
	public String SEC_TYPE_ALIMSATIM_BRUT = "G";
	public String SEC_TYPE_OPSIYON = "O";
	public String SEC_TYPE_REPO = "R";

	// -----------------------------------------------
	// Alım-Satım Brüt/Net, Opsiyon takas tipi parametreleri
	// -----------------------------------------------
	public String SETTLEMENT_TYPE_NET = "N";
	public String SETTLEMENT_TYPE_BRUT = "B";
	public String SETTLEMENT_TYPE_OPSIYON = "O";
	public String SETTLEMENT_TYPE_REPO = "R";
	public String SETTLEMENT_TYPE_MKTR = "M";
	public String SETTLEMENT_TYPE_SKP = "P";
	public String SETTLEMENT_TYPE_SKO = "S";
	


	// -----------------------------------------------
	// Alım-Satım Brüt/Net ve Opsiyon talimat kodları
	// -----------------------------------------------
	public String TAKAS_BORC_KAPATMA_IPTALI = "TBRCI";
	public String BRUT_TAKAS_BORC_KAPATMA_IPTALI = "TBRBI";
	public String VADELI_OPSIYON_BORC_KAPATMA_IPTALI = "TBROI";
	
	// -----------------------------------------------
	// HA46 Taşınmaz Teminat Sertifikaları talimat kodları
	// -----------------------------------------------
	
	public static final String TASINMAZ_TEMINAT_SERTIFIKASI_IHRACI = "TTSIH";  
	public static final String TASINMAZ_TEMINAT_SERTIFIKASI_IPTALI = "TTSIP";  
	/*
	 * WEB PAROLA
	 */

	public String OK = "OK";
	public String NOK = "NOK";
	public String NEX = "NEX";


	public String TM120_DIRECTORY_VALUE = "TM120_DIRECTORY_VALUE";
	public String TH164_FILENAME_PREFIX = "TH164_FILENAME_PREFIX";

	public String TH164_MUSTERI_NO = "TH164_MUSTERI_NO";
	public String TH164_AGIRLIK = "TH164_AGIRLIK";
	public String TH164_KAGO_TIPI = "TH164_KAGO_TIPI";
	public String TH164_IHTIRAZI_KAYIT = "TH164_IHTIRAZI_KAYIT";
	public String TH164_GON_ADI = "TH164_GON_ADI";
	public String TH164_GON_ADRESI = "TH164_GON_ADRESI";
	public String TH164_GON_IL = "TH164_GON_IL";
	public String TH164_GON_ILCE = "TH164_GON_ILCE";


	public String TM120_BATCH_URL = "TM120_BATCH_URL";
	public String TM120_DIRECTORY = "TM120_DIRECTORY";

	public String PURPOSE_SVZBL_DEF_NOTIF = "SVZBL_DEF_NOTIF";

	/**
	 * Bildirim sistemi sabitleri
	 */

	public String GENERAL_PARAM_ABS_CONTROL_SOFT = "ABS_CONTROL_SOFT"; // ABS
																		// kontrolünün
																		// yapılıp
																		// yapılmayacağını
																		// tutar
	                                                                   // ('Y','N')
	/** GENERAL_PARAM_MEKTUP_FIYAT_BILGISI */
	public String GENERAL_PARAM_MEKTUP_FIYAT_BILGISI = "MEKTUP_FIYAT_BILGISI";

	/**
	 * SETTLEMENT DATE, EXCHANGE TRANS DATE
	 */

	public String NDAY_BEFORE = "BEFORE";
	public String NDAY_AFTER = "AFTER";

	/**
	 * Takasbanktan iletilen sicillerinin veritabanindan scriptle guncellenmesi
	 */
	public String INV_LOG_OP_OID_MANUEL = "Manuel";
	public String TVS_INVESTORS_UPDATE_DATE = "30.04.2009";

	/*
	 * HESAP HAREKETSİZLEŞTİRME İPTAL BİLDİRİM
	 */
	public String HC34_HC_ONLINE_CONFORM_APPROVE = "HC34_HC_ONLINE_CONFORM_APPROVE";

	public String PWD_SALT = "Mzn6aKZ/Xxec6tSCq1inBL8cG+mO2S";

	/* TH140 FIILI DOLASIMDA OLMAYAN ORTAK BILDIRIM ONAY IPTAL SABITLERI */
	public String OP_TYPE_GIRIS = "E";
	public String OP_TYPE_KALDIRMA = "C";

	public String OP_STAT_GUNCELLEME = "GN";
	public String OP_STAT_GIRIS = "GR";
	public String OP_STAT_GIRIS_ONAY = "GO";
	public String OP_STAT_ONAY = "ON";
	public String OP_STAT_REFUSE = "RO";
	public String OP_STAT_ONAY_GIRIS = "OG";
	public String OP_STAT_IPTAL = "IP";
	public String OP_STAT_PERIYODIK_IPTAL = "PI";
	public String OP_STAT_MKK_IPTAL = "MI";
	public String OP_STAT_ILK_GIRIS = "IG";
	public String OP_STAT_KABUL_GIRIS = "KG";
	public String OP_STAT_IPTAL_ONAY = "IO";
	public String OP_STAT_ONAY_IPTAL = "OI";
	public String OP_STAT_GIRIS_IPTAL = "GI";
	public String OP_STAT_SILME_GIRIS = "SG";
	public String OP_STAT_SILME = "SG";
	public String OP_STAT_SILME_ONAY = "SO";
	public String OP_STAT_SILME_IPTAL = "SI";
	public String OP_STAT_TAMAM = "OK";
	public String OP_STAT_WORKING = "W";
	public String OP_STAT_IN_QUEUE = "Q";
	public String OP_STAT_OL = "OL";
	public String OP_STAT_GUNCELLEME_IPTAL = "IG";
	public String OP_STAT_ILK_KABUL = "IK";
	public String OP_STAT_ILK_RED = "IR";
	public String OP_STAT_KABUL_ONAY = "KO";
	public String OP_STAT_RED_ONAY = "RO";
	public String OP_STAT_MESAJ_QUEUDA_ISLENIYOR = "MQ";
	public String OP_STAT_YOKSAY = "YS";
	public String OP_STAT_HATA = "HT";
	public String OP_STAT_KISMI_HATA = "HK";
	public String OP_STAT_ODEME_IADE = "IA";
	public String OP_STAT_BAKIYE_YOK = "BY";
	

	public String IS_ACTIVE_AKTIF = "A";

	/* PORTAL DUYURU GÖNDERİM PARAMETRELERİ */
	public String ORTAK_TIPI_KURUMSAL = "K";

	public String ORTAK_TIPI_TUMU = "T";

	public String UYRUK_TIPI_TUMU = "T";

	public String UYRUK_TIPI_YABANCI = "R";

	public String YATIRIMCI_BAKIYELI = "B";

	public String TRANSFER_SEC_DEFAULT_RCV_REPO = "TRANSFER_SEC_DEFAULT_RCV_REPO";
	public String DEFAULT_DEBIT_CLOSE_REPO = "DEFAULT_DEBIT_CLOSE_REPO";
	public String SEND_MBR_SEC_DEFAULTS_REPO = "SEND_MBR_SEC_DEFAULTS_REPO";

	public String SEND_MBR_SEC_DEFAULTS_VIP = "SEND_MBR_SEC_DEFAULTS_VIP";
	public String DEFAULT_DEBIT_CLOSE_VIP = "DEFAULT_DEBIT_CLOSE_VIP";
	public String NEW_SEC_DEFAULT_CONTRACT_VIP = "NEW_SEC_DEFAULT_CONTRACT_VIP";
	public String DISTRIBUTE_CONTRACT_CREDIT_RCV_VIP = "DISTRIBUTE_CONTRACT_CREDIT_RCV_VIP";
	public String TRANSFER_SEC_DEFAULT_RCV_VIP = "TRANSFER_SEC_DEFAULT_RCV_VIP";
	public String TRANSFER_DEFAULT_CREDIT_CLOSE_CONTRACT_VIP = "TRANSFER_DEFAULT_CREDIT_CLOSE_CONTRACT_VIP";
	public String TRANSFER_DEFAULT_CREDIT_CLOSE_DEFAULT_VIP = "TRANSFER_DEFAULT_CREDIT_CLOSE_DEFAULT_VIP";
	public String TRANSFER_CONTRACT_CREDIT_CLOSE_DEFAULT_VIP = "TRANSFER_CONTRACT_CREDIT_CLOSE_DEFAULT_VIP";

	public String PORTAL_WS_RESULT_NEGATIVE = "0";

	public String ODEME_TURU_TL = "TL";

	public String OHSP_CONTRACT_STATE_OPEN = "O";

	// Sermaye Turu
	public String SERMAYE_TURU_KAYITLI = "2";

	// SWIFT MSG_TYPE
	public static final String MSG_TYPE_535 = "535";
	public static final String MSG_TYPE_540 = "540";
	public static final String MSG_TYPE_541 = "541";
	public static final String MSG_TYPE_542 = "542";
	public static final String MSG_TYPE_543 = "543";
	public static final String MSG_TYPE_544 = "544";
	public static final String MSG_TYPE_546 = "546";
	public static final String MSG_TYPE_548 = "548";
	public static final String MSG_TYPE_564 = "564";
	public static final String MSG_TYPE_565 = "565";
	public static final String MSG_TYPE_578 = "578";
	public static final String MSG_TYPE_545 = "545";
	public static final String MSG_TYPE_547 = "547";

	// Elus FTP bilgileri
	public String US58_BATCH_URL = "US58_BATCH_URL";
	public String US58_DIRECTORY = "US58_DIRECTORY";
	public String US58_BATCH_USER = "US58_BATCH_USER";
	public String US58_BATCH_PASSWD = "US58_BATCH_PASSWD";
	public String US58_FILE_NAME_PREFIX = "US58_FILE_PREFIX";
	// OST VERSION
	public String OST_VERSION_1 = "1";
	public String OST_VERSION_2 = "2";

	// TU14 msg_functions
	public static final String MSG_PURPOSE_TU14_MEMBER_ENTRY = "TU14_ENTRY_PURPOSE";
	public static final String MSG_PURPOSE_TU14_MEMBER_UPDATE = "TU14_UPDATE_PURPOSE";
	public static final String MSG_PURPOSE_TU16_MEMBER_ONAY = "TU16_ONAY_PURPOSE";
	public static final String MSG_PURPOSE_TU16_MEMBER_CANCEL = "TU16_CANCEL_PURPOSE";
	public static final String MSG_PURPOSE_TU16_MEMBER_NOTIFICATION = "TU16_NOTIFICATION_PURPOSE";
	public static final String MSG_PURPOSE_TU16_NEW_MEMBER_NOTIFICATION = "TU16_NEW_MEMBER_NOTIFICATION";
	public static final String MSG_PURPOSE_TU16_UPDATE_MEMBER_NOTIFICATION = "TU16_UPDATE_MEMBER_NOTIFICATION";
	public static final String MSG_PURPOSE_TU16_UPDATE_MEMBER_IP_NOTIFICATION = "TU16_UPDATE_MEMBER_IP_NOTIFICATION";
	public static final String MSG_PURPOSE_TU16_UPDATE_IP_ADDRESS_NOTIFICATION = "TU16_UPDATE_IP_ADDRESS_NOTIFICATION";
	public static final String MSG_PURPOSE_TU16_MEMBER_NOTIFICATION_FOR_OPERATIONAL_MEMBER = "TU16_NOTIFICATION_PURPOSE_FOR_OPERATIONAL_MEMBER";
	public static final String MSG_PURPOSE_TU16_NOTIFY_OE_YETKILI = "TU16_NOTIFY_OE_YETKILI";
//YT15 msg_function
	public static final String MSG_PURPOSE_YT15_AUTH_APPROVE_NOTIFY = "YT15_AUTH_APPROVE_NOTIFY";
	
	// TU84 PURPOSE GROUP
	public static final String MSG_PURPOSE_TU84_NEW_MBR_EMG_CONTACTS = "TU84_NEW_MBR_EMG_CONTACTS";
	public static final String MSG_PURPOSE_TU84_UPDATE_MBR_EMG_CONTACTS = "TU84_UPDATE_MBR_EMG_CONTACTS";
	public static final String MSG_PURPOSE_TU84_DELETE_MBR_EMG_CONTACTS = "TU84_DELETE_MBR_EMG_CONTACTS";
	public static final String MSG_PURPOSE_TU86_APPROVE_MBR_EMG_CONTACTS = "TU86_APPROVE_MBR_EMG_CONTACTS";
	public static final String MSG_PURPOSE_TU86_CANCEL_MBR_EMG_CONTACTS = "TU86_CANCEL_MBR_EMG_CONTACTS";
	public static final String VAL_MIN_TIME = "000000";
	public static final String VAL_MAX_TIME = "235959";
	public static final String BIC_CODE_CENTER = "C";
	public static final String FOP_INTERNAL_FLAG = "I";
	public static final String FOP_EXTERNAL_FLAG = "E";
	public static final String FOP_SVE_FLAG = "S";
	public static final String MKK_BIC_CODE = "MKKCTRIS";
	public static final String MKK_BIC_CODE_X = "MKKCTRISXXX";

	public String NOTIF_SEND_PACKAGE_SIZE = "NOTIF_SEND_PACKAGE_SIZE";
	public String NOTIF_SEND_MAIL_PACKAGE_SIZE = "NOTIF_SEND_MAIL_PACKAGE_SIZE";
	public String NOTIF_SEND_SWIFT_PACKAGE_SIZE = "NOTIF_SEND_SWIFT_PACKAGE_SIZE";
	public String NOTIF_SEND_EMKT_MAX_QUERY_COUNT = "NOTIF_SEND_EMKT_MAX_QUERY_COUNT";
	public String NOTIF_SEND_EMKT_PACKAGE_SIZE = "NOTIF_SEND_EMKT_PACKAGE_SIZE";
	public String NOTIF_SEND_BISTECH_MESSAGE_PACKAGE_SIZE = "NOTIF_SEND_NASDAQ_MESSAGE_PACKAGE_SIZE";
	public String NOTIF_SEND_ACL_MESSAGE_PACKAGE_SIZE = "NOTIF_SEND_ACL_MESSAGE_PACKAGE_SIZE";
	public String NOTIF_SEND_KAP_MESSAGE_PACKAGE_SIZE = "NOTIF_SEND_KAP_MESSAGE_PACKAGE_SIZE";

	
	public String INV_NOTIF_SEND_SMS_PACKAGE_SIZE = "INV_NOTIF_SEND_SMS_PACKAGE_SIZE";
	public String INV_NOTIF_SEND_EMAIL_PACKAGE_SIZE = "INV_NOTIF_SEND_EMAIL_PACKAGE_SIZE";
	public String INV_NOTIF_SEND_PUSH_NOTIF_PACKAGE_SIZE = "INV_NOTIF_SEND_PUSH_NOTIF_PACKAGE_SIZE";


	public static final String FOP_OPSTAT_GIRIS = "GR";

	public static final String FOP_OPSTAT_GIRIS_ONAY = "ON";
	public static final String FOP_OPSTAT_DUZELTME_ONAY = "DO";

	public static final String FOP_OPSTAT_IPTAL_ONAY = "IP";
	public static final String FOP_OPTYPE_AKTIF = "A";
	public static final String FOP_OPTYPE_PASIF = "P";
	public static final String FOP_STE_PARTIAL_CANCEL = "P";
	public static final String FOP_STE_CANCEL = "IP";

	public static final String FOP_PROCESS_TYPE_APPROVE = "ON";
	public static final String FOP_PROCESS_TYPE_CANCEL = "IP";
	public static final String FOP_PROCESS_TYPE_UPDATE = "UP";

	public static final String FOP_MATCHED_NOTIF_01 = "01";
	public static final String FOP_MATCHED_NOTIF_02 = "02";
	public static final String FOP_SETTLED_NOTIF_00 = "00";
	public static final String FOP_SETTLED_NOTIF_01 = "01";
	public static final String FOP_SETTLED_NOTIF_02 = "02";
	public static final String FOP_UNMATCHED_NOTIF_00 = "00";
	public static final String FOP_UNMATCHED_NOTIF_01 = "01";
	public static final String FOP_UNMATCHED_NOTIF_02 = "02";
	public static final String FOP_DVP_NOTIF_00 = "00";
	public static final String FOP_DVP_NOTIF_01 = "01";
	public static final String FOP_DVP_NOTIF_02 = "02"; // error

	public static final String FOP_MATCH_REASON_GECERLI_ZAMAN_BITTI = "EXP";

	public static final String FOP_MSG_CHANNEL_SCREEN = "S";
	public static final String FOP_MSG_CHANNEL_MOM = "M";

	public static final String FOP_NOTIF_PARAM_YES = "1";

	public static final String AUTOM_CONFIRM_NO = "1";

	/** Status Codes */
	public static final String MATCHED_OP_CODE = "MTCH/MACH";
	public static final String UNMATCHED_OP_CODE = "MTCH/NMAT";
	public static final String MATCHED_STATUS_CODE = "MTCH";

	/** Reason Codes */
	public static final String REASON_CODE_UNMATCHED = "NMAT/CMIS ";

	public static final String PAYMENT_TYPE_FREE = "FREE";

	public static final String XML_MSG_FUNCTION_DELI = "DELI";
	public static final String XML_MSG_FUNCTION_RECE = "RECE";

	public static final String BIC_CODE_BRANCH = "B";
	public static final String ISLEM_TIPI_GONDERIM = "G";
	public static final String ISLEM_TIPI_ALIM = "A";

	public static final String FOP_CONSTANT_YES = "Y";
	public static final String FOP_CONSTANT_NO = "N";

	public static final String MKK_SWIFT_SEND_REF = "MKK_SWIFT_SEND_REF";

	public static final String SWIFT_TRANS_TYPE_ODUNC_BUYER = "SECB";
	public static final String SWIFT_TRANS_TYPE_ODUNC_SELLER = "SECL";
	public static final String SWIFT_TRANS_TYPE_TRAD = "TRAD";

	public static final String MKK_SETTL_PLACE_CODE = "MKKCTRIS";
	public static final String SETTL_AMT_DEFAULT_CURRENCY = "TRY";
	public static final String SETTL_AMT_DEFAULT_AMOUNT = "0";

	public static final String PROCESS_TYPE_FOP = "FOP";
	public static final String PROCESS_TYPE_OUT = "OUT";

	public static final String SEQ_SWIFT_PROCESS_REF = "SEQ_SWIFT_PROCESS_REF";

	public static final String PATTERN = "/";

	public static final String PARAM_EKTN = "EKTN";
	public static final String PARAM_TAXR = "TAXR";
	public static final String PARAM_BOOK = "BOOK";
	public static final String PARAM_VALU = "VALU";
	public static final String PARAM_PRIO = "PRIO";
	public static final String PARAM_TRSN = "TRSN";
	public static final String PARAM_MAS1 = "MAS1";
	public static final String PARAM_MAS2 = "MAS2";
	public static final String PARAM_BRCH = "BRCH";
	public static final String PARAM_DEPO = "DEPO";
	public static final String PARAM_TLRN = "TLRN";
	public static final String PARAM_EXPL = "EXPL";

	public static final int EXPECTED_MBR_ID_LENGTH = 7;
	public static final String FOP_EXTERNAL_FPBLK_TALIMAT_KODU = "FPBLK";

	/**
	 * EmktAl mesaj kodları
	 */
	public static final String MesajKodu_EmktKiymetSatisİptalİslemi = "D05";
	public static final String MesajKodu_ItfaBilgisi = "M05";

	public static final String RIGHT_USING_ADD_DEF = "X";
	public static final String ADD_DEF_CODE_A = "A";
	public static final String ADD_DEF_CODE_Z = "Z";
	public static final String SEC_RU_ACTIVITY_FLAG = "SEC_RU_ACTIVITY_FLAG";

	public static final String SERBEST_ISLEM_PLATFORMU = "SIP";
	public static final String GELISEN_ISLETMELER_PLATFORMU = "GIP";
	public static final String HALKA_ARZ_OLUNMUS_ORTAKLIKLAR = "HAS";
	public static final String KITLE_FONLAMA = "KFO";
	
	public static final String GIB = "G";
	public static final String SGK = "S";


	// Message Param
	public static final String MESSAGE_PARAM_VERSION               = "VERSION";
	public static final String MESSAGE_PARAM_RECEIVER              = "RECEIVER";
	public static final String MESSAGE_PARAM_SENDER_USER           = "SENDER";
	public static final String MESSAGE_PARAM_SENDER_USER_OID       = "SENDER_USER_OID";
	public static final String MESSAGE_PARAM_SENDER_USER_TYPE      = "SENDER_TYPE";
	public static final String MESSAGE_PARAM_SENDER_MEMBER_CODE    = "SENDER_MEMBER";
	public static final String MESSAGE_PARAM_SENDER_MEMBER_OID     = "SENDER_MEMBER_OID";
	public static final String MESSAGE_PARAM_SENDER_REFERENCE      = "SENDER_REFERENCE";
	public static final String MESSAGE_PARAM_PURPOSE               = "PURPOSE";
	public static final String MESSAGE_PARAM_TYPE                  = "TYPE";
	public static final String MESSAGE_PARAM_MESSAGE_ID            = "MESSAGE_ID";
	public static final String MESSAGE_PARAM_MESSAGE_CHANNEL       = "MESSAGE_CHANNEL";
	public static final String MESSAGE_PARAM_MESSAGE_OID           = "MESSAGE_OID";
	public static final String MESSAGE_PARAM_MSG_FUNCTION          = "MSG_FUNCTION";
	public static final String MESSAGE_PARAM_MSG_FUNCTION_OID      = "MSG_FUNCTION_OID";
	public static final String MESSAGE_PARAM_MSG_CHANNEL           = "MSG_CHANNEL";
	public static final String MESSAGE_PARAM_PREPARATION_DATE      = "PREPARATION_DATE";
	public static final String MESSAGE_PARAM_RECEIVED_DATE         = "RECEIVED_DATE";
	public static final String MESSAGE_PARAM_MSG_RECORD_FLAG       = "MSG_RECORD_FLAG";
	public static final String MESSAGE_PARAM_SIGN                  = "SIGN";
	public static final String MESSAGE_PARAM_XML                   = "XML";
	public static final String MESSAGE_PARAM_ACTUAL_SERVICE        = "ACTUAL_SERVICE";
	public static final String MESSAGE_PARAM_RESPONSE_MSG          = "RESPONSE_MSG";
	public static final String MESSAGE_PARAM_SERVICE_NAME          = "SERVICE_NAME";
	public static final String MESSAGE_PARAM_MESSAGE_FUNCTION_OID  = "MESSAGE_FUNCTION_OID";
	public static final String MESSAGE_PARAM_ORDER_COUNT           = "ORDER_COUNT";
	public static final String MESSAGE_PARAM_ERROR_CODE_OID        = "ERROR_CODE_OID";

	public static final String PARAM_ISIN_DETAILS = "ISIN_DETAILS";
	public static final String PARAM_ISIN_PROCESS_SP = "ISIN_PROCESS_SP";

	// KAP template code
	public static final String TEMPLATE_PORTAL_KAP_INV_NOTIF = "PORTAL_KAP_INV_NOTIF";

	// General Process Fields
	public static final String KAP_GENERAL_FIELD_ANNOUNCEMENT_ID = "ANNOUNCEMENT_ID";
	public static final String KAP_GENERAL_FIELD_ISSUER_TITLE = "ISSUER_TITLE";
	public static final String KAP_GENERAL_FIELD_ANNOUNCEMENT_CATEGORY = "ANNOUNCEMENT_CATEGORY";
	public static final String KAP_GENERAL_FIELD_ANNOUNCEMENT_TYPE = "ANNOUNCEMENT_TYPE";
	public static final String KAP_GENERAL_FIELD_EVENT_ID = "EVENT_ID";
	public static final String KAP_GENERAL_FIELD_ISIN = "ISIN";
	public static final String KAP_GENERAL_FIELD_XML = "XML";
	public static final String KAP_GENERAL_FIELD_CAP_INC_DATE = "CAP_INC_DATE";
	public static final String KAP_GENERAL_FIELD_PURPOSE = "PURPOSE";
	public static final String KAP_GENERAL_FIELD_KAP_MSG_TYPE = "KAP_MSG_TYPES";
	public static final String KAP_GENERAL_FIELD_KAP_MSG_PURPOSES = "KAP_MSG_PURPOSES";
	public static final String KAP_GENERAL_FIELD_KAP_CA_MESSAGE_OID = "KAP_CA_MESSAGE_OID";
	public static final String KAP_GENERAL_FIELD_SUB_EVENT_TYPE = "SUB_EVENT_TYPE";
	public static final String KAP_GENERAL_FIELD_EVENT_TYPE = "EVENT_TYPE";
	public static final String KAP_GENERAL_FIELD_UPDATE_FLAG = "UPDATE_FLAG";
	public static final String KAP_GENERAL_FIELD_CORRECTION_FLAG = "CORRECTION_FLAG";
	public static final String KAP_GENERAL_FIELD_INSTALLMENT_NO = "INSTALLMENT_NO";
	public static final String KAP_GENERAL_FIELD_RECEIVED_DATE = "RECEIVED_DATE";
	public static final String KAP_GENERAL_FIELD_MSG_STATE = "MSG_STATE";
	public static final String KAP_GENERAL_FIELD_MSG_SEQ_NO = "KAP_MSG_SEQ_NO";

	public static final String KAP_GENERAL_FIELD_CURRENCY_CODE = "CURRENCY_CODE";
	public static final String KAP_GENERAL_FIELD_TYPE_OF_CASH_DIVIDEND_PAYMENT = "TYPE_OF_CASH_DIVIDEND_PAYMENT";

	public static final String KAP_GENERAL_FIELD_CANCEL_FLAG = "CANCEL_FLAG";
	public static final String KAP_IS_CANCEL_PROCESS = "IS_CANCEL_PROCESS";

	public String KAP_HT = "HT";
	public String KAP_HK = "HK";
	public String KAP_OK = "OK";
	public String KAP_YS = "YS";
	public String KAP_GR = "GR";
	
	/**
	 * Dış bağlantılar için timeout genel parametre tanımları
	 */
	public static final String CONNECTION_TIME_OUT_FOR_BS16 = "CONNECTION_TIME_OUT_FOR_BS16";
	public static final String CONNECTION_TIME_OUT_FOR_KPS_INTEGRATION_PROXY = "CONNECTION_TIME_OUT_FOR_KSP_INTEGRATION_PROXY";
	public static final String CONNECTION_TIME_OUT_FOR_KPS_INTEGRATION_PROXY_MIN = "CONNECTION_TIME_OUT_FOR_KSP_INTEGRATION_PROXY_MIN";

	public static final String CONNECTION_TIME_OUT_FOR_KAP = "CONNECTION_TIME_OUT_FOR_KAP";
	public static final String CONNECTION_TIME_OUT_FOR_URL_ON_PROXY = "CONNECTION_TIME_OUT_FOR_URL_ON_PROXY";
	public static final String READ_TIME_OUT_FOR_URL_ON_PROXY = "READ_TIME_OUT_FOR_URL_ON_PROXY";
	public static final String READ_TIME_OUT_FOR_KAP = "READ_TIME_OUT_FOR_KAP";

	public static final String NOTIF_PRIVATE_KEY_FOR_MKK = "1";
	public static final String NOTIF_PRIVATE_KEY_FOR_EMKT = "2";
	public static final String NOTIF_PRIVATE_KEY_FOR_PDF = "3";

	public static final int AURORA_CORE_INFO_MESSAGE_ID = 199;
	public static final String REPORT_TYPE_CUSTOM = "C";

	public static final String STATUS_CODE_ENTER = "GR";
	public static final String STATUS_CODE_WORKING = "W";
	public static final String STATUS_CODE_ERROR = "E";
	public static final String STATUS_CODE_REDELIVERY = "RE";
	public static final String STATUS_CODE_SUCCESS = "OK";
	public static final String STATUS_CODE_PARTIAL_SUCCESS = "OS";
	public static final String BISTECH_SAFE = "SAFE";
	public static final String BISTECH_OTHR = "OTHR";
	public static final String BISTECH_NOTDEFINED = "NDEF";
	public static final String PROCESS_TYPE_CANCEL = "C";
	public static final String PROCESS_TYPE_UPDATE = "U";
	public static final String PROCESS_TYPE_NEW = "N";
	public static final String BATCH_CONTROL_STATEMENT_NEW_PURPOSE = "ADD_CONTROL_STATEMENT";
	public static final String BATCH_CONTROL_STATEMENT_UPDATE_PURPOSE = "UPDATE_CONTROL_STATEMENT";
	public static final String BATCH_CONTROL_STATEMENT_DELETE_PURPOSE = "DELETE_CONTROL_STATEMENT";
	public static final String PI01_ADD_BATCH_PARAM = "PI01_ADD_BATCH_PARAM";
	public static final String PI01_UPDATE_BATCH_PARAM = "PI01_UPDATE_BATCH_PARAM";
	public static final String PI01_DELETE_BATCH_PARAM = "PI01_DELETE_BATCH_PARAM";

	public static final String PURPOSE_ADD_BATCH_CRON_DEF = "ADD_BATCH_CRON_DEF";
	public static final String PURPOSE_UPDATE_BATCH_CRON_DEF = "UPDATE_BATCH_CRON_DEF";
	public static final String PURPOSE_REMOVE_CHAIN_BATCH_CRON_DEF = "REMOVE_CHAIN_BATCH_CRON_DEF";
	public static final String PURPOSE_DELETE_BATCH_CRON_DEF = "DELETE_BATCH_CRON_DEF";
	public static final String PURPOSE_BATCH_ERROR_NOTIF = "BATCH_ERROR_NOTIF";
	public static final String PURPOSE_BATCH_ACTIVE_PASSIVE = "BATCH_ACTIVE_PASSIVE";
	public static final String SWIFT_NOTIF_PARAM_MT564 = "mt564";
	public static final String SWIFT_NOTIF_PARAM_MT567 = "mt567";
	public static final String PURPOSE_MT564NEWM_SW = "MT564NEWM_SW";
	public static final String PURPOSE_MT564REPL_SW = "MT564REPL_SW";
	public static final String PURPOSE_MT564WITH_SW = "MT564WITH_SW";

	public static final String KAP_PURPOSE_SEPERATOR = ",";
	public static final String KAP_EVENT_TYPE_CAPITAL_INCREASE = "SA";
	public static final String KAP_EVENT_TYPE_PROFIT_SHARE = "KP";
	public static final String KAP_EVENT_TYPE_LOT_CONVERSION = "PD";
	public static final String KAP_EVENT_TYPE_PROFIT_SHARE_ADVANCE = "KPA";
	public static final String KAP_EVENT_TYPE_BIST_PROFIT_SHARE_ADVANCE = "BIST_KPA";
	public static final String KAP_EVENT_TYPE_GENERAL_ASSEMBLY = "GK";
	public static final String KAP_EVENT_TYPE_REMOVAL_FROM_PARTNERSHIP = "OCSH";
	public static final String KAP_EVENT_TYPE_CAPITAL_MARKET_INSTRUMENT = "SPA";
	public static final String KAP_EVENT_TYPE_CAPITAL_MARKET_INSTRUMENT_WITH_INTEREST = "SPAF";

	// Borsa Islemleri
	public static final String KAP_EVENT_TYPE_BIST_PROFIT_SHARE = "BIST_KP";
	public static final String KAP_EVENT_TYPE_BIST_CAPITAL_INCREASE = "BIST_SA";

	public static final String MESSAGE_CHANNEL_TVS = "3";
	public static final String MESSAGE_CHANNEL_BISTECH = "22";

	public static final String KAP4_PURPOSE_CAPITAL_INCREASE_WITH_PRICE = "KAP_BEDELLI";
	public static final String KAP4_PURPOSE_CAPITAL_INCREASE_WITHOUT_PRICE = "KAP_BEDELSIZ";
	public static final String KAP4_PURPOSE_CAPITAL_INCREASE_WITHOUT_PRICE_FROM_DIVIDENT = "KAP_BEDELSIZ_TEMETTU";
	public static final String KAP4_PURPOSE_CAPITAL_INCREASE_WITHOUT_PRICE_FROM_INTERNAL_RESOURCE = "KAP_BEDELSIZ_ICKAYNAK";
	public static final String KAP4_PURPOSE_DIVIDEND = "KAP_TEMETTU";
	public static final String KAP4_PURPOSE_LOT_CONVERSION = "KAP_PAY_DONUSUM";
	public static final String KAP4_PURPOSE_CAPITAL_DECREASE = "KAP_SERMAYE_AZALTIM";
	public static final String KAP4_PURPOSE_PROFIT_SHARE_ADVANCE = "KAP_KAR_PAYI_AVANSI";
	public static final String KAP4_PURPOSE_BIST_PROFIT_SHARE_ADVANCE = "KAP_BIST_KAR_PAYI_AVANSI";
	public static final String KAP4_PURPOSE_GENERAL_ASSEMBLY = "KAP_GENEL_KURUL";
	public static final String KAP4_PURPOSE_REMOVAL_FROM_PARTNERSHIP = "KAP_ORTAKLIKTAN_CIKARMA";
	public static final String KAP4_PURPOSE_CAPITAL_MARKET_INSTRUMENT = "KAP_SERMAYE_PIYASASI_ARACI";

	// Borsa Islemleri
	public static final String KAP4_PURPOSE_BIST_DIVIDENT = "KAP_BIST_TEMETTU";
	public static final String KAP4_PURPOSE_BIST_CAPITAL_DECREASE = "KAP_BIST_SERMAYE_AZALTIM";
	public static final String KAP4_PURPOSE_BIST_CAPITAL_INCREASE_WITH_PRICE = "KAP_BIST_BEDELLI";
	public static final String KAP4_PURPOSE_BIST_CAPITAL_INCREASE_WITHOUT_PRICE = "KAP_BIST_BEDELSIZ";

	public static final String ADD_BALANCE_LOG_PARAM = "ADD_BALANCE_LOG_PARAM";
	public static final String ADD_ELUS_BALANCE_LOG_PARAM = "ADD_ELUS_BALANCE_LOG_PARAM";
	public static final String ADD_ELUS_BALANCE_LOG_WITH_SENK = "ADD_ELUS_BALANCE_LOG_WITH_SENK";

	public static final String NOTIF_LIST_IS_CONFIRMED = "C";

	public static final String COMBO_BOX_DATA_ROW_SEPARATOR = ",";
	public static final String COMBO_BOX_DATA_COL_SEPARATOR = ":";

	// MKK_MENU_WARNING_TEXT
	public static final String MKK_MENU_WARNING_TEXT = "MKK_MENU_WARNING_TEXT";
	public static final String MKK_MENU_WARNING_TITLE = "MKK_MENU_WARNING_TEXT_TITLE";
	// IVR

	public static final String IVR_REPORT_MSG_FUNCTIONS = "IVR_REPORT_MSG_FUNCTIONS";
	public static final String PURPOSE_IVR_TEMPLATE_ERROR_NOTIF = "IVR_TEMPLATE_ERROR_NOTIF";

	public static final String LANGS = "TR,EN";

	public static final String SEP = "_";
	public static final String IVR_DIR = "";
	public static final String REPORT_EXT = ".html";
	public static final String REPORT_FORMAT_EMAIL = "*";
	public static final String REPORT_FORMAT_FAX = "#";
	public static final String IVR_OUTBAND = "IV";
	public static final String IVR_TEMPLATE_PREFIX = "TEMPLATE_IVR" + SEP;

	public static final String DEFINITION_OP_TYPE_NEW = "NEW";
	public static final String DEFINITION_OP_TYPE_UPDATE = "UPDATE";
	public static final String DEFINITION_OP_TYPE_DELETE = "DELETE";



	public static final String BATCH_CONDITION_TYPE_PRE = "I";
	public static final String BATCH_CONDITION_TYPE_POST = "O";

	// DetClassCodes
	public static final String DET_CLASS_CODE_GIRISIM_SERMAYESI_YATIRIM_FONU = "F53";
	public static final String DET_CLASS_CODE_GAYRIMENKUL_YATIRIM_FONU = "F54";

	public static final String DET_CLASS_CODE_YABANCI_YATIRIM_FONU = "F51";

	public static final String GENERAL_PARAM_SYSTEM_ERROR_CODES = "SYSTEM_ERROR_CODES";

	public final String ISLEM_REPO_GERI_DONUS = "RD";
	public final String ISLEM_BORC_KAPAMA = "BK";
	public final String ISLEM_BORC_IADE = "BI";
	public final String ISLEM_ALACAK_DAGITIM = "AD";
	public final String ISLEM_HISSE_TERCIHLI_REPO = "HR";
	public final String ISLEM_HISSE_TERCIHLI_REPO_WS = "HD";
	public final String ISLEM_HISSE_TERCIHLI_REPO_HI_WS = "HI";
	public final String ISLEM_HISSE_TERCIHLI_REPO_TEMERRUT = "HT";
	public final String ISLEM_OSBA_TEMERRUT = "OT";
	public final String ISLEM_REPO = "RE";
	public final String ISLEM_SKP = "PD";
	public final String ISLEM_SKP_IADE = "PI";
	public final String ISLEM_SKO = "OD";
	public final String ISLEM_SKO_IADE = "OI";


	public final String CSV_ISLEM_REPO = "01";
	public final String CSV_ISLEM_BORC_KAPAMA = "02";
	public final String CSV_ISLEM_HISSE_TERCIHLI_REPO = "03";

	public final String BISTECH_MESSAGE_TYPE_SEEB = "SEEB";
	public final String BISTECH_MESSAGE_TYPE_SEED = "SEED";
	public final String BISTECH_MESSAGE_TYPE_SEMN = "SEMN";
	public final String BISTECH_OSBA_ACCOUNT = "SEMN";

	public static final String OP_TYPE_NEW = "NEW";
	public static final String OP_TYPE_UPDATE = "UPDATE";
	public static final String OP_TYPE_DELETE = "DELETE";
	

	public static final String CREATE = "CREATE";
	public static final String UPDATE = "UPDATE";
	public static final String INFO = "0";
	public static final String LOG = "1";

	public static final String ZIP_FLAG = "1";

	public final static String CORE_DOMAIN_OID = "02sa1j2do3v6g4ka";

	public static final String INCREASE = "I";
	public static final String DECREASE = "D";

	public static final String ADRESS_ADNKS_YES = "Y";
	public static final String ADRESS_ADNKS_NO = "N";
	public static final String ADRESS_ADNKS_OK = "O";
	public static final String ADRESS_ADNKS_ERROR = "E";
	public static final String ADRESS_ADNKS_RED = "R";
	public static final String ADRESS_ADNKS_ADDRESS_EMPTY = "AE";
	public static final String ADDRESS_ADNKS_MANUAL = "M";
	public static final String ADDRESS_ADNKS_EMPTY = "B";
	public static final String ADDRESS_ADNKS_RED = "R";

	public static final String KIMLIK_DEGISIM_TURU_CUZDAN = "CUZDAN";
	public static final String KIMLIK_DEGISIM_TURU_KISIVECUZDAN = "KISIVECUZDAN";

	// Talimat kodu tipleri
	public static final String INST_CODE_TYPE_BLOCKAGE = "B";
	public static final String INST_CODE_TYPE_CANCEL = "C";
	public static final String INST_CODE_TYPE_REALIZE = "R";
	public static final String INST_CODE_TYPE_OTHER = "O";

	// Talimat kodu sıralama özellikleri
	public static final String ORDER_FLAG_LIFO = "L";
	public static final String ORDER_FLAG_FIFO = "F";

	public static final String PDF_EXTENTION = "pdf";

	public static final String IY = "IY";
	public static final String TY = "TY";
	public static final String OE = "OE";
	public static final String UY = "UY";

	public final static String GENERAL_PARAM_UNDEFINED_COUNTIES = "UNDEFINED_COUNTIES";
	public final static String GENERAL_PARAM_SEND_BULK_BY_ULAK = "INV_NOTIF_LIST_SEND_BULK_BY_ULAK";
	public final static String GENERAL_PARAM_CSV_CONTENT_TRY_COUNT = "CSV_CONTENT_TRY_COUNT";

	// PENTEST GENEL PARAMETRE Y: Evet, N:Hayır
	public final static String GENERAL_PARAM_PENTEST_FLAG = "PENTEST_FLAG";
	public final static String GENERAL_AYNI_KULLANICI_YETKI_FLAG = "SAME_USER_CONTROL_FLAG";

	public static final String CSV_CONTENT_OID = "CSV_CONTENT_OID";

	public static final String EXECUTE_SP = "EXECUTE_SP";
	public static final String EXECUTE_WITH_TVS = "EXECUTE_WTH_TVS";
	public static final String EXECUTE_WITH_BATCH = "EXECUTE_WTH_BATCH";
	public static final String EXECUTE_WITH_REPORT = "EXECUTE_WITH_REPORT";
	public static final String EXECUTE_WITH_LONG = "EXECUTE_WITH_LONG";



	public static final String KSP_EXCEPTION_ERROR_CODE = "ERROR_CODE";
	public static final String KSP_EXCEPTION_ERROR_DESC = "ERROR_DESC";
	public static final String KSP_EXCEPTION_ERROR_DETAILS = "ERROR_DETAILS";
	public static final String KSP_EXCEPTION_ERROR_TEXT = "ERROR_TEXT";
	public static final String KSP_EXCEPTION_ERROR_STACK_TRACE = "ERROR_STACK_TRACE";
	public static final String KSP_EXCEPTION_ERROR_MUST_BE_RECOREVED = "ERROR_MUST_BE_RECOREVED";
	public static final String KSP_EXCEPTION_ERROR_HAS_DYNAMIC_MESSAGE = "ERROR_HAS_DYNAMIC_MESSAGE";
	public static final String KSP_EXCEPTION_ERROR_IS_EXCEPTION_LOGGED = "ERROR_IS_EXCEPTION_LOGGED";

	//
	public static final String MERNIS_FLAG_AKTIVE = "A";
	public static final String MERNIS_FLAG_PASIVE = "P";

	public static final String MV32_EKLE_PURPOSE = "MEVITAS_VERA_DEMAND_REPORTS";

	public static final String OSBA_SATIS_RAPOR_TURU = "OSBA_SATIS_RAPOR";
	public static final String RAPOR_TESLIM_SEKIL_ADRESE_POSTA = "1";
	public static final String RAPOR_IHRAC_YONTEMI = "N";
	public static final String GONDERILEN_YER_UYE = "1";
	public static final String RAPOR_TIPI = "2";
	public static final String OSBA_SATIS_RAPOR_OTOMATIK_MI = "E";

	public static final String FTP_HOST_ELUS_LAST_DEPO = "FTP_HOST_ELUS_LAST_DEPO";

	// SEC_TYPES
	public static final String SEC_TYPE_ALTINA_DAYALI_TAHVIL = "ADT";
	public static final String SEC_TYPE_ALTINA_DAYALI_KIRA_SERTIFIKASI = "ADK";
	public static final String SEC_TYPE_KITLE_FONLAMASI_BONOSU = "KFB";
	public static final String SEC_TYPE_KITLE_FONLAMASI_TAHVILI = "KFT";
	public static final String GENERAL_PARAM_US_DEPO_LOOK_VERA_OR_MKS   = "US_DEPO_LOOK_VERA_OR_MKS";
	public static final String GENERAL_PARAM_ELUS_PL_REFERENCE_REQUIRED = "ELUS_PL_REFERENCE_REQUIRED";
	
	public static final String OMNIBAS_SEC_TYPES = "OMNIBAS_SEC_TYPES";
	
	public static final String GENERAL_PARAM_OI_10_SATIS_SEKLI = "OI_10_SATIS_SEKLI";

	public static final String DEFAULT_TLS_VERSION = "TLSv1";
	public static final String GENERAL_PARAM_TLS_VERSION = "TLS_VERSION";

	public static final String CHANNEL_SMS = "SMS";
	public static final String CHANNEL_EMAIL = "EMAIL";

	public static final String IVR_RETURN_ERROR_CODE = "ERROR_CODE";
	public static final String IVR_RETURN_EXPLANATION = "EXPLANATION";
	public static final String IVR_RETURN_FAULT_CODE = "FAULT_CODE";
	public static final String IVR_RETURN_FAULT_DESC = "FAULT_DESC";

	public static final String GENERAL_PARAM_TM50_ISIN_PACKAGE_SIZE = "TM50_ISIN_PACKAGE_SIZE";

	public static final int TRANSACTION_FACTOR_GOLD = 995;

	String CP_REQUEST_TYPE_EKRAN = "S";
	String CP_REQUEST_TYPE_CSV = "C";
	String CP_REQUEST_TYPE_TAKAS = "T";
	String CP_REQUEST_TYPE_ONLINE = "O";

	String CP_PARAM_KEY_SEARCH_FILTER_LIST = "CRITERIA_FILTER_LIST";
	String CP_PARAM_KEY_SEARCH_SELECT_LIST = "CRITERIA_SELECT_LIST";
	String CP_PARAM_KEY_SEARCH_OUTPUT_PARAM = "OUTPUT_PARAM";
	String CP_PARAM_KEY_SEARCH_PARAM_DATA_TYPE = "PARAM_DATA_TYPE";
	String CP_PARAM_KEY_SEARCH_FILTER_INPUT_PARAM = "INPUT_PARAM";
	String CP_PARAM_KEY_SEARCH_FILTER_INPUT_PARAM_VALUE = "INPUT_PARAM_VALUE";
	String CP_PARAM_KEY_SEARCH_FILTER_USE_LIKE = "FILTER_USE_LIKE";
	String CP_PARAM_KEY_SEARCH_PARAM_SORT_DIR = "FILTER_SORT_DIR";
	String CP_PARAM_KEY_PROCESS_PARAMETERS = "PROCESS_PARAMETERS";
	String CP_PARAM_KEY_PROCESS_DEF_OID = "PROCESS_DEF_OID";
	String CP_PARAM_KEY_SERVICE_MESSAGE_ID_OID = "SERVICE_MESSAGE_ID_OID";
	String CP_PARAM_KEY_PROCESS_ENTRY_OID = "PROCESS_ENTRY_OID";

	public static final String SEQ_NOTIFICATIONS_REFNO = "SEQ_NOTIFICATIONS_REFNO";

	public static final String JOB_QUERY_SIZE = "JOB_QUERY_SIZE";

	// CS_SESSION PARAMETER KEY LIST
	String CS_SESSION_PARAM_KEY_CORE_USER_OID                  = "CORE_USEROID";
	String CS_SESSION_PARAM_KEY_CORE_USER_CODE                 = "CORE_USERNAME";
	String CS_SESSION_PARAM_KEY_CORE_USER_TYPE                 = "CORE_USER_TYPE";
	String CS_SESSION_PARAM_KEY_CORE_USER_FULLNAME             = "CORE_FULLNAME";
	String CS_SESSION_PARAM_KEY_CORE_DOMAIN                    = "CORE_DOMAIN";
	String CS_SESSION_PARAM_KEY_CORE_INSTANCE_ID               = "CORE_INSTANCE_ID";
	String CS_SESSION_PARAM_KEY_CORE_ENVIRONMENT               = "CORE_ENVIRONMENT";
	String CS_SESSION_PARAM_KEY_CORE_ORGANIZATION_ID           = "CORE_ORGANIZATION_ID";
	String CS_SESSION_PARAM_KEY_CORE_ORGANIZATION_TITLE        = "CORE_ORGANIZATION_TITLE";
	String CS_SESSION_PARAM_KEY_CORE_ORGANIZATION_CLASS   	   = "CORE_ORGANIZATION_CLASS";
	String CS_SESSION_PARAM_KEY_CORE_CORE_RC                   = "CORE_RC";
	String CS_SESSION_PARAM_KEY_CORE_CORE_SIGN                 = "CORE_SIGN";
	String CS_SESSION_PARAM_KEY_CORE_UST_ORGANIZATION_ID	   = "CORE_UST_ORGANIZATION_ID";
	String CS_SESSION_PARAM_KEY_CORE_ENVIRONMENT_DESC		   = "CORE_ENVIRONMENT_DESC";
	String CS_SESSION_PARAM_KEY_CORE_BUTTONSET_COLOR		   = "CORE_BUTTONSET_COLOR";

	// ACCESS_CONTROL_ASK_FOR_PRIVILAGE PARAMETER KEY LIST
	String PRIVILAGE_PARAM_KEY_USER_CODE = "USER_CODE";
	String PRIVILAGE_PARAM_KEY_USER_CODE_OID = "USER_CODE_OID";
	String PRIVILAGE_PARAM_KEY_MBR_ID = "MBR_ID";
	String PRIVILAGE_PARAM_KEY_MBR_ID_OID = "MBR_ID_OID";
	String PRIVILAGE_PARAM_KEY_MSG_TYPE = "MSG_TYPE";
	String PRIVILAGE_PARAM_KEY_MSG_PURPOSE = "MSG_PURPOSE";
	String PRIVILAGE_PARAM_KEY_AUTH_ID_OID = "AUTH_ID_OID";
	
	// For Balance log operations
	String BALANCE_LOG_SP_KEY = "BALANCE_LOG_SP_KEY";
	String BALANCE_LOG_LIST_KEY = "BALANCE_LOG_LIST_KEY";
	// RP414
	String HATALI = "0";
	String HATASIZ = "1";

	// TH100 CSV
	String TH100_CSV_ADD = "E";
	String TH100_CSV_DELETE = "S";

	// Raporlardaki query limitini aktif eden parametre
	public static final String MAX_ZIP_QUERY_SIZE_ENABLED = "MAX_ZIP_QUERY_SIZE_ENABLED";

	// Instruction Code

	public static final String ELLDH = "ELLDH";
	
	String SP_PARAM_MAX_QUERY_COUNT  = "MAX_QUERY_COUNT";

	String PURPOSE_BATCH_MF = "BATCH_TRADE";

	// Cumhurbaşkanlığı ofisi mbr id
	public static final String CMBFO = "CMBFO";
	
	public static final String TVS_NOTIF_PARAM = "TVS_NOTIF_PARAM";

	public static final String FILE_EXTENSION_XML = ".xml";
	public static final String FILE_EXTENSION_PDF = ".pdf";
	public static final String FILE_EXTENSION_ZIP = ".zip";
	public static final String FILE_EXTENSION_CSV = ".csv";

	public static final String ACCOUNT_NO_4084_16_1       = "4084-16-1";
	public static final String ACCOUNT_NO_4084_19_1       = "4084-19-1";
	public static final String ACCOUNT_NO_4084_16YP_10101 = "4084-16YP-10101";
	public static final String ACCOUNT_NO_4084_16YP_10120 = "4084-16YP-10120";
	
	public static final String SEQ_INSTRUCTION_ID = "SEQ_INSTRUCTION_ID";

	/// Mesaj 
	public static final String PROCESS_SUCCESS_MSG = "İşleminiz başarıyla gerçekleştirilmiştir.";
	public static final String PROCESS_NOT_FIND = "Onaylanacak işlem bulunamadı.";
	
	public static final  String SUCCESS_MSG = "0000";
	
	public static final String EMPTY = "";
	
	// Elus Trade Documentation Durum Kodları
	
	// US95(createElusTradeDocument) - ELUS ten gelen requestin kaydedildikten sonra durumu.
	public static final String ELUS_TRADE_DOC_REQUEST_INSERT = "1";
	// US96(elusTradeDocumentCreatePdf) - Çalışacak periyodik işlem ve pdf dosya oluştuktan sonraki durumu.
	public static final String ELUS_TRADE_DOC_CREATE_PDF_PERIODIC_PROCESS = "2";
	// US97(updateElusTradeDocumentRequestXml) - Request Xml in güncellenip pdf dosyası tekrardan oluşturulduktan sonraki durumu.
	public static final String ELUS_TRADE_DOC_UPDATE_REQUEST_XML_AND_CREATE_PDF = "3";
	// US98 (sendElusTradeDocumentWithPdfToUlak) - Oluşan dosyaların ilgili kişilere email ile iletilmesi durumu. Ulak entegrasyonu.
	public static final String ELUS_TRADE_DOC_PDF_SEND_EMAIL = "4";
	// US99 (putFtpElusTradeDocument) - Dosyalar başarılı şekilde mail olarak gittikten sonra pdf dosyasının ftp ye konması.
	public static final String ELUS_TRADE_DOC_PUT_FTP_PDF = "5";

	// Content Types for Servlets
	public static final String CONTENT_TYPE_TEXT = "text/html; charset=utf-8";
	public static final String CONTENT_TYPE_JSON = "application/json; charset=UTF-8";

	// QueryBatchResult.java | Zabbix rest servisi için
	public static final String GENERAL_PARAM_QUERY_BATCH_RESULT_DURATION_LIMIT = "QUERY_BATCH_RESULT_DURATION_LIMIT";
	// DeadQueueMessageWS.java | Zabbix rest servisi için
	public static final String GENERAL_PARAM_QUERY_DEAD_QUEUE_MESSAGES_DURATION_LIMIT = "QUERY_DEAD_QUEUE_MESSAGES_DURATION_LIMIT";
	

	
	public static final String MSG_CHANNEL_STR_ZABBIX ="ZABBIX";
	
	public static final String MSG_CHANNEL_ULAK ="ULAK";

	
	public static final String DUMMY_HEALTH_CHECK_JSON_MESSAGE = "{\"status\":\"UP\",\"db\":[%s]}";
	
	public static final String DUMMY_HEALTH_CHECK_DB_JSON_MESSAGE = "{\"name\":\"%s\",\"status\": \"%s\"}";
	
	
	public static final String TURIB = "TURIB";
	public static final String TRTURIB = "TRTURIB";
	public static final String TRTURIS = "TRTURIS";
	
	public static final String REST = "REST";
	public static final String SOAP = "SOAP";
	
	public static final String POST = "POST";

	public static final String KT_PROCESS_TO_END_AUTH_FLAG = "1";
	
	public static final String PROCESS_TYPE_NO_OR_NULL_STATUS = "N";
	
	public static final String HA50_SAVE_PUBLIC_OFFER_TRANSFER_FILE_CSV = "PUBOFF_TRANS_FILE_ENTRY";
	public static final String HA52_PUBOFF_TRANS_FILE_BATCH_CSV 		= "PUBOFF_TRANS_FILE_BATCH_CSV";

	public static final String BBSAC = "BBSAC";
	public static final String BBALC = "BBALC";
	public static final String TETEH = "TETEH";
	
	public String GENERAL_PARAM_TVS_TTD_PTP_POOL_ACCOUNT_NUMBER = "TVS_TTD_PTP_POOL_ACCOUNT_NUMBER";
	public String GENERAL_PARAM_TVS_TTTEH_SUB_ADD_DEF = "TVS_TTTEH_SUB_ADD_DEF";
	
	public static final String SELLER = "Seller";
	public static final String BUYER  = "Buyer";
	
	public static final String APPLICATION_DESKTOP = "D";
	
	public static final String SEQ_EC_ISIN_DETAIL_ID="SEQ_EC_ISIN_DETAIL_ID";
	public static final String SEQ_EC_BRANCH_SUSPENDED_DATES_ID = "SEQ_EC_BRANCH_SUSPENDED_DATES_ID";
	public static final String SEQ_EC_INV_GROSS_PRE_ORDERS_ID = "SEQ_EC_INV_GROSS_PRE_ORDERS_ID";
	public static final String SEQ_EC_TRADE_ORDERS_ID = "SEQ_EC_TRADE_ORDERS_ID";
	
	// Internationalization messages (I18N)
	public static final String I18N_FILE_DOWNLOADED 		  = "FILE_DOWNLOADED";
	public static final String I18N_MESSAGE_RECORDED 		  =	"MESSAGE_RECORDED";
	public static final String I18N_MESSAGE_RECORDED_WITH_MSG = "MESSAGE_RECORDED_WITH_MSG";
	public static final String I18N_SUCCESS_TRANSACTION 	  = "SUCCESS_TRANSACTION";
	public static final String I18N_US30_CANCEL 	  		  = "US30_CANCEL";
	public static final String I18N_US06_SUCCESS 		      = "US06_SUCCESS";
	
	public static final String IP_CONNECTION_TYPE_TURIB_RPOD   = "TRB";
	public static final String IP_CONNECTION_TYPE_TURIB_TEST   = "TRB_TEST";
	
	public static final String KAYIT_BULUNAMADI  = "Kayıt Bulunamadı";
	public static final String PORTFOLIO_MNG_AUTH  = "PORTFOLIO_MNG_AUTH";
	public static final String PUBLIC_OFFERING_AUTH  = "PUBLIC_OFFERING_AUTH";
	public static final String MARGIN_TRADING_PERM  = "MARGIN_TRADING_PERM";
	
	public static final String ADDRESS_TYPE_HOME = "H";
	public static final String ADDRESS_TYPE_WORK = "W";
	
	public static final String ADDRESS_TYPE_1 = "1";
	public static final String ADDRESS_TYPE_2 = "2";
	public static final String ADDRESS_TYPE_3 = "3";
	
	public static final String POTENTIAL_TYPE_9 = "9";
	
	public static final String MALIYE_TAX_NO = "TAX_NO";
	public static final String SIRKET_TURU = "SIRKET_TURU";
	public static final String FAAL_TERK_BILGISI = "FAAL_TERK_BILGISI";
	public static final String BABA_ADI = "BABA_ADI";
	public static final String ADI = "ADI";
	public static final String SOYADI = "SOYADI";
	public static final String ISE_BASLAMA_TARIHI = "ISE_BASLAMA_TARIHI";
	public static final String ISI_BIRAKMA_TARIHI = "ISI_BIRAKMA_TARIHI";
	public static final String POTANSIYEL_MI = "POTANSIYEL_MI";
	public static final String VD_KODU = "VD_KODU";
	public static final String VERGI_NO = "VERGI_NO";
	public static final String VD_ADI = "VD_ADI";
	public static final String ADDRESS_LIST = "ADDRESS_LIST";
	public static final String CADDE_SOKAK = "CADDE_SOKAK";
	public static final String MAHALLE_SEMT = "MAHALLE_SEMT";
	public static final String KAPI_NO = "KAPI_NO";
	public static final String DAIRE_NO = "DAIRE_NO";
	public static final String ILCE_ADI = "ILCE_ADI";
	public static final String IL_KODU = "IL_KODU";
	public static final String ADDRESS_TYPE = "ADDRESS_TYPE";
	public static final String MESLEK_BILGISI = "MESLEK_BILGISI";
	public static final String MESLEK_ADI = "MESLEK_ADI";
	public static final String MESLEK_KODU = "MESLEK_KODU";
	
	public static final String MALIYE_SOAP_URL = "MALIYE_SOAP_URL";
	public static final String MALIYE_SERVICE_URL = "MALIYE_QUERY_URL";
	public static final String MALIYE_QUERY_TEMPLATE = "MALIYE_TEMPLATE";
	public static final String MALIYE_CONNECTION_TIME_OUT = "CONNECTION_TIME_OUT_FOR_GIB";
	public static final String MALIYE_REST_SERVICE_URL = "MALIYE_QUERY_REST_URL";
	public static final String OI_MALIYE_GIB_QUERY_FLAG = "OI_MALIYE_GIB_QUERY_FLAG";
	
	public static final String BALANCE_1 = "0.000";
	public static final String BALANCE_2 = "999999999999999.000";
	
	public static final String SS70_STORAGE_DATE_SEC_TYPE_EXCEPTION = "SS70_STORAGE_DATE_SEC_TYPE_EXCEPTION";

	public static final String FON_SEC_TYPE_CODES = "FON_SEC_TYPE_CODES";

	
	public static final String NATION_DOMESTIC = "D";
	public static final String NATION_FOREIGN = "R";
	
	public static final String IDTYPE_REAL = "R";
	public static final String IDTYPE_LEGAL = "L";
	public static final String IDTYPE_FUND = "F";
	public static final String IDTYPE_TRUST = "T";
	public static final String IDTYPE_OTHER = "O";
	
	public static final String CUSTODY_TYPE_K = "K";
	public static final String ONE = "1";
	public static final String ZERO = "0";
	public static final String EKLE  = "E";
	public static final String SILME = "S";
	public static final String SINIRLI_NITELIKLI_YATIRIMCI = "G";
	
	//MASAK Services
	public static final String MSK_MEMBER_CODE 					= "memberCode";
	public static final String MSK_ACCOUNT_NUMBER 				= "accountNumber";
	public static final String MSK_REPORT_START_DATE 			= "reportStartDate";
	public static final String MSK_REPORT_END_DATE 				= "reportEndDate";
	public static final String MSK_MEMBER_TITLE					= "memberTitle";
	public static final String MSK_ACC_BALANCES 				= "ACC_BALANCES";
	public static final String MSK_SUB_ACC_NO 					= "subAccNo";
	public static final String MSK_ACC_BALANCE_DETAILS 			= "ACC_BALANCE_DETAILS";
	public static final String MSK_TRANSACTION_DETAILS 			= "TRANSACTION_DETAILS";
	public static final String MSK_EXCH_CODE 					= "exchCode";
	public static final String MSK_GROUP_CODE					= "groupCode";
	public static final String MSK_ISIN 						= "isin";
	public static final String MSK_ISIN_DESC 					= "isinDesc";
	public static final String MSK_PREV_DAY_BALANCE 			= "prevDayBalance";
	public static final String MSK_SEC_ADD_DEF_CODE 			= "secAddDefCode";
	public static final String MSK_AMOUNT 						= "amount";
	public static final String MSK_TRANS_TIME 					= "transTime";
	public static final String MSK_TRANS_ACC_NO 				= "transAccNo";
	public static final String MSK_TRANS_DATE 					= "transDate";
	public static final String MSK_TRANS_MBR_CODE 				= "transMbrCode";
	public static final String MSK_ENDING_BALANCE 				= "endingBalance";
	public static final String MSK_CLOSING_PRICE 				= "price";
	public static final String MSK_SEND_RCV_FLAG 				= "sendRcvFlag";
	public static final String MSK_IDENTITY_NUMBER 				= "identityNumber";
	public static final String MSK_INV_NAME 					= "invName";
	
	
	public static final String COMM_TYPE_Y 						= "Y";
	public static final String COMM_TYPE_N 						= "N";
	public static final String COMM_TYPE_EVET 					= "EVET";
	public static final String COMM_TYPE_HAYIR 					= "HAYIR";
	
	//BIST Online
	public static final String QUERY_TYPE_1 					= "1";
	public static final String QUERY_TYPE_2 					= "2";
	public static final String QUERY_TYPE_3 					= "3";
	public static final String QUALIFIED_INVESTOR 				= "Y";
	
	//MKS4 Constants
	
	// MKS4 Login
	public static final String GP_MKS4_LOGIN_SERVICE_URL = "MKS4_LOGIN_SERVICE_URL";
	public static final String GP_MKS4_LOGIN_SECRET_KEY  = "MKS4_LOGIN_SECRET_KEY";
	public static final String GP_MKS4_LOGIN_SERVICE_CONN_TIMEOUT  = "MKS4_LOGIN_SERVICE_CONN_TIMEOUT";
	public static final String GP_MKS4_LOGIN_SERVICE_READ_TIMEOUT  = "MKS4_LOGIN_SERVICE_READ_TIMEOUT";
	//MKS4 Cache Refresh
	public static final String GP_MKS4_CACHE_REFRESH_SERVICE_URL = "MKS4_CACHE_REFRESH_SERVICE_URL";
	public static final String GP_MKS4_CLEAR_SERVICE_CACHE_URL = "MKS4_CLEAR_SERVICE_CACHE_URL";
	public static final String PARAM_INPUT_OBJECT = "INPUT_OBJECT";
	
	public static final String MESSAGE_STATUS_QUERY = "messageStatusQuery";
	public static final String MESSAGE_QUERY = "messageQuery";
	public static final String AUTH = "auth";
	
	public static final String MBR_CODES_FOR_TURIBSERVICES = "MBR_CODES_FOR_TURIBSERVICES";
	public static final String TURIB_TVP = "TURIB(TVP)";
	
	public static final String MEMBER_DETAIL_WAREHOUSE_INFO = "warehouseInfo";
	public static final String MEMBER_DETAIL_MEMBER_CONTACT_INFO = "memberContactInfo";
	public static final String MEMBER_DETAIL_MEMBER_ADDRESS_INFO = "memberAddressInfo";
	public static final String MEMBER_DETAIL_LICENCE_INFO = "licenceInfo";
	public static final String MEMBER_DETAIL_BRANCH_INFO_LIST = "branchInfoList";
	public static final String MEMBER_DETAIL_IGNORED_LIST_TAG = "IGNORED_LIST_TAG";
	public static final String MEMBER_DETAIL_BRANCH_INFO = "branchInfo";
	public static final String MEMBER_DETAIL_ADDRESS_INFO = "addressInfo";
	public static final String MEMBER_DETAIL_COUNTY_CODE = "countyCode";
	public static final String MEMBER_DETAIL_ADDRESS = "address";
	public static final String MEMBER_DETAIL_CITY_CODE = "cityCode";
	public static final String MEMBER_DETAIL_CONTACT_INFO = "contactInfo";
	public static final String MEMBER_DETAIL_PHONE = "phone";
	public static final String MEMBER_DETAIL_EMAIL = "email";
	
	public static final String MKS3 = "MKS3";
	
	public static final List<String> EXCLUDED_SENDER = Collections.unmodifiableList(Arrays.asList("MKKEHACIZ"));
	
}