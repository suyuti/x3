package tr.com.mkk.ksp.ecommodity.trade;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_GET_ALL_BALANCES;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SUB_ACC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TOTAL_BALANCE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ADD_DEF_CODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_SETTLEMENT_DATE;

import java.math.BigDecimal;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.NativeQuery;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.MemberModel;
import tr.com.mkk.ksp.ecommodity.internal.USUtil;
import tr.com.mkk.ksp.ecommodity.trade.internal.TuribTradeConstants;
import tr.com.mkk.ksp.ecommoditytrade.orm.ECTradeNetOrder;

public class US116 implements KSPConstants {

	private US116() {
	}
	
	public static void processDebtPaymentForOrgMarket(SP spIn) throws KSPException {
		try {
			// From incoming SP
			String memberCode     = spIn.getAsString(PARAM_KEY_MEMBER_CODE);
			String isin           = spIn.getAsString(PARAM_KEY_ISIN);
			String addDefCode     = spIn.getAsString(PARAM_KEY_ADD_DEF_CODE);
			BigDecimal amount     = spIn.get(PARAM_KEY_AMOUNT).toBigDecimal();
								  
			// From message SP    
			String messageOid     = spIn.getAsString(MESSAGE_PARAM_MESSAGE_OID);
			String purpose        = spIn.getAsString(MESSAGE_PARAM_PURPOSE);
			String userType       = spIn.getAsString(MESSAGE_PARAM_SENDER_USER_TYPE);
			String settlementDate = new MKKDateTime().toDateString();
			
			// OR44
			String mbrOid = USUtil.getMemberOid(memberCode);
			if(StringUtils.isEmpty(mbrOid))
				throw new KSPException(ErrorConstants.OR44_errorCode, "Üye geçerli olmalıdır.");
			
			// OR46 - SENDER
			String senderAccOid = USUtil.getAccountOid(memberCode, HESAP_UPAK_TAKAS);
			
			// OR46 - RECEIVER
			String receiverAccOid = USUtil.getAccountOid(TAKASBANK_CODE, HESAP_ORG_MARKET_TTTAH);

			// OR40
			String isinMicOid = USUtil.validateISIN(isin, MICS_ELUS, userType, ELUS, purpose);
						
			// US38
			SP elusIsinSP = USUtil.getElusIsinDetail(isin, MICS_ELUS);
			if (!elusIsinSP.existsKey(PARAM_KEY_ISIN_MIC_OID))
				throw new KSPException(ErrorConstants.US38_errorCode, "Kıymet ELÜS olmalı ve ELÜS ISIN Detay bilgileri girilmiş olmalıdır.");
			
			// TM407
			String addDefCodeOid = USUtil.getAddDefCodeOid(addDefCode);
			if (StringUtils.isBlank(addDefCodeOid))
				throw new KSPException(ErrorConstants.TM407_errorCode, "Ek Tanım kodu tanımlı olmalıdır");
			
			Boolean ex = getECTradeNetOrder(settlementDate, memberCode, isin, addDefCode);
			if (Boolean.TRUE.equals(ex))
				throw new KSPException(ErrorConstants.US114_errorCode,
				        "Üye Kodu, ISIN Kodu ve Ek Tanım bazında sistemde kayıt olmamalıdır.");
		
			String instCodeOid   = USUtil.findInstructionCode(ELUS_TURIB_BORC_KAPAMA_TALIMATI).getAsString(PARAM_KEY_MKK_INST_CODE_OID);
			String serbSubAccOid = USUtil.getSubAccountFromCode(SERBEST);
			String reciverMbrOid = new MemberModel().findByMbrId(TAKASBANK_CODE).getObjid();
			
			SP instSP = USUtil.createInstruction(
			        USUtil.getTalimatID(),
			        TuribTradeConstants.DEFAULT_SEQ_NO,
			        instCodeOid,
			        new MKKDateTime(true).toDateString(),
			        addDefCodeOid,
			        BEKLEYEN,
			        new MKKDateTime(false).toTimeString(),
			        amount,
			        amount,
			        new MKKDateTime(true).toDateString(),
			        CacheUtil.getGeneralParamValue("TUBCK_VL_START_TIME", DEFAULT_INST_START_TIME),
			        settlementDate,
			        CacheUtil.getGeneralParamValue("TUBCK_VL_END_TIME"  , DEFAULT_INST_END_TIME),
			        EVET,
			        new BigDecimal(TALIMAT_ONCELIK_DORT),
			        mbrOid,
			        reciverMbrOid,
			        senderAccOid,
			        receiverAccOid,
			        isinMicOid,
			        serbSubAccOid,
			        serbSubAccOid,
			        BigDecimal.ONE,
			        BigDecimal.ONE,
			        messageOid);
			
			String instOid = instSP.getAsString(PARAM_KEY_MKK_INST_OID);

			// Add new record to ECTradeNetOrder
			ECTradeNetOrder tradeNetOrder = new ECTradeNetOrder();
			tradeNetOrder.setMbrIdOid(mbrOid);
			tradeNetOrder.setIsinMicOid(isinMicOid);
			tradeNetOrder.setAddDefCodeOid(addDefCodeOid);
			tradeNetOrder.setFirstAmount(amount);
			tradeNetOrder.setSettlementDate(settlementDate);
			tradeNetOrder.setInstOid(instOid);
			tradeNetOrder.setDcFlag(TuribTradeConstants.DC_FLAG_DEBIT);
			// Set total blokage amount
			tradeNetOrder.setNetAmount(getMemberBlokageBalance(mbrOid, isinMicOid, addDefCodeOid)); 
			
			Session session = HibernateUtil.getSession();
			session.save(tradeNetOrder);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}
	
	private static BigDecimal getMemberBlokageBalance(String mbrOid, String isinMicOid, String addDefCodeOid) throws KSPException {
		SP balanceSP = new SP();
		balanceSP.setServiceName(MksServiceEnum.INSTRUCTION_GET_BALANCE);
		balanceSP.put(PARAM_KEY_MBR_ID_OID       , mbrOid);
		balanceSP.put(PARAM_KEY_ISIN_MIC_OID     , isinMicOid);
		balanceSP.put(PARAM_KEY_SUB_ACC_OID      , USUtil.getSubAccountFromCode(UPAK_BLOKAJ));
		balanceSP.put(PARAM_KEY_ADD_DEF_CODE_OID , addDefCodeOid);
		balanceSP.put(PARAM_KEY_GET_ALL_BALANCES , true);
		BigDecimal totalBalance = ServiceExecuter.execute(balanceSP).get(PARAM_KEY_TOTAL_BALANCE).toBigDecimal();
		
		return totalBalance.compareTo(BigDecimal.ZERO) > 0 ? totalBalance : BigDecimal.ZERO;  
	}
	
	@SuppressWarnings("unchecked")
	private static Boolean getECTradeNetOrder(String settlementDate, String mbrId, String isin, String addDefCode) throws KSPException {
		try {
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("SELECT etno.* FROM");
			queryBuilder.append(" EC_TRADE_NET_ORDERS etno,");
			queryBuilder.append(" MEMBERS m,");
			queryBuilder.append(" ISINS_MICS im,");
			queryBuilder.append(" ISINS i,");
			queryBuilder.append(" SEC_ADDITIONAL_DEFS sad");
			queryBuilder.append(" WHERE");
			queryBuilder.append(" TRUNC(etno.SETTLEMENT_DATE) = TO_DATE(:settlementDate , 'YYYYMMDD')");
			queryBuilder.append(" AND etno.MBR_ID_OID = m.OBJID");
			queryBuilder.append(" AND m.MBR_ID = :mbrId");
			queryBuilder.append(" AND i.OBJID = im.ISIN_OID");
			queryBuilder.append(" AND i.ISIN = :isin");
			queryBuilder.append(" AND im.OBJID = ETNO.ISIN_MIC_OID");
			queryBuilder.append(" AND etno.ADD_DEF_CODE_OID = SAD.OBJID");
			queryBuilder.append(" AND sad.ADD_DEF_CODE = :addDefCode");
			queryBuilder.append(" AND etno.RECORD_STATUS = 'A'");
			queryBuilder.append(" AND m.RECORD_STATUS = 'A'");
			queryBuilder.append(" AND im.RECORD_STATUS = 'A'");
			queryBuilder.append(" AND i.RECORD_STATUS = 'A'");
			queryBuilder.append(" AND sad.RECORD_STATUS = 'A'");

			Session session = HibernateUtil.getSession();
			
			NativeQuery<Object[]> query = session.createNativeQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_SETTLEMENT_DATE, settlementDate);
			query.setParameter(QUERY_PARAM_MBR_ID         , mbrId);
			query.setParameter(QUERY_PARAM_ISIN           , isin);
			query.setParameter(QUERY_PARAM_ADD_DEF_CODE   , addDefCode);
			
			List<Object[]> list = query.list();
			if(!list.isEmpty())
				return Boolean.TRUE;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return Boolean.FALSE;
	}
}