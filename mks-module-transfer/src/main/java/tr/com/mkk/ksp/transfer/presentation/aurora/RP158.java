package tr.com.mkk.ksp.transfer.presentation.aurora;

/**
 * @author otortop
 *
 *         Window - Preferences - Java - Code Style - Code Templates
 */
import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.transfer.internal.TransferUtil;

public class RP158 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws Exception {

		SP spOut = new SP();

		String msgId = bagIn.get("MESSAGE_ID").toString();
		String senderReference = bagIn.get("SENDER_REFERENCE").toString();
		String msgSeqNo = bagIn.get("MSG_SEQ_NO").toString();
		String secTransOpType = bagIn.get("SEC_TRANS_OP_TYPE").toString();
		String secOpStat = bagIn.get("SEC_OP_STAT").toString();
		String mbrClass = bagIn.get("MBR_CLASS").toString();
		String fromMember = bagIn.get("FROM_MEM").toString();
		String fromAcc = bagIn.get("FROM_ACC").toString();
		String fromSub = bagIn.get("FROM_SUB").toString();
		String toMem = bagIn.get("TO_MEM").toString();
		String toAcc = bagIn.get("TO_ACC").toString();
		String toSub = bagIn.get("TO_SUB").toString();
		String isin1 = bagIn.get("ISIN1").toString();
		String isin2 = bagIn.get("ISIN2").toString();
		String mic = bagIn.get("MIC1").toString();
		String defCode = bagIn.get("ADD_DEF_CODE1").toString();
		String defCode2 = bagIn.get("ADD_DEF_CODE2").toString();
		String amount1 = bagIn.get("AMOUNT1").toString();
		String amount2 = bagIn.get("AMOUNT2").toString();
		String valordate1 = bagIn.get("DATE1").toString();
		String valordate2 = bagIn.get("DATE1").toString();// ??? date2
		String mbrUserCode = bagIn.get("KULLANICI_KODU").toString();
		String orderType = bagIn.get("ISLEM_TIPI").toString();
		String exceptSender = bagIn.get("GONDEREN_HARIC").toString();
		String exceptReceiver = bagIn.get("ALAN_HARIC").toString();
		String kiymetSinifi = bagIn.get("KIYMET_SINIFI").toString();

		String sqlStr = "";

