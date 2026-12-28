package tr.com.mkk.ksp.common;

import java.util.ArrayList;
import java.util.Base64;
import java.util.Properties;

import javax.activation.DataHandler;
import javax.activation.DataSource;
import javax.mail.Authenticator;
import javax.mail.BodyPart;
import javax.mail.Message;
import javax.mail.MessagingException;
import javax.mail.Multipart;
import javax.mail.PasswordAuthentication;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeBodyPart;
import javax.mail.internet.MimeMessage;
import javax.mail.internet.MimeMultipart;
import javax.mail.util.ByteArrayDataSource;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.conf.ConfigurationFacade;
import tr.com.mkk.ksp.core.conf.bean.SmtpConf;
import tr.com.mkk.ksp.core.constants.BaseErrorConstants;
import tr.com.mkk.ksp.notification.orm.NotificationSimpleTemplate.TemplateRendererType;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * 
 * @author osenkal
 * 
 *         Some SMTP servers require a username and password authentication
 *         before you can use their Server for Sending mail. This is most common
 *         with couple of ISP's who provide SMTP Address to Send Mail. This
 *         Program gives any example on how to do SMTP Authentication(User and
 *         Password verification)
 * 
 *         To use this program, change values for the following three constants,
 *         SMTP_HOST_NAME -- Has your SMTP Host Name SMTP_AUTH_USER -- Has your
 *         SMTP Authentication UserName SMTP_AUTH_PWD -- Has your SMTP
 *         Authentication Password
 * 
 *         Next change values for fields emailMsgTxt -- Message Text for the
 *         Email emailSubjectTxt -- Subject for email emailFromAddress -- Email
 *         Address whose name will appears as "from" address
 * 
 *         Next change value for "emailList". This String array has List of all
 *         Email Addresses to Email Email needs to be sent to.
 * 
 *         Next to run the program, execute it as follows,
 *         SendMailUsingAuthentication authProg = new
 *         SendMailUsingAuthentication();
 */
public class MailUtil {
	private String fromAdress;
	private String mimeType = "text/plain; charset=utf-8";
	private String mimeTypeHtml = "text/html; charset=utf-8";

	private String dataSourceType = "application/octet-stream";
	private Message.RecipientType toType = Message.RecipientType.TO;
	private boolean sendFlag = true;
	private String SMTP_HOST_NAME;
	private String smtpAuth;
	private String username;
	private String password;
	private static Session mailSession;

	public MailUtil() {
		MkkLogger.log(MkkLevel.INFO, "Getting smtp configuration...");
		SmtpConf smtpConf = ConfigurationFacade.getInstance().getSmtpConf();
		MkkLogger.log(MkkLevel.INFO, "smtp configuration... : " + smtpConf.toString());
		SMTP_HOST_NAME = smtpConf.getHost();
		smtpAuth = "" + smtpConf.isAuth();
		username = smtpConf.getUserName();
		password = smtpConf.getPassword();
		fromAdress = smtpConf.getFromAddress();
		sendFlag = smtpConf.isSendFlag();
	}

	/**
	 * 
	 * E-mail gönderme işlemini yapan metot.
	 * 
	 * @param recipients
	 * @param subject
	 * @param message
	 * @param from
	 * @throws MessagingException
	 */
	public void postMail(String recipients[], String subject, String message, TemplateRendererType rendereType) throws MessagingException {
		Session session = getMailSession();

		// create a message
		MimeMessage msg = new MimeMessage(session);

		// set the from and to address
		InternetAddress addressFrom = new InternetAddress(fromAdress);
		msg.setFrom(addressFrom);

		ArrayList addressToList = new ArrayList();
		for (int i = 0; i < recipients.length; i++) {
			if (StringUtils.isNotEmpty(recipients[i]))
				addressToList.add(new InternetAddress(recipients[i]));
		}
		InternetAddress[] addressTo = new InternetAddress[addressToList.size()];
		addressTo = (InternetAddress[]) addressToList.toArray(addressTo);

		msg.setRecipients(toType, addressTo);

		// Setting the Subject and Content Type
		msg.setSubject(subject, KSPConstants.ENCODING_UTF8);

		msg.setContent(message, (rendereType == TemplateRendererType.FREE_MARKER) ? mimeTypeHtml : mimeType);

		MkkLogger.log(MkkLevel.INFO, "trying to send message...subject:" + subject);
		MkkLogger.log(MkkLevel.INFO, "trying to send message...host:" + SMTP_HOST_NAME);

		if (sendFlag) {
			Transport.send(msg);
			MkkLogger.log(MkkLevel.INFO, "message has been sent successfully...");
		}
		else {
			MkkLogger.log(MkkLevel.INFO, "message has not been sent because of the sendFlag configuration-property is false");
			throw new MessagingException(BaseErrorConstants.BS024_errorCode); /**
																			 * sendFlag
																			 * false
																			 */
		}
	}

