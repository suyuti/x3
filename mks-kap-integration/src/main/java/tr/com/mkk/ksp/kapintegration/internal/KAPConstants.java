package tr.com.mkk.ksp.kapintegration.internal;

import org.jaxen.SimpleNamespaceContext;

import tr.com.mkk.ksp.common.intface.KSPConstants;

/**
 * @author merden
 *
 */
public class KAPConstants implements KSPConstants {

	public static final SimpleNamespaceContext kapNSContext;

	static {
		kapNSContext = new SimpleNamespaceContext();
		kapNSContext.addNamespace("types", "http://kap.mkk.com.tr/schema/types");
		kapNSContext.addNamespace("ns2", "http://kap.mkk.com.tr/schema/Mkk");
		kapNSContext.addNamespace("soap", "http://schemas.xmlsoap.org/soap/envelope/");
	}

	/** message fetched from KAP system */
	public static final String KAPMSG_STAT_SUCCESSFUL = "MT";
	/** one or more of the attachments couldn't be downloaded */
	public static final String KAPMSG_STAT_ATTNOTDOWNLODED = "EI";
	/** one or more of the attachments couldn't be downloaded */
	public static final String KAPMSG_STAT_ERRONEOUS = "MH";
	/** message not validate */
	public static final String KAPMSG_ISIN_NOT_DEFINEINMKS = "D";
	/** message not validate */
	public static final String KAPMSG_NOT_VALIDATE = "F";
	/** message not transfered */
	public static final String NOT_TRANSFERRED = "N";
	/** message successfully sent to Portal */
	public static final String TRANSFERRED = "Y";
	/** message cannot be trasferred to Portal */
	public static final String TRANSFER_ERRONEOUS = "E";
	/** ca message not received from KAP system yet */

	public static final String PACKAGE_TYPE_ODA = "ÖDA";
	public static final String PACKAGE_TYPE_MT = "MT";
	public static final String PACKAGE_TYPE_DG = "DG";
	public static final String PACKAGE_TYPE_DUY = "DUY";
	public static final String PACKAGE_TYPE_DIGER = "DIGER";

	/**
	 * Yatirimci Bildirim Kanallari Kodlari
	 */
	public static final String CHANNEL_EMAIL = "EMAIL";
	public static final String CHANNEL_SMS = "SMS";
	public static final String CHANNEL_APHONE = "APHONE";

	public static final String CHANNEL_CODE_EMAIL = "E";
	public static final String CHANNEL_CODE_SMS = "S";

	public static final String KAPMSG_STAT_FINISHED = "OK";
	public static final String KAPMSG_STAT_RECEIVED = "GR";
	public static final String KAPMSG_STAT_PARTIAL_ERROR = "HH";
	public static final String KAPMSG_STAT_ERROR = "HT";

	public static final String KAP4_USERNAME = "KAPUSER";
	public static final String KAP4_MEMBER = "MKK";

	public static final String KAP4_GENERIC_MESSAGE_PUPOSE = "KAP4_GENERIC_MESSAGE_PUPOSE";
	public static final String KAP4_PURPOSE_PROCESS_EXCEPTION = "KAP4_PURPOSE_PROCESS_EXCEPTION";

	public static final String GENERAL_PARAM_KAP4_WEBSERVICE_URL = "KAP4_WEBSERVICE_URL";
	public static final String GENERAL_PARAM_KAP4_GET_NEXT_NEWS_BY_TYPE_TEMPLATE = "KAP4_GET_NEXT_NEWS_BY_TYPE_TEMPLATE";
	public static final String GENERAL_PARAM_KAP4_GET_RU_INFO_SWIFT_DETAIL_TEMPLATE = "KAP4_GET_RU_INFO_SWIFT_DETAIL_TEMPLATE";
	public static final String GENERAL_PARAM_KAP4_INITIAL_DISCLOSURE_ID = "KAP4_INITIAL_DISCLOSURE_ID";

	public static final String RESPONSE_CODE_MESSAGE_GENERIC_ERROR = "WS001";
	public static final String RESPONSE_CODE_MESSAGE_NOT_FOUND = "WS002";

	public static final String KAP_SENDER_REF_PREFIX = "KAP_";
	public static final String SEQUENCE_KAP_SENDER_REFERENCE = "SEQ_KAP_SENDER_REFERENCE";
	public static final String DISCLOSURE_TYPE_CA = "CA";
	public static final String FILE_TYPE = "data";

