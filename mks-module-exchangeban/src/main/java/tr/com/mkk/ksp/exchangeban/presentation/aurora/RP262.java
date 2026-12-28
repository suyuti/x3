package tr.com.mkk.ksp.exchangeban.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.report.AbstractReport;

public class RP262 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws Exception {
		SP spOut = new SP();

		String mbrId = bagIn.get("MBR_ID").toString();
		String regNo = bagIn.get("REGISTRY_NO").toString();
		String banRefNo = bagIn.get("BAN_REF_NO").toString(); // a.k.a
																// add_def_ref_no
		String balanceStat = bagIn.get("BALANCE_STAT").toString();
		boolean hasMbrId = false;
		boolean hasBanRefNo = false;

		StringBuilder strSql = new StringBuilder();

		strSql.append(" SELECT DISTINCT * FROM (");
		strSql.append(" SELECT  inv.registry_no registry_no, eb.mernis mernis, eb.first_name first_name, eb.last_name last_name, ");
		strSql.append(" eb.title title, eb.father_name father_name, eb.mother_name mother_name, ");
		strSql.append(" TO_CHAR (eb.birth_date, 'DD/MM/YYYY') birth_date, ");
		strSql.append(" eb.cmb_ban_adj_no spk_ban_no, isin.isin isin, ");
		strSql.append(" TO_CHAR (eb.ban_start_date, 'DD/MM/YYYY') ban_start_date, ");
		strSql.append(" TO_CHAR (eb.ban_end_date, 'DD/MM/YYYY') ban_end_date, ");
		strSql.append(" ebado.add_def_ref_no add_def_ref_no, ");
		strSql.append(" CASE ");
		strSql.append(" WHEN (NVL (banned_balance.balance, 0) > 0) ");
		strSql.append(" THEN 'VAR' ");
		strSql.append(" ELSE 'YOK' ");
		strSql.append(" END balance_stat, ");
		strSql.append(" eb_type.ban_desc ban_desc ");
		strSql.append(" FROM exch_banned_secadddefs ebado, ");
		strSql.append(" exchange_ban_types eb_type, ");
		strSql.append(" exchange_bans eb, ");
		strSql.append(" investors inv, ");
		strSql.append(" isins isin, ");
		strSql.append(" isins_mics isin_mic, ");
		strSql.append(" mics mic, ");
		strSql.append(" (SELECT   SUM (balance) balance,  banned_add_def.add_def_ref_no  ");
		strSql.append(" FROM balances bal,(SELECT sec_add_def.objid, ebad.add_def_ref_no ");
		strSql.append(" FROM sec_additional_defs sec_add_def, exch_banned_secadddefs ebad ");
		strSql.append(" WHERE ebad.record_status = 'A' ");
		strSql.append(" AND sec_add_def.record_status = 'A' ");
		strSql.append(" AND sec_add_def.ban_ref_no = ebad.add_def_ref_no ");
		if (null != banRefNo && !"".equals(banRefNo)) {
			hasBanRefNo = true;
			strSql.append(" AND ebad.add_def_ref_no = ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", banRefNo);
		}
		strSql.append(" ) banned_add_def ");
		if (null != mbrId && !"".equals(mbrId)) {
			hasMbrId = true;
			strSql.append(" ,accs_in_mbrs accmbr ,members mem ");
		}
		strSql.append(" WHERE bal.add_def_code_oid = banned_add_def.objid ");
		strSql.append(" AND bal.IS_LAST = 'E' ");
		if (hasMbrId) {
			strSql.append(" AND bal.CSD_ACC_ID_OID = accmbr.CSD_ACC_ID_OID ");
			strSql.append(" AND accmbr.MBR_ID_OID = mem.OBJID ");
			strSql.append(" AND accmbr.record_status = 'A' ");
			strSql.append(" AND mem.RECORD_STATUS = 'A' ");
			strSql.append(" AND mem.MBR_ID = ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", mbrId);
		}
		strSql.append(" GROUP BY banned_add_def.add_def_ref_no) banned_balance ");
		strSql.append(" WHERE ebado.record_status = 'A' ");
		strSql.append(" AND eb.record_status = 'A' ");
		strSql.append(" AND inv.record_status(+) = 'A' ");
		strSql.append(" AND eb.objid = ebado.related_exch_ban_oid(+) ");
		strSql.append(" AND eb.registry_no_oid = inv.objid(+) ");
		strSql.append(" AND eb.isin_mic_oid = isin_mic.objid(+) ");
		strSql.append(" AND isin_mic.isin_oid = isin.objid(+) ");
		strSql.append(" AND isin_mic.mic_oid = mic.objid(+) ");
		strSql.append(" AND banned_balance.add_def_ref_no(+)= ebado.add_def_ref_no ");
		strSql.append(" AND eb.OP_STAT NOT IN ('GR','IP') ");
		strSql.append(" AND eb_type.record_status = 'A' ");
		strSql.append(" AND eb_type.objid = eb.ban_type_oid ");
		if (null != regNo && !"".equals(regNo)) {
			strSql.append(" AND inv.registry_no = ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", regNo);
		}
		if (hasBanRefNo) {
			strSql.append(" AND ebado.add_def_ref_no = ?   ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", banRefNo);
		}
		strSql.append(" ) innerq ");
		if (null != balanceStat && !"".equals(balanceStat)) {
			strSql.append(" where innerq.balance_stat = ?");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", balanceStat);
		}
		spOut.put("SQL_STR", strSql.toString());
		return spOut;
	}

}