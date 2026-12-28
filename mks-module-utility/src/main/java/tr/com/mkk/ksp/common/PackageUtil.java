package tr.com.mkk.ksp.common;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map.Entry;
import java.util.UUID;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import com.hazelcast.map.IMap;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.orm.ProcessPackage;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Common)
public class PackageUtil {

	private static final String PACKAGE_OID_CACHE = "PACKAGE_OID_CACHE";

	public static final String PROCESS_UNIQUE_ID = "PROCESS_UNIQUE_ID";
	
	public static final String NO_PACKAGE = " paket verisi alinamadi !!";
	
	public static final String PROCESS_PACKAGE = " >> PackageId[ %s ] >> ";

	public static void doObjidPackaging(List<?> packagedList, int packageSize, String msgFuncOid, String businessQueue, MksServiceEnum businessService, Class<?> entityClass,
			boolean isNewTx) throws KSPException {

		doObjidPackaging(packagedList, packageSize, null, msgFuncOid, businessQueue, businessService, entityClass, isNewTx);
	}

	public static void doObjidPackaging(List<?> packagedList, int packageSize, SP optionalSP, String msgFuncOid, String businessQueue, MksServiceEnum businessService, Class<?> entityClass,
	        boolean isNewTx) throws KSPException {

		HashMap<String, List<?>> packageMap = doPackaging(packagedList, packageSize, optionalSP, msgFuncOid, businessQueue, businessService, isNewTx);

		for (Entry<String, List<?>> packageEntry : packageMap.entrySet())
			updateTablePackageOid(entityClass, packageEntry.getKey(), packageEntry.getValue());
	}

	public static String doPackagingWithCache(List<?> packagedList, int packageSize, SP optionalSP, String msgFuncOid, String businessQueue,
	        MksServiceEnum businessService, boolean isNewTx) throws KSPException {

		// Process Unique ID
		String processUniqueId = UUID.randomUUID().toString();

		// Packaging process
		HashMap<String, List<?>> returnPackageMap = doPackaging(packagedList, packageSize, optionalSP, msgFuncOid, businessQueue, businessService, isNewTx, processUniqueId);

		// Cache package oids
		IMap<Object, Object> packageOidCache = CacheHelper.getHazelcastMap(PACKAGE_OID_CACHE);
		List<String> packageOidList = new ArrayList<>();
		for (String packageOid : returnPackageMap.keySet())
			packageOidList.add(packageOid);

		packageOidCache.put(processUniqueId, packageOidList);
		
		return processUniqueId;
	}

	public static HashMap<String, List<?>> doPackaging(List<?> packagedList, int packageSize, SP optionalSP, String msgFuncOid, String businessQueue,
	        MksServiceEnum businessService, boolean isNewTx) throws KSPException {

		return doPackaging(packagedList, packageSize, optionalSP, msgFuncOid, businessQueue, businessService, isNewTx, "");
	}

