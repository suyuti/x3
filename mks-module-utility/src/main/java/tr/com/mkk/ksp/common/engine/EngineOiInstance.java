package tr.com.mkk.ksp.common.engine;

import org.quartz.SchedulerException;

import tr.com.mkk.ksp.common.enums.EngineType;

public class EngineOiInstance extends EngineDefaultInstance {

	private static EngineOiInstance engineInstance = null;

	private EngineOiInstance() throws SchedulerException {
		super(EngineType.ENGINE_OI);
	}

	public static synchronized EngineOiInstance getInstance() throws SchedulerException {
		if (engineInstance == null) {
			engineInstance = new EngineOiInstance();
		}
		return engineInstance;
	}
}