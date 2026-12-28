
package tr.com.mkk.ksp.distress.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.common.base.SP;

public class RP286 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws Exception {

		final String FROM_SCREEN = "0";

		StringBuilder sqlStr = new StringBuilder();

		int index = 0;
		SP spOut = new SP();

		if (bagIn.existsBagKey("FROM") && bagIn.get("FROM").toString().equals(FROM_SCREEN)) {
			sqlStr.append("SELECT * FROM ( ");
		}

		sqlStr.append("SELECT /* RP286 - Ödenmemiş Temettüsü Olan Hesap Raporu  */ DISTINCT ");
		sqlStr.append("m.MBR_ID as UYE_KODU, ");
		sqlStr.append("aim.MBR_ACC_NO as HESAP_NO, ");
		sqlStr.append("mic.MIC, ");
		sqlStr.append("i.ISIN, ");
		sqlStr.append("sri.RU_REFNO as HK_REFERANS_NO, ");
		sqlStr.append("sum(sru.amount) TUTAR ");
		sqlStr.append("FROM ");
		sqlStr.append("SEC_RIGHT_USERS sru, ");
		sqlStr.append("SUB_ACCOUNTS sa, ");
		sqlStr.append("ACCOUNT_IDENTITIES ai, ");
		sqlStr.append("SEC_RU_INFOS sri, ");
		sqlStr.append("ACCS_IN_MBRS aim, ");
		sqlStr.append("MEMBERS m, ");
		sqlStr.append("ISINS_MICS im, ");
		sqlStr.append("MICS mic, ");
		sqlStr.append("ISINS i ");
		sqlStr.append("WHERE ");
		sqlStr.append("sru.RU_TYPE in ('" + KSPConstants.RU_OPCODE_TEMETTU_MAHSUP + "','" + KSPConstants.RU_OPCODE_TEMETTU_BRUT + "','"
				+ KSPConstants.RU_OPCODE_TEMETTU_NET + "') ");
		sqlStr.append("AND sru.OP_STAT = 'GR' ");
		sqlStr.append("AND sru.amount > 0 ");
		sqlStr.append("AND sru.MKK_DIST_FLAG = 'T' ");
		sqlStr.append("AND sru.SUB_ACC_CODE_OID = sa.OBJID ");
		sqlStr.append("AND sa.SUB_ACC_CODE = '" + KSPConstants.HACZ + "' ");
		sqlStr.append("AND sru.ACC_ID_OID = ai.CSD_ACC_ID_OID ");
		sqlStr.append("AND ai.csd_acc_id_oid IN ( ");
		sqlStr.append("SELECT ai2.CSD_ACC_ID_OID ");
		sqlStr.append("FROM DIST_INFOS di, ");
		sqlStr.append("MBR_USERS mu, ");
		sqlStr.append("MBR_USER_TYPES mut, ");
		sqlStr.append("ACCOUNT_IDENTITIES ai2 ");
		sqlStr.append("WHERE di.record_status = 'A' ");
		sqlStr.append("AND mu.record_status = 'A' ");
		sqlStr.append("AND mut.record_status = 'A' ");
		sqlStr.append("AND ai2.record_status = 'A' ");
		sqlStr.append("AND di.mbr_usercode = mu.mbr_usercode ");
		sqlStr.append("AND ai2.registry_no_oid = di.inv_regno_oid ");
		sqlStr.append("AND mu.mbr_user_type = mut.objid ");
		sqlStr.append("AND mut.user_mbr_type = '1' ");
		sqlStr.append("AND di.dist_removal_flag = 'T' ");
		sqlStr.append("AND ai2.csd_acc_id_oid NOT IN ( ");
		sqlStr.append("SELECT ai2.csd_acc_id_oid ");
		sqlStr.append("FROM dist_infos di, ");
		sqlStr.append("mbr_users mu, ");
		sqlStr.append("mbr_user_types mut, ");
		sqlStr.append("account_identities ai2 ");
		sqlStr.append("WHERE di.record_status = 'A' ");
		sqlStr.append("AND mu.record_status = 'A' ");
		sqlStr.append("AND mut.record_status = 'A' ");
		sqlStr.append("AND ai2.record_status = 'A' ");
		sqlStr.append("AND di.mbr_usercode = mu.mbr_usercode ");
		sqlStr.append("AND ai2.registry_no_oid = di.inv_regno_oid ");
		sqlStr.append("AND mu.mbr_user_type = mut.objid ");
		sqlStr.append("AND mut.user_mbr_type = '1' ");
		sqlStr.append("AND (di.dist_removal_flag != 'T' ");
		sqlStr.append("OR di.dist_removal_flag IS NULL ");
		sqlStr.append("))) ");
		sqlStr.append("AND sru.RU_INFOS_OID = sri.OBJID ");
		sqlStr.append("AND ai.CSD_ACC_ID_OID = aim.CSD_ACC_ID_OID ");
		sqlStr.append("AND ai.MBR_ID_OID = m.OBJID ");
		sqlStr.append("AND sri.ISIN_MIC_OID = im.OBJID ");
		sqlStr.append("AND im.ISIN_OID = i.OBJID ");
		sqlStr.append("AND im.MIC_OID = mic.OBJID ");
		sqlStr.append("AND mic.RECORD_STATUS = 'A' ");
		sqlStr.append("AND im.RECORD_STATUS = 'A' ");
		sqlStr.append("AND i.RECORD_STATUS = 'A' ");
		sqlStr.append("AND m.RECORD_STATUS = 'A' ");
		sqlStr.append("AND aim.RECORD_STATUS = 'A' ");
		sqlStr.append("AND sru.RECORD_STATUS = 'A' ");
		sqlStr.append("AND sa.RECORD_STATUS = 'A' ");
		sqlStr.append("AND ai.RECORD_STATUS = 'A' ");
		sqlStr.append("AND sri.RECORD_STATUS = 'A' ");

