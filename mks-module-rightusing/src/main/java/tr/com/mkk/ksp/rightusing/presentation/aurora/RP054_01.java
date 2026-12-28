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
 * @author ecirpan
 *
 *         Window - Preferences - Java - Code Style - Code Templates
 */
public class RP054_01 extends AbstractReport {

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
		String dtOdemeBaslama = bagIn.get("dtOdemeBaslama").toString();
		String dtOdemeBitis = bagIn.get("dtOdemeBitis").toString();
		String chkHaczOpozHaric = bagIn.get("chkHaczOpozHaric").toBoolean() == false ? "0" : "1";

		StringBuilder strSql = new StringBuilder();

		strSql.append("/*RP054_01 Ortaklıktan Çıkarma Nkit Kullanım*/ ");
		strSql.append("SELECT MIHR.MBR_ID AS IHR_UYE_KODU, ");
		strSql.append("ISINS.ISIN AS ISIN,  ");
		strSql.append("SEC_ADDITIONAL_DEFS.ADD_DEF_CODE AS EK_TANIM,SUM(SEC_RIGHT_USERS.BAL_SUBJECT_TO_RU) as KULLANILAN_BAKIYE, ");
		strSql.append("TO_CHAR(sec_ru_infos.trans_date, 'DD/MM/YYYY') ");
		strSql.append(" islem_tarihi,");
		strSql.append("to_char(CORRBANK_ACC_TRANSACTIONS.CORRBANK_TRANS_DATE, 'DD/MM/YYYY') AS ODEME_TARIHI, ");
		strSql.append("SEC_RU_SQUEEZE_OUT.SQU_OUT_NET_RATIO AS NET_ORAN, ");
		strSql.append("MAK.MBR_ID AK_UYE_KODU, ");
		strSql.append("SUM(DECODE(SEC_RIGHT_USERS.RU_TYPE, '18', SEC_RIGHT_USERS.AMOUNT)) AS ODEME_MIKTARI, ");
		strSql.append(
				"DECODE(SEC_RIGHT_USERS.OP_STAT, 'GR', 'GİRİŞ', 'OL', 'MKK DAĞITIM', 'OK', 'MB DAĞITIM','GO','GİRİŞ','OM','ÖDENMEDİ','') AS DURUM_KODU ");
		strSql.append(
				"FROM SEC_RU_SQUEEZE_OUT, SEC_RU_INFOS, SEC_RIGHT_USERS, MEMBERS MIHR, ISINS, ISINS_MICS, SEC_ADDITIONAL_DEFS, MEMBERS MAK, ACCS_IN_MBRS, SUB_ACCOUNTS, CORRBANK_ACC_TRANSACTIONS ");
		strSql.append("WHERE ");
		strSql.append("SEC_RU_SQUEEZE_OUT.RECORD_STATUS = 'A' AND ");

		strSql.append("(CORRBANK_ACC_TRANSACTIONS.RECORD_STATUS(+) = 'A' )AND ");
		strSql.append("SEC_RIGHT_USERS.CORR_BANK_TRANS_OID = CORRBANK_ACC_TRANSACTIONS.OBJID(+) AND ");

		strSql.append("SEC_RU_INFOS.RECORD_STATUS = 'A' AND ");
		strSql.append("SEC_RIGHT_USERS.RECORD_STATUS = 'A' AND ");
		strSql.append("MIHR.RECORD_STATUS = 'A' AND ");
		strSql.append("ISINS.RECORD_STATUS = 'A' AND ");
		strSql.append("ISINS_MICS.RECORD_STATUS = 'A' AND ");
		strSql.append("SEC_ADDITIONAL_DEFS.RECORD_STATUS = 'A' AND ");
		strSql.append("MAK.RECORD_STATUS = 'A' AND ");
		strSql.append("ACCS_IN_MBRS.RECORD_STATUS = 'A' AND ");
		strSql.append("SUB_ACCOUNTS.RECORD_STATUS = 'A' AND ");
		strSql.append("SEC_RU_INFOS.OBJID = SEC_RU_SQUEEZE_OUT.RU_INFOS_OID AND ");
		strSql.append("SUB_ACCOUNTS.OBJID = SEC_RIGHT_USERS.SUB_ACC_CODE_OID AND ");
		strSql.append("SEC_RU_SQUEEZE_OUT.RU_INFOS_OID = SEC_RIGHT_USERS.RU_INFOS_OID AND ");
		strSql.append("MIHR.OBJID = SEC_RU_INFOS.MBR_ID_OID AND ");
		strSql.append("ISINS_MICS.OBJID = SEC_RU_INFOS.ISIN_MIC_OID AND ");
		strSql.append("ISINS.OBJID = ISINS_MICS.ISIN_OID AND ");
		strSql.append("SEC_ADDITIONAL_DEFS.OBJID = SEC_RIGHT_USERS.ADD_DEF_CODE_OID AND ");
		strSql.append("ACCS_IN_MBRS.CSD_ACC_ID_OID = SEC_RIGHT_USERS.ACC_ID_OID AND ");
		strSql.append("MAK.OBJID = ACCS_IN_MBRS.MBR_ID_OID AND ");
		strSql.append("SEC_RIGHT_USERS.RU_TYPE IN ('18') ");

