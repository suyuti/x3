package tr.com.mkk.ksp.ecommodity.presentation.aurora;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PARAMS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SETTLEMENT_END_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SETTLEMENT_START_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SQL_STR;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TRANSFER_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_USER_TYPE;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

public class RP420 extends AbstractReport {

	@Override
	public SP generateSQLString(CSBag bagIn) throws Exception {

		SP spOut = new SP();

		String settlementStartDate = bagIn.get(PARAM_KEY_SETTLEMENT_START_DATE).toString();
		String settlementEndDate = bagIn.get(PARAM_KEY_SETTLEMENT_END_DATE).toString();
		String memberId = bagIn.get(PARAM_KEY_MEMBER_ID).toString();
		String accNo = bagIn.get(PARAM_KEY_ACC_NO).toString();
		String isinCode = bagIn.get(PARAM_KEY_ISIN_CODE).toString();
		String transferType = bagIn.get(PARAM_KEY_TRANSFER_TYPE).toString();
		String reporterMember = bagIn.get(PARAM_KEY_MEMBER).toString();
		boolean isMKKUser = KSPConstants.MKK_KULLANICISI.equals(bagIn.get(PARAM_KEY_USER_TYPE).toString());
		
		validateParameters(settlementStartDate, settlementEndDate, reporterMember,isMKKUser,transferType);

		int index = 0;
		
		StringBuilder queryBuilder = new StringBuilder();
		queryBuilder.append(" /* RP420 Birebir Piyasa Alım Satım Raporu */                                                             		   	         ");
		queryBuilder.append("	 SELECT  TO_CHAR(PRE.TRANSACTION_DATE, 'dd/mm/yyyy') TRANSACTION_DATE,                                                   ");
		queryBuilder.append("	         TO_CHAR(PRE.SETTLEMENT_DATE, 'dd/mm/yyyy')  SETTLEMENT_DATE,                                                    ");
		queryBuilder.append("	         PRE.CONTRACT_NO,                                                                                                ");
		queryBuilder.append("	         TO_CHAR(PRE.CREATION_DATE,'hh24:mi:ss') AS PROCESS_TIME,                                                        ");
		
		if(isMKKUser) {
			queryBuilder.append("	     SM.MBR_ID SELLER_MBR_ID,                                                                                        ");
			queryBuilder.append("	     SA.MBR_ACC_NO SELLER_ACC_NO,                                                                                    ");
			queryBuilder.append("	     BM.MBR_ID BUYER_MBR_ID,                                                                                         ");
			queryBuilder.append("        BA.MBR_ACC_NO BUYER_ACC_NO,                                                                                     ");
			queryBuilder.append("        CASE                                                                                                            ");
			queryBuilder.append("        	WHEN PE.ERROR_CODE_DESC = NULL                                                                               ");
			queryBuilder.append("        	THEN EC.ERROR_CODE || ': '|| EC.ERROR_DESC                                                                   ");
			queryBuilder.append("        	ELSE PE.ERROR_CODE_DESC                                                                                      ");
			queryBuilder.append("        END AS ERROR_CODE_DESC,                                                                                         ");
		}
		else if (transferType.equals(KSPConstants.SELLER)) {
			queryBuilder.append("	     SM.MBR_ID SELLER_MBR_ID,                                                                                        ");
			queryBuilder.append("	     SA.MBR_ACC_NO SELLER_ACC_NO,                                                                                    ");
			queryBuilder.append("	     NULL BUYER_MBR_ID,                                                                                              ");
			queryBuilder.append("        NULL BUYER_ACC_NO,                                                                                              ");
			queryBuilder.append("        NULL ERROR_CODE_DESC,                                                                                           ");
		}
		else if (transferType.equals(KSPConstants.BUYER)) { 
			queryBuilder.append("	     NULL SELLER_MBR_ID,                                                                                             ");
			queryBuilder.append("	     NULL SELLER_ACC_NO,                                                                                             ");
			queryBuilder.append("	     BM.MBR_ID BUYER_MBR_ID,                                                                                         ");
			queryBuilder.append("        BA.MBR_ACC_NO BUYER_ACC_NO,                                                                                     ");
			queryBuilder.append("        CASE                                                                                                            ");
			queryBuilder.append("        	WHEN PE.ERROR_CODE_DESC = NULL                                                                               ");
			queryBuilder.append("        	THEN EC.ERROR_CODE || ': '|| EC.ERROR_DESC                                                                   ");
			queryBuilder.append("        	ELSE PE.ERROR_CODE_DESC                                                                                      ");
			queryBuilder.append("        END AS ERROR_CODE_DESC,                                                                                         ");
		}
		
		queryBuilder.append("            I.ISIN ISIN_CODE,                                                                                               ");
		queryBuilder.append("	         SAD.ADD_DEF_CODE,                                                                                               ");
		queryBuilder.append("            PRE.AMOUNT,                                                                                                     ");
		queryBuilder.append("            PRE.OP_STAT,                                                                                                    ");
		queryBuilder.append("            DECODE(PRE.CONTRACT_TYPE, 'O', 'Organize', 'B', 'Birebir', 'T', 'Temerrüt') CONTRACT_TYPE                       ");
		queryBuilder.append("      FROM  EC_INV_GROSS_PRE_ORDERS PRE, MEMBERS SM, MEMBERS BM, ACCS_IN_MBRS SA, ACCS_IN_MBRS BA, ISINS I, ISINS_MICS IM,  ");
		queryBuilder.append("	         SEC_ADDITIONAL_DEFS SAD, EC_INV_GROSS_PRE_ORDER_DGS DGS, EC_INV_GROSS_PRE_ORDER_ERRORS PE, ERROR_CODES EC       ");
		queryBuilder.append("	  WHERE  PRE.SELLER_MBR_ID_OID     = SM.OBJID            (+)                                                             ");
		queryBuilder.append("       AND  PRE.BUYER_MBR_ID_OID      = BM.OBJID            (+)                                                             ");
		queryBuilder.append("	    AND  PRE.SELLER_CSD_ACC_ID_OID = SA.CSD_ACC_ID_OID   (+)                                                             ");
		queryBuilder.append("	    AND  PRE.BUYER_CSD_ACC_ID_OID  = BA.CSD_ACC_ID_OID   (+)                                                             ");
		queryBuilder.append("	    AND  PRE.ISIN_MIC_OID          = IM.OBJID            (+)                                                             ");
		queryBuilder.append("	    AND  PRE.ADD_DEF_CODE_OID      = SAD.OBJID           (+)                                                             ");
		queryBuilder.append("	    AND  PRE.OBJID                 = DGS.PRE_ORDER_OID   (+)                                                             ");
		queryBuilder.append("	    AND  IM.ISIN_OID               = I.OBJID             (+)                                                             ");
		queryBuilder.append("	    AND  PRE.OBJID                 = PE.PRE_ORDER_OID    (+)                                                             ");
		queryBuilder.append("	    AND  PRE.ERROR_CODE_OID        = EC.OBJID            (+)                                                             ");
		queryBuilder.append("	    AND  PRE.CONTRACT_TYPE = 'B'                                                                                         ");
		queryBuilder.append("	    AND  PRE.OP_STAT in ('OK','IP','ON','HT')                                                                            ");
		queryBuilder.append("	    AND  PRE.RECORD_STATUS         = 'A'                                                                                 ");
		queryBuilder.append("	    AND  SM.RECORD_STATUS    (+)   = 'A'                                                                                 ");
		queryBuilder.append("	    AND  BM.RECORD_STATUS    (+)   = 'A'                                                                                 ");
		queryBuilder.append("	    AND  SA.RECORD_STATUS    (+)   = 'A'                                                                                 ");
		queryBuilder.append("	    AND  BA.RECORD_STATUS    (+)   = 'A'                                                                                 ");
		queryBuilder.append("	    AND  IM.RECORD_STATUS    (+)   = 'A'                                                                                 ");
		queryBuilder.append("	    AND  I.RECORD_STATUS     (+)   = 'A'                                                                                 ");
		queryBuilder.append("       AND  SAD.RECORD_STATUS   (+)   = 'A'                                                                                 ");
		queryBuilder.append("       AND  EC.RECORD_STATUS    (+)   = 'A'                                                                                 ");
		queryBuilder.append("       AND  DGS.RECORD_STATUS   (+)   = 'A'                                                                                 ");
		queryBuilder.append("       AND  PRE.SETTLEMENT_DATE BETWEEN TO_DATE (?, 'YYYYMMDD') AND TO_DATE (?, 'YYYYMMDD')                                 ");

		spOut.put(PARAM_KEY_PARAMS, index++, "-1", settlementStartDate);
		spOut.put(PARAM_KEY_PARAMS, index++, "-1", settlementEndDate);

		if (StringUtils.isNotEmpty(transferType)) {
			if (transferType.equals(KSPConstants.SELLER)) {
				if (StringUtils.isNotEmpty(memberId)) {
					queryBuilder.append(" AND SM.MBR_ID = ?           ");
					spOut.put(PARAM_KEY_PARAMS, index++, "-1", memberId);
				}
				if (StringUtils.isNotEmpty(accNo)) {
					queryBuilder.append(" AND SA.MBR_ACC_NO = ?       ");
					spOut.put(PARAM_KEY_PARAMS, index++, "-1", accNo);
				}
			}
			else if (transferType.equals(KSPConstants.BUYER)) {
				if (StringUtils.isNotEmpty(memberId)) {
					queryBuilder.append(" AND BM.MBR_ID = ?           ");
					spOut.put(PARAM_KEY_PARAMS, index++, "-1", memberId);
				}
				if (StringUtils.isNotEmpty(accNo)) {
					queryBuilder.append(" AND BA.MBR_ACC_NO = ?       ");
					spOut.put(PARAM_KEY_PARAMS, index++, "-1", accNo);
				}
			}
		}
		else if (StringUtils.isEmpty(transferType)) {
			if (StringUtils.isNotEmpty(memberId)) {
				queryBuilder.append(" AND ( SM.MBR_ID = ?           ");
				spOut.put(PARAM_KEY_PARAMS, index++, "-1", memberId);				
				queryBuilder.append(" OR BM.MBR_ID = ? )            ");
				spOut.put(PARAM_KEY_PARAMS, index++, "-1", memberId);
			}
			if (StringUtils.isNotEmpty(accNo)) {
				queryBuilder.append(" AND (SA.MBR_ACC_NO = ?       ");
				spOut.put(PARAM_KEY_PARAMS, index++, "-1", accNo);				
				queryBuilder.append(" OR BA.MBR_ACC_NO = ? )       ");
				spOut.put(PARAM_KEY_PARAMS, index++, "-1", accNo);
			}

		}

		if (StringUtils.isNotEmpty(isinCode)) {
			queryBuilder.append(" AND I.ISIN = ?              ");
			spOut.put(PARAM_KEY_PARAMS, index++, "-1", isinCode);
		}
		
		queryBuilder.append("GROUP BY TRANSACTION_DATE,SETTLEMENT_DATE, PRE.CONTRACT_NO,SM.MBR_ID, SA.MBR_ACC_NO, PRE.CREATION_DATE, ");
		queryBuilder.append("         BM.MBR_ID, BA.MBR_ACC_NO, ERROR_CODE_DESC, I.ISIN, SAD.ADD_DEF_CODE, PRE.AMOUNT,               ");
		queryBuilder.append("         PRE.OP_STAT, CONTRACT_TYPE,ERROR_CODE_DESC, EC.ERROR_CODE, EC.ERROR_DESC, PE.ERROR_CODE_DESC   ");
		
		spOut.put(PARAM_KEY_SQL_STR, queryBuilder.toString());

		return spOut;
	}

