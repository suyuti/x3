/*
 * Created on 19-Feb-2007
 *
 * Window - Preferences - Java - Code Style - Code Templates
 */
package tr.com.mkk.ksp.rightusing.presentation.aurora;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.common.base.SP;

/**
 * @author fsobay
 *
 *         Window - Preferences - Java - Code Style - Code Templates
 */
public class RP050_02 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws CSException {
		SP spOut = new SP();

		String ppUye1 = bagIn.get("ppUye1").toString();
		String ppHesapNo1 = bagIn.get("ppHesapNo1").toString();
		String ppHesapNo2 = bagIn.get("ppHesapNo2").toString();
		String ppIsin1 = bagIn.get("ppIsin1").toString();
		String ppIsin2 = bagIn.get("ppIsin2").toString();
		String ppEkTanim1 = bagIn.get("ppEkTanim1").toString();
		String ppEkTanim2 = bagIn.get("ppEkTanim2").toString();
		String cmbAltHesap1 = bagIn.get("cmbAltHesap1").toString();
		String cmbAltHesap2 = bagIn.get("cmbAltHesap2").toString();
		String dtBaslamaTarihi = bagIn.get("dtBaslamaTarihi").toString();
		String dtBitisTarihi = bagIn.get("dtBitisTarihi").toString();

		StringBuilder strSql = new StringBuilder();

		strSql.append("/*RP50_02 Bedelsiz Hak Kullanım - Hesap*/ ");
		strSql.append("SELECT MEMBERS.MBR_ID as UYE_KODU, ");
		strSql.append("ISIHR.ISIN as ISIN, ");
		strSql.append(
				"SEC_ADDITIONAL_DEFS.ADD_DEF_CODE as EK_TANIM,SUM(SEC_RIGHT_USERS.BAL_SUBJECT_TO_RU)/(SELECT COUNT(S.OBJID) from SEC_RU_INFO_WOP s where s.RECORD_STATUS = 'A' and s.RU_INFOS_OID = SEC_RU_INFO_WOP.RU_INFOS_OID) as KULLANILAN_BAKIYE,");
		strSql.append("to_char(SEC_RIGHT_USERS.RU_PROCESS_DATE, 'DD/MM/YYYY') as ISLEM_TARIHI, ");
		strSql.append(
				"SUM(SEC_RU_INFO_WOP.RU_RATIO)/(count(SEC_RIGHT_USERS.objid)/(select count(s.objid) from SEC_RU_INFO_WOP s where s.RECORD_STATUS = 'A' and s.RU_INFOS_OID = SEC_RU_INFO_WOP.RU_INFOS_OID )) as BEDELSIZ_ORANI, ");
		strSql.append("ISAK.ISIN as VERILEN_ISIN, ");
		strSql.append("ACCS_IN_MBRS.MBR_ACC_NO as HESAP_NO, ");
		strSql.append("SUB_ACCOUNTS.SUB_ACC_CODE as ALT_HESAP, ");
		strSql.append(
				"SUM(SEC_RIGHT_USERS.AMOUNT)/(SELECT COUNT(S.OBJID) from SEC_RU_INFO_WOP s where s.RECORD_STATUS = 'A' and s.RU_INFOS_OID = SEC_RU_INFO_WOP.RU_INFOS_OID) as VERILEN_KIYMET_ADEDI ");
		strSql.append(
				"FROM SEC_RU_INFOS, SEC_RU_INFO_WOP, SEC_RIGHT_USERS, ACCS_IN_MBRS, MEMBERS, ISINS_MICS IMIHR, ISINS ISIHR, SEC_ADDITIONAL_DEFS, ");
		strSql.append("ISINS_MICS IMAK, ISINS ISAK, SUB_ACCOUNTS ");
		strSql.append("WHERE ");
		strSql.append("SEC_RU_INFO_WOP.RECORD_STATUS='A' AND ");
		strSql.append("SEC_RU_INFOS.RECORD_STATUS = 'A' AND ");
		strSql.append("SEC_RIGHT_USERS.RECORD_STATUS = 'A' AND ");
		strSql.append("ACCS_IN_MBRS.RECORD_STATUS = 'A' AND ");
		strSql.append("MEMBERS.RECORD_STATUS = 'A' AND ");
		strSql.append("IMIHR.RECORD_STATUS = 'A' AND ");
		strSql.append("ISIHR.RECORD_STATUS = 'A' AND ");
		strSql.append("SEC_ADDITIONAL_DEFS.RECORD_STATUS = 'A' AND ");
		strSql.append("IMAK.RECORD_STATUS = 'A' AND ");
		strSql.append("ISAK.RECORD_STATUS = 'A' AND ");
		strSql.append("SUB_ACCOUNTS.RECORD_STATUS = 'A' AND ");
		strSql.append("SEC_RU_INFO_WOP.RU_INFOS_OID = SEC_RU_INFOS.OBJID AND ");
		strSql.append("SEC_RU_INFO_WOP.RU_INFOS_OID = SEC_RIGHT_USERS.RU_INFOS_OID AND ");
		strSql.append("ACCS_IN_MBRS.CSD_ACC_ID_OID = SEC_RIGHT_USERS.ACC_ID_OID AND ");
		strSql.append("MEMBERS.OBJID = ACCS_IN_MBRS.MBR_ID_OID AND ");
		strSql.append("IMIHR.OBJID = SEC_RU_INFOS.ISIN_MIC_OID AND ");
		strSql.append("ISIHR.OBJID = IMIHR.ISIN_OID AND ");
		strSql.append("IMAK.OBJID = SEC_RIGHT_USERS.ISIN_MIC_OID AND ");
		strSql.append("ISAK.OBJID = IMAK.ISIN_OID AND ");
		strSql.append("SEC_ADDITIONAL_DEFS.OBJID = SEC_RIGHT_USERS.ADD_DEF_CODE_OID AND ");
		strSql.append("SUB_ACCOUNTS.OBJID = SEC_RIGHT_USERS.SUB_ACC_CODE_OID AND ");
		strSql.append("SEC_RIGHT_USERS.OP_STAT = 'OK' AND ");
		strSql.append("SEC_RIGHT_USERS.RU_TYPE = '02' ");

