
package tr.com.mkk.ksp.common.engine;

import java.util.concurrent.TimeoutException;

import org.quartz.DisallowConcurrentExecution;
import org.quartz.InterruptableJob;
import org.quartz.JobExecutionContext;
import org.quartz.JobExecutionException;
import org.quartz.PersistJobDataAfterExecution;
import org.quartz.UnableToInterruptJobException;

import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.engine.orm.EngineDefinition;
import tr.com.mkk.ksp.common.enums.EngineExecuterBean;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * Calisma zamani gelen motor islemin altindaki tum gorevlerin calistirilmasini saglayan islevler sunar. Calisma zamani geldiginde bu sinifin execute () yontemi Quartz tarafindan otomatikman cagrilir.
 * 
 * @author merden
 */

@PersistJobDataAfterExecution
@DisallowConcurrentExecution
public class EngineJobRun implements InterruptableJob {

	private static final String TIMEOUT_LOG = "Engine has timed out after ";
	private volatile Thread jobThread;
	private String jobOid = null;

	public EngineJobRun() {
	}

	public void interrupt() throws UnableToInterruptJobException {
		try {
			if (jobThread != null) {
				jobThread.interrupt();
				if (jobThread.isInterrupted()) {
					try {
						MkkLogger.log(MkkLevel.WARN, "interrupt() >> Engine has interrupted,  OID: " + jobOid);
						SP updateSP = new SP();
						updateSP.setServiceName(MksServiceEnum.COMMON_UPDATE_ENGINE_STATUS);
						updateSP.put("OBJID", jobOid);
						updateSP.put("ENGINE_STATUS", KSPConstants.STOPPED);
						ServiceExecuter.executeInNewTx(updateSP);
					}
					catch (KSPException ke) {
						throw new UnableToInterruptJobException(ke);
					}
				}
				else {
					throw new UnableToInterruptJobException("The job: " + jobOid + "was unable to interrupted.");
				}
			}
		}
		catch (UnableToInterruptJobException e) {
			throw e;
		}
		finally {
			jobThread = null;
		}
	}

	public void execute(JobExecutionContext context) throws JobExecutionException {

		try {
			long startTime = System.currentTimeMillis();
			jobOid = context.getJobDetail().getKey().getName();
			EngineDefinition engineDef = CacheHelper.getCacheByOid(jobOid, EngineDefinition.class);
			EngineExecuterBean executerBean = EngineExecuterBean.getExecuterBeanFromDBColumnValue(engineDef.getExecuterBean());

			SP sp = new SP();
			jobThread = new Thread(new Runnable() {
				@Override
				public void run() {

					try {
						sp.setServiceName(MksServiceEnum.SERVICE_ENGINE_EXECUTE_JOB);
						sp.put("ENGINE_OID", jobOid);
						sp.put("MAX_QUERY_COUNT", context.getTrigger().getJobDataMap().containsKey("maxQueryCount") ? String.valueOf(context.getTrigger().getJobDataMap().get("maxQueryCount")) : "");
						// Execute Engine Job
						EngineUtil.executeEngineJob(executerBean, sp);
					}
					catch (KSPException e) {						
						MkkLogger.log(MkkLevel.ERROR, Tools.stackTraceToString(e));
					}

				}
			});

			jobThread.start();

			while (jobThread.isAlive() && System.currentTimeMillis() - startTime < executerBean.getTimeout()) {
				Thread.sleep(1000);
			}
			
			if (jobThread.isAlive()) {
				jobThread.interrupt();
				if (jobThread.isInterrupted() && System.currentTimeMillis() - startTime >= executerBean.getTimeout()) {
					String timeoutExceptionLog = TIMEOUT_LOG + executerBean.getTimeout() + " ms, Engine Name: " + engineDef.getEngineName();
					MkkLogger.log(MkkLevel.ERROR, timeoutExceptionLog);
					if (sp.existsAndNotEmpty("ENGINE_RUN_ID")) {
						SP service = new SP();
						service.setServiceName(MksServiceEnum.LOG_ENGINE_RUN);
						service.put("ACTIVATION_STATUS", sp.getAsString("ENGINE_ACTIVATION_STATUS"));
						service.put("ENGINE_OID", jobOid);
						service.put("INSTANCE", EngineUtil.getInstanceId());
						service.put("RUN_ID", sp.getAsString("ENGINE_RUN_ID"));
						service.put(KSPConstants.JOB_QUERY_SIZE, sp.getIntOrZero(KSPConstants.JOB_QUERY_SIZE));
						ServiceExecuter.executeInNewTx(service);
					}

					throw new TimeoutException(timeoutExceptionLog);
				}
				else {
					throw new UnableToInterruptJobException("The job: " + jobOid + " was unable to interrupted, after " + executerBean.getTimeout() + " ms");
				}
			}
		}
		catch (Exception e) {
			throw new JobExecutionException(e);
		}
		finally {
			jobThread = null;
		}
	}
}