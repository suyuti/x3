/*
 * Created on 30.Haz.2004
 */
package tr.com.mkk.ksp.instruction.presentation.aurora;

import java.util.HashMap;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;

/**
 * Java class to produce the report SQL for RP011 report.
 * 
 * @author osari
 *
 */
public class RP011 extends AbstractReport {

	private static String KEY_SQL_COMMENT = "SQL_COMMENT";
	private static String KEY_SQL_HINT = "SQL_HINT";

	public SP generateSQLString(CSBag bagIn) throws CSException, KSPException {
		String sqlStr = "";
		SP spOut = new SP();
		int index = 0;

		// Get suitable hint values
		HashMap<String, String> sqlHintAndCommentMap = getSqlHintAndCommentMap(bagIn);
		String sqlComment = sqlHintAndCommentMap.get(KEY_SQL_COMMENT);
		String sqlHint = sqlHintAndCommentMap.get(KEY_SQL_HINT);

		String BAL_TARIH = "";
		BAL_TARIH = bagIn.get("TARIH").toString();
		BAL_TARIH = BAL_TARIH.substring(6, 8) + "/" + BAL_TARIH.substring(4, 6) + "/" + BAL_TARIH.substring(0, 4);

		// UYE
		String MBR_ID = bagIn.get("MBR_ID").toString();
		String MBR_ID2 = bagIn.get("MBR_ID2").toString();

		// HESAP
		String MBR_ACC_NO = bagIn.get("MBR_ACC_NO").toString();
		String MBR_ACC_NO2 = bagIn.get("MBR_ACC_NO2").toString();

		// MBR_ACC_STAT
		String MBR_ACC_STAT = bagIn.get("MBR_ACC_STAT").toString();
		String MBR_ACC_STAT2 = bagIn.get("MBR_ACC_STAT2").toString();

		// JOINT_ACC,ACC_BANNED_STAT,ACC_CLASS
		String JOINT_ACC = bagIn.get("JOINT_ACC").toString();
		String ACC_BANNED_STAT = bagIn.get("ACC_BANNED_STAT").toString();
		String ACC_CLASS = bagIn.get("ACC_CLASS").toString();

		// SUB_ACC_CODE,SUB_ACC_CODE2
		String SUB_ACC_CODE = bagIn.get("SUB_ACC_CODE").toString();
		String SUB_ACC_CODE2 = bagIn.get("SUB_ACC_CODE2").toString();

		// REGISTRY_NO,REGISTRY_NO2
		String REGISTRY_NO = bagIn.get("REGISTRY_NO").toString();
		String REGISTRY_NO2 = bagIn.get("REGISTRY_NO2").toString();

		// MIC
		String MIC = bagIn.get("MIC").toString();

		// DET_CLASS_CODE
		String DET_CLASS_CODE = bagIn.get("DET_CLASS_CODE").toString();
		String DET_CLASS_CODE2 = bagIn.get("DET_CLASS_CODE2").toString();

		// ISIN
		String ISIN = bagIn.get("ISIN").toString();

		// SEC_CLASS_CODE
		String SEC_CLASS_CODE = bagIn.get("SEC_CLASS_CODE").toString();

		// ADD_DEF_CODE
		String ADD_DEF_CODE = bagIn.get("ADD_DEF_CODE").toString();
		String ADD_DEF_CODE2 = bagIn.get("ADD_DEF_CODE2").toString();

		// BALANCE
		float BALANCE = bagIn.get("BALANCE").toSimpleFloat();
		float BALANCE2 = bagIn.get("BALANCE2").toSimpleFloat();
		String BALANCE_STR = bagIn.get("BALANCE").toString();
		String BALANCE2_STR = bagIn.get("BALANCE2").toString();

		sqlStr += "/* " + sqlComment + " */ ";
		sqlStr += "SELECT ";
		sqlStr += " " + sqlHint + " ";
		sqlStr += "'" + BAL_TARIH + "' BAKIYE_TARIHI, " +
				"MBRS.MBR_ID UYE, " +
				"MBRS.TITLE UNVANI, " +
				"ISNS.DET_CLASS_CODE KIYMET_TURU, " +
				"MCS.MIC MIC, " +
				"ISNS.ISIN ISIN, " +
				"SAD.ADD_DEF_CODE EK_TANIM, " +
				"ROUND(SUM(BLNCS.BALANCE), 3) BAKIYE ";
		sqlStr += "FROM " +
				"BALANCES BLNCS, " +
				"MEMBERS MBRS, " +
				"ISINS_MICS IM, " +
				"MICS MCS, " +
				"ISINS ISNS, " +
				"SEC_ADDITIONAL_DEFS SAD ";
		if (!"".equals(MBR_ACC_NO) || !"".equals(MBR_ACC_NO2) || !"".equals(MBR_ACC_STAT) || !"".equals(MBR_ACC_STAT2))
			sqlStr += " , ACCS_IN_MBRS AIM ";
		if (!"".equals(SEC_CLASS_CODE) || !"".equals(DET_CLASS_CODE) || !"".equals(DET_CLASS_CODE2))
			sqlStr += " , SEC_TYPES ST ";
		if (!"".equals(SEC_CLASS_CODE))
			sqlStr += " , SEC_CLASSES SC ";

		sqlStr += " WHERE MBRS.RECORD_STATUS='A' " +
				" AND IM.RECORD_STATUS='A' " +
				" AND MCS.RECORD_STATUS='A' " +
				" AND ISNS.RECORD_STATUS='A' " +
				" AND SAD.RECORD_STATUS='A' " +
				" AND BLNCS.ISIN_MIC_OID=IM.OBJID " +
				" AND IM.MIC_OID=MCS.OBJID " +
				" AND IM.ISIN_OID=ISNS.OBJID " +
				" AND BLNCS.BALANCE !=0 " +
				" AND BLNCS.IS_LAST='E' " +
				" AND BLNCS.ADD_DEF_CODE_OID=SAD.OBJID" +
				" AND BLNCS.MBR_ID_OID = MBRS.OBJID ";

		if (!"".equals(MBR_ACC_NO) || !"".equals(MBR_ACC_NO2) || !"".equals(MBR_ACC_STAT) || !"".equals(MBR_ACC_STAT2))
			sqlStr += " AND AIM.RECORD_STATUS='A' " +
					" AND AIM.MBR_ID_OID=MBRS.OBJID " +
					" AND BLNCS.CSD_ACC_ID_OID=AIM.CSD_ACC_ID_OID ";
		if (!"".equals(SEC_CLASS_CODE) || !"".equals(DET_CLASS_CODE) || !"".equals(DET_CLASS_CODE2))
			sqlStr += " AND ST.RECORD_STATUS='A' " +
					" AND ST.SEC_TYPE_CODE=ISNS.DET_CLASS_CODE ";
		if (!"".equals(SEC_CLASS_CODE))
			sqlStr += " AND SC.RECORD_STATUS='A' ";
		if (!"".equals(SEC_CLASS_CODE))
			sqlStr += " AND ST.SEC_CLASS_CODE_OID=SC.OBJID ";

		// Üye
		if (!MBR_ID.equals("")) {
			sqlStr += "AND MBRS.MBR_ID>=? ";
			spOut.put("PARAMS", index++, "-1", MBR_ID);
		}
		if (!MBR_ID2.equals("")) {
			sqlStr += "AND MBRS.MBR_ID<=? ";
			spOut.put("PARAMS", index++, "-1", MBR_ID2);
		}
		if (!MBR_ID.equals("") && !MBR_ID2.equals("") && MBR_ID.equals(MBR_ID2)) {
			sqlStr += "AND BLNCS.MBR_ID_OID=? ";
			spOut.put("PARAMS", index++, "-1", ServiceExecuter.executeInNewTx(new SP()
					.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER)
					.put("MEMBER_ID", MBR_ID))
					.getAsString("MBR_OID"));
		}
		if (!MBR_ACC_NO.equals("")) {
			sqlStr += "AND AIM.MBR_ACC_NO>=? ";
			spOut.put("PARAMS", index++, "-1", MBR_ACC_NO);
		}
		if (!MBR_ACC_NO2.equals("")) {
			sqlStr += "AND AIM.MBR_ACC_NO<=? ";
			spOut.put("PARAMS", index++, "-1", MBR_ACC_NO2);
		}

