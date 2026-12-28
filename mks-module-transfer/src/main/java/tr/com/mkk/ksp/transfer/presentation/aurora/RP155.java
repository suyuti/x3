package tr.com.mkk.ksp.transfer.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.transfer.internal.TransferUtil;

public class RP155 extends AbstractReport {

	private static final int DAYS_IN_YEAR = 365;

	public SP generateSQLString(CSBag bagIn) throws Exception {

		SP spOut = new SP();

		String valorDate = bagIn.get("VALOR_DATE").toString();
		String valorDate2 = bagIn.get("VALOR_DATE2").toString();
		String transferReason = bagIn.get("TRANS_REASON").toString();
		String transferOpType = bagIn.get("TRANS_OP_TYPE").toString();
		String fromMember = bagIn.get("FROM_MEM").toString();
		String fromAcc = bagIn.get("FROM_ACC").toString();
		String fromSub = bagIn.get("FROM_SUB").toString();
		String toMem = bagIn.get("TO_MEM").toString();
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
		String kiymetSinifi = bagIn.get("KIYMET_SINIFI").toString();
		String instId = bagIn.get("INST_ID").toString();
		String parcaliTransfer = bagIn.get("PARCALI_TRANSFER").toString();
		String garantili = bagIn.get("GARANTILI").toString();
		String durum = bagIn.get("DURUM").toString();
		String islemTuru = bagIn.get("ISLEM_TURU").toString();
		String kullaniciKodu = bagIn.get("KULLANICI_KODU").toString();
		boolean gerceklesen = bagIn.get("GERCEKLESEN").toBoolean();
		String insCodes1 = "";
		String insCodes2 = "";

		if (islemTuru.equals(KSPConstants.KIYMET_TRANSFER))
			insCodes1 = " 'KTTRN', 'KTITR' ";
		else if (islemTuru.equals(KSPConstants.KIYMET_TRANSFER_ESLESTIRME))
			insCodes1 = " 'FOPTR' ";
		else
			insCodes1 = " 'KTTRN', 'KTITR', 'FOPTR'  ";

		if (islemTuru.equals(KSPConstants.KIYMET_TRANSFER))
			insCodes2 = " 'KTTRN' ";
		else if (islemTuru.equals(KSPConstants.KIYMET_TRANSFER_ESLESTIRME))
			insCodes2 = " 'FOPTR'  ";
		else
			insCodes2 = " 'KTTRN', 'FOPTR'  ";

		StringBuilder strSql = new StringBuilder();

		strSql.append("	  SELECT VALORTARIHI,	  ");
		strSql.append("	         SAAT,	  ");
		strSql.append("	         DEVIRNEDENI,	  ");
		strSql.append("	         ISLEM_TIPI,	  ");
		strSql.append("	         TRANSFER_TIPI,	  ");
		strSql.append("	         PARCALI_TRANSFER,	  ");
		strSql.append("	         GONDERENUYE,	  ");
		strSql.append("	         GONDERENYATIRIMCIHESAPNO,	  ");
		strSql.append("	         GONDERENYATIRIMCIALTHESAPNO,	  ");
		strSql.append("	         SDR_INVS_TAX_NO,	  ");
		strSql.append("	         ALANUYE,	  ");
		strSql.append("	         ALANYATIRIMCIHESAPNO,	  ");
		strSql.append("	         ALANYATIRIMCIALTHESAPNO,	  ");
		strSql.append("	         ALANYATIRIMCIADI,	  ");
		strSql.append("	         ALANYATIRIMCISOYADI,	  ");
		strSql.append("	         ALANYATIRIMCIUNVANI,	  ");
		strSql.append("	         MIC,	  ");
		strSql.append("	         ISIN,	  ");
		strSql.append("	         EKTANIM,	  ");
		strSql.append("	         ADET,	  ");
		strSql.append("	         GERCEKLESEN_ADET,	  ");
		strSql.append("	         PURCHASING_DATE,	  ");
		strSql.append("	         PURCHASING_COST,	  ");
		strSql.append("	         TAX_RATE,	  ");
		strSql.append("	         TALIMAT_ID,	  ");
		strSql.append("	         GONDEREN_KULLANICI_KODU,	  ");
		strSql.append("	         ALAN_KULLANICI_KODU,	  ");
		strSql.append("	         EMIR_DURUMU,	  ");
		strSql.append("	         ALANYATIRIMCIADI_SOYADI_UNVANI,  ");
		strSql.append("	         ALAN_YATIRIMCI_SICIL_NO	  ");
		strSql.append("	    FROM (	  ");

		strSql.append(" /* RP155 */ ");
		strSql.append(" SELECT ");
		if (islemTuru.equals(KSPConstants.KIYMET_TRANSFER_ESLESTIRME) && gerceklesen) {
			strSql.append(" TO_CHAR(TRNS.TRANSACTION_DATE,'DD/MM/YYYY') VALORTARIHI, ");
		}
		else {
			strSql.append(" TO_CHAR(STE.VALOR_DATE,'DD/MM/YYYY') VALORTARIHI, ");
		}
		strSql.append(" (substr(TRNS.TRANSACTION_TIME,1,2)||':'||substr(TRNS.TRANSACTION_TIME,3,2)||':'||substr(TRNS.TRANSACTION_TIME,5,2)) SAAT, ");
		strSql.append(TransferUtil.getTransferReasonDescForReports("STE.TRANS_REASON", "DEVIRNEDENI"));
		strSql.append(" DECODE(STE.ORDER_TYPE,'C','İptal','N','Normal') ISLEM_TIPI, ");
		strSql.append(" DECODE(STE.SEC_TRANS_OP_TYPE,1,'DOG',2,'KUO',3,'KUG',4,'KARMA','TANIMSIZ') TRANSFER_TIPI, ");
		strSql.append(" DECODE(STE.PARCALI_TRANS,'N','N','Y','Y') PARCALI_TRANSFER, ");
		strSql.append(" FROM_MBRS.MBR_ID	GONDERENUYE, ");
		strSql.append(" FROM_AIM.MBR_ACC_NO GONDERENYATIRIMCIHESAPNO, ");
		strSql.append(" FROM_SA.SUB_ACC_CODE GONDERENYATIRIMCIALTHESAPNO, ");
		strSql.append(" DECODE(TAX_INFO.SDR_INVS_TAX_NO,null,'',TAX_INFO.SDR_INVS_TAX_NO) SDR_INVS_TAX_NO, ");
		strSql.append(" TO_MBRS.MBR_ID ALANUYE, ");
		strSql.append(" TO_AIM.MBR_ACC_NO ALANYATIRIMCIHESAPNO, ");
		strSql.append(" TO_SA.SUB_ACC_CODE ALANYATIRIMCIALTHESAPNO, ");
		strSql.append(" DECODE(STE.RCV_FNAME,null,'',STE.RCV_FNAME) ALANYATIRIMCIADI, ");
		strSql.append(" DECODE(STE.RCV_LNAME,null,'',STE.RCV_LNAME) ALANYATIRIMCISOYADI, ");
		strSql.append(" DECODE(STE.RCV_TITLE,null,'',STE.RCV_TITLE) ALANYATIRIMCIUNVANI, ");
		strSql.append(" MCS.MIC MIC, ");
		strSql.append(" ISNS.ISIN ISIN, ");
		strSql.append(" SAD.ADD_DEF_CODE EKTANIM, ");
		strSql.append(" INST.AMOUNT ADET, ");
		strSql.append(" TRNS.AMOUNT GERCEKLESEN_ADET, ");
		strSql.append(" DECODE(TAX_INFO.PURCHASING_DATE,null,'',TO_CHAR(TAX_INFO.PURCHASING_DATE,'DD/MM/YYYY')) PURCHASING_DATE, ");
		strSql.append(" TAX_INFO.PURCHASING_COST PURCHASING_COST, ");
		strSql.append(" TAX_INFO.TAX_RATE TAX_RATE, ");
		strSql.append(" INST.INST_ID TALIMAT_ID, ");
		strSql.append(" MU.MBR_USERCODE GONDEREN_KULLANICI_KODU, ");
		strSql.append(" MU2.MBR_USERCODE ALAN_KULLANICI_KODU, ");
		strSql.append(" STE.OP_STAT EMIR_DURUMU, ");
		strSql.append(
		        " trim((DECODE(STE.RCV_FNAME,null,' ',STE.RCV_FNAME)||' ' || DECODE(STE.RCV_LNAME,null,' ',STE.RCV_LNAME)||' ' || DECODE(STE.RCV_TITLE,null,' ',STE.RCV_TITLE))) ALANYATIRIMCIADI_SOYADI_UNVANI, ");
		strSql.append(" DECODE(STE.RCV_REG_NO, null, '', '-1', '', STE.RCV_REG_NO) ALAN_YATIRIMCI_SICIL_NO ");
		strSql.append(" FROM ");
		strSql.append(" SEC_TRANS_ENTRIES STE, ");
		strSql.append(" MEMBERS FROM_MBRS, ");
		strSql.append(" ACCS_IN_MBRS FROM_AIM, ");
		strSql.append(" SUB_ACCOUNTS FROM_SA, ");
		strSql.append(" MEMBERS TO_MBRS, ");
		strSql.append(" ACCS_IN_MBRS TO_AIM, ");
		strSql.append(" SUB_ACCOUNTS TO_SA, ");
		strSql.append(" ISINS_MICS IM, ");
		strSql.append(" MICS MCS, ");
		strSql.append(" ISINS ISNS, ");
		strSql.append(" SEC_CLASSES SECC, ");
		strSql.append(" SEC_TYPES SECT, ");
		strSql.append(" SEC_ADDITIONAL_DEFS SAD, ");
		strSql.append(" INSTRUCTIONS INST, ");
		strSql.append(" MBR_USERS MU, ");
		strSql.append(" MESSAGES MSGS, ");
		strSql.append(" TRANSACTIONS TRNS, ");
		strSql.append(" INST_CODES INSTC, ");
		strSql.append(" MSG_ORDER_TAX_INFOS TAX_INFO, ");
		strSql.append(" MBR_USERS MU2, ");
		strSql.append(" MESSAGES MSGS2 ");
		strSql.append(" WHERE ");
		strSql.append(" STE.RECORD_STATUS='A' ");
		strSql.append(" AND FROM_MBRS.RECORD_STATUS='A' ");
		strSql.append(" AND FROM_AIM.RECORD_STATUS='A' ");
		strSql.append(" AND FROM_SA.RECORD_STATUS='A' ");
		strSql.append(" AND TO_MBRS.RECORD_STATUS='A' ");
		strSql.append(" AND TO_AIM.RECORD_STATUS='A' ");
		strSql.append(" AND TO_SA.RECORD_STATUS='A' ");
		strSql.append(" AND IM.RECORD_STATUS='A' ");
		strSql.append(" AND MCS.RECORD_STATUS='A' ");
		strSql.append(" AND ISNS.RECORD_STATUS='A' ");
		strSql.append(" AND SECC.RECORD_STATUS = 'A' ");
		strSql.append(" AND SECT.RECORD_STATUS = 'A' ");
		strSql.append(" AND SAD.RECORD_STATUS='A' ");
		strSql.append(" AND INST.RECORD_STATUS='A' ");
		strSql.append(" AND MU.RECORD_STATUS='A' ");
		strSql.append(" AND MSGS.RECORD_STATUS='A' ");
		strSql.append(" AND MU2.RECORD_STATUS(+)='A' ");
		strSql.append(" AND MSGS2.RECORD_STATUS(+)='A' ");
		strSql.append(" AND (TRNS.RECORD_STATUS(+) ='A' ) ");
		strSql.append(" AND INSTC.RECORD_STATUS='A' ");
		strSql.append(" AND (TAX_INFO.RECORD_STATUS (+) = 'A' ) ");
		strSql.append(" AND TAX_INFO.MSG_SEQ_NO(+)=STE.MSG_SEQ_NO ");
		strSql.append(" AND STE.MSG_ID_OID=TAX_INFO.MSG_ID_OID(+) ");
		strSql.append(" AND STE.SDR_MBR_ID_OID=FROM_MBRS.OBJID ");
		strSql.append(" AND STE.SDR_INV_ACC_ID_OID=FROM_AIM.CSD_ACC_ID_OID ");
		strSql.append(" AND STE.SDR_INV_SUBACC_NO_OID=FROM_SA.OBJID ");
		strSql.append(" AND STE.RCV_MBR_ID_OID=TO_MBRS.OBJID ");
		strSql.append(" AND STE.RCV_INV_ACC_ID_OID=TO_AIM.CSD_ACC_ID_OID ");
		strSql.append(" AND STE.RCV_INV_SUBACC_NO_OID=TO_SA.OBJID ");
		strSql.append(" AND STE.SDR_MBR_ID_OID<>STE.RCV_MBR_ID_OID ");
		strSql.append(" AND STE.ISIN_MIC_OID=IM.OBJID ");
		strSql.append(" AND IM.ISIN_OID=ISNS.OBJID ");
		strSql.append(" AND IM.MIC_OID=MCS.OBJID ");
		strSql.append(" AND ISNS.DET_CLASS_CODE=SECT.SEC_TYPE_CODE ");
		strSql.append(" AND SECC.OBJID=SECT.SEC_CLASS_CODE_OID ");
		strSql.append(" AND STE.ADD_DEF_CODE_OID=SAD.OBJID ");
		strSql.append(" AND STE.MSG_ID_OID=INST.MSG_ID_OID ");
		strSql.append(" AND STE.MSG_SEQ_NO=INST.MSG_SEQ_NO ");
		strSql.append(" AND STE.CONFIRM_MSG_ID_OID=MSGS.OBJID ");
		strSql.append(" AND MSGS.SDR_USERCODE_OID=MU.OBJID ");
		strSql.append(" AND STE.ACCEPT_MSG_ID_OID=MSGS2.OBJID(+) ");
		strSql.append(" AND MSGS2.SDR_USERCODE_OID=MU2.OBJID(+) ");
		strSql.append(" AND TRNS.INST_OID(+)=INST.OBJID ");
		strSql.append(" AND INST.INST_CODE_OID = INSTC.OBJID ");
		strSql.append(" AND ");
		strSql.append(" (((INST.INST_STAT = 'OK' OR (INST.INST_STAT IN('BB','TB') AND INST.AMOUNT!=INST.REMAINDER))  ");
		strSql.append(" AND INSTC.INST_CODE IN ( " + insCodes1 + ") ");
		strSql.append(" AND ((STE.OP_STAT='KO'))) ");
		strSql.append(" OR ");
		strSql.append(" ((INST.INST_STAT = 'IK' ) ");
		strSql.append(" AND INSTC.INST_CODE IN ( " + insCodes2 + ") ");
		strSql.append(" AND ((STE.OP_STAT='P')))) ");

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
			strSql.append(" AND STE.TRANS_REASON=? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", transferReason);
		}

