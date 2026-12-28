/*
 * Created on 07.Tem.2005
 *
 * To change the template for this generated file go to
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.rightusing.presentation.aurora;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.common.base.SP;

/**
 * @author cparlak
 *
 */
public class RP293 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws CSException {
		SP spOut = new SP();

		String donusumDateStart = bagIn.get("DONUSUM_DATE1").toString();
		String donusumDateEnd = bagIn.get("DONUSUM_DATE2").toString();
		String mbrId = bagIn.get("MBR_ID").toString();
		String accNoStart = bagIn.get("ACC_NO1").toString();
		String accNoEnd = bagIn.get("ACC_NO2").toString();
		String subAccStart = bagIn.get("SUB_ACC1").toString();
		String subAccEnd = bagIn.get("SUB_ACC2").toString();
		String isinStart = bagIn.get("ISIN1").toString();
		String isinEnd = bagIn.get("ISIN2").toString();
		String oldAddDefStart = bagIn.get("OLD_ADD_DEF1").toString();
		String oldAddDefEnd = bagIn.get("OLD_ADD_DEF2").toString();
		String newAddDefStart = bagIn.get("NEW_ADD_DEF1").toString();
		String newAddDefEnd = bagIn.get("NEW_ADD_DEF2").toString();
		String opType = bagIn.get("ISLEM").toString();

		StringBuilder strSql = new StringBuilder();

		strSql.append("/* RP293 Halka Açık Pay Temettüsü Erken Tahsil Dönüşüm Raporu */ " +
				"SELECT TO_CHAR (edp.op_date, 'DD/MM/YYYY') donusum_tarihi, mem.mbr_id uye," +
				"aim.mbr_acc_no hesap_no, sa.sub_acc_code alt_hesap, i.isin isin," +
				"sadold.add_def_code eski_ek_tanim, sadnew.add_def_code yeni_ek_tanim," +
				"edp.amount adet, DECODE (edp.op_type, 'PI', 'ÇIKIŞ', 'DE', 'GİRİŞ', 'DC', 'İPTAL', '') islem," +
				"'' rehne_gonderen_uye, '' rehne_gonderen_hesap " +
				"FROM sec_ru_early_dividend_payments edp," +
				"members mem," +
				"accs_in_mbrs aim," +
				"sub_accounts sa," +
				"isins i," +
				"isins_mics im," +
				"sec_additional_defs sadold," +
				"sec_additional_defs sadnew " +
				"WHERE edp.record_status = 'A' " +
				"AND mem.record_status = 'A' " +
				"AND aim.record_status = 'A' " +
				"AND sa.record_status = 'A' " +
				"AND sadold.record_status = 'A' " +
				"AND sadnew.record_status = 'A' " +
				"AND i.record_status = 'A' " +
				"AND im.record_status = 'A' " +
				"AND edp.mbr_id_oid = mem.objid " +
				"AND edp.csd_acc_id_oid = aim.csd_acc_id_oid " +
				"AND mem.objid = aim.mbr_id_oid " +
				"AND edp.sub_acc_oid = sa.objid " +
				"AND edp.old_add_def_oid = sadold.objid " +
				"AND edp.new_add_def_oid = sadnew.objid " +
				"AND edp.isin_mic_oid = im.objid " +
				"AND im.isin_oid = i.objid " +
				"AND edp.pl_list_oid is null " +
				"AND edp.op_stat = 'ON' ");

		if (!StringUtils.isEmpty(opType) && !"ALL".equals(opType)) {
			strSql.append(" AND edp.op_type = ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", opType);
		}

		if (!StringUtils.isEmpty(donusumDateStart)) {
			strSql.append(" AND edp.op_date >= to_date(?, 'YYYYMMDD')  ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", donusumDateStart);
		}

		if (!StringUtils.isEmpty(donusumDateEnd)) {
			strSql.append(" AND edp.op_date <= to_date(?, 'YYYYMMDD')  ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", donusumDateEnd);
		}

		if (!StringUtils.isEmpty(mbrId)) {
			strSql.append(" AND (mem.mbr_id = ?) ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", mbrId);
		}

		if (!StringUtils.isEmpty(accNoStart)) {
			strSql.append(" AND aim.mbr_acc_no >= ?");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", accNoStart);
		}

		if (!StringUtils.isEmpty(accNoEnd)) {
			strSql.append(" AND aim.mbr_acc_no <= ?");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", accNoEnd);
		}

		if (!StringUtils.isEmpty(subAccStart)) {
			strSql.append(" AND sa.sub_acc_code >= ?");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", subAccStart);
		}

		if (!StringUtils.isEmpty(subAccEnd)) {
			strSql.append(" AND sa.sub_acc_code <= ?");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", subAccEnd);
		}

		if (!StringUtils.isEmpty(isinStart)) {
			strSql.append(" AND i.isin >= ?");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", isinStart);
		}

		if (!StringUtils.isEmpty(isinEnd)) {
			strSql.append(" AND i.isin <= ?");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", isinEnd);
		}

		if (!StringUtils.isEmpty(oldAddDefStart)) {
			strSql.append(" AND sadold.add_def_code >= ?");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", oldAddDefStart);
		}

		if (!StringUtils.isEmpty(oldAddDefEnd)) {
			strSql.append(" AND sadold.add_def_code <= ?");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", oldAddDefEnd);
		}