	/**
	 * 
	 * E-mail gönderme işlemini yapan metot.
	 * 
	 * @param recipients
	 * @param subject
	 * @param message
	 * @param from
	 * @throws MessagingException
	 * @throws KSPException
	 */
	public void postMail(String recipients[], String subject, String message, SP attachFileSP, TemplateRendererType rendereType)
			throws MessagingException, KSPException {
		Session session = getMailSession();

		// create a message
		MimeMessage msg = new MimeMessage(session);

		// set the from and to address
		InternetAddress addressFrom = new InternetAddress(fromAdress);
		msg.setFrom(addressFrom);

		ArrayList addressToList = new ArrayList();
		for (int i = 0; i < recipients.length; i++) {
			if (StringUtils.isNotEmpty(recipients[i]))
				addressToList.add(new InternetAddress(recipients[i]));
		}
		InternetAddress[] addressTo = new InternetAddress[addressToList.size()];
		addressTo = (InternetAddress[]) addressToList.toArray(addressTo);

		msg.setRecipients(toType, addressTo);
		msg.setSubject(subject, KSPConstants.ENCODING_UTF8);

		BodyPart messageBodyPart = new MimeBodyPart();

		// Setting the Subject and Content Type
		messageBodyPart.setContent(message, (rendereType == TemplateRendererType.FREE_MARKER) ? mimeTypeHtml : mimeType);

		Multipart multipart = new MimeMultipart();

		multipart.addBodyPart(messageBodyPart);

		String fileName;
		byte[] fileContent;

		for (int i = 0; i < attachFileSP.getSize("ATTACHMENT_LIST"); i++) {
			messageBodyPart = new MimeBodyPart();
			fileName = attachFileSP.getAsString("ATTACHMENT_LIST", i, "FILE_NAME");
			fileContent = Base64.getDecoder().decode(attachFileSP.getAsString("ATTACHMENT_LIST", i, "FILE_CONTENT"));

			DataSource source = new ByteArrayDataSource(fileContent, dataSourceType);
			messageBodyPart.setDataHandler(new DataHandler(source));
			messageBodyPart.setFileName(fileName);
			multipart.addBodyPart(messageBodyPart);
		}

		msg.setContent(multipart);

		MkkLogger.log(MkkLevel.INFO, "trying to send message...subject:" + subject);
		MkkLogger.log(MkkLevel.INFO, "trying to send message...host:" + SMTP_HOST_NAME);

		if (sendFlag) {
			Transport.send(msg);
			MkkLogger.log(MkkLevel.INFO, "message has been sent successfully...");
		}
		else {
			MkkLogger.log(MkkLevel.INFO, "message has not been sent because of the sendFlag configuration-property is false");
			throw new MessagingException(BaseErrorConstants.BS024_errorCode); /**
																			 * sendFlag
																			 * false
																			 */
		}
	}

	/**
	 * @return Returns the fromAdress.
	 */
	public String getFromAdress() {
		return fromAdress;
	}

	/**
	 * @param fromAdress The fromAdress to set.
	 */
	public void setFromAdress(String fromAdress) {
		this.fromAdress = fromAdress;
	}

	/**
	 * @param fromAdress The fromAdress to set.
	 */
	public void setMimeType(String mimeType) {
		this.mimeType = mimeType;
	}

	/**
	 * SimpleAuthenticator is used to do simple authentication when the SMTP
	 * server requires it.
	 */
	private static class SMTPAuthenticator extends javax.mail.Authenticator {
		private String username;
		private String password;

		SMTPAuthenticator(String _username, String _password) {
			username = _username;
			password = _password;
		}

		public PasswordAuthentication getPasswordAuthentication() {
			return new PasswordAuthentication(username, password);
		}

	}

	private synchronized Session getMailSession() {
		if (mailSession == null) {
			Properties props = new Properties();
			props.put("mail.smtp.host", SMTP_HOST_NAME);
			props.put("mail.smtp.auth", smtpAuth);

			Authenticator auth = new SMTPAuthenticator(username, password);
			mailSession = Session.getInstance(props, auth);
			mailSession.setDebug(false);

			MkkLogger.log(MkkLevel.INFO, "Mail session is created. username:" + username + ", password:" + password);
		}

		return mailSession;
	}

	public static void clearMailSession() {
		mailSession = null;
	}

}