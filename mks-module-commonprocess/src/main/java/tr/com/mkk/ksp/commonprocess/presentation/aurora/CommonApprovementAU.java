package tr.com.mkk.ksp.commonprocess.presentation.aurora;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_IS_DATA_UPDATABLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AUTH_FOR_MBR_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BATCH_PROCESS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CSBAG;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DATE1;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DATE2;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_END_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EXECUTE_SERVICE_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FROM_MAIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_GRID_VALUES;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IS_NEW_TRANSACTION;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_FUNCTION_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_SEQ_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_TYPE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_NOTE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OP_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PROCESS_DEF_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PROCESS_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REQUEST_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_REFERENCE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_START_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_STATE_DEF_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_STEP_DEF_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_PAGE_CONFIG_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_STEP_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_TOTAL_COUNT;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_AUTH_MBR_OIDS;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MBR_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_STAT_GR;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_STEP_OIDS;

import java.beans.PropertyDescriptor;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Date;
import java.util.Hashtable;
import java.util.List;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentMap;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSBagValue;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.dao.cache.annotation.MksCacheable;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.accesscontrol.orm.MsgFunction;
import tr.com.mkk.ksp.common.JdbcUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.process.orm.CpListParamMapping;
import tr.com.mkk.ksp.common.process.orm.CpProcessDefinition;
import tr.com.mkk.ksp.common.process.orm.CpStepActionDefinition;
import tr.com.mkk.ksp.common.process.orm.CpStepDefinition;
import tr.com.mkk.ksp.common.process.orm.DynamicComponent;
import tr.com.mkk.ksp.common.process.orm.DynamicPageConfig;
import tr.com.mkk.ksp.common.process.orm.DynamicTableColumn;
import tr.com.mkk.ksp.commonprocess.internal.CommonApprovementListUtil;
import tr.com.mkk.ksp.commonprocess.internal.CommonApprovementUtil;
import tr.com.mkk.ksp.commonprocess.internal.CommonProcessConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.MemberModel;
import tr.com.mkk.ksp.core.util.SPUtil;
import tr.com.mkk.ksp.member.orm.Member;

public class CommonApprovementAU extends AuroraScreenUI implements KSPConstants{
	
	private static final String WARNING_MSG_CHOOSE_ANY_RECORD = "İşleme devam edebilmek için lütfen kayıt seçiniz.";

