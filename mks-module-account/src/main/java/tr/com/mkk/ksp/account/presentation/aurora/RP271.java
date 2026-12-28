
package tr.com.mkk.ksp.account.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.common.base.SP;

public class RP271 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws CSException {

		SP spOut = new SP();

		String mbrId = bagIn.get("MBR_ID").toString();
		String date = bagIn.get("DATE").toString();
		String msgId = bagIn.get("MESSAGE_ID").toString();

		StringBuilder strSql = new StringBuilder();
		strSql.append(" /* RP271 - Kapalı Üye Hesap Kontrol Raporu */ ");
		strSql.append(" SELECT to_char(cnt.PROCESS_DATE,'DD/MM/YYYY') PROCESS_DATE, ");
		strSql.append(" msg.MESSAGE_ID, ");
		strSql.append(" cnt.SDR_MBR_ID, ");
		strSql.append(" cnt.SDR_MBR_ACC_NO, ");
		strSql.append(" DECODE(cnt.SDR_MBR_ACC_OP_STAT,'A','Açık','P','Kapalı' ) SDR_MBR_ACC_OP_STAT , ");
		strSql.append(
				" DECODE(cnt.SDR_MBR_ACC_BANNED_STAT,'M','Geçici İşlem Yapamaz','N','Normal İşlem Yapabilir','I','İflas','T','Tasfiye','K','Kimliksiz','Y','Yasaklı','S','SPK İşlem Yasaklı') SDR_MBR_ACC_BANNED_STAT , ");
		strSql.append(" DECODE(cnt.SDR_JOINT_ACC,'I','Tekil','J','Müşterek') SDR_JOINT_ACC, ");
		strSql.append(" cnt.SDR_REGISTRY_NO, ");
		strSql.append(" cnt.RCV_MBR_ID, ");
		strSql.append(" cnt.RCV_MBR_ACC_NO, ");
		strSql.append(" DECODE(cnt.RCV_MBR_ACC_OP_STAT,'A','Açık','P','Kapalı' ) RCV_MBR_ACC_OP_STAT , ");
		strSql.append(
				" DECODE(cnt.RCV_MBR_ACC_BANNED_STAT,'M','Geçici İşlem Yapamaz','N','Normal İşlem Yapabilir','I','İflas','T','Tasfiye','K','Kimliksiz','Y','Yasaklı','S','SPK İşlem Yasaklı') RCV_MBR_ACC_BANNED_STAT , ");
		strSql.append(" DECODE(cnt.RCV_JOINT_ACC,'I','Tekil','J','Müşterek') RCV_JOINT_ACC, ");
		strSql.append(" DECODE(sdrInv.first_name, '', sdrInv.title, sdrInv.first_name || ' ' || sdrInv.last_name) SDR_NAME_TITLE, ");
		strSql.append(" DECODE(rcvInv.first_name, '', rcvInv.title, rcvInv.first_name || ' ' || rcvInv.last_name) RCV_NAME_TITLE, ");
		strSql.append(" cnt.RCV_REGISTRY_NO ");
		strSql.append(" FROM CONTROL_MBR_ACC_CLOSE cnt, MESSAGES msg, investors sdrInv, investors rcvInv ");
		strSql.append(" WHERE msg.OBJID=cnt.MSG_ID_OID ");
		strSql.append(" AND cnt.sdr_registry_no=sdrInv.registry_no ");
		strSql.append(" AND cnt.rcv_registry_no=rcvInv.registry_no ");
		strSql.append(" AND msg.RECORD_STATUS='A' ");
		strSql.append(" AND cnt.RECORD_STATUS='A' ");
		strSql.append(" AND sdrInv.RECORD_STATUS='A' ");
		strSql.append(" AND rcvInv.RECORD_STATUS='A' ");

		if (!"".equals(date)) {
			strSql.append(" AND cnt.PROCESS_DATE = TO_DATE(?,'YYYYMMDD') ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", date);
		}

		if (!"".equals(mbrId)) {
			strSql.append(" AND cnt.SDR_MBR_ID = ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", mbrId);
		}

		if (!"".equals(msgId)) {
			strSql.append(" AND msg.MESSAGE_ID = ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", msgId);
		}

		spOut.put("SQL_STR", strSql.toString());
		return spOut;
	}
}
