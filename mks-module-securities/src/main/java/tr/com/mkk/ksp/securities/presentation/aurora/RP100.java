package tr.com.mkk.ksp.securities.presentation.aurora;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.util.ArrayList;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.cache.model.ReportInfo;
import tr.com.mkk.ksp.common.JdbcUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.ReportDefinitionModel;

@Component(name = MksComponent.Securities)
public class RP100 extends AbstractReport {
	private static final String CSV_DELIMITER = KSPConstants.CSV_DELIMITER_SEMICOLON;

	public SP generateSQLString(CSBag bagIn) throws Exception {
		SP sqlSp = new SP();
		int index = 0;
		if ((bagIn.get("SEC_CLASS").toString()).length() == 0 || bagIn.get("SEC_CLASS") == null || bagIn.get("SEC_CLASS").toString().equals(" "))
			ExceptionHandler.throwCSException("Kıymet Sınıfı boş olamaz.");

		String sqlStr = " /* RP100 Geçerli Kupon Raporu */ ";
		sqlStr = sqlStr + "SELECT DISTINCT ISIN.ISIN, ISIN.ISIN_DESC, DEN.PREEMPTIVE_COUPONNO, ";
		sqlStr = sqlStr + "DEN.DIVIDENT_COUPONNO, DEN.SERIES, DEN.SERIES_GROUP ";
		sqlStr = sqlStr + "FROM ISINS ISIN, DENOMINATIONS DEN, SEC_CLASSES SC, SEC_TYPES ST ";
		sqlStr = sqlStr + "WHERE ISIN.OBJID = DEN.ISIN_OID ";
		sqlStr = sqlStr + "AND (den.payment_ban_stat not in ('I','X') or den.PAYMENT_BAN_STAT is null) ";
		sqlStr = sqlStr + "AND ISIN.RECORD_STATUS = 'A' ";
		sqlStr = sqlStr + "AND SC.RECORD_STATUS = 'A' ";
		sqlStr = sqlStr + "AND ST.RECORD_STATUS = 'A' ";
		sqlStr = sqlStr + "AND ST.SEC_CLASS_CODE_OID = SC.OBJID ";
		sqlStr = sqlStr + "AND DEN.RECORD_STATUS = 'A' ";
		sqlStr = sqlStr + "AND ISIN.DET_CLASS_CODE = ST.SEC_TYPE_CODE ";
		sqlStr = sqlStr + "AND SC.SEC_CLASS_CODE = ? ";
		sqlSp.put("PARAMS", index, "-1", bagIn.get("SEC_CLASS").toString());
		index++;
		if (bagIn.existsBagKey("ISINILK") && !bagIn.get("ISINILK").toString().equals("")) {
			sqlStr = sqlStr + "AND ISIN.ISIN >=?";
			sqlSp.put("PARAMS", index, "-1", bagIn.get("ISINILK").toString());
			index++;
		}
		if (bagIn.existsBagKey("ISINSON") && !bagIn.get("ISINSON").toString().equals("")) {
			sqlStr = sqlStr + "AND ISIN.ISIN <=?";
			sqlSp.put("PARAMS", index, "-1", bagIn.get("ISINSON").toString());
		}

		sqlStr = sqlStr + " ORDER BY ISIN.ISIN, DEN.DIVIDENT_COUPONNO,DEN.PREEMPTIVE_COUPONNO, DEN.SERIES, DEN.SERIES_GROUP";
		sqlSp.put("SQL_STR", sqlStr);
		return sqlSp;
	}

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

			ArrayList list = null;
			if (result != null) {
				ResultSetMetaData rsmt = result.getMetaData();
				int numColumns = rsmt.getColumnCount();
				list = new ArrayList();
				int index = 0;
				while (result.next()) {
					Object[] objArr = new Object[numColumns];

					String value = "";
					for (int i = 0; i < numColumns; i++) {
						value = result.getString(i + 1); // rs 1 indeksli
						if (StringUtils.isBlank(value))
							value = "";
						objArr[i] = value;
					}

					list.add(index, objArr);
				}
			}

