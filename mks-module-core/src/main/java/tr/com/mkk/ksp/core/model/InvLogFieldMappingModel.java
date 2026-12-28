package tr.com.mkk.ksp.core.model;

import tr.com.mkk.ksp.account.orm.InvLogFieldMapping;
import tr.com.mkk.ksp.core.cache.CacheHelper;

public class InvLogFieldMappingModel {

	public InvLogFieldMapping findByKeyCode(String keyCode) {
		return CacheHelper.findByField(InvLogFieldMapping.class, "keyCode", keyCode);
	}
}