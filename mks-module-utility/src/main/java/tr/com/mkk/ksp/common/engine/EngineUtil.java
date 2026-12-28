package tr.com.mkk.ksp.common.engine;

import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.hibernate.Session;
import org.hibernate.query.Query;
import org.quartz.JobDetail;
import org.quartz.JobExecutionContext;
import org.quartz.JobKey;
import org.quartz.Scheduler;
import org.quartz.TriggerKey;
import org.quartz.impl.matchers.GroupMatcher;

import tr.com.mkk.dao.exception.DaoException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.QuartzUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.engine.orm.EngineCron;
import tr.com.mkk.ksp.common.engine.orm.EngineDefinition;
import tr.com.mkk.ksp.common.engine.orm.EngineStatus;
import tr.com.mkk.ksp.common.enums.EngineExecuterBean;
import tr.com.mkk.ksp.common.enums.EngineType;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.conf.ConfigurationFacade;
import tr.com.mkk.ksp.core.constants.BaseErrorConstants;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.JmsUtil;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Common)
public class EngineUtil {

	private static final long ENGINE_DELAY_TIME = 180000L;
	private static final String PARAM_ENGINE_TYPE = "ENGINE_TYPE";
	private static final String ENGINE_NOT_FOUND_MESSAGE = "Engine couldn't found ! oid: ";

	@MksService(serviceName = MksServiceEnum.MKS_INITIALIZE_ENGINE)
	public SP initializeEngine1(SP spIn) throws KSPException {
		try {
			String engineTypeStr = spIn.getAsString(PARAM_ENGINE_TYPE);
			EngineType engineType = EngineType.valueOf(engineTypeStr);
			
			if (isEngineAdmin(engineType))
				EngineUtil.resetScheduler(engineType);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spIn;
	}
	
	@MksService(serviceName = MksServiceEnum.MKS_INITIALIZE_ENGINE_RUN_CONTROL)
	public SP runControl(SP spin) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession(KSPConstants.QuartzDS);

			StringBuilder engineRunCleaner = new StringBuilder();
			engineRunCleaner.append("update engine_runs er ");
			engineRunCleaner.append("   set er.engine_end_date = sysdate");
			engineRunCleaner.append(" where trunc(er.engine_start_date)=trunc(sysdate)");
			engineRunCleaner.append("   and er.engine_end_date is null");
			engineRunCleaner.append("   and er.record_status='A'");
			
			Query<?> query = session.createSQLQuery(engineRunCleaner.toString());
			query.executeUpdate();
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spin;
	}

	public static void initializeEngines() throws KSPException {
		for (EngineType engineType : EngineType.values())
			initializeEngine(engineType);
	}
	
	public static void initializeEngine(EngineType engineType) throws KSPException {
		String logPrefix = "initializeEngine [ " + engineType.getEngineDesc() + " ] >> ";
		
		if (!isEngineEnabled(engineType)) {
			MkkLogger.log(MkkLevel.INFO, logPrefix + "engines has not been initialized because of disabled in this instance.");
			return;
		}
		
		// loading mks engine....
		SP serviceSP = new SP();
		serviceSP.setServiceName(MksServiceEnum.MKS_INITIALIZE_ENGINE);
		serviceSP.put(PARAM_ENGINE_TYPE, engineType.toString());
		ServiceExecuter.executeInNewTx(serviceSP);
		
		MkkLogger.log(MkkLevel.INFO, logPrefix + "engines has been initialized successfully.");
		
		activateScheduler(engineType);
		
		MkkLogger.log(MkkLevel.INFO, logPrefix + "engines has been activated successfully.");
	}
	
