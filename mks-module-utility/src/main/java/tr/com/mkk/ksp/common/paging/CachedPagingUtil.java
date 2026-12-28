package tr.com.mkk.ksp.common.paging;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSBagValue;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.ksp.common.JdbcUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.conf.ConfigurationFacade;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

public class CachedPagingUtil {

	private static final String POST_FIX_LIST = "LIST";
	private static final String POST_FIX_RECORD_COUNT = "RECORD_COUNT";
	private static final String POST_FIX_COLUMN_COUNT = "COLUMN_COUNT";
	private static final String POST_FIX_PAGE_SIZE = "PAGE_SIZE";
	private static final String POST_FIX_CACHED = "CACHED";
	private static final String CACHE_KEY_DELIMITER = "_";

	// For hibernate queries
	public static List<Object[]> getPageContent(String cacheKey, Query<Object[]> query, int pageSize, int pageNumber, String opType) throws KSPException {
		// Page Size
		CSSession.getSession().setSessionParameter(getPageSizeCacheKey(cacheKey), String.valueOf(pageSize));

		if (PagingNavigator.SEARCH.toString().equals(opType) || !isRecordCountExist(cacheKey)) {
			clearCacheContent(cacheKey);
			search(cacheKey, query, pageSize);
		}

		if (isSearchResultCachedKey(cacheKey))
			return getContentFromCache(cacheKey, pageNumber);
		else {
			Page page;
			try {
				page = PageFactory.getFactory(PageFactory.FACTORY_TYPE_HIBERNATE).createPage(query, pageNumber, pageSize);
				return page.getContent();
			}
			catch (Exception e) {
				ExceptionHandler.throwException(e);
			}
		}

		return null;
	}

	// For jdbc queries
	public static List<Object[]> getPageContent(String cacheKey, String jdbcQuery, int pageSize, int pageNumber, String opType) throws KSPException {
		return getPageContent(cacheKey, jdbcQuery, null, pageSize, pageNumber, opType);
	}

	// For jdbc queries
	public static List<Object[]> getPageContent(String cacheKey, String jdbcQuery, List<String> parameterList, int pageSize, int pageNum, String opType) throws KSPException {
		// Page Size
		CSSession.getSession().setSessionParameter(getPageSizeCacheKey(cacheKey), String.valueOf(pageSize));

		if (PagingNavigator.SEARCH.toString().equals(opType) || !isRecordCountExist(cacheKey)) {
			clearCacheContent(cacheKey);
			search(cacheKey, jdbcQuery, parameterList, pageSize);
		}

		if (isSearchResultCachedKey(cacheKey))
			return getContentFromCache(cacheKey, pageNum);
		else {
			Page page;
			try {
				page = PageFactory.getFactory(PageFactory.FACTORY_TYPE_JDBC).createPage(jdbcQuery, pageNum, pageSize, parameterList);
				return page.getContent();
			}
			catch (Exception e) {
				ExceptionHandler.throwException(e);
			}
		}

		return null;
	}

	public static void search(String cacheKey, Query<Object[]> query, int pageSize) throws KSPException {
		// Page Size
		CSSession.getSession().setSessionParameter(getPageSizeCacheKey(cacheKey), String.valueOf(pageSize));

		putContentToSession(cacheKey, query);
	}

	public static void search(String cacheKey, String jdbcQuery, List<String> parameterList, int pageSize) throws KSPException {
		// Page Size
		CSSession.getSession().setSessionParameter(getPageSizeCacheKey(cacheKey), String.valueOf(pageSize));

		putContentToSession(cacheKey, jdbcQuery, parameterList);
	}

