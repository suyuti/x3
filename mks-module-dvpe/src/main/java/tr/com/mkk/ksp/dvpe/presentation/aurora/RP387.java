package tr.com.mkk.ksp.dvpe.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;

/**
 * Java class to produce the report SQL for RP387 report.
 * 
 * @author scelik
 */
public class RP387 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws CSException, KSPException {
		SP sqlSp = new SP();
		try {
			String islemTarihi1 = bagIn.get("ISLEM_TARIHI1").toString();
			String islemTarihi2 = bagIn.get("ISLEM_TARIHI2").toString();
			String takasaTanımlayanUye = bagIn.get("TAKASA_TANIMLAYAN_UYE").toString();
			String mic = bagIn.get("MIC").toString();
			String isin = bagIn.get("ISIN").toString();
			String ekTanim = bagIn.get("EK_TANIM").toString();
			String sozlesmeNo = bagIn.get("SOZLESME_NUMARASI").toString();
			String gerceklesmeDurumu = bagIn.get("GERCEKLESME_DURUMU").toString();
			String hesapNo = bagIn.get("HESAP_NO").toString();

			StringBuilder sqlStr = new StringBuilder("");

			sqlStr.append(" /* RP387 Takasa Tanımlı Şartlı Virman Raporu */ ");

			sqlStr.append("SELECT ");
			sqlStr.append("sozlesme_numarasi, ");
			sqlStr.append("islem_tarihi, ");
			sqlStr.append(" kiymet_borclusu, ");
			sqlStr.append(" borclu_hesap, ");
			sqlStr.append(" kiymet_alacaklisi, ");
			sqlStr.append("alacakli_hesap, ");
			sqlStr.append(" mic, ");
			sqlStr.append(" isin, ");
			sqlStr.append(" ek_tanim, ");
			sqlStr.append(" adet, ");
			sqlStr.append(" takasa_tanımlayan_uye, ");
			sqlStr.append(" takasa_tanımlı_adet, ");
			sqlStr.append(" gerceklesme_durumu, ");
			sqlStr.append("net_takas_giden_gelen ");
			sqlStr.append("FROM ( ");
			sqlStr.append("SELECT ");
			sqlStr.append("distinct dc.dvp_contractno sozlesme_numarasi, ");
			sqlStr.append("concat(concat(TO_CHAR(mes.received_date,'DD/MM/YYYY'),' '), mes.received_time)  islem_tarihi, ");
			sqlStr.append("m1.mbr_id kiymet_borclusu, ");
			sqlStr.append("aim1.mbr_acc_no borclu_hesap, ");
			sqlStr.append("m2.mbr_id kiymet_alacaklisi, ");
			sqlStr.append("aim2.mbr_acc_no alacakli_hesap, ");
			sqlStr.append("mic.mic mic, ");
			sqlStr.append("i.isin isin, ");
			sqlStr.append("sad.add_def_code ek_tanim, ");
			sqlStr.append("dc.dvp_amount adet, ");
			sqlStr.append("m3.mbr_id takasa_tanımlayan_uye, ");
			sqlStr.append("dcc.clrd_amount takasa_tanımlı_adet, ");
			sqlStr.append("decode(dc.dvp_op_stat,'KO','Bekleyen','OK','Gerçekleşti','IP','İptal','SL','İptal' ) gerceklesme_durumu, ");
			sqlStr.append("case ");
			sqlStr.append("when dcc.clrd_mbr_id_oid = dc.sdr_mbr_id_oid then 'Gelen' ");
			sqlStr.append("when dcc.clrd_mbr_id_oid = dc.rcv_mbr_id_oid then 'Giden' ");
			sqlStr.append("else '' ");
			sqlStr.append("end ");
			sqlStr.append("net_takas_giden_gelen ");
			sqlStr.append("from dvp_clrd_contracts dcc, ");
			sqlStr.append("dvp_contracts dc, ");
			sqlStr.append("messages mes, ");
			sqlStr.append("msg_functions msg, ");
			sqlStr.append("accs_in_mbrs aim1, ");
			sqlStr.append("accs_in_mbrs aim2, ");
			sqlStr.append("isins_mics im, ");
			sqlStr.append("isins i, ");
			sqlStr.append("mics mic, ");
			sqlStr.append("members m1, ");
			sqlStr.append("members m2, ");
			sqlStr.append("members m3, ");
			sqlStr.append("sec_additional_defs sad ");
			sqlStr.append("where dc.record_status = 'A' ");
			sqlStr.append("and mes.record_status = 'A' ");
			sqlStr.append("and msg.record_status = 'A' ");
			sqlStr.append("and aim1.record_status = 'A' ");
			sqlStr.append("and aim2.record_status = 'A' ");
			sqlStr.append("and im.record_status = 'A' ");
			sqlStr.append("and i.record_status = 'A' ");
			sqlStr.append("and mic.record_status = 'A' ");
			sqlStr.append("and m1.record_status = 'A' ");
			sqlStr.append("and m2.record_status = 'A' ");
			sqlStr.append("and m3.record_status = 'A' ");
			sqlStr.append("and sad.record_status = 'A' ");
			sqlStr.append("and dc.add_def_code_oid = sad.objid ");
			sqlStr.append("and dc.sdr_mbr_id_oid = m1.objid ");
			sqlStr.append("and dc.rcv_mbr_id_oid = m2.objid ");
			sqlStr.append("and dcc.clrd_mbr_id_oid = m3.objid ");
			sqlStr.append("and dc.sdr_acc_id_oid = aim1.csd_acc_id_oid ");
			sqlStr.append("and dc.rcv_acc_id_oid = aim2.csd_acc_id_oid ");
			sqlStr.append("and dc.objid = dcc.dvp_contractno_oid ");
			sqlStr.append("and dc.isin_mic_oid = im.objid ");
			sqlStr.append("and dcc.msg_id_oid = mes.objid ");
			sqlStr.append("and im.isin_oid = i.objid ");
			sqlStr.append("and im.mic_oid = mic.objid ");
			sqlStr.append("and m3.objid = m1.objid ");

			if (!islemTarihi1.equals("")) {
				sqlStr.append(" AND mes.received_date >=TO_DATE(?,'YYYYMMDD') ");
				sqlSp.put("PARAMS", sqlSp.getSize("PARAMS"), "-1", islemTarihi1);
			}

			if (!islemTarihi2.equals("")) {
				sqlStr.append(" AND mes.received_date <=TO_DATE(?,'YYYYMMDD') ");
				sqlSp.put("PARAMS", sqlSp.getSize("PARAMS"), "-1", islemTarihi2);
			}

			if (!takasaTanımlayanUye.equals("")) {
				sqlStr.append(" AND m3.mbr_id=?  ");
				sqlSp.put("PARAMS", sqlSp.getSize("PARAMS"), "-1", takasaTanımlayanUye);
			}
			if (!hesapNo.equals("")) {
				sqlStr.append(" AND aim1.mbr_acc_no = ?  ");
				sqlSp.put("PARAMS", sqlSp.getSize("PARAMS"), "-1", hesapNo);
			}

			if (!mic.equals("")) {
				sqlStr.append(" AND mic.mic=?  ");
				sqlSp.put("PARAMS", sqlSp.getSize("PARAMS"), "-1", mic);
			}

			if (!isin.equals("")) {
				sqlStr.append(" AND i.isin=?  ");
				sqlSp.put("PARAMS", sqlSp.getSize("PARAMS"), "-1", isin);
			}

			if (!ekTanim.equals("")) {
				sqlStr.append(" AND sad.add_def_code=?  ");
				sqlSp.put("PARAMS", sqlSp.getSize("PARAMS"), "-1", ekTanim);
			}

			if (!sozlesmeNo.equals("")) {
				sqlStr.append(" AND dc.dvp_contractno=?  ");
				sqlSp.put("PARAMS", sqlSp.getSize("PARAMS"), "-1", sozlesmeNo);
			}

			if (gerceklesmeDurumu.equals("OK")) {
				sqlStr.append(" AND dc.dvp_op_stat='OK' ");
			}
			else if (gerceklesmeDurumu.equals("KO")) {
				sqlStr.append(" AND dc.dvp_op_stat = 'KO'  ");
			}
			else if (gerceklesmeDurumu.equals("SL")) {
				sqlStr.append(" AND dc.dvp_op_stat in ('SL', 'IP') ");
			}

			sqlStr.append("UNION ALL ");
			sqlStr.append("SELECT ");
			sqlStr.append("distinct dc.dvp_contractno sozlesme_numarasi, ");
			sqlStr.append("concat(concat(TO_CHAR(mes.received_date,'DD/MM/YYYY'),' '), mes.received_time)  islem_tarihi, ");
			sqlStr.append("m1.mbr_id kiymet_borclusu, ");
			sqlStr.append("aim1.mbr_acc_no borclu_hesap, ");
			sqlStr.append("m2.mbr_id kiymet_alacaklisi, ");
			sqlStr.append("aim2.mbr_acc_no alacakli_hesap, ");
			sqlStr.append("mic.mic mic, ");
			sqlStr.append("i.isin isin, ");
			sqlStr.append("sad.add_def_code ek_tanim, ");
			sqlStr.append("dc.dvp_amount adet, ");
			sqlStr.append("m3.mbr_id takasa_tanımlayan_uye, ");
			sqlStr.append("dcc.clrd_amount takasa_tanımlı_adet, ");
			sqlStr.append("decode (dc.dvp_op_stat, 'KO','Bekleyen', 'OK','Gerçekleşti', 'IP','İptal', 'SL','İptal' ) gerceklesme_durumu, ");
			sqlStr.append("case ");
			sqlStr.append("when dcc.clrd_mbr_id_oid = dc.sdr_mbr_id_oid then 'Gelen' ");
			sqlStr.append("when dcc.clrd_mbr_id_oid = dc.rcv_mbr_id_oid then 'Giden' ");
			sqlStr.append("else '' ");
			sqlStr.append("end ");
			sqlStr.append("net_takas_giden_gelen ");
			sqlStr.append("from dvp_clrd_contracts dcc, ");
			sqlStr.append("dvp_contracts dc, ");
			sqlStr.append("messages mes, ");
			sqlStr.append("msg_functions msg, ");
			sqlStr.append("accs_in_mbrs aim1, ");
			sqlStr.append("accs_in_mbrs aim2, ");
			sqlStr.append("isins_mics im, ");
			sqlStr.append("isins i, ");
			sqlStr.append("mics mic, ");
			sqlStr.append("members m1, ");
			sqlStr.append("members m2, ");
			sqlStr.append("members m3, ");
			sqlStr.append("sec_additional_defs sad ");
			sqlStr.append("where dc.record_status = 'A' ");
			sqlStr.append("and mes.record_status = 'A' ");
			sqlStr.append("and msg.record_status = 'A' ");
			sqlStr.append("and aim1.record_status = 'A' ");
			sqlStr.append("and aim2.record_status = 'A' ");
			sqlStr.append("and im.record_status = 'A' ");
			sqlStr.append("and i.record_status = 'A' ");
			sqlStr.append("and mic.record_status = 'A' ");
			sqlStr.append("and m1.record_status = 'A' ");
			sqlStr.append("and m2.record_status = 'A' ");
			sqlStr.append("and m3.record_status = 'A' ");
			sqlStr.append("and sad.record_status = 'A' ");
			sqlStr.append("and dc.add_def_code_oid = sad.objid ");
			sqlStr.append("and dc.sdr_mbr_id_oid = m1.objid ");
			sqlStr.append("and dc.rcv_mbr_id_oid = m2.objid ");
			sqlStr.append("and dcc.clrd_mbr_id_oid = m3.objid ");
			sqlStr.append("and dc.sdr_acc_id_oid = aim1.csd_acc_id_oid ");
			sqlStr.append("and dc.rcv_acc_id_oid = aim2.csd_acc_id_oid ");
			sqlStr.append("and dc.objid = dcc.dvp_contractno_oid ");
			sqlStr.append("and dc.isin_mic_oid = im.objid ");
			sqlStr.append("and dcc.msg_id_oid = mes.objid ");
			sqlStr.append("and im.isin_oid = i.objid ");
			sqlStr.append("and im.mic_oid = mic.objid ");
			sqlStr.append("and m3.objid = m2.objid ");

			if (!islemTarihi1.equals("")) {
				sqlStr.append(" AND mes.received_date >=TO_DATE(?,'YYYYMMDD') ");
				sqlSp.put("PARAMS", sqlSp.getSize("PARAMS"), "-1", islemTarihi1);
			}

			if (!islemTarihi2.equals("")) {
				sqlStr.append(" AND mes.received_date <=TO_DATE(?,'YYYYMMDD') ");
				sqlSp.put("PARAMS", sqlSp.getSize("PARAMS"), "-1", islemTarihi2);
			}

			if (!takasaTanımlayanUye.equals("")) {
				sqlStr.append(" AND m3.mbr_id=?  ");
				sqlSp.put("PARAMS", sqlSp.getSize("PARAMS"), "-1", takasaTanımlayanUye);
			}

			if (!hesapNo.equals("")) {
				sqlStr.append(" AND aim2.mbr_acc_no = ?  ");
				sqlSp.put("PARAMS", sqlSp.getSize("PARAMS"), "-1", hesapNo);
			}

			if (!mic.equals("")) {
				sqlStr.append(" AND mic.mic=?  ");
				sqlSp.put("PARAMS", sqlSp.getSize("PARAMS"), "-1", mic);
			}

			if (!isin.equals("")) {
				sqlStr.append(" AND i.isin=?  ");
				sqlSp.put("PARAMS", sqlSp.getSize("PARAMS"), "-1", isin);
			}

			if (!ekTanim.equals("")) {
				sqlStr.append(" AND sad.add_def_code=?  ");
				sqlSp.put("PARAMS", sqlSp.getSize("PARAMS"), "-1", ekTanim);
			}

			if (!sozlesmeNo.equals("")) {
				sqlStr.append(" AND dc.dvp_contractno=?  ");
				sqlSp.put("PARAMS", sqlSp.getSize("PARAMS"), "-1", sozlesmeNo);
			}

			if (gerceklesmeDurumu.equals("OK")) {
				sqlStr.append(" AND dc.dvp_op_stat='OK' ");
			}
			else if (gerceklesmeDurumu.equals("KO")) {
				sqlStr.append(" AND dc.dvp_op_stat = 'KO'  ");
			}
			else if (gerceklesmeDurumu.equals("SL")) {
				sqlStr.append(" AND dc.dvp_op_stat in ('SL', 'IP') ");
			}

			sqlStr.append(" ) ORDER BY islem_tarihi , sozlesme_numarasi ");

			sqlSp.put("SQL_STR", sqlStr.toString());

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return sqlSp;
	}
}
