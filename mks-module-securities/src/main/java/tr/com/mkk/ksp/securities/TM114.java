package tr.com.mkk.ksp.securities;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.ksp.common.JdbcUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.OnlineService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.securities.internal.SecuritiesConstants;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Securities)
public class TM114 {

	@OnlineService
	@MksService(serviceName = MksServiceEnum.OI_MKK_CODE_QUERY)
	public SP codeQuery(SP spIn) throws KSPException {
		Connection conn = null;
		ResultSet result = null;
		PreparedStatement pstmt = null;
		SP spOut = new SP();
		try {
			String title = spIn.getAsStringNotFound(SecuritiesConstants.CODE_QUERY_TITLE);
			String taxNo = spIn.getAsStringNotFound(SecuritiesConstants.CODE_QUERY_TAX_NO);
			String shortCode = spIn.getAsStringNotFound(SecuritiesConstants.CODE_QUERY_SHORT_CODE);
			String longCode = spIn.getAsStringNotFound(SecuritiesConstants.CODE_QUERY_LONG_CODE);

			MkkLogger.log(MkkLevel.INFO, "TM114_CODE" + "\n TITLE : " + title + "\n TAX_NO: " + taxNo + "\n SHORT_CODE : " + shortCode + "\n LONG_CODE : " + longCode);

			StringBuilder strBuilder = new StringBuilder();
			strBuilder.append(" SELECT MC.MBR_TITLE TITLE, MC.TAX_NO TAX_NO, MC.CODE3 SHORT_CODE, MC.CODE5 LONG_CODE ");
			strBuilder.append(" FROM VERA.VW_MEMBER_CODE MC WHERE ROWNUM <= 1 ");

			int criteriaNo = 0;
			if (StringUtils.isNotBlank(title)) {
				strBuilder.append(" AND MC.MBR_TITLE = ? ");
				criteriaNo++;
			}
			if (StringUtils.isNotBlank(taxNo)) {
				strBuilder.append(" AND MC.TAX_NO  =  ? ");
				criteriaNo++;
			}
			if (StringUtils.isNotBlank(shortCode)) {
				strBuilder.append(" AND MC.CODE3 = ? ");
				criteriaNo++;
			}
			if (StringUtils.isNotBlank(longCode)) {
				strBuilder.append(" AND MC.CODE5 = ? ");
				criteriaNo++;
			}

			strBuilder.append(" ORDER BY MC.MBR_TITLE ");

			conn = JdbcUtil.getConnection(KSPConstants.VERADS);

			pstmt = conn.prepareStatement(strBuilder.toString());
			int i = 0;
			if (StringUtils.isNotBlank(title))
				pstmt.setString(++i, title);
			if (StringUtils.isNotBlank(taxNo))
				pstmt.setString(++i, taxNo);
			if (StringUtils.isNotBlank(shortCode))
				pstmt.setString(++i, shortCode);
			if (StringUtils.isNotBlank(longCode))
				pstmt.setString(++i, longCode);

			if (criteriaNo == 0)
				pstmt.setMaxRows(Integer.parseInt(CacheUtil.getGeneralParamValue(SecuritiesConstants.CODE_QUERY_MAX_SIZE, "100")));

			result = pstmt.executeQuery();
			i = 0;
			while (result.next()) {
				spOut.put(SecuritiesConstants.CODE_QUERY_CODE_LIST, i, SecuritiesConstants.CODE_QUERY_TITLE, StringUtils.stripToEmpty(result.getString(SecuritiesConstants.CODE_QUERY_TITLE)));
				spOut.put(SecuritiesConstants.CODE_QUERY_CODE_LIST, i, SecuritiesConstants.CODE_QUERY_TAX_NO, StringUtils.stripToEmpty(result.getString(SecuritiesConstants.CODE_QUERY_TAX_NO)));

				if (StringUtils.isNotBlank(shortCode))
					spOut.put(SecuritiesConstants.CODE_QUERY_CODE_LIST, i, SecuritiesConstants.CODE_QUERY_SHORT_CODE,
					        StringUtils.stripToEmpty(result.getString(SecuritiesConstants.CODE_QUERY_SHORT_CODE)));
				else
					spOut.put(SecuritiesConstants.CODE_QUERY_CODE_LIST, i, SecuritiesConstants.CODE_QUERY_SHORT_CODE, "");

				if (StringUtils.isNotBlank(longCode))
					spOut.put(SecuritiesConstants.CODE_QUERY_CODE_LIST, i, SecuritiesConstants.CODE_QUERY_LONG_CODE,
					        StringUtils.stripToEmpty(result.getString(SecuritiesConstants.CODE_QUERY_LONG_CODE)));
				else
					spOut.put(SecuritiesConstants.CODE_QUERY_CODE_LIST, i, SecuritiesConstants.CODE_QUERY_LONG_CODE, "");
				i++;
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			JdbcUtil.closeAll(conn, pstmt, result);
		}
		return spOut;
	}

	@MksService(serviceName = MksServiceEnum.OI_MKK_CODE_QUERY_MKK)
	public SP codeQueryMkk(SP spIn) throws KSPException {
		Connection conn = null;
		ResultSet result = null;
		PreparedStatement pstmt = null;
		SP spOut = new SP();
		try {
			String title = spIn.getAsStringNotFound(SecuritiesConstants.CODE_QUERY_TITLE);
			String taxNo = spIn.getAsStringNotFound(SecuritiesConstants.CODE_QUERY_TAX_NO);
			String shortCode = spIn.getAsStringNotFound(SecuritiesConstants.CODE_QUERY_SHORT_CODE);
			String longCode = spIn.getAsStringNotFound(SecuritiesConstants.CODE_QUERY_LONG_CODE);

			StringBuilder strBuilder = new StringBuilder();
			strBuilder.append(" SELECT MC.MBR_TITLE TITLE, MC.TAX_NO TAX_NO, MC.CODE3 SHORT_CODE, MC.CODE5 LONG_CODE ");
			strBuilder.append(" FROM VERA.VW_MEMBER_CODE MC WHERE 1=1 ");

			int criteriaNo = 0;
			if (StringUtils.isNotBlank(title)) {
				strBuilder.append(" AND MC.MBR_TITLE LIKE ? ");
				criteriaNo++;
			}
			if (StringUtils.isNotBlank(taxNo)) {
				strBuilder.append(" AND MC.TAX_NO LIKE ? ");
				criteriaNo++;
			}
			if (StringUtils.isNotBlank(shortCode)) {
				strBuilder.append(" AND MC.CODE3 LIKE ? ");
				criteriaNo++;
			}
			if (StringUtils.isNotBlank(longCode)) {
				strBuilder.append(" AND MC.CODE5 LIKE ? ");
				criteriaNo++;
			}

			strBuilder.append(" ORDER BY MC.MBR_TITLE ");

			conn = JdbcUtil.getConnection(KSPConstants.VERADS);

			pstmt = conn.prepareStatement(strBuilder.toString());
			int i = 0;
			if (StringUtils.isNotBlank(title))
				pstmt.setString(++i, "%" + title + "%");
			if (StringUtils.isNotBlank(taxNo))
				pstmt.setString(++i, "%" + taxNo + "%");
			if (StringUtils.isNotBlank(shortCode))
				pstmt.setString(++i, "%" + shortCode + "%");
			if (StringUtils.isNotBlank(longCode))
				pstmt.setString(++i, "%" + longCode + "%");

			if (criteriaNo == 0)
				pstmt.setMaxRows(Integer.parseInt(CacheUtil.getGeneralParamValue(SecuritiesConstants.CODE_QUERY_MAX_SIZE, "100")));

			result = pstmt.executeQuery();
			i = 0;
			while (result.next()) {
				spOut.put(SecuritiesConstants.CODE_QUERY_CODE_LIST, i, SecuritiesConstants.CODE_QUERY_TITLE, StringUtils.stripToEmpty(result.getString(SecuritiesConstants.CODE_QUERY_TITLE)));
				spOut.put(SecuritiesConstants.CODE_QUERY_CODE_LIST, i, SecuritiesConstants.CODE_QUERY_TAX_NO, StringUtils.stripToEmpty(result.getString(SecuritiesConstants.CODE_QUERY_TAX_NO)));
				spOut.put(SecuritiesConstants.CODE_QUERY_CODE_LIST, i, SecuritiesConstants.CODE_QUERY_SHORT_CODE,
				        StringUtils.stripToEmpty(result.getString(SecuritiesConstants.CODE_QUERY_SHORT_CODE)));
				spOut.put(SecuritiesConstants.CODE_QUERY_CODE_LIST, i, SecuritiesConstants.CODE_QUERY_LONG_CODE, StringUtils.stripToEmpty(result.getString(SecuritiesConstants.CODE_QUERY_LONG_CODE)));
				i++;
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			JdbcUtil.closeAll(conn, pstmt, result);
		}
		return spOut;
	}

}