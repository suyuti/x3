package tr.com.mkk.ksp.ecommodity;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.*;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.*;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.MemberModel;
import tr.com.mkk.ksp.core.util.Tools;


@Component(name = MksComponent.Ecommodity)
public class US150 {

	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.US150_TRADING_BASED_CONTRACT)
	public SP rp420Report(SP spin) throws KSPException {
		SP spOut = new SP();
		try {
			String settlementStartDate = spin.getAsStringNotFound(PARAM_KEY_SETTLEMENT_START_DATE);
			String settlementEndDate = spin.getAsStringNotFound(PARAM_KEY_SETTLEMENT_END_DATE);
			String memberId = spin.getAsStringNotFound(PARAM_KEY_MEMBER_ID);
			String accNo = spin.getAsStringNotFound(PARAM_KEY_ACC_NO);
			String isinCode = spin.getAsStringNotFound(PARAM_KEY_ISIN_CODE);
			String transferType = spin.getAsString(PARAM_KEY_TRANSFER_TYPE);
			
			switch (transferType) {
			case "B":
				transferType = KSPConstants.BUYER;
				break;
			case "S":
				transferType = KSPConstants.SELLER;
				break;
			default:
				break;
			}
			
			validateParameters(settlementStartDate, settlementEndDate, memberId, isinCode, transferType);
			
			Session session = HibernateUtil.getSession();
			HashMap<String, String> paramMap = new HashMap<>();
			StringBuilder queryBuilder = new StringBuilder();
			
			queryBuilder.append(" /* RP420 Birebir Piyasa Alım Satım Raporu */                    ");
			queryBuilder.append(" SELECT                                                          ");		
			queryBuilder.append("   TO_CHAR(PRE.TRANSACTION_DATE, 'dd/mm/yyyy') TRANSACTION_DATE, ");
			queryBuilder.append("   TO_CHAR(PRE.SETTLEMENT_DATE, 'dd/mm/yyyy') SETTLEMENT_DATE,   ");
			queryBuilder.append("   PRE.CONTRACT_NO,                                              ");
			queryBuilder.append("   TO_CHAR(PRE.CREATION_DATE, 'hh24:mi:ss') AS PROCESS_TIME,     ");
			
			if (transferType.equals(KSPConstants.SELLER)) 
			{
                queryBuilder.append("   SM.MBR_ID SELLER_MBR_ID,                                      ");
				queryBuilder.append("   SA.MBR_ACC_NO SELLER_ACC_NO,                                  ");
				queryBuilder.append("   NULL BUYER_MBR_ID,                                            ");
				queryBuilder.append("   NULL BUYER_ACC_NO,                                            ");
				queryBuilder.append("   NULL ERROR_CODE_DESC,                                         ");
			} 
			if (transferType.equals(KSPConstants.BUYER)) 
			{
				queryBuilder.append(" NULL SELLER_MBR_ID,                                             ");
				queryBuilder.append("   NULL SELLER_ACC_NO,                                           ");
				queryBuilder.append("   BM.MBR_ID BUYER_MBR_ID,                                       ");
				queryBuilder.append("   BA.MBR_ACC_NO BUYER_ACC_NO,                                   ");
				queryBuilder.append("   CASE                                                          ");
				queryBuilder.append("       WHEN PE.ERROR_CODE_DESC = NULL                            ");                                   
				queryBuilder.append("   THEN EC.ERROR_CODE || ': ' || EC.ERROR_DESC                   ");
				queryBuilder.append("       ELSE PE.ERROR_CODE_DESC                                   ");
				queryBuilder.append("   END AS ERROR_CODE_DESC,                                       ");
			}

			queryBuilder.append("   I.ISIN ISIN_CODE,                                             ");
			queryBuilder.append("   SAD.ADD_DEF_CODE,                                             ");
			queryBuilder.append("   PRE.AMOUNT,                                                   ");
			queryBuilder.append("   PRE.OP_STAT,                                                  ");
			queryBuilder.append("   PRE.CONTRACT_TYPE                                             ");
			queryBuilder.append(" FROM                                                            ");
			queryBuilder.append("   EC_INV_GROSS_PRE_ORDERS PRE,                                  ");
			queryBuilder.append("   MEMBERS SM,                                                   ");
			queryBuilder.append("   MEMBERS BM,                                                   ");
			queryBuilder.append("   ACCS_IN_MBRS SA,                                              ");
			queryBuilder.append("   ACCS_IN_MBRS BA,                                              ");
			queryBuilder.append("   ISINS I,                                                      ");
			queryBuilder.append("   ISINS_MICS IM,                                                ");
			queryBuilder.append("   SEC_ADDITIONAL_DEFS SAD,                                      ");
			queryBuilder.append("   EC_INV_GROSS_PRE_ORDER_DGS DGS,                               ");
			queryBuilder.append("   EC_INV_GROSS_PRE_ORDER_ERRORS PE,                             ");
			queryBuilder.append("   ERROR_CODES EC                                                ");
			queryBuilder.append(" WHERE                                                           ");
			queryBuilder.append("   PRE.SELLER_MBR_ID_OID = SM.OBJID (+)                          ");
			queryBuilder.append("   AND PRE.BUYER_MBR_ID_OID = BM.OBJID (+)                       ");
			queryBuilder.append("   AND PRE.SELLER_CSD_ACC_ID_OID = SA.CSD_ACC_ID_OID (+)         ");
			queryBuilder.append("   AND PRE.BUYER_CSD_ACC_ID_OID = BA.CSD_ACC_ID_OID (+)          ");
			queryBuilder.append("   AND PRE.ISIN_MIC_OID = IM.OBJID (+)                           ");
			queryBuilder.append("   AND PRE.ADD_DEF_CODE_OID = SAD.OBJID (+)                      ");
			queryBuilder.append("   AND PRE.OBJID = DGS.PRE_ORDER_OID (+)                         ");
			queryBuilder.append("   AND IM.ISIN_OID = I.OBJID (+)                                 ");
			queryBuilder.append("   AND PRE.OBJID = PE.PRE_ORDER_OID (+)                          ");
			queryBuilder.append("   AND PRE.ERROR_CODE_OID = EC.OBJID (+)                         ");
			queryBuilder.append("   AND PRE.CONTRACT_TYPE = 'B'                                   ");
			queryBuilder.append("   AND PRE.OP_STAT IN ('OK', 'IP', 'ON', 'HT')                   ");
			queryBuilder.append("   AND PRE.RECORD_STATUS = 'A'                                   ");
			queryBuilder.append("   AND SM.RECORD_STATUS (+) = 'A'                                ");
			queryBuilder.append("   AND BM.RECORD_STATUS (+) = 'A'                                ");
			queryBuilder.append("   AND SA.RECORD_STATUS (+) = 'A'                                ");
			queryBuilder.append("   AND BA.RECORD_STATUS (+) = 'A'                                ");
			queryBuilder.append("   AND IM.RECORD_STATUS (+) = 'A'                                ");
			queryBuilder.append("   AND I.RECORD_STATUS (+) = 'A'                                 ");
			queryBuilder.append("   AND SAD.RECORD_STATUS (+) = 'A'                               ");
			queryBuilder.append("   AND EC.RECORD_STATUS (+) = 'A'                                ");
			queryBuilder.append("   AND DGS.RECORD_STATUS (+) = 'A'                               ");
			queryBuilder.append("   AND PRE.SETTLEMENT_DATE BETWEEN TO_DATE (:settlementStartDate,");
			queryBuilder.append("   'YYYYMMDD') AND TO_DATE (:settlementEndDate,'YYYYMMDD')       ");


			if (StringUtils.isNotEmpty(transferType)) {
				if (transferType.equals(KSPConstants.SELLER)) {
					if (StringUtils.isNotEmpty(memberId)) {
						queryBuilder.append(" AND SM.MBR_ID = :mbrId           ");
						paramMap.put(QUERY_PARAM_MBR_ID, memberId);
					}
					if (StringUtils.isNotEmpty(accNo)) {
						queryBuilder.append(" AND SA.MBR_ACC_NO = :accNo       ");
						paramMap.put(QUERY_PARAM_ACC_NO, accNo);
					}
				}
				if (transferType.equals(KSPConstants.BUYER)) {
					if (StringUtils.isNotEmpty(memberId)) {
						queryBuilder.append(" AND BM.MBR_ID = :mbrId           ");
						paramMap.put(QUERY_PARAM_MBR_ID, memberId);
					}
					if (StringUtils.isNotEmpty(accNo)) {
						queryBuilder.append(" AND BA.MBR_ACC_NO = :accNo       ");
						paramMap.put(QUERY_PARAM_ACC_NO, accNo);
					}
				}
			}
			else {
				if (StringUtils.isNotEmpty(memberId)) {
					queryBuilder.append(" AND ( SM.MBR_ID = :mbrId           ");			
					queryBuilder.append(" OR BM.MBR_ID = :mbrId )            ");
					paramMap.put(QUERY_PARAM_MBR_ID, memberId);
				}
				if (StringUtils.isNotEmpty(accNo)) {
					queryBuilder.append(" AND (SA.MBR_ACC_NO = :accNo       ");				
					queryBuilder.append(" OR BA.MBR_ACC_NO = :accNo )       ");
					paramMap.put(QUERY_PARAM_ACC_NO, accNo);
				}
			}

			if (StringUtils.isNotEmpty(isinCode)) {
				queryBuilder.append(" AND I.ISIN = :isin");
				paramMap.put(KSPQueryParameterConstants.QUERY_PARAM_ISIN, isinCode);
			}

			queryBuilder.append(" GROUP BY TRANSACTION_DATE,SETTLEMENT_DATE, PRE.CONTRACT_NO,SM.MBR_ID,                                   ");
			queryBuilder.append("         SA.MBR_ACC_NO, PRE.CREATION_DATE, BM.MBR_ID, BA.MBR_ACC_NO, ERROR_CODE_DESC, I.ISIN,            ");
			queryBuilder.append("         SAD.ADD_DEF_CODE, PRE.AMOUNT,PRE.OP_STAT, CONTRACT_TYPE,ERROR_CODE_DESC, EC.ERROR_CODE,         ");
			queryBuilder.append("         EC.ERROR_DESC, PE.ERROR_CODE_DESC                                                               ");
			
			paramMap.put("settlementStartDate", settlementStartDate);
			paramMap.put("settlementEndDate", settlementEndDate);

			Query<Object[]> query = session.createSQLQuery(queryBuilder.toString());	
			paramMap.forEach(query::setParameter);

			List<Object[]> list = query.list();
			
			if(!list.isEmpty()) {
				for(int i=0; i < list.size();i++) {
					Object[] item = list.get(i);
					
					spOut.put(PARAM_KEY_TABLE, i, PARAM_KEY_TRANSACTION_DATE, Tools.defaultEmptyIfNull(item[0]));
					spOut.put(PARAM_KEY_TABLE, i, PARAM_KEY_SETTLEMENT_DATE, Tools.defaultEmptyIfNull(item[1]));
					spOut.put(PARAM_KEY_TABLE, i, PARAM_KEY_CONTRACT_NO, Tools.defaultEmptyIfNull(item[2]));
					spOut.put(PARAM_KEY_TABLE, i, PARAM_KEY_PROCESS_TIME, Tools.defaultEmptyIfNull(item[3]));
					spOut.put(PARAM_KEY_TABLE, i, PARAM_KEY_SELLER_MEMBER_ID, Tools.defaultEmptyIfNull(item[4]));	
					spOut.put(PARAM_KEY_TABLE, i, PARAM_KEY_SELLER_ACC_NO, Tools.defaultEmptyIfNull(item[5]));
					spOut.put(PARAM_KEY_TABLE, i, PARAM_KEY_BUYER_MEMBER_ID, Tools.defaultEmptyIfNull(item[6]));
					spOut.put(PARAM_KEY_TABLE, i, PARAM_KEY_BUYER_ACC_NO, Tools.defaultEmptyIfNull(item[7]));
					spOut.put(PARAM_KEY_TABLE, i, PARAM_KEY_ERROR_DESC, Tools.defaultEmptyIfNull(item[8]));
					spOut.put(PARAM_KEY_TABLE, i, PARAM_KEY_ISIN, Tools.defaultEmptyIfNull(item[9]));
					spOut.put(PARAM_KEY_TABLE, i, PARAM_KEY_ADD_DEF_CODE, Tools.defaultEmptyIfNull(item[10]));
					spOut.put(PARAM_KEY_TABLE, i, PARAM_KEY_AMOUNT, Tools.defaultEmptyIfNull(item[11]));
					spOut.put(PARAM_KEY_TABLE, i, PARAM_KEY_OP_STAT, Tools.defaultEmptyIfNull(item[12]));
					spOut.put(PARAM_KEY_TABLE, i, PARAM_KEY_CONTRACT_TYPE, Tools.defaultEmptyIfNull(item[13]));

				}
			}
		} 
		catch (Exception e) 
		{
			ExceptionHandler.throwException(e);
		}

		return spOut;		
	}
	
	private static void validateParameters(String startDate, String endDate, String memberId, String isin, String transferType) throws KSPException {

			if(!StringUtils.isEmpty(isin))
			{
			SP isinSP = ServiceExecuter.execute(
							new SP().put(PARAM_KEY_ISIN, isin).setServiceName(MksServiceEnum.SECURITIES_GET_ISIN));

			if (!isinSP.existsAndNotBlank(PARAM_KEY_MBR_ID_OID))
				throw new KSPException(ErrorConstants.H049_errorCode, "ISIN kodu tanımlı olmalıdır.");
			}
			if (new MemberModel().findByMbrId(memberId) == null)
				throw new KSPException(ErrorConstants.U067_errorCode, "Üye kodu tanımlı olmalıdır.");

			MKKDateTime mkkToday = new MKKDateTime(true);
			MKKDateTime mkkStartDate = new MKKDateTime(startDate);
			MKKDateTime mkkEndDate = new MKKDateTime(endDate);

			if (MKKDateTimeUtil.isAfterDate(mkkStartDate, mkkToday)
							|| MKKDateTimeUtil.isAfterDate(mkkEndDate, mkkToday))
				throw new KSPException(ErrorConstants.US295_errorCode,
								"Takas işlem Tarihi başlangıç ve bitiş tarihleri bugünden büyük olamaz.");

			if (MKKDateTimeUtil.isBeforeDate(mkkEndDate, mkkStartDate))
				throw new KSPException(ErrorConstants.US296_errorCode,
								"Takas işlem Tarihi bitiş tarihi başlangıç tarihinden büyük olmalıdır.");

			MKKDateTime compareDate = MKKDateTimeUtil.addDays(new MKKDateTime(), -7);

			if (MKKDateTimeUtil.isAfterDate(compareDate, mkkStartDate))
				throw new KSPException(ErrorConstants.US297_errorCode, "Tarih en fazla 7 gün öncesi seçilebilir.");
			
			if (!Arrays.asList(KSPConstants.BUYER, KSPConstants.SELLER).contains(transferType))
				 throw new KSPException(ErrorConstants.US316_errorCode, "transactionType parametresi 'B' veya 'S' olmalıdır.");
	}
}
