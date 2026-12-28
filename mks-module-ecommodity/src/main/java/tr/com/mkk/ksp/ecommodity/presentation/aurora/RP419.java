package tr.com.mkk.ksp.ecommodity.presentation.aurora;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BUYER_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BUYER_MEMBER_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CONTRACT_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CONTRACT_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FROM;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PARAMS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SELLER_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SELLER_MEMBER_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SETTLEMENT_END_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SETTLEMENT_START_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SQL_STR;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_STATUS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TRANSACTION_END_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TRANSACTION_START_DATE;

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

public class RP419 extends AbstractReport {

	@Override
	public SP generateSQLString(CSBag bagIn) throws Exception {

		SP spOut = new SP();

		String transactionStartDate 	= bagIn.get(PARAM_KEY_TRANSACTION_START_DATE).toString();
		String transactionEndDate 		= bagIn.get(PARAM_KEY_TRANSACTION_END_DATE).toString();
		String settlementStartDate 		= bagIn.get(PARAM_KEY_SETTLEMENT_START_DATE).toString();
		String settlementEndDate 		= bagIn.get(PARAM_KEY_SETTLEMENT_END_DATE).toString();
		String sellerMemberId 			= bagIn.get(PARAM_KEY_SELLER_MEMBER_ID).toString();
		String sellerAccNo 				= bagIn.get(PARAM_KEY_SELLER_ACC_NO).toString();
		String buyerMemberId 		    = bagIn.get(PARAM_KEY_BUYER_MEMBER_ID).toString();
		String buyerAccNo 			    = bagIn.get(PARAM_KEY_BUYER_ACC_NO).toString();
		String isinCode					= bagIn.get(PARAM_KEY_ISIN_CODE).toString();
		String contractNo 				= bagIn.get(PARAM_KEY_CONTRACT_NO).toString();
		String contractType				= bagIn.get(PARAM_KEY_CONTRACT_TYPE).toString();
		String contractStatus			= bagIn.get(PARAM_KEY_STATUS).toString();
		boolean isZipReport 			= bagIn.existsBagKey(PARAM_KEY_FROM) && bagIn.get(PARAM_KEY_FROM).toBoolean();
		
		// Validate transaction dates
		validateStartAndEndDate(transactionStartDate, transactionEndDate, true, isZipReport);
		
		// Validate settlement dates
		validateStartAndEndDate(settlementStartDate, settlementEndDate, false, isZipReport);
		
		int index = 0;
		
		StringBuilder queryBuilder = new StringBuilder();
		queryBuilder.append(" /* RP419 TÜRİB Sözleşme Bildirim Raporu */                                                             					");	
		queryBuilder.append("SELECT TO_CHAR(PRE.TRANSACTION_DATE, 'dd/mm/yyyy') TRANSACTION_DATE,                                                       ");
		queryBuilder.append("	    TO_CHAR(PRE.SETTLEMENT_DATE,  'dd/mm/yyyy')  SETTLEMENT_DATE,                                                       ");
		queryBuilder.append("	    TO_CHAR(PRE.CREATION_DATE,    'hh24:mi:ss') PROCESS_TIME,                                                           ");
		queryBuilder.append("	    PRE.CONTRACT_NO,                                                                                                    ");
		queryBuilder.append("	    SM.MBR_ID SELLER_MBR_ID,                                                                                            ");
		queryBuilder.append("	    SA.MBR_ACC_NO SELLER_ACC_NO,                                                                                        ");
		queryBuilder.append("	    BM.MBR_ID BUYER_MBR_ID,                                                                                             ");
		queryBuilder.append("	    BA.MBR_ACC_NO BUYER_ACC_NO,                                                                                         ");
		queryBuilder.append("	    I.ISIN ISIN_CODE,                                                                                                   ");
		queryBuilder.append("	    SAD.ADD_DEF_CODE,                                                                                                   ");
		queryBuilder.append("	    PRE.AMOUNT,                                                                                                         ");
		queryBuilder.append("	    DECODE(PRE.CONTRACT_TYPE, 'O', 'Organize', 'B', 'Birebir', 'T', 'Temerrüt') CONTRACT_TYPE,                          ");
		queryBuilder.append("	    DECODE(PRE.OP_STAT, 'ON', 'Onay', 'OK', 'Tamamlandı', 'IP', 'İptal', 'HT', 'Hatalı') OP_STAT,                       ");
		queryBuilder.append("	    DGS.AMOUNT DGS_AMOUNT, DGS.DEPO_DAY_COUNT, ERR.ERROR_CODE_DESC			                                            ");
		queryBuilder.append("  FROM EC_INV_GROSS_PRE_ORDERS PRE, MEMBERS SM, MEMBERS BM, ACCS_IN_MBRS SA, ACCS_IN_MBRS BA, ISINS I, ISINS_MICS IM,      ");
		queryBuilder.append("       SEC_ADDITIONAL_DEFS SAD, EC_INV_GROSS_PRE_ORDER_DGS DGS, EC_INV_GROSS_PRE_ORDER_ERRORS ERR        					");
		queryBuilder.append(" WHERE PRE.SELLER_MBR_ID_OID     = SM.OBJID            (+)                                                                 ");
		queryBuilder.append("   AND PRE.BUYER_MBR_ID_OID      = BM.OBJID            (+)                                                                 ");
		queryBuilder.append("   AND PRE.SELLER_CSD_ACC_ID_OID = SA.CSD_ACC_ID_OID   (+)                                                                 ");
		queryBuilder.append("   AND PRE.BUYER_CSD_ACC_ID_OID  = BA.CSD_ACC_ID_OID   (+)                                                                 ");
		queryBuilder.append("   AND PRE.ISIN_MIC_OID          = IM.OBJID            (+)                                                                 ");
		queryBuilder.append("   AND PRE.ADD_DEF_CODE_OID      = SAD.OBJID           (+)                                                                 ");
		queryBuilder.append("   AND PRE.OBJID                 = DGS.PRE_ORDER_OID   (+)                                                                 ");
		queryBuilder.append("   AND PRE.OBJID                 = ERR.PRE_ORDER_OID   (+)                                                                 ");
		queryBuilder.append("   AND IM.ISIN_OID               = I.OBJID             (+)                                                                 ");
		queryBuilder.append("   AND PRE.RECORD_STATUS         = 'A'                                                                                     ");
		queryBuilder.append("   AND SM.RECORD_STATUS     (+)  = 'A'                                                                                     ");
		queryBuilder.append("   AND BM.RECORD_STATUS     (+)  = 'A'                                                                                     ");
		queryBuilder.append("   AND SA.RECORD_STATUS     (+)  = 'A'                                                                                     ");
		queryBuilder.append("   AND BA.RECORD_STATUS     (+)  = 'A'                                                                                     ");
		queryBuilder.append("   AND IM.RECORD_STATUS     (+)  = 'A'                                                                                     ");
		queryBuilder.append("   AND I.RECORD_STATUS      (+)  = 'A'                                                                                     ");
		queryBuilder.append("   AND SAD.RECORD_STATUS    (+)  = 'A'                                                                                     ");
		queryBuilder.append("   AND DGS.RECORD_STATUS    (+)  = 'A'                                                                                     ");
		queryBuilder.append("   AND ERR.RECORD_STATUS    (+)  = 'A'                                                                                     ");
		
		queryBuilder.append("   AND PRE.TRANSACTION_DATE BETWEEN TO_DATE (?, 'YYYYMMDD') AND TO_DATE (?, 'YYYYMMDD')  ");
		spOut.put(PARAM_KEY_PARAMS, index++, "-1", transactionStartDate);                                                                              
		spOut.put(PARAM_KEY_PARAMS, index++, "-1", transactionEndDate);                                                                                
		            
		queryBuilder.append("   AND PRE.SETTLEMENT_DATE BETWEEN TO_DATE (?, 'YYYYMMDD') AND TO_DATE (?, 'YYYYMMDD')  ");
		spOut.put(PARAM_KEY_PARAMS, index++, "-1", settlementStartDate);                                                                              
		spOut.put(PARAM_KEY_PARAMS, index++, "-1", settlementEndDate);   
		
		if(StringUtils.isNotEmpty(sellerMemberId)) {                                                                  
			queryBuilder.append(" AND SM.MBR_ID = ?           ");
			spOut.put(PARAM_KEY_PARAMS, index++, "-1", sellerMemberId);                                                                             
		}
		
		if(StringUtils.isNotEmpty(sellerAccNo)) {                                                                  
			queryBuilder.append(" AND SA.MBR_ACC_NO = ?       ");
			spOut.put(PARAM_KEY_PARAMS, index++, "-1", sellerAccNo);                                                                             
		}
		
		if(StringUtils.isNotEmpty(buyerMemberId)) {                                                                  
			queryBuilder.append(" AND BM.MBR_ID = ?           ");
			spOut.put(PARAM_KEY_PARAMS, index++, "-1", buyerMemberId);                                                                             
		}
		
		if(StringUtils.isNotEmpty(buyerAccNo)) {                                                                  
			queryBuilder.append(" AND BA.MBR_ACC_NO = ?       ");
			spOut.put(PARAM_KEY_PARAMS, index++, "-1", buyerAccNo);                                                                             
		}
		
		if(StringUtils.isNotEmpty(isinCode)) {                                                                                                      
			queryBuilder.append(" AND I.ISIN = ?              ");
			spOut.put(PARAM_KEY_PARAMS, index++, "-1", isinCode);			                                                                        
		} 
		
		if(StringUtils.isNotEmpty(contractNo)) {                                                                                                      
			queryBuilder.append(" AND PRE.CONTRACT_NO = ?     ");
			spOut.put(PARAM_KEY_PARAMS, index++, "-1", contractNo);			                                                                        
		}
		
		if(StringUtils.isNotEmpty(contractType)) {                                                                                                      
			queryBuilder.append(" AND PRE.CONTRACT_TYPE = ?   ");
			spOut.put(PARAM_KEY_PARAMS, index++, "-1", contractType);			                                                                        
		}
		
		if(StringUtils.isNotEmpty(contractStatus)) {                                                                                                      
			queryBuilder.append(" AND PRE.OP_STAT = ?         ");
			spOut.put(PARAM_KEY_PARAMS, index, "-1", contractStatus);			                                                                        
		}
		
		spOut.put(PARAM_KEY_SQL_STR, queryBuilder.toString());

		return spOut;
	}
	