	private static void validateParameters(String startDate, String endDate, String memberId, boolean isMKKUser,String transferType) throws CSException {
		try {

			if (StringUtils.isEmpty(startDate) || StringUtils.isEmpty(endDate))
				ExceptionHandler.throwCSException("Takas işlem Tarihi başlangıç ve bitiş tarihleri boş geçilemez.");

			MKKDateTime mkkToday = new MKKDateTime(true);
			MKKDateTime mkkStartDate = new MKKDateTime(startDate);
			MKKDateTime mkkEndDate = new MKKDateTime(endDate);

			if (MKKDateTimeUtil.isAfterDate(mkkStartDate, mkkToday) || MKKDateTimeUtil.isAfterDate(mkkEndDate, mkkToday))
				ExceptionHandler.throwCSException("Takas işlem Tarihi başlangıç ve bitiş tarihleri bugünden büyük olamaz.");

			if (MKKDateTimeUtil.isBeforeDate(mkkEndDate, mkkStartDate))
				ExceptionHandler.throwCSException("Takas işlem Tarihi bitiş tarihi başlangıç tarihinden büyük olmalıdır.");

			MKKDateTime compareDate = MKKDateTimeUtil.addDays(new MKKDateTime(), -7);

			if (MKKDateTimeUtil.isAfterDate(compareDate, mkkStartDate) && !memberId.equals(KSPConstants.MKK_CODE))
				ExceptionHandler.throwCSException("Tarih en fazla 7 gün öncesi seçilebilir.");
			
			if(!isMKKUser && transferType.isEmpty()) 
				throw new KSPException(ErrorConstants.TM598_errorCode, "İşlem Tipi seçiniz.");				

		}
		catch (Exception e) {
			ExceptionHandler.throwCSException(e);
		}
	}
}
