package tr.com.mkk.ksp.management.presentation.aurora;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.exception.DaoException;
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
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.management.internal.ManagementConstants;
import tr.com.mkk.ksp.management.internal.ManagementUtil;
import tr.com.mkk.ksp.management.orm.DeadQueueMessage;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * @author merden
 *
 *         To change the template for this generated type comment go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
public class DeadQueueMessageAU extends AuroraScreenUI {
	
	private static final String EXEC_TYPE_PARALEL = "P";
	private static final String EXEC_TYPE_SERIAL = "S";
	
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_COMMON_DEAD_QUEUE_MESSAGES_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_COMMON_DEAD_QUEUE_MESSAGES_LIST)
	public static CSBag deadQueueMessagesList(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		try {
			Session session = HibernateUtil.getSession();

			String opStat = inBag.get("LIST_OP_STAT").toString();
			String opDate = inBag.get("LIST_DATE").toString();
			
			Query<DeadQueueMessage> query = session.createQuery("from DeadQueueMessage dqm where dqm.opStat = :opStat and trunc(dqm.opDate) = TO_DATE(:opDate,'YYYYMMDD') ");
			query.setParameter("opStat", opStat);
			query.setParameter("opDate", opDate);

			List<DeadQueueMessage> list = query.list();
			if (!list.isEmpty()) {
				DeadQueueMessage deadQueueMessage;
				for (int i = 0; i < list.size(); i++) {
					deadQueueMessage = list.get(i);
					outBag.put("LIST", i, "OBJID", deadQueueMessage.getObjid());
					outBag.put("LIST", i, "JMS_MESSAGE_ID", deadQueueMessage.getJmsMessageId());
					outBag.put("LIST", i, "OP_STAT", deadQueueMessage.getOpStat());
					outBag.put("LIST", i, "MESSAGE_TEXT", HibernateUtil.clobToString(deadQueueMessage.getMessage()));
					outBag.put("LIST", i, "ERROR_CODE", deadQueueMessage.getErrorCode());
					outBag.put("LIST", i, "ERROR_DESC", deadQueueMessage.getErrorDesc());
					outBag.put("LIST", i, "OP_DATE", MKKDateTimeUtil.formatAsDateTimeDot(deadQueueMessage.getOpDate()));
					outBag.put("LIST", i, "EXEC_TYPE", EXEC_TYPE_SERIAL);
				}
			}
			else 
				ExceptionHandler.throwCSException("Aradığınız kriterlere uygun kayıt bulunamadı.");
		}
		catch (Exception e) {
			ExceptionHandler.throwCSException(e);
		}
		
		return outBag;
	}

	/* MKK_COMMON_RUN_DEAD_QUEUE_MESSAGE */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_COMMON_RUN_DEAD_QUEUE_MESSAGE)
	public static CSBag deadQueueMessagesApprove(CSBag inBag) throws CSException, KSPException {
		CSBag outBag = new CSBag();

		// Mesaj kayıt işlemi..
		SP messageSP = createMessage(inBag, KSPConstants.MANAGE, ManagementConstants.DEAD_QUEUE_PURPOSE_APPROVE);

		try {
			Session session = HibernateUtil.getSession();

			int successCount = 0;
			int failedCount = 0;
			boolean isSelected = false;
			boolean isMessageExecutedSuccessfully = false;
			boolean isExecuteParalel = false;
			String deadQueueMessageOid;
			DeadQueueMessage deadQueueMessage;
			for (int i = 0; i < inBag.getSize("LIST"); i++) {
				if (inBag.get("LIST", i, "SELECTION").toString().equals("1")) {
					isSelected = true;
					deadQueueMessageOid = inBag.get("LIST", i, "OBJID").toString();
					isExecuteParalel = EXEC_TYPE_PARALEL.equals(inBag.get("LIST", i, "EXEC_TYPE").toString());
					deadQueueMessage = session.get(DeadQueueMessage.class, deadQueueMessageOid);
					
					if (KSPConstants.OP_STAT_GIRIS.equals(deadQueueMessage.getOpStat()) || ManagementConstants.DEAD_QUEUE_ERROR.equals(deadQueueMessage.getOpStat())) {
						// Execute Message
						isMessageExecutedSuccessfully = executeQueueMessage(deadQueueMessage, messageSP, isExecuteParalel);
						
						if (isMessageExecutedSuccessfully)
							successCount++;
						else
							failedCount++;
					}
					else
						throw new KSPException(ErrorConstants.MY99_errorCode, "Çalıştırılacak mesajın işlem durumu Giriş veya hatalı olmalıdır. (Op_stat = 'GR' veya 'ER' ).");
				}
			}
			
			if (!isSelected)
				ExceptionHandler.throwCSException("Çalıştırma işlemi için en az bir veri seçilmelidir.");

			String screenMessage = "";
			if (failedCount == 0) {
				makeNotification(messageSP, ErrorConstants._0000_errorCode, "Servis başarıyla çalıştırılmıştır.", "1", true);
				MkkLogger.log(MkkLevel.INFO, "Mesaj OBJID: " + messageSP.getAsString("MESSAGE_OID") + " bildirim kaydı atıldı.");
				screenMessage = "İşleminiz başarıyla gerçekleştirilmiştir.";
			}
			else
				screenMessage = "Basarili islem adedi [ " + successCount + " ], hatali islem adedi [ " + failedCount + " ]";

			createScreenMessage(outBag, screenMessage);
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
			makeNotification(messageSP, new KSPException(e).getCode(), e.getMessage(), "1", true);
			handleException(e);
		}

		return outBag;
	}

	/* MKK_COMMON_DELETE_DEAD_QUEUE_MESSAGE */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_COMMON_DELETE_DEAD_QUEUE_MESSAGE)
	public static CSBag deadQueueMessagesDelete(CSBag inBag) throws CSException, KSPException {
		CSBag outBag = new CSBag();
		try {
			SP messageSP = createMessage(inBag, KSPConstants.MANAGE, ManagementConstants.DEAD_QUEUE_PURPOSE_DELETE);

			String screenMessage = "";
			boolean isSelected = false;

			for (int i = 0; i < inBag.getSize("LIST"); i++) {
				if (inBag.get("LIST", i, "SELECTION").toString().equals("1")) {
					isSelected = true;
					ManagementUtil.deletedeadQueueMessages(inBag.get("LIST", i, "OBJID").toString());
				}
			}

			if (!isSelected) {
				screenMessage = "Silme işlemi için en az bir veri seçilmelidir.";
			}
			else {
				makeNotification(messageSP, ErrorConstants._0000_errorCode, "Silme işlemi başarıyla çalıştırılmıştır.", "1", true);
				screenMessage = "İşleminiz başarıyla gerçekleştirilmiştir.";
			}

			createScreenMessage(outBag, screenMessage);
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/* MKK_COMMON_UPDATE_DEAD_QUEUE_MESSAGE */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_COMMON_UPDATE_DEAD_QUEUE_MESSAGE)
	public static CSBag deadQueueMessagesUpdate(CSBag inBag) throws CSException, KSPException {
		CSBag outBag = new CSBag();
		Session session = null;

		try {
			SP messageSP = createMessage(inBag, KSPConstants.MANAGE, ManagementConstants.DEAD_QUEUE_PURPOSE_APPROVE);

			session = HibernateUtil.getSession();

			String objid = inBag.get("OBJID").toString();
			String key = inBag.get("KEY").toString();
			String newKey = inBag.get("NEW_KEY").toString();
			String value = inBag.get("VALUE").toString();

			DeadQueueMessage deadQueueMsg = session.get(DeadQueueMessage.class, objid);

			SP serviceContent = new SP();
			serviceContent.impose(HibernateUtil.clobToString(deadQueueMsg.getMessage()).toCharArray());

			if (StringUtils.isNotBlank(newKey))
				key = newKey;

			String[] keyPairs = key.split("~");
			if (keyPairs.length > 1)
				serviceContent.put(keyPairs[0], Integer.parseInt(keyPairs[1]), keyPairs[2], value);
			else
				serviceContent.put(keyPairs[0], value);

			deadQueueMsg.setMessage(HibernateUtil.stringToClob(new String(serviceContent.expose())));

			session.update(deadQueueMsg);
			session.flush();

			makeNotification(messageSP, ErrorConstants._0000_errorCode, "Güncelleme işlemi başarıyla çalıştırılmıştır.", "1", true);

			createScreenMessage(outBag, "İşleminiz başarıyla gerçekleştirilmiştir.");
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "Güncelleme işleminde hata alınmıştır. Hata : ", e);
			ExceptionHandler.throwCSException("Güncelleme işleminde hata alınmıştır.\nHata : " + e.getMessage());
		}

		return outBag;
	}

	/* MKK_COMMON_GET_DEAD_QUEUE_MESSAGE */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_COMMON_GET_DEAD_QUEUE_MESSAGE, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_COMMON_GET_DEAD_QUEUE_MESSAGE)
	public static CSBag deadQueueMessageDetail(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Session session = null;

		try {
			session = HibernateUtil.getSession();

			DeadQueueMessage deadQueueMsg;

			deadQueueMsg = session.get(DeadQueueMessage.class, inBag.get("OBJ_ID").toString());
			SP serviceParam = new SP();

			serviceParam.impose(HibernateUtil.clobToString(deadQueueMsg.getMessage()).toCharArray());

			outBag.put("SP_MESSAGE", serviceParam.toString());

			List<String> spKeyList = serviceParam.getKeyList();
			for (int i = 0; i < spKeyList.size(); i++) {
				outBag.put("KEY_COMBO", i, 0, spKeyList.get(i));
				outBag.put("KEY_COMBO", i, 1, spKeyList.get(i));
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}
	
	private static boolean executeQueueMessage(DeadQueueMessage deadQueueMessage, SP messageSP, boolean isExecuteParalel) throws KSPException, DaoException {
		SP serviceParam = new SP(messageSP);
		try {
			serviceParam.impose(HibernateUtil.clobToString(deadQueueMessage.getMessage()).toCharArray());
			serviceParam.setServiceName(MksServiceEnum.valueOf(serviceParam.getAsString("OLD_SERVICE_NAME")));
			if(isExecuteParalel)
				ServiceExecuter.executeInQueue(serviceParam, JMSConstants.WEBLOGIC_JMS_SERVICE_QUEUE);
			else
				ServiceExecuter.executeInNewTx(serviceParam);
			
			ManagementUtil.updateDeadQueueMessageApprove(deadQueueMessage);
			return true;
		}
		catch (Exception e) {
			KSPException kspExc = new KSPException(e);
			
			ManagementUtil.updateDeadQueueMessageError(deadQueueMessage, kspExc);

			StringBuilder logBuilder = new StringBuilder();
			logBuilder.append(messageSP.getAsString("MESSAGE_OID"));
			logBuilder.append(" objid li DeadQueue mesajı tekrar işletilirken hata alınmıştır !");
			logBuilder.append("\nDeadQueueMessage Oid : " + deadQueueMessage.getObjid());
			logBuilder.append("\nError Desc : " + deadQueueMessage.getErrorDesc());
			logBuilder.append("\nMessage Content : \n");
			logBuilder.append(serviceParam.convertSPToXml());
			
			MkkLogger.log(MkkLevel.FATAL, logBuilder.toString(), e);
		}
		
		return false;
	}
}