		if (!transferOpType.equals("")) {
			strSql.append(" AND STE.SEC_TRANS_OP_TYPE=? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", transferOpType);
		}

		if (!fromMember.equals("")) {
			strSql.append(" AND FROM_MBRS.MBR_ID=?  ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", fromMember);
		}

		if (!fromAcc.equals("")) {
			strSql.append(" AND FROM_AIM.MBR_ACC_NO=? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", fromAcc);
		}

		if (!fromSub.equals("")) {
			strSql.append(" AND FROM_SA.SUB_ACC_CODE=? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", fromSub);
		}

		if (!toMem.equals("")) {
			strSql.append(" AND TO_MBRS.MBR_ID=? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", toMem);
		}

		if (!toAcc.equals("")) {
			strSql.append(" AND TO_AIM.MBR_ACC_NO=? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", toAcc);
		}

		if (!toSub.equals("")) {
			strSql.append(" AND TO_SA.SUB_ACC_CODE=? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", toSub);
		}

		if (!mic.equals("")) {
			strSql.append(" AND MCS.MIC>=? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", mic);
		}

		if (!mic2.equals("")) {
			strSql.append(" AND MCS.MIC<=? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", mic2);
		}

		if (!isin.equals("")) {
			strSql.append(" AND ISNS.ISIN>=? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", isin);
		}

