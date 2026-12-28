package tr.com.mkk.ksp.common.paging;

import java.util.List;

/**
 * Gives interface of page
 *
 */
public interface Page {
	/**
	 * @return <code>true</code> if there is next page to show <br>
	 *         <code>false</code> if this is the last page
	 */
	public boolean hasNextPage() throws Exception;

	/**
	 * @return <code>true</code> if there is previous page to show <br>
	 *         <code>false</code> if this is the first page
	 */
	public boolean hasPreviousPage();

	/**
	 * gets the content of the list
	 * 
	 * @return content of the page as <code>List</code>
	 * @see java.util.List
	 */
	public List<Object[]> getContent() throws Exception;

	/**
	 * skips to next page
	 * 
	 * @return Page next page, <br>
	 *         <code>null</code> if there is no next page
	 * @throws Exception
	 */
	public Page getNextPage() throws Exception;

	/**
	 * skips to previous page
	 * 
	 * @return Page previous page, <br>
	 *         <code>null</code> if there is no previous page
	 * @throws Exception
	 */
	public Page getPreviousPage() throws Exception;

	public int getPageCount() throws Exception;

}