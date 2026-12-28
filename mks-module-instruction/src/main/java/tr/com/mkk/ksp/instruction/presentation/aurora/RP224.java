/*
 * Created on 30.Haz.2004
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.instruction.presentation.aurora;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.cache.model.ReportInfo;
import tr.com.mkk.ksp.common.JdbcUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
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

/**
 * Java class to produce the report SQL for RP224 report.
 * 
 * @author osari
 *
 */
@Component(name = MksComponent.Instruction)
public class RP224 extends AbstractReport {
	private static final int DAYS_IN_YEAR = 365;

	public SP generateSQLString(CSBag bagIn) throws CSException, KSPException {

		SP spOut = new SP();
		spOut.put("DET_CLASS_CODE", bagIn.get("DET_CLASS_CODE").toString());
		spOut.put("MIC", bagIn.get("MIC").toString());
		spOut.put("ISIN", bagIn.get("ISIN").toString());
		spOut.put("ADD_DEF_CODE", bagIn.get("ADD_DEF_CODE").toString());
		spOut.put("AMOUNT_1", bagIn.get("AMOUNT_1").toString());
		spOut.put("TRANSACTION_DATE_1", bagIn.get("TRANSACTION_DATE_1").toString());
		spOut.put("TRANSACTION_DATE_2", bagIn.get("TRANSACTION_DATE_2").toString());
		spOut.put("AMOUNT_2", bagIn.get("AMOUNT_2").toString());
		spOut.put("SELECTED_INST_CODES", bagIn.get("SELECTED_INST_CODES").toString());
		spOut.put("CSD_ACC_ID_OID_LIST", bagIn.get("CSD_ACC_ID_OID_LIST").toString());
		spOut.put("MBR_ID_OID_LIST", bagIn.get("MBR_ID_OID_LIST").toString());
		spOut.put("HAREKET_YONU", bagIn.get("HAREKET_YONU").toString());
		spOut.put("RAPOR_SECENEGI", bagIn.get("RAPOR_SECENEGI").toString());
		spOut.put("FROM", bagIn.get("FROM").toString());
		spOut.put("REPORT_NAME", bagIn.get("REPORT_NAME").toString());
		spOut.put("DW_INST_CODES", bagIn.get("DW_INST_CODES").toString());
		return spOut;
	}

	public SP generateDWSQLString(CSBag bagIn) throws CSException, KSPException {
		return generateSQLString(bagIn);
	}

	public CSBag createReport(SP sqlSP) throws CSException {
		CSBag bagOut = createReportSp(sqlSP);
		return bagOut;
	}