		if (!StringUtils.isEmpty(ppUye1)) {
			strSql.append(" AND (MEMBERS.MBR_ID = ?) ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", ppUye1);
		}

		if ((!StringUtils.isEmpty(ppHesapNo1)) && (!StringUtils.isEmpty(ppHesapNo2))) {
			strSql.append(" AND ACCS_IN_MBRS.MBR_ACC_NO BETWEEN ? AND ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", ppHesapNo1);
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", ppHesapNo2);
		}

		else if (!StringUtils.isEmpty(ppHesapNo1)) {
			strSql.append(" AND ACCS_IN_MBRS.MBR_ACC_NO >= ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", ppHesapNo1);
		}

		else if (!StringUtils.isEmpty(ppHesapNo2)) {
			strSql.append(" AND ACCS_IN_MBRS.MBR_ACC_NO <= ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", ppHesapNo2);
		}

		if ((!StringUtils.isEmpty(ppIsin1)) && (!StringUtils.isEmpty(ppIsin2))) {
			strSql.append(" AND ISIHR.ISIN BETWEEN ? AND ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", ppIsin1);
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", ppIsin2);
		}

		else if (!StringUtils.isEmpty(ppIsin1)) {
			strSql.append(" AND ISIHR.ISIN  >= ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", ppIsin1);
		}

		else if (!StringUtils.isEmpty(ppIsin2)) {
			strSql.append(" AND ISIHR.ISIN  <= ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", ppIsin2);
		}

		if ((!StringUtils.isEmpty(ppEkTanim1)) && (!StringUtils.isEmpty(ppEkTanim2))) {
			strSql.append(" AND SEC_ADDITIONAL_DEFS.ADD_DEF_CODE BETWEEN ? AND ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", ppEkTanim1);
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", ppEkTanim2);
		}
		else if (!StringUtils.isEmpty(ppEkTanim1)) {
			strSql.append(" AND SEC_ADDITIONAL_DEFS.ADD_DEF_CODE >= ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", ppEkTanim1);
		}

