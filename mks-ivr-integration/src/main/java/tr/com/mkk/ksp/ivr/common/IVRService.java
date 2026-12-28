package tr.com.mkk.ksp.ivr.common;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.math.BigDecimal;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.Base64;
import java.util.Properties;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.accesscontrol.orm.MsgFunction;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.ftp.FileUtil;
import tr.com.mkk.ksp.common.ftp.FtpParams;
import tr.com.mkk.ksp.common.ftp.FtpUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.orm.ErrorCode;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.RemoteService;
import tr.com.mkk.ksp.core.constants.BaseConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.ErrorCodeModel;
import tr.com.mkk.ksp.core.model.MsgFunctionModel;
import tr.com.mkk.ksp.core.model.NotificationTemplateModel;
import tr.com.mkk.ksp.ivr.constant.IVRMsgFunctionConstants;
import tr.com.mkk.ksp.notification.orm.Notification;
import tr.com.mkk.ksp.notification.orm.NotificationSimpleTemplate;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.IVRIntegration)
public class IVRService {

	public static SP generateReport(SP spIn) throws KSPException {
		try {

			NotificationSimpleTemplate template = new NotificationTemplateModel().findNotificationTemplateByTemplateCode(KSPConstants.IVR_TEMPLATE_PREFIX + spIn.getAsString("PURPOSE"));

			if (template != null) {

				for (String lang : KSPConstants.LANGS.split(",")) {

					SP dataSP = new SP(spIn);

					SP dataAllSP = addLangParams(lang, dataSP);
					dataAllSP.put("LANG", lang);
					String fileContent = dataAllSP.fillTemplate(template);

					if (fileContent != null) {

						String fileName = new MKKDateTime(true).toDateString() + KSPConstants.SEP + spIn.getAsString("PURPOSE") + KSPConstants.SEP + spIn.getAsString("MESSAGE_ID") + KSPConstants.SEP
								+ lang
								+ KSPConstants.REPORT_EXT;

						FileUtil.writeTextToFile(fileName, fileContent, null);
						FtpUtil.copyTempFileToFTP(FtpParams.FTP_HOST_WEB_FILESERVER, fileName);
					}
				}
				spIn.put("RUN_DESC", "report " + spIn.getAsString("PURPOSE") + " created sucessfully.");
				spIn.put("IVR_REFERENCE", spIn.getAsString("MESSAGE_ID"));
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spIn;
	}

	public static String fillTemplate(SP dataSP, String templateName) throws KSPException {
		NotificationSimpleTemplate notifTemplate = new NotificationTemplateModel().findNotificationTemplateByTemplateCode(templateName);
		return dataSP.fillTemplate(notifTemplate);
	}

	public static SP addLangParams(String lang, SP paramSP) throws KSPException, IOException {

		NotificationSimpleTemplate template = new NotificationTemplateModel().findNotificationTemplateByTemplateCode(KSPConstants.IVR_TEMPLATE_PREFIX + lang);
		
		Properties props = new Properties();
		props.load(new ByteArrayInputStream(template.getTemplate().getBytes(KSPConstants.ENCODING_ISO_8859_1)));

		SP propSP = new SP().putAll(props);
		return paramSP.putAll(propSP);
	}

	@RemoteService
	@MksService(serviceName = MksServiceEnum.IVR_SEND_NOTIFICATION)
	public static SP sendNotifReport(SP spIn) throws KSPException {
		SP spOut = new SP();
		String errorOid = "";
		String error = "";
		try {

			Session session = HibernateUtil.getSession();
			String report = spIn.getAsString("PURPOSE");

			if (spIn.existsAndNotEmpty("XML")) {
				spIn.put("LANG", getXmlValueFromTag(spIn.getAsString("XML"), "Lang"));
				spIn.put("REGISTRY_NO", getXmlValueFromTag(spIn.getAsString("XML"), "RegistryNo"));
				spIn.put("IVR_REFERENCE", getXmlValueFromTag(spIn.getAsString("XML"), "IvrReference"));
				spIn.remove("XML");
			}

			String lang = spIn.existsAndNotBlank("LANG") ? spIn.getAsString("LANG") : KSPConstants.LANGS.split(",")[0];
			String format = spIn.existsKey("REPORT_FORMAT") ? spIn.getAsString("REPORT_FORMAT") : KSPConstants.REPORT_FORMAT_EMAIL;

			SP spAdres = new SP();
			spAdres.put("REGISTRY_NO", spIn.getAsString("REGISTRY_NO"));
			spAdres.setServiceName(MksServiceEnum.ACCOUNT_GET_INV_WEB_ADDRESS_BY_IVR);
			spAdres = ServiceExecuter.execute(spAdres);

			if (spAdres.existsKey("EMAIL1"))
				spOut.put("EMAIL", spAdres.getAsString("EMAIL1"));
			else
				spOut.put("EMAIL", "");

			if (spAdres.existsKey("FAX"))
				spOut.put("FAX", spAdres.getAsString("FAX"));
			else
				spOut.put("FAX", "");

			spIn.put("REPORT_FORMAT", format);

			if (!spIn.existsKey("MSG_FUNCTION_OID")) {
				MsgFunction mf = new MsgFunctionModel().findByMsgFunction(IVRMsgFunctionConstants.PURPOSE_IVR_SEND_NOTIFICATION);
				spIn.put("MSG_FUNCTION_OID", mf.getObjid());
			}

			ErrorCode ec = new ErrorCodeModel().findByErrorCode(ErrorConstants._0000_errorCode);

			spIn.put("TYPE", spIn.existsKey("TYPE") ? spIn.getAsString("TYPE") : KSPConstants.BILDIRIM);
			spIn.put("MSG_CHANNEL", BaseConstants.CHANNEL_IVR);
			Notification notification = new Notification();
			notification.setMsgFunctionOid(spIn.getAsString("MSG_FUNCTION_OID"));
			notification.setErrorCodeOid(ec.getObjid());
			notification.setMsgIdOid(spIn.existsKey("MESSAGE_OID") ? spIn.getAsString("MESSAGE_OID") : "0");
			notification.setMsgSeqNo("1");
			notification.setSenderReference(spIn.existsKey("SENDER_REFERENCE") ? spIn.getAsString("SENDER_REFERENCE") : "");
			notification.setServiceParam(HibernateUtil.stringToClob(spIn.convertSPToXml()));
			notification.setNotifCreationDate(new MKKDateTime(true).toDateString());
			notification.setNotifRefNo(new BigDecimal(HibernateUtil.sequenceGenerator("SEQ_NOTIFICATIONS_REFNO")));
			notification.setOperation(KSPConstants.EVET);
			session.save(notification);
			session.flush();

			String fileName = "";

			if (spIn.existsAndNotBlank("IVR_REFERENCE"))
				fileName = new MKKDateTime(true).toDateString() + KSPConstants.SEP + report + KSPConstants.SEP + spIn.getAsString("IVR_REFERENCE") + KSPConstants.SEP + lang
						+ KSPConstants.REPORT_EXT;
			else

				fileName = new MKKDateTime(true).toDateString() + KSPConstants.SEP + report + KSPConstants.SEP + lang + KSPConstants.REPORT_EXT;

			File attachFile = FtpUtil.getUniqueFileFromFTP(FtpParams.FTP_HOST_WEB_FILESERVER, fileName, null, false);
			
			byte[] bytes = Files.readAllBytes(attachFile.toPath());
			String content = new String(bytes, Charset.forName("windows-1254"));
			String base64Result = Base64.getEncoder().encodeToString(content.getBytes(StandardCharsets.UTF_8));

			spOut.put("FILE", base64Result);
			
			if (spIn.existsAndNotBlank("IVR_REFERENCE"))
				spOut.put("IVR_REFERENCE", spIn.getAsString("IVR_REFERENCE"));

			MkkLogger.log(MkkLevel.INFO, (format.equals(KSPConstants.REPORT_FORMAT_EMAIL) ? "Email " : "Fax ") + "fileName: " + fileName + " successed.");
		}
		catch (Exception e) {
			error = e.getMessage();
			if (e instanceof KSPException) {
				errorOid = new ErrorCodeModel().findByErrorCode(((KSPException) e).getCode()).getObjid();
			}
			else {
				errorOid = new ErrorCodeModel().findByErrorCode(ErrorConstants.SYS0_errorCode).getObjid();
			}
			ExceptionHandler.throwException(e);
		}
		finally {
			if (!error.equals("")) {
				try {
					spIn.put("ERROR_OID", errorOid);
					spIn.put("ERROR_DESC", error);
					spIn.setServiceName(MksServiceEnum.IVR_SEND_ERROR_NOTIFICATION);
					ServiceExecuter.executeInNewTx(spIn);
				}
				catch (Exception e) {
					MkkLogger.log(MkkLevel.ERROR, "SERVICE_IVR_SEND_REPORT error: " + e.getMessage() + " actual error: " + error);
				}
			}
		}
		return spOut;
	}

	@MksService(serviceName = MksServiceEnum.IVR_SEND_ERROR_NOTIFICATION)
	public SP sendErrorNotif(SP spIn) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			Notification notification = new Notification();
			notification.setMsgFunctionOid(spIn.getAsString("MSG_FUNCTION_OID"));
			notification.setErrorCodeOid(spIn.getAsString("ERROR_OID"));
			notification.setMsgIdOid(spIn.existsKey("MESSAGE_OID") ? spIn.getAsString("MESSAGE_OID") : "0");
			notification.setMsgSeqNo("1");
			notification.setSenderReference(spIn.existsKey("SENDER_REFERENCE") ? spIn.getAsString("SENDER_REFERENCE") : "");
			notification.setServiceParam(HibernateUtil.stringToClob(spIn.convertSPToXml()));
			notification.setNotifCreationDate(new MKKDateTime(true).toDateString());
			notification.setNotifRefNo(new BigDecimal(HibernateUtil.sequenceGenerator("SEQ_NOTIFICATIONS_REFNO")));
			notification.setOperation(KSPConstants.HAYIR);
			session.save(notification);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spIn;
	}

	public static SP sendReport(SP spIn) throws KSPException {
		spIn.remove("MSG_FUNCTION_OID");
		return sendNotifReport(spIn);
	}

	public static String getXmlValueFromTag(String xml, String tag) {

		String regexCode = "<.*:?" + tag + ">(.*)</.*:?" + tag + ">";

		Pattern pattern = Pattern.compile(regexCode);
		Matcher matcher = pattern.matcher(xml);

		if (matcher.find()) {
			return StringUtils.trim(matcher.group(1));
		}
		return "";
	}

	public static boolean hasXmlTag(String xml, String tag) {

		String regexCode = "<.*:?" + tag + ">(.*)</.*:?" + tag + ">";

		Pattern pattern = Pattern.compile(regexCode);
		Matcher matcher = pattern.matcher(xml);

		if (matcher.find()) {
			return true;
		}
		return false;
	}

}