		sqlStr = "SELECT /* RP158 Transfer Emirleri Sorgusu */  ";
		sqlStr += " MESSAGES.MESSAGE_ID MESAJ_ID, " +
				"(substr(SEC.EARLIEST_TIME,1,2)||':'||substr(SEC.EARLIEST_TIME,3,2)||':'||substr(SEC.EARLIEST_TIME,5,2)) EN_ERKEN_GERCEKLESME, " +
				"(substr(SEC.LATEST_TIME,1,2)||':'||substr(SEC.LATEST_TIME,3,2)||':'||substr(SEC.LATEST_TIME,5,2)) EN_GEC_GERCEKLESME, " +
				"SEC.MSG_SEQ_NO EMIR_SIRA_NO, " +
				"DECODE(SEC.SEC_TRANS_OP_TYPE,1,'DOG',2,'KUO',3,'KUG',4,'KARMA','TANIMSIZ') TRANSFER_TIPI, " +
				"SEC.OP_STAT EMIR_DURUMU, " +
				"TO_CHAR(SEC.VALOR_DATE,'DD/MM/YYYY') VALOR_TARIHI, " +
				"TO_CHAR(SEC.LATEST_DATE,'DD/MM/YYYY') GECERLILIK_TARIHI, " +
				"TO_CHAR(SEC.TRANS_DATE,'DD/MM/YYYY') TRANSFER_TARIHI, " +
				"DECODE(SEC.ORDER_TYPE,'C','IPTAL','N','NORMAL') ISLEM_TIPI, " +
				"MBR_USERS.MBR_USERCODE KULLANICI_KODU, " +
				"FROM_MEM.MBR_ID	GONDEREN_UYE, " +
				"FROM_AIM.MBR_ACC_NO GONDEREN_HESAP, " +
				"FROM_SUB.SUB_ACC_CODE GONDEREN_ALT_HESAP, " +
				"DECODE(TAX_INFO.SDR_INVS_TAX_NO,null,'',TAX_INFO.SDR_INVS_TAX_NO) SDR_INVS_TAX_NO, " +
				"TO_MEM.MBR_ID ALAN_UYE, " +
				"TO_AIM.MBR_ACC_NO ALAN_HESAP, " +
				"TO_SUB.SUB_ACC_CODE ALAN_ALT_HESAP, " +
				"MICS.MIC MIC, " +
				"ISINS.ISIN ISIN, " +
				"SAD.ADD_DEF_CODE EKTANIM, " +
				"DECODE(INS.INST_ID,NULL,'',INS.INST_ID) TALIMAT_ID, " +
				"SEC.TRANS_AMOUNT ADET , " +
				"DECODE(INS.INST_ID,null,0,DECODE(SEC.OP_STAT , 'KO', (INS.AMOUNT-INS.REMAINDER),0)) GERCEKLESEN_ADET, " +
				"DECODE(TAX_INFO.PURCHASING_DATE,null,'',TO_CHAR(TAX_INFO.PURCHASING_DATE,'DD/MM/YYYY')) PURCHASING_DATE, " +
				"TAX_INFO.PURCHASING_COST PURCHASING_COST, " +
				"TAX_INFO.TAX_RATE TAX_RATE, " +
				"SEC.MBR_PRIORITY ONCELIK, " +
				"SEC.PARCALI_BLOKAJ PARCALI_BLOKAJ, " +
				"SEC.PARCALI_TRANS PARCALI_TRANS, " +
				TransferUtil.getTransferReasonDescForReports("SEC.TRANS_REASON", "TRANSFER_NEDENI") +
				"SEC.BLOCKAGE_CODE BLOKAJ_KODU, " +
		        "SEC.TRANS_COMMENTS KABUL_RED_NEDENI, " +
		        "trim((DECODE(SEC.RCV_FNAME,null,' ',SEC.RCV_FNAME)||' ' || DECODE(SEC.RCV_LNAME,null,' ',SEC.RCV_LNAME)||' ' || DECODE(SEC.RCV_TITLE,null,' ',SEC.RCV_TITLE))) ALANYATIRIMCIADI_SOYADI_UNVANI, "
		        +
		        "DECODE(SEC.RCV_FNAME, null, '', SEC.RCV_FNAME) ALANYATIRIMCIADI, " +
		        "DECODE(SEC.RCV_LNAME, null, '', SEC.RCV_LNAME) ALANYATIRIMCISOYADI, " +
		        "DECODE(SEC.RCV_TITLE, null, '', SEC.RCV_TITLE) ALANYATIRIMCIUNVANI, " +
		        "DECODE(SEC.RCV_REG_NO, null, '', '-1', '', SEC.RCV_REG_NO) ALAN_YATIRIMCI_SICIL_NO " +
				"FROM " +
				"SEC_TRANS_ENTRIES SEC, " +
				"ISINS_MICS ISI, " +
				"ISINS ISINS, " +
				"MICS MICS, " +
				"MESSAGES MESSAGES, " +
				"MEMBERS FROM_MEM, " +
				"MEMBERS TO_MEM, " +
				"ACCS_IN_MBRS FROM_AIM, " +
				"ACCS_IN_MBRS TO_AIM, " +
				"SUB_ACCOUNTS FROM_SUB, " +
				"SUB_ACCOUNTS TO_SUB, " +
				"INSTRUCTIONS INS, " +
				"SEC_ADDITIONAL_DEFS SAD, " +
				"MBR_USERS, " +
				"INST_CODES INSTC, " +
				"SEC_CLASSES SC , " +
				"SEC_TYPES ST , " +
				"MSG_ORDER_TAX_INFOS TAX_INFO " +
				"WHERE " +
				"SEC.RECORD_STATUS = 'A' AND " +
				"ISI.RECORD_STATUS = 'A' AND " +
				"SC.RECORD_STATUS = 'A' AND " +
				"ST.RECORD_STATUS = 'A' AND " +
				"ISINS.RECORD_STATUS = 'A' AND " +
				"ISI.RECORD_STATUS = 'A' AND " +
				"MICS.RECORD_STATUS = 'A' AND " +
				"MESSAGES.RECORD_STATUS = 'A' AND " +
				"TO_MEM.RECORD_STATUS = 'A' AND " +
				"FROM_MEM.RECORD_STATUS = 'A' AND " +
				"FROM_AIM.RECORD_STATUS = 'A' AND " +
				"TO_AIM.RECORD_STATUS = 'A' AND " +
				"FROM_SUB.RECORD_STATUS = 'A' AND " +
				"TO_SUB.RECORD_STATUS = 'A' AND " +
				"(INS.RECORD_STATUS (+) = 'A'  ) AND " +
				"SAD.RECORD_STATUS = 'A' AND " +
				"MBR_USERS.RECORD_STATUS = 'A' AND " +
				"( INSTC.RECORD_STATUS (+) = 'A' )AND " +
				"(TAX_INFO.RECORD_STATUS (+)= 'A' ) AND " +
				"TAX_INFO.MSG_SEQ_NO(+)=SEC.MSG_SEQ_NO AND " +
				"SEC.MSG_ID_OID=TAX_INFO.MSG_ID_OID(+) AND " +
				" ISINS.DET_CLASS_CODE = ST.SEC_TYPE_CODE AND " +
				" ST.SEC_CLASS_CODE_OID = SC.OBJID AND " +
				"( SEC.ISIN_MIC_OID=ISI.OBJID ) AND " +
				"( SEC.MSG_ID_OID=MESSAGES.OBJID ) AND " +
				"( SEC.RCV_MBR_ID_OID=TO_MEM.OBJID ) AND " +
				"( SEC.SDR_MBR_ID_OID=FROM_MEM.OBJID ) AND " +
				"( SEC.SDR_INV_SUBACC_NO_OID=FROM_SUB.OBJID ) AND " +
				"( SEC.RCV_INV_SUBACC_NO_OID=TO_SUB.OBJID ) AND " +
				"( ISI.ISIN_OID=ISINS.OBJID ) AND " +
				"( ISI.MIC_OID=MICS.OBJID ) AND " +
				"( SEC.RCV_INV_ACC_ID_OID=TO_AIM.CSD_ACC_ID_OID) and " +
				"( SEC.SDR_INV_ACC_ID_OID=FROM_AIM.CSD_ACC_ID_OID) and " +
				"( INS.MSG_ID_OID(+)=SEC.MSG_ID_OID) AND " +
				"( INS.MSG_SEQ_NO(+)=SEC.MSG_SEQ_NO) AND " +
				"( SEC.ADD_DEF_CODE_OID=SAD.OBJID) AND " +
				"( MESSAGES.SDR_USERCODE_OID = MBR_USERS.OBJID) AND ";