		String mbrId = bagIn.get("MBR_ID").toString();
		if (!mbrId.equals("")) {
			sqlStr.append("AND m.MBR_ID = ? ");
			spOut.put("PARAMS", index++, "-1", mbrId);
		}

		String mbrAccNoStart = bagIn.get("MBR_ACC_NO_START").toString();
		String mbrAccNoEnd = bagIn.get("MBR_ACC_NO_END").toString();
		if (!"".equals(mbrAccNoStart) && !"".equals(mbrAccNoEnd)) {
			sqlStr.append("AND aim.MBR_ACC_NO BETWEEN ? AND ? ");
			spOut.put("PARAMS", index++, "-1", mbrAccNoStart);
			spOut.put("PARAMS", index++, "-1", mbrAccNoEnd);
		}
		else if (!"".equals(mbrAccNoStart)) {
			sqlStr.append("AND aim.MBR_ACC_NO >= ? ");
			spOut.put("PARAMS", index++, "-1", mbrAccNoStart);
		}
		else if (!"".equals(mbrAccNoEnd)) {
			sqlStr.append("AND aim.MBR_ACC_NO <= ? ");
			spOut.put("PARAMS", index++, "-1", mbrAccNoEnd);
		}

		String isinStart = bagIn.get("ISIN_START").toString();
		String isinEnd = bagIn.get("ISIN_END").toString();
		if (!"".equals(isinStart) && !"".equals(isinEnd)) {
			sqlStr.append("AND i.ISIN BETWEEN ? AND ? ");
			spOut.put("PARAMS", index++, "-1", isinStart);
			spOut.put("PARAMS", index++, "-1", isinEnd);
		}
		else if (!"".equals(isinStart)) {
			sqlStr.append("AND i.ISIN >= ? ");
			spOut.put("PARAMS", index++, "-1", isinStart);
		}
		else if (!"".equals(isinEnd)) {
			sqlStr.append("AND i.ISIN <= ? ");
			spOut.put("PARAMS", index++, "-1", isinEnd);
		}

		sqlStr.append("GROUP BY m.mbr_id, aim.mbr_acc_no, mic.mic, i.isin, sri.ru_refno ");

		sqlStr.append("ORDER BY m.MBR_ID,aim.MBR_ACC_NO,mic.MIC,i.ISIN,sri.RU_REFNO ");

		if (bagIn.existsBagKey("FROM") && bagIn.get("FROM").toString().equals(FROM_SCREEN)) {
			sqlStr.append(") ");
		}

		spOut.put("SQL_STR", sqlStr.toString());
		return spOut;
	}
}
