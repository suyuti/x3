package tr.com.mkk.ksp.collateral.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

public class RP037 extends AbstractReport {
	public static String PL_REASON_VALUES ="'0','KREDİLİ ALIM','1','ÖZ KAYNAK','2','GEDAV','3','DİĞER','M','MKK','B','BPP','O','OHSP','V','VOB','I','IVP','P','IVPGF','H','Pay Piyasası İşlemleri', 'T', 'BAP', 'K', 'KMTP','F','Tefas','S','SWAP','G','SWAP GF','C','Çek','R','TRL','E','TGF', 'Z','OTC','D','BEP','U','TÜRİV'";

	public SP generateSQLString(CSBag inBag) throws Exception {

		SP spOut = new SP();
		int index = 0;

		String sqlSelectPart = "SELECT /*RP037 - Satış Raporu*/ TO_CHAR(TRUNC(PSE.VALOR_DATE),'DD/MM/YYYY') VALOR_TARIHI, " +
				"MBRS1.MBR_ID GONDEREN_UYE, AIM1.MBR_ACC_NO GONDEREN_HESAP, " +
				"AIM1.TITLE GONDEREN_AD_SOYAD_UNVAN, " +
				"MCS.MIC MIC, (ISNS.ISIN||' '||ISNS.ISIN_DESC) ISIN, " +
				"SAD.ADD_DEF_CODE EK_TANIM, TO_CHAR(PST.AMOUNT) SATIS_ADET, " +
		        "DECODE(PL.PL_REASON,"+ PL_REASON_VALUES +") RT_NEDENI, "+
				"MBRS3.MBR_ID SAKLAMA_UYE, AIM3.MBR_ACC_NO SAKLAMA_HESAP, " +
				"AIM3.TITLE SAKLAYAN_AD_SOYAD_UNVAN, PL.PL_CONTRACTNO RT_REF, " +
		        "TO_CHAR(MSGS.MESSAGE_ID) RT_SATIS_REF_NO, " +
		        "AIM5.MBR_ACC_NO AKTARILAN_HESAP, " +
		        "SA3.SUB_ACC_CODE ALT_HESAP ";

		String sqlFromPart = "FROM PL_LIST PL, MEMBERS MBRS1, ACCS_IN_MBRS AIM1, " +
				"MEMBER_CLASSES MC1, SUB_ACCOUNTS SA1, " +
				"MEMBERS MBRS3, ACCS_IN_MBRS AIM3, SUB_ACCOUNTS SA3, " +
				"MICS MCS, ISINS ISNS, " +
		        "ACCS_IN_MBRS AIM4, " +
		        "ACCS_IN_MBRS AIM5, " +
		        "SUB_ACCOUNTS SA2, " +
				"SEC_ADDITIONAL_DEFS SAD, ISINS_MICS IM, PL_SALES_TRANSACTIONS PST, " +
				"MESSAGES MSGS, PL_SALES_ENTRIES PSE ";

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
				"AND PL.SDR_MBR_ID_OID=MBRS1.OBJID " +
				"AND PL.SDR_ACC_ID_OID=AIM1.CSD_ACC_ID_OID " +
				"AND MBRS1.MBR_CLASS_CODE_OID=MC1.OBJID " +
				"AND PL.SDR_SUBACC_NO_OID=SA1.OBJID " +
				"AND PL.RCV_MBR_ID_OID=MBRS3.OBJID " +
		        "AND PSE.PL_RCV_ACC_ID_OID=AIM4.CSD_ACC_ID_OID " +
		        "AND PSE.RCV_ACC_ID_OID=AIM5.CSD_ACC_ID_OID " +
		        "AND PSE.RCV_SUBACC_NO_OID=SA2.OBJID " +
				// "AND PL.RCV_ACC_ID_OID=AIM3.CSD_ACC_ID_OID "+
				"AND PL.PL_RCV_ACC_ID_OID=AIM3.CSD_ACC_ID_OID " +
				"AND PL.RCV_SUBACC_NO_OID=SA3.OBJID " +
				"AND PL.OBJID=PST.PL_LIST_OID " +
				"AND PST.ISIN_MIC_OID=IM.OBJID " +
				"AND IM.MIC_OID=MCS.OBJID " +
				"AND IM.ISIN_OID=ISNS.OBJID " +
				"AND PST.ADD_DEF_CODE_OID=SAD.OBJID " +
				"AND PST.MSG_ID_OID=MSGS.OBJID " +
				"AND PST.MSG_ID_OID=PSE.MSG_ID_OID " +
				"AND PST.MSG_SEQ_NO=PSE.MSG_SEQ_NO " +
				"AND PST.AMOUNT > '0' AND PSE.OP_STAT = 'ON' ";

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

		String sqlOrderByPart = " ORDER BY PSE.VALOR_DATE, PL.PL_CONTRACTNO ";
		String sqlStr = sqlSelectPart + sqlFromPart + sqlWherePart + sqlCustomPart + sqlOrderByPart;

		spOut.put("SQL_STR", sqlStr);

		return spOut;

	}

	/**
	 * Verilen Üye Kodu ve üyede verilen mesaj tipi ve purpose da kullanıcının yetkisinin olup olmadığını dönen servis
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_RP037_CHECK_AUTHORIZATION, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_RP037_CHECK_AUTHORIZATION)
 public static CSBag userHasPrivilege(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			SP tempSp = new SP();
			tempSp.put("USER_CODE", inBag.get("USER_CODE").toString());
			tempSp.put("MBR_ID", inBag.get("MBR_ID").toString());
			tempSp.put("MSG_TYPE", "REPORTS");
			tempSp.put("MSG_PURPOSE", inBag.get("MSG_PURPOSE").toString());
			tempSp.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
			tempSp = ServiceExecuter.execute(tempSp);
			if (!tempSp.isEmpty())
				outBag.put("HAS_PRIVILEGE", "1");
			else
				outBag.put("HAS_PRIVILEGE", "0");
		}
		catch (Exception kspEx) {
			ExceptionHandler.throwCSException(kspEx);
		}
		return outBag;
	}

}