package tr.com.mkk.ksp.commonprocess.internal;

import static tr.com.mkk.ksp.common.intface.KSPConstants.CP_PARAM_KEY_SEARCH_FILTER_INPUT_PARAM;
import static tr.com.mkk.ksp.common.intface.KSPConstants.CP_PARAM_KEY_SEARCH_FILTER_INPUT_PARAM_VALUE;
import static tr.com.mkk.ksp.common.intface.KSPConstants.CP_PARAM_KEY_SEARCH_FILTER_LIST;
import static tr.com.mkk.ksp.common.intface.KSPConstants.CP_PARAM_KEY_SEARCH_FILTER_USE_LIKE;
import static tr.com.mkk.ksp.common.intface.KSPConstants.CP_PARAM_KEY_SEARCH_OUTPUT_PARAM;
import static tr.com.mkk.ksp.common.intface.KSPConstants.CP_PARAM_KEY_SEARCH_PARAM_DATA_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPConstants.CP_PARAM_KEY_SEARCH_PARAM_SORT_DIR;
import static tr.com.mkk.ksp.common.intface.KSPConstants.CP_PARAM_KEY_SEARCH_SELECT_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FROM_INQUERY;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PROCESS_DEF_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_STATE_DEF_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_STEP_DEF_OID;
import static tr.com.mkk.ksp.commonprocess.internal.CommonProcessConstants.CP_DETAIL_TABLE;
import static tr.com.mkk.ksp.commonprocess.internal.CommonProcessConstants.DETAIL_SEARCH_PARAM_KEY_END_DATE;
import static tr.com.mkk.ksp.commonprocess.internal.CommonProcessConstants.DETAIL_SEARCH_PARAM_KEY_MAX_ROW_COUNT;
import static tr.com.mkk.ksp.commonprocess.internal.CommonProcessConstants.DETAIL_SEARCH_PARAM_KEY_MBR_ID;
import static tr.com.mkk.ksp.commonprocess.internal.CommonProcessConstants.DETAIL_SEARCH_PARAM_KEY_MESSAGE_ID;
import static tr.com.mkk.ksp.commonprocess.internal.CommonProcessConstants.DETAIL_SEARCH_PARAM_KEY_PROCESS_DEF_OID;
import static tr.com.mkk.ksp.commonprocess.internal.CommonProcessConstants.DETAIL_SEARCH_PARAM_KEY_REQUEST_TYPE;
import static tr.com.mkk.ksp.commonprocess.internal.CommonProcessConstants.DETAIL_SEARCH_PARAM_KEY_SEARCH_SP;
import static tr.com.mkk.ksp.commonprocess.internal.CommonProcessConstants.DETAIL_SEARCH_PARAM_KEY_SENDER_REFERENCE;
import static tr.com.mkk.ksp.commonprocess.internal.CommonProcessConstants.DETAIL_SEARCH_PARAM_KEY_START_DATE;
import static tr.com.mkk.ksp.commonprocess.internal.CommonProcessConstants.DETAIL_SEARCH_PARAM_KEY_STATUS;
import static tr.com.mkk.ksp.commonprocess.internal.CommonProcessConstants.DETAIL_SEARCH_PARAM_KEY_TEXT_SEARCH;
import static tr.com.mkk.ksp.commonprocess.internal.CommonProcessConstants.XML_CONTENT_TABLE;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.query.NativeQuery;
import org.hibernate.query.Query;
import org.hibernate.transform.AliasToEntityMapResultTransformer;

import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.JdbcUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.MemberModel;
import tr.com.mkk.ksp.member.orm.Member;

@Component(name = MksComponent.CommonProcess)
public class CommonApprovementListUtil {

	private CommonApprovementListUtil() {
	}
	
