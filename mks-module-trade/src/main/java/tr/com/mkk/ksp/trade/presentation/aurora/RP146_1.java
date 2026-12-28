
package tr.com.mkk.ksp.trade.presentation.aurora;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.cache.model.ReportInfo;
import tr.com.mkk.ksp.common.JdbcUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.common.report.orm.ReportField;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.ReportDefinitionModel;
import tr.com.mkk.ksp.core.util.SPUtil;
import tr.com.mkk.ksp.trade.internal.TradeConstants;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Trade)
public class RP146_1 extends AbstractReport {

	public CSBag createReport(SP sqlSp) throws CSException {
		CSBag bagOut = new CSBag();
		CSBag reportDataBag = new CSBag();

		Connection conn = null;
		PreparedStatement pstmt = null;
		PreparedStatement pstmt2 = null;
		ResultSet resultAS = null;
		ResultSet resultTE = null;
		String sqlStr = "";
		try {
			String reportName = sqlSp.get("REPORT_NAME").toString();
			String dataSource = sqlSp.get("DATA_SOURCE").toString();
			ReportInfo reportInfo = new ReportDefinitionModel().findByReportName(reportName);

			boolean raporAS = sqlSp.get("RAPOR_AS").toBoolean();
			boolean raporTE = sqlSp.get("RAPOR_TE").toBoolean();

			conn = JdbcUtil.getConnection(dataSource);

			if (raporAS) {
				SP ASSP = generateSQLStringAS(sqlSp);
				sqlStr = ASSP.existsAndNotEmpty("SQL_STR") ? ASSP.getAsString("SQL_STR") : "";
				pstmt = JdbcUtil.prepareStatement(conn, ASSP);
				resultAS = pstmt.executeQuery();

			}
			if (raporTE) {
				SP TESP = generateSQLStringTE(sqlSp);
				sqlStr = TESP.existsAndNotEmpty("SQL_STR") ? TESP.getAsString("SQL_STR") : "";
				pstmt2 = JdbcUtil.prepareStatement(conn, TESP);
				resultTE = pstmt2.executeQuery();
			}
			String fieldName = "";
			int rowRp = 0;
			if (raporAS)
				while (resultAS.next()) {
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

						String fieldValue = getFieldValue(resultAS, fieldName);
						bagOut.put("CORE_DATA", rowRp, fieldName, fieldValue);
					}
					rowRp++;
				}
			if (raporTE)
				while (resultTE.next()) {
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

						String fieldValue = getFieldValue(resultTE, fieldName);
						bagOut.put("CORE_DATA", rowRp, fieldName, fieldValue);
					}
					rowRp++;
				}

			int newRow = 0;
			int sizeRecordCount = bagOut.getSize("CORE_DATA");

			for (int row = 0; row < sizeRecordCount; row++) {
				if (row > reportInfo.getReportDefinition().getMaxScreenRows() + 5) {
					break;
				}

				reportDataBag.put("CORE_DATA", newRow, "TAKAS_TARIHI", bagOut.get("CORE_DATA", row, "TAKAS_TARIHI"));
				reportDataBag.put("CORE_DATA", newRow, "UYE", bagOut.get("CORE_DATA", row, "UYE"));
				reportDataBag.put("CORE_DATA", newRow, "TAKAS_TIPI", bagOut.get("CORE_DATA", row, "TAKAS_TIPI"));
				reportDataBag.put("CORE_DATA", newRow, "ISIN", bagOut.get("CORE_DATA", row, "ISIN"));
				reportDataBag.put("CORE_DATA", newRow, "EKTANIM", bagOut.get("CORE_DATA", row, "EKTANIM"));
				reportDataBag.put("CORE_DATA", newRow, "TEMERRUT", bagOut.get("CORE_DATA", row, "TEMERRUT"));
				reportDataBag.put("CORE_DATA", newRow, "GUNBASI", bagOut.get("CORE_DATA", row, "GUNBASI"));
				reportDataBag.put("CORE_DATA", newRow, "KALAN", bagOut.get("CORE_DATA", row, "KALAN"));
				reportDataBag.put("CORE_DATA", newRow, "BORC_ALACAK", bagOut.get("CORE_DATA", row, "BORC_ALACAK"));
				reportDataBag.put("CORE_DATA", newRow, "ALT_HESAP", bagOut.get("CORE_DATA", row, "ALT_HESAP"));

				newRow++;
			}

