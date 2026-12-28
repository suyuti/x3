package tr.com.mkk.ksp.ecommodity.trade;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BUYER_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BUYER_ACC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BUYER_MEMBER_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BUYER_MEMBER_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CONTRACT_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CONTRACT_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DAY_COUNT_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DEPO_DAY_COUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ERROR_CODE_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SELLER_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SELLER_ACC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SELLER_MEMBER_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SELLER_MEMBER_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SETTLEMENT_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TRANSACTION_DATE;
import static tr.com.mkk.ksp.ecommodity.internal.TuribServiceParamConstants.SERVICE_PARAM_AMOUNT;
import static tr.com.mkk.ksp.ecommodity.internal.TuribServiceParamConstants.SERVICE_PARAM_CONTRACT_NO;
import static tr.com.mkk.ksp.ecommodity.internal.TuribServiceParamConstants.SERVICE_PARAM_DEPO_DAY_COUNT;
import static tr.com.mkk.ksp.ecommodity.internal.TuribServiceParamConstants.SERVICE_PARAM_DEPO_DAY_COUNT_INFO;
import static tr.com.mkk.ksp.ecommodity.internal.TuribServiceParamConstants.SERVICE_PARAM_DEPO_DAY_COUNT_LIST;
import static tr.com.mkk.ksp.ecommodity.internal.TuribServiceParamConstants.SERVICE_PARAM_ERROR_CODE;
import static tr.com.mkk.ksp.ecommodity.internal.TuribServiceParamConstants.SERVICE_PARAM_ERROR_DESC;
import static tr.com.mkk.ksp.ecommodity.internal.TuribServiceParamConstants.SERVICE_PARAM_ERROR_INFO;
import static tr.com.mkk.ksp.ecommodity.internal.TuribServiceParamConstants.SERVICE_PARAM_ERROR_LIST;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.EntityUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.orm.ErrorCode;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.ecommodity.internal.TuribUtil;
import tr.com.mkk.ksp.ecommodity.internal.USConstants;
import tr.com.mkk.ksp.ecommodity.internal.USUtil;
import tr.com.mkk.ksp.ecommodity.orm.ECInvGrossPreOrder;
import tr.com.mkk.ksp.ecommodity.orm.ECInvGrossPreOrderDgs;
import tr.com.mkk.ksp.ecommodity.orm.ECInvGrossPreOrderError;
import tr.com.mkk.ksp.ecommodity.trade.internal.TuribTradeConstants;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.EcommodityTrade)
public class US242 implements KSPConstants, USConstants {

	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.US242_ELUS_CREATE_CONTRACT)
	public SP createContract(SP spIn) throws KSPException {
		SP spOut = new SP();
		try {
			// Validate request and get objid fields
			SP validationResultSP = validateRequest(spIn);

			// Has validation errors !!
			boolean isValidationFailed = validationResultSP.getListSize(SERVICE_PARAM_ERROR_LIST) > 0;
				
			// From incoming SP
			String contractNo       = spIn.getAsString(PARAM_KEY_CONTRACT_NO);
			String settlementDate   = spIn.getAsString(PARAM_KEY_SETTLEMENT_DATE);
			String transactionDate  = spIn.getAsString(PARAM_KEY_TRANSACTION_DATE);
			BigDecimal amount       = spIn.get(PARAM_KEY_AMOUNT).toBigDecimal();
			String contractType     = spIn.getAsString(PARAM_KEY_CONTRACT_TYPE);
			String messageOid       = spIn.getAsString(MESSAGE_PARAM_MESSAGE_OID);
			
			// From validation results
			String addDefCodeOid    = validationResultSP.getAsString(PARAM_KEY_ADD_DEF_CODE_OID);
			String isinMicOid       = validationResultSP.getAsString(PARAM_KEY_ISIN_MIC_OID);
			String sellerMbrOid     = validationResultSP.getAsString(PARAM_KEY_SELLER_MEMBER_OID);
			String sellerAccOid     = validationResultSP.getAsString(PARAM_KEY_SELLER_ACC_OID);
			String buyerMbrOid      = validationResultSP.getAsString(PARAM_KEY_BUYER_MEMBER_OID);
			String buyerAccOid      = validationResultSP.getAsString(PARAM_KEY_BUYER_ACC_OID);
			
			String instOid 				 = "";
			boolean isDepoDayCountExists = false;
			SP depositoryDayCountSP      = null;
			
			if (!isValidationFailed) {
				try {
					// Add default parameters
					addDefaultResponseParams(spOut, spIn);
								
					String instCode;
					String toSubAccountCode;
					if (TuribTradeConstants.CONTRACT_TYPE_ORGANIZE.equals(contractType)) {
						instCode = ELUS_TURIB_ORGANIZE_PIYASA_BLOKAJ_TALIMATI;
						toSubAccountCode = UPAK_BLOKAJ;
					}
					else {
						instCode = ELUS_SARTLI_PIYASA_BLOKAJ_TALIMATI;
						toSubAccountCode = SARTLI_PIYASA_BLOKAJ;
					}
					
					SP instSP = USUtil.createInstruction(
					        USUtil.getTalimatID(),
					        "1",
					        USUtil.findInstructionCode(instCode).getAsString(PARAM_KEY_MKK_INST_CODE_OID),
					        new MKKDateTime(true).toDateString(),
					        addDefCodeOid,
					        ANLIK,
					        new MKKDateTime(false).toTimeString(),
					        amount,
					        amount,
					        new MKKDateTime(true).toDateString(),
					        DEFAULT_INST_START_TIME,
					        settlementDate,
					        DEFAULT_INST_END_TIME,
					        HAYIR,
					        new BigDecimal(TALIMAT_ONCELIK_BES),
					        sellerMbrOid,
					        sellerMbrOid,
					        sellerAccOid,
					        sellerAccOid,
					        isinMicOid,
					        USUtil.getSubAccountFromCode(TURIB_BLOKAJ),
					        USUtil.getSubAccountFromCode(toSubAccountCode),
					        BigDecimal.ONE,
					        BigDecimal.ONE,
					        messageOid);
					
					instOid = instSP.getAsString(PARAM_KEY_MKK_INST_OID);

					// Get Depo Day Count from MKS
					depositoryDayCountSP = USUtil.getMKSDepoDayCount(settlementDate, instOid, null);

					if (depositoryDayCountSP.getSize(PARAM_KEY_DAY_COUNT_LIST) > 0) {
						isDepoDayCountExists = true;
						
						SP dayCountSP = createDepoDayCountInfoSP(depositoryDayCountSP);
						spOut.putTableCell(SERVICE_PARAM_DEPO_DAY_COUNT_LIST, 0, dayCountSP);
					}
					
					// Add Empty ErrorList
					spOut.putTableCell(SERVICE_PARAM_ERROR_LIST, 0, new SP());
				}
				catch (Exception e) {
					MkkLogger.log(MkkLevel.WARN, e);
					
					SP errorInfoSP = new SP();
					List<ErrorCode> errorCodeList = new ArrayList<>();
					addError2SP(errorInfoSP, errorCodeList, e);
					validationResultSP.putTableCell(SERVICE_PARAM_ERROR_LIST, 0, errorInfoSP);
					validationResultSP.putObject(PARAM_KEY_ERROR_CODE_LIST     , errorCodeList);
					
					isValidationFailed = true;
				}
			}
			
			Session session = HibernateUtil.getSession();
			
			// Add new record to ECInvGrossPreOrder
			ECInvGrossPreOrder preOrder = new ECInvGrossPreOrder();
			preOrder.setContractNo(contractNo);
			preOrder.setContractType(contractType);
			preOrder.setSellerMbrIdOid(sellerMbrOid);
			preOrder.setSellerCsdAccIdOid(sellerAccOid);
			preOrder.setBuyerMbrIdOid(buyerMbrOid);
			preOrder.setBuyerCsdAccIdOid(buyerAccOid);
			preOrder.setIsinMicOid(isinMicOid);
			preOrder.setAddDefCodeOid(addDefCodeOid);
			preOrder.setAmount(amount);
			preOrder.setSettlementDate(settlementDate);
			preOrder.setTransactionDate(StringUtils.isBlank(transactionDate) ? settlementDate : transactionDate);
			preOrder.setInstOid(instOid);
			preOrder.setDepoDayCountExists(isDepoDayCountExists ? EVET : HAYIR);
			preOrder.setOpStat(isValidationFailed ? OP_STAT_HATA : OP_STAT_ONAY);
		
			if (isDepoDayCountExists) {
				BigDecimal dgs;
				BigDecimal dgsAmount;
				for (int i = 0; i < depositoryDayCountSP.getSize(PARAM_KEY_DAY_COUNT_LIST); i++) {
					dgs = depositoryDayCountSP.get(PARAM_KEY_DAY_COUNT_LIST, i, PARAM_KEY_DEPO_DAY_COUNT).toBigDecimal();
					dgsAmount = depositoryDayCountSP.get(PARAM_KEY_DAY_COUNT_LIST, i, PARAM_KEY_AMOUNT).toBigDecimal();
					preOrder.addPreOrderDGS(new ECInvGrossPreOrderDgs(preOrder, dgsAmount, dgs));
				}
			}
			
			session.save(preOrder);
			session.flush();
			
			if (isValidationFailed) {
				List<ErrorCode> errorCodeList = (List<ErrorCode>) validationResultSP.getAsObject(PARAM_KEY_ERROR_CODE_LIST);
				for (ErrorCode errorCodeObj : errorCodeList) {
					ECInvGrossPreOrderError preOrderError = new ECInvGrossPreOrderError();
					preOrderError.setPreOrder(preOrder);
					preOrderError.setErrorCode(errorCodeObj.getErrorCode());
					preOrderError.setErrorCodeDesc(errorCodeObj.getErrorDesc());

					EntityUtil.saveOrUpdateEntity(preOrderError);
				}

				session.flush();
				
				// Clearing return SP
				validationResultSP.remove(PARAM_KEY_SELLER_MEMBER_OID);
				validationResultSP.remove(PARAM_KEY_SELLER_ACC_OID);
				validationResultSP.remove(PARAM_KEY_BUYER_MEMBER_OID);
				validationResultSP.remove(PARAM_KEY_BUYER_ACC_OID);
				validationResultSP.remove(PARAM_KEY_ISIN_MIC_OID);
				validationResultSP.remove(PARAM_KEY_ADD_DEF_CODE_OID);
				validationResultSP.remove(PARAM_KEY_ERROR_CODE_LIST);
				
				return validationResultSP;
			}
			
		}
		catch (Exception e) {
			USUtil.makeNotificationInNewTx(spIn, "1", e);
			ExceptionHandler.throwException(e);
		}
		
		return spOut;
	}

	private SP validateRequest(SP spIn) throws KSPException {
		String contractNo       = spIn.getAsString(PARAM_KEY_CONTRACT_NO);
		String settlementDate   = spIn.getAsString(PARAM_KEY_SETTLEMENT_DATE);
		String transactionDate  = spIn.getAsString(PARAM_KEY_TRANSACTION_DATE);
		String sellerMemberId   = spIn.getAsString(PARAM_KEY_SELLER_MEMBER_ID);
		String sellerAccNo      = spIn.getAsString(PARAM_KEY_SELLER_ACC_NO);
		String buyerMemberId    = spIn.getAsString(PARAM_KEY_BUYER_MEMBER_ID);
		String buyerAccNo       = spIn.getAsString(PARAM_KEY_BUYER_ACC_NO);
		String isin             = spIn.getAsString(PARAM_KEY_ISIN);
		String addDefCode       = spIn.getAsString(PARAM_KEY_ADD_DEF_CODE);
		
		String purpose          = spIn.getAsString(MESSAGE_PARAM_PURPOSE);
		String userType         = spIn.getAsString(MESSAGE_PARAM_SENDER_USER_TYPE);
		Date today              = new MKKDateTime(true).getTime();

		
		String sellerMbrOid       = "";
		String sellerAccOid       = "";
		String buyerMbrOid        = "";
		String buyerAccOid        = "";
		String isinMicOid         = "";
		String addDefCodeOid      = "";
		
		SP spOut = new SP();
		SP errorInfoSP = new SP();
		List<ErrorCode> errorCodeList = new ArrayList<>();
		
		// Add default parameters
		addDefaultResponseParams(spOut, spIn);
		
		// ---------------------------------------------------- 1.  Sözleşme no mükerrerlik kontrolü  ---------------------------------------------------------------
		try {
			// parameter come true for CreateContract
			ECInvGrossPreOrder invGrossPreOrder = TuribUtil.getInvGrossPreOrder(contractNo, true);

			if(invGrossPreOrder != null) {
				addError2SP(errorInfoSP, errorCodeList, ErrorConstants.US201_errorCode);
				
				SP depoDayCountSP = new SP();
				if(invGrossPreOrder.getPreOrderDGS() != null) {
					int index = 0;
					for (ECInvGrossPreOrderDgs preOrderDgs : invGrossPreOrder.getPreOrderDGS()) {
						depoDayCountSP.put(PARAM_KEY_DAY_COUNT_LIST, index, PARAM_KEY_AMOUNT, preOrderDgs.getAmount());
						depoDayCountSP.put(PARAM_KEY_DAY_COUNT_LIST, index, PARAM_KEY_DEPO_DAY_COUNT, preOrderDgs.getDepoDayCount());
						
						index++;
					}
				}
				
				SP dayCountInfoSP = createDepoDayCountInfoSP(depoDayCountSP);
				spOut.putTableCell(SERVICE_PARAM_DEPO_DAY_COUNT_LIST, 0, dayCountInfoSP);
			}
		}
		catch (Exception e) {
			addError2SP(errorInfoSP, errorCodeList, e);
		}
		
		// ---------------------------------------------------- 2.  Takas tarihi kontrolü ---------------------------------------------------------------------------
		try {
			if (MKKDateTimeUtil.parseMKKDateFormattedString(settlementDate).before(today))
				addError2SP(errorInfoSP, errorCodeList, ErrorConstants.US51_errorCode);
		}
		catch (Exception e) {
			addError2SP(errorInfoSP, errorCodeList, ErrorConstants.US51_errorCode);
		}
		
		try {
			USUtil.getExchTranDate(ELUS_PIYASASI, settlementDate);
		}
		catch (KSPException e) {
			addError2SP(errorInfoSP, errorCodeList, e);
		}
		
		// ---------------------------------------------------- 3. İşlem tarihi kontrolü ---------------------------------------------------------------------------
		try {
			// If not blank check format (YYYYMMDD)
			if (StringUtils.isNotBlank(transactionDate) && MKKDateTimeUtil.parseMKKDateFormattedString(transactionDate).before(today))
				addError2SP(errorInfoSP, errorCodeList, ErrorConstants.T065_errorCode);
		}
		catch (Exception e) {
			addError2SP(errorInfoSP, errorCodeList, ErrorConstants.T065_errorCode);
		}
		
		
		// ---------------------------------------------------- 4.  Gönderen üye kontrolü ----------------------------------------------------------------------------
		try {
			sellerMbrOid = USUtil.getMemberOid(sellerMemberId);
			if (StringUtils.isEmpty(sellerMbrOid))
				throw new KSPException(ErrorConstants.U001_errorCode, "Gönderen Üye kodu tanımlı olmalıdır.");
		}
		catch (Exception e) {
			addError2SP(errorInfoSP, errorCodeList, e);
		}
		
		// ---------------------------------------------------- 5.  Gönderen hesap kontrolü ---------------------------------------------------------------------------
		try {
			sellerAccOid = USUtil.getAccountOid(sellerMemberId, sellerAccNo);
			if (StringUtils.isEmpty(sellerAccOid))
				throw new KSPException(ErrorConstants.Y327_errorCode, "Gönderen hesap üyeye ait olmalıdır. Hesap No: {0} Uye Kodu: {1}", new String[] { sellerAccNo, sellerMemberId });
		}
		catch (Exception e) {
			addError2SP(errorInfoSP, errorCodeList, e);
		}
		
		// ---------------------------------------------------- 6.  Alıcı üye kontrolü ---------------------------------------------------------------------------------
		try {
			buyerMbrOid = USUtil.getMemberOid(buyerMemberId);
			if (StringUtils.isEmpty(buyerMbrOid))
				throw new KSPException(ErrorConstants.U052_errorCode, "Alan Üye kodu tanımlı olmalıdır.");
		}
		catch (Exception e) {
			addError2SP(errorInfoSP, errorCodeList, e);
		}
		
		// ---------------------------------------------------- 7.  Alıcı hesap kontrolü --------------------------------------------------------------------------------
		try {
			buyerAccOid = USUtil.getAccountOid(buyerMemberId, buyerAccNo);
			if (StringUtils.isEmpty(buyerAccOid))
				throw new KSPException(ErrorConstants.Y328_errorCode, "Alan hesap üyeye ait olmalıdır. Hesap No: {0} Uye Kodu: {1}", new String[] { buyerAccNo, buyerMemberId });
		}
		catch (Exception e) {
			addError2SP(errorInfoSP, errorCodeList, e);
		}

		// ---------------------------------------------------- 8.  Kıymet kontrolü --------------------------------------------------------------------------------------
		try {
			isinMicOid = USUtil.validateISIN(isin, MICS_ELUS, userType, ELUS, purpose);
		}
		catch (KSPException e) {
			isinMicOid = StringUtils.defaultString( USUtil.getIsinMicOid(isin,MICS_ELUS));
			addError2SP(errorInfoSP, errorCodeList, e);
		}
	
		// ---------------------------------------------------- 9.  Ek tanım kontrolü  -----------------------------------------------------------------------------------
		try {
			if (!StringUtils.equals(addDefCode, EK_TANIM_ACIK))
				throw new KSPException(ErrorConstants.US154_errorCode, "Ek tanım bilgisi 'A' olmalıdır.");
		}
		catch (KSPException e) {
			addError2SP(errorInfoSP, errorCodeList, e);
		}
		
		try {
			addDefCodeOid = USUtil.getAddDefCodeOid(addDefCode);
			if (StringUtils.isBlank(addDefCodeOid))
				addError2SP(errorInfoSP, errorCodeList, ErrorConstants.TM407_errorCode);
		}
		catch (KSPException e) {
			addError2SP(errorInfoSP, errorCodeList, e);
		}
		
		// ---------------------------------------------------- 10. Gönderen hesap ile alan hesabın farklı olması ----------------------------------------------------
		if (sellerMemberId.equals(buyerMemberId) && sellerAccNo.equals(buyerAccNo))
			addError2SP(errorInfoSP, errorCodeList, new KSPException(ErrorConstants.US82_errorCode, "Gönderen hesap ile alan Hesap bilgileri farklı olmalıdır. Uye Kodu: {0} Hesap No: {1}", new String[] { sellerMemberId, sellerAccNo }));
		
		spOut.put(PARAM_KEY_SELLER_MEMBER_OID , sellerMbrOid);
		spOut.put(PARAM_KEY_SELLER_ACC_OID    , sellerAccOid);
		spOut.put(PARAM_KEY_BUYER_MEMBER_OID  , buyerMbrOid);
		spOut.put(PARAM_KEY_BUYER_ACC_OID	  , buyerAccOid);
		spOut.put(PARAM_KEY_ISIN_MIC_OID	  , isinMicOid);
		spOut.put(PARAM_KEY_ADD_DEF_CODE_OID  , addDefCodeOid);

		if (errorInfoSP.getListSize(SERVICE_PARAM_ERROR_INFO) > 0) {
			spOut.putTableCell(SERVICE_PARAM_ERROR_LIST, 0, errorInfoSP);
			spOut.putObject(PARAM_KEY_ERROR_CODE_LIST     , errorCodeList);	
		}
		
		// ---------------------------------------------------- 11. Son Depolama Tarihi Kontrolü----------------------------------------------------
		USUtil.validateLastDepositDate(isin);
		
		return spOut;
	}
	
	public static void addDefaultResponseParams(SP spOut, SP serviceSP) {
		try {
			spOut.put(SERVICE_PARAM_CONTRACT_NO, serviceSP.getAsString(PARAM_KEY_CONTRACT_NO));
			
			// Depo day count
			SP dayCountSP = new SP();
			dayCountSP.putTableCell(SERVICE_PARAM_DEPO_DAY_COUNT_INFO, 0, SERVICE_PARAM_AMOUNT, serviceSP.getAsString(PARAM_KEY_AMOUNT));
			dayCountSP.putTableCell(SERVICE_PARAM_DEPO_DAY_COUNT_INFO, 0, SERVICE_PARAM_DEPO_DAY_COUNT, -1);
			
			spOut.putTableCell(SERVICE_PARAM_DEPO_DAY_COUNT_LIST, 0, dayCountSP);
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "addDefaultResponseParams >> Error occured !!", e);
		}
	}

	private void addError2SP(SP errorInfoSP, List<ErrorCode> errorCodeList, String errorCode) {
		addError2SP(errorInfoSP, errorCodeList, new KSPException(errorCode, ""));
	}
	
	private void addError2SP(SP errorInfoSP, List<ErrorCode> errorCodeList, Exception cause) {
		addError2SP(errorInfoSP, errorCodeList, new KSPException(cause));
	}

	private void addError2SP(SP errorInfoSP, List<ErrorCode> errorCodeList, KSPException kspExc) {
		String errorCode = kspExc.getCode();
		String errorDesc = kspExc.getCause() != null ? kspExc.getCause().getLocalizedMessage() : kspExc.getLocalizedMessage();
		
		errorCodeList.add(new ErrorCode(errorCode, errorDesc, "", "", ""));
		
		if (errorDesc.contains(": "))
			errorDesc = errorDesc.substring(errorDesc.indexOf(": ") + 2);
		
		int errorIndex = errorInfoSP.getListSize(SERVICE_PARAM_ERROR_INFO);
		errorInfoSP.putTableCell(SERVICE_PARAM_ERROR_INFO, errorIndex, SERVICE_PARAM_ERROR_CODE, errorCode);
		errorInfoSP.putTableCell(SERVICE_PARAM_ERROR_INFO, errorIndex, SERVICE_PARAM_ERROR_DESC, errorDesc);
	}
	
	private SP createDepoDayCountInfoSP(SP depositoryDayCountSP) throws KSPException {
		SP dayCountInfoSP = new SP();
		// DAY_COUNT_LIST >> AMOUNT, DEPO_DAY_COUNT
		for (int i = 0; i < depositoryDayCountSP.getSize(PARAM_KEY_DAY_COUNT_LIST); i++) {
			dayCountInfoSP.putTableCell(SERVICE_PARAM_DEPO_DAY_COUNT_INFO, i, SERVICE_PARAM_AMOUNT, depositoryDayCountSP.getAsString(PARAM_KEY_DAY_COUNT_LIST, i, PARAM_KEY_AMOUNT));
			dayCountInfoSP.putTableCell(SERVICE_PARAM_DEPO_DAY_COUNT_INFO, i, SERVICE_PARAM_DEPO_DAY_COUNT, depositoryDayCountSP.getAsString(PARAM_KEY_DAY_COUNT_LIST, i, PARAM_KEY_DEPO_DAY_COUNT));
		}

		return dayCountInfoSP;
	}
	
}