package tr.com.mkk.ksp.unknownshare;

import static tr.com.mkk.ksp.common.intface.KSPConstants.BILINMEYEN_PAYLAR;
import static tr.com.mkk.ksp.common.intface.KSPConstants.BP_ACCEPT;
import static tr.com.mkk.ksp.common.intface.KSPConstants.BP_APPROVE;
import static tr.com.mkk.ksp.common.intface.KSPConstants.BP_ENTER;
import static tr.com.mkk.ksp.common.intface.KSPConstants.BP_FIRST_ACCEPT;
import static tr.com.mkk.ksp.common.intface.KSPConstants.BP_FIRST_REFUSE;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MESSAGE_PARAM_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MESSAGE_PARAM_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MESSAGE_PARAM_SENDER_USER_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MICS_XIST;
import static tr.com.mkk.ksp.common.intface.KSPConstants.SENDER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DETAIL_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SETTLEMENT_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SUB_ACC_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SUB_ACC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TOTAL_AMOUNT;

import java.math.BigDecimal;

import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.orm.Account;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants;
import tr.com.mkk.ksp.common.orm.SubAccount;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.ksp.securities.orm.IsinsMic;
import tr.com.mkk.ksp.securities.orm.SecAdditionalDef;
import tr.com.mkk.ksp.unknownshare.internal.UnknownShareUtil;
import tr.com.mkk.ksp.unknownshare.orm.InvTradeTransform;
import tr.com.mkk.ksp.unknownshare.orm.InvTradeTransformDetail;

@Component(name = MksComponent.UnknownShare)
public class BP70 {

