package tr.com.mkk.ksp.sdd;

import java.math.BigDecimal;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.SettlementCalendarUtil;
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
import tr.com.mkk.ksp.core.model.SecAdditionalDefModel;
import tr.com.mkk.ksp.sdd.internal.SddConstants;
import tr.com.mkk.ksp.sdd.internal.SddUtil;
import tr.com.mkk.ksp.sdd.orm.SecDefaultContract;

/**
 * TE-140 Sözleşme Bilgilerinin Aktartılması
 * 
 * @author memek
 * 
 */
@Component(name = MksComponent.SDD)
public final class TE140 {
	// SEC_DEFAULT_CONTRACTS
	private static final String DEBIT = "D";
	private static final String CREDIT = "C";
	private static final String NET = "N";
	private static final String GROSS = "G";

	/**
	 * TE-140 Sözleşme Bilgilerinin Aktartılması <b>Servis adi: </b> BISTECH_TE140_PROCESS<br>
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.BISTECH_TE140_PROCESS)
	public SP processOrder(SP spin) throws KSPException {
		// Message
		String messageOid = spin.getAsString("MESSAGE_OID");
		String msgType = spin.getAsString("TYPE");
		String msgFunction = spin.getAsString("PURPOSE");
		String orderIndex = spin.getAsString("ORDER_INDEX");
		Session session = null;
		String fileName = spin.getAsString("FILE_NAME");
		String isinCode = spin.getAsString("ISIN");
		String intInsCode = spin.getAsString("MEMBER_ID");
		String custodyMemberID = spin.getAsString("CUSTODY_MEMBER_ID");
		String investorAccNo = spin.getAsString("INVESTOR_ACC_NO");
		String quantity = spin.getAsString("QUANTITY");
		String debitCredit = spin.getAsString("DEBIT_CREDIT");
		String netGross = spin.getAsString("NET_GROSS");
		String ccpFlag = spin.existsAndNotBlank("CCP_FLAG") ? spin.get("CCP_FLAG").toString() : KSPConstants.CCP;
		String secType = StringUtils.equals(NET, netGross) ? "A" : StringUtils.equals(GROSS, netGross) ? "G" : "";
		String micCode = KSPConstants.MICS_XIST;
		String isinMicOid = "";
		String AKOid = "";
		String custodyOid = "";

		try {
			session = HibernateUtil.getSession();

			String userType = SddUtil.getUserType(spin.getAsString("SENDER"));

			AKOid = SddUtil.validateMember(userType, intInsCode, msgType, msgFunction, micCode, KSPConstants.SENDER);

			custodyOid = SddUtil.validateMember(userType, custodyMemberID, msgType, msgFunction, micCode, KSPConstants.RECEIVER);

			isinMicOid = SddUtil.validateIsinMic(userType, msgType, msgFunction, micCode, isinCode);

			// Ektanım kontrolleri
			String secAddDefOid = new SecAdditionalDefModel().findByAddDefCode(KSPConstants.ADD_DEF_CODE_A).getObjid();

			String accOid = "";
			SP accountSP = SddUtil.getAccount(intInsCode, investorAccNo);
			if (accountSP != null && accountSP.existsAndNotBlank("ACC_OID"))
				accOid = accountSP.getAsString("ACC_OID");

			if (StringUtils.isEmpty(accOid))
				accOid = SddUtil.getMbrAccByClass(AKOid, KSPConstants.AK_HATA_PORTFOY_HESABI);

			String currentDateStr = new MKKDateTime(true).toDateString();

			// Temerrüt Sözleşmesine Kayıt Atilir.
			SecDefaultContract secDefaultContract = new SecDefaultContract();
			secDefaultContract.setSecAdditionalDef(secAddDefOid);
			secDefaultContract.setContractDate(currentDateStr);
			secDefaultContract.setSecDefaultDate(currentDateStr);
			secDefaultContract.setContractNo(getContractNoFromFileName(fileName));
			secDefaultContract.setMember(AKOid);
			secDefaultContract.setIsinMicOid(isinMicOid);
			secDefaultContract.setMsgIdOid(messageOid);
			secDefaultContract.setMsgSeqNo(new BigDecimal(orderIndex));
			secDefaultContract.setSettlementDate(getSettlementDate());
			secDefaultContract.setAccount(accOid);

			secDefaultContract.setDcFlag(debitCredit);
			secDefaultContract.setAmount(new BigDecimal(quantity));
			secDefaultContract.setFirstAmount(new BigDecimal(quantity));
			secDefaultContract.setSecType(secType);

			session.save(secDefaultContract);
			session.flush();

			// Borç ve alacak için talimat yaratıyoruz.
			createInstruction(secDefaultContract, netGross, custodyOid, ccpFlag);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	private static void createInstruction(SecDefaultContract secDefaultContract, String netGross, String custodyOid, String ccpFlag) throws Exception {

		String AKOid = secDefaultContract.getMember();
		String isinMicOid = secDefaultContract.getIsinMicOid();
		String secAddDefOid = secDefaultContract.getSecAdditionalDef();
		String messageOid = secDefaultContract.getMsgIdOid();
		String orderIndex = secDefaultContract.getMsgSeqNo().toString();

		// Take talimat Id From Instruction Sequence
		String talimatId = SddUtil.getTalimatID();
		String currentDateStr = new MKKDateTime(true).toDateString();
		String serbestOID = SddUtil.getSubAccountFromCode(KSPConstants.SERBEST);
		String brutOID = SddUtil.getSubAccountFromCode(KSPConstants.BRUT);
		String startTime = SddUtil.getTradeTransParam().getAsString("TAKAS_BORCKPT_START_TIME");
		String endTime = CacheUtil.getGeneralParamByKeyCode(SddConstants.INSTRUCTION_VLR_END_TIME_PARAM, "").getKeyValue();
		String insOid = null;

		String altHesapOID = "";
		String instCode = "";

		if (StringUtils.equals(NET, netGross)) {
			altHesapOID = serbestOID;
			if (StringUtils.equals(secDefaultContract.getDcFlag(), CREDIT)) {
				instCode = KSPConstants.AK_TEMHES_TEMERRUT_ALACAGI_SOZLESME;
				endTime = CacheUtil.getGeneralParamByKeyCode(SddConstants.INSTRUCTION_TE_NET_CREDIT_VL_END_TIME, "").getKeyValue();
				startTime = CacheUtil.getGeneralParamByKeyCode(SddConstants.INSTRUCTION_TE_NET_CREDIT_VL_START_TIME, "").getKeyValue();
			}
			else if (StringUtils.equals(secDefaultContract.getDcFlag(), DEBIT)) {
				instCode = ccpFlag.equals(KSPConstants.CCP) ? KSPConstants.AK_TAKASBANK_TEMERRUT_HESABI_TAKASBANK_TEMERRUT_HAVUZU_ANLIK_SOZLESME
						: KSPConstants.AK_TAKASBANK_NCCP_TEMERRUT_HESABI_TAKASBANK_TEMERRUT_HAVUZU_ANLIK_SOZLESME;
				endTime = CacheUtil.getGeneralParamByKeyCode(SddConstants.INSTRUCTION_TE_NET_DEBIT_VL_END_TIME, "").getKeyValue();
				startTime = CacheUtil.getGeneralParamByKeyCode(SddConstants.INSTRUCTION_TE_NET_DEBIT_VL_START_TIME, "").getKeyValue();
			}
		}
		else if (StringUtils.equals(GROSS, netGross)) {
			altHesapOID = brutOID;
			if (StringUtils.equals(secDefaultContract.getDcFlag(), CREDIT))
				instCode = KSPConstants.AK_TEMHES_BRUT_TEMERRUT_ALACAGI;
			else if (StringUtils.equals(secDefaultContract.getDcFlag(), DEBIT))
				instCode = KSPConstants.AK_TAKASBANK_TEMERRUT_HESABI_TAKASBANK_BRUT_TEMERRUT_HAVUZU_ANLIK;
		}

		String insCodeOid = SddUtil.findInstructionCodeOid(instCode);
		String öncelik = StringUtils.equals(KSPConstants.AK_TEMHES_TEMERRUT_ALACAGI_SOZLESME, instCode) || StringUtils.equals(KSPConstants.AK_TEMHES_BRUT_TEMERRUT_ALACAGI, instCode)
				? KSPConstants.TALIMAT_ONCELIK_DOKSAN_DOKUZ : KSPConstants.TALIMAT_ONCELIK_DORT_BES;

		// Alacak için talimat
		if (StringUtils.equals(secDefaultContract.getDcFlag(), CREDIT)) {
			if (StringUtils.equals(GROSS, netGross))
				startTime = CacheUtil.getGeneralParamByKeyCode(SddConstants.INSTRUCTION_GROSS_VLR_START_TIME_PARAM, "").getKeyValue();

			String fromAccOID = SddUtil.getAccountByMbrIdOID(AKOid, (ccpFlag.equals(KSPConstants.CCP) ? KSPConstants.HESAP_AKTAH : KSPConstants.HESAP_AKNCH))
					.getAsString("ACC_OID");
			String toAccOID = SddUtil.getAccountByMbrIdOID(AKOid, KSPConstants.HESAP_AKTEMHES).getAsString("ACC_OID");

			insOid = SddUtil.createInstruction(talimatId, // talimatId
					1, // seqNo
					insCodeOid, // insCodeOid
					secAddDefOid, // secAddDefOid
					secDefaultContract.getAmount(), // amount
					currentDateStr, // startDate
					startTime, // startTime
					AKOid, // fromMbrOid
					custodyOid, // toMbrOid
					fromAccOID, // fromAccOid
					toAccOID, // toAccOid
					isinMicOid, // isinMicOid
					altHesapOID, // fromSubAccOid
					altHesapOID, // toSubAccOid
					orderIndex, // msgSeqNo
					messageOid, // msgOid
					"", // instDate
					currentDateStr, // sEndDate
					endTime, // sEndTime
					öncelik, // sPriority
					KSPConstants.BEKLEYEN, // sInstStat
					KSPConstants.EVET // sIsPieced
			);

		} // Borç için talimat
		else if (StringUtils.equals(secDefaultContract.getDcFlag(), DEBIT)) {
			// Takasbank
			String takasBankMBR_OID = SddUtil.getMemberTakasbank();
			String fromAccOID = SddUtil.getAccountByMbrIdOID(AKOid, "AKTEMHES").getAsString("ACC_OID");
			String toAccOID = SddUtil.getAccountByMbrIdOID(takasBankMBR_OID, "TBTAH").getAsString("ACC_OID");

			insOid = SddUtil.createInstruction(talimatId, // talimatId
					1, // seqNo
					insCodeOid, // insCodeOid
					secAddDefOid, // secAddDefOid
					secDefaultContract.getAmount(), // amount
					currentDateStr, // startDate
					startTime, // startTime
					AKOid, // fromMbrOid
					takasBankMBR_OID, // toMbrOid
					fromAccOID, // fromAccOid
					toAccOID, // toAccOid
					isinMicOid, // isinMicOid
					altHesapOID, // fromSubAccOid
					serbestOID, // toSubAccOid
					orderIndex, // msgSeqNo
					messageOid, // msgOid
					"", // instDate
					currentDateStr, // sEndDate
					endTime, // sEndTime
					KSPConstants.TALIMAT_ONCELIK_BES, // sPriority
					KSPConstants.BEKLEYEN, // sInstStat
					KSPConstants.EVET // sIsPieced
			);
		}

		if (insOid != null) {
			Session session = HibernateUtil.getSession();

			// Update InstructionOID
			secDefaultContract.setInstDate((new MKKDateTime(true)).toString());
			secDefaultContract.setInstOid(insOid);
			session.update(secDefaultContract);
			session.flush();
		}
	}

	private static String getSettlementDate() throws KSPException {
		return SettlementCalendarUtil.getSettlementDateFirstBefore(new MKKDateTime(true).toDateString(), KSPConstants.MICS_XIST, KSPConstants.HISSE_SENEDI_PIYASASI);
	}

	private static String getContractNoFromFileName(String fileName) throws KSPException {
		String contractNo = "";
		if (!StringUtils.isEmpty(fileName)) {
			String[] fileNameParts = fileName.split("_");
			if (fileNameParts.length > 3)
				return fileNameParts[3];
		}

		return contractNo;
	}
}