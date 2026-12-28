package tr.com.mkk.ksp.common.batch;

import java.util.Properties;

import org.quartz.Scheduler;
import org.quartz.SchedulerException;
import org.quartz.SchedulerFactory;
import org.quartz.impl.StdSchedulerFactory;

import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.enums.BatchType;
import tr.com.mkk.ksp.core.conf.ConfigurationFacade;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

public class BatchDefaultInstance {

	private Scheduler batchScheduler;
	private String groupName;
	private String propertyParamKey;
	private String batchDescription;

	public BatchDefaultInstance(BatchType batchType) throws Exception {
		this(batchType.getGroupName(), batchType.getPropertyParamKey(), batchType.getBatchDesc());
	}

	public BatchDefaultInstance(String groupName, String propertyParamKey, String batchInstanceName) throws Exception {
		super();
		this.groupName = groupName;
		this.propertyParamKey = propertyParamKey;
		this.batchDescription = batchInstanceName;

		initializeBatch();
	}

	private void initializeBatch() throws SchedulerException {
		// Set properties
		Properties batchProps = ConfigurationFacade.getInstance().getCategory(propertyParamKey);
		String serverName = ConfigurationFacade.getInstance().getProperty("serverName", "", "general");
		String instanceId = ConfigurationFacade.getInstance().getProperty("instanceId", "", "general");

		// Init SchedulerFactory
		SchedulerFactory batchSchedulerFactory = new StdSchedulerFactory();
		((StdSchedulerFactory) batchSchedulerFactory).initialize(batchProps);

		// Init Scheduler
		this.batchScheduler = batchSchedulerFactory.getScheduler();

		MkkLogger.log(MkkLevel.INFO, "Batch SchedulerFactory initialized. batchDescription: " + batchDescription + ", serverName: " + serverName + ", instanceId: " + instanceId);
	}

	public Scheduler getScheduler() throws Exception {
		if (batchScheduler == null)
			initializeBatch();
		return batchScheduler;
	}

	public void clearScheduler() throws SchedulerException {
		batchScheduler.clear();
	}
	
	public String getGroup() {
		return groupName;
	}

	public void startScheduler() throws SchedulerException {
		batchScheduler.start();
	}

	public void shutDownScheduler() throws SchedulerException {
		batchScheduler.shutdown();
	}

	public void stopScheduler() throws Exception {
		if (null != batchScheduler)
			batchScheduler.shutdown(true);
		
		resetScheduler();
	}

	public void stopScheduler(String userCode, BatchType batchType) throws Exception {
		if (null != batchScheduler) {
			SP message = new SP();
			message.setServiceName(MksServiceEnum.INFO_MESSAGE_CREATE_USER_MESSAGE);
			message.put("MBR_USERCODE", userCode);
			message.put("SENDER", userCode);
			message.put("NOTIF_SCREEN_CODE", "BatchMonitor");
			message.put("MSG_SUBJECT", "Periyodik işlem kapanışı");
			message.put("MSG_PRIORITY", "2");
			message.put("MESSAGE", BatchUtil.getInstanceId(batchType) + " üzerindeki periyodik işlemler kapanıyor...");
			ServiceExecuter.executeInQueue(message, JMSConstants.WEBLOGIC_JMS_SERVICE_QUEUE);
			batchScheduler.shutdown(true);
			
			resetScheduler();
		}
	}
	
	private void resetScheduler() {
		batchScheduler = null;
	}
}