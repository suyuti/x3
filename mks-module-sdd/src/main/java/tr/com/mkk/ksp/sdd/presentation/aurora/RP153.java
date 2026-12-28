
package tr.com.mkk.ksp.sdd.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.report.AbstractReport;

public class RP153 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws Exception {

		SP spOut = new SP();
		int index = 0;

		StringBuilder strSql = new StringBuilder();

		strSql.append("/* RP153 - Yatırımcı Temerrüt Raporu */ ");
		strSql.append("SELECT ");
		strSql.append(" I.INST_ID, ");
		strSql.append("FM.MBR_ID GONDEREN_UYE, ");
		strSql.append("FA.MBR_ACC_NO Hesap_NO, ");
		strSql.append("TM.MBR_ID Alan_Uye, ");
		strSql.append("DECODE(INST_CODE,'YTEMA',TA.MBR_ACC_NO,FA.MBR_ACC_NO) ALAN_HESAP, ");
		strSql.append("MICS.MIC, ");
		strSql.append("ISINS.ISIN, ");
		strSql.append("'A' EKTANIM, ");
		strSql.append("IC.INST_CODE Talimat_Kodu, ");
		strSql.append("I.INST_STAT Talimat_Durumu, ");
		strSql.append("I.AMOUNT ADET, ");
		strSql.append("I.REMAINDER KALAN, ");
		strSql.append("TO_CHAR(I.INST_DATE,'DD.MM.YYYY') TEMMERRUTTARIHI, ");
		strSql.append("TO_CHAR(I.inst_date,'DD.MM.YYYY') TAKASTARIHI, ");
		strSql.append("DECODE(INST_CODE,'YTEMA','A','B') ALACAK_BORC, ");
		strSql.append("IC.INST_CODE_DESC Talimat_Aciklamasi ");
		strSql.append("FROM INSTRUCTIONS I,MEMBERS FM,MEMBERS TM,ACCS_IN_MBRS FA, ");
		strSql.append("ACCS_IN_MBRS TA,INST_CODES IC,ISINS_MICS IM,ISINS,MICS, ");
		strSql.append("accounts FAccount , accounts TAccount, ");
		strSql.append("account_classes FAC, account_classes TAC, messages m ");
		strSql.append("WHERE ");
		strSql.append("I.FROM_MBR_ID_OID = FM.OBJID ");
		strSql.append("AND I.RECORD_STATUS ='A' ");
		strSql.append("AND I.TO_MBR_ID_OID = TM.OBJID ");
		strSql.append("AND I.FROM_MBR_ID_OID = FA.MBR_ID_OID ");
		strSql.append("AND I.FROM_CSD_ACC_ID_OID = FA.CSD_ACC_ID_OID ");
		strSql.append("AND I.TO_MBR_ID_OID = TA.MBR_ID_OID ");
		strSql.append("AND I.TO_CSD_ACC_ID_OID = TA.CSD_ACC_ID_OID ");
		strSql.append("AND FA.CSD_ACC_ID_OID = FAccount.objid ");
		strSql.append("AND TA.CSD_ACC_ID_OID = TAccount.objid ");
		strSql.append("AND FAccount.acc_class_oid = FAC.objid ");
		strSql.append("AND TAccount.acc_class_oid = TAC.objid ");
		strSql.append("AND I.INST_CODE_OID = IC.OBJID ");
		strSql.append("AND I.ISIN_MIC_OID = IM.OBJID ");
		strSql.append("AND IM.ISIN_OID = ISINS.OBJID ");
		strSql.append("AND IM.MIC_OID = MICS.OBJID ");
		strSql.append("AND FAC.ACC_CLASS<> '7' and	 TAC.ACC_CLASS<> '7' ");

		String isin = bagIn.get("ISIN").toString();
		if (!isin.equals("")) {
			strSql.append("AND ISINS.ISIN LIKE ? ");
			spOut.put("PARAMS", index++, "-1", isin + "%");
		}

		String mbrId = bagIn.get("AKKODU").toString();
		if (!mbrId.equals("")) {
			strSql.append("AND (FM.MBR_ID LIKE ? OR TM.MBR_ID LIKE ?) ");
			spOut.put("PARAMS", index++, "-1", mbrId + "%");
			spOut.put("PARAMS", index++, "-1", mbrId + "%");
		}

