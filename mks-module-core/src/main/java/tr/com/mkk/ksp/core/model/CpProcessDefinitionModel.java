package tr.com.mkk.ksp.core.model;

import tr.com.mkk.ksp.common.process.orm.CpProcessDefinition;
import tr.com.mkk.ksp.core.cache.CacheHelper;

public class CpProcessDefinitionModel {

	public CpProcessDefinition findByProcessName(String processName) {
		return CacheHelper.findByField(CpProcessDefinition.class, "processName", processName);
	}
}