	public static CSBag createReportSp(SP sqlSP) throws CSException {
		String FROM_SCREEN = "0";
		String FROM = "";
		int rowCount = 0;
		// TRANSACTION_DATE_1
		SP inSP = null;

		CSBag bagOut = new CSBag();
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet result = null;
		try {
			String reportName = sqlSP.get("REPORT_NAME").toString();
			FROM = sqlSP.get("FROM").toString();
			String dataSource = sqlSP.get("DATA_SOURCE").toString();
			ReportInfo reportInfo = new ReportDefinitionModel().findByReportName(reportName);
			if (reportInfo == null)
				throw new KSPException(ErrorConstants.SYS0_errorCode, reportName + " rapor tanimi bulunamamistir.");

			String[] mbrIdOidList = sqlSP.getAsString("MBR_ID_OID_LIST").split(",");
			String[] csdAccIdOidList = sqlSP.getAsString("CSD_ACC_ID_OID_LIST").split(",");

			int row = 0;
			boolean dublicate = false;
			Map<String, HashMap<String, String>> dataMap = new HashMap<String, HashMap<String, String>>();

			for (int i = 0; i < mbrIdOidList.length; i++) {
				if (dataSource.equals(KSPConstants.RAPORDS))
					inSP = generateSqlString(sqlSP, mbrIdOidList[i], csdAccIdOidList[i]);
				else
					inSP = generateDWSqlString(sqlSP, mbrIdOidList[i], csdAccIdOidList[i]);

				conn = JdbcUtil.getConnection(dataSource);
				pstmt = JdbcUtil.prepareStatement(conn, inSP);
				result = pstmt.executeQuery();
				while (result.next()) { // verilerin Map’ e atılması
					String sortingFields = result.getString("TRANSACTION_DATE") + result.getString("HAREKET_SAATI")
							+ result.getString("TRANSACTION_ID");
					dublicate = dataMap.containsKey(sortingFields);

					if (!dublicate) {
						HashMap<String, String> rowMap = new HashMap<String, String>();
						for (int j = 0; j < reportInfo.getReportFields().size(); j++) {
							ReportField reportField = (ReportField) reportInfo.getReportFields().get(j);
							String fieldValue = getFieldValue(result, reportField.getFieldName());
							rowMap.put(reportField.getFieldTitle(), fieldValue);
						}

						dataMap.put(sortingFields, rowMap);
						rowCount++;
					}
					dublicate = false;
				}
			}

			Map<String, HashMap<String, String>> sortedMap = new TreeMap<String, HashMap<String, String>>(dataMap);

			for (Iterator<String> iter = sortedMap.keySet().iterator(); iter.hasNext(); row++) {// sirayla
																						// bagouta
																						// koy
				HashMap<?, ?> element = (HashMap<?, ?>) sortedMap.get((String) iter.next());// siradaki
																				// satiri
																				// al
				for (int j = 0; j < reportInfo.getReportFields().size(); j++) { // alanlari
																				// bagouta
																				// ekle
					ReportField reportField = (ReportField) reportInfo.getReportFields().get(j);
					String fieldValue = (String) element.get(reportField.getFieldName());

					bagOut.put("CORE_DATA", row, reportField.getFieldTitle(), fieldValue);
				}

				// ekrandan ise maxrow kontrolu
				if (FROM.equals(FROM_SCREEN) && (row > reportInfo.getReportDefinition().getMaxScreenRows() + 5)) {
					break;
				}
			}
			bagOut.put("REPORT_COUNT", rowCount);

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

	@AuroraService(serviceName = AuroraServiceEnum.RPT_REPORT_RP224_CONTROL_CRITERIAS, messagePurpose = AuroraPurposeEnum.PURPOSE_RPT_REPORT_RP224_CONTROL_CRITERIAS)
 public static CSBag controlCriterias(CSBag inBag) throws CSException, KSPException {
		CSBag outBag = new CSBag();
		outBag.put("ERROR_DESC", "");
		String dataParameter = inBag.get("MBR_ID_OID").toString() + inBag.get("CSD_ACC_ID_OID").toString() + inBag.get("INST_CODE_OID").toString();

		if (dataParameter.length() > 2000)
			ExceptionHandler.throwCSException("Rapor kriterlerinden üye-hesap veya talimat konu kriterlerini azaltarak tekrar deneyiniz.");

		MKKDateTime reportStartDate = new MKKDateTime(
				CacheUtil.getGeneralParamByKeyCode("MKS_REPORT_START_DATE", MKKDateTimeUtil.addDays(-DAYS_IN_YEAR).toString()).getKeyValue());
		MKKDateTime valorDate = new MKKDateTime(inBag.get("TARIH1").toString());
		if (MKKDateTimeUtil.isEqualsDate(new MKKDateTime(inBag.get("TARIH1").toString()), new MKKDateTime(true))
				|| MKKDateTimeUtil.isEqualsDate(new MKKDateTime(inBag.get("TARIH2").toString()), new MKKDateTime(true))) {
			if (MKKDateTimeUtil.isBeforeDate(valorDate, reportStartDate))
				outBag.put("ERROR_DESC",
						"Güncel tarih içeren sorgularda " + reportStartDate.toDateString(".") + " tarihinden öncesi raporlanmamaktadır!");
		}
		return outBag;
	}

	/**
	 * AURORA SERVICE NAME: RPT_REPORT_RP224_GET_MEMBER_ACC_LIST
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.RPT_REPORT_RP224_GET_MEMBER_ACC_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_RPT_REPORT_RP224_GET_MEMBER_ACC_LIST)
 public static CSBag getInvestorsAccs(CSBag inBag) throws CSException {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet result = null;
		int i = 0;
		CSBag outBag = new CSBag();
		String mbrId = inBag.get("VAR_MBR").toString();

		StringBuilder sqlStr = new StringBuilder();
		sqlStr.append("SELECT 1 as CB, m.MBR_ID, aim.MBR_ACC_NO, aim.CSD_ACC_ID_OID,m.OBJID ");
		sqlStr.append("FROM ACCS_IN_MBRS aim, ACCOUNT_IDENTITIES ai, MEMBERS m ");
		sqlStr.append("where aim.RECORD_STATUS='A' ");
		sqlStr.append("and ai.RECORD_STATUS='A' ");
		sqlStr.append("and m.RECORD_STATUS='A' ");
		sqlStr.append("and aim.CSD_ACC_ID_OID=ai.CSD_ACC_ID_OID ");
		sqlStr.append("and aim.MBR_ID_OID=m.OBJID ");
		sqlStr.append("and ai.REGISTRY_NO_OID=? ");

		if (!mbrId.equals("")) {
			sqlStr.append("AND M.MBR_ID = ? ");
		}

		sqlStr.append("order by m.MBR_ID, aim.MBR_ACC_NO ");

		try {
			conn = JdbcUtil.getConnection(KSPConstants.RAPORDS);
			pstmt = conn.prepareStatement(sqlStr.toString());
			pstmt.setString(1, inBag.get("INV_OID").toString());
			if (!mbrId.equals("")) {
				pstmt.setString(2, mbrId);
			}
			pstmt.setMaxRows(1000);
			result = pstmt.executeQuery();
			while (result.next()) {
				outBag.put("TABLE_ACC", i, "CB", result.getString(1));
				outBag.put("TABLE_ACC", i, "MBR_ID", result.getString(2));
				outBag.put("TABLE_ACC", i, "ACC_NO", result.getString(3));
				outBag.put("TABLE_ACC", i, "CSD_ACC_ID_OID", result.getString(4));
				outBag.put("TABLE_ACC", i++, "MBR_ID_OID", result.getString(5));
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
		return outBag;
	}

	// SERVICE_RP224_CREATE_ZIP_REPORT
	@MksService(serviceName = MksServiceEnum.SERVICE_RP224_CREATE_ZIP_REPORT)
	public SP create_RP224_ZipReport(SP sqlSP) throws CSException {
		String FROM_SCREEN = "0";
		String FROM = "";
		int rowCount = 0;
		// TRANSACTION_DATE_1
		SP inSP = null;

		SP bagOut = new SP();
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet result = null;
		try {
			String reportName = sqlSP.get("REPORT_NAME").toString();
			FROM = sqlSP.get("FROM").toString();
			String dataSource = sqlSP.get("DATA_SOURCE").toString();
			ReportInfo reportInfo = new ReportDefinitionModel().findByReportName(reportName);
			if (reportInfo == null)
				throw new KSPException(ErrorConstants.SYS0_errorCode, reportName + " rapor tanimi bulunamamistir.");

			String[] mbrIdOidList = sqlSP.getAsString("MBR_ID_OID_LIST").split(",");
			String[] csdAccIdOidList = sqlSP.getAsString("CSD_ACC_ID_OID_LIST").split(",");

			int row = 0;
			boolean dublicate = false;
			Map<String, HashMap<String, String>> dataMap = new HashMap<String, HashMap<String, String>>();
			conn = JdbcUtil.getConnection(dataSource);

			for (int i = 0; i < mbrIdOidList.length; i++) {

				if (dataSource.equals(KSPConstants.ZIPRAPORDS))
					inSP = generateSqlString(sqlSP, mbrIdOidList[i], csdAccIdOidList[i]);
				else
					inSP = generateDWSqlString(sqlSP, mbrIdOidList[i], csdAccIdOidList[i]);

				pstmt = JdbcUtil.prepareStatement(conn, inSP);

				if (CacheUtil.getGeneralParamValue(KSPConstants.MAX_ZIP_QUERY_SIZE_ENABLED, "1").equals("1") &&
				        !sqlSP.existsKey("IS_ONLINE") && reportInfo.getReportDefinition().getMaxZipQuerySize() != null) {
					pstmt.setMaxRows(reportInfo.getReportDefinition().getMaxZipQuerySize());
				}

				result = pstmt.executeQuery();
				while (result.next()) { // verilerin Map’ e atılması
					String sortingFields = result.getString("TRANSACTION_DATE") + result.getString("HAREKET_SAATI")
							+ result.getString("TRANSACTION_ID");
					dublicate = dataMap.containsKey(sortingFields);

					if (!dublicate) {
						HashMap<String, String> rowMap = new HashMap<String, String>();
						for (int j = 0; j < reportInfo.getReportFields().size(); j++) {
							ReportField reportField = (ReportField) reportInfo.getReportFields().get(j);
							String fieldValue = getFieldValue(result, reportField.getFieldName());
							rowMap.put(reportField.getFieldTitle(), fieldValue);
						}

						dataMap.put(sortingFields, rowMap);
						rowCount++;
					}
					dublicate = false;
				}
			}

			Map<String, HashMap<String, String>> sortedMap = new TreeMap<String, HashMap<String, String>>(dataMap);

			for (Iterator<String> iter = sortedMap.keySet().iterator(); iter.hasNext(); row++) {// sirayla
																						// bagouta
																						// koy
				HashMap<?, ?> element = (HashMap<?, ?>) sortedMap.get((String) iter.next());// siradaki
																				// satiri
																				// al
				for (int j = 0; j < reportInfo.getReportFields().size(); j++) { // alanlari
																				// bagouta
																				// ekle
					ReportField reportField = (ReportField) reportInfo.getReportFields().get(j);
					String fieldValue = (String) element.get(reportField.getFieldName());

					bagOut.put("CORE_DATA", row, reportField.getFieldTitle(), fieldValue);
				}

				// ekrandan ise maxrow kontrolu
				if (FROM.equals(FROM_SCREEN) && (row > reportInfo.getReportDefinition().getMaxScreenRows() + 5)) {
					break;
				}
			}
			bagOut.put("REPORT_COUNT", rowCount);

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

	private static SP generateSqlString(SP inBag, String mbrIdOid, String csdAccOid) throws CSException, KSPException {
		SP sqlSp = new SP();

		String sqlGiris = "";
		String sqlCikis = "";
		String sqlStr = "";

		String sqlHintTo = CacheUtil.getGeneralParamByKeyCode("INSTRUCTION_RP224_TO_HINT", "").getKeyValue();
		String sqlHintFrom = CacheUtil.getGeneralParamByKeyCode("INSTRUCTION_RP224_FROM_HINT", "").getKeyValue();

		int index = 0;

		boolean isRP224_02 = inBag.get("REPORT_NAME").toString().equals("RP224_02");
		String todayStr = new MKKDateTime(true).toDateString();

		if (inBag.get("HAREKET_YONU").toString().equals("GİRİŞ") || inBag.get("HAREKET_YONU").toString().equals("HEPSİ")) {
			sqlGiris = "/* RP224 */ " +
					"SELECT " + sqlHintTo + " " +
					"TO_CHAR(TRNS.TRANSACTION_DATE,'DD/MM/YYYY') HAREKET_TARIHI, " +
					"SUBSTR(TRNS.TRANSACTION_TIME,1,2)||':'||SUBSTR(TRNS.TRANSACTION_TIME,3,2)||':'||SUBSTR(TRNS.TRANSACTION_TIME,5,2) HAREKET_SAATI, "
					+
					"NVL(MBRS_1.MBR_ID,' ') GONDEREN_KURUM_KODU, " +
					"NVL(AIM_1.MBR_ACC_NO,' ') GONDEREN_HESAP_NO, " +
					"SA_1.SUB_ACC_CODE GONDEREN_ALT_HESAP_NO, " +
			        " ( select LISTAGG( case when inv.first_name is not null and inv.last_name is not null then inv.first_name || ' ' ||inv.last_name else  " +
			        " nvl(nvl(inv.title, inv.mersis_title), ' ') end , ', ') WITHIN GROUP (ORDER BY inv.creation_date) " +
			        " from account_identities ai, investors inv where inv.OBJID = ai.REGISTRY_NO_OID and ai.record_status = 'A' and inv.record_status = 'A' " +
			        " and ai.CSD_ACC_ID_OID =AIM_1.CSD_ACC_ID_OID  group by ai.csd_acc_id_oid ) GONDEREN_AD_SOYAD_UNVAN," +
					"NVL(MBRS_2.MBR_ID,' ') ALAN_KURUM_KODU, " +
					"NVL(AIM_2.MBR_ACC_NO,' ') ALAN_HESAP_NO, " +
					"SA_2.SUB_ACC_CODE ALAN_ALT_HESAP_NO, " +
			        " ( select LISTAGG( case when inv.first_name is not null and inv.last_name is not null then inv.first_name || ' ' ||inv.last_name else  " +
			        " nvl(nvl(inv.title, inv.mersis_title), ' ') end , ', ') WITHIN GROUP (ORDER BY inv.creation_date)  " +
			        " from account_identities ai, investors inv where inv.OBJID = ai.REGISTRY_NO_OID and ai.record_status = 'A' and inv.record_status = 'A' " +
			        " and ai.CSD_ACC_ID_OID =AIM_2.CSD_ACC_ID_OID  group by ai.csd_acc_id_oid ) ALAN_AD_SOYAD_UNVAN," +	
					"MCS.MIC MIC, " +
					"ISNS.ISIN ISIN, " +
					"SAD.ADD_DEF_CODE EK_TANIM, " +
					"IC.INST_CODE TALIMAT_KODU, " +
					"IC.INST_CODE_DESC TALIMAT_ACIKLAMASI, " +
					"TRNS.AMOUNT HAREKET_ADEDI, " +
					"MU.MBR_USERCODE GONDEREN_KULLANICI_KODU, " +
					"NVL(MU.FIRST_NAME,' ') GONDEREN_KULLANICI_ADI, " +
					"NVL(MU.LAST_NAME,' ') GONDEREN_KULLANICI_SOYADI, " +
					"TRNS.TRANSACTION_ID," +
					"TRNS.TRANSACTION_DATE, TRNS.TRANSACTION_TIME " +

			// rp224_02 ise burasi eklenecek
					(isRP224_02 ? ", DECODE (trns.transaction_date," +
							"TO_DATE(?,'YYYYMMDD'), DECODE ((SELECT sp.closing_price_s2 " +
							"FROM security_prices sp " +
							"WHERE trns.transaction_date -1 = sp.exch_price_date " +
							"AND trns.isin_mic_oid = sp.isin_mic_oid " +
							"AND sp.record_status = 'A'), " +
							"NULL, 0, " +
							"trns.amount * (SELECT sp.closing_price_s2 " +
							"FROM security_prices sp " +
							"WHERE trns.transaction_date -1 = sp.exch_price_date " +
							"AND trns.isin_mic_oid = sp.isin_mic_oid " +
							"AND sp.record_status = 'A') " +
							"), " +
							"DECODE ((SELECT sp.closing_price_s2 " +
							"FROM security_prices sp " +
							"WHERE trns.transaction_date = sp.exch_price_date " +
							"AND trns.isin_mic_oid = sp.isin_mic_oid " +
							"AND sp.record_status = 'A'), " +
							"NULL, 0, " +
							"trns.amount * (SELECT sp.closing_price_s2 " +
							"FROM security_prices sp " +
							"WHERE trns.transaction_date = sp.exch_price_date " +
							"AND trns.isin_mic_oid = sp.isin_mic_oid " +
							"AND sp.record_status = 'A') " +
							") " +
							") hareket_degeri " : "")
					+
					//
					"FROM " +
					"TRANSACTIONS TRNS, " +
					"ACCS_IN_MBRS AIM_1, " +
					"MEMBERS MBRS_1, " +
					"SUB_ACCOUNTS SA_1, " +
					"ACCS_IN_MBRS AIM_2, " +
					"MEMBERS MBRS_2, " +
					"SUB_ACCOUNTS SA_2, " +
					"ISINS_MICS IM, " +
					"MICS MCS, " +
					"ISINS ISNS, " +
					"SEC_ADDITIONAL_DEFS SAD, " +
					"INST_CODES IC, " +
					"MESSAGES MSGS, " +
					"MBR_USERS MU " +
					"WHERE TRNS.RECORD_STATUS='A'  " +
					"AND MBRS_1.RECORD_STATUS(+)='A' " +
					"AND AIM_1.RECORD_STATUS(+)='A' " +
					"AND SA_1.RECORD_STATUS='A' " +
					"AND MBRS_2.RECORD_STATUS='A' " +
					"AND AIM_2.RECORD_STATUS='A' " +
					"AND SA_2.RECORD_STATUS='A' " +
					"AND IM.RECORD_STATUS='A' " +
					"AND MCS.RECORD_STATUS='A' " +
					"AND ISNS.RECORD_STATUS='A' " +
					"AND SAD.RECORD_STATUS='A' " +
					"AND IC.RECORD_STATUS='A' " +
					"AND MSGS.RECORD_STATUS='A' " +
					"AND MU.RECORD_STATUS='A' " +
					"AND TRNS.FROM_CSD_ACC_ID_OID=AIM_1.CSD_ACC_ID_OID(+) " +
					"AND TRNS.FROM_SUB_ACC_CODE_OID=SA_1.OBJID " +
					"AND AIM_1.MBR_ID_OID=MBRS_1.OBJID(+) " +
					"AND TRNS.TO_CSD_ACC_ID_OID=AIM_2.CSD_ACC_ID_OID " +
					"AND TRNS.TO_SUB_ACC_CODE_OID=SA_2.OBJID " +
					"AND AIM_2.MBR_ID_OID=MBRS_2.OBJID " +
					"AND TRNS.ISIN_MIC_OID=IM.OBJID " +
					"AND IM.MIC_OID=MCS.OBJID " +
					"AND IM.ISIN_OID=ISNS.OBJID " +
					"AND TRNS.ADD_DEF_CODE_OID=SAD.OBJID " +
					"AND TRNS.INST_CODE_OID=IC.OBJID " +
					"AND TRNS.MSG_ID_OID=MSGS.OBJID " +
					"AND MSGS.SDR_USERCODE_OID=MU.OBJID " +
					"AND TRNS.TRANSACTION_DATE>=TO_DATE(?,'YYYYMMDD') " +
					"AND TRNS.TRANSACTION_DATE<=TO_DATE(?,'YYYYMMDD') " +
					"AND TRNS.INST_AMOUNT>=? " +
					"AND TRNS.INST_AMOUNT<=? ";

			if (isRP224_02)
				sqlSp.put("PARAMS", index++, "-1", todayStr);

			sqlSp.put("PARAMS", index++, "-1", inBag.get("TRANSACTION_DATE_1").toString());
			sqlSp.put("PARAMS", index++, "-1", inBag.get("TRANSACTION_DATE_2").toString());
			sqlSp.put("PARAMS", index++, "-1", inBag.get("AMOUNT_1").toString());
			sqlSp.put("PARAMS", index++, "-1", inBag.get("AMOUNT_2").toString());

			if (!inBag.get("MIC").toString().equals("")) {
				sqlGiris += "AND MCS.MIC=? ";
				sqlSp.put("PARAMS", index++, "-1", inBag.get("MIC").toString());
			}

			if (!inBag.get("ISIN").toString().equals("")) {
				sqlGiris += "AND ISNS.ISIN=? ";
				sqlSp.put("PARAMS", index++, "-1", inBag.get("ISIN").toString());
			}

			if (!inBag.get("ADD_DEF_CODE").toString().equals("")) {
				sqlGiris += "AND SAD.ADD_DEF_CODE=? ";
				sqlSp.put("PARAMS", index++, "-1", inBag.get("ADD_DEF_CODE").toString());
			}
			if (!inBag.get("DET_CLASS_CODE").toString().equals("")) {
				sqlGiris += "AND ISNS.DET_CLASS_CODE=? ";
				sqlSp.put("PARAMS", index++, "-1", inBag.get("DET_CLASS_CODE").toString());
			}

			if (inBag.get("RAPOR_SECENEGI").toString().equals("HESAPLAR ARASI")) {
				sqlGiris += "AND (AIM_1.OBJID<>AIM_2.OBJID OR AIM_1.OBJID IS NULL OR AIM_2.OBJID IS NULL) ";
			}
			if (inBag.get("RAPOR_SECENEGI").toString().equals("ALT HESAPLAR ARASI")) {
				sqlGiris += "AND AIM_1.OBJID=AIM_2.OBJID AND SA_1.OBJID<>SA_2.OBJID ";
			}

			if (!inBag.get("SELECTED_INST_CODES").toString().equals("")) {
				sqlGiris += "AND TRNS.INST_CODE_OID IN ('" + inBag.get("SELECTED_INST_CODES").toString().replaceAll(",", "','") + "') ";
			}

			sqlGiris += "AND MBRS_2.OBJID=? ";
			sqlGiris += "AND TRNS.TO_MBR_ID_OID=? ";
			sqlGiris += "AND TRNS.TO_CSD_ACC_ID_OID = ? ";

			sqlSp.put("PARAMS", index++, "-1", mbrIdOid);
			sqlSp.put("PARAMS", index++, "-1", mbrIdOid);
			sqlSp.put("PARAMS", index++, "-1", csdAccOid);
		}

		if (inBag.get("HAREKET_YONU").toString().equals("ÇIKIŞ") || inBag.get("HAREKET_YONU").toString().equals("HEPSİ")) {
			sqlCikis = "/* RP224 */ " +
					"SELECT " + sqlHintFrom + " " +
					"TO_CHAR(TRNS.TRANSACTION_DATE,'DD/MM/YYYY') HAREKET_TARIHI, " +
					"SUBSTR(TRNS.TRANSACTION_TIME,1,2)||':'||SUBSTR(TRNS.TRANSACTION_TIME,3,2)||':'||SUBSTR(TRNS.TRANSACTION_TIME,5,2) HAREKET_SAATI, "
					+
					"NVL(MBRS_1.MBR_ID,' ') GONDEREN_KURUM_KODU, " +
					"NVL(AIM_1.MBR_ACC_NO,' ') GONDEREN_HESAP_NO, " +
					"SA_1.SUB_ACC_CODE GONDEREN_ALT_HESAP_NO, " +
			        " ( select LISTAGG( case when inv.first_name is not null and inv.last_name is not null then inv.first_name || ' ' ||inv.last_name else  " +
			        " nvl(nvl(inv.title, inv.mersis_title), ' ') end , ', ') WITHIN GROUP (ORDER BY inv.creation_date)  " +
			        " from account_identities ai, investors inv where inv.OBJID = ai.REGISTRY_NO_OID and ai.record_status = 'A' and inv.record_status = 'A' " +
			        " and ai.CSD_ACC_ID_OID =AIM_1.CSD_ACC_ID_OID  group by ai.csd_acc_id_oid ) GONDEREN_AD_SOYAD_UNVAN," +
					"NVL(MBRS_2.MBR_ID,' ') ALAN_KURUM_KODU, " +
					"NVL(AIM_2.MBR_ACC_NO,' ') ALAN_HESAP_NO, " +
					"SA_2.SUB_ACC_CODE ALAN_ALT_HESAP_NO, " +
			        " ( select LISTAGG( case when inv.first_name is not null and inv.last_name is not null then inv.first_name || ' ' ||inv.last_name else  " +
			        " nvl(nvl(inv.title, inv.mersis_title), ' ') end , ', ') WITHIN GROUP (ORDER BY inv.creation_date)  " +
			        " from account_identities ai, investors inv where inv.OBJID = ai.REGISTRY_NO_OID and ai.record_status = 'A' and inv.record_status = 'A' " +
			        " and ai.CSD_ACC_ID_OID =AIM_2.CSD_ACC_ID_OID  group by ai.csd_acc_id_oid ) ALAN_AD_SOYAD_UNVAN," +
					"MCS.MIC MIC, " +
					"ISNS.ISIN ISIN, " +
					"SAD.ADD_DEF_CODE EK_TANIM, " +
					"IC.INST_CODE TALIMAT_KODU, " +
					"IC.INST_CODE_DESC TALIMAT_ACIKLAMASI, " +
					"TRNS.AMOUNT HAREKET_ADEDI, " +
					"MU.MBR_USERCODE GONDEREN_KULLANICI_KODU, " +
					"NVL(MU.FIRST_NAME,' ') GONDEREN_KULLANICI_ADI, " +
					"NVL(MU.LAST_NAME,' ') GONDEREN_KULLANICI_SOYADI, " +
					"TRNS.TRANSACTION_ID," +
					"TRNS.TRANSACTION_DATE, TRNS.TRANSACTION_TIME " +

			// rp224_02 ise burasi eklenecek
					(isRP224_02 ? ", DECODE (trns.transaction_date," +
							"TO_DATE(?,'YYYYMMDD'), DECODE ((SELECT sp.closing_price_s2 " +
							"FROM security_prices sp " +
							"WHERE trns.transaction_date -1 = sp.exch_price_date " +
							"AND trns.isin_mic_oid = sp.isin_mic_oid " +
							"AND sp.record_status = 'A'), " +
							"NULL, 0, " +
							"trns.amount * (SELECT sp.closing_price_s2 " +
							"FROM security_prices sp " +
							"WHERE trns.transaction_date -1 = sp.exch_price_date " +
							"AND trns.isin_mic_oid = sp.isin_mic_oid " +
							"AND sp.record_status = 'A') " +
							"), " +
							"DECODE ((SELECT sp.closing_price_s2 " +
							"FROM security_prices sp " +
							"WHERE trns.transaction_date = sp.exch_price_date " +
							"AND trns.isin_mic_oid = sp.isin_mic_oid " +
							"AND sp.record_status = 'A'), " +
							"NULL, 0, " +
							"trns.amount * (SELECT sp.closing_price_s2 " +
							"FROM security_prices sp " +
							"WHERE trns.transaction_date = sp.exch_price_date " +
							"AND trns.isin_mic_oid = sp.isin_mic_oid " +
							"AND sp.record_status = 'A') " +
							") " +
							") hareket_degeri " : "")
					+
					//

					"FROM " +
					"TRANSACTIONS TRNS, " +
					"ACCS_IN_MBRS AIM_1, " +
					"MEMBERS MBRS_1, " +
					"SUB_ACCOUNTS SA_1, " +
					"ACCS_IN_MBRS AIM_2, " +
					"MEMBERS MBRS_2, " +
					"SUB_ACCOUNTS SA_2, " +
					"ISINS_MICS IM, " +
					"MICS MCS, " +
					"ISINS ISNS, " +
					"SEC_ADDITIONAL_DEFS SAD, " +
					"INST_CODES IC, " +
					"MESSAGES MSGS, " +
					"MBR_USERS MU " +
					"WHERE TRNS.RECORD_STATUS='A'  " +
					"AND MBRS_1.RECORD_STATUS='A' " +
					"AND AIM_1.RECORD_STATUS='A' " +
					"AND SA_1.RECORD_STATUS='A' " +
					"AND MBRS_2.RECORD_STATUS(+)='A' " +
					"AND AIM_2.RECORD_STATUS(+)='A' " +
					"AND SA_2.RECORD_STATUS='A' " +
					"AND IM.RECORD_STATUS='A' " +
					"AND MCS.RECORD_STATUS='A' " +
					"AND ISNS.RECORD_STATUS='A' " +
					"AND SAD.RECORD_STATUS='A' " +
					"AND IC.RECORD_STATUS='A' " +
					"AND MSGS.RECORD_STATUS='A' " +
					"AND MU.RECORD_STATUS='A' " +
					"AND TRNS.FROM_CSD_ACC_ID_OID=AIM_1.CSD_ACC_ID_OID " +
					"AND TRNS.FROM_SUB_ACC_CODE_OID=SA_1.OBJID " +
					"AND AIM_1.MBR_ID_OID=MBRS_1.OBJID " +
					"AND TRNS.TO_CSD_ACC_ID_OID=AIM_2.CSD_ACC_ID_OID(+) " +
					"AND TRNS.TO_SUB_ACC_CODE_OID=SA_2.OBJID " +
					"AND AIM_2.MBR_ID_OID=MBRS_2.OBJID(+) " +
					"AND TRNS.ISIN_MIC_OID=IM.OBJID " +
					"AND IM.MIC_OID=MCS.OBJID " +
					"AND IM.ISIN_OID=ISNS.OBJID " +
					"AND TRNS.ADD_DEF_CODE_OID=SAD.OBJID " +
					"AND TRNS.INST_CODE_OID=IC.OBJID " +
					"AND TRNS.MSG_ID_OID=MSGS.OBJID " +
					"AND MSGS.SDR_USERCODE_OID=MU.OBJID " +
					"AND TRNS.TRANSACTION_DATE>=TO_DATE(?,'YYYYMMDD') " +
					"AND TRNS.TRANSACTION_DATE<=TO_DATE(?,'YYYYMMDD') " +
					"AND TRNS.INST_AMOUNT>=? " +
					"AND TRNS.INST_AMOUNT<=? ";

			if (isRP224_02)
				sqlSp.put("PARAMS", index++, "-1", todayStr);

			sqlSp.put("PARAMS", index++, "-1", inBag.get("TRANSACTION_DATE_1").toString());
			sqlSp.put("PARAMS", index++, "-1", inBag.get("TRANSACTION_DATE_2").toString());
			sqlSp.put("PARAMS", index++, "-1", inBag.get("AMOUNT_1").toString());
			sqlSp.put("PARAMS", index++, "-1", inBag.get("AMOUNT_2").toString());

			if (!inBag.get("MIC").toString().equals("")) {
				sqlCikis += "AND MCS.MIC=? ";
				sqlSp.put("PARAMS", index++, "-1", inBag.get("MIC").toString());
			}
			if (!inBag.get("ISIN").toString().equals("")) {
				sqlCikis += "AND ISNS.ISIN=? ";
				sqlSp.put("PARAMS", index++, "-1", inBag.get("ISIN").toString());
			}
			if (!inBag.get("ADD_DEF_CODE").toString().equals("")) {
				sqlCikis += "AND SAD.ADD_DEF_CODE=? ";
				sqlSp.put("PARAMS", index++, "-1", inBag.get("ADD_DEF_CODE").toString());
			}
			if (!inBag.get("DET_CLASS_CODE").toString().equals("")) {
				sqlCikis += "AND ISNS.DET_CLASS_CODE=? ";
				sqlSp.put("PARAMS", index++, "-1", inBag.get("DET_CLASS_CODE").toString());
			}

			if (inBag.get("RAPOR_SECENEGI").toString().equals("HESAPLAR ARASI")) {
				sqlCikis += "AND (AIM_1.OBJID<>AIM_2.OBJID OR AIM_1.OBJID IS NULL OR AIM_2.OBJID IS NULL) ";
			}
			if (inBag.get("RAPOR_SECENEGI").toString().equals("ALT HESAPLAR ARASI")) {
				sqlCikis += "AND AIM_1.OBJID=AIM_2.OBJID AND SA_1.OBJID<>SA_2.OBJID ";
			}

			if (!inBag.get("SELECTED_INST_CODES").toString().equals("")) {
				sqlCikis += "AND TRNS.INST_CODE_OID IN ('" + inBag.get("SELECTED_INST_CODES").toString().replaceAll(",", "','") + "') ";
			}

			sqlCikis += "AND MBRS_1.OBJID=? ";
			sqlCikis += "AND TRNS.FROM_MBR_ID_OID=? ";
			sqlCikis += "AND TRNS.FROM_CSD_ACC_ID_OID = ? ";

			sqlSp.put("PARAMS", index++, "-1", mbrIdOid);
			sqlSp.put("PARAMS", index++, "-1", mbrIdOid);
			sqlSp.put("PARAMS", index++, "-1", csdAccOid);

		}

		if (inBag.get("HAREKET_YONU").toString().equals("GİRİŞ"))
			sqlStr = sqlGiris;
		else if (inBag.get("HAREKET_YONU").toString().equals("ÇIKIŞ"))
			sqlStr = sqlCikis;
		else
			sqlStr = sqlGiris + " UNION " + sqlCikis;

		sqlStr += "ORDER BY " +
				"TRANSACTION_DATE, " +
				"TRANSACTION_TIME, " +
				"GONDEREN_KURUM_KODU, " +
				"GONDEREN_HESAP_NO ";

		sqlSp.put("SQL_STR", sqlStr);

		return sqlSp;
	}

