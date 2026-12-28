package tr.com.mkk.ksp.generalassembly.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;

public class RP247 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws CSException, KSPException {

		String sqlStr = "";
		SP sqlSp = new SP();
		int index = 0;

		sqlStr += " SELECT MBR.MBR_ID IHRACCI_UYE, TO_CHAR(GCI.GK_DATE,'DD/MM/YYYY') GK_TARIHI, ISN.ISIN KIYMET_KODU, ";
		sqlStr += " DECODE (IM.GROUP_CODE, ";
		sqlStr += " 'E', 'Eski', ";
		sqlStr += " 'Y', 'Yeni', ";
		sqlStr += " 'MZ', 'Makbuz',";
		sqlStr += " 'I', 'İmtiyaz' ";
		sqlStr += " ) GRUP_KODU ";
		sqlStr += " FROM GK_CONTROL_INFOS GCI, ISINS ISN, ISINS_MICS IM, MEMBERS MBR ";
		sqlStr += " WHERE GCI.RECORD_STATUS = 'A' ";
		sqlStr += " AND ISN.RECORD_STATUS = 'A' ";
		sqlStr += " AND IM.RECORD_STATUS = 'A' ";
		sqlStr += " AND MBR.RECORD_STATUS = 'A' ";
		sqlStr += " AND GCI.MBR_ID_OID = MBR.OBJID ";
		sqlStr += " AND GCI.MBR_ID_OID = ISN.MBR_ID_OID ";
		sqlStr += " AND IM.ISIN_OID = ISN.OBJID ";
		sqlStr += " AND IM.GROUP_CODE IN ('E', 'Y', 'MZ', 'I') ";
		sqlStr += " AND IM.SEC_STAT = 'Y' ";
		sqlStr += " AND GCI.OP_STAT = 'ON' ";
		sqlStr += " AND GCI.GK_DATE >= TO_DATE (?, 'yyyymmdd') ";
		sqlStr += " AND ( ISN.OBJID NOT IN ( ";
		sqlStr += " SELECT GI.ISIN_OID ";
		sqlStr += " FROM GK_INFOS GI ";
		sqlStr += " WHERE GI.GK_START_DATE = GCI.GK_DATE ";
		sqlStr += " AND GI.ISSUER_MBR_ID_OID = GCI.MBR_ID_OID) ";
		sqlStr += " OR ISN.OBJID IN ( ";
		sqlStr += " SELECT GI.ISIN_OID ";
		sqlStr += " FROM GK_INFOS GI ";
		sqlStr += " WHERE GI.GK_START_DATE = GCI.GK_DATE ";
		sqlStr += " AND GI.ISSUER_MBR_ID_OID = GCI.MBR_ID_OID ";
		sqlStr += " AND GI.OP_STAT <> 'ON' ";
		sqlStr += " AND GI.ISIN_OID NOT IN( ";
		sqlStr += " SELECT GIF.ISIN_OID ";
		sqlStr += " FROM GK_INFOS GIF ";
		sqlStr += " WHERE GIF.GK_START_DATE = GI.GK_START_DATE ";
		sqlStr += " AND GIF.ISSUER_MBR_ID_OID = GI.ISSUER_MBR_ID_OID ";
		sqlStr += " AND GIF.OP_STAT = 'ON') ";
		sqlStr += " ) ";
		sqlStr += " ) ";

		sqlSp.put("PARAMS", index++, "-1", new MKKDateTime(true).toDateString());

		if (bagIn.existsBagKey("IHRACCI_KURUM") && !bagIn.get("IHRACCI_KURUM").toString().equals("")) {
			sqlStr += " AND MBR.MBR_ID = ? ";
			sqlSp.put("PARAMS", index, "-1", bagIn.get("IHRACCI_KURUM").toString());
			index++;
		}

		if (bagIn.existsBagKey("GK_TARIHI1") && !bagIn.get("GK_TARIHI1").toString().equals("")) {
			sqlStr += " AND GCI.GK_DATE >= TO_DATE( ?, 'YYYYMMDD') ";
			sqlSp.put("PARAMS", index, "-1", bagIn.get("GK_TARIHI1").toString());
			index++;
		}
		if (bagIn.existsBagKey("GK_TARIHI2") && !bagIn.get("GK_TARIHI2").toString().equals("")) {
			sqlStr += " AND GCI.GK_DATE <= TO_DATE( ?, 'YYYYMMDD') ";
			sqlSp.put("PARAMS", index, "-1", bagIn.get("GK_TARIHI2").toString());
			index++;
		}

		if (bagIn.existsBagKey("ISIN1") && !bagIn.get("ISIN1").toString().equals("")) {
			sqlStr += " AND ISN.ISIN >= ? ";
			sqlSp.put("PARAMS", index, "-1", bagIn.get("ISIN1").toString());
			index++;
		}
		if (bagIn.existsBagKey("ISIN2") && !bagIn.get("ISIN2").toString().equals("")) {
			sqlStr += " AND ISN.ISIN <= ? ";
			sqlSp.put("PARAMS", index, "-1", bagIn.get("ISIN2").toString());
			index++;
		}

		sqlStr += " ORDER BY IHRACCI_UYE, GK_TARIHI, KIYMET_KODU, GRUP_KODU ";

		sqlSp.put("SQL_STR", sqlStr);
		return sqlSp;
	}
}