package tr.com.mkk.ksp.exchangeban.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.report.AbstractReport;

public class RP276 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws CSException, KSPException {

		SP sqlSp = new SP();
		int index = 0;

		StringBuilder strSql = new StringBuilder();

		strSql.append(" SELECT DISTINCT DECODE (inv.foreign_flg, 'D', 'YE', 'R', 'YA') uyruk, ");
		strSql.append(" DECODE (inv.gercek_tuzel,'R', 'G', 'L', 'TÜ', 'T', 'YO', 'O', 'DGR', 'F', 'F' ) kimlik_tipi, ");
		strSql.append(" DECODE (inv.gender, 'W', 'K', 'F', 'K', 'M', 'E') cinsiyet, ");
		strSql.append(
		        " inv.registry_no trd_reg_no, m.mbr_id mbr_id, aim.mbr_acc_no mbr_acc_no,  TRIM ((inv.first_name || ' ' || inv.last_name || ' '   || inv.title ) ) ad_soyad_unvan, inv.father_name baba_adi, inv.mother_name anne_adi , inv.birth_place dogum_yeri, TO_CHAR (inv.birth_date, 'DD/MM/YYYY') dogum_tarihi, inv.LEI swift_kodu, ");
		strSql.append(" DECODE (inv.taxpayer_type, 'U', 'TAM', 'L', 'DAR') mukellef_turu, inv.mernis mernis, inv.tax_no vergi_no, ");
		strSql.append(" c.country_desc ulke, inv.tax_dept vergi_dairesi, ");
		strSql.append(" decode(eb.op_stat,'ON','Yasaklı','Yasaksız') yasaklılık_durumu ,  TO_CHAR (eb.ban_end_date, 'dd/MM/yyyy') yasak_bitis_tarihi, ");
		strSql.append(" DECODE (NVL (acc.joint_acc, ''),  'I', 'TEKIL', 'J', 'MÜSTEREK', '-'  ) mbr_acc_type ");
		strSql.append("  FROM members m,");
		strSql.append("  exchange_bans eb,");
		strSql.append("  accs_in_mbrs aim,");
		strSql.append("  accounts acc,");
		strSql.append("  account_identities aid,");
		strSql.append("  investors inv,");
		strSql.append("  member_classes mt,");
		strSql.append("  countries c");
		strSql.append("  WHERE m.mbr_class_code_oid = mt.objid ");
		strSql.append("AND m.objid = aim.mbr_id_oid");
		strSql.append(" AND acc.objid = aid.csd_acc_id_oid");
		strSql.append(" AND aim.csd_acc_id_oid = aid.csd_acc_id_oid");
		strSql.append(" AND aid.registry_no_oid = inv.objid");
		strSql.append(" AND inv.country_code_oid = c.objid(+)");
		strSql.append(" AND inv.objid = eb.registry_no_oid(+)");
		strSql.append(" AND eb.ban_end_date IS NULL");
		strSql.append(" AND eb.ban_type_oid in ('1','2','3','8')");
		strSql.append(" AND EXISTS (");
		strSql.append(" SELECT 'X'");
		strSql.append(" FROM exchange_bans");
		strSql.append(" WHERE record_status = 'A' and op_stat = 'ON'");
		strSql.append(" AND ban_type_oid in ('1','2','3','8')");
		strSql.append("  AND registry_no_oid IN (");
		strSql.append("SELECT registry_no_oid");
		strSql.append(" FROM account_identities");
		strSql.append("  WHERE csd_acc_id_oid = aid.csd_acc_id_oid");
		strSql.append(" AND record_status = 'A'))");
		strSql.append(" AND m.record_status = 'A'");
		strSql.append("AND aim.record_status = 'A'");
		strSql.append("AND aid.record_status = 'A'");
		strSql.append(" AND c.record_status(+) = 'A'");
		strSql.append(" AND inv.record_status = 'A'");
		strSql.append("AND eb.record_status(+) = 'A'");
		strSql.append("AND acc.record_status = 'A'");
		// strSql.append(" AND acc.joint_acc = 'J'");
		strSql.append(" AND aim.mbr_acc_no BETWEEN NVL ('0', '%') AND NVL ('Z', '%')");
		if (bagIn.existsBagKey("MBR_ID") && !bagIn.get("MBR_ID").toString().equals("")) {
			strSql.append("AND m.MBR_ID LIKE ? ");
			sqlSp.put("PARAMS", index++, "-1", bagIn.get("MBR_ID").toString());
		}

