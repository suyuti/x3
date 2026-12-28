package tr.com.mkk.ksp.common.batch;

import tr.com.mkk.ksp.common.enums.BatchType;

public class BatchTVSInstance extends BatchDefaultInstance {

	private static BatchTVSInstance batchTvsInstance = null;

	private BatchTVSInstance() throws Exception {
		super(BatchType.BATCH_TVS);
	}

	public static synchronized BatchTVSInstance getInstance() throws Exception {
		if (batchTvsInstance == null) {
			batchTvsInstance = new BatchTVSInstance();
		}
		return batchTvsInstance;
	}
}