package tr.com.mkk.ksp.transfer.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.transfer.internal.TransferUtil;

public class RP156All extends AbstractReport {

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
		String isin = bagIn.get("ISIN").toString();
		String isin2 = bagIn.get("ISIN2").toString();
		String defCode = bagIn.get("DEF_CODE").toString();
		String defCode2 = bagIn.get("DEF_CODE2").toString();
		String adet = bagIn.get("ADET").toString();
		String adet2 = bagIn.get("ADET2").toString();
		String instId = bagIn.get("INST_ID").toString();

		StringBuilder strSql = new StringBuilder();

		strSql.append(" SELECT /* RP156All Gerceklesen Tum Transferler Csv Raporu */ ");
		strSql.append(" MESAJ_ID, ");
		strSql.append(" EMIR_SIRA_NO, ");
		strSql.append(" VALOR_TARIHI, ");
		strSql.append(" GECERLILIK_TARIHI, ");
		strSql.append(" (substr(ILK_SAAT,1,2)||':'||substr(ILK_SAAT,3,2)||':'||substr(ILK_SAAT,5,2)) ILK_SAAT, ");
		strSql.append(" (substr(SON_SAAT,1,2)||':'||substr(SON_SAAT,3,2)||':'||substr(SON_SAAT,5,2)) SON_SAAT, ");
		strSql.append(" BLOKE_DURUMU, ");
		strSql.append(" PARCALI_BLOKAJ, ");
		strSql.append(" PARCALI_TRANSFER, ");
		strSql.append(" ONCELIK, ");
		strSql.append(" DEVIR_NEDENI, ");
		strSql.append(" TRANSFER_TIPI, ");
		strSql.append(" GONDEREN_UYE, ");
		strSql.append(" GONDEREN_UYE_UNVANI, ");
		strSql.append(" GONDEREN_UYE_ACIKLAMA, ");
		strSql.append(" GONDEREN_YATIRIMCI_HESAP_NO, ");
		strSql.append(" GONDEREN_YATIRIMCI_ALT_HESAP, ");
		strSql.append(" GONDEREN_YATIRIMCI_REFERANS, ");
		strSql.append(" GONDEREN_YATIRIMCI_ACIKLAMA, ");
		strSql.append(" ALAN_UYE, ");
		strSql.append(" ALAN_UYE_UNVANI, ");
		strSql.append(" ALAN_UYE_ACIKLAMA, ");
		strSql.append(" ALAN_YATIRIMCI_HESAP_NO, ");
		strSql.append(" ALAN_YATIRIMCI_ALT_HESAP_NO, ");
		strSql.append(" ALAN_YATIRIMCI_AD, ");
		strSql.append(" ALAN_YATIRIMCI_SOYAD, ");
		strSql.append(" ALAN_YATIRIMCI_UNVANI, ");
		strSql.append(" ALAN_YATIRIMCI_MKK_SICIL_NO, ");
		strSql.append(" ALAN_YATIRIMCI_REFERANS, ");
		strSql.append(" MIC, ");
		strSql.append(" ISIN, ");
		strSql.append(" EK_TANIM, ");
		strSql.append(" VIRMANLANACAK_ADET, ");
		strSql.append(" EMIR_DURUMU, ");
		strSql.append(" TALIMAT_ID, ");
		strSql.append(" ISLEM_TARIHI, ");
		strSql.append(" (substr(ISLEM_ZAMANI,1,2)||':'||substr(ISLEM_ZAMANI,3,2)||':'||substr(ISLEM_ZAMANI,5,2)) ISLEM_ZAMANI, ");
		strSql.append(" trim(to_char(ISLEM_ADETI,'99999999999999999999999999.999')) ISLEM_ADETI, ");
		strSql.append(" ISLEM_TIPI, ");
		strSql.append(" SDR_INVS_TAX_NO, ");
		strSql.append(" PURCHASING_DATE, ");
		strSql.append(" PURCHASING_COST, ");
		strSql.append(" TAX_RATE ");
		strSql.append(" FROM( ");
		strSql.append("     (SELECT ");
		strSql.append(" M.MESSAGE_ID MESAJ_ID, ");
		strSql.append(" SEC.MSG_SEQ_NO EMIR_SIRA_NO, ");
		strSql.append(" TO_CHAR(SEC.VALOR_DATE,'DD/MM/YYYY') VALOR_TARIHI, ");
		strSql.append(" TO_CHAR(SEC.LATEST_DATE,'DD/MM/YYYY') GECERLILIK_TARIHI, ");
		strSql.append(" SEC.EARLIEST_TIME ILK_SAAT, ");
		strSql.append(" SEC.LATEST_TIME SON_SAAT, ");
		strSql.append(" SEC.BLOCKAGE_CODE BLOKE_DURUMU, ");
		strSql.append(" SEC.PARCALI_BLOKAJ PARCALI_BLOKAJ, ");
		strSql.append(" SEC.PARCALI_TRANS PARCALI_TRANSFER, ");
		strSql.append(" SEC.MBR_PRIORITY ONCELIK, ");
		strSql.append(TransferUtil.getTransferReasonDescForReports("SEC.TRANS_REASON", "DEVIR_NEDENI"));
		strSql.append(" DECODE(SEC.SEC_TRANS_OP_TYPE,1,'DOGRUDAN',2,'KARSI UYE ONAYLI',3,'KARSI UYE GIRISLI',4,'KARMA','TANIMSIZ') TRANSFER_TIPI, ");
		strSql.append(" FROM_MEM.MBR_ID GONDEREN_UYE, ");
		strSql.append(" FROM_MEM.TITLE GONDEREN_UYE_UNVANI, ");
		strSql.append(" SEC.SDR_MBR_TEXT GONDEREN_UYE_ACIKLAMA, ");
		strSql.append(" FROM_ACC.MBR_ACC_NO GONDEREN_YATIRIMCI_HESAP_NO, ");
		strSql.append(" FROM_SUB.SUB_ACC_CODE GONDEREN_YATIRIMCI_ALT_HESAP, ");
		strSql.append(" SEC.SDR_REF GONDEREN_YATIRIMCI_REFERANS, ");
		strSql.append(" SEC.SDR_INV_TEXT GONDEREN_YATIRIMCI_ACIKLAMA, ");
		strSql.append(" TO_MEM.MBR_ID ALAN_UYE, ");
		strSql.append(" TO_MEM.TITLE ALAN_UYE_UNVANI, ");
		strSql.append(" SEC.TRANS_COMMENTS ALAN_UYE_ACIKLAMA, ");
		strSql.append(" TO_ACC.MBR_ACC_NO ALAN_YATIRIMCI_HESAP_NO, ");
		strSql.append(" TO_SUB.SUB_ACC_CODE ALAN_YATIRIMCI_ALT_HESAP_NO, ");
		strSql.append(" SEC.RCV_FNAME ALAN_YATIRIMCI_AD, ");
		strSql.append(" SEC.RCV_LNAME ALAN_YATIRIMCI_SOYAD, ");
		strSql.append(" SEC.RCV_TITLE ALAN_YATIRIMCI_UNVANI, ");
		strSql.append(" DECODE(SEC.RCV_REG_NO,-1,'',SEC.RCV_REG_NO) ALAN_YATIRIMCI_MKK_SICIL_NO, ");
		strSql.append(" SEC.RCV_REF ALAN_YATIRIMCI_REFERANS, ");
		strSql.append(" MICS.MIC MIC, ");
		strSql.append(" ISINS.ISIN ISIN, ");
		strSql.append(" SEC_ADD.ADD_DEF_CODE EK_TANIM, ");
		strSql.append(" SEC.TRANS_AMOUNT VIRMANLANACAK_ADET, ");
		strSql.append(" SEC.OP_STAT EMIR_DURUMU, ");
		strSql.append(" INS.INST_ID TALIMAT_ID, ");
		strSql.append(" TO_CHAR(TNS.TRANSACTION_DATE,'DD/MM/YYYY') ISLEM_TARIHI, ");
		strSql.append(" TNS.TRANSACTION_TIME ISLEM_ZAMANI, ");
		strSql.append(" TNS.AMOUNT ISLEM_ADETI, ");
		strSql.append(" DECODE(SEC.ORDER_TYPE,'C','iptal','N','Normal') ISLEM_TIPI, ");
		strSql.append(" DECODE(TAX_INFO.SDR_INVS_TAX_NO,null,'',TAX_INFO.SDR_INVS_TAX_NO) SDR_INVS_TAX_NO, ");
		strSql.append(" DECODE(TAX_INFO.PURCHASING_DATE,null,'',TO_CHAR(TAX_INFO.PURCHASING_DATE,'DD/MM/YYYY')) PURCHASING_DATE, ");
		strSql.append(
				" DECODE(TAX_INFO.PURCHASING_COST,0,'',trim(to_char(TAX_INFO.PURCHASING_COST,'99999999999999999999999999.99'))) PURCHASING_COST, ");
		strSql.append(" trim(to_char(TAX_INFO.TAX_RATE,'9999.99')) TAX_RATE ");
		strSql.append("     FROM ");
		strSql.append(" SEC_TRANS_ENTRIES SEC, ");
		strSql.append(" ISINS_MICS ISI, ");
		strSql.append(" ISINS ISINS, ");
		strSql.append(" MICS MICS, ");
		strSql.append(" ERROR_CODES ERR, ");
		strSql.append(" MEMBERS FROM_MEM, ");
		strSql.append(" MEMBERS TO_MEM, ");
		strSql.append(" ACCS_IN_MBRS FROM_ACC, ");
		strSql.append(" ACCS_IN_MBRS TO_ACC, ");
		strSql.append(" SUB_ACCOUNTS FROM_SUB, ");
		strSql.append(" SUB_ACCOUNTS TO_SUB, ");
		strSql.append(" SEC_ADDITIONAL_DEFS SEC_ADD, ");
		strSql.append(" INSTRUCTIONS INS, ");
		strSql.append(" TRANSACTIONS TNS, ");
		strSql.append(" INST_CODES INSTCODE, ");
		strSql.append(" MSG_ORDER_TAX_INFOS TAX_INFO, ");
		strSql.append(" MESSAGES M ");
		strSql.append(" WHERE ");
		strSql.append(" SEC.RECORD_STATUS = 'A' AND ");
		strSql.append(" ISI.RECORD_STATUS = 'A' AND ");
		strSql.append(" ISINS.RECORD_STATUS = 'A' AND ");
		strSql.append(" MICS.RECORD_STATUS = 'A' AND ");
		strSql.append(" ERR.RECORD_STATUS = 'A' AND ");
		strSql.append(" FROM_MEM.RECORD_STATUS = 'A' AND ");
		strSql.append(" TO_MEM.RECORD_STATUS = 'A' AND ");
		strSql.append(" FROM_ACC.RECORD_STATUS = 'A' AND ");
		strSql.append(" TO_ACC.RECORD_STATUS = 'A' AND ");
		strSql.append(" FROM_SUB.RECORD_STATUS = 'A' AND ");
		strSql.append(" TO_SUB.RECORD_STATUS = 'A' AND ");
		strSql.append(" SEC_ADD.RECORD_STATUS = 'A' AND ");
		strSql.append(" INS.RECORD_STATUS = 'A' AND ");
		strSql.append(" TNS.RECORD_STATUS = 'A' AND ");
		strSql.append(" INSTCODE.RECORD_STATUS = 'A' AND ");
		strSql.append(" (TAX_INFO.RECORD_STATUS = 'A' OR TAX_INFO.OBJID IS NULL) AND ");
		strSql.append(" M.RECORD_STATUS = 'A' AND ");
		strSql.append(" TAX_INFO.MSG_SEQ_NO(+)=SEC.MSG_SEQ_NO AND ");
		strSql.append(" SEC.MSG_ID_OID=TAX_INFO.MSG_ID_OID(+) AND ");
		strSql.append(" (TNS.INST_OID=INS.OBJID) AND ");
		strSql.append(" (INS.INST_CODE_OID=INSTCODE.OBJID) AND ");
		strSql.append(" (INSTCODE.INST_CODE!='KTBLK') AND ");
		strSql.append(" ((SEC.OP_STAT='KO')OR (SEC.OP_STAT='RO') ) AND ");
		strSql.append(" ( SEC.ISIN_MIC_OID=ISI.OBJID ) AND ");
		strSql.append(" ( SEC.ERROR_CODE_OID=ERR.OBJID ) AND ");
		strSql.append(" ( SEC.RCV_MBR_ID_OID=TO_MEM.OBJID ) AND ");
		strSql.append(" ( SEC.SDR_MBR_ID_OID=FROM_MEM.OBJID ) AND ");
		strSql.append(" ( SEC.SDR_INV_SUBACC_NO_OID=FROM_SUB.OBJID ) AND ");
		strSql.append(" ( SEC.RCV_INV_SUBACC_NO_OID=TO_SUB.OBJID (+) ) AND ");
		strSql.append(" ( ISI.ISIN_OID=ISINS.OBJID ) AND ");
		strSql.append(" ( ISI.MIC_OID=MICS.OBJID ) AND ");
		strSql.append(" ( SEC.RCV_INV_ACC_ID_OID =TO_ACC.CSD_ACC_ID_OID (+)) AND ");
		strSql.append(" ( SEC.SDR_INV_ACC_ID_OID=FROM_ACC.CSD_ACC_ID_OID) AND ");
		strSql.append(" ( SEC.ADD_DEF_CODE_OID=SEC_ADD.OBJID) AND ");
		strSql.append(" ( SEC.MSG_ID_OID=INS.MSG_ID_OID) AND ");
		strSql.append(" ( SEC.MSG_ID_OID=M.OBJID) AND ");
		strSql.append(" ( SEC.MSG_SEQ_NO=INS.MSG_SEQ_NO) ");

