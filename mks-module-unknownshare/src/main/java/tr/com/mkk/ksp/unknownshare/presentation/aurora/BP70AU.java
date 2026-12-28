package tr.com.mkk.ksp.unknownshare.presentation.aurora;

import static tr.com.mkk.ksp.common.intface.KSPConstants.BILINMEYEN_PAYLAR;
import static tr.com.mkk.ksp.common.intface.KSPConstants.EVET;
import static tr.com.mkk.ksp.common.intface.KSPConstants.HISSE_SENEDI_PIYASASI;
import static tr.com.mkk.ksp.common.intface.KSPConstants.KALAN_IPTAL;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MESSAGE_PARAM_MESSAGE_ID;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MICS_XIST;
import static tr.com.mkk.ksp.common.intface.KSPConstants.NDAY_BEFORE;
import static tr.com.mkk.ksp.common.intface.KSPConstants.OP_STAT_ONAY;
import static tr.com.mkk.ksp.common.intface.KSPConstants.SERBEST;
import static tr.com.mkk.ksp.common.intface.KSPConstants.TAV;
import static tr.com.mkk.ksp.common.intface.KSPConstants.TUMU_IPTAL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BALANCE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BALANCE_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DETAIL_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FROM_BP74;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INST_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INST_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INST_STAT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REMAINDER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SETTLEMENT_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SUB_ACC_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TOTAL_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TRADE_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_VALOR_DATE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_BAN_STAT;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_INST_STAT_LIST;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MBR_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_SETTLEMENT_DATE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_SETT_DATE_MINUS_1;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_SETT_DATE_MINUS_2;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_SUB_ACC_CODE_LIST;

import java.math.BigDecimal;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.NativeQuery;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.SettlementCalendarUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.unknownshare.internal.UnknownShareConstants;
import tr.com.mkk.ksp.unknownshare.internal.UnknownShareUtil;

