
package tr.com.mkk.ksp.redemption.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.report.AbstractReport;

/**
 * 
 * @author merden
 *
 */
public class RP351 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws Exception {

		int index = 0;
		SP spOut = new SP();

		StringBuilder sqlStr = new StringBuilder();

		sqlStr.append("select a.ihracci_uye, ");
		sqlStr.append("a.isin, ");
		sqlStr.append("a.islem_turu, ");
		sqlStr.append("a.odeme_tutari, ");
		sqlStr.append("a.odeme_para_birimi, ");
		sqlStr.append("a.odeme_tarihi, ");
		sqlStr.append("a.nominal, ");
		sqlStr.append("decode (para_birimi_kodu, 'EUR', '','USD', '', '0132') banka_kodu, ");
		sqlStr.append("decode (para_birimi_kodu, 'EUR', 'Citibank Frankfurt Şubesi','USD', 'Citibank New York Şubesi', '90001') sube_kodu, ");
		sqlStr.append("decode (para_birimi_kodu, 'EUR', '','USD', '', a.iban) IBAN, ");
		sqlStr.append("decode (para_birimi_kodu, 'EUR', '4115556024','USD', '36892258') HESAP_NO, ");
		sqlStr.append("a.dagitim_durumu, ");
		sqlStr.append("a.satis_sekli, ");
		sqlStr.append("a.REFERANS_NO ");
		sqlStr.append("from (  select            ");
		sqlStr.append("mbr.mbr_id ihracci_uye, ");
		sqlStr.append("isin.isin isin, ");
		sqlStr.append("decode (doyk.islem_turu,'I', 'İtfa','K', 'Kupon','E', 'Erken İtfa', 'T', 'Taksitli İtfa','A','Anapara', 'O','Ek Ödeme' ,'')islem_turu, ");
		sqlStr.append("sum (nvl (dob.odeme_tutari, '0')) odeme_tutari, ");
		sqlStr.append("decode (isin.odeme_turu, 'TL', 'Türk Lirasi', 'DE', 'Türk Lirasi','DO', cur.curr_desc) odeme_para_birimi, ");
		sqlStr.append("to_char (doyk.vade_tarihi, 'DD/MM/YYYY') odeme_tarihi, ");
		sqlStr.append("sum (dob.isin_nominal_amt) nominal, ");
		sqlStr.append("'TR570013200000000000012943' iban, ");
		sqlStr.append("decode (dob.op_stat,'GR', 'Dağıtılmadı', 'OB', 'Dağıtılmadı','ON', 'Dağıtıldı')dagitim_durumu, ");
		sqlStr.append("DECODE (isin.PRIV_PLACEMENT_FLAG,'E','Tahsisli Satış',");
		sqlStr.append("'H','Halka arz',");
		sqlStr.append("'N','Nitelikli Yatırımcılara Satış' ) AS SATIS_SEKLI, ");
		sqlStr.append("cur.curr_code para_birimi_kodu, ");
		sqlStr.append("doyk.REFERANS_NO REFERANS_NO ");
		sqlStr.append("from dibs_odeme_bilgileri dob, ");
		sqlStr.append("dibs_odeme_yapilacak_kiymet doyk, ");
		sqlStr.append("isins_mics im, ");
		sqlStr.append("isins isin, ");
		sqlStr.append("members mbr, ");
		sqlStr.append("currencies cur ");
		sqlStr.append("where     dob.record_status = 'A' ");
		sqlStr.append("and doyk.record_status = 'A' ");
		sqlStr.append("and im.record_status = 'A' ");
		sqlStr.append("and isin.record_status = 'A' ");
		sqlStr.append("and mbr.record_status = 'A' ");
		sqlStr.append("and dob.op_stat in ('GR', 'OB', 'ON') ");
		sqlStr.append("and doyk.islem_turu in ('I', 'K', 'E', 'T','A', 'O') ");
		sqlStr.append("and dob.isin_mic_oid = im.objid ");
		sqlStr.append("and im.isin_oid = isin.objid ");
		sqlStr.append("and im.curr_code_oid = cur.objid ");
		sqlStr.append("and isin.mbr_id_oid = mbr.objid ");
		sqlStr.append("and dob.odeme_yap_kiymet_oid = doyk.objid ");
		sqlStr.append("and dob.balance_oid is not null ");
		sqlStr.append("and dob.dist_list_oid is not null ");

		if (!bagIn.get("ODEME_TARIHI1").toString().equals("")) {
			sqlStr.append("AND trunc(doyk.vade_tarihi) >= TO_DATE(?,'yyyymmdd') ");
			spOut.put("PARAMS", index++, "-1", bagIn.get("ODEME_TARIHI1").toString());
		}

		if (!bagIn.get("ODEME_TARIHI2").toString().equals("")) {
			sqlStr.append("AND trunc(doyk.vade_tarihi) <= TO_DATE(?,'yyyymmdd') ");
			spOut.put("PARAMS", index++, "-1", bagIn.get("ODEME_TARIHI2").toString());
		}

		if (!bagIn.get("ISIN").toString().equals("")) {
			sqlStr.append("AND isin.isin = ? ");
			spOut.put("PARAMS", index++, "-1", bagIn.get("ISIN").toString());
		}

