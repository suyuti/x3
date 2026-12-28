package tr.com.mkk.ksp.commonprocess;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PROCESS_DEF_OID;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.process.orm.CpListParamMapping;
import tr.com.mkk.ksp.common.process.orm.CpProcessDefinition;
import tr.com.mkk.ksp.common.process.orm.CpProcessEntry;
import tr.com.mkk.ksp.common.process.orm.CpProcessParameter;
import tr.com.mkk.ksp.common.process.orm.CpServiceParamMapping;
import tr.com.mkk.ksp.common.process.orm.CpStepActionDefinition;
import tr.com.mkk.ksp.common.process.orm.CpStepDefinition;
import tr.com.mkk.ksp.commonprocess.internal.CommonApprovementUtil;
import tr.com.mkk.ksp.commonprocess.internal.mapper.CommonApprovementMapper;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

@Component(name = MksComponent.CommonProcess)
public class CommonApprovementDefinitionService {

	// --------------------------------------------------------------------------------------- PROCESS DEFINITION -------------------------
	/**
	 * serviceName : COMMON_APPROVEMENT_ADD_PROCESS_DEFINITION
	 * 
	 * @param spIn
	 * @return returnSP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.COMMON_APPROVEMENT_ADD_PROCESS_DEFINITION)
	public SP addProcessDefinition(SP spIn) throws KSPException {
		try {
			CpProcessDefinition processDef = CommonApprovementUtil.findProcessDefinitionByName(spIn.getAsString("PROCESS_NAME"));
			if (processDef != null)
				throw new KSPException(ErrorConstants.CP101_errorCode, "Süreç Kodu bazında daha önceden tanımlı bir kayıt olmamalıdır.");

			Session session = HibernateUtil.getSession();
			session.save(CommonApprovementMapper.map2ProcessDefinition(spIn));
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	/**
	 * serviceName : COMMON_APPROVEMENT_UPDATE_PROCESS_DEFINITION
	 * 
	 * @param spIn
	 * @return returnSP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.COMMON_APPROVEMENT_UPDATE_PROCESS_DEFINITION)
	public SP updateProcessDefinition(SP spIn) throws KSPException {
		try {
			String processName = spIn.getAsString("PROCESS_NAME");
			String objid = spIn.getAsString(PARAM_KEY_OBJID);

			CpProcessDefinition processDef = CommonApprovementUtil.findProcessDefinitionByName(processName);
			if (processDef != null && !objid.equals(processDef.getObjid()))
				throw new KSPException(ErrorConstants.CP101_errorCode, "Süreç Kodu bazında daha önceden tanımlı bir kayıt olmamalıdır.");

			Session session = HibernateUtil.getSession();
			session.update(CommonApprovementMapper.map2ProcessDefinition(spIn));
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	/**
	 * serviceName : COMMON_APPROVEMENT_DELETE_PROCESS_DEFINITION
	 * 
	 * @param spIn
	 * @return returnSP
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.COMMON_APPROVEMENT_DELETE_PROCESS_DEFINITION)
	public SP deleteProcessDefinition(SP spIn) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			CpProcessDefinition processDefinition = HibernateUtil.getSession().get(CpProcessDefinition.class, spIn.getAsString(PARAM_KEY_OBJID));
			processDefinition.setRecordStatus(KSPConstants.STATUS_DELETED);
			session.update(processDefinition);
			
			// Delete CpStepDefinition
			SP deleteServiceSP = new SP();
			deleteServiceSP.setServiceName(MksServiceEnum.COMMON_APPROVEMENT_DELETE_STEP_DEFINITION);
			
			Query<CpStepDefinition> queryStepDefinition = session.createQuery("select stepDefinition from CpStepDefinition stepDefinition where processDefinition = :processDefinition");
			queryStepDefinition.setParameter("processDefinition", processDefinition);
			List<CpStepDefinition> stepDefList = queryStepDefinition.list();
			
			for (CpStepDefinition stepDefinition : stepDefList) {
				deleteServiceSP.put(PARAM_KEY_OBJID, stepDefinition.getObjid());
				ServiceExecuter.execute(deleteServiceSP);
			}

			// Delete CpProcessParameter
			SP deleteCpProcessParameterSP = new SP();
			deleteCpProcessParameterSP.setServiceName(MksServiceEnum.COMMON_APPROVEMENT_DELETE_CP_PROCESS_PARAMETER);
			
			Query<CpProcessParameter> queryParameter = session.createQuery("select processParameterDefinition from CpProcessParameter processParameterDefinition where processDefinition = :processDefinition");
			queryParameter.setParameter("processDefinition", processDefinition);
			List<CpProcessParameter> processParameterDefList = queryParameter.list();
			for (CpProcessParameter processParameterDefinition : processParameterDefList) {
				deleteCpProcessParameterSP.put(PARAM_KEY_OBJID, processParameterDefinition.getObjid());
				ServiceExecuter.execute(deleteCpProcessParameterSP);
			}
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}

	
	/**
	 * serviceName : COMMON_APPROVEMENT_DELETE_CP_PROCESS_PARAMETER
	 * 
	 * @param spIn
	 * @return returnSP
	 * @throws KSPException
	 */
 
