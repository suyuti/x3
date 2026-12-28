package tr.com.mkk.ksp.common;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import javax.naming.Context;
import javax.naming.InitialContext;
import javax.naming.NamingException;
import javax.sql.DataSource;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * @author vdogan
 *
 *         DB helper class
 */

public class JdbcUtil {

	private static JdbcUtil instance = null;
	private static Context context = null;
	private static final Map<String, DataSource> dataSourceMap = new HashMap<String, DataSource>();

	private JdbcUtil() {
		try {
			setContext(new InitialContext());
		}
		catch (NamingException e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
		}
	}

	public static void setContext(Context context) {
		JdbcUtil.context = context;
	}

	private static JdbcUtil getInstance() {
		if (instance == null)
			instance = new JdbcUtil();
		return instance;
	}

	private DataSource getDataSource(String dataSourceName) throws SQLException {

		DataSource dataSource = null;
		dataSource = dataSourceMap.get(dataSourceName);
		if (dataSource != null)
			return dataSource;
		try {
			dataSource = (DataSource) context.lookup(dataSourceName);
			dataSourceMap.put(dataSourceName, dataSource);
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
			throw new SQLException(e);
		}
		return dataSource;
	}

	public static Connection getConnection(String dataSourceName) throws SQLException {
		return getInstance().getDataSource(dataSourceName).getConnection();
	}

	public static void closeAll(Connection connection, Statement statement, ResultSet resultSet) {
		close(resultSet);
		close(statement);
		close(connection);
	}

	public static void close(ResultSet resultSet) {
		try {
			if (resultSet != null && !resultSet.isClosed()) {
				resultSet.close();
			}
			resultSet = null;
		}
		catch (SQLException sqlexception) {
			MkkLogger.log(MkkLevel.WARN, null, sqlexception);
		}
	}

	public static void close(Statement statement) {
		try {
			if (statement != null && !statement.isClosed()) {
				statement.close();
			}
			statement = null;
		}
		catch (SQLException sqlexception) {
			MkkLogger.log(MkkLevel.WARN, null, sqlexception);
		}
	}

	public static void close(Connection connection) {
		try {
			if (connection != null && !connection.isClosed()) {
				connection.close();
			}
			connection = null;
		}
		catch (SQLException sqlexception) {
			MkkLogger.log(MkkLevel.WARN, null, sqlexception);
		}
	}

	public static PreparedStatement prepareStatement(Connection conn, SP spIn) throws KSPException {
		PreparedStatement pstmt = null;

		String[] parameterArray;
		try {
			parameterArray = getParameters(spIn);

			String sqlStr = spIn.getAsString("SQL_STR");
			pstmt = conn.prepareStatement(sqlStr);
			pstmt = assignStatementValues(pstmt, parameterArray);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return pstmt;
	}

	public static String[] getParameters(SP spIn) throws CSException, KSPException {
		String[] parameterArray = new String[spIn.getSize("PARAMS")];
		for (int i = 0; i < spIn.getSize("PARAMS"); i++)
			parameterArray[i] = spIn.getAsString("PARAMS", i, "-1").toString();

		return parameterArray;
	}

	private static PreparedStatement assignStatementValues(PreparedStatement pstmt, String[] parameters) throws KSPException {
		try {
			for (int i = 0; i < parameters.length; i++) {
				pstmt.setString(i + 1, parameters[i]);
			}
			return pstmt;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}

	public static SP callProcedure(String procedureName, ArrayList<String> parameters, String dataSource) throws KSPException {
		if (StringUtils.isBlank(procedureName))
			throw new KSPException("procedureName parametresi boş geçilemez!");

		Connection connection = null;
		PreparedStatement preStmt = null;
		ResultSet rs = null;
		if (StringUtils.isEmpty(dataSource))
			dataSource = KSPConstants.MKKDS;

		try {
			connection = JdbcUtil.getConnection(dataSource);
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "callProcedure:Baglanti hatasi !! Datasource : " + dataSource, e);
			throw new KSPException("Veritabanı bağlantı hatası");
		}

		try {
			StringBuilder sb = new StringBuilder();
			sb.append("{ call ");
			sb.append(procedureName);
			if (parameters != null && parameters.size() > 0) {
				sb.append("(");
				for (int i = 0; i < parameters.size(); i++)
					sb.append("?,");

				sb.deleteCharAt(sb.length() - 1);
				sb.append(")");
			}
			sb.append(" }");

			preStmt = connection.prepareStatement(sb.toString());
			if (parameters != null && parameters.size() > 0)
				assignStatementValues(preStmt, parameters.toArray(new String[parameters.size()]));

			MkkLogger.log(MkkLevel.WARN, "callProcedure:executeQuery() basladi.");
			rs = preStmt.executeQuery();
			MkkLogger.log(MkkLevel.WARN, "callProcedure:executeQuery() bitti.");

		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "callProcedure:Exception :", e);
			ExceptionHandler.throwException(e);
		}
		finally {
			JdbcUtil.close(rs);
			JdbcUtil.close(preStmt);
			JdbcUtil.close(connection);
		}

		return null;
	}
}