		if (!bagIn.get("IHRACCI_UYE").toString().equals("")) {
			sqlStr.append("AND mbr.mbr_id = ? ");
			spOut.put("PARAMS", index++, "-1", bagIn.get("IHRACCI_UYE").toString());
		}
		sqlStr.append("group by mbr.mbr_id, ");
		sqlStr.append("isin.isin, ");
		sqlStr.append("doyk.islem_turu, ");
		sqlStr.append("isin.odeme_turu, ");
		sqlStr.append("cur.curr_desc, ");
		sqlStr.append("doyk.vade_tarihi, ");
		sqlStr.append("isin.PRIV_PLACEMENT_FLAG, ");
		sqlStr.append("dob.op_stat, ");
		sqlStr.append("cur.curr_code, ");
		sqlStr.append("doyk.REFERANS_NO ");
		sqlStr.append("union all ");
		sqlStr.append("select     ");
		sqlStr.append("mbr.mbr_id ihracci_uye, ");
		sqlStr.append("isin.isin isin, ");
		sqlStr.append("decode (doyk.islem_turu,'I', 'İtfa','K', 'Kupon','E', 'Erken İtfa', 'T', 'Taksitli İtfa','A','Anapara', 'O','Ek Ödeme' , '')islem_turu, ");
		sqlStr.append("sum (nvl (dob.odeme_tutari, '0')) odeme_tutari, ");
		sqlStr.append("decode(dt.dovize_endeksli, '1', 'Türk Lirası', cur.curr_desc ) odeme_para_birimi, ");
		sqlStr.append("to_char (doyk.vade_tarihi, 'DD/MM/YYYY') odeme_tarihi, ");
		sqlStr.append("sum (dob.isin_nominal_amt) nominal, ");
		sqlStr.append("cacc.iban iban, ");
		sqlStr.append(
				"DECODE (dob.op_stat,'GR', 'Dağıtılmadı','OB', 'Dağıtılmadı',DECODE (dob.op_stat,'ON', DECODE (dob.corrbank_acc_trans_oid,'', 'Dağıtılmadı','Dağıtıldı')))dagitim_durumu, ");
		sqlStr.append("DECODE (isin.PRIV_PLACEMENT_FLAG,'E','Tahsisli Satış',");
		sqlStr.append("'H','Halka arz',");
		sqlStr.append("'N','Nitelikli Yatırımcılara Satış' ) AS SATIS_SEKLI, ");
		sqlStr.append("cur.curr_code para_birimi_kodu, ");
		sqlStr.append("doyk.REFERANS_NO REFERANS_NO ");
		sqlStr.append("from dibs_odeme_bilgileri dob, ");
		sqlStr.append("dibs_odeme_yapilacak_kiymet doyk, ");
		sqlStr.append("isins_mics im, ");
		sqlStr.append("isins isin, ");
		sqlStr.append("members mbr, ");
		sqlStr.append("currencies cur, ");
		sqlStr.append("sec_types st, ");
		sqlStr.append("sec_classes sc, ");
		sqlStr.append("dibs_desc dc, ");
		sqlStr.append("dibs_types dt, ");
		sqlStr.append("corrbank_acc_types cacct, ");
		sqlStr.append("corrbank_accounts cacc ");
		sqlStr.append("where     dob.record_status = 'A' ");
		sqlStr.append("and doyk.record_status = 'A' ");
		sqlStr.append("and im.record_status = 'A' ");
		sqlStr.append("and isin.record_status = 'A' ");
		sqlStr.append("AND dc.record_status = 'A' ");
		sqlStr.append("and mbr.record_status = 'A' ");
		sqlStr.append("and st.record_status = 'A' ");
		sqlStr.append("and sc.record_status = 'A' ");
		sqlStr.append("and dt.record_status = 'A' ");
		sqlStr.append("and cacct.record_status = 'A' ");
		sqlStr.append("and cacc.record_status = 'A' ");
		sqlStr.append(
				"and  DECODE (dt.dovize_endeksli, '1', (select objid from currencies  where curr_code = 'TRY' and record_status='A'), cur.objid ) =cacc.curr_code_oid ");
		sqlStr.append("and cacct.objid = cacc.corrbank_acc_type_oid ");
		sqlStr.append("and isin.det_class_code = st.sec_type_code ");
		sqlStr.append("and st.sec_class_code_oid = sc.objid ");
		sqlStr.append("AND dc.dibs_turu = dt.objid ");
		sqlStr.append("AND dc.isin_oid = isin.objid ");
		sqlStr.append("and sc.sec_class_code='DB' ");
		sqlStr.append("and cacct.corrbank_acc_type_code='14' ");
		sqlStr.append("and (dob.op_stat='GR' or dob.op_stat= 'OB' or ( dob.op_stat='ON' and dob.corrbank_acc_trans_oid is not null))");
		sqlStr.append("and doyk.islem_turu in ('I', 'K', 'E', 'T','A' ,'O') ");
		sqlStr.append("and dob.isin_mic_oid = im.objid ");
		sqlStr.append("and im.isin_oid = isin.objid ");
		sqlStr.append("and im.curr_code_oid = cur.objid ");
		sqlStr.append("and isin.mbr_id_oid = mbr.objid ");
		sqlStr.append("and dob.odeme_yap_kiymet_oid = doyk.objid ");

