package tr.com.mkk.ksp.core.model;

import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.securities.orm.SecAdditionalDef;

public class SecAdditionalDefModel {

	public SecAdditionalDef findByAddDefCode(String addDefCode) {
		return CacheHelper.findByField(SecAdditionalDef.class, "addDefCode", addDefCode);
	}
}
