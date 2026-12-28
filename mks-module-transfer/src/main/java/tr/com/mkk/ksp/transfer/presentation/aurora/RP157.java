/*
 * Created on 19.Şub.2007
 *
 * Window - Preferences - Java - Code Style - Code Templates
 */
package tr.com.mkk.ksp.transfer.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.transfer.internal.TransferUtil;

/**
 * @author otortop
 *
 *         Window - Preferences - Java - Code Style - Code Templates
 */
public class RP157 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws Exception {

		SP spOut = new SP();

		String valorDate = bagIn.get("VALOR_DATE").toString();
		String valorDate2 = bagIn.get("VALOR_DATE2").toString();
		String transferReason = bagIn.get("TRANS_REASON").toString();
		String fromMember = bagIn.get("FROM_MEM").toString();
		String fromAcc = bagIn.get("FROM_ACC").toString();
		String fromSub = bagIn.get("FROM_SUB").toString();
		String toAcc = bagIn.get("TO_ACC").toString();
		String toSub = bagIn.get("TO_SUB").toString();
		String mic = bagIn.get("MIC").toString();
		String mic2 = bagIn.get("MIC2").toString();
		String isin = bagIn.get("ISIN").toString();
		String isin2 = bagIn.get("ISIN2").toString();
		String defCode = bagIn.get("DEF_CODE").toString();
		String defCode2 = bagIn.get("DEF_CODE2").toString();
		String adet = bagIn.get("ADET").toString();
		String adet2 = bagIn.get("ADET2").toString();
		String instId = bagIn.get("INST_ID").toString();
		String orderType = bagIn.get("DURUM").toString();
		String mbrUserCode = bagIn.get("KULLANICI_KODU").toString();
		String kiymetSinifi = bagIn.get("KIYMET_SINIFI").toString();
		String islemTuru = bagIn.get("ISLEM_TURU").toString();
		boolean gerceklesen = bagIn.get("GERCEKLESEN").toBoolean();
		String instCode = "";

		StringBuilder strSql = new StringBuilder();

