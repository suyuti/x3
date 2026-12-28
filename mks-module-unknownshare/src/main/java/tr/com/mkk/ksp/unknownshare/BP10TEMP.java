package tr.com.mkk.ksp.unknownshare;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_CLASS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_APPROVED;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BALANCE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CSV_ROW;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DET_CLASS_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FROM_ACC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FROM_CSV;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INV_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INV_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INV_REG_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INV_TAX_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISINMIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISR_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISR_MBR_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MIC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_FUNCTION_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_INDEX;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RCV_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RCV_MBR_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REASON_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REF_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEC_BUY_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEC_BUY_PRICE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEQ_INSTRUCTION_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SUB_ACC_SERB_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TAX_RATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TO_ACC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TO_SUB_ACC_OID;
import static tr.com.mkk.ksp.unknownshare.internal.UnknownShareConstants.SEQ_UNKNOWN_REF_NO;

import java.math.BigDecimal;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.EntityUtil;
import tr.com.mkk.ksp.common.MessageDetailUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.unknownshare.internal.UnknownShareConstants;
import tr.com.mkk.ksp.unknownshare.internal.UnknownShareUtil;
import tr.com.mkk.ksp.unknownshare.orm.UnknownShare;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * Bilinmeyen Paylar işlemleri kapsamında yer alan "Dönüşüm Bilgilerinin İletilmesi" ekranının fonksiyonlarını çalıştıran metotların classı.
 * 
 * @author vdogan
 * @ex-author buner
 */
@Component(name = MksComponent.UnknownShare)
public class BP10TEMP {
	//Common error notifications
	private static final String ERR_NOTIF_KEY_THERE_IS_TAX_MUST_BE_NUMERIC_N_10_DIGIT = "Vergi numarası iletilmiş ise; Vergi No nümerik olmalı ve alanın uzunluğu 10 olmalıdır. ";
	private static final String ERR_NOTIF_KEY_THERE_IS_TAX_MUST_BE_NUMERIC_N_10_DIGIT_OR_11_DIGIT = "Vergi numarası iletilmiş ise; Vergi No nümerik olmalı ve alanın uzunluğu 10 yada 11 olmalıdır. ";
	
	public static void validatorNewBP10(SP spin) throws KSPException {

		if (StringUtils.isEmpty(spin.get(PARAM_KEY_ISR_MBR_ID).toString())) 
			throw new KSPException(ErrorConstants.U061_errorCode, "İhraçcı üye kodu bilgisi dolu olmalıdır.");
		
		if (StringUtils.isEmpty(spin.get(PARAM_KEY_RCV_MBR_ID).toString()))
			throw new KSPException(ErrorConstants.TM09_errorCode, "Alıcı üye Kodu bilgisi dolu olmalıdır.");
		
		if (StringUtils.isEmpty(spin.get(PARAM_KEY_ISIN).toString()))
			throw new KSPException(ErrorConstants.H073_errorCode, "ISIN bilgisi dolu olmalıdır.");
		
		if (StringUtils.isEmpty(spin.get(PARAM_KEY_MIC).toString()))
			throw new KSPException(ErrorConstants.H002_errorCode, "MIC bilgisi dolu olmalıdır.");
		
		if (StringUtils.isEmpty(spin.get(PARAM_KEY_ADD_DEF).toString()))
			throw new KSPException(ErrorConstants.H074_errorCode, "Ek tanım bilgisi dolu olmalıdır.");
		
		if (StringUtils.isEmpty(spin.get(PARAM_KEY_INV_ACC_NO).toString()))
			throw new KSPException(ErrorConstants.Y003_errorCode, "Yatırımcı hesap numarası bilgisi dolu olmalıdır.");
		
		if (StringUtils.isEmpty(spin.get(PARAM_KEY_AMOUNT).toString()))
			throw new KSPException(ErrorConstants.TM06_errorCode, "Pay Adeti bilgisi dolu olmalıdır.");
		
	}

	public static void longParse(SP spin, String paramKey) throws KSPException {
		try {
			Long.parseLong(spin.getAsString(paramKey));
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
			throw new KSPException(ErrorConstants.TM297_errorCode,ERR_NOTIF_KEY_THERE_IS_TAX_MUST_BE_NUMERIC_N_10_DIGIT);
		}
	}
	
