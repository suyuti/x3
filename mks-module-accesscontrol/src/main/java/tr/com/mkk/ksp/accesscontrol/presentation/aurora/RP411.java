package tr.com.mkk.ksp.accesscontrol.presentation.aurora;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

public class RP411 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws Exception {
		int index = 0;
		SP spOut = new SP();
		String registryNo = bagIn.get("SICIL_NO").toString();
		String mernis = bagIn.get("MERNIS").toString();
		String date1 = bagIn.get("TARIH1").toString();
		String date2 = bagIn.get("TARIH2").toString();

		if ((StringUtils.isNotBlank(date1) && StringUtils.isEmpty(date2)) || (StringUtils.isNotBlank(date2) && StringUtils.isEmpty(date1)))
			ExceptionHandler.throwCSException("Başlangıç ve bitiş tarihlerinden biri girildiyse diğeri boş bırakılamaz.");
		
		if ((StringUtils.isNotBlank(date1) && StringUtils.isNotBlank(date2)) && MKKDateTimeUtil.isAfterDate(new MKKDateTime(date1), new MKKDateTime(date2)))
			ExceptionHandler.throwCSException("Başlangıç Tarihi, Bitiş Tarihinden küçük olmalıdır.");
		
		StringBuilder strSql = new StringBuilder();
		strSql.append("SELECT SICIL_NO, MERNIS, AD_SOYAD_UNVAN, TARIH, ");
		strSql.append("		  TO_CHAR(TARIH, 'DD/MM/YYYY') AS UYELIK_TARIHI, "); 
		strSql.append("		  TO_CHAR(TARIH, 'HH24:MI') AS UYELIK_SAATI, ");
		strSql.append("		  DECODE(EYAT_CHANNEL, 'IOS', 'IOS', 'ANDROID', 'ANDROID', 'WEB') KANAL, ");
		strSql.append("		  DECODE(OP_TYPE, 'E', 'EVET', 'HAYIR') AS EDEVLET_LOGIN ");		
		strSql.append("  FROM ");
		strSql.append("  ( 	  ");
		strSql.append("	 SELECT INV.REGISTRY_NO AS SICIL_NO, NVL(INV.MERNIS, INFO.MERNIS) AS MERNIS, ");
		strSql.append("	 		TRIM(INV.FIRST_NAME || ' ' || INV.LAST_NAME || ' ' || INV.TITLE) AS AD_SOYAD_UNVAN, ");			
		strSql.append("			INFO_LOGS.EYAT_CHANNEL EYAT_CHANNEL, MIN(INFO_LOGS.OP_DATE) AS TARIH, INFO_LOGS.OP_TYPE AS OP_TYPE ");		
		strSql.append("	   FROM	INVESTOR_PASSWORD_INFOS		INFO, "); 
		strSql.append("			INVESTOR_PASSWORD_INFO_LOGS	INFO_LOGS, "); 
		strSql.append("			INVESTORS					INV ");
		strSql.append("	  WHERE	INV.OBJID (+) 			= INFO.REGISTRY_NO_OID ");
		strSql.append("	    AND	(INFO.REGISTRY_NO_OID 	= INFO_LOGS.REGISTRY_NO_OID OR INFO.MERNIS = INFO_LOGS.MERNIS)");
		strSql.append("	    AND	INV.RECORD_STATUS (+) 	= 'A'  ");
		strSql.append("	    AND	INFO.RECORD_STATUS 		= 'A'  ");
		strSql.append("	    AND	INFO_LOGS.RECORD_STATUS = 'A'  ");
		strSql.append("	    AND	INFO_LOGS.OP_TYPE IN ('W','E') "); // E:E-DEVLET
		strSql.append("   GROUP BY INV.REGISTRY_NO, NVL(INV.MERNIS, INFO.MERNIS), (INV.FIRST_NAME || ' ' || INV.LAST_NAME || ' ' || INV.TITLE), INFO_LOGS.EYAT_CHANNEL, INFO_LOGS.OP_TYPE ) ");
		strSql.append(" WHERE 1 = 1");

		if (StringUtils.isNotEmpty(registryNo)) {
			strSql.append(" AND SICIL_NO = ? ");
			spOut.put("PARAMS", index++, "-1", registryNo);
		}
		
		if (StringUtils.isNotEmpty(mernis)) {
			strSql.append(" AND MERNIS = ? ");
			spOut.put("PARAMS", index++, "-1", mernis);
		}

		if (StringUtils.isNotEmpty(date1) && StringUtils.isNotEmpty(date2)) {
			strSql.append(" AND TRUNC(TARIH) BETWEEN TO_DATE(?,'YYYYMMDD') AND TO_DATE(?,'YYYYMMDD') ");
			spOut.put("PARAMS", index++, "-1", date1);
			spOut.put("PARAMS", index, "-1", date2);
		}
		
		strSql.append("	ORDER BY TARIH DESC ");

		spOut.put("SQL_STR", strSql.toString());
		return spOut;
	}

}
