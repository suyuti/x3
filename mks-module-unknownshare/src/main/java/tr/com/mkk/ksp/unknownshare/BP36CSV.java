package tr.com.mkk.ksp.unknownshare;

import java.math.BigDecimal;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.MessageDetailUtil;
import tr.com.mkk.ksp.common.csv.CsvReader;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.unknownshare.internal.UnknownShareConstants;
import tr.com.mkk.ksp.unknownshare.internal.UnknownShareUtil;
import tr.com.mkk.ksp.unknownshare.orm.DIBSTransmission;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * @author vdogan
 * @ex-author meroglu
 *
 *            BP36 DIBS GECIS AKTARIM GIRIS CVS
 *
 */
@Component(name = MksComponent.UnknownShare)
public class BP36CSV implements KSPConstants, ErrorConstants {
	/**
	 * BP36CSV_DIBS_TRANSITION_PROCESS
	 * 
	 * @param spBag girdi parametrelerini tutan HashMap nesnesi
	 * @return çıktı parametrelerini tutan HashMap nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.BP36CSV_DIBS_TRANSITION_PROCESS, queueName = "UNKNOWN_SHARE_QUEUE")
	public SP bpDibsTransitionCSVProcess(SP spin) throws KSPException {

		boolean hasPrivilage = false;
		Session session = null;
		BigDecimal orderNo = new BigDecimal(spin.get("ORDER_NO").toString());
		String orderIndex = spin.getAsString("ORDER_INDEX");
		String msgOid = spin.getAsString("MESSAGE_OID");
		String rcvMbrCode = spin.get("RECV_CODE").toString(); // alıcı üye
		String ISIN = spin.get("ISIN_CODE").toString();
		String MIC = spin.get("MIC_CODE").toString();
		String addDefCode = spin.get("ADD_DEF").toString();
		String invRegNo = spin.get("INV_REG_NO").toString(); // yatırımcı sicil
																// no
		String csdAccNo = spin.get("CSD_ACC_NO").toString(); // yatırımcı hesap
																// no
		BigDecimal amount = new BigDecimal(spin.get("AMOUNT").toString());
		String userCode = spin.getAsString("SENDER"); // işlemi yapan kullanıcı
		String userMbrCode = spin.getAsString("SENDER_MEMBER"); // işlemi yapan
																// üye
		String userType = spin.getAsString("SENDER_TYPE"); // Kullanıcı tipi
		String messagePurpose = spin.getAsString("PURPOSE");
		String messageType = spin.getAsString("TYPE");
		String invTaxNo = spin.getAsString("INV_TAX_NO");
		String secBuyDate = spin.getAsString("ISIN_MIC_BUY_DATE");
		String secBuyPrice = spin.getAsString("ISIN_MIC_BUY_PRICE");
		String taxRate = spin.getAsString("TAX_RATIO");

		try {
			session = HibernateUtil.getSession();

			SP receiverMemberSP = new SP();
			receiverMemberSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);
			receiverMemberSP.put("MEMBER_ID", rcvMbrCode);
			receiverMemberSP.put("MIC_CODE", MIC);
			receiverMemberSP.put("USER_TYPE", userType);
			receiverMemberSP.put("MSG_TYPE", messageType);
			receiverMemberSP.put("MSG_FUNCTION", messagePurpose);
			receiverMemberSP.put("SEND_OR_RECEIVE", RECEIVER);
			receiverMemberSP = ServiceExecuter.execute(receiverMemberSP);
			String rcvMbrObjId = receiverMemberSP.getAsString("MBR_OID");

			SP securitySP = new SP();
			securitySP.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_ISIN_MIC);
			securitySP.put("ISIN", ISIN);
			securitySP.put("MIC", MIC);
			securitySP.put("USER_TYPE", userType);
			securitySP.put("MSG_TYPE", messageType);
			securitySP.put("MSG_FUNCTION", messagePurpose);
			ServiceExecuter.execute(securitySP);

			SP secClassSP = new SP();
			secClassSP.put("ISIN", ISIN);
			secClassSP.setServiceName(MksServiceEnum.SEC_GET_SEC_CLASS);
			secClassSP = ServiceExecuter.execute(secClassSP);
			if (!secClassSP.getAsString("SEC_CLASS_CODE").equals(DIBS))
				throw new KSPException(ErrorConstants.DB018_errorCode, "Kıymet sınıfı DB olmalıdır.");

			SP secAddDef = new SP();
			secAddDef.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_SEC_ADDEF);
			secAddDef.put("ADD_DEF_CODE", addDefCode);
			secAddDef.put("USER_TYPE", userType);
			secAddDef.put("MSG_TYPE", messageType);
			secAddDef.put("MSG_FUNCTION", messagePurpose);
			secAddDef.put("SENDER_RECEIVER", KSPConstants.SENDER);
			secAddDef.put("MBR_ID", userMbrCode);
			String addDefObjId = ServiceExecuter.execute(secAddDef).getAsString("ADD_DEF_CODE_OID");

			// Yatırımcı sicil numarası hesaba ait olmalıdır, Y001
			SP accountSP = new SP();
			accountSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_ACCOUNT);
			accountSP.put("ACC_NO", "DBDEPO");
			accountSP.put("USER_TYPE", userType);
			accountSP.put("MSG_TYPE", messageType);
			accountSP.put("MSG_FUNCTION", messagePurpose);
			accountSP.put("MEMBER_ID", rcvMbrCode);
			accountSP.put("SEND_OR_RECEIVE", KSPConstants.SENDER);
			accountSP = ServiceExecuter.execute(accountSP);
			String rcvaccountObjId = accountSP.getAsString("ACC_OID");

			// Y179
			accountSP.clear();
			accountSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_ACCOUNT);
			accountSP.put("ACC_NO", csdAccNo);
			accountSP.put("USER_TYPE", userType);
			accountSP.put("MSG_TYPE", messageType);
			accountSP.put("MSG_FUNCTION", messagePurpose);
			accountSP.put("MEMBER_ID", rcvMbrCode);
			accountSP.put("SEND_OR_RECEIVE", KSPConstants.RECEIVER);
			accountSP = ServiceExecuter.execute(accountSP);
			String invaccountObjId = accountSP.getAsString("ACC_OID");

			// Alıcı Hesap Hesap Islem durumu acik olmalidir, Y077
			accountSP.clear();
			accountSP.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
			accountSP.put("OID", rcvaccountObjId);
			accountSP = ServiceExecuter.execute(accountSP);
			String accountStat = accountSP.getAsString("ACC_OP_STAT");
			if (accountStat.equals("P"))
				throw new KSPException(ErrorConstants.Y077_errorCode, "Alıcı Hesap İşlem Durumu Açık Olmalıdır.");

			SP imobjidSP = new SP();
			imobjidSP.put("MSG_TYPE", messageType);
			imobjidSP.put("MSG_FUNCTION", messagePurpose);
			imobjidSP.put("USER_TYPE", userType);
			imobjidSP.put("ISIN", ISIN);
			imobjidSP.put("MIC", MIC);
			imobjidSP.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_ISIN_MIC);
			String isinMicObjId = ServiceExecuter.execute(imobjidSP).getAsString("ISIN_MIC_OID");

			SP mbrobjidSP = new SP();
			mbrobjidSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			mbrobjidSP.put("MEMBER_ID", rcvMbrCode);
			String rcvmemberObjId = ServiceExecuter.execute(mbrobjidSP).getAsString("MBR_OID");

			String subAccSERB = UnknownShareUtil.getSubAccountFromCode(KSPConstants.SERBEST).getAsString("subAccOid");

			String accDBDepo = UnknownShareUtil.validateAccount(rcvMbrCode, "DBDEPO", userType, KSPConstants.BILINMEYEN_PAYLAR,
					UnknownShareConstants.PURPOSE_DIBS_TRANSITION_APPROVE, KSPConstants.SENDER, MIC).getAsString("ACC_OID");

			BigDecimal balance = new BigDecimal(
					UnknownShareUtil.getBalance(addDefObjId, rcvaccountObjId, subAccSERB, isinMicObjId, rcvmemberObjId).getAsString("BALANCE"));
			if (balance.compareTo(amount) < 0)
				throw new KSPException(ErrorConstants.DB030_errorCode, "Alıcı Üyenin DBDEPO Hesabındaki bakiye, CSV dosyası ile iletilen " +
						"MIC+ISIN+EKtanım bazında toplam adeti karşılamalıdır.");

			// Yatirimci Hesap Sinifi 1,2,3,4 veya 10 olmalidir. Y302
			accountSP.clear();
			accountSP.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
			accountSP.put("OID", invaccountObjId);
			accountSP = ServiceExecuter.execute(accountSP);
			String accountClass = accountSP.getAsString("ACC_CLASS");
			if (!accountClass.equals("1") && !accountClass.equals("2") && !accountClass.equals("3")
					&& !accountClass.equals("4") && !accountClass.equals("10")) {
				throw new KSPException(ErrorConstants.Y302_errorCode, "Yatırımcı Hesap Sınıfı 1,2,3,4 veya 10 Olmalıdır.");
			}

			String invRegNoObjId = "";

			if (StringUtils.isNotEmpty(invRegNo)) {

				SP invSP = UnknownShareUtil.getInvestorByRegNo(new BigDecimal(invRegNo));
				invRegNoObjId = invSP.getAsString("INV_OID");

				SP temp = new SP();
				temp.setServiceName(MksServiceEnum.IS_INVESTOR_DEFINED_IN_MBR_BY_OID);
				temp.put("REGISTRY_NO_OID", invRegNoObjId);
				temp.put("MBR_ID_OID", rcvmemberObjId);
				temp.put("ACC_OID", invaccountObjId);

				temp = ServiceExecuter.execute(temp);

				if (!(temp.getAsString("RESULT").equals("TRUE")))
					throw new KSPException(ErrorConstants.Y216_errorCode, "Yatırımcı sicil numarası üye koduna ve hesap numarasına ait olmalıdır. ");

				// Sicil no ile birlikte vergi kimlik no da iletilmişse, yerli
				// ise 11 hane, yabancı ise 10 hane kontrolü yapılır
				if (StringUtils.isNotEmpty(invTaxNo)) {

					if (!StringUtils.isNumeric(invTaxNo))
						throw new KSPException(ErrorConstants.TM297_errorCode,
								"Vergi numarası iletilmiş ise; Vergi No nümerik olmalı ve alanın uzunluğu 10 olmalıdır. ");

					// yatırımcı yerli ve gerçek ise
					if (invSP.getAsString("FOREIGN_FLAG").equals(KSPConstants.UYRUK_YERLI) &&
							invSP.getAsString("GERCEK_TUZEL").equals(KSPConstants.KIMLIK_GERCEK)) {
						if (invTaxNo.trim().length() != 11) {
							throw new KSPException(ErrorConstants.TM546_errorCode,
									"Vergi numarası iletilmiş ise; Vergi No nümerik olmalı ve alanın uzunluğu 11 olmalıdır. ");
						}
					}
					else {
						if (spin.getAsString("INV_TAX_NO").trim().length() != 10) {
							throw new KSPException(ErrorConstants.TM297_errorCode,
									"Vergi numarası iletilmiş ise; Vergi No nümerik olmalı ve alanın uzunluğu 10 olmalıdır. ");
						}
					}
				}
			}

			/* BP36 Giris Kaydi Yaratilir. */
			DIBSTransmission trans = new DIBSTransmission();
			trans.setAddDefOid(addDefObjId);
			trans.setAmount(amount);
			trans.setIsinMicOid(isinMicObjId);
			trans.setRcvMbrOid(rcvMbrObjId);
			BigDecimal refNo = new BigDecimal(UnknownShareUtil.getRefNo("SEQ_DIBS_TRNS_REF_NO"));
			trans.setRefNo(refNo);
			trans.setOpStat(KSPConstants.BP_ENTER);
			trans.setMsgIdOid(msgOid);
			trans.setMsgSeqNo(orderNo);
			trans.setCsdAccIdOid(invaccountObjId);
			trans.setInvRegNoOid(invRegNoObjId);

