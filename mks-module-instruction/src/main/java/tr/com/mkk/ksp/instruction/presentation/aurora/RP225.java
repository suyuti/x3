/*
 * Created on 30.Haz.2004
 *
 * To change the template for this generated file go to
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.instruction.presentation.aurora;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

/**
 * Java class to produce the report SQL for RP085 report.
 * 
 * @author bzkaracol, seren
 *
 */
public class RP225 extends AbstractReport {

	public SP generateSQLString(CSBag inBag) throws CSException, KSPException {

		String sqlStr = "";
		String sqlGiris = "";
		String sqlCikis = "";
		String strInstCodes = "";
		String mbrIdOid = "";
		SP sqlSp = new SP();
		int index = 0;

		String sqlHint = CacheUtil.getGeneralParamByKeyCode("INSTRUCTION_RP225_HINT", "").getKeyValue();

		if (!inBag.get("MBR_ID").toString().equals("")) {
			SP sp = new SP().setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER).put("MEMBER_ID", inBag.get("MBR_ID").toString());
			sp = ServiceExecuter.executeInNewTx(sp);
			if (sp.existsKey("MBR_OID")) {
				mbrIdOid = sp.getAsString("MBR_OID");
				if (!mbrIdOid.equals(""))
					inBag.put("MBR_OID", mbrIdOid);
				else
					ExceptionHandler.throwCSException("Böyle bir üye bulunmamaktadir!");
			}
			else
				ExceptionHandler.throwCSException("Böyle bir üye bulunmamaktadir!");

		}

		sqlGiris = "/* RP225 */ " +
				"SELECT " + sqlHint + " " +
				"TO_CHAR(TRNS.TRANSACTION_DATE,'DD/MM/YYYY') HAREKET_TARIHI, " +
				"SUBSTR(TRNS.TRANSACTION_TIME,1,2)||':'||SUBSTR(TRNS.TRANSACTION_TIME,3,2)||':'||SUBSTR(TRNS.TRANSACTION_TIME,5,2) HAREKET_SAATI, " +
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
				"MU.FIRST_NAME GONDEREN_KULLANICI_ADI, " +
				"MU.LAST_NAME GONDEREN_KULLANICI_SOYADI, " +
				"TRNS.TRANSACTION_ID, " +
				"TRNS.TRANSACTION_DATE HAREKET_TARIHI_DATE " +
				"FROM " +
				"MICS MCS, " +
				"ISINS ISNS, " +
				"ISINS_MICS IM, " +
				"TRANSACTIONS TRNS, " +
				"SUB_ACCOUNTS SA_1, " +
				"SUB_ACCOUNTS SA_2, " +
				"INST_CODES IC, " +
				"ACCS_IN_MBRS AIM_2, " +
				"MEMBERS MBRS_2, " +
				"ACCS_IN_MBRS AIM_1, " +
				"MESSAGES MSGS, " +
				"MEMBERS MBRS_1, " +
				"SEC_ADDITIONAL_DEFS SAD, " +
				"MBR_USERS MU, ";
		if (!inBag.get("MBR_CLASS_CODE").toString().equals("")) {
			sqlGiris += "MEMBER_CLASSES MC_2, ";
		}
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
				"AND MU.RECORD_STATUS='A' ";
		if (!inBag.get("MBR_CLASS_CODE").toString().equals(""))
			sqlGiris += "AND MC_2.RECORD_STATUS='A' ";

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
				"AND TRNS.TRANSACTION_DATE>=TO_DATE(?,'YYYYMMDD') " +
				"AND TRNS.TRANSACTION_DATE<=TO_DATE(?,'YYYYMMDD') " +
				"AND TRNS.INST_AMOUNT>=? " +
				"AND TRNS.INST_AMOUNT<=? ";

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

