package tr.com.mkk.ksp.commonprocess.presentation.aurora;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DYNAMIC_PAGE_CONFIG_OID;

import java.beans.IntrospectionException;
import java.beans.PropertyDescriptor;
import java.io.ByteArrayOutputStream;
import java.io.ObjectOutputStream;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.utility.crypto.base.CSBase64;
import tr.com.mkk.aurora.utility.mks.constants.DynamicComponentConstants;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.process.orm.DynamicComponent;
import tr.com.mkk.ksp.common.process.orm.DynamicPageConfig;
import tr.com.mkk.ksp.common.process.orm.DynamicTableColumn;
import tr.com.mkk.ksp.commonprocess.internal.component.MKSCheckBox;
import tr.com.mkk.ksp.commonprocess.internal.component.MKSComboBox;
import tr.com.mkk.ksp.commonprocess.internal.component.MKSComponent;
import tr.com.mkk.ksp.commonprocess.internal.component.MKSComponentRule;
import tr.com.mkk.ksp.commonprocess.internal.component.MKSCurrencyBox;
import tr.com.mkk.ksp.commonprocess.internal.component.MKSDateBox;
import tr.com.mkk.ksp.commonprocess.internal.component.MKSHandleButton;
import tr.com.mkk.ksp.commonprocess.internal.component.MKSLabel;
import tr.com.mkk.ksp.commonprocess.internal.component.MKSTableColumn;
import tr.com.mkk.ksp.commonprocess.internal.component.MKSTextBox;
import tr.com.mkk.ksp.commonprocess.internal.component.MKSTextPane;
import tr.com.mkk.ksp.commonprocess.internal.enums.MKSComponentType;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.util.ReflectionsUtil;

public class DynamicPageAU extends AuroraScreenUI {

	private static final String BAG_PARAM_NAME_COMPONENTS = "COMPONENTS";
	private static final String BAG_PARAM_NAME_TABLE_COLUMNS = "TABLE_COLUMNS";