		if (!StringUtils.isEmpty(ppUye1)) {
			strSql.append(" AND (MAK.MBR_ID = ?) ");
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
			strSql.append(" AND ISINS.ISIN BETWEEN ? AND ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", ppIsin1);
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", ppIsin2);
		}

		else if (!StringUtils.isEmpty(ppIsin1)) {
			strSql.append(" AND ISINS.ISIN  >= ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", ppIsin1);
		}

		else if (!StringUtils.isEmpty(ppIsin2)) {
			strSql.append(" AND ISINS.ISIN  <= ? ");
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

			strSql.append(" AND sec_ru_infos.trans_date BETWEEN TO_DATE (?, 'YYYYMMDD') AND TO_DATE (?, 'YYYYMMDD') ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", dtBaslamaTarihi);
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", dtBitisTarihi);
		}

		else if (!StringUtils.isEmpty(dtBaslamaTarihi)) {
			strSql.append(" AND sec_ru_infos.trans_date >= TO_DATE(?,'YYYYMMDD') ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", dtBaslamaTarihi);
		}

		else if (!StringUtils.isEmpty(dtBitisTarihi)) {

			strSql.append(" AND sec_ru_infos.trans_date <= TO_DATE(?,'YYYYMMDD') ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", dtBitisTarihi);
		}
		if ((!StringUtils.isEmpty(dtOdemeBaslama)) && (!StringUtils.isEmpty(dtOdemeBitis))) {

			strSql.append(" AND CORRBANK_ACC_TRANSACTIONS.CORRBANK_TRANS_DATE BETWEEN TO_DATE (?, 'YYYYMMDD') AND TO_DATE (?, 'YYYYMMDD') ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", dtOdemeBaslama);
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", dtOdemeBitis);
		}

		else if (!StringUtils.isEmpty(dtOdemeBaslama)) {

			strSql.append(" AND CORRBANK_ACC_TRANSACTIONS.CORRBANK_TRANS_DATE >= TO_DATE(?,'YYYYMMDD') ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", dtOdemeBaslama);
		}
		else if (!StringUtils.isEmpty(dtOdemeBitis)) {

			strSql.append(" AND CORRBANK_ACC_TRANSACTIONS.CORRBANK_TRANS_DATE <= TO_DATE(?,'YYYYMMDD') ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", dtOdemeBitis);
		}

		if (!StringUtils.isEmpty(chkHaczOpozHaric) && chkHaczOpozHaric.equals("1")) {
			strSql.append("AND	 SEC_RIGHT_USERS.MKK_DIST_FLAG = 'F' ");
		}

		strSql.append(" AND mak.objid = sec_right_users.mbr_id_oid ");
		strSql.append(" AND sec_right_users.ru_infos_oid = sec_ru_infos.OBJID ");
		strSql.append(" AND sec_right_users.ISIN_MIC_OID = sec_ru_infos.isin_mic_oid ");
		strSql.append("GROUP BY MIHR.MBR_ID, ISINS.ISIN, SEC_ADDITIONAL_DEFS.ADD_DEF_CODE, SEC_RU_INFOS.TRANS_DATE, SEC_RU_INFOS.CAP_INC_DATE, ");
		strSql.append("SEC_RU_SQUEEZE_OUT.SQU_OUT_NET_RATIO,CORRBANK_ACC_TRANSACTIONS.CORRBANK_TRANS_DATE, MAK.MBR_ID, ");
		strSql.append("SEC_RIGHT_USERS.OP_STAT ");
		strSql.append("ORDER BY TO_CHAR(SEC_RU_INFOS.TRANS_DATE, 'YYYYMMDD'), ISINS.ISIN, MAK.MBR_ID");

		spOut.put("SQL_STR", strSql.toString());
		return spOut;
	}
}
