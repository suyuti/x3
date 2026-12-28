package tr.com.mkk.ksp.ecommodity.presentation.aurora;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DC_FLAG;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_GET_BALANCE_CHECKED;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PARAMS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SETTLEMENT_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SQL_STR;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

public class RP422 extends AbstractReport {
	
	private static final String UNION_ALL = "UNION ALL";

	@Override
	public SP generateSQLString(CSBag bagIn) throws Exception {
		
		SP spOut = new SP();
		
		String settlementDate       = bagIn.existsBagKey(PARAM_KEY_SETTLEMENT_DATE)      ? bagIn.get(PARAM_KEY_SETTLEMENT_DATE).toString()     : "";
		String mbrId                = bagIn.existsBagKey(PARAM_KEY_MBR_ID)               ? bagIn.get(PARAM_KEY_MBR_ID).toString()              : "";
		String isin                 = bagIn.existsBagKey(PARAM_KEY_ISIN)                 ? bagIn.get(PARAM_KEY_ISIN).toString()                : "";
		String accNo                = bagIn.existsBagKey(PARAM_KEY_ACC_NO)               ? bagIn.get(PARAM_KEY_ACC_NO).toString()              : "";
		String dcFlag               = bagIn.existsBagKey(PARAM_KEY_DC_FLAG)              ? bagIn.get(PARAM_KEY_DC_FLAG).toString()             : "";
		String member               = bagIn.existsBagKey(PARAM_KEY_MEMBER)               ? bagIn.get(PARAM_KEY_MEMBER).toString()              : "";
		boolean getBalanceChecked   = bagIn.existsBagKey(PARAM_KEY_GET_BALANCE_CHECKED) && bagIn.get(PARAM_KEY_GET_BALANCE_CHECKED).toBoolean();
		
		
		validateDate(settlementDate, member);
		
		
		StringBuilder stringBuilder = new StringBuilder();
		
		stringBuilder.append(" /* RP422 Yatırımcı Bazında ELÜS Alım Satım Raporu */                                                           ");	
		stringBuilder.append(" SELECT  TO_CHAR (TAKAS_TARIHI,'DD/MM/YYYY')           TAKAS_TARIHI,                                            ");
		stringBuilder.append("         MBR_ID                                        UYE,                                                     "); 
		stringBuilder.append("         II_MBR_ACC_NO                                 HESAP_NO,                                                ");
		stringBuilder.append("         ISIN                                          ISIN,                                                    ");
		stringBuilder.append("         EK_TANIM                                      EK_TANIM,                                                ");
		stringBuilder.append("         SUM(GUN_BASI)                                 GUN_BASI,                                                ");
		stringBuilder.append("         SUM(KALAN)                                    KALAN,                                                   ");
		stringBuilder.append("         DC_FLAG                                       BORC_ALACAK                                              ");
		stringBuilder.append("   FROM                                                                                                         ");
		stringBuilder.append("      (                                                                                                         ");
		                                                                                                                                      
		stringBuilder.append("       SELECT  ETO.SETTLEMENT_DATE               TAKAS_TARIHI,                                                  ");
		stringBuilder.append("               M.MBR_ID                          MBR_ID,                                                        ");
		stringBuilder.append("              'UPHATAP'                          II_MBR_ACC_NO,                                                 ");
		stringBuilder.append("               I.ISIN                            ISIN,                                                          ");
		stringBuilder.append("               SAD.ADD_DEF_CODE                  EK_TANIM,                                                      ");
		stringBuilder.append("               SUM (ETO.AMOUNT)                  GUN_BASI,                                                      ");
		stringBuilder.append("               SUM (ETO.AMOUNT)                  KALAN,                                                         ");
		stringBuilder.append("               DECODE (DC_FLAG, 'C', 'A', 'B')   DC_FLAG                                                        ");
                                                                                                                                           
		stringBuilder.append("         FROM  EC_TRADE_ORDERS  ETO, MEMBERS M, ISINS_MICS IM, SEC_ADDITIONAL_DEFS SAD, ERROR_CODES EC, ISINS I ");
		                                                                                                                                     
		stringBuilder.append("        WHERE  ETO.RECORD_STATUS   = 'A'   AND   ETO.ISIN_MIC_OID     = IM.OBJID                                ");
		stringBuilder.append("          AND  M.RECORD_STATUS     = 'A'   AND   IM.ISIN_OID          = I.OBJID                                 ");
		stringBuilder.append("          AND  IM.RECORD_STATUS    = 'A'   AND   ETO.MBR_ID_OID       = M.OBJID                                 ");
		stringBuilder.append("          AND  I.RECORD_STATUS     = 'A'   AND   ETO.ADD_DEF_CODE_OID = SAD.OBJID                               ");
		stringBuilder.append("          AND  EC.RECORD_STATUS    = 'A'   AND   ETO.ERROR_CODE_OID   = EC.OBJID                                ");
		stringBuilder.append("          AND  DC_FLAG             = 'C'   AND   EC.ERROR_CODE IN ('Y099', 'Y179', 'Y183', 'Y019', 'Y011')      ");
		                                                                                                                                     
		if (StringUtils.isNotBlank(settlementDate)) {
			stringBuilder.append(" AND   ETO.SETTLEMENT_DATE = TO_DATE(?,'YYYYMMDD') ");
			spOut.put(PARAM_KEY_PARAMS, spOut.getSize(PARAM_KEY_PARAMS), "-1", settlementDate);
		}                                                                                               
		                                                                                                                                     
		stringBuilder.append("     GROUP BY M.MBR_ID, I.ISIN, SAD.ADD_DEF_CODE, 'UPHATAP', ETO.SETTLEMENT_DATE, DC_FLAG                       ");
		                                                                                                                                      
		stringBuilder.append("       HAVING SUM(ETO.AMOUNT) > 0                                                                               ");
		                                                                                                                                     
		stringBuilder.append( UNION_ALL );                                                                                              
		                                                                                                                                     
		stringBuilder.append("        SELECT ETO.SETTLEMENT_DATE               TAKAS_TARIHI,                                                  ");
		stringBuilder.append("               M.MBR_ID                          MBR_ID,                                                        ");
		stringBuilder.append("               ETO.MBR_ACC_NO                    II_MBR_ACC_NO,                                                 ");
		stringBuilder.append("               I.ISIN                            ISIN,                                                          ");
		stringBuilder.append("               SAD.ADD_DEF_CODE                  EK_TANIM,                                                      ");
		stringBuilder.append("               SUM (ETO.AMOUNT)                  GUN_BASI,                                                      ");
		stringBuilder.append("               SUM (ETO.AMOUNT)                  KALAN,                                                         ");
 		stringBuilder.append("               DECODE (DC_FLAG, 'C', 'A', 'B')   DC_FLAG                                                        ");
 		                                                                                                                                     
 		stringBuilder.append("         FROM  EC_TRADE_ORDERS  ETO, MEMBERS M, ISINS_MICS IM, SEC_ADDITIONAL_DEFS SAD, ERROR_CODES EC, ISINS I ");
 		
 		stringBuilder.append("        WHERE  ETO.RECORD_STATUS   = 'A'   AND   ETO.ISIN_MIC_OID     = IM.OBJID                                ");
		stringBuilder.append("          AND  M.RECORD_STATUS     = 'A'   AND   IM.ISIN_OID          = I.OBJID                                 ");
		stringBuilder.append("          AND  IM.RECORD_STATUS    = 'A'   AND   ETO.MBR_ID_OID       = M.OBJID                                 ");
		stringBuilder.append("          AND  I.RECORD_STATUS     = 'A'   AND   ETO.ADD_DEF_CODE_OID = SAD.OBJID                               ");
		stringBuilder.append("          AND  EC.RECORD_STATUS    = 'A'   AND   ETO.ERROR_CODE_OID   = EC.OBJID                                ");
		stringBuilder.append("          AND  (DC_FLAG            = 'D'   OR    EC.ERROR_CODE NOT IN ('Y099', 'Y179', 'Y183', 'Y019', 'Y011')) "); 
		
		if (StringUtils.isNotBlank(settlementDate)) {
			stringBuilder.append(" AND   ETO.SETTLEMENT_DATE = TO_DATE(?,'YYYYMMDD') ");
			spOut.put(PARAM_KEY_PARAMS, spOut.getSize(PARAM_KEY_PARAMS), "-1", settlementDate);
		}
		
		stringBuilder.append("     GROUP BY M.MBR_ID, I.ISIN, SAD.ADD_DEF_CODE, ETO.MBR_ACC_NO, ETO.SETTLEMENT_DATE, DC_FLAG ");
                                                                                                                             
		stringBuilder.append("       HAVING SUM(ETO.AMOUNT) > 0                                                              ");
		                                                                                                                     
		stringBuilder.append( UNION_ALL );                                                                            
		                                                                                                                     
		stringBuilder.append("       SELECT  ITBRCK.PROCESS_DATE         TAKAS_TARIHI,                                        ");
		stringBuilder.append("               MBR_ID                      MBR_ID,                                              ");
		stringBuilder.append("               AIM.MBR_ACC_NO              II_MBR_ACC_NO,                                       ");
		stringBuilder.append("               I.ISIN                      ISIN,                                                ");
		stringBuilder.append("               SAD.ADD_DEF_CODE            EK_TANIM,                                            ");
		stringBuilder.append("               0                           GUN_BASI,                                            ");
		stringBuilder.append("               -ITBRCK.AMOUNT              KALAN,                                               ");
		stringBuilder.append("               'B'                         DURUM                                                ");
		                                                                                                                      
		stringBuilder.append("         FROM  TRANSACTIONS ITBRCK, ACCS_IN_MBRS AIM, INST_CODES ICTBRCK, MEMBERS M,            ");
		stringBuilder.append("               ISINS_MICS IM, ISINS I, SEC_ADDITIONAL_DEFS SAD                                  ");
		                                                                                                                      
		stringBuilder.append("        WHERE  ITBRCK.RECORD_STATUS = 'A'             AND   ITBRCK.FROM_MBR_ID_OID  = M.OBJID   ");
		stringBuilder.append("          AND  M.RECORD_STATUS      = 'A'             AND   IM.ISIN_OID             = I.OBJID   ");
		stringBuilder.append("          AND  IM.RECORD_STATUS     = 'A'             AND   ITBRCK.ADD_DEF_CODE_OID = SAD.OBJID ");
		stringBuilder.append("          AND  I.RECORD_STATUS      = 'A'             AND   ICTBRCK.INST_CODE       = 'UPSAC'   ");
		stringBuilder.append("          AND  ITBRCK.INST_CODE_OID = ICTBRCK.OBJID   AND   ITBRCK.ISIN_MIC_OID     = IM.OBJID  ");
		stringBuilder.append("          AND  AIM.CSD_ACC_ID_OID   = ITBRCK.FROM_CSD_ACC_ID_OID                                ");
		
		if (StringUtils.isNotBlank(settlementDate)) {
			stringBuilder.append(" AND  ITBRCK.PROCESS_DATE  = TO_DATE(?,'YYYYMMDD')                                          ");
			spOut.put(PARAM_KEY_PARAMS, spOut.getSize(PARAM_KEY_PARAMS), "-1", settlementDate);
		}
		
		stringBuilder.append( UNION_ALL );
		                                                                                                                                   
		stringBuilder.append("       SELECT  ITBRCK.PROCESS_DATE         TAKAS_TARIHI,                                              ");
		stringBuilder.append("               MBR_ID                      MBR_ID,                                                    ");
		stringBuilder.append("               AIM.MBR_ACC_NO              II_MBR_ACC_NO,                                             ");
		stringBuilder.append("               I.ISIN                      ISIN,                                                      ");
		stringBuilder.append("               SAD.ADD_DEF_CODE            EK_TANIM,                                                  ");
		stringBuilder.append("               0                           GUN_BASI,                                                  ");
		stringBuilder.append("               -ITBRCK.AMOUNT              KALAN,                                                     ");
		stringBuilder.append("               'A'                         DURUM                                                      ");
		                                                                                                                            
		stringBuilder.append("         FROM  TRANSACTIONS ITBRCK, ACCS_IN_MBRS AIM, INST_CODES ICTBRCK, MEMBERS M,                  ");
		stringBuilder.append("               ISINS_MICS IM, ISINS I, SEC_ADDITIONAL_DEFS SAD                                        ");
		                                                                                                                            
		stringBuilder.append("        WHERE  ITBRCK.RECORD_STATUS = 'A'         AND   ITBRCK.INST_CODE_OID     = ICTBRCK.OBJID      ");
		stringBuilder.append("          AND  M.RECORD_STATUS      = 'A'         AND   ITBRCK.ISIN_MIC_OID      = IM.OBJID           ");
		stringBuilder.append("          AND  IM.RECORD_STATUS     = 'A'         AND   ITBRCK.ADD_DEF_CODE_OID  = SAD.OBJID          ");
		stringBuilder.append("          AND  I.RECORD_STATUS      = 'A'         AND   ITBRCK.TO_CSD_ACC_ID_OID = AIM.CSD_ACC_ID_OID ");
		stringBuilder.append("          AND  IM.ISIN_OID          =  I.OBJID    AND   ITBRCK.TO_MBR_ID_OID     = M.OBJID            ");
		stringBuilder.append("          AND  ICTBRCK.INST_CODE    = 'UPALC'                                                         ");
		
		if (StringUtils.isNotBlank(settlementDate)) {
			stringBuilder.append(" AND  ITBRCK.PROCESS_DATE  =  TO_DATE(?,'YYYYMMDD')                                               ");
			spOut.put(PARAM_KEY_PARAMS, spOut.getSize(PARAM_KEY_PARAMS), "-1", settlementDate);
		}

		stringBuilder.append(" ) ");

		boolean firstCondition = true;

		if (StringUtils.isNotBlank(mbrId)) {
			stringBuilder.append(getWhereOrAnd(firstCondition) + " MBR_ID = ? ");
			spOut.put(PARAM_KEY_PARAMS, spOut.getSize(PARAM_KEY_PARAMS), "-1", mbrId);
			firstCondition = false;
		}

		if (StringUtils.isNotBlank(accNo)) {
			stringBuilder.append(getWhereOrAnd(firstCondition) + " II_MBR_ACC_NO = ? ");
			spOut.put(PARAM_KEY_PARAMS, spOut.getSize(PARAM_KEY_PARAMS), "-1", accNo);
			firstCondition = false;
		}

		if (StringUtils.isNotBlank(isin)) {
			stringBuilder.append(getWhereOrAnd(firstCondition) + " ISIN = ? ");
			spOut.put(PARAM_KEY_PARAMS, spOut.getSize(PARAM_KEY_PARAMS), "-1", isin);
			firstCondition = false;
		}

		if (StringUtils.isNotBlank(dcFlag)) {
			stringBuilder.append(getWhereOrAnd(firstCondition) + " DC_FLAG = ? ");
			spOut.put(PARAM_KEY_PARAMS, spOut.getSize(PARAM_KEY_PARAMS), "-1", dcFlag);
		}

		stringBuilder.append(" GROUP BY  TAKAS_TARIHI, MBR_ID, ISIN, EK_TANIM, DC_FLAG, II_MBR_ACC_NO ");

		if (getBalanceChecked)
			stringBuilder.append(" HAVING SUM (KALAN) > 0 ");

		stringBuilder.append(" ORDER BY  TAKAS_TARIHI, MBR_ID, ISIN ASC ");
		

		spOut.put(PARAM_KEY_SQL_STR, stringBuilder.toString());

		return spOut;
	}
	
	private static void validateDate(String settlementDate, String member) throws CSException {
		try {
			if (settlementDate.isEmpty())
				ExceptionHandler.throwCSException("Takas tarihi boş bırakılamaz.");

			MKKDateTime compareDate = MKKDateTimeUtil.addDays(new MKKDateTime(), -7);

			if (MKKDateTimeUtil.isAfterDate(compareDate, new MKKDateTime(settlementDate)) && !member.equals(KSPConstants.MKK_CODE))
				ExceptionHandler.throwCSException("Tarih en fazla 7 gün öncesi seçilebilir.");
		}
		catch (Exception e) {
			ExceptionHandler.throwCSException(e);
		}
	}
	
	private static String getWhereOrAnd(boolean firstCondition) {
		return firstCondition ? " WHERE " : " AND ";
	}
	
}