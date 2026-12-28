package tr.com.mkk.ksp.common.batch;

import tr.com.mkk.ksp.common.enums.BatchType;

public class BatchInstance extends BatchDefaultInstance{

	private static BatchInstance batchInstance = null;

	private BatchInstance() throws Exception {
		super(BatchType.BATCH);
	}

	public static synchronized BatchInstance getInstance() throws Exception {
		if (batchInstance == null) {
			batchInstance = new BatchInstance();
		}
		return batchInstance;
	}
}