/*
 * Created on 09.Mar.2005
 *
 */
package tr.com.mkk.ksp.instruction.internal;

/**
 *
 * To change the template for this generated type comment go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
public interface InstructionConstants {

	/**
	 * A "large enough" date to denote infinity
	 */
	public static String year2092 = "20920628";

	public static final String OR28_QUERY_MAX_LIMIT = "OR28_QUERY_MAX_LIMIT";
	public static final String OR28_QUERY_MAX_RESULT_NUMBER = "1000";
	public static String LOCK_RETRY_TIMEOUT = "1000";

	public static final String LAST_BALANCE = "E";
	public static final String OLD_BALANCE = "H";

	public static final String INSTRUCTION_DECIMAL = "INSTRUCTION_DECIMAL";

	// OR16 PURPOSE
	public static final String PURPOSE_OR16 = "MAINTAIN_INSTRUCTION";
	
	public static final String UPDATE_BALANCE_PROCESS_TYPE = "UPDATE_BALANCE";
	
	public static final String INST_CHANGE_INSTRUCTION_PRIORITY = "INST_CHANGE_INSTRUCTION_PRIORITY";
	public static final String OR28_CHANGE_INSTRUCTION_STATE = "OR28_CHANGE_INSTRUCTION_STATE";
	public static final String OR28_CHANGE_INSTRUCTION_PIECED_STATE = "OR28_CHANGE_INSTRUCTION_PIECED_STATE";

	public static final String BLANK = "";
	public static final String LBL_MIC_ID = "MIC_ID";
	public static final String LBL_ISIN_ID = "ISIN_ID";
	public static final String LBL_ISIN = "ISIN";
	public static final String LBL_MIC = "MIC";
	public static final String LBL_ISINMIC_OID = "ISINMIC_OID";
	public static final String LBL_SEC_CODE = "SEC_CODE";
	public static final String LBL_MEMBER_ID = "MEMBER_ID";
	public static final String LBL_MBR_OID = "MBR_OID";
	public static final String LBL_MEMBER_OID = "MEMBER_OID";
	public static final String LBL_ACC_NO = "ACC_NO";
	public static final String LBL_ACC_OID = "ACC_OID";
	public static final String LBL_ACCOUNT_OID = "ACCOUNT_OID";
	public static final String LBL_SUB_ACC_NO = "SUB_ACC_NO";
	public static final String LBL_SUBACCOUNT_OID = "SUBACCOUNT_OID";
	public static final String LBL_BALANCE_COUNT = "BALANCE_COUNT";
	public static final String LBL_ISIN_MIC_OID = "ISIN_MIC_OID";
	public static final String LBL_BALANCE = "BALANCE";
	public static final String LBL_ADD_DEF_CODE_OID = "ADD_DEF_CODE_OID";
	public static final String LBL_ADD_DEF_OID = "ADD_DEF_OID";
	public static final String LBL_OTABLE = "OTABLE";
	public static final String LBL_ADD_DEF = "ADD_DEF";
	public static final String LBL_ADD_DEF_CODE = "ADD_DEF_CODE";
	public static final String LBL_ACCOUNT = "ACCOUNT";
	public static final String LBL_MEMID = "MEMID";
	public static final String LBL_OUT_RADIO = "OUT_RADIO";
	public static final String LBL_OID = "OID";
	public static final String LBL_SUBACCOID = "subAccOid";
	public static final String LBL_OUTABLE = "OUTABLE";
	public static final String LBL_AMOUNT = "AMOUNT";
	public static final String LBL_AMOUNT_END = "AMOUNT_END";
	public static final String LBL_INSTRUCTION_ORDER = "INSTRUCTION_ORDER";
	public static final String LBL_INSTRUCTION_CODE = "INSTRUCTION_CODE";
	public static final String LBL_INST_STRT_DATE = "INST_STRT_DATE";
	public static final String LBL_INSTRUCTION_STATU = "INSTRUCTION_STATU";
	public static final String LBL_INST_STRT_HOUR = "INST_STRT_HOUR";
	public static final String LBL_SUB_BALANCE = "SUB_BALANCE";
	public static final String LBL_SUBACCCODE = "subAccCode";
	public static final String LBL_OBJ_ID = "OBJ_ID";
	public static final String LBL_PARCALI = "PARCALI";
	public static final String LBL_ONCELIK = "ONCELIK";
	public static final String LBL_INST_FNSH_DATE = "INST_FNSH_DATE";
	public static final String LBL_INST_FNSH_HOUR = "INST_FNSH_HOUR";
	public static final String LBL_INSTRUCTION_ID = "INSTRUCTION_ID";
	public static final String LBL_MEMBER = "MEMBER";
	public static final String LBL_MBR_ID = "MBR_ID";
	public static final String LBL_IN_RADIO = "IN_RADIO";
	public static final String LBL_ITABLE = "ITABLE";
	public static final String LBL_AMOUNT_ENDED = "AMOUNT_ENDED";
	public static final String LBL_INST_END_DATE = "INST_END_DATE";
	public static final String LBL_INST_END_HOUR = "INST_END_HOUR";
	public static final String LBL_INST_ID = "INST_ID";
	public static final String LBL_INST_IDN = "INST_IDN";
	public static final String LBL_MKK_INST_OID = "MKK_INST_OID";
	public static final String LBL_TTABLE = "TTABLE";
	public static final String LBL_MKK_INST_AMOUNT = "MKK_INST_AMOUNT";
	public static final String LBL_MKK_INST_TRANS_ID = "MKK_INST_TRANS_ID";
	public static final String LBL_MKK_INST_TRANS_DATE = "MKK_INST_TRANS_DATE";
	public static final String LBL_MKK_INST_TRANS_TIME = "MKK_INST_TRANS_TIME";
	public static final String LBL_TRANSACTION_ID = "TRANSACTION_ID";
	public static final String LBL_INS_DATE = "INS_DATE";
	public static final String LBL_INS_TIME = "INS_TIME";
	public static final String LBL_INS_AMOUNT = "INS_AMOUNT";
	public static final String LBL_TABLE = "TABLE";
	public static final String LBL_MKK_INST_CODE_OID = "MKK_INST_CODE_OID";
	public static final String LBL_INST_CODE = "INST_CODE";
	public static final String VAL_ZERO_CONTROL = "0";
	public static final String ERR_SUB_ACC = "Alt Hesap Numarası boş olmamalıdır.";
	public static final String ERR_ACC = "Hesap Numarası boş olmamalıdır.";
	public static final String ERR_SEC_CODE = "Kurum Kodu boş olmamalıdır.";
	public static final String ERR_CONV_REC = "Aradığınız kriterlere uygun kayıt bulunamadı.";
	public static final String ERR_ISINMIC = "Sorgulamak istenen MIC ISIN bulunamadı.";
	public static final String ERR_ACCNO = "Hesap numarası bulunamadı.";
	public static final String ERR_MBRID = "Üye kodu bulunamadı.";
	public static final String ERR_EK_TANIM = " Ek tanımı sistemde tanımlı değil.";
	public static final String BR12_FILE_EXTENSION = ".csv";

	public static final String BR14_TVS_RECONCILIATION_ERROR = "BR14_TVS_RECONCILIATION_ERROR";
	public static final String BR14_TVS_RECONCILIATION = "BR14_TVS_RECONCILIATION";

	public static final String REPORT_NAME_RP166 = "RP166";

	public static final String ORDER_BY_DESC = "D";
	public static final String ORDER_BY_ASC = "A";
	public static final String INSTRUCTION_CSV_CODE = "INSTRUCTION_CSV_CODE";
	public static final String YES = "Y";

	public static final String PARTIAL_REALIZE = "KG";
	public static final String PARTIAL_CANCEL = "KI";
	public static final String CANCEL = "IP";
	public static final String REALIZE = "OK";

	public static final String ALGORITHM_LINEAR = "LINEAR";
	public static final String ALGORITHM_QUADRATIC = "QUADRATIC";
	
	public static final String TALIMAT_PASIF = "TP";

	// OR38
	public static final String PURPOSE_TAKAS_OR38_FILE_DOWN = "TAKAS_OR38_FILE_DOWN";
	
	public static final String INSTRUCTIONS_CLEAR_PACKAGE_ID_BATCH_SIZE = "INSTRUCTIONS_CLEAR_PACKAGE_ID_BATCH_SIZE";
	
	public static final String EXCEPTED_ISINS_LIST_PARAM  = "EXCEPTED_ISINS_LIST_PARAM";
	
	public static final String GP_INSTRUCTION_ENGINE_PIECED_INST_CODES = "INSTRUCTION_ENGINE_PIECED_INST_CODES";
	
	// OR17
	public static final String GP_INSTRUCTION_TURIB_TRADE_INST_CODES = "INSTRUCTION_TURIB_TRADE_INST_CODES";
}
