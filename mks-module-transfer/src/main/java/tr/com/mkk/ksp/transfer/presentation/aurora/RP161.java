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
public class RP161 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws Exception {

		SP spOut = new SP();

		String strSql = "SELECT /* RP161 KUG Islemleri Emir Sorgulama Raporu */" +
				" MESSAGES.MESSAGE_ID MESAJ_NO, " +
				" SEC.MSG_SEQ_NO EMIR_NO, " +
				" DECODE(SEC.SEC_TRANS_OP_TYPE,1,'DOG',2,'KUO',3,'KUG',4,'KARMA','TANIMSIZ') TRANSFER_TIPI, " +
				" SEC.OP_STAT DURUM, " +
				" TO_CHAR(SEC.VALOR_DATE,'DD/MM/YYYY') VALOR_TARIHI, " +
				" TO_CHAR(SEC.LATEST_DATE,'DD/MM/YYYY') GECERLILIK_TARIHI, " +
				" (substr(SEC.EARLIEST_TIME,1,2)||':'||substr(SEC.EARLIEST_TIME,3,2)||':'||substr(SEC.EARLIEST_TIME,5,2)) EN_ERKEN, " +
				" (substr(SEC.LATEST_TIME,1,2)||':'||substr(SEC.LATEST_TIME,3,2)||':'||substr(SEC.LATEST_TIME,5,2)) EN_GEC, " +
				" FROM_MEM.MBR_ID	GONDEREN_UYE, " +
				" FROM_AIM.MBR_ACC_NO GONDEREN_HESAP,  " +
				" FROM_SUB.SUB_ACC_CODE GONDEREN_ALTHESAP, " +
				" TO_MEM.MBR_ID ALAN_UYE, " +
				" TO_AIM.MBR_ACC_NO ALAN_HESAP, " +
				" TO_SUB.SUB_ACC_CODE ALAN_ALTHESAP, " +
				" MICS.MIC MIC, " +
				" ISINS.ISIN ISIN, " +
				" DECODE(SEC.ORDER_TYPE,'C',trim(to_char(SEC.TRANS_AMOUNT,'99999999999999999999999999.999')),DECODE(SEC.OP_STAT,'GR',trim(to_char(SEC.TRANS_AMOUNT,'99999999999999999999999999.999')),'KU',trim(to_char(SEC.TRANS_AMOUNT,'99999999999999999999999999.999')),'IP',trim(to_char(SEC.TRANS_AMOUNT,'99999999999999999999999999.999')),trim(to_char(CE_RCV.TRANS_AMOUNT,'99999999999999999999999999.999')))) ADET, "
				+
				" SEC.MBR_PRIORITY ONCELIK, " +
				" INS.INST_ID TALIMAT_NO, " +
				TransferUtil.getTransferReasonDescForReports("SEC.TRANS_REASON", "TRANSFER_NEDENI") +
				" TO_CHAR(SEC.TRANS_DATE,'DD/MM/YYYY') TRANSFER_TARIHI, " +
				" SAD.ADD_DEF_CODE EKTANIM, " +
				" MBR_USERS.MBR_USERCODE KULLANICI_KODU, " +
				" SEC.TRANS_COMMENTS ACIKLAMA," +
				" DECODE(TAX_INFO.SDR_INVS_TAX_NO,null,'',TAX_INFO.SDR_INVS_TAX_NO) SDR_INVS_TAX_NO, " +
				" DECODE(TAX_INFO.PURCHASING_DATE,null,'',TO_CHAR(TAX_INFO.PURCHASING_DATE,'DD/MM/YYYY')) PURCHASING_DATE, " +
				" DECODE(TAX_INFO.PURCHASING_COST,0,'',trim(to_char(TAX_INFO.PURCHASING_COST,'99999999999999999999999999.99'))) PURCHASING_COST, " +
				" trim(to_char(TAX_INFO.TAX_RATE,'9999.99')) TAX_RATE " +
				"FROM " +
				" SEC_TRANS_ENTRIES SEC, " +
				" ISINS_MICS ISI, " +
				" ISINS ISINS, " +
				" MICS MICS, " +
				" MESSAGES MESSAGES, " +
				" MEMBERS FROM_MEM,  " +
				" MEMBERS TO_MEM,  " +
				" ACCS_IN_MBRS FROM_AIM, " +
				" ACCS_IN_MBRS TO_AIM, " +
				" SUB_ACCOUNTS FROM_SUB, " +
				" SUB_ACCOUNTS TO_SUB, " +
				" INSTRUCTIONS INS, " +
				" SEC_ADDITIONAL_DEFS SAD, " +
				" MBR_USERS, " +
				" CE_RCV_DECLARATON CE_RCV, " +
				" INST_CODES INSTC, " +
				" MSG_ORDER_TAX_INFOS TAX_INFO " +
				" WHERE  " +
				" SEC.RECORD_STATUS = 'A' AND " +
				" ISI.RECORD_STATUS = 'A' AND  " +
				" ISINS.RECORD_STATUS = 'A' AND " +
				" ISI.RECORD_STATUS = 'A' AND " +
				" MICS.RECORD_STATUS = 'A' AND " +
				" MESSAGES.RECORD_STATUS = 'A' AND " +
				" TO_MEM.RECORD_STATUS = 'A' AND " +
				" FROM_MEM.RECORD_STATUS = 'A' AND " +
				" FROM_AIM.RECORD_STATUS = 'A' AND " +
				" (TO_AIM.RECORD_STATUS = 'A' OR TO_AIM.OBJID IS NULL)AND " +
				" FROM_SUB.RECORD_STATUS = 'A' AND " +
				" (TO_SUB.RECORD_STATUS = 'A' OR TO_SUB.OBJID IS NULL)AND  " +
				" (CE_RCV.RECORD_STATUS='A' OR CE_RCV.OBJID IS NULL)AND " +
				" (INS.RECORD_STATUS = 'A' OR INS.OBJID IS NULL ) AND " +
				" SAD.RECORD_STATUS = 'A' AND  " +
				" MBR_USERS.RECORD_STATUS = 'A' AND " +
				" ( INSTC.RECORD_STATUS = 'A' OR INSTC.OBJID IS NULL )AND " +
				" (TAX_INFO.RECORD_STATUS = 'A' OR TAX_INFO.OBJID IS NULL) AND  " +
				" TAX_INFO.MSG_SEQ_NO(+)=SEC.MSG_SEQ_NO AND  " +
				" SEC.MSG_ID_OID=TAX_INFO.MSG_ID_OID(+) AND " +
				" ( SEC.ISIN_MIC_OID=ISI.OBJID ) AND " +
				" ( SEC.MSG_ID_OID=MESSAGES.OBJID ) AND " +
				" ( SEC.RCV_MBR_ID_OID=TO_MEM.OBJID ) AND " +
				" ( SEC.SDR_MBR_ID_OID=FROM_MEM.OBJID ) AND  " +
				" ( SEC.SDR_INV_SUBACC_NO_OID=FROM_SUB.OBJID ) AND " +
				" CE_RCV.SUB_ACC_CODE_OID = TO_SUB.OBJID(+) AND " +
				" ( ISI.ISIN_OID=ISINS.OBJID ) AND " +
				" ( ISI.MIC_OID=MICS.OBJID ) AND " +
				" CE_RCV.CSD_ACC_ID_OID = TO_AIM.CSD_ACC_ID_OID(+) AND " +
				" CE_RCV.SEC_TRANS_ENTRY_OID(+) = SEC.OBJID AND " +
				" ( SEC.SDR_INV_ACC_ID_OID=FROM_AIM.CSD_ACC_ID_OID) AND " +
				" ( INS.MSG_ID_OID(+)=SEC.MSG_ID_OID) AND " +
				" ( INS.MSG_SEQ_NO(+)=SEC.MSG_SEQ_NO) AND " +
				" ( SEC.ADD_DEF_CODE_OID=SAD.OBJID) AND " +
				" ( MESSAGES.SDR_USERCODE_OID = MBR_USERS.OBJID) AND " +
				" ( SEC.SEC_TRANS_OP_TYPE = 3) AND " +
				" ( INSTC.INST_CODE !='KTBLK' OR SEC.OP_STAT!='RO' ) AND " +
				"( ( SEC.OP_STAT ='KO' AND INS.INST_STAT !='OK' AND INSTC.INST_CODE ='KTBLK') OR " +
				" ( SEC.OP_STAT !='KO' AND  INSTC.INST_CODE ='KTBLK') OR " +
				" ( INSTC.OBJID IS NULL) ) AND " +
				" ( INS.INST_CODE_OID = INSTC.OBJID(+)) AND " +
				" MESSAGES.MESSAGE_ID LIKE NVL(?,'%') AND " +
				" NVL(MESSAGES.SENDER_REF,' ') LIKE NVL(?,'%') AND " +
				" SEC.MSG_SEQ_NO LIKE NVL(?,'%') AND " +
				" SEC.SEC_TRANS_OP_TYPE LIKE NVL(?,'%') AND " +
				" SEC.OP_STAT LIKE NVL(?,'%') AND " +
				" ISINS.DET_CLASS_CODE LIKE NVL(?,'%') AND " +
				" FROM_MEM.MBR_ID LIKE NVL(?,'%') AND  " +
				" FROM_AIM.MBR_ACC_NO LIKE NVL(?,'%') AND  " +
				" FROM_SUB.SUB_ACC_CODE LIKE NVL(?,'%') AND  " +
				" TO_MEM.MBR_ID LIKE NVL(?,'%') AND " +
				" ( TO_AIM.MBR_ACC_NO LIKE NVL(?,'%') OR TO_AIM.OBJID IS NULL) AND " +
				" ( TO_SUB.SUB_ACC_CODE LIKE NVL(?,'%') OR TO_SUB.OBJID IS NULL)AND " +
				"  ISINS.ISIN BETWEEN NVL(?,' ') AND NVL(?,'ZZZZZZZZZZZZZZZZZZZZZ') AND " +
				" MICS.MIC LIKE NVL(?,'%') AND " +
				" SAD.ADD_DEF_CODE BETWEEN NVL(?,' ') AND NVL(?,'ZZZZZZZZZZZZZZZZZZZZZ') AND " +
				" SEC.TRANS_AMOUNT BETWEEN NVL(?,0) AND NVL(?,999999999999999999999999999) AND " +
				" SEC.VALOR_DATE BETWEEN TO_DATE(NVL(?,'00010101'),'YYYYMMDD') AND TO_DATE(NVL(?,'99991231'),'YYYYMMDD') AND " +
				" MBR_USERS.MBR_USERCODE LIKE NVL(?,'%') ";

		strSql += " 	ORDER BY " +
				" SEC.VALOR_DATE DESC, " +
				"MESSAGES.MESSAGE_ID DESC, " +
				"SEC.MSG_SEQ_NO DESC";

		spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("MESSAGE_ID").toString());
		spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("SENDER_REFERENCE").toString());
		spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("MSG_SEQ_NO").toString());
		spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("SEC_TRANS_OP_TYPE").toString());
		spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("SEC_OP_STAT").toString());
		spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("MBR_CLASS").toString());
		spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("FROM_MEM").toString());
		spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("FROM_ACC").toString());
		spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("FROM_SUB").toString());
		spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("TO_MEM").toString());
		spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("TO_ACC").toString());
		spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("TO_SUB").toString());
		spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("ISIN1").toString());
		spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("ISIN2").toString());
		spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("MIC1").toString());
		spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("ADD_DEF_CODE1").toString());
		spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("ADD_DEF_CODE2").toString());
		spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("AMOUNT1").toString());
		spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("AMOUNT2").toString());
		spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("DATE1").toString());
		spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("DATE1").toString());
		spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("KULLANICI_KODU").toString());

		spOut.put("SQL_STR", strSql);
		return spOut;

	}

}
