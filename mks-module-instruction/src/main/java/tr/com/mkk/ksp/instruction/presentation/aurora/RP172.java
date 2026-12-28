/*
 * Created on 16.Ara.2005
 *
 */
package tr.com.mkk.ksp.instruction.presentation.aurora;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.HashMap;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.dao.cache.model.ReportInfo;
import tr.com.mkk.ksp.common.JdbcUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.common.report.orm.ReportField;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.ReportDefinitionModel;

/**
 * @author seren
 *
 */
public class RP172 extends AbstractReport {

	private static String KEY_SQL_COMMENT = "SQL_COMMENT";
	private static String KEY_SQL_HINT = "SQL_HINT";
	private static String KEY_SQL_HINT_OLD_BALANCES = "SQL_HINT_OLD_BALANCES";

	public CSBag createReport(SP sqlSP) throws CSException {
		CSBag bagOut = new CSBag();
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet result = null;
		int row = 0;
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
					StringBuilder sb = new StringBuilder("");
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
		SP spOut = new SP();
		int index = 0;
		boolean isQueryDateToday = true;
		boolean useBalanceOld = false;
		boolean isZipReport = false;
		String mbr_id = bagIn.existsBagKey("MBR_ID") ? bagIn.get("MBR_ID").toString() : "";
		String registry_no = bagIn.existsBagKey("REGISTRY_NO") ? bagIn.get("REGISTRY_NO").toString() : "";
		String mbr_acc_no = bagIn.existsBagKey("MBR_ACC_NO") ? bagIn.get("MBR_ACC_NO").toString() : "";
		String isin = bagIn.existsBagKey("ISIN") ? bagIn.get("ISIN").toString() : "";

		if (bagIn.existsBagKey("FROM") && bagIn.get("FROM").toString().equals(FROM_SCREEN))
			isZipReport = false;
		else
			isZipReport = true;

		if (isZipReport) {
			if (mbr_id.equals("") && registry_no.equals(""))
				ExceptionHandler.throwCSException("Sicil No veya Üye alanlarından en az birinin girilmesi zorunludur. ");
		}

		String BAL_TARIH = "";
		String formattedDate = "";
		BAL_TARIH = bagIn.get("TARIH").toString();
		MKKDateTime balDate = new MKKDateTime(BAL_TARIH);
		if (!BAL_TARIH.equalsIgnoreCase(new MKKDateTime(true).toDateString()))
			isQueryDateToday = false;
		if (MKKDateTimeUtil.isBeforeDate(balDate, MKKDateTimeUtil.addDays(-7)))
			useBalanceOld = true;
		formattedDate = BAL_TARIH.substring(6, 8) + "/" + BAL_TARIH.substring(4, 6) + "/" + BAL_TARIH.substring(0, 4);

		// Get suitable hint values
		HashMap<String, String> sqlHintAndCommentMap = getSqlHintAndCommentMap(bagIn);
		String sqlComment = sqlHintAndCommentMap.get(KEY_SQL_COMMENT);
		String sqlHint = sqlHintAndCommentMap.get(KEY_SQL_HINT);
		String sqlHintOldBalances = sqlHintAndCommentMap.get(KEY_SQL_HINT_OLD_BALANCES);

		sqlStr += "/* " + sqlComment + " */ ";

		// IS_LAST='E' VE 'H' OLARAK IKI PARCA UNION ALL YAPILIYOR

		// IS_LAST='E'
		sqlStr = sqlStr + "SELECT A.BAKIYE_TARIHI BAKIYE_TARIHI, ";
		sqlStr = sqlStr + "A.UYE UYE, ";
		sqlStr = sqlStr + "A.HESAP HESAP, ";
		sqlStr = sqlStr + "A.REG_NO REG_NO, ";
		sqlStr = sqlStr + "A.YATIRIMCI YATIRIMCI, ";
		sqlStr = sqlStr + "A.UYE_YUZDE UYE_YUZDE, ";
		sqlStr = sqlStr + "A.KIYMET_TIPI KIYMET_TIPI, ";
		sqlStr = sqlStr + "A.SATIS_SEKLI SATIS_SEKLI, ";
		sqlStr = sqlStr + "A.niteliklilik_durumu niteliklilik_durumu, ";
		sqlStr = sqlStr + "A.ALT_HESAP ALT_HESAP, ";
		sqlStr = sqlStr + "A.KIYMET_SINIFI KIYMET_SINIFI, ";
		sqlStr = sqlStr + "A.MIC MIC, ";
		sqlStr = sqlStr + "A.ISIN ISIN, ";
		sqlStr = sqlStr + "A.EK_TANIM EK_TANIM, ";
		sqlStr = sqlStr + "A.BAKIYE BAKIYE, ";
		sqlStr = sqlStr + "A.ISIN_ACIKLAMA, ";
		sqlStr = sqlStr + "A.ACC_OID ";
		sqlStr = sqlStr + "FROM  ";
		sqlStr = sqlStr + "( ";
		if (!mbr_id.equals("") && registry_no.equals("") && mbr_acc_no.equals("") && isin.equals(""))
			sqlStr = sqlStr + " ((SELECT  ";
		else
			sqlStr = sqlStr + " ((SELECT  " + sqlHint + " ";
		sqlStr = sqlStr + " ? BAKIYE_TARIHI, ";
		sqlStr = sqlStr + "MBRS.MBR_ID UYE, ";
		sqlStr = sqlStr + "AIM.MBR_ACC_NO HESAP, ";

		spOut.put("PARAMS", index++, "-1", formattedDate);

		// v3
		if (isZipReport) {
			sqlStr = sqlStr + "INV.REGISTRY_NO REG_NO, ";
			sqlStr = sqlStr + "(INV.FIRST_NAME || ' ' || INV.LAST_NAME || ' ' || INV.TITLE) YATIRIMCI, ";
			sqlStr = sqlStr + "AID.PARTNER_PCT UYE_YUZDE, ";
			sqlStr = sqlStr + "ISNS.DET_CLASS_CODE KIYMET_TIPI, ";
			sqlStr = sqlStr
					+ "DECODE(ISNS.PRIV_PLACEMENT_FLAG, 'E', 'Tahsisli Satış', 'H', 'Halka Arz', 'N', 'Nitelikli Yatırımcılara Satış', 'Y', 'Yurt Dışı Satış') SATIS_SEKLI, ";
			if (isQueryDateToday)
				sqlStr = sqlStr + "DECODE(INV.QUALIFICATION_STAT, 'Y', 'Evet', 'N', 'Hayır') NITELIKLILIK_DURUMU, ";
			else {
				sqlStr = sqlStr + "(SELECT decode(count(tbl.new_value),0,'Hayır',max(DECODE (tbl.new_value,  'Y', 'Evet',  'N', 'Hayır'))) ";
				sqlStr = sqlStr + "FROM (  SELECT il.new_value new_value, ";
				sqlStr = sqlStr + "inv2.objid invOid ";
				sqlStr = sqlStr + "FROM investor_logs il, ";
				sqlStr = sqlStr + "inv_log_field_mappings ilf, ";
				sqlStr = sqlStr + "investors inv2 ";
				sqlStr = sqlStr + "WHERE     il.record_status = 'A' ";
				sqlStr = sqlStr + "AND ilf.record_status = 'A' ";
				sqlStr = sqlStr + "AND inv2.objid = il.registry_no_oid ";
				sqlStr = sqlStr + "AND ilf.objid = il.updated_field_oid ";
				sqlStr = sqlStr + "AND ilf.key_code = 'QUALIFICATION_STAT' ";
				sqlStr = sqlStr + "AND il.update_date <=to_date('" + BAL_TARIH + "','yyyymmdd')";
				sqlStr = sqlStr + "ORDER BY il.update_date DESC, il.update_time DESC) tbl ";
				sqlStr = sqlStr + "WHERE tbl.invOid = inv.objid AND ROWNUM = 1) ";
				sqlStr = sqlStr + "niteliklilik_durumu, ";
			}
		}
		else {
			sqlStr = sqlStr + "'' REG_NO, ";
			sqlStr = sqlStr + "'' YATIRIMCI, ";
			sqlStr = sqlStr + "'' UYE_YUZDE, ";
			sqlStr = sqlStr + "'' KIYMET_TIPI, ";
			sqlStr = sqlStr + "'' SATIS_SEKLI, ";
			sqlStr = sqlStr + "'' NITELIKLILIK_DURUMU, ";
		}

		sqlStr = sqlStr + "SA.SUB_ACC_CODE ALT_HESAP, ";
		sqlStr = sqlStr + "SC.SEC_CLASS_CODE KIYMET_SINIFI, ";
		sqlStr = sqlStr + "MCS.MIC MIC, ";
		sqlStr = sqlStr + "ISNS.ISIN ISIN, ";
		sqlStr = sqlStr + "SAD.ADD_DEF_CODE EK_TANIM, ";
		sqlStr = sqlStr + "ROUND(BLNCS.BALANCE, 3) BAKIYE, ";
		sqlStr = sqlStr + "ISNS.ISIN_DESC ISIN_ACIKLAMA, ";
		sqlStr = sqlStr + "AIM.CSD_ACC_ID_OID ACC_OID ";

		sqlStr = sqlStr + "FROM ";
		sqlStr = sqlStr + "BALANCES BLNCS, ";
		sqlStr = sqlStr + "ACCS_IN_MBRS AIM, ";
		sqlStr = sqlStr + "SUB_ACCOUNTS SA, ";
		sqlStr = sqlStr + "ISINS_MICS IM, ";
		sqlStr = sqlStr + "MICS MCS, ";
		sqlStr = sqlStr + "ISINS ISNS, ";
		sqlStr = sqlStr + "SEC_ADDITIONAL_DEFS SAD, ";
		sqlStr = sqlStr + "SEC_CLASSES SC, ";

		sqlStr = sqlStr + "SEC_TYPES ST, ";
		sqlStr = sqlStr + "MEMBERS MBRS, ";
		sqlStr = sqlStr + "MEMBER_CLASSES MBRSCLSS ";

		if (isZipReport) {
			sqlStr = sqlStr + ", INVESTORS INV, ";
			sqlStr = sqlStr + "ACCOUNT_IDENTITIES AID ";
		}

		sqlStr = sqlStr + "WHERE ";
		sqlStr = sqlStr + "ISNS.RECORD_STATUS='A' ";

		sqlStr = sqlStr + "AND MCS.RECORD_STATUS='A' ";
		sqlStr = sqlStr + "AND SA.RECORD_STATUS='A' ";
		sqlStr = sqlStr + "AND SAD.RECORD_STATUS='A' ";
		sqlStr = sqlStr + "AND ST.RECORD_STATUS='A' ";
		sqlStr = sqlStr + "AND SC.RECORD_STATUS='A' ";
		sqlStr = sqlStr + "AND AIM.RECORD_STATUS='A' ";
		sqlStr = sqlStr + "AND MBRS.RECORD_STATUS='A' ";
		sqlStr = sqlStr + "AND MBRSCLSS.RECORD_STATUS='A' ";
		if (isZipReport) {
			sqlStr = sqlStr + "AND INV.RECORD_STATUS(+)='A' ";
			sqlStr = sqlStr + "AND AID.RECORD_STATUS(+)='A' ";
		}
		sqlStr = sqlStr + "AND BLNCS.ISIN_MIC_OID=IM.OBJID ";
		sqlStr = sqlStr + "AND BLNCS.SUB_ACC_CODE_OID=SA.OBJID ";
		sqlStr = sqlStr + "AND BLNCS.ADD_DEF_CODE_OID=SAD.OBJID ";
		sqlStr = sqlStr + "AND IM.ISIN_OID=ISNS.OBJID ";
		sqlStr = sqlStr + "AND IM.MIC_OID=MCS.OBJID ";
		sqlStr = sqlStr + "AND ST.SEC_CLASS_CODE_OID=SC.OBJID ";
		sqlStr = sqlStr + "AND ST.SEC_TYPE_CODE=ISNS.DET_CLASS_CODE ";
		sqlStr = sqlStr + "AND MBRS.MBR_CLASS_CODE_OID=MBRSCLSS.OBJID ";
		sqlStr = sqlStr + "AND AIM.MBR_ID_OID=MBRS.OBJID ";
		sqlStr = sqlStr + "AND BLNCS.IS_LAST in ('E', 'H') ";
		sqlStr = sqlStr + "AND BLNCS.MBR_ID_OID = MBRS.OBJID ";
		sqlStr = sqlStr + "AND BLNCS.CSD_ACC_ID_OID=AIM.CSD_ACC_ID_OID ";
		if (isZipReport) {
			sqlStr = sqlStr + "AND INV.OBJID(+) = AID.REGISTRY_NO_OID ";
			sqlStr = sqlStr + "AND AIM.CSD_ACC_ID_OID = AID.CSD_ACC_ID_OID(+) ";
		}

		// SicilNo
		if (!registry_no.equals("")) {
			sqlStr = sqlStr + "AND AIM.CSD_ACC_ID_OID IN " +
					"( " +
					" SELECT DISTINCT AI.CSD_ACC_ID_OID FROM ACCOUNT_IDENTITIES AI,INVESTORS INV  " +
					"WHERE AI.RECORD_STATUS = 'A' AND AI.REGISTRY_NO_OID=INV.OBJID AND INV.RECORD_STATUS='A' ";
			sqlStr = sqlStr + "AND INV.REGISTRY_NO=? ) ";
			spOut.put("PARAMS", index, "-1", registry_no);
			index++;
		}

		// if (!isQueryDateToday)
		{
			sqlStr = sqlStr + "AND BLNCS.bal_tarih <= TO_DATE (?, 'yyyymmdd')  ";
			sqlStr = sqlStr + "AND BLNCS.valid_until > TO_DATE (?, 'yyyymmdd')  ";
			spOut.put("PARAMS", index++, "-1", BAL_TARIH);
			spOut.put("PARAMS", index++, "-1", BAL_TARIH);
		}

		// ÜYE
		if (!mbr_id.equals("")) {
			sqlStr = sqlStr + "AND MBRS.MBR_ID=? ";
			spOut.put("PARAMS", index, "-1", mbr_id);
			index++;
		}

		// ÜYE TÜRÜ
		String mbr_type = bagIn.existsBagKey("MBR_TYPE") ? bagIn.get("MBR_TYPE").toString() : "";
		/*
		 * Ekranda Üye Türü combosu visible=false olarak duruyor, fakat tekrar kullanılabilir diye buradan kaldırmadım. Şu anda ekrandan kaldırıldığı için burası her zaman false oluyor.
		 */
		if (!mbr_type.equals("")) {
			sqlStr = sqlStr + "AND MBRS.MBR_TYPE_CODE_OID=? ";
			SP spMbrClass = new SP();
			spMbrClass.put("MEMBER_CLASS_CODE", mbr_type);
			spMbrClass.setServiceName(MksServiceEnum.ACCOUNT_GET_MBR_CLASS);
			SP spMbrClassOid = ServiceExecuter.execute(spMbrClass);
			spOut.put("PARAMS", index, "-1", spMbrClassOid.get("MBR_CLASS_OID"));
			index++;
		}

		// KIYMET TÜRÜ
		String det_class_code = bagIn.existsBagKey("DET_CLASS_CODE") ? bagIn.get("DET_CLASS_CODE").toString() : "";
		if (!det_class_code.equals("")) {
			sqlStr = sqlStr + "AND ISNS.DET_CLASS_CODE=? ";
			spOut.put("PARAMS", index, "-1", det_class_code);
			index++;
		}

		String SEC_CLASS_CODE = bagIn.existsBagKey("SEC_CLASS_CODE") ? bagIn.get("SEC_CLASS_CODE").toString() : "";
		if (!SEC_CLASS_CODE.equals("")) {
			sqlStr = sqlStr + "AND SC.SEC_CLASS_CODE=? ";
			spOut.put("PARAMS", index++, "-1", SEC_CLASS_CODE);
		}

		// ISIN
		if (!isin.equals("")) {
			sqlStr = sqlStr + "AND ISNS.ISIN=? ";
			spOut.put("PARAMS", index, "-1", isin);
			index++;
		}
		// HesapNo tek

		if (!mbr_acc_no.equals("")) {
			sqlStr = sqlStr + "AND AIM.MBR_ACC_NO = ? ";
			spOut.put("PARAMS", index, "-1", mbr_acc_no);
			index++;
		}

		// Alt HesapNo
		String sub_acc_code = bagIn.existsBagKey("SUB_ACC_CODE") ? bagIn.get("SUB_ACC_CODE").toString() : "";
		if (!sub_acc_code.equals("")) {
			sqlStr = sqlStr + "AND SA.SUB_ACC_CODE=? ";
			spOut.put("PARAMS", index, "-1", sub_acc_code);
			index++;
		}

		// Bakiye
		float balance_1 = bagIn.get("BALANCE_1").toSimpleFloat();
		float balance_2 = bagIn.get("BALANCE_2").toSimpleFloat();
		String balance_1_str = bagIn.get("BALANCE_1").toString();
		String balance_2_str = bagIn.get("BALANCE_2").toString();
		if (!balance_1_str.equals("")) {
			sqlStr = sqlStr + "AND BLNCS.BALANCE>=? ";
			spOut.put("PARAMS", index, "-1", balance_1);
			index++;
		}
		if (!balance_2_str.equals("")) {
			sqlStr = sqlStr + "AND BLNCS.BALANCE<=? ";
			spOut.put("PARAMS", index, "-1", balance_2);
			index++;
		}
		sqlStr = sqlStr + "AND BLNCS.BALANCE !=0 ";

		// MIC
		String mic = bagIn.existsBagKey("MIC") ? bagIn.get("MIC").toString() : "";
		if (!mic.equals("")) {
			sqlStr = sqlStr + "AND MCS.MIC=? ";
			spOut.put("PARAMS", index, "-1", mic);
			index++;
		}
		if (isZipReport) {
			String privPlacementFlag = bagIn.existsBagKey("PRIV_PLACEMENT_FLAG") ? bagIn.get("PRIV_PLACEMENT_FLAG").toString() : "";
			if (!privPlacementFlag.equals("")) {
				sqlStr = sqlStr + "AND ISNS.PRIV_PLACEMENT_FLAG=? ";
				spOut.put("PARAMS", index, "-1", privPlacementFlag);
				index++;
			}
		}

		sqlStr += ")";

		if (useBalanceOld) {
			sqlStr = sqlStr + "UNION ALL(SELECT   " + sqlHintOldBalances + " ";
			sqlStr = sqlStr + " ? BAKIYE_TARIHI, ";
			sqlStr = sqlStr + "MBRS.MBR_ID UYE, ";
			sqlStr = sqlStr + "AIM.MBR_ACC_NO HESAP, ";

			spOut.put("PARAMS", index++, "-1", formattedDate);

			// v3
			if (isZipReport) {
				sqlStr = sqlStr + "INV.REGISTRY_NO REG_NO, ";
				sqlStr = sqlStr + "(INV.FIRST_NAME || ' ' || INV.LAST_NAME || ' ' || INV.TITLE) YATIRIMCI, ";
				sqlStr = sqlStr + "AID.PARTNER_PCT UYE_YUZDE, ";
				sqlStr = sqlStr + "ISNS.DET_CLASS_CODE KIYMET_TIPI, ";
				sqlStr = sqlStr
						+ "DECODE(ISNS.PRIV_PLACEMENT_FLAG, 'E', 'Tahsisli Satış', 'H', 'Halka Arz', 'N', 'Nitelikli Yatırımcılara Satış', 'Y', 'Yurt Dışı Satış') SATIS_SEKLI, ";
				if (isQueryDateToday)
					sqlStr = sqlStr + "DECODE(INV.QUALIFICATION_STAT, 'Y', 'Evet', 'N', 'Hayır') NITELIKLILIK_DURUMU, ";
				else {
					sqlStr = sqlStr + "(select decode (tbl.new_value,  'Y', 'Evet',  'N', 'Hayır') ";
					sqlStr = sqlStr + "from ( select nvl(il.new_value, 'N') new_value, inv2.objid invOid ";
					sqlStr = sqlStr + "from investor_logs il, inv_log_field_mappings ilf, investors inv2 ";
					sqlStr = sqlStr + "where     il.record_status = 'A' ";
					sqlStr = sqlStr + "and ilf.record_status = 'A' ";
					sqlStr = sqlStr + "and inv2.objid = il.registry_no_oid ";
					sqlStr = sqlStr + "and ilf.objid = il.updated_field_oid ";
					sqlStr = sqlStr + "and ilf.key_code = 'QUALIFICATION_STAT' ";
					sqlStr = sqlStr + "and il.update_date <=to_date('" + BAL_TARIH + "','yyyymmdd')";
					sqlStr = sqlStr + "order by il.update_date DESC, il.update_time desc ";
					sqlStr = sqlStr + ") tbl ";
					sqlStr = sqlStr + "where tbl.invOid = inv.objid and rownum = 1) niteliklilik_durumu, ";
				}
			}
			else {
				sqlStr = sqlStr + "'' REG_NO, ";
				sqlStr = sqlStr + "'' YATIRIMCI, ";
				sqlStr = sqlStr + "'' UYE_YUZDE, ";
				sqlStr = sqlStr + "'' KIYMET_TIPI, ";
				sqlStr = sqlStr + "'' SATIS_SEKLI, ";
				sqlStr = sqlStr + "'' NITELIKLILIK_DURUMU, ";
			}

			sqlStr = sqlStr + "SA.SUB_ACC_CODE ALT_HESAP, ";
			sqlStr = sqlStr + "SC.SEC_CLASS_CODE KIYMET_SINIFI, ";
			sqlStr = sqlStr + "MCS.MIC MIC, ";
			sqlStr = sqlStr + "ISNS.ISIN ISIN, ";
			sqlStr = sqlStr + "SAD.ADD_DEF_CODE EK_TANIM, ";
			sqlStr = sqlStr + "ROUND(BLNCS.BALANCE, 3) BAKIYE, ";
			sqlStr = sqlStr + "ISNS.ISIN_DESC ISIN_ACIKLAMA, ";
			sqlStr = sqlStr + "AIM.CSD_ACC_ID_OID ACC_OID ";

			sqlStr = sqlStr + "FROM ";
			sqlStr = sqlStr + "BALANCES_OLD BLNCS, ";
			sqlStr = sqlStr + "ACCS_IN_MBRS AIM, ";
			sqlStr = sqlStr + "SUB_ACCOUNTS SA, ";
			sqlStr = sqlStr + "ISINS_MICS IM, ";
			sqlStr = sqlStr + "MICS MCS, ";
			sqlStr = sqlStr + "ISINS ISNS, ";
			sqlStr = sqlStr + "SEC_ADDITIONAL_DEFS SAD, ";
			sqlStr = sqlStr + "SEC_CLASSES SC, ";
			sqlStr = sqlStr + "SEC_TYPES ST, ";
			sqlStr = sqlStr + "MEMBERS MBRS, ";
			sqlStr = sqlStr + "MEMBER_CLASSES MBRSCLSS ";

			// //v3
			if (isZipReport) {
				sqlStr = sqlStr + ", INVESTORS INV, ";
				sqlStr = sqlStr + "ACCOUNT_IDENTITIES AID ";
			}

			sqlStr = sqlStr + "WHERE ";
			sqlStr = sqlStr + "ISNS.RECORD_STATUS='A' ";

			sqlStr = sqlStr + "AND MCS.RECORD_STATUS='A' ";
			sqlStr = sqlStr + "AND SA.RECORD_STATUS='A' ";
			sqlStr = sqlStr + "AND SAD.RECORD_STATUS='A' ";
			sqlStr = sqlStr + "AND ST.RECORD_STATUS='A' ";
			sqlStr = sqlStr + "AND SC.RECORD_STATUS='A' ";
			sqlStr = sqlStr + "AND AIM.RECORD_STATUS='A' ";
			sqlStr = sqlStr + "AND MBRS.RECORD_STATUS='A' ";
			sqlStr = sqlStr + "AND MBRSCLSS.RECORD_STATUS='A' ";
			// v3
			if (isZipReport) {
				sqlStr = sqlStr + "AND INV.RECORD_STATUS(+)='A' ";
				sqlStr = sqlStr + "AND AID.RECORD_STATUS(+)='A' ";
			}
			sqlStr = sqlStr + "AND BLNCS.ISIN_MIC_OID=IM.OBJID ";
			sqlStr = sqlStr + "AND BLNCS.IS_LAST='H' ";
			sqlStr = sqlStr + "AND BLNCS.SUB_ACC_CODE_OID=SA.OBJID ";
			sqlStr = sqlStr + "AND BLNCS.ADD_DEF_CODE_OID=SAD.OBJID ";
			sqlStr = sqlStr + "AND IM.ISIN_OID=ISNS.OBJID ";
			sqlStr = sqlStr + "AND IM.MIC_OID=MCS.OBJID ";
			sqlStr = sqlStr + "AND ST.SEC_CLASS_CODE_OID=SC.OBJID ";
			sqlStr = sqlStr + "AND ST.SEC_TYPE_CODE=ISNS.DET_CLASS_CODE ";
			sqlStr = sqlStr + "AND MBRS.MBR_CLASS_CODE_OID=MBRSCLSS.OBJID ";
			sqlStr = sqlStr + "AND AIM.MBR_ID_OID=MBRS.OBJID ";
			sqlStr = sqlStr + "AND BLNCS.MBR_ID_OID = MBRS.OBJID ";
			sqlStr = sqlStr + "AND BLNCS.CSD_ACC_ID_OID=AIM.CSD_ACC_ID_OID ";

			// //v3
			if (isZipReport) {
				sqlStr = sqlStr + "AND INV.OBJID(+) = AID.REGISTRY_NO_OID ";
				sqlStr = sqlStr + "AND AIM.CSD_ACC_ID_OID = AID.CSD_ACC_ID_OID(+) ";
			}

			// SicilNo
			if (!registry_no.equals("")) {
				sqlStr = sqlStr + "AND AIM.CSD_ACC_ID_OID IN " +
						"( " +
						" SELECT DISTINCT AI.CSD_ACC_ID_OID FROM ACCOUNT_IDENTITIES AI,INVESTORS INV  " +
						"WHERE AI.RECORD_STATUS = 'A' AND AI.REGISTRY_NO_OID=INV.OBJID AND INV.RECORD_STATUS='A' ";
				sqlStr = sqlStr + "AND INV.REGISTRY_NO=? ) ";
				spOut.put("PARAMS", index, "-1", registry_no);
				index++;
			}

			if (isQueryDateToday)
				sqlStr = sqlStr + "AND BLNCS.IS_LAST='E' ";
			else {
				sqlStr = sqlStr + "AND BLNCS.bal_tarih <= TO_DATE (?, 'yyyymmdd')  ";
				sqlStr = sqlStr + "AND BLNCS.valid_until > TO_DATE (?, 'yyyymmdd')  ";
				spOut.put("PARAMS", index++, "-1", BAL_TARIH);
				spOut.put("PARAMS", index++, "-1", BAL_TARIH);
			}

			// ÜYE
			if (!mbr_id.equals("")) {
				sqlStr = sqlStr + "AND MBRS.MBR_ID=? ";
				spOut.put("PARAMS", index, "-1", mbr_id);
				index++;
			}

			// ÜYE TÜRÜ
			/*
			 * Ekranda Üye Türü combosu visible=false olarak duruyor, fakat tekrar kullanılabilir diye buradan kaldırmadım. Şu anda ekrandan kaldırıldığı için burası her zaman false oluyor.
			 */
			if (!mbr_type.equals("")) {
				sqlStr = sqlStr + "AND MBRS.MBR_TYPE_CODE_OID=? ";
				SP spMbrClass = new SP();
				spMbrClass.put("MEMBER_CLASS_CODE", mbr_type);
				spMbrClass.setServiceName(MksServiceEnum.ACCOUNT_GET_MBR_CLASS);
				SP spMbrClassOid = ServiceExecuter.execute(spMbrClass);
				spOut.put("PARAMS", index, "-1", spMbrClassOid.get("MBR_CLASS_OID"));
				index++;
			}

			// KIYMET TÜRÜ
			if (!det_class_code.equals("")) {
				sqlStr = sqlStr + "AND ISNS.DET_CLASS_CODE=? ";
				spOut.put("PARAMS", index, "-1", det_class_code);
				index++;
			}

			SEC_CLASS_CODE = bagIn.get("SEC_CLASS_CODE").toString();
			if (!SEC_CLASS_CODE.equals("")) {
				sqlStr = sqlStr + "AND SC.SEC_CLASS_CODE=? ";
				spOut.put("PARAMS", index++, "-1", SEC_CLASS_CODE);
			}

			// ISIN
			if (!isin.equals("")) {
				sqlStr = sqlStr + "AND ISNS.ISIN=? ";
				spOut.put("PARAMS", index, "-1", isin);
				index++;
			}

			// HesapNo tek
			if (!mbr_acc_no.equals("")) {
				sqlStr = sqlStr + "AND AIM.MBR_ACC_NO = ? ";
				spOut.put("PARAMS", index, "-1", mbr_acc_no);
				index++;
			}

			if (!sub_acc_code.equals("")) {
				sqlStr = sqlStr + "AND SA.SUB_ACC_CODE=? ";
				spOut.put("PARAMS", index, "-1", sub_acc_code);
				index++;
			}

			// Bakiye
			if (!balance_1_str.equals("")) {
				sqlStr = sqlStr + "AND BLNCS.BALANCE>=? ";
				spOut.put("PARAMS", index, "-1", balance_1);
				index++;
			}
			if (!balance_2_str.equals("")) {
				sqlStr = sqlStr + "AND BLNCS.BALANCE<=? ";
				spOut.put("PARAMS", index, "-1", balance_2);
				index++;
			}
			sqlStr = sqlStr + "AND BLNCS.BALANCE !=0 ";

			// MIC
			if (!mic.equals("")) {
				sqlStr = sqlStr + "AND MCS.MIC=? ";
				spOut.put("PARAMS", index, "-1", mic);
				index++;
			}

			if (isZipReport) {
				String privPlacementFlag = bagIn.existsBagKey("PRIV_PLACEMENT_FLAG") ? bagIn.get("PRIV_PLACEMENT_FLAG").toString() : "";
				if (!privPlacementFlag.equals("")) {
					sqlStr = sqlStr + "AND ISNS.PRIV_PLACEMENT_FLAG=? ";
					spOut.put("PARAMS", index, "-1", privPlacementFlag);
					index++;
				}
			}

			sqlStr += ")";

		}

		sqlStr = sqlStr + ")ORDER BY ";
		sqlStr = sqlStr + "UYE, ";
		sqlStr = sqlStr + "HESAP, ";
		sqlStr = sqlStr + "ISIN, ";
		sqlStr = sqlStr + "MIC, ";
		sqlStr = sqlStr + "EK_TANIM, ";
		sqlStr = sqlStr + "ALT_HESAP ";
		if (isZipReport)
			sqlStr = sqlStr + ", REG_NO ";
		sqlStr = sqlStr + ") A ";
		if (isZipReport) {
			String niteliklilikDurumu = bagIn.existsBagKey("QUALIFICATION_STAT") ? bagIn.get("QUALIFICATION_STAT").toString() : "";
			if (!niteliklilikDurumu.equals("") && niteliklilikDurumu.equals("Y")) {
				sqlStr = sqlStr + "where A.niteliklilik_durumu=? ";
				spOut.put("PARAMS", index, "-1", "Evet");
				index++;
			}
			else if (!niteliklilikDurumu.equals("") && niteliklilikDurumu.equals("N")) {
				sqlStr = sqlStr + "where A.niteliklilik_durumu=? ";
				spOut.put("PARAMS", index, "-1", "Hayır");
				index++;
			}
		}

		spOut.put("SQL_STR", sqlStr);
		return spOut;
	}

