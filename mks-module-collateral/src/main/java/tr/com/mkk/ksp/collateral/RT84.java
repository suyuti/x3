package tr.com.mkk.ksp.collateral;

import static tr.com.mkk.ksp.collateral.internal.CollateralConstants.KABUL_ONAY;
import static tr.com.mkk.ksp.collateral.internal.CollateralConstants.RT_CIKIS;
import static tr.com.mkk.ksp.collateral.internal.CollateralConstants.TEMINAT_DEVIR;

import java.math.BigDecimal;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.HibernateException;
import org.hibernate.LockMode;
import org.hibernate.LockOptions;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.collateral.internal.CollateralConstants;
import tr.com.mkk.ksp.collateral.internal.CollateralUtil;
import tr.com.mkk.ksp.collateral.orm.PlBalance;
import tr.com.mkk.ksp.collateral.orm.PlEntry;
import tr.com.mkk.ksp.collateral.orm.PlList;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.MemberModel;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.ksp.transfer.orm.SecTransEntry;

/**
 * Gönderen Üye Değişikliği
 * 
 * @author memek
 */
@Component(name = MksComponent.Collateral)
public final class RT84 implements ErrorConstants {

	@MksService(serviceName = MksServiceEnum.RT84_CHANGE_SENDER)
	public SP process(SP inSp) throws KSPException {

		// **************************************************************** PARAMETERS ****************************************************************

		String msgIdOid = inSp.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID);
		String msgId = inSp.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_ID);
		String sender = inSp.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_USER);
		String senderReference = inSp.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_REFERENCE);
		String senderMember = inSp.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_MEMBER_CODE);
		String purpose = inSp.getAsString(KSPConstants.MESSAGE_PARAM_PURPOSE);

		String rtType = inSp.getAsString("MKK_RT_TYPE");
		String valorDate = inSp.getAsString("MKK_RT_VALOR_DATE");
		String fromMemberCode = inSp.getAsString("MKK_RT_FROM_MBR_CODE");
		String fromAccNo = inSp.getAsString("MKK_RT_FROM_ACCOUNT");
		String fromSubAcc = inSp.getAsString("MKK_RT_FROM_SUBACCOUNT");

		String toMemberCode = inSp.getAsString("MKK_RT_TO_MBR_CODE");
		String toAccNo = inSp.getAsString("MKK_RT_TO_ACCOUNT");
		String toSubAccNo = inSp.getAsString("MKK_RT_TO_SUBACCOUNT");

		String amount = inSp.getAsString("MKK_RT_ADET");

		String orderRowNo = inSp.getAsString("MKK_RT_ORDER_NO");
		String plReason = inSp.getAsString("MKK_RT_PL_REASON");

		String micKodu = inSp.getAsString("MKK_RT_MIC");
		String isinKodu = inSp.getAsString("MKK_RT_ISIN");
		String addDefKodu = inSp.getAsString("MKK_RT_EK_TANIM");

		String plRef = inSp.getAsString("MKK_RT_REF");
		plRef = plRef.trim();
		if (plRef.equals(""))
			plRef = " ";

		String description = inSp.getAsString("MKK_RT_ACIKLAMA");

		String newMemberCode = inSp.getAsString("MKK_RT_NEW_MBR_CODE");
		String newAccNo = inSp.getAsString("MKK_RT_NEW_ACCOUNT");
		String newSubAccNo = inSp.getAsString("MKK_RT_NEW_SUBACCOUNT");
		String plNewReason = inSp.getAsString("MKK_RT_NEW_PL_REASON");
		String plNewRef = inSp.getAsString("MKK_RT_NEW_REF");
		plNewRef = plNewRef.trim();
		if (plNewRef.equals(""))
			plNewRef = " ";

		try {
			Session session = HibernateUtil.getSession();
			SP tempSp = new SP();

			String addDefOid = "";
			String isinMicOid = "";

			// **************************************************************** VALIDATIONS ****************************************************************
			if (!new MKKDateTime(valorDate).equals(new MKKDateTime(true)))
				throw new KSPException(ErrorConstants.MB002_errorCode, "Valör tarihi güncel tarihe eşit olmalıdır.");

			tempSp.clear();
			tempSp.put("USER_CODE", sender);
			tempSp.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
			String userType = ServiceExecuter.execute(tempSp).getAsString("USER_TYPE");

			// From Member
			String fromMemberOid = getMemberOid(fromMemberCode);

			// To Member
			String toMemberOid = getMemberOid(toMemberCode);

			// New Member
			String newMemberOid = getMemberOid(newMemberCode);

			// From SubAccount
			String fromSubOid = getSubAccountOid(fromSubAcc);

			// To SubACcount
			String toSubOid = getSubAccountOid(toSubAccNo);

			// new SubAccount
			String newSubOid = getSubAccountOid(newSubAccNo);

			// FromAccount
			String fromAccOid = getAccountOid(userType, fromMemberCode, fromAccNo, KSPConstants.SENDER);

			// ToAccount
			String plToAccOid = getAccountOid(userType, toMemberCode, toAccNo, KSPConstants.RECEIVER);

			// newAccount
			String newAccOid = getAccountOid(userType, newMemberCode, newAccNo, KSPConstants.SENDER);

			// Alan Hesabının MKK Sicil Numarası Olmalıdır
			getInvestorSP(toMemberCode, toAccNo);

			// Gönderen Hesabının MKK Sicil Numarası Olmalıdır
			getInvestorSP(fromMemberCode, fromAccNo);

			// Yeni Hesabının MKK Sicil Numarası Olmalıdır
			getInvestorSP(newMemberCode, newAccNo);

			// Isin,Mic
			tempSp = CollateralUtil.getIsinMicOid(isinKodu, micKodu);
			if (!tempSp.isEmpty())
				isinMicOid = tempSp.get("ISIN_MIC_OID").toString();
			else
				throw new KSPException(H086_errorCode, "Sistem Hatası. Kıymet Sistemde Tanımlı Değil!.");

			// KT143 hata kontrolu
			if (CollateralUtil.isAmountHasKurush(amount)) {
				SP crossListingIsinSP = new SP();
				crossListingIsinSP.setServiceName(MksServiceEnum.GET_CROSS_LIST_ISIN_BY_ISINMICOID);
				crossListingIsinSP.put("ISIN_MIC_OID", isinMicOid);
				crossListingIsinSP = ServiceExecuter.execute(crossListingIsinSP);
				if (!crossListingIsinSP.isEmpty() && "0".equals(crossListingIsinSP.getAsString("DIGIT"))) {
					throw new KSPException(ErrorConstants.KT143_errorCode);
				}
			}

			// Isin, Mic Validation
			tempSp.clear();
			tempSp.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_ISIN_MIC);
			tempSp.put("ISIN_MIC_OID", isinMicOid);
			tempSp.put("USER_TYPE", userType);
			tempSp.put("MSG_TYPE", KSPConstants.REHIN_TEMINAT);
			tempSp.put("MSG_FUNCTION", CollateralConstants.RT20_PURPOSE_EXIT_ENTRY);
			tempSp = ServiceExecuter.execute(tempSp);

			// Ek Tanım Tanımlı Olmalıdır
			tempSp.clear();
			tempSp.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_SEC_ADDEF);
			tempSp.put("ADD_DEF_CODE", addDefKodu);
			tempSp.put("USER_TYPE", userType);
			tempSp.put("MSG_TYPE", KSPConstants.REHIN_TEMINAT);
			tempSp.put("MSG_FUNCTION", CollateralConstants.RT20_PURPOSE_EXIT_ENTRY);
			tempSp.put("SENDER_RECEIVER", KSPConstants.RECEIVER);
			tempSp.put("MBR_ID", fromMemberCode);
			tempSp = ServiceExecuter.execute(tempSp);
			addDefOid = tempSp.get("ADD_DEF_CODE_OID").toString();

			// Kıymet sınıfı DİBS ise, Rehin Teminat girilecek adet küsuratlı olamaz
			tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.SEC_GET_SEC_CLASS);
			tempSp.put("ISIN", isinKodu);
			tempSp = ServiceExecuter.execute(tempSp);

			String secClasses = CacheUtil.getGeneralParamByKeyCode("KT131_SEC_CLASS_CODE", "").getKeyValue();
			String secClassCodes[] = secClasses.trim().split(",");

			for (int s = 0; s < secClassCodes.length; s++) {
				if (StringUtils.equals(tempSp.getAsString("SEC_CLASS_CODE"), secClassCodes[s]) && CollateralUtil.isAmountHasKurush(amount))
					throw new KSPException(KT131_errorCode, "Rehin Teminat girilecek adet küsuratlı olamaz");
			}

			String toAccOid = "";
			String instCIKMemberOid = "";
			String instCIKAccOid = "";
			String instAKTMemberOid = "";
			String instAKTAccOid = "";
			if (toSubAccNo.equals(KSPConstants.REHIN_ALINAN_KIYMETLER)) {
				toAccOid = plToAccOid;
				instCIKAccOid = toAccOid;
				instAKTAccOid = toAccOid;
				instCIKMemberOid = toMemberOid;
				instAKTMemberOid = toMemberOid;
			}
			else if (toSubAccNo.equals(KSPConstants.REHIN_VERILEN_KIYMETLER)) {
				if (!newMemberOid.equals(fromMemberOid))
					throw new KSPException(ErrorConstants.RT65_errorCode, "Alt hesap RHNV ise gönderen ve alan üye aynı olmalıdır.");

				toAccOid = fromAccOid;
				instCIKAccOid = toAccOid;
				instAKTAccOid = newAccOid;
				instCIKMemberOid = fromMemberOid;
				instAKTMemberOid = newMemberOid;
			}

			// **************************************************************** PROCESSES (1) ****************************************************************

			// Find PL_LIST Record (1)
			String plListOid = CollateralUtil.findPlList(plRef, plReason, toSubOid, fromMemberOid, toMemberOid, fromAccOid, toAccOid, plToAccOid);
			if (StringUtils.isEmpty(plListOid))
				throw new KSPException(RT59_errorCode, "Aktarım yapılacak Rehin Teminat kaydı bulunamadı.");

			// Find Related PL_BALANCE Record
			PlBalance plBalance = CollateralUtil.investorAccountListExist(plListOid, isinMicOid, addDefOid);
			if (plBalance == null)
				throw new KSPException(RT59_errorCode, "Aktarım yapılacak Rehin Teminat kaydı bulunamadı.");

			if (plBalance.getPlBalance().compareTo(new BigDecimal(amount)) < 0)
				throw new KSPException(B056_errorCode, "");

			if (CollateralUtil.isPlExitFlagY(plBalance.getObjid()))
				throw new KSPException(RT26_errorCode, "PL_EXIT_FLAG = Y ise rehin teminat çıkış işlemi yapılamaz");

			try {
				session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(plBalance);
				session.refresh(plBalance);
			}
			catch (HibernateException e) {
				throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu başka bir kullanıcı tarafından değiştirildi.");
			}

			String instSeqNo = Integer.toString(1);
			String instCodeOidAKT = CollateralUtil.findInstCodeOidByCode(KSPConstants.REHIN_TEMINAT_AKTARIM_TALIMATI).getAsString("MKK_INST_CODE_OID");
			String instCodeOidCIK = CollateralUtil.findInstCodeOidByCode(KSPConstants.REHIN_TEMINAT_CIKIS_TALIMATI).getAsString("MKK_INST_CODE_OID");
			String instCodeOidKTTRN = CollateralUtil.findInstCodeOidByCode(KSPConstants.KIYMET_TRANSFER_TALIMATI).getAsString("MKK_INST_CODE_OID");
			String instDate = new MKKDateTime(true).toDateString();
			String addDefCodeOid = addDefOid;

			String instTime = new MKKDateTime(false).toTimeString();
			String startDate = new MKKDateTime(valorDate).toString();
			String startTime = KSPConstants.DEFAULT_INST_START_TIME;
			String endDate = new MKKDateTime(valorDate).toString();
			String endTime = KSPConstants.DEFAULT_INST_END_TIME;
			String pieced = "N";
			BigDecimal priority = new BigDecimal("50");
			BigDecimal csdType = new BigDecimal("0");
			BigDecimal msgSequence = new BigDecimal(orderRowNo);

			PlEntry plEntry = new PlEntry();
			plEntry.setMsgIdOid(msgIdOid);
			plEntry.setMsgSeqNo(Long.parseLong(orderRowNo));
			plEntry.setValorDate(valorDate);
			plEntry.setPlType(RT_CIKIS);
			plEntry.setPlContractno(plRef);
			plEntry.setPlReason(plReason);
			plEntry.setMemberByRcvMbrIdOid(toMemberOid);
			plEntry.setAccountByRcvAccIdOid(toAccOid);
			plEntry.setAccountByPlRcvAccIdOid(plToAccOid);
			plEntry.setRcvSubaccNoOid(toSubOid);
			plEntry.setIsinsMicOid(isinMicOid);
			plEntry.setSecAdditionalDefOid(addDefOid);
			plEntry.setMemberBySdrMbrIdOid(fromMemberOid);
			plEntry.setAccountBySdrAccIdOid(fromAccOid);
			plEntry.setSdrSubaccNoOid(fromSubOid);
			plEntry.setOpStat(KABUL_ONAY);
			plEntry.setAmount(new BigDecimal(amount));
			plEntry.setPlComment(TEMINAT_DEVIR);
			session.save(plEntry);
			session.flush();

			tempSp.clear();
			tempSp.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);
			tempSp.put("MKK_INST_ID", HibernateUtil.sequenceGenerator("SEQ_INSTRUCTION_ID"));
			tempSp.put("MKK_INST_SEQ_NO", instSeqNo);
			tempSp.put("MKK_INST_CODE_OID", instCodeOidCIK);
			tempSp.put("MKK_INST_DATE", instDate);
			tempSp.put("MKK_INST_ADD_DEF_CODE_OID", addDefOid);
			tempSp.put("MKK_INST_TIME", instTime);
			tempSp.put("MKK_INST_AMOUNT", amount.toString());
			tempSp.put("MKK_INST_REMAINDER", amount.toString());
			tempSp.put("MKK_INST_START_DATE", startDate);
			tempSp.put("MKK_INST_START_TIME", startTime);
			tempSp.put("MKK_INST_END_DATE", endDate);
			tempSp.put("MKK_INST_END_TIME", endTime);
			tempSp.put("MKK_INST_PIECED", pieced);
			tempSp.put("MKK_INST_PRIORITY", priority.toString());
			tempSp.put("MKK_INST_FROM_MEMBER_OID", instCIKMemberOid);
			tempSp.put("MKK_INST_TO_MEMBER_OID", fromMemberOid);
			tempSp.put("MKK_INST_FROM_ACC_OID", instCIKAccOid);
			tempSp.put("MKK_INST_TO_ACC_OID", fromAccOid);
			tempSp.put("MKK_INST_ISINMIC_OID", isinMicOid);
			tempSp.put("MKK_INST_FROM_SUB_OID", toSubOid);
			tempSp.put("MKK_INST_TO_SUB_OID", fromSubOid);
			tempSp.put("MKK_INST_CSD_PRIORITY", csdType.toString());
			tempSp.put("MKK_INST_MSG_SEQ_NO", msgSequence);
			tempSp.put("MKK_INST_MSG_ID_OID", msgIdOid);
			tempSp.put("MKK_INST_STATUS", KSPConstants.ANLIK);
			tempSp = ServiceExecuter.execute(tempSp);

			plEntry.setInstOid(tempSp.getAsString("MKK_INST_OID"));

			session.update(plEntry);
			session.flush();

			// Update PL_BALANCE
			plBalance.setPlBalance(plBalance.getPlBalance().subtract(plEntry.getAmount()));
			session.update(plBalance);
			session.flush();

			tempSp.clear();
			tempSp.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);
			tempSp.put("MKK_INST_ID", HibernateUtil.sequenceGenerator("SEQ_INSTRUCTION_ID"));
			tempSp.put("MKK_INST_SEQ_NO", instSeqNo);
			tempSp.put("MKK_INST_CODE_OID", instCodeOidKTTRN);
			tempSp.put("MKK_INST_DATE", instDate);
			tempSp.put("MKK_INST_ADD_DEF_CODE_OID", addDefCodeOid);
			tempSp.put("MKK_INST_STATUS", KSPConstants.ANLIK);
			tempSp.put("MKK_INST_TIME", instTime);
			tempSp.put("MKK_INST_AMOUNT", amount.toString());
			tempSp.put("MKK_INST_REMAINDER", amount.toString());
			tempSp.put("MKK_INST_START_DATE", startDate);
			tempSp.put("MKK_INST_START_TIME", startTime);
			tempSp.put("MKK_INST_END_DATE", endDate);
			tempSp.put("MKK_INST_END_TIME", endTime);
			tempSp.put("MKK_INST_PIECED", pieced);
			tempSp.put("MKK_INST_PRIORITY", priority.toString());
			tempSp.put("MKK_INST_FROM_MEMBER_OID", fromMemberOid);
			tempSp.put("MKK_INST_TO_MEMBER_OID", newMemberOid);
			tempSp.put("MKK_INST_FROM_ACC_OID", fromAccOid);
			tempSp.put("MKK_INST_TO_ACC_OID", newAccOid);
			tempSp.put("MKK_INST_ISINMIC_OID", isinMicOid);
			tempSp.put("MKK_INST_FROM_SUB_OID", fromSubOid);
			tempSp.put("MKK_INST_TO_SUB_OID", newSubOid);
			tempSp.put("MKK_INST_CSD_PRIORITY", csdType.toString());
			tempSp.put("MKK_INST_MSG_SEQ_NO", msgSequence);
			tempSp.put("MKK_INST_MSG_ID_OID", msgIdOid);
			tempSp = ServiceExecuter.execute(tempSp);

			tempSp.clear();
			tempSp.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);
			tempSp.put("MKK_INST_ID", HibernateUtil.sequenceGenerator("SEQ_INSTRUCTION_ID"));
			tempSp.put("MKK_INST_SEQ_NO", instSeqNo);
			tempSp.put("MKK_INST_CODE_OID", instCodeOidAKT);
			tempSp.put("MKK_INST_DATE", instDate);
			tempSp.put("MKK_INST_ADD_DEF_CODE_OID", addDefCodeOid);
			tempSp.put("MKK_INST_STATUS", KSPConstants.ANLIK);
			tempSp.put("MKK_INST_TIME", instTime);
			tempSp.put("MKK_INST_AMOUNT", amount.toString());
			tempSp.put("MKK_INST_REMAINDER", amount.toString());
			tempSp.put("MKK_INST_START_DATE", startDate);
			tempSp.put("MKK_INST_START_TIME", startTime);
			tempSp.put("MKK_INST_END_DATE", endDate);
			tempSp.put("MKK_INST_END_TIME", endTime);
			tempSp.put("MKK_INST_PIECED", pieced);
			tempSp.put("MKK_INST_PRIORITY", priority.toString());
			tempSp.put("MKK_INST_FROM_MEMBER_OID", newMemberOid);
			tempSp.put("MKK_INST_TO_MEMBER_OID", instAKTMemberOid);
			tempSp.put("MKK_INST_FROM_ACC_OID", newAccOid);
			tempSp.put("MKK_INST_TO_ACC_OID", instAKTAccOid);
			tempSp.put("MKK_INST_ISINMIC_OID", isinMicOid);
			tempSp.put("MKK_INST_FROM_SUB_OID", newSubOid);
			tempSp.put("MKK_INST_TO_SUB_OID", toSubOid);
			tempSp.put("MKK_INST_CSD_PRIORITY", csdType.toString());
			tempSp.put("MKK_INST_MSG_SEQ_NO", msgSequence);
			tempSp.put("MKK_INST_MSG_ID_OID", msgIdOid);
			tempSp = ServiceExecuter.execute(tempSp);

			SecTransEntry secTrans = new SecTransEntry();
			secTrans.setErrorCode(ErrorConstants._0000_errorCode);
			secTrans.setMsgSeqNo(new BigDecimal(orderRowNo));
			secTrans.setSdrMbrIdOid(fromMemberOid);
			secTrans.setSdrInvAccNoOid(fromAccOid);
			secTrans.setSdrInvSubaccNoOid(fromSubOid);
			secTrans.setRcvMbrIdOid(newMemberOid);
			secTrans.setRcvInvAccNoOid(newAccOid);
			secTrans.setRcvInvSubaccNoOid(newSubOid);
			secTrans.setAddDefCodeOid(addDefOid);
			secTrans.setSecTransOpType(KSPConstants.TRANSFER_TYPE_DIRECT);
			secTrans.setIsinMicOid(isinMicOid);
			secTrans.setTransDate(startDate);
			secTrans.setValorDate(startDate);
			secTrans.setSdrMbrText(CollateralConstants.TEMINAT_DEVIR);
			secTrans.setTransAmount(new BigDecimal(amount));
			secTrans.setTransReason(KSPConstants.TRANSFER_REASON_MEVZUAT);
			secTrans.setBlockageCode(KSPConstants.TRANSFER_BLOCKAGE_CODE_ONLY_VALOR_DATE);
			secTrans.setParcaliBlokaj(KSPConstants.TRANSFER_IS_NOT_PARTIAL_BLOCKAGE);
			secTrans.setEarliestTime(startTime);
			secTrans.setLatestTime(endTime);
			secTrans.setLatestDate(endDate);
			secTrans.setParcaliTrans(KSPConstants.TRANSFER_IS_NOT_PARTIAL_TRANSFER);
			secTrans.setGuaranteed(KSPConstants.TRANSFER_IS_NOT_GUARANTEED);
			secTrans.setMbrPriority(new BigDecimal(50));
			secTrans.setOpStat(KSPConstants.ORDER_STATUE_COMPLETED);
			secTrans.setMsgIdOid(msgIdOid);
			secTrans.setOrderType(KSPConstants.ORDER_TYPE_NEW_ENTER);
			secTrans.setPartialCompleted(KSPConstants.ORDER_IS_NOT_PARTIAL_COMPLETED);
			secTrans.setImmediateTransfer(KSPConstants.TRANSFER_IS_IMMEDIATE);
			secTrans.setConfirmMsgIdOid(msgIdOid);
			secTrans.setTransferComment(description);
			session.save(secTrans);

			PlEntry plEntryGr = new PlEntry();
			plEntryGr.setPlComment(description);
			plEntryGr.setMsgIdOid(msgIdOid);
			plEntryGr.setMsgSeqNo(Long.parseLong(orderRowNo));
			plEntryGr.setValorDate(valorDate);
			plEntryGr.setPlType(rtType);
			plEntryGr.setPlContractno(plNewRef);
			plEntryGr.setPlReason(plNewReason);
			plEntryGr.setMemberBySdrMbrIdOid(newMemberOid);
			plEntryGr.setMemberByRcvMbrIdOid(toMemberOid);
			plEntryGr.setAccountByRcvAccIdOid(instAKTAccOid);
			plEntryGr.setAccountBySdrAccIdOid(newAccOid);
			plEntryGr.setAmount(new BigDecimal(amount));
			plEntryGr.setIsinsMicOid(isinMicOid);
			plEntryGr.setSecAdditionalDefOid(addDefOid);
			plEntryGr.setSdrSubaccNoOid(newSubOid);
			plEntryGr.setRcvSubaccNoOid(toSubOid);
			plEntryGr.setOpStat(KABUL_ONAY);
			plEntryGr.setAccountByPlRcvAccIdOid(plToAccOid);
			plEntryGr.setInstOid(tempSp.getAsString("MKK_INST_OID"));

			session.save(plEntryGr);
			session.flush();

			String plOid = CollateralUtil.findPlList(plEntryGr);
			if (plOid == null) {
				PlList plList = new PlList();
				plList.setAccountByRcvAccIdOid(plEntryGr.getAccountByRcvAccIdOid());
				plList.setAccountBySdrAccIdOid(plEntryGr.getAccountBySdrAccIdOid());
				plList.setAccountByPlRcvAccIdOid(plEntryGr.getAccountByPlRcvAccIdOid());
				plList.setMemberByRcvMbrIdOid(plEntryGr.getMemberByRcvMbrIdOid());
				plList.setMemberBySdrMbrIdOid(plEntryGr.getMemberBySdrMbrIdOid());
				plList.setPlContractno(plEntryGr.getPlContractno());
				plList.setPlReason(plEntryGr.getPlReason());
				plList.setRcvSubaccNoOid(plEntryGr.getRcvSubaccNoOid());
				plList.setSdrSubaccNoOid(plEntryGr.getSdrSubaccNoOid());
				session.save(plList);
				session.flush();
				plOid = plList.getObjid();
			}

			PlBalance newPlBalance = CollateralUtil.investorAccountListExist(plOid, plEntryGr.getIsinsMicOid(), plEntryGr.getSecAdditionalDefOid());

			if (newPlBalance != null) {
				newPlBalance.setPlBalance(plEntryGr.getAmount().add(newPlBalance.getPlBalance()));
				session.update(newPlBalance);
				session.flush();
			}
			else {
				newPlBalance = new PlBalance();
				newPlBalance.setBalDate(new MKKDateTime(true).toDateString());
				newPlBalance.setIsinsMicOid(plEntryGr.getIsinsMicOid());
				newPlBalance.setPlBalance(plEntryGr.getAmount());
				newPlBalance.setSecAdditionalDefOid(plEntryGr.getSecAdditionalDefOid());
				newPlBalance.setPlOid(plOid);
				session.save(newPlBalance);
				session.flush();
			}

			tempSp.clear();
			tempSp.put("ERROR_CODE", ErrorConstants._0000_errorCode);
			tempSp.put("SENDER_REFERENCE", senderReference);
			tempSp.put("ORDER_INDEX", orderRowNo);
			tempSp.put("MESSAGE_OID", msgIdOid);
			tempSp.put("MESSAGE_ID", msgId);
			tempSp.put("SENDER_MEMBER", senderMember);
			tempSp.put("TYPE", "RT");
			tempSp.put("PURPOSE", purpose);
			tempSp.put("GONDEREN_UYE_KODU", fromMemberCode);
			tempSp.put("SAKLAMACI_UYE_KODU", toMemberCode);
			tempSp.put("VALOR_TARIHI", valorDate);
			tempSp.put("SAKLAMA_HESAP", toAccNo);
			tempSp.put("SAKLAMA_ALT_HESAP", toSubAccNo);
			tempSp.put("ALAN_HESAP", toAccNo);
			tempSp.put("REFERANS", plRef);
			tempSp.put("NEDEN", plReason);
			tempSp.put("MIC", micKodu);
			tempSp.put("ISIN", isinKodu);
			tempSp.put("EK_TANIM", addDefKodu);
			tempSp.put("GONDEREN_HESAP", fromAccNo);
			tempSp.put("GONDEREN_ALT_HESAP", fromSubAcc);
			tempSp.put("ADET", amount);

			CollateralUtil.makeCollateralNotificationInTx(tempSp);
		}
		catch (Exception e) {
			inSp.remove("PURPOSE");
			inSp.remove("MSG_FUNCTION_OID");

			KSPException kspExc = new KSPException(e);

			inSp.put("ERROR_CODE", kspExc.getCode());
			inSp.put("ERROR_DETAILS", kspExc.getMessage());
			inSp.put("ORDER_INDEX", orderRowNo);
			inSp.put("MESSAGE_OID", msgIdOid);
			inSp.put("MESSAGE_ID", msgId);
			inSp.put("SENDER_MEMBER", senderMember);
			inSp.put("REFERANS", plRef);
			inSp.put("SENDER", sender);
			inSp.put("VALOR_TARIHI", valorDate);
			inSp.put("PURPOSE", purpose);
			inSp.put("TYPE", KSPConstants.REHIN_TEMINAT);

			CollateralUtil.makeCollateralNotification(inSp);

			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	private static String getMemberOid(String mbrId) throws KSPException {
		Member member = new MemberModel().findByMbrId(mbrId);
		if (member == null)
			throw new KSPException(ErrorConstants.M078_errorCode, "İlgili üye bilgileri bulunamadı.");
		else
			return member.getObjid();
	}

	private static String getAccountOid(String userType, String memberCode, String accNo, String senderOrReceiver) throws KSPException {
		SP serviceSP = new SP();
		serviceSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_ACCOUNT);
		serviceSP.put("USER_TYPE", userType);
		serviceSP.put("MSG_TYPE", KSPConstants.REHIN_TEMINAT);
		serviceSP.put("MSG_FUNCTION", CollateralConstants.RT20_PURPOSE_EXIT_ENTRY);
		serviceSP.put("SEND_OR_RECEIVE", senderOrReceiver);
		serviceSP.put("MEMBER_ID", memberCode);
		serviceSP.put("ACC_NO", accNo);

		return ServiceExecuter.execute(serviceSP).get("ACC_OID").toString();
	}

	private static String getSubAccountOid(String subAccNo) throws KSPException {
		SP serviceSP = new SP();
		serviceSP.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_CODE);
		serviceSP.put("subAccCode", subAccNo);
		serviceSP = ServiceExecuter.execute(serviceSP);
		if (!serviceSP.isEmpty())
			return serviceSP.get("subAccOid").toString();
		else
			throw new KSPException(TM44_errorCode, "Sistem Hatası. Alt Hesap Sistemde Bulunamadı!.");
	}

	private static SP getInvestorSP(String memberCode, String accNo) throws KSPException {
		SP serviceSP = new SP();
		serviceSP.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_MBR_ACCNO);
		serviceSP.put("MEMBER_ID", memberCode);
		serviceSP.put("ACC_NO", accNo);
		SP resultSP = ServiceExecuter.execute(serviceSP);
		if (resultSP.isEmpty())
			throw new KSPException(Y134_errorCode, "Saklama Hesabının MKK Sicil Numarası Olmalıdır.!");
		else
			return resultSP;
	}
}