package tr.com.mkk.ksp.bistechintegration.constants;

public class BistechConstants {

	// IBM MQ
	public static final String MQ_INITIAL_CONTEXT_FACTORY_CLASS = "com.sun.jndi.fscontext.RefFSContextFactory";
	public static final String MQ_FILE_PROVIDER_URL = "file:/mw/mks/conf";

	// FTP Filename generation
	public static final String FTP_FILE_NAME_DELIMITER = "_";
	public static final String FTP_FILE_DEFAULT_VERSION = "1";
	public static final String FTP_FILE_EXTENSION = ".*";
	public static final String FTP_FILE_ENCONDING = "ISO-8859-9";

	// Table (BISTECH_MESSAGES) fields
	public static final String BISTECH_MESSAGE_STATE_READY = "T";
	public static final String BISTECH_MESSAGE_STATE_PROCESSED = "F";
	public static final String BISTECH_MESSAGE_STATE_ERROR = "E";
	public static final String BISTECH_MESSAGE_STATE_INVALID = "I";
	public static final String BISTECH_MESSAGE_STATE_SENT_TO_FAILED_QUEUE = "Q";
	public static final String BISTECH_MESSAGE_STATE_PARALLEL = "P";
	public static final String BISTECH_MESSAGE_STATE_SERIAL = "S";
	public static final String BISTECH_MESSAGE_STATE_ACK = "C";

	public static final String BISTECH_SENDER_REF_PREFIX = "BISTECH_";

	// Service parameters
	public static final String SP_PARAM_KEY_PROCESS_NAME = "PROCESS_NAME";
	public static final String SP_PARAM_KEY_FILE_VERSION = "FILE_VERSION";
	public static final String SP_PARAM_KEY_FILE_DATE = "FILE_DATE";
	public static final String SP_PARAM_KEY_MSG_FUNCTION_OID = "MSG_FUNCTION_OID";
	public static final String SP_PARAM_KEY_MESSAGE = "MESSAGE";
	public static final String SP_PARAM_KEY_VALIDATE = "VALIDATE";
	public static final String SP_PARAM_KEY_RUN_DESC = "RUN_DESC";

	// Message Purposes for ftp process
	public static final String PURPOSE_SEND_SETTL_INFO_CSV = "SEND_SETTL_INFO_CSV"; // AS110 Alım Satım Net Dosya Bilgilerinin Aktarımı Bistech
	public static final String PURPOSE_CORRECT_INVS_TRADE_INFO_CSV = "CORRECT_INVS_TRADE_INFO_CSV"; // AS112 Alım Satım Net Düzeltme Bilgilerinin Alınması - Bistech
	public static final String PURPOSE_SEND_SETTL_INFO_CSV_BRUT = "SEND_SETTL_INFO_CSV_BRUT"; // AS140 Alım Satım Brüt Dosya Bilgilerinin Aktarımı Bistech
	public static final String PURPOSE_CORRECT_INVS_TRADE_INFO_CSV_BRUT = "CORRECT_INVS_TRADE_INFO_CSV_BRUT"; // AS142 Alım Satım Brüt Düzeltme Bilgilerinin Alınması - Bistech
	public static final String PURPOSE_SEND_MBR_SEC_DEFAULTS = "SEND_MBR_SEC_DEFAULTS"; // TE100 Temerrüt Kayıtlarının Alınması - Bistech
	public static final String PURPOSE_SEND_MBR_SEC_DEFAULTS_REPO = "SEND_MBR_SEC_DEFAULTS_REPO"; // TE110 Temerrüt Kayıtlarının Alınması - Bistech
	public static final String PURPOSE_NEW_SEC_DEFAULT_CONTRACT = "NEW_SEC_DEFAULT_CONTRACT"; // TE141 Temerrüt Sözleşme Bilgilerinin Alınması - Bistech
	public static final String PURPOSE_SEND_SETTL_INFO_CSV_REPO = "SEND_SETTL_INFO_CSV_REPO"; // HTR110 Alım Satım Net Dosya Bilgilerinin Aktarımı Bistech
	public static final String PURPOSE_HTR_DEBT_DISTRIBUTION_REFUND = "HTR_DEBT_DISTRIBUTION_REFUND"; // HTR120 Hisse Tercihli Repo Alacak Dağıtım, Borç iade
	public static final String PURPOSE_OI_DEBT_DISTRIBUTION_REFUND = "OI_DEBT_DISTRIBUTION_REFUND"; // OI120 OSBA TAKASBANK NET ALACAK DAĞITIMI
	public static final String PURPOSE_MKTR_DEBT_DISTRIBUTION_REFUND = "MKTR_DEBT_DISTRIBUTION_REFUND";
	public static final String PURPOSE_SKP_DEBT_DISTRIBUTION_REFUND = "SKP_DEBT_DISTRIBUTION_REFUND";
	public static final String PURPOSE_SKO_DEBT_DISTRIBUTION_REFUND = "SKO_DEBT_DISTRIBUTION_REFUND";
	public static final String PURPOSE_SEND_SECURITIES_TO_XCSD_BISTECH = "SEND_SECURITIES_TO_XCSD_NASDAQ";
	public static final String PURPOSE_SENDER_EXST_BISTECH = "SENDER_EXST_NASDAQ";
	public static final String PURPOSE_SEND_SETTL_INFO_CSV_REPO_NEW = "SEND_SETTL_INFO_CSV_REPO_NEW"; // HTR210 Pay Repor Alım Satım Süreci Bistech
	public static final String PURPOSE_SEND_SETTL_INFO_CSV_REPO_BLOCK_NEW = "SEND_SETTL_INFO_CSV_REPO_BLOCK_NEW"; // HTR212 Blokeli Pay Repor Alım Satım Süreci Bistech
	public static final String PURPOSE_SEND_SETTL_INFO_CSV_MKTR_110 = "SEND_SETTL_INFO_CSV_MKTR_110"; // MKTR110 Menkul Kıymet Tercihli Repo Alım Satım Süreci Bistech
	public static final String PURPOSE_SEND_SETTL_INFO_CSV_MKTR_112 = "SEND_SETTL_INFO_CSV_MKTR_112"; // MKTR112 Menkul Kıymet Tercihli Kıymet Transferi Süreci Bistech
	public static final String PURPOSE_SEND_SETTL_INFO_CSV_SKP_110 = "SEND_SETTL_INFO_CSV_SKP_110";
	public static final String PURPOSE_SEND_SETTL_INFO_CSV_SKP_112 = "SEND_SETTL_INFO_CSV_SKP_112";
	public static final String PURPOSE_SEND_SETTL_INFO_CSV_SKO_110 = "SEND_SETTL_INFO_CSV_SKO_110";
	public static final String PURPOSE_SEND_SETTL_INFO_CSV_SKO_112 = "SEND_SETTL_INFO_CSV_SKO_112";