	/**
	 * Girilen kriterlere gore dogru SQL hintini doner
	 * 
	 * @return
	 */
	public static HashMap<String, String> getSqlHintAndCommentMap(CSBag bagIn) throws CSException {
		String sqlComment = "RP172";
		String sqlHint = "";
		String sqlHintOldBalances = "";

		if (!StringUtils.isEmpty(bagIn.get("MBR_ACC_NO").toString()) || !StringUtils.isEmpty(bagIn.get("REGISTRY_NO").toString())) {
			sqlComment = "RP172_GENEL_HINT";
			sqlHint = CacheUtil.getGeneralParamByKeyCode("INSTRUCTION_RP172_HINT", "").getKeyValue();
			sqlHintOldBalances = CacheUtil.getGeneralParamByKeyCode("INSTRUCTION_RP172_OLD_BALANCES_HINT", "").getKeyValue();
		}
		else {
			sqlComment = "RP172_ISIN_HINT";
			sqlHint = CacheUtil.getGeneralParamByKeyCode("INSTRUCTIONS_RP172_ISIN_HINT", "").getKeyValue();
			sqlHintOldBalances = CacheUtil.getGeneralParamByKeyCode("INSTRUCTIONS_RP172_ISIN_OLD_BALANCES_HINT", "").getKeyValue();
		}

		HashMap<String, String> resultMap = new HashMap<>();
		resultMap.put(KEY_SQL_COMMENT, sqlComment);
		resultMap.put(KEY_SQL_HINT, sqlHint);
		resultMap.put(KEY_SQL_HINT_OLD_BALANCES, sqlHintOldBalances);

		return resultMap;
	}

