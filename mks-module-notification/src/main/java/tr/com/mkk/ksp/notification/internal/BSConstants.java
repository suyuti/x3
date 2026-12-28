package tr.com.mkk.ksp.notification.internal;

public class BSConstants {

	public static final String LANGUAGE_CODE_TR = "TR";
	public static final String LANGUAGE_CODE_EN = "EN";

	public static final String NEWLINE_HTML = "<br><br>";

	public static final String MKKUSER = "MKKUSER";

	public static final String BS30_EMAIL_FROM = "bilgi@mkk.com.tr";

	public static final String PURPOSE_NEW_NOTIF_RULE = "NEW_NOTIF_RULE";
	public static final String PURPOSE_UPDATE_NOTIF_RULE = "UPDATE_NOTIF_RULE";
	public static final String PURPOSE_DELETE_NOTIF_RULE = "DELETE_NOTIF_RULE";

	public static final String PURPOSE_NEW_TEMPLATE = "NEW_TEMPLATE";
	public static final String PURPOSE_UPDATE_TEMPLATE = "UPDATE_TEMPLATE";
	public static final String PURPOSE_DELETE_TEMPLATE = "DELETE_TEMPLATE";

	public static final String PURPOSE_PREP_INV_MESSAGES = "PREP_INV_MESSAGES";
	public static final String PURPOSE_SEND_INV_MESSAGES = "SEND_INV_MESSAGES";

	public static final String PURPOSE_INSERT_NQ = "INSERT_NOTIF_QUEUE";
	public static final String PURPOSE_UPDATE_NQ = "UPDATE_NOTIF_QUEUE";
	public static final String PURPOSE_DELETE_NQ = "DELETE_NOTIF_QUEUE";

	public static final String PURPOSE_ONLINE_BULK_NOTIF_RESULT = "ONLINE_BULK_NOTIF_RESULT";

	public static final String BS62_PURPOSE_PROCESS_OUTGOING_UPDATE_INV_NOTIF_LISTS = "XB_BS62_PROCESS_OUTGOING_UPDATE_INV_NOTIF_LISTS";
	public static final String BS75_PURPOSE_PROCESS_KAP_MESSAGE = "XB_BS75_PURPOSE_PROCESS_KAP_MESSAGE";

	public static final String PURPOSE_CONFIRM_MESSAGE_DELIVERY = "CONFIRM_MESSAGE_DELIVERY";
	public static final String PURPOSE_MSG_FUNCTION_UNDEFINED = "MSG_FUNCTION_UNDEFINED";

	/**
	 * KAP mesaj fonksiyonları
	 */
	public static final String PURPOSE_MT564WITH = "MT564WITH";
	public static final String PURPOSE_MT564REPL = "MT564REPL";
	public static final String PURPOSE_MT564REPL_PRE = "MT564REPL_PRE";
	public static final String PURPOSE_MT564NEWM = "MT564NEWM";
	public static final String PURPOSE_MT564NEWM_MEET = "MT564NEWM_MEET";
	public static final String PURPOSE_MT564REPL_MEET = "MT564REPL_MEET";
	public static final String PURPOSE_MT564WITH_MEET = "MT564WITH_MEET";
	public static final String PURPOSE_MT564NEWM_DVCA_INSTLMNT = "MT564NEWM_DVCA_INSTLMNT";
	public static final String PURPOSE_MT564REPL_DVCA_INSTLMNT = "MT564REPL_DVCA_INSTLMNT";
	public static final String PURPOSE_BS40 = "CONFIRM_MESSAGE_DELIVERY";
	public static final String PURPOSE_BS42 = "MEMBER_TEST_MESSAGE";
	public static final String PURPOSE_BS79 = "XB_BS79_KAP_CA_ADDITION";
	public static final String PURPOSE_KAP_BS86_TRANSFER_CORRECTION = "KAP_BS86_CORRECTION";
	public static final String PURPOSE_KAP_BS84_CANCEL_STEP = "XB_KAP_BS84_CANCEL_STEP";
	public static final String PURPOSE_KAP_BS88_CANCEL_PROCESS = "KAP_BS88_CANCEL_PROCESS";
	public static final String PURPOSE_KAP_CHECK_ZERO = "KAP_CHECK_ZERO";
	public static final String PURPOSE_NACK_BISTECH = "NACK_NASDAQ";

	public static final String PURPOSE_SEND_ANNOUNCEMENT_TO_ULAK = "SEND_ANNOUNCEMENT_TO_ULAK";
	public static final String PURPOSE_SEND_INVESTOR_ANNOUNCEMENT_TO_ULAK = "SEND_INVESTOR_ANNOUNCEMENT_TO_ULAK";

