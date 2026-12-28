package tr.com.mkk.ksp.erec.internal;

public interface ErecConstants {

	// PURPOSES
	public static final String PURPOSE_GS30_NEW_REQ_WITHDRAW = "GS30_NEW_REQ_WITHDRAW";
	public static final String PURPOSE_GS32_APPROVE_REQ_WITHDRAW = "GS32_APPROVE_REQ_WITHDRAW";
	public static final String PURPOSE_GS32_CANCEL_REQ_WITHDRAW = "GS32_CANCEL_REQ_WITHDRAW";
	public static final String PURPOSE_GS34_FIRST_ACCEPT_REQ_WITHDRAW = "GS34_FIRST_ACCEPT_REQ_WITHDRAW";
	public static final String PURPOSE_GS34_CANCEL_REQ_WITHDRAW = "GS34_CANCEL_REQ_WITHDRAW";
	public static final String PURPOSE_GS36_ACCEPT_REQ_WITHDRAW = "GS36_ACCEPT_REQ_WITHDRAW";
	public static final String PURPOSE_GS36_CANCEL_REQ_WITHDRAW = "GS36_CANCEL_REQ_WITHDRAW";

	public static final String PURPOSE_GS24_APPROVE_INV_FIRM_RESERVATION = "GS24_APPROVE_INV_FIRM_RESERVATION";
	public static final String PURPOSE_GS24_CANCEL_INV_FIRM_RESERVATION = "GS24_CANCEL_INV_FIRM_RESERVATION";
	public static final String PURPOSE_GS26_APPROVE_ACCEPTANCE_OF_ISSUER = "GS26_APPROVE_ACCEPTANCE_OF_ISSUER";
	public static final String PURPOSE_GS26_APPROVE_REFUSAL_OF_ISSUER = "GS26_APPROVE_REFUSAL_OF_ISSUER";
	public static final String PURPOSE_GS26_CANCEL_ACCEPTANCE_OF_ISSUER = "GS26_CANCEL_ACCEPTANCE_OF_ISSUER";
	public static final String PURPOSE_GS26_CANCEL_REFUSAL_OF_ISSUER = "GS26_CANCEL_REFUSAL_OF_ISSUER";
	public static final String PURPOSE_GS20_NEW_PRIMARY_OBLIGATION_REQUEST = "NEW_PRIMARY_OBLIGATION_REQUEST";
	public static final String PURPOSE_GS22_APPROVE_PRIMARY_OBLIGATION_REQUEST = "APPROVE_PRIMARY_OBLIGATION_REQUEST";
	public static final String PURPOSE_GS22_CANCEL_PRIMARY_OBLIGATION_REQUEST = "CANCEL_PRIMARY_OBLIGATION_REQUEST";
	public static final String PURPOSE_GS22_CANCEL_APPROVED_PRIMARY_OBLIGATION_REQUEST = "CANCEL_APPROVED_PRIMARY_OBLIGATION_REQUEST";
	public static final String PURPOSE_GS22_APPROVE_APPROVED_PRIMARY_OBLIGATION_CANCEL_REQUEST = "APPROVE_APPROVED_PRIMARY_OBLIGATION_CANCEL_REQUEST";
	public static final String PURPOSE_GS22_CANCEL_APPROVED_PRIMARY_OBLIGATION_CANCEL_REQUEST = "CANCEL_APPROVED_PRIMARY_OBLIGATION_CANCEL_REQUEST";

	public static final String PURPOSE_GS10_NEW_PROJECT_REQ = "GS10_NEW_PROJECT_DETAIL";
	public static final String PURPOSE_GS10_UPDATE_PROJECT_REQ = "GS10_UPDATE_PROJECT_DETAIL";
	public static final String PURPOSE_GS10_DELETE_PROJECT_REQ = "GS10_DELETE_PROJECT_DETAIL";

	public static final String PURPOSE_GS12_NEW_FLAT_REQ = "GS12_NEW_FLAT_DETAIL";
	public static final String PURPOSE_GS12_UPDATE_FLAT_REQ = "GS12_UPDATE_FLAT_DETAIL";
	public static final String PURPOSE_GS12_DELETE_FLAT_REQ = "GS12_DELETE_FLAT_DETAIL";

	public static final String PURPOSE_GM14_NEW_GMS_INFO = "NEW_GMS_INFO";
	public static final String PURPOSE_GM14_UPDATE_GMS_INFO = "UPDATE_GMS_INFO";
	public static final String PURPOSE_GM16_APPROVE_GMS_INFO = "APPROVE_GMS_INFO";
	public static final String PURPOSE_GM16_CANCEL_GMS_INFO = "CANCEL_GMS_INFO";
	public static final String PURPOSE_MT564NEWK_GMS = "MT564NEWK_GMS";
	public static final String PURPOSE_MT564UPDK_GMS = "MT564UPDK_GMS";

	public static final String GMS_UPDATE = "UPDATE";
	public static final String GMS_NEW = "NEW";
	public static final String GMS_LOAD = "LOAD";
	public static final String GMS_APPROVE = "APPROVE";
	public static final String GMS_CANCEL = "CANCEL";

	/**
	 * Durum Kodları
	 */
	public static final String OP_STAT_GIRIS = "GR";
	public static final String OP_STAT_GUNCELLEME = "GN";
	public static final String OP_STAT_GIRIS_ONAY = "ON";
	public static final String OP_STAT_GIRIS_IPTAL = "IP";
	public static final String OP_STAT_ONAY_IPTAL_GIRIS = "IG";
	public static final String OP_STAT_ONAY_IPTAL_ONAY = "IO";

	public static final String OP_STAT_KABUL_GIRIS = "KG";
	public static final String OP_STAT_KABUL_ONAY = "KO";
	public static final String OP_STAT_RED_GIRIS = "RG";
	public static final String OP_STAT_RED_ONAY = "RO";
	public static final String OP_STAT_CAYMA_ONAY = "CO";
	public static final String OP_STAT_BATCH_IPTAL = "BI";
	public static final String OP_STAT_HACIZ_IPTAL = "HI";

	public static final String OP_TYPE_AKTIF = "A";
	public static final String OP_TYPE_PASIF = "P";

	public static final String OP_TYPE_INSERT = "I";
	public static final String OP_TYPE_UPDATE = "U";
	public static final String OP_TYPE_DELETE = "D";

	public static final String WITHDRAW = "1";
	public static final String REZERVE = "Y";
	public static final String REZERVE_IPTAL = "N";

	/**
	 * Talimat Kodları
	 */
	public static final String INST_CODE_GSBLK = "GSBLK";
	public static final String INST_CODE_GSBLC = "GSBLC";
	public static final String INST_CODE_GSCBC = "GSCBC";
	public static final String INST_CODE_GSIBL = "GSIBL";
	public static final String INST_CODE_GSCBZ = "GSCBZ";

	/**
	 * Alt Hesaplar
	 */
	public static final String SUB_ACC_GSBL = "GSBL";

	public static final String IHRACH = "IHRACH";

	public static final String PROCESS_TYPE_DEFINITION = "T";
	public static final String PROCESS_TYPE_CANCEL = "S";

	public static final String GS22_TEMPLATE_CODE = "GS22_NOTIF_TEMPLATE";
}