	// Message Purposes for MQ process
	public static final String PURPOSE_DISTRIBUTE_SETTL_SEMN = "DISTRIBUTE_SETTL_SEMN"; // AS150
	public static final String PURPOSE_DISTRIBUTE_SETTL_SEMN_BRUT = "DISTRIBUTE_SETTL_SEMN_BRUT"; // AS150

	public static final String PURPOSE_DISTRIBUTE_SETTL_RCV = "DISTRIBUTE_SETTL_RCV"; // AS120 TAKASBANK NET ALACAK DAĞITIMI
	public static final String PURPOSE_DISTRIBUTE_SETTL_RCV_BRUT = "DISTRIBUTE_SETTL_RCV_BRUT"; // AS150 TAKASBANK BRUT ALACAK DAĞITIMI
	public static final String PURPOSE_BISTECH_BALANCE_INFOS = "NASDAQ_BALANCE_INFOS"; // NSDQ04 - Bakiye Bilgilerinin Alınması - Bistech
	public static final String PURPOSE_SESE24_REJECT_BISTECH = "SESE24_REJECT_NASDAQ"; // Bistech hata bildirimi
	public static final String PURPOSE_SEND_DVP_CONTRACTS_BISTECH = "SEND_DVP_CONTRACTS_NASDAQ";
	public static final String PURPOSE_REALIZE_SEC_TRANSFER_BISTECH = "REALIZE_SEC_TRANSFER_NASDAQ";
	public static final String PURPOSE_MAKE_CHAIN_BISTECH = "MAKE_CHAIN_NASDAQ";
	public static final String PURPOSE_REALIZE_CHAIN_BISTECH = "REALIZE_CHAIN_NASDAQ";
	public static final String PURPOSE_MAKE_LINK_DVP_BISTECH = "MAKE_LINK_DVP_NASDAQ";
	public static final String PURPOSE_REALIZE_LINK_DVP_BISTECH = "REALIZE_LINK_DVP_NASDAQ";
	public static final String PURPOSE_CANCEL_DVP_CONTRACTS_BISTECH = "CANCEL_DVP_CONTRACTS_NASDAQ";
	public static final String PURPOSE_CANCEL_CHAIN_BISTECH = "CANCEL_CHAIN_NASDAQ";
	public static final String PURPOSE_NACK_BISTECH = "NACK_NASDAQ";
	public static final String PURPOSE_RETURN_DEBIT_CLEARING = "RETURN_DEBIT_CLEARING";
	public static final String PURPOSE_RETURN_DEBIT_CLEARING_BRUT = "RETURN_DEBIT_CLEARING_BRUT";

	// Bistech Faz2+ HTR
	public static final String HTR10_PURPOSE_CREATE_CSV_REPO = "SEND_SETTL_INFO_CSV_REPO";
	public static final String HTR20_PURPOSE_HTR_DEBT_DISTRIBUTION_REFUND = "HTR_DEBT_DISTRIBUTION_REFUND";

	// Use for BISTECH_MESSAGES.SENDER_REF prefix
	public static final String SEQUENCE_BISTECH_SENDER_REFERENCE = "SEQ_NASDAQ_SENDER_REFERENCE";

	public static final String BISTECH_XSD_NAME = "BISTECH.xsd";
	public static final String BISTECH_FAILED_QUEUE_NAME = "XSG_MKK.PUT_FAILED";

	public static final String BISTECH_ACK_NACK_ERROR_NOTIF = "BORCKPT_ACK_ERROR_NASDAQ";
	public static final String BISTECH_ACK_NACK_SUCCESS_NOTIF = "BORCKPT_ACK_SUCCESS_NASDAQ";

	public static final String OSTH = "OSTH";
	public static final String OSTHNC = "OSTHNC";
	
	public static final String MRTAH = "MRTAH";
	public static final String MRNCH = "MRNCH";

	public static final String TPTAH = "TPTAH";
	public static final String TKTAH = "TKTAH";
	public static final String TPNCH = "TPNCH";
	public static final String TKNCH = "TKNCH";
	
	public static final String SEEB = "SEEB";
	public static final String SEED = "SEED";
	public static final String SEMN = "SEMN";
	public static final String SELO = "SELO";
	public static final String SELI = "SELI";
	public static final String SEBI = "SEBI";
	public static final String SPDL = "SPDL";
	public static final String EXRS = "EXRS";
	public static final String EXST = "EXST";
	
	public static final String GP_PARTIAL_FILE_READ = "BISTECH_PARTIAL_FILE_READ";

}
