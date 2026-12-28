package tr.com.mkk.ksp.core.model;

import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.securities.orm.MicEndeks;

public class MicEndeksModel {

	public MicEndeks findByEndeksCode(String endeksCode) {
		return CacheHelper.findByField(MicEndeks.class, "endeksCode", endeksCode);
	}
}