		if (!bagIn.get("ODEME_TARIHI1").toString().equals("")) {
			sqlStr.append("AND trunc(doyk.vade_tarihi) >= TO_DATE(?,'yyyymmdd') ");
			spOut.put("PARAMS", index++, "-1", bagIn.get("ODEME_TARIHI1").toString());
		}

		if (!bagIn.get("ODEME_TARIHI2").toString().equals("")) {
			sqlStr.append("AND trunc(doyk.vade_tarihi) <= TO_DATE(?,'yyyymmdd') ");
			spOut.put("PARAMS", index++, "-1", bagIn.get("ODEME_TARIHI2").toString());
		}

		if (!bagIn.get("ISIN").toString().equals("")) {
			sqlStr.append("AND isin.isin = ? ");
			spOut.put("PARAMS", index++, "-1", bagIn.get("ISIN").toString());
		}

		if (!bagIn.get("IHRACCI_UYE").toString().equals("")) {
			sqlStr.append("AND mbr.mbr_id = ? ");
			spOut.put("PARAMS", index++, "-1", bagIn.get("IHRACCI_UYE").toString());
		}
		sqlStr.append("group by mbr.mbr_id, ");
		sqlStr.append("isin.isin, ");
		sqlStr.append("doyk.islem_turu, ");
		sqlStr.append("isin.odeme_turu, ");
		sqlStr.append("cur.curr_desc, ");
		sqlStr.append("doyk.vade_tarihi, ");
		sqlStr.append("cur.curr_code, ");
		sqlStr.append("isin.PRIV_PLACEMENT_FLAG, ");
		sqlStr.append("cacc.iban, ");
		sqlStr.append("dt.dovize_endeksli, ");
		sqlStr.append(
		        "DECODE (dob.op_stat,'GR', 'Dağıtılmadı','OB', 'Dağıtılmadı',DECODE (dob.op_stat,'ON', DECODE (dob.corrbank_acc_trans_oid,'', 'Dağıtılmadı','Dağıtıldı'))), ");
		sqlStr.append("doyk.REFERANS_NO ");

		sqlStr.append("union all ");
		sqlStr.append("select    ");
		sqlStr.append("mbr.mbr_id ihracci_uye, ");
		sqlStr.append("isin.isin isin, ");
		sqlStr.append("decode (doyk.islem_turu,'I', 'İtfa','K', 'Kupon','E', 'Erken İtfa', 'T', 'Taksitli İtfa','A','Anapara' , 'O','Ek Ödeme' , '')islem_turu, ");
		sqlStr.append("sum (nvl (dob.odeme_tutari, '0')) odeme_tutari, ");
		sqlStr.append("DECODE(isin.ODEME_TURU, 'DE', 'Türk Lirası', cur.curr_desc)odeme_para_birimi, ");
		sqlStr.append("to_char (doyk.vade_tarihi, 'DD/MM/YYYY') odeme_tarihi, ");
		sqlStr.append("sum (dob.isin_nominal_amt) nominal, ");
		sqlStr.append("cacc.iban iban, ");
		sqlStr.append("DECODE (dob.op_stat,'GR', 'Dağıtılmadı','OB', 'Dağıtılmadı','ON', 'Dağıtıldı')dagitim_durumu, ");
		sqlStr.append("DECODE (isin.PRIV_PLACEMENT_FLAG,'E','Tahsisli Satış',");
		sqlStr.append("'H','Halka arz',");
		sqlStr.append("'N','Nitelikli Yatırımcılara Satış' ) AS SATIS_SEKLI, ");
		sqlStr.append("cur.curr_code para_birimi_kodu, ");
		sqlStr.append("doyk.REFERANS_NO REFERANS_NO ");
		sqlStr.append("from dibs_odeme_bilgileri dob, ");
		sqlStr.append("dibs_odeme_yapilacak_kiymet doyk, ");
		sqlStr.append("isins_mics im, ");
		sqlStr.append("isins isin, ");
		sqlStr.append("members mbr, ");
		sqlStr.append("currencies cur, ");
		sqlStr.append("sec_types st, ");
		sqlStr.append("sec_classes sc, ");
		sqlStr.append("corrbank_acc_types cacct, ");
		sqlStr.append("corrbank_accounts cacc ");
		sqlStr.append("where     dob.record_status = 'A' ");
		sqlStr.append("and doyk.record_status = 'A' ");
		sqlStr.append("and im.record_status = 'A' ");
		sqlStr.append("and isin.record_status = 'A' ");
		sqlStr.append("and mbr.record_status = 'A' ");
		sqlStr.append("and st.record_status = 'A' ");
		sqlStr.append("and sc.record_status = 'A' ");
		sqlStr.append("and cacct.record_status = 'A' ");
		sqlStr.append("and cacc.record_status = 'A' ");
		sqlStr.append(
				"and  DECODE (isin.ODEME_TURU, 'DE', (select objid from currencies  where curr_code = 'TRY' and record_status='A'), cur.objid ) =cacc.curr_code_oid ");
		sqlStr.append("and cacct.objid = cacc.corrbank_acc_type_oid ");
		sqlStr.append("and isin.det_class_code = st.sec_type_code ");
		sqlStr.append("and st.sec_class_code_oid = sc.objid ");
		sqlStr.append("and sc.sec_class_code in ('OST', 'VDK') ");
		sqlStr.append("and cacct.corrbank_acc_type_code='16' ");
		sqlStr.append("and dob.op_stat in ('GR', 'OB', 'ON') ");
		sqlStr.append("and doyk.islem_turu in ('I', 'K', 'E', 'T','A' ,'O') ");
		sqlStr.append("and dob.isin_mic_oid = im.objid ");
		sqlStr.append("and im.isin_oid = isin.objid ");
		sqlStr.append("and im.curr_code_oid = cur.objid ");
		sqlStr.append("and isin.mbr_id_oid = mbr.objid ");
		sqlStr.append("and dob.odeme_yap_kiymet_oid = doyk.objid ");

