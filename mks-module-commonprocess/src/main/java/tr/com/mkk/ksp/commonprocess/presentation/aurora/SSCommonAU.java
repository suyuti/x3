package tr.com.mkk.ksp.commonprocess.presentation.aurora;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CACHE_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DYNAMIC_PAGE_CONFIG_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_GRID_VALUES;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IS_ENTRY_RECORD_EXISTS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PROCESS_DEF_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SS_CONFIG;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_VALUE;

import java.beans.BeanInfo;
import java.beans.Introspector;
import java.beans.PropertyDescriptor;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.dao.cache.annotation.MksCacheable;
import tr.com.mkk.dao.interfaces.SSCommonDao;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.accesscontrol.orm.MsgFunction;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.orm.Currency;
import tr.com.mkk.ksp.common.process.orm.CpProcessDefinition;
import tr.com.mkk.ksp.common.process.orm.CpProcessParameter;
import tr.com.mkk.ksp.common.process.orm.DynamicComponent;
import tr.com.mkk.ksp.common.process.orm.DynamicPageConfig;
import tr.com.mkk.ksp.common.process.orm.DynamicTableColumn;
import tr.com.mkk.ksp.commonprocess.internal.CommonApprovementUtil;
import tr.com.mkk.ksp.commonprocess.internal.CommonProcessConstants;
import tr.com.mkk.ksp.commonprocess.internal.enums.MKSComponentType;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

public class SSCommonAU extends AuroraScreenUI {

	private static final String OBJID = "Objid";

