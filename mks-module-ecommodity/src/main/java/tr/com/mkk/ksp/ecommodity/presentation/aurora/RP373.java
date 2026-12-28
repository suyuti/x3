package tr.com.mkk.ksp.ecommodity.presentation.aurora;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PARAMS;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

public class RP373 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws CSException, KSPException {
		SP spOut = new SP();
		String date         = bagIn.get("DATE").toString();
		String mbrId        = bagIn.get("MBR_ID").toString();
		String mbrAccNo     = bagIn.get("MBR_ACC_NO").toString();
		String ldMbrId      = bagIn.get("LD_MBR_ID").toString();
		String isin         = bagIn.get("ISIN").toString();
		String ldBranchCode = bagIn.get("LD_BRANCH_CODE").toString();
		String registryNo   = bagIn.get("REGISTRY_NO").toString();
		String userType     = CSSession.getSession().getSessionParameter("CORE_USER_TYPE").toString();

		boolean isDateToday = new MKKDateTime(date).equals(new MKKDateTime(true));
		boolean isRunFromVera = CacheUtil.getGeneralParamValue(KSPConstants.GENERAL_PARAM_US_DEPO_LOOK_VERA_OR_MKS, "0").equals("0");
		
		// Check min date for query from MKS
		String mksMinDate = CacheUtil.getGeneralParamValue("US_DEPO_DAY_VERA_OR_MKS", "");
		if(StringUtils.isNotEmpty(mksMinDate) && MKKDateTimeUtil.isBeforeDate(new MKKDateTime(date), new MKKDateTime(mksMinDate)))
			isRunFromVera = true;

		if (!KSPConstants.MKK_KULLANICISI.equals(userType) && isDateToday)
			throw new KSPException(ErrorConstants.US93_errorCode, "Güncel tarihli sorgulama yapılamaz");

		int index = 0;
		StringBuilder strSql = new StringBuilder();
		strSql.append("/* RP373 Depo Gün Sayısı  */                                              ");
		strSql.append(" 	SELECT 	                                                             ");
		strSql.append(" 	       TO_CHAR(E.TARIH,'dd/MM/YYYY') RAPOR_TARIHI, 	                 ");
		strSql.append(" 	       E.MBR_ID YK_UYE_KODU,	                                     ");
		strSql.append(" 	       M.MBR_ID LD_UYE_KODU,	                                     ");
		strSql.append(" 	       EB.BRANCH_CODE LD_SUBE_KODU,	                                 ");
		strSql.append(" 	       TO_CHAR(E.TARIH - DEPO_GUN +1,'dd/MM/YYYY') TARIH,            ");
		strSql.append(" 	       E.MBR_ACC_NO HESAP_NO,	                                     ");
		strSql.append(" 	       E.SUB_ACC_CODE ALT_HESAP_NO,	                                 ");
		strSql.append(" 	       E.ISIN ISIN,	                                                 ");
		strSql.append(" 	       E.ADD_DEF_CODE EK_TANIM,	                                     ");
		strSql.append(" 	       E.AMOUNT BAKIYE,	                                             ");
		strSql.append(" 	       E.DEPO_GUN GUN_SAYISI	                                     ");
		strSql.append(" 	  FROM (                                                             ");