	public static final String ANLIK = "INSTANT";
	public static final String GUNLUK = "DAILY";
	public static final String HAFTALIK = "WEEKLY";

	public static final String SEQ_NOTIF_LIST_REFNO = "SEQ_NOTIF_LIST_REFNO";
	public static final String SEQ_NOTIF_LIST_PREP = "SEQ_NOTIF_LIST_PREP";
	public static final String SEQ_NOTIFICATIONS_PREP = "SEQ_NOTIFICATIONS_PREP";

	/**
	 * Bildirim Kanalları
	 */
	public static final String EMAIL = "EM";
	public static final String SONIC_MESAJ = "ME";
	public static final String ENTEGRASYON = "OI";
	public static final String SWIFT_KANAL = "SW";
	public static final String EMKT_KANAL = "MK";
	public static final String BISTECH_KANAL = "NS";
	public static final String ACL_KANAL = "AC";
	public static final String KAP_KANAL = "KP";


	// Notifikasyon Mesaj durumları
	public static final String NOTIF_SENT = "S";
	public static final String NOTIF_UNSENT = "U";
	public static final String NOTIF_EXCEPTION = "E";
	public static final String NOTIF_ENTRY = "G";
	public static final String NOTIF_QUEUE = "Q";

	public static final String SEND_MAIL_FROM = "mkkbildirim@mkk.com.tr";

	/**
	 * Yatırımcı Bildirim Kanalları Kodları
	 */
	public static final String CHANNEL_EMAIL = "EMAIL";
	public static final String CHANNEL_SMS = "SMS";
	public static final String CHANNEL_APHONE = "APHONE";
	public static final String CHANNEL_PUSH = "PUSH";

	/**
	 * Bildirim yapılacak tipler Üye,Kullanıcı,online entegrasyon,emkt,swift,
	 */
	public static final String MEMBER = "M";
	public static final String USER = "U";
	public static final String ONLINE_ENTEGRATION = "O";
	public static final String KAP = "K";
	public static final String SWIFT = "S";
	public static final String EMKT = "E";
	public static final String ACL = "A";
	public static final String ALL = "ALL";

	/**
	 * Bildirim ikaz çeşitleri
	 */
	public static final String IKAZ1 = "1";
	public static final String IKAZ2 = "2";
	public static final String IKAZ_AKTIF = "A";

	/**
	 * Bildirim Durumları
	 */
	public static final String STAT_GIRIS = "G";
	public static final String STAT_HATALI = "E";
	public static final String STAT_CIFT_BILDIRIM = "D";
	public static final String STAT_KURAL_YOK = "N";
	public static final String STAT_ADRES_BULUNAMADI = "A";

	/**
	 * Yatırımcı Bildirim durumları
	 */
	public static final String INVNOTIF_LIST_KAYIT_ATAMADI = "C";
	public static final String INVNOTIF_MSG_OKEY = "O";


	/**
	 * Onay Şablonları
	 */
	public static final String RT_APPROVE_TEMPLATE_FOR_SMS = "RT_APPROVE_TEMPLATE_FOR_SMS";
	public static final String RT_APPROVE_TEMPLATE_FOR_EMAIL = "RT_APPROVE_TEMPLATE_FOR_EMAIL";

	// ----------------------------------------
	// ANLIK BİLDİRİM SİSTEMİ (ABS) SABİTLERİ
	// ----------------------------------------

	// Genel Parametre Sabitleri
	public static final String GENERAL_PARAM_ABS_MSG_TYPE = "ABS_MSG_TYPE"; // Mesaj
																		// Tipi
																		// kontrolü
																		// için
																		// tanımlanan
																		// parametre
																		// ('AS,RT,...')
	public static final String GENERAL_PARAM_ABS_ACCOUNT_CLASS = "ABS_ACCOUNT_CLASS"; // Hesap
																				// sınıfı
																				// kontrolü
																				// için
																				// tanımlanan
																				// parametre
																				// ('1,2,3...')
	public static final String GENERAL_PARAM_ABS_ISIN_CLASS = "ABS_ISIN_CLASS"; // kıymet
																			// sınıfı
																			// kontrolü
																			// için
																			// tanımlanan
																			// parametre
																			// ('YF,OST,...')
	public static final String GENERAL_PARAM_ABS_ACC_OP_DAY_COUNT = "ABS_ACC_OP_DAY_COUNT"; // işlem
																						// yapma
																						// tarihi
																						// kontrolü
																						// için
																						// tanımlanan
																						// parametre
																						// ('5','0'...)
	public static final String GENERAL_PARAM_ABS_IDENTITY_PARAM = "ABS_IDENTITY_PARAM"; // uyruk+kimlik
																					// tipi
																					// kontorlü
																					// için
																					// tanımlanan
																					// parametre
	public static final String GENERAL_PARAM_ABS_MBR_TYPE = "ABS_MBR_TYPE"; // Üye
																		// statüsü
																		// kontrolü
																		// için
																		// tanımlanan
																		// parametre
																		// ('1,2,3...')
	public static final String GENERAL_PARAM_ABS_TRANS_REASON_TYPE = "ABS_TRANS_REASON_TYPE";
	public static final String GENERAL_PARAM_BS130_PACKAGE_SIZE = "BS130_PACKAGE_SIZE";
	public static final String GENERAL_PARAM_ECAS2_PUSH_NOTIF_PACKAGE_SIZE = "ECAS2_PUSH_NOTIF_PACKAGE_SIZE";
	public static final String GENERAL_PARAM_ECAS1_PUSH_NOTIF_PACKAGE_SIZE = "ECAS1_PUSH_NOTIF_PACKAGE_SIZE";