		if (!MBR_ACC_STAT.equals("")) {
			sqlStr += "AND AIM.MBR_ACC_STAT>=? ";
			spOut.put("PARAMS", index++, "-1", MBR_ACC_STAT);
		}
		if (!MBR_ACC_STAT2.equals("")) {
			sqlStr += "AND AIM.MBR_ACC_STAT<=? ";
			spOut.put("PARAMS", index++, "-1", MBR_ACC_STAT2);
		}

		if (!JOINT_ACC.equals("") || !ACC_BANNED_STAT.equals("") || !ACC_CLASS.equals("")) {
			sqlStr += "AND BLNCS.CSD_ACC_ID_OID IN " +
					"(SELECT ACCS.OBJID FROM ACCOUNTS ACCS,ACCOUNT_CLASSES ACCSCLSS " +
					"WHERE ACCS.RECORD_STATUS='A' AND ACCSCLSS.RECORD_STATUS='A' AND ACCS.ACC_CLASS_OID=ACCSCLSS.OBJID ";
			if (!JOINT_ACC.equals("")) {
				sqlStr += "AND ACCS.JOINT_ACC=? ";
				spOut.put("PARAMS", index++, "-1", JOINT_ACC);
			}
			if (!ACC_BANNED_STAT.equals("")) {
				sqlStr += "AND ACCS.ACC_BANNED_STAT=? ";
				spOut.put("PARAMS", index++, "-1", ACC_BANNED_STAT);
			}
			if (!ACC_CLASS.equals("")) {
				sqlStr += "AND ACCSCLSS.ACC_CLASS=? ";
				spOut.put("PARAMS", index++, "-1", ACC_CLASS);
			}
			sqlStr += ") ";
		}

