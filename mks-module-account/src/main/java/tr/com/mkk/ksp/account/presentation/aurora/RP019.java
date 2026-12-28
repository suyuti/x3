
package tr.com.mkk.ksp.account.presentation.aurora;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.model.GeneralParamModel;

public class RP019 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws Exception {

		int index = 0;
		SP spOut = new SP();

		boolean sicilli = bagIn.get("SICILLI").toBoolean();

		StringBuilder sqlStr = new StringBuilder();
		if (sicilli) {
			sqlStr.append("SELECT /* RP019 Kimlik Bilgi Raporu - sicilli */ DISTINCT  ");
			sqlStr.append("DECODE(INV.FOREIGN_FLG,'D','YE','R','YA') UYRUK, ");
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
			sqlStr.append("INV.TAX_NO VERGI_NO, ");
			sqlStr.append("C.COUNTRY_DESC ULKE, ");
			sqlStr.append("INV.TAX_DEPT VERGI_DAIRESI, ");
			sqlStr.append(" DECODE(INV.INV_STAT,'Y','Aktif','N','Pasif','B','Yasaklı' ) SICIL_DURUMU, ");
			sqlStr.append(" REPLACE (REPLACE (REPLACE ( S.SECTOR_DESC ,';',' '), CHR(13), ' '),CHR (10),'')  SEKTOR, ");
			sqlStr.append("SS.SUB_SECTOR_DESC ALT_SEKTOR, ");
			sqlStr.append(" DECODE(INV.MK_FLAG,'1','Evet','0','Hayır') MAVI_KART, ");
			sqlStr.append("CT.CITY_DESC NUFUSA_KAYITLI_IL, ");
			sqlStr.append("INV.NUF_KAYIT_ILCE NUFUSA_KAYITLI_ILCE, ");
			sqlStr.append("INV.NUF_KAYIT_MAH_KOY NUFUSA_KAYITLI_MAHALLE, ");
			sqlStr.append("INV.VOLUME_NO CILT_NO, ");
			sqlStr.append("INV.FAMILY_ROW_NO AILE_SIRA_NO, ");
			sqlStr.append("INV.ROW_NO SIRA_NO, ");
			sqlStr.append("INV.ID_SERIAL_NO KIMLIK_SERI_NO ");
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
			sqlStr.append("INV.RECORD_STATUS = 'A'  ");

			// SICIL_DURUMU SADECE SICILLI ICIN
			String sicilDurumu = bagIn.existsBagKey("SICIL_DURUMU") ? bagIn.get("SICIL_DURUMU").toString() : "";
			if (!sicilDurumu.equals("")) {
				sqlStr.append(" AND INV.INV_STAT = ? ");
				spOut.put("PARAMS", index, "-1", sicilDurumu);
				index++;
			}
		}
		else {
			sqlStr.append("SELECT /* RP019 Kimlik Bilgi Raporu - sicilsiz */ DISTINCT  ");
			sqlStr.append("DECODE(INV.FOREIGN_FLG,'D','YE','R','YA') UYRUK, ");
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
			sqlStr.append("INV.TAX_NO VERGI_NO, ");
			sqlStr.append("C.COUNTRY_DESC ULKE, ");
			sqlStr.append("INV.TAX_DEPT VERGI_DAIRESI, ");
			sqlStr.append("'' SICIL_DURUMU, ");
			sqlStr.append(" REPLACE (REPLACE (REPLACE ( S.SECTOR_DESC ,';',' '), CHR(13), ' '),CHR (10),'')  SEKTOR, ");
			sqlStr.append("SS.SUB_SECTOR_DESC ALT_SEKTOR, ");
			sqlStr.append("DECODE(INV.MK_FLAG,'1','Evet','0','Hayır') MAVI_KART, ");
			sqlStr.append("'' NUFUSA_KAYITLI_IL, ");
			sqlStr.append("'' NUFUSA_KAYITLI_ILCE, ");
			sqlStr.append("'' NUFUSA_KAYITLI_MAHALLE, ");
			sqlStr.append("'' CILT_NO, ");
			sqlStr.append("'' AILE_SIRA_NO, ");
			sqlStr.append("'' SIRA_NO, ");
			sqlStr.append("'' KIMLIK_SERI_NO ");
			sqlStr.append("FROM ");
			sqlStr.append("MEMBERS M, ");
			sqlStr.append("TEMP_ACCS_IN_MBRS AIM, ");
			sqlStr.append("TEMP_INVESTORS INV, ");
			sqlStr.append("MEMBER_CLASSES MT, ");
			sqlStr.append("COUNTRIES C, ");
			sqlStr.append("SECTORS S, ");
			sqlStr.append("SUB_SECTORS SS ");
			sqlStr.append("WHERE ");
			sqlStr.append("M.MBR_CLASS_CODE_OID = MT.OBJID AND ");
			sqlStr.append("M.MBR_ID = AIM.MBR_ID AND ");
			sqlStr.append("M.RECORD_STATUS = 'A' AND ");
			sqlStr.append("AIM.RECORD_STATUS = 'A' AND ");
			sqlStr.append("INV.RECORD_STATUS = 'A' AND ");
			sqlStr.append("C.RECORD_STATUS(+) = 'A' AND ");
			sqlStr.append("S.RECORD_STATUS(+) = 'A' AND ");
			sqlStr.append("SS.RECORD_STATUS(+) = 'A' AND ");
			sqlStr.append("AIM.OBJID = INV.TEMP_ACC_ID_OID AND ");
			sqlStr.append("INV.COUNTRY_CODE_OID = C.OBJID (+) AND ");
			sqlStr.append("INV.SECTOR_CODE_OID =  S.OBJID (+) AND ");
			sqlStr.append("INV.SUB_SECTOR_CODE_OID = SS.OBJID (+) ");

		}