			if (null != list) {
				int k = -1;
				String tempIsin = "";
				String series = "";
				String seriesGroup = "";
				String tempCouponNo = "";
				String tempPreCouponNo = "";

				ArrayList tempSeries = new ArrayList();
				ArrayList tempSeriesGroup = new ArrayList();

				int satir = 0;

				for (int i = 0; i < list.size(); i++) {
					if (satir > reportInfo.getReportDefinition().getMaxScreenRows() + 5) {
						break;
					}

					Object[] row = (Object[]) list.get(i);
					// bir önceki isin kodu ve div. coupon no ile aynı değil ise
					if (!tempIsin.equals(row[0]) || !tempCouponNo.equals(row[3]) || !tempPreCouponNo.equals(row[2])) {
						k++;
						satir++;
						tempSeries = new ArrayList();
						tempSeriesGroup = new ArrayList();

						bagOut.put("CORE_DATA", k, "ISIN", row[0].toString());
						bagOut.put("CORE_DATA", k, "ISIN_ACIKLAMA", row[1].toString());
						if (row[2] != null)
							bagOut.put("CORE_DATA", k, "YENI_PAY_ALMA_KUPON_NO", row[2].toString());
						if (row[3] != null)
							bagOut.put("CORE_DATA", k, "KAR_PAYI_KUPON_NO", row[3].toString());

						if (row[4] != null) {
							tempSeries.add(0, row[4].toString());
							series = row[4].toString();
						}
						else {
							tempSeries.add(0, "");
							series = "";
						}
						if (row[5] != null) {
							tempSeriesGroup.add(0, row[5].toString());
							seriesGroup = row[5].toString();
						}
						else {
							tempSeriesGroup.add(0, "");
							seriesGroup = "";
						}
					}
					else { // aynı isin ise farklı tertip ve gruplar yanyana
							// yazılacak
						boolean sameSeries = false;
						boolean sameSeriesGroup = false;
						int seriesSize = tempSeries.size();
						int seriesGroupSize = tempSeriesGroup.size();
						for (int j = 0; j < seriesSize; j++) {
							if (row[4] != null && tempSeries.get(j).equals(row[4].toString()))
								sameSeries = true;
						}

						for (int j = 0; j < seriesGroupSize; j++) {
							if (row[5] != null && tempSeriesGroup.get(j).equals(row[5].toString()))
								sameSeriesGroup = true;
						}
						if (!sameSeries && row[4] != null) {
							tempSeries.add(seriesSize, row[4].toString());
							series = series + "," + tempSeries.get(seriesSize);
						}
						if (!sameSeriesGroup && row[5] != null) {
							tempSeriesGroup.add(seriesGroupSize, row[5].toString());
							seriesGroup = seriesGroup + "," + tempSeriesGroup.get(seriesGroupSize);
						}
					}

					bagOut.put("CORE_DATA", k, "TERTIB", series);
					bagOut.put("CORE_DATA", k, "GRUP", seriesGroup);

					if (row[0] != null)
						tempIsin = row[0].toString();
					if (row[3] != null)
						tempCouponNo = row[3].toString();
					if (row[2] != null)
						tempPreCouponNo = row[2].toString();

				}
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

	// SERVICE_RP100_CREATE_ZIP_REPORT
	@MksService(serviceName = MksServiceEnum.SERVICE_RP100_CREATE_ZIP_REPORT)
	public SP createRP100ZipReport(SP spIn) throws KSPException {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet result = null;
		SP bagOut = new SP();
		String sqlStr = "";

		try {
			String dataSource = spIn.existsKey("DATA_SOURCE") ? spIn.getAsString("DATA_SOURCE") : KSPConstants.RAPORDS;

			conn = JdbcUtil.getConnection(dataSource);
			sqlStr = spIn.existsAndNotEmpty("SQL_STR") ? spIn.getAsString("SQL_STR") : "";
			pstmt = JdbcUtil.prepareStatement(conn, spIn);

			if (CacheUtil.getGeneralParamValue(KSPConstants.MAX_ZIP_QUERY_SIZE_ENABLED, "1").equals("1") && spIn.existsKey("REPORT_NAME")) {
				String reportName = spIn.get("REPORT_NAME").toString();
				ReportInfo reportInfo = new ReportDefinitionModel().findByReportName(reportName);
				if (!spIn.existsKey("IS_ONLINE") && reportInfo.getReportDefinition().getMaxZipQuerySize() != null) {
					pstmt.setMaxRows(reportInfo.getReportDefinition().getMaxZipQuerySize());
				}
			}

			result = pstmt.executeQuery();

			ArrayList list = null;

			if (result != null) {
				ResultSetMetaData rsmt = result.getMetaData();
				int numColumns = rsmt.getColumnCount();
				list = new ArrayList();
				int ind = 0;
				while (result.next()) {
					Object[] objArr = new Object[numColumns];

					String value = "";
					for (int p = 0; p < numColumns; p++) {
						value = result.getString(p + 1); // rs 1 indeksli
						if (StringUtils.isBlank(value))
							value = "";
						objArr[p] = value;
					}
					list.add(ind, objArr);
				}
			}

			if (null != list) {
				int k = -1;
				String tempIsin = "";
				String series = "";
				String seriesGroup = "";
				String tempCouponNo = "";
				String tempPreCouponNo = "";

				ArrayList tempSeries = new ArrayList();
				ArrayList tempSeriesGroup = new ArrayList();

				for (int p = 0; p < list.size(); p++) {
					Object[] row = (Object[]) list.get(p);
					// bir önceki isin kodu ve div. coupon no ile aynı değil ise
					if (!tempIsin.equals(row[0]) || !tempCouponNo.equals(row[3]) || !tempPreCouponNo.equals(row[2])) {
						k++;
						tempSeries = new ArrayList();
						tempSeriesGroup = new ArrayList();

						bagOut.put("CORE_DATA", k, "ISIN", row[0].toString());
						bagOut.put("CORE_DATA", k, "ISIN_ACIKLAMA", row[1].toString());
						if (row[2] != null)
							bagOut.put("CORE_DATA", k, "YENI_PAY_ALMA_KUPON_NO", row[2].toString());
						else
							bagOut.put("CORE_DATA", k, "YENI_PAY_ALMA_KUPON_NO", "");
						if (row[3] != null)
							bagOut.put("CORE_DATA", k, "KAR_PAYI_KUPON_NO", row[3].toString());
						else
							bagOut.put("CORE_DATA", k, "KAR_PAYI_KUPON_NO", "");

						if (row[4] != null) {
							tempSeries.add(0, row[4].toString());
							series = row[4].toString();
						}
						else {
							tempSeries.add(0, "");
							series = "";
						}
						if (row[5] != null) {
							tempSeriesGroup.add(0, row[5].toString());
							seriesGroup = row[5].toString();
						}
						else {
							tempSeriesGroup.add(0, "");
							seriesGroup = "";
						}
					}
					else { // aynı isin ise farklı tertip ve gruplar yanyana
							// yazılacak
						boolean sameSeries = false;
						boolean sameSeriesGroup = false;
						int seriesSize = tempSeries.size();
						int seriesGroupSize = tempSeriesGroup.size();
						for (int j = 0; j < seriesSize; j++) {
							if (row[4] != null && tempSeries.get(j).equals(row[4].toString()))
								sameSeries = true;
						}

						for (int j = 0; j < seriesGroupSize; j++) {
							if (row[5] != null && tempSeriesGroup.get(j).equals(row[5].toString()))
								sameSeriesGroup = true;
						}
						if (!sameSeries && row[4] != null) {
							tempSeries.add(seriesSize, row[4].toString());
							series = series + "," + tempSeries.get(seriesSize);
						}
						if (!sameSeriesGroup && row[5] != null) {
							tempSeriesGroup.add(seriesGroupSize, row[5].toString());
							seriesGroup = seriesGroup + "," + tempSeriesGroup.get(seriesGroupSize);
						}
					}

					bagOut.put("CORE_DATA", k, "TERTIB", series);
					bagOut.put("CORE_DATA", k, "GRUP", seriesGroup);

					if (row[0] != null)
						tempIsin = row[0].toString();
					if (row[3] != null)
						tempCouponNo = row[3].toString();
					if (row[2] != null)
						tempPreCouponNo = row[2].toString();
				}
			}

			bagOut.put("SQL_STR", sqlStr);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			JdbcUtil.close(result);
			JdbcUtil.close(pstmt);
			JdbcUtil.close(conn);
		}

		return bagOut;
	}
}