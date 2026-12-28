/*
 * Created on 30.Haz.2004
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.exchangeban.presentation.aurora;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.report.AbstractReport;

/**
 * Java class to produce the report SQL for RP105 report.
 * 
 * @author Özlem Ataş
 * @author seren
 *
 */
public class RP105 extends AbstractReport {

	private static final String FROM_SCREEN = "0";
	private static final String INV_BANNED_YES = "Y";
	private static final String INV_BANNED_NO = "N";

	public SP generateSQLString(CSBag inBag) throws CSException, KSPException {

		StringBuilder sqlStr = new StringBuilder();
		SP sqlSp = new SP();
		int index = 0;

		String yasakliYatirimci = inBag.get("YASAK_TIPI").toString();

		if (inBag.existsBagKey("FROM") && inBag.get("FROM").toString().equals(FROM_SCREEN))
			sqlStr.append("SELECT * FROM (");

		sqlStr.append("SELECT /* RP105 YASAKLI KIYMET İÇEREN HESAP RAPORU*/ ");
		sqlStr.append("M.MBR_ID KURUM_KODU, ");
		sqlStr.append("? TARIH, ");
		sqlStr.append("AIM.MBR_ACC_NO HESAP, ");
		sqlStr.append("AC.ACC_CLASS_DESC HESAP_TIPI, ");
		sqlStr.append("INV.REGISTRY_NO SICIL_NO, ");
		sqlStr.append("TRIM(INV.FIRST_NAME || ' ' || INV.LAST_NAME || ' ' || INV.TITLE) AD_SOYAD_UNVAN, ");
		sqlStr.append("I.ISIN ISIN, ");
		sqlStr.append("I.ISIN_DESC ISIN_ACIKLAMA, ");
		sqlStr.append("SAD.ADD_DEF_CODE EK_TANIM, ");
		sqlStr.append("SAD.ADD_DEF_DESC EK_TANIM_ACIKLAMA, ");
		sqlStr.append("SA.SUB_ACC_CODE ALT_HESAP, ");
		sqlStr.append("B.BALANCE BAKIYE, ");
		sqlStr.append("DECODE(INV.INV_STAT,'B','EVET', 'HAYIR') YASAKLI_YATIRIMCI ");

		sqlStr.append("FROM ");
		sqlStr.append("INVESTORS INV, ");
		sqlStr.append("BALANCES B, ");
		sqlStr.append("SUB_ACCOUNTS SA, ");
		sqlStr.append("SEC_ADDITIONAL_DEFS SAD, ");
		sqlStr.append("ISINS I, ");
		sqlStr.append("ACCOUNT_CLASSES AC, ");
		sqlStr.append("ACCS_IN_MBRS AIM, ");
		sqlStr.append("MEMBERS M, ");
		sqlStr.append("ACCOUNT_IDENTITIES AI, ");
		sqlStr.append("ISINS_MICS IM, ");
		sqlStr.append("ACCOUNTS ACC ");

		sqlStr.append("WHERE ");
		sqlStr.append("B.ISIN_MIC_OID = IM.OBJID  ");
		sqlStr.append("AND I.OBJID = IM.ISIN_OID ");
		sqlStr.append("AND B.CSD_ACC_ID_OID = AIM.CSD_ACC_ID_OID ");
		sqlStr.append("AND B.CSD_ACC_ID_OID = AI.CSD_ACC_ID_OID ");
		sqlStr.append("AND AI.REGISTRY_NO_OID = INV.OBJID ");
		sqlStr.append("AND ACC.OBJID = B.CSD_ACC_ID_OID ");
		sqlStr.append("AND ACC.ACC_CLASS_OID = AC.OBJID ");
		sqlStr.append("AND AIM.MBR_ID_OID = M.OBJID ");
		sqlStr.append("AND SUBSTR(SAD.ADD_DEF_CODE,4,1) = 'Y' ");
		sqlStr.append("AND SA.OBJID = B.SUB_ACC_CODE_OID ");
		sqlStr.append("AND SAD.OBJID = B.ADD_DEF_CODE_OID ");
		sqlStr.append("AND B.IS_LAST = 'E' ");
		sqlStr.append("AND B.BALANCE > 0 ");
		sqlStr.append("AND INV.RECORD_STATUS ='A' ");
		sqlStr.append("AND SA.RECORD_STATUS ='A' ");
		sqlStr.append("AND SAD.RECORD_STATUS ='A' ");
		sqlStr.append("AND I.RECORD_STATUS ='A' ");
		sqlStr.append("AND AC.RECORD_STATUS ='A' ");
		sqlStr.append("AND AIM.RECORD_STATUS ='A' ");
		sqlStr.append("AND M.RECORD_STATUS ='A' ");
		sqlStr.append("AND AI.RECORD_STATUS ='A' ");
		sqlStr.append("AND IM.RECORD_STATUS ='A' ");
		sqlStr.append("AND ACC.RECORD_STATUS ='A' ");

		if (yasakliYatirimci.equals(INV_BANNED_YES)) {
			sqlStr.append("AND INV.INV_STAT = 'B' ");
		}
		else if (yasakliYatirimci.equals(INV_BANNED_NO))
			sqlStr.append("AND INV.INV_STAT != 'B' ");

		sqlSp.put("PARAMS", index++, "-1", MKKDateTimeUtil.formatAsDateSlash());

		String mbrIdStart = inBag.get("KURUM_KODU1").toString();
		String mbrIdEnd = inBag.get("KURUM_KODU2").toString();
		if (StringUtils.isNotEmpty(mbrIdStart) && StringUtils.isNotEmpty(mbrIdEnd)) {
			sqlStr.append("AND M.MBR_ID BETWEEN ? AND ? ");
			sqlSp.put("PARAMS", index++, "-1", mbrIdStart);
			sqlSp.put("PARAMS", index++, "-1", mbrIdEnd);
		}
		else if (StringUtils.isNotEmpty(mbrIdStart)) {
			sqlStr.append("AND M.MBR_ID >=  ? ");
			sqlSp.put("PARAMS", index++, "-1", mbrIdStart);
		}
		else if (StringUtils.isNotEmpty(mbrIdEnd)) {
			sqlStr.append("AND M.MBR_ID <=  ? ");
			sqlSp.put("PARAMS", index++, "-1", mbrIdEnd);
		}

		String mbrAccNoStart = inBag.get("HESAP_NO1").toString();
		String mbrAccNoEnd = inBag.get("HESAP_NO2").toString();
		if (StringUtils.isNotEmpty(mbrAccNoStart) && StringUtils.isNotEmpty(mbrAccNoEnd)) {
			sqlStr.append("AND AIM.MBR_ACC_NO BETWEEN ? AND ? ");
			sqlSp.put("PARAMS", index++, "-1", mbrAccNoStart);
			sqlSp.put("PARAMS", index++, "-1", mbrAccNoEnd);
		}
		else if (StringUtils.isNotEmpty(mbrAccNoStart)) {
			sqlStr.append("AND AIM.MBR_ACC_NO >=  ? ");
			sqlSp.put("PARAMS", index++, "-1", mbrAccNoStart);
		}
		else if (StringUtils.isNotEmpty(mbrAccNoEnd)) {
			sqlStr.append("AND AIM.MBR_ACC_NO <=  ? ");
			sqlSp.put("PARAMS", index++, "-1", mbrAccNoEnd);
		}

		String regNoStart = inBag.get("SICIL_NO1").toString();
		String regNoEnd = inBag.get("SICIL_NO2").toString();
		if (StringUtils.isNotEmpty(regNoStart) && StringUtils.isNotEmpty(regNoEnd)) {
			sqlStr.append("AND INV.REGISTRY_NO BETWEEN ? AND ? ");
			sqlSp.put("PARAMS", index++, "-1", regNoStart);
			sqlSp.put("PARAMS", index++, "-1", regNoEnd);
		}
		else if (StringUtils.isNotEmpty(regNoStart)) {
			sqlStr.append("AND INV.REGISTRY_NO >=  ? ");
			sqlSp.put("PARAMS", index++, "-1", regNoStart);
		}
		else if (StringUtils.isNotEmpty(regNoEnd)) {
			sqlStr.append("AND INV.REGISTRY_NO <=  ? ");
			sqlSp.put("PARAMS", index++, "-1", regNoEnd);
		}

		String isinStart = inBag.get("ISIN1").toString();
		String isinEnd = inBag.get("ISIN2").toString();
		if (StringUtils.isNotEmpty(isinStart) && StringUtils.isNotEmpty(isinEnd)) {
			sqlStr.append(" AND I.ISIN BETWEEN ? AND ? ");
			sqlSp.put("PARAMS", index++, "-1", isinStart);
			sqlSp.put("PARAMS", index++, "-1", isinEnd);
		}
		else if (StringUtils.isNotEmpty(isinStart)) {
			sqlStr.append("AND I.ISIN >=  ? ");
			sqlSp.put("PARAMS", index++, "-1", isinStart);
		}
		else if (StringUtils.isNotEmpty(isinEnd)) {
			sqlStr.append("AND I.ISIN <=  ? ");
			sqlSp.put("PARAMS", index++, "-1", isinEnd);
		}

		String addDefCodeStart = inBag.get("EK_TANIM1").toString();
		String addDefCodeEnd = inBag.get("EK_TANIM2").toString();
		if (StringUtils.isNotEmpty(addDefCodeStart) && StringUtils.isNotEmpty(addDefCodeEnd)) {
			sqlStr.append("AND SAD.ADD_DEF_CODE BETWEEN ? AND ? ");
			sqlSp.put("PARAMS", index++, "-1", addDefCodeStart);
			sqlSp.put("PARAMS", index++, "-1", addDefCodeEnd);
		}
		else if (StringUtils.isNotEmpty(addDefCodeStart)) {
			sqlStr.append("AND SAD.ADD_DEF_CODE >=  ? ");
			sqlSp.put("PARAMS", index++, "-1", addDefCodeStart);
		}
		else if (StringUtils.isNotEmpty(addDefCodeEnd)) {
			sqlStr.append("AND SAD.ADD_DEF_CODE <=  ? ");
			sqlSp.put("PARAMS", index++, "-1", addDefCodeEnd);
		}

		sqlStr.append("ORDER BY KURUM_KODU, HESAP ");

		if (inBag.existsBagKey("FROM") && inBag.get("FROM").toString().equals(FROM_SCREEN))
			sqlStr.append(" ) ");

		sqlSp.put("SQL_STR", sqlStr.toString());
		return sqlSp;
	}

}
