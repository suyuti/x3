package tr.com.mkk.ksp.core.model;

import tr.com.mkk.ksp.account.orm.County;
import tr.com.mkk.ksp.core.cache.CacheHelper;

public class CountyModel {

	public County findCountyByCode(String countyCode) {
		return CacheHelper.findByField(County.class, "countyCode", countyCode);
	}
}
