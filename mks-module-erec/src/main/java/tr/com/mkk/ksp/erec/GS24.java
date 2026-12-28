package tr.com.mkk.ksp.erec;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.dao.exception.DaoException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.erec.internal.ErecConstants;
import tr.com.mkk.ksp.erec.internal.ErecMapper;
import tr.com.mkk.ksp.erec.internal.ErecUtil;
import tr.com.mkk.ksp.erec.orm.GmsPrimaryObligationRequest;
import tr.com.mkk.ksp.erec.orm.GmsPrimaryObligationRequestLog;

/**
 * @author havar
 *
 */
@Component(name = MksComponent.Erec)
public class GS24 {

	/**
	 * <b>Servis adi: </b>GS24_APPROVE_REQUEST
	 */
	@MksService(serviceName = MksServiceEnum.GS24_APPROVE_REQUEST)
	public SP processApprove(SP spin) throws KSPException {
		Session session = null;
		SP spout = new SP();
		try {
			session = HibernateUtil.getSession();
			String purpose = ErecConstants.PURPOSE_GS24_APPROVE_INV_FIRM_RESERVATION;

			String userType = spin.getAsString("SENDER_TYPE");
			String msgType = spin.getAsString("TYPE");
			String msgIdOid = spin.getAsString("MSG_ID_OID");
			String objId = spin.get("OBJID").toString();
			String flatObjId = spin.get("FLAT_OBJID").toString();
			String mbrId = spin.getAsString("MBR_ID");

			GmsPrimaryObligationRequest gpor = session.get(GmsPrimaryObligationRequest.class, objId);

			if (!StringUtils.equals(gpor.getOpStat(), ErecConstants.OP_STAT_GIRIS_ONAY))
				throw new KSPException(ErrorConstants.GS022_errorCode);

			checkRequestOrder(objId, flatObjId);
			checkApplicationTime(objId, flatObjId);
			checkWaitingRequests(objId, flatObjId);

			// OR40
			try {
				ErecUtil.validateISIN(gpor.getIsinMicInfo().getIsin().getIsin(), KSPConstants.MICS_XIST, userType, msgType, purpose);
			}
			catch (KSPException e) {
				throw new KSPException(ErrorConstants.OR46_errorCode, "Hesap geçerli olmalıdır.");
			}

			// 0R44
			try {
				ErecUtil.validateMember(userType, mbrId, msgType, purpose, KSPConstants.SENDER, null);
			}
			catch (KSPException e) {
				throw new KSPException(ErrorConstants.OR44_errorCode, "Üye geçerli olmalıdır.");
			}

			ErecUtil.validateAccount(userType, msgType, purpose, mbrId, null, gpor.getAccIdOid(), KSPConstants.SENDER);

			gpor.setOpStat(ErecConstants.OP_STAT_KABUL_GIRIS);
			session.save(gpor);
			session.flush();

			GmsPrimaryObligationRequestLog requestLog = ErecMapper.mapRequestToRequestMap(gpor, msgIdOid, null, null, null, null, null);
			session.save(requestLog);
			session.flush();

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spout;
	}

	/**
	 * <b>Servis adi: </b>GS24_REJECT_REQUEST
	 */
	@MksService(serviceName = MksServiceEnum.GS24_REJECT_REQUEST)
	public SP processReject(SP spin) throws KSPException {
		Session session = null;
		SP spout = new SP();
		try {
			session = HibernateUtil.getSession();

			String msgIdOid = spin.getAsString("MSG_ID_OID");
			String objId = spin.get("OBJID").toString();
			String flatObjId = spin.get("FLAT_OBJID").toString();

			checkRequestOrder(objId, flatObjId);
			checkWaitingRequests(objId, flatObjId);

			GmsPrimaryObligationRequest gpor = session.get(GmsPrimaryObligationRequest.class, objId);
			if (!StringUtils.equals(gpor.getOpStat(), ErecConstants.OP_STAT_GIRIS_ONAY))
				throw new KSPException(ErrorConstants.GS022_errorCode);

			gpor.setOpStat(ErecConstants.OP_STAT_RED_GIRIS);
			session.save(gpor);
			session.flush();

			GmsPrimaryObligationRequestLog requestLog = ErecMapper.mapRequestToRequestMap(gpor, msgIdOid, null, null, null, null, null);
			session.save(requestLog);
			session.flush();

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spout;
	}

	private void checkWaitingRequests(String objId, String flatObjId) throws KSPException, DaoException {
		StringBuilder queryBuilder = new StringBuilder();
		queryBuilder.append("select gpor ");
		queryBuilder.append(" from GmsPrimaryObligationRequest gpor");
		queryBuilder.append(" where gpor.opStat in :opStat ");
		queryBuilder.append(" and gpor.flatInfo.objid = :flatObjId ");

		Session session = HibernateUtil.getSession();
		Query<?> query = session.createQuery(queryBuilder.toString());

		ArrayList<String> status = new ArrayList<>();
		status.add(ErecConstants.OP_STAT_KABUL_GIRIS);
		status.add(ErecConstants.OP_STAT_RED_GIRIS);

		query.setParameterList("opStat", status);
		query.setParameter("flatObjId", flatObjId);

		List list = query.list();

		if (list.size() > 0) {
			throw new KSPException(ErrorConstants.GS021_errorCode);
		}
	}

	private static void checkRequestOrder(String objId, String flatObjId) throws DaoException, KSPException {
		StringBuilder queryBuilder = new StringBuilder();
		queryBuilder.append("select gpor ");
		queryBuilder.append(" from GmsPrimaryObligationRequest gpor");
		queryBuilder.append(" where gpor.opStat = :opStat ");
		queryBuilder.append(" and gpor.flatInfo.objid = :flatObjId ");
		queryBuilder.append(" and gpor.opDate < ");
		queryBuilder.append(" (select gpor2.opDate from GmsPrimaryObligationRequest gpor2 where  gpor2.objid = :objId)");

		Session session = HibernateUtil.getSession();
		Query<?> query = session.createQuery(queryBuilder.toString());

		query.setParameter("opStat", ErecConstants.OP_STAT_GIRIS_ONAY);
		query.setParameter("flatObjId", flatObjId);
		query.setParameter("objId", objId);

		List list = query.list();

		if (list.size() > 0) {
			throw new KSPException(ErrorConstants.GS020_errorCode);
		}
	}

	private static void checkApplicationTime(String objId, String flatObjId) throws DaoException, KSPException {
		StringBuilder queryBuilder = new StringBuilder();
		queryBuilder.append("select gpor ");
		queryBuilder.append(" from GmsPrimaryObligationRequest gpor");
		queryBuilder.append(" where gpor.opStat = :opStat ");
		queryBuilder.append(" and gpor.flatInfo.objid = :flatObjId ");
		queryBuilder.append(" and gpor.objid <> :objId ");
		queryBuilder.append(" and gpor.opDate = ");
		queryBuilder.append(" (select gpor2.opDate from GmsPrimaryObligationRequest gpor2 where  gpor2.objid = :objId)");

		Session session = HibernateUtil.getSession();
		Query<?> query = session.createQuery(queryBuilder.toString());

		query.setParameter("opStat", ErecConstants.OP_STAT_GIRIS_ONAY);
		query.setParameter("flatObjId", flatObjId);
		query.setParameter("objId", objId);

		List list = query.list();

		if (list.size() > 0) {
			throw new KSPException(ErrorConstants.GS023_errorCode);
		}
	}

}