	@SuppressWarnings({ "unchecked", "deprecation" })
	@MksService(serviceName = MksServiceEnum.COMMON_APPROVEMENT_LIST_ENTRY_DETAILS)
	public static SP listEntryDetails(SP spIn) throws CSException {
		SP spOut = new SP();

		try {
			boolean fromInquery 	= spIn.existsAndNotBlank(PARAM_KEY_FROM_INQUERY);
			String stepDefOid 		= spIn.getAsString(PARAM_KEY_STEP_DEF_OID);
			String mbrID 			= spIn.getAsString(DETAIL_SEARCH_PARAM_KEY_MBR_ID);
			String requestType		= spIn.getAsString(DETAIL_SEARCH_PARAM_KEY_REQUEST_TYPE);
			String messageID 		= spIn.getAsString(DETAIL_SEARCH_PARAM_KEY_MESSAGE_ID);
			String senderReference 	= spIn.getAsString(DETAIL_SEARCH_PARAM_KEY_SENDER_REFERENCE);
			String startDate 		= spIn.getAsString(DETAIL_SEARCH_PARAM_KEY_START_DATE);
			String endDate 		 	= spIn.getAsString(DETAIL_SEARCH_PARAM_KEY_END_DATE);
			String status 			= spIn.getAsString(DETAIL_SEARCH_PARAM_KEY_STATUS);
			String textSearch 		= spIn.getAsStringNotFound(DETAIL_SEARCH_PARAM_KEY_TEXT_SEARCH);
			String processDefOid 	= spIn.getAsStringNotFound(DETAIL_SEARCH_PARAM_KEY_PROCESS_DEF_OID);
			Integer maxRowCount  	= spIn.get(DETAIL_SEARCH_PARAM_KEY_MAX_ROW_COUNT).toInteger();
			SP searchSP 			= spIn.get(DETAIL_SEARCH_PARAM_KEY_SEARCH_SP).toSP();

			String mbrIdOid = null;
			if (StringUtils.isNotBlank(mbrID)) {
				Member tempMember = new MemberModel().findByMbrId(mbrID);
				if (tempMember != null)
					mbrIdOid = tempMember.getObjid();
			}

			String xmlContentQuery = getXMLContentSelectPart(searchSP);

			StringBuilder queryBuilder = new StringBuilder();
			if (fromInquery)
				queryBuilder.append("SELECT T.OBJID, T.ORDER_NO, T.IS_ERROR_OCCURED, T.IS_UPDATED, T.OP_STAT, TO_CHAR(T.RECEIVED_DATE, 'ddMMyyyyHH24MI') RECEIVED_DATE, M.MESSAGE_ID, U.MBR_USERCODE, MEM.MBR_ID, PD.PROCESS_DESC, ST.STATE_DESCRIPTION");
			else
				queryBuilder.append("SELECT T.OBJID ");

			if (StringUtils.isNotBlank(xmlContentQuery))
				queryBuilder.append(",").append(XML_CONTENT_TABLE).append(".*");

			queryBuilder.append("  FROM CP_PROCESS_ENTRIES T ");

			if (fromInquery || StringUtils.isNotBlank(messageID) || StringUtils.isNotBlank(senderReference))
				queryBuilder.append(", MESSAGES M ");

			if (fromInquery)
				queryBuilder.append(", MBR_USERS U, MEMBERS MEM, CP_STEP_DEFINITIONS SD, CP_PROCESS_DEFINITIONS PD, CP_STATE_DEFINITIONS ST ");

			if (StringUtils.isNotBlank(xmlContentQuery))
				queryBuilder.append(xmlContentQuery);

			// General Filtering
			queryBuilder.append(" WHERE T.RECORD_STATUS = 'A'");
			if (StringUtils.isNotBlank(stepDefOid))
				queryBuilder.append("   AND T.STEP_DEF_OID = ?");

			if (StringUtils.isNotBlank(status))
				queryBuilder.append("   AND T.OP_STAT = ?");

			if (fromInquery || StringUtils.isNotBlank(messageID) || StringUtils.isNotBlank(senderReference)) {
				queryBuilder.append(" AND M.OBJID = T.MSG_ID_OID");
				queryBuilder.append(" AND M.RECORD_STATUS = 'A'");
			}

			if (fromInquery) {
				queryBuilder.append(" AND M.SDR_USERCODE_OID = U.OBJID");
				queryBuilder.append(" AND U.RECORD_STATUS = 'A'");

				queryBuilder.append(" AND T.MBR_ID_OID = MEM.OBJID");
				queryBuilder.append(" AND MEM.RECORD_STATUS = 'A'");

				queryBuilder.append(" AND T.STEP_DEF_OID = SD.OBJID");
				queryBuilder.append(" AND SD.RECORD_STATUS = 'A'");

				queryBuilder.append(" AND SD.PROCESS_DEF_OID = PD.OBJID");
				queryBuilder.append(" AND PD.RECORD_STATUS = 'A'");

				queryBuilder.append(" AND SD.STATE_DEF_OID = ST.OBJID");
				queryBuilder.append(" AND ST.RECORD_STATUS = 'A'");
			}

			if (StringUtils.isNotBlank(mbrIdOid))
				queryBuilder.append(" AND T.MBR_ID_OID = ?");

			if (StringUtils.isNotBlank(requestType))
				queryBuilder.append(" AND T.REQUEST_TYPE = ?");

			if (StringUtils.isNotBlank(startDate))
				queryBuilder.append(" AND TRUNC(T.RECEIVED_DATE) >= ?");

			if (StringUtils.isNotBlank(endDate))
				queryBuilder.append(" AND TRUNC(T.RECEIVED_DATE) <= ?");

			if (StringUtils.isNotBlank(messageID))
				queryBuilder.append(" AND M.MESSAGE_ID = ?");

			if (StringUtils.isNotBlank(senderReference))
				queryBuilder.append(" AND M.SENDER_REF = ?");

			if (StringUtils.isNotBlank(processDefOid))
				queryBuilder.append(" AND SD.PROCESS_DEF_OID = ?");

			if (StringUtils.isNotBlank(textSearch))
				queryBuilder.append(" AND UPPER(T.XML_CONTENT.getClobVal()) LIKE ?");

			// Custom Filtering
			if (StringUtils.isNotBlank(xmlContentQuery))
				queryBuilder.append(getXMLContentCriteriaPart(searchSP));

			// Ordering if exists
			if (fromInquery)
				queryBuilder.append(" order by T.RECEIVED_DATE ");
			else
				queryBuilder.append(getOrderByPart(searchSP));

			NativeQuery<Map<String, Object>> query = HibernateUtil.getSession().createSQLQuery(queryBuilder.toString());

			int initialPosition = 1;

			if (StringUtils.isNotBlank(stepDefOid))
				query.setParameter(initialPosition++, stepDefOid);

			if (StringUtils.isNotBlank(status))
				query.setParameter(initialPosition++, status);

			if (StringUtils.isNotBlank(mbrIdOid))
				query.setParameter(initialPosition++, mbrIdOid);

			if (StringUtils.isNotBlank(requestType))
				query.setParameter(initialPosition++, requestType);

			if (StringUtils.isNotBlank(startDate))
				query.setParameter(initialPosition++, new MKKDateTime(startDate).getTime());

			if (StringUtils.isNotBlank(endDate))
				query.setParameter(initialPosition++, new MKKDateTime(endDate).getTime());

			if (StringUtils.isNotBlank(messageID))
				query.setParameter(initialPosition++, messageID);

			if (StringUtils.isNotBlank(senderReference))
				query.setParameter(initialPosition++, senderReference);

			if (StringUtils.isNotBlank(processDefOid))
				query.setParameter(initialPosition++, processDefOid);

			if (StringUtils.isNotBlank(textSearch))
				query.setParameter(initialPosition++, "%" + StringUtils.upperCase(textSearch) + "%");

			if (StringUtils.isNotBlank(xmlContentQuery))
				setXMLContentParams(query, searchSP, initialPosition);

			query.setResultTransformer(AliasToEntityMapResultTransformer.INSTANCE);
			query.setMaxResults(maxRowCount);

			List<Map<String, Object>> list = query.list();

			int rowNum = 0;
			for (Map<String, Object> rowMap : list) {
				for (Entry<String, Object> valueMap : rowMap.entrySet())
					spOut.put(CP_DETAIL_TABLE, rowNum, valueMap.getKey(), valueMap.getValue() == null ? "" : String.valueOf(valueMap.getValue()));

				rowNum++;
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwCSException(e);
		}

		return spOut;
	}

	private static String getXMLContentSelectPart(SP searchSP) throws KSPException {
		String selectPart = "";
		try {
			if (searchSP != null && searchSP.getSize(CP_PARAM_KEY_SEARCH_SELECT_LIST) > 0) {
				StringBuilder sb = new StringBuilder();
				sb.append(", XMLTABLE ('/SP'");
				sb.append("			PASSING T.UPDATED_XML_CONTENT");
				sb.append("			COLUMNS ");

				String paramKey;
				String paramDataType;
				for (int i = 0; i < searchSP.getSize(CP_PARAM_KEY_SEARCH_SELECT_LIST); i++) {
					paramKey = searchSP.getAsString(CP_PARAM_KEY_SEARCH_SELECT_LIST, i, CP_PARAM_KEY_SEARCH_OUTPUT_PARAM);
					if (searchSP.existsAndNotBlank(CP_PARAM_KEY_SEARCH_SELECT_LIST, i, CP_PARAM_KEY_SEARCH_PARAM_DATA_TYPE))
						paramDataType = searchSP.getAsString(CP_PARAM_KEY_SEARCH_SELECT_LIST, i, CP_PARAM_KEY_SEARCH_PARAM_DATA_TYPE);
					else
						paramDataType = null;

					// SUB_SECTOR_CODE VARCHAR2 (100) PATH 'SUB_SECTOR_CODE',
					sb.append(paramKey);
					sb.append(" ");
					if (StringUtils.isNotBlank(paramDataType))
						sb.append(paramDataType);
					else
						sb.append("VARCHAR2 (255)");

					sb.append(" PATH '");
					sb.append(paramKey);
					sb.append("',");
				}

				selectPart = sb.toString();
				selectPart = StringUtils.removeEnd(selectPart, ",");
				selectPart += " ) " + XML_CONTENT_TABLE;
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return selectPart;
	}

	private static String getXMLContentCriteriaPart(SP searchSP) throws KSPException {
		String criteriaPart = "";
		
		try {
			if (searchSP != null && searchSP.getSize(CP_PARAM_KEY_SEARCH_FILTER_LIST) > 0) {
				String inputParamKey;
				String inputParamValue;
				boolean isUseLike = false;
				StringBuilder criteriaBuilder = new StringBuilder();
				
				for (int i = 0; i < searchSP.getSize(CP_PARAM_KEY_SEARCH_FILTER_LIST); i++) {
					inputParamKey   = searchSP.getAsString(CP_PARAM_KEY_SEARCH_FILTER_LIST, i, CP_PARAM_KEY_SEARCH_FILTER_INPUT_PARAM);
					inputParamValue = searchSP.getAsString(CP_PARAM_KEY_SEARCH_FILTER_LIST, i, CP_PARAM_KEY_SEARCH_FILTER_INPUT_PARAM_VALUE);
					isUseLike       = searchSP.get(CP_PARAM_KEY_SEARCH_FILTER_LIST, i, CP_PARAM_KEY_SEARCH_FILTER_USE_LIKE).toBoolean();

					if (StringUtils.isNotBlank(inputParamValue)) {
						criteriaBuilder.append(" AND ");
						criteriaBuilder.append(inputParamKey);
						if (isUseLike)
							criteriaBuilder.append(" like ?");
						else
							criteriaBuilder.append(" = ?");
					}
				}

				criteriaPart = criteriaBuilder.toString();
				criteriaPart = StringUtils.removeEnd(criteriaPart, ",");
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return criteriaPart;
	}

	private static void setXMLContentParams(Query<?> query, SP searchSP, int initialPosition) throws KSPException {
		try {
			if (searchSP != null && searchSP.getSize(CP_PARAM_KEY_SEARCH_FILTER_LIST) > 0) {
				String inputParamValue;
				boolean isUseLike = false;
				for (int i = 0; i < searchSP.getSize(CP_PARAM_KEY_SEARCH_FILTER_LIST); i++) {
					inputParamValue = searchSP.getAsString(CP_PARAM_KEY_SEARCH_FILTER_LIST, i, CP_PARAM_KEY_SEARCH_FILTER_INPUT_PARAM_VALUE);
					isUseLike       = searchSP.get(CP_PARAM_KEY_SEARCH_FILTER_LIST, i, CP_PARAM_KEY_SEARCH_FILTER_USE_LIKE).toBoolean();

					if (StringUtils.isNotBlank(inputParamValue)) {
						if (isUseLike)
							query.setParameter(initialPosition++, "%" + inputParamValue + "%");
						else
							query.setParameter(initialPosition++, inputParamValue);
					}
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	private static String getOrderByPart(SP searchSP) throws KSPException {
		String orderByPart = "";
		try {
			if (searchSP != null && searchSP.getSize(CP_PARAM_KEY_SEARCH_SELECT_LIST) > 0 && searchSP.existsAndNotBlank(CP_PARAM_KEY_SEARCH_SELECT_LIST, 0, CP_PARAM_KEY_SEARCH_PARAM_SORT_DIR)) {

				StringBuilder orderByBuilder = new StringBuilder();
				orderByBuilder.append(" order by ");

				int sortDir;
				boolean orderingExists = false;
				
				for (int i = 0; i < searchSP.getSize(CP_PARAM_KEY_SEARCH_SELECT_LIST); i++) {
					sortDir = searchSP.get(CP_PARAM_KEY_SEARCH_SELECT_LIST, i, CP_PARAM_KEY_SEARCH_PARAM_SORT_DIR).toInteger();
					if (sortDir > 0) {
						orderingExists = true;
						orderByBuilder.append(searchSP.getAsString(CP_PARAM_KEY_SEARCH_SELECT_LIST, i, CP_PARAM_KEY_SEARCH_OUTPUT_PARAM));
						if (sortDir == 1)
							orderByBuilder.append(" asc,");
						else if (sortDir == 2)
							orderByBuilder.append(" desc,");
					}
				}

				if (orderingExists)
					orderByPart = StringUtils.removeEnd(orderByBuilder.toString(), ",");
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return orderByPart;
	}

	public static String prepareApprovementScreenSQL(String type, SP spin) throws KSPException {
		try {
			StringBuilder sqlBodyBuilder = new StringBuilder("");
			sqlBodyBuilder.append(" select distinct s.objid AS step_def_oid, ");
			sqlBodyBuilder.append("		   s.process_def_oid, ");
			sqlBodyBuilder.append("		   (p.process_name || ' ' || p.process_desc) process_name, ");
			sqlBodyBuilder.append("		   s.state_def_oid, ");
			sqlBodyBuilder.append("		   (t.state_name || ' ' || t.state_description) state_name, ");
			sqlBodyBuilder.append("		   a.auth_for_mbr_id_oid, ");
			sqlBodyBuilder.append("		   mf.objid as msg_function_oid ");
			sqlBodyBuilder.append("   from cp_step_definitions s, msg_functions mf, msg_types mt, mbr_user_auth a, mbr_users mu, cp_process_definitions p, cp_state_definitions t ");
			sqlBodyBuilder.append("  where s.record_status  	= 'A' ");
			sqlBodyBuilder.append("    and a.record_status  	= 'A' ");
			sqlBodyBuilder.append("    and mu.record_status 	= 'A' ");
			sqlBodyBuilder.append("    and t.record_status  	= 'A' ");
			sqlBodyBuilder.append("    and p.record_status  	= 'A' ");
			sqlBodyBuilder.append("    and mf.record_status 	= 'A' ");
			sqlBodyBuilder.append("    and t.objid 				= s.state_def_oid ");
			sqlBodyBuilder.append("    and p.objid 				= s.process_def_oid ");
			sqlBodyBuilder.append("    and s.list_msg_function 	= mf.msg_function ");
			sqlBodyBuilder.append("    and s.list_msg_type 		= mt.msg_type ");
			sqlBodyBuilder.append("    and mf.msg_type_oid 		= mt.objid ");
			sqlBodyBuilder.append("    and a.mbr_usercode_oid 	= mu.objid ");

			if (type.equals("PROCESS_COMBO")) {
				StringBuilder processComboSql = new StringBuilder();

				processComboSql.append("select distinct process_def_oid as oid, process_name as name ");
				processComboSql.append("  from (  ");
				processComboSql.append(sqlBodyBuilder);

				if (spin.existsAndNotBlank(PARAM_KEY_SENDER))
					processComboSql.append(" and mu.mbr_usercode  = ?");

				if (spin.existsAndNotBlank(PARAM_KEY_SENDER_MEMBER))
					processComboSql.append(" and a.auth_for_mbr_id_oid  = ?");

				if (spin.existsAndNotBlank(PARAM_KEY_PROCESS_DEF_OID))
					processComboSql.append(" and p.objid   = ?");

				if (spin.existsAndNotBlank(PARAM_KEY_STATE_DEF_OID))
					processComboSql.append(" and t.objid   = ?");

				processComboSql.append(") order by name asc ");

				return processComboSql.toString();
			}

			if (type.equals("STATE_COMBO")) {
				StringBuilder stateComboSql = new StringBuilder("");

				stateComboSql.append("select distinct state_def_oid as oid, state_name as name");
				stateComboSql.append("  from ( ");
				stateComboSql.append(sqlBodyBuilder);

				if (spin.existsAndNotBlank(PARAM_KEY_SENDER))
					stateComboSql.append(" and mu.mbr_usercode = ?");

				if (spin.existsAndNotBlank(PARAM_KEY_SENDER_MEMBER))
					stateComboSql.append(" and a.auth_for_mbr_id_oid = ?");

				if (spin.existsAndNotBlank(PARAM_KEY_PROCESS_DEF_OID))
					stateComboSql.append(" and p.objid  = ?");

				if (spin.existsAndNotBlank(PARAM_KEY_STATE_DEF_OID))
					stateComboSql.append(" and t.objid  = ?");

				stateComboSql.append(") order by name asc ");

				return stateComboSql.toString();
			}

			if (type.equals("LIST_CRITERIAS")) {
				StringBuilder listSql = new StringBuilder("");

				listSql.append("select step_def_oid, ");
				listSql.append("	   listagg (auth_for_mbr_id_oid, ',') ");
				listSql.append("	   within group (order by auth_for_mbr_id_oid) auth_for_mbr_id_oid ");
				listSql.append("  from ( ");

				listSql.append(sqlBodyBuilder);
				if (spin.existsAndNotBlank(PARAM_KEY_SENDER))
					listSql.append(" and mu.mbr_usercode = ?");

				if (spin.existsAndNotBlank(PARAM_KEY_SENDER_MEMBER))
					listSql.append(" and a.auth_for_mbr_id_oid = ?");

				if (spin.existsAndNotBlank(PARAM_KEY_PROCESS_DEF_OID))
					listSql.append(" and p.objid  = ?");

				if (spin.existsAndNotBlank(PARAM_KEY_STATE_DEF_OID))
					listSql.append(" and t.objid  = ?");

				listSql.append(") group by step_def_oid, process_def_oid, process_name, state_def_oid, state_name, msg_function_oid ");

				return listSql.toString();
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return "";
	}

	public static SP getResultFromSQL(String type, SP paramSP) throws KSPException {
		ResultSet result     = null;
		Connection conn      = null;
		PreparedStatement ps = null;
		SP outSP = null;
		try {
			conn = JdbcUtil.getConnection(KSPConstants.MKKDS);

			String sql = prepareApprovementScreenSQL(type, paramSP);
			ps = conn.prepareStatement(sql);
			ps = setParamsForStatement(paramSP, ps);

			result = ps.executeQuery();

			outSP = new SP();
			int index = 0;
			while (result.next()) {
				for (int i = 0; i < result.getMetaData().getColumnCount(); i++)
					outSP.put(PARAM_KEY_LIST, index, result.getMetaData().getColumnName(i + 1), result.getString(result.getMetaData().getColumnName(i + 1)));

				index++;
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			JdbcUtil.closeAll(conn, ps, result);
		}

		return outSP;
	}

	public static PreparedStatement setParamsForStatement(SP paramSP, PreparedStatement ps) throws KSPException {
		int i = 1;
		try {
			if (paramSP.existsAndNotBlank(PARAM_KEY_SENDER))
				ps.setString(i++, paramSP.getAsString(PARAM_KEY_SENDER));

			if (paramSP.existsAndNotBlank(PARAM_KEY_SENDER_MEMBER))
				ps.setString(i++, new MemberModel().findByMbrId(paramSP.getAsString(PARAM_KEY_SENDER_MEMBER)).getObjid());

			if (paramSP.existsAndNotBlank(PARAM_KEY_PROCESS_DEF_OID))
				ps.setString(i++, paramSP.getAsString(PARAM_KEY_PROCESS_DEF_OID));

			if (paramSP.existsAndNotBlank(PARAM_KEY_STATE_DEF_OID))
				ps.setString(i, paramSP.getAsString(PARAM_KEY_STATE_DEF_OID));
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return ps;
	}
	
}