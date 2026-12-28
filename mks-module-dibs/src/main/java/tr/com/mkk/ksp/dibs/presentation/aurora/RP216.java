/*
 * Created on 07.Haz.2004
 *
 * To change the template for this generated file go to
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.dibs.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.report.AbstractReport;

/**
 * Java class to produce the report SQL for RP040 report.
 *
 */
public class RP216 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws CSException {

		SP spOut = new SP();
		final String HATALI = "ERR";
		String mbrId = (bagIn.existsBagKey("MBR_ID") ? bagIn.get("MBR_ID").toString() : "");
		StringBuilder sql = new StringBuilder("");

		sql.append(" SELECT  /*RP216 Dibs Alım Satım Batch CSV Raporu*/ M.MESSAGE_ID MESAJ_ID, DTB.MBR_ID UYE, ");
		sql.append(" DTB.MBR_ACC_NO HESAP, ");
		sql.append(" DTB.INV_ACC_NO YATIRIMCI_HESAP, ");
		sql.append(" I.ISIN ISIN, ");
		sql.append(" DTB.CSV_ROW CSV_SATIRI, ");
		sql.append(" DTB.ORDER_NO SIRA_NO, ");
		sql.append(" DTB.ERROR_CODE HATA_KODU, ");
		sql.append(" ERR.ERROR_DESC HATA, ");
		sql.append("TO_CHAR(M.RECEIVED_DATE,'DD/MM/YYYY') TARIH, ");
		sql.append(" DTB.STATUS_CODE DURUM_KODU, ");
		sql.append(" M.ORDER_COUNT TOPLAM_SATIR ");
		sql.append(" FROM DIBS_TRADE_BATCH DTB, MESSAGES M, ISINS_MICS IM, ISINS I, ERROR_CODES ERR ");
		if (!mbrId.equals("")) {
			sql.append(" , MEMBERS MBR ");
		}
		sql.append(" WHERE ");
		sql.append(" DTB.RECORD_STATUS='A' ");
		sql.append(" AND M.RECORD_STATUS='A' ");
		if (!mbrId.equals("")) {
			sql.append(" AND MBR.RECORD_STATUS='A' ");
		}
		sql.append(" AND (IM.RECORD_STATUS = 'A' OR IM.OBJID IS NULL) ");
		sql.append(" AND (I.RECORD_STATUS = 'A' OR I.OBJID IS NULL) ");
		sql.append(" AND (ERR.RECORD_STATUS = 'A' OR ERR.OBJID IS NULL) ");
		sql.append(" AND IM.ISIN_OID = I.OBJID(+) ");
		sql.append(" AND IM.OBJID(+) = DTB.ISIN_MIC_OID ");
		sql.append(" AND DTB.MSG_ID_OID = M.OBJID ");
		sql.append(" AND err.ERROR_CODE (+)= dtb.ERROR_CODE ");

		String messageId = (bagIn.existsBagKey("MESSAGE_ID") ? bagIn.get("MESSAGE_ID").toString() : "");
		if (!messageId.equals("")) {
			sql.append(" AND M.MESSAGE_ID = ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", messageId);
		}
		// HATALI, HATASIZ
		String errorCode = (bagIn.existsBagKey("ERROR_CODE") ? bagIn.get("ERROR_CODE").toString() : "");
		if (!errorCode.equals("")) {
			if (errorCode.equals(HATALI)) {
				sql.append(" AND DTB.ERROR_CODE != ? ");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", ErrorConstants._0000_errorCode);
			}
			else {
				sql.append(" AND DTB.ERROR_CODE = ? ");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", errorCode);
			}
		}

		// ISLENMIS, ISLENMEMIS (GR,OK)
		String statusCode = (bagIn.existsBagKey("STATUS_CODE") ? bagIn.get("STATUS_CODE").toString() : "");
		if (!statusCode.equals("")) {
			sql.append(" AND DTB.STATUS_CODE = ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", statusCode);
		}
		// Üye Kodu
		if (!mbrId.equals("")) {
			sql.append(" AND M.SDR_MBR_ID_OID = MBR.OBJID ");
			sql.append(" AND MBR.MBR_ID = ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", mbrId);
		}
		// BSFlag
		String bsFlag = (bagIn.existsBagKey("BS_FLAG") ? bagIn.get("BS_FLAG").toString() : "");
		if (!bsFlag.equals("")) {
			sql.append(" AND DTB.BS_FLAG = ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bsFlag);
		}
		String sendDate = (bagIn.existsBagKey("SEND_DATE") ? bagIn.get("SEND_DATE").toString() : "");
		if (!sendDate.equals("") && "".equals(messageId)) {
			sql.append(" AND DTB.MSG_ID_OID IN (" +
					"SELECT M.OBJID FROM MESSAGES M, MSG_FUNCTIONS MF, MSG_TYPES MT " +
					" WHERE M.RECORD_STATUS = 'A' " +
					"  AND MF.RECORD_STATUS = 'A' " +
					"  AND MT.RECORD_STATUS = 'A' " +
					"  AND M.MSG_FUNCTION_OID = MF.OBJID " +
					"  AND M.MSG_TYPE_OID = MT.OBJID " +
					"  AND MF.MSG_FUNCTION='PROCESS_AS10_BATCH_CSV' " +
					"  AND MT.MSG_TYPE='DB'" +
					"  AND M.RECEIVED_DATE = TO_DATE(?, 'YYYYMMDD')) ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", sendDate);

		}

		sql.append(" ORDER BY I.ISIN, DTB.MBR_ID, M.MESSAGE_ID, DTB.ORDER_NO");
		spOut.put("SQL_STR", sql.toString());
		return spOut;
	}

}
