package tr.com.mkk.ksp.ohsp;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.ohsp.internal.OhspConstants;
import tr.com.mkk.ksp.ohsp.internal.OhspUtil;

/**
 * Ödünç talep kontrolü
 * 
 * @author vdogan
 *
 */
@Component(name = MksComponent.OHSP)
public class OD14 {

	@MksService(serviceName = MksServiceEnum.PRE_OFFER_CONTROL_OD, validatorMethod = "validator_OD")
	public SP processOrder_CONTROL_OD(SP orderSP) throws KSPException {

		try {

			SP tvsMemberSP = new SP();
			tvsMemberSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			tvsMemberSP.put("MBR_TYPE_CODE", KSPConstants.TAKAS);
			tvsMemberSP = ServiceExecuter.execute(tvsMemberSP);

			SP privilage = new SP();
			privilage.put("USER_CODE", orderSP.getAsString(OhspConstants.MESSAGE_SENDER_USER));
			privilage.put("MSG_TYPE", orderSP.getAsString(OhspConstants.MESSAGE_TYPE_CODE));
			privilage.put("MSG_PURPOSE", orderSP.getAsString(OhspConstants.MESSAGE_PURPOSE));
			privilage.put("MBR_ID", tvsMemberSP.get("MBR_ID").toString());

			OhspUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(privilage);

			MKKDateTime valueDate = new MKKDateTime(orderSP.getAsString(OhspConstants.OHSP_VALUE_DATE));

			if (MKKDateTimeUtil.isAfterDate(new MKKDateTime(true), valueDate))
				throw new KSPException(ErrorConstants.OD10_errorCode,
						" Valör tarihi :" + valueDate.toString() + " güncel tarihten büyük yada eşit olmalıdır.");

			SP securitySP = new SP();
			securitySP.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_ISIN_MIC);
			securitySP.put("ISIN", orderSP.getAsString(OhspConstants.OHSP_ISIN));
			securitySP.put("MIC", orderSP.getAsString(OhspConstants.OHSP_MIC));
			securitySP.put("USER_TYPE", orderSP.getAsString(OhspConstants.MESSAGE_SENDER_USER_TYPE));
			securitySP.put("MSG_TYPE", orderSP.getAsString(OhspConstants.MESSAGE_TYPE_CODE));
			securitySP.put("MSG_FUNCTION", orderSP.getAsString(OhspConstants.MESSAGE_PURPOSE));
			ServiceExecuter.execute(securitySP);

			SP addDefCodeSP = new SP();
			addDefCodeSP.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_SEC_ADDEF);
			addDefCodeSP.put("ADD_DEF_CODE", orderSP.getAsString(OhspConstants.OHSP_ADDITIONAL_DEF_CODE));
			addDefCodeSP.put("USER_TYPE", orderSP.getAsString(OhspConstants.MESSAGE_SENDER_USER_TYPE));
			addDefCodeSP.put("MSG_TYPE", orderSP.getAsString(OhspConstants.MESSAGE_TYPE_CODE));
			addDefCodeSP.put("MSG_FUNCTION", orderSP.getAsString(OhspConstants.MESSAGE_PURPOSE));
			addDefCodeSP.put("SENDER_RECEIVER", KSPConstants.RECEIVER);
			addDefCodeSP.put("MBR_ID", orderSP.getAsString(OhspConstants.OHSP_LEND_MEMBER_CODE));
			ServiceExecuter.execute(addDefCodeSP);