	private static void controleTaxFields(SP spin) throws KSPException {

		if (StringUtils.isNotEmpty(spin.get(PARAM_KEY_INV_TAX_NO).toString())) {
			longParse(spin, PARAM_KEY_INV_TAX_NO);
			
			if (!(spin.getAsString(PARAM_KEY_INV_TAX_NO).trim().length() == 10 || spin.getAsString(PARAM_KEY_INV_TAX_NO).trim().length() == 11))
				throw new KSPException(ErrorConstants.TM547_errorCode, ERR_NOTIF_KEY_THERE_IS_TAX_MUST_BE_NUMERIC_N_10_DIGIT_OR_11_DIGIT);
		}

		if (StringUtils.isNotEmpty(spin.get(PARAM_KEY_SEC_BUY_PRICE).toString())) {

			BigDecimal secBuyPrice = null;
			try {
				secBuyPrice = new BigDecimal(spin.getAsString(PARAM_KEY_SEC_BUY_PRICE));
			}
			catch (Exception e) {
				throw new KSPException(ErrorConstants.KT106_errorCode,
						"Alış maliyeti bilgisi iletilmiş ise; Alış maliyeti bilgisi nümerik olmayan karakter içermemelidir.");
			}

			if (secBuyPrice.signum() < 0)
				throw new KSPException(ErrorConstants.KT111_errorCode, "Alış maliyeti bilgisi  iletilmiş ise; Alış maliyeti bilgisi negatif olamaz.");

			if ((secBuyPrice.unscaledValue().toString().length() - secBuyPrice.scale()) < 22) {
				if (secBuyPrice.scale() > 2)
					throw new KSPException(ErrorConstants.KT108_errorCode,
							"Alış maliyeti bilgisi iletilmiş ise; Alış maliyeti küsurat bilgisi en fazla 2 haneli olabilir.");
			}
			else
				throw new KSPException(ErrorConstants.KT107_errorCode,
						"Alış maliyeti bilgisi iletilmiş ise; Alış maliyeti bilgisi en fazla 23 haneli olabilir.");
		}

		if (StringUtils.isNotEmpty(spin.get(PARAM_KEY_TAX_RATE).toString())) {

			BigDecimal taxRate = null;
			try {
				taxRate = new BigDecimal(spin.getAsString(PARAM_KEY_TAX_RATE));
			}
			catch (Exception e) {
				throw new KSPException(ErrorConstants.KT109_errorCode, "Vergi oranı iletilmiş ise; Vergi oranı bilgisi nümerik olmalıdır.");
			}

			if (taxRate.signum() < 0)
				throw new KSPException(ErrorConstants.KT112_errorCode, "Vergi oranı bilgisi iletilmiş ise; Vergi oranı bilgisi negatif olamaz.");

			if (taxRate.compareTo(new BigDecimal("100.00")) <= 0) {
				if (taxRate.scale() > 2)
					throw new KSPException(ErrorConstants.KT110_errorCode,
							"Vergi oranı iletilmiş ise; Vergi oranı küsurat bilgisi en fazla 2 haneli olabilir.");
			}
			else
				throw new KSPException(ErrorConstants.KT113_errorCode, "Vergi oranı iletilmiş ise; Vergi oranı 100.00’dan büyük olamaz.");
		}

		if (StringUtils.isNotEmpty(spin.get(PARAM_KEY_SEC_BUY_DATE).toString())) {
			try {
				new MKKDateTime(spin.getAsString(PARAM_KEY_SEC_BUY_DATE));
			}
			catch (KSPException e) {
				MkkLogger.log(MkkLevel.WARN, null, e);
				throw new KSPException(ErrorConstants.T084_errorCode, "Alış tarihi ileitilmiş ise; tarih formatı kontrol edilir.");
			}
		}
	}