		if (!isin2.equals("")) {
			strSql.append(" AND ISNS.ISIN<=? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", isin2);
		}

		if (!defCode.equals("")) {
			strSql.append(" AND SAD.ADD_DEF_CODE>=? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", defCode);
		}

		if (!defCode2.equals("")) {
			strSql.append(" AND SAD.ADD_DEF_CODE<=? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", defCode2);
		}

		if (!kiymetSinifi.equals("")) {
			strSql.append(" AND SECC.SEC_CLASS_CODE = ?	 ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", kiymetSinifi);
		}

		if (!adet.equals("")) {
			strSql.append(" AND STE.TRANS_AMOUNT>=? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", adet);
		}

		if (!adet2.equals("")) {
			strSql.append(" AND STE.TRANS_AMOUNT<=? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", adet2);
		}

		if (!instId.equals("")) {
			strSql.append(" AND INST.INST_ID=? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", instId);
		}

		if (!parcaliTransfer.equals("")) {
			strSql.append(" AND STE.PARCALI_TRANS=? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", parcaliTransfer);
		}

		if (!garantili.equals("")) {
			strSql.append(" AND STE.GUARANTEED=? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", garantili);
		}

		if (!durum.equals("")) {
			strSql.append(" AND STE.ORDER_TYPE=? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", durum);
		}

