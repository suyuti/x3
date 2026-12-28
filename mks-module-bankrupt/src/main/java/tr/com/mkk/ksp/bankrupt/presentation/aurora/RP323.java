/*
 * Created on 09.03.2007
 *
 * To change the template for this generated file go to
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.bankrupt.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.report.AbstractReport;

/**
 * Java class to produce the report SQL for RP067 report.
 * 
 * @author egundogan
 *
 */
public class RP323 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws CSException, KSPException {

		StringBuilder str = new StringBuilder();
		SP sqlSp = new SP();
		int index = 0;

		str.append("/* RP323 Iflas Erteleme Bilgileri Raporu*/ ");
		str.append("SELECT   MBR.MBR_ID UYE_KODU, INV.REGISTRY_NO SICIL_NO, ");
		str.append("         TRIM (INV.FIRST_NAME || ' ' || INV.LAST_NAME || ' ' || INV.TITLE) AS AD_SOYAD_UNVAN, ");
		str.append("         BSI.EXECUTIVE_OFFICE BILDIREN_KURUM, BSI.DECISION_NUMBER KARAR_NO, ");
		str.append("         TO_CHAR(MSG.RECEIVED_DATE ,'DD/MM/YYYY') ISLEM_TARIHI, BSI.MBR_USERCODE GIRIS_KULLANICI_KODU ");
		str.append("  FROM   BANKRUPT_SUSPEND_INFOS bsi, MEMBERS mbr, INVESTORS inv, MESSAGES MSG ");
		str.append(" WHERE       BSI.MBR_ID_OID = MBR.OBJID ");
		str.append("         AND BSI.REGISTRY_NO_OID = INV.OBJID ");
		str.append("         AND BSI.ENTRY_MSG_ID_OID = MSG.OBJID ");
		str.append("         AND BSI.RECORD_STATUS = 'A' ");
		str.append("         AND MBR.RECORD_STATUS = 'A' ");
		str.append("         AND INV.RECORD_STATUS = 'A' ");
		str.append("         AND MSG.RECORD_STATUS = 'A' ");
		str.append("         AND BSI.OP_STAT IN ('ON', 'SG') ");

		if (bagIn.existsBagKey("UYE_KODU") && !bagIn.get("UYE_KODU").toString().equals("")) {
			str.append("         AND MBR.MBR_ID = ? ");
			sqlSp.put("PARAMS", index++, "-1", bagIn.get("UYE_KODU").toString());
		}
		if (bagIn.existsBagKey("SICIL_NO") && !bagIn.get("SICIL_NO").toString().equals("")) {
			str.append("         AND INV.REGISTRY_NO = ? ");
			sqlSp.put("PARAMS", index++, "-1", bagIn.get("SICIL_NO").toString());
		}
		if (bagIn.existsBagKey("BILDIREN_KURUM") && !bagIn.get("BILDIREN_KURUM").toString().equals("")) {
			str.append("         AND BSI.EXECUTIVE_OFFICE = ? ");
			sqlSp.put("PARAMS", index++, "-1", bagIn.get("BILDIREN_KURUM").toString());
		}
		if (bagIn.existsBagKey("KARAR_NO") && !bagIn.get("KARAR_NO").toString().equals("")) {
			str.append("         AND BSI.DECISION_NUMBER = ? ");
			sqlSp.put("PARAMS", index++, "-1", bagIn.get("KARAR_NO").toString());
		}
		if (bagIn.existsBagKey("ISLEM_TARIHI") && !bagIn.get("ISLEM_TARIHI").toString().equals("")) {
			str.append("         AND MSG.RECEIVED_DATE = TO_DATE (?, 'yyyymmdd') ");
			sqlSp.put("PARAMS", index++, "-1", bagIn.get("ISLEM_TARIHI").toString());
		}

		str.append(" ORDER BY ISLEM_TARIHI DESC,UYE_KODU,SICIL_NO ");

		sqlSp.put("SQL_STR", str.toString());

		return sqlSp;
	}
}