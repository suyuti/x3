package tr.com.mkk.ksp.commonprocess.presentation.aurora;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACTION_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_MSG_FUNCTION;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BEAN_METHOD;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BEAN_METHOD_VALUE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CLASS_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_COLUMN_HEADER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_COMBO_DATA;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_COMBO_DATA_TABLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_COMPONENT_BOUNDS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_COMPONENT_DEFS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_COMPONENT_DEF_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_COMPONENT_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_COMP_RULE_DEFS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DECIMAL_SEPERATOR;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DEFAULT_VALUE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DELETE_MESSAGE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DELETE_MSG_FUNCTION;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DESCRIPTION;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IS_EDITABLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IS_MANDATORY;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IS_READ_ONLY;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IS_RULE_DEF_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IS_SEARCH_FILTER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IS_TEXT_USE_TRIMMED;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IS_USE_LIKE_SEARCH;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IS_VISIBLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IS_WORKING_ONLOAD;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KEY;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LABEL_BOUNDS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LABEL_TEXT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LIST_MSG_FUNCTION;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MAX_QUERY_COUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OPERATOR;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OP_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PAGE_CONFIG_DEFS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PAGE_CONFIG_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PAGE_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PARAMETER_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_POPUP_INPUT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_POPUP_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_POPUP_OUTPUT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PROCESS_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REFERENCE_DATA_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REFRESH_REF_DATA_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REL_COMPONENT_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REMOTE_SERVICE_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REMOTE_SERVICE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RULE_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SELECT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SERVICE_INPUT_PARAM;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SERVICE_OUTPUT_PARAM;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SORT_STATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SOURCE_SERVICE_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SOURCE_VALUE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_STEP_DEF_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TABLE_COLUMN_DEFS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TARGET_COMPONENT_DEF_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TARGET_SERVICE_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TARGET_VALUE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TEXT_CONTENT_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TEXT_FONT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TEXT_LETTER_CASE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TEXT_LIMIT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TEXT_PATTERN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_UPDATE_MSG_FUNCTION;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_VALIDATION_SERVICE_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_VALUE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_WIDTH;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_PAGE_CONFIG_OID;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.accesscontrol.orm.MsgFunction;
import tr.com.mkk.ksp.common.MsgFunctionUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.process.orm.CpStepDefinition;
import tr.com.mkk.ksp.common.process.orm.DynamicCompAction;
import tr.com.mkk.ksp.common.process.orm.DynamicCompRule;
import tr.com.mkk.ksp.common.process.orm.DynamicComponent;
import tr.com.mkk.ksp.common.process.orm.DynamicPageConfig;
import tr.com.mkk.ksp.common.process.orm.DynamicRemoteService;
import tr.com.mkk.ksp.common.process.orm.DynamicTableColumn;
import tr.com.mkk.ksp.commonprocess.internal.CommonProcessConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

public class DynamicComponentDefinitionAU extends AuroraScreenUI {

	private static final String TABLE_PAGE_CONFIG_DEF = "PAGE_CONFIG_DEF_TABLE";
	private static final String TABLE_COMPONENT_DEF = "COMPONENT_DEF_TABLE";
	private static final String TABLE_TABLE_COLUMN_DEF = "TABLE_COLUMN_DEF_TABLE";
	private static final String TABLE_REMOTE_SERVICE_DEF = "TABLE_REMOTE_SERVICE_DEF";
	private static final String TABLE_COMP_ACTION_DEF = "TABLE_COMP_ACTION_DEF";
	private static final String TABLE_COMP_RULE_DEF = "TABLE_COMP_RULE_DEF";
	private static final String PARAMETRE_ADI_GIRILMESI_ZORUNLUDUR = "Parametre Adı girilmesi zorunludur.";
	private static final String ISLEME_DEVAM_EDEBILMEK_ICIK_KAYIT_GIR = "İşleme devam edebilmek için lütfen kayıt seçiniz.";
	private static final String SECMIS_OLDUGUNUZ_KAYITLAR = "Seçmiş olduğunuz kayıtlar";
	private static final String KAYITLARI_DA =" kayıtları da";
	private static final String SILINECEKTIR_ONAYLIYOR_MUSUNUZ =" silinecektir.\nOnaylıyor musunuz?";
	private static final String DINAMIK_BILESEN_AKSIYON ="Dinamik Bileşen Aksiyon";
	
