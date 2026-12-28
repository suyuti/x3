package tr.com.mkk.ksp.core.model;

import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.securities.orm.IsinParamMapping;

public class IsinParamMappingModel {

	public IsinParamMapping findIsinParamMappingByCode(String keyCode) {
		return CacheHelper.findByField(IsinParamMapping.class, "keyCode", keyCode);
	}
}
