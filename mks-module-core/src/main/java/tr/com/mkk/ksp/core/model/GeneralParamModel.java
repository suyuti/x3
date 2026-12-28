package tr.com.mkk.ksp.core.model;

import tr.com.mkk.ksp.common.orm.GeneralParam;
import tr.com.mkk.ksp.core.cache.CacheHelper;

public class GeneralParamModel {

	public GeneralParam findByKeyCode(String keyCode) {
		return CacheHelper.findByField(GeneralParam.class, "keyCode", keyCode);
	}
}