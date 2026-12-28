
package tr.com.mkk.ksp.account.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.core.cache.CacheUtil;

public class RP344 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws Exception {

		StringBuilder strSql = new StringBuilder();

		String accNo = bagIn.existsBagKey("MBR_ACC_NO") ? bagIn.get("MBR_ACC_NO").toString() : "";
		String mbrId = bagIn.get("MBR_ID").toString();
		String qualificationStat = bagIn.existsBagKey("QUALIFY_STAT") ? bagIn.get("QUALIFY_STAT").toString() : "";
		String mkkSicilNo = bagIn.existsBagKey("REGISTRY_NO") ? bagIn.get("REGISTRY_NO").toString() : "";
		String sqlHintLeading = CacheUtil.getGeneralParamByKeyCode("ACCOUNT_RP344_LEADING_HINT", "").getKeyValue();
		SP spOut = new SP();
		//strSql.append(" 	SELECT	");
		//strSql.append(" 	   /* RP344 NİTELİKLİ YATIRIMCI HESAP DURUM RAPORU*/          *  	");
		//strSql.append(" 	FROM	");
		strSql.append(" 	                SELECT	");
		strSql.append(sqlHintLeading);
		strSql.append("                       M.MBR_ID                                                   ,	");
		strSql.append(" 	      AIM1.MBR_ACC_NO MBR_ACC_NO                                 ,	");
		strSql.append(" 	      DECODE(A.JOINT_ACC,	");
		strSql.append(" 	      'J',	");
		strSql.append(" 	      'MÜŞTEREK',	");
		strSql.append(" 	      'I',	");
		strSql.append(" 	      'TEKİL',	");
		strSql.append(" 	      '') JOINT_ACC,	");
		strSql.append(" 	      I.REGISTRY_NO                                              ,	");
		strSql.append(
				" 	      TRIM(I.FIRST_NAME                          ||                          ' '                          ||                          I.LAST_NAME                          ||                          ' '                          ||                          I.TITLE) TITLE,	");
		strSql.append(" 	      DECODE( QUALIFICATION_STAT,'Y','Genel Nitelikli','G','Sınırlı Nitelikli','Nitelikli Değil')QUALIFY_STAT ");
		strSql.append(" 	   FROM	");
		strSql.append(" 	      INVESTORS I          ,	");
		strSql.append(" 	      ACCOUNT_IDENTITIES AI,	");
		strSql.append(" 	      ACCS_IN_MBRS AIM1    ,	");
		strSql.append(" 	      MEMBERS M            ,	");
		strSql.append(" 	      ACCOUNTS A                  	");
		strSql.append(" 	   WHERE	");
		strSql.append(" 	      I.RECORD_STATUS          ='A'                          	");
		strSql.append(" 	      AND AIM1.RECORD_STATUS   ='A'                          	");
		strSql.append(" 	      AND AI.RECORD_STATUS     ='A'                          	");
		strSql.append(" 	      AND M.RECORD_STATUS      ='A'                          	");
		strSql.append(" 	      AND A.RECORD_STATUS      ='A'                          	");
		strSql.append(" 	      AND A.OBJID = AI.CSD_ACC_ID_OID                          	");
		
		if (!qualificationStat.equals("")) {
			strSql.append(" 	      AND I.QUALIFICATION_STAT = ?                          ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", qualificationStat);
		}else {
			strSql.append(" 	      AND I.QUALIFICATION_STAT in ('Y','G','N') ");
		}
		
		strSql.append(" 	      AND AI.REGISTRY_NO_OID   =I.OBJID                          	");
		strSql.append(" 	      AND AI.CSD_ACC_ID_OID  = AIM1.CSD_ACC_ID_OID                          	");
		if (!accNo.equals("")) {
			strSql.append(" AND AIM1.MBR_ACC_NO = ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", accNo);
		}

		if (!mbrId.equals("")) {
			strSql.append(" AND M.MBR_ID = ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", mbrId);
		}
		strSql.append(" 	      AND AI.MBR_ID_OID      =M.OBJID                          	");
		strSql.append(" 	      AND AI.MBR_ID_OID      =AIM1.MBR_ID_OID           	");

		if (!mkkSicilNo.equals("")) {
			strSql.append(" AND REGISTRY_NO=?  ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", mkkSicilNo);
		}
		strSql.append(" 	ORDER BY	");
		strSql.append(" 	   REGISTRY_NO ASC	");
		
		spOut.put("SQL_STR", strSql.toString());
		return spOut;
	}
}
