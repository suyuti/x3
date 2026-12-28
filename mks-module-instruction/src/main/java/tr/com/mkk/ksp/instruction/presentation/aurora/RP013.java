/*
 * Created on 07.Haz.2004
 *
 * To change the template for this generated file go to
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.instruction.presentation.aurora;

import java.util.HashMap;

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

public class RP013 extends AbstractReport {

	private static String KEY_SQL_COMMENT = "SQL_COMMENT";
	private static String KEY_SQL_HINT = "SQL_HINT";

	public SP generateSQLString(CSBag bagIn) throws CSException, KSPException {

		StringBuilder sqlStr = new StringBuilder();
		SP spOut = new SP();
		int index = 0;

		boolean tekIsin = false;

		String accClass = bagIn.get("MBR_ACC_CLASS").toString();
		String prtfCode = bagIn.get("PORTFOY_KODU1").toString();
		String prtfCode2 = bagIn.get("PORTFOY_KODU2").toString();

		// Get suitable hint values
		HashMap<String, String> sqlHintAndCommentMap = getSqlHintAndCommentMap(bagIn);
		String sqlComment = sqlHintAndCommentMap.get(KEY_SQL_COMMENT);
		String sqlHint = sqlHintAndCommentMap.get(KEY_SQL_HINT);

		String BAL_TARIH = "";
		BAL_TARIH = bagIn.get("TARIH").toString();
		BAL_TARIH = BAL_TARIH.substring(6, 8) + "/" + BAL_TARIH.substring(4, 6) + "/" + BAL_TARIH.substring(0, 4);

		sqlStr.append("/* " + sqlComment + " */ ");
		sqlStr.append("SELECT  ");
		if (bagIn.get("ISIN").toString().equals(""))
			sqlStr.append(" " + sqlHint + " ");// eğer ısın varsa sqlhint
												// kullanmmıyoruz
		sqlStr.append("? BAKIYE_TARIHI, ");
		spOut.put("PARAMS", index++, "-1", BAL_TARIH);
		sqlStr.append("MBRS.MBR_ID UYE, ");
		sqlStr.append("AIM.MBR_ACC_NO HESAP, ");
		sqlStr.append("SA.SUB_ACC_CODE ALT_HESAP, ");
		sqlStr.append("SC.SEC_CLASS_CODE KIYMET_SINIFI, ");
		sqlStr.append("MCS.MIC MIC, ");
		sqlStr.append("ISNS.ISIN ISIN, ");
		sqlStr.append("SAD.ADD_DEF_CODE EK_TANIM, ");
		sqlStr.append("ROUND(BLNCS.BALANCE, 3) BAKIYE ");
		sqlStr.append("FROM ");
		sqlStr.append("MEMBERS MBRS, MICS MCS ");

		if (!accClass.equals("") || !prtfCode.equals("") || !prtfCode2.equals(""))
			sqlStr.append(" , ACCOUNT_CLASSES AC ");

		sqlStr.append(" , ACCS_IN_MBRS AIM ");

		if (!accClass.equals("") || !prtfCode.equals("") || !prtfCode2.equals(""))
			sqlStr.append(" , ACCOUNTS A ");

		sqlStr.append(" , BALANCES BLNCS, SUB_ACCOUNTS SA, ISINS_MICS IM,ISINS ISNS, SEC_TYPES ST,SEC_CLASSES SC,SEC_ADDITIONAL_DEFS SAD ");

		sqlStr.append("WHERE ");
		sqlStr.append("ISNS.RECORD_STATUS='A' ");
		sqlStr.append(" AND MCS.RECORD_STATUS='A' ");
		sqlStr.append(" AND SA.RECORD_STATUS='A' ");
		sqlStr.append(" AND SAD.RECORD_STATUS='A' ");
		sqlStr.append(" AND ST.RECORD_STATUS='A' ");
		sqlStr.append(" AND SC.RECORD_STATUS='A' ");
		sqlStr.append(" AND AIM.RECORD_STATUS='A' ");
		sqlStr.append(" AND MBRS.RECORD_STATUS='A' ");
		if (!accClass.equals("") || !prtfCode.equals("") || !prtfCode2.equals("")) {
			sqlStr.append(" AND AC.RECORD_STATUS='A' ");
			sqlStr.append(" AND A.RECORD_STATUS='A' ");
		}

		sqlStr.append(" AND BLNCS.IS_LAST='E' ");
		sqlStr.append(" AND BLNCS.ISIN_MIC_OID=IM.OBJID ");
		sqlStr.append(" AND BLNCS.SUB_ACC_CODE_OID=SA.OBJID ");
		sqlStr.append(" AND BLNCS.ADD_DEF_CODE_OID=SAD.OBJID ");
		sqlStr.append(" AND ST.SEC_CLASS_CODE_OID=SC.OBJID ");
		sqlStr.append(" AND ST.SEC_TYPE_CODE=ISNS.DET_CLASS_CODE ");
		sqlStr.append(" AND IM.ISIN_OID=ISNS.OBJID ");
		sqlStr.append(" AND IM.MIC_OID=MCS.OBJID ");
		sqlStr.append(" AND AIM.MBR_ID_OID=MBRS.OBJID ");
		sqlStr.append(" AND BLNCS.CSD_ACC_ID_OID=AIM.CSD_ACC_ID_OID ");

		if (!accClass.equals("") || !prtfCode.equals("") || !prtfCode2.equals("")) {
			sqlStr.append(" AND A.OBJID=AIM.CSD_ACC_ID_OID ");
			sqlStr.append(" AND A.ACC_CLASS_OID=AC.OBJID  ");
		}

		// SicilNo
		String registry_no = bagIn.get("REGISTRY_NO").toString();
		if (!registry_no.equals("")) {
			String sqlHintRegistryNo = CacheUtil.getGeneralParamByKeyCode("INSTRUCTIONS_RP013_REGISTRY_NO_HINT", "").getKeyValue();

			sqlStr.append(" AND AIM.CSD_ACC_ID_OID IN ");
			sqlStr.append("( ");
			sqlStr.append(" SELECT " + sqlHintRegistryNo + " AI.CSD_ACC_ID_OID FROM ACCOUNT_IDENTITIES AI,INVESTORS INV  ");
			sqlStr.append(" WHERE AI.RECORD_STATUS = 'A' AND AI.REGISTRY_NO_OID=INV.OBJID AND INV.RECORD_STATUS='A' ");
			sqlStr.append(" AND INV.REGISTRY_NO= ? ) ");
			spOut.put("PARAMS", index++, "-1", registry_no);
		}

		// ÜYE
		String mbr_id = bagIn.get("MBR_ID").toString();
		String mbr_acc_no = bagIn.get("MBR_ACC_NO").toString();
		String mbr_acc_no2 = bagIn.get("MBR_ACC_NO2").toString();

		if (!mbr_id.equals("")) {
			SP mbrSp = ServiceExecuter.executeInNewTx(new SP()
					.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER)
					.put("MEMBER_ID", mbr_id));

			if (!mbrSp.existsKey("MBR_OID"))
				ExceptionHandler.throwCSException("Böyle bir üye bulunmamaktadir!");

			if (!StringUtils.isEmpty(mbr_acc_no) && !StringUtils.isEmpty(mbr_acc_no2)) {
				if (!StringUtils.equals(mbr_acc_no, mbr_acc_no2)) {
					String mbr_id_oid = mbrSp.getAsString("MBR_OID");
					sqlStr.append(" AND BLNCS.MBR_ID_OID= '" + mbr_id_oid + "' ");
				}
			}
			if (StringUtils.isEmpty(mbr_acc_no) && StringUtils.isEmpty(mbr_acc_no2)) {
				String mbr_id_oid = mbrSp.getAsString("MBR_OID");
				sqlStr.append(" AND BLNCS.MBR_ID_OID= '" + mbr_id_oid + "' ");
			}

			sqlStr.append(" AND MBRS.MBR_ID=? ");
			spOut.put("PARAMS", index++, "-1", mbr_id);

		}

		// KIYMET TÜRÜ
		String det_class_code = bagIn.get("DET_CLASS_CODE").toString();
		if (!det_class_code.equals("")) {
			sqlStr.append(" AND ISNS.DET_CLASS_CODE=? ");
			spOut.put("PARAMS", index++, "-1", det_class_code);
		}
		String SEC_CLASS_CODE = bagIn.get("SEC_CLASS_CODE").toString();
		if (!SEC_CLASS_CODE.equals("")) {
			sqlStr.append(" AND SC.SEC_CLASS_CODE=? ");
			spOut.put("PARAMS", index++, "-1", SEC_CLASS_CODE);
		}
		// ISIN
		String isin = bagIn.get("ISIN").toString();
		String isin2 = bagIn.get("ISIN2").toString();
		if (!isin.equals("") && !isin2.equals("") && isin.equals(isin2))
			tekIsin = true;
		else if (!isin.equals("") && isin2.equals(""))
			tekIsin = true;

		if (!(isin.equals("") && isin2.equals("")))
			if (tekIsin) {
				sqlStr.append(" AND ISNS.ISIN = ? ");
				spOut.put("PARAMS", index++, "-1", isin);
			}
			else {
				sqlStr.append(" AND ISNS.ISIN BETWEEN ? AND ? ");
				spOut.put("PARAMS", index++, "-1", isin);
				spOut.put("PARAMS", index++, "-1", isin2);
			}
		// HesapNo

		if (!mbr_acc_no.equals("") && !mbr_acc_no2.equals(""))
			if (mbr_acc_no.equals(mbr_acc_no2)) {
				sqlStr.append(" AND AIM.MBR_ACC_NO = ? ");
				spOut.put("PARAMS", index++, "-1", mbr_acc_no);
			}
			else {
				sqlStr.append(" AND AIM.MBR_ACC_NO BETWEEN ? AND ? ");
				spOut.put("PARAMS", index++, "-1", mbr_acc_no);
				spOut.put("PARAMS", index++, "-1", mbr_acc_no2);
			}
		// Alt HesapNo
		String sub_acc_code = bagIn.get("SUB_ACC_CODE").toString();
		if (!sub_acc_code.equals("")) {
			sqlStr.append(" AND SA.SUB_ACC_CODE=? ");
			spOut.put("PARAMS", index++, "-1", sub_acc_code);
		}
		// hesap sınıfı
		if (!accClass.equals("")) {
			String acc_class_oid = ServiceExecuter.executeInNewTx(new SP()
					.setServiceName(MksServiceEnum.ACCOUNT_GET_ACC_CLASS)
					.put("ACC_CLASS", accClass))
					.getAsString("ACC_CLASS_OID");

			if (StringUtils.isEmpty(acc_class_oid))
				ExceptionHandler.throwCSException("Uyenin boyle bir hesabi bulunmamaktadir!");

			sqlStr.append(" AND A.acc_class_oid  = ? ");
			sqlStr.append(" AND AC.ACC_CLASS = ? ");
			spOut.put("PARAMS", index++, "-1", acc_class_oid);
			spOut.put("PARAMS", index++, "-1", accClass);
		}

		if (!prtfCode.equals("")) {
			sqlStr.append(" AND AIM.CH_MBR_CODE >=? ");
			spOut.put("PARAMS", index++, "-1", prtfCode);
		}
		if (!prtfCode2.equals("")) {
			sqlStr.append(" AND AIM.CH_MBR_CODE <=? ");
			spOut.put("PARAMS", index++, "-1", prtfCode);
		}

		if (!prtfCode.equals("") || !prtfCode2.equals("")) {
			String acc_class_oid2 = ServiceExecuter.executeInNewTx(new SP()
					.setServiceName(MksServiceEnum.ACCOUNT_GET_ACC_CLASS)
					.put("ACC_CLASS", "2"))
					.getAsString("ACC_CLASS_OID");

			String acc_class_oid9 = ServiceExecuter.executeInNewTx(new SP()
					.setServiceName(MksServiceEnum.ACCOUNT_GET_ACC_CLASS)
					.put("ACC_CLASS", "9"))
					.getAsString("ACC_CLASS_OID");

			sqlStr.append("  AND (A.acc_class_oid IN (?,?))  ");
			spOut.put("PARAMS", index++, "-1", acc_class_oid2);
			spOut.put("PARAMS", index++, "-1", acc_class_oid9);
			sqlStr.append("  AND (AC.ACC_CLASS IN ('2', '9'))  ");
		}

		// Bakiye
		float balance_1 = bagIn.get("BALANCE_1").toSimpleFloat();
		float balance_2 = bagIn.get("BALANCE_2").toSimpleFloat();
		String balance_1_str = bagIn.get("BALANCE_1").toString();
		String balance_2_str = bagIn.get("BALANCE_2").toString();
		if (!balance_1_str.equals("")) {
			sqlStr.append(" AND BLNCS.BALANCE>=? ");
			spOut.put("PARAMS", index++, "-1", balance_1);
		}
		if (!balance_2_str.equals("")) {
			sqlStr.append(" AND BLNCS.BALANCE<=? ");
			spOut.put("PARAMS", index++, "-1", balance_2);
		}
		sqlStr.append(" AND BLNCS.BALANCE !=0 ");

		// MIC
		String mic = bagIn.get("MIC").toString();
		if (!"".equals(mic)) {
			sqlStr.append(" AND MCS.MIC=? ");
			spOut.put("PARAMS", index++, "-1", mic);
		}
		/** eğer hem ısın hem mic geliyorsa tek ısın_mic_oidi bulunur. */
		String isin_mic_oid = null;
		if (!"".equals(mic) && tekIsin) {
			SP isinSp = ServiceExecuter.executeInNewTx(new SP()
					.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC)
					.put("ISIN", isin)
					.put("MIC", mic));

			if (!isinSp.existsKey("ISIN_MIC_OID"))
				ExceptionHandler.throwCSException("Böyle bir isin bulunmamaktadir!");
			else {
				isin_mic_oid = (isinSp.getAsString("ISIN_MIC_OID"));
				sqlStr.append(" AND BLNCS.ISIN_MIC_OID = ?");
				spOut.put("PARAMS", index++, "-1", isin_mic_oid);
			}
		}
		/**
		 * ekrandan ısın geliyorsa ve mic gelmiyorsa buna karşılık birden fazla
		 * mic_oid bulunabilir.
		 */
		if (tekIsin && "".equals(mic)) {
			SP sp = new SP();
			sp.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
			sp.put("ISIN", isin);
			sp = ServiceExecuter.executeInNewTx(sp);
			StringBuilder isin_mic_oids = new StringBuilder();

			if (!sp.existsKey("ISIN_MIC", 0, "ISIN_MIC_OID"))
				ExceptionHandler.throwCSException("Böyle bir isin bulunmamaktadir!");

			for (int i = 0; i < sp.getSize("ISIN_MIC"); i++) {
				if (!sp.getAsString("ISIN_MIC", i, "ISIN_MIC_OID").equals("")) {
					isin_mic_oids.append("'");
					isin_mic_oids.append(sp.getAsString("ISIN_MIC", i, "ISIN_MIC_OID"));
					isin_mic_oids.append("'");
				}
				if (i != sp.getSize("ISIN_MIC") - 1)
					isin_mic_oids.append(",");
			}
			if (StringUtils.isNotBlank(isin_mic_oids.toString()))
				sqlStr.append(" AND BLNCS.ISIN_MIC_OID IN (" + isin_mic_oids + ") ");

		}
		sqlStr.append(" ORDER BY ");
		sqlStr.append(" AIM.MBR_ACC_NO, ");
		sqlStr.append(" SC.SEC_CLASS_CODE, MCS.MIC, ISNS.ISIN,SAD.ADD_DEF_CODE, ");
		sqlStr.append(" SA.SUB_ACC_CODE ");

		spOut.put("SQL_STR", sqlStr.toString());
		return spOut;
	}

	/**
	 * Girilen kriterlere gore dogru SQL hintini doner
	 * 
	 * @return
	 */
	public static HashMap<String, String> getSqlHintAndCommentMap(CSBag bagIn) throws CSException {
		String sqlComment = "RP013";
		String sqlHint = "";

		// MBR_ID girilmis
		boolean mbrId = !bagIn.get("MBR_ID").toString().equals("");

		// tek ISIN sorgulaniyor
		boolean isin = (!bagIn.get("ISIN").toString().equals("") && !bagIn.get("ISIN2").toString().equals("")) && bagIn.get("ISIN").toString().equals(bagIn.get("ISIN2").toString());

		// tek MBR_ACC_NO sorgulaniyor
		boolean mbrAccNo = (!bagIn.get("MBR_ACC_NO").toString().equals("") && !bagIn.get("MBR_ACC_NO2").toString().equals(""))
		        && bagIn.get("MBR_ACC_NO").toString().equals(bagIn.get("MBR_ACC_NO2").toString());

		// REGISTRY_NO girilmis
		boolean registryNo = !bagIn.get("REGISTRY_NO").toString().equals("");

		String isZipReport = bagIn.get("FROM").toString();

		if (!mbrId) {
			if (isZipReport.equals("1"))
				sqlComment = "RP013_ZIP";
			else
				sqlComment = "RP013";
			sqlHint = "";
		}
		else if (mbrId && !mbrAccNo && !isin && !registryNo) {
			if (isZipReport.equals("1")) {
				sqlComment = "RP013_ZIP_MBR_ID";
				sqlHint = CacheUtil.getGeneralParamByKeyCode("INSTRUCTIONS_RP013_ZIP_MBR_ID_HINT", "").getKeyValue();
			}
			else {
				sqlComment = "RP013_MBR_ID";
			}
		}
		else if (mbrId && !mbrAccNo && isin && !registryNo) {
			if (isZipReport.equals("1")) {
				sqlComment = "RP013_ZIP_MBR_ID_ISIN";
				sqlHint = CacheUtil.getGeneralParamByKeyCode("INSTRUCTIONS_RP013_ZIP_MBR_ID_ISIN_HINT", "").getKeyValue();
			}
			else {
				sqlComment = "RP013_MBR_ID_ISIN";
				sqlHint = CacheUtil.getGeneralParamByKeyCode("INSTRUCTIONS_RP013_MBR_ID_ISIN_HINT", "").getKeyValue();
			}
		}
		else if (mbrId && !mbrAccNo && registryNo) {
			if (isZipReport.equals("1")) {
				sqlComment = "RP013_ZIP_MBR_ID_REGISTRY_NO";
				sqlHint = CacheUtil.getGeneralParamByKeyCode("INSTRUCTIONS_RP013_ZIP_MBR_ID_REGISTRY_NO_HINT", "").getKeyValue();
			}
			else {
				sqlComment = "RP013_MBR_ID_REGISTRY_NO";
				sqlHint = CacheUtil.getGeneralParamByKeyCode("INSTRUCTIONS_RP013_MBR_ID_REGISTRY_NO_HINT", "").getKeyValue();
			}
		}
		else if (mbrId && mbrAccNo) {
			if (isZipReport.equals("1")) {
				sqlComment = "RP013_ZIP_MBR_ID_MBR_ACC_NO";
				sqlHint = CacheUtil.getGeneralParamByKeyCode("INSTRUCTIONS_RP013_ZIP_MBR_ID_MBR_ACC_NO_HINT", "").getKeyValue();
			}
			else {
				sqlComment = "RP013_MBR_ID_MBR_ACC_NO";
				sqlHint = CacheUtil.getGeneralParamByKeyCode("INSTRUCTIONS_RP013_MBR_ID_MBR_ACC_NO_HINT", "").getKeyValue();
			}
		}

		HashMap<String, String> resultMap = new HashMap<>();
		resultMap.put(KEY_SQL_COMMENT, sqlComment);
		resultMap.put(KEY_SQL_HINT, sqlHint);

		return resultMap;
	}

}