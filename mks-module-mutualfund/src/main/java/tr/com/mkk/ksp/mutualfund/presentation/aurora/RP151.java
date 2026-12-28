/*
 * Created on 07.Haz.2004
 *
 * To change the template for this generated file go to
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.mutualfund.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.common.base.SP;

/**
 * Java class to produce the report SQL for RP040 report.
 *
 */
public class RP151 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws Exception {
		// Sorgu ekran icin yapiliyorsa bosuna tum kayitlari getirmesin
		// Zip icin isteniyorsa tuım kayitlari getirmeli.
		SP spOut = new SP();
		final String HATALI = "ERR";
		StringBuilder sql = new StringBuilder("");

		sql.append(" SELECT  /*RP151*/ I.ISIN ISIN, MBB.MBR_ID UYE, TO_CHAR(MBB.CREATION_DATE, 'DD/MM/YYYY') TARIH, ");
		sql.append(" TO_CHAR(MBB.MBR_PROC_DATE, 'DD/MM/YYYY') KURUM_ISLEM_TARIHI, M.MESSAGE_ID MESAJ_ID, ");
		sql.append(" MBB.MBR_ACC_NO 			HESAP, ");
		sql.append(" MBB.ORDER_NO 				SIRA_NO, ");
		sql.append(" MBB.CSV_ROW 				CSV_SATIRI, ");
		sql.append(" MBB.ERROR_CODE 			HATA_KODU, ");
		sql.append(" ERR.ERROR_DESC 			HATA, ");
		sql.append(" MBB.STATUS_CODE 			DURUM_KODU, ");
		sql.append(" M.ORDER_COUNT 				TOPLAM_SATIR, ");
		sql.append(" MBB.ADD_DEF_CODE        	EK_TANIM ");

		sql.append(" FROM MFUND_BS_BATCH MBB, MESSAGES M, ISINS_MICS IM, ISINS I, ERROR_CODES ERR ");
		sql.append(" WHERE ");
		sql.append(" MBB.RECORD_STATUS='A' ");
		sql.append(" AND M.RECORD_STATUS='A' ");
		sql.append(" AND IM.RECORD_STATUS = 'A' ");
		sql.append(" AND I.RECORD_STATUS = 'A' ");
		sql.append(" AND ERR.RECORD_STATUS(+) = 'A' ");
		sql.append(" AND IM.ISIN_OID = I.OBJID ");
		sql.append(" AND IM.OBJID = MBB.ISIN_MIC_OID ");
		sql.append(" AND MBB.MSG_ID_OID = M.OBJID ");
		sql.append(" AND err.ERROR_CODE (+)= mbb.ERROR_CODE ");

		if (bagIn.existsBagKey("MBR_PROC_DATE") && !bagIn.get("MBR_PROC_DATE").toString().equals("")) {
			sql.append("AND MBB.MBR_PROC_DATE = TO_DATE(?, 'YYYYMMDD') ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("MBR_PROC_DATE").toString());
		}

		String messageId = (bagIn.existsBagKey("MESSAGE_ID") ? bagIn.get("MESSAGE_ID").toString() : "");
		if (!messageId.equals("")) {
			sql.append(" AND M.MESSAGE_ID = ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", messageId);
		}
		// HATALI, HATASIZ
		String errorCode = (bagIn.existsBagKey("ERROR_CODE") ? bagIn.get("ERROR_CODE").toString() : "");
		if (!errorCode.equals("")) {
			if (errorCode.equals(HATALI)) {
				sql.append(" AND MBB.ERROR_CODE != ? ");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", ErrorConstants._0000_errorCode);
			}
			else {
				sql.append(" AND MBB.ERROR_CODE = ? ");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", errorCode);
			}
		}

		// ISLENMIS, ISLENMEMIS (GR,OK)
		String statusCode = (bagIn.existsBagKey("STATUS_CODE") ? bagIn.get("STATUS_CODE").toString() : "");
		if (!statusCode.equals("")) {
			sql.append(" AND MBB.STATUS_CODE = ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", statusCode);
		}
		// Üye Kodu
		String mbrId = (bagIn.existsBagKey("MBR_ID") ? bagIn.get("MBR_ID").toString() : "");
		if (!mbrId.equals("")) {
			sql.append(" AND MBB.MBR_ID = ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", mbrId);
		}

		// BSFlag
		String bsFlag = (bagIn.existsBagKey("BS_FLAG") ? bagIn.get("BS_FLAG").toString() : "");
		if (!bsFlag.equals("")) {
			sql.append(" AND MBB.BS_FLAG = ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bsFlag);
		}
		String sendDate = (bagIn.existsBagKey("SEND_DATE") ? bagIn.get("SEND_DATE").toString() : "");
		if (!sendDate.equals("") && "".equals(messageId)) {
			sql.append(" AND MBB.MSG_ID_OID IN (" +
					"SELECT M.OBJID FROM MESSAGES M, MSG_FUNCTIONS MF, MSG_TYPES MT " +
					" WHERE M.RECORD_STATUS = 'A' " +
					"  AND MF.RECORD_STATUS = 'A' " +
					"  AND MT.RECORD_STATUS = 'A' " +
					"  AND M.MSG_FUNCTION_OID = MF.OBJID " +
					"  AND M.MSG_TYPE_OID = MT.OBJID " +
					"  AND MF.MSG_FUNCTION IN ('BATCH_TRADE','YF50_ACCEPT_TRADE','BATCH_TRADE_FILE') " +
					"  AND MT.MSG_TYPE='YF'" +
					"  AND M.RECEIVED_DATE = TO_DATE(?, 'YYYYMMDD')) ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", sendDate);
			/*
			 * sql.append(
			 * " AND (MBB.CREATION_DATE  BETWEEN TO_DATE(?, 'YYYYMMDD') AND TO_DATE(?, 'YYYYMMDD') + .99999 ) "
			 * ); spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", sendDate);
			 * spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", sendDate);
			 */
		}

		sql.append(" ORDER BY M.MESSAGE_ID, MBB.ORDER_NO ");
		spOut.put("SQL_STR", sql.toString());
		return spOut;
	}

}