	@MksService(serviceName = MksServiceEnum.BP10_NEW_TEMP, validatorMethod = "validatorNewBP10")
	public SP processOrderNewBP10(SP spin) throws KSPException {
		
		BigDecimal orderNo = new BigDecimal(spin.get(PARAM_KEY_ORDER_NO).toString());
		String orderIndex = spin.getAsString(PARAM_KEY_ORDER_INDEX);
		String msgOid = spin.getAsString(PARAM_KEY_MESSAGE_OID);
		UnknownShare mfList = new UnknownShare();
		String issuerMbrOid = spin.get(PARAM_KEY_ISR_MBR_OID).toString();// ihraçcı OID
		String rcvMbrCode = spin.get(PARAM_KEY_RCV_MBR_ID).toString();// alıcı üye
		String mic = spin.get(PARAM_KEY_MIC).toString();

		String invAccNo = spin.get(PARAM_KEY_INV_ACC_NO).toString();// yatırımcı hesap no
		BigDecimal shareAmount = new BigDecimal(spin.get(PARAM_KEY_AMOUNT).toString());
		String userCode = spin.getAsString(PARAM_KEY_SENDER);// işlemi yapan kullanıcı
		String userMbrCode = spin.getAsString(PARAM_KEY_ISR_MBR_ID);// işlemi yapan üye																
		String userType = spin.getAsString(PARAM_KEY_SENDER_TYPE);// Kullanıcı tipi

		String invTaxNo = spin.getAsString(PARAM_KEY_INV_TAX_NO);
		String secBuyDate = spin.getAsString(PARAM_KEY_SEC_BUY_DATE);
		String secBuyPrice = spin.getAsString(PARAM_KEY_SEC_BUY_PRICE);
		String taxRate = spin.getAsString(PARAM_KEY_TAX_RATE);

		String detClassCode = spin.getAsString(PARAM_KEY_DET_CLASS_CODE);

		String fromAccOid = spin.getAsString(PARAM_KEY_FROM_ACC_OID);
		String isinMicOid = spin.getAsString(PARAM_KEY_ISIN_MIC_OID);
		String subAccSERB = spin.getAsString(PARAM_KEY_SUB_ACC_SERB_OID);
		String secAddDefOid = spin.getAsString(PARAM_KEY_ADD_DEF_OID);

		String rcvMbrOid = spin.getAsString(PARAM_KEY_RCV_MBR_OID);

		try {
			// vergi alanları kontrolü throws KSPException
			BP10TEMP.controleTaxFields(spin);

			/* yatırımcı hesap object id Kontrolü */
			String toAccOid = UnknownShareUtil.validateAccount(rcvMbrCode, invAccNo, userType, KSPConstants.BILINMEYEN_PAYLAR,
					UnknownShareConstants.PURPOSE_NEW_BP10, KSPConstants.RECEIVER, mic).getAsString(PARAM_KEY_ACC_OID);

			/* Yatırımcı Hesap sınıfı kontrolü */
			SP account = UnknownShareUtil.getAccountByOid(toAccOid);
			String accClass = account.getAsString(PARAM_KEY_ACC_CLASS);
			if (!accClass.equals("1") && !accClass.equals("2") && !accClass.equals("3") && !accClass.equals("4") && !accClass.equals("6")
					&& !accClass.equals("10")) {
				throw new KSPException(ErrorConstants.Y211_errorCode, "Yatırımcı hesap sınıfı 1,2,3,4,6 veya 10 olmalıdır");
			}
			/* BP10 3.a.v Yatırımcı Sicil No Kontrolü */

			SP reasonCodeSP = new SP();
			reasonCodeSP.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT_REASON_CODE);
			reasonCodeSP.put(PARAM_KEY_OID, toAccOid);
			reasonCodeSP = ServiceExecuter.execute(reasonCodeSP);

			String invRegNoOid = "";
			if (!(reasonCodeSP.get(PARAM_KEY_REASON_CODE).toString().equals(KSPConstants.NDN_KODU_FON_GECIS) && (detClassCode.charAt(0) == 'F'))) {
				if (!(spin.get(PARAM_KEY_INV_REG_NO) == null || spin.get(PARAM_KEY_INV_REG_NO).toString().trim().equals(""))) {
					invRegNoOid = UnknownShareUtil.getInvestorByRegNo(new BigDecimal(spin.get(PARAM_KEY_INV_REG_NO).toString())).getAsString(PARAM_KEY_INV_OID);
					UnknownShareUtil.controleInvestor(invRegNoOid, rcvMbrOid, toAccOid);
				}
				else {
					throw new KSPException(ErrorConstants.Y017_errorCode, "Yatırımcı sicil numarası bilgisi dolu olmalıdır.");
				}
				// FG ve FON ise ve Sicil girdiyse
			}
			else if (StringUtils.isNotEmpty(spin.getAsString(PARAM_KEY_INV_REG_NO))) {
				invRegNoOid = UnknownShareUtil.getInvestorByRegNo(new BigDecimal(spin.get(PARAM_KEY_INV_REG_NO).toString())).getAsString(PARAM_KEY_INV_OID);
				UnknownShareUtil.controleInvestor(invRegNoOid, rcvMbrOid, toAccOid);				
			}

			// Adet 0 dan büyük olmalıdır.
			if (shareAmount.signum() <= 0) {
				throw new KSPException(ErrorConstants.TM369_errorCode, "Adet sıfırdan büyük olmalıdır");
			}

			/* BP10 3.a.iv Bakiye Kontrolü */
			if (!UnknownShareUtil.getBalance(secAddDefOid, fromAccOid, subAccSERB, isinMicOid, issuerMbrOid).isEmpty()) {
				BigDecimal balance = new BigDecimal(
						((UnknownShareUtil.getBalance(secAddDefOid, fromAccOid, subAccSERB, isinMicOid, issuerMbrOid).existsKey(PARAM_KEY_BALANCE))
								? UnknownShareUtil.getBalance(secAddDefOid, fromAccOid, subAccSERB, isinMicOid, issuerMbrOid).getAsString(PARAM_KEY_BALANCE)
								: "0"));
				if (balance.compareTo(shareAmount) < 0) {
					throw new KSPException(ErrorConstants.B012_errorCode,
							"İhraçcı üyenin serbest hesabındaki bakiye, mesajla iletilen pay adetini karşılamalıdır");
				}
			}

			/* BP10 4.a.iii Giriş Kaydı Yaratılır. */
			mfList.setAddDefOid(secAddDefOid);
			mfList.setIsrAccIdOid(fromAccOid);
			mfList.setAmount(shareAmount);
			mfList.setIsinMicOid(isinMicOid);
			mfList.setRcvMbrOid(rcvMbrOid);
			BigDecimal refNo = new BigDecimal(UnknownShareUtil.getRefNo(SEQ_UNKNOWN_REF_NO));
			mfList.setRefNo(refNo);
			mfList.setSdrMbrOid(issuerMbrOid);
			mfList.setOpStat(KSPConstants.BP_ENTER);
			mfList.setProcessDate(new MKKDateTime(true).toDateString());
			mfList.setMsgIdOid(msgOid);
			mfList.setMsgSeqNo(orderNo);
			mfList.setInvAccIdOid(toAccOid);
			mfList.setInvRegNoOid(invRegNoOid);

			EntityUtil.saveOrUpdateEntity(mfList);

			UnknownShareUtil.setTaxInfos(msgOid, orderNo.toString(), invTaxNo, secBuyDate, secBuyPrice, taxRate);

			spin.put(UnknownShareConstants.REF_NO, mfList.getRefNo().toString());

			if (spin.existsKey(PARAM_KEY_FROM_CSV)) {
				String csvRow = spin.getAsString(PARAM_KEY_CSV_ROW);
				MessageDetailUtil.createMessageDetailWithNewTrx(msgOid, orderNo.toString(), csvRow, null);
			}


			UnknownShareUtil.callNotificationInNewTx(spin, orderIndex, ErrorConstants._0000_errorCode, "Hatasız Kaydedilmiştir");

			boolean hasPrivilege = hasPrivilege(userCode, userMbrCode,KSPConstants.BILINMEYEN_PAYLAR, UnknownShareConstants.PURPOSE_APPROVE_BP10);
			
			if (hasPrivilege) {
				spin.remove(PARAM_KEY_MSG_FUNCTION_OID);
				spin.put(PARAM_KEY_PURPOSE, UnknownShareConstants.PURPOSE_APPROVE_BP10);
				spin.setServiceName(MksServiceEnum.BP10_APPROVE_TEMP);
				ServiceExecuter.execute(spin);

				// Onay sonrasında rapor göstermek için kulanılır. CSV YF için
				// gerekli bir paramtre.
				spin.put(PARAM_KEY_APPROVED, true);
			}

		}
		catch (Exception e) {
			if (spin.existsKey(PARAM_KEY_FROM_CSV)) {
				String csvRow = spin.getAsString(PARAM_KEY_CSV_ROW);
				MessageDetailUtil.createMessageDetailWithNewTrx(msgOid, orderNo.toString(), csvRow, e);
				UnknownShareUtil.callNotificationInNewTx(spin, spin.getAsString(PARAM_KEY_ORDER_INDEX), KSPException.getErrorCodeForCause(e), e.getMessage());
			}
			ExceptionHandler.throwException(e);

		}
		
