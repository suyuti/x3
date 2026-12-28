package tr.com.mkk.ksp.core.model;

import tr.com.mkk.ksp.accesscontrol.orm.MbrUser;
import tr.com.mkk.ksp.core.cache.CacheHelper;

public class MbrUserModel {

	public MbrUser findMbrUserByMbrUsercode(String mbrUsercode) {
		return CacheHelper.findByField(MbrUser.class, "mbrUsercode", mbrUsercode);
	}

	public MbrUser findMbrUserByMernis(Long mernis) {
		return CacheHelper.findByField(MbrUser.class, "mernis", mernis.toString());
	}
}