	@AuroraService(serviceName = AuroraServiceEnum.MKK_COMMON_SS_GET_CONFIG_NAME_LIST)
	public static CSBag getSystemDefinitionConfigNameList(CSBag inbag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			List<DynamicPageConfig> pageConfigList = CacheHelper.getCacheAllListByCacheName(DynamicPageConfig.class);

			boolean isUserAuthorizedForList = false;
			boolean isUserAuthorizedForAdd = false;
			boolean isUserAuthorizedForUpdate = false;
			boolean isUserAuthorizedForDelete = false;

			if (pageConfigList != null) {
				Collections.sort(pageConfigList);

				if (!pageConfigList.isEmpty()) {
					
					String mbrId    = CSSession.getSession().getSessionParameter(KSPConstants.CS_SESSION_PARAM_KEY_CORE_ORGANIZATION_ID).toString();
					String userCode = CSSession.getSession().getSessionParameter(KSPConstants.CS_SESSION_PARAM_KEY_CORE_USER_CODE).toString();

					int i = 0;
					for (DynamicPageConfig dynamicPageConfig : pageConfigList) {
						if (!KSPConstants.SYSTEM_DEFINITION.equals(dynamicPageConfig.getProcessType()) || dynamicPageConfig.getMsgFunctionType() == null)
							continue;

						isUserAuthorizedForList   = CommonApprovementUtil.isUserAuthorized(mbrId, userCode, dynamicPageConfig.getMsgFunctionType(), dynamicPageConfig.getSearchMsgFunction());
						isUserAuthorizedForAdd	  = CommonApprovementUtil.isUserAuthorized(mbrId, userCode, dynamicPageConfig.getMsgFunctionType(), dynamicPageConfig.getAddMsgFunction());
						isUserAuthorizedForUpdate = CommonApprovementUtil.isUserAuthorized(mbrId, userCode, dynamicPageConfig.getMsgFunctionType(), dynamicPageConfig.getUpdateMsgFunction());
						isUserAuthorizedForDelete = CommonApprovementUtil.isUserAuthorized(mbrId, userCode, dynamicPageConfig.getMsgFunctionType(), dynamicPageConfig.getDeleteMsgFunction());

						if (isUserAuthorizedForList || isUserAuthorizedForAdd || isUserAuthorizedForUpdate || isUserAuthorizedForDelete) {
							outBag.put(PARAM_KEY_SS_CONFIG, i, 0, dynamicPageConfig.getObjid());
							outBag.put(PARAM_KEY_SS_CONFIG, i, 1, dynamicPageConfig.getDescription());
							i++;
						}
					}
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwCSException(e);
		}

		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_COMMON_SS_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_COMMON_SS_LIST)
	public static CSBag list(CSBag inbag) throws CSException {
		CSBag outbag = null;
		try {
			DynamicPageConfig pageConfig = CacheHelper.getCacheByOid(inbag.get(PARAM_KEY_DYNAMIC_PAGE_CONFIG_OID).toString(), DynamicPageConfig.class);

			SP spInput = getDynamicPanelValues(PARAM_KEY_GRID_VALUES, inbag);
			if (StringUtils.isNotBlank(pageConfig.getSearchMsgFunction())) {
				// Ortak noktada aynı sender_ref ile mesaj oluşturuldu, yenisi için siliyoruz. Yoksa MF04 hatası alınıyor
				inbag.remove(KSPConstants.MESSAGE_PARAM_SENDER_REFERENCE);
				spInput.putAll(createMessage(inbag, pageConfig.getMsgFunctionType(), pageConfig.getSearchMsgFunction()));
			}

			outbag = list(spInput, pageConfig);

			// Pagination parameters
			setPaginationParams(outbag, "SS_COMMON_PAGE_SIZE", "SS_COMMON_MAX_ROW_COUNT", "SS_COMMON_SELECT_ALL_ALLOWED");
		}
		catch (Exception e) {
			ExceptionHandler.throwCSException(e);
		}

		return outbag;
	}

	// MKK_COMMON_SS_OPERATIONS
	@AuroraService(serviceName = AuroraServiceEnum.MKK_COMMON_SS_OPERATIONS)
	public static CSBag processSystemDefinitionOperations(CSBag inbag) throws CSException {
		CSBag outbag = new CSBag();
		try {
			String processType = inbag.get(KSPConstants.SS_PROCESS_TYPE).toString();
			String pageConfigOid = inbag.get(PARAM_KEY_DYNAMIC_PAGE_CONFIG_OID).toString();

			DynamicPageConfig pageConfig = CacheHelper.getCacheByOid(pageConfigOid, DynamicPageConfig.class);
			CpProcessDefinition processDefinition = CommonApprovementUtil.findProcessDefinitionByName(pageConfig.getPageName());

			SP gridValuesSP;
			SP tableValuesSP;

			SP serviceSP = new SP();
			serviceSP.put(KSPConstants.SS_PROCESS_TYPE, processType);
			serviceSP.put(PARAM_KEY_DYNAMIC_PAGE_CONFIG_OID, pageConfigOid);

			if (processType.equals(KSPConstants.SS_PROCESS_TYPE_INSERT)) {
				gridValuesSP = getDynamicPanelValues(PARAM_KEY_GRID_VALUES, inbag);

				if (StringUtils.isEmpty(pageConfig.getAddMsgFunction()))
					ExceptionHandler.throwCSException("Ekleme işlemi için tanımlı mesaj fonksiyonu bulunmamaktadir !");

				serviceSP.putAll(gridValuesSP);

				checkMandatoryFields(serviceSP, pageConfig, false);

				// Create message
				serviceSP.putAll(createMessage(inbag, pageConfig.getMsgFunctionType(), pageConfig.getAddMsgFunction()));

				// Add grid parameters/values
				serviceSP.setServiceName(MksServiceEnum.SERVICE_SS_COMMON_SAVE_OPERATION);

				if (processDefinition != null) 
					// Approvement Entry
				 	createApprovementEntry(processDefinition, serviceSP, pageConfig, KSPConstants.SS_PROCESS_TYPE_INSERT, 1);	
				else
					// Execute operation service
					ServiceExecuter.executeInNewTx(serviceSP);
			}
			else {
				String purpose = null;
				if (processType.equals(KSPConstants.SS_PROCESS_TYPE_UPDATE)) {
					serviceSP.setServiceName(MksServiceEnum.SERVICE_SS_COMMON_UPDATE_OPERATION);
					purpose = pageConfig.getUpdateMsgFunction();
				}
				else if (processType.equals(KSPConstants.SS_PROCESS_TYPE_DELETE)) {
					serviceSP.setServiceName(MksServiceEnum.SERVICE_SS_COMMON_DELETE_OPERATION);
					purpose = pageConfig.getDeleteMsgFunction();
				}

				if (StringUtils.isEmpty(purpose))
					ExceptionHandler.throwCSException("İşlem için tanımlı mesaj fonksiyonu bulunmamaktadir !");

				// Create message
				serviceSP.putAll(createMessage(inbag, pageConfig.getMsgFunctionType(), purpose));

				// Get table parameters/values
				tableValuesSP = getDynamicTableValues(KSPConstants.SS_TABLE, inbag);

				boolean check = false;
				for (int i = 0; i < tableValuesSP.getSize(KSPConstants.SS_TABLE); i++) {
					if (tableValuesSP.getAsString(KSPConstants.SS_TABLE, i, "select").equals("1")) {
						check = true;

						// Put table row values
						serviceSP.putAll(getRowSP(tableValuesSP, i));

						checkMandatoryFields(serviceSP, pageConfig, true);

						if (processDefinition != null)
							// Approvement Entry
							createApprovementEntry(processDefinition, serviceSP, pageConfig, processType, i);
						else
							// Execute operation service
							ServiceExecuter.executeInNewTx(serviceSP);
					}
				}

				if (!check)
					ExceptionHandler.throwCSException("Güncelleme/Silme işlemi için en az bir kayıt seçili olmalıdır.");
			}

			// Refresh cache
			if (processDefinition == null)
				refreshCache(pageConfig, processType, serviceSP.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID));

			createSuccessScreenMessage(outbag, serviceSP.getAsString("MESSAGE_ID"), outbag.existsBagKey("CORE_MESSAGE") ? outbag.get("CORE_MESSAGE").toString() : null);
		}
		catch (Exception e) {
			handleException(e);
		}

		return outbag;
	}

