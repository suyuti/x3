/*
 * Created on 07.Haz.2004
 *
 * To change the template for this generated file go to
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.invblockage.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;

/**
 * Java class to produce the report SQL for RP013 report.
 * 
 * @author osari
 * 
 */
public class RP235 extends AbstractReport {
	public SP generateSQLString(CSBag bagIn) throws CSException, KSPException {

		StringBuilder sqlStr = new StringBuilder();
		SP spOut = new SP();

		sqlStr.append("SELECT msg.MESSAGE_ID BLOKAJ_REF, upper(mc.channel_name) BLOKAJ_KANALI, ");
		sqlStr.append(
				"DECODE(ab.BLOCKAGE_CLASS,1,'Tüm Üye-Tüm Hesap-Tüm Kıymet',2,'Tüm Üye-Tüm Hesap-Tek Kıymet',3,'Tek Üye-Tüm Hesap-Tüm Kıymet', ");
		sqlStr.append("4,'Tek Üye-Tüm Hesap-Tek Kıymet',5,'Tek Üye-Tek Hesap-Tek Kıymet') BLOKAJ_TURU, ");
		sqlStr.append("m.MBR_ID KURUM, aim.MBR_ACC_NO HESAP , i.ISIN KIYMET, sad.ADD_DEF_CODE EK_TANIM, ");
		sqlStr.append(
				"ab.AMOUNT ADET, TO_CHAR(ab.BLK_START_DATE,'DD/MM/YYYY') BASLANGIC_TARIHI, TO_CHAR(ab.BLK_END_DATE,'DD/MM/YYYY') BITIS_TARIHI ");
		sqlStr.append("FROM AUTO_BLOCKAGES ab, INVESTORS inv, MEMBERS m, ACCS_IN_MBRS aim, ");
		sqlStr.append("ISINS i, ISINS_MICS im, SEC_ADDITIONAL_DEFS sad, MESSAGES msg, MESSAGE_CHANNELS mc ");
		sqlStr.append("WHERE ab.RECORD_STATUS='A' ");
		sqlStr.append("AND inv.RECORD_STATUS='A'  ");
		sqlStr.append("AND m.RECORD_STATUS(+)='A' ");
		sqlStr.append("AND aim.RECORD_STATUS(+)='A' ");
		sqlStr.append("AND i.RECORD_STATUS(+)='A' ");
		sqlStr.append("AND im.RECORD_STATUS(+)='A' ");
		sqlStr.append("AND msg.RECORD_STATUS='A' ");
		sqlStr.append("AND sad.RECORD_STATUS(+)='A' ");
		sqlStr.append("AND ab.REGISTRY_NO_OID=inv.OBJID ");
		sqlStr.append("AND m.OBJID(+)=ab.MBR_ID_OID ");
		sqlStr.append("AND aim.MBR_ID_OID(+)=ab.MBR_ID_OID ");
		sqlStr.append("AND aim.CSD_ACC_ID_OID(+)=ab.CSD_ACC_ID_OID ");
		sqlStr.append("AND i.OBJID(+)=im.ISIN_OID ");
		sqlStr.append("AND im.OBJID(+)=ab.ISIN_MIC_OID ");
		sqlStr.append("AND sad.OBJID(+)=ab.ADD_DEF_CODE_OID ");
		sqlStr.append("AND ab.MSG_ID_OID=msg.OBJID ");
		sqlStr.append("AND mc.channel_id=msg.msg_channel ");
		sqlStr.append("AND ab.BLOCKAGE_TYPE='P' ");
		sqlStr.append("AND ab.OP_STAT = 'Y' ");
		sqlStr.append("AND inv.REGISTRY_NO = ? ");

		spOut.put("PARAMS", 0, "-1", bagIn.get("SICIL_NO").toString());

		spOut.put("SQL_STR", sqlStr.toString());
		return spOut;
	}

}
