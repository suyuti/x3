package tr.com.mkk.ksp.kapintegration;

import java.math.BigDecimal;
import java.util.Iterator;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.kapintegration.internal.KAPUtil;
import tr.com.mkk.ksp.kapintegration.orm.KAPCaMessage;

@Component(name = MksComponent.Kap_Integration)
public class KAPOperations {

	@MksService(serviceName = MksServiceEnum.KAP4_GET_RELATED_CA_MESSAGE)
	public SP getRelatedKAPCaMessage(SP spIn) throws KSPException {
		SP spout = new SP();
		try {
			BigDecimal eventId = spIn.get(KSPConstants.KAP_GENERAL_FIELD_EVENT_ID).toBigDecimal();
			Session session = HibernateUtil.getSession();
			Query<KAPCaMessage> query = session.createQuery("select kapCaMessage from KAPCaMessage kapCaMessage where kapCaMessage.eventId = :eventId");
			query.setParameter("eventId", eventId);

			@SuppressWarnings("unchecked")
			Iterator<KAPCaMessage> iterate = query.iterate();
			if (iterate.hasNext()) {
				KAPCaMessage kapCaMessage = iterate.next();
				spout.put("EVENT_ID", kapCaMessage.getEventId());
				spout.put("PURPOSE", kapCaMessage.getMessagePurpose());
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spout;
	}

	@MksService(serviceName = MksServiceEnum.KAP4_REPROCESS_KAP_CA_MESSAGES)
	public SP methodName(SP spIn) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			KAPCaMessage kapCaMessage = session.get(KAPCaMessage.class, spIn.getAsString("OBJID"));
			kapCaMessage.setMessageState(KSPConstants.OP_STAT_GIRIS);
			kapCaMessage.setErrorCode("");
			kapCaMessage.setErrorDesc("");
			kapCaMessage.setSenderReference(KAPUtil.getKapSenderReference());
			session.update(kapCaMessage);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}

	@MksService(serviceName = MksServiceEnum.GET_SWIFT_PROCESS_REF)
	public SP getNewSwiftProcessRef(SP spin) throws KSPException {
		try {
			spin.put("SWIFT_PROCESS_REF_NO", KAPUtil.getNewSwiftProcessRef());
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spin;
	}

	@MksService(serviceName = MksServiceEnum.GET_FOP_NOTIF_PARAM_MEMBERS)
	public SP getFopNotifParamMembers(SP spin) throws KSPException {
		List list = null;
		SP spout = new SP();
		try {
			list = KAPUtil.getFopNotifParamMembers(spin.getAsString("FLAG"), spin.getAsString("FLAG_VALUE"));
			for (int i = 0; i < list.size(); i++) {
				spout.put("NOTIF_MEMBER_LIST", i, "MBR_OID", list.get(i).toString());
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spout;
	}

}