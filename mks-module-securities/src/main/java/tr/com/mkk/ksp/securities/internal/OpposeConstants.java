/*
 * Created on 28.Tem.2004
 *
 */
package tr.com.mkk.ksp.securities.internal;

/**
 * Oppose sınıflarında kulllanılacak olan sabit değişkenlerin tanımlandığı sınıf
 * 
 * @author toner
 * @author Özlem Ataş
 *
 */
public interface OpposeConstants {


	public static String OPPOSE_PURPOSE_NEW_OPPOSE = "NEW_OPPOSE";
	public static String OPPOSE_PURPOSE_UPDATE_OPPOSE = "UPDATE_OPPOSE";

	public static String OPPOSE_PURPOSE_APPROVE_OPPOSE = "APPROVE_OPPOSE";

	// OP10 İşlem Tipleri
	public static String NORMALDEN_OPPOSEYE = "NO";
	public static String NORMALDEN_IPTALE = "NI";
	public static String OPPOSEDEN_NORMALE = "ON";
	public static String OPPOSEDEN_IPTALE = "OI";

	public static String OPPPOSE = "O";
	public static String NORMAL = "N";
	public static String IPTAL = "X";
	public static String STAT_CODE_GIRIS = "GR";
	public static String STAT_CODE_IPTAL = "IP";

	public static String STAT_CODE_GUNCELLEME = "GN";
	public static String STAT_CODE_ONAY = "ON";

	public static String PROCESS_TYPE_DUZELTME = "GN";
	public static String PROCESS_TYPE_GIRIS = "GR";

	public static String PROCESS_TYPE_CIKIS = "CK";

	public static String STAT_CODE_FOR_DENOM_NORMAL = "N";
	public static String STAT_CODE_FOR_DENOM_OPPOSE = "O";
	public static String STAT_CODE_FOR_DENOM_IPTAL = "I";

	public static final String MESSAGE_MESSAGE_OID = "MESSAGE_OID";



}
