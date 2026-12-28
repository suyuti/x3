package tr.com.mkk.ksp.accesscontrol;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.accesscontrol.internal.AccessControlConstants;
import tr.com.mkk.ksp.accesscontrol.internal.AccessControlUtil;
import tr.com.mkk.ksp.accesscontrol.internal.InvestorAccessControlUtil;
import tr.com.mkk.ksp.accesscontrol.orm.InvestorPasswordInfo;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.enums.InvestorPasswordOpType;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.RemoteService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.AccessControl)
public class YT76 implements KSPConstants, ErrorConstants {
	@RemoteService
	@MksService(serviceName = MksServiceEnum.EYATIRIMCI_UPDATE_INVESTOR_PASSWORD)
	public SP eyatirimciUpdateInvestorPassword(SP spin) throws KSPException {
		try {

			Session session = HibernateUtil.getSession();

			SP messageSP = AccessControlUtil.createMessage(spin, KSPConstants.YETKI, AccessControlConstants.PURPOSE_EYATIRIMCI_UPDATE_INVESTOR_PASSWORD);

			String regNo = spin.getAsString("REGISTRY_NO");
			String pwd = spin.getAsString("PASSWORD");

			validatePwd(pwd);

			SP invSp = ServiceExecuter
					.execute(new SP().setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_REGNO).put("CRI_REG_NO", regNo).put("INV_STAT", HEPSI));

			if (invSp.isEmpty()) {
				throw new KSPException(ErrorConstants.Y123_errorCode, "Sicil Numarası yatırımcı listesinde tanımlı olmalıdır.");
			}

			String opType;
			InvestorPasswordInfo investorPasswordInfo = InvestorAccessControlUtil.getInvestorPasswordInfo(invSp.getAsString("INV_OID"));
			if (investorPasswordInfo == null) {
				throw new KSPException(ErrorConstants.YB18_errorCode, "Yatırımcıya ait şifre bilgisi bulunamamıştır.");
			}

			String hashedPassword = AccessControlUtil.generateSaltedSha512HashBase64(regNo, pwd);

			opType = InvestorPasswordOpType.UPDATE_PASSWORD.getDbValue();
			investorPasswordInfo.setPasswordLastChangeDate(new MKKDateTime().getDateTime());

			investorPasswordInfo.setFailedLoginTrial(0);
			investorPasswordInfo.setPassword(hashedPassword);

			session.saveOrUpdate(investorPasswordInfo);
			session.flush();

			// Add log
			SP passwordLogSP = new SP();
			passwordLogSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_ADD_INVESTOR_PASSWORD_INFO_LOG);
			passwordLogSP.put("REGISTRY_NO_OID", invSp.getAsString("INV_OID"));
			passwordLogSP.put("MESSAGE_OID", messageSP.getAsString("MESSAGE_OID"));
			passwordLogSP.put("OP_TYPE", opType);
			ServiceExecuter.execute(passwordLogSP);

		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
			ExceptionHandler.throwException(e);
		}

		return new SP().put("RESULT", true).put("RESULT_DETAIL", "");

	}

	private static void validatePwd(String pwd) throws KSPException {
		if (StringUtils.isBlank(pwd))
			throw new KSPException("PWD_EMPTY");
		if (pwd.length() != 6)
			throw new KSPException("PWD_LENGTH_INVALID");
		if (!StringUtils.isNumeric(pwd))
			throw new KSPException("PWD_NOT_NUMERIC");
		if (isConsecutive(pwd, 1) || isConsecutive(pwd, -1))
			throw new KSPException("PWD_CONSECUTIVE");
		if (containsRepeatedChar(pwd, 4))
			throw new KSPException("PWD_REPEATED_CHAR");
		if (containsRepeatedSequence(pwd, 3) || containsRepeatedSequence(pwd, 2))
			throw new KSPException("PWD_REPEATED_SEQ");
	}

	private static boolean containsRepeatedChar(String pwd, int minCount) {

		for (int i = 0; i < pwd.length(); i++)
			if (StringUtils.countMatches(pwd, pwd.substring(i, i + 1)) >= minCount)
				return true;
		return false;
	}

	private static boolean isConsecutive(String pwd, int dif) {
		for (int i = 0; i < pwd.length() - 1; i++)
			if (Integer.parseInt(pwd.substring(i + 1, i + 2)) - Integer.parseInt(pwd.substring(i, i + 1)) != dif)
				return false;
		return true;
	}

	private static boolean containsRepeatedSequence(String pwd, int seqLen) {
		String ss = pwd.substring(0, seqLen);
		return StringUtils.countMatches(pwd, ss) == pwd.length() / seqLen;
	}

}