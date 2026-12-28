package tr.com.mkk.ksp.management;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OUTGOING_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SMS_MESSAGE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_USER_INFO_OID;

import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.management.internal.ManagementConstants;
import tr.com.mkk.ksp.management.internal.ManagementUtil;
import tr.com.mkk.ksp.management.orm.ControlMKKSmsLogs;
import tr.com.mkk.ksp.management.orm.ControlUserInfo;

@Component(name = MksComponent.Management)
public class MKKSmsSender {

	private MKKSmsSender() {}

	public static SP processFreeMKKSmsSend(SP spin) throws KSPException {
		SP spout = new SP();
		Session session = null;
		StringBuilder resultBuilder = new StringBuilder();
		try {
			session = HibernateUtil.getSession();
			String referenceNo;

			SP messageSP = new SP();
			SP serviceSP = new SP();

			for (int i = 0; i < spin.getSize("USR_LIST"); i++) {
				ControlUserInfo cui = ManagementUtil.getUserInfoByInfo(spin.getAsString("USR_LIST", i, "INFO"));
				if (cui.getEnabled().equals("1")) {
					if (!spin.getAsString("SMS_TEXT").equals("")) {
						messageSP.put("CHANNEL", ManagementConstants.CHANNEL_SMS);
						messageSP.put("TO_ADDRESS", cui.getSmsNo());
						messageSP.put("EMAIL_SUBJECT", "Parola Hatalı Girişi");
						messageSP.put("SUBJECT", KSPConstants.NOTIF_SUBJECT_DUYURU);
						messageSP.put("MESSAGE", spin.getAsString("SMS_TEXT"));
						messageSP.put("SYNC_SEND", true);
						messageSP.setServiceName(MksServiceEnum.MKK_SEND_MESSAGE);
						messageSP = ServiceExecuter.execute(messageSP);

						referenceNo = messageSP.getAsString("OUTGOING_OID");

						resultBuilder.append("Gönderilen : ");
						resultBuilder.append(cui.getUserInfo());
						resultBuilder.append("\nSms mesajınız gönderilmiştir.");

						serviceSP.put(PARAM_KEY_USER_INFO_OID, cui.getObjid());
						serviceSP.put(PARAM_KEY_SMS_MESSAGE, spin.getAsString("SMS_TEXT"));
						serviceSP.put(PARAM_KEY_OUTGOING_OID, referenceNo);
						serviceSP.setServiceName(MksServiceEnum.CREATE_CONTROL_MKK_SMS_LOG);
						ServiceExecuter.executeInNewTx(serviceSP);
					}
				}
				else {
					resultBuilder.append("Gönderilen : ");
					resultBuilder.append(cui.getUserInfo());
					resultBuilder.append("\n    Gönderilenin durumu inaktif olduğundan mesaj gönderilmedi.\n");
				}
			}

			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		spout.put("RESULT_MESSAGE", resultBuilder.toString());
		return spout;
	}

	@MksService(serviceName = MksServiceEnum.CREATE_CONTROL_MKK_SMS_LOG)
	public static SP createControlMkkSmsLogs(SP inSP) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			ControlMKKSmsLogs cmsl = new ControlMKKSmsLogs();

			cmsl.setUserInfoOid(inSP.getAsString(PARAM_KEY_USER_INFO_OID));
			cmsl.setSendDate(new MKKDateTime().getDateTime());
			cmsl.setSmsMessage(inSP.getAsString(PARAM_KEY_SMS_MESSAGE));
			cmsl.setOutgoingOid(inSP.getAsString(PARAM_KEY_OUTGOING_OID));

			session.save(cmsl);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}
}