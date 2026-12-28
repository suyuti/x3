package tr.com.mkk.oi.util;

public class ServletConstants {

	/**
	 * Default content type: text/html; charset=UTF-8
	 */
	public static final String CONTENT_TYPE = "text/html; charset=UTF-8";

	/** log channel, DataPower */
	public static final String CHN_DP = "DP";

	/** return code for success */
	public static final String RETURN_CODE_SUCCESS = "0";
	/** return code for error */
	public static final String RETURN_CODE_ERROR = "1";

	/** namespace for oi logger unit xml messages */
	public static final String NS_OILOGGER = "http://ws.mkk.com.tr/schemas/OILogger";

	public static final String ERR_NONE = "OI000";
	public static final String ERR_GENERIC = "OI001";
	public static final String ERR_CONFIG = "OI050";

	// MessageQuery specific codes //
	public static final String ERR_MQ_NOMESSAGE = "OI040";
	public static final String ERR_MQ_NORESPONSE = "OI041";
	public static final String ERR_MQ_MQERROR = "OI042";
	public static final String ERR_MQ_RQERROR = "OI043";

	// return/error code descriptions //
	// below are also defined on DataPower
	public static final String ERRDESC_NONE = "No error.";
	public static final String ERRDESC_GENERIC = "Generic Error!";
	public static final String ERRDESC_CONFIG = "Configuration error.";

	// MessageQuery specific descs //
	public static final String ERRDESC_MQ_NOMESSAGE = "Found no messages!";
	public static final String ERRDESC_MQ_NORESPONSE = "Found no responses!";
	public static final String ERRDESC_MQ_MQERROR = "Message query resulted in error!";
	public static final String ERRDESC_MQ_RQERROR = "Response query resulted in error!";
}