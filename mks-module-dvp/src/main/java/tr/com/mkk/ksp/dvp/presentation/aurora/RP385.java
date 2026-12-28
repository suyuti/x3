/*
 * Created on 07.Haz.2004
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.dvp.presentation.aurora;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.dvp.internal.DVPConstants;

/**
 * 
 * @author aaytar
 * 
 */
public class RP385 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws Exception {

		SP sqlSp = new SP();
		int index = 0;
		StringBuilder strSql = new StringBuilder();
		String date1 = bagIn.get("DATE1").toString();
		String date2 = bagIn.get("DATE2").toString();
		String sdrMbrId = bagIn.get("SDR_MBR_ID").toString();
		String sdrMbrAccNo = bagIn.get("SDR_MBR_ACC_NO").toString();
		String rcvMbrId = bagIn.get("RCV_MBR_ID").toString();
		String rcvMbrAccNo = bagIn.get("RCV_MBR_ACC_NO").toString();
		String mic = bagIn.get("MIC").toString();
		String isin = bagIn.get("ISIN").toString();
		String addDefCode = bagIn.get("ADD_DEF_CODE").toString();
		String contractNo = bagIn.get("CONTRACT_NO").toString();
		String islemTipi = bagIn.get("ISLEM_TIPI").toString();
		String durumKodu = bagIn.get("DURUM_KODU").toString();
		String valorDate1 = bagIn.get("VALOR_DATE1").toString();
		String valorDate2 = bagIn.get("VALOR_DATE2").toString();

