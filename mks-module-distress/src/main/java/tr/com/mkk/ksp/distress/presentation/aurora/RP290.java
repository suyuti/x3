package tr.com.mkk.ksp.distress.presentation.aurora;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.common.base.SP;

public class RP290 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws Exception {

		final String FROM_SCREEN = "0";

		StringBuilder sqlStr = new StringBuilder();

		int index = 0;
		SP spOut = new SP();

		if (bagIn.existsBagKey("FROM") && bagIn.get("FROM").toString().equals(FROM_SCREEN)) {
			sqlStr.append("SELECT * FROM ( ");
		}

		/* Formatted on 2008/09/23 17:30 (Formatter Plus v4.8.7) */
		sqlStr.append(
				"SELECT /* RP290 - Haciz Mutabakat Raporu */ TO_CHAR (doc.REC_DATE, 'DD/MM/YYYY') AS ISLEM_TARIHI,TO_CHAR (doc.REC_DATE, 'hh24:mi:ss') AS ISLEM_SAATI,  ");
		sqlStr.append("mu.MBR_USERCODE AS ISLEMI_YAPAN, ");
		sqlStr.append("doc.DIST_REASON AS KARAR, ");
		sqlStr.append("doc.FILE_NO AS DOSYA_NO, ");
		sqlStr.append("doc.EXECUTIVE_OFFICE AS BILDIREN_KURUM, ");
		sqlStr.append("doc.CREDIT_AMOUNT AS BORC_TUTARI, ");
		sqlStr.append("m.MBR_ID AS UYE_KODU, ");
		sqlStr.append("aim.MBR_ACC_NO AS HESAP_NUMARASI, ");
		sqlStr.append("i.REGISTRY_NO AS SICIL_NO, ");
		sqlStr.append("i.FIRST_NAME || ' ' || i.LAST_NAME || ' ' || i.TITLE AS AD_SOYAD_UNVAN, ");
		sqlStr.append("NVL (TO_CHAR(i.MERNIS), i.TAX_NO) TCKN_VKN, ");
		/*
		 * sqlStr.append("DECODE (doc.OP_STAT, ");
		 * sqlStr.append("'"+DistressUtil.STAT_HC_ONLINE_CONFORM+
		 * "', 'Mutabakat Bekleyen', ");
		 * sqlStr.append("'"+DistressUtil.STAT_HC_ONLINE_CONFORM_NO_ENTER+
		 * "', 'Mutabık Değil Onay Bekleyen', ");
		 * sqlStr.append("'"+DistressUtil.STAT_HC_ONLINE_CONFORM_YES_ENTER+
		 * "', 'Mutabık Evet Onay Bekleyen', ");
		 * sqlStr.append("'"+DistressUtil.STAT_HC_ONLINE_CONFORM_YES_APPROVE+
		 * "', 'Onaylı Mutabık', ");
		 * sqlStr.append("'"+DistressUtil.STAT_HC_ONLINE_CONFORM_NO_APPROVE+
		 * "', 'Onaylı Mutabık Değil', ");
		 * sqlStr.append("'"+DistressUtil.STAT_HC_ONLINE_CONFORM_HC10+
		 * "', 'Haciz Konmuş') AS MUTABAKAT_DURUM_KODU, ");
		 */
		sqlStr.append("doc.OP_STAT AS MUTABAKAT_DURUM_KODU, ");
		sqlStr.append("DECODE (doc.REC_STAT, ");
		sqlStr.append("'" + KSPConstants.ACTIVE + "', 'Aktif', ");
		sqlStr.append("'" + KSPConstants.PASSIVE + "', 'Pasif') as AKTIF_PASIF ");
		sqlStr.append("FROM DIST_ONLINE_CONFORMITIES doc, ");
		sqlStr.append("MESSAGES msg, ");
		sqlStr.append("MBR_USERS mu, ");
		sqlStr.append("MEMBERS m, ");
		sqlStr.append("ACCS_IN_MBRS aim, ");
		sqlStr.append("INVESTORS i ");
		sqlStr.append("WHERE doc.MSG_ID_OID = msg.OBJID ");
		sqlStr.append("AND msg.SDR_USERCODE_OID = mu.OBJID ");
		sqlStr.append("AND doc.MBR_ID_OID = m.OBJID ");
		sqlStr.append("AND doc.CSD_ACC_ID_OID = aim.CSD_ACC_ID_OID ");
		sqlStr.append("AND doc.INV_REG_NO_OID = i.OBJID ");
		sqlStr.append("AND msg.RECORD_STATUS = 'A' ");
		sqlStr.append("AND doc.RECORD_STATUS = 'A' ");
		sqlStr.append("AND mu.RECORD_STATUS = 'A' ");
		sqlStr.append("AND m.RECORD_STATUS = 'A' ");
		sqlStr.append("AND aim.RECORD_STATUS = 'A' ");
		sqlStr.append("AND i.RECORD_STATUS = 'A' ");

