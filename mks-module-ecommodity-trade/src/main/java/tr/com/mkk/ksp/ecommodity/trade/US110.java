package tr.com.mkk.ksp.ecommodity.trade;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_BANN_STAT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_DORMANT_STAT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DC_FLAG;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ERROR_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TOTAL_COUNT;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ADD_DEF_CODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_DC_FLAG;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MBR_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ORDER_ID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_SETTLEMENT_DATE;

import java.math.BigDecimal;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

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
import tr.com.mkk.ksp.core.model.ErrorCodeModel;
import tr.com.mkk.ksp.ecommodity.internal.USUtil;
import tr.com.mkk.ksp.ecommodity.trade.internal.TuribTradeConstants;
import tr.com.mkk.ksp.ecommoditytrade.orm.ECTradeOrder;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

public class US110 implements KSPConstants {

	private US110() {
	}
	
	public static void processTradeBlockForOrgMarket(SP spIn) throws KSPException {
		try {
			// From incoming SP
			BigDecimal orderId      = spIn.get(PARAM_KEY_ORDER_ID).toBigDecimal();
			String memberCode       = spIn.getAsString(PARAM_KEY_MEMBER_CODE);
			String mbrAccNo         = spIn.getAsString(PARAM_KEY_MBR_ACC_NO);
			String isin             = spIn.getAsString(PARAM_KEY_ISIN);
			String addDefCode       = spIn.getAsString(PARAM_KEY_ADD_DEF_CODE);
			String dcFlag           = spIn.getAsString(PARAM_KEY_DC_FLAG);
			BigDecimal amount       = spIn.get(PARAM_KEY_AMOUNT).toBigDecimal();
			BigDecimal totalCount   = spIn.existsAndNotBlank(PARAM_KEY_TOTAL_COUNT) ? spIn.get(PARAM_KEY_TOTAL_COUNT).toBigDecimal() : BigDecimal.ZERO;
			
			// From message SP
			String messageOid       = spIn.getAsString(MESSAGE_PARAM_MESSAGE_OID);
			
			// --------------------------------------- VALIDATIONS -----------------------------------------------------------------------------------
			SP validationResultS    = validateRequest(spIn);
			
			String mbrOid           = validationResultS.getAsString(PARAM_KEY_MBR_OID);
			String csdAccIdOid      = validationResultS.getAsString(PARAM_KEY_ACC_OID);
			String isinMicOid       = validationResultS.getAsString(PARAM_KEY_ISIN_MIC_OID);
			String addDefCodeOid    = validationResultS.getAsString(PARAM_KEY_ADD_DEF_CODE_OID);
			String errorCode        = validationResultS.getAsStringNotFound(PARAM_KEY_ERROR_CODE);
			String upakTakasAccOid  = USUtil.getAccountOid(memberCode, HESAP_UPAK_TAKAS);
			
			USUtil.validateLastDepositDate(isin);
			
			// --------------------------------------- INSTRUCTION -----------------------------------------------------------------------------------
			String insCode;
			String senderAccNoOid;
			String senderSubAccNo;
			String receiverAccNoOid;
			String receiverSubAccNo;
			String priority;
			String startTime;
			String endTime;
			if (dcFlag.equals(KSPConstants.BORC)) {
				insCode          = ELUS_TURIB_VIRMAN_BLOKAJ_COZME_TALIMATI;
				senderAccNoOid   = csdAccIdOid;
				senderSubAccNo   = UPAK_BLOKAJ;
				receiverAccNoOid = upakTakasAccOid;
				receiverSubAccNo = SERBEST;
				priority         = TALIMAT_ONCELIK_UC;
				startTime        = CacheUtil.getGeneralParamValue("UPSAC_VL_START_TIME", DEFAULT_INST_START_TIME);
				endTime          = CacheUtil.getGeneralParamValue("UPSAC_VL_END_TIME"  , DEFAULT_INST_END_TIME);
			}
			else {
				insCode          = ELUS_TURIB_YATIRIMCI_ALACAK_AKTARIM_TALIMAT;
				senderAccNoOid   = upakTakasAccOid;
				senderSubAccNo   = SERBEST;
				receiverAccNoOid = StringUtils.isEmpty(errorCode) ? csdAccIdOid : USUtil.getAccountOid(memberCode, HESAP_UPAK_HATA);
				receiverSubAccNo = SERBEST;
				priority         = TALIMAT_ONCELIK_BES;
				startTime        = CacheUtil.getGeneralParamValue("UPALC_VL_START_TIME", DEFAULT_INST_START_TIME);
				endTime          = CacheUtil.getGeneralParamValue("UPALC_VL_END_TIME"  , DEFAULT_INST_END_TIME);
			}
			
			String instCodeOid       = USUtil.findInstructionCode(insCode).getAsString(PARAM_KEY_MKK_INST_CODE_OID);
			String senderSubAccOid   = USUtil.getSubAccountFromCode(senderSubAccNo);
			String receiverSubAccOid = USUtil.getSubAccountFromCode(receiverSubAccNo);
			String settlementDate    = new MKKDateTime().toDateString();
			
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
			        startTime,
			        settlementDate,
			        endTime,
			        EVET,
			        new BigDecimal(priority),
			        mbrOid,
			        mbrOid,
			        senderAccNoOid,
			        receiverAccNoOid,
			        isinMicOid,
			        senderSubAccOid,
			        receiverSubAccOid,
			        BigDecimal.ONE,
			        BigDecimal.ONE,
			        messageOid);
			
			String instOid = instSP.getAsString(PARAM_KEY_MKK_INST_OID);

			// --------------------------------------- DB Operations -----------------------------------------------------------------------------------
			// Add new record to ECTradeOrder
			ECTradeOrder tradeOrder = new ECTradeOrder();
			tradeOrder.setOrderId(orderId);
			tradeOrder.setMbrId(memberCode);
			tradeOrder.setMbrAccNo(mbrAccNo);
			tradeOrder.setIsin(isin);
			tradeOrder.setAddDefCode(addDefCode);
		    tradeOrder.setAmount(amount);
			tradeOrder.setMbrIdOid(mbrOid);
			tradeOrder.setCsdAccIdOid(csdAccIdOid);
			tradeOrder.setIsinMicOid(isinMicOid);
			tradeOrder.setAddDefCodeOid(addDefCodeOid);
			tradeOrder.setSettlementDate(settlementDate);
			tradeOrder.setInstOid(instOid);
			tradeOrder.setDcFlag(dcFlag);
			tradeOrder.setMsgIdOid(messageOid);
			tradeOrder.setMsgSeqNo(TuribTradeConstants.DEFAULT_SEQ_NO);
			tradeOrder.setTotalCount(totalCount);
			tradeOrder.setOpStat(KSPConstants.ACTIVE);
			tradeOrder.setEcTradeOrdersId(HibernateUtil.getSequenceValue(SEQ_EC_TRADE_ORDERS_ID));
			if (StringUtils.isEmpty(errorCode))
				tradeOrder.setErrorCodeOid(ErrorConstants._0000_errorCode);
			else
				tradeOrder.setErrorCodeOid(new ErrorCodeModel().findByErrorCode(errorCode).getObjid());
			
			Session session = HibernateUtil.getSession();
			session.save(tradeOrder);
			session.flush();
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.ERROR, String.format("makeOrgMarketMbrTradeOrder : SenderRef [ %s ] Error occured !!", spIn.getAsStringNotFound(MESSAGE_PARAM_SENDER_REFERENCE)), e);
			ExceptionHandler.throwException(e);
		}
	}
	
	private static SP validateRequest(SP spIn) throws KSPException {
		SP validationResultSP = new SP();
		
		// From incoming SP
		String settlementDate   = new MKKDateTime().toDateString();
		BigDecimal orderId      = spIn.get(PARAM_KEY_ORDER_ID).toBigDecimal();
		String memberCode       = spIn.getAsString(PARAM_KEY_MEMBER_CODE);
		String mbrAccNo         = spIn.getAsString(PARAM_KEY_MBR_ACC_NO);
		String isin             = spIn.getAsString(PARAM_KEY_ISIN);
		String addDefCode       = spIn.getAsString(PARAM_KEY_ADD_DEF_CODE);
		String dcFlag           = spIn.getAsString(PARAM_KEY_DC_FLAG);
		
		// From message SP
		String purpose          = spIn.getAsString(MESSAGE_PARAM_PURPOSE);
		String userType         = spIn.getAsString(MESSAGE_PARAM_SENDER_USER_TYPE);
					
		// OR44
		String memberOid = USUtil.getMemberOid(memberCode);
		if(StringUtils.isEmpty(memberOid))
			throw new KSPException(ErrorConstants.OR44_errorCode, "Üye geçerli olmalıdır.");
		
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
		
		if(isOrderIdExists(settlementDate, orderId))
			throw new KSPException(ErrorConstants.US110_errorCode, "Aynı takas tarihine ait orderId bulunmamalıdır.");
		
		BigDecimal existsOrderId = getECTradeOrderOrderId(settlementDate, memberCode, mbrAccNo, isin, addDefCode, dcFlag);
		if (existsOrderId != null)
			throw new KSPException(ErrorConstants.US111_errorCode,
			        "Takas Tarihi + Takas Tipi + Üye kodu + Yatırımcı Hesap No + ISIN kodu + Ek tanım bazında sistemde kayıt olmamalıdır. Mükerrer orderId: " + existsOrderId,
			        new String[] { String.valueOf(existsOrderId) });
		

		validationResultSP.put(PARAM_KEY_MBR_OID         , memberOid);
		validationResultSP.put(PARAM_KEY_ISIN_MIC_OID    , isinMicOid);
		validationResultSP.put(PARAM_KEY_ADD_DEF_CODE_OID, addDefCodeOid);

		// Putting Account validation results
		validationResultSP.putAll(makeAccountValidations(memberCode, mbrAccNo, dcFlag));
		
		return validationResultSP;
	}
	
	@SuppressWarnings("unchecked")
	private static boolean isOrderIdExists(String settlementDate, BigDecimal orderId) throws KSPException {
		try {
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select eto from ECTradeOrder eto            ");
			queryBuilder.append(" where eto.settlementDate = :settlementDate ");
			queryBuilder.append("   and eto.orderId        = :orderId        ");

			Session session = HibernateUtil.getSession();
			
			Query<ECTradeOrder> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_SETTLEMENT_DATE, settlementDate);
			query.setParameter(QUERY_PARAM_ORDER_ID, orderId);
			
			return !query.list().isEmpty();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return false;
	}
	
	@SuppressWarnings("unchecked")
	private static BigDecimal getECTradeOrderOrderId(String settlementDate, String memberId, String mbrAccNo, String isin, String addDefCode, String dcFlag) throws KSPException {
		try {
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select eto.orderId from ECTradeOrder eto    ");
			queryBuilder.append(" where eto.settlementDate = :settlementDate ");
			queryBuilder.append("   and eto.mbrId          = :mbrId          ");
			queryBuilder.append("   and eto.mbrAccNo       = :mbrAccNo       ");
			queryBuilder.append("   and eto.isin           = :isin           ");
			queryBuilder.append("   and eto.addDefCode     = :addDefCode     ");
			queryBuilder.append("   and eto.dcFlag         = :dcFlag         ");

			Session session = HibernateUtil.getSession();
			
			Query<BigDecimal> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_SETTLEMENT_DATE, settlementDate);
			query.setParameter(QUERY_PARAM_MBR_ID         , memberId);
			query.setParameter(QUERY_PARAM_MBR_ACC_NO     , mbrAccNo);
			query.setParameter(QUERY_PARAM_ISIN           , isin);
			query.setParameter(QUERY_PARAM_ADD_DEF_CODE   , addDefCode);
			query.setParameter(QUERY_PARAM_DC_FLAG        , dcFlag);
			
			List<BigDecimal> orderList =  query.list();
			if(!orderList.isEmpty())
				return orderList.get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return null;
	}
	
	private static SP makeAccountValidations(String mbrId, String accNo, String dcFlag) throws KSPException {
		SP accountValidationSP = new SP();
		
		try {
			SP serviceSP = new SP();
			serviceSP.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
			serviceSP.put(PARAM_KEY_MEMBER_ID, mbrId);
			serviceSP.put(PARAM_KEY_ACC_NO   , accNo);
			SP accountSP = ServiceExecuter.execute(serviceSP);

			String accOid    = "";
			String errorCode = "";
			if (!accountSP.isEmpty()) {
				accOid = accountSP.getAsString(PARAM_KEY_ACC_OID);

				String accOpStat      = accountSP.getAsString(PARAM_KEY_ACC_OP_STAT);
				String accBanStat     = accountSP.getAsString(PARAM_KEY_ACC_BANN_STAT);
				String accDormantStat = accountSP.getAsString(PARAM_KEY_ACC_DORMANT_STAT);

				if (!(accOpStat.equals(NORMAL) || accOpStat.equals(GECICI)))
					errorCode = ErrorConstants.Y019_errorCode;

				if (!accBanStat.equals(NORMAL_ISLEM_YAPABILIR))
					errorCode = ErrorConstants.Y011_errorCode;

				if (StringUtils.equalsIgnoreCase(accDormantStat, HESAP_HAREKETSIZ_HESAP) || StringUtils.equalsIgnoreCase(accDormantStat, HESAP_HAREKETSIZ_KIMLIKSIZ_HESAP))
					errorCode = ErrorConstants.Y183_errorCode;
			}
			else {
				if (dcFlag.equals(ALACAK))
					errorCode = ErrorConstants.Y179_errorCode;
				else
					throw new KSPException(ErrorConstants.Y001_errorCode, "Hesap tanımlı olmalıdır.");
			}
			
			accountValidationSP.put(PARAM_KEY_ACC_OID   , accOid);
			accountValidationSP.put(PARAM_KEY_ERROR_CODE, errorCode);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return accountValidationSP;
	}
}