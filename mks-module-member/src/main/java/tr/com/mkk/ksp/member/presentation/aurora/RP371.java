
package tr.com.mkk.ksp.member.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.report.AbstractReport;

public class RP371 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws Exception {

		int index = 0;
		SP spOut = new SP();

		String sqlStr = "  SELECT MBR.MBR_ID UYE_KODU, " +
				"MBR.TITLE UYE_UNVANI, " +
				"MC.MBR_CLASS_DESC UYE_TURU, " +
				"MT.MBR_TYPE_DESC UYE_TIPI, " +
				"DECODE (MBRENT.MBR_ISSUE_CLASS, 'STOCK','Pay Senedi', 'YF','Yatırım Fonu', 'OSBA','ÖSBA', 'VDK','Diğer Menkul Kıymet','BYF','Borsa Yatırım Fonu', 'VR','Yapılandırılmış Ürünler', 'DIBS','DİBS', 'OTHER','Diğer', 'TEST','Test', '') IHRAC_TURU, "
				+
				"replace(replace(replace(replace(replace(replace(replace(custd_class,1,'Yabancı Saklama'),2,'Portföy Saklama'),3,'Genel Saklama'),4,'Diğer'),5,'Test'),6,'Sınırlı Saklama'),7,'Elüs Saklama') SAKLAMA_TURU, "
				+
				"DECODE (MBRENT.MEMBERSHIP_TYPE, 'NR','Normal', 'DR','Diğer', '61','61/B','TS','TVS ile saklama sözleşmesi var.','GS','GİP/POP','') UYELIK_AIDATI, "
				+
				"MBRENT.PAID_CAPITAL ODENMIS_SERMAYE, " +
				"MBRENT.MEMBERSHIP_FEE UYELIK_GIRIS_AIDATI_TUTARI, to_char(MBR.MKK_REG_DATE, 'DD/MM/YYYY')  UYE_TANIMLANMA_TARIHI " +
				"FROM MEMBERS MBR, " +
				"MEMBER_CLASSES MC, " +
				"MEMBER_TYPES MT, " +
				"MEMBER_STATUSES MS, " +
				"MEMBER_STATUSES_DESC MSC, " +
				"MBR_TYPES_CLASSES MTC, " +
				"MBR_ENT_FEE_NOTIFS MBRENT " +
				"WHERE     MBR.RECORD_STATUS = 'A' " +
				"AND MSC.RECORD_STATUS = 'A' " +
				"AND MC.RECORD_STATUS = 'A' " +
				"AND MT.RECORD_STATUS = 'A' " +
				"AND MTC.RECORD_STATUS = 'A' " +
				"AND MS.RECORD_STATUS = 'A' " +
				"AND MBRENT.RECORD_STATUS = 'A' " +
				"AND MS.OBJID(+) = MSC.MBR_STATUSES_CODE_OID " +
				"AND MBR.MBR_STATUS_CODE_OID = MSC.MBR_STATUSES_CODE_OID " +
				"AND MBR.MBR_STATUSES_DESC_CODE_OID = MSC.OBJID " +
				"AND MBR.MBR_CLASS_CODE_OID = MC.OBJID " +
				"AND MBR.MBR_TYPE_CODE_OID = MT.OBJID " +
				"AND MTC.MBR_CLASS_CODE_OID = MC.OBJID " +
				"AND MTC.MBR_TYPE_CODE_OID = MT.OBJID " +
				"AND MBRENT.MBR_ID_OID =  MBR.OBJID ";

		String mbrId = bagIn.get("MBR_ID").toString();
		if (!mbrId.equals("")) {
			sqlStr += "AND MBR.MBR_ID LIKE NVL(?,'%') ";
			spOut.put("PARAMS", index++, "-1", mbrId);
		}

		String mbrClassCode = bagIn.get("MBR_CLASS_CODE").toString();
		if (!mbrClassCode.equals("")) {
			sqlStr += "AND MC.MBR_CLASS_CODE LIKE NVL(?,'%') ";
			spOut.put("PARAMS", index++, "-1", mbrClassCode);
		}

		String mbrTypeCode = bagIn.get("MBR_TYPE_CODE").toString();
		if (!mbrTypeCode.equals("")) {
			sqlStr += "AND MT.MBR_TYPE_CODE LIKE NVL(?,'%') ";
			spOut.put("PARAMS", index++, "-1", mbrTypeCode);
		}

		String opStat = bagIn.get("MBR_OP_STAT").toString();
		if (!opStat.equals("")) {
			sqlStr += "AND MBR.MBR_OP_STAT LIKE NVL(?,'%') ";
			spOut.put("PARAMS", index++, "-1", opStat);
		}

		String mbrStatus = bagIn.get("MBR_STATUS").toString();
		if (!"".equals(mbrStatus)) {
			sqlStr += " AND  MS.MBR_STATUS_CODE= ? ";
			spOut.put("PARAMS", index++, "-1", mbrStatus);
		}

		String saklamaTuru = bagIn.get("SAKLAMA_TURU").toString();
		if (!"".equals(saklamaTuru)) {
			sqlStr += " AND  MBR.CUSTD_CLASS= ? ";
			spOut.put("PARAMS", index++, "-1", saklamaTuru);
		}
		String ihracTuru = bagIn.get("IHRAC_TURU").toString();
		if (!ihracTuru.equals("")) {
			sqlStr += "AND MBRENT.MBR_ISSUE_CLASS= ? ";
			spOut.put("PARAMS", index++, "-1", ihracTuru);
		}
		String uyelikAidatı = bagIn.get("UYELIK_AIDATI").toString();
		if (!uyelikAidatı.equals("")) {
			sqlStr += "AND MBRENT.MEMBERSHIP_TYPE= ? ";
			spOut.put("PARAMS", index++, "-1", uyelikAidatı);
		}

		if (!bagIn.get("MBR_STATUS_CODE_OID").toString().equals("")) {
			sqlStr += "AND MSC.OBJID =  ? ";
			spOut.put("PARAMS", index++, "-1", bagIn.get("MBR_STATUS_CODE_OID").toString());
		}

		sqlStr += "ORDER BY MBR.MBR_ID,MBR.TITLE ";

		spOut.put("SQL_STR", sqlStr);
		return spOut;
	}
}