		if (!bagIn.get("ODEME_TARIHI1").toString().equals("")) {
			sqlStr.append("AND trunc(doyk.vade_tarihi) >= TO_DATE(?,'yyyymmdd') ");
			spOut.put("PARAMS", index++, "-1", bagIn.get("ODEME_TARIHI1").toString());
		}

		if (!bagIn.get("ODEME_TARIHI2").toString().equals("")) {
			sqlStr.append("AND trunc(doyk.vade_tarihi) <= TO_DATE(?,'yyyymmdd') ");
			spOut.put("PARAMS", index++, "-1", bagIn.get("ODEME_TARIHI2").toString());
		}

		if (!bagIn.get("ISIN").toString().equals("")) {
			sqlStr.append("AND isin.isin = ? ");
			spOut.put("PARAMS", index++, "-1", bagIn.get("ISIN").toString());
		}

		if (!bagIn.get("IHRACCI_UYE").toString().equals("")) {
			sqlStr.append("AND mbr.mbr_id = ? ");
			spOut.put("PARAMS", index++, "-1", bagIn.get("IHRACCI_UYE").toString());
		}

		sqlStr.append("group by mbr.mbr_id, ");
		sqlStr.append("isin.isin, ");
		sqlStr.append("doyk.islem_turu, ");
		sqlStr.append("isin.odeme_turu, ");
		sqlStr.append("cur.curr_desc, ");
		sqlStr.append("doyk.vade_tarihi, ");
		sqlStr.append("cur.curr_code, ");
		sqlStr.append("isin.PRIV_PLACEMENT_FLAG, ");
		sqlStr.append("cacc.iban, ");
		sqlStr.append("dob.op_stat, ");
		sqlStr.append("doyk.REFERANS_NO ");

		sqlStr.append("union all ");
		sqlStr.append("SELECT mbr.mbr_id ihracci_uye, ");
		sqlStr.append("isin.isin isin, ");
		sqlStr.append("DECODE (doyk.islem_turu, ");
		sqlStr.append("'I', 'İtfa', ");
		sqlStr.append("'K', 'Kupon', ");
		sqlStr.append("'E', 'Erken İtfa', ");
		sqlStr.append("'T', 'Taksitli İtfa', ");
		sqlStr.append("'A','Anapara' , ");
		sqlStr.append("'O','Ek Ödeme' , ");
		sqlStr.append("'') ");
		sqlStr.append("islem_turu, ");
		sqlStr.append("0 odeme_tutari, ");
		sqlStr.append("DECODE (isin.ODEME_TURU, 'DE', 'Türk Lirası', cur.curr_desc) ");
		sqlStr.append("odeme_para_birimi, ");
		sqlStr.append("TO_CHAR (doyk.vade_tarihi, 'DD/MM/YYYY') odeme_tarihi, ");
		sqlStr.append("0 nominal, ");
		sqlStr.append("cacc.iban iban, ");
		sqlStr.append("'Dağıtılmadı' dagitim_durumu, ");
		sqlStr.append("DECODE (isin.PRIV_PLACEMENT_FLAG,'E','Tahsisli Satış',");
		sqlStr.append("'H','Halka arz',");
		sqlStr.append("'N','Nitelikli Yatırımcılara Satış' ) AS SATIS_SEKLI, ");
		sqlStr.append("cur.curr_code para_birimi_kodu, ");
		sqlStr.append("doyk.REFERANS_NO REFERANS_NO ");
		sqlStr.append("FROM dibs_odeme_yapilacak_kiymet doyk, ");
		sqlStr.append("isins_mics im, ");
		sqlStr.append("isins isin, ");
		sqlStr.append("members mbr, ");
		sqlStr.append("currencies cur, ");
		sqlStr.append("sec_types st, ");
		sqlStr.append("sec_classes sc, ");
		sqlStr.append("corrbank_acc_types cacct, ");
		sqlStr.append("corrbank_accounts cacc ");
		sqlStr.append("WHERE doyk.record_status = 'A' ");
		sqlStr.append("AND im.record_status = 'A' ");
		sqlStr.append("AND isin.record_status = 'A' ");
		sqlStr.append("AND mbr.record_status = 'A' ");
		sqlStr.append("AND st.record_status = 'A' ");
		sqlStr.append("AND sc.record_status = 'A' ");
		sqlStr.append("AND cacct.record_status = 'A' ");
		sqlStr.append("AND cacc.record_status = 'A' ");
		sqlStr.append("AND DECODE ( ");
		sqlStr.append("isin.ODEME_TURU, ");
		sqlStr.append("'DE', (SELECT objid ");
		sqlStr.append("FROM currencies ");
		sqlStr.append("WHERE curr_code = 'TRY' AND record_status = 'A'), ");
		sqlStr.append("cur.objid) = cacc.curr_code_oid ");
		sqlStr.append("AND cacct.objid = cacc.corrbank_acc_type_oid ");
		sqlStr.append("AND isin.det_class_code = st.sec_type_code ");
		sqlStr.append("AND st.sec_class_code_oid = sc.objid ");
		sqlStr.append("AND sc.sec_class_code IN ('OST', 'VDK') ");
		sqlStr.append("AND cacct.corrbank_acc_type_code = '16' ");
		sqlStr.append("AND doyk.islem_turu IN ('I', 'K', 'E', 'T','A' ,'O') ");
		sqlStr.append("AND doyk.isin_mic_oid = im.objid ");
		sqlStr.append("AND im.isin_oid = isin.objid ");
		sqlStr.append("AND im.curr_code_oid = cur.objid ");
		sqlStr.append("AND isin.mbr_id_oid = mbr.objid ");
		sqlStr.append("and not exists ");
		sqlStr.append("(select dob.odeme_yap_kiymet_oid ");
		sqlStr.append("from  dibs_odeme_bilgileri dob ");
		sqlStr.append("where dob.record_status = 'A' ");
		sqlStr.append("and dob.odeme_yap_kiymet_oid = doyk.objid) ");