		if (!kullaniciKodu.equals("")) {
			strSql.append(" AND MU.MBR_USERCODE=? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", kullaniciKodu);
		}
		if (islemTuru.equals(KSPConstants.KIYMET_TRANSFER_ESLESTIRME))
			insCodes1 = "  'FOPGR' , 'FOPCK'";
		else
			insCodes1 = "   'FOPGR' , 'FOPCK' ";

		if (islemTuru.equals(KSPConstants.KIYMET_TRANSFER_ESLESTIRME))
			insCodes2 = " 'FOPGR' , 'FOPCK' ";
		else
			insCodes2 = " 'FOPGR' , 'FOPCK' ";
		if (islemTuru.equals("") || islemTuru.equals(KSPConstants.KIYMET_TRANSFER_ESLESTIRME)) {
			strSql.append(" UNION ALL SELECT ");

			if (islemTuru.equals(KSPConstants.KIYMET_TRANSFER_ESLESTIRME) && gerceklesen) {
				strSql.append(" TO_CHAR(TRNS.TRANSACTION_DATE,'DD/MM/YYYY') VALORTARIHI, ");
			}
			else {
				strSql.append(" TO_CHAR(STE.VALOR_DATE,'DD/MM/YYYY') VALORTARIHI, ");
			}
			strSql.append(" (substr(TRNS.TRANSACTION_TIME,1,2)||':'||substr(TRNS.TRANSACTION_TIME,3,2)||':'||substr(TRNS.TRANSACTION_TIME,5,2)) SAAT, ");
			strSql.append(TransferUtil.getTransferReasonDescForReports("STE.TRANS_REASON", "DEVIRNEDENI"));
			strSql.append(" DECODE(STE.ORDER_TYPE,'C','İptal','N','Normal') ISLEM_TIPI, ");
			strSql.append(" DECODE(STE.SEC_TRANS_OP_TYPE,1,'DOG',2,'KUO',3,'KUG',4,'KARMA','TANIMSIZ') TRANSFER_TIPI, ");
			strSql.append(" DECODE(STE.PARCALI_TRANS,'N','N','Y','Y') PARCALI_TRANSFER, ");
			strSql.append(" FROM_MBRS.MBR_ID	GONDERENUYE, ");
			strSql.append(" FROM_AIM.MBR_ACC_NO GONDERENYATIRIMCIHESAPNO, ");
			strSql.append(" FROM_SA.SUB_ACC_CODE GONDERENYATIRIMCIALTHESAPNO, ");
			strSql.append(" DECODE(TAX_INFO.SDR_INVS_TAX_NO,null,'',TAX_INFO.SDR_INVS_TAX_NO) SDR_INVS_TAX_NO, ");
			strSql.append(" FEA.EXT_MBR_ID  ALANUYE , ");
			strSql.append(" FEA.FOP_EXT_ACC ALANYATIRIMCIHESAPNO , ");
			strSql.append(" '' ALANYATIRIMCIALTHESAPNO, ");
			strSql.append(" DECODE(STE.RCV_FNAME,null,'',STE.RCV_FNAME) ALANYATIRIMCIADI, ");
			strSql.append(" DECODE(STE.RCV_LNAME,null,'',STE.RCV_LNAME) ALANYATIRIMCISOYADI, ");
			strSql.append(" DECODE(STE.RCV_TITLE,null,'',STE.RCV_TITLE) ALANYATIRIMCIUNVANI, ");
			strSql.append(" MCS.MIC MIC, ");
			strSql.append(" ISNS.ISIN ISIN, ");
			strSql.append(" SAD.ADD_DEF_CODE EKTANIM, ");
			strSql.append(" INST.AMOUNT ADET, ");
			strSql.append(" TRNS.AMOUNT GERCEKLESEN_ADET, ");
			strSql.append(" DECODE(TAX_INFO.PURCHASING_DATE,null,'',TO_CHAR(TAX_INFO.PURCHASING_DATE,'DD/MM/YYYY')) PURCHASING_DATE, ");
			strSql.append(" TAX_INFO.PURCHASING_COST PURCHASING_COST, ");
			strSql.append(" TAX_INFO.TAX_RATE TAX_RATE, ");
			strSql.append(" INST.INST_ID TALIMAT_ID, ");
			strSql.append(" MU.MBR_USERCODE GONDEREN_KULLANICI_KODU, ");
			strSql.append(" MU2.MBR_USERCODE ALAN_KULLANICI_KODU, ");
			strSql.append(" STE.OP_STAT EMIR_DURUMU, ");
			strSql.append(
			        " trim((DECODE(STE.RCV_FNAME,null,' ',STE.RCV_FNAME)||' ' || DECODE(STE.RCV_LNAME,null,' ',STE.RCV_LNAME)||' ' || DECODE(STE.RCV_TITLE,null,' ',STE.RCV_TITLE))) ALANYATIRIMCIADI_SOYADI_UNVANI, ");
			strSql.append(" DECODE(STE.RCV_REG_NO, null, '', '-1', '', STE.RCV_REG_NO) ALAN_YATIRIMCI_SICIL_NO ");
			strSql.append(" FROM ");
			strSql.append(" SEC_TRANS_ENTRIES STE, FOP_EXT_ACCS FEA,FOP_MATCHED_ORDERS FMO , FOP_ORDERS FOP ,");
			strSql.append(" MEMBERS FROM_MBRS, ");
			strSql.append(" ACCS_IN_MBRS FROM_AIM, ");
			strSql.append(" SUB_ACCOUNTS FROM_SA, ");
			strSql.append(" ISINS_MICS IM, ");
			strSql.append(" MICS MCS, ");
			strSql.append(" ISINS ISNS, ");
			strSql.append(" SEC_CLASSES SECC, ");
			strSql.append(" SEC_TYPES SECT, ");
			strSql.append(" SEC_ADDITIONAL_DEFS SAD, ");
			strSql.append(" INSTRUCTIONS INST, ");
			strSql.append(" MBR_USERS MU, ");
			strSql.append(" MESSAGES MSGS, ");
			strSql.append(" TRANSACTIONS TRNS, ");
			strSql.append(" INST_CODES INSTC, ");
			strSql.append(" MSG_ORDER_TAX_INFOS TAX_INFO, ");
			strSql.append(" MBR_USERS MU2, ");
			strSql.append(" MESSAGES MSGS2 ");
			strSql.append(" WHERE ");
			strSql.append(" STE.RECORD_STATUS='A' ");
			strSql.append(" AND FEA.RECORD_STATUS='A' ");
			strSql.append(" AND FMO.RECORD_STATUS='A' ");
			strSql.append(" AND FOP.RECORD_STATUS='A' ");
			strSql.append(" AND FROM_MBRS.RECORD_STATUS='A' ");
			strSql.append(" AND FROM_AIM.RECORD_STATUS='A' ");
			strSql.append(" AND FROM_SA.RECORD_STATUS='A' ");
			strSql.append(" AND IM.RECORD_STATUS='A' ");
			strSql.append(" AND MCS.RECORD_STATUS='A' ");
			strSql.append(" AND ISNS.RECORD_STATUS='A' ");
			strSql.append(" AND SECC.RECORD_STATUS = 'A' ");
			strSql.append(" AND SECT.RECORD_STATUS = 'A' ");
			strSql.append(" AND SAD.RECORD_STATUS='A' ");
			strSql.append(" AND INST.RECORD_STATUS='A' ");
			strSql.append(" AND MU.RECORD_STATUS='A' ");
			strSql.append(" AND MSGS.RECORD_STATUS='A' ");
			strSql.append(" AND MU2.RECORD_STATUS(+)='A' ");
			strSql.append(" AND MSGS2.RECORD_STATUS(+)='A' ");
			strSql.append(" AND (TRNS.RECORD_STATUS(+) ='A' ) ");
			strSql.append(" AND INSTC.RECORD_STATUS='A' ");
			strSql.append(" AND (TAX_INFO.RECORD_STATUS (+) = 'A' ) ");
			strSql.append(" AND TAX_INFO.MSG_SEQ_NO(+)=STE.MSG_SEQ_NO ");
			strSql.append(" AND STE.MSG_ID_OID=TAX_INFO.MSG_ID_OID(+) ");
			strSql.append(" AND STE.SDR_MBR_ID_OID=FROM_MBRS.OBJID ");
			strSql.append(" AND STE.SDR_INV_ACC_ID_OID=FROM_AIM.CSD_ACC_ID_OID ");
			strSql.append(" AND STE.SDR_INV_SUBACC_NO_OID=FROM_SA.OBJID ");
			// strSql.append(" AND STE.SDR_MBR_ID_OID<>STE.RCV_MBR_ID_OID ");
			strSql.append(" AND STE.ISIN_MIC_OID=IM.OBJID ");
			strSql.append(" AND IM.ISIN_OID=ISNS.OBJID ");
			strSql.append(" AND IM.MIC_OID=MCS.OBJID ");
			strSql.append(" AND ISNS.DET_CLASS_CODE=SECT.SEC_TYPE_CODE ");
			strSql.append(" AND SECC.OBJID=SECT.SEC_CLASS_CODE_OID ");
			strSql.append(" AND STE.ADD_DEF_CODE_OID=SAD.OBJID ");
			strSql.append(" AND STE.MSG_ID_OID=INST.MSG_ID_OID ");
			strSql.append(" AND STE.MSG_SEQ_NO=INST.MSG_SEQ_NO ");
			strSql.append(" AND STE.CONFIRM_MSG_ID_OID=MSGS.OBJID ");
			strSql.append(" AND MSGS.SDR_USERCODE_OID=MU.OBJID ");
			strSql.append(" AND STE.ACCEPT_MSG_ID_OID=MSGS2.OBJID(+) ");
			strSql.append(" AND MSGS2.SDR_USERCODE_OID=MU2.OBJID(+) ");
			strSql.append(" AND TRNS.INST_OID(+)=INST.OBJID ");
			strSql.append(" AND INST.INST_CODE_OID = INSTC.OBJID ");
			strSql.append(" AND FMO.SEC_TRANS_ENTRY_OID = STE.OBJID ");
			strSql.append(" AND FMO.FOP_ORDER_OID = FOP.OBJID ");
			strSql.append(" AND FOP.ACC_EXT_ID_OID = FEA.OBJID ");
			strSql.append(" AND FOP.IE_FLAG = 'E' ");
			strSql.append(" AND ");
			strSql.append(" (((INST.INST_STAT = 'OK' OR (INST.INST_STAT IN('BB','TB') AND INST.AMOUNT!=INST.REMAINDER))  ");
			strSql.append(" AND INSTC.INST_CODE IN ( " + insCodes1 + ") ");
			strSql.append(" AND ((STE.OP_STAT='KO'))) ");
			strSql.append(" OR ");
			strSql.append(" ((INST.INST_STAT = 'IK' ) ");
			strSql.append(" AND INSTC.INST_CODE IN ( " + insCodes2 + ") ");
			strSql.append(" AND ((STE.OP_STAT='P')))) ");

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
				strSql.append(" AND STE.TRANS_REASON=? ");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", transferReason);
			}

