package tr.com.mkk.ksp.core.model;

import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.securities.orm.Xmarket;

public class XmarketModel {

	public Xmarket findByXmarketCode(String xmarketCode) {
		return CacheHelper.findByField(Xmarket.class, "xmarketCode", xmarketCode);
	}
}
