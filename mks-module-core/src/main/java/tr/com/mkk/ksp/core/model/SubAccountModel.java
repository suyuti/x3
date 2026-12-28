package tr.com.mkk.ksp.core.model;

import tr.com.mkk.ksp.common.orm.SubAccount;
import tr.com.mkk.ksp.core.cache.CacheHelper;

public class SubAccountModel {

	public SubAccount findBySubAccCode(String subAccCode) {
		return CacheHelper.findByField(SubAccount.class, "subAccCode", subAccCode);
	}

	public SubAccount findBySubAccDesc(String subAccDesc) {
		return CacheHelper.findByField(SubAccount.class, "subAccDesc", subAccDesc);
	}
}
