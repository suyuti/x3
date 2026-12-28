package tr.com.mkk.ksp.ohsp;

import java.math.BigDecimal;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.HibernateException;
import org.hibernate.LockMode;
import org.hibernate.LockOptions;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.date.MKKDateTime;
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
import tr.com.mkk.ksp.ohsp.orm.OhspContractMap;
import tr.com.mkk.ksp.ohsp.orm.OhspTransactionMap;

/**
 * Sözleşme kapama
 * 
 * @author vdogan
 *
 */
@Component(name = MksComponent.OHSP)
public class OD18 {

	@MksService(serviceName = MksServiceEnum.SERVICE_CLOSE_CONTRACT_OD, validatorMethod = "validator_OD")
	public SP processOrder_CLOSE_CONTRACT_OD(SP orderSP) throws KSPException {

		Session session = null;
		BigDecimal instructionIndex = null;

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

			// SERBEST alt hesabın OID'si
			String serbestOid = OhspUtil.call_GET_SUBACCOUNT_SERVICE_BY_CODE(KSPConstants.SERBEST).getAsString("subAccOid");

			// Borrow alt hesabın OID'si
			String barrowSubAccountOid = OhspUtil
					.call_GET_SUBACCOUNT_SERVICE_BY_CODE(orderSP.getAsString(OhspConstants.OHSP_LEND_INVESTOR_SUB_ACCOUNT_NO))
					.getAsString("subAccOid");

			instructionIndex = orderSP.get(OhspConstants.OHSP_INSTRUCTION_INDEX).toBigDecimal();

			// Transfer Adetinin kontrolü yapılır.Transfer adedi, sıfırdan büyük
			// olmalıdır. Hata kodu= “F034”
			BigDecimal transferAmount = new BigDecimal(orderSP.getAsString(OhspConstants.OHSP_AMOUNT));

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
			addDefCodeSP.put("SENDER_RECEIVER", KSPConstants.RECEIVER);
			addDefCodeSP.put("MBR_ID", orderSP.getAsString(OhspConstants.OHSP_LEND_MEMBER_CODE));
			addDefCodeSP = ServiceExecuter.execute(addDefCodeSP);

			addDefCodeSP.clear();
			addDefCodeSP.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_SEC_ADDEF);
			addDefCodeSP.put("ADD_DEF_CODE", orderSP.getAsString(OhspConstants.OHSP_ADDITIONAL_DEF_CODE));
			addDefCodeSP.put("USER_TYPE", orderSP.getAsString(OhspConstants.MESSAGE_SENDER_USER_TYPE));
			addDefCodeSP.put("MSG_TYPE", orderSP.getAsString(OhspConstants.MESSAGE_TYPE_CODE));
			addDefCodeSP.put("MSG_FUNCTION", orderSP.getAsString(OhspConstants.MESSAGE_PURPOSE));
			addDefCodeSP.put("SENDER_RECEIVER", KSPConstants.SENDER);
			addDefCodeSP.put("MBR_ID", orderSP.getAsString(OhspConstants.OHSP_BORROW_MEMBER_CODE));
			addDefCodeSP = ServiceExecuter.execute(addDefCodeSP);