	private static SP generateDWSqlString(SP inBag, String mbrIdOid, String csdAccOid) throws CSException, KSPException {
		SP sqlSp = new SP();

		String sqlGiris = "";
		String sqlCikis = "";
		String sqlStr = "";

		String sqlHintTo = CacheUtil.getGeneralParamByKeyCode("INSTRUCTION_RP224_DW_TO_HINT", "").getKeyValue();
		String sqlHintFrom = CacheUtil.getGeneralParamByKeyCode("INSTRUCTION_RP224_DW_FROM_HINT", "").getKeyValue();

		int index = 0;

		boolean isRP224_02 = inBag.get("REPORT_NAME").toString().equals("RP224_02");

		if (inBag.get("HAREKET_YONU").toString().equals("ÇIKIŞ") || inBag.get("HAREKET_YONU").toString().equals("HEPSİ")) {
			// " /*RP224*/ " +
			sqlCikis = "SELECT " + sqlHintFrom + " " +
					"TO_CHAR(to_date (t.date_oid, 'YYYYMMDD'),'DD/MM/YYYY') HAREKET_TARIHI, " +
					"SUBSTR(T.TRANSACTION_TIME,1,2)||':'||SUBSTR(T.TRANSACTION_TIME,3,2)||':'||SUBSTR(T.TRANSACTION_TIME,5,2) HAREKET_SAATI, " +
					"CASE WHEN A1.ACC_OID='X' THEN NULL ELSE A1.MBR_ID END GONDEREN_KURUM_KODU, " +
					"CASE WHEN A1.ACC_OID='X' THEN NULL ELSE A1.MBR_ACC_NO END GONDEREN_HESAP_NO, " +
					"CASE WHEN A1.ACC_OID='X' THEN NULL ELSE T.FROM_SUB_ACC_CODE END GONDEREN_ALT_HESAP_NO, " +
					"CASE WHEN A1.ACC_OID='X' THEN NULL ELSE A1.ACC_TITLE END GONDEREN_AD_SOYAD_UNVAN, " +
					"CASE WHEN A2.ACC_OID='X' THEN NULL ELSE A2.MBR_ID END ALAN_KURUM_KODU, " +
					"CASE WHEN A2.ACC_OID='X' THEN NULL ELSE A2.MBR_ACC_NO END ALAN_HESAP_NO, " +
					"CASE WHEN A2.ACC_OID='X' THEN NULL ELSE T.TO_SUB_ACC_CODE END ALAN_ALT_HESAP_NO, " +
					"CASE WHEN A2.ACC_OID='X' THEN NULL ELSE A2.ACC_TITLE END ALAN_AD_SOYAD_UNVAN, " +
					"IM.MIC MIC, IM.ISIN ISIN, SAD.ADD_DEF_CODE EK_TANIM, " +
					"I.INST_CODE TALIMAT_KODU, I.INST_CODE_DESC TALIMAT_ACIKLAMASI, " +
					"T.TRNS_AMOUNT HAREKET_ADEDI, " +
					"M.MBR_USER_CODE GONDEREN_KULLANICI_KODU, " +
					"M.MBR_USER_FIRST_NAME  GONDEREN_KULLANICI_ADI, " +
					"M.MBR_USER_LAST_NAME  GONDEREN_KULLANICI_SOYADI, " +
					"T.TRANSACTION_ID, " +
					"T.date_oid TRANSACTION_DATE " +

					(isRP224_02 ? ", " +
							"T.TRNS_AMOUNT * T.RP_CLOSING_PRICE_S2 HAREKET_DEGERI " : "")
					+

					"FROM VERA.TRANSACTIONS T, " +
					"VERA.INST_CODES I, " +
					"VERA.MBR_USERS M, " +
					"VERA.ACCOUNTS A1, " +
					"VERA.ACCOUNTS A2, " +
					"VERA.ISINS_MICS IM, " +
					"VERA.SEC_ADDITIONAL_DEFS SAD " +

					"WHERE " +

					"T.DATE_OID BETWEEN ? AND ? " +
					"AND T.TRNS_AMOUNT >= ? " +
					"AND T.TRNS_AMOUNT <= ? " +

					"AND I.RECORD_STATUS  = 'A' " +
					"AND M.RECORD_STATUS  = 'A' " +
					"AND A1.RECORD_STATUS = 'A' " +
					"AND A2.RECORD_STATUS = 'A' " +
					"AND IM.RECORD_STATUS = 'A' " +
					"AND T.RECORD_STATUS  =	'A' " +
					"AND SAD.RECORD_STATUS=	'A' " +
					"AND NVL(TRANSACTION_STAT,'X')<>'I' " +

					"AND T.INST_CODE_OID = I.INST_CODE_OID " +
					"AND T.SDR_USER_OID = M.MBR_USER_OID " +
					"AND T.FROM_ACC_OID = A1.ACC_OID " +
					"AND T.TO_ACC_OID = A2.ACC_OID " +
					"AND T.ISIN_MIC_OID= IM.ISIN_MIC_OID " +
					"AND T.ADD_DEF_OID=SAD.ADD_DEF_OID ";

			sqlSp.put("PARAMS", index++, "-1", inBag.get("TRANSACTION_DATE_1").toString());
			sqlSp.put("PARAMS", index++, "-1", inBag.get("TRANSACTION_DATE_2").toString());
			sqlSp.put("PARAMS", index++, "-1", inBag.get("AMOUNT_1").toString());
			sqlSp.put("PARAMS", index++, "-1", inBag.get("AMOUNT_2").toString());

			// hesap no girilirse
			if (!csdAccOid.equals("")) {
				sqlCikis += "AND A1.ACC_OID = ? ";
				sqlSp.put("PARAMS", index++, "-1", csdAccOid);
			}

			if (!inBag.get("DET_CLASS_CODE").toString().equals("")) {
				sqlCikis += "AND IM.SEC_TYPE_CODE = ? ";
				sqlSp.put("PARAMS", index++, "-1", inBag.getAsString("DET_CLASS_CODE"));
			}

			if (!inBag.get("MIC").toString().equals("")) {

				sqlCikis += "AND IM.MIC= ? ";
				sqlSp.put("PARAMS", index++, "-1", inBag.getAsString("MIC"));
			}

			if (!inBag.get("ISIN").toString().equals("")) {
				sqlCikis += "AND IM.ISIN = ? ";
				sqlSp.put("PARAMS", index++, "-1", inBag.getAsString("ISIN"));
			}

			if (!inBag.get("ADD_DEF_CODE").toString().equals("")) {
				sqlCikis += "AND SAD.ADD_DEF_CODE =? ";
				sqlSp.put("PARAMS", index++, "-1", inBag.getAsString("ADD_DEF_CODE"));
			}

			// hareket bilgisi girilirse objid
			if (!inBag.get("SELECTED_INST_CODES").toString().equals("")) {
				sqlCikis += "AND  T.INST_CODE_OID IN ('" + inBag.get("SELECTED_INST_CODES").toString().replaceAll(",", "','") + "') ";
			}

			if (inBag.get("RAPOR_SECENEGI").toString().equals("HESAPLAR ARASI")) {
				sqlCikis += "AND T.IN_ACC_FLG = 'N' ";
			}

			if (inBag.get("RAPOR_SECENEGI").toString().equals("ALT HESAPLAR ARASI")) {
				sqlCikis += "AND T.IN_ACC_FLG = 'Y' ";
			}

		}

		if (inBag.get("HAREKET_YONU").toString().equals("GİRİŞ") || inBag.get("HAREKET_YONU").toString().equals("HEPSİ")) {
			sqlGiris = "SELECT " + sqlHintTo + " " +
					"TO_CHAR(to_date (t.date_oid, 'YYYYMMDD'),'DD/MM/YYYY') HAREKET_TARIHI, " +
					"SUBSTR(T.TRANSACTION_TIME,1,2)||':'||SUBSTR(T.TRANSACTION_TIME,3,2)||':'||SUBSTR(T.TRANSACTION_TIME,5,2) HAREKET_SAATI, " +
					"CASE WHEN A1.ACC_OID='X' THEN NULL ELSE A1.MBR_ID END GONDEREN_KURUM_KODU, " +
					"CASE WHEN A1.ACC_OID='X' THEN NULL ELSE A1.MBR_ACC_NO END GONDEREN_HESAP_NO, " +
					"CASE WHEN A1.ACC_OID='X' THEN NULL ELSE T.FROM_SUB_ACC_CODE END GONDEREN_ALT_HESAP_NO, " +
					"CASE WHEN A1.ACC_OID='X' THEN NULL ELSE A1.ACC_TITLE END GONDEREN_AD_SOYAD_UNVAN, " +
					"CASE WHEN A2.ACC_OID='X' THEN NULL ELSE A2.MBR_ID END ALAN_KURUM_KODU, " +
					"CASE WHEN A2.ACC_OID='X' THEN NULL ELSE A2.MBR_ACC_NO END ALAN_HESAP_NO, " +
					"CASE WHEN A2.ACC_OID='X' THEN NULL ELSE T.TO_SUB_ACC_CODE END ALAN_ALT_HESAP_NO, " +
					"CASE WHEN A2.ACC_OID='X' THEN NULL ELSE A2.ACC_TITLE END ALAN_AD_SOYAD_UNVAN, " +
					"IM.MIC MIC, IM.ISIN ISIN, SAD.ADD_DEF_CODE EK_TANIM, " +
					"I.INST_CODE TALIMAT_KODU, I.INST_CODE_DESC TALIMAT_ACIKLAMASI, " +
					"T.TRNS_AMOUNT HAREKET_ADEDI, " +
					"M.MBR_USER_CODE GONDEREN_KULLANICI_KODU," +
					"M.MBR_USER_FIRST_NAME  GONDEREN_KULLANICI_ADI, " +
					"M.MBR_USER_LAST_NAME  GONDEREN_KULLANICI_SOYADI, " +
					"T.TRANSACTION_ID, " +
					"T.date_oid TRANSACTION_DATE " +

			// rp224_02 ise burasi eklenecek
					(isRP224_02 ? ", " +
							"T.TRNS_AMOUNT * T.RP_CLOSING_PRICE_S2 HAREKET_DEGERI " : "")
					+

					" FROM VERA.TRANSACTIONS T, " +
					"VERA.INST_CODES I, " +
					"VERA.MBR_USERS M, " +
					"VERA.ACCOUNTS A1, " +
					"VERA.ACCOUNTS A2, " +
					"VERA.ISINS_MICS IM, " +
					"VERA.SEC_ADDITIONAL_DEFS SAD " +

					"WHERE " +
					"T.DATE_OID BETWEEN ? AND ? " +
					"AND T.TRNS_AMOUNT >= ? " +
					"AND T.TRNS_AMOUNT <= ? ";

			sqlGiris += "AND I.RECORD_STATUS = 'A' " +
					"AND M.RECORD_STATUS = 'A' " +
					"AND A1.RECORD_STATUS = 'A' " +
					"AND A2.RECORD_STATUS = 'A' " +
					"AND IM.RECORD_STATUS='A' " +
					"AND T.RECORD_STATUS='A' " +
					"AND SAD.RECORD_STATUS=	'A' " +
					"AND NVL(TRANSACTION_STAT,'X')<>'I' " +

					"AND T.INST_CODE_OID = I.INST_CODE_OID " +
					"AND T.SDR_USER_OID = M.MBR_USER_OID " +
					"AND T.FROM_ACC_OID = A1.ACC_OID " +
					"AND T.TO_ACC_OID = A2.ACC_OID " +
					"AND T.ISIN_MIC_OID=IM.ISIN_MIC_OID " +
					"AND T.ADD_DEF_OID=SAD.ADD_DEF_OID ";

			sqlSp.put("PARAMS", index++, "-1", inBag.get("TRANSACTION_DATE_1").toString());
			sqlSp.put("PARAMS", index++, "-1", inBag.get("TRANSACTION_DATE_2").toString());
			sqlSp.put("PARAMS", index++, "-1", inBag.get("AMOUNT_1").toString());
			sqlSp.put("PARAMS", index++, "-1", inBag.get("AMOUNT_2").toString());

			if (!csdAccOid.equals("")) {
				// hesap no girilirse
				sqlGiris += "AND A2.ACC_OID = ? ";
				sqlSp.put("PARAMS", index++, "-1", csdAccOid);
			}

			if (!inBag.get("DET_CLASS_CODE").toString().equals("")) {
				sqlGiris += "AND IM.SEC_TYPE_CODE = ? ";
				sqlSp.put("PARAMS", index++, "-1", inBag.getAsString("DET_CLASS_CODE"));
			}

			if (!inBag.get("MIC").toString().equals("")) {
				sqlGiris += "AND IM.MIC= ? ";
				sqlSp.put("PARAMS", index++, "-1", inBag.getAsString("MIC"));
			}

			if (!inBag.get("ISIN").toString().equals("")) {
				sqlGiris += "AND IM.ISIN = ? ";
				sqlSp.put("PARAMS", index++, "-1", inBag.getAsString("ISIN"));
			}

			if (!inBag.get("ADD_DEF_CODE").toString().equals("")) {
				sqlGiris += "AND SAD.ADD_DEF_CODE =? ";
				sqlSp.put("PARAMS", index++, "-1", inBag.getAsString("ADD_DEF_CODE"));
			}

			// hareket bilgisi girilirse objid
			if (!inBag.get("SELECTED_INST_CODES").toString().equals("")) {
				sqlGiris += "AND  T.INST_CODE_OID IN ('" + inBag.get("SELECTED_INST_CODES").toString().replaceAll(",", "','") + "') ";
			}

			if (inBag.get("RAPOR_SECENEGI").toString().equals("HESAPLAR ARASI")) {
				sqlGiris += "AND T.IN_ACC_FLG = 'N' ";
			}

			if (inBag.get("RAPOR_SECENEGI").toString().equals("ALT HESAPLAR ARASI")) {
				sqlGiris += "AND T.IN_ACC_FLG = 'Y' ";
			}

		}

		if (inBag.get("HAREKET_YONU").toString().equals("GİRİŞ"))
			sqlStr = sqlGiris;
		else if (inBag.get("HAREKET_YONU").toString().equals("ÇIKIŞ"))
			sqlStr = sqlCikis;
		else
			sqlStr = sqlGiris + " UNION " + sqlCikis;

		sqlStr += "ORDER BY HAREKET_TARIHI, " +
				"HAREKET_SAATI, " +
				"GONDEREN_KURUM_KODU, " +
				"GONDEREN_HESAP_NO, " +
				"GONDEREN_ALT_HESAP_NO, " +
				"ALAN_KURUM_KODU, " +
				"ALAN_HESAP_NO, " +
				"ALAN_ALT_HESAP_NO , " +
				"MIC, " +
				"ISIN, " +
				"EK_TANIM, " +
				"TALIMAT_KODU, " +
				"TALIMAT_ACIKLAMASI, " +
				"HAREKET_ADEDI ";

		sqlSp.put("SQL_STR", sqlStr);

		return sqlSp;
	}

	@MksService(serviceName = MksServiceEnum.SERVICE_GET_DATA_SOURCE)
	public SP getRP224DataSource(SP spin)
			throws KSPException {
		SP spout = new SP();
		try {
			MKKDateTime today = new MKKDateTime(true);
			MKKDateTime date = new MKKDateTime(spin.getAsString("TRANSACTION_DATE_2"));
			boolean zipReport = spin.existsKey("FROM") && spin.get("FROM").toString().equals(KSPConstants.ZIP_FLAG);
			if(MKKDateTimeUtil.isEqualsDate(today, date))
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