package tr.com.mkk.ksp.notification.presentation.aurora;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

public class RP409  extends AbstractReport {
	
	
	public SP generateSQLString(CSBag bagIn) throws Exception {
		
		String memberId = bagIn.get("MEMBER_ID").toString();

		StringBuilder sqlStr = new StringBuilder();
		sqlStr.append(" SELECT DISTINCT INV.REGISTRY_NO, A.EMAIL1 AS EMAIL, A.MOBILE ");
		sqlStr.append("   FROM MEMBERS M, ACCOUNT_IDENTITIES AI, INVESTORS INV, ADDRESSES A ");
		sqlStr.append("  WHERE M.OBJID = AI.MBR_ID_OID ");
		sqlStr.append("    AND AI.REGISTRY_NO_OID = INV.OBJID ");
		sqlStr.append("    AND INV.OBJID = A.REGISTRY_NO_OID ");
		sqlStr.append("    AND A.ADDRESS_CLASS = 'W' ");
		sqlStr.append("    AND M.RECORD_STATUS = 'A' ");
		sqlStr.append("    AND AI.RECORD_STATUS = 'A' ");
		sqlStr.append("    AND INV.RECORD_STATUS = 'A' ");
		sqlStr.append("    AND A.RECORD_STATUS = 'A' ");
		sqlStr.append("    AND EXISTS ( SELECT 1 FROM  INVESTOR_PASSWORD_INFOS IP WHERE IP.REGISTRY_NO_OID = INV.OBJID AND IP.EYATIRIMCI_USER = 1 ) ");
		
		SP spOut = new SP();
		
		if(StringUtils.isNotBlank(memberId)) {				
			sqlStr.append(" AND M.MBR_ID = ? ");
			spOut.put("PARAMS", 0, "-1", memberId);				
		}
		
		sqlStr.append(" ORDER BY INV.REGISTRY_NO ASC ");
		spOut.put("SQL_STR", sqlStr.toString());
				
		return spOut;

	}
	
	public SP generateDWSQLString(CSBag bagIn) throws Exception {
		
		String isin = bagIn.get("ISIN").toString();
		if (StringUtils.isBlank(isin))
			ExceptionHandler.throwCSException("Kıymet bilgisi boş bırakılamaz.");
		
		StringBuilder sqlStr = new StringBuilder();
		sqlStr.append("SELECT DISTINCT INV.REGISTRY_NO, A.EMAIL1 EMAIL, A.MOBILE ");
		sqlStr.append("  FROM VERA.ACCOUNT_IDENTITIES AI, VERA.INVESTORS INV, VERA.INV_ADDRESSES A, VERA.INVESTOR_PASSWORD_INFOS IP ");
		sqlStr.append(" WHERE AI.INV_OID = INV.INV_OID ");
		sqlStr.append("   AND INV.INV_OID = A.INV_OID ");
		sqlStr.append("   AND IP.INV_OID = INV.INV_OID ");
		sqlStr.append("   AND IP.EYATIRIMCI_USER = 1 ");
		sqlStr.append("   AND A.ADRS_CLASS_CODE = 'W' ");
		sqlStr.append("   AND AI.RECORD_STATUS = 'A' ");
		sqlStr.append("   AND INV.RECORD_STATUS = 'A' ");
		sqlStr.append("   AND A.RECORD_STATUS = 'A' ");
		sqlStr.append("   AND EXISTS ( SELECT 1 FROM VERA.BALANCES_INV B WHERE B.BALANCE_INV > 0 AND AI.ACC_OID = B.ACC_OID AND B.ISIN = ? AND B.DATE_OID = TO_CHAR(TRUNC(SYSDATE),'YYYYMMDD') ) ");
		sqlStr.append(" GROUP BY INV.REGISTRY_NO, A.EMAIL1, A.MOBILE ");
		sqlStr.append(" ORDER BY INV.REGISTRY_NO ASC ");
		
		SP spOut = new SP();
		spOut.put("PARAMS", 0, "-1", isin);
		spOut.put("SQL_STR", sqlStr.toString());
		return spOut;
	}
}