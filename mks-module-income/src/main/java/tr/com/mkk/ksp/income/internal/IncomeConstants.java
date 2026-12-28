package tr.com.mkk.ksp.income.internal;

public class IncomeConstants {

	// INCOME PURPOSE Definitions
	public static final String PURPOSE_NEW = "NEW_INCOME_DEF";
	public static final String PURPOSE_UPDATE = "UPDATE_INCOME_DEF";
	public static final String PURPOSE_DELETE = "DELETE_INCOME_DEF";
	public static final String PURPOSE_APPROVE = "APPROVE_INCOME_DEF";
	public static final String PURPOSE_CANCEL = "CANCEL_INCOME_DEF";
	public static final String COMM_DIFF_ADJUSTMENT_ENTRY = "COMM_DIFF_ADJUSTMENT_ENTRY";
	public static final String COMM_DIFF_ADJUSTMENT_APPROVE = "COMM_DIFF_ADJUSTMENT_APPROVE";


	static final String COMM_TYPE_AMOUNT = "AMOUNT";
	static final String COMM_TYPE_RATIO = "RATIO";
	

	// INCOME STATUS Codes
	public static final String OP_STAT_FIRST_ENTRY = "GR";
	public static final String OP_STAT_UPDATE_ENTRY = "GN";
	public static final String OP_STAT_DELETE_ENTRY = "SG";
	public static final String OP_STAT_CANCEL_FIRST_ENTRY = "GI";
	public static final String OP_STAT_CANCEL_UPDATE_ENTRY = "IG";
	public static final String OP_STAT_CANCEL_DELETE_ENTRY = "SI";
	public static final String OP_STAT_APROVE = "ON";
	public static final String OP_STAT_APROVE_DELETE_ENTRY = "SO";

	public static final String OPEN_CLOSE_FLAG = "H";

	public static final String STATUS_INSERT = "I";
	public static final String STATUS_DELETED = "D";

	static final String TC_NORMAL = "G";

	static final String TC_ERROR = "E";

	static final String INCOME_INSERT_TYPE_CSV = "CSV";
	static final String INCOME_INSERT_TYPE_GENEX = "GENEX";

	static final String months = "'',OCAK,ŞUBAT,MART,NİSAN,MAYIS,HAZİRAN,TEMMUZ,AĞUSTOS,EYLÜL,EKİM,KASIM,ARALIK";

	public static final String GE26_PURPOSE_DELETE_INC_INST_REL = "DELETE_INC_INST_REL";
	public static final String GE26_PURPOSE_NEW_INC_INST_REL = "NEW_INC_INST_REL";
	public static final String GE27_PURPOSE_APPROVE_INC_INST_REL = "APPROVE_INC_INST_REL";
	public static final String GE27_CANCEL_INC_INST_REL = "CANCEL_INC_INST_REL";
	public static final String GE17_NEW_INCOME_EXEMPT_SECTYPE = "NEW_INCOME_EXEMPT_SECTYPE";
	public static final String GE17_DELETE_INCOME_EXEMPT_SECTYPE = "DELETE_INCOME_EXEMPT_SEC_TYPE";
	public static final String GE17_APPROVE_INCOME_EXEMPT_SECTYPE = "APPROVE_INCEXP_SECTYPE";
	public static final String GE17_CANCEL_INCOME_EXEMPT_SECTYPE = "CANCEL_INCEXP_SECTYPE";

	public static final String PROCESS_APPROVE = "ON";
	public static final String PROCESS_CANCEL = "IP";
	public final static String PURPOSE_NEW_SEGMENT = "NEW_INCOME_SEGMENT";
	public final static String PURPOSE_UPDATE_SEGMENT = "UPDATE_INCOME_SEGMENT";
	public final static String PURPOSE_DELETE_SEGMENT = "DELETE_INCOME_SEGMENT";
	public final static String PURPOSE_APPROVE_SEGMENT = "APPROVE_INCOME_SEGMENT";
	public final static String PURPOSE_CANCEL_SEGMENT = "CANCEL_INCOME_SEGMENT";

