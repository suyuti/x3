package tr.com.mkk.ksp.notification.engine;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MAX_QUERY_COUNT;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_CHANNEL;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ECAS_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_INV_NOTIF_STAT;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OPERATION;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_TODAY;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_YESTERDAY;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.PackageUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.instruction.orm.Instruction;
import tr.com.mkk.ksp.notification.internal.BSConstants;
import tr.com.mkk.ksp.notification.internal.BSUtil;
import tr.com.mkk.ksp.notification.internal.constant.InvNotificationChannel;
import tr.com.mkk.ksp.notification.orm.InvNotifOperation;
import tr.com.mkk.ksp.notification.orm.InvNotifRule;
import tr.com.mkk.ksp.notification.orm.InvNotification;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * @author merden
 *
 */
@Component(name = MksComponent.Notification)
public class InvestorNotificationEngine {

	@MksService(serviceName = MksServiceEnum.INV_PREP_ECAS1_SMS_NOTIFICATION)
	public SP processEcas1Sms(SP inSp) throws Exception {
		try {
			int maxCount = Integer.parseInt(inSp.getAsString("MAX_QUERY_COUNT"));
			int packageSize = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode(BSConstants.GENERAL_PARAM_BS130_PACKAGE_SIZE, "20").getKeyValue());

			List<String> packagedList = executeQuery(BSConstants.ECAS1_TYPE, InvNotificationChannel.SMS.getMapValue(), maxCount, false);
			inSp.put(KSPConstants.JOB_QUERY_SIZE, packagedList.size());
			
			MkkLogger.log(MkkLevel.INFO, "INV_PREP_ECAS1_SMS_NOTIFICATION >> size: " + packagedList.size() );

			if (!packagedList.isEmpty())
				PackageUtil.doObjidPackaging(packagedList, packageSize, null, JMSConstants.WEBLOGIC_JMS_NOTIF_INV_PREP_QUEUE, MksServiceEnum.PREPARE_INV_NOTIF_OPERATIONS,
						InvNotifOperation.class, true);
		}
		catch (Exception ex) {
			MkkLogger.log(MkkLevel.WARN, null, ex);
		}

