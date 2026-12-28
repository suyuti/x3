/*
 * Created on 30.07.2008
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.collateral.presentation.aurora;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeFormat;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.common.base.SP;

/**
 * @author aaytar
 *
 *         To change the template for this generated type comment go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
public class RP312 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws Exception {

		SP sqlSp = new SP();
		int index = 0;
		StringBuilder sqlStr = new StringBuilder();

		String RHNA_uye = bagIn.get("RHNA_UYE").toString();
		String RHNV_uye = bagIn.get("RHNV_UYE").toString();
		String RHNA_hesap = bagIn.get("RHNA_HESAP").toString();
		String RHNV_hesap = bagIn.get("RHNV_HESAP").toString();
		String mic = bagIn.get("MIC").toString();
		String ekTanim = bagIn.get("EK_TANIM").toString();
		String isin = bagIn.get("ISIN").toString();

		sqlStr.append(" SELECT  to_char(bakiye_tarihi,'dd/MM/yyyy') bakiye_tarihi , gonderen_uye, gonderen_hesap, alan_uye, alan_hesap, ");
		sqlStr.append(" DECODE (rt_nedeni, "+ RP037.PL_REASON_VALUES +" ) rt_nedeni, ");
		sqlStr.append(" rt_referansi, mic, isin, ek_tanim, SUM (rhna_bakiye) rhna_bakiye, ");
		sqlStr.append(" SUM (rhnv_bakiye) rhnv_bakiye, alt_art_flag ALT_ART_REHIN_BILGISI,   SUM (haciz) hc_bakiye, ");
		sqlStr.append(" SUM (bakiye) toplam_rehinli_bakiye ");
		sqlStr.append("    FROM ( ");

		sqlStr.append("          SELECT to_date(?,'YYYYMMDD') bakiye_tarihi, m2.mbr_id gonderen_uye, accs2.mbr_acc_no gonderen_hesap, ");
		sqlStr.append("                 m1.mbr_id alan_uye, accs1.mbr_acc_no alan_hesap, mic.mic mic, ");
		sqlStr.append("                 i.isin isin, pl.pl_reason rt_nedeni, ");
		sqlStr.append("                 pl.pl_contractno rt_referansi, sad.add_def_code ek_tanim, ");
		sqlStr.append("                 0 haciz, pb.pl_balance rhnv_bakiye,pb.alt_art_flag alt_art_flag, 0 rhna_bakiye, ");
		sqlStr.append("                 pb.pl_balance bakiye ");
		sqlStr.append("            FROM pl_balance pb, ");
		sqlStr.append("                 pl_list pl, ");
		sqlStr.append("                 members m1, ");
		sqlStr.append("                 members m2, ");
		sqlStr.append("                 isins_mics im, ");
		sqlStr.append("                 isins i, ");
		sqlStr.append("                 mics mic, ");
		sqlStr.append("                 accs_in_mbrs accs1, ");
		sqlStr.append("                 sec_additional_defs sad, ");
		sqlStr.append("                 accs_in_mbrs accs2 ");
		sqlStr.append("           WHERE pb.record_status = 'A' ");
		sqlStr.append("             AND pl.record_status = 'A' ");
		sqlStr.append("             AND im.record_status = 'A' ");
		sqlStr.append("             AND i.record_status = 'A' ");
		sqlStr.append("             AND mic.record_status = 'A' ");
		sqlStr.append("             AND sad.record_status = 'A' ");
		sqlStr.append("             AND m1.record_status = 'A' ");
		sqlStr.append("             AND m2.record_status = 'A' ");
		sqlStr.append("             AND accs1.record_status = 'A' ");
		sqlStr.append("             AND accs2.record_status = 'A' ");
		sqlStr.append("             AND pb.pl_oid = pl.objid ");
		sqlStr.append("             AND pb.isin_mic_oid = im.objid ");
		sqlStr.append("             AND im.isin_oid = i.objid ");
		sqlStr.append("             AND im.mic_oid = mic.objid ");
		sqlStr.append("             AND m1.objid = pl.rcv_mbr_id_oid ");
		sqlStr.append("             AND m2.objid = pl.sdr_mbr_id_oid ");
		sqlStr.append("              AND accs1.csd_acc_id_oid = pl.pl_rcv_acc_id_oid ");
		sqlStr.append("             AND accs2.csd_acc_id_oid = pl.sdr_acc_id_oid ");
		sqlStr.append("             AND sad.objid = pb.add_def_code_oid ");
		sqlStr.append("             AND pb.pl_balance > 0 ");
		sqlStr.append("             AND pl.rcv_subacc_no_oid = 'RHNV' ");

		sqlSp.put("PARAMS", index++, "-1", new MKKDateTime(true).toFormatedString(MKKDateTimeFormat.MKKDate));

		if (!StringUtils.equals(RHNA_uye, "")) {
			sqlStr.append("AND m1.mbr_id = ? ");
			sqlSp.put("PARAMS", index, "-1", RHNA_uye);
			index++;
		}
		if (!StringUtils.equals(RHNV_uye, "")) {
			sqlStr.append("AND m2.mbr_id = ? ");
			sqlSp.put("PARAMS", index, "-1", RHNV_uye);
			index++;
		}
		if (!StringUtils.equals(RHNA_hesap, "")) {
			sqlStr.append("AND accs1.mbr_acc_no = ? ");
			sqlSp.put("PARAMS", index, "-1", RHNA_hesap);
			index++;
		}
		if (!StringUtils.equals(RHNV_hesap, "")) {
			sqlStr.append("AND accs2.mbr_acc_no = ? ");
			sqlSp.put("PARAMS", index, "-1", RHNV_hesap);
			index++;
		}
		if (!StringUtils.equals(mic, "")) {
			sqlStr.append(" AND mic.mic = ? ");
			sqlSp.put("PARAMS", index, "-1", mic);
			index++;
		}
		if (!StringUtils.equals(ekTanim, "")) {
			sqlStr.append(" AND sad.add_def_code = ? ");
			sqlSp.put("PARAMS", index, "-1", ekTanim);
			index++;
		}
		if (!StringUtils.equals(isin, "")) {
			sqlStr.append(" AND i.isin = ? ");
			sqlSp.put("PARAMS", index, "-1", isin);
			index++;
		}

		sqlStr.append("          UNION ALL ");
		sqlStr.append("          SELECT to_date(?,'YYYYMMDD') bakiye_tarihi, m2.mbr_id gonderen_uye, accs2.mbr_acc_no gonderen_hesap, ");
		sqlStr.append("                 m1.mbr_id alan_uye, accs1.mbr_acc_no alan_hesap, mic.mic mic, ");
		sqlStr.append("                 i.isin isin, pl.pl_reason rt_nedeni, ");
		sqlStr.append("                 pl.pl_contractno rt_referansi, sad.add_def_code ek_tanim, ");
		sqlStr.append("                 0 haciz, 0 rhnv_bakiye,pb.alt_art_flag alt_art_flag, pb.pl_balance rhna_bakiye, ");
		sqlStr.append("                 pb.pl_balance bakiye ");
		sqlStr.append("            FROM pl_balance pb, ");
		sqlStr.append("                 pl_list pl, ");
		sqlStr.append("                 members m1, ");
		sqlStr.append("                 members m2, ");
		sqlStr.append("                 isins_mics im, ");
		sqlStr.append("                 isins i, ");
		sqlStr.append("                 mics mic, ");
		sqlStr.append("                 accs_in_mbrs accs1, ");
		sqlStr.append("                 sec_additional_defs sad, ");
		sqlStr.append("                 accs_in_mbrs accs2 ");
		sqlStr.append("           WHERE pb.record_status = 'A' ");
		sqlStr.append("             AND pl.record_status = 'A' ");
		sqlStr.append("             AND im.record_status = 'A' ");
		sqlStr.append("             AND i.record_status = 'A' ");
		sqlStr.append("             AND mic.record_status = 'A' ");
		sqlStr.append("             AND sad.record_status = 'A' ");
		sqlStr.append("             AND m1.record_status = 'A' ");
		sqlStr.append("             AND m2.record_status = 'A' ");
		sqlStr.append("             AND accs1.record_status = 'A' ");
		sqlStr.append("             AND accs2.record_status = 'A' ");
		sqlStr.append("             AND pb.pl_oid = pl.objid ");
		sqlStr.append("             AND pb.isin_mic_oid = im.objid ");
		sqlStr.append("             AND im.isin_oid = i.objid ");
		sqlStr.append("             AND im.mic_oid = mic.objid ");
		sqlStr.append("             AND m1.objid = pl.rcv_mbr_id_oid ");
		sqlStr.append("             AND m2.objid = pl.sdr_mbr_id_oid ");
		sqlStr.append("              AND accs1.csd_acc_id_oid = pl.pl_rcv_acc_id_oid ");
		sqlStr.append("             AND accs2.csd_acc_id_oid = pl.sdr_acc_id_oid ");
		sqlStr.append("             AND sad.objid = pb.add_def_code_oid ");
		sqlStr.append("             AND pb.pl_balance > 0 ");
		sqlStr.append("             AND pl.rcv_subacc_no_oid = 'RHNA' ");

		sqlSp.put("PARAMS", index++, "-1", new MKKDateTime(true).toFormatedString(MKKDateTimeFormat.MKKDate));

		if (!StringUtils.equals(RHNA_uye, "")) {
			sqlStr.append("AND m1.mbr_id = ? ");
			sqlSp.put("PARAMS", index, "-1", RHNA_uye);
			index++;
		}
		if (!StringUtils.equals(RHNV_uye, "")) {
			sqlStr.append("AND m2.mbr_id = ? ");
			sqlSp.put("PARAMS", index, "-1", RHNV_uye);
			index++;
		}
		if (!StringUtils.equals(RHNA_hesap, "")) {
			sqlStr.append("AND accs1.mbr_acc_no = ? ");
			sqlSp.put("PARAMS", index, "-1", RHNA_hesap);
			index++;
		}
		if (!StringUtils.equals(RHNV_hesap, "")) {
			sqlStr.append("AND accs2.mbr_acc_no = ? ");
			sqlSp.put("PARAMS", index, "-1", RHNV_hesap);
			index++;
		}
		if (!StringUtils.equals(mic, "")) {
			sqlStr.append(" AND mic.mic = ? ");
			sqlSp.put("PARAMS", index, "-1", mic);
			index++;
		}
		if (!StringUtils.equals(ekTanim, "")) {
			sqlStr.append(" AND sad.add_def_code = ? ");
			sqlSp.put("PARAMS", index, "-1", ekTanim);
			index++;
		}
		if (!StringUtils.equals(isin, "")) {
			sqlStr.append(" AND i.isin = ? ");
			sqlSp.put("PARAMS", index, "-1", isin);
			index++;
		}

		sqlStr.append("          UNION ALL ");
		sqlStr.append("          SELECT to_date(?, 'YYYYMMDD') bakiye_tarihi, m2.mbr_id gonderen_uye, accs2.mbr_acc_no gonderen_hesap, ");
		sqlStr.append("                 m1.mbr_id alan_uye, accs1.mbr_acc_no alan_hesap, mic.mic mic, ");
		sqlStr.append("                 i.isin isin, pl.pl_reason rt_nedeni, ");
		sqlStr.append("                 pl.pl_contractno rt_referansi, sad.add_def_code ek_tanim, ");
		sqlStr.append("                 db.amount haciz, 0 rhnv_bakiye,pb.alt_art_flag alt_art_flag, 0 rhna_bakiye, ");
		sqlStr.append("                 db.amount bakiye ");
		sqlStr.append("            FROM dist_balances db, ");
		sqlStr.append("                 dist_lists dl, ");
		sqlStr.append("                 pl_list pl, ");
		sqlStr.append(" 	            pl_balance pb, ");
		sqlStr.append("                 members m1, ");
		sqlStr.append("                 members m2, ");
		sqlStr.append("                 isins_mics im, ");
		sqlStr.append("                 isins i, ");
		sqlStr.append("                 mics mic, ");
		sqlStr.append("                 accs_in_mbrs accs1, ");
		sqlStr.append("                 sec_additional_defs sad, ");
		sqlStr.append("                 accs_in_mbrs accs2 ");
		sqlStr.append("           WHERE db.record_status = 'A' ");
		sqlStr.append("             AND dl.record_status = 'A' ");
		sqlStr.append("             AND pl.record_status = 'A' ");
		sqlStr.append("             AND pb.record_status = 'A' ");
		sqlStr.append("             AND im.record_status = 'A' ");
		sqlStr.append("             AND i.record_status = 'A' ");
		sqlStr.append("             AND mic.record_status = 'A' ");
		sqlStr.append("             AND sad.record_status = 'A' ");
		sqlStr.append("             AND m1.record_status = 'A' ");
		sqlStr.append("             AND m2.record_status = 'A' ");
		sqlStr.append("             AND accs1.record_status = 'A' ");
		sqlStr.append("             AND accs2.record_status = 'A' ");
		sqlStr.append("             AND pb.pl_oid = pl.objid ");
		sqlStr.append("             AND dl.pl_list_oid = pl.objid ");
		sqlStr.append("             AND db.dist_list_oid = dl.objid ");
		sqlStr.append("             AND db.isin_mic_oid = im.objid ");
		sqlStr.append("             AND im.isin_oid = i.objid ");
		sqlStr.append("             AND im.mic_oid = mic.objid ");
		sqlStr.append("             AND m1.objid = pl.rcv_mbr_id_oid ");
		sqlStr.append("             AND m2.objid = pl.sdr_mbr_id_oid ");
		sqlStr.append("             AND accs1.csd_acc_id_oid = pl.pl_rcv_acc_id_oid ");
		sqlStr.append("             AND accs2.csd_acc_id_oid = pl.sdr_acc_id_oid ");
		sqlStr.append("             AND sad.objid = db.add_def_code_oid ");
		sqlStr.append("             AND db.amount > 0 ");
		sqlStr.append("             AND pb.isin_mic_oid = db.isin_mic_oid ");
		sqlStr.append("             AND pb.add_def_code_oid = db.add_def_code_oid ");

		sqlSp.put("PARAMS", index++, "-1", new MKKDateTime(true).toFormatedString(MKKDateTimeFormat.MKKDate));

		if (!StringUtils.equals(RHNA_uye, "")) {
			sqlStr.append("AND m1.mbr_id = ? ");
			sqlSp.put("PARAMS", index, "-1", RHNA_uye);
			index++;
		}
		if (!StringUtils.equals(RHNV_uye, "")) {
			sqlStr.append("AND m2.mbr_id = ? ");
			sqlSp.put("PARAMS", index, "-1", RHNV_uye);
			index++;
		}
		if (!StringUtils.equals(RHNA_hesap, "")) {
			sqlStr.append("AND accs1.mbr_acc_no = ? ");
			sqlSp.put("PARAMS", index, "-1", RHNA_hesap);
			index++;
		}
		if (!StringUtils.equals(RHNV_hesap, "")) {
			sqlStr.append("AND accs2.mbr_acc_no = ? ");
			sqlSp.put("PARAMS", index, "-1", RHNV_hesap);
			index++;
		}
		if (!StringUtils.equals(mic, "")) {
			sqlStr.append(" AND mic.mic = ? ");
			sqlSp.put("PARAMS", index, "-1", mic);
			index++;
		}
		if (!StringUtils.equals(ekTanim, "")) {
			sqlStr.append(" AND sad.add_def_code = ? ");
			sqlSp.put("PARAMS", index, "-1", ekTanim);
			index++;
		}
		if (!StringUtils.equals(isin, "")) {
			sqlStr.append(" AND i.isin = ? ");
			sqlSp.put("PARAMS", index, "-1", isin);
			index++;
		}

		sqlStr.append(" ) GROUP BY bakiye_tarihi, gonderen_uye, ");
		sqlStr.append("         gonderen_hesap, ");
		sqlStr.append("         alan_uye, ");
		sqlStr.append("         alan_hesap, ");
		sqlStr.append("         mic, ");
		sqlStr.append("         isin, ");
		sqlStr.append("         rt_nedeni, ");
		sqlStr.append("         rt_referansi, ");
		sqlStr.append("         alt_art_flag, ");
		sqlStr.append("         ek_tanim ");

		if (!StringUtils.equals(RHNV_uye, "") && !StringUtils.equals(RHNA_uye, "")) {
			sqlStr.append("	    order by gonderen_uye, ");
			sqlStr.append("        gonderen_hesap, ");
			sqlStr.append("        alan_uye, ");
			sqlStr.append("        alan_hesap, ");
			sqlStr.append("        isin, ");
			sqlStr.append("        ek_tanim  ");
		}
		else {
			if (!StringUtils.equals(RHNV_uye, "")) {
				sqlStr.append("	    order by gonderen_uye, ");
				sqlStr.append("        gonderen_hesap, ");
				sqlStr.append("        alan_uye, ");
				sqlStr.append("        alan_hesap, ");
				sqlStr.append("        isin, ");
				sqlStr.append("        ek_tanim  ");
			}
			if (!StringUtils.equals(RHNA_uye, "")) {
				sqlStr.append("	    order by ");
				sqlStr.append("        alan_uye, ");
				sqlStr.append("        alan_hesap, ");
				sqlStr.append("        gonderen_uye, ");
				sqlStr.append("        gonderen_hesap, ");
				sqlStr.append("        isin, ");
				sqlStr.append("        ek_tanim  ");
			}
		}

		sqlSp.put("SQL_STR", sqlStr.toString());
		return sqlSp;
	}
}
