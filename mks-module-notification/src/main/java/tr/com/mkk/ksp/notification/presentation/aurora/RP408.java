/*
 * Created on 09.EKİM.2018
 *
 */
package tr.com.mkk.ksp.notification.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.common.base.SP;

/**
 * @author skilic
 *
 */
public class RP408 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws Exception {

		SP sqlSp = new SP();
		int index = 0;
		StringBuilder sqlStr = new StringBuilder();

		String sicilNo = bagIn.get("SICIL_NO").toString().trim();
		String ecasType = bagIn.get("ECAS_TYPE").toString();
		String language = bagIn.get("LANGUAGE").toString();
		String period = bagIn.get("PERIOD").toString();
		String channel = bagIn.get("CHANNEL").toString();

		sqlStr.append("SELECT INV.REGISTRY_NO SICIL_NO, ");
		sqlStr.append("DECODE(INVNC.ECAS_TYPE,'1','ECAS1','2','ECAS2','')  ECAS_TYPE, ");
		sqlStr.append("DECODE(INVNC.LANGUAGE,'TR','Türkçe','EN','İngilizce','') LANGUAGE, ");
		sqlStr.append("DECODE(INVNC.PERIOD,'I','Anlık','D','Günlük','W','Haftalık','M','Aylık','') PERIOD, ");
		sqlStr.append("DECODE(INVNC.CHANNEL,'E','Email','S','SMS','P','PUSH','') CHANNEL, ");
		sqlStr.append("DECODE(INVNC.FROM_TO_FLAG,'F','Gönderen','T','Alan','') GONDEREN_ALAN, ");
		sqlStr.append("INVNC.LIMIT TRANSFER_LIMITI,  ");
		sqlStr.append(" TO_CHAR(M.RECEIVED_DATE,'DD/MM/YYYY')||' '||M.RECEIVED_TIME KAYIT_TARIHI  ");
		sqlStr.append("FROM INV_NOTIFICATION_CHOICES INVNC, INVESTORS INV, MESSAGES M ");
		sqlStr.append("WHERE     INVNC.REGISTRY_NO_OID = INV.OBJID ");
		sqlStr.append("		AND M.OBJID=INVNC.MSG_ID_OID  ");
		sqlStr.append("		AND INV.RECORD_STATUS = 'A' ");
		sqlStr.append("		AND INVNC.RECORD_STATUS = 'A' ");

		if (!sicilNo.equals("")) {
			sqlStr.append("AND INV.REGISTRY_NO=? ");
			sqlSp.put("PARAMS", index, "-1", sicilNo);
			index++;
		}

		if (!ecasType.equals("")) {
			sqlStr.append("AND INVNC.ECAS_TYPE=? ");
			sqlSp.put("PARAMS", index, "-1", ecasType);
			index++;
		}

		if (!language.equals("")) {
			sqlStr.append("AND INVNC.LANGUAGE=? ");
			sqlSp.put("PARAMS", index, "-1", language);
			index++;
		}

		if (!period.equals("")) {
			sqlStr.append("AND INVNC.PERIOD=? ");
			sqlSp.put("PARAMS", index, "-1", period);
			index++;
		}
		if (!channel.equals("")) {
			sqlStr.append("AND INVNC.CHANNEL=? ");
			sqlSp.put("PARAMS", index, "-1", channel);
			index++;
		}
		sqlStr.append("ORDER BY INV.REGISTRY_NO, INVNC.ECAS_TYPE, INVNC.LANGUAGE, INVNC.PERIOD, INVNC.CHANNEL, INVNC.FROM_TO_FLAG DESC ");

		sqlSp.put("SQL_STR", sqlStr.toString());

		return sqlSp;

	}


}
