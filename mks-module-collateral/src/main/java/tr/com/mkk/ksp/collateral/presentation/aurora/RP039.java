package tr.com.mkk.ksp.collateral.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.report.AbstractReport;

public class RP039 extends AbstractReport {

	public SP generateSQLString(CSBag inBag) throws Exception {

		SP spOut = new SP();
		int index = 0;

		String sqlSelectPart = "SELECT /*RP039 - Hareket Raporu*/ " +
				"TO_CHAR(PL.VALOR_DATE,'DD/MM/YYYY HH24:mi') VALOR_TARIHI, MBRS1.MBR_ID GONDEREN_UYE, " +
				"AIM1.MBR_ACC_NO GONDEREN_HESAP, SA1.SUB_ACC_CODE GONDEREN_ALT_HESAP, " +
				"AIM1.TITLE GONDEREN_AD_SOYAD_UNVAN, " +
				"MCS.MIC MIC, ISNS.ISIN ISIN, " +
				"SAD.ADD_DEF_CODE EK_TANIM, TO_CHAR(PL.AMOUNT) ADET, " +
		        "DECODE(PL.PL_REASON,"+ RP037.PL_REASON_VALUES +" ) RT_NEDENI, "+
				"MBRS3.MBR_ID SAKLAMA_UYE, AIM3.MBR_ACC_NO SAKLAMA_HESAP, " +
				"SA3.SUB_ACC_CODE SAKLAMA_ALT_HESAP, AIM3.TITLE SAKLAYAN_AD_SOYAD_UNVAN, " +
				"PL.PL_CONTRACTNO RT_REF, PL.PL_TYPE ISLEM, PL.PL_COMMENT ACIKLAMA, ";

		sqlSelectPart += "NVL2(PL.DIST_LIST_OID, 'HACİZDEN REHİN ÇIKIŞI',DECODE(PL.PL_TYPE,'C','REHİN ÇIKIŞI','')) RT_CIKIS_TIPI, " +
				"PL.ALT_ART_FLAG ALT_ART_REHIN_BILGISI ";

		String sqlFromPart = "FROM PL_ENTRIES PL, MEMBERS MBRS1, " +
				"ACCS_IN_MBRS AIM1, MEMBER_CLASSES MC1, " +
				"SUB_ACCOUNTS SA1, MEMBERS MBRS3, " +
				"ACCS_IN_MBRS AIM3, SUB_ACCOUNTS SA3, " +
				"MICS MCS, ISINS ISNS, " +
				"SEC_ADDITIONAL_DEFS SAD, ISINS_MICS IM ";

		String sqlWherePart = "WHERE PL.OP_STAT = 'KO' " +
				"AND PL.RECORD_STATUS='A' " +
				"AND MBRS1.RECORD_STATUS='A' " +
				"AND AIM1.RECORD_STATUS='A' " +
				"AND MC1.RECORD_STATUS='A' " +
				"AND SA1.RECORD_STATUS='A' " +
				"AND MBRS3.RECORD_STATUS='A' " +
				"AND AIM3.RECORD_STATUS='A' " +
				"AND SA3.RECORD_STATUS='A' " +
				"AND MCS.RECORD_STATUS='A' " +
				"AND ISNS.RECORD_STATUS='A' " +
				"AND SAD.RECORD_STATUS='A' " +
				"AND IM.RECORD_STATUS='A' " +
				"AND PL.SDR_MBR_ID_OID=MBRS1.OBJID " +
				"AND AIM1.MBR_ID_OID = MBRS1.OBJID " +
				"AND AIM3.MBR_ID_OID = MBRS3.OBJID " +
				"AND PL.SDR_ACC_ID_OID=AIM1.CSD_ACC_ID_OID " +
				"AND MBRS1.MBR_CLASS_CODE_OID=MC1.OBJID " +
				"AND PL.SDR_SUBACC_NO_OID=SA1.OBJID " +
				"AND PL.RCV_MBR_ID_OID=MBRS3.OBJID " +
				"AND PL.PL_RCV_ACC_ID_OID=AIM3.CSD_ACC_ID_OID " +
				"AND PL.RCV_SUBACC_NO_OID=SA3.OBJID " +
				"AND PL.ISIN_MIC_OID=IM.OBJID " +
				"AND IM.MIC_OID=MCS.OBJID " +
				"AND IM.ISIN_OID=ISNS.OBJID " +
				"AND PL.ADD_DEF_CODE_OID=SAD.OBJID " +
				"AND PL.AMOUNT > 0 ";

		String sqlCustomPart = "";

		if (inBag.get("RehinCikisDurum").toString().equals("RC")) {
			sqlCustomPart = sqlCustomPart + " AND PL.DIST_LIST_OID IS NULL";
		}
		else if (inBag.get("RehinCikisDurum").toString().equals("HRC")) {
			sqlCustomPart = sqlCustomPart + " AND PL.DIST_LIST_OID IS NOT NULL";
		}

		if (!inBag.get("Uye_Turu").toString().equals("")) {
			sqlCustomPart = sqlCustomPart + " AND MC1.MBR_CLASS_CODE = ?";
			spOut.put("PARAMS", index, "-1", inBag.get("Uye_Turu").toString());
			index++;
		}
		if (!inBag.get("RT_Gonderen_Uye").toString().equals("")) {
			sqlCustomPart = sqlCustomPart + " AND MBRS1.MBR_ID = ?";
			spOut.put("PARAMS", index, "-1", inBag.get("RT_Gonderen_Uye").toString());
			index++;
		}
		if (!inBag.get("RT_Saklayan_Uye").toString().equals("")) {
			sqlCustomPart = sqlCustomPart + " AND MBRS3.MBR_ID = ?";
			spOut.put("PARAMS", index, "-1", inBag.get("RT_Saklayan_Uye").toString());
			index++;
		}
		if (!inBag.get("RT_Referansi").toString().equals("")) {
			sqlCustomPart = sqlCustomPart + " AND PL.PL_CONTRACTNO = ?";
			spOut.put("PARAMS", index, "-1", inBag.get("RT_Referansi").toString());
			index++;
		}
		if (!inBag.get("Saklama_Hesap_No").toString().equals("")) {
			sqlCustomPart = sqlCustomPart + " AND AIM3.MBR_ACC_NO = ?";
			spOut.put("PARAMS", index, "-1", inBag.get("Saklama_Hesap_No").toString());
			index++;
		}
		if (!inBag.get("Saklama_Alt_Hesap_No").toString().equals("")) {
			sqlCustomPart = sqlCustomPart + " AND SA3.SUB_ACC_CODE = ?";
			spOut.put("PARAMS", index, "-1", inBag.get("Saklama_Alt_Hesap_No").toString());
			index++;
		}
		if (!inBag.get("RT_Verme_Nedeni").toString().equals("")) {
			sqlCustomPart = sqlCustomPart + " AND PL.PL_REASON = ?";
			spOut.put("PARAMS", index, "-1", inBag.get("RT_Verme_Nedeni").toString());
			index++;
		}
		if (!inBag.get("Kiymet_Turu").toString().equals("")) {
			sqlCustomPart = sqlCustomPart + " AND ISNS.DET_CLASS_CODE = ?";
			spOut.put("PARAMS", index, "-1", inBag.get("Kiymet_Turu").toString());
			index++;
		}
		if (!inBag.get("MIC").toString().equals("")) {
			sqlCustomPart = sqlCustomPart + " AND MCS.MIC = ?";
			spOut.put("PARAMS", index, "-1", inBag.get("MIC").toString());
			index++;
		}
		if (!inBag.get("ISIN").toString().equals("")) {
			sqlCustomPart = sqlCustomPart + " AND ISNS.ISIN = ?";
			spOut.put("PARAMS", index, "-1", inBag.get("ISIN").toString());
			index++;
		}
		if (!inBag.get("Ek_Tanim").toString().equals("")) {
			sqlCustomPart = sqlCustomPart + " AND SAD.ADD_DEF_CODE = ?";
			spOut.put("PARAMS", index, "-1", inBag.get("Ek_Tanim").toString());
			index++;
		}
		if (!inBag.get("RT_Gon_Ytrmci_Hsp_No").toString().equals("")) {
			sqlCustomPart = sqlCustomPart + " AND AIM1.MBR_ACC_NO = ?";
			spOut.put("PARAMS", index, "-1", inBag.get("RT_Gon_Ytrmci_Hsp_No").toString());
			index++;
		}
		if (!inBag.get("RT_Gon_Ytrmci_Alt_Hsp_No").toString().equals("")) {
			sqlCustomPart = sqlCustomPart + " AND SA1.SUB_ACC_CODE = ?";
			spOut.put("PARAMS", index, "-1", inBag.get("RT_Gon_Ytrmci_Alt_Hsp_No").toString());
			index++;
		}
		if (!inBag.get("Durum_Kodu").toString().equals("")) {
			sqlCustomPart = sqlCustomPart + " AND PL.PL_TYPE = ?";
			spOut.put("PARAMS", index, "-1", inBag.get("Durum_Kodu").toString());
			index++;
		}
		if (inBag.existsBagKey("Valor") && !inBag.get("Valor").toString().equals("")) {
			sqlCustomPart += " AND PL.VALOR_DATE >= TO_DATE(?,'YYYYMMDD') ";
			spOut.put("PARAMS", index, "-1", inBag.get("Valor").toString());
			index++;
		}
		if (inBag.existsBagKey("Valor2") && !inBag.get("Valor2").toString().equals("")) {
			sqlCustomPart += " AND PL.VALOR_DATE <= TO_DATE(?,'YYYYMMDD') ";
			spOut.put("PARAMS", index, "-1", inBag.get("Valor2").toString());
			index++;
		}
		if (inBag.existsBagKey("Tarih") && !inBag.get("Tarih").toString().equals("")) {
			sqlCustomPart += " AND TRUNC(PL.CREATION_DATE) >= TO_DATE(?,'YYYYMMDD') ";
			spOut.put("PARAMS", index, "-1", inBag.get("Tarih").toString());
			index++;
		}
		if (inBag.existsBagKey("Tarih2") && !inBag.get("Tarih2").toString().equals("")) {
			sqlCustomPart += " AND TRUNC(PL.CREATION_DATE) <= TO_DATE(?,'YYYYMMDD') ";
			spOut.put("PARAMS", index, "-1", inBag.get("Tarih2").toString());
			index++;
		}

		String sqlOrderByPart = " ORDER BY  PL.VALOR_DATE, PL.CREATION_DATE, AIM1.MBR_ACC_NO, ISNS.ISIN ";
		String sqlStr = sqlSelectPart + sqlFromPart + sqlWherePart + sqlCustomPart + sqlOrderByPart;

		spOut.put("SQL_STR", sqlStr);
		return spOut;
	}

}