		return spin;
	}

	@MksService(serviceName = MksServiceEnum.BP10_APPROVE_TEMP)
	public SP processOrderApproveBP10(SP spin) throws KSPException {
		
		try {

			String subAccSERB = spin.getAsString(PARAM_KEY_SUB_ACC_SERB_OID);
			String orderIndex = spin.getAsString(PARAM_KEY_ORDER_INDEX);
			String refNo = spin.getAsString(PARAM_KEY_REF_NO);

			UnknownShare uShare = UnknownShareUtil.getUnknownShareInformation(new BigDecimal(refNo));

			String instCodeOid = UnknownShareUtil.findInstCodeOidByCode(KSPConstants.DONUSECEK_PAY_ONAY_TALIMATI).getAsString(PARAM_KEY_MKK_INST_CODE_OID);
			// YF CSV'sinden geliyorsa talimat ANLIK değil OK konumunda
			// yaratılır. Instruction_objid dönülür.
			/* BP10 4.a.i Talimat Yaratma */
			
			SP createInstructionSP = new SP();
			createInstructionSP.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);
			createInstructionSP.put("MKK_INST_ID", HibernateUtil.sequenceGenerator(PARAM_KEY_SEQ_INSTRUCTION_ID));
			createInstructionSP.put("MKK_INST_SEQ_NO", "1");
			createInstructionSP.put("MKK_INST_CODE_OID", instCodeOid);
			createInstructionSP.put("MKK_INST_DATE", new MKKDateTime(true).toDateString());
			createInstructionSP.put("MKK_INST_ADD_DEF_CODE_OID", uShare.getAddDefOid());
			createInstructionSP.put("MKK_INST_STATUS", KSPConstants.ANLIK);
			createInstructionSP.put("MKK_INST_TIME", new MKKDateTime(false).toTimeString());
			createInstructionSP.put("MKK_INST_AMOUNT", uShare.getAmount());
			createInstructionSP.put("MKK_INST_REMAINDER", uShare.getAmount());
			createInstructionSP.put("MKK_INST_START_DATE", new MKKDateTime(true).toDateString());
			createInstructionSP.put("MKK_INST_START_TIME", new MKKDateTime(false).toTimeString());
			createInstructionSP.put("MKK_INST_END_DATE", new MKKDateTime(true).toDateString());
			createInstructionSP.put("MKK_INST_END_TIME", new MKKDateTime(false).toTimeString());
			createInstructionSP.put("MKK_INST_PIECED", "N");
			createInstructionSP.put("MKK_INST_PRIORITY", new BigDecimal(50));
			createInstructionSP.put("MKK_INST_FROM_MEMBER_OID", uShare.getSdrMbrOid());
			createInstructionSP.put("MKK_INST_TO_MEMBER_OID", uShare.getRcvMbrOid());
			createInstructionSP.put("MKK_INST_FROM_ACC_OID", uShare.getIsrAccIdOid());
			createInstructionSP.put("MKK_INST_TO_ACC_OID", uShare.getInvAccIdOid());
			createInstructionSP.put("MKK_INST_ISINMIC_OID", uShare.getIsinMicOid());
			createInstructionSP.put("MKK_INST_FROM_SUB_OID", subAccSERB);
			createInstructionSP.put("MKK_INST_TO_SUB_OID", subAccSERB);
			createInstructionSP.put("MKK_INST_CSD_PRIORITY", new BigDecimal(1));
			createInstructionSP.put("MKK_INST_MSG_SEQ_NO", uShare.getMsgSeqNo());
			createInstructionSP.put("MKK_INST_MSG_ID_OID", uShare.getMsgIdOid());

			createInstructionSP = ServiceExecuter.execute(createInstructionSP);

			spin.putAll(createInstructionSP);
			spin.put(PARAM_KEY_TO_ACC_OID, uShare.getInvAccIdOid());
			spin.put(PARAM_KEY_TO_SUB_ACC_OID, subAccSERB);
			spin.put(PARAM_KEY_ADD_DEF_CODE_OID, uShare.getAddDefOid());
			spin.put(PARAM_KEY_ISINMIC_OID, uShare.getIsinMicOid());
			spin.put(PARAM_KEY_FROM_ACC_OID, uShare.getIsrAccIdOid());
			EntityUtil.lockObjectWithNoWait(uShare);

			uShare.setOpStat(KSPConstants.BP_APPROVE);
			uShare.setProcessDate(new MKKDateTime(true).toDateString());
			uShare.setApprovalDate(new MKKDateTime(true).toDateString());
			
			EntityUtil.saveOrUpdateEntity(uShare);

			spin.put(UnknownShareConstants.REF_NO, uShare.getRefNo().toString());
			UnknownShareUtil.callNotificationInNewTx(spin, orderIndex, ErrorConstants._0000_errorCode, "Hatasız Kaydedilmiştir");

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spin;
	}
	
	public static boolean hasPrivilege(String userCode, String issuerMember, String messageType, String messagePurpose)throws KSPException{
		boolean hasPrivilege = false;
		try {
			UnknownShareUtil.hasPrivilege(userCode, issuerMember, messageType, messagePurpose);
			hasPrivilege = true;
		}
		catch (Exception e2) {
			MkkLogger.log(MkkLevel.ERROR, "processOrderApproveBP10 is failed !!", e2);	
		}
		return hasPrivilege;
	}
}