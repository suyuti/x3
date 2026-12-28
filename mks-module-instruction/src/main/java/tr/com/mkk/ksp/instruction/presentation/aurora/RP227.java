/*
 * Created on 16.Ara.2005
 *
 */
package tr.com.mkk.ksp.instruction.presentation.aurora;

import java.sql.Connection;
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
import tr.com.mkk.ksp.common.report.orm.ReportField;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.ReportDefinitionModel;

/**
 * @author seren
 *
 */
@Component(name = MksComponent.Instruction)
public class RP227 extends AbstractReport {

	public CSBag createReport(SP sqlSP) throws CSException {
		CSBag bagOut = new CSBag();
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet result = null;

		// Bu degiskenler uye sahiplerini ve yuzdelerini bulan servis sadece uye
		// degistiginde cagrilmasini sagliyor
		String oncekiHesap = "";
		String hesap = "";
		SP spAccMembers = new SP();
		String hesapSahipleri = "";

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
					bagOut.put("CORE_DATA", row, reportField.getFieldName(), fieldValue);
				}

				hesap = result.getString("ACC_OID");

				// Sadece uye degistiginde servis cagriliyor, cunku raporda
				// uyeye gore gruplama var
				if (!oncekiHesap.equals(hesap)) {
					hesapSahipleri = "";
					spAccMembers.clear();
					spAccMembers.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_ACC_OID);
					spAccMembers.put("ACC_OID", result.getString("ACC_OID"));
					spAccMembers = ServiceExecuter.executeInNewTx(spAccMembers);
					StringBuilder sb = new StringBuilder();
					for (int i = 0; i < spAccMembers.getSize("LIST"); i++) {
						sb.append(spAccMembers.getAsString("LIST", i, "REG_NO") + " " +
								spAccMembers.getAsString("LIST", i, "FIRST_NAME") + " " +
								spAccMembers.getAsString("LIST", i, "LAST_NAME") + " " +
								spAccMembers.getAsString("LIST", i, "TITLE") + " %" +
								spAccMembers.getAsString("LIST", i, "PARTNER_PCT") + ", ");
					}
					hesapSahipleri = sb.toString();
					if (hesapSahipleri.length() != 0)
						hesapSahipleri = hesapSahipleri.substring(0, hesapSahipleri.length() - 2);
				}

				oncekiHesap = result.getString("ACC_OID");

				bagOut.put("CORE_DATA", row, "HESAP_SAHIPLERI", hesapSahipleri);

				row++;
			}
			bagOut.put("REPORT_COUNT", row);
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

	public SP generateSQLString(CSBag bagIn) throws CSException, KSPException {

		final String FROM_SCREEN = "0";

		String sqlStr = "";
		String sqlStrGroup = "";
		SP spOut = new SP();
		int index = 0;
		boolean isQueryDateToday = true;
		String sqlHintPlListSdrAcc = CacheUtil.getGeneralParamByKeyCode("INSTRUCTION_RP227_PLLIST_SDR_ACC_HINT", "").getKeyValue();
		boolean isZipReport = false;

		if (bagIn.existsBagKey("FROM") && bagIn.get("FROM").toString().equals(FROM_SCREEN))
			isZipReport = false;
		else
			isZipReport = true;

		String BAL_TARIH = "";
		String formattedDate = "";
		BAL_TARIH = bagIn.get("TARIH").toString();
		if (!BAL_TARIH.equalsIgnoreCase(new MKKDateTime(true).toDateString()))
			isQueryDateToday = false;
		formattedDate = BAL_TARIH.substring(6, 8) + "/" + BAL_TARIH.substring(4, 6) + "/" + BAL_TARIH.substring(0, 4);

		String isin = bagIn.get("ISIN").toString();
		String mbr_id = bagIn.get("MBR_ID").toString();
		String registry_no = bagIn.get("REGISTRY_NO").toString();
		String mbr_acc_no = bagIn.get("MBR_ACC_NO").toString();
		String sub_acc_code = bagIn.get("SUB_ACC_CODE").toString();
		String mic = bagIn.get("MIC").toString();

		// IS_LAST='E' VE 'H' OLARAK IKI PARCA UNION ALL YAPILIYOR

		sqlStr = sqlStr + "(SELECT  DISTINCT ";
		sqlStr = sqlStr + "'" + formattedDate + "' BAKIYE_TARIHI, ";
		sqlStr = sqlStr + "MBRS.MBR_ID UYE, ";
		sqlStr = sqlStr + "AIM.MBR_ACC_NO HESAP, ";
		if (isZipReport) {
			sqlStr = sqlStr + "INV.REGISTRY_NO REG_NO, ";
			sqlStr = sqlStr + "(INV.FIRST_NAME || ' ' || INV.LAST_NAME || ' ' || INV.TITLE) YATIRIMCI, ";
			sqlStr = sqlStr + "AID.PARTNER_PCT UYE_YUZDE, ";
		}
		else {
			sqlStr = sqlStr + "'' REG_NO, ";
			sqlStr = sqlStr + "'' YATIRIMCI, ";
			sqlStr = sqlStr + "'' UYE_YUZDE, ";
		}
		sqlStr = sqlStr + "SA.SUB_ACC_CODE ALT_HESAP, ";
		sqlStr = sqlStr + "MCS.MIC MIC, ";
		sqlStr = sqlStr + "ISNS.ISIN ISIN, ";
		sqlStr = sqlStr + "SAD.ADD_DEF_CODE EK_TANIM, ";
		sqlStr = sqlStr + "ROUND(BLNCS.BALANCE, 3) BAKIYE, ";
		sqlStr = sqlStr + "ISNS.ISIN_DESC ISIN_ACIKLAMA, ";
		sqlStr = sqlStr + "'' rehin_gonderilen_uye, '' rehin_gonderilen_hesap, ";
		sqlStr = sqlStr + "AIM.CSD_ACC_ID_OID ACC_OID, ";
		sqlStr = sqlStr + "BLNCS.OBJID ";
		sqlStr = sqlStr + "FROM ";
		sqlStr = sqlStr + "BALANCES BLNCS, ";
		sqlStr = sqlStr + "ACCS_IN_MBRS AIM, ";
		sqlStr = sqlStr + "SUB_ACCOUNTS SA, ";
		sqlStr = sqlStr + "ISINS_MICS IM, ";
		sqlStr = sqlStr + "MICS MCS, ";
		sqlStr = sqlStr + "ISINS ISNS, ";
		sqlStr = sqlStr + "SEC_ADDITIONAL_DEFS SAD, ";
		sqlStr = sqlStr + "MEMBERS MBRS, ";
		sqlStr = sqlStr + "INVESTORS INV, ";
		sqlStr = sqlStr + "ACCOUNT_IDENTITIES AID ";
		sqlStr = sqlStr + "WHERE ";
		sqlStr = sqlStr + "ISNS.RECORD_STATUS='A' ";
		sqlStr = sqlStr + "AND MCS.RECORD_STATUS='A' ";
		sqlStr = sqlStr + "AND SA.RECORD_STATUS='A' ";
		sqlStr = sqlStr + "AND SAD.RECORD_STATUS='A' ";
		sqlStr = sqlStr + "AND AIM.RECORD_STATUS='A' ";
		sqlStr = sqlStr + "AND MBRS.RECORD_STATUS='A' ";
		sqlStr = sqlStr + "AND INV.RECORD_STATUS='A' ";
		sqlStr = sqlStr + "AND AID.RECORD_STATUS='A' ";
		sqlStr = sqlStr + "AND BLNCS.ISIN_MIC_OID=IM.OBJID ";
		sqlStr = sqlStr + "AND BLNCS.SUB_ACC_CODE_OID=SA.OBJID ";
		sqlStr = sqlStr + "AND BLNCS.ADD_DEF_CODE_OID=SAD.OBJID ";
		sqlStr = sqlStr + "AND IM.ISIN_OID=ISNS.OBJID ";
		sqlStr = sqlStr + "AND IM.MIC_OID=MCS.OBJID ";
		sqlStr = sqlStr + "AND AIM.MBR_ID_OID=MBRS.OBJID ";
		sqlStr = sqlStr + "AND BLNCS.IS_LAST='E' ";
		sqlStr = sqlStr + "AND SA.SUB_ACC_CODE NOT IN ('RHNA','GKRL') ";
		sqlStr = sqlStr + "AND BLNCS.MBR_ID_OID = MBRS.OBJID ";
		sqlStr = sqlStr + "AND BLNCS.CSD_ACC_ID_OID=AIM.CSD_ACC_ID_OID ";
		sqlStr = sqlStr + "AND BLNCS.BALANCE !=0 ";
		sqlStr = sqlStr + "AND INV.OBJID = AID.REGISTRY_NO_OID ";
		sqlStr = sqlStr + "AND AIM.CSD_ACC_ID_OID = AID.CSD_ACC_ID_OID ";
		// SicilNo
		if (!registry_no.equals("")) {
			sqlStr = sqlStr + "AND AIM.CSD_ACC_ID_OID IN " +
					"( " +
					" SELECT DISTINCT AI.CSD_ACC_ID_OID FROM ACCOUNT_IDENTITIES AI,INVESTORS INV  " +
					"WHERE AI.RECORD_STATUS = 'A' AND AI.REGISTRY_NO_OID=INV.OBJID AND INV.RECORD_STATUS='A' ";
			sqlStr = sqlStr + "AND INV.REGISTRY_NO=? ) ";
			spOut.put("PARAMS", index++, "-1", registry_no);
		}

		// ÜYE
		if (!mbr_id.equals("")) {
			sqlStr = sqlStr + "AND MBRS.MBR_ID=? ";
			spOut.put("PARAMS", index++, "-1", mbr_id);
		}

		// ISIN
		if (!isin.equals("")) {
			sqlStr = sqlStr + "AND ISNS.ISIN=? ";
			spOut.put("PARAMS", index++, "-1", isin);
		}

		// HesapNo
		if (!mbr_acc_no.equals("")) {
			sqlStr = sqlStr + "AND AIM.MBR_ACC_NO = ? ";
			spOut.put("PARAMS", index++, "-1", mbr_acc_no);
		}

		// alt hesap
		if (!sub_acc_code.equals("")) {
			sqlStr = sqlStr + "AND SA.SUB_ACC_CODE=? ";
			spOut.put("PARAMS", index++, "-1", sub_acc_code);
		}

		// MIC
		if (!mic.equals("")) {
			sqlStr = sqlStr + "AND MCS.MIC=? ";
			spOut.put("PARAMS", index++, "-1", mic);
		}

		sqlStr += ") ";

		// IS_LAST='E'
		if (isQueryDateToday) {
			sqlStr += "UNION ALL ";
			sqlStr += "( ";

			sqlStr += "SELECT ";
			sqlStr += sqlHintPlListSdrAcc;
			sqlStr += " DISTINCT ";
			sqlStr += "'" + formattedDate + "' BAKIYE_TARIHI, ";
			sqlStr += "SDRMBRS.MBR_ID UYE,SDRAIM.MBR_ACC_NO HESAP, ";
			if (isZipReport) {
				sqlStr = sqlStr + "INV.REGISTRY_NO REG_NO, ";
				sqlStr = sqlStr + "(INV.FIRST_NAME || ' ' || INV.LAST_NAME || ' ' || INV.TITLE) YATIRIMCI, ";
				sqlStr = sqlStr + "AID.PARTNER_PCT UYE_YUZDE, ";
			}
			else {
				sqlStr = sqlStr + "'' REG_NO, ";
				sqlStr = sqlStr + "'' YATIRIMCI, ";
				sqlStr = sqlStr + "'' UYE_YUZDE, ";
			}
			sqlStr += "'' ALT_HESAP, ";
			sqlStr += "MCS.MIC MIC,ISNS.ISIN ISIN,SAD.ADD_DEF_CODE EK_TANIM,ROUND (PLB.PL_BALANCE, 3) bakiye, ";
			sqlStr += "isns.isin_desc isin_aciklama,RCVMBRS.MBR_ID REHIN_GONDERILEN_UYE,RCVAIM.MBR_ACC_NO REHIN_GONDERILEN_HESAP, ";
			sqlStr += "sdraim.csd_acc_id_oid acc_oid, ";
			sqlStr += "PLB.OBJID ";
			sqlStr += "FROM PL_LIST PL, ";
			sqlStr += "PL_BALANCE PLB,MEMBERS SDRMBRS, ";
			sqlStr += "ACCS_IN_MBRS SDRAIM, ";
			sqlStr += "MEMBERS RCVMBRS, ";
			sqlStr += "ACCS_IN_MBRS RCVAIM, ";
			sqlStr += "SUB_ACCOUNTS SA, ";
			sqlStr += "MICS MCS, ";
			sqlStr += "ISINS ISNS, ";
			sqlStr += "SEC_ADDITIONAL_DEFS SAD, ";
			sqlStr += "ISINS_MICS IM";
			if (isZipReport) {
				sqlStr += ", INVESTORS INV, ";
				sqlStr += "ACCOUNT_IDENTITIES AID";
			}
			sqlStr += " WHERE PL.RECORD_STATUS='A' ";
			sqlStr += "AND PLB.RECORD_STATUS='A' ";
			sqlStr += "AND SDRMBRS.RECORD_STATUS='A' ";
			sqlStr += "AND SDRAIM.RECORD_STATUS='A' ";
			sqlStr += "AND RCVMBRS.RECORD_STATUS='A' ";
			sqlStr += "AND RCVAIM.RECORD_STATUS='A' ";
			sqlStr += "AND SA.RECORD_STATUS='A' ";
			sqlStr += "AND MCS.RECORD_STATUS='A' ";
			sqlStr += "AND ISNS.RECORD_STATUS='A' ";
			sqlStr += "AND SAD.RECORD_STATUS='A' ";
			sqlStr += "AND IM.RECORD_STATUS='A' ";
			if (isZipReport) {
				sqlStr += "AND INV.RECORD_STATUS='A' ";
				sqlStr += "AND AID.RECORD_STATUS='A' ";
			}
			sqlStr += "AND PL.OBJID = PLB.PL_OID ";
			sqlStr += "AND PL.SDR_MBR_ID_OID=SDRMBRS.OBJID ";
			sqlStr += "AND PL.RCV_MBR_ID_OID=RCVMBRS.OBJID ";
			sqlStr += "AND PL.RCV_ACC_ID_OID=RCVAIM.CSD_ACC_ID_OID ";
			sqlStr += "AND PL.RCV_SUBACC_NO_OID=SA.OBJID ";
			sqlStr += "AND PLB.ISIN_MIC_OID=IM.OBJID ";
			sqlStr += "AND IM.MIC_OID=MCS.OBJID ";
			sqlStr += "AND IM.ISIN_OID=ISNS.OBJID ";
			sqlStr += "AND PLB.ADD_DEF_CODE_OID=SAD.OBJID ";
			sqlStr += "AND PL.SDR_ACC_ID_OID=SDRAIM.CSD_ACC_ID_OID ";
			sqlStr += "AND SA.SUB_ACC_CODE ='RHNA' ";
			sqlStr += "AND PLB.PL_BALANCE!=0 ";
			if (isZipReport) {
				sqlStr += "AND AID.CSD_ACC_ID_OID = PL.SDR_ACC_ID_OID ";
				sqlStr += "AND INV.OBJID = AID.REGISTRY_NO_OID ";
			}

			// SicilNo
			if (!registry_no.equals("")) {
				sqlStr = sqlStr + "AND SDRAIM.CSD_ACC_ID_OID IN " +
						"( " +
						" SELECT DISTINCT AI.CSD_ACC_ID_OID FROM ACCOUNT_IDENTITIES AI,INVESTORS INV  " +
						"WHERE AI.RECORD_STATUS = 'A' AND AI.REGISTRY_NO_OID=INV.OBJID AND INV.RECORD_STATUS='A' ";
				sqlStr = sqlStr + "AND INV.REGISTRY_NO=? ) ";
				spOut.put("PARAMS", index++, "-1", registry_no);
			}

			// ÜYE
			if (!mbr_id.equals("")) {
				sqlStr = sqlStr + "AND SDRMBRS.MBR_ID=? ";
				spOut.put("PARAMS", index++, "-1", mbr_id);
			}

			// ISIN
			if (!isin.equals("")) {
				sqlStr = sqlStr + "AND ISNS.ISIN=? ";
				spOut.put("PARAMS", index++, "-1", isin);
			}

			// HesapNo
			if (!mbr_acc_no.equals("")) {
				sqlStr = sqlStr + "AND SDRAIM.MBR_ACC_NO = ? ";
				spOut.put("PARAMS", index++, "-1", mbr_acc_no);
			}

			// alt hesap
			if (!sub_acc_code.equals("")) {
				sqlStr = sqlStr + "AND SA.SUB_ACC_CODE=? ";
				spOut.put("PARAMS", index++, "-1", "ALT_HESAP");
			}

			// MIC
			if (!mic.equals("")) {
				sqlStr = sqlStr + "AND MCS.MIC=? ";
				spOut.put("PARAMS", index++, "-1", mic);
			}

			sqlStr += ") ";

			sqlStr = sqlStr + "ORDER BY ";
			sqlStr = sqlStr + "UYE, ";
			sqlStr = sqlStr + "HESAP, ";
			sqlStr = sqlStr + "ISIN, ";
			sqlStr = sqlStr + "MIC, ";
			sqlStr = sqlStr + "EK_TANIM, ";
			sqlStr = sqlStr + "ALT_HESAP ";
			if (isZipReport)
				sqlStr = sqlStr + ", REG_NO ";

		}

		sqlStrGroup = "/* RP227 */ ";
		sqlStrGroup += "SELECT DISTINCT bakiye_tarihi,uye,hesap,reg_no,yatirimci,uye_yuzde,alt_hesap,mic,isin,ek_tanim,";
		if (isZipReport)
			sqlStrGroup += "ROUND ((SUM (bakiye) * uye_yuzde / 100), 3) bakiye,";
		else
			sqlStrGroup += "sum(bakiye) bakiye,";

		sqlStrGroup += "isin_aciklama,rehin_gonderilen_uye,rehin_gonderilen_hesap,acc_oid ";
		sqlStrGroup += "FROM ";
		sqlStrGroup += "(  ";
		sqlStrGroup += sqlStr;
		sqlStrGroup += ") ";
		sqlStrGroup += "group by bakiye_tarihi,uye,hesap,isin,reg_no,yatirimci,uye_yuzde,alt_hesap,mic, ";
		sqlStrGroup += "ek_tanim,isin_aciklama,rehin_gonderilen_uye,rehin_gonderilen_hesap,acc_oid ";

		spOut.put("SQL_STR", sqlStrGroup);
		return spOut;
	}

	public SP generateDWSQLString(CSBag bagIn) throws Exception {

		final String FROM_SCREEN = "0";
		SP spOut = new SP();
		int index = 0;

		boolean isZipReport = false;
		if (bagIn.existsBagKey("FROM") && bagIn.get("FROM").toString().equals(FROM_SCREEN))
			isZipReport = false;
		else
			isZipReport = true;

		String isin = bagIn.get("ISIN").toString();
		String mbr_id = bagIn.get("MBR_ID").toString();
		String registry_no = bagIn.get("REGISTRY_NO").toString();
		String mbr_acc_no = bagIn.get("MBR_ACC_NO").toString();
		String sub_acc_code = bagIn.get("SUB_ACC_CODE").toString();
		String mic = bagIn.get("MIC").toString();
		String date = bagIn.get("TARIH").toString();

		StringBuilder sb = new StringBuilder();
		sb.append("SELECT TO_CHAR (TO_DATE (date_oid, 'YYYYMMDD'), 'DD/MM/YYYY') bakiye_tarihi, sdr_mbr_id uye, ")
				.append("sdr_mbr_acc_no hesap, ")
				.append(isZipReport ? "sdr_registry_no reg_no, sdr_ad_soyad_unvan yatirimci, sdr_acc_partner_pct uye_yuzde, "
						: "'' reg_no, '' yatirimci, '' uye_yuzde, ")
				.append("DECODE(PL_RCV_ACC_OID,'X',SDR_SUB_ACC_CODE) alt_hesap, mic mic, isin isin, add_def_code ek_tanim, ")
				.append("ROUND (balance_jall, 3) bakiye, isin_desc isin_aciklama, ")
				.append("DECODE(PL_RCV_MBR_ID,'X','',PL_RCV_MBR_ID) rehin_gonderilen_uye, DECODE(PL_RCV_MBR_ACC_NO,'X','',PL_RCV_MBR_ACC_NO) rehin_gonderilen_hesap, ")
				.append("sdr_acc_oid acc_oid ")
				.append("FROM vera.vw_mulkiyet_gonderen_alan v ")
				.append("WHERE v.date_oid = ? ");

		spOut.put("PARAMS", index++, "-1", date);

		if (!"".equals(mbr_id)) {
			sb.append("AND v.sdr_mbr_id = ? ");
			spOut.put("PARAMS", index++, "-1", mbr_id);
		}
		if (!"".equals(mbr_acc_no)) {
			sb.append("AND v.sdr_mbr_acc_no = ? ");
			spOut.put("PARAMS", index++, "-1", mbr_acc_no);
		}
		if (!"".equals(mic)) {
			sb.append("AND v.mic = ? ");
			spOut.put("PARAMS", index++, "-1", mic);
		}
		if (!"".equals(isin)) {
			sb.append("AND v.isin = ? ");
			spOut.put("PARAMS", index++, "-1", isin);
		}
		if (!"".equals(sub_acc_code)) {
			sb.append("AND v.sdr_sub_acc_code = ? ");
			spOut.put("PARAMS", index++, "-1", sub_acc_code);
		}
		if (!"".equals(registry_no)) {
			sb.append("AND v.sdr_registry_no = ? ");
			spOut.put("PARAMS", index++, "-1", registry_no);
		}

		sb.append("ORDER BY UYE, HESAP,ISIN,MIC,EK_TANIM,ALT_HESAP ");
		if (isZipReport)
			sb.append(", REG_NO ");

		String sqlStrGroup = "/* RP227 (VERA) */ ";
		sqlStrGroup += "SELECT DISTINCT bakiye_tarihi,uye,hesap,reg_no,yatirimci,uye_yuzde,alt_hesap,mic,isin,ek_tanim,sum(bakiye) bakiye, ";
		sqlStrGroup += "isin_aciklama,rehin_gonderilen_uye,rehin_gonderilen_hesap,acc_oid ";
		sqlStrGroup += "FROM ";
		sqlStrGroup += "(  ";
		sqlStrGroup += sb.toString();
		sqlStrGroup += ") ";
		sqlStrGroup += "group by bakiye_tarihi,uye,hesap,isin,reg_no,yatirimci,uye_yuzde,alt_hesap,mic, ";
		sqlStrGroup += "ek_tanim,isin_aciklama,rehin_gonderilen_uye,rehin_gonderilen_hesap,acc_oid ";

		spOut.put("SQL_STR", sqlStrGroup);
		return spOut;
	}

	@MksService(serviceName = MksServiceEnum.SERVICE_RP227_GET_DATA_SOURCE)
	public SP getDataSource(SP spin)
			throws KSPException {
		SP spout = new SP();
		try {
			MKKDateTime today = new MKKDateTime(true);
			MKKDateTime date = new MKKDateTime(spin.getAsString("TARIH"));
			boolean zipReport = spin.existsKey("FROM") && spin.get("FROM").toString().equals(KSPConstants.ZIP_FLAG);
			if (MKKDateTimeUtil.isEqualsDate(today, date))
				spout.put("DATA_SOURCE", zipReport ? KSPConstants.ZIPRAPORDS : KSPConstants.RAPORDS);
			else
				spout.put("DATA_SOURCE", KSPConstants.VERADS);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}

		return spout;
	}

}
