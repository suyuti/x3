/*
 * Created on 31.Oca.2005
 */
package tr.com.mkk.ksp.unknownshare.presentation.aurora;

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
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.ReportDefinitionModel;

/**
 * @author abaser
 */
@Component(name = MksComponent.UnknownShare)
public class RP279 extends AbstractReport {

	public SP generateSQLString(CSBag inBag) throws CSException, KSPException {

		SP spOut = new SP();
		int index = 0;

		StringBuilder sqlStrBuffer = new StringBuilder(" /*RP279 KUPONSUZ SENET KAYDİLEŞME İZLEME RAPORU*/ ");
		sqlStrBuffer.append("SELECT ");
		sqlStrBuffer.append(" TO_CHAR (DECODE (sde.update_date,NULL, sde.entry_date,sde.update_date),'DD/MM/YYYY') TARIH, ");
		sqlStrBuffer.append(" isrmbr.MBR_ID IHRACCI_UYE, ");
		sqlStrBuffer.append(" mbrs.mbr_id kurum, aim.mbr_acc_no hesap, ");
		sqlStrBuffer.append(" sde.INV_ACC_NO_OID HESAP_SAHIPLERI,  ");
		sqlStrBuffer.append(" isns.isin isin, ");
		sqlStrBuffer.append(" isns.isin_desc isin_aciklama, sad.add_def_code ek_tanim, ");
		sqlStrBuffer.append(" sde.series tertip, sde.series_group seri, sde.nominee_bearer hn, ");
		sqlStrBuffer.append(" sde.divident_couponno temettu, sde.preemptive_couponno yeni_pay_alma, ");
		sqlStrBuffer.append(" sde.kupur kupur, cur.curr_code kupur_doviz_kodu, ");
		sqlStrBuffer.append(" sde.start_serialno bas_seri_no, sde.end_serialno bit_seri_no, ");
		sqlStrBuffer.append(" (sde.end_serialno - sde.start_serialno + 1) kupur_adet,		  ");
		sqlStrBuffer.append(" sde.amount TOPLAM, sde.demat_ref_no refno ");
		sqlStrBuffer.append(" FROM members mbrs, ");
		sqlStrBuffer.append(" members isrmbr, ");
		sqlStrBuffer.append(" sec_dematerial_entries sde, ");
		sqlStrBuffer.append(" SEC_DEMAT_SERIES_ENTRY ent, ");
		sqlStrBuffer.append(" accs_in_mbrs aim, ");
		sqlStrBuffer.append(" mics mcs, ");
		sqlStrBuffer.append(" isins isns, ");
		sqlStrBuffer.append(" sec_additional_defs sad, ");
		sqlStrBuffer.append(" isins_mics im, ");
		sqlStrBuffer.append(" currencies cur ");
		sqlStrBuffer.append(" WHERE sde.record_status = 'A' ");
		sqlStrBuffer.append(" AND mbrs.record_status = 'A' ");
		sqlStrBuffer.append(" AND aim.record_status(+) = 'A' ");
		sqlStrBuffer.append(" AND mcs.record_status = 'A' ");
		sqlStrBuffer.append(" AND isns.record_status = 'A' ");
		sqlStrBuffer.append(" AND sad.record_status = 'A' ");
		sqlStrBuffer.append(" AND im.record_status = 'A' ");
		sqlStrBuffer.append(" AND cur.record_status = 'A' ");
		sqlStrBuffer.append(" AND ent.RECORD_STATUS='A' ");
		sqlStrBuffer.append(" AND isrmbr.RECORD_STATUS='A' ");
		sqlStrBuffer.append(" AND ent.OP_STAT='A' ");
		sqlStrBuffer.append(" AND ent.ISIN_MIC_OID=sde.ISIN_MIC_OID ");
		sqlStrBuffer.append(" AND ent.SERIES=sde.SERIES ");
		sqlStrBuffer.append(" AND sde.inv_acc_no_oid = aim.csd_acc_id_oid ");
		sqlStrBuffer.append(" AND sde.mbr_id_oid = aim.mbr_id_oid ");
		sqlStrBuffer.append(" AND aim.mbr_id_oid = mbrs.objid ");
		sqlStrBuffer.append(" AND sde.isin_mic_oid = im.objid ");
		sqlStrBuffer.append(" AND im.isin_oid = isns.objid ");
		sqlStrBuffer.append(" AND im.mic_oid = mcs.objid ");
		sqlStrBuffer.append(" AND sde.add_def_code_oid = sad.objid ");
		sqlStrBuffer.append(" AND sde.curr_code_oid = cur.objid ");
		sqlStrBuffer.append(" AND ent.ISSUER_MBR_ID_OID=isrmbr.OBJID ");
		sqlStrBuffer.append(" AND sde.OP_STAT='KO' ");
		sqlStrBuffer.append(" AND sde.UPDATE_DATE >= TO_DATE('20080101','YYYYMMDD') ");

		if (!inBag.get("ISSUER_MBR_ID").toString().equals("")) {
			// Üye
			String MBR_ID = inBag.get("ISSUER_MBR_ID").toString();
			SP mbrSp = new SP();
			mbrSp.put("MEMBER_ID", MBR_ID);
			mbrSp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			mbrSp = ServiceExecuter.executeInNewTx(mbrSp);
			String MBR_ID_OID = mbrSp.getAsString("MBR_OID");

			sqlStrBuffer.append("AND ent.ISSUER_MBR_ID_OID=? ");
			spOut.put("PARAMS", index++, "-1", MBR_ID_OID);
		}

		if (!inBag.get("ISIN").toString().equals("")) {
			sqlStrBuffer.append("AND ISNS.ISIN=? ");
			spOut.put("PARAMS", index++, "-1", inBag.get("ISIN").toString());
		}

		if (!inBag.get("ADD_DEF_CODE").toString().equals("")) {
			sqlStrBuffer.append("AND SAD.ADD_DEF_CODE=? ");
			spOut.put("PARAMS", index++, "-1", inBag.get("ADD_DEF_CODE").toString());
		}

		if (!inBag.get("KUPUR").toString().equals("") && !inBag.get("KUPUR").toString().equals("0.000")) {
			sqlStrBuffer.append("AND SDE.KUPUR=? ");
			spOut.put("PARAMS", index++, "-1", inBag.get("KUPUR").toString());
		}

		if (!inBag.get("SERIES").toString().equals("")) {
			sqlStrBuffer.append("AND SDE.SERIES=? ");
			spOut.put("PARAMS", index++, "-1", inBag.get("SERIES").toString());
		}

		if (!inBag.get("NOMINEE_BEARER").toString().equals("")) {
			sqlStrBuffer.append("AND SDE.NOMINEE_BEARER=? ");
			spOut.put("PARAMS", index++, "-1", inBag.get("NOMINEE_BEARER").toString());
		}

		if (!inBag.get("SERIES_GROUP").toString().equals("")) {
			sqlStrBuffer.append("AND SDE.START_SERIALNO <= ? ");
			spOut.put("PARAMS", index++, "-1", inBag.get("SERIES_GROUP").toString());
		}

		if (!inBag.get("SERIES_GROUP").toString().equals("")) {
			sqlStrBuffer.append("AND SDE.END_SERIALNO >= ? ");
			spOut.put("PARAMS", index++, "-1", inBag.get("SERIES_GROUP").toString());
		}

		if (!inBag.get("CREATION_DATE_START").toString().equals("") && !inBag.get("CREATION_DATE_END").toString().equals("")) {
			sqlStrBuffer.append("AND ((SDE.UPDATE_DATE BETWEEN TO_DATE (?, 'YYYYMMDD')AND TO_DATE (?, 'YYYYMMDD')) ");
			sqlStrBuffer.append("OR      ");
			sqlStrBuffer.append("(SDE.ENTRY_DATE BETWEEN TO_DATE (?, 'YYYYMMDD') AND TO_DATE (?, 'YYYYMMDD')) AND SDE.UPDATE_DATE IS NULL) ");

			spOut.put("PARAMS", index++, "-1", inBag.get("CREATION_DATE_START").toString());
			spOut.put("PARAMS", index++, "-1", inBag.get("CREATION_DATE_END").toString());
			spOut.put("PARAMS", index++, "-1", inBag.get("CREATION_DATE_START").toString());
			spOut.put("PARAMS", index++, "-1", inBag.get("CREATION_DATE_END").toString());

		}

		if (!inBag.get("DEMAT_REF_NO").toString().equals("")) {
			sqlStrBuffer.append("AND TO_CHAR(SDE.DEMAT_REF_NO)=? ");
			spOut.put("PARAMS", index++, "-1", inBag.get("DEMAT_REF_NO").toString());
		}

		sqlStrBuffer.append("GROUP BY  ");
		sqlStrBuffer.append("DECODE (SDE.UPDATE_DATE, NULL, SDE.ENTRY_DATE,SDE.UPDATE_DATE), ");
		sqlStrBuffer.append("isrmbr.mbr_id,  ");
		sqlStrBuffer.append("MBRS.MBR_ID,  ");
		sqlStrBuffer.append("AIM.MBR_ACC_NO,  ");
		sqlStrBuffer.append("sde.INV_ACC_NO_OID,  ");
		sqlStrBuffer.append("ISNS.ISIN, ");
		sqlStrBuffer.append("ISNS.ISIN_DESC,   ");
		sqlStrBuffer.append("SAD.ADD_DEF_CODE, ");
		sqlStrBuffer.append("SDE.SERIES, ");
		sqlStrBuffer.append("SDE.SERIES_GROUP, ");
		sqlStrBuffer.append("SDE.NOMINEE_BEARER, ");
		sqlStrBuffer.append("SDE.PREEMPTIVE_COUPONNO,  ");
		sqlStrBuffer.append("SDE.DIVIDENT_COUPONNO, ");
		sqlStrBuffer.append("SDE.KUPUR, ");
		sqlStrBuffer.append("SDE.START_SERIALNO, ");
		sqlStrBuffer.append("SDE.END_SERIALNO, ");
		sqlStrBuffer.append("(SDE.END_SERIALNO - SDE.START_SERIALNO +1), ");
		sqlStrBuffer.append("SDE.AMOUNT, ");
		sqlStrBuffer.append("SDE.DEMAT_REF_NO, ");
		sqlStrBuffer.append("CUR.CURR_CODE, ");
		sqlStrBuffer.append("SDE.OP_STAT ");

		sqlStrBuffer.append("ORDER BY ");

		sqlStrBuffer.append("DECODE (sde.update_date,NULL, sde.entry_date,sde.update_date), ");
		sqlStrBuffer.append("ISNS.ISIN, ");
		sqlStrBuffer.append("SDE.INV_ACC_NO_OID, ");// hesap_sahipleri
		sqlStrBuffer.append("SAD.ADD_DEF_CODE ");// ek_tanım

		spOut.put("SQL_STR", sqlStrBuffer.toString());

		return spOut;
	}

