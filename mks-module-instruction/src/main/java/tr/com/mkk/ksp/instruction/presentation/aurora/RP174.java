/*
 * Created on 30.Apr.2006
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.instruction.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;

/**
 * Java class to produce the report SQL for RP174 report.
 * 
 * @author bzkaracol, seren
 *
 */
public class RP174 extends AbstractReport {

	public SP generateDWSQLString(CSBag inBag) throws CSException, KSPException {

		SP sqlSp = new SP();
		int index = 0;

		StringBuilder sb = new StringBuilder();
		sb.append("SELECT TO_DATE (DATE_OID, 'yyyymmdd') TARIH, M.MBR_ID UYE_KODU, ");
		sb.append("M.MBR_TITLE UNVANI, IM.MIC MIC, IM.ISIN ISIN, SAD.ADD_DEF_CODE EK_TANIM, ");
		sb.append("IM.EXCH_CODE BORSA_KODU, SUM (BALANCE_ACC) BAKIYE ");
		sb.append("FROM VERA.BALANCES_ACC B, ");
		sb.append("VERA.ISINS_MICS IM, ");
		sb.append("VERA.MEMBERS M, ");
		sb.append("VERA.SEC_ADDITIONAL_DEFS SAD ");
		sb.append("WHERE 1=1  ");

		if (!inBag.get("TARIH").toString().equals("")) {
			sb.append("AND B.DATE_OID = ? ");
			sqlSp.put("PARAMS", index++, "-1", inBag.get("TARIH").toString());
		}

		sb.append("AND B.MBR_OID = M.MBR_OID ");
		sb.append("AND B.ISIN_MIC_OID = IM.ISIN_MIC_OID ");
		sb.append("AND B.ADD_DEF_OID = SAD.ADD_DEF_OID ");
		sb.append("AND IM.RECORD_STATUS = 'A' ");
		sb.append("AND M.RECORD_STATUS = 'A' ");
		sb.append("AND SAD.RECORD_STATUS = 'A' ");

		if (!inBag.get("IHR_MBR_ID").toString().equals("")) {
			sb.append("AND IM.IHR_MBR_ID = ?  ");
			sqlSp.put("PARAMS", index++, "-1", inBag.get("IHR_MBR_ID").toString());
		}

		if (!inBag.get("MBR1_ID").toString().equals("") && !inBag.get("MBR2_ID").toString().equals("")) {
			sb.append("AND M.MBR_ID BETWEEN ? AND ? ");
			sqlSp.put("PARAMS", index++, "-1", inBag.get("MBR1_ID").toString());
			sqlSp.put("PARAMS", index++, "-1", inBag.get("MBR2_ID").toString());
		}

		if (!inBag.get("ISIN_1").toString().equals("") && !inBag.get("ISIN_2").toString().equals("")) {
			sb.append("AND IM.ISIN BETWEEN ? AND ? ");
			sqlSp.put("PARAMS", index++, "-1", inBag.get("ISIN_1").toString());
			sqlSp.put("PARAMS", index++, "-1", inBag.get("ISIN_2").toString());
		}

		if (!inBag.get("BORSA_KODU").toString().equals("")) {
			sb.append("AND IM.EXCH_CODE = ?  ");
			sqlSp.put("PARAMS", index++, "-1", inBag.get("BORSA_KODU").toString());
		}

		sb.append(" and B.SEC_CLASS_OID IN (SELECT SEC_CLASS_OID FROM VERA.SEC_CLASSES WHERE SEC_CLASS_CODE IN ( ?, ?))   ");
		sb.append("GROUP BY TO_DATE (DATE_OID, 'yyyymmdd') , M.MBR_ID , ");
		sb.append("M.MBR_TITLE , IM.MIC, IM.ISIN, SAD.ADD_DEF_CODE , ");
		sb.append("IM.EXCH_CODE ");
		
		sqlSp.put("PARAMS", index++, "-1", KSPConstants.SECURITY_CLASS_CODE_FON);
		sqlSp.put("PARAMS", index++, "-1", KSPConstants.SECURITY_CLASS_CODE_BORSA_YATIRIM_FONU);

		sqlSp.put("SQL_STR", sb.toString());

		return sqlSp;
	}

