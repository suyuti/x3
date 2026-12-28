/*
 * Created on 22.Mar.2005
 *
 * Window - Preferences - Java - Code Style - Code Templates
 */
package tr.com.mkk.ksp.management.presentation.aurora;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.cache.model.ReportInfo;
import tr.com.mkk.ksp.common.JdbcUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.common.report.orm.ReportField;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.ReportDefinitionModel;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

public class RP128 extends AbstractReport {

	public CSBag createReport(SP sqlSP) throws CSException {
		CSBag bagOut = new CSBag();
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet result = null;

		try {
			String reportName = sqlSP.get("REPORT_NAME").toString();
			String dataSource = sqlSP.get("DATA_SOURCE").toString();
			ReportInfo reportInfo = new ReportDefinitionModel().findByReportName(reportName);
			conn = JdbcUtil.getConnection(dataSource);
			pstmt = JdbcUtil.prepareStatement(conn, sqlSP);
			result = pstmt.executeQuery();
			int row = 0;
			while (result.next()) {
				if (row > reportInfo.getReportDefinition().getMaxScreenRows() + 5) {
					break;
				}
				for (int i = 0; i < reportInfo.getReportFields().size(); i++) {
					ReportField reportField = (ReportField) reportInfo.getReportFields().get(i);
					String fieldValue = getFieldValue(result, reportField.getFieldName());

					bagOut.put("CORE_DATA", row, reportField.getFieldTitle(), fieldValue);
				}

				bagOut.put("CORE_DATA", row, "KAYIT_SAYISI_GUNCEL", row + 1);
				bagOut.put("CORE_DATA", row, "KAYIT_SAYISI", result.getString("KAYIT"));
				row++;
			}
			bagOut.put("REPORT_COUNT", String.valueOf(row));

		}
		catch (KSPException e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
			ExceptionHandler.throwCSException(e);
		}
		catch (SQLException e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
			ExceptionHandler.throwCSException(e);
		}
		finally {
			JdbcUtil.close(result);
			JdbcUtil.close(pstmt);
			JdbcUtil.close(conn);
		}
		return bagOut;
	}

	public SP generateSQLString(CSBag bagIn) throws CSException, KSPException {
		int index = 0;
		SP sqlSp = new SP();

		String sqlStr = "/* RP128 - DOSYA AKTARIM ISLEM RAPORLARI - RP128.java */ ";

		sqlStr += "SELECT MBR.MBR_ID UYE, " +
				"MSGS.MESSAGE_ID MESAJ_ID, " +
				"MSG.MSG_TYPE MESAJ_TIPI, " +
				"TO_CHAR (LOGS.CREATION_DATE, 'YYYYMMDD') GONDERME_TARIHI, " +
				"LOGS.CREATION_TIME GONDERME_SAATI, " +
				"LOGS.MSG_SEQ_NO EMIR_SIRA_NO, " +
				"MFS.MSG_FUNCTION MESAJ_FONKSIYONU, " +
				"NVL (LOGS.DYNAMIC_ERROR_MESSAGE,(ERR.ERROR_CODE || ':' || ERR.ERROR_DESC)) EMIR_SONUCU, " +
				"LOGS.CSV_ROW OKUTULAN_CSV_ICERIGI, " +
				"DECODE (MSGS.ORDER_COUNT, NULL, ' ', MSGS.ORDER_COUNT) KAYIT, " +
				"ERR.ERROR_DESC EMIR_SONUC_ACIKLAMA " +
				"FROM " +
				"(SELECT MSG_DETAIL.MSG_ID_OID, " +
				"MSG_DETAIL.CREATION_DATE, " +
				"MSG_DETAIL.CREATION_TIME, " +
				"MSG_DETAIL.MSG_SEQ_NO, " +
				"MSG_DETAIL.ERROR_CODE_OID, " +
				"MSG_DETAIL.DYNAMIC_ERROR_MESSAGE, " +
				"TO_CHAR (MSG_DETAIL.MSG_DETAIL) AS CSV_ROW " +
				"FROM MESSAGE_DETAILS MSG_DETAIL " +
				"WHERE MSG_DETAIL.RECORD_STATUS = 'A' " +
		        "AND LENGTH (MSG_DETAIL.MSG_DETAIL) < 4000 ) LOGS, " +
		        "ERROR_CODES ERR, " +
		        "MSG_TYPES MSG, " +
		        "MESSAGES MSGS, " +
		        "MEMBERS MBR, " +
		        "MSG_FUNCTIONS MFS " +
		        "WHERE ERR.RECORD_STATUS = 'A' " +
		        "AND MSGS.RECORD_STATUS = 'A' " +
		        "AND LOGS.ERROR_CODE_OID = ERR.OBJID " +
		        "AND LOGS.MSG_ID_OID = MSGS.OBJID " +
		        "AND MSGS.SDR_MBR_ID_OID = MBR.OBJID " +
		        "AND MSGS.MSG_FUNCTION_OID = MFS.OBJID " +
		        "AND MSGS.MSG_TYPE_OID = MSG.OBJID ";

		// MESSAGE_ID
		String MESAJ_ID = bagIn.get("MESAJ_ID").toString();
		if (!MESAJ_ID.equals("")) {
			sqlStr = sqlStr + "AND MSGS.MESSAGE_ID=? ";
			sqlSp.put("PARAMS", index, "-1", MESAJ_ID);
			index++;
		}

		// EMIR_SONUCU
		String EMIR_SONUCU = bagIn.get("EMIR_SONUCU").toString();
		if (EMIR_SONUCU.equals("0")) {
			sqlStr = sqlStr + "AND NOT(ERR.ERROR_CODE ='" + ErrorConstants._0000_errorCode + "') ";
		}
		else if (EMIR_SONUCU.equals("1")) {
			sqlStr = sqlStr + "AND ERR.ERROR_CODE ='" + ErrorConstants._0000_errorCode + "' ";
		}

		// UYE
		String UYE = bagIn.get("UYE").toString();
		if (!UYE.equals("")) {
			sqlStr = sqlStr + "AND MBR.MBR_ID=? ";
			sqlSp.put("PARAMS", index, "-1", UYE);
			index++;
		}

		// GONDERME_TARIHI
		String GONDERME_TARIHI = bagIn.get("GONDERME_TARIHI").toString();
		if (!GONDERME_TARIHI.equals("")) {
			sqlStr = sqlStr + "AND MSGS.RECEIVED_DATE=TO_DATE(?,'YYYYMMDD') ";
			sqlSp.put("PARAMS", index, "-1", GONDERME_TARIHI);
			index++;
		}

		// MESAJ_TIPI
		String MESAJ_TIPI = bagIn.get("MESAJ_TIPI").toString();
		if (!MESAJ_TIPI.equals("")) {
			sqlStr = sqlStr + "AND MSG.MSG_TYPE=? ";
			sqlSp.put("PARAMS", index, "-1", MESAJ_TIPI);
			index++;
		}

		// MESAJ_FONKSIYONU
		String MESAJ_FONKSIYONU = bagIn.get("MESAJ_FONKSIYONU").toString();
		if (!MESAJ_FONKSIYONU.equals("")) {
			sqlStr = sqlStr + "AND MFS.MSG_FUNCTION=? ";
			sqlSp.put("PARAMS", index, "-1", MESAJ_FONKSIYONU);
			index++;
		}

		sqlStr += " ORDER BY MSGS.MESSAGE_ID ASC, LOGS.MSG_SEQ_NO ";

		sqlSp.put("SQL_STR", sqlStr);
		return sqlSp;
	}

}