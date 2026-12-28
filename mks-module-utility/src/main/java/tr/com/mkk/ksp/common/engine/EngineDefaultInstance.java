package tr.com.mkk.ksp.common.engine;

import java.util.Properties;

import org.quartz.Scheduler;
import org.quartz.SchedulerException;
import org.quartz.SchedulerFactory;
import org.quartz.impl.StdSchedulerFactory;

import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.enums.EngineType;
import tr.com.mkk.ksp.core.conf.ConfigurationFacade;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

public class EngineDefaultInstance {

	private Scheduler engineScheduler;
	private String groupName;
	private String propertyParamKey;
	private String engineDescription;

	public EngineDefaultInstance(EngineType engineType) throws SchedulerException {
		this(engineType.getGroupName(), engineType.getPropertyParamKey(), engineType.getEngineDesc());
	}
	
	public EngineDefaultInstance(String groupName, String propertyParamKey, String engineInstanceName) throws SchedulerException {
		super();
		this.groupName = groupName;
		this.propertyParamKey = propertyParamKey;
		this.engineDescription = engineInstanceName;

		initializeEngine();
	}

	private void initializeEngine() throws SchedulerException {
		// Set properties
		Properties engineProps = ConfigurationFacade.getInstance().getCategory(propertyParamKey);
		String serverName = ConfigurationFacade.getInstance().getProperty("serverName", "", "general");
		String instanceId = ConfigurationFacade.getInstance().getProperty("instanceId", "", "general");

		// Init SchedulerFactory
		SchedulerFactory engineSchedulerFactory = new StdSchedulerFactory();
		((StdSchedulerFactory) engineSchedulerFactory).initialize(engineProps);

		// Init Scheduler
		this.engineScheduler = engineSchedulerFactory.getScheduler();

		MkkLogger.log(MkkLevel.INFO, "Engine SchedulerFactory initialized. engineDescription: " + engineDescription +  ", serverName: " + serverName + ", instanceId: " + instanceId);
	}

	public String getGroup() {
		return groupName;
	}
	
	public Scheduler getEngineScheduler() throws SchedulerException {
		if(engineScheduler == null)
			initializeEngine();
			
		return engineScheduler;
	}

	public void clearScheduler() throws SchedulerException {
		engineScheduler.clear();
	}
	
	public void startScheduler() throws SchedulerException {
		engineScheduler.start();
	}

	public void shutDownScheduler() throws SchedulerException {
		engineScheduler.shutdown();
	}

	public void stopScheduler(String userCode, String instanceId) throws KSPException, SchedulerException {
		if(engineScheduler == null)
			return;
		
		SP message = new SP();
		message.setServiceName(MksServiceEnum.INFO_MESSAGE_CREATE_USER_MESSAGE);
		message.put("MBR_USERCODE", userCode);
		message.put("SENDER", userCode);
		message.put("NOTIF_SCREEN_CODE", "EngineCronControl");
		message.put("MSG_SUBJECT", engineDescription + " için Motor kapanışı");
		message.put("MSG_PRIORITY", "2");
		message.put("MESSAGE", instanceId + " üzerindeki " + engineDescription + "  motorlar kapanıyor...");
		ServiceExecuter.executeInQueue(message, JMSConstants.WEBLOGIC_JMS_SERVICE_QUEUE);

		engineScheduler.shutdown(true);
		
		resetScheduler();
	}

	public void stopScheduler() throws SchedulerException {
		if (null != engineScheduler)
			engineScheduler.shutdown(true);
		
		resetScheduler();
	}
	
	private void resetScheduler() {
		engineScheduler = null;
	}
}