			reportDataBag.put("REPORT_COUNT", String.valueOf(newRow));
			reportDataBag.put("SQL_STR", sqlStr);

		}
		catch (Exception e) {
			ExceptionHandler.throwCSException(e);
		}
		finally {
			JdbcUtil.close(resultAS);
			JdbcUtil.close(resultTE);
			JdbcUtil.close(pstmt);
			JdbcUtil.close(pstmt2);
			JdbcUtil.close(conn);
		}
		return reportDataBag;
	}

	public SP generateSQLString(CSBag bagIn) throws CSException, KSPException {

		SP spOut = new SP();
		SPUtil.copyCSBagIntoSP(bagIn, spOut);

		return spOut;
	}

	public SP generateSQLStringAS(SP spin) throws CSException, KSPException {

		StringBuilder sqlStrBuilder = new StringBuilder("");
		SP spOut = new SP();
		int index = 0;

		String takasTipi = spin.getAsString("TAKAS_TIPI").length() > 0 ? spin.getAsString("TAKAS_TIPI") : "";

		sqlStrBuilder.append("select /* RP146_1 */ TO_CHAR(TAKAS_TARIHI,'DD/MM/YYYY') TAKAS_TARIHI ");
		sqlStrBuilder.append(" , UYE, TAKAS_TIPI ,ISIN,EKTANIM, TEMERRUT, SUM(GunBasi) GUNBASI, Sum(KALAN) KALAN");
		sqlStrBuilder.append(",DC_FLAG BORC_ALACAK, DECODE(nvl(BP_FLAG,'X'),'BLOCK','B','POOL','S',null) ALT_HESAP  from ( ");
		sqlStrBuilder.append(" select trunc(itbrck.SETTLEMENT_DATE) TAKAS_TARIHI, ");
		sqlStrBuilder.append("  mbr_id UYE, itbrck.settlement_type TAKAS_TIPI, isin ISIN, sad.ADD_DEF_CODE EKTANIM, '' TEMERRUT, ");
		sqlStrBuilder.append(" SUM(itbrck.First_Amount) GunBasi, SUM(DECODE(DC_flag,'C',itbrck.net_amount,itbrck.first_amount)) Kalan , ");
		sqlStrBuilder.append(" Decode (DC_Flag,'C','A','B') DC_FLAG, BP_FLAG   ");
		sqlStrBuilder.append(" from ii_settlement_dc itbrck, members m, isins_mics im, isins, ");
		sqlStrBuilder.append(" sec_additional_defs sad  ");
		sqlStrBuilder.append(" where itbrck.record_status='A' ");
		sqlStrBuilder.append(" and itbrck.ISIN_MIC_OID =  im.objid ");
		sqlStrBuilder.append(" and im.ISIN_OID = isins.objid ");
		sqlStrBuilder.append(" and itbrck.ADD_DEF_CODE_OID = sad.objid ");
		sqlStrBuilder.append(" and itbrck.mbr_id_Oid = m.objid ");
		if (spin.getAsString("SETTLEMENT_DATE").length() > 0) {
			sqlStrBuilder.append(" AND SETTLEMENT_DATE = TO_DATE(?,'YYYYMMDD')");
			spOut.put("PARAMS", index, "-1", spin.getAsString("SETTLEMENT_DATE"));
			index++;
		}
		if (spin.getAsString("ISIN").length() > 0) {
			sqlStrBuilder.append(" AND ISIN = ? ");
			spOut.put("PARAMS", index, "-1", spin.getAsString("ISIN"));
			index++;
		}
		if (spin.getAsString("MBR_ID").length() > 0) {
			sqlStrBuilder.append(" AND MBR_ID = ?");
			spOut.put("PARAMS", index, "-1", spin.getAsString("MBR_ID"));
			index++;
		}
		if (spin.getAsString("DC_FLAG").length() > 0) {
			sqlStrBuilder.append(" AND DC_FLAG = ?");
			spOut.put("PARAMS", index, "-1", spin.getAsString("DC_FLAG"));
			index++;
		}
		if (StringUtils.isNotEmpty(takasTipi)) {
			sqlStrBuilder.append(" AND itbrck.settlement_type = ?");
			spOut.put("PARAMS", index++, "-1", takasTipi);
		}
		else {
			sqlStrBuilder.append(" AND itbrck.settlement_type <> '" + KSPConstants.SETTLEMENT_TYPE_OPSIYON + "'");
		}
		sqlStrBuilder.append(" group by m.mbr_id, isins.isin,sad.ADD_DEF_CODE, '', trunc(itbrck.SETTLEMENT_DATE), ");
		sqlStrBuilder.append(" DC_Flag, itbrck.settlement_type, bp_flag ");
		sqlStrBuilder.append(" Union ALL");
		sqlStrBuilder.append(" select TAKAS_TARIHI, UYE, TAKAS_TIPI, ISIN, EKTANIM, TEMERRUT, GunBasi, sum(Kalan), Durum, bp_flag   from ( select trunc(itbrck.process_date) TAKAS_TARIHI, ");
		sqlStrBuilder.append(" mbr_id UYE, ");
		sqlStrBuilder.append(
				" decode(ictbrck.INST_CODE,'" + KSPConstants.ARACI_KURUM_TAKAS_BANKA_BORCLU + "','" + KSPConstants.SETTLEMENT_TYPE_NET + "'," +
						"'" + KSPConstants.SARTLI_VIRMAN_NEDENIYLE_TAKAS_BORC_KAPATMA + "','" + KSPConstants.SETTLEMENT_TYPE_NET + "'," +
						"'TBRCI','" + KSPConstants.SETTLEMENT_TYPE_NET + "'," +
						"'" + KSPConstants.BRUT_ARACI_KURUM_TAKASBANK_BORCLU + "','" + KSPConstants.SETTLEMENT_TYPE_BRUT + "'," +
						"'" + KSPConstants.REPO_ARACI_KURUM_TAKASBANK_BORCLU + "','" + KSPConstants.SETTLEMENT_TYPE_REPO + "'," +
						"'" + KSPConstants.REPO_ARACI_KURUM_MAHSUP_BORC_KAPATMA + "','" + KSPConstants.SETTLEMENT_TYPE_NET + "'," +
						"'" + KSPConstants.MAHSUP_BORC_KAPAMA_TALIMATI + "','" + KSPConstants.SETTLEMENT_TYPE_REPO + "'," +
						"'OSBHI','" + KSPConstants.SETTLEMENT_TYPE_REPO + "'," +
						"'TBRBI','" + KSPConstants.SETTLEMENT_TYPE_BRUT + "'," + 
						"'OSBBK','" + KSPConstants.SETTLEMENT_TYPE_MKTR + "'," +
						"'TTPBK','" + KSPConstants.SETTLEMENT_TYPE_SKP + "'," +
						"'TTOBK','" + KSPConstants.SETTLEMENT_TYPE_SKO + "') TAKAS_TIPI, ");
		
				sqlStrBuilder.append(" isin ISIN, sad.ADD_DEF_CODE EKTANIM, '' TEMERRUT, ");
		sqlStrBuilder.append(" 0  GunBasi, ");
		sqlStrBuilder.append(" DECODE(INST_CODE,'TBRCI', itbrck.amount,'OSBHI', itbrck.amount, 'TBRBI', itbrck.amount, -itbrck.amount) Kalan, 'B' Durum, ");
		sqlStrBuilder.append(" (select ii.bp_flag from ii_settlement_dc ii, instructions i  where ii.INST_ID=i.inst_id and itbrck.inst_oid=i.objid ) bp_flag ");
		sqlStrBuilder.append(" from transactions itbrck, inst_Codes ictbrck, members m, isins_mics im, isins, ");
		sqlStrBuilder.append(" sec_additional_defs sad  ");
		sqlStrBuilder.append(" where itbrck.record_status='A' ");
		sqlStrBuilder.append(" and itbrck.INST_CODE_OID = ictbrck.objid ");
		sqlStrBuilder.append(" and itbrck.ISIN_MIC_OID =  im.objid ");
		sqlStrBuilder.append(" and im.ISIN_OID = isins.objid ");
		sqlStrBuilder.append(" and itbrck.ADD_DEF_CODE_OID = sad.objid ");

		if (takasTipi.equals(KSPConstants.SETTLEMENT_TYPE_NET)) {
			sqlStrBuilder.append(" AND ((itbrck.from_mbr_id_Oid = m.objid AND ictbrck.INST_CODE in ('" + KSPConstants.ARACI_KURUM_TAKAS_BANKA_BORCLU + "', '" 
																										+ KSPConstants.REPO_ARACI_KURUM_MAHSUP_BORC_KAPATMA + "', '" 
																										+ KSPConstants.SARTLI_VIRMAN_NEDENIYLE_TAKAS_BORC_KAPATMA + "') ) ");
			sqlStrBuilder.append(" OR (itbrck.To_mbr_id_Oid = m.objid AND ictbrck.INST_CODE = '" + KSPConstants.TAKAS_BORC_KAPATMA_IPTALI + "' ) )");
		}
		else if (takasTipi.equals(KSPConstants.SETTLEMENT_TYPE_BRUT)) {
			sqlStrBuilder.append(" AND ((itbrck.from_mbr_id_Oid = m.objid AND ictbrck.INST_CODE in ('" + KSPConstants.BRUT_ARACI_KURUM_TAKASBANK_BORCLU + "') ) ");
			sqlStrBuilder.append(" OR (itbrck.To_mbr_id_Oid = m.objid AND ictbrck.INST_CODE = '" + KSPConstants.BRUT_TAKAS_BORC_KAPATMA_IPTALI + "' ) )");
		}
		else if (takasTipi.equals(KSPConstants.SETTLEMENT_TYPE_REPO)) {
			sqlStrBuilder.append(" AND ((itbrck.from_mbr_id_Oid = m.objid AND ictbrck.INST_CODE in ('" + KSPConstants.REPO_ARACI_KURUM_TAKASBANK_BORCLU + "', '" + KSPConstants.MAHSUP_BORC_KAPAMA_TALIMATI + "') ) ");
			sqlStrBuilder.append(" OR (itbrck.To_mbr_id_Oid = m.objid AND ictbrck.INST_CODE = '" + KSPConstants.TAKAS_BORC_KAPATMA_IPTALI + "' ) )");
		}
		else if (takasTipi.equals(KSPConstants.SETTLEMENT_TYPE_MKTR)) {
			sqlStrBuilder.append(" AND ((itbrck.from_mbr_id_Oid = m.objid AND ictbrck.INST_CODE in ('" + KSPConstants.OZEL_SEKTOR_BORC_KAPAMA_TALIMATI + "') ) ");
			sqlStrBuilder.append(" OR (itbrck.To_mbr_id_Oid = m.objid AND ictbrck.INST_CODE = '" + KSPConstants.OSBA_HISSE_TERCIHLI_REPO_BORC_IADE_TALIMATI + "' ) )");
		}
		else if (takasTipi.equals(KSPConstants.SETTLEMENT_TYPE_SKP)) {
			sqlStrBuilder.append(" AND ((itbrck.from_mbr_id_Oid = m.objid AND ictbrck.INST_CODE in ('" + KSPConstants.SUKUK_BORC_KAPAMA_TALIMATI + "') ) ");
			sqlStrBuilder.append(" OR (itbrck.To_mbr_id_Oid = m.objid AND ictbrck.INST_CODE = '" + KSPConstants.SUKUK_PAY_BORC_IADE_TALIMATI + "' ) )");
		}
		else if (takasTipi.equals(KSPConstants.SETTLEMENT_TYPE_SKO)) {
			sqlStrBuilder.append(" AND ((itbrck.from_mbr_id_Oid = m.objid AND ictbrck.INST_CODE in ('" + KSPConstants.SUKUK_OZEL_SEKTOR_BORC_KAPAMA_TALIMATI + "') ) ");
			sqlStrBuilder.append(" OR (itbrck.To_mbr_id_Oid = m.objid AND ictbrck.INST_CODE = '" + KSPConstants.SUKUK_OZEL_SEKTOR_BORC_IADE_TALIMATI + "' ) )");
		}
		else {
			sqlStrBuilder.append(" AND ((itbrck.from_mbr_id_Oid = m.objid AND ictbrck.INST_CODE in ('"
					+ KSPConstants.ARACI_KURUM_TAKAS_BANKA_BORCLU + "', '" + KSPConstants.SARTLI_VIRMAN_NEDENIYLE_TAKAS_BORC_KAPATMA + "', '"
					+ KSPConstants.REPO_ARACI_KURUM_MAHSUP_BORC_KAPATMA + "','" + KSPConstants.REPO_ARACI_KURUM_TAKASBANK_BORCLU + "', '"
					+ KSPConstants.MAHSUP_BORC_KAPAMA_TALIMATI + "','" + KSPConstants.BRUT_ARACI_KURUM_TAKASBANK_BORCLU + "','" + KSPConstants.SUKUK_BORC_KAPAMA_TALIMATI + "','" + KSPConstants.SUKUK_OZEL_SEKTOR_BORC_KAPAMA_TALIMATI + "','" + KSPConstants.OZEL_SEKTOR_BORC_KAPAMA_TALIMATI + "') ) ");
			sqlStrBuilder.append(" OR (itbrck.To_mbr_id_Oid = m.objid AND ictbrck.INST_CODE in ('" + KSPConstants.TAKAS_BORC_KAPATMA_IPTALI + "', '" + KSPConstants.OSBA_HISSE_TERCIHLI_REPO_BORC_IADE_TALIMATI + "','" + KSPConstants.SUKUK_PAY_BORC_IADE_TALIMATI + "','" + KSPConstants.SUKUK_OZEL_SEKTOR_BORC_IADE_TALIMATI + "','" + KSPConstants.BRUT_TAKAS_BORC_KAPATMA_IPTALI + "') ) )");
		}

		if (spin.getAsString("SETTLEMENT_DATE").length() > 0) {
			sqlStrBuilder.append(" AND itbrck.process_date  = TO_DATE(?,'YYYYMMDD')");
			spOut.put("PARAMS", index, "-1", spin.getAsString("SETTLEMENT_DATE"));
			index++;
		}
		if (spin.getAsString("ISIN").length() > 0) {
			sqlStrBuilder.append(" AND ISIN =?");
			spOut.put("PARAMS", index, "-1", spin.getAsString("ISIN"));
			index++;
		}
		if (spin.getAsString("MBR_ID").length() > 0) {
			sqlStrBuilder.append(" AND MBR_ID = ? ");
			spOut.put("PARAMS", index, "-1", spin.getAsString("MBR_ID"));
			index++;
		}
		if (spin.getAsString("DC_FLAG").length() > 0) {
			sqlStrBuilder.append(" AND 'D' = ? ");
			spOut.put("PARAMS", index, "-1", spin.getAsString("DC_FLAG"));
			index++;
		}
		
		sqlStrBuilder.append(" ) ");
		sqlStrBuilder.append(" group by TAKAS_TARIHI, UYE, TAKAS_TIPI, ISIN, EKTANIM, TEMERRUT, GunBasi, Durum, bp_flag ");

		sqlStrBuilder.append(" Union ALL");
		sqlStrBuilder.append(" select trunc(itbrck.process_date) TAKAS_TARIHI, ");
		sqlStrBuilder.append(" mbr_id UYE, ");
		sqlStrBuilder.append(" decode(ictbrck.INST_CODE,'" + KSPConstants.SARTLI_VIRMAN_GERCEKLESTIRME_ALACAK_DAGITIMI + "','"
				+ KSPConstants.SETTLEMENT_TYPE_NET + "','" + KSPConstants.SARTLI_VIRMAN_TAKAS_ALACAK_DAGITIMI + "','"
				+ KSPConstants.SETTLEMENT_TYPE_NET + "','" + KSPConstants.AK_TEMHES_TEMERRUT_ALACAGI + "','" + KSPConstants.SETTLEMENT_TYPE_NET + "') TAKAS_TIPI, ");
		sqlStrBuilder.append(" isin ISIN, sad.ADD_DEF_CODE EKTANIM, '' TEMERRUT, ");
		sqlStrBuilder.append(" 0  GunBasi, ");
		sqlStrBuilder.append(" DECODE(ictbrck.INST_CODE,'" + KSPConstants.AK_TEMHES_TEMERRUT_ALACAGI + "'," + " SUM(itbrck.AMOUNT), -SUM(itbrck.AMOUNT)) Kalan, 'A' Durum, ");
		sqlStrBuilder.append(" null BP_FLAG ");
		sqlStrBuilder.append(" from transactions itbrck, inst_Codes ictbrck, members m, isins_mics im, isins, ");
		sqlStrBuilder.append(" sec_additional_defs sad  ");
		sqlStrBuilder.append(" where itbrck.record_status='A' ");
		sqlStrBuilder.append(" and itbrck.INST_CODE_OID = ictbrck.objid ");
		sqlStrBuilder.append(" and itbrck.ISIN_MIC_OID =  im.objid ");
		sqlStrBuilder.append(" and im.ISIN_OID = isins.objid ");
		sqlStrBuilder.append(" and itbrck.ADD_DEF_CODE_OID = sad.objid ");
		sqlStrBuilder.append(" AND itbrck.to_mbr_id_Oid = m.objid ");

		if (takasTipi.equals(KSPConstants.SETTLEMENT_TYPE_NET)) {
			sqlStrBuilder.append(" AND ictbrck.INST_CODE in ('" + KSPConstants.SARTLI_VIRMAN_GERCEKLESTIRME_ALACAK_DAGITIMI + "','"
					+ KSPConstants.SARTLI_VIRMAN_TAKAS_ALACAK_DAGITIMI + "','" + "KSPConstants.AK_TEMHES_TEMERRUT_ALACAGI" + "') ");
		}
		else if (takasTipi.equals(KSPConstants.SETTLEMENT_TYPE_BRUT)) {
			sqlStrBuilder.append(" AND ictbrck.INST_CODE = 'XXXX' ");
		}
		else if (takasTipi.equals(KSPConstants.SETTLEMENT_TYPE_REPO)) {
			sqlStrBuilder.append(" AND ictbrck.INST_CODE = 'XXXX' ");
		}
		else if (takasTipi.equals(KSPConstants.SETTLEMENT_TYPE_MKTR)) {
			sqlStrBuilder.append(" AND ictbrck.INST_CODE = 'XXXX' ");
		}
		else if (takasTipi.equals(KSPConstants.SETTLEMENT_TYPE_SKP)) {
			sqlStrBuilder.append(" AND ictbrck.INST_CODE = 'XXXX' ");
		}
		else if (takasTipi.equals(KSPConstants.SETTLEMENT_TYPE_SKO)) {
			sqlStrBuilder.append(" AND ictbrck.INST_CODE = 'XXXX' ");
		}
		else {
			sqlStrBuilder.append(" AND ictbrck.INST_CODE in ('" + KSPConstants.SARTLI_VIRMAN_GERCEKLESTIRME_ALACAK_DAGITIMI + "','"
					+ KSPConstants.SARTLI_VIRMAN_TAKAS_ALACAK_DAGITIMI + "','" + KSPConstants.AK_TEMHES_TEMERRUT_ALACAGI + "') ");
		}

		sqlStrBuilder.append(" and itbrck.to_mbr_id_Oid = m.objid ");
		if (spin.getAsString("SETTLEMENT_DATE").length() > 0) {
			sqlStrBuilder.append(" AND itbrck.process_date = TO_DATE(?,'YYYYMMDD')");
			spOut.put("PARAMS", index, "-1", spin.getAsString("SETTLEMENT_DATE"));
			index++;
		}
		if (spin.getAsString("ISIN").length() > 0) {
			sqlStrBuilder.append(" AND ISIN =?");
			spOut.put("PARAMS", index, "-1", spin.getAsString("ISIN"));
			index++;
		}
		if (spin.getAsString("MBR_ID").length() > 0) {
			sqlStrBuilder.append(" AND MBR_ID = ? ");
			spOut.put("PARAMS", index, "-1", spin.getAsString("MBR_ID"));
			index++;
		}
		if (spin.getAsString("DC_FLAG").length() > 0) {
			sqlStrBuilder.append(" AND 'C' = ? ");
			spOut.put("PARAMS", index, "-1", spin.getAsString("DC_FLAG"));
			index++;
		}
		sqlStrBuilder.append(" group by m.mbr_id, isins.isin,sad.ADD_DEF_CODE,  itbrck.process_date, ictbrck.INST_CODE ");

		sqlStrBuilder.append(" ) ");

		sqlStrBuilder.append(" group by TAKAS_TARIHI, UYE, ISIN,EKTANIM, TEMERRUT, DC_FLAG, TAKAS_TIPI, BP_FLAG ");

		sqlStrBuilder.append(" HAVING SUM(GunBasi)  > 0 ");
		if (spin.get("HEPSIMI").toBoolean())
			sqlStrBuilder.append(" and  sum(Kalan) > 0  ");

		sqlStrBuilder.append(" ORDER BY TAKAS_TARIHI, UYE, ISIN,EKTANIM, TEMERRUT, DC_FLAG ");

		spOut.put("SQL_STR", sqlStrBuilder.toString());
		return spOut;

	}

	public SP generateSQLStringTE(SP spin) throws CSException, KSPException {

		StringBuilder sqlStrBuilder = new StringBuilder("");
		SP spOut = new SP();
		int index = 0;

		String takasTipi = spin.getAsString("TAKAS_TIPI").length() > 0 ? spin.getAsString("TAKAS_TIPI") : "";
		String debitCredit = spin.existsAndNotBlank("TEMERRUT") ? spin.getAsString("TEMERRUT") : "T";

		sqlStrBuilder.append("select /* RP146_1 */ TO_CHAR(TAKAS_TARIHI,'DD/MM/YYYY') TAKAS_TARIHI ");
		sqlStrBuilder.append(" , UYE, TAKAS_TIPI ,ISIN,EKTANIM, TEMERRUT, GUNBASI, Sum(KALAN) KALAN");
		sqlStrBuilder.append(",DC_FLAG BORC_ALACAK, '' ALT_HESAP  from ( ");

		sqlStrBuilder.append(" select trunc(itbrck.vl_end_date) TAKAS_TARIHI, ");
		sqlStrBuilder.append(" mbr_id UYE, ");
		sqlStrBuilder.append(" decode(ictbrck.INST_CODE," +
		        "'" + KSPConstants.AK_TEMHES_TEMERRUT_ALACAGI + "'," +
		        "decode(account_class.acc_class, '" + KSPConstants.REPO_AK_TAKAS_HAVUZ_HESABI + "','" + KSPConstants.SETTLEMENT_TYPE_REPO + "','" + KSPConstants.SETTLEMENT_TYPE_NET + "')," +
				"'" + KSPConstants.AK_TEMHES_BRUT_TEMERRUT_ALACAGI + "','" + KSPConstants.SETTLEMENT_TYPE_BRUT + "'," +
		        "'" + KSPConstants.AK_TAKASBANK_TEMERRUT_HESABI_TAKASBANK_TEMERRUT_HAVUZU_ANLIK + "','" + KSPConstants.SETTLEMENT_TYPE_NET + "'," +
		        "'" + KSPConstants.AK_TAKASBANK_NCCP_TEMERRUT_HESABI_TAKASBANK_TEMERRUT_HAVUZU_ANLIK + "','" + KSPConstants.SETTLEMENT_TYPE_NET + "'," +
		        "'" + KSPConstants.TBFOB_TALIMATI + "','" + KSPConstants.SETTLEMENT_TYPE_NET + "'," +
		        "'" + KSPConstants.AK_TAKASBANK_TEMERRUT_HESABI_TAKASBANK_BRUT_TEMERRUT_HAVUZU_ANLIK + "','" + KSPConstants.SETTLEMENT_TYPE_BRUT + "'," +
		        "'" + KSPConstants.AK_TAKASBANK_TEMERRUT_HESABI_TAKASBANK_TEMERRUT_REPO_HAVUZU_ANLIK + "','" + KSPConstants.SETTLEMENT_TYPE_REPO +
		        "') TAKAS_TIPI, ");
		sqlStrBuilder.append(" isin ISIN, sad.ADD_DEF_CODE EKTANIM, '" + KSPConstants.HESAP_AKTEMHES + "' TEMERRUT, ");

		sqlStrBuilder.append(" iisecd.first_amount GunBasi, ");
		sqlStrBuilder.append(" itbrck.remainder Kalan, ");
		sqlStrBuilder.append(" decode(ictbrck.INST_CODE," +
		        "'" + KSPConstants.AK_TEMHES_TEMERRUT_ALACAGI + "','" + TradeConstants.CREDIT + "'," +
		        "'" + KSPConstants.AK_TEMHES_BRUT_TEMERRUT_ALACAGI + "','" + TradeConstants.CREDIT + "'," +
		        "'" + KSPConstants.AK_TAKASBANK_TEMERRUT_HESABI_TAKASBANK_TEMERRUT_HAVUZU_ANLIK + "','" + TradeConstants.DEBIT + "'," +
		        "'" + KSPConstants.AK_TAKASBANK_NCCP_TEMERRUT_HESABI_TAKASBANK_TEMERRUT_HAVUZU_ANLIK + "','" + TradeConstants.DEBIT + "'," +
		        "'" + KSPConstants.TBFOB_TALIMATI + "','" + TradeConstants.DEBIT + "'," +
		        "'" + KSPConstants.AK_TAKASBANK_TEMERRUT_HESABI_TAKASBANK_BRUT_TEMERRUT_HAVUZU_ANLIK + "','" + TradeConstants.DEBIT + "'," +
		        "'" + KSPConstants.AK_TAKASBANK_TEMERRUT_HESABI_TAKASBANK_TEMERRUT_REPO_HAVUZU_ANLIK + "','" + TradeConstants.DEBIT + "') DC_FLAG ");

		sqlStrBuilder.append(" from instructions itbrck, inst_Codes ictbrck, members m, isins_mics im, isins, accounts acc, account_classes account_class,");

		sqlStrBuilder.append(" sec_additional_defs sad,  ");
		sqlStrBuilder.append(" II_SEC_DEFAULTS iisecd ");
		sqlStrBuilder.append(" where itbrck.record_status='A' ");
		sqlStrBuilder.append(" and itbrck.INST_CODE_OID = ictbrck.objid ");
		sqlStrBuilder.append(" and itbrck.ISIN_MIC_OID =  im.objid ");
		sqlStrBuilder.append(" and im.ISIN_OID = isins.objid ");
		sqlStrBuilder.append(" and itbrck.ADD_DEF_CODE_OID = sad.objid ");
		sqlStrBuilder.append(" AND IISECD.INST_ID_OID = itbrck.objid ");
		sqlStrBuilder.append(" AND acc.objid = itbrck.FROM_CSD_ACC_ID_OID");
		sqlStrBuilder.append(" AND account_class.OBJID = acc.ACC_CLASS_OID");

		sqlStrBuilder.append(" and itbrck.INST_STAT in ('AN','BB','BH','BK','GI','GO', 'SB', 'ST', 'TB', 'OK') ");
		if (spin.getAsString("SETTLEMENT_DATE").length() > 0) {
			sqlStrBuilder.append(" AND itbrck.vl_end_date  = TO_DATE(?,'YYYYMMDD')");
			spOut.put("PARAMS", index, "-1", spin.getAsString("SETTLEMENT_DATE"));
			index++;
		}

		sqlStrBuilder.append("and itbrck.from_mbr_id_Oid = m.objid");
		if (takasTipi.equals(KSPConstants.SETTLEMENT_TYPE_NET)) {
			sqlStrBuilder.append(" AND (( ( ictbrck.INST_CODE in ('" + KSPConstants.AK_TEMHES_TEMERRUT_ALACAGI + "') )");
			sqlStrBuilder.append(" OR (    0 < (SELECT COUNT (*) ");
			sqlStrBuilder.append(" FROM instructions i2, inst_codes ic2 ");
			sqlStrBuilder.append(" WHERE     I2.INST_CODE_OID = IC2.OBJID ");

			sqlStrBuilder.append(" AND i2.vl_end_date = TO_DATE (?, 'YYYYMMDD') ");
			spOut.put("PARAMS", index, "-1", spin.getAsString("SETTLEMENT_DATE"));
			sqlStrBuilder.append(" AND i2.INST_STAT IN ('AN','BB','BH','BK','GI','GO','SB','ST','TB','OK','IK','IT') ");
			sqlStrBuilder.append(" AND I2.RECORD_STATUS = 'A' ");
			sqlStrBuilder.append(" AND IC2.RECORD_STATUS = 'A' ");
			sqlStrBuilder.append(" AND itbrck.ISIN_MIC_OID = i2.ISIN_MIC_OID ");
			sqlStrBuilder.append(" AND ITBRCK.from_mbr_id_oid= i2.from_mbr_id_oid ");
			sqlStrBuilder.append(" AND ic2.INST_CODE IN (");
			sqlStrBuilder.append(" 						 '" + KSPConstants.AK_TAKASBANK_TEMERRUT_HESABI_TAKASBANK_TEMERRUT_HAVUZU_ANLIK + "',");
			sqlStrBuilder.append(" 						 '" + KSPConstants.AK_TAKASBANK_NCCP_TEMERRUT_HESABI_TAKASBANK_TEMERRUT_HAVUZU_ANLIK + "'");
			sqlStrBuilder.append(" 						 )");
			sqlStrBuilder.append(" AND ROWNUM = 1) ");
			sqlStrBuilder.append(" AND ictbrck.INST_CODE IN (");
			sqlStrBuilder.append(" 							 '" + KSPConstants.AK_TAKASBANK_TEMERRUT_HESABI_TAKASBANK_TEMERRUT_HAVUZU_ANLIK + "',");
			sqlStrBuilder.append(" 							 '" + KSPConstants.AK_TAKASBANK_NCCP_TEMERRUT_HESABI_TAKASBANK_TEMERRUT_HAVUZU_ANLIK + "',");
			sqlStrBuilder.append(" 							 '" + KSPConstants.TBFOB_TALIMATI + "'");
			sqlStrBuilder.append(" 							)))");
			index++;
		}
		else if (takasTipi.equals(KSPConstants.SETTLEMENT_TYPE_BRUT)) {
			sqlStrBuilder
					.append(" AND ((ictbrck.INST_CODE in ('" + KSPConstants.AK_TEMHES_BRUT_TEMERRUT_ALACAGI
			                + "', '" + KSPConstants.AK_TAKASBANK_TEMERRUT_HESABI_TAKASBANK_BRUT_TEMERRUT_HAVUZU_ANLIK + "') ) ");
		}
		else if (takasTipi.equals(KSPConstants.SETTLEMENT_TYPE_REPO)) {
			sqlStrBuilder.append(" AND ((ictbrck.INST_CODE in ('" + KSPConstants.AK_TEMHES_TEMERRUT_ALACAGI + "', "
			        + "'" + KSPConstants.AK_TAKASBANK_TEMERRUT_HESABI_TAKASBANK_TEMERRUT_REPO_HAVUZU_ANLIK + "') ) ");
		}
		else {
			sqlStrBuilder.append(" AND (( ( ictbrck.INST_CODE in ('" + KSPConstants.AK_TEMHES_TEMERRUT_ALACAGI + "', "
			        + "'" + KSPConstants.AK_TEMHES_BRUT_TEMERRUT_ALACAGI + "',"
			        + "'" + KSPConstants.AK_TAKASBANK_TEMERRUT_HESABI_TAKASBANK_BRUT_TEMERRUT_HAVUZU_ANLIK + "',"
			        + "'" + KSPConstants.AK_TAKASBANK_TEMERRUT_HESABI_TAKASBANK_TEMERRUT_REPO_HAVUZU_ANLIK + "') )");


			sqlStrBuilder.append(" OR (    0 < (SELECT COUNT (*) ");
			sqlStrBuilder.append(" FROM instructions i2, inst_codes ic2 ");
			sqlStrBuilder.append(" WHERE     I2.INST_CODE_OID = IC2.OBJID ");
			sqlStrBuilder.append(" AND i2.vl_end_date = TO_DATE (?, 'YYYYMMDD') ");
			spOut.put("PARAMS", index, "-1", spin.getAsString("SETTLEMENT_DATE"));
			sqlStrBuilder.append(" AND i2.INST_STAT IN ('AN','BB','BH','BK','GI','GO','SB','ST','TB','OK','IK','IT') ");
			sqlStrBuilder.append(" AND I2.RECORD_STATUS = 'A' ");
			sqlStrBuilder.append(" AND IC2.RECORD_STATUS = 'A' ");
			sqlStrBuilder.append(" AND itbrck.ISIN_MIC_OID = i2.ISIN_MIC_OID ");
			sqlStrBuilder.append(" AND ITBRCK.from_mbr_id_oid= i2.from_mbr_id_oid ");
			sqlStrBuilder.append(" AND ic2.INST_CODE IN (");
			sqlStrBuilder.append(" 						 '" + KSPConstants.AK_TAKASBANK_TEMERRUT_HESABI_TAKASBANK_TEMERRUT_HAVUZU_ANLIK + "',");
			sqlStrBuilder.append(" 						 '" + KSPConstants.AK_TAKASBANK_NCCP_TEMERRUT_HESABI_TAKASBANK_TEMERRUT_HAVUZU_ANLIK + "'");
			sqlStrBuilder.append(" 						 )");
			sqlStrBuilder.append(" AND ROWNUM = 1) ");

			sqlStrBuilder.append(" AND ictbrck.INST_CODE IN (");
			sqlStrBuilder.append(" 							 '" + KSPConstants.AK_TAKASBANK_TEMERRUT_HESABI_TAKASBANK_TEMERRUT_HAVUZU_ANLIK + "',");
			sqlStrBuilder.append(" 							 '" + KSPConstants.AK_TAKASBANK_NCCP_TEMERRUT_HESABI_TAKASBANK_TEMERRUT_HAVUZU_ANLIK + "',");
			sqlStrBuilder.append(" 							 '" + KSPConstants.TBFOB_TALIMATI + "'");
			sqlStrBuilder.append(" 							)))");
			index++;
		}

		if (spin.getAsString("ISIN").length() > 0) {
			sqlStrBuilder.append(" AND ISIN =?");
			spOut.put("PARAMS", index, "-1", spin.getAsString("ISIN"));
			index++;
		}
		if (spin.getAsString("MBR_ID").length() > 0) {
			sqlStrBuilder.append(" AND MBR_ID = ? ");
			spOut.put("PARAMS", index, "-1", spin.getAsString("MBR_ID"));
			index++;
		}

		sqlStrBuilder.append(" ) )");

		sqlStrBuilder.append(" WHERE 1 = 1 ");

		if (!debitCredit.equals("T")) {
			sqlStrBuilder.append(" AND DC_FLAG = ?");
			spOut.put("PARAMS", index++, "-1", (debitCredit.equals("C") ? TradeConstants.CREDIT : TradeConstants.DEBIT));
		}

		if (StringUtils.isNotBlank(takasTipi)) {
			sqlStrBuilder.append(" AND TAKAS_TIPI = ? ");
			spOut.put("PARAMS", index++, "-1", takasTipi);
		}

		sqlStrBuilder.append(" group by TAKAS_TARIHI, GUNBASI, UYE, ISIN,EKTANIM, TEMERRUT, DC_FLAG, TAKAS_TIPI ");

		sqlStrBuilder.append(" HAVING SUM(GunBasi)  > 0 ");
		if (spin.get("HEPSIMI").toBoolean())
			sqlStrBuilder.append(" and  sum(Kalan) > 0  ");

		sqlStrBuilder.append(" ORDER BY TAKAS_TARIHI, UYE, ISIN,EKTANIM, TEMERRUT, DC_FLAG");

		spOut.put("SQL_STR", sqlStrBuilder.toString());

		return spOut;
	}

	@MksService(serviceName = MksServiceEnum.RP146_CREATE_ZIP_REPORT)
	public SP createRP146ZipReport(SP spIn) throws CSException {

		SP reportDataBag = new SP();

		Connection conn = null;
		PreparedStatement pstmt = null;
		PreparedStatement pstmt2 = null;
		ResultSet resultAS = null;
		ResultSet resultTE = null;
		String sqlStr = "";
		try {

			String reportName = spIn.get("REPORT_NAME").toString();
			String dataSource = spIn.get("DATA_SOURCE").toString();
			ReportInfo reportInfo = new ReportDefinitionModel().findByReportName(reportName);

			boolean raporAS = spIn.get("RAPOR_AS").toBoolean();
			boolean raporTE = spIn.get("RAPOR_TE").toBoolean();

			conn = JdbcUtil.getConnection(dataSource);

			if (raporAS) {
				SP ASSP = generateSQLStringAS(spIn);
				sqlStr = ASSP.existsAndNotEmpty("SQL_STR") ? ASSP.getAsString("SQL_STR") : "";
				pstmt = JdbcUtil.prepareStatement(conn, ASSP);
				if (CacheUtil.getGeneralParamValue(KSPConstants.MAX_ZIP_QUERY_SIZE_ENABLED, "1").equals("1") &&
				        !spIn.existsKey("IS_ONLINE") && reportInfo.getReportDefinition().getMaxZipQuerySize() != null) {
					pstmt.setMaxRows(reportInfo.getReportDefinition().getMaxZipQuerySize());
				}
				resultAS = pstmt.executeQuery();

			}
			if (raporTE) {
				SP TESP = generateSQLStringTE(spIn);
				sqlStr = TESP.existsAndNotEmpty("SQL_STR") ? TESP.getAsString("SQL_STR") : "";
				pstmt2 = JdbcUtil.prepareStatement(conn, TESP);
				if (CacheUtil.getGeneralParamValue(KSPConstants.MAX_ZIP_QUERY_SIZE_ENABLED, "1").equals("1") &&
				        !spIn.existsKey("IS_ONLINE") && reportInfo.getReportDefinition().getMaxZipQuerySize() != null) {
					pstmt.setMaxRows(reportInfo.getReportDefinition().getMaxZipQuerySize());
				}
				resultTE = pstmt2.executeQuery();
			}
			String fieldName = "";
			int rowRp = 0;
			if (raporAS)
				while (resultAS.next()) {
					if (rowRp > reportInfo.getReportDefinition().getMaxZipRows()) {
						break;
					}
					int sizeReportField = reportInfo.getReportFields().size();
					ReportField reportField = null;
					for (int i = 0; i <= sizeReportField; i++) {
						if (i != sizeReportField) {
							reportField = (ReportField) reportInfo.getReportFields().get(i);
							fieldName = reportField.getFieldName();
						}

						String fieldValue = getFieldValue(resultAS, fieldName);
						reportDataBag.put("CORE_DATA", rowRp, fieldName, fieldValue);
					}
					rowRp++;
				}
			if (raporTE)
				while (resultTE.next()) {
					if (rowRp > reportInfo.getReportDefinition().getMaxZipRows()) {
						break;
					}
					int sizeReportField = reportInfo.getReportFields().size();
					ReportField reportField = null;
					for (int i = 0; i <= sizeReportField; i++) {
						if (i != sizeReportField) {
							reportField = (ReportField) reportInfo.getReportFields().get(i);
							fieldName = reportField.getFieldName();
						}

						String fieldValue = getFieldValue(resultTE, fieldName);
						reportDataBag.put("CORE_DATA", rowRp, fieldName, fieldValue);
					}
					rowRp++;
				}
			int newRow = 0;
			int sizeRecordCount = spIn.getSize("CORE_DATA");

			for (int row = 0; row < sizeRecordCount; row++) {
				if (row > reportInfo.getReportDefinition().getMaxZipRows() + 5) {
					break;
				}

				reportDataBag.put("CORE_DATA", newRow, "TAKAS_TARIHI", reportDataBag.get("CORE_DATA", row, "TAKAS_TARIHI"));
				reportDataBag.put("CORE_DATA", newRow, "UYE", reportDataBag.get("CORE_DATA", row, "UYE"));
				reportDataBag.put("CORE_DATA", newRow, "TAKAS_TIPI", reportDataBag.get("CORE_DATA", row, "TAKAS_TIPI"));
				reportDataBag.put("CORE_DATA", newRow, "ISIN", reportDataBag.get("CORE_DATA", row, "ISIN"));
				reportDataBag.put("CORE_DATA", newRow, "EKTANIM", reportDataBag.get("CORE_DATA", row, "EKTANIM"));
				reportDataBag.put("CORE_DATA", newRow, "TEMERRUT", reportDataBag.get("CORE_DATA", row, "TEMERRUT"));
				reportDataBag.put("CORE_DATA", newRow, "GUNBASI", reportDataBag.get("CORE_DATA", row, "GUNBASI"));
				reportDataBag.put("CORE_DATA", newRow, "KALAN", reportDataBag.get("CORE_DATA", row, "KALAN"));
				reportDataBag.put("CORE_DATA", newRow, "BORC_ALACAK", reportDataBag.get("CORE_DATA", row, "BORC_ALACAK"));
				reportDataBag.put("CORE_DATA", newRow, "ALT_HESAP", reportDataBag.get("CORE_DATA", row, "ALT_HESAP"));

				newRow++;
			}

			reportDataBag.put("REPORT_COUNT", String.valueOf(newRow));
			reportDataBag.put("SQL_STR", sqlStr);

		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
			ExceptionHandler.throwCSException(e);
		}
		finally {
			JdbcUtil.close(resultAS);
			JdbcUtil.close(resultTE);
			JdbcUtil.close(pstmt);
			JdbcUtil.close(conn);
		}
		return reportDataBag;
	}

}