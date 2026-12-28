package tr.com.mkk.ksp.common;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DATASOURCE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ENTITY_OBJECT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ERROR_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LOCK_MODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LOCK_TIMEOUT;

import org.hibernate.LockMode;
import org.hibernate.LockOptions;
import org.hibernate.Session;
import org.hibernate.Session.LockRequest;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.Tools;

@Component(name = MksComponent.Common)
public class EntityUtil {
	
	private static final int WAIT_TIME = 1000;

	/**
	 * İlgili nesneyi veritabanına kaydeder/günceller
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.COMMON_SAVE_OR_UPDATE_ENTITY)
	public SP saveOrUpdateEntity(SP spIn) throws KSPException {
		try {
			String datasource = Tools.defaultIfEmpty(spIn.getAsStringNotFound(PARAM_KEY_DATASOURCE), KSPConstants.MKKDS);
				
			Session session = HibernateUtil.getSession(datasource);

			Object entity = spIn.getAsObject(PARAM_KEY_ENTITY_OBJECT);
			session.saveOrUpdate(entity);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}
	
	/**
	 * İlgili nesneye lock koyar
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.COMMON_LOCK_ENTITY)
	public SP lockEntity(SP spIn) throws KSPException {
		String datasource = Tools.defaultIfEmpty(spIn.getAsStringNotFound(PARAM_KEY_DATASOURCE), KSPConstants.MKKDS);
		Object entity     = spIn.getAsObject(PARAM_KEY_ENTITY_OBJECT);
		LockMode lockMode = spIn.getAsObject(PARAM_KEY_LOCK_MODE, LockMode.class);
		int timeOut       = spIn.get(PARAM_KEY_LOCK_TIMEOUT).toInteger().intValue();
		String errorCode  = Tools.defaultIfEmpty(spIn.getAsStringNotFound(PARAM_KEY_ERROR_CODE), ErrorConstants.M080_errorCode) ;
		
		lockObject(entity, datasource, errorCode, lockMode, timeOut);
		
		return new SP();
	}

	/**
	 * COMMON_SAVE_OR_UPDATE_ENTITY isimli servisi çağırır
	 * 
	 * CAST Bulguları için kullanılmaktadır. (Avoid direct or indirect remote calls inside a loop)
	 * 
	 * @param entity
	 * @throws KSPException
	 */
	public static void saveOrUpdateEntity(Object entity) throws KSPException {
		saveOrUpdateEntity(entity, false);
	}
	
	/**
	 * COMMON_SAVE_OR_UPDATE_ENTITY isimli servisi çağırır
	 * 
	 * CAST Bulguları için kullanılmaktadır. (Avoid direct or indirect remote calls inside a loop)
	 * 
	 * @param entity
	 * @throws KSPException
	 */
	public static void saveOrUpdateEntityWithNewTx(Object entity) throws KSPException {
		saveOrUpdateEntity(entity, true);
	}
	
	/**
	 * COMMON_SAVE_OR_UPDATE_ENTITY isimli servisi çağırır
	 * 
	 * CAST Bulguları için kullanılmaktadır. (Avoid direct or indirect remote calls inside a loop)
	 * 
	 * @param entity
	 * @param isNewTx
	 * @throws KSPException
	 */
	private static void saveOrUpdateEntity(Object entity, boolean isNewTx) throws KSPException {
		SP entitySP = new SP();
		entitySP.setServiceName(MksServiceEnum.COMMON_SAVE_OR_UPDATE_ENTITY);
		entitySP.putObject(PARAM_KEY_ENTITY_OBJECT, entity);
		if(isNewTx)
			ServiceExecuter.executeInNewTx(entitySP);
		else
			ServiceExecuter.execute(entitySP);
	}
	
	/**
	 *ilgili nesneyi sıfırlar 
	 * 
	 * @param spIn
	 */
	@MksService(serviceName = MksServiceEnum.COMMON_REFRESH_ENTITY)
	public static void refreshEntity(SP spIn) throws KSPException {
		
		try {
			Object entity     = spIn.getAsObject(PARAM_KEY_ENTITY_OBJECT);
			Session session   = HibernateUtil.getSession();
			session.refresh(entity);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}	
	}
	
	public static void refreshEntity(Object entity) throws KSPException {
		SP entitySP = new SP();
		entitySP.setServiceName(MksServiceEnum.COMMON_REFRESH_ENTITY);
		entitySP.putObject(PARAM_KEY_ENTITY_OBJECT, entity);
		ServiceExecuter.execute(entitySP);
	}
	