			if (!transferOpType.equals("")) {
				strSql.append(" AND STE.SEC_TRANS_OP_TYPE=? ");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", transferOpType);
			}

			if (!fromMember.equals("")) {
				strSql.append(" AND FROM_MBRS.MBR_ID = ?  ");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", fromMember);
			}

			if (!fromAcc.equals("")) {
				strSql.append(" AND FROM_AIM.MBR_ACC_NO = ? ");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", fromAcc);
			}

			if (!fromSub.equals("")) {
				strSql.append(" AND FROM_SA.SUB_ACC_CODE=? ");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", fromSub);
			}

			if (!toMem.equals("")) {
				strSql.append(" AND FEA.EXT_MBR_ID = ? ");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", toMem);
			}

			if (!toAcc.equals("")) {
				strSql.append(" AND FEA.FOP_EXT_ACC = ? ");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", toAcc);
			}

			if (!mic.equals("")) {
				strSql.append(" AND MCS.MIC>=? ");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", mic);
			}

			if (!mic2.equals("")) {
				strSql.append(" AND MCS.MIC<=? ");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", mic2);
			}

			if (!isin.equals("")) {
				strSql.append(" AND ISNS.ISIN>=? ");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", isin);
			}

			if (!isin2.equals("")) {
				strSql.append(" AND ISNS.ISIN<=? ");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", isin2);
			}

