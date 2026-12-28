package tr.com.mkk.ksp.core.model;

import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.securities.orm.IsinTransactionFactor;

public class IsinTransactionFactorModel {

	public IsinTransactionFactor findIsinTransactionFactorByIsinMicOid(String isinMicOid) {
		return CacheHelper.findByField(IsinTransactionFactor.class, "isinMicOid", isinMicOid);
	}
}