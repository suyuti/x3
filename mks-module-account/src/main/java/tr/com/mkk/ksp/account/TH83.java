package tr.com.mkk.ksp.account;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACCOUNT_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CATEGORY_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EMAIL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EMAIL1;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EMAIL_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EMAIL_SUBJECT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INST_CODE_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IVR_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LAST_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MAX_QUERY_COUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_CONTENT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MOBILE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PERIOD;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PHONE_NUMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REFERENCE_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REGISTRY_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RUN_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SECURITY_CLASS_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEND_MESSAGE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SERVICE_PARAM;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SMS_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_STAT_SEND;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TEMPLATE_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TO_ADDRESS;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_PASS_SEND_STAT_M;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_PASS_SEND_STAT_T;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.internal.AccountUtil;
import tr.com.mkk.ksp.account.orm.Account;
import tr.com.mkk.ksp.account.orm.InvRegPasswdReq;
import tr.com.mkk.ksp.account.orm.Investor;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeFormat;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.NotificationTemplateModel;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.ksp.notification.orm.NotificationSimpleTemplate;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * @author merden
 *
 */
@Component(name = MksComponent.Account)
public class TH83 implements KSPConstants, ErrorConstants {

	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.ACCOUNT_INV_PASSWORD_REQ_SEND_SMS)
	public SP processTH83(SP spin) throws KSPException {
		SP outSP = new SP();
		int insertedSMS = 0;
		int insertedEmail = 0;
		String mobile = null;
		String email = null;
		NotificationSimpleTemplate  smsMessageContentTemplate;
		NotificationSimpleTemplate  emailMessageContentTemplate;
		NotificationSimpleTemplate  emailMkkTanitimMessageContentTemplate;		
		String emailSubject = "";
		String emailSubjectMkkTanitim = "";
		try {

			int maxQueryCount = Integer.parseInt(spin.getAsString(PARAM_KEY_MAX_QUERY_COUNT));

			smsMessageContentTemplate   = new NotificationTemplateModel().findNotificationTemplateByTemplateCode("TH83_SICIL_SIFRE_SMS_MESAJ");
			emailMessageContentTemplate = new NotificationTemplateModel().findNotificationTemplateByTemplateCode("TH83_SICIL_SIFRE_EMAIL_CONTENT");
			emailMkkTanitimMessageContentTemplate = new NotificationTemplateModel().findNotificationTemplateByTemplateCode("TH83_MKK_TANITIM_EMAIL_CONTENT");

			emailSubject = CacheUtil.getGeneralParamByKeyCode("TH83_SICIL_SIFRE_EMAIL_SUBJECT", "").getKeyValue();
			emailSubjectMkkTanitim = CacheUtil.getGeneralParamByKeyCode("TH83_MKK_TANITIM_EMAIL_SUBJECT", "").getKeyValue();

			Session session = HibernateUtil.getSession();

			Query<InvRegPasswdReq> query = session.createQuery("select irpr from InvRegPasswdReq irpr where (irpr.PassSendStat=:PassSendStatM and irpr.mobile is null) or (irpr.PassSendStat=:PassSendStatT and irpr.email is null)");
			query.setParameter(QUERY_PARAM_PASS_SEND_STAT_M, STAT_SEND_SMS);
			query.setParameter(QUERY_PARAM_PASS_SEND_STAT_T, STAT_SEND_EMAIL);

			query.setMaxResults(maxQueryCount);
			List<InvRegPasswdReq> list = query.list();
			spin.put(KSPConstants.JOB_QUERY_SIZE, list.size());

			int indexSMS = 0;
			int indexEmail = 0;
			SP bulkSMSMessageSendSP = new SP();
			SP bulkEmailMessageSendSP = new SP();
			bulkSMSMessageSendSP.setServiceName(MksServiceEnum.NOTIFICATION_ULAK_BULK_SEND_ASYNC_SMS);
			bulkEmailMessageSendSP.setServiceName(MksServiceEnum.NOTIFICATION_ULAK_SEND_BULK_ASYNC_EMAIL);	

			InvRegPasswdReq invRegPasswd = null;
			String regNoOid = "";
			SP templateSP = new SP();
			Investor investor;
			Account account;
			String sendMessage;
			String sendMkkTanitimMessage;
			Member member;
			String accNo;
			if (!list.isEmpty()) {
				SP updateInvRegPasswdSP = new SP();
				for (int i = 0; i < list.size(); i++) {
					invRegPasswd = list.get(i);
					
					investor = invRegPasswd.getRegistryNoOid();
					account  = session.get(Account.class, invRegPasswd.getCsdAccIdOid());
					member   = session.get(Member.class,  invRegPasswd.getMbrIdOid().getObjid());
					accNo    = account.getAccsInMbrs().getMbrAccNo();
					
					templateSP.put(PARAM_KEY_REGISTRY_NO, investor.getRegistryNo());
					templateSP.put(PARAM_KEY_LAST_NAME,   StringUtils.trim(investor.getLastName()));
					templateSP.put(PARAM_KEY_DATE,        new MKKDateTime(account.getOpeningDate()).toFormatedString(MKKDateTimeFormat.Date_Slash_Short_Year));
					templateSP.put(PARAM_KEY_IVR_CODE,    invRegPasswd.getMbrIdOid() != null ? invRegPasswd.getMbrIdOid().getIvrCode() : "");
					templateSP.put(PARAM_KEY_MBR_ID,      member.getTitle());
					templateSP.put(PARAM_KEY_ACCOUNT_ID,  accNo.length() <= 2 ? "**" : "*****" + accNo.substring(accNo.length() - 2));

					regNoOid = investor.getObjid();

					updateInvRegPasswdSP.clear();
					updateInvRegPasswdSP.setServiceName(MksServiceEnum.ACCOUNT_UPDATE_INV_REG_PASSWD_REQ);
					updateInvRegPasswdSP.put(PARAM_KEY_OBJID, invRegPasswd.getObjid());
					updateInvRegPasswdSP.put(PARAM_KEY_STAT_SEND, invRegPasswd.getPassSendStat());

					mobile = "";
					email = "";
					try {
						SP addressSP = AccountUtil.getAddressOfInvestor(regNoOid, KSPConstants.ADRES_IRTIBAT);
						
						mobile = addressSP.getAsStringNotFound(PARAM_KEY_MOBILE);
						email = addressSP.getAsStringNotFound(PARAM_KEY_EMAIL1);
					}
					catch (Exception e) {
						MkkLogger.log(MkkLevel.WARN, "TH83 yatırımcı şifre bilgilendirme >> hata aldı,  regNoOid: " + regNoOid, e);
						continue;
					}

					if (StringUtils.equals(invRegPasswd.getPassSendStat(), STAT_SEND_SMS)) {
						updateInvRegPasswdSP.put(PARAM_KEY_MOBILE, mobile);
		
						if (StringUtils.isNotBlank(mobile)) {
							sendMessage = templateSP.fillTemplate(smsMessageContentTemplate);

							bulkSMSMessageSendSP.put(PARAM_KEY_SMS_LIST, indexSMS, PARAM_KEY_PHONE_NUMBER, mobile);
							bulkSMSMessageSendSP.put(PARAM_KEY_SMS_LIST, indexSMS, PARAM_KEY_MESSAGE_CONTENT, sendMessage);
							bulkSMSMessageSendSP.put(PARAM_KEY_SMS_LIST, indexSMS, PARAM_KEY_CATEGORY_CODE, CATEGORY_SIFBAS);
							bulkSMSMessageSendSP.put(PARAM_KEY_SMS_LIST, indexSMS, PARAM_KEY_PERIOD, PERIOD_INSTANT);
							bulkSMSMessageSendSP.put(PARAM_KEY_SMS_LIST, indexSMS, PARAM_KEY_INST_CODE_DESC, "");
							bulkSMSMessageSendSP.put(PARAM_KEY_SMS_LIST, indexSMS, PARAM_KEY_SERVICE_PARAM, sendMessage);
							bulkSMSMessageSendSP.put(PARAM_KEY_SMS_LIST, indexSMS, PARAM_KEY_TEMPLATE_CODE, "TH83");

							updateInvRegPasswdSP.put(PARAM_KEY_SEND_MESSAGE, sendMessage);
							updateInvRegPasswdSP.put(PARAM_KEY_SECURITY_CLASS_CODE, KSPConstants.SECURITY_CLASS_CODE_SMS);

							insertedSMS++;
							indexSMS++;
							
							boolean isDomesticReal = StringUtils.equals(investor.getGercekTuzel(), KSPConstants.KIMLIK_GERCEK) && StringUtils.equals(investor.getForeignFlg(), KSPConstants.UYRUK_YERLI);
							if (isDomesticReal) {
								sendMkkTanitimMessage = templateSP.fillTemplate(emailMkkTanitimMessageContentTemplate);
								
								if (StringUtils.isNotBlank(email)) {
									bulkEmailMessageSendSP.putAll(mkkPromotionSP(indexEmail,email,emailSubjectMkkTanitim,sendMkkTanitimMessage));
									indexEmail++;
									insertedEmail++;
								}
								else {
									MkkLogger.log(MkkLevel.WARN, "TH83 yatırımcı email bilgisi boş >> regNoOid: " + regNoOid);
								}
							}
						}
					}
					else {
						updateInvRegPasswdSP.put(PARAM_KEY_EMAIL, email);
						
						if (StringUtils.isNotBlank(email)) {
							sendMessage = templateSP.fillTemplate(emailMessageContentTemplate);
							sendMkkTanitimMessage = templateSP.fillTemplate(emailMkkTanitimMessageContentTemplate);
							
							bulkEmailMessageSendSP.put(PARAM_KEY_EMAIL_LIST, indexEmail, PARAM_KEY_TO_ADDRESS, email);
							bulkEmailMessageSendSP.put(PARAM_KEY_EMAIL_LIST, indexEmail, PARAM_KEY_EMAIL_SUBJECT, emailSubject);
							bulkEmailMessageSendSP.put(PARAM_KEY_EMAIL_LIST, indexEmail, PARAM_KEY_CATEGORY_CODE, CATEGORY_SIFBASE);
							bulkEmailMessageSendSP.put(PARAM_KEY_EMAIL_LIST, indexEmail, PARAM_KEY_PERIOD, PERIOD_INSTANT);
							bulkEmailMessageSendSP.put(PARAM_KEY_EMAIL_LIST, indexEmail, PARAM_KEY_INST_CODE_DESC, "");
							bulkEmailMessageSendSP.put(PARAM_KEY_EMAIL_LIST, indexEmail, PARAM_KEY_MESSAGE_CONTENT, sendMessage);
							indexEmail++;
							insertedEmail++;
							
							bulkEmailMessageSendSP.putAll(mkkPromotionSP(indexEmail,email,emailSubjectMkkTanitim,sendMkkTanitimMessage));
							indexEmail++;
							insertedEmail++;
							
							updateInvRegPasswdSP.put(PARAM_KEY_SEND_MESSAGE, sendMessage);
							updateInvRegPasswdSP.put(PARAM_KEY_SECURITY_CLASS_CODE, KSPConstants.SECURITY_CLASS_CODE_EMAIL);
						}
					}
					ServiceExecuter.execute(updateInvRegPasswdSP);
				}
			}

			String referenceSmsNo = "";
			String referenceEmailNo = "";
			String runDesc = "";
			
			if (insertedSMS > 0) {
				SP sendSmsResponse = ServiceExecuter.execute(bulkSMSMessageSendSP);
				referenceSmsNo = sendSmsResponse.getAsString(PARAM_KEY_REFERENCE_NO);
				runDesc += " Gönderilen SMS Sayısı:" + insertedSMS + " Sms referansı : " + referenceSmsNo;
			}

			if (insertedEmail > 0) {
				SP sendEmailResponse = ServiceExecuter.execute(bulkEmailMessageSendSP);
				referenceEmailNo = sendEmailResponse.getAsString(PARAM_KEY_REFERENCE_NO);
				runDesc += " Gönderilen EMAIL Sayısı:" + insertedEmail + " Email referansı : " + referenceEmailNo;
			}
			
			outSP.put(PARAM_KEY_RUN_DESC, "Görev başarılı şekilde gerçekleştirildi." +runDesc);
			MkkLogger.log(MkkLevel.INFO, "TH83 Görevi başarılı şekilde gerçekleştirildi. Gönderilen EMAIL Sayısı: " + insertedEmail + " Email referansı : " + referenceEmailNo + " Gönderilen SMS Sayısı: " + insertedSMS + " SMS referansı : " + referenceSmsNo);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return outSP;
	}

	private SP mkkPromotionSP(int indexEmail, String email, String emailSubjectMkkTanitim, String sendMkkTanitimMessage) {
		SP mkkPromotionEmailMessageSendSP = new SP();	
		
		mkkPromotionEmailMessageSendSP.put(PARAM_KEY_EMAIL_LIST, indexEmail, PARAM_KEY_TO_ADDRESS,      email);
		mkkPromotionEmailMessageSendSP.put(PARAM_KEY_EMAIL_LIST, indexEmail, PARAM_KEY_EMAIL_SUBJECT,   emailSubjectMkkTanitim);
		mkkPromotionEmailMessageSendSP.put(PARAM_KEY_EMAIL_LIST, indexEmail, PARAM_KEY_CATEGORY_CODE,   CATEGORY_MKK_TANITIM);
		mkkPromotionEmailMessageSendSP.put(PARAM_KEY_EMAIL_LIST, indexEmail, PARAM_KEY_PERIOD,          PERIOD_INSTANT);
		mkkPromotionEmailMessageSendSP.put(PARAM_KEY_EMAIL_LIST, indexEmail, PARAM_KEY_INST_CODE_DESC,  "");
		mkkPromotionEmailMessageSendSP.put(PARAM_KEY_EMAIL_LIST, indexEmail, PARAM_KEY_MESSAGE_CONTENT, sendMkkTanitimMessage);
		
		return mkkPromotionEmailMessageSendSP;
	}
	
	@MksService(serviceName = MksServiceEnum.ACCOUNT_UPDATE_INV_REG_PASSWD_REQ)
	public SP updateInvRegPasswd(SP spIn) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			InvRegPasswdReq invRegPasswd = session.get(InvRegPasswdReq.class, spIn.getAsString(PARAM_KEY_OBJID));

			if (StringUtils.equals(spIn.getAsString(PARAM_KEY_STAT_SEND), STAT_SEND_SMS)) {
				if ( spIn.existsAndNotBlank(PARAM_KEY_MOBILE)) {
					
					invRegPasswd.setSendMessage(HibernateUtil.stringToClob(spIn.getAsString(PARAM_KEY_SEND_MESSAGE)));
					invRegPasswd.setPassSendStat(STAT_EVET);
					invRegPasswd.setMobile(spIn.getAsString(PARAM_KEY_MOBILE));
					invRegPasswd.setClassCode(KSPConstants.SECURITY_CLASS_CODE_SMS);
				}
				else
					invRegPasswd.setMobile(MOBIL_YOK);
			}
			else {
				if (spIn.existsAndNotBlank(PARAM_KEY_EMAIL)) {
					
					invRegPasswd.setSendMessage(HibernateUtil.stringToClob(spIn.getAsString(PARAM_KEY_SEND_MESSAGE)));
					invRegPasswd.setPassSendStat(STAT_EVET);
					invRegPasswd.setEmail(spIn.getAsString(PARAM_KEY_EMAIL));
					invRegPasswd.setClassCode(KSPConstants.SECURITY_CLASS_CODE_EMAIL);
				}
				else
					invRegPasswd.setEmail(EMAIL_YOK);
			}

			session.update(invRegPasswd);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}
}