		if (!inBag.get("MBR_CLASS_CODE").toString().equals("")) {
			sqlGiris += "AND MBRS_2.MBR_CLASS_CODE_OID=MC_2.OBJID ";
		}
		if (inBag.get("RAPOR_SECENEGI").toString().equals("HESAPLAR ARASI")) {
			sqlGiris += "AND (AIM_1.OBJID<>AIM_2.OBJID OR AIM_1.OBJID IS NULL OR AIM_2.OBJID IS NULL) ";
		}
		if (inBag.get("RAPOR_SECENEGI").toString().equals("ALT HESAPLAR ARASI")) {
			sqlGiris += "AND AIM_1.OBJID=AIM_2.OBJID AND SA_1.OBJID<>SA_2.OBJID ";
		}

		if (!inBag.get("SELECTED_INST_CODES").toString().equals("")) {
			String instCodes[] = inBag.get("SELECTED_INST_CODES").toString().split(",");
			StringBuilder sb = new StringBuilder("");
			for (int i = 0; i < instCodes.length; i++) {
				sb.append("'" + instCodes[i] + "',");
			}
			strInstCodes = StringUtils.removeEnd(sb.toString(), ",");
			sqlGiris += "AND TRNS.INST_CODE_OID IN (" + strInstCodes + ") ";
		}

		strInstCodes = "";

		if (!mbrIdOid.equals("")) {
			sqlGiris += "AND MBRS_2.OBJID=? ";
			sqlGiris += "AND TRNS.TO_MBR_ID_OID=? ";
			sqlSp.put("PARAMS", index++, "-1", mbrIdOid);
			sqlSp.put("PARAMS", index++, "-1", mbrIdOid);
		}
		if (!inBag.get("MBR_CLASS_CODE").toString().equals("")) {
			sqlGiris += "AND MC_2.MBR_CLASS_CODE=? ";
			sqlSp.put("PARAMS", index++, "-1", inBag.get("MBR_CLASS_CODE").toString());
		}