	public CSBag createReport(SP sqlSP) throws CSException {
		CSBag bagOut = new CSBag();
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet result = null;

		String hesap = "";
		SP spAccMembers = new SP();
		StringBuilder hesapSahipleri = new StringBuilder();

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

				hesap = result.getString("HESAP_SAHIPLERI");
				spAccMembers.clear();
				hesapSahipleri.setLength(0);
				spAccMembers.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_ACC_OID);
				spAccMembers.put("ACC_OID", hesap);
				spAccMembers = ServiceExecuter.executeInNewTx(spAccMembers);
				for (int i = 0; i < spAccMembers.getSize("LIST"); i++) {
					hesapSahipleri.append(spAccMembers.getAsString("LIST", i, "REG_NO") + " ");
					hesapSahipleri.append(spAccMembers.getAsString("LIST", i, "FIRST_NAME") + " ");
					hesapSahipleri.append(spAccMembers.getAsString("LIST", i, "LAST_NAME") + " ");
					hesapSahipleri.append(spAccMembers.getAsString("LIST", i, "TITLE") + " ");
					hesapSahipleri.append(" %");
					hesapSahipleri.append(spAccMembers.getAsString("LIST", i, "PARTNER_PCT"));
					hesapSahipleri.append(", ");
				}
				if (hesapSahipleri.length() != 0)
					bagOut.put("CORE_DATA", row, "HESAP_SAHIPLERI",
							StringUtils.defaultString(hesapSahipleri.substring(0, hesapSahipleri.length() - 2)));

