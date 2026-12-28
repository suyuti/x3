package tr.com.mkk.ksp.kapintegration.internal;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.kapintegration.orm.KAPMessageFieldMapping;

public class KAPMessageFieldMappingUtil {

	public static final String FIELD_MAPPING_COMMON_USAGE = "COMMON";
	public static final String FIELD_MAPPING_COVER_USAGE = "COVER";

	public static KAPMessageFieldMapping findByKapMessageField(String kapMessageField) {
		List<KAPMessageFieldMapping> fieldList = CacheHelper.getCacheAllListByCacheName(KAPMessageFieldMapping.class);
		for (KAPMessageFieldMapping kapMessageFieldMapping : fieldList)
			if (StringUtils.equals(kapMessageFieldMapping.getKapMessageField(), kapMessageField)
			        && (StringUtils.equals(kapMessageFieldMapping.getPurpose(), FIELD_MAPPING_COMMON_USAGE) || !kapMessageFieldMapping.isGeneral()))
				return kapMessageFieldMapping;

		return null;
	}

	public static List<KAPMessageFieldMapping> findByPurpose(String purpose) {
		List<KAPMessageFieldMapping> fieldListByPurpose = new ArrayList<>();
		if (StringUtils.isNotEmpty(purpose)) {
			List<KAPMessageFieldMapping> fieldList = CacheHelper.getCacheAllListByCacheName(KAPMessageFieldMapping.class);
			for (KAPMessageFieldMapping kapMessageFieldMapping : fieldList)
				if (kapMessageFieldMapping.getPurpose().contains(purpose))
					fieldListByPurpose.add(kapMessageFieldMapping);
		}

		return fieldListByPurpose;
	}

	public static Map<String, KAPMessageFieldMapping> findByPurposeList(String[] purposeList) {
		return findByPurposeList(purposeList, false);
	}
	
	public static Map<String, KAPMessageFieldMapping> findAllFieldsByPurposeList(String[] purposeList) {
		return findByPurposeList(purposeList, true);
	}
	
	private static Map<String, KAPMessageFieldMapping> findByPurposeList(String[] purposeList, boolean allFields) {
		if (purposeList != null && purposeList.length > 0) {
			List<KAPMessageFieldMapping> fieldList = CacheHelper.getCacheAllListByCacheName(KAPMessageFieldMapping.class);
			HashMap<String, KAPMessageFieldMapping> mapping = new HashMap<>();

			for (KAPMessageFieldMapping kapMessageFieldMapping : fieldList) {
				for (String purpose : purposeList) {
					
					if ((!kapMessageFieldMapping.isGeneral() || allFields)
					        && (kapMessageFieldMapping.getPurpose().contains(purpose) || kapMessageFieldMapping.getPurpose().contains(FIELD_MAPPING_COMMON_USAGE))) {
						mapping.put(kapMessageFieldMapping.getKapMessageField(), kapMessageFieldMapping);
						break;
					}
				}
			}

			return mapping;
		}

		return null;
	}

	public static List<KAPMessageFieldMapping> getGeneralFields() {
		List<KAPMessageFieldMapping> fieldListByPurpose = new ArrayList<>();
		List<KAPMessageFieldMapping> fieldList = CacheHelper.getCacheAllListByCacheName(KAPMessageFieldMapping.class);
		for (KAPMessageFieldMapping kapMessageFieldMapping : fieldList)
			if (kapMessageFieldMapping.isGeneral())
				fieldListByPurpose.add(kapMessageFieldMapping);

		return fieldListByPurpose;
	}

	public static String[] getGeneralFields(String purpose) {
		List<KAPMessageFieldMapping> kapMessageFieldMappingList = findByPurpose(purpose);
		List<String> generalFieldList = new ArrayList<>();
		for (KAPMessageFieldMapping kapMessageFieldMapping : kapMessageFieldMappingList)
			if (kapMessageFieldMapping.isGeneral())
				generalFieldList.addAll(Arrays.asList(kapMessageFieldMapping.getMksProcessFields()));

		return generalFieldList.toArray(new String[generalFieldList.size()]);
	}

	public static List<KAPMessageFieldMapping> getMandatoryFields(String purpose) {
		List<KAPMessageFieldMapping> kapMessageFieldMappingList = findByPurpose(purpose);
		List<KAPMessageFieldMapping> mandatoryFieldList = new ArrayList<>();
		for (KAPMessageFieldMapping kapMessageFieldMapping : kapMessageFieldMappingList)
			if (kapMessageFieldMapping.isMandatory())
				mandatoryFieldList.add(kapMessageFieldMapping);

		return mandatoryFieldList;
	}
}
