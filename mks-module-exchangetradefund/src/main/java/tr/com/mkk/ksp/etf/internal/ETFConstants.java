/*
 * Created on 15.Nis.2005
 *
 * To change the template for this generated file go to
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.etf.internal;

/**
 * @author aguner
 *
 *         ETF modülüne ait sistem sabitlerinin tanımlandığı sınıf.
 */
public interface ETFConstants {

	// BF10 PURPOSE
	public static final String BF10_PURPOSE = "BF10_MAKE_BLOKAGE";
	public static final String BF10_PURPOSE_2 = "BF10_CANCEL_BLOKAGE";

	// BF12 PURPOSE
	public static final String BF12_PURPOSE = "BF12_CREATION_REDEMPTION";

	// Talimat Kodları
	public static final String BORSA_YATIRIM_FONLARI_BLOKAJ_TALIMATI = "BFBLK";
	public static final String BORSA_YATIRIM_FONLARI_BLOKAJ_COZME_TALIMATI = "BFBKC";

	public static final String BORSA_YATIRIM_FONLARI_CREATION_TALIMATI_HS = "HSCRT";
	public static final String BORSA_YATIRIM_FONLARI_CREATION_TALIMATI_EF = "EFCRT";

	public static final String BORSA_YATIRIM_FONLARI_REDEMTION_TALIMATI_HS = "HSRDM";
	public static final String BORSA_YATIRIM_FONLARI_REDEMTION_TALIMATI_EF = "EFRDM";

	// BF12 OPERATION TYPES
	public static final String CREATION_OPERATION = "C";
	public static final String REDEMPTION_OPERATION = "R";

	public static final String BYF_SEC_CLASS_CODE = "BYF";
	public static final String BF16_FILE_NAME = "BYFTMT";

	public static final String BYF_CSV_EXTENSION = ".csv";
	public static final String BF17_FILENAME = "BYFTMTTVS";

}