		if (!bagIn.get("ODEME_TARIHI1").toString().equals("")) {
			sqlStr.append("AND trunc(doyk.vade_tarihi) >= TO_DATE(?,'yyyymmdd') ");
			spOut.put("PARAMS", index++, "-1", bagIn.get("ODEME_TARIHI1").toString());
		}

		if (!bagIn.get("ODEME_TARIHI2").toString().equals("")) {
			sqlStr.append("AND trunc(doyk.vade_tarihi) <= TO_DATE(?,'yyyymmdd') ");
			spOut.put("PARAMS", index++, "-1", bagIn.get("ODEME_TARIHI2").toString());
		}

		if (!bagIn.get("ISIN").toString().equals("")) {
			sqlStr.append("AND isin.isin = ? ");
			spOut.put("PARAMS", index++, "-1", bagIn.get("ISIN").toString());
		}

		if (!bagIn.get("IHRACCI_UYE").toString().equals("")) {
			sqlStr.append("AND mbr.mbr_id = ? ");
			spOut.put("PARAMS", index++, "-1", bagIn.get("IHRACCI_UYE").toString());
		}
		sqlStr.append("GROUP BY mbr.mbr_id, ");
		sqlStr.append("isin.isin, ");
		sqlStr.append("doyk.islem_turu, ");
		sqlStr.append("isin.odeme_turu, ");
		sqlStr.append("cur.curr_desc, ");
		sqlStr.append("doyk.vade_tarihi, ");
		sqlStr.append("cur.curr_code, ");
		sqlStr.append("isin.PRIV_PLACEMENT_FLAG, ");
		sqlStr.append("cacc.iban, ");
		sqlStr.append("doyk.REFERANS_NO ");
		sqlStr.append("union all ");
		sqlStr.append("select    ");
		sqlStr.append("mbr.mbr_id ihracci_uye, ");
		sqlStr.append("isin.isin isin, ");
		sqlStr.append("decode (doyk.islem_turu,'I', 'İtfa','K', 'Kupon','E', 'Erken İtfa', 'T', 'Taksitli İtfa','A','Anapara' , 'O','Ek Ödeme' , '')islem_turu, ");
		sqlStr.append("sum (nvl (dob.odeme_tutari, '0')) odeme_tutari, ");
		sqlStr.append("DECODE(isin.ODEME_TURU, 'DE', 'Türk Lirası', cur.curr_desc)odeme_para_birimi, ");
		sqlStr.append("to_char (doyk.vade_tarihi, 'DD/MM/YYYY') odeme_tarihi, ");
		sqlStr.append("sum (dob.isin_nominal_amt) nominal, ");
		sqlStr.append("cacc.iban iban, ");
		sqlStr.append("DECODE (dob.op_stat,'GR', 'Dağıtılmadı','OB', 'Dağıtılmadı','ON', 'Dağıtıldı')dagitim_durumu, ");
		sqlStr.append("DECODE (isin.PRIV_PLACEMENT_FLAG,'E','Tahsisli Satış',");
		sqlStr.append("'H','Halka arz',");
		sqlStr.append("'N','Nitelikli Yatırımcılara Satış' ) AS SATIS_SEKLI, ");
		sqlStr.append("cur.curr_code para_birimi_kodu, ");
		sqlStr.append("doyk.REFERANS_NO REFERANS_NO ");
		sqlStr.append("from dibs_odeme_bilgileri dob, ");
		sqlStr.append("dibs_odeme_yapilacak_kiymet doyk, ");
		sqlStr.append("isins_mics im, ");
		sqlStr.append("isins isin, ");
		sqlStr.append("members mbr, ");
		sqlStr.append("currencies cur, ");
		sqlStr.append("sec_types st, ");
		sqlStr.append("sec_classes sc, ");
		sqlStr.append("corrbank_acc_types cacct, ");
		sqlStr.append("corrbank_accounts cacc ");
		sqlStr.append("where     dob.record_status = 'A' ");
		sqlStr.append("and doyk.record_status = 'A' ");
		sqlStr.append("and im.record_status = 'A' ");
		sqlStr.append("and isin.record_status = 'A' ");
		sqlStr.append("and mbr.record_status = 'A' ");
		sqlStr.append("and st.record_status = 'A' ");
		sqlStr.append("and sc.record_status = 'A' ");
		sqlStr.append("and cacct.record_status = 'A' ");
		sqlStr.append("and cacc.record_status = 'A' ");
		sqlStr.append("and im.curr_code_oid = cacc.curr_code_oid ");
		sqlStr.append("and cacct.objid = cacc.corrbank_acc_type_oid ");
		sqlStr.append("and isin.det_class_code = st.sec_type_code ");
		sqlStr.append("and st.sec_class_code_oid = sc.objid ");
		sqlStr.append("and sc.sec_class_code in ('VR') ");
		sqlStr.append("and cacct.corrbank_acc_type_code='16' ");
		sqlStr.append("and dob.op_stat in ('GR', 'OB', 'ON') ");
		sqlStr.append("and doyk.islem_turu in ('I', 'K', 'E', 'T','A' , 'O') ");
		sqlStr.append("and dob.isin_mic_oid = im.objid ");
		sqlStr.append("and im.isin_oid = isin.objid ");
		sqlStr.append("and im.curr_code_oid = cur.objid ");
		sqlStr.append("and isin.mbr_id_oid = mbr.objid ");
		sqlStr.append("and dob.odeme_yap_kiymet_oid = doyk.objid ");

