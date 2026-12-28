package tr.com.mkk.ksp.commonprocess.internal.mapper;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.process.orm.DynamicCompAction;
import tr.com.mkk.ksp.common.process.orm.DynamicCompRule;
import tr.com.mkk.ksp.common.process.orm.DynamicComponent;
import tr.com.mkk.ksp.common.process.orm.DynamicPageConfig;
import tr.com.mkk.ksp.common.process.orm.DynamicRemoteService;
import tr.com.mkk.ksp.common.process.orm.DynamicTableColumn;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

public class DynamicComponentMapper {

	public static DynamicPageConfig map2DynamicPageConfig(SP spIn) throws KSPException {
		DynamicPageConfig pageConfig = null;
		try {
			if (spIn.existsAndNotBlank("OBJID"))
				pageConfig = (DynamicPageConfig) HibernateUtil.getSession().get(DynamicPageConfig.class, spIn.getAsString("OBJID"));
			else
				pageConfig = new DynamicPageConfig();

			pageConfig.setPageName(spIn.getAsString("PAGE_NAME"));
			pageConfig.setDescription(spIn.getAsString("DESCRIPTION"));
			pageConfig.setProcessType(spIn.getAsString("PROCESS_TYPE"));
			pageConfig.setConfigClassName(spIn.getAsString("CLASS_NAME"));
			pageConfig.setValidateServiceName(spIn.getAsString("VALIDATION_SERVICE_NAME"));
			pageConfig.setMsgFunctionType(spIn.getAsString("MSG_TYPE"));
			pageConfig.setAddMsgFunction(spIn.getAsString("ADD_MSG_FUNCTION"));
			pageConfig.setUpdateMsgFunction(spIn.getAsString("UPDATE_MSG_FUNCTION"));
			pageConfig.setDeleteMsgFunction(spIn.getAsString("DELETE_MSG_FUNCTION"));
			pageConfig.setSearchMsgFunction(spIn.getAsString("LIST_MSG_FUNCTION"));
			pageConfig.setRefreshRefDataName(spIn.getAsString("REFRESH_REF_DATA_NAME"));
			if (spIn.existsAndNotBlank("MAX_QUERY_COUNT"))
				pageConfig.setMaxQueryCount(spIn.get("MAX_QUERY_COUNT").toInteger());
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return pageConfig;
	}

	public static DynamicComponent map2DynamicComponent(SP spIn) throws KSPException {
		DynamicComponent dynamicComponent = null;
		try {
			if (spIn.existsAndNotBlank("OBJID"))
				dynamicComponent = (DynamicComponent) HibernateUtil.getSession().get(DynamicComponent.class, spIn.getAsString("OBJID"));
			else
				dynamicComponent = new DynamicComponent();

			dynamicComponent.setPageConfig(new DynamicPageConfig(spIn.getAsString("PAGE_CONFIG_OID")));
			dynamicComponent.setComponentType(spIn.getAsString("COMPONENT_TYPE"));
			dynamicComponent.setParameterName(spIn.getAsString("PARAMETER_NAME"));
			dynamicComponent.setLabelText(spIn.getAsString("LABEL_TEXT"));
			dynamicComponent.setLabelBounds(spIn.getAsString("LABEL_BOUNDS"));
			dynamicComponent.setComponentBounds(spIn.getAsString("COMPONENT_BOUNDS"));
			dynamicComponent.setDefaultValue(spIn.getAsString("DEFAULT_VALUE"));
			dynamicComponent.setIsMandatory(spIn.get("IS_MANDATORY").toBoolean());
			dynamicComponent.setReadOnly(spIn.get("IS_READ_ONLY").toBoolean());
			dynamicComponent.setTextUseTrimmed(spIn.get("IS_TEXT_USE_TRIMMED").toBoolean());
			dynamicComponent.setTextFont(spIn.getAsString("TEXT_FONT"));
			dynamicComponent.setTextPattern(spIn.getAsString("TEXT_PATTERN"));
			dynamicComponent.setContentType(spIn.getAsString("TEXT_CONTENT_TYPE"));
			dynamicComponent.setDecimalSeparator(spIn.getAsString("DECIMAL_SEPERATOR"));
			dynamicComponent.setPopupName(spIn.getAsString("POPUP_NAME"));
			dynamicComponent.setPopupInput(spIn.getAsString("POPUP_INPUT"));
			dynamicComponent.setPopupOutput(spIn.getAsString("POPUP_OUTPUT"));
			dynamicComponent.setReferenceDataName(spIn.getAsString("REFERENCE_DATA_NAME"));
			if (spIn.existsAndNotBlank("TEXT_LETTER_CASE"))
				dynamicComponent.setTextLetterCase(spIn.getAsString("TEXT_LETTER_CASE"));
			else
				dynamicComponent.setTextLetterCase("N");

			if (spIn.existsAndNotBlank("TEXT_LIMIT"))
				dynamicComponent.setTextLimit(spIn.get("TEXT_LIMIT").toInteger());
			else
				dynamicComponent.setTextLimit(-1);

			if (spIn.getSize("COMBO_DATA_TABLE") > 0) {
				StringBuilder comboDataBuilder = new StringBuilder();
				for (int i = 0; i < spIn.getSize("COMBO_DATA_TABLE"); i++) {
					comboDataBuilder.append(spIn.get("COMBO_DATA_TABLE", i, "KEY").toString());
					comboDataBuilder.append(":");
					comboDataBuilder.append(spIn.get("COMBO_DATA_TABLE", i, "VALUE").toString());
					comboDataBuilder.append(",");
				}

				dynamicComponent.setComboBoxData(StringUtils.removeEnd(comboDataBuilder.toString(), ","));
			}
			else if (spIn.existsAndNotBlank("COMBO_DATA")) {
				dynamicComponent.setComboBoxData(spIn.getAsString("COMBO_DATA"));
			}

			dynamicComponent.setIsUseLikeSearch(spIn.get("IS_USE_LIKE_SEARCH").toBoolean());
			dynamicComponent.setIsVisible(spIn.get("IS_VISIBLE").toBoolean());
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return dynamicComponent;
	}

	public static DynamicTableColumn map2DynamicTableColumn(SP spIn) throws KSPException {
		DynamicTableColumn tableColumn = null;
		try {
			if (spIn.existsAndNotBlank("OBJID"))
				tableColumn = (DynamicTableColumn) HibernateUtil.getSession().get(DynamicTableColumn.class, spIn.getAsString("OBJID"));
			else
				tableColumn = new DynamicTableColumn();

			tableColumn.setPageConfig(new DynamicPageConfig(spIn.getAsString("PAGE_CONFIG_OID")));
			tableColumn.setColumnComponent(new DynamicComponent(spIn.getAsString("REL_COMPONENT_OID")));
			tableColumn.setColumnName(spIn.getAsString("PARAMETER_NAME"));
			tableColumn.setColumnTitle(spIn.getAsString("COLUMN_HEADER"));
			tableColumn.setIsSearchFilter(spIn.get("IS_SEARCH_FILTER").toBoolean());
			tableColumn.setIsEditable(spIn.get("IS_EDITABLE").toBoolean());
			tableColumn.setIsVisible(spIn.get("IS_VISIBLE").toBoolean());
			if (spIn.existsAndNotBlank("WIDTH"))
				tableColumn.setWidth(spIn.get("WIDTH").toInteger());
			if (spIn.existsAndNotBlank("ORDER_NO"))
				tableColumn.setOrderNo(spIn.get("ORDER_NO").toInteger());
			if (spIn.existsAndNotBlank("SORT_STATE"))
				tableColumn.setSortState(spIn.get("SORT_STATE").toInteger());
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return tableColumn;
	}

	public static DynamicRemoteService map2DynamicRemoteService(SP spIn) throws KSPException {
		DynamicRemoteService remoteService = null;
		try {
			if (spIn.existsAndNotBlank("OBJID"))
				remoteService = (DynamicRemoteService) HibernateUtil.getSession().get(DynamicRemoteService.class, spIn.getAsString("OBJID"));
			else
				remoteService = new DynamicRemoteService();

			remoteService.setServiceName(spIn.getAsString("REMOTE_SERVICE_NAME"));
			remoteService.setServiceInputParameterName(spIn.getAsString("SERVICE_INPUT_PARAM"));
			remoteService.setServiceOutputParameterName(spIn.getAsString("SERVICE_OUTPUT_PARAM"));

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return remoteService;
	}

	public static DynamicCompAction map2DynamicCompAction(SP spIn) throws KSPException {
		DynamicCompAction compAction = null;
		try {
			if (spIn.existsAndNotBlank("OBJID"))
				compAction = (DynamicCompAction) HibernateUtil.getSession().get(DynamicCompAction.class, spIn.getAsString("OBJID"));
			else
				compAction = new DynamicCompAction();

			compAction.setSourceComponent(new DynamicComponent(spIn.getAsString("COMPONENT_DEF_OID")));
			compAction.setActionType(spIn.getAsString("ACTION_TYPE"));
			compAction.setBeanMethod(spIn.getAsString("BEAN_METHOD"));
			compAction.setBeanMethodValue(spIn.getAsString("BEAN_METHOD_VALUE"));
			compAction.setIsWorkingOnLoad(spIn.get("IS_WORKING_ONLOAD").toBoolean());

			if (spIn.existsAndNotBlank("TARGET_COMPONENT_DEF_OID"))
				compAction.setTargetComponent(new DynamicComponent(spIn.getAsString("TARGET_COMPONENT_DEF_OID")));

			if (spIn.existsAndNotBlank("REMOTE_SERVICE_OID"))
				compAction.setRemoteService(new DynamicRemoteService(spIn.getAsString("REMOTE_SERVICE_OID")));

			if (spIn.existsAndNotBlank("RULE_DEF_OID"))
				compAction.setCompRule(new DynamicCompRule(spIn.getAsString("RULE_DEF_OID")));
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return compAction;
	}

	public static DynamicCompRule map2DynamicCompRule(SP spIn) throws KSPException {
		DynamicCompRule compRule = null;
		try {
			if (spIn.existsAndNotBlank("OBJID"))
				compRule = (DynamicCompRule) HibernateUtil.getSession().get(DynamicCompRule.class, spIn.getAsString("OBJID"));
			else
				compRule = new DynamicCompRule();

			compRule.setRuleName(spIn.getAsString("RULE_NAME"));
			compRule.setSourceValue(spIn.getAsString("SOURCE_VALUE"));
			compRule.setTargetValue(spIn.getAsString("TARGET_VALUE"));
			compRule.setOperator(spIn.getAsString("OPERATOR"));

			if (spIn.existsAndNotBlank("SOURCE_SERVICE_NAME"))
				compRule.setSourceRemoteService(new DynamicRemoteService(spIn.getAsString("SOURCE_SERVICE_NAME")));

			if (spIn.existsAndNotBlank("TARGET_SERVICE_NAME"))
				compRule.setTargetRemoteService(new DynamicRemoteService(spIn.getAsString("TARGET_SERVICE_NAME")));
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return compRule;
	}

}