	public SP generateSQLString(CSBag inBag) throws CSException, KSPException {

		SP sqlSp = new SP();
		int index = 0;

		StringBuilder sb = new StringBuilder();
		sb.append("	SELECT   B.BAL_TARIH TARIH,	 ");
		sb.append("	         M.MBR_ID UYE_KODU,	 ");
		sb.append("	         M.TITLE UNVANI,	 ");
		sb.append("	         MIC.MIC MIC,	 ");
		sb.append("	         I.ISIN ISIN,	 ");
		sb.append("	         SAD.ADD_DEF_CODE EK_TANIM,	 ");
		sb.append("	         IM.EXCH_CODE BORSA_KODU,	 ");
		sb.append("	         SUM (BALANCE) BAKIYE	 ");
		sb.append("	    FROM BALANCES B,	 ");
		sb.append("	         ISINS_MICS IM,	 ");
		sb.append("	         ISINS I,	 ");
		sb.append("	         SEC_TYPES ST, ");
		sb.append("	         SEC_CLASSES SC, ");
		sb.append("	         MICS MIC,	 ");
		sb.append("	         MEMBERS M,	 ");
		sb.append("	         MEMBERS MEM,	 ");
		sb.append("	         SEC_ADDITIONAL_DEFS SAD	 ");
		sb.append("	   WHERE IM.RECORD_STATUS = 'A'	 ");
		sb.append("	         AND M.RECORD_STATUS = 'A'	 ");
		sb.append("	         AND MIC.RECORD_STATUS = 'A'	 ");
		sb.append("	         AND I.RECORD_STATUS = 'A'	 ");
		sb.append("	         AND SAD.RECORD_STATUS = 'A'	 ");
		sb.append("	         AND ST.RECORD_STATUS = 'A'	 ");
		sb.append("	         AND SC.RECORD_STATUS = 'A'	 ");
		sb.append("	         AND IM.ISIN_OID = I.OBJID	 ");
		sb.append("	         AND IM.MIC_OID = MIC.OBJID	 ");
		sb.append("	         AND B.MBR_ID_OID = M.OBJID	 ");
		sb.append("	         AND B.ISIN_MIC_OID = IM.OBJID	 ");
		sb.append("	         AND B.ADD_DEF_CODE_OID = SAD.OBJID	 ");
		sb.append("	         AND I.MBR_ID_OID = MEM.OBJID	 ");
		sb.append("	         AND I.DET_CLASS_CODE = ST.SEC_TYPE_CODE ");
		sb.append("	         	       AND ST.SEC_CLASS_CODE_OID = SC.OBJID ");
		sb.append("	         	       AND SC.SEC_CLASS_CODE IN (?, ?) ");

		sqlSp.put("PARAMS", index++, "-1", KSPConstants.SECURITY_CLASS_CODE_FON);
		sqlSp.put("PARAMS", index++, "-1", KSPConstants.SECURITY_CLASS_CODE_BORSA_YATIRIM_FONU);

		if (!inBag.get("IHR_MBR_ID").toString().equals("")) {
			sb.append("	AND MEM.MBR_ID = ?	 ");
			sqlSp.put("PARAMS", index++, "-1", inBag.get("IHR_MBR_ID").toString());
		}

		if (!inBag.get("MBR1_ID").toString().equals("") && !inBag.get("MBR2_ID").toString().equals("")) {
			sb.append(" AND M.MBR_ID BETWEEN ? AND ? ");
			sqlSp.put("PARAMS", index++, "-1", inBag.get("MBR1_ID").toString());
			sqlSp.put("PARAMS", index++, "-1", inBag.get("MBR2_ID").toString());
		}

		if (!inBag.get("ISIN_1").toString().equals("") && !inBag.get("ISIN_2").toString().equals("")) {
			sb.append(" AND I.ISIN BETWEEN ? AND ? ");
			sqlSp.put("PARAMS", index++, "-1", inBag.get("ISIN_1").toString());
			sqlSp.put("PARAMS", index++, "-1", inBag.get("ISIN_2").toString());
		}

		if (!inBag.get("BORSA_KODU").toString().equals("")) {
			sb.append("AND IM.EXCH_CODE = ?  ");
			sqlSp.put("PARAMS", index++, "-1", inBag.get("BORSA_KODU").toString());
		}
		if (!inBag.get("TARIH").toString().equals("")) {
			sb.append(" AND B.BAL_TARIH = TO_DATE( ? ,'yyyymmdd')	 ");
			sqlSp.put("PARAMS", index++, "-1", inBag.get("TARIH").toString());
		}

		sb.append("	GROUP BY B.BAL_TARIH, ");
		sb.append("	         M.MBR_ID,	 ");
		sb.append("	         M.TITLE,	 ");
		sb.append("	         MIC.MIC,	 ");
		sb.append("	         I.ISIN,	 ");
		sb.append("	         SAD.ADD_DEF_CODE,	 ");
		sb.append("	         IM.EXCH_CODE	 ");

		sqlSp.put("SQL_STR", sb.toString());
		return sqlSp;
	}
}
