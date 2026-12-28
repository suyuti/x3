package tr.com.mkk.ksp.common.engine;

import java.util.List;

import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.engine.orm.EngineRun;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

@Component(name = MksComponent.Common)
public class EngineLogger {
	/**
	 * LOG_ENGINE_RUN
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.LOG_ENGINE_RUN)
	public SP log(SP spIn) throws KSPException {
		Session session = null;
		String runId;
		EngineRun engineRun = null;
		Query<?> query;
		SP spOut = new SP();
		try {
			session = HibernateUtil.getSession(KSPConstants.QuartzDS);
			int totalCount = spIn.getIntOrZero(KSPConstants.JOB_QUERY_SIZE);
			if (spIn.existsKey("RUN_ID")) {
				runId = spIn.getAsString("RUN_ID");
				String queryString = "SELECT engineRun " +
						"FROM EngineRun engineRun " +
						"WHERE engineRun.objid=:runId ";
				query = session.createQuery(queryString);
				query.setParameter("runId", runId);
				List list = query.list();
				if (list.size() > 0) {
					engineRun = (EngineRun) list.get(0);
					engineRun.setEngineEndDate(new MKKDateTime().getDateTime());
				}
				if (totalCount > 0)
					engineRun.setTotalCount(totalCount);
				session.update(engineRun);
				session.flush();
				HibernateUtil.evict(engineRun, session);
			}
			else {
				String engineOid = spIn.getAsString("ENGINE_OID");
				String instance = spIn.getAsString("INSTANCE");
				engineRun = new EngineRun();
				engineRun.setInstance(instance);
				engineRun.setEngineObjId(engineOid);
				engineRun.setRecordStatus(KSPConstants.STATUS_ACTIVE);
				engineRun.setEngineStartDate(new MKKDateTime().getDateTime());
				engineRun.setActivationStatus(spIn.getAsString("ACTIVATION_STATUS"));
				if (totalCount > 0)
					engineRun.setTotalCount(totalCount);
				session.save(engineRun);
				session.flush();
				HibernateUtil.evict(engineRun, session);
				spOut.put("RUN_ID", engineRun.getObjid());
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spOut;
	}

}