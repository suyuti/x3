
package tr.com.mkk.ksp.account.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.report.AbstractReport;

public class RP269 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws CSException {

		SP spOut = new SP();

		String mbrId = bagIn.get("MBR_ID").toString();
		String portfolioCode = bagIn.get("PORTFOLIO_CODE").toString();
		String oldPortfolioCode = bagIn.get("OLD_PORTFOLIO_CODE").toString();
		String updateDate1 = bagIn.get("DATE_FROM").toString();
		String updateDate2 = bagIn.get("DATE_TO").toString();
		String opType = bagIn.get("OP_TYPE").toString();

		StringBuilder strSql = new StringBuilder();
		strSql.append("SELECT /* RP269 - Üye Portföy Kodu Log Raporu */ ");
		strSql.append("	      DECODE(OP_TYPE, 'I', 'PORTFÖY KODU EKLEME', 'U', 'PORTFÖY KODU GÜNCELLEME', 'D', 'PORTFÖY KODU SİLME') ");
		strSql.append("	      OP_TYPE, LOG_RECORDS.MBR_ID, LOG_RECORDS.OLD_PORTFOLIO_CODE , LOG_RECORDS.NEW_PORTFOLIO_CODE , LOG_RECORDS.OLD_PORTFOLIO_DESC , LOG_RECORDS.NEW_PORTFOLIO_DESC, ");
		strSql.append("	      TO_CHAR(M3.RECEIVED_DATE, 'DD/MM/YYYY') || ' ' || M3.RECEIVED_TIME UPDATE_DATE, VMU.MBR_USERCODE MBR_USER_CODE ");
		strSql.append(" FROM MESSAGES M3, MBR_USERS VMU, "); 
		strSql.append("	      (SELECT SCL.MSG_ID_OID, M2.MBR_ID, '' OLD_PORTFOLIO_CODE, MP.PORTFOLIO_CODE NEW_PORTFOLIO_CODE, '' OLD_PORTFOLIO_DESC, MP.PORTFOLIO_DESC NEW_PORTFOLIO_DESC, 'I' OP_TYPE ");
		strSql.append(" 	     FROM SS_COMMON_LOGS SCL, MEMBERS M2, MBR_PORTFOLIOS MP ");
		strSql.append("	        WHERE ENTITY_NAME = 'MbrPortfolio' ");
		strSql.append(" 	      AND SCL.RECORD_STATUS = 'A' ");
		strSql.append("	          AND M2.RECORD_STATUS = 'A' ");
		strSql.append("  		  AND MP.OBJID = SCL.UPDATED_ROW_OID ");
		strSql.append("  		  AND MP.MBR_ID_OID = M2.OBJID ");
		strSql.append(" 		  AND UPDATED_FIELD = 'NEW_RECORD' ");
		strSql.append("  UNION ALL  ");
		strSql.append("		   SELECT SCL.MSG_ID_OID, M2.MBR_ID, MP.PORTFOLIO_CODE OLD_PORTFOLIO_CODE, '' NEW_PORTFOLIO_CODE, MP.PORTFOLIO_DESC OLD_PORTFOLIO_DESC, '' NEW_PORTFOLIO_DESC, 'D' OP_TYPE ");
		strSql.append(" 		 FROM SS_COMMON_LOGS SCL, MEMBERS M2, MBR_PORTFOLIOS MP ");
		strSql.append("			WHERE ENTITY_NAME = 'MbrPortfolio' ");
		strSql.append("  		  AND SCL.RECORD_STATUS = 'A' ");
		strSql.append("  		  AND M2.RECORD_STATUS = 'A' ");
		strSql.append("  		  AND MP.OBJID = SCL.UPDATED_ROW_OID ");
		strSql.append("  		  AND MP.MBR_ID_OID = M2.OBJID ");
		strSql.append("  		  AND UPDATED_FIELD = 'recordStatus' ");
		strSql.append("   UNION ALL  ");
		strSql.append("			SELECT MAINLOG.MSG_ID_OID, M2.MBR_ID, PORTFOLIOCODE.OLD_VALUE OLD_PORTFOLIO_CODE, PORTFOLIOCODE.NEW_VALUE NEW_PORTFOLIO_CODE, ");
		strSql.append("			       PORTFOLIODESC.OLD_VALUE OLD_PORTFOLIO_DESC, PORTFOLIODESC.NEW_VALUE NEW_PORTFOLIO_DESC, 'U' OP_TYPE ");
		strSql.append("  		  FROM MEMBERS M2, MBR_PORTFOLIOS MP, ");
		strSql.append("				 (SELECT MSG_ID_OID, UPDATED_ROW_OID ");
		strSql.append("		  			FROM SS_COMMON_LOGS ");
		strSql.append("		 		   WHERE ENTITY_NAME = 'MbrPortfolio' ");
		strSql.append("		   			 AND RECORD_STATUS = 'A' ");  
		strSql.append("		   			 AND UPDATED_FIELD IN ('portfolioDesc', 'portfolioCode')) MAINLOG ");  
		strSql.append("				LEFT JOIN ");
		strSql.append("				 (SELECT MSG_ID_OID, UPDATED_ROW_OID, OLD_VALUE, NEW_VALUE ");
		strSql.append("		  			FROM SS_COMMON_LOGS ");
		strSql.append("		 		   WHERE RECORD_STATUS = 'A'   ");     
		strSql.append("		   			 AND UPDATED_FIELD = 'portfolioDesc') PORTFOLIODESC ");
		strSql.append("		        ON PORTFOLIODESC.MSG_ID_OID = MAINLOG.MSG_ID_OID ");
		strSql.append("				LEFT JOIN ");
		strSql.append("		 		 (SELECT MSG_ID_OID, UPDATED_ROW_OID, OLD_VALUE, NEW_VALUE ");
		strSql.append("		  			FROM SS_COMMON_LOGS ");
		strSql.append("				   WHERE RECORD_STATUS = 'A' ");     
		strSql.append("		   			 AND UPDATED_FIELD = 'portfolioCode') PORTFOLIOCODE ");
		strSql.append("		 		ON PORTFOLIOCODE.MSG_ID_OID = MAINLOG.MSG_ID_OID ");
		strSql.append("			 WHERE M2.RECORD_STATUS = 'A' ");
		strSql.append("  		   AND MP.OBJID = MAINLOG.UPDATED_ROW_OID ");
		strSql.append("  		   AND MP.MBR_ID_OID = M2.OBJID ) LOG_RECORDS");
		strSql.append(" WHERE VMU.OBJID = M3.SDR_USERCODE_OID ");
		strSql.append("   AND M3.OBJID = LOG_RECORDS.MSG_ID_OID ");

