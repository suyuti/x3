/*
 * Created on 30.Haz.2004
 *
 * To change the template for this generated file go to
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.instruction.presentation.aurora;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.JdbcUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

/**
 * Java class to produce the report SQL for RP085 report.
 * 
 * @author bzkaracol, seren
 *
 */
public class RP085 extends AbstractReport {

	public SP generateSQLString(CSBag inBag) throws CSException, KSPException {
		SP sqlSp = new SP();
		String strInstCodes = "";
		String sqlGiris = "";
		String sqlCikis = "";
		String sqlStr = "";
		int index = 0;

		// Hesap, Uye ve Yatirimci kontrolleri
		checkCommonControls(inBag);

		if (inBag.get("GIRIS").toString().equals("1") || inBag.get("GIRIS_CIKIS").toString().equals("1")) {
			sqlGiris = "/* RP085 */ " +
					"SELECT " +
					"TO_CHAR(TRNS.TRANSACTION_DATE,'DD/MM/YYYY') HAREKET_TARIHI, " +
					"SUBSTR(TRNS.TRANSACTION_TIME,1,2)||':'||SUBSTR(TRNS.TRANSACTION_TIME,3,2)||':'||SUBSTR(TRNS.TRANSACTION_TIME,5,2) HAREKET_SAATI, "
					+
					"NVL(MBRS_1.MBR_ID,' ') GONDEREN_KURUM_KODU, " +
					"NVL(AIM_1.MBR_ACC_NO,' ') GONDEREN_HESAP_NO, " +
					"SA_1.SUB_ACC_CODE GONDEREN_ALT_HESAP_NO, " +
					"NVL(MBRS_2.MBR_ID,' ') ALAN_KURUM_KODU, " +
					"NVL(AIM_2.MBR_ACC_NO,' ') ALAN_HESAP_NO, " +
					"SA_2.SUB_ACC_CODE ALAN_ALT_HESAP_NO, " +
					"MCS.MIC MIC, " +
					"ISNS.ISIN ISIN, " +
					"SAD.ADD_DEF_CODE EK_TANIM, " +
					"IC.INST_CODE TALIMAT_KODU, " +
					"IC.INST_CODE_DESC TALIMAT_ACIKLAMASI, " +
					"TRNS.AMOUNT HAREKET_ADEDI, " +
					"DECODE(MT.MSG_TYPE, 'XB', 'BATCHUSER', MU.MBR_USERCODE) GONDEREN_KULLANICI_KODU, " +
					"DECODE(MT.MSG_TYPE, 'XB', 'SYSTEM_BATCH_USER', MU.FIRST_NAME) GONDEREN_KULLANICI_ADI, " + 
					"DECODE(MT.MSG_TYPE, 'XB', 'SYSTEM_BATCH_USER', MU.LAST_NAME) GONDEREN_KULLANICI_SOYADI, " +
					"TRNS.TRANSACTION_ID, " +
					"TRNS.TRANSACTION_DATE HAREKET_TARIHI_TAR " +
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
					"MBR_USERS MU, " + 
					"MSG_TYPES MT, ";
			if (existsInCSBagAndNotBlank(inBag, "MBR_CLASS_CODE"))
				sqlGiris += "MEMBER_CLASSES MC_2, ";
			if (existsInCSBagAndNotBlank(inBag, "REGISTRY_NO"))
				sqlGiris += "ACCOUNT_IDENTITIES AI, ";
			sqlGiris = sqlGiris.substring(0, sqlGiris.length() - 2) + " ";
			sqlGiris += "WHERE TRNS.RECORD_STATUS='A'  " +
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
					"AND MT.RECORD_STATUS = 'A' ";
			if (existsInCSBagAndNotBlank(inBag, "MBR_CLASS_CODE"))
				sqlGiris += "AND MC_2.RECORD_STATUS='A' ";
			if (existsInCSBagAndNotBlank(inBag, "REGISTRY_NO"))
				sqlGiris += "AND AI.RECORD_STATUS='A' ";

			sqlGiris += "AND TRNS.FROM_CSD_ACC_ID_OID=AIM_1.CSD_ACC_ID_OID(+) " +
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
					"AND MT.OBJID = MSGS.MSG_TYPE_OID " +
					"AND TRNS.TRANSACTION_DATE>=TO_DATE(?,'YYYYMMDD') " +
					"AND TRNS.TRANSACTION_DATE<=TO_DATE(?,'YYYYMMDD') " +
					"AND TRNS.INST_AMOUNT>=? " +
					"AND TRNS.INST_AMOUNT<=? ";

			sqlSp.put("PARAMS", index++, "-1", inBag.get("TRANSACTION_DATE_1").toString());
			sqlSp.put("PARAMS", index++, "-1", inBag.get("TRANSACTION_DATE_2").toString());
			sqlSp.put("PARAMS", index++, "-1", inBag.get("AMOUNT_1").toString());
			sqlSp.put("PARAMS", index++, "-1", inBag.get("AMOUNT_2").toString());

			if (existsInCSBagAndNotBlank(inBag, "MIC")) {
				sqlGiris += "AND MCS.MIC=? ";
				sqlSp.put("PARAMS", index++, "-1", inBag.get("MIC").toString());
			}

			if (existsInCSBagAndNotBlank(inBag, "ISIN")) {
				sqlGiris += "AND ISNS.ISIN=? ";
				sqlSp.put("PARAMS", index++, "-1", inBag.get("ISIN").toString());
			}
			if (existsInCSBagAndNotBlank(inBag, "ADD_DEF_CODE")) {
				sqlGiris += "AND SAD.ADD_DEF_CODE=? ";
				sqlSp.put("PARAMS", index++, "-1", inBag.get("ADD_DEF_CODE").toString());
			}
			if (existsInCSBagAndNotBlank(inBag, "DET_CLASS_CODE")) {
				sqlGiris += "AND ISNS.DET_CLASS_CODE=? ";
				sqlSp.put("PARAMS", index++, "-1", inBag.get("DET_CLASS_CODE").toString());
			}
			if (existsInCSBagAndNotBlank(inBag, "MBR_CLASS_CODE")) {
				sqlGiris += "AND MBRS_2.MBR_CLASS_CODE_OID=MC_2.OBJID ";
			}
			if (inBag.get("HESAPLAR_ARASI").toString().equals("1")) {
				sqlGiris += "AND (AIM_1.OBJID<>AIM_2.OBJID OR AIM_1.OBJID IS NULL OR AIM_2.OBJID IS NULL) ";
			}
			if (inBag.get("ALT_HESAPLAR_ARASI").toString().equals("1")) {
				sqlGiris += "AND AIM_1.OBJID=AIM_2.OBJID AND SA_1.OBJID<>SA_2.OBJID ";
			}

			if (existsInCSBagAndNotBlank(inBag, "SELECTED_INST_CODES")) {
				String instCodes[] = inBag.get("SELECTED_INST_CODES").toString().split(",");
				StringBuilder sb = new StringBuilder("");
				for (int i = 0; i < instCodes.length; i++) {
					sb.append("'" + instCodes[i] + "',");
				}
				strInstCodes = StringUtils.removeEnd(sb.toString(), ",");
				sqlGiris += "AND TRNS.INST_CODE_OID IN (" + strInstCodes + ") ";
			}
			strInstCodes = "";
			if (existsInCSBagAndNotBlank(inBag, "MBR_OID")) {
				sqlGiris += "AND MBRS_2.OBJID=? ";
				sqlGiris += "AND TRNS.TO_MBR_ID_OID=? ";
				sqlSp.put("PARAMS", index++, "-1", inBag.get("MBR_OID").toString());
				sqlSp.put("PARAMS", index++, "-1", inBag.get("MBR_OID").toString());
			}
			if (existsInCSBagAndNotBlank(inBag, "REGISTRY_NO")) {
				sqlGiris += "AND AI.CSD_ACC_ID_OID = TRNS.TO_CSD_ACC_ID_OID ";
				sqlGiris += "AND AI.REGISTRY_NO_OID = ? ";
				sqlSp.put("PARAMS", index++, "-1", inBag.get("INV_OID").toString());
			}
			if (existsInCSBagAndNotBlank(inBag, "MBR_CLASS_CODE")) {
				sqlGiris += "AND MC_2.MBR_CLASS_CODE=? ";
				sqlSp.put("PARAMS", index++, "-1", inBag.get("MBR_CLASS_CODE").toString());
			}
			if (existsInCSBagAndNotBlank(inBag, "MBR_ACC_NO")) {
				sqlGiris += "AND TRNS.TO_CSD_ACC_ID_OID = ? ";
				sqlSp.put("PARAMS", index++, "-1", inBag.get("CSD_ACC_OID").toString());
			}
		}
		if (inBag.get("CIKIS").toString().equals("1") || inBag.get("GIRIS_CIKIS").toString().equals("1")) {
			sqlCikis = "/* RP085 */ " +
					"SELECT " +
					"TO_CHAR(TRNS.TRANSACTION_DATE,'DD/MM/YYYY') HAREKET_TARIHI, " +
					"SUBSTR(TRNS.TRANSACTION_TIME,1,2)||':'||SUBSTR(TRNS.TRANSACTION_TIME,3,2)||':'||SUBSTR(TRNS.TRANSACTION_TIME,5,2) HAREKET_SAATI, "
					+
					"NVL(MBRS_1.MBR_ID,' ') GONDEREN_KURUM_KODU, " +
					"NVL(AIM_1.MBR_ACC_NO,' ') GONDEREN_HESAP_NO, " +
					"SA_1.SUB_ACC_CODE GONDEREN_ALT_HESAP_NO, " +
					"NVL(MBRS_2.MBR_ID,' ') ALAN_KURUM_KODU, " +
					"NVL(AIM_2.MBR_ACC_NO,' ') ALAN_HESAP_NO, " +
					"SA_2.SUB_ACC_CODE ALAN_ALT_HESAP_NO, " +
					"MCS.MIC MIC, " +
					"ISNS.ISIN ISIN, " +
					"SAD.ADD_DEF_CODE EK_TANIM, " +
					"IC.INST_CODE TALIMAT_KODU, " +
					"IC.INST_CODE_DESC TALIMAT_ACIKLAMASI, " +
					"TRNS.AMOUNT HAREKET_ADEDI, " +
					"DECODE(MT.MSG_TYPE, 'XB', 'BATCHUSER', MU.MBR_USERCODE) GONDEREN_KULLANICI_KODU, " +
					"DECODE(MT.MSG_TYPE, 'XB', 'SYSTEM_BATCH_USER', MU.FIRST_NAME) GONDEREN_KULLANICI_ADI, " + 
					"DECODE(MT.MSG_TYPE, 'XB', 'SYSTEM_BATCH_USER', MU.LAST_NAME) GONDEREN_KULLANICI_SOYADI, " +
					"TRNS.TRANSACTION_ID, " +
					"TRNS.TRANSACTION_DATE HAREKET_TARIHI_TAR " +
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
					"MBR_USERS MU, " + 
					"MSG_TYPES MT, ";
			if (existsInCSBagAndNotBlank(inBag, "MBR_CLASS_CODE")) {
				sqlCikis += "MEMBER_CLASSES MC_1, ";
			}
			if (existsInCSBagAndNotBlank(inBag, "REGISTRY_NO")) {
				sqlCikis += "ACCOUNT_IDENTITIES AI, ";
			}
			sqlCikis = sqlCikis.substring(0, sqlCikis.length() - 2) + " ";
			sqlCikis += "WHERE TRNS.RECORD_STATUS='A'  " +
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
					"AND MT.RECORD_STATUS = 'A' ";
			if (existsInCSBagAndNotBlank(inBag, "MBR_CLASS_CODE"))
				sqlCikis += "AND MC_1.RECORD_STATUS='A' ";
			if (existsInCSBagAndNotBlank(inBag, "REGISTRY_NO"))
				sqlCikis += "AND AI.RECORD_STATUS='A' ";

			sqlCikis += "AND TRNS.FROM_CSD_ACC_ID_OID=AIM_1.CSD_ACC_ID_OID " +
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
					"AND MT.OBJID = MSGS.MSG_TYPE_OID " +
					"AND TRNS.TRANSACTION_DATE>=TO_DATE(?,'YYYYMMDD') " +
					"AND TRNS.TRANSACTION_DATE<=TO_DATE(?,'YYYYMMDD') " +
					"AND TRNS.INST_AMOUNT>=? " +
					"AND TRNS.INST_AMOUNT<=? ";

			sqlSp.put("PARAMS", index++, "-1", inBag.get("TRANSACTION_DATE_1").toString());
			sqlSp.put("PARAMS", index++, "-1", inBag.get("TRANSACTION_DATE_2").toString());
			sqlSp.put("PARAMS", index++, "-1", inBag.get("AMOUNT_1").toString());
			sqlSp.put("PARAMS", index++, "-1", inBag.get("AMOUNT_2").toString());

			if (existsInCSBagAndNotBlank(inBag, "MIC")) {
				sqlCikis += "AND MCS.MIC=? ";
				sqlSp.put("PARAMS", index++, "-1", inBag.get("MIC").toString());
			}
			if (existsInCSBagAndNotBlank(inBag, "ISIN")) {
				sqlCikis += "AND ISNS.ISIN=? ";
				sqlSp.put("PARAMS", index++, "-1", inBag.get("ISIN").toString());
			}
			if (existsInCSBagAndNotBlank(inBag, "ADD_DEF_CODE")) {
				sqlCikis += "AND SAD.ADD_DEF_CODE=? ";
				sqlSp.put("PARAMS", index++, "-1", inBag.get("ADD_DEF_CODE").toString());
			}
			if (existsInCSBagAndNotBlank(inBag, "DET_CLASS_CODE")) {
				sqlCikis += "AND ISNS.DET_CLASS_CODE=? ";
				sqlSp.put("PARAMS", index++, "-1", inBag.get("DET_CLASS_CODE").toString());
			}

			if (existsInCSBagAndNotBlank(inBag, "MBR_CLASS_CODE")) {
				sqlCikis += "AND MBRS_1.MBR_CLASS_CODE_OID=MC_1.OBJID ";
			}
			if (inBag.get("HESAPLAR_ARASI").toString().equals("1")) {
				sqlCikis += "AND (AIM_1.OBJID<>AIM_2.OBJID OR AIM_1.OBJID IS NULL OR AIM_2.OBJID IS NULL) ";
			}
			if (inBag.get("ALT_HESAPLAR_ARASI").toString().equals("1")) {
				sqlCikis += "AND AIM_1.OBJID=AIM_2.OBJID AND SA_1.OBJID<>SA_2.OBJID ";
			}

			if (existsInCSBagAndNotBlank(inBag, "SELECTED_INST_CODES")) {
				String instCodes[] = inBag.get("SELECTED_INST_CODES").toString().split(",");
				StringBuilder sb = new StringBuilder("");
				for (int i = 0; i < instCodes.length; i++) {
					sb.append("'" + instCodes[i] + "',");
				}
				strInstCodes = StringUtils.removeEnd(sb.toString(), ",");
				sqlCikis += "AND TRNS.INST_CODE_OID IN (" + strInstCodes + ") ";
			}
			strInstCodes = "";
			if (existsInCSBagAndNotBlank(inBag, "MBR_OID")) {
				sqlCikis += "AND MBRS_1.OBJID=? ";
				sqlCikis += "AND TRNS.FROM_MBR_ID_OID=? ";
				sqlSp.put("PARAMS", index++, "-1", inBag.get("MBR_OID").toString());
				sqlSp.put("PARAMS", index++, "-1", inBag.get("MBR_OID").toString());
			}
			if (existsInCSBagAndNotBlank(inBag, "REGISTRY_NO")) {
				sqlCikis += "AND AI.CSD_ACC_ID_OID = TRNS.FROM_CSD_ACC_ID_OID ";
				sqlCikis += "AND AI.REGISTRY_NO_OID = ? ";
				sqlSp.put("PARAMS", index++, "-1", inBag.get("INV_OID").toString());
			}
			if (existsInCSBagAndNotBlank(inBag, "MBR_CLASS_CODE")) {
				sqlCikis += "AND MC_1.MBR_CLASS_CODE=? ";
				sqlSp.put("PARAMS", index++, "-1", inBag.get("MBR_CLASS_CODE").toString());
			}
			if (existsInCSBagAndNotBlank(inBag, "MBR_ACC_NO")) {
				sqlCikis += "AND TRNS.FROM_CSD_ACC_ID_OID = ? ";
				sqlSp.put("PARAMS", index++, "-1", inBag.get("CSD_ACC_OID").toString());
			}

		}

		if (inBag.get("GIRIS").toString().equals("1"))
			sqlStr = sqlGiris;
		else if (inBag.get("CIKIS").toString().equals("1"))
			sqlStr = sqlCikis;
		else if (inBag.get("GIRIS_CIKIS").toString().equals("1"))
			sqlStr = sqlGiris + " UNION " + sqlCikis;

		sqlStr += "ORDER BY " +
				"HAREKET_TARIHI_TAR, " +
				"HAREKET_SAATI, " +
				"GONDEREN_KURUM_KODU, " +
				"GONDEREN_HESAP_NO, " +
				"GONDEREN_ALT_HESAP_NO, " +
				"ALAN_KURUM_KODU, " +
				"ALAN_HESAP_NO, " +
				"ALAN_ALT_HESAP_NO, " +
				"MIC, " +
				"ISIN, " +
				"EK_TANIM, " +
				"TALIMAT_KODU, " +
				"TALIMAT_ACIKLAMASI, " +
				"HAREKET_ADEDI ";

		sqlSp.put("SQL_STR", sqlStr);

		return sqlSp;
	}

