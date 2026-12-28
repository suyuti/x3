package tr.com.mkk.ksp.common.paging;

import java.util.List;

public abstract class AbstractPage implements Page {
	protected List<Object[]> results;
	protected int pageSize;
	protected int page;

	public List<Object[]> getContent() {
		return results;
	}

	public boolean hasNextPage() {
		return results.size() > pageSize;
	}

	public boolean hasPreviousPage() {
		return page > 0;
	}
}
