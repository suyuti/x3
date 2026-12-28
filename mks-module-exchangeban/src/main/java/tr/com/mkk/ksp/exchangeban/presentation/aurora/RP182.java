/*
 * Created on 22.Ağu.2005
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.exchangeban.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.report.AbstractReport;

/**
 * @author seren
 *
 *         To change the template for this generated type comment go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
public class RP182 extends AbstractReport {
	public SP generateSQLString(CSBag bagIn) throws Exception {
		SP spOut = new SP();

		StringBuilder strSql = new StringBuilder();

		String whereTest = "";
		if (bagIn.get("IS_TEST_USER").toBoolean()) {
			whereTest += " and m.mbr_id = '" + bagIn.get("MEMBER_TEST").toString() + "'";
		}

		// strSql.append(" SELECT
		// islem_tipi,islem_tarihi,yasak_koyma_tarihi,sicil_no,uye,hesap,ad_soyad_unvan,isin,isin_aciklama,eski_ektanim,yeni_ektanim,alt_hesap,adet
		// from ( ");
		strSql.append(" SELECT   DECODE(eb.BAN_TYPE_OID,'1','Yasaklı','2','Yasaklı','3','Yasaklı','4','Satış Kısıtlı','5','Satış Kısıtlı','8','Yasaklı') islem_tipi, ");
		strSql.append(" TO_CHAR (eb.op_date, 'DD/MM/YYYY') islem_tarihi, ");
		strSql.append(" TO_CHAR (eb.ban_start_date, 'DD/MM/YYYY') yasak_koyma_tarihi, ");
		strSql.append(" inv2.registry_no sicil_no, m.mbr_id uye, aim.mbr_acc_no hesap, ");
		strSql.append(" (inv2.first_name || ' ' || inv2.last_name || inv2.title ");
		strSql.append(" ) ad_soyad_unvan, ");
		strSql.append(" i.isin isin, i.isin_desc isin_aciklama, ");
		strSql.append(" sad.add_def_code eski_ektanim, sad2.add_def_code yeni_ektanim, ");
		strSql.append(" s.sub_acc_code alt_hesap, ebbl.balance adet,eb.objid ");
		strSql.append(" FROM exchange_bans eb, ");
		strSql.append(" isins i, ");
		strSql.append(" isins_mics im, ");
		strSql.append(" mics mic, ");
		strSql.append(" investors inv, ");
		strSql.append(" investors inv2, ");
		strSql.append(" accs_in_mbrs aim, ");
		strSql.append(" members m, ");
		strSql.append(" sec_additional_defs sad, ");
		strSql.append(" sec_additional_defs sad2, ");
		strSql.append(" sub_accounts s, ");
		strSql.append(" exch_ban_balance_logs ebbl, ");
		strSql.append(" account_identities ai ");
		strSql.append(" WHERE eb.record_status = 'A' ");
		strSql.append(" AND ebbl.record_status = 'A' ");
		strSql.append(" AND i.record_status = 'A' ");
		strSql.append(" AND im.record_status = 'A' ");
		strSql.append(" AND mic.record_status = 'A' ");
		strSql.append(" AND inv.record_status = 'A' ");
		strSql.append(" AND inv2.record_status = 'A' ");
		strSql.append(" AND aim.record_status = 'A' ");
		strSql.append(" AND m.record_status = 'A' ");
		strSql.append(" AND sad.record_status = 'A' ");
		strSql.append(" AND sad2.record_status = 'A' ");
		strSql.append(" AND s.record_status = 'A' ");
		strSql.append(" AND ai.record_status = 'A' ");
		strSql.append(" AND ebbl.csd_acc_id_oid = aim.csd_acc_id_oid ");
		strSql.append(" AND aim.csd_acc_id_oid = ai.csd_acc_id_oid ");
		strSql.append(" AND ai.registry_no_oid = inv2.objid ");
		strSql.append(" AND aim.mbr_id_oid = m.objid ");
		strSql.append(" AND ebbl.isin_mic_oid = im.objid ");
		strSql.append(" AND im.isin_oid = i.objid ");
		strSql.append(" AND mic.objid = im.mic_oid ");
		strSql.append(" AND ebbl.old_add_def_code_oid = sad.objid ");
		strSql.append(" AND ebbl.new_add_def_code_oid = sad2.objid ");
		strSql.append(" AND ebbl.sub_acc_code_oid = s.objid ");
		strSql.append(" AND ebbl.exch_ban_oid = eb.objid ");
		strSql.append(" AND eb.REGISTRY_NO_OID = inv.OBJID ");
		if (bagIn.existsBagKey("REG_NO") && !bagIn.get("REG_NO").toString().equals("")) {
			strSql.append(" AND inv.REGISTRY_NO = ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("REG_NO").toString());
		}
		if (bagIn.existsBagKey("ISLEM_TARIHI") && !bagIn.get("ISLEM_TARIHI").toString().equals("")) {
			strSql.append(" AND eb.op_date >= TO_DATE(?, 'YYYYMMDD') ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("ISLEM_TARIHI").toString());
		}

		if (bagIn.existsBagKey("ISLEM_TARIHI2") && !bagIn.get("ISLEM_TARIHI2").toString().equals("")) {
			strSql.append(" AND eb.op_date <= TO_DATE(?, 'YYYYMMDD') ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("ISLEM_TARIHI2").toString());
		}
		if (bagIn.existsBagKey("ISIN") && !bagIn.get("ISIN").toString().equals("")) {
			strSql.append(" AND i.ISIN= ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("ISIN").toString());
		}

		strSql.append(whereTest);

		strSql.append(" ORDER BY eb.objid, eb.op_date, m.mbr_id, aim.mbr_acc_no, i.isin ");

		spOut.put("SQL_STR", strSql.toString());
		return spOut;
	}

}