		else if (!StringUtils.isEmpty(ppEkTanim2)) {
			strSql.append(" AND SEC_ADDITIONAL_DEFS.ADD_DEF_CODE <= ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", ppEkTanim2);
		}

		if ((!StringUtils.isEmpty(cmbAltHesap1)) && (!StringUtils.isEmpty(cmbAltHesap2))) {
			strSql.append(" AND SUB_ACCOUNTS.SUB_ACC_CODE BETWEEN ? AND ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", cmbAltHesap1);
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", cmbAltHesap2);
		}
		else if (!StringUtils.isEmpty(cmbAltHesap1)) {
			strSql.append(" AND SUB_ACCOUNTS.SUB_ACC_CODE >= ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", cmbAltHesap1);
		}

		else if (!StringUtils.isEmpty(cmbAltHesap2)) {
			strSql.append(" AND SUB_ACCOUNTS.SUB_ACC_CODE <= ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", cmbAltHesap2);
		}

		if ((!StringUtils.isEmpty(dtBaslamaTarihi)) && (!StringUtils.isEmpty(dtBitisTarihi))) {
			strSql.append(" AND SEC_RIGHT_USERS.RU_PROCESS_DATE BETWEEN TO_DATE(?,'YYYYMMDD') AND TO_DATE(?,'YYYYMMDD') ");
			strSql.append(" AND (sec_ru_infos.TRANS_DATE BETWEEN TO_DATE (?, 'YYYYMMDD') AND TO_DATE (?, 'YYYYMMDD') ");
			strSql.append("  or sec_ru_infos.CAP_INC_DATE BETWEEN TO_DATE (?, 'YYYYMMDD')  AND TO_DATE (?, 'YYYYMMDD') ) ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", dtBaslamaTarihi);
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", dtBitisTarihi);
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", dtBaslamaTarihi);
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", dtBitisTarihi);
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", dtBaslamaTarihi);
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", dtBitisTarihi);
		}
		else if (!StringUtils.isEmpty(dtBaslamaTarihi)) {
			strSql.append(" AND SEC_RIGHT_USERS.RU_PROCESS_DATE >= TO_DATE(?,'YYYYMMDD') ");
			strSql.append(" and ( sec_ru_infos.TRANS_DATE >= TO_DATE (?, 'YYYYMMDD') ");
			strSql.append(" or sec_ru_infos.CAP_INC_DATE >= TO_DATE (?, 'YYYYMMDD')) ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", dtBaslamaTarihi);
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", dtBaslamaTarihi);
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", dtBaslamaTarihi);
		}

		else if (!StringUtils.isEmpty(dtBitisTarihi)) {
			strSql.append(" AND SEC_RIGHT_USERS.RU_PROCESS_DATE <= TO_DATE(?,'YYYYMMDD') ");
			strSql.append(" and ( sec_ru_infos.TRANS_DATE <= TO_DATE (?, 'YYYYMMDD') ");
			strSql.append(" or sec_ru_infos.CAP_INC_DATE <= TO_DATE (?, 'YYYYMMDD')) ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", dtBitisTarihi);
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", dtBitisTarihi);
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", dtBitisTarihi);
		}

		strSql.append(" AND sec_right_users.ru_infos_oid = sec_ru_infos.OBJID ");
		strSql.append(" AND sec_right_users.MBR_ID_OID =members.objid ");
		strSql.append("GROUP BY MEMBERS.MBR_ID, ISIHR.ISIN, SEC_ADDITIONAL_DEFS.ADD_DEF_CODE, SEC_RIGHT_USERS.RU_PROCESS_DATE, ");
		strSql.append("ISAK.ISIN, ACCS_IN_MBRS.MBR_ACC_NO, SUB_ACCOUNTS.SUB_ACC_CODE, SEC_RU_INFO_WOP.RU_INFOS_OID ");
		strSql.append(
				"ORDER BY TO_CHAR(SEC_RIGHT_USERS.RU_PROCESS_DATE, 'YYYYMMDD'), ISAK.ISIN, MEMBERS.MBR_ID, ACCS_IN_MBRS.MBR_ACC_NO, SUB_ACCOUNTS.SUB_ACC_CODE");

		spOut.put("SQL_STR", strSql.toString());
		return spOut;
	}
}