	public static List<Object[]> getContentFromCache(String cacheKey, int pageNum) throws KSPException {
		List<Object[]> result = new ArrayList<>();
		try {
			String listCacheKey = getListCacheKey(cacheKey);
			int columnCount = getColumnCount(cacheKey);
			int recordCount = getRecordCount(cacheKey);
			int pageSize = getPageSize(cacheKey);
			int rowIndex = ((pageNum - 1) * pageSize);
			if (pageSize>0 && rowIndex + pageSize > recordCount)
				pageSize = recordCount % pageSize;

			Object[] row;
			for (int i = 0; i < pageSize; i++) {
				row = new String[columnCount];
				for (int columnIndex = 0; columnIndex < columnCount; columnIndex++) {
					row[columnIndex] = CSSession.getSession().getSessionParameter(listCacheKey, rowIndex, columnIndex).toString();
				}

				result.add(row);
				rowIndex++;
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return result;
	}

	public static int getPageCount(String cacheKey) throws KSPException {
		int recordCount = getRecordCount(cacheKey);
		int pageSize = getPageSize(cacheKey);

		return pageSize>0 ? (int) Math.ceil((double) recordCount / (double) pageSize) : recordCount;
	}

	/**
	 * MKK_COMMON_REMOVE_SEARCH_RESULT_FROM_CACHE
	 * 
	 * @param inbag (param1:CACHE_KEY)
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_COMMON_REMOVE_SEARCH_RESULT_FROM_CACHE)
 public static CSBag removeSearchResultFromCache(CSBag inBag) throws CSException {
		String cacheKey = inBag.get("CACHE_KEY").toString();
		try {
			clearCacheContent(cacheKey);
		}
		catch (KSPException e) {
			ExceptionHandler.throwCSException(e);
		}
		return null;
	}

	private static void clearCacheContent(String cacheKey) throws KSPException {
		CSSession.getSession().removeSessionParameter(getListCacheKey(cacheKey));
		CSSession.getSession().removeSessionParameter(getRecordCountCacheKey(cacheKey));
		CSSession.getSession().removeSessionParameter(getColumnCountCacheKey(cacheKey));
		CSSession.getSession().removeSessionParameter(getPageSizeCacheKey(cacheKey));
		CSSession.getSession().removeSessionParameter(getSearchResultIsCachedKey(cacheKey));
	}

	// For hibernate queries
	private static void putContentToSession(String cacheKey, Query<Object[]> query) throws KSPException {
		if (query == null)
			return;

		try {
			@SuppressWarnings("unchecked")
			List<Object[]> resultList = query.list();
			int recordCount = resultList.size();

			// Page Count
			CSSession.getSession().setSessionParameter(getRecordCountCacheKey(cacheKey), String.valueOf(recordCount));

			if (resultList.size() > 0) {

				int numberOfColumns = resultList.get(0).length;

				// Column Count
				CSSession.getSession().setSessionParameter(getColumnCountCacheKey(cacheKey), String.valueOf(numberOfColumns));

				int cacheRecordLimit = getCacheRecordLimit();
				if (recordCount > cacheRecordLimit) {
					MkkLogger.log(MkkLevel.WARN, "[ " + cacheKey + " ] belirlenen limitleri astigi icin cachelenememistir ! cacheRecordLimit: " + cacheRecordLimit + ", recordCount: " + recordCount);
				}
				else {
					int rowIndex = 0;
					String listCacheKey = getListCacheKey(cacheKey);
					for (Object[] row : resultList) {
						for (int columnIndex = 0; columnIndex < row.length; columnIndex++) {
							CSSession.getSession().setSessionParameter(listCacheKey, rowIndex, columnIndex, String.valueOf(row[columnIndex]));
						}
						rowIndex++;
					}

					// Search Result Cached
					CSSession.getSession().setSessionParameter(getSearchResultIsCachedKey(cacheKey), "true");
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	// For jdbc queries
	private static void putContentToSession(String cacheKey, String jdbcQuery, List<String> parameterList) throws KSPException {
		if (StringUtils.isEmpty(jdbcQuery))
			return;

		Connection connection = null;
		ResultSet rs = null;
		PreparedStatement stat = null;
		int recordCount = 0;
		try {
			connection = JdbcUtil.getConnection(ConfigurationFacade.getInstance().getProperty("mkkDataSourceName", KSPConstants.MKKDS));
			stat = connection.prepareStatement(jdbcQuery, ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
			if (parameterList != null && parameterList.size() > 0) {
				for (int i = 0; i < parameterList.size(); i++)
					stat.setString(i + 1, (String) parameterList.get(i));
			}

			rs = stat.executeQuery();

			// Page Count
			if (rs.last())
				recordCount = rs.getRow();

			CSSession.getSession().setSessionParameter(getRecordCountCacheKey(cacheKey), String.valueOf(recordCount));

			int cacheRecordLimit = getCacheRecordLimit();
			if (recordCount > cacheRecordLimit) {
				MkkLogger.log(MkkLevel.WARN, "[ " + cacheKey + " ] belirlenen limitleri astigi icin cachelenememistir ! cacheRecordLimit: " + cacheRecordLimit + ", recordCount: " + recordCount);
			}
			else {
				ResultSetMetaData rd = rs.getMetaData();
				int numberOfColumns = rd.getColumnCount();
				String listCacheKey = getListCacheKey(cacheKey);
				int rowIndex = 0;
				// Navigate to first row
				rs.beforeFirst();
				while (rs.next()) {
					for (int columnIndex = 0; columnIndex < numberOfColumns; columnIndex++) {
						CSSession.getSession().setSessionParameter(listCacheKey, rowIndex, columnIndex, rs.getString(columnIndex + 1));
					}
					rowIndex++;
				}

				// Column Count
				CSSession.getSession().setSessionParameter(getColumnCountCacheKey(cacheKey), String.valueOf(numberOfColumns));

				// Search Result Cached
				CSSession.getSession().setSessionParameter(getSearchResultIsCachedKey(cacheKey), "true");

			}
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

	private static int getColumnCount(String cacheKey) throws KSPException {
		try {
			CSBagValue columnCountStr = CSSession.getSession().getSessionParameter(getColumnCountCacheKey(cacheKey));
			if (columnCountStr != null)
				return columnCountStr.toInteger();
		}
		catch (CSException e) {
			ExceptionHandler.throwException(e);
		}

		return 0;
	}

	private static int getRecordCount(String cacheKey) throws KSPException {
		try {
			CSBagValue recordCountStr = CSSession.getSession().getSessionParameter(getRecordCountCacheKey(cacheKey));
			if (recordCountStr != null)
				return recordCountStr.toInteger();
		}
		catch (CSException e) {
			ExceptionHandler.throwException(e);
		}

		return 0;
	}

	private static int getPageSize(String cacheKey) throws KSPException {
		try {
			CSBagValue pageSizeStr = CSSession.getSession().getSessionParameter(getPageSizeCacheKey(cacheKey));
			if (pageSizeStr != null)
				return pageSizeStr.toInteger();
		}
		catch (CSException e) {
			ExceptionHandler.throwException(e);
		}

		return 0;
	}

	private static boolean isSearchResultCachedKey(String cacheKey) throws KSPException {
		return CSSession.getSession().existsSessionParameter(getSearchResultIsCachedKey(cacheKey));
	}

	private static boolean isRecordCountExist(String cacheKey) throws KSPException {
		return CSSession.getSession().existsSessionParameter(getRecordCountCacheKey(cacheKey));
	}

	private static String getListCacheKey(String cacheKey) throws KSPException {
		return getParameterKey(cacheKey, POST_FIX_LIST);
	}

	private static String getRecordCountCacheKey(String cacheKey) throws KSPException {
		return getParameterKey(cacheKey, POST_FIX_RECORD_COUNT);
	}

	private static String getPageSizeCacheKey(String cacheKey) throws KSPException {
		return getParameterKey(cacheKey, POST_FIX_PAGE_SIZE);
	}

	private static String getColumnCountCacheKey(String cacheKey) throws KSPException {
		return getParameterKey(cacheKey, POST_FIX_COLUMN_COUNT);
	}

	private static String getSearchResultIsCachedKey(String cacheKey) throws KSPException {
		return getParameterKey(cacheKey, POST_FIX_CACHED);
	}

	private static String getParameterKey(String cacheKey, String postFix) throws KSPException {
		return cacheKey.concat(CACHE_KEY_DELIMITER).concat(postFix);
	}

	private static int getCacheRecordLimit() throws KSPException {
		// return
		// Integer.valueOf(CacheUtil.getGeneralParamByKeyCode("CACHE_RECORD_LIMIT",
		// String.valueOf(DEFAULT_CACHE_RECORD_LIMIT)).getKeyValue());
		return 100;
	}

}