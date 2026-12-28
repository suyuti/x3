package tr.com.mkk.ksp.notification;

import java.math.BigDecimal;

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
import tr.com.mkk.ksp.notification.internal.BSConstants;

/**
 * @author scelik
 */
@Component(name = MksComponent.Notification)
public class BS92 implements KSPConstants {

	/**
	 * SERVICE_BS92_PROCESS_SWIFT_OUT : BS92_PROCESS_SWIFT_OUT
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.BS92_PROCESS_SWIFT_OUT)
	public SP processSwiftOut(SP spin) throws KSPException {
		try {
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("update NotificationList nl set  ");
			queryBuilder.append("  nl.notifStat = :updateNotifStat , nl.notifListReason = :notifListReason ");
			queryBuilder.append("where nl.notifStat =:notifStat and nl.objid in (");
			queryBuilder.append("  select so.notifListOid from SwiftOut so where so.read =:read ");
			queryBuilder.append("and so.resultCode in (:resultCodeList) ) ");
			Query<?> query = HibernateUtil.getSession().createQuery(queryBuilder.toString());

			query.setParameter("updateNotifStat", BSConstants.STAT_HATALI);
			query.setParameter("notifListReason", "BS92_PROCESS_SWIFT_OUT");

			query.setParameter("read", new BigDecimal(BSConstants.READ));
			query.setParameterList("resultCodeList", new String[] { "X", "N" });
			query.setParameter("notifStat", BSConstants.NOTIF_SENT);
			query.setMaxResults(Integer.parseInt(spin.getAsString("MAX_QUERY_COUNT")));
			int size  = query.executeUpdate();
			spin.put(KSPConstants.JOB_QUERY_SIZE, size);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}
}