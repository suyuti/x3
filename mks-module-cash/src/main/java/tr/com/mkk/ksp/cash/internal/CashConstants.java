/*
 * Created on 31.May.2004
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.cash.internal;

/**
 * 
 * @author osenkal
 *
 */
public class CashConstants {

	public static final int LOCK_RETRY_COUNT = 100;

	public static final int LOCK_RETRY_TIMEOUT = 1000;

	public static final String CORRBANK_ACC_TRANS_PAYMENT_REF = "CORRBANK_ACC_TRANS_PAYMENT_REF";

	public static final String MERKEZ_BANKASI_UYE_KODU = "TCMB";

	static final String[] turkishLetters = { "Ç", "İ", "Ğ", "Ö", "Ş", "Ü" };

	static final String[] englishLetters = { "C", "I", "G", "O", "S", "U" };

	public static final String CORRBANK_IHRACCI_HESAP = "4084-17-1#4084-16-1#4084-19-1#4084-12-1";

	// MB10 PURPOSE GROUP
	public static final String PURPOSE_DVP_CASH_ENTRY = "NEW_DVP_CASH_ENTRY";
	public static final String PURPOSE_DIVIDENT_PAYMENT_ENTRY = "NEW_DIVIDEND_PAYMENT_ENTRY";
	public static final String PURPOSE_DIVIDENT_PAYMENT_CONFIRM = "CONFIRM_DIVIDEND_PAYMENT";
	public static final String PURPOSE_DIVIDENT_PAYMENT_DEPOSIT = "DEPOSIT_DIVIDEND_PAYMENT";
	public static final String PURPOSE_ALLOTMENT_RIGHT_MEMBER = "NEW_ALLOTMENT_RIGHT_MEMBER";
	public static final String PURPOSE_ALLOTMENT_RIGHT_MEMBER_COMPLETED = "ALLOTMENT_RIGHT_MEMBER_COMPLETED";
	public static final String PURPOSE_CONFIRM_ALLOTMENT_RIGHT_ENTRY = "CONFIRM_ALLOTMENT_RIGHT_ENTRY";
	public static final String PURPOSE_CONFIRM_MEMBER_UNUSED_CASH_ENTRY = "CONFIRM_MEMBER_UNUSED_CASH_ENTRY";
	public static final String PURPOSE_NEW_REDEMPTION_PAYMENT_ENTRY = "NEW_REDEMPTION_PAYMENT_ENTRY";
	public static final String PURPOSE_CONFIRM_REDEMPTION_PAYMENT_ENTRY = "CONFIRM_REDEMPTION_PAYMENT_ENTRY";
	public static final String PURPOSE_REDEMPTION_PAYMENT_DEPOSIT = "REDEMPTION_PAYMENT_DEPOSIT";
	public static final String PURPOSE_REQUEST_CORRBANK_ACC_BALANCE = "REQUEST_CORRBANK_ACC_BALANCE";
	public static final String PURPOSE_INFORM_CORRBANK_ACC_BALANCE = "INFORM_CORRBANK_ACC_BALANCE";
	public static final String PURPOSE_NOTIFY_DIVIDEND_PAYMENT = "NOTIFY_DIVIDEND_PAYMENT";
	public static final String PURPOSE_NOTIFY_REDEMPTION_PAYMENT = "NOTIFY_REDEMPTION_PAYMENT";

