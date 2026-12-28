
package tr.com.mkk.ksp.account.presentation.aurora;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.account.internal.AccountConstants;
import tr.com.mkk.ksp.common.JdbcUtil;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * @author toner
 *
 *         Window - Preferences - Java - Code Style - Code Templates
 */

public class TH202AU extends AuroraScreenUI {

	private static Integer MAX_REPORT_ROW;


	@AuroraService(serviceName = AuroraServiceEnum.MKK_TH202AU_KIMLIK_SORGU, messagePurpose = AuroraPurposeEnum.PURPOSE_TH202_QUERY_INVESTOR_IDENTITY) //
	public static CSBag getIdQueryDetail(CSBag bagIn) throws CSException {

		int adMinCharLength = 0;
		int soyadMinCharLength = 0;
		int unvanMinCharLength = 0;

		try {
			adMinCharLength = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode("ACCOUNT_TH202_FIRST_NAME_MIN_SIZE", "3").getKeyValue());
			soyadMinCharLength = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode("ACCOUNT_TH202_LAST_NAME_MIN_SIZE", "3").getKeyValue());
			unvanMinCharLength = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode("ACCOUNT_TH202_TITLE_MIN_SIZE", "3").getKeyValue());
			MAX_REPORT_ROW = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode(AccountConstants.ACCOUNT_TH202_MAX_ROW_COUNT, "100").getKeyValue());
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
		}

		String ad = bagIn.get("AD").toString();
		String soyad = bagIn.get("SOYAD").toString();
		String unvan = bagIn.get("UNVAN").toString();

		if (StringUtils.isNotEmpty(ad) && ad.length() < adMinCharLength) {
			ExceptionHandler.throwCSException("'Ad' alanina en az " + adMinCharLength + " karakter girilmelidir.");
		}
		if (StringUtils.isNotEmpty(soyad) && soyad.length() < soyadMinCharLength) {
			ExceptionHandler.throwCSException("'Soyad' alanina en az " + soyadMinCharLength + " karakter girilmelidir.");
		}
		if (StringUtils.isNotEmpty(unvan) && unvan.length() < unvanMinCharLength) {
			ExceptionHandler.throwCSException("'Ünvan' alanina en az " + unvanMinCharLength + " karakter girilmelidir.");
		}

		try {
			createMessage(bagIn, KSPConstants.HESAP, AccountConstants.PURPOSE_TH202_QUERY_INVESTOR_IDENTITY);
		}
		catch (Exception e) {
			handleException(e);
		}

		CSBag bagOut = new CSBag();
		String sqlStr = "";
		sqlStr += "SELECT * FROM ( ";
		sqlStr += "	SELECT /* RP066 - Kimlik Sorgu Ekranı */ DISTINCT ";
		sqlStr += "		  investor.REGISTRY_NO, ";
		sqlStr += "		  investor.FOREIGN_FLG as FOREIGN_FLG, ";
		sqlStr += "		  decode(investor.FOREIGN_FLG,'D','Yerli','R','Yabancı') as FOREIGN_FLG_DESC, ";
		sqlStr += "		  investor.GERCEK_TUZEL, ";
		sqlStr += "		  decode(investor.GERCEK_TUZEL,'R','Gerçek','L','Tüzel','F','Fon','T','Yatırım Ortaklığı','O','Diğer','H','Hepsi') as GERCEK_TUZEL_DESC, ";
		sqlStr += "		  investor.TAXPAYER_TYPE MUKELLEF_TURU, ";
		sqlStr += "		  decode(investor.TAXPAYER_TYPE,'U','Tam Mükellef','L','Dar Mükellef') as TAXPAYER_TYPE_DESC, ";
		sqlStr += "		  investor.FIRST_NAME AD, ";
		sqlStr += "		  investor.LAST_NAME SOYAD, ";
		sqlStr += "		  investor.TITLE UNVAN, ";
		sqlStr += "		  investor.MERNIS, ";
		sqlStr += "		  investor.FATHER_NAME BABA_ADI, ";
		sqlStr += "		  investor.MOTHER_NAME ANNE_ADI, ";
		sqlStr += "		  to_char(investor.BIRTH_DATE, 'YYYYMMDD') as DOGUM_TARIHI, ";
		sqlStr += "		  decode(investor.GENDER,'F','Kadın','M','Erkek') as CINSIYETI, ";
		sqlStr += "		  investor.GENDER GENDER_CODE, ";
		sqlStr += "		  investor.TAX_NO VERGI_NO, ";
		sqlStr += "		  investor.OLD_TAX_NO ESKI_VERGI_NO, ";
		sqlStr += "		  investor.INV_STAT, ";
		sqlStr += "		  to_char(investor.REGNO_DATE, 'YYYYMMDD') as REGNO_DATE, ";
		sqlStr += "		  investor.BIRTH_PLACE DOGUM_YERI, ";
		sqlStr += "		  investor.NUF_KAYIT_IL, ";
		sqlStr += "		  cityNuf.CITY_DESC NUF_KAYIT_IL_DESC, ";
		sqlStr += "		  investor.NUF_KAYIT_ILCE, ";
		sqlStr += "		  investor.NUF_KAYIT_MAH_KOY NUF_KAYIT_MAH_KOY, ";
		sqlStr += "		  investor.VOLUME_NO CILT_NO, ";
		sqlStr += "		  investor.FAMILY_ROW_NO AILE_SIRA_NO, ";
		sqlStr += "		  investor.ROW_NO SIRA_NO, ";
		sqlStr += "		  COUN.COUNTY_DESC ADRES_ILCE, ";
		sqlStr += "		  COUN.COUNTY_CODE COUNTY, ";
		sqlStr += "		  investor.TAX_DEPT VERGI_DAIRESI, ";
		sqlStr += "		  sector.SECTOR_DESC SEKTOR_KODU, ";
		sqlStr += "		  sector.SECTOR_CODE, ";
		sqlStr += "		  subsector.SUB_SECTOR_DESC ALT_SEKTOR_KODU, ";
		sqlStr += "		  subsector.SUB_SECTOR_CODE, ";
		sqlStr += "		  MEMBERLOG.MBR_ID UYE, ";
		sqlStr += "		  city.CITY_DESC ADRES_IL, ";
		sqlStr += "		  city.CITY_CODE CITY, ";
		sqlStr += "		  investor.ID_SERIAL_NO KIMLIK_SERI_NO, ";
		sqlStr += "		  COUNT.COUNTRY_CODE ULKE, ";
		sqlStr += "		  investor.LEI SWIFT, ";
		sqlStr += "		  investor.MERSIS MERSIS, ";
		sqlStr += "		  investor.MERSIS_TITLE MERSIS_TITLE ";
		sqlStr += "  FROM CITIES city, ";
		sqlStr += "       CITIES cityNuf, ";
		sqlStr += "       ADDRESSES address, ";
		sqlStr += "       INVESTORS investor, ";
		sqlStr += "       SECTORS sector, ";
		sqlStr += "       SUB_SECTORS subsector, ";
		sqlStr += "       MEMBERS MEMBERLOG, ";
		sqlStr += "       COUNTIES COUN, ";
		sqlStr += "       COUNTRIES COUNT ";
		sqlStr += "  WHERE investor.RECORD_STATUS='A' ";
		sqlStr += "	   AND CITYNUF.RECORD_STATUS(+)='A' ";
		sqlStr += "	   AND address.RECORD_STATUS(+)='A' ";
		sqlStr += "	   AND COUN.RECORD_STATUS(+)='A' ";
		sqlStr += "	   AND COUNT.RECORD_STATUS(+)='A' ";
		sqlStr += "	   AND MEMBERLOG.RECORD_STATUS(+)='A' ";
		sqlStr += "	   AND SECTOR.RECORD_STATUS(+)='A' ";
		sqlStr += "	   AND SUBSECTOR.RECORD_STATUS(+)='A' ";
		sqlStr += "	   AND investor.SECTOR_CODE_OID=sector.OBJID(+) ";
		sqlStr += "	   AND investor.SUB_SECTOR_CODE_OID=subsector.OBJID(+) ";
		sqlStr += "	   AND investor.OBJID = address.REGISTRY_NO_OID(+)  ";
		sqlStr += "	   AND city.OBJID(+) = address.CITY_ID_OID ";
		sqlStr += "	   AND cityNuf.CITY_CODE(+) = investor.NUF_KAYIT_IL ";
		sqlStr += "	   AND address.ADDRESS_CLASS (+) = '" + KSPConstants.ADRES_IRTIBAT + "' ";
		sqlStr += "	   AND INVESTOR.REG_CREATOR_MBR_ID_OID=MEMBERLOG.OBJID(+)  ";
		sqlStr += "	   AND address.TOWNSHIP = COUN.COUNTY_CODE(+) ";
		sqlStr += "	   AND investor.COUNTRY_CODE_OID = COUNT.OBJID(+) ";

		ArrayList<String> parameters = new ArrayList<String>();
		// SICIL_NO
		String sicilNo = bagIn.get("SICIL_NO").toString();
		if (!StringUtils.isEmpty(sicilNo)) {
			sqlStr = sqlStr + " AND investor.REGISTRY_NO = ? ";
			parameters.add(sicilNo);
		}

		// UYRUK
		String uyruk = bagIn.get("UYRUK").toString();
		if (!StringUtils.isEmpty(uyruk)) {
			sqlStr = sqlStr + "AND investor.FOREIGN_FLG = ? ";
			parameters.add(uyruk);
		}

		// KIMLIK_TIPI
		String kimlikTipi = bagIn.get("KIMLIK_TIPI").toString();
		if (!StringUtils.isEmpty(kimlikTipi)) {
			sqlStr = sqlStr + "AND investor.GERCEK_TUZEL = ? ";
			parameters.add(kimlikTipi);
		}

		// MUKELLEF_TURU
		String mukellefTuru = bagIn.get("MUKELLEF_TURU").toString();
		if (!StringUtils.isEmpty(mukellefTuru)) {
			sqlStr = sqlStr + "AND investor.TAXPAYER_TYPE = ? ";
			parameters.add(mukellefTuru);
		}

		// FIRST_NAME
		if (!StringUtils.isEmpty(ad)) {
			sqlStr = sqlStr + "AND investor.FIRST_NAME LIKE ? ";
			parameters.add(ad.concat("%"));
		}

		// LAST_NAME
		if (StringUtils.isNotEmpty(soyad)) {
			sqlStr = sqlStr + "AND investor.LAST_NAME LIKE ? ";
			parameters.add(soyad.concat("%"));
		}

		if (StringUtils.isNotEmpty(unvan)) {
			sqlStr = sqlStr + "AND investor.TITLE LIKE ? ";
			parameters.add(unvan.concat("%"));
		}

		// MERNIS
		String mernis = bagIn.get("MERNIS").toString();
		if (StringUtils.isNotEmpty(mernis)) {
			sqlStr = sqlStr + "AND investor.MERNIS = ? ";
			parameters.add(mernis);
		}

		// BABA_ADI
		String babaAdi = bagIn.get("BABA_ADI").toString();
		if (StringUtils.isNotEmpty(babaAdi)) {
			sqlStr = sqlStr + "AND investor.FATHER_NAME LIKE ? ";
			parameters.add(babaAdi.concat("%"));
		}

		// ANNE_ADI
		String anneAdi = bagIn.get("ANNE_ADI").toString();
		if (StringUtils.isNotEmpty(anneAdi)) {
			sqlStr = sqlStr + "AND investor.MOTHER_NAME LIKE ? ";
			parameters.add(anneAdi.concat("%"));
		}

		// DOGUM_TARIHI
		String dogumTarihi = bagIn.get("DOGUM_TARIHI").toString();
		if (StringUtils.isNotEmpty(dogumTarihi)) {
			sqlStr = sqlStr + "AND TO_CHAR(investor.BIRTH_DATE,'YYYYMMDD') = ? ";
			parameters.add(dogumTarihi);
		}

		// GENDER
		String cinsiyet = bagIn.get("CINSIYETI").toString();
		if (StringUtils.isNotEmpty(cinsiyet)) {
			sqlStr = sqlStr + "AND investor.GENDER = ? ";
			parameters.add(cinsiyet);
		}


		String vergiNo = bagIn.get("VERGI_NO").toString();
		if (StringUtils.isNotEmpty(vergiNo)) {
			sqlStr = sqlStr + "AND investor.TAX_NO = ? ";
			parameters.add(vergiNo);
		}

		String eskiVergiNo = bagIn.get("ESKI_VERGI_NO").toString();
		if (StringUtils.isNotEmpty(eskiVergiNo)) {
			sqlStr = sqlStr + "AND investor.OLD_TAX_NO = ? ";
			parameters.add(eskiVergiNo);
		}

		// SICIL_DURUMU
		String sicilDurumu = bagIn.get("SICIL_DURUMU").toString();
		if (StringUtils.isNotEmpty(sicilDurumu)) {
			sqlStr = sqlStr + "AND investor.INV_STAT = ? ";
			parameters.add(sicilDurumu);
		}

		// SICIL_TARIHI
		String sicilTarihi = bagIn.get("SICIL_TARIHI").toString();
		if (StringUtils.isNotEmpty(sicilTarihi)) {
			sqlStr = sqlStr + "AND TO_CHAR(investor.REGNO_DATE,'YYYYMMDD') = ? ";
			parameters.add(sicilTarihi);
		}

		// DOGUM_YERI
		String dogumYeri = bagIn.get("DOGUM_YERI").toString();
		if (StringUtils.isNotEmpty(dogumYeri)) {
			sqlStr = sqlStr + "AND investor.BIRTH_PLACE = ? ";
			parameters.add(dogumYeri);
		}

		// NUF_KAYIT_IL
		String nüfusKayitIL = bagIn.get("NUF_KAYIT_IL").toString();
		if (StringUtils.isNotEmpty(nüfusKayitIL)) {
			sqlStr = sqlStr + "AND investor.NUF_KAYIT_IL = ? ";
			parameters.add(nüfusKayitIL);
		}

		// NUF_KAYIT_ILCE
		String nüfusKayitIlce = bagIn.get("NUF_KAYIT_ILCE").toString();
		if (StringUtils.isNotEmpty(nüfusKayitIlce)) {
			sqlStr = sqlStr + "AND investor.NUF_KAYIT_ILCE = ? ";
			parameters.add(nüfusKayitIlce);
		}

		// VERGI_DAIRESI
		String vergiDairesi = bagIn.get("VERGI_DAIRESI").toString();
		if (StringUtils.isNotEmpty(vergiDairesi)) {
			sqlStr = sqlStr + "AND investor.TAX_DEPT = ? ";
			parameters.add(vergiDairesi);
		}

		// SEKTOR_KODU
		String sektorKodu = bagIn.get("SEKTOR_KODU").toString();
		if (StringUtils.isNotEmpty(sektorKodu)) {
			sqlStr = sqlStr + "AND sector.SECTOR_CODE = ? ";
			parameters.add(sektorKodu);
		}

		// ALT_SEKTOR_KODU
		String altSektorKodu = bagIn.get("ALT_SEKTOR_KODU").toString();
		if (StringUtils.isNotEmpty(altSektorKodu)) {
			sqlStr = sqlStr + "AND subsector.SUB_SECTOR_CODE = ? ";
			parameters.add(altSektorKodu);
		}

		// MBR_ID
		String uye = bagIn.get("UYE").toString();
		if (StringUtils.isNotEmpty(uye)) {
			sqlStr = sqlStr + "AND MEMBERLOG.MBR_ID = ? ";
			parameters.add(uye);
		}

		// ADRES_IL
		String adresiIL = bagIn.get("ADRES_IL").toString();
		if (StringUtils.isNotEmpty(adresiIL)) {
			sqlStr = sqlStr + "AND city.CITY_CODE = ? ";
			parameters.add(adresiIL);
		}

		// ADRES_ILCE
		String adresIlce = bagIn.get("ADRES_ILCE").toString();
		if (StringUtils.isNotEmpty(adresIlce)) {
			sqlStr += "AND COUN.COUNTY_CODE = ? ";
			parameters.add(adresIlce);
		}

		// KIMLIK_SERI_NO
		String kimlikSeriNo = bagIn.get("KIMLIK_SERI_NO").toString();
		if (StringUtils.isNotEmpty(kimlikSeriNo)) {
			sqlStr += "AND investor.ID_SERIAL_NO = ? ";
			parameters.add(kimlikSeriNo);
		}

		// ULKE
		String ulke = bagIn.get("ULKE").toString();
		if (StringUtils.isNotEmpty(ulke)) {
			sqlStr += "AND COUNT.COUNTRY_CODE = ? ";
			parameters.add(ulke);
		}

		// SWIFT
		String swift = bagIn.get("SWIFT").toString();
		if (StringUtils.isNotEmpty(swift)) {
			sqlStr += "AND investor.LEI = ? ";
			parameters.add(swift);
		}



		// NUF_KAYIT_MAH_KOY
		String nufusKayitMahalleKoy = bagIn.get("NUF_KAYIT_MAH_KOY").toString();
		if (StringUtils.isNotEmpty(nufusKayitMahalleKoy)) {
			sqlStr += "AND investor.NUF_KAYIT_MAH_KOY = ? ";
			parameters.add(nufusKayitMahalleKoy);
		}

		// CILT_NO
		String ciltNo = bagIn.get("CILT_NO").toString();
		if (StringUtils.isNotEmpty(ciltNo)) {
			sqlStr += "AND investor.VOLUME_NO = ? ";
			parameters.add(ciltNo);
		}

		// AILE_SIRA_NO
		String aileSiraNo = bagIn.get("AILE_SIRA_NO").toString();
		if (StringUtils.isNotEmpty(aileSiraNo)) {
			sqlStr += "AND investor.FAMILY_ROW_NO = ?";
			parameters.add(aileSiraNo);
		}

		// SIRA_NO
		String siraNo = bagIn.get("SIRA_NO").toString();
		if (StringUtils.isNotEmpty(siraNo)) {
			sqlStr += "AND investor.ROW_NO = ?";
			parameters.add(siraNo);
		}

		// MERSIS
		String mersis = bagIn.get("MERSIS").toString();
		if (StringUtils.isNotEmpty(mersis)) {
			sqlStr += "AND investor.MERSIS = ?";
			parameters.add(mersis);
		}

		// MERSIS
		String mersisTitle = bagIn.get("MERSIS_TITLE").toString();
		if (StringUtils.isNotEmpty(mersisTitle)) {
			sqlStr += "AND investor.MERSIS_TITLE = ?";
			parameters.add(mersisTitle);
		}

		sqlStr = sqlStr + " ORDER BY investor.FIRST_NAME,investor.LAST_NAME,investor.MOTHER_NAME,investor.FATHER_NAME ";
		sqlStr += " ) WHERE ROWNUM < " + (MAX_REPORT_ROW + 5);

		bagOut.put("SQL_STR", sqlStr);
		Connection conn = null;
		PreparedStatement prepStmt = null;
		ResultSet result = null;

		try {
			conn = JdbcUtil.getConnection(KSPConstants.RAPORDS);
			prepStmt = conn.prepareStatement(sqlStr);
			for (int i = 0; i < parameters.size(); i++)
				prepStmt.setString(i + 1, parameters.get(i));

			result = prepStmt.executeQuery();
			int row = 0;
			while (result.next()) {
				bagOut.put("TABLE", row, "SICIL_NO", result.getString("REGISTRY_NO"));
				bagOut.put("TABLE", row, "UYRUK_DESC", result.getString("FOREIGN_FLG"));
				bagOut.put("TABLE", row, "UYRUK", result.getString("FOREIGN_FLG_DESC"));
				bagOut.put("TABLE", row, "AD", result.getString("AD"));
				bagOut.put("TABLE", row, "SOYAD", result.getString("SOYAD"));
				bagOut.put("TABLE", row, "UNVAN", result.getString("UNVAN"));
				bagOut.put("TABLE", row, "CINSIYETI", result.getString("CINSIYETI"));
				bagOut.put("TABLE", row, "MERNIS", result.getString("MERNIS"));
				bagOut.put("TABLE", row, "VERGI_NO", result.getString("VERGI_NO"));
				bagOut.put("TABLE", row, "ESKI_VERGI_NO", result.getString("ESKI_VERGI_NO"));
				bagOut.put("TABLE", row, "DOGUM_YERI", result.getString("DOGUM_YERI"));
				bagOut.put("TABLE", row, "DOGUM_TARIHI", result.getString("DOGUM_TARIHI"));
				bagOut.put("TABLE", row, "BABA_ADI", result.getString("BABA_ADI"));
				bagOut.put("TABLE", row, "ANNE_ADI", result.getString("ANNE_ADI"));
				bagOut.put("TABLE", row, "VERGI_DAIRESI", result.getString("VERGI_DAIRESI"));
				bagOut.put("TABLE", row, "MUKELLEF_TURU_DESC", result.getString("MUKELLEF_TURU"));
				bagOut.put("TABLE", row, "MUKELLEF_TURU", result.getString("TAXPAYER_TYPE_DESC"));
				bagOut.put("TABLE", row, "KIMLIK_TIPI_DESC", result.getString("GERCEK_TUZEL"));
				bagOut.put("TABLE", row, "KIMLIK_TIPI", result.getString("GERCEK_TUZEL_DESC"));
				bagOut.put("TABLE", row, "NUF_KAYIT_IL_DESC", result.getString("NUF_KAYIT_IL"));
				bagOut.put("TABLE", row, "NUF_KAYIT_IL", result.getString("NUF_KAYIT_IL_DESC"));
				bagOut.put("TABLE", row, "NUF_KAYIT_ILCE", result.getString("NUF_KAYIT_ILCE"));
				bagOut.put("TABLE", row, "NUF_KAYIT_MAH_KOY", result.getString("NUF_KAYIT_MAH_KOY"));
				bagOut.put("TABLE", row, "CILT_NO", result.getString("CILT_NO"));
				bagOut.put("TABLE", row, "AILE_SIRA_NO", result.getString("AILE_SIRA_NO"));
				bagOut.put("TABLE", row, "SIRA_NO", result.getString("SIRA_NO"));
				bagOut.put("TABLE", row, "SEKTOR_KODU", result.getString("SEKTOR_KODU"));
				bagOut.put("TABLE", row, "ALT_SEKTOR_KODU", result.getString("ALT_SEKTOR_KODU"));
				bagOut.put("TABLE", row, "SICIL_DURUMU", result.getString("INV_STAT"));
				bagOut.put("TABLE", row, "SICIL_TARIHI", result.getString("REGNO_DATE"));
				bagOut.put("TABLE", row, "UYE", result.getString("UYE"));
				bagOut.put("TABLE", row, "ADRES_IL", result.getString("ADRES_IL"));
				bagOut.put("TABLE", row, "CITY", result.getString("CITY"));
				bagOut.put("TABLE", row, "ADRES_ILCE", result.getString("ADRES_ILCE"));
				bagOut.put("TABLE", row, "COUNTY", result.getString("COUNTY"));
				bagOut.put("TABLE", row, "SECTOR_CODE", result.getString("SECTOR_CODE"));
				bagOut.put("TABLE", row, "SUB_SECTOR_CODE", result.getString("SUB_SECTOR_CODE"));
				bagOut.put("TABLE", row, "GENDER_CODE", result.getString("GENDER_CODE"));
				bagOut.put("TABLE", row, "KIMLIK_SERI_NO", result.getString("KIMLIK_SERI_NO"));
				bagOut.put("TABLE", row, "ULKE", result.getString("ULKE"));
				bagOut.put("TABLE", row, "SWIFT", result.getString("SWIFT"));
				bagOut.put("TABLE", row, "MERSIS", result.getString("MERSIS"));
				bagOut.put("TABLE", row, "MERSIS_TITLE", result.getString("MERSIS_TITLE"));
				row++;
			}

			if (row > MAX_REPORT_ROW) {
				createScreenMessage(bagOut, "Sorgu sonucu " + MAX_REPORT_ROW + "  kayıdı geçmektedir.Kriterleri kısıtlayarak tekrar deneyiniz");
			}

		}
		catch (Exception e) {
			handleException(e);
		}
		finally {
			JdbcUtil.close(result);
			JdbcUtil.close(prepStmt);
			JdbcUtil.close(conn);
		}
		return bagOut;
	}

}