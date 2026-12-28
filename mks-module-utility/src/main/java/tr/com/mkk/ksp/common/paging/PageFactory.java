package tr.com.mkk.ksp.common.paging;

import java.util.List;

public abstract class PageFactory {
	public static final String FACTORY_TYPE_HIBERNATE = "Hibernate";
	public static final String FACTORY_TYPE_JDBC = "JDBC";

	public static PageFactory getFactory(String factoryType) {
		if (FACTORY_TYPE_HIBERNATE.equals(factoryType))
			return HibernatePageFactory.getInstance();
		else if (FACTORY_TYPE_JDBC.equals(factoryType))
			return JdbcPageFactory.getInstance();
		else
			throw new RuntimeException("Factory type could not be resolved");
	}

	public abstract Page createPage(Object query, int pageNumber, int pageSize) throws Exception;

	public abstract Page createPage(String query, int destPageNumber, int pageSize, List<?> parameters) throws Exception;

	public abstract Page createPage(String query, int destPageNumber, int pageSize) throws Exception;

}