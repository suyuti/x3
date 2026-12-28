package tr.com.mkk.ksp.trade.internal;

/**
 * @author vdogan
 *
 *         To change the template for this generated type comment go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
public class TradeConstants {

	/**
	 * Processes the message.
	 * 
	 * @param messageMap Contains messagePayload and messageHeader.
	 * @return If the message is successfuly processed, returns "0000" as a return code. Note that some of the orders (or all of them) in the message may fail. This does not mean the message was
	 *         unsuccessful.
	 * 
	 * @throws Exception Throws any exception that is not related with the business. All the business exceptions must be caught inside and the message result should be filled accordingly.
	 */
	public static final String REC_STAT_ACTIVE = "A";
	public static final String REC_STAT_PASSIVE = "P";
	public static final String OP_STAT_GIRIS = "GR";
	public static final String OP_STAT_GUNCELLEME = "GN";
	public static final String OP_STAT_SILME = "GS";
	public static final String OP_STAT_ONAY = "ON";
	public static final String OP_STAT_IPTAL = "IP";
	public static final String OP_STAT_O = "O";
	public static final String OP_STAT_G = "G";



	public static final String FROM_TVS_TBTAH_SERB = "TBTAH";
	public static final String FROM_TVS_TBTAH_BISTECH = "MKK-KIYHVZ";

	public static final String AS_TRADEPACKAGE_UPDATE_MSG_FUNCTION = "PURPOSE_AS_TRADEPACKAGE_UPDATE";

	// AS19AU constants
	public static final String MBR_TAVB_PREFERENCE_1 = "1";
	public static final String MBR_TAVB_PREFERENCE_2 = "2";
	public static final String AS19_PURPOSE_TRADE_BLOCKAGE_PREFERENCE = "TRADE_BLOCKAGE_PREFERENCE";

	// AS23
	public static final String AS23_PURPOSE_TRADE_BLOCKAGE_MANAGEMENT = "TRADE_BLOCKAGE_MANAGEMENT";

	// AS24 PURPOSE GROUP
	public static final String AS24_PURPOSE_APPROVE_INSTRUCTION_LIST = "APPROVE_INSTRUCTION_LIST";

	// AS26 PURPOSE GROUP
	public static final String PURPOSE_UPDATE_CSD_ACCOUNT = "UPDATE_CSD_ACCOUNT";

	// AS36 PURPOSE GROUP
	public static final String PURPOSE_XB_AS_AS36_TRADE_BATCH = "AS36_BATCH_PROCESS";
	public static final String PURPOSE_XB_AS_AS36_TRADE_BATCH_MKK = "AS36_BATCH_PROCESS_MKK";

	// AS42 PURPOSE GROUP
	public static final String PURPOSE_AS42FTP_NOTIFICATION_BRUT = "AS42FTP_NOTIFICATION_BRUT";

	// AS51 PURPOSE GROUP
	public static final String AS51_PURPOSE_RETURN_DEBIT_CLEARING_BRUT = "RETURN_DEBIT_CLEARING_BRUT";// "process";

	// AS70 PURPOSE GROUP
	public static final String PURPOSE_AS70FTP_NOTIFICATION_OP = "VIP10FTP_NOTIFICATION";

	// NASDAQ MSG PURPOSES
	public static final String PURPOSE_SEND_SETTL_INFO_CSV = "SEND_SETTL_INFO_CSV"; // AS110 Alım Satım Net Dosya Bilgilerinin Aktarımı Nasdaq
	public static final String PURPOSE_CORRECT_INVS_TRADE_INFO_CSV = "CORRECT_INVS_TRADE_INFO_CSV"; // AS112 Alım Satım Net Düzeltme Bilgilerinin Alınması - Nasdaq
	public static final String PURPOSE_SEND_SETTL_INFO_CSV_BRUT = "SEND_SETTL_INFO_CSV_BRUT"; // AS140 Alım Satım Brüt Dosya Bilgilerinin Aktarımı Nasdaq
	public static final String PURPOSE_CORRECT_INVS_TRADE_INFO_CSV_BRUT = "CORRECT_INVS_TRADE_INFO_CSV_BRUT"; // AS142 Alım Satım Brüt Düzeltme Bilgilerinin Alınması - Nasdaq

	// Message Purposes for MQ process
	public static final String PURPOSE_DISTRIBUTE_SETTL_SEMN = "DISTRIBUTE_SETTL_SEMN"; // AS150
	public static final String PURPOSE_DISTRIBUTE_SETTL_SEMN_BRUT = "DISTRIBUTE_SETTL_SEMN_BRUT"; // AS150
	public static final String PURPOSE_DISTRIBUTE_SETTL_RCV = "DISTRIBUTE_SETTL_RCV"; // AS120 TAKASBANK NET ALACAK DAĞITIMI
	public static final String PURPOSE_DISTRIBUTE_SETTL_RCV_BRUT = "DISTRIBUTE_SETTL_RCV_BRUT"; // AS150 TAKASBANK BRUT ALACAK DAĞITIMI
	public static final String PURPOSE_BISTECH_BALANCE_INFOS = "NASDAQ_BALANCE_INFOS"; // NSDQ04 - Bakiye Bilgilerinin Alınması - Nasdaq
	public static final String PURPOSE_RETURN_DEBIT_CLEARING = "RETURN_DEBIT_CLEARING";

	// PR12 PURPOSE GROUP
	public static final String PURPOSE_INSERT_CLEARINGDATE_PARAM_ENTRY = "INSERT_CLEARINGDATE_PARAM_ENTRY";
	public static final String PURPOSE_UPDATE_CLEARINGDATE_PARAM_ENTRY = "UPDATE_CLEARINGDATE_PARAM_ENTRY";
	public static final String PURPOSE_DELETE_CLEARINGDATE_PARAM_ENTRY = "DELETE_CLEARINGDATE_PARAM_ENTRY";
	public static final String PURPOSE_INSERT_CLEARINGDATE_PARAM_APPROVE = "INSERT_CLEARINGDATE_PARAM_APPROVE";
	public static final String PURPOSE_UPDATE_CLEARINGDATE_PARAM_APPROVE = "UPDATE_CLEARINGDATE_PARAM_APPROVE";
	public static final String PURPOSE_DELETE_CLEARINGDATE_PARAM_APPROVE = "DELETE_CLEARINGDATE_PARAM_APPROVE";
	public static final String PURPOSE_CANCEL_CLEARINGDATE_PARAM = "CANCEL_CLEARINGDATE_PARAM";
	public static final String PURPOSE_APPROVE_SETTL_INFO = "APPROVE_SETTL_INFO";
	public static final String PURPOSE_TRADE_EXECUTE_TRADEPACKAGE = "TRADE_EXECUTE_TRADEPACKAGE";
	public static final String PURPOSE_TRADE_NOTIFY_BANNED_INVESTOR = "TRADE_NOTIFY_BANNED_INVESTOR";

	// AS44
	public static final String PURPOSE_AS44_NEW_GROSS_SETTLEMENT_INVESTORS = "AS44_INSERT_INVESTOR_GROSS_SETTLEMENT";
	public static final String PURPOSE_AS44_UPDATE_GROSS_SETTLEMENT_INVESTORS = "AS44_UPDATE_INVESTOR_GROSS_SETTLEMENT";
	public static final String PURPOSE_AS44_DELETE_GROSS_SETTLEMENT_INVESTORS = "AS44_DELETE_INVESTOR_GROSS_SETTLEMENT";

	// NettingTrade
	public static final String PURPOSE_SEND_SETTL_INFO_MKK_NETTING_OPERATION = "SEND_SETTL_MKK_NETTING_OPERATION";

	// HTR110 PURPOSE GROUP
	public static final String HTR110_PURPOSE_CREATE_CSV_REPO = "SEND_SETTL_INFO_CSV_REPO";
	public static final String HTR110_PURPOSE_CORRECT_CSV_REPO = "CORRECT_SETTL_INFO_CSV_REPO";

	// HTR120
	public static final String HTR120_PURPOSE_HTR_DEBT_DISTRIBUTION_REFUND = "HTR_DEBT_DISTRIBUTION_REFUND";
	
	// HTR210
	public static final String HTR210_PURPOSE_SEND_SETTL_INFO_CSV_REPO_NEW = "SEND_SETTL_INFO_CSV_REPO_NEW";
	public static final String BLOCK = "BLOCK";
	public static final String POOL = "POOL";
	
	// MKTR110
	public static final String MKTR110_PURPOSE_SEND_SETTL_INFO_CSV_MKTR_110 = "SEND_SETTL_INFO_CSV_MKTR_110";
	public static final String MKTR110_FUND_ACCOUNT = "FUND_ACCOUNT";
	
	// MKTR120
	public static final String MKTR_DEBT_DISTRIBUTION_REFUND = "MKTR_DEBT_DISTRIBUTION_REFUND";
	
	// MKTR112
	public static final String MKTR112_PURPOSE_SEND_SETTL_INFO_CSV_MKTR_112 = "SEND_SETTL_INFO_CSV_MKTR_112";
	
	// SKP110
	public static final String SKP110_PURPOSE_SEND_SETTL_INFO_CSV_SKP_110 = "SEND_SETTL_INFO_CSV_SKP_110";
	
	// SKP112
	public static final String SKP112_PURPOSE_SEND_SETTL_INFO_CSV_SKP_112 = "SEND_SETTL_INFO_CSV_SKP_112";
	
	// SKO110
	public static final String SKO110_PURPOSE_SEND_SETTL_INFO_CSV_SKO_110 = "SEND_SETTL_INFO_CSV_SKO_110";
	
	// SKO112
	public static final String SKO112_PURPOSE_SEND_SETTL_INFO_CSV_SKO_112 = "SEND_SETTL_INFO_CSV_SKO_112";
	
	// SKP120
	public static final String SKP_DEBT_DISTRIBUTION_REFUND = "SKP_DEBT_DISTRIBUTION_REFUND";
	
	// SKP112
	public static final String GENERAL_PARAM_SKP112_KT_EXECUTE_SERIAL = "SKP112_KT_EXECUTE_SERIAL";
	
	// SKO112
	public static final String GENERAL_PARAM_SKO112_KT_EXECUTE_SERIAL = "SKO112_KT_EXECUTE_SERIAL";
	
	// SKO120
	public static final String SKO_DEBT_DISTRIBUTION_REFUND = "SKO_DEBT_DISTRIBUTION_REFUND";
	
	// HTR212
	public static final String HTR212_PURPOSE_SEND_SETTL_INFO_CSV_REPO_BLOCK_NEW 	= "SEND_SETTL_INFO_CSV_REPO_BLOCK_NEW";
	public static final String GENERAL_PARAM_HTR212_KT_EXECUTE_SERIAL 				= "HTR212_KT_EXECUTE_SERIAL";
	
	// AS213 hint tanımları
	public static final String AS13_DISTINCT_QUERY = "AS13_DISTINCT_QUERY";

	// AS213 Batch"inin cvs bilgileri
	public static final String AS213_ZIP_FILENAME = "AS13";
	public static final String AS213_ZIP_FILENAME_RESPONSE = "RESPONSE_";
	public static final String AS213_ZIP_EXTENSION = ".zip";
	public static final String AS213_FILE_EXTENSION = ".csv";

	public static final String AS151_PURPOSE_RETURN_DEBIT_CLEARING_BRUT = "RETURN_DEBIT_CLEARING_BRUT";// "process";

	// NSDQ03
	public static final String PURPOSE_XB_BALANCE_REQUEST_BISTECH = "XB_BALANCE_REQUEST_NASDAQ";

	// AS112 Silme Düzeltme Bilgisi
	public static final String PRELIMINARY = "P";
	public static final String FINAL = "F";
	
	// AS116
	public static final String GENERAL_PARAM_AS116_NETTING_PACKAGE_SIZE = "AS116_NETTING_PACKAGE_SIZE";

	// AS120 ID TYPE
	public static final String ID_TYPE_SEED = "SEED";
	public static final String ACC_CLASS_TBCCP = "TBCCP";
	public static final String ACC_CLASS_TBNCC = "TBNCC";

	public static final String ACC_CLASS_DEFS = "DEFS";

	public static final String PRE_CH_CCP_MBR_CODE = "DF";
	public static final String PRE_CH_NCCP_MBR_CODE = "EQDFNCHS";
	public static final String PRE_OSBA_ACC_CODE_CCP = "FIDFCCBB";
	public static final String PRE_OSBA_ACC_CODE_NCCP = "FIDFNCOS";

	public static final String PURPOSE_BISTECH_BALANCE_INFOS_COMPARISION = "NASDAQ_BALANCE_INFOS_COMPARISION";

	public static final String BISTECH_ACK_NACK_ERROR_NOTIF = "BORCKPT_ACK_ERROR_NASDAQ";
	public static final String BISTECH_ACK_NACK_SUCCESS_NOTIF = "BORCKPT_ACK_SUCCESS_NASDAQ";
	public static final String BISTECH_ACK_NACK_SUCCESS_NOTIF_TVS = "BORCKPT_ACK_SUCCESS_NASDAQ_TVS";

	public static final String PURPOSE_ADD_MARKET_TRANSFER = "ADD_MARKET_TRANSFER";
	public static final String PURPOSE_CANCEL_MARKET_TRANSFER = "CANCEL_MARKET_TRANSFER";

	public static final String ISLEM_HISSE_TERCIHLI_REPO_WS = "HD";
	public static final String ISLEM_HISSE_TERCIHLI_REPO_HI_WS = "HI";

	public static final String TO_FLAG = "TO";
	public static final String FROM_FLAG = "FROM";

	public static final String OP_TYPE_ADD = "ADD";
	public static final String OP_TYPE_CANCEL = "CANCEL";

	public static final String OP_TYPE_REPO_BORC_KAPATMA = "RB";
	public static final String OP_TYPE_TAKAS_BORC_KAPATMA = "TB";

	// OI10AUY
	public static final String OI_MESSAGE_TYPE = "OI";
	public static final String HESAP_NO_OTH = "OTH";
	public static final String HESAP_NO_OTHNC = "OTHNC";

	// OI12AUY
	public static final String ISLEM_REPO = "RE";


	public static final String BISTECH_RCV_ACC_PREFIX = "FIDFCCPR";

	public static final String CCP = "Y";
	public static final String NCCP = "N";

	public static final String CCP_VALUE = "CCP";
	public static final String NCCP_VALUE = "NCCP";

	public static final String READ = "1";
	public static final String UNREAD = "0";

	public static final String SUCCESS_NETTING = "Y";
	public static final String UNSUCCESS_NETTING = "N";

	public static final String PROCESS_CORRECT = "C";

	// AS113 PURPOSE GROUP
	public static final String PURPOSE_XB_AS133_AS_BATCH_CVS_REPORT = "XB_AS133_AS_BATCH_HATAPORTFOY";

	// AS163 PURPOSE GROUP
	public static final String PURPOSE_XB_AS163_AS_BATCH_CVS_REPORT = "XB_AS163_AS_BATCH_HATAPORTFOY";

	public static final String DEBIT = "B";
	public static final String CREDIT = "A";
	
	public static final String DEBIT_VALUE = "D";
	public static final String CREDIT_VALUE = "C";

	public static final String GENERAL_PARAM_BISTECH_BALANCE_CONTROL_ACCOUNTNO = "NASDAQ_BALANCE_CONTROL_ACCOUNTNO";

	// OSBA Constants
	public final static String CSV_ISLEM_REPO = "01";
	public final static String CSV_ISLEM_BORC_KAPAMA = "02";
	public final static String CSV_ISLEM_HISSE_TERCIHLI_REPO = "03";
	public final static String HESAP_NO_OSTH = "OSTH";
	public final static String HESAP_NO_OSTHNC = "OSTHNC";
	public final static String ISLEM_REPO_GERI_DONUS = "RD";
	public final static String ISLEM_BORC_KAPAMA = "BK";
	public final static String ISLEM_BORC_IADE = "BI";
	public final static String ISLEM_ALACAK_DAGITIM = "AD";
	public final static String ISLEM_HISSE_TERCIHLI_REPO = "HR";

	public final static String OI12_REPO_IPTAL = "OI12_REPO_IPTAL";
	public final static String OI12_BORC_KAPAMA_IPTAL = "OI12_BORC_KAPAMA_IPTAL";
	public final static String OI12_HISSE_TERCIHLI_REPO_IPTAL = "OI12_HISSE_TERCIHLI_REPO_IPTAL";

	public final static String OI12_REPO_ONAY = "OI12_REPO_ONAY";
	public final static String OI12_BORC_KAPAMA_ONAY = "OI12_BORC_KAPAMA_ONAY";
	public final static String OI12_HISSE_TERCIHLI_REPO_ONAY = "OI12_HISSE_TERCIHLI_REPO_ONAY";

	// OI10 PURPOSE GROUP
	public static final String PURPOSE_OI10_REPO_GIRIS = "OI10_REPO_GIRIS";
	public static final String PURPOSE_OI10_BORC_KAPAMA_GIRIS = "OI10_BORC_KAPAMA_GIRIS";
	public static final String PURPOSE_OI12_REPO_ONAY = "OI12_REPO_ONAY";
	public static final String PURPOSE_OI12_BORC_KAPAMA_ONAY = "OI12_BORC_KAPAMA_ONAY";
	public static final String PURPOSE_OI12_REPO_IPTAL = "OI12_REPO_IPTAL";
	public static final String PURPOSE_OI10_HISSE_TERCIHLI_REPO_GIRIS = "OI10_HISSE_TERCIHLI_REPO_GIRIS";
	public static final String PURPOSE_OI_DEBT_DISTRIBUTION_REFUND = "OI_DEBT_DISTRIBUTION_REFUND";
	public static final String PURPOSE_OI_DEBT_DISTRIBUTION_REFUND_REPO = "OI_DEBT_DISTRIBUTION_REFUND_REPO";

	// OI12 PURPOSE GROUP
	public static final String PURPOSE_OI10_REPO_ONAY = "OI12_REPO_ONAY";
	public static final String PURPOSE_OI10_BORC_KAPAMA_ONAY = "OI12_BORC_KAPAMA_ONAY";
	public static final String PURPOSE_OI10_HISSE_TERCIHLI_REPO_ONAY = "OI10_HISSE_TERCIHLI_REPO_ONAY";

	public static final String TEMPLATE_CODE_ECAS2_YBSAC_BTSAC = "ECAS2_YBSAC_BTSAC";
	
	// AS46
	public static final String GP_TRADE_BULK_INST_RUN_INST_CODES_TO_CSD 		= "TRADE_BULK_INST_RUN_INST_CODES_TO_CSD";
	public static final String GP_TRADE_BULK_INST_RUN_INST_CODES				= "TRADE_BULK_INST_RUN_INST_CODES";
	public static final String GP_AS_46_INSTRUCTION_TRADE_INST_CODES_FROM_CSD 	= "AS_46_INSTRUCTION_TRADE_INST_CODES_FROM_CSD";
	
	// T+1
	public static final String GP_AS_T1 = "T1";

}