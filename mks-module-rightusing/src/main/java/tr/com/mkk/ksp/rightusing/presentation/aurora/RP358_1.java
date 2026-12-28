package tr.com.mkk.ksp.rightusing.presentation.aurora;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.cache.model.ReportInfo;
import tr.com.mkk.ksp.common.JdbcUtil;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.ReportDefinitionModel;
import tr.com.mkk.ksp.core.util.SPUtil;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.RightUsing)
public class RP358_1 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws CSException, KSPException {
		SP spOut = new SP();

		StringBuilder strSql = new StringBuilder();

		strSql.append("/* RP358_1 Hak Kullanım İhraççı Bildirim Raporu */ " +
				" SELECT " +
				" TO_CHAR(SRIW.RU_END_DATE, 'YYYYMMDD') RU_END_DATE, " +
				" max(SRIW.OBJID) SRIW_OBJID " +
				" FROM " +
				" SEC_RU_INFOS SRI, " +
				" SEC_RU_INFO_WP SRIW, " +
				" MEMBERS MEM " +
				" WHERE " +
				"  SRI.RECORD_STATUS = 'A' " +
				" AND SRIW.RECORD_STATUS = 'A' " +
				" AND MEM.RECORD_STATUS = 'A' " +
				" AND SRIW.RU_INFOS_OID = SRI.OBJID " +
				" AND SRI.MBR_ID_OID = MEM.OBJID " +
				" AND SRI.OP_STAT='OK' " +
				" AND MEM.MBR_ID = ? " + // üye kodu zorunlu alan
				" AND SRI.CAP_INC_DATE = TO_DATE (?, 'YYYYMMDD') " + // kayıt tarihi zorunlu alan
				" AND TRUNC(SRIW.RU_END_DATE) < TO_DATE (?, 'YYYYMMDD')" + // günün tarihi
				" group by SRIW.RU_END_DATE, MEM.MBR_ID, SRIW.RU_ISIN_MIC_OID");

		spOut.put("MBR_ID", bagIn.get("MBR_ID").toString());
		spOut.put("CAP_INC_DATE", bagIn.get("CAP_INC_DATE").toString());
		spOut.put("RU_END_DATE", new MKKDateTime(true).toDateString());
		spOut.put("REPORT_NAME", "RP358_1");
		spOut.put("SQL_STR", strSql.toString());