		if (!SUB_ACC_CODE.equals("") || !SUB_ACC_CODE2.equals("")) {
			sqlStr += "AND BLNCS.SUB_ACC_CODE_OID IN  (SELECT OBJID FROM SUB_ACCOUNTS WHERE RECORD_STATUS='A' ";
			if (!SUB_ACC_CODE.equals("")) {
				sqlStr += "AND SUB_ACC_CODE>=? ";
				spOut.put("PARAMS", index++, "-1", SUB_ACC_CODE);
			}
			if (!SUB_ACC_CODE2.equals("")) {
				sqlStr += "AND SUB_ACC_CODE<=? ";
				spOut.put("PARAMS", index++, "-1", SUB_ACC_CODE2);
			}
			sqlStr += ") ";
		}

		if (!REGISTRY_NO.equals("") || !REGISTRY_NO2.equals("")) {
			sqlStr += "AND BLNCS.CSD_ACC_ID_OID IN " +
					"(SELECT CSD_ACC_ID_OID FROM ACCOUNT_IDENTITIES AI,INVESTORS INVS WHERE  " +
					"AI.RECORD_STATUS='A' AND INVS.RECORD_STATUS='A' AND AI.REGISTRY_NO_OID=INVS.OBJID ";
			if (!REGISTRY_NO.equals("")) {
				sqlStr += "AND INVS.REGISTRY_NO>=? ";
				spOut.put("PARAMS", index++, "-1", REGISTRY_NO);
			}
			if (!REGISTRY_NO2.equals("")) {
				sqlStr += "AND INVS.REGISTRY_NO<=? ";
				spOut.put("PARAMS", index++, "-1", REGISTRY_NO2);
			}
			sqlStr += ") ";
		}

		if (!MIC.equals("")) {
			sqlStr += "AND MCS.MIC=? ";
			spOut.put("PARAMS", index++, "-1", MIC);
		}

		if (!DET_CLASS_CODE.equals("")) {
			sqlStr += "AND ISNS.DET_CLASS_CODE>=? ";
			spOut.put("PARAMS", index++, "-1", DET_CLASS_CODE);
		}
		if (!DET_CLASS_CODE2.equals("")) {
			sqlStr += "AND ISNS.DET_CLASS_CODE<=? ";
			spOut.put("PARAMS", index++, "-1", DET_CLASS_CODE2);
		}

		if (!SEC_CLASS_CODE.equals("")) {
			sqlStr += "AND SC.SEC_CLASS_CODE=? ";
			spOut.put("PARAMS", index++, "-1", SEC_CLASS_CODE);
		}
		if (!ISIN.equals("")) {
			sqlStr += "AND ISNS.ISIN=? ";
			spOut.put("PARAMS", index++, "-1", ISIN);
		}

		if (!ADD_DEF_CODE.equals("")) {
			sqlStr += "AND SAD.ADD_DEF_CODE>=? ";
			spOut.put("PARAMS", index++, "-1", ADD_DEF_CODE);
		}
		if (!ADD_DEF_CODE2.equals("")) {
			sqlStr += "AND SAD.ADD_DEF_CODE<=? ";
			spOut.put("PARAMS", index++, "-1", ADD_DEF_CODE2);
		}