		if (bagIn.existsBagKey("MBR_ACC_NO") && !bagIn.get("MBR_ACC_NO").toString().equals("")) {
			strSql.append("AND aim.MBR_ACC_NO LIKE ? ");
			sqlSp.put("PARAMS", index++, "-1", bagIn.get("MBR_ACC_NO").toString());
		}

		if (bagIn.existsBagKey("MBR_ACC_TYPE") && !bagIn.get("MBR_ACC_TYPE").toString().equals("")) {
			strSql.append("AND acc.joint_acc LIKE ? ");
			sqlSp.put("PARAMS", index++, "-1", bagIn.get("MBR_ACC_TYPE").toString());
		}

		if (bagIn.existsBagKey("FIRST_NAME") && !bagIn.get("FIRST_NAME").toString().equals("")) {
			strSql.append("AND inv.FIRST_NAME LIKE ? ");
			sqlSp.put("PARAMS", index++, "-1", bagIn.get("FIRST_NAME").toString());
		}

		if (bagIn.existsBagKey("LAST_NAME") && !bagIn.get("LAST_NAME").toString().equals("")) {
			strSql.append("AND inv.LAST_NAME LIKE ? ");
			sqlSp.put("PARAMS", index++, "-1", bagIn.get("LAST_NAME").toString());
		}

		if (bagIn.existsBagKey("TITLE") && !bagIn.get("TITLE").toString().equals("")) {
			strSql.append("AND inv.title LIKE ? ");
			sqlSp.put("PARAMS", index++, "-1", bagIn.get("TITLE").toString());
		}

		if (bagIn.existsBagKey("MERNIS") && !bagIn.get("MERNIS").toString().equals("")) {
			strSql.append("AND inv.mernis like ? ");
			sqlSp.put("PARAMS", index++, "-1", bagIn.get("MERNIS").toString());
		}

		if (bagIn.existsBagKey("TRD_REG_NO") && !bagIn.get("TRD_REG_NO").toString().equals("")) {
			strSql.append("AND inv.registry_no like ? ");
			sqlSp.put("PARAMS", index++, "-1", bagIn.get("TRD_REG_NO").toString());
		}

		strSql.append("UNION ALL");
		strSql.append(" SELECT DISTINCT DECODE (inv.foreign_flg, 'D', 'YE', 'R', 'YA') uyruk, ");
		strSql.append(" DECODE (inv.gercek_tuzel,'R', 'G', 'L', 'TÜ', 'T', 'YO', 'O', 'DGR', 'F', 'F' ) kimlik_tipi, ");
		strSql.append(
				" DECODE (inv.gender, 'W', 'K', 'F', 'K', 'M', 'E') cinsiyet, inv.registry_no trd_reg_no, m.mbr_id mbr_id, aim.mbr_acc_no mbr_acc_no,  TRIM ((inv.first_name || ' ' || inv.last_name || ' '   || inv.title ) ) ad_soyad_unvan, inv.father_name baba_adi, inv.mother_name anne_adi , inv.birth_place dogum_yeri, TO_CHAR (inv.birth_date, 'DD/MM/YYYY') dogum_tarihi, inv.LEI swift_kodu, ");
		strSql.append(" DECODE (inv.taxpayer_type, 'U', 'TAM', 'L', 'DAR') mukellef_turu, inv.mernis mernis, inv.tax_no vergi_no, ");
		strSql.append(
		        " c.country_desc ulke, inv.tax_dept vergi_dairesi, decode(eb.op_stat,'ON','Yasaklı','Yasaksız') yasaklılık_durumu ,  TO_CHAR (eb.ban_end_date, 'dd/MM/yyyy') yasak_bitis_tarihi, ");
		strSql.append(" DECODE (NVL (acc.joint_acc, ''),  'I', 'TEKIL', 'J', 'MÜSTEREK', '-'  ) mbr_acc_type ");
		strSql.append(" FROM members m,");
		strSql.append("exchange_bans eb,");
		strSql.append("accs_in_mbrs aim,");
		strSql.append("accounts acc,");
		strSql.append(" account_identities aid,");
		strSql.append("investors inv,");
		strSql.append("member_classes mt,");
		strSql.append("countries c ");
		strSql.append("WHERE m.mbr_class_code_oid = mt.objid");
		strSql.append(" AND m.objid = aim.mbr_id_oid");
		strSql.append(" AND eb.ban_type_oid in ('1','2','3','8')");
		strSql.append("  AND acc.objid = aid.csd_acc_id_oid ");
		strSql.append("AND aim.csd_acc_id_oid = aid.csd_acc_id_oid ");
		strSql.append("AND aid.registry_no_oid = inv.objid");
		strSql.append(" AND inv.country_code_oid = c.objid(+) ");
		strSql.append("AND inv.objid = eb.registry_no_oid(+) ");
		strSql.append("AND eb.ban_end_date =");
		strSql.append(" (SELECT MAX (ban_end_date)");
		strSql.append(" FROM exchange_bans");
		strSql.append(" WHERE registry_no_oid = inv.objid");
		strSql.append(" AND record_status = 'A'");
		strSql.append(" AND ban_type_oid in ('1','2','3','8')");
		strSql.append(" AND registry_no_oid NOT IN (");
		strSql.append("  SELECT registry_no_oid");
		strSql.append("   FROM exchange_bans ");
		strSql.append("  WHERE registry_no_oid = inv.objid");
		strSql.append(" AND ban_end_date IS NULL");
		strSql.append(" AND ban_type_oid in ('1','2','3','8')");
		strSql.append(" AND ROWNUM < 2))");
		strSql.append(" AND EXISTS (");
		strSql.append(" SELECT 'X'");
		strSql.append("  FROM exchange_bans");
		strSql.append(" WHERE record_status = 'A' and op_stat = 'ON' ");
		strSql.append(" AND ban_type_oid in ('1','2','3','8')");
		strSql.append("  AND registry_no_oid IN (");
		strSql.append("SELECT registry_no_oid");
		strSql.append("   FROM account_identities");
		strSql.append(" WHERE csd_acc_id_oid = aid.csd_acc_id_oid");
		strSql.append(" AND record_status = 'A'))");
		strSql.append(" AND m.record_status = 'A'");
		strSql.append("AND aim.record_status = 'A'");
		strSql.append("AND aid.record_status = 'A'");
		strSql.append("AND c.record_status(+) = 'A'");
		strSql.append("AND inv.record_status = 'A'");
		strSql.append("AND eb.record_status(+) = 'A'");
		strSql.append("AND acc.record_status = 'A'");
		// strSql.append("AND acc.joint_acc = 'J'");
		strSql.append("AND aim.mbr_acc_no BETWEEN NVL ('0', '%') AND NVL ('Z', '%')");

