package tr.com.mkk.ksp.unknownshare;

import static tr.com.mkk.ksp.common.intface.KSPConstants.BILINMEYEN_PAYLAR;
import static tr.com.mkk.ksp.common.intface.KSPConstants.BP_ACCEPT;
import static tr.com.mkk.ksp.common.intface.KSPConstants.BP_APPROVE;
import static tr.com.mkk.ksp.common.intface.KSPConstants.BP_FIRST_ACCEPT;
import static tr.com.mkk.ksp.common.intface.KSPConstants.BP_FIRST_REFUSE;
import static tr.com.mkk.ksp.common.intface.KSPConstants.BP_REFUSE;
import static tr.com.mkk.ksp.common.intface.KSPConstants.EK_TANIM_ACIK;
import static tr.com.mkk.ksp.common.intface.KSPConstants.KIYMET_BAKIYESININ_CIKIS_TALIMATI;
import static tr.com.mkk.ksp.common.intface.KSPConstants.KIYMET_BAKIYESININ_GIRIS_TALIMATI;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MESSAGE_PARAM_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACIKLAMA;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_TM50_INST_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_TM50_OLD_INST_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_NEW_ADD_DEF_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_NEW_ISIN_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OLD_ADD_DEF_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OLD_ISIN_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SUB_ACCOUNT_OID;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.EntityUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.generator.SequenceGenerator;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.intface.KSPParameterConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.SecAdditionalDefModel;
import tr.com.mkk.ksp.unknownshare.internal.UnknownShareConstants;
import tr.com.mkk.ksp.unknownshare.internal.UnknownShareUtil;
import tr.com.mkk.ksp.unknownshare.orm.AddDefCodeTrans;
import tr.com.mkk.ksp.unknownshare.orm.InvTradeTransform;
import tr.com.mkk.ksp.unknownshare.orm.InvTradeTransformDetail;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.UnknownShare)
public class BP74 {

	@MksService(serviceName = MksServiceEnum.BP74_TRADE_TRANSFORM_FIRST_ACCEPT)
	public SP executeFirstAccept(SP spIn) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			String transformOid = spIn.getAsString(PARAM_KEY_OBJID);
			String messageOid   = spIn.getAsString(MESSAGE_PARAM_MESSAGE_OID);
			
			InvTradeTransform tradeTransform = session.get(InvTradeTransform.class, transformOid);
			if(tradeTransform == null || !tradeTransform.getOpStat().equals(BP_APPROVE))
				throw new KSPException(ErrorConstants.BP103_errorCode, "Kabul Giriş veya Red Giriş yapılacak  kaydın durum kodu ON-Onay olmalıdır.");
			
			tradeTransform.setOpStat(BP_FIRST_ACCEPT);
			tradeTransform.setFirstApproveRefuseMsgOid(messageOid);
			
