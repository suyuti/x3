package tr.com.mkk.ksp.mutualfund;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.mutualfund.internal.MutualFundUtil;
import tr.com.mkk.ksp.mutualfund.orm.MfundBsBatch;

@Component(name = MksComponent.MutualFund)
public class YF52 {
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.YF_MFUND_GR_STATUS_ORDER_NOTIF_BATCH)
	public SP grStatusOrderNotifBatch(SP spIn) throws KSPException {
		SP notificationSP = new SP();
		
		try {
			Session session = HibernateUtil.getSession();

			String query = "select m from MfundBsBatch m where m.statusCode = 'GR' and m.opDate = trunc(sysdate)";

			Query<MfundBsBatch> mfundBsBatchQuery = session.createQuery(query);
			List<MfundBsBatch> mfundBsBatchList   = mfundBsBatchQuery.list();
			
			notificationSP.put(KSPConstants.MESSAGE_PARAM_TYPE,    KSPConstants.BATCH_MSG_TYPE);
			notificationSP.put(KSPConstants.MESSAGE_PARAM_PURPOSE, "NOTIFY_REMAINING_ORDER_CONTROL");

			if (mfundBsBatchList.isEmpty())
				notificationSP.put("IS_NO_RECORD", KSPConstants.EVET);
			else {
				notificationSP.put("IS_NO_RECORD",    KSPConstants.HAYIR);
				notificationSP.put("REMAINING_ORDER", mfundBsBatchList.size());
			}
			
			MutualFundUtil.makeNotification(notificationSP, "1", ErrorConstants._0000_errorCode, "Mesaj başarıyla işlenmiştir.");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return notificationSP;
	}
}