			SP senderAccountSP = new SP();
			senderAccountSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_ACCOUNT);
			senderAccountSP.put("MEMBER_ID", orderSP.getAsString(OhspConstants.OHSP_LEND_MEMBER_CODE));
			senderAccountSP.put("ACC_NO", orderSP.getAsString(OhspConstants.OHSP_LEND_INVESTOR_ACCOUNT_NO));
			senderAccountSP.put("MIC_CODE", orderSP.getAsString(OhspConstants.OHSP_MIC));
			senderAccountSP.put("USER_TYPE", orderSP.getAsString(OhspConstants.MESSAGE_SENDER_USER_TYPE));
			senderAccountSP.put("MSG_TYPE", orderSP.getAsString(OhspConstants.MESSAGE_TYPE_CODE));
			senderAccountSP.put("MSG_FUNCTION", orderSP.getAsString(OhspConstants.MESSAGE_PURPOSE));
			senderAccountSP.put("SEND_OR_RECEIVE", KSPConstants.RECEIVER);
			senderAccountSP = ServiceExecuter.execute(senderAccountSP);

			SP borrowAccountSP = new SP();
			borrowAccountSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_ACCOUNT);
			borrowAccountSP.put("MEMBER_ID", orderSP.getAsString(OhspConstants.OHSP_BORROW_MEMBER_CODE));
			borrowAccountSP.put("ACC_NO", orderSP.getAsString(OhspConstants.OHSP_BORROW_INVESTOR_ACCOUNT_NO));
			borrowAccountSP.put("MIC_CODE", orderSP.getAsString(OhspConstants.OHSP_MIC));
			borrowAccountSP.put("USER_TYPE", orderSP.getAsString(OhspConstants.MESSAGE_SENDER_USER_TYPE));
			borrowAccountSP.put("MSG_TYPE", orderSP.getAsString(OhspConstants.MESSAGE_TYPE_CODE));
			borrowAccountSP.put("MSG_FUNCTION", orderSP.getAsString(OhspConstants.MESSAGE_PURPOSE));
			borrowAccountSP.put("SEND_OR_RECEIVE", KSPConstants.SENDER);
			borrowAccountSP = ServiceExecuter.execute(borrowAccountSP);

			SP subAccAuth = new SP();
			subAccAuth.setServiceName(MksServiceEnum.ACCOUNT_IS_SUB_ACC_AUTH_DEFINED);
			subAccAuth.put("MSG_FUNC_OID", orderSP.getAsString(OhspConstants.MSG_FUNCTION_OID));
			subAccAuth.put("SEND_SUB_ACC_OID", barrowSubAccountOid);
			subAccAuth.put("RCV_SUB_ACC_OID", serbestOid);

			if (orderSP.getAsString(OhspConstants.OHSP_LEND_MEMBER_CODE).equals(orderSP.getAsString(OhspConstants.OHSP_BORROW_MEMBER_CODE)))
				subAccAuth.put("IN_OUT_FLAG", "I");
			else
				subAccAuth.put("IN_OUT_FLAG", "O");

			ServiceExecuter.execute(subAccAuth);

			SP memberSP = new SP();
			memberSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			memberSP.put("MEMBER_ID", orderSP.getAsString(OhspConstants.OHSP_LEND_MEMBER_CODE));
			memberSP = ServiceExecuter.execute(memberSP);

			if (memberSP.isEmpty())
				throw new KSPException(ErrorConstants.U001_errorCode, "Sistem Hatası. Üye Bulunamadı!.");

			SP borrowMemberSP = new SP();
			borrowMemberSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			borrowMemberSP.put("MEMBER_ID", orderSP.getAsString(OhspConstants.OHSP_BORROW_MEMBER_CODE));
			borrowMemberSP = ServiceExecuter.execute(borrowMemberSP);

			if (borrowMemberSP.isEmpty())
				throw new KSPException(ErrorConstants.U001_errorCode, "Sistem Hatası. Üye Bulunamadı!.");

			SP TakasbankMemberSP = new SP();
			TakasbankMemberSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			TakasbankMemberSP.put("MBR_TYPE_CODE", KSPConstants.TAKAS);
			TakasbankMemberSP = ServiceExecuter.execute(TakasbankMemberSP);

			if (TakasbankMemberSP.isEmpty())
				throw new KSPException(ErrorConstants.TM424_errorCode, " Takasbank Üye kodu bulunamadı.");

			SP TakasbankPoolAccountSP = new SP();
			TakasbankPoolAccountSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MBRACC_BY_CLASS);
			TakasbankPoolAccountSP.put("MEMBER_OID", TakasbankMemberSP.getAsString("MBR_OID"));
			TakasbankPoolAccountSP.put("ACC_CLASS", KSPConstants.TAKASBANK_OHSP_HAVUZ_HESABI);
			TakasbankPoolAccountSP = ServiceExecuter.execute(TakasbankPoolAccountSP);

			if (TakasbankPoolAccountSP.isEmpty())
				throw new KSPException(ErrorConstants.TM424_errorCode, " Takasbank Üye kodu bulunamadı.");

			OhspContractMap relatedContract = OhspUtil.getOhspContractInfo(
					new MKKDateTime(orderSP.getAsString(OhspConstants.OHSP_CONTRACT_DATE)).toString(),
					new BigDecimal(orderSP.getAsString(OhspConstants.OHSP_CONTRACT_NUMBER)));

			session = HibernateUtil.getSession();

			try {
				session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(relatedContract);
				session.refresh(relatedContract);
			}
			catch (HibernateException e) {
				throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu başka bir kullanıcı tarafından değiştirildi.");
			}

			relatedContract.setLastCloseDate(new MKKDateTime(true).toDateString());
			relatedContract.setContractStateCode(orderSP.getAsString(OhspConstants.OHSP_CLOSE_STATUE));
			relatedContract.setLastCloseMsgIdOid(orderSP.getAsString(OhspConstants.MESSAGE_MESSAGE_OID));
			relatedContract.setLastCloseMsgSeqNo(new BigDecimal(orderSP.getAsString(OhspConstants.OHSP_ORDER_INDEX)));

			session.update(relatedContract);
			session.flush();

			OhspTransactionMap transaction = new OhspTransactionMap();

			transaction.setContractNoOid(relatedContract.getObjid());
			transaction.setContractDate(new MKKDateTime(orderSP.getAsString(OhspConstants.OHSP_CONTRACT_DATE)).toString());
			transaction.setProcessType(OhspConstants.OHSP_TRANSACTION_V);
			transaction.setProcessDate(new MKKDateTime(true).toDateString());
			transaction.setMsgIdOid(orderSP.getAsString(OhspConstants.MESSAGE_MESSAGE_OID));
			transaction.setMsgSeqNo(new BigDecimal(orderSP.getAsString(OhspConstants.OHSP_ORDER_INDEX)));
			transaction.setIsinMicOid(securitySP.getAsString("ISIN_MIC_OID"));
			transaction.setAddDefCodeOid(addDefCodeSP.getAsString("ADD_DEF_CODE_OID"));
			transaction.setAmount(new BigDecimal(orderSP.getAsString(OhspConstants.OHSP_AMOUNT)));
			transaction.setRecordStatus(KSPConstants.STATUS_ACTIVE);

			session.save(transaction);
			session.flush();

			if (transferAmount.compareTo(new BigDecimal(0)) == 1) {
				SP instruction = new SP();

				instruction.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);
				instruction.put("MKK_INST_ID", orderSP.getAsString(OhspConstants.OHSP_INSTRUCTION_NO));
				instruction.put("MKK_INST_SEQ_NO", instructionIndex);
				instruction
						.put("MKK_INST_CODE_OID",
								(OhspUtil
										.call_FIND_INSTRUCTION_CODE_OID_FROM_CODE(KSPConstants.ODUNC_HISSE_SENEDI_PIYASASI_ISLEM_GERI_DONUS_TALIMATI))
												.getAsString("MKK_INST_CODE_OID"));
				instruction.put("MKK_INST_DATE", new MKKDateTime(true).toDateString());
				instruction.put("MKK_INST_ADD_DEF_CODE_OID", addDefCodeSP.getAsString("ADD_DEF_CODE_OID"));
				instruction.put("MKK_INST_STATUS", KSPConstants.ANLIK);
				instruction.put("MKK_INST_TIME", new MKKDateTime(false).toTimeString());
				instruction.put("MKK_INST_AMOUNT", transferAmount);
				instruction.put("MKK_INST_REMAINDER", transferAmount);
				instruction.put("MKK_INST_START_DATE", new MKKDateTime(true).toDateString());
				instruction.put("MKK_INST_START_TIME", new MKKDateTime(false).toTimeString());
				instruction.put("MKK_INST_END_DATE", new MKKDateTime(true).toDateString());
				instruction.put("MKK_INST_END_TIME", KSPConstants.DEFAULT_INST_END_TIME);
				instruction.put("MKK_INST_PIECED", "N");
				instruction.put("MKK_INST_PRIORITY", 50);
				instruction.put("MKK_INST_FROM_MEMBER_OID", borrowMemberSP.getAsString("MBR_OID"));
				instruction.put("MKK_INST_TO_MEMBER_OID", TakasbankMemberSP.getAsString("MBR_OID"));
				instruction.put("MKK_INST_FROM_ACC_OID", borrowAccountSP.getAsString("ACC_OID"));
				instruction.put("MKK_INST_TO_ACC_OID", TakasbankPoolAccountSP.getAsString("ACC_OID"));
				instruction.put("MKK_INST_ISINMIC_OID", securitySP.getAsString("ISIN_MIC_OID"));

				if (orderSP.getAsString(OhspConstants.OHSP_LEND_INVESTOR_SUB_ACCOUNT_NO).equals("SERB")
						|| orderSP.getAsString(OhspConstants.OHSP_LEND_INVESTOR_SUB_ACCOUNT_NO).equals("OPTD"))
					instruction.put("MKK_INST_FROM_SUB_OID", barrowSubAccountOid);
				else
					throw new KSPException(ErrorConstants.Y008_errorCode, "Ödünç Alan Yatırımcı Alt Hesap Numarası SERB veya OPTD olmalıdır");
				instruction.put("MKK_INST_TO_SUB_OID", serbestOid);
				instruction.put("MKK_INST_CSD_PRIORITY", "1");
				instruction.put("MKK_INST_MSG_SEQ_NO", orderSP.getAsString(OhspConstants.OHSP_ORDER_INDEX));
				instruction.put("MKK_INST_MSG_ID_OID", orderSP.getAsString(OhspConstants.MESSAGE_MESSAGE_OID));

				ServiceExecuter.execute(instruction);

				// 2. talimat oluşturma

				instruction.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);
				instruction.put("MKK_INST_ID", orderSP.getAsString(OhspConstants.OHSP_INSTRUCTION_NO));

				instructionIndex = instructionIndex.add(new BigDecimal(1));

				instruction.put("MKK_INST_SEQ_NO", instructionIndex);
				instruction
						.put("MKK_INST_CODE_OID",
								(OhspUtil
										.call_FIND_INSTRUCTION_CODE_OID_FROM_CODE(KSPConstants.ODUNC_HISSE_SENEDI_PIYASASI_ISLEM_GERI_DONUS_TALIMATI))
												.getAsString("MKK_INST_CODE_OID"));
				instruction.put("MKK_INST_DATE", new MKKDateTime(true).toDateString());
				instruction.put("MKK_INST_ADD_DEF_CODE_OID", addDefCodeSP.getAsString("ADD_DEF_CODE_OID"));
				instruction.put("MKK_INST_STATUS", KSPConstants.ANLIK);
				instruction.put("MKK_INST_TIME", new MKKDateTime(false).toTimeString());
				instruction.put("MKK_INST_AMOUNT", transferAmount);
				instruction.put("MKK_INST_REMAINDER", transferAmount);
				instruction.put("MKK_INST_START_DATE", new MKKDateTime(true).toDateString());
				instruction.put("MKK_INST_START_TIME", new MKKDateTime(false).toTimeString());
				instruction.put("MKK_INST_END_DATE", new MKKDateTime(true).toDateString());
				instruction.put("MKK_INST_END_TIME", KSPConstants.DEFAULT_INST_END_TIME);
				instruction.put("MKK_INST_PIECED", "N");
				instruction.put("MKK_INST_PRIORITY", 50);
				instruction.put("MKK_INST_FROM_MEMBER_OID", TakasbankMemberSP.getAsString("MBR_OID"));
				instruction.put("MKK_INST_TO_MEMBER_OID", memberSP.getAsString("MBR_OID"));
				instruction.put("MKK_INST_FROM_ACC_OID", TakasbankPoolAccountSP.getAsString("ACC_OID"));
				instruction.put("MKK_INST_TO_ACC_OID", senderAccountSP.getAsString("ACC_OID"));
				instruction.put("MKK_INST_ISINMIC_OID", securitySP.getAsString("ISIN_MIC_OID"));
				instruction.put("MKK_INST_FROM_SUB_OID", serbestOid);
				instruction.put("MKK_INST_TO_SUB_OID", serbestOid);
				instruction.put("MKK_INST_CSD_PRIORITY", "1");
				instruction.put("MKK_INST_MSG_SEQ_NO", orderSP.getAsString(OhspConstants.OHSP_ORDER_INDEX));
				instruction.put("MKK_INST_MSG_ID_OID", orderSP.getAsString(OhspConstants.MESSAGE_MESSAGE_OID));

				SP outSp = ServiceExecuter.execute(instruction);

				transaction.setInstCodeOid(outSp.getAsString("MKK_INST_OID"));
				session.update(transaction);
				session.flush();

			} // if transferAmount>0

			OhspUtil.makeNotification(orderSP, orderSP.getAsString(OhspConstants.OHSP_ORDER_INDEX), ErrorConstants._0000_errorCode,
			        KSPConstants.NOTIFY_SUCCESS_MESSAGE);
		}

		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}

		SP returnSP = new SP();
		returnSP.put(OhspConstants.OHSP_INSTRUCTION_INDEX, instructionIndex.add(new BigDecimal(1)));
		return returnSP;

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
		else if (StringUtils.isEmpty(spin.getAsString(OhspConstants.OHSP_CLOSE_STATUE)))
			throw new KSPException(ErrorConstants.OD16_errorCode, "Validation Error : Kapama bilgisi dolu olmalıdır.");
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
			throw new KSPException("Validation Error : " + e.getMessage());
		}

		if (!(spin.getAsString(OhspConstants.OHSP_CLOSE_STATUE).equals(OhspConstants.OHSP_CONTRACT_STATE_CLOSE)
				|| spin.getAsString(OhspConstants.OHSP_CLOSE_STATUE).equals(OhspConstants.OHSP_CONTRACT_STATE_PARTIAL_CLOSE))) {
			throw new KSPException(ErrorConstants.OD15_errorCode, "Validation Error : Kapama bilgisi tanımlı değerlere uymuyor.");
		}
	}

}