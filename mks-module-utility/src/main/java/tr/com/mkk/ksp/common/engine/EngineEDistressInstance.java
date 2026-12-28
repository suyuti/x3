package tr.com.mkk.ksp.common.engine;

import org.quartz.SchedulerException;

import tr.com.mkk.ksp.common.enums.EngineType;

public class EngineEDistressInstance extends EngineDefaultInstance {

	private static EngineEDistressInstance engineInstance = null;

	private EngineEDistressInstance() throws SchedulerException {
		super(EngineType.ENGINE_EDISTRESS);
	}

	public static synchronized EngineEDistressInstance getInstance() throws SchedulerException {
		if (engineInstance == null)
			engineInstance = new EngineEDistressInstance();

		return engineInstance;
	}
}