package tr.com.mkk.ksp.common;

import java.math.BigDecimal;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSCaller;
import tr.com.mkk.aurora.auroracore.utility.CSServerProperties;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.orm.InfoMessage;
import tr.com.mkk.ksp.common.orm.InfoMessageEntry;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.conf.ConfigurationFacade;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * 
 * @author merden
 *
 */
@Component(name = MksComponent.Common)
public class InfoMessageUtil {

	@MksService(serviceName = MksServiceEnum.INFO_MESSAGE_CREATE_USER_MESSAGE)
	public SP enterAlertMessage(SP spin) throws KSPException {
		SP spout = new SP();
		Session session = null;
		try {
			session = HibernateUtil.getSession();

			BigDecimal infoMsgId = new BigDecimal(HibernateUtil.sequenceGenerator("SEQ_INFO_MESSAGES_INFO_MSG_ID"));

			if (spin.existsKey("UTL_COMMON_ENTER_ALERT_MESSAGE") && spin.getAsString("UTL_COMMON_ENTER_ALERT_MESSAGE").equals("2")) {
				String mbrOid = "", mbrUsercodeOid = "", mbrClassOid = "", mbrTypeOid = "";

				if (spin.existsAndNotBlank("MBR_CLASS_CODE")) {
					SP temp = new SP();
					temp.setServiceName(MksServiceEnum.ACCOUNT_GET_MBR_CLASS);
					temp.put("MEMBER_CLASS_CODE", spin.getAsString("MBR_CLASS_CODE"));
					temp = ServiceExecuter.execute(temp);
					mbrClassOid = temp.getAsString("MBR_CLASS_OID");
				}
				if (spin.existsAndNotBlank("MBR_TYPE_CODE")) {
					SP temp = new SP();
					temp.setServiceName(MksServiceEnum.ACCOUNT_GET_MBR_TYPE);
					temp.put("MEMBER_TYPE_CODE", spin.getAsString("MBR_TYPE_CODE"));
					temp = ServiceExecuter.execute(temp);
					mbrTypeOid = temp.getAsString("MEMBER_TYPES", 0, "MBR_TYPE_OID");
				}
				if (spin.existsAndNotBlank("MBR_ID")) {
					SP temp = new SP();
					temp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
					temp.put("MEMBER_ID", spin.getAsString("MBR_ID"));
					temp = ServiceExecuter.execute(temp);
					mbrOid = temp.getAsString("MBR_OID");
				}
				if (spin.existsAndNotBlank("MBR_USERCODE")) {
					SP temp = new SP();
					temp.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
					temp.put("USER_CODE", spin.getAsString("MBR_USERCODE"));
					temp = ServiceExecuter.execute(temp);
					mbrUsercodeOid = temp.getAsString("USER_OID");
				}

				if (spin.existsAndNotBlank("USER_CODE_OID")) {
					mbrUsercodeOid = spin.getAsString("USER_CODE_OID");
				}

				if (spin.existsAndNotBlank("MBR_ID_OID")) {
					mbrOid = spin.getAsString("MBR_ID_OID");
				}

				InfoMessageEntry ime = new InfoMessageEntry();
				if (infoMsgId != null)
					ime.setInfoMsgId(infoMsgId.toString());
				if (!mbrClassOid.equals(""))
					ime.setMbrClassOid(mbrClassOid);
				if (!mbrTypeOid.equals(""))
					ime.setMbrTypeOid(mbrTypeOid);
				if (!mbrOid.equals(""))
					ime.setMbrIdOid(mbrOid);
				if (!mbrUsercodeOid.equals(""))
					ime.setMbrUsercodeOid(mbrUsercodeOid);

				SP temp = new SP();
				temp.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
				temp.put("USER_CODE", spin.getAsString("SENDER"));
				temp = ServiceExecuter.execute(temp);
				String senderOid = temp.getAsString("USER_OID");
				ime.setEntryUsercodeOid(senderOid);
				ime.setEntryDate(new MKKDateTime().getDateTime());
				ime.setMsgPriority(spin.getAsString("MSG_PRIORITY"));
				ime.setMsgSubject(spin.getAsString("MSG_SUBJECT"));
				ime.setMessage(spin.getAsString("MESSAGE"));
				ime.setOpStat("GR");
				ime.setAnnouncementType("E");

				session.save(ime);
				session.flush();
				HibernateUtil.evict(ime);
			}
			else {
				SP temp = new SP();
				temp.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
				temp.put("USER_CODE", spin.getAsString("MBR_USERCODE"));
				temp = ServiceExecuter.execute(temp);
				String mbrUsercodeOid = temp.getAsStringNotFound("USER_OID");

				InfoMessage im = new InfoMessage();
				if (infoMsgId != null)
					im.setInfoMsgId(infoMsgId.toString());

				im.setMbrUsercodeOid(mbrUsercodeOid);

				temp.clear();
				temp.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
				temp.put("USER_CODE", spin.getAsString("SENDER"));
				temp = ServiceExecuter.execute(temp);
				String senderOid = temp.getAsStringNotFound("USER_OID");
				im.setEntryUsercodeOid(senderOid);

				if (spin.existsKey("UTL_COMMON_ENTER_ALERT_MESSAGE") && spin.getAsString("UTL_COMMON_ENTER_ALERT_MESSAGE").equals("1")) {
					im.setEntryDate(MKKDateTimeUtil.parseMKKDateTimeDashFormattedString(spin.getAsString("ENTRY_DATE")));
					im.setMsgPriority(spin.getAsString("MSG_PRIORITY"));
				}
				else {
					im.setEntryDate(new MKKDateTime().getDateTime());
					im.setMsgPriority(spin.existsKey("MSG_PRIORITY") ? spin.getAsString("MSG_PRIORITY") : KSPConstants.ALERT_MESSAGE_PRIORITY_LOW); // 1:NORMAL,
				}

				im.setApproveUsercodeOid(senderOid);
				im.setApproveDate(new MKKDateTime().getDateTime());

				im.setMsgSubject(spin.getAsString("MSG_SUBJECT"));
				im.setMessage(spin.getAsString("MESSAGE"));

				if (spin.existsKey("UTL_COMMON_ENTER_ALERT_MESSAGE") && spin.getAsString("UTL_COMMON_ENTER_ALERT_MESSAGE").equals(KSPConstants.ALERT_MESSAGE_PRIORITY_LOW)) {
					im.setRead(KSPConstants.INFO_MESSAGE_UNREAD);
					im.setOpStat(KSPConstants.OP_STAT_ONAY);
					im.setAnnouncementType("E");
				}
				else {
					im.setOpStat(KSPConstants.OP_STAT_ONAY);
				}

				session.save(im);
				session.flush();
				HibernateUtil.evict(im);

				if (im.getMsgPriority().equals(KSPConstants.ALERT_MESSAGE_PRIORITY_HIGH)) {
					try {
						SP spNotif = new SP();
						spNotif.setServiceName(MksServiceEnum.INFO_MESSAGE_SEND_NOTIFICATION);
						spNotif.put("NOTIF_CONTENT", spin.getAsString("MESSAGE").length() > 750 ? spin.getAsString("MESSAGE").substring(0, 749) : spin.getAsString("MESSAGE"));
						spNotif.put("NOTIF_TITLE", spin.getAsString("MSG_SUBJECT"));
						spNotif.put("NOTIF_RECEIVER", spin.getAsString("MBR_USERCODE"));
						spNotif.put("NOTIF_SCREEN_CODE", spin.getAsStringNotFound("NOTIF_SCREEN_CODE"));

						ServiceExecuter.executeInNewTx(spNotif);
					}
					catch (Exception e) {
						MkkLogger.log(MkkLevel.WARN, "Error occured while sending notif message over Aurora. InfoMessageOid : " + im.getObjid(), e);
					}
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spout;
	}

	public static void createNormalUserInfoMessage(String messageSubject, String message, String mbrUserCode, String senderUserCode) throws KSPException {
		createUserInfoMessage(messageSubject, message, mbrUserCode, senderUserCode, KSPConstants.ALERT_MESSAGE_PRIORITY_LOW);
	}

	public static void createUrgentUserInfoMessage(String messageSubject, String message, String mbrUserCode, String senderUserCode) throws KSPException {
		createUserInfoMessage(messageSubject, message, mbrUserCode, senderUserCode, KSPConstants.ALERT_MESSAGE_PRIORITY_HIGH);
	}

	private static void createUserInfoMessage(String messageSubject, String message, String mbrUserCode, String senderUserCode, String messagePriority) throws KSPException {
		SP messageSP = new SP();
		messageSP.setServiceName(MksServiceEnum.INFO_MESSAGE_CREATE_USER_MESSAGE);
		messageSP.put("MBR_USERCODE", mbrUserCode);
		messageSP.put("SENDER", senderUserCode);
		messageSP.put("MSG_SUBJECT", messageSubject);
		messageSP.put("MSG_PRIORITY", messagePriority);
		messageSP.put("MESSAGE", message);

		ServiceExecuter.executeInNewTx(messageSP);
	}

	@MksService(serviceName = MksServiceEnum.INFO_MESSAGE_SEND_NOTIFICATION)
	public SP sendNotificaiton(SP spin) throws KSPException {
		try {
			CSBag notifCsBag = new CSBag();
			notifCsBag.put("NOTIF_GROUP_CODE", "MKS_NOTIF_GROUP");
			notifCsBag.put("NOTIF_CONTENT", spin.getAsString("NOTIF_CONTENT"));
			notifCsBag.put("NOTIF_TITLE", spin.getAsString("NOTIF_TITLE"));
			notifCsBag.put("NOTIF_RECEIVER", spin.getAsString("NOTIF_RECEIVER"));
			notifCsBag.put("NOTIF_SCREEN_CODE", spin.getAsString("NOTIF_SCREEN_CODE"));
			
			
			if(CSSession.getSession() == null) {
				String serverName = ConfigurationFacade.getInstance().getProperty("serverName", "", "general");

				if(StringUtils.contains(serverName, "rapor")) {		
					
					CSBag bag 			= new CSBag();
					CSBag sessionBag 	= new CSBag();
					sessionBag.put("CORE_USERNAME", CSServerProperties.DEFAULT_USER);
					sessionBag.put("CORE_DOMAIN", CSServerProperties.DEFAULT_DOMAIN);
					sessionBag.put("CORE_LANGUAGE", CSServerProperties.DEFAULT_LANGUAGE);
			
					bag.put("CORE_SESSION_DATA",sessionBag);			
	
					CSSession.createSession(bag);
				} 
			}
			
			CSCaller.callWithNewTransaction("AURORA_NOTIF_SEND_NOTIFICATION", notifCsBag);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}
}