package tr.com.mkk.ksp.invblockage.internal;

public interface YBConstants {

	public String INVESTOR_BLOCKAGE_AUTO_CREATE = "GP";
	public String INVESTOR_BLOCKAGE_AUTO_CANCEL = "GL";

	// Yatırımcı Blokaj Kodları(Koyma/Çözme)
	public String INVESTOR_BLOCKAGE_CREATE = "P";
	public String INVESTOR_BLOCKAGE_CANCEL = "L";

	public String purposeYBBatch = "XB_YB_BATCH";

	// YB10 PURPOSE GROUP
	public static final String PURPOSE_YB10 = "SIM_INV_BLOCKAGE";

	// YB22 PURPOSE GROUP
	public static final String PURPOSE_YB22 = "OTO_BLOCKAGE_INSTRUCTION";

	// YB26 PURPOSE GROUP
	public static final String PURPOSE_YB26 = "CANCEL_OTO_BLOCKAGE_INSTRUCTION";
	
	public static final String INV_BLK_CREATE_START_TIME_PARAM = "CREATE_START";
	public static final String INV_BLK_CREATE_END_TIME_PARAM = "CREATE_END";
	public static final String INV_BLK_CANCEL_START_TIME_PARAM = "CANCEL_START";
	public static final String INV_BLK_CANCEL_END_TIME_PARAM = "CANCEL_END";
	public static final String INV_EYAT_AUTO_BLK_CREATE_START_PARAM = "EYAT_AUTO_BLK_CREATE_START";
	public static final String INV_EYAT_AUTO_BLK_CREATE_END_PARAM = "EYAT_AUTO_BLK_CREATE_END";


}