		String processDateStart = bagIn.get("PROCESS_DATE_START").toString();
		String processDateEnd = bagIn.get("PROCESS_DATE_END").toString();
		if (!StringUtils.isEmpty(processDateStart) && !StringUtils.isEmpty(processDateEnd)) {
			sqlStr.append("AND TRUNC(doc.REC_DATE) BETWEEN TO_DATE(?,'YYYYMMDD') AND TO_DATE(?,'YYYYMMDD') ");
			spOut.put("PARAMS", index++, "-1", processDateStart);
			spOut.put("PARAMS", index++, "-1", processDateEnd);
		}
		else if (!"".equals(processDateStart)) {
			sqlStr.append("AND TRUNC(doc.REC_DATE) >= TO_DATE(?,'YYYYMMDD') ");
			spOut.put("PARAMS", index++, "-1", processDateStart);
		}
		else if (!"".equals(processDateEnd)) {
			sqlStr.append("AND TRUNC(doc.REC_DATE) <= TO_DATE(?,'YYYYMMDD') ");
			spOut.put("PARAMS", index++, "-1", processDateEnd);
		}

		String decision = bagIn.get("DECISION").toString();
		if (!StringUtils.isEmpty(decision)) {
			sqlStr.append("AND doc.DIST_REASON = ? ");
			spOut.put("PARAMS", index++, "-1", decision);
		}

		String fileNo = bagIn.get("FILE_NO").toString();
		if (!StringUtils.isEmpty(fileNo)) {
			sqlStr.append("AND doc.FILE_NO = ? ");
			spOut.put("PARAMS", index++, "-1", fileNo);
		}

		String execOffice = bagIn.get("EXEC_OFFICE").toString();
		if (!StringUtils.isEmpty(execOffice)) {
			sqlStr.append("AND doc.EXECUTIVE_OFFICE = ? ");
			spOut.put("PARAMS", index++, "-1", execOffice);
		}

		String mbrId = bagIn.get("MBR_ID").toString();
		if (!StringUtils.isEmpty(mbrId)) {
			sqlStr.append("AND m.MBR_ID = ? ");
			spOut.put("PARAMS", index++, "-1", mbrId);
		}

		String mbrAccNo = bagIn.get("MBR_ACC_NO").toString();
		if (!StringUtils.isEmpty(mbrAccNo)) {
			sqlStr.append("AND aim.MBR_ACC_NO = ? ");
			spOut.put("PARAMS", index++, "-1", mbrAccNo);
		}

		String regNo = bagIn.get("REG_NO").toString();
		if (!StringUtils.isEmpty(regNo)) {
			sqlStr.append("AND i.REGISTRY_NO = ? ");
			spOut.put("PARAMS", index++, "-1", regNo);
		}

		String confStat = bagIn.get("CONF_STAT").toString();
		if (!StringUtils.isEmpty(confStat)) {
			sqlStr.append("AND doc.OP_STAT = ? ");
			spOut.put("PARAMS", index++, "-1", confStat);
		}

		String recStat = bagIn.get("REC_STAT").toString();
		if (!StringUtils.isEmpty(recStat)) {
			sqlStr.append("AND doc.REC_STAT = ? ");
			spOut.put("PARAMS", index++, "-1", recStat);
		}

		sqlStr.append("ORDER BY doc.REC_DATE desc, ");
		sqlStr.append("m.MBR_ID, ");
		sqlStr.append("aim.MBR_ACC_NO ");

		if (bagIn.existsBagKey("FROM") && bagIn.get("FROM").toString().equals(FROM_SCREEN)) {
			sqlStr.append(")  ");
		}

		spOut.put("SQL_STR", sqlStr.toString());
		return spOut;
	}
}
