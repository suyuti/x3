package tr.com.mkk.ksp.common.report;

import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.dao.cache.model.ReportInfo;
import tr.com.mkk.ksp.common.Base64Util;
import tr.com.mkk.ksp.common.JdbcUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.ReportDefinitionModel;
import tr.com.mkk.ksp.common.paging.ApiPageResult;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REPORT_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SQL_STR;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PAGE_COUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PAGE_KEY;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PAGE_VALUE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PAGEABLE;

public interface Reportable {

	SP getSqlStringWithParams(SP spin) throws Exception;

	default ApiPageResult getReportResult(SP spin) throws KSPException {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		List<Object[]> table = new ArrayList<>();
		ApiPageResult result=new ApiPageResult();
		try {

			SP sqlSP = getSqlStringWithParams(spin);
			ReportInfo reportInfo = new ReportDefinitionModel().findByReportName(sqlSP.getAsString(PARAM_KEY_REPORT_NAME));
			String sqlHint = reportInfo.getReportDefinition().getSqlHint();
			String dataSource = StringUtils.isEmpty(reportInfo.getReportDefinition().getDataSource())
							? KSPConstants.RAPORDS : reportInfo.getReportDefinition().getDataSource();
			
			boolean pageable=Boolean.parseBoolean(spin.getAsStringNotFound(PARAM_KEY_PAGEABLE));
			int pageSize = !StringUtils.isEmpty(spin.getAsStringNotFound(PARAM_KEY_PAGE_COUNT))
							? Integer.parseInt(spin.getAsString(PARAM_KEY_PAGE_COUNT))
							: Integer.parseInt(CacheUtil.getGeneralParamByKeyCode("OE_PAGESIZE_MAX_ROW", "100")
											.getKeyValue());

			if (StringUtils.isNotEmpty(sqlHint) && !pageable) {
				String sqlStr = sqlSP.get(PARAM_KEY_SQL_STR).toString();
				sqlStr = sqlStr.replaceFirst("(?i)SELECT", "SELECT " + sqlHint + " ");
				sqlSP.put(PARAM_KEY_SQL_STR, sqlStr);
			}

			if(pageable)
			{
				String sqlString=spin.getAsString(PARAM_KEY_SQL_STR);
				String pageKey=spin.getAsString(PARAM_KEY_PAGE_KEY);
				String pageKeyValue=spin.getAsString(PARAM_KEY_PAGE_VALUE);
								
				sqlString=sqlString.replaceFirst("(?i)SELECT", "SELECT " + pageKey + " , ");
								
				StringBuilder sqlQuery = new StringBuilder();
				sqlQuery.append(" SELECT * FROM ( ");
				sqlQuery.append(" SELECT * FROM ( ");
				sqlQuery.append(sqlString);
				sqlQuery.append(" ) ");
				sqlQuery.append("WHERE ");
				sqlQuery.append(pageKey);
				sqlQuery.append(" > ");
				
				if (StringUtils.isNotBlank(pageKeyValue)) {
					try { 
						Long.parseLong(new String(Base64Util.getBase64Decoder(pageKeyValue), StandardCharsets.UTF_8));
					} catch (Exception e) {
						throw new KSPException(ErrorConstants.OE003_errorCode,"Servis isteğinde gönderilen pageKey değeri geçersizdir.");
					}
					sqlQuery.append(new String(Base64Util.getBase64Decoder(pageKeyValue), StandardCharsets.UTF_8));

				} else
					sqlQuery.append(0);

				sqlQuery.append(" ORDER BY ");
				sqlQuery.append(pageKey);

				sqlQuery.append(" FETCH NEXT ");
				sqlQuery.append(pageSize + 1);
				sqlQuery.append(" ROWS ONLY ");
				sqlQuery.append(" ) ");
				
				sqlSP.put(PARAM_KEY_SQL_STR, sqlQuery.toString());
			}
			conn = JdbcUtil.getConnection(dataSource);
			pstmt = JdbcUtil.prepareStatement(conn, sqlSP);
			rs = pstmt.executeQuery();

			int columnCount = rs.getMetaData().getColumnCount();
			while (rs.next()) {
				Object[] row = new Object[columnCount];
				for (int i = 1; i <= columnCount; i++) {
					row[i - 1] = rs.getObject(i);
				}
				table.add(row);
			}
			
			if(pageable)
			{ 
				result.setIsLastPage(!table.isEmpty() && table.size() <= pageSize );
				
				if (!table.isEmpty()) {

					if (table.size() == pageSize + 1)
						table.remove(table.size() - 1);
					
					result.setPageKey(Base64Util.getBase64Encoder((table.get(table.size() - 1))[0].toString().getBytes()));							
				}
			}
			result.setResultset(table);
			
		} catch (Exception e) {
			ExceptionHandler.throwException(e);
		} finally {
			JdbcUtil.close(rs);
			JdbcUtil.close(pstmt);
			JdbcUtil.close(conn);
		}
		return result;
	}
}
