package tr.com.mkk.ksp.management.presentation.aurora;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.SPUtil;
import tr.com.mkk.ksp.management.internal.ManagementConstants;
import tr.com.mkk.ksp.management.internal.ManagementUtil;
import tr.com.mkk.ksp.notification.orm.NotificationList;

public class QueueTestMessageAU extends AuroraScreenUI {

	// MKK_MANAGEMENT_GET_QUEUE_TEST_INFO
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_MANAGEMENT_GET_QUEUE_TEST_INFO, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_MANAGEMENT_GET_QUEUE_TEST_INFO)
 public static CSBag getQueueTestLog(CSBag inBag) throws CSException, KSPException {
		CSBag outBag = new CSBag();
		Session session = null;
		String messageId = inBag.get("MESSAGE_ID").toString();
		String messageDate = inBag.get("MESSAGE_DATE").toString();
		try {
			session = HibernateUtil.getSession();
			SP spMessage = null;
			if (!messageId.equals("")) {
				spMessage = ManagementUtil.getDefinedMessageById(messageId);
				if (spMessage == null)
					ExceptionHandler.throwCSException("Girdiğiniz mesaj id sistemde bulunamamıştır.");
			}

			String sql = "";
			sql += "select nl from NotificationList nl " +
					"where nl.notifStat = 'S' ";

			if (spMessage != null)
				sql += "and nl.notification.msgIdOid = :msgIdOid ";

			if (!messageDate.equals(""))
				sql += "and nl.notification.notifCreationDate = to_date(:messageDate,'YYYYMMDD') ";

			Query<NotificationList> query = session.createQuery(sql);

			if (spMessage != null)
				query.setParameter("msgIdOid", spMessage.getAsString("MESSAGE_OID"));

			if (!messageDate.equals(""))
				query.setParameter("messageDate", messageDate);

			List<NotificationList> list = query.list();
			for (int i = 0; i < list.size(); i++) {
				NotificationList nl = list.get(i);
				outBag.put("NL_LOG", i, "MESAJ_ID", messageId);
				if (nl.getSendTime() != null)
					outBag.put("NL_LOG", i, "MESAJ_GONDERIM_TARIHI", MKKDateTimeUtil.formatAsDateTimeSlash(nl.getSendTime()));
				if (nl.getConfirmTime() != null)
					outBag.put("NL_LOG", i, "CEVAP_GELIS_TARIHI", MKKDateTimeUtil.formatAsDateTimeSlash(nl.getConfirmTime()));

				outBag.put("NL_LOG", i, "KIME", ManagementUtil.getDefinedMemberByOid(nl.getToMbrOid()).getAsString("MBR_ID") + " - " + nl.getToNotifAdress());
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	// MKK_MANAGEMENT_QUEUE_TEST_MESSAGE
	@AuroraService(serviceName = AuroraServiceEnum.MKK_MANAGEMENT_QUEUE_TEST_MESSAGE)
 public static CSBag process(CSBag inBag) throws CSException, KSPException {
		CSBag outBag = new CSBag();

		try {
			SP spout = createMessage(inBag, KSPConstants.MANAGE, ManagementConstants.QUEUE_TEST_MESSAGE_PURPOSE);

			SP temp = new SP();
			temp.putAll(spout);
			SPUtil.copyCSBagIntoSP(inBag, temp);
			temp.put("SENDER", CSSession.getSession().getSessionParameter("CORE_USERNAME").toString());
			if (temp.get("EMKT_SELECTED").toBoolean()) {
				temp.put("SN", ManagementUtil.getNewSequence(KSPConstants.SEQ_EMKT_GIDEN));
			}

			makeNotification(temp, ErrorConstants._0000_errorCode, KSPConstants.NOTIFY_SUCCESS_MESSAGE, "1", true);

			createSuccessScreenMessage(outBag, spout.getAsString("MESSAGE_ID"));

			outBag.put("MESAJ_ID", spout.getAsString("MESSAGE_ID"));
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}
}