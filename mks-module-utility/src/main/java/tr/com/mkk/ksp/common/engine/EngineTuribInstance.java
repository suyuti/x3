package tr.com.mkk.ksp.common.engine;

import org.quartz.SchedulerException;

import tr.com.mkk.ksp.common.enums.EngineType;

public class EngineTuribInstance extends EngineDefaultInstance {

	private static EngineTuribInstance engineInstance = null;

	private EngineTuribInstance() throws SchedulerException {
		super(EngineType.ENGINE_TURIB);
	}

	public static synchronized EngineTuribInstance getInstance() throws SchedulerException {
		if (engineInstance == null)
			engineInstance = new EngineTuribInstance();

		return engineInstance;
	}
}