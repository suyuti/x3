package tr.com.mkk.ksp.common.batch;

import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;
import org.quartz.JobBuilder;
import org.quartz.JobDetail;
import org.quartz.JobExecutionException;
import org.quartz.JobKey;
import org.quartz.Scheduler;
import org.quartz.SimpleScheduleBuilder;
import org.quartz.SimpleTrigger;
import org.quartz.Trigger;
import org.quartz.TriggerBuilder;
import org.quartz.TriggerKey;
import org.quartz.impl.matchers.GroupMatcher;

import tr.com.mkk.dao.exception.DaoException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.QuartzUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.batch.orm.BatchControlStatement;
import tr.com.mkk.ksp.common.batch.orm.BatchDefs;
import tr.com.mkk.ksp.common.enums.BatchType;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.conf.ConfigurationFacade;
import tr.com.mkk.ksp.core.constants.BaseErrorConstants;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.management.orm.QueryDef;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * Batch işlemlerini yapan ortak sınıf
 * 
 * @author merden
 *
 */

@Component(name = MksComponent.Common)
public class BatchUtil {

	private static final String PARAM_BATCH_TYPE = "BATCH_TYPE";
	private static final String OBJID = "objid";
	private static final String PURPOSE_GROUP_QUERY_RESULT = "GROUP_QUERY_RESULT";
	private static final String EXEC_TYPE_PARALEL = "P";


	@MksService(serviceName = MksServiceEnum.MKS_INITIALIZE_BATCH)
	public SP initializeBatch(SP spin) throws KSPException {
		try {
			String batchTypeParam = spin.getAsString(PARAM_BATCH_TYPE);
			BatchType batchType = BatchType.valueOf(batchTypeParam);
			
			if(isBatchAdmin(batchType))
				BatchUtil.resetScheduler(batchType);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spin;
	}

	@MksService(serviceName = MksServiceEnum.MKS_INITIALIZE_BATCHRUN_CONTROL)
	public SP batchRunControl(SP spin) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession(KSPConstants.QuartzDS);

			Query<?> query = session.createSQLQuery("update batch_runs br set br.end_date=sysdate where trunc(br.run_date)=trunc(sysdate) "
					+ "and br.flag='1' and br.end_date is null and br.record_status='A' ");
			query.executeUpdate();

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spin;
	}

