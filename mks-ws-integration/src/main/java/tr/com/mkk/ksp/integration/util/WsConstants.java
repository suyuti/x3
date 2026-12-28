package tr.com.mkk.ksp.integration.util;

public interface WsConstants {

	public static final String ADUP_ACTIVE = "A";
	public static final String ADUP_EMKT_AL_FILE_DISTINCTION = "D";
	public static final String MKK_CODE_FOR_EMKT = "0806";
	public static final String KAS_ADUP_DATAPOWER_INTEGRATION_URL = "KAS_ADUP_DATAPOWER_INTEGRATION_URL";
	public static final String EMKT_SENDER_REFERENCE = "SEQ_EMKT_SENDER_REFERENCE";
	public static final String KAS_EMKT_DATAPOWER_INTEGRATION_URL = "KAS_DATAPOWER_INTEGRATION_URL";
	public static final String ADUP_HABER_AL_FILE_DISTINCTION = "H";
	public static final String KAS_EMKT_AL_SOAP_TEMPLATE = "KAS_EMKT_AL_SOAP_TEMPLATE";
	public static final String SOAP_ACTION_EMKT_MKK_BILDIRIM = "http://kas.tcmb.gov.tr/services/mkkBildirim";
	public static final String KAS_EMKT_GONDER_KIYMET_AKTARIM_ISLEMI_XML_TEMPLATE = "KAS_EMKT_GONDER_KIYMET_AKTARIM_ISLEMI_XML_TEMPLATE";
	public static final String KAS_EMKT_GONDER_KIYMET_SATIS_IPTAL_ISLEMI_SOAP_TEMPLATE = "KAS_EMKT_GONDER_KIYMET_SATIS_IPTAL_ISLEMI_SOAP_TEMPLATE";
	public static final String KAS_EMKT_GONDER_KIYMET_SATIS_IPTAL_ISLEMI_XML_TEMPLATE = "KAS_EMKT_GONDER_KIYMET_SATIS_IPTAL_ISLEMI_XML_TEMPLATE";
	public static final String KAS_EMKT_GONDER_MESAJ_SAYISI = "1";
	public static final String KAS_EMKT_GONDER_MKK_KIYMET_SATIS_SOAP_TEMPLATE = "KAS_EMKT_GONDER_MKK_KIYMET_SATIS_SOAP_TEMPLATE";
	public static final String KAS_EMKT_GONDER_MKK_KIYMET_SATIS_XML_TEMPLATE = "KAS_EMKT_GONDER_MKK_KIYMET_SATIS_XML_TEMPLATE";
	public static final String KAS_EMKT_GONDERILEN_KIYMET_ISLEM_BILGI_SORGU_SOAP_TEMPLATE = "KAS_EMKT_GONDERILEN_KIYMET_ISLEM_BILGI_SORGU_SOAP_TEMPLATE";
	public static final String KAS_EMKT_KIYMET_BILGI_SORGU_SOAP_TEMPLATE = "KAS_EMKT_KIYMET_BILGI_SORGU_SOAP_TEMPLATE";
	public static final String SOAP_ACTION_EMKT_SORGU = "http://kas.tcmb.gov.tr/services/emktSorgu";
	public static final String KAS_EMKT_KIYMET_RESMIFIYAT_BILGI_SORGU_SOAP_TEMPLATE = "KAS_EMKT_KIYMET_RESMIFIYAT_BILGI_SORGU_SOAP_TEMPLATE";
	public static final String KAS_EMKT_KIYMET_VARLIK_BILGI_SORGU_SOAP_TEMPLATE = "KAS_EMKT_KIYMET_VARLIK_BILGI_SORGU_SOAP_TEMPLATE";
	public static final String BASUB_DATAPOWER_INTEGRATION_URL = "BASUB_DATAPOWER_INTEGRATION_URL";
	public static final String KAS_EMKT_GONDER_KIYMET_AKTARIM_ISLEMI_SOAP_TEMPLATE = "KAS_EMKT_GONDER_KIYMET_AKTARIM_ISLEMI_SOAP_TEMPLATE";
	public static final String SOAP_ACTION_EMKT_GONDER = "http://kas.tcmb.gov.tr/services/emktGonder";
	public static final String KAS_EMKT_KUPON_BILGI_SORGU_SOAP_TEMPLATE = "KAS_EMKT_KUPON_BILGI_SORGU_SOAP_TEMPLATE";
	public static final String KAS_EMKT_MESAJ_SORGU_SOAP_TEMPLATE = "KAS_EMKT_MESAJ_SORGU_SOAP_TEMPLATE";
	public static final String KAS_EMKT_MKK_BILDIRIM_SOAP_TEMPLATE = "KAS_EMKT_MKK_BILDIRIM_SOAP_TEMPLATE";
	public static final String KAS_EMKT_MKK_BILDIRIM_XML_TEMPLATE = "KAS_EMKT_MKK_BILDIRIM_XML_TEMPLATE";
	public static final String KAS_SEND_BRANCH_SOAP_TEMPLATE = "KAS_SEND_BRANCH_SOAP_TEMPLATE";
	public static final String KAS_GET_BRANCH_SOAP_TEMPLATE = "KAS_GET_BRANCH_SOAP_TEMPLATE";
	public static final String RAPORAL_DATAPOWER_INTEGRATION_URL = "RAPORAL_DATAPOWER_INTEGRATION_URL";
	public static final String KAS_MUTABAKATRAPOR_DATAPOWER_INTEGRATION_URL = "KAS_MUTABAKATRAPOR_DATAPOWER_INTEGRATION_URL";
	public static final String KAS_HABER_AL_SOAP_TEMPLATE = "KAS_HABER_AL_SOAP_TEMPLATE";
	public static final String KAS_RAPOR_AL_SOAP_TEMPLATE = "KAS_RAPOR_AL_SOAP_TEMPLATE";
	public static final String SOAP_ACTION_HABER_AL = "http://kas.tcmb.gov.tr/services/haberAl";
	public static final String SOAP_ACTION_EMKT_AL = "http://kas.tcmb.gov.tr/services/emktAl";
	public static final String SOAP_ACTION_RAPOR_AL = "http://ws.mkk.com.tr/schemas/GSRaporServis";
	public static final String SOAP_ACTION_EMKT_MESAJ_SORGU = "http://kas.tcmb.gov.tr/services/mesajSorgu";
	public static final String SOAP_ACTION_SEND_BARANCH = "http://bs.tcmb.gov.tr/services/bankaSubeGuncelle";
	public static final String SOAP_ACTION_GET_BARANCH = "http://bs.tcmb.gov.tr/services/bankaSubeOku";
	public static final String KAS_RESPONSE_SUCCESS_CODE = "K001";
	public static final String CONNECTION_TIME_OUT_FOR_BASUB_INTEGRATION = "CONNECTION_TIME_OUT_FOR_BASUB_INTEGRATION";
	public static final String CONNECTION_TIME_OUT_FOR_KAS = "CONNECTION_TIME_OUT_FOR_KAS";
	public static final String BASUB_CODE = "BASUB";
	public static final String FILE_EXTENSION = ".xml";
	/**
	 * HaberAl mesaj kodları
	 */
	public static final String MesajKodu_HaberGenelAmacliBilgi = "H02";
	public static final String MesajKodu_GunlukAkisBildirimi = "B01";
	public static final String MesajKodu_GunSonuKiymetVarlikBildirimi = "B02";