	public static final String EXEMPT_TYPE_MEMBER = "MBR";
	public static final String EXEMPT_TYPE_ACC_CLASS = "CLASS";
	public static final String EXEMPT_TYPE_ACC = "ACC";
	public static final String EXEMPT_TYPE_SECURITY = "SEC";
	public static final String EXEMPT_TYPE_REGISTRY = "REG";

	public static final String OP_STAT_GR = "GR";
	public static final String OP_STAT_SG = "SG";
	public static final String OP_STAT_ON = "ON";
	public static final String OP_STAT_SO = "SO";
	public static final String OP_STAT_SI = "SI";
	public static final String OP_STAT_IG = "IG";
	public static final String OP_STAT_IP = "IP";
	public static final String OP_STAT_U = "U";
	public static final String OP_STAT_H = "H";

	public static final String PURPOSE_APPROVE_INCEXP_MBRS = "APPROVE_INCEXP_MBRS";
	public static final String PURPOSE_CANCEL_INCEXP_MBRS = "CANCEL_INCEXP_MBRS";
	public static final String PURPOSE_APPROVE_INCEXP_ACCCLASS = "APPROVE_INCEXP_ACCCLASS";
	public static final String PURPOSE_CANCEL_INCEXP_ACCCLASS = "CANCEL_INCEXP_ACCCLASS";
	public static final String PURPOSE_APPROVE_INCEXP_ISINMICS = "APPROVE_INCEXP_ISINMICS";
	public static final String PURPOSE_CANCEL_INCEXP_ISINMICS = "CANCEL_INCEXP_ISINMICS";
	public static final String PURPOSE_APPROVE_INCEXP_ACC = "APPROVE_INCEXP_ACC";
	public static final String PURPOSE_CANCEL_INCEXP_ACC = "CANCEL_INCEXP_ACC";
	public static final String PURPOSE_APPROVE_INCEXP_ACC_AND_INV = "APPROVE_INCEXP_ACC_AND_INV";
	public static final String PURPOSE_CANCEL_INCEXP_ACC_AND_INV = "CANCEL_INCEXP_ACC_AND_INV";

	public static final String HEPSI = "0";
	
	public static final String MOUNTH = "MOUNTH";
	public static final String YEAR= "YEAR";
	public static final String COMM_TYPE = "COMM_TYPE";
	public static final String VALOR_TAR = "VALOR_TAR";
	public static final String SELECTION = "SELECTION";
	public static final String COMM_TYPE_MEMBER = "U";
	public static final String COMM_TYPE_ACCOUNT = "H";
	public static final String FUNCTION_CODE = "FUNC_CODE";
	public static final String STORAGE_PERIOD = "STORAGE_PERIOD";
	
	// GE85-ERP Constants
	public static final String DEFAULT_PERSONALITY_TYPE_LEGEL 	= "0";
	public static final String DEFAULT_ID_TYPE_LEGEL        	= "0";
	public static final String DEFAULT_RECEIPT_CODE_MKS     	= "SM101";
	public static final String DEFAULT_RECEIPT_CODE_ELUS     	= "SM201";
	public static final String DEFAULT_DESC_MKS     	        = "MKS";
	public static final String DEFAULT_DESC_ELUS     	        = "ELÜS";
	public static final String DEFAULT_CURRENCY_CODE        	= "TL";
	public static final String DEFAULT_DOMESTIC_CODE        	= "0";
	public static final String DEFAULT_QUANTITY              	= "1";
	public static final String DEFAULT_QUNIT                	= "AD";
	public static final String DEFAULT_NOTE_MKS                 = "MKS Dekont İşlemi";
	public static final String DEFAULT_NOTE_ELUS                = "ELUS Fatura İşlemi";
	public static final String DEFAULT_SALITEM              	= "SALITEM";
	public static final String DEFAULT_SALHEAD                	= "SALHEAD";
	public static final String DEFAULT_PWEDISTR                 = "PWEDISTR";
	public static final String DEFAULT_EDIROOT                	= "EDIROOT";
	
