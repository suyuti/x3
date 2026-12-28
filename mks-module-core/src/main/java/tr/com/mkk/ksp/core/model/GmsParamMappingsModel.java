package tr.com.mkk.ksp.core.model;

import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.erec.orm.GmsParamMappings;

public class GmsParamMappingsModel {

	public GmsParamMappings findGmsParamMappingByCode(String keyCode) {
		return CacheHelper.findByField(GmsParamMappings.class, "keyCode", keyCode);
	}
}