		sqlCikis = "/* RP225 */ " +
				"SELECT " + sqlHint + " " +
				"TO_CHAR(TRNS.TRANSACTION_DATE,'DD/MM/YYYY') HAREKET_TARIHI, " +
				"SUBSTR(TRNS.TRANSACTION_TIME,1,2)||':'||SUBSTR(TRNS.TRANSACTION_TIME,3,2)||':'||SUBSTR(TRNS.TRANSACTION_TIME,5,2) HAREKET_SAATI, " +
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
				"MU.FIRST_NAME GONDEREN_KULLANICI_ADI, " +
				"MU.LAST_NAME GONDEREN_KULLANICI_SOYADI, " +
				"TRNS.TRANSACTION_ID, " +
				"TRNS.TRANSACTION_DATE HAREKET_TARIHI_DATE " +
				"FROM " +
				"MICS MCS, " +
				"ISINS ISNS, " +
				"ISINS_MICS IM, " +
				"TRANSACTIONS TRNS, " +
				"SUB_ACCOUNTS SA_1, " +
				"SUB_ACCOUNTS SA_2, " +
				"INST_CODES IC, " +
				"ACCS_IN_MBRS AIM_2, " +
				"MEMBERS MBRS_2, " +
				"ACCS_IN_MBRS AIM_1, " +
				"MESSAGES MSGS, " +
				"MEMBERS MBRS_1, " +
				"SEC_ADDITIONAL_DEFS SAD, " +
				"MBR_USERS MU, ";
		if (!inBag.get("MBR_CLASS_CODE").toString().equals("")) {
			sqlCikis += "MEMBER_CLASSES MC_1, ";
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
				"AND MU.RECORD_STATUS='A' ";
		if (!inBag.get("MBR_CLASS_CODE").toString().equals(""))
			sqlCikis += "AND MC_1.RECORD_STATUS='A' ";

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
				"AND TRNS.TRANSACTION_DATE>=TO_DATE(?,'YYYYMMDD') " +
				"AND TRNS.TRANSACTION_DATE<=TO_DATE(?,'YYYYMMDD') " +
				"AND TRNS.INST_AMOUNT>=? " +
				"AND TRNS.INST_AMOUNT<=? ";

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

		if (!inBag.get("MBR_CLASS_CODE").toString().equals("")) {
			sqlCikis += "AND MBRS_1.MBR_CLASS_CODE_OID=MC_1.OBJID ";
		}
		if (inBag.get("RAPOR_SECENEGI").toString().equals("HESAPLAR ARASI")) {
			sqlCikis += "AND (AIM_1.OBJID<>AIM_2.OBJID OR AIM_1.OBJID IS NULL OR AIM_2.OBJID IS NULL) ";
		}
		if (inBag.get("RAPOR_SECENEGI").toString().equals("ALT HESAPLAR ARASI")) {
			sqlCikis += "AND AIM_1.OBJID=AIM_2.OBJID AND SA_1.OBJID<>SA_2.OBJID ";
		}

		if (!inBag.get("SELECTED_INST_CODES").toString().equals("")) {
			String instCodes[] = inBag.get("SELECTED_INST_CODES").toString().split(",");
			StringBuilder sb = new StringBuilder("");
			for (int i = 0; i < instCodes.length; i++) {
				sb.append("'" + instCodes[i] + "',");
			}
			strInstCodes = StringUtils.removeEnd(sb.toString(), ",");
			sqlCikis += "AND TRNS.INST_CODE_OID IN (" + strInstCodes + ") ";
		}
		strInstCodes = "";
		if (!mbrIdOid.equals("")) {
			sqlCikis += "AND MBRS_1.OBJID=? ";
			sqlCikis += "AND TRNS.FROM_MBR_ID_OID=? ";
			sqlSp.put("PARAMS", index++, "-1", mbrIdOid);
			sqlSp.put("PARAMS", index++, "-1", mbrIdOid);
		}
		if (!inBag.get("MBR_CLASS_CODE").toString().equals("")) {
			sqlCikis += "AND MC_1.MBR_CLASS_CODE=? ";
			sqlSp.put("PARAMS", index++, "-1", inBag.get("MBR_CLASS_CODE").toString());
		}

		sqlStr = sqlGiris + " UNION " + sqlCikis;

		sqlStr += "ORDER BY " +
				"HAREKET_TARIHI_DATE, " +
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

	public SP generateDWSQLString(CSBag inBag) throws CSException, KSPException {
		StringBuilder sqlStr = new StringBuilder();
		StringBuilder sqlGiris = new StringBuilder();
		StringBuilder sqlCikis = new StringBuilder();
		String strInstCodes = "";
		String mbrIdOid = "";
		SP sqlSp = new SP();
		int index = 0;

		String sqlHint = CacheUtil.getGeneralParamByKeyCode("INSTRUCTION_RP225_DW_HINT", "").getKeyValue();

		if (!inBag.get("MBR_ID").toString().equals("")) {
			SP sp = new SP().setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER).put("MEMBER_ID", inBag.get("MBR_ID").toString());
			sp = ServiceExecuter.executeInNewTx(sp);
			if (sp.existsKey("MBR_OID")) {
				mbrIdOid = sp.getAsString("MBR_OID");
				if (!mbrIdOid.equals(""))
					inBag.put("MBR_OID", mbrIdOid);
				else
					ExceptionHandler.throwCSException("Böyle bir üye bulunmamaktadir!");
			}
			else
				ExceptionHandler.throwCSException("Böyle bir üye bulunmamaktadir!");

		}

		sqlCikis.append("/* RP225 */ " +
				"SELECT " + sqlHint + " " +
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
				"T.TRANSACTION_ID " +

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

		"AND I.RECORD_STATUS = 'A' " +
				"AND M.RECORD_STATUS = 'A' " +
				"AND A1.RECORD_STATUS = 'A' " +
				"AND A2.RECORD_STATUS = 'A' " +
				"AND IM.RECORD_STATUS='A' " +
				"AND T.RECORD_STATUS='A' " +
				"AND SAD.RECORD_STATUS=	'A' " +
				"AND NVL(T.TRANSACTION_STAT,'X')<>'I' " +

		"AND T.INST_CODE_OID = I.INST_CODE_OID " +
				"AND T.SDR_USER_OID = M.MBR_USER_OID " +
				"AND T.FROM_ACC_OID = A1.ACC_OID " +
				"AND T.TO_ACC_OID = A2.ACC_OID " +
				"AND T.ISIN_MIC_OID=IM.ISIN_MIC_OID " +
				"AND T.ADD_DEF_OID=SAD.ADD_DEF_OID ");

		sqlSp.put("PARAMS", index++, "-1", inBag.get("TRANSACTION_DATE_1").toString());
		sqlSp.put("PARAMS", index++, "-1", inBag.get("TRANSACTION_DATE_2").toString());
		sqlSp.put("PARAMS", index++, "-1", inBag.get("AMOUNT_1").toString());
		sqlSp.put("PARAMS", index++, "-1", inBag.get("AMOUNT_2").toString());

		if (!inBag.get("MBR_CLASS_CODE").toString().equals("")) {
			sqlCikis.append("AND A1.MBR_CLASS_CODE = ? ");
			sqlSp.put("PARAMS", index++, "-1", inBag.get("MBR_CLASS_CODE").toString());
		}

		if (!mbrIdOid.equals("")) {
			sqlCikis.append("AND T.FROM_MBR_OID = ? ");
			sqlSp.put("PARAMS", index++, "-1", mbrIdOid);
		}

		if (!inBag.get("MIC").toString().equals("")) {
			sqlCikis.append("AND IM.MIC  = ? ");
			sqlSp.put("PARAMS", index++, "-1", inBag.get("MIC").toString());

		}
		if (!inBag.get("ISIN").toString().equals("") && !inBag.get("MIC").toString().equals("")) {
			String isinMicOid = getIsinMicOid(inBag.get("ISIN").toString(), inBag.get("MIC").toString());
			sqlCikis.append("AND IM.ISIN_MIC_OID = ? ");
			sqlSp.put("PARAMS", index++, "-1", isinMicOid);

		}
		if (!inBag.get("ADD_DEF_CODE").toString().equals("")) {
			sqlCikis.append("AND SAD.ADD_DEF_CODE = ?  ");
			sqlSp.put("PARAMS", index++, "-1", inBag.get("ADD_DEF_CODE").toString());
		}
		if (!inBag.get("DET_CLASS_CODE").toString().equals("")) {
			sqlCikis.append("AND IM.SEC_TYPE_CODE = ? ");
			sqlSp.put("PARAMS", index++, "-1", inBag.get("DET_CLASS_CODE").toString());
		}

		if (inBag.get("RAPOR_SECENEGI").toString().equals("HESAPLAR ARASI")) {
			sqlCikis.append("AND T.IN_ACC_FLG = 'N' ");
		}
		if (inBag.get("RAPOR_SECENEGI").toString().equals("ALT HESAPLAR ARASI")) {
			sqlCikis.append("AND T.IN_ACC_FLG = 'Y' ");
		}

		if (!inBag.get("SELECTED_INST_CODES").toString().equals("")) {
			String instCodes[] = inBag.get("SELECTED_INST_CODES").toString().split(",");
			StringBuilder sb = new StringBuilder("");
			for (int i = 0; i < instCodes.length; i++) {
				sb.append("'" + instCodes[i] + "',");
			}
			strInstCodes = StringUtils.removeEnd(sb.toString(), ",");
			sqlCikis.append("AND T.INST_CODE_OID IN (" + strInstCodes + ") ");
		}

		strInstCodes = "";

		sqlGiris.append("SELECT " + sqlHint + " " +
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
				"T.TRANSACTION_ID " +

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

		"AND I.RECORD_STATUS = 'A' " +
				"AND M.RECORD_STATUS = 'A' " +
				"AND A1.RECORD_STATUS = 'A' " +
				"AND A2.RECORD_STATUS = 'A' " +
				"AND IM.RECORD_STATUS='A' " +
				"AND T.RECORD_STATUS='A' " +
				"AND SAD.RECORD_STATUS='A' " +
				"AND NVL(T.TRANSACTION_STAT,'X')<>'I' " +

		"AND T.INST_CODE_OID = I.INST_CODE_OID " +
				"AND T.SDR_USER_OID = M.MBR_USER_OID " +
				"AND T.FROM_ACC_OID = A1.ACC_OID " +
				"AND T.TO_ACC_OID = A2.ACC_OID " +
				"AND T.ISIN_MIC_OID=IM.ISIN_MIC_OID " +
				"AND T.ADD_DEF_OID=SAD.ADD_DEF_OID ");

		sqlSp.put("PARAMS", index++, "-1", inBag.get("TRANSACTION_DATE_1").toString());
		sqlSp.put("PARAMS", index++, "-1", inBag.get("TRANSACTION_DATE_2").toString());
		sqlSp.put("PARAMS", index++, "-1", inBag.get("AMOUNT_1").toString());
		sqlSp.put("PARAMS", index++, "-1", inBag.get("AMOUNT_2").toString());

		if (!inBag.get("MBR_CLASS_CODE").toString().equals("")) {
			sqlGiris.append("AND A2.MBR_CLASS_CODE = ? ");
			sqlSp.put("PARAMS", index++, "-1", inBag.get("MBR_CLASS_CODE").toString());
		}

		if (!mbrIdOid.equals("")) {
			sqlGiris.append("AND T.TO_MBR_OID = ? ");
			sqlSp.put("PARAMS", index++, "-1", mbrIdOid);
		}

		if (!inBag.get("MIC").toString().equals("")) {
			sqlGiris.append("AND IM.MIC  = ? ");
			sqlSp.put("PARAMS", index++, "-1", inBag.get("MIC").toString());
		}

		if (!inBag.get("ISIN").toString().equals("") && !inBag.get("MIC").toString().equals("")) {
			String isinMicOid = getIsinMicOid(inBag.get("ISIN").toString(), inBag.get("MIC").toString());
			sqlGiris.append("AND IM.ISIN_MIC_OID = ? ");
			sqlSp.put("PARAMS", index++, "-1", isinMicOid);
		}

		if (!inBag.get("ADD_DEF_CODE").toString().equals("")) {
			sqlGiris.append("AND SAD.ADD_DEF_CODE = ?  ");
			sqlSp.put("PARAMS", index++, "-1", inBag.get("ADD_DEF_CODE").toString());
		}

		if (!inBag.get("DET_CLASS_CODE").toString().equals("")) {
			sqlGiris.append("AND IM.SEC_TYPE_CODE = ? ");
			sqlSp.put("PARAMS", index++, "-1", inBag.get("DET_CLASS_CODE").toString());
		}

		if (inBag.get("RAPOR_SECENEGI").toString().equals("HESAPLAR ARASI")) {
			sqlGiris.append("AND T.IN_ACC_FLG = 'N' ");
		}

		if (inBag.get("RAPOR_SECENEGI").toString().equals("ALT HESAPLAR ARASI")) {
			sqlGiris.append("AND T.IN_ACC_FLG = 'Y' ");
		}

		if (!inBag.get("SELECTED_INST_CODES").toString().equals("")) {
			String instCodes[] = inBag.get("SELECTED_INST_CODES").toString().split(",");
			StringBuilder sb = new StringBuilder("");
			for (int i = 0; i < instCodes.length; i++) {
				sb.append("'" + instCodes[i] + "',");
			}
			strInstCodes = StringUtils.removeEnd(sb.toString(), ",");
			sqlGiris.append("AND T.INST_CODE_OID IN (" + strInstCodes + ") ");
		}

		strInstCodes = "";

		sqlStr.append(sqlGiris.toString() + " UNION " + sqlCikis.toString());

		sqlStr.append("ORDER BY " +
				"HAREKET_TARIHI, " +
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
				"HAREKET_ADEDI ");

		sqlSp.put("SQL_STR", sqlStr.toString());

		return sqlSp;
	}

	private String getIsinMicOid(String isin, String mic) throws KSPException, CSException {
		SP spSec = new SP();
		spSec.put("ISIN", isin);
		spSec.put("MIC", mic);
		SP sp = ServiceExecuter.executeInNewTx(spSec.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC));

		if (sp.existsKey("ISIN_MIC_OID") && StringUtils.isNotEmpty(sp.getAsString("ISIN_MIC_OID")))
			return sp.getAsString("ISIN_MIC_OID");
		else {
			ExceptionHandler.throwCSException("Lütfen geçerli ISIN ve MIC kodları giriniz!");
			return null;
		}

	}

}