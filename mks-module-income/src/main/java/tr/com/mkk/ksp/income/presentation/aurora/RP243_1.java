package tr.com.mkk.ksp.income.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.report.AbstractReport;

public class RP243_1 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws Exception {

		StringBuilder buffer = new StringBuilder();
		SP sqlSp = new SP();
		int index = 0;

		buffer.append("/* RP243_1 Komisyon Bagisiklik Raporu(Uye) */ ");
		buffer.append("SELECT   indef.inc_code INC_CODE, " +
				"mbr.mbr_id MBR_ID, mbr.title MBR_TITLE ");
		buffer.append("FROM incexp_mbrs incexpmbr, members mbr, income_defs indef ");
		buffer.append("WHERE incexpmbr.record_status = 'A' " +
				"AND mbr.record_status = 'A' " +
				"AND indef.record_status = 'A' " +
				"AND incexpmbr.inc_def_oid = indef.objid " +
				"AND incexpmbr.mbr_id_oid = mbr.objid ");

		if (bagIn.existsBagKey("MEMBER") && !bagIn.get("MEMBER").toString().equals("")) {
			buffer.append("AND mbr.mbr_id = ? ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("MEMBER").toString());
			index++;
		}
		if (bagIn.existsBagKey("INC_TYPE_OID")
				&& !(bagIn.get("INC_TYPE_OID").toString().equals("") || bagIn.get("INC_TYPE_OID").toString().equals("0"))) {
			buffer.append("AND indef.objid = ? ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("INC_TYPE_OID").toString());
			index++;
		}

		buffer.append("ORDER BY indef.inc_code, mbr.mbr_id ");

		sqlSp.put("SQL_STR", buffer.toString());

		return sqlSp;

	}

}
