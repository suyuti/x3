package tr.com.mkk.ksp.ecommodity.report;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DC_FLAG;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_GET_BALANCE_CHECKED;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PARAMS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REPORT_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SETTLEMENT_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SQL_STR;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.report.Reportable;

public class RP423Base implements Reportable {

	private static final String REPORT_NAME = "RP423";
	@Override
	public SP getSqlStringWithParams(SP spin) throws Exception {
		
		SP spOut = new SP();

		String settlementDate = spin.getAsStringNotFound(PARAM_KEY_SETTLEMENT_DATE);
		String mbrId = spin.getAsStringNotFound(PARAM_KEY_MBR_ID);
		String isin = spin.getAsStringNotFound(PARAM_KEY_ISIN);
		String dcFlag = spin.getAsStringNotFound(PARAM_KEY_DC_FLAG);
		boolean getBalanceChecked = spin.existsKey(PARAM_KEY_GET_BALANCE_CHECKED) && 
						(spin.getAsString(PARAM_KEY_GET_BALANCE_CHECKED).equals("1")||
		                 spin.getAsString(PARAM_KEY_GET_BALANCE_CHECKED).equalsIgnoreCase("TRUE"));		

		StringBuilder stringBuilder = new StringBuilder();
		stringBuilder.append("    SELECT     TAKAS_TARIHI,                                                                                                        ");
		stringBuilder.append("               UYE,                                                                                                                 ");
		stringBuilder.append("               ISIN,                                                                                                                ");
		stringBuilder.append("               EK_TANIM,                                                                                                            ");
		stringBuilder.append("               GUN_BASI,                                                                                                            ");
		stringBuilder.append("               KALAN,                                                                                                               ");
		stringBuilder.append("               BORC_ALACAK                                                                                                          ");
		stringBuilder.append("     FROM (    SELECT     TO_CHAR (TAKAS_TARIHI, 'DD/MM/YYYY') TAKAS_TARIHI,                                                        ");
		stringBuilder.append("                          UYE,                                                                                                      ");
		stringBuilder.append("                          ISIN,                                                                                                     ");
		stringBuilder.append("                          EK_TANIM,                                                                                                 ");
		stringBuilder.append("                          SUM (GUN_BASI)                       GUN_BASI,                                                            ");
		stringBuilder.append("                          SUM (KALAN)                          KALAN,                                                               ");
		stringBuilder.append("                          DC_FLAG                              BORC_ALACAK                                                          ");
		stringBuilder.append("               FROM    (SELECT    TRUNC (TNO.SETTLEMENT_DATE)                                     TAKAS_TARIHI,                     ");
		stringBuilder.append("                                  M.MBR_ID                                                        UYE,                              ");
		stringBuilder.append("                                  I.ISIN                                                          ISIN,                             ");
		stringBuilder.append("                                  SAD.ADD_DEF_CODE                                                EK_TANIM,                         ");
		stringBuilder.append("                                  CASE                                                                                              ");
		stringBuilder.append("                                      WHEN SUM (                                                                                    ");
		stringBuilder.append("                                                CASE                                                                                ");
		stringBuilder.append("                                                    WHEN DC_FLAG = 'C' THEN TNO.AMOUNT * (-1)                                       ");
		stringBuilder.append("                                                    ELSE TNO.AMOUNT                                                                 ");
		stringBuilder.append("                                                END) < 0                                                                            ");
		stringBuilder.append("                                      THEN SUM (                                                                                    ");
		stringBuilder.append("                                                CASE                                                                                ");
		stringBuilder.append("                                                    WHEN DC_FLAG = 'C' THEN TNO.AMOUNT * (-1)                                       ");
		stringBuilder.append("                                                    ELSE TNO.AMOUNT                                                                 ");
		stringBuilder.append("                                                END) * (-1)                                                                         ");
		stringBuilder.append("                                      ELSE                                                                                          ");	
		stringBuilder.append("                                           SUM (                                                                                    ");
		stringBuilder.append("                                                CASE                                                                                ");
		stringBuilder.append("                                                    WHEN DC_FLAG = 'C' THEN TNO.AMOUNT * (-1)                                       ");
		stringBuilder.append("                                                    ELSE TNO.AMOUNT                                                                 ");
		stringBuilder.append("                                                END)                                                                                ");
		stringBuilder.append("                                  END GUN_BASI,                                                                                     ");
		stringBuilder.append("                                  CASE                                                                                              ");
		stringBuilder.append("                                      WHEN SUM (                                                                                    ");
		stringBuilder.append("                                                CASE                                                                                ");
		stringBuilder.append("                                                    WHEN DC_FLAG = 'C' THEN TNO.AMOUNT * (-1)                                       ");
		stringBuilder.append("                                                    ELSE TNO.AMOUNT                                                                 ");
		stringBuilder.append("                                                END) < 0                                                                            ");
		stringBuilder.append("                                      THEN SUM (                                                                                    ");
		stringBuilder.append("                                                CASE                                                                                ");
		stringBuilder.append("                                                    WHEN DC_FLAG = 'C' THEN TNO.AMOUNT * (-1)                                       ");
		stringBuilder.append("                                                    ELSE TNO.AMOUNT                                                                 ");
		stringBuilder.append("                                                END) * (-1)                                                                         ");
		stringBuilder.append("                                      ELSE                                                                                          ");	
		stringBuilder.append("                                           SUM (                                                                                    ");
		stringBuilder.append("                                                CASE                                                                                ");
		stringBuilder.append("                                                    WHEN DC_FLAG = 'C' THEN TNO.AMOUNT * (-1)                                       ");
		stringBuilder.append("                                                    ELSE TNO.AMOUNT                                                                 ");
		stringBuilder.append("                                                END)                                                                                ");
		stringBuilder.append("                                  END KALAN,                                                                                        ");
		stringBuilder.append("                                  CASE                                                                                              ");
		stringBuilder.append("                                      WHEN SUM (                                                                                    ");
		stringBuilder.append("                                                CASE                                                                                ");
		stringBuilder.append("                                                    WHEN DC_FLAG = 'C' THEN TNO.AMOUNT * (-1)                                       ");
		stringBuilder.append("                                                    ELSE TNO.AMOUNT                                                                 ");
		stringBuilder.append("                                                END) < 0                                                                            ");
		stringBuilder.append("                                      THEN 'A'                                                                                      ");
		stringBuilder.append("                                      ELSE 'B'                                                                                      ");
		stringBuilder.append("                                  END DC_FLAG                                                                                       ");
		stringBuilder.append("                          FROM    EC_TRADE_ORDERS TNO,                                                                              ");
		stringBuilder.append("                                  MEMBERS          M,                                                                               ");
		stringBuilder.append("                                  ISINS_MICS       IM,                                                                              ");
		stringBuilder.append("                                  ISINS             I,                                                                              ");
		stringBuilder.append("                                  SEC_ADDITIONAL_DEFS SAD                                                                           ");
		stringBuilder.append("                         WHERE    TNO.RECORD_STATUS = 'A'                                                                           ");
		stringBuilder.append("                           AND    TNO.ISIN_MIC_OID = IM.OBJID                                                                       ");
		stringBuilder.append("                           AND    IM.ISIN_OID = I.OBJID                                                                             ");
		stringBuilder.append("                           AND    TNO.ADD_DEF_CODE_OID = SAD.OBJID                                                                  ");
		stringBuilder.append("                           AND    TNO.MBR_ID_OID = M.OBJID                                                                          ");
                                                                                                                                                   
		if (StringUtils.isNotBlank(settlementDate)) {                                                                                              
			stringBuilder.append(" AND     TNO.SETTLEMENT_DATE = TO_DATE (?, 'YYYYMMDD')                                                                          ");
			spOut.put(PARAM_KEY_PARAMS, spOut.getSize(PARAM_KEY_PARAMS), "-1", settlementDate);                                                                  
		}                                                                                                                                                        
                                                                                                                                                                 
		if (StringUtils.isNotBlank(isin)) {                                                                                                                      
			stringBuilder.append("  AND I.ISIN = ?                                                                                                                ");
			spOut.put(PARAM_KEY_PARAMS, spOut.getSize(PARAM_KEY_PARAMS), "-1", isin);                                                                            
		}                                                                                                                                                        
                                                                                                                                                                 
		if (StringUtils.isNotBlank(dcFlag)) {                                                                                                                    
			stringBuilder.append("  AND TNO.DC_FLAG = ?                                                                                                           ");
			spOut.put(PARAM_KEY_PARAMS, spOut.getSize(PARAM_KEY_PARAMS), "-1", dcFlag);                                                                          
		}                                                                                                                                                        
                                                                                                                                                                 
		if (StringUtils.isNotBlank(mbrId)) {                                                                                                                     
			stringBuilder.append("  AND M.MBR_ID= ?                                                                                                               ");
			spOut.put(PARAM_KEY_PARAMS, spOut.getSize(PARAM_KEY_PARAMS), "-1", mbrId);                                                                           
		}                                                                                                                                                        
                                                                                                                                                                 
		stringBuilder.append("                           GROUP BY    M.MBR_ID,                                                                                    ");
		stringBuilder.append("                                       I.ISIN,                                                                                      ");
		stringBuilder.append("                                       SAD.ADD_DEF_CODE,                                                                            ");
		stringBuilder.append("                                       TRUNC (TNO.SETTLEMENT_DATE)                                                                  ");
		stringBuilder.append("               UNION ALL                                                                                                            ");
		stringBuilder.append("                             SELECT    TRUNC (ITBRCK.PROCESS_DATE)                          TAKAS_TARIHI,                           ");
		stringBuilder.append("                                       M.MBR_ID                                             UYE,                                    ");
		stringBuilder.append("                                       I.ISIN                                               ISIN,                                   ");
		stringBuilder.append("                                       SAD.ADD_DEF_CODE                                     EK_TANIM,                               ");
		stringBuilder.append("                                       0                                                    GUN_BASI,                               ");
		stringBuilder.append("                                       SUM (-ITBRCK.AMOUNT)                                 KALAN,                                  ");
		stringBuilder.append("                                       DECODE (INST_CODE,'TUBCK','B','TUALD','A')           DURUM                                   ");
		stringBuilder.append("                               FROM    TRANSACTIONS                                         ITBRCK,                                 ");
		stringBuilder.append("                                       INST_CODES                                           ICTBRCK,                                ");
		stringBuilder.append("                                       MEMBERS                                              M,                                      ");
		stringBuilder.append("                                       ISINS_MICS                                           IM,                                     ");
		stringBuilder.append("                                       ISINS                                                I,                                      ");
		stringBuilder.append("                                       SEC_ADDITIONAL_DEFS                                  SAD                                     ");
		stringBuilder.append("                              WHERE    ITBRCK.RECORD_STATUS =                               'A'                                     ");
		stringBuilder.append("                                       AND ITBRCK.INST_CODE_OID =                           ICTBRCK.OBJID                           ");
		stringBuilder.append("                                       AND ITBRCK.ISIN_MIC_OID =                            IM.OBJID                                ");
		stringBuilder.append("                                       AND IM.ISIN_OID =                                    I.OBJID                                 ");
		stringBuilder.append("                                       AND ITBRCK.ADD_DEF_CODE_OID =                        SAD.OBJID                               ");
		stringBuilder.append("                                       AND DECODE(INST_CODE,'TUBCK',ITBRCK.FROM_MBR_ID_OID,'TUALD',ITBRCK.TO_MBR_ID_OID)  = M.OBJID ");
		                                     
		if (StringUtils.isNotBlank(dcFlag) && dcFlag.equals(KSPConstants.BORC))                                                                 
			stringBuilder.append("  AND ICTBRCK.INST_CODE =         'TUBCK'                                                                                       ");
                                                                                                                                                              
		else if (StringUtils.isNotBlank(dcFlag) && dcFlag.equals(KSPConstants.ALACAK))                                                                        
			stringBuilder.append("  AND ICTBRCK.INST_CODE =         'TUALD'                                                                                       ");
                                                                                                                                                              
		else if (StringUtils.isBlank(dcFlag) )                                                                                                                
			stringBuilder.append("  AND ICTBRCK.INST_CODE IN         ('TUBCK','TUALD')                                                                            ");
                                                                                                                                                              
		if (StringUtils.isNotBlank(settlementDate)) {                                                                                                         
			stringBuilder.append("  AND ITBRCK.PROCESS_DATE = TO_DATE (?, 'YYYYMMDD')                                                                             ");
			spOut.put(PARAM_KEY_PARAMS, spOut.getSize(PARAM_KEY_PARAMS), "-1", settlementDate);                                                               
		}                                                                                                                                                     
                                                                                                                                                              
		if (StringUtils.isNotBlank(isin)) {                                                                                                                   
			stringBuilder.append("  AND I.ISIN = ?                                                                                                                ");
			spOut.put(PARAM_KEY_PARAMS, spOut.getSize(PARAM_KEY_PARAMS), "-1", isin);                                                                         
		}                                                                                                                                                     
                                                                                                                                                              
		if (StringUtils.isNotBlank(mbrId)) {                                                                                                                  
			stringBuilder.append("  AND M.MBR_ID= ?                                                                                                               ");
			spOut.put(PARAM_KEY_PARAMS, spOut.getSize(PARAM_KEY_PARAMS), "-1", mbrId);                                                          
		}                                                                                                                                       
                                                                                                                                                
		stringBuilder.append("                           GROUP BY    M.MBR_ID,                                                                                    ");
		stringBuilder.append("                                       I.ISIN,                                                                                      ");
		stringBuilder.append("                                       SAD.ADD_DEF_CODE,                                                                            ");
		stringBuilder.append("                                       ITBRCK.PROCESS_DATE,                                                                         ");
		stringBuilder.append("                                       INST_CODE)                                                                                   ");
		stringBuilder.append("               GROUP BY     TAKAS_TARIHI,                                                                                           ");
		stringBuilder.append("                            UYE,                                                                                                    ");
		stringBuilder.append("                            ISIN,                                                                                                   ");
		stringBuilder.append("                            EK_TANIM,                                                                                               ");
		stringBuilder.append("                            DC_FLAG                                                                                                 ");
		                                                                                                                                       
		if (Boolean.TRUE.equals(getBalanceChecked))                                                                                            
			stringBuilder.append(          " HAVING   SUM (KALAN) > 0                                                                                             ");
		                                                                                                                                       
		stringBuilder.append("               ORDER BY    TAKAS_TARIHI,                                                                                            ");
		stringBuilder.append("                           UYE,                                                                                                     ");
		stringBuilder.append("                           ISIN,                                                                                                    ");
		stringBuilder.append("                           EK_TANIM,                                                                                                ");
		stringBuilder.append("                           DC_FLAG  )                                                                                               ");
		stringBuilder.append("                                                                                                                                    ");
		stringBuilder.append("    WHERE  GUN_BASI > 0                                                                                                             ");
		spOut.put(PARAM_KEY_SQL_STR, stringBuilder.toString());
		
		spOut.put(PARAM_KEY_REPORT_NAME, REPORT_NAME);

		return spOut;
		
	}

}
