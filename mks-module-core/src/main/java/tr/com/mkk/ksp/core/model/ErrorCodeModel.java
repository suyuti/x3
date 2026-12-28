package tr.com.mkk.ksp.core.model;

import tr.com.mkk.ksp.common.orm.ErrorCode;
import tr.com.mkk.ksp.core.cache.CacheHelper;

public class ErrorCodeModel {

	public ErrorCode findByErrorCode(String errorCode) {
		return findByErrorCodeByStatic(errorCode);
	}
	
	public static ErrorCode findByErrorCodeByStatic(String errorCode) {
		return CacheHelper.findByField(ErrorCode.class, "errorCode", errorCode);
	}
}