		if (isRunFromVera) {
			if (MKKDateTimeUtil.isGreaterThanOrEqualToDate(new MKKDateTime(bagIn.get("DATE").toString()), new MKKDateTime(true)))
				ExceptionHandler.throwCSException("Güncel tarih ve sonrası için sorgulama yapılamaz.");

			strSql.append(" 	  SELECT TO_DATE (DATE_OID, 'YYYYMMDD') TARIH,	                 ");
			strSql.append(" 	         MEM.MBR_ID,                                             ");
			strSql.append(" 	         AIM.CSD_ACC_ID_OID,                                     ");
			strSql.append(" 	         AIM.MBR_ACC_NO,                                         ");
			strSql.append(" 	         SA.SUB_ACC_CODE,                                        ");
			strSql.append(" 	         I.ISIN,                                                 ");
			strSql.append(" 	         SAD.ADD_DEF_CODE,                                       ");
			strSql.append(" 	         SUM (AMOUNT) AMOUNT,	                                 ");
			strSql.append(" 	         TO_DATE (DATE_OID, 'YYYYMMDD') + 1 - TARIH DEPO_GUN	 ");
			strSql.append(" 	    FROM ELUS_01 A,	                                             ");
			strSql.append(" 	         ACCOUNTS ACC,	                                         ");
			strSql.append(" 	         ACCS_IN_MBRS AIM,	                                     ");
			strSql.append(" 	         ISINS_MICS IM,	                                         ");
			strSql.append(" 	         ISINS I,	                                             ");
			strSql.append(" 	         SEC_ADDITIONAL_DEFS SAD,	                             ");
			strSql.append(" 	         MEMBERS MEM,	                                         ");
			strSql.append(" 	         SUB_ACCOUNTS SA	                                     ");
			strSql.append(" 	   WHERE ACC.RECORD_STATUS = 'A'	                             ");
			strSql.append(" 	     AND AIM.RECORD_STATUS = 'A'	                             ");
			strSql.append(" 	     AND IM.RECORD_STATUS = 'A'	                                 ");
			strSql.append(" 	     AND I.RECORD_STATUS = 'A'	                                 ");
			strSql.append(" 	     AND SAD.RECORD_STATUS = 'A'	                             ");
			strSql.append(" 	     AND MEM.RECORD_STATUS = 'A'	                             ");
			strSql.append(" 	     AND SA.RECORD_STATUS = 'A'	                                 ");
			strSql.append(" 	     AND A.ACC_OID = ACC.OBJID	                                 ");
			strSql.append(" 	     AND ACC.OBJID = AIM.CSD_ACC_ID_OID	                         ");
			strSql.append(" 	     AND A.ISIN_MIC_OID = IM.OBJID	                             ");
			strSql.append(" 	     AND IM.ISIN_OID = I.OBJID	                                 ");
			strSql.append(" 	     AND A.ADD_DEF_OID = SAD.OBJID	                             ");
			strSql.append(" 	     AND AIM.MBR_ID_OID = MEM.OBJID	                             ");
			strSql.append(" 	     AND A.SUB_ACC_OID = SA.OBJID	                             ");
			strSql.append(" 	     AND AMOUNT > 0                                              ");
			strSql.append(" 	GROUP BY TO_DATE (DATE_OID, 'YYYYMMDD'), 	                     ");
			strSql.append(" 	         MEM.MBR_ID,	                                         ");
			strSql.append(" 	         AIM.MBR_ACC_NO,	                                     ");
			strSql.append(" 	         AIM.CSD_ACC_ID_OID,	                                 ");
			strSql.append(" 	         SA.SUB_ACC_CODE,	                                     ");
			strSql.append(" 	         I.ISIN,	                                             ");
			strSql.append(" 	         SAD.ADD_DEF_CODE,	                                     ");
			strSql.append(" 	         TO_DATE (DATE_OID, 'YYYYMMDD') + 1 - TARIH	             ");
			strSql.append(" 	ORDER BY TO_DATE (DATE_OID, 'YYYYMMDD')	                         ");
		}                                                                                        
		else {                                                                                   
			strSql.append(" 	  SELECT TO_DATE(?,'YYYYMMDD') TARIH,	                         ");
			strSql.append(" 	         MEM.MBR_ID,	                                         ");
			strSql.append(" 	         AIM.CSD_ACC_ID_OID,                                     ");
			strSql.append(" 	         AIM.MBR_ACC_NO,	                                     ");
			strSql.append(" 	         SA.SUB_ACC_CODE,	                                     ");
			strSql.append(" 	         I.ISIN,	                                             ");
			strSql.append(" 	         SAD.ADD_DEF_CODE,	                                     ");
			strSql.append(" 	         AMOUNT,	                                             ");
			strSql.append(" 	         TO_DATE (?, 'YYYYMMDD') + 1 - DEPO_DATE DEPO_GUN        ");

			if (!isDateToday)
				strSql.append(" 	FROM ELUS_ISIN_BALANCE_NET A,	                             ");
			else                                                                               
				strSql.append(" 	FROM ELUS_ISIN_BALANCES A,	                                 ");
                                                                                               
			strSql.append(" 	         ACCOUNTS ACC,	                                         ");
			strSql.append(" 	         ACCS_IN_MBRS AIM,	                                     ");
			strSql.append(" 	         ISINS_MICS IM,            	                             ");
			strSql.append(" 	         ISINS I,	                                             ");
			strSql.append(" 	         SEC_ADDITIONAL_DEFS SAD,	                             ");
			strSql.append(" 	         MEMBERS MEM,	                                         ");
			strSql.append(" 	         SUB_ACCOUNTS SA	                                     ");
			strSql.append(" 	   WHERE ACC.RECORD_STATUS = 'A'	                             ");
			strSql.append(" 	     AND AIM.RECORD_STATUS = 'A'	                             ");
			strSql.append(" 	     AND IM.RECORD_STATUS = 'A'	                                 ");
			strSql.append(" 	     AND I.RECORD_STATUS = 'A'	                                 ");
			strSql.append(" 	     AND SAD.RECORD_STATUS = 'A'	                             ");
			strSql.append(" 	     AND MEM.RECORD_STATUS = 'A'	                             ");
                                                                                               
			if (!isDateToday) {                                                                
				strSql.append(" 	 AND A.TRANSFORM_DATE = TO_DATE (?, 'YYYYMMDD')              ");
				spOut.put(PARAM_KEY_PARAMS, index++, "-1", date);                              
			}                                                                                  
                                                                                               
			strSql.append(" 	     AND SA.RECORD_STATUS = 'A'	                                 ");
			strSql.append("          AND A.RECORD_STATUS = 'A'                                   ");
			strSql.append(" 	     AND A.CSD_ACC_ID_OID = ACC.OBJID	                         ");
			strSql.append(" 	     AND ACC.OBJID = AIM.CSD_ACC_ID_OID	                         ");
			strSql.append(" 	     AND A.ISIN_MIC_OID = IM.OBJID	                             ");
			strSql.append(" 	     AND IM.ISIN_OID = I.OBJID	                                 ");
			strSql.append(" 	     AND A.ADD_DEF_CODE_OID = SAD.OBJID	                         ");
			strSql.append(" 	     AND AIM.MBR_ID_OID = MEM.OBJID	                             ");
			strSql.append(" 	     AND A.SUB_ACC_OID = SA.OBJID	                             ");
			strSql.append(" 	     AND AMOUNT > 0                                              ");

			if (StringUtils.isEmpty(date)) {
				spOut.put(PARAM_KEY_PARAMS, index++, "-1", new MKKDateTime(true).toDateString());
				spOut.put(PARAM_KEY_PARAMS, index++, "-1", new MKKDateTime(true).toDateString());
			}
			else {
				spOut.put(PARAM_KEY_PARAMS, index++, "-1", date);
				spOut.put(PARAM_KEY_PARAMS, index++, "-1", date);
			}
		}

