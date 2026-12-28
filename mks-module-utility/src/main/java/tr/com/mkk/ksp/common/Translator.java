package tr.com.mkk.ksp.common;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KEY_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LANGUAGE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TABLE_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TRANSLATION;

import java.text.MessageFormat;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.enums.Language;
import tr.com.mkk.ksp.common.enums.TranslatedTable;
import tr.com.mkk.ksp.common.orm.I18N;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Common)
public class Translator {

	private Translator() {
	};
	
	@MksService(serviceName = MksServiceEnum.COMMON_GET_TRANSLATION)
	public static SP getTranslation(SP spIn) throws KSPException {
		SP spOut = new SP();

		try {
			String translation = getTranslation(spIn.getAsString(PARAM_KEY_TABLE_NAME), spIn.getAsString(PARAM_KEY_KEY_CODE), spIn.getAsString(PARAM_KEY_LANGUAGE));
			spOut.put(PARAM_KEY_TRANSLATION, translation);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}
	
	public static String translate(TranslatedTable tableName, String keyCode, String lang, String defaultValue, Object... arguments) {
		String translation = "";
		try {
			Language language = Language.getLanguageFromDBValue(lang);
			if (language.equals(Language.TURKISH))
				translation = defaultValue;
			else
				translation = getTranslation(tableName.name(), keyCode, language.getDbValue());
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "Translator.translate failed !! >> " + e.getMessage());
		}

		translation = StringUtils.defaultString(translation, defaultValue);
		return arguments != null ? MessageFormat.format(translation, arguments) : translation;
	}
	
	public static String translateMenuPage(String pageName, String lang) {
		try {
			return getTranslation(TranslatedTable.MKK_MENU_PAGES.name(), pageName, lang);	
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "Translator.translateMenuPage failed !! >> " + e.getMessage());
		}
	
		return "";
	}

	public static String translateErrorCode(KSPException kspExc, String lang) {
		return translateErrorCode(kspExc.getCode(), kspExc.getSimpleMessage(), lang, true);
	}

	public static String translateErrorCode(String errorCode, String errorDesc, String lang, boolean byServiceCall) {
		try {
			Language language = Language.getLanguageFromDBValue(lang);
			if (language.equals(Language.TURKISH))
				return errorDesc;

			String translation;
			if (byServiceCall) {
				SP spIn = new SP();
				spIn.setServiceName(MksServiceEnum.COMMON_GET_TRANSLATION);
				spIn.put(PARAM_KEY_TABLE_NAME, TranslatedTable.ERROR_CODES.name());
				spIn.put(PARAM_KEY_KEY_CODE  , errorCode);
				spIn.put(PARAM_KEY_LANGUAGE  , lang);

				translation = ServiceExecuter.executeInNewTx(spIn).getAsStringNotFound(PARAM_KEY_TRANSLATION);
			}
			else
				translation = getTranslation(TranslatedTable.ERROR_CODES.name(), errorCode, lang);

			return StringUtils.defaultString(translation, errorDesc);
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "Translator.translateErrorCode failed !! >> " + e.getMessage());
		}

		return errorDesc;
	}

	@SuppressWarnings("unchecked")
	public static String getTranslation(String tableName, String keyCode, String language) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			Query<I18N> query = session.createQuery("select i from I18N i where i.tableName = :tableName and i.keyCode = :keyCode and i.language = :language");
			query.setParameter("tableName"	, tableName);
			query.setParameter("keyCode"	, keyCode);
			query.setParameter("language"	, language);
			List<I18N> list = query.list();
			if (!list.isEmpty())
				return list.get(0).getText();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return "";
	}
	
	@SuppressWarnings("unchecked")
	public static Map<String, String> getTranslationMap(TranslatedTable tableName, Language language) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			Query<I18N> query = session.createQuery("select i from I18N i where i.tableName = :tableName and i.language = :language");
			query.setParameter("tableName", tableName.name());
			query.setParameter("language" , language.getDbValue());
			List<I18N> list = query.list();
			
			if(!list.isEmpty())
				return list.stream().collect(Collectors.toMap(I18N::getKeyCode, I18N::getText));
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return Collections.emptyMap();
	}
}