		// ?
		if (!bagIn.get("LOGIN_UYE").toString().equals("MKK") && bagIn.get("LOGIN_UYE").toString().equals(bagIn.get("TO_MEM").toString())
				&& !bagIn.get("FROM_MEM").toString().equals(bagIn.get("TO_MEM").toString()))
			sqlStr = sqlStr + "(SEC.OP_STAT <> 'GR') AND ";

		sqlStr = sqlStr +
				"(( SEC.OP_STAT = 'KO' AND INSTC.INST_CODE ='KTBLK' AND INS.INST_STAT !='OK' ) OR " +
				" ( SEC.OP_STAT !='KO' AND INSTC.INST_CODE ='KTBLK') OR " +
				" ( INSTC.OBJID IS NULL) OR	" +
				" ( SEC.OP_STAT ='KO' AND  INSTC.INST_CODE ='KTIPT') OR " +
				" ( SEC.SEC_TRANS_OP_TYPE IN('4') AND SEC.MIX_TYPE !=2 AND INS.INST_STAT !='OK' AND INSTC.INST_CODE ='KTTRN') OR " +
				" ( SEC.SEC_TRANS_OP_TYPE IN('1') AND INS.INST_STAT !='OK' AND INSTC.INST_CODE ='KTTRN')) AND " +
				"(INS.INST_CODE_OID = INSTC.OBJID(+))  ";

