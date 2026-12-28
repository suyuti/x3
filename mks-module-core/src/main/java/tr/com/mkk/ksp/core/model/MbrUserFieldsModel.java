package tr.com.mkk.ksp.core.model;

import tr.com.mkk.ksp.accesscontrol.orm.MbrUserFields;
import tr.com.mkk.ksp.core.cache.CacheHelper;

public class MbrUserFieldsModel {

	public MbrUserFields findKeyCode(String keyCode) {
		return CacheHelper.findByField(MbrUserFields.class, "keyCode", keyCode);
	}
}