	public static final String MesajAciklama_HaberGenelAmacliBilgi = "haberGenelAmacliBilgi";
	public static final String MesajAciklama_BildirimGunlukAkisBildirimi = "bildirimGunlukAkisBildirimi";
	public static final String MesajAciklama_BildirimGunsonuDurumRaporu = "bildirimGunsonuDurumRaporu";
	/**
	 * EmktAl mesaj kodları
	 */
	public static final String MesajKodu_EmktKiymetAktarimIslemi = "D06";
	public static final String MesajKodu_EmktDogrudanKiymetAlacaklandirmaIslemi = "D10";
	public static final String MesajKodu_BildirimMKKEmktKiymetIslemiBildirimi = "B85";
	public static final String MesajKodu_BildirimEmktKiymetIslemiBildirimi = "B84";
	public static final String MesajKodu_BildirimEmktHataIptalRedBildirimi = "B83";
	public static final String MesajKodu_BildirimEmktVeriGuncellendiBildirimi = "B86";
	public static final String MesajKodu_BildirimEmktKiymetGeriOdemeBildirimi = "B90";
	public static final String MesajKodu_BildirimEmktFaizGeriOdemeBildirimi = "B91";

	public static final String MesajKodu_KiymetBilgisiSorgusu = "M01";
	public static final String MesajKodu_KuponBilgisiSorgusu = "M02";
	public static final String MesajKodu_KiymetResmiFiyatBilgisiSorgusu = "M03";

	public static final String MesajAciklama_EmktKiymetAktarimIslemi = "emktKiymetAktarimIslemi";
	public static final String MesajAciklama_EmktDogrudanKiymetAlacaklandirmaIslemi = "emktDogrudanKiymetAlacaklandirmaIslemi";
	public static final String MesajAciklama_BildirimEMKTMKKKiymetIslemiBildirimi = "bildirimEMKTMKKKiymetIslemiBildirimi";
	public static final String MesajAciklama_BildirimEMKTKiymetIslemiBildirimi = "bildirimEMKTKiymetIslemiBildirimi";
	public static final String MesajAciklama_BildirimEMKTHataIptalRedBildirimi = "bildirimEMKTHataIptalRedBildirimi";
	public static final String MesajAciklama_BildirimEMKTVeriGuncellendiBildirimi = "bildirimEMKTVeriGuncellendiBildirimi";
	public static final String MesajAciklama_BildirimEMKTKiymetGeriOdemeBildirimi = "bildirimEMKTKiymetGeriOdemeBildirimi";
	public static final String MesajAciklama_BildirimEMKTFaizGeriOdemeBildirimi = "bildirimEMKTFaizGeriOdemeBildirimi";
	
}