		if (!msgId.equals("")) {
			sqlStr += " AND MESSAGES.MESSAGE_ID=? ";
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", msgId);
		}

		if (!senderReference.equals("")) {
			sqlStr += " AND MESSAGES.SENDER_REF=? ";
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", senderReference);
		}

		if (!msgSeqNo.equals("")) {
			sqlStr += " AND SEC.MSG_SEQ_NO=? ";
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", msgSeqNo);
		}

		if (!secTransOpType.equals("")) {
			sqlStr += " AND SEC.SEC_TRANS_OP_TYPE=? ";
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", secTransOpType);
		}

		if (!secOpStat.equals("")) {
			sqlStr += " AND SEC.OP_STAT=? ";
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", secOpStat);
		}

		if (!mbrClass.equals("")) {
			sqlStr += " AND ISINS.DET_CLASS_CODE=? ";
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", mbrClass);
		}

		if (!fromMember.equals("")) {
			sqlStr += " AND FROM_MEM.MBR_ID=? ";
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", fromMember);
		}

		if (!fromAcc.equals("")) {
			sqlStr += " AND FROM_AIM.MBR_ACC_NO=? ";
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", fromAcc);
		}

		if (!fromSub.equals("")) {
			sqlStr += " AND FROM_SUB.SUB_ACC_CODE=? ";
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", fromSub);
		}

		if (!toMem.equals("")) {
			sqlStr += " AND TO_MEM.MBR_ID=? ";
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", toMem);
		}

		if (!toAcc.equals("")) {
			sqlStr += " AND TO_AIM.MBR_ACC_NO=? ";
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", toAcc);
		}

		if (!toSub.equals("")) {
			sqlStr += " AND TO_SUB.SUB_ACC_CODE=? ";
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", toSub);
		}

		if (!isin1.equals("")) {
			sqlStr += " AND ISINS.ISIN>=? ";
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", isin1);
		}

		if (!isin2.equals("")) {
			sqlStr += " AND ISINS.ISIN<=? ";
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", isin2);
		}

		if (!mic.equals("")) {
			sqlStr += " AND MICS.MIC=? ";
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", mic);
		}

		if (!defCode.equals("")) {
			sqlStr += " AND SAD.ADD_DEF_CODE>=? ";
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", defCode);
		}

		if (!defCode2.equals("")) {
			sqlStr += " AND SAD.ADD_DEF_CODE<=? ";
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", defCode2);
		}

		if (!amount1.equals("")) {
			sqlStr += " AND SEC.TRANS_AMOUNT>=? ";
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", amount1);
		}

		if (!amount2.equals("")) {
			sqlStr += " AND SEC.TRANS_AMOUNT<=? ";
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", amount2);
		}

		if (!valordate1.equals("")) {
			sqlStr += " AND SEC.VALOR_DATE>=TO_DATE(?,'yyyymmdd') ";
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", valordate1);
		}

		if (!valordate2.equals("")) {
			sqlStr += " AND SEC.VALOR_DATE<=TO_DATE(?,'yyyymmdd') ";
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", valordate2);
		}

		if (!mbrUserCode.equals("")) {
			sqlStr += " AND MBR_USERS.MBR_USERCODE=? ";
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", mbrUserCode);
		}

		if (!orderType.equals("")) {
			sqlStr += " AND SEC.ORDER_TYPE=? ";
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", orderType);
		}
		if (!exceptSender.equals("")) {
			sqlStr += " AND FROM_MEM.MBR_ID NOT LIKE NVL(?,' ') ";
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", exceptSender);
		}

		if (!exceptReceiver.equals("")) {
			sqlStr += " AND TO_MEM.MBR_ID NOT LIKE NVL(?,' ') ";
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", exceptReceiver);
		}

		if (!kiymetSinifi.equals("")) {
			sqlStr += " AND SC.SEC_CLASS_CODE =? ";
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", kiymetSinifi);
		}

		sqlStr = sqlStr + "ORDER BY " +
				"SEC.VALOR_DATE DESC," +
				"MESSAGES.MESSAGE_ID DESC, " +
				"SEC.MSG_SEQ_NO DESC ";

		spOut.put("SQL_STR", sqlStr);
		return spOut;

	}

}