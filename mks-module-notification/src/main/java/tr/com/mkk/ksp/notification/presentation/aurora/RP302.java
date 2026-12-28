package tr.com.mkk.ksp.notification.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.common.base.SP;

/**
 * @author merden
 *
 *         To change the template for this generated type comment go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
public class RP302 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws Exception {

		SP sqlSp = new SP();
		int index = 0;
		StringBuilder sqlStr = new StringBuilder();
		String uyeKodu = bagIn.get("UYE").toString();
		String sicilNo = bagIn.get("SICIL_NO").toString();

		sqlStr.append("SELECT SICIL_NO SICIL_NO, ");
		sqlStr.append("AD_SOYAD_UNVAN AD_SOYAD_UNVAN,");
		sqlStr.append("min(KAYIT_TARIHI) KAYIT_TARIHI ");
		sqlStr.append("FROM  ( ");
		sqlStr.append("SELECT INV.REGISTRY_NO AS SICIL_NO, ");
		sqlStr.append("(INV.FIRST_NAME || ' ' || INV.LAST_NAME || ' ' || INV.TITLE) ");
		sqlStr.append("AS AD_SOYAD_UNVAN, ");
		sqlStr.append("TO_CHAR (M.RECEIVED_DATE, 'DD/MM/YYYY') AS KAYIT_TARIHI ");
		sqlStr.append("FROM MEMBERS MBR, ");
		sqlStr.append("		INVESTORS INV, ");
		sqlStr.append("		INV_NOTIFICATION_CHOICES INC, ");
		sqlStr.append("		ACCS_IN_MBRS AIM, ");
		sqlStr.append("		ACCOUNT_IDENTITIES AI, ");
		sqlStr.append("		MESSAGES M ");
		sqlStr.append("WHERE 	INC.RECORD_STATUS = 'A' ");
		sqlStr.append("		AND MBR.RECORD_STATUS = 'A' ");
		sqlStr.append(" 	AND INV.RECORD_STATUS = 'A' ");
		sqlStr.append("		AND AIM.RECORD_STATUS = 'A' ");
		sqlStr.append("		AND AI.RECORD_STATUS = 'A' ");
		sqlStr.append("		AND INV.OBJID = INC.REGISTRY_NO_OID ");
		sqlStr.append("		AND MBR.OBJID = AIM.MBR_ID_OID ");
		sqlStr.append("		AND AI.CSD_ACC_ID_OID=AIM.CSD_ACC_ID_OID ");
		sqlStr.append("     AND AI.REGISTRY_NO_OID=INC.REGISTRY_NO_OID ");
		sqlStr.append(" 	AND INC.MSG_ID_OID=M.OBJID ");
		sqlStr.append("		AND INC.ECAS_TYPE = '2' ");

		if (!uyeKodu.equals("")) {
			sqlStr.append("AND MBR.MBR_ID  = ? ");
			sqlSp.put("PARAMS", index, "-1", uyeKodu);
			index++;
		}
		if (!sicilNo.equals("")) {
			sqlStr.append(" AND INV.REGISTRY_NO= ?");
			sqlSp.put("PARAMS", index, "-1", sicilNo);
			index++;
		}
		sqlStr.append("         )");
		sqlStr.append("  GROUP BY SICIL_NO, AD_SOYAD_UNVAN ");
		sqlSp.put("SQL_STR", sqlStr.toString());
		return sqlSp;
	}
}
