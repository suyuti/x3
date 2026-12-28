package tr.com.mkk.ksp.ohsp;

import java.math.BigDecimal;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.dao.util.HibernateUtil;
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
 * Ödünç ön teklif girişi
 * 
 * @author vdogan
 *
 */
@Component(name = MksComponent.OHSP)
public class OD10 {

	@MksService(serviceName = MksServiceEnum.PRE_OFFER_OD, validatorMethod = "validator_OD")
	public SP processOrder_NEW_OD(SP orderSP) throws KSPException {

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

			// Talimat valör tarihi, güncel tarihe eşit veya büyük olmalıdır.
			// Hata kodu= “F036”
			MKKDateTime valueDate = new MKKDateTime(orderSP.getAsString(OhspConstants.OHSP_VALUE_DATE));

			if (MKKDateTimeUtil.isAfterDate(new MKKDateTime(true), valueDate))
				throw new KSPException(ErrorConstants.OD10_errorCode,
						" Valör tarihi :" + valueDate.toString() + " güncel tarihten büyük yada eşit olmalıdır.");

			// Ödünç Vade tarihi Valör tarihinden büyük/eşit olmalıdır. Hata
			// Kodu =”F061”
			MKKDateTime maturityDate = new MKKDateTime(orderSP.getAsString(OhspConstants.OHSP_MATURITY_DATE));

			if (MKKDateTimeUtil.isAfterDate(valueDate, maturityDate))
				throw new KSPException(ErrorConstants.OD11_errorCode,
						" Vade tarihi :" + maturityDate.toString() + " valör tarihinden :" + valueDate.toString() + " büyük yada eşit olmalıdır.");

			// Transfer Adetinin kontrolü yapılır.Transfer adedi, sıfırdan büyük
			// olmalıdır. Hata kodu= “F034”
			BigDecimal transferAmount = new BigDecimal(orderSP.getAsString(OhspConstants.OHSP_AMOUNT));

			if (!(transferAmount.compareTo(new BigDecimal(0)) == 1))
				throw new KSPException(ErrorConstants.OD13_errorCode, " Transfer miktarı sıfırdan büyük olmalıdır.");

			SP securitySP = new SP();
			securitySP.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_ISIN_MIC);
			securitySP.put("ISIN", orderSP.getAsString(OhspConstants.OHSP_ISIN));
			securitySP.put("MIC", orderSP.getAsString(OhspConstants.OHSP_MIC));
			securitySP.put("USER_TYPE", orderSP.getAsString(OhspConstants.MESSAGE_SENDER_USER_TYPE));
			securitySP.put("MSG_TYPE", orderSP.getAsString(OhspConstants.MESSAGE_TYPE_CODE));
			securitySP.put("MSG_FUNCTION", orderSP.getAsString(OhspConstants.MESSAGE_PURPOSE));
			securitySP = ServiceExecuter.execute(securitySP);

