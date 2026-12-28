package tr.com.mkk.ksp.common.engine;

import org.quartz.SchedulerException;

import tr.com.mkk.ksp.common.enums.EngineType;

public class EngineInstance extends EngineDefaultInstance {

	private static EngineInstance engineInstance = null;

	private EngineInstance() throws SchedulerException {
		super(EngineType.ENGINE);
	}

	public static synchronized EngineInstance getInstance() throws SchedulerException {
		if (engineInstance == null) {
			engineInstance = new EngineInstance();
		}
		return engineInstance;
	}
}