		if (!"".equals(mbrId)) {
			strSql.append(" AND MBR_ID = ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", mbrId);
		}

		if (!"".equals(oldPortfolioCode)) {
			strSql.append(" AND OLD_PORTFOLIO_CODE = ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", oldPortfolioCode);
		}

		if (!"".equals(portfolioCode)) {
			strSql.append(" AND NEW_PORTFOLIO_CODE = ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", portfolioCode);
		}

		if (!updateDate1.equals("") && !updateDate2.equals("")) {
			strSql.append("AND M3.RECEIVED_DATE BETWEEN TO_DATE ( ?, 'YYYYMMDD') AND TO_DATE (?, 'YYYYMMDD') +.99999 ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", updateDate1);
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", updateDate2);
		}
		else if (!updateDate1.equals("") && updateDate2.equals("")) {
			strSql.append("AND M3.RECEIVED_DATE > TO_DATE ( ?, 'YYYYMMDD') ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", updateDate1);
		}
		else if (updateDate1.equals("") && !updateDate2.equals("")) {
			strSql.append("AND M3.RECEIVED_DATE < TO_DATE ( ?, 'YYYYMMDD') +.99999 ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", updateDate2);
		}

		if (!"".equals(opType)) {
			strSql.append("AND OP_TYPE LIKE ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", opType);
		}

		strSql.append(" ORDER BY M3.RECEIVED_DATE, M3.RECEIVED_TIME, MBR_ID ");
		spOut.put("SQL_STR", strSql.toString());
		
		return spOut;
	}
}
