package tr.com.mkk.ksp.common.paging;

import java.util.List;

import org.hibernate.HibernateException;

public class JdbcPageFactory extends PageFactory {
	private static JdbcPageFactory instance;

	protected JdbcPageFactory() {
	}

	protected static PageFactory getInstance() {
		if (null == instance)
			instance = new JdbcPageFactory();
		return instance;
	}

	/**
	 * generates page by given Hibernate Query
	 * 
	 * @param query Hibernate Query
	 * @param page page number
	 * @param pageSize page size
	 * @return HibernatePage
	 * @throws HibernateException
	 */
	public Page createPage(Object query, int pageNumber, int pageSize) throws Exception {
		return null;
	}

	/**
	 * generates page by given JDBC query
	 * 
	 * @param query JDBC Query
	 * @param page page number
	 * @param pageSize page size
	 * @return JDBCPage
	 * @throws Exception
	 */
	public Page createPage(String query, int destPageNumber, int pageSize, List<?> parameters) throws Exception {
		return new JdbcPage(query, destPageNumber, pageSize, parameters);
	}

	public Page createPage(String query, int destPageNumber, int pageSize) throws Exception {
		return new JdbcPage(query, destPageNumber, pageSize);
	}
}
