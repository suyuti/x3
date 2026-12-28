package tr.com.mkk.ksp.common.paging;

import java.util.ArrayList;
import java.util.List;

public class ApiPageResult {

	private List<Object[]> resultset=new ArrayList<>();
	private Boolean isLastPage=false;
	private String pageKey="";
	
	public List<Object[]> getResultset() {
		return resultset;
	}
	public void setResultset(List<Object[]> resultset) {
		this.resultset = resultset;
	}
	public Boolean getIsLastPage() {
		return isLastPage;
	}
	public void setIsLastPage(Boolean isLastPage) {
		this.isLastPage = isLastPage;
	}
	public String getPageKey() {
		return pageKey;
	}
	public void setPageKey(String pageKey) {
		this.pageKey = pageKey;
	}

	
}
