package tr.com.mkk.ksp.distress.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;

/**
 * @author merden
 */

public class RP357 extends AbstractReport {
	/**
	 * RP357
	 */

	public SP generateSQLString(CSBag bagIn) throws CSException, KSPException {
		SP spSql = new SP();
		StringBuilder sSql = new StringBuilder();

		int paramIndex = 0;
		String todayStr = new MKKDateTime(true).toDateString();

		sSql.append(" select r.* from ( ");
		sSql.append("SELECT  /*RP357*/ l.tarih, ");
		sSql.append("l.uye, ");
		sSql.append("l.hesap, ");
		sSql.append("l.isin_aciklama, ");
		sSql.append("l.ek_tanim, ");
		sSql.append("sum(l.adet) adet, ");
		sSql.append("sum(l.tutar) tutar, ");
		sSql.append("di.executive_office bildiren_kurum, ");
		sSql.append("di.file_no dosya_no, ");
		sSql.append("l.istirak_durumu ");
		sSql.append("FROM (SELECT to_char(doyk.vade_tarihi, 'dd/MM/YYYY') tarih, ");
		sSql.append("(SELECT mbr.mbr_id ");
		sSql.append("FROM accs_in_mbrs aim, members mbr ");
		sSql.append("WHERE     mbr.record_status = 'A' ");
		sSql.append("AND aim.record_status = 'A' ");
		sSql.append("AND aim.csd_acc_id_oid = dob.csd_acc_id_oid ");
		sSql.append("AND aim.mbr_id_oid = mbr.objid) ");
		sSql.append("uye, ");
		sSql.append("(SELECT aim.mbr_acc_no ");
		sSql.append("FROM accs_in_mbrs aim ");
		sSql.append("WHERE aim.record_status = 'A' ");
		sSql.append("AND aim.csd_acc_id_oid = dob.csd_acc_id_oid) ");
		sSql.append("hesap, ");
		sSql.append("(SELECT sad.add_def_code ");
		sSql.append("FROM sec_additional_defs sad ");
		sSql.append("WHERE sad.record_status = 'A' ");
		sSql.append("AND sad.objid = dob.sec_add_def_code_oid) ");
		sSql.append("ek_tanim, ");
		sSql.append("isin.isin_desc isin_aciklama, ");
		sSql.append("dob.isin_nominal_amt adet, ");
		sSql.append("dob.odeme_tutari tutar, ");
		sSql.append("dl.reference_no dl_reference_no, ");
		sSql.append("DECODE (1, ");
		sSql.append("(SELECT COUNT ( * ) ");
		sSql.append("FROM dist_info_rels dir ");
		sSql.append("WHERE dir.record_status = 'A' ");
		sSql.append("AND dir.reference_no = dl.reference_no), 'YOK', ");
		sSql.append("'VAR') ");
		sSql.append("istirak_durumu ");
		sSql.append("FROM dibs_odeme_yapilacak_kiymet doyk, ");
		sSql.append("dibs_odeme_bilgileri dob, ");
		sSql.append("dist_lists dl, ");
		sSql.append("isins isin, ");
		sSql.append("isins_mics im ");
		sSql.append("WHERE     doyk.record_status = 'A' ");
		sSql.append("AND dob.record_status = 'A' ");
		sSql.append("AND dl.record_status = 'A' ");
		sSql.append("AND isin.record_status = 'A' ");
		sSql.append("AND im.record_status = 'A' ");

		if (!bagIn.get("ISIN").toString().equals("")) {
			sSql.append("AND isin.isin = ? ");
			spSql.put("PARAMS", paramIndex++, "-1", bagIn.get("ISIN").toString().trim());
		}

		spSql.put("PARAMS", paramIndex++, "-1", todayStr);

		sSql.append("AND TRUNC (doyk.vade_tarihi) = TO_DATE(?,'YYYYMMDD') ");
		sSql.append("AND doyk.objid = dob.odeme_yap_kiymet_oid ");
		sSql.append("AND dob.op_stat = 'GR' ");
		sSql.append("AND dob.dist_list_oid IS NOT NULL ");
		sSql.append("AND dob.dist_list_oid = dl.objid ");
		sSql.append("AND im.isin_oid = isin.objid ");
		sSql.append("AND im.objid = doyk.isin_mic_oid) l, ");
		sSql.append("dist_info_rels dir, ");
		sSql.append("dist_infos di ");
		sSql.append("WHERE     dir.record_status = 'A' ");
		sSql.append("AND di.record_status = 'A' ");
		sSql.append("AND l.dl_reference_no = dir.reference_no ");
		sSql.append("AND di.objid = dir.dist_info_oid ");
		sSql.append("GROUP BY l.tarih, ");
		sSql.append("l.uye, ");
		sSql.append("l.hesap, ");
		sSql.append("l.isin_aciklama, ");
		sSql.append("l.ek_tanim, ");
		sSql.append("di.executive_office, ");
		sSql.append("di.file_no, ");
		sSql.append("l.istirak_durumu, ");
		sSql.append("l.adet ");
		sSql.append("UNION ALL ");
		sSql.append("SELECT  s.tarih, ");
		sSql.append("s.uye, ");
		sSql.append("s.hesap, ");
		sSql.append("s.isin_aciklama, ");
		sSql.append("s.ek_tanim, ");
		sSql.append("s.adet, ");
		sSql.append("(SELECT s.adet * sp.distress_price ");
		sSql.append("FROM distress_security_prices sp ");
		sSql.append("WHERE     sp.record_status = 'A' ");
		sSql.append("AND sp.isin_mic_oid = s.im_objid ");
		sSql.append("AND sp.exch_price_date = s.price_date) ");
		sSql.append("tutar, ");
		sSql.append("s.bildiren_kurum, ");
		sSql.append("s.dosya_no, ");
		sSql.append("s.istirak_durumu ");
		sSql.append("FROM (SELECT  l.tarih tarih, ");
		sSql.append("l.uye uye, ");
		sSql.append("l.hesap hesap, ");
		sSql.append("l.ek_tanim ek_tanim, ");
		sSql.append("l.isin_desc isin_aciklama, ");
		sSql.append("l.adet adet, ");
		sSql.append("l.price_date price_date, ");
		sSql.append("l.im_objid im_objid, ");
		sSql.append("di.executive_office bildiren_kurum, ");
		sSql.append("di.file_no dosya_no, ");
		sSql.append("l.istirak_durumu istirak_durumu ");
		sSql.append("FROM (SELECT to_char(isin.vadesi,'dd/MM/YYYY') tarih, ");
		sSql.append("(SELECT mbr.mbr_id ");
		sSql.append("FROM members mbr ");
		sSql.append("WHERE mbr.record_status = 'A' ");
		sSql.append("AND dl.from_mbr_id_oid = mbr.objid) ");
		sSql.append("uye, ");
		sSql.append("(SELECT aim.mbr_acc_no ");
		sSql.append("FROM accs_in_mbrs aim ");
		sSql.append("WHERE aim.record_status = 'A' ");
		sSql.append("AND aim.csd_acc_id_oid = dl.from_csd_acc_id_oid) ");
		sSql.append("hesap, ");
		sSql.append("(SELECT sad.add_def_code ");
		sSql.append("FROM sec_additional_defs sad ");
		sSql.append("WHERE sad.record_status = 'A' ");
		sSql.append("AND sad.objid = db.add_def_code_oid) ");
		sSql.append("ek_tanim, ");
		sSql.append("isin.isin_desc isin_desc, ");
		sSql.append("db.amount adet, ");
		sSql.append("(SELECT MAX (sp.exch_price_date) ");
		sSql.append("FROM distress_security_prices sp ");
		sSql.append("WHERE     sp.record_status = 'A' ");
		sSql.append("AND sp.isin_mic_oid = im.objid) ");
		sSql.append("price_date, ");
		sSql.append("im.objid im_objid, ");
		sSql.append("dl.reference_no dl_reference_no, ");
		sSql.append("DECODE (1, ");
		sSql.append("(SELECT COUNT ( * ) ");
		sSql.append("FROM dist_info_rels dir ");
		sSql.append("WHERE dir.record_status = 'A' ");
		sSql.append("AND dir.reference_no = dl.reference_no), 'YOK', ");
		sSql.append("'VAR') ");
		sSql.append("istirak_durumu ");
		sSql.append("FROM isins isin, ");
		sSql.append("isins_mics im, ");
		sSql.append("dist_balances db, ");
		sSql.append("dist_lists dl ");
		sSql.append("WHERE     isin.record_status = 'A' ");
		sSql.append("AND im.record_status = 'A' ");
		sSql.append("AND db.record_status = 'A' ");
		sSql.append("AND dl.record_status = 'A' ");

		if (!bagIn.get("ISIN").toString().equals("")) {
			sSql.append("AND isin.isin = ? ");
			spSql.put("PARAMS", paramIndex++, "-1", bagIn.get("ISIN").toString().trim());
		}

		sSql.append("AND TRUNC (isin.vadesi) = TO_DATE(?,'YYYYMMDD') ");
		sSql.append("AND im.isin_oid = isin.objid ");
		sSql.append("AND REGEXP_LIKE (isin.det_class_code, ");
		sSql.append("'(F0[1-9])|(F1[0-9])|(F2[0-1])|(F2[3-8])', ");
		sSql.append("'i' ");
		sSql.append(") ");
		sSql.append("AND db.amount > 0 ");
		sSql.append("AND im.objid = db.isin_mic_oid ");
		sSql.append("AND db.dist_list_oid = dl.objid) l, ");
		sSql.append("dist_info_rels dir, ");
		sSql.append("dist_infos di, ");
		sSql.append("members mbr ");
		sSql.append("WHERE     dir.record_status = 'A' ");
		sSql.append("AND di.record_status = 'A' ");
		sSql.append("AND mbr.record_status = 'A' ");
		sSql.append("AND di.objid = dir.dist_info_oid ");
		sSql.append("AND dir.reference_no = l.dl_reference_no ");
		sSql.append("AND mbr.mbr_id = 'MKK' ");
		sSql.append("AND mbr.objid = di.usercode_mbr_id_oid) s ");
		sSql.append(") r ORDER BY 1,2,3,4,5,6,7,10 ");

		spSql.put("PARAMS", paramIndex++, "-1", todayStr);

		spSql.put("SQL_STR", sSql.toString());

		return spSql;
	}
}