		if ((!valorDate.equals("")) && (!valorDate2.equals(""))) {
			strSql.append(" AND SEC.VALOR_DATE BETWEEN TO_DATE(NVL(?,'00010101'),'YYYYMMDD') AND TO_DATE(NVL(?,'99991231'),'YYYYMMDD') ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", valorDate);
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", valorDate2);
		}

		if (!transferReason.equals("")) {
			strSql.append(" AND SEC.TRANS_REASON like ?  ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", transferReason);
		}

		if (!transferOpType.equals("")) {
			strSql.append(" AND SEC.SEC_TRANS_OP_TYPE like ?  ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", transferOpType);
		}

		if (!fromMember.equals("")) {
			strSql.append(" AND FROM_MEM.MBR_ID like ?  ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", fromMember);
		}

		if (!fromAcc.equals("")) {
			strSql.append(" AND FROM_ACC.MBR_ACC_NO like ?  ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", fromAcc);
		}

		if (!fromSub.equals("")) {
			strSql.append(" AND FROM_SUB.SUB_ACC_CODE like ?  ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", fromSub);
		}

		if (!mic.equals("")) {
			strSql.append(" AND MICS.MIC like ?  ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", mic);
		}

		if ((!isin.equals("")) && (!isin2.equals(""))) {
			strSql.append(" AND ISINS.ISIN BETWEEN NVL(?,' ') AND NVL(?,'ZZZZZZZZZZZZZZZZZZZZZ')  ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", isin);
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", isin2);
		}

