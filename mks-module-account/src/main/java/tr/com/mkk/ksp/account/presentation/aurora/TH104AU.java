
package tr.com.mkk.ksp.account.presentation.aurora;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Iterator;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.internal.AccountConstants;
import tr.com.mkk.ksp.account.internal.AccountUtil;
import tr.com.mkk.ksp.account.orm.AccountIdentity;
import tr.com.mkk.ksp.account.orm.AccsInMbr;
import tr.com.mkk.ksp.account.orm.Investor;
import tr.com.mkk.ksp.common.JdbcUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.report.ReportExecuter;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.SubAccountModel;
import tr.com.mkk.ksp.core.util.SPUtil;

/**
 * @author toner
 *
 *         Window - Preferences - Java - Code Style - Code Templates
 */

public class TH104AU extends AuroraScreenUI implements ErrorConstants {

	private static int MAX_REPORT_ROW = 100;
	private static final String E_HACIZ_CODE_GIB = "9";
	private static final String E_HACIZ_CODE_SGK = "12";

	@AuroraService(serviceName = AuroraServiceEnum.ACCOUNT_TH104_GET_INVESTORS)
 public static CSBag getInvestors(CSBag bagIn) throws CSException {

		CSBag bagOut = new CSBag();

		MAX_REPORT_ROW = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode(AccountConstants.ACCOUNT_TH104_MAX_ROW_COUNT, "100").getKeyValue());

		SP sqlSP = generateSQLString(bagIn);
		SP messageSP = null;

		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet result = null;


