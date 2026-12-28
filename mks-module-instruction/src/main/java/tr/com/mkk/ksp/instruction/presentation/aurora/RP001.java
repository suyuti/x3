package tr.com.mkk.ksp.instruction.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.common.base.SP;

/**
 * @author abaser Creation Date: 28.Tem.2005 / 12:16:59
 */
public class RP001 extends AbstractReport {

	public SP generateSQLString(CSBag inBag) throws CSException {

		String selectStr = "";
		SP sqlSp = new SP();
		int index = 0;

		StringBuilder sqlStrBuffer = new StringBuilder("");
		sqlStrBuffer.append("/* RP001 */  ");
		sqlStrBuffer.append("SELECT  ");
		sqlStrBuffer.append("  MESSAGES.MESSAGE_ID MESAJ_ID, ");
		sqlStrBuffer.append("  TO_CHAR(INST.INST_DATE, 'DD/MM/YYYY') TALIMAT_TARIHI,  ");
		sqlStrBuffer.append("  INST.INST_ID TALIMAT_ID,  ");
		sqlStrBuffer.append("  INST.INST_SEQ_NO TALIMAT_SIRA_NO,  ");
		sqlStrBuffer.append("  IC.INST_CODE TALIMAT_KODU,  ");
		sqlStrBuffer.append("  TO_CHAR(INST.VL_START_DATE, 'DD/MM/YYYY') EN_ERKEN_TARIH,  ");
		sqlStrBuffer.append(
				"  DECODE(INST.VL_START_TIME, NULL, '', SUBSTR(INST.VL_START_TIME,0,2) || ':' || SUBSTR(INST.VL_START_TIME,3,2) || ':' || SUBSTR(INST.VL_START_TIME,5,2)) EN_ERKEN_ZAMAN,  ");
		sqlStrBuffer.append("  TO_CHAR(INST.VL_END_DATE, 'DD/MM/YYYY') EN_SON_TARIH,  ");
		sqlStrBuffer.append(
				"  DECODE(INST.VL_END_TIME, NULL, '', SUBSTR(INST.VL_END_TIME,0,2) || ':' || SUBSTR(INST.VL_END_TIME,3,2) || ':' || SUBSTR(INST.VL_END_TIME,5,2)) EN_SON_ZAMAN,  ");
		sqlStrBuffer.append("  INST.INST_STAT TALIMAT_DURUMU,  ");
		sqlStrBuffer.append("  FROM_MEMBER.MBR_ID GONDEREN_UYE,  ");
		sqlStrBuffer.append("  FROM_AIM.MBR_ACC_NO GONDEREN_UYE_HESAP,  ");
		sqlStrBuffer.append("  FROM_SUB.SUB_ACC_CODE GONDEREN_UYE_ALT_HESAP,  ");
		sqlStrBuffer.append("  TO_MEMBER.MBR_ID ALAN_UYE,  ");
		sqlStrBuffer.append("  TO_AIM.MBR_ACC_NO ALAN_UYE_HESAP,  ");
		sqlStrBuffer.append("  TO_SUB.SUB_ACC_CODE ALAN_UYE_ALT_HESAP,  ");
		sqlStrBuffer.append("  ISIN.ISIN ISIN,  ");
		sqlStrBuffer.append("  MIC.MIC MIC,  ");
		sqlStrBuffer.append("  SAD.ADD_DEF_CODE EK_TANIM,  ");
		sqlStrBuffer.append("  INST.AMOUNT MIKTAR,  ");
		sqlStrBuffer.append("  INST.REMAINDER KALAN, ");
		sqlStrBuffer.append("  INST.PIECED PARCALI,  ");
		sqlStrBuffer.append("  INST.PRIORITY ONCELIK,  ");
		sqlStrBuffer.append("  TX.TRANSACTION_ID HAREKET_ID,  ");
		sqlStrBuffer.append("  TO_CHAR(TX.TRANSACTION_DATE,'DD/MM/YYYY') HAREKET_TARIHI,  ");
		sqlStrBuffer.append(
				"  DECODE(TX.TRANSACTION_TIME, NULL, '', SUBSTR(TX.TRANSACTION_TIME,0,2) || ':' ||SUBSTR(TX.TRANSACTION_TIME,3,2) || ':' ||SUBSTR(TX.TRANSACTION_TIME,5,2)) HAREKET_ZAMANI,  ");
		sqlStrBuffer.append("  NVL(TX.AMOUNT,0) HAREKET_MIKTARI,  ");
		if (!inBag.existsBagKey("REPORT_TYPE"))
			sqlStrBuffer.append("  INST.OBJID TALIMAT, ");
		sqlStrBuffer.append("  INST.MSG_SEQ_NO MESAJ_SIRA_NO, ");
		sqlStrBuffer.append("  MBR_USERS.MBR_USERCODE KULLANICI_KODU ");
		sqlStrBuffer.append("FROM  ");
		sqlStrBuffer.append("    ISINS ISIN,  ");
		sqlStrBuffer.append("    ISINS_MICS IM,  ");
		sqlStrBuffer.append("    MICS MIC,  ");
		sqlStrBuffer.append("    SUB_ACCOUNTS FROM_SUB,  ");
		sqlStrBuffer.append("    SUB_ACCOUNTS TO_SUB,  ");
		sqlStrBuffer.append("    ACCOUNTS FROM_ACC,  ");
		sqlStrBuffer.append("    ACCOUNTS TO_ACC,  ");
		sqlStrBuffer.append("    MEMBERS FROM_MEMBER,  ");
		sqlStrBuffer.append("    MEMBERS TO_MEMBER,  ");
		sqlStrBuffer.append("    TRANSACTIONS TX,  ");
		sqlStrBuffer.append("    MESSAGES MESSAGES,  ");
		sqlStrBuffer.append("    INST_CODES IC,  ");
		sqlStrBuffer.append("    INSTRUCTIONS INST, ");
		sqlStrBuffer.append("    ACCS_IN_MBRS FROM_AIM, ");
		sqlStrBuffer.append("    ACCS_IN_MBRS TO_AIM, ");
		sqlStrBuffer.append("    SEC_ADDITIONAL_DEFS SAD, ");
		sqlStrBuffer.append("    MBR_USERS ");
		sqlStrBuffer.append("WHERE  ");
		sqlStrBuffer.append("  ( IM.ISIN_OID=ISIN.OBJID ) AND  ");
		sqlStrBuffer.append("  ( IM.MIC_OID=MIC.OBJID ) AND  ");
		sqlStrBuffer.append("  ( TX.INST_OID(+)=INST.OBJID ) AND  ");
		sqlStrBuffer.append("  ( INST.FROM_MBR_ID_OID = FROM_MEMBER.OBJID ) AND  ");
		sqlStrBuffer.append("  ( INST.TO_MBR_ID_OID = TO_MEMBER.OBJID ) AND  ");
		sqlStrBuffer.append("  ( INST.TO_SUB_ACC_CODE_OID = TO_SUB.OBJID ) AND  ");
		sqlStrBuffer.append("  ( INST.FROM_SUB_ACC_CODE_OID = FROM_SUB.OBJID ) AND  ");
		sqlStrBuffer.append("  ( INST.FROM_CSD_ACC_ID_OID = FROM_ACC.OBJID(+) ) AND  ");
		sqlStrBuffer.append("  ( INST.TO_CSD_ACC_ID_OID = TO_ACC.OBJID(+) ) AND  ");
		sqlStrBuffer.append("  ( INST.ISIN_MIC_OID = IM.OBJID ) AND  ");
		sqlStrBuffer.append("  ( INST.MSG_ID_OID = MESSAGES.OBJID ) AND ");
		sqlStrBuffer.append("  ( INST.INST_CODE_OID  = IC.OBJID ) AND  ");
		sqlStrBuffer.append("  ( TO_AIM.CSD_ACC_ID_OID = TO_ACC.OBJID) AND  ");
		sqlStrBuffer.append("  ( FROM_AIM.CSD_ACC_ID_OID = FROM_ACC.OBJID) AND    ");
		sqlStrBuffer.append("  ( TO_AIM.MBR_ID_OID = TO_MEMBER.OBJID)  AND    ");
		sqlStrBuffer.append("  ( FROM_AIM.MBR_ID_OID = FROM_MEMBER.OBJID) AND    ");
		sqlStrBuffer.append("  ( INST.ADD_DEF_CODE_OID = SAD.OBJID) AND ");
		sqlStrBuffer.append("  (MESSAGES.SDR_USERCODE_OID=MBR_USERS.OBJID ) ");

		if (!inBag.get("MESSAGE_ID").toString().equals("")) {
			sqlStrBuffer.append("and MESSAGES.MESSAGE_ID=? ");
			sqlSp.put("PARAMS", index++, "-1", inBag.get("MESSAGE_ID").toString());
		}
		if (!inBag.get("SENDER_REF").toString().equals("")) {
			sqlStrBuffer.append("and MESSAGES.SENDER_REF=? ");
			sqlSp.put("PARAMS", index++, "-1", inBag.get("SENDER_REF").toString());
		}
		if (!inBag.get("INST_SEQ_NO").toString().equals("")) {
			sqlStrBuffer.append("and INST.INST_SEQ_NO=? ");
			sqlSp.put("PARAMS", index++, "-1", inBag.get("INST_SEQ_NO").toString());
		}
		if (!inBag.get("VALOR_TARIHI").toString().equals("")) {
			sqlStrBuffer.append("AND INST.VL_START_DATE = TO_DATE(? ,'YYYYMMDD') ");
			sqlSp.put("PARAMS", index++, "-1", inBag.get("VALOR_TARIHI").toString());
		}
		if (!inBag.get("GONDEREN_UYE").toString().equals("")) {
			sqlStrBuffer.append("and FROM_MEMBER.MBR_ID=? ");
			sqlSp.put("PARAMS", index++, "-1", inBag.get("GONDEREN_UYE").toString());
		}
		if (!inBag.get("GONDEREN_HESAP").toString().equals("")) {
			sqlStrBuffer.append("and FROM_AIM.MBR_ACC_NO=? ");
			sqlSp.put("PARAMS", index++, "-1", inBag.get("GONDEREN_HESAP").toString());
		}
		if (!inBag.get("GONDEREN_ALT_HESAP").toString().equals("")) {
			sqlStrBuffer.append("and FROM_SUB.SUB_ACC_CODE=? ");
			sqlSp.put("PARAMS", index++, "-1", inBag.get("GONDEREN_ALT_HESAP").toString());
		}
		if (!inBag.get("ALAN_UYE").toString().equals("")) {
			sqlStrBuffer.append("and TO_MEMBER.MBR_ID=? ");
			sqlSp.put("PARAMS", index++, "-1", inBag.get("ALAN_UYE").toString());
		}

		if (!inBag.get("ALAN_HESAP").toString().equals("")) {
			sqlStrBuffer.append("and TO_AIM.MBR_ACC_NO=? ");
			sqlSp.put("PARAMS", index++, "-1", inBag.get("ALAN_HESAP").toString());
		}

		if (!inBag.get("ALAN_ALT_HESAP").toString().equals("")) {
			sqlStrBuffer.append("and TO_SUB.SUB_ACC_CODE=? ");
			sqlSp.put("PARAMS", index++, "-1", inBag.get("ALAN_ALT_HESAP").toString());
		}
		if (!inBag.get("TALIMAT_KODU").toString().equals("")) {
			sqlStrBuffer.append("and IC.INST_CODE=? ");
			sqlSp.put("PARAMS", index++, "-1", inBag.get("TALIMAT_KODU").toString());
		}
		if (!inBag.get("INST_STAT").toString().equals("")) {
			sqlStrBuffer.append("and INST.INST_STAT=? ");
			sqlSp.put("PARAMS", index++, "-1", inBag.get("INST_STAT").toString());
		}
		if (!inBag.get("INST_ID").toString().equals("")) {
			sqlStrBuffer.append("and INST.INST_ID=? ");
			sqlSp.put("PARAMS", index++, "-1", inBag.get("INST_ID").toString());
		}

		if (!inBag.get("ISIN1").toString().equals("")) {
			sqlStrBuffer.append("and ISIN.ISIN=? ");
			sqlSp.put("PARAMS", index++, "-1", inBag.get("ISIN1").toString());
		}

		if (!inBag.get("MIC").toString().equals("")) {
			sqlStrBuffer.append("and MIC.MIC=? ");
			sqlSp.put("PARAMS", index++, "-1", inBag.get("MIC").toString());
		}
		if (!inBag.get("ADD_DEF_CODE").toString().equals("")) {
			sqlStrBuffer.append("and SAD.ADD_DEF_CODE=? ");
			sqlSp.put("PARAMS", index++, "-1", inBag.get("ADD_DEF_CODE").toString());
		}

		if (!inBag.get("KULLANICI_KODU").toString().equals("")) {
			sqlStrBuffer.append("and MBR_USERS.MBR_USERCODE=? ");
			sqlSp.put("PARAMS", index++, "-1", inBag.get("KULLANICI_KODU").toString());
		}

		sqlStrBuffer.append("ORDER BY  ");
		sqlStrBuffer.append("  INST.INST_ID ASC,  ");
		sqlStrBuffer.append("  INST.INST_SEQ_NO ASC,  ");
		sqlStrBuffer.append("  MESSAGES.MESSAGE_ID ASC,  ");
		sqlStrBuffer.append("  TX.TRANSACTION_ID ASC ");

		selectStr = sqlStrBuffer.toString();
		sqlSp.put("SQL_STR", selectStr);
		return sqlSp;
	}

}
