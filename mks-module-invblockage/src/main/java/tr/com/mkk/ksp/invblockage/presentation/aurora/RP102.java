
package tr.com.mkk.ksp.invblockage.presentation.aurora;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.JdbcUtil;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;

/**
 * @author toner
 * 
 *         Preferences - Java - Code Style - Code Templates
 */
public class RP102 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws CSException, KSPException {

		SP sqlSp = new SP();

		Connection conn = null;
		PreparedStatement preStmt = null;
		ResultSet result = null;

		String sqlStrDate1 = "SELECT to_char(max(settlement_date),'yyyymmdd') FROM settlement_calender sc WHERE sc.SETTLEMENT_DATE < ? AND sc.MIC_OID = '34' AND sc.XMARKET_CODE_OID = '4' AND RECORD_STATUS='A'";
		String date1 = "";

		try {
			conn = JdbcUtil.getConnection(KSPConstants.RAPORDS);
			preStmt = conn.prepareStatement(sqlStrDate1);
			preStmt.setDate(1, new Date(new MKKDateTime(true).getTimeInMillies()));
			result = preStmt.executeQuery();
			while (result.next())
				date1 = result.getString(1);
		}
		catch (SQLException e1) {
			ExceptionHandler.throwException(e1);
		}
		finally {
			JdbcUtil.close(result);
			JdbcUtil.close(preStmt);
			JdbcUtil.close(conn);
		}

		StringBuilder queryBuilder = new StringBuilder();
		queryBuilder.append("SELECT TO_CHAR (TRX.TRANSACTION_DATE, 'DD/MM/YYYY') TARIH, ");
		queryBuilder.append("		TRX.TRANSACTION_TIME SAAT,  ");
		queryBuilder.append("		MEM.MBR_ID KURUM_KODU, ");
		queryBuilder.append("		AIM.MBR_ACC_NO HESAP_NO,  ");
		queryBuilder.append("		ISI.ISIN ISIN,  ");
		queryBuilder.append("		SAD.ADD_DEF_CODE EK_TANIM, ");
		queryBuilder.append("		TRX.AMOUNT TUTAR,  ");
		queryBuilder.append("		TRX.TRANSACTION_ID ISLEM_NO ");
		queryBuilder.append("  FROM TRANSACTIONS TRX, ");
		queryBuilder.append("		ACCS_IN_MBRS AIM, ");
		queryBuilder.append("		ISINS_MICS IMICS, ");
		queryBuilder.append("		SEC_ADDITIONAL_DEFS SAD, ");
		queryBuilder.append("		ISINS ISI, ");
		queryBuilder.append("		INST_CODES INSTC, ");
		queryBuilder.append("		MEMBERS MEM ");
		queryBuilder.append(" WHERE TRX.TRANSACTION_DATE BETWEEN TO_DATE(?,'yyyymmdd') AND TO_DATE(?,'yyyymmdd') ");
		queryBuilder.append("	AND TRX.FROM_CSD_ACC_ID_OID = AIM.CSD_ACC_ID_OID ");
		queryBuilder.append("	AND TRX.ISIN_MIC_OID = IMICS.OBJID ");
		queryBuilder.append("	AND IMICS.ISIN_OID = ISI.OBJID ");
		queryBuilder.append("	AND TRX.ADD_DEF_CODE_OID = SAD.OBJID ");
		queryBuilder.append("	AND TRX.INST_CODE_OID = INSTC.OBJID ");
		queryBuilder.append("	AND MEM.OBJID = TRX.FROM_MBR_ID_OID ");

		int index = 0;

		sqlSp.put("PARAMS", index++, "-1", date1);
		sqlSp.put("PARAMS", index++, "-1", new MKKDateTime(true).toDateString());

		// KURUM_KODU
		String KURUM_KODU = bagIn.get("KURUM_KODU").toString();
		if (!KURUM_KODU.equals("")) {
			queryBuilder.append(" AND MEM.MBR_ID = ? ");
			sqlSp.put("PARAMS", index++, "-1", KURUM_KODU);
		}

		// ISLEM_NO
		String ISLEM_NO = bagIn.get("ISLEM_NO").toString();
		if (!ISLEM_NO.equals("")) {
			queryBuilder.append(" AND TRX.TRANSACTION_ID >= ? ");
			sqlSp.put("PARAMS", index++, "-1", ISLEM_NO);
		}

		// INST_KOD
		String INST_KOD = bagIn.get("INST_KOD").toString();
		if (!INST_KOD.equals("")) {
			queryBuilder.append(" AND INSTC.INST_CODE = ? ");
			sqlSp.put("PARAMS", index++, "-1", INST_KOD);
		}

		queryBuilder.append("order by TRX.TRANSACTION_ID ");

		sqlSp.put("SQL_STR", queryBuilder.toString());

		return sqlSp;
	}
}