		sqlStr += "GROUP BY " +
				"MBRS.MBR_ID, " +
				"MBRS.TITLE, " +
				"ISNS.ISIN, " +
				"ISNS.ISIN_DESC, " +
				"ISNS.DET_CLASS_CODE, " +
				"MCS.MIC, " +
				"SAD.ADD_DEF_CODE," +
				"'" + BAL_TARIH + "'" +
				" ";

		if (!BALANCE_STR.equals("") && !BALANCE2_STR.equals("")) {
			sqlStr += "HAVING ";
			sqlStr += "SUM(BLNCS.BALANCE)>=? ";
			spOut.put("PARAMS", index++, "-1", BALANCE);
			sqlStr += "AND SUM(BLNCS.BALANCE)<=? ";
			spOut.put("PARAMS", index++, "-1", BALANCE2);
		}

		sqlStr += "ORDER BY ";
		sqlStr += "MBRS.MBR_ID, ";
		sqlStr += "MBRS.TITLE, ";
		sqlStr += "ISNS.ISIN, ";
		sqlStr += "ISNS.DET_CLASS_CODE, ";
		sqlStr += "MCS.MIC, ";
		sqlStr += "SAD.ADD_DEF_CODE ";

		spOut.put("SQL_STR", sqlStr);
		return spOut;
	}

	/**
	 * Girilen kriterlere gore dogru SQL hintini doner
	 * 
	 * @return
	 */
	public static HashMap<String, String> getSqlHintAndCommentMap(CSBag bagIn) throws CSException {
		String sqlComment = "RP011";
		String sqlHint = "";

		// tek MBR_ID sorgulaniyor
		boolean mbrId = (!bagIn.get("MBR_ID").toString().equals("") && !bagIn.get("MBR_ID2").toString().equals("")) && bagIn.get("MBR_ID").toString().equals(bagIn.get("MBR_ID2").toString());

		// ISIN girilmis
		boolean isin = (!bagIn.get("ISIN").toString().equals(""));

		// tek MBR_ACC_NO sorgulaniyor
		boolean mbrAccNo = (!bagIn.get("MBR_ACC_NO").toString().equals("") && !bagIn.get("MBR_ACC_NO2").toString().equals("")) &&
		        bagIn.get("MBR_ACC_NO").toString().equals(bagIn.get("MBR_ACC_NO2").toString());

		// tek REGISTRY_NO sorgulaniyor
		boolean registryNo = (!bagIn.get("REGISTRY_NO").toString().equals("") && !bagIn.get("REGISTRY_NO2").toString().equals("")) &&
		        bagIn.get("REGISTRY_NO").toString().equals(bagIn.get("REGISTRY_NO2").toString());

		if (!mbrId) {
			sqlComment = "RP011";
			sqlHint = "";
		}
		else if (mbrId && !mbrAccNo && !isin && !registryNo) {
			sqlComment = "RP011_MBR_ID";
			sqlHint = CacheUtil.getGeneralParamByKeyCode("INSTRUCTIONS_RP011_MBR_ID_HINT", "").getKeyValue();
		}
		else if (mbrId && !mbrAccNo && isin && !registryNo) {
			sqlComment = "RP011_MBR_ID_ISIN";
			sqlHint = CacheUtil.getGeneralParamByKeyCode("INSTRUCTIONS_RP011_MBR_ID_ISIN_HINT", "").getKeyValue();
		}
		else if (mbrId && !mbrAccNo && registryNo) {
			sqlComment = "RP011_MBR_ID_REGISTRY_NO";
			sqlHint = CacheUtil.getGeneralParamByKeyCode("INSTRUCTIONS_RP011_MBR_ID_REGISTRY_NO_HINT", "").getKeyValue();
		}
		else if (mbrId && mbrAccNo) {
			sqlComment = "RP011_MBR_ID_MBR_ACC_NO";
			sqlHint = CacheUtil.getGeneralParamByKeyCode("INSTRUCTIONS_RP011_MBR_ID_MBR_ACC_NO_HINT", "").getKeyValue();
		}

		HashMap<String, String> resultMap = new HashMap<>();
		resultMap.put(KEY_SQL_COMMENT, sqlComment);
		resultMap.put(KEY_SQL_HINT, sqlHint);

		return resultMap;
	}

}