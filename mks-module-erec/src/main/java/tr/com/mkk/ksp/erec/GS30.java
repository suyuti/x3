package tr.com.mkk.ksp.erec;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DED_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_HAS_INVESTOR;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MERNIS_TAXNO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RCV_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RCV_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REQUEST_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TCKN_VKN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_STAT2;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_PRIMARY_OBL_REQ;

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
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.MemberModel;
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
public class GS30 {

	/**
	 * <b>Servis adi: </b>GM30_PROCESS_WITHDRAW_REQUEST
	 */
	@SuppressWarnings("rawtypes")
	@MksService(serviceName = MksServiceEnum.GM30_PROCESS_WITHDRAW_REQUEST)
	public SP processEntry(SP spin) throws KSPException {
		Session session = null;
		SP spout = new SP();
		try {
			session = HibernateUtil.getSession();
			String purpose = spin.getAsString(PARAM_KEY_PURPOSE);
			String reqObjid = spin.getAsString(PARAM_KEY_REQUEST_OID);
			String mbrId = spin.getAsString(PARAM_KEY_MBR_ID);
			String accNo = spin.getAsString(PARAM_KEY_ACC_NO);
			String rcvMbrId = spin.getAsString(PARAM_KEY_RCV_MBR_ID);
			String rcvAccNo = spin.getAsString(PARAM_KEY_RCV_ACC_NO);
			String tcknVkn = spin.getAsString(PARAM_KEY_TCKN_VKN);
			String msgIdOid = spin.getAsString(PARAM_KEY_MSG_ID_OID);
			BigDecimal dedAmount = spin.get(PARAM_KEY_DED_AMOUNT).toBigDecimal();

			GmsPrimaryObligationRequest gpor = session.get(GmsPrimaryObligationRequest.class, reqObjid);
			IsinsMic im = session.get(IsinsMic.class, gpor.getIsinMicInfo().getObjid());

			if (!StringUtils.equals(gpor.getOpStat(), KSPConstants.ORDER_STATUE_COMPLETED))
				throw new KSPException(ErrorConstants.GS60_errorCode);

			Query q = session.createQuery("select gpow from GmsPrimaryObligationWithdraw gpow where gpow.primaryOblReq =:primaryOblReq and gpow.opStat not in (:opStat, :opStat2)");
			q.setParameter(QUERY_PARAM_PRIMARY_OBL_REQ, reqObjid);
			q.setParameter(QUERY_PARAM_OP_STAT, KSPConstants.ORDER_STATUE_CANCEL);
			q.setParameter(QUERY_PARAM_OP_STAT2, ErecConstants.OP_STAT_BATCH_IPTAL);
			List<?> lst = q.list();

			if (!lst.isEmpty())
				throw new KSPException(ErrorConstants.GS61_errorCode);

			ErecUtil.validateISIN(im.getIsin().getIsin(),
					KSPConstants.MICS_XIST,
			        spin.getAsString(PARAM_KEY_SENDER_TYPE),
			        spin.getAsString(PARAM_KEY_TYPE),
					purpose);
			Member member = null;
			String csdAccIdOid = "";
			if (StringUtils.isNotBlank(rcvMbrId) || StringUtils.isNotBlank(rcvAccNo)) {
				ErecUtil.validateMember(spin.getAsString(PARAM_KEY_SENDER_TYPE), rcvMbrId, spin.getAsString(PARAM_KEY_TYPE), purpose, KSPConstants.SENDER, "");
				ErecUtil.validateAccount(spin.getAsString(PARAM_KEY_SENDER_TYPE), spin.getAsString(PARAM_KEY_TYPE), purpose, rcvMbrId, rcvAccNo, KSPConstants.SENDER);
				member = new MemberModel().findByMbrId(rcvMbrId);
				csdAccIdOid = ErecUtil.getAccountOid(rcvMbrId, rcvAccNo);
				if (StringUtils.isNotBlank(tcknVkn)) {
					SP invSP = ErecUtil.getInvestorInfo(new SP()
					        .put(PARAM_KEY_MERNIS_TAXNO, tcknVkn)
					        .put(PARAM_KEY_MEMBER_ID, rcvMbrId)
					        .put(PARAM_KEY_ACC_NO, rcvAccNo));
					if (!(invSP.existsKey(PARAM_KEY_HAS_INVESTOR) && invSP.get(PARAM_KEY_HAS_INVESTOR).toBoolean()))
						throw new KSPException(ErrorConstants.US43_errorCode, "Lütfen Mudi bilgilerinin doğruluğu kontrol edip, tekrar deneyiniz.");
				}
				else
					throw new KSPException(ErrorConstants.US43_errorCode);
			}
			else {
				ErecUtil.validateMember(spin.getAsString(PARAM_KEY_SENDER_TYPE), mbrId, spin.getAsString(PARAM_KEY_TYPE), purpose, KSPConstants.SENDER, "");
				ErecUtil.validateAccount(spin.getAsString(PARAM_KEY_SENDER_TYPE), spin.getAsString(PARAM_KEY_TYPE), purpose, mbrId, accNo, KSPConstants.SENDER);
				member = new MemberModel().findByMbrId(mbrId);
				csdAccIdOid = ErecUtil.getAccountOid(mbrId, accNo);
			}

			GmsPrimaryObligationWithdraw gpow = new GmsPrimaryObligationWithdraw();
			gpow.setMbrIdOid(member.getObjid());
			gpow.setCsdAccIdOid(csdAccIdOid);
			gpow.setPrimaryOblReq(reqObjid);
			gpow.setOpDate(new MKKDateTime().getDateTime());
			gpow.setOpStat(KSPConstants.ORDER_STATUE_ENTER);
			gpow.setDedAmount(dedAmount);
			session.save(gpow);
			session.flush();
			spout.put(PARAM_KEY_OBJID, gpow.getObjid());

			GmsPrimaryObligationRequestLog requestLog = ErecMapper.mapRequestToRequestMap(gpor, msgIdOid, null, KSPConstants.ORDER_STATUE_ENTER, csdAccIdOid, member, ErecConstants.WITHDRAW);
			session.save(requestLog);
			session.flush();

			ErecUtil.makeNotification(spin, "1", ErrorConstants._0000_errorCode, "", false);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spout;
	}

}