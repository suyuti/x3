package tr.com.mkk.ksp.notification.presentation.aurora;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.notification.internal.BSConstants;

/**
 * 
 * Yatırımcılara gönderilecek duyuruların mail ve sms ler için mks ekranlarından girişin yapılması. 
 * Ekrandan yapılacak bu giriş sonrası iletişim bilgilerinin ulak tarafına gönderilmesi ve burada tetiklenmesi sağlanmankta. 
 * Bu duyurunun MKS tarafında girilmesindeki amaç bu duyuruyu kimin girdiğinin bilgisinin elimizde olmasının istenmesi.
 * 
 * @author : G.GUNAY
 * @version 1.0
 * 
 * Date : 18.02.2020
 * 
 */
public class BS120AU extends AuroraScreenUI {
	
	/**
	 * Service Name : NOTIFICATION_SEND_INVESTOR_ANNOUNCEMENT_TO_ULAK
	 * 
	 * Ulak tarafına iletilmesi için yatırımcının Email, Telefon bilgilerini ve bildirim için hangi kanaldan(Email | SMS) olacağı bilgisi iletilir.
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.NOTIFICATION_SEND_INVESTOR_ANNOUNCEMENT_TO_ULAK)
 public static CSBag sendInvestorAnnouncementToULAK(CSBag inBag) throws CSException {
		
		CSBag outBag = new CSBag();
		
		try {
			if(StringUtils.isEmpty(inBag.get("IS_SMS").toString()) && StringUtils.isEmpty(inBag.get("IS_EMAIL").toString())){
				ExceptionHandler.throwCSException("Yatırımcılar için iletişim tipi bulunamadı.");
			}
			
			SP resultMessageSP = createMessage(inBag, KSPConstants.BILDIRIM, BSConstants.PURPOSE_SEND_INVESTOR_ANNOUNCEMENT_TO_ULAK);
			
			SP serviceSP = new SP();
			
			serviceSP.setServiceName(MksServiceEnum.NOTIFICATION_SEND_INVESTOR_ANNOUNCEMENT_TO_ULAK);
			
			serviceSP.put("ANNOUNCEMENT_NO", inBag.get("ANNOUNCEMENT_NO").toString());
			serviceSP.put("ANNOUNCEMENT_DATE", inBag.get("ANNOUNCEMENT_DATE").toString());
			serviceSP.put("SUBJECT", inBag.get("SUBJECT").toString());
			serviceSP.put("IS_SMS", inBag.get("IS_SMS").toString());
			serviceSP.put("IS_EMAIL", inBag.get("IS_EMAIL").toString());
			serviceSP.put("MESSAGE_CONTENT", inBag.get("MESSAGE_CONTENT").toString());
			serviceSP.put("USER_NAME", CSSession.getSession().getSessionParameter("CORE_FULLNAME").toString());
			
			ServiceExecuter.execute(serviceSP);
			createSuccessScreenMessage(outBag, resultMessageSP.getAsString("MESSAGE_ID"));

		}catch(Exception e) {
			handleException(e);
		}
		
		return outBag;
	}

}
