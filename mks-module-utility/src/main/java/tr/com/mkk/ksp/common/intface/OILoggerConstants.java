package tr.com.mkk.ksp.common.intface;

public class OILoggerConstants {
	
	private OILoggerConstants() {};
	
	public static final int MAX_QUERY_COUNT = 10;

	// log types
	public static final String LOG_TYPE_INCOMING_TO_DP  = "1";
	public static final String LOG_TYPE_INCOMING_TO_MKS = "2";
	public static final String LOG_TYPE_RETURN_FROM_MKS = "3";
	public static final String LOG_TYPE_RETURN_FROM_DP  = "4";
	public static final String LOG_TYPE_ERROR           = "E";

	/** return code for success */
	public static final String RETURN_CODE_SUCCESS = "0";
	
	/** return code for error */
	public static final String RETURN_CODE_ERROR = "1";

	/** response sent to client; type 4 log arrived */
	public static final String FLAG_SENT = "S";
	
	/** response not sent to client (yet) */
	public static final String FLAG_UNSENT = "U";

	public static final String FLAG_ERROR = "E";

	public static final String FLAG_UNRECOVERABLE_ERROR = "X";

	/** general return code for client business error */
	public static final String UNSENT_RETURN_CODE = "OI007";

	/** max allowed length of returnDesc (column size) */
	public static final int MAX_LEN_RETURN_DESC = 1024;

	/** namespace for oi logger unit xml messages */
	public static final String NS_OILOGGER = "http://ws.mkk.com.tr/schemas/OILogger";
	
	public static final String CONTENT_TYPE = "text/html; charset=UTF-8";
	
	public static final String GP_OI_SERVICE_NAMES              = "OI_SERVICE_NAMES";
	public static final String GP_TURIB_OI_SERVICE_NAMES        = "TURIB_OI_SERVICE_NAMES";
	public static final String GP_OI_LOG_HANDLER_EXECUTION_TYPE = "OI_LOG_HANDLER_EXECUTION_TYPE";
	
	public static final String EXECUTION_TYPE_ASYNC = "1";
}