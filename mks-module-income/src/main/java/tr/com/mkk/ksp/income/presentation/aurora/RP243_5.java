package tr.com.mkk.ksp.income.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.report.AbstractReport;

public class RP243_5 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws Exception {

		StringBuilder buffer = new StringBuilder();
		SP sqlSp = new SP();
		int index = 0;

		buffer.append("/* RP243_5 Komisyon Bagisiklik Raporu(Sicil) */ ");
		buffer.append("SELECT indef.inc_code INC_CODE, " +
				"inv.registry_no SICIL_NO, " +
				"inv.first_name AD, " +
				"inv.last_name SOYAD, " +
				"inv.title UNVAN, " +
				"to_char(trunc(incexp.entry_date),'DD/MM/YYYY') BASLANGIC_TARIHI, " +
				"to_char(trunc(incexp.cancel_date),'DD/MM/YYYY') BITIS_TARIHI ");
		buffer.append("FROM INCEXP_INV incexp, INVESTORS inv, income_defs indef");
		buffer.append(" WHERE incexp.registry_no_oid = inv.objid " +
				"AND incexp.inc_code_oid = indef.objid " +
				"AND incexp.record_status = 'A' " +
				"AND indef.record_status = 'A' ");

		if (bagIn.existsBagKey("SICIL_NO") && !bagIn.get("SICIL_NO").toString().equals("")) {
			buffer.append("AND inv.registry_no = ? ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("SICIL_NO").toString());
			index++;
		}

		// if (bagIn.existsBagKey("INC_TYPE_OID") && !bagIn.get("INC_TYPE_OID").toString().equals("0")) {
		if (bagIn.existsBagKey("INC_TYPE_OID")
				&& !(bagIn.get("INC_TYPE_OID").toString().equals("") || bagIn.get("INC_TYPE_OID").toString().equals("0"))) {
			buffer.append("AND incexp.inc_code_oid = ? ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("INC_TYPE_OID").toString());
			index++;
		}

		if (!bagIn.get("BASLANGIC_TARIHI").toString().equals("") && !bagIn.get("BITIS_TARIHI").toString().equals("")) {
			buffer.append(" AND incexp.entry_date BETWEEN TO_DATE( ? ,'YYYYMMDD') AND TO_DATE( ? ,'YYYYMMDD') ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("BASLANGIC_TARIHI").toString());
			index++;
			sqlSp.put("PARAMS", index, "-1", bagIn.get("BITIS_TARIHI").toString());
			index++;
		}

		buffer.append("ORDER BY indef.inc_code, inv.registry_no ");

		sqlSp.put("SQL_STR", buffer.toString());

		return sqlSp;

	}

}
