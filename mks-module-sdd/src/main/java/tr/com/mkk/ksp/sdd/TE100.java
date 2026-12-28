package tr.com.mkk.ksp.sdd;

import java.math.BigDecimal;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.MemberModel;
import tr.com.mkk.ksp.core.model.SecAdditionalDefModel;
import tr.com.mkk.ksp.core.model.SubAccountModel;
import tr.com.mkk.ksp.sdd.internal.SddConstants;
import tr.com.mkk.ksp.sdd.internal.SddUtil;
import tr.com.mkk.ksp.sdd.orm.IiSecDefault;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.SDD)
public final class TE100 {

	/**
	 * TE100 Temerrüt Kayıtlarının Oluşturulmasi
	 * 
	 * @serviceName SDD_TE100_ADD_MBR_SECURITY_DEFAULT
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SDD_TE100_ADD_MBR_SECURITY_DEFAULT)
	public SP addMbrSecurityDefault(SP spin) throws KSPException {
		String messageOid = spin.getAsString("MESSAGE_OID");
		String orderIndex = spin.getAsString("ORDER_INDEX");
		String msgType = spin.getAsString("TYPE");
		String msgFunction = spin.getAsString("PURPOSE");
		String settlementDate = new MKKDateTime(true).toDateString();
		String secDefaultDate = new MKKDateTime(true).toDateString();
		String mbrId = spin.get("MEMBER_ID").toString();// InterInst. Code
		BigDecimal transferAmount = new BigDecimal(spin.get("TRANSFER_AMOUNT").toString());// Transfer Amount
		String transferType = spin.get("TRANSFER_TYPE").toString();// Status
		String ccpFlag = spin.existsAndNotBlank("CCP_FLAG") ? spin.get("CCP_FLAG").toString() : KSPConstants.CCP;
		String micCode = KSPConstants.MICS_XIST;
		String isinCode = spin.get("ISIN").toString();// ISIN
		String intsOid = "";
		boolean isSerb = StringUtils.contains(spin.getAsString("ACC_NO"), "SERB");

		try {

			String userType = SddUtil.getUserType(spin.getAsString("SENDER"));
			String AKOid = SddUtil.validateMember(userType, mbrId, msgType, msgFunction, micCode, KSPConstants.SENDER);
			String isinMicOid = SddUtil.validateIsinMic(userType, msgType, msgFunction, micCode, isinCode);
			String secAddDefOid = new SecAdditionalDefModel().findByAddDefCode(KSPConstants.ADD_DEF_CODE_A).getObjid();
			String serbestOid = new SubAccountModel().findBySubAccCode(KSPConstants.SERBEST).getObjid();
			String brutOid = new SubAccountModel().findBySubAccCode(KSPConstants.BRUT).getObjid();

			if (transferType.equals(KSPConstants.ALACAK)) {

				intsOid = SddUtil.createInstruction(HibernateUtil.sequenceGenerator("SEQ_INSTRUCTION_ID"),
						Long.parseLong(orderIndex),
						SddUtil.findInstructionCodeOid(
								!isSerb ? KSPConstants.AK_TEMHES_BRUT_TEMERRUT_ALACAGI : KSPConstants.AK_TEMHES_TEMERRUT_ALACAGI),
						secAddDefOid,
						transferAmount,
						new MKKDateTime(true).toDateString(),
						!isSerb ? CacheUtil.getGeneralParamByKeyCode("TE_100_GROSS_VL_START_TIME", new MKKDateTime(false).toTimeString()).getKeyValue()
								: CacheUtil.getGeneralParamByKeyCode(SddConstants.INSTRUCTION_TE_NET_CREDIT_VL_START_TIME, "080500").getKeyValue(),
						AKOid, AKOid,
						SddUtil.getMbrAccByClass(AKOid, ccpFlag.equals(KSPConstants.CCP) ? KSPConstants.AK_TAKAS_HAVUZ_HESABI : KSPConstants.AK_NCCP_TAKAS_HAVUZ_HESABI),
						SddUtil.getMbrAccByClass(AKOid, KSPConstants.AK_TEMERRUT_HESABI),
						isinMicOid,
						(!isSerb ? brutOid : serbestOid),
						(!isSerb ? brutOid : serbestOid),
						orderIndex,
						messageOid,
						new MKKDateTime(true).toDateString(),
						new MKKDateTime(true).toDateString(),
						!isSerb ? CacheUtil.getGeneralParamByKeyCode("TE_100_VL_END_TIME", "185000").getKeyValue()
								: CacheUtil.getGeneralParamByKeyCode(SddConstants.INSTRUCTION_TE_NET_CREDIT_VL_END_TIME, "214500").getKeyValue(),
						KSPConstants.TALIMAT_ONCELIK_DOKSAN_DOKUZ, KSPConstants.BEKLEYEN, KSPConstants.EVET);
			}
			else {

				intsOid = SddUtil.createInstruction(HibernateUtil.sequenceGenerator("SEQ_INSTRUCTION_ID"),
						Long.parseLong(orderIndex),
						SddUtil.findInstructionCodeOid(!isSerb ? KSPConstants.AK_TAKASBANK_TEMERRUT_HESABI_TAKASBANK_BRUT_TEMERRUT_HAVUZU_ANLIK
								: (ccpFlag.equals(KSPConstants.CCP) ? KSPConstants.AK_TAKASBANK_TEMERRUT_HESABI_TAKASBANK_TEMERRUT_HAVUZU_ANLIK
										: KSPConstants.AK_TAKASBANK_NCCP_TEMERRUT_HESABI_TAKASBANK_TEMERRUT_HAVUZU_ANLIK)),
						secAddDefOid,
						transferAmount,
						new MKKDateTime(true).toDateString(),
						!isSerb ? new MKKDateTime(false).toTimeString()
								: CacheUtil.getGeneralParamByKeyCode(SddConstants.INSTRUCTION_TE_NET_DEBIT_VL_START_TIME, "080500").getKeyValue(),
						new MemberModel().findByMbrId(mbrId).getObjid(),
						new MemberModel().findByMbrId(KSPConstants.TAKASBANK_CODE).getObjid(),
						SddUtil.getMbrAccByClass(AKOid, KSPConstants.AK_TEMERRUT_HESABI),
						SddUtil.getMbrAccByClass(SddUtil.getMemberTakasbank(), KSPConstants.TAKASBANK_TAKAS_HAVUZ_HESABI),
						isinMicOid,
						(isSerb ? serbestOid : brutOid),
						serbestOid,
						orderIndex,
						messageOid,
						new MKKDateTime(true).toDateString(),
						new MKKDateTime(true).toDateString(),
						!isSerb ? CacheUtil.getGeneralParamByKeyCode("TE_100_VL_END_TIME", KSPConstants.DEFAULT_INST_END_TIME).getKeyValue()
								: CacheUtil.getGeneralParamByKeyCode(SddConstants.INSTRUCTION_TE_NET_DEBIT_VL_END_TIME, KSPConstants.DEFAULT_INST_END_TIME).getKeyValue(),
						KSPConstants.TALIMAT_ONCELIK_BES, KSPConstants.BEKLEYEN, KSPConstants.EVET);

			}

			createIISecDefaultRecord(secAddDefOid, AKOid, secDefaultDate, settlementDate, transferType, transferAmount, isinMicOid, messageOid,
					Integer.parseInt(orderIndex), intsOid, isSerb ? KSPConstants.SEC_TYPE_ALIMSATIM : KSPConstants.SEC_TYPE_ALIMSATIM_BRUT);

		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
			SddUtil.makeNotification(spin, new KSPException(e).getCode());
		}
		return new SP();

	}

	public static void createIISecDefaultRecord(String secAddDefOid, String AKOid, String secDefaultDate,
			String settlementDate, String BorcAlacak, BigDecimal transferAmount, String isinMicOid,
			String msgIdOid, int msgSeqNo, String inst_oid, String type) throws KSPException {

		try {
			Session session = HibernateUtil.getSession();

			IiSecDefault iiSecDefault = new IiSecDefault();
			iiSecDefault.setAddDefCodeOid(secAddDefOid);
			iiSecDefault.setInstDate(settlementDate);// Talimat Oluşurken Update Edilecek.
			iiSecDefault.setInstId(inst_oid); // Talimat Oluşurken Update Edilecek.
			iiSecDefault.setMember(AKOid);
			iiSecDefault.setSecDefaultDate(settlementDate);
			iiSecDefault.setSettlementDate(settlementDate);
			iiSecDefault.setSecDefaultStat(BorcAlacak);
			iiSecDefault.setAmount(transferAmount);
			iiSecDefault.setFirstAmount(transferAmount);
			iiSecDefault.setIsinsMic(isinMicOid);
			iiSecDefault.setMsgIdOid(msgIdOid);
			iiSecDefault.setMsgSeqNo(Long.valueOf(msgSeqNo));
			iiSecDefault.setAccount(SddUtil.getMbrAccByClass(AKOid, KSPConstants.AK_TEMERRUT_HESABI));
			iiSecDefault.setRecordStatus(KSPConstants.STATUS_ACTIVE);
			iiSecDefault.setSecType(type);

			session.save(iiSecDefault);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

	}

}