
package tr.com.mkk.ksp.member.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.report.AbstractReport;

public class RP029_1 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws CSException {

		StringBuilder strSql = new StringBuilder();
		SP spOut = new SP();

		String mbrId = bagIn.existsBagKey("MBR_ID") ? bagIn.get("MBR_ID").toString() : "";
		String mbrIdClassCode = bagIn.existsBagKey("MBR_CLASS_CODE") ? bagIn.get("MBR_CLASS_CODE").toString() : "";
		String mbrTypeCode = bagIn.existsBagKey("MBR_TYPE_CODE") ? bagIn.get("MBR_TYPE_CODE").toString() : "";
		String mbrStatus = bagIn.existsBagKey("MBR_STATUS") ? bagIn.get("MBR_STATUS").toString() : "";
		String mbrStatusCodeId = bagIn.existsBagKey("MBR_STATUS_CODE_OID") ? bagIn.get("MBR_STATUS_CODE_OID").toString() : "";
		String mbrOpStat = bagIn.existsBagKey("MBR_OP_STAT") ? bagIn.get("MBR_OP_STAT").toString() : "";
		String mbrIletisimTuru = bagIn.existsBagKey("MBR_ILETISIM_TURU") ? bagIn.get("MBR_ILETISIM_TURU").toString() : "";

		strSql.append("SELECT MEM.MBR_ID UYE_KODU, ");
		strSql.append("       MEM.TITLE UYE_UNVANI, ");
		strSql.append("       TYP.MBR_TYPE_DESC UYE_TIPI, ");
		strSql.append("       CLS.MBR_CLASS_DESC UYE_TURU, ");
		strSql.append("       ST.MBR_STATUS_DESC UYE_STATUSU, ");
		strSql.append("       STD.MEMBER_STATUSES_DESC UYE_STATU_ACIKLAMA, ");
		strSql.append("       DECODE (MEM.MBR_OP_STAT, ");
		strSql.append("               'N', 'İşleme Açık', ");
		strSql.append("               'M', 'İşleme Kapalı') ISLEM_DURUMU, ");
		strSql.append("       CONT.FIRSTNAME || CONT.SURNAME AD_SOYAD, ");
		strSql.append("       CONT.TITLE UNVAN, ");
		strSql.append("       DECODE (CONT.COMMUNICATION_TYPE, ");
		strSql.append("               'TY', 'Teknik Yetkili', ");
		strSql.append("               'İletişim Yetkilisi') ");
		strSql.append("           ILETISIM_TURU, ");
		strSql.append(" CONT.TEL TELEFON, ");
		strSql.append("       CONT.EMAIL E_POSTA ");
		strSql.append("  FROM MEMBERS               MEM, ");
		strSql.append("       MEMBER_STATUSES       ST, ");
		strSql.append("       MEMBER_STATUSES_DESC  STD, ");
		strSql.append("       MBR_AUTH_CONTACTS     CONT, ");
		strSql.append("       MEMBER_TYPES          TYP, ");
		strSql.append("       MEMBER_CLASSES        CLS ");
		strSql.append(" WHERE     MEM.MBR_STATUS_CODE_OID = ST.OBJID ");
		strSql.append("       AND MEM.MBR_STATUSES_DESC_CODE_OID = STD.OBJID ");
		strSql.append("       AND CONT.MBR_ID_OID = MEM.OBJID ");
		strSql.append("       AND MEM.MBR_TYPE_CODE_OID = TYP.OBJID ");
		strSql.append("       AND MEM.MBR_CLASS_CODE_OID = CLS.OBJID ");
		strSql.append("       AND MEM.RECORD_STATUS = 'A' ");
		strSql.append("       AND ST.RECORD_STATUS = 'A' ");
		strSql.append("       AND STD.RECORD_STATUS = 'A' ");
		strSql.append("       AND CONT.RECORD_STATUS = 'A' ");
		strSql.append("       AND TYP.RECORD_STATUS = 'A' ");
		strSql.append("       AND CLS.RECORD_STATUS = 'A' ");
		strSql.append("       AND CONT.OP_STAT = 'ON' ");

		if (!mbrId.equals("")) {
			strSql.append("AND MEM.MBR_ID = ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", mbrId);
		}

		if (!mbrStatus.equals("")) {
			strSql.append("AND ST.MBR_STATUS_CODE = ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", mbrStatus);
		}

		if (!mbrStatusCodeId.equals("")) {
			strSql.append("AND STD.OBJID = ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", mbrStatusCodeId);
		}

		if (!mbrOpStat.equals("")) {
			strSql.append("AND MEM.MBR_OP_STAT = ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", mbrOpStat);
		}

		if (!mbrIdClassCode.equals("")) {
			strSql.append("AND CLS.MBR_CLASS_CODE = ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", mbrIdClassCode);
		}

		if (!mbrTypeCode.equals("")) {
			strSql.append("AND TYP.MBR_TYPE_CODE = ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", mbrTypeCode);
		}
		
		 if (!mbrIletisimTuru.equals("")) {
		 strSql.append("AND CONT.COMMUNICATION_TYPE = ? ");
		 spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", mbrIletisimTuru);
		 }

		spOut.put("SQL_STR", strSql.toString());
		return spOut;
	}
}
