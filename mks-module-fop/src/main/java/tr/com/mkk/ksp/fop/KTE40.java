package tr.com.mkk.ksp.fop;

import java.util.Iterator;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.fop.internal.FopUtil;
import tr.com.mkk.ksp.fop.orm.FopOrder;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Fop)
public class KTE40 {

	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.KTE40_UNMATCH_PROCESS_ENGINE)
	public SP processUnmatchOrders(SP spIn) throws KSPException {
		Iterator<FopOrder> iterator = null;
		SP spOut = new SP();
		int orderSum = 0;
		try {
			Session session = HibernateUtil.getSession();

			String dateParam = spIn.getAsStringNotFound("DATE_PARAM");

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select fopOrder from FopOrder fopOrder");
			queryBuilder.append(" where fopOrder.unmatchedNotif = :unmatchedNotifFlag");
			queryBuilder.append("   and fopOrder.fopType 	= :fopType");
			queryBuilder.append("   and fopOrder.intExtFlag = :flag");
			queryBuilder.append("   and fopOrder.fopMsgType in (:fopMsgTypes)");
			if (StringUtils.isNotBlank(dateParam))
				queryBuilder.append(" and trunc(fopOrder.creationDate) = :dateParam");

			Query<FopOrder> query = session.createQuery(queryBuilder.toString());
			query.setParameter("unmatchedNotifFlag", KSPConstants.FOP_SETTLED_NOTIF_00);
			query.setParameter("fopType", KSPConstants.FOP_TYPE_UNMATCH);
			query.setParameter("flag", KSPConstants.FOP_INTERNAL_FLAG);
			query.setParameterList("fopMsgTypes", new String[] { KSPConstants.FOP_MSG_TYPE_BUYER, KSPConstants.FOP_MSG_TYPE_SELLER });
			if (StringUtils.isNotBlank(dateParam))
				query.setParameter("dateParam", new MKKDateTime(dateParam).getTime());

			iterator = query.iterate();
			
			FopOrder fopOrder;
			List<?> matchList;
			int unMatchNotifCount = 0;
			while (iterator.hasNext()) {
				orderSum++;
				fopOrder = iterator.next();
				matchList = FopUtil.getFopMatchItem(fopOrder, "");
				MkkLogger.log(MkkLevel.INFO, "KTE40 >> fopOrderOid [ " + fopOrder.getObjid() + " ] matchList_size: " + matchList.size());

				if (matchList.size() == 0) {
					spIn.put("ORDER_INDEX", unMatchNotifCount);
					FopUtil.doFopUnmatchNotification(spIn, session, fopOrder);
					unMatchNotifCount++;
				}
			}

			spOut.put("RUN_DESC", "İşlem başarıyla tamamlanmıştır. Toplam kayıt sayısı= " + unMatchNotifCount);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(iterator);
			spIn.put(KSPConstants.JOB_QUERY_SIZE, orderSum);
		}

		return null;
	}
}