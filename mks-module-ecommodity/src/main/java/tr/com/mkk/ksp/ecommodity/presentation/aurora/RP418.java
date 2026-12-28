package tr.com.mkk.ksp.ecommodity.presentation.aurora;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_END_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FROM;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INST_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PARAMS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REGISTRY_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SQL_STR;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_START_DATE;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.ecommodity.internal.USConstants;

public class RP418 extends AbstractReport {

	@Override
	public SP generateSQLString(CSBag bagIn) throws Exception {

		SP spOut = new SP();

		String startDate 				= bagIn.get(PARAM_KEY_START_DATE).toString();
		String endDate 					= bagIn.get(PARAM_KEY_END_DATE).toString();
		String memberCode 				= bagIn.get(PARAM_KEY_MEMBER_CODE).toString();
		String registryNo 				= bagIn.get(PARAM_KEY_REGISTRY_NO).toString();
		String accNo 					= bagIn.get(PARAM_KEY_ACC_NO).toString();
		String isin 					= bagIn.get(PARAM_KEY_ISIN).toString();
		String instCode		 			= bagIn.get(PARAM_KEY_INST_CODE).toString();
		boolean isZipReport 			= bagIn.existsBagKey(PARAM_KEY_FROM) && bagIn.get(PARAM_KEY_FROM).toBoolean();
		
		validate(registryNo, accNo, instCode, memberCode, startDate, endDate, isZipReport);
		
		int index = 0;
		
		StringBuilder queryBuilder = new StringBuilder();
		
		queryBuilder.append(" /* RP418 Depo Gün Sayısı Detayında Hareket Raporu */                                                              ");	
		queryBuilder.append("   SELECT HAREKET_TARIHI,                                                                                          ");
		queryBuilder.append("          HAREKET_SAATI,                                                                                           ");
		queryBuilder.append("          GONDEREN_UYE_KODU,                                                                                       ");
		queryBuilder.append("          GONDEREN_HESAP_NO,                                                                                       ");
		queryBuilder.append("          GONDEREN_ALT_HESAP,                                                                                      ");
		queryBuilder.append("          ALAN_UYE_KODU,                                                                                           ");
		queryBuilder.append("          ALAN_HESAP_NO,                                                                                           ");
		queryBuilder.append("          ALAN_ALT_HESAP,                                                                                          ");
		queryBuilder.append("          MIC,                                                                                                     ");
		queryBuilder.append("          ISIN,                                                                                                    ");
		queryBuilder.append("          EK_TANIM,                                                                                                ");
		queryBuilder.append("          TALIMAT_KODU,                                                                                            ");
		queryBuilder.append("          TALIMAT_ACIKLAMASI,                                                                                      ");
		queryBuilder.append("          TALIMAT_ID,                                                                                              ");
		queryBuilder.append("          TALIMAT_MIKTARI,                                                                                         ");
		queryBuilder.append("          HAREKET_MIKTARI,                                                                                         ");
		queryBuilder.append("          ELUS_DEPO_GUN_SAYISI,                                                                                    ");
		queryBuilder.append("          DECODE (TALIMAT_KODU, 'RTSAT', PL_REF,   'RTSAI', PL_REF,    REHIN_REFERANS_NO) REHIN_REFERANS_NO,       ");
		queryBuilder.append("          DECODE (TALIMAT_KODU, 'RTSAT', PL_REASON,'RTSAI', PL_REASON, REHIN_NEDENI     ) REHIN_NEDENI,            ");
		queryBuilder.append("          GONDEREN_KULLANICI_KODU,                                                                                 ");
		queryBuilder.append("          GONDEREN_KULLANICI_ADI,                                                                                  ");
		queryBuilder.append("          GONDEREN_KULLANICI_SOYADI,                                                                               ");		
		queryBuilder.append("          DEPOLAMA_BASLANGIC_TARIHI                                                                                ");
		queryBuilder.append("     FROM (                                                                                                        ");
		queryBuilder.append("            SELECT TO_CHAR(T.TRANSACTION_DATE, 'dd/mm/yyyy')                           HAREKET_TARIHI,             ");
		queryBuilder.append("                   TO_CHAR(TO_DATE(T.TRANSACTION_TIME, 'hh24:mi:ss'),'hh24:mi:ss')     HAREKET_SAATI,              ");
		queryBuilder.append("                   FM.MBR_ID                                                           GONDEREN_UYE_KODU,          ");
		queryBuilder.append("                   FAIM.MBR_ACC_NO                                                     GONDEREN_HESAP_NO,          ");
		queryBuilder.append("                   FSA.SUB_ACC_CODE                                                    GONDEREN_ALT_HESAP,         ");
		queryBuilder.append("                   TM.MBR_ID                                                           ALAN_UYE_KODU,              ");
		queryBuilder.append("                   TAIM.MBR_ACC_NO                                                     ALAN_HESAP_NO,              ");
		queryBuilder.append("                   TSA.SUB_ACC_CODE                                                    ALAN_ALT_HESAP,             ");
		queryBuilder.append("                   MIC.MIC                                                             MIC,                        ");
		queryBuilder.append("                   I.ISIN                                                              ISIN,                       ");
		queryBuilder.append("                   SAD.ADD_DEF_CODE                                                    EK_TANIM,                   ");
		queryBuilder.append("                   IC.INST_CODE                                                        TALIMAT_KODU,               ");
		queryBuilder.append("                   IC.INST_CODE_DESC                                                   TALIMAT_ACIKLAMASI,         ");
		queryBuilder.append("                   INS.INST_ID                                                         TALIMAT_ID,                 ");
		queryBuilder.append("                   INS.AMOUNT                                                          TALIMAT_MIKTARI,            ");
		queryBuilder.append("                   BE.AMOUNT                                                           HAREKET_MIKTARI,            ");
		queryBuilder.append("                   BE.OP_DATE - BE.BAL_DATE + 1                                        ELUS_DEPO_GUN_SAYISI,       ");
		queryBuilder.append("                   PE.PL_CONTRACTNO                                                    REHIN_REFERANS_NO,          ");
		
		queryBuilder.append(getCommonDecodePlReason());
		
		queryBuilder.append("                                                                                       REHIN_NEDENI,               ");		
		queryBuilder.append("                   PL.PL_CONTRACTNO                                                    PL_REF,                     ");
		
		queryBuilder.append(getCommonDecodePlReason());

		queryBuilder.append("                                                                                       PL_REASON,                  ");
		queryBuilder.append("                   MU.MBR_USERCODE                                                     GONDEREN_KULLANICI_KODU,    ");
		queryBuilder.append("                   MU.FIRST_NAME                                                       GONDEREN_KULLANICI_ADI,     ");
		queryBuilder.append("                   MU.LAST_NAME                                                        GONDEREN_KULLANICI_SOYADI,  ");		
		queryBuilder.append("                   TO_CHAR(BE.BAL_DATE, 'dd/mm/yyyy')                                  DEPOLAMA_BASLANGIC_TARIHI   ");
		queryBuilder.append("              FROM INSTRUCTIONS                     INS,                                                           ");
		queryBuilder.append("                   TRANSACTIONS                     T,                                                             ");
		queryBuilder.append("                   ELUS_ISIN_BALANCE_ENTRIES        BE,                                                            ");
		queryBuilder.append("                   PL_ENTRIES                       PE,                                                            ");
		queryBuilder.append("                   MESSAGES                         MES,                                                           ");
		queryBuilder.append("                   MBR_USERS                        MU,                                                            ");
		queryBuilder.append("                   MEMBERS                          FM,                                                            ");
		queryBuilder.append("                   ACCS_IN_MBRS                     FAIM,                                                          ");
		queryBuilder.append("                   SUB_ACCOUNTS                     FSA,                                                           ");
		queryBuilder.append("                   MEMBERS                          TM,                                                            ");
		queryBuilder.append("                   ACCS_IN_MBRS                     TAIM,                                                          ");
		queryBuilder.append("                   SUB_ACCOUNTS                     TSA,                                                           ");
		queryBuilder.append("                   ISINS                            I,                                                             ");
		queryBuilder.append("                   ISINS_MICS                       IM,                                                            ");
		queryBuilder.append("                   MICS                             MIC,                                                           ");
		queryBuilder.append("                   SEC_ADDITIONAL_DEFS              SAD,                                                           ");
		queryBuilder.append("                   INST_CODES                       IC,                                                            ");
		queryBuilder.append("                   ACCOUNT_IDENTITIES               FAI,                                                           ");
		queryBuilder.append("                   INVESTORS                        FINV,                                                          ");
		queryBuilder.append("                   PL_SALES_ENTRIES                 PSE,                                                           ");
		queryBuilder.append("                   PL_LIST                          PL                                                             ");                                                     
		queryBuilder.append("             WHERE INS.OBJID                        = T.INST_OID                                                   ");
		queryBuilder.append("               AND BE.INST_OID                      = INS.OBJID                                                    ");		
		queryBuilder.append("               AND PE.INST_OID                  (+) = INS.OBJID                                                    ");
		queryBuilder.append("               AND INS.FROM_MBR_ID_OID              = FM.OBJID                                                     ");
		queryBuilder.append("               AND INS.FROM_CSD_ACC_ID_OID          = FAIM.CSD_ACC_ID_OID                                          ");
		queryBuilder.append("               AND INS.FROM_SUB_ACC_CODE_OID        = FSA.OBJID                                                    ");
		queryBuilder.append("               AND INS.TO_MBR_ID_OID                = TM.OBJID                (+)                                  ");
		queryBuilder.append("               AND INS.TO_CSD_ACC_ID_OID            = TAIM.CSD_ACC_ID_OID     (+)                                  ");
		queryBuilder.append("               AND INS.TO_SUB_ACC_CODE_OID          = TSA.OBJID                                                    ");
		queryBuilder.append("               AND INS.ISIN_MIC_OID                 = IM.OBJID                                                     ");
		queryBuilder.append("               AND IM.ISIN_OID                      = I.OBJID                                                      ");
		queryBuilder.append("               AND IM.MIC_OID                       = MIC.OBJID                                                    ");
		queryBuilder.append("               AND INS.ADD_DEF_CODE_OID             = SAD.OBJID                                                    ");
		queryBuilder.append("               AND INS.INST_CODE_OID                = IC.OBJID                                                     ");
		queryBuilder.append("               AND INS.MSG_ID_OID                   = MES.OBJID                                                    ");
		queryBuilder.append("               AND MES.SDR_USERCODE_OID             = MU.OBJID                                                     ");
		queryBuilder.append("               AND FAIM.CSD_ACC_ID_OID              = FAI.CSD_ACC_ID_OID      (+)                                  ");
		queryBuilder.append("               AND FAI.REGISTRY_NO_OID              = FINV.OBJID              (+)                                  ");
		queryBuilder.append("               AND INS.MSG_ID_OID                   = PSE.MSG_ID_OID          (+)                                  ");
		queryBuilder.append("               AND INS.MSG_SEQ_NO                   = PSE.MSG_SEQ_NO          (+)                                  ");  
		queryBuilder.append("               AND PSE.PL_LIST_OID                  = PL.OBJID                (+)                                  ");
		                                                                                                                                        
		if(StringUtils.isNotEmpty(memberCode) && StringUtils.isEmpty(accNo)) {                                                                  
			queryBuilder.append("           AND FM.MBR_ID (+) = ?                                                                               ");
			spOut.put(PARAM_KEY_PARAMS, index++, "-1", memberCode);                                                                             
		}                                                                                                                                       
		                                                                                                                                        
		if(StringUtils.isNotEmpty(memberCode) && StringUtils.isNotEmpty(accNo)) {                                                               
			queryBuilder.append("           AND (FM.MBR_ID = ? AND FAIM.MBR_ACC_NO = ?)                                                         ");	
			spOut.put(PARAM_KEY_PARAMS, index++, "-1", memberCode);                                                                             
			spOut.put(PARAM_KEY_PARAMS, index++, "-1", accNo);                                                                                  
		}                                                                                                                                       
		                                                                                                                                        
		if(StringUtils.isNotEmpty(registryNo)) {                                                                                                
			queryBuilder.append("           AND FINV.REGISTRY_NO (+) = ?                                                                        ");
			spOut.put(PARAM_KEY_PARAMS, index++, "-1", registryNo);                                                                             
		}                                                                                                                                       
		                                                                                                                                        
		if(StringUtils.isNotEmpty(isin)) {                                                                                                      
			queryBuilder.append("           AND I.ISIN = ?                                                                                      ");
			spOut.put(PARAM_KEY_PARAMS, index++, "-1", isin);			                                                                        
		}                                                                                                                                       
			                                                                                                                                    
		if(StringUtils.isNotEmpty(instCode)) {                                                                                                  
			queryBuilder.append("           AND IC.INST_CODE = ?                                                                                ");
			spOut.put(PARAM_KEY_PARAMS, index++, "-1", instCode);                                                                               
		}                                                                                                                                       
		                                                                                                                                        
		queryBuilder.append("               AND BE.OP_DATE BETWEEN TO_DATE (?, 'YYYYMMDD') AND TO_DATE (?, 'YYYYMMDD')                          ");
		spOut.put(PARAM_KEY_PARAMS, 	index++, "-1", startDate);                                                                              
		spOut.put(PARAM_KEY_PARAMS, 	index++, "-1", endDate);                                                                                
		                                                                                                                                        
		queryBuilder.append("               AND INS.RECORD_STATUS                = 'A'                                                          ");		
		queryBuilder.append("               AND T.RECORD_STATUS                  = 'A'                                                          ");
		queryBuilder.append("               AND BE.RECORD_STATUS                 = 'A'                                                          ");
		queryBuilder.append("               AND PE.RECORD_STATUS             (+) = 'A'                                                          ");
		queryBuilder.append("               AND MES.RECORD_STATUS                = 'A'                                                          ");
		queryBuilder.append("               AND MU.RECORD_STATUS                 = 'A'                                                          ");		
		queryBuilder.append("               AND FM.RECORD_STATUS                 = 'A'                                                          ");		
		queryBuilder.append("               AND FAIM.RECORD_STATUS               = 'A'                                                          ");		
		queryBuilder.append("               AND FSA.RECORD_STATUS                = 'A'                                                          ");		
		queryBuilder.append("               AND TM.RECORD_STATUS             (+) = 'A'                                                          ");		
		queryBuilder.append("               AND TAIM.RECORD_STATUS           (+) = 'A'                                                          ");		
		queryBuilder.append("               AND TSA.RECORD_STATUS                = 'A'                                                          ");		
		queryBuilder.append("               AND I.RECORD_STATUS                  = 'A'                                                          ");		
		queryBuilder.append("               AND IM.RECORD_STATUS                 = 'A'                                                          ");		
		queryBuilder.append("               AND MIC.RECORD_STATUS                = 'A'                                                          ");		
		queryBuilder.append("               AND SAD.RECORD_STATUS                = 'A'                                                          ");		
		queryBuilder.append("               AND IC.RECORD_STATUS                 = 'A'                                                          ");		
		queryBuilder.append("               AND FAI.RECORD_STATUS            (+) = 'A'                                                          ");		
		queryBuilder.append("               AND FINV.RECORD_STATUS           (+) = 'A'                                                          ");
		queryBuilder.append("               AND PSE.RECORD_STATUS            (+) = 'A'                                                          ");
		                                                                                                                                        
		queryBuilder.append("         UNION ALL                                                                                                 ");	
                                                                                                                                                
		queryBuilder.append("            SELECT TO_CHAR(T.TRANSACTION_DATE, 'dd/mm/yyyy')                           HAREKET_TARIHI,             ");
		queryBuilder.append("                   TO_CHAR(TO_DATE(T.TRANSACTION_TIME, 'hh24:mi:ss'),'hh24:mi:ss')     HAREKET_SAATI,              ");
		queryBuilder.append("                   FM.MBR_ID                                                           GONDEREN_UYE_KODU,          ");
		queryBuilder.append("                   FAIM.MBR_ACC_NO                                                     GONDEREN_HESAP_NO,          ");
		queryBuilder.append("                   FSA.SUB_ACC_CODE                                                    GONDEREN_ALT_HESAP,         ");
		queryBuilder.append("                   TM.MBR_ID                                                           ALAN_UYE_KODU,              ");
		queryBuilder.append("                   TAIM.MBR_ACC_NO                                                     ALAN_HESAP_NO,              ");
		queryBuilder.append("                   TSA.SUB_ACC_CODE                                                    ALAN_ALT_HESAP,             ");
		queryBuilder.append("                   MIC.MIC                                                             MIC,                        ");
		queryBuilder.append("                   I.ISIN                                                              ISIN,                       ");
		queryBuilder.append("                   SAD.ADD_DEF_CODE                                                    EK_TANIM,                   ");
		queryBuilder.append("                   IC.INST_CODE                                                        TALIMAT_KODU,               ");
		queryBuilder.append("                   IC.INST_CODE_DESC                                                   TALIMAT_ACIKLAMASI,         ");
		queryBuilder.append("                   INS.INST_ID                                                         TALIMAT_ID,                 ");
		queryBuilder.append("                   INS.AMOUNT                                                          TALIMAT_MIKTARI,            ");
		queryBuilder.append("                   BE.AMOUNT                                                           HAREKET_MIKTARI,            ");
		queryBuilder.append("                   BE.OP_DATE - BE.BAL_DATE + 1                                        ELUS_DEPO_GUN_SAYISI,       ");
		queryBuilder.append("                   PE.PL_CONTRACTNO                                                    REHIN_REFERANS_NO,          ");
		
		queryBuilder.append(getCommonDecodePlReason());

		queryBuilder.append("                                                                                       REHIN_NEDENI,               ");
		queryBuilder.append("                   PL.PL_CONTRACTNO                                                    PL_REF,                     ");
		
		queryBuilder.append(getCommonDecodePlReason());

		queryBuilder.append("                                                                                       PL_REASON,                  ");
		queryBuilder.append("                   MU.MBR_USERCODE                                                     GONDEREN_KULLANICI_KODU,    ");
		queryBuilder.append("                   MU.FIRST_NAME                                                       GONDEREN_KULLANICI_ADI,     ");
		queryBuilder.append("                   MU.LAST_NAME                                                        GONDEREN_KULLANICI_SOYADI,  ");		
		queryBuilder.append("                   TO_CHAR(BE.BAL_DATE, 'dd/mm/yyyy')                                  DEPOLAMA_BASLANGIC_TARIHI   ");
		queryBuilder.append("              FROM INSTRUCTIONS                     INS,                                                           ");
		queryBuilder.append("                   TRANSACTIONS                     T,                                                             ");
		queryBuilder.append("                   ELUS_ISIN_BALANCE_ENTRIES        BE,                                                            ");
		queryBuilder.append("                   PL_ENTRIES                       PE,                                                            ");
		queryBuilder.append("                   MESSAGES                         MES,                                                           ");
		queryBuilder.append("                   MBR_USERS                        MU,                                                            ");
		queryBuilder.append("                   MEMBERS                          FM,                                                            ");
		queryBuilder.append("                   ACCS_IN_MBRS                     FAIM,                                                          ");
		queryBuilder.append("                   SUB_ACCOUNTS                     FSA,                                                           ");
		queryBuilder.append("                   MEMBERS                          TM,                                                            ");
		queryBuilder.append("                   ACCS_IN_MBRS                     TAIM,                                                          ");
		queryBuilder.append("                   SUB_ACCOUNTS                     TSA,                                                           ");
		queryBuilder.append("                   ISINS                            I,                                                             ");
		queryBuilder.append("                   ISINS_MICS                       IM,                                                            ");
		queryBuilder.append("                   MICS                             MIC,                                                           ");
		queryBuilder.append("                   SEC_ADDITIONAL_DEFS              SAD,                                                           ");
		queryBuilder.append("                   INST_CODES                       IC,                                                            ");
		queryBuilder.append("                   ACCOUNT_IDENTITIES               TAI,                                                           ");
		queryBuilder.append("                   INVESTORS                        TINV,                                                           ");
		queryBuilder.append("                   PL_SALES_ENTRIES                 PSE,                                                           ");
		queryBuilder.append("                   PL_LIST                          PL                                                             ");
		queryBuilder.append("             WHERE INS.OBJID                        = T.INST_OID                                                   ");
		queryBuilder.append("               AND BE.INST_OID                      = INS.OBJID                                                    ");		
		queryBuilder.append("               AND PE.INST_OID                  (+) = INS.OBJID                                                    ");
		queryBuilder.append("               AND INS.FROM_MBR_ID_OID              = FM.OBJID                (+)                                  ");
		queryBuilder.append("               AND INS.FROM_CSD_ACC_ID_OID          = FAIM.CSD_ACC_ID_OID     (+)                                  ");
		queryBuilder.append("               AND INS.FROM_SUB_ACC_CODE_OID        = FSA.OBJID                                                    ");
		queryBuilder.append("               AND INS.TO_MBR_ID_OID                = TM.OBJID                                                     ");
		queryBuilder.append("               AND INS.TO_CSD_ACC_ID_OID            = TAIM.CSD_ACC_ID_OID                                          ");
		queryBuilder.append("               AND INS.TO_SUB_ACC_CODE_OID          = TSA.OBJID                                                    ");
		queryBuilder.append("               AND INS.ISIN_MIC_OID                 = IM.OBJID                                                     ");
		queryBuilder.append("               AND IM.ISIN_OID                      = I.OBJID                                                      ");
		queryBuilder.append("               AND IM.MIC_OID                       = MIC.OBJID                                                    ");
		queryBuilder.append("               AND INS.ADD_DEF_CODE_OID             = SAD.OBJID                                                    ");
		queryBuilder.append("               AND INS.INST_CODE_OID                = IC.OBJID                                                     ");
		queryBuilder.append("               AND INS.MSG_ID_OID                   = MES.OBJID                                                    ");
		queryBuilder.append("               AND MES.SDR_USERCODE_OID             = MU.OBJID                                                     ");
		queryBuilder.append("               AND TAIM.CSD_ACC_ID_OID              = TAI.CSD_ACC_ID_OID      (+)                                  ");
		queryBuilder.append("               AND TAI.REGISTRY_NO_OID              = TINV.OBJID              (+)                                  ");
		queryBuilder.append("               AND INS.MSG_ID_OID                   = PSE.MSG_ID_OID          (+)                                  ");
		queryBuilder.append("               AND INS.MSG_SEQ_NO                   = PSE.MSG_SEQ_NO          (+)                                  ");     
		queryBuilder.append("               AND PSE.PL_LIST_OID                  = PL.OBJID                (+)                                  ");                                   
		                                                                                                                                        
		if(StringUtils.isNotEmpty(memberCode) && StringUtils.isEmpty(accNo)) {                                                                  
			queryBuilder.append("           AND TM.MBR_ID (+) = ?                                                                               ");
			spOut.put(PARAM_KEY_PARAMS, index++, "-1", memberCode);                                                                             
		}                                                                                                                                       
		                                                                                                                                        
		if(StringUtils.isNotEmpty(memberCode) && StringUtils.isNotEmpty(accNo)) {                                                               
			queryBuilder.append("           AND (TM.MBR_ID = ? AND TAIM.MBR_ACC_NO = ?)                                                         ");	
			spOut.put(PARAM_KEY_PARAMS, index++, "-1", memberCode);                                                                             
			spOut.put(PARAM_KEY_PARAMS, index++, "-1", accNo);                                                                                  
		}                                                                                                                                       
		                                                                                                                                        
		if(StringUtils.isNotEmpty(registryNo)) {                                                                                                
			queryBuilder.append("           AND TINV.REGISTRY_NO (+) = ?                                                                        ");
			spOut.put(PARAM_KEY_PARAMS, index++, "-1", registryNo);                                                                             
		}                                                                                                                                       
		                                                                                                                                        
		if(StringUtils.isNotEmpty(isin)) {                                                                                                      
			queryBuilder.append("           AND I.ISIN = ?                                                                                      ");
			spOut.put(PARAM_KEY_PARAMS, index++, "-1", isin);			                                                                        
		}                                                                                                                                       
			                                                                                                                                    
		if(StringUtils.isNotEmpty(instCode)) {                                                                                                  
			queryBuilder.append("           AND IC.INST_CODE = ?                                                                                ");
			spOut.put(PARAM_KEY_PARAMS, index++, "-1", instCode);                                                                               
		}                                                                                                                                       
		                                                                                                                                        
		queryBuilder.append("               AND BE.OP_DATE BETWEEN TO_DATE (?, 'YYYYMMDD') AND TO_DATE (?, 'YYYYMMDD')                          ");
		spOut.put(PARAM_KEY_PARAMS, 	index++, "-1", startDate);                                                                              
		spOut.put(PARAM_KEY_PARAMS, 	index, 	 "-1", endDate);                                                                                
		                                                                                                                                        
		queryBuilder.append("               AND INS.RECORD_STATUS                = 'A'                                                          ");		
		queryBuilder.append("               AND T.RECORD_STATUS                  = 'A'                                                          ");
		queryBuilder.append("               AND BE.RECORD_STATUS                 = 'A'                                                          ");
		queryBuilder.append("               AND PE.RECORD_STATUS             (+) = 'A'                                                          ");
		queryBuilder.append("               AND MES.RECORD_STATUS                = 'A'                                                          ");
		queryBuilder.append("               AND MU.RECORD_STATUS                 = 'A'                                                          ");		
		queryBuilder.append("               AND FM.RECORD_STATUS             (+) = 'A'                                                          ");		
		queryBuilder.append("               AND FAIM.RECORD_STATUS           (+) = 'A'                                                          ");		
		queryBuilder.append("               AND FSA.RECORD_STATUS                = 'A'                                                          ");		
		queryBuilder.append("               AND TM.RECORD_STATUS                 = 'A'                                                          ");		
		queryBuilder.append("               AND TAIM.RECORD_STATUS               = 'A'                                                          ");		
		queryBuilder.append("               AND TSA.RECORD_STATUS                = 'A'                                                          ");		
		queryBuilder.append("               AND I.RECORD_STATUS                  = 'A'                                                          ");		
		queryBuilder.append("               AND IM.RECORD_STATUS                 = 'A'                                                          ");		
		queryBuilder.append("               AND MIC.RECORD_STATUS                = 'A'                                                          ");		
		queryBuilder.append("               AND SAD.RECORD_STATUS                = 'A'                                                          ");		
		queryBuilder.append("               AND IC.RECORD_STATUS                 = 'A'                                                          ");		
		queryBuilder.append("               AND TAI.RECORD_STATUS            (+) = 'A'                                                          ");		
		queryBuilder.append("               AND TINV.RECORD_STATUS           (+) = 'A'                                                          ");
		queryBuilder.append("               AND PSE.RECORD_STATUS            (+) = 'A'                                                          ");
		queryBuilder.append("          )                                                                                                        ");
		queryBuilder.append(" GROUP BY HAREKET_TARIHI,                                                                                          ");
		queryBuilder.append("          HAREKET_SAATI,                                                                                           ");
		queryBuilder.append("          GONDEREN_UYE_KODU,                                                                                       ");
		queryBuilder.append("          GONDEREN_HESAP_NO,                                                                                       ");
		queryBuilder.append("          GONDEREN_ALT_HESAP,                                                                                      ");
		queryBuilder.append("          ALAN_UYE_KODU,                                                                                           ");
		queryBuilder.append("          ALAN_HESAP_NO,                                                                                           ");
		queryBuilder.append("          ALAN_ALT_HESAP,                                                                                          ");
		queryBuilder.append("          MIC,                                                                                                     ");
		queryBuilder.append("          ISIN,                                                                                                    ");
		queryBuilder.append("          EK_TANIM,                                                                                                ");
		queryBuilder.append("          TALIMAT_KODU,                                                                                            ");
		queryBuilder.append("          TALIMAT_ACIKLAMASI,                                                                                      ");
		queryBuilder.append("          TALIMAT_ID,                                                                                              ");
		queryBuilder.append("          TALIMAT_MIKTARI,                                                                                         ");
		queryBuilder.append("          HAREKET_MIKTARI,                                                                                         ");
		queryBuilder.append("          ELUS_DEPO_GUN_SAYISI,                                                                                    ");
		queryBuilder.append("          DECODE (TALIMAT_KODU, 'RTSAT', PL_REF,    'RTSAI', PL_REF,    REHIN_REFERANS_NO),                        ");
		queryBuilder.append("          DECODE (TALIMAT_KODU, 'RTSAT', PL_REASON, 'RTSAI', PL_REASON, REHIN_NEDENI),                             ");
		queryBuilder.append("          GONDEREN_KULLANICI_KODU,                                                                                 ");
		queryBuilder.append("          GONDEREN_KULLANICI_ADI,                                                                                  ");
		queryBuilder.append("          GONDEREN_KULLANICI_SOYADI,                                                                               ");		
		queryBuilder.append("          DEPOLAMA_BASLANGIC_TARIHI                                                                                ");
        queryBuilder.append(" ORDER BY TALIMAT_ID, HAREKET_SAATI                                                                                ");

		spOut.put(PARAM_KEY_SQL_STR, queryBuilder.toString());
		
		return spOut;
	}
		