	/**
	 * AURORA SERVICE NAME: RPT_REPORT_RP085_GET_INST_CODES
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.RPT_REPORT_RP085_GET_INST_CODES, messagePurpose = AuroraPurposeEnum.PURPOSE_RPT_REPORT_RP085_GET_INST_CODES)
 public static CSBag getInstCodes(CSBag inBag) throws CSException {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet result = null;
		int i = 0;
		CSBag outBag = new CSBag();

		String sqlStrInstCodes = "SELECT " +
				"INST_CODE, INST_CODE_DESC, OBJID " +
				"FROM INST_CODES " +
				"WHERE RECORD_STATUS='A' " +
				"ORDER BY INST_CODE ";

		try {
			conn = JdbcUtil.getConnection(KSPConstants.RAPORDS);

			pstmt = conn.prepareStatement(sqlStrInstCodes);
			result = pstmt.executeQuery();
			while (result.next()) {
				outBag.put("TBL_INST_CODE", i, "INST_CODE", result.getString(1));
				outBag.put("TBL_INST_CODE", i, "INST_CODE_DESC", result.getString(2));
				outBag.put("TBL_INST_CODE", i++, "OBJID", result.getString(3));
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

	/**
	 * Guncel olmayan tarih secildiginde veri ambarindan sorgu calistirilir.
	 */
	public SP generateDWSQLString(CSBag inBag) throws CSException, KSPException {
		int index = 0;
		SP sqlSp = new SP();
		boolean cikis = inBag.get("CIKIS").toString().equals("1");
		boolean girisCikis = inBag.get("GIRIS_CIKIS").toString().equals("1");
		boolean giris = inBag.get("GIRIS").toString().equals("1");
		boolean altHesaplarArasi = inBag.get("ALT_HESAPLAR_ARASI").toString().equals("1");
		boolean hesaplarArasi = inBag.get("HESAPLAR_ARASI").toString().equals("1");
		boolean tumHesaplarArasi = inBag.get("HEPSI").toString().equals("1");

		checkCommonControls(inBag);

		StringBuilder sb = new StringBuilder("select distinct * from (SELECT TO_CHAR(TO_DATE (T.DATE_OID, 'yyyymmdd'),'DD/MM/YYYY') HAREKET_TARIHI, ")
				.append("SUBSTR(T.TRANSACTION_TIME,1,2)||':'||SUBSTR(T.TRANSACTION_TIME,3,2)||':'||SUBSTR(T.TRANSACTION_TIME,5,2) HAREKET_SAATI, ")
				.append("case when trans_direction_01 = -1 then decode(A1.ACC_OID,'X', null,A1.MBR_ID) else decode(A2.ACC_OID,'X', null,A2.MBR_ID) end GONDEREN_KURUM_KODU, ")
				.append("case when trans_direction_01 = -1 then decode(A1.ACC_OID,'X', null,A1.MBR_ACC_NO) else decode(A2.ACC_OID,'X', null,A2.MBR_ACC_NO) end GONDEREN_HESAP_NO, ")
				.append("case when trans_direction_01 = -1 then decode(A1.ACC_OID,'X', null,T.SUB_ACC_CODE) else decode(A2.ACC_OID,'X', null,T.FROM_TO_SUB_ACC_CODE) end GONDEREN_ALT_HESAP_NO,  ")
				.append("case when trans_direction_01 = -1 then decode(A2.ACC_OID,'X', null,A2.MBR_ID) else decode(A1.ACC_OID,'X', null,A1.MBR_ID) end ALAN_KURUM_KODU, ")
				.append("case when trans_direction_01 = -1 then decode(A2.ACC_OID,'X', null,A2.MBR_ACC_NO) else decode(A1.ACC_OID,'X', null,A1.MBR_ACC_NO) end ALAN_HESAP_NO, ")
				.append("case when trans_direction_01 = -1 then decode(A2.ACC_OID,'X', null,T.FROM_TO_SUB_ACC_CODE) else decode(A1.ACC_OID,'X', null,T.SUB_ACC_CODE) end ALAN_ALT_HESAP_NO, ")
				.append("IM.MIC MIC, IM.ISIN ISIN, SAD.ADD_DEF_CODE EK_TANIM, ")
				.append("I.INST_CODE TALIMAT_KODU, I.INST_CODE_DESC TALIMAT_ACIKLAMASI, ")
				.append("NVL(T.TRNS_AMOUNT,'0') HAREKET_ADEDI, ")
				.append("NVL(T.TRNS_AMOUNT,'0') * NVL(T.RP_CLOSING_PRICE_S2,'0') HAREKET_DEGERI, ")
				.append("M.MBR_USER_CODE GONDEREN_KULLANICI_KODU,  ")
				.append("M.MBR_USER_FIRST_NAME GONDEREN_KULLANICI_ADI, M.MBR_USER_LAST_NAME GONDEREN_KULLANICI_SOYADI,  ")
				.append("T.TRANSACTION_ID TRANSACTION_ID, T.TRANSFER_DATE HAREKET_TARIHI_DATE, ")
				.append("T.TRANSACTION_OID TRANSACTION_OID, ")
				.append("TO_DATE (T.DATE_OID, 'yyyymmdd') HAREKET_TARIHI_TAR ")
				.append("FROM VERA.TRANS_EKSTRE T,  ")
				.append(" VERA.INST_CODES I, ")
				.append(" VERA.MBR_USERS M, ")
				.append(" VERA.ACCOUNTS A1, ")
				.append(" VERA.ACCOUNTS A2, ")
				.append(" VERA.ISINS_MICS IM, ")
				.append(" VERA.SEC_ADDITIONAL_DEFS SAD ")
				.append(" WHERE T.DATE_OID >=  ? AND T.DATE_OID <= ? ")
				.append("AND I.RECORD_STATUS = 'A' ")
				.append("AND M.RECORD_STATUS = 'A' ")
				.append("AND A1.RECORD_STATUS = 'A' ")
				.append("AND A2.RECORD_STATUS = 'A' ")
				.append("AND T.RECORD_STATUS='A' ")
				.append("AND IM.RECORD_STATUS='A' ")
				.append("AND SAD.RECORD_STATUS='A' ")
				.append("AND NVL(T.TRANSACTION_STAT,'X')<>'I' ")
				.append("AND T.INST_CODE_OID = I.INST_CODE_OID ")
				.append("AND IM.ISIN_MIC_OID=T.ISIN_MIC_OID ")
				.append("AND SAD.ADD_DEF_OID=T.ADD_DEF_OID ")
				.append("AND T.SDR_USER_OID = M.MBR_USER_OID ")
				.append("AND T.ACC_OID = A1.ACC_OID ")
				.append("AND T.FROM_TO_ACC_OID = A2.ACC_OID ");
		sqlSp.put("PARAMS", index++, "-1", inBag.get("TRANSACTION_DATE_1").toInteger());
		sqlSp.put("PARAMS", index++, "-1", inBag.get("TRANSACTION_DATE_2").toInteger());

		if (existsInCSBagAndNotBlank(inBag, "MBR_CLASS_CODE")) {
			sb.append("AND A1.MBR_CLASS_CODE =? ");
			sqlSp.put("PARAMS", index++, "-1", inBag.get("MBR_CLASS_CODE").toString());
		}
		if (existsInCSBagAndNotBlank(inBag, "MBR_ID")) {
			sb.append("AND T.MBR_OID = ? ");
			sqlSp.put("PARAMS", index++, "-1", inBag.get("MBR_OID").toString());
		}
		if (inBag.existsBagKey("CSD_ACC_OID"))
			sb.append("AND A1.ACC_OID IN ('" + inBag.get("CSD_ACC_OID").toString().replaceAll(" ", "','") + "') ");
		if (existsInCSBagAndNotBlank(inBag, "REGISTRY_NO")) {
			sb.append("AND A1.ACC_OID  IN (select acc_oid from VERA.ACCOUNT_IDENTITIES AI1 where AI1.RECORD_STATUS = 'A' AND AI1.INV_OID=?) ");
			sqlSp.put("PARAMS", index++, "-1", inBag.get("INV_OID").toString());
		}
		if (existsInCSBagAndNotBlank(inBag, "DET_CLASS_CODE")) {
			sb.append("AND IM.SEC_TYPE_CODE = ? "); // det_class_code?
			sqlSp.put("PARAMS", index++, "-1", inBag.get("DET_CLASS_CODE").toString());
		}
		if (existsInCSBagAndNotBlank(inBag, "MIC")) {
			sb.append("AND IM.MIC = ? ");
			sqlSp.put("PARAMS", index++, "-1", inBag.get("MIC").toString());
		}
		if (existsInCSBagAndNotBlank(inBag, "ISIN")) {
			sb.append("AND IM.ISIN = ? ");
			sqlSp.put("PARAMS", index++, "-1", inBag.get("ISIN").toString());
		}
		if (existsInCSBagAndNotBlank(inBag, "ADD_DEF_CODE")) {
			sb.append("AND SAD.ADD_DEF_CODE = ? ");
			sqlSp.put("PARAMS", index++, "-1", inBag.get("ADD_DEF_CODE").toString());
		}
		if (existsInCSBagAndNotBlank(inBag, "DW_INST_CODES"))
			sb.append("AND I.INST_CODE IN ('" + inBag.get("DW_INST_CODES").toString().replaceAll(",", "','") + "') ");

		sb.append("AND T.TRNS_AMOUNT>= 0.000 ")
				.append("AND T.TRNS_AMOUNT<=999999999999999999.000 ")
				.append(altHesaplarArasi ? "AND T.IN_ACC_FLG = 'Y'  " : " ")
				.append(tumHesaplarArasi ? "AND (T.IN_ACC_FLG = 'Y' OR T.IN_ACC_FLG = 'N') " : " ")
				.append(hesaplarArasi ? "AND T.IN_ACC_FLG = 'N' " : " ")
				.append(giris ? "AND T.TRANS_DIRECTION_01=1 " : " ")
				.append(girisCikis ? "AND (T.TRANS_DIRECTION_01=1 OR T.TRANS_DIRECTION_01=-1) " : " ")
				.append(cikis ? "AND T.TRANS_DIRECTION_01=-1 " : " ")
				.append(") ")
				.append("ORDER BY HAREKET_TARIHI_TAR, ")
				.append("HAREKET_SAATI, ")
				.append("GONDEREN_KURUM_KODU, ")
				.append("GONDEREN_HESAP_NO, ")
				.append("GONDEREN_ALT_HESAP_NO , ")
				.append("ALAN_KURUM_KODU, ")
				.append("ALAN_HESAP_NO, ")
				.append("ALAN_ALT_HESAP_NO , ")
				.append("MIC, ")
				.append("ISIN, ")
				.append("EK_TANIM, ")
				.append("TALIMAT_KODU, ")
				.append("TALIMAT_ACIKLAMASI , ")
				.append("HAREKET_ADEDI   ");

		return sqlSp.put("SQL_STR", sb.toString());
	}

