package tr.com.mkk.ksp.collateral.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.common.base.SP;

public class RP038 extends AbstractReport {

	public SP generateSQLString(CSBag inBag) throws Exception {

		SP spOut = new SP();
		int index = 0;

		String sqlSelectPart = "SELECT /*RP038 - Oransal Satış Değişiklik Raporu*/ " +
				"TO_CHAR(TRUNC(PSE.VALOR_DATE),'DD/MM/YYYY') VALOR_TARIHI, " +
				"MBRS1.MBR_ID GONDEREN_UYE, " +
				"AIM1.MBR_ACC_NO GONDEREN_HESAP, AIM1.TITLE GONDEREN_AD_SOYAD_UNVAN, " +
				"MBRS3.MBR_ID SAKLAMA_UYE, " +
				"MCS.MIC MIC, ISNS.ISIN ISIN, " +
				"SAD.ADD_DEF_CODE EK_TANIM, AIM3.MBR_ACC_NO SAKLAMA_HESAP, " +
				"AIM3.TITLE SAKLAYAN_AD_SOYAD_UNVAN, " +
				"TO_CHAR(PST.AMOUNT) ORANSAL_SATIS_ADET, TO_CHAR(PSM.AMOUNT) DEGISTIRILMIS_ADET, " +
				"TO_CHAR(MSGS.MESSAGE_ID) R_T_SATIS_MESAJ_ID ";

		String sqlFromPart = "FROM PL_LIST PL, MEMBERS MBRS1, " +
				"ACCS_IN_MBRS AIM1, MEMBER_CLASSES MC1, " +
				"SUB_ACCOUNTS SA1, MEMBERS MBRS3, " +
				"ACCS_IN_MBRS AIM3, SUB_ACCOUNTS SA3, " +
				"MICS MCS, ISINS ISNS, " +
				"SEC_ADDITIONAL_DEFS SAD, ISINS_MICS IM, " +
				"PL_SALES_TRANSACTIONS PST, MESSAGES MSGS, " +
				"PL_SALES_ENTRIES PSE, PL_SALE_MODIFICATIONS PSM ";

		String sqlWherePart = "WHERE PL.RECORD_STATUS='A' " +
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
				"AND PST.RECORD_STATUS='A' " +
				"AND PSE.RECORD_STATUS='A' " +
				"AND PSM.RECORD_STATUS='A' " +
				"AND PL.SDR_MBR_ID_OID=MBRS1.OBJID " +
				"AND PL.SDR_ACC_ID_OID=AIM1.CSD_ACC_ID_OID " +
				"AND MBRS1.MBR_CLASS_CODE_OID=MC1.OBJID " +
				"AND PL.SDR_SUBACC_NO_OID=SA1.OBJID " +
				"AND PL.RCV_MBR_ID_OID=MBRS3.OBJID " +
				// "AND PL.RCV_ACC_ID_OID=AIM3.CSD_ACC_ID_OID "+
				"AND PL.PL_RCV_ACC_ID_OID=AIM3.CSD_ACC_ID_OID " +
				"AND PL.RCV_SUBACC_NO_OID=SA3.OBJID " +
				"AND PL.OBJID=PST.PL_LIST_OID " +
				"AND PST.ISIN_MIC_OID=IM.OBJID " +
				"AND IM.MIC_OID=MCS.OBJID " +
				"AND IM.ISIN_OID=ISNS.OBJID " +
				"AND PST.ADD_DEF_CODE_OID=SAD.OBJID " +
				"AND PSM.MSG_ID_OID=MSGS.OBJID " +
				"AND PST.MSG_ID_OID=PSE.MSG_ID_OID " +
				"AND PST.MSG_SEQ_NO=PSE.MSG_SEQ_NO " +
				"AND PST.PL_LIST_OID=PSM.PL_LIST_OID " +
				"AND PST.MSG_ID_OID=PSM.REL_MSG_ID_OID " +
				"AND PST.MSG_SEQ_NO=PSM.REL_MSG_SEQ_NO " +
				"AND PST.OP_STAT='IP' AND PSM.OP_STAT='ON' ";

		// String sqlCustomPart =" AND MC1.MBR_CLASS_CODE LIKE ?"
		// + " AND MBRS1.MBR_ID LIKE NVL(?,'%')"
		// + " AND MBRS3.MBR_ID LIKE NVL(?,'%')"
		// + " AND AIM3.MBR_ACC_NO LIKE ?"
		// + " AND SA3.SUB_ACC_CODE LIKE ?"
		// + " AND ISNS.DET_CLASS_CODE LIKE ?"
		// + " AND MCS.MIC LIKE ?"
		// + " AND ISNS.ISIN LIKE ?"
		// + " AND SAD.ADD_DEF_CODE LIKE ?"
		// + " AND AIM1.MBR_ACC_NO LIKE ?"
		// + " AND MSGS.MESSAGE_ID LIKE ?"
		// + " AND PSE.VALOR_DATE BETWEEN TO_DATE(NVL(?,'00010101'), 'YYYYMMDD')
		// AND TO_DATE(NVL(?,'99991231'),'YYYYMMDD')"
		// + " AND PSE.CREATION_DATE BETWEEN TO_DATE(NVL(?,'00010101'),
		// 'YYYYMMDD') AND TO_DATE(NVL(?,'99991231'),'YYYYMMDD') ";

		// spOut.put("PARAMS",index, "-1",inBag.get("Uye_Turu").toString()+"%");
		// index++;
		// spOut.put("PARAMS",index,
		// "-1",inBag.get("RT_Gonderen_Uye").toString());
		// index++;
		// spOut.put("PARAMS",index,
		// "-1",inBag.get("RT_Saklayan_Uye").toString());
		// index++;
		// spOut.put("PARAMS",index,
		// "-1",inBag.get("Saklama_Hesap_No").toString()+"%");
		// index++;
		// spOut.put("PARAMS",index,
		// "-1",inBag.get("Saklama_Alt_Hesap_No").toString()+"%");
		// index++;
		// spOut.put("PARAMS",index,
		// "-1",inBag.get("Kiymet_Turu").toString()+"%");
		// index++;
		// spOut.put("PARAMS",index, "-1",inBag.get("MIC").toString()+"%");
		// index++;
		// spOut.put("PARAMS",index, "-1",inBag.get("ISIN").toString()+"%");
		// index++;
		// spOut.put("PARAMS",index, "-1",inBag.get("Ek_Tanim").toString()+"%");
		// index++;
		// spOut.put("PARAMS",index,
		// "-1",inBag.get("RT_Gon_Ytrmci_Hsp_No").toString()+"%");
		// index++;
		// spOut.put("PARAMS",index,
		// "-1",inBag.get("Satis_Referansi").toString()+"%");
		// index++;
		// spOut.put("PARAMS",index, "-1",inBag.get("Valor").toString());
		// index++;
		// spOut.put("PARAMS",index, "-1",inBag.get("Valor2").toString());
		// index++;
		// spOut.put("PARAMS",index, "-1",inBag.get("Tarih").toString());
		// index++;
		// spOut.put("PARAMS",index, "-1",inBag.get("Tarih2").toString());
		// index++;

		String sqlCustomPart = "";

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
		if (!inBag.get("Satis_Referansi").toString().equals("")) {
			sqlCustomPart = sqlCustomPart + " AND MSGS.MESSAGE_ID = ?";
			spOut.put("PARAMS", index, "-1", inBag.get("Satis_Referansi").toString());
			index++;
		}
		if (inBag.existsBagKey("Valor") && !inBag.get("Valor").toString().equals("")) {
			sqlCustomPart += " AND PSE.VALOR_DATE >= TO_DATE(?,'YYYYMMDD') ";
			spOut.put("PARAMS", index, "-1", inBag.get("Valor").toString());
			index++;
		}
		if (inBag.existsBagKey("Valor2") && !inBag.get("Valor2").toString().equals("")) {
			sqlCustomPart += " AND PSE.VALOR_DATE <= TO_DATE(?,'YYYYMMDD') ";
			spOut.put("PARAMS", index, "-1", inBag.get("Valor2").toString());
			index++;
		}

		if (inBag.existsBagKey("Tarih") && !inBag.get("Tarih").toString().equals("")) {
			sqlCustomPart += " AND TRUNC(PSE.CREATION_DATE) >= TO_DATE(?,'YYYYMMDD') ";
			spOut.put("PARAMS", index, "-1", inBag.get("Tarih").toString());
			index++;
		}
		if (inBag.existsBagKey("Tarih2") && !inBag.get("Tarih2").toString().equals("")) {
			sqlCustomPart += " AND TRUNC(PSE.CREATION_DATE) <= TO_DATE(?,'YYYYMMDD') ";
			spOut.put("PARAMS", index, "-1", inBag.get("Tarih2").toString());
			index++;
		}

		String sqlOrderByPart = " ORDER BY PSE.VALOR_DATE, MSGS.MESSAGE_ID ";
		String sqlStr = sqlSelectPart + sqlFromPart + sqlWherePart + sqlCustomPart + sqlOrderByPart;

		spOut.put("SQL_STR", sqlStr);
		return spOut;
	}

}