/*
 * Created on 07.Nis.2006
 *
 * To change the template for this generated file go to
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.notification;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.intface.KSPParameterConstants;
import tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.InstructionCodeModel;
import tr.com.mkk.ksp.core.model.NotificationTemplateModel;
import tr.com.mkk.ksp.instruction.orm.InstructionCode;
import tr.com.mkk.ksp.notification.internal.BSUtil;
import tr.com.mkk.ksp.notification.internal.InvNotifRuleField;
import tr.com.mkk.ksp.notification.orm.InstCodeSecClass;
import tr.com.mkk.ksp.notification.orm.InvNotifRule;
import tr.com.mkk.ksp.notification.orm.InvNotifRuleLog;
import tr.com.mkk.ksp.notification.orm.NotificationSimpleTemplate;
import tr.com.mkk.ksp.notification.orm.NotificationTemplate;
import tr.com.mkk.ksp.securities.orm.SecClasses;

@Component(name = MksComponent.Notification)
public class BS110 {
	
	private static final String SEC_CLASSES_LISTCONTENT = "SEC_CLASSES_LISTCONTENT";

	@MksService(serviceName = MksServiceEnum.NOTIFICATION_CREATE_NOTIF_RULE)
	public SP createInvNotifRule(SP spIn) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			InstructionCode instCode = new InstructionCodeModel().findByInstCode(spIn.getAsString("INST_CODE"));
			if (instCode == null)
				throw new KSPException(ErrorConstants.BS102_errorCode, "Geçerli bir talimat kodu seçiniz.");

			NotificationSimpleTemplate notifTemplate = new NotificationTemplateModel().findNotificationTemplateByTemplateCode(spIn.getAsString("NOTIF_TEMPLATE_CODE"));
			if (notifTemplate == null)
				throw new KSPException(ErrorConstants.BS103_errorCode, "Geçerli bir şablon kodu seçiniz.");

			if (spIn.getSize(SEC_CLASSES_LISTCONTENT) == 0)
				throw new KSPException(ErrorConstants.BS104_errorCode, "İşlem Yapılacak Kıymet Sınıfları bilgisi zorunludur");

			String instantFlag = spIn.getAsString("INSTANT_FLAG");
			if (instantFlag.equals(KSPConstants.MAKE_OPERATION) && StringUtils.isEmpty(spIn.getAsString("POSTPONE_TIME")))
				throw new KSPException(ErrorConstants.BS117_errorCode, "Erteleme Süresi bilgisi zorunludur");

			InvNotifRule notifRule = new InvNotifRule();
			notifRule.setInstCodeOid(instCode.getObjid());
			notifRule.setNotifTemplateOid(notifTemplate.getObjid());
			notifRule.setInstantFlag(instantFlag);
			notifRule.setInfoCollectServiceName(spIn.getAsString("INFO_COLL_SERVICE_NAME"));
			notifRule.setBusinessServiceName(spIn.getAsString("BUSINESS_SERVICE_NAME"));
			notifRule.setEcasType(spIn.getAsString("ECAS_TYPE"));
			notifRule.setEcas2RcvFlag(spIn.get("ECAS2_FLAG").toBoolean() ? KSPConstants.EVET : null);
			notifRule.setDifferentAccounts(spIn.get("DIFF_SEND_RCV_ACC").toBoolean() ? KSPConstants.EVET : KSPConstants.HAYIR);
			if (instantFlag.equals(KSPConstants.MAKE_OPERATION))
				notifRule.setPostponeTime(spIn.get("POSTPONE_TIME").toInteger());
			else
				notifRule.setPostponeTime(0);

			session.save(notifRule);
			session.flush();

			List<String> secClassList = new ArrayList<>();
			SP executeSP = new SP();
			executeSP.setServiceName(MksServiceEnum.SERVICE_MKS_ADD_INV_INST_CODE_SEC_CLASSES);
			for (int i = 0; i < spIn.getSize(SEC_CLASSES_LISTCONTENT); i++) {
				
				executeSP.put(KSPParameterConstants.PARAM_KEY_MKK_INST_CODE_OID, notifRule.getInstCodeOid());
				executeSP.put(KSPParameterConstants.PARAM_KEY_SEC_CLASS_CODE_OID, spIn.getAsString(SEC_CLASSES_LISTCONTENT, i, KSPParameterConstants.PARAM_KEY_CORE_NAME));
				ServiceExecuter.execute(executeSP);

				secClassList.add(spIn.getAsString(SEC_CLASSES_LISTCONTENT, i, KSPParameterConstants.PARAM_KEY_CORE_VALUE));
			}

			notifRule.setSecClassesStr(String.join(",", secClassList));

			session.update(notifRule);
			session.flush();

			addInvNotifRuleLog("", notifRule.getObjid(), spIn.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID), false);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}
	
	
	/**
	 * 
	 * Service: SERVICE_MKS_ADD_INV_INST_CODE_SEC_CLASSES
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */	
	@MksService(serviceName = MksServiceEnum.SERVICE_MKS_ADD_INV_INST_CODE_SEC_CLASSES)
	public static SP addInvInstSecClass(SP spIn) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			InstCodeSecClass instCodeSecClass = new InstCodeSecClass();
			instCodeSecClass.setInstCodeOid(spIn.getAsString(KSPParameterConstants.PARAM_KEY_MKK_INST_CODE_OID));
			instCodeSecClass.setSecClass(CacheHelper.getCacheByOid(spIn.getAsString(KSPParameterConstants.PARAM_KEY_SEC_CLASS_CODE_OID), SecClasses.class));
			session.save(instCodeSecClass);

			session.flush();
			
			
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}
	
	private void deleteInvInstSecClasses(String instCodeOid) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("update InstCodeSecClass i set i.recordStatus =:recordStatus where i.instCodeOid=:instCodeOid ");
			query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_INST_CODE_OID, instCodeOid);
			query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_RECORD_STATUS, KSPConstants.STATUS_DELETED);
			query.executeUpdate();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	/**
	 * 
	 * Service: SERVICE_MKS_DELETE_INV_INST_CODE_SEC_CLASS
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */	
	@MksService(serviceName = MksServiceEnum.SERVICE_MKS_DELETE_INV_INST_CODE_SEC_CLASS)
	public SP deleteInvInstSecClassesByOid(SP spIn) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("update InstCodeSecClass i set i.recordStatus =:recordStatus where i.objid=:objid ");
			query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_OBJID, KSPParameterConstants.PARAM_KEY_OBJID);
			query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_RECORD_STATUS, KSPConstants.STATUS_DELETED);
			query.executeUpdate();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}

	@MksService(serviceName = MksServiceEnum.NOTIFICATION_UPDATE_NOTIF_RULE)
	public SP updateInvNotifRule(SP spIn) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			InvNotifRule notifRule = session.get(InvNotifRule.class, spIn.getAsString("OBJID"));
			if (notifRule == null)
				throw new KSPException(ErrorConstants.BS101_errorCode, "Talimat Koduna ait Kural tanımı bulanamamıştır.");

			NotificationSimpleTemplate notifTemplate = new NotificationTemplateModel().findNotificationTemplateByTemplateCode(spIn.getAsString("NOTIF_TEMPLATE_CODE"));
			if (notifTemplate == null)
				throw new KSPException(ErrorConstants.BS103_errorCode, "Geçerli bir şablon kodu seçiniz.");

			if (spIn.getSize(SEC_CLASSES_LISTCONTENT) == 0)
				throw new KSPException(ErrorConstants.BS104_errorCode, "İşlem Yapılacak Kıymet Sınıfları bilgisi zorunludur");

			String instantFlag = spIn.getAsString("INSTANT_FLAG");
			if (instantFlag.equals(KSPConstants.MAKE_OPERATION) && StringUtils.isEmpty(spIn.getAsString("POSTPONE_TIME")))
				throw new KSPException(ErrorConstants.BS117_errorCode, "Erteleme Süresi bilgisi zorunludur");

			// Clone current object for log
			InvNotifRule currentNotifRule = (InvNotifRule) notifRule.clone();

			// Update current notifRule
			notifRule.setNotifTemplateOid(notifTemplate.getObjid());
			notifRule.setInstantFlag(instantFlag);
			notifRule.setInfoCollectServiceName(spIn.getAsString("INFO_COLL_SERVICE_NAME"));
			notifRule.setBusinessServiceName(spIn.getAsString("BUSINESS_SERVICE_NAME"));
			notifRule.setEcasType(spIn.getAsString("ECAS_TYPE"));
			notifRule.setEcas2RcvFlag(spIn.get("ECAS2_FLAG").toBoolean() ? KSPConstants.EVET : null);
			notifRule.setDifferentAccounts(spIn.get("DIFF_SEND_RCV_ACC").toBoolean() ? KSPConstants.EVET : KSPConstants.HAYIR);
			if (instantFlag.equals(KSPConstants.MAKE_OPERATION))
				notifRule.setPostponeTime(spIn.get("POSTPONE_TIME").toInteger());
			else
				notifRule.setPostponeTime(0);

			session.update(notifRule);

			// Get current secClasses for log
			List<String> currentSecClassList = new ArrayList<>();
			List<InstCodeSecClass> instCodeSecClasses = BSUtil.getInstCodeSecClassList(currentNotifRule.getInstCodeOid());
			boolean isExists;
			SP executeSP = new SP();
			executeSP.setServiceName(MksServiceEnum.SERVICE_MKS_DELETE_INV_INST_CODE_SEC_CLASS);
			for (InstCodeSecClass instCodeSecClass : instCodeSecClasses) {
				currentSecClassList.add(instCodeSecClass.getSecClass().getSecClassDesc());

				isExists = false;
				for (int i = 0; i < spIn.getSize(SEC_CLASSES_LISTCONTENT); i++) {
					if (instCodeSecClass.getSecClass().getObjid().equals(spIn.getAsString(SEC_CLASSES_LISTCONTENT, i, KSPParameterConstants.PARAM_KEY_CORE_NAME))) {
						isExists = true;
						break;
					}
				}

				if (!isExists) {
					executeSP.put(KSPParameterConstants.PARAM_KEY_OBJID, instCodeSecClass.getObjid());
					ServiceExecuter.execute(executeSP);
				}
			}

			List<String> newSecClassList = new ArrayList<>();
			String secClassOid;
			executeSP = new SP();
			executeSP.setServiceName(MksServiceEnum.SERVICE_MKS_ADD_INV_INST_CODE_SEC_CLASSES);
			for (int i = 0; i < spIn.getSize(SEC_CLASSES_LISTCONTENT); i++) {
				isExists = false;
				secClassOid = spIn.getAsString(SEC_CLASSES_LISTCONTENT, i, KSPParameterConstants.PARAM_KEY_CORE_NAME);
				for (InstCodeSecClass instCodeSecClass : instCodeSecClasses) {
					if (instCodeSecClass.getSecClass().getObjid().equals(secClassOid)) {
						isExists = true;
						break;
					}
				}

				if (!isExists) {					
					executeSP.put(KSPParameterConstants.PARAM_KEY_MKK_INST_CODE_OID, currentNotifRule.getInstCodeOid());
					executeSP.put(KSPParameterConstants.PARAM_KEY_SEC_CLASS_CODE_OID, secClassOid);
					ServiceExecuter.execute(executeSP);
				}

				newSecClassList.add(spIn.getAsString(SEC_CLASSES_LISTCONTENT, i, KSPParameterConstants.PARAM_KEY_CORE_VALUE));
			}

			session.flush();

			currentNotifRule.setSecClassesStr(String.join(",", currentSecClassList));
			notifRule.setSecClassesStr(String.join(",", newSecClassList));

			addInvNotifRuleLog(currentNotifRule.getObjid(), notifRule.getObjid(), spIn.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID), false);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	@MksService(serviceName = MksServiceEnum.NOTIFICATION_DELETE_NOTIF_RULE)
	public SP deleteInvNotifRule(SP spIn) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			InvNotifRule notifRule = session.get(InvNotifRule.class, spIn.getAsString("OBJID"));
			if (notifRule == null)
				throw new KSPException(ErrorConstants.BS101_errorCode, "Talimat Koduna ait Kural tanımı bulanamamıştır.");

			notifRule.setRecordStatus(KSPConstants.STATUS_DELETED);
			session.update(notifRule);
			
			deleteInvInstSecClasses(notifRule.getInstCodeOid());
			
			session.flush();

			addInvNotifRuleLog(notifRule.getObjid(), "", spIn.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID), true);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	private void addInvNotifRuleLog(String currentNotifRuleOid, String newNotifRuleOid, String msgIdOid, boolean isDeleted) throws KSPException {
		try {
			SP executeSP = new SP();
			executeSP.setServiceName(MksServiceEnum.SERVICE_MKS_ADD_INV_NOTIF_RULE_LOG);
			executeSP.put(KSPParameterConstants.PARAM_KEY_IS_DELETED, isDeleted);
			executeSP.put(KSPParameterConstants.PARAM_KEY_MSG_ID_OID, msgIdOid);
			executeSP.put(KSPParameterConstants.PARAM_KEY_CURRENT_NOTIF_RULE_OID, currentNotifRuleOid);
			executeSP.put(KSPParameterConstants.PARAM_KEY_NEW_NOTIF_RULE_OID, newNotifRuleOid);
			ServiceExecuter.execute(executeSP);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}
	
	
	/**
	 * 
	 * Service: SERVICE_MKS_ADD_INV_NOTIF_RULE_LOG
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */	
	@MksService(serviceName = MksServiceEnum.SERVICE_MKS_ADD_INV_NOTIF_RULE_LOG)
	public static SP addInvNotifRuleLog(SP spIn) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			String msgIdOid = spIn.getAsString(KSPParameterConstants.PARAM_KEY_MSG_ID_OID);
			boolean isDeleted = spIn.get(KSPParameterConstants.PARAM_KEY_IS_DELETED).toBoolean();

			if (isDeleted) {
				InvNotifRule currentNotifRule = session.get(InvNotifRule.class, spIn.getAsString(KSPParameterConstants.PARAM_KEY_CURRENT_NOTIF_RULE_OID));
				InvNotifRuleLog ruleLog = new InvNotifRuleLog();
				ruleLog.setFieldName(InvNotifRuleField.INST_CODE.toString());
				ruleLog.setMsgIdOid(msgIdOid);
				ruleLog.setOpDate(new MKKDateTime().getDateTime());
				ruleLog.setOldValue(getInstCode(currentNotifRule.getInstCodeOid()));
				ruleLog.setNewValue("Silindi");

				session.save(ruleLog);
				session.flush();
			}
			else {
				SP executeSP = new SP();
				executeSP.setServiceName(MksServiceEnum.SERVICE_MKS_ADD_INV_NOTIF_RULE_LOG_BY_FIELD);
				executeSP.put(KSPParameterConstants.PARAM_KEY_CURRENT_NOTIF_RULE_OID, spIn.getAsString(KSPParameterConstants.PARAM_KEY_CURRENT_NOTIF_RULE_OID));
				executeSP.put(KSPParameterConstants.PARAM_KEY_NEW_NOTIF_RULE_OID, spIn.getAsString(KSPParameterConstants.PARAM_KEY_NEW_NOTIF_RULE_OID));
				executeSP.put(KSPParameterConstants.PARAM_KEY_MESSAGE_OID, msgIdOid);

				for (InvNotifRuleField invNotifRuleField : InvNotifRuleField.values()) {
					executeSP.put(KSPParameterConstants.PARAM_KEY_RULE_NAME, invNotifRuleField.toString());
					ServiceExecuter.execute(executeSP);
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}
	
	@MksService(serviceName = MksServiceEnum.SERVICE_MKS_ADD_INV_NOTIF_RULE_LOG_BY_FIELD)
	public static SP addInvNotifRuleLogByField(SP spIn) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			InvNotifRuleField invNotifRuleField = InvNotifRuleField.valueOf(spIn.getAsString(KSPParameterConstants.PARAM_KEY_RULE_NAME));
			InvNotifRule currentNotifRule = null;
			InvNotifRule newNotifRule = null;
			if(spIn.existsAndNotBlank(KSPParameterConstants.PARAM_KEY_CURRENT_NOTIF_RULE_OID))
				currentNotifRule =  session.get(InvNotifRule.class, spIn.getAsString(KSPParameterConstants.PARAM_KEY_CURRENT_NOTIF_RULE_OID));
			if(spIn.existsAndNotBlank(KSPParameterConstants.PARAM_KEY_NEW_NOTIF_RULE_OID))
				newNotifRule = session.get(InvNotifRule.class, spIn.getAsString(KSPParameterConstants.PARAM_KEY_NEW_NOTIF_RULE_OID));

			InvNotifRuleLog ruleLog = new InvNotifRuleLog();
			ruleLog.setFieldName(invNotifRuleField.toString());
			ruleLog.setMsgIdOid(spIn.getAsString(KSPParameterConstants.PARAM_KEY_MESSAGE_OID));
			ruleLog.setOpDate(new MKKDateTime().getDateTime());
			ruleLog.setOldValue(getFieldValue(currentNotifRule, invNotifRuleField));
			ruleLog.setNewValue(getFieldValue(newNotifRule, invNotifRuleField));
			session.save(ruleLog);
			session.flush();
			
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}
	

	private static String getFieldValue(InvNotifRule notifRule, InvNotifRuleField invNotifRuleField) {
		if(notifRule == null)
			return "";
		
		switch (invNotifRuleField) {
		case INST_CODE:
			return getInstCode(notifRule.getInstCodeOid());
		case TEMPLATE_CODE:
			return CacheHelper.getCacheByOid(notifRule.getNotifTemplateOid(), NotificationTemplate.class, NotificationSimpleTemplate.class).getTemplateCode();
		case INFO_COLLECT_SERVICE_NAME:
			return notifRule.getInfoCollectServiceName();
		case BUSINESS_SERVICE_NAME:
			return notifRule.getBusinessServiceName();
		case INSTANT_FLAG:
			return notifRule.getInstantFlag();
		case SEC_CLASSES:
			return notifRule.getSecClassesStr();
		case ECAS_TYPE:
			return notifRule.getEcasType();
		case ECAS2_RCV_FLAG:
			return notifRule.getEcas2RcvFlag();
		case DIFF_ACCOUNTS:
			return notifRule.getDifferentAccounts();
		default:
			return "";
		}
	}

	private static String getInstCode(String instCodeOid) {
		InstructionCode instructionCode = CacheHelper.getCacheByOid(instCodeOid, InstructionCode.class);
		if (instructionCode != null)
			return instructionCode.getInstCode();

		return "";
	}
}