	private static void validate(String registryNo, String accNo, String instCode, String memberCode, String startDate, String endDate, boolean isZipReport) throws CSException {
		try {
			validateStartAndEndDate(startDate, endDate, isZipReport);
			
			if(StringUtils.isEmpty(memberCode))
				ExceptionHandler.throwCSException("Üye kodu bilgisi boş geçilemez.");
				
			if(StringUtils.isEmpty(registryNo) && StringUtils.isEmpty(accNo) && StringUtils.isEmpty(instCode))
				ExceptionHandler.throwCSException("Hesap, Sicil veya Talimat bilgisi boş geçilemez.");
		}
		catch (Exception e) {
			ExceptionHandler.throwCSException(e);
		}
	}

	
	private static void validateStartAndEndDate(String startDate, String endDate, boolean isZipReport) throws CSException {
		try {
			if(StringUtils.isEmpty(startDate) || StringUtils.isEmpty(endDate))
				ExceptionHandler.throwCSException("Sorgu başlangıç ve bitiş tarihleri boş geçilemez.");
			
			if(MKKDateTimeUtil.isBeforeDate(new MKKDateTime(endDate), new MKKDateTime(startDate)))
				ExceptionHandler.throwCSException("Bitiş tarihi başlangıç tarihinden büyük olmalıdır.");
			
			int totalDays = MKKDateTimeUtil.getTotalDaysBetweenTwoDate(new MKKDateTime(startDate), new MKKDateTime(endDate));

			int dayCount = 0;
			if(isZipReport) {
				dayCount = Integer.parseInt(CacheUtil.getGeneralParamValue(USConstants.GENERAL_PARAM_RP418_ZIP_REPORT_DAYS_BETWEEN_TWO_DATE, "365"));
				
				if(totalDays > dayCount)
					ExceptionHandler.throwCSException("Başlangıç ve Bitiş tarihleri arasında maksimum 365 gün(1 yıl) olmalıdır.");				
			}
			else {
				dayCount = Integer.parseInt(CacheUtil.getGeneralParamValue(USConstants.GENERAL_PARAM_RP418_SCREEN_REPORT_DAYS_BETWEEN_TWO_DATE, "7"));
				
				if(totalDays > dayCount)
					ExceptionHandler.throwCSException("Başlangıç ve Bitiş tarihleri arasında maksimum 7 gün(1 hafta) olmalıdır.");
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwCSException(e);
		}
	}
	
	private String getCommonDecodePlReason() {
		StringBuilder queryBuilder = new StringBuilder();
		
		queryBuilder.append("                   DECODE                                                                                          ");
		queryBuilder.append("                        (                                                                                          ");
		queryBuilder.append("                           PE.PL_REASON,                                                                           ");
		queryBuilder.append("                                '0', 'KREDİLİ ALIM',                                                               ");
		queryBuilder.append("                                '1', 'ÖZ KAYNAK',                                                                  ");
		queryBuilder.append("                                '2', 'GEDAV',                                                                      ");
		queryBuilder.append("                                '3', 'DİĞER',                                                                      ");
		queryBuilder.append("                                'M', 'MKK',                                                                        ");
		queryBuilder.append("                                'B', 'BPP',                                                                        ");
		queryBuilder.append("                                'O', 'OHSP',                                                                       ");
		queryBuilder.append("                                'V', 'VOB',                                                                        ");
		queryBuilder.append("                                'I', 'IVP',                                                                        ");
		queryBuilder.append("                                'P', 'IVPGF',                                                                      ");
		queryBuilder.append("                                'H', 'Pay Piyasası İşlemleri',                                                     ");
		queryBuilder.append("                                'T', 'BAP',                                                                        ");
		queryBuilder.append("                                'K', 'KMTP',                                                                       ");
		queryBuilder.append("                                'F', 'Tefas',                                                                      ");
		queryBuilder.append("                                'S', 'SWAP',                                                                       ");
		queryBuilder.append("                                'G', 'SWAP GF',                                                                    ");
		queryBuilder.append("                                'C', 'Çek',                                                                        ");
		queryBuilder.append("                                'R', 'TRL',                                                                        ");
		queryBuilder.append("                                'E', 'TGF',                                                                        ");
		queryBuilder.append("                                'Z', 'OTC',                                                                        ");
		queryBuilder.append("                                'D', 'BEP'                                                                         ");
		queryBuilder.append("                        )                                                                                          ");
		
		return queryBuilder.toString();
	}

}
