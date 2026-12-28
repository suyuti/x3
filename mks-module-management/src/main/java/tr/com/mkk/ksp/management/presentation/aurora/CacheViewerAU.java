package tr.com.mkk.ksp.management.presentation.aurora;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.cache.model.ReportInfo;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.report.orm.ReportDefinition;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.cache.CacheConfig;
import tr.com.mkk.ksp.core.cache.CacheDataComparator;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.HtmlUtil;
import tr.com.mkk.ksp.management.internal.ManagementConstants;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

public class CacheViewerAU extends AuroraScreenUI {

	/**
	 * ServiceName : MKK_MANAGEMENT_CACHE_VIEW
	 * 
	 * @param inbag
	 * @return
	 * @throws CSException
	 * @throws KSPException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_MANAGEMENT_CACHE_VIEW)
 public static CSBag showCacheContent(CSBag inbag) throws CSException, KSPException {
		CSBag outbag = new CSBag();
		createMessage(inbag, KSPConstants.MANAGE, ManagementConstants.CACHE_VIEWER_PURPOSE);

		try {
			String cacheClassStr = inbag.get("CACHE_CLASS").toString();
			if (StringUtils.isEmpty(cacheClassStr))
				return outbag;

			int compColumnNo = 0;
			if (inbag.existsBagKey("COMP_COLUMN_NO"))
				compColumnNo = inbag.get("COMP_COLUMN_NO").toInteger();

			outbag.put("CACHE_CONTENT_DATA", getDataViewHTML(cacheClassStr, compColumnNo));
		}
		catch (Exception e) {
			handleException(e);
		}

		return outbag;
	}

	/**
	 * ServiceName : MKK_MANAGEMENT_GET_CACHE_CONFIG_COMBO
	 * 
	 * @param inbag
	 * @return
	 * @throws CSException
	 * @throws KSPException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_MANAGEMENT_GET_CACHE_CONFIG_COMBO)
 public static CSBag getCacheConfigCombo(CSBag inbag) throws CSException, KSPException {
		CSBag outBag = new CSBag();
		List<CacheConfig> cacheConfigList = CacheHelper.getCacheConfigList();
		if (cacheConfigList != null && cacheConfigList.size() > 0) {
			int i = 0;
			for (CacheConfig cacheConfig : cacheConfigList) {
				outBag.put("CACHE_CONFIG", i, 0, cacheConfig.getClassName());
				outBag.put("CACHE_CONFIG", i, 1, cacheConfig.getCacheName());
				i++;
			}
		}

		return outBag;
	}

	/**
	 * ServiceName : MKK_MANAGEMENT_GET_CACHE_CLASS_DISPLAY_FIELDS
	 * 
	 * @param inbag
	 * @return
	 * @throws CSException
	 * @throws KSPException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_MANAGEMENT_GET_CACHE_CLASS_DISPLAY_FIELDS, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_MANAGEMENT_GET_CACHE_CLASS_DISPLAY_FIELDS)
 public static CSBag getCacheClassDisplayFields(CSBag inbag) throws CSException, KSPException {
		CSBag outBag = new CSBag();

		String cacheClass = inbag.get("CACHE_CLASS").toString();
		if (StringUtils.isEmpty(cacheClass))
			return outBag;

		try {
			String[] headers = getCacheDataHeaders(CacheHelper.getCacheConfig(Class.forName(cacheClass)));
			if (headers != null && headers.length > 0) {
				for (int i = 0; i < headers.length; i++) {
					outBag.put("CACHE_DISPLAY_FIELDS", i, 0, i);
					outBag.put("CACHE_DISPLAY_FIELDS", i, 1, headers[i]);
				}
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	public static String getDataViewHTML(String cacheClassStr, int compColumnNo) throws KSPException {
		try {
			Class<?> cacheClass = Class.forName(cacheClassStr);
			CacheConfig cacheConfig = CacheHelper.getCacheConfig(cacheClass);
			String[] headers = getCacheDataHeaders(cacheConfig);
			List<String[]> tableContent = getCacheData(cacheClass, cacheConfig);
			Collections.sort(tableContent, new CacheDataComparator(compColumnNo));

			return HtmlUtil.getTableDataHtml(headers, tableContent.toArray(new String[tableContent.size()][]));
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return "";
	}

	private static List<String[]> getCacheData(Class<?> cacheClass, CacheConfig cacheConfig) throws Exception {
		ArrayList<CacheConfig.DisplayField> displayFields = cacheConfig.getDisplayFields();
		if (displayFields == null || displayFields.size() == 0)
			return null;

		Object[] cachedDataList = CacheHelper.getCacheAllByCacheName(cacheClass);
		String[] getterMethodList = new String[displayFields.size()];
		String fieldName;
		for (int i = 0; i < displayFields.size(); i++) {
			fieldName = displayFields.get(i).getFieldName();
			getterMethodList[i] = "get" + fieldName.substring(0, 1).toUpperCase() + fieldName.substring(1);
		}

		List<String[]> dataStore = new ArrayList<String[]>();
		Class<?> storageCacheClass = Class.forName(cacheConfig.getStorageClassName());
		ReportDefinition reportDefinition;

		for (int i = 0; i < cachedDataList.length; i++) {
			// Exceptional using for ReportDefinition (Lookat:CacheFactory.loadCache)
			if (ReportInfo.class.isAssignableFrom(storageCacheClass))
				reportDefinition = (ReportDefinition) storageCacheClass.getMethod("getReportDefinition").invoke(cachedDataList[i]);
			else
				reportDefinition = null;

			String[] cellData = new String[getterMethodList.length];
			for (int j = 0; j < getterMethodList.length; j++) {
				if (reportDefinition != null)
					cellData[j] = (String) cacheClass.getMethod(getterMethodList[j]).invoke(reportDefinition);
				else {

					try {
						cellData[j] = String.valueOf(storageCacheClass.getMethod(getterMethodList[j]).invoke(cachedDataList[i]));
					}
					catch (Exception e) {
						MkkLogger.log(MkkLevel.WARN,
								"Error for getCacheData: " + " storageCacheClass: [" + storageCacheClass + "] getterMethod: [" + getterMethodList[j] + "] cachedData: [" + cachedDataList[i] + "]", e);
						cellData[j] = null;
					}

				}

				if (StringUtils.isBlank(cellData[j]))
					cellData[j] = "-";
			}

			dataStore.add(cellData);
		}

		return dataStore;
	}

	private static String[] getCacheDataHeaders(CacheConfig cacheConfig) throws Exception {
		ArrayList<CacheConfig.DisplayField> displayFields = cacheConfig.getDisplayFields();

		String[] headers = new String[displayFields.size()];
		for (int j = 0; j < displayFields.size(); j++)
			headers[j] = displayFields.get(j).getFieldHeader();

		return headers;
	}
}