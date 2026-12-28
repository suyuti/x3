package tr.com.mkk.ksp.core.model;

import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.securities.orm.SecClasses;

public class SecClassesModel {

	public SecClasses findBySecClassCode(String secClassCode) {
		return CacheHelper.findByField(SecClasses.class, "secClassCode", secClassCode);
	}

}