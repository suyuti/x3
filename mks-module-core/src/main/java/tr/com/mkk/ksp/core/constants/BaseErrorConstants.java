package tr.com.mkk.ksp.core.constants;

public interface BaseErrorConstants {

	public final String _0000_errorCode = "0000";

	public final String SYS0_errorCode = "SYS0";
	/** Donanımsal Sistem Hatası */
	public final String SYS1_errorCode = "SYS1";
	/** Servis Dependency undefined */
	public final String SYS2_errorCode = "SYS2";

	/** Undefined Error on DB */
	public final String SYS3_errorCode = "SYS3";

	/** Without ErrorCode, only error message */
	public final String SYS4_errorCode = "SYS4";
	
	public final String SYS9_errorCode = "SYS9";

	/** Sistem Hatası */
	public final String SVR0_errorCode = "SVR0";
	/** TakasBank Prosedür hatası */
	public final String X001_errorCode = "X001";
	/** Query exception */

	public final String X005_errorCode = "X005";
	/**
	 * Sistem Hatasi, Veritabaninda ulasmak istediginiz kayitlar baska bir uygulama tarafindan kullanilmaktadir, az sonra tekrar deneyiniz.
	 */
	public final String XS001_errorCode = "XS001" /** Query exception */
	;
	public final String XS002_errorCode = "XS002"; /** Jdbc exception */
	;
	public final String XS003_errorCode = "XS003"; /** Io exception */
	;
	public final String XS004_errorCode = "XS004"; /** JMS exception */
	;
	public final String XS005_errorCode = "XS005"; /** BatchUpdateException */
	;
	
	

	public final String XS007_errorCode = "XS007";
	/** Soap mesajında başlık bulunamadı. */
	public final String X004_errorCode = "X004";
	public final String XS008_errorCode = "XS008";
	/** Soap mesajında birden fazla başlık bulundu. */
	public final String XS009_errorCode = "XS009";
	/** Soap başlığı beklenen formata uymamaktadır. */
	public final String XS010_errorCode = "XS010";
	/** Servise ait dönüş cevabı bulunamadı. */
	public final String XS011_errorCode = "XS011";
	/** Servis sınıfı bulunamadı */
	public final String XS012_errorCode = "XS012";
	/** Batch yüklenirken hata aldı */
	public final String XS013_errorCode = "XS013";
	public final String XS014_errorCode = "XS014";
	/** Engine yüklenirken hata aldı */
	public final String X007_errorCode = "X007";
	/** Sftp dosya bulunamadı hatası aldı. */
	public final String XS015_errorCode = "XS015";
	/** EJB Exception */
	public final String XS016_errorCode = "XS016";
	/** NotifPrivateKey not exists */
	public final String XS017_errorCode = "XS017";

	/** ConstraintViolationException exists */
	public final String XS018_errorCode = "XS018";
	
	/** HttpRequest InputStream convert to String */
	public final String XS019_errorCode = "XS019";
	
	public final String XS020_errorCode = "XS020";
	
	public final String XS021_errorCode = "XS021";
	
	public final String XS022_errorCode = "XS022";

	public final String M083_errorCode = "M083";
	/** Log atılamadığından işlem gerçekleştirilemedi. */
	public final String M080_errorCode = "M080";
	/** Kayıt kilitlenemediğinde alınan hata */
	public final String T001_errorCode = "T001";
	public final String TM377_errorCode = "TM377";
	/** Bu servisi calistirmaya yetkiniz bulunmamaktadır */

	public final String BS024_errorCode = "BS024";
	/** Bildirim mail gönderimi için sendFlag durumu false */
	public final String BS022_errorCode = "BS022";
	/** download from url exception */

	public final String SP001_errorCode = "SP001";
	/** SP icinde ilgili key bulunamadi. */
	public final String SP002_errorCode = "SP002";
	/** SP icinde ilgili value bulunamadi. */
	public final String SP003_errorCode = "SP003";
	/** Sablon doldurulken hata olustu */
	public final String EMS01_errorCode = "EMS01";

	public final String ERROR_STATE_TRY_AGAIN = "Y";

	public final String MY52_errorCode = "MY52";

	public static final String Bistech_ErrorCode_NQ007 = "NQ007";

	public static final String CPC01_errorCode = "CPC01";
	public static final String CPC02_errorCode = "CPC02";
	public static final String CPC03_errorCode = "CPC03";

	public static final String LCK01_errorCode = "LCK01"; // Lock

	/** Restfull service call */
	public static final String RS001_errorCode = "RS001";
	public static final String RS002_errorCode = "RS002";
	public static final String RS003_errorCode = "RS003";
	
}
