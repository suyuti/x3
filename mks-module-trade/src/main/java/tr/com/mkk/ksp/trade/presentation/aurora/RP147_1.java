package tr.com.mkk.ksp.trade.presentation.aurora;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.cache.model.ReportInfo;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.JdbcUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.common.report.orm.ReportField;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.ReportDefinitionModel;
import tr.com.mkk.ksp.core.util.SPUtil;
import tr.com.mkk.ksp.trade.internal.TradeConstants;
import tr.com.mkk.ksp.trade.orm.InvSettlementDc;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Trade)
public class RP147_1 extends AbstractReport {
	/**
	 * RP 147 A/S işlemlerinin genel durumunu veren rapordur UG3
	 */

	public CSBag createReport(SP sqlSp) throws CSException {
		CSBag bagOut = new CSBag();
		CSBag reportDataBag = new CSBag();

		Connection conn = null;
		PreparedStatement pstmt = null;
		PreparedStatement pstmt2 = null;
		ResultSet resultAS = null;
		ResultSet resultTE = null;
		try {

			String reportName = sqlSp.get("REPORT_NAME").toString();
			String dataSource = sqlSp.get("DATA_SOURCE").toString();
			ReportInfo reportInfo = new ReportDefinitionModel().findByReportName(reportName);

			boolean raporAS = sqlSp.get("RAPOR_AS").toBoolean();
			boolean raporTE = sqlSp.get("RAPOR_TE").toBoolean();

			conn = JdbcUtil.getConnection(dataSource);

			if (raporAS) {
				SP ASSP = generateSQLStringAS(sqlSp);
				pstmt = JdbcUtil.prepareStatement(conn, ASSP);
				resultAS = pstmt.executeQuery();

			}
			if (raporTE) {
				SP TESP = generateSQLStringTE(sqlSp);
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
				reportDataBag.put("CORE_DATA", newRow, "HESAPNO", bagOut.get("CORE_DATA", row, "HESAPNO"));
				reportDataBag.put("CORE_DATA", newRow, "GUNBASI", bagOut.get("CORE_DATA", row, "GUNBASI"));
				reportDataBag.put("CORE_DATA", newRow, "KALAN", bagOut.get("CORE_DATA", row, "KALAN"));
				reportDataBag.put("CORE_DATA", newRow, "BORC_ALACAK", bagOut.get("CORE_DATA", row, "BORC_ALACAK"));
				reportDataBag.put("CORE_DATA", newRow, "ALT_HESAP", bagOut.get("CORE_DATA", row, "ALT_HESAP"));

				newRow++;
			}

			reportDataBag.put("REPORT_COUNT", String.valueOf(newRow));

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
		StringBuilder sqBuilder = new StringBuilder();

		if (!("".equals(spin.get("HESAPNO").toString())))
			if (("".equals(spin.get("MBR_ID").toString())))
				ExceptionHandler.throwCSException("Hesap numarası ile sorgularda üye bilgisi girilmelidir.");

		SP spSql = new SP();

		String takasTipi = spin.get("TAKAS_TIPI").toString().length() > 0 ? spin.get("TAKAS_TIPI").toString() : "";

		sqBuilder.append(" /*RP147_1*/ SELECT TO_CHAR(TAKAS_TARIHI,'DD/MM/YYYY') TAKAS_TARIHI, UYE, II_MBR_ACC_NO HESAPNO, "
				+ " TAKAS_TIPI, ISIN,EKTANIM,"
				+ " SUM(GunBasi) GUNBASI, SUM(KALAN) KALAN , DC_FLAG BORC_ALACAK, DECODE(nvl(BP_FLAG,'X'),'BLOCK','B','POOL','S',null) ALT_HESAP"
				+ " FROM"
				+ " 	( ");

		sqBuilder.append("SELECT itbrck.SETTLEMENT_DATE TAKAS_TARIHI, mbr_id UYE, "
				+ "  DECODE(error_Code_oid,'0000', itbrck.II_MBR_ACC_NO_UPDATE,'AKHATAP') II_MBR_ACC_NO,"
				+ "  itbrck.settlement_type TAKAS_TIPI, "
				+ "  isin ISIN, 'A' EKTANIM,"
				+ " 	SUM(itbrck.Amount) GunBasi, "
				+ " 	SUM(itbrck.Amount) Kalan, "
				+ " 	DECODE (DC_Flag,'C','A','B') Dc_Flag, "
				+ " 	bp_flag "
				+ " 	FROM inv_settlement_dc itbrck, members m, isins_mics im, isins"
				+ " 	WHERE itbrck.record_status='A'"
				+ "  AND m.RECORD_STATUS='A' "
				+ "  AND im.RECORD_STATUS='A' "
				+ "  AND isins.RECORD_STATUS='A' "
				+ " 	AND itbrck.ISIN_MIC_OID =  im.objid"
				+ " 	AND im.ISIN_OID = isins.objid"
				+ " 	AND (itbrck.ci_mbr_id_Oid = m.objid AND itbrck.error_Code_Oid='0000')"
				+ "	AND itbrck.op_stat='A'");
		if (spin.get("SETTLEMENT_DATE").toString().length() > 0) {
			sqBuilder.append("	AND itbrck.SETTLEMENT_DATE = TO_DATE(?,'YYYYMMDD')");
			spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", spin.get("SETTLEMENT_DATE").toString());
		}
		if (spin.get("MBR_ID").toString().length() > 0) {
			sqBuilder.append("	AND mbr_id = ? ");
			spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", spin.get("MBR_ID").toString());
		}
		if (spin.get("ISIN").toString().length() > 0) {
			sqBuilder.append("	AND ISIN = ?");
			spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", spin.get("ISIN").toString());
		}
		if (spin.get("HESAPNO").toString().length() > 0) {
			if (spin.get("HESAPNO").toString().equalsIgnoreCase("AKHATAP")) {

				sqBuilder.append("	AND itbrck.error_Code_Oid <> '0000'  ");
			}
			else {
				sqBuilder.append("	AND II_MBR_ACC_NO_UPDATE = ?  ");
			}
			if (!spin.get("HESAPNO").toString().equalsIgnoreCase("AKHATAP"))
				spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", spin.get("HESAPNO").toString());
		}
		if (spin.get("ALACAKBORC").toString().length() > 0) {
			if (spin.get("ALACAKBORC").toString().equals("A")) {
				sqBuilder.append(" AND DC_Flag= ? ");
				spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", "C");
			}
			else if (spin.get("ALACAKBORC").toString().equals("B")) {
				sqBuilder.append(" AND DC_Flag= ?");
				spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", "D");
			}
		}
		if (StringUtils.isNotEmpty(takasTipi)) {
			sqBuilder.append(" AND itbrck.settlement_type = ?");
			spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", takasTipi);
		}
		else {
			sqBuilder.append(" AND itbrck.settlement_type <> '" + KSPConstants.SETTLEMENT_TYPE_OPSIYON + "'");
		}

		sqBuilder.append("	GROUP BY m.mbr_id, isins.isin,DECODE(error_Code_oid,'0000', itbrck.II_MBR_ACC_NO_UPDATE,'AKHATAP'),itbrck.SETTLEMENT_DATE,error_Code_oid,"
				+ "	DC_Flag, itbrck.settlement_type, bp_flag"
				+ "	HAVING SUM(itbrck.amount) > 0"
				+ "  UNION ALL"
				+ "  SELECT itbrck.SETTLEMENT_DATE TAKAS_TARIHI, mbr_id UYE, "
				+ " 	DECODE(error_Code_oid,'0000', itbrck.II_MBR_ACC_NO_UPDATE,'AKHATAP') II_MBR_ACC_NO,"
				+ "  itbrck.settlement_type TAKAS_TIPI, "
				+ "  isin ISIN, 'A' EKTANIM,"
				+ " 	SUM(itbrck.Amount) GunBasi, "
				+ " 	SUM(itbrck.Amount) Kalan, "
				+ " 	DECODE (DC_Flag,'C','A','B') Dc_Flag, "
				+ " 	bp_flag "
				+ " 	FROM inv_settlement_dc itbrck, members m, isins_mics im, isins"
				+ " 	WHERE itbrck.record_status='A'"
				+ "  AND m.RECORD_STATUS='A' "
				+ "  AND im.RECORD_STATUS='A' "
				+ "  AND isins.RECORD_STATUS='A' "
				+ " 	AND itbrck.ISIN_MIC_OID =  im.objid"
				+ " 	AND im.ISIN_OID = isins.objid"
				+ "	AND (itbrck.ii_mbr_id_Oid = m.objid AND itbrck.error_Code_Oid<>'0000')"
				+ "	AND itbrck.op_stat='A'");
		if (spin.get("SETTLEMENT_DATE").toString().length() > 0) {
			sqBuilder.append("	AND itbrck.SETTLEMENT_DATE = TO_DATE(?,'YYYYMMDD')");
			spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", spin.get("SETTLEMENT_DATE").toString());
		}
		if (spin.get("MBR_ID").toString().length() > 0) {
			sqBuilder.append("	AND mbr_id  = ? ");
			spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", spin.get("MBR_ID").toString());
		}
		if (spin.get("ISIN").toString().length() > 0) {
			sqBuilder.append("	AND ISIN = ?");
			spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", spin.get("ISIN").toString());
		}
		if (spin.get("HESAPNO").toString().length() > 0) {
			if (spin.get("HESAPNO").toString().equalsIgnoreCase("AKHATAP")) {

				sqBuilder.append("	AND itbrck.error_Code_Oid <> '0000'  ");
			}
			else {
				sqBuilder.append("	AND II_MBR_ACC_NO_UPDATE = ?  ");
			}
			if (!spin.get("HESAPNO").toString().equalsIgnoreCase("AKHATAP"))
				spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", spin.get("HESAPNO").toString());
		}
		if (spin.get("ALACAKBORC").toString().length() > 0) {
			if (spin.get("ALACAKBORC").toString().equals("A")) {
				sqBuilder.append(" AND DC_Flag= ? ");
				spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", "C");
			}
			else if (spin.get("ALACAKBORC").toString().equals("B")) {
				sqBuilder.append(" AND DC_Flag= ?");
				spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", "D");
			}
		}

		if (StringUtils.isNotEmpty(takasTipi)) {
			sqBuilder.append(" AND itbrck.settlement_type = ?");
			spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", takasTipi);
		}
		else {
			sqBuilder.append(" AND itbrck.settlement_type <> '" + KSPConstants.SETTLEMENT_TYPE_OPSIYON + "' ");
		}

		sqBuilder.append("  GROUP BY m.mbr_id, isins.isin,DECODE(error_Code_oid,'0000', itbrck.II_MBR_ACC_NO_UPDATE,'AKHATAP'),itbrck.SETTLEMENT_DATE,error_Code_oid,"
				+ "	DC_Flag, itbrck.settlement_type, bp_flag"
				+ "	HAVING SUM(itbrck.amount) > 0");

		// her ikisi için ya da borclular icin
		if ((spin.get("ALACAKBORC").toString().length() <= 0) ||
				(spin.get("ALACAKBORC").toString().length() > 0 && spin.get("ALACAKBORC").toString().equals("B"))) {
			sqBuilder.append("	UNION ALL"
					+ " SELECT itbrck.process_date TAKAS_TARIHI, mbr_id UYE, "
					+ " (SELECT DISTINCT DECODE (isd.error_code_oid,'0000', isd.ii_mbr_acc_no_update,'AKHATAP')"
					+ " FROM inv_settlement_dc isd WHERE isd.ii_csd_acc_id_oid = itbrck.from_csd_acc_id_oid"
					+ " AND isd.settlement_date = itbrck.process_date "
					+ " AND isd.isin_mic_oid = itbrck.isin_mic_oid ");
			if (StringUtils.isNotEmpty(takasTipi)) {
				sqBuilder.append(" and isd.settlement_type = '" + takasTipi + "'");
			}
			else {
				sqBuilder.append(" AND isd.settlement_type <> '" + KSPConstants.SETTLEMENT_TYPE_OPSIYON + "' ");
			}

			sqBuilder.append(" and isd.record_status = 'A' and isd.op_stat = 'A') ii_mbr_acc_no, "
					+ "  decode(ictbrck.inst_code,'" + KSPConstants.YATIRIMCI_ALACAK_AKTARIM_TALIMATI + "','" + KSPConstants.SETTLEMENT_TYPE_NET
					+ "','" + KSPConstants.MAHSUP_ALACAK_AKTARIM_TALIMATI + "','" + KSPConstants.SETTLEMENT_TYPE_NET + "','"
					+ KSPConstants.TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI + "','" + KSPConstants.SETTLEMENT_TYPE_NET + "','"
					+ KSPConstants.MAHSUP_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI + "','" + KSPConstants.SETTLEMENT_TYPE_NET + "','"
					+ KSPConstants.BRUT_YATIRIMCI_ALACAK_AKTARIM_TALIMATI + "','" + KSPConstants.SETTLEMENT_TYPE_BRUT + "','"
					+ KSPConstants.REPO_TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI + "','" + KSPConstants.SETTLEMENT_TYPE_REPO + "','"
					+ KSPConstants.MAHSUP_BORC_KAPAMA_TALIMATI + "','" + KSPConstants.SETTLEMENT_TYPE_REPO + "','"
					+ KSPConstants.REPO_YATIRIMCI_ALACAK_AKTARIM_TALIMATI + "','" + KSPConstants.SETTLEMENT_TYPE_REPO + "','"
					+ KSPConstants.MAHSUP_AKTARIM_TALIMATI + "','" + KSPConstants.SETTLEMENT_TYPE_REPO + "','"
					+ KSPConstants.MKTR_TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI + "','" + KSPConstants.SETTLEMENT_TYPE_MKTR + "','"
					+ KSPConstants.MKTR_YATIRIMCI_ALACAK_AKTARIM_TALIMATI + "','" + KSPConstants.SETTLEMENT_TYPE_MKTR + "','"
					+ KSPConstants.SKP_TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI + "','" + KSPConstants.SETTLEMENT_TYPE_SKP + "','"
					+ KSPConstants.SKP_YATIRIMCI_ALACAK_AKTARIM_TALIMATI + "','" + KSPConstants.SETTLEMENT_TYPE_SKP + "','"
					+ KSPConstants.SKO_TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI + "','" + KSPConstants.SETTLEMENT_TYPE_SKO + "','"
					+ KSPConstants.SKO_YATIRIMCI_ALACAK_AKTARIM_TALIMATI + "','" + KSPConstants.SETTLEMENT_TYPE_SKO + "','"
					+ KSPConstants.BRUT_TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI + "','" + KSPConstants.SETTLEMENT_TYPE_BRUT + "') TAKAS_TIPI, "
					+ " isin ISIN, 'A' EKTANIM,"
					+ " 0  GunBasi,"
					+ " -itbrck.amount Kalan,"
					+ " 'B' Durum, "
					+ " (select ii.bp_flag from faz1adm2.inv_settlement_dc ii, faz1adm2.instructions i  where ii.INST_ID=i.inst_id and itbrck.inst_oid=i.objid ) bp_flag "
					+ " FROM transactions itbrck, inst_Codes ictbrck, members m, isins_mics im, isins"
					+ " WHERE itbrck.record_status='A'"
					+ " AND m.RECORD_STATUS='A' "
					+ " AND im.RECORD_STATUS='A' "
					+ " AND isins.RECORD_STATUS='A' "
					+ " AND itbrck.INST_CODE_OID = ictbrck.objid"
					+ " AND itbrck.ISIN_MIC_OID =  im.objid"
					+ " AND im.ISIN_OID = isins.objid"
					+ " AND itbrck.from_mbr_id_Oid = m.objid");

			if (takasTipi.equals(KSPConstants.SETTLEMENT_TYPE_NET))
				sqBuilder.append(" AND ictbrck.INST_CODE in( '" + KSPConstants.TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI + "','"
						+ KSPConstants.MAHSUP_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI + "')");
			else if (takasTipi.equals(KSPConstants.SETTLEMENT_TYPE_BRUT))
				sqBuilder.append(" AND ictbrck.INST_CODE = '" + KSPConstants.BRUT_TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI + "'");
			else if (takasTipi.equals(KSPConstants.SETTLEMENT_TYPE_REPO))
				sqBuilder.append(" AND ictbrck.INST_CODE in( '" + KSPConstants.REPO_TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI + "','"
						+ KSPConstants.MAHSUP_BORC_KAPAMA_TALIMATI + "')");
			else if (takasTipi.equals(KSPConstants.SETTLEMENT_TYPE_REPO))
				sqBuilder.append(" AND ictbrck.INST_CODE in( '" + KSPConstants.REPO_TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI + "','"
						+ KSPConstants.MAHSUP_BORC_KAPAMA_TALIMATI + "')");
			else if (takasTipi.equals(KSPConstants.SETTLEMENT_TYPE_MKTR))
				sqBuilder.append(" AND ictbrck.INST_CODE = '" + KSPConstants.MKTR_TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI + "'");
			else if (takasTipi.equals(KSPConstants.SETTLEMENT_TYPE_SKP))
				sqBuilder.append(" AND ictbrck.INST_CODE = '" + KSPConstants.SKP_TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI + "'");
			else if (takasTipi.equals(KSPConstants.SETTLEMENT_TYPE_SKO))
				sqBuilder.append(" AND ictbrck.INST_CODE = '" + KSPConstants.SKO_TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI + "'");
			else
				sqBuilder.append(" AND ictbrck.INST_CODE in( '" + KSPConstants.BRUT_TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI + "','"
						+ KSPConstants.REPO_TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI + "','" + KSPConstants.MAHSUP_BORC_KAPAMA_TALIMATI + "','" + KSPConstants.SKP_TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI + "','" + KSPConstants.SKO_TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI + "','"
						+ KSPConstants.MKTR_TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI + "','" + KSPConstants.TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI + "','" + KSPConstants.MAHSUP_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI
						+ "')");

			sqBuilder.append(" AND EXISTS ( SELECT 1 FROM inv_settlement_dc isd"
					+ " WHERE isd.ii_csd_acc_id_oid = itbrck.from_csd_acc_id_oid"
					+ " AND isd.settlement_date = itbrck.process_date"
					+ " AND isd.isin_mic_oid = itbrck.isin_mic_oid and isd.record_status = 'A' ");
			if (StringUtils.isNotEmpty(takasTipi)) {
				sqBuilder.append(" and isd.settlement_type = '" + takasTipi + "'");
			}
			else {
				sqBuilder.append(" AND isd.settlement_type <> '" + KSPConstants.SETTLEMENT_TYPE_OPSIYON + "' ");
			}
			if (spin.get("HESAPNO").toString().length() > 0) {
				if (spin.get("HESAPNO").toString().equalsIgnoreCase("AKHATAP")) {

					sqBuilder.append("	AND isd.error_Code_Oid <> '0000')");
				}
				else {
					sqBuilder.append("	AND isd.II_MBR_ACC_NO_UPDATE = ? )");
				}
				if (!spin.get("HESAPNO").toString().equalsIgnoreCase("AKHATAP"))
					spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", spin.get("HESAPNO").toString());
			}
			else {
				sqBuilder.append(")");
			}

			if (spin.get("SETTLEMENT_DATE").toString().length() > 0) {
				sqBuilder.append("	AND itbrck.process_date = TO_DATE(? ,'YYYYMMDD')");
				spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", spin.get("SETTLEMENT_DATE").toString());
			}
			if (spin.get("MBR_ID").toString().length() > 0) {
				sqBuilder.append("	AND m.mbr_id = ?  ");
				spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", spin.get("MBR_ID").toString());
			}
			if (spin.get("ISIN").toString().length() > 0) {
				sqBuilder.append("	AND ISIN = ? ");
				spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", spin.get("ISIN").toString());
			}
			if (spin.get("ALACAKBORC").toString().length() > 0) {
				if (spin.get("ALACAKBORC").toString().equals("B")) {

					if (takasTipi.equals(KSPConstants.SETTLEMENT_TYPE_NET))
						sqBuilder.append(" AND inst_code in( '" + KSPConstants.TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI + "','"
								+ KSPConstants.MAHSUP_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI + "')");
					else if (takasTipi.equals(KSPConstants.SETTLEMENT_TYPE_BRUT))
						sqBuilder.append(" AND inst_code = '" + KSPConstants.BRUT_TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI + "' ");
					else if (takasTipi.equals(KSPConstants.SETTLEMENT_TYPE_REPO))
						sqBuilder.append(" AND inst_code in( '" + KSPConstants.REPO_TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI + "','"
								+ KSPConstants.MAHSUP_BORC_KAPAMA_TALIMATI + "')");
					else if (takasTipi.equals(KSPConstants.SETTLEMENT_TYPE_MKTR))
						sqBuilder.append(" AND inst_code = '" + KSPConstants.MKTR_TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI + "' ");
					else if (takasTipi.equals(KSPConstants.SETTLEMENT_TYPE_SKP))
						sqBuilder.append(" AND inst_code = '" + KSPConstants.SKP_TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI + "' ");
					else if (takasTipi.equals(KSPConstants.SETTLEMENT_TYPE_SKO))
						sqBuilder.append(" AND inst_code = '" + KSPConstants.SKO_TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI + "' ");
					else
						sqBuilder.append(" AND inst_code in ('" + KSPConstants.BRUT_TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI + "','"
								+ KSPConstants.REPO_TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI + "','" + KSPConstants.MAHSUP_BORC_KAPAMA_TALIMATI + "','" 
								+ KSPConstants.MKTR_TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI + "','" + KSPConstants.SKP_TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI+ "','" 
								+ KSPConstants.SKO_TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI + "','" + KSPConstants.TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI + "','"
								+ KSPConstants.MAHSUP_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI + "') ");
				}
				else if (spin.get("ALACAKBORC").toString().equals("A")) {

					if (takasTipi.equals(KSPConstants.SETTLEMENT_TYPE_NET))
						sqBuilder.append(" AND inst_code in ('" + KSPConstants.YATIRIMCI_ALACAK_AKTARIM_TALIMATI + "','"
								+ KSPConstants.MAHSUP_ALACAK_AKTARIM_TALIMATI + "') ");
					else if (takasTipi.equals(KSPConstants.SETTLEMENT_TYPE_BRUT))
						sqBuilder.append(" AND inst_code = '" + KSPConstants.BRUT_YATIRIMCI_ALACAK_AKTARIM_TALIMATI + "' ");
					else if (takasTipi.equals(KSPConstants.SETTLEMENT_TYPE_REPO))
						sqBuilder.append(" AND inst_code in ('" + KSPConstants.REPO_YATIRIMCI_ALACAK_AKTARIM_TALIMATI + "','"
								+ KSPConstants.MAHSUP_AKTARIM_TALIMATI + "') ");
					else if (takasTipi.equals(KSPConstants.SETTLEMENT_TYPE_MKTR))
						sqBuilder.append(" AND inst_code = '" + KSPConstants.MKTR_YATIRIMCI_ALACAK_AKTARIM_TALIMATI + "' ");
					else if (takasTipi.equals(KSPConstants.SETTLEMENT_TYPE_SKP))
						sqBuilder.append(" AND inst_code = '" + KSPConstants.SKP_YATIRIMCI_ALACAK_AKTARIM_TALIMATI + "' ");
					else if (takasTipi.equals(KSPConstants.SETTLEMENT_TYPE_SKO))
						sqBuilder.append(" AND inst_code = '" + KSPConstants.SKO_YATIRIMCI_ALACAK_AKTARIM_TALIMATI + "' ");
					else
						sqBuilder.append(" AND inst_code in ('" + KSPConstants.YATIRIMCI_ALACAK_AKTARIM_TALIMATI + "','" + KSPConstants.MKTR_YATIRIMCI_ALACAK_AKTARIM_TALIMATI + "','"
								+ KSPConstants.SKP_YATIRIMCI_ALACAK_AKTARIM_TALIMATI + "','" + KSPConstants.SKO_YATIRIMCI_ALACAK_AKTARIM_TALIMATI + "','"
								+ KSPConstants.MAHSUP_ALACAK_AKTARIM_TALIMATI + "','" + KSPConstants.REPO_YATIRIMCI_ALACAK_AKTARIM_TALIMATI
								+ "','" + KSPConstants.MAHSUP_AKTARIM_TALIMATI + "','" + KSPConstants.BRUT_YATIRIMCI_ALACAK_AKTARIM_TALIMATI
								+ "') ");
				}
			}
		} // if //her ikisi için ya da borclular icin

		// her ikisi için ya da Alacaklilar icin
		if ((spin.get("ALACAKBORC").toString().length() <= 0) ||
				(spin.get("ALACAKBORC").toString().length() > 0 && spin.get("ALACAKBORC").toString().equals("A"))) {
			sqBuilder.append(" UNION ALL"
					+ " SELECT itbrck.process_date TAKAS_TARIHI, mbr_id UYE, "
					+ " (SELECT DISTINCT DECODE (isd.error_code_oid,'0000', isd.ii_mbr_acc_no_update,'AKHATAP')"
					+ " FROM inv_settlement_dc isd WHERE isd.ii_csd_acc_id_oid = itbrck.to_csd_acc_id_oid"
					+ " AND isd.settlement_date = itbrck.process_date AND isd.isin_mic_oid = itbrck.isin_mic_oid ");
			if (StringUtils.isNotEmpty(takasTipi)) {
				sqBuilder.append(" and isd.settlement_type = '" + takasTipi + "'");
			}
			else {
				sqBuilder.append(" AND isd.settlement_type <> '" + KSPConstants.SETTLEMENT_TYPE_OPSIYON + "' ");
			}
			sqBuilder.append("and isd.record_status = 'A' and isd.op_stat = 'A') ii_mbr_acc_no, "
					+ "  decode(ictbrck.inst_code,'" + KSPConstants.YATIRIMCI_ALACAK_AKTARIM_TALIMATI + "','" + KSPConstants.SETTLEMENT_TYPE_NET
					+ "','" + KSPConstants.MAHSUP_ALACAK_AKTARIM_TALIMATI + "','" + KSPConstants.SETTLEMENT_TYPE_NET + "','"
					+ KSPConstants.REPO_TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI + "','" + KSPConstants.SETTLEMENT_TYPE_REPO + "','"
					+ KSPConstants.MAHSUP_BORC_KAPAMA_TALIMATI + "','" + KSPConstants.SETTLEMENT_TYPE_REPO + "','"
					+ KSPConstants.REPO_YATIRIMCI_ALACAK_AKTARIM_TALIMATI + "','" + KSPConstants.SETTLEMENT_TYPE_REPO + "','"
					+ KSPConstants.MAHSUP_AKTARIM_TALIMATI + "','" + KSPConstants.SETTLEMENT_TYPE_REPO + "','"
					+ KSPConstants.TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI + "','" + KSPConstants.SETTLEMENT_TYPE_NET + "','"
					+ KSPConstants.MAHSUP_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI + "','" + KSPConstants.SETTLEMENT_TYPE_NET + "','"
					+ KSPConstants.MKTR_TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI + "','" + KSPConstants.SETTLEMENT_TYPE_MKTR + "','"
					+ KSPConstants.MKTR_YATIRIMCI_ALACAK_AKTARIM_TALIMATI + "','" + KSPConstants.SETTLEMENT_TYPE_MKTR + "','"
					+ KSPConstants.SKP_TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI + "','" + KSPConstants.SETTLEMENT_TYPE_SKP + "','"
					+ KSPConstants.SKP_YATIRIMCI_ALACAK_AKTARIM_TALIMATI + "','" + KSPConstants.SETTLEMENT_TYPE_SKP + "','"
					+ KSPConstants.SKO_TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI + "','" + KSPConstants.SETTLEMENT_TYPE_SKO + "','"
					+ KSPConstants.SKO_YATIRIMCI_ALACAK_AKTARIM_TALIMATI + "','" + KSPConstants.SETTLEMENT_TYPE_SKO + "','"
					+ KSPConstants.BRUT_YATIRIMCI_ALACAK_AKTARIM_TALIMATI + "','" + KSPConstants.SETTLEMENT_TYPE_BRUT + "','"
					+ KSPConstants.BRUT_TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI + "','" + KSPConstants.SETTLEMENT_TYPE_BRUT + "') TAKAS_TIPI, "
					+ " isin ISIN, 'A' EKTANIM,"
					+ "	0  GunBasi,"
					+ " -itbrck.amount Kalan,"
					+ " 'A' Durum, "
					+ " (select ii.bp_flag from faz1adm2.inv_settlement_dc ii, faz1adm2.instructions i  where ii.INST_ID=i.inst_id and itbrck.inst_oid=i.objid ) bp_flag "
					+ " FROM transactions itbrck, inst_Codes ictbrck, members m, isins_mics im, isins"
					+ " WHERE itbrck.record_status='A'"
					+ " AND m.RECORD_STATUS='A' "
					+ " AND im.RECORD_STATUS='A' "
					+ " AND isins.RECORD_STATUS='A' "
					+ " AND itbrck.INST_CODE_OID = ictbrck.objid"
					+ " AND itbrck.ISIN_MIC_OID =  im.objid"
					+ " AND im.ISIN_OID = isins.objid"
					+ " AND itbrck.to_mbr_id_Oid = m.objid");

			if (takasTipi.equals(KSPConstants.SETTLEMENT_TYPE_NET))
				sqBuilder.append(" AND ictbrck.INST_CODE in ('" + KSPConstants.YATIRIMCI_ALACAK_AKTARIM_TALIMATI + "','"
						+ KSPConstants.MAHSUP_ALACAK_AKTARIM_TALIMATI + "') ");
			else if (takasTipi.equals(KSPConstants.SETTLEMENT_TYPE_BRUT))
				sqBuilder.append(" AND ictbrck.INST_CODE = '" + KSPConstants.BRUT_YATIRIMCI_ALACAK_AKTARIM_TALIMATI + "'");
			else if (takasTipi.equals(KSPConstants.SETTLEMENT_TYPE_REPO))
				sqBuilder.append(" AND ictbrck.INST_CODE in ('" + KSPConstants.REPO_YATIRIMCI_ALACAK_AKTARIM_TALIMATI + "','"
						+ KSPConstants.MAHSUP_AKTARIM_TALIMATI + "') ");
			else if (takasTipi.equals(KSPConstants.SETTLEMENT_TYPE_MKTR))
				sqBuilder.append(" AND ictbrck.INST_CODE = '" + KSPConstants.MKTR_YATIRIMCI_ALACAK_AKTARIM_TALIMATI + "'");
			else if (takasTipi.equals(KSPConstants.SETTLEMENT_TYPE_SKP))
				sqBuilder.append(" AND ictbrck.INST_CODE = '" + KSPConstants.SKP_YATIRIMCI_ALACAK_AKTARIM_TALIMATI + "'");
			else if (takasTipi.equals(KSPConstants.SETTLEMENT_TYPE_SKO))
				sqBuilder.append(" AND ictbrck.INST_CODE = '" + KSPConstants.SKO_YATIRIMCI_ALACAK_AKTARIM_TALIMATI + "'");
			else
				sqBuilder.append(" AND ictbrck.INST_CODE in( '" + KSPConstants.BRUT_YATIRIMCI_ALACAK_AKTARIM_TALIMATI + "','"
						+ KSPConstants.MKTR_YATIRIMCI_ALACAK_AKTARIM_TALIMATI + "','" + KSPConstants.REPO_YATIRIMCI_ALACAK_AKTARIM_TALIMATI + "','" + KSPConstants.MAHSUP_AKTARIM_TALIMATI + "','"
						+ KSPConstants.SKP_YATIRIMCI_ALACAK_AKTARIM_TALIMATI + "','" + KSPConstants.SKO_YATIRIMCI_ALACAK_AKTARIM_TALIMATI + "','"
						+ KSPConstants.YATIRIMCI_ALACAK_AKTARIM_TALIMATI + "','" + KSPConstants.MAHSUP_ALACAK_AKTARIM_TALIMATI + "')");

			sqBuilder.append(" AND EXISTS ( SELECT 1 FROM inv_settlement_dc isd"
					+ " WHERE isd.ii_csd_acc_id_oid = itbrck.to_csd_acc_id_oid"
					+ " AND isd.settlement_date = itbrck.process_date"
					+ " AND isd.isin_mic_oid = itbrck.isin_mic_oid and isd.record_status = 'A'");
			if (StringUtils.isNotEmpty(takasTipi)) {
				sqBuilder.append(" and isd.settlement_type = '" + takasTipi + "'");
			}
			else {
				sqBuilder.append(" AND isd.settlement_type <> '" + KSPConstants.SETTLEMENT_TYPE_OPSIYON + "' ");
			}
			if (spin.get("HESAPNO").toString().length() > 0) {
				if (spin.get("HESAPNO").toString().equalsIgnoreCase("AKHATAP")) {

					sqBuilder.append("	AND isd.error_Code_Oid <> '0000')");
				}
				else {
					sqBuilder.append("	AND isd.II_MBR_ACC_NO_UPDATE = ? )");
				}
				if (!spin.get("HESAPNO").toString().equalsIgnoreCase("AKHATAP"))
					spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", spin.get("HESAPNO").toString());
			}
			else {
				sqBuilder.append(")");
			}

			if (spin.get("SETTLEMENT_DATE").toString().length() > 0) {
				sqBuilder.append("	AND itbrck.process_date = TO_DATE(? ,'YYYYMMDD')");
				spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", spin.get("SETTLEMENT_DATE").toString());
			}
			if (spin.get("MBR_ID").toString().length() > 0) {
				sqBuilder.append("	AND m.mbr_id = ?  ");
				spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", spin.get("MBR_ID").toString());
			}
			if (spin.get("ISIN").toString().length() > 0) {
				sqBuilder.append("	AND ISIN = ? ");
				spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", spin.get("ISIN").toString());
			}
			if (spin.get("ALACAKBORC").toString().length() > 0) {
				if (spin.get("ALACAKBORC").toString().equals("B")) {

					if (takasTipi.equals(KSPConstants.SETTLEMENT_TYPE_NET))
						sqBuilder.append(" AND inst_code in( '" + KSPConstants.TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI + "','"
								+ KSPConstants.MAHSUP_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI + "')");
					else if (takasTipi.equals(KSPConstants.SETTLEMENT_TYPE_BRUT))
						sqBuilder.append(" AND inst_code = '" + KSPConstants.BRUT_TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI + "' ");
					else if (takasTipi.equals(KSPConstants.SETTLEMENT_TYPE_REPO))
						sqBuilder.append(" AND inst_code in( '" + KSPConstants.REPO_TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI + "','"
								+ KSPConstants.MAHSUP_BORC_KAPAMA_TALIMATI + "')");
					else if (takasTipi.equals(KSPConstants.SETTLEMENT_TYPE_MKTR))
						sqBuilder.append(" AND inst_code = '" + KSPConstants.MKTR_TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI + "' ");
					else if (takasTipi.equals(KSPConstants.SETTLEMENT_TYPE_SKP))
						sqBuilder.append(" AND inst_code = '" + KSPConstants.SKP_TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI + "' ");
					else if (takasTipi.equals(KSPConstants.SETTLEMENT_TYPE_SKO))
						sqBuilder.append(" AND inst_code = '" + KSPConstants.SKO_TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI + "' ");
					else
						sqBuilder.append(" AND inst_code in ('" + KSPConstants.BRUT_TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI + "','" + KSPConstants.MKTR_TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI + "','" 
								+ KSPConstants.SKP_TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI + "','" + KSPConstants.SKO_TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI + "','"
								+ KSPConstants.REPO_TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI + "','" + KSPConstants.MAHSUP_BORC_KAPAMA_TALIMATI + "','" + KSPConstants.TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI + "','"
								+ KSPConstants.MAHSUP_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI + "') ");
				}
				else if (spin.get("ALACAKBORC").toString().equals("A")) {

					if (takasTipi.equals(KSPConstants.SETTLEMENT_TYPE_NET))
						sqBuilder.append(" AND inst_code in ('" + KSPConstants.YATIRIMCI_ALACAK_AKTARIM_TALIMATI + "','"
								+ KSPConstants.MAHSUP_ALACAK_AKTARIM_TALIMATI + "') ");
					else if (takasTipi.equals(KSPConstants.SETTLEMENT_TYPE_BRUT))
						sqBuilder.append(" AND inst_code = '" + KSPConstants.BRUT_YATIRIMCI_ALACAK_AKTARIM_TALIMATI + "' ");
					else if (takasTipi.equals(KSPConstants.SETTLEMENT_TYPE_REPO))
						sqBuilder.append(" AND inst_code in ('" + KSPConstants.REPO_YATIRIMCI_ALACAK_AKTARIM_TALIMATI + "','"
								+ KSPConstants.MAHSUP_AKTARIM_TALIMATI + "') ");
					else if (takasTipi.equals(KSPConstants.SETTLEMENT_TYPE_MKTR))
						sqBuilder.append(" AND inst_code = '" + KSPConstants.MKTR_YATIRIMCI_ALACAK_AKTARIM_TALIMATI + "' ");
					else if (takasTipi.equals(KSPConstants.SETTLEMENT_TYPE_SKP))
						sqBuilder.append(" AND inst_code = '" + KSPConstants.SKP_YATIRIMCI_ALACAK_AKTARIM_TALIMATI + "' ");
					else if (takasTipi.equals(KSPConstants.SETTLEMENT_TYPE_SKO))
						sqBuilder.append(" AND inst_code = '" + KSPConstants.SKO_YATIRIMCI_ALACAK_AKTARIM_TALIMATI + "' ");
					else
						sqBuilder.append(" AND inst_code in ('" + KSPConstants.YATIRIMCI_ALACAK_AKTARIM_TALIMATI + "','" + KSPConstants.MKTR_YATIRIMCI_ALACAK_AKTARIM_TALIMATI + "','" 
								+ KSPConstants.SKP_YATIRIMCI_ALACAK_AKTARIM_TALIMATI + "','" + KSPConstants.SKO_YATIRIMCI_ALACAK_AKTARIM_TALIMATI + "','"
								+ KSPConstants.MAHSUP_AKTARIM_TALIMATI + "','" + KSPConstants.MAHSUP_ALACAK_AKTARIM_TALIMATI + "','"
								+ KSPConstants.REPO_YATIRIMCI_ALACAK_AKTARIM_TALIMATI + "','"
								+ KSPConstants.BRUT_YATIRIMCI_ALACAK_AKTARIM_TALIMATI + "') ");
				}
			}
		}
		sqBuilder.append(" ) group by TAKAS_TARIHI, UYE, ISIN,EKTANIM, DC_FLAG,II_MBR_ACC_NO, TAKAS_TIPI, BP_FLAG");
		if (spin.get("HEPSIMI").toBoolean())
			sqBuilder.append(" HAVING SUM(KALAN) > 0 ");
		sqBuilder.append(" ORDER BY TAKAS_TARIHI,UYE,ISIN ASC");

		spSql.put("SQL_STR", sqBuilder.toString());
		return spSql;

	}

	public SP generateSQLStringTE(SP spin) throws CSException, KSPException {
		StringBuilder sqBuilder = new StringBuilder();

		String sqlHint1 = CacheUtil.getGeneralParamByKeyCode("RP147_1_HINT1", "").getKeyValue();
		String sqlHint2 = CacheUtil.getGeneralParamByKeyCode("RP147_1_HINT2", "").getKeyValue();

		if (!("".equals(spin.get("HESAPNO").toString())))
			if (("".equals(spin.get("MBR_ID").toString())))
				ExceptionHandler.throwCSException("Hesap numarası ile sorgularda üye bilgisi girilmelidir.");

		SP spSql = new SP();

		String takasTipi = spin.get("TAKAS_TIPI").toString().length() > 0 ? spin.get("TAKAS_TIPI").toString() : "";
		String debitCredit = spin.existsAndNotBlank("TEMERRUT") ? spin.getAsString("TEMERRUT") : "T";

		sqBuilder.append(" /*RP147_1*/ SELECT TO_CHAR(TAKAS_TARIHI,'DD/MM/YYYY') TAKAS_TARIHI, UYE, II_MBR_ACC_NO HESAPNO, "
				+ " TAKAS_TIPI, ISIN,EKTANIM,"
				+ " GUNBASI, SUM(KALAN) KALAN , DC_FLAG BORC_ALACAK, '' ALT_HESAP "
				+ " FROM"
				+ " 	( ");

		if (!takasTipi.equals(KSPConstants.SETTLEMENT_TYPE_REPO)) {
			sqBuilder.append(" SELECT " + sqlHint1 + " trunc(itbrck.vl_end_date) TAKAS_TARIHI, ");

			sqBuilder.append(" ITBRCK.to_csd_acc_id_oid hesap,");
			sqBuilder.append(" m.mbr_id UYE, ");

			sqBuilder.append(" decode(ictbrck.INST_CODE," +
			        "'" + KSPConstants.AK_TEMHES_TEMERRUT_ALACAGI + "'," +
			        "decode(account_class.acc_class, '" + KSPConstants.REPO_AK_TAKAS_HAVUZ_HESABI + "','" + KSPConstants.SETTLEMENT_TYPE_REPO + "','" + KSPConstants.SETTLEMENT_TYPE_NET + "')," +
			        "'" + KSPConstants.AK_TEMHES_BRUT_TEMERRUT_ALACAGI + "','" + KSPConstants.SETTLEMENT_TYPE_BRUT + "'," +
			        "'" + KSPConstants.AK_TAKASBANK_TEMERRUT_HESABI_TAKASBANK_TEMERRUT_HAVUZU_ANLIK + "','" + KSPConstants.SETTLEMENT_TYPE_NET + "'," +
			        "'" + KSPConstants.AK_TAKASBANK_NCCP_TEMERRUT_HESABI_TAKASBANK_TEMERRUT_HAVUZU_ANLIK + "','" + KSPConstants.SETTLEMENT_TYPE_NET + "'," +
			        "'" + KSPConstants.TBFOB_TALIMATI + "','" + KSPConstants.SETTLEMENT_TYPE_NET + "'," +
			        "'" + KSPConstants.AK_TAKASBANK_TEMERRUT_HESABI_TAKASBANK_BRUT_TEMERRUT_HAVUZU_ANLIK + "','" + KSPConstants.SETTLEMENT_TYPE_BRUT + "'," +
			        "'" + KSPConstants.AK_TAKASBANK_TEMERRUT_HESABI_TAKASBANK_TEMERRUT_REPO_HAVUZU_ANLIK + "','" + KSPConstants.SETTLEMENT_TYPE_REPO +
			        "') TAKAS_TIPI, ");

			sqBuilder.append(" isin ISIN, sad.ADD_DEF_CODE EKTANIM, '" + KSPConstants.HESAP_AKTEMHES + "' ii_mbr_acc_no, ");
			sqBuilder.append(" iisecd.first_amount GunBasi, ");
			sqBuilder.append(" itbrck.remainder Kalan, ");

			sqBuilder.append(" decode(ictbrck.INST_CODE," +
			        "'" + KSPConstants.AK_TEMHES_TEMERRUT_ALACAGI + "','" + TradeConstants.CREDIT + "'," +
			        "'" + KSPConstants.AK_TEMHES_BRUT_TEMERRUT_ALACAGI + "','" + TradeConstants.CREDIT + "'," +
			        "'" + KSPConstants.AK_TAKASBANK_TEMERRUT_HESABI_TAKASBANK_TEMERRUT_HAVUZU_ANLIK + "','" + TradeConstants.DEBIT + "'," +
			        "'" + KSPConstants.AK_TAKASBANK_NCCP_TEMERRUT_HESABI_TAKASBANK_TEMERRUT_HAVUZU_ANLIK + "','" + TradeConstants.DEBIT + "'," +
			        "'" + KSPConstants.TBFOB_TALIMATI + "','" + TradeConstants.DEBIT + "'," +
			        "'" + KSPConstants.AK_TAKASBANK_TEMERRUT_HESABI_TAKASBANK_BRUT_TEMERRUT_HAVUZU_ANLIK + "','" + TradeConstants.DEBIT + "'," +
			        "'" + KSPConstants.AK_TAKASBANK_TEMERRUT_HESABI_TAKASBANK_TEMERRUT_REPO_HAVUZU_ANLIK + "','" + TradeConstants.DEBIT + "') DC_FLAG ");

			sqBuilder.append("  FROM instructions itbrck, inst_Codes ictbrck, members m, isins_mics im, isins, ACCS_IN_MBRS aim, II_SEC_DEFAULTS iisecd, sec_additional_defs sad, ");
			sqBuilder.append("       accounts acc, account_classes account_class ");
			sqBuilder.append(" WHERE itbrck.record_status='A' ");
			sqBuilder.append("   AND itbrck.INST_CODE_OID = ictbrck.objid ");
			sqBuilder.append("   AND itbrck.ISIN_MIC_OID =  im.objid ");
			sqBuilder.append("   AND im.ISIN_OID = isins.objid ");
			sqBuilder.append("   AND itbrck.ADD_DEF_CODE_OID = sad.objid ");
			sqBuilder.append("   AND itbrck.objid = iisecd.INST_ID_OID");
			sqBuilder.append("   AND itbrck.INST_STAT in ('AN','BB','BH','BK','GI','GO', 'SB', 'ST', 'TB', 'OK') ");

			if (spin.get("SETTLEMENT_DATE").toString().length() > 0) {
				sqBuilder.append(" AND itbrck.vl_end_date  = TO_DATE(?,'YYYYMMDD')");
				spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", spin.get("SETTLEMENT_DATE").toString());
			}

			if (takasTipi.equals(KSPConstants.SETTLEMENT_TYPE_NET)) {
				sqBuilder.append(" AND (((ictbrck.INST_CODE in ('" + KSPConstants.AK_TEMHES_TEMERRUT_ALACAGI + "'" + ") ) )");
				sqBuilder.append(" OR (    0 < (SELECT COUNT (*) ");
				sqBuilder.append(" FROM instructions i2, inst_codes ic2 ");
				sqBuilder.append(" WHERE     I2.INST_CODE_OID = IC2.OBJID ");
				sqBuilder.append(" AND i2.vl_end_date = TO_DATE (?, 'YYYYMMDD') ");
				spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", spin.get("SETTLEMENT_DATE").toString());
				sqBuilder.append(" AND i2.INST_STAT IN ('AN','BB','BH','BK','GI','GO','SB','ST','TB','OK','IK','IT') ");
				sqBuilder.append(" AND I2.RECORD_STATUS = 'A' ");
				sqBuilder.append(" AND IC2.RECORD_STATUS = 'A' ");
				sqBuilder.append(" AND itbrck.ISIN_MIC_OID = i2.ISIN_MIC_OID ");
				sqBuilder.append(" AND ITBRCK.from_mbr_id_oid= i2.from_mbr_id_oid ");
				sqBuilder.append(" AND ic2.INST_CODE IN (");
				sqBuilder.append(" 						 '" + KSPConstants.AK_TAKASBANK_TEMERRUT_HESABI_TAKASBANK_TEMERRUT_HAVUZU_ANLIK + "',");
				sqBuilder.append(" 						 '" + KSPConstants.AK_TAKASBANK_NCCP_TEMERRUT_HESABI_TAKASBANK_TEMERRUT_HAVUZU_ANLIK + "'");
				sqBuilder.append(" 						 )");
				sqBuilder.append(" AND ROWNUM = 1) ");
				sqBuilder.append(" AND ictbrck.INST_CODE IN (");
				sqBuilder.append(" 							 '" + KSPConstants.AK_TAKASBANK_TEMERRUT_HESABI_TAKASBANK_TEMERRUT_HAVUZU_ANLIK + "',");
				sqBuilder.append(" 							 '" + KSPConstants.AK_TAKASBANK_NCCP_TEMERRUT_HESABI_TAKASBANK_TEMERRUT_HAVUZU_ANLIK + "',");
				sqBuilder.append(" 							 '" + KSPConstants.TBFOB_TALIMATI + "'");
				sqBuilder.append(" 							)))");
			}
			else if (takasTipi.equals(KSPConstants.SETTLEMENT_TYPE_BRUT)) {
				sqBuilder.append(" AND ((ictbrck.INST_CODE in ('" + KSPConstants.AK_TEMHES_BRUT_TEMERRUT_ALACAGI + "', "
				        + "'" + KSPConstants.AK_TAKASBANK_TEMERRUT_HESABI_TAKASBANK_BRUT_TEMERRUT_HAVUZU_ANLIK + "') )) ");
			}
			else {
				sqBuilder.append(" AND (((ictbrck.INST_CODE in ('" + KSPConstants.AK_TEMHES_TEMERRUT_ALACAGI + "', '"
						+ KSPConstants.AK_TEMHES_BRUT_TEMERRUT_ALACAGI + "','"
				        + KSPConstants.AK_TAKASBANK_TEMERRUT_HESABI_TAKASBANK_TEMERRUT_REPO_HAVUZU_ANLIK + "','"
						+ KSPConstants.AK_TAKASBANK_TEMERRUT_HESABI_TAKASBANK_BRUT_TEMERRUT_HAVUZU_ANLIK + "') ) )");

				sqBuilder.append(" OR (    0 < (SELECT COUNT (*) ");
				sqBuilder.append(" FROM instructions i2, inst_codes ic2 ");
				sqBuilder.append(" WHERE     I2.INST_CODE_OID = IC2.OBJID ");
				sqBuilder.append(" AND i2.vl_end_date = TO_DATE (?, 'YYYYMMDD') ");
				spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", spin.get("SETTLEMENT_DATE").toString());
				sqBuilder.append(" AND i2.INST_STAT IN ('AN','BB','BH','BK','GI','GO','SB','ST','TB','OK','IK','IT') ");
				sqBuilder.append(" AND I2.RECORD_STATUS = 'A' ");
				sqBuilder.append(" AND IC2.RECORD_STATUS = 'A' ");
				sqBuilder.append(" AND itbrck.ISIN_MIC_OID = i2.ISIN_MIC_OID ");
				sqBuilder.append(" AND ITBRCK.from_mbr_id_oid= i2.from_mbr_id_oid ");
				sqBuilder.append(" AND ic2.INST_CODE IN (");
				sqBuilder.append(" 						 '" + KSPConstants.AK_TAKASBANK_TEMERRUT_HESABI_TAKASBANK_TEMERRUT_HAVUZU_ANLIK + "',");
				sqBuilder.append(" 						 '" + KSPConstants.AK_TAKASBANK_NCCP_TEMERRUT_HESABI_TAKASBANK_TEMERRUT_HAVUZU_ANLIK + "'");
				sqBuilder.append(" 						 )");
				sqBuilder.append(" AND ROWNUM = 1) ");
				sqBuilder.append(" AND ictbrck.INST_CODE IN (");
				sqBuilder.append(" 							 '" + KSPConstants.AK_TAKASBANK_TEMERRUT_HESABI_TAKASBANK_TEMERRUT_HAVUZU_ANLIK + "',");
				sqBuilder.append(" 							 '" + KSPConstants.AK_TAKASBANK_NCCP_TEMERRUT_HESABI_TAKASBANK_TEMERRUT_HAVUZU_ANLIK + "',");
				sqBuilder.append(" 							 '" + KSPConstants.TBFOB_TALIMATI + "'");
				sqBuilder.append(" 							)))");
			}

			if (spin.get("ISIN").toString().length() > 0) {
				sqBuilder.append(" AND ISIN =?");
				spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", spin.get("ISIN").toString());
			}
			if (spin.get("MBR_ID").toString().length() > 0) {
				sqBuilder.append(" AND MBR_ID = ? ");
				spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", spin.get("MBR_ID").toString());
			}

			sqBuilder.append(" AND ITBRCK.to_csd_acc_id_oid = aim.csd_acc_id_oid ");
			sqBuilder.append(" AND ITBRCK.to_mbr_id_oid = aim.mbr_id_oid ");
			sqBuilder.append(" AND m.objid = aim.mbr_id_oid ");
			sqBuilder.append(" AND AIM.MBR_ACC_NO = '" + KSPConstants.HESAP_AKTEMHES + "' ");
			sqBuilder.append(" AND acc.objid = AIM.csd_acc_id_oid");
			sqBuilder.append(" AND account_class.OBJID = acc.ACC_CLASS_OID");
			sqBuilder.append(" AND not exists (select 1 from ACCS_IN_MBRS aim where aim.csd_acc_id_oid = ITBRCK.from_csd_acc_id_oid and aim.MBR_ACC_NO = '" + KSPConstants.HESAP_RPTAH + "')");
		}

		if (!takasTipi.equals(KSPConstants.SETTLEMENT_TYPE_REPO))
			sqBuilder.append(" Union ALL");

		sqBuilder.append(" SELECT " + sqlHint2 + " trunc(itbrck.vl_end_date) TAKAS_TARIHI, ");
		sqBuilder.append(" ITBRCK.from_csd_acc_id_oid hesap, ");
		sqBuilder.append(" m.mbr_id UYE, ");

		sqBuilder.append(" decode(ictbrck.INST_CODE," +
		        "'" + KSPConstants.AK_TEMHES_TEMERRUT_ALACAGI + "'," +
		        "decode(account_class.acc_class, '" + KSPConstants.REPO_AK_TAKAS_HAVUZ_HESABI + "','" + KSPConstants.SETTLEMENT_TYPE_REPO + "','" + KSPConstants.SETTLEMENT_TYPE_NET + "')," +
		        "'" + KSPConstants.AK_TEMHES_BRUT_TEMERRUT_ALACAGI + "','" + KSPConstants.SETTLEMENT_TYPE_BRUT + "'," +
		        "'" + KSPConstants.AK_TAKASBANK_TEMERRUT_HESABI_TAKASBANK_TEMERRUT_HAVUZU_ANLIK + "','" + KSPConstants.SETTLEMENT_TYPE_NET + "'," +
		        "'" + KSPConstants.AK_TAKASBANK_NCCP_TEMERRUT_HESABI_TAKASBANK_TEMERRUT_HAVUZU_ANLIK + "','" + KSPConstants.SETTLEMENT_TYPE_NET + "'," +
		        "'" + KSPConstants.TBFOB_TALIMATI + "','" + KSPConstants.SETTLEMENT_TYPE_NET + "'," +
		        "'" + KSPConstants.AK_TAKASBANK_TEMERRUT_HESABI_TAKASBANK_BRUT_TEMERRUT_HAVUZU_ANLIK + "','" + KSPConstants.SETTLEMENT_TYPE_BRUT + "'," +
		        "'" + KSPConstants.AK_TAKASBANK_TEMERRUT_HESABI_TAKASBANK_TEMERRUT_REPO_HAVUZU_ANLIK + "','" + KSPConstants.SETTLEMENT_TYPE_REPO +
		        "') TAKAS_TIPI, ");

		sqBuilder.append(" isin ISIN, sad.ADD_DEF_CODE EKTANIM, '" + KSPConstants.HESAP_AKTEMHES + "' ii_mbr_acc_no, ");
		sqBuilder.append(" iisecd.first_amount GunBasi, ");
		sqBuilder.append(" itbrck.remainder Kalan, ");

		sqBuilder.append(" decode(ictbrck.INST_CODE," +
		        "'" + KSPConstants.AK_TEMHES_TEMERRUT_ALACAGI + "','" + TradeConstants.CREDIT + "'," +
		        "'" + KSPConstants.AK_TEMHES_BRUT_TEMERRUT_ALACAGI + "','" + TradeConstants.CREDIT + "'," +
		        "'" + KSPConstants.AK_TAKASBANK_TEMERRUT_HESABI_TAKASBANK_TEMERRUT_HAVUZU_ANLIK + "','" + TradeConstants.DEBIT + "'," +
		        "'" + KSPConstants.AK_TAKASBANK_NCCP_TEMERRUT_HESABI_TAKASBANK_TEMERRUT_HAVUZU_ANLIK + "','" + TradeConstants.DEBIT + "'," +
		        "'" + KSPConstants.TBFOB_TALIMATI + "','" + TradeConstants.DEBIT + "'," +
		        "'" + KSPConstants.AK_TAKASBANK_TEMERRUT_HESABI_TAKASBANK_BRUT_TEMERRUT_HAVUZU_ANLIK + "','" + TradeConstants.DEBIT + "'," +
		        "'" + KSPConstants.AK_TAKASBANK_TEMERRUT_HESABI_TAKASBANK_TEMERRUT_REPO_HAVUZU_ANLIK + "','" + TradeConstants.DEBIT + "') DC_FLAG ");

		sqBuilder.append("  from instructions itbrck, inst_Codes ictbrck, members m, isins_mics im, isins, ACCS_IN_MBRS aim, II_SEC_DEFAULTS iisecd, sec_additional_defs sad, ");
		sqBuilder.append("      accounts acc, account_classes account_class ");
		sqBuilder.append(" where itbrck.record_status='A' ");
		sqBuilder.append("   AND itbrck.INST_CODE_OID = ictbrck.objid ");
		sqBuilder.append("   AND itbrck.ISIN_MIC_OID =  im.objid ");
		sqBuilder.append("   AND im.ISIN_OID = isins.objid ");
		sqBuilder.append("   AND itbrck.ADD_DEF_CODE_OID = sad.objid ");
		sqBuilder.append("   AND itbrck.objid = iisecd.INST_ID_OID");
		sqBuilder.append(" and itbrck.INST_STAT in ('AN','BB','BH','BK','GI','GO', 'SB', 'ST', 'TB', 'OK') ");
		if (spin.get("SETTLEMENT_DATE").toString().length() > 0) {
			sqBuilder.append(" AND itbrck.vl_end_date  = TO_DATE(?,'YYYYMMDD')");
			spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", spin.get("SETTLEMENT_DATE").toString());
		}

		if (takasTipi.equals(KSPConstants.SETTLEMENT_TYPE_NET)) {
			sqBuilder.append(" AND (((ictbrck.INST_CODE in ('" + KSPConstants.AK_TEMHES_TEMERRUT_ALACAGI + "'" + ") ) )");
			sqBuilder.append(" OR (    0 < (SELECT COUNT (*) ");
			sqBuilder.append(" FROM instructions i2, inst_codes ic2 ");
			sqBuilder.append(" WHERE     I2.INST_CODE_OID = IC2.OBJID ");
			sqBuilder.append(" AND i2.vl_end_date = TO_DATE (?, 'YYYYMMDD') ");
			spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", spin.get("SETTLEMENT_DATE").toString());
			sqBuilder.append(" AND i2.INST_STAT IN ('AN','BB','BH','BK','GI','GO','SB','ST','TB','OK','IK','IT') ");
			sqBuilder.append(" AND I2.RECORD_STATUS = 'A' ");
			sqBuilder.append(" AND IC2.RECORD_STATUS = 'A' ");
			sqBuilder.append(" AND itbrck.ISIN_MIC_OID = i2.ISIN_MIC_OID ");
			sqBuilder.append(" AND ITBRCK.from_mbr_id_oid= i2.from_mbr_id_oid ");
			sqBuilder.append(" AND ic2.INST_CODE IN (");
			sqBuilder.append(" 						 '" + KSPConstants.AK_TAKASBANK_TEMERRUT_HESABI_TAKASBANK_TEMERRUT_HAVUZU_ANLIK + "',");
			sqBuilder.append(" 						 '" + KSPConstants.AK_TAKASBANK_NCCP_TEMERRUT_HESABI_TAKASBANK_TEMERRUT_HAVUZU_ANLIK + "'");
			sqBuilder.append(" 						 )");
			sqBuilder.append(" AND ROWNUM = 1) ");
			sqBuilder.append(" AND ictbrck.INST_CODE IN (");
			sqBuilder.append(" 							 '" + KSPConstants.AK_TAKASBANK_TEMERRUT_HESABI_TAKASBANK_TEMERRUT_HAVUZU_ANLIK + "',");
			sqBuilder.append(" 							 '" + KSPConstants.AK_TAKASBANK_NCCP_TEMERRUT_HESABI_TAKASBANK_TEMERRUT_HAVUZU_ANLIK + "',");
			sqBuilder.append(" 							 '" + KSPConstants.TBFOB_TALIMATI + "'");
			sqBuilder.append(" 							)))");

		}
		else if (takasTipi.equals(KSPConstants.SETTLEMENT_TYPE_BRUT)) {
			sqBuilder.append(" AND ((ictbrck.INST_CODE in ('" + KSPConstants.AK_TEMHES_BRUT_TEMERRUT_ALACAGI + "', "
			        + "'" + KSPConstants.AK_TAKASBANK_TEMERRUT_HESABI_TAKASBANK_BRUT_TEMERRUT_HAVUZU_ANLIK + "') )) ");
		}
		else if (takasTipi.equals(KSPConstants.SETTLEMENT_TYPE_REPO)) {
			sqBuilder.append(" AND ((ictbrck.INST_CODE in ('" + KSPConstants.AK_TEMHES_TEMERRUT_ALACAGI + "', "
			        + "'" + KSPConstants.AK_TAKASBANK_TEMERRUT_HESABI_TAKASBANK_TEMERRUT_REPO_HAVUZU_ANLIK + "') )) ");
		}
		else {
			sqBuilder.append(" AND (((ictbrck.INST_CODE in ('" + KSPConstants.AK_TEMHES_TEMERRUT_ALACAGI + "', '"
			        + KSPConstants.AK_TEMHES_BRUT_TEMERRUT_ALACAGI + "','"
			        + KSPConstants.AK_TAKASBANK_TEMERRUT_HESABI_TAKASBANK_TEMERRUT_REPO_HAVUZU_ANLIK + "','"
			        + KSPConstants.AK_TAKASBANK_TEMERRUT_HESABI_TAKASBANK_BRUT_TEMERRUT_HAVUZU_ANLIK + "') ) )");

			sqBuilder.append(" OR (    0 < (SELECT COUNT (*) ");
			sqBuilder.append(" FROM instructions i2, inst_codes ic2 ");
			sqBuilder.append(" WHERE     I2.INST_CODE_OID = IC2.OBJID ");
			sqBuilder.append(" AND i2.vl_end_date = TO_DATE (?, 'YYYYMMDD') ");
			spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", spin.get("SETTLEMENT_DATE").toString());
			sqBuilder.append(" AND i2.INST_STAT IN ('AN','BB','BH','BK','GI','GO','SB','ST','TB','OK','IK','IT') ");
			sqBuilder.append(" AND I2.RECORD_STATUS = 'A' ");
			sqBuilder.append(" AND IC2.RECORD_STATUS = 'A' ");
			sqBuilder.append(" AND itbrck.ISIN_MIC_OID = i2.ISIN_MIC_OID ");
			sqBuilder.append(" AND ITBRCK.from_mbr_id_oid= i2.from_mbr_id_oid ");
			sqBuilder.append(" AND ic2.INST_CODE IN (");
			sqBuilder.append(" 						 '" + KSPConstants.AK_TAKASBANK_TEMERRUT_HESABI_TAKASBANK_TEMERRUT_HAVUZU_ANLIK + "',");
			sqBuilder.append(" 						 '" + KSPConstants.AK_TAKASBANK_NCCP_TEMERRUT_HESABI_TAKASBANK_TEMERRUT_HAVUZU_ANLIK + "'");
			sqBuilder.append(" 						 )");
			sqBuilder.append(" AND ROWNUM = 1) ");
			sqBuilder.append(" AND ictbrck.INST_CODE IN (");
			sqBuilder.append(" 							 '" + KSPConstants.AK_TAKASBANK_TEMERRUT_HESABI_TAKASBANK_TEMERRUT_HAVUZU_ANLIK + "',");
			sqBuilder.append(" 							 '" + KSPConstants.AK_TAKASBANK_NCCP_TEMERRUT_HESABI_TAKASBANK_TEMERRUT_HAVUZU_ANLIK + "',");
			sqBuilder.append(" 							 '" + KSPConstants.TBFOB_TALIMATI + "'");
			sqBuilder.append(" 							)))");
		}

		if (spin.get("ISIN").toString().length() > 0) {
			sqBuilder.append(" AND ISIN =?");
			spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", spin.get("ISIN").toString());
		}
		if (spin.get("MBR_ID").toString().length() > 0) {
			sqBuilder.append(" AND MBR_ID = ? ");
			spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", spin.get("MBR_ID").toString());
		}

		if (StringUtils.isEmpty(takasTipi) || takasTipi.equals(KSPConstants.SETTLEMENT_TYPE_REPO))
			sqBuilder.append(" AND AIM.MBR_ACC_NO IN ('" + KSPConstants.HESAP_AKTEMHES + "', '" + KSPConstants.HESAP_RPTAH + "')");
		else
			sqBuilder.append(" AND AIM.MBR_ACC_NO = '" + KSPConstants.HESAP_AKTEMHES + "'");

		sqBuilder.append(" AND ITBRCK.from_csd_acc_id_oid = aim.csd_acc_id_oid ");
		sqBuilder.append(" AND ITBRCK.from_mbr_id_oid = aim.mbr_id_oid ");
		sqBuilder.append(" AND m.objid = aim.mbr_id_oid ");
		sqBuilder.append(" AND acc.objid = AIM.csd_acc_id_oid");
		sqBuilder.append(" AND account_class.OBJID = acc.ACC_CLASS_OID");

		sqBuilder.append(" ) ");
		
		if (!debitCredit.equals("T")) {
			sqBuilder.append(" WHERE DC_FLAG = ?");
			spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", (debitCredit.equals("C") ? TradeConstants.CREDIT : TradeConstants.DEBIT));
		}
		
		sqBuilder.append(" group by TAKAS_TARIHI, GUNBASI, UYE, ISIN,EKTANIM, DC_FLAG, II_MBR_ACC_NO, TAKAS_TIPI");

		if (spin.get("HEPSIMI").toBoolean())
			sqBuilder.append(" HAVING SUM(KALAN) > 0 ");

		sqBuilder.append(" ORDER BY TAKAS_TARIHI,UYE,ISIN ASC");

		spSql.put("SQL_STR", sqBuilder.toString());

		return spSql;
	}

	@AuroraService(serviceName = AuroraServiceEnum.RP147_1_CONTROL, messagePurpose = AuroraPurposeEnum.PURPOSE_RP147_1_CONTROL)
 public static CSBag control(CSBag inBag) throws CSException {
		Session session = null;
		CSBag outBag = new CSBag();
		try {
			session = HibernateUtil.getSession();

			String hesapNo = inBag.get("HESAPNO").toString();
			String uye = inBag.get("UYE").toString();
			String takasTarihi = inBag.get("TAKASTARIHI").toString();
			outBag.put("HAS_ERROR", "0");

			if ((!("".equalsIgnoreCase(hesapNo))) && (!("AKHATAP".equalsIgnoreCase(hesapNo)))) {

				Query q = session.createQuery(
						"select inv from InvSettlementDc  inv , Member m where inv.iiMbrAccNoUpdate =:hesapNo  and inv.ciMbrIdOid=m.objid and m.mbrId =:mbrId and inv.settlementDate = to_date(:settDate,'yyyyMMdd') ");
				q.setParameter("hesapNo", hesapNo);
				q.setParameter("mbrId", uye);
				q.setParameter("settDate", takasTarihi);
				List<?> list = q.list();

				if (list.isEmpty()) {
					outBag.put("HAS_ERROR", "1");
					outBag.put("ERROR_MSG", "Hesap numarasına ait AS kaydı bilgisi bulunamamıştır.");
				}
				else {

					for (int i = 0; i < list.size(); i++) {
						InvSettlementDc invstdc = (InvSettlementDc) list.get(i);
						String errorCode = ErrorConstants._0000_errorCode;
						if (!errorCode.equals(invstdc.getErrorCode().getErrorCode()) && invstdc.getOpStat().equals("A")) {
							outBag.put("HAS_ERROR", "1");
							outBag.put("ERROR_MSG", "Hesap numarasına ait AS işlemleri AKHATAP hesabı üzerinden takip edilebilir.");
						}
					}

				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwCSException(e);
		}
		finally {

		}
		return outBag;
	}

	@MksService(serviceName = MksServiceEnum.RP147_CREATE_ZIP_REPORT)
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
				resultAS = pstmt.executeQuery();

			}
			if (raporTE) {
				SP TESP = generateSQLStringTE(spIn);
				sqlStr = TESP.existsAndNotEmpty("SQL_STR") ? TESP.getAsString("SQL_STR") : "";
				pstmt2 = JdbcUtil.prepareStatement(conn, TESP);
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
				reportDataBag.put("CORE_DATA", newRow, "HESAPNO", reportDataBag.get("CORE_DATA", row, "HESAPNO"));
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