	public static final String LABEL_NAMESURNAMETITLE           = "NAMESURNAMETITLE";
	public static final String LABEL_PERSONALITYTYPE            = "PERSONALITYTYPE";
	public static final String LABEL_IDENTITYTYPE               = "IDENTITYTYPE";
	public static final String LABEL_IDNUM                      = "IDNUM";
	public static final String LABEL_RECEIPTCODE                = "RECEIPTCODE";
	public static final String LABEL_INVOICEDESC                = "INVOICEDESC";
	public static final String LABEL_MKZDOCNUM                  = "MKZDOCNUM";
	public static final String LABEL_MKZTERMID                  = "MKZTERMID";
	public static final String LABEL_INVOICEDATE                = "INVOICEDATE";
	public static final String LABEL_STARTDATE                  = "STARTDATE";
	public static final String LABEL_ENDDATE                    = "ENDDATE";
	public static final String LABEL_DUEDATE                    = "DUEDATE";
	public static final String LABEL_BRANCHNO                   = "BRANCHNO";
	public static final String LABEL_CURRENCY                   = "CURRENCY";
	public static final String LABEL_ISABROAD                   = "ISABROAD";
	public static final String LABEL_EXTEMNUM                   = "EXTEMNUM";
	public static final String LABEL_SERVICEDESC                = "SERVICEDESC";
	public static final String LABEL_STOCKSERVICECODE           = "STOCKSERVICECODE";
	public static final String LABEL_STOCKSERVICEDESC           = "STOCKSERVICEDESC";
	public static final String LABEL_QUANTITY                   = "QUANTITY";
	public static final String LABEL_QUNIT                      = "QUNIT";
	public static final String LABEL_UNITPRICE                  = "UNITPRICE";
	public static final String LABEL_NOTE1                      = "NOTE1";
	public static final String LABEL_PWEDISTR                   = "PWEDISTR";
	public static final String LABEL_EDIROOT                    = "EDIROOT";
	public static final String LABEL_SALHEAD                    = "SALHEAD";
	public static final String LABEL_ERPCSVLIST                 = "ERPCSVLIST";
	
	public static final String JSON_PARAM_MEMBER_TITLE = "memberTitle";
	public static final String JSON_PARAM_MEMBER_TAX_NO = "memberTaxNo";
	public static final String JSON_PARAM_CREATION_DATE = "creationDate";
	public static final String JSON_PARAM_DEPARTMAN_NO = "departmanNo";
	public static final String JSON_PARAM_IDX = "idx";
	public static final String JSON_PARAM_CREDIT = "credit";
	public static final String JSON_PARAM_STOCK_SERVICE_CODE = "stockServiceCode";
	public static final String JSON_PARAM_STOCK_SERVICE_DESC = "stockServiceDesc";
	
