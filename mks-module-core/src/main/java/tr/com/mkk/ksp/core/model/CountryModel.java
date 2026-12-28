package tr.com.mkk.ksp.core.model;

import tr.com.mkk.ksp.account.orm.Country;
import tr.com.mkk.ksp.core.cache.CacheHelper;

public class CountryModel {

	public Country findByCountryCode(String countryCode) {
		return CacheHelper.findByField(Country.class, "countryCode", countryCode);
	}

	public Country findByMernisCountryNo(String mernisCountryNo) {
		return CacheHelper.findByField(Country.class, "mernisCountryNo", mernisCountryNo);
	}

	public Country findByMernisCountryCode(String mernisCountryCode) {
		return CacheHelper.findByField(Country.class, "mernisCountryCode", mernisCountryCode);
	}
}