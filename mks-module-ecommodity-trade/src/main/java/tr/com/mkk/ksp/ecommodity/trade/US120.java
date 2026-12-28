package tr.com.mkk.ksp.ecommodity.trade;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_OID;

import java.math.BigDecimal;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.MemberModel;
import tr.com.mkk.ksp.ecommodity.internal.USUtil;
import tr.com.mkk.ksp.ecommodity.trade.internal.TuribTradeConstants;
import tr.com.mkk.ksp.ecommodity.trade.internal.TuribTradeUtil;
import tr.com.mkk.ksp.ecommoditytrade.orm.ECTradeNetOrder;

@Component(name = MksComponent.EcommodityTrade)
public class US120 implements KSPConstants {

	private US120() {
		
	}
	
	public static void processCreditDistributionForOrgMarket(SP spIn) throws KSPException {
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
			String receiverMbrOid = USUtil.getMemberOid(memberCode);
			if(StringUtils.isEmpty(receiverMbrOid))
				throw new KSPException(ErrorConstants.OR44_errorCode, "Üye geçerli olmalıdır.");
			
			// OR46 - SENDER
			String senderAccOid = USUtil.getAccountOid(TAKASBANK_CODE, HESAP_ORG_MARKET_TTTAH);
			
			// OR46 - RECEIVER
			String receiverAccOid = USUtil.getAccountOid(memberCode, HESAP_UPAK_TAKAS);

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
		
			
			String instCodeOid   = USUtil.findInstructionCode(ELUS_TURIB_ALACAK_DAGITIM_TALIMATI).getAsString(PARAM_KEY_MKK_INST_CODE_OID);
			String serbSubAccOid = USUtil.getSubAccountFromCode(SERBEST);
			String senderMbrOid  = new MemberModel().findByMbrId(TAKASBANK_CODE).getObjid();
			
			SP instSP = USUtil.createInstruction(
			        USUtil.getTalimatID(),
			        TuribTradeConstants.DEFAULT_SEQ_NO,
			        instCodeOid,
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
			        senderMbrOid,
			        receiverMbrOid,
			        senderAccOid,
			        receiverAccOid,
			        isinMicOid,
			        serbSubAccOid,
			        serbSubAccOid,
			        BigDecimal.ONE,
			        BigDecimal.ONE,
			        messageOid);
			
			String instOid = instSP.getAsString(PARAM_KEY_MKK_INST_OID);
			
			ECTradeNetOrder tradeNetOrder = TuribTradeUtil.getECTradeNetOrder(settlementDate, receiverMbrOid, isinMicOid, addDefCodeOid, TuribTradeConstants.DC_FLAG_CREDIT);

			// Record exists?
			if (tradeNetOrder != null) {
				tradeNetOrder.setFirstAmount(tradeNetOrder.getFirstAmount().add(amount));
				tradeNetOrder.setNetAmount(tradeNetOrder.getNetAmount().add(amount));
			}
			else {
				// Add new record to ECTradeNetOrder
				tradeNetOrder = new ECTradeNetOrder();
				tradeNetOrder.setMbrIdOid(receiverMbrOid);
				tradeNetOrder.setIsinMicOid(isinMicOid);
				tradeNetOrder.setAddDefCodeOid(addDefCodeOid);
				tradeNetOrder.setFirstAmount(amount);
				tradeNetOrder.setNetAmount(amount);
				tradeNetOrder.setSettlementDate(settlementDate);
				tradeNetOrder.setInstOid(instOid);
				tradeNetOrder.setDcFlag(TuribTradeConstants.DC_FLAG_CREDIT);
			}

			Session session = HibernateUtil.getSession();
			session.save(tradeNetOrder);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}
	
}