				row++;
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

	@MksService(serviceName = MksServiceEnum.MKK_BP_RP279_CREATE_ZIP_FILES)
	public SP RP279_createZipFiles(SP spIn) throws KSPException, CSException {
		SP bagOut = new SP();
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet result = null;
		String sqlStr = "";

		String hesap = "";
		SP spAccMembers = new SP();
		StringBuilder hesapSahipleri = new StringBuilder();

		try {
			String reportName = spIn.get("REPORT_NAME").toString();
			String dataSource = spIn.get("DATA_SOURCE").toString();
			ReportInfo reportInfo = new ReportDefinitionModel().findByReportName(reportName);
			conn = JdbcUtil.getConnection(dataSource);
			sqlStr = spIn.existsAndNotEmpty("SQL_STR") ? spIn.getAsString("SQL_STR") : "";
			pstmt = JdbcUtil.prepareStatement(conn, spIn);
			if (CacheUtil.getGeneralParamValue(KSPConstants.MAX_ZIP_QUERY_SIZE_ENABLED, "1").equals("1") && !spIn.existsKey("IS_ONLINE")
			        && reportInfo.getReportDefinition().getMaxZipQuerySize() != null) {
				pstmt.setMaxRows(reportInfo.getReportDefinition().getMaxZipQuerySize());
			}
			result = pstmt.executeQuery();
			int row = 0;
			while (result.next()) {
				if (row > reportInfo.getReportDefinition().getMaxScreenRows() + 5) {
					break;
				}

				for (int i = 0; i < reportInfo.getReportFields().size(); i++) {
					ReportField reportField = (ReportField) reportInfo.getReportFields().get(i);
					String fieldValue = null != getFieldValue(result, reportField.getFieldName()) ? getFieldValue(result, reportField.getFieldName()) : "";

					bagOut.put("CORE_DATA", row, reportField.getFieldTitle(), fieldValue);
				}

				hesap = result.getString("HESAP_SAHIPLERI");
				spAccMembers.clear();
				hesapSahipleri.setLength(0);
				spAccMembers.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_ACC_OID);
				spAccMembers.put("ACC_OID", hesap);
				spAccMembers = ServiceExecuter.executeInNewTx(spAccMembers);
				for (int i = 0; i < spAccMembers.getSize("LIST"); i++) {
					hesapSahipleri.append(spAccMembers.getAsString("LIST", i, "REG_NO") + " ");
					hesapSahipleri.append(spAccMembers.getAsString("LIST", i, "FIRST_NAME") + " ");
					hesapSahipleri.append(spAccMembers.getAsString("LIST", i, "LAST_NAME") + " ");
					hesapSahipleri.append(spAccMembers.getAsString("LIST", i, "TITLE") + " ");
					hesapSahipleri.append(" %");
					hesapSahipleri.append(spAccMembers.getAsString("LIST", i, "PARTNER_PCT"));
					hesapSahipleri.append(", ");
				}
				if (hesapSahipleri.length() != 0)
					bagOut.put("CORE_DATA", row, "HESAP_SAHIPLERI",
							StringUtils.defaultString(hesapSahipleri.substring(0, hesapSahipleri.length() - 2)));

				row++;
			}

			bagOut.put("REPORT_COUNT", bagOut.getSize("CORE_DATA"));
			bagOut.put("SQL_STR", sqlStr);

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
}