			if (!defCode.equals("")) {
				strSql.append(" AND SAD.ADD_DEF_CODE>=? ");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", defCode);
			}

			if (!defCode2.equals("")) {
				strSql.append(" AND SAD.ADD_DEF_CODE<=? ");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", defCode2);
			}

			if (!kiymetSinifi.equals("")) {
				strSql.append(" AND SECC.SEC_CLASS_CODE = ?	 ");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", kiymetSinifi);
			}

			if (!adet.equals("")) {
				strSql.append(" AND STE.TRANS_AMOUNT>=? ");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", adet);
			}

			if (!adet2.equals("")) {
				strSql.append(" AND STE.TRANS_AMOUNT<=? ");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", adet2);
			}

			if (!instId.equals("")) {
				strSql.append(" AND INST.INST_ID=? ");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", instId);
			}

			if (!parcaliTransfer.equals("")) {
				strSql.append(" AND STE.PARCALI_TRANS=? ");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", parcaliTransfer);
			}

			if (!garantili.equals("")) {
				strSql.append(" AND STE.GUARANTEED=? ");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", garantili);
			}

			if (!durum.equals("")) {
				strSql.append(" AND STE.ORDER_TYPE=? ");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", durum);
			}

			if (!kullaniciKodu.equals("")) {
				strSql.append(" AND MU.MBR_USERCODE=? ");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", kullaniciKodu);
			}

			strSql.append(" UNION ALL SELECT ");

			if (islemTuru.equals(KSPConstants.KIYMET_TRANSFER_ESLESTIRME) && gerceklesen) {
				strSql.append(" TO_CHAR(TRNS.TRANSACTION_DATE,'DD/MM/YYYY') VALORTARIHI, ");
			}
			else {
				strSql.append(" TO_CHAR(STE.VALOR_DATE,'DD/MM/YYYY') VALORTARIHI, ");
			}

