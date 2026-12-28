
package tr.com.mkk.ksp.account.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;

public class RP211 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws CSException, KSPException {

		final String FROM_SCREEN = "0";
		StringBuilder strSql = new StringBuilder();
		SP spOut = new SP();

		String uploadDate = bagIn.get("UPLOAD_DATE").toString();

		if (MKKDateTimeUtil.isBeforeDate(new MKKDateTime(uploadDate), MKKDateTimeUtil.addDays(-28))) {
			ExceptionHandler.throwCSException("Tarih güncel tarihten en fazla 28 gün öncesi olmalıdır.");
		}

		if (bagIn.existsBagKey("FROM") && bagIn.get("FROM").toString().equals(FROM_SCREEN)) {
			strSql.append("SELECT * ");
			strSql.append("FROM ( ");
		}
		strSql.append("SELECT /* RP211 */ ");
		strSql.append("MSG.MESSAGE_ID, ");
		strSql.append("IBQL.RECEIVED_TAX_NO RCVD_TAX_NO, ");
		strSql.append("IBQL.RECEIVED_MERNIS RCVD_MERNIS, ");
		strSql.append("IBQL.RECEIVED_TITLE	RCVD_TITLE, ");
		strSql.append("INV.REGISTRY_NO		REG_NO, ");
		strSql.append("IBQL.TAX_NO			TAX_NO, ");
		strSql.append("IBQL.MERNIS			MERNIS, ");
		strSql.append("IBQL.TITLE			TITLE, ");
		if (bagIn.get("SHOW_ADDRESS").toBoolean())
			strSql.append("IBQL.ADDRESS			ADDRESS, ");
		else
			strSql.append("''	   ADDRESS, ");
		if (bagIn.get("SHOW_TEL").toBoolean()) {
			strSql.append("IBQL.TEL				TEL, ");
			strSql.append("IBQL.MOBILE			MOBILE, ");
		}
		else {
			strSql.append("''				TEL, ");
			strSql.append("''			MOBILE, ");
		}
		strSql.append("MBR.MBR_ID 			MBR_ID, ");
		strSql.append("AIM.MBR_ACC_NO		MBR_ACC_NO, ");
		strSql.append("SUBACC.SUB_ACC_DESC SUB_ACCOUNT, ");
		strSql.append("MIC.MIC MIC, ");
		strSql.append("I.ISIN ISIN, ");
		strSql.append("SAD.ADD_DEF_CODE, ");
		strSql.append("SUM(IBBL.BALANCE) BALANCE, ");
		strSql.append("PLMBR.MBR_ID PL_RCV_MBR_ID, ");
		strSql.append("PLAIM.MBR_ACC_NO PL_RCV_MBR_ACC_NO, ");

		strSql.append("IBQL.EXECUTIVE_OFFICE BILDIREN_KURUM, ");
		strSql.append("IBQL.FILE_NO DOSYA_NO, ");
		strSql.append("IBQL.DIST_REASON KARAR, ");
		strSql.append("IBQL.CREDIT_AMOUNT ALACAK_MIKTARI ");
		strSql.append("FROM ");
		strSql.append("INV_BULK_QUERY_LOGS IBQL, ");
		strSql.append("INV_BULK_QUERY_BALANCE_LOGS IBBL, ");
		strSql.append("INVESTORS INV, ");
		strSql.append("MESSAGES MSG, ");
		strSql.append("ACCS_IN_MBRS AIM, ");
		strSql.append("MEMBERS MBR, ");
		strSql.append("ISINS I, ");
		strSql.append("ISINS_MICS IM, ");
		strSql.append("MICS MIC, ");
		strSql.append("SUB_ACCOUNTS SUBACC, ");
		strSql.append("SEC_ADDITIONAL_DEFS SAD, ");
		strSql.append("MEMBERS PLMBR, ");
		strSql.append("ACCS_IN_MBRS PLAIM ");
		strSql.append("WHERE ");
		strSql.append("MSG.OBJID = IBQL.MSG_ID_OID ");
		strSql.append("AND IBBL.INV_BULK_QUERY_LOG_OID(+) = IBQL.OBJID ");
		strSql.append("AND INV.OBJID(+) = IBQL.REGISTRY_NO_OID ");
		strSql.append("AND IBBL.CSD_ACC_ID_OID = AIM.CSD_ACC_ID_OID(+) ");
		strSql.append("AND AIM.MBR_ID_OID = MBR.OBJID(+) ");
		strSql.append("AND IBBL.ISIN_MIC_OID = IM.OBJID(+) ");
		strSql.append("AND IM.ISIN_OID = I.OBJID(+) ");
		strSql.append("AND IM.MIC_OID = MIC.OBJID(+) ");
		strSql.append("AND IBBL.SUB_ACC_CODE_OID = SUBACC.OBJID(+) ");
		strSql.append("AND IBBL.ADD_DEF_CODE_OID = SAD.OBJID(+) ");
		strSql.append("AND IBBL.PL_RCV_MBR_ID_OID = PLMBR.OBJID(+) ");
		strSql.append("AND IBBL.PL_RCV_ACC_ID_OID = PLAIM.CSD_ACC_ID_OID(+) ");
		if ("Y".equals(bagIn.get("BALANCE").toString())) // BAKIYE VAR
			strSql.append("AND IBBL.BALANCE > 0 ");
		strSql.append("and MSG.RECORD_STATUS='A' ");
		strSql.append("and IBQL.RECORD_STATUS='A' ");
		strSql.append("and IBBL.RECORD_STATUS(+)='A' ");
		strSql.append("and INV.RECORD_STATUS(+)='A' ");
		strSql.append("and AIM.RECORD_STATUS(+)='A' ");
		strSql.append("and MBR.RECORD_STATUS(+)='A' ");
		strSql.append("and I.RECORD_STATUS(+)='A' ");
		strSql.append("and IM.RECORD_STATUS(+)='A' ");
		strSql.append("and MIC.RECORD_STATUS(+)='A' ");
		strSql.append("and SUBACC.RECORD_STATUS(+)='A' ");
		strSql.append("and SAD.RECORD_STATUS(+)='A'  ");
		strSql.append("and PLMBR.RECORD_STATUS(+)='A'  ");
		strSql.append("and PLAIM.RECORD_STATUS(+)='A'  ");

