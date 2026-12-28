package tr.com.mkk.ksp.securities;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EMT_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INDEX;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_OID;

import java.math.BigDecimal;
import java.util.List;

import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.intface.KSPParameterConstants;
import tr.com.mkk.ksp.common.orm.SubAccount;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.InstructionCodeModel;
import tr.com.mkk.ksp.core.model.SubAccountModel;
import tr.com.mkk.ksp.securities.internal.DarphaneUtil;
import tr.com.mkk.ksp.securities.internal.SecuritiesUtil;
import tr.com.mkk.ksp.securities.orm.EmtiaTransform;
import tr.com.mkk.ksp.securities.orm.EmtiaTransformLog;
import tr.com.mkk.ksp.securities.orm.IsinsMic;
import tr.com.mkk.ksp.securities.orm.SecAdditionalDef;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Securities)
public class DS12 implements KSPConstants, ErrorConstants {

	@MksService(serviceName = MksServiceEnum.SECURITIES_DS12_UPDATE_EMTIA_TRANSFORM_APPROVE)
	public SP updateApprove(SP spIn) throws KSPException {
		SP spOut = new SP();
		try {
			Session session = HibernateUtil.getSession();
			EmtiaTransform emtiaTransform = session.get(EmtiaTransform.class, spIn.getAsString(PARAM_KEY_EMT_OID));
			IsinsMic isinMic = session.get(IsinsMic.class, emtiaTransform.getIsinMicOid());

			// DS005
			DarphaneUtil.checkEmtiaTransformLastTime();

			// DS003
			DarphaneUtil.checkTransformDailyLimit(emtiaTransform.getRegistryNoOid(), isinMic.getIsin().getDetClassCode(), emtiaTransform.getRequestAmount());

			// DS004
			DarphaneUtil.checkTransformCoefficientAndLimits(isinMic.getIsin().getDetClassCode(), emtiaTransform.getRequestAmount());

			// DS011
			SP investorSP = DarphaneUtil.getAccountInvestors(emtiaTransform.getCsdAccIdOid());
			int investorCount = investorSP.getSize(PARAM_KEY_LIST);
			if (investorCount == 0)
				throw new KSPException(ErrorConstants.DS011_errorCode, "Teslimata Konu Hesaba ait Sicil bulunamadı.");

			// DS007
			if (investorCount > 1)
				throw new KSPException(ErrorConstants.DS007_errorCode, "Fiziki teslim talebi yapılan hesap Tekil olmalıdır.");

			// DS009
			certificateAmountCompareToCurrentBalance(emtiaTransform.getCsdAccIdOid(), emtiaTransform.getIsinMicOid(), emtiaTransform.getSubAccCodeOid(), emtiaTransform.getAddDefCodeOid(), emtiaTransform.getRequestAmount());

			// DS010
			List<String> darphaneSecTypeList = DarphaneUtil.getDarphaneSecTypeList();
			if (!darphaneSecTypeList.contains(isinMic.getIsin().getDetClassCode())) {
				String darphaneSecTypes = String.join(KSPConstants.GENERAL_PARAM_DELIMITER, darphaneSecTypeList);
				throw new KSPException(DS010_errorCode, "Teslimata Konu ISIN ın kıymet tipi " + darphaneSecTypes + " den biri olmalıdır.", new String[] { darphaneSecTypes });
			}

			updateEmtiaTransformAndCreateEmtiaTransformLog(emtiaTransform, OP_STAT_ONAY, spIn.getAsString(PARAM_KEY_MESSAGE_OID));
			createInstruction(spIn.getAsString(PARAM_KEY_EMT_OID), spIn.getAsString(PARAM_KEY_MESSAGE_OID), KSPConstants.SERBEST, KSPConstants.DARPHANE_DSBL, spIn.getAsString(PARAM_KEY_INDEX), KSPConstants.DARPHANE_SERTIFIKA_BLOKAJ_AKTARIMI);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spOut;
	}

	@MksService(serviceName = MksServiceEnum.SECURITIES_DS12_UPDATE_EMTIA_TRANSFORM_CANCEL)
	public SP updateCancel(SP spIn) throws KSPException {
		SP spOut = new SP();
		try {
			Session session = HibernateUtil.getSession();
			EmtiaTransform emtiaTransform = session.get(EmtiaTransform.class, spIn.getAsString(PARAM_KEY_EMT_OID));

			// DS005
			DarphaneUtil.checkEmtiaTransformLastTime();

			// DS009
			SubAccount subAccount = new SubAccountModel().findBySubAccCode(KSPConstants.DARPHANE_DSBL);
			certificateAmountCompareToCurrentBalance(emtiaTransform.getCsdAccIdOid(), emtiaTransform.getIsinMicOid(), subAccount.getObjid(), emtiaTransform.getAddDefCodeOid(), emtiaTransform.getRequestAmount());

			updateEmtiaTransformAndCreateEmtiaTransformLog(emtiaTransform, OP_STAT_IPTAL_ONAY, spIn.getAsString(PARAM_KEY_MESSAGE_OID));
			createInstruction(spIn.getAsString(PARAM_KEY_EMT_OID), spIn.getAsString(PARAM_KEY_MESSAGE_OID), KSPConstants.DARPHANE_DSBL, KSPConstants.SERBEST, spIn.getAsString(PARAM_KEY_INDEX), KSPConstants.DARPHANE_SERTIFIKA_BLOKAJ_IPTAL);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spOut;
	}

	@MksService(serviceName = MksServiceEnum.SECURITIES_DS12_UPDATE_EMTIA_TRANSFORM_CANCEL_ENTRY)
	public SP updateCancelEntry(SP spIn) throws KSPException {
		SP spOut = new SP();
		try {
			Session session = HibernateUtil.getSession();
			EmtiaTransform emtiaTransform = session.get(EmtiaTransform.class, spIn.getAsString(PARAM_KEY_EMT_OID));

			// DS005
			DarphaneUtil.checkEmtiaTransformLastTime();

			updateEmtiaTransformAndCreateEmtiaTransformLog(emtiaTransform, OP_STAT_IPTAL, spIn.getAsString(PARAM_KEY_MESSAGE_OID));
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spOut;
	}

	@MksService(serviceName = MksServiceEnum.SECURITIES_DS12_UPDATE_EMTIA_TRANSFORM_CANCEL_APPROVE)
	public SP updateCancelApprove(SP spIn) throws KSPException {
		SP spOut = new SP();
		try {
			Session session = HibernateUtil.getSession();
			EmtiaTransform emtiaTransform = session.get(EmtiaTransform.class, spIn.getAsString(PARAM_KEY_EMT_OID));

			// DS005
			DarphaneUtil.checkEmtiaTransformLastTime();

			// DS009
			SubAccount subAccount = new SubAccountModel().findBySubAccCode(KSPConstants.DARPHANE_DSBL);
			certificateAmountCompareToCurrentBalance(emtiaTransform.getCsdAccIdOid(), emtiaTransform.getIsinMicOid(), subAccount.getObjid(), emtiaTransform.getAddDefCodeOid(), emtiaTransform.getRequestAmount());

			updateEmtiaTransformAndCreateEmtiaTransformLog(emtiaTransform, OP_STAT_ILK_GIRIS, spIn.getAsString(PARAM_KEY_MESSAGE_OID));
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spOut;
	}

	@MksService(serviceName = MksServiceEnum.SECURITIES_DS12_UPDATE_EMTIA_TRANSFORM_CANCEL_CANCEL)
	public SP updateCancelEntryCancel(SP spIn) throws KSPException {
		SP spOut = new SP();
		try {
			Session session = HibernateUtil.getSession();
			EmtiaTransform emtiaTransform = session.get(EmtiaTransform.class, spIn.getAsString(PARAM_KEY_EMT_OID));

			// DS005
			DarphaneUtil.checkEmtiaTransformLastTime();

			updateEmtiaTransformAndCreateEmtiaTransformLog(emtiaTransform, OP_STAT_ONAY, spIn.getAsString(PARAM_KEY_MESSAGE_OID));
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spOut;
	}

	private static void certificateAmountCompareToCurrentBalance(String csdAccIdOid, String isinMicOid, String subAccCodeOid, String addDefCodeOid, BigDecimal requestAmount) throws KSPException {
		BigDecimal currentBalance = DarphaneUtil.getBalance(csdAccIdOid, isinMicOid, subAccCodeOid, addDefCodeOid);
		if (requestAmount.compareTo(currentBalance) > 0) {
			throw new KSPException(DS009_errorCode, "Teslimata Konu Sertifika Adedi Mevcut Bakiyeden büyük olamaz.");
		}
	}

	private static void updateEmtiaTransformAndCreateEmtiaTransformLog(EmtiaTransform emtiaTransform, String newOpStat, String msgIdOid) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			String oldOpStat = emtiaTransform.getOpStat();
			emtiaTransform.setOpStat(newOpStat);

			session.update(emtiaTransform);
			session.flush();
			
			EmtiaTransformLog emtiaTransformLog = new EmtiaTransformLog();
			emtiaTransformLog.setMsgIdOid(msgIdOid);
			emtiaTransformLog.setOldOpStat(oldOpStat);
			emtiaTransformLog.setNewOpStat(newOpStat);
			emtiaTransformLog.setEmtiaTransform(emtiaTransform);

			session.save(emtiaTransformLog);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	private static void createInstruction(String emtiaTransformOid, String msgIdOid, String subbAccCode, String toSubAccCode, String msgSeqNo, String instCode) throws KSPException {
		try {

			Session session = HibernateUtil.getSession();
			EmtiaTransform emtiaTransform = session.get(EmtiaTransform.class, emtiaTransformOid);
			IsinsMic isinMic = session.get(IsinsMic.class, emtiaTransform.getIsinMicOid());

			String subAccOid = new SubAccountModel().findBySubAccCode(subbAccCode).getObjid();
			String toSubAccOid = new SubAccountModel().findBySubAccCode(toSubAccCode).getObjid();

			SP instructionSP = new SP();
			String localDateStr = new MKKDateTime(true).toDateString();
			String localTimeStr = new MKKDateTime(false).toTimeString();
			String sysDate = new MKKDateTime(true).toDateString();
			String earliestTime = new MKKDateTime(false).toTimeString();
			String latestTime = KSPConstants.DEFAULT_INST_END_TIME;
			instructionSP.put(KSPParameterConstants.PARAM_KEY_MKK_INST_ID, SecuritiesUtil.getTalimatID());
			instructionSP.put(KSPParameterConstants.PARAM_KEY_MKK_INST_SEQ_NO, String.valueOf(BigDecimal.ONE));
			instructionSP.put(KSPParameterConstants.PARAM_KEY_MKK_INST_CODE_OID, new InstructionCodeModel().findByInstCode(instCode).getObjid());
			instructionSP.put(KSPParameterConstants.PARAM_KEY_MKK_INST_DATE, localDateStr);
			instructionSP.put(KSPParameterConstants.PARAM_KEY_MKK_INST_ADD_DEF_CODE_OID, CacheHelper.getCacheByOid(emtiaTransform.getAddDefCodeOid(), SecAdditionalDef.class).getObjid());
			instructionSP.put(KSPParameterConstants.PARAM_KEY_MKK_INST_STATUS, KSPConstants.ANLIK);
			instructionSP.put(KSPParameterConstants.PARAM_KEY_MKK_INST_TIME, localTimeStr);
			instructionSP.put(KSPParameterConstants.PARAM_KEY_MKK_INST_AMOUNT, emtiaTransform.getRequestAmount());
			instructionSP.put(KSPParameterConstants.PARAM_KEY_MKK_INST_REMAINDER, emtiaTransform.getRequestAmount());
			instructionSP.put(KSPParameterConstants.PARAM_KEY_MKK_INST_START_DATE, sysDate);
			instructionSP.put(KSPParameterConstants.PARAM_KEY_MKK_INST_START_TIME, earliestTime);
			instructionSP.put(KSPParameterConstants.PARAM_KEY_MKK_INST_END_DATE, sysDate);
			instructionSP.put(KSPParameterConstants.PARAM_KEY_MKK_INST_END_TIME, latestTime);
			instructionSP.put(KSPParameterConstants.PARAM_KEY_MKK_INST_PIECED, KSPConstants.TRANSFER_IS_NOT_PARTIAL_TRANSFER);
			instructionSP.put(KSPParameterConstants.PARAM_KEY_MKK_INST_PRIORITY, KSPConstants.TALIMAT_ONCELIK_BES);
			instructionSP.put(KSPParameterConstants.PARAM_KEY_MKK_INST_FROM_MEMBER_OID, emtiaTransform.getMbrIdOid());
			instructionSP.put(KSPParameterConstants.PARAM_KEY_MKK_INST_TO_MEMBER_OID, emtiaTransform.getMbrIdOid());
			instructionSP.put(KSPParameterConstants.PARAM_KEY_MKK_INST_FROM_ACC_OID, emtiaTransform.getCsdAccIdOid());
			instructionSP.put(KSPParameterConstants.PARAM_KEY_MKK_INST_TO_ACC_OID, emtiaTransform.getCsdAccIdOid());
			instructionSP.put(KSPParameterConstants.PARAM_KEY_MKK_INST_ISINMIC_OID, isinMic.getObjid());
			instructionSP.put(KSPParameterConstants.PARAM_KEY_MKK_INST_FROM_SUB_OID, subAccOid);
			instructionSP.put(KSPParameterConstants.PARAM_KEY_MKK_INST_TO_SUB_OID, toSubAccOid);
			instructionSP.put(KSPParameterConstants.PARAM_KEY_MKK_INST_CSD_PRIORITY, String.valueOf(BigDecimal.ZERO));
			instructionSP.put(KSPParameterConstants.PARAM_KEY_MKK_INST_MSG_SEQ_NO, msgSeqNo);
			instructionSP.put(KSPParameterConstants.PARAM_KEY_MKK_INST_MSG_ID_OID, msgIdOid);
			instructionSP.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);
			executeInstruction(instructionSP);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	private static void executeInstruction(SP instructionSP) throws KSPException {

		try {
			ServiceExecuter.execute(instructionSP);
		}
		catch (KSPException e) {
			MkkLogger.log(MkkLevel.WARN, "DS12 >> create instruction error: ", e);
			ExceptionHandler.throwException(e);
		}
	}

}
