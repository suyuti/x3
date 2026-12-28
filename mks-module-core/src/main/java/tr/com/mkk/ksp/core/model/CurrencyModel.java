package tr.com.mkk.ksp.core.model;

import tr.com.mkk.ksp.common.orm.Currency;
import tr.com.mkk.ksp.core.cache.CacheHelper;

public class CurrencyModel {

	public Currency findByCurrencyCode(String currencyCode) {
		return CacheHelper.findByField(Currency.class, "currencyCode", currencyCode);
	}
}