		if (bagIn.existsBagKey("IS_TEST_USER") && "1".equals(bagIn.get("IS_TEST_USER").toString())) {
			String mbrTest = bagIn.get("MEMBER_TEST").toString();
			strSql.append(" and MBR.MBR_ID = ?");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", mbrTest);
		}
		// BAKIYE YOK
		if ("N".equals(bagIn.get("BALANCE").toString()))
			strSql.append("AND IBBL.BALANCE = 0 ");
		// strSql.append("AND NVL((select sum(IBQBL.BALANCE) from
		// INV_BULK_QUERY_BALANCE_LOGS IBQBL where
		// IBQBL.INV_BULK_QUERY_LOG_OID(+) = IBQL.OBJID ),0)=0 ");
		else if ("Y".equals(bagIn.get("BALANCE").toString())) // BAKIYE VAR
			strSql.append(
					"AND (select sum(IBQBL.BALANCE) from INV_BULK_QUERY_BALANCE_LOGS IBQBL where IBQBL.INV_BULK_QUERY_LOG_OID(+) = IBQL.OBJID) > 0 ");

		if (!"".equals(uploadDate)) {
			strSql.append("AND MSG.RECEIVED_DATE = TO_DATE ( ?, 'YYYYMMDD') ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", uploadDate);
		}

		if (!"".equals(bagIn.get("REF_NO").toString())) {
			strSql.append("AND MSG.MESSAGE_ID = ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("REF_NO").toString());
		}

		strSql.append("GROUP BY ");
		strSql.append("MSG.MESSAGE_ID, ");
		strSql.append("IBQL.RECEIVED_TAX_NO, ");
		strSql.append("IBQL.RECEIVED_MERNIS, ");
		strSql.append("IBQL.RECEIVED_TITLE, ");
		strSql.append("INV.REGISTRY_NO, ");
		strSql.append("IBQL.TAX_NO, ");
		strSql.append("IBQL.MERNIS, ");
		strSql.append("IBQL.TITLE, ");
		if (bagIn.get("SHOW_ADDRESS").toBoolean())
			strSql.append("IBQL.ADDRESS, ");

		if (bagIn.get("SHOW_TEL").toBoolean()) {
			strSql.append("IBQL.TEL, ");
			strSql.append("IBQL.MOBILE, ");
		}

		strSql.append("MBR.MBR_ID, ");
		strSql.append("AIM.MBR_ACC_NO, ");
		strSql.append("SUBACC.SUB_ACC_DESC, ");
		strSql.append("MIC.MIC, ");
		strSql.append("I.ISIN, ");
		strSql.append("SAD.ADD_DEF_CODE, ");
		strSql.append("PLMBR.MBR_ID, ");
		strSql.append("PLAIM.MBR_ACC_NO, ");
		strSql.append("IBQL.EXECUTIVE_OFFICE, ");
		strSql.append("IBQL.FILE_NO, ");
		strSql.append("IBQL.DIST_REASON, ");
		strSql.append("IBQL.CREDIT_AMOUNT ");

		if (bagIn.existsBagKey("FROM") && bagIn.get("FROM").toString().equals(FROM_SCREEN))
			strSql.append(" )  ");

		strSql.append("ORDER BY MESSAGE_ID,RCVD_TAX_NO,RCVD_MERNIS,RCVD_TITLE ");
		spOut.put("SQL_STR", strSql.toString());
		return spOut;
	}
}
