/*
 * Created on 23.Ağu.2004
 *
 * Window - Preferences - Java - Code Style - Code Templates
 */
package tr.com.mkk.ksp.notification.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.util.SPUtil;
import tr.com.mkk.ksp.notification.BS18;
import tr.com.mkk.ksp.notification.internal.BSConstants;
import tr.com.mkk.ksp.notification.internal.BSUtil;
import tr.com.mkk.ksp.notification.orm.NotificationQueue;

/**
 * 
 * @author osenkal
 *
 */
public class BS18AU extends AuroraScreenUI {

	/**
	 * 
	 * Kuyruk bilgilerini listeleyen servis.
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_BS18_GET_NOTIF_QUEUES, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_BS18_GET_NOTIF_QUEUES)
 public static CSBag getNotifQueues(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		try {

			Object[] arr = CacheHelper.getCacheAllByCacheName(NotificationQueue.class);
			NotificationQueue nq = null;
			for (int i = 0; i < arr.length; i++) {
				nq = (NotificationQueue) arr[i];
				outBag.put("TABLE", i, "MBR_ID", BSUtil.getMemberIdFromOidFromCache(nq.getMbrIdOid()));
				outBag.put("TABLE", i, "QUEUE_NAME", nq.getQueueName());
				outBag.put("TABLE", i, "NQ_OID", nq.getObjid());
			}

		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	/**
	 * 
	 * Kuyruk bilgilerini kaydeden servis.
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_BS18_SAVE)
 public static CSBag save(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		String msgId = "";

		SP spIn = new SP();
		try {

			SPUtil.copyCSBagIntoSP(inBag, spIn);

			String purpose = spIn.get("PURPOSE").toString();

			String msgFunction = "";

			// Oncelikle mesaj alinma islemi yapilir
			if (purpose.equals("1")) {
				msgFunction = BSConstants.PURPOSE_INSERT_NQ;
			}
			else if (purpose.equals("2")) {
				msgFunction = BSConstants.PURPOSE_UPDATE_NQ;
			}
			else if (purpose.equals("3")) {
				msgFunction = BSConstants.PURPOSE_DELETE_NQ;
			}

			spIn.putAll(createMessage(inBag, KSPConstants.BILDIRIM, msgFunction, CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString()));

			msgId = spIn.getAsString("MESSAGE_ID");

			spIn.put("ORDER_INDEX", 1);

			if (purpose.equals("1")) {
				BS18.insertNotifQueue(spIn);
			}
			else if (purpose.equals("2")) {
				BS18.updateNotifQueue(spIn);
			}
			else if (purpose.equals("3")) {
				BS18.deleteNotifQueue(spIn);
			}

			makeNotification(spIn, ErrorConstants._0000_errorCode, KSPConstants.NOTIFY_SUCCESS_MESSAGE, String.valueOf(1), false);

			createSuccessScreenMessage(outBag, msgId);

		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

}