		strSql.append(" SELECT /* RP157 Kurum Ici Virman Raporu */ ");
		if (islemTuru.equals(KSPConstants.KIYMET_TRANSFER_ESLESTIRME) && gerceklesen) {
			strSql.append(" TO_CHAR(TRNS.TRANSACTION_DATE,'DD/MM/YYYY') VALORTARIHI, ");
		}
		else {
			strSql.append(" TO_CHAR(STE.VALOR_DATE,'DD/MM/YYYY') VALORTARIHI, ");
		}
		strSql.append(" (substr(TRNS.TRANSACTION_TIME,1,2)||':'||substr(TRNS.TRANSACTION_TIME,3,2)||':'||substr(TRNS.TRANSACTION_TIME,5,2)) SAAT, ");
		strSql.append(TransferUtil.getTransferReasonDescForReports("STE.TRANS_REASON", "DEVIRNEDENI"));
		strSql.append(" DECODE(STE.SEC_TRANS_OP_TYPE,1,'DOG',2,'KUO',3,'KUG',4,'KARMA','TANIMSIZ') TRANSFER_TIPI, ");
		strSql.append(" FROM_MBRS.MBR_ID	GONDERENUYE, ");
		strSql.append(" FROM_AIM.MBR_ACC_NO GONDERENYATIRIMCIHESAPNO, ");
		strSql.append(" FROM_SA.SUB_ACC_CODE GONDERENYATIRIMCIALTHESAPNO, ");
		strSql.append(" FROM_MBRS.MBR_ID ALANUYE, ");
		strSql.append(" TO_AIM.MBR_ACC_NO ALANYATIRIMCIHESAPNO, ");
		strSql.append(" TO_SA.SUB_ACC_CODE ALANYATIRIMCIALTHESAPNO, ");
		strSql.append(" DECODE(STE.RCV_FNAME,null,' ',STE.RCV_FNAME) ALANYATIRIMCIADI, ");
		strSql.append(" DECODE(STE.RCV_LNAME,null,' ',STE.RCV_LNAME) ALANYATIRIMCISOYADI, ");
		strSql.append(" DECODE(STE.RCV_TITLE,null,' ',STE.RCV_TITLE) ALANYATIRIMCIUNVANI, ");
		strSql.append(" MCS.MIC MIC, ");
		strSql.append(" ISNS.ISIN ISIN, ");
		strSql.append(" SAD.ADD_DEF_CODE EKTANIM, ");
		strSql.append(" trim(to_char(INST.AMOUNT,'99999999999999999999999999.999')) ADET , ");
		strSql.append(" trim(to_char(TRNS.AMOUNT,'99999999999999999999999999.999')) GERCEKLESEN_ADET, ");
		strSql.append(" INST.INST_ID TALIMAT_ID, ");
		strSql.append(" DECODE(STE.ORDER_TYPE,'C','İptal','N','Normal') ISLEM_TIPI, ");
		strSql.append(" STE.PARCALI_TRANS PARCALI_TRANSFER, ");
		strSql.append(" MU.MBR_USERCODE KULLANICI_KODU, ");
		strSql.append(" STE.OP_STAT EMIR_DURUMU, ");
		strSql.append(" DECODE(TAX_INFO.SDR_INVS_TAX_NO,null,'',TAX_INFO.SDR_INVS_TAX_NO) SDR_INVS_TAX_NO, ");
		strSql.append(" DECODE(TAX_INFO.PURCHASING_DATE,null,'',TO_CHAR(TAX_INFO.PURCHASING_DATE,'DD/MM/YYYY')) PURCHASING_DATE, ");
		strSql.append(
				" DECODE(TAX_INFO.PURCHASING_COST,0,'',trim(to_char(TAX_INFO.PURCHASING_COST,'99999999999999999999999999.99'))) PURCHASING_COST, ");
		strSql.append(" trim(to_char(TAX_INFO.TAX_RATE,'9999.99')) TAX_RATE, ");
		strSql.append(
		        " trim((DECODE(STE.RCV_FNAME,null,' ',STE.RCV_FNAME)||' ' || DECODE(STE.RCV_LNAME,null,' ',STE.RCV_LNAME)||' ' || DECODE(STE.RCV_TITLE,null,' ',STE.RCV_TITLE))) ALANYATIRIMCIADI_SOYADI_UNVANI, ");
		strSql.append(" DECODE(STE.RCV_REG_NO, null, '', '-1', '', STE.RCV_REG_NO) ALAN_YATIRIMCI_SICIL_NO ");
		strSql.append(" 			FROM   ");
		strSql.append(" SEC_TRANS_ENTRIES STE, ");
		strSql.append(" MEMBERS FROM_MBRS, ");
		strSql.append(" ACCS_IN_MBRS FROM_AIM, ");
		strSql.append(" SUB_ACCOUNTS FROM_SA, ");
		strSql.append(" ACCS_IN_MBRS TO_AIM, ");
		strSql.append(" SUB_ACCOUNTS TO_SA, ");
		strSql.append(" ISINS_MICS IM, ");
		strSql.append(" MICS MCS, ");
		strSql.append(" ISINS ISNS, ");
		strSql.append(" SEC_ADDITIONAL_DEFS SAD, ");
		strSql.append(" INSTRUCTIONS INST, ");
		strSql.append(" INST_CODES INSTCODE, ");
		strSql.append(" MBR_USERS MU, ");
		strSql.append(" MESSAGES MSGS, ");
		strSql.append(" TRANSACTIONS TRNS, ");
		strSql.append(" SEC_CLASSES SC, ");
		strSql.append(" SEC_TYPES ST, ");
		strSql.append(" MSG_ORDER_TAX_INFOS TAX_INFO ");
		strSql.append(" 			WHERE  ");
		strSql.append(" STE.RECORD_STATUS='A' ");
		strSql.append(" AND FROM_MBRS.RECORD_STATUS='A' ");
		strSql.append(" AND FROM_AIM.RECORD_STATUS='A' ");
		strSql.append(" AND FROM_SA.RECORD_STATUS='A' ");
		strSql.append(" AND TO_AIM.RECORD_STATUS='A' ");
		strSql.append(" AND TO_SA.RECORD_STATUS='A' ");
		strSql.append(" AND IM.RECORD_STATUS='A' ");
		strSql.append(" AND MCS.RECORD_STATUS='A' ");
		strSql.append(" AND ISNS.RECORD_STATUS='A' ");
		strSql.append(" AND SAD.RECORD_STATUS='A' ");
		strSql.append(" AND INST.RECORD_STATUS='A' ");
		strSql.append(" AND MU.RECORD_STATUS='A' ");
		strSql.append(" AND MSGS.RECORD_STATUS='A' ");
		strSql.append(" AND TRNS.RECORD_STATUS='A' ");
		strSql.append(" AND SC.RECORD_STATUS='A' ");
		strSql.append(" AND ST.RECORD_STATUS='A' ");
		strSql.append(" AND INSTCODE.RECORD_STATUS='A' ");
		strSql.append(" AND (TAX_INFO.RECORD_STATUS (+) = 'A' ) ");
		strSql.append(" AND TAX_INFO.MSG_SEQ_NO(+)=STE.MSG_SEQ_NO ");
		strSql.append(" AND STE.MSG_ID_OID=TAX_INFO.MSG_ID_OID(+) ");
		strSql.append(" AND STE.SDR_MBR_ID_OID=FROM_MBRS.OBJID ");
		strSql.append(" AND STE.SDR_INV_ACC_ID_OID=FROM_AIM.CSD_ACC_ID_OID ");
		strSql.append(" AND STE.SDR_INV_SUBACC_NO_OID=FROM_SA.OBJID ");
		strSql.append(" AND STE.RCV_MBR_ID_OID=FROM_MBRS.OBJID ");
		strSql.append(" AND STE.RCV_INV_ACC_ID_OID=TO_AIM.CSD_ACC_ID_OID ");
		strSql.append(" AND STE.RCV_INV_SUBACC_NO_OID=TO_SA.OBJID ");
		strSql.append(" AND STE.ISIN_MIC_OID=IM.OBJID ");
		strSql.append(" AND IM.ISIN_OID=ISNS.OBJID ");
		strSql.append(" AND IM.MIC_OID=MCS.OBJID ");
		strSql.append(" AND STE.ADD_DEF_CODE_OID=SAD.OBJID ");
		strSql.append(" AND STE.MSG_ID_OID=INST.MSG_ID_OID ");
		strSql.append(" AND STE.MSG_SEQ_NO=INST.MSG_SEQ_NO ");
		strSql.append(" AND STE.CONFIRM_MSG_ID_OID=MSGS.OBJID ");
		strSql.append(" AND MSGS.SDR_USERCODE_OID=MU.OBJID ");
		strSql.append(" AND (TRNS.INST_OID(+)=INST.OBJID ) ");
		strSql.append(" AND ISNS.DET_CLASS_CODE = ST.SEC_TYPE_CODE ");
		strSql.append(" AND ST.SEC_CLASS_CODE_OID = SC.OBJID ");
		strSql.append(" AND (INST.INST_STAT = 'OK' OR (INST.INST_STAT IN('BB','IK','TB') AND INST.AMOUNT!=INST.REMAINDER) ) ");
		strSql.append(" AND (STE.OP_STAT IN('KO','P','IP')) ");
		strSql.append(" AND INST.INST_CODE_OID = INSTCODE.OBJID ");
		strSql.append(" AND INSTCODE.INST_CODE = ? ");

