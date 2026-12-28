package tr.com.mkk.ksp.core.model;

import tr.com.mkk.ksp.common.orm.Language;
import tr.com.mkk.ksp.core.cache.CacheHelper;

public class LanguageModel {

	public Language findLanguageByCode(String languageCode) {
		return CacheHelper.findByField(Language.class, "languageCode", languageCode);
	}

	public Language findLanguageByDesc(String languageDesc) {
		return CacheHelper.findByField(Language.class, "languageDesc", languageDesc);
	}
}