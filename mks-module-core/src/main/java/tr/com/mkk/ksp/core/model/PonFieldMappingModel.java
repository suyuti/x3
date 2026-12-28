package tr.com.mkk.ksp.core.model;

import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.pon.orm.PonFieldMapping;

public class PonFieldMappingModel {

	public PonFieldMapping findByKey(String key) {
		return CacheHelper.findByField(PonFieldMapping.class, "key", key);
	}
}