public class BP70AU extends AuroraScreenUI {

	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_BP70_GET_TRADE_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_BP70_GET_TRADE_LIST)
	public static CSBag getTradeList(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		
		try {
			String mbrID          = inBag.get(PARAM_KEY_MBR_ID).toString();
			String mbrAccNo       = inBag.get(PARAM_KEY_MBR_ACC_NO).toString();
			String isin           = inBag.get(PARAM_KEY_ISIN).toString();
			boolean fromBP74      = inBag.existsBagKey(PARAM_KEY_FROM_BP74);
			String settlementDate = inBag.get(PARAM_KEY_SETTLEMENT_DATE).toString();
			String settDateMinus1 = SettlementCalendarUtil.getSettlementDateNdayBeforeAfter(settlementDate, MICS_XIST, HISSE_SENEDI_PIYASASI, NDAY_BEFORE, 1);
			String settDateMinus2 = SettlementCalendarUtil.getSettlementDateNdayBeforeAfter(settlementDate, MICS_XIST, HISSE_SENEDI_PIYASASI, NDAY_BEFORE, 2);
			
			StringBuilder queryBuilder = new StringBuilder();
            queryBuilder.append("SELECT TRADES.INST_ID,      ");
			queryBuilder.append("       TRADES.INST_CODE,    ");
			queryBuilder.append("       TRADES.INST_STAT,    ");
			queryBuilder.append("       TRADES.MBR_ID,       ");
			queryBuilder.append("       TRADES.MBR_ACC_NO,   ");
			queryBuilder.append("       TRADES.ISIN,         ");
			queryBuilder.append("       TRADES.ADD_DEF_CODE, ");
			queryBuilder.append("       TRADES.AMOUNT,       ");
			queryBuilder.append("       TRADES.REMAINDER,    ");
			queryBuilder.append("       TO_CHAR(TRADES.VL_END_DATE, 'DD.MM.YYYY') ");
			queryBuilder.append(" FROM (                     ");
			
			// Standart
			queryBuilder.append(getTradeQueryPart(fromBP74)   );
			
			if(fromBP74) {
				queryBuilder.append(" UNION ALL              ");
				queryBuilder.append(getBP74TradeQueryPart()   );
			}
				
			queryBuilder.append(" ) TRADES                   ");
			
			queryBuilder.append(" WHERE TRADES.INST_STAT  NOT IN (:instStatList) ");
			queryBuilder.append("   AND TRADES.OP_STAT         = :opStat          ");
			queryBuilder.append("   AND TRADES.BAN_OP_STAT     = :banStat         ");
			queryBuilder.append("   AND TRADES.MBR_ID          = :mbrId           ");
			queryBuilder.append("   AND (TRADES.BAN_START_DATE = TO_DATE (:settDateMinus1, 'YYYYMMDD') OR  TRADES.BAN_START_DATE = TO_DATE (:settDateMinus2, 'YYYYMMDD')) ");
			
			if(StringUtils.isNotBlank(mbrAccNo))
				queryBuilder.append(" AND TRADES.MBR_ACC_NO = :mbrAccNo ");
			
			if(StringUtils.isNotBlank(isin))
				queryBuilder.append(" AND TRADES.ISIN = :isin ");
			
			queryBuilder.append(" GROUP BY TRADES.INST_ID, TRADES.INST_CODE, TRADES.INST_STAT, TRADES.MBR_ID, TRADES.MBR_ACC_NO, TRADES.ISIN, TRADES.ADD_DEF_CODE, TRADES.AMOUNT, TRADES.REMAINDER, TRADES.VL_END_DATE ");
			queryBuilder.append(" ORDER BY TRADES.INST_CODE, TRADES.VL_END_DATE ");
			
			Session session = HibernateUtil.getSession();
			
			NativeQuery<Object[]> query = session.createSQLQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_OP_STAT          , OP_STAT_ONAY);
			query.setParameter(QUERY_PARAM_BAN_STAT         , EVET);
			query.setParameter(QUERY_PARAM_MBR_ID           , mbrID);
			query.setParameter(QUERY_PARAM_SETTLEMENT_DATE  , settlementDate);
			query.setParameter(QUERY_PARAM_SETT_DATE_MINUS_1, settDateMinus1);
			query.setParameter(QUERY_PARAM_SETT_DATE_MINUS_2, settDateMinus2);
			query.setParameterList(QUERY_PARAM_INST_STAT_LIST, new String[] { KALAN_IPTAL, TUMU_IPTAL });
			
			if(StringUtils.isNotBlank(mbrAccNo))
				query.setParameter(QUERY_PARAM_MBR_ACC_NO, mbrAccNo);
			
			if(StringUtils.isNotBlank(isin))
				query.setParameter(QUERY_PARAM_ISIN, isin);
			
			List<Object[]> resultList = query.list();
			
			int index = 0;
			for (Object[] rowValue : resultList) {
				outBag.put(PARAM_KEY_TRADE_LIST, index, PARAM_KEY_INST_ID      , Tools.defaultEmptyIfNull(rowValue[0]));
				outBag.put(PARAM_KEY_TRADE_LIST, index, PARAM_KEY_INST_CODE    , Tools.defaultEmptyIfNull(rowValue[1]));
				outBag.put(PARAM_KEY_TRADE_LIST, index, PARAM_KEY_INST_STAT    , Tools.defaultEmptyIfNull(rowValue[2]));
				outBag.put(PARAM_KEY_TRADE_LIST, index, PARAM_KEY_MBR_ID       , Tools.defaultEmptyIfNull(rowValue[3]));
				outBag.put(PARAM_KEY_TRADE_LIST, index, PARAM_KEY_MBR_ACC_NO   , Tools.defaultEmptyIfNull(rowValue[4]));
				outBag.put(PARAM_KEY_TRADE_LIST, index, PARAM_KEY_ISIN         , Tools.defaultEmptyIfNull(rowValue[5]));
				outBag.put(PARAM_KEY_TRADE_LIST, index, PARAM_KEY_ADD_DEF_CODE , Tools.defaultEmptyIfNull(rowValue[6]));
				outBag.put(PARAM_KEY_TRADE_LIST, index, PARAM_KEY_AMOUNT       , Tools.defaultEmptyIfNull(rowValue[7]));
				outBag.put(PARAM_KEY_TRADE_LIST, index, PARAM_KEY_REMAINDER    , Tools.defaultEmptyIfNull(rowValue[8]));
				outBag.put(PARAM_KEY_TRADE_LIST, index, PARAM_KEY_VALOR_DATE   , Tools.defaultEmptyIfNull(rowValue[9]));
				
				index++;
			}
			
		}
		catch (Exception e) {
			handleException(e);
		}
		
		return outBag;
	}

	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_BP70_GET_BALANCE_INFO, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_BP70_GET_BALANCE_INFO)
	public static CSBag getBalanceInfo(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		
		try {
			String mbrID          = inBag.get(PARAM_KEY_MBR_ID).toString();
			String mbrAccNo       = inBag.get(PARAM_KEY_MBR_ACC_NO).toString();
			String isin           = inBag.get(PARAM_KEY_ISIN).toString();
			
			if(StringUtils.isEmpty(mbrID) || StringUtils.isEmpty(mbrAccNo) || StringUtils.isEmpty(isin))
				return outBag;
			
			// For Balance Query Log
			createRemoteCallLog(inBag);
						
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("SELECT M.MBR_ID,                               ");
			queryBuilder.append("       AIM.MBR_ACC_NO,                         ");
			queryBuilder.append("       SA.SUB_ACC_CODE,                        ");
			queryBuilder.append("       I.ISIN,                                 ");
			queryBuilder.append("       SAD.ADD_DEF_CODE,                       ");
			queryBuilder.append("       B.BALANCE                               ");
			queryBuilder.append("  FROM BALANCES B,                             ");
			queryBuilder.append("       MEMBERS M,                              ");
			queryBuilder.append("       ACCS_IN_MBRS AIM,                       ");
			queryBuilder.append("       ISINS I,                                ");
			queryBuilder.append("       ISINS_MICS IM,                          ");
			queryBuilder.append("       SUB_ACCOUNTS SA,                        ");
			queryBuilder.append("       SEC_ADDITIONAL_DEFS SAD                 ");
			queryBuilder.append(" WHERE B.MBR_ID_OID = M.OBJID                  ");
			queryBuilder.append("   AND B.CSD_ACC_ID_OID   = AIM.CSD_ACC_ID_OID ");
			queryBuilder.append("   AND B.ISIN_MIC_OID     = IM.OBJID           ");
			queryBuilder.append("   AND IM.ISIN_OID        = I.OBJID            ");
			queryBuilder.append("   AND B.SUB_ACC_CODE_OID = SA.OBJID           ");
			queryBuilder.append("   AND B.ADD_DEF_CODE_OID = SAD.OBJID          ");
			queryBuilder.append("   AND M.RECORD_STATUS    = 'A'                ");
			queryBuilder.append("   AND AIM.RECORD_STATUS  = 'A'                ");
			queryBuilder.append("   AND I.RECORD_STATUS    = 'A'                ");
			queryBuilder.append("   AND IM.RECORD_STATUS   = 'A'                ");
			queryBuilder.append("   AND SA.RECORD_STATUS   = 'A'                ");
			queryBuilder.append("   AND SAD.RECORD_STATUS  = 'A'                ");
			queryBuilder.append("   AND B.IS_LAST          = 'E'                ");
			queryBuilder.append("   AND B.BALANCE          > 0                  ");
			queryBuilder.append("   AND M.MBR_ID           = :mbrId             ");
			queryBuilder.append("   AND AIM.MBR_ACC_NO     = :mbrAccNo          ");
			queryBuilder.append("   AND I.ISIN             = :isin              ");
			queryBuilder.append("   AND SA.SUB_ACC_CODE IN (:subAccCodeList)    ");
			
			Session session = HibernateUtil.getSession();
			
			NativeQuery<Object[]> query = session.createSQLQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_MBR_ID     , mbrID);
			query.setParameter(QUERY_PARAM_MBR_ACC_NO , mbrAccNo);
			query.setParameter(QUERY_PARAM_ISIN       , isin);
			query.setParameterList(QUERY_PARAM_SUB_ACC_CODE_LIST, new String[] { SERBEST, TAV });
			
			List<Object[]> resultList = query.list();
			
			int index = 0;
			for (Object[] rowValue : resultList) {
				outBag.put(PARAM_KEY_BALANCE_LIST, index, PARAM_KEY_MBR_ID       , Tools.defaultEmptyIfNull(rowValue[0]));
				outBag.put(PARAM_KEY_BALANCE_LIST, index, PARAM_KEY_MBR_ACC_NO   , Tools.defaultEmptyIfNull(rowValue[1]));
				outBag.put(PARAM_KEY_BALANCE_LIST, index, PARAM_KEY_SUB_ACC_CODE , Tools.defaultEmptyIfNull(rowValue[2]));
				outBag.put(PARAM_KEY_BALANCE_LIST, index, PARAM_KEY_ISIN         , Tools.defaultEmptyIfNull(rowValue[3]));
				outBag.put(PARAM_KEY_BALANCE_LIST, index, PARAM_KEY_ADD_DEF_CODE , Tools.defaultEmptyIfNull(rowValue[4]));
				outBag.put(PARAM_KEY_BALANCE_LIST, index, PARAM_KEY_BALANCE      , Tools.defaultEmptyIfNull(rowValue[5]));
				index++;
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		
		return outBag;
	}
		
	@AuroraService(serviceName = AuroraServiceEnum.MKK_BP70_CREATE_NEW_TRADE_TRANSFORM)
	public static CSBag createNewTradeTransform(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			SP messageSP = createMessage(inBag, BILINMEYEN_PAYLAR, UnknownShareConstants.PURPOSE_BP70_NEW_INV_TRADE_TRANSFORM);
			
			if(StringUtils.isEmpty(inBag.get(PARAM_KEY_MBR_ID).toString()) || StringUtils.isEmpty(inBag.get(PARAM_KEY_MBR_ACC_NO).toString()) || StringUtils.isEmpty(inBag.get(PARAM_KEY_ISIN).toString()))
				ExceptionHandler.throwCSException("İşlem yapabilmek için lütfen giriş yapınız.");
					
			SP serviceSP = new SP(messageSP);
			serviceSP.setServiceName(MksServiceEnum.BP70_PROCESS_INV_TRADE_TRANSFORMATION);
			serviceSP.put(PARAM_KEY_SETTLEMENT_DATE , new MKKDateTime(true).toDateString());
			serviceSP.put(PARAM_KEY_MBR_ID          , inBag.get(PARAM_KEY_MBR_ID).toString());
			serviceSP.put(PARAM_KEY_MBR_ACC_NO      , inBag.get(PARAM_KEY_MBR_ACC_NO).toString());
			serviceSP.put(PARAM_KEY_ISIN            , inBag.get(PARAM_KEY_ISIN).toString());
			serviceSP.put(PARAM_KEY_TOTAL_AMOUNT    , inBag.get(PARAM_KEY_TOTAL_AMOUNT).toBigDecimal());
			
			// Details
			int index = 0;
			BigDecimal totalTransAmount = BigDecimal.ZERO;
			for (int i = 0; i < inBag.getSize(PARAM_KEY_DETAIL_LIST); i++) {
				if(UnknownShareUtil.convert2BigDecimal(inBag.get(PARAM_KEY_DETAIL_LIST, i , PARAM_KEY_AMOUNT).toString()).compareTo(BigDecimal.ZERO) > 0) { 
					serviceSP.put(PARAM_KEY_DETAIL_LIST, index, PARAM_KEY_ADD_DEF_CODE, inBag.get(PARAM_KEY_DETAIL_LIST, i, PARAM_KEY_ADD_DEF_CODE).toString());
					serviceSP.put(PARAM_KEY_DETAIL_LIST, index, PARAM_KEY_SUB_ACC_CODE, inBag.get(PARAM_KEY_DETAIL_LIST, i, PARAM_KEY_SUB_ACC_CODE).toString());
					serviceSP.put(PARAM_KEY_DETAIL_LIST, index, PARAM_KEY_AMOUNT      ,new BigDecimal( inBag.get(PARAM_KEY_DETAIL_LIST, i, PARAM_KEY_AMOUNT).toString()));
					index++;
					totalTransAmount = totalTransAmount.add(new BigDecimal(inBag.get(PARAM_KEY_DETAIL_LIST, i, PARAM_KEY_AMOUNT).toString()));
				}
			}
			
			if(index == 0)
				ExceptionHandler.throwCSException("İşlem yapabilmek için lütfen dönüşüm adedi giriniz.");
			
			if(totalTransAmount.compareTo(inBag.get(PARAM_KEY_TOTAL_AMOUNT).toBigDecimal()) != 0)
				throw new KSPException(ErrorConstants.BP100_errorCode, "Girilen Toplam Dönüşüm Adedi değeri, Borç Kapatma talimatındaki Kalan Adet bilgisine eşit olmalıdır.");
			
			ServiceExecuter.execute(serviceSP);
			
			createSuccessScreenMessage(outBag, messageSP.getAsString(MESSAGE_PARAM_MESSAGE_ID));
		}
		catch (Exception e) {
			handleException(e);
		}
		
		return outBag;
	}
	
	private static String getTradeQueryPart(boolean fromBP74) {
		
		StringBuilder queryBuilder = new StringBuilder();
		queryBuilder.append("SELECT INS.INST_ID,                                  ");
		queryBuilder.append("       IC.INST_CODE,                                 ");
		queryBuilder.append("       INS.INST_STAT,                                ");
		queryBuilder.append("       M.MBR_ID,                                     ");
		queryBuilder.append("       AIM.MBR_ACC_NO,                               ");
		queryBuilder.append("       I.ISIN,                                       ");
		queryBuilder.append("       SAD.ADD_DEF_CODE,                             ");
		queryBuilder.append("       INS.AMOUNT,                                   ");
		queryBuilder.append("       INS.REMAINDER,                                ");
		queryBuilder.append("       INS.VL_END_DATE,                              ");
		queryBuilder.append("       EB.OP_STAT,                                   ");
		queryBuilder.append("       EB.BAN_OP_STAT,                               ");
		queryBuilder.append("       EB.BAN_START_DATE                             ");
		queryBuilder.append("  FROM INSTRUCTIONS INS,                             ");
		queryBuilder.append("       MEMBERS M,                                    ");
		queryBuilder.append("       ACCS_IN_MBRS AIM,                             ");
		queryBuilder.append("       ISINS I,                                      ");
		queryBuilder.append("       ISINS_MICS IM,                                ");
		queryBuilder.append("       INST_CODES IC,                                ");
		queryBuilder.append("       SEC_ADDITIONAL_DEFS SAD,                      ");
		queryBuilder.append("       ACCOUNT_IDENTITIES AI,                        ");
		queryBuilder.append("       EXCHANGE_BANS EB                              ");
		queryBuilder.append(" WHERE INS.FROM_MBR_ID_OID = M.OBJID                 ");
		queryBuilder.append("   AND INS.FROM_CSD_ACC_ID_OID = AIM.CSD_ACC_ID_OID  ");
		queryBuilder.append("   AND INS.ISIN_MIC_OID = IM.OBJID                   ");
		queryBuilder.append("   AND INS.INST_CODE_OID = IC.OBJID                  ");
		queryBuilder.append("   AND INS.ADD_DEF_CODE_OID = SAD.OBJID              ");
		queryBuilder.append("   AND IM.ISIN_OID = I.OBJID                         ");
		queryBuilder.append("   AND AIM.CSD_ACC_ID_OID = AI.CSD_ACC_ID_OID        ");
		queryBuilder.append("   AND EB.REGISTRY_NO_OID = AI.REGISTRY_NO_OID       ");
		queryBuilder.append("   AND INS.RECORD_STATUS = 'A'                       ");
		queryBuilder.append("   AND M.RECORD_STATUS   = 'A'                       ");
		queryBuilder.append("   AND AIM.RECORD_STATUS = 'A'                       ");
		queryBuilder.append("   AND I.RECORD_STATUS   = 'A'                       ");
		queryBuilder.append("   AND IM.RECORD_STATUS  = 'A'                       ");
		queryBuilder.append("   AND IC.RECORD_STATUS  = 'A'                       ");
		queryBuilder.append("   AND AI.RECORD_STATUS  = 'A'                       ");
		queryBuilder.append("   AND EB.RECORD_STATUS  = 'A'                       ");
		queryBuilder.append("   AND IC.INST_CODE      IN ('YBSAC', 'BTSAC')       ");
		if(fromBP74)
			queryBuilder.append(" AND (INS.VL_END_DATE = TO_DATE (:settlementDate, 'YYYYMMDD') OR INS.VL_END_DATE = TO_DATE (:settDateMinus1, 'YYYYMMDD'))");
		else
			queryBuilder.append(" AND INS.VL_END_DATE  = TO_DATE (:settlementDate, 'YYYYMMDD') ");
	
		return queryBuilder.toString();
	}
	
	private static String getBP74TradeQueryPart() {
		
		StringBuilder queryBuilder = new StringBuilder();
		queryBuilder.append("SELECT INS.INST_ID,                                  ");
		queryBuilder.append("       IC.INST_CODE,                                 ");
		queryBuilder.append("       INS.INST_STAT,                                ");
		queryBuilder.append("       M.MBR_ID,                                     ");
		queryBuilder.append("       AIM.MBR_ACC_NO,                               ");
		queryBuilder.append("       I.ISIN,                                       ");
		queryBuilder.append("       SAD.ADD_DEF_CODE,                             ");
		queryBuilder.append("       INS.AMOUNT,                                   ");
		queryBuilder.append("       INS.REMAINDER,                                ");
		queryBuilder.append("       INS.VL_END_DATE,                              ");
		queryBuilder.append("       EB.OP_STAT,                                   ");
		queryBuilder.append("       EB.BAN_OP_STAT,                               ");
		queryBuilder.append("       EB.BAN_START_DATE                             ");
		queryBuilder.append("  FROM INSTRUCTIONS INS,                             ");
		queryBuilder.append("       MEMBERS M,                                    ");
		queryBuilder.append("       ACCS_IN_MBRS AIM,                             ");
		queryBuilder.append("       ISINS I,                                      ");
		queryBuilder.append("       ISINS_MICS IM,                                ");
		queryBuilder.append("       INST_CODES IC,                                ");
		queryBuilder.append("       SEC_ADDITIONAL_DEFS SAD,                      ");
		queryBuilder.append("       ACCOUNT_IDENTITIES AI,                        ");
		queryBuilder.append("       EXCHANGE_BANS EB                              ");
		queryBuilder.append(" WHERE INS.TO_MBR_ID_OID = M.OBJID                   ");
		queryBuilder.append("   AND INS.TO_CSD_ACC_ID_OID = AIM.CSD_ACC_ID_OID    ");
		queryBuilder.append("   AND INS.ISIN_MIC_OID = IM.OBJID                   ");
		queryBuilder.append("   AND INS.INST_CODE_OID = IC.OBJID                  ");
		queryBuilder.append("   AND INS.ADD_DEF_CODE_OID = SAD.OBJID              ");
		queryBuilder.append("   AND IM.ISIN_OID = I.OBJID                         ");
		queryBuilder.append("   AND AIM.CSD_ACC_ID_OID = AI.CSD_ACC_ID_OID        ");
		queryBuilder.append("   AND EB.REGISTRY_NO_OID = AI.REGISTRY_NO_OID       ");
		queryBuilder.append("   AND INS.RECORD_STATUS = 'A'                       ");
		queryBuilder.append("   AND M.RECORD_STATUS   = 'A'                       ");
		queryBuilder.append("   AND AIM.RECORD_STATUS = 'A'                       ");
		queryBuilder.append("   AND I.RECORD_STATUS   = 'A'                       ");
		queryBuilder.append("   AND IM.RECORD_STATUS  = 'A'                       ");
		queryBuilder.append("   AND IC.RECORD_STATUS  = 'A'                       ");
		queryBuilder.append("   AND AI.RECORD_STATUS  = 'A'                       ");
		queryBuilder.append("   AND EB.RECORD_STATUS  = 'A'                       ");
		queryBuilder.append("   AND IC.INST_CODE      IN ('YBALC', 'BTALC')       ");
		queryBuilder.append("   AND (INS.VL_END_DATE  = TO_DATE (:settlementDate, 'YYYYMMDD') OR INS.VL_END_DATE = TO_DATE (:settDateMinus1, 'YYYYMMDD'))");
	
		return queryBuilder.toString();
	}
	
}