		instCode = KSPConstants.KIYMET_TRANSFER_TALIMATI;
		if (islemTuru.equals(KSPConstants.KIYMET_TRANSFER_ESLESTIRME)) {
			instCode = KSPConstants.FOP_TRANSFER_TALIMATI;
		}

		spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", instCode);

		if (islemTuru.equals(KSPConstants.KIYMET_TRANSFER_ESLESTIRME) && gerceklesen) {
			if (!valorDate.equals("")) {
				strSql.append(" AND TRNS.TRANSACTION_DATE >=TO_DATE(?,'YYYYMMDD') ");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", valorDate);
			}

			if (!valorDate2.equals("")) {
				strSql.append(" AND TRNS.TRANSACTION_DATE <=TO_DATE(?,'YYYYMMDD') ");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", valorDate2);
			}
		}
		else {
			if (!valorDate.equals("")) {
				strSql.append(" AND STE.VALOR_DATE >=TO_DATE(?,'YYYYMMDD') ");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", valorDate);
			}

			if (!valorDate2.equals("")) {
				strSql.append(" AND STE.VALOR_DATE <=TO_DATE(?,'YYYYMMDD') ");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", valorDate2);
			}
		}

		if (!transferReason.equals("")) {
			strSql.append(" AND STE.TRANS_REASON = ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", transferReason);
		}

