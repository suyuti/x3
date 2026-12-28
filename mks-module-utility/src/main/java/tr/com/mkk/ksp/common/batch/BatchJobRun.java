
package tr.com.mkk.ksp.common.batch;

import java.util.concurrent.TimeoutException;

import org.apache.commons.lang3.StringUtils;
import org.quartz.DisallowConcurrentExecution;
import org.quartz.Job;
import org.quartz.JobExecutionContext;
import org.quartz.JobExecutionException;
import org.quartz.JobKey;
import org.quartz.PersistJobDataAfterExecution;
import org.quartz.SchedulerException;
import org.quartz.UnableToInterruptJobException;

import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * Calisma zamani gelen periyodik islemin altindaki tum gorevlerin calistirilmasini saglayan islevler sunar. Calisma zamani geldiginde bu sinifin execute () yontemi Quartz tarafindan otomatikman
 * cagrilir.
 * 
 * @author merden
 */

@PersistJobDataAfterExecution
@DisallowConcurrentExecution
public class BatchJobRun implements Job {

	private static final long BATCH_MAX_TIMEOUT = 10800000L;
	private static final String TIMEOUT_LOG = "Batch has timed out after ";
	private volatile Thread jobThread;
	private String jobOid = null;

	public BatchJobRun() {
	}

	/**
	 * Calisma zamani gelen ise ait gorevler, tek bir transaction icinde calistirilir Bir isin calisma zamani geldiginde Quartz tarafindan otomatikman bu yontem cagrilir.
	 * 
	 * @throws JobExecutionException
	 */

	public void execute(JobExecutionContext context) throws JobExecutionException {

		try {
			long startTime = System.currentTimeMillis();
			jobOid = context.getJobDetail().getKey().getName();

			SP sp = new SP();
			jobThread = new Thread(new Runnable() {
				@Override
				public void run() {
					try {
						sp.setServiceName(MksServiceEnum.SERVICE_BATCH_EXECUTE);
						sp.put("BATCH_DEF_OID", jobOid);
						sp.put("TRIGGER_GROUP", context.getTrigger().getKey().getGroup());
						sp.put("TRIGGER_NAME", context.getTrigger().getKey().getName());

						try {
							ServiceExecuter.executeBatchInNewTx(sp);
						}
						catch (KSPException ex) {
							if (!StringUtils.equals(ex.getCode(), ErrorConstants.PI02_errorCode))
								MkkLogger.log(MkkLevel.WARN, "Job '" + context.getJobDetail().getKey(), ex);

							return;
						}

						sp.setServiceName(MksServiceEnum.SERVICE_GET_CHAIN_BATCH);
						SP resultSp = ServiceExecuter.executeInNewTx(sp);

						JobKey sj = resultSp.existsAndNotBlank("NEXT_BATCH_OID") ? new JobKey(resultSp.getAsString("NEXT_BATCH_OID"), context.getJobDetail().getKey().getGroup()) : null;

						if (sj != null) {

							MkkLogger.log(MkkLevel.INFO, "Job '" + context.getJobDetail().getKey() + "' will now chain to Job '" + sj + "'");

							try {
								context.getScheduler().triggerJob(sj);
							}
							catch (SchedulerException se) {
								MkkLogger.log(MkkLevel.ERROR, "Error encountered during chaining to Job '" + sj + "'", se);
								throw se;
							}
						}
					}
					catch (Exception e) {
						MkkLogger.log(MkkLevel.ERROR, Tools.stackTraceToString(e));
					}
				}
			});

			jobThread.start();

			while (jobThread.isAlive() && System.currentTimeMillis() - startTime < BATCH_MAX_TIMEOUT) {
				Thread.sleep(1000);
			}
			if (jobThread.isAlive()) {
				jobThread.interrupt();
				if (jobThread.isInterrupted() && System.currentTimeMillis() - startTime >= BATCH_MAX_TIMEOUT) {
					String timeoutExceptionLog = TIMEOUT_LOG + BATCH_MAX_TIMEOUT + " ms, OID: " + jobOid;
					MkkLogger.log(MkkLevel.ERROR, timeoutExceptionLog);
					if (sp.existsAndNotEmpty("BATCH_RUN_OID")) {
						SP service = new SP();
						service.setServiceName(MksServiceEnum.SERVICE_BATCH_ADD_TO_BATCH_EXECUTION_HISTORY);
						service.put("MESSAGE_OID", sp.getAsString("MESSAGE_OID"));
						service.put("BATCH_DEF_OID", jobOid);
						service.put("SET_END_DATE", true);
						service.put("RUN_DESCRIPTION", timeoutExceptionLog);
						service.put("BATCH_RUN_OID", sp.getAsString("BATCH_RUN_OID"));
						service.put(KSPConstants.JOB_QUERY_SIZE, sp.getIntOrZero(KSPConstants.JOB_QUERY_SIZE) );
						ServiceExecuter.executeInNewTx(service);
					}
					throw new TimeoutException(timeoutExceptionLog);
				}
				else {
					throw new UnableToInterruptJobException("The job: " + jobOid + " was unable to interrupted, after " + BATCH_MAX_TIMEOUT + " ms");
				}
			}

		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.ERROR, "Job '" + context.getJobDetail().getKey() + "' will not chain to Job because of error '", e);
		}
		finally {
			jobThread = null;
		}
	}

}