			session.update(tradeTransform);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spIn;
	}
	
	@MksService(serviceName = MksServiceEnum.BP74_TRADE_TRANSFORM_FIRST_REFUSE)
	public SP executeFirstRefuse(SP spIn) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			String transformOid = spIn.getAsString(PARAM_KEY_OBJID);
			String messageOid   = spIn.getAsString(MESSAGE_PARAM_MESSAGE_OID);
			
			InvTradeTransform tradeTransform = session.get(InvTradeTransform.class, transformOid);
			if(tradeTransform == null || !tradeTransform.getOpStat().equals(BP_APPROVE))
				throw new KSPException(ErrorConstants.BP103_errorCode, "Kabul Giriş veya Red Giriş yapılacak  kaydın durum kodu ON-Onay olmalıdır.");
			
			tradeTransform.setOpStat(BP_FIRST_REFUSE);
			tradeTransform.setFirstApproveRefuseMsgOid(messageOid);
			
			session.update(tradeTransform);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spIn;
	}
	
	@MksService(serviceName = MksServiceEnum.BP74_TRADE_TRANSFORM_REFUSE)
	public SP executeRefuse(SP spIn) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			String transformOid = spIn.getAsString(PARAM_KEY_OBJID);
			String messageOid   = spIn.getAsString(MESSAGE_PARAM_MESSAGE_OID);
			
			InvTradeTransform tradeTransform = session.get(InvTradeTransform.class, transformOid);
			if(tradeTransform == null || !tradeTransform.getOpStat().equals(BP_FIRST_REFUSE))
				throw new KSPException(ErrorConstants.BP104_errorCode, "Red Onay yapılacak  kaydın durum kodu RG-Red Giriş olmalıdır.");
			
			tradeTransform.setOpStat(BP_REFUSE);
			tradeTransform.setApproveCancelMsgOid(messageOid);
			
			session.update(tradeTransform);
			session.flush();
			
			// Notify for member
			notifyInvTradeTransform(spIn, tradeTransform.getMember().getMbrId(), tradeTransform.getAccount().getAccsInMbrs().getMbrAccNo(), BP_REFUSE);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spIn;
	}
	
	@MksService(serviceName = MksServiceEnum.BP74_TRADE_TRANSFORM_ACCEPT)
	public SP executeAccept(SP spIn) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			String transformOid = spIn.getAsString(PARAM_KEY_OBJID);
			String messageOid   = spIn.getAsString(MESSAGE_PARAM_MESSAGE_OID);
			
			InvTradeTransform tradeTransform = session.get(InvTradeTransform.class, transformOid);
			if(tradeTransform == null || !tradeTransform.getOpStat().equals(BP_FIRST_ACCEPT))
				throw new KSPException(ErrorConstants.BP105_errorCode, "Kabul Onay yapılacak  kaydın durum kodu KG-Kabul Giriş olmalıdır.");
			
			tradeTransform.setOpStat(BP_ACCEPT);
			tradeTransform.setApproveCancelMsgOid(messageOid);
			
			session.update(tradeTransform);
			session.flush();
			
			
			BigDecimal orderNo = BigDecimal.ONE;
			Date today = new MKKDateTime().getDateTime();
			String transformDate = new MKKDateTime().toDateString();
			String newAddDefCodeOid = new SecAdditionalDefModel().findByAddDefCode(EK_TANIM_ACIK).getObjid();
			String logFormat = "%d. detail executed. invTradeTransformOid : %s, invTradeTransformDetailOid : %s";
			
			List<InvTradeTransformDetail> invTradeTransformDetailList = UnknownShareUtil.getInvTradeTransformDetailList(tradeTransform.getObjid());
			for (InvTradeTransformDetail invTradeTransformDetail : invTradeTransformDetailList) {
				// Call transform service (TM50) 
				makeTradeTransform(orderNo, invTradeTransformDetail, messageOid, newAddDefCodeOid);
				
				// Create AddDefCodeTrans record
				createAddDefCodeTrans(orderNo, invTradeTransformDetail, messageOid, newAddDefCodeOid, transformDate, today);
				
				MkkLogger.log(MkkLevel.INFO, String.format(logFormat, orderNo.intValue(), invTradeTransformDetail.getInvTradeTransform().getObjid(), invTradeTransformDetail.getObjid()));
				orderNo = orderNo.add(BigDecimal.ONE);
			}
			
			// Notify for member
			notifyInvTradeTransform(spIn, tradeTransform.getMember().getMbrId(), tradeTransform.getAccount().getAccsInMbrs().getMbrAccNo(), BP_ACCEPT);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spIn;
	}
	
	@MksService(serviceName = MksServiceEnum.BP74_TRADE_TRANSFORM_CANCEL)
	public SP executeCancel(SP spIn) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			String transformOid = spIn.getAsString(PARAM_KEY_OBJID);
			String messageOid   = spIn.getAsString(MESSAGE_PARAM_MESSAGE_OID);
			
			InvTradeTransform tradeTransform = session.get(InvTradeTransform.class, transformOid);
			if(tradeTransform == null || !(tradeTransform.getOpStat().equals(BP_FIRST_ACCEPT) || tradeTransform.getOpStat().equals(BP_FIRST_REFUSE)))
				throw new KSPException(ErrorConstants.BP106_errorCode, "İptal edilecek kaydın kaydın durum kodu KG-Kabul Giriş veya RG-Red Giriş olmalıdır.");
			
			tradeTransform.setOpStat(BP_APPROVE);
			tradeTransform.setApproveCancelMsgOid(messageOid);
			
			session.update(tradeTransform);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spIn;
	}
	
	private void makeTradeTransform(BigDecimal orderNo, InvTradeTransformDetail invTradeTransformDetail, String messageOid, String newAddDefCodeOid) throws KSPException {
		SP service = new SP();
		service.put(PARAM_KEY_MBR_OID                , invTradeTransformDetail.getInvTradeTransform().getMember().getObjid());
		service.put(PARAM_KEY_ORDER_NO               , orderNo);
		service.put(PARAM_KEY_ACC_OID                , invTradeTransformDetail.getInvTradeTransform().getAccount().getObjid());
		service.put(PARAM_KEY_AMOUNT                 , invTradeTransformDetail.getTransAmount());		
		service.put(PARAM_KEY_SUB_ACCOUNT_OID        , invTradeTransformDetail.getSubAccount().getObjid());
		service.put(PARAM_KEY_OLD_ADD_DEF_CODE_OID   , invTradeTransformDetail.getAddDefCode().getObjid());
		service.put(PARAM_KEY_NEW_ADD_DEF_CODE_OID   , newAddDefCodeOid);
		service.put(PARAM_KEY_OLD_ISIN_MIC_OID       , invTradeTransformDetail.getInvTradeTransform().getIsinMic().getObjid());
		service.put(PARAM_KEY_NEW_ISIN_MIC_OID       , invTradeTransformDetail.getInvTradeTransform().getIsinMic().getObjid());
		service.put(PARAM_KEY_MSG_TYPE               , BILINMEYEN_PAYLAR);
		service.put(PARAM_KEY_ACIKLAMA               , "BP74 Yasaklı Yatırımcı Takas Amaçlı Dönüşüm");
		service.put(PARAM_KEY_MKK_TM50_OLD_INST_CODE , KIYMET_BAKIYESININ_CIKIS_TALIMATI);
		service.put(PARAM_KEY_MKK_TM50_INST_CODE     , KIYMET_BAKIYESININ_GIRIS_TALIMATI);
		service.put(MESSAGE_PARAM_MESSAGE_OID        , messageOid);
		
		service.setServiceName(MksServiceEnum.SECURITIES_MAKE_INSTRUCTION_TM50);
		ServiceExecuter.execute(service);
	}
	
	private void createAddDefCodeTrans(BigDecimal orderNo, InvTradeTransformDetail invTradeTransformDetail, String messageOid, String newAddDefCodeOid, String transformDate, Date today) throws KSPException {
		try {
			AddDefCodeTrans newAddDefCodeTrans = new AddDefCodeTrans();
			newAddDefCodeTrans.setMsgIdOid(messageOid);
			newAddDefCodeTrans.setMbrIdOid(invTradeTransformDetail.getInvTradeTransform().getMember().getObjid());
			newAddDefCodeTrans.setInvAccIdOid(invTradeTransformDetail.getInvTradeTransform().getAccount().getObjid());
			newAddDefCodeTrans.setInvSubAccIdOid(invTradeTransformDetail.getSubAccount().getObjid());
			newAddDefCodeTrans.setIsinMicOid(invTradeTransformDetail.getInvTradeTransform().getIsinMic().getObjid());
			newAddDefCodeTrans.setOldIsinMicOid(invTradeTransformDetail.getInvTradeTransform().getIsinMic().getObjid());
			newAddDefCodeTrans.setAddDefOid(newAddDefCodeOid);
			newAddDefCodeTrans.setOldAddDefOid(invTradeTransformDetail.getAddDefCode().getObjid());
			newAddDefCodeTrans.setAmount(invTradeTransformDetail.getTransAmount());
			newAddDefCodeTrans.setTransformDate(transformDate);
			newAddDefCodeTrans.setRefNo(SequenceGenerator.getNextValue(UnknownShareConstants.SEQ_UNKNOWN_REF_NO));
			newAddDefCodeTrans.setOpStat(KSPConstants.BP_LAPPROVE);
			newAddDefCodeTrans.setTalimatKodu(KSPConstants.INST_KIYDC_KIYDG);
			newAddDefCodeTrans.setMsgSeqNo(orderNo);
			newAddDefCodeTrans.setRegPrice(BigDecimal.ZERO);
			newAddDefCodeTrans.setKapPubDate(today);
			
			EntityUtil.saveOrUpdateEntity(newAddDefCodeTrans);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}
	
	private static void notifyInvTradeTransform(SP spIn, String mbrId, String accNo, String opStat) throws KSPException {
		spIn.put(KSPParameterConstants.PARAM_KEY_OP_STAT , opStat);
		spIn.put(KSPParameterConstants.PARAM_KEY_MBR_ID  , mbrId);
		spIn.put(KSPParameterConstants.PARAM_KEY_ACC_NO  , accNo);

		UnknownShareUtil.makeNotification(spIn, "1", ErrorConstants._0000_errorCode, "İşlem Başarılı", UnknownShareConstants.PURPOSE_BP74_NOTIFY_INV_TRADE_TRANSFORM, false);
	}
}