			session.save(trans);
			session.flush();

			UnknownShareUtil.setTaxInfos(msgOid, orderNo.toString(), invTaxNo, secBuyDate, secBuyPrice, taxRate);

			spin.put(UnknownShareConstants.REF_NO, trans.getRefNo().toString());

			try {
				UnknownShareUtil.hasPrivilege(userCode, userMbrCode, KSPConstants.BILINMEYEN_PAYLAR,
						UnknownShareConstants.PURPOSE_DIBS_TRANSITION_APPROVE);
				hasPrivilage = true;
			}
			catch (KSPException ex) {
				hasPrivilage = false;
			}

			if (hasPrivilage) {

				spin.remove("MSG_FUNCTION_OID");
				spin.put("PURPOSE", UnknownShareConstants.PURPOSE_DIBS_TRANSITION_APPROVE);

				String instCodeOid = UnknownShareUtil.findInstCodeOidByCode(KSPConstants.DIBS_GECIS_AKTARIM_TALIMATI)
						.getAsString("MKK_INST_CODE_OID");

				SP createInstructionSP = new SP();
				createInstructionSP.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);
				createInstructionSP.put("MKK_INST_ID", HibernateUtil.sequenceGenerator("SEQ_INSTRUCTION_ID"));
				createInstructionSP.put("MKK_INST_SEQ_NO", "1");
				createInstructionSP.put("MKK_INST_CODE_OID", instCodeOid);
				createInstructionSP.put("MKK_INST_DATE", new MKKDateTime(true).toDateString());
				createInstructionSP.put("MKK_INST_TIME", new MKKDateTime(false).toTimeString());
				createInstructionSP.put("MKK_INST_ADD_DEF_CODE_OID", trans.getAddDefOid());
				createInstructionSP.put("MKK_INST_STATUS", KSPConstants.BAKIYE_HAZIR);
				createInstructionSP.put("MKK_INST_AMOUNT", trans.getAmount());
				createInstructionSP.put("MKK_INST_REMAINDER", trans.getAmount());
				createInstructionSP.put("MKK_INST_START_DATE", new MKKDateTime(true).toDateString());
				createInstructionSP.put("MKK_INST_START_TIME", new MKKDateTime(false).toTimeString());
				createInstructionSP.put("MKK_INST_END_DATE", new MKKDateTime(true).toDateString());
				createInstructionSP.put("MKK_INST_END_TIME", KSPConstants.DEFAULT_INST_END_TIME);
				createInstructionSP.put("MKK_INST_PIECED", "N");
				createInstructionSP.put("MKK_INST_PRIORITY", new BigDecimal(50));
				createInstructionSP.put("MKK_INST_FROM_MEMBER_OID", trans.getRcvMbrOid());
				createInstructionSP.put("MKK_INST_TO_MEMBER_OID", trans.getRcvMbrOid());
				createInstructionSP.put("MKK_INST_ISINMIC_OID", trans.getIsinMicOid());
				createInstructionSP.put("MKK_INST_FROM_ACC_OID", accDBDepo);
				createInstructionSP.put("MKK_INST_TO_ACC_OID", trans.getCsdAccIdOid());
				createInstructionSP.put("MKK_INST_FROM_SUB_OID", subAccSERB);
				createInstructionSP.put("MKK_INST_TO_SUB_OID", subAccSERB);
				createInstructionSP.put("MKK_INST_MSG_ID_OID", trans.getMsgIdOid());
				createInstructionSP.put("MKK_INST_MSG_SEQ_NO", trans.getMsgSeqNo());
				createInstructionSP.put("MKK_INST_CSD_PRIORITY", "0");

