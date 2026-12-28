package tr.com.mkk.ksp.generalassembly.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;

public class RP070 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws CSException, KSPException {

		String sqlStr = "";
		SP sqlSp = new SP();
		int index = 0;

		sqlStr = sqlStr + "	SELECT	/* RP070 - Genel Kurul Bilgilendirme Raporu */ ";
		sqlStr = sqlStr + "	MBRS.MBR_ID IHRACCI_UYE_KODU, ";
		sqlStr = sqlStr + "	ISNS.ISIN ISIN,	";
		sqlStr = sqlStr
				+ "	TO_CHAR(GKI.GK_START_DATE,'DD/MM/YYYY') || ' '||(SUBSTR(GKI.GK_START_TIME,1,2)||':'||SUBSTR(GKI.GK_START_TIME,3,2)||':'||SUBSTR(GKI.GK_START_TIME,5,2)) GENEL_KURUL_TARIHI,	";
		sqlStr = sqlStr + "	GKI.PLACE GENEL_KURUL_YERI,	";
		sqlStr = sqlStr + "	GKI.GK_DEFINITION ACIKLAMA, ";
		sqlStr = sqlStr + "	DECODE(GKI.GK_TYPE,'1','Olağan','2','Olağanüstü','3','imtiyazlı','4','BASK')GK_TYPE ";
		sqlStr = sqlStr + "	FROM ";
		sqlStr = sqlStr + "	GK_INFOS GKI, ";
		sqlStr = sqlStr + "	ISINS ISNS,	";
		sqlStr = sqlStr + "	MEMBERS MBRS ";
		if ((bagIn.existsBagKey("IHRACCI_UYE_KODU") && !bagIn.get("IHRACCI_UYE_KODU").toString().equals(""))
				|| (bagIn.existsBagKey("IHRACCI_UYE_KODU2") && !bagIn.get("IHRACCI_UYE_KODU2").toString().equals(""))) {
			sqlStr = sqlStr + ", MEMBER_CLASSES MC  ";
		}
		sqlStr = sqlStr + "	WHERE GKI.RECORD_STATUS='A'	";
		sqlStr = sqlStr + "	AND ISNS.RECORD_STATUS='A' ";
		sqlStr = sqlStr + "	AND MBRS.RECORD_STATUS='A' ";
		sqlStr = sqlStr + "	AND GKI.ISIN_OID=ISNS.OBJID	";
		sqlStr = sqlStr + "	AND ISNS.MBR_ID_OID=MBRS.OBJID ";
		sqlStr = sqlStr + "	AND GKI.OP_STAT IN ('ON','I') ";

		if ((bagIn.existsBagKey("IHRACCI_UYE_KODU") && !bagIn.get("IHRACCI_UYE_KODU").toString().equals(""))
				|| (bagIn.existsBagKey("IHRACCI_UYE_KODU2") && !bagIn.get("IHRACCI_UYE_KODU2").toString().equals(""))) {
			sqlStr = sqlStr + "	AND MC.RECORD_STATUS='A'  ";
			sqlStr = sqlStr + "	AND MBRS.MBR_CLASS_CODE_OID = MC.OBJID  ";
			sqlStr = sqlStr + "	AND MC.MBR_CLASS_CODE = 'IH'  ";
		}
		sqlStr = sqlStr + "	AND MBRS.MBR_ID BETWEEN NVL(?,' ') AND NVL(?,'ZZZZZZZZ') ";
		sqlSp.put("PARAMS", index, "-1", bagIn.get("IHRACCI_UYE_KODU").toString());
		index++;
		sqlSp.put("PARAMS", index, "-1", bagIn.get("IHRACCI_UYE_KODU2").toString());
		index++;

		sqlStr = sqlStr + "	  AND ISNS.ISIN BETWEEN NVL(?,' ') AND NVL(?,'ZZZZZZZZZ') ";
		sqlSp.put("PARAMS", index, "-1", bagIn.get("ISIN").toString());
		index++;
		sqlSp.put("PARAMS", index, "-1", bagIn.get("ISIN2").toString());
		index++;

		if (bagIn.existsBagKey("GKT") && !bagIn.get("GKT").toString().equals("") && bagIn.existsBagKey("GKT2")
				&& !bagIn.get("GKT2").toString().equals("")) {
			sqlStr = sqlStr + "	  AND GKI.GK_START_DATE BETWEEN TO_DATE(?,'YYYYMMDD') AND TO_DATE(?,'YYYYMMDD') ";
			sqlSp.put("PARAMS", index, "-1", bagIn.get("GKT").toString());
			index++;
			sqlSp.put("PARAMS", index, "-1", bagIn.get("GKT2").toString());
			index++;
		}
		else if (bagIn.existsBagKey("GKT") && !bagIn.get("GKT").toString().equals("")) {
			sqlStr = sqlStr + "	  AND GKI.GK_START_DATE >= TO_DATE(?,'YYYYMMDD') ";
			sqlSp.put("PARAMS", index, "-1", bagIn.get("GKT").toString());
			index++;
		}
		else if (bagIn.existsBagKey("GKT2") && !bagIn.get("GKT2").toString().equals("")) {
			sqlStr = sqlStr + "	  AND GKI.GK_START_DATE <= TO_DATE(?,'YYYYMMDD') ";
			sqlSp.put("PARAMS", index, "-1", bagIn.get("GKT2").toString());
			index++;
		}

		sqlStr = sqlStr + "	ORDER BY ";
		sqlStr = sqlStr + "	GKI.GK_START_DATE desc, ";
		sqlStr = sqlStr + "	IHRACCI_UYE_KODU asc, ";
		sqlStr = sqlStr + "	ISIN asc ";

		sqlSp.put("SQL_STR", sqlStr);
		return sqlSp;
	}

}
