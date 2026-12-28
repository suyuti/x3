package tr.com.mkk.ksp.management.presentation.aurora;


import java.util.Date;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.Restrictions;
import org.hibernate.type.DateType;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.utility.mks.constants.PaginationConstants;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.management.internal.ManagementConstants;
import tr.com.mkk.ksp.management.internal.ManagementUtil;
import tr.com.mkk.ksp.management.orm.DeferredQueueMessage;

public class DeferredQueueMessageControlAU extends AuroraScreenUI {

	/**
	 * Aurora Service Name : MKK_GET_DEFERRED_QUEUE_MESSAGE_LIST
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */

	@SuppressWarnings({ "unchecked", "deprecation" })
	@AuroraService(serviceName = AuroraServiceEnum.MKK_GET_DEFERRED_QUEUE_MESSAGE_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_GET_DEFERRED_QUEUE_MESSAGE_LIST)
	public static CSBag getDeferredQueueMessageList(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			String messageID = "";
			if (StringUtils.isEmpty(inBag.get("START_DATE").toString()))
				ExceptionHandler.throwCSException("Başlangıç Tarihi zorunludur.");

			if (StringUtils.isEmpty(inBag.get("END_DATE").toString()))
				ExceptionHandler.throwCSException("Bitiş Tarihi zorunludur.");

			Date startDate = new MKKDateTime(inBag.get("START_DATE").toString()).getTime();
			Date endDate = new MKKDateTime(inBag.get("END_DATE").toString()).getTime();
			String queueName = inBag.get("QUEUE_NAME").toString();
			String serviceName = inBag.get("SERVICE_NAME").toString();

			Criteria queryCriteria = HibernateUtil.getSession().createCriteria(DeferredQueueMessage.class);
			queryCriteria.add(Restrictions.eq("opStat", KSPConstants.OP_STAT_GIRIS));

			if (StringUtils.isNotBlank(messageID))
				queryCriteria.add(Restrictions.eq("messageID", messageID));
			else {
				queryCriteria.add(Restrictions.sqlRestriction("trunc(RECEIVED_DATE) between ? and ?", new Date[] { startDate, endDate },
				        new DateType[] { org.hibernate.type.StandardBasicTypes.DATE, org.hibernate.type.StandardBasicTypes.DATE }));

				if (StringUtils.isNotBlank(queueName))
					queryCriteria.add(Restrictions.eq("queueName", queueName));

				if (StringUtils.isNotBlank(serviceName))
					queryCriteria.add(Restrictions.eq("serviceName", serviceName));
			}

			queryCriteria.addOrder(Order.desc("receivedDate"));

			int maxRowCount = PaginationConstants.PAGINATION_MAX_ROW_COUNT_DEFAULT_VALUE;
			String maxRowCountStr = CacheUtil.getGeneralParamByKeyCode("DQM_MAX_ROW_COUNT", "").getKeyValue();
			if (StringUtils.isNotBlank(maxRowCountStr))
				maxRowCount = Integer.parseInt(maxRowCountStr);

			queryCriteria.setMaxResults(maxRowCount);

			List<DeferredQueueMessage> resultList = queryCriteria.list();

			DeferredQueueMessage queueMessage;
			for (int i = 0; i < resultList.size(); i++) {
				queueMessage = resultList.get(i);

				outBag.put("MESSAGE_TABLE", i, "OBJID", queueMessage.getObjid());
				outBag.put("MESSAGE_TABLE", i, "QUEUE_NAME", queueMessage.getQueueName());
				outBag.put("MESSAGE_TABLE", i, "SERVICE_NAME", queueMessage.getServiceName());
				outBag.put("MESSAGE_TABLE", i, "MESSAGE_ID", queueMessage.getMessageID());
				outBag.put("MESSAGE_TABLE", i, "MBR_ID", queueMessage.getMbrID());
				outBag.put("MESSAGE_TABLE", i, "PURPOSE", queueMessage.getPurpose());
				outBag.put("MESSAGE_TABLE", i, "JMS_MESSAGE_ID", queueMessage.getJmsMessageID());
				outBag.put("MESSAGE_TABLE", i, "TID", queueMessage.getTid());
				outBag.put("MESSAGE_TABLE", i, "RECEIVED_DATE", MKKDateTimeUtil.formatAsDateTimeDot(queueMessage.getReceivedDate()));
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		// Pagination parameters
		setPaginationParams(outBag, "DQM_PAGE_SIZE", "DQM_MAX_ROW_COUNT", "DQM_SELECT_ALL_ALLOWED");

		return outBag;
	}

	/**
	 * Aurora Service Name : MKK_PROCESS_DEFERRED_QUEUE_MESSAGE
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_PROCESS_DEFERRED_QUEUE_MESSAGE)
	public static CSBag processDeferredQueueMessage(CSBag inBag) throws CSException {
		SP serviceSP;
		CSBag outBag = new CSBag();
		String deferredQueueMessageOid;
		DeferredQueueMessage deferredQueueMessage;
		try {
			SP messageSP = createMessage(inBag, KSPConstants.MANAGE, ManagementConstants.DQM_PROCESS_PURPOSE);

			String queueName = inBag.get("QUEUE_NAME").toString();

			Session session = HibernateUtil.getSession();
			boolean isSelected = false;

			SP convertSp = new SP();
			for (int i = 0; i < inBag.getSize("MESSAGE_TABLE"); i++) {
				if (!inBag.get("MESSAGE_TABLE", i, "CHECK").toBoolean())
					continue;

				deferredQueueMessageOid = inBag.get("MESSAGE_TABLE", i, "OBJID").toString();
				isSelected = true;
				deferredQueueMessage = session.get(DeferredQueueMessage.class, deferredQueueMessageOid);

				serviceSP = convertSp.convertXmlToSP(HibernateUtil.clobToString(deferredQueueMessage.getMessageSP()));
				serviceSP.put("DEFERRED_MESSAGE", true);
				if (StringUtils.isBlank(queueName))
					ServiceExecuter.executeInQueue(serviceSP);
				else
					ServiceExecuter.executeInQueue(serviceSP, queueName);

				ManagementUtil.updateDeferredQueueMessage(deferredQueueMessage);

			}

			if (!isSelected)
				ExceptionHandler.throwCSException("Lütfen en az bir kayıt seçiniz.");

			createSuccessScreenMessage(outBag, messageSP.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_ID));
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}
}