package tr.com.mkk.ksp.kapintegration.internal;

import static tr.com.mkk.ksp.kapintegration.internal.KAPConstants.KAP_CA_MESSAGE_SPA_XSLT_TEMPLATE;
import static tr.com.mkk.ksp.kapintegration.internal.KAPConstants.KAP_MESSAGE_RESULT_COMBO_SEPERATOR;
import static tr.com.mkk.ksp.kapintegration.internal.KAPConstants.KAP_MESSAGE_RESULT_PART_SEPERATOR;
import static tr.com.mkk.ksp.kapintegration.internal.KAPConstants.KAP_MESSAGE_RESULT_VALUE_SEPERATOR;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.core.model.NotificationTemplateModel;
import tr.com.mkk.ksp.core.util.XmlUtil;
import tr.com.mkk.ksp.kapintegration.orm.KAPMessageFieldMapping;
import tr.com.mkk.ksp.notification.orm.NotificationSimpleTemplate;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * KAP tarafından gönderilen SPA ve SPAF türündeki mesajların parse edilip, SP ye eklenmesini sağlar
 * 
 * @author memek
 *
 */
public class KAPSpaUtil {
	
	private KAPSpaUtil() {
		
	}

	/**
	 * KAP SPA mesajini parse edip, SP Listesine donusturur ye donusturur
	 * 
	 * @param message
	 * @param purposes
	 * @return
	 * @throws KSPException
	 */
	public static List<SP> parseKAPSpaMessage(String message, String[] purposes) throws KSPException {
		List<SP> spList = new ArrayList<>();

		if (StringUtils.isNotBlank(message)) {
			NotificationSimpleTemplate template = new NotificationTemplateModel().findNotificationTemplateByTemplateCode(KAP_CA_MESSAGE_SPA_XSLT_TEMPLATE);

			// KAP tarafından gönderilen XML mesajı XSL ile parse edilerek belirli formatte txt haline getirir
			String result = XmlUtil.parseXMLMessageByXSLT(message, template);

			// KAP tarafında obje olarak tutulan ve birden fazla kayda sahip listelerin (redemptionByInstalmentsList, byCouponList gibi) eşleşme bilgilerinin alınması 
			Map<String, KAPMessageFieldMapping> objectFieldMappingList = KAPMessageFieldMappingUtil.findByPurposeList(purposes);
			
			// Yukarıdaki listeler dışındaki eşleşme bilgilerinin alınması
			Map<String, KAPMessageFieldMapping> kapFieldMappingList    = KAPMessageFieldMappingUtil.findAllFieldsByPurposeList(purposes);

			if (kapFieldMappingList == null)
				throw new KSPException(ErrorConstants.KAP07_errorCode, "Sürece ait mapping bulunmadi !!");

			// Parse edilen ve txt şeklinde olan verinin satır satır okunarak, SP ye eklenmesi 
			if (StringUtils.isNotBlank(result)) {
				String[] lines = result.split("\n");
				if (lines != null && lines.length > 0) {
					String[] dataParts;
					SP tempSP = new SP();
					for (String line : lines) {
						line = line.trim();
						dataParts = line.split(KAP_MESSAGE_RESULT_PART_SEPERATOR);
						if (dataParts.length == 1)
							putSimpleData(tempSP, dataParts[0], kapFieldMappingList);
						else
							putObjectData(tempSP, dataParts, kapFieldMappingList, objectFieldMappingList);
					}
					
					spList.add(tempSP);
				}
			}
		}

		return spList;
	}
	
