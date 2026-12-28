package tr.com.mkk.ksp.notification.internal;

import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.zip.ZipOutputStream;

import org.apache.commons.lang3.StringUtils;
import org.apache.xmlbeans.SchemaTypeLoader;
import org.apache.xmlbeans.XmlBeans;
import org.apache.xmlbeans.XmlError;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlOptions;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.Base64Util;
import tr.com.mkk.ksp.common.BigDecimalFormatter;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.ftp.FileUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.intface.KSPParameterConstants;
import tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants;
import tr.com.mkk.ksp.common.jasper.JasperSPConverter;
import tr.com.mkk.ksp.common.jasper.JasperSPConverterFactory;
import tr.com.mkk.ksp.common.orm.ErrorCode;
import tr.com.mkk.ksp.common.orm.Language;
import tr.com.mkk.ksp.common.orm.Message;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.RemoteService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.conf.ConfigurationFacade;
import tr.com.mkk.ksp.core.constants.BaseConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.ErrorCodeModel;
import tr.com.mkk.ksp.core.model.InstructionCodeModel;
import tr.com.mkk.ksp.core.model.InvNotifRuleModel;
import tr.com.mkk.ksp.core.model.LanguageModel;
import tr.com.mkk.ksp.core.model.MemberModel;
import tr.com.mkk.ksp.core.model.NotificationTemplateModel;
import tr.com.mkk.ksp.core.util.SPUtil;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.instruction.orm.Instruction;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.ksp.notification.internal.constant.InvNotificationChannel;
import tr.com.mkk.ksp.notification.internal.constant.InvNotificationPeriod;
import tr.com.mkk.ksp.notification.internal.constant.InvProcType;
import tr.com.mkk.ksp.notification.orm.Ecas2TransactionDateControl;
import tr.com.mkk.ksp.notification.orm.InstCodeSecClass;
import tr.com.mkk.ksp.notification.orm.InvNotifOperation;
import tr.com.mkk.ksp.notification.orm.InvNotifRule;
import tr.com.mkk.ksp.notification.orm.InvNotification;
import tr.com.mkk.ksp.notification.orm.InvNotificationAttachment;
import tr.com.mkk.ksp.notification.orm.InvNotificationChoice;
import tr.com.mkk.ksp.notification.orm.InvNotificationList;
import tr.com.mkk.ksp.notification.orm.NotifMbrMailAddress;
import tr.com.mkk.ksp.notification.orm.NotifOperation;
import tr.com.mkk.ksp.notification.orm.Notification;
import tr.com.mkk.ksp.notification.orm.NotificationAttachment;
import tr.com.mkk.ksp.notification.orm.NotificationList;
import tr.com.mkk.ksp.notification.orm.NotificationQueue;
import tr.com.mkk.ksp.notification.orm.NotificationRule;
import tr.com.mkk.ksp.notification.orm.NotificationSimpleTemplate;
import tr.com.mkk.ksp.notification.orm.NotificationTemplate;
import tr.com.mkk.ksp.securities.orm.SecClasses;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;
import tr.com.mkk.oi.util.OIUtil;

/**
 * @author vdogan
 * @ex-author merden
 *
 */
@Component(name = MksComponent.Notification)
public class BSUtil {

	/**
	 * Validator
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	public static void makeNotification_validate(SP spin) throws KSPException {
	}

	/**
	 * <b>Servis adi: </b>NOTIFICATION_MAKE_NOTIFICATION <br>
	 * <b>Amac: </b>Diğer modüllerin bildirimi yapılacak mesaj bilgilerini bildirim sistemine göndermeleri için yazılmış servis. Talimatların bildirim sistemine kaydedilebilmesi için kodu talimat kodu
	 * olan bir mesaj işlevi tanımı yapılmış olması gerekmektedir. <br>
	 * <b>Spect: </b>-
	 * 
	 * @param spIn girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@RemoteService
	@MksService(serviceName = MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION, validatorMethod = "makeNotification_validate")
	public static SP makeNotification(SP spIn) throws KSPException {

		

		SP spOut = new SP();
		Session session = null;
		String msgType = "";
		String senderReference = "0";
		String instCode = "";
		String msgIdOid = "0";
		String msgSeqNo = "1";
		String msgFuncOid = "";
		SP spMsg = new SP();
		boolean notifRuleExist = false;
		String fromMbrIdOid = "", toMbrIdOid = "";

		try {
			session = HibernateUtil.getSession();

			String errorCode = spIn.existsKey("ERROR_CODE") ? spIn.getAsString("ERROR_CODE") : ErrorConstants._0000_errorCode;
			ErrorCode errorCodeObj = new ErrorCodeModel().findByErrorCode(errorCode);
			if (errorCodeObj == null) {
				MkkLogger.log(MkkLevel.FATAL, "Bildirim cikarken hata alinmistir. " + errorCode + " hata kodu sistemde tanimli degildir !!");
				errorCodeObj = new ErrorCodeModel().findByErrorCode(ErrorConstants.SYS3_errorCode);
			}

			String errorCodeOid = errorCodeObj.getObjid();

			if (spIn.existsKey("MESSAGE_OID"))
				msgIdOid = spIn.getAsString("MESSAGE_OID");
			else if (spIn.existsKey("MKK_INST_MSG_ID_OID"))
				msgIdOid = spIn.getAsString("MKK_INST_MSG_ID_OID");

			if (spIn.existsKey("ORDER_INDEX"))
				msgSeqNo = spIn.getAsString("ORDER_INDEX");

			
			
			
			/**
			 * PURPOSE parametresi gönderilmiş ise TYPE parametreside gönderilmelidir.
			 */
			if (!spIn.existsKey("MSG_FUNCTION_OID") && spIn.existsKey("PURPOSE")) {
				if (spIn.existsKey("TYPE"))
					msgType = spIn.getAsString("TYPE");
				else
					throw new KSPException(ErrorConstants.SYS0_errorCode, "TYPE bilgisi eksik");
			}
			