	public static final String ERP_CONNECTION_URL = "ERP_CONNECTION_URL";
	public static final String ERP_CONNECTION_USER_PASSWORD = "ERP_CONNECTION_USER_PASSWORD"; 
	public static final String ERP_CONNECTION_USER_PASSWORD_ELUS = "ERP_CONNECTION_USER_PASSWORD_ELUS";
	public static final String ERP_CONNECTION_USER = "ERP_CONNECTION_USER";
	public static final String ERP_CONNECTION_USER_ELUS = "ERP_CONNECTION_USER_ELUS";
	public static final String ERP_LOGIN_URL = "ERP_LOGIN_URL";
	public static final String ERP_LOGOUT_URL = "ERP_LOGOUT_URL";
	public static final String ERP_LOGIN_REQUEST_JSON_PROPERIES = "ERP_LOGIN_REQUEST_JSON_PROPERIES";
	public static final String ERP_LOGIN_REQUEST_JSON_DEFAULT  = "ERP_LOGIN_REQUEST_JSON_DEFAULT_";
	public static final String ERP_LOGIN_REQUEST_JSON_DEFAULT_C = "00";
	public static final String ERP_LOGIN_REQUEST_JSON_DEFAULT_L = "T";
	public static final String ERP_LOGIN_REQUEST_JSON_DEFAULT_D = "ERPDEV";
	public static final String ERP_LOGIN_REQUEST_JSON_DEFAULT_A = "erpdev.mkk.com.tr:27499";
	public static final String ERP_LOGIN_REQUEST_JSON_DEFAULT_S = "CANIAS";
	public static final String ERP_LOGIN_REQUEST_JSON_DEFAULT_U = "ERP_CONNECTION_USER";
	public static final String ERP_LOGIN_REQUEST_JSON_DEFAULT_P = "ERP_CONNECTION_USER_PASSWORD";
	public static final String ERP_LOGIN_CONNECTION_TIMEOUT = "ERP_LOGIN_CONNECTION_TIMEOUT";
	public static final String ERP_LOGIN_READ_TIMEOUT = "ERP_LOGIN_READ_TIMEOUT";
	public static final String ERP_API_CONNECTION_TIMEOUT = "ERP_API_CONNECTION_TIMEOUT";
	public static final String ERP_API_READ_TIMEOUT = "ERP_API_READ_TIMEOUT";
	public static final String ERP_OPERATION_MODE = "ERP_OPERATION_MODE";
	public static final String ERP_OPERATION_MODE_FTP = "F";
	public static final String ERP_OPERATION_MODE_WEB_SERVICE = "W";
	public static final String ERP_OPERATION_MODE_PASSIVE = "P";
	public static final String IS_ERP_CONNECTION_WITH_SSL ="IS_ERP_CONNECTION_WITH_SSL";
	
	public static final String PURPOSE_INCOME_PAYMENT_PLAN_LOGIN = "INCOME_PAYMENT_PLAN_LOGIN";
	public static final String PURPOSE_INCOME_PAYMENT_PLAN_LOGOUT= "INCOME_PAYMENT_PLAN_LOGOUT";
	public static final String PURPOSE_INCOME_GET_PAYMENT_PLAN_MKS = "INCOME_GET_PAYMENT_PLAN_MKS";
	public static final String PURPOSE_INCOME_GET_PAYMENT_PLAN_ELUS = "INCOME_GET_PAYMENT_PLAN_ELUS";
	public static final String PURPOSE_INCOME_CSV_PAYMENT_PLAN_MKS = "INCOME_CSV_PAYMENT_PLAN_MKS";
	
	public static final String ERP_CSV_HEADER = "IDNUM;NAMESURNAMETITLE;PERSONALITYTYPE;IDENTITYTYPE;RECEIPTCODE;INVOICEDATE;STARTDATE;ENDDATE;DUEDATE;CURRENCY;MKZDOCNUM;BRANCHNO;ISABROAD;MKZTERMID;EXTEMNUM;SERVICEDESC;STOCKSERVICECODE;STOCKSERVICEDESC;QUANTITY;QUNIT;UNITPRICE;NOTE1\n";
	public static final String INCOME_BSMV = "INCOME_BSMV";
	public static final String INCOME_KDV = "INCOME_KDV";
	public static final String GE160_NOT_FUNC_CODE = "GE160_NOT_FUNC_CODE";
	
	public static final String ERP_LABEL_RESPONSE   = "response";
	public static final String ERP_LABEL_ERRORTABLE = "ERRORTABLE";
	public static final String ERP_LABEL_ERROR      = "error";
	public static final String ERP_LABEL_ERRORS     = "ERRORS";
	public static final String ERP_LABEL_TYPE       = "TYPE";
	public static final String ERP_LABEL_MESSAGETXT = "MESSAGETXT";
	public static final String ERP_LABEL_ERRORCODE  = "E";
	public static final String ERP_LABEL_MESSAGETYPE  = "MESSAGETYPE";
	public static final String ERP_LABEL_SESSIONID  = "sessionId";
	public static final String ERP_LABEL_SECURITYKEY  = "securityKey";

    public static final String ERP_TERMSETTING_MANUEL = "ERP_TERMSETTING_MANUEL";
    public static final String ERP_TERM_VALUE = "ERP_TERM_VALUE";
   
}