	/**
	 * Basit formdaki satırın, SP e eklenmesini sağlar
	 * 
	 * Örnek : endDateOfEarlyRedemptionDemand¬2022-11-05  (Date)
	 *         issueLimitSecurityType¬8#Yeşil/Sürdürülebilir Temalı Sermaye Piyasası Aracı  (Combo) 
	 * 
	 * @param tempSP
	 * @param keyValueStr
	 * @param kapFieldMapping
	 */
	private static void putSimpleData(SP tempSP, String keyValueStr, Map<String, KAPMessageFieldMapping> kapFieldMapping) {
		String[] keyValueArray = keyValueStr.split(KAP_MESSAGE_RESULT_VALUE_SEPERATOR);
		String key   = keyValueArray[0];
		String value = "";
		if(keyValueArray.length > 1)
			value = keyValueArray[1];
		
		KAPMessageFieldMapping fieldMapping = kapFieldMapping.get(key);
		if (fieldMapping != null) {
			String[] mksProcessFields = fieldMapping.getMksProcessFields();
			for (String mksProcessField : mksProcessFields)
				tempSP.put(mksProcessField, getMKSValue(fieldMapping, value));
		}
	}
	
	
	/**
	 * KAP tarafında obje olarak tanımlanan ifadelerin SP ye liste olarak eklenmesi sağlar
	 * 
	 * Örnek : redemptionByInstalmentsList¬1~exDateForRedemptionByInstalment¬2022-10-13
	 *		   redemptionByInstalmentsList¬1~exchangeRateForRedemptionByInstalment¬12
	 * 
	 * @param tempSP
	 * @param dataParts
	 * @param kapFieldMappingList
	 * @param objectFieldMappingList
	 */
	private static void putObjectData(SP tempSP, String[] dataParts, Map<String, KAPMessageFieldMapping> kapFieldMappingList, Map<String, KAPMessageFieldMapping> objectFieldMappingList) {
		String[] objectKeyPart   = dataParts[0].split(KAP_MESSAGE_RESULT_VALUE_SEPERATOR);
		String[] objectValuePart = dataParts[1].split(KAP_MESSAGE_RESULT_VALUE_SEPERATOR);

		if (objectKeyPart.length != 2 || objectValuePart.length != 2)
			return;

		String objectKey = objectKeyPart[0];
		String objectNum = objectKeyPart[1];
		String key       = objectValuePart[0];
		String value     = objectValuePart[1];
		
		int recordRowNum = 0;
		try {
			recordRowNum = Integer.parseInt(objectNum) - 1;
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, " ");
		}

		KAPMessageFieldMapping fieldMapping    = kapFieldMappingList.get(key);
		KAPMessageFieldMapping objFieldMapping = objectFieldMappingList.get(objectKey);		
		
		if (objFieldMapping != null && fieldMapping != null) {
			String[] mksProcessFields = fieldMapping.getMksProcessFields();
			String mksObjKey = objFieldMapping.getMksProcessField();
			for (String mksProcessField : mksProcessFields) {
				tempSP.put(mksObjKey, recordRowNum, mksProcessField, getMKSValue(fieldMapping, value));
			}
		}
	}
	
	/**
	 * KAP tarafındaki veriyi MKS nin kullanabileceği hale getirir
	 * 
	 * @param fieldMapping
	 * @param value
	 * @return
	 */
	private static String getMKSValue(KAPMessageFieldMapping fieldMapping, String value) {
		try {
			if (StringUtils.isNotBlank(value)) {
				if (fieldMapping.isDate()) {
					value = (new MKKDateTime(MKKDateTimeUtil.parseMKKDateDashFormattedString(value))).toDateString();
				}
				else if (fieldMapping.isComboBox()) {
					String[] comboKeyValueArray = value.split(KAP_MESSAGE_RESULT_COMBO_SEPERATOR);
					if (fieldMapping.isUseComboBoxTextValue())
						return comboKeyValueArray[1];
					else
						return comboKeyValueArray[0];
				}
			}
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, String.format("%s ( %s )  : deger bulunurken hata alinmistir !! KAP'tan gelen deger : %s ", fieldMapping.getMksProcessField(), fieldMapping.getKapMessageField(), value));
		}

		return value;
	}
}