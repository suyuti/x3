/*
 * Created on 20.Şub.2007
 *
 * Window - Preferences - Java - Code Style - Code Templates
 */
package tr.com.mkk.ksp.transfer.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.transfer.internal.TransferUtil;

/**
 * @author otortop
 *
 *         Window - Preferences - Java - Code Style - Code Templates
 */
public class RP160 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws Exception {

		SP spOut = new SP();

		String strSql = "SELECT /* RP160 Karsi Uye Girisli Transfer Raporu */" +
				"		DISTINCT TO_CHAR(STE.VALOR_DATE,'DD/MM/YYYY') VALORTARIHI, " +
				TransferUtil.getTransferReasonDescForReports("STE.TRANS_REASON", "DEVIRNEDENI") +
				" 		DECODE(STE.SEC_TRANS_OP_TYPE,1,'DOG',2,'KUO',3,'KUG',4,'KARMA','TANIMSIZ') TRANSFERTIPI, " +
				" 		FROM_MBRS.MBR_ID	GONDERENUYE, " +
				"		FROM_AIM.MBR_ACC_NO GONDERENYATIRIMCIHESAPNO, " +
				"		FROM_SA.SUB_ACC_CODE GONDERENYATIRIMCIALTHESAPNO, " +
				"		TO_MBRS.MBR_ID ALANUYE, " +
				"		TO_AIM.MBR_ACC_NO ALANYATIRIMCIHESAPNO, " +
				"		TO_SA.SUB_ACC_CODE ALANYATIRIMCIALTHESAPNO, " +
				"		MCS.MIC MIC, " +
				"		ISNS.ISIN ISIN,	" +
				"		SAD.ADD_DEF_CODE EKTANIM, " +
				"		trim(to_char(INST.AMOUNT,'99999999999999999999999999.999'))ADET , " +
				"		INST.INST_ID TALIMATREFERANSI, " +
				"		INST_CODE.INST_CODE TALIMATKODU, " +
				"		DECODE(STE.ORDER_TYPE,'C','iptal','N','Normal') DURUM_KODU, " +
				"		MU.MBR_USERCODE GONDEREN_KULLANICI_KODU, " +
				"		MU2.MBR_USERCODE ALAN_KULLANICI_KODU, " +
				"		(substr(TRNS.TRANSACTION_TIME,1,2)||':'||substr(TRNS.TRANSACTION_TIME,3,2)||':'||substr(TRNS.TRANSACTION_TIME,5,2)) SAAT, " +
				"		STE.OP_STAT STATU ,	" +
				"		DECODE(TAX_INFO.SDR_INVS_TAX_NO,null,'',TAX_INFO.SDR_INVS_TAX_NO) SDR_INVS_TAX_NO, " +
				"		DECODE(TAX_INFO.PURCHASING_DATE,null,'',TO_CHAR(TAX_INFO.PURCHASING_DATE,'DD/MM/YYYY')) PURCHASING_DATE,  " +
				"		DECODE(TAX_INFO.PURCHASING_COST,0,'',trim(to_char(TAX_INFO.PURCHASING_COST,'99999999999999999999999999.99'))) PURCHASING_COST,	"
				+
				"		trim(to_char(TAX_INFO.TAX_RATE,'9999.99')) TAX_RATE	" +
				"	 FROM " +
				"		SEC_TRANS_ENTRIES STE,	" +
				"		MEMBERS FROM_MBRS, " +
				"		ACCS_IN_MBRS FROM_AIM, " +
				"		SUB_ACCOUNTS FROM_SA, " +
				"		MEMBERS TO_MBRS, " +
				"		ACCS_IN_MBRS TO_AIM, " +
				"		SUB_ACCOUNTS TO_SA, " +
				"		ISINS_MICS IM, " +
				"		MICS MCS, " +
				"		ISINS ISNS, " +
				"		SEC_ADDITIONAL_DEFS SAD, " +
				"		INSTRUCTIONS INST, " +
				"		MBR_USERS MU, " +
				"		MESSAGES MSGS, " +
				"		MBR_USERS MU2, " +
				"		MESSAGES MSGS2, " +
				"		TRANSACTIONS TRNS, " +
				"		CE_RCV_DECLARATON CE_RCV, " +
				"		INST_CODES INST_CODE, " +
				"		MSG_ORDER_TAX_INFOS TAX_INFO " +
				" 	 WHERE " +
				"	 	STE.RECORD_STATUS='A' " +
				"	 	AND FROM_MBRS.RECORD_STATUS='A' " +
				"		AND FROM_AIM.RECORD_STATUS='A' " +
				"		AND FROM_SA.RECORD_STATUS='A' " +
				"		AND TO_MBRS.RECORD_STATUS='A' " +
				"		AND TO_AIM.RECORD_STATUS='A' " +
				"		AND TO_SA.RECORD_STATUS='A' " +
				"		AND IM.RECORD_STATUS='A' " +
				"		AND MCS.RECORD_STATUS='A' " +
				"		AND ISNS.RECORD_STATUS='A' " +
				"		AND SAD.RECORD_STATUS='A' " +
				"		AND INST.RECORD_STATUS='A' " +
				"		AND MU.RECORD_STATUS='A' " +
				"		AND MSGS.RECORD_STATUS='A' " +
				"		AND MU2.RECORD_STATUS='A' " +
				"		AND MSGS2.RECORD_STATUS='A' " +
				"		AND TRNS.RECORD_STATUS='A' " +
				"		AND CE_RCV.RECORD_STATUS='A' " +
				"		AND INST_CODE.RECORD_STATUS ='A' " +
				"		AND (TAX_INFO.RECORD_STATUS = 'A' OR TAX_INFO.OBJID IS NULL) " +
				"		AND TAX_INFO.MSG_SEQ_NO(+)=STE.MSG_SEQ_NO " +
				"		AND STE.MSG_ID_OID=TAX_INFO.MSG_ID_OID(+) " +
				"		AND INST.TO_CSD_ACC_ID_OID=CE_RCV.CSD_ACC_ID_OID " +
				"		AND INST.TO_SUB_ACC_CODE_OID=CE_RCV.SUB_ACC_CODE_OID " +
				"		AND CE_RCV.SUB_ACC_CODE_OID = TO_SA.OBJID " +
				"		AND CE_RCV.CSD_ACC_ID_OID = TO_AIM.CSD_ACC_ID_OID " +
				"		AND CE_RCV.SEC_TRANS_ENTRY_OID = STE.OBJID " +
				"		AND STE.SDR_MBR_ID_OID=FROM_MBRS.OBJID " +
				"		AND STE.SDR_INV_ACC_ID_OID=FROM_AIM.CSD_ACC_ID_OID " +
				"		AND STE.SDR_INV_SUBACC_NO_OID=FROM_SA.OBJID " +
				"		AND STE.RCV_MBR_ID_OID=TO_MBRS.OBJID " +
				"		AND STE.ISIN_MIC_OID=IM.OBJID " +
				"		AND IM.ISIN_OID=ISNS.OBJID " +
				"		AND IM.MIC_OID=MCS.OBJID " +
				"		AND STE.ADD_DEF_CODE_OID=SAD.OBJID " +
				"		AND STE.MSG_ID_OID=INST.MSG_ID_OID 	" +
				"		AND STE.MSG_SEQ_NO=INST.MSG_SEQ_NO " +
				"		AND STE.CONFIRM_MSG_ID_OID=MSGS.OBJID " +
				"		AND MSGS.SDR_USERCODE_OID=MU.OBJID " +
				"		AND STE.ACCEPT_MSG_ID_OID=MSGS2.OBJID " +
				"		AND MSGS2.SDR_USERCODE_OID=MU2.OBJID " +
				"		AND INST.INST_CODE_OID = INST_CODE.OBJID " +
				"		AND TRNS.INST_OID=INST.OBJID " +
				"		AND INST.INST_STAT = 'OK' " +
				"		AND INST_CODE.INST_CODE !='KTBLK' " +
				"		AND STE.OP_STAT IN('KO','IP') ";