			if (!msgIdOid.equals("0")) {
				spMsg = getMsgInfoByOid(msgIdOid);
				if (spMsg.existsKey("MSG_FUNCTION_OID")) {
					SP msgFunctionSP = new SP();
					msgFunctionSP.put("MSG_FUNC_OID", spMsg.getAsString("MSG_FUNCTION_OID"));
					msgFunctionSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_MSG_FUNC);
					msgFunctionSP = ServiceExecuter.execute(msgFunctionSP);
					spIn.put("SENDER_MSG_FUNCTION", msgFunctionSP.existsKey("MSG_FUNC_CODE") ? msgFunctionSP.getAsString("MSG_FUNC_CODE") : "");
				}
			}

			if (msgType.equals(KSPConstants.TALIMAT)) {
				instCode = spIn.getAsString("PURPOSE");
				msgFuncOid = getDefinedMsgFuncOid(KSPConstants.TALIMAT, instCode);
				if (spIn.existsKey("MKK_INST_FROM_MBR_CODE_OID") && StringUtils.isNotBlank(spIn.getAsString("MKK_INST_FROM_MBR_CODE_OID")))
					fromMbrIdOid = spIn.getAsString("MKK_INST_FROM_MBR_CODE_OID");

				if (spIn.existsKey("MKK_INST_TO_MBR_CODE_OID") && StringUtils.isNotBlank(spIn.getAsString("MKK_INST_TO_MBR_CODE_OID")))
					toMbrIdOid = spIn.getAsString("MKK_INST_TO_MBR_CODE_OID");
			}
			else {
				if (!msgIdOid.equals("0")) {
					if (spMsg.existsKey("MSG_FUNCTION_OID"))
						spMsg.remove("MSG_FUNCTION_OID");

					spIn.putAll(spMsg);
				}

				if (!spIn.existsKey("SENDER_MEMBER_OID") && spIn.existsKey("SENDER_MEMBER"))
					spIn.put("SENDER_MEMBER_OID", getMemberOidFromIdFromCache(spIn.getAsString("SENDER_MEMBER")));

				if (spIn.existsKey("MSG_FUNCTION_OID"))
					msgFuncOid = spIn.getAsString("MSG_FUNCTION_OID");
				else if (spIn.existsKey("PURPOSE"))
					msgFuncOid = getDefinedMsgFuncOid(msgType, spIn.getAsString("PURPOSE"));
			}

			if (StringUtils.isEmpty(msgFuncOid)) {
				MkkLogger.log(MkkLevel.WARN, "makeNotification : msgFunction is undefined !! msgID: " + msgIdOid + ", msgFunctionOid: " + spIn.getAsStringNotFound("MSG_FUNCTION_OID")
						+ ", type: " + msgType + ", purpose: " + spIn.getAsStringNotFound("PURPOSE"));

				if (!BSConstants.PURPOSE_MSG_FUNCTION_UNDEFINED.equals(spIn.getAsStringNotFound("PURPOSE"))) {
					if (spIn.existsAndNotEmpty("TYPE"))
						spIn.put("UNDEFINED_MSG_TYPE", spIn.getAsString("TYPE"));

					if (spIn.existsAndNotEmpty("PURPOSE"))
						spIn.put("UNDEFINED_MSG_FUNCTION", spIn.getAsString("PURPOSE"));

					if (spIn.existsAndNotEmpty("SUBJECT_PARAM"))
						spIn.remove("SUBJECT_PARAM");

					spIn.put("TYPE", KSPConstants.BILDIRIM);
					spIn.put("PURPOSE", BSConstants.PURPOSE_MSG_FUNCTION_UNDEFINED);
					ServiceExecuter.executeInNewTx(spIn);
					spOut.put("OBJID", "");
				}

				throw new KSPException(ErrorConstants.BS030_errorCode, "Tanımsız mesaj fonksiyonu bulunmaktadır. Tanımlanması gereken mesaj tipi: " +
				        spIn.getAsStringNotFound("UNDEFINED_MSG_TYPE") + ", mesaj fonksiyonu: " + spIn.getAsStringNotFound("UNDEFINED_MSG_FUNCTION"),
				        new String[] { spIn.getAsStringNotFound("UNDEFINED_MSG_TYPE"), spIn.getAsStringNotFound("UNDEFINED_MSG_FUNCTION") });
			}

			BigDecimal refNo = getNewID(KSPConstants.SEQ_NOTIFICATIONS_REFNO);

			if (spIn.existsKey("XML"))
				spIn.remove("XML");

			if (spIn.existsKey("CORE_RC"))
				spIn.remove("CORE_RC");

			if (spIn.existsKey("CORE_SIGN"))
				spIn.remove("CORE_SIGN");

			if (spIn.existsKey("SENDER_REFERENCE"))
				senderReference = spIn.getAsString("SENDER_REFERENCE");
			else
				senderReference = KSPConstants.MKK_CODE + refNo.toString();

			Notification notification = new Notification();
			notification.setMsgFunctionOid(msgFuncOid);
			notification.setErrorCodeOid(errorCodeOid);
			notification.setMsgIdOid(msgIdOid);
			notification.setMsgSeqNo(msgSeqNo);
			notification.setSenderReference(senderReference);
			if (spIn.existsAndNotBlank("SWIFTIN_MSG_BODY_MT")) {
				spIn = spIn.remove("SWIFTIN_MSG_BODY_MT");
			}
			notification.setServiceParam(HibernateUtil.stringToClob(spIn.convertSPToXml()));
			notification.setNotifCreationDate(new MKKDateTime(true).toDateString());
			notification.setNotifRefNo(refNo);
			notification.setOperation(KSPConstants.HAYIR);
			session.save(notification);
			session.flush();
			SP executeSP = new SP();
			if (!msgType.equals(KSPConstants.TALIMAT)) {
				String maxAttachFileSize = CacheUtil.getGeneralParamByKeyCode("NOTIFICATION_ATTACHMENT_MAX_FILE_SIZE_MB", "5").getKeyValue();
				long totalAttachSize = 0L;

				executeSP.setServiceName(MksServiceEnum.NOTIFICATION_CREATE_NOTIFICATION_ATTACHMENT);
				String fileContentString;
				
				for (int i = 0; i < spIn.getSize("ATTACHMENT_LIST"); i++) {
					fileContentString = spIn.getAsString("ATTACHMENT_LIST", i, "FILE_CONTENT");
					byte[] fileContent = Base64Util.getBase64Decoder(fileContentString);

					totalAttachSize += fileContent.length;

					if (totalAttachSize > (Integer.parseInt(maxAttachFileSize) * 1024L * 1024))
						throw new KSPException(ErrorConstants.BS099_errorCode,
								"Bildirim için ekli dosyaların boyutu en çok " + maxAttachFileSize + " MB olabilir!");
					

					executeSP.put(KSPParameterConstants.PARAM_KEY_FILE_NAME, spIn.getAsString("ATTACHMENT_LIST", i, "FILE_NAME"));
					executeSP.put(KSPParameterConstants.PARAM_KEY_FILE_CONTENT, fileContentString);
					executeSP.put(KSPParameterConstants.PARAM_KEY_NOTIFICATION_OID, notification.getObjid());
					ServiceExecuter.execute(executeSP);
				}
			}

			// Bildirimin motor tarafindan islenmesini engellemek icin
			boolean dontNotif = spIn.existsKey(BaseConstants.PARAM_DONT_NOTIF) && spIn.get(BaseConstants.PARAM_DONT_NOTIF).toBoolean();

			List channelAsenkronList = getDistinctNotifRuleChannels(msgFuncOid, BSConstants.NOTIF_RULE_ASENKRON, fromMbrIdOid, toMbrIdOid);
			executeSP = new SP();
			executeSP.setServiceName(MksServiceEnum.NOTIFICATION_CREATE_NOTIF_OPERATION);

			for (int i = 0; i < channelAsenkronList.size(); i++) {

				notifRuleExist = true;
				
				executeSP.put(KSPParameterConstants.PARAM_KEY_NOTIF_STAT, dontNotif ? KSPConstants.HAYIR : BSConstants.STAT_GIRIS);
				executeSP.put(KSPParameterConstants.PARAM_KEY_MSG_FUNC_OID, msgFuncOid);
				executeSP.put(KSPParameterConstants.PARAM_KEY_NOTIF_CHANNEL, channelAsenkronList.get(i).toString());
				executeSP.put(KSPParameterConstants.PARAM_KEY_NOTIFICATION_OID, notification.getObjid());
				ServiceExecuter.execute(executeSP);
			}

			List channelSenkronList = getDistinctNotifRuleChannels(msgFuncOid, BSConstants.NOTIF_RULE_SENKRON, fromMbrIdOid, toMbrIdOid);

			SP executeOutSP;
			String notifOperationOid;
			SP notifPrepSP = new SP();
			SP notifSendSP = new SP();

			for (int i = 0; i < channelSenkronList.size(); i++) {

				notifRuleExist = true;
				executeSP.put(KSPParameterConstants.PARAM_KEY_NOTIF_STAT, dontNotif ? KSPConstants.HAYIR : BSConstants.STAT_GIRIS);
				executeSP.put(KSPParameterConstants.PARAM_KEY_MSG_FUNC_OID, msgFuncOid);
				executeSP.put(KSPParameterConstants.PARAM_KEY_NOTIF_CHANNEL, channelSenkronList.get(i).toString());
				executeSP.put(KSPParameterConstants.PARAM_KEY_NOTIFICATION_OID, notification.getObjid());
				executeOutSP = ServiceExecuter.execute(executeSP);
				notifOperationOid =  executeOutSP.getAsString(KSPParameterConstants.PARAM_KEY_NOTIF_OPERATION_OID);

				try {
					notifPrepSP.clear();
					notifPrepSP.setServiceName(MksServiceEnum.NOTIFICATION_MATCH_NOTIFICATION);
					notifPrepSP.put("NOTIF_OP_OID", notifOperationOid);
					notifPrepSP.put("IS_SENKRON", true);

					SP spResult = ServiceExecuter.execute(notifPrepSP);

					if (spResult.getSize("TABLE") > 0) {
						notifSendSP.clear();
						notifSendSP.setServiceName(MksServiceEnum.NOTIFICATION_SEND_MESSAGE);
						for (int j = 0; j < spResult.getSize("TABLE"); j++) {
							notifSendSP.put("LIST_OID", spResult.get("TABLE", j, "NOTIF_LIST_OID"));
							ServiceExecuter.execute(notifSendSP);
						}
					}
				}
				catch (Exception ex) {
					MkkLogger.log(MkkLevel.WARN, ex);
					
					if(notifOperationOid != null) {
						executeOutSP.clear();
						executeOutSP.setServiceName(MksServiceEnum.BS_UPDATE_NOTIF_OPERATION_STAT);
						executeOutSP.put("NOTIF_OP_OID", notifOperationOid);
						executeOutSP.put("NOTIF_STAT", BSConstants.STAT_HATALI);
						executeOutSP.put("NOTIF_ERROR_DESC", ex.getMessage());
						ServiceExecuter.execute(executeOutSP);
					}
				}
			}

			if (notifRuleExist) {
				notification.setRecordStatus(KSPConstants.STATUS_ACTIVE); // session.refresh() ihtiyaci olmasin diye
				notification.setOperation(KSPConstants.EVET);
				session.update(notification);
				session.flush();
			}
			
			spOut.put("OBJID", notification.getObjid());

			HibernateUtil.evict(notification);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}
	
	@MksService(serviceName = MksServiceEnum.NOTIFICATION_CREATE_NOTIF_OPERATION)	
	public SP createNotifOperation(SP spIn) throws KSPException {
		SP outSP = new SP();
		try {

			Session session = HibernateUtil.getSession();
			
			NotifOperation operation = new NotifOperation();
			operation.setNotifStat(spIn.getAsString(KSPParameterConstants.PARAM_KEY_NOTIF_STAT));
			operation.setOpDate(new MKKDateTime().getDateTime());
			operation.setMsgFunctionOid(spIn.getAsString(KSPParameterConstants.PARAM_KEY_MSG_FUNC_OID));
			operation.setNotifChannel(spIn.getAsString(KSPParameterConstants.PARAM_KEY_NOTIF_CHANNEL));
			operation.setNotificationOid(spIn.getAsString(KSPParameterConstants.PARAM_KEY_NOTIFICATION_OID));
			session.save(operation);
			session.flush();
			outSP.put(KSPParameterConstants.PARAM_KEY_NOTIF_OPERATION_OID, operation.getObjid());
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return outSP;
	}
	
	@MksService(serviceName = MksServiceEnum.NOTIFICATION_CREATE_NOTIFICATION_ATTACHMENT)	
	public SP createNotificationAttachment(SP spIn) throws KSPException {
		SP outSP = new SP();
		try {

			Session session = HibernateUtil.getSession();
			
			byte[] fileContent = Base64Util.getBase64Decoder(spIn.getAsString(KSPParameterConstants.PARAM_KEY_FILE_CONTENT));

			NotificationAttachment notifAttachment = new NotificationAttachment();
			notifAttachment.setAttachment(HibernateUtil.byteToBlob(fileContent));
			notifAttachment.setFilename(spIn.getAsString(KSPParameterConstants.PARAM_KEY_FILE_NAME));
			notifAttachment.setNotificationOid(spIn.getAsString(KSPParameterConstants.PARAM_KEY_NOTIFICATION_OID));
			notifAttachment.setProcessDate(new MKKDateTime().getDateTime());
			session.save(notifAttachment);
			session.flush();
			HibernateUtil.evict(notifAttachment);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return outSP;
	}	

	/**
	 * Service name : NOTIFICATION_MAKE_INV_NOTIFICATION Yatırımcı bildirim işlemlerini kaydeder.
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.NOTIFICATION_MAKE_INV_NOTIFICATION)
	public SP insertInvNotification(SP spIn) throws KSPException {
		Session session = null;

		String fromCsdAccOid = null;
		String toCsdAccOid = null;
		String isinMicOid = "";
		SP spOut = new SP();
		String instCode = null;
		String instCodeOid = null;
		Instruction instruction = null;
		try {

			session = HibernateUtil.getSession();
			InvNotification invNotif = new InvNotification();
			invNotif.setOperation(KSPConstants.HAYIR);

			if (spIn.existsKey("MKK_INST_CODE_OID") && StringUtils.isNotBlank(spIn.getAsString("MKK_INST_CODE_OID"))) {
				invNotif.setInstCodeOid(spIn.getAsString("MKK_INST_CODE_OID"));
				instCodeOid = invNotif.getInstCodeOid();
			}
			else if (spIn.existsAndNotBlank("MKK_INST_CODE")) {
				instCode = spIn.getAsString("MKK_INST_CODE");
				instCodeOid = new InstructionCodeModel().findByInstCode(instCode).getObjid();
			}
			String transOid = spIn.existsKey("TRANS_OID") ? spIn.getAsString("TRANS_OID") : "";
			invNotif.setTransOid(transOid);

			String serviceParam = spIn.convertSPToXml();
			invNotif.setServiceParam(serviceParam);

			invNotif.setNotifCreationDate(new MKKDateTime(true).toDateString());
			if (spIn.existsKey("INSTRUCTION_OID") && !spIn.getAsString("INSTRUCTION_OID").equals("")) {
				invNotif.setInstOid(spIn.getAsString("INSTRUCTION_OID"));
				instruction = session.get(Instruction.class, spIn.getAsString("INSTRUCTION_OID"));
			}
			else
				invNotif.setInstOid("");

			if (null != instruction) {
				fromCsdAccOid = instruction.getAccountByFromCsdAccIdOid();
				toCsdAccOid = instruction.getAccountByToCsdAccIdOid();
				invNotif.setInstCodeOid(instruction.getInstCodeOid());
				isinMicOid = instruction.getIsinsMicOid();
			}
			else {
				if (spIn.existsKey("MKK_INST_FROM_MBR_ACC_OID") && StringUtils.isNotBlank(spIn.getAsString("MKK_INST_FROM_MBR_ACC_OID")))
					fromCsdAccOid = spIn.getAsString("MKK_INST_FROM_MBR_ACC_OID");

				if (spIn.existsKey("MKK_INST_TO_MBR_ACC_OID") && StringUtils.isNotBlank(spIn.getAsString("MKK_INST_TO_MBR_ACC_OID")))
					toCsdAccOid = spIn.getAsString("MKK_INST_TO_MBR_ACC_OID");
				if (spIn.existsKey("MKK_INST_CODE_OID") && StringUtils.isNotBlank(spIn.getAsString("MKK_INST_CODE_OID")))
					invNotif.setInstCodeOid(spIn.getAsString("MKK_INST_CODE_OID"));
			}

			String maxAttachFileSize = CacheUtil.getGeneralParamByKeyCode("NOTIFICATION_ATTACHMENT_MAX_FILE_SIZE_MB", "5").getKeyValue();
			long totalAttachSize = 0L;
			SP executeSP = new SP();
			executeSP.setServiceName(MksServiceEnum.NOTIFICATION_CREATE_INV_NOTIFICATION_ATTACHMENT);
			String fileContentString;
			for (int i = 0; i < spIn.getSize("ATTACHMENT_LIST"); i++) {
				fileContentString = spIn.getAsString("ATTACHMENT_LIST", i, KSPParameterConstants.PARAM_KEY_FILE_CONTENT);
				byte[] fileContent = Base64Util.getBase64Decoder(fileContentString);

				totalAttachSize += fileContent.length;

				if (totalAttachSize > (Integer.parseInt(maxAttachFileSize) * 1024L * 1024))
					throw new KSPException(ErrorConstants.BS099_errorCode,
							"Bildirim için ekli dosyaların boyutu en çok " + maxAttachFileSize + " MB olabilir!");

				executeSP.put(KSPParameterConstants.PARAM_KEY_FILE_NAME, spIn.getAsString("ATTACHMENT_LIST", i, KSPParameterConstants.PARAM_KEY_FILE_NAME));
				executeSP.put(KSPParameterConstants.PARAM_KEY_FILE_CONTENT, fileContentString);
				executeSP.put(KSPParameterConstants.PARAM_KEY_INV_NOTIFICATION_OID, invNotif.getObjid());
				ServiceExecuter.execute(executeSP);
			}

			InvNotifRule invNotifRule = getInvNotifRule(instCodeOid);
			if (invNotifRule == null) {
				invNotif.setOperation(KSPConstants.HAYIR);
				session.saveOrUpdate(invNotif);
				session.flush();
			}
			else {
				boolean instantFlag = StringUtils.equals(KSPConstants.EVET, spIn.getAsString("INSTANT_FLAG")) ? true : false;

				MkkLogger.log(MkkLevel.INFO,
						"insertInvNotification1 instCodeOid : " + instCodeOid + " InvNotifRuleOid : " + invNotifRule.getObjid() + " instantFlag : " + instantFlag + " transOid: " + transOid);

				if (instantFlag && StringUtils.equals(KSPConstants.MAKE_OPERATION, invNotifRule.getInstantFlag())) {
					invNotif.setOperation(KSPConstants.MAKE_OPERATION);
					invNotif.setPrepareStartDate(MKKDateTimeUtil.addMinutes(invNotifRule.getPostponeTime().intValue()).getDateTime());
					session.saveOrUpdate(invNotif);
					session.flush();

					MkkLogger.log(MkkLevel.INFO,
							"insertInvNotification instCodeOid : " + instCodeOid + " InvNotifRuleOid : " + invNotifRule.getObjid() + " instantFlag : " + invNotifRule.getInstantFlag() + " transOid: "
									+ transOid);
				}
				else {
					if ((instantFlag && StringUtils.equals(KSPConstants.EVET, invNotifRule.getInstantFlag()))
							|| (instantFlag && (StringUtils.isNotBlank(transOid)))
							|| ((!instantFlag && StringUtils.equals(KSPConstants.HAYIR, invNotifRule.getInstantFlag())) && StringUtils.isNotBlank(transOid))) {
						MkkLogger.log(MkkLevel.INFO, "insertInvNotification2 instCodeOid : " + instCodeOid + " isinMicOid: " + isinMicOid + " fromCsdAccOid: " + fromCsdAccOid + " toCsdAccOid: "
								+ toCsdAccOid + " InvNotifRuleOid : " + invNotifRule.getObjid() + " instantFlag : " + instantFlag);
						if (checkIsinInSecClassList(instCodeOid, isinMicOid)
								&& checkFromToAccNotEqual(instCodeOid, fromCsdAccOid, toCsdAccOid)) {

							invNotif.setOperation(KSPConstants.EVET);
							session.saveOrUpdate(invNotif);
							List<String[]> registryList = getInvestors(invNotifRule, fromCsdAccOid, toCsdAccOid, instCodeOid);
							createInvNotifOperations(spIn, invNotifRule, registryList, invNotif.getObjid(), instCodeOid, true);
							session.flush();
							HibernateUtil.evict(invNotif);
						}
						else {
							invNotif.setOperation(KSPConstants.HAYIR);
							session.saveOrUpdate(invNotif);
							session.flush();
						}
					}
					else {
						MkkLogger.log(MkkLevel.WARN,
								invNotif.getObjid() + " idli bildirimin gonderimi bu kural icin uygun degil: instantFlag [" + instantFlag + "] invNotifRule [" + invNotifRule.getObjid() + "]");
					}
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}
	
	@MksService(serviceName = MksServiceEnum.NOTIFICATION_CREATE_INV_NOTIFICATION_ATTACHMENT)	
	public SP createInvNotificationAttachment(SP spIn) throws KSPException {
		SP outSP = new SP();
		try {

			Session session = HibernateUtil.getSession();
			
			byte[] fileContent = Base64Util.getBase64Decoder(spIn.getAsString(KSPParameterConstants.PARAM_KEY_FILE_CONTENT));

			InvNotificationAttachment invNotifAttachment = new InvNotificationAttachment();
			invNotifAttachment.setAttachment(HibernateUtil.byteToBlob(fileContent));
			invNotifAttachment.setFilename(spIn.getAsString(KSPParameterConstants.PARAM_KEY_FILE_NAME));
			invNotifAttachment.setInvNotificationOid(spIn.getAsString(KSPParameterConstants.PARAM_KEY_INV_NOTIFICATION_OID));
			invNotifAttachment.setProcessDate(new MKKDateTime().getDateTime());
			session.save(invNotifAttachment);
			session.flush();
			HibernateUtil.evict(invNotifAttachment);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return outSP;
	}	

	@MksService(serviceName = MksServiceEnum.NOTIFICATION_MAKE_INV_NOTIFICATION_FOR_KAP)
	public SP makeInvNotificationForKAP(SP spIn) throws KSPException {
		String logPrefix = "makeInvNotificationForKAP [ " + spIn.getAsString("KAP_MESSAGE_ID") + " ] >> ";

		try {
			Session session = HibernateUtil.getSession();

			InvNotification invNotification = new InvNotification();
			invNotification.setServiceParam(spIn.convertSPToXml());
			invNotification.setNotifCreationDate(new MKKDateTime(true).toDateString());
			invNotification.setOperation(spIn.getSize("CORP_ACL_TABLE") > 0 ? KSPConstants.EVET : KSPConstants.HAYIR);
			session.save(invNotification);

			MkkLogger.log(MkkLevel.INFO, logPrefix + " invNotification created.");

			SP executeSP = new SP();
			executeSP.setServiceName(MksServiceEnum.NOTIFICATION_CREATE_INV_NOTIF_OPERATION);
			if (spIn.getSize("CORP_ACL_TABLE") > 0) {
				Set<String> corpAclSet = new HashSet<>();
				// For unique corps
				for (int i = 0; i < spIn.getSize("CORP_ACL_TABLE"); i++)
					corpAclSet.add(spIn.getAsString("CORP_ACL_TABLE", i, "CORP_ACL_OID"));

				for (String corpAclOid : corpAclSet) {
					if (StringUtils.isBlank(corpAclOid))
						continue;

					executeSP.put(KSPParameterConstants.PARAM_KEY_INV_NOTIFICATION_OID, invNotification.getObjid());
					executeSP.put(KSPParameterConstants.PARAM_KEY_INV_NOTIF_CORP_ACL_OID, corpAclOid);
					executeSP.put(KSPParameterConstants.PARAM_KEY_INV_NOTIF_ECAS_TYPE, BSConstants.ECAS_TYPE_KAP);
					executeSP.put(KSPParameterConstants.PARAM_KEY_INV_NOTIF_STAT, BSUtil.isNotifChoiceExistsForCorpAclOid(corpAclOid) ? BSConstants.STAT_GIRIS : BSConstants.STAT_KURAL_YOK);
					executeSP.put(KSPParameterConstants.PARAM_KEY_BUSINESS_TEMPLATE, KSPConstants.HAYIR);
					
					ServiceExecuter.execute(executeSP);
					

					MkkLogger.log(MkkLevel.INFO, logPrefix + " notifOperation created. corpAclOid :" + corpAclOid);
				}
			}
			else
				MkkLogger.log(MkkLevel.INFO, logPrefix + " CORP_ACL_TABLE size = 0, didn't create notifOperation");

			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	@MksService(serviceName = MksServiceEnum.NOTIFICATION_MAKE_INV_NOTIFICATION_WITHOUT_INVESTOR)
	public SP makeInvNotificationWithoutInvestor(SP spIn) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			String channel = spIn.getAsString("CHANNEL");
			String destination = spIn.getAsStringNotFound("DESTINATION");
			String notifSubject = spIn.getAsString("NOTIF_SUBJECT");

			// Create InvNotification
			InvNotification invNotification = new InvNotification();
			invNotification.setServiceParam(spIn.convertSPToXml());
			invNotification.setNotifCreationDate(new MKKDateTime(true).toDateString());
			invNotification.setOperation(KSPConstants.EVET);
			session.save(invNotification);
			session.flush();

			// Create InvNotifOperation
			InvNotifOperation notifOperation = new InvNotifOperation();
			notifOperation.setChannel(channel);
			notifOperation.setInvNotificationOid(invNotification.getObjid());
			notifOperation.setEcasType(BSConstants.ECAS_TYPE_FREE);
			notifOperation.setInvNotifStat(BSConstants.INVNOTIF_MSG_OKEY);
			notifOperation.setBusinessTemplate(KSPConstants.HAYIR);
			notifOperation.setOpDate(new MKKDateTime().getDateTime());

			String messageBody = "";
			try {
				if (StringUtils.isEmpty(channel) || !(channel.equals(InvNotificationChannel.EMAIL.getMapValue()) || channel.equals(InvNotificationChannel.SMS.getMapValue())))
					throw new KSPException(ErrorConstants.BS034_errorCode, "Kanal bilgisi SMS için S, Email için E olmalıdır.");

				if (StringUtils.isEmpty(destination))
					throw new KSPException(ErrorConstants.BS035_errorCode, "Gönderilecek adres boş geçilemez");

				if (spIn.existsAndNotBlank("MESSAGE_BODY")) {
					messageBody = spIn.getAsString("MESSAGE_BODY");
				}
				else if (spIn.existsAndNotBlank("TEMPLATE_CODE")) {
					NotificationSimpleTemplate notificationTemplate = new NotificationTemplateModel().findNotificationTemplateByTemplateCode(spIn.getAsString("TEMPLATE_CODE"));
					if (notificationTemplate == null || StringUtils.isBlank(notificationTemplate.getTemplate()))
						throw new KSPException(ErrorConstants.BS036_errorCode, "Belirtilen şablon kodu sistemde bulunamadı");

					// Prepare message content
					messageBody = spIn.fillTemplate(notificationTemplate);
				}
				else
					throw new KSPException(ErrorConstants.BS037_errorCode, "Mesaj İçeriği / Şablon Kodu bilgisi boş geçilemez.");
			}
			catch (KSPException e) {
				invNotification.setErrorCode(e.getCode());
				invNotification.setErrorDesc(e.getMessage());
				session.update(invNotification);

				notifOperation.setInvNotifErrorDesc(e.getMessage());
				notifOperation.setInvNotifStat(BSConstants.NOTIF_EXCEPTION);
			}

			session.save(notifOperation);

			if (StringUtils.equals(notifOperation.getInvNotifStat(),BSConstants.STAT_GIRIS)) {
				// Create InvNotificationList
				InvNotificationList invNotificationList = new InvNotificationList();
				invNotificationList.setInvNotificationOid(notifOperation.getInvNotificationOid());
				invNotificationList.setInvNotifOperation(notifOperation);
				invNotificationList.setNotifChannel(channel);
				invNotificationList.setToNotifAdress(destination);
				invNotificationList.setMsgBody(HibernateUtil.stringToClob(messageBody));
				invNotificationList.setNotifSubject(notifSubject);
				invNotificationList.setSendStartDate(new MKKDateTime(true).toDateString());
				invNotificationList.setSendStartTime(new MKKDateTime(false).toTimeString());
				invNotificationList.setNotifStat(KSPConstants.NOTIF_UNSENT);
				invNotificationList.setRecordStatus(KSPConstants.STATUS_ACTIVE);
				session.save(invNotificationList);
			}

			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	public static boolean createInvNotifOperations(SP spIn, InvNotifRule invNotifRule, List<String[]> registryList, String invNotifOid, String instCodeOid, boolean matched) throws KSPException {
		Session session;
		boolean isNotifOperationCreated = false;
		try {
			session = HibernateUtil.getSession();

			StringBuilder lobBuff = new StringBuilder();
			lobBuff.append(" createInvNotifOperations\n");
			lobBuff.append(" invNotifRule: " + invNotifRule + "\n");
			lobBuff.append(" invNotifOid: " + invNotifOid + "\n");
			lobBuff.append(" instCodeOid: " + instCodeOid + "\n");
			lobBuff.append(" matched: " + matched + "\n");
			SP executeSP = new SP();
			executeSP.setServiceName(MksServiceEnum.NOTIFICATION_CREATE_INV_NOTIF_OPERATION);
			String invNotifStat = "";
			for (Object[] row : registryList) {

				String registryOid = (String) row[0];
				String invNotifChoiceOid = (String) row[1];
				lobBuff.append(" registryOid: " + registryOid + "\n");
				lobBuff.append(" invNotifChoiceOid: " + invNotifChoiceOid + "\n");

				InvNotificationChoice invNotificationChoice = null;
				if (row[1] != null) {
					invNotificationChoice = session.get(InvNotificationChoice.class, invNotifChoiceOid);
				}

				if (invNotificationChoice != null) {
					executeSP.put(KSPParameterConstants.PARAM_KEY_INV_NOTIF_CHOICE_OID, invNotificationChoice.getObjid());
					if (matched)
						invNotifStat = BSConstants.STAT_GIRIS;
					else {
						invNotifStat = BSConstants.STAT_KURAL_YOK;
						executeSP.put(KSPParameterConstants.PARAM_KEY_INV_NOTIF_REASON,"Choice not matched");
					}
				}
				else {
					invNotifStat = BSConstants.STAT_KURAL_YOK;
				}				
				
				executeSP.put(KSPParameterConstants.PARAM_KEY_INV_REG_OID, registryOid);
				executeSP.put(KSPParameterConstants.PARAM_KEY_INV_NOTIFICATION_OID, invNotifOid);
				executeSP.put(KSPParameterConstants.PARAM_KEY_INV_NOTIF_STAT, invNotifStat);
				executeSP.put(KSPParameterConstants.PARAM_KEY_BUSINESS_TEMPLATE, KSPConstants.HAYIR);
				
				ServiceExecuter.execute(executeSP);
				
				isNotifOperationCreated = true;
			}

			InvNotifRule inr = getInvNotifRule(instCodeOid);
			if (null != inr && StringUtils.isNotBlank(inr.getBusinessServiceName()) && inr.getEcas2RcvFlag() == null && matched) {

				SP collectInfoSP = new SP(spIn);
				collectInfoSP.setServiceName(MksServiceEnum.PREP_INV_NOTIF_INFO_COLLECT_SERVICE);
				spIn.putAll(ServiceExecuter.execute(collectInfoSP));

				SP spOut = ServiceExecuter.execute(new SP(spIn).setServiceName(MksServiceEnum.valueOf(inr.getBusinessServiceName())));

				for (int i = 0; i < spOut.getSize("LIST"); i++) {
					for (InvNotificationChoice invNotificationChoice : getNotifChoiceByRegNoOid(spOut.getAsString("LIST", i, "REGISTRY_NO_OID"), BSConstants.ECAS2_TYPE)) {

						lobBuff.append(" business service registryOid: " + spOut.getAsString("LIST", i, "REGISTRY_NO_OID") + "\n");
						lobBuff.append(" business serviceinvNotifChoiceOid: " + invNotificationChoice.getObjid() + "\n");

						executeSP.put(KSPParameterConstants.PARAM_KEY_INV_NOTIFICATION_OID, invNotifOid);
						executeSP.put(KSPParameterConstants.PARAM_KEY_INV_NOTIF_CHOICE_OID, invNotificationChoice.getObjid());
						executeSP.put(KSPParameterConstants.PARAM_KEY_INV_NOTIF_STAT, BSConstants.STAT_GIRIS);
						executeSP.put(KSPParameterConstants.PARAM_KEY_BUSINESS_TEMPLATE, KSPConstants.EVET);
						
						ServiceExecuter.execute(executeSP);

						isNotifOperationCreated = true;
					}
				}
			}
			MkkLogger.log(MkkLevel.INFO, lobBuff.toString());
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return isNotifOperationCreated;
	}
	
	@MksService(serviceName = MksServiceEnum.NOTIFICATION_CREATE_INV_NOTIF_OPERATION)	
	public SP createInvNotifOperation(SP spIn) throws KSPException {
		SP outSP = new SP();
		try {

			Session session = HibernateUtil.getSession();
			
			InvNotificationChoice invNotificationChoice = null;
			
			if(spIn.existsAndNotBlank(KSPParameterConstants.PARAM_KEY_INV_NOTIF_CHOICE_OID))
					invNotificationChoice = session.get(InvNotificationChoice.class, spIn.getAsString(KSPParameterConstants.PARAM_KEY_INV_NOTIF_CHOICE_OID));
			
			InvNotifOperation ino = new InvNotifOperation();
			ino.setInvNotificationOid(spIn.getAsString(KSPParameterConstants.PARAM_KEY_INV_NOTIFICATION_OID));
			
			if (invNotificationChoice != null) {
				ino.setRegistryNoOid(invNotificationChoice.getRegistryNoOid());
				ino.setChannel(invNotificationChoice.getChannel());
				ino.setInvNotificationChoice(invNotificationChoice);
				ino.setEcasType(invNotificationChoice.getEcasType());
			}
			
			if(spIn.existsAndNotBlank(KSPParameterConstants.PARAM_KEY_INV_REG_OID))
				ino.setRegistryNoOid(spIn.getAsString(KSPParameterConstants.PARAM_KEY_INV_REG_OID));
			
			if(spIn.existsAndNotBlank(KSPParameterConstants.PARAM_KEY_INV_NOTIF_CORP_ACL_OID))
				ino.setCorpAclOid(spIn.getAsString(KSPParameterConstants.PARAM_KEY_INV_NOTIF_CORP_ACL_OID));
			
			if(spIn.existsAndNotBlank(KSPParameterConstants.PARAM_KEY_INV_NOTIF_ECAS_TYPE))
				ino.setEcasType(spIn.getAsString(KSPParameterConstants.PARAM_KEY_INV_NOTIF_ECAS_TYPE));
			
			if(spIn.existsAndNotBlank(KSPParameterConstants.PARAM_KEY_INV_NOTIF_REASON))
				ino.setInvNotifReason(spIn.getAsString(KSPParameterConstants.PARAM_KEY_INV_NOTIF_REASON));
			ino.setInvNotifStat(spIn.getAsString(KSPParameterConstants.PARAM_KEY_INV_NOTIF_STAT));
			ino.setOpDate(new MKKDateTime().getDateTime());
			ino.setBusinessTemplate(spIn.getAsString(KSPParameterConstants.PARAM_KEY_BUSINESS_TEMPLATE));
			session.save(ino);
			session.flush();
			outSP.put(KSPParameterConstants.PARAM_KEY_OBJID, ino.getObjid());
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return outSP;
	}

	public boolean createNotifOperationsAndList(SP spIn, List<String> invChoiceList, String invNotifOid, String templateCode) throws KSPException {
		boolean isNotifOperationCreated = false;
		try {
			Session session = HibernateUtil.getSession();

			String message;
			String registryOid;
			InvNotificationChoice invNotificationChoice;
			SP executeSP = new SP();
			SP executeOutSP;
			executeSP.setServiceName(MksServiceEnum.NOTIFICATION_CREATE_INV_NOTIF_OPERATION);
			
			NotificationSimpleTemplate notifTemplate = new NotificationTemplateModel().findNotificationTemplateByTemplateCode(templateCode);
			if (notifTemplate == null || StringUtils.isBlank(notifTemplate.getTemplate()))
				ExceptionHandler.throwException(new Exception("NOTIFICATION_TEMPLATE_OID: " + templateCode + " cache uzerinden okunamadi!."));
			
			for (String invNotifChoiceOid : invChoiceList) {
				invNotificationChoice = session.get(InvNotificationChoice.class, invNotifChoiceOid);
				if (invNotificationChoice == null)
					continue;

				registryOid = invNotificationChoice.getRegistryNoOid();

				// Creating InvNotifOperation ...

				executeSP.put(KSPParameterConstants.PARAM_KEY_INV_NOTIFICATION_OID, invNotifOid);
				executeSP.put(KSPParameterConstants.PARAM_KEY_INV_NOTIF_CHOICE_OID, invNotificationChoice.getObjid());
				executeSP.put(KSPParameterConstants.PARAM_KEY_INV_NOTIF_STAT, BSConstants.INVNOTIF_MSG_OKEY);
				executeSP.put(KSPParameterConstants.PARAM_KEY_BUSINESS_TEMPLATE, KSPConstants.HAYIR);
				
				executeOutSP = ServiceExecuter.execute(executeSP);

				// Creating InvNotificationList ...
				spIn.put("GREETING_MESSAGE", BSUtil.getInvestorGreetingMessage(registryOid).getAsString("GREETING_MESSAGE"));
				spIn.put("TEMP_PARAM_CHANNEL", invNotificationChoice.getChannel());
				spIn.put("TEMP_PARAM_ECAS_TYPE", invNotificationChoice.getEcasType());
				spIn.put("TEMP_PARAM_FROM_TO_FLAG", invNotificationChoice.getFromToFlag());
				spIn.put("TEMP_PARAM_LANGUAGE", invNotificationChoice.getLanguage());

				message = spIn.fillTemplate(notifTemplate);

				executeOutSP.setServiceName(MksServiceEnum.NOTIFICATION_CREATE_INV_NOTIFICATION_LIST);
				executeOutSP.put(KSPParameterConstants.PARAM_KEY_INV_NOTIF_OPERATION_OID, executeOutSP.get(KSPParameterConstants.PARAM_KEY_OBJID));
				executeOutSP.put(KSPParameterConstants.PARAM_KEY_MESSAGE, message);
				ServiceExecuter.execute(executeOutSP);
				isNotifOperationCreated = true;
			}

			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return isNotifOperationCreated;
	}

	@SuppressWarnings("unchecked")
	public List<InvNotificationChoice> getInvNotificationChoices(String registryOid, String fromToFlag) throws KSPException {
		Session session;
		try {
			session = HibernateUtil.getSession();

			String str = ("select inc from InvNotificationChoice inc " +
					" where inc.registryNoOid = :registryOid and  inc.fromToFlag = :fromToFlag ");

			Query<InvNotificationChoice> query = session.createQuery(str);
			query.setParameter("registryOid", registryOid);
			query.setParameter("fromToFlag", fromToFlag);

			return query.list();

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new ArrayList<InvNotificationChoice>();
	}

	@SuppressWarnings("unchecked")
	public static List<String[]> getInvestors(InvNotifRule invNotifRule, String fromCsdAccOid, String toCsdAccOid, String instCodeOid) throws KSPException {
		Session session;
		try {
			session = HibernateUtil.getSession();
			StringBuilder sb = new StringBuilder("");
			
//			sb.append("SELECT DISTINCT REGISTRY_NO_OID, OBJID ");
//			sb.append("FROM ( ");
//			sb.append("SELECT AI.REGISTRY_NO_OID, INC.OBJID ");
//			sb.append("FROM inv_notif_rules inr, ");
//			sb.append("inv_notification_choices inc, ");
//			sb.append("account_identities ai ");
//			sb.append("WHERE inr.inst_code_oid = :instCodeOid ");
//			sb.append("AND ai.csd_acc_id_oid = :fromCsdAccOid ");
//			sb.append("AND AI.REGISTRY_NO_OID = INC.REGISTRY_NO_OID(+) ");
//			sb.append("AND inr.ecas_type = inc.ecas_type ");
//			sb.append("AND inr.record_status = 'A' ");
//			sb.append("AND inc.record_status = 'A' ");
//			sb.append("AND ai.record_status = 'A' ");
//			sb.append("AND inc.ecas_type IN ('1', '2') ");
//			
//			sb.append("UNION ALL ");
//			sb.append("SELECT AI.REGISTRY_NO_OID, INC.OBJID ");
//			sb.append("FROM inv_notif_rules inr, ");
//			sb.append("inv_notification_choices inc, ");
//			sb.append("account_identities ai ");
//			sb.append("WHERE inr.inst_code_oid = :instCodeOid ");
//			sb.append("AND ai.csd_acc_id_oid = :toCsdAccOid ");
//			sb.append("AND AI.REGISTRY_NO_OID = INC.REGISTRY_NO_OID(+) ");
//			sb.append("AND inr.ecas_type = inc.ecas_type ");
//			sb.append("AND inr.record_status = 'A' ");
//			sb.append("AND inc.record_status = 'A' ");
//			sb.append("AND ai.record_status = 'A' ");
//			sb.append("AND inc.ecas_type IN ('1', '2') ");
			
//			sb.append("UNION ALL ");
			
			sb.append("SELECT AI.REGISTRY_NO_OID, INC.OBJID ");
			sb.append("FROM inv_notif_rules inr, ");
			sb.append("inv_notification_choices inc, ");
			sb.append("account_identities ai ");
			sb.append("WHERE inr.inst_code_oid = :instCodeOid ");
			sb.append("AND ai.csd_acc_id_oid = :fromCsdAccOid ");
			sb.append("AND AI.REGISTRY_NO_OID = INC.REGISTRY_NO_OID(+) ");
			sb.append("AND inr.ecas_type IN ('2', '3') ");
			sb.append("AND inr.record_status = 'A' ");
			sb.append("AND inc.record_status = 'A' ");
			sb.append("AND ai.record_status = 'A' ");
			sb.append("AND inc.ecas_type IN ('2') ");
			
			sb.append("UNION ALL ");
			sb.append("SELECT AI.REGISTRY_NO_OID, INC.OBJID ");
			sb.append("FROM inv_notif_rules inr, ");
			sb.append("inv_notification_choices inc, ");
			sb.append("account_identities ai ");
			sb.append("WHERE inr.inst_code_oid = :instCodeOid ");
			sb.append("AND ai.csd_acc_id_oid = :toCsdAccOid ");
			sb.append("AND AI.REGISTRY_NO_OID = INC.REGISTRY_NO_OID(+) ");
			sb.append("AND inr.ecas_type IN ('1', '3') ");
			sb.append("AND inr.record_status = 'A' ");
			sb.append("AND inc.record_status = 'A' ");
			sb.append("AND ai.record_status = 'A' ");
			sb.append("AND inc.ecas_type IN ('1') ");
			
//			sb.append("UNION ALL ");
//			sb.append("SELECT AI.REGISTRY_NO_OID, INC.OBJID ");
//			sb.append("FROM inv_notif_rules inr, ");
//			sb.append("inv_notification_choices inc, ");
//			sb.append("account_identities ai ");
//			sb.append("WHERE inr.inst_code_oid = :instCodeOid ");
//			sb.append("AND ai.csd_acc_id_oid = :toCsdAccOid ");
//			sb.append("AND AI.REGISTRY_NO_OID = INC.REGISTRY_NO_OID(+) ");
//			sb.append("AND inc.ecas_type = '2' ");
//			sb.append("AND inr.record_status = 'A' ");
//			sb.append("AND inc.record_status = 'A' ");
//			sb.append("AND ai.record_status = 'A' ");
//			sb.append("AND INR.ECAS2_RCV_FLAG = 'Y') ");
			
			Query<String[]> query = session.createSQLQuery(sb.toString());
			query.setParameter("fromCsdAccOid", fromCsdAccOid);
			query.setParameter("toCsdAccOid", toCsdAccOid);
			query.setParameter("instCodeOid", instCodeOid);

			return query.list();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new ArrayList<String[]>();
	}

	@SuppressWarnings("unchecked")
	List<String> getInvestorChoices(String fromCsdAccOid, String toCsdAccOid, String ecasType) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("SELECT INC.OBJID ");
			queryBuilder.append("  FROM INV_NOTIFICATION_CHOICES INC, ACCOUNT_IDENTITIES AI ");
			queryBuilder.append(" WHERE AI.REGISTRY_NO_OID 	= INC.REGISTRY_NO_OID(+) ");
			queryBuilder.append("   AND INC.FROM_TO_FLAG(+) = 'F' ");
			queryBuilder.append("   AND INC.RECORD_STATUS 	= 'A' ");
			queryBuilder.append("   AND AI.RECORD_STATUS 	= 'A' ");
			queryBuilder.append("   AND INC.ECAS_TYPE 		= :ecasType ");
			queryBuilder.append("   AND	AI.CSD_ACC_ID_OID 	= :fromCsdAccOid ");

			queryBuilder.append(" UNION ALL ");

			queryBuilder.append("SELECT INC.OBJID ");
			queryBuilder.append("  FROM INV_NOTIFICATION_CHOICES INC, ACCOUNT_IDENTITIES AI ");
			queryBuilder.append(" WHERE AI.REGISTRY_NO_OID 	= INC.REGISTRY_NO_OID(+) ");
			queryBuilder.append("   AND INC.FROM_TO_FLAG(+) = 'T' ");
			queryBuilder.append("   AND INC.RECORD_STATUS 	= 'A' ");
			queryBuilder.append("   AND AI.RECORD_STATUS 	= 'A' ");
			queryBuilder.append("   AND INC.ECAS_TYPE 		= :ecasType ");
			queryBuilder.append("   AND	AI.CSD_ACC_ID_OID	= :toCsdAccOid ");

			Query<String> query = session.createSQLQuery(queryBuilder.toString());
			query.setParameter("ecasType", ecasType);
			query.setParameter("fromCsdAccOid", fromCsdAccOid);
			query.setParameter("toCsdAccOid", toCsdAccOid);

			return query.list();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new ArrayList<String>();
	}

	@SuppressWarnings("unchecked")
	public static List<String[]> getNotMatchedInvestors(InvNotifRule invNotifRule, String fromCsdAccOid, String toCsdAccOid, String instCodeOid) throws KSPException {
		Session session;
		try {
			session = HibernateUtil.getSession();
			StringBuilder sb = new StringBuilder("");

			sb.append("SELECT AI.REGISTRY_NO_OID, INC.OBJID ");
			sb.append("FROM inv_notif_rules inr, ");
			sb.append("inv_notification_choices inc, ");
			sb.append("account_identities ai ");
			sb.append("WHERE     inr.inst_code_oid = :instCodeOid ");
			sb.append("AND ai.csd_acc_id_oid = :fromCsdAccOid ");
			sb.append("AND AI.REGISTRY_NO_OID = INC.REGISTRY_NO_OID(+) ");
			sb.append("AND INC.FROM_TO_FLAG (+)= 'T' ");
			sb.append("AND inr.ecas_type = inc.ecas_type ");
			sb.append("AND inr.ecas_type <> '3' ");
			sb.append("AND inr.record_status = 'A' ");
			sb.append("AND inc.record_status = 'A' ");
			sb.append("AND ai.record_status = 'A' ");
			sb.append("AND inc.ecas_type in( '1','2') ");

			sb.append("UNION ALL ");
			sb.append("SELECT AI.REGISTRY_NO_OID, INC.OBJID ");
			sb.append("FROM inv_notif_rules inr, ");
			sb.append("inv_notification_choices inc, ");
			sb.append("account_identities ai ");
			sb.append("WHERE     inr.inst_code_oid = :instCodeOid ");
			sb.append("AND ai.csd_acc_id_oid = :fromCsdAccOid ");
			sb.append("AND AI.REGISTRY_NO_OID = INC.REGISTRY_NO_OID(+) ");
			sb.append("AND INC.FROM_TO_FLAG (+)= 'T' ");
			sb.append("AND inr.ecas_type = '3' ");
			sb.append("AND inr.record_status = 'A' ");
			sb.append("AND inc.record_status = 'A' ");
			sb.append("AND ai.record_status = 'A' ");
			sb.append("AND inc.ecas_type in( '1','2') ");

			sb.append("UNION ALL ");
			sb.append("SELECT AI.REGISTRY_NO_OID, INC.OBJID ");
			sb.append("FROM inv_notif_rules inr, ");
			sb.append("inv_notification_choices inc, ");
			sb.append("account_identities ai ");
			sb.append("WHERE     inr.inst_code_oid = :instCodeOid ");
			sb.append("AND ai.csd_acc_id_oid = :toCsdAccOid ");
			sb.append("AND AI.REGISTRY_NO_OID = INC.REGISTRY_NO_OID(+) ");
			sb.append("AND INC.FROM_TO_FLAG (+)= 'F' ");
			sb.append("AND inr.ecas_type = inc.ecas_type ");
			sb.append("AND inr.ecas_type <> '3' ");
			sb.append("AND inr.record_status = 'A' ");
			sb.append("AND inc.record_status = 'A' ");
			sb.append("AND ai.record_status = 'A' ");
			sb.append("AND inc.ecas_type in( '1','2') ");

			sb.append("UNION ALL ");
			sb.append("SELECT AI.REGISTRY_NO_OID, INC.OBJID ");
			sb.append("FROM inv_notif_rules inr, ");
			sb.append("inv_notification_choices inc, ");
			sb.append("account_identities ai ");
			sb.append("WHERE     inr.inst_code_oid = :instCodeOid ");
			sb.append("AND ai.csd_acc_id_oid = :toCsdAccOid ");
			sb.append("AND AI.REGISTRY_NO_OID = INC.REGISTRY_NO_OID(+) ");
			sb.append("AND INC.FROM_TO_FLAG (+)= 'F' ");
			sb.append("AND inr.ecas_type = '3' ");
			sb.append("AND inr.record_status = 'A' ");
			sb.append("AND inc.record_status = 'A' ");
			sb.append("AND ai.record_status = 'A' ");
			sb.append("AND inc.ecas_type in( '1','2') ");

			Query<String[]> query = session.createSQLQuery(sb.toString());

			query.setParameter("fromCsdAccOid", fromCsdAccOid);
			query.setParameter("toCsdAccOid", toCsdAccOid);
			query.setParameter("instCodeOid", instCodeOid);

			return query.list();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new ArrayList<String[]>();
	}

	private static List getDistinctNotifRuleChannels(String msgFunctionOid, int senkron, String fromMbrIdOid, String toMbrIdOid) throws KSPException {
		Session session = null;
		List listChannel = null;
		try {
			session = HibernateUtil.getSession();
			String ruleHql = "select distinct nr.notifChannel from NotificationRule nr where nr.msgFunctionOid =:msgFunctionOid and synchronous = :senkron";
			if (StringUtils.isNotBlank(fromMbrIdOid) && StringUtils.isNotBlank(toMbrIdOid))
				ruleHql = ruleHql
						+ " and ((nr.fromToFlag = 'F' and nr.rcvMbrIdOid = :fromMbrIdOid) or (nr.fromToFlag = 'T' and nr.rcvMbrIdOid = :toMbrIdOid) or nr.fromToFlag is null)";
			else if (StringUtils.isNotBlank(fromMbrIdOid))
				ruleHql = ruleHql + " and ((nr.fromToFlag = 'F' and nr.rcvMbrIdOid = :fromMbrIdOid) or nr.fromToFlag is null)";
			else if (StringUtils.isNotBlank(toMbrIdOid))
				ruleHql = ruleHql + " and ((nr.fromToFlag = 'T' and nr.rcvMbrIdOid = :toMbrIdOid) or nr.fromToFlag is null)";
			Query<?> queryRule = session.createQuery(ruleHql);
			queryRule.setParameter("msgFunctionOid", msgFunctionOid);
			queryRule.setParameter("senkron", senkron);
			if (StringUtils.isNotBlank(fromMbrIdOid) && StringUtils.isNotBlank(toMbrIdOid)) {
				queryRule.setParameter("fromMbrIdOid", fromMbrIdOid);
				queryRule.setParameter("toMbrIdOid", toMbrIdOid);
			}
			else if (StringUtils.isNotBlank(fromMbrIdOid))
				queryRule.setParameter("fromMbrIdOid", fromMbrIdOid);
			else if (StringUtils.isNotBlank(toMbrIdOid))
				queryRule.setParameter("toMbrIdOid", toMbrIdOid);
			listChannel = queryRule.list();

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return listChannel;
	}

	/**
	 * Validator
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	public static void getTestResults_validate(SP spin) throws KSPException {
	}

	/**
	 * <b>Servis adi: </b>NOTIFICATION_GET_TEST_RESULTS <br>
	 * <b>Amac: </b>Test ekranına işlem sonuçlarını döndürür. <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>SENDER_REFERENCE <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>MESSAGE_OID,ORDER_INDEX,ERROR_CODE_OID
	 * </ul>
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.NOTIFICATION_GET_TEST_RESULTS)
	public SP getTestResults(SP spIn) throws KSPException {

		Session session = null;
		SP oBag = null;
		try {
			session = HibernateUtil.getSession();
			oBag = new SP();

			String senderReference = spIn.getAsString("SENDER_REFERENCE");

			Query<?> query = session.createQuery("select notif from Notification as notif "
					+ " where notif.senderReference=:senderReference "
					+ " order by to_number(notif.msgSeqNo) desc");

			query.setParameter("senderReference", senderReference);

			Iterator it = query.iterate();
			int index = 0;
			while (it.hasNext()) {

				Notification not = (Notification) it.next();

				oBag.put("TABLE", index, "MESSAGE_OID", not.getMsgIdOid());
				oBag.put("TABLE", index, "ORDER_INDEX", not.getMsgSeqNo());
				oBag.put("TABLE", index, "ERROR_CODE_OID", not.getErrorCodeOid());
				index++;
				HibernateUtil.evict(not);
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return oBag;
	}

	/**
	 * Validator
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	public static void getNotifProcesses_validate(SP spin) throws KSPException {
	}

	/**
	 * Validator
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	public static void getNotifTemplate_validate(SP spin) throws KSPException {
	}

	/**
	 * <b>Servis adi: </b>NOTIFICATION_GET_NOTIF_TEMPLATE <br>
	 * <b>Amac: </b>Şablon bilgilerini döndürür. <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>TEMPLATE_OID veya TEMPLATE_CODE <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>TEMPLATE_OID,TEMPLATE_CODE,TEMPLATE
	 * </ul>
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.NOTIFICATION_GET_NOTIF_TEMPLATE, validatorMethod = "getNotifTemplate_validate")
	public SP getNotifTemplate(SP spIn) throws KSPException {
		NotificationSimpleTemplate nTemplate = null;
		SP spOut = new SP();
		try {

			String objid = spIn.existsKey("TEMPLATE_OID") ? spIn.get("TEMPLATE_OID").toString() : "";
			String templateCode = spIn.existsKey("TEMPLATE_CODE") ? spIn.get("TEMPLATE_CODE").toString() : "";

			if (!objid.equals("")) {
				nTemplate = CacheHelper.getCacheByOid(objid, NotificationTemplate.class, NotificationSimpleTemplate.class);

			}
			else if (!templateCode.equals("")) {
				nTemplate = new NotificationTemplateModel().findNotificationTemplateByTemplateCode(templateCode);
				;
			}

			if (nTemplate != null) {
				spOut.put("TEMPLATE_OID", nTemplate.getObjid());
				spOut.put("TEMPLATE_CODE", nTemplate.getTemplateCode());
				spOut.put("TEMPLATE", nTemplate.getTemplate());
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}

		return spOut;
	}

	/**
	 * Validator
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	public static void getProcInstCodes_validate(SP spin) throws KSPException {
	}

	/**
	 * Validator
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	public static void getAllChoiceTypes_validate(SP spin) throws KSPException {
	}

	/**
	 * Validator
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	public static void getAllNotifPeriods_validate(SP spin) throws KSPException {
	}


	/**
	 * Validator
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	public static void getNotifProcessDetails_validate(SP spin) throws KSPException {
	}

	/**
	 * <b>Servis adi: </b>NOTIFICATION_GET_INV_NOTIF_CHOICES <br>
	 * <b>Amac: </b>Yatırımcı Bildirim Tercihlerini döndürür. <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>INV_NOTIF_CHOICE_OID veya REGISTRY_NO <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>INV_NOTIF_CHOICES[INV_CHOICE_OID,CHOICE_CODE,CHOICE_DESC, PROC_TYPE_CODE, PROC_TYPE_DESC,INSTRUMENT_CODE,INSTRUMENT_DESC,LANGUAGE_CODE, LANGUAGE_DESC,PERIOD_CODE,PERIOD_DESC,
	 * CHANNEL_CODE,CHANNEL_DESC,TRANSFER_LIMIT]
	 * </ul>
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@RemoteService
	@MksService(serviceName = MksServiceEnum.NOTIFICATION_GET_INV_NOTIF_CHOICES)
	public static SP getInvNotifChoices(SP spIn) throws KSPException {
		SP spOut = new SP();
		Session session = null;
		try {
			session = HibernateUtil.getSession();

			String invChoiceOid = spIn.existsKey("INV_NOTIF_CHOICE_OID") ? spIn.get("INV_NOTIF_CHOICE_OID").toString() : "";
			String registryNo = spIn.existsKey("REGISTRY_NO") ? spIn.get("REGISTRY_NO").toString() : "";
			String notifType = spIn.existsKey("NOTIF_TYPE") ? spIn.get("NOTIF_TYPE").toString() : "";
			StringBuilder sqlStr = new StringBuilder("from InvNotificationChoice inc where 1=1 ");
			Query<InvNotificationChoice> query = null;

			if (!invChoiceOid.equals(""))
				sqlStr.append(" and inc.objid = :invChoiceOid ");
			else if (!registryNo.equals(""))
				sqlStr.append(" and inc.registryNoOid = :registryNoOid ");

			if (!notifType.equals("") && !notifType.equals(InvNotificationPeriod.MONTHLY.getMapValue()))
				sqlStr.append(" and inc.ecasType = :notifType ");
			else if (!notifType.equals("") && notifType.equals(InvNotificationPeriod.MONTHLY.getMapValue()))
				sqlStr.append(" and inc.period = :notifType ");



			query = session.createQuery(sqlStr.toString());

			if (!invChoiceOid.equals(""))
				query.setParameter("invChoiceOid", invChoiceOid);
			else if (!registryNo.equals("")) {
				String registryNoOid = BSUtil.getInvestorByRegNo(registryNo);
				query.setParameter("registryNoOid", registryNoOid);
			}

			if (!notifType.equals(""))
				query.setParameter("notifType", notifType);

			List<InvNotificationChoice> list = query.list();

			InvNotificationChoice inc;
			Message message;
			LanguageModel languageModel =  new LanguageModel();
			for (int i = 0; i < list.size(); i++) {
				inc = list.get(i);
				if (inc.getRegistryNoOid() != null) {
					spOut.put("INV_NOTIF_CHOICES", i, "INV_CHOICE_OID", inc.getObjid());
					message = session.get(Message.class, inc.getMsgIdOid());
					spOut.put("INV_NOTIF_CHOICES", i, "INV_CHOICE_DEFINITION_DATE", MKKDateTimeUtil.formatAsDateSlash(MKKDateTimeUtil.parseMKKDateFormattedString(message.getReceivedDate())));
					InvProcType invProcType = InvProcType.getByMapValue(inc.getEcasType());
					spOut.put("INV_NOTIF_CHOICES", i, "NOTIF_TYPE", invProcType == null ? InvNotificationPeriod.MONTHLY.getMapValue() : inc.getEcasType());

					spOut.put("INV_NOTIF_CHOICES", i, "MBR_ID", "");
					spOut.put("INV_NOTIF_CHOICES", i, "MBR_ACC_NO", "");
					spOut.put("INV_NOTIF_CHOICES", i, "NOTIF_STAT", "A");
					spOut.put("INV_NOTIF_CHOICES", i, "NOTIF_CONTENT",  "D");
					spOut.put("INV_NOTIF_CHOICES", i, "PROC_TYPE_CODE", invProcType == null ? "" : invProcType.toString());


					Language language = languageModel.findLanguageByCode(inc.getLanguage());
					spOut.put("INV_NOTIF_CHOICES", i, "LANGUAGE_CODE", language != null ? language.getLanguageCode() : "");
					spOut.put("INV_NOTIF_CHOICES", i, "LANGUAGE_DESC", language != null ? language.getLanguageDesc() : "");

					InvNotificationPeriod period = InvNotificationPeriod.getByMapValue(inc.getPeriod());
					spOut.put("INV_NOTIF_CHOICES", i, "PERIOD_CODE", period != null ? period.name() : "");

					InvNotificationChannel channel = InvNotificationChannel.getByMapValue(inc.getChannel());
					spOut.put("INV_NOTIF_CHOICES", i, "CHANNEL_CODE", channel != null ? channel.name() : "");
					spOut.put("INV_NOTIF_CHOICES", i, "TRANSFER_LIMIT", inc.getLimit());
				}
				HibernateUtil.evict(inc);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

	/**
	 * 
	 * Bildirim Kayıtlarının olup olmadığını döndürür.
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.NOTIFICATION_IS_EXIST_NOTIFICATION)
	public SP isExistsNotification(SP spIn) throws KSPException {

		// Eğer bildirimlere bakmak için yeterli parametre yoksa mesaj işlenmemiş kabul edilir.
		if (!spIn.existsKey(BaseConstants.MESSAGE_PARAM_SENDER_REFERENCE) && !spIn.existsKey(BaseConstants.MESSAGE_PARAM_MESSAGE_OID))
			return new SP().put("EXIST", BaseConstants.HAYIR);

		try {
			String msgFunctionOid = null;
			if (spIn.existsAndNotBlank(BaseConstants.MESSAGE_PARAM_MSG_FUNCTION_OID))
				msgFunctionOid = spIn.getAsString(BaseConstants.MESSAGE_PARAM_MSG_FUNCTION_OID);
			else if (spIn.existsKey(BaseConstants.MESSAGE_PARAM_TYPE) && spIn.existsKey(BaseConstants.MESSAGE_PARAM_PURPOSE))
				msgFunctionOid = getDefinedMsgFuncOid(spIn.getAsString(BaseConstants.MESSAGE_PARAM_TYPE), spIn.getAsString(BaseConstants.MESSAGE_PARAM_PURPOSE));

			boolean includeSystemErrors = spIn.get("INCLUDE_SYSTEM_ERRORS").toBoolean();

			Long notCount = 0L;
			if (spIn.existsAndNotBlank(BaseConstants.MESSAGE_PARAM_MESSAGE_OID))
				notCount = getNotificationExistsControlQueryResult(spIn, msgFunctionOid, includeSystemErrors, true);

			// If find anything wait 1sec then search again (getting 1 more chance)
			if (notCount == 0 && spIn.existsAndNotBlank(BaseConstants.MESSAGE_PARAM_SENDER_REFERENCE)) {
				notCount = getNotificationExistsControlQueryResult(spIn, msgFunctionOid, includeSystemErrors, false);

				MkkLogger.log(MkkLevel.INFO, "NOTIFICATION_IS_EXIST_NOTIFICATION : Getting 1 more chance : Result : " + notCount);
			}

			if (notCount > 0) {
				SP spOut = new SP();
				spOut.put("EXIST", BaseConstants.EVET);
				spOut.put("NOTIF_COUNT", notCount);

				return spOut;
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP().put("EXIST", BaseConstants.HAYIR);
	}

	@SuppressWarnings("unchecked")
	private static Long getNotificationExistsControlQueryResult(SP spIn, String msgFunctionOid, boolean includeSystemErrors, boolean includeMessageIdOid) throws KSPException {
		Query<Long> query = null;

		Iterator<Long> result = null;

		Long notCount = 0L;

		boolean hasParam = false;

		try {
			Session session = HibernateUtil.getSession();

			StringBuilder notifQueryBuilder = new StringBuilder();
			notifQueryBuilder.append("  select 1 from Notification as notif, ErrorCode as errCode ");
			notifQueryBuilder.append("   where errCode.objid = notif.errorCodeOid ");
			notifQueryBuilder.append("   and (notif.notifCreationDate = trunc(sysdate - 1) or notif.notifCreationDate = trunc(sysdate) ) ");

			if (includeSystemErrors)
				notifQueryBuilder.append(" and errCode.errorCode not in (:systemErrorCodes) ");

			if (!includeMessageIdOid && spIn.existsAndNotEmpty(BaseConstants.MESSAGE_PARAM_SENDER_REFERENCE))
				notifQueryBuilder.append(" and notif.senderReference = :senderReference ");

			if (includeMessageIdOid && spIn.existsAndNotEmpty(BaseConstants.MESSAGE_PARAM_MESSAGE_OID))
				notifQueryBuilder.append(" and notif.msgIdOid = :msgIdOid ");

			if (spIn.existsAndNotEmpty("MSG_SEQ_NO"))
				notifQueryBuilder.append(" and notif.msgSeqNo = :msgSeqNo ");

			if (StringUtils.isNotBlank(msgFunctionOid))
				notifQueryBuilder.append(" and notif.msgFunctionOid = :msgFunctionOid ");

			query = session.createQuery(notifQueryBuilder.toString());

			query.setMaxResults(1);

			if (includeSystemErrors) {
				hasParam = true;
				query.setParameterList("systemErrorCodes", BaseConstants.MESSAGE_EXEC_SYSTEM_ERROR_CODES);
			}

			if (!includeMessageIdOid && spIn.existsAndNotEmpty(BaseConstants.MESSAGE_PARAM_SENDER_REFERENCE)) {
				hasParam = true;
				query.setParameter("senderReference", spIn.getAsString(BaseConstants.MESSAGE_PARAM_SENDER_REFERENCE));
			}

			if (includeMessageIdOid && spIn.existsAndNotEmpty(BaseConstants.MESSAGE_PARAM_MESSAGE_OID)) {
				hasParam = true;
				query.setParameter("msgIdOid", spIn.getAsString(BaseConstants.MESSAGE_PARAM_MESSAGE_OID));
			}

			if (spIn.existsAndNotEmpty("MSG_SEQ_NO")) {
				hasParam = true;
				query.setParameter("msgSeqNo", spIn.getAsString("MSG_SEQ_NO"));
			}

			if (StringUtils.isNotBlank(msgFunctionOid)) {
				hasParam = true;
				query.setParameter("msgFunctionOid", msgFunctionOid);
			}

			if (hasParam) {
				result = query.iterate();
				if (result.hasNext())
					notCount = 1L;
			}
			else {

				MkkLogger.log(MkkLevel.FATAL, "BSUtil.getNotificationExistsControlQueryResult, Notification Exist Query has no param; SP: " +
						spIn.convertSPToXml() + " msgFunctionOid: " + msgFunctionOid + " includeSystemErrors: " + includeSystemErrors + " includeMessageIdOid: " + includeMessageIdOid);
				notCount = 1L;
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return notCount;
	}

	/**
	 * <b>Servis adi: </b>NOTIFICATION_IS_MSG_FUNCTION_HAS_RULE Verilmiş bir mesaj fonksiyonunun tanımlı kuralı olup olmadığını kontrol eder
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.NOTIFICATION_IS_MSG_FUNCTION_HAS_RULE)
	public SP isMsgFunctionHasDefinedRule(SP spIn) throws KSPException {
		SP spOut = new SP();
		Session session = null;
		String msgFunctionOid = spIn.getAsString("MSG_FUNCTION_OID");
		boolean isExist = false;
		try {
			session = HibernateUtil.getSession();

			@SuppressWarnings("unchecked")
			Query<NotificationRule> query = session.createQuery("select nr from NotificationRule nr where nr.msgFunctionOid = :msgFunctionOid ");
			query.setParameter("msgFunctionOid", msgFunctionOid);
			List<NotificationRule> list = query.list();
			if (list.isEmpty())
				isExist = false;
			else
				isExist = true;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		spOut.put("IS_EXIST", isExist);
		return spOut;
	}

	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.NOTIFICATION_UPDATE_INV_NOTIFICATION_CHOICE_BY_REG_NO_OID)
	public SP updateInvNotificationChoicesByRegNoOid(SP spin) throws KSPException {
		SP spout = new SP();
		Session session = null;
		List<InvNotificationChoice> oldRegList;
		int index = 0;
		try {
			session = HibernateUtil.getSession();
			Query<InvNotificationChoice> query = session.createQuery("select inc from InvNotificationChoice inc " +
					"where inc.registryNoOid = :registryNoOid ");
			query.setParameter("registryNoOid", spin.getAsString("OLD_REGISTRY_NO_OID"));
			oldRegList = query.list();
			List<String> deletedInvNotificationChoiceList = new ArrayList<>();
			SP executeSP = new SP();
			SP checkSP = new SP();
			executeSP.setServiceName(MksServiceEnum.NOTIFICATION_UPDATE_INV_NOTIFICATION_CHOICE_WITH_REG_NO_OID);
			for (InvNotificationChoice inc : oldRegList) {		
				checkSP.put("REGISTRY_NO_OID", spin.getAsString("NEW_REGISTRY_NO_OID"));
				checkSP.put("CHOICE_CHANNEL", inc.getChannel());
				checkSP.put("CHOICE_PERIOD", inc.getPeriod());
				checkSP.put("CHOICE_LIMIT", inc.getLimit());
				checkSP.put("CHOICE_FROM_TO_FLAG", inc.getFromToFlag());
				checkSP.put("CHOICE_LANGUAGE", inc.getLanguage());
				checkSP.put("CHOICE_ECAS_TYPE", inc.getEcasType());
				checkSP.setServiceName(MksServiceEnum.NOTIFICATION_IS_INV_NOTIFICATION_CHOICE_EXIST);
				checkSP = ServiceExecuter.execute(checkSP);
				if (checkSP.get("IS_EXIST").toBoolean()) {
					deletedInvNotificationChoiceList.add(inc.getObjid());
				}
				else {
					executeSP.put(KSPParameterConstants.PARAM_KEY_OBJID, inc.getObjid());
					executeSP.put(KSPParameterConstants.PARAM_KEY_INV_REG_OID, spin.getAsString("NEW_REGISTRY_NO_OID"));
					ServiceExecuter.execute(executeSP);
				}
				spout.put("TABLE", index, "OBJID", inc.getObjid());
				index++;
				HibernateUtil.evict(inc);
			}
			
			Query<?> updateQuery = session.createQuery("update InvNotificationChoice i set i.recordStatus = :recordStatus where i.objid in (:objidList)");
			updateQuery.setParameterList(KSPQueryParameterConstants.QUERY_PARAM_OBJID_LIST, deletedInvNotificationChoiceList);
			updateQuery.setParameter(KSPQueryParameterConstants.QUERY_PARAM_RECORD_STATUS, KSPConstants.STATUS_DELETED);
			updateQuery.executeUpdate();
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spout;
	}
	
	@MksService(serviceName = MksServiceEnum.NOTIFICATION_IS_INV_NOTIFICATION_CHOICE_EXIST)
	public SP isInvNotificationChoiceExist(SP spIn) throws KSPException {
		SP outSP = new SP();
		try {
			Session session = HibernateUtil.getSession();
			StringBuilder queryBuilder = new StringBuilder();
			
			queryBuilder.append("select 1 from InvNotificationChoice inc ");
			queryBuilder.append("  where inc.registryNoOid = :registryNoOid ");
			queryBuilder.append("and inc.channel = :channel ");
			queryBuilder.append("and inc.period = :period ");
			queryBuilder.append("and inc.limit = :limit ");
			queryBuilder.append("and inc.fromToFlag = :fromToFlag ");
			queryBuilder.append("and inc.language = :language ");
			queryBuilder.append("and inc.ecasType = :ecasType ");
			Query<?> query = session.createQuery(queryBuilder.toString());
			query.setParameter("registryNoOid", spIn.getAsString("REGISTRY_NO_OID"));
			query.setParameter("channel", spIn.getAsString("CHOICE_CHANNEL"));
			query.setParameter("period", spIn.getAsString("CHOICE_PERIOD"));
			query.setParameter("limit", spIn.get("CHOICE_LIMIT").toBigDecimal());
			query.setParameter("fromToFlag", spIn.getAsString("CHOICE_FROM_TO_FLAG"));
			query.setParameter("language", spIn.getAsString("CHOICE_LANGUAGE"));
			query.setParameter("ecasType", spIn.getAsString("CHOICE_ECAS_TYPE"));
			outSP.put("IS_EXIST", !query.list().isEmpty());
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return outSP;
	}
	
	@MksService(serviceName = MksServiceEnum.NOTIFICATION_UPDATE_INV_NOTIFICATION_CHOICE_WITH_REG_NO_OID)
	public SP updateInvNotificationChoicesWithRegNoOid(SP spIn) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			InvNotificationChoice invChoice = session.get(InvNotificationChoice.class, spIn.getAsString(KSPParameterConstants.PARAM_KEY_OBJID));
			invChoice.setRegistryNoOid(spIn.getAsString(KSPParameterConstants.PARAM_KEY_INV_REG_OID));
			session.update(invChoice);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}

	// NOTIFICATION_GET_NOTIF_QUEUE
	@MksService(serviceName = MksServiceEnum.NOTIFICATION_GET_NOTIF_QUEUE)
	public SP getNotifQueue(SP spin) throws KSPException {
		SP spout = new SP();
		Session session = null;
		Iterator it = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select nq.objid, nq.queueName, mbr.mbrId, mbr.objid from NotificationQueue nq, Member mbr " +
					"where nq.mbrIdOid = mbr.objid " +
					"and nq.objid = :queueOid ");
			query.setParameter("queueOid", spin.getAsString("QUEUE_OID"));
			it = query.iterate();
			if (it.hasNext()) {
				Object[] obj = (Object[]) it.next();
				spout.put("QUEUE_OID", obj[0].toString());
				spout.put("QUEUE_NAME", obj[1].toString());
				spout.put("QUEUE_MBR", obj[2].toString());
				spout.put("QUEUE_MBR_OID", obj[3].toString());
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);

		}
		return spout;
	}

	public static boolean hasNotifRuleByMsgFunction(String msgFunctionOid) throws KSPException {
		Session session = null;
		boolean moreRule = false;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select nr from NotificationRule nr " +
					"where nr.msgFunctionOid = :msgFunctionOid ");
			query.setParameter("msgFunctionOid", msgFunctionOid);
			List<?> lst = query.list();
			if (lst.size() > 1) {
				moreRule = true;
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return moreRule;
	}

	// NOTIFICATION_GET_MBR_MAIL_ADDRESS
	@MksService(serviceName = MksServiceEnum.NOTIFICATION_GET_MBR_MAIL_ADDRESS)
	public SP getMbrMailAddress(SP spin) throws KSPException {
		SP spout = new SP();
		Session session = null;
		Iterator it = null;
		try {
			session = HibernateUtil.getSession();
			String sqlStr = "", mbrIdOid = "", msgTypeOid = "", msgFuncOid = "";
			if (spin.existsAndNotBlank("MBR_ID_OID")) {
				mbrIdOid = spin.getAsString("MBR_ID_OID");
			}
			else if (spin.existsAndNotBlank("MBR_ID")) {
				mbrIdOid = getMemberOidFromIdFromCache(spin.getAsString("MBR_ID"));
			}
			if (spin.existsAndNotBlank("MSG_FUNCTION_OID")) {
				SP temp = new SP();
				temp.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_MSG_FUNC);
				temp.put("MSG_FUNC_OID", spin.getAsString("MSG_FUNCTION_OID"));
				temp = ServiceExecuter.execute(temp);
				msgTypeOid = temp.getAsString("MSG_TYPE_OID");
				msgFuncOid = spin.getAsString("MSG_FUNCTION_OID");
			}
			else if (!spin.getAsString("MSG_FUNCTION").equals("")) {
				SP temp = new SP();
				temp.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_MSG_FUNC);
				temp.put("MSG_FUNC_CODE", spin.getAsString("MSG_FUNCTION"));
				temp = ServiceExecuter.execute(temp);
				msgFuncOid = temp.getAsString("MSG_FUNC_OID");
				msgTypeOid = temp.getAsString("MSG_TYPE_OID");
			}

			sqlStr = "select nma from NotifMbrMailAddress nma " +
					"where nma.recordStatus = 'A' ";

			if (!mbrIdOid.equals("")) {
				sqlStr += "and nma.mbrIdOid = :mbrIdOid ";
			}
			if (!msgTypeOid.equals("")) {
				sqlStr += "and nma.msgTypeOid = :msgTypeOid ";
			}
			if (!msgFuncOid.equals("")) {
				sqlStr += "and (nma.msgFunctionOid = :msgFunctionOid or nma.msgFunctionOid is null ) ";
			}
			Query<?> query = session.createQuery(sqlStr);
			if (!mbrIdOid.equals("")) {
				query.setParameter("mbrIdOid", mbrIdOid);
			}
			if (!msgTypeOid.equals("")) {
				query.setParameter("msgTypeOid", msgTypeOid);
			}
			if (!msgFuncOid.equals("")) {
				query.setParameter("msgFunctionOid", msgFuncOid);
			}
			it = query.iterate();
			String defaultMail = "";
			boolean isCorrect = false;
			while (it.hasNext()) {
				NotifMbrMailAddress nma = (NotifMbrMailAddress) it.next();
				if (nma.getMsgFunctionOid() == null)
					defaultMail = nma.getMailAddress();
				else {
					spout.put("MAIL_ADDRESS", nma.getMailAddress());
					isCorrect = true;
				}
			}
			if (!isCorrect)
				spout.put("MAIL_ADDRESS", defaultMail);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);

		}
		return spout;
	}

	public static boolean isMsgTypeDefinedAndHasMsgFunction(String msgType, String msgFunction) throws KSPException {
		Session session = null;
		boolean control = false;
		try {
			session = HibernateUtil.getSession();
			String q = "";
			if (!StringUtils.equals("", msgFunction)) {
				q = " SELECT mf.msgType.msgType " +
						" FROM MsgFunction mf" +
						" WHERE mf.msgType.msgType =:msgType " +
						" AND mf.msgFunction =:msgFunction";
			}
			else if (StringUtils.equals("", msgFunction)) {
				q = " select mf from MsgFunction mf where mf.objid in " +
						"(select nr.msgFunctionOid from NotificationRule nr where nr.notifChannel='EM')" +
						" and mf.msgType.msgType =:msgType ";
			}
			Query<?> query = session.createQuery(q);
			query.setParameter("msgType", msgType);
			if (!StringUtils.equals("", msgFunction))
				query.setParameter("msgFunction", msgFunction);

			Iterator it = query.iterate();
			if (it.hasNext())
				control = true;
		}
		catch (Exception e) {
			throw new KSPException(e);
		}
		finally {

		}
		return control;
	}

	/**
	 * <b>Servis adi: </b> UPDATE_NOTIFLIST_CONFIRM_FLAG <br>
	 * <b>Amac: </b>Takasbank tan gelen bizim gönderdiğimiz bildirimi aldıklarını belirten servis <br>
	 * <b>Spec: </b>YOK <br>
	 * <b>Input: </b>JMS_MESSAGE_ID, NOTIFLIST_REF_NO <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>null
	 * </ul>
	 * 
	 * @param SP
	 * @return SP
	 * @throws KSPException
	 */

	@MksService(serviceName = MksServiceEnum.UPDATE_NOTIFLIST_CONFIRM_FLAG)
	public SP updateNotifListConfirmFlag(SP inSP) throws KSPException {
		Session session = null;
		NotificationList notifList = null;
		String jmsMessageId = inSP.getAsString("JMS_MESSAGE_ID");
		BigDecimal notifListRefNo = new BigDecimal(inSP.getAsString("NOTIFLIST_REF_NO"));

		try {
			session = HibernateUtil.getSession();

			int a = 100;
			int size = 0;
			SP executeSP = new SP();
			SP resultSP = new SP();
			executeSP.setServiceName(MksServiceEnum.NOTIFICATION_GET_NOTIFICATION_LIST_BY_REFERENCE);
			executeSP.put(KSPParameterConstants.PARAM_KEY_REFERENCE, notifListRefNo);
			while (size == 0 && a > 0) {
				resultSP = ServiceExecuter.execute(executeSP);
				size = resultSP.get(KSPParameterConstants.PARAM_KEY_SIZE).toInteger().intValue();
				if (size == 0)
					Thread.sleep(100);
				a--;
			}

			if (size == 0) {
				MkkLogger.log(MkkLevel.WARN, "updateNotifListConfirmFlag; Notif_list kaydi henuz olusmamis, islem tekrar edilecek. NOTIF_LIST_REFNO: " + inSP.getAsString("NOTIFLIST_REF_NO"));
				throw new KSPException(ErrorConstants.X004_errorCode, "");
			}

			notifList = session.get(NotificationList.class, resultSP.getAsString(KSPParameterConstants.PARAM_KEY_OBJID));
			notifList.setConfirmStat(BSConstants.NOTIF_LIST_IS_CONFIRMED);
			notifList.setAckReceiveTime(new MKKDateTime(false).toTimeString());
			notifList.setConfirmJmsMsgId(jmsMessageId);
			session.update(notifList);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}
	
	@MksService(serviceName = MksServiceEnum.NOTIFICATION_GET_NOTIFICATION_LIST_BY_REFERENCE)	
	public SP getNotificationListByReference(SP spIn) throws KSPException {
		SP outSP = new SP();
		try {
			Session session = HibernateUtil.getSession();
			@SuppressWarnings("unchecked")
			Query<String> query = session.createQuery("select n.objid from NotificationList n where n.notifListRefNo=:notifListRefNo ");
			query.setParameter("notifListRefNo", spIn.get(KSPParameterConstants.PARAM_KEY_REFERENCE).toBigDecimal());
			List<String> list = query.list();
			int size = list.size();
			if(size>0)
				outSP.put(KSPParameterConstants.PARAM_KEY_OBJID, list.get(0));
			outSP.put(KSPParameterConstants.PARAM_KEY_SIZE, size);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return outSP;
	}

	public static SP getInvestorGreetingMessage(String registryNoOid) throws KSPException {
		SP outSP = new SP();
		try {
			SP serviceSP = new SP();
			serviceSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_INVESTOR_PASSWORD_INFO);
			serviceSP.put("REGISTRY_NO_OID", registryNoOid);
			serviceSP = ServiceExecuter.execute(serviceSP);

			outSP.put("GREETING_MESSAGE", serviceSP.getAsStringNotFound("GREETING_MESSAGE"));
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return outSP;
	}

	/**
	 * Bildirim kayıtlarını kurala göre kontrol eden metod
	 * 
	 * @param spin
	 * @param nRule
	 * @param sdrMbrIdOid
	 * @param msgChannel
	 * @param toType
	 * @param errorOid
	 * @param hatasizErrorOid
	 * @return
	 * @throws KSPException
	 */
	public static String controlNotification(SP spIn, NotificationRule nRule, String sdrMbrIdOid, String msgChannel,
			String errorOid, String hatasizErrorOid) throws KSPException {
		String outString = "";
		SP memberSP = null;
		String msgUser = null;
		try {
			if (nRule.getNotifIfErr().equals(KSPConstants.HAYIR) && !errorOid.equals(hatasizErrorOid)) {
				outString = "Kural başarılı mesajlar için, ancak bildirim hata kodu '0000' değil. ";
				return outString;
			}
			if (nRule.getNotifIfErr().equals(KSPConstants.EVET) && errorOid.equals(hatasizErrorOid)) {
				outString = "Kural başarısız mesajlar için, ancak bildirim hata kodu '0000'. ";
				return outString;

			}
			if (!nRule.getMbrIdOid().equals("ALL") && !nRule.getMbrIdOid().equals(sdrMbrIdOid)) {
				outString = "Kuralda geçen üye ile gönderen üye birbirine eşit değildir. ";
				return outString;

			}
			if (nRule.getErrorCodeOid() != null && !nRule.getErrorCodeOid().equals(errorOid)) {
				outString = "Kuralda belirlenen hata kodu ile bildirimin hata kodu uyumlu değil. ";
				return outString;

			}

			if (nRule.getExceptionalErrorCodes() != null) {
				String errorCode = "";
				if (StringUtils.isNotBlank(errorOid)) {
					ErrorCode ec = CacheHelper.getCacheByOid(errorOid, ErrorCode.class);
					if (ec != null) {
						errorCode = ec.getErrorCode();
					}
					if (StringUtils.contains(nRule.getExceptionalErrorCodes(), errorCode)) {
						outString = "Kural bazında '" + errorCode + "' hata kodu için bildirim gönderilmemesi işaretlendiğinden gönderilmedi. ";
						return outString;
					}
				}
			}

			if (!nRule.getMsgChannel().equals(String.valueOf(BaseConstants.CHANNEL_OTHER)) && !nRule.getMsgChannel().equals(msgChannel)) {
				outString = "Kuralın kanalı ile bildirim kanalı uyumlu değil. ";
				return outString;
			}

			if (nRule.getToType().equals(BSConstants.ONLINE_ENTEGRATION)) {

				if (StringUtils.isNotBlank(nRule.getToMbrParam()) && StringUtils.isNotBlank(nRule.getToCancelMbrParam())) {
					if (spIn.getAsString(nRule.getToMbrParam()).equals(spIn.getAsString(nRule.getToCancelMbrParam()))) {
						outString = "Kuralda mesaj gönderilecek taraf üye ise üye ve " +
								"üye iptal parametrelerine karşılık gelen değerleri karşılaştırılır. " +
								"İki değer eşit olduğundan kural geçersiz. ";
						return outString;
					}
				}

			}

			if (nRule.getToType().equals(BSConstants.MEMBER)) {
				boolean isMsgMemberNull = true;
				try {
					if (StringUtils.isNotBlank(nRule.getToMbrIdOid())) {
						if (nRule.getToMbrIdOid() != null) {
							isMsgMemberNull = false;
							memberSP = getMemberFromCache(nRule.getToMbrIdOid(), "");
						}
					}
					else if (StringUtils.isNotBlank(nRule.getToMbrParam())) {
						memberSP = getMemberFromCache("", spIn.getAsString(nRule.getToMbrParam()));
						isMsgMemberNull = false;
					}
				}
				catch (Exception e) {
					MkkLogger.log(MkkLevel.WARN, "Rule objid: " + nRule.getObjid() + " SP den member parametresi alinamadi.");
					ExceptionHandler.throwException(e);
				}

				if (isMsgMemberNull) {
					outString = "Kuralın gönderilecek üye parametresi boş değil, ancak parametreye ait üye bulunamadı. ";
					return outString;
				}

				if (StringUtils.isNotBlank(nRule.getToMbrParam()) && StringUtils.isNotBlank(nRule.getToCancelMbrParam())) {
					if (spIn.getAsString(nRule.getToMbrParam()).equals(spIn.getAsString(nRule.getToCancelMbrParam()))) {
						outString = "Kuralda mesaj gönderilecek taraf üye ise üye ve " +
								"üye iptal parametrelerine karşılık gelen değerleri karşılaştırılır. " +
								"İki değer eşit olduğundan kural geçersiz. ";
						return outString;
					}
				}

				if (!memberSP.getAsString("MBR_ID").equals(KSPConstants.MKK_CODE)
						&& !(nRule.getNotifChannel().equals(BSConstants.SONIC_MESAJ))) {
					if (StringUtils.isNotEmpty(memberSP.getAsString("MBR_STATUS_CODE"))) {
						if (StringUtils.equals(memberSP.getAsString("MBR_STATUS_CODE"), KSPConstants.MEMBER_STATUS_CLOSED)
								|| StringUtils.equals(memberSP.getAsString("MBR_STATUS_CODE"), KSPConstants.MEMBER_STATUS_END_MEMBERSHIP)) {
							outString = "Bildirim gönderilecek üye statüsü kapalıdır. ";
							return outString;
						}
					}
				}

				if (!memberSP.getAsString("MBR_ID").equals(KSPConstants.MKK_CODE)
						&& !(nRule.getNotifChannel().equals(BSConstants.SONIC_MESAJ))) {
					if (StringUtils.equals(memberSP.getAsString("MBR_OP_STAT"), KSPConstants.MEMBER_OPSTAT_CLOSED)) {
						outString = "Bildirim gönderilecek üye işlem durumu kapalıdır. ";
						return outString;
					}
				}

				if (nRule.getNotifChannel().equals(BSConstants.SONIC_MESAJ)) {
					String rcvMbrOid = nRule.getRcvMbrIdOid();
					String ruleMbrOid = nRule.getToMbrIdOid();

					if (nRule.getToMbrParam() == null && !StringUtils.equals(ruleMbrOid, rcvMbrOid)) {
						outString = "Üyeye bildirim yapılacak ve gönderim kanalı SONIC ise " +
								"kuralda girilen Sonic Kuyruğunun üyesi bildirim yapılacak üye olmalı " +
								"kriteri sağlanamadığından kural geçersiz. ";
						return outString;
					}

					if (StringUtils.isNotBlank(nRule.getToMbrParam())) {
						if (!StringUtils.equals(rcvMbrOid, memberSP.getAsString("MBR_OID"))) {
							outString = "Üyeye bildirim yapılacak ve gönderim kanalı SONIC ise " +
									"kuralda girilen Sonic Kuyruğunun üyesi bildirim yapılacak üye olmalı " +
									"kriteri sağlanamadığından kural geçersiz. ";
							return outString;
						}
					}
				}
			}
			if (nRule.getToType().equals(BSConstants.ONLINE_ENTEGRATION)) {
				if (StringUtils.isNotBlank(nRule.getToMbrParam()) && StringUtils.isNotBlank(nRule.getMbrIdOid())) {
					if (nRule.getToMbrIdOid() != null && !StringUtils.equals(nRule.getToMbrIdOid(), getMemberOidFromIdFromCache(spIn.getAsString(nRule.getToMbrParam())))){
						outString = "OI bildiriminde parametrede yer alan üye ile bildirim kuralında yer alan üye farklıdır.";
						return outString;
					}
				}
			}
			if (nRule.getToType().equals(BSConstants.USER)) {
				try {
					if (StringUtils.isNotBlank(nRule.getToUserCodeOid()))
						msgUser = nRule.getToUserCodeOid();
					else if (StringUtils.isNotBlank(nRule.getToUsrParam()))

						if (nRule.getToUsrParam().equals("REGISTRY_NO")) {
							msgUser = getDefinedInvestor(spIn.getAsString(nRule.getToUsrParam()));
						}
						else {
							msgUser = getDefinedUser(spIn.getAsString(nRule.getToUsrParam()));
						}
				}
				catch (Exception ex) {
					MkkLogger.log(MkkLevel.WARN, "Rule objid: " + nRule.getObjid() + " SP den user parametresi alinamadi.");
					ExceptionHandler.throwException(ex);
				}
				if (msgUser == null) {
					outString = "Kuralın gönderilecek kullanıcı parametresi boş değil, ancak parametreye ait kullanıcı bulunamadı. ";
					return outString;
				}
			}

			if (nRule.getToType().equals(BSConstants.SWIFT)) {
				try {
					if (StringUtils.isNotBlank(nRule.getToMbrParam())) {
						memberSP = getMemberFromCache("", spIn.getAsString(nRule.getToMbrParam()));
						if (memberSP == null) {
							MkkLogger.log(MkkLevel.WARN, "Rule objid: " + nRule.getObjid() + " Kuralın gönderilecek üye parametresi boş değil, ancak parametreye ait üye bulunamadı.");
							return "Kuralın gönderilecek üye parametresi boş değil, ancak parametreye ait üye bulunamadı.";
						}
					}
				}
				catch (Exception e) {
					MkkLogger.log(MkkLevel.WARN, "Rule objid: " + nRule.getObjid() + " SP den member parametresi alinamadi. Hata : " + e.getMessage());
					return "Kuralın gönderilecek üye parametresi kontrol edilirken hata alindi";
				}
			}
		}
		catch (Exception ex) {
			ExceptionHandler.throwException(ex);
		}

		return outString;
	}

	@MksService(serviceName = MksServiceEnum.NOTIFICATION_CREATE_NOTIF_LIST)
	public SP createNotifList(SP spin) throws KSPException {
		Session session = null;
		SP spOut = new SP();
		try {
			session = HibernateUtil.getSession();
			Notification not = session.get(Notification.class, spin.getAsString("NOTIFICATION_OID"));
			NotificationRule nRule = session.get(NotificationRule.class, spin.getAsString("NOTIF_RULE_OID"));

			SP notifSP = spin.get("SP").toSP();
			String toMbrIdOid = spin.getAsString("TO_MBR_ID_OID");
			String toUserCodeOid = spin.getAsString("TO_USER_CODE_OID");
			String destination = spin.getAsString("DESTINATION");
			BigDecimal notifListRefNo = spin.get("NOTIF_LIST_REFNO").toBigDecimal();

			if (nRule.getNotifChannel().equals(BSConstants.SWIFT_KANAL) && StringUtils.isNotEmpty(nRule.getSwiftMsgType())) {
				int index = 1;
				String notifType = nRule.getSwiftMsgType();
				String swiftSendRef = "";
				SP addServiceParam = new SP();
				String swiftToMbrId = null;

				// Send to specific member
				if (StringUtils.isNotEmpty(nRule.getToMbrParam())) {
					swiftToMbrId = notifSP.getAsString(nRule.getToMbrParam());
					MkkLogger.log(MkkLevel.INFO, "createNotifList >> Swift Mbr Param exists, using : " + nRule.getToMbrParam() + " find : " + swiftToMbrId);
					toMbrIdOid = new MemberModel().findByMbrId(swiftToMbrId).getObjid();
				}

				List<String> fopNotifParamBicCodeList = getFopNotifParamBicCodeList(notifType, swiftToMbrId);
				SP sequenceSP = new SP();
				sequenceSP.setServiceName(MksServiceEnum.SERVICE_SEQUENCE_GENERATOR);
				sequenceSP.put(KSPParameterConstants.PARAM_KEY_SEQUENCE_NAME, "MKK_SWIFT_SEND_REF");
				SP executeSP = new SP();
				for (String fopNotifParamBicCode : fopNotifParamBicCodeList) {
					addServiceParam.put("MSG_RCV_BIC", fopNotifParamBicCode);
					addServiceParam.put("PURPOSE_MSG_TYPE", notifType.substring(2, 5));
					addServiceParam.put("MSG_SDR_BIC", CacheUtil.getGeneralParamByKeyCode("MKK_BIC_CODE", KSPConstants.MKK_BIC_CODE).getKeyValue());
					addServiceParam.put("SWIFT_PROCESS_REF", notifSP.get("SWIFT_PROCESS_REF"));

					if (notifSP.existsAndNotEmpty("MKK_SEND_REF"))
						swiftSendRef = notifSP.getAsString("MKK_SEND_REF");
					else
						swiftSendRef = ServiceExecuter.execute(sequenceSP).get(KSPParameterConstants.PARAM_KEY_SEQUENCE_NO).toString();

					addServiceParam.put("MKK_SEND_REF", swiftSendRef);
					addServiceParam.put("MKK_SWIFT_SEND_REF", KSPConstants.MKK_CODE + swiftSendRef);

					executeSP.clear();
					executeSP.setServiceName(MksServiceEnum.NOTIFICATION_SINGLE_NOTIF_LIST_CREATOR);
					executeSP.put(KSPParameterConstants.PARAM_KEY_NOTIF_SP, notifSP);
					executeSP.put(KSPParameterConstants.PARAM_KEY_ADD_SERVICE_PARAM_SP, addServiceParam);
					executeSP.put(KSPParameterConstants.PARAM_KEY_NOTIFICATION_OID, not.getObjid());
					executeSP.put(KSPParameterConstants.PARAM_KEY_NOTIF_RULE_OID, nRule.getObjid());
					executeSP.put(KSPParameterConstants.PARAM_KEY_TO_MBR_ID_OID, toMbrIdOid);
					executeSP.put(KSPParameterConstants.PARAM_KEY_TO_USER_CODE_OID, toUserCodeOid);
					executeSP.put(KSPParameterConstants.PARAM_KEY_DESTINATION, destination);
					executeSP.put(KSPParameterConstants.PARAM_KEY_REFERENCE, notifListRefNo);
					executeSP.put(KSPParameterConstants.PARAM_KEY_ORDER_INDEX, index);
					
					spOut.put("TABLE", index, "NOTIF_LIST_OID",ServiceExecuter.execute(executeSP).getAsString(KSPParameterConstants.PARAM_KEY_NOTIF_LIST_OID));

					index++;
				}
			}
			else {
				if (nRule.getNotifChannel().equals(BSConstants.ENTEGRASYON) && nRule.isAsyncOnlineResult()) {
					spOut.put("TABLE", 0, "OI_ASYNC_SERVICE_RESULT_OID", OIUtil.createOnlineServiceResult(notifSP, not, nRule, null));
				}
				else {
					boolean newOIServiceEnabled = CacheUtil.getGeneralParamValue(BSConstants.OI_ASYNC_SERVICE_RESULT_SYSTEM_ENABLED, "0").equals("1");

					if (!nRule.getNotifChannel().equals(BSConstants.ENTEGRASYON) || !newOIServiceEnabled)
						spOut.put("TABLE", 0, "NOTIF_LIST_OID", BSUtil.createNotifList(notifSP, not, nRule, toMbrIdOid, toUserCodeOid, destination, notifListRefNo));

				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}
	
	@MksService(serviceName = MksServiceEnum.NOTIFICATION_SINGLE_NOTIF_LIST_CREATOR)
	public static SP singleNotifListCreator(SP spIn) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			SP notifSP = spIn.get(KSPParameterConstants.PARAM_KEY_NOTIF_SP).toSP();
			SP addServiceParam = spIn.get(KSPParameterConstants.PARAM_KEY_ADD_SERVICE_PARAM_SP).toSP();
			Notification notif = session.get(Notification.class, spIn.getAsString(KSPParameterConstants.PARAM_KEY_NOTIFICATION_OID));
			NotificationRule nRule = session.get(NotificationRule.class, spIn.getAsString(KSPParameterConstants.PARAM_KEY_NOTIF_RULE_OID));
			String toMbrIdOid = spIn.getAsString(KSPParameterConstants.PARAM_KEY_TO_MBR_ID_OID);
			String toUserCodeOid = spIn.getAsString(KSPParameterConstants.PARAM_KEY_TO_USER_CODE_OID);
			String destination = spIn.getAsString(KSPParameterConstants.PARAM_KEY_DESTINATION);
			BigDecimal notifListRefNo = spIn.get(KSPParameterConstants.PARAM_KEY_REFERENCE).toBigDecimal();
			Long orderIndex = spIn.get(KSPParameterConstants.PARAM_KEY_ORDER_INDEX).toLong();
			String objid = createNotifList(notifSP, notif, nRule, toMbrIdOid, toUserCodeOid, destination, notifListRefNo, orderIndex, addServiceParam);
			return new SP().put(KSPParameterConstants.PARAM_KEY_NOTIF_LIST_OID, objid);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}

	public static String createNotifList(SP spIn, Notification not, NotificationRule nRule, String toMbrIdOid, String toUserCodeOid, String destination, BigDecimal notifListRefNo)
			throws KSPException {

		return createNotifList(spIn, not, nRule, toMbrIdOid, toUserCodeOid, destination, notifListRefNo, 1L, null);
	}

	/**
	 * NOTIF_LISTS tablosuna mesajla ile bilgileri ve gönderilecek mesajı kaydeder.
	 * 
	 * @param spin
	 * @param not
	 * @param nRule
	 * @param toMbrIdOid
	 * @param toUserCodeOid
	 * @param destination
	 * @param notifListRefNo
	 * @throws KSPException
	 */
	public static String createNotifList(SP spIn, Notification not, NotificationRule nRule, String toMbrIdOid, String toUserCodeOid, String destination, BigDecimal notifListRefNo,
			Long seqNo, SP addServiceParam) throws KSPException {

		Session session = null;
		String xmlMessage = "", messageToBeWritten = "";
		MKKDateTime sendStartDate = null;
		MKKDateTime mkkTime = new MKKDateTime(false);
		int residualDay = 0, residualHour = 0, residualMinute = 0;
		String sendStartTime = "";
		String isValidationOccurs = CacheUtil.getGeneralParamByKeyCode(BSConstants.BS14_XML_VALIDATION, BSConstants.BS14_XML_VALIDATION_TRUE)
				.getKeyValue();
		String notifSubject = spIn.existsAndNotBlank("SUBJECT_PARAM") ? spIn.getAsString("SUBJECT_PARAM")
				: StringUtils.isNotBlank(nRule.getNotifSubject()) ? nRule.getNotifSubject() : BSConstants.NOTIF_SUBJECT;
		String notifListOid = "";
		FileOutputStream fos = null;
		ZipOutputStream zip = null;

		try {

			session = HibernateUtil.getSession();

			if (StringUtils.isNotBlank(nRule.getNotifDayParam()))
				sendStartDate = new MKKDateTime(spIn.getAsString(nRule.getNotifDayParam()));
			else {
				int plusMinus = nRule.getPlusMinusDate().intValue();
				sendStartDate = MKKDateTimeUtil.addDays(new MKKDateTime(spIn.getAsString("CREATE_DATE")), plusMinus);
			}

			NotificationSimpleTemplate nTemplate = CacheHelper.getCacheByOid(nRule.getTemplateOid(), NotificationTemplate.class,
					NotificationSimpleTemplate.class);

			if (nTemplate == null || StringUtils.isBlank(nTemplate.getTemplate()))
				ExceptionHandler.throwException(new Exception("NOTIFICATION_OID: " + not.getObjid()
						+ " NOTIFICATION_TEMPLATE_OID: " + nRule.getTemplateOid() + " cache uzerinden okunamadi!."));

			MkkLogger.log(MkkLevel.INFO, "NOTIFICATION_OID: " + not.getObjid() + " NOTIFICATION_TEMPLATE_OID : " + nTemplate.getObjid());

			if (spIn.existsKey("CORE_RC"))
				spIn.remove("CORE_RC");

			if (spIn.existsKey("CORE_SIGN"))
				spIn.remove("CORE_SIGN");

			if (nRule.getNotifChannel().equals(BSConstants.SONIC_MESAJ))
				spIn.clearXmlCharacterFromValue();

			if (addServiceParam != null && !addServiceParam.isEmpty()) {
				SP tempSP = new SP(spIn);
				tempSP.putAll(addServiceParam);
				xmlMessage = tempSP.fillTemplate(nTemplate);
			}
			else {
				xmlMessage = spIn.fillTemplate(nTemplate);
			}

			if (nRule.getNotifChannel().equals(BSConstants.SONIC_MESAJ) || nRule.getNotifChannel().equals(BSConstants.BISTECH_KANAL)) {
				if (isValidationOccurs.equals(BSConstants.BS14_XML_VALIDATION_TRUE) && nRule.getValidation() != null
						&& nRule.getValidation().toString().equals(BSConstants.CHECKED)) {
					try {
						XmlOptions xmloptions = new XmlOptions();
						ArrayList errorList = new ArrayList();
						xmloptions.setErrorListener(errorList);

						XmlObject xmlObject = XmlObject.Factory.parse(Tools.getResourceContentStream(nRule.getXsdGeneratedName()),
								xmloptions.setLoadLineNumbers().setLoadMessageDigest());
						XmlObject[] schemas = new XmlObject[] { xmlObject };
						SchemaTypeLoader loader = XmlBeans.compileXsd(schemas, null,
								new XmlOptions().setErrorListener(null).setCompileDownloadUrls().setCompileNoPvrRule());
						XmlObject object = loader.parse(xmlMessage, null,
								new XmlOptions().setLoadLineNumbers(XmlOptions.LOAD_LINE_NUMBERS_END_ELEMENT));
						object.validate(new XmlOptions().setErrorListener(errorList));

						String validateErorAll = "";
						String validateEror = "";

						for (int i = 0; i < errorList.size(); i++) {
							XmlError error = (XmlError) errorList.get(i);
							validateEror = error.getMessage() + " Line:" + error.getLine();
							validateErorAll = validateErorAll + " " + i + "-->" + validateEror;
							MkkLogger.log(MkkLevel.WARN,
									not.getObjid() + " objid li XML VALIDATE EDILIYOR : SONUC " + i + "hata mesajı : " + validateEror);
						}

						if (errorList.size() > 0) {
							throw new KSPException(ErrorConstants.X010_errorCode, "Validate edilen XML hatalı. Hata : {0}",
									new String[] { validateErorAll });
						}
						else {
							MkkLogger.log(MkkLevel.INFO, not.getObjid() + " objid li XML_VALIDATE EDILDI.");
						}

					}
					catch (Exception e) {

						MkkLogger.log(MkkLevel.WARN, null, e);
						if (((KSPException) e).getCode().equals(ErrorConstants.X010_errorCode))
							ExceptionHandler.throwException(e);
						else
							throw new KSPException(ErrorConstants.X001_errorCode, "");
					}
				}

				String outgoingBodyXml = Tools.translateLineEndings(xmlMessage);
				messageToBeWritten = outgoingBodyXml;

			}
			else if (nRule.getNotifChannel().equals(BSConstants.SWIFT_KANAL)) {

				String isValidationOccursForSwift = CacheUtil
						.getGeneralParamByKeyCode(BSConstants.BS14_XML_VALIDATION_FOR_SWIFT, BSConstants.BS14_XML_VALIDATION_FOR_SWIFT_TRUE)
						.getKeyValue();

				if (isValidationOccursForSwift.equals(BSConstants.BS14_XML_VALIDATION_FOR_SWIFT_TRUE) && nRule.getValidation() != null
						&& nRule.getValidation().toString().equals(BSConstants.CHECKED)) {
					try {
						XmlOptions xmloptions = new XmlOptions();
						ArrayList errorList = new ArrayList();
						xmloptions.setErrorListener(errorList);

						XmlObject xmlObject = XmlObject.Factory.parse(Tools.getResourceContentStream(nRule.getXsdGeneratedName()),
								xmloptions.setLoadLineNumbers().setLoadMessageDigest());
						XmlObject[] schemas = new XmlObject[] { xmlObject };
						SchemaTypeLoader loader = XmlBeans.compileXsd(schemas, null,
								new XmlOptions().setErrorListener(null).setCompileDownloadUrls().setCompileNoPvrRule());
						XmlObject object = loader.parse(xmlMessage, null,
								new XmlOptions().setLoadLineNumbers(XmlOptions.LOAD_LINE_NUMBERS_END_ELEMENT));
						object.validate(new XmlOptions().setErrorListener(errorList));

						String validateErorAll = "";
						String validateEror = "";

						for (int i = 0; i < errorList.size(); i++) {
							XmlError error = (XmlError) errorList.get(i);
							validateEror = error.getMessage() + " Line:" + error.getLine();
							validateErorAll = validateErorAll + " " + i + "-->" + validateEror;
							MkkLogger.log(MkkLevel.WARN,
									not.getObjid() + " objid li XML VALIDATE EDILIYOR : SONUC " + i + "hata mesajı : " + validateEror);
						}

						if (errorList.size() > 0) {
							throw new KSPException(ErrorConstants.X010_errorCode, "Validate edilen XML hatalı. Hata : {0}",
									new String[] { validateErorAll });
						}

					}
					catch (Exception e) {

						MkkLogger.log(MkkLevel.WARN, null, e);
						if (((KSPException) e).getCode().equals(ErrorConstants.X010_errorCode))
							ExceptionHandler.throwException(e);
						else
							throw new KSPException(ErrorConstants.X001_errorCode, "");
					}
				}
				messageToBeWritten = xmlMessage;
			}
			else {
				messageToBeWritten = xmlMessage;

				if (nRule.getNotifChannel().equals(BSConstants.EMAIL) && StringUtils.equals(nRule.getHasAttachment(), "1")
						&& nTemplate.getAttachType() != null && nTemplate.getAttachTemplate() != null) {

					SP notifSP = new SP().convertXmlToSP(HibernateUtil.clobToString(not.getServiceParam()));

					String jasperCompileTempPath = ConfigurationFacade.getInstance().getProperty("jasperCompileTempPath", "c:/", "report");
					String tempFileName = notifListRefNo + "_" + nTemplate.getAttachFileName();
					String tempFilePath = jasperCompileTempPath + tempFileName;

					File file = new File(tempFilePath);
					fos = new FileOutputStream(file);
					byte[] fileContent = nTemplate.getAttachTemplate();
					fos.write(fileContent);
					fos.close();

					JasperSPConverter jasperSPConv = JasperSPConverterFactory.getInstance().getJasperSPConverter(tempFilePath);

					if (StringUtils.equals(nTemplate.getAttachType(), "pdf")) {
						NotificationAttachment notifAttachment = new NotificationAttachment();

						fileContent = jasperSPConv.exportToPdf(tempFilePath, new SP(), notifSP,
								notifSP.getSize("CORE_DATA") > 0 ? "CORE_DATA" : null);

						notifAttachment.setFilename(tempFileName + ".pdf");
						notifAttachment.setAttachment(HibernateUtil.byteToBlob(fileContent));
						notifAttachment.setNotificationOid(not.getObjid());
						notifAttachment.setNotifRuleOid(nRule.getObjid());
						session.save(notifAttachment);
						session.flush();
						HibernateUtil.evict(notifAttachment);
					}
					else if (StringUtils.equals(nTemplate.getAttachType(), "html")) {
						jasperSPConv.exportToHtmlFile(tempFilePath, tempFilePath + ".html", new SP(), notifSP,
								notifSP.getSize("CORE_DATA") > 0 ? "CORE_DATA" : null);

						FileOutputStream fW = null;
						fW = new FileOutputStream(tempFilePath + ".zip");
						zip = new ZipOutputStream(fW);
						FileUtil.addFolderToZip("", tempFilePath + ".html_files", zip);
						FileUtil.addFileToZipFile("", tempFilePath + ".html", zip, false);
						zip.close();
						fW.close();

						DataInputStream dis = null;
						try {
							file = new File(tempFilePath + ".zip");
							dis = new DataInputStream(new FileInputStream(file));
							fileContent = new byte[dis.available()];
							int i = 0;

							while (dis.available() != 0) {
								fileContent[i] = dis.readByte();
								i++;
							}
						}
						catch (IOException e) {
							ExceptionHandler.throwException(e);
						}
						finally {
							try {
								if (dis != null)
									dis.close();
								if (file != null) {
									FileUtil.deleteFile(file);
									file = new File(tempFilePath);
									FileUtil.deleteFile(file);
									file = new File(tempFilePath + ".html_files");
									FileUtil.deleteFile(file);
									file = new File(tempFilePath + ".html");
									FileUtil.deleteFile(file);
								}
							}
							catch (IOException e) {
								MkkLogger.log(MkkLevel.WARN, null, e);
							}
						}
						NotificationAttachment notifAttachment = new NotificationAttachment();
						notifAttachment.setFilename(tempFileName + ".zip");
						notifAttachment.setAttachment(HibernateUtil.byteToBlob(fileContent));
						notifAttachment.setNotificationOid(not.getObjid());
						notifAttachment.setNotifRuleOid(nRule.getObjid());
						session.save(notifAttachment);
						session.flush();
						HibernateUtil.evict(notifAttachment);
					}
					else if (StringUtils.equals(nTemplate.getAttachType(), "xls")) {
						jasperSPConv.exportToXlsFile(tempFilePath, tempFilePath + ".xls", new SP(), notifSP,
								notifSP.getSize("CORE_DATA") > 0 ? "CORE_DATA" : null);
						DataInputStream dis = null;
						try {
							file = new File(tempFilePath + ".xls");
							dis = new DataInputStream(new FileInputStream(file));
							fileContent = new byte[dis.available()];
							int i = 0;

							while (dis.available() != 0) {
								fileContent[i] = dis.readByte();
								i++;
							}
						}
						catch (IOException e) {
							ExceptionHandler.throwException(e);
						}
						finally {
							try {
								if (dis != null)
									dis.close();
								if (file != null)
									FileUtil.deleteFile(file);
							}
							catch (IOException e) {
								MkkLogger.log(MkkLevel.WARN, null, e);
							}
						}
						NotificationAttachment notifAttachment = new NotificationAttachment();
						notifAttachment.setFilename(tempFileName + ".xls");
						notifAttachment.setAttachment(HibernateUtil.byteToBlob(fileContent));
						notifAttachment.setNotificationOid(not.getObjid());
						notifAttachment.setNotifRuleOid(nRule.getObjid());
						session.save(notifAttachment);
						session.flush();
						HibernateUtil.evict(notifAttachment);
					}

					if (file != null)
						FileUtil.deleteFile(file);

					notifSP.clear();
				}
			}

			if ((mkkTime.getSecond() + Integer.parseInt(nRule.getNotifSendTime().substring(4, 6))) >= 60) {
				residualMinute = 1;
				sendStartTime = Tools.leftZeroPad(
						((mkkTime.getSecond() + Integer.parseInt(nRule.getNotifSendTime().substring(4, 6))) % 60), 2);
			}
			else
				sendStartTime = Tools.leftZeroPad(
						((mkkTime.getSecond() + Integer.parseInt(nRule.getNotifSendTime().substring(4, 6)))), 2);
			if ((mkkTime.getMinute() + Integer.parseInt(nRule.getNotifSendTime().substring(2, 4)))
					+ residualMinute >= 60) {
				residualHour = 1;
				sendStartTime = Tools.leftZeroPad(
						((mkkTime.getMinute() + Integer.parseInt(nRule.getNotifSendTime().substring(2, 4))) % 60), 2)
						+ sendStartTime;
			}
			else
				sendStartTime = Tools.leftZeroPad(
						((mkkTime.getMinute() + Integer.parseInt(nRule.getNotifSendTime().substring(2, 4)))), 2)
						+ sendStartTime;
			if ((mkkTime.getHour() + Integer.parseInt(nRule.getNotifSendTime().substring(0, 2)))
					+ residualHour > 24) {
				residualDay = 1;
				sendStartTime = Tools.leftZeroPad(
						((mkkTime.getHour() + Integer.parseInt(nRule.getNotifSendTime().substring(0, 2))) % 24), 2)
						+ sendStartTime;
			}
			else
				sendStartTime = Tools.leftZeroPad(
						((mkkTime.getHour() + Integer.parseInt(nRule.getNotifSendTime().substring(0, 2)))), 2)
						+ sendStartTime;

			sendStartDate = MKKDateTimeUtil.addDays(sendStartDate, residualDay);

			NotificationList notList = null;
			try {
				notList = new NotificationList();
				notList.setToMbrOid(toMbrIdOid);
				notList.setToUserCodeOid(toUserCodeOid);
				notList.setToNotifAdress(destination);
				notList.setNotifListRefNo(notifListRefNo);
				notList.setNotification(not);
				notList.setNotifRuleOid(nRule.getObjid());
				notList.setSendStartDate(sendStartDate.toString());
				notList.setSendEndDate(MKKDateTimeUtil.addDays(sendStartDate, nRule.getMaxTryDay().intValue()).toString());
				notList.setSendStartTime(sendStartTime);
				notList.setToNotifType(nRule.getNotifChannel());
				notList.setNotifStat(KSPConstants.NOTIF_UNSENT);
				notList.setNotifSubject(notifSubject.length() > 250 ? notifSubject.substring(0, 249) : notifSubject);
				notList.setNotifBody(HibernateUtil.stringToClob(messageToBeWritten));
				notList.setConfirmStat(BSConstants.NOTIF_LIST_IS_UNCONFIRMED);
				notList.setListSeqNo(seqNo);
				notList.setCategory(nTemplate.getCategory());
				if (addServiceParam != null)
					notList.setAdditionalServiceParam(HibernateUtil.stringToClob(addServiceParam.convertSPToXml()));

				session.save(notList);
				session.flush();
			}
			catch (Exception e) {
				HibernateUtil.evict(notList);
				ExceptionHandler.throwException(e);
			}

			notifListOid = notList.getObjid();

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			FileUtil.close(fos);
			FileUtil.close(zip);
		}

		return notifListOid;
	}


	@MksService(serviceName = MksServiceEnum.MKK_SEND_MESSAGE)
	public final static SP sendMessageByUlak(SP spin) throws KSPException {
		SP serviceOut;
		SP spOut = new SP();
		SP serviceSP = new SP();
		try {
			if (spin.getAsString("CHANNEL").equals(BSConstants.CHANNEL_SMS)) {
				if (spin.existsAndNotBlank("SYNC_SEND"))
					serviceSP.setServiceName(MksServiceEnum.NOTIFICATION_ULAK_SEND_SYNC_SMS);
				else
					serviceSP.setServiceName(MksServiceEnum.NOTIFICATION_ULAK_SEND_ASYNC_SMS);

				serviceSP.put("PHONE_NUMBER", spin.getAsString("TO_ADDRESS"));
				serviceSP.put("MESSAGE_CONTENT", spin.getAsString("MESSAGE"));
				serviceSP.put("CATEGORY_CODE", spin.getAsString("SUBJECT"));
				serviceSP.put("PERIOD", spin.existsKey("PERIOD") ? spin.getAsString("PERIOD") : InvNotificationPeriod.INSTANT.name());
				serviceSP.put("INST_CODE_DESC", spin.existsKey("INST_CODE_DESC") ? spin.getAsString("INST_CODE_DESC") : "");
				serviceSP.put("TEMPLATE_CODE", spin.getAsStringNotFound("TEMPLATE_CODE"));
				if (spin.getSize("SERVICE_PARAM_LIST") > 0) {
					for (int i = 0; i < spin.getSize("SERVICE_PARAM_LIST"); i++) {
						serviceSP.put("SERVICE_PARAM_LIST", i, "PARAM_KEY", spin.getAsString("SERVICE_PARAM_LIST", i, "PARAM_KEY"));
						serviceSP.put("SERVICE_PARAM_LIST", i, "PARAM_VALUE", spin.getAsString("SERVICE_PARAM_LIST", i, "PARAM_VALUE"));
					}
				}

				MkkLogger.log(MkkLevel.INFO, "[ " + spin.getAsString("TO_ADDRESS") + " ]" + "[ " + spin.getAsString("SUBJECT") + " ] sent with ULAK");
			}
			else { // EMAIL
				serviceSP.setServiceName(MksServiceEnum.NOTIFICATION_ULAK_SEND_ASYNC_EMAIL);
				serviceSP.put("MESSAGE_CONTENT", spin.getAsString("MESSAGE"));
				serviceSP.put("CATEGORY_CODE", spin.getAsString("SUBJECT"));
				serviceSP.put("PERIOD", spin.existsKey("PERIOD") ? spin.getAsString("PERIOD") : InvNotificationPeriod.INSTANT.name());
				serviceSP.put("INST_CODE_DESC", spin.existsKey("INST_CODE_DESC") ? spin.getAsString("INST_CODE_DESC") : "");
				serviceSP.put("SUBJECT", spin.getAsStringNotFound("EMAIL_SUBJECT"));

				String[] receipentList = spin.getAsString("TO_ADDRESS").split("\\|");

				for (int i = 0; i < receipentList.length; i++)
					serviceSP.put("RECEIPENT_LIST", i, "RECEIPENT_ADDRESS", receipentList[i]);

				if (spin.existsKey("INV_PROC_NOTIF_OID")) {
					try {
						List<InvNotificationAttachment> attachmentList = getAttachmentList(spin.getAsString("INV_PROC_NOTIF_OID"));

						byte[] attachContent;
						InvNotificationAttachment invNotifAttachment;
						for (int i = 0; i < attachmentList.size(); i++) {
							invNotifAttachment = (InvNotificationAttachment) attachmentList.get(i);
							attachContent = (byte[]) HibernateUtil.blobToObject(invNotifAttachment.getAttachment());

							serviceSP.put("ATTACH_LIST", i, "FILE_NAME", invNotifAttachment.getFilename());
							serviceSP.put("ATTACH_LIST", i, "CONTENT", Base64Util.getBase64Encoder(attachContent));
						}
					}
					catch (Exception e) {
						ExceptionHandler.throwException(e);
					}
				}
			}

			serviceOut = ServiceExecuter.execute(serviceSP);

			MkkLogger.log(MkkLevel.INFO,
					"[ " + spin.getAsString("TO_ADDRESS") + " ] " + "[ " + spin.getAsString("SUBJECT") + " ] sent with ULAK. ReferenceNo = " + serviceOut.getAsStringNotFound("REFERENCE_NO"));

			spOut.put("OUTGOING_OID", serviceOut.getAsStringNotFound("REFERENCE_NO"));
			spOut.put("SEND_WT_ULAK", true);
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "[ " + spin.getAsString("TO_ADDRESS") + " ]" + "[ " + spin.getAsString("SUBJECT") + " ] exception occured (ULAK) !!", e);
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

	/**
	 * 
	 * ACCESS_CONTROL_GET_DEFINED_MSG_TYPE servisini çağırır.
	 * 
	 * @param msgTypeCode
	 * @return
	 * @throws KSPException
	 */
	public static String getDefinedMsgTypeOid(String msgTypeCode) throws KSPException {
		SP spIn = new SP();
		spIn.put("MSG_TYPE", msgTypeCode);
		spIn.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_MSG_TYPE);
		SP spOut = ServiceExecuter.execute(spIn);
		if (spOut.existsKey("MSG_TYPE_OID"))
			return spOut.getAsString("MSG_TYPE_OID");
		return null;
	}

	/**
	 * 
	 * ACCESS_CONTROL_GET_DEFINED_MSG_TYPE servisini çağırır.
	 * 
	 * @param msgTypeOid
	 * @return
	 * @throws KSPException
	 */
	public static String getDefinedMsgTypeCode(String msgTypeOid) throws KSPException {
		SP spIn = new SP();
		spIn.put("MSG_TYPE_OID", msgTypeOid);
		spIn.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_MSG_TYPE);
		SP spOut = ServiceExecuter.execute(spIn);
		if (spOut.existsKey("MSG_TYPE"))
			return spOut.getAsString("MSG_TYPE");
		return null;
	}

	/**
	 * 
	 * MKK_INST_FIND_INST_CODE servisini çağırır.
	 * 
	 * @param instCodeOid
	 * @return
	 * @throws KSPException
	 */
	public static String findInstructionCode(String instCodeOid) throws KSPException {
		SP instSp = new SP();
		instSp.setServiceName(MksServiceEnum.MKK_INST_FIND_INST_CODE);
		instSp.put("MKK_INST_CODE_OID", instCodeOid);
		instSp = ServiceExecuter.execute(instSp);
		if (instSp.existsKey("INST_CODE"))
			return instSp.getAsString("INST_CODE");
		return null;
	}

	/**
	 * 
	 * MKK_INST_FIND_INST_CODE servisini çağırır.
	 * 
	 * @param instCode
	 * @return
	 * @throws KSPException
	 */
	public static String findInstructionCodeOid(String instCode) throws KSPException {
		SP instSp = new SP();
		instSp.setServiceName(MksServiceEnum.MKK_INST_FIND_INST_CODE);
		instSp.put("MKK_INST_CODE", instCode);
		instSp = ServiceExecuter.execute(instSp);
		if (instSp.existsKey("MKK_INST_CODE_OID"))
			return instSp.getAsString("MKK_INST_CODE_OID");
		return null;
	}

	/**
	 * 
	 * ACCESS_CONTROL_GET_MESSAGE servisini çağırır.
	 * 
	 * @param msgOid
	 * @return Mesaj bilgilerini döndürür.
	 * @throws KSPException
	 */
	public static SP getMsgInfoByOid(String msgOid) throws KSPException {
		SP spIn = new SP();
		spIn.put("MESSAGE_OID", msgOid);
		spIn.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_MESSAGE);
		return ServiceExecuter.execute(spIn);
	}

	public static SP getMsgInfoByOidWithXml(String msgOid) throws KSPException {
		SP spIn = new SP();
		spIn.put("WITH_MESSAGE_XML", "");
		spIn.put("MESSAGE_OID", msgOid);
		spIn.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_MESSAGE);
		return ServiceExecuter.execute(spIn);
	}

	/**
	 * 
	 * ACCESS_CONTROL_GET_DEFINED_MSG_FUNC sercisini çağırır.
	 * 
	 * @param msgFuncCode
	 * @return
	 * @throws KSPException
	 */
	public static String getDefinedMsgFuncOid(String msgTypeCode, String msgFuncCode) throws KSPException {
		SP spIn = new SP();
		spIn.put("MSG_FUNC_CODE", msgFuncCode);
		if (msgTypeCode != null && !msgTypeCode.equals(""))
			spIn.put("MSG_TYPE_CODE", msgTypeCode);
		spIn.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_MSG_FUNC);
		SP spOut = ServiceExecuter.execute(spIn);
		if (spOut.existsKey("MSG_FUNC_OID"))
			return spOut.getAsString("MSG_FUNC_OID");
		return null;
	}

	/**
	 * 
	 * ACCESS_CONTROL_GET_DEFINED_MSG_FUNC servisini çağırır.
	 * 
	 * @param msgFuncOid
	 * @return Mesaj işlevi bilgilerini döndürür.
	 * @throws KSPException
	 */
	public static SP getDefinedMsgFunc(String msgFuncOid) throws KSPException {
		SP spIn = new SP();
		spIn.put("MSG_FUNC_OID", msgFuncOid);
		spIn.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_MSG_FUNC);
		return ServiceExecuter.execute(spIn);
	}

	/**
	 * 
	 * ACCESS_CONTROL_GET_MESSAGE servisini çağırır.
	 * 
	 * @param msgId
	 * @return
	 * @throws KSPException
	 */
	public static String getMsgOidFromId(String msgId) throws KSPException {
		SP spIn = new SP();
		spIn.put("MESSAGE_ID", msgId);
		spIn.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_MESSAGE);
		SP spOut = ServiceExecuter.execute(spIn);
		if (spOut.existsKey("MESSAGE_OID"))
			return spOut.getAsString("MESSAGE_OID");
		return null;
	}

	/**
	 * ACCESS_CONTROL_PROCESS_MESSAGE servisini çağırır. Çağrılan servis, MKK Sistemine giren mesajları birtakım kontroller yaparak işler ve MESSAGES tablosuna kaydeder.
	 * 
	 * @param inBag
	 * @param msgPurpose
	 * @param executeInNewTx
	 * @return
	 * @throws CSException
	 * @throws KSPException
	 */
	public static SP accessControlProcessMessage(Object CSBagOrSPObject) throws CSException, KSPException {
		SP spIn = new SP();
		SP spMsg = null;
		try {
			if (CSBagOrSPObject instanceof SP) {
				spIn.putAll((SP) CSBagOrSPObject);
			}
			else if (CSBagOrSPObject instanceof CSBag) {
				SPUtil.copyCSBagIntoSP((CSBag) CSBagOrSPObject, spIn);
			}
			else {
				throw new IllegalArgumentException("Parametre is not valid!");
			}
			spMsg = new SP();
			spMsg.setServiceName(MksServiceEnum.ACCESS_CONTROL_PROCESS_MESSAGE);
			spMsg.put("RECEIVER", KSPConstants.MKK_CODE);
			spMsg.put("SENDER", spIn.getAsString("SENDER"));
			spMsg.put("SENDER_MEMBER", spIn.getAsString("SENDER_MEMBER"));

			// check the SmartCard ....
			if (spIn.existsKey("CORE_RC")) {
				// SmartCard present
				spMsg.put("XML", spIn.get("CORE_RC").toString());
				spMsg.put("SIGN", spIn.get("CORE_SIGN").toString());
			}
			else {
				// No Smartcard
				spMsg.put("XML", "No SmartCard is present");
				spMsg.put("SIGN", "");
			}

			if (spIn.existsKey("MSG_CHANNEL"))
				spMsg.put("MSG_CHANNEL", spIn.getAsString("MSG_CHANNEL"));

			spMsg.put("PREPARATION_DATE", new MKKDateTime(true).toDateString());
			spMsg.put("RECEIVED_DATE", new MKKDateTime(true).toDateString());
			spMsg.put("SENDER_REFERENCE", "");
			spMsg.put("PURPOSE", spIn.getAsString("PURPOSE"));
			spMsg.put("VERSION", KSPConstants.VERSION);
			spMsg.put("TYPE", spIn.getAsString("TYPE"));

			SP spOut = ServiceExecuter.executeInNewTx(spMsg);

			spMsg.putAll(spOut);
			if (spIn.existsKey("REMOVE_XML_SIGN")) {
				spMsg.remove("XML");
				spMsg.remove("SIGN");
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spMsg;
	}


	/**
	 * 
	 * MKK_INST_FIND_UNIQUE_INST_NOTIF_BY_OID servisini çağırır. Talimat bilgilerine bu metotla ulaşılır.
	 * 
	 * @param transOid
	 * @return
	 * @throws KSPException
	 */
	public static SP findUniqueInstNotifByOid(String transOid) throws KSPException {
		SP spIn = new SP();
		spIn.put("MKK_INST_TRANS_OID", transOid);
		spIn.setServiceName(MksServiceEnum.MKK_INST_FIND_UNIQUE_INST_NOTIF_BY_OID);
		return ServiceExecuter.execute(spIn);
	}

	/**
	 * 
	 * Eğer gönderilen parametre 'ALL'(tüm üyeler) değilse üye kodunu döndürür.
	 * 
	 * @param mbrOid
	 * @return
	 * @throws KSPException
	 */
	public static String getMemberIdFromOid(String mbrOid) throws KSPException {
		if (isSpecialMbrId(mbrOid))
			return mbrOid;

		SP spOut = getMember(mbrOid, "");
		return spOut.getAsString("MBR_ID");
	}

	/**
	 * 
	 * Üye kodunun OBJID'sini döndürür.
	 * 
	 * @param mbrId
	 * @return
	 * @throws KSPException
	 */
	private static final String getMemberOidFromIdFromCache(String mbrId) throws KSPException {
		SP spOut = getMemberFromCache("", mbrId);
		return spOut.getAsString("MBR_OID");
	}

	/**
	 * 
	 * Eğer gönderilen parametre 'ALL'(tüm üyeler) değilse üye kodunu döndürür.
	 * 
	 * @param mbrOid
	 * @return
	 * @throws KSPException
	 */
	public static String getMemberIdFromOidFromCache(String mbrOid) throws KSPException {
		if (isSpecialMbrId(mbrOid))
			return mbrOid;

		SP spOut = getMemberFromCache(mbrOid, "");
		return spOut.getAsString("MBR_ID");
	}

	/**
	 * 
	 * Üye kodunun OBJID'sini döndürür.
	 * 
	 * @param mbrId
	 * @return
	 * @throws KSPException
	 */
	public static String getMemberOidFromId(String mbrId) throws KSPException {
		SP spOut = getMember("", mbrId);
		return spOut.getAsString("MBR_OID");
	}

	/**
	 * 
	 * ACCOUNT_GET_INVESTOR_BY_REGNO
	 * 
	 * @param invRegNo
	 * @return
	 * @throws KSPException
	 */
	public static String getInvestorByRegNo(String invRegNo) throws KSPException {
		SP spIn = new SP();

		spIn.put("INV_STAT", KSPConstants.HEPSI);
		spIn.put("CRI_REG_NO", invRegNo);
		spIn.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_REGNO);

		SP spOut = ServiceExecuter.execute(spIn);
		if (spOut.existsKey("INV_OID"))
			return spOut.getAsString("INV_OID");
		return null;
	}

	/**
	 * 
	 * ACCOUNT_GET_MEMBER servisini çağırır.
	 * 
	 * @param mbrOid
	 * @param mbrId
	 * @return
	 * @throws KSPException
	 */
	public static SP getMember(String mbrOid, String mbrId) throws KSPException {
		SP spOut = null;
		try {
			SP spIn = new SP();
			spIn.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			spIn.put("OID", mbrOid);
			spIn.put("MEMBER_ID", mbrId);
			spOut = ServiceExecuter.execute(spIn);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spOut;
	}

	public static SP getMemberFromCache(String mbrOid, String mbrId) {

		SP spOut = null;
		// NotifMember notifMember = null;
		Member notifMember = null;

		if (!mbrOid.equals("")) {
			notifMember = CacheHelper.getCacheByOid(mbrOid, Member.class);

		}
		else if (!mbrId.equals("")) {
			notifMember = new MemberModel().findByMbrId(mbrId);
		}

		if (notifMember != null) {
			spOut = new SP();
			spOut.put("MBR_OID", notifMember.getObjid());// ÜYE OID
			spOut.put("MBR_ID", notifMember.getMbrId());// ÜYE ID
			spOut.put("MBR_OP_STAT", notifMember.getMbrOpStat());// ÜYE
																	// İŞLEM
																	// DURUMU
			spOut.put("MBR_TITLE", notifMember.getTitle());// ÜYE TITLE
			spOut.put("MBR_TYPE_CODE", notifMember.getMemberType() != null ? notifMember.getMemberType().getMbrTypeCode() : "");// ÜYE
																																// TİPİ
			spOut.put("MBR_CLASS_CODE", notifMember.getMemberClass() != null ? notifMember.getMemberClass().getMbrClassCode() : "");// ÜYE
																																	// SINIFI
			spOut.put("MBR_TYPE_DESC", notifMember.getMemberType() != null ? notifMember.getMemberType().getMbrTypeDesc() : "");// ÜYE
																																// TİPİ
																																// AÇIKLAMASI
			spOut.put("MBR_STATUS_CODE", notifMember.getMemberStatus() != null ? notifMember.getMemberStatus().getMbrStatusCode() : "");// ÜYE
																																		// STATÜ
																																		// KODU
			spOut.put("MBR_STATUS_DESC", notifMember.getMemberStatus() != null ? notifMember.getMemberStatus().getMbrStatusDesc() : "");// ÜYE
																																		// STATÜ
																																		// AÇIKLAMASI
			spOut.put("HAS_OI_ASYNC_SERVICE", notifMember.isOiAsyncService());
		}

		return spOut;
	}

	/**
	 * 
	 * ACCOUNT_GET_INV_WEB_ADDRESS servisini çağırır.
	 * 
	 * @param invOid
	 * @return
	 * @throws KSPException
	 */
	public static SP getAddressOfInvestor(String invOid) throws KSPException {
		return getAddressOfInvestor(invOid, KSPConstants.ADRES_WEB);
	}

	/**
	 * 
	 * ACCOUNT_GET_INV_WEB_ADDRESS servisini çağırır.
	 * 
	 * @param invOid
	 * @return
	 * @throws KSPException
	 */
	public static SP getAddressOfInvestor(String invOid, String addressType) throws KSPException {
		SP spIn = new SP();
		spIn.put("INV_OID", invOid);
		spIn.put("ADDRESS_TYPE", addressType);
		spIn.setServiceName(MksServiceEnum.ACCOUNT_GET_INV_ADDRESS);
		return ServiceExecuter.execute(spIn);
	}

	/**
	 * 
	 * ACCESS_CONTROL_GET_DEFINED_USER servisini çağırır.
	 * 
	 * @param userOid
	 * @return
	 * @throws KSPException
	 */
	private static final SP getAddressForUser(String userOid) throws KSPException {
		SP spIn = new SP();
		spIn.put("USER_OID", userOid);
		spIn.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
		return ServiceExecuter.execute(spIn);
	}

	/**
	 * 
	 * ACCESS_CONTROL_GET_DEFINED_USER servisini çağırır.
	 * 
	 * @param userCode
	 * @return Kullanıcının OBJID'sini döndürür.
	 * @throws KSPException
	 */
	public static String getDefinedUser(String userCode) throws KSPException {
		SP spIn = new SP();
		spIn.put("USER_CODE", userCode);
		spIn.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
		SP spOut = ServiceExecuter.execute(spIn);
		if (spOut.existsKey("USER_OID"))
			return spOut.getAsString("USER_OID");
		return null;
	}

	public static String getDefinedInvestor(String registryNo) throws KSPException {
		SP spIn = new SP();
		spIn.put("CRI_REG_NO", registryNo);
		spIn.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_REGNO);
		SP spOut = ServiceExecuter.execute(spIn);
		if (spOut.existsKey("INV_OID"))
			return spOut.getAsString("INV_OID");
		return null;
	}

	/**
	 * 
	 * ACCESS_CONTROL_GET_DEFINED_USER servisini çağırır.
	 * 
	 * @param userOid
	 * @return Kullanıcı kodunu döndürür.
	 * @throws KSPException
	 */
	public static String getDefinedUserCode(String userOid) throws KSPException {
		SP spIn = new SP();
		spIn.put("USER_OID", userOid);
		spIn.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
		SP spOut = ServiceExecuter.execute(spIn);
		if (spOut.existsKey("USERCODE"))
			return spOut.getAsString("USERCODE");
		return null;
	}

	/**
	 * 
	 * Özel üye kodu kontrolü yapar.
	 * 
	 * @param mbrId
	 * @return
	 */
	public static boolean isSpecialMbrId(String mbrId) {
		if (mbrId.equals("ALL") || mbrId.equals("GOND") || mbrId.equals("ALAN") ||
				mbrId.equals("IGON") || mbrId.equals("IALN") || mbrId.equals("SICL") || mbrId.equals("SAKL"))
			return true;
		else
			return false;
	}

	/**
	 * 
	 * Sequence ismine göre yeni ID üretir.
	 * 
	 * @param sequenceName
	 * @return
	 * @throws Exception
	 */
	public static BigDecimal getNewID(String sequenceName) throws KSPException {
		String newID = "";
		try {
			// Take new ID
			newID = HibernateUtil.sequenceGenerator(sequenceName);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return new BigDecimal(newID);
	}

	/**
	 * 
	 * ACCOUNT_GET_INVESTOR_BY_ACC_OID servisini çağırır.
	 * 
	 * @param mbrId
	 * @param accNo
	 * @return
	 * @throws KSPException
	 */
	public static ArrayList<String> getInvestorsByMbrAccOid(String accOid) throws KSPException {
		SP tmpSP = new SP();
		tmpSP.put("ACC_OID", accOid);
		tmpSP.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_ACC_OID);

		SP spInvList = ServiceExecuter.execute(tmpSP);
		ArrayList invList = new ArrayList();

		for (int i = 0; i < spInvList.getSize("LIST"); i++) {
			invList.add(i, spInvList.get("LIST", i, "INV_OID").toString());
		}

		return invList;

	}

	public static SP getColleteralAccounts(String msgIdOid, String msgSeqNo) throws KSPException {
		SP tmpSP = new SP();
		tmpSP.put("MSG_ID_OID", msgIdOid);
		tmpSP.put("MSG_SEQ_NO", msgSeqNo);
		tmpSP.setServiceName(MksServiceEnum.MKK_RT_GET_PLTRANS_RELATED_PL_LIST);
		return ServiceExecuter.execute(tmpSP);
	}

	/**
	 * <b>Servis adi: </b>BS_UPDATE_NOTIF_OPERATION_STAT <br>
	 * <b>Amac: </b>Notif_Operations tablosundaki kayıtların bildirim durumlarını günceller. <br>
	 * <b>Spec: </b>BS --- <br>
	 * <b>Input: </b>SP(NOTIF_OP_OID,NOTIF_STAT, NOTIF_REASON,PACKAGE_ID) <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>outSP</li>
	 * </ul>
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.BS_UPDATE_NOTIF_OPERATION_STAT)
	public SP updateNotifOperationStat(SP spIn) throws KSPException {
		Session session = null;
		SP outSP = new SP();
		NotifOperation nop = null;
		try {
			session = HibernateUtil.getSession();

			String notifOpOid = spIn.getAsString("NOTIF_OP_OID");
			String notifStat = spIn.existsKey("NOTIF_STAT") ? spIn.get("NOTIF_STAT").toString() : null;
			String notifReason = spIn.existsKey("NOTIF_REASON") ? spIn.get("NOTIF_REASON").toString() : null;
			String packageId = spIn.existsKey("PACKAGE_ID") ? spIn.get("PACKAGE_ID").toString() : null;
			String notifErrorDesc = spIn.existsKey("NOTIF_ERROR_DESC") ? spIn.get("NOTIF_ERROR_DESC").toString() : null;
			boolean isClearPackage = spIn.existsKey("CLEAR_PACKAGE") ? true : false;

			Query<?> query = session.createQuery("select nop from NotifOperation nop where nop.objid = :objid ");
			query.setParameter("objid", notifOpOid);
			nop = (NotifOperation) query.list().get(0);

			if (notifStat != null)
				nop.setNotifStat(notifStat);

			if (notifReason != null) {
				if (notifReason.length() > 4000)
					notifReason = notifReason.substring(0, 3999);
				nop.setNotifReason(notifReason);
			}

			if (packageId != null)
				nop.setPackageId(packageId);

			if (isClearPackage)
				nop.setPackageId(null);

			if (notifErrorDesc != null)
				nop.setNotifErrorDesc(notifErrorDesc);

			session.update(nop);
			session.flush();
			session.refresh(nop);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return outSP;
	}

	/**
	 * <b>Servis adi: </b>BS_UPDATE_NOTIFLIST_STAT <br>
	 * <b>Amac: </b>NotifList tablosundaki kayıtların bildirim durumlarını günceller. <br>
	 * <b>Spec: </b>BS --- <br>
	 * <b>Input: </b> SP(NOTIF_OID,NOTIF_STAT,NOTIF_MAIL_STAT,MSG_ID_OID,MSG_SEQ_NO, SENDER_REFERENCE, NOTIF_ERROR_DESC,NOTIF_MAIL_ERROR_DESC,RULE_MESSAGE) <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>outSP</li>
	 * </ul>
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.BS_UPDATE_NOTIFLIST_STAT)
	public SP updateNotifListStat(SP spIn) throws KSPException {
		Session session = null;
		SP outSP = new SP();
		NotificationList notList = null;
		try {
			String notifListOid = spIn.getAsString("NOTIF_LIST_OID");
			String notifStat = spIn.existsKey("NOTIF_STAT") ? spIn.get("NOTIF_STAT").toString() : null;
			String notifReason = spIn.existsKey("NOTIF_REASON") ? spIn.get("NOTIF_REASON").toString() : null;

			session = HibernateUtil.getSession();
			notList = session.get(NotificationList.class, notifListOid);

			if (notifStat != null)
				notList.setNotifStat(notifStat);

			if (notifReason != null)
				notList.setNotifListReason(notifReason.length() > 4000 ? notifReason.substring(0, 3999) : notifReason);

			session.update(notList);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}

		return outSP;
	}

	@MksService(serviceName = MksServiceEnum.UPDATE_INV_NOTIFICATION_LIST_STAT)
	public SP updateInvNotificationListStat(SP spIn) throws KSPException {

		Session session = null;
		SP outSP = new SP();
		try {
			session = HibernateUtil.getSession();

			String notifListOid = null;
			List<String> notifListOidList = null;

			if (spIn.existsKey("INV_NOTIFICATION_LIST_OID_LIST")) {
				notifListOidList = Arrays.asList(StringUtils.split(spIn.getAsString("INV_NOTIFICATION_LIST_OID_LIST"), ","));
			}
			else {
				notifListOid = spIn.getAsString("INV_NOTIFICATION_LIST_OID");

			}

			String notifStat = spIn.existsKey("NOTIF_STAT") ? spIn.get("NOTIF_STAT").toString() : null;
			String errorCode = spIn.getAsStringNotFound("ERROR_CODE");

			String sql = "update InvNotificationList nl set ";

			if (notifStat != null) {
				sql += " nl.notifStat = :notifStat , ";
			}

			if (StringUtils.isNotBlank(errorCode)) {
				sql += " nl.errorCode = :errorCode ";
			}

			sql += " where 1=1 ";

			if (notifListOidList != null)
				sql += " and nl.objid in (:notifListOidList) ";
			else {
				sql += " and nl.objid = :objid ";
			}
			Query<?> query = session.createQuery(sql);

			if (notifStat != null) {
				query.setParameter("notifStat", notifStat);
			}

			if (StringUtils.isNotBlank(errorCode))
				query.setParameter("errorCode", errorCode);

			if (notifListOidList != null) {
				query.setParameterList("notifListOidList", notifListOidList);
			}
			else {
				query.setParameter("objid", notifListOid);
			}

			query.executeUpdate();

			session.flush();

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return outSP;
	}

	/**
	 * <b>Servis adi: </b>BS_UPDATE_NOTIF_BY_PACKAGE_ID <br>
	 * <b>Amac: </b>Verilen package_id bazında bildirim kayıtlarının durumunu günceller. <br>
	 * <b>Spec: </b>BS --- <br>
	 * <b>Input: </b> SP(NOTIF_STAT,NOTIF_MAIL_STAT,PACKAGE_ID,PACKAGE_MAIL_ID,USE_INVNOTIF, USE_NOTIFLIST) <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>outSP</li>
	 * </ul>
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.BS_UPDATE_NOTIF_BY_PACKAGE_ID)
	public SP updateNotifByPackageId(SP spIn) throws KSPException {
		Session session = null;
		SP outSP = new SP();

		String packageId = spIn.existsKey("PACKAGE_ID") ? spIn.get("PACKAGE_ID").toString() : null;
		if (packageId == null)
			return outSP;

		String notifErrorDesc = spIn.existsKey("NOTIF_ERROR_DESC") ? spIn.get("NOTIF_ERROR_DESC").toString() : null;
		String notifStat = spIn.existsKey("NOTIF_STAT") ? spIn.get("NOTIF_STAT").toString() : null;

		try {
			if (notifErrorDesc != null)
				notifErrorDesc = notifErrorDesc.length() > 4000 ? notifErrorDesc.substring(0, 3999) : notifErrorDesc;

			session = HibernateUtil.getSession();

			if (spIn.existsKey("USE_NOTIFLIST") && spIn.getAsString("USE_NOTIFLIST").equals("1")) {
				String reason = null;
				String reasonSql = "";
				if (StringUtils.equals(notifStat, BSConstants.NOTIF_EXCEPTION)){
					reason = notifErrorDesc;
					reasonSql = " n.notifListReason=:reason ";
				}
				Query<NotificationList> query = session.createQuery("update NotificationList n set n.notifStat=:stat "+ reasonSql +" where n.packageId =:packageId");
				if(reason!=null)
					query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_REASON, notifErrorDesc);
				query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_STAT, BSConstants.NOTIF_EXCEPTION);
				query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_PACKAGE_ID, packageId);

				query.executeUpdate();
			}

			else if (spIn.existsKey("USE_INO") && spIn.getAsString("USE_INO").equals("1")) {
				String reason = null;
				String reasonSql = "";
				if (StringUtils.equals(notifStat,BSConstants.NOTIF_EXCEPTION)){
					reason = notifErrorDesc;
					reasonSql = " and i.invNotifErrorDesc=:reason ";
				}
				Query<InvNotifOperation> query = session.createQuery("update InvNotifOperation i.invNotifStat=:stat "+reasonSql+" where i.packageId = :packageId");
				if(reason!=null)
					query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_REASON, notifErrorDesc);
				query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_STAT, BSConstants.NOTIF_EXCEPTION);
				query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_PACKAGE_ID, packageId);
				
				query.executeUpdate();

			}
			else if (spIn.existsKey("USE_IN") && spIn.getAsString("USE_IN").equals("1")) {
				String reason = null;
				String reasonSql = "";
				if (notifStat.equals(BSConstants.NOTIF_EXCEPTION)){
					reason = notifErrorDesc;
					reasonSql = " and in.errorCode=:errorCode and in.errorDesc=:errorDesc ";
				}
				Query<InvNotification> query = null;
				if (spIn.existsAndNotEmpty("IN_OID")) {
					query = session.createQuery("update InvNotification in set in.operation=:stat "+reasonSql+" where in.objid = :objid");
					query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_OBJID, spIn.getAsString("IN_OID"));
				}
				else {
					query = session.createQuery("update InvNotification in set in.operation=:stat "+reasonSql+" where in.packageId = :packageId");
					query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_PACKAGE_ID, packageId);
				}
				
				if(reason!=null) {
					query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_ERROR_CODE, spIn.getAsStringNotFound("INV_NOTIF_ERROR_CODE"));
					query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_ERROR_DESC, notifErrorDesc);

				}
				query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_STAT, BSConstants.NOTIF_EXCEPTION);
				
				query.executeUpdate();

			}
			else {
				String reason = null;
				String reasonSql = "";
				if (StringUtils.equals(notifStat,BSConstants.NOTIF_EXCEPTION)){
					reason = notifErrorDesc;
					reasonSql = " and n.notifErrorDesc=:reason ";
				}
				Query<NotifOperation> query = session.createQuery("update NotifOperation n set n.notifStat=:stat "+reasonSql+" where n.packageId = :packageId");

				if(reason!=null)
					query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_REASON, notifErrorDesc);
				query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_STAT, BSConstants.NOTIF_EXCEPTION);
				query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_PACKAGE_ID, packageId);
				
				query.executeUpdate();

			}

			session.flush();

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return outSP;
	}

	/**
	 * 
	 * NOTIF_OPERATIONS tablosunun durumunu günceller.
	 * 
	 * @param notifOpOid
	 * @param notifStat
	 * @throws KSPException
	 */
	public static void updateNotifStat(String notifOpOid, String notifStat, String notifErrorDesc, String notifReason, boolean newTx) throws KSPException {

		try {
			SP sp = new SP();
			sp.setServiceName(MksServiceEnum.BS_UPDATE_NOTIF_OPERATION_STAT);
			sp.put("NOTIF_OP_OID", notifOpOid);
			if (notifStat != null)
				sp.put("NOTIF_STAT", notifStat);

			if (notifErrorDesc != null)
				sp.put("NOTIF_ERROR_DESC", notifErrorDesc);

			if (notifReason != null)
				sp.put("NOTIF_REASON", notifReason);

			if (newTx)
				ServiceExecuter.executeInNewTx(sp);
			else
				ServiceExecuter.execute(sp);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	/**
	 * 
	 * NOTIF_OPERATIONS tablosunun durumunu günceller.
	 * 
	 * @param notifOpOid
	 * @param notifStat
	 * @throws KSPException
	 */
	public static void updateNotifStatWithClearPackageInNewTx(String notifOpOid, String notifStat, String notifErrorDesc) throws KSPException {

		try {
			SP sp = new SP();
			sp.setServiceName(MksServiceEnum.BS_UPDATE_NOTIF_OPERATION_STAT);
			sp.put("NOTIF_OP_OID", notifOpOid);
			sp.put("CLEAR_PACKAGE", "CLEAR_PACKAGE");
			if (notifStat != null)
				sp.put("NOTIF_STAT", notifStat);

			if (notifErrorDesc != null)
				sp.put("NOTIF_ERROR_DESC", notifErrorDesc);

			ServiceExecuter.executeInNewTx(sp);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	/**
	 * 
	 * ACCOUNT_VALIDATE_MEMBER servisini çağırır.
	 * 
	 * @param userType
	 * @param memberID
	 * @param msgType
	 * @param msgFunction
	 * @param MicCode
	 * @param SendReceive
	 * @return
	 * @throws KSPException
	 */
	public static String validateMember(String userType, String memberID, String msgType, String msgFunction, String MicCode, String SendReceive)
			throws KSPException {
		SP tmpSP = new SP();
		String mbrId = "";
		try {
			// Üye Geçerlilik kontrolleri
			tmpSP.put("MEMBER_ID", memberID);
			tmpSP.put("USER_TYPE", userType);
			tmpSP.put("MSG_TYPE", msgType);
			tmpSP.put("MSG_FUNCTION", msgFunction);
			tmpSP.put("SEND_OR_RECEIVE", SendReceive);
			tmpSP.put("MIC_CODE", MicCode);
			tmpSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);

			mbrId = ServiceExecuter.execute(tmpSP).getAsString("MBR_OID");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return mbrId;
	}

	public static String getByReference(String senderMember, String senderRef) throws KSPException {
		SP spIn = new SP();
		spIn.put("SENDER_MBR_ID", senderMember);
		spIn.put("REFERENCE", senderRef);
		spIn.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_MSG_OID_BY_REF);
		SP spOut = ServiceExecuter.execute(spIn);
		if (spOut.existsKey("MESSAGE_ID_OID"))
			return spOut.getAsString("MESSAGE_ID_OID");
		return null;
	}

	public boolean hasInstCodeSecClassEntry(String instCodeOid, String secClassOid) throws KSPException {
		Session session;
		try {
			session = HibernateUtil.getSession();

			Query<?> query = session.createQuery("select icsc from InstCodeSecClass icsc where icsc.instCodeOid = :instCodeOid and icsc.secClass.objid = :secClassOid ");
			query.setParameter("instCodeOid", instCodeOid);
			query.setParameter("secClassOid", secClassOid);
			return query.list().size() > 0;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return false;
	}

	public static InvNotifRule getInvNotifRule(String instCodeOid) throws KSPException {
		return new InvNotifRuleModel().findByInstCodeOid(instCodeOid);
	}

	public static void createInvNotificationList(InvNotifOperation invNotifOperation, String regNoOid, String destination,
			String message, InvNotificationChoice choice) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			InvNotificationList inl = new InvNotificationList();
			inl.setInvNotificationOid(invNotifOperation.getInvNotificationOid());
			inl.setInvNotifOperation(invNotifOperation);
			inl.setNotifChannel(invNotifOperation.getChannel());
			inl.setRegistryNoOid(regNoOid);
			inl.setToNotifAdress(destination);
			inl.setSendStartDate(new MKKDateTime(true).toDateString());
			inl.setSendStartTime(new MKKDateTime(false).toTimeString());
			inl.setNotifStat(KSPConstants.NOTIF_UNSENT);
			inl.setRecordStatus(KSPConstants.STATUS_ACTIVE);
			inl.setMsgBody(HibernateUtil.stringToClob(message));
			inl.setNotifSubject(KSPConstants.NOTIF_SUBJECT_YATIRIMCI_BILDIRIM);
			inl.setInvNotificationChoice(choice);
			session.save(inl);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}
	
	

	public static void createInvNotificationList(InvNotifOperation invNotifOperation, String message) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			InvNotificationChoice invNotificationChoice = invNotifOperation.getInvNotificationChoice();

			String destination = "";
			if (InvNotificationChannel.EMAIL.getMapValue().equals(invNotificationChoice.getChannel())) {
				destination = BSUtil.getEmailOfInvestor(invNotificationChoice.getRegistryNoOid());
			}
			else if (InvNotificationChannel.SMS.getMapValue().equals(invNotificationChoice.getChannel())) {
				destination = BSUtil.getMobileOfInvestor(invNotificationChoice.getRegistryNoOid());

				String validMobileNumber = BSUtil.gsmControlAndFormat(destination);
				if (!validMobileNumber.equals("F"))
					destination = validMobileNumber;
			}

			InvNotificationList invNotifList = new InvNotificationList();
			invNotifList.setInvNotificationOid(invNotifOperation.getInvNotificationOid());
			invNotifList.setInvNotifOperation(invNotifOperation);
			invNotifList.setNotifChannel(invNotifOperation.getChannel());
			invNotifList.setRegistryNoOid(invNotifOperation.getRegistryNoOid());
			invNotifList.setToNotifAdress(destination);
			invNotifList.setSendStartDate(new MKKDateTime(true).toDateString());
			invNotifList.setSendStartTime(new MKKDateTime(false).toTimeString());
			invNotifList.setNotifStat(KSPConstants.NOTIF_UNSENT);
			invNotifList.setRecordStatus(KSPConstants.STATUS_ACTIVE);
			invNotifList.setMsgBody(HibernateUtil.stringToClob(message));
			invNotifList.setNotifSubject(KSPConstants.NOTIF_SUBJECT_YATIRIMCI_BILDIRIM);
			invNotifList.setInvNotificationChoice(invNotificationChoice);
			session.save(invNotifList);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}
	
	
	@MksService(serviceName = MksServiceEnum.NOTIFICATION_CREATE_INV_NOTIFICATION_LIST)	
	public SP createInvNotificaitonList(SP spIn) throws KSPException {
		try {

			Session session = HibernateUtil.getSession();
			
			InvNotifOperation invNotifOperation = session.get(InvNotifOperation.class, spIn.getAsString(KSPParameterConstants.PARAM_KEY_INV_NOTIF_OPERATION_OID));
			createInvNotificationList(invNotifOperation, spIn.getAsString(KSPParameterConstants.PARAM_KEY_MESSAGE));
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}	

	@MksService(serviceName = MksServiceEnum.BS_UPDATE_INV_NOTIF_OPERATION_STAT)
	public SP updateInvNotifOperationStat(SP spIn) throws KSPException {
		Session session = null;
		SP outSP = new SP();
		try {
			session = HibernateUtil.getSession();

			String inoOid = spIn.getAsString("INO_OID");
			String notifStat = spIn.getAsString("INV_NOTIF_STAT");
			String notifErrorDesc = spIn.existsKey("INV_NOTIF_ERROR_DESC") ? spIn.getAsString("INV_NOTIF_ERROR_DESC") : null;
			String notifReason = spIn.existsKey("INV_NOTIF_REASON") ? spIn.getAsString("INV_NOTIF_REASON") : null;

			String packageId = spIn.existsKey("PACKAGE_ID") ? spIn.getAsString("PACKAGE_ID") : null;

			InvNotifOperation ino;

			try {
				Query<?> query = session.createQuery("select ino from InvNotifOperation ino where ino.objid = :objid ");
				query.setParameter("objid", inoOid);
				ino = (InvNotifOperation) query.list().get(0);
			}
			catch (Exception e1) {
				throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu başka bir kullanıcı tarafından değiştirildi.");
			}

			if (packageId != null) {
				ino.setPackageId(packageId);
			}

			ino.setInvNotifStat(notifStat);

			if (notifReason != null)
				ino.setInvNotifReason(notifReason);

			if (notifErrorDesc != null)
				ino.setInvNotifErrorDesc(notifErrorDesc);
			session.update(ino);
			session.flush();

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return outSP;
	}

	/**
	 * INV_NOTIFICATIONS tablosunun durumunu günceller.
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	public static void updateInvNotificaitonStat(InvNotification inotif, String notifStat, String errorCode, String errorMessage) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			inotif.setErrorCode(errorCode);
			inotif.setErrorDesc(errorMessage);
			session.update(inotif);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	/**
	 * 
	 * Bildirim İşlemlerinin Kanallarını döndürür.
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	public static List getNotifChoiceChannels(String procTypeOid, String channelOid) throws KSPException {

		Session session = null;
		List list = null;
		try {
			session = HibernateUtil.getSession();

			String sqlStr = "select ncc from NotifChoiceChannel ncc"
					+ " where ncc.notifProcTypeOid=:notifProcTypeOid";

			if (channelOid != null && !channelOid.equals(""))
				sqlStr += " and ncc.notifChannel.objid=:channelOid";

			Query<?> query = session.createQuery(sqlStr);

			query.setParameter("notifProcTypeOid", procTypeOid);

			if (channelOid != null && !channelOid.equals(""))
				query.setParameter("channelOid", channelOid);

			list = query.list();

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return list;
	}

	public static String getAccOidFromMbrIdMbrAccNo(String mbrId, String mbrAccNo) throws KSPException {
		try {
			SP accSp = new SP();
			accSp.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
			accSp.put("MEMBER_ID", mbrId);
			accSp.put("ACC_NO", mbrAccNo);
			accSp = ServiceExecuter.execute(accSp);
			if (accSp.existsKey("ACC_OID"))
				return accSp.getAsString("ACC_OID");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}

	/**
	 * csdAccIdOid verilen hesap için mbrAccNo değerini döner.
	 * 
	 * @throws KSPException
	 *
	 *             To change the template for this generated type comment go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
	 */
	private static String getMbrAccNoFromAccOid(String csdAccIdOid) throws KSPException {
		try {
			SP accSp = new SP();
			accSp.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
			accSp.put("OID", csdAccIdOid);
			accSp = ServiceExecuter.execute(accSp);
			if (accSp.existsKey("ACC_NO"))
				return accSp.getAsString("ACC_NO");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}

	public static SP getMbrAccFromAccOid(String csdAccIdOid) throws KSPException {
		try {
			SP accSp = new SP();
			accSp.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
			accSp.put("OID", csdAccIdOid);
			return ServiceExecuter.execute(accSp);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}

	/**
	 * objid'si verilen mesajın tüm bilgilerini döner.
	 *
	 * To change the template for this generated type comment go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
	 */
	public static SP getMessageDetail(String msgIdOid) throws KSPException {
		SP spout = new SP();
		try {
			SP msgSp = new SP();
			msgSp.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_MESSAGE);
			msgSp.put("MESSAGE_OID", msgIdOid);
			msgSp = ServiceExecuter.execute(msgSp);

			if (msgSp.existsAndNotBlank("MESSAGE_ID")) {
				spout.put("MKK_INST_SENDER_REF", msgSp.getAsString("SENDER_REFERENCE"));
				spout.put("MKK_INST_MSG_ID", msgSp.getAsString("MESSAGE_ID"));
				spout.put("MSG_CHANNEL", msgSp.getAsString("MSG_CHANNEL"));
				spout.put("SENDER_MEMBER_OID", msgSp.getAsString("SENDER_MEMBER_OID"));
				spout.put("SENDER_MEMBER", getMemberIdFromOidFromCache(msgSp.getAsString("SENDER_MEMBER_OID")));
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spout;
	}

	@MksService(serviceName = MksServiceEnum.PREP_INV_NOTIF_INFO_COLLECT_SERVICE)
	public static SP collectInfo(SP spin) throws KSPException {
		SP spout = new SP();
		try {
			SP msgSp = new SP();
			msgSp.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_MESSAGE);
			msgSp.put("MESSAGE_OID", spin.getAsString("MKK_INST_MSG_ID_OID"));
			msgSp = ServiceExecuter.execute(msgSp);

			if (msgSp.existsAndNotBlank("MESSAGE_ID")) {
				spout.put("MKK_INST_SENDER_REF", msgSp.getAsString("SENDER_REFERENCE"));
				spout.put("MKK_INST_MSG_ID", msgSp.getAsString("MESSAGE_ID"));
				spout.put("MSG_CHANNEL", msgSp.getAsString("MSG_CHANNEL"));
				spout.put("SENDER_MEMBER_OID", msgSp.getAsString("SENDER_MEMBER_OID"));
				spout.put("SENDER_MEMBER", getMemberIdFromOidFromCache(msgSp.getAsString("SENDER_MEMBER_OID")));
			}

			if (StringUtils.isNotBlank(spin.getAsString("MKK_INST_FROM_MBR_CODE_OID"))) {
				SP memberSP = getMember(spin.getAsString("MKK_INST_FROM_MBR_CODE_OID"), "");
				spout.put("MKK_INST_FROM_MBR_CODE", memberSP.getAsString("MBR_ID"));
				spout.put("MKK_INST_FROM_MBR_TITLE", memberSP.getAsString("MBR_TITLE"));
				spout.put("MKK_INST_FROM_MBR_IVR_CODE", memberSP.getAsString("MBR_IVR_CODE"));
			}
			else {
				spout.put("MKK_INST_FROM_MBR_CODE", "");
				spout.put("MKK_INST_FROM_MBR_TITLE", "");
				spout.put("MKK_INST_FROM_MBR_IVR_CODE", "");
			}
			if (StringUtils.isNotBlank(spin.getAsString("MKK_INST_FROM_MBR_ACC_OID"))) {
				SP accSP = getMbrAccFromAccOid(spin.getAsString("MKK_INST_FROM_MBR_ACC_OID"));
				spout.put("MKK_INST_FROM_MBR_ACC", accSP.getAsString("ACC_NO"));
				spout.put("MKK_INST_FROM_MBR_ACC_TITLE", accSP.getAsString("TITLE"));
			}
			else {
				spout.put("MKK_INST_FROM_MBR_ACC", "");
				spout.put("MKK_INST_FROM_MBR_ACC_TITLE", "");
			}
			spout.put("MKK_INST_FROM_MBR_SUB_ACC", !StringUtils.isEmpty(spin.getAsString("MKK_INST_FROM_MBR_SUB_ACC_OID"))
					? getSubAccountFromOid(spin.getAsString("MKK_INST_FROM_MBR_SUB_ACC_OID"))
					: "");

			spout.put("MKK_INST_FORMATTED_TRANSFER_AMOUNT",
					BigDecimalFormatter.getInstance().getTRFormattedValue(spin.getAsString("MKK_INST_TRANSFER_AMOUNT"), 4));

			if (StringUtils.isNotBlank(spin.getAsString("MKK_INST_TO_MBR_CODE_OID"))) {
				SP memberSP = getMember(spin.getAsString("MKK_INST_TO_MBR_CODE_OID"), "");
				spout.put("MKK_INST_TO_MBR_CODE", memberSP.getAsString("MBR_ID"));
				spout.put("MKK_INST_TO_MBR_TITLE", memberSP.getAsString("MBR_TITLE"));
				spout.put("MKK_INST_TO_MBR_IVR_CODE", memberSP.getAsString("MBR_IVR_CODE"));
			}
			else {
				spout.put("MKK_INST_TO_MBR_CODE", "");
				spout.put("MKK_INST_TO_MBR_TITLE", "");
				spout.put("MKK_INST_TO_MBR_IVR_CODE", "");
			}
			if (StringUtils.isNotBlank(spin.getAsString("MKK_INST_TO_MBR_ACC_OID"))) {
				SP accSP = getMbrAccFromAccOid(spin.getAsString("MKK_INST_TO_MBR_ACC_OID"));
				spout.put("MKK_INST_TO_MBR_ACC", accSP.getAsString("ACC_NO"));
				spout.put("MKK_INST_TO_MBR_ACC_TITLE", accSP.getAsString("TITLE"));
			}
			else {
				spout.put("MKK_INST_TO_MBR_ACC", "");
				spout.put("MKK_INST_TO_MBR_ACC_TITLE", "");
			}
			spout.put("MKK_INST_TO_MBR_SUB_ACC", !StringUtils.isEmpty(spin.getAsString("MKK_INST_TO_MBR_SUB_ACC_OID"))
					? getSubAccountFromOid(spin.getAsString("MKK_INST_TO_MBR_SUB_ACC_OID"))
					: "");

			SP isinMicSp = getDefinedIsinMicByOid(spin.getAsString("MKK_INST_ISIN_MIC_OID"));
			spout.put("MKK_INST_ISIN", isinMicSp.getAsString("ISIN"));
			spout.put("MKK_INST_MIC", isinMicSp.getAsString("MIC"));
			spout.put("MKK_INST_ISIN_EXCH_CODE", isinMicSp.getAsString("EXCH_CODE"));
			spout.put("MKK_INST_ISIN_GROUP_CODE", isinMicSp.getAsString("GROUP_CODE"));
			spout.put("MKK_INST_ISIN_DESC", isinMicSp.getAsString("ISIN_DESC"));
			spout.put("MKK_INST_ISIN_IVR_CODE", isinMicSp.getAsString("IVR_CODE"));

			SP addDefSP = getDefinedAddDefCodeByOid(spin.getAsString("MKK_INST_ADD_DEF_CODE_OID"));
			spout.put("MKK_INST_ADD_DEF_CODE", addDefSP.getAsString("ADD_DEF_CODE"));
			spout.put("MKK_INST_ADD_DEF_DESC", addDefSP.getAsString("ADD_DEF_DESC"));

			if (spin.getAsString("MKK_INST_CODE").equals(KSPConstants.REHIN_TEMINAT_AKTARIM_TALIMATI)
					&& spout.getAsString("MKK_INST_TO_MBR_SUB_ACC").equals(KSPConstants.REHIN_VERILEN_KIYMETLER)) {

				SP tempSP = new SP();
				tempSP.put("MSG_ID_OID", spin.getAsString("MKK_INST_MSG_ID_OID"));
				tempSP.put("MSG_SEQ_NO", spin.getAsString("MKK_INST_MSG_SEQ"));
				tempSP.setServiceName(MksServiceEnum.MKK_RT_GET_PL_ENTRY_BY_MESSAGE);
				SP plSP = ServiceExecuter.execute(tempSP);

				SP accSP = getMbrAccFromAccOid(plSP.getAsString("PL_RCV_ACC_ID_OID"));
				spout.put("MKK_PL_RCV_MBR_ACC", accSP.getAsString("ACC_NO"));
				spout.put("MKK_PL_RCV_MBR_ACC_TITLE", accSP.getAsString("TITLE"));
				SP memberSP = getMember(accSP.getAsString("MBR_ID_OID"), "");
				spout.put("MKK_PL_RCV_MBR_CODE", memberSP.getAsString("MBR_ID"));
				spout.put("MKK_PL_RCV_MBR_TITLE", memberSP.getAsString("MBR_TITLE"));
			}
			else {
				spout.put("MKK_PL_RCV_MBR_ACC", "");
				spout.put("MKK_PL_RCV_MBR_ACC_TITLE", "");
				spout.put("MKK_PL_RCV_MBR_CODE", "");
				spout.put("MKK_PL_RCV_MBR_TITLE", "");
			}
			
			spout.put("MKK_INST_TRANSACTION_DATE", new MKKDateTime().toDateString());
			spout.put("MKK_INST_TRANSACTION_TIME", new MKKDateTime().toTimeString());

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spout;
	}

	/**
	 * objid'si verilen subacc bilgilerini döner.
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	public static String getSubAccountFromOid(String subAccOid) throws KSPException {
		try {
			SP subAccSp = new SP();
			subAccSp.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_OID);
			subAccSp.put("subAccOid", subAccOid);
			subAccSp = ServiceExecuter.execute(subAccSp);
			if (subAccSp != null)
				return subAccSp.getAsString("subAccCode");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}

	/**
	 * objid'si verilen isinMic bilgilerini döner.
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	public static SP getDefinedIsinMicByOid(String isinMicOid) throws KSPException {
		try {
			SP isinMicSp = new SP();
			isinMicSp.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
			isinMicSp.put("ISIN_MIC_OID", isinMicOid);
			isinMicSp = ServiceExecuter.execute(isinMicSp);
			if (isinMicSp != null)
				return isinMicSp;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}

	/**
	 * objid'si verilen addDefCode bilgilerini döner.
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	public static SP getDefinedAddDefCodeByOid(String addDefOid) throws KSPException {
		try {
			SP isinMicSp = new SP();
			isinMicSp.setServiceName(MksServiceEnum.SECURITIES_GET_ADDITIONAL_DEF);
			isinMicSp.put("ADD_DEF_OID", addDefOid);
			isinMicSp = ServiceExecuter.execute(isinMicSp);
			if (isinMicSp != null)
				return isinMicSp;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}

	/**
	 *
	 * To change the template for this generated type comment go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
	 */
	public static SP getNotifDetail(SP spin) throws KSPException {
		SP spout = new SP();
		try {
			if (StringUtils.isNotBlank(spin.getAsString("MKK_INST_FROM_MBR_CODE_OID"))) {
				SP memberSP = getMember(spin.getAsString("MKK_INST_FROM_MBR_CODE_OID"), "");
				spout.put("MKK_INST_FROM_MBR_CODE", memberSP.getAsString("MBR_ID"));
				spout.put("MKK_INST_FROM_MBR_TITLE", memberSP.getAsString("MBR_TITLE"));
				spout.put("MKK_INST_FROM_MBR_IVR_CODE", memberSP.getAsString("MBR_IVR_CODE"));
			}
			else {
				spout.put("MKK_INST_FROM_MBR_CODE", "");
				spout.put("MKK_INST_FROM_MBR_TITLE", "");
				spout.put("MKK_INST_FROM_MBR_IVR_CODE", "");
			}
			if (StringUtils.isNotBlank(spin.getAsString("MKK_INST_FROM_MBR_ACC_OID"))) {
				SP accSP = getMbrAccFromAccOid(spin.getAsString("MKK_INST_FROM_MBR_ACC_OID"));
				spout.put("MKK_INST_FROM_MBR_ACC", accSP.getAsString("ACC_NO"));
				spout.put("MKK_INST_FROM_MBR_ACC_TITLE", accSP.getAsString("TITLE"));
			}
			else {
				spout.put("MKK_INST_FROM_MBR_ACC", "");
				spout.put("MKK_INST_FROM_MBR_ACC_TITLE", "");
			}
			spout.put("MKK_INST_FROM_MBR_SUB_ACC", !StringUtils.isEmpty(spin.getAsString("MKK_INST_FROM_MBR_SUB_ACC_OID"))
					? getSubAccountFromOid(spin.getAsString("MKK_INST_FROM_MBR_SUB_ACC_OID"))
					: "");

			spout.put("MKK_INST_FORMATTED_TRANSFER_AMOUNT",
					BigDecimalFormatter.getInstance().getTRFormattedValue(spin.getAsString("MKK_INST_TRANSFER_AMOUNT"), 4));

			if (StringUtils.isNotBlank(spin.getAsString("MKK_INST_TO_MBR_CODE_OID"))) {
				SP memberSP = getMember(spin.getAsString("MKK_INST_TO_MBR_CODE_OID"), "");
				spout.put("MKK_INST_TO_MBR_CODE", memberSP.getAsString("MBR_ID"));
				spout.put("MKK_INST_TO_MBR_TITLE", memberSP.getAsString("MBR_TITLE"));
				spout.put("MKK_INST_TO_MBR_IVR_CODE", memberSP.getAsString("MBR_IVR_CODE"));
			}
			else {
				spout.put("MKK_INST_TO_MBR_CODE", "");
				spout.put("MKK_INST_TO_MBR_TITLE", "");
				spout.put("MKK_INST_TO_MBR_IVR_CODE", "");
			}
			if (StringUtils.isNotBlank(spin.getAsString("MKK_INST_TO_MBR_ACC_OID"))) {
				SP accSP = getMbrAccFromAccOid(spin.getAsString("MKK_INST_TO_MBR_ACC_OID"));
				spout.put("MKK_INST_TO_MBR_ACC", accSP.getAsString("ACC_NO"));
				spout.put("MKK_INST_TO_MBR_ACC_TITLE", accSP.getAsString("TITLE"));
			}
			else {
				spout.put("MKK_INST_TO_MBR_ACC", "");
				spout.put("MKK_INST_TO_MBR_ACC_TITLE", "");
			}
			spout.put("MKK_INST_TO_MBR_SUB_ACC", !StringUtils.isEmpty(spin.getAsString("MKK_INST_TO_MBR_SUB_ACC_OID"))
					? getSubAccountFromOid(spin.getAsString("MKK_INST_TO_MBR_SUB_ACC_OID"))
					: "");

			SP isinMicSp = getDefinedIsinMicByOid(spin.getAsString("MKK_INST_ISIN_MIC_OID"));
			spout.put("MKK_INST_ISIN", isinMicSp.getAsString("ISIN"));
			spout.put("MKK_INST_MIC", isinMicSp.getAsString("MIC"));
			spout.put("MKK_INST_ISIN_EXCH_CODE", isinMicSp.getAsString("EXCH_CODE"));
			spout.put("MKK_INST_ISIN_GROUP_CODE", isinMicSp.getAsString("GROUP_CODE"));
			spout.put("MKK_INST_ISIN_DESC", isinMicSp.getAsString("ISIN_DESC"));
			spout.put("MKK_INST_ISIN_IVR_CODE", isinMicSp.getAsString("IVR_CODE"));

			SP addDefSP = getDefinedAddDefCodeByOid(spin.getAsString("MKK_INST_ADD_DEF_CODE_OID"));
			spout.put("MKK_INST_ADD_DEF_CODE", addDefSP.getAsString("ADD_DEF_CODE"));
			spout.put("MKK_INST_ADD_DEF_DESC", addDefSP.getAsString("ADD_DEF_DESC"));

			if (spin.getAsString("MKK_INST_CODE").equals(KSPConstants.REHIN_TEMINAT_AKTARIM_TALIMATI)
					&& spout.getAsString("MKK_INST_TO_MBR_SUB_ACC").equals(KSPConstants.REHIN_VERILEN_KIYMETLER)) {

				SP tempSP = new SP();
				tempSP.put("MSG_ID_OID", spin.getAsString("MKK_INST_MSG_ID_OID"));
				tempSP.put("MSG_SEQ_NO", spin.getAsString("MKK_INST_MSG_SEQ"));
				tempSP.setServiceName(MksServiceEnum.MKK_RT_GET_PL_ENTRY_BY_MESSAGE);
				SP plSP = ServiceExecuter.execute(tempSP);

				SP accSP = getMbrAccFromAccOid(plSP.getAsString("PL_RCV_ACC_ID_OID"));
				spout.put("MKK_PL_RCV_MBR_ACC", accSP.getAsString("ACC_NO"));
				spout.put("MKK_PL_RCV_MBR_ACC_TITLE", accSP.getAsString("TITLE"));
				SP memberSP = getMember(accSP.getAsString("MBR_ID_OID"), "");
				spout.put("MKK_PL_RCV_MBR_CODE", memberSP.getAsString("MBR_ID"));
				spout.put("MKK_PL_RCV_MBR_TITLE", memberSP.getAsString("MBR_TITLE"));
			}
			else {
				spout.put("MKK_PL_RCV_MBR_ACC", "");
				spout.put("MKK_PL_RCV_MBR_ACC_TITLE", "");
				spout.put("MKK_PL_RCV_MBR_CODE", "");
				spout.put("MKK_PL_RCV_MBR_TITLE", "");
			}

			spout.put("MKK_PL_OWNER_MBR_CODE", "");
			spout.put("MKK_PL_OWNER_MBR_TITLE", "");
			spout.put("MKK_PL_OWNER_MBR_IVR_CODE", "");
			spout.put("MKK_PL_OWNER_MBR_ACC", "");
			spout.put("MKK_PL_OWNER_MBR_ACC_TITLE", "");
			spout.put("MKK_PL_OWNER_MBR_OID", "");
			spout.put("MKK_PL_OWNER_MBR_ACC_OID", "");

			spout.put("MKK_PL_RECEIVER_MBR_CODE", "");
			spout.put("MKK_PL_RECEIVER_MBR_TITLE", "");
			spout.put("MKK_PL_RECEIVER_MBR_IVR_CODE", "");
			spout.put("MKK_PL_RECEIVER_MBR_ACC", "");
			spout.put("MKK_PL_RECEIVER_MBR_ACC_TITLE", "");
			spout.put("MKK_PL_RECEIVER_MBR_OID", "");
			spout.put("MKK_PL_RECEIVER_MBR_ACC_OID", "");

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spout;
	}

	public static String gsmControlAndFormat(String gsm) {
		String validGsm = "";
		char[] gsmChars = gsm.toCharArray();
		int gsmLen = gsm.length();
		int index = 0;
		for (int i = 0; index < 10 && i < gsmLen; i++) {
			char ch = gsmChars[gsmLen - 1 - i];
			if ((ch >= 48) && (ch <= 57)) {
				validGsm = ch + validGsm;
				index++;
			}
		}
		if (index < 10)
			validGsm = "F";
		else
			validGsm = "0" + validGsm;
		return validGsm;
	}

	/**
	 * sicilin işlem tarihi muafiyet kontrolünü yapar. Gönderilen sicile ait ECAS_TRANS_DATE_CTRL tablosundaki işlem tarihi çekilerek Genel parametrede tanımlı ABS_ACC_OP_DAY_COUNT parametresinde
	 * belirtilen gün üzerine eklenir. Hesaplanan tarih güncel tarihten küçükse sicilin işlem tarihi muafiyeti vardır. Güncel tarihe eşit ve güncel tarihten büyükse sicilin işlem muafiyeti yoktur.
	 * Genel parametredeki değer 0 (sıfır) ise işlem muafiyeti yoktur. Sicile ait ECAS_TRANS_DATE_CTRL tablosunda kayıt yoksa işlem muafiyeti vardır.
	 * 
	 * @param Session session
	 * @param regNoOid işlem muafiyeti bulunacak sicil
	 * @return <code>true</code> işlem muafiyeti var, <code>false</code> işlem muafiyeti yok
	 * @throws Exception
	 */
	public static boolean hasInvOpDateExemption(String regNoOid) throws KSPException {
		Session session = null;
		Integer opDayCnt = Integer.valueOf(CacheUtil.getGeneralParamByKeyCode(BSConstants.GENERAL_PARAM_ABS_ACC_OP_DAY_COUNT, "0").getKeyValue());
		int opDayCount = opDayCnt.intValue();

		try {
			if (opDayCount != 0) {
				session = HibernateUtil.getSession();

				Query qOpDayCont = session.createQuery("select tdc from Ecas2TransactionDateControl tdc where tdc.regNoOid = :regNoOid ");
				qOpDayCont.setParameter("regNoOid", regNoOid);
				List list = qOpDayCont.list();
				Ecas2TransactionDateControl ecas2TranDateCtrl;

				if (list.size() == 1) {
					ecas2TranDateCtrl = (Ecas2TransactionDateControl) list.get(0);
					MKKDateTime accOpDate = new MKKDateTime(ecas2TranDateCtrl.getOpDate());
					MKKDateTime opDate = new MKKDateTime(true);

					MkkLogger.log(MkkLevel.INFO,
							regNoOid + " objidli sicil icin islem tarihi: " + accOpDate.toDateString(".") + " / guncel tarih: " + opDate.toDateString(".") +
									" / hesap islem tarihine eklenecek ek gun sayısı: " + opDayCount);
					// -----------------------------------------------------
					// Hesap işlem tarihi: 12 Mayıs
					// Hesap işlem tarihine eklenecek gün sayısı: 3 ise
					// İşlem muafiyeti olabilen günler: 12 - 13 - 14 Mayıs
					// -----------------------------------------------------
					if (MKKDateTimeUtil.isBeforeDate(opDate, MKKDateTimeUtil.addDays(accOpDate, opDayCount))) {
						MkkLogger.log(MkkLevel.INFO, "Sicil islem muafiyeti var.");
						return true;
					}
					else {
						MkkLogger.log(MkkLevel.INFO, "Sicil islem muafiyeti yok.");
						return false;
					}

				}
				else {
					MkkLogger.log(MkkLevel.INFO, "Sicil islem muafiyeti var");
					return true;
				}
			}
			else {
				MkkLogger.log(MkkLevel.INFO, "Sicil islem muafiyeti yok");
				return false;
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return false;

	}

	/**
	 * 
	 * Bildirim ve alıcı tipine göre bildirim adresini bulur.
	 * 
	 * @param nRule
	 * @param spin
	 * @return SP
	 * @throws KSPException
	 */
	public static SP getDestination(NotificationRule nRule, SP spIn) throws KSPException {
		String adres = "";
		SP spout = new SP();
		try {
			SP spAdres;
			String oid = "";
			if (nRule.getToType().equals(BSConstants.MEMBER)) {

				if (StringUtils.isNotBlank(nRule.getToMbrIdOid()))
					oid = nRule.getToMbrIdOid();
				else if (StringUtils.isNotBlank(nRule.getToMbrParam()))
					oid = BSUtil.getMemberOidFromIdFromCache(spIn.getAsString(nRule.getToMbrParam()));

				spout.put("TO_MBR_ID_OID", oid);

				if (nRule.getNotifChannel().equals(BSConstants.EMAIL)) {
					SP temp = new SP();
					temp.setServiceName(MksServiceEnum.NOTIFICATION_GET_MBR_MAIL_ADDRESS);
					temp.put("MBR_ID_OID", oid);
					temp.put("MSG_FUNCTION_OID", nRule.getMsgFunctionOid());
					temp = ServiceExecuter.execute(temp);

					if (temp.existsKey("MAIL_ADDRESS") && !temp.getAsString("MAIL_ADDRESS").equals(""))
						adres = temp.getAsString("MAIL_ADDRESS").replaceAll(";", "|");
					else {

						spAdres = new SP();
						spAdres.put("MBR_ID_OID", oid);
						spAdres.setServiceName(MksServiceEnum.ACCOUNT_GET_ADDRESS_OF_MEMBER);
						spAdres = ServiceExecuter.execute(spAdres);

						if (spAdres.existsKey("EMAIL1")) {

							String email1 = spAdres.existsKey("EMAIL1") && StringUtils.isNotBlank(spAdres.getAsString("EMAIL1"))
									? spAdres.getAsString("EMAIL1")
									: "";
							String email2 = spAdres.existsKey("EMAIL2") && StringUtils.isNotBlank(spAdres.getAsString("EMAIL2"))
									? spAdres.getAsString("EMAIL2")
									: "";
							String email3 = spAdres.existsKey("EMAIL3") && StringUtils.isNotBlank(spAdres.getAsString("EMAIL3"))
									? spAdres.getAsString("EMAIL3")
									: "";

							adres = email1;
							if (!"".equals(email2))
								adres += (KSPConstants.ADDRESS_EMAIL_SEPARATOR + email2);
							if (!"".equals(email3))
								adres += (KSPConstants.ADDRESS_EMAIL_SEPARATOR + email3);
						}
					}
				}
				else if (nRule.getNotifChannel().equals(BSConstants.SONIC_MESAJ) || nRule.getNotifChannel().equals(BSConstants.BISTECH_KANAL)) {
					adres = CacheHelper.getCacheByOid(nRule.getQueueOid(), NotificationQueue.class).getQueueName();
				}

			}
			else if (nRule.getToType().equals(BSConstants.USER)) {

				if (StringUtils.isEmpty(nRule.getToUserCodeOid()))
					oid = BSUtil.getDefinedUser(spIn.getAsString(nRule.getToUsrParam()));
				else
					oid = nRule.getToUserCodeOid();
				spout.put("TO_USER_CODE_OID", oid);
				spAdres = getAddressForUser(oid);
				if (spAdres.existsKey("EMAIL"))
					adres = spAdres.getAsString("EMAIL");

			}
			else if (nRule.getToType().equals(BSConstants.ONLINE_ENTEGRATION) || nRule.getToType().equals(BSConstants.KAP)
					|| nRule.getToType().equals(BSConstants.EMKT) || nRule.getToType().equals(BSConstants.ACL)) {
				adres = nRule.getEndPoint();
			}
			else if (nRule.getToType().equals(BSConstants.SWIFT)) {
				adres = BSConstants.SWIFT_TABLE;
			}

			if (StringUtils.isBlank(adres) && !nRule.isAsyncOnlineResult()) {
				MkkLogger.log(MkkLevel.INFO, "ADRES_BULUNAMADI_HATASI nrule objid:" + nRule.getObjid() + " user veya member da aranan objid :" + oid);
				throw new KSPException(ErrorConstants.BS001_errorCode, "Bildirim Adresi bulunamadı");
			}

			if (!spout.existsKey("TO_MBR_ID_OID"))
				spout.put("TO_MBR_ID_OID", "");
			if (!spout.existsKey("TO_USER_CODE_OID"))
				spout.put("TO_USER_CODE_OID", "");

			spout.put("DESTINATION", adres);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spout;
	}


	/**
	 * <b>Servis adi: </b>WEB_GET_INVS_MOBILE_SERVICES <br>
	 * <b>Amac: </b>Yatırımcının tercih ettiği mobil notifikasyonları döner. <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>REGISTRY_OID <br>
	 * <b>Output:</b>
	 * <ul>
	 * OBJ_ID,SERVICE_NAME,SERVICE_DESC,OPERATION_DATE
	 * <li>
	 * 
	 * </ul>
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return spout çikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@RemoteService
	@MksService(serviceName = MksServiceEnum.WEB_GET_INVS_MOBILE_SERVICES)
	public SP getInvMobileService(SP spIn) throws KSPException {
		String regOid = "";
		Session session = null;
		SP spOut = new SP();
		if (spIn.existsKey("REGISTRY_OID")) {
			regOid = spIn.getAsString("REGISTRY_OID");
		}
		else if (spIn.existsKey("REGISTRY_NO")) {
			regOid = getDefinedInvestor(spIn.getAsString("REGISTRY_NO")) ;
			if(regOid == null)
				throw new KSPException(ErrorConstants.YB02_errorCode, "Yatırımcı sicil no sistemde tanımlı olmalıdır.");
		}
		
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select webSrvc.objid ,webSrvc.serviceName ,webSrvc.serviceDescription, webInv.operationDate " +
					"from WebInvMobileServices as webInv,WebMobileServices as webSrvc " +
					"where webInv.webMobileServicesOid=webSrvc.objid and webInv.opStat =:opStat and webInv.regNoOid =:regOid ");
			query.setParameter("regOid", regOid);
			query.setParameter("opStat", KSPConstants.MOBILE_SERVICES_OP_STAT_YES);
			List list = query.list();
			Object[] obj = null;
			for (int i = 0; i < list.size(); i++) {
				obj = (Object[]) list.get(i);
				spOut.put("MOBILE_SERVICE", i, "OBJ_ID", obj[0].toString());
				spOut.put("MOBILE_SERVICE", i, "SERVICE_NAME", obj[1].toString());
				spOut.put("MOBILE_SERVICE", i, "SERVICE_DESC", obj[2].toString());
				spOut.put("MOBILE_SERVICE", i, "OPERATION_DATE", obj[3] == null ? "" : obj[3].toString());
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}

		return spOut;
	}

	@SuppressWarnings("unchecked")
	private static List<String> getFopNotifParamBicCodeList(String fopNotifKey, String mbrId) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select bic.bicCode from FopNotifParam fnp, Member m, MbrBicCode bic ");
			queryBuilder.append(" where fnp.mbrIdOid = m.objid");
			queryBuilder.append("   and bic.mbrIdOid = m.objid");
			queryBuilder.append("   and bic.cbFlag   = :cbFlag");

			if (StringUtils.isNotBlank(mbrId))
				queryBuilder.append(" and m.mbrId    = :mbrId");

			switch (fopNotifKey) {
			case "MT535":
				queryBuilder.append(" and fnp.mt535 = '1'");
				break;
			case "MT548":
				queryBuilder.append(" and fnp.mt548 = '1'");
				break;
			case "MT564":
				queryBuilder.append(" and fnp.mt564 = '1'");
				break;
			case "MT567":
				queryBuilder.append(" and fnp.mt567 = '1'");
				break;
			case "MT578":
				queryBuilder.append(" and fnp.mt578 = '1'");
				break;
			case "MT544_MT546":
				queryBuilder.append(" and fnp.mt544mt546 = '1'");
				break;
			case "MT545_MT547":
				queryBuilder.append(" and fnp.mt545mt547 = '1'");
				break;
			case "MT548_INSIDE_OP":
				queryBuilder.append(" and fnp.mt548insideOp = '1'");
				break;
			case "MT578_INSIDE_OP":
				queryBuilder.append(" and fnp.mt578insideOp = '1'");
				break;
			case "MT544_546_INSIDE_OP":
				queryBuilder.append(" and fnp.mt544mt546insideOp = '1'");
				break;
			default:
				break;
			}

			Query<String> query = session.createQuery(queryBuilder.toString());
			query.setParameter("cbFlag", KSPConstants.BIC_CODE_CENTER);
			if (StringUtils.isNotBlank(mbrId))
				query.setParameter("mbrId", mbrId);

			return query.list();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}

	@MksService(serviceName = MksServiceEnum.SERVICE_UPDATE_NOTIF_LIST)
	public static SP updateNotifList(SP spIn) throws KSPException {
		Session session = null;
		SP outSP = new SP();
		NotificationList notList = null;
		try {
			BigDecimal notifListRefNo = spIn.get("NOTIF_REF_NO").toBigDecimal();
			String notifStat = spIn.existsKey("NOTIF_STAT") ? spIn.get("NOTIF_STAT").toString() : "";
			String ackStat = spIn.existsKey("ACK_STAT") ? spIn.get("ACK_STAT").toString() : "";
			String msgIdOid = spIn.existsKey("MSG_ID_OID") ? spIn.get("MSG_ID_OID").toString() : "";
			String ackRcvTime = spIn.existsKey("ACK_RCV_TIME") ? spIn.get("ACK_RCV_TIME").toString() : "";
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select msg from NotificationList msg where msg.notifListRefNo=:notifListRefNo ");
			query.setParameter("notifListRefNo", notifListRefNo);

			List<?> list = query.list();

			if (list.size() == 1) {
				notList = (NotificationList) list.get(0);
				if (StringUtils.isNotBlank(notifStat))
					notList.setNotifStat(notifStat);
				if (StringUtils.isNotBlank(ackStat))
					notList.setConfirmStat(ackStat);
				if (StringUtils.isNotBlank(msgIdOid))
					notList.setConfirmMsgIdOid(msgIdOid);
				if (StringUtils.isNotBlank(ackRcvTime))
					notList.setAckReceiveTime(ackRcvTime);

				session.update(notList);
				session.flush();
			}
			else {
				MkkLogger.log(MkkLevel.INFO, " NOTIF_LIST_REF_NO: " + notifListRefNo + " sistemde kayitli degil.");
				throw new KSPException(ErrorConstants.BS026_errorCode);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}

		return outSP;
	}

	@SuppressWarnings("unchecked")
	private static List<InvNotificationAttachment> getAttachmentList(String invNotifOid) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			Query<InvNotificationAttachment> query = session.createQuery("select attachment from InvNotificationAttachment attachment where attachment.invNotificationOid = :invNotifOid ");
			query.setParameter("invNotifOid", invNotifOid);
			return query.list();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}

	@SuppressWarnings("unchecked")
	public static List<SecClasses> getSecClassList(String instCodeOid) throws CSException {
		try {
			Session session = HibernateUtil.getSession();
			Query<SecClasses> query = session.createQuery("select icsc.secClass from InstCodeSecClass icsc where icsc.instCodeOid = :instCodeOid");
			query.setParameter("instCodeOid", instCodeOid);
			return query.list();
		}
		catch (Exception e) {
			ExceptionHandler.throwCSException(e);
		}

		return new ArrayList<>();
	}

	@SuppressWarnings("unchecked")
	public static List<InstCodeSecClass> getInstCodeSecClassList(String instCodeOid) throws CSException {
		try {
			Session session = HibernateUtil.getSession();
			Query<InstCodeSecClass> query = session.createQuery("select icsc from InstCodeSecClass icsc where icsc.instCodeOid = :instCodeOid");
			query.setParameter("instCodeOid", instCodeOid);
			return query.list();
		}
		catch (Exception e) {
			ExceptionHandler.throwCSException(e);
		}

		return new ArrayList<>();
	}

	// -------YATIRIMCI BİLDİRİM
	public static InvNotifOperation insertInvNotifOperation(String registryNoOid, String ecasType, String channel, InvNotificationChoice invNotificationChoice, String businessTemplate,
			String invNotifStat) throws KSPException {
		InvNotifOperation operation = new InvNotifOperation();
		try {
			Session session = HibernateUtil.getSession();
			operation.setRegistryNoOid(registryNoOid);
			operation.setEcasType(ecasType);
			operation.setChannel(channel);
			operation.setInvNotificationChoice(invNotificationChoice);
			operation.setBusinessTemplate(businessTemplate);
			operation.setInvNotifStat(invNotifStat);
			operation.setOpDate(new MKKDateTime(true).getTime());
			session.save(operation);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return operation;
	}

	public static boolean checkIsinInSecClassList(String instCodeOid, String isinOid) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select icsc.secClass from InstCodeSecClass icsc , IsinsMic isin,SecType st "
					+ "where icsc.instCodeOid = :instCodeOid  "
					+ "and icsc.secClass.objid = st.secClassCodeOid  "
					+ "and isin.objid=:isinOid "
					+ "and isin.isin.detClassCode = st.secTypeCode ");
			query.setParameter("instCodeOid", instCodeOid);
			query.setParameter("isinOid", isinOid);
			if (query.list().size() > 0)
				return true;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return false;
	}

	public static boolean checkFromToAccNotEqual(String instCodeOid, String fromAccIdOid, String toCsdAccIdOid) throws KSPException {
		try {
			InvNotifRule inr = getInvNotifRule(instCodeOid);
			if (StringUtils.equals(KSPConstants.EVET, inr.getDifferentAccounts())) {
				if (!StringUtils.equals(fromAccIdOid, toCsdAccIdOid))
					return true;
			}
			else
				return true;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return false;
	}

	@SuppressWarnings("unchecked")
	public static List<InvNotificationChoice> getNotifChoiceByRegNoOid(String registryNoOid, String ecasType) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			Query<InvNotificationChoice> query = session.createQuery("select inc from InvNotificationChoice inc where inc.registryNoOid = :registryNoOid and inc.ecasType = :ecasType ");
			query.setParameter("registryNoOid", registryNoOid);
			query.setParameter("ecasType", ecasType);
			return query.list();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new ArrayList<InvNotificationChoice>();
	}

	@SuppressWarnings("unchecked")
	public static List<InvNotificationChoice> getNotifChoiceByCorpAclOid(String corpAclOid) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			Query<InvNotificationChoice> query = session.createQuery("select inc from InvNotificationChoice inc where inc.corpAclOid = :corpAclOid");
			query.setParameter("corpAclOid", corpAclOid);

			return query.list();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}

	public static boolean isNotifChoiceExistsForCorpAclOid(String corpAclOid) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select 1 from InvNotificationChoice inc where inc.corpAclOid = :corpAclOid");
			query.setParameter("corpAclOid", corpAclOid);

			return query.iterate().hasNext();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return false;
	}

	public static String getMobileOfInvestor(String investorOid) throws KSPException {
		SP addressOfInvestor = BSUtil.getAddressOfInvestor(investorOid, KSPConstants.ADRES_WEB);
		if (addressOfInvestor.existsAndNotEmpty("MOBILE"))
			return addressOfInvestor.getAsString("MOBILE");
		else {
			MkkLogger.log(MkkLevel.WARN, "investorOid: " + investorOid + " icin mobile no bulunamadi!. (addresses 'W')");
			throw new KSPException(ErrorConstants.BS031_errorCode, "Yatırımcı için mobil no bulunamadı");
		}
	}

	public static String getEmailOfInvestor(String investorOid) throws KSPException {
		SP addressOfInvestor = BSUtil.getAddressOfInvestor(investorOid, KSPConstants.ADRES_WEB);
		if (addressOfInvestor.existsAndNotEmpty("EMAIL1"))
			return addressOfInvestor.getAsString("EMAIL1");
		else {
			MkkLogger.log(MkkLevel.WARN, "investorOid: " + investorOid + " icin email adresi bulunamadi!. (addresses 'W')");
			throw new KSPException(ErrorConstants.BS032_errorCode, "Yatırımcı için email adresi bulunamadı");
		}
	}

	public static boolean hasTransaction(String instOid) throws KSPException {
		try {
			SP spIn = new SP();
			spIn.put("MKK_INST_OID", instOid);
			spIn.setServiceName(MksServiceEnum.MKK_INST_FIND_ALL_TRANSACTION_OF_INSTRUCTION);
			SP spOut = ServiceExecuter.execute(spIn);
			if (spOut.getSize("TABLE") > 0)
				return true;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return false;
	}
	
	public static List<String> getInsCodesObjidListForTvs(){
		String[] tvsInstCodesArray = CacheUtil.getGeneralParamValue(BSConstants.TVS_INVESTOR_NOTIF_INST_CODES, "").split(",");
		List<String> instCodesObjidList = new ArrayList<String>();
		for(String instCode : tvsInstCodesArray) {
			instCodesObjidList.add(new InstructionCodeModel().findByInstCode(StringUtils.strip(instCode)).getObjid());
		}
		return instCodesObjidList;
		
	}
}