	private static void validateStartAndEndDate(String startDate, String endDate, boolean isTransaction, boolean isZipReport) throws CSException {
		try {
			String errorPrefix = isTransaction ? "İşlem" : "Takas";
			
			if(StringUtils.isEmpty(startDate) || StringUtils.isEmpty(endDate))
				ExceptionHandler.throwCSException(errorPrefix + " başlangıç ve bitiş tarihleri boş geçilemez.");
			
			MKKDateTime mkkToday     = new MKKDateTime(true);
			MKKDateTime mkkStartDate = new MKKDateTime(startDate);
			MKKDateTime mkkEndDate   = new MKKDateTime(endDate);

			if(MKKDateTimeUtil.isAfterDate(mkkStartDate, mkkToday) || MKKDateTimeUtil.isAfterDate(mkkEndDate, mkkToday))
				ExceptionHandler.throwCSException(errorPrefix + " başlangıç ve bitiş tarihleri bugünden büyük olamaz.");
			
			if(MKKDateTimeUtil.isBeforeDate(mkkEndDate, mkkStartDate))
				ExceptionHandler.throwCSException(errorPrefix + " bitiş tarihi başlangıç tarihinden büyük olmalıdır.");
			
			int totalDays = MKKDateTimeUtil.getTotalDaysBetweenTwoDate(mkkStartDate, mkkEndDate);

			int dayCount = 0;
			if (isZipReport)
				dayCount = Integer.parseInt(CacheUtil.getGeneralParamValue(USConstants.GENERAL_PARAM_RP419_ZIP_REPORT_DAYS_BETWEEN_TWO_DATE, "180"));
			else
				dayCount = Integer.parseInt(CacheUtil.getGeneralParamValue(USConstants.GENERAL_PARAM_RP419_SCREEN_REPORT_DAYS_BETWEEN_TWO_DATE, "180"));

			if (totalDays > dayCount)
				ExceptionHandler.throwCSException(String.format("%s Başlangıç ve Bitiş tarihleri arasında maksimum %d gün olmalıdır.", errorPrefix, dayCount));

		}
		catch (Exception e) {
			ExceptionHandler.throwCSException(e);
		}
	}
}