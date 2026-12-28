package tr.com.mkk.ksp.sdd;

import java.math.BigDecimal;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.MessageDetailUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.model.MemberModel;
import tr.com.mkk.ksp.core.model.SecAdditionalDefModel;
import tr.com.mkk.ksp.core.model.SubAccountModel;
import tr.com.mkk.ksp.sdd.internal.SddConstants;
import tr.com.mkk.ksp.sdd.internal.SddUtil;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.SDD)
public final class TE110 {

	/**
	 * TE110 HTR Temerrüt Kayıtlarının Oluşturulmasi
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SDD_TE110_ADD_MBR_SECURITY_DEFAULT)
	public SP addMbrSecurityDefault(SP spin) throws KSPException {
		String csvRow = spin.getAsString("CSV_ROW");
		String orderIndex = spin.getAsString("ORDER_INDEX");
		String messageOid = spin.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID);
		String msgType = spin.getAsString(KSPConstants.MESSAGE_PARAM_TYPE);
		String msgFunction = spin.getAsString(KSPConstants.MESSAGE_PARAM_PURPOSE);
		String userType = spin.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_USER_TYPE);

		try {
			String mbrId = spin.getAsString("MEMBER_ID").toString();
			String transferType = spin.getAsString("TRANSFER_TYPE");
			BigDecimal transferAmount = spin.get("TRANSFER_AMOUNT").toBigDecimal();
			String isinCode = spin.getAsString("ISIN");// ISIN
			String intsOid = "";

			String micCode = KSPConstants.MICS_XIST;
			String today = new MKKDateTime(true).toDateString();
			String now = new MKKDateTime(false).toTimeString();
			String AKOid = SddUtil.validateMember(userType, mbrId, msgType, msgFunction, micCode, KSPConstants.SENDER);
			String isinMicOid = SddUtil.validateIsinMic(userType, msgType, msgFunction, micCode, isinCode);
			String secAddDefOid = new SecAdditionalDefModel().findByAddDefCode(KSPConstants.ADD_DEF_CODE_A).getObjid();
			String serbestOid = new SubAccountModel().findBySubAccCode(KSPConstants.SERBEST).getObjid();

			String talimaId = HibernateUtil.sequenceGenerator("SEQ_INSTRUCTION_ID");
			if (transferType.equals(KSPConstants.ALACAK)) {
				intsOid = SddUtil.createInstruction(
				        talimaId,
						Long.parseLong(orderIndex),
				        SddUtil.findInstructionCodeOid(KSPConstants.AK_TEMHES_TEMERRUT_ALACAGI),
						secAddDefOid,
						transferAmount,
				        today,
				        CacheUtil.getGeneralParamByKeyCode(SddConstants.INSTRUCTION_TE_NET_CREDIT_VL_START_TIME, now).getKeyValue(),
				        AKOid,
				        AKOid,
				        SddUtil.getMbrAccByClass(AKOid, KSPConstants.REPO_AK_TAKAS_HAVUZ_HESABI),
						SddUtil.getMbrAccByClass(AKOid, KSPConstants.AK_TEMERRUT_HESABI),
						isinMicOid,
				        serbestOid,
				        serbestOid,
						orderIndex,
						messageOid,
				        today,
				        today,
						CacheUtil.getGeneralParamByKeyCode(SddConstants.INSTRUCTION_TE_NET_CREDIT_VL_END_TIME, KSPConstants.DEFAULT_INST_END_TIME).getKeyValue(),
				        KSPConstants.TALIMAT_ONCELIK_DOKSAN_DOKUZ,
				        KSPConstants.BEKLEYEN,
				        KSPConstants.EVET);
			}
			else {
				intsOid = SddUtil.createInstruction(
				        talimaId,
				        Long.parseLong(orderIndex),
				        SddUtil.findInstructionCodeOid(KSPConstants.AK_TAKASBANK_TEMERRUT_HESABI_TAKASBANK_TEMERRUT_REPO_HAVUZU_ANLIK),
				        secAddDefOid,
				        transferAmount,
				        today,
				        CacheUtil.getGeneralParamByKeyCode(SddConstants.INSTRUCTION_TE_NET_DEBIT_VL_START_TIME, now).getKeyValue(),
				        AKOid,
				        new MemberModel().findByMbrId(KSPConstants.TAKASBANK_CODE).getObjid(),
				        SddUtil.getMbrAccByClass(AKOid, KSPConstants.AK_TEMERRUT_HESABI),
				        SddUtil.getMbrAccByClass(SddUtil.getMemberTakasbank(), KSPConstants.TAKASBANK_PAY_REPO_TAKAS_HAVUZ_HESABI),
				        isinMicOid,
				        serbestOid,
				        serbestOid,
				        orderIndex,
				        messageOid,
				        today,
				        today,
						CacheUtil.getGeneralParamByKeyCode(SddConstants.INSTRUCTION_TE_NET_DEBIT_VL_END_TIME, KSPConstants.DEFAULT_INST_END_TIME).getKeyValue(),
						KSPConstants.TALIMAT_ONCELIK_DORT,
				        KSPConstants.BEKLEYEN,
				        KSPConstants.EVET);
			}

			TE100.createIISecDefaultRecord(secAddDefOid, AKOid, today, today, transferType, transferAmount, isinMicOid, messageOid, 
					Integer.parseInt(orderIndex), intsOid, KSPConstants.SEC_TYPE_REPO);

			MessageDetailUtil.createMessageDetailWithNewTrx(messageOid, orderIndex, csvRow, null);
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
			SddUtil.makeNotification(spin, new KSPException(e).getCode());
			MessageDetailUtil.createMessageDetailWithNewTrx(messageOid, orderIndex, csvRow, e);
		}

		return new SP();
	}
}