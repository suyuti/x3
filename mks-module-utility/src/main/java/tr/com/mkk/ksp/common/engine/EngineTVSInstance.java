package tr.com.mkk.ksp.common.engine;

import org.quartz.SchedulerException;

import tr.com.mkk.ksp.common.enums.EngineType;

public class EngineTVSInstance extends EngineDefaultInstance {

	private static EngineTVSInstance engineInstance = null;

	private EngineTVSInstance() throws SchedulerException {
		super(EngineType.ENGINE_TVS);
	}

	public static synchronized EngineTVSInstance getInstance() throws SchedulerException {
		if (engineInstance == null) {
			engineInstance = new EngineTVSInstance();
		}
		return engineInstance;
	}
}