		String mic = bagIn.get("MIC").toString();
		if (!mic.equals("")) {
			strSql.append("AND MIC LIKE ?");
			spOut.put("PARAMS", index++, "-1", mic + "%");
		}

		String addDefCode = bagIn.get("EKTANIM").toString();
		if (!addDefCode.equals("")) {
			strSql.append("AND ADD_DEF_CODE LIKE ? ");
			spOut.put("PARAMS", index++, "-1", addDefCode + "%");
		}

		String secDefDateBegin = bagIn.get("TEMERRUTTARIHI").toString();
		String secDefDateEnd = bagIn.get("TEMERRUTTARIHI2").toString();
		if (!secDefDateBegin.equals("") && !secDefDateEnd.equals("")) {
			strSql.append("AND M.RECEIVED_DATE BETWEEN TO_DATE(?,'YYYYMMDD') AND TO_DATE(?,'YYYYMMDD') ");
			spOut.put("PARAMS", index++, "-1", secDefDateBegin);
			spOut.put("PARAMS", index++, "-1", secDefDateEnd);
		}

		strSql.append("AND M.SDR_MBR_ID_OID = (SELECT M.OBJID FROM MEMBERS M WHERE M.MBR_ID= 'MKK' AND M.RECORD_STATUS = 'A') ");
		// strSql.append("AND M.SDR_USERCODE_OID = (SELECT MU.OBJID FROM
		// MBR_USERS MU WHERE MU.MBR_USERCODE = 'BATCHUSER' AND M.RECORD_STATUS
		// = 'A') ");
		strSql.append("AND M.OBJID = I.MSG_ID_OID ");
		strSql.append(
				"AND M.MSG_FUNCTION_OID in (SELECT MF.OBJID FROM MSG_FUNCTIONS MF WHERE MF.MSG_FUNCTION in ('XB_START_SEC_DEFAULTS','NEW_EXCH_BAN_APPROVE','XB_IY20_BATCH_PROCESS') AND MF.RECORD_STATUS = 'A') ");
		strSql.append("AND M.RECORD_STATUS = 'A' ");

		if (!secDefDateBegin.equals("") && !secDefDateEnd.equals("")) {
			strSql.append("AND I.VL_START_DATE >= TO_DATE(?,'YYYYMMDD')+1 ");
			strSql.append("AND I.VL_START_DATE <= TO_DATE(?,'YYYYMMDD')+1 ");
			spOut.put("PARAMS", index++, "-1", secDefDateBegin);
			spOut.put("PARAMS", index++, "-1", secDefDateEnd);
		}

		String acikTemerrut = bagIn.get("ACIK_TEMERRUTLERMI").toString();
		if (!acikTemerrut.equals("")) {
			strSql.append("AND ( (INST_STAT ='AN' OR INST_STAT ='BB' OR  INST_STAT ='BH' OR INST_STAT ='BK' OR ");
			strSql.append("INST_STAT ='GI' OR INST_STAT ='GO' OR INST_STAT ='SB' OR  INST_STAT ='ST' OR INST_STAT ='TB' ) ");
			strSql.append("OR (INST_STAT ='OK' AND ? = '0' )) ");
			spOut.put("PARAMS", index++, "-1", acikTemerrut);
		}

		String borcAlacak = bagIn.get("BORCALACAK").toString();
		if (!borcAlacak.equals("")) {
			strSql.append("AND (('B' LIKE ? AND INST_CODE='YTEMB') OR ('A' LIKE ? AND INST_CODE='YTEMA')) ");
			spOut.put("PARAMS", index++, "-1", borcAlacak + "%");
			spOut.put("PARAMS", index++, "-1", borcAlacak + "%");
		}

		String hesap = bagIn.get("HESAP").toString();
		if (!hesap.equals("")) {
			strSql.append("AND ((INST_CODE = 'YTEMA' AND TA.MBR_ACC_NO LIKE ?) OR (INST_CODE = 'YTEMB' AND FA.MBR_ACC_NO LIKE ?)) ");
			spOut.put("PARAMS", index++, "-1", hesap + "%");
			spOut.put("PARAMS", index++, "-1", hesap + "%");
		}

		strSql.append("ORDER BY I.INST_DATE,I.INST_ID ");

		spOut.put("SQL_STR", strSql.toString());
		return spOut;
	}

}
