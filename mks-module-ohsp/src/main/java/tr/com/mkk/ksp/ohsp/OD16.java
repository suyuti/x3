package tr.com.mkk.ksp.ohsp;

import java.math.BigDecimal;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;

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
import tr.com.mkk.ksp.ohsp.orm.OhspContractMap;
import tr.com.mkk.ksp.ohsp.orm.OhspTransactionMap;

/**
 * Sözleşme yaratma
 * 
 * @author vdogan
 *
 */
@Component(name = MksComponent.OHSP)
public class OD16 {

	@MksService(serviceName = MksServiceEnum.SERVICE_MAKE_CONTRACT_OD, validatorMethod = "validator_OD")
	public SP processOrder_MAKE_CONTRACT_OD(SP orderSP) throws KSPException {

		Session session = null;
		BigDecimal instructionIndex = new BigDecimal(-1);
		SP instruction = new SP();

		try {
			session = HibernateUtil.getSession();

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

			MKKDateTime contractDate = new MKKDateTime(orderSP.getAsString(OhspConstants.OHSP_CONTRACT_DATE));
			MKKDateTime valueDate = new MKKDateTime(orderSP.getAsString(OhspConstants.OHSP_VALUE_DATE));
			BigDecimal contractNr = new BigDecimal(orderSP.getAsString(OhspConstants.OHSP_CONTRACT_NUMBER));
			instructionIndex = orderSP.get(OhspConstants.OHSP_INSTRUCTION_INDEX).toBigDecimal();

			////////////////////////////////////////////////////////////////////////////////////////
			// Emir tipi R ise sözleşme tarihi güncel tarihten küçük ve güncel
			//////////////////////////////////////////////////////////////////////////////////////// tarihe
			//////////////////////////////////////////////////////////////////////////////////////// eşit
			//////////////////////////////////////////////////////////////////////////////////////// olmalıdır.
			// Emir tipi N ise sözleşme tarihi güncel tarihe eşit olmalıdır.
			////////////////////////////////////////////////////////////////////////////////////////
			if (OhspConstants.OHSP_EMIR_TIPI_GERCEKLESME.equals(orderSP.getAsString(OhspConstants.OHSP_ORDER_TYPE))) {
				if (MKKDateTimeUtil.isAfterDate(contractDate, new MKKDateTime(true)))
					throw new KSPException(ErrorConstants.OD22_errorCode, " Sözleşme Tarihi: " + contractDate.toDateString("/") + " güncel tarihten: "
							+ new MKKDateTime(true).toDateString("/") + " küçük veya güncel tarihe eşit olmalıdır. ");
			}
			else if (OhspConstants.OHSP_EMIR_TIPI_ILERI_VALORLU_SOZLESME.equals(orderSP.getAsString(OhspConstants.OHSP_ORDER_TYPE))) {
				if (!MKKDateTimeUtil.isEqualsDate(contractDate, new MKKDateTime(true)))
					throw new KSPException(ErrorConstants.OD02_errorCode, " Sözleşme Tarihi: " + contractDate.toDateString("/") + " güncel tarihe: "
							+ new MKKDateTime(true).toDateString("/") + " eşit olmalıdır. ");

			}

			/////////////////////////////////////////////////////////////////////////
			// Emir tipi N ise talimat valör tarihi güncel tarihten büyük
			///////////////////////////////////////////////////////////////////////// olmalıdır.
			/////////////////////////////////////////////////////////////////////////
			if (OhspConstants.OHSP_EMIR_TIPI_ILERI_VALORLU_SOZLESME.equals(orderSP.getAsString(OhspConstants.OHSP_ORDER_TYPE))) {
				if (!MKKDateTimeUtil.isAfterDate(valueDate, new MKKDateTime(true)))
					throw new KSPException(ErrorConstants.OD20_errorCode, " Talimat valör tarihi: " + valueDate.toDateString("/") + " güncel tarihten: "
							+ new MKKDateTime(true).toDateString("/") + " büyük olmalıdır. ");

			}
			else if (OhspConstants.OHSP_EMIR_TIPI_GERCEKLESME.equals(orderSP.getAsString(OhspConstants.OHSP_ORDER_TYPE))) {
				if (!MKKDateTimeUtil.isEqualsDate(valueDate, new MKKDateTime(true)))
					throw new KSPException(ErrorConstants.OD24_errorCode, " Talimat valör tarihi: " + valueDate.toDateString("/") + " güncel tarihe: "
							+ new MKKDateTime(true).toDateString("/") + " eşit olmalıdır. ");

			}

			// Ödünç Vade tarihi Valör tarihinden büyük/eşit olmalıdır.
			MKKDateTime maturityDate = new MKKDateTime(orderSP.getAsString(OhspConstants.OHSP_MATURITY_DATE));

			if (MKKDateTimeUtil.isAfterDate(valueDate, maturityDate)) {
				throw new KSPException(ErrorConstants.OD11_errorCode, " Vade tarihi :" + maturityDate.toDateString("/") + " valör tarihinden :"
						+ valueDate.toDateString("/") + " büyük yada eşit olmalıdır.");
			}

			////////////////////////////////////////////////////////////////////////////////////////////////////////
			// Emir tipi N ise ödünç tarihine ait ödünç sözleşme numarası daha
			//////////////////////////////////////////////////////////////////////////////////////////////////////// önceden
			//////////////////////////////////////////////////////////////////////////////////////////////////////// gönderilmiş
			//////////////////////////////////////////////////////////////////////////////////////////////////////// olmamalıdır
			// Emir tipi R ve sözleşme tarihi valör tarihine eşitse ödünç
			//////////////////////////////////////////////////////////////////////////////////////////////////////// tarihine
			//////////////////////////////////////////////////////////////////////////////////////////////////////// ait
			//////////////////////////////////////////////////////////////////////////////////////////////////////// ödünç
			//////////////////////////////////////////////////////////////////////////////////////////////////////// sözleşme
			//////////////////////////////////////////////////////////////////////////////////////////////////////// numarası
			//////////////////////////////////////////////////////////////////////////////////////////////////////// daha
			//////////////////////////////////////////////////////////////////////////////////////////////////////// önceden
			//////////////////////////////////////////////////////////////////////////////////////////////////////// gönderilmiş
			//////////////////////////////////////////////////////////////////////////////////////////////////////// olmamalıdır
			////////////////////////////////////////////////////////////////////////////////////////////////////////
			OhspContractMap relatedContract = OhspUtil.isOhspContractExist(contractDate.toString(), contractNr);
			if (OhspConstants.OHSP_EMIR_TIPI_ILERI_VALORLU_SOZLESME.equals(orderSP.getAsString(OhspConstants.OHSP_ORDER_TYPE))) {
				if (relatedContract != null)
					throw new KSPException(ErrorConstants.OD14_errorCode,
							"Sözleşme tarihine ait ödünç sözleşme numarası daha önceden gönderilmiş olmamalıdır.");
			}
			else if (OhspConstants.OHSP_EMIR_TIPI_GERCEKLESME.equals(orderSP.getAsString(OhspConstants.OHSP_ORDER_TYPE))) {
				if (MKKDateTimeUtil.isEqualsDate(contractDate, valueDate) && relatedContract != null)
					throw new KSPException(ErrorConstants.OD14_errorCode,
							"Sözleşme tarihine ait ödünç sözleşme numarası daha önceden gönderilmiş olmamalıdır.");
			}

			// Transfer Adetinin kontrolü yapılır.Transfer adedi, sıfırdan büyük
			// olmalıdır. Hata kodu= “F034”
			BigDecimal transferAmount = new BigDecimal(orderSP.getAsString(OhspConstants.OHSP_AMOUNT));
			BigDecimal cancelAmount = new BigDecimal(-1);

			if (orderSP.existsKey(OhspConstants.OHSP_CANCEL_AMOUNT)) {
				cancelAmount = new BigDecimal(orderSP.getAsString(OhspConstants.OHSP_CANCEL_AMOUNT));
			}

			BigDecimal blockAmount = new BigDecimal(-1);
			if (orderSP.existsKey(OhspConstants.OHSP_BLOCK_AMOUNT)) {
				blockAmount = new BigDecimal(orderSP.getAsString(OhspConstants.OHSP_BLOCK_AMOUNT));
			}

			///////////////////////////////////////////////////////////////////////////////////////
			// Emir tipi R ise transfer adedi veya iptal adedi sıfırdan büyük
			/////////////////////////////////////////////////////////////////////////////////////// olmalıdır.
			///////////////////////////////////////////////////////////////////////////////////////
			if (OhspConstants.OHSP_EMIR_TIPI_GERCEKLESME.equals(orderSP.getAsString(OhspConstants.OHSP_ORDER_TYPE))) {
				if (!((transferAmount.compareTo(new BigDecimal(0)) == 1) || (cancelAmount.compareTo(new BigDecimal(0)) == 1)))
					throw new KSPException(ErrorConstants.OD13_errorCode, "Transfer miktarı veya iptal miktarından biri sıfırdan büyük olmalıdır.");

			}

			///////////////////////////////////////////////////////////////////////////////////////
			// Emir tipi N ise gerçekleşen adet sıfırdan büyük,bloke adedi sıfır
			/////////////////////////////////////////////////////////////////////////////////////// olmalıdır.
			///////////////////////////////////////////////////////////////////////////////////////
			if (OhspConstants.OHSP_EMIR_TIPI_ILERI_VALORLU_SOZLESME.equals(orderSP.getAsString(OhspConstants.OHSP_ORDER_TYPE))) {
				if (!((transferAmount.compareTo(new BigDecimal(0)) > 0) && (new BigDecimal(0).compareTo(blockAmount) == 0))) {
					throw new KSPException(ErrorConstants.OD21_errorCode,
							"Talimat gerçekleşme adedi sıfırdan büyük, iptal ve bloke adedi sıfır olmalıdır.");
				}
			}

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

			addDefCodeSP.clear();
			addDefCodeSP.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_SEC_ADDEF);
			addDefCodeSP.put("ADD_DEF_CODE", orderSP.getAsString(OhspConstants.OHSP_ADDITIONAL_DEF_CODE));
			addDefCodeSP.put("USER_TYPE", orderSP.getAsString(OhspConstants.MESSAGE_SENDER_USER_TYPE));
			addDefCodeSP.put("MSG_TYPE", orderSP.getAsString(OhspConstants.MESSAGE_TYPE_CODE));
			addDefCodeSP.put("MSG_FUNCTION", orderSP.getAsString(OhspConstants.MESSAGE_PURPOSE));
			addDefCodeSP.put("SENDER_RECEIVER", KSPConstants.RECEIVER);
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
			senderAccountSP.put("SEND_OR_RECEIVE", KSPConstants.SENDER);
			senderAccountSP = ServiceExecuter.execute(senderAccountSP);

			SP receiverAccountSP = new SP();
			receiverAccountSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_ACCOUNT);
			receiverAccountSP.put("MEMBER_ID", orderSP.getAsString(OhspConstants.OHSP_BORROW_MEMBER_CODE));
			receiverAccountSP.put("ACC_NO", orderSP.getAsString(OhspConstants.OHSP_BORROW_INVESTOR_ACCOUNT_NO));
			receiverAccountSP.put("MIC_CODE", orderSP.getAsString(OhspConstants.OHSP_MIC));
			receiverAccountSP.put("USER_TYPE", orderSP.getAsString(OhspConstants.MESSAGE_SENDER_USER_TYPE));
			receiverAccountSP.put("MSG_TYPE", orderSP.getAsString(OhspConstants.MESSAGE_TYPE_CODE));
			receiverAccountSP.put("MSG_FUNCTION", orderSP.getAsString(OhspConstants.MESSAGE_PURPOSE));
			receiverAccountSP.put("SEND_OR_RECEIVE", KSPConstants.RECEIVER);
			ServiceExecuter.execute(receiverAccountSP);

