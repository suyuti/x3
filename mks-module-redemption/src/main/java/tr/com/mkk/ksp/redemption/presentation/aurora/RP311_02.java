package tr.com.mkk.ksp.redemption.presentation.aurora;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.report.AbstractReport;

/**
 * Java class to produce the report SQL for RP311_02 report.
 * 
 * @author yyilmaz
 * 
 */
public class RP311_02 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws Exception {
		SP sqlSp = new SP();
		int index = 0;
		String bakiyeSecim = "";
		StringBuilder strSql = new StringBuilder();
		String reportMemberClass = bagIn.get("REPORT_MEMBER_CLASS").toString();

		if (bagIn.existsBagKey("BAKIYE_SECIM") && !bagIn.get("BAKIYE_SECIM").toString().equals(""))
			bakiyeSecim = bagIn.get("BAKIYE_SECIM").toString();

		String islemTarihi1 = bagIn.get("ISLEM_TARIHI1").toString();
		String islemTarihi2 = bagIn.get("ISLEM_TARIHI2").toString();
		String talepBaslangicTarihi1 = bagIn.get("TALEP_BAS_TARIHI1").toString();
		String talepBaslangicTarihi2 = bagIn.get("TALEP_BAS_TARIHI2").toString();
		String talepBitisTarihi1 = bagIn.get("TALEP_BIT_TARIHI1").toString();
		String talepBitisTarihi2 = bagIn.get("TALEP_BIT_TARIHI2").toString();
		String erkenOdemeTarihi1 = bagIn.get("ERKEN_ODEME_TARIHI1").toString();
		String erkenOdemeTarihi2 = bagIn.get("ERKEN_ODEME_TARIHI2").toString();
		String uye = bagIn.get("UYE").toString();
		String hesap = bagIn.get("HESAP").toString();
		String isin = bagIn.get("ISIN").toString();
		String ekTanim = bagIn.get("EK_TANIM").toString();