		if (!bagIn.get("VALOR_DATE").toString().equals("")) {
			strSql += "AND	STE.VALOR_DATE >=TO_DATE(?,'YYYYMMDD') ";
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("VALOR_DATE").toString());
		}
		if (!bagIn.get("VALOR_DATE2").toString().equals("")) {
			strSql += "AND	STE.VALOR_DATE <=TO_DATE(?,'YYYYMMDD') ";
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("VALOR_DATE2").toString());
		}
		if (!bagIn.get("TRANS_REASON").toString().equals("")) {
			strSql += "AND STE.TRANS_REASON = ?  ";
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("TRANS_REASON").toString());
		}
		if (!bagIn.get("FROM_MEM").toString().equals("")) {
			strSql += "AND FROM_MBRS.MBR_ID = ?  ";
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("FROM_MEM").toString());
		}
		if (!bagIn.get("FROM_ACC").toString().equals("")) {
			strSql += "AND	FROM_AIM.MBR_ACC_NO = ?  ";
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("FROM_ACC").toString());
		}
		if (!bagIn.get("FROM_SUB").toString().equals("")) {
			strSql += "AND	FROM_SA.SUB_ACC_CODE = ?  ";
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("FROM_SUB").toString());
		}
		if (!bagIn.get("TO_MEM").toString().equals("")) {
			strSql += "AND TO_MBRS.MBR_ID = ?  ";
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("TO_MEM").toString());
		}
		if (!bagIn.get("TO_ACC").toString().equals("")) {
			strSql += "AND TO_AIM.MBR_ACC_NO = ?  ";
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("TO_ACC").toString());
		}
		if (!bagIn.get("TO_SUB").toString().equals("")) {
			strSql += "AND TO_SA.SUB_ACC_CODE = ?  ";
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("TO_SUB").toString());
		}
		if (!bagIn.get("MIC").toString().equals("")) {
			strSql += "AND MCS.MIC >= ?  ";
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("MIC").toString());
		}
		if (!bagIn.get("MIC2").toString().equals("")) {
			strSql += "AND MCS.MIC <= ?  ";
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("MIC2").toString());
		}
		if (!bagIn.get("ISIN").toString().equals("")) {
			strSql += "AND ISNS.ISIN >= ?  ";
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("ISIN").toString());
		}
		if (!bagIn.get("ISIN2").toString().equals("")) {
			strSql += "AND ISNS.ISIN <= ?  ";
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("ISIN2").toString());
		}
		if (!bagIn.get("DEF_CODE").toString().equals("")) {
			strSql += "AND SAD.ADD_DEF_CODE >= ?  ";
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("DEF_CODE").toString());
		}
		if (!bagIn.get("DEF_CODE2").toString().equals("")) {
			strSql += "AND SAD.ADD_DEF_CODE <= ?  ";
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("DEF_CODE2").toString());
		}
		if (!bagIn.get("ADET").toString().equals("")) {
			strSql += "AND STE.TRANS_AMOUNT >= ?  ";
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("ADET").toString());
		}
		if (!bagIn.get("ADET2").toString().equals("")) {
			strSql += "AND STE.TRANS_AMOUNT <= ?  ";
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("ADET2").toString());
		}
		if (!bagIn.get("INST_ID").toString().equals("")) {
			strSql += "AND INST.INST_ID = ?  ";
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("INST_ID").toString());
		}
		if (!bagIn.get("PARCALI_TRANSFER").toString().equals("")) {
			strSql += "AND STE.PARCALI_TRANS = ?  ";
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("PARCALI_TRANSFER").toString());
		}
		if (!bagIn.get("GARANTILI").toString().equals("")) {
			strSql += "AND STE.GUARANTEED = ?  ";
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("GARANTILI").toString());
		}
		if (!bagIn.get("DURUM").toString().equals("")) {
			strSql += "AND STE.ORDER_TYPE = ?  ";
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("DURUM").toString());
		}
		if (!bagIn.get("KULLANICI_KODU").toString().equals("")) {
			strSql += "AND MU.MBR_USERCODE = ?  ";
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("KULLANICI_KODU").toString());
		}

		strSql += " ORDER BY " +
				" 		VALORTARIHI DESC , " +
				" 		SAAT DESC," +
				" 		GONDERENUYE, " +
				"		GONDERENYATIRIMCIHESAPNO, " +
				"		TRANSFERTIPI, " +
				"		DEVIRNEDENI   ";

		spOut.put("SQL_STR", strSql);
		return spOut;
	}

}
