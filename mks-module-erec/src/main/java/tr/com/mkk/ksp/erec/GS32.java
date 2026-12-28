package tr.com.mkk.ksp.erec;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ARACI_HESAP;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ARACI_UYE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IHRC_UYE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LAST_CANCELATION_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_NEW_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OLD_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TALEP_HESAP;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TALEP_UYE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DED_AMOUNT;

import java.math.BigDecimal;
import java.util.Date;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;

import tr.com.mkk.dao.exception.DaoException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.EntityUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.SecAdditionalDefModel;
import tr.com.mkk.ksp.core.model.SubAccountModel;
import tr.com.mkk.ksp.erec.internal.ErecConstants;
import tr.com.mkk.ksp.erec.internal.ErecMapper;
import tr.com.mkk.ksp.erec.internal.ErecUtil;
import tr.com.mkk.ksp.erec.orm.GmsPrimaryObligationRequest;
import tr.com.mkk.ksp.erec.orm.GmsPrimaryObligationRequestLog;
import tr.com.mkk.ksp.erec.orm.GmsPrimaryObligationWithdraw;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.ksp.securities.orm.IsinsMic;

/**
 * @author aaytar
 *
 */
@Component(name = MksComponent.Erec)
public class GS32 {

	/**
	 * <b>Servis adi: </b>GM30_APPROVE_WITHDRAW_REQUEST
	 */
	@MksService(serviceName = MksServiceEnum.GM30_APPROVE_WITHDRAW_REQUEST)
	public SP processApprove(SP spin) throws KSPException {
		Session session = null;
		SP spout = new SP();
		try {
			session = HibernateUtil.getSession();

			String newOpStat     = spin.getAsString(PARAM_KEY_NEW_OP_STAT);
			String oldOpStat     = spin.getAsString(PARAM_KEY_OLD_OP_STAT);
			String msgIdOid      = spin.getAsString(PARAM_KEY_MSG_ID_OID);
			
			if (spin.existsKey(PARAM_KEY_LAST_CANCELATION_DATE)) {
				String lastCancelationDate = spin.getAsString(PARAM_KEY_LAST_CANCELATION_DATE);
				Date imkbDate = MKKDateTimeUtil.parseDateSlashFormattedString(lastCancelationDate);
				if (imkbDate != null && MKKDateTimeUtil.isBeforeDate(new MKKDateTime(imkbDate), new MKKDateTime(true)))
					throw new KSPException(ErrorConstants.GS63_errorCode, "Asli edim vazgeçme son tarihi geçmemiş olmaldır.");
			}
			GmsPrimaryObligationWithdraw gpow = session.get(GmsPrimaryObligationWithdraw.class, spin.getAsString(PARAM_KEY_OBJID));
			GmsPrimaryObligationRequest gpor = session.get(GmsPrimaryObligationRequest.class, gpow.getPrimaryOblReq());
			Member member = session.get(Member.class, gpow.getMbrIdOid());

			if (!StringUtils.equals(oldOpStat, gpow.getOpStat()))
				throw new KSPException(ErrorConstants.GS62_errorCode, "Cayma/Dönme işlemleri tablosundaki kayıt uygun durumda olmalıdır.");

			IsinsMic im = session.get(IsinsMic.class, gpor.getIsinMicInfo().getObjid());
			ErecUtil.validateISIN(im.getIsin().getIsin(), KSPConstants.MICS_XIST, spin.getAsString(PARAM_KEY_SENDER_TYPE), spin.getAsString(PARAM_KEY_TYPE), spin.getAsString(PARAM_KEY_PURPOSE));
			ErecUtil.validateMember(spin.getAsString(PARAM_KEY_SENDER_TYPE), "", spin.getAsString(PARAM_KEY_TYPE), spin.getAsString(PARAM_KEY_PURPOSE), KSPConstants.SENDER, gpow.getMbrIdOid());

			gpow.setOpStat(newOpStat);
			EntityUtil.saveOrUpdateEntity(gpow);

			SP gscbcInstSP = null;
			SP gscbzInstSP = null;
			
			
			if (StringUtils.equals(oldOpStat, KSPConstants.ORDER_STATUE_FIRST_ACCEPT)) {
				Member ihrcMbr = session.get(Member.class, gpor.getIsinMicInfo().getIsin().getMbrIdOid());
				
				if (gpow.getDedAmount().compareTo(BigDecimal.ZERO) <= 0) {
					gscbcInstSP = ErecUtil.createInstruction(ihrcMbr.getObjid(), gpow.getMbrIdOid(),
							 ErecUtil.getAccountOid(ihrcMbr.getMbrId(), ErecConstants.IHRACH), gpow.getCsdAccIdOid(),
							 new SubAccountModel().findBySubAccCode(ErecConstants.SUB_ACC_GSBL).getObjid(),
							 new SubAccountModel().findBySubAccCode(KSPConstants.SERBEST).getObjid(),
							 gpor.getIsinMicInfo().getObjid(),
							 new SecAdditionalDefModel().findByAddDefCode(KSPConstants.EK_TANIM_ACIK).getObjid(),
							 gpor.getFlatInfo().getSertifikaAdedi(),
							 ErecConstants.INST_CODE_GSCBC, 
							 msgIdOid, 
							 "1",
							 KSPConstants.ANLIK);
				} else {
					gscbcInstSP = ErecUtil.createInstruction(ihrcMbr.getObjid(), gpow.getMbrIdOid(),
							ErecUtil.getAccountOid(ihrcMbr.getMbrId(), ErecConstants.IHRACH), gpow.getCsdAccIdOid(),
							new SubAccountModel().findBySubAccCode(ErecConstants.SUB_ACC_GSBL).getObjid(),
							new SubAccountModel().findBySubAccCode(KSPConstants.SERBEST).getObjid(),
							gpor.getIsinMicInfo().getObjid(),
							new SecAdditionalDefModel().findByAddDefCode(KSPConstants.EK_TANIM_ACIK).getObjid(),
							gpor.getFlatInfo().getSertifikaAdedi().subtract(gpow.getDedAmount()), 
							ErecConstants.INST_CODE_GSCBC, 
							msgIdOid, 
							"1",
							KSPConstants.ANLIK);
					
					gscbzInstSP = ErecUtil.createInstruction(ihrcMbr.getObjid(), ihrcMbr.getObjid(),
					        ErecUtil.getAccountOid(ihrcMbr.getMbrId(), ErecConstants.IHRACH), ErecUtil.getAccountOid(ihrcMbr.getMbrId(), ErecConstants.IHRACH),
					        new SubAccountModel().findBySubAccCode(ErecConstants.SUB_ACC_GSBL).getObjid(),
					        new SubAccountModel().findBySubAccCode(KSPConstants.SERBEST).getObjid(),
					        gpor.getIsinMicInfo().getObjid(),
					        new SecAdditionalDefModel().findByAddDefCode(KSPConstants.EK_TANIM_ACIK).getObjid(),
					        gpow.getDedAmount(), 
					        ErecConstants.INST_CODE_GSCBZ, 
					        msgIdOid, 
					        "1",
					        KSPConstants.ANLIK);
					
					ErecUtil.findInstructionCallInvNotification(gscbzInstSP.getAsString(PARAM_KEY_MKK_INST_OID), ErecConstants.INST_CODE_GSCBZ, gpor.getMemberInfo().getObjid(), gpor.getAccIdOid());
					
					createGmsPrimaryObligationRequestLog(gpor, msgIdOid, gscbzInstSP, newOpStat, gpow.getCsdAccIdOid(), member);
				}
				gpor.setOpStat(ErecConstants.OP_STAT_CAYMA_ONAY);
				gpor.getFlatInfo().setRezerveDurumu(ErecConstants.REZERVE_IPTAL);
				EntityUtil.saveOrUpdateEntity(gpor);
				
				ErecUtil.findInstructionCallInvNotification(gscbcInstSP.getAsString(PARAM_KEY_MKK_INST_OID), ErecConstants.INST_CODE_GSCBC, gpor.getMemberInfo().getObjid(), gpor.getAccIdOid());
			}

			createGmsPrimaryObligationRequestLog(gpor, msgIdOid, gscbcInstSP, newOpStat, gpow.getCsdAccIdOid(), member);
			
			Member m = session.get(Member.class, im.getIsin().getMbrIdOid());
			spin.put(PARAM_KEY_IHRC_UYE, m.getMbrId());
			spin.put(PARAM_KEY_TALEP_UYE, gpor.getMemberInfo().getMbrId());
			spin.put(PARAM_KEY_TALEP_HESAP, ErecUtil.getAccountSP(gpor.getAccIdOid()).getAsString(PARAM_KEY_ACC_NO));
			spin.put(PARAM_KEY_ARACI_UYE, member.getMbrId());
			spin.put(PARAM_KEY_ARACI_HESAP, ErecUtil.getAccountSP(gpow.getCsdAccIdOid()).getAsString(PARAM_KEY_ACC_NO));
			spin.put(PARAM_KEY_ISIN, gpor.getIsinMicInfo().getIsin().getIsin());
			
			ErecUtil.makeNotification(spin, "1", ErrorConstants._0000_errorCode, "", false);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spout;
	}

	/**
	 * <b>Servis adi: </b>GM30_CANCEL_WITHDRAW_REQUEST
	 */
	@MksService(serviceName = MksServiceEnum.GM30_CANCEL_WITHDRAW_REQUEST)
	public SP processCancel(SP spin) throws KSPException {
		Session session = null;
		SP spout = new SP();

		try {
			session = HibernateUtil.getSession();
			String newOpStat = spin.getAsString(PARAM_KEY_NEW_OP_STAT);
			String oldOpStat = spin.getAsString(PARAM_KEY_OLD_OP_STAT);
			String msgIdOid = spin.getAsString(PARAM_KEY_MSG_ID_OID);

			GmsPrimaryObligationWithdraw gpow = session.get(GmsPrimaryObligationWithdraw.class, spin.getAsString(PARAM_KEY_OBJID));
			GmsPrimaryObligationRequest gpor = session.get(GmsPrimaryObligationRequest.class, gpow.getPrimaryOblReq());
			Member member = session.get(Member.class, gpow.getMbrIdOid());

			if (!StringUtils.equals(oldOpStat, gpow.getOpStat()))
				throw new KSPException(ErrorConstants.GS62_errorCode);

			IsinsMic im = session.get(IsinsMic.class, gpor.getIsinMicInfo().getObjid());
			ErecUtil.validateISIN(im.getIsin().getIsin(), KSPConstants.MICS_XIST, spin.getAsString(PARAM_KEY_SENDER_TYPE), spin.getAsString(PARAM_KEY_TYPE), spin.getAsString(PARAM_KEY_PURPOSE));
			ErecUtil.validateMember(spin.getAsString(PARAM_KEY_SENDER_TYPE), "", spin.getAsString(PARAM_KEY_TYPE), spin.getAsString(PARAM_KEY_PURPOSE), KSPConstants.SENDER, gpow.getMbrIdOid());

			gpow.setOpStat(newOpStat);
			session.update(gpow);
			session.flush();

			GmsPrimaryObligationRequestLog requestLog = ErecMapper.mapRequestToRequestMap(gpor, msgIdOid, null, newOpStat, gpow.getCsdAccIdOid(), member, ErecConstants.WITHDRAW);
			session.save(requestLog);
			session.flush();

			Member m = session.get(Member.class, im.getIsin().getMbrIdOid());
			spin.put(PARAM_KEY_IHRC_UYE, m.getMbrId());
			spin.put(PARAM_KEY_TALEP_UYE, gpor.getMemberInfo().getMbrId());
			spin.put(PARAM_KEY_TALEP_HESAP, ErecUtil.getAccountSP(gpor.getAccIdOid()).getAsString(PARAM_KEY_ACC_NO));
			spin.put(PARAM_KEY_ARACI_UYE, member.getMbrId());
			spin.put(PARAM_KEY_ARACI_HESAP, ErecUtil.getAccountSP(gpow.getCsdAccIdOid()).getAsString(PARAM_KEY_ACC_NO));
			spin.put(PARAM_KEY_ISIN, gpor.getIsinMicInfo().getIsin().getIsin());
			ErecUtil.makeNotification(spin, "1", ErrorConstants._0000_errorCode, "", false);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spout;
	}
	
	private void createGmsPrimaryObligationRequestLog(GmsPrimaryObligationRequest gpor, String msgIdOid, SP instSP, String newOpStat, String csdAccIdOid, Member member) throws KSPException {
		GmsPrimaryObligationRequestLog requestLog = ErecMapper.mapRequestToRequestMap(gpor, msgIdOid, null != instSP ? instSP.getAsString(PARAM_KEY_MKK_INST_OID) : null, newOpStat, csdAccIdOid, member, ErecConstants.WITHDRAW);

		EntityUtil.saveOrUpdateEntity(requestLog);
	}

}