		// HESAP_NO
		String chkSelect = bagIn.existsBagKey("CHK_SELECT") ? bagIn.get("CHK_SELECT").toString() : "";
		if (chkSelect.equals("0")) {
			String mbrAccNo = bagIn.get("MBR_ACC_NO").toString();
			String mbrAccNo2 = bagIn.get("MBR_ACC_NO2").toString();
			if (!mbrAccNo.equals("") && !mbrAccNo2.equals("")) {
				sqlStr.append(" AND AIM.MBR_ACC_NO BETWEEN NVL(?, '%') AND NVL(?, '%') ");
				spOut.put("PARAMS", index++, "-1", mbrAccNo);
				spOut.put("PARAMS", index++, "-1", mbrAccNo2);
			}
		}
		else {
			String mbrAccNo = "00";
			String mbrAccNo2 = "ZZZZ";
			if (!mbrAccNo.equals("") && !mbrAccNo2.equals("")) {
				sqlStr.append(" AND AIM.MBR_ACC_NO BETWEEN NVL(?, '%') AND NVL(?, '%') ");
				spOut.put("PARAMS", index++, "-1", mbrAccNo);
				spOut.put("PARAMS", index++, "-1", mbrAccNo2);
			}
		}

		// UYRUK
		String FOREIGN_FLG = bagIn.existsBagKey("FOREIGN_FLG") ? bagIn.get("FOREIGN_FLG").toString() : "";
		if (!FOREIGN_FLG.equals("")) {
			sqlStr.append(" AND INV.FOREIGN_FLG = ? ");
			spOut.put("PARAMS", index, "-1", FOREIGN_FLG);
			index++;
		}
		// GERCEK_TUZEL
		String GERCEK_TUZEL = bagIn.existsBagKey("GERCEK_TUZEL") ? bagIn.get("GERCEK_TUZEL").toString() : "";
		if (!GERCEK_TUZEL.equals("")) {
			sqlStr.append(" AND INV.GERCEK_TUZEL = ? ");
			spOut.put("PARAMS", index, "-1", GERCEK_TUZEL);
			index++;
		}

		// ÜYE_TÜRÜ
		String MBR_TYPE_CODE = bagIn.existsBagKey("MBR_TYPE_CODE") ? bagIn.get("MBR_TYPE_CODE").toString() : "";
		if (!MBR_TYPE_CODE.equals("")) {
			sqlStr.append(" AND MT.MBR_CLASS_CODE = ? ");
			spOut.put("PARAMS", index, "-1", MBR_TYPE_CODE);
			index++;
		}

		// ÜYE
		String MBR_ID = bagIn.existsBagKey("MBR_ID") ? bagIn.get("MBR_ID").toString() : "";
		if (!MBR_ID.equals("")) {
			sqlStr.append(" AND M.MBR_ID = ? ");
			spOut.put("PARAMS", index, "-1", MBR_ID);
			index++;
		}

		// YATIRIMCI_SİCİL_NO
		String REGISTRY_NO = bagIn.get("REGISTRY_NO").toString();
		if (!REGISTRY_NO.equals("") && sicilli) {
			sqlStr.append(" AND INV.REGISTRY_NO = ? ");
			spOut.put("PARAMS", index, "-1", REGISTRY_NO);
			index++;
		}

		// LEI
		String SWIFT = bagIn.get("SWIFT").toString();
		if (!SWIFT.equals("") && sicilli) {
			sqlStr.append(" AND INV.LEI = ? ");
			spOut.put("PARAMS", index, "-1", SWIFT);
			index++;
		}

		// FIRST_NAME
		String FIRST_NAME = bagIn.existsBagKey("FIRST_NAME") ? bagIn.get("FIRST_NAME").toString() : "";
		if (!FIRST_NAME.equals("")) {
			sqlStr.append(" AND INV.FIRST_NAME = ? ");
			spOut.put("PARAMS", index, "-1", FIRST_NAME);
			index++;
		}

