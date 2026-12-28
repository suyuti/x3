package tr.com.mkk.ksp.account;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.internal.AccountConstants;
import tr.com.mkk.ksp.account.internal.AccountUtil;
import tr.com.mkk.ksp.account.orm.InvRegPasswdReq;
import tr.com.mkk.ksp.account.orm.Investor;
import tr.com.mkk.ksp.common.CryptUtil;
import tr.com.mkk.ksp.common.MessageDetailUtil;
import tr.com.mkk.ksp.common.csv.CsvReader;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.orm.Message;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.MemberModel;
import tr.com.mkk.ksp.core.model.NotificationTemplateModel;
import tr.com.mkk.ksp.notification.orm.NotificationSimpleTemplate;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * 
 * @author merden
 */
@Component(name = MksComponent.Account)
public class TH192CSV {

	/**
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.TH192_INVESTOR_PASSWORD_CREATOR)
	public SP processOrderCSV(SP spin) throws KSPException {
		SP outSP = new SP();
		String csvRow = "";
		String rowIndex = "1";
		CsvReader csv = null;
		String messageOid = spin.getAsString("MESSAGE_OID");
		try {
			String csvStr = spin.getAsString("CSV");
			csv = CsvReader.parse(csvStr);
			spin.remove("CSV");
			SP bulkSmsSP = new SP(spin);
			SP bulkEmailSP = new SP(spin);
			String registryNo = "";
			String channel = "";
			int indexSms = 0;
			int indexEmail = 0;
			int indexSend = 0;
			bulkSmsSP.setServiceName(MksServiceEnum.TH192_SMS_CREATOR);
			bulkEmailSP.setServiceName(MksServiceEnum.TH192_EMAIL_CREATOR);
			String emailSubject = CacheUtil.getGeneralParamValue(AccountConstants.TH192_EMAIL_SUBJECT, "EYatırımcı şifreniz");
			String mobile = "", email = "";
			while (csv.readRecord()) {
				csvRow = csv.getRawRecord();
				rowIndex = csv.get(0);
				registryNo = csv.get(1);
				channel = csv.get(2);

				SP invSP = new SP();
				invSP.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_REGNO);
				invSP.put("CRI_REG_NO", registryNo);
				invSP.put("INV_STAT", KSPConstants.HEPSI);
				invSP = ServiceExecuter.execute(invSP);

				if (!invSP.existsAndNotBlank("INV_OID")) {
					MessageDetailUtil.createMessageDetail(messageOid, rowIndex, csvRow, ErrorConstants.Y017_errorCode,false);
					continue;
				}

				try {
					SP addressSP = AccountUtil.getAddressOfInvestor(invSP.getAsString("INV_OID"), KSPConstants.ADRES_WEB);
					mobile = addressSP.getAsStringNotFound("MOBILE");
					email = addressSP.getAsStringNotFound("EMAIL1");
					if ((StringUtils.equals(channel, AccountConstants.SMS_CHANNEL) && StringUtils.isBlank(mobile))
							|| (StringUtils.equals(channel, AccountConstants.EMAIL_CHANNEL) && StringUtils.isBlank(email))) {
						MessageDetailUtil.createMessageDetail(messageOid, rowIndex, csvRow, ErrorConstants.TH036_errorCode, false);
						continue;
					}
				}
				catch (Exception e) {
					MessageDetailUtil.createMessageDetail(messageOid, rowIndex, csvRow, ErrorConstants.TH147_errorCode, false);
					continue;
				}

				if (StringUtils.equals(channel, AccountConstants.SMS_CHANNEL)) {
					bulkSmsSP.put("ORDER_INDEX", rowIndex);
					bulkSmsSP.put("REGISTRY_NO", registryNo);
					bulkSmsSP.put("REGISTRY_NO_OID", invSP.getAsString("INV_OID"));
					bulkSmsSP.put("MOBILE", mobile);
					bulkSmsSP.put("CSV_ROW", csvRow);
					bulkSmsSP.put("INDEX_SMS", indexSms);
					bulkSmsSP = ServiceExecuter.execute(bulkSmsSP);
					indexSms++;
					indexSend++;
				}
				else if (StringUtils.equals(channel, AccountConstants.EMAIL_CHANNEL)) {
					bulkEmailSP.put("ORDER_INDEX", rowIndex);
					bulkEmailSP.put("REGISTRY_NO", registryNo);
					bulkEmailSP.put("REGISTRY_NO_OID", invSP.getAsString("INV_OID"));
					bulkEmailSP.put("EMAIL", email);
					bulkEmailSP.put("CSV_ROW", csvRow);
					bulkEmailSP.put("INDEX_EMAIL", indexEmail);
					bulkEmailSP.put("EMAIL_SUBJECT", emailSubject);
					bulkEmailSP = ServiceExecuter.execute(bulkEmailSP);
					indexEmail++;
					indexSend++;
				}
				else {
					throw new IllegalArgumentException("Uygun kanal bulunamadı.");
				}

				MessageDetailUtil.createMessageDetailWithTx(messageOid, rowIndex, csvRow, null);
			}

			if (indexSms > 0) {
				bulkSmsSP.setServiceName(MksServiceEnum.NOTIFICATION_ULAK_BULK_SEND_ASYNC_SMS);
				String referenceSms = ServiceExecuter.execute(bulkSmsSP).getAsString("REFERENCE_NO");
				MkkLogger.log(MkkLevel.INFO, "Yatırımcı şifreleri [SMS] ile gönderilmek üzere ULAK'a iletildi, REFERENCE: " + referenceSms);
			}

			if (indexEmail > 0) {
				bulkEmailSP.setServiceName(MksServiceEnum.NOTIFICATION_ULAK_SEND_BULK_ASYNC_EMAIL);
				String referenceEmail = ServiceExecuter.execute(bulkEmailSP).getAsString("REFERENCE_NO");
				MkkLogger.log(MkkLevel.INFO, "Yatırımcı şifreleri [EMAIL] ile gönderilmek üzere ULAK'a iletildi, REFERENCE: " + referenceEmail);
			}

			MkkLogger.log(MkkLevel.INFO, "Toplam gönderim adedi: " + indexSend);

			AccountUtil.makeNotification(spin, "1", null, false);
		}
		catch (Exception e) {
			AccountUtil.makeNotification(spin, "1", e, true);
			MessageDetailUtil.createMessageDetailWithNewTrx(messageOid, rowIndex, csvRow, e);
			ExceptionHandler.throwException(e);
		}
		finally {
			if (csv != null) {
				csv.close();
			}
		}
		outSP.put("SONUC", "SUCCESS");
		return outSP;
	}

	protected String createPassInfoAndLog(String registryNo, String registryOid, String mobile, String email, String messageOid) throws KSPException {
		String password = "";
		try {
			Session session = HibernateUtil.getSession();

			password = CryptUtil.generatePassword();

			Investor investor = session.get(Investor.class, registryOid);
			Message message = session.get(Message.class, messageOid);

			// Yeni bir kayıt insert edilir.
			InvRegPasswdReq invRegPasswd = new InvRegPasswdReq();
			invRegPasswd.setMbrIdOid(new MemberModel().findByMbrId(KSPConstants.MKK_CODE));
			invRegPasswd.setMbrUsercodeOid(message.getSdrUsercodeOid());
			invRegPasswd.setPassArrivalStat(KSPConstants.STAT_EVET);
			invRegPasswd.setPassPrintStat(KSPConstants.STAT_EVET);
			invRegPasswd.setPassSendStat(KSPConstants.STAT_EVET);
			invRegPasswd.setClassCode(KSPConstants.SECURITY_CLASS_CODE_TALEP);
			invRegPasswd.setPassArrivalDate(message.getReceivedDate());
			invRegPasswd.setPassPrintDate(message.getReceivedDate());
			invRegPasswd.setPassSendDate(message.getReceivedDate());
			invRegPasswd.setCommCollectStat(KSPConstants.STAT_X);
			invRegPasswd.setCommCollectDate(null);
			invRegPasswd.setRegistryNoOid(investor);
			invRegPasswd.setReqDate(message.getReceivedDate());
			invRegPasswd.setOpStat(KSPConstants.OP_STAT_AKTIF);
			invRegPasswd.setMobile(mobile);
			invRegPasswd.setEmail(email);
			session.save(invRegPasswd);
			session.flush();

			SP createPasswordInfoSP = new SP();
			createPasswordInfoSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_CREATE_OR_UPDATE_INVESTOR_PASSWORD);
			createPasswordInfoSP.put("REGISTRY_NO", registryNo);
			createPasswordInfoSP.put("REGISTRY_NO_OID", registryOid);
			createPasswordInfoSP.put("PASSWORD", password);
			createPasswordInfoSP.put("MESSAGE_OID", messageOid);
			ServiceExecuter.execute(createPasswordInfoSP);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return password;
	}

	@MksService(serviceName = MksServiceEnum.TH192_SMS_CREATOR)
	public SP smsCreator(SP bulkSmsSP) throws KSPException {
		try {
			String registryNo = bulkSmsSP.getAsString("REGISTRY_NO");
			String mobile = bulkSmsSP.getAsString("MOBILE");
			int indexSms = bulkSmsSP.get("INDEX_SMS").toInteger();
			NotificationSimpleTemplate smsTemplate = new NotificationTemplateModel().findNotificationTemplateByTemplateCode(AccountConstants.TH192_SMS_TEMPLATE);

			String password = createPassInfoAndLog(registryNo, bulkSmsSP.getAsString("REGISTRY_NO_OID"), mobile, null, bulkSmsSP.getAsString("MESSAGE_OID"));
			String messageContent = new SP().put("PASSWORD", password).fillTemplate(smsTemplate);
			bulkSmsSP.put("SMS_LIST", indexSms, "PHONE_NUMBER", mobile);
			bulkSmsSP.put("SMS_LIST", indexSms, "MESSAGE_CONTENT", messageContent);
			bulkSmsSP.put("SMS_LIST", indexSms, "CATEGORY_CODE", "SIFBAS");
			bulkSmsSP.put("SMS_LIST", indexSms, "PERIOD", "INSTANT");
			bulkSmsSP.put("SMS_LIST", indexSms, "INST_CODE_DESC", "");
			bulkSmsSP.put("SMS_LIST", indexSms, "SERVICE_PARAM", "");
			bulkSmsSP.put("SMS_LIST", indexSms, "TEMPLATE_CODE", "");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return bulkSmsSP;
	}

	@MksService(serviceName = MksServiceEnum.TH192_EMAIL_CREATOR)
	public SP emailCreator(SP bulkEmailSP) throws KSPException {
		try {
			String registryNo = bulkEmailSP.getAsString("REGISTRY_NO");
			String email = bulkEmailSP.getAsString("EMAIL");
			int indexEmail = bulkEmailSP.get("INDEX_EMAIL").toInteger();
			String emailSubject = bulkEmailSP.getAsString("EMAIL_SUBJECT");
			NotificationSimpleTemplate emailTemplate = new NotificationTemplateModel().findNotificationTemplateByTemplateCode(AccountConstants.TH192_EMAIL_TEMPLATE);

			String password = createPassInfoAndLog(registryNo, bulkEmailSP.getAsString("REGISTRY_NO_OID"), null, email, bulkEmailSP.getAsString("MESSAGE_OID"));
			String messageContent = new SP().put("PASSWORD", password).fillTemplate(emailTemplate);
			bulkEmailSP.put("EMAIL_LIST", indexEmail, "TO_ADDRESS", email);
			bulkEmailSP.put("EMAIL_LIST", indexEmail, "MESSAGE_CONTENT", messageContent);
			bulkEmailSP.put("EMAIL_LIST", indexEmail, "CATEGORY_CODE", "SIFBASE");
			bulkEmailSP.put("EMAIL_LIST", indexEmail, "PERIOD", "INSTANT");
			bulkEmailSP.put("EMAIL_LIST", indexEmail, "INST_CODE_DESC", "");
			bulkEmailSP.put("EMAIL_LIST", indexEmail, "EMAIL_SUBJECT", emailSubject);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return bulkEmailSP;
	}

}