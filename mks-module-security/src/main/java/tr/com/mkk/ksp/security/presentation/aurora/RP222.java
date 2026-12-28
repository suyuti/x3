/*
 *
 * To change the template for this generated file go to
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.security.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.report.AbstractReport;

/**
 * @author oatas
 *
 *         To change the template for this generated type comment go to
 *         Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
public class RP222 extends AbstractReport {

	// private static final int MAX_REPORT_ROW =
	// ReportConstants.RP222_MAX_REPORT_ROWS;

	public SP generateSQLString(CSBag bagIn) throws CSException, KSPException {

		String sqlStr = "";
		SP sqlSp = new SP();
		int index = 0;

		String MODUL_NAME = bagIn.get("MODUL_NAME").toString();
		String TARIH1 = bagIn.get("TARIH1").toString();
		String TARIH2 = bagIn.get("TARIH2").toString();

		sqlStr = sqlStr
				+ " SELECT /*RP222 BAKİYE FARKLILIKLARI RAPORU*/ M.MESSAGE_ID, DECODE(BC.MODUL_NAME, 'RT','Rehin Teminat','HC','Haciz','HP','Hapis','GK','Genel Kurul Blokaj','PB','Opoze','Hepsi') MODUL_NAME, BC.DESCRIPTION, ";
		sqlStr = sqlStr + " TO_CHAR(BC.BAL_TARIH,'DD/MM/YYYY') BAL_TARIHI, MBR.MBR_ID, AIM.MBR_ACC_NO, SUB.SUB_ACC_CODE, ISIN.ISIN, ";
		sqlStr = sqlStr + " MIC.MIC, SAD.ADD_DEF_CODE,  ";
		sqlStr = sqlStr + " nvl(BC.MODULE_BALANCE,0) MODULE_BALANCE, nvl(BC.ACCOUNT_BALANCE,0) ACCOUNT_BALANCE, ";
		sqlStr = sqlStr + " TO_CHAR(BC.BATCH_START_DATE_TIME,'DD/MM/YYYY HH24:mi:ss') BATCH_START_DATE_TIME, ";
		sqlStr = sqlStr + " TO_CHAR(BC.BATCH_END_DATE_TIME,'DD/MM/YYYY HH24:mi:ss') BATCH_END_DATE_TIME ";
		sqlStr = sqlStr + " FROM MEMBERS MBR, ";
		sqlStr = sqlStr + " ACCS_IN_MBRS AIM, ";
		sqlStr = sqlStr + " ISINS ISIN, ";
		sqlStr = sqlStr + " SEC_ADDITIONAL_DEFS SAD, ";
		sqlStr = sqlStr + " ISINS_MICS ISMIC, ";
		sqlStr = sqlStr + " MICS MIC, ";
		sqlStr = sqlStr + " SUB_ACCOUNTS SUB, ";
		sqlStr = sqlStr + " BALANCES_COMPARISION BC, ";
		sqlStr = sqlStr + " MESSAGES M ";
		sqlStr = sqlStr + " WHERE BC.MBR_ID_OID = MBR.OBJID(+) ";
		sqlStr = sqlStr + " AND BC.CSD_ACC_ID_OID = AIM.CSD_ACC_ID_OID(+) ";
		sqlStr = sqlStr + " AND BC.SUB_ACC_CODE_OID = SUB.OBJID(+) ";
		sqlStr = sqlStr + " AND BC.ISIN_MIC_OID = ISMIC.OBJID(+) ";
		sqlStr = sqlStr + " AND BC.ADD_DEF_CODE_OID = SAD.OBJID(+) ";
		sqlStr = sqlStr + " AND ISMIC.ISIN_OID = ISIN.OBJID(+) ";
		sqlStr = sqlStr + " AND ISMIC.MIC_OID = MIC.OBJID(+) ";
		sqlStr = sqlStr + " AND BC.MSG_ID_OID = M.OBJID(+) ";
		sqlStr = sqlStr + " AND BC.RECORD_STATUS = 'A' ";
		sqlStr = sqlStr + " AND (MBR.RECORD_STATUS='A' OR MBR.OBJID IS NULL) ";
		sqlStr = sqlStr + " AND (AIM.RECORD_STATUS = 'A' OR AIM.OBJID IS NULL) ";
		sqlStr = sqlStr + " AND (SUB.RECORD_STATUS = 'A' OR SUB.OBJID IS NULL) ";
		sqlStr = sqlStr + " AND (ISIN.RECORD_STATUS = 'A' OR ISIN.OBJID IS NULL) ";
		sqlStr = sqlStr + " AND (MIC.RECORD_STATUS = 'A' OR MIC.OBJID IS NULL) ";
		sqlStr = sqlStr + " AND (SAD.RECORD_STATUS ='A' OR SAD.OBJID IS NULL) ";
		sqlStr = sqlStr + " AND (ISMIC.RECORD_STATUS= 'A' OR ISMIC.OBJID IS NULL) ";
		sqlStr = sqlStr + " AND (M.RECORD_STATUS = 'A' OR M.OBJID IS NULL) ";
		sqlStr = sqlStr + " AND BC.MODUL_NAME like ? ";
		sqlStr = sqlStr + " AND BC.BAL_TARIH BETWEEN TO_DATE(NVL(?,'00010101'), 'YYYYMMDD') AND TO_DATE(NVL(?,'99991231'),'YYYYMMDD') ";

		sqlStr = sqlStr + " ORDER BY BC.MSG_ID_OID, BC.CREATION_DATE ";

		sqlSp.put("SQL_STR", sqlStr);

		sqlSp.put("PARAMS", index, "-1", MODUL_NAME);
		index++;
		sqlSp.put("PARAMS", index, "-1", TARIH1);
		index++;
		sqlSp.put("PARAMS", index, "-1", TARIH2);
		index++;

		return sqlSp;
	}

}