				createInstructionSP = ServiceExecuter.execute(createInstructionSP);

				spin.putAll(createInstructionSP);
				spin.put("TO_ACC_OID", accDBDepo);
				spin.put("TO_SUB_ACC_OID", subAccSERB);
				spin.put("ADD_DEF_CODE_OID", trans.getAddDefOid());
				spin.put("ISINMIC_OID", trans.getIsinMicOid());
				spin.put("FROM_ACC_OID", trans.getCsdAccIdOid());

				trans.setOpStat(KSPConstants.BP_APPROVE);
				trans.setMsgIdOid(msgOid);
				session.update(trans);
				session.flush();
			}

			UnknownShareUtil.callNotification(spin, orderIndex, ErrorConstants._0000_errorCode, "Hatasız Kaydedilmiştir", false);
			MessageDetailUtil.createMessageDetailWithNewTrx(msgOid, orderNo.toString(), spin.getAsString("CSV_ROW"), null);

		}
		catch (KSPException e) {
			MessageDetailUtil.createMessageDetailWithNewTrx(msgOid, orderNo.toString(), spin.getAsString("CSV_ROW"), e);
			UnknownShareUtil.callNotification(spin, spin.getAsString("ORDER_INDEX"), e.getCode(), e.getMessage(), true);
			ExceptionHandler.throwException(e);
		}
		catch (Exception e) {
			MessageDetailUtil.createMessageDetailWithNewTrx(msgOid, orderNo.toString(), spin.getAsString("CSV_ROW"),
					new KSPException(ErrorConstants.SYS0_errorCode, e.getMessage()));
			UnknownShareUtil.callNotification(spin, spin.getAsString("ORDER_INDEX"), ErrorConstants.SYS0_errorCode, e.getMessage(), true);
			throw (new KSPException(ErrorConstants.SYS0_errorCode, e.getMessage()));
		}
		finally {

		}
		return spin;
	}

	/**
	 * BP36CSV_DIBS_TRANSITION
	 * 
	 * @param spBag girdi parametrelerini tutan HashMap nesnesi
	 * @return çıktı parametrelerini tutan HashMap nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.BP36CSV_DIBS_TRANSITION)
	public SP bpDibsTransitionCSV(SP spin) throws KSPException {
		SP spout = new SP();
		CsvReader csv = null;

		try {
			String msgOID = spin.getAsString("MESSAGE_OID");
			String messageId = spin.getAsString("MESSAGE_ID");
			String sendRef = spin.getAsString("SENDER_REFERENCE");
			String sendMember = spin.getAsString("SENDER_MEMBER");
			String purpose = spin.getAsString("PURPOSE");
			String sender = spin.getAsString("SENDER");
			String type = spin.getAsString("TYPE");
			String receiver = spin.getAsString("RECEIVER");
			String senderType = spin.getAsString("SENDER_TYPE");
			csv = CsvReader.parse(spin.getAsString("CSV"));

			SP spService = new SP();
			spService.put("MESSAGE_OID", msgOID);
			spService.put("MESSAGE_ID", messageId);
			spService.put("SENDER", sender);
			spService.put("RECEIVER", receiver);
			spService.put("PURPOSE", purpose);
			spService.put("TYPE", type);
			spService.put("SENDER_TYPE", senderType);
			spService.put("SENDER_REFERENCE", sendRef);
			spService.put("SENDER_MEMBER", sendMember);

			String csvRow = null;

			while (csv.readRecord()) {
				String seqNo = csv.get(0); // Emir Sira No, Zorunlu
				String receiverCode = csv.get(1); // Alici Uye Kodu, Zorunlu
				String micCode = csv.get(2); // MIC Kodu, Zorunlu
				String isinCode = csv.get(3); // ISIN Kodu, Zorunlu
				String addDef = csv.get(4); // Ek Tanim, Zorunlu
				String invRegNo = csv.get(5); // Yatirimci Sicil No, Opsiyonel
				String csdAccNo = csv.get(6); // Yatirimci Hesap No, Zorunlu
				String amount = csv.get(7); // Adet, Zorunlu
				String invTaxNum = csv.get(8); // Yatirimci Vergi Kimlik No,
												// Opsiyonel
				String isinmicDate = csv.get(9); // Kiymet Alis Tarihi,
													// Opsiyonel
				String isinmicCost = csv.get(10); // Kiymet Alis Bedeli,
													// Opsiyonel
				String taxRatio = csv.get(11); // Vergi Oranı, Opsiyonel

				csvRow = csv.getRawRecord();

				if (!isinmicDate.equals("")) {
					String opDate = new MKKDateTime(true).toDateString();

					if (isinmicDate.compareTo(opDate) > 0) {
						MessageDetailUtil.createMessageDetailWithNewTrx(msgOID, seqNo, csvRow,
								new KSPException(DB027_errorCode, "Alış Tarihi Güncel Tarihten Büyük Olamaz."));
						continue;
					}
				}

				spService.put("ORDER_INDEX", seqNo);
				spService.put("ORDER_NO", seqNo);
				spService.put("RECV_CODE", receiverCode);
				spService.put("MIC_CODE", micCode);
				spService.put("ISIN_CODE", isinCode);
				spService.put("ADD_DEF", addDef);
				spService.put("INV_REG_NO", invRegNo);
				spService.put("CSD_ACC_NO", csdAccNo);
				spService.put("AMOUNT", amount);
				spService.put("INV_TAX_NO", invTaxNum);
				spService.put("ISIN_MIC_BUY_DATE", isinmicDate);
				spService.put("ISIN_MIC_BUY_PRICE", isinmicCost);
				spService.put("TAX_RATIO", taxRatio);
				spService.put("CSV_ROW", csvRow);
				spService.setServiceName(MksServiceEnum.BP36CSV_DIBS_TRANSITION_PROCESS);

				if (CacheUtil.getGeneralParamByKeyCode("BP36_CSV_PARALLEL_PROCESS", "Y").getKeyValue().equals(KSPConstants.EVET)) {
					ServiceExecuter.executeInQueue(spService, JMSConstants.WEBLOGIC_JMS_UNKNOWN_SHARE_QUEUE);
				}
				else {
					ServiceExecuter.executeInNewTx(spService);
				}
			}
		}
		catch (Exception ex) {
			MkkLogger.log(MkkLevel.WARN, null, ex);
		}
		finally {
			if (csv != null) {
				csv.close();
			}
		}

		return spout;
	}
}