	public static final String SUB_EVENT_TYPE_CASH_PROFIT_SHARE = "NKP";
	public static final String SUB_EVENT_TYPE_CAPITAL_DESCREASE = "SAZ";
	public static final String SUB_EVENT_TYPE_CAPITAL_INCREASE_WITH_PRICE = "BDLRUC";
	public static final String SUB_EVENT_TYPE_CAPITAL_INCREASE_WITHOUT_PRICE = "BDLSZ";
	public static final String SUB_EVENT_TYPE_REMOVAL_FROM_PARTNERSHIP = "OCSH";

	// Borsa Islemleri
	public static final String SUB_EVENT_TYPE_BIST_CAPITAL_DESCREASE = "BIST_SAZ";
	public static final String SUB_EVENT_TYPE_BIST_CAPITAL_INCREASE_WITH_PRICE = "BIST_BDLRUC";
	public static final String SUB_EVENT_TYPE_BIST_CAPITAL_INCREASE_WITHOUT_PRICE = "BIST_BDLSZ";

	public static final String PURPOSE_CAPITAL_DECREASE = "KAP_SERMAYE_AZALTIM";
	public static final String PURPOSE_CAPITAL_INCREASE_WITH_PRICE = "KAP_BEDELLI";
	public static final String PURPOSE_CAPITAL_INCREASE_WITHOUT_PRICE = "KAP_BEDELSIZ";
	public static final String PURPOSE_CAPITAL_INCREASE_WITHOUT_PRICE_CANCEL = "KAP_BEDELSIZ_IPTAL";
	public static final String PURPOSE_CAPITAL_INCREASE_WITHOUT_PRICE_FROM_DIVIDENT = "KAP_BEDELSIZ_TEMETTU";
	public static final String PURPOSE_CAPITAL_INCREASE_WITHOUT_PRICE_FROM_INTERNAL_RESOURCE = "KAP_BEDELSIZ_ICKAYNAK";
	public static final String PURPOSE_DIVIDEND = "KAP_TEMETTU";
	public static final String PURPOSE_LOT_CONVERSION = "KAP_PAY_DONUSUM";
	public static final String PURPOSE_REMOVAL_FROM_PARTNERSHIP = "KAP_ORTAKLIKTAN_CIKARMA";

	// Borsa Islemleri
	public static final String PURPOSE_BIST_DIVIDENT = "KAP_BIST_TEMETTU";
	public static final String PURPOSE_BIST_CAPITAL_DECREASE = "KAP_BIST_SERMAYE_AZALTIM";
	public static final String PURPOSE_BIST_CAPITAL_INCREASE_WITH_PRICE = "KAP_BIST_BEDELLI";
	public static final String PURPOSE_BIST_CAPITAL_INCREASE_WITHOUT_PRICE = "KAP_BIST_BEDELSIZ";

	public static final String MESSAGE_TYPE_RIGHT_USING = "HK";
	public static final String MESSAGE_TYPE_LOT_CONVERSION = "BP";
	public static final String MESSAGE_TYPE_GENERAL_ASSEMBLY = "GK";

	public static final String SUB_EVENT_TYPE_SEPERATOR = ",";
	public static final String ISIN_SEPERATOR = ",";
	public static final String KAP_MESSAGE_RESULT_PART_SEPERATOR  = "~";
	public static final String KAP_MESSAGE_RESULT_VALUE_SEPERATOR = "¬";
	public static final String KAP_MESSAGE_RESULT_COMBO_SEPERATOR = "#";

	// KAP Message to SP Constants
	public static final String KAP_CA_MESSAGE_XSLT_TEMPLATE = "KAP_CA_MESSAGE_XSLT";
	public static final String KAP_CA_MESSAGE_SPA_XSLT_TEMPLATE = "KAP_CA_SPA_MESSAGE_XSLT";

	public static final String KAP_PAYMENT_TYPE_CASH = "P";

	public static final String PURPOSE_KAP_REPROCESS_MESSAGE = "KAP_REPROCESS_MESSAGE";

	public static final String SWIFT_PROCESS_REF_START_VALUE = "TR";
	public static final String SEQ_SWIFT_PROCESS_REF_KAP = "SEQ_SWIFT_PROCESS_REF_KAP";
	public static final String SEQ_MKK_SWIFT_SEND_REF = "MKK_SWIFT_SEND_REF";

	public static final String KAP_CANCEL_KEY = "RED";
	public static final String KAP_CANCEL_FIELD_SPK_BASVURU = "SPK_BASVURU_RED";
	public static final String KAP_CANCEL_FIELD_ANA_SOZ_SPK = "ANA_SOZ_SPK_RED";
	
	public static final String GENERAL_PARAM_KAP_MESSAGES_DAYS_BETWEEN_TWO_DATE = "KAP_MESSAGES_DAYS_BETWEEN_TWO_DATE";
}