		if ((!defCode.equals("")) && (!defCode2.equals(""))) {
			strSql.append(" AND SEC_ADD.ADD_DEF_CODE BETWEEN NVL(?,' ') AND NVL(?,'ZZZZZZZZZZZZZZZZZZZZZ') ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", defCode);
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", defCode2);
		}

		if ((!adet.equals("")) && (!adet2.equals(""))) {
			strSql.append(" AND SEC.TRANS_AMOUNT BETWEEN NVL(?,0) AND NVL(?,999999999999999999999) ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", adet);
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", adet2);
		}

		if (!instId.equals("")) {
			strSql.append(" AND INS.INST_ID like ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", instId);
		}

		strSql.append(" ) UNION ");
		strSql.append("     (SELECT ");
		strSql.append(" M.MESSAGE_ID MESAJ_ID, ");
		strSql.append(" SEC.MSG_SEQ_NO EMIR_SIRA_NO, ");
		strSql.append(" TO_CHAR(SEC.VALOR_DATE,'DD/MM/YYYY') VALOR_TARIHI, ");
		strSql.append(" TO_CHAR(SEC.LATEST_DATE,'DD/MM/YYYY') GECERLILIK_TARIHI, ");
		strSql.append(" SEC.EARLIEST_TIME ILK_SAAT, ");
		strSql.append(" SEC.LATEST_TIME SON_SAAT, ");
		strSql.append(" SEC.BLOCKAGE_CODE BLOKE_DURUMU, ");
		strSql.append(" SEC.PARCALI_BLOKAJ PARCALI_BLOKAJ, ");
		strSql.append(" SEC.PARCALI_TRANS PARCALI_TRANSFER, ");
		strSql.append(" SEC.MBR_PRIORITY ONCELIK, ");
		strSql.append(TransferUtil.getTransferReasonDescForReports("SEC.TRANS_REASON", "DEVIR_NEDENI"));
		strSql.append(" DECODE(SEC.SEC_TRANS_OP_TYPE,1,'DOGRUDAN',2,'KARSI UYE ONAYLI',3,'KARSI UYE GIRISLI',4,'KARMA','TANIMSIZ') TRANSFER_TIPI, ");
		strSql.append(" FROM_MEM.MBR_ID GONDEREN_UYE, ");
		strSql.append(" FROM_MEM.TITLE GONDEREN_UYE_UNVANI, ");
		strSql.append(" SEC.SDR_MBR_TEXT GONDEREN_UYE_ACIKLAMA, ");
		strSql.append(" FROM_ACC.MBR_ACC_NO GONDEREN_YATIRIMCI_HESAP_NO, ");
		strSql.append(" FROM_SUB.SUB_ACC_CODE GONDEREN_YATIRIMCI_ALT_HESAP, ");
		strSql.append(" SEC.SDR_INV_TEXT GONDEREN_YATIRIMCI_REFERANS, ");
		strSql.append(" SEC.SDR_INV_TEXT GONDEREN_YATIRIMCI_ACIKLAMA, ");
		strSql.append(" TO_MEM.MBR_ID ALAN_UYE, ");
		strSql.append(" TO_MEM.TITLE ALAN_UYE_UNVANI, ");
		strSql.append(" SEC.RCV_REF ALAN_UYE_ACIKLAMA, ");
		strSql.append(" TO_ACC.MBR_ACC_NO ALAN_YATIRIMCI_HESAP_NO, ");
		strSql.append(" TO_SUB.SUB_ACC_CODE ALAN_YATIRIMCI_ALT_HESAP_NO, ");
		strSql.append(" SEC.RCV_FNAME ALAN_YATIRIMCI_AD, ");
		strSql.append(" SEC.RCV_LNAME ALAN_YATIRIMCI_SOYAD, ");
		strSql.append(" SEC.RCV_TITLE ALAN_YATIRIMCI_UNVANI, ");
		strSql.append(" DECODE(SEC.RCV_REG_NO,-1,'',SEC.RCV_REG_NO) ALAN_YATIRIMCI_MKK_SICIL_NO, ");
		strSql.append(" SEC.RCV_REF ALAN_YATIRIMCI_REFERANS, ");
		strSql.append(" MICS.MIC MIC, ");
		strSql.append(" ISINS.ISIN ISIN, ");
		strSql.append(" SEC_ADD.ADD_DEF_CODE EK_TANIM, ");
		strSql.append(" SEC.TRANS_AMOUNT VIRMANLANACAK_ADET, ");
		strSql.append(" SEC.OP_STAT EMIR_DURUMU, ");
		strSql.append(" INS.INST_ID TALIMAT_ID, ");
		strSql.append(" TO_CHAR(TNS.TRANSACTION_DATE,'DD/MM/YYYY')ISLEM_TARIHI, ");
		strSql.append(" TNS.TRANSACTION_TIME ISLEM_ZAMANI, ");
		strSql.append(" TNS.AMOUNT ISLEM_ADETI, ");
		strSql.append(" DECODE(SEC.ORDER_TYPE,'C','iptal','N','Normal') ISLEM_TIPI, ");
		strSql.append(" DECODE(TAX_INFO.SDR_INVS_TAX_NO,null,'',TAX_INFO.SDR_INVS_TAX_NO) SDR_INVS_TAX_NO, ");
		strSql.append(" DECODE(TAX_INFO.PURCHASING_DATE,null,'',TO_CHAR(TAX_INFO.PURCHASING_DATE,'DD/MM/YYYY')) PURCHASING_DATE, ");
		strSql.append(
				" DECODE(TAX_INFO.PURCHASING_COST,0,'',trim(to_char(TAX_INFO.PURCHASING_COST,'99999999999999999999999999.99'))) PURCHASING_COST, ");
		strSql.append(" trim(to_char(TAX_INFO.TAX_RATE,'9999.99')) TAX_RATE ");
		strSql.append("     FROM ");
		strSql.append(" SEC_TRANS_ENTRIES SEC, ");
		strSql.append(" ISINS_MICS ISI, ");
		strSql.append(" ISINS ISINS, ");
		strSql.append(" MICS MICS, ");
		strSql.append(" ERROR_CODES ERR, ");
		strSql.append(" MEMBERS FROM_MEM, ");
		strSql.append(" MEMBERS TO_MEM, ");
		strSql.append(" ACCS_IN_MBRS FROM_ACC, ");
		strSql.append(" ACCS_IN_MBRS TO_ACC, ");
		strSql.append(" SUB_ACCOUNTS FROM_SUB, ");
		strSql.append(" SUB_ACCOUNTS TO_SUB, ");
		strSql.append(" SEC_ADDITIONAL_DEFS SEC_ADD, ");
		strSql.append(" INSTRUCTIONS INS, ");
		strSql.append(" TRANSACTIONS TNS, ");
		strSql.append(" INST_CODES INSTCODE,");
		strSql.append(" MSG_ORDER_TAX_INFOS TAX_INFO, ");
		strSql.append(" MESSAGES M ");
		strSql.append("     WHERE ");
		strSql.append(" SEC.RECORD_STATUS = 'A' AND ");
		strSql.append(" ISI.RECORD_STATUS = 'A' AND ");
		strSql.append(" ISINS.RECORD_STATUS = 'A' AND ");
		strSql.append(" MICS.RECORD_STATUS = 'A' AND ");
		strSql.append(" ERR.RECORD_STATUS = 'A' AND ");
		strSql.append(" FROM_MEM.RECORD_STATUS = 'A' AND ");
		strSql.append(" TO_MEM.RECORD_STATUS = 'A' AND ");
		strSql.append(" FROM_ACC.RECORD_STATUS = 'A' AND ");
		strSql.append(" TO_ACC.RECORD_STATUS = 'A' AND ");
		strSql.append(" FROM_SUB.RECORD_STATUS = 'A' AND ");
		strSql.append(" TO_SUB.RECORD_STATUS = 'A' AND ");
		strSql.append(" SEC_ADD.RECORD_STATUS = 'A' AND ");
		strSql.append(" INS.RECORD_STATUS = 'A' AND ");
		strSql.append(" TNS.RECORD_STATUS = 'A' AND ");
		strSql.append(" INSTCODE.RECORD_STATUS = 'A' AND ");
		strSql.append(" (TAX_INFO.RECORD_STATUS = 'A' OR TAX_INFO.OBJID IS NULL) AND ");
		strSql.append(" M.RECORD_STATUS = 'A' AND ");
		strSql.append(" TAX_INFO.MSG_SEQ_NO(+)=SEC.MSG_SEQ_NO AND ");
		strSql.append(" SEC.MSG_ID_OID=TAX_INFO.MSG_ID_OID(+) AND ");
		strSql.append(" (TNS.INST_OID=INS.OBJID) AND ");
		strSql.append(" (INS.INST_CODE_OID=INSTCODE.OBJID) AND ");
		strSql.append(" (INSTCODE.INST_CODE!='KTBLK') AND ");
		strSql.append(" (SEC.OP_STAT='KO') AND ");
		strSql.append(" ( SEC.ISIN_MIC_OID=ISI.OBJID ) AND ");
		strSql.append(" ( SEC.ERROR_CODE_OID=ERR.OBJID ) AND ");
		strSql.append(" ( SEC.RCV_MBR_ID_OID=TO_MEM.OBJID ) AND ");
		strSql.append(" ( SEC.SDR_MBR_ID_OID=FROM_MEM.OBJID ) AND ");
		strSql.append(" ( SEC.SDR_INV_SUBACC_NO_OID=FROM_SUB.OBJID ) AND ");
		strSql.append(" ( SEC.RCV_INV_SUBACC_NO_OID=TO_SUB.OBJID (+) ) AND ");
		strSql.append(" ( ISI.ISIN_OID=ISINS.OBJID ) AND ");
		strSql.append(" ( ISI.MIC_OID=MICS.OBJID ) AND ");
		strSql.append(" ( SEC.RCV_INV_ACC_ID_OID =TO_ACC.CSD_ACC_ID_OID (+)) AND ");
		strSql.append(" ( SEC.SDR_INV_ACC_ID_OID=FROM_ACC.CSD_ACC_ID_OID) AND ");
		strSql.append(" ( SEC.ADD_DEF_CODE_OID=SEC_ADD.OBJID) AND ");
		strSql.append(" ( SEC.MSG_ID_OID=INS.MSG_ID_OID) AND ");
		strSql.append(" ( SEC.MSG_ID_OID=M.OBJID) AND ");
		strSql.append(" ( SEC.MSG_SEQ_NO=INS.MSG_SEQ_NO)  ");