	@SuppressWarnings({ "unchecked", "rawtypes" })
	private static HashMap<String, List<?>> doPackaging(List<?> packagedList, int packageSize, SP optionalSP, String msgFuncOid, String businessQueue,
	        MksServiceEnum businessService, boolean isNewTx, String processUniqueId) throws KSPException {

		Session session;
		String packageOid;
		int size = 0;
		int index = 0;
		int toIndex = 0;
		HashMap<String, List<?>> returnPackageMap = new HashMap<String, List<?>>();

		try {
			session = HibernateUtil.getSession();
			size = packagedList.size();

			if (size == 0 || packagedList.isEmpty())
				throw new IllegalArgumentException("List içinde paketlenecek veri bulunamadi...!");

			while (index < size) {
				toIndex = (index + packageSize) > size ? size : index + packageSize;
				ProcessPackage processPackage = new ProcessPackage();
				List<?> subList = new ArrayList(packagedList.subList(index, toIndex));
				processPackage.setData(HibernateUtil.objectToBlob(subList));
				processPackage.setPackageSize(toIndex - index);
				processPackage.setRedeliveryCount(1);
				processPackage.setMsgFuncOid(msgFuncOid);
				processPackage.setOpStat(KSPConstants.OP_STAT_GIRIS);
				processPackage.setPackageDate(new MKKDateTime().getDateTime());
				processPackage.setServiceName(businessService.toString());
				processPackage.setQueueName(businessQueue);
				session.save(processPackage);
				session.flush();
				index = toIndex;
				packageOid = processPackage.getObjid();
				returnPackageMap.put(packageOid, subList);

				MkkLogger.log(MkkLevel.INFO, "doPackaging (List) >> packageOid : " + packageOid + " : Paketleme islemi yapildi.");

				SP executeSP = new SP();
				executeSP.put("PROCESS_PACKAGE_OID", packageOid);
				executeSP.put("IS_NEW_TX", isNewTx);
				executeSP.put(PROCESS_UNIQUE_ID, processUniqueId);
				if (optionalSP != null)
					executeSP.putAll(optionalSP);

				executeSP.setServiceName(businessService);
				ServiceExecuter.executeInQueue(executeSP, businessQueue);

				MkkLogger.log(MkkLevel.INFO,
						"doPackaging (List) >> packageOid : " + packageOid + " : Servis cagirimi yapildi. businessQueue : " + businessQueue + ", businessService " + businessService);
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return returnPackageMap;
	}

	public static Object getPackageContent(String packageOid) throws KSPException {
		try {
			return HibernateUtil.blobToObject(getProcessPackage(packageOid).getData());
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "packageOid: " + packageOid + PackageUtil.NO_PACKAGE, e);
			ExceptionHandler.throwException(e);
		}
		return null;
	}

	@SuppressWarnings("unchecked")
	private static ProcessPackage getProcessPackage(String packageOid) throws KSPException {
		Query<ProcessPackage> query = null;
		List<ProcessPackage> list = null;
		int size = 0;
		int a = 100;
		try {
			Session session = HibernateUtil.getSession();

			MkkLogger.log(MkkLevel.INFO, "getProcessPackage >> packageOid : " + packageOid);

			while (size == 0 && a > 0) {
				query = session.createQuery("select p from ProcessPackage p where p.objid =:objid ");
				query.setParameter("objid", packageOid);
				list = query.list();
				size = list.size();
				if (size == 0)
					Thread.sleep(100);
				a--;
			}

			if (a < 99)
				MkkLogger.log(MkkLevel.INFO, "getProcessPackage >> packageOid : " + packageOid + " : Try counter = " + a);

			return (ProcessPackage) list.get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}

	@MksService(serviceName = MksServiceEnum.COMMON_UPDATE_PACKAGE_STATUS)
	public SP updatePackageStatus(SP sp) throws KSPException {
		SP spOut = null;
		try {
			spOut = new SP();
			Session session = HibernateUtil.getSession();
			ProcessPackage processPackage = getProcessPackage(sp.getAsString("PROCESS_PACKAGE_OID"));

			if (StringUtils.equals(processPackage.getOpStat(), KSPConstants.STATUS_CODE_SUCCESS) || StringUtils.equals(processPackage.getOpStat(), KSPConstants.STATUS_CODE_PARTIAL_SUCCESS)) {
				spOut.put("IS_PROCESSED", true);
				MkkLogger.log(MkkLevel.INFO, "PackageUtil >> updatePackageStatus >> PROCESS_PACKAGE_OID: " + processPackage.getObjid() + " OP_STAT: " + processPackage.getOpStat());
			}
			else {
				MkkLogger.log(MkkLevel.INFO, "PackageUtil >> updatePackageStatus >> PROCESS_PACKAGE_OID: " + processPackage.getObjid() + " OLD OP_STAT: " + processPackage.getOpStat()
						+ " NEW OP_STAT: " + sp.getAsString("PROCESS_PACKAGE_STATUS"));
				processPackage.setOpStat(sp.getAsString("PROCESS_PACKAGE_STATUS"));
				if (StringUtils.equals(KSPConstants.STATUS_CODE_REDELIVERY, sp.getAsString("PROCESS_PACKAGE_STATUS")))
					processPackage.setRedeliveryCount(processPackage.getRedeliveryCount() + 1);
				if (sp.existsAndNotBlank("ERROR_CODE")) {
					processPackage.setErrorCode(sp.getAsString("ERROR_CODE"));
				}
				session.update(processPackage);
				session.flush();

				if (processPackage.getOpStat().equals(KSPConstants.STATUS_CODE_ERROR)) {
					MkkLogger.log(MkkLevel.ERROR, "ERROR >> PackageUtil >> PROCESS_PACKAGE_OID: " + processPackage.getObjid() + " islenirken hata aldi. ERROR_CODE: " + processPackage.getErrorCode()
							+ " SERVICE_NAME: " + processPackage.getServiceName() + " QUEUE_NAME: " + processPackage.getQueueName());
				}

			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spOut;
	}

	public static SP updatePackageStatusInNewTx(String packageOid, String packageStatus) throws KSPException {
		return updatePackageStatusInNewTx(packageOid, packageStatus, null);
	}

	public static SP updatePackageStatusInNewTx(String packageOid, String packageStatus, String errorCode) throws KSPException {
		SP sp = new SP();
		sp.put("PROCESS_PACKAGE_OID", packageOid);
		sp.put("PROCESS_PACKAGE_STATUS", packageStatus);
		sp.put("ERROR_CODE", errorCode);
		sp.setServiceName(MksServiceEnum.COMMON_UPDATE_PACKAGE_STATUS);
		return ServiceExecuter.executeInNewTx(sp);
	}

	public static void updateTablePackageOid(Class<?> entityClass, String packageOid, List<?> objidList) throws KSPException {
		int tempIndex = 0;
		int tempToIndex = 0;
		int size = objidList.size();
		List<?> objidSubList;
		String tableName = HibernateUtil.getTableName(entityClass);

		if (tableName == null)
			throw (new KSPException(entityClass.getName() + " icin tanimli tablo adi bulunamamistir !"));

		String updateSql = "update " + tableName + " set package_id = :packageOid where objid in (:objids)";

		try {
			Session session = HibernateUtil.getSession();

			// sql in ifadesi max 1000 kayit icin calismaktadir.
			while (tempIndex < size) {
				tempToIndex = (tempIndex + 1000) > size ? size : tempIndex + 1000;
				objidSubList = objidList.subList(tempIndex, tempToIndex);
				tempIndex = tempToIndex;
				session.createSQLQuery(updateSql).setParameterList("objids", objidSubList).setParameter("packageOid", packageOid).executeUpdate();

				if (packageOid != null)
					MkkLogger.log(MkkLevel.INFO, "updateTablePackageOid >> packageOid : " + packageOid + " : " + tableName + " tablosundan secilen kayitlar paketlendi.");
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	public static void clearTablePackageOid(Class<?> entityClass, String packageOid) throws KSPException {
		String tableName = HibernateUtil.getTableName(entityClass);

		if (tableName == null)
			throw (new KSPException(entityClass.getName() + " icin tanimli tablo adi bulunamamistir !"));

		String updateSql = "update " + tableName + " set package_id = null where package_id = :packageOid";

		try {
			int updatedRecordCount = HibernateUtil.getSession().createSQLQuery(updateSql).setParameter("packageOid", packageOid).executeUpdate();

			MkkLogger.log(MkkLevel.INFO, "clearTablePackageOid >> packageOid : " + packageOid + " : " + tableName
					+ " tablosunda yer alan kayitlarin packageOid leri bosaltilmistir, update edilen kayit sayisi : " + updatedRecordCount);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	public static void clearTablePackageOid(Class<?> entityClass, String columnName, List<String> objidList) throws KSPException {
		int tempIndex = 0;
		int tempToIndex = 0;
		int size = objidList.size();
		List<?> objidSubList;
		String tableName = HibernateUtil.getTableName(entityClass);

		if (tableName == null)
			throw (new KSPException(entityClass.getName() + " icin tanimli tablo adi bulunamamistir !"));

		String updateSql = String.format("update %s set %s = null where objid in (:objids)", tableName, columnName);

		try {
			Session session = HibernateUtil.getSession();

			// sql in ifadesi max 1000 kayit icin calismaktadir.
			while (tempIndex < size) {
				tempToIndex = (tempIndex + 1000) > size ? size : tempIndex + 1000;
				objidSubList = objidList.subList(tempIndex, tempToIndex);
				tempIndex = tempToIndex;
				session.createSQLQuery(updateSql)
				        .setParameterList("objids", objidSubList)
				        .executeUpdate();
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}
}