	@AuroraService(serviceName = AuroraServiceEnum.MKK_COMMON_APPROVEMENT_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_COMMON_APPROVEMENT_LIST)
	public static CSBag list(CSBag inbag) throws CSException, KSPException {
		CSBag outbag = null;
		try {
			outbag = getProcessEntries(SPUtil.copyCSBagToSP(inbag));

			// Pagination parameters
			setPaginationParams(outbag, CommonProcessConstants.CP_PAGE_SIZE, CommonProcessConstants.CP_MAX_ROW_COUNT, CommonProcessConstants.CP_SELECT_ALL_ALLOWED);
		}
		catch (Exception e) {
			handleException(e);
		}

		return outbag;
	}

	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_COMMON_APPROVEMENT_GET_PROCESS_DEFINITIONS)
	public static CSBag getProcessDefs(CSBag inBag) throws CSException {
		try {
			List<CpProcessDefinition> list = HibernateUtil.getSession().createQuery("select cpd from CpProcessDefinition cpd order by cpd.processName asc,  cpd.processDesc asc").list();

			for (int i = 0; i < list.size(); i++) {
				CpProcessDefinition cpd = list.get(i);
				inBag.put(PARAM_KEY_LIST, i, 0, cpd.getObjid());
				inBag.put(PARAM_KEY_LIST, i, 1, cpd.getProcessName() + " - " + cpd.getProcessDesc());
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return inBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_COMMON_APPROVEMENT_GET_STATE_DEFINITIONS)
	public static CSBag getStateDefs(CSBag inBag) throws CSException {
		CSBag outBag = null;
		try {
			SP paramSP = SPUtil.copyCSBagToSP(inBag);
			SP resultSP = CommonApprovementListUtil.getResultFromSQL(inBag.get(PARAM_KEY_PROCESS_TYPE).toString(), paramSP);
			outBag = new CSBag();

			for (int i = 0; i < resultSP.getSize(PARAM_KEY_LIST); i++) {
				outBag.put(PARAM_KEY_LIST, i, 0, resultSP.get(PARAM_KEY_LIST, i, PARAM_KEY_OID).toString());
				outBag.put(PARAM_KEY_LIST, i, 1, resultSP.get(PARAM_KEY_LIST, i, PARAM_KEY_NAME).toString());
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	@SuppressWarnings("unchecked")
	public static CSBag getProcessEntries(SP spin) throws CSException {
		CSBag outBag = new CSBag();
		PreparedStatement ps = null;
		ResultSet result = null;

		try {
			SP resultSP = CommonApprovementListUtil.getResultFromSQL(spin.get(PARAM_KEY_PROCESS_TYPE).toString(), spin);

			List<String> stepOids = new ArrayList<>();
			List<String> authMbrOids = new ArrayList<>();

			for (int i = 0; i < resultSP.getSize(PARAM_KEY_LIST); i++) {
				stepOids.add(resultSP.getAsString(PARAM_KEY_LIST, i, PARAM_KEY_STEP_DEF_OID));
				authMbrOids.add(resultSP.getAsString(PARAM_KEY_LIST, i, PARAM_KEY_AUTH_FOR_MBR_ID_OID));
			}

			if (!stepOids.isEmpty() && !authMbrOids.isEmpty()) {
				StringBuilder sb = new StringBuilder("");

				sb.append("select e.step_def_oid,"); 
				sb.append("       s.step_description, ");
				sb.append("       s.is_data_updatable, ");
				sb.append("       s.process_def_oid, ");
				sb.append("       s.state_def_oid, ");
				sb.append("       e.request_type, ");
				sb.append("       e.mbr_id_oid, ");
				sb.append("       s.page_config_oid, ");
				sb.append("       count (*) as total_count ");
				sb.append("  from cp_process_entries e, ");
				sb.append("       cp_state_definitions d, ");
				sb.append("       messages msg, ");
				sb.append("       msg_types mt, ");
				sb.append("       cp_step_definitions s ");
				sb.append(" where d.objid = s.state_def_oid");
				sb.append("   and msg.objid = e.msg_id_oid ");
				sb.append("   and mt.objid = msg.msg_type_oid ");
				sb.append("   and s.objid = e.step_def_oid");
				sb.append("   and e.record_status = 'A'");
				sb.append("   and msg.record_status = 'A'");
				sb.append("   and e.op_stat = :opStatGR ");
				sb.append("   and s.objid in (:stepOids) ");
				sb.append("   and e.mbr_id_oid in (:authMbrOids) ");

				if (spin.existsAndNotBlank(PARAM_KEY_STATE_DEF_OID))
					sb.append("and d.objid = :STATE_DEF_OID ");

				if (spin.existsAndNotBlank(PARAM_KEY_MESSAGE_TYPE))
					sb.append("and mt.msg_type = :MESSAGE_TYPE ");

				if (spin.existsAndNotBlank(PARAM_KEY_PROCESS_DEF_OID))
					sb.append("and s.process_def_oid = :PROCESS_DEF_OID ");

				if (spin.existsAndNotBlank(PARAM_KEY_DATE1))
					sb.append("and msg.RECEIVED_DATE >= to_date(:DATE1,'YYYYMMDD')");

				if (spin.existsAndNotBlank(PARAM_KEY_DATE2))
					sb.append("and msg.RECEIVED_DATE <= to_date(:DATE2,'YYYYMMDD') ");

				if (spin.existsAndNotBlank(PARAM_KEY_MBR_ID))
					sb.append("and e.mbr_id_oid = :mbrIdOid ");

				sb.append("group by e.step_def_oid, s.step_description, s.is_data_updatable, s.process_def_oid, s.state_def_oid, e.request_type, e.mbr_id_oid, s.page_config_oid having count (*) > 0  ");

				Query<Object[]> query = HibernateUtil.getSession().createSQLQuery(sb.toString());

				query.setParameter(QUERY_PARAM_OP_STAT_GR, OP_STAT_GIRIS);
				query.setParameterList(QUERY_PARAM_STEP_OIDS, stepOids);
				query.setParameterList(QUERY_PARAM_AUTH_MBR_OIDS, authMbrOids);

				if (spin.existsAndNotBlank(PARAM_KEY_STATE_DEF_OID))
					query.setParameter(PARAM_KEY_STATE_DEF_OID, spin.getAsString(PARAM_KEY_STATE_DEF_OID));

				if (spin.existsAndNotBlank(PARAM_KEY_MESSAGE_TYPE))
					query.setParameter(PARAM_KEY_MESSAGE_TYPE, spin.getAsString(PARAM_KEY_MESSAGE_TYPE));

				if (spin.existsAndNotBlank(PARAM_KEY_PROCESS_DEF_OID))
					query.setParameter(PARAM_KEY_PROCESS_DEF_OID, spin.getAsString(PARAM_KEY_PROCESS_DEF_OID));

				if (spin.existsAndNotBlank(PARAM_KEY_DATE1))
					query.setParameter(PARAM_KEY_DATE1, spin.getAsString(PARAM_KEY_DATE1));

				if (spin.existsAndNotBlank(PARAM_KEY_DATE2))
					query.setParameter(PARAM_KEY_DATE2, spin.getAsString(PARAM_KEY_DATE2));

				if (spin.existsAndNotBlank(PARAM_KEY_MBR_ID)) {
					Member mbr = new MemberModel().findByMbrId(spin.getAsString(PARAM_KEY_MBR_ID));
					if (mbr == null)
						ExceptionHandler.throwCSException("Lütfen geçerli bir üye giriniz.");

					query.setParameter(QUERY_PARAM_MBR_ID_OID, new MemberModel().findByMbrId(spin.getAsString(PARAM_KEY_MBR_ID)).getObjid());
				}

				List<Object[]> resultList = query.list();

				for (int i = 0; i < resultList.size(); i++) {
					Object[] row = resultList.get(i);

					outBag.put(CommonProcessConstants.CP_TABLE, i, PARAM_KEY_STEP_DEF_OID	, String.valueOf(row[0])); // e.step_def_oid
					outBag.put(CommonProcessConstants.CP_TABLE, i, PARAM_STEP_DESC			, String.valueOf(row[1])); // s.step_description
					outBag.put(CommonProcessConstants.CP_TABLE, i, PARAM_IS_DATA_UPDATABLE	, String.valueOf(row[2])); // s.is_data_updatable
					outBag.put(CommonProcessConstants.CP_TABLE, i, PARAM_KEY_PROCESS_DEF_OID, String.valueOf(row[3])); // e.process_def_oid
					outBag.put(CommonProcessConstants.CP_TABLE, i, PARAM_KEY_STATE_DEF_OID	, String.valueOf(row[4])); // e.state_def_oid
					outBag.put(CommonProcessConstants.CP_TABLE, i, PARAM_KEY_REQUEST_TYPE	, String.valueOf(row[5])); // e.request_type
					outBag.put(CommonProcessConstants.CP_TABLE, i, PARAM_KEY_MBR_ID			, CacheHelper.getCacheByOid(String.valueOf(row[6]), Member.class).getMbrId()); // e.mbr_id_oid
					outBag.put(CommonProcessConstants.CP_TABLE, i, PARAM_PAGE_CONFIG_OID	, String.valueOf(row[7])); // e.page_config_oid
					outBag.put(CommonProcessConstants.CP_TABLE, i, PARAM_TOTAL_COUNT		, String.valueOf(row[8])); // count (*) as total_count
				}
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		finally {
			JdbcUtil.closeAll(null, ps, result);
		}

		return outBag;
	}

	public static void insertDefaults(PropertyDescriptor[] propertyDescriptors, Object object, SP spin)
	        throws IllegalAccessException, InvocationTargetException, KSPException {
		for (PropertyDescriptor p : propertyDescriptors) {
			if (p.getWriteMethod() != null && (StringUtils.equalsIgnoreCase(p.getName(), "msgIdOid"))) {
				p.getWriteMethod().invoke(object, spin.getAsString(PARAM_KEY_MESSAGE_OID));
			}

			else if (p.getWriteMethod() != null && (StringUtils.equalsIgnoreCase(p.getName(), "msgSeqNo"))) {
				p.getWriteMethod().invoke(object, getValueWithFieldType(p.getPropertyType().getName(), (spin.existsKey(PARAM_KEY_MSG_SEQ_NO) ? spin.getAsString(PARAM_KEY_MSG_SEQ_NO) : "1")));
			}
		}
	}

	public static boolean hasChanged(Object o1, Object o2) {
		boolean result = false;
		if (o1 != null && o2 != null) {
			if (o1 instanceof Date && o2 instanceof Date) {
				if ((((Date) o1).compareTo(((Date) o2)) != 0))
					result = true;
			}
			else {
				if (!o1.toString().equals(o2.toString()))
					result = true;
			}
		}
		else if (o1 != null)
			result = true;
		else if (o2 != null)
			result = true;
		else
			result = false;

		return result;
	}

	public static Object getValueWithFieldType(String fieldType, String input) throws KSPException {
		Object output;
		if (fieldType.equals(Date.class.getName())) {
			output = new MKKDateTime(input).getTime();
		}
		else if (fieldType.equals(BigDecimal.class.getName())) {
			output = new BigDecimal(input);
		}
		else
			output = input;

		return output;
	}

	public static SP checkValidity(SP spin, ConcurrentMap<String, String> dataMap, DynamicPageConfig pageConfig) throws KSPException {
		try {
			if (pageConfig.getValidateServiceName() != null) {
				SP validitySP = dataMap != null ? new SP(spin).putAll(dataMap) : new SP(spin);
				validitySP.removeAll(CommonProcessConstants.CP_TABLE);
				validitySP.setServiceName(MksServiceEnum.valueOf(pageConfig.getValidateServiceName()));
				ServiceExecuter.execute(validitySP);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}

	protected static void refreshCache(Class<?> clazz) throws Exception {
		MksCacheable cacheableObject = clazz.getAnnotation(MksCacheable.class);
		if (cacheableObject != null)
			CacheUtil.refreshCache(clazz);
	}

	// Services
	/**
	 * Service Name : MKK_COMMON_GET_MESSAGE_PURPOSES_WITH_OBJID
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 * @throws KSPException
	 */
	public static CSBag getMsgFunctions(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		try {
			if (inBag.existsBagKey(PARAM_KEY_MSG_TYPE_OID)) {
				List<MsgFunction> msgFunctionList = CacheHelper.getCacheAllListByCacheName(MsgFunction.class);
				if (msgFunctionList != null && !msgFunctionList.isEmpty()) {
					MsgFunction msgFunction;
					for (int i = 0; i < msgFunctionList.size(); i++) {
						msgFunction = msgFunctionList.get(i);
						if (msgFunction.getMsgType().getObjid().equals(inBag.get(PARAM_KEY_MSG_TYPE_OID).toString())) {
							outBag.put(PARAM_KEY_MSG_FUNCTION_LIST, i, 0, msgFunction.getObjid());
							outBag.put(PARAM_KEY_MSG_FUNCTION_LIST, i, 1, msgFunction.getFunctionDesc());
						}
					}
				}
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_COMMON_APPROVEMENT_LIST_ENTRY_DETAILS)
	public static CSBag listEntryDetails(CSBag inBag) throws CSException {

		try {
			String stepDefOid = inBag.get(PARAM_KEY_STEP_DEF_OID).toString();
			CpStepDefinition stepDefinition = HibernateUtil.getSession().get(CpStepDefinition.class, stepDefOid);
			if (stepDefinition == null)
				return new CSBag();

			SP searchSP = null;
			if (!inBag.existsBagKey(PARAM_KEY_BATCH_PROCESS)) {
				if (stepDefinition.getPageConfig() == null)
					ExceptionHandler.throwCSException("Listeleme yapabilmek için tanımlı sayfa bulunmamaktadır.\nLütfen sistem yöneticinize başvurunuz.");

				searchSP = generateSearchSP(stepDefinition, getDynamicPanelValues(PARAM_KEY_GRID_VALUES, inBag));
			}

			String maxRowCount = CacheUtil.getGeneralParamValue(CommonProcessConstants.CP_DETAIL_MAX_ROW_COUNT, "1000");

			SP listServiceSP = new SP();
			listServiceSP.put(CommonProcessConstants.DETAIL_SEARCH_PARAM_KEY_STEP_DEF_OID     , stepDefOid);
			listServiceSP.put(CommonProcessConstants.DETAIL_SEARCH_PARAM_KEY_REQUEST_TYPE	  , inBag.get(PARAM_KEY_REQUEST_TYPE).toString());
			listServiceSP.put(CommonProcessConstants.DETAIL_SEARCH_PARAM_KEY_MBR_ID			  , inBag.existsBagKey(PARAM_KEY_SENDER_MEMBER) 	? inBag.get(PARAM_KEY_SENDER_MEMBER).toString()    : "");
			listServiceSP.put(CommonProcessConstants.DETAIL_SEARCH_PARAM_KEY_START_DATE		  , inBag.existsBagKey(PARAM_KEY_START_DATE) 		? inBag.get(PARAM_KEY_START_DATE).toString() 	   : "");
			listServiceSP.put(CommonProcessConstants.DETAIL_SEARCH_PARAM_KEY_END_DATE		  , inBag.existsBagKey(PARAM_KEY_END_DATE) 			? inBag.get(PARAM_KEY_END_DATE).toString() 		   : "");
			listServiceSP.put(CommonProcessConstants.DETAIL_SEARCH_PARAM_KEY_MESSAGE_ID		  , inBag.existsBagKey(PARAM_KEY_MESSAGE_ID) 		? inBag.get(PARAM_KEY_MESSAGE_ID).toString()	   : "");
			listServiceSP.put(CommonProcessConstants.DETAIL_SEARCH_PARAM_KEY_SENDER_REFERENCE , inBag.existsBagKey(PARAM_KEY_SENDER_REFERENCE) 	? inBag.get(PARAM_KEY_SENDER_REFERENCE).toString() : "");
			listServiceSP.put(CommonProcessConstants.DETAIL_SEARCH_PARAM_KEY_MAX_ROW_COUNT	  , maxRowCount);
			listServiceSP.put(CommonProcessConstants.DETAIL_SEARCH_PARAM_KEY_STATUS			  , OP_STAT_GIRIS);
			listServiceSP.put(CommonProcessConstants.DETAIL_SEARCH_PARAM_KEY_SEARCH_SP		  , searchSP == null ? new SP() : searchSP);

			if (StringUtils.isNotBlank(stepDefinition.getListServiceName()))
				listServiceSP.setServiceName(MksServiceEnum.valueOf(stepDefinition.getListServiceName()));
			else
				listServiceSP.setServiceName(MksServiceEnum.COMMON_APPROVEMENT_LIST_ENTRY_DETAILS);

			SP resultSP = ServiceExecuter.execute(listServiceSP);

			CSBag outBag = CommonApprovementUtil.putXMLContentValuesToBag(searchSP, resultSP);

			// Pagination parameters
			setPaginationParams(outBag, CommonProcessConstants.CP_DETAIL_PAGE_SIZE, CommonProcessConstants.CP_DETAIL_MAX_ROW_COUNT, CommonProcessConstants.CP_DETAIL_SELECT_ALL_ALLOWED);

			return outBag;
		}
		catch (Exception e) {
			handleException(e);
		}

		return new CSBag();
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_COMMON_APPROVEMENT_PROCESS_ENTRY_MAIN)
	public static CSBag processEntryMain(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			CSBag entryDetailBag;
			CSBag listFilterBag = new CSBag();
			listFilterBag.put(PARAM_KEY_START_DATE, inBag.get(PARAM_KEY_START_DATE).toString());
			listFilterBag.put(PARAM_KEY_END_DATE  , inBag.get(PARAM_KEY_END_DATE).toString());

			SP messageSP;
			boolean recordSelected = false;
			String stepDefOid = "";
			String opType = inBag.get(PARAM_KEY_OP_TYPE).toString();
			String senderMember = CSSession.getSession().getSessionParameter(KSPConstants.CS_SESSION_PARAM_KEY_CORE_ORGANIZATION_ID).toString();
			
			for (int mainIndex = 0; mainIndex < inBag.getSize(CommonProcessConstants.CP_TABLE); mainIndex++) {
				// Only selected records
				if (inBag.get(CommonProcessConstants.CP_TABLE, mainIndex, DynamicPageConfig.COLUMN_NAME_SELECT).toString().equals("0"))
					continue;

				recordSelected = true;
				stepDefOid = inBag.get(CommonProcessConstants.CP_TABLE, mainIndex, PARAM_KEY_STEP_DEF_OID).toString();

				messageSP = createMessageForTransition(inBag, stepDefOid, opType);

				listFilterBag.put(PARAM_KEY_STEP_DEF_OID	, stepDefOid);
				listFilterBag.put(PARAM_KEY_MBR_ID			, inBag.get(CommonProcessConstants.CP_TABLE, mainIndex, PARAM_KEY_MBR_ID).toString());
				listFilterBag.put(PARAM_KEY_REQUEST_TYPE	, inBag.get(CommonProcessConstants.CP_TABLE, mainIndex, PARAM_KEY_REQUEST_TYPE).toString());
				listFilterBag.put(PARAM_KEY_BATCH_PROCESS	, true);
				listFilterBag.put(PARAM_KEY_SENDER_MEMBER	, senderMember);
				

				entryDetailBag = listEntryDetails(listFilterBag);

				entryDetailBag.put(PARAM_KEY_FROM_MAIN		, true);
				entryDetailBag.put(PARAM_KEY_OP_TYPE		, opType);
				entryDetailBag.put(PARAM_KEY_NOTE			, inBag.get(CommonProcessConstants.CP_TABLE, mainIndex, PARAM_KEY_NOTE).toString());
				entryDetailBag.put(PARAM_KEY_STEP_DEF_OID	, stepDefOid);
				entryDetailBag.put(MESSAGE_PARAM_MESSAGE_OID,  messageSP != null ? messageSP.getAsString(MESSAGE_PARAM_MESSAGE_OID): "");
				entryDetailBag.put(MESSAGE_PARAM_MESSAGE_ID ,  messageSP != null ? messageSP.getAsString(MESSAGE_PARAM_MESSAGE_ID):"");

				processEntryDetail(entryDetailBag);
			}

			if (!recordSelected)
				ExceptionHandler.throwCSException(WARNING_MSG_CHOOSE_ANY_RECORD);
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_COMMON_APPROVEMENT_PROCESS_ENTRY_DETAIL, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_COMMON_APPROVEMENT_PROCESS_ENTRY_DETAIL)
	public static CSBag processEntryDetail(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			String stepDefOid = inBag.get(PARAM_KEY_STEP_DEF_OID).toString();
			String opType = inBag.get(PARAM_KEY_OP_TYPE).toString();
			String note = inBag.get(PARAM_KEY_NOTE).toString();
			boolean fromMain = inBag.existsBagKey(PARAM_KEY_FROM_MAIN);
			String messageIdOid = "";
			String messageId = "";

			List<String> entryOidList = new ArrayList<>();
			for (int detailIndex = 0; detailIndex < inBag.getSize(CommonProcessConstants.CP_DETAIL_TABLE); detailIndex++) {
				// Only selected records
				if (!fromMain && inBag.get(CommonProcessConstants.CP_DETAIL_TABLE, detailIndex, DynamicPageConfig.COLUMN_NAME_SELECT).toString().equals("0"))
					continue;

				entryOidList.add(inBag.get(CommonProcessConstants.CP_DETAIL_TABLE, detailIndex, DynamicPageConfig.COLUMN_NAME_OBJID).toString());
			}

			if (entryOidList.isEmpty()) {
				ExceptionHandler.throwCSException(WARNING_MSG_CHOOSE_ANY_RECORD);
			}
			else {
				if (fromMain) {
					messageIdOid = inBag.get(MESSAGE_PARAM_MESSAGE_OID).toString();
					messageId = inBag.get(MESSAGE_PARAM_MESSAGE_ID).toString();
				}
				else {
					SP messageSP = createMessageForTransition(inBag, stepDefOid, opType);
					messageIdOid = messageSP != null ? messageSP.getAsString(MESSAGE_PARAM_MESSAGE_OID): "";
					messageId 	 = messageSP != null ? messageSP.getAsString(MESSAGE_PARAM_MESSAGE_ID) : "";
				}

				CommonApprovementUtil.processEntry(stepDefOid, opType, messageIdOid, note, entryOidList);
				createSuccessScreenMessage(outBag, messageId);
			}
		}
		catch (KSPException e) {
			handleException(e);
		}

		return outBag;
	}

	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_COMMON_APPROVEMENT_UPDATE_PROCESS_ENTRY_DATA)
	public static CSBag updateProcessEntryData(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			String stepDefOid = inBag.get(PARAM_KEY_STEP_DEF_OID).toString();
			SP messageSP = createMessageForTransition(inBag, stepDefOid, CommonProcessConstants.CP_PROCESS_TYPE_APPROVE);

			SP serviceSP = new SP();
			String entryOid;
			boolean recordSelected = false;
			List<String> entryOidList = new ArrayList<>();
			
			String mbrId    = CSSession.getSession().getSessionParameter(KSPConstants.CS_SESSION_PARAM_KEY_CORE_ORGANIZATION_ID).toString();
			String userCode = CSSession.getSession().getSessionParameter(KSPConstants.CS_SESSION_PARAM_KEY_CORE_USER_CODE).toString();
			
			for (int detailIndex = 0; detailIndex < inBag.getSize(CommonProcessConstants.CP_DETAIL_TABLE); detailIndex++) {
				// Only selected records
				if (inBag.get(CommonProcessConstants.CP_DETAIL_TABLE, detailIndex, DynamicPageConfig.COLUMN_NAME_SELECT).toString().equals("0"))
					continue;

				recordSelected = true;

				entryOid = inBag.get(CommonProcessConstants.CP_DETAIL_TABLE, detailIndex, DynamicPageConfig.COLUMN_NAME_OBJID).toString();

				serviceSP.clear();
				serviceSP.put(CP_PARAM_KEY_PROCESS_ENTRY_OID, entryOid);
				serviceSP.put(PARAM_KEY_STEP_DEF_OID, stepDefOid);
				serviceSP.put(MESSAGE_PARAM_MESSAGE_OID,  messageSP != null ? messageSP.getAsString(MESSAGE_PARAM_MESSAGE_OID):"");
				serviceSP.setServiceName(MksServiceEnum.COMMON_APPROVEMENT_UPDATE_PROCESS_ENTRY_DATA);

				Hashtable<String, CSBagValue> tableColumns = inBag.getColumns(CommonProcessConstants.CP_DETAIL_TABLE, detailIndex);
				for (Entry<String, CSBagValue> tableColumnEntry : tableColumns.entrySet())
					if (tableColumnEntry.getValue() != null)
						serviceSP.put(tableColumnEntry.getKey(), tableColumnEntry.getValue().toString());

				ServiceExecuter.executeInNewTx(serviceSP);

				// Approve
				entryOidList.clear();
				entryOidList.add(entryOid);
				CommonApprovementUtil.processEntry(stepDefOid, CommonProcessConstants.CP_PROCESS_TYPE_APPROVE, messageSP != null ? messageSP.getAsString(MESSAGE_PARAM_MESSAGE_OID):"", "Updated", entryOidList, mbrId, userCode);
			}

			if (!recordSelected)
				ExceptionHandler.throwCSException(WARNING_MSG_CHOOSE_ANY_RECORD);

			createSuccessScreenMessage(outBag, messageSP != null ? messageSP.getAsString(MESSAGE_PARAM_MESSAGE_ID):"");
		}
		catch (KSPException e) {
			handleException(e);
		}

		return outBag;
	}

	private static SP createMessageForTransition(CSBag inBag, String stepDefOid, String processType) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			CpStepDefinition stepDefinition = session.get(CpStepDefinition.class, stepDefOid);
			CpStepActionDefinition actionDefinition = CommonApprovementUtil.getActionDefition(stepDefinition, processType);

			if (actionDefinition == null)
				throw new KSPException(ErrorConstants.CP002_errorCode, "Geçiş tanımı bulunamamadı. Lütfen sistem yöneticinize başvurunuz.");

			return createMessage(inBag, actionDefinition.getActionMsgType(), actionDefinition.getActionMsgFunction());
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}

	public static SP generateSearchSP(CpStepDefinition stepDefinition, SP gridSP) throws KSPException {
		SP searchSP = new SP();
		try {
			List<CpListParamMapping> listParamMappings = CommonApprovementUtil.getListParamMappings(stepDefinition, "");

			int inputRowNum = 0;
			int outputRowNum = 0;
			String parameterKey;
			String parameterValue;
			CpListParamMapping listParamMapping;

			if (gridSP != null) {
				CSBag bagIn = new CSBag();

				SP sp = new SP();
				for (DynamicComponent panelComponent : stepDefinition.getPageConfig().getPanelComponents()) {
					listParamMapping = getListParamMapping(listParamMappings, panelComponent, null);
					if (listParamMapping != null) {
						parameterKey = listParamMapping.getParamKey();
						if (listParamMapping.getDynamicRemoteService() != null && listParamMapping.getDynamicRemoteService().getServiceName() != null) {
							bagIn.clear();
							bagIn.setServiceName(listParamMapping.getDynamicRemoteService().getServiceName());
							bagIn.put(listParamMapping.getDynamicRemoteService().getServiceInputParameterName(), gridSP.getAsStringNotFound(listParamMapping.getDynamicComponent().getParameterName()));

							sp.clear();
							sp.setServiceName(MksServiceEnum.COMMON_CALL_CSBAG_SERVICE);
							sp.put(PARAM_KEY_EXECUTE_SERVICE_NAME, listParamMapping.getDynamicRemoteService().getServiceName());
							sp.put(PARAM_KEY_CSBAG, SPUtil.copyCSBagToSP(bagIn));
							sp.put(PARAM_KEY_IS_NEW_TRANSACTION,true);
							CSBag outBag = SPUtil.copySPIntoCSBag(ServiceExecuter.execute(sp));

							if (outBag != null) {
								parameterValue = outBag.get(listParamMapping.getDynamicRemoteService().getServiceOutputParameterName()).toString();
							}
							else {
								parameterValue = "";
							}
						}
						else
							parameterValue = gridSP.getAsStringNotFound(parameterKey);
					}
					else {
						parameterKey = panelComponent.getParameterName();
						parameterValue = gridSP.getAsStringNotFound(parameterKey);
					}

					if (StringUtils.isNotBlank(parameterValue)) {
						searchSP.put(CP_PARAM_KEY_SEARCH_FILTER_LIST, inputRowNum, CP_PARAM_KEY_SEARCH_FILTER_INPUT_PARAM, CommonApprovementUtil.toDBCaseString(parameterKey));
						searchSP.put(CP_PARAM_KEY_SEARCH_FILTER_LIST, inputRowNum, CP_PARAM_KEY_SEARCH_FILTER_INPUT_PARAM_VALUE, parameterValue);
						searchSP.put(CP_PARAM_KEY_SEARCH_FILTER_LIST, inputRowNum, CP_PARAM_KEY_SEARCH_FILTER_USE_LIKE, panelComponent.getIsUseLikeSearch());

						inputRowNum++;
					}
				}
			}

			for (DynamicTableColumn tableColumn : stepDefinition.getPageConfig().getTableColumns()) {
				if (tableColumn.getColumnName().equals(DynamicPageConfig.COLUMN_NAME_SELECT) || tableColumn.getColumnName().equals(DynamicPageConfig.COLUMN_NAME_OBJID))
					continue;

				listParamMapping = getListParamMapping(listParamMappings, null, tableColumn);

				if (listParamMapping != null) {
					searchSP.put(CP_PARAM_KEY_SEARCH_SELECT_LIST, outputRowNum, CP_PARAM_KEY_SEARCH_OUTPUT_PARAM, listParamMapping.getParamKey());
					searchSP.put(CP_PARAM_KEY_SEARCH_SELECT_LIST, outputRowNum, CP_PARAM_KEY_SEARCH_PARAM_DATA_TYPE, listParamMapping.getParamDataType());
				}
				else {
					searchSP.put(CP_PARAM_KEY_SEARCH_SELECT_LIST, outputRowNum, CP_PARAM_KEY_SEARCH_OUTPUT_PARAM, tableColumn.getColumnName());
				}

				searchSP.put(CP_PARAM_KEY_SEARCH_SELECT_LIST, outputRowNum++, CP_PARAM_KEY_SEARCH_PARAM_SORT_DIR, tableColumn.getSortState());
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return searchSP;
	}

	private static CpListParamMapping getListParamMapping(List<CpListParamMapping> listParamMappings, DynamicComponent dynamicComponent, DynamicTableColumn tableColumn) {
		if (listParamMappings != null) {
			for (CpListParamMapping listParamMapping : listParamMappings) {
				if (dynamicComponent != null && dynamicComponent.equals(listParamMapping.getDynamicComponent()) || tableColumn != null && tableColumn.equals(listParamMapping.getDynamicTableColumn()))
					return listParamMapping;
			}
		}

		return null;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_COMMON_GET_MEMBER_OID, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_COMMON_GET_MEMBER_OID)
	public static CSBag getMemberOid(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			SP spInput = new SP();
			spInput.put(PARAM_KEY_MEMBER_ID, inBag.get(PARAM_KEY_MEMBER_ID).toString());
			spInput.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);

			SP spOut = ServiceExecuter.execute(spInput);
			outBag.put(PARAM_KEY_MEMBER_OID, spOut.getAsStringNotFound(PARAM_KEY_MBR_OID));
		}
		catch (KSPException e) {
			handleException(e);
		}

		return outBag;
	}
}