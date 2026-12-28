package tr.com.mkk.ksp.management;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Properties;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.ksp.common.MailUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.batch.BatchUtil;
import tr.com.mkk.ksp.common.engine.EngineUtil;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.conf.ConfigurationFacade;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Management)
public class KspConfigViewer {

	/**
	 * <b>Servis adi: </b>MANAGEMENT_LOAD_KSP_CONFIG_PARAMS <br>
	 * <b>Amac: </b>ksp_config.xml ile yüklenen parametreleri döner<br>
	 * <b>Input: </b>SECTION<br>
	 * <b>Output:</b> {KEY_CODE, KEY_VALUE} listesi
	 * 
	 * @param spIn girdi parametrelerini tutan SP nesnesi
	 * @return parametre listesini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MANAGEMENT_LOAD_KSP_CONFIG_PARAMS)
	public SP loadKspConfigurationParams(SP spIn) throws KSPException {
		SP out = new SP();
		String section = String.valueOf(spIn.get("SECTION"));
		Properties properties = ConfigurationFacade.getInstance().getAllPropertiesForSection(section);

		List<String> keys = new ArrayList<String>();
		for (String key : properties.stringPropertyNames())
			keys.add(key);

		Collections.sort(keys, new Comparator<String>() {
			public int compare(String o1, String o2) {
				return o1.toUpperCase().compareTo(o2.toUpperCase());
			};
		});

		int index = 0;
		for (String key : keys) {
			out.put("CONFIG_DATA_TABLE", index, "KEY_CODE", key);
			out.put("CONFIG_DATA_TABLE", index, "KEY_VALUE", properties.getProperty(key));
			index++;
		}

		return out;
	}

	/**
	 * <b>Servis adi: </b>MANAGEMENT_MODIFY_KSP_CONFIG_PARAMS <br>
	 * <b>Amac: </b>ksp_config.xml ile yüklenen parametrelerde runtime da
	 * değişiklik yapar<br>
	 * <b>Input: </b>PROCESS_TYPE, SECTION<br>
	 * <b>Output:</b>Boş
	 * 
	 * @param spIn girdi parametrelerini tutan SP nesnesi
	 * @return boş SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MANAGEMENT_MODIFY_KSP_CONFIG_PARAMS)
	public SP modifyKspConfigurationParams(SP spIn) throws KSPException {
		SP out = new SP();
		String type = spIn.get("PROCESS_TYPE").toString();
		String section = String.valueOf(spIn.get("SECTION"));
		if (StringUtils.equals(type, "SAVE")) {
			ConfigurationFacade configInstance = ConfigurationFacade.getInstance();
			String keyCode = "";
			for (int i = 0; i < spIn.getSize("CONFIG_DATA_TABLE"); i++) {
				keyCode = String.valueOf(spIn.get("CONFIG_DATA_TABLE", i, "KEY_CODE"));
				configInstance.setPropValue(section, String.valueOf(spIn.get("CONFIG_DATA_TABLE", i, "KEY_CODE")),
						String.valueOf(spIn.get("CONFIG_DATA_TABLE", i, "KEY_VALUE")));
				MkkLogger.log(MkkLevel.INFO, "[section : " + section + ", keyCode : " + keyCode + "] is inserted/updated.");
			}

		}
		else if (StringUtils.equals(type, "DELETE")) {
			ConfigurationFacade configInstance = ConfigurationFacade.getInstance();
			String keyCode = "";
			for (int i = 0; i < spIn.getSize("CONFIG_DATA_TABLE"); i++) {
				keyCode = String.valueOf(spIn.get("CONFIG_DATA_TABLE", i, "KEY_CODE"));
				configInstance.removePropValue(section, keyCode);
				MkkLogger.log(MkkLevel.INFO, "[section : " + section + ", keyCode : " + keyCode + "] is removed.");
			}
		}

		reInitialize();

		return out;
	}

	/**
	 * <b>Servis adi: </b>MANAGEMENT_GET_KSP_CONFIG_SECTION_LIST <br>
	 * <b>Amac: </b>KSP Config dosyasında tanımlı section listesini döner<br>
	 * <b>Input: </b>SECTION<br>
	 * <b>Output:</b> {KEY_CODE, KEY_VALUE} listesi
	 * 
	 * @param spIn girdi parametrelerini tutan SP nesnesi
	 * @return parametre listesini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MANAGEMENT_GET_KSP_CONFIG_SECTION_LIST)
	public SP getKspConfigSectionList(SP spIn) throws KSPException {
		SP out = new SP();
		ArrayList<String> sectionList = ConfigurationFacade.getInstance().getAllSections();
		Collections.sort(sectionList);

		int index = 0;
		for (String section : sectionList) {
			out.put("SECTION_LIST", index, "KEY_CODE", section);
			out.put("SECTION_LIST", index, "KEY_VALUE", section);
			index++;
		}

		return out;
	}

	private static void reInitialize() {
		try {
			ConfigurationFacade instance = ConfigurationFacade.getInstance();
			instance.loadEntities();
			// loading mks batches....
			BatchUtil.initializeBatches();
			// loading mks engines....
			EngineUtil.initializeEngines();
			MailUtil.clearMailSession();

		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, e);
		}
	}
}