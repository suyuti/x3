package tr.com.mkk.ksp.ohsp;

import java.math.BigDecimal;

import org.apache.commons.lang3.StringUtils;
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
 * Sözleşme bilgileri artırımı
 * 
 * @author vdogan
 *
 */
@Component(name = MksComponent.OHSP)
public class OD20 {

	@MksService(serviceName = MksServiceEnum.SERVICE_INCREASE_CONTRACT_INFO_OD, validatorMethod = "validator_OD")
	public SP processOrder_CONTRACT_INCREASE_OD(SP orderSP) throws KSPException {

		Session session = null;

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

			boolean isContractExist = false;
			OhspContractMap relatedContract = OhspUtil.isOhspContractExist(
					new MKKDateTime(orderSP.getAsString(OhspConstants.OHSP_CONTRACT_DATE)).toString(),
					new BigDecimal(orderSP.getAsString(OhspConstants.OHSP_CONTRACT_NUMBER)));
			if (relatedContract != null)
				isContractExist = true;

			// Tarih ve Zaman Kontrolleri
			new MKKDateTime(orderSP.getAsString(OhspConstants.OHSP_VALUE_DATE));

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
			addDefCodeSP.put("SENDER_RECEIVER", KSPConstants.RECEIVER);
			addDefCodeSP.put("MBR_ID", orderSP.getAsString(OhspConstants.OHSP_BORROW_MEMBER_CODE));
			addDefCodeSP = ServiceExecuter.execute(addDefCodeSP);

			SP lendAccountOidSP = new SP();
			lendAccountOidSP.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
			lendAccountOidSP.put("MEMBER_ID", orderSP.getAsString(OhspConstants.OHSP_LEND_MEMBER_CODE));
			lendAccountOidSP.put("ACC_NO", orderSP.getAsString(OhspConstants.OHSP_LEND_INVESTOR_ACCOUNT_NO));
			lendAccountOidSP = ServiceExecuter.execute(lendAccountOidSP);

			SP barrowAccountOidSP = new SP();
			barrowAccountOidSP.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
			barrowAccountOidSP.put("MEMBER_ID", orderSP.getAsString(OhspConstants.OHSP_BORROW_MEMBER_CODE));
			barrowAccountOidSP.put("ACC_NO", orderSP.getAsString(OhspConstants.OHSP_BORROW_INVESTOR_ACCOUNT_NO));
			barrowAccountOidSP = ServiceExecuter.execute(barrowAccountOidSP);

			SP lendMemberOidSP = new SP();
			lendMemberOidSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			lendMemberOidSP.put("MEMBER_ID", orderSP.getAsString(OhspConstants.OHSP_LEND_MEMBER_CODE));
			lendMemberOidSP = ServiceExecuter.execute(lendMemberOidSP);

			SP barrowMemberOidSP = new SP();
			barrowMemberOidSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			barrowMemberOidSP.put("MEMBER_ID", orderSP.getAsString(OhspConstants.OHSP_BORROW_MEMBER_CODE));
			barrowMemberOidSP = ServiceExecuter.execute(barrowMemberOidSP);

			session = HibernateUtil.getSession();

			String contractObjid = null;
			if (!isContractExist) {
				OhspContractMap contract = new OhspContractMap();

				contract.setContractDate(new MKKDateTime(orderSP.getAsString(OhspConstants.OHSP_CONTRACT_DATE)).toString());
				contract.setContractNumber(new BigDecimal(orderSP.getAsString(OhspConstants.OHSP_CONTRACT_NUMBER)));
				contract.setLendMbrCodeOid(lendMemberOidSP.getAsString("MBR_OID").toString());
				contract.setLendAccountNoOid(lendAccountOidSP.getAsString("ACC_OID").toString());
				contract.setBorrowMbrCodeOid(barrowMemberOidSP.getAsString("MBR_OID").toString());
				contract.setBorrowAccountNoOid(barrowAccountOidSP.getAsString("ACC_OID").toString());
				contract.setMaturityDate(new MKKDateTime(orderSP.getAsString(OhspConstants.OHSP_MATURITY_DATE)).toString());
				contract.setCommission(new BigDecimal(orderSP.getAsString(OhspConstants.OHSP_COMMISSION)));
				contract.setContractStateCode(OhspConstants.OHSP_CONTRACT_STATE_OPEN);
				contract.setRecordStatus(KSPConstants.STATUS_ACTIVE);
				contract.setValueDate(new MKKDateTime(orderSP.getAsString(OhspConstants.OHSP_VALUE_DATE)).toString());
				contract.setMsgIdOid(orderSP.getAsString(OhspConstants.MESSAGE_MESSAGE_OID)); // yaratan
																								// msg
																								// id
																								// ?
				contract.setMsgSeqNo(new BigDecimal(orderSP.getAsString(OhspConstants.OHSP_ORDER_INDEX))); // yaratan
																											// emir
																											// no
																											// ?

				session.save(contract);
				session.flush();

				contractObjid = contract.getObjid();
			}
			else {
				contractObjid = relatedContract.getObjid();
				relatedContract.setValueDate(new MKKDateTime(orderSP.getAsString(OhspConstants.OHSP_VALUE_DATE)).toString());
				relatedContract.setMaturityDate(new MKKDateTime(orderSP.getAsString(OhspConstants.OHSP_MATURITY_DATE)).toString());
				session.update(relatedContract);
				session.flush();
			}

			OhspTransactionMap relatedTransaction = OhspUtil.isOhspTransactionExist(
					new MKKDateTime(orderSP.getAsString(OhspConstants.OHSP_CONTRACT_DATE)).toString(),
					new BigDecimal(orderSP.getAsString(OhspConstants.OHSP_CONTRACT_NUMBER)), securitySP.getAsString("ISIN_MIC_OID"),
					addDefCodeSP.getAsString("ADD_DEF_CODE_OID"));

			if (relatedTransaction != null)
				throw new KSPException(ErrorConstants.OD17_errorCode, "Ilgili sözlesme zaten belirtilen MIC,ISIN,Ek Tanim bilgisini içermektedir");
			OhspTransactionMap transaction = new OhspTransactionMap();

			transaction.setContractNoOid(contractObjid);
			transaction.setContractDate(new MKKDateTime(orderSP.getAsString(OhspConstants.OHSP_CONTRACT_DATE)).toString());
			transaction.setProcessType(OhspConstants.OHSP_TRANSACTION_S);
			transaction.setProcessDate(new MKKDateTime(orderSP.getAsString(OhspConstants.OHSP_VALUE_DATE)).toString());
			transaction.setMsgIdOid(orderSP.getAsString(OhspConstants.MESSAGE_MESSAGE_OID));
			transaction.setMsgSeqNo(new BigDecimal(orderSP.getAsString(OhspConstants.OHSP_ORDER_INDEX)));
			transaction.setIsinMicOid(securitySP.getAsString("ISIN_MIC_OID"));
			transaction.setAddDefCodeOid(addDefCodeSP.getAsString("ADD_DEF_CODE_OID"));
			transaction.setAmount(new BigDecimal(orderSP.getAsString(OhspConstants.OHSP_AMOUNT)));
			transaction.setRecordStatus(KSPConstants.STATUS_ACTIVE);

			session.save(transaction);
			session.flush();

			OhspUtil.makeNotification(orderSP, orderSP.getAsString(OhspConstants.OHSP_ORDER_INDEX), ErrorConstants._0000_errorCode,
			        KSPConstants.NOTIFY_SUCCESS_MESSAGE);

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