	/**
	 * SERVICE_ENGINE_RESET_SCHEDULER
	 * 
	 * Varsa, calismakta olan takvim icindeki tum isleri silerek, veritabanindaki guncel isleri yukler ve takvimi calistirir. Bu islemler sirasinda, calismakta olan isler durdurulmaz. Ancak, bir
	 * sonraki calismalari yeni takvime gore gerceklesir.
	 * 
	 */
	protected static void resetScheduler(EngineType engineType) throws KSPException {

		EngineDefaultInstance engineInstance = null;
		String logPrefix = "resetScheduler [ " + engineType.getEngineDesc() + " ] >> ";
		try {
			MkkLogger.log(MkkLevel.INFO, logPrefix + "is started");
			
			// Get Engine Instance (ENGINE, ENGINE_OI, ENGINE_TVS...)
			engineInstance = getInstance(engineType);

			Scheduler engineScheduler = engineInstance.getEngineScheduler();

			// Clear scheduler
			engineScheduler.clear();
			
			MkkLogger.log(MkkLevel.INFO, logPrefix + "cleared Scheduler");

			// Load Engines
			loadEngines(engineInstance, engineType);
			
			MkkLogger.log(MkkLevel.INFO, logPrefix + "engines are loaded");

			Set<TriggerKey> triggerKeys;
			TriggerKey triggerKey;
			Iterator<TriggerKey> triggerKeyIterator;
			List<String> groupList = engineScheduler.getTriggerGroupNames();
			for (String group : groupList) {
				triggerKeys = engineScheduler.getTriggerKeys(GroupMatcher.triggerGroupEquals(group));
				triggerKeyIterator = triggerKeys.iterator();
				while (triggerKeyIterator.hasNext()) {
					triggerKey = triggerKeyIterator.next();
					MkkLogger.log(MkkLevel.INFO, "resetScheduler: The Engine job [" + triggerKey.getGroup() + "-" + triggerKey.getName() + "] has been scheduled.");
				}
			}

			MkkLogger.log(MkkLevel.INFO, logPrefix + "engine Scheduler has been resetted");
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.FATAL, "resetScheduler: Error occured while resetting [ " + engineType.getEngineDesc() + " ] engines..", e);
			if (engineInstance != null)
				shutDownScheduler(engineType);

			ExceptionHandler.throwException(e);
		}
	}

	@SuppressWarnings("unchecked")
	private static void loadEngines(EngineDefaultInstance engineInstance, EngineType engineType) throws KSPException {
		String jobName = "";

		try {
			String logPrefix = "loadEngines [ " + engineType.getEngineDesc() + " ] >> ";
			
			Session session = HibernateUtil.getSession(KSPConstants.QuartzDS);
			
			engineInstance.clearScheduler();
			
			MkkLogger.log(MkkLevel.INFO, logPrefix + "cleared Scheduler");

			// Engine definition
			Query<EngineDefinition> engineDefquery = session.createQuery("select ed from EngineDefinition ed where ed.criticalStatus = :criticalStatus ");
			engineDefquery.setParameter("criticalStatus", engineType.getDbColumnValue());
			List<EngineDefinition> engineDefList = engineDefquery.list();
			if (!engineDefList.isEmpty()) {
				SP sp = new SP();
				sp.setServiceName(MksServiceEnum.MKS_INITIALIZE_ENGINE_RUN_CONTROL);
				ServiceExecuter.executeInNewTx(sp);

				JobDetail jobDetail;
				EngineCron engineCron;
				Iterator<EngineCron> engineCronIterator;
				
				for (EngineDefinition engineDefinition : engineDefList) {
					jobName = engineDefinition.getEngineName() + "-" + engineDefinition.getObjid();

					if (engineDefinition.getEngineCrons() != null) {
						jobDetail = QuartzUtil.addJob(engineInstance.getGroup(), engineDefinition.getObjid(), engineType);
						
						engineCronIterator = engineDefinition.getEngineCrons().iterator();
						while (engineCronIterator.hasNext()) {
							engineCron = engineCronIterator.next();
							if (engineCron.getRecordStatus().equals(KSPConstants.STATUS_ACTIVE))
								QuartzUtil.addTrigger(engineInstance.getEngineScheduler(), engineInstance.getGroup(), jobDetail, engineCron.getCronExpression(), null, ENGINE_DELAY_TIME,
								        false, engineCron.getStartDate(), engineCron.getEndDate(), engineCron.getMaxQueryCount(), engineCron.getDaily());
						}
					}

					// EngineStatus operations
					addEngineStatus(engineDefinition.getObjid());
				}
				
				MkkLogger.log(MkkLevel.INFO, logPrefix + "has been finished");
			}
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "Error occured while loading engines.. jobName: " + jobName, e);
			throw new KSPException(BaseErrorConstants.XS014_errorCode, "Motor yüklenirken hata aldi. Motor: {0} ", new String[] { jobName + " (" + e.getMessage() + ")" });
		}
	}

	@SuppressWarnings("unchecked")
	private static void addEngineStatus(String engineOid) throws DaoException {
		Session session = HibernateUtil.getSession(KSPConstants.QuartzDS);

		Query<EngineStatus> engineStatusQuery = session.createQuery("select es from EngineStatus es where es.engineDefOid = :engineDefOid ");
		engineStatusQuery.setParameter("engineDefOid", engineOid);
		
		List<EngineStatus> engineStatusList = engineStatusQuery.list();
		if (!engineStatusList.isEmpty()) {
			EngineStatus engineStatus = engineStatusList.get(0);
			engineStatus.setStatus(KSPConstants.STARTED);
			engineStatus.setOpDate(new MKKDateTime().getDateTime());
			session.update(engineStatus);
		}
		else {
			EngineStatus engineStatus = new EngineStatus();
			engineStatus.setEngineDefOid(engineOid);
			engineStatus.setOpDate(new MKKDateTime().getDateTime());
			engineStatus.setStatus(KSPConstants.STARTED);
			session.save(engineStatus);
		}

		session.flush();
	}
	
	public static void resetJob(EngineDefinition engineDefinition) throws KSPException {
		resetJob(engineDefinition.getCriticalStatus(), engineDefinition.getObjid());
	}

	public static void resetJob(String criticalStatus, String engineOid) throws KSPException {
		try {
			String logPrefix = "resetJob [ " + engineOid + " ] >> ";
			
			MkkLogger.log(MkkLevel.INFO, logPrefix + "is started");
			
			EngineType engineType = EngineType.getEngineTypeFromDBColumnValue(criticalStatus);
			
			deleteJob(criticalStatus, engineOid);

			Session session = HibernateUtil.getSession(KSPConstants.QuartzDS);

			EngineDefinition job = session.get(EngineDefinition.class, engineOid);

			if (job != null && job.getEngineCrons() != null) {
				EngineDefaultInstance engineInstance = getInstance(engineType);

				JobDetail jobDetail = QuartzUtil.addJob(engineInstance.getGroup(), job.getObjid(), engineType);

				Iterator<EngineCron> engineCronIterator = job.getEngineCrons().iterator();

				while (engineCronIterator.hasNext()) {
					EngineCron engineCron = engineCronIterator.next();
					if (engineCron.getRecordStatus().equals(KSPConstants.STATUS_ACTIVE))
						QuartzUtil.addTrigger(engineInstance.getEngineScheduler(), engineInstance.getGroup(), jobDetail, engineCron.getCronExpression(), null, 0L, false,
						        engineCron.getStartDate(), engineCron.getEndDate(), engineCron.getMaxQueryCount(), engineCron.getDaily());
				}
			}
			
			MkkLogger.log(MkkLevel.INFO, logPrefix + "has been finished");

			HibernateUtil.evict(job, session);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	public static void deleteJob(EngineDefinition engineDefinition) throws KSPException {
		deleteJob(engineDefinition.getCriticalStatus(), engineDefinition.getObjid());
	}
	
	public static void deleteJob(String criticalStatus, String engineOid) throws KSPException {
		try {
			String logPrefix = "deleteJob [ " + engineOid + " ] >> ";
			
			MkkLogger.log(MkkLevel.INFO, logPrefix + "is started");
			
			EngineType engineType = EngineType.getEngineTypeFromDBColumnValue(criticalStatus);
			
			EngineDefaultInstance engineInstance = getInstance(engineType);

			JobKey jobKey = new JobKey(engineOid, engineInstance.getGroup());
			if (null != engineInstance.getEngineScheduler().getJobDetail(jobKey)) {
				engineInstance.getEngineScheduler().deleteJob(jobKey);
				MkkLogger.log(MkkLevel.INFO, logPrefix + "has been deleted.");
			}
			else
				MkkLogger.log(MkkLevel.WARN, logPrefix + "could not find in scheduler !!");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	public static void interruptEngine(String engineOid) throws KSPException {
		String jobName = "";
		try {
			String logPrefix = "interruptEngine [ " + engineOid + " ] >> ";
			MkkLogger.log(MkkLevel.INFO, logPrefix + "is started");
			
			EngineDefinition engineDefinition = CacheHelper.getCacheByOid(engineOid, EngineDefinition.class);

			if (engineDefinition != null) {
				jobName = engineDefinition.getEngineName() + "-" + engineOid;

				EngineType engineType = EngineType.getEngineTypeFromDBColumnValue(engineDefinition.getCriticalStatus());
				EngineDefaultInstance engineInstance = getInstance(engineType);
				String group = engineInstance.getGroup();
				JobKey jobKey = new JobKey(engineOid, group);
				engineInstance.getEngineScheduler().interrupt(jobKey);
				
				MkkLogger.log(MkkLevel.INFO, logPrefix + "has been interrupted.");
			}
			else
				MkkLogger.log(MkkLevel.WARN, logPrefix + "interruptEngine >> " + ENGINE_NOT_FOUND_MESSAGE);
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "Exception while interrupting engine", e);
			throw (new KSPException(BaseErrorConstants.XS014_errorCode, "Motor durdurulurken hata aldi. Motor: {0} ", new String[] { jobName }));
		}
	}

	public static void stopEngineScheduler(String engineOid) throws KSPException {
		String jobName = "";

		try {
			String logPrefix = "stopEngineScheduler [ " + engineOid + " ] >> ";
			MkkLogger.log(MkkLevel.INFO, logPrefix + "is started");
			
			EngineDefinition engineDefinition = CacheHelper.getCacheByOid(engineOid, EngineDefinition.class);

			if (engineDefinition != null) {
				jobName = engineDefinition.getEngineName() + "-" + engineOid;

				EngineType engineType = EngineType.getEngineTypeFromDBColumnValue(engineDefinition.getCriticalStatus());
				EngineDefaultInstance engineInstance = getInstance(engineType);
				String group = engineInstance.getGroup();
				JobKey jobKey = new JobKey(engineOid, group);
				if (null != engineInstance.getEngineScheduler().getJobDetail(jobKey)) {
					engineInstance.getEngineScheduler().pauseJob(jobKey);
					MkkLogger.log(MkkLevel.INFO, logPrefix + "has been stopped.");
				}
				else
					MkkLogger.log(MkkLevel.WARN, logPrefix + "could not find in scheduler !!");
			}
			else
				MkkLogger.log(MkkLevel.WARN, logPrefix + ENGINE_NOT_FOUND_MESSAGE);
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "Exception while stopping engine", e);
			throw new KSPException(BaseErrorConstants.XS014_errorCode, "Motor durdurulurken hata aldi. Motor: {0} ", new String[] { jobName });
		}
	}

	public static void startEngineScheduler(String engineOid) throws KSPException {
		String jobName = "";
		try {
			String logPrefix = "startEngineScheduler [ " + engineOid + " ] >> ";
			MkkLogger.log(MkkLevel.INFO, logPrefix + "is started");
			
			EngineDefinition engineDefinition = CacheHelper.getCacheByOid(engineOid, EngineDefinition.class);

			if (engineDefinition != null) {
				jobName = engineDefinition.getEngineName() + "-" + engineOid;
				
				EngineType engineType = EngineType.getEngineTypeFromDBColumnValue(engineDefinition.getCriticalStatus());
				EngineDefaultInstance engineInstance = getInstance(engineType);
				JobKey jobKey = new JobKey(engineOid, engineInstance.getGroup());
				if (engineInstance.getEngineScheduler().checkExists(jobKey)) {
					engineInstance.getEngineScheduler().resumeJob(jobKey);
					MkkLogger.log(MkkLevel.INFO, logPrefix + "has been started.");
				}
				else
					MkkLogger.log(MkkLevel.WARN, logPrefix + "could not find in scheduler !!");
			}
			else
				MkkLogger.log(MkkLevel.WARN, logPrefix + ENGINE_NOT_FOUND_MESSAGE);
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "Exception while starting engine", e);
			throw new KSPException(BaseErrorConstants.XS014_errorCode, "Motor başlatılırken hata aldi. Motor: {0} ", new String[] { jobName });
		}
	}

	public static void activateScheduler(EngineType engineType) throws KSPException {
		try {
			String logPrefix = "activateScheduler [ " + engineType.getEngineDesc() + " ] >> ";
			
			MkkLogger.log(MkkLevel.INFO, logPrefix + "is started");
			
			getInstance(engineType).startScheduler();
			
			MkkLogger.log(MkkLevel.INFO, logPrefix + "has been activated.");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	public static void shutDownScheduler(EngineType engineType) throws KSPException {
		try {
			String logPrefix = "shutDownScheduler [ " + engineType.getEngineDesc() + " ] >> ";
			
			MkkLogger.log(MkkLevel.INFO, logPrefix + "is started");
			
			getInstance(engineType).shutDownScheduler();
			
			MkkLogger.log(MkkLevel.INFO, logPrefix + "has been made shutDown.");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	public static void stopScheduler(EngineType engineType, String userCode) throws KSPException {
		try {
			String logPrefix = "stopScheduler [ " + engineType.getEngineDesc() + " ] >> ";
			
			MkkLogger.log(MkkLevel.INFO, logPrefix + "is started");
			
			getInstance(engineType).stopScheduler(userCode, getInstanceId());
			
			MkkLogger.log(MkkLevel.INFO, logPrefix + "has been stopped.");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	public static String getInstanceId() {
		String instanceId = "";
		if (ConfigurationFacade.getInstance().containsCategory("quartz-engine"))
			instanceId = ConfigurationFacade.getInstance().getProperty("org.quartz.scheduler.instanceId", "", EngineType.ENGINE.getPropertyParamKey());
		else
			instanceId = ConfigurationFacade.getInstance().getProperty("instanceId", "", "general");

		return instanceId;
	}
	
	public static boolean isEngineAdmin(EngineType engineType) {
		return ConfigurationFacade.getInstance().containsCategory(engineType.getPropertyParamKey()) && ConfigurationFacade.getInstance().getProperty("admin", "", engineType.getPropertyParamKey()).equals("true");
	}
	
	public static boolean isEngineEnabled(EngineType engineType) {
		return ConfigurationFacade.getInstance().containsCategory(engineType.getPropertyParamKey()) && ConfigurationFacade.getInstance().getProperty("status", "", engineType.getPropertyParamKey()).equals("enabled");
	}

	public static String getCurrentlyExecutingJobs(EngineType engineType) throws KSPException {
		StringBuilder sbJob = new StringBuilder();
		try {
			EngineDefaultInstance engineInstance = getInstance(engineType);
			List<JobExecutionContext> cl = engineInstance.getEngineScheduler().getCurrentlyExecutingJobs();
			for (int i = 0; i < cl.size(); i++)
				sbJob.append(((JobExecutionContext) cl.get(i)).getJobDetail().getKey().getName()).append("\n");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return sbJob.toString();
	}
	
	public static void notifyInterruptScheduler(String engineOid) throws KSPException {
		try {
			String logPrefix = "notifyInterruptScheduler [ " + engineOid + " ] >> ";
			
			MkkLogger.log(MkkLevel.INFO, logPrefix + "is started");
			
			EngineDefinition engineDefinition = CacheHelper.getCacheByOid(engineOid, EngineDefinition.class);
			
			StringBuilder messageBuilder = new StringBuilder();
			messageBuilder.append(EngineConstant.SCHEDULER_ENGINE_INTERRUPT);
			messageBuilder.append(";");
			messageBuilder.append(EngineType.getEngineTypeFromDBColumnValue(engineDefinition.getCriticalStatus()));
			messageBuilder.append(";");
			messageBuilder.append(engineOid);

			JmsUtil.sendTextMessageToTopic(JMSConstants.WEBLOGIC_JMS_SCHEDULER_LISTENER_TOPIC, messageBuilder.toString());
			
			MkkLogger.log(MkkLevel.INFO, logPrefix + "message has been sent.");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}
	
	public static void resetEngineScheduler(String criticalStatus, String userCode) throws KSPException {
		try {
			String logPrefix = "resetEngineScheduler [ " + criticalStatus + " ] >> ";
			
			MkkLogger.log(MkkLevel.INFO, logPrefix + "is started");
			
			StringBuilder messageBuilder = new StringBuilder();
			messageBuilder.append(EngineConstant.SCHEDULER_ENGINE_COMMAND_RESET);
			messageBuilder.append(";");
			messageBuilder.append(EngineType.getEngineTypeFromDBColumnValue(criticalStatus));
			messageBuilder.append(";");
			messageBuilder.append(userCode);

			JmsUtil.sendTextMessageToTopic(JMSConstants.WEBLOGIC_JMS_SCHEDULER_LISTENER_TOPIC, messageBuilder.toString());
			
			MkkLogger.log(MkkLevel.INFO, logPrefix + "message has been sent.");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}
	

	public static void executeEngineJob(EngineExecuterBean executerBean, SP service) throws KSPException {
		switch (executerBean) {
		case KSP_BEAN:
			ServiceExecuter.executeInNewTx(service);
			break;
		case KSP_BATCH_BEAN:
			ServiceExecuter.executeBatchInNewTx(service);
			break;
		case LONG_BEAN:
			ServiceExecuter.executeLongInNewTx(service);
			break;
		}
	}

	private static EngineDefaultInstance getInstance(EngineType engine) throws Exception {
		switch (engine) {
		case ENGINE:
			return EngineInstance.getInstance();
		case ENGINE_CRITICAL:
			return EngineCriticalInstance.getInstance();
		case ENGINE_OI:
			return EngineOiInstance.getInstance();
		case ENGINE_TVS:
			return EngineTVSInstance.getInstance();
		case ENGINE_EDISTRESS:
			return EngineEDistressInstance.getInstance();
		case ENGINE_TURIB:
			return EngineTuribInstance.getInstance();
		default:
			break;
		}

		throw new IllegalArgumentException();
	}
}