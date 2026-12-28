package tr.com.mkk.ksp.accesscontrol.presentation.aurora;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.accesscontrol.internal.AccessControlConstants;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.BaseConstants;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;

public class YT51AU extends AuroraScreenUI {

	/**
	 * Aurora Service Name : MKK_YT51_GET_INVESTOR_PASSWORD_STATUS
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_YT51_GET_INVESTOR_PASSWORD_STATUS, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_YT51_GET_INVESTOR_PASSWORD_STATUS)
 public static CSBag getInvestorPasswordStatus(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		try {
			String registryNo = inBag.get("REGISTRY_NO").toString();

			SP passwordStatusSP = new SP();
			passwordStatusSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_INVESTOR_PASSWORD_STATUS);
			passwordStatusSP.put("REGISTRY_NO", registryNo);
			passwordStatusSP.put("MSG_CHANNEL", BaseConstants.CHANNEL_SCREEN);
			passwordStatusSP = ServiceExecuter.execute(passwordStatusSP);

			outBag.put("FULL_NAME", passwordStatusSP.getAsString("FULL_NAME"));
			outBag.put("PASSWORD_STATUS", passwordStatusSP.getAsStringNotFound("PASSWORD_STATUS"));
			outBag.put("BLOCKAGE_DATE", passwordStatusSP.getAsStringNotFound("BLOCKAGE_DATE"));
			outBag.put("FAILED_LOGIN_TRIAL", passwordStatusSP.getAsStringNotFound("FAILED_LOGIN_TRIAL"));

			String registryNoOid = passwordStatusSP.getAsString("REGISTRY_NO_OID");

			SP loginLogSP = new SP();
			loginLogSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_INVESTOR_LOGIN_LOGS);
			loginLogSP.put("REGISTRY_NO_OID", registryNoOid);
			loginLogSP.put("START_DATE", MKKDateTimeUtil.addDays(-30).toDateString()); // Last 30 days
			loginLogSP.put("END_DATE", new MKKDateTime(true).toDateString());
			loginLogSP = ServiceExecuter.execute(loginLogSP);

			for (int i = 0; i < loginLogSP.getSize("TABLE"); i++) {
				outBag.put("LOG_TABLE", i, "MERNIS", loginLogSP.getAsString("TABLE",i,"MERNIS"));
				outBag.put("LOG_TABLE", i, "LOGIN_DATE", loginLogSP.getAsString("TABLE", i, "LOGIN_DATE"));
				outBag.put("LOG_TABLE", i, "LOGIN_STATUS", loginLogSP.getAsString("TABLE", i, "LOGIN_STATUS"));
				outBag.put("LOG_TABLE", i, "LOGIN_STATUS_DESC", loginLogSP.getAsString("TABLE", i, "LOGIN_STATUS_DESC"));
				outBag.put("LOG_TABLE", i, "FAILED_LOGIN_TRIAL", loginLogSP.getAsString("TABLE", i, "FAILED_LOGIN_TRIAL"));
				outBag.put("LOG_TABLE", i, "CHANNEL", loginLogSP.getAsString("TABLE", i, "CHANNEL"));
				outBag.put("LOG_TABLE", i, "LOGIN_IP", loginLogSP.getAsString("TABLE", i, "LOGIN_IP"));
				outBag.put("LOG_TABLE", i, "KFS_LOGIN", loginLogSP.getAsString("TABLE", i, "KFS_LOGIN"));
				outBag.put("LOG_TABLE", i, "EDEVLET_LOGIN", loginLogSP.getAsString("TABLE", i, "EDEVLET_LOGIN"));
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * Aurora Service Name : MKK_YT51_UPDATE_INVESTOR_PASSWORD_STATUS
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_YT51_UPDATE_INVESTOR_PASSWORD_STATUS)
 public static CSBag updateInvestorPasswordStatus(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		try {
			if (StringUtils.isBlank(inBag.get("REGISTRY_NO").toString()))
				throw new KSPException(ErrorConstants.Y017_errorCode, "Yatırımcı sicil no'su tanımlı olmalıdır.");

			SP messageSP = createMessage(inBag, KSPConstants.YETKI, AccessControlConstants.PURPOSE_UPDATE_INVESTOR_PASSWORD_STATUS);

			if (!messageSP.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_USER_TYPE).equals(KSPConstants.MKK_KULLANICISI))
				throw new KSPException(ErrorConstants.YT008_errorCode, "Mesajı gönderen MKK kullanıcısı olmalıdır");

			SP serviceSP = new SP();
			serviceSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_UPDATE_INVESTOR_PASSWORD_STATUS);
			serviceSP.put("REGISTRY_NO", inBag.get("REGISTRY_NO").toString());
			serviceSP.put("PASSWORD_STATUS", inBag.get("PASSWORD_STATUS").toString());
			serviceSP.put(KSPConstants.MESSAGE_PARAM_MESSAGE_OID, messageSP.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID));
			ServiceExecuter.execute(serviceSP);

			createSuccessScreenMessage(outBag, messageSP.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_ID));
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}
}