	private static boolean existsInSPAndNotBlank(SP sp, String key) throws KSPException {
		return sp.existsKey(key) && !"".equals(sp.getAsString(key));
	}

	private static boolean existsInCSBagAndNotBlank(CSBag bag, String key) throws CSException {
		return bag.existsBagKey(key) && !"".equals(bag.get(key).toString());
	}

	private static void checkCommonControls(CSBag inBag) throws CSException, KSPException {
		if (!inBag.get("MBR_ID").toString().equals("")) {
			SP sp = new SP().setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER).put("MEMBER_ID", inBag.get("MBR_ID").toString());
			sp = ServiceExecuter.executeInNewTx(sp);
			if (existsInSPAndNotBlank(sp, "MBR_OID"))
				inBag.put("MBR_OID", sp.getAsString("MBR_OID"));
			else
				throw new KSPException(ErrorConstants.U001_errorCode, "üye kodu tanımlı olmalıdır");
		}
		if (!inBag.get("MBR_ACC_NO").toString().equals("")) {
			if (inBag.get("MBR_ID").toString().equals(""))
				throw new KSPException(ErrorConstants.U004_errorCode, "Üye hesap bilgisi dolu olmalıdır.");

			SP sp = new SP().setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT).put("MEMBER_ID", inBag.get("MBR_ID").toString()).put("ACC_NO",
					inBag.get("MBR_ACC_NO").toString());
			sp = ServiceExecuter.executeInNewTx(sp);
			if (existsInSPAndNotBlank(sp, "ACC_OID"))
				inBag.put("CSD_ACC_OID", sp.getAsString("ACC_OID"));
			else
				throw new KSPException(ErrorConstants.Y137_errorCode, "Hesap No Üyede açılmış olmalıdır.");
		}
		if (!inBag.get("REGISTRY_NO").toString().equals("")) {
			SP sp = new SP().setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_REGNO)
					.put("CRI_REG_NO", inBag.get("REGISTRY_NO").toString())
					.put("INV_STAT", "");
			sp = ServiceExecuter.executeInNewTx(sp);
			if (existsInSPAndNotBlank(sp, "INV_OID"))
				inBag.put("INV_OID", sp.getAsString("INV_OID"));
			else
				throw new KSPException(ErrorConstants.Y017_errorCode, "yatırımcı sicil numarası sistemde kayıtlı olmalıdır.");
		}

	}
}