	// MB12 PURPOSE GROUP
	public static final String PURPOSE_DIVIDENT_DETAIL_ENTRY_INPUT = "DIVIDEND_DETAIL_ENTRY_INPUT";
	public static final String PURPOSE_NPAR_REPAYMENT_DETAIL_ENTRY = "NPAR_REPAYMENT_DETAIL_ENTRY";
	public static final String PURPOSE_APPROVE_DIVIDEND_DETAIL_ENTRY_INPUT = "APPROVE_DIVIDEND_DETAIL_ENTRY_INPUT";
	public static final String PURPOSE_APPROVE_DIVIDEND_DETAIL_ENTRY_CANCEL = "APPROVE_DIVIDEND_DETAIL_ENTRY_CANCEL";
	public static final String PURPOSE_NPAR_REPAYMENT_DETAIL_APPROVE = "NPAR_REPAYMENT_DETAIL_APPROVE";
	public static final String PURPOSE_REFUSE_DIVIDEND_DETAIL_ENTRY_INPUT = "REFUSE_DIVIDEND_DETAIL_ENTRY_INPUT";
	public static final String PURPOSE_REFUSE_DIVIDEND_DETAIL_ENTRY_CANCEL = "REFUSE_DIVIDEND_DETAIL_ENTRY_CANCEL";
	public static final String PURPOSE_NPAR_REPAYMENT_DETAIL_CANCEL = "NPAR_REPAYMENT_DETAIL_CANCEL";
	public static final String PURPOSE_CONFIRM_NPAR_REPAYMENT_CASH_ENTRY = "CONFIRM_NPAR_REPAYMENT_CASH_ENTRY";
	public static final String PURPOSE_NPAR_REPAYMENT_CASH_ENTRY = "NPAR_REPAYMENT_CASH_ENTRY";

	// MB14 PURPOSE GROUP
	public static final String PURPOSE_CORRBANK_TRANS_UPDATE_ENTRY = "CORRBANK_TRANS_UPDATE_ENTRY";
	public static final String PURPOSE_CORRBANK_TRANS_UPDATE_APPROVE = "CORRBANK_TRANS_UPDATE_APPROVE";
	public static final String PURPOSE_CORRBANK_TRANS_UPDATE_CANCEL = "CORRBANK_TRANS_UPDATE_CANCEL";

	public static final String PURPOSE_MB14_APPROVE_DIVIDEND = "MB14_APPROVE_DIVIDEND";
	public static final String PURPOSE_MB14_APPROVE_ALLOTMENT = "MB14_APPROVE_ALLOTMENT";
	public static final String PURPOSE_MB14_APPROVE_UNUSED_CASH = "MB14_APPROVE_UNUSED_CASH";
	public static final String PURPOSE_MB14_APPROVE_REDEMPTION_PAYMENT = "MB14_APPROVE_REDEMPTION_PAYMENT";

	// MB18 PURPOSE GROUP
	public static final String PURPOSE_UNUSED_CASH_OUTPUT_ENTRY = "UNUSED_CASH_OUTPUT_ENTRY";
	public static final String PURPOSE_UNUSED_CASH_OUTPUT_APPROVE = "UNUSED_CASH_OUTPUT_APPROVE";
	public static final String PURPOSE_UNUSED_CASH_OUTPUT_CANCEL = "UNUSED_CASH_OUTPUT_CANCEL";

	public static final String bedelliCorrBankAccTypeCode = "13";
	public static final String temettuCorrBankAccTypeCode = "12";
	public static final String itfaBankAccTypeCode = "14";
	public static final String hczItfaCorrBankAccTypeCode = "15";
	public static final String ostHczItfaCorrBankAccTypeCode = "17";

	public static final String tvsBranchCode = "99999";
	public static final String tvsBankCode = "0132";

	public static final String OP_STAT_GR = "GR";
	public static final String OP_STAT_ON = "ON";
	public static final String OP_STAT_IP = "IP";

	public static final String PROCESS_TYPE_E = "E";
	public static final String PROCESS_TYPE_C = "C";

	public static final String AP_FLAG_A = "A";
	public static final String AP_FLAG_P = "P";

	// Muhabir Banka Nakit Hareket tipleri
	public static final String TEMETTU = "1";
	public static final String BEDELLI = "2";
	public static final String KULLANILMAYAN_NAKIT_CIKISI = "3";
	public static final String ITFALI = "4";

	// MB10 Hesap Numara
	public static final String MKK_ACCOUNT_NO_4084_16_1 = "4084-16-1";
	public static final String MKK_ACCOUNT_NO_4084_12_1 = "4084-12-1";

}