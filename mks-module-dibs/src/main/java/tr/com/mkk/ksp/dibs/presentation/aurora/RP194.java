/*
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.dibs.presentation.aurora;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.cache.model.ReportInfo;
import tr.com.mkk.ksp.common.BigDecimalFormatter;
import tr.com.mkk.ksp.common.JdbcUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.common.report.orm.ReportField;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.ReportDefinitionModel;

/**
 * @author oatas
 *
 *         To change the template for this generated type comment go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
public class RP194 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws CSException, KSPException {

		String sqlStr = "";
		SP sqlSp = new SP();
		int index = 0;

		String KIYMET_KODU = bagIn.get("KIYMET_KODU").toString();
		String BAKIYE_TARIHI = bagIn.get("BAKIYE_TARIHI").toString();

		if (BAKIYE_TARIHI.equals(""))
			ExceptionHandler.throwCSException("Bakiye Tarihi Girmelisiniz!");

		sqlStr = sqlStr + " SELECT /*RP194 - Ödeme Yapılacak Kıymetler Mutabakat Raporu*/  	";
		sqlStr = sqlStr + " ISIN.ISIN KIYMET_KODU, 	";
		sqlStr = sqlStr + " A.TCMB_BAKIYE TCMB_BAKIYE, 	";
		sqlStr = sqlStr + " NVL(B.BALANCE,0) MKK_BAKIYE, 	";
		sqlStr = sqlStr + BAKIYE_TARIHI + " GUNCEL_TARIH, 0 FARK, 0 TOPLAM_FARK, 0 TOPLAM_TCMB_BAKIYE, 0 TOPLAM_MKK_BAKIYE ";
		sqlStr = sqlStr + " FROM  	";
		sqlStr = sqlStr + " ISINS_MICS IM, 	";
		sqlStr = sqlStr + " ISINS ISIN, 	";
		sqlStr = sqlStr + " MICS MCS,   	";
		sqlStr = sqlStr + " SEC_TYPES ST,  	";
		sqlStr = sqlStr + " SEC_CLASSES SC, 	";
		sqlStr = sqlStr + " ( 	";
		sqlStr = sqlStr + " SELECT 	";
		sqlStr = sqlStr + " ISIN_MIC_OID, 	";
		sqlStr = sqlStr + " NVL(SUM(TCMB_BAL.DOLASIM_BAKIYE),0) BALANCE 	";
		sqlStr = sqlStr + " FROM 	";
		sqlStr = sqlStr + " DIBS_TCMB_MKK_BAKIYE TCMB_BAL 	";
		sqlStr = sqlStr + " WHERE 	";
		sqlStr = sqlStr + " TCMB_BAL.BAKIYE_TARIHI = TO_DATE(?,'YYYYMMDD') 	";
		sqlStr = sqlStr + " GROUP BY 	";
		sqlStr = sqlStr + " ISIN_MIC_OID 	";
		sqlStr = sqlStr + " ) B, 	";
		sqlStr = sqlStr + " (SELECT ISIN_MIC_OID, DOYKM.ODEME_YAP_KIYMET_OID, 	";
		sqlStr = sqlStr + " NVL(SUM(DOYKM.MIKTAR),0) TCMB_BAKIYE 	";
		sqlStr = sqlStr + " FROM  	";
		sqlStr = sqlStr + " DIBS_ODEME_YAPILACAK_KIYMET DOYK, 	";
		sqlStr = sqlStr + " DIBS_ODEME_YAPILACAK_KIY_MIK DOYKM 	";
		sqlStr = sqlStr + " WHERE DOYK.OBJID=DOYKM.ODEME_YAP_KIYMET_OID(+) 	";
		sqlStr = sqlStr + " AND DOYK.MESAJ_TARIHI = TO_DATE(?,'YYYYMMDD') 	";
		sqlStr = sqlStr + " AND DOYK.RECORD_STATUS='A'  	";
		sqlStr = sqlStr + " AND DOYKM.RECORD_STATUS='A'  	";
		sqlStr = sqlStr + " GROUP BY   	";
		sqlStr = sqlStr + " ISIN_MIC_OID, 	";
		sqlStr = sqlStr + " DOYKM.ODEME_YAP_KIYMET_OID  	";
		sqlStr = sqlStr + " )A 	";
		sqlStr = sqlStr + " WHERE 	";
		sqlStr = sqlStr + " IM.OBJID=A.ISIN_MIC_OID 	";
		sqlStr = sqlStr + " AND IM.OBJID=B.ISIN_MIC_OID(+) 	";
		sqlStr = sqlStr + " AND IM.ISIN_OID=ISIN.OBJID 	";
		sqlStr = sqlStr + " AND SC.OBJID=ST.SEC_CLASS_CODE_OID 	";
		sqlStr = sqlStr + " AND ISIN.DET_CLASS_CODE=ST.SEC_TYPE_CODE 	";
		sqlStr = sqlStr + " AND SC.SEC_CLASS_CODE=? 	";
		sqlStr = sqlStr + " AND ISIN.ISIN LIKE ? 	";
		sqlStr = sqlStr + " AND ISIN.VADESI > TO_DATE(?,'YYYYMMDD') 	";
		sqlStr = sqlStr + " AND MCS.OBJID=IM.MIC_OID 	";
		sqlStr = sqlStr + " AND MCS.MIC=? 	";
		sqlStr = sqlStr + " AND MCS.RECORD_STATUS='A' 	";
		sqlStr = sqlStr + " AND ISIN.RECORD_STATUS='A' 	";
		sqlStr = sqlStr + " AND IM.RECORD_STATUS='A' 	";
		sqlStr = sqlStr + " AND ST.RECORD_STATUS='A' 	";
		sqlStr = sqlStr + " AND SC.RECORD_STATUS='A' 	";

		sqlStr = sqlStr + " ORDER BY ISIN 	";

		sqlSp.put("SQL_STR", sqlStr);

		sqlSp.put("PARAMS", index, "-1", BAKIYE_TARIHI);
		index++;
		sqlSp.put("PARAMS", index, "-1", BAKIYE_TARIHI);
		index++;
		sqlSp.put("PARAMS", index, "-1", KSPConstants.SECURITY_CLASS_CODE_DIBS);
		index++;
		sqlSp.put("PARAMS", index, "-1", KIYMET_KODU + "%");
		index++;
		sqlSp.put("PARAMS", index, "-1", BAKIYE_TARIHI);
		index++;
		sqlSp.put("PARAMS", index, "-1", KSPConstants.MICS_XIST);
		index++;

		return sqlSp;
	}

	public CSBag createReport(SP sqlSp) throws CSException {

		CSBag bagOut = new CSBag();
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet result = null;
		BigDecimal column3 = null;
		BigDecimal column4 = null;
		BigDecimal column5 = null;
		BigDecimal TOPLAM_TCMB_BAKIYE = new BigDecimal(0);
		BigDecimal TOPLAM_MKK_BAKIYE = new BigDecimal(0);
		BigDecimal TOPLAM_FARK = new BigDecimal(0);
		String tmpIsin = "";
		int scale = KSPConstants.REPORT_FIELD_DEFAULT_SCALE;
		try {

			String reportName = sqlSp.get("REPORT_NAME").toString();
			String dataSource = sqlSp.get("DATA_SOURCE").toString();
			ReportInfo reportInfo = new ReportDefinitionModel().findByReportName(reportName);

			conn = JdbcUtil.getConnection(dataSource);
			pstmt = JdbcUtil.prepareStatement(conn, sqlSp);
			result = pstmt.executeQuery();
			String fieldName = "";
			int rowRp = 0;
			while (result.next()) {
				if (rowRp > reportInfo.getReportDefinition().getMaxScreenRows()) {
					break;
				}
				int sizeReportField = reportInfo.getReportFields().size();
				ReportField reportField = null;
				for (int i = 0; i <= sizeReportField; i++) {
					if (i != sizeReportField) {
						reportField = (ReportField) reportInfo.getReportFields().get(i);
						fieldName = reportField.getFieldName();
					}
					String fieldValue = getFieldValue(result, fieldName);
					bagOut.put("CORE_DATA", rowRp, fieldName, fieldValue);
				}
				rowRp++;
			}

			for (int row = 0; row < bagOut.getSize("CORE_DATA"); row++) {

				if (row > reportInfo.getReportDefinition().getMaxScreenRows() + 5) {
					break;
				}

				String column1 = bagOut.get("CORE_DATA", row, "KIYMET_KODU").toString();
				bagOut.put("CORE_DATA", row, "KIYMET_KODU", column1);

				String balDate = bagOut.get("CORE_DATA", row, "GUNCEL_TARIH").toString();
				String BAKIYE_TARIHIStr = balDate.substring(6, 8) + "/" + balDate.substring(4, 6) + "/" + balDate.substring(0, 4);
				bagOut.put("CORE_DATA", row, "GUNCEL_TARIH", BAKIYE_TARIHIStr);

				column3 = parseString(bagOut.get("CORE_DATA", row, "TCMB_BAKIYE").toString());
				column4 = parseString(bagOut.get("CORE_DATA", row, "MKK_BAKIYE").toString());
				column5 = (column3.subtract(column4)); // FARK

				bagOut.put("CORE_DATA", row, "TCMB_BAKIYE", BigDecimalFormatter.getInstance().getTRFormattedValue(column3, scale));
				bagOut.put("CORE_DATA", row, "MKK_BAKIYE", BigDecimalFormatter.getInstance().getTRFormattedValue(column4, scale));
				bagOut.put("CORE_DATA", row, "FARK", BigDecimalFormatter.getInstance().getTRFormattedValue(column5, scale));

				TOPLAM_TCMB_BAKIYE = TOPLAM_TCMB_BAKIYE.add(column3);
				if (!tmpIsin.equals(column1))
					TOPLAM_MKK_BAKIYE = TOPLAM_MKK_BAKIYE.add(column4);
				TOPLAM_FARK = TOPLAM_FARK.add(column5);

				bagOut.put("CORE_DATA", row, "TOPLAM_TCMB_BAKIYE",
						BigDecimalFormatter.getInstance().getTRFormattedValue(TOPLAM_TCMB_BAKIYE.toString(), scale));
				bagOut.put("CORE_DATA", row, "TOPLAM_MKK_BAKIYE",
						BigDecimalFormatter.getInstance().getTRFormattedValue(TOPLAM_MKK_BAKIYE.toString(), scale));
				bagOut.put("CORE_DATA", row, "TOPLAM_FARK", BigDecimalFormatter.getInstance().getTRFormattedValue(TOPLAM_FARK.toString(), scale));
				tmpIsin = column1;
			}
			bagOut.put("REPORT_COUNT", bagOut.getSize("CORE_DATA"));

		}
		catch (Exception e) {
			ExceptionHandler.throwCSException(e);
		}
		finally {
			JdbcUtil.close(result);
			JdbcUtil.close(pstmt);
			JdbcUtil.close(conn);
		}

		return bagOut;
	}

	public BigDecimal parseString(String str) throws KSPException, CSException {
		BigDecimal bigDecimal = null;
		try {
			DecimalFormatSymbols symbols = new DecimalFormatSymbols();
			symbols.setGroupingSeparator('.');
			symbols.setDecimalSeparator(',');
			DecimalFormat decimalFormat = new DecimalFormat();
			decimalFormat.setDecimalFormatSymbols(symbols);
			decimalFormat.setParseBigDecimal(true);
			bigDecimal = (BigDecimal) decimalFormat.parse(str);

		}
		catch (Exception e) {
			ExceptionHandler.throwCSException(e);
		}
		return bigDecimal;
	}

}
