package tr.com.mkk.ksp.core.model;

import tr.com.mkk.ksp.common.batch.orm.BatchDefs;
import tr.com.mkk.ksp.core.cache.CacheHelper;

public class BatchDefsModel {

	public BatchDefs findByServiceName(String serviceName) {
		return CacheHelper.findByField(BatchDefs.class, "mksService", serviceName);
	}
}