	@MksService(serviceName = MksServiceEnum.COMMON_APPROVEMENT_DELETE_CP_PROCESS_PARAMETER)
	public SP deleteCpProcessParameter(SP spIn) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			CpProcessParameter cpProcessParameter = HibernateUtil.getSession().get(CpProcessParameter.class, spIn.getAsString(PARAM_KEY_OBJID));
			cpProcessParameter.setRecordStatus(KSPConstants.STATUS_DELETED);
			session.update(cpProcessParameter);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}
	
	
	// -------------------------------------------------------------------------------------------------------------------------------------
	// *************************************************************************************************************************************
	// ---------------------------------------------------------------------------------------- STEP DEFINITION ----------------------------
	/**
	 * serviceName : COMMON_APPROVEMENT_ADD_PROCESS_DEFINITION
	 * 
	 * @param spIn
	 * @return returnSP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.COMMON_APPROVEMENT_ADD_STEP_DEFINITION)
	public SP addStepDefinition(SP spIn) throws KSPException {
		try {
			if (isStepDefExists(spIn.getAsString(PARAM_KEY_PROCESS_DEF_OID), spIn.getAsString("STATE_DEF_OID"), null))
				throw new KSPException(ErrorConstants.CP103_errorCode, "Süreç Kodu ve Durum Kodu bazında daha önceden tanımlı bir kayıt olmamalıdır.");

			Session session = HibernateUtil.getSession();
			session.save(CommonApprovementMapper.map2StepDefinition(spIn));
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	/**
	 * serviceName : COMMON_APPROVEMENT_UPDATE_STEP_DEFINITION
	 * 
	 * @param spIn
	 * @return returnSP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.COMMON_APPROVEMENT_UPDATE_STEP_DEFINITION)
	public SP updateStepDefinition(SP spIn) throws KSPException {
		try {
			if (isStepDefExists(spIn.getAsString(PARAM_KEY_PROCESS_DEF_OID), spIn.getAsString("STATE_DEF_OID"), spIn.getAsString(PARAM_KEY_OBJID)))
				throw new KSPException(ErrorConstants.CP103_errorCode, "Süreç Kodu ve Durum Kodu bazında daha önceden tanımlı bir kayıt olmamalıdır.");

			Session session = HibernateUtil.getSession();
			session.update(CommonApprovementMapper.map2StepDefinition(spIn));
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	/**
	 * serviceName : COMMON_APPROVEMENT_DELETE_STEP_DEFINITION
	 * 
	 * @param spIn
	 * @return returnSP
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.COMMON_APPROVEMENT_DELETE_STEP_DEFINITION)
	public SP deleteStepDefinition(SP spIn) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			CpStepDefinition stepDefinition = HibernateUtil.getSession().get(CpStepDefinition.class, spIn.getAsString(PARAM_KEY_OBJID));
			stepDefinition.setRecordStatus(KSPConstants.STATUS_DELETED);
			session.update(stepDefinition);
			session.flush();

			SP deleteServiceSP = new SP();

			// Delete CpStepActionDefinition
			Query<CpStepActionDefinition> query = session
			        .createQuery("select stepActionDefinition from CpStepActionDefinition stepActionDefinition where stepDefinition = :stepDefinition or nextStepDefinition = :stepDefinition");
			query.setParameter("stepDefinition", stepDefinition);
			List<CpStepActionDefinition> stepActionDefList = query.list();
			deleteServiceSP.setServiceName(MksServiceEnum.COMMON_APPROVEMENT_DELETE_STEP_ACTION_DEFINITION);
			for (CpStepActionDefinition stepActionDefinition : stepActionDefList) {
				deleteServiceSP.put(PARAM_KEY_OBJID, stepActionDefinition.getObjid());
				ServiceExecuter.execute(deleteServiceSP);
			}

			// Delete CpListParamMapping
			Query<CpListParamMapping> queryParam = session.createQuery("select listParamMappingDefinition from CpListParamMapping listParamMappingDefinition where stepDefinition = :stepDefinition");
			queryParam.setParameter("stepDefinition", stepDefinition);
			List<CpListParamMapping> listParamMappingDefList = queryParam.list();
			deleteServiceSP.setServiceName(MksServiceEnum.COMMON_APPROVEMENT_DELETE_SEARCH_PARAM_MAPPING_DEFINITION);
			for (CpListParamMapping listParamMappingDefinition : listParamMappingDefList) {
				deleteServiceSP.put(PARAM_KEY_OBJID, listParamMappingDefinition.getObjid());
				ServiceExecuter.execute(deleteServiceSP);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	// -------------------------------------------------------------------------------------------------------------------------------------
	// *************************************************************************************************************************************
	// ------------------------------------------------------------------------------------ STEP ACTION DEFINITION -------------------------
	/**
	 * serviceName : COMMON_APPROVEMENT_ADD_STEP_ACTION_DEFINITION
	 * 
	 * @param spIn
	 * @return returnSP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.COMMON_APPROVEMENT_ADD_STEP_ACTION_DEFINITION)
	public SP addStepActionDefinition(SP spIn) throws KSPException {
		try {
			if (isStepActionDefExists(spIn.getAsString("CURRENT_STEP_DEF"), spIn.getAsString("ACTION_NAME"), null))
				throw new KSPException(ErrorConstants.CP104_errorCode, "Mevcut Durum Kodu ve Aksiyon bazında daha önceden tanımlı bir kayıt olmamalıdır.");

			Session session = HibernateUtil.getSession();
			session.save(CommonApprovementMapper.map2StepActionDefinition(spIn));
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	/**
	 * serviceName : COMMON_APPROVEMENT_UPDATE_STEP_ACTION_DEFINITION
	 * 
	 * @param spIn
	 * @return returnSP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.COMMON_APPROVEMENT_UPDATE_STEP_ACTION_DEFINITION)
	public SP updateStepActionDefinition(SP spIn) throws KSPException {
		try {
			if (isStepActionDefExists(spIn.getAsString("CURRENT_STEP_DEF"), spIn.getAsString("ACTION_NAME"), spIn.getAsString(PARAM_KEY_OBJID)))
				throw new KSPException(ErrorConstants.CP104_errorCode, "Mevcut Durum Kodu ve Aksiyon bazında daha önceden tanımlı bir kayıt olmamalıdır.");

			Session session = HibernateUtil.getSession();
			session.update(CommonApprovementMapper.map2StepActionDefinition(spIn));
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	/**
	 * serviceName : COMMON_APPROVEMENT_DELETE_STEP_ACTION_DEFINITION
	 * 
	 * @param spIn
	 * @return returnSP
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.COMMON_APPROVEMENT_DELETE_STEP_ACTION_DEFINITION)
	public SP deleteStepActionDefinition(SP spIn) throws KSPException {
		try {
			CpStepActionDefinition stepActionDefinition = HibernateUtil.getSession().get(CpStepActionDefinition.class, spIn.getAsString(PARAM_KEY_OBJID));
			stepActionDefinition.setRecordStatus(KSPConstants.STATUS_DELETED);

			Session session = HibernateUtil.getSession();
			session.update(stepActionDefinition);
			session.flush();

			SP deleteServiceSP = new SP();

			// Delete CpServiceParamMapping
			Query<CpServiceParamMapping> query = session
			        .createQuery("select serviceParamMapping from CpServiceParamMapping serviceParamMapping where serviceParamMapping.stepActionDefinition = :stepActionDefinition");
			query.setParameter("stepActionDefinition", stepActionDefinition);
			List<CpServiceParamMapping> serviceParamMappingDefList = query.list();
			deleteServiceSP.setServiceName(MksServiceEnum.COMMON_APPROVEMENT_DELETE_SERVICE_PARAM_MAPPING_DEFINITION);
			for (CpServiceParamMapping serviceParamMappingDefinition : serviceParamMappingDefList) {
				deleteServiceSP.put(PARAM_KEY_OBJID, serviceParamMappingDefinition.getObjid());
				ServiceExecuter.execute(deleteServiceSP);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	// -------------------------------------------------------------------------------------------------------------------------------------
	// *************************************************************************************************************************************
	// --------------------------------------------------------------------------------- PROCESS PARAMETER DEFINITION ----------------------
	/**
	 * serviceName : COMMON_APPROVEMENT_ADD_PROCESS_PARAMETER_DEFINITION
	 * 
	 * @param spIn
	 * @return returnSP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.COMMON_APPROVEMENT_ADD_PROCESS_PARAMETER_DEFINITION)
	public SP addProcessParameterDefinition(SP spIn) throws KSPException {
		try {
			if (isProcessParameterDefExists(spIn.getAsString(PARAM_KEY_PROCESS_DEF_OID), spIn.getAsString("PARAMETER_NAME"), null))
				throw new KSPException(ErrorConstants.CP105_errorCode, "Süreç Kodu ve Parametre Adı bazında daha önceden tanımlı bir kayıt olmamalıdır.");

			Session session = HibernateUtil.getSession();
			session.save(CommonApprovementMapper.map2ProcessParameter(spIn));
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	/**
	 * serviceName : COMMON_APPROVEMENT_UPDATE_PROCESS_PARAMETER_DEFINITION
	 * 
	 * @param spIn
	 * @return returnSP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.COMMON_APPROVEMENT_UPDATE_PROCESS_PARAMETER_DEFINITION)
	public SP updateProcessParameterDefinition(SP spIn) throws KSPException {
		try {
			if (isProcessParameterDefExists(spIn.getAsString(PARAM_KEY_PROCESS_DEF_OID), spIn.getAsString("PARAMETER_NAME"), spIn.getAsString(PARAM_KEY_OBJID)))
				throw new KSPException(ErrorConstants.CP105_errorCode, "Süreç Kodu ve Parametre Adı bazında daha önceden tanımlı bir kayıt olmamalıdır.");

			Session session = HibernateUtil.getSession();
			session.update(CommonApprovementMapper.map2ProcessParameter(spIn));
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	/**
	 * serviceName : COMMON_APPROVEMENT_DELETE_PROCESS_PARAMETER_DEFINITION
	 * 
	 * @param spIn
	 * @return returnSP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.COMMON_APPROVEMENT_DELETE_PROCESS_PARAMETER_DEFINITION)
	public SP deleteProcessParameterDefinition(SP spIn) throws KSPException {
		try {
			CpProcessParameter processParameter = HibernateUtil.getSession().get(CpProcessParameter.class, spIn.getAsString(PARAM_KEY_OBJID));
			processParameter.setRecordStatus(KSPConstants.STATUS_DELETED);

			Session session = HibernateUtil.getSession();
			session.update(processParameter);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	// -------------------------------------------------------------------------------------------------------------------------------------
	// *************************************************************************************************************************************
	// ----------------------------------------------------------------------------- SERVICE PARAMETER MAPPING DEFINITION ------------------
	/**
	 * serviceName : COMMON_APPROVEMENT_ADD_SERVICE_PARAM_MAPPING_DEFINITION
	 * 
	 * @param spIn
	 * @return returnSP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.COMMON_APPROVEMENT_ADD_SERVICE_PARAM_MAPPING_DEFINITION)
	public SP addServiceParameterMappingDefinition(SP spIn) throws KSPException {
		try {
			if (isServiceParameterExists(spIn.getAsString("STEP_ACTION_DEF_OID"), spIn.getAsString("SERVICE_PARAM_NAME"), spIn.get("IS_VALIDATION_SERVICE").toBoolean(), null))
				throw new KSPException(ErrorConstants.CP106_errorCode, "Aksiyon ve Servis Parametre Adı bazında daha önceden tanımlı bir kayıt olmamalıdır.");

			Session session = HibernateUtil.getSession();
			session.save(CommonApprovementMapper.map2ServiceParameterMapping(spIn));
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}

	/**
	 * serviceName : COMMON_APPROVEMENT_UPDATE_SERVICE_PARAM_MAPPING_DEFINITION
	 * 
	 * @param spIn
	 * @return returnSP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.COMMON_APPROVEMENT_UPDATE_SERVICE_PARAM_MAPPING_DEFINITION)
	public SP updateServiceParameterMappingDefinition(SP spIn) throws KSPException {
		try {
			if (isServiceParameterExists(spIn.getAsString("STEP_ACTION_DEF_OID"), spIn.getAsString("SERVICE_PARAM_NAME"), spIn.get("IS_VALIDATION_SERVICE").toBoolean(), spIn.getAsString(PARAM_KEY_OBJID)))
				throw new KSPException(ErrorConstants.CP106_errorCode, "Aksiyon ve Servis Parametre Adı bazında daha önceden tanımlı bir kayıt olmamalıdır.");

			Session session = HibernateUtil.getSession();
			session.update(CommonApprovementMapper.map2ServiceParameterMapping(spIn));
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}

	/**
	 * serviceName : COMMON_APPROVEMENT_DELETE_SERVICE_PARAM_MAPPING_DEFINITION
	 * 
	 * @param spIn
	 * @return returnSP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.COMMON_APPROVEMENT_DELETE_SERVICE_PARAM_MAPPING_DEFINITION)
	public SP deleteServiceParameterMappingDefinition(SP spIn) throws KSPException {
		try {
			CpServiceParamMapping processParameter = HibernateUtil.getSession().get(CpServiceParamMapping.class, spIn.getAsString(PARAM_KEY_OBJID));
			processParameter.setRecordStatus(KSPConstants.STATUS_DELETED);

			Session session = HibernateUtil.getSession();
			session.update(processParameter);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}

	// -------------------------------------------------------------------------------------------------------------------------------------
	// *************************************************************************************************************************************
	// ----------------------------------------------------------------------------- LIST PARAMETER MAPPING DEFINITION ------------------
	/**
	 * serviceName : COMMON_APPROVEMENT_ADD_SEARCH_PARAM_MAPPING_DEFINITION
	 * 
	 * @param spIn
	 * @return returnSP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.COMMON_APPROVEMENT_ADD_SEARCH_PARAM_MAPPING_DEFINITION)
	public SP addSearchParameterMappingDefinition(SP spIn) throws KSPException {
		try {
			if (isSearchParameterExists(spIn.getAsString("STEP_DEF_OID"), spIn.getAsString("PARAMETER_KEY"), spIn.getAsString("PARAMETER_TYPE"), null))
				throw new KSPException(ErrorConstants.CP107_errorCode, "Adım ve Parametre Adı bazında daha önceden tanımlı bir kayıt olmamalıdır.");

			Session session = HibernateUtil.getSession();
			session.save(CommonApprovementMapper.map2SearchParameterMapping(spIn));
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	/**
	 * serviceName : COMMON_APPROVEMENT_UPDATE_SEARCH_PARAM_MAPPING_DEFINITION
	 * 
	 * @param spIn
	 * @return returnSP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.COMMON_APPROVEMENT_UPDATE_SEARCH_PARAM_MAPPING_DEFINITION)
	public SP updateSearchParameterMappingDefinition(SP spIn) throws KSPException {
		try {
			if (isSearchParameterExists(spIn.getAsString("STEP_DEF_OID"), spIn.getAsString("PARAMETER_KEY"), spIn.getAsString("PARAMETER_TYPE"), spIn.getAsString(PARAM_KEY_OBJID)))
				throw new KSPException(ErrorConstants.CP107_errorCode, "Adım ve Parametre Adı bazında daha önceden tanımlı bir kayıt olmamalıdır.");

			Session session = HibernateUtil.getSession();
			session.update(CommonApprovementMapper.map2SearchParameterMapping(spIn));
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	/**
	 * serviceName : COMMON_APPROVEMENT_DELETE_SEARCH_PARAM_MAPPING_DEFINITION
	 * 
	 * @param spIn
	 * @return returnSP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.COMMON_APPROVEMENT_DELETE_SEARCH_PARAM_MAPPING_DEFINITION)
	public SP deleteSearchParameterMappingDefinition(SP spIn) throws KSPException {
		try {
			CpListParamMapping listParameterMapping = HibernateUtil.getSession().get(CpListParamMapping.class, spIn.getAsString(PARAM_KEY_OBJID));
			listParameterMapping.setRecordStatus(KSPConstants.STATUS_DELETED);

			Session session = HibernateUtil.getSession();
			session.update(listParameterMapping);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}

	// -------------------------------------------------------------------------------------------------------------------------------------
	// *************************************************************************************************************************************
	private static boolean isStepDefExists(String processDefOid, String stateDefOid, String stepDefOid) throws KSPException {
		Session session;
		Query<?> query = null;
		try {
			session = HibernateUtil.getSession();

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select 1 from CpStepDefinition stepDefinition");
			queryBuilder.append(" where stepDefinition.processDefinition.objid = :processDefOid");
			queryBuilder.append("   and stepDefinition.stateDefinition.objid = :stateDefOid");
			if (StringUtils.isNotBlank(stepDefOid))
				queryBuilder.append("   and stepDefinition.objid <> :stepDefOid");

			query = session.createQuery(queryBuilder.toString());

			query.setParameter("processDefOid", processDefOid);
			query.setParameter("stateDefOid", stateDefOid);
			if (StringUtils.isNotBlank(stepDefOid))
				query.setParameter("stepDefOid", stepDefOid);

			return query.iterate().hasNext();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return false;
	}

	private static boolean isStepActionDefExists(String currentStepActionOid, String actionName, String stepActionDefOid) throws KSPException {

		try {
			Session session = HibernateUtil.getSession();

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select 1 from CpStepActionDefinition actionDefinition");
			queryBuilder.append(" where actionDefinition.stepDefinition.objid = :currentStepActionOid");
			queryBuilder.append("   and actionDefinition.actionName = :actionName");
			if (StringUtils.isNotBlank(stepActionDefOid))
				queryBuilder.append("   and actionDefinition.objid <> :stepActionDefOid");

			Query<?> query = session.createQuery(queryBuilder.toString());

			query.setParameter("currentStepActionOid", currentStepActionOid);
			query.setParameter("actionName", actionName);
			if (StringUtils.isNotBlank(stepActionDefOid))
				query.setParameter("stepActionDefOid", stepActionDefOid);

			return query.iterate().hasNext();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return false;
	}

	private static boolean isProcessParameterDefExists(String processDefOid, String paramKeyName, String processParameterOid) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select 1 from CpProcessParameter processParameter");
			queryBuilder.append(" where processParameter.processDefinition.objid = :processDefOid");
			queryBuilder.append("   and processParameter.paramKey = :paramKeyName");
			if (StringUtils.isNotBlank(processParameterOid))
				queryBuilder.append("   and processParameter.objid <> :processParameterOid");

			Query<?> query = session.createQuery(queryBuilder.toString());

			query.setParameter("processDefOid", processDefOid);
			query.setParameter("paramKeyName", paramKeyName);
			if (StringUtils.isNotBlank(processParameterOid))
				query.setParameter("processParameterOid", processParameterOid);

			return query.iterate().hasNext();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return false;
	}

	private static boolean isServiceParameterExists(String stepActionDefOid, String serviceParamName, Boolean isValidationService, String serviceParameterOid) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select 1 from CpServiceParamMapping serviceParamMapping");
			queryBuilder.append(" where serviceParamMapping.stepActionDefinition.objid = :stepActionDefOid");
			queryBuilder.append("   and serviceParamMapping.serviceParamName = :serviceParamName");
			queryBuilder.append("   and serviceParamMapping.isValidationService = :isValidationService");
			if (StringUtils.isNotBlank(serviceParameterOid))
				queryBuilder.append("   and serviceParamMapping.objid <> :serviceParameterOid");

			Query<?> query = session.createQuery(queryBuilder.toString());

			query.setParameter("stepActionDefOid", stepActionDefOid);
			query.setParameter("serviceParamName", serviceParamName);
			query.setParameter("isValidationService", isValidationService);
			if (StringUtils.isNotBlank(serviceParameterOid))
				query.setParameter("serviceParameterOid", serviceParameterOid);

			return query.iterate().hasNext();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return false;
	}

	private static boolean isSearchParameterExists(String stepDefOid, String paramKey, String parameterType, String searchParameterOid) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select 1 from CpListParamMapping searchParamMapping");
			queryBuilder.append(" where searchParamMapping.stepDefinition.objid = :stepDefOid");
			queryBuilder.append("   and searchParamMapping.paramKey = :paramKey");
			queryBuilder.append("   and searchParamMapping.inputOutput = :parameterType");
			if (StringUtils.isNotBlank(searchParameterOid))
				queryBuilder.append("   and searchParamMapping.objid <> :searchParameterOid");

			Query<?> query = session.createQuery(queryBuilder.toString());

			query.setParameter("stepDefOid", stepDefOid);
			query.setParameter("paramKey", paramKey);
			query.setParameter("parameterType", parameterType);
			if (StringUtils.isNotBlank(searchParameterOid))
				query.setParameter("searchParameterOid", searchParameterOid);

			return query.iterate().hasNext();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return false;
	}

	@MksService(serviceName = MksServiceEnum.COMMON_PROCESS_CANCEL)
	public SP processCancel(SP spin) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("SELECT E.OBJID , trunc(E.RECEIVED_DATE)+SD.TERMINATION_PERIOD ");
			queryBuilder.append(" FROM CP_PROCESS_ENTRIES E, CP_STEP_DEFINITIONS SD");
			queryBuilder.append(" WHERE E.STEP_DEF_OID = SD.OBJID");
			queryBuilder.append(" AND   SD.TERMINATION_PERIOD != '0' ");
			queryBuilder.append(" AND   E.OP_STAT = 'GR' ");
			queryBuilder.append(" AND   E.RECORD_STATUS = 'A' ");
			queryBuilder.append(" AND   SD.RECORD_STATUS = 'A' ");

			Query<?> query = session.createSQLQuery(queryBuilder.toString());

			List<?> authList = query.list();
			spin.put(KSPConstants.JOB_QUERY_SIZE, authList.size());
			MKKDateTime today = new MKKDateTime(true);

			SP cpProcessEntrySP = new SP();
			cpProcessEntrySP.setServiceName(MksServiceEnum.COMMON_APPROVEMENT_SET_OPSTAT_IP_CP_PROCESS_ENTRY);
			Object[] result;
			for (int i = 0; i < authList.size(); i++) {
				result = (Object[]) authList.get(i);
				String objid = (String) result[0];
				MKKDateTime date = getMkkDateTime(result[1].toString());
				if (MKKDateTimeUtil.isLessThanOrEqualToDate(date, today)) {
					cpProcessEntrySP.put(PARAM_KEY_OBJID, objid);
					ServiceExecuter.execute(cpProcessEntrySP);
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		} 
		return new SP();
	}
	
	@MksService(serviceName = MksServiceEnum.COMMON_APPROVEMENT_SET_OPSTAT_IP_CP_PROCESS_ENTRY)
	public SP setOpStatIpCpProcessEntry(SP spIn) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			CpProcessEntry processEntry = session.get(CpProcessEntry.class, spIn.getAsString(PARAM_KEY_OBJID));
			if (processEntry == null)
				throw new KSPException(ErrorConstants.CP001_errorCode, "İşlem yapılacak kayıt bulunamadı.");

			processEntry.setOpStat(KSPConstants.OP_STAT_IPTAL);
			session.update(processEntry);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}
	
	

	private MKKDateTime getMkkDateTime(String strDate) throws KSPException {
		try {
			return new MKKDateTime(MKKDateTimeUtil.parseOracleDateTimeFormattedString(strDate));
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}
}