			SP borrowAccountSP = new SP();
			borrowAccountSP.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
			borrowAccountSP.put("MEMBER_ID", orderSP.getAsString(OhspConstants.OHSP_BORROW_MEMBER_CODE));
			borrowAccountSP.put("ACC_NO", orderSP.getAsString(OhspConstants.OHSP_BORROW_INVESTOR_ACCOUNT_NO));
			borrowAccountSP = ServiceExecuter.execute(borrowAccountSP);

			SP lenderAccountSP = new SP();
			lenderAccountSP.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
			lenderAccountSP.put("MEMBER_ID", orderSP.getAsString(OhspConstants.OHSP_LEND_MEMBER_CODE));
			lenderAccountSP.put("ACC_NO", orderSP.getAsString(OhspConstants.OHSP_LEND_INVESTOR_ACCOUNT_NO));
			lenderAccountSP = ServiceExecuter.execute(lenderAccountSP);
			String lenderAccOid = lenderAccountSP.getAsString("ACC_OID");

			SP memberSP = new SP();
			memberSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			memberSP.put("MEMBER_ID", orderSP.getAsString(OhspConstants.OHSP_LEND_MEMBER_CODE));
			memberSP = ServiceExecuter.execute(memberSP);

			if (memberSP.isEmpty())
				throw new KSPException(ErrorConstants.OD13_errorCode, " Ödünç vermek isteyen kurum sistemde tanımlı değil.");

