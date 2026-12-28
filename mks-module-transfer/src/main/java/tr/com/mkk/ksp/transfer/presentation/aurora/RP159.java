
package tr.com.mkk.ksp.transfer.presentation.aurora;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.common.base.SP;

/**
 * @author otortop
 *
 *         To change the template for this generated type comment go to
 *         Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
public class RP159 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws Exception {

		SP spOut = new SP();

		String polStartDate = bagIn.get("POL_START_DATE").toString();
		String polEndDate = bagIn.get("POL_END_DATE").toString();
		String polOpLimit = bagIn.get("POL_OP_LIMIT").toString();
		String polForMember = bagIn.get("POL_FOR_MEMBER").toString();
		String polMember = bagIn.get("POL_MEMBER").toString();

		StringBuilder strSql = new StringBuilder();
		if (polStartDate.equals(new MKKDateTime(true).toDateString()) && polEndDate.equals(new MKKDateTime(true).toDateString())) {
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", polForMember);
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", polMember);
			if(StringUtils.isNotBlank(polOpLimit))
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", polOpLimit);
			if (null == polMember || null == polForMember || "".equals(polForMember) || "".equals(polMember)) {
				strSql.append("SELECT /* RP159 Transfer Politikalari Raporu */ ");
				strSql.append(" DISTINCT members.mbr_id  AS uygulayan_uye,  ");
				strSql.append(" for_members.mbr_id AS uygulanan_uye,  ");
				strSql.append(" DECODE (sap.direct_sec_trans,'Y', 'EVET','N', 'HAYIR') AS dogrudan_transfer, ");
				strSql.append(
				        " DECODE(sap.direct_sec_trans,'Y', DECODE (sap.direct_approval,'1', 'Sadece Hesap Numarası ile','2', 'Hesap Numarası ve Ad Soyad/MKK Sicil No ile','')) AS dogrudan_transfer_politika,");
				strSql.append(" DECODE (sap.inv_visible,'Y', 'EVET','N', 'HAYIR') AS yat_bilgi_goruntulensin, ");
				strSql.append(" DECODE (sap.mix_trans_accpt,'Y', 'EVET','N', 'HAYIR') AS karma_transfer, ");
				strSql.append(" DECODE (sap.ca_trans_accpt,'Y', 'EVET','N', 'HAYIR') AS kuo_transfer, ");
				strSql.append(
				        " DECODE(sap.ca_trans_accpt,'Y', DECODE (sap.kuo_borc_kabul,'1', 'Sadece Hesap Numarası ile','2', 'Hesap Numarası ve AdSoyad/MKK Sicil No ile','' )) AS kuo_transfer_politika, ");
				strSql.append(" 'HAYIR' AS kug_transfer, ");
				strSql.append(" NVL (TRIM (TO_CHAR (sap.op_limit, '99999999999999999999999999')),'0') AS LIMIT, ");
				strSql.append(" TO_CHAR ((SELECT MIN (smin.creation_date) ");
				strSql.append(" 	FROM sec_acceptance_policy smin ");
				strSql.append(" WHERE smin.for_mbr_id_oid = sap.for_mbr_id_oid ");
				strSql.append("  	AND smin.mbr_id_oid = sap.mbr_id_oid), ");
				strSql.append(" 	'DD/MM/YYYY') AS politika_yaratilma_tarihi, ");
				strSql.append(" TO_CHAR (sap.policy_change_date,'DD/MM/YYYY') AS politika_degistirilme_tarihi, ");
				strSql.append(" DECODE (mics.mic, NULL, '', mics.mic) mic, ");
				strSql.append(" DECODE (isins.isin, NULL, '', isins.isin) isin, ");
				strSql.append(" NVL (TRIM (TO_CHAR (sas.sec_amount_lmt,'99999999999999999999999999.999')),'0.000') kiymet_limit ");
				strSql.append("    FROM sec_acceptance_policy sap, ");
				strSql.append(" sec_approval_strategies sas, ");
				strSql.append(" members members, ");
				strSql.append(" members for_members, ");
				strSql.append(" isins_mics isin_mic, ");
				strSql.append(" isins isins, ");
				strSql.append(" mics mics, ");
				strSql.append(" (       SELECT ");
				strSql.append("	  members.mbr_id AS uygulayan_uye, ");
				strSql.append("	  for_members.mbr_id AS uygulanan_uye, ");
				strSql.append("	  max(sap.policy_change_date) AS politika_degistirilme_tarihi ");
				strSql.append("         FROM sec_acceptance_policy sap, ");
				strSql.append("    sec_approval_strategies sas, ");
				strSql.append("    members members, ");
				strSql.append("    members for_members, ");
				strSql.append("    isins_mics isin_mic, ");
				strSql.append("    isins isins, ");
				strSql.append("    mics mics ");
				strSql.append("	    	WHERE (sap.record_status = 'A') ");
				strSql.append("    AND (sas.record_status = 'A' OR sas.objid IS NULL) ");
				strSql.append("    AND (members.record_status = 'A') ");
				strSql.append("    AND (for_members.record_status = 'A') ");
				strSql.append("    AND (isin_mic.record_status = 'A' OR isin_mic.objid IS NULL) ");
				strSql.append("    AND (isins.record_status = 'A' OR isins.objid IS NULL) ");
				strSql.append("    AND (mics.record_status = 'A' OR mics.objid IS NULL) ");
				strSql.append("    AND (sap.mbr_id_oid = members.objid) ");
				strSql.append("    AND (sap.for_mbr_id_oid = for_members.objid) ");
				strSql.append("    AND (sap.mbr_id_oid = sas.mbr_id_oid(+)) ");
				strSql.append("    AND (sap.for_mbr_id_oid = sas.for_mbr_id_oid(+)) ");
				strSql.append("    AND (sas.isin_mic_oid = isin_mic.objid(+)) ");
				strSql.append("    AND (isin_mic.isin_oid = isins.objid(+)) ");
				strSql.append("    AND (isin_mic.mic_oid = mics.objid(+)) ");
				strSql.append("    AND (for_members.mbr_id LIKE NVL (?, '%')) ");
				strSql.append("    AND (members.mbr_id LIKE NVL (?, '%'))  ");
				strSql.append("		     GROUP BY members.mbr_id,for_members.mbr_id    ");
				strSql.append("		     ORDER BY members.mbr_id, for_members.mbr_id   ");
				strSql.append("	) max_date_table ");
				strSql.append("   WHERE (sap.record_status = 'A') ");
				strSql.append("     AND (sas.record_status = 'A' OR sas.objid IS NULL) ");
				strSql.append("     AND (members.record_status = 'A') ");
				strSql.append("     AND (for_members.record_status = 'A') ");
				strSql.append("     AND (isin_mic.record_status = 'A' OR isin_mic.objid IS NULL) ");
				strSql.append("     AND (isins.record_status = 'A' OR isins.objid IS NULL) ");
				strSql.append("     AND (mics.record_status = 'A' OR mics.objid IS NULL) ");
				strSql.append("     AND (sap.mbr_id_oid = members.objid) ");
				strSql.append("     AND (sap.for_mbr_id_oid = for_members.objid) ");
				strSql.append("     AND (sap.mbr_id_oid = sas.mbr_id_oid(+)) ");
				strSql.append("     AND (sap.for_mbr_id_oid = sas.for_mbr_id_oid(+)) ");
				strSql.append("     AND (sas.isin_mic_oid = isin_mic.objid(+)) ");
				strSql.append("     AND (isin_mic.isin_oid = isins.objid(+)) ");
				strSql.append("     AND (isin_mic.mic_oid = mics.objid(+)) ");
				strSql.append("     AND (max_date_table.uygulayan_uye=members.mbr_id) ");
				strSql.append("     AND (max_date_table.uygulanan_uye=for_members.mbr_id) ");
				strSql.append("     AND (max_date_table.politika_degistirilme_tarihi=sap.policy_change_date) ");
				if(StringUtils.isNotBlank(polOpLimit))
					strSql.append("     AND (sap.op_limit >= NVL (?, 0)) ");
				strSql.append("   ORDER BY members.mbr_id, for_members.mbr_id ");
			}
			else if (null != bagIn.get("POL_MEMBER") && null != bagIn.get("POL_FOR_MEMBER") && !"".equals(polForMember) && !"".equals(polMember)) {
				strSql.append("SELECT * ");
				strSql.append("FROM   ( SELECT /* RP159 Transfer Politikalari Raporu */ ");
				strSql.append(" members.mbr_id AS uygulayan_uye, ");
				strSql.append(" for_members.mbr_id AS uygulanan_uye, ");
				strSql.append(" DECODE (sap.direct_sec_trans, 'Y', 'EVET', 'N', 'HAYIR' ) AS dogrudan_transfer, ");
				strSql.append(
						" DECODE (sap.direct_sec_trans, 'Y', DECODE (sap.direct_approval, '1', 'Sadece Hesap Numarası ile', '2', 'Hesap Numarası ve Ad Soyad / MKK Sicil No ile', '' ) ) AS dogrudan_transfer_politika, ");
				strSql.append(" DECODE (sap.inv_visible, 'Y', 'EVET', 'N', 'HAYIR' ) AS yat_bilgi_goruntulensin, ");
				strSql.append(" DECODE (sap.mix_trans_accpt, 'Y', 'EVET', 'N', 'HAYIR' ) AS karma_transfer, ");
				strSql.append(" DECODE (sap.ca_trans_accpt, 'Y', 'EVET', 'N', 'HAYIR' ) AS kuo_transfer, ");
				strSql.append(
				        " DECODE (sap.ca_trans_accpt, 'Y', DECODE (sap.kuo_borc_kabul, '1', 'Sadece Hesap Numarası ile', '2', 'Hesap Numarası ve AdSoyad/MKK Sicil No ile', '' ) ) AS kuo_transfer_politika, ");
				strSql.append(" 'HAYIR' AS kug_transfer, ");
				strSql.append(" NVL (TRIM (TO_CHAR (sap.op_limit, '99999999999999999999999999')), '0' ) AS LIMIT, ");
				strSql.append(
						" TO_CHAR ((SELECT MIN (smin.creation_date) FROM sec_acceptance_policy smin WHERE smin.for_mbr_id_oid = sap.for_mbr_id_oid AND smin.mbr_id_oid = sap.mbr_id_oid), 'DD/MM/YYYY' ) AS politika_yaratilma_tarihi,");
				strSql.append(" TO_CHAR (sap.policy_change_date, 'DD/MM/YYYY' ) AS politika_degistirilme_tarihi, ");
				strSql.append(" DECODE (mics.mic, NULL, '', mics.mic) mic, ");
				strSql.append(" DECODE (isins.isin, NULL, '', isins.isin) isin,  ");
				strSql.append(" NVL (TRIM (TO_CHAR (sas.sec_amount_lmt, '99999999999999999999999999.999' ) ), '0.000' ) kiymet_limit    ");
				strSql.append(" FROM sec_acceptance_policy sap, ");
				strSql.append("  sec_approval_strategies sas, ");
				strSql.append("  members members, ");
				strSql.append("  members for_members, ");
				strSql.append("  isins_mics isin_mic, ");
				strSql.append("  isins isins, ");
				strSql.append("  mics mics   ");
				strSql.append("  WHERE (sap.record_status = 'A')  ");
				strSql.append("	 AND (sas.record_status = 'A' OR sas.objid IS NULL)  ");
				strSql.append("	 AND (members.record_status = 'A') ");
				strSql.append("	 AND (for_members.record_status = 'A') ");
				strSql.append("	 AND (isin_mic.record_status = 'A' OR isin_mic.objid IS NULL)   ");
				strSql.append("	 AND (isins.record_status = 'A' OR isins.objid IS NULL)    ");
				strSql.append("	 AND (mics.record_status = 'A' OR mics.objid IS NULL)  ");
				strSql.append("	 AND (sap.mbr_id_oid = members.objid)  ");
				strSql.append("	 AND (sap.for_mbr_id_oid = for_members.objid)    ");
				strSql.append("	 AND (sap.mbr_id_oid = sas.mbr_id_oid(+))  ");
				strSql.append("	 AND (sap.for_mbr_id_oid = sas.for_mbr_id_oid(+))    ");
				strSql.append("	 AND (sas.isin_mic_oid = isin_mic.objid(+))  ");
				strSql.append("	 AND (isin_mic.isin_oid = isins.objid(+))  ");
				strSql.append("	 AND (isin_mic.mic_oid = mics.objid(+))    ");
				strSql.append("	 AND (for_members.mbr_id LIKE NVL (?, '%'))  ");
				strSql.append("	 AND (members.mbr_id LIKE NVL (?, '%'))    ");
				if(StringUtils.isNotBlank(polOpLimit))
					strSql.append("	 AND (sap.op_limit >= NVL (?, 0)) ");
				strSql.append("	ORDER BY sap.policy_change_date DESC  )  ");
				strSql.append("WHERE ROWNUM<=1 ");
			}
		}
		else {

			strSql.append("SELECT /* RP159 Transfer Politikalari Raporu */ ");
			strSql.append(" MEMBERS.MBR_ID AS UYGULAYAN_UYE, ");
			strSql.append(" FOR_MEMBERS.MBR_ID AS UYGULANAN_UYE, ");
			strSql.append(" DECODE(SAP.DIRECT_SEC_TRANS,'Y','EVET','N','HAYIR') AS DOGRUDAN_TRANSFER, ");
			strSql.append(
					" DECODE(SAP.DIRECT_SEC_TRANS,'Y',DECODE(SAP.DIRECT_APPROVAL,'1','Sadece Hesap Numarası ile','2','Hesap Numarası ve Ad Soyad / MKK Sicil No ile','')) AS DOGRUDAN_TRANSFER_POLITIKA, ");
			strSql.append(" DECODE(SAP.INV_VISIBLE,'Y','EVET','N','HAYIR') AS YAT_BILGI_GORUNTULENSIN, ");
			strSql.append(" DECODE(SAP.MIX_TRANS_ACCPT,'Y','EVET','N','HAYIR') AS KARMA_TRANSFER, ");
			strSql.append(" DECODE(SAP.CA_TRANS_ACCPT,'Y','EVET','N','HAYIR') AS KUO_TRANSFER, ");
			strSql.append(
			        " DECODE(SAP.CA_TRANS_ACCPT,'Y',DECODE(SAP.KUO_BORC_KABUL,'1','Sadece Hesap Numarası ile','2','Hesap Numarası ve AdSoyad/MKK Sicil No ile','')) AS KUO_TRANSFER_POLITIKA, ");
			strSql.append(" 'HAYIR' AS kug_transfer, ");
			strSql.append(" NVL(trim(to_char(SAP.OP_LIMIT,'99999999999999999999999999')), '0') AS LIMIT, ");
			strSql.append(
					" TO_CHAR((SELECT MIN(SMIN.CREATION_DATE) FROM SEC_ACCEPTANCE_POLICY SMIN WHERE SMIN.FOR_MBR_ID_OID=SAP.FOR_MBR_ID_OID AND SMIN.MBR_ID_OID=SAP.MBR_ID_OID),'DD/MM/YYYY') AS POLITIKA_YARATILMA_TARIHI, ");
			strSql.append(" TO_CHAR(SAP.POLICY_CHANGE_DATE,'DD/MM/YYYY') AS POLITIKA_DEGISTIRILME_TARIHI, ");
			strSql.append(" DECODE(MICS.MIC,NULL,'',MICS.MIC) MIC, ");
			strSql.append(" DECODE(ISINS.ISIN,NULL,'',ISINS.ISIN) ISIN, ");
			strSql.append(" NVL(trim(to_char(SAS.SEC_AMOUNT_LMT,'99999999999999999999999999.999')), '0.000') KIYMET_LIMIT ");
			strSql.append(" FROM ");
			strSql.append(" SEC_ACCEPTANCE_POLICY SAP, ");
			strSql.append(" SEC_APPROVAL_STRATEGIES SAS, ");
			strSql.append(" MEMBERS MEMBERS, ");
			strSql.append(" MEMBERS FOR_MEMBERS, ");
			strSql.append(" ISINS_MICS ISIN_MIC, ");
			strSql.append(" ISINS ISINS, ");
			strSql.append(" MICS MICS ");
			strSql.append(" WHERE ");
			strSql.append(" ( SAP.RECORD_STATUS='A' ) AND ");
			strSql.append(" ( SAS.RECORD_STATUS='A' OR SAS.OBJID is null) AND ");
			strSql.append(" ( MEMBERS.RECORD_STATUS='A' ) AND ");
			strSql.append(" ( FOR_MEMBERS.RECORD_STATUS='A' ) AND ");
			strSql.append(" ( ISIN_MIC.RECORD_STATUS='A' OR ISIN_MIC.OBJID is null) AND ");
			strSql.append(" ( ISINS.RECORD_STATUS='A' OR ISINS.OBJID is null) AND ");
			strSql.append(" ( MICS.RECORD_STATUS='A' OR MICS.OBJID is null) AND  ");
			strSql.append(" ( SAP.MBR_ID_OID=MEMBERS.OBJID ) AND ");
			strSql.append(" ( SAP.FOR_MBR_ID_OID=FOR_MEMBERS.OBJID ) AND ");
			strSql.append(" ( SAP.MBR_ID_OID=SAS.MBR_ID_OID(+) ) AND ");
			strSql.append(" ( SAP.FOR_MBR_ID_OID=SAS.FOR_MBR_ID_OID(+) ) AND ");
			strSql.append("  ( SAS.ISIN_MIC_OID=ISIN_MIC.OBJID(+) ) AND ");
			strSql.append(" ( ISIN_MIC.ISIN_OID=ISINS.OBJID(+) ) AND ");
			strSql.append(" ( ISIN_MIC.MIC_OID=MICS.OBJID(+) ) AND ");
			strSql.append("( TO_CHAR(SAP.POLICY_CHANGE_DATE,'YYYYMMDD') BETWEEN NVL(?,'00010101') AND NVL(?,'99991231') ) AND ");
			if(StringUtils.isNotBlank(polOpLimit))
				strSql.append(" ( SAP.OP_LIMIT >=NVL(?,0))  AND ");
			strSql.append(" ( FOR_MEMBERS.MBR_ID like NVL(?,'%') ) AND ");
			strSql.append(" ( MEMBERS.MBR_ID like NVL(?,'%') ) ");
			strSql.append(" ORDER BY MEMBERS.MBR_ID,FOR_MEMBERS.MBR_ID,SAP.POLICY_CHANGE_DATE DESC ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", polStartDate);
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", polEndDate);
			if(StringUtils.isNotBlank(polOpLimit))
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", polOpLimit);
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", polForMember);
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", polMember);
		}
		spOut.put("SQL_STR", strSql.toString());
		return spOut;
	}

}