		if (!bagIn.get("ODEME_TARIHI1").toString().equals("")) {
			sqlStr.append("AND trunc(doyk.vade_tarihi) >= TO_DATE(?,'yyyymmdd') ");
			spOut.put("PARAMS", index++, "-1", bagIn.get("ODEME_TARIHI1").toString());
		}

		if (!bagIn.get("ODEME_TARIHI2").toString().equals("")) {
			sqlStr.append("AND trunc(doyk.vade_tarihi) <= TO_DATE(?,'yyyymmdd') ");
			spOut.put("PARAMS", index++, "-1", bagIn.get("ODEME_TARIHI2").toString());
		}

		if (!bagIn.get("ISIN").toString().equals("")) {
			sqlStr.append("AND isin.isin = ? ");
			spOut.put("PARAMS", index++, "-1", bagIn.get("ISIN").toString());
		}

		if (!bagIn.get("IHRACCI_UYE").toString().equals("")) {
			sqlStr.append("AND mbr.mbr_id = ? ");
			spOut.put("PARAMS", index++, "-1", bagIn.get("IHRACCI_UYE").toString());
		}

		sqlStr.append("group by mbr.mbr_id, ");
		sqlStr.append("isin.isin, ");
		sqlStr.append("doyk.islem_turu, ");
		sqlStr.append("isin.odeme_turu, ");
		sqlStr.append("cur.curr_desc, ");
		sqlStr.append("doyk.vade_tarihi, ");
		sqlStr.append("cur.curr_code, ");
		sqlStr.append("isin.PRIV_PLACEMENT_FLAG, ");
		sqlStr.append("cacc.iban, ");
		sqlStr.append("dob.op_stat, ");
		sqlStr.append("doyk.REFERANS_NO ");