		if (StringUtils.equals(islemTipi, DVPConstants.PROCESS_TYPE_CHAIN)) {
			strSql.append(" 	SELECT distinct to_char(mes.received_date, 'yyyyMMdd') islem_tarihi,	 ");
			strSql.append(" 	       nmd.dvp_contractno sozlesme_no,	 ");
			strSql.append(" 	       'Zincir' islem_tipi,	 ");
			strSql.append(" 	       nmd.sdr_mbr gonderen_uye,	 ");
			strSql.append(" 	       nmd.sdr_acc gonderen_hesap,	 ");
			strSql.append(" 	       nmd.rcv_mbr alan_uye,	 ");
			strSql.append(" 	       nmd.rcv_acc alan_hesap,	 ");
			strSql.append(" 	       mic.mic mic,	 ");
			strSql.append(" 	       nmd.isin isin,	 ");
			strSql.append(" 	       nmd.add_def_code ek_tanim,	 ");
			strSql.append(" 	       nmd.dvp_amount adet,	 ");
			strSql.append(" 	       dc.trans_amount gerceklesen_adet,	 ");
			strSql.append(" 	       DECODE(dc.IS_PIECE_BLOCKAGE,'Y','Evet','N','Hayır') PARCALI_TAKAS ,	 ");
			strSql.append(" 	       ec.error_desc hata_aciklamasi,	 ");
			strSql.append(" 	       DECODE(dc.dvp_op_stat,'KO','Bekleyen','OK','Gerçekleşti','IP','İptal','SL','İptal' )durum_kodu,	 ");
			strSql.append(" 	       TO_CHAR (dc.valor_date , 'dd/MM/YYYY')valor_tarihi	 ");
			strSql.append(" 	  FROM bistech_msg_details nmd,	 ");
			strSql.append(" 	       dvp_chained_contracts dcc,	 ");
			strSql.append(" 	       dvp_contracts dc,	 ");
			strSql.append(" 	       messages mes,	 ");
			strSql.append(" 	       msg_functions msg,	 ");
			strSql.append(" 	       accs_in_mbrs aim,	 ");
			strSql.append(" 	       error_codes ec,	 ");
			strSql.append(" 	       isins_mics im,	 ");
			strSql.append(" 	       isins i,	 ");
			strSql.append(" 	       mics mic	 ");
			strSql.append(" 	WHERE     nmd.record_status = 'A'	 ");
			strSql.append(" 	       AND dc.record_status = 'A'	 ");
			strSql.append(" 	       AND mes.record_status = 'A'	 ");
			strSql.append(" 	       AND msg.record_status = 'A'	 ");
			strSql.append(" 	       AND aim.record_status = 'A'	 ");
			strSql.append(" 	       AND ec.record_status = 'A'	 ");
			strSql.append(" 	       AND im.record_status = 'A'	 ");
			strSql.append(" 	       AND i.record_status = 'A'	 ");
			strSql.append(" 	       AND mic.record_status = 'A'	 ");
			strSql.append(" 	       AND nmd.dvp_contractno = dc.dvp_contractno	 ");
			strSql.append(" 	       AND dc.objid = dcc.dvp_contractno_oid	 ");
			strSql.append(" 	       AND dcc.msg_id_oid = mes.objid	 ");
			strSql.append(" 	       AND msg.objid = nmd.msg_function_oid	 ");
			strSql.append(" 	       AND dcc.def_acc_no_oid = aim.csd_acc_id_oid	 ");
			strSql.append(" 	       AND nmd.error_code_oid = ec.objid	 ");
			strSql.append(" 	       AND nmd.isin = i.isin	 ");
			strSql.append(" 	       AND im.isin_oid = i.objid	 ");
			strSql.append(" 	       AND im.mic_oid = mic.objid	 ");

			if (bagIn.existsBagKey("HATA_DURUMU") && bagIn.get("HATA_DURUMU").toString().equals("E"))
				strSql.append(" 	       AND ec.ERROR_CODE NOT IN	 ('0000')	 ");
			else
				strSql.append(" 	       AND ec.ERROR_CODE IN	('0000')	");

			if (StringUtils.isNotEmpty(date1)) {
				strSql.append("  AND mes.received_date >= TO_DATE(?,'YYYYMMDD') ");
				sqlSp.put("PARAMS", index, "-1", date1);
				index++;
			}
			if (StringUtils.isNotEmpty(date2)) {
				strSql.append("  AND mes.received_date <= TO_DATE(?,'YYYYMMDD') ");
				sqlSp.put("PARAMS", index, "-1", date2);
				index++;
			}
			if (StringUtils.isNotEmpty(sdrMbrId)) {
				strSql.append(" AND  nmd.sdr_mbr = ? ");
				sqlSp.put("PARAMS", index, "-1", sdrMbrId);
				index++;
			}
			if (StringUtils.isNotEmpty(sdrMbrAccNo)) {
				strSql.append(" AND nmd.sdr_acc = ? ");
				sqlSp.put("PARAMS", index, "-1", sdrMbrAccNo);
				index++;
			}
			if (StringUtils.isNotEmpty(rcvMbrId)) {
				strSql.append(" AND nmd.rcv_mbr = ? ");
				sqlSp.put("PARAMS", index, "-1", rcvMbrId);
				index++;
			}
			if (StringUtils.isNotEmpty(rcvMbrAccNo)) {
				strSql.append(" AND nmd.rcv_acc = ? ");
				sqlSp.put("PARAMS", index, "-1", rcvMbrAccNo);
				index++;
			}
			if (StringUtils.isNotEmpty(contractNo)) {
				strSql.append(" AND nmd.dvp_contractno = ? ");
				sqlSp.put("PARAMS", index, "-1", contractNo);
				index++;
			}
			if (StringUtils.isNotEmpty(mic)) {
				strSql.append(" AND mic.mic = ?  ");
				sqlSp.put("PARAMS", index, "-1", mic);
				index++;
			}
			if (StringUtils.isNotEmpty(isin)) {
				strSql.append(" AND  nmd.isin = ? ");
				sqlSp.put("PARAMS", index, "-1", isin);
				index++;
			}

			if (StringUtils.isNotEmpty(addDefCode)) {
				strSql.append("  AND  nmd.add_def_code = ? ");
				sqlSp.put("PARAMS", index, "-1", addDefCode);
				index++;
			}
			if (StringUtils.isNotEmpty(durumKodu)) {
				if (StringUtils.equals(durumKodu, KSPConstants.ORDER_STATUE_CANCEL))
					strSql.append("  AND  dc.dvp_op_stat in ('IP','SL') ");
				else {
					strSql.append("  AND  dc.dvp_op_stat = ? ");
					sqlSp.put("PARAMS", index, "-1", durumKodu);
					index++;
				}
			}
			if (StringUtils.isNotEmpty(valorDate1)) {
				strSql.append("  AND  dc.valor_date >= TO_DATE(?,'YYYYMMDD') ");
				sqlSp.put("PARAMS", index, "-1", valorDate1);
				index++;
			}
			if (StringUtils.isNotEmpty(valorDate2)) {
				strSql.append("  AND  dc.valor_date <= TO_DATE(?,'YYYYMMDD') ");
				sqlSp.put("PARAMS", index, "-1", valorDate2);
				index++;
			}

		}
		else if (StringUtils.equals(islemTipi, DVPConstants.PROCESS_TYPE_TTSV)) {

			strSql.append(" 	SELECT to_char(mes.received_date, 'yyyyMMdd') islem_tarihi,	 ");
			strSql.append(" 	       dc.dvp_contractno sozlesme_no,	 ");
			strSql.append(" 	       'TTŞV' islem_tipi,	 ");
			strSql.append(" 	       m1.mbr_id gonderen_uye,	 ");
			strSql.append(" 	       aim1.mbr_acc_no gonderen_hesap,	 ");
			strSql.append(" 	       m2.mbr_id alan_uye,	 ");
			strSql.append(" 	       aim2.mbr_acc_no alan_hesap,	 ");
			strSql.append(" 	       mic.mic mic,	 ");
			strSql.append(" 	       i.isin isin,	 ");
			strSql.append(" 	       sad.add_def_code ek_tanim,	 ");
			strSql.append(" 	       dc.dvp_amount adet,	 ");
			strSql.append(" 	       dc.trans_amount gerceklesen_adet,	 ");
			strSql.append(" 	       DECODE(dc.IS_PIECE_BLOCKAGE,'Y','Evet','N','Hayır') PARCALI_TAKAS ,	 ");
			strSql.append(" 	       '' hata_aciklamasi,	 ");
			strSql.append(" 	       DECODE(dc.dvp_op_stat,'KO','Bekleyen','OK','Gerçekleşti','IP','İptal','SL','İptal' )durum_kodu,	 ");
			strSql.append(" 	       TO_CHAR (dc.valor_date , 'dd/MM/YYYY')valor_tarihi	 ");
			strSql.append(" 	  FROM dvp_clrd_contracts dcc,	 ");
			strSql.append(" 	       dvp_contracts dc,	 ");
			strSql.append(" 	       messages mes,	 ");
			strSql.append(" 	       accs_in_mbrs aim1,	 ");
			strSql.append(" 	       accs_in_mbrs aim2,	 ");
			strSql.append(" 	       isins_mics im,	 ");
			strSql.append(" 	       isins i,	 ");
			strSql.append(" 	       mics mic,	 ");
			strSql.append(" 	       members m1,	 ");
			strSql.append(" 	       members m2,	 ");
			strSql.append(" 	       sec_additional_defs sad	 ");
			strSql.append(" 	   WHERE   dc.record_status = 'A'	 ");
			strSql.append(" 	       AND mes.record_status = 'A'	 ");
			strSql.append(" 	       AND aim1.record_status = 'A'	 ");
			strSql.append(" 	       AND aim2.record_status = 'A'	 ");
			strSql.append(" 	       AND im.record_status = 'A'	 ");
			strSql.append(" 	       AND i.record_status = 'A'	 ");
			strSql.append(" 	       AND mic.record_status = 'A'	 ");
			strSql.append(" 	       AND m1.record_status = 'A'	 ");
			strSql.append(" 	       AND m2.record_status = 'A'	 ");
			strSql.append(" 	       AND sad.record_status = 'A'	 ");
			strSql.append(" 	       AND dc.add_def_code_oid = sad.objid	 ");
			strSql.append(" 	       AND dc.sdr_mbr_id_oid = m1.objid	 ");
			strSql.append(" 	       AND dc.rcv_mbr_id_oid = m2.objid	 ");
			strSql.append(" 	       AND dc.sdr_acc_id_oid = aim1.csd_acc_id_oid	 ");
			strSql.append(" 	       AND dc.rcv_acc_id_oid = aim2.csd_acc_id_oid	 ");
			strSql.append(" 	       AND dc.objid = dcc.dvp_contractno_oid	 ");
			strSql.append(" 	       AND dc.isin_mic_oid = im.objid	 ");
			strSql.append(" 	       AND dcc.msg_id_oid = mes.objid	 ");
			strSql.append(" 	       AND im.isin_oid = i.objid	 ");
			strSql.append(" 	       AND im.mic_oid = mic.objid	 ");

			if (StringUtils.isNotEmpty(date1)) {
				strSql.append("  AND mes.received_date >= TO_DATE(?,'YYYYMMDD') ");
				sqlSp.put("PARAMS", index, "-1", date1);
				index++;
			}
			if (StringUtils.isNotEmpty(date1)) {
				strSql.append("  AND mes.received_date <= TO_DATE(?,'YYYYMMDD') ");
				sqlSp.put("PARAMS", index, "-1", date2);
				index++;
			}
			if (StringUtils.isNotEmpty(sdrMbrId)) {
				strSql.append(" AND  m1.mbr_id = ? ");
				sqlSp.put("PARAMS", index, "-1", sdrMbrId);
				index++;
			}
			if (StringUtils.isNotEmpty(sdrMbrAccNo)) {
				strSql.append(" AND aim1.mbr_acc_no = ? ");
				sqlSp.put("PARAMS", index, "-1", sdrMbrAccNo);
				index++;
			}
			if (StringUtils.isNotEmpty(rcvMbrId)) {
				strSql.append(" AND m2.mbr_id = ? ");
				sqlSp.put("PARAMS", index, "-1", rcvMbrId);
				index++;
			}
			if (StringUtils.isNotEmpty(rcvMbrAccNo)) {
				strSql.append(" AND aim2.mbr_acc_no = ? ");
				sqlSp.put("PARAMS", index, "-1", rcvMbrAccNo);
				index++;
			}
			if (StringUtils.isNotEmpty(contractNo)) {
				strSql.append(" AND dc.dvp_contractno = ? ");
				sqlSp.put("PARAMS", index, "-1", contractNo);
				index++;
			}
			if (StringUtils.isNotEmpty(mic)) {
				strSql.append(" AND mic.mic = ?  ");
				sqlSp.put("PARAMS", index, "-1", mic);
				index++;
			}
			if (StringUtils.isNotEmpty(isin)) {
				strSql.append(" AND  i.isin = ? ");
				sqlSp.put("PARAMS", index, "-1", isin);
				index++;
			}

			if (StringUtils.isNotEmpty(addDefCode)) {
				strSql.append("  AND  sad.add_def_code = ? ");
				sqlSp.put("PARAMS", index, "-1", addDefCode);
				index++;
			}

			if (StringUtils.isNotEmpty(durumKodu)) {
				if (StringUtils.equals(durumKodu, KSPConstants.ORDER_STATUE_CANCEL))
					strSql.append("  AND  dc.dvp_op_stat in ('IP','SL') ");
				else {
					strSql.append("  AND  dc.dvp_op_stat = ? ");
					sqlSp.put("PARAMS", index, "-1", durumKodu);
					index++;
				}
			}
			if (StringUtils.isNotEmpty(valorDate1)) {
				strSql.append("  AND  dc.valor_date >= TO_DATE(?,'YYYYMMDD') ");
				sqlSp.put("PARAMS", index, "-1", valorDate1);
				index++;
			}
			if (StringUtils.isNotEmpty(valorDate2)) {
				strSql.append("  AND  dc.valor_date <= TO_DATE(?,'YYYYMMDD') ");
				sqlSp.put("PARAMS", index, "-1", valorDate2);
				index++;
			}
		}
		else if (StringUtils.equals(islemTipi, DVPConstants.PROCESS_TYPE_SV)) {
			strSql.append(" 	SELECT to_char( mes.received_date, 'yyyyMMdd')  islem_tarihi,	 ");
			strSql.append(" 	       dc.dvp_contractno sozlesme_no,	 ");
			strSql.append(" 	       'ŞV' islem_tipi,	 ");
			strSql.append(" 	       m1.mbr_id gonderen_uye,	 ");
			strSql.append(" 	       aim1.mbr_acc_no gonderen_hesap,	 ");
			strSql.append(" 	       m2.mbr_id alan_uye,	 ");
			strSql.append(" 	       aim2.mbr_acc_no alan_hesap,	 ");
			strSql.append(" 	       mic.mic mic,	 ");
			strSql.append(" 	       i.isin isin,	 ");
			strSql.append(" 	       sad.add_def_code ek_tanim,	 ");
			strSql.append(" 	       dc.dvp_amount adet,	 ");
			strSql.append(" 	       dc.trans_amount gerceklesen_adet,	 ");
			strSql.append(" 	       DECODE(dc.IS_PIECE_BLOCKAGE,'Y','Evet','N','Hayır') PARCALI_TAKAS ,	 ");
			strSql.append(" 	       '' hata_aciklamasi,	 ");
			strSql.append(" 	       DECODE(dc.dvp_op_stat,'KO','Bekleyen','OK','Gerçekleşti','IP','İptal','SL','İptal' )durum_kodu,	 ");
			strSql.append(" 	       TO_CHAR (dc.valor_date , 'dd/MM/YYYY')valor_tarihi	 ");
			strSql.append(" 	  FROM dvp_contracts dc,	 ");
			strSql.append(" 	       messages mes,	 ");
			strSql.append(" 	       accs_in_mbrs aim1,	 ");
			strSql.append(" 	       accs_in_mbrs aim2,	 ");
			strSql.append(" 	       isins_mics im,	 ");
			strSql.append(" 	       isins i,	 ");
			strSql.append(" 	       mics mic,	 ");
			strSql.append(" 	       members m1,	 ");
			strSql.append(" 	       members m2,	 ");
			strSql.append(" 	       sec_additional_defs sad	 ");
			strSql.append(" 	 WHERE     dc.record_status = 'A'	 ");
			strSql.append(" 	       AND mes.record_status = 'A'	 ");
			strSql.append(" 	       AND aim1.record_status = 'A'	 ");
			strSql.append(" 	       AND aim2.record_status = 'A'	 ");
			strSql.append(" 	       AND im.record_status = 'A'	 ");
			strSql.append(" 	       AND i.record_status = 'A'	 ");
			strSql.append(" 	       AND mic.record_status = 'A'	 ");
			strSql.append(" 	       AND m1.record_status = 'A'	 ");
			strSql.append(" 	       AND m2.record_status = 'A'	 ");
			strSql.append(" 	       AND sad.record_status = 'A'	 ");
			strSql.append(" 	       AND dc.add_def_code_oid = sad.objid	 ");
			strSql.append(" 	       AND dc.sdr_mbr_id_oid = m1.objid	 ");
			strSql.append(" 	       AND dc.rcv_mbr_id_oid = m2.objid	 ");
			strSql.append(" 	       AND dc.sdr_acc_id_oid = aim1.csd_acc_id_oid	 ");
			strSql.append(" 	       AND dc.rcv_acc_id_oid = aim2.csd_acc_id_oid	 ");
			strSql.append(" 	       AND NOT EXISTS	 ");
			strSql.append(" 	              (SELECT *	 ");
			strSql.append(" 	                 FROM DVP_CLRD_CONTRACTS dcc	 ");
			strSql.append(" 	                WHERE dc.objid = DCC.DVP_CONTRACTNO_OID)	 ");
			strSql.append(" 	       AND NOT EXISTS	 ");
			strSql.append(" 	              (SELECT *	 ");
			strSql.append(" 	                 FROM dvp_chained_contracts dchc	 ");
			strSql.append(" 	                WHERE dc.objid = DCHC.DVP_CONTRACTNO_OID)	 ");
			strSql.append(" 	       AND dc.isin_mic_oid = im.objid	 ");
			strSql.append(" 	       AND dc.msg_id_oid = mes.objid	 ");
			strSql.append(" 	       AND im.isin_oid = i.objid	 ");
			strSql.append(" 	       AND im.mic_oid = mic.objid	 ");

			if (StringUtils.isNotEmpty(date1)) {
				strSql.append("  AND mes.received_date >= TO_DATE(?,'YYYYMMDD') ");
				sqlSp.put("PARAMS", index, "-1", date1);
				index++;
			}
			if (StringUtils.isNotEmpty(date1)) {
				strSql.append("  AND mes.received_date <= TO_DATE(?,'YYYYMMDD') ");
				sqlSp.put("PARAMS", index, "-1", date2);
				index++;
			}
			if (StringUtils.isNotEmpty(sdrMbrId)) {
				strSql.append(" AND  m1.mbr_id = ? ");
				sqlSp.put("PARAMS", index, "-1", sdrMbrId);
				index++;
			}
			if (StringUtils.isNotEmpty(sdrMbrAccNo)) {
				strSql.append(" AND aim1.mbr_acc_no = ? ");
				sqlSp.put("PARAMS", index, "-1", sdrMbrAccNo);
				index++;
			}
			if (StringUtils.isNotEmpty(rcvMbrId)) {
				strSql.append(" AND m2.mbr_id = ? ");
				sqlSp.put("PARAMS", index, "-1", rcvMbrId);
				index++;
			}
			if (StringUtils.isNotEmpty(rcvMbrAccNo)) {
				strSql.append(" AND aim2.mbr_acc_no = ? ");
				sqlSp.put("PARAMS", index, "-1", rcvMbrAccNo);
				index++;
			}
			if (StringUtils.isNotEmpty(contractNo)) {
				strSql.append(" AND dc.dvp_contractno = ? ");
				sqlSp.put("PARAMS", index, "-1", contractNo);
				index++;
			}
			if (StringUtils.isNotEmpty(mic)) {
				strSql.append(" AND mic.mic = ?  ");
				sqlSp.put("PARAMS", index, "-1", mic);
				index++;
			}
			if (StringUtils.isNotEmpty(isin)) {
				strSql.append(" AND  i.isin = ? ");
				sqlSp.put("PARAMS", index, "-1", isin);
				index++;
			}

			if (StringUtils.isNotEmpty(addDefCode)) {
				strSql.append("  AND  sad.add_def_code = ? ");
				sqlSp.put("PARAMS", index, "-1", addDefCode);
				index++;
			}
			if (StringUtils.isNotEmpty(durumKodu)) {
				if (StringUtils.equals(durumKodu, KSPConstants.ORDER_STATUE_CANCEL))
					strSql.append("  AND  dc.dvp_op_stat in ('IP','SL') ");
				else {
					strSql.append("  AND  dc.dvp_op_stat = ? ");
					sqlSp.put("PARAMS", index, "-1", durumKodu);
					index++;
				}
			}
			if (StringUtils.isNotEmpty(valorDate1)) {
				strSql.append("  AND  dc.valor_date >= TO_DATE(?,'YYYYMMDD') ");
				sqlSp.put("PARAMS", index, "-1", valorDate1);
				index++;
			}
			if (StringUtils.isNotEmpty(valorDate2)) {
				strSql.append("  AND  dc.valor_date <= TO_DATE(?,'YYYYMMDD') ");
				sqlSp.put("PARAMS", index, "-1", valorDate2);
				index++;
			}

		}

		sqlSp.put("SQL_STR", strSql.toString());
		return sqlSp;
	}

}