	// MKK_COMMON_LIST_DYNAMIC_PAGE_CONFIG_DEFS
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_COMMON_LIST_DYNAMIC_PAGE_CONFIG_DEFS, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_COMMON_LIST_DYNAMIC_PAGE_CONFIG_DEFS)
	public static CSBag listDynamicPageConfigDefinitions(CSBag inbag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			String pageName = inbag.get(PARAM_KEY_PAGE_NAME).toString();
			String pageDesc = inbag.get("PAGE_DESC").toString();
			String processType = inbag.get(PARAM_KEY_PROCESS_TYPE).toString();

			Session session = HibernateUtil.getSession();
			String queryStr = "select pageConfig from DynamicPageConfig pageConfig where 1=1";
			if (StringUtils.isNotBlank(pageName))
				queryStr += "     and pageConfig.pageName like :pageName";

			if (StringUtils.isNotBlank(pageDesc))
				queryStr += "     and pageConfig.description like :pageDesc";

			if (StringUtils.isNotBlank(processType))
				queryStr += "     and pageConfig.processType like :processType";

			queryStr += " order by pageName asc";

			Query<DynamicPageConfig> query = session.createQuery(queryStr);

			if (StringUtils.isNotBlank(pageName))
				query.setParameter("pageName", "%" + pageName + "%");

			if (StringUtils.isNotBlank(pageDesc))
				query.setParameter("pageDesc", "%" + pageDesc + "%");

			if (StringUtils.isNotBlank(processType))
				query.setParameter("processType", "%" + processType + "%");

			List<DynamicPageConfig> resultList = query.list();
			DynamicPageConfig pageConfig;
			for (int i = 0; i < resultList.size(); i++) {
				pageConfig = resultList.get(i);

				outBag.put(TABLE_PAGE_CONFIG_DEF, i, PARAM_KEY_OBJID, pageConfig.getObjid());
				outBag.put(TABLE_PAGE_CONFIG_DEF, i, PARAM_KEY_PAGE_NAME, pageConfig.getPageName());
				outBag.put(TABLE_PAGE_CONFIG_DEF, i, PARAM_KEY_DESCRIPTION, pageConfig.getDescription());
				outBag.put(TABLE_PAGE_CONFIG_DEF, i, PARAM_KEY_PROCESS_TYPE, pageConfig.getProcessType());
				outBag.put(TABLE_PAGE_CONFIG_DEF, i, PARAM_KEY_CLASS_NAME, pageConfig.getConfigClassName());
				outBag.put(TABLE_PAGE_CONFIG_DEF, i, PARAM_KEY_VALIDATION_SERVICE_NAME, pageConfig.getValidateServiceName());
				outBag.put(TABLE_PAGE_CONFIG_DEF, i, PARAM_KEY_MAX_QUERY_COUNT, pageConfig.getMaxQueryCount());
				outBag.put(TABLE_PAGE_CONFIG_DEF, i, PARAM_KEY_MSG_TYPE, pageConfig.getMsgFunctionType());
				outBag.put(TABLE_PAGE_CONFIG_DEF, i, PARAM_KEY_ADD_MSG_FUNCTION, pageConfig.getAddMsgFunction());
				outBag.put(TABLE_PAGE_CONFIG_DEF, i, PARAM_KEY_UPDATE_MSG_FUNCTION, pageConfig.getUpdateMsgFunction());
				outBag.put(TABLE_PAGE_CONFIG_DEF, i, PARAM_KEY_DELETE_MSG_FUNCTION, pageConfig.getDeleteMsgFunction());
				outBag.put(TABLE_PAGE_CONFIG_DEF, i, PARAM_KEY_LIST_MSG_FUNCTION, pageConfig.getSearchMsgFunction());
				outBag.put(TABLE_PAGE_CONFIG_DEF, i, PARAM_KEY_REFRESH_REF_DATA_NAME, pageConfig.getRefreshRefDataName());
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	// MKK_COMMON_PERFORM_DYNAMIC_PAGE_CONFIG_DEFS
	@AuroraService(serviceName = AuroraServiceEnum.MKK_COMMON_PERFORM_DYNAMIC_PAGE_CONFIG_DEFS)
	public static CSBag performDynamicPageConfigDefinitions(CSBag inbag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			String opType = inbag.get(PARAM_KEY_OP_TYPE).toString();

			// Check any record selected on table, else throw exception
			checkAnyRecordSelected(inbag, TABLE_PAGE_CONFIG_DEF, opType);

			String purpose = null;
			if (KSPConstants.DEFINITION_OP_TYPE_NEW.equals(opType))
				purpose = CommonProcessConstants.PURPOSE_COMMON_ADD_DYNAMIC_PAGE_CONFIG_DEFINITION;
			else if (KSPConstants.DEFINITION_OP_TYPE_UPDATE.equals(opType))
				purpose = CommonProcessConstants.PURPOSE_COMMON_UPDATE_DYNAMIC_PAGE_CONFIG_DEFINITION;
			else if (KSPConstants.DEFINITION_OP_TYPE_DELETE.equals(opType))
				purpose = CommonProcessConstants.PURPOSE_COMMON_DELETE_DYNAMIC_PAGE_CONFIG_DEFINITION;

			SP messageSP = createMessage(inbag, KSPConstants.COMMON_PROCESS, purpose);

			if (KSPConstants.DEFINITION_OP_TYPE_NEW.equals(opType)) {

				if (StringUtils.isBlank(inbag.get(PARAM_KEY_PAGE_NAME).toString()))
					ExceptionHandler.throwCSException("Sayfa Adı girilmesi zorunludur.");

				if (StringUtils.isBlank(inbag.get(PARAM_KEY_DESCRIPTION).toString()))
					ExceptionHandler.throwCSException("Açıklama girilmesi zorunludur.");

				if (StringUtils.isBlank(inbag.get(PARAM_KEY_PROCESS_TYPE).toString()))
					ExceptionHandler.throwCSException("Süreç Tipi girilmesi zorunludur.");

				if (KSPConstants.SYSTEM_DEFINITION.equals(inbag.get(PARAM_KEY_PROCESS_TYPE).toString()) && StringUtils.isBlank(inbag.get(PARAM_KEY_CLASS_NAME).toString()))
					ExceptionHandler.throwCSException("Sınıf Adı girilmesi zorunludur.");

				SP serviceSP = new SP();
				serviceSP.setServiceName(MksServiceEnum.COMMON_ADD_DYNAMIC_PAGE_CONFIG_DEFINITION);

				serviceSP.put(PARAM_KEY_PAGE_NAME, inbag.get(PARAM_KEY_PAGE_NAME).toString());
				serviceSP.put(PARAM_KEY_DESCRIPTION, inbag.get(PARAM_KEY_DESCRIPTION).toString());
				serviceSP.put(PARAM_KEY_PROCESS_TYPE, inbag.get(PARAM_KEY_PROCESS_TYPE).toString());
				serviceSP.put(PARAM_KEY_CLASS_NAME, inbag.get(PARAM_KEY_CLASS_NAME).toString());
				serviceSP.put(PARAM_KEY_VALIDATION_SERVICE_NAME, inbag.get(PARAM_KEY_VALIDATION_SERVICE_NAME).toString());
				serviceSP.put(PARAM_KEY_MAX_QUERY_COUNT, inbag.get(PARAM_KEY_MAX_QUERY_COUNT).toString());
				serviceSP.put(PARAM_KEY_MSG_TYPE, inbag.get(PARAM_KEY_MSG_TYPE).toString());
				serviceSP.put(PARAM_KEY_ADD_MSG_FUNCTION, inbag.get(PARAM_KEY_ADD_MSG_FUNCTION).toString());
				serviceSP.put(PARAM_KEY_UPDATE_MSG_FUNCTION, inbag.get(PARAM_KEY_UPDATE_MSG_FUNCTION).toString());
				serviceSP.put(PARAM_KEY_DELETE_MSG_FUNCTION, inbag.get(PARAM_KEY_DELETE_MSG_FUNCTION).toString());
				serviceSP.put(PARAM_KEY_LIST_MSG_FUNCTION, inbag.get(PARAM_KEY_LIST_MSG_FUNCTION).toString());
				serviceSP.put(PARAM_KEY_REFRESH_REF_DATA_NAME, inbag.get(PARAM_KEY_REFRESH_REF_DATA_NAME).toString());

				ServiceExecuter.executeInNewTx(serviceSP);

				CacheUtil.refreshCache(DynamicPageConfig.class);
			}
			else if (KSPConstants.DEFINITION_OP_TYPE_UPDATE.equals(opType)) {
				SP serviceSP = new SP();
				serviceSP.setServiceName(MksServiceEnum.COMMON_UPDATE_DYNAMIC_PAGE_CONFIG_DEFINITION);

				for (int i = 0; i < inbag.getSize(TABLE_PAGE_CONFIG_DEF); i++) {
					if (inbag.get(TABLE_PAGE_CONFIG_DEF, i, PARAM_KEY_SELECT).toString().equals("1")) {

						if (StringUtils.isBlank(inbag.get(TABLE_PAGE_CONFIG_DEF, i, PARAM_KEY_PAGE_NAME).toString()))
							ExceptionHandler.throwCSException("Sayfa Adı girilmesi zorunludur.");

						if (StringUtils.isBlank(inbag.get(TABLE_PAGE_CONFIG_DEF, i, PARAM_KEY_DESCRIPTION).toString()))
							ExceptionHandler.throwCSException("Açıklama girilmesi zorunludur.");

						if (StringUtils.isBlank(inbag.get(TABLE_PAGE_CONFIG_DEF, i, PARAM_KEY_PROCESS_TYPE).toString()))
							ExceptionHandler.throwCSException("Süreç Tipi girilmesi zorunludur.");

						if (KSPConstants.SYSTEM_DEFINITION.equals(inbag.get(TABLE_PAGE_CONFIG_DEF, i, PARAM_KEY_PROCESS_TYPE).toString()) && StringUtils.isBlank(inbag.get(TABLE_PAGE_CONFIG_DEF, i, PARAM_KEY_CLASS_NAME).toString()))
							ExceptionHandler.throwCSException("Sınıf Adı girilmesi zorunludur.");

						serviceSP.put(PARAM_KEY_OBJID, inbag.get(TABLE_PAGE_CONFIG_DEF, i, PARAM_KEY_OBJID).toString());
						serviceSP.put(PARAM_KEY_PAGE_NAME, inbag.get(TABLE_PAGE_CONFIG_DEF, i, PARAM_KEY_PAGE_NAME).toString());
						serviceSP.put(PARAM_KEY_DESCRIPTION, inbag.get(TABLE_PAGE_CONFIG_DEF, i, PARAM_KEY_DESCRIPTION).toString());
						serviceSP.put(PARAM_KEY_PROCESS_TYPE, inbag.get(TABLE_PAGE_CONFIG_DEF, i, PARAM_KEY_PROCESS_TYPE).toString());
						serviceSP.put(PARAM_KEY_CLASS_NAME, inbag.get(TABLE_PAGE_CONFIG_DEF, i, PARAM_KEY_CLASS_NAME).toString());
						serviceSP.put(PARAM_KEY_VALIDATION_SERVICE_NAME, inbag.get(TABLE_PAGE_CONFIG_DEF, i, PARAM_KEY_VALIDATION_SERVICE_NAME).toString());
						serviceSP.put(PARAM_KEY_MAX_QUERY_COUNT, inbag.get(TABLE_PAGE_CONFIG_DEF, i, PARAM_KEY_MAX_QUERY_COUNT).toString());
						serviceSP.put(PARAM_KEY_MSG_TYPE, inbag.get(TABLE_PAGE_CONFIG_DEF, i, PARAM_KEY_MSG_TYPE).toString());
						serviceSP.put(PARAM_KEY_ADD_MSG_FUNCTION, inbag.get(TABLE_PAGE_CONFIG_DEF, i, PARAM_KEY_ADD_MSG_FUNCTION).toString());
						serviceSP.put(PARAM_KEY_UPDATE_MSG_FUNCTION, inbag.get(TABLE_PAGE_CONFIG_DEF, i, PARAM_KEY_UPDATE_MSG_FUNCTION).toString());
						serviceSP.put(PARAM_KEY_DELETE_MSG_FUNCTION, inbag.get(TABLE_PAGE_CONFIG_DEF, i, PARAM_KEY_DELETE_MSG_FUNCTION).toString());
						serviceSP.put(PARAM_KEY_LIST_MSG_FUNCTION, inbag.get(TABLE_PAGE_CONFIG_DEF, i, PARAM_KEY_LIST_MSG_FUNCTION).toString());
						serviceSP.put(PARAM_KEY_REFRESH_REF_DATA_NAME, inbag.get(TABLE_PAGE_CONFIG_DEF, i, PARAM_KEY_REFRESH_REF_DATA_NAME).toString());

						ServiceExecuter.executeInNewTx(serviceSP);
					}
				}

				CacheUtil.refreshCache(DynamicPageConfig.class);
			}
			else if (KSPConstants.DEFINITION_OP_TYPE_DELETE.equals(opType)) {
				SP serviceSP = new SP();
				serviceSP.setServiceName(MksServiceEnum.COMMON_DELETE_DYNAMIC_PAGE_CONFIG_DEFINITION);
				serviceSP.putAll(messageSP);

				for (int i = 0; i < inbag.getSize(TABLE_PAGE_CONFIG_DEF); i++) {
					if (inbag.get(TABLE_PAGE_CONFIG_DEF, i, PARAM_KEY_SELECT).toBoolean()) {

						serviceSP.put(PARAM_KEY_OBJID, inbag.get(TABLE_PAGE_CONFIG_DEF, i, PARAM_KEY_OBJID).toString());
						ServiceExecuter.executeInNewTx(serviceSP);
					}
				}

				CacheUtil.refreshCacheWithClear(DynamicPageConfig.class, messageSP.getAsStringNotFound(KSPConstants.MESSAGE_PARAM_MESSAGE_OID));
			}

			createSuccessScreenMessage(outBag, messageSP.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_ID));
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	// MKK_COMMON_LIST_DYNAMIC_COMPONENT_DEFS
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_COMMON_LIST_DYNAMIC_COMPONENT_DEFS, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_COMMON_LIST_DYNAMIC_COMPONENT_DEFS)
	public static CSBag listDynamicComponentDefinitions(CSBag inbag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			String pageConfigOid = inbag.get(PARAM_KEY_PAGE_CONFIG_OID).toString();

			Session session = HibernateUtil.getSession();
			String queryStr = "select component from DynamicComponent component";
			if (StringUtils.isNotBlank(pageConfigOid))
				queryStr += " where component.pageConfig.objid = :pageConfigOid";

			queryStr += " order by component.pageConfig.description asc";

			Query<DynamicComponent> query = session.createQuery(queryStr);

			if (StringUtils.isNotBlank(pageConfigOid))
				query.setParameter(QUERY_PARAM_PAGE_CONFIG_OID, pageConfigOid);

			List<DynamicComponent> resultList = query.list();
			DynamicComponent component;
			for (int i = 0; i < resultList.size(); i++) {
				component = resultList.get(i);

				outBag.put(TABLE_COMPONENT_DEF, i, PARAM_KEY_OBJID, component.getObjid());
				outBag.put(TABLE_COMPONENT_DEF, i, PARAM_KEY_PAGE_CONFIG_OID, component.getPageConfig().getObjid());
				outBag.put(TABLE_COMPONENT_DEF, i, PARAM_KEY_PARAMETER_NAME, component.getParameterName());
				outBag.put(TABLE_COMPONENT_DEF, i, PARAM_KEY_LABEL_TEXT, component.getLabelText());
				outBag.put(TABLE_COMPONENT_DEF, i, PARAM_KEY_COMPONENT_BOUNDS, component.getComponentBounds());
				outBag.put(TABLE_COMPONENT_DEF, i, PARAM_KEY_LABEL_BOUNDS, component.getLabelBounds());
				outBag.put(TABLE_COMPONENT_DEF, i, PARAM_KEY_COMPONENT_TYPE, component.getComponentType());
				outBag.put(TABLE_COMPONENT_DEF, i, PARAM_KEY_DECIMAL_SEPERATOR, component.getDecimalSeparator());
				outBag.put(TABLE_COMPONENT_DEF, i, PARAM_KEY_DEFAULT_VALUE, component.getDefaultValue());
				outBag.put(TABLE_COMPONENT_DEF, i, PARAM_KEY_POPUP_NAME, component.getPopupName());
				outBag.put(TABLE_COMPONENT_DEF, i, PARAM_KEY_POPUP_INPUT, component.getPopupInput());
				outBag.put(TABLE_COMPONENT_DEF, i, PARAM_KEY_POPUP_OUTPUT, component.getPopupOutput());
				outBag.put(TABLE_COMPONENT_DEF, i, PARAM_KEY_REFERENCE_DATA_NAME, component.getReferenceDataName());
				outBag.put(TABLE_COMPONENT_DEF, i, PARAM_KEY_TEXT_FONT, component.getTextFont());
				outBag.put(TABLE_COMPONENT_DEF, i, PARAM_KEY_TEXT_LETTER_CASE, component.getTextLetterCase());
				outBag.put(TABLE_COMPONENT_DEF, i, PARAM_KEY_TEXT_PATTERN, component.getTextPattern());
				outBag.put(TABLE_COMPONENT_DEF, i, PARAM_KEY_TEXT_LIMIT, component.getTextLimit());
				outBag.put(TABLE_COMPONENT_DEF, i, PARAM_KEY_TEXT_CONTENT_TYPE, component.getContentType());
				outBag.put(TABLE_COMPONENT_DEF, i, PARAM_KEY_IS_TEXT_USE_TRIMMED, component.getTextUseTrimmed());
				outBag.put(TABLE_COMPONENT_DEF, i, PARAM_KEY_IS_MANDATORY, component.getIsMandatory());
				outBag.put(TABLE_COMPONENT_DEF, i, PARAM_KEY_IS_READ_ONLY, component.getReadOnly());
				outBag.put(TABLE_COMPONENT_DEF, i, PARAM_KEY_COMBO_DATA, component.getComboBoxData());
				outBag.put(TABLE_COMPONENT_DEF, i, PARAM_KEY_IS_USE_LIKE_SEARCH, component.getIsUseLikeSearch());
				outBag.put(TABLE_COMPONENT_DEF, i, PARAM_KEY_IS_VISIBLE, component.getIsVisible());
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	// MKK_COMMON_PERFORM_DYNAMIC_COMPONENT_DEFS
	@AuroraService(serviceName = AuroraServiceEnum.MKK_COMMON_PERFORM_DYNAMIC_COMPONENT_DEFS)
	public static CSBag performDynamicComponentDefinitions(CSBag inbag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			String opType = inbag.get(PARAM_KEY_OP_TYPE).toString();

			// Check any record selected on table, else throw exception
			checkAnyRecordSelected(inbag, TABLE_COMPONENT_DEF, opType);

			String purpose = null;
			if (KSPConstants.DEFINITION_OP_TYPE_NEW.equals(opType))
				purpose = CommonProcessConstants.PURPOSE_COMMON_ADD_DYNAMIC_COMPONENT_DEFINITION;
			else if (KSPConstants.DEFINITION_OP_TYPE_UPDATE.equals(opType))
				purpose = CommonProcessConstants.PURPOSE_COMMON_UPDATE_DYNAMIC_COMPONENT_DEFINITION;
			else if (KSPConstants.DEFINITION_OP_TYPE_DELETE.equals(opType))
				purpose = CommonProcessConstants.PURPOSE_COMMON_DELETE_DYNAMIC_COMPONENT_DEFINITION;

			SP messageSP = createMessage(inbag, KSPConstants.COMMON_PROCESS, purpose);

			if (KSPConstants.DEFINITION_OP_TYPE_NEW.equals(opType)) {

				if (StringUtils.isBlank(inbag.get(PARAM_KEY_PAGE_CONFIG_OID).toString()))
					ExceptionHandler.throwCSException("Konfigürasyon Adı girilmesi zorunludur.");

				if (StringUtils.isBlank(inbag.get(PARAM_KEY_PARAMETER_NAME).toString()))
					ExceptionHandler.throwCSException(PARAMETRE_ADI_GIRILMESI_ZORUNLUDUR);

				if (StringUtils.isBlank(inbag.get(PARAM_KEY_COMPONENT_TYPE).toString()))
					ExceptionHandler.throwCSException("Bileşen Tipi girilmesi zorunludur.");

				SP serviceSP = new SP();
				serviceSP.setServiceName(MksServiceEnum.COMMON_ADD_DYNAMIC_COMPONENT_DEFINITION);

				serviceSP.put(PARAM_KEY_PAGE_CONFIG_OID, inbag.get(PARAM_KEY_PAGE_CONFIG_OID).toString());
				serviceSP.put(PARAM_KEY_PARAMETER_NAME, inbag.get(PARAM_KEY_PARAMETER_NAME).toString());
				serviceSP.put(PARAM_KEY_LABEL_TEXT, inbag.get(PARAM_KEY_LABEL_TEXT).toString());
				serviceSP.put(PARAM_KEY_COMPONENT_BOUNDS, inbag.get(PARAM_KEY_COMPONENT_BOUNDS).toString());
				serviceSP.put(PARAM_KEY_LABEL_BOUNDS, inbag.get(PARAM_KEY_LABEL_BOUNDS).toString());
				serviceSP.put(PARAM_KEY_COMPONENT_TYPE, inbag.get(PARAM_KEY_COMPONENT_TYPE).toString());
				serviceSP.put(PARAM_KEY_DECIMAL_SEPERATOR, inbag.get(PARAM_KEY_DECIMAL_SEPERATOR).toString());
				serviceSP.put(PARAM_KEY_DEFAULT_VALUE, inbag.get(PARAM_KEY_DEFAULT_VALUE).toString());
				serviceSP.put(PARAM_KEY_POPUP_NAME, inbag.get(PARAM_KEY_POPUP_NAME).toString());
				serviceSP.put(PARAM_KEY_POPUP_INPUT, inbag.get(PARAM_KEY_POPUP_INPUT).toString());
				serviceSP.put(PARAM_KEY_POPUP_OUTPUT, inbag.get(PARAM_KEY_POPUP_OUTPUT).toString());
				serviceSP.put(PARAM_KEY_REFERENCE_DATA_NAME, inbag.get(PARAM_KEY_REFERENCE_DATA_NAME).toString());
				serviceSP.put(PARAM_KEY_TEXT_FONT, inbag.get(PARAM_KEY_TEXT_FONT).toString());
				serviceSP.put(PARAM_KEY_TEXT_LETTER_CASE, inbag.get(PARAM_KEY_TEXT_LETTER_CASE).toString());
				serviceSP.put(PARAM_KEY_TEXT_PATTERN, inbag.get(PARAM_KEY_TEXT_PATTERN).toString());
				serviceSP.put(PARAM_KEY_TEXT_LIMIT, inbag.get(PARAM_KEY_TEXT_LIMIT).toString());
				serviceSP.put(PARAM_KEY_TEXT_CONTENT_TYPE, inbag.get(PARAM_KEY_TEXT_CONTENT_TYPE).toString());
				serviceSP.put(PARAM_KEY_IS_TEXT_USE_TRIMMED, inbag.get(PARAM_KEY_IS_TEXT_USE_TRIMMED).toString());
				serviceSP.put(PARAM_KEY_IS_MANDATORY, inbag.get(PARAM_KEY_IS_MANDATORY).toString());
				serviceSP.put(PARAM_KEY_IS_READ_ONLY, inbag.get(PARAM_KEY_IS_READ_ONLY).toString());
				serviceSP.put(PARAM_KEY_IS_USE_LIKE_SEARCH, inbag.get(PARAM_KEY_IS_USE_LIKE_SEARCH).toString());
				serviceSP.put(PARAM_KEY_IS_VISIBLE, inbag.get(PARAM_KEY_IS_VISIBLE).toString());

				if (inbag.getSize(PARAM_KEY_COMBO_DATA_TABLE) > 0) {
					for (int i = 0; i < inbag.getSize(PARAM_KEY_COMBO_DATA_TABLE); i++) {
						serviceSP.put(PARAM_KEY_COMBO_DATA_TABLE, i, PARAM_KEY_KEY  , inbag.get(PARAM_KEY_COMBO_DATA_TABLE, i, 0).toString());
						serviceSP.put(PARAM_KEY_COMBO_DATA_TABLE, i, PARAM_KEY_VALUE, inbag.get(PARAM_KEY_COMBO_DATA_TABLE, i, 1).toString());
					}
				}

				ServiceExecuter.executeInNewTx(serviceSP);

				CacheUtil.refreshCache(DynamicPageConfig.class);
			}
			else if (KSPConstants.DEFINITION_OP_TYPE_UPDATE.equals(opType)) {
				SP serviceSP = new SP();
				serviceSP.setServiceName(MksServiceEnum.COMMON_UPDATE_DYNAMIC_COMPONENT_DEFINITION);

				for (int i = 0; i < inbag.getSize(TABLE_COMPONENT_DEF); i++) {
					if (inbag.get(TABLE_COMPONENT_DEF, i, PARAM_KEY_SELECT).toString().equals("1")) {

						if (StringUtils.isBlank(inbag.get(TABLE_COMPONENT_DEF, i, PARAM_KEY_PAGE_CONFIG_OID).toString()))
							ExceptionHandler.throwCSException("Konfigürasyon Adı girilmesi zorunludur.");

						if (StringUtils.isBlank(inbag.get(TABLE_COMPONENT_DEF, i, PARAM_KEY_PARAMETER_NAME).toString()))
							ExceptionHandler.throwCSException(PARAMETRE_ADI_GIRILMESI_ZORUNLUDUR);

						if (StringUtils.isBlank(inbag.get(TABLE_COMPONENT_DEF, i, PARAM_KEY_COMPONENT_TYPE).toString()))
							ExceptionHandler.throwCSException("Bileşen Tipi girilmesi zorunludur.");

						serviceSP.put(PARAM_KEY_OBJID, inbag.get(TABLE_COMPONENT_DEF, i, PARAM_KEY_OBJID).toString());
						serviceSP.put(PARAM_KEY_PAGE_CONFIG_OID, inbag.get(TABLE_COMPONENT_DEF, i, PARAM_KEY_PAGE_CONFIG_OID).toString());
						serviceSP.put(PARAM_KEY_PARAMETER_NAME, inbag.get(TABLE_COMPONENT_DEF, i, PARAM_KEY_PARAMETER_NAME).toString());
						serviceSP.put(PARAM_KEY_LABEL_TEXT, inbag.get(TABLE_COMPONENT_DEF, i, PARAM_KEY_LABEL_TEXT).toString());
						serviceSP.put(PARAM_KEY_COMPONENT_BOUNDS, inbag.get(TABLE_COMPONENT_DEF, i, PARAM_KEY_COMPONENT_BOUNDS).toString());
						serviceSP.put(PARAM_KEY_LABEL_BOUNDS, inbag.get(TABLE_COMPONENT_DEF, i, PARAM_KEY_LABEL_BOUNDS).toString());
						serviceSP.put(PARAM_KEY_COMPONENT_TYPE, inbag.get(TABLE_COMPONENT_DEF, i, PARAM_KEY_COMPONENT_TYPE).toString());
						serviceSP.put(PARAM_KEY_DECIMAL_SEPERATOR, inbag.get(TABLE_COMPONENT_DEF, i, PARAM_KEY_DECIMAL_SEPERATOR).toString());
						serviceSP.put(PARAM_KEY_DEFAULT_VALUE, inbag.get(TABLE_COMPONENT_DEF, i, PARAM_KEY_DEFAULT_VALUE).toString());
						serviceSP.put(PARAM_KEY_POPUP_NAME, inbag.get(TABLE_COMPONENT_DEF, i, PARAM_KEY_POPUP_NAME).toString());
						serviceSP.put(PARAM_KEY_POPUP_INPUT, inbag.get(TABLE_COMPONENT_DEF, i, PARAM_KEY_POPUP_INPUT).toString());
						serviceSP.put(PARAM_KEY_POPUP_OUTPUT, inbag.get(TABLE_COMPONENT_DEF, i, PARAM_KEY_POPUP_OUTPUT).toString());
						serviceSP.put(PARAM_KEY_REFERENCE_DATA_NAME, inbag.get(TABLE_COMPONENT_DEF, i, PARAM_KEY_REFERENCE_DATA_NAME).toString());
						serviceSP.put(PARAM_KEY_TEXT_FONT, inbag.get(TABLE_COMPONENT_DEF, i, PARAM_KEY_TEXT_FONT).toString());
						serviceSP.put(PARAM_KEY_TEXT_LETTER_CASE, inbag.get(TABLE_COMPONENT_DEF, i, PARAM_KEY_TEXT_LETTER_CASE).toString());
						serviceSP.put(PARAM_KEY_TEXT_PATTERN, inbag.get(TABLE_COMPONENT_DEF, i, PARAM_KEY_TEXT_PATTERN).toString());
						serviceSP.put(PARAM_KEY_TEXT_LIMIT, inbag.get(TABLE_COMPONENT_DEF, i, PARAM_KEY_TEXT_LIMIT).toString());
						serviceSP.put(PARAM_KEY_TEXT_CONTENT_TYPE, inbag.get(TABLE_COMPONENT_DEF, i, PARAM_KEY_TEXT_CONTENT_TYPE).toString());
						serviceSP.put(PARAM_KEY_IS_TEXT_USE_TRIMMED, inbag.get(TABLE_COMPONENT_DEF, i, PARAM_KEY_IS_TEXT_USE_TRIMMED).toString());
						serviceSP.put(PARAM_KEY_IS_MANDATORY, inbag.get(TABLE_COMPONENT_DEF, i, PARAM_KEY_IS_MANDATORY).toString());
						serviceSP.put(PARAM_KEY_IS_READ_ONLY, inbag.get(TABLE_COMPONENT_DEF, i, PARAM_KEY_IS_READ_ONLY).toString());
						serviceSP.put(PARAM_KEY_COMBO_DATA, inbag.get(TABLE_COMPONENT_DEF, i, PARAM_KEY_COMBO_DATA).toString());
						serviceSP.put(PARAM_KEY_IS_USE_LIKE_SEARCH, inbag.get(TABLE_COMPONENT_DEF, i, PARAM_KEY_IS_USE_LIKE_SEARCH).toString());
						serviceSP.put(PARAM_KEY_IS_VISIBLE, inbag.get(TABLE_COMPONENT_DEF, i, PARAM_KEY_IS_VISIBLE).toString());

						ServiceExecuter.executeInNewTx(serviceSP);
					}
				}

				CacheUtil.refreshCache(DynamicPageConfig.class);
			}
			else if (KSPConstants.DEFINITION_OP_TYPE_DELETE.equals(opType)) {
				SP serviceSP = new SP();
				serviceSP.putAll(messageSP);
				serviceSP.setServiceName(MksServiceEnum.COMMON_DELETE_DYNAMIC_COMPONENT_DEFINITION);

				for (int i = 0; i < inbag.getSize(TABLE_COMPONENT_DEF); i++) {
					if (inbag.get(TABLE_COMPONENT_DEF, i, PARAM_KEY_SELECT).toString().equals("1")) {

						serviceSP.put(PARAM_KEY_OBJID, inbag.get(TABLE_COMPONENT_DEF, i, PARAM_KEY_OBJID).toString());
						ServiceExecuter.executeInNewTx(serviceSP);
					}
				}

				CacheUtil.refreshCacheWithClear(DynamicPageConfig.class, messageSP.getAsStringNotFound(KSPConstants.MESSAGE_PARAM_MESSAGE_OID));
			}

			createSuccessScreenMessage(outBag, messageSP.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_ID));
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	// MKK_COMMON_LIST_DYNAMIC_TABLE_COLUMN_DEFS
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_COMMON_LIST_DYNAMIC_TABLE_COLUMN_DEFS, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_COMMON_LIST_DYNAMIC_TABLE_COLUMN_DEFS)
	public static CSBag listDynamicTableColumnDefinitions(CSBag inbag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			String pageConfigOid = inbag.get(PARAM_KEY_PAGE_CONFIG_OID).toString();

			Session session = HibernateUtil.getSession();
			String queryStr = "select tableColumn from DynamicTableColumn tableColumn";
			if (StringUtils.isNotBlank(pageConfigOid))
				queryStr += " where tableColumn.pageConfig.objid = :pageConfigOid";

			queryStr += " order by tableColumn.pageConfig.description asc";

			Query<DynamicTableColumn> query = session.createQuery(queryStr);

			if (StringUtils.isNotBlank(pageConfigOid))
				query.setParameter(QUERY_PARAM_PAGE_CONFIG_OID, pageConfigOid);

			List<DynamicTableColumn> resultList = query.list();
			DynamicTableColumn tableColumn;
			for (int i = 0; i < resultList.size(); i++) {
				tableColumn = resultList.get(i);
				outBag.put(TABLE_TABLE_COLUMN_DEF, i, PARAM_KEY_OBJID, tableColumn.getObjid());
				outBag.put(TABLE_TABLE_COLUMN_DEF, i, PARAM_KEY_PAGE_CONFIG_OID, tableColumn.getPageConfig().getObjid());
				outBag.put(TABLE_TABLE_COLUMN_DEF, i, PARAM_KEY_REL_COMPONENT_OID, tableColumn.getColumnComponent() != null ? tableColumn.getColumnComponent().getObjid() : "");
				outBag.put(TABLE_TABLE_COLUMN_DEF, i, PARAM_KEY_PARAMETER_NAME, tableColumn.getColumnName());
				outBag.put(TABLE_TABLE_COLUMN_DEF, i, PARAM_KEY_COLUMN_HEADER, tableColumn.getColumnTitle());
				outBag.put(TABLE_TABLE_COLUMN_DEF, i, PARAM_KEY_WIDTH, tableColumn.getWidth());
				outBag.put(TABLE_TABLE_COLUMN_DEF, i, PARAM_KEY_ORDER_NO, tableColumn.getOrderNo());
				outBag.put(TABLE_TABLE_COLUMN_DEF, i, PARAM_KEY_SORT_STATE, tableColumn.getSortState());
				outBag.put(TABLE_TABLE_COLUMN_DEF, i, PARAM_KEY_IS_SEARCH_FILTER, tableColumn.getIsSearchFilter());
				outBag.put(TABLE_TABLE_COLUMN_DEF, i, PARAM_KEY_IS_EDITABLE, tableColumn.getIsEditable());
				outBag.put(TABLE_TABLE_COLUMN_DEF, i, PARAM_KEY_IS_VISIBLE, tableColumn.getIsVisible());
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	// MKK_COMMON_PERFORM_DYNAMIC_TABLE_COLUMN_DEFS
	@AuroraService(serviceName = AuroraServiceEnum.MKK_COMMON_PERFORM_DYNAMIC_TABLE_COLUMN_DEFS)
	public static CSBag performDynamicTableColumnDefinitions(CSBag inbag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			String opType = inbag.get(PARAM_KEY_OP_TYPE).toString();

			// Check any record selected on table, else throw exception
			checkAnyRecordSelected(inbag, TABLE_TABLE_COLUMN_DEF, opType);

			String purpose = null;
			if (KSPConstants.DEFINITION_OP_TYPE_NEW.equals(opType))
				purpose = CommonProcessConstants.PURPOSE_COMMON_ADD_DYNAMIC_TABLE_COLUMN_DEFINITION;
			else if (KSPConstants.DEFINITION_OP_TYPE_UPDATE.equals(opType))
				purpose = CommonProcessConstants.PURPOSE_COMMON_UPDATE_DYNAMIC_TABLE_COLUMN_DEFINITION;
			else if (KSPConstants.DEFINITION_OP_TYPE_DELETE.equals(opType))
				purpose = CommonProcessConstants.PURPOSE_COMMON_DELETE_DYNAMIC_TABLE_COLUMN_DEFINITION;

			SP messageSP = createMessage(inbag, KSPConstants.COMMON_PROCESS, purpose);

			if (KSPConstants.DEFINITION_OP_TYPE_NEW.equals(opType)) {

				if (StringUtils.isBlank(inbag.get(PARAM_KEY_PAGE_CONFIG_OID).toString()))
					ExceptionHandler.throwCSException("Konfigürasyon girilmesi zorunludur.");

				if (StringUtils.isBlank(inbag.get(PARAM_KEY_PARAMETER_NAME).toString()))
					ExceptionHandler.throwCSException(PARAMETRE_ADI_GIRILMESI_ZORUNLUDUR);

				if (StringUtils.isBlank(inbag.get(PARAM_KEY_WIDTH).toString()))
					ExceptionHandler.throwCSException("Genişlik girilmesi zorunludur.");

				if (StringUtils.isBlank(inbag.get(PARAM_KEY_ORDER_NO).toString()))
					ExceptionHandler.throwCSException("Sıra No girilmesi zorunludur.");

				SP serviceSP = new SP();
				serviceSP.setServiceName(MksServiceEnum.COMMON_ADD_DYNAMIC_TABLE_COLUMN_DEFINITION);

				serviceSP.put(PARAM_KEY_PAGE_CONFIG_OID, inbag.get(PARAM_KEY_PAGE_CONFIG_OID).toString());
				serviceSP.put(PARAM_KEY_REL_COMPONENT_OID, inbag.get(PARAM_KEY_REL_COMPONENT_OID).toString());
				serviceSP.put(PARAM_KEY_PARAMETER_NAME, inbag.get(PARAM_KEY_PARAMETER_NAME).toString());
				serviceSP.put(PARAM_KEY_COLUMN_HEADER, inbag.get(PARAM_KEY_COLUMN_HEADER).toString());
				serviceSP.put(PARAM_KEY_WIDTH, inbag.get(PARAM_KEY_WIDTH).toString());
				serviceSP.put(PARAM_KEY_ORDER_NO, inbag.get(PARAM_KEY_ORDER_NO).toString());
				serviceSP.put(PARAM_KEY_SORT_STATE, inbag.get(PARAM_KEY_SORT_STATE).toString());
				serviceSP.put(PARAM_KEY_IS_SEARCH_FILTER, inbag.get(PARAM_KEY_IS_SEARCH_FILTER).toString());
				serviceSP.put(PARAM_KEY_IS_EDITABLE, inbag.get(PARAM_KEY_IS_EDITABLE).toString());
				serviceSP.put(PARAM_KEY_IS_VISIBLE, inbag.get(PARAM_KEY_IS_VISIBLE).toString());

				ServiceExecuter.executeInNewTx(serviceSP);

				CacheUtil.refreshCache(DynamicPageConfig.class);
			}
			else if (KSPConstants.DEFINITION_OP_TYPE_UPDATE.equals(opType)) {
				SP serviceSP = new SP();
				serviceSP.setServiceName(MksServiceEnum.COMMON_UPDATE_DYNAMIC_TABLE_COLUMN_DEFINITION);

				for (int i = 0; i < inbag.getSize(TABLE_TABLE_COLUMN_DEF); i++) {
					if (inbag.get(TABLE_TABLE_COLUMN_DEF, i, PARAM_KEY_SELECT).toString().equals("1")) {

						if (StringUtils.isBlank(inbag.get(TABLE_TABLE_COLUMN_DEF, i, PARAM_KEY_PAGE_CONFIG_OID).toString()))
							ExceptionHandler.throwCSException("Konfigürasyon girilmesi zorunludur.");

						if (StringUtils.isBlank(inbag.get(TABLE_TABLE_COLUMN_DEF, i, PARAM_KEY_PARAMETER_NAME).toString()))
							ExceptionHandler.throwCSException(PARAMETRE_ADI_GIRILMESI_ZORUNLUDUR);

						if (StringUtils.isBlank(inbag.get(TABLE_TABLE_COLUMN_DEF, i, PARAM_KEY_WIDTH).toString()))
							ExceptionHandler.throwCSException("Genişlik girilmesi zorunludur.");

						if (StringUtils.isBlank(inbag.get(TABLE_TABLE_COLUMN_DEF, i, PARAM_KEY_ORDER_NO).toString()))
							ExceptionHandler.throwCSException("Sıra No girilmesi zorunludur.");

						serviceSP.put(PARAM_KEY_OBJID, inbag.get(TABLE_TABLE_COLUMN_DEF, i, PARAM_KEY_OBJID).toString());
						serviceSP.put(PARAM_KEY_PAGE_CONFIG_OID, inbag.get(TABLE_TABLE_COLUMN_DEF, i, PARAM_KEY_PAGE_CONFIG_OID).toString());
						serviceSP.put(PARAM_KEY_REL_COMPONENT_OID, inbag.get(TABLE_TABLE_COLUMN_DEF, i, PARAM_KEY_REL_COMPONENT_OID).toString());
						serviceSP.put(PARAM_KEY_PARAMETER_NAME, inbag.get(TABLE_TABLE_COLUMN_DEF, i, PARAM_KEY_PARAMETER_NAME).toString());
						serviceSP.put(PARAM_KEY_COLUMN_HEADER, inbag.get(TABLE_TABLE_COLUMN_DEF, i, PARAM_KEY_COLUMN_HEADER).toString());
						serviceSP.put(PARAM_KEY_WIDTH, inbag.get(TABLE_TABLE_COLUMN_DEF, i, PARAM_KEY_WIDTH).toString());
						serviceSP.put(PARAM_KEY_ORDER_NO, inbag.get(TABLE_TABLE_COLUMN_DEF, i, PARAM_KEY_ORDER_NO).toString());
						serviceSP.put(PARAM_KEY_SORT_STATE, inbag.get(TABLE_TABLE_COLUMN_DEF, i, PARAM_KEY_SORT_STATE).toString());
						serviceSP.put(PARAM_KEY_IS_SEARCH_FILTER, inbag.get(TABLE_TABLE_COLUMN_DEF, i, PARAM_KEY_IS_SEARCH_FILTER).toString());
						serviceSP.put(PARAM_KEY_IS_EDITABLE, inbag.get(TABLE_TABLE_COLUMN_DEF, i, PARAM_KEY_IS_EDITABLE).toString());
						serviceSP.put(PARAM_KEY_IS_VISIBLE, inbag.get(TABLE_TABLE_COLUMN_DEF, i, PARAM_KEY_IS_VISIBLE).toString());

						ServiceExecuter.executeInNewTx(serviceSP);

						CacheUtil.refreshCache(DynamicPageConfig.class);
					}
				}
			}
			else if (KSPConstants.DEFINITION_OP_TYPE_DELETE.equals(opType)) {
				SP serviceSP = new SP();
				serviceSP.setServiceName(MksServiceEnum.COMMON_DELETE_DYNAMIC_TABLE_COLUMN_DEFINITION);

				for (int i = 0; i < inbag.getSize(TABLE_TABLE_COLUMN_DEF); i++) {
					if (inbag.get(TABLE_TABLE_COLUMN_DEF, i, PARAM_KEY_SELECT).toString().equals("1")) {

						serviceSP.put(PARAM_KEY_OBJID, inbag.get(TABLE_TABLE_COLUMN_DEF, i, PARAM_KEY_OBJID).toString());
						ServiceExecuter.executeInNewTx(serviceSP);
					}
				}

				CacheUtil.refreshCacheWithClear(DynamicPageConfig.class, messageSP.getAsStringNotFound(KSPConstants.MESSAGE_PARAM_MESSAGE_OID));
			}

			createSuccessScreenMessage(outBag, messageSP.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_ID));
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	// MKK_COMMON_LIST_DYNAMIC_REMOTE_SERVICE_DEFS
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_COMMON_LIST_DYNAMIC_REMOTE_SERVICE_DEFS, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_COMMON_LIST_DYNAMIC_REMOTE_SERVICE_DEFS)
	public static CSBag listDynamicRemoteServiceDefinitions(CSBag inbag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			String remoteServiceName = inbag.get(PARAM_KEY_REMOTE_SERVICE_NAME).toString();

			Session session = HibernateUtil.getSession();
			String queryStr = "select remoteService from DynamicRemoteService remoteService";
			if (StringUtils.isNotBlank(remoteServiceName))
				queryStr += " where remoteService.serviceName = :serviceName";

			queryStr += " order by remoteService.serviceName asc";

			Query<DynamicRemoteService> query = session.createQuery(queryStr);

			if (StringUtils.isNotBlank(remoteServiceName))
				query.setParameter("serviceName", remoteServiceName);

			List<DynamicRemoteService> resultList = query.list();
			DynamicRemoteService remoteService;
			for (int i = 0; i < resultList.size(); i++) {
				remoteService = resultList.get(i);

				outBag.put(TABLE_REMOTE_SERVICE_DEF, i, PARAM_KEY_OBJID, remoteService.getObjid());
				outBag.put(TABLE_REMOTE_SERVICE_DEF, i, PARAM_KEY_REMOTE_SERVICE_NAME, remoteService.getServiceName());
				outBag.put(TABLE_REMOTE_SERVICE_DEF, i, PARAM_KEY_SERVICE_INPUT_PARAM, remoteService.getServiceInputParameterName());
				outBag.put(TABLE_REMOTE_SERVICE_DEF, i, PARAM_KEY_SERVICE_OUTPUT_PARAM, remoteService.getServiceOutputParameterName());
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	// MKK_COMMON_PERFORM_DYNAMIC_REMOTE_SERVICE_DEFS
	@AuroraService(serviceName = AuroraServiceEnum.MKK_COMMON_PERFORM_DYNAMIC_REMOTE_SERVICE_DEFS)
	public static CSBag performDynamicRemoteServiceDefinitions(CSBag inbag) throws CSException {
		CSBag outBag = new CSBag();

		try {
			String opType = inbag.get(PARAM_KEY_OP_TYPE).toString();

			// Check any record selected on table, else throw exception
			checkAnyRecordSelected(inbag, TABLE_REMOTE_SERVICE_DEF, opType);

			String purpose = null;
			if (KSPConstants.DEFINITION_OP_TYPE_NEW.equals(opType))
				purpose = CommonProcessConstants.PURPOSE_COMMON_ADD_DYNAMIC_REMOTE_SERVICE_DEFINITION;
			else if (KSPConstants.DEFINITION_OP_TYPE_UPDATE.equals(opType))
				purpose = CommonProcessConstants.PURPOSE_COMMON_UPDATE_DYNAMIC_REMOTE_SERVICE_DEFINITION;
			else if (KSPConstants.DEFINITION_OP_TYPE_DELETE.equals(opType))
				purpose = CommonProcessConstants.PURPOSE_COMMON_DELETE_DYNAMIC_REMOTE_SERVICE_DEFINITION;

			SP messageSP = createMessage(inbag, KSPConstants.COMMON_PROCESS, purpose);

			if (KSPConstants.DEFINITION_OP_TYPE_NEW.equals(opType)) {

				if (StringUtils.isBlank(inbag.get(PARAM_KEY_REMOTE_SERVICE_NAME).toString()))
					ExceptionHandler.throwCSException("Service Name girilmesi zorunludur.");

				if (StringUtils.isBlank(inbag.get(PARAM_KEY_SERVICE_INPUT_PARAM).toString()))
					ExceptionHandler.throwCSException("Seris input param girilmesi zorunludur.");

				if (StringUtils.isBlank(inbag.get(PARAM_KEY_SERVICE_OUTPUT_PARAM).toString()))
					ExceptionHandler.throwCSException("Servis output param girilmesi zorunludur.");

				SP serviceSP = new SP();
				serviceSP.setServiceName(MksServiceEnum.COMMON_ADD_DYNAMIC_REMOTE_SERVICE_DEFINITION);

				serviceSP.put(PARAM_KEY_REMOTE_SERVICE_NAME, inbag.get(PARAM_KEY_REMOTE_SERVICE_NAME).toString());
				serviceSP.put(PARAM_KEY_SERVICE_INPUT_PARAM, inbag.get(PARAM_KEY_SERVICE_INPUT_PARAM).toString());
				serviceSP.put(PARAM_KEY_SERVICE_OUTPUT_PARAM, inbag.get(PARAM_KEY_SERVICE_OUTPUT_PARAM).toString());

				ServiceExecuter.executeInNewTx(serviceSP);

				CacheUtil.refreshCache(DynamicPageConfig.class);
			}
			else if (KSPConstants.DEFINITION_OP_TYPE_UPDATE.equals(opType)) {
				SP serviceSP = new SP();
				serviceSP.setServiceName(MksServiceEnum.COMMON_UPDATE_DYNAMIC_REMOTE_SERVICE_DEFINITION);

				for (int i = 0; i < inbag.getSize(TABLE_REMOTE_SERVICE_DEF); i++) {
					if (inbag.get(TABLE_REMOTE_SERVICE_DEF, i, PARAM_KEY_SELECT).toString().equals("1")) {

						if (StringUtils.isBlank(inbag.get(TABLE_REMOTE_SERVICE_DEF, i, PARAM_KEY_REMOTE_SERVICE_NAME).toString()))
							ExceptionHandler.throwCSException("Service Name girilmesi zorunludur.");

						if (StringUtils.isBlank(inbag.get(TABLE_REMOTE_SERVICE_DEF, i, PARAM_KEY_SERVICE_INPUT_PARAM).toString()))
							ExceptionHandler.throwCSException("Seris input param girilmesi zorunludur.");

						if (StringUtils.isBlank(inbag.get(TABLE_REMOTE_SERVICE_DEF, i, PARAM_KEY_SERVICE_OUTPUT_PARAM).toString()))
							ExceptionHandler.throwCSException("Servis output param girilmesi zorunludur.");

						serviceSP.put(PARAM_KEY_OBJID, inbag.get(TABLE_REMOTE_SERVICE_DEF, i, PARAM_KEY_OBJID).toString());
						serviceSP.put(PARAM_KEY_REMOTE_SERVICE_NAME, inbag.get(TABLE_REMOTE_SERVICE_DEF, i, PARAM_KEY_REMOTE_SERVICE_NAME).toString());
						serviceSP.put(PARAM_KEY_SERVICE_INPUT_PARAM, inbag.get(TABLE_REMOTE_SERVICE_DEF, i, PARAM_KEY_SERVICE_INPUT_PARAM).toString());
						serviceSP.put(PARAM_KEY_SERVICE_OUTPUT_PARAM, inbag.get(TABLE_REMOTE_SERVICE_DEF, i, PARAM_KEY_SERVICE_OUTPUT_PARAM).toString());

						ServiceExecuter.executeInNewTx(serviceSP);

						CacheUtil.refreshCache(DynamicPageConfig.class);
					}
				}
			}
			else if (KSPConstants.DEFINITION_OP_TYPE_DELETE.equals(opType)) {
				SP serviceSP = new SP();
				serviceSP.setServiceName(MksServiceEnum.COMMON_DELETE_DYNAMIC_REMOTE_SERVICE_DEFINITION);

				for (int i = 0; i < inbag.getSize(TABLE_REMOTE_SERVICE_DEF); i++) {
					if (inbag.get(TABLE_REMOTE_SERVICE_DEF, i, PARAM_KEY_SELECT).toString().equals("1")) {

						serviceSP.put(PARAM_KEY_OBJID, inbag.get(TABLE_REMOTE_SERVICE_DEF, i, PARAM_KEY_OBJID).toString());
						ServiceExecuter.executeInNewTx(serviceSP);
					}
				}

				CacheUtil.refreshCacheWithClear(DynamicPageConfig.class, messageSP.getAsStringNotFound(KSPConstants.MESSAGE_PARAM_MESSAGE_OID));
			}

			createSuccessScreenMessage(outBag, messageSP.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_ID));
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	// MKK_COMMON_LIST_DYNAMIC_COMP_ACTION_DEFS
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_COMMON_LIST_DYNAMIC_COMP_ACTION_DEFS, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_COMMON_LIST_DYNAMIC_COMP_ACTION_DEFS)
	public static CSBag listDynamicCompActionDefinitions(CSBag inbag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			String componentDefOid = inbag.get(PARAM_KEY_COMPONENT_DEF_OID).toString();

			Session session = HibernateUtil.getSession();
			String queryStr = "select compAction from DynamicCompAction compAction where 1=1";
			if (StringUtils.isNotBlank(componentDefOid))
				queryStr += "     and compAction.sourceComponent.objid = :componentDefOid";

			Query<DynamicCompAction> query = session.createQuery(queryStr);

			if (StringUtils.isNotBlank(componentDefOid))
				query.setParameter("componentDefOid", componentDefOid);

			List<DynamicCompAction> resultList = query.list();
			DynamicCompAction compAction;
			for (int i = 0; i < resultList.size(); i++) {
				compAction = resultList.get(i);

				outBag.put(TABLE_COMP_ACTION_DEF, i, PARAM_KEY_OBJID, compAction.getObjid());
				outBag.put(TABLE_COMP_ACTION_DEF, i, PARAM_KEY_COMPONENT_DEF_OID, compAction.getSourceComponent().getObjid());
				outBag.put(TABLE_COMP_ACTION_DEF, i, PARAM_KEY_ACTION_TYPE, compAction.getActionType());
				outBag.put(TABLE_COMP_ACTION_DEF, i, PARAM_KEY_BEAN_METHOD, compAction.getBeanMethod());
				outBag.put(TABLE_COMP_ACTION_DEF, i, PARAM_KEY_BEAN_METHOD_VALUE, compAction.getBeanMethodValue());
				outBag.put(TABLE_COMP_ACTION_DEF, i, PARAM_KEY_IS_WORKING_ONLOAD, compAction.getIsWorkingOnLoad());

				if (compAction.getCompRule() != null)
					outBag.put(TABLE_COMP_ACTION_DEF, i, PARAM_KEY_IS_RULE_DEF_OID, compAction.getCompRule().getObjid());

				if (compAction.getTargetComponent() != null)
					outBag.put(TABLE_COMP_ACTION_DEF, i, PARAM_KEY_TARGET_COMPONENT_DEF_OID, compAction.getTargetComponent().getObjid());

				if (compAction.getRemoteService() != null)
					outBag.put(TABLE_COMP_ACTION_DEF, i, PARAM_KEY_REMOTE_SERVICE_OID, compAction.getRemoteService().getObjid());
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	// MKK_COMMON_PERFORM_DYNAMIC_COMP_ACTION_DEFS
	@AuroraService(serviceName = AuroraServiceEnum.MKK_COMMON_PERFORM_DYNAMIC_COMP_ACTION_DEFS)
	public static CSBag performDynamicCompActionDefinitions(CSBag inbag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			String opType = inbag.get(PARAM_KEY_OP_TYPE).toString();

			// Check any record selected on table, else throw exception
			checkAnyRecordSelected(inbag, TABLE_COMP_ACTION_DEF, opType);

			String purpose = null;
			if (KSPConstants.DEFINITION_OP_TYPE_NEW.equals(opType))
				purpose = CommonProcessConstants.PURPOSE_COMMON_ADD_DYNAMIC_COMP_ACTION_DEFINITION;
			else if (KSPConstants.DEFINITION_OP_TYPE_UPDATE.equals(opType))
				purpose = CommonProcessConstants.PURPOSE_COMMON_UPDATE_DYNAMIC_COMP_ACTION_DEFINITION;
			else if (KSPConstants.DEFINITION_OP_TYPE_DELETE.equals(opType))
				purpose = CommonProcessConstants.PURPOSE_COMMON_DELETE_DYNAMIC_COMP_ACTION_DEFINITION;

			SP messageSP = createMessage(inbag, KSPConstants.COMMON_PROCESS, purpose);

			if (KSPConstants.DEFINITION_OP_TYPE_NEW.equals(opType)) {

				if (StringUtils.isBlank(inbag.get(PARAM_KEY_COMPONENT_DEF_OID).toString()))
					ExceptionHandler.throwCSException("Bileşen Adı girilmesi zorunludur.");

				if (StringUtils.isBlank(inbag.get(PARAM_KEY_ACTION_TYPE).toString()))
					ExceptionHandler.throwCSException("Aksiyon Tipi girilmesi zorunludur.");

				SP serviceSP = new SP();
				serviceSP.setServiceName(MksServiceEnum.COMMON_ADD_DYNAMIC_COMP_ACTION_DEFINITION);

				serviceSP.put(PARAM_KEY_COMPONENT_DEF_OID, inbag.get(PARAM_KEY_COMPONENT_DEF_OID).toString());
				serviceSP.put(PARAM_KEY_TARGET_COMPONENT_DEF_OID, inbag.get(PARAM_KEY_TARGET_COMPONENT_DEF_OID).toString());
				serviceSP.put(PARAM_KEY_REMOTE_SERVICE_OID, inbag.get(PARAM_KEY_REMOTE_SERVICE_OID).toString());
				serviceSP.put(PARAM_KEY_IS_RULE_DEF_OID, inbag.get(PARAM_KEY_IS_RULE_DEF_OID).toString());
				serviceSP.put(PARAM_KEY_ACTION_TYPE, inbag.get(PARAM_KEY_ACTION_TYPE).toString());
				serviceSP.put(PARAM_KEY_BEAN_METHOD, inbag.get(PARAM_KEY_BEAN_METHOD).toString());
				serviceSP.put(PARAM_KEY_BEAN_METHOD_VALUE, inbag.get(PARAM_KEY_BEAN_METHOD_VALUE).toString());
				serviceSP.put(PARAM_KEY_IS_WORKING_ONLOAD, inbag.get(PARAM_KEY_IS_WORKING_ONLOAD).toBoolean());

				ServiceExecuter.executeInNewTx(serviceSP);

				CacheUtil.refreshCache(DynamicPageConfig.class);
			}
			else if (KSPConstants.DEFINITION_OP_TYPE_UPDATE.equals(opType)) {
				SP serviceSP = new SP();
				serviceSP.setServiceName(MksServiceEnum.COMMON_UPDATE_DYNAMIC_COMP_ACTION_DEFINITION);

				for (int i = 0; i < inbag.getSize(TABLE_COMP_ACTION_DEF); i++) {
					if (inbag.get(TABLE_COMP_ACTION_DEF, i, PARAM_KEY_SELECT).toString().equals("1")) {

						if (StringUtils.isBlank(inbag.get(TABLE_COMP_ACTION_DEF, i, PARAM_KEY_COMPONENT_DEF_OID).toString()))
							ExceptionHandler.throwCSException("Bileşen Adı girilmesi zorunludur.");

						if (StringUtils.isBlank(inbag.get(TABLE_COMP_ACTION_DEF, i, PARAM_KEY_ACTION_TYPE).toString()))
							ExceptionHandler.throwCSException("Aksiyon Tipi girilmesi zorunludur.");

						serviceSP.put(PARAM_KEY_OBJID, inbag.get(TABLE_COMP_ACTION_DEF, i, PARAM_KEY_OBJID).toString());
						serviceSP.put(PARAM_KEY_COMPONENT_DEF_OID, inbag.get(TABLE_COMP_ACTION_DEF, i, PARAM_KEY_COMPONENT_DEF_OID).toString());
						serviceSP.put(PARAM_KEY_TARGET_COMPONENT_DEF_OID, inbag.get(TABLE_COMP_ACTION_DEF, i, PARAM_KEY_TARGET_COMPONENT_DEF_OID).toString());
						serviceSP.put(PARAM_KEY_REMOTE_SERVICE_OID, inbag.get(TABLE_COMP_ACTION_DEF, i, PARAM_KEY_REMOTE_SERVICE_OID).toString());
						serviceSP.put(PARAM_KEY_IS_RULE_DEF_OID, inbag.get(TABLE_COMP_ACTION_DEF, i, PARAM_KEY_IS_RULE_DEF_OID).toString());
						serviceSP.put(PARAM_KEY_ACTION_TYPE, inbag.get(TABLE_COMP_ACTION_DEF, i, PARAM_KEY_ACTION_TYPE).toString());
						serviceSP.put(PARAM_KEY_BEAN_METHOD, inbag.get(TABLE_COMP_ACTION_DEF, i, PARAM_KEY_BEAN_METHOD).toString());
						serviceSP.put(PARAM_KEY_BEAN_METHOD_VALUE, inbag.get(TABLE_COMP_ACTION_DEF, i, PARAM_KEY_BEAN_METHOD_VALUE).toString());
						serviceSP.put(PARAM_KEY_IS_WORKING_ONLOAD, inbag.get(TABLE_COMP_ACTION_DEF, i, PARAM_KEY_IS_WORKING_ONLOAD).toBoolean());

						ServiceExecuter.executeInNewTx(serviceSP);

						CacheUtil.refreshCache(DynamicPageConfig.class);
					}
				}
			}
			else if (KSPConstants.DEFINITION_OP_TYPE_DELETE.equals(opType)) {
				SP serviceSP = new SP();
				serviceSP.setServiceName(MksServiceEnum.COMMON_DELETE_DYNAMIC_COMP_ACTION_DEFINITION);

				for (int i = 0; i < inbag.getSize(TABLE_COMP_ACTION_DEF); i++) {
					if (inbag.get(TABLE_COMP_ACTION_DEF, i, PARAM_KEY_SELECT).toString().equals("1")) {

						serviceSP.put(PARAM_KEY_OBJID, inbag.get(TABLE_COMP_ACTION_DEF, i, PARAM_KEY_OBJID).toString());
						ServiceExecuter.executeInNewTx(serviceSP);
					}
				}

				CacheUtil.refreshCacheWithClear(DynamicPageConfig.class, messageSP.getAsStringNotFound(KSPConstants.MESSAGE_PARAM_MESSAGE_OID));
			}

			createSuccessScreenMessage(outBag, messageSP.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_ID));
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	// MKK_COMMON_LIST_DYNAMIC_COMP_RULE_DEFS
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_COMMON_LIST_DYNAMIC_COMP_RULE_DEFS, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_COMMON_LIST_DYNAMIC_COMP_RULE_DEFS)
	public static CSBag listDynamicCompRuleDefinitions(CSBag inbag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			String ruleName = inbag.get(PARAM_KEY_RULE_NAME).toString();

			Session session = HibernateUtil.getSession();
			String queryStr = "select compRule from DynamicCompRule compRule where 1=1";
			if (StringUtils.isNotBlank(ruleName))
				queryStr += "     and compRule.ruleName like :ruleName";

			Query<DynamicCompRule> query = session.createQuery(queryStr);

			if (StringUtils.isNotBlank(ruleName))
				query.setParameter("ruleName", "%" + ruleName + "%");

			List<DynamicCompRule> resultList = query.list();
			DynamicCompRule compRule;
			for (int i = 0; i < resultList.size(); i++) {
				compRule = resultList.get(i);

				outBag.put(TABLE_COMP_RULE_DEF, i, PARAM_KEY_OBJID, compRule.getObjid());
				outBag.put(TABLE_COMP_RULE_DEF, i, PARAM_KEY_RULE_NAME, compRule.getRuleName());
				outBag.put(TABLE_COMP_RULE_DEF, i, PARAM_KEY_SOURCE_VALUE, compRule.getSourceValue());
				outBag.put(TABLE_COMP_RULE_DEF, i, PARAM_KEY_OPERATOR, compRule.getOperator());
				outBag.put(TABLE_COMP_RULE_DEF, i, PARAM_KEY_TARGET_VALUE, compRule.getTargetValue());

				if (compRule.getSourceRemoteService() != null)
					outBag.put(TABLE_COMP_RULE_DEF, i, PARAM_KEY_SOURCE_SERVICE_NAME, compRule.getSourceRemoteService().getObjid());

				if (compRule.getTargetRemoteService() != null)
					outBag.put(TABLE_COMP_RULE_DEF, i, PARAM_KEY_TARGET_SERVICE_NAME, compRule.getTargetRemoteService().getObjid());
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	// MKK_COMMON_PERFORM_DYNAMIC_COMP_RULE_DEFS
	@AuroraService(serviceName = AuroraServiceEnum.MKK_COMMON_PERFORM_DYNAMIC_COMP_RULE_DEFS)
	public static CSBag performDynamicCompRuleDefinitions(CSBag inbag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			String opType = inbag.get(PARAM_KEY_OP_TYPE).toString();

			// Check any record selected on table, else throw exception
			checkAnyRecordSelected(inbag, TABLE_COMP_RULE_DEF, opType);

			String purpose = null;
			if (KSPConstants.DEFINITION_OP_TYPE_NEW.equals(opType))
				purpose = CommonProcessConstants.PURPOSE_COMMON_ADD_DYNAMIC_COMP_RULE_DEFINITION;
			else if (KSPConstants.DEFINITION_OP_TYPE_UPDATE.equals(opType))
				purpose = CommonProcessConstants.PURPOSE_COMMON_UPDATE_DYNAMIC_COMP_RULE_DEFINITION;
			else if (KSPConstants.DEFINITION_OP_TYPE_DELETE.equals(opType))
				purpose = CommonProcessConstants.PURPOSE_COMMON_DELETE_DYNAMIC_COMP_RULE_DEFINITION;

			SP messageSP = createMessage(inbag, KSPConstants.COMMON_PROCESS, purpose);

			if (KSPConstants.DEFINITION_OP_TYPE_NEW.equals(opType)) {

				if (StringUtils.isBlank(inbag.get(PARAM_KEY_RULE_NAME).toString()))
					ExceptionHandler.throwCSException("Kural Adı girilmesi zorunludur.");

				if (StringUtils.isBlank(inbag.get(PARAM_KEY_SOURCE_VALUE).toString()))
					ExceptionHandler.throwCSException("Kaynak Değeri girilmesi zorunludur.");

				if (StringUtils.isBlank(inbag.get(PARAM_KEY_OPERATOR).toString()))
					ExceptionHandler.throwCSException("Operator girilmesi zorunludur.");

				if (!inbag.get(PARAM_KEY_OPERATOR).toString().equals("ISEMPTY") && StringUtils.isBlank(inbag.get(PARAM_KEY_TARGET_VALUE).toString()))
					ExceptionHandler.throwCSException("Hedef Değeri girilmesi zorunludur.");

				SP serviceSP = new SP();
				serviceSP.setServiceName(MksServiceEnum.COMMON_ADD_DYNAMIC_COMP_RULE_DEFINITION);

				serviceSP.put(PARAM_KEY_RULE_NAME, inbag.get(PARAM_KEY_RULE_NAME).toString());
				serviceSP.put(PARAM_KEY_SOURCE_VALUE, inbag.get(PARAM_KEY_SOURCE_VALUE).toString());
				serviceSP.put(PARAM_KEY_SOURCE_SERVICE_NAME, inbag.get(PARAM_KEY_SOURCE_SERVICE_NAME).toString());
				serviceSP.put(PARAM_KEY_OPERATOR, inbag.get(PARAM_KEY_OPERATOR).toString());
				serviceSP.put(PARAM_KEY_TARGET_VALUE, inbag.get(PARAM_KEY_TARGET_VALUE).toString());
				serviceSP.put(PARAM_KEY_TARGET_SERVICE_NAME, inbag.get(PARAM_KEY_TARGET_SERVICE_NAME).toString());

				ServiceExecuter.executeInNewTx(serviceSP);

				CacheUtil.refreshCache(DynamicPageConfig.class);
			}
			else if (KSPConstants.DEFINITION_OP_TYPE_UPDATE.equals(opType)) {
				SP serviceSP = new SP();
				serviceSP.setServiceName(MksServiceEnum.COMMON_UPDATE_DYNAMIC_COMP_RULE_DEFINITION);

				for (int i = 0; i < inbag.getSize(TABLE_COMP_RULE_DEF); i++) {
					if (inbag.get(TABLE_COMP_RULE_DEF, i, PARAM_KEY_SELECT).toString().equals("1")) {

						if (StringUtils.isBlank(inbag.get(TABLE_COMP_RULE_DEF, i, PARAM_KEY_RULE_NAME).toString()))
							ExceptionHandler.throwCSException("Kural Adı girilmesi zorunludur.");

						if (StringUtils.isBlank(inbag.get(TABLE_COMP_RULE_DEF, i, PARAM_KEY_SOURCE_VALUE).toString()))
							ExceptionHandler.throwCSException("Kaynak Değeri girilmesi zorunludur.");

						if (StringUtils.isBlank(inbag.get(TABLE_COMP_RULE_DEF, i, PARAM_KEY_OPERATOR).toString()))
							ExceptionHandler.throwCSException("Operator girilmesi zorunludur.");

						if (!inbag.get(TABLE_COMP_RULE_DEF, i, PARAM_KEY_OPERATOR).toString().equals("ISEMPTY") && StringUtils.isBlank(inbag.get(TABLE_COMP_RULE_DEF, i, PARAM_KEY_TARGET_VALUE).toString()))
							ExceptionHandler.throwCSException("Hedef Değeri girilmesi zorunludur.");

						serviceSP.put(PARAM_KEY_OBJID, inbag.get(TABLE_COMP_RULE_DEF, i, PARAM_KEY_OBJID).toString());
						serviceSP.put(PARAM_KEY_RULE_NAME, inbag.get(TABLE_COMP_RULE_DEF, i, PARAM_KEY_RULE_NAME).toString());
						serviceSP.put(PARAM_KEY_SOURCE_VALUE, inbag.get(TABLE_COMP_RULE_DEF, i, PARAM_KEY_SOURCE_VALUE).toString());
						serviceSP.put(PARAM_KEY_SOURCE_SERVICE_NAME, inbag.get(TABLE_COMP_RULE_DEF, i, PARAM_KEY_SOURCE_SERVICE_NAME).toString());
						serviceSP.put(PARAM_KEY_OPERATOR, inbag.get(TABLE_COMP_RULE_DEF, i, PARAM_KEY_OPERATOR).toString());
						serviceSP.put(PARAM_KEY_TARGET_VALUE, inbag.get(TABLE_COMP_RULE_DEF, i, PARAM_KEY_TARGET_VALUE).toString());
						serviceSP.put(PARAM_KEY_TARGET_SERVICE_NAME, inbag.get(TABLE_COMP_RULE_DEF, i, PARAM_KEY_TARGET_SERVICE_NAME).toString());

						ServiceExecuter.executeInNewTx(serviceSP);

						CacheUtil.refreshCache(DynamicPageConfig.class);
					}
				}
			}
			else if (KSPConstants.DEFINITION_OP_TYPE_DELETE.equals(opType)) {
				SP serviceSP = new SP();
				serviceSP.setServiceName(MksServiceEnum.COMMON_DELETE_DYNAMIC_COMP_RULE_DEFINITION);

				for (int i = 0; i < inbag.getSize(TABLE_COMP_RULE_DEF); i++) {
					if (inbag.get(TABLE_COMP_RULE_DEF, i, PARAM_KEY_SELECT).toString().equals("1")) {

						serviceSP.put(PARAM_KEY_OBJID, inbag.get(TABLE_COMP_RULE_DEF, i, PARAM_KEY_OBJID).toString());
						ServiceExecuter.executeInNewTx(serviceSP);
					}
				}

				CacheUtil.refreshCacheWithClear(DynamicPageConfig.class, messageSP.getAsStringNotFound(KSPConstants.MESSAGE_PARAM_MESSAGE_OID));
			}

			createSuccessScreenMessage(outBag, messageSP.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_ID));
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_COMMON_IS_DYNAMIC_PAGE_CONFIG_HAS_RELATED_DATA, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_COMMON_IS_DYNAMIC_PAGE_CONFIG_HAS_RELATED_DATA)
	public static CSBag isDynamicPageConfigHasRelatedData(CSBag inbag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			ArrayList<String> pageConfigOIDList = new ArrayList<>();

			for (int i = 0; i < inbag.getSize(TABLE_PAGE_CONFIG_DEF); i++) {
				if (inbag.get(TABLE_PAGE_CONFIG_DEF, i, PARAM_KEY_SELECT).toString().equals("1"))
					pageConfigOIDList.add(inbag.get(TABLE_PAGE_CONFIG_DEF, i, PARAM_KEY_OBJID).toString());
			}

			if (pageConfigOIDList.isEmpty())
				ExceptionHandler.throwCSException(ISLEME_DEVAM_EDEBILMEK_ICIK_KAYIT_GIR);

			StringBuilder deleteMessageBuilder = new StringBuilder();
			deleteMessageBuilder.append(SECMIS_OLDUGUNUZ_KAYITLAR);
			if (!pageConfigOIDList.isEmpty()) {
				Query<String> query;
				Iterator<String> iterator;
				Session session = HibernateUtil.getSession();

				// Check DynamicComponent
				query = session.createQuery("select 1 from DynamicComponent component where pageConfig.objid in ( :pageConfigOIDList ) ");
				query.setParameterList("pageConfigOIDList", pageConfigOIDList);
				iterator = query.iterate();
				if (iterator.hasNext()) {
					deleteMessageBuilder.append(" ile ");
					deleteMessageBuilder.append("Dinamik Komponent");
				}

				// Check DynamicTableColumn
				query = session.createQuery("select 1 from DynamicTableColumn tableColumn where pageConfig.objid in ( :pageConfigOIDList ) ");
				query.setParameterList("pageConfigOIDList", pageConfigOIDList);
				iterator = query.iterate();
				if (iterator.hasNext()) {
					if (deleteMessageBuilder.indexOf("ile") > 0)
						deleteMessageBuilder.append(", ");
					else
						deleteMessageBuilder.append(" ile ");

					deleteMessageBuilder.append("Dinamik Tablo Kolunu");
				}

				if (deleteMessageBuilder.indexOf("ile") > 0)
					deleteMessageBuilder.append(KAYITLARI_DA);

				deleteMessageBuilder.append(SILINECEKTIR_ONAYLIYOR_MUSUNUZ);
			}

			outBag.put(PARAM_KEY_DELETE_MESSAGE, deleteMessageBuilder.toString());
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_COMMON_IS_DYNAMIC_COMP_HAS_RELATED_DATA, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_COMMON_IS_DYNAMIC_COMP_HAS_RELATED_DATA)
	public static CSBag isDynamicComponentHasRelatedData(CSBag inbag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			ArrayList<String> componentOIDList = new ArrayList<>();

			for (int i = 0; i < inbag.getSize(TABLE_COMPONENT_DEF); i++) {
				if (inbag.get(TABLE_COMPONENT_DEF, i, PARAM_KEY_SELECT).toString().equals("1"))
					componentOIDList.add(inbag.get(TABLE_COMPONENT_DEF, i, PARAM_KEY_OBJID).toString());
			}

			if (componentOIDList.isEmpty())
				ExceptionHandler.throwCSException(ISLEME_DEVAM_EDEBILMEK_ICIK_KAYIT_GIR);

			StringBuilder deleteMessageBuilder = new StringBuilder();
			deleteMessageBuilder.append(SECMIS_OLDUGUNUZ_KAYITLAR);
			if (!componentOIDList.isEmpty()) {
				Query<String> query;
				Iterator<String> iterator;
				Session session = HibernateUtil.getSession();

				// Check DynamicTableColumn
				query = session.createQuery("select 1 from DynamicTableColumn tableColumn where columnComponent.objid in ( :componentOIDList ) ");
				query.setParameterList("componentOIDList", componentOIDList);
				iterator = query.iterate();
				if (iterator.hasNext()) {
					deleteMessageBuilder.append(" ile ");
					deleteMessageBuilder.append("Dinamik Tablo Kolunu");
				}

				// Check DynamicCompAction
				query = session.createQuery("select 1 from DynamicCompAction compAction where sourceComponent.objid in ( :componentOIDList ) or targetComponent.objid in ( :componentOIDList )");
				query.setParameterList("componentOIDList", componentOIDList);
				iterator = query.iterate();
				if (iterator.hasNext()) {
					if (deleteMessageBuilder.indexOf("ile") > 0)
						deleteMessageBuilder.append(", ");
					else
						deleteMessageBuilder.append(" ile ");

					deleteMessageBuilder.append(DINAMIK_BILESEN_AKSIYON);
				}

				for (String componentOID : componentOIDList) {
					if (isDynamicCompActionExist(componentOID)) {
						if (deleteMessageBuilder.indexOf("ile") > 0)
							deleteMessageBuilder.append(", ");
						else
							deleteMessageBuilder.append(" ile ");

						deleteMessageBuilder.append("Dinamik Bileşen Kuralı");
						break;
					}
				}

				if (deleteMessageBuilder.indexOf("ile") > 0)
					deleteMessageBuilder.append(KAYITLARI_DA);

				deleteMessageBuilder.append(SILINECEKTIR_ONAYLIYOR_MUSUNUZ);
			}

			outBag.put(PARAM_KEY_DELETE_MESSAGE, deleteMessageBuilder.toString());
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	@SuppressWarnings({ "unchecked" })
	private static boolean isDynamicCompActionExist(String componentOID) throws KSPException {
		Iterator<DynamicCompRule> iterator;
		boolean isDynamicCompActionExist = false;
		try {
			Session session = HibernateUtil.getSession();
			Query<DynamicCompRule> query = session.createQuery("select 1 from DynamicCompRule dynamicCompRule where sourceValue like :componentOID or targetValue like :componentOID");
			query.setParameter("componentOID", "%" + componentOID + "%");
			iterator = query.iterate();
			if (iterator.hasNext()) {
				isDynamicCompActionExist = true;
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return isDynamicCompActionExist;
	}

	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_COMMON_IS_DYNAMIC_COMP_RULE_HAS_RELATED_DATA, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_COMMON_IS_DYNAMIC_COMP_RULE_HAS_RELATED_DATA)
	public static CSBag isDynamicComponentRuleHasRelatedData(CSBag inbag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			ArrayList<String> componentRuleOIDList = new ArrayList<>();

			for (int i = 0; i < inbag.getSize(TABLE_COMP_RULE_DEF); i++) {
				if (inbag.get(TABLE_COMP_RULE_DEF, i, PARAM_KEY_SELECT).toString().equals("1"))
					componentRuleOIDList.add(inbag.get(TABLE_COMP_RULE_DEF, i, PARAM_KEY_OBJID).toString());
			}

			if (componentRuleOIDList.isEmpty())
				ExceptionHandler.throwCSException(ISLEME_DEVAM_EDEBILMEK_ICIK_KAYIT_GIR);

			StringBuilder deleteMessageBuilder = new StringBuilder();
			deleteMessageBuilder.append(SECMIS_OLDUGUNUZ_KAYITLAR);
			if (!componentRuleOIDList.isEmpty()) {
				Query<String> query;
				Iterator<String> iterator;
				Session session = HibernateUtil.getSession();

				// Check DynamicCompAction
				query = session.createQuery("select 1 from DynamicCompAction compAction where compAction.compRule.objid in ( :componentRuleOIDList )");
				query.setParameterList("componentRuleOIDList", componentRuleOIDList);
				iterator = query.iterate();
				if (iterator.hasNext()) {
					deleteMessageBuilder.append(" ile ");
					deleteMessageBuilder.append(DINAMIK_BILESEN_AKSIYON);
				}

				if (deleteMessageBuilder.indexOf("ile") > 0)
					deleteMessageBuilder.append(KAYITLARI_DA);

				deleteMessageBuilder.append(SILINECEKTIR_ONAYLIYOR_MUSUNUZ);
			}

			outBag.put(PARAM_KEY_DELETE_MESSAGE, deleteMessageBuilder.toString());
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_COMMON_IS_DYNAMIC_REMOTE_SERVICE_HAS_RELATED_DATA, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_COMMON_IS_DYNAMIC_REMOTE_SERVICE_HAS_RELATED_DATA)
	public static CSBag isDynamicRemoteServiceHasRelatedData(CSBag inbag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			ArrayList<String> remoteServiceOIDList = new ArrayList<>();

			for (int i = 0; i < inbag.getSize(TABLE_REMOTE_SERVICE_DEF); i++) {
				if (inbag.get(TABLE_REMOTE_SERVICE_DEF, i, PARAM_KEY_SELECT).toString().equals("1"))
					remoteServiceOIDList.add(inbag.get(TABLE_REMOTE_SERVICE_DEF, i, PARAM_KEY_OBJID).toString());
			}

			if (remoteServiceOIDList.isEmpty())
				ExceptionHandler.throwCSException(ISLEME_DEVAM_EDEBILMEK_ICIK_KAYIT_GIR);

			StringBuilder deleteMessageBuilder = new StringBuilder();
			deleteMessageBuilder.append(SECMIS_OLDUGUNUZ_KAYITLAR);
			if (!remoteServiceOIDList.isEmpty()) {
				Query<String> query;
				Iterator<String> iterator;
				Session session = HibernateUtil.getSession();

				// Check DynamicCompAction
				query = session.createQuery("select 1 from DynamicCompAction compAction where compAction.remoteService.objid in ( :remoteServiceOIDList )");
				query.setParameterList("remoteServiceOIDList", remoteServiceOIDList);
				iterator = query.iterate();
				if (iterator.hasNext()) {
					deleteMessageBuilder.append(" ile ");
					deleteMessageBuilder.append(DINAMIK_BILESEN_AKSIYON);
				}

				// Check DynamicCompRule
				query = session.createQuery("select 1 from DynamicCompRule dynamicCompRule "
						+ "where dynamicCompRule.sourceRemoteService.objid in ( :remoteServiceOIDList ) or dynamicCompRule.targetRemoteService.objid in ( :remoteServiceOIDList )");
				query.setParameterList("remoteServiceOIDList", remoteServiceOIDList);
				iterator = query.iterate();
				if (iterator.hasNext()) {
					if (deleteMessageBuilder.indexOf("ile") > 0)
						deleteMessageBuilder.append(", ");
					else
						deleteMessageBuilder.append(" ile ");

					deleteMessageBuilder.append("Dinamik Bileşen Kural");
				}

				if (deleteMessageBuilder.indexOf("ile") > 0)
					deleteMessageBuilder.append(KAYITLARI_DA);

				deleteMessageBuilder.append(SILINECEKTIR_ONAYLIYOR_MUSUNUZ);
			}

			outBag.put(PARAM_KEY_DELETE_MESSAGE, deleteMessageBuilder.toString());
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	// ----------------------------------------------------------------- Combo Data Service ------------------------------------------------------------------
	// MKK_COMMON_GET_MSG_FUNCTIONS_COMBO_DATA_BY_TYPE
	@AuroraService(serviceName = AuroraServiceEnum.MKK_COMMON_GET_MSG_FUNCTIONS_COMBO_DATA_BY_TYPE, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_COMMON_GET_MSG_FUNCTIONS_COMBO_DATA_BY_TYPE)
	public static CSBag getMsgFunctionsByType(CSBag inbag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			String msgType = inbag.get(PARAM_KEY_MSG_TYPE).toString();

			if (StringUtils.isNotBlank(msgType)) {
				List<MsgFunction> msgFunctionList = new MsgFunctionUtil().getMsgFunctionByMsgType(msgType);
				MsgFunction msgFunction;
				for (int i = 0; i < msgFunctionList.size(); i++) {
					msgFunction = msgFunctionList.get(i);
					if (msgFunction != null) {
						outBag.put("MSG_FUNCTIONS", i, 0, msgFunction.getMsgFunction());
						outBag.put("MSG_FUNCTIONS", i, 1, msgFunction.getFunctionDesc());
					}
				}
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	// MKK_COMMON_GET_DYNAMIC_PAGE_CONFIG_COMBO_DATA
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_COMMON_GET_DYNAMIC_PAGE_CONFIG_COMBO_DATA, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_COMMON_GET_DYNAMIC_PAGE_CONFIG_COMBO_DATA)
	public static CSBag getDynamicPageConfigComboData(CSBag inbag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			String processType = "";
			if (inbag.existsBagKey(PARAM_KEY_PROCESS_TYPE))
				processType = inbag.get(PARAM_KEY_PROCESS_TYPE).toString();

			Session session = HibernateUtil.getSession();
			String queryStr = "select pageConfig from DynamicPageConfig pageConfig";
			if (StringUtils.isNotBlank(processType))
				queryStr += " where pageConfig.processType =:processType";

			queryStr += " order by pageConfig.description asc";

			Query<DynamicPageConfig> query = session.createQuery(queryStr);
			if (StringUtils.isNotBlank(processType))
				query.setParameter("processType", processType);

			outBag.put(PARAM_KEY_PAGE_CONFIG_DEFS, 0, 0, "");
			outBag.put(PARAM_KEY_PAGE_CONFIG_DEFS, 0, 1, "");

			List<DynamicPageConfig> pageConfigList = query.list();
			DynamicPageConfig pageConfig;
			for (int i = 0; i < pageConfigList.size(); i++) {
				pageConfig = pageConfigList.get(i);
				if (pageConfig != null) {
					outBag.put(PARAM_KEY_PAGE_CONFIG_DEFS, (i + 1), 0, pageConfig.getObjid());
					outBag.put(PARAM_KEY_PAGE_CONFIG_DEFS, (i + 1), 1, pageConfig.getDescription());
				}
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	// MKK_COMMON_GET_DYNAMIC_COMPONENT_COMBO_DATA
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_COMMON_GET_DYNAMIC_COMPONENT_COMBO_DATA, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_COMMON_GET_DYNAMIC_COMPONENT_COMBO_DATA)
	public static CSBag getDynamicComponentComboData(CSBag inbag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			Session session = HibernateUtil.getSession();

			String pageConfigOid = "";

			if (inbag.existsBagKey(PARAM_KEY_PAGE_CONFIG_OID))
				pageConfigOid = inbag.get(PARAM_KEY_PAGE_CONFIG_OID).toString();

			if (inbag.existsBagKey(PARAM_KEY_STEP_DEF_OID) && StringUtils.isNotBlank(inbag.get(PARAM_KEY_STEP_DEF_OID).toString())) {
				CpStepDefinition stepDef = session.get(CpStepDefinition.class, inbag.get(PARAM_KEY_STEP_DEF_OID).toString());
				if (stepDef != null && stepDef.getPageConfig() != null)
					pageConfigOid = stepDef.getPageConfig().getObjid();
			}

			String queryStr = "select dynamicComponent from DynamicComponent dynamicComponent";

			if (StringUtils.isNotBlank(pageConfigOid)) {
				queryStr += " where dynamicComponent.pageConfig.objid =:pageConfigOid";
				queryStr += " order by dynamicComponent.parameterName asc";
			}
			else {
				queryStr += " order by dynamicComponent.pageConfig.pageName, dynamicComponent.labelText asc";
			}

			Query<DynamicComponent> query = session.createQuery(queryStr);
			if (StringUtils.isNotBlank(pageConfigOid))
				query.setParameter(QUERY_PARAM_PAGE_CONFIG_OID, pageConfigOid);

			outBag.put(PARAM_KEY_COMPONENT_DEFS, 0, 0, "");
			outBag.put(PARAM_KEY_COMPONENT_DEFS, 0, 1, "");

			List<DynamicComponent> dynamicComponentList = query.list();
			DynamicComponent dynamicComponent;
			for (int i = 0; i < dynamicComponentList.size(); i++) {
				dynamicComponent = dynamicComponentList.get(i);
				if (dynamicComponent != null) {
					outBag.put(PARAM_KEY_COMPONENT_DEFS, (i + 1), 0, dynamicComponent.getObjid());
					if (StringUtils.isNotBlank(pageConfigOid))
						outBag.put(PARAM_KEY_COMPONENT_DEFS, (i + 1), 1, (StringUtils.isNotBlank(dynamicComponent.getLabelText()) ? dynamicComponent.getLabelText() : dynamicComponent.getParameterName()));
					else
						outBag.put(PARAM_KEY_COMPONENT_DEFS, (i + 1), 1, dynamicComponent.getPageConfig().getPageName() + " - "
								+ (StringUtils.isNotBlank(dynamicComponent.getLabelText()) ? dynamicComponent.getLabelText() : dynamicComponent.getParameterName()));
				}
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	// MKK_COMMON_GET_DYNAMIC_TABLE_COLUMN_COMBO_DATA
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_COMMON_GET_DYNAMIC_TABLE_COLUMN_COMBO_DATA, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_COMMON_GET_DYNAMIC_TABLE_COLUMN_COMBO_DATA)
	public static CSBag getDynamicTableColumnComboData(CSBag inbag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			Session session = HibernateUtil.getSession();

			String pageConfigOid = "";

			if (inbag.existsBagKey(PARAM_KEY_PAGE_CONFIG_OID))
				pageConfigOid = inbag.get(PARAM_KEY_PAGE_CONFIG_OID).toString();

			if (inbag.existsBagKey(PARAM_KEY_STEP_DEF_OID) && StringUtils.isNotBlank(inbag.get(PARAM_KEY_STEP_DEF_OID).toString())) {
				CpStepDefinition stepDef = session.get(CpStepDefinition.class, inbag.get(PARAM_KEY_STEP_DEF_OID).toString());
				if (stepDef != null && stepDef.getPageConfig() != null)
					pageConfigOid = stepDef.getPageConfig().getObjid();
			}

			String queryStr = "select dynamicTableColumn from DynamicTableColumn dynamicTableColumn";

			if (StringUtils.isNotBlank(pageConfigOid)) {
				queryStr += " where dynamicTableColumn.pageConfig.objid =:pageConfigOid";
				queryStr += " order by dynamicTableColumn.columnName asc";
			}
			else {
				queryStr += " order by dynamicTableColumn.pageConfig.pageName, dynamicTableColumn.columnName asc";
			}

			Query<DynamicTableColumn> query = session.createQuery(queryStr);
			if (StringUtils.isNotBlank(pageConfigOid))
				query.setParameter(QUERY_PARAM_PAGE_CONFIG_OID, pageConfigOid);

			List<DynamicTableColumn> dynamicTableColumnList = query.list();
			DynamicTableColumn dynamicTableColumn;

			outBag.put(PARAM_KEY_TABLE_COLUMN_DEFS, 0, 0, "");
			outBag.put(PARAM_KEY_TABLE_COLUMN_DEFS, 0, 1, "");

			for (int i = 0; i < dynamicTableColumnList.size(); i++) {
				dynamicTableColumn = dynamicTableColumnList.get(i);
				if (dynamicTableColumn != null) {
					outBag.put(PARAM_KEY_TABLE_COLUMN_DEFS, (i + 1), 0, dynamicTableColumn.getObjid());
					if (StringUtils.isNotBlank(pageConfigOid))
						outBag.put(PARAM_KEY_TABLE_COLUMN_DEFS, (i + 1), 1, dynamicTableColumn.getColumnName());
					else
						outBag.put(PARAM_KEY_TABLE_COLUMN_DEFS, (i + 1), 1, dynamicTableColumn.getPageConfig().getPageName() + " - "
								+ (StringUtils.isNotBlank(dynamicTableColumn.getColumnTitle()) ? dynamicTableColumn.getColumnTitle() : dynamicTableColumn.getColumnName()));
				}
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	// MKK_COMMON_GET_DYNAMIC_REMOTE_SERVICE_COMBO_DATA
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_COMMON_GET_DYNAMIC_REMOTE_SERVICE_COMBO_DATA, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_COMMON_GET_DYNAMIC_REMOTE_SERVICE_COMBO_DATA)
	public static CSBag getDynamicRemoteServiceComboData(CSBag inbag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			Session session = HibernateUtil.getSession();
			String queryStr = "select remoteService from DynamicRemoteService remoteService order by remoteService.serviceName asc ";

			Query<DynamicRemoteService> query = session.createQuery(queryStr);
			List<DynamicRemoteService> remoteServiceList = query.list();
			DynamicRemoteService remoteService;
			for (int i = 0; i < remoteServiceList.size(); i++) {
				remoteService = remoteServiceList.get(i);
				if (remoteService != null) {
					outBag.put("REMOTE_SERVICE_DEFS", i, 0, remoteService.getObjid());
					outBag.put("REMOTE_SERVICE_DEFS", i, 1, remoteService.getServiceName());
				}
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	// MKK_COMMON_GET_DYNAMIC_COMP_RULE_COMBO_DATA
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_COMMON_GET_DYNAMIC_COMP_RULE_COMBO_DATA, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_COMMON_GET_DYNAMIC_COMP_RULE_COMBO_DATA)
	public static CSBag getDynamicCompRuleComboData(CSBag inbag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			Session session = HibernateUtil.getSession();
			String queryStr = "select dynamicCompRule from DynamicCompRule dynamicCompRule order by dynamicCompRule.ruleName asc ";

			Query<DynamicCompRule> query = session.createQuery(queryStr);
			List<DynamicCompRule> dynamicCompRuleList = query.list();
			DynamicCompRule dynamicCompRule;

			outBag.put(PARAM_KEY_COMP_RULE_DEFS, 0, 0, "");
			outBag.put(PARAM_KEY_COMP_RULE_DEFS, 0, 1, "");

			for (int i = 0; i < dynamicCompRuleList.size(); i++) {
				dynamicCompRule = dynamicCompRuleList.get(i);
				if (dynamicCompRule != null) {
					outBag.put(PARAM_KEY_COMP_RULE_DEFS, (i + 1), 0, dynamicCompRule.getObjid());
					outBag.put(PARAM_KEY_COMP_RULE_DEFS, (i + 1), 1, dynamicCompRule.getRuleName());
				}
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}
}