			SP addDefCodeSP = new SP();
			addDefCodeSP.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_SEC_ADDEF);
			addDefCodeSP.put("ADD_DEF_CODE", orderSP.getAsString(OhspConstants.OHSP_ADDITIONAL_DEF_CODE));
			addDefCodeSP.put("USER_TYPE", orderSP.getAsString(OhspConstants.MESSAGE_SENDER_USER_TYPE));
			addDefCodeSP.put("MSG_TYPE", orderSP.getAsString(OhspConstants.MESSAGE_TYPE_CODE));
			addDefCodeSP.put("MSG_FUNCTION", orderSP.getAsString(OhspConstants.MESSAGE_PURPOSE));
			addDefCodeSP.put("SENDER_RECEIVER", KSPConstants.SENDER);
			addDefCodeSP.put("MBR_ID", orderSP.getAsString(OhspConstants.OHSP_LEND_MEMBER_CODE));
			addDefCodeSP = ServiceExecuter.execute(addDefCodeSP);

			SP senderAccountSP = new SP();
			senderAccountSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_ACCOUNT);
			senderAccountSP.put("MEMBER_ID", orderSP.getAsString(OhspConstants.OHSP_LEND_MEMBER_CODE));
			senderAccountSP.put("ACC_NO", orderSP.getAsString(OhspConstants.OHSP_LEND_INVESTOR_ACCOUNT_NO));
			senderAccountSP.put("MIC_CODE", orderSP.getAsString(OhspConstants.OHSP_MIC));
			senderAccountSP.put("USER_TYPE", orderSP.getAsString(OhspConstants.MESSAGE_SENDER_USER_TYPE));
			senderAccountSP.put("MSG_TYPE", orderSP.getAsString(OhspConstants.MESSAGE_TYPE_CODE));
			senderAccountSP.put("MSG_FUNCTION", orderSP.getAsString(OhspConstants.MESSAGE_PURPOSE));
			senderAccountSP.put("SEND_OR_RECEIVE", KSPConstants.SENDER);
			senderAccountSP = ServiceExecuter.execute(senderAccountSP);

			SP accountSP = new SP();
			accountSP.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
			accountSP.put("MEMBER_ID", orderSP.getAsString(OhspConstants.OHSP_LEND_MEMBER_CODE));
			accountSP.put("ACC_NO", orderSP.getAsString(OhspConstants.OHSP_LEND_INVESTOR_ACCOUNT_NO));
			accountSP = ServiceExecuter.execute(accountSP);

			String accountClass = accountSP.getAsString("ACC_CLASS");
			String accountType = orderSP.getAsString(OhspConstants.OHSP_LEND_INVESTOR_ACCOUNT_TYPE);

			if (accountType.equals("I") && !accountClass.equals("1"))
				throw new KSPException(ErrorConstants.OD12_errorCode, "Yatırımcı Hesap tipi I ise yatırımcının hesap sınıfı 1 olmalıdır");
			else if (accountType.equals("P") && !(accountClass.equals("2") || accountClass.equals("4")))
				throw new KSPException(ErrorConstants.OD12_errorCode, "Yatırımcı Hesap tipi P ise yatırımcının hesap sınıfı 4 olmalıdır");
			else if (accountType.equals("F") && !(accountClass.equals("3") || accountClass.equals("10")))
				throw new KSPException(ErrorConstants.OD12_errorCode, "Yatırımcı Hesap tipi F ise yatırımcının hesap sınıfı 3 veya 10 olmalıdır");

			SP memberSP = new SP();
			memberSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			memberSP.put("MEMBER_ID", orderSP.getAsString(OhspConstants.OHSP_LEND_MEMBER_CODE));
			memberSP = ServiceExecuter.execute(memberSP);

			if (memberSP.isEmpty())
				throw new KSPException(ErrorConstants.U001_errorCode, " Ödünç vermek isteyen kurum sistemde tanımlı değil.");

			/**
			 * OR50 ABS Kontrol Servisi
			 */
			SP controlSP = new SP();
			controlSP.setServiceName(MksServiceEnum.NOTIFICATION_CONTROL_OR50_FOR_ABS);
			controlSP.put("MSG_TYPE", orderSP.getAsString(OhspConstants.MESSAGE_TYPE_CODE));
			controlSP.put("USER_CODE", orderSP.getAsString(OhspConstants.MESSAGE_SENDER_USER));
			controlSP.put("FROM_MBR_ID_OID", memberSP.getAsString("MBR_OID"));
			controlSP.put("FROM_CSD_ACC_ID_OID", accountSP.getAsString("ACC_OID"));
			controlSP.put("ISIN_MIC_OID", securitySP.getAsString("ISIN_MIC_OID"));
			ServiceExecuter.execute(controlSP);

			SP investorSP = new SP();
			investorSP.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BANNED_STATUS);
			investorSP.put("MEMBER_ID", orderSP.getAsString(OhspConstants.OHSP_LEND_MEMBER_CODE));
			investorSP.put("ACC_NO", orderSP.getAsString(OhspConstants.OHSP_LEND_INVESTOR_ACCOUNT_NO));
			investorSP = ServiceExecuter.execute(investorSP);

			if (investorSP.getAsString("BANNED_STATUS").equals("B"))
				throw new KSPException(ErrorConstants.TM442_errorCode, "Hesabın bağlı bulunduğu sicil işlem yasaklı olmamalıdır.");

			String instId = HibernateUtil.sequenceGenerator("SEQ_INSTRUCTION_ID");

			SP instruction = new SP();

			instruction.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);
			instruction.put("MKK_INST_ID", instId);
			instruction.put("MKK_INST_SEQ_NO", "1");
			instruction.put("MKK_INST_CODE_OID",
					(OhspUtil.call_FIND_INSTRUCTION_CODE_OID_FROM_CODE(KSPConstants.ODUNC_ON_TEKLIF_BLOKAJA_ALMA_TALIMATI))
							.getAsString("MKK_INST_CODE_OID"));
			instruction.put("MKK_INST_DATE", new MKKDateTime(true).toDateString());
			instruction.put("MKK_INST_ADD_DEF_CODE_OID", addDefCodeSP.getAsString("ADD_DEF_CODE_OID"));
			instruction.put("MKK_INST_STATUS", KSPConstants.ANLIK);
			instruction.put("MKK_INST_TIME", new MKKDateTime(false).toTimeString());
			instruction.put("MKK_INST_AMOUNT", transferAmount);
			instruction.put("MKK_INST_REMAINDER", transferAmount);
			instruction.put("MKK_INST_START_DATE", new MKKDateTime(true).toDateString());
			instruction.put("MKK_INST_START_TIME", new MKKDateTime(false).toTimeString());
			instruction.put("MKK_INST_END_DATE", valueDate.toString());
			instruction.put("MKK_INST_END_TIME", KSPConstants.DEFAULT_INST_END_TIME);
			instruction.put("MKK_INST_PIECED", "N");
			instruction.put("MKK_INST_PRIORITY", 50);
			instruction.put("MKK_INST_FROM_MEMBER_OID", memberSP.getAsString("MBR_OID"));
			instruction.put("MKK_INST_TO_MEMBER_OID", memberSP.getAsString("MBR_OID"));
			instruction.put("MKK_INST_FROM_ACC_OID", senderAccountSP.getAsString("ACC_OID"));
			instruction.put("MKK_INST_TO_ACC_OID", senderAccountSP.getAsString("ACC_OID"));
			instruction.put("MKK_INST_ISINMIC_OID", securitySP.getAsString("ISIN_MIC_OID"));
			instruction.put("MKK_INST_FROM_SUB_OID", OhspUtil.call_GET_SUBACCOUNT_SERVICE_BY_CODE(KSPConstants.SERBEST).getAsString("subAccOid"));
			instruction.put("MKK_INST_TO_SUB_OID",
					OhspUtil.call_GET_SUBACCOUNT_SERVICE_BY_CODE(KSPConstants.ODUNC_HISSE_SENEDI_PIYASASI_ALT_HESABI).getAsString("subAccOid"));
			instruction.put("MKK_INST_CSD_PRIORITY", "1");
			instruction.put("MKK_INST_MSG_SEQ_NO", orderSP.getAsString(OhspConstants.OHSP_ORDER_INDEX));
			instruction.put("MKK_INST_MSG_ID_OID", orderSP.getAsString(OhspConstants.MESSAGE_MESSAGE_OID));

			ServiceExecuter.execute(instruction);

			if (!orderSP.existsKey("MSGFROM_MAKE_CONTRACT_OD"))
				OhspUtil.makeNotification(orderSP, orderSP.getAsString(OhspConstants.OHSP_ORDER_INDEX),
				        ErrorConstants._0000_errorCode, KSPConstants.NOTIFY_SUCCESS_MESSAGE);

		}

		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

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
		else if (StringUtils.isEmpty(spin.getAsString(OhspConstants.OHSP_MATURITY_DATE)))
			throw new KSPException(ErrorConstants.TM420_errorCode, "Validation Error : Vade tarihi dolu olmalıdır.");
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

		try {
			new BigDecimal(spin.getAsString(OhspConstants.OHSP_AMOUNT));
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

	}

}