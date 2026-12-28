package tr.com.mkk.ksp.common.engine;

import org.quartz.SchedulerException;

import tr.com.mkk.ksp.common.enums.EngineType;

public class EngineCriticalInstance extends EngineDefaultInstance {

	private static EngineCriticalInstance engineInstance = null;

	private EngineCriticalInstance() throws SchedulerException {
		super(EngineType.ENGINE_CRITICAL);
	}

	public static synchronized EngineCriticalInstance getInstance() throws SchedulerException {
		if (engineInstance == null) {
			engineInstance = new EngineCriticalInstance();
		}
		return engineInstance;
	}
}