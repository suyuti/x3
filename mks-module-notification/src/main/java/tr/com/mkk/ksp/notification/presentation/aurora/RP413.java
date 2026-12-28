package tr.com.mkk.ksp.notification.presentation.aurora;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.common.base.SP;

public class RP413 extends AbstractReport {
	
	public SP generateSQLString(CSBag bagIn) throws Exception {
		
		String valorDate = bagIn.get("VALOR_DATE").toString();

		SP spOut = new SP();
		
		StringBuilder sqlStr = new StringBuilder();
				
		sqlStr.append(" SELECT 'EXBR' FUNCTION, DC.DVP_CONTRACTNO END_TO_END_ID, TO_CHAR (DC.VALOR_DATE, 'YYYYMMDD') SETTLEMENT_DATE, MF.MBR_ID DBTR, MT.MBR_ID CDTR, ");
		sqlStr.append("         AIMF.MBR_ACC_NO DBTR_ACC, AIMT.MBR_ACC_NO CDTR_ACC, ");
		sqlStr.append("   		I.ISIN ISIN, DC.DVP_AMOUNT QUANTITY, ");
		sqlStr.append("			(   SELECT 	SUM (amount - REMAINDER) ");
		sqlStr.append("			      FROM 	INSTRUCTIONS INS ");
		sqlStr.append("			     WHERE  INS.MSG_ID_OID = DC.MSG_ID_OID ");
		sqlStr.append("                AND 	INS.MSG_SEQ_NO = DC.MSG_SEQ_NO ");
		sqlStr.append("				   AND 	INST_CODE_OID = (SELECT OBJID FROM INST_CODES WHERE INST_CODE = 'SVBLK')) TOTAL_RESERVED_QUANTITY, ");
		sqlStr.append("	   NVL  ( ( SELECT 	SUM (amount - REMAINDER) ");
		sqlStr.append("				  FROM 	INSTRUCTIONS INS ");
		sqlStr.append("				 WHERE  INS.MSG_ID_OID = DC.MSG_ID_OID ");
		sqlStr.append("                AND  INS.MSG_SEQ_NO = DC.MSG_SEQ_NO ");
		sqlStr.append("				   AND  INST_CODE_OID = (SELECT OBJID FROM INST_CODES WHERE INST_CODE = 'SVTRN')),0) SETTLED_QUANTITY ");
		sqlStr.append("   FROM  DVP_CONTRACTS DC, MEMBERS MF, MEMBERS MT, ACCS_IN_MBRS AIMF, ACCS_IN_MBRS AIMT, ISINS I, ISINS_MICS IM, MESSAGES M, MSG_FUNCTIONS MFUN ");
		sqlStr.append("	 WHERE  DC.RECORD_STATUS = 'A' ");
		sqlStr.append("    AND  MF.RECORD_STATUS = 'A' ");
		sqlStr.append("    AND  MT.RECORD_STATUS = 'A' ");
		sqlStr.append("    AND  AIMF.RECORD_STATUS = 'A' ");
		sqlStr.append("    AND  AIMT.RECORD_STATUS = 'A' ");
		sqlStr.append("    AND  I.RECORD_STATUS = 'A' ");
		sqlStr.append("    AND  IM.RECORD_STATUS = 'A' ");
		sqlStr.append("    AND  DC.SDR_MBR_ID_OID = MF.OBJID ");
		sqlStr.append("    AND  DC.RCV_MBR_ID_OID = MT.OBJID ");
		sqlStr.append("	   AND  DC.SDR_ACC_ID_OID = AIMF.CSD_ACC_ID_OID ");
		sqlStr.append("	   AND  DC.RCV_ACC_ID_OID = AIMT.CSD_ACC_ID_OID ");
		sqlStr.append("    AND  DC.ISIN_MIC_OID = IM.OBJID ");
		sqlStr.append("	   AND  DC.DVP_OP_STAT IN ('OK', 'KO') ");
		sqlStr.append("    AND  IM.ISIN_OID = I.OBJID ");
		sqlStr.append("    AND  DC.MSG_ID_OID = M.OBJID ");
		sqlStr.append("    AND  M.MSG_FUNCTION_OID = MFUN.OBJID ");
		sqlStr.append("    AND  MFUN.MSG_FUNCTION  NOT IN ('SEND_DVP_CONTRACTS', 'SEND_DVP_CONTRACTS_BB') ");
	
		
		if(StringUtils.isNotBlank(valorDate)) {				
			sqlStr.append(" AND DC.VALOR_DATE = TO_DATE(?,'YYYYMMDD') ");
			spOut.put("PARAMS", 0, "-1", valorDate);				
		}
				
		spOut.put("SQL_STR", sqlStr.toString());
				
		return spOut;

	}

}