		if (!fromMember.equals("")) {
			strSql.append(" AND FROM_MBRS.MBR_ID = ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", fromMember);
		}

		if (!fromAcc.equals("")) {
			strSql.append(" AND FROM_AIM.MBR_ACC_NO = ?  ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", fromAcc);
		}

		if (!fromSub.equals("")) {
			strSql.append(" AND FROM_SA.SUB_ACC_CODE = ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", fromSub);
		}

		if (!toAcc.equals("")) {
			strSql.append(" AND TO_AIM.MBR_ACC_NO = ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", toAcc);
		}

		if (!toSub.equals("")) {
			strSql.append(" AND TO_SA.SUB_ACC_CODE = ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", toSub);
		}

		if (!"".equals(mic) && !"".equals(mic2)) {
			strSql.append(" AND MCS.MIC BETWEEN ? AND ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", mic);
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", mic2);
		}

		if ((!isin.equals("")) && (!isin2.equals(""))) {
			strSql.append(" AND ISNS.ISIN BETWEEN ? AND ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", isin);
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", isin2);
		}

		if ((!defCode.equals("")) && (!defCode2.equals(""))) {
			strSql.append(" AND SAD.ADD_DEF_CODE BETWEEN ? AND ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", defCode);
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", defCode2);
		}

		if ((!adet.equals("")) && (!adet2.equals(""))) {
			strSql.append(" AND STE.TRANS_AMOUNT BETWEEN ? AND ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", adet);
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", adet2);
		}

		if (!instId.equals("")) {
			strSql.append(" AND INST.INST_ID =? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", instId);
		}

		if (!orderType.equals("")) {
			strSql.append(" AND STE.ORDER_TYPE = ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", orderType);
		}

		if (!mbrUserCode.equals("")) {
			strSql.append(" AND MU.MBR_USERCODE =? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", mbrUserCode);
		}

		if (!kiymetSinifi.equals("")) {
			strSql.append(" AND SC.SEC_CLASS_CODE =? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", kiymetSinifi);
		}

		strSql.append(" 	ORDER BY ");
		if (islemTuru.equals(KSPConstants.KIYMET_TRANSFER_ESLESTIRME) && gerceklesen) {
			strSql.append(" TRNS.TRANSACTION_DATE DESC, ");
		}
		else {
			strSql.append(" STE.VALOR_DATE DESC, ");
		}
		strSql.append(" TRNS.TRANSACTION_TIME DESC, ");
		strSql.append(" FROM_MBRS.MBR_ID, ");
		strSql.append(" FROM_AIM.MBR_ACC_NO, ");
		strSql.append(" STE.SEC_TRANS_OP_TYPE, ");
		strSql.append(" STE.TRANS_REASON ");

		spOut.put("SQL_STR", strSql.toString());
		return spOut;

	}

}
