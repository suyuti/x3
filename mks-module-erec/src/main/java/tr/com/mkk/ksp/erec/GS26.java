package tr.com.mkk.ksp.erec;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INST_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OBJID;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.exception.DaoException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.SecAdditionalDefModel;
import tr.com.mkk.ksp.core.model.SubAccountModel;
import tr.com.mkk.ksp.erec.internal.ErecConstants;
import tr.com.mkk.ksp.erec.internal.ErecMapper;
import tr.com.mkk.ksp.erec.internal.ErecUtil;
import tr.com.mkk.ksp.erec.orm.GmsPrimaryObligationRequest;
import tr.com.mkk.ksp.erec.orm.GmsPrimaryObligationRequestLog;
import tr.com.mkk.ksp.member.orm.Member;

/**
 * @author havar
 *
 */
@Component(name = MksComponent.Erec)
public class GS26 {

	/**
	 * <b>Servis adi: </b>GS26_APPROVE_ISSUER_ENTRY
	 */
	@MksService(serviceName = MksServiceEnum.GS26_APPROVE_ISSUER_ENTRY)
	public SP processApprove(SP spin) throws KSPException {
		Session session = null;
		SP spout = new SP();
		SP serviceSp = new SP();

		try {

			session = HibernateUtil.getSession();

			String msgIdOid = spin.getAsString("MSG_ID_OID");
			String objId = spin.get("OBJID").toString();
			String flatObjId = spin.get("FLAT_OBJID").toString();
			String purpose = spin.get("PURPOSE").toString();

			GmsPrimaryObligationRequest gpor = session.get(GmsPrimaryObligationRequest.class, objId);
			String instId = "";

			if (purpose.equals(ErecConstants.PURPOSE_GS26_APPROVE_ACCEPTANCE_OF_ISSUER)) {
				if (!StringUtils.equals(gpor.getOpStat(), ErecConstants.OP_STAT_KABUL_GIRIS))
					throw new KSPException(ErrorConstants.GS025_errorCode);
				gpor.setOpStat(ErecConstants.OP_STAT_KABUL_ONAY);
				gpor.getFlatInfo().setRezerveDurumu(ErecConstants.REZERVE);
				cancelWaitingRecords(flatObjId, msgIdOid);
				instId = transferBlockageAmount(gpor, msgIdOid, session);
			}

			if (purpose.equals(ErecConstants.PURPOSE_GS26_APPROVE_REFUSAL_OF_ISSUER)) {
				if (!StringUtils.equals(gpor.getOpStat(), ErecConstants.OP_STAT_RED_GIRIS))
					throw new KSPException(ErrorConstants.GS024_errorCode);
				gpor.setOpStat(ErecConstants.OP_STAT_RED_ONAY);

				serviceSp.put(PARAM_KEY_OBJID, gpor.getObjid());
				serviceSp.setServiceName(MksServiceEnum.GS26_RETURN_BLOCAGE_AMAOUNT);
				serviceSp.put(PARAM_KEY_MSG_ID_OID, msgIdOid);
				instId = ServiceExecuter.execute(serviceSp).getAsString(PARAM_KEY_MKK_INST_OID);
			}

			session.save(gpor);
			session.flush();

			GmsPrimaryObligationRequestLog requestLog = ErecMapper.mapRequestToRequestMap(gpor, msgIdOid, instId);
			session.save(requestLog);
			session.flush();

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spout;
	}

	/**
	 * <b>Servis adi: </b>GS26_REJECT_ISSUER_ENTRY
	 */
	@MksService(serviceName = MksServiceEnum.GS26_REJECT_ISSUER_ENTRY)
	public SP processReject(SP spin) throws KSPException {
		Session session = null;
		SP spout = new SP();
		try {

			session = HibernateUtil.getSession();

			String msgIdOid = spin.getAsString("MSG_ID_OID");
			String objId = spin.get("OBJID").toString();
			String purpose = spin.get("PURPOSE").toString();

			GmsPrimaryObligationRequest gpor = session.get(GmsPrimaryObligationRequest.class, objId);

			if (purpose.equals(ErecConstants.PURPOSE_GS26_CANCEL_ACCEPTANCE_OF_ISSUER) && !StringUtils.equals(gpor.getOpStat(), ErecConstants.OP_STAT_KABUL_GIRIS))
				throw new KSPException(ErrorConstants.GS025_errorCode);
			if (purpose.equals(ErecConstants.PURPOSE_GS26_CANCEL_REFUSAL_OF_ISSUER) && !StringUtils.equals(gpor.getOpStat(), ErecConstants.OP_STAT_RED_GIRIS))
				throw new KSPException(ErrorConstants.GS024_errorCode);

			gpor.setOpStat(ErecConstants.OP_STAT_GIRIS_ONAY);
			session.save(gpor);
			session.flush();

			GmsPrimaryObligationRequestLog requestLog = ErecMapper.mapRequestToRequestMap(gpor, msgIdOid, null, null, null, null, null);
			session.save(requestLog);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spout;
	}

	@SuppressWarnings("rawtypes")
	private void cancelWaitingRecords(String flatObjId, String msgIdOid) throws KSPException, DaoException {
		StringBuilder queryBuilder = new StringBuilder();
		queryBuilder.append("select gpor ");
		queryBuilder.append(" from GmsPrimaryObligationRequest gpor");
		queryBuilder.append(" where gpor.opStat in :opStat ");
		queryBuilder.append(" and gpor.flatInfo.objid = :flatObjId ");

		Session session = HibernateUtil.getSession();
		Query<?> query = session.createQuery(queryBuilder.toString());

		ArrayList<String> opStats = new ArrayList<>();
		opStats.add(ErecConstants.OP_STAT_GIRIS_ONAY);
		opStats.add(ErecConstants.OP_STAT_ONAY_IPTAL_GIRIS);

		query.setParameterList("opStat", opStats);
		query.setParameter("flatObjId", flatObjId);

		List list = query.list();

		GmsPrimaryObligationRequest gpor;
		SP serviceSp = new SP();
		for (int i = 0; i < list.size(); i++) {
			gpor = (GmsPrimaryObligationRequest) list.get(i);
			ErecUtil.updateGmsPrimaryObligationRequestOpStat(gpor.getObjid(), ErecConstants.OP_STAT_RED_ONAY);

			serviceSp.put(PARAM_KEY_OBJID, gpor.getObjid());
			serviceSp.setServiceName(MksServiceEnum.GS26_RETURN_BLOCAGE_AMAOUNT);
			serviceSp.put(PARAM_KEY_MSG_ID_OID, msgIdOid);

			String instId = ServiceExecuter.execute(serviceSp).getAsString(PARAM_KEY_MKK_INST_OID);

			serviceSp.setServiceName(MksServiceEnum.SAVE_GMS_PRIMARY_OBLIGATION_REQUEST_LOG);
			serviceSp.put(PARAM_KEY_INST_ID, instId);
			ServiceExecuter.execute(serviceSp);
		}

	}

	@MksService(serviceName = MksServiceEnum.GS26_RETURN_BLOCAGE_AMAOUNT)
	public SP returnBlockageAmount(SP spIn) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			GmsPrimaryObligationRequest gpor = session.get(GmsPrimaryObligationRequest.class, spIn.getAsString(PARAM_KEY_OBJID));

			String msgIdOid = spIn.getAsString(PARAM_KEY_MSG_ID_OID);

			// Create GSBLC Instruction
			return ErecUtil.createInstruction(
			        gpor.getMemberInfo().getObjid(),
			        gpor.getMemberInfo().getObjid(),
			        gpor.getAccIdOid(),
			        gpor.getAccIdOid(),
			        new SubAccountModel().findBySubAccCode(ErecConstants.SUB_ACC_GSBL).getObjid(), new SubAccountModel().findBySubAccCode(KSPConstants.SERBEST).getObjid(),
			        gpor.getIsinMicInfo().getObjid(),
			        new SecAdditionalDefModel().findByAddDefCode(KSPConstants.EK_TANIM_ACIK).getObjid(),
			        gpor.getFlatInfo().getSertifikaAdedi(),
			        ErecConstants.INST_CODE_GSBLC,
			        msgIdOid,
			        "1",
			        KSPConstants.ANLIK);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}


	private String transferBlockageAmount(GmsPrimaryObligationRequest gpor, String msgIdOid, Session session) throws KSPException {
		// Create GSIBL Instruction
		Member ihrcMbr = session.get(Member.class, gpor.getIsinMicInfo().getIsin().getMbrIdOid());
		SP instSP = ErecUtil.createInstruction(
				gpor.getMemberInfo().getObjid(),
				ihrcMbr.getObjid(),
				gpor.getAccIdOid(),
				ErecUtil.getAccountOid(ihrcMbr.getMbrId(), ErecConstants.IHRACH),
				new SubAccountModel().findBySubAccCode(ErecConstants.SUB_ACC_GSBL).getObjid(),
				new SubAccountModel().findBySubAccCode(ErecConstants.SUB_ACC_GSBL).getObjid(),
				gpor.getIsinMicInfo().getObjid(),
				new SecAdditionalDefModel().findByAddDefCode(KSPConstants.EK_TANIM_ACIK).getObjid(),
				gpor.getFlatInfo().getSertifikaAdedi(),
				ErecConstants.INST_CODE_GSIBL,
				msgIdOid,
				"1",
				KSPConstants.ANLIK);

		return instSP.getAsString("MKK_INST_OID");
	}
}