package tr.com.mkk.ksp.ecommodity.presentation.aurora;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.report.AbstractReport;

/**
 * @author merden
 */

public class RP353 extends AbstractReport {
	/**
	 * RP353
	 */

	public SP generateSQLString(CSBag bagIn) throws CSException, KSPException {
		SP spSql = new SP();
		StringBuilder sSql = new StringBuilder();

		int paramIndex = 0;

		sSql.append("select to_char (eop.INST_DATE, 'dd/MM/yyyy') ihrac_tarihi, ");
		sSql.append("       mbr.mbr_id uye_kodu, ");
		sSql.append("       eb.branch_code sube_kodu, ");
		sSql.append("       decode (eop.custody_type,  'A', eop.REFERENCE,  'K', sad.add_def_desc) elus_referansı, ");
		sSql.append("       isin.isin as isin, ");
		sSql.append("       decode (eop.custody_type,  'A', 'Mislen',  'K', 'Aynen',  'Tümü') ");
		sSql.append("       islem_tipi, ");
		sSql.append("       sec_classes.sec_class_code || ' - ' || sec_classes.sec_class_desc ");
		sSql.append("       sec_class, ");
		sSql.append("       sec_types.sec_type_code || ' - ' || sec_types.sec_type_desc sec_type, ");
		sSql.append("       ak_mbr.mbr_id ak_kodu,");
		sSql.append("       ak_uye_aim.mbr_acc_no hesap_no,");
		sSql.append("       eop.deposit_mernis_taxno tckn_vkn, ");
		sSql.append("       decode (acc.joint_acc, 'J', ");
		sSql.append("                                   (select aim.title ");
		sSql.append("                                      from accs_in_mbrs aim, members mbr ");
		sSql.append("                                     where aim.record_status = 'A' ");
		sSql.append("                                       and mbr.record_status = 'A' ");
		sSql.append("                                       and aim.mbr_id_oid = mbr.objid ");
		sSql.append("                                       and aim.csd_acc_id_oid = eop.csd_acc_id_oid), ");
		sSql.append("                                   (select nvl (inv.first_name, '') ");
		sSql.append("                                                || ' ' ");
		sSql.append("                                                || nvl (inv.last_name, '') ");
		sSql.append("                                                || ' ' ");
		sSql.append("                                                || nvl (inv.title, '') ");
		sSql.append("                                      from investors inv ");
		sSql.append("                                     where (inv.mernis = eop.deposit_mernis_taxno or inv.tax_no = eop.deposit_mernis_taxno) ");
		sSql.append("                                       and inv.record_status = 'A' ");
		sSql.append("                                       and rownum = 1) ) ");
		sSql.append("       ad_soyad_unvan, ");
		sSql.append("       eop.amount miktar, ");
		sSql.append("       er.reason neden, ");
		sSql.append("       sad.add_def_code ek_tanim, ");
		sSql.append("       ect.comm_desc comm_type_desc ");
		sSql.append("  from ec_operation_entries eop, ");
		sSql.append("       isins isin, ");
		sSql.append("       isins_mics im, ");
		sSql.append("       ec_operation_reasons er, ");
		sSql.append("       accounts acc, ");
		sSql.append("       ec_op_transactions ot, ");
		sSql.append("       ec_branches eb, ");
		sSql.append("       members mbr, ");
		sSql.append("       members ak_mbr, ");
		sSql.append("       accs_in_mbrs ak_uye_aim, ");
		sSql.append("       sec_classes, ");
		sSql.append("       sec_types, ");
		sSql.append("       sec_additional_defs sad, ");
		sSql.append("       ec_isin_detail eid, ");
		sSql.append("       ec_commodity_types ect ");
		sSql.append(" where isin.record_status = 'A' ");
		sSql.append("   and im.record_status = 'A' ");
		sSql.append("   and eop.record_status = 'A' ");
		sSql.append("   and er.record_status = 'A' ");
		sSql.append("   and acc.record_status = 'A' ");
		sSql.append("   and sad.record_status='A' ");
		sSql.append("   and sec_classes.record_status = 'A' ");
		sSql.append("   and sec_types.record_status = 'A' ");
		sSql.append("   and ot.record_status = 'A' ");
		sSql.append("   and eb.record_status = 'A' ");
		sSql.append("   and mbr.record_status = 'A' ");
		sSql.append("   and ak_uye_aim.record_status     = 'A' ");
		sSql.append("   and ak_mbr.record_status         = 'A' ");
		sSql.append("   and eid.record_status = 'A' ");
		sSql.append("   and ect.record_status = 'A' ");
		sSql.append("   and eop.isin_mic_oid = im.objid ");
		sSql.append("   and eop.csd_acc_id_oid = acc.objid ");
		sSql.append("   and eb.objid = eop.branch_oid ");
		sSql.append("   and sad.objid= ot.add_def_code_oid ");
		sSql.append("   and eop.reason_oid = er.objid ");
		sSql.append("   and eop.objid = ot.ec_op_entry_oid ");
		sSql.append("   and ot.isin_mic_oid = eop.isin_mic_oid ");
		sSql.append("   and mbr.objid = eop.op_start_mbr_id_oid ");
		sSql.append("   and isin.det_class_code = sec_types.sec_type_code ");
		sSql.append("   and sec_types.sec_class_code_oid = sec_classes.objid ");
		sSql.append("   and isin.objid = im.isin_oid ");
		sSql.append("   and ak_uye_aim.mbr_id_oid        = ak_mbr.objid ");
		sSql.append("   and ak_uye_aim.csd_acc_id_oid    = eop.csd_acc_id_oid ");
		sSql.append("   and eop.op_stat = 'ON' ");
		sSql.append("   and eop.op_type = 'E' ");
		sSql.append("   and ot.op_stat = 'ON' ");
		sSql.append("   and eid.isin_mic_oid  = im.objid ");
		sSql.append("   and eid.comm_type_oid = ect.objid ");
		

		if (!bagIn.get("TARIH1").toString().equals("")) {
			sSql.append("AND trunc(eop.INST_DATE) >= to_date(?,'YYYYMMDD') ");
			spSql.put("PARAMS", paramIndex++, "-1", bagIn.get("TARIH1").toString());
		}

		if (!bagIn.get("TARIH2").toString().equals("")) {
			sSql.append("AND trunc(eop.INST_DATE) <= to_date(?,'YYYYMMDD') ");
			spSql.put("PARAMS", paramIndex++, "-1", bagIn.get("TARIH2").toString());
		}

		if (!bagIn.get("ISIN").toString().equals("")) {
			sSql.append("AND isin.isin = ? ");
			spSql.put("PARAMS", paramIndex++, "-1", bagIn.get("ISIN").toString());
		}

		if (!bagIn.get("UYE_KODU").toString().equals("")) {
			sSql.append("AND mbr.mbr_id = ? ");
			spSql.put("PARAMS", paramIndex++, "-1", bagIn.get("UYE_KODU").toString());
		}

		if (!bagIn.get("SUBE_KODU").toString().equals("")) {
			sSql.append("AND eb.branch_code = ? ");
			spSql.put("PARAMS", paramIndex++, "-1", bagIn.get("SUBE_KODU").toString());
		}

		if (!bagIn.get("SEC_CLASS").toString().equals("")) {
			sSql.append("AND sec_classes.sec_class_code = ? ");
			spSql.put("PARAMS", paramIndex++, "-1", bagIn.get("SEC_CLASS").toString());
		}

		if (!bagIn.get("SEC_TYPE").toString().equals("")) {
			sSql.append("AND sec_types.sec_type_code = ? ");
			spSql.put("PARAMS", paramIndex++, "-1", bagIn.get("SEC_TYPE").toString());
		}

		if (!bagIn.get("ISLEM_TIPI").toString().equals("") && !bagIn.get("ISLEM_TIPI").toString().equals("T")) {
			sSql.append("AND eop.custody_type = ? ");
			spSql.put("PARAMS", paramIndex++, "-1", bagIn.get("ISLEM_TIPI").toString());
		}
		// aşağıdaki bölüm eklenecek alanlar

		if (!bagIn.get("AK_UYE_KODU").toString().equals("")) {
			sSql.append("AND ak_mbr.mbr_id = ? ");
			spSql.put("PARAMS", paramIndex++, "-1", bagIn.get("AK_UYE_KODU").toString());
		}
		
		if (!bagIn.get("HESAP_NO").toString().equals("")) {
			sSql.append("AND ak_uye_aim.mbr_acc_no = ? ");
			spSql.put("PARAMS", paramIndex++, "-1", bagIn.get("HESAP_NO").toString());
		}
		
		if (StringUtils.isNotBlank(bagIn.get("COMM_TYPE_OID").toString())) {
			sSql.append("AND ect.objid = ? ");
			spSql.put("PARAMS", paramIndex, "-1", bagIn.get("COMM_TYPE_OID").toString());
		}

		sSql.append(" ORDER BY 1,2,3,5 ");

		spSql.put("SQL_STR", sSql.toString());
		return spSql;
	}

}