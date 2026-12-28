
package tr.com.mkk.ksp.redemption.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.report.AbstractReport;

/**
 * 
 * @author merden
 *
 */
public class RP351_2 extends AbstractReport {

	@Override
	public SP generateSQLString(CSBag bagIn) throws Exception {

		int index = 0;
		SP spOut = new SP();

		StringBuilder sqlStr = new StringBuilder();

		sqlStr.append("  select ");
		sqlStr.append("ihracci_uye, ");
		sqlStr.append("isin, ");
		sqlStr.append("borsa_islem_durumu, ");
		sqlStr.append("odeme_tutari, ");
		sqlStr.append("odeme_para_birimi, ");
		sqlStr.append("odeme_tarihi, ");
		sqlStr.append("nominal, ");
		sqlStr.append("banka_kodu, ");
		sqlStr.append("sube_kodu, ");
		sqlStr.append("IBAN, ");
		sqlStr.append("dagitim_durumu, ");
		sqlStr.append("hak_kullanim_ref_no, ");
		sqlStr.append("odeme_tarihi_2  ");
		sqlStr.append(" from  (");
		sqlStr.append("select ");
		sqlStr.append("mbr_id ihracci_uye, ");
		sqlStr.append("isin isin, ");
		sqlStr.append("kapali_acik borsa_islem_durumu, ");
		sqlStr.append("odeme_tutari odeme_tutari, ");
		sqlStr.append("kur odeme_para_birimi, ");
		sqlStr.append("to_char(odeme_tarihi,'dd/MM/yyyy') odeme_tarihi, ");
		sqlStr.append("nominal nominal, ");
		sqlStr.append("'0132' banka_kodu, ");
		sqlStr.append("'90001' sube_kodu, ");
		sqlStr.append("'TR82 0013 2000 0000 0000 0125 90' IBAN, ");
		sqlStr.append("decode (nvl (sdaobjid, ");
		sqlStr.append("'X'), ");
		sqlStr.append("'X', ");
		sqlStr.append("'Dağıtılmadı', ");
		sqlStr.append("'Dağıtıldı') dagitim_durumu, ");
		sqlStr.append("refno hak_kullanim_ref_no, ");
		sqlStr.append("odeme_tarihi odeme_tarihi_2 ");
		sqlStr.append(" from ");
		sqlStr.append("( ");
		sqlStr.append("select ");
		sqlStr.append("    m.mbr_id mbr_id, ");
		sqlStr.append("    i.isin isin, ");
		sqlStr.append("    decode (sru.ru_creating_date, sri.cap_inc_date, 'Borsada İşlem Görmeyen', 'Borsada İşlem Gören') kapali_acik, ");
		sqlStr.append("    c.curr_desc kur, ");
		sqlStr.append("    sru.ru_creating_date odeme_tarihi, ");
		sqlStr.append("    sri.ru_refno refno, ");
		sqlStr.append("    sda.objid sdaobjid, ");
		sqlStr.append("    sda.total_amount hk49miktar, ");
		sqlStr.append("    sum (sru.amount) odeme_tutari, ");
		sqlStr.append("    sum (sru.bal_subject_to_ru) nominal ");
		sqlStr.append("from ");
		sqlStr.append("    sec_ru_infos sri, ");
		sqlStr.append("    members m, ");
		sqlStr.append("    isins i, ");
		sqlStr.append("    isins_mics im, ");
		sqlStr.append("    sec_ru_info_divident srid, ");
		sqlStr.append("    sec_dividend_approve sda, ");
		sqlStr.append("    currencies c, ");
		sqlStr.append("    sec_right_users sru ");
		sqlStr.append("where ");
		sqlStr.append("    sri.mbr_id_oid = m.objid ");
		sqlStr.append("    and sri.isin_mic_oid = im.objid ");
		sqlStr.append("    and im.isin_oid = i.objid ");
		sqlStr.append("    and srid.ru_infos_oid = sri.objid ");
		sqlStr.append("    and srid.curr_code_oid = c.objid ");
		sqlStr.append("    and sru.ru_infos_oid = sri.objid ");
		sqlStr.append("    and sda.ru_infos_oid(+) = sri.objid ");
		sqlStr.append("    and sri.record_status = 'A' ");
		sqlStr.append("    and m.record_status = 'A' ");
		sqlStr.append("    and i.record_status = 'A' ");
		sqlStr.append("    and im.record_status = 'A' ");
		sqlStr.append("    and srid.record_status = 'A' ");
		sqlStr.append("    and c.record_status = 'A' ");
		sqlStr.append("    and sru.op_stat <> 'OM' ");
		sqlStr.append("    and sru.ru_type in ('15','16') ");
		sqlStr.append("    and sru.mbr_id_oid<>i.mbr_id_oid ");
		sqlStr.append("    and sda.record_status(+) = 'A' ");
		sqlStr.append("    and sda.op_stat(+) = 'ON' ");
		sqlStr.append("    and sri.op_stat in ('OL', 'OK') ");
		sqlStr.append("    and sda.open_close_flag(+) = decode (sru.ru_creating_date, sri.cap_inc_date, 'N', 'Y') ");

		if (!bagIn.get("ODEME_TARIHI1").toString().equals("")) {
			sqlStr.append("and  trunc(sru.ru_creating_date) >= to_date(?,'yyyymmdd') ");
			spOut.put("PARAMS", index++, "-1", bagIn.get("ODEME_TARIHI1").toString());
		}

		if (!bagIn.get("ODEME_TARIHI2").toString().equals("")) {
			sqlStr.append("and trunc(sru.ru_creating_date) <= to_date(?,'yyyymmdd') ");
			spOut.put("PARAMS", index++, "-1", bagIn.get("ODEME_TARIHI2").toString());
		}

		if (!bagIn.get("ISIN").toString().equals("")) {
			sqlStr.append("and i.isin = ? ");
			spOut.put("PARAMS", index++, "-1", bagIn.get("ISIN").toString());
		}

		if (!bagIn.get("IHRACCI_UYE").toString().equals("")) {
			sqlStr.append("and m.mbr_id = ? ");
			spOut.put("PARAMS", index++, "-1", bagIn.get("IHRACCI_UYE").toString());
		}

		sqlStr.append("group by ");
		sqlStr.append("    m.mbr_id, ");
		sqlStr.append("    i.isin, ");
		sqlStr.append("    decode (sru.ru_creating_date, ");
		sqlStr.append("    sri.cap_inc_date, ");
		sqlStr.append("    'Borsada İşlem Görmeyen', ");
		sqlStr.append("    'Borsada İşlem Gören'), ");
		sqlStr.append("    c.curr_desc, ");
		sqlStr.append("    sru.ru_creating_date, ");
		sqlStr.append("    sri.ru_refno, ");
		sqlStr.append("    sda.objid, ");
		sqlStr.append("    sda.total_amount) )");
		
		sqlStr.append("group by "); 
		sqlStr.append("ihracci_uye, "); 
		sqlStr.append("isin, "); 
		sqlStr.append("borsa_islem_durumu, "); 
		sqlStr.append("odeme_tutari, "); 
		sqlStr.append("odeme_para_birimi, "); 
		sqlStr.append("odeme_tarihi, "); 
		sqlStr.append("nominal, ");
		sqlStr.append("banka_kodu, "); 
		sqlStr.append("sube_kodu, "); 
		sqlStr.append("IBAN, "); 
		sqlStr.append("dagitim_durumu, "); 		
		sqlStr.append("hak_kullanim_ref_no, "); 
		sqlStr.append("odeme_tarihi_2 ");
		
		sqlStr.append("order by  odeme_tarihi_2, ihracci_uye, isin ");

		spOut.put("SQL_STR", sqlStr.toString());
		return spOut;
	}
}
