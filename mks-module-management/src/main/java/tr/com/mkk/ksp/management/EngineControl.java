package tr.com.mkk.ksp.management;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.engine.EngineUtil;
import tr.com.mkk.ksp.common.engine.orm.EngineRun;
import tr.com.mkk.ksp.common.engine.orm.EngineStatus;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

@Component(name = MksComponent.Management)
public class EngineControl implements KSPConstants, ErrorConstants {

	@MksService(serviceName = MksServiceEnum.START_ENGINE_AT_SERVER)
	public SP startEngineAtServer(SP spin) throws KSPException {

		try {
			EngineUtil.startEngineScheduler(spin.getAsString("OBJID"));
			
			SP updateSP = new SP();
			updateSP.setServiceName(MksServiceEnum.COMMON_UPDATE_ENGINE_STATUS);
			updateSP.put("OBJID", spin.getAsString("OBJID"));
			updateSP.put("ENGINE_STATUS", KSPConstants.STARTED);
			ServiceExecuter.executeInNewTx(updateSP);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return null;
	}

	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.STOP_ENGINE_RUNNING_AT_SERVER)
	public SP stopEngineAtServer(SP spin) throws KSPException {
		try {
			Session session = HibernateUtil.getSession(KSPConstants.QuartzDS);

			boolean isWorking = false;
			String engineOid = spin.getAsString("OBJID");
			
			Query<EngineStatus> query = session.createQuery("select es from EngineStatus es where es.engineDefOid = :engineDefOid");
			query.setParameter("engineDefOid", engineOid);
			List<EngineStatus> engineStatusList = query.list();
			if(!engineStatusList.isEmpty())
				isWorking = engineStatusList.get(0).getStatus().equals(KSPConstants.WORKING);
			
			if (spin.existsKey("STOP") && !isWorking)
				EngineUtil.stopEngineScheduler(engineOid);
			else
				EngineUtil.notifyInterruptScheduler(engineOid);
			
			SP updateSP = new SP();
			updateSP.setServiceName(MksServiceEnum.COMMON_UPDATE_ENGINE_STATUS);
			updateSP.put("OBJID", engineOid);
			updateSP.put("ENGINE_STATUS", KSPConstants.STOPPED);
			ServiceExecuter.executeInNewTx(updateSP);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return null;
	}

	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.LOAD_ENGINE_LOGS)
	public SP getEngineLogs(SP spin) throws KSPException {
		SP spOut = new SP();
		try {
			String engineOID = spin.getAsString("OBJID");
			
			Session session = HibernateUtil.getSession(KSPConstants.QuartzDS);
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select engineRun from EngineRun engineRun ");
			queryBuilder.append(" where engineRun.engineObjId=:engineObjid ");
			queryBuilder.append("   and trunc(engineRun.engineStartDate) >= :today ");
			queryBuilder.append(" order by engineRun.engineStartDate desc ");
			
			Query<EngineRun> query = session.createQuery(queryBuilder.toString());
			query.setParameter("engineObjid", engineOID);
			query.setParameter("today", new MKKDateTime(true).getTime());
			query.setMaxResults(30);

			List<EngineRun> engineRunlist = query.list();
			int index = 0;
			for (EngineRun engineRun : engineRunlist) {
				String workStatus = "";
				if (engineRun.getEngineEndDate() != null)
					workStatus = "Çalıştırıldı ve bitti";
				else
					workStatus = "Çalıştırıldı ve devam ediyor...";

				String activationStatus = "";
				switch (engineRun.getActivationStatus()) {
				case KSPConstants.ACTIVE:
					activationStatus = "AKTIF";
					break;
				case KSPConstants.PASSIVE:
					activationStatus = "PASIF";
					break;
				case KSPConstants.TIME_RESTRICTED:
					activationStatus = "KISITLANMIS";
					workStatus = "Zaman kısıtından dolayı çalıştırılmadı!";
					break;
				default:
					activationStatus = "";
				}

				spOut.put("LIST", index, "INSTANCE_NAME", engineRun.getInstance());
				spOut.put("LIST", index, "ACTIVATION_STATUS", activationStatus);
				spOut.put("LIST", index, "WORK_STATUS", workStatus);
				spOut.put("LIST", index, "START_DATE", MKKDateTimeUtil.formatAsDateTimeDot(engineRun.getEngineStartDate()));
				spOut.put("LIST", index, "END_DATE", MKKDateTimeUtil.formatAsDateTimeDot(engineRun.getEngineEndDate()));

				index++;
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spOut;
	}
}