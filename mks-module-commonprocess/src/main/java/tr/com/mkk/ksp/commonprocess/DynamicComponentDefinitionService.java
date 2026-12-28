package tr.com.mkk.ksp.commonprocess;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PAGE_CONFIG_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PARAMETER_NAME;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_PAGE_CONFIG_OID;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.process.orm.DynamicCompAction;
import tr.com.mkk.ksp.common.process.orm.DynamicCompRule;
import tr.com.mkk.ksp.common.process.orm.DynamicComponent;
import tr.com.mkk.ksp.common.process.orm.DynamicPageConfig;
import tr.com.mkk.ksp.common.process.orm.DynamicRemoteService;
import tr.com.mkk.ksp.common.process.orm.DynamicTableColumn;
import tr.com.mkk.ksp.commonprocess.internal.mapper.DynamicComponentMapper;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

@Component(name = MksComponent.CommonProcess)
public class DynamicComponentDefinitionService {

	
	
	 private static final String KONFIGURASYON_BULUNMALI = "Konfigürasyon Adı ve Parametre Adı ile daha önceden tanımlanmış kayıt bulunmamalıdır.";
	
	// ---------------------------------- DYNAMIC PAGE CONFIG DEFINITION ----------------------------------
	/**
	 * serviceName : COMMON_ADD_DYNAMIC_PAGE_CONFIG_DEFINITION
	 * 
	 * @param spIn
	 * @return returnSP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.COMMON_ADD_DYNAMIC_PAGE_CONFIG_DEFINITION)
	public SP addDynamicPageConfigDefinition(SP spIn) throws KSPException {
		try {
			if (isDynamicPageConfigExists(spIn.getAsString("PAGE_NAME"), spIn.getAsString("DESCRIPTION"), null))
				throw new KSPException(ErrorConstants.CP110_errorCode, "Sayfa Adı ve Açıklama bazında daha önceden tanımlı bir kayıt olmamalıdır.");

			Session session = HibernateUtil.getSession();
			session.save(DynamicComponentMapper.map2DynamicPageConfig(spIn));
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	/**
	 * serviceName : COMMON_UPDATE_DYNAMIC_PAGE_CONFIG_DEFINITION
	 * 
	 * @param spIn
	 * @return returnSP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.COMMON_UPDATE_DYNAMIC_PAGE_CONFIG_DEFINITION)
	public SP updateDynamicPageConfigDefinition(SP spIn) throws KSPException {
		try {
			if (isDynamicPageConfigExists(spIn.getAsString("PAGE_NAME"), spIn.getAsString("DESCRIPTION"), spIn.getAsString(PARAM_KEY_OBJID)))
				throw new KSPException(ErrorConstants.CP110_errorCode, "Sayfa Adı ve Açıklama bazında daha önceden tanımlı bir kayıt olmamalıdır.");

			Session session = HibernateUtil.getSession();
			session.update(DynamicComponentMapper.map2DynamicPageConfig(spIn));
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	/**
	 * serviceName : COMMON_DELETE_DYNAMIC_PAGE_CONFIG_DEFINITION
	 * 
	 * @param spIn
	 * @return returnSP
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.COMMON_DELETE_DYNAMIC_PAGE_CONFIG_DEFINITION)
	public SP deleteDynamicPageConfigDefinition(SP spIn) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			SP deleteServiceSP = new SP();

			DynamicPageConfig dynamicPageConfig = HibernateUtil.getSession().get(DynamicPageConfig.class, spIn.getAsString(PARAM_KEY_OBJID));
			dynamicPageConfig.setRecordStatus(KSPConstants.STATUS_DELETED);
			session.update(dynamicPageConfig);
			session.flush();

			// Delete DynamicComponent
			Query<DynamicComponent> query = session.createQuery("select dynamicComponent from DynamicComponent dynamicComponent where dynamicComponent.pageConfig = :pageConfig");
			query.setParameter("pageConfig", dynamicPageConfig);
			List<DynamicComponent> dynamicComponentList = query.list();
			if (!dynamicComponentList.isEmpty()) {
				deleteServiceSP.setServiceName(MksServiceEnum.COMMON_DELETE_DYNAMIC_COMPONENT_DEFINITION);
				for (DynamicComponent dynamicComponent : dynamicComponentList) {
					deleteServiceSP.put(PARAM_KEY_OBJID, dynamicComponent.getObjid());
					ServiceExecuter.executeInNewTx(deleteServiceSP);
				}
			}

			// Delete DynamicTableColumn
			Query<DynamicTableColumn> queryTable = session.createQuery("select tableColumn from DynamicTableColumn tableColumn  where tableColumn.pageConfig = :pageConfig");
			queryTable.setParameter("pageConfig", dynamicPageConfig);
			List<DynamicTableColumn> dynamicTableColumnList = queryTable.list();
			if (!dynamicTableColumnList.isEmpty()) {
				deleteServiceSP.setServiceName(MksServiceEnum.COMMON_DELETE_DYNAMIC_TABLE_COLUMN_DEFINITION);
				for (DynamicTableColumn dynamicTableColumn : dynamicTableColumnList) {
					deleteServiceSP.put(PARAM_KEY_OBJID, dynamicTableColumn.getObjid());
					ServiceExecuter.executeInNewTx(deleteServiceSP);
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	// ---------------------------------- DYNAMIC COMPONENT DEFINITION ----------------------------------
	/**
	 * serviceName : COMMON_ADD_DYNAMIC_COMPONENT_DEFINITION
	 * 
	 * @param spIn
	 * @return returnSP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.COMMON_ADD_DYNAMIC_COMPONENT_DEFINITION)
	public SP addDynamicComponentDefinition(SP spIn) throws KSPException {
		try {
			if (isDynamicComponentExists(spIn.getAsString(PARAM_KEY_PAGE_CONFIG_OID), spIn.getAsString(PARAM_KEY_PARAMETER_NAME), null))
				throw new KSPException(ErrorConstants.CP108_errorCode, KONFIGURASYON_BULUNMALI);

			Session session = HibernateUtil.getSession();
			session.save(DynamicComponentMapper.map2DynamicComponent(spIn));
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	/**
	 * serviceName : COMMON_UPDATE_DYNAMIC_COMPONENT_DEFINITION
	 * 
	 * @param spIn
	 * @return returnSP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.COMMON_UPDATE_DYNAMIC_COMPONENT_DEFINITION)
	public SP updateDynamicComponentDefinition(SP spIn) throws KSPException {
		try {
			if (isDynamicComponentExists(spIn.getAsString(PARAM_KEY_PAGE_CONFIG_OID), spIn.getAsString(PARAM_KEY_PARAMETER_NAME), spIn.getAsString(PARAM_KEY_OBJID)))
				throw new KSPException(ErrorConstants.CP108_errorCode, KONFIGURASYON_BULUNMALI);

			Session session = HibernateUtil.getSession();
			session.update(DynamicComponentMapper.map2DynamicComponent(spIn));
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	/**
	 * serviceName : COMMON_DELETE_DYNAMIC_COMPONENT_DEFINITION
	 * 
	 * @param spIn
	 * @return returnSP
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.COMMON_DELETE_DYNAMIC_COMPONENT_DEFINITION)
	public SP deleteDynamicComponentDefinition(SP spIn) throws KSPException {
		try {
			DynamicComponent dynamicComponent = HibernateUtil.getSession().get(DynamicComponent.class, spIn.getAsString(PARAM_KEY_OBJID));
			dynamicComponent.setRecordStatus(KSPConstants.STATUS_DELETED);

			Session session = HibernateUtil.getSession();
			session.update(dynamicComponent);
			session.flush();
			
			// Delete DynamicTableColumn
			SP deleteDynamicTableColumnSP = new SP();
			deleteDynamicTableColumnSP.setServiceName(MksServiceEnum.COMMON_APPROVEMENT_DELETE_AURORA_DYNAMIC_TABLE_COLUMNS);

			Query<DynamicTableColumn> query = session.createQuery("select tableColumn from DynamicTableColumn tableColumn where columnComponent = :dynamicComponent");
			query.setParameter("dynamicComponent", dynamicComponent);
			List<DynamicTableColumn> tableColumnList = query.list();
			for (DynamicTableColumn tableColumn : tableColumnList) {
				deleteDynamicTableColumnSP.put(PARAM_KEY_OBJID, tableColumn.getObjid());
				ServiceExecuter.execute(deleteDynamicTableColumnSP);
			}

			// Delete DynamicCompAction
			SP deleteDynamicCompActionSP = new SP();
			deleteDynamicCompActionSP.setServiceName(MksServiceEnum.COMMON_APPROVEMENT_DELETE_AURORA_DYNAMIC_COMP_ACTIONS);
			
			Query<DynamicCompAction> queryAction = session
			        .createQuery("select compAction from DynamicCompAction compAction where sourceComponent = :dynamicComponent or targetComponent = :dynamicComponent");
			queryAction.setParameter("dynamicComponent", dynamicComponent);
			List<DynamicCompAction> compActionList = queryAction.list();
			for (DynamicCompAction compAction : compActionList) {
				deleteDynamicCompActionSP.put(PARAM_KEY_OBJID, compAction.getObjid());
				ServiceExecuter.execute(deleteDynamicCompActionSP);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	
	
	/**
	 * serviceName : COMMON_APPROVEMENT_DELETE_AURORA_DYNAMIC_TABLE_COLUMNS
	 * 
	 * @param spIn
	 * @return returnSP
	 * @throws KSPException
	 */
 