	// NOTIF_EXEMPTIONS sabitleri
	public static final String REC_STAT_ACTIVE = "A";
	public static final String OP_STAT_APPROVE = "ON";
	public static final String OP_STAT_DELETE_ENTRY = "SG";

	/**
	 * Sms-gateway sabitleri
	 */
	public static final String SMS_GATEWAY_OKUNMADI = "0";
	public static final String SMS_GATEWAY_OKUNDU = "1";
	public static final String SMS_GATEWAY_GONDERILMEDI = "0";
	public static final String SMS_GATEWAY_GONDERILDI = "1";

	public static final String SMS_KEY_GENERATE_FALSE = "0";
	public static final String SMS_KEY_GENERATE_TRUE = "1";

	/**
	 * BS58
	 */
	public static final String ECAS_DUSURULSUN_EVET = "Y";
	public static final String CHANNEL_TYPE_MKK = "1";


	/**
	 * BS14 sabitleri
	 */
	static final String NOTIF_SUBJECT = "MKK-BILDIRIM";

	/**
	 * Takasbank a gönderildikten sonra bildirimin notif_lists tablosundaki ack_stat ı
	 */
	public static final String NOTIF_LIST_IS_UNCONFIRMED = "F";
	public static final String NOTIF_LIST_IS_CONFIRMED = "C";
	public static final String SWIFT_TABLE = "SWIFT_OUT";

	public static final String CHECKED = "1";
	public static final String BS14_XML_VALIDATION = "BS14_XML_VALIDATION";
	public static final String BS14_XML_VALIDATION_FOR_SWIFT = "BS14_XML_VALIDATION_FOR_SWIFT";
	public static final String BS14_XML_VALIDATION_TRUE = "T";
	public static final String BS14_XML_VALIDATION_FOR_SWIFT_TRUE = "T";

	public static final String READ = "1";
	public static final String UNREAD = "0";

	public static final String STATE_READY = "R";

	public static final int NOTIF_RULE_SENKRON = 1;
	public static final int NOTIF_RULE_ASENKRON = 0;

	public static final String PURPOSE_KAP_CA_INCOMING_MESSAGES = "KAP_CA_INCOMING_MESSAGES";

	public static final String XPATH_TVS_NOTIF_ROOT_MSG = "//*[local-name()='RootMsg']/*";
	public static final String TVS_NOTIF_ROOT_MSG_FIELD_TYPE = "Type";
	public static final String TVS_NOTIF_ROOT_MSG_FIELD_FUNCTION = "Function";

	public static final String BS110_ADD_NEW_INV_NOTIF_RULE = "BS110_ADD_NEW_INV_NOTIF_RULE";
	public static final String BS110_UPDATE_INV_NOTIF_RULE = "BS110_UPDATE_INV_NOTIF_RULE";
	public static final String BS110_DELETE_INV_NOTIF_RULE = "BS110_DELETE_INV_NOTIF_RULE";

	public static final String TO_FLAG = "T";
	public static final String FROM_FLAG = "F";
	
	public static final String ECAS1_TYPE = "1";
	public static final String ECAS2_TYPE = "2";
	public static final String ECAS_TYPE_KAP = "K";
	public static final String ECAS_TYPE_FREE = "F";
	
	public static final String OI_ASYNC_SERVICE_RESULT_SYSTEM_ENABLED = "OI_ASYNC_SERVICE_RESULT_SYSTEM_ENABLED";
	
	public static final String OI_ASYNC_SERVICE_MEMBER_LIST = "OI_ASYNC_SERVICE_MEMBER_LIST";
	
	public static final String TVS_INVESTOR_NOTIF_INST_CODES = "TVS_INVESTOR_NOTIF_INST_CODES";
	
}