	/**
	 * Service : MKK_COMMON_GET_DYNAMIC_TABLE_COLUMNS
	 * 
	 * @param inbag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_COMMON_GET_DYNAMIC_TABLE_COLUMNS, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_COMMON_GET_DYNAMIC_TABLE_COLUMNS)
	public static CSBag getDynamicTableColumns(CSBag inbag) throws CSException {
		String pageConfigName = inbag.get(PARAM_KEY_DYNAMIC_PAGE_CONFIG_OID).toString();

		if (!StringUtils.isEmpty(pageConfigName)) {
			try {
				return getDynamicTableColumnsBag(BAG_PARAM_NAME_TABLE_COLUMNS, getDynamicTableColumnList(pageConfigName));
			}
			catch (Exception e) {
				handleException(e);
			}
		}

		return new CSBag();
	}

	/**
	 * Service : MKK_COMMON_GET_DYNAMIC_FIELDS
	 * 
	 * @param inbag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_COMMON_GET_DYNAMIC_FIELDS, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_COMMON_GET_DYNAMIC_FIELDS)
	public static CSBag getDynamicFields(CSBag inbag) throws CSException {
		String pageConfigName = inbag.get(PARAM_KEY_DYNAMIC_PAGE_CONFIG_OID).toString();

		if (!StringUtils.isEmpty(pageConfigName)) {
			try {
				return getDynamicPanelComponentsBag(BAG_PARAM_NAME_COMPONENTS, getDynamicFieldList(pageConfigName));
			}
			catch (Exception e) {
				handleException(e);
			}
		}

		return new CSBag();
	}

	/**
	 * Service : MKK_COMMON_GET_DYNAMIC_PAGE_COMPONENTS
	 * 
	 * @param inbag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_COMMON_GET_DYNAMIC_PAGE_COMPONENTS, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_COMMON_GET_DYNAMIC_PAGE_COMPONENTS)
	public static CSBag getDynamicPageComponents(CSBag inbag) throws CSException {
		String pageConfigName = inbag.get(PARAM_KEY_DYNAMIC_PAGE_CONFIG_OID).toString();

		CSBag outBag = new CSBag();

		try {
			if (!StringUtils.isEmpty(pageConfigName)) {
				outBag = getDynamicPanelComponentsBag(BAG_PARAM_NAME_COMPONENTS, getDynamicFieldList(pageConfigName));
				return getDynamicTableColumnsBag(outBag, BAG_PARAM_NAME_TABLE_COLUMNS, getDynamicTableColumnList(pageConfigName));
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	private static ArrayList<MKSComponent> getDynamicFieldList(String pageConfigOid) {
		ArrayList<MKSComponent> componentList = new ArrayList<>();

		DynamicPageConfig pageConfig = CacheHelper.getCacheByOid(pageConfigOid, DynamicPageConfig.class);

		if (pageConfig != null && pageConfig.getPanelComponents() != null) {

			for (DynamicComponent panelComponent : pageConfig.getPanelComponents()) {
				// ComponentBounds degeri olmayan componentler dikkate alinmaz !
				if (StringUtils.isEmpty(panelComponent.getComponentBounds()))
					continue;

				// Label
				if (StringUtils.isNotEmpty(panelComponent.getLabelText()) && StringUtils.isNotEmpty(panelComponent.getLabelBounds())
						&& !panelComponent.getComponentType().equals(MKSComponentType.CheckBox.toString())) {

					componentList.add(new MKSLabel("lbl_" + panelComponent.getParameterName(), panelComponent.getLabelBounds(), panelComponent.getLabelText(), null, null));
				}

				// Component
				if (panelComponent.getComponentType().equals(MKSComponentType.TextBox.toString())) {
					componentList.add(new MKSTextBox(panelComponent));
				}
				else if (panelComponent.getComponentType().equals(MKSComponentType.ComboBox.toString())) {
					componentList.add(new MKSComboBox(panelComponent));
				}
				else if (panelComponent.getComponentType().equals(MKSComponentType.CurrencyBox.toString())) {
					componentList.add(new MKSCurrencyBox(panelComponent));
				}
				else if (panelComponent.getComponentType().equals(MKSComponentType.DateBox.toString())) {
					componentList.add(new MKSDateBox(panelComponent));
				}
				else if (panelComponent.getComponentType().equals(MKSComponentType.CheckBox.toString())) {
					componentList.add(new MKSCheckBox(panelComponent));
				}
				else if (panelComponent.getComponentType().equals(MKSComponentType.TextPane.toString())) {
					componentList.add(new MKSTextPane(panelComponent));
				}
				else if (panelComponent.getComponentType().equals(MKSComponentType.HandleButton.toString())) {
					componentList.add(new MKSHandleButton(panelComponent));
				}
			}
		}

		return componentList;
	}

	private static ArrayList<MKSTableColumn> getDynamicTableColumnList(String pageConfigOid) {
		ArrayList<MKSTableColumn> tableColumnList = new ArrayList<>();
		MKSComponent columnAdapter = null;

		DynamicPageConfig pageConfig = CacheHelper.getCacheByOid(pageConfigOid, DynamicPageConfig.class);

		if (pageConfig != null) {

			Set<DynamicTableColumn> columnSet = pageConfig.getTableColumns();

			if (columnSet != null) {
				
				List<DynamicTableColumn> sortedColumnList = columnSet.stream().collect(Collectors.toList());
				sortedColumnList.sort(Comparator.comparing(DynamicTableColumn::getOrderNo));
				
				for (DynamicTableColumn tableColumn : sortedColumnList) {

					columnAdapter = null;

					if (tableColumn.getColumnComponent() != null) {
						DynamicComponent tableComponent = tableColumn.getColumnComponent();
						if (tableComponent.getComponentType().equals(MKSComponentType.TextBox.toString())) {
							columnAdapter = new MKSTextBox(tableComponent);
						}
						else if (tableComponent.getComponentType().equals(MKSComponentType.ComboBox.toString())) {
							columnAdapter = new MKSComboBox(tableComponent);
						}
						else if (tableComponent.getComponentType().equals(MKSComponentType.CurrencyBox.toString())) {
							columnAdapter = new MKSCurrencyBox(tableComponent);
						}
						else if (tableComponent.getComponentType().equals(MKSComponentType.DateBox.toString())) {
							columnAdapter = new MKSDateBox(tableComponent);
						}
						else if (tableComponent.getComponentType().equals(MKSComponentType.CheckBox.toString())) {
							columnAdapter = new MKSCheckBox(tableComponent);
						}
						else if (tableComponent.getComponentType().equals(MKSComponentType.HandleButton.toString())) {
							columnAdapter = new MKSHandleButton(tableComponent);
						}
					}

					tableColumnList.add(new MKSTableColumn(tableColumn.getColumnName(), tableColumn.getColumnTitle(), 0,
							tableColumn.getIsVisible(), tableColumn.getIsEditable(), tableColumn.getIsSearchFilter(), tableColumn.getWidth(),
							tableColumn.getSortState(), columnAdapter));
				}
			}
		}

		return tableColumnList;
	}

	// Convert to bag
	@AuroraService(serviceName = AuroraServiceEnum.MKK_COMMON_GET_DYNAMIC_TABLE_COLUMNS, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_COMMON_GET_DYNAMIC_TABLE_COLUMNS)
	public static CSBag getDynamicTableColumnsBag(String parameterName, List<?> tableColumnList) throws CSException {
		return getDynamicTableColumnsBag(new CSBag(), parameterName, tableColumnList);
	}

	@SuppressWarnings({ "rawtypes", "unchecked" })
	@AuroraService(serviceName = AuroraServiceEnum.MKK_COMMON_GET_DYNAMIC_TABLE_COLUMNS, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_COMMON_GET_DYNAMIC_TABLE_COLUMNS)
	public static CSBag getDynamicTableColumnsBag(CSBag outBag, String parameterName, List<?> tableColumnList) throws CSException {
		Map mapColumn = null;
		List tableColumnHashMapList = new ArrayList();

		Object csComponent;
		for (int i = 0; i < tableColumnList.size(); i++) {

			csComponent = tableColumnList.get(i);
			mapColumn = getObjectAllFileds(csComponent);

			tableColumnHashMapList.add(mapColumn);
		}

		try (ByteArrayOutputStream baos = new ByteArrayOutputStream(); ObjectOutputStream oos = new ObjectOutputStream(baos);) {
			oos.writeObject(tableColumnHashMapList);
			outBag.put(parameterName, CSBase64.encode(baos.toByteArray()));
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	public static CSBag getDynamicPanelComponentsBag(String parameterName, List<?> componentList) throws CSException {
		return getDynamicPanelComponentsBag(new CSBag(), parameterName, componentList);
	}

	public static CSBag getDynamicPanelComponentsBag(CSBag outBag, String parameterName, List<?> componentList) throws CSException {
		Class<?> componentClazz;
		String fieldName = "";
		String value = "";
		Object methodResult = null;
		Field[] allFields;
		List<MKSComponentRule> ruleArray = new ArrayList<>();
		Object csComponent;
		for (int i = 0; i < componentList.size(); i++) {
			csComponent = componentList.get(i);
			componentClazz = csComponent.getClass();

			allFields = ReflectionsUtil.getAllFields(componentClazz);
			for (Field field : allFields) {
				try {
					fieldName = field.getName();
					try {
						methodResult = getPropertyDescriptor(fieldName, componentClazz,csComponent);
					}
					catch (IntrospectionException e) {
						// Ignore : java.beans.IntrospectionException: Method not found: *****
						continue;
					}

					if (methodResult instanceof ArrayList<?>) {
						outBag.put(parameterName, i, fieldName, getDynamicPanelComponentsBag(fieldName, (ArrayList<?>) methodResult));
					}
					else if (methodResult instanceof MKSComponentRule) {

						MKSComponentRule compRule = (MKSComponentRule) methodResult;
						ruleArray.clear();
						ruleArray.add(compRule);
						outBag.put(parameterName, i, fieldName, getDynamicPanelComponentsBag(fieldName, ruleArray));
					}
					else {
						if (methodResult instanceof MKSComponentType) {
							MKSComponentType compType = (MKSComponentType) methodResult;
							value = compType.getClassName();
							fieldName = DynamicComponentConstants.DYNAMIC_COMPONENT_CLASS;
						}
						else {
							value = String.valueOf(methodResult);
						}

						outBag.put(parameterName, i, fieldName, value);
					}
				}
				catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException e) {
					handleException(e);
				}
			}
		}

		return outBag;
	}

	@SuppressWarnings({ "rawtypes", "unchecked" })
	private static HashMap getObjectAllFileds(Object csComponent) throws CSException {

		HashMap mapColumnProp = new HashMap();
		HashMap mapTempData;
		HashMap mapData;
		String fieldName;
		String value;
		Object methodResult;
		Field[] allFields;

		Class<?> componentClazz = csComponent.getClass();
		allFields = ReflectionsUtil.getAllFields(componentClazz);

		for (Field field : allFields) {
			try {
				fieldName = field.getName();
				try {
					methodResult = getPropertyDescriptor(fieldName, componentClazz,csComponent);
				}
				catch (IntrospectionException e) {
					// Ignore : java.beans.IntrospectionException: Method not found: *****
					continue;
				}

				if (methodResult instanceof MKSComponent) {
					mapColumnProp.put(fieldName, getObjectAllFileds(methodResult));
				}
				else if (methodResult instanceof ArrayList<?>) {
					mapData = new HashMap();
					for (Object object : (ArrayList<?>) methodResult) {
						mapTempData = getObjectAllFileds(object);
						if (fieldName.equals("actionList") && Boolean.parseBoolean(mapTempData.get("workingOnLoad").toString())) {
							mapData = mapTempData;
						}
						else if (!fieldName.equals("actionList")) {
							mapData.put(mapTempData.get("key"), mapTempData.get("value"));
							mapTempData = (HashMap) mapColumnProp.get(fieldName);
							if (mapTempData != null)
								mapTempData.putAll(mapData);
						}

						if (!mapData.isEmpty())
							mapColumnProp.put(fieldName, mapData);
					}
				}
				else if (methodResult instanceof MKSComponentType) {
					MKSComponentType compType = (MKSComponentType) methodResult;
					value = compType.getAdaptorName();
					mapColumnProp.put("adapter", value);
				}
				else if (!(methodResult instanceof MKSComponent) && methodResult != null) {
					value = String.valueOf(methodResult);
					mapColumnProp.put(fieldName, value);
				}
			}
			catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException e) {
				handleException(e);
			}
		}

		return mapColumnProp;
	}

	private static Object getPropertyDescriptor(String fieldName, Class<?> componentClazz, Object csComponent) throws IllegalAccessException, InvocationTargetException, IntrospectionException {
		return new PropertyDescriptor(fieldName, componentClazz).getReadMethod().invoke(csComponent);
	}

}