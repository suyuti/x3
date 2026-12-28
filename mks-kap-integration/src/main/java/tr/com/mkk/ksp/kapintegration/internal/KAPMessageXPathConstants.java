package tr.com.mkk.ksp.kapintegration.internal;

public class KAPMessageXPathConstants {

	public static final String SOAP_BODY_XPATH_EXP = "/soap:Envelope/soap:Body/*";
	public static final String FLAT_DATA_XPATH_EXP = "/soap:Envelope/soap:Body/ns2:GetNextNewsByTypeResponse/ns2:NextNewsByTypeResult/types:flatData";
	public static final String ALL_CONTENT_XPATH_EXP = "/soap:Envelope/soap:Body/ns2:GetNextNewsByTypeResponse/types:Response/*";
	public static final String RESPONSE_COVER_XPATH_EXP = "/soap:Envelope/soap:Body/ns2:GetNextNewsByTypeResponse/ns2:NextNewsByTypeResult/types:Cover/types:MessageInfo/*";
	public static final String SWIFT_PROCESS_REF_XPATH_EXP = "/soap:Envelope/soap:Body/ns2:GetSwiftDetailResponse/ns2:SwiftDetailResult/ns2:swiftProcessRef";
	public static final String DISCLOSURE_ID_XPATH_EXP = "/soap:Envelope/soap:Body/ns2:GetNextNewsByTypeResponse/ns2:NextNewsByTypeResult/types:Cover/types:disclosureId";
	public static final String SENDER_TITLE_XPATH_EXP = "/soap:Envelope/soap:Body/ns2:GetNextNewsByTypeResponse/ns2:NextNewsByTypeResult/types:Cover/types:Sender/types:title";
	public static final String GK_ISIN_LIST_EXP = "/java/object/void[@property='gkIsinList']/object/void']";
	public static final String GK_UNDERLYING_ISIN_LIST_EXP = "/java/object/void[@property='underlyingSecurity']/object/void']";

	public static final String GENERAL_DETAIL_FIELD_PARAM = "generalDetailPropertName";
	public static final String GENERAL_DETAIL_XPATH_EXP = "/java/object/void[lower-case(@property)='" + GENERAL_DETAIL_FIELD_PARAM + "']/*[local-name() != 'label']";
	public static final String GENERAL_DETAIL_COMBO_XPATH_EXP = "/java/object/void[lower-case(@property)='" + GENERAL_DETAIL_FIELD_PARAM + "']/object/void[@property='key']";
	public static final String GENERAL_DETAIL_COMBO_TEXT_XPATH_EXP = "/java/object/void[lower-case(@property)='" + GENERAL_DETAIL_FIELD_PARAM + "']/object/void[@property='text']";

}