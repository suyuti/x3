/*
 * Created on 16.Ara.2005
 *
 */
package tr.com.mkk.ksp.instruction.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;

/**
 * @author osari
 *
 */
public class RP135_1 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws CSException, KSPException {

		SP spOut = new SP();
		int index = 0;

		StringBuilder sqlStrBuffer = new StringBuilder("");
		sqlStrBuffer.append("/* RP135_1 */");
		sqlStrBuffer.append("  SELECT  ");
		sqlStrBuffer.append("  TO_CHAR(TRNS.TRANSACTION_DATE,'DD/MM/YYYY') HAREKET_TARIHI, ");
		sqlStrBuffer.append("  MBRS_1.MBR_ID GONDEREN_KURUM_KODU,  ");
		sqlStrBuffer.append("  AIM_1.MBR_ACC_NO GONDEREN_HESAP_NO,  ");
		sqlStrBuffer.append("  MBRS_2.MBR_ID ALAN_KURUM_KODU,  ");
		sqlStrBuffer.append("  AIM_2.MBR_ACC_NO ALAN_HESAP_NO,  ");
		sqlStrBuffer.append("  ISNS.ISIN ISIN,  ");
		sqlStrBuffer.append("  SAD.ADD_DEF_CODE EK_TANIM, ");
		sqlStrBuffer.append("  SUM(TRNS.AMOUNT) HAREKET_ADEDI ");
		sqlStrBuffer.append("  FROM  ");
		sqlStrBuffer.append("  TRANSACTIONS TRNS, ");
		sqlStrBuffer.append("  MEMBERS MBRS_1,  ");
		sqlStrBuffer.append("  ACCS_IN_MBRS AIM_1,  ");
		sqlStrBuffer.append("  ACCOUNTS ACCS_1, ");
		sqlStrBuffer.append("  ACCOUNT_CLASSES ACCSCLSS_1, ");
		sqlStrBuffer.append("  MEMBERS MBRS_2,  ");
		sqlStrBuffer.append("  MEMBERS MBRS_3,  ");
		sqlStrBuffer.append("  ACCS_IN_MBRS AIM_2,  ");
		sqlStrBuffer.append("  ACCOUNTS ACCS_2, ");
		sqlStrBuffer.append("  ACCOUNT_CLASSES ACCSCLSS_2, ");
		sqlStrBuffer.append("  ISINS_MICS IM,  ");
		sqlStrBuffer.append("  ISINS ISNS,  ");
		sqlStrBuffer.append("  SEC_ADDITIONAL_DEFS SAD, ");
		sqlStrBuffer.append("  INSTRUCTIONS INST,  ");
		sqlStrBuffer.append("  INST_CODES IC ");
		sqlStrBuffer.append("  WHERE  ");
		sqlStrBuffer.append("  TRNS.RECORD_STATUS='A' ");
		sqlStrBuffer.append("  AND MBRS_1.RECORD_STATUS (+) ='A' ");
		sqlStrBuffer.append("  AND AIM_1.RECORD_STATUS (+)='A'   ");
		sqlStrBuffer.append("  AND MBRS_2.RECORD_STATUS (+)='A'   ");
		sqlStrBuffer.append("  AND ACCS_1.RECORD_STATUS (+)='A'  ");
		sqlStrBuffer.append("  AND ACCSCLSS_1.RECORD_STATUS(+)='A'  ");
		sqlStrBuffer.append("  AND AIM_2.RECORD_STATUS(+)='A' ");
		sqlStrBuffer.append("  AND ACCS_2.RECORD_STATUS(+)='A' ");
		sqlStrBuffer.append("  AND ACCSCLSS_2.RECORD_STATUS(+)='A' ");
		sqlStrBuffer.append("  AND IM.RECORD_STATUS='A'  ");
		sqlStrBuffer.append("  AND ISNS.RECORD_STATUS='A'  ");
		sqlStrBuffer.append("  AND SAD.RECORD_STATUS='A'  ");
		sqlStrBuffer.append("  AND INST.RECORD_STATUS='A'  ");
		sqlStrBuffer.append("  AND IC.RECORD_STATUS='A' ");
		sqlStrBuffer.append("  AND INST.FROM_CSD_ACC_ID_OID=AIM_1.CSD_ACC_ID_OID(+) ");
		sqlStrBuffer.append("  AND AIM_1.MBR_ID_OID=MBRS_1.OBJID(+)  ");
		sqlStrBuffer.append("  AND AIM_1.CSD_ACC_ID_OID=ACCS_1.OBJID(+) ");
		sqlStrBuffer.append("  AND ACCS_1.ACC_CLASS_OID=ACCSCLSS_1.OBJID(+) ");
		sqlStrBuffer.append("  AND INST.TO_CSD_ACC_ID_OID=AIM_2.CSD_ACC_ID_OID(+) ");
		sqlStrBuffer.append("  AND AIM_2.CSD_ACC_ID_OID=ACCS_2.OBJID(+) ");
		sqlStrBuffer.append("  AND ACCS_2.ACC_CLASS_OID=ACCSCLSS_2.OBJID(+) ");
		sqlStrBuffer.append("  AND AIM_2.MBR_ID_OID=MBRS_2.OBJID(+)  ");
		sqlStrBuffer.append("  AND ISNS.MBR_ID_OID=MBRS_3.OBJID ");
		sqlStrBuffer.append("  AND INST.OBJID=TRNS.INST_OID ");
		sqlStrBuffer.append("  AND INST.ISIN_MIC_OID=IM.OBJID  ");
		sqlStrBuffer.append("  AND IM.ISIN_OID=ISNS.OBJID  ");
		sqlStrBuffer.append("  AND INST.ADD_DEF_CODE_OID=SAD.OBJID ");
		sqlStrBuffer.append("  AND INST.INST_CODE_OID=IC.OBJID ");
		sqlStrBuffer.append("  AND ACCSCLSS_1.ACC_CLASS='17'  ");
		sqlStrBuffer.append("  AND (ACCSCLSS_2.ACC_CLASS='5' OR ACCSCLSS_2.ACC_CLASS='6') ");
		sqlStrBuffer.append("  AND MBRS_3.MBR_ID LIKE NVL(?,'%') ");
		sqlStrBuffer.append("  AND ISNS.ISIN LIKE NVL(?,'%') ");
		sqlStrBuffer.append("  AND SAD.ADD_DEF_CODE LIKE NVL(?,'%') ");
		sqlStrBuffer.append("  AND TRNS.TRANSACTION_DATE=TO_DATE (?, 'yyyymmdd') ");
		sqlStrBuffer.append("  GROUP BY  ");
		sqlStrBuffer.append("  TRNS.TRANSACTION_DATE, ");
		sqlStrBuffer.append("  MBRS_1.MBR_ID,  ");
		sqlStrBuffer.append("  AIM_1.MBR_ACC_NO,  ");
		sqlStrBuffer.append("  MBRS_2.MBR_ID, ");
		sqlStrBuffer.append("  MBRS_3.MBR_ID,  ");
		sqlStrBuffer.append("  AIM_2.MBR_ACC_NO,  ");
		sqlStrBuffer.append("  ISNS.ISIN,  ");
		sqlStrBuffer.append("  SAD.ADD_DEF_CODE ");

		spOut.put("PARAMS", index++, "-1", bagIn.get("MBR_ID").toString());
		spOut.put("PARAMS", index++, "-1", bagIn.get("ISIN").toString());
		spOut.put("PARAMS", index++, "-1", bagIn.get("EK_TANIM").toString());
		spOut.put("PARAMS", index++, "-1", bagIn.get("TARIH_1").toString());

		spOut.put("SQL_STR", sqlStrBuffer.toString());
		return spOut;
	}

}
