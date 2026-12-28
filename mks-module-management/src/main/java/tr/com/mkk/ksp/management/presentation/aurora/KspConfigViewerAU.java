package tr.com.mkk.ksp.management.presentation.aurora;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.CryptUtil;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.JmsUtil;

public class KspConfigViewerAU extends AuroraScreenUI {

	/**
	 * <b>Servis adi: </b>MKK_MANAGEMENT_PROCESS_KSP_CONFIG_PARAMS <br>
	 * <b>Amac: </b>ksp_config.xml ile yüklenen parametrelerde değişiklik yapmayı sağlar (LOAD, SAVE, DELETE)<br>
	 * <b>Input: </b>PROCESS_TYPE, SECTION<br>
	 * <b>Output:</b>LOAD için => {KEY_CODE, KEY_VALUE} listesi
	 * 
	 * @param spIn girdi parametrelerini tutan SP nesnesi
	 * @return parametre listesini tutan SP nesnesi
	 * @throws KSPException
	 */

	/**
	 * MKK_MANAGEMENT_PROCESS_KSP_CONFIG_PARAMS
	 * 
	 * @param CSBag inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_MANAGEMENT_PROCESS_KSP_CONFIG_PARAMS, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_MANAGEMENT_PROCESS_KSP_CONFIG_PARAMS)
 public static CSBag processKspConfigurationParams(CSBag inBag) throws CSException {
		CSBag bagout = new CSBag();
		SP spIn = new SP();

		try {
			String type = inBag.get("PROCESS_TYPE").toString();
			if (inBag.existsBagKey("SECTION"))
				spIn.put("SECTION", String.valueOf(inBag.get("SECTION")));

			if (StringUtils.equals(type, "GET_SECTION_LIST")) {
				spIn.setServiceName(MksServiceEnum.MANAGEMENT_GET_KSP_CONFIG_SECTION_LIST);
				SP spOut = ServiceExecuter.execute(spIn);
				for (int i = 0; i < spOut.getSize("SECTION_LIST"); i++) {
					bagout.put("SECTION_LIST", i, 0, String.valueOf(spOut.get("SECTION_LIST", i, "KEY_CODE")));
					bagout.put("SECTION_LIST", i, 1, String.valueOf(spOut.get("SECTION_LIST", i, "KEY_VALUE")));
				}
			}
			else if (StringUtils.equals(type, "SAVE") || StringUtils.equals(type, "DELETE")) {
				int index = 0;
				for (int i = 0; i < inBag.getSize("CONFIG_DATA_TABLE"); i++) {
					if (StringUtils.equals(String.valueOf(inBag.get("CONFIG_DATA_TABLE", i, 0)), "1")) {
						spIn.put("CONFIG_DATA_TABLE", index, "KEY_CODE", String.valueOf(inBag.get("CONFIG_DATA_TABLE", i, 1)));
						spIn.put("CONFIG_DATA_TABLE", index, "KEY_VALUE", String.valueOf(inBag.get("CONFIG_DATA_TABLE", i, 2)));
						index++;
					}
				}

				if (spIn.getSize("CONFIG_DATA_TABLE") == 0)
					ExceptionHandler.throwCSException("Lütfen en az bir kayıt seçiniz.");

				spIn.put("PROCESS_TYPE", type);
				spIn.put(KSPConstants.EXECUTE_SP, true);
				spIn.setServiceName(MksServiceEnum.MANAGEMENT_MODIFY_KSP_CONFIG_PARAMS);

				JmsUtil.sendObjectMessageToTopic(JMSConstants.WEBLOGIC_JMS_SCHEDULER_LISTENER_TOPIC, spIn);
			}
			else if (StringUtils.equals(type, "ENCRYPT")) {
				bagout.put("ENCRYPTED_DATA", CryptUtil.encryptData(String.valueOf(inBag.get("INPUT_DATA"))));
			}
			else if (StringUtils.equals(type, "DECRYPT")) {
				bagout.put("DECRYPTED_DATA", CryptUtil.decryptData(String.valueOf(inBag.get("INPUT_DATA"))));
			}
			else {
				SP spOut = null;
				spIn.setServiceName(MksServiceEnum.MANAGEMENT_LOAD_KSP_CONFIG_PARAMS);
				spOut = ServiceExecuter.execute(spIn);
				for (int i = 0; i < spOut.getSize("CONFIG_DATA_TABLE"); i++) {
					bagout.put("CONFIG_DATA_TABLE", i, "KEY_CODE", String.valueOf(spOut.get("CONFIG_DATA_TABLE", i, "KEY_CODE")));
					bagout.put("CONFIG_DATA_TABLE", i, "KEY_VALUE", String.valueOf(spOut.get("CONFIG_DATA_TABLE", i, "KEY_VALUE")));
				}
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return bagout;
	}
}