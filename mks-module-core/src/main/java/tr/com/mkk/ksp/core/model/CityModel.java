package tr.com.mkk.ksp.core.model;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.ksp.account.orm.City;
import tr.com.mkk.ksp.core.cache.CacheHelper;

public class CityModel {

	public City findByCityCode(String cityCode) {
		if (StringUtils.isEmpty(cityCode))
			return null;

		cityCode = (cityCode.substring(0, 1).equals("0") && cityCode.length() == 2) ? cityCode.substring(1, 2) : cityCode;

		return CacheHelper.findByField(City.class, "cityCode", cityCode);
	}
}