		if (bakiyeSecim.equals("B")) {
			strSql.append("SELECT tb_a.*, rownum ref_key from (");
			strSql.append("SELECT talep_baslangic_tarihi,talep_bitis_tarihi,erken_odeme_tarihi, ");
			strSql.append("islem_tarihi,uye,hesap,isin,ek_tanim,SUM(nominal) nominal, ");
			strSql.append("erken_odeme_orani,islem_turu,ihracci,kaydin_durumu ");
			strSql.append("FROM ( ");
			strSql.append("SELECT distinct b.objid, TO_CHAR (od.erken_itfa_talep_basl,'DD/MM/YYYY') AS talep_baslangic_tarihi, ");
			strSql.append("TO_CHAR (od.erken_itfa_talep_son,'DD/MM/YYYY') AS talep_bitis_tarihi, ");
			strSql.append("TO_CHAR (od.erken_itfa_odeme_tarihi,'DD/MM/YYYY') AS erken_odeme_tarihi, ");
			strSql.append("TO_CHAR (eit.request_date, 'DD/MM/YYYY') AS islem_tarihi, ");
			strSql.append(" m1.mbr_id AS uye,aim.MBR_ACC_NO as hesap,i.isin AS isin,sad.add_def_code AS ek_tanim, B.BALANCE AS nominal, ");
			strSql.append("od.erken_itfa_orani AS erken_odeme_orani,DECODE (eit.op_type,'TG', 'Talep Giriş','') AS islem_turu, ");
			strSql.append("m2.mbr_id AS ihracci,DECODE (eit.ap_flag, 'A', 'Aktif', 'P', 'Pasif') AS kaydin_durumu  ");
			strSql.append(" FROM erken_itfa_talepleri eit, ");
			strSql.append("dibs_desc dd,ost_desc od,members m1,members m2,isins_mics im,isins i,sec_additional_defs sad,BALANCES b,SUB_ACCOUNTS sa,ACCS_IN_MBRS aim  ");
			strSql.append("  WHERE b.is_Last='E' ");
			strSql.append("  and B.CSD_ACC_ID_OID=AIM.CSD_ACC_ID_OID ");
			strSql.append("  and B.CSD_ACC_ID_OID=eit.CSD_ACC_ID_OID ");
			strSql.append("  and b.sub_acc_code_oid = sa.objid ");
			strSql.append("  and B.ADD_DEF_CODE_OID=SAD.OBJID ");
			strSql.append("  and B.ISIN_MIC_OID=IM.OBJID ");
			strSql.append("  and I.OBJID=IM.ISIN_OID ");
			strSql.append("  AND eit.mbr_id_oid = m1.objid ");
			strSql.append("  and B.MBR_ID_OID=EIT.MBR_ID_OID ");
			strSql.append("  AND eit.ih_mbr_id_oid = m2.objid ");
			strSql.append("  and dd.ostdesc_oid = od.objid   ");
			strSql.append("  and IM.ISIN_OID=DD.ISIN_OID ");
			strSql.append("  AND sa.sub_acc_code = 'ITBK' ");
			strSql.append("  and EIT.OP_TYPE='TG' ");
			strSql.append("  and EIT.OP_STAT='ON' ");
			strSql.append("  and EIT.AP_FLAG='A' ");

			if (!StringUtils.isEmpty(islemTarihi1) || !StringUtils.isEmpty(islemTarihi2)) {
				strSql.append("AND eit.request_date BETWEEN TO_DATE(NVL(?,'00010101'),'YYYYMMDD') AND TO_DATE(NVL(?,'99991231'),'YYYYMMDD') +.99999 ");
				sqlSp.put("PARAMS", index++, "-1", islemTarihi1);
				sqlSp.put("PARAMS", index++, "-1", islemTarihi2);
			}

			if (!StringUtils.isEmpty(talepBaslangicTarihi1) || !StringUtils.isEmpty(talepBaslangicTarihi2)) {
				strSql.append("AND od.erken_itfa_talep_basl BETWEEN TO_DATE(NVL(?,'00010101'),'YYYYMMDD') AND TO_DATE(NVL(?,'99991231'),'YYYYMMDD') +.99999 ");
				sqlSp.put("PARAMS", index++, "-1", talepBaslangicTarihi1);
				sqlSp.put("PARAMS", index++, "-1", talepBaslangicTarihi2);
			}

			if (!StringUtils.isEmpty(talepBitisTarihi1) || !StringUtils.isEmpty(talepBitisTarihi2)) {
				strSql.append("AND od.erken_itfa_talep_son BETWEEN TO_DATE(NVL(?,'00010101'),'YYYYMMDD') AND TO_DATE(NVL(?,'99991231'),'YYYYMMDD') +.99999 ");
				sqlSp.put("PARAMS", index++, "-1", talepBitisTarihi1);
				sqlSp.put("PARAMS", index++, "-1", talepBitisTarihi2);
			}

			if (!StringUtils.isEmpty(erkenOdemeTarihi1) || !StringUtils.isEmpty(erkenOdemeTarihi2)) {
				strSql.append("AND od.erken_itfa_odeme_tarihi BETWEEN TO_DATE(NVL(?,'00010101'),'YYYYMMDD') AND TO_DATE(NVL(?,'99991231'),'YYYYMMDD') +.99999 ");
				sqlSp.put("PARAMS", index++, "-1", erkenOdemeTarihi1);
				sqlSp.put("PARAMS", index++, "-1", erkenOdemeTarihi2);
			}

			if (!StringUtils.isEmpty(uye)) {
				if (reportMemberClass.equals("IH"))
					strSql.append("AND m2.MBR_ID=? ");
				else
					strSql.append("AND m1.MBR_ID=? ");

				sqlSp.put("PARAMS", index++, "-1", uye);
			}

			if (!StringUtils.isEmpty(hesap)) {
				strSql.append("AND AIM.MBR_ACC_NO=? ");
				sqlSp.put("PARAMS", index++, "-1", hesap);
			}

			if (!StringUtils.isEmpty(isin)) {
				strSql.append("AND i.isin=? ");
				sqlSp.put("PARAMS", index++, "-1", isin);
			}

			if (!StringUtils.isEmpty(ekTanim)) {
				strSql.append("AND sad.add_def_code=? ");
				sqlSp.put("PARAMS", index++, "-1", ekTanim);
			}

			strSql.append("AND sad.record_status = 'A' ");
			strSql.append("AND m1.record_status = 'A' ");
			strSql.append("and EIT.RECORD_STATUS='A' ");
			strSql.append("and M2.RECORD_STATUS='A' ");
			strSql.append("and DD.RECORD_STATUS='A' ");
			strSql.append("and OD.RECORD_STATUS='A' ");
			strSql.append("and IM.RECORD_STATUS='A' ");
			strSql.append("and I.RECORD_STATUS='A' ");
			strSql.append("and SA.RECORD_STATUS='A' ");
			strSql.append("and aim.RECORD_STATUS='A' ");
			strSql.append(" ) ");
			strSql.append("GROUP BY uye,isin,hesap,islem_turu,talep_baslangic_tarihi,talep_bitis_tarihi,erken_odeme_tarihi, ");
			strSql.append("islem_tarihi,ek_tanim,erken_odeme_orani, ");
			strSql.append("ihracci,kaydin_durumu ");
			strSql.append("ORDER BY islem_tarihi,isin, ek_tanim ");
			strSql.append(") tb_a ");
		}
		else {
			strSql.append("SELECT TO_CHAR(od.erken_itfa_talep_basl,'DD/MM/YYYY') AS talep_baslangic_tarihi, ");
			strSql.append("TO_CHAR(od.erken_itfa_talep_son,'DD/MM/YYYY') AS talep_bitis_tarihi, ");
			strSql.append("TO_CHAR(od.erken_itfa_odeme_tarihi,'DD/MM/YYYY') AS erken_odeme_tarihi, ");
			strSql.append("TO_CHAR(eit.request_date,'DD/MM/YYYY') AS islem_tarihi, ");
			strSql.append("M1.MBR_ID AS uye, ");
			strSql.append("AIM.MBR_ACC_NO AS hesap, ");
			strSql.append("i.isin AS isin, ");
			strSql.append("sad.add_def_code AS ek_tanim, ");
			strSql.append("eit.amount AS nominal, ");
			strSql.append("od.erken_itfa_orani AS erken_odeme_orani, ");
			strSql.append("DECODE (eit.op_type,'TG', 'Talep Giriş','') AS islem_turu, ");
			strSql.append("M2.MBR_ID AS ihracci, ");
			strSql.append("DECODE (eit.ap_flag, 'A', 'Aktif', 'P', 'Pasif') AS kaydin_durumu, ");
			strSql.append("eit.ref_key ref_key ");
			strSql.append("FROM erken_itfa_talepleri eit,dibs_desc dd,ost_desc od,members m1,members m2,ACCS_IN_MBRS aim,isins_mics im,isins i,sec_additional_defs sad ");
			strSql.append("WHERE dd.ostdesc_oid = od.objid ");
			strSql.append("and eit.RECORD_STATUS='A' ");
			strSql.append("and dd.RECORD_STATUS='A' ");
			strSql.append("and od.RECORD_STATUS='A' ");
			strSql.append("and m1.RECORD_STATUS='A' ");
			strSql.append("and m2.RECORD_STATUS='A' ");
			strSql.append("and aim.RECORD_STATUS='A' ");
			strSql.append("and im.RECORD_STATUS='A' ");
			strSql.append("and i.RECORD_STATUS='A' ");
			strSql.append("and sad.RECORD_STATUS='A' ");
			strSql.append("AND eit.mbr_id_oid = m1.objid ");
			strSql.append("and EIT.IH_MBR_ID_OID=m2.OBJID ");
			strSql.append("and AIM.MBR_ID_OID=m1.OBJID ");
			strSql.append("AND eit.isin_mic_oid = im.objid ");
			strSql.append("AND im.isin_oid = i.objid ");
			strSql.append("AND eit.add_def_code_oid = sad.objid ");
			strSql.append("AND dd.isin_oid = i.objid ");
			strSql.append("AND AIM.CSD_ACC_ID_OID=EIT.CSD_ACC_ID_OID ");

			if (!StringUtils.isEmpty(islemTarihi1) || !StringUtils.isEmpty(islemTarihi2)) {
				strSql.append("AND eit.request_date BETWEEN TO_DATE(NVL(?,'00010101'),'YYYYMMDD') AND TO_DATE(NVL(?,'99991231'),'YYYYMMDD') +.99999 ");
				sqlSp.put("PARAMS", index++, "-1", islemTarihi1);
				sqlSp.put("PARAMS", index++, "-1", islemTarihi2);
			}

			if (!StringUtils.isEmpty(talepBaslangicTarihi1) || !StringUtils.isEmpty(talepBaslangicTarihi2)) {
				strSql.append("AND od.erken_itfa_talep_basl BETWEEN TO_DATE(NVL(?,'00010101'),'YYYYMMDD') AND TO_DATE(NVL(?,'99991231'),'YYYYMMDD') +.99999 ");
				sqlSp.put("PARAMS", index++, "-1", talepBaslangicTarihi1);
				sqlSp.put("PARAMS", index++, "-1", talepBaslangicTarihi2);
			}

			if (!StringUtils.isEmpty(talepBitisTarihi1) || !StringUtils.isEmpty(talepBitisTarihi2)) {
				strSql.append("AND od.erken_itfa_talep_son BETWEEN TO_DATE(NVL(?,'00010101'),'YYYYMMDD') AND TO_DATE(NVL(?,'99991231'),'YYYYMMDD') +.99999 ");
				sqlSp.put("PARAMS", index++, "-1", talepBitisTarihi1);
				sqlSp.put("PARAMS", index++, "-1", talepBitisTarihi2);
			}

			if (!StringUtils.isEmpty(erkenOdemeTarihi1) || !StringUtils.isEmpty(erkenOdemeTarihi2)) {
				strSql.append("AND od.erken_itfa_odeme_tarihi BETWEEN TO_DATE(NVL(?,'00010101'),'YYYYMMDD') AND TO_DATE(NVL(?,'99991231'),'YYYYMMDD') +.99999 ");
				sqlSp.put("PARAMS", index++, "-1", erkenOdemeTarihi1);
				sqlSp.put("PARAMS", index++, "-1", erkenOdemeTarihi2);
			}

			if (!StringUtils.isEmpty(uye)) {
				if (reportMemberClass.equals("IH"))
					strSql.append("AND m2.MBR_ID=? ");
				else
					strSql.append("AND m1.MBR_ID=? ");

				sqlSp.put("PARAMS", index++, "-1", uye);
			}

			if (!StringUtils.isEmpty(hesap)) {
				strSql.append("AND AIM.MBR_ACC_NO=? ");
				sqlSp.put("PARAMS", index++, "-1", hesap);
			}

			if (!StringUtils.isEmpty(isin)) {
				strSql.append("AND i.isin=? ");
				sqlSp.put("PARAMS", index++, "-1", isin);
			}

			if (!StringUtils.isEmpty(ekTanim)) {
				strSql.append("AND sad.add_def_code=? ");
				sqlSp.put("PARAMS", index++, "-1", ekTanim);
			}

			// Sadece TG Talep Giriş kayıtları sorgulanıyor
			strSql.append(" AND eit.op_type='TG' AND eit.op_stat= 'ON' ");

			strSql.append(" ORDER by ref_key, EIT.REQUEST_DATE, isin, ek_tanim ");
		}

		sqlSp.put("SQL_STR", strSql.toString());

		return sqlSp;
	}
}