	@MksService(serviceName = MksServiceEnum.BP70_PROCESS_INV_TRADE_TRANSFORMATION)
	public SP createInvTradeTransform(SP spIn) throws KSPException {
		try {
			// Make validations for parameters
			SP validationResultSP = makeValidations(spIn);
			
			SP newTransformSP = new SP();
			newTransformSP.setServiceName(MksServiceEnum.BP70_CREATE_NEW_INV_TRADE_TRANSFORM);
			// Add params from incoming SP
			newTransformSP.putAll(spIn, new String[] { MESSAGE_PARAM_MESSAGE_OID, PARAM_KEY_SETTLEMENT_DATE, PARAM_KEY_TOTAL_AMOUNT });
			// Add params from validation SP
			newTransformSP.putAll(validationResultSP, new String[] { PARAM_KEY_MBR_OID, PARAM_KEY_ACC_OID, PARAM_KEY_ISIN_MIC_OID });
			
			// Create new InvTradeTransform record
			SP createdTransformSP = ServiceExecuter.execute(newTransformSP);
			
			SP newTransformDetailSP = new SP();
			newTransformDetailSP.setServiceName(MksServiceEnum.BP70_CREATE_NEW_INV_TRADE_TRANSFORM_DETAIL);
			newTransformDetailSP.put(PARAM_KEY_OBJID, createdTransformSP.get(PARAM_KEY_OBJID));
			for (int i = 0; i < validationResultSP.getSize(PARAM_KEY_DETAIL_LIST); i++) {
				newTransformDetailSP.put(PARAM_KEY_SUB_ACC_OID      , validationResultSP.get(PARAM_KEY_DETAIL_LIST, i, PARAM_KEY_SUB_ACC_OID));
				newTransformDetailSP.put(PARAM_KEY_ADD_DEF_CODE_OID , validationResultSP.get(PARAM_KEY_DETAIL_LIST, i, PARAM_KEY_ADD_DEF_CODE_OID));
				newTransformDetailSP.put(PARAM_KEY_AMOUNT           , validationResultSP.get(PARAM_KEY_DETAIL_LIST, i, PARAM_KEY_AMOUNT));
				
				ServiceExecuter.execute(newTransformDetailSP);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spIn;
	}
	
	@MksService(serviceName = MksServiceEnum.BP70_CREATE_NEW_INV_TRADE_TRANSFORM)
	public SP createNewInvTradeTransform(SP spIn) throws KSPException {
		SP spOut = new SP();
		try {
			String messageOid           = spIn.getAsString(MESSAGE_PARAM_MESSAGE_OID);
			String memberOid            = spIn.getAsString(PARAM_KEY_MBR_OID);
			String accountOid           = spIn.getAsString(PARAM_KEY_ACC_OID);
			String isinMicOid           = spIn.getAsString(PARAM_KEY_ISIN_MIC_OID);
			String settlementDate       = spIn.getAsString(PARAM_KEY_SETTLEMENT_DATE);
			BigDecimal totalTransAmount = spIn.get(PARAM_KEY_TOTAL_AMOUNT).toBigDecimal();
			
			Session session = HibernateUtil.getSession();
			
			InvTradeTransform invTradeTransform = new InvTradeTransform();
			invTradeTransform.setSettlementDate(settlementDate);
			invTradeTransform.setTotalTransAmount(totalTransAmount);
			invTradeTransform.setMember(session.get(Member.class, memberOid));
			invTradeTransform.setAccount(session.get(Account.class, accountOid));
			invTradeTransform.setIsinMic(session.get(IsinsMic.class, isinMicOid));
			invTradeTransform.setEntryMsgOid(messageOid);
			invTradeTransform.setOpStat(BP_ENTER);
			
			session.save(invTradeTransform);
			session.flush();
			
			spOut.put(PARAM_KEY_OBJID, invTradeTransform.getObjid());
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}
	
	@MksService(serviceName = MksServiceEnum.BP70_CREATE_NEW_INV_TRADE_TRANSFORM_DETAIL)
	public SP createNewInvTradeTransformDetail(SP spIn) throws KSPException {
		try {
			String tradeTransOid   = spIn.getAsString(PARAM_KEY_OBJID);
			String subAccOid       = spIn.getAsString(PARAM_KEY_SUB_ACC_OID);
			String addDefCodeOid   = spIn.getAsString(PARAM_KEY_ADD_DEF_CODE_OID);
			BigDecimal transAmount = spIn.get(PARAM_KEY_AMOUNT).toBigDecimal();
			
			Session session = HibernateUtil.getSession();
			
			InvTradeTransformDetail invTradeTransformDetail = new InvTradeTransformDetail();
			invTradeTransformDetail.setTransAmount(transAmount);
			invTradeTransformDetail.setSubAccount(session.get(SubAccount.class, subAccOid));
			invTradeTransformDetail.setAddDefCode(session.get(SecAdditionalDef.class, addDefCodeOid));
			invTradeTransformDetail.setInvTradeTransform(session.get(InvTradeTransform.class, tradeTransOid));
			
			session.save(invTradeTransformDetail);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}
	
	private SP makeValidations(SP spIn) throws KSPException {
		SP spOut = new SP();
		try {
			// Defaults
			String senderReceiver = SENDER;
			String micCode        = MICS_XIST;
			String msgType        = BILINMEYEN_PAYLAR;
			String msgFunction    = spIn.getAsString(MESSAGE_PARAM_PURPOSE);
			String userType       = spIn.getAsString(MESSAGE_PARAM_SENDER_USER_TYPE);

			// Incoming parameters
			String memberId = spIn.getAsString(PARAM_KEY_MBR_ID);
			String mbrAccNo = spIn.getAsString(PARAM_KEY_MBR_ACC_NO);
			String isinCode = spIn.getAsString(PARAM_KEY_ISIN);
			String settDate = spIn.getAsString(PARAM_KEY_SETTLEMENT_DATE);

			// Validations....
			SP validationResult;
			
			// Member Validations
			validationResult = UnknownShareUtil.validateMember(memberId, micCode, userType, msgType, msgFunction, senderReceiver);
			String mbrOid = validationResult.getAsString(PARAM_KEY_MBR_OID);

			// Account Validations
			validationResult  = UnknownShareUtil.validateAccount(memberId, mbrAccNo, userType, msgType, msgFunction, senderReceiver, micCode);
			String accountOid = validationResult.getAsString(PARAM_KEY_ACC_OID);

			// IsinsMic Validations
			validationResult  = UnknownShareUtil.validateISIN(isinCode, micCode, userType, msgType, msgFunction);
			String isinMicOid = validationResult.getAsString(PARAM_KEY_ISIN_MIC_OID);
			
			if(!UnknownShareUtil.getInvTradeTransformList(settDate, mbrOid, accountOid, isinMicOid, new String[] {BP_ENTER, BP_APPROVE, BP_FIRST_ACCEPT, BP_ACCEPT, BP_FIRST_REFUSE}).isEmpty())
				throw new KSPException(ErrorConstants.BP101_errorCode, 
						"Aynı Takas Tarihi+Üye Kodu+Hesap No+ISIN için Giriş veya Onay veya Kabul Giriş veya Kabul Onay veya Red Giriş durumunda kayıt olmamalıdır. (OP_STAT: GR,ON,KG,KO,RG)");
						
			spOut.put(PARAM_KEY_MBR_OID, mbrOid);
			spOut.put(PARAM_KEY_ACC_OID, accountOid);
			spOut.put(PARAM_KEY_ISIN_MIC_OID, isinMicOid);
			
			String addDefCode;
			String subAccCode;
			for (int i = 0; i < spIn.getSize(PARAM_KEY_DETAIL_LIST); i++) {
				// SecAdditionalDef Validations
				addDefCode = spIn.getAsString(PARAM_KEY_DETAIL_LIST, i , PARAM_KEY_ADD_DEF_CODE);
				validationResult = UnknownShareUtil.validateAddDef(addDefCode, userType, msgType, msgFunction, senderReceiver, memberId);
				spOut.put(PARAM_KEY_DETAIL_LIST, i, PARAM_KEY_ADD_DEF_CODE_OID, validationResult.getAsString(PARAM_KEY_ADD_DEF_CODE_OID));
				
				// SubAccount Validations
				subAccCode = spIn.getAsString(PARAM_KEY_DETAIL_LIST, i , PARAM_KEY_SUB_ACC_CODE);
				validationResult = UnknownShareUtil.getSubAccountFromCode(subAccCode);
				spOut.put(PARAM_KEY_DETAIL_LIST, i, PARAM_KEY_SUB_ACC_OID, validationResult.getAsString(KSPQueryParameterConstants.QUERY_PARAM_SUB_ACC_OID));
				
				// Tranform Amount
				spOut.put(PARAM_KEY_DETAIL_LIST, i, PARAM_KEY_AMOUNT, spIn.getAsString(PARAM_KEY_DETAIL_LIST, i , PARAM_KEY_AMOUNT));
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}
}