		try {
			// mesajın ms10 a gönderilmesi
			messageSP = createMessage(bagIn, KSPConstants.HESAP, AccountConstants.PURPOSE_TH104_QUERY_INVESTOR);
			createRemoteCallLog(bagIn);
			SP spin = SPUtil.copyCSBagToSP(bagIn);
			spin.put("MESSAGE_OID", messageSP.getAsString("MESSAGE_OID"));
			spin.put("SENDER_MEMBER", messageSP.getAsString("SENDER_MEMBER"));

			conn = JdbcUtil.getConnection(KSPConstants.MKKDS);
			pstmt = JdbcUtil.prepareStatement(conn, sqlSP);
			result = pstmt.executeQuery();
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
				bagOut.put("TABLE", row, "ADRES_ILCE_ID", result.getString("ADRES_ILCE_ID"));
				bagOut.put("TABLE", row, "SECTOR_CODE", result.getString("SECTOR_CODE"));
				bagOut.put("TABLE", row, "SUB_SECTOR_CODE", result.getString("SUB_SECTOR_CODE"));
				bagOut.put("TABLE", row, "GENDER_CODE", result.getString("GENDER_CODE"));
				bagOut.put("TABLE", row, "KIMLIK_SERI_NO", result.getString("KIMLIK_SERI_NO"));
				bagOut.put("TABLE", row, "ULKE", result.getString("ULKE"));
				bagOut.put("TABLE", row, "SWIFT", result.getString("SWIFT"));
				bagOut.put("TABLE", row, "BAKIYESI_VAR_MI", hasInvestorBalance(result.getString("REGISTRY_NO")));
				bagOut.put("TABLE", row, "MAVI_KART_MI", StringUtils.equals(result.getString("MK_FLAG"), "1"));
				bagOut.put("TABLE", row, "MERSIS", result.getString("MERSIS"));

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
			JdbcUtil.close(pstmt);
			JdbcUtil.close(conn);
		}
		return bagOut;
	}

	private static SP generateSQLString(CSBag bagIn) throws CSException {
		SP spOut = new SP();
		/*
		 * String accStat = bagIn.get("PRINT_STAT").toString(); if(!accStat.equals("")) { strSql.append("AND ASN.PRINT_STAT = ? "); spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", accStat); }
		 */

		// SICIL_NO
		String SICIL_NO = bagIn.get("SICIL_NO").toString();
		// AD
		String AD = bagIn.get("AD").toString();
		// SOYAD
		String SOYAD = bagIn.get("SOYAD").toString();
		// UNVAN
		String UNVAN = bagIn.get("UNVAN").toString();
		// MERNIS
		String MERNIS = bagIn.get("MERNIS").toString();
		// TAX_NO
		String VERGI_NO = bagIn.get("VERGI_NO").toString();
		// LEI
		String SWIFT = bagIn.get("SWIFT").toString();

		int matchCount = 0;
		if (!"".equals(SICIL_NO)) {
			matchCount++;
		}
		if (!"".equals(MERNIS)) {
			matchCount++;
		}
		if (!"".equals(VERGI_NO)) {
			matchCount++;
		}
		if (!"".equals(AD)) {
			matchCount++;
		}
		if (!"".equals(SOYAD)) {
			matchCount++;
		}
		if (!"".equals(UNVAN)) {
			matchCount++;
		}
		if (!"".equals(SWIFT)) {
			matchCount++;
		}
		if (matchCount < 1) {
			ExceptionHandler.throwCSException("'Sicil No, Ad, Soyad, Ünvan, Vergi No, TC Kimlik No ve LEI' alanlarından en az biri girilmelidir");
		}

		StringBuilder sqlStr = new StringBuilder();
		sqlStr.append("SELECT * FROM ( ");
		sqlStr.append("SELECT /* TH104 - getInvestors */ DISTINCT ");
		sqlStr.append("investor.REGISTRY_NO, ");
		sqlStr.append("investor.FOREIGN_FLG as FOREIGN_FLG, ");
		sqlStr.append("decode(investor.FOREIGN_FLG,'D','Yerli','R','Yabancı') as FOREIGN_FLG_DESC, ");
		sqlStr.append("investor.GERCEK_TUZEL, ");
		sqlStr.append(
				"decode(investor.GERCEK_TUZEL,'R','Gerçek','L','Tüzel','F','Fon','T','Yatırım Ortaklığı','O','Diğer','H','Hepsi') as GERCEK_TUZEL_DESC, ");
		sqlStr.append("investor.TAXPAYER_TYPE MUKELLEF_TURU, ");
		sqlStr.append("decode(investor.TAXPAYER_TYPE,'U','Tam Mükellef','L','Dar Mükellef') as TAXPAYER_TYPE_DESC, ");
		sqlStr.append("investor.FIRST_NAME AD, ");
		sqlStr.append("investor.LAST_NAME SOYAD, ");
		sqlStr.append("investor.TITLE UNVAN, ");
		sqlStr.append("investor.MERNIS, ");
		sqlStr.append("investor.FATHER_NAME BABA_ADI, ");
		sqlStr.append("investor.MOTHER_NAME ANNE_ADI, ");
		sqlStr.append("to_char(investor.BIRTH_DATE, 'YYYYMMDD') as DOGUM_TARIHI, ");
		sqlStr.append("decode(investor.GENDER,'F','Kadın','M','Erkek') as CINSIYETI, ");
		sqlStr.append("investor.GENDER GENDER_CODE, ");
		sqlStr.append("investor.TAX_NO VERGI_NO, ");
		sqlStr.append("investor.OLD_TAX_NO ESKI_VERGI_NO, ");
		sqlStr.append("investor.INV_STAT, ");
		sqlStr.append("to_char(investor.REGNO_DATE, 'YYYYMMDD') as REGNO_DATE, ");
		sqlStr.append("investor.BIRTH_PLACE DOGUM_YERI, ");
		sqlStr.append("investor.NUF_KAYIT_IL, ");
		sqlStr.append("cityNuf.CITY_DESC NUF_KAYIT_IL_DESC, ");
		sqlStr.append("investor.NUF_KAYIT_ILCE, ");
		sqlStr.append("investor.NUF_KAYIT_MAH_KOY NUF_KAYIT_MAH_KOY, ");
		sqlStr.append("investor.VOLUME_NO CILT_NO, ");
		sqlStr.append("investor.FAMILY_ROW_NO AILE_SIRA_NO, ");
		sqlStr.append("investor.ROW_NO SIRA_NO, ");
		sqlStr.append("COUN.COUNTY_DESC ADRES_ILCE, ");
		sqlStr.append("COUN.COUNTY_CODE ADRES_ILCE_ID, ");
		sqlStr.append("investor.TAX_DEPT VERGI_DAIRESI, ");
		sqlStr.append("sector.SECTOR_DESC SEKTOR_KODU, ");
		sqlStr.append("sector.SECTOR_CODE, ");
		sqlStr.append("subsector.SUB_SECTOR_DESC ALT_SEKTOR_KODU, ");
		sqlStr.append("subsector.SUB_SECTOR_CODE, ");
		sqlStr.append("MEMBERLOG.MBR_ID UYE, ");
		sqlStr.append("city.CITY_DESC ADRES_IL, ");
		sqlStr.append("city.CITY_CODE CITY, ");
		sqlStr.append("investor.ID_SERIAL_NO KIMLIK_SERI_NO, ");
		sqlStr.append("COUNT.COUNTRY_CODE ULKE, ");
		sqlStr.append("investor.LEI SWIFT, ");
		sqlStr.append("investor.MERSIS MERSIS, ");
		sqlStr.append("investor.MK_FLAG ");
		sqlStr.append("FROM ");
		sqlStr.append("CITIES city, ");
		sqlStr.append("CITIES cityNuf, ");
		sqlStr.append("ADDRESSES address, ");
		sqlStr.append("INVESTORS investor, ");
		sqlStr.append("SECTORS sector, ");
		sqlStr.append("SUB_SECTORS subsector, ");
		sqlStr.append("MEMBERS MEMBERLOG, ");
		sqlStr.append("COUNTIES COUN, ");
		sqlStr.append("COUNTRIES COUNT ");
		sqlStr.append("WHERE ");
		sqlStr.append("investor.RECORD_STATUS='A' ");
		sqlStr.append("and CITYNUF.RECORD_STATUS(+)='A' ");
		sqlStr.append("and address.RECORD_STATUS(+)='A' ");
		sqlStr.append("and COUN.RECORD_STATUS(+)='A' ");
		sqlStr.append("and COUNT.RECORD_STATUS(+)='A' ");
		sqlStr.append("and MEMBERLOG.RECORD_STATUS(+)='A' ");
		sqlStr.append("and SECTOR.RECORD_STATUS(+)='A' ");
		sqlStr.append("and SUBSECTOR.RECORD_STATUS(+)='A' ");
		sqlStr.append("and investor.SECTOR_CODE_OID=sector.OBJID(+) ");
		sqlStr.append("and investor.SUB_SECTOR_CODE_OID=subsector.OBJID(+) ");
		sqlStr.append("and investor.OBJID = address.REGISTRY_NO_OID(+)  ");
		sqlStr.append("and city.OBJID(+) = address.CITY_ID_OID ");
		sqlStr.append("and cityNuf.CITY_CODE(+) = investor.NUF_KAYIT_IL ");
		sqlStr.append("and address.ADDRESS_CLASS (+)='" + KSPConstants.ADRES_IRTIBAT + "' ");
		sqlStr.append("AND INVESTOR.REG_CREATOR_MBR_ID_OID=MEMBERLOG.OBJID(+)  ");
		sqlStr.append("AND address.TOWNSHIP = COUN.COUNTY_CODE(+) ");
		sqlStr.append("AND investor.COUNTRY_CODE_OID = COUNT.OBJID(+) ");

		if (!SICIL_NO.equals("")) {
			sqlStr.append(" AND investor.REGISTRY_NO = ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", SICIL_NO);
		}

		// UYRUK
		String UYRUK = bagIn.get("UYRUK").toString();
		if (!UYRUK.equals("")) {
			sqlStr.append("AND investor.FOREIGN_FLG = ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", UYRUK);
		}

		// KIMLIK_TIPI
		String KIMLIK_TIPI = bagIn.get("KIMLIK_TIPI").toString();
		if (!KIMLIK_TIPI.equals("")) {
			sqlStr.append("AND investor.GERCEK_TUZEL = ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", KIMLIK_TIPI);
		}

		// MUKELLEF_TURU
		String MUKELLEF_TURU = bagIn.get("MUKELLEF_TURU").toString();
		if (!MUKELLEF_TURU.equals("")) {
			sqlStr.append("AND investor.TAXPAYER_TYPE = ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", MUKELLEF_TURU);
		}

		if (!AD.equals("")) {
			sqlStr.append("AND investor.FIRST_NAME = ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", AD);
		}

		if (!SOYAD.equals("")) {
			sqlStr.append("AND investor.LAST_NAME = ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", SOYAD);
		}

		// Ünvan sorgulaması like ile yapılacak şekilde değiştirildi.(PRT-13146)
		if (!UNVAN.equals("")) {
			sqlStr.append("AND investor.TITLE like ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", UNVAN + "%");
		}

		if (!MERNIS.equals("")) {
			sqlStr.append("AND investor.MERNIS = ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", MERNIS);
		}

		// BABA_ADI
		String BABA_ADI = bagIn.get("BABA_ADI").toString();
		if (!BABA_ADI.equals("")) {
			sqlStr.append("AND investor.FATHER_NAME = ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", BABA_ADI);
		}

		// ANNE_ADI
		String ANNE_ADI = bagIn.get("ANNE_ADI").toString();
		if (!ANNE_ADI.equals("")) {
			sqlStr.append("AND investor.MOTHER_NAME = ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", ANNE_ADI);
		}

		// DOGUM_TARIHI
		String DOGUM_TARIHI = bagIn.get("DOGUM_TARIHI").toString();
		if (!DOGUM_TARIHI.equals("")) {
			sqlStr.append("AND TO_CHAR(investor.BIRTH_DATE,'YYYYMMDD')= ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", DOGUM_TARIHI);
		}

		// GENDER
		String CINSIYETI = bagIn.get("CINSIYETI").toString();
		if (!CINSIYETI.equals("")) {
			sqlStr.append("AND investor.GENDER = ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", CINSIYETI);
		}

		if (!VERGI_NO.equals("")) {
			sqlStr.append("AND investor.TAX_NO = ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", VERGI_NO);
		}

		String ESKI_VERGI_NO = bagIn.get("ESKI_VERGI_NO").toString();
		if (!ESKI_VERGI_NO.equals("")) {
			sqlStr.append("AND investor.OLD_TAX_NO = ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", ESKI_VERGI_NO);
		}

		// SICIL_DURUMU
		String SICIL_DURUMU = bagIn.get("SICIL_DURUMU").toString();
		if (!SICIL_DURUMU.equals("")) {
			sqlStr.append("AND investor.INV_STAT = ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", SICIL_DURUMU);
		}

		// SICIL_TARIHI
		String SICIL_TARIHI = bagIn.get("SICIL_TARIHI").toString();
		if (!SICIL_TARIHI.equals("")) {
			sqlStr.append("AND TO_CHAR(investor.REGNO_DATE,'YYYYMMDD') = ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", SICIL_TARIHI);
		}

		// DOGUM_YERI
		String DOGUM_YERI = bagIn.get("DOGUM_YERI").toString();
		if (!DOGUM_YERI.equals("")) {
			sqlStr.append("AND investor.BIRTH_PLACE = ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", DOGUM_YERI);
		}

		// NUF_KAYIT_IL
		String NUF_KAYIT_IL = bagIn.get("NUF_KAYIT_IL").toString();
		if (!NUF_KAYIT_IL.equals("")) {
			sqlStr.append("AND investor.NUF_KAYIT_IL = ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", NUF_KAYIT_IL);
		}

		// NUF_KAYIT_ILCE
		String NUF_KAYIT_ILCE = bagIn.get("NUF_KAYIT_ILCE").toString();
		if (!NUF_KAYIT_ILCE.equals("")) {
			sqlStr.append("AND investor.NUF_KAYIT_ILCE = ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", NUF_KAYIT_ILCE);
		}

		// VERGI_DAIRESI
		String VERGI_DAIRESI = bagIn.get("VERGI_DAIRESI").toString();
		if (!VERGI_DAIRESI.equals("")) {
			sqlStr.append("AND investor.TAX_DEPT = ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", VERGI_DAIRESI);
		}

		// SEKTOR_KODU
		String SEKTOR_KODU = bagIn.get("SEKTOR_KODU").toString();
		if (!SEKTOR_KODU.equals("")) {
			sqlStr.append("AND sector.SECTOR_CODE = ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", SEKTOR_KODU);
		}

		// ALT_SEKTOR_KODU
		String ALT_SEKTOR_KODU = bagIn.get("ALT_SEKTOR_KODU").toString();
		if (!ALT_SEKTOR_KODU.equals("")) {
			sqlStr.append("AND subsector.SUB_SECTOR_CODE = ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", ALT_SEKTOR_KODU);
		}

		// MBR_ID
		String UYE = bagIn.get("UYE").toString();
		if (!UYE.equals("")) {
			sqlStr.append("AND MEMBERLOG.MBR_ID= ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", UYE);
		}

		// ADRES_IL
		String ADRES_IL = bagIn.get("ADRES_IL").toString();
		if (!ADRES_IL.equals("")) {
			sqlStr.append("AND city.CITY_CODE= ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", ADRES_IL);
		}

		// ADRES_ILCE
		String ADRES_ILCE = bagIn.get("ADRES_ILCE").toString();
		if (!ADRES_ILCE.equals("")) {
			sqlStr.append("AND COUN.COUNTY_CODE= ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", ADRES_ILCE);
		}

		// KIMLIK_SERI_NO
		String KIMLIK_SERI_NO = bagIn.get("KIMLIK_SERI_NO").toString();
		if (!KIMLIK_SERI_NO.equals("")) {
			sqlStr.append("AND investor.ID_SERIAL_NO= ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", KIMLIK_SERI_NO);
		}

		// ULKE
		String ULKE = bagIn.get("ULKE").toString();
		if (!ULKE.equals("")) {
			sqlStr.append("AND COUNT.COUNTRY_CODE= ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", ULKE);
		}

		// SWIFT
		//String SWIFT = bagIn.get("SWIFT").toString();
		if (!SWIFT.equals("")) {
			sqlStr.append("AND investor.LEI= ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", SWIFT);
		}

		// NUF_KAYIT_MAH_KOY
		String NUF_KAYIT_MAH_KOY = bagIn.get("NUF_KAYIT_MAH_KOY").toString();
		if (!NUF_KAYIT_MAH_KOY.equals("")) {
			sqlStr.append("AND investor.NUF_KAYIT_MAH_KOY= ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", NUF_KAYIT_MAH_KOY);
		}

		// CILT_NO
		String CILT_NO = bagIn.get("CILT_NO").toString();
		if (!CILT_NO.equals("")) {
			sqlStr.append("AND investor.VOLUME_NO = ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", CILT_NO);
		}

		// AILE_SIRA_NO
		String AILE_SIRA_NO = bagIn.get("AILE_SIRA_NO").toString();
		if (!AILE_SIRA_NO.equals("")) {
			sqlStr.append("AND investor.FAMILY_ROW_NO= ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", AILE_SIRA_NO);
		}

		// SIRA_NO
		String SIRA_NO = bagIn.get("SIRA_NO").toString();
		if (!SIRA_NO.equals("")) {
			sqlStr.append("AND investor.ROW_NO = ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", SIRA_NO);
		}

		sqlStr.append(" ) WHERE ROWNUM < " + (MAX_REPORT_ROW + 5) + " ");

		sqlStr.append("ORDER BY AD, SOYAD, ANNE_ADI, BABA_ADI ");

		spOut.put("SQL_STR", sqlStr.toString());

		return spOut;
	}

	public static boolean hasInvestorBalance(String registryNo) throws CSException {
		SP out;
		try {
			SP in = new SP();
			in.put("REG_NO", registryNo);
			in.setServiceName(MksServiceEnum.SERVICE_HAS_INVESTOR_BALANCE);
			out = ServiceExecuter.executeInNewTx(in);

			for (int i = 0; i < out.getSize("ACCOUNTS"); i++) {
				if (out.get("ACCOUNTS", i, "HAS_ACC_BALANCE").toString().equals("Var") ||
						out.get("ACCOUNTS", i, "HAS_COLL_BALANCE").toString().equals("Var")) {
					return true;
				}
			}
		}
		catch (KSPException e) {
			handleException(e);
		}
		return false;
	}

	@AuroraService(serviceName = AuroraServiceEnum.ACCOUNT_TH104_GET_ACCOUNTS_BY_REG_NO, messagePurpose = AuroraPurposeEnum.PURPOSE_ACCOUNT_TH104_GET_ACCOUNTS_BY_REG_NO)
 public static CSBag getAccountsByRegNo(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			String regNo = inBag.get("REG_NO").toString();
			if ("".equals(regNo)) {
				ExceptionHandler.throwCSException("Herhangi bir kayıt seçilmedi.");
			}
			Investor inv = AccountUtil.getInvestorByRegNo(regNo, null);
			if (!inBag.existsBagKey("PASIF_HESAP_CTRL_ATLA")) {
				inv = AccountUtil.getInvestorByRegNo(regNo, KSPConstants.PASIF);
				if (inv != null)
					throw new KSPException(ErrorConstants.TM656_errorCode, "");
				inv = AccountUtil.getInvestorByRegNo(regNo);
			}

			Iterator accIdentities = inv.getAccountIdentities().iterator();
			int row = 0;
			while (accIdentities.hasNext()) {
				AccountIdentity accIdentity = (AccountIdentity) accIdentities.next();
				outBag.put("ACCOUNTS", row, "PARTNER_PCT", accIdentity.getPartnerPct().toString());
				outBag.put("ACCOUNTS", row, "ACC_BAN_STAT", accIdentity.getAccount().getAccBannedStat());

				String jointAccStr = KSPConstants.TEKIL_HESAP.equals(accIdentity.getAccount().getJointAcc()) ? "Tekil" : "Müşterek";
				outBag.put("ACCOUNTS", row, "JOINT_ACC", jointAccStr);

				AccsInMbr aim = accIdentity.getAccount().getAccsInMbrs();
				outBag.put("ACCOUNTS", row, "MBR_ID", aim.getMemberByMbrIdOid().getMbrId());
				outBag.put("ACCOUNTS", row, "MBR_ACC_NO", aim.getMbrAccNo());

				// Bakiye var/yok belirlenmesi için Rehin bakiyeleri de dikkate alınır (PRT-13691)
				// Önce rehin alınan/verilen bakiye hariç bakiye bulunur ve hesap bakiyesi var/yok belirlenir.
				boolean hasBalance = AccountUtil.hasAccountBalance(aim.getAccount().getObjid());
				String hasAccBalanceStr = hasBalance ? "Var" : "Yok";
				outBag.put("ACCOUNTS", row, "HAS_ACC_BALANCE", hasAccBalanceStr);
				outBag.put("ACCOUNTS", row, "H_CHK", hasBalance);

				// Rehin alınan/verilen bakiye hariç bakiye yoksa rehin gönderilmiş bakiyeye bakılır. (PRT-13691)
				boolean hasPlBalance = AccountUtil.hasAccountPlBalance(aim.getAccount().getObjid());
				String hasPlBalanceStr = hasPlBalance ? "Var" : "Yok";
				outBag.put("ACCOUNTS", row, "HAS_COLL_BALANCE", hasPlBalanceStr);
				outBag.put("ACCOUNTS", row, "R_CHK", hasPlBalance);
				outBag.put("ACCOUNTS", row, "CSD_ACC_ID_OID", aim.getAccount().getObjid());
				row++;
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		finally {

		}
		return outBag;
	}

	/**
	 * SERVICE : ACCOUNT_TH104_DORMANT_ACC_ENTRY input : OLD_REG_NO, NEW_REG_NO
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.ACCOUNT_TH104_DORMANT_ACC_ENTRY)
 public static CSBag dormantAccountEntry(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			// mesajın ms10 a gönderilmesi
			SP spIn = createMessage(inBag, KSPConstants.HESAP, AccountConstants.PURPOSE_DORMANT_ACCOUNTS_ENTRY);
			// Kullanıcının yetkisi var mı kontrolü.
			String mbrID = spIn.get("SENDER_MEMBER").toString();
			String userCode = spIn.get("SENDER").toString();
			SP authBag = AccountUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(userCode, mbrID, KSPConstants.HESAP,
					AccountConstants.PURPOSE_DORMANT_ACCOUNTS_ENTRY);
			if (authBag.isEmpty()) {
				throw new KSPException(MY04_errorCode, "Mesajı gönderen kullanıcının yetkisi olmalıdır.");
			}

			spIn.put("REG_NO", inBag.get("REG_NO").toString()); // Sicil No
			spIn.put("GONDEREN", inBag.get("GONDEREN").toString()); // Bildiren Kurum
			spIn.put("FILE_NO", inBag.get("FILE_NO").toString()); // Dosya Numarası
			spIn.put("OP_TYPE", inBag.get("OP_TYPE").toString()); // Hukuki İşlem Türü
			spIn.put("AMOUNT", inBag.get("AMOUNT").toBigDecimal()); // Borç Tutarı
			spIn.put("EMAIL_NOTIF", inBag.get("EMAIL_NOTIF").toString()); // Emaille bildirim yap
			spIn.put("DIST_TYPE", inBag.get("DIST_TYPE").toString().equals(KSPConstants.SGK) ? E_HACIZ_CODE_SGK : (inBag.get("DIST_TYPE").toString().equals(KSPConstants.GIB) ? E_HACIZ_CODE_GIB : "")); // E-haciz kurum bilgisi
			boolean isChecked = false;
			int size = inBag.getSize("TABLE");
			spIn.setServiceName(MksServiceEnum.ACCOUNT_DORMANT_ACCOUNTS_ENTRY);
			int index = 0;
			for (int i = 0; i < size; i++) {
				if (inBag.get("TABLE", i, "H_CHK").toBoolean() || inBag.get("TABLE", i, "R_CHK").toBoolean()) {
					if (isMKTAccount(inBag.get("TABLE", i, "CSD_ACC_ID_OID").toString()))
						ExceptionHandler.throwCSException("Merkezi Karşı Taraf hesapları için hesap hareketsizleştirme yapılamaz.");

					isChecked = true;
					spIn.put("TABLE", index, "MBR_ID", inBag.get("TABLE", i, "MBR_ID").toString());
					spIn.put("TABLE", index, "MBR_ACC_NO", inBag.get("TABLE", i, "MBR_ACC_NO").toString());
					spIn.put("TABLE", index, "ACC_BAN_STAT", inBag.get("TABLE", i, "ACC_BAN_STAT").toString());
					String jointAcc = "Tekil".equals(inBag.get("TABLE", i, "JOINT_ACC").toString()) ? KSPConstants.TEKIL_HESAP : KSPConstants.MUSTEREK_HESAP;
					spIn.put("TABLE", index, "JOINT_ACC", jointAcc);
					spIn.put("TABLE", index, "PARTNER_PCT", inBag.get("TABLE", i, "PARTNER_PCT").toString());
					spIn.put("TABLE", index, "H_CHK", inBag.get("TABLE", i, "H_CHK").toString());
					spIn.put("TABLE", index, "R_CHK", inBag.get("TABLE", i, "R_CHK").toString());
					index++;
				}
			}

			if (isChecked) {
				ServiceExecuter.execute(spIn);
				createScreenMessage(outBag, "Mesajınız " + spIn.getAsString("MESSAGE_ID") + " Referans Numarası ile Kaydedilmiştir.");
			}
			else {
				createScreenMessage(outBag, "Herhangi bir kayıt seçilmedi.");
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.RPT_ACCOUNT_TH104_CREATE_REPORTS_PDF)
 public static CSBag createReportsAsPDF(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP spIn = new SP();
		try {
			SP spMessage = createMessage(inBag, KSPConstants.HESAP, AccountConstants.PURPOSE_TH104_CREATE_PDF_REPORT);
			SPUtil.copyCSBagIntoSP(ReportExecuter.getReportDefinition(inBag), spIn);
			SPUtil.copyCSBagIntoSP(inBag, spIn);
			spIn.putAll(spMessage);
			spIn.setServiceName(MksServiceEnum.ACCOUNT_TH104_CREATE_PDF_REPORTS);

			ServiceExecuter.executeInQueue(spIn);
			createScreenMessage(outBag, "Talebiniz kaydedilmiştir.");
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * SERVICE : GET_DORMANT_ACC_MEMBER_FOR_HC12
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.GET_DORMANT_ACC_MEMBER_FOR_HC12, messagePurpose = AuroraPurposeEnum.PURPOSE_GET_DORMANT_ACC_MEMBER_FOR_HC12)
 public static CSBag getAccMember(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Session session = null;
		try {
			String mbrId = inBag.get("MBR_ID").toString();

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select distinct m.mbrId, aim.mbrAccNo");
			queryBuilder.append("  from DistressOnlineConformity  doc,DormantAccount da, Member m, AccsInMbr aim ");
			queryBuilder.append(" where doc.dorAccOid = da.objid ");
			queryBuilder.append("   and da.opType = :opType ");
			queryBuilder.append("   and m.objid = doc.mbrIdOid ");
			queryBuilder.append("   and da.investor.registryNo = :registryNo ");
			queryBuilder.append("   and aim.account = da.account");

			if (!KSPConstants.MKK_CODE.equals(mbrId))
				queryBuilder.append(" and m.mbrId = :mbrId");

			session = HibernateUtil.getSession();

			Query<Object[]> query = session.createQuery(queryBuilder.toString());

			query.setParameter("registryNo", inBag.get("REG_NO").toInteger());
			query.setParameter("opType", KSPConstants.OP_STAT_AKTIF);
			if (!KSPConstants.MKK_CODE.equals(mbrId))
				query.setParameter("mbrId", mbrId);

			List<Object[]> list = query.list();
			if (list.size() > 0) {
				outBag.put("MBR_ID", String.valueOf(list.get(0)[0]));
				outBag.put("ACC_NO", String.valueOf(list.get(0)[1]));
			}

			SP invSP = ServiceExecuter.execute(new SP().setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_REGNO)
					.put("CRI_REG_NO", inBag.get("REG_NO").toString())
					.put("INV_STAT", "ALL"));

			outBag.put("FIRST_NAME", invSP.getAsStringNotFound("FIRST_NAME"));
			outBag.put("LAST_NAME", invSP.getAsStringNotFound("LAST_NAME"));
			outBag.put("TITLE", invSP.getAsStringNotFound("TITLE"));
			outBag.put("GERCEK_TUZEL", invSP.getAsStringNotFound("GERCEK_TUZEL"));
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	private static boolean isMKTAccount(String csdAccIdOid) throws KSPException {
		SP plListSP = new SP();
		plListSP.setServiceName(MksServiceEnum.MKK_RT_FIND_ACCOUNT_RELATED_PL_LIST);
		plListSP.put("ACCOUNT_OID", csdAccIdOid);
		plListSP = ServiceExecuter.execute(plListSP);

		if (!plListSP.isEmpty()) {
			String rhnaSubAccObjid = new SubAccountModel().findBySubAccCode(KSPConstants.REHIN_ALINAN_KIYMETLER).getObjid();			
			
			for (int k = 0; k < plListSP.getSize("TABLE"); k++) {
				if (!plListSP.get("TABLE", k, "PL_BALANCE").toString().equals("0") && plListSP.getAsString("TABLE", k, "RCV_SUBACCOUNT").equals(rhnaSubAccObjid)) {
					SP accountSP = new SP();
					accountSP.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
					accountSP.put("OID", plListSP.get("TABLE", k, "RCV_ACCOUNT").toString());
					accountSP = ServiceExecuter.execute(accountSP);
					if (!accountSP.isEmpty()) {
						String mbrId = accountSP.getAsString("MEMBER_ID");
						String accNo = accountSP.getAsString("ACC_NO");

						if (KSPConstants.TAKASBANK_CODE.equals(mbrId)) {
							SP serviceSP = new SP();
							serviceSP.setServiceName(MksServiceEnum.ACCOUNT_IS_MKT_ACCOUNT);
							serviceSP.put("ACC_NO", accNo);

							if (ServiceExecuter.execute(serviceSP).get("RESULT").toBoolean())
								return true;
						}
					}
				}
			}
		}

		return false;
	}
}