		sqlStr.append("UNION ALL ");
		sqlStr.append("SELECT mbr.mbr_id ihracci_uye, ");
		sqlStr.append("isin.isin isin, ");
		sqlStr.append("DECODE (doyk.islem_turu, ");
		sqlStr.append("'I', 'İtfa', ");
		sqlStr.append("'K', 'Kupon', ");
		sqlStr.append("'E', 'Erken İtfa', ");
		sqlStr.append("'T', 'Taksitli İtfa', ");
		sqlStr.append("'A','Anapara' ,  ");
		sqlStr.append("'O','Ek Ödeme' ,  ");
		sqlStr.append("'') ");
		sqlStr.append("islem_turu, ");
		sqlStr.append("0 odeme_tutari, ");
		sqlStr.append("DECODE (isin.ODEME_TURU, 'DE', 'Türk Lirası', cur.curr_desc) ");
		sqlStr.append("odeme_para_birimi, ");
		sqlStr.append("TO_CHAR (doyk.vade_tarihi, 'DD/MM/YYYY') odeme_tarihi, ");
		sqlStr.append("0 nominal, ");
		sqlStr.append("cacc.iban iban, ");
		sqlStr.append("'Dağıtılmadı' dagitim_durumu, ");
		sqlStr.append("DECODE (isin.PRIV_PLACEMENT_FLAG,'E','Tahsisli Satış',");
		sqlStr.append("'H','Halka arz',");
		sqlStr.append("'N','Nitelikli Yatırımcılara Satış' ) AS SATIS_SEKLI, ");
		sqlStr.append("cur.curr_code para_birimi_kodu, ");
		sqlStr.append("doyk.REFERANS_NO REFERANS_NO ");
		sqlStr.append("FROM dibs_odeme_yapilacak_kiymet doyk, ");
		sqlStr.append("isins_mics im, ");
		sqlStr.append("isins isin, ");
		sqlStr.append("members mbr, ");
		sqlStr.append("currencies cur, ");
		sqlStr.append("sec_types st, ");
		sqlStr.append("sec_classes sc, ");
		sqlStr.append("corrbank_acc_types cacct, ");
		sqlStr.append("corrbank_accounts cacc ");
		sqlStr.append("WHERE  doyk.record_status = 'A' ");
		sqlStr.append("AND im.record_status = 'A' ");
		sqlStr.append("AND isin.record_status = 'A' ");
		sqlStr.append("AND mbr.record_status = 'A' ");
		sqlStr.append("AND st.record_status = 'A' ");
		sqlStr.append("AND sc.record_status = 'A' ");
		sqlStr.append("AND cacct.record_status = 'A' ");
		sqlStr.append("AND cacc.record_status = 'A' ");
		sqlStr.append("AND im.curr_code_oid = cacc.curr_code_oid ");
		sqlStr.append("AND cacct.objid = cacc.corrbank_acc_type_oid ");
		sqlStr.append("AND isin.det_class_code = st.sec_type_code ");
		sqlStr.append("AND st.sec_class_code_oid = sc.objid ");
		sqlStr.append("AND sc.sec_class_code IN ('VR') ");
		sqlStr.append("AND cacct.corrbank_acc_type_code = '16' ");
		sqlStr.append("AND doyk.islem_turu IN ('I', 'K', 'E', 'T','A','O') ");
		sqlStr.append("AND doyk.isin_mic_oid = im.objid ");
		sqlStr.append("AND im.isin_oid = isin.objid ");
		sqlStr.append("AND im.curr_code_oid = cur.objid ");
		sqlStr.append("AND isin.mbr_id_oid = mbr.objid ");
		sqlStr.append("and not exists ");
		sqlStr.append("(select dob.odeme_yap_kiymet_oid ");
		sqlStr.append("from dibs_odeme_bilgileri dob ");
		sqlStr.append("where dob.record_status = 'A' ");
		sqlStr.append("and dob.odeme_yap_kiymet_oid = doyk.objid) ");

		if (!bagIn.get("ODEME_TARIHI1").toString().equals("")) {
			sqlStr.append("AND trunc(doyk.vade_tarihi) >= TO_DATE(?,'yyyymmdd') ");
			spOut.put("PARAMS", index++, "-1", bagIn.get("ODEME_TARIHI1").toString());
		}

		if (!bagIn.get("ODEME_TARIHI2").toString().equals("")) {
			sqlStr.append("AND trunc(doyk.vade_tarihi) <= TO_DATE(?,'yyyymmdd') ");
			spOut.put("PARAMS", index++, "-1", bagIn.get("ODEME_TARIHI2").toString());
		}

		if (!bagIn.get("ISIN").toString().equals("")) {
			sqlStr.append("AND isin.isin = ? ");
			spOut.put("PARAMS", index++, "-1", bagIn.get("ISIN").toString());
		}