		return new SP();
	}

	@MksService(serviceName = MksServiceEnum.INV_PREP_ECAS1_EMAIL_NOTIFICATION)
	public SP processEcas1Email(SP inSp) throws Exception {
		try {
			int maxCount = Integer.parseInt(inSp.getAsString("MAX_QUERY_COUNT"));
			int packageSize = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode(BSConstants.GENERAL_PARAM_BS130_PACKAGE_SIZE, "20").getKeyValue());

			List<String> packagedList = executeQuery(BSConstants.ECAS1_TYPE, InvNotificationChannel.EMAIL.getMapValue(), maxCount, false);
			inSp.put(KSPConstants.JOB_QUERY_SIZE, packagedList.size());
			
			MkkLogger.log(MkkLevel.INFO, "INV_PREP_ECAS1_EMAIL_NOTIFICATION >> size: " + packagedList.size() );

			if (!packagedList.isEmpty())
				PackageUtil.doObjidPackaging(packagedList, packageSize, null, JMSConstants.WEBLOGIC_JMS_NOTIF_INV_PREP_QUEUE, MksServiceEnum.PREPARE_INV_NOTIF_OPERATIONS,
						InvNotifOperation.class, true);
		}
		catch (Exception ex) {
			MkkLogger.log(MkkLevel.WARN, null, ex);
		}

		return new SP();
	}

	@MksService(serviceName = MksServiceEnum.INV_PREP_ECAS2_SMS_NOTIFICATION)
	public SP processEcas2Sms(SP inSp) throws Exception {
		try {
			int maxCount = Integer.parseInt(inSp.getAsString("MAX_QUERY_COUNT"));
			int packageSize = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode(BSConstants.GENERAL_PARAM_BS130_PACKAGE_SIZE, "20").getKeyValue());

			List<String> packagedList = executeQuery(BSConstants.ECAS2_TYPE, InvNotificationChannel.SMS.getMapValue(), maxCount, false);
			inSp.put(KSPConstants.JOB_QUERY_SIZE, packagedList.size());
			
			MkkLogger.log(MkkLevel.INFO, "INV_PREP_ECAS2_SMS_NOTIFICATION >> size: " + packagedList.size() );

			if (!packagedList.isEmpty())
				PackageUtil.doObjidPackaging(packagedList, packageSize, null, JMSConstants.WEBLOGIC_JMS_NOTIF_INV_PREP_QUEUE, MksServiceEnum.PREPARE_INV_NOTIF_OPERATIONS,
						InvNotifOperation.class, true);
		}
		catch (Exception ex) {
			MkkLogger.log(MkkLevel.WARN, null, ex);
		}

		return new SP();
	}

	@MksService(serviceName = MksServiceEnum.INV_PREP_ECAS2_EMAIL_NOTIFICATION)
	public SP processEcas2Email(SP inSp) throws Exception {
		try {
			int maxCount = Integer.parseInt(inSp.getAsString("MAX_QUERY_COUNT"));
			int packageSize = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode(BSConstants.GENERAL_PARAM_BS130_PACKAGE_SIZE, "20").getKeyValue());

			List<String> packagedList = executeQuery(BSConstants.ECAS2_TYPE, InvNotificationChannel.EMAIL.getMapValue(), maxCount, false);
			inSp.put(KSPConstants.JOB_QUERY_SIZE, packagedList.size());
			
			MkkLogger.log(MkkLevel.INFO, "INV_PREP_ECAS2_EMAIL_NOTIFICATION >> size: " + packagedList.size() );

			if (!packagedList.isEmpty())
				PackageUtil.doObjidPackaging(packagedList, packageSize, null, JMSConstants.WEBLOGIC_JMS_NOTIF_INV_PREP_QUEUE, MksServiceEnum.PREPARE_INV_NOTIF_OPERATIONS,
						InvNotifOperation.class, true);
		}
		catch (Exception ex) {
			MkkLogger.log(MkkLevel.WARN, null, ex);
		}

		return new SP();
	}
	
	
	/* Bundan Sonra TVS Yatırımcı bildirim motorları yer başlangıcı...*/
	@MksService(serviceName = MksServiceEnum.INV_PREP_ECAS1_SMS_NOTIFICATION_FOR_TVS)
	public SP processEcas1SmsForTvs(SP inSp) throws Exception {
		try {
			int maxCount = Integer.parseInt(inSp.getAsString("MAX_QUERY_COUNT"));
			int packageSize = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode(BSConstants.GENERAL_PARAM_BS130_PACKAGE_SIZE, "20").getKeyValue());

			List<String> packagedList = executeQuery(BSConstants.ECAS1_TYPE, InvNotificationChannel.SMS.getMapValue(), maxCount, true);
			inSp.put(KSPConstants.JOB_QUERY_SIZE, packagedList.size());
			
			MkkLogger.log(MkkLevel.INFO, "INV_PREP_ECAS1_SMS_NOTIFICATION_FOR_TVS >> size: " + packagedList.size() );

			if (!packagedList.isEmpty())
				PackageUtil.doObjidPackaging(packagedList, packageSize, null, JMSConstants.WEBLOGIC_JMS_INV_NOTIF_TVS_PREP_QUEUE, MksServiceEnum.PREPARE_INV_NOTIF_OPERATIONS,
						InvNotifOperation.class, true);
		}
		catch (Exception ex) {
			MkkLogger.log(MkkLevel.WARN, null, ex);
		}

		return new SP();
	}

	@MksService(serviceName = MksServiceEnum.INV_PREP_ECAS1_EMAIL_NOTIFICATION_FOR_TVS)
	public SP processEcas1EmailForTvs(SP inSp) throws Exception {
		try {
			int maxCount = Integer.parseInt(inSp.getAsString("MAX_QUERY_COUNT"));
			int packageSize = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode(BSConstants.GENERAL_PARAM_BS130_PACKAGE_SIZE, "20").getKeyValue());

			List<String> packagedList = executeQuery(BSConstants.ECAS1_TYPE, InvNotificationChannel.EMAIL.getMapValue(), maxCount, true);
			inSp.put(KSPConstants.JOB_QUERY_SIZE, packagedList.size());
			
			MkkLogger.log(MkkLevel.INFO, "INV_PREP_ECAS1_EMAIL_NOTIFICATION_FOR_TVS >> size: " + packagedList.size() );

			if (!packagedList.isEmpty())
				PackageUtil.doObjidPackaging(packagedList, packageSize, null, JMSConstants.WEBLOGIC_JMS_INV_NOTIF_TVS_PREP_QUEUE, MksServiceEnum.PREPARE_INV_NOTIF_OPERATIONS,
						InvNotifOperation.class, true);
		}
		catch (Exception ex) {
			MkkLogger.log(MkkLevel.WARN, null, ex);
		}

		return new SP();
	}

	@MksService(serviceName = MksServiceEnum.INV_PREP_ECAS2_SMS_NOTIFICATION_FOR_TVS)
	public SP processEcas2SmsForTvs(SP inSp) throws Exception {
		try {
			int maxCount = Integer.parseInt(inSp.getAsString("MAX_QUERY_COUNT"));
			int packageSize = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode(BSConstants.GENERAL_PARAM_BS130_PACKAGE_SIZE, "20").getKeyValue());

			List<String> packagedList = executeQuery(BSConstants.ECAS2_TYPE, InvNotificationChannel.SMS.getMapValue(), maxCount, true);
			inSp.put(KSPConstants.JOB_QUERY_SIZE, packagedList.size());
			
			MkkLogger.log(MkkLevel.INFO, "INV_PREP_ECAS2_SMS_NOTIFICATION_FOR_TVS >> size: " + packagedList.size() );

			if (!packagedList.isEmpty())
				PackageUtil.doObjidPackaging(packagedList, packageSize, null, JMSConstants.WEBLOGIC_JMS_INV_NOTIF_TVS_PREP_QUEUE, MksServiceEnum.PREPARE_INV_NOTIF_OPERATIONS,
						InvNotifOperation.class, true);
		}
		catch (Exception ex) {
			MkkLogger.log(MkkLevel.WARN, null, ex);
		}

		return new SP();
	}

	@MksService(serviceName = MksServiceEnum.INV_PREP_ECAS2_EMAIL_NOTIFICATION_FOR_TVS)
	public SP processEcas2EmailForTvs(SP inSp) throws Exception {
		try {
			int maxCount = Integer.parseInt(inSp.getAsString("MAX_QUERY_COUNT"));
			int packageSize = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode(BSConstants.GENERAL_PARAM_BS130_PACKAGE_SIZE, "20").getKeyValue());

			List<String> packagedList = executeQuery(BSConstants.ECAS2_TYPE, InvNotificationChannel.EMAIL.getMapValue(), maxCount, true);
			inSp.put(KSPConstants.JOB_QUERY_SIZE, packagedList.size());
			
			
			MkkLogger.log(MkkLevel.INFO, "INV_PREP_ECAS2_EMAIL_NOTIFICATION_FOR_TVS >> size: " + packagedList.size() );

			if (!packagedList.isEmpty())
				PackageUtil.doObjidPackaging(packagedList, packageSize, null, JMSConstants.WEBLOGIC_JMS_INV_NOTIF_TVS_PREP_QUEUE, MksServiceEnum.PREPARE_INV_NOTIF_OPERATIONS,
						InvNotifOperation.class, true);
		}
		catch (Exception ex) {
			MkkLogger.log(MkkLevel.WARN, null, ex);
		}

		return new SP();
	}
	
	
	@MksService(serviceName = MksServiceEnum.INV_MAKE_OPERATIONS_ENGINE_FOR_TVS)
	public SP enginePrepareOperationsForTVS(SP spin) throws KSPException {
		try {	
			spin.put("IS_TVS", true);
			return enginePrepareOperations(spin);			
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}
	/* TVS Yatırımcı bildirim motorları sonu.*/


	@SuppressWarnings("unchecked")
	public List<String> executeQuery(String ecasType, String channel, int maxCount, boolean isTvs) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			MKKDateTime today = new MKKDateTime(true);
			MKKDateTime yesterday = MKKDateTimeUtil.addDays(-1);
			
			List<String> instCodesObjidList = BSUtil.getInsCodesObjidListForTvs();
			
			if(isTvs && instCodesObjidList.isEmpty())
			{
				MkkLogger.log(MkkLevel.WARN, "InvestorNotificationEngine >> executeQuery >> skipping for TVS");
				return new ArrayList<String>();
			}
			

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select ino.objid from InvNotifOperation as ino, InvNotification as ipn ");
			queryBuilder.append(" where ino.invNotifStat = :invNotifStat ");
			queryBuilder.append("	and ipn.objid = ino.invNotificationOid");
			queryBuilder.append(" 	and (ipn.notifCreationDate = to_date(:yesterday, 'YYYYMMDD') or ipn.notifCreationDate = to_date(:today, 'YYYYMMDD'))");
			queryBuilder.append(" 	and ino.ecasType = :ecasType ");
			queryBuilder.append(" 	and ipn.operation = :operation ");
			queryBuilder.append(" 	and ino.packageId is null ");
			if (StringUtils.isNotBlank(channel))
				queryBuilder.append(" and ino.invNotificationChoice.channel = :channel ");
			
			if(!instCodesObjidList.isEmpty()) {
				if(isTvs)
					queryBuilder.append(" and ipn.instCodeOid in (:instCodeOidList) ");
				else
					queryBuilder.append(" and ipn.instCodeOid not in (:instCodeOidList) ");
			}

			Query<String> query = session.createQuery(queryBuilder.toString());
			query.setParameter("invNotifStat", KSPConstants.GIRIS);
			query.setParameter("operation", KSPConstants.EVET);
			query.setParameter("yesterday", yesterday.toString());
			query.setParameter("today", today.toString());
			query.setParameter("ecasType", ecasType);
			if (StringUtils.isNotBlank(channel))
				query.setParameter("channel", channel);
			
			if(!instCodesObjidList.isEmpty()) 
				query.setParameterList("instCodeOidList", instCodesObjidList);


			query.setMaxResults(maxCount);
			return query.list();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}

	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.INV_MAKE_OPERATIONS_ENGINE)
	public SP enginePrepareOperations(SP spin) throws KSPException {
		try {
			int packageSize = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode(BSConstants.GENERAL_PARAM_BS130_PACKAGE_SIZE, "20").getKeyValue());
			Session session = HibernateUtil.getSession();

			MKKDateTime today = new MKKDateTime(true);
			MKKDateTime yesterday = MKKDateTimeUtil.addDays(-1);
			
			boolean isTvs = spin.existsKey("IS_TVS");
			
			List<String> instCodesObjidList = BSUtil.getInsCodesObjidListForTvs();
			
			if(isTvs && instCodesObjidList.isEmpty())
			{
				MkkLogger.log(MkkLevel.WARN, "InvestorNotificationEngine >> enginePrepareOperations >> skipping for TVS");
				return null;
			}

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select ipn.objid from InvNotification as ipn ");
			queryBuilder.append(" 	where (ipn.notifCreationDate = to_date(:yesterday, 'YYYYMMDD') or ipn.notifCreationDate = to_date(:today, 'YYYYMMDD'))");
			queryBuilder.append(" 	and ipn.operation = :operation and ipn.prepareStartDate < sysdate and ipn.packageId is null ");
			if(!instCodesObjidList.isEmpty()) {
				if(isTvs)
					queryBuilder.append(" and ipn.instCodeOid in (:instCodeOidList) ");
				else
					queryBuilder.append(" and ipn.instCodeOid not in (:instCodeOidList) ");
			}

			Query<String> query = session.createQuery(queryBuilder.toString());
			query.setParameter("operation", KSPConstants.MAKE_OPERATION);
			query.setParameter("yesterday", yesterday.toString());
			query.setParameter("today", today.toString());
			
			if(!instCodesObjidList.isEmpty()) 
				query.setParameterList("instCodeOidList", instCodesObjidList);

			query.setMaxResults(spin.get("MAX_QUERY_COUNT").toInteger());

			List<String> packagedList = query.list();
			spin.put(KSPConstants.JOB_QUERY_SIZE, packagedList.size());

			if (!packagedList.isEmpty())
				PackageUtil.doObjidPackaging(packagedList, packageSize, null, isTvs ? JMSConstants.WEBLOGIC_JMS_INV_NOTIF_TVS_PREP_QUEUE : JMSConstants.WEBLOGIC_JMS_NOTIF_INV_PREP_QUEUE, MksServiceEnum.MAKE_INV_NOTIF_OPERATIONS, InvNotification.class, true);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}
		

	@MksService(serviceName = MksServiceEnum.MAKE_INV_NOTIF_OPERATIONS)
	public SP makeInvNotifOperations(SP spIn) throws KSPException {
		String inOid = null;
		SP sp = new SP();
		SP inoSP = new SP();
		SP outSP = new SP();

		try {
			String packageOid = spIn.getAsString("PROCESS_PACKAGE_OID");
			String logPrefix = "InvestorNotificationEngine >> makeInvNotifOperations >> " + " packageOid : " + packageOid;

			List<?> invNotificationList = null;
			try {
				invNotificationList = (List<?>) PackageUtil.getPackageContent(packageOid);
			}
			catch (Exception e) {
				MkkLogger.log(MkkLevel.WARN, logPrefix + " : paket verisi alinamadi !!", e);
				PackageUtil.clearTablePackageOid(InvNotification.class, packageOid);
				outSP.put("PACKAGE_STATUS", KSPConstants.STATUS_CODE_ERROR);
				outSP.put("ERROR_CODE", ErrorConstants.PKG01_errorCode);
				return outSP;
			}

			for (int i = 0; i < invNotificationList.size(); i++) {
				sp.clear();
				inOid = invNotificationList.get(i).toString();
				try {
					MkkLogger.log(MkkLevel.INFO, logPrefix + " : islenen kayit objid : " + inOid);
					sp.put("IN_OID", inOid);
					sp.setServiceName(MksServiceEnum.MAKE_PROCESS_ONE_INV_NOTIFICATION);
					ServiceExecuter.executeInNewTx(sp);
				}
				catch (KSPException e) {
					try {
						inoSP.clear();
						inoSP.put("IN_OID", inOid);
						inoSP.put("USE_IN", "1");
						inoSP.put("INV_NOTIF_STAT", BSConstants.STAT_HATALI);
						inoSP.put("INV_NOTIF_ERROR_DESC", e.getMessage());
						inoSP.put("INV_NOTIF_ERROR_CODE", e.getCode());
						inoSP.put("PACKAGE_ID", packageOid);
						inoSP.setServiceName(MksServiceEnum.BS_UPDATE_NOTIF_BY_PACKAGE_ID);
						ServiceExecuter.executeInNewTx(inoSP);

						outSP.put("PACKAGE_STATUS", KSPConstants.STATUS_CODE_PARTIAL_SUCCESS);

						MkkLogger.log(MkkLevel.WARN, logPrefix + " : " + inOid + " id li kayit hata aldi.", e);
					}
					catch (Exception e1) {
						MkkLogger.log(MkkLevel.WARN, null, e1);
					}
				}
			}

		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "NOTIF_INV_PREP_QUEUE kuyruguna iletilen paket PACKAGE_ID: " + spIn.getAsString("PROCESS_PACKAGE_OID") + " hata aldi", e);
			inoSP.clear();
			inoSP.put("PACKAGE_ID", spIn.getAsString("PROCESS_PACKAGE_OID"));
			inoSP.put("INV_NOTIF_STAT", BSConstants.NOTIF_EXCEPTION);
			inoSP.put("INV_NOTIF_ERROR_DESC", e.getMessage());
			inoSP.put("USE_IN", "1");
			inoSP.setServiceName(MksServiceEnum.BS_UPDATE_NOTIF_BY_PACKAGE_ID);
			ServiceExecuter.executeInNewTx(inoSP);
			ExceptionHandler.throwException(e);
		}

		return outSP;
	}

	@MksService(serviceName = MksServiceEnum.MAKE_PROCESS_ONE_INV_NOTIFICATION)
	public SP makeProcessOneInvNotification(SP spin) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			long startTime = System.currentTimeMillis();

			MkkLogger.log(MkkLevel.INFO, "makeProcessOneInvNotification for instantFlag = 'P' and objid: " + spin.getAsString("IN_OID") + " was started. ");

			InvNotification invNotification = session.get(InvNotification.class, spin.getAsString("IN_OID"));
			Instruction instruction = session.get(Instruction.class, invNotification.getInstOid());

			SP spIns = new SP().convertXmlToSP(HibernateUtil.clobToString(invNotification.getServiceParam()));

			String fromCsdAccOid = instruction.getAccountByFromCsdAccIdOid();
			String toCsdAccOid = instruction.getAccountByToCsdAccIdOid();
			String instCodeOid = instruction.getInstCodeOid();
			String isinMicOid = instruction.getIsinsMicOid();

			boolean makeOperation = BSUtil.checkIsinInSecClassList(instCodeOid, isinMicOid) && BSUtil.checkFromToAccNotEqual(instCodeOid, fromCsdAccOid, toCsdAccOid);

			MkkLogger.log(MkkLevel.INFO, "makeProcessOneInvNotification for instantFlag = 'P' and objid: " + spin.getAsString("IN_OID") + "isMakeOperation: " + makeOperation);

			InvNotifRule invNotifRule  = BSUtil.getInvNotifRule(instCodeOid);
			if (invNotifRule == null) {
				invNotification.setOperation(KSPConstants.HAYIR);
				session.update(invNotification);
				session.flush();
			}
			else {
				if (makeOperation) {
					invNotification.setOperation(KSPConstants.EVET);
					session.update(invNotification);
					List<String[]> registryList = BSUtil.getInvestors(invNotifRule, fromCsdAccOid, toCsdAccOid, instCodeOid);
					BSUtil.createInvNotifOperations(spIns, invNotifRule, registryList, invNotification.getObjid(), instCodeOid, true);
					session.flush();
					HibernateUtil.evict(invNotification);
				}
				else {
					invNotification.setOperation(KSPConstants.HAYIR);
					session.update(invNotification);
					session.flush();
				}
			}

			MkkLogger.log(MkkLevel.INFO,
					"makeProcessOneInvNotification for instantFlag = 'P' and objid: " + spin.getAsString("IN_OID") + " was ended. Total time: " + (System.currentTimeMillis() - startTime));
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}
	
	@MksService(serviceName = MksServiceEnum.INV_PREP_ECAS1_PUSH_NOTIFICATION)
	public SP processEcas1Push(SP inSp) throws KSPException {
		try {
			int maxCount = Integer.parseInt(inSp.getAsString(PARAM_KEY_MAX_QUERY_COUNT));
			int packageSize = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode(BSConstants.GENERAL_PARAM_ECAS1_PUSH_NOTIF_PACKAGE_SIZE, "20").getKeyValue());

			List<String> packagedList = getInvNotifInfos(BSConstants.ECAS1_TYPE, InvNotificationChannel.PUSH.getMapValue(), maxCount);
			inSp.put(KSPConstants.JOB_QUERY_SIZE, packagedList.size());
			
			MkkLogger.log(MkkLevel.INFO, "INV_PREP_ECAS1_PUSH_NOTIFICATION >> size: " + packagedList.size() );

			if (!packagedList.isEmpty())
				PackageUtil.doObjidPackaging(packagedList, packageSize, null, JMSConstants.WEBLOGIC_JMS_NOTIF_INV_PREP_QUEUE, MksServiceEnum.PREPARE_INV_NOTIF_OPERATIONS,
						InvNotifOperation.class, true);
		}
		catch (Exception ex) {
			MkkLogger.log(MkkLevel.WARN, null, ex);
		}

		return new SP();
	}
	
	@MksService(serviceName = MksServiceEnum.INV_PREP_ECAS2_PUSH_NOTIFICATION)
	public SP processEcas2Push(SP inSp) throws KSPException {
		try {
			int maxCount = Integer.parseInt(inSp.getAsString(PARAM_KEY_MAX_QUERY_COUNT));
			int packageSize = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode(BSConstants.GENERAL_PARAM_ECAS2_PUSH_NOTIF_PACKAGE_SIZE, "20").getKeyValue());

			List<String> packagedList = getInvNotifInfos(BSConstants.ECAS2_TYPE, InvNotificationChannel.PUSH.getMapValue(), maxCount);
			inSp.put(KSPConstants.JOB_QUERY_SIZE, packagedList.size());
			
			MkkLogger.log(MkkLevel.INFO, "INV_PREP_ECAS2_PUSH_NOTIFICATION >> size: " + packagedList.size() );

			if (!packagedList.isEmpty())
				PackageUtil.doObjidPackaging(packagedList, packageSize, null, JMSConstants.WEBLOGIC_JMS_NOTIF_INV_PREP_QUEUE, MksServiceEnum.PREPARE_INV_NOTIF_OPERATIONS,
						InvNotifOperation.class, true);
		}
		catch (Exception ex) {
			MkkLogger.log(MkkLevel.WARN, null, ex);
		}

		return new SP();
	}
	
	@SuppressWarnings("unchecked")
	public List<String> getInvNotifInfos(String ecasType, String channel, int maxCount) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			MKKDateTime today = new MKKDateTime(true);
			MKKDateTime yesterday = MKKDateTimeUtil.addDays(-1);

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select ino.objid from InvNotifOperation as ino, InvNotification as ipn ");
			queryBuilder.append(" where ino.invNotifStat = :invNotifStat ");
			queryBuilder.append("	and ipn.objid = ino.invNotificationOid");
			queryBuilder.append(" 	and (ipn.notifCreationDate = to_date(:yesterday, 'YYYYMMDD') or ipn.notifCreationDate = to_date(:today, 'YYYYMMDD'))");
			queryBuilder.append(" 	and ino.ecasType = :ecasType ");
			queryBuilder.append(" 	and ipn.operation = :operation ");
			queryBuilder.append(" 	and ino.packageId is null ");
			
			if (StringUtils.isNotBlank(channel))
				queryBuilder.append(" and ino.invNotificationChoice.channel = :channel ");

			Query<String> query = session.createQuery(queryBuilder.toString());

			query.setParameter(QUERY_PARAM_INV_NOTIF_STAT, 	KSPConstants.GIRIS);
			query.setParameter(QUERY_PARAM_OPERATION, 		KSPConstants.EVET);
			query.setParameter(QUERY_PARAM_YESTERDAY, 		yesterday.toString());
			query.setParameter(QUERY_PARAM_TODAY, 			today.toString());
			query.setParameter(QUERY_PARAM_ECAS_TYPE, 		ecasType);
			
			if (StringUtils.isNotBlank(channel))
				query.setParameter(QUERY_PARAM_CHANNEL, channel);

			query.setMaxResults(maxCount);
			
			return query.list();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return Collections.emptyList();
	}

}