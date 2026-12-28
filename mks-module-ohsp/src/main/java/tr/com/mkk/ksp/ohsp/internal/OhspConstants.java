package tr.com.mkk.ksp.ohsp.internal;

/**
 * Ödünç sınıfları sabit değişkenlerinin tanımlandığı sınıf
 * 
 *
 */
public interface OhspConstants {

	// mesajla ilgili gelen common bilgiler..
	public static final String MESSAGE_SENDER_USER = "SENDER";
	public static final String MESSAGE_SENDER_USER_TYPE = "SENDER_TYPE";
	public static final String MESSAGE_PURPOSE = "PURPOSE";
	public static final String MESSAGE_MESSAGE_OID = "MESSAGE_OID";
	public static final String MSG_FUNCTION_OID = "MSG_FUNCTION_OID";
	public static final String MESSAGE_TYPE_CODE = "TYPE";
	public static final String MESSAGE_XML = "XML";

	public static final String OHSP_ADDITIONAL_DEF_CODE = "OHSP_ADDITIONAL_DEF_CODE";
	public static final String OHSP_ISIN = "OHSP_ISIN";
	public static final String OHSP_MIC = "OHSP_MIC";
	public static final String OHSP_LEND_MEMBER_CODE = "OHSP_LEND_MEMBER_CODE";
	public static final String OHSP_BORROW_MEMBER_CODE = "OHSP_BORROW_MEMBER_CODE";
	public static final String OHSP_AMOUNT = "OHSP_AMOUNT";
	public static final String OHSP_CANCEL_AMOUNT = "OHSP_CANCEL_AMOUNT";
	public static final String OHSP_BLOCK_AMOUNT = "OHSP_BLOCK_AMOUNT";
	public static final String OHSP_ORDER_INDEX = "OHSP_ORDER_INDEX";
	public static final String ORDER_SEQ_NO = "ORDER_SEQ_NO";
	public static final String OHSP_ORDER_TYPE = "OHSP_ORDER_TYPE";
	public static final String OHSP_INSTRUCTION_INDEX = "OHSP_INSTRUCTION_INDEX";
	public static final String OHSP_INSTRUCTION_NO = "OHSP_INSTRUCTION_NO";
	public static final String OHSP_MATURITY_DATE = "OHSP_MATURITY_DATE";
	public static final String OHSP_VALUE_DATE = "OHSP_VALUE_DATE";
	public static final String OHSP_LEND_INVESTOR_ACCOUNT_NO = "OHSP_LEND_INVESTOR_ACCOUNT_NO";
	public static final String OHSP_LEND_INVESTOR_SUB_ACCOUNT_NO = "OHSP_LEND_INVESTOR_SUB_ACCOUNT_NO";
	public static final String OHSP_LEND_INVESTOR_ACCOUNT_TYPE = "OHSP_LEND_INVESTOR_ACCOUNT_TYPE";
	public static final String OHSP_BORROW_INVESTOR_ACCOUNT_NO = "OHSP_BORROW_INVESTOR_ACCOUNT_NO";
	public static final String OHSP_COMMISSION = "OHSP_COMMISSION";
	public static final String OHSP_CONTRACT_DATE = "OHSP_CONTRACT_DATE";
	public static final String OHSP_CONTRACT_NUMBER = "OHSP_CONTRACT_NUMBER";
	public static final String OHSP_RENEWED_CONTRACT_NUMBER = "OHSP_RENEWED_CONTRACT_NUMBER";
	public static final String OHSP_RENEWED_CONTRACT_DATE = "OHSP_RENEWED_CONTRACT_DATE";
	public static final String OHSP_CLOSE_STATUE = "OHSP_CLOSE_STATUE";
	public static final String OHSP_CANCEL_MSG_ID_OID = "CANCEL_MSG_ID_OID";
	public static final String OHSP_RENEWED_MSG_ID_OID = "RENEWED_MSG_ID_OID";
	public static final String PRE_OFFERS = "PRE_OFFERS";
	public static final String OFFER_CHECKS = "OFFER_CHECKS";
	public static final String CONTRACTS = "CONTRACTS";
	public static final String OHSP_RESULT_DETAILS = "RESULT_DETAILS";

	// TAKASBANK ÜYE KODU
	// public static final String OHSP_TAKASBANK_MEMBER_CODE="TVS";

	// CONTRACT DURUM KODLARI
	public static final String OHSP_CONTRACT_STATE_OPEN = "O";
	public static final String OHSP_CONTRACT_STATE_PARTIAL_CLOSE = "K";
	public static final String OHSP_CONTRACT_STATE_CLOSE = "T";
	public static final String OHSP_CONTRACT_STATE_CANCEL = "C";

	// HAREKET İŞLEM TİPLERİ
	public static final String OHSP_TRANSACTION_OPEN = "A";
	public static final String OHSP_TRANSACTION_V = "V";
	public static final String OHSP_TRANSACTION_S = "S";


	public static final String ODUNC_ALAN = "Ödünç Alan";
	public static final String ODUNC_VEREN = "Ödünç Veren";
	public static final String VEREN = "LEND";

	// EMİR TİPLERİ
	public static final String OHSP_EMIR_TIPI_TEKLIF = "P";
	public static final String OHSP_EMIR_TIPI_TEKLIF_IYILESTIRME = "C";
	public static final String OHSP_EMIR_TIPI_TALEP = "D";
	public static final String OHSP_EMIR_TIPI_TALEP_IYILESTIRME = "E";
	public static final String OHSP_EMIR_TIPI_GERCEKLESME = "R";
	public static final String OHSP_EMIR_TIPI_ILERI_VALORLU_SOZLESME = "N";

	// OD10 PURPOSE GROUP
	public static final String PURPOSE_PRE_OFFER_OD = "NEW_PRE_OFFER";

	// OD12 PURPOSE GROUP
	public static final String PURPOSE_PRE_OFFER_CANCEL_OD = "CANCEL_PRE_OFFER";

	// OD14 PURPOSE GROUP
	public static final String PURPOSE_PRE_OFFER_CONTROL_OD = "CHECK_PRE_DEMAND_ENTRY";

	// OD16 PURPOSE GROUP
	public static final String PURPOSE_MAKE_CONTRACT_OD = "NEW_CONTRACT_OD";

	// OD18 PURPOSE GROUP
	public static final String PURPOSE_CONTRACT_CLOSE_OD = "CLOSE_CONTRACT";

	// OD19 PURPOSE GROUP
	public static final String PURPOSE_RENEWAL_CONTRACT_OD = "RENEWAL_CONTRACT_OD";

	// OD20 PURPOSE GROUP
	public static final String PURPOSE_CONTRACT_INFO_INCREASE = "INCREASE_CONTRACT_DC";

	// OD22 PURPOSE GROUP
	public static final String PURPOSE_CONTRACT_INFO_INCREASE_CANCEL = "CANCEL_CONTRACT_INCREASE";

	// OD28 PURPOSE GROUP
	public static final String PURPOSE_CONTRACT_CANCEL = "CANCEL_CONTRACT";

	// OD30 OD_ACC_REG_INFOS
	public static final String PURPOSE_OD_ACC_REG_INFOS = "OD_ACC_REG_INFOS";
	public static final String PURPOSE_OD_ACC_REG_INFO_NOTIF = "OD_ACC_REG_INFO_NOTIF";

}
