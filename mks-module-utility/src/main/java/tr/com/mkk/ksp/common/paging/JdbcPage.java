package tr.com.mkk.ksp.common.paging;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.sql.rowset.CachedRowSet;
import javax.sql.rowset.RowSetProvider;

import tr.com.mkk.ksp.common.JdbcUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.conf.ConfigurationFacade;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

public class JdbcPage extends AbstractPage {
	private String jdbcQuery;
	private List<?> parametersList;
	private CachedRowSet crs;

	/**
	 * @param query
	 * @param destinationPage
	 * @param pageSize
	 * @param parameters
	 * @throws SQLException
	 */
	public JdbcPage(String query, int destinationPage, int pageSize, List<?> parameters) throws Exception {
		this.jdbcQuery = query;
		this.parametersList = parameters;
		super.pageSize = pageSize;

		this.crs = RowSetProvider.newFactory().createCachedRowSet();
		this.crs.setDataSourceName(KSPConstants.MKKDS);
		this.crs.setPageSize(pageSize);

		goToPage(destinationPage);
	}

	public JdbcPage(String query, int destinationPage, int pageSize) throws Exception {
		jdbcQuery = query;
		super.pageSize = pageSize;

		this.crs = RowSetProvider.newFactory().createCachedRowSet();
		this.crs.setDataSourceName(KSPConstants.MKKDS);
		this.crs.setPageSize(pageSize);

		goToPage(destinationPage);
	}

	public Page getNextPage() throws Exception {
		goToPage(this.page + 1);
		return this;
	}

	public Page getPreviousPage() throws Exception {
		goToPage(this.page - 1);
		return this;
	}

	public int getPageCount() throws KSPException {
		return calculateTotalPage();
	}

	private void goToPage(int pageNum) throws KSPException {
		Connection connection = null;
		ResultSet rs = null;
		PreparedStatement stat = null;
		try {
			connection = JdbcUtil.getConnection(ConfigurationFacade.getInstance().getProperty("mkkDataSourceName", KSPConstants.MKKDS));
			stat = connection.prepareStatement(jdbcQuery, ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
			if (parametersList != null) {
				for (int i = 0; i < parametersList.size(); i++)
					stat.setString(i + 1, (String) parametersList.get(i));
			}

			rs = stat.executeQuery();

			crs.populate(rs, ((pageNum - 1) * pageSize) + 1);

			this.results = getCachedSetContent(crs);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			JdbcUtil.close(rs);
			JdbcUtil.close(stat);
			JdbcUtil.close(connection);
		}
	}

	private List<Object[]> getCachedSetContent(CachedRowSet rowset) throws SQLException {
		List<Object[]> rList = new ArrayList<Object[]>();
		Object[] columnArr;
		try {
			ResultSetMetaData rd = rowset.getMetaData();
			int numberOfColumns = rd.getColumnCount();
			while (this.crs.next()) {
				columnArr = new Object[numberOfColumns];
				for (int i = 0; i < numberOfColumns; i++) {
					columnArr[i] = rowset.getObject(i + 1);
				}
				rList.add(columnArr);
			}
		}
		catch (SQLException s_Exception) {
			throw s_Exception;
		}
		return rList;
	}

	public int calculateTotalPage() throws KSPException {
		Connection connCount = null;
		ResultSet rs = null;
		PreparedStatement stat = null;
		int pageCount = 0;
		try {
			connCount = JdbcUtil.getConnection(ConfigurationFacade.getInstance().getProperty("mkkDataSourceName", KSPConstants.MKKDS));
			String countSql = "select count(*) from ( " + jdbcQuery + " )";
			stat = connCount.prepareStatement(countSql);
			if (parametersList != null && parametersList.size() > 0) {
				for (int i = 0; i < parametersList.size(); i++) {
					stat.setString(i + 1, (String) parametersList.get(i));
				}
			}

			rs = stat.executeQuery();
			rs.next();
			pageCount = (int) Math.ceil((double) rs.getDouble(1) / (double) pageSize);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			JdbcUtil.close(rs);
			JdbcUtil.close(stat);
			JdbcUtil.close(connCount);
		}

		return pageCount;

	}
}