		strSql.append(" 	  ) E,	                                                             ");
		strSql.append(" 	       EC_ISIN_DETAIL EI,	                                         ");
		strSql.append(" 	       EC_BRANCHES EB,	                                             ");
		strSql.append(" 	       EC_STOCK_EXCHANGES ES,	                                     ");
		strSql.append(" 	       ISINS I,	                                                     ");
		strSql.append(" 	       ISINS_MICS IM,	                                             ");
		strSql.append(" 	       MEMBERS M	                                                 ");
		strSql.append(" 	 WHERE EI.RECORD_STATUS = 'A'	                                     ");
		strSql.append(" 	   AND EB.RECORD_STATUS = 'A'	                                     ");
		strSql.append(" 	   AND ES.RECORD_STATUS = 'A'	                                     ");
		strSql.append(" 	   AND I.RECORD_STATUS = 'A'	                                     ");
		strSql.append(" 	   AND IM.RECORD_STATUS = 'A'	                                     ");
		strSql.append(" 	   AND M.RECORD_STATUS = 'A'	                                     ");
		strSql.append(" 	   AND E.ISIN = I.ISIN	                                             ");
		strSql.append(" 	   AND I.OBJID = IM.ISIN_OID	                                     ");
		strSql.append(" 	   AND IM.OBJID = EI.ISIN_MIC_OID	                                 ");
		strSql.append(" 	   AND EI.BRANCH_OID = EB.OBJID	                                     ");
		strSql.append(" 	   AND EB.EC_STOCK_OID = ES.OBJID	                                 ");
		strSql.append(" 	   AND EB.MBR_ID_OID = M.OBJID	                                     ");

		if (StringUtils.isNotEmpty(mbrId)) {
			strSql.append("AND  E.MBR_ID =?                                                      ");
			spOut.put(PARAM_KEY_PARAMS, index++, "-1", mbrId);                                   
		}                                                                                        
                                                                                                 
		if (StringUtils.isNotEmpty(mbrAccNo)) {                                                  
			strSql.append("AND   E.MBR_ACC_NO =?                                                 ");
			spOut.put(PARAM_KEY_PARAMS, index++, "-1", mbrAccNo);                                
		}                                                                                        
                                                                                                 
		if (StringUtils.isNotEmpty(ldMbrId)) {                                                   
			strSql.append("AND   M.MBR_ID =?                                                     ");
			spOut.put(PARAM_KEY_PARAMS, index++, "-1", ldMbrId);                                 
		}                                                                                        
                                                                                                 
		if (StringUtils.isNotEmpty(ldBranchCode)) {                                              
			strSql.append("AND   EB.BRANCH_CODE =?                                               ");
			spOut.put(PARAM_KEY_PARAMS, index++, "-1", ldBranchCode);                            
		}                                                                                        
                                                                                                 
		if (StringUtils.isNotEmpty(isin)) {                                                      
			strSql.append("AND   E.ISIN =?                                                       ");
			spOut.put(PARAM_KEY_PARAMS, index++, "-1", isin);                                    
		}                                                                                        
                                                                                                 
		if (isRunFromVera && StringUtils.isNotEmpty(date)) {                                     
			strSql.append("AND   E.TARIH = TO_DATE(?,'yyyyMMdd')                                 ");
			spOut.put(PARAM_KEY_PARAMS, index, "-1", date);
		}
		
		if (StringUtils.isNotEmpty(registryNo)) {
			strSql.append("AND   EXISTS (SELECT 1 FROM ACCOUNT_IDENTITIES AI, INVESTORS I        ");
			strSql.append("      		  WHERE AI.CSD_ACC_ID_OID  = E.CSD_ACC_ID_OID  		     ");
			strSql.append("      			AND AI.REGISTRY_NO_OID = I.OBJID                     ");
			strSql.append("      			AND AI.RECORD_STATUS   = 'A'                         ");
			strSql.append("      			AND AI.RECORD_STATUS   = 'A'                         ");
			strSql.append("      			AND I.REGISTRY_NO      = ?   )                       ");
			
			
			spOut.put(PARAM_KEY_PARAMS, index, "-1", registryNo);
		}

		spOut.put("SQL_STR", strSql.toString());
		return spOut;
	}
}