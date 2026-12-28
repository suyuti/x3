package tr.com.mkk.ksp.commonprocess.internal;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.dao.exception.DaoException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.AuroraSessionUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.process.orm.CpListParamMapping;
import tr.com.mkk.ksp.common.process.orm.CpMemberStepActionDef;
import tr.com.mkk.ksp.common.process.orm.CpProcessDefinition;
import tr.com.mkk.ksp.common.process.orm.CpProcessEntry;
import tr.com.mkk.ksp.common.process.orm.CpProcessParameter;
import tr.com.mkk.ksp.common.process.orm.CpStepActionDefinition;
import tr.com.mkk.ksp.common.process.orm.CpStepActionHistory;
import tr.com.mkk.ksp.common.process.orm.CpStepDefinition;
import tr.com.mkk.ksp.common.process.orm.DynamicPageConfig;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.BaseConstants;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.MemberModel;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

public class CommonApprovementUtil {

	public static boolean isUserAuthorized(String mbrId, String userCode, String msgType, String msgFunction) throws KSPException {
		try {
			SP message = new SP();
			message.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
			message.put("MBR_ID", mbrId);
			message.put("USER_CODE", userCode);
			message.put("MSG_TYPE", msgType);
			message.put("MSG_PURPOSE", msgFunction);

			return ServiceExecuter.execute(message).existsKey("AUTH_ID_OID");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return false;
	}

	public static SP createMessage(String mbrId, String userCode, String msgFunctionType, String msgFunction, String senderReference) throws KSPException, CSException {
		String todayStr = new MKKDateTime(true).toString();

		SP message = new SP();
		message.put("RECEIVER", KSPConstants.MKK_CODE);
		message.put("SENDER", userCode);
		message.put("SENDER_MEMBER", mbrId);
		message.put("PREPARATION_DATE", todayStr);
		message.put("RECEIVED_DATE", todayStr);
		message.put("SENDER_REFERENCE", senderReference);
		message.put("PURPOSE", msgFunction);
		message.put("TYPE", msgFunctionType);
		message.put("MSG_CHANNEL", String.valueOf(BaseConstants.CHANNEL_SCREEN));
		message.put("VERSION", KSPConstants.VERSION);
		message.put("XML", "");
		message.put("SIGN", "");

		message.setServiceName(MksServiceEnum.ACCESS_CONTROL_PROCESS_MESSAGE);

		return ServiceExecuter.executeInNewTx(message);
	}

	@SuppressWarnings("unchecked")
	public static CpStepActionDefinition getActionDefition(CpStepDefinition stepDefinition, String actionName) throws DaoException {
		Session session = HibernateUtil.getSession();

		StringBuilder queryBuilder = new StringBuilder();
		queryBuilder.append("select actionDefinition from CpStepActionDefinition actionDefinition");
		queryBuilder.append(" where actionDefinition.stepDefinition = :stepDefinition");
		queryBuilder.append("   and actionDefinition.actionName = :actionName");

		Query<CpStepActionDefinition> query = session.createQuery(queryBuilder.toString());
		query.setParameter("stepDefinition", stepDefinition);
		query.setParameter("actionName", actionName);

		Iterator<CpStepActionDefinition> iterator = query.iterate();
		if (iterator.hasNext())
			return iterator.next();
		else
			MkkLogger.log(MkkLevel.WARN, "Geçiş tanımı bulunamamadı. StepDescription : " + stepDefinition.getStepDescription() + ", actionName : " + actionName);

		return null;
	}

	@SuppressWarnings("unchecked")
	public static List<CpStepActionDefinition> getActionDefitionList(String processDefinitionOID) throws Exception {
		Session session = HibernateUtil.getSession();

		StringBuilder queryBuilder = new StringBuilder();
		queryBuilder.append("select actionDefinition from CpStepActionDefinition actionDefinition");
		if (StringUtils.isNotBlank(processDefinitionOID))
			queryBuilder.append(" where actionDefinition.stepDefinition.processDefinition.objid = :processDefinitionOID");

		Query<CpStepActionDefinition> query = session.createQuery(queryBuilder.toString());
		if (StringUtils.isNotBlank(processDefinitionOID))
			query.setParameter("processDefinitionOID", processDefinitionOID);

		return query.list();
	}

	@SuppressWarnings("unchecked")
	public static CpStepDefinition getStepDefitionByState(String processName, String state) throws DaoException {
		Session session = HibernateUtil.getSession();

		StringBuilder queryBuilder = new StringBuilder();
		queryBuilder.append("select stepDefinition from CpStepDefinition stepDefinition ");
		queryBuilder.append(" where stepDefinition.processDefinition.processName = :processName");
		queryBuilder.append(" and stepDefinition.stateDefinition.stateName = :stateName");

		Query<CpStepDefinition> query = session.createQuery(queryBuilder.toString());
		query.setParameter("processName", processName);
		query.setParameter("stateName", state);

		Iterator<CpStepDefinition> iterator = query.iterate();
		if (iterator.hasNext())
			return iterator.next();
		else
			MkkLogger.log(MkkLevel.WARN, "Adım tanımı bulunamamadı. processName : " + processName + ", state : " + state);

		return null;
	}

	@SuppressWarnings("unchecked")
	public static CpStepDefinition getProcessStepDefition(String processDefOid, String stateDefOid) throws DaoException {
		Session session = HibernateUtil.getSession();

		StringBuilder queryBuilder = new StringBuilder();
		queryBuilder.append("select stepDefinition from CpStepDefinition stepDefinition ");
		queryBuilder.append(" where stepDefinition.processDefinition.objid = :processDefOid");
		queryBuilder.append(" and stepDefinition.stateDefinition.objid = :stateDefOid");

		Query<CpStepDefinition> query = session.createQuery(queryBuilder.toString());
		query.setParameter("processDefOid", processDefOid);
		query.setParameter("stateDefOid", stateDefOid);

		Iterator<CpStepDefinition> iterator = query.iterate();
		if (iterator.hasNext())
			return iterator.next();

		return null;
	}

	@SuppressWarnings("unchecked")
	public static List<CpStepDefinition> getProcessStepDefitions(String processDefOid) throws DaoException {
		Session session = HibernateUtil.getSession();

		StringBuilder queryBuilder = new StringBuilder();
		queryBuilder.append("select stepDefinition from CpStepDefinition stepDefinition ");
		queryBuilder.append(" where stepDefinition.processDefinition.objid = :processDefOid");

		Query<CpStepDefinition> query = session.createQuery(queryBuilder.toString());
		query.setParameter("processDefOid", processDefOid);

		return query.list();
	}

	@SuppressWarnings("unchecked")
	public static List<CpListParamMapping> getListParamMappings(CpStepDefinition stepDefinition, String mappingType) throws DaoException {
		Session session = HibernateUtil.getSession();

		StringBuilder queryBuilder = new StringBuilder();
		queryBuilder.append("select listParamMapping from CpListParamMapping listParamMapping");
		queryBuilder.append(" where listParamMapping.stepDefinition = :stepDefinition");
		if (StringUtils.isNotEmpty(mappingType))
			queryBuilder.append("   and listParamMapping.inputOutput = :mappingType");

		Query<CpListParamMapping> query = session.createQuery(queryBuilder.toString());
		query.setParameter("stepDefinition", stepDefinition);
		if (StringUtils.isNotEmpty(mappingType))
			query.setParameter("mappingType", mappingType);

		return query.list();
	}

	@SuppressWarnings("unchecked")
	public static List<CpProcessParameter> getProcessParamList(String processDefOid) throws Exception {
		Session session = HibernateUtil.getSession();
		String queryStr = "select processParameter from CpProcessParameter processParameter";
		if (StringUtils.isNotBlank(processDefOid))
			queryStr += " where processParameter.processDefinition.objid =:processDefOid";

		queryStr += " order by processParameter.processDefinition.processDesc, processParameter.paramKey asc";

		Query<?> query = session.createQuery(queryStr);

		if (StringUtils.isNotBlank(processDefOid))
			query.setParameter("processDefOid", processDefOid);

		return (ArrayList<CpProcessParameter>) query.list();
	}

	@SuppressWarnings("unchecked")
	public static List<CpProcessDefinition> getProcessDefinitionList() throws Exception {
		Session session = HibernateUtil.getSession();
		String queryStr = "select processDefinition from CpProcessDefinition processDefinition order by processDefinition.processDesc asc";

		Query<?> query = session.createQuery(queryStr);

		return (ArrayList<CpProcessDefinition>) query.list();
	}

	@SuppressWarnings("unchecked")
	public static List<CpStepActionHistory> getStepActionHistoryList(String processEntryOid, String stepActionDefOid) throws DaoException {
		Session session = HibernateUtil.getSession();

		StringBuilder queryBuilder = new StringBuilder();
		queryBuilder.append("select stepActionHistory from CpStepActionHistory stepActionHistory ");
		queryBuilder.append(" where stepActionHistory.processEntry.objid = :processEntryOid ");
		if (StringUtils.isNotBlank(stepActionDefOid))
			queryBuilder.append(" and stepActionHistory.stepActionDefinition.objid = :stepActionDefOid");

		queryBuilder.append(" order by completionTime");

		Query<CpStepActionHistory> query = session.createQuery(queryBuilder.toString());
		query.setParameter("processEntryOid", processEntryOid);
		if (StringUtils.isNotBlank(stepActionDefOid))
			query.setParameter("stepActionDefOid", stepActionDefOid);

		return query.list();
	}

	@SuppressWarnings("unchecked")
	public static List<CpProcessEntry> getProcessEntries(String opStat, String actionName) throws DaoException {
		Session session = HibernateUtil.getSession();

		StringBuilder queryBuilder = new StringBuilder();
		queryBuilder.append("select processEntry from CpStepActionDefinition stepActionDefinion , CpProcessEntry processEntry ");
		queryBuilder.append(" where stepActionDefinion.stepDefinition = processEntry.stepDefinition and processEntry.opStat =:opStat  ");
		queryBuilder.append(" and stepActionDefinion.actionName =:actionName and stepActionDefinion.isAutoApproval = '1' ");

		Query<CpProcessEntry> query = session.createQuery(queryBuilder.toString());
		query.setParameter("opStat", opStat);
		query.setParameter("actionName", actionName);

		return query.list();
	}

	public static void processEntry(String stepDefOid, String processType, String messageOID, String note, List<String> entryOidList, String mbrId, String userCode) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			CpStepDefinition stepDefinition = session.get(CpStepDefinition.class, stepDefOid);
			CpStepActionDefinition stepActionDefinition = CommonApprovementUtil.getActionDefition(stepDefinition, processType);

			if (stepActionDefinition == null)
				throw new KSPException(ErrorConstants.CP002_errorCode, "Geçiş tanımı bulunamamadı. Lütfen sistem yöneticinize başvurunuz.");

			SP serviceInputSP = new SP();
			serviceInputSP.setServiceName(MksServiceEnum.COMMON_APPROVEMENT_MAKE_TRANSITION);
			serviceInputSP.put("MBR_ID", mbrId);
			serviceInputSP.put("USER_CODE", userCode);
			serviceInputSP.put("NOTE", note);
			serviceInputSP.put("MSG_ID_OID", messageOID);
			serviceInputSP.put("STEP_ACTION_DEF_OID", stepActionDefinition.getObjid());
			serviceInputSP.put("SERVICE_QUEUE_NAME", stepActionDefinition.getQueueName());

			for (String entryOid : entryOidList) {
				serviceInputSP.put("ENTRY_DETAIL_OID", entryOid);

				if (stepActionDefinition.getIsAsync().booleanValue() && !stepActionDefinition.isRefreshCacheMandatory()) {
					if (stepActionDefinition.getIsNewTx().booleanValue())
						ServiceExecuter.executeInQueueNewTx(serviceInputSP);
					else
						ServiceExecuter.executeInQueue(serviceInputSP);
				}
				else {
					serviceInputSP.put("DONT_CREATE_INFO_MSG", true);
					if (stepActionDefinition.getIsNewTx().booleanValue() || stepActionDefinition.isRefreshCacheMandatory())
						ServiceExecuter.executeInNewTx(serviceInputSP);
					else
						ServiceExecuter.execute(serviceInputSP);
				}
			}

			if (stepActionDefinition.isRefreshCacheMandatory() && CacheHelper.getCacheConfig(stepActionDefinition.getCachedEntity()) != null) {
				try {
					CacheUtil.refreshCache(Class.forName(stepActionDefinition.getCachedEntity()), messageOID);
				}
				catch (Exception e) {
					throw new KSPException(ErrorConstants.CP008_errorCode, "Ön bellek yenilerken hata ile karşılaşılmıştır. Lütfen sistem yöneticinize başvurunuz.",e);
				}
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}
	
	public static void processEntry(String stepDefOid, String processType, String messageOID, String note, List<String> entryOidList) throws KSPException {
		try {
			String mbrId    = AuroraSessionUtil.getAuroraSessionParameter(KSPConstants.CS_SESSION_PARAM_KEY_CORE_ORGANIZATION_ID);
			String userCode = AuroraSessionUtil.getAuroraSessionParameter(KSPConstants.CS_SESSION_PARAM_KEY_CORE_USER_CODE);
			
			processEntry(stepDefOid, processType, messageOID, note, entryOidList, mbrId, userCode);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	public static void makeFirstAutoApprovement(CpStepDefinition stepDefinition, String processType, String messageOID, String note, String entryOid, String mbrId, String userCode)
			throws KSPException {
		try {
			CpStepActionDefinition stepActionDefinition = CommonApprovementUtil.getActionDefition(stepDefinition, processType);
			if (stepActionDefinition == null)
				throw new KSPException(ErrorConstants.CP002_errorCode, "Geçiş tanımı bulunamamadı. Lütfen sistem yöneticinize başvurunuz.");

			if (!canApproveNextStepByAuto(stepActionDefinition, mbrId, userCode))
				return;

			SP serviceInputSP = new SP();
			serviceInputSP.setServiceName(MksServiceEnum.COMMON_APPROVEMENT_MAKE_TRANSITION);
			serviceInputSP.put("MBR_ID", mbrId);
			serviceInputSP.put("USER_CODE", userCode);
			serviceInputSP.put("NOTE", note);
			serviceInputSP.put("MSG_ID_OID", messageOID);
			serviceInputSP.put("STEP_ACTION_DEF_OID", stepActionDefinition.getObjid());
			serviceInputSP.put("SERVICE_QUEUE_NAME", stepActionDefinition.getQueueName());
			serviceInputSP.put("ENTRY_DETAIL_OID", entryOid);

			ServiceExecuter.executeInQueue(serviceInputSP);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	public static Member getMember(SP spIn) throws KSPException {
		Member member = null;
		try {
			if (spIn.existsAndNotBlank("MBR_ID"))
				member = new MemberModel().findByMbrId(spIn.getAsString("MBR_ID"));
			else if (spIn.existsAndNotBlank("SENDER_MEMBER"))
				member = new MemberModel().findByMbrId(spIn.getAsString("SENDER_MEMBER"));
			else if (spIn.existsAndNotBlank("MBR_ID_OID"))
				member = CacheHelper.getCacheByOid(spIn.getAsString("MBR_ID_OID"), Member.class);
			else
				member = new MemberModel().findByMbrId(CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString());
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return member;
	}

	@SuppressWarnings("unchecked")
	public static CpProcessDefinition findProcessDefinitionByName(String processName) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			Query<CpProcessDefinition> query = session.createQuery("select processDefinition from CpProcessDefinition processDefinition where processDefinition.processName = :processName");
			query.setParameter("processName", processName);
			Iterator<CpProcessDefinition> iterator = query.iterate();
			if (iterator.hasNext())
				return iterator.next();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}

	public static boolean canApproveNextStep(CpStepActionDefinition stepActionDefinition, String mbrId, String userCode) throws Exception {
		return CommonProcessConstants.CP_PROCESS_TYPE_APPROVE.equals(stepActionDefinition.getActionName())
				&& isUserAuthorized(mbrId, userCode, stepActionDefinition.getActionMsgType(), stepActionDefinition.getActionMsgFunction());
	}

	public static boolean canApproveNextStepByAuto(CpStepActionDefinition stepActionDefinition, String mbrId, String userCode) throws Exception {
		return (stepActionDefinition.getIsAutoApproval() && CommonApprovementUtil.canApproveNextStep(stepActionDefinition, mbrId, userCode));
	}

	@SuppressWarnings("unchecked")
	public static CpMemberStepActionDef getMemberSetActionDef(CpStepActionDefinition stepActionDefinition, String mbrId) throws DaoException {
		Session session = HibernateUtil.getSession();

		if (StringUtils.isNotBlank(mbrId)) {

			Member member = new MemberModel().findByMbrId(mbrId);
			if (member != null) {
				StringBuilder queryBuilder = new StringBuilder();
				queryBuilder.append("select memberStepActionDef from CpMemberStepActionDef memberStepActionDef");
				queryBuilder.append(" where memberStepActionDef.stepActionDefinition = :stepActionDefinition");
				queryBuilder.append("   and memberStepActionDef.mbrIdOid = :mbrIdOid");

				Query<CpMemberStepActionDef> query = session.createQuery(queryBuilder.toString());
				query.setParameter("stepActionDefinition", stepActionDefinition);
				query.setParameter("mbrIdOid", member.getObjid());
				Iterator<CpMemberStepActionDef> iterator = query.iterate();
				if (iterator.hasNext())
					return iterator.next();
			}
		}

		return null;
	}

	public static boolean checkReqex(String regex, String value) {
		Pattern p = Pattern.compile(regex);
		Matcher m = p.matcher(value);
		return m.matches();
	}


	@SuppressWarnings("rawtypes")
	public static CSBag putXMLContentValuesToBag(SP searchSP, SP resultSP) throws KSPException {
		CSBag outBag = new CSBag();
		ConcurrentHashMap<String, Object> rowDataMap;
		for (int rowNum = 0; rowNum < resultSP.getSize(CommonProcessConstants.CP_DETAIL_TABLE); rowNum++) {
			rowDataMap = resultSP.getRow(CommonProcessConstants.CP_DETAIL_TABLE, rowNum);
			outBag.put(CommonProcessConstants.CP_DETAIL_TABLE, rowNum, DynamicPageConfig.COLUMN_NAME_OBJID, (String) rowDataMap.get("OBJID"));

			if (searchSP != null) {
				String paramKey;
				for (int i = 0; i < searchSP.getSize(CommonProcessConstants.CP_PARAM_KEY_SEARCH_SELECT_LIST); i++) {
					paramKey = searchSP.getAsString(CommonProcessConstants.CP_PARAM_KEY_SEARCH_SELECT_LIST, i, CommonProcessConstants.CP_PARAM_KEY_SEARCH_OUTPUT_PARAM);
					outBag.put(CommonProcessConstants.CP_DETAIL_TABLE, rowNum, paramKey, (String) rowDataMap.get(paramKey));
				}
			}
		}

		return outBag;
	}

	public static String toDBCaseString(String str) {
		if (StringUtils.isNotBlank(str))
			return str.replace("$", "_").replaceAll("([^_A-Z])([A-Z])", "$1_$2").toUpperCase();
		else
			return str;
	}
}