		if (bagIn.existsBagKey("MBR_ID") && !bagIn.get("MBR_ID").toString().equals("")) {
			strSql.append("AND m.MBR_ID LIKE ? ");
			sqlSp.put("PARAMS", index++, "-1", bagIn.get("MBR_ID").toString());
		}

		if (bagIn.existsBagKey("MBR_ACC_NO") && !bagIn.get("MBR_ACC_NO").toString().equals("")) {
			strSql.append("AND aim.MBR_ACC_NO LIKE ? ");
			sqlSp.put("PARAMS", index++, "-1", bagIn.get("MBR_ACC_NO").toString());
		}

		if (bagIn.existsBagKey("MBR_ACC_TYPE") && !bagIn.get("MBR_ACC_TYPE").toString().equals("")) {
			strSql.append("AND acc.joint_acc LIKE ? ");
			sqlSp.put("PARAMS", index++, "-1", bagIn.get("MBR_ACC_TYPE").toString());
		}

		if (bagIn.existsBagKey("FIRST_NAME") && !bagIn.get("FIRST_NAME").toString().equals("")) {
			strSql.append("AND inv.FIRST_NAME LIKE ? ");
			sqlSp.put("PARAMS", index++, "-1", bagIn.get("FIRST_NAME").toString());
		}

		if (bagIn.existsBagKey("LAST_NAME") && !bagIn.get("LAST_NAME").toString().equals("")) {
			strSql.append("AND inv.LAST_NAME LIKE ? ");
			sqlSp.put("PARAMS", index++, "-1", bagIn.get("LAST_NAME").toString());
		}

		if (bagIn.existsBagKey("TITLE") && !bagIn.get("TITLE").toString().equals("")) {
			strSql.append("AND inv.title LIKE ? ");
			sqlSp.put("PARAMS", index++, "-1", bagIn.get("TITLE").toString());
		}

		if (bagIn.existsBagKey("MERNIS") && !bagIn.get("MERNIS").toString().equals("")) {
			strSql.append("AND inv.mernis like ? ");
			sqlSp.put("PARAMS", index++, "-1", bagIn.get("MERNIS").toString());
		}

		if (bagIn.existsBagKey("TRD_REG_NO") && !bagIn.get("TRD_REG_NO").toString().equals("")) {
			strSql.append("AND inv.registry_no like ? ");
			sqlSp.put("PARAMS", index++, "-1", bagIn.get("TRD_REG_NO").toString());
		}

		sqlSp.put("SQL_STR", strSql.toString());
		return sqlSp;
	}
}