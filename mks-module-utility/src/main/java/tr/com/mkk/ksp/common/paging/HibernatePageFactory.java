package tr.com.mkk.ksp.common.paging;

import java.util.List;

import org.hibernate.query.Query;

/**
 * Hibernate paging factory creates HibernatePage by given Query, page number
 * and page size attributes. usage (Only Pagefactory can call) :<br>
 * <br>
 * <code>
 * 		Query<?> query = session.createQuery("...");<br>
 * 		HibernatePageFactory.getInstance().createPage(query, pageNumber, pageSize);<br>
 * </code> <br>
 * <b>query</b> : Hibernate Query object <br>
 * <b>pageNumber</b> : wanted page number <br>
 * <b>pageSize</b> : page size <br>
 * 
 * @see HibernatePage
 * @see Query
 */
public class HibernatePageFactory extends PageFactory {
	private static HibernatePageFactory instance = null;

	// private constructor
	protected HibernatePageFactory() {
	}

	protected static HibernatePageFactory getInstance() {
		if (null == instance)
			instance = new HibernatePageFactory();
		return instance;
	}

	/**
	 * generates page by given Hibernate Query
	 * 
	 * @param query Hibernate Query
	 * @param page page number
	 * @param pageSize page size
	 * @return HibernatePage
	 * @throws RuntimeException
	 */
	public Page createPage(Object query, int page, int pageSize) {
		return new HibernatePage((Query) query, page, pageSize);
	}

	/**
	 * generates page by given JDBC query
	 * 
	 * @param query JDBC Query
	 * @param page page number
	 * @param pageSize page size
	 * @param conn already opened connection
	 * @param pageSize page size
	 * @param parameters
	 * @return JDBCPage
	 * @throws Exception
	 */
	public Page createPage(String query, int destPageNumber, int pageSize, List<?> parameters) {
		return null;
	}

	public Page createPage(String query, int destPageNumber, int pageSize) {
		return null;
	}
}