	@MksService(serviceName = MksServiceEnum.MKS_RESET_BATCH)
	public SP resetBatch(SP spin) throws KSPException {
		try {
			String batchTypeParam = spin.getAsString(PARAM_BATCH_TYPE);
			BatchType batchType = BatchType.valueOf(batchTypeParam);
			resetJob(spin.getAsString("BATCH_OID"), spin.get("RUN_TIME_FORWARD").toLong(), batchType);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spin;
	}

	public static void updateBatchTrigger(String jobName, String name, String group, Date date) throws KSPException {
		try {
	
			BatchInstance batchInstance = BatchInstance.getInstance();
	
			TriggerKey triggerKey = new TriggerKey(name, group);
	
			SimpleTrigger newTrigger = TriggerBuilder.newTrigger().startAt(date).withSchedule(SimpleScheduleBuilder.simpleSchedule()).withIdentity(triggerKey).build();
	
			Date startDate = null;
	
			if (QuartzUtil.isTriggerDefined(batchInstance.getScheduler(), triggerKey)) {
				startDate = batchInstance.getScheduler().rescheduleJob(triggerKey, newTrigger);
			}
			else {
				JobDetail jobDetail = JobBuilder.newJob(BatchJobRun.class).withIdentity(jobName, group).build();
				startDate = batchInstance.getScheduler().scheduleJob(jobDetail, newTrigger);
			}
	
			if (startDate.compareTo(date) != 0)
				throw new IllegalArgumentException("Trigger güncelleme zaman uyusmazlıgı var!");
	
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	/**
	 * SERVICE_BATCH_RESET_SCHEDULER
	 * 
	 * Varsa, calismakta olan takvim icindeki tum isleri silerek, veritabanindaki guncel isleri yukler ve takvimi calistirir. Bu islemler sirasinda, calismakta olan isler durdurulmaz. Ancak, bir
	 * sonraki calismalari yeni takvime gore gerceklesir.
	 * 
	 */
	public static void resetScheduler(BatchType batchType) throws KSPException {

		Session session = null;
		BatchDefaultInstance batchInstance = null;
		String qJobName = "";
		try {
			
			batchInstance = getInstance(batchType);
			Scheduler batchScheduler = batchInstance.getScheduler();
			
			session = HibernateUtil.getSession(KSPConstants.QuartzDS);
			String cronExp = null;
			String instanceName = getInstanceId(batchType);

			batchScheduler.clear();

			Query<?> query = session.createQuery("select bd from BatchDefs bd "
					+ "where bd.cronExpression is not null and bd.criticalStatus =:criticalStatus and bd.appVersion =:appVersion order by bd.batchName asc ");
			query.setParameter("criticalStatus", batchType.getDbColumnValue());
			query.setParameter("appVersion", KSPConstants.MKS3);

			List<?> list = query.list();

			if (!list.isEmpty()) {
				
				SP batchControlSP = new SP();
				batchControlSP.setServiceName(MksServiceEnum.MKS_INITIALIZE_BATCHRUN_CONTROL);
				ServiceExecuter.executeInNewTx(batchControlSP);
				
				for (int i = 0; i < list.size(); i++) {

					boolean isInChain = false;

					BatchDefs job = (BatchDefs) list.get(i);

					query = session.createSQLQuery("select brel.NEXT_BATCH_DEF_OID from BATCH_DEFINITION_RELS brel "
							+ "where brel.BATCH_DEF_OID = :objid and brel.record_status='A' ");

					query.setParameter(OBJID, job.getObjid());
					List<?> chainList = query.list();

					String nextJobOid = null;
					if (!chainList.isEmpty())
						nextJobOid = (String) chainList.get(0);

					query = session.createQuery("select 1 from BatchDefinitionRel brel where brel.nextBatchDefOid = :objid");
					query.setParameter(OBJID, job.getObjid());

					if (!query.list().isEmpty()) {
						isInChain = true;
					}

					cronExp = job.getCronExpression();
					qJobName = job.getBatchName() + "-" + job.getObjid();
					JobDetail nextJobDetail = null;
					if (nextJobOid != null) {
						nextJobDetail = QuartzUtil.addJob(batchInstance.getGroup(), nextJobOid, batchType);
					}

					JobDetail jobDetail = QuartzUtil.addJob(batchInstance.getGroup(), job.getObjid(), batchType);
					QuartzUtil.addTrigger(batchInstance.getScheduler(), batchInstance.getGroup(), jobDetail, cronExp, nextJobDetail, 180000L, isInChain, null, null, null, null);

				}
			}
					
			List<String> groupList = batchInstance.getScheduler().getTriggerGroupNames();

			for (int i = 0; i < groupList.size(); i++) {
				Set<TriggerKey> triggerKeys = batchInstance.getScheduler().getTriggerKeys(GroupMatcher.triggerGroupEquals(groupList.get(i)));
				Iterator<TriggerKey> triggerKeyIterator = triggerKeys.iterator();
				while (triggerKeyIterator.hasNext()) {
					TriggerKey triggerKey = triggerKeyIterator.next();
					MkkLogger.log(MkkLevel.INFO, "QUARTZ: INSTANCE_ID: [" + instanceName + "] The Batch job [" + triggerKey.getName() + "-" + triggerKey.getName() + "] has been scheduled.");
				}
			}
			
			MkkLogger.log(MkkLevel.INFO, "QUARTZ: INSTANCE_ID: [" + instanceName + "] Scheduler has been resetted");
				
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "Exception while resetting scheduler", e);
			try {
				if(batchInstance != null)
					batchInstance.stopScheduler();
			}
			catch (Exception e1) {
				MkkLogger.log(MkkLevel.WARN, "Exception while stopping scheduler", e);
			}		
			ExceptionHandler.throwException(
					new KSPException(BaseErrorConstants.XS012_errorCode, "Batch yüklenirken hata aldi. Periyodik islem: {0} ", new String[] { qJobName + " (" + e.getMessage() + ")" }));
		}

	}

	public static String getInstanceId(BatchType batchType) throws KSPException {
		String instanceId = "";
		try {
			if (ConfigurationFacade.getInstance().containsCategory(batchType.getPropertyParamKey())) {
				instanceId = ConfigurationFacade.getInstance().getProperty("org.quartz.scheduler.instanceId", "", batchType.getPropertyParamKey());
			}
			else {
				instanceId = ConfigurationFacade.getInstance().getProperty("instanceId", "", "general");
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return instanceId;
	}


	public static void shutDownScheduler(BatchType batchType) throws KSPException {
		try {
			BatchDefaultInstance batchInstance = getInstance(batchType);
			batchInstance.stopScheduler();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	public static void shutDownScheduler(String user, BatchType batchType) throws KSPException {
		try {
			BatchDefaultInstance batchInstance = getInstance(batchType);
			batchInstance.stopScheduler(user, batchType);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	public static void deleteOnlyTriggers(String jobName, BatchType batchType) throws KSPException {
		try {
			BatchDefaultInstance batchInstance = getInstance(batchType);
			JobKey jobKey = new JobKey(jobName, batchInstance.getGroup());
			if (null != batchInstance.getScheduler().getJobDetail(jobKey)) {
				for (Trigger trigger : batchInstance.getScheduler().getTriggersOfJob(jobKey)) {
					batchInstance.getScheduler().unscheduleJob(trigger.getKey());
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	public static void deleteJob(String jobName, BatchType batchType) throws KSPException {
		try {
			BatchDefaultInstance batchInstance = getInstance(batchType);
			JobKey jobKey = new JobKey(jobName, batchInstance.getGroup());
			if (null != batchInstance.getScheduler().getJobDetail(jobKey)) {
				batchInstance.getScheduler().deleteJob(jobKey);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	public static void deleteTrigger(TriggerKey triggerKey, BatchType batchType) throws KSPException {
		try {
			BatchDefaultInstance batchInstance = getInstance(batchType);
			if (null != batchInstance.getScheduler().getTrigger(triggerKey)) {
				batchInstance.getScheduler().unscheduleJob(triggerKey);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	public static void resetJob(String jobObjid, BatchType batchType) throws KSPException {
		resetJob(jobObjid, 0L, batchType);
	}

	public static void resetJob(String jobObjid, Long runTimeForward, BatchType batchType) throws KSPException {
		Session session = null;
		try {

			boolean isInChain = false;
			session = HibernateUtil.getSession(KSPConstants.QuartzDS);

			BatchDefaultInstance batchInstance = getInstance(batchType);

			deleteJob(jobObjid, batchType);

			Query<?> query = session.createQuery("select 1 from BatchDefinitionRel brel where brel.nextBatchDefOid = :objid");
			query.setParameter(OBJID, jobObjid);

			BatchDefs job = null;
			String nextJobOid = null;

			if (!query.list().isEmpty()) {
				isInChain = true;
			}
			query = session.createQuery("select brel.nextBatchDefOid from BatchDefinitionRel brel " + "where brel.batchDefOid = :objid  ");
			query.setParameter(OBJID, jobObjid);
			if (!query.list().isEmpty())
				nextJobOid = (String) query.list().get(0);

			job = session.get(BatchDefs.class, jobObjid);

			if (job != null) {
				String cronExp = job.getCronExpression();
				JobDetail nextJobDetail = null;
				if (nextJobOid != null) {
					nextJobDetail = QuartzUtil.addJob(batchInstance.getGroup(), nextJobOid, batchType);
				}
				JobDetail jobDetail = QuartzUtil.addJob(batchInstance.getGroup(), job.getObjid(), batchType);
				QuartzUtil.addTrigger(batchInstance.getScheduler(), batchInstance.getGroup(), jobDetail, cronExp, nextJobDetail, runTimeForward, isInChain, null, null, null, null);
			}

			HibernateUtil.evict(job, session);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	public static void interruptJob(String jobOid) throws KSPException {
		try {
			BatchInstance batchInstance = BatchInstance.getInstance();
			if (jobOid != null ) {
				String group = batchInstance.getGroup();
				JobKey jobKey = new JobKey(jobOid, group);
				batchInstance.getScheduler().interrupt(jobKey);
			}
		}
		catch (JobExecutionException e) {
			MkkLogger.log(MkkLevel.WARN, "Exception while interrupting Batch.", e);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	public static void initializeBatches() throws KSPException {
		// loading mks batches....
		for (BatchType batchType : BatchType.values())
			initializeBatch(batchType);
	}
	
	
	public static void initializeBatch(BatchType batchType) throws KSPException {
		if (!isBatchEnabled(batchType)) {
			MkkLogger.log(MkkLevel.INFO, "initializeBatch >> [ " + batchType.getBatchDesc() + " ] batch has not been initialized because of disabled in this instance.");
			return;	
		}
		SP batchSP = new SP();
		batchSP.put(PARAM_BATCH_TYPE, batchType.toString());
		batchSP.setServiceName(MksServiceEnum.MKS_INITIALIZE_BATCH);
		ServiceExecuter.executeInNewTx(batchSP);
		
		activateScheduler(batchType);
		
		MkkLogger.log(MkkLevel.INFO, "initializeBatch >> [ " + batchType.getBatchDesc() + " ] batch has been initialized successfully.");
	}

	public static void activateScheduler(BatchType batchType) throws KSPException {
		try {
			getInstance(batchType).startScheduler();
			MkkLogger.log(MkkLevel.INFO, "BatchUtil >> activateScheduler >> [ " + batchType.getBatchDesc() + " ] has been activated.");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}
	

	public static boolean isBatchAdmin(BatchType batchType) {
		return ConfigurationFacade.getInstance().containsCategory(batchType.getPropertyParamKey()) && ConfigurationFacade.getInstance().getProperty("admin", "", batchType.getPropertyParamKey()).equals("true");
	}
	
	public static boolean isBatchEnabled(BatchType batchType) {
		return ConfigurationFacade.getInstance().containsCategory(batchType.getPropertyParamKey()) && ConfigurationFacade.getInstance().getProperty("status", "", batchType.getPropertyParamKey()).equals("enabled");
	}


	public static boolean controlBatchCondition(SP spIn, String batchDefOid, String conditionType, boolean isFromScreen) throws DaoException, KSPException {
		List<BatchControlStatement> list = getConditionList(batchDefOid);

		SP serviceSP;
		for (BatchControlStatement bcs : list) {
			if (bcs.getState().equals(KSPConstants.STATUS_ACTIVE) && bcs.getConditionType().equals(conditionType)) {
				
				// Execute queries and make notification
				if (bcs.getQueryGroupDefOid() != null) {
					serviceSP = new SP();
					serviceSP.put("QUERY_GROUP_DEF_OID", bcs.getQueryGroupDefOid());
					serviceSP.setServiceName(MksServiceEnum.MKS_BATCH_EXECUTE_GROUP_QUERIES);
					if(EXEC_TYPE_PARALEL.equals(bcs.getGroupExecType()))
						ServiceExecuter.executeInQueue(serviceSP, JMSConstants.WEBLOGIC_JMS_SERVICE_QUEUE);
					else
						ServiceExecuter.executeInNewTx(serviceSP);
				}

				if (!isFromScreen && bcs.getQueryDefOid() != null) {
					Session session = HibernateUtil.getSession();
					Query<?> query = session.createSQLQuery(HibernateUtil.clobToString(((QueryDef) session.get(QueryDef.class, bcs.getQueryDefOid())).getSqlQuery()));
					List<?> listQuery = query.list();

					if (!listQuery.isEmpty() && !"0".equals(listQuery.get(0).toString()))
						return true;
				}
			
				if (!isFromScreen && bcs.getMksService() != null) {
					SP spOut = ServiceExecuter.execute(new SP().setServiceName(MksServiceEnum.valueOf(bcs.getMksService())));

					if (spOut.existsKey("SERVICE_RESULT") && !spOut.getAsString("SERVICE_RESULT").equals("0"))
						return true;
				}
			}
		}

		return false;
	}

	@SuppressWarnings("unchecked")
	public static List<BatchControlStatement> getConditionList(String batchDefOid) throws DaoException {
		Session session = HibernateUtil.getSession(KSPConstants.QuartzDS);

		Query<BatchControlStatement> qry = session.createQuery("select bcs from BatchControlStatement bcs where bcs.batchDefOid =:batchDefOid ");
		qry.setParameter("batchDefOid", batchDefOid);
		return qry.list();
	}

	public static String addBatchHistory(String batchObjid, String batchRunOid, String messageOid, boolean newHistory, 
			boolean setEndDate, String runDescription, SP batchParams, boolean isNewTrx, int size)
	        throws KSPException {
		try {
			SP historySP = new SP();
			historySP.put("BATCH_DEF_OID", batchObjid);
			historySP.put("MESSAGE_OID", messageOid);
			historySP.put("RUN_DESCRIPTION", runDescription);
			if (batchParams != null)
				historySP.put("BATCH_PARAMS", batchParams);

			if (StringUtils.isNotBlank(batchRunOid))
				historySP.put("BATCH_RUN_OID", batchRunOid);

			if (newHistory)
				historySP.put("NEW_HISTORY", newHistory);

			if (setEndDate)
				historySP.put("SET_END_DATE", setEndDate);

			historySP.put(KSPConstants.JOB_QUERY_SIZE, size);

			historySP.setServiceName(MksServiceEnum.SERVICE_BATCH_ADD_TO_BATCH_EXECUTION_HISTORY);
			
			SP resultSP;
			if (isNewTrx)
				resultSP = ServiceExecuter.executeInNewTx(historySP);
			else
				resultSP = ServiceExecuter.execute(historySP);
			
			return resultSP.getAsString("BATCH_RUN_OID");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return "";
	}
	
	private static BatchDefaultInstance getInstance(BatchType batchType) throws Exception {
		switch (batchType) {
			case BATCH:
				return BatchInstance.getInstance();
			case BATCH_TVS:
				return BatchTVSInstance.getInstance();
			default:
				break;
		}
		throw new IllegalArgumentException();
	}

	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.MKS_BATCH_EXECUTE_GROUP_QUERIES)
	public SP executeGroupQueries(SP spIn) throws KSPException {
		try {
			String queryGroupDefOid = spIn.getAsString("QUERY_GROUP_DEF_OID");
			
			Session session = HibernateUtil.getSession();

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select qd from QueryGroupContent qgc, QueryDef qd");
			queryBuilder.append(" where qgc.sqlRef = qd.sqlRef");
			queryBuilder.append("   and qd.sqlStat = 'A'");
			queryBuilder.append("   and qd.opStat  = 'ON'");
			queryBuilder.append("   and qgc.queryGroupDefOid = :queryGroupDefOid");
			
			Query<QueryDef> controlSqlQuery = session.createQuery(queryBuilder.toString());
			controlSqlQuery.setParameter("queryGroupDefOid", queryGroupDefOid);
			List<QueryDef> queryDefList = controlSqlQuery.list();

			if (queryDefList.isEmpty()) {
				MkkLogger.log(MkkLevel.WARN, queryGroupDefOid + " icin tanımlı kontrol sorgusu bulunmamaktadır");
				return new SP();
			}

			SP notifSP = new SP(spIn);
			notifSP.put(KSPConstants.MESSAGE_PARAM_TYPE, KSPConstants.BATCH_MSG_TYPE);
			notifSP.put(KSPConstants.MESSAGE_PARAM_PURPOSE, PURPOSE_GROUP_QUERY_RESULT);
			notifSP.remove(KSPConstants.MESSAGE_PARAM_MSG_FUNCTION_OID);

			Query<?> controlQuery;
			List<?> queryResult;
			Object[] queryResultRowObj;
			String queryResultStr = "";
			int queryIndex = 0;
			for (QueryDef queryDef : queryDefList) {
				if (queryDef != null) {
					notifSP.put("QUERY_RESULT_LIST", queryIndex, "QUERY_OBJID", queryDef.getObjid());
					notifSP.put("QUERY_RESULT_LIST", queryIndex, "QUERY_SQL_REF", queryDef.getSqlRef());
					notifSP.put("QUERY_RESULT_LIST", queryIndex, "QUERY_SQL_NAME", queryDef.getSqlName());
					try {
						controlQuery = session.createSQLQuery(HibernateUtil.clobToString(queryDef.getSqlQuery()));
						controlQuery.setMaxResults(1);
						queryResult = controlQuery.list();

						// RESULT_CODE >> S:Success, C:Check, E:Error
						if(queryResult.isEmpty() || queryResult.get(0) == null)
							queryResultStr = "";
						else {
							if(queryResult.get(0) instanceof String)
								queryResultStr = String.valueOf(queryResult.get(0));
							else if (queryResult.get(0) instanceof Object[]) {
								StringBuilder resultBuilder = new StringBuilder();
								for (Object queryResultRow : queryResult) {
									queryResultRowObj = (Object[]) queryResultRow;
									resultBuilder.append(String.valueOf(queryResultRowObj[0]));
									resultBuilder.append(String.valueOf(queryResultRowObj[1]));
									resultBuilder.append(",");
								}
								queryResultStr = resultBuilder.toString();
							}
						}
							
						notifSP.put("QUERY_RESULT_LIST", queryIndex, "RESULT", queryResultStr);
						notifSP.put("QUERY_RESULT_LIST", queryIndex, "RESULT_CODE", (StringUtils.isBlank(queryResultStr) || StringUtils.equals("0", queryResultStr)) ? "S" : "C");
					}
					catch (Exception e) {
						MkkLogger.log(MkkLevel.WARN, "executeControlQueries >> queryDefOid [ " + queryDef.getObjid() + " ]", e);
						notifSP.put("QUERY_RESULT_LIST", queryIndex, "RESULT_CODE", "E");
						notifSP.put("QUERY_RESULT_LIST", queryIndex, "EXCEPTION", e.getMessage());
					}
					
					queryIndex++;
				}
			}

			notifSP.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
			ServiceExecuter.execute(notifSP);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return new SP();
	}
}