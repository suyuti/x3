package tr.com.mkk.ksp.mutualfund.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.common.base.SP;

/**
 * Java class to produce the report SQL for RP046 report.
 * 
 * @author merden
 *
 */
public class RP046 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws Exception {

		if (!(bagIn.existsBagKey("Kurucu") && !bagIn.get("Kurucu").toString().equals("")))
			ExceptionHandler.throwCSException("Rapor sorgulaması için Kurucu parametresinin girilmesi zorunludur.");
		if (!(bagIn.existsBagKey("Tarih") && !bagIn.get("Tarih").toString().equals("")))
			ExceptionHandler.throwCSException("Rapor sorgulaması için Tarih parametresinin girilmesi zorunludur.");

		String sqlStr = "";
		SP sqlSp = new SP();
		int index = 0;

		sqlStr += " SELECT /*RP046*/ ";
		sqlStr += " IM.CH_SEC_CODE FON_KODU, ";
		sqlStr += " TO_CHAR(MBL.VALOR_DATE,'DD/MM/YYYY') TARIH, ";
		sqlStr += " TO_CHAR(MBL.MBR_PROC_DATE,'DD/MM/YYYY') KURUM_ISLEM_TARIHI, ";
		sqlStr += " MCS.MIC MIC, ";
		sqlStr += " ISNS.ISIN ISIN, ";
		sqlStr += " SAD.ADD_DEF_CODE EK_TANIM, ";
		sqlStr += " DECODE(MBL.BS_FLAG, 'B', 'Alış', 'S', 'Satış') ALIS_SATIS, ";
		sqlStr += " TO_CHAR(MBL.AMOUNT) MIKTAR, ";
		sqlStr += " MBRS3.MBR_ID UYE_KODU, ";
		sqlStr += " AIM.MBR_ACC_NO HESAP_NO, ";
		sqlStr += " INVSTRS.REGISTRY_NO MKK_SICIL_NO, ";
		sqlStr += " TRIM(TRIM(INVSTRS.FIRST_NAME)||' '||TRIM(INVSTRS.LAST_NAME)||' '||TRIM(INVSTRS.TITLE)) AD_SOYAD_UNVAN, ";
		sqlStr += " MBRS2.MBR_ID KURUCU ";
		sqlStr += " FROM ";
		sqlStr += " MFUND_BS_LIST MBL, ";
		sqlStr += " MEMBERS MBRS2, ";
		sqlStr += " ISINS_MICS IM, ";
		sqlStr += " ISINS ISNS, ";
		sqlStr += " MICS MCS, ";
		sqlStr += " SEC_ADDITIONAL_DEFS SAD, ";
		sqlStr += " INVESTORS INVSTRS, ";
		sqlStr += " ACCOUNT_IDENTITIES AI, ";
		sqlStr += " ACCS_IN_MBRS AIM, ";
		sqlStr += " MEMBERS MBRS3 ";
		sqlStr += " WHERE ";
		sqlStr += " MBL.RECORD_STATUS='A' ";
		sqlStr += " AND MBRS2.RECORD_STATUS='A' ";
		sqlStr += " AND IM.RECORD_STATUS='A' ";
		sqlStr += " AND ISNS.RECORD_STATUS='A' ";
		sqlStr += " AND MCS.RECORD_STATUS='A' ";
		sqlStr += " AND SAD.RECORD_STATUS='A' ";
		sqlStr += " AND INVSTRS.RECORD_STATUS(+)='A' ";
		sqlStr += " AND AI.RECORD_STATUS(+)='A' ";
		sqlStr += " AND AIM.RECORD_STATUS='A' ";
		sqlStr += " AND MBRS3.RECORD_STATUS='A' ";
		sqlStr += " AND MBL.ISIN_MIC_OID=IM.OBJID ";
		sqlStr += " AND IM.ISIN_OID=ISNS.OBJID ";
		sqlStr += " AND ISNS.MBR_ID_OID=MBRS2.OBJID ";
		sqlStr += " AND IM.MIC_OID=MCS.OBJID ";
		sqlStr += " AND MBL.ADD_DEF_CODE_OID=SAD.OBJID ";
		sqlStr += " AND AIM.CSD_ACC_ID_OID=AI.CSD_ACC_ID_OID(+) ";
		sqlStr += " AND MBL.INV_ACC_ID_OID = AIM.CSD_ACC_ID_OID ";
		sqlStr += " AND AI.REGISTRY_NO_OID=INVSTRS.OBJID(+) ";
		sqlStr += " AND AIM.MBR_ID_OID=MBRS3.OBJID ";
		sqlStr += " AND MBL.OP_STAT = 'KO' ";