		if ((!valorDate.equals("")) && (!valorDate2.equals(""))) {
			strSql.append(" AND SEC.VALOR_DATE BETWEEN TO_DATE(NVL(?,'00010101'),'YYYYMMDD') AND TO_DATE(NVL(?,'99991231'),'YYYYMMDD') ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", valorDate);
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", valorDate2);
		}

		if (!transferReason.equals("")) {
			strSql.append(" AND SEC.TRANS_REASON like ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", transferReason);
		}

		if (!transferOpType.equals("")) {
			strSql.append(" AND SEC.SEC_TRANS_OP_TYPE like ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", transferOpType);
		}

		if (!toMem.equals("")) {
			strSql.append(" AND TO_MEM.MBR_ID like ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", toMem);
		}

		if (!toAcc.equals("")) {
			strSql.append(" AND TO_ACC.MBR_ACC_NO like ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", toAcc);
		}

		if (!toSub.equals("")) {
			strSql.append(" AND TO_SUB.SUB_ACC_CODE like ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", toSub);
		}

		if (!mic.equals("")) {
			strSql.append(" AND MICS.MIC like ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", mic);
		}

		if ((!isin.equals("")) && (!isin2.equals(""))) {
			strSql.append(" AND ISINS.ISIN BETWEEN NVL(?,' ') AND NVL(?,'ZZZZZZZZZZZZZZZZZZZZZ') ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", isin);
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", isin2);
		}

		if ((!defCode.equals("")) && (!defCode2.equals(""))) {
			strSql.append(" AND SEC_ADD.ADD_DEF_CODE BETWEEN NVL(?,' ') AND NVL(?,'ZZZZZZZZZZZZZZZZZZZZZ') ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", defCode);
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", defCode2);
		}

		if ((!adet.equals("")) && (!adet2.equals(""))) {
			strSql.append(" AND SEC.TRANS_AMOUNT BETWEEN NVL(?,0) AND NVL(?,999999999999999999999) ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", adet);
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", adet2);
		}

		if (!instId.equals("")) {
			strSql.append(" AND INS.INST_ID like ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", instId);
		}

		strSql.append(" ))  ORDER BY ");
		strSql.append(" MESAJ_ID ASC , ");
		strSql.append(" EMIR_SIRA_NO ASC ");

		spOut.put("SQL_STR", strSql.toString());
		return spOut;
	}

}