			SP borrowMemberSP = new SP();
			borrowMemberSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			borrowMemberSP.put("MEMBER_ID", orderSP.getAsString(OhspConstants.OHSP_BORROW_MEMBER_CODE));
			borrowMemberSP = ServiceExecuter.execute(borrowMemberSP);

			if (borrowMemberSP.isEmpty())
				throw new KSPException(ErrorConstants.OD13_errorCode, " Ödünç almak isteyen kurum sistemde tanımlı değil.");

			boolean talimatIsCreatedFlag = false;

			SP TakasbankMemberSP = new SP();
			TakasbankMemberSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			TakasbankMemberSP.put("MBR_TYPE_CODE", KSPConstants.TAKAS);
			TakasbankMemberSP = ServiceExecuter.execute(TakasbankMemberSP);

			if (TakasbankMemberSP.isEmpty())
				throw new KSPException("Takasbank Üye kodu bulunamadı.");

			SP TakasbankPoolAccountSP = new SP();
			TakasbankPoolAccountSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MBRACC_BY_CLASS);
			TakasbankPoolAccountSP.put("MEMBER_OID", TakasbankMemberSP.getAsString("MBR_OID"));
			TakasbankPoolAccountSP.put("ACC_CLASS", KSPConstants.TAKASBANK_OHSP_HAVUZ_HESABI);
			TakasbankPoolAccountSP = ServiceExecuter.execute(TakasbankPoolAccountSP);

			if (TakasbankPoolAccountSP.isEmpty())
				throw new KSPException("Takasbank Üye kodu bulunamadı.");

			SP investorSP = new SP();
			investorSP.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BANNED_STATUS);
			investorSP.put("MEMBER_ID", orderSP.getAsString(OhspConstants.OHSP_LEND_MEMBER_CODE));
			investorSP.put("ACC_NO", orderSP.getAsString(OhspConstants.OHSP_LEND_INVESTOR_ACCOUNT_NO));
			investorSP = ServiceExecuter.execute(investorSP);

			if (investorSP.getAsString("BANNED_STATUS").equals("B"))
				throw new KSPException(ErrorConstants.TM442_errorCode, "Hesabın bağlı bulunduğu sicil işlem yasaklı olmamalıdır.");

			investorSP.clear();
			investorSP.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BANNED_STATUS);
			investorSP.put("MEMBER_ID", orderSP.getAsString(OhspConstants.OHSP_BORROW_MEMBER_CODE));
			investorSP.put("ACC_NO", orderSP.getAsString(OhspConstants.OHSP_BORROW_INVESTOR_ACCOUNT_NO));
			investorSP = ServiceExecuter.execute(investorSP);

			if (investorSP.getAsString("BANNED_STATUS").equals("B"))
				throw new KSPException(ErrorConstants.TM442_errorCode, "Hesabın bağlı bulunduğu sicil işlem yasaklı olmamalıdır.");

			// SERBEST alt hesabın OID'si
			String serbestOid = OhspUtil.call_GET_SUBACCOUNT_SERVICE_BY_CODE(KSPConstants.SERBEST).getAsString("subAccOid");

			// OPSP alt hesabın OID'si
			String opspOid = OhspUtil.call_GET_SUBACCOUNT_SERVICE_BY_CODE(KSPConstants.ODUNC_HISSE_SENEDI_PIYASASI_ALT_HESABI)
					.getAsString("subAccOid");

			// OPTD alt hesabın OID'si
			String optdOid = OhspUtil.call_GET_SUBACCOUNT_SERVICE_BY_CODE(KSPConstants.ODUNC_ALICI_HISSE_SENEDI_PIYASASI_ALT_HESABI)
					.getAsString("subAccOid");

			////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
			// Emir tipi=R ise gönderen yatırımcının OHSP althesabında ilgili
			//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////// kıymetten
			//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////// en
			//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////// az
			//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////// sözleşmede
			//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////// belirtilen
			//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////// adet
			//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////// kadar
			//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////// bakiye
			//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////// olmalıdır.
			////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
			if (OhspConstants.OHSP_EMIR_TIPI_GERCEKLESME.equals(orderSP.getAsString(OhspConstants.OHSP_ORDER_TYPE))) {

				String isinMicOid = securitySP.getAsString("ISIN_MIC_OID");
				String addDefCodeOid = addDefCodeSP.getAsString("ADD_DEF_CODE_OID");
				SP spBalances = OhspUtil.call_INSTRUCTION_GET_ACCOUNT_BALANCES(lenderAccOid, opspOid, isinMicOid, addDefCodeOid);
				BigDecimal totalAmount = new BigDecimal("0");

				for (int i = 0; i < spBalances.getSize("BALANCE"); i++)
					totalAmount = totalAmount.add(spBalances.get("BALANCE", i, "BALANCE").toBigDecimal());

				if (transferAmount.compareTo(totalAmount) > 0)
					throw new KSPException(ErrorConstants.OD23_errorCode,
							" Gönderen yatırımcının OPSP alt hesabında en az transfer adedi kadar kıymet bulunmalıdır.");
			}

			if (transferAmount.compareTo(new BigDecimal(0)) > 0) {

				///////////////////////////////////////////////////////////////////////////////////////////////////////////
				// OHSP_CONTRACTS tablosunda belirtilen sözleşme tarihi ve
				/////////////////////////////////////////////////////////////////////////////////////////////////////////// sözleşme
				/////////////////////////////////////////////////////////////////////////////////////////////////////////// no'ya
				/////////////////////////////////////////////////////////////////////////////////////////////////////////// ait
				/////////////////////////////////////////////////////////////////////////////////////////////////////////// kayıt
				/////////////////////////////////////////////////////////////////////////////////////////////////////////// olup
				/////////////////////////////////////////////////////////////////////////////////////////////////////////// olmamasına
				/////////////////////////////////////////////////////////////////////////////////////////////////////////// bakılır
				// kayıt yoksa yeni kayıt yaratılır. Kayıt varsa var olan kayıt
				/////////////////////////////////////////////////////////////////////////////////////////////////////////// güncellenir
				///////////////////////////////////////////////////////////////////////////////////////////////////////////
				OhspContractMap exContract = OhspUtil.isOhspContractExist(contractDate.toString(), contractNr);
				OhspContractMap contract = null;

				if (null == exContract) {

					contract = new OhspContractMap();

					contract.setContractDate(new MKKDateTime(orderSP.getAsString(OhspConstants.OHSP_CONTRACT_DATE)).toString());
					contract.setContractNumber(new BigDecimal(orderSP.getAsString(OhspConstants.OHSP_CONTRACT_NUMBER)));
					contract.setLendMbrCodeOid(memberSP.getAsString("MBR_OID"));
					contract.setLendAccountNoOid(senderAccountSP.getAsString("ACC_OID"));
					contract.setBorrowMbrCodeOid(borrowMemberSP.getAsString("MBR_OID"));
					contract.setBorrowAccountNoOid(borrowAccountSP.getAsString("ACC_OID"));
					contract.setMaturityDate(maturityDate.toString());
					contract.setContractStateCode(OhspConstants.OHSP_CONTRACT_STATE_OPEN);
					contract.setMsgIdOid(orderSP.getAsString(OhspConstants.MESSAGE_MESSAGE_OID));
					contract.setMsgSeqNo(new BigDecimal(orderSP.getAsString(OhspConstants.OHSP_ORDER_INDEX)));
					contract.setLastCloseMsgIdOid(null);
					contract.setLastCloseMsgSeqNo(new BigDecimal(-1));
					contract.setCommission(new BigDecimal(orderSP.getAsString(OhspConstants.OHSP_COMMISSION)));
					contract.setRecordStatus(KSPConstants.STATUS_ACTIVE);
					contract.setValueDate(new MKKDateTime(orderSP.getAsString(OhspConstants.OHSP_VALUE_DATE)).toString());

					session.save(contract);
				}
				else {
					/////////////////////////////////////////////////////////////
					// Sözleşme kaydı varsa gerçekleşme mesajidsi boş olmalıdır
					/////////////////////////////////////////////////////////////
					if (!("".equals(exContract.getRealztnMsgIdOid()) || null == exContract.getRealztnMsgIdOid()))
						throw new KSPException(ErrorConstants.OD25_errorCode, "Gerçekleşme mesaj id alanı dolu olmamalıdır.");

					exContract.setRealztnMsgIdOid(orderSP.getAsString(OhspConstants.MESSAGE_MESSAGE_OID));
					exContract.setRealztnMsgSeqNo(new BigDecimal(orderSP.getAsString(OhspConstants.OHSP_ORDER_INDEX)));
					session.update(exContract);
				}

				///////////////////////////////////////////////////////////////////////////////////////////////////////////
				// OHSP_CONTRACTS tablosunda belirtilen sözleşme tarihi ve
				/////////////////////////////////////////////////////////////////////////////////////////////////////////// sözleşme
				/////////////////////////////////////////////////////////////////////////////////////////////////////////// no'ya
				/////////////////////////////////////////////////////////////////////////////////////////////////////////// ait
				/////////////////////////////////////////////////////////////////////////////////////////////////////////// kayıt
				/////////////////////////////////////////////////////////////////////////////////////////////////////////// yoksa
				/////////////////////////////////////////////////////////////////////////////////////////////////////////// OHSP_TRANSACTIONS
				// tablosuna hareket kaydı atılır.
				///////////////////////////////////////////////////////////////////////////////////////////////////////////
				OhspTransactionMap transaction = new OhspTransactionMap();
				if (null == exContract) {
					transaction.setContractNoOid(contract.getObjid());
					transaction.setContractDate(new MKKDateTime(orderSP.getAsString(OhspConstants.OHSP_CONTRACT_DATE)).toString());
					transaction.setProcessType(OhspConstants.OHSP_TRANSACTION_OPEN);
					// transaction.setProcessDate(new MKKDate().toString());
					transaction.setProcessDate(valueDate.toString());
					transaction.setMsgIdOid(orderSP.getAsString(OhspConstants.MESSAGE_MESSAGE_OID));
					transaction.setMsgSeqNo(new BigDecimal(orderSP.getAsString(OhspConstants.OHSP_ORDER_INDEX)));
					transaction.setIsinMicOid(securitySP.getAsString("ISIN_MIC_OID"));
					transaction.setAddDefCodeOid(addDefCodeSP.getAsString("ADD_DEF_CODE_OID"));
					transaction.setAmount(new BigDecimal(orderSP.getAsString(OhspConstants.OHSP_AMOUNT)));
					transaction.setRecordStatus(KSPConstants.STATUS_ACTIVE);
					session.save(transaction);
				}

				if (OhspConstants.OHSP_EMIR_TIPI_GERCEKLESME.equals(orderSP.getAsString(OhspConstants.OHSP_ORDER_TYPE))) {

					instruction.clear();
					instruction.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);
					instruction.put("MKK_INST_ID", orderSP.getAsString(OhspConstants.OHSP_INSTRUCTION_NO));
					instruction.put("MKK_INST_SEQ_NO", instructionIndex);
					instruction.put("MKK_INST_CODE_OID",
							(OhspUtil.call_FIND_INSTRUCTION_CODE_OID_FROM_CODE(KSPConstants.ODUNC_HISSE_SENEDI_PIYASASI_TRANSFER_TALIMATI))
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
					instruction.put("MKK_INST_TO_MEMBER_OID", TakasbankMemberSP.getAsString("MBR_OID"));
					instruction.put("MKK_INST_FROM_ACC_OID", senderAccountSP.getAsString("ACC_OID"));
					instruction.put("MKK_INST_TO_ACC_OID", TakasbankPoolAccountSP.getAsString("ACC_OID"));
					instruction.put("MKK_INST_ISINMIC_OID", securitySP.getAsString("ISIN_MIC_OID"));
					instruction.put("MKK_INST_FROM_SUB_OID", opspOid);
					instruction.put("MKK_INST_TO_SUB_OID", serbestOid);
					instruction.put("MKK_INST_CSD_PRIORITY", "1");
					instruction.put("MKK_INST_MSG_SEQ_NO", orderSP.getAsString(OhspConstants.OHSP_ORDER_INDEX));
					instruction.put("MKK_INST_MSG_ID_OID", orderSP.getAsString(OhspConstants.MESSAGE_MESSAGE_OID));

					ServiceExecuter.execute(instruction);

					instruction.clear();
					instruction.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);
					instruction.put("MKK_INST_ID", orderSP.getAsString(OhspConstants.OHSP_INSTRUCTION_NO));
					instructionIndex = instructionIndex.add(new BigDecimal(1));
					instruction.put("MKK_INST_SEQ_NO", instructionIndex);
					instruction.put("MKK_INST_CODE_OID",
							(OhspUtil.call_FIND_INSTRUCTION_CODE_OID_FROM_CODE(KSPConstants.ODUNC_HISSE_SENEDI_PIYASASI_AKTARIM_TALIMATI))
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
					instruction.put("MKK_INST_FROM_MEMBER_OID", TakasbankMemberSP.getAsString("MBR_OID"));
					instruction.put("MKK_INST_TO_MEMBER_OID", borrowMemberSP.getAsString("MBR_OID"));
					instruction.put("MKK_INST_FROM_ACC_OID", TakasbankPoolAccountSP.getAsString("ACC_OID"));
					instruction.put("MKK_INST_TO_ACC_OID", borrowAccountSP.getAsString("ACC_OID"));
					instruction.put("MKK_INST_ISINMIC_OID", securitySP.getAsString("ISIN_MIC_OID"));
					instruction.put("MKK_INST_FROM_SUB_OID", serbestOid);
					instruction.put("MKK_INST_TO_SUB_OID", serbestOid);
					instruction.put("MKK_INST_CSD_PRIORITY", "1");
					instruction.put("MKK_INST_MSG_SEQ_NO", orderSP.getAsString(OhspConstants.OHSP_ORDER_INDEX));
					instruction.put("MKK_INST_MSG_ID_OID", orderSP.getAsString(OhspConstants.MESSAGE_MESSAGE_OID));

					SP outSP = new SP();
					outSP = ServiceExecuter.execute(instruction);

					if (null == exContract) {
						transaction.setInstCodeOid(outSP.getAsString("MKK_INST_OID"));
						session.update(transaction);
					}

					talimatIsCreatedFlag = true;
				}
			}

			if (OhspConstants.OHSP_EMIR_TIPI_GERCEKLESME.equals(orderSP.getAsString(OhspConstants.OHSP_ORDER_TYPE))) {

				// Bloke Adeti > 0 ise Talimat Oluşturulur
				if (blockAmount.compareTo(new BigDecimal(0)) > 0) {
					instruction.clear();
					instruction.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);
					instruction.put("MKK_INST_ID", orderSP.getAsString(OhspConstants.OHSP_INSTRUCTION_NO));
					if (talimatIsCreatedFlag)
						instructionIndex = instructionIndex.add(new BigDecimal(1));
					instruction.put("MKK_INST_SEQ_NO", instructionIndex);
					instruction.put("MKK_INST_CODE_OID",
							(OhspUtil.call_FIND_INSTRUCTION_CODE_OID_FROM_CODE(KSPConstants.ODUNC_HISSE_SENEDI_PIYASASI_TEMDIT_BLOKAJI))
									.getAsString("MKK_INST_CODE_OID"));
					instruction.put("MKK_INST_DATE", new MKKDateTime(true).toDateString());
					instruction.put("MKK_INST_ADD_DEF_CODE_OID", addDefCodeSP.getAsString("ADD_DEF_CODE_OID"));
					instruction.put("MKK_INST_STATUS", KSPConstants.ANLIK);
					instruction.put("MKK_INST_TIME", new MKKDateTime(false).toTimeString());
					instruction.put("MKK_INST_AMOUNT", blockAmount);
					instruction.put("MKK_INST_REMAINDER", blockAmount);
					instruction.put("MKK_INST_START_DATE", new MKKDateTime(true).toDateString());
					instruction.put("MKK_INST_START_TIME", new MKKDateTime(false).toTimeString());
					instruction.put("MKK_INST_END_DATE", valueDate.toString());
					instruction.put("MKK_INST_END_TIME", KSPConstants.DEFAULT_INST_END_TIME);
					instruction.put("MKK_INST_PIECED", "N");
					instruction.put("MKK_INST_PRIORITY", 50);
					instruction.put("MKK_INST_FROM_MEMBER_OID", borrowMemberSP.getAsString("MBR_OID"));
					instruction.put("MKK_INST_TO_MEMBER_OID", borrowMemberSP.getAsString("MBR_OID"));
					instruction.put("MKK_INST_FROM_ACC_OID", borrowAccountSP.getAsString("ACC_OID"));
					instruction.put("MKK_INST_TO_ACC_OID", borrowAccountSP.getAsString("ACC_OID"));
					instruction.put("MKK_INST_ISINMIC_OID", securitySP.getAsString("ISIN_MIC_OID"));
					instruction.put("MKK_INST_FROM_SUB_OID", serbestOid);
					instruction.put("MKK_INST_TO_SUB_OID", optdOid);
					instruction.put("MKK_INST_CSD_PRIORITY", "1");
					instruction.put("MKK_INST_MSG_SEQ_NO", orderSP.getAsString(OhspConstants.OHSP_ORDER_INDEX));
					instruction.put("MKK_INST_MSG_ID_OID", orderSP.getAsString(OhspConstants.MESSAGE_MESSAGE_OID));

					ServiceExecuter.execute(instruction);

				}

				// İptal Adeti > 0 ise Talimat Oluşturulur
				if (cancelAmount.compareTo(new BigDecimal(0)) > 0) {
					instruction.clear();
					instruction.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);
					instruction.put("MKK_INST_ID", orderSP.getAsString(OhspConstants.OHSP_INSTRUCTION_NO));
					if (talimatIsCreatedFlag)
						instructionIndex = instructionIndex.add(new BigDecimal(1));
					instruction.put("MKK_INST_SEQ_NO", instructionIndex);
					instruction.put("MKK_INST_CODE_OID",
							(OhspUtil.call_FIND_INSTRUCTION_CODE_OID_FROM_CODE(KSPConstants.ODUNC_ON_TEKLIF_BLOKAJA_ALMA_TALIMAT_IPTALI))
									.getAsString("MKK_INST_CODE_OID"));
					instruction.put("MKK_INST_DATE", new MKKDateTime(true).toDateString());
					instruction.put("MKK_INST_ADD_DEF_CODE_OID", addDefCodeSP.getAsString("ADD_DEF_CODE_OID"));
					instruction.put("MKK_INST_STATUS", KSPConstants.ANLIK);
					instruction.put("MKK_INST_TIME", new MKKDateTime(false).toTimeString());
					instruction.put("MKK_INST_AMOUNT", cancelAmount);
					instruction.put("MKK_INST_REMAINDER", cancelAmount);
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
					instruction.put("MKK_INST_FROM_SUB_OID", opspOid);
					instruction.put("MKK_INST_TO_SUB_OID", serbestOid);
					instruction.put("MKK_INST_CSD_PRIORITY", "1");
					instruction.put("MKK_INST_MSG_SEQ_NO", orderSP.getAsString(OhspConstants.OHSP_ORDER_INDEX));
					instruction.put("MKK_INST_MSG_ID_OID", orderSP.getAsString(OhspConstants.MESSAGE_MESSAGE_OID));

					ServiceExecuter.execute(instruction);
				}
			}

			if (OhspConstants.OHSP_EMIR_TIPI_ILERI_VALORLU_SOZLESME.equals(orderSP.getAsString(OhspConstants.OHSP_ORDER_TYPE))) {

				// İptal Adeti > 0 ise Talimat Oluşturulur
				if (cancelAmount.compareTo(new BigDecimal(0)) > 0) {
					instruction.clear();
					instruction.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);
					instruction.put("MKK_INST_ID", orderSP.getAsString(OhspConstants.OHSP_INSTRUCTION_NO));
					if (talimatIsCreatedFlag)
						instructionIndex = instructionIndex.add(new BigDecimal(1));
					instruction.put("MKK_INST_SEQ_NO", instructionIndex);
					instruction.put("MKK_INST_CODE_OID",
							(OhspUtil.call_FIND_INSTRUCTION_CODE_OID_FROM_CODE(KSPConstants.ODUNC_ON_TEKLIF_BLOKAJA_ALMA_TALIMAT_IPTALI))
									.getAsString("MKK_INST_CODE_OID"));
					instruction.put("MKK_INST_DATE", new MKKDateTime(true).toDateString());
					instruction.put("MKK_INST_ADD_DEF_CODE_OID", addDefCodeSP.getAsString("ADD_DEF_CODE_OID"));
					instruction.put("MKK_INST_STATUS", KSPConstants.ANLIK);
					instruction.put("MKK_INST_TIME", new MKKDateTime(false).toTimeString());
					instruction.put("MKK_INST_AMOUNT", cancelAmount);
					instruction.put("MKK_INST_REMAINDER", cancelAmount);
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
					instruction.put("MKK_INST_FROM_SUB_OID", opspOid);
					instruction.put("MKK_INST_TO_SUB_OID", serbestOid);
					instruction.put("MKK_INST_CSD_PRIORITY", "1");
					instruction.put("MKK_INST_MSG_SEQ_NO", orderSP.getAsString(OhspConstants.OHSP_ORDER_INDEX));
					instruction.put("MKK_INST_MSG_ID_OID", orderSP.getAsString(OhspConstants.MESSAGE_MESSAGE_OID));

					ServiceExecuter.execute(instruction);
				}
			}

			session.flush();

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