package tr.com.mkk.ksp.income.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.report.AbstractReport;

public class RP243_4 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws Exception {

		StringBuilder buffer = new StringBuilder();
		SP sqlSp = new SP();
		int index = 0;

		buffer.append("/* RP243_4 Komisyon Bagisiklik Raporu(Hesap) */ ");
		buffer.append("SELECT  indef.inc_code INC_CODE, " +
				"mbr.mbr_id MBR_ID, aim.mbr_acc_no ACC_NO ");
		buffer.append("FROM incexp_acc incexpacc, members mbr, " +
				"accs_in_mbrs aim, income_defs indef ");
		buffer.append("WHERE incexpacc.record_status = 'A' " +
				"AND mbr.record_status = 'A' " +
				"AND aim.record_status = 'A' " +
				"AND indef.record_status = 'A' ");
		buffer.append("AND incexpacc.inc_code_oid = indef.objid " +
				"AND incexpacc.csd_acc_id_oid = aim.csd_acc_id_oid " +
				"AND aim.mbr_id_oid = mbr.objid ");

		if (bagIn.existsBagKey("MEMBER") && !bagIn.get("MEMBER").toString().equals("")) {
			buffer.append("AND mbr.mbr_id = ? ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("MEMBER").toString());
			index++;
		}
		if (bagIn.existsBagKey("ACC_NO") && !bagIn.get("ACC_NO").toString().equals("")) {
			buffer.append("AND aim.mbr_acc_no = ? ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("ACC_NO").toString());
			index++;
		}
		if (bagIn.existsBagKey("INC_TYPE_OID")
				&& !(bagIn.get("INC_TYPE_OID").toString().equals("") || bagIn.get("INC_TYPE_OID").toString().equals("0"))) {
			buffer.append("AND indef.objid = ? ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("INC_TYPE_OID").toString());
			index++;
		}

		buffer.append("ORDER BY indef.inc_code, mbr.mbr_id, aim.mbr_acc_no ");

		sqlSp.put("SQL_STR", buffer.toString());

		return sqlSp;

	}

}