	/**
	 * COMMON_SAVE_OR_UPDATE_ENTITY isimli servisini DATASOURCE parametresi ile çağırır
	 * 
	 * @param entity
	 * @param datasource
	 * @throws KSPException
	 */
	public static void saveOrUpdateEntity(Object entity, String datasource) throws KSPException {
		SP entitySP = new SP();
		entitySP.setServiceName(MksServiceEnum.COMMON_SAVE_OR_UPDATE_ENTITY);
		entitySP.putObject(PARAM_KEY_ENTITY_OBJECT, entity);
		entitySP.putObject(PARAM_KEY_DATASOURCE   , datasource);
		ServiceExecuter.execute(entitySP);
	}
	
	/**
	 * UPGRADE_NOWAIT parametresi ile lock koyar
	 * 
	 * @param obj
	 * @throws KSPException
	 */
	public static void lockObjectWithNoWait(Object obj) throws KSPException {
		lockObject(obj, "", "", LockMode.UPGRADE_NOWAIT, 0);
	}
	
	/**
	 * PESSIMISTIC_WRITE parametresi ile lock koyar
	 * 
	 * CAST Bulguları için kullanılmaktadır. (Avoid direct or indirect remote calls inside a loop)
	 * 
	 * @param obj
	 * @throws KSPException
	 */
	public static void lockObjectWithRetry(Object obj, int retryCount) throws KSPException {
		lockObject(obj, "", "", LockMode.PESSIMISTIC_WRITE, retryCount * WAIT_TIME);
	}
	
	public static void lockObject(Object obj, String datasource, String errorCode, LockMode lockMode, int timeOut) throws KSPException {
		try {
			Session session = HibernateUtil.getSession(Tools.defaultIfEmpty(datasource, KSPConstants.MKKDS));
			
			LockRequest lockRequest = session.buildLockRequest(LockOptions.UPGRADE);
			lockRequest.setLockMode(lockMode);
			if(timeOut > 0)
				lockRequest.setTimeOut(timeOut);
			
			lockRequest.lock(obj);
			session.refresh(obj);
		}
		catch (Exception e) {
			throw new KSPException(Tools.defaultIfEmpty(errorCode, ErrorConstants.M080_errorCode), "İşleminiz gerçekleştirilemedi, tekrar deneyiniz.");
		}
	}
	
	/**
	 * COMMON_LOCK_ENTITY isimli servisi çağırır
	 * 
	 * UPGRADE_NOWAIT parametresi ile lock koyar
	 * 
	 * CAST Bulguları için kullanılmaktadır. (Avoid direct or indirect remote calls inside a loop)
	 * 
	 * @param entity
	 * @throws KSPException
	 */
	public static void lockObjectWithNoWaitByServiceCall(Object entity) throws KSPException {
		lockObjectByServiceCall(entity, KSPConstants.MKKDS, ErrorConstants.M080_errorCode, LockMode.UPGRADE_NOWAIT, 0);
	}
	
	/**
	 * COMMON_LOCK_ENTITY isimli servisi çağırır
	 * 
	 * UPGRADE_NOWAIT parametresi ile lock koyar
	 * 
	 * CAST Bulguları için kullanılmaktadır. (Avoid direct or indirect remote calls inside a loop)
	 * 
	 * @param entity
	 * @param datasource (optional)
	 * @param errorCode  (optional)
	 * @throws KSPException
	 */
	public static void lockObjectWithNoWaitByServiceCall(Object entity, String datasource, String errorCode) throws KSPException {
		lockObjectByServiceCall(entity, datasource, errorCode, LockMode.UPGRADE_NOWAIT, 0);
	}
	
	/**
	 * COMMON_LOCK_ENTITY isimli servisi çağırır
	 * 
	 * CAST Bulguları için kullanılmaktadır. (Avoid direct or indirect remote calls inside a loop)
	 * 
	 * @param entity
	 * @param datasource (optional)
	 * @param errorCode  (optional)
	 * @param lockMode   
	 * @param timeOut    
	 * @throws KSPException
	 */
	public static void lockObjectByServiceCall(Object entity, String datasource, String errorCode, LockMode lockMode, int timeOut) throws KSPException {
		SP lockSP = new SP();
		lockSP.setServiceName(MksServiceEnum.COMMON_LOCK_ENTITY);
		lockSP.putObject(PARAM_KEY_ENTITY_OBJECT, entity);
		lockSP.putObject(PARAM_KEY_DATASOURCE   , datasource);
		lockSP.putObject(PARAM_KEY_LOCK_MODE    , lockMode);
		lockSP.putObject(PARAM_KEY_LOCK_TIMEOUT , timeOut);
		lockSP.putObject(PARAM_KEY_ERROR_CODE   , errorCode);
		
		ServiceExecuter.execute(lockSP);
	}

}