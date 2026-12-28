
package tr.com.mkk.ksp.member.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.report.AbstractReport;

public class RP320 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws Exception {

		int index = 0;
		SP spOut = new SP();

		StringBuilder strSql = new StringBuilder();

		strSql.append("SELECT /* RP320 - Uye  Bilgileri Raporu */ DISTINCT ");
		strSql.append("ME.MBR_ID UYEKODU, ");
		strSql.append("ME.TITLE  UYEUNVAN, ");
		strSql.append("MC.MBR_CLASS_DESC UYETURU, ");
		strSql.append("MT.MBR_TYPE_DESC UYETIP, ");
		strSql.append("MS.MBR_STATUS_DESC UYE_STATUSU, ");
		strSql.append("DECODE(ME.MBR_OP_STAT ,'N','İşleme Açık','M','İşleme Kapalı') ISLEM_DURUMU, ");
		strSql.append("MBR_ORTAK_ISLEM.MBR_ID ORTAK_ISLEM_YAPAN_UYE, ");
		strSql.append("ME.ALO_MKK_CODE ALO_MKK_KODU, ");
		strSql.append("ME.CANCEL_MBR_COMMENT UYE_IPTAL_NEDENI, ");
		strSql.append("ME.IVR_CODE IVR_KODU, ");
		strSql.append("TO_CHAR(ME.ENTRY_DATE,'dd/MM/yyyy') GIRIS_TARIHI, ");
		strSql.append("ME.ENTRY_DATE, ");
		strSql.append("DECODE(ME.HAS_COMMITMENT,'Y','VAR','N','YOK') FIZIKI_TESLIM_TAAHHUTNAMESI, ");
		strSql.append("ME.FAX_NO1 FAX_NUMARASI, ");
		strSql.append("MU_GIREN.MBR_USERCODE GIREN_KULLANICI, ");
		strSql.append("MU_ONAYLAYAN.MBR_USERCODE ONAYLAYAN_KULLANICI, ");
		strSql.append("SEC.SECTOR_DESC SEKTOR, ");
		strSql.append("SUB_SEC.SUB_SECTOR_DESC ALT_SEKTOR, ");
		strSql.append("TO_CHAR(ME.APPROVAL_DATE,'dd/MM/yyyy')  ONAY_TARIHI, ");
		strSql.append("DECODE(ME.OP_STAT,'GR','Giriş','ON','Onay','IP','İptal') KAYIT_DURUMU ");
		strSql.append("FROM ");
		strSql.append("MEMBER_CLASSES MC, ");
		strSql.append("MEMBERS MBR_ORTAK_ISLEM, ");
		strSql.append("MEMBER_ENTRIES ME, ");
		strSql.append("MEMBER_TYPES MT, ");
		strSql.append("MEMBER_STATUSES MS, ");
		strSql.append("MBR_TYPES_CLASSES MTC, ");
		strSql.append("MBR_USERS MU_GIREN, ");
		strSql.append("MBR_USERS MU_ONAYLAYAN, ");
		strSql.append("SECTORS SEC, ");
		strSql.append("SUB_SECTORS SUB_SEC ");
		strSql.append("WHERE ");
		strSql.append("ME.RECORD_STATUS='A' ");
		strSql.append("AND ME.MBR_USER_ENTRY  =MU_GIREN.OBJID ");
		strSql.append("AND ME.MBR_USER_APPROVE  =MU_ONAYLAYAN.OBJID(+) ");
		strSql.append("AND ME.OP_MBR_ID_OID  =MBR_ORTAK_ISLEM.OBJID ");
		strSql.append("AND ME.MBR_CLASS_CODE_OID=MC.OBJID ");
		strSql.append("AND ME.MBR_TYPE_CODE_OID=MT.OBJID ");
		strSql.append("AND ME.SECTOR_CODE_OID=SEC.OBJID(+) ");
		strSql.append("AND ME.MBR_STATUS_CODE_OID=MS.OBJID(+) ");
		strSql.append("AND ME.SUB_SECTOR_CODE_OID=SUB_SEC.OBJID(+) ");
		strSql.append("AND MTC.MBR_CLASS_CODE_OID=MC.OBJID ");
		strSql.append("AND MTC.MBR_TYPE_CODE_OID=MT.OBJID ");

		String mbrId = bagIn.get("MBR_ID").toString();
		if (!mbrId.equals("")) {
			strSql.append("AND ME.MBR_ID LIKE NVL(?,'%') ");
			spOut.put("PARAMS", index++, "-1", mbrId);
		}

		String mbrClassCode = bagIn.get("MBR_CLASS_CODE").toString();
		if (!mbrClassCode.equals("")) {
			strSql.append("AND MC.MBR_CLASS_CODE LIKE NVL(?,'%') ");
			spOut.put("PARAMS", index++, "-1", mbrClassCode);
		}

		String mbrTypeCode = bagIn.get("MBR_TYPE_CODE").toString();
		if (!mbrTypeCode.equals("")) {
			strSql.append("AND MT.MBR_TYPE_CODE LIKE NVL(?,'%') ");
			spOut.put("PARAMS", index++, "-1", mbrTypeCode);
		}

		String mbrStatus = bagIn.get("MBR_STATUS").toString();
		if (!mbrStatus.equals("")) {
			strSql.append("AND MS.MBR_STATUS_CODE LIKE NVL(?,'%') ");
			spOut.put("PARAMS", index++, "-1", mbrStatus);
		}

		String updateDate1 = bagIn.get("DATE_FROM").toString();
		String updateDate2 = bagIn.get("DATE_TO").toString();

		if (!updateDate1.equals("") && !updateDate2.equals("")) {
			strSql.append("AND TRUNC(ME.ENTRY_DATE) BETWEEN TO_DATE ( ?, 'YYYYMMDD') AND TO_DATE (?, 'YYYYMMDD') ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", updateDate1);
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", updateDate2);
		}
		else if (!updateDate1.equals("") && updateDate2.equals("")) {
			strSql.append("AND TRUNC(ME.ENTRY_DATE) > TO_DATE ( ?, 'YYYYMMDD') ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", updateDate1);
		}
		else if (updateDate1.equals("") && !updateDate2.equals("")) {
			strSql.append("AND TRUNC(ME.ENTRY_DATE) <= TO_DATE ( ?, 'YYYYMMDD') ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", updateDate2);
		}

		strSql.append("ORDER BY UYEKODU,ME.ENTRY_DATE DESC");

		spOut.put("SQL_STR", strSql.toString());
		return spOut;
	}
}
