package tr.com.mkk.ksp.pon;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACCOUNT_NUMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MIC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_HC_ADD_DEF_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_HC_ISIN_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_HC_LIST_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_FUNCTION;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PROCESS_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_RECEIVER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_REFERENCE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEND_OR_RECEIVE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEQ_INSTRUCTION_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SUB_ACCOUNT_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TABLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_USER_TYPE;

import java.math.BigDecimal;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.intface.KSPParameterConstants;
import tr.com.mkk.ksp.common.orm.Currency;
import tr.com.mkk.ksp.common.orm.SubAccount;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.OnlineService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.CurrencyModel;
import tr.com.mkk.ksp.core.model.IsinParamMappingModel;
import tr.com.mkk.ksp.core.model.MemberModel;
import tr.com.mkk.ksp.core.model.SubAccountModel;
import tr.com.mkk.ksp.pon.internal.PonConstants;
import tr.com.mkk.ksp.pon.internal.PonUtil;
import tr.com.mkk.ksp.securities.orm.Isin;
import tr.com.mkk.ksp.securities.orm.IsinParamMapping;
import tr.com.mkk.ksp.securities.orm.IsinsImicsOpLog;
import tr.com.mkk.ksp.securities.orm.IsinsMic;
import tr.com.mkk.ksp.securities.orm.Mic;
import tr.com.mkk.ksp.securities.orm.SecurityEntry;
import tr.com.mkk.ksp.securities.orm.SecurityPrice;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Pon)
public class HA46 implements PonConstants {
	@OnlineService
	@MksService(serviceName = MksServiceEnum.NEW_REAL_ESTATE_SECURITY_OPERATION)
	public SP newRealEstateSecurityOperation(SP spIn) throws KSPException {
		SP spOut = new SP();
		try {
			String msgIdOid = spIn.getAsString(KSPParameterConstants.PARAM_KEY_MESSAGE_OID);

			Session session = HibernateUtil.getSession();
			String senderReference = spIn.getAsStringNotFound(PARAM_KEY_SENDER_REFERENCE);
			String senderMember = spIn.getAsStringNotFound(PonConstants.MESSAGE_SENDER_MEMBER_CODE);
			String processType = spIn.getAsStringNotFound(PARAM_KEY_PROCESS_TYPE);
			String accountNumber = spIn.getAsStringNotFound(PARAM_KEY_ACCOUNT_NUMBER);
			String subAccountCode = spIn.getAsStringNotFound(PARAM_KEY_SUB_ACCOUNT_CODE);
			String mic = spIn.getAsStringNotFound(PARAM_KEY_MIC);
			String isinCode = spIn.getAsStringNotFound(PARAM_KEY_ISIN);
			String isinDesc = spIn.getAsStringNotFound(PARAM_KEY_ISIN_DESC);
			String addDefCode = spIn.getAsStringNotFound(PARAM_KEY_ADD_DEF_CODE);
			String amount = spIn.getAsStringNotFound(PARAM_KEY_AMOUNT);
			String mkkInstCode = StringUtils.equals(processType, KSPConstants.INCREASE) ? KSPConstants.TASINMAZ_TEMINAT_SERTIFIKASI_IHRACI : KSPConstants.TASINMAZ_TEMINAT_SERTIFIKASI_IPTALI;
			String haczOid = PonUtil.getSubAccountOidFromCode(KSPConstants.HACZ);
			String isinMicOid = "";
			
			Isin isinObj = PonUtil.getIsin(isinCode, "");
			
			if (isinObj == null && StringUtils.equals(processType, KSPConstants.DECREASE)) {
				throw new KSPException(ErrorConstants.H049_errorCode, "ISIN kodu tanımlı olmalıdır.");
			}
			
			validateOther(spIn);
			
			String fromSubAccOid = new SubAccountModel().findBySubAccCode(subAccountCode).getObjid();
			if (StringUtils.equals(mkkInstCode, KSPConstants.TASINMAZ_TEMINAT_SERTIFIKASI_IHRACI) && fromSubAccOid.equals(haczOid)) {
				throw new KSPException(ErrorConstants.KT017_errorCode, "İhraç işlemleri sadece SERB alt hesabından yapılabilir.");
			}

			if (isinObj == null) {
				BigDecimal aloMKK = new BigDecimal(Long.valueOf(HibernateUtil.sequenceGenerator(SEQ_ALO_MKK_CODE_TM10)).toString());
				Mic micObj = PonUtil.getDefinedMic(mic);
				Currency currency = new CurrencyModel().findByCurrencyCode(KSPConstants.CURR_CODE_TRY);
				IsinParamMapping isinParamMapping = new IsinParamMappingModel().findIsinParamMappingByCode(ISIN_PARAM_VALUE_RECORD_STATUS);
				String cfiCode = CacheUtil.getGeneralParamByKeyCode(GENERAL_PARAM_HA46_CFI_CODE, "ESVUFB").getKeyValue();
				String ihracciUyeKodu = CacheUtil.getGeneralParamByKeyCode(GENERAL_PARAM_HA46_IHRACCI_UYE_KODU, "").getKeyValue();
				String ihracciUyeKoduOid = new MemberModel().findByMbrId(ihracciUyeKodu).getObjid();

				if (StringUtils.isBlank(ihracciUyeKoduOid)) {
					throw new KSPException(ErrorConstants.H160_errorCode, "İhraççı Üye Tanımlı olmalıdır.");
				}

				if (StringUtils.isBlank(cfiCode) || cfiCode.length() != 6) {
					throw new KSPException(ErrorConstants.H160_errorCode, "CFI_KOD 6 karakter olmalıdır."); // hata kodu eklenecek
				}

				SecurityEntry newSecurityEntry = new SecurityEntry();
				newSecurityEntry.setCfi(cfiCode);
				newSecurityEntry.setIsin(isinCode);
				newSecurityEntry.setIsinDesc(isinDesc);
				newSecurityEntry.setMbrIdOid(ihracciUyeKoduOid);
				newSecurityEntry.setDetClassCode(DET_CLASS_CODE_TTS);
				newSecurityEntry.setSecStat(SEC_STAT_Y);
				newSecurityEntry.setSecBanStat(SEC_BAN_STAT_N);
				newSecurityEntry.setCurrCode(currency.getObjid());
				newSecurityEntry.setState(STATE_1);
				newSecurityEntry.setCommissionState(COMMISSION_STATE_N);
				newSecurityEntry.setMinOpNumber(BigDecimal.ONE);
				newSecurityEntry.setRegValue(BigDecimal.ONE);
				newSecurityEntry.setAlomkk(aloMKK);
				newSecurityEntry.setIvrCode(isinDesc);
				newSecurityEntry.setMic(micObj);
				newSecurityEntry.setOpStat(PonConstants.OP_STAT_CONFIRM);
				newSecurityEntry.setAppMsgIdOid(msgIdOid);
				newSecurityEntry.setEntryMsgIdOid(msgIdOid);
				session.save(newSecurityEntry);
				session.flush();

				Isin newIsin = new Isin();
				newIsin.setIsin(newSecurityEntry.getIsin());
				newIsin.setIsinDesc(newSecurityEntry.getIsinDesc());
				newIsin.setDetClassCode(newSecurityEntry.getDetClassCode());
				newIsin.setCfi(newSecurityEntry.getCfi());
				newIsin.setMbrIdOid(newSecurityEntry.getMbrIdOid());
				newIsin.setDetClassCode(newSecurityEntry.getDetClassCode());
				newIsin.setRegValue(newSecurityEntry.getRegValue());
				newIsin.setAlomkk(newSecurityEntry.getAlomkk());
				newIsin.setIvrCode(newSecurityEntry.getIvrCode());

				session.save(newIsin);
				session.flush();

				IsinsMic newIsinMic = new IsinsMic();
				newIsinMic.setIsin(newIsin);
				newIsinMic.setSecStat(SEC_STAT_Y);
				newIsinMic.setSecBanStat(SEC_BAN_STAT_N);
				newIsinMic.setMic(micObj);
				newIsinMic.setCurrCode(currency.getObjid());
				newIsinMic.setState(STATE_1);
				newIsinMic.setCommissionState(COMMISSION_STATE_N);
				newIsinMic.setMinOpNumber(BigDecimal.ONE);
				session.save(newIsinMic);
				session.flush();

				isinMicOid = newIsinMic.getObjid();

				IsinsImicsOpLog newIsinsImicsOpLog = new IsinsImicsOpLog();
				newIsinsImicsOpLog.setIsinMicOid(isinMicOid);
				newIsinsImicsOpLog.setParamMapping(isinParamMapping);
				newIsinsImicsOpLog.setNewValue(NEW_VALUE_TANIMLANDI);
				newIsinsImicsOpLog.setOpDate(new MKKDateTime().getDateTime());
				newIsinsImicsOpLog.setMsgIdOid(msgIdOid);
				session.save(newIsinsImicsOpLog);
				session.flush();

				SecurityPrice newSecurityPrice = new SecurityPrice();
				newSecurityPrice.setIsinMicOid(isinMicOid);
				newSecurityPrice.setExchPriceDate((new MKKDateTime(true)).toString());
				newSecurityPrice.setWeightedAvgPrice(BigDecimal.ONE);
				newSecurityPrice.setCurrCode(currency.getObjid());
				newSecurityPrice.setClosingPriceS1(BigDecimal.ONE);
				newSecurityPrice.setSourceType(SOURCE_TYPE_4);
				session.save(newSecurityPrice);
				session.flush();

				MkkLogger.log(MkkLevel.INFO, "NEW_REAL_ESTATE_SECURITY_OPERATION " + "referans No :" + senderReference + " ve isin:" + isinCode + " ile yeni bir isin oluşturuldu.");
			}
			else {
				isinMicOid = isinObj.getIsinsMics().getObjid();
			}

			validateIsin(spIn);

			
			createInstruction(mkkInstCode, addDefCode, amount, accountNumber, isinMicOid, msgIdOid, senderMember, subAccountCode);
			PonUtil.call_NOTIFICATION(spIn, "1", ErrorConstants._0000_errorCode, "Hatasız Kaydedilmiştir.", false);
			MkkLogger.log(MkkLevel.INFO, "NEW_REAL_ESTATE_SECURITY_OPERATION" + " referans No :" + senderReference + " ve isin :" + isinCode + " ile " + mkkInstCode + " talimat oluşturuldu.");

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

	public static void createInstruction(String mkkInstCode, String addDefCode, String amount, String accountNumber, String isinMicObjId, String msgIdOid, String senderMember, String subAccountCode)
	        throws KSPException {

		String localDateStr = new MKKDateTime(true).toDateString();
		String localTimeStr = new MKKDateTime(false).toTimeString();
		String sysDate = new MKKDateTime(true).toDateString();
		String earliestTime = new MKKDateTime(false).toTimeString();
		String latestTime = KSPConstants.DEFAULT_INST_END_TIME;
		String mkkInstCodeOid = PonUtil.call_FIND_INSTRUCTION_CODE_OID_FROM_CODE(mkkInstCode).getAsString(PARAM_KEY_MKK_INST_CODE_OID);
		String fromMemberOid = new MemberModel().findByMbrId(senderMember).getObjid();
		String fromAccOid = PonUtil.getAccount(senderMember, accountNumber).getAsString(PARAM_KEY_ACC_OID);
		String toSubAccOid = new SubAccountModel().findBySubAccCode(KSPConstants.SERBEST).getObjid();
		String fromSubAccOid = new SubAccountModel().findBySubAccCode(subAccountCode).getObjid();
		String talimatId = getTalimatID();
		String addDefCodeOid = getAddDefCodeOid(addDefCode);

		SP instructionSP = new SP();
		instructionSP.put(KSPParameterConstants.PARAM_KEY_MKK_INST_ID, talimatId);
		instructionSP.put(KSPParameterConstants.PARAM_KEY_MKK_INST_SEQ_NO, String.valueOf(BigDecimal.ONE));
		instructionSP.put(KSPParameterConstants.PARAM_KEY_MKK_INST_CODE_OID, mkkInstCodeOid);
		instructionSP.put(KSPParameterConstants.PARAM_KEY_MKK_INST_DATE, localDateStr);
		instructionSP.put(KSPParameterConstants.PARAM_KEY_MKK_INST_ADD_DEF_CODE_OID, getAddDefCodeOid(addDefCode));
		instructionSP.put(KSPParameterConstants.PARAM_KEY_MKK_INST_STATUS, KSPConstants.ANLIK);
		instructionSP.put(KSPParameterConstants.PARAM_KEY_MKK_INST_TIME, localTimeStr);
		instructionSP.put(KSPParameterConstants.PARAM_KEY_MKK_INST_AMOUNT, amount);
		instructionSP.put(KSPParameterConstants.PARAM_KEY_MKK_INST_REMAINDER, amount);
		instructionSP.put(KSPParameterConstants.PARAM_KEY_MKK_INST_START_DATE, sysDate);
		instructionSP.put(KSPParameterConstants.PARAM_KEY_MKK_INST_START_TIME, earliestTime);
		instructionSP.put(KSPParameterConstants.PARAM_KEY_MKK_INST_END_DATE, sysDate);
		instructionSP.put(KSPParameterConstants.PARAM_KEY_MKK_INST_END_TIME, latestTime);
		instructionSP.put(KSPParameterConstants.PARAM_KEY_MKK_INST_PIECED, KSPConstants.TRANSFER_IS_NOT_PARTIAL_TRANSFER);
		instructionSP.put(KSPParameterConstants.PARAM_KEY_MKK_INST_PRIORITY, KSPConstants.TALIMAT_ONCELIK_BES);

		if (StringUtils.equals(mkkInstCode, KSPConstants.TASINMAZ_TEMINAT_SERTIFIKASI_IHRACI)) {
			instructionSP.put(KSPParameterConstants.PARAM_KEY_MKK_INST_FROM_MEMBER_OID, "");
			instructionSP.put(KSPParameterConstants.PARAM_KEY_MKK_INST_TO_MEMBER_OID, fromMemberOid);
			instructionSP.put(KSPParameterConstants.PARAM_KEY_MKK_INST_FROM_ACC_OID, "");
			instructionSP.put(KSPParameterConstants.PARAM_KEY_MKK_INST_TO_ACC_OID, fromAccOid);
		}
		else {
			instructionSP.put(KSPParameterConstants.PARAM_KEY_MKK_INST_FROM_MEMBER_OID, fromMemberOid);
			instructionSP.put(KSPParameterConstants.PARAM_KEY_MKK_INST_TO_MEMBER_OID, "");
			instructionSP.put(KSPParameterConstants.PARAM_KEY_MKK_INST_FROM_ACC_OID, fromAccOid);
			instructionSP.put(KSPParameterConstants.PARAM_KEY_MKK_INST_TO_ACC_OID, "");
		}

		instructionSP.put(KSPParameterConstants.PARAM_KEY_MKK_INST_ISINMIC_OID, isinMicObjId);
		instructionSP.put(KSPParameterConstants.PARAM_KEY_MKK_INST_FROM_SUB_OID, fromSubAccOid);
		instructionSP.put(KSPParameterConstants.PARAM_KEY_MKK_INST_TO_SUB_OID, toSubAccOid);
		instructionSP.put(KSPParameterConstants.PARAM_KEY_MKK_INST_CSD_PRIORITY, String.valueOf(BigDecimal.ZERO));
		instructionSP.put(KSPParameterConstants.PARAM_KEY_MKK_INST_MSG_SEQ_NO, String.valueOf(BigDecimal.ONE));
		instructionSP.put(KSPParameterConstants.PARAM_KEY_MKK_INST_MSG_ID_OID, msgIdOid);
		instructionSP.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);
		ServiceExecuter.execute(instructionSP);

		String haczOid = PonUtil.getSubAccountOidFromCode(KSPConstants.HACZ);
		if (StringUtils.equals(mkkInstCode, KSPConstants.TASINMAZ_TEMINAT_SERTIFIKASI_IPTALI) && fromSubAccOid.equals(haczOid)) {
				SP distressSp = PonUtil.getHcListByAccOid(fromAccOid);
				boolean hasAmount = false;
				for (int hcTransCount = 0; hcTransCount < distressSp.getSize(PARAM_KEY_TABLE); ++hcTransCount) {
					if ((distressSp.getAsString(PARAM_KEY_TABLE, hcTransCount, PARAM_KEY_MKK_HC_ISIN_MIC_OID).equals(isinMicObjId)
					        && distressSp.getAsString(PARAM_KEY_TABLE, hcTransCount, PARAM_KEY_MKK_HC_ADD_DEF_OID).equals(addDefCodeOid))
					        && (new BigDecimal(distressSp.getAsString(PARAM_KEY_TABLE, hcTransCount, "MKK_HC_AMOUNT")).compareTo(BigDecimal.ZERO) > 0)) {
						PonUtil.exitHcTransaction(distressSp.getAsString(PARAM_KEY_TABLE, hcTransCount, PARAM_KEY_MKK_HC_LIST_OID),
						        distressSp.getAsString(PARAM_KEY_TABLE, hcTransCount, PARAM_KEY_MKK_HC_ISIN_MIC_OID),
						        distressSp.getAsString(PARAM_KEY_TABLE, hcTransCount, PARAM_KEY_MKK_HC_ADD_DEF_OID),
						        new BigDecimal(amount), "TAŞINMAZ TEMİNATI İTFA");
						hasAmount = true;
					}
				}
				if (!hasAmount && distressSp.getSize(PARAM_KEY_TABLE) > 0) {
					throw new KSPException(ErrorConstants.B036_errorCode, "Haciz alt hesabında yeterli bakiye bulunmamaktadır.");
				}
		}
	}

	private static final String getTalimatID() throws KSPException {
		try {
			return HibernateUtil.sequenceGenerator(PARAM_KEY_SEQ_INSTRUCTION_ID);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}

	public static String getAddDefCodeOid(String addDefCode) throws KSPException {
		SP addDefCodeSP = new SP();
		addDefCodeSP.setServiceName(MksServiceEnum.SECURITIES_GET_ADDITIONAL_DEF);
		addDefCodeSP.put(PARAM_KEY_ADD_DEF_CODE, addDefCode);
		addDefCodeSP = ServiceExecuter.execute(addDefCodeSP);
		return addDefCodeSP.getAsString(PARAM_KEY_ADD_DEF_OID);
	}

	public static SP validateOther(SP spin) throws KSPException {
		SP spOut = new SP();
		try {

			// OR42
			SP secAddDef = new SP();
			secAddDef.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_SEC_ADDEF);
			secAddDef.put(PARAM_KEY_ADD_DEF_CODE, spin.get(PARAM_KEY_ADD_DEF_CODE));
			secAddDef.put(PARAM_KEY_USER_TYPE, spin.getAsString(PARAM_KEY_SENDER_TYPE));
			secAddDef.put(PARAM_KEY_MSG_TYPE, spin.getAsString(PARAM_KEY_TYPE));
			secAddDef.put(PARAM_KEY_MSG_FUNCTION, spin.getAsString(PARAM_KEY_PURPOSE));
			secAddDef.put(PARAM_KEY_SENDER_RECEIVER, KSPConstants.SENDER);
			secAddDef.put(PARAM_KEY_MBR_ID, spin.getAsString(PARAM_KEY_SENDER_MEMBER));
			ServiceExecuter.execute(secAddDef);

			// OR46
			SP accSP = new SP();
			accSP.put(PARAM_KEY_MEMBER_ID, spin.getAsString(PARAM_KEY_SENDER_MEMBER));
			accSP.put(PARAM_KEY_ACC_NO, spin.getAsString(PARAM_KEY_ACCOUNT_NUMBER));
			accSP.put(PARAM_KEY_USER_TYPE, spin.getAsString(PARAM_KEY_SENDER_TYPE));
			accSP.put(PARAM_KEY_SEND_OR_RECEIVE, KSPConstants.SENDER);
			accSP.put(PARAM_KEY_MSG_TYPE, spin.getAsString(PARAM_KEY_TYPE));
			accSP.put(PARAM_KEY_MSG_FUNCTION, spin.getAsString(PARAM_KEY_PURPOSE));
			accSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_ACCOUNT);
			ServiceExecuter.execute(accSP); // ACC_OID

			// OR48
			if (StringUtils.isNotBlank(spin.getAsString(PARAM_KEY_SUB_ACCOUNT_CODE))) {
				SubAccount subAccount = new SubAccountModel().findBySubAccCode(spin.getAsString(PARAM_KEY_SUB_ACCOUNT_CODE));
				if (subAccount == null)
					throw new KSPException(ErrorConstants.TM44_errorCode, "Alt hesap kodu tanımlı olmalıdır!");
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spOut;
	}

	public static SP validateIsin(SP spin) throws KSPException {
		SP spOut = new SP();
		try {
			// OR40
			PonUtil.validateISIN(
			        spin.getAsString(PARAM_KEY_ISIN),
			        spin.getAsString(PARAM_KEY_MIC),
			        spin.getAsString(PonConstants.MESSAGE_SENDER_USER_TYPE),
			        spin.getAsString(PonConstants.MESSAGE_TYPE_CODE),
			        spin.getAsString(PonConstants.MESSAGE_PURPOSE));
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spOut;
	}
}