	/**
	 * RPT_INSTRUCTION_RP172_GET_INVESTOR in <-- {UYE,SICIL} out <-- {AD,SOYAD,UNVAN}
	 */
	@AuroraService(serviceName = AuroraServiceEnum.RPT_INSTRUCTION_RP172_GET_INVESTOR, messagePurpose = AuroraPurposeEnum.PURPOSE_RPT_INSTRUCTION_RP172_GET_INVESTOR)
 public static CSBag getInvestor(CSBag inBag) throws CSException {

		CSBag bagOut = new CSBag();
		try {

			SP spTmp = new SP();
			spTmp.put("REGISTRY_NO", inBag.get("SICIL").toString());

			boolean noRecord = false;

			if (!inBag.existsBagKey("UYE") || "".equals(inBag.get("UYE").toString())) {// uye
																						// bossa,
																						// sadece
																						// mkk'ya
																						// izin
																						// var
				noRecord = !"MKK".equals(CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString());// MKK
																														// ise
																														// noRecord=false
			}
			else {// degilse sorgula
				spTmp.put("MBR_ID", inBag.get("UYE").toString());
				spTmp.setServiceName(MksServiceEnum.ACCOUNT_IS_INVESTOR_DEFINED_IN_MBR);
				spTmp = ServiceExecuter.execute(spTmp);
				noRecord = !"TRUE".equals(spTmp.getAsString("RESULT"));
			}

			if (!noRecord) {
				spTmp = new SP();
				spTmp.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_REGNO);
				spTmp.put("CRI_REG_NO", inBag.get("SICIL").toString());
				spTmp = ServiceExecuter.execute(spTmp);
				noRecord = !spTmp.existsKey("INV_OID");
			}

			if (noRecord) {
				bagOut.put("AD", "");
				bagOut.put("SOYAD", "");
				bagOut.put("UNVAN", "");
			}
			else {
				bagOut.put("AD", formatted(spTmp.getAsString("FIRST_NAME")));
				bagOut.put("SOYAD", formatted(spTmp.getAsString("LAST_NAME")));
				bagOut.put("UNVAN", formatted(spTmp.getAsString("TITLE")));
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwCSException("");
		}
		return bagOut;
	}

	private static String formatted(String str) {
		return str == null ? "" : str;
	}

}