		return spOut;
	}

	public CSBag createReport(SP sqlSp) throws CSException {
		CSBag bagOut = createReportSp(sqlSp);
		if (bagOut.existsBagKey("KAYIT_SAYISI"))
			bagOut.put("REPORT_COUNT", bagOut.get("KAYIT_SAYISI"));
		else
			bagOut.put("REPORT_COUNT", 0);
		return bagOut;
	}

	public static CSBag createReportSp(SP sqlSP) throws CSException {
		SP spThisWeekTrx = new SP();
		SP spOldWeekTrx = new SP();
		SP spOut = new SP();
		SP spTempData = new SP();
		CSBag outBag;

		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet result = null;

		try {
			ReportInfo reportInfo = new ReportDefinitionModel().findByReportName("RP358_1");

			conn = JdbcUtil.getConnection(KSPConstants.RAPORDS);
			pstmt = conn.prepareStatement(sqlSP.getAsString("SQL_STR"));
			pstmt.setString(1, sqlSP.get("MBR_ID").toString());
			pstmt.setString(2, sqlSP.get("CAP_INC_DATE").toString());
			pstmt.setString(3, sqlSP.getAsString("RU_END_DATE"));
			result = pstmt.executeQuery();

			int rowRp = 0;
			int sizeOfCoreDate = 0;
			int rowDataCount = 0;
			String TARIH = "";

			while (result.next()) {
				if (rowRp > reportInfo.getReportDefinition().getMaxScreenRows()) {
					break;
				}
				TARIH = result.getString("RU_END_DATE");

				if (!TARIH.equals("")) {
					MKKDateTime ruEndDate = new MKKDateTime(TARIH);
					boolean isReportFromMks = MKKDateTimeUtil.isBeforeDate(ruEndDate, MKKDateTimeUtil.addDays(-7)) ? true : false;

					if (!isReportFromMks) {
						spThisWeekTrx.putAll(sqlSP);
						spThisWeekTrx.setServiceName(MksServiceEnum.HK_RP358_GET_THIS_WEEK_TRX);
						spThisWeekTrx.put("SRIW_OBJID", result.getString("SRIW_OBJID"));
						spThisWeekTrx = ServiceExecuter.executeInNewTx(spThisWeekTrx);
						spTempData.putAll(spThisWeekTrx);
					}
					else {
						spOldWeekTrx.setServiceName(MksServiceEnum.HK_RP358_GET_OLD_WEEK_TRX);
						spOldWeekTrx.putAll(sqlSP);
						spOldWeekTrx.put("SRIW_OBJID", result.getString("SRIW_OBJID"));
						spOldWeekTrx = ServiceExecuter.executeInNewTx(spOldWeekTrx);
						spTempData.putAll(spOldWeekTrx);
					}

					sizeOfCoreDate = spTempData.getSize("CORE_DATA");

					for (int k = 0; k < sizeOfCoreDate; k++) {

						spOut.put("CORE_DATA", rowDataCount, "OP_DATE", spTempData.getAsString("CORE_DATA", k, "OP_DATE"));
						spOut.put("CORE_DATA", rowDataCount, "MBR_TITLE", spTempData.getAsString("CORE_DATA", k, "MBR_TITLE"));
						spOut.put("CORE_DATA", rowDataCount, "RU_END_DATE", spTempData.getAsString("CORE_DATA", k, "RU_END_DATE"));
						spOut.put("CORE_DATA", rowDataCount, "CAP_INC_DATE",
								MKKDateTimeUtil.formatAsDateSlash(MKKDateTimeUtil.parseMKKDateFormattedString(sqlSP.getAsString("CAP_INC_DATE"))));
						spOut.put("CORE_DATA", rowDataCount, "ISIN_DESC", spTempData.getAsString("CORE_DATA", k, "ISIN_DESC"));
						spOut.put("CORE_DATA", rowDataCount, "VERILEN_ISIN", spTempData.getAsString("CORE_DATA", k, "VERILEN_ISIN"));
						spOut.put("CORE_DATA", rowDataCount, "KULLANILMAYAN_PAY_ADEDI",
								spTempData.getAsString("CORE_DATA", k, "KULLANILMAYAN_PAY_ADEDI"));
						spOut.put("CORE_DATA", rowDataCount, "MBR_ADDRESS", spTempData.getAsString("CORE_DATA", k, "MBR_ADDRESS"));
						rowDataCount++;
					}
				}
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwCSException(e);
		}
		finally {
			JdbcUtil.close(result);
			JdbcUtil.close(pstmt);
			JdbcUtil.close(conn);
		}

		outBag = SPUtil.copySPIntoCSBag(spOut);
		outBag.put("REPORT_COUNT", spOut.getSize("CORE_DATA"));
		return outBag;
	}

	@MksService(serviceName = MksServiceEnum.HK_RP358_GET_OLD_WEEK_TRX)
	public SP getOldWeekTrx(SP spIn) throws KSPException {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet result = null;

		SP spBalance = new SP();
		SP spOut = new SP();

		try {
			String sqlStr = "/* RP358_1 Hak Kullanım İhraççı Bildirim Raporu */ " +
					" SELECT " +
					" AIM.CSD_ACC_ID_OID CSD_ACC_ID_OID, " +
					" SAD2.OBJID ADD_DEF_CODE_OID, " +
					" SRIW.RU_ISIN_MIC_OID ISIN_MIC_OID, " +
					" MEM.TITLE MBR_TITLE, " +
					" TO_CHAR(SRIW.RU_END_DATE, 'DD/MM/YYYY') RU_END_DATE, " +
					" ISIN2.ISIN_DESC ISIN_DESC, " +
					" ISIN2.ISIN VERILEN_ISIN, " +
					" (ADDR.ADDRESS1 || ' ' || ADDR.ADDRESS2 || ' ' || ADDR.ADDRESS3 || ' ' || ADDR.POSTAL_CODE || ' ' || " +
					"  ADDR.DISTRICT || ' ' || COUNTY.COUNTY_DESC || '/' || CITY.CITY_DESC) MBR_ADDRESS " +
					" FROM " +
					" SEC_RU_INFO_WP SRIW, " +
					" MEMBERS MEM, " +
					" ACCS_IN_MBRS AIM, " +
					" ISINS ISIN2, " +
					" ISINS_MICS IM2, " +
					" SEC_ADDITIONAL_DEFS SAD2, " +
					" ADDRESSES ADDR, COUNTIES COUNTY, CITIES CITY " +
					" WHERE SRIW.RECORD_STATUS = 'A' " +
					" AND MEM.RECORD_STATUS = 'A' " +
					" AND AIM.RECORD_STATUS = 'A' " +
					" AND IM2.RECORD_STATUS = 'A' " +
					" AND ISIN2.RECORD_STATUS = 'A' " +
					" AND SAD2.RECORD_STATUS = 'A' " +
					" AND ADDR.RECORD_STATUS = 'A' " +
					" AND COUNTY.RECORD_STATUS(+) = 'A' " +
					" AND CITY.RECORD_STATUS = 'A' " +
					" AND SRIW.OBJID = ? " +
					" AND MEM.MBR_ID = ? " + // üye kodu zorunlu alan
					" AND SRIW.RU_ISIN_MIC_OID = IM2.OBJID " +
					" AND IM2.ISIN_OID = ISIN2.OBJID " +
					" AND TRUNC(SRIW.RU_END_DATE) < ? " + // günün tarihi
					" AND AIM.MBR_ID_OID = MEM.OBJID " +
					" AND AIM.MBR_ACC_NO = 'IHRACH' " +
					" AND SAD2.ADD_DEF_CODE = 'X' " +
					" AND ADDR.MBR_ID_OID = MEM.OBJID " +
					" AND ADDR.TOWNSHIP = COUNTY.COUNTY_CODE(+) " +
					" AND ADDR.CITY_ID_OID = CITY.OBJID " +
					" ORDER BY " +
					" ISIN2.ISIN " +
					" ASC ";

			conn = JdbcUtil.getConnection(KSPConstants.RAPORDS);
			pstmt = conn.prepareStatement(sqlStr);

			String mbrId = spIn.get("MBR_ID").toString();
			String sriwObjid = spIn.getAsString("SRIW_OBJID");

			pstmt.setString(1, sriwObjid);
			pstmt.setString(2, mbrId);
			pstmt.setDate(3, new Date(new MKKDateTime(true).getTime().getTime()));

			result = pstmt.executeQuery();

			int row = 0;
			String opDateStr = MKKDateTimeUtil.formatAsDateSlash();
			while (result.next()) {
				spBalance.put("CSD_ACC_ID_OID", result.getString("CSD_ACC_ID_OID"));
				spBalance.put("ADD_DEF_CODE_OID", result.getString("ADD_DEF_CODE_OID"));
				spBalance.put("ISIN_MIC_OID", result.getString("ISIN_MIC_OID"));
				spBalance.put("SUB_ACC_OID", "1");
				spBalance.put("RU_END_DATE", result.getString("RU_END_DATE"));

				spBalance.setServiceName(MksServiceEnum.HK_RP358_GET_KULLANILMAYAN_PAY_ADEDI);
				spBalance = ServiceExecuter.executeInNewTx(spBalance);

				spOut.put("CORE_DATA", row, "OP_DATE", opDateStr);
				spOut.put("CORE_DATA", row, "MBR_TITLE", result.getString("MBR_TITLE"));
				spOut.put("CORE_DATA", row, "RU_END_DATE", result.getString("RU_END_DATE"));
				spOut.put("CORE_DATA", row, "ISIN_DESC", result.getString("ISIN_DESC"));
				spOut.put("CORE_DATA", row, "VERILEN_ISIN", result.getString("VERILEN_ISIN"));
				spOut.put("CORE_DATA", row, "KULLANILMAYAN_PAY_ADEDI", spBalance.getAsString("BALANCE_VERA"));
				spOut.put("CORE_DATA", row, "MBR_ADDRESS", result.getString("MBR_ADDRESS"));
				row++;
			}

			spOut.put("REPORT_COUNT", row);
			spOut.put("SQL_STR", sqlStr);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			JdbcUtil.close(result);
			JdbcUtil.close(pstmt);
			JdbcUtil.close(conn);
		}

		return spOut;
	}

	@MksService(serviceName = MksServiceEnum.HK_RP358_GET_KULLANILMAYAN_PAY_ADEDI)
	public SP getKullanilmayanPayAdediServis(SP spIn) throws KSPException {

		SP veraBalanceSP = new SP();

		String csdAccOid = spIn.getAsString("CSD_ACC_ID_OID");
		String isinMicOid = spIn.getAsString("ISIN_MIC_OID");
		String addDefOid = spIn.getAsString("ADD_DEF_CODE_OID");
		String subAccOid = spIn.getAsString("SUB_ACC_OID");
		String ruEndDate = spIn.getAsString("RU_END_DATE");

		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet result = null;

		String sqlStr = " SELECT B.DATE_OID, B.ISIN_MIC_OID, SUM(BALANCE_ACC) AS BALANCE_VERA" +
				" FROM VERA.BALANCES_ACC B " +
				" WHERE " +
				" B.ACC_OID = ? " +
				" AND B.ISIN_MIC_OID = ? " +
				" AND B.ADD_DEF_OID = ? " +
				" AND B.SUB_ACC_OID = ? " +
				" AND B.DATE_OID = TO_NUMBER (?) " +
				" GROUP BY " +
				" B.DATE_OID, B.ISIN_MIC_OID ";

		try {

			conn = JdbcUtil.getConnection(KSPConstants.VERADS);
			pstmt = conn.prepareStatement(sqlStr);
			pstmt.setString(1, csdAccOid);
			pstmt.setString(2, isinMicOid);
			pstmt.setString(3, addDefOid);
			pstmt.setString(4, subAccOid);
			pstmt.setString(5, ruEndDate.substring(6, 10) + ruEndDate.substring(3, 5) + ruEndDate.substring(0, 2));
			result = pstmt.executeQuery();

			while (result.next()) {
				veraBalanceSP.put("BALANCE_VERA", result.getString("BALANCE_VERA"));
			}

			if (!veraBalanceSP.existsAndNotBlank("BALANCE_VERA")) {
				veraBalanceSP.put("BALANCE_VERA", "0");
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			JdbcUtil.close(result);
			JdbcUtil.close(pstmt);
			JdbcUtil.close(conn);
		}

		return veraBalanceSP;
	}

	@MksService(serviceName = MksServiceEnum.HK_RP358_GET_THIS_WEEK_TRX)
	public SP getThisWeekTrx(SP spIn) throws KSPException {
		Connection conn = null;
		ResultSet result = null;
		PreparedStatement stmt = null;

		SP spOut = new SP();

		try {
			String sqlStr = "/* RP358_1 Hak Kullanım İhraççı Bildirim Raporu */ " +
					" SELECT DISTINCT " +
					" MEM.TITLE MBR_TITLE, " +
					" TO_CHAR(SRIW.RU_END_DATE, 'DD/MM/YYYY') RU_END_DATE, " +
					" ISIN2.ISIN_DESC ISIN_DESC, " +
					" ISIN2.ISIN VERILEN_ISIN, " +
					" BAL.BALANCE KULLANILMAYAN_PAY_ADEDI, " +
					" (ADDR.ADDRESS1 || ' ' || ADDR.ADDRESS2 || ' ' || ADDR.ADDRESS3 || ' ' || ADDR.POSTAL_CODE || ' ' || " +
					"  ADDR.DISTRICT || ' ' || COUNTY.COUNTY_DESC || '/' || CITY.CITY_DESC) MBR_ADDRESS " +
					" FROM " +
					" SEC_RU_INFO_WP SRIW, " +
					" MEMBERS MEM, " +
					" ACCS_IN_MBRS AIM, " +
					" BALANCES BAL, " +
					" ISINS ISIN2, " +
					" ISINS_MICS IM2, " +
					" SEC_ADDITIONAL_DEFS SAD2, " +
					" ADDRESSES ADDR, COUNTIES COUNTY, CITIES CITY " +
					" WHERE " +
					"  MEM.RECORD_STATUS = 'A' " +
					" AND SRIW.RECORD_STATUS = 'A' " +
					" AND AIM.RECORD_STATUS = 'A' " +
					" AND IM2.RECORD_STATUS = 'A' " +
					" AND ISIN2.RECORD_STATUS = 'A' " +
					" AND SAD2.RECORD_STATUS = 'A' " +
					" AND ADDR.RECORD_STATUS = 'A' " +
					" AND COUNTY.RECORD_STATUS(+) = 'A' " +
					" AND CITY.RECORD_STATUS = 'A' " +
					" AND SRIW.OBJID = ? " +
					" AND MEM.MBR_ID = ? " + // üye kodu zorunlu alan
					" AND SRIW.RU_ISIN_MIC_OID = IM2.OBJID " +
					" AND IM2.ISIN_OID = ISIN2.OBJID " +
					" AND TRUNC(SRIW.RU_END_DATE) < ? " + // günün tarihi
					" AND AIM.MBR_ID_OID = MEM.OBJID " +
					" AND AIM.MBR_ACC_NO = 'IHRACH' " +
					" AND SAD2.ADD_DEF_CODE = 'X' " +
					" AND BAL.CSD_ACC_ID_OID = AIM.CSD_ACC_ID_OID " +
					" AND BAL.ADD_DEF_CODE_OID = SAD2.OBJID " +
					" AND BAL.ISIN_MIC_OID = SRIW.RU_ISIN_MIC_OID " +
					" AND BAL.BAL_TARIH <= SRIW.RU_END_DATE " +
					" AND BAL.VALID_UNTIL > SRIW.RU_END_DATE " +
					" AND BAL.IS_LAST IN ('E', 'H') " +
					" AND BAL.SUB_ACC_CODE_OID = '1' " +
					" AND ADDR.MBR_ID_OID = MEM.OBJID " +
					" AND ADDR.TOWNSHIP = COUNTY.COUNTY_CODE(+) " +
					" AND ADDR.CITY_ID_OID = CITY.OBJID " +
					" ORDER BY " +
					" ISIN2.ISIN " +
					" ASC ";

			conn = JdbcUtil.getConnection(KSPConstants.RAPORDS);
			stmt = conn.prepareStatement(sqlStr);

			String mbrId = spIn.get("MBR_ID").toString();
			String sriwObjid = spIn.getAsString("SRIW_OBJID");

			stmt.setString(1, sriwObjid);
			stmt.setString(2, mbrId);
			stmt.setDate(3, new Date(new MKKDateTime(true).getTime().getTime()));

			result = stmt.executeQuery();

			int row = 0;
			String opDateStr = MKKDateTimeUtil.formatAsDateSlash();
			while (result.next()) {
				spOut.put("CORE_DATA", row, "OP_DATE", opDateStr);
				spOut.put("CORE_DATA", row, "MBR_TITLE", result.getString("MBR_TITLE"));
				spOut.put("CORE_DATA", row, "RU_END_DATE", result.getString("RU_END_DATE"));
				spOut.put("CORE_DATA", row, "ISIN_DESC", result.getString("ISIN_DESC"));
				spOut.put("CORE_DATA", row, "VERILEN_ISIN", result.getString("VERILEN_ISIN"));
				spOut.put("CORE_DATA", row, "KULLANILMAYAN_PAY_ADEDI", result.getString("KULLANILMAYAN_PAY_ADEDI"));
				spOut.put("CORE_DATA", row, "MBR_ADDRESS", result.getString("MBR_ADDRESS"));

				row++;
			}

		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
		}
		finally {
			JdbcUtil.close(result);
			JdbcUtil.close(stmt);
			JdbcUtil.close(conn);
		}

		return spOut;
	}
}