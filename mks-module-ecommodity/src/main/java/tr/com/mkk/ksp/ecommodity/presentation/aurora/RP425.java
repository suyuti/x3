package tr.com.mkk.ksp.ecommodity.presentation.aurora;


import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BRANCH_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DATE_END;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DATE_START;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_END_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PARAMS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SQL_STR;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_START_DATE;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.report.AbstractReport;

public class RP425 extends AbstractReport {

	@Override
	public SP generateSQLString(CSBag bagIn) throws Exception {
		SP spOut = new SP();

		String startDateB  = bagIn.existsBagKey(PARAM_KEY_START_DATE)  ? bagIn.get(PARAM_KEY_START_DATE).toString()  : "";
		String startDateE  = bagIn.existsBagKey(PARAM_KEY_DATE_START)  ? bagIn.get(PARAM_KEY_DATE_START).toString()  : "";
		String endDateB    = bagIn.existsBagKey(PARAM_KEY_END_DATE)    ? bagIn.get(PARAM_KEY_END_DATE).toString()    : "";
		String endDateE    = bagIn.existsBagKey(PARAM_KEY_DATE_END)    ? bagIn.get(PARAM_KEY_DATE_END).toString()    : "";
		String mbrId       = bagIn.existsBagKey(PARAM_KEY_MBR_ID)      ? bagIn.get(PARAM_KEY_MBR_ID).toString()      : "";
		String branchCode  = bagIn.existsBagKey(PARAM_KEY_BRANCH_CODE) ? bagIn.get(PARAM_KEY_BRANCH_CODE).toString() : "";
		                                                                                                                            
		
		StringBuilder queryBuilder = new StringBuilder();
		                                                                                                                                    
		queryBuilder.append(" SELECT M.MBR_ID          AS LD_UYE_KODU,                                           ");	
		queryBuilder.append("        M.TITLE           AS UYE_ACIKLAMASI,                                        ");	
		queryBuilder.append("        EB.BRANCH_CODE    AS SUBE_KODU,                                             ");	
		queryBuilder.append("        EB.BRANCH_NAME    AS SUBE_ADI,                                              ");	
		queryBuilder.append("        TO_CHAR(ECDATE.START_DATE,'DD.MM.YYYY') AS ASKIYA_ALINMA_BASLANGIC_TARIHI,  ");	
		queryBuilder.append("        TO_CHAR(ECDATE.END_DATE  ,'DD.MM.YYYY') AS ASKIYA_ALINMA_BITIS_TARIHI       ");	
		queryBuilder.append("   FROM EC_BRANCHES EB, EC_BRANCH_SUSPENDED_DATES ECDATE, MEMBERS M                 ");
		queryBuilder.append("  WHERE EB.OBJID             = ECDATE.EC_BRANCH_OID                                 "); 
		queryBuilder.append("    AND EB.MBR_ID_OID        = M.OBJID                                              ");
		queryBuilder.append("    AND ECDATE.OP_STAT       = 'ON'                                                 ");
		queryBuilder.append("    AND ECDATE.AP_FLAG       = 'A'                                                  ");
		queryBuilder.append("    AND EB.RECORD_STATUS     = 'A'                                                  ");
		queryBuilder.append("    AND ECDATE.RECORD_STATUS = 'A'                                                  ");
		queryBuilder.append("    AND M.RECORD_STATUS      = 'A'                                                  ");
	     
        
    	if (StringUtils.isNotBlank(startDateB)) {
    		queryBuilder.append(" AND TRUNC(ECDATE.START_DATE) >= TO_DATE(?, 'YYYYMMDD') ");
    		spOut.put(PARAM_KEY_PARAMS, spOut.getSize(PARAM_KEY_PARAMS), "-1", startDateB);
    	}
    	
    	if(StringUtils.isNotBlank(startDateE)) {
    		queryBuilder.append(" AND TRUNC(ECDATE.START_DATE) <= TO_DATE(?, 'YYYYMMDD') ");
    		spOut.put(PARAM_KEY_PARAMS, spOut.getSize(PARAM_KEY_PARAMS), "-1", startDateE);
    	}
    	
    	if (StringUtils.isNotBlank(endDateB) ) {
    		queryBuilder.append(" AND TRUNC(ECDATE.END_DATE) >= TO_DATE(?, 'YYYYMMDD') ");
    		spOut.put(PARAM_KEY_PARAMS, spOut.getSize(PARAM_KEY_PARAMS), "-1", endDateB);
    	}
    	
    	if (StringUtils.isNotBlank(endDateE)) {
    		queryBuilder.append(" AND TRUNC(ECDATE.END_DATE) <= TO_DATE(?, 'YYYYMMDD') ");
    		spOut.put(PARAM_KEY_PARAMS, spOut.getSize(PARAM_KEY_PARAMS), "-1", endDateE);
    	}

		if (StringUtils.isNotBlank(mbrId)) {
			queryBuilder.append(" AND M.MBR_ID = ? ");
			spOut.put(PARAM_KEY_PARAMS, spOut.getSize(PARAM_KEY_PARAMS), "-1", mbrId);
		}
		
		if (StringUtils.isNotBlank(branchCode)) {
			queryBuilder.append(" AND EB.BRANCH_CODE = ? ");
			spOut.put(PARAM_KEY_PARAMS, spOut.getSize(PARAM_KEY_PARAMS), "-1", branchCode);
		}
		
		spOut.put(PARAM_KEY_SQL_STR, queryBuilder.toString());

		return spOut;              	
	}
}