package tr.com.mkk.ksp.distress.presentation.aurora;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DESCRIPTION;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DET_CLASS_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DIST_RMV_FLAG;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_END_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EXECUTIVE_OFFICE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FILE_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MIC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PARAMS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PROCESS_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REGISTRY_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SQL_STR;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_START_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SURNAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TAX_OFFICE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TITLE;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.report.AbstractReport;

public class RP424 extends AbstractReport {

	@Override
	public SP generateSQLString(CSBag bagIn) throws Exception {
		SP spOut = new SP();

		String startDate       = bagIn.existsBagKey(PARAM_KEY_START_DATE)       ? bagIn.get(PARAM_KEY_START_DATE).toString()        : "";
		String endDate         = bagIn.existsBagKey(PARAM_KEY_END_DATE)         ? bagIn.get(PARAM_KEY_END_DATE).toString()          : "";
		String mbrId           = bagIn.existsBagKey(PARAM_KEY_MBR_ID)           ? bagIn.get(PARAM_KEY_MBR_ID).toString()            : "";
		String isin            = bagIn.existsBagKey(PARAM_KEY_ISIN)             ? bagIn.get(PARAM_KEY_ISIN).toString()              : "";
		String mic             = bagIn.existsBagKey(PARAM_KEY_MIC)              ? bagIn.get(PARAM_KEY_MIC).toString()               : "";
		String accNo           = bagIn.existsBagKey(PARAM_KEY_ACC_NO)           ? bagIn.get(PARAM_KEY_ACC_NO).toString()            : "";
		String fileNo          = bagIn.existsBagKey(PARAM_KEY_FILE_NO)          ? bagIn.get(PARAM_KEY_FILE_NO).toString()           : "";
		String name            = bagIn.existsBagKey(PARAM_KEY_NAME)             ? bagIn.get(PARAM_KEY_NAME).toString()              : "";
		String surname         = bagIn.existsBagKey(PARAM_KEY_SURNAME)          ? bagIn.get(PARAM_KEY_SURNAME).toString()           : "";
		String title           = bagIn.existsBagKey(PARAM_KEY_TITLE)            ? bagIn.get(PARAM_KEY_TITLE).toString()             : "";
		String processType     = bagIn.existsBagKey(PARAM_KEY_PROCESS_TYPE)     ? bagIn.get(PARAM_KEY_PROCESS_TYPE).toString()      : "";
		String executiveOffice = bagIn.existsBagKey(PARAM_KEY_EXECUTIVE_OFFICE) ? bagIn.get(PARAM_KEY_EXECUTIVE_OFFICE).toString()  : "";
		String addDefCode      = bagIn.existsBagKey(PARAM_KEY_ADD_DEF_CODE)     ? bagIn.get(PARAM_KEY_ADD_DEF_CODE).toString()      : "";
		String distRmvFlag     = bagIn.existsBagKey(PARAM_KEY_DIST_RMV_FLAG)    ? bagIn.get(PARAM_KEY_DIST_RMV_FLAG).toString()     : "";
		String taxOffice       = bagIn.existsBagKey(PARAM_KEY_TAX_OFFICE)       ? bagIn.get(PARAM_KEY_TAX_OFFICE).toString()        : "";
		String registryNo      = bagIn.existsBagKey(PARAM_KEY_REGISTRY_NO)      ? bagIn.get(PARAM_KEY_REGISTRY_NO).toString()       : "";
		String detClassCode    = bagIn.existsBagKey(PARAM_KEY_DET_CLASS_CODE)   ? bagIn.get(PARAM_KEY_DET_CLASS_CODE).toString()    : "";
		String description     = bagIn.existsBagKey(PARAM_KEY_DESCRIPTION)      ? bagIn.get(PARAM_KEY_DESCRIPTION).toString()       : "";
		                                                                                                                            
		
		StringBuilder queryBuilder = new StringBuilder();
		                                                                                                                                    
		queryBuilder.append(" SELECT USERCODE,         ISLEM_TURU,          SICIL,                    AD,                                       ");	
		queryBuilder.append("        SOYAD,            UNVAN,               BILDIREN_KURUM,           BILDIREN_KURUM_KODU,                      ");
		queryBuilder.append("        BILDIRIM_TARIHI,  DOSYA_NO,            HACIZ_TUTARI,             ACIKLAMA,                                 "); 
		queryBuilder.append("        KIYMET_TURU,      UYE,                 UYE_HESAP,                ALT_HESAP,                                ");
		queryBuilder.append("        ALT_HESAP_DESC,   MIC,                 ISIN,                     EK_TANIM,                                 ");
		queryBuilder.append("        ISIN_CODE,        ISTIRAK_DURUMU,      HACIZ_ADEDI                                                         ");
		queryBuilder.append(" FROM                                                                                                              ");
 		queryBuilder.append("   ( SELECT   USERCODE,       BILDIREN_KURUM,        KIYMET_TURU,         ISIN,                                    ");
		queryBuilder.append("              ISLEM_TURU,     BILDIREN_KURUM_KODU,   UYE,                 EK_TANIM,                                ");	
		queryBuilder.append("              SICIL,          BILDIRIM_TARIHI,       UYE_HESAP,           ISIN_CODE,                               ");
		queryBuilder.append("              AD,             DOSYA_NO,              ALT_HESAP,           ISTIRAK_DURUMU,                          "); 
		queryBuilder.append("              SOYAD,          HACIZ_TUTARI,          ALT_HESAP_DESC,      DI_CREATION_DATE,                        ");
		queryBuilder.append("              UNVAN,          ACIKLAMA,              MIC,                 SUM (HACIZ_ADEDI) HACIZ_ADEDI            ");
		queryBuilder.append("       FROM                                                                                                        ");
 		queryBuilder.append("         ( SELECT  CASE                                                                                            ");  
		queryBuilder.append("                     WHEN                                                                                          ");  
		queryBuilder.append("                  (SELECT COUNT (DIR.OBJID) FROM DIST_INFO_RELS DIR WHERE DIR.REFERENCE_NO = DL.REFERENCE_NO ) > 1 ");  
		queryBuilder.append("                     THEN  'İŞTİRAKEN HACZEDİLMİŞTİR'                                                              ");  
		queryBuilder.append("                     ELSE 'YOK'                                                                                    ");  
		queryBuilder.append("                   END                        ISTIRAK_DURUMU,                                                      ");
		queryBuilder.append("                   DI.MBR_USERCODE            USERCODE,                                                            ");  
		queryBuilder.append("                   INVS.REGISTRY_NO           SICIL,                                                               ");  
		queryBuilder.append("                   INVS.FIRST_NAME            AD,                                                                  ");  
		queryBuilder.append("                   INVS.LAST_NAME             SOYAD,                                                               ");  
		queryBuilder.append("                   INVS.TITLE                 UNVAN,                                                               ");  
		queryBuilder.append("                   DI.EXECUTIVE_OFFICE        BILDIREN_KURUM,                                                      ");  
		queryBuilder.append("                   DI.TAX_OFFICE              BILDIREN_KURUM_KODU,                                                 ");  
		queryBuilder.append("                   DI.NOTICE_DATE             BILDIRIM_TARIHI,                                                     ");  
		queryBuilder.append("                   DI.FILE_NO                 DOSYA_NO,                                                            ");  
		queryBuilder.append("                   NVL (DI.CREDIT_AMOUNT, 0)  HACIZ_TUTARI,                                                        ");  
		queryBuilder.append("                   DI.DIST_DESC               ACIKLAMA,                                                            ");  
		queryBuilder.append("                   ISNS.DET_CLASS_CODE        KIYMET_TURU,                                                         ");  
		queryBuilder.append("                   MBRS.TITLE                 UYE,                                                                 ");  
		queryBuilder.append("                   AIM.MBR_ACC_NO             UYE_HESAP,                                                           ");  
		queryBuilder.append("                   SA.SUB_ACC_CODE            ALT_HESAP,                                                           ");  
		queryBuilder.append("                   SA.SUB_ACC_DESC            ALT_HESAP_DESC,                                                      ");  
		queryBuilder.append("                   MCS.MIC                    MIC,                                                                 ");  
		queryBuilder.append("                   ISNS.ISIN_DESC             ISIN,                                                                ");  
		queryBuilder.append("                   IM.OBJID                   ISIN_MIC_OID,                                                        ");  
		queryBuilder.append("                   SAD.ADD_DEF_CODE           EK_TANIM,                                                            "); 
		queryBuilder.append("                   ISNS.ISIN                  ISIN_CODE,                                                           ");
		queryBuilder.append("                   NULL                       PL_LIST_OID,                                                         ");  
		queryBuilder.append("                   DB.AMOUNT                  HACIZ_ADEDI,                                                         ");  
		queryBuilder.append("                   DL.REFERENCE_NO            REF_NO,                                                              ");  
		queryBuilder.append("                   DI.CREATION_DATE           DI_CREATION_DATE,                                                    ");
		queryBuilder.append("                   DECODE (NVL (DL.PL_LIST_OID, 'RTX'),'RTX','REHIN YOK','REHIN VAR')         RT_DETAYI,           ");
 		queryBuilder.append("                   DECODE (DI.DIST_REASON,   'A', 'Haciz',                                                         ");  
		queryBuilder.append("                                             'C', 'İhtiyati Haciz',                                                ");  
		queryBuilder.append("                                             'P', 'İhtiyati Tedbir(Kıymete Tedbir)',                               ");  
		queryBuilder.append("                                             'H', 'İhtiyati Tedbir(Hesaba Tedbir)')           ISLEM_TURU           "); 
		
		queryBuilder.append("             FROM  DIST_LISTS DL,       SUB_ACCOUNTS SA,   ISINS_MICS IM,  MEMBERS MBRS,                           ");
 		queryBuilder.append("                   DIST_INFOS DI,       INVESTORS INVS,    ISINS ISNS,     ACCS_IN_MBRS AIM,                       ");  
		queryBuilder.append("                   DIST_INFO_RELS DIR,  DIST_BALANCES DB,  MICS MCS,       SEC_ADDITIONAL_DEFS SAD                 ");                                
		
		queryBuilder.append("            WHERE  DL.RECORD_STATUS   = 'A'               AND    DL.REFERENCE_NO        = DIR.REFERENCE_NO         ");  
		queryBuilder.append("              AND  DI.RECORD_STATUS   = 'A'               AND    DIR.DIST_INFO_OID      = DI.OBJID                 ");  
		queryBuilder.append("              AND  DB.RECORD_STATUS   = 'A'               AND    DI.INV_REGNO_OID       = INVS.OBJID               ");  
		queryBuilder.append("              AND  DIR.RECORD_STATUS  = 'A'               AND    DL.FROM_CSD_ACC_ID_OID = AIM.CSD_ACC_ID_OID       ");  
		queryBuilder.append("              AND  MBRS.RECORD_STATUS = 'A'               AND    DL.FROM_MBR_ID_OID     = AIM.MBR_ID_OID           ");  
		queryBuilder.append("              AND  AIM.RECORD_STATUS  = 'A'               AND    DL.FROM_MBR_ID_OID     = MBRS.OBJID               ");  
		queryBuilder.append("              AND  SAD.RECORD_STATUS  = 'A'               AND    DL.FROM_SUB_ACC_ID_OID = SA.OBJID                 ");  
		queryBuilder.append("              AND  IM.RECORD_STATUS   = 'A'               AND    DB.DIST_LIST_OID       = DL.OBJID                 ");  
		queryBuilder.append("              AND  ISNS.RECORD_STATUS = 'A'               AND    DB.ISIN_MIC_OID        = IM.OBJID                 ");  
		queryBuilder.append("              AND  MCS.RECORD_STATUS  = 'A'               AND    IM.ISIN_OID            = ISNS.OBJID               ");  
		queryBuilder.append("              AND  SA.RECORD_STATUS   = 'A'               AND    IM.MIC_OID             = MCS.OBJID                ");  
		queryBuilder.append("              AND  INVS.RECORD_STATUS = 'A'               AND    DB.ADD_DEF_CODE_OID    = SAD.OBJID                ");  
	    queryBuilder.append("              AND  DL.PL_LIST_OID IS NULL                 AND    DB.AMOUNT > 0                                     "); 
	    queryBuilder.append("              AND  NVL (DI.DIST_REMOVAL_FLAG,'X') != 'T'                                                           ");
	    
        
    	if (StringUtils.isNotBlank(startDate) && StringUtils.isNotBlank(endDate)) {
    		queryBuilder.append(" AND TRUNC(DI.CREATION_DATE) BETWEEN TO_DATE(?, 'YYYYMMDD') AND TO_DATE(?, 'YYYYMMDD') ");
    		spOut.put(PARAM_KEY_PARAMS, spOut.getSize(PARAM_KEY_PARAMS), "-1", startDate);
    		spOut.put(PARAM_KEY_PARAMS, spOut.getSize(PARAM_KEY_PARAMS), "-1", endDate);
    	}

		if (StringUtils.isNotBlank(detClassCode)) {
			queryBuilder.append(" AND ISNS.DET_CLASS_CODE = ? ");
			spOut.put(PARAM_KEY_PARAMS, spOut.getSize(PARAM_KEY_PARAMS), "-1", detClassCode);
		}
		
		if (StringUtils.isNotBlank(registryNo)) {
			queryBuilder.append(" AND INVS.REGISTRY_NO = ? ");
			spOut.put(PARAM_KEY_PARAMS, spOut.getSize(PARAM_KEY_PARAMS), "-1", registryNo);
		}
		
		if (StringUtils.isNotBlank(mbrId)) {
			queryBuilder.append(" AND MBR_ID = ? ");
			spOut.put(PARAM_KEY_PARAMS, spOut.getSize(PARAM_KEY_PARAMS), "-1", mbrId);
		}
		
		if (StringUtils.isNotBlank(accNo)) {
			queryBuilder.append(" AND AIM.MBR_ACC_NO  = ? ");
			spOut.put(PARAM_KEY_PARAMS, spOut.getSize(PARAM_KEY_PARAMS), "-1", accNo);
		}
		
		if (StringUtils.isNotBlank(fileNo)) {
			queryBuilder.append(" AND DI.FILE_NO = ? ");
			spOut.put(PARAM_KEY_PARAMS, spOut.getSize(PARAM_KEY_PARAMS), "-1", fileNo);
		}
		
		if (StringUtils.isNotBlank(executiveOffice)) {
			queryBuilder.append(" AND DI.EXECUTIVE_OFFICE = ? ");
			spOut.put(PARAM_KEY_PARAMS, spOut.getSize(PARAM_KEY_PARAMS), "-1", executiveOffice);
		}
		
		if (StringUtils.isNotBlank(taxOffice)) {
			queryBuilder.append(" AND DI.TAX_OFFICE = ? ");
			spOut.put(PARAM_KEY_PARAMS, spOut.getSize(PARAM_KEY_PARAMS), "-1", taxOffice);
		}
		
		if (StringUtils.isNotBlank(name)) {
			queryBuilder.append(" AND INVS.FIRST_NAME = ? ");
			spOut.put(PARAM_KEY_PARAMS, spOut.getSize(PARAM_KEY_PARAMS), "-1", name);
		}

		if (StringUtils.isNotBlank(surname)) {
			queryBuilder.append(" AND INVS.LAST_NAME = ? ");
			spOut.put(PARAM_KEY_PARAMS, spOut.getSize(PARAM_KEY_PARAMS), "-1", surname);
		}
		
		if (StringUtils.isNotBlank(title)) {
			queryBuilder.append(" AND INVS.TITLE = ? ");
			spOut.put(PARAM_KEY_PARAMS, spOut.getSize(PARAM_KEY_PARAMS), "-1", title);
		}
		
		if (StringUtils.isNotBlank(isin)) {
			queryBuilder.append(" AND ISNS.ISIN = ? ");
			spOut.put(PARAM_KEY_PARAMS, spOut.getSize(PARAM_KEY_PARAMS), "-1", isin);
		}

		if (StringUtils.isNotBlank(mic)) {
			queryBuilder.append(" AND MCS.MIC = ? ");
			spOut.put(PARAM_KEY_PARAMS, spOut.getSize(PARAM_KEY_PARAMS), "-1", mic);
		}
		
		if (StringUtils.isNotBlank(addDefCode)) {
			queryBuilder.append(" AND SAD.ADD_DEF_CODE = ? ");
			spOut.put(PARAM_KEY_PARAMS, spOut.getSize(PARAM_KEY_PARAMS), "-1", addDefCode);
		}
		
		if (StringUtils.isNotBlank(description)) {
			queryBuilder.append(" AND DI.DIST_DESC = ? ");
			spOut.put(PARAM_KEY_PARAMS, spOut.getSize(PARAM_KEY_PARAMS), "-1", description);
		}
	    
		if (!distRmvFlag.equals("")) {
			if (distRmvFlag.equals("K")) {
				queryBuilder.append("  AND (DI.DIST_REMOVAL_FLAG = ? OR DI.DIST_REMOVAL_FLAG IS NULL) ");
				spOut.put("PARAMS", spOut.getSize(PARAM_KEY_PARAMS), "-1", distRmvFlag);
			}
			else if (distRmvFlag.equals("T")) {
				queryBuilder.append(" AND DI.DIST_REMOVAL_FLAG = ? ");
				spOut.put("PARAMS", spOut.getSize(PARAM_KEY_PARAMS), "-1", distRmvFlag);
			}
		}
	    
		queryBuilder.append("     )                                                                                      ");
		queryBuilder.append("   GROUP BY  USERCODE,      BILDIREN_KURUM,         KIYMET_TURU,         ISIN,              ");  
		queryBuilder.append("             ISLEM_TURU,    BILDIREN_KURUM_KODU,    UYE,                 EK_TANIM,          ");  
		queryBuilder.append("             SICIL,         BILDIRIM_TARIHI,        UYE_HESAP,           ISIN_CODE,         ");  
		queryBuilder.append("             AD,            DOSYA_NO,               ALT_HESAP,           ISTIRAK_DURUMU,    ");  
		queryBuilder.append("             SOYAD,         HACIZ_TUTARI,           ALT_HESAP_DESC,      DI_CREATION_DATE,  ");  
		queryBuilder.append("             UNVAN,         ACIKLAMA,               MIC                                     ");
		queryBuilder.append("  )                                                                                         ");
		
    	
		if (StringUtils.isNotBlank(processType)) {
			queryBuilder.append(" WHERE ISLEM_TURU = ? ");
			spOut.put(PARAM_KEY_PARAMS, spOut.getSize(PARAM_KEY_PARAMS), "-1", processType);
		}
		
		queryBuilder.append("   ORDER BY  4, 11, 12, 13, 16, 18  ");                           	                                                                                                    
 		                              	
		spOut.put(PARAM_KEY_SQL_STR, queryBuilder.toString());

		return spOut;              	
	}
}