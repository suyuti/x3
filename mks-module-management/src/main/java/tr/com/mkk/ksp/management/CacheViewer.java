package tr.com.mkk.ksp.management;

import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.cache.CacheClusterUtil;
import tr.com.mkk.ksp.core.conf.ConfigurationFacade;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.management.orm.CacheUpdateLogs;

@Component(name = MksComponent.Management)
public class CacheViewer {

	@MksService(serviceName = MksServiceEnum.LOG_CACHE_REFRESH)
	public SP saveToCacheUpdateLog(SP spIn) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			String entityName = spIn.getAsString("ENTITY_NAME");
			String oldCacheContent = spIn.getAsStringNotFound("OLD_CACHE_CONTENT");
			String newCacheContent = spIn.getAsString("NEW_CACHE_CONTENT");
			String messageOid = spIn.getAsStringNotFound("MESSAGE_OID");

			CacheUpdateLogs updateLogs = new CacheUpdateLogs();
			updateLogs.setInstanceName(ConfigurationFacade.getInstance().getProperty("serverName"));
			updateLogs.setEntityName(entityName);
			if (oldCacheContent != null)
				updateLogs.setOldCacheContent(HibernateUtil.stringToClob(oldCacheContent));
			if (newCacheContent != null)
				updateLogs.setNewCacheContent(HibernateUtil.stringToClob(newCacheContent));
			updateLogs.setRequestDate(new MKKDateTime().getTime());
			updateLogs.setMessageOid(messageOid);

			session.save(updateLogs);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	@MksService(serviceName = MksServiceEnum.MANAGEMENT_WRITE_CACHE_CONTENT)
	public SP writeCacheContent(SP spIn) throws KSPException {
		try {
			String entityName = spIn.getAsString("ENTITY_NAME");
			String instanceName = spIn.getAsString("INSTANCE_NAME");
			String messageOid = spIn.getAsStringNotFound("MESSAGE_OID");
			String userCode = spIn.getAsStringNotFound("USER_CODE");

			CacheClusterUtil.writeCacheContent(instanceName, entityName, messageOid, userCode);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}
}