		// LAST_NAME
		String LAST_NAME = bagIn.existsBagKey("LAST_NAME") ? bagIn.get("LAST_NAME").toString() : "";
		if (!LAST_NAME.equals("")) {
			sqlStr.append(" AND INV.LAST_NAME = ? ");
			spOut.put("PARAMS", index, "-1", LAST_NAME);
			index++;
		}
		// UNVAN

		String UNVAN = bagIn.existsBagKey("UNVAN") ? bagIn.get("UNVAN").toString() : "";
		if (!UNVAN.equals("")) {
			sqlStr.append(" AND INV.TITLE = ? ");
			spOut.put("PARAMS", index, "-1", UNVAN);
			index++;
		}

		// GENDER
		String GENDER = bagIn.existsBagKey("GENDER") ? bagIn.get("GENDER").toString() : "";
		if (!GENDER.equals("")) {
			sqlStr.append(" AND INV.GENDER = ? ");
			spOut.put("PARAMS", index, "-1", GENDER);
			index++;
		}
		// MERNIS
		String MERNIS = bagIn.existsBagKey("MERNIS") ? bagIn.get("MERNIS").toString() : "";
		if (!MERNIS.equals("")) {
			sqlStr.append(" AND INV.MERNIS = ? ");
			spOut.put("PARAMS", index, "-1", MERNIS);
			index++;
		}
		// TAX_NO
		String TAX_NO = bagIn.existsBagKey("TAX_NO") ? bagIn.get("TAX_NO").toString() : "";
		if (!TAX_NO.equals("")) {
			sqlStr.append(" AND INV.TAX_NO = ? ");
			spOut.put("PARAMS", index, "-1", TAX_NO);
			index++;
		}
		// BIRTH_PLACE
		String BIRTH_PLACE = bagIn.existsBagKey("BIRTH_PLACE") ? bagIn.get("BIRTH_PLACE").toString() : "";
		if (!BIRTH_PLACE.equals("")) {
			sqlStr.append(" AND INV.BIRTH_PLACE = ? ");
			spOut.put("PARAMS", index, "-1", BIRTH_PLACE);
			index++;
		}
		// BIRTH_DATE
		String BIRTH_DATE = bagIn.existsBagKey("BIRTH_DATE") ? bagIn.get("BIRTH_DATE").toString() : "";
		if (!BIRTH_DATE.equals("")) {
			sqlStr.append(" AND TO_CHAR(INV.BIRTH_DATE,'YYYYMMDD') = ? ");
			spOut.put("PARAMS", index, "-1", BIRTH_DATE);
			index++;
		}
		// FATHER_NAME
		String FATHER_NAME = bagIn.existsBagKey("FATHER_NAME") ? bagIn.get("FATHER_NAME").toString() : "";
		if (!FATHER_NAME.equals("")) {
			sqlStr.append(" AND INV.FATHER_NAME = ? ");
			spOut.put("PARAMS", index, "-1", FATHER_NAME);
			index++;
		}
		// TAXPAYER_TYPE
		String TAXPAYER_TYPE = bagIn.existsBagKey("TAXPAYER_TYPE") ? bagIn.get("TAXPAYER_TYPE").toString() : "";
		if (!TAXPAYER_TYPE.equals("")) {
			sqlStr.append(" AND INV.TAXPAYER_TYPE = ? ");
			spOut.put("PARAMS", index, "-1", TAXPAYER_TYPE);
			index++;
		}

		spOut.put("SQL_STR", sqlStr.toString());
		return spOut;
	}

	// RP019_CHECK_MEMBER_IS_LIMITED
	@AuroraService(serviceName = AuroraServiceEnum.RP019_CHECK_MEMBER_IS_LIMITED, messagePurpose = AuroraPurposeEnum.PURPOSE_RP019_CHECK_MEMBER_IS_LIMITED)
 public static CSBag checkMemberIsLimited(CSBag bagIn) throws CSException {
		CSBag resultBag = new CSBag();

		String memberCode = bagIn.get("MEMBER_CODE").toString();
		resultBag.put("RESULT", (StringUtils.isNotBlank(memberCode) && new GeneralParamModel().findByKeyCode("RP021_DEF_MEMBER").getKeyValue().contains(memberCode)));

		return resultBag;
	}

	// RP019_CHECK_MEMBER_CODE_IS_MANDATORY
	@AuroraService(serviceName = AuroraServiceEnum.RP019_CHECK_MEMBER_CODE_IS_MANDATORY, messagePurpose = AuroraPurposeEnum.PURPOSE_RP019_CHECK_MEMBER_CODE_IS_MANDATORY)
 public static CSBag checkMemberCodeIsMandatory(CSBag bagIn) throws CSException {
		CSBag resultBag = new CSBag();

		resultBag.put("RESULT", KSPConstants.EVET.equals(CacheUtil.getGeneralParamByKeyCode("RP019_IS_MEMBER_CODE_MANDATORY", KSPConstants.HAYIR).getKeyValue()));

		return resultBag;
	}
}