		if (!StringUtils.isEmpty(newAddDefStart)) {
			strSql.append(" AND sadnew.add_def_code >= ?");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", newAddDefStart);
		}

		if (!StringUtils.isEmpty(newAddDefEnd)) {
			strSql.append(" AND sadnew.add_def_code <= ?");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", newAddDefEnd);
		}

		strSql.append(" UNION ALL " +
				"SELECT TO_CHAR (edp.op_date, 'DD/MM/YYYY') donusum_tarihi, mem.mbr_id uye," +
				"aim.mbr_acc_no hesap_no, sa.sub_acc_code alt_hesap, i.isin isin," +
				"sadold.add_def_code eski_ek_tanim, sadnew.add_def_code yeni_ek_tanim," +
				"edp.amount adet, DECODE (edp.op_type, 'PI', 'ÇIKIŞ', 'DE', 'GİRİŞ', 'CE', 'İPTAL', '') islem," +
				"memrhn.mbr_id rehne_gonderen_uye, aimrhn.mbr_acc_no rehne_gonderen_hesap " +
				"FROM sec_ru_early_dividend_payments edp," +
				"pl_list pl," +
				"members mem," +
				"accs_in_mbrs aim," +
				"sub_accounts sa," +
				"isins i," +
				"isins_mics im," +
				"sec_additional_defs sadold," +
				"sec_additional_defs sadnew," +
				"members memrhn," +
				"accs_in_mbrs aimrhn " +
				"WHERE edp.record_status = 'A' " +
				"AND pl.record_status = 'A' " +
				"AND mem.record_status = 'A' " +
				"AND aim.record_status = 'A' " +
				"AND sa.record_status = 'A' " +
				"AND sadold.record_status = 'A' " +
				"AND sadnew.record_status = 'A' " +
				"AND i.record_status = 'A' " +
				"AND im.record_status = 'A' " +
				"AND memrhn.record_status = 'A' " +
				"AND aimrhn.record_status = 'A' " +
				"AND edp.pl_list_oid = pl.objid " +
				"AND edp.mbr_id_oid = mem.objid " +
				"AND edp.csd_acc_id_oid = aim.csd_acc_id_oid " +
				"AND mem.objid = aim.mbr_id_oid " +
				"AND edp.sub_acc_oid = sa.objid " +
				"AND edp.old_add_def_oid = sadold.objid " +
				"AND edp.new_add_def_oid = sadnew.objid " +
				"AND edp.isin_mic_oid = im.objid " +
				"AND im.isin_oid = i.objid " +
				"AND pl.sdr_mbr_id_oid = memrhn.objid " +
				"AND pl.sdr_acc_id_oid = aimrhn.csd_acc_id_oid " +
				"AND aimrhn.mbr_id_oid = memrhn.objid " +
				"AND edp.pl_list_oid is not null " +
				"AND edp.op_stat = 'ON' ");

		if (!StringUtils.isEmpty(opType) && !"ALL".equals(opType)) {
			strSql.append(" AND edp.op_type = ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", opType);
		}

		if (!StringUtils.isEmpty(donusumDateStart)) {
			strSql.append(" AND edp.op_date >= to_date(?, 'YYYYMMDD')  ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", donusumDateStart);
		}

		if (!StringUtils.isEmpty(donusumDateEnd)) {
			strSql.append(" AND edp.op_date <= to_date(?, 'YYYYMMDD')  ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", donusumDateEnd);
		}

		if (!StringUtils.isEmpty(mbrId)) {
			strSql.append(" AND (mem.mbr_id = ?) ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", mbrId);
		}

		if (!StringUtils.isEmpty(accNoStart)) {
			strSql.append(" AND aim.mbr_acc_no >= ?");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", accNoStart);
		}

		if (!StringUtils.isEmpty(accNoEnd)) {
			strSql.append(" AND aim.mbr_acc_no <= ?");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", accNoEnd);
		}

		if (!StringUtils.isEmpty(subAccStart)) {
			strSql.append(" AND sa.sub_acc_code >= ?");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", subAccStart);
		}

		if (!StringUtils.isEmpty(subAccEnd)) {
			strSql.append(" AND sa.sub_acc_code <= ?");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", subAccEnd);
		}

		if (!StringUtils.isEmpty(isinStart)) {
			strSql.append(" AND i.isin >= ?");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", isinStart);
		}

		if (!StringUtils.isEmpty(isinEnd)) {
			strSql.append(" AND i.isin <= ?");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", isinEnd);
		}

		if (!StringUtils.isEmpty(oldAddDefStart)) {
			strSql.append(" AND sadold.add_def_code >= ?");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", oldAddDefStart);
		}

		if (!StringUtils.isEmpty(oldAddDefEnd)) {
			strSql.append(" AND sadold.add_def_code <= ?");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", oldAddDefEnd);
		}

		if (!StringUtils.isEmpty(newAddDefStart)) {
			strSql.append(" AND sadnew.add_def_code >= ?");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", newAddDefStart);
		}

		if (!StringUtils.isEmpty(newAddDefEnd)) {
			strSql.append(" AND sadnew.add_def_code <= ?");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", newAddDefEnd);
		}

		spOut.put("SQL_STR", strSql.toString());
		return spOut;
	}
}
