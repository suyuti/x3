package tr.com.mkk.ksp.redemption.presentation.aurora;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.report.AbstractReport;

/**
 * Java class to produce the report SQL for RP310 report.
 * 
 * @author yyilmaz
 * 
 */
public class RP310 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws Exception {
		SP sqlSp = new SP();
		int index = 0;
		StringBuilder strSql = new StringBuilder();
		String reportMemberClass = bagIn.get("REPORT_MEMBER_CLASS").toString();
		String reportMemberType = bagIn.get("REPORT_MEMBER").toString();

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
		String emirDurumu = bagIn.get("EMIR_DURUMU").toString();

		strSql.append("SELECT TO_CHAR(od.erken_itfa_talep_basl,'DD/MM/YYYY') AS talep_baslangic_tarihi, ");
		strSql.append("       TO_CHAR(od.erken_itfa_talep_son,'DD/MM/YYYY') AS talep_bitis_tarihi, ");
		strSql.append("       TO_CHAR(od.erken_itfa_odeme_tarihi,'DD/MM/YYYY') AS erken_odeme_tarihi, ");
		strSql.append("       TO_CHAR(eit.request_date,'DD/MM/YYYY') AS islem_tarihi, ");
		strSql.append("       M1.MBR_ID AS uye, ");
		strSql.append("       AIM.MBR_ACC_NO AS hesap, ");
		strSql.append("       i.isin AS isin, ");
		strSql.append("       sad.add_def_code AS ek_tanim, ");
		strSql.append("       eit.amount AS nominal, ");
		strSql.append("       od.erken_itfa_orani AS erken_odeme_orani, ");
		strSql.append("       DECODE (eit.op_type,'TG', 'Talep Giriş','') AS islem_turu, ");
		strSql.append("       DECODE (eit.op_stat, 'GR', 'Giriş','GO', 'Giriş Onay','IP', 'İptal', 'KG', 'Kabul Giriş','RG', 'Red Giriş','RO', 'Red Onay', 'KI', 'Kabul İptal') AS emir_durumu, ");
		strSql.append("       M2.MBR_ID AS ihracci, ");
		strSql.append("       DECODE (eit.ap_flag, 'A', 'Aktif', 'P', 'Pasif') AS kaydin_durumu, ");
		strSql.append("       eit.ref_key ref_key ");
		strSql.append(" FROM erken_itfa_talepleri eit,dibs_desc dd,ost_desc od,members m1,members m2,ACCS_IN_MBRS aim,isins_mics im,isins i,sec_additional_defs sad ");
		strSql.append("WHERE dd.ostdesc_oid = od.objid ");
		strSql.append("  AND eit.mbr_id_oid = m1.objid ");
		strSql.append("  AND EIT.IH_MBR_ID_OID=m2.OBJID ");
		strSql.append("  AND AIM.MBR_ID_OID=m1.OBJID ");
		strSql.append("  AND eit.isin_mic_oid = im.objid ");
		strSql.append("  AND im.isin_oid = i.objid ");
		strSql.append("  AND eit.add_def_code_oid = sad.objid ");
		strSql.append("  AND dd.isin_oid = i.objid ");
		strSql.append("  AND AIM.CSD_ACC_ID_OID=EIT.CSD_ACC_ID_OID ");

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

		if (!StringUtils.isEmpty(emirDurumu)) {
			strSql.append("AND eit.op_stat=? ");
			sqlSp.put("PARAMS", index++, "-1", emirDurumu);
		}

		// Sadece TG Talep Giriş kayıtları sorgulanıyor
		strSql.append(" AND eit.op_type='TG' ");
		if (reportMemberClass.equals("AK") || reportMemberType.equals("MKK"))
			strSql.append(" AND eit.op_stat not in ('ON','PI') ");
		else// ihracci uye
			strSql.append(" AND eit.op_stat in ('KG','RG','RO','KI') ");

		strSql.append(" ORDER by EIT.REF_KEY,EIT.REQUEST_DATE ");

		sqlSp.put("SQL_STR", strSql.toString());

		return sqlSp;
	}
}