		if (!bagIn.get("IHRACCI_UYE").toString().equals("")) {
			sqlStr.append("AND mbr.mbr_id = ? ");
			spOut.put("PARAMS", index++, "-1", bagIn.get("IHRACCI_UYE").toString());
		}
		sqlStr.append("GROUP BY mbr.mbr_id, ");
		sqlStr.append("isin.isin, ");
		sqlStr.append("doyk.islem_turu, ");
		sqlStr.append("isin.odeme_turu, ");
		sqlStr.append("cur.curr_desc, ");
		sqlStr.append("isin.PRIV_PLACEMENT_FLAG, ");
		sqlStr.append("doyk.vade_tarihi, ");
		sqlStr.append("cur.curr_code, ");
		sqlStr.append("cacc.iban, ");
		sqlStr.append("doyk.REFERANS_NO ");
		sqlStr.append("union all ");
		sqlStr.append("select                    ");
		sqlStr.append("mbr.mbr_id ihracci_uye, ");
		sqlStr.append("isin.isin isin, ");
		sqlStr.append("decode (doyk.islem_turu,'I', 'İtfa','K', 'Kupon','E', 'Erken İtfa', 'T', 'Taksitli İtfa','A','Anapara' ,'O','Ek Ödeme', '')islem_turu, ");
		sqlStr.append("sum (nvl (dob.odeme_tutari, '0')) odeme_tutari, ");
		sqlStr.append("DECODE(isin.ODEME_TURU, 'DE', 'Türk Lirası', cur.curr_desc)odeme_para_birimi, ");
		sqlStr.append("to_char (doyk.vade_tarihi, 'DD/MM/YYYY') odeme_tarihi, ");
		sqlStr.append("sum (dob.isin_nominal_amt) nominal, ");
		sqlStr.append("cacc.iban iban, ");
		sqlStr.append("DECODE (dob.op_stat,'GR', 'Dağıtılmadı','OB', 'Dağıtılmadı','ON', 'Dağıtıldı')dagitim_durumu, ");
		sqlStr.append("DECODE (isin.PRIV_PLACEMENT_FLAG,'E','Tahsisli Satış',");
		sqlStr.append("'H','Halka arz',");
		sqlStr.append("'N','Nitelikli Yatırımcılara Satış' ) AS SATIS_SEKLI, ");
		sqlStr.append("cur.curr_code para_birimi_kodu, ");
		sqlStr.append("doyk.REFERANS_NO REFERANS_NO ");
		sqlStr.append("from dibs_odeme_bilgileri dob, ");
		sqlStr.append("dibs_odeme_yapilacak_kiymet doyk, ");
		sqlStr.append("isins_mics im, ");
		sqlStr.append("isins isin, ");
		sqlStr.append("members mbr, ");
		sqlStr.append("currencies cur, ");
		sqlStr.append("sec_types st, ");
		sqlStr.append("sec_classes sc, ");
		sqlStr.append("corrbank_acc_types cacct, ");
		sqlStr.append("corrbank_accounts cacc ");
		sqlStr.append("where     dob.record_status = 'A' ");
		sqlStr.append("and doyk.record_status = 'A' ");
		sqlStr.append("and im.record_status = 'A' ");
		sqlStr.append("and isin.record_status = 'A' ");
		sqlStr.append("and mbr.record_status = 'A' ");
		sqlStr.append("and st.record_status = 'A' ");
		sqlStr.append("and sc.record_status = 'A' ");
		sqlStr.append("and cacct.record_status = 'A' ");
		sqlStr.append("and cacc.record_status = 'A' ");
		sqlStr.append(
				"and  DECODE (isin.ODEME_TURU, 'DE', (select objid from currencies  where curr_code = 'TRY' and record_status='A'), cur.objid ) =cacc.curr_code_oid ");
		sqlStr.append("and cacct.objid = cacc.corrbank_acc_type_oid ");
		sqlStr.append("and isin.det_class_code = st.sec_type_code ");
		sqlStr.append("and st.sec_class_code_oid = sc.objid ");
		sqlStr.append("and sc.sec_class_code in ('Fon') ");
		sqlStr.append("and cacct.corrbank_acc_type_code='19' ");
		sqlStr.append("and dob.op_stat in ('GR', 'OB', 'ON') ");
		sqlStr.append("and doyk.islem_turu in ('I', 'K', 'E', 'T','A', 'O') ");
		sqlStr.append("and dob.isin_mic_oid = im.objid ");
		sqlStr.append("and im.isin_oid = isin.objid ");
		sqlStr.append("and im.curr_code_oid = cur.objid ");
		sqlStr.append("and isin.mbr_id_oid = mbr.objid ");
		sqlStr.append("and dob.odeme_yap_kiymet_oid = doyk.objid ");

		if (!bagIn.get("ODEME_TARIHI1").toString().equals("")) {
			sqlStr.append("AND trunc(doyk.vade_tarihi) >= TO_DATE(?,'yyyymmdd') ");
			spOut.put("PARAMS", index++, "-1", bagIn.get("ODEME_TARIHI1").toString());
		}

		if (!bagIn.get("ODEME_TARIHI2").toString().equals("")) {
			sqlStr.append("AND trunc(doyk.vade_tarihi) <= TO_DATE(?,'yyyymmdd') ");
			spOut.put("PARAMS", index++, "-1", bagIn.get("ODEME_TARIHI2").toString());
		}

		if (!bagIn.get("ISIN").toString().equals("")) {
			sqlStr.append("AND isin.isin = ? ");
			spOut.put("PARAMS", index++, "-1", bagIn.get("ISIN").toString());
		}

		if (!bagIn.get("IHRACCI_UYE").toString().equals("")) {
			sqlStr.append("AND mbr.mbr_id = ? ");
			spOut.put("PARAMS", index++, "-1", bagIn.get("IHRACCI_UYE").toString());
		}
		sqlStr.append("group by mbr.mbr_id, ");
		sqlStr.append("isin.isin, ");
		sqlStr.append("doyk.islem_turu, ");
		sqlStr.append("isin.odeme_turu, ");
		sqlStr.append("cur.curr_desc, ");
		sqlStr.append("isin.PRIV_PLACEMENT_FLAG, ");
		sqlStr.append("doyk.vade_tarihi, ");
		sqlStr.append("cur.curr_code, ");
		sqlStr.append("cacc.iban, ");
		sqlStr.append("dob.op_stat, ");
		sqlStr.append("doyk.REFERANS_NO ");
		sqlStr.append(") a ");
		sqlStr.append("order by a.ihracci_uye, ");
		sqlStr.append("to_date(a.odeme_tarihi,'DD/MM/YYYY'), ");
		sqlStr.append("a.islem_turu, ");
		sqlStr.append("a.isin, ");
		sqlStr.append("a.odeme_tutari, ");
		sqlStr.append("a.odeme_para_birimi, ");
		sqlStr.append("a.nominal, ");
		sqlStr.append("a.REFERANS_NO ");

		spOut.put("SQL_STR", sqlStr.toString());
		return spOut;
	}
}