	public static CSBag list(SP spin, DynamicPageConfig pageConfig) throws CSException {
		CSBag outBag = new CSBag();

		try {
			Class<?> clazz = Class.forName(pageConfig.getConfigClassName());
			BeanInfo info = Introspector.getBeanInfo(clazz);

			List<String> paramList = new ArrayList<>();
			for (DynamicComponent dd : pageConfig.getPanelComponents()) {
				if (spin.existsAndNotBlank(dd.getParameterName()))
					paramList.add(dd.getParameterName());
			}

			String customSQL = "";
			if (SSCommonDao.class.isAssignableFrom(clazz))
				customSQL = ((SSCommonDao) clazz.newInstance()).getCustomSQL(paramList);

			StringBuilder queryBuilder;
			if (StringUtils.isNotBlank(customSQL))
				queryBuilder = new StringBuilder(customSQL);
			else
				queryBuilder = new StringBuilder(String.format("select %s from %s %s where 1 = 1",SSCommonDao.DAO_IDENTIFIER, clazz.getName(), SSCommonDao.DAO_IDENTIFIER));

			String componentType;
			String daoParameterName;
			for (DynamicComponent dd : pageConfig.getPanelComponents()) {
				if (spin.existsAndNotBlank(dd.getParameterName()) && !customSQL.contains(":".concat(dd.getParameterName()))) {
					componentType = dd.getComponentType();
					daoParameterName = StringUtils.replace(dd.getParameterName(), KSPConstants.SS_OBJECT_KEY, ".");

					if (componentType.equals(MKSComponentType.DateBox.toString())) {
						queryBuilder.append(" and trunc( ");
						queryBuilder.append(SSCommonDao.DAO_IDENTIFIER);
						queryBuilder.append(".");
						queryBuilder.append(daoParameterName);
						queryBuilder.append(") = :");
						queryBuilder.append(dd.getParameterName());
					}
					else if (!componentType.equals(MKSComponentType.CurrencyBox.toString())
					        || (componentType.equals(MKSComponentType.CurrencyBox.toString()) && spin.get(dd.getParameterName()).toBigDecimal().compareTo(BigDecimal.ZERO) > 0)
					                && !(componentType.equals(MKSComponentType.CheckBox.toString()) && spin.get(dd.getParameterName()).toString().equals("0"))) {

						queryBuilder.append(" and ");

						Class<?> propertyType = getPropertyType(info, daoParameterName);
						if (propertyType == null)
							queryBuilder.append("TO_CHAR(");

						queryBuilder.append(SSCommonDao.DAO_IDENTIFIER);
						queryBuilder.append(".");

						queryBuilder.append(daoParameterName);

						if (propertyType == null)
							queryBuilder.append(")");

						if (Boolean.TRUE.equals(dd.getIsUseLikeSearch())) {
							if (getPropertyType(info, daoParameterName) != String.class)
								ExceptionHandler.throwCSException("Karakter türünde olmayan alanlar için like ile arama yapılamaz! Parametre Adı : " + daoParameterName);

							queryBuilder.append(" like ");
						}
						else
							queryBuilder.append(" = ");

						queryBuilder.append(" :");
						queryBuilder.append(dd.getParameterName());

					}
				}
			}

			queryBuilder.append(" order by ");

			for (DynamicTableColumn dc : pageConfig.getTableColumns()) {
				if (dc.getSortState() == 1)
					queryBuilder.append(StringUtils.removeEnd(StringUtils.replace(dc.getColumnName(), DynamicPageConfig.COLUMN_NAME_OBJID, OBJID), OBJID) + " asc,");
				if (dc.getSortState() == 2)
					queryBuilder.append(StringUtils.removeEnd(StringUtils.replace(dc.getColumnName(), DynamicPageConfig.COLUMN_NAME_OBJID, OBJID), OBJID) + " desc,");
			}

			Query<?> query = HibernateUtil.getSession().createQuery(StringUtils.removeEnd(StringUtils.removeEnd(queryBuilder.toString(), ","), " order by "));

			String parameterValue;
			for (DynamicComponent dd : pageConfig.getPanelComponents()) {
				if (spin.existsAndNotBlank(dd.getParameterName())) {
					componentType = dd.getComponentType();
					if (componentType.equals(MKSComponentType.DateBox.toString())) {
						query.setParameter(dd.getParameterName(), getMKKDateTime(spin.getAsString(dd.getParameterName())));
					}
					else if (componentType.equals(MKSComponentType.CurrencyBox.toString())) {
						if (spin.get(dd.getParameterName()).toBigDecimal().compareTo(BigDecimal.ZERO) > 0)
							query.setParameter(dd.getParameterName(), spin.get(dd.getParameterName()).toBigDecimal());
					}
					else {
						parameterValue = spin.getAsString(dd.getParameterName());
						if (Boolean.TRUE.equals(dd.getIsUseLikeSearch()))
							parameterValue = "%" + parameterValue + "%";

						query.setParameter(dd.getParameterName(), getPropertyValue(info, dd.getParameterName(), parameterValue));
						
					}
				}
			}

			Map<String, PropertyDescriptor> propertyDescriptorMap = new HashMap<>();
			String compareColumnName;
			for (DynamicTableColumn dc : pageConfig.getTableColumns()) {
				compareColumnName = StringUtils.replace(dc.getColumnName(), KSPConstants.SS_OBJECT_KEY, "");
				for (PropertyDescriptor p : info.getPropertyDescriptors()) {
					if (p.getReadMethod() != null && StringUtils.equalsIgnoreCase(p.getName(), compareColumnName)) {
						propertyDescriptorMap.put(dc.getColumnName(), p);
						break;
					}
				}
			}

			query.setMaxResults(pageConfig.getMaxQueryCount() > 0 ? pageConfig.getMaxQueryCount() : 2500);
			List<?> list = query.list();
			for (int i = 0; i < list.size(); i++) {
				Object object = list.get(i);
				for (Map.Entry<String, PropertyDescriptor> propertyDescriptor : propertyDescriptorMap.entrySet()) {
					outBag.put(KSPConstants.SS_TABLE, i, propertyDescriptor.getKey(), getValue(object, propertyDescriptor.getValue(), null));
				}
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	private static Date getMKKDateTime(String asString) throws CSException {
		try {
			return new MKKDateTime(asString).getTime();
		}
		catch (Exception e) {
			handleException(e);
		}
		
		return null;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_COMMON_GET_MESSAGE_PURPOSES_WITH_OBJID)
	public static CSBag getMsgFunctions(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		try {
			if (inBag.existsBagKey("MSG_TYPE_OID")) {
				List<MsgFunction> msgFunctionList = CacheHelper.getCacheAllListByCacheName(MsgFunction.class);
				if (msgFunctionList != null && !msgFunctionList.isEmpty()) {
					MsgFunction msgFunction;
					for (int i = 0; i < msgFunctionList.size(); i++) {
						msgFunction = msgFunctionList.get(i);
						if (msgFunction.getMsgType().getObjid().equals(inBag.get("MSG_TYPE_OID").toString())) {
							outBag.put("MSG_FUNCTION_LIST", i, 0, msgFunction.getObjid());
							outBag.put("MSG_FUNCTION_LIST", i, 1, msgFunction.getFunctionDesc());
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

	/**
	 * Döviz kodlarını döndüren servis
	 * 
	 * SERVICE: MKK_SS60AU_GET_CURRENCY_CODES
	 * 
	 * @param inBag
	 * @return outBag
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_SS60AU_GET_CURRENCY_CODES)
	public static CSBag getCurrencyCodes(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			Session session = HibernateUtil.getSession();

			List<Currency> list = session.createQuery("select c from Currency c ").list();

			Currency currency;
			for (int i = 0; i < list.size(); i++) {
				currency = list.get(i);
				outBag.put("CURRENCY_LIST", i, "0", inBag.existsBagKey("BY_OBJID") ? currency.getObjid() : currency.getCurrencyCode());
				outBag.put("CURRENCY_LIST", i, "1", currency.getCurrencyCode());
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * SERVICE : MKK_SS_LIST_MIC_ENDEKS_FOR_TABLE
	 * 
	 * @param inBag
	 * @return CSBag
	 * @throws CSException
	 */
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_SS_LIST_MIC_ENDEKS_FOR_TABLE, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_SS_LIST_MIC_ENDEKS_FOR_TABLE)
	public static CSBag listMicEndeksForTable(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			if (inBag.get("MIC") == null || inBag.get("MIC").toString().equals(""))
				ExceptionHandler.throwCSException("Sorgulamak için MIC kodu girilmelidir.");

			Session session = HibernateUtil.getSession();
			Query<Object[]> query = session.createQuery("select sec.endeksCode,sec.endeksDesc " +
			        "from MicEndeks as sec, Mic as mic " +
			        "where sec.micOid=mic.objid " +
			        "and mic.mic=:micCode ");

			query.setParameter("micCode", inBag.get("MIC").toString());

			List<Object[]> it = query.list();
			Object[] row;
			for (int i = 0; i < it.size(); i++) {
				row = it.get(i);
				outBag.put("PARAMETRELER", i, "ENDEKS_CODE", row[0].toString());
				outBag.put("PARAMETRELER", i, "ENDEKS_DESC", row[1].toString());
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	private static void checkMandatoryFields(SP spin, DynamicPageConfig pageConfig, boolean isTable) throws CSException {
		try {
			StringBuilder sb = new StringBuilder("");
			if (isTable) {
				for (DynamicTableColumn dd : pageConfig.getTableColumns())
					if (Boolean.TRUE.equals(dd.getColumnComponent() != null && dd.getColumnComponent().getIsMandatory() != null && dd.getColumnComponent().getIsMandatory())
					        && !spin.existsAndNotBlank(dd.getColumnName()))
						sb.append(dd.getColumnTitle() + ", ");
			}
			else {
				for (DynamicComponent dd : pageConfig.getPanelComponents())
					if (dd.getIsMandatory() != null && dd.getIsMandatory() && !spin.existsAndNotBlank(dd.getParameterName()))
						sb.append(dd.getLabelText() + ", ");
			}

			if (sb.length() > 0) {
				String message = StringUtils.removeEnd(sb.toString(), ", ");
				throw new KSPException(ErrorConstants.SS99_errorCode, "{0}", new String[] { message.concat(" alanların girilmesi zorunludur.") });
			}
		}
		catch (Exception e) {
			handleException(e);
		}
	}

	private static String getValue(Object object, PropertyDescriptor p, Object[] args) {
		Object readValue = "";
		try {
			readValue = p.getReadMethod().invoke(object, args);
			if (readValue instanceof Date)
				readValue = MKKDateTimeUtil.formatAsMKKDate((Date) readValue);
			if (readValue instanceof Boolean)
				readValue = Boolean.TRUE.equals(readValue) ? "1":"0";
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "Alınana Hata :" + e);
		}

		return readValue != null ? String.valueOf(readValue) : "";
	}

	private static Object getPropertyValue(BeanInfo info, String parameterName, String parameterValue) {
		Class<?> propertyType = getPropertyType(info, parameterName);
		if (propertyType == null)
			return parameterValue;

		if (propertyType == Integer.class || propertyType == int.class)
			return Integer.parseInt(parameterValue);
		else if (propertyType == Short.class || propertyType == short.class)
			return Short.parseShort(parameterValue);
		else if (propertyType == Long.class || propertyType == long.class)
			return Long.parseLong(parameterValue);
		else if (propertyType == Boolean.class || propertyType == boolean.class)
			return StringUtils.equals(parameterValue, "1") ? Boolean.TRUE : Boolean.valueOf(parameterValue);
		else
			return parameterValue;
	}

	private static Class<?> getPropertyType(BeanInfo info, String parameterName) {
		for (PropertyDescriptor p : info.getPropertyDescriptors()) {
			if (p.getReadMethod() != null && StringUtils.equalsIgnoreCase(p.getName(), parameterName))
				return p.getPropertyType();
		}

		return null;
	}

	private static void createApprovementEntry(CpProcessDefinition processDefinition, SP spin, DynamicPageConfig pageConfig, String opType, Integer orderIndex) throws KSPException {
		SP processParameters = new SP();
		processParameters.put(KSPConstants.SS_PROCESS_TYPE, opType);
		processParameters.put(CommonProcessConstants.PROCESS_PARAMETERS_OBJID, spin.getAsStringNotFound(DynamicPageConfig.COLUMN_NAME_OBJID));
		processParameters.put(CommonApprovementUtil.toDBCaseString(CommonProcessConstants.PROCESS_PARAMETERS_OBJID), spin.getAsStringNotFound(DynamicPageConfig.COLUMN_NAME_OBJID));
		if (opType.equals(KSPConstants.SS_PROCESS_TYPE_INSERT)) {
			for (DynamicComponent panelComponent : pageConfig.getPanelComponents())
				processParameters.put(CommonApprovementUtil.toDBCaseString(panelComponent.getParameterName()), spin.getAsStringNotFound(panelComponent.getParameterName()));
		}
		else {
			for (DynamicTableColumn tableColumn : pageConfig.getTableColumns())
				processParameters.put(CommonApprovementUtil.toDBCaseString(tableColumn.getColumnName()), spin.getAsStringNotFound(tableColumn.getColumnName()));
		}

		if (orderIndex == null)
			orderIndex = 1;

		String messageOid = spin.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID);
		String senderMemberCode = spin.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_MEMBER_CODE);

		checkValidity(processParameters, pageConfig, processDefinition);

		SP serviceSP = new SP();
		serviceSP.setServiceName(MksServiceEnum.COMMON_APPROVEMENT_MAKE_PROCESS_ENTRY);
		serviceSP.put("PROCESS_NAME", processDefinition.getProcessName());
		serviceSP.put("MESSAGE_OID", messageOid);
		serviceSP.put("SENDER_MEMBER", senderMemberCode);
		serviceSP.put("ORDER_INDEX", orderIndex);
		serviceSP.put("REQUEST_TYPE", KSPConstants.CP_REQUEST_TYPE_EKRAN);
		serviceSP.put(KSPConstants.CP_PARAM_KEY_PROCESS_PARAMETERS, processParameters);

		ServiceExecuter.executeInNewTx(serviceSP);
	}
	
	private static void checkValidity(SP spin, DynamicPageConfig pageConfig, CpProcessDefinition processDefinition) throws KSPException {
		try {
			// Check Existence of Approvement Record on DB
			checkExistence(spin, processDefinition);

			if (StringUtils.isNotBlank(pageConfig.getValidateServiceName())) {
				SP validitySP = new SP(spin);
				validitySP.put(PARAM_KEY_PROCESS_DEF_OID, processDefinition.getObjid());
				validitySP.setServiceName(MksServiceEnum.valueOf(pageConfig.getValidateServiceName()));
				validitySP.removeAll(KSPConstants.SS_TABLE);

				ServiceExecuter.execute(validitySP);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	private static void checkExistence(SP spIn, CpProcessDefinition processDefinition) throws Exception {
		String processDefOid = processDefinition.getObjid();
		List<CpProcessParameter> processParamList = CommonApprovementUtil.getProcessParamList(processDefOid);
		String paramKey = "";
		for (CpProcessParameter processParameter : processParamList) {
			if (Boolean.TRUE.equals(processParameter.getIsCheckExistence())) {
				paramKey = processParameter.getParamKey();
				break;
			}
		}

		boolean isEntryRecordExists = false;
		if (StringUtils.isNotBlank(paramKey)) {
			SP isEntryRecordExistsSP = new SP();
			isEntryRecordExistsSP.put(PARAM_KEY_PROCESS_DEF_OID, processDefinition.getObjid());
			isEntryRecordExistsSP.put(PARAM_KEY_CODE, paramKey);
			isEntryRecordExistsSP.put(PARAM_KEY_VALUE, spIn.getAsStringNotFound(paramKey));
			isEntryRecordExistsSP.setServiceName(MksServiceEnum.COMMON_PROCESS_IS_ENTRY_RECORD_EXISTS);
			isEntryRecordExists = ServiceExecuter.execute(isEntryRecordExistsSP).get(PARAM_KEY_IS_ENTRY_RECORD_EXISTS).toBoolean();
		}
		
		if (isEntryRecordExists)
			throw new KSPException(ErrorConstants.CP006_errorCode, "Durumu ON veya IP olmayan aktif kayıt olmamalıdır.");
	}
	

	private static void refreshCache(DynamicPageConfig pageConfig, String processType, String messageOid) throws Exception {
		Class<?> clazz = Class.forName(pageConfig.getConfigClassName());

		MksCacheable cacheableObject = clazz.getAnnotation(MksCacheable.class);
		if (cacheableObject != null) {
			if (processType.equals(KSPConstants.SS_PROCESS_TYPE_DELETE))
				refreshCacheWithClear(clazz, messageOid);
				
			else
				refreshCache(clazz, messageOid);
		}

		if (StringUtils.isNotBlank(pageConfig.getRefreshRefDataName())) {
			String[] refreshRefDataNames = pageConfig.getRefreshRefDataName().split(",");
		 
			SP serviceSP = new SP();
			for (String refDataName : refreshRefDataNames) {
				MkkLogger.log(MkkLevel.INFO, "[ " + refDataName + " ] ref data refreshing for [ " + pageConfig.getPageName() + " ]");
				
				serviceSP.clear();
				serviceSP.put(PARAM_KEY_CACHE_NAME, refDataName.trim());
				serviceSP.setServiceName(MksServiceEnum.RELOAD_AURORA_REFERENCE_DATA_CACHE);
				ServiceExecuter.executeInNewTx(serviceSP);
			}
		}
	}

	private static void refreshCache(Class<?> clazz, String messageOid) throws Exception{
		try {
			CacheUtil.refreshCache(clazz, messageOid);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
	}

	private static void refreshCacheWithClear(Class<?> clazz, String messageOid)  throws Exception {
		try {
			CacheUtil.refreshCacheWithClear(clazz, messageOid);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	@SuppressWarnings("unchecked")
	private static SP getRowSP(SP tableSP, int rowNum) throws CSException {
		SP rowSP = new SP();
		try {
			ConcurrentHashMap<String, String> rowMap = tableSP.getRow(KSPConstants.SS_TABLE, rowNum);
			for (Entry<String, String> entry : rowMap.entrySet())
				rowSP.put(entry.getKey(), entry.getValue());
		}
		catch (Exception e) {
			handleException(e);
		}

		return rowSP;
	}
}