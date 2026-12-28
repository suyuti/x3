package tr.com.mkk.ksp.management.presentation.aurora;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.*;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.orm.GeneralParam;
import tr.com.mkk.ksp.common.orm.GeneralParamEntry;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.management.internal.ManagementConstants;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

public class GeneralParamsAU extends AuroraScreenUI implements ErrorConstants {

	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_COMMON_LOAD_GENERAL_PARAM, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_COMMON_LOAD_GENERAL_PARAM)
	public static CSBag loadGeneralParam(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			String keyCode = inBag.get(PARAM_KEY_KEY_CODE).toString();
			boolean isAllApplicationParams = inBag.get("IS_ONLY_APP_PARAMS").toBoolean();

			Session session = HibernateUtil.getSession();

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select gp from GeneralParam gp");
			queryBuilder.append(" where 1=1");

			if (isAllApplicationParams)
				queryBuilder.append(" and gp.paramType = 'U'");

			if (StringUtils.isNotBlank(keyCode))
				queryBuilder.append(" and upper(gp.keyCode) like :keyCode");

			queryBuilder.append(" order by gp.keyCode asc");

			Query<GeneralParam> query = session.createQuery(queryBuilder.toString());
			if (StringUtils.isNotBlank(keyCode))
				query.setParameter("keyCode", "%" + keyCode.toUpperCase() + "%");

			List<GeneralParam> list = query.list();
			GeneralParam generalParam;
			for (int i = 0; i < list.size(); i++) {
				generalParam = list.get(i);
				outBag.put(PARAM_KEY_TABLE, i, PARAM_KEY_OBJID,         generalParam.getObjid());
				outBag.put(PARAM_KEY_TABLE, i, PARAM_KEY_KEY_CODE,      generalParam.getKeyCode());
				outBag.put(PARAM_KEY_TABLE, i, PARAM_KEY_KEY_VALUE,     generalParam.getKeyValue());
				outBag.put(PARAM_KEY_TABLE, i, PARAM_KEY_ENCRYPTED,     generalParam.isEncrypted() ? KSPConstants.EVET_TEXT : KSPConstants.HAYIR_TEXT);
				outBag.put(PARAM_KEY_TABLE, i, PARAM_KEY_PARAM_TYPE,    generalParam.getParamType());
				outBag.put(PARAM_KEY_TABLE, i, PARAM_KEY_KEY_DESC,      StringUtils.trimToEmpty(generalParam.getKeyDesc()));
				outBag.put(PARAM_KEY_TABLE, i, PARAM_KEY_UPDATE_REASON, generalParam.getUpdateReason());
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}
	
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_COMMON_LOAD_GENERAL_PARAM_ENTRIES, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_COMMON_LOAD_GENERAL_PARAM_ENTRIES)
	public static CSBag loadGeneralParamEntries(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			String paramType = inBag.get(PARAM_KEY_PARAM_TYPE).toString();
			String opStat = inBag.get(PARAM_KEY_OP_STAT).toString();

			Session session = HibernateUtil.getSession();

			Query<GeneralParamEntry> query = session.createQuery("select gpe from GeneralParamEntry gpe where gpe.paramType = :paramType and opStat = :opStat");
			query.setParameter("paramType", paramType);
			query.setParameter("opStat", opStat);
			
			GeneralParamEntry generalParamEntry;
			List<GeneralParamEntry> list = query.list();
			for (int i = 0; i < list.size(); i++) {
				generalParamEntry = list.get(i);
				outBag.put(PARAM_KEY_TABLE, i, PARAM_KEY_OBJID,         generalParamEntry.getObjid());
				outBag.put(PARAM_KEY_TABLE, i, PARAM_KEY_KEY_CODE,      generalParamEntry.getKeyCode());
				outBag.put(PARAM_KEY_TABLE, i, PARAM_KEY_KEY_VALUE,     generalParamEntry.getKeyValue());
				outBag.put(PARAM_KEY_TABLE, i, PARAM_KEY_KEY_DESC,      StringUtils.trimToEmpty(generalParamEntry.getKeyDesc()));
				outBag.put(PARAM_KEY_TABLE, i, PARAM_KEY_PARAM_TYPE,    generalParamEntry.getParamType());
				outBag.put(PARAM_KEY_TABLE, i, PARAM_KEY_OP_STAT,       generalParamEntry.getOpStat());
				outBag.put(PARAM_KEY_TABLE, i, PARAM_KEY_UPDATE_REASON, generalParamEntry.getUpdateReason());
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_COMMON_LOAD_PARAM_DATA, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_COMMON_LOAD_PARAM_DATA)
	public static CSBag loadParamData(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		try {
			Session session = HibernateUtil.getSession();

			// Genel Parametre ile ilgili bilgilere ulaşılır.
			Query<GeneralParam> query = session.createQuery("select GeneralParam from GeneralParam as GeneralParam where GeneralParam.keyCode=:keyCode");
			query.setParameter("keyCode", inBag.get(PARAM_KEY_KEY_CODE).toString());

			List<GeneralParam> list = query.list();
			
			if (!list.isEmpty()) {
				GeneralParam generalParam = list.get(0);
				outBag.put(PARAM_KEY_OBJID,         generalParam.getObjid());
				outBag.put(PARAM_KEY_KEY_CODE,      generalParam.getKeyCode());
				outBag.put(PARAM_KEY_KEY_VALUE,     generalParam.getKeyValue());
				outBag.put(PARAM_KEY_ENCRYPTED,       generalParam.isEncrypted() ? "1" : "0");
				outBag.put(PARAM_KEY_PARAM_TYPE,    generalParam.getParamType());
				outBag.put(PARAM_KEY_KEY_DESC,      StringUtils.defaultString(generalParam.getKeyDesc(), " "));
				outBag.put(PARAM_KEY_UPDATE_REASON, generalParam.getUpdateReason());
			}
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
			handleException(e);
		}

		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_COMMON_ADD_GENERAL_PARAM)
	public static CSBag addGeneralParam(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			String objid        = inBag.get(PARAM_KEY_OBJID).toString();
			String keyCode      = inBag.get(PARAM_KEY_KEY_CODE).toString();
			String keyValue     = inBag.get(PARAM_KEY_KEY_VALUE).toString();
			String keyDesc      = inBag.get(PARAM_KEY_KEY_DESC).toString();
			String encryted     = inBag.get(PARAM_KEY_ENCRYPTED).toString();
			String paramType    = inBag.get(PARAM_KEY_PARAM_TYPE).toString();
			String updateReason = inBag.get(PARAM_KEY_UPDATE_REASON).toString();
			
			if (StringUtils.isBlank(keyCode))
				ExceptionHandler.throwCSException("Parametre Kodu boş bırakılamaz");

			if (StringUtils.isBlank(keyValue))
				ExceptionHandler.throwCSException("Parametre Değeri boş bırakılamaz");

			if (StringUtils.isBlank(keyDesc))
				ExceptionHandler.throwCSException("Parametre Açıklaması boş bırakılamaz.");

			if (StringUtils.isBlank(paramType))
				ExceptionHandler.throwCSException("Parametre Türü boş bırakılamaz.");

			if (StringUtils.isBlank(updateReason))
				ExceptionHandler.throwCSException("Güncelleme Nedeni boş bırakılamaz.");

			String purpose = ManagementConstants.GENERAL_PARAM_PARAM_TYPE_SYSTEM.equals(paramType) ? ManagementConstants.PURPOSE_GENERAL_PARAM_SYSTEM
			        : ManagementConstants.PURPOSE_GENERAL_PARAM_APP;

			SP messageSP = createMessage(inBag, KSPConstants.MANAGE, purpose);

			SP serviceSP = new SP(messageSP);
			serviceSP.put(PARAM_KEY_KEY_CODE,      keyCode);
			serviceSP.put(PARAM_KEY_KEY_VALUE,     keyValue);
			serviceSP.put(PARAM_KEY_KEY_DESC,      keyDesc);
			serviceSP.put(PARAM_KEY_ENCRYPTED,     encryted);
			serviceSP.put(PARAM_KEY_PARAM_TYPE,    paramType);
			serviceSP.put(PARAM_KEY_UPDATE_REASON, updateReason);
			
			if (StringUtils.isNotBlank(objid)) {
				serviceSP.put(PARAM_KEY_OBJID, objid);
				serviceSP.setServiceName(MksServiceEnum.MKK_COMMON_UPDATE_GENERAL_PARAM);
			}
			else
				serviceSP.setServiceName(MksServiceEnum.MKK_COMMON_ADD_GENERAL_PARAM);
			
			ServiceExecuter.execute(serviceSP);

			createSuccessScreenMessage(outBag, messageSP.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_ID));
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}
	
	@AuroraService(serviceName = AuroraServiceEnum.MKK_COMMON_DELETE_GENERAL_PARAM)
	public static CSBag deleteGeneralParam(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		try {
			String objid = inBag.get(PARAM_KEY_OBJID).toString();
			String paramType = inBag.get(PARAM_KEY_PARAM_TYPE).toString();
			
			String purpose = ManagementConstants.GENERAL_PARAM_PARAM_TYPE_SYSTEM.equals(paramType) ? ManagementConstants.PURPOSE_GENERAL_PARAM_SYSTEM
			        : ManagementConstants.PURPOSE_GENERAL_PARAM_APP;
			
			SP spOut = createMessage(inBag, KSPConstants.MANAGE, purpose);

			spOut.put(PARAM_KEY_OBJID, objid);
			spOut.setServiceName(MksServiceEnum.MKK_COMMON_DELETE_GENERAL_PARAM);
			ServiceExecuter.execute(spOut);

			createSuccessScreenMessage(outBag, spOut.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_ID));
		}
		catch (Exception e) {
			handleException(e);
		}
		
		return outBag;
	}
	
	@AuroraService(serviceName = AuroraServiceEnum.MKK_COMMON_APPROVE_GENERAL_PARAM)
	public static CSBag approveGeneralParam(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		try {
			String purpose = ManagementConstants.GENERAL_PARAM_PARAM_TYPE_SYSTEM.equals(inBag.get(PARAM_KEY_PARAM_TYPE).toString()) ? ManagementConstants.PURPOSE_APPROVE_GENERAL_PARAM_SYSTEM
			        : ManagementConstants.PURPOSE_APPROVE_GENERAL_PARAM_APP;
			
			SP serviceSP = createMessage(inBag, KSPConstants.MANAGE, purpose);
			serviceSP.setServiceName(MksServiceEnum.MKK_COMMON_APPROVE_GENERAL_PARAM);
			
			SP spOut;
			boolean isChecked = false;
			for (int i = 0; i < inBag.getSize(PARAM_KEY_ENTRY_LIST); i++) {
				if(inBag.get(PARAM_KEY_ENTRY_LIST,i, PARAM_KEY_CHECK).toBoolean()) {
					isChecked = true;
					serviceSP.put(PARAM_KEY_ENTRY_OID, inBag.get(PARAM_KEY_ENTRY_LIST,i, PARAM_KEY_OBJID).toString());
					spOut = ServiceExecuter.executeInNewTx(serviceSP);
					
					// Remove old object
					if (spOut.existsAndNotBlank("DELETED_OID"))
						CacheUtil.removeCacheObject(GeneralParam.class, spOut.getAsString("DELETED_OID"));

					// Add new object
					if (spOut.existsAndNotBlank("NEW_OID"))
						CacheUtil.refreshCacheObject(GeneralParam.class, spOut.getAsString("NEW_OID"));
				}
			}
			
			if(!isChecked)
				ExceptionHandler.throwCSException("Lütfen iptal edilecek en az 1 kayıt seçiniz");

			createSuccessScreenMessage(outBag, serviceSP.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_ID));
		}
		catch (Exception e) {
			handleException(e);
		}
		
		return outBag;
	}
	
	@AuroraService(serviceName = AuroraServiceEnum.MKK_COMMON_CANCEL_GENERAL_PARAM)
	public static CSBag cancelGeneralParam(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		try {
			String purpose = ManagementConstants.GENERAL_PARAM_PARAM_TYPE_SYSTEM.equals(inBag.get(PARAM_KEY_PARAM_TYPE).toString()) ? ManagementConstants.PURPOSE_APPROVE_GENERAL_PARAM_SYSTEM
			        : ManagementConstants.PURPOSE_APPROVE_GENERAL_PARAM_APP;
			
			SP serviceSP = createMessage(inBag, KSPConstants.MANAGE, purpose);
			serviceSP.setServiceName(MksServiceEnum.MKK_COMMON_CANCEL_GENERAL_PARAM);
			
			boolean isChecked = false;
			for (int i = 0; i < inBag.getSize(PARAM_KEY_ENTRY_LIST); i++) {
				if(inBag.get(PARAM_KEY_ENTRY_LIST,i, PARAM_KEY_CHECK).toBoolean()) {
					isChecked = true;
					serviceSP.put(PARAM_KEY_ENTRY_OID, inBag.get(PARAM_KEY_ENTRY_LIST,i, PARAM_KEY_OBJID).toString());
					ServiceExecuter.executeInNewTx(serviceSP);
				}
			}
			
			if(!isChecked)
				ExceptionHandler.throwCSException("Lütfen iptal edilecek en az 1 kayıt seçiniz");
			
			createSuccessScreenMessage(outBag, serviceSP.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_ID));
		}
		catch (Exception e) {
			handleException(e);
		}
		
		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_COMMON_GET_GENERAL_PARAM, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_COMMON_GET_GENERAL_PARAM)
	public static CSBag getGeneralParamValue(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		
		try {
			String generalParamKey = inBag.get(PARAM_KEY_GENERAL_PARAM_KEY).toString();
			String defaultValue    = inBag.existsBagKey(PARAM_KEY_DEFAULT_VALUE) ? inBag.get(PARAM_KEY_DEFAULT_VALUE).toString() : "";

			GeneralParam generalParam = CacheUtil.getGeneralParamByKeyCode(generalParamKey, defaultValue);

			outBag.put(PARAM_KEY_VALUE      , generalParam.getKeyValue());
			outBag.put(PARAM_KEY_DESCRIPTION, generalParam.getKeyDesc());
			
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}
	
	@AuroraService(serviceName = AuroraServiceEnum.MKK_COMMON_GET_GENERAL_PARAM_WARNING_MSG)
	public static CSBag getGeneralParamWarningMsg(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		try {
			List<String> keyList = new ArrayList<>();
			for (int i = 0; i < inBag.getSize(PARAM_KEY_ENTRY_LIST); i++) {
				if (inBag.get(PARAM_KEY_ENTRY_LIST, i, PARAM_KEY_CHECK).toBoolean())
					keyList.add(inBag.get(PARAM_KEY_ENTRY_LIST, i, PARAM_KEY_KEY_CODE).toString());
			}

			if (!keyList.isEmpty()) {
				String warningMsg = "";
				if (keyList.size() == 1)
					warningMsg = keyList.get(0).concat(" parametresinde işlem yaptınız.\nDevam etmek istiyor musunuz?");
				else
					warningMsg = String.join(", ", keyList).concat(" parametrelerinde işlem yaptınız.\nDevam etmek istiyor musunuz?");

				outBag.put(PARAM_KEY_MESSAGE, warningMsg);
			}
			else
				ExceptionHandler.throwCSException("Lütfen işleme devam edebilmek için en az 1 kayıt seçiniz");
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}
}