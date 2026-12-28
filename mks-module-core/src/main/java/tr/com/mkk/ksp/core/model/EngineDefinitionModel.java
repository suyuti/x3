package tr.com.mkk.ksp.core.model;

import tr.com.mkk.ksp.common.engine.orm.EngineDefinition;
import tr.com.mkk.ksp.core.cache.CacheHelper;

public class EngineDefinitionModel {

	public EngineDefinition findByServiceName(String serviceName) {
		return CacheHelper.findByField(EngineDefinition.class, "mksService", serviceName);
	}
}