		if (bagIn.existsBagKey("Kurucu") && !bagIn.get("Kurucu").toString().equals("")) {
			sqlStr += " AND MBRS2.MBR_ID = ? ";
			sqlSp.put("PARAMS", index, "-1", bagIn.get("Kurucu").toString());
			index++;
		}
		if (bagIn.existsBagKey("Tarih") && !bagIn.get("Tarih").toString().equals("")) {
			sqlStr += " AND MBL.VALOR_DATE = TO_DATE(?, 'YYYYMMDD') ";
			sqlSp.put("PARAMS", index, "-1", bagIn.get("Tarih").toString());
			index++;
		}
		if (bagIn.existsBagKey("MIC") && !bagIn.get("MIC").toString().equals("")) {
			sqlStr += " AND MCS.MIC = ? ";
			sqlSp.put("PARAMS", index, "-1", bagIn.get("MIC").toString());
			index++;
		}
		if (bagIn.existsBagKey("ISIN") && !bagIn.get("ISIN").toString().equals("")) {
			sqlStr += " AND ISNS.ISIN = ? ";
			sqlSp.put("PARAMS", index, "-1", bagIn.get("ISIN").toString());
			index++;
		}
		if (bagIn.existsBagKey("Ek_Tanim") && !bagIn.get("Ek_Tanim").toString().equals("")) {
			sqlStr += " AND SAD.ADD_DEF_CODE = ? ";
			sqlSp.put("PARAMS", index, "-1", bagIn.get("Ek_Tanim").toString());
			index++;
		}
		if (bagIn.existsBagKey("Mkk_Sicil_No") && !bagIn.get("Mkk_Sicil_No").toString().equals("")) {
			sqlStr += " AND INVSTRS.REGISTRY_NO(+)  = ? ";
			sqlSp.put("PARAMS", index, "-1", bagIn.get("Mkk_Sicil_No").toString());
			index++;
		}
		if (bagIn.existsBagKey("Ad") && !bagIn.get("Ad").toString().equals("")) {
			sqlStr += " AND INVSTRS.FIRST_NAME(+) LIKE NVL(?,'%') ";
			sqlSp.put("PARAMS", index, "-1", bagIn.get("Ad").toString());
			index++;
		}
		if (bagIn.existsBagKey("Soyad") && !bagIn.get("Soyad").toString().equals("")) {
			sqlStr += " AND INVSTRS.LAST_NAME(+) LIKE NVL(?,'%') ";
			sqlSp.put("PARAMS", index, "-1", bagIn.get("Soyad").toString());
			index++;
		}
		if (bagIn.existsBagKey("Hesap_No") && !bagIn.get("Hesap_No").toString().equals("")) {
			sqlStr += " AND AIM.MBR_ACC_NO = ? ";
			sqlSp.put("PARAMS", index, "-1", bagIn.get("Hesap_No").toString());
			index++;
		}
		if (bagIn.existsBagKey("Uye") && !bagIn.get("Uye").toString().equals("")) {
			sqlStr += " AND MBRS3.MBR_ID LIKE NVL(?,'%') ";
			sqlSp.put("PARAMS", index, "-1", bagIn.get("Uye").toString());
			index++;
		}
		if (bagIn.existsBagKey("MBR_PROC_DATE") && !bagIn.get("MBR_PROC_DATE").toString().equals("")) {
			sqlStr += "AND MBL.MBR_PROC_DATE = TO_DATE(?, 'YYYYMMDD') ";
			sqlSp.put("PARAMS", index, "-1", bagIn.get("MBR_PROC_DATE").toString());
			index++;
		}

		sqlSp.put("SQL_STR", sqlStr);

		return sqlSp;
	}
}