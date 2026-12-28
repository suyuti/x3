package tr.com.mkk.ksp.ecommodity.trade;

import java.math.BigDecimal;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.intface.KSPParameterConstants;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.MemberModel;
import tr.com.mkk.ksp.ecommodity.internal.TuribServiceParamConstants;
import tr.com.mkk.ksp.ecommodity.internal.USConstants;
import tr.com.mkk.ksp.ecommodity.internal.USUtil;
import tr.com.mkk.ksp.ecommodity.orm.ECBlockageOrder;
import tr.com.mkk.ksp.ecommodity.trade.internal.TuribTradeConstants;
import tr.com.mkk.ksp.member.orm.Member;

public class US148 extends TuribServiceParamConstants{
	public static SP makeNewTeverrukBlockage(SP spIn) throws KSPException {
		try {
			String memberCode 	= spIn.getAsString(KSPParameterConstants.PARAM_KEY_MEMBER_CODE);
			String accountNo 	= spIn.getAsString(KSPParameterConstants.PARAM_KEY_ACCOUNT_NO);
			String isin 		= spIn.getAsString(KSPParameterConstants.PARAM_KEY_ISIN);
			BigDecimal amount 	= spIn.get(KSPParameterConstants.PARAM_KEY_AMOUNT).toBigDecimal();
			String addDefCode 	= spIn.getAsString(KSPParameterConstants.PARAM_KEY_ADD_DEF_CODE) ;
			
			if(StringUtils.equals(addDefCode, KSPConstants.EK_TANIM_KAPALI_HAMILINE))
				throw new KSPException(ErrorConstants.US153_errorCode,"Ek tanım bilgisi KZ olarak gönderilemez.");
			
			String addDefCodeOid = USUtil.getAddDefCodeOid( StringUtils.isBlank(addDefCode) ?  KSPConstants.EK_TANIM_ACIK : addDefCode);
			String today 		= new MKKDateTime(true).toDateString();

			String userType = spIn.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_USER_TYPE);
			String messageOid = spIn.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID);
			
			String msgType = spIn.getAsString(KSPConstants.MESSAGE_PARAM_TYPE);
			String sender = KSPConstants.SENDER;
			String purpose = spIn.getAsString(KSPConstants.MESSAGE_PARAM_PURPOSE);

			// Validate Member
			String memberOid = USUtil.validateMember(userType, memberCode, msgType, purpose, KSPConstants.MICS_ELUS, sender);
			
			Member csMember = new MemberModel().findByMbrId(memberCode);
			
			if(!StringUtils.contains(csMember.getCustdClass(), KSPConstants.CUSTD_CLASS_ELUS_SAKLAMA))
				throw new KSPException(ErrorConstants.US152_errorCode,"İşlem yapılan üyenin Elüs Saklama Yetkisi olmalıdır.");
			
			// Validate Account
			String accountOid = USUtil.validateAccount(userType, msgType, purpose, memberCode, accountNo, sender);

			// Validate Isin
			String isinMicOid = USUtil.validateISIN(isin, KSPConstants.MICS_ELUS, userType, msgType, purpose);
			
			//Validate LastDepositDate
			USUtil.validateLastDepositDate(isin);
			
			SP instSP = USUtil.createInstruction(
			        USUtil.getTalimatID(),
			        "1",
			        USUtil.findInstructionCode(KSPConstants.ELUS_TURIB_BLOKAJ_TEV_TALIMATI).getAsString(KSPParameterConstants.PARAM_KEY_MKK_INST_CODE_OID),
			        today,
			        addDefCodeOid,
			        KSPConstants.ANLIK,
			        new MKKDateTime(false).toTimeString(),
			        amount,
			        amount,
			        today,
			        USConstants.INST_START_TIME,
			        today,
			        USConstants.INST_END_TIME,
			        KSPConstants.HAYIR,
			        new BigDecimal(KSPConstants.TALIMAT_ONCELIK_BES),
			        memberOid,
			        memberOid,
			        accountOid,
			        accountOid,
			        isinMicOid,
			        USUtil.getSubAccountFromCode(KSPConstants.SERBEST),
			        USUtil.getSubAccountFromCode(KSPConstants.TURIB_TEV_BLOKAJ),
			        BigDecimal.ONE,
			        BigDecimal.ONE,
			        messageOid);

			ECBlockageOrder eCBlockageOrder = new ECBlockageOrder();
			eCBlockageOrder.setOrderId(spIn.getAsString(KSPParameterConstants.PARAM_KEY_ORDER_ID));
			eCBlockageOrder.setSettlementDate(today);
			eCBlockageOrder.setMbrIdOid(memberOid);
			eCBlockageOrder.setCsdAccIdOid(accountOid);
			eCBlockageOrder.setIsinMicOid(isinMicOid);
			eCBlockageOrder.setMsgIdOid(messageOid);
			eCBlockageOrder.setOpDate(new MKKDateTime(true).getTime());
			eCBlockageOrder.setAddDefCodeOid(addDefCodeOid);
			eCBlockageOrder.setAmount(amount);
			eCBlockageOrder.setOpType(USConstants.OP_TYPE_NEW);
			eCBlockageOrder.setMarketType(TuribTradeConstants.MARKET_TYPE_TEVERRUK);
			eCBlockageOrder.setInstOid(instSP.getAsString(KSPParameterConstants.PARAM_KEY_MKK_INST_OID));

			Session session = HibernateUtil.getSession();
			session.save(eCBlockageOrder);
			session.flush();			
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spIn;
	}
}