	@MksService(serviceName = MksServiceEnum.COMMON_APPROVEMENT_DELETE_AURORA_DYNAMIC_TABLE_COLUMNS)
	public SP deleteDynamicTableColumn(SP spIn) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			DynamicTableColumn dynamicTableColumn = HibernateUtil.getSession().get(DynamicTableColumn.class, spIn.getAsString(PARAM_KEY_OBJID));
			dynamicTableColumn.setRecordStatus(KSPConstants.STATUS_DELETED);
			session.update(dynamicTableColumn);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}
	
	
	/**
	 * serviceName : COMMON_APPROVEMENT_DELETE_AURORA_DYNAMIC_COMP_ACTIONS
	 * 
	 * @param spIn
	 * @return returnSP
	 * @throws KSPException
	 */
 
	@MksService(serviceName = MksServiceEnum.COMMON_APPROVEMENT_DELETE_AURORA_DYNAMIC_COMP_ACTIONS)
	public SP deleteDynamicCompAction(SP spIn) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			DynamicCompAction dynamicCompAction = HibernateUtil.getSession().get(DynamicCompAction.class, spIn.getAsString(PARAM_KEY_OBJID));
			dynamicCompAction.setRecordStatus(KSPConstants.STATUS_DELETED);
			session.update(dynamicCompAction);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}
	
	
	// ---------------------------------- DYNAMIC TABLE COLUMN DEFINITION ----------------------------------
	/**
	 * serviceName : COMMON_ADD_DYNAMIC_COMPONENT_DEFINITION
	 * 
	 * @param spIn
	 * @return returnSP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.COMMON_ADD_DYNAMIC_TABLE_COLUMN_DEFINITION)
	public SP addDynamicTableColumnDefinition(SP spIn) throws KSPException {
		try {
			if (isDynamicTableColumnExists(spIn.getAsString(PARAM_KEY_PAGE_CONFIG_OID), spIn.getAsString(PARAM_KEY_PARAMETER_NAME), null))
				throw new KSPException(ErrorConstants.CP109_errorCode, KONFIGURASYON_BULUNMALI);

			Session session = HibernateUtil.getSession();
			session.save(DynamicComponentMapper.map2DynamicTableColumn(spIn));
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	/**
	 * serviceName : COMMON_UPDATE_DYNAMIC_TABLE_COLUMN_DEFINITION
	 * 
	 * @param spIn
	 * @return returnSP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.COMMON_UPDATE_DYNAMIC_TABLE_COLUMN_DEFINITION)
	public SP updateDynamicTableColumnDefinition(SP spIn) throws KSPException {
		try {
			if (isDynamicTableColumnExists(spIn.getAsString(PARAM_KEY_PAGE_CONFIG_OID), spIn.getAsString(PARAM_KEY_PARAMETER_NAME), spIn.getAsString(PARAM_KEY_OBJID)))
				throw new KSPException(ErrorConstants.CP109_errorCode, KONFIGURASYON_BULUNMALI);

			Session session = HibernateUtil.getSession();
			session.update(DynamicComponentMapper.map2DynamicTableColumn(spIn));
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	/**
	 * serviceName : COMMON_DELETE_DYNAMIC_TABLE_COLUMN_DEFINITION
	 * 
	 * @param spIn
	 * @return returnSP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.COMMON_DELETE_DYNAMIC_TABLE_COLUMN_DEFINITION)
	public SP deleteDynamicTableColumnDefinition(SP spIn) throws KSPException {
		try {
			DynamicTableColumn dynamicTableColumn = HibernateUtil.getSession().get(DynamicTableColumn.class, spIn.getAsString(PARAM_KEY_OBJID));
			dynamicTableColumn.setRecordStatus(KSPConstants.STATUS_DELETED);

			Session session = HibernateUtil.getSession();
			session.update(dynamicTableColumn);
			session.flush();
			session.evict(dynamicTableColumn);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	// ---------------------------------- DYNAMIC REMOTE SERVICE DEFINITION ----------------------------------
	/**
	 * serviceName : COMMON_ADD_DYNAMIC_REMOTE_SERVICE_DEFINITION
	 * 
	 * @param spIn
	 * @return returnSP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.COMMON_ADD_DYNAMIC_REMOTE_SERVICE_DEFINITION)
	public SP addDynamicRemoteServiceDefinition(SP spIn) throws KSPException {
		try {
			if (isDynamicRemoteServiceExists(spIn.getAsString("REMOTE_SERVICE_NAME"), null))
				throw new KSPException(ErrorConstants.CP112_errorCode, "Servis Adı ile daha önceden tanımlanmış kayıt bulunmamalıdır.");

			Session session = HibernateUtil.getSession();
			session.save(DynamicComponentMapper.map2DynamicRemoteService(spIn));
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	/**
	 * serviceName : COMMON_UPDATE_DYNAMIC_REMOTE_SERVICE_DEFINITION
	 * 
	 * @param spIn
	 * @return returnSP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.COMMON_UPDATE_DYNAMIC_REMOTE_SERVICE_DEFINITION)
	public SP updateDynamicRemoteServiceDefinition(SP spIn) throws KSPException {
		try {
			if (isDynamicRemoteServiceExists(spIn.getAsString("REMOTE_SERVICE_NAME"), spIn.getAsString(PARAM_KEY_OBJID)))
				throw new KSPException(ErrorConstants.CP112_errorCode, "Servis Adı ile daha önceden tanımlanmış kayıt bulunmamalıdır.");

			Session session = HibernateUtil.getSession();
			session.update(DynamicComponentMapper.map2DynamicRemoteService(spIn));
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	/**
	 * serviceName : COMMON_DELETE_DYNAMIC_REMOTE_SERVICE_DEFINITION
	 * 
	 * @param spIn
	 * @return returnSP
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.COMMON_DELETE_DYNAMIC_REMOTE_SERVICE_DEFINITION)
	public SP deleteDynamicRemoteServiceDefinition(SP spIn) throws KSPException {
		try {
			DynamicRemoteService dynamicRemoteService = HibernateUtil.getSession().get(DynamicRemoteService.class, spIn.getAsString(PARAM_KEY_OBJID));
			dynamicRemoteService.setRecordStatus(KSPConstants.STATUS_DELETED);

			Session session = HibernateUtil.getSession();
			session.update(dynamicRemoteService);
			session.flush();

			SP deleteServiceSP = new SP();

			// Delete DynamicCompAction
			deleteServiceSP.setServiceName(MksServiceEnum.COMMON_DELETE_DYNAMIC_COMP_ACTION_DEFINITION);

			Query<DynamicCompAction> query = session.createQuery("select compAction from DynamicCompAction compAction where compAction.remoteService = :dynamicRemoteService");
			query.setParameter("dynamicRemoteService", dynamicRemoteService);
			List<DynamicCompAction> compActionList = query.list();
			for (DynamicCompAction compAction : compActionList) {
				deleteServiceSP.put(PARAM_KEY_OBJID, compAction.getObjid());
				ServiceExecuter.executeInNewTx(deleteServiceSP);
			}

			// Delete DynamicCompRule
			deleteServiceSP.setServiceName(MksServiceEnum.COMMON_DELETE_DYNAMIC_COMP_RULE_DEFINITION);

			Query<DynamicCompRule> queryRule = session
			        .createQuery("select rule from DynamicCompRule rule where rule.sourceRemoteService = :dynamicRemoteService or rule.targetRemoteService= :dynamicRemoteService");
			queryRule.setParameter("dynamicRemoteService", dynamicRemoteService);
			List<DynamicCompRule> compRuleList = queryRule.list();
			for (DynamicCompRule compRule : compRuleList) {
				deleteServiceSP.put(PARAM_KEY_OBJID, compRule.getObjid());
				ServiceExecuter.executeInNewTx(deleteServiceSP);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	// ---------------------------------- DYNAMIC COMPONENT ACTION DEFINITION ----------------------------------
	/**
	 * serviceName : COMMON_ADD_DYNAMIC_COMP_ACTION_DEFINITION
	 * 
	 * @param spIn
	 * @return returnSP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.COMMON_ADD_DYNAMIC_COMP_ACTION_DEFINITION)
	public SP addDynamicCompActionDefinition(SP spIn) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			session.save(DynamicComponentMapper.map2DynamicCompAction(spIn));
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	/**
	 * serviceName : COMMON_UPDATE_DYNAMIC_COMP_ACTION_DEFINITION
	 * 
	 * @param spIn
	 * @return returnSP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.COMMON_UPDATE_DYNAMIC_COMP_ACTION_DEFINITION)
	public SP updateDynamicCompActionDefinition(SP spIn) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			session.update(DynamicComponentMapper.map2DynamicCompAction(spIn));
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	/**
	 * serviceName : COMMON_DELETE_DYNAMIC_COMP_ACTION_DEFINITION
	 * 
	 * @param spIn
	 * @return returnSP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.COMMON_DELETE_DYNAMIC_COMP_ACTION_DEFINITION)
	public SP deleteDynamicCompActionDefinition(SP spIn) throws KSPException {
		try {
			DynamicCompAction dynamicCompAction = HibernateUtil.getSession().get(DynamicCompAction.class, spIn.getAsString(PARAM_KEY_OBJID));
			dynamicCompAction.setRecordStatus(KSPConstants.STATUS_DELETED);

			Session session = HibernateUtil.getSession();
			session.update(dynamicCompAction);
			session.flush();
			session.evict(dynamicCompAction);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	// ---------------------------------- DYNAMIC COMPONENT RULE DEFINITION ----------------------------------
	/**
	 * serviceName : COMMON_ADD_DYNAMIC_COMP_RULE_DEFINITION
	 * 
	 * @param spIn
	 * @return returnSP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.COMMON_ADD_DYNAMIC_COMP_RULE_DEFINITION)
	public SP addDynamicCompRuleDefinition(SP spIn) throws KSPException {
		try {
			if (isDynamicCompRuleExists(spIn.getAsString("RULE_NAME"), null))
				throw new KSPException(ErrorConstants.CP111_errorCode, "Kural Adı ile daha önceden tanımlanmış kayıt bulunmamalıdır.");

			Session session = HibernateUtil.getSession();
			session.save(DynamicComponentMapper.map2DynamicCompRule(spIn));
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}

	/**
	 * serviceName : COMMON_UPDATE_DYNAMIC_COMP_RULE_DEFINITION
	 * 
	 * @param spIn
	 * @return returnSP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.COMMON_UPDATE_DYNAMIC_COMP_RULE_DEFINITION)
	public SP updateDynamicCompRuleDefinition(SP spIn) throws KSPException {
		try {
			if (isDynamicCompRuleExists(spIn.getAsString("RULE_NAME"), spIn.getAsString(PARAM_KEY_OBJID)))
				throw new KSPException(ErrorConstants.CP111_errorCode, "Kural Adı ile daha önceden tanımlanmış kayıt bulunmamalıdır.");

			Session session = HibernateUtil.getSession();
			session.update(DynamicComponentMapper.map2DynamicCompRule(spIn));
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}

	/**
	 * serviceName : COMMON_DELETE_DYNAMIC_COMP_RULE_DEFINITION
	 * 
	 * @param spIn
	 * @return returnSP
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.COMMON_DELETE_DYNAMIC_COMP_RULE_DEFINITION)
	public SP deleteDynamicCompRuleDefinition(SP spIn) throws KSPException {
		try {
			DynamicCompRule dynamicCompRule = HibernateUtil.getSession().get(DynamicCompRule.class, spIn.getAsString(PARAM_KEY_OBJID));
			dynamicCompRule.setRecordStatus(KSPConstants.STATUS_DELETED);

			Session session = HibernateUtil.getSession();
			session.update(dynamicCompRule);

			SP deleteServiceSP = new SP();
			deleteServiceSP.setServiceName(MksServiceEnum.COMMON_DELETE_DYNAMIC_COMP_ACTION_DEFINITION);

			// Delete DynamicCompAction
			Query<DynamicCompAction> query = session.createQuery("select compAction from DynamicCompAction compAction where compAction.compRule = :dynamicCompRule");
			query.setParameter("dynamicCompRule", dynamicCompRule);
			List<DynamicCompAction> compActionList = query.list();
			for (DynamicCompAction compAction : compActionList) {
				deleteServiceSP.put(PARAM_KEY_OBJID, compAction.getObjid());
				ServiceExecuter.executeInNewTx(deleteServiceSP);
			}

			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	// ---------------------------------------------------- Private --------------------------------------------
	private static boolean isDynamicPageConfigExists(String pageName, String description, String pageConfigOid) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select 1 from DynamicPageConfig pageConfig");
			queryBuilder.append(" where pageConfig.pageName = :pageName");
			queryBuilder.append("   and pageConfig.description = :description");
			if (StringUtils.isNotBlank(pageConfigOid))
				queryBuilder.append("   and pageConfig.objid <> :pageConfigOid");

			Query<?> query = session.createQuery(queryBuilder.toString());

			query.setParameter("pageName", pageName);
			query.setParameter("description", description);
			if (StringUtils.isNotBlank(pageConfigOid))
				query.setParameter("pageConfigOid", pageConfigOid);

			return query.iterate().hasNext();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return false;
	}

	private static boolean isDynamicComponentExists(String pageConfigOid, String parameterName, String componentOid) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select 1 from DynamicComponent dynamicComponent");
			queryBuilder.append(" where dynamicComponent.pageConfig.objid = :pageConfigOid");
			queryBuilder.append("   and dynamicComponent.parameterName = :parameterName");
			if (StringUtils.isNotBlank(componentOid))
				queryBuilder.append("   and dynamicComponent.objid <> :componentOid");

			Query<?> query = session.createQuery(queryBuilder.toString());

			query.setParameter(QUERY_PARAM_PAGE_CONFIG_OID, pageConfigOid);
			query.setParameter("parameterName", parameterName);
			if (StringUtils.isNotBlank(componentOid))
				query.setParameter("componentOid", componentOid);

			return query.iterate().hasNext();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return false;
	}

	private static boolean isDynamicTableColumnExists(String pageConfigOid, String columnName, String tableColumnOid) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select 1 from DynamicTableColumn dynamicTableColumn");
			queryBuilder.append(" where dynamicTableColumn.pageConfig.objid = :pageConfigOid");
			queryBuilder.append("   and dynamicTableColumn.columnName = :columnName");
			if (StringUtils.isNotBlank(tableColumnOid))
				queryBuilder.append("   and dynamicTableColumn.objid <> :tableColumnOid");

			Query<?> query = session.createQuery(queryBuilder.toString());

			query.setParameter(QUERY_PARAM_PAGE_CONFIG_OID, pageConfigOid);
			query.setParameter("columnName", columnName);
			if (StringUtils.isNotBlank(tableColumnOid))
				query.setParameter("tableColumnOid", tableColumnOid);

			return query.iterate().hasNext();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return false;

	}

	private static boolean isDynamicCompRuleExists(String ruleName, String compRuleOid) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select 1 from DynamicCompRule dynamicCompRule");
			queryBuilder.append(" where dynamicCompRule.ruleName = :ruleName");
			if (StringUtils.isNotBlank(compRuleOid))
				queryBuilder.append("   and dynamicCompRule.objid <> :compRuleOid");

			Query<?> query = session.createQuery(queryBuilder.toString());

			query.setParameter("ruleName", ruleName);
			if (StringUtils.isNotBlank(compRuleOid))
				query.setParameter("compRuleOid", compRuleOid);

			return query.iterate().hasNext();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return false;
	}

	private static boolean isDynamicRemoteServiceExists(String serviceName, String remoteServiceOid) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select 1 from DynamicRemoteService remoteService");
			queryBuilder.append(" where remoteService.serviceName = :serviceName");
			if (StringUtils.isNotBlank(remoteServiceOid))
				queryBuilder.append("   and remoteService.objid <> :remoteServiceOid");

			Query<?> query = session.createQuery(queryBuilder.toString());

			query.setParameter("serviceName", serviceName);
			if (StringUtils.isNotBlank(remoteServiceOid))
				query.setParameter("remoteServiceOid", remoteServiceOid);

			return query.iterate().hasNext();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return false;
	}
}