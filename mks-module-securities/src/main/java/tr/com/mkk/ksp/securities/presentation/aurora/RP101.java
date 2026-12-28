package tr.com.mkk.ksp.securities.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.common.base.SP;

/**
 * @author meroglu
 *
 *         Window - Preferences - Java - Code Style - Code Templates
 */
public class RP101 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws Exception {

		SP sqlSp = new SP();
		int index = 0;
		StringBuilder sqlStr = new StringBuilder("");

		sqlStr.append("SELECT /* RP101 Menkul Takas Kodlar? Raporu*/ ");
		sqlStr.append("ISI.CH_SEC_CODE TAKAS_KODU, ");
		sqlStr.append("ISI.GROUP_CODE GRUP, ");
		sqlStr.append("ISINS.ISIN ISIN, ");
		sqlStr.append("ISINS.ISIN_DESC ISIN_ACIKLAMA, ");
		sqlStr.append("MEMBERS.MBR_ID IHRACCI_KODU ");
		sqlStr.append("FROM ");
		sqlStr.append("ISINS_MICS ISI, ");
		sqlStr.append("ISINS ISINS, ");
		sqlStr.append("MEMBERS MEMBERS ");
		sqlStr.append("WHERE ");
		sqlStr.append("ISI.ISIN_OID=ISINS.OBJID ");
		sqlStr.append("AND ISINS.MBR_ID_OID=MEMBERS.OBJID ");
		sqlStr.append("AND ISI.RECORD_STATUS = 'A' ");
		sqlStr.append("AND ISINS.RECORD_STATUS = 'A' ");
		sqlStr.append("AND MEMBERS.RECORD_STATUS = 'A' ");

		if (bagIn.existsBagKey("TAKAS_KODU") && !bagIn.get("TAKAS_KODU").toString().equals("")) {
			sqlStr.append("AND ISI.CH_SEC_CODE = ? ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("TAKAS_KODU").toString());
			index++;
		}

		if (bagIn.existsBagKey("GRUP") && !bagIn.get("GRUP").toString().equals("")) {
			sqlStr.append("AND ISI.GROUP_CODE = ? ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("GRUP").toString());
			index++;
		}

		if (bagIn.existsBagKey("ISIN") && !bagIn.get("ISIN").toString().equals("")) {
			sqlStr.append("AND ISINS.ISIN = ? ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("ISIN").toString());
			index++;
		}

		if (bagIn.existsBagKey("IHRACCI_KODU") && !bagIn.get("IHRACCI_KODU").toString().equals("")) {
			sqlStr.append("AND MEMBERS.MBR_ID = ? ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("IHRACCI_KODU").toString());
			index++;
		}

		sqlStr.append("ORDER BY ");
		sqlStr.append("IHRACCI_KODU, ");
		sqlStr.append("ISIN, ");
		sqlStr.append("TAKAS_KODU");

		sqlSp.put("SQL_STR", sqlStr.toString());

		return sqlSp;
	}
}
