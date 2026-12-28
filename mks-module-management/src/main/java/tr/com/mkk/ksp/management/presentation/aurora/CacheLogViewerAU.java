package tr.com.mkk.ksp.management.presentation.aurora;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.management.internal.ManagementConstants;
import tr.com.mkk.ksp.management.orm.CacheUpdateLogs;

public class CacheLogViewerAU extends AuroraScreenUI {

	/**
	 * Service Name : MKK_CACHE_LOG_INFO
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_CACHE_LOG_INFO, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_CACHE_LOG_INFO)
 public static CSBag cacheLogInfo(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			String cacheClassName = inBag.get("ENTITY_NAME").toString();
			String instanceName = inBag.get("INSTANCE_NAME").toString();
			String requestDate = inBag.get("REQUEST_DATE").toString();
			String messageID = inBag.get("MESSAGE_ID").toString();

			if (StringUtils.isBlank(messageID)) {
				if (StringUtils.isBlank(cacheClassName))
					ExceptionHandler.throwCSException("Entity Adı boş geçilemez");

				if (StringUtils.isBlank(requestDate))
					ExceptionHandler.throwCSException("Talep Tarihi boş geçilemez");
			}
			else {
				instanceName = "";
				requestDate = "";
			}

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select cacheUpdateInfo, user.mbrUsercode ");
			queryBuilder.append("  from CacheUpdateLogs cacheUpdateInfo, Message m, MbrUser user");
			queryBuilder.append(" where cacheUpdateInfo.messageOid = m.objid ");
			queryBuilder.append("   and user.objid = m.sdrUsercodeOid ");

			if (StringUtils.isNotBlank(messageID))
				queryBuilder.append(" and m.messageId = :messageId ");

			if (StringUtils.isNotBlank(cacheClassName))
				queryBuilder.append(" and cacheUpdateInfo.entityName = :cacheClassName");

			if (StringUtils.isNotBlank(instanceName))
				queryBuilder.append(" and cacheUpdateInfo.instanceName = :instanceName ");

			if (StringUtils.isNotBlank(requestDate))
				queryBuilder.append(" and trunc(cacheUpdateInfo.requestDate) = :requestDate");

			queryBuilder.append(" order by cacheUpdateInfo.requestDate desc");

			Session session = HibernateUtil.getSession();
			Query<Object[]> query = session.createQuery(queryBuilder.toString());

			if (StringUtils.isNotBlank(messageID))
				query.setParameter("messageId", messageID);

			if (StringUtils.isNotBlank(cacheClassName))
				query.setParameter("cacheClassName", cacheClassName);

			if (StringUtils.isNotBlank(instanceName))
				query.setParameter("instanceName", instanceName);

			if (StringUtils.isNotBlank(requestDate))
				query.setParameter("requestDate", new MKKDateTime(requestDate).getTime());

			List<Object[]> cacheUpdateInfoList = query.list();

			String userCode;
			CacheUpdateLogs cacheUpdateInfo;
			for (int i = 0; i < cacheUpdateInfoList.size(); i++) {
				cacheUpdateInfo = (CacheUpdateLogs) cacheUpdateInfoList.get(i)[0];
				userCode = String.valueOf(cacheUpdateInfoList.get(i)[1]);
				outBag.put("CACHE_UPDATE_LOG_LIST", i, "ENTITY_NAME", cacheUpdateInfo.getEntityName());
				outBag.put("CACHE_UPDATE_LOG_LIST", i, "INSTANCE_NAME", cacheUpdateInfo.getInstanceName());
				outBag.put("CACHE_UPDATE_LOG_LIST", i, "OLD_CACHE_CONTENT", HibernateUtil.clobToString(cacheUpdateInfo.getOldCacheContent()));
				outBag.put("CACHE_UPDATE_LOG_LIST", i, "NEW_CACHE_CONTENT", HibernateUtil.clobToString(cacheUpdateInfo.getNewCacheContent()));
				outBag.put("CACHE_UPDATE_LOG_LIST", i, "REQUEST_DATE", MKKDateTimeUtil.formatAsDateTimeSlash(cacheUpdateInfo.getRequestDate()));
				outBag.put("CACHE_UPDATE_LOG_LIST", i, "USER_CODE", userCode);
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * Service Name : MKK_CACHE_WRITE_CACHE_CONTENT
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_MANAGEMENT_WRITE_CACHE_CONTENT)
 public static CSBag writeCacheContent(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			SP messageSP = createMessage(inBag, KSPConstants.MANAGE, ManagementConstants.CACHE_VIEWER_PURPOSE);
			
			String messageID = messageSP.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_ID);
			String cacheClassName = inBag.get("ENTITY_NAME").toString();
			String instanceName = inBag.get("INSTANCE_NAME").toString();
			String userCode = CSSession.getSession().getSessionParameter("CORE_USERNAME").toString();

			if (StringUtils.isBlank(cacheClassName))
				ExceptionHandler.throwCSException("Entity Adı boş geçilemez");

			SP serviceSP = new SP();
			serviceSP.setServiceName(MksServiceEnum.MANAGEMENT_WRITE_CACHE_CONTENT);
			serviceSP.put("ENTITY_NAME", cacheClassName);
			serviceSP.put("INSTANCE_NAME", instanceName);
			serviceSP.put("USER_CODE", userCode);
			serviceSP.put("MESSAGE_OID", messageSP.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID));
			ServiceExecuter.execute(serviceSP);
			
			outBag.put("MESSAGE_ID", messageID);

			createSuccessScreenMessage(outBag, messageID, "Bu mesajID ile sorgulayabilirsiniz.");
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

}