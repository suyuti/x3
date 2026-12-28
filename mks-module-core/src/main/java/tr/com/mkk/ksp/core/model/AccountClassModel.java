package tr.com.mkk.ksp.core.model;

import tr.com.mkk.ksp.account.orm.AccountClass;
import tr.com.mkk.ksp.core.cache.CacheHelper;

public class AccountClassModel {

	public AccountClass findAccountClassByCode(String accClass) {
		return CacheHelper.findByField(AccountClass.class, "accClass", accClass);
	}
}