			strSql.append(" (substr(TRNS.TRANSACTION_TIME,1,2)||':'||substr(TRNS.TRANSACTION_TIME,3,2)||':'||substr(TRNS.TRANSACTION_TIME,5,2)) SAAT, ");
			strSql.append(TransferUtil.getTransferReasonDescForReports("STE.TRANS_REASON", "DEVIRNEDENI"));
			strSql.append(" DECODE(STE.ORDER_TYPE,'C','İptal','N','Normal') ISLEM_TIPI, ");
			strSql.append(" DECODE(STE.SEC_TRANS_OP_TYPE,1,'DOG',2,'KUO',3,'KUG',4,'KARMA','TANIMSIZ') TRANSFER_TIPI, ");
			strSql.append(" DECODE(STE.PARCALI_TRANS,'N','N','Y','Y') PARCALI_TRANSFER, ");
			strSql.append(" FEA.EXT_MBR_ID GONDERENUYE , ");
			strSql.append(" FEA.FOP_EXT_ACC GONDERENYATIRIMCIHESAPNO , ");
			strSql.append(" '' GONDERENYATIRIMCIALTHESAPNO, ");
			strSql.append(" DECODE(TAX_INFO.SDR_INVS_TAX_NO,null,'',TAX_INFO.SDR_INVS_TAX_NO) SDR_INVS_TAX_NO, ");
			strSql.append(" TO_MBRS.MBR_ID  ALANUYE , ");
			strSql.append(" TO_AIM.MBR_ACC_NO  ALANYATIRIMCIHESAPNO , ");
			strSql.append(" TO_SA.SUB_ACC_CODE ALANYATIRIMCIALTHESAPNO, ");
			strSql.append(" DECODE(STE.RCV_FNAME,null,'',STE.RCV_FNAME) ALANYATIRIMCIADI, ");
			strSql.append(" DECODE(STE.RCV_LNAME,null,'',STE.RCV_LNAME) ALANYATIRIMCISOYADI, ");
			strSql.append(" DECODE(STE.RCV_TITLE,null,'',STE.RCV_TITLE) ALANYATIRIMCIUNVANI, ");
			strSql.append(" MCS.MIC MIC, ");
			strSql.append(" ISNS.ISIN ISIN, ");
			strSql.append(" SAD.ADD_DEF_CODE EKTANIM, ");
			strSql.append(" INST.AMOUNT ADET, ");
			strSql.append(" TRNS.AMOUNT GERCEKLESEN_ADET, ");
			strSql.append(" DECODE(TAX_INFO.PURCHASING_DATE,null,'',TO_CHAR(TAX_INFO.PURCHASING_DATE,'DD/MM/YYYY')) PURCHASING_DATE, ");
			strSql.append(" TAX_INFO.PURCHASING_COST PURCHASING_COST, ");
			strSql.append(" TAX_INFO.TAX_RATE TAX_RATE, ");
			strSql.append(" INST.INST_ID TALIMAT_ID, ");
			strSql.append(" MU.MBR_USERCODE GONDEREN_KULLANICI_KODU, ");
			strSql.append(" MU2.MBR_USERCODE ALAN_KULLANICI_KODU, ");
			strSql.append(" STE.OP_STAT EMIR_DURUMU, ");
			strSql.append(
			        " trim((DECODE(STE.RCV_FNAME,null,' ',STE.RCV_FNAME)||' ' || DECODE(STE.RCV_LNAME,null,' ',STE.RCV_LNAME)||' ' || DECODE(STE.RCV_TITLE,null,' ',STE.RCV_TITLE))) ALANYATIRIMCIADI_SOYADI_UNVANI, ");
			strSql.append(" DECODE(STE.RCV_REG_NO, null, '', '-1', '', STE.RCV_REG_NO) ALAN_YATIRIMCI_SICIL_NO ");
			strSql.append(" FROM ");
			strSql.append(" SEC_TRANS_ENTRIES STE, FOP_EXT_ACCS FEA,FOP_MATCHED_ORDERS FMO , FOP_ORDERS FOP ,");
			strSql.append(" MEMBERS TO_MBRS, ");
			strSql.append(" ACCS_IN_MBRS TO_AIM, ");
			strSql.append(" SUB_ACCOUNTS TO_SA, ");
			strSql.append(" ISINS_MICS IM, ");
			strSql.append(" MICS MCS, ");
			strSql.append(" ISINS ISNS, ");
			strSql.append(" SEC_CLASSES SECC, ");
			strSql.append(" SEC_TYPES SECT, ");
			strSql.append(" SEC_ADDITIONAL_DEFS SAD, ");
			strSql.append(" INSTRUCTIONS INST, ");
			strSql.append(" MBR_USERS MU, ");
			strSql.append(" MESSAGES MSGS, ");
			strSql.append(" TRANSACTIONS TRNS, ");
			strSql.append(" INST_CODES INSTC, ");
			strSql.append(" MSG_ORDER_TAX_INFOS TAX_INFO, ");
			strSql.append(" MBR_USERS MU2, ");
			strSql.append(" MESSAGES MSGS2 ");
			strSql.append(" WHERE ");
			strSql.append(" STE.RECORD_STATUS='A' ");
			strSql.append(" AND FEA.RECORD_STATUS='A' ");
			strSql.append(" AND FMO.RECORD_STATUS='A' ");
			strSql.append(" AND FOP.RECORD_STATUS='A' ");
			strSql.append(" AND TO_MBRS.RECORD_STATUS='A' ");
			strSql.append(" AND TO_AIM.RECORD_STATUS='A' ");
			strSql.append(" AND TO_SA.RECORD_STATUS='A' ");
			strSql.append(" AND IM.RECORD_STATUS='A' ");
			strSql.append(" AND MCS.RECORD_STATUS='A' ");
			strSql.append(" AND ISNS.RECORD_STATUS='A' ");
			strSql.append(" AND SECC.RECORD_STATUS = 'A' ");
			strSql.append(" AND SECT.RECORD_STATUS = 'A' ");
			strSql.append(" AND SAD.RECORD_STATUS='A' ");
			strSql.append(" AND INST.RECORD_STATUS='A' ");
			strSql.append(" AND MU.RECORD_STATUS='A' ");
			strSql.append(" AND MSGS.RECORD_STATUS='A' ");
			strSql.append(" AND MU2.RECORD_STATUS(+)='A' ");
			strSql.append(" AND MSGS2.RECORD_STATUS(+)='A' ");
			strSql.append(" AND (TRNS.RECORD_STATUS(+) ='A' ) ");
			strSql.append(" AND INSTC.RECORD_STATUS='A' ");
			strSql.append(" AND (TAX_INFO.RECORD_STATUS (+) = 'A' ) ");
			strSql.append(" AND TAX_INFO.MSG_SEQ_NO(+)=STE.MSG_SEQ_NO ");
			strSql.append(" AND STE.MSG_ID_OID=TAX_INFO.MSG_ID_OID(+) ");
			strSql.append(" AND STE.RCV_MBR_ID_OID=TO_MBRS.OBJID ");
			strSql.append(" AND STE.RCV_INV_ACC_ID_OID=TO_AIM.CSD_ACC_ID_OID ");
			strSql.append(" AND STE.RCV_INV_SUBACC_NO_OID=TO_SA.OBJID ");
			// strSql.append(" AND STE.SDR_MBR_ID_OID<>STE.RCV_MBR_ID_OID ");
			strSql.append(" AND STE.ISIN_MIC_OID=IM.OBJID ");
			strSql.append(" AND IM.ISIN_OID=ISNS.OBJID ");
			strSql.append(" AND IM.MIC_OID=MCS.OBJID ");
			strSql.append(" AND ISNS.DET_CLASS_CODE=SECT.SEC_TYPE_CODE ");
			strSql.append(" AND SECC.OBJID=SECT.SEC_CLASS_CODE_OID ");
			strSql.append(" AND STE.ADD_DEF_CODE_OID=SAD.OBJID ");
			strSql.append(" AND STE.MSG_ID_OID=INST.MSG_ID_OID ");
			strSql.append(" AND STE.MSG_SEQ_NO=INST.MSG_SEQ_NO ");
			strSql.append(" AND STE.CONFIRM_MSG_ID_OID=MSGS.OBJID ");
			strSql.append(" AND MSGS.SDR_USERCODE_OID=MU.OBJID ");
			strSql.append(" AND STE.ACCEPT_MSG_ID_OID=MSGS2.OBJID(+) ");
			strSql.append(" AND MSGS2.SDR_USERCODE_OID=MU2.OBJID(+) ");
			strSql.append(" AND TRNS.INST_OID(+)=INST.OBJID ");
			strSql.append(" AND INST.INST_CODE_OID = INSTC.OBJID ");
			strSql.append(" AND FMO.SEC_TRANS_ENTRY_OID = STE.OBJID ");
			strSql.append(" AND FMO.FOP_ORDER_OID = FOP.OBJID ");
			strSql.append(" AND FOP.ACC_EXT_ID_OID = FEA.OBJID ");
			strSql.append(" AND FOP.IE_FLAG = 'E' ");
			strSql.append(" AND ");
			strSql.append(" (((INST.INST_STAT = 'OK' OR (INST.INST_STAT IN('BB','TB') AND INST.AMOUNT!=INST.REMAINDER))  ");
			strSql.append(" AND INSTC.INST_CODE IN ( " + insCodes1 + ") ");
			strSql.append(" AND ((STE.OP_STAT='KO'))) ");
			strSql.append(" OR ");
			strSql.append(" ((INST.INST_STAT = 'IK' ) ");
			strSql.append(" AND INSTC.INST_CODE IN ( " + insCodes2 + ") ");
			strSql.append(" AND ((STE.OP_STAT='P')))) ");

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
				strSql.append(" AND STE.TRANS_REASON=? ");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", transferReason);
			}

			if (!transferOpType.equals("")) {
				strSql.append(" AND STE.SEC_TRANS_OP_TYPE=? ");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", transferOpType);
			}

			if (!fromMember.equals("")) {
				strSql.append(" AND FEA.EXT_MBR_ID = ?   ");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", fromMember);
			}

			if (!fromAcc.equals("")) {
				strSql.append(" AND FEA.FOP_EXT_ACC = ? ");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", fromAcc);
			}

			if (!toSub.equals("")) {
				strSql.append(" AND TO_SA.SUB_ACC_CODE=? ");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", toSub);
			}

			if (!toMem.equals("")) {
				strSql.append(" AND TO_MBRS.MBR_ID = ? ");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", toMem);
			}

			if (!toAcc.equals("")) {
				strSql.append(" AND TO_AIM.MBR_ACC_NO = ?  ");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", toAcc);
			}
			if (!mic.equals("")) {
				strSql.append(" AND MCS.MIC>=? ");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", mic);
			}

			if (!mic2.equals("")) {
				strSql.append(" AND MCS.MIC<=? ");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", mic2);
			}

			if (!isin.equals("")) {
				strSql.append(" AND ISNS.ISIN>=? ");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", isin);
			}

			if (!isin2.equals("")) {
				strSql.append(" AND ISNS.ISIN<=? ");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", isin2);
			}

			if (!defCode.equals("")) {
				strSql.append(" AND SAD.ADD_DEF_CODE>=? ");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", defCode);
			}

			if (!defCode2.equals("")) {
				strSql.append(" AND SAD.ADD_DEF_CODE<=? ");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", defCode2);
			}

			if (!kiymetSinifi.equals("")) {
				strSql.append(" AND SECC.SEC_CLASS_CODE = ?	 ");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", kiymetSinifi);
			}

			if (!adet.equals("")) {
				strSql.append(" AND STE.TRANS_AMOUNT>=? ");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", adet);
			}

			if (!adet2.equals("")) {
				strSql.append(" AND STE.TRANS_AMOUNT<=? ");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", adet2);
			}

			if (!instId.equals("")) {
				strSql.append(" AND INST.INST_ID=? ");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", instId);
			}

			if (!parcaliTransfer.equals("")) {
				strSql.append(" AND STE.PARCALI_TRANS=? ");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", parcaliTransfer);
			}

			if (!garantili.equals("")) {
				strSql.append(" AND STE.GUARANTEED=? ");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", garantili);
			}

			if (!durum.equals("")) {
				strSql.append(" AND STE.ORDER_TYPE=? ");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", durum);
			}

			if (!kullaniciKodu.equals("")) {
				strSql.append(" AND MU.MBR_USERCODE=? ");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", kullaniciKodu);
			}
		}
		strSql.append(" ) ORDER BY ");
		strSql.append(" VALORTARIHI , ");
		strSql.append(" SAAT , ");
		strSql.append(" TALIMAT_ID DESC ");

		spOut.put("SQL_STR", strSql.toString());
		return spOut;
	}

	/**
	 * MKK_TRANSFER_REPORTS_DATE_CONTROL
	 * 
	 * @param inbag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TRANSFER_REPORTS_DATE_CONTROL, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_TRANSFER_REPORTS_DATE_CONTROL)
 public static CSBag controlDate(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			MKKDateTime reportStartDate = new MKKDateTime(
					CacheUtil.getGeneralParamByKeyCode("MKS_REPORT_START_DATE", MKKDateTimeUtil.addDays(-DAYS_IN_YEAR).toString()).getKeyValue());
			MKKDateTime valorDate = new MKKDateTime(inBag.get("VALOR_DATE").toString());
			if (MKKDateTimeUtil.isBeforeDate(valorDate, reportStartDate))
				outBag.put("ACCESS_OK", false);
			else
				outBag.put("ACCESS_OK", true);
			outBag.put("REPORT_START_DATE", reportStartDate.toDateString("."));
		}
		catch (Exception e) {
			ExceptionHandler.throwCSException(e);
		}
		return outBag;
	}
}
