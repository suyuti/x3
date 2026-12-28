package tr.com.mkk.ksp.income.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.report.AbstractReport;

public class RP243_3 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws Exception {

		StringBuilder buffer = new StringBuilder();
		SP sqlSp = new SP();
		int index = 0;

		buffer.append("/* RP243_3 Komisyon Bagisiklik Raporu(Hesap Sinifi) */ ");
		buffer.append("SELECT  indef.inc_code INC_CODE, " +
				"accclass.ACC_CLASS||'-'||accclass.acc_class_desc ACC_CLASS ");
		buffer.append("FROM incexp_accclass incexpaccclass, " +
				"account_classes accclass, income_defs indef ");
		buffer.append("WHERE incexpaccclass.record_status = 'A' " +
				"AND accclass.record_status = 'A' " +
				"AND indef.record_status = 'A' ");
		buffer.append("AND incexpaccclass.inc_def_oid = indef.objid " +
				"AND incexpaccclass.acc_class_oid = accclass.objid ");

		if (bagIn.existsBagKey("ACC_CLASS") && !bagIn.get("ACC_CLASS").toString().equals("")) {
			buffer.append("AND accclass.acc_class = ? ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("ACC_CLASS").toString());
			index++;
		}
		if (bagIn.existsBagKey("INC_TYPE_OID")
				&& !(bagIn.get("INC_TYPE_OID").toString().equals("") || bagIn.get("INC_TYPE_OID").toString().equals("0"))) {
			buffer.append("AND indef.objid = ? ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("INC_TYPE_OID").toString());
			index++;
		}

		buffer.append("ORDER BY indef.inc_code, ACC_CLASS ");

		sqlSp.put("SQL_STR", buffer.toString());

		return sqlSp;

	}

}