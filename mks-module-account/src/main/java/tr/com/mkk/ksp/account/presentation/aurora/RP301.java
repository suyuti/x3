
package tr.com.mkk.ksp.account.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.report.AbstractReport;

public class RP301 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws Exception {

		int index = 0;
		SP spOut = new SP();
		StringBuilder sqlStr = new StringBuilder();

		sqlStr.append("SELECT /* RP301 Eksik Kimlik Bilgi Raporu - sicilli */  ");
		sqlStr.append("DECODE(INV.FOREIGN_FLG,'D','Yerli','R','Yabancı') UYRUK, ");
		sqlStr.append("DECODE(INV.GERCEK_TUZEL,'R','G','L','TÜ','T','YO','O','DGR','F','F') KIMLIK_TIPI, ");
		sqlStr.append("DECODE(INV.GENDER, 'W', 'K', 'F', 'K', 'M', 'E') CINSIYET, ");
		sqlStr.append("INV.REGISTRY_NO SICIL_NO, ");
		sqlStr.append("M.MBR_ID UYE, ");
		sqlStr.append("AIM.MBR_ACC_NO HESAP_NO, ");
		sqlStr.append("TRIM((INV.FIRST_NAME||' '||INV.LAST_NAME||' '||INV.TITLE)) AD_SOYAD_UNVAN, ");
		sqlStr.append("INV.FATHER_NAME BABA_ADI, ");
		sqlStr.append("INV.MOTHER_NAME ANNE_ADI, ");
		sqlStr.append("INV.BIRTH_PLACE DOGUM_YERI, ");
		sqlStr.append("TO_CHAR(INV.BIRTH_DATE,'DD/MM/YYYY') DOGUM_TARIHI, ");
		sqlStr.append("INV.LEI SWIFT_KODU, ");
		sqlStr.append("DECODE(INV.TAXPAYER_TYPE,'U','TAM','L','DAR') MUKELLEF_TURU, ");
		sqlStr.append("INV.MERNIS TC_KIMLIK_NO, ");
		sqlStr.append("INV.ID_SERIAL_NO KIMLIK_SERI_NO, ");
		sqlStr.append("INV.TAX_NO VERGI_NO, ");
		sqlStr.append("C.COUNTRY_DESC ULKE, ");
		sqlStr.append("INV.TAX_DEPT VERGI_DAIRESI, ");
		sqlStr.append(" DECODE(INV.INV_STAT,'Y','Aktif','N','Pasif','B','Yasaklı' ) SICIL_DURUMU, ");
		sqlStr.append("S.SECTOR_DESC SEKTOR, ");
		sqlStr.append("SS.SUB_SECTOR_DESC ALT_SEKTOR, ");
		sqlStr.append("CT.CITY_DESC NUFUSA_KAYITLI_IL, ");
		sqlStr.append("INV.NUF_KAYIT_ILCE NUFUSA_KAYITLI_ILCE, ");
		sqlStr.append("INV.NUF_KAYIT_MAH_KOY NUFUSA_KAYITLI_MAHALLE, ");
		sqlStr.append("INV.VOLUME_NO CILT_NO, ");
		sqlStr.append("INV.FAMILY_ROW_NO AILE_SIRA_NO, ");
		sqlStr.append("INV.ROW_NO SIRA_NO ");
		sqlStr.append("FROM ");
		sqlStr.append("MEMBERS M, ");
		sqlStr.append("ACCS_IN_MBRS AIM, ");
		sqlStr.append("ACCOUNT_IDENTITIES AID, ");
		sqlStr.append("INVESTORS INV, ");
		sqlStr.append("MEMBER_CLASSES MT, ");
		sqlStr.append("COUNTRIES C, ");
		sqlStr.append("CITIES CT, ");
		sqlStr.append("SECTORS S, ");
		sqlStr.append("SUB_SECTORS SS ");
		sqlStr.append("WHERE ");
		sqlStr.append("M.MBR_CLASS_CODE_OID = MT.OBJID AND ");
		sqlStr.append("M.OBJID = AIM.MBR_ID_OID AND ");
		sqlStr.append("AIM.CSD_ACC_ID_OID = AID.CSD_ACC_ID_OID AND ");
		sqlStr.append("AID.REGISTRY_NO_OID = INV.OBJID AND ");
		sqlStr.append("INV.COUNTRY_CODE_OID = C.OBJID (+) AND ");
		sqlStr.append("INV.SECTOR_CODE_OID = S.OBJID (+) AND ");
		sqlStr.append("INV.SUB_SECTOR_CODE_OID = SS.OBJID (+) AND ");
		sqlStr.append("INV.NUF_KAYIT_IL = CT.CITY_CODE (+) AND ");
		sqlStr.append("M.RECORD_STATUS = 'A' AND ");
		sqlStr.append("AIM.RECORD_STATUS = 'A' AND ");
		sqlStr.append("AID.RECORD_STATUS = 'A' AND ");
		sqlStr.append("C.RECORD_STATUS(+) = 'A' AND ");
		sqlStr.append("S.RECORD_STATUS(+) = 'A' AND ");
		sqlStr.append("SS.RECORD_STATUS(+) = 'A' AND ");
		sqlStr.append("CT.RECORD_STATUS(+) = 'A' AND ");
		sqlStr.append("INV.RECORD_STATUS = 'A'  AND (");

		if (isCheckBoxSelectedFor(bagIn.get("TC_KIMLIK_NO").toString())) {
			sqlStr.append("  INV.MERNIS IS NULL  OR");

		}
		if (isCheckBoxSelectedFor(bagIn.get("BABA_ADI").toString())) {
			sqlStr.append(" INV.FATHER_NAME IS NULL OR ");

		}
		if (isCheckBoxSelectedFor(bagIn.get("ANNE_ADI").toString())) {
			sqlStr.append(" INV.MOTHER_NAME IS NULL OR ");

		}
		if (isCheckBoxSelectedFor(bagIn.get("DOGUM_YERI").toString())) {
			sqlStr.append(" INV.BIRTH_PLACE IS NULL OR");

		}
		if (isCheckBoxSelectedFor(bagIn.get("DOGUM_TARIHI").toString())) {
			sqlStr.append(" INV.BIRTH_DATE IS NULL OR");

		}
		if (isCheckBoxSelectedFor(bagIn.get("CINSIYET").toString())) {
			sqlStr.append("  INV.GENDER IS NULL  OR");

		}
		if (isCheckBoxSelectedFor(bagIn.get("KIMLIK_SERI_NO").toString())) {
			sqlStr.append(" INV.ID_SERIAL_NO IS NULL  OR");

		}
		if (isCheckBoxSelectedFor(bagIn.get("ULKE").toString())) {
			sqlStr.append(" C.COUNTRY_DESC IS NULL OR");

		}
		if (isCheckBoxSelectedFor(bagIn.get("VERGI_NO").toString())) {
			sqlStr.append(" INV.TAX_NO IS NULL  OR");

		}
		if (isCheckBoxSelectedFor(bagIn.get("VERGI_DAIRESI").toString())) {
			sqlStr.append(" INV.TAX_DEPT IS NULL OR");

		}
		if (isCheckBoxSelectedFor(bagIn.get("SEKTOR").toString())) {
			sqlStr.append(" S.SECTOR_DESC IS NULL  OR");

		}
		if (isCheckBoxSelectedFor(bagIn.get("ALT_SEKTOR").toString())) {
			sqlStr.append(" SS.SUB_SECTOR_DESC IS NULL OR");

		}
		if (isCheckBoxSelectedFor(bagIn.get("SWIFT_KODU").toString())) {
			sqlStr.append(" INV.LEI IS NULL  OR");
		}

		sqlStr.replace(sqlStr.indexOf("OR", sqlStr.length() - 4), sqlStr.length(), "");
		sqlStr.append(" )");
		// UYE KODU
		String MBR_ID = bagIn.get("UYE_KODU").toString();
		if (!MBR_ID.equals("")) {
			sqlStr.append(" AND M.MBR_ID= ? ");
			spOut.put("PARAMS", index, "-1", MBR_ID);
			index++;
		}

		// UYRUK
		String FOREIGN_FLG = bagIn.get("FOREIGN_FLG").toString();
		if (!FOREIGN_FLG.equals("")) {
			sqlStr.append(" AND INV.FOREIGN_FLG = ? ");
			spOut.put("PARAMS", index, "-1", FOREIGN_FLG);
			index++;
		}
		// GERCEK_TUZEL
		String GERCEK_TUZEL = bagIn.get("GERCEK_TUZEL").toString();
		if (!GERCEK_TUZEL.equals("")) {
			sqlStr.append(" AND INV.GERCEK_TUZEL = ? ");
			spOut.put("PARAMS", index, "-1", GERCEK_TUZEL);
			index++;
		}

		// GERCEK_TUZEL
		String SICIL_DURUMU = bagIn.get("SICIL_DURUMU").toString();
		if (!SICIL_DURUMU.equals("")) {
			sqlStr.append(" AND INV.INV_STAT = ? ");
			spOut.put("PARAMS", index, "-1", SICIL_DURUMU);
			index++;
		}

		spOut.put("SQL_STR", sqlStr.toString());
		return spOut;
	}

	private boolean isCheckBoxSelectedFor(String value) {
		return value.equals("1");
	}
}