			SP senderAccountSP = new SP();
			senderAccountSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_ACCOUNT);
			senderAccountSP.put("MEMBER_ID", orderSP.getAsString(OhspConstants.OHSP_LEND_MEMBER_CODE));
			senderAccountSP.put("ACC_NO", orderSP.getAsString(OhspConstants.OHSP_LEND_INVESTOR_ACCOUNT_NO));
			senderAccountSP.put("MIC_CODE", orderSP.getAsString(OhspConstants.OHSP_MIC));
			senderAccountSP.put("USER_TYPE", orderSP.getAsString(OhspConstants.MESSAGE_SENDER_USER_TYPE));
			senderAccountSP.put("MSG_TYPE", orderSP.getAsString(OhspConstants.MESSAGE_TYPE_CODE));
			senderAccountSP.put("MSG_FUNCTION", orderSP.getAsString(OhspConstants.MESSAGE_PURPOSE));
			senderAccountSP.put("SEND_OR_RECEIVE", KSPConstants.RECEIVER);
			ServiceExecuter.execute(senderAccountSP);

			SP accountSP = new SP();
			accountSP.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
			accountSP.put("MEMBER_ID", orderSP.getAsString(OhspConstants.OHSP_LEND_MEMBER_CODE));
			accountSP.put("ACC_NO", orderSP.getAsString(OhspConstants.OHSP_LEND_INVESTOR_ACCOUNT_NO));
			accountSP.put("USER_TYPE", orderSP.getAsString(OhspConstants.MESSAGE_SENDER_USER_TYPE));
			accountSP.put("MSG_TYPE", orderSP.getAsString(OhspConstants.MESSAGE_TYPE_CODE));
			accountSP.put("MSG_FUNCTION", orderSP.getAsString(OhspConstants.MESSAGE_PURPOSE));
			accountSP = ServiceExecuter.execute(accountSP);

			String accountClass = accountSP.getAsString("ACC_CLASS");
			String accountType = orderSP.getAsString(OhspConstants.OHSP_LEND_INVESTOR_ACCOUNT_TYPE);

			if (accountType.equals("I") && !accountClass.equals("1"))
				throw new KSPException(ErrorConstants.OD12_errorCode, "Yatırımcı Hesap tipi I ise yatırımcının hesap sınıfı 1 olmalıdır");
			else if (accountType.equals("P") && !(accountClass.equals("2") || accountClass.equals("4")))
				throw new KSPException(ErrorConstants.OD12_errorCode, "Yatırımcı Hesap tipi P ise yatırımcının hesap sınıfı 4 olmalıdır");
			else if (accountType.equals("F") && !(accountClass.equals("3") || accountClass.equals("10")))
				throw new KSPException(ErrorConstants.OD12_errorCode, "Yatırımcı Hesap tipi F ise yatırımcının hesap sınıfı 3 veya 10 olmalıdır");

			SP investorSP = new SP();
			investorSP.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BANNED_STATUS);
			investorSP.put("MEMBER_ID", orderSP.getAsString(OhspConstants.OHSP_LEND_MEMBER_CODE));
			investorSP.put("ACC_NO", orderSP.getAsString(OhspConstants.OHSP_LEND_INVESTOR_ACCOUNT_NO));

			SP investorSPOut = ServiceExecuter.execute(investorSP);

			if (investorSPOut.getAsString("BANNED_STATUS").equals("B"))
				throw new KSPException(ErrorConstants.TM442_errorCode, "Hesabın bağlı bulunduğu sicil işlem yasaklı olmamalıdır.");

			if (!orderSP.existsKey("MSGFROM_MAKE_CONTRACT_OD"))
				OhspUtil.makeNotification(orderSP, orderSP.getAsString(OhspConstants.OHSP_ORDER_INDEX),
				        ErrorConstants._0000_errorCode, KSPConstants.NOTIFY_SUCCESS_MESSAGE);

		}

		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();

	}

	/**
	 * 
	 * @param spin
	 * @throws KSPException
	 */
	public static void validator_OD(SP spin) throws KSPException {

		if (StringUtils.isEmpty(spin.getAsString(OhspConstants.MESSAGE_SENDER_USER)))
			throw new KSPException(ErrorConstants.TM416_errorCode, "Validation Error : Mesajı gönderen kullanıcı dolu olmalıdır.");
		else if (StringUtils.isEmpty(spin.getAsString(OhspConstants.MESSAGE_TYPE_CODE)))
			throw new KSPException(ErrorConstants.TM417_errorCode, "Validation Error : Mesaj tipi dolu olmalıdır.");
		else if (StringUtils.isEmpty(spin.getAsString(OhspConstants.MESSAGE_SENDER_USER_TYPE)))
			throw new KSPException(ErrorConstants.TM418_errorCode, "Validation Error : Mesajı gönderen kullanıcı tipi dolu olmalıdır.");
		else if (StringUtils.isEmpty(spin.getAsString(OhspConstants.MESSAGE_PURPOSE)))
			throw new KSPException(ErrorConstants.MF10_errorCode, "Validation Error : Mesaj amacı dolu olmalıdır.");
		else if (StringUtils.isEmpty(spin.getAsString(OhspConstants.OHSP_VALUE_DATE)))
			throw new KSPException(ErrorConstants.TM419_errorCode, "Validation Error : Valör tarihi dolu olmalıdır.");
		else if (StringUtils.isEmpty(spin.getAsString(OhspConstants.OHSP_ISIN)))
			throw new KSPException(ErrorConstants.TM415_errorCode, "Validation Error : ISIN dolu olmalıdır.");
		else if (StringUtils.isEmpty(spin.getAsString(OhspConstants.OHSP_MIC)))
			throw new KSPException(ErrorConstants.H002_errorCode, "Validation Error : MIC dolu olmalıdır.");
		else if (StringUtils.isEmpty(spin.getAsString(OhspConstants.OHSP_ADDITIONAL_DEF_CODE)))
			throw new KSPException(ErrorConstants.H074_errorCode, "Validation Error : Ek tanım kodu dolu olmalıdır.");
		else if (StringUtils.isEmpty(spin.getAsString(OhspConstants.OHSP_LEND_MEMBER_CODE)))
			throw new KSPException(ErrorConstants.TM421_errorCode, "Validation Error : Ödünç veren üye kodu dolu olmalıdır.");
		else if (StringUtils.isEmpty(spin.getAsString(OhspConstants.OHSP_LEND_INVESTOR_ACCOUNT_NO)))
			throw new KSPException(ErrorConstants.Y003_errorCode, "Validation Error : Yatırımcı hesap numarası dolu olmalıdır.");
		else if (StringUtils.isEmpty(spin.getAsString(OhspConstants.OHSP_ORDER_INDEX)))
			throw new KSPException(ErrorConstants.TM422_errorCode, "Validation Error : Emir nunarası tanımlı olmalıdır.");
		else if (StringUtils.isEmpty(spin.getAsString(OhspConstants.MESSAGE_MESSAGE_OID)))
			throw new KSPException(ErrorConstants.TM423_errorCode, "Validation Error : Messaja numarası dolu olmalıdır.");
	}

}