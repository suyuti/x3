package tr.com.mkk.ksp.collateral;

import static tr.com.mkk.ksp.collateral.internal.CollateralConstants.KABUL_ONAY;
import static tr.com.mkk.ksp.collateral.internal.CollateralConstants.RT50_REQUEST_BACKUP_MBR_TRANSFER_OF_COLLATERAL;
import static tr.com.mkk.ksp.collateral.internal.CollateralConstants.RT_CIKIS;
import static tr.com.mkk.ksp.collateral.internal.CollateralConstants.RT_GIRIS;
import static tr.com.mkk.ksp.collateral.internal.CollateralConstants.TEMINAT_DEVIR;

import java.math.BigDecimal;
import java.util.HashSet;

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
import tr.com.mkk.ksp.transfer.orm.SecTransEntry;

/**
 * Yedek Üyeye rehin teminat aktarımı
 * 
 * @author aaytar
 */
@Component(name = MksComponent.Collateral)
public final class RT50 implements ErrorConstants {

	@MksService(serviceName = MksServiceEnum.RT50_TRANSFER_RESPONSE)
	public SP process(SP inSp) throws KSPException {

		Session session = null;
		SP tempSp = new SP();
		try {
			session = HibernateUtil.getSession();

			String valorDate = inSp.getAsString("MKK_RT_VALOR_DATE");
			String fromMemberCode = inSp.getAsString("MKK_RT_FROM_MBR_CODE");
			String fromAccNo = inSp.getAsString("MKK_RT_FROM_ACCOUNT");
			String fromSubAcc = inSp.getAsString("MKK_RT_FROM_SUBACCOUNT");

			String toMemberCode = inSp.getAsString("MKK_RT_TO_MBR_CODE");
			String toAccNo = inSp.getAsString("MKK_RT_TO_ACCOUNT");
			String toSubAccNo = inSp.getAsString("MKK_RT_TO_SUBACCOUNT");

			String newMemberCode = inSp.getAsString("MKK_RT_NEW_MBR_CODE");
			String newAccNo = inSp.getAsString("MKK_RT_NEW_ACCOUNT");
			String newSubAccNo = inSp.getAsString("MKK_RT_NEW_SUBACCOUNT");

			String amount = inSp.getAsString("MKK_RT_ADET");

			String msgIdOid = inSp.getAsString("MKK_RT_MSG_ID_OID");
			String msgId = inSp.getAsString("MKK_RT_MSG_ID");
			String sender = inSp.getAsString("MKK_RT_SENDER");
			String senderMember = inSp.getAsString("MKK_RT_SENDER_MEMBER");

			String orderRowNo = inSp.getAsString("MKK_RT_ORDER_NO");
			String plReason = inSp.getAsString("MKK_RT_PL_REASON");
			String plNewReason = inSp.getAsString("MKK_RT_PL_NEW_REASON");

			String micKodu = inSp.getAsString("MKK_RT_MIC");
			String isinKodu = inSp.getAsString("MKK_RT_ISIN");
			String addDefKodu = inSp.getAsString("MKK_RT_EK_TANIM");

			String plRef = inSp.getAsString("MKK_RT_REF");
			plRef = plRef.trim();
			if (plRef.equals("")) {
				plRef = " ";
			}

			// OID RELATED
			String fromMemberOid = "";
			String newMemberOid = "";
			String toMemberOid = "";
			String fromAccOid = "";
			String newAccOid = "";
			String toAccOid = "";
			String fromSubOid = "";
			String newSubOid = "";
			String toSubOid = "";
			String addDefOid = "";
			String isinMicOid = "";

			tempSp.clear();
			tempSp.put("USER_CODE", sender);
			tempSp.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
			String userType = ServiceExecuter.execute(tempSp).getAsString("USER_TYPE");

			tempSp.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
			tempSp.put("USER_CODE", sender);
			tempSp.put("MBR_ID", senderMember);
			tempSp.put("MSG_TYPE", KSPConstants.REHIN_TEMINAT);
			tempSp.put("MSG_PURPOSE", RT50_REQUEST_BACKUP_MBR_TRANSFER_OF_COLLATERAL);
			tempSp = ServiceExecuter.execute(tempSp);
			if (tempSp.isEmpty())
				throw new KSPException(MY04_errorCode, "Gönderen Kullanıcının Bu İşlemi Yapmaya Yetkisi Yoktur!.");

			// From Member
			tempSp.clear();
			tempSp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			tempSp.put("MEMBER_ID", fromMemberCode);
			tempSp = ServiceExecuter.execute(tempSp);
			fromMemberOid = tempSp.get("MBR_OID").toString();

			// To Member
			tempSp.clear();
			tempSp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			tempSp.put("MEMBER_ID", toMemberCode);
			tempSp = ServiceExecuter.execute(tempSp);
			toMemberOid = tempSp.get("MBR_OID").toString();

			// new Member
			tempSp.clear();
			tempSp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			tempSp.put("MEMBER_ID", newMemberCode);
			tempSp = ServiceExecuter.execute(tempSp);
			newMemberOid = tempSp.get("MBR_OID").toString();

			// new SubAccount
			tempSp.clear();
			tempSp.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_CODE);
			tempSp.put("subAccCode", newSubAccNo);
			tempSp = ServiceExecuter.execute(tempSp);
			if (!tempSp.isEmpty())
				newSubOid = tempSp.get("subAccOid").toString();
			else
				throw new KSPException(TM44_errorCode, "Sistem Hatası. Gönderen Alt Hesap Sistemde Bulunamadı!.");

			// newAccount
			tempSp.clear();
			tempSp.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_ACCOUNT);
			tempSp.put("USER_TYPE", userType);
			tempSp.put("MSG_TYPE", KSPConstants.REHIN_TEMINAT);
			tempSp.put("MSG_FUNCTION", CollateralConstants.RT20_PURPOSE_EXIT_ENTRY);
			tempSp.put("SEND_OR_RECEIVE", KSPConstants.RECEIVER);
			tempSp.put("MEMBER_ID", newMemberCode);
			tempSp.put("ACC_NO", newAccNo);
			tempSp = ServiceExecuter.execute(tempSp);
			newAccOid = tempSp.get("ACC_OID").toString();

			// From SubAccount
			tempSp.clear();
			tempSp.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_CODE);
			tempSp.put("subAccCode", fromSubAcc);
			tempSp = ServiceExecuter.execute(tempSp);
			if (!tempSp.isEmpty())
				fromSubOid = tempSp.get("subAccOid").toString();
			else
				throw new KSPException(TM44_errorCode, "Sistem Hatası. Gönderen Alt Hesap Sistemde Bulunamadı!.");

			// To SubACcount
			tempSp.clear();
			tempSp.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_CODE);
			tempSp.put("subAccCode", toSubAccNo);
			tempSp = ServiceExecuter.execute(tempSp);
			if (!tempSp.isEmpty())
				toSubOid = tempSp.get("subAccOid").toString();
			else
				throw new KSPException(TM44_errorCode, "Sistem Hatası. Alan Alt Hesap Sistemde Bulunamadı!.");

			// FromAccount
			tempSp.clear();
			tempSp.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_ACCOUNT);
			tempSp.put("USER_TYPE", userType);
			tempSp.put("MSG_TYPE", KSPConstants.REHIN_TEMINAT);
			tempSp.put("MSG_FUNCTION", CollateralConstants.RT20_PURPOSE_EXIT_ENTRY);
			tempSp.put("SEND_OR_RECEIVE", KSPConstants.RECEIVER);
			tempSp.put("MEMBER_ID", fromMemberCode);
			tempSp.put("ACC_NO", fromAccNo);
			tempSp = ServiceExecuter.execute(tempSp);
			fromAccOid = tempSp.get("ACC_OID").toString();

			// Gönderen Hesabının MKK Sicil Numarası Olmalıdır
			tempSp.clear();
			tempSp.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_MBR_ACCNO);
			tempSp.put("MEMBER_ID", fromMemberCode);
			tempSp.put("ACC_NO", fromAccNo);
			SP spFromInv = ServiceExecuter.execute(tempSp);
			if (tempSp.isEmpty())
				throw new KSPException(Y134_errorCode, "Saklama Hesabının MKK Sicil Numarası Olmalıdır.!");

			// ToAccount
			tempSp.clear();
			tempSp.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
			tempSp.put("MEMBER_ID", toMemberCode);
			tempSp.put("ACC_NO", toAccNo);
			tempSp = ServiceExecuter.execute(tempSp);
			toAccOid = tempSp.get("ACC_OID").toString();

			tempSp.clear();
			tempSp.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_ACCOUNT);
			tempSp.put("USER_TYPE", userType);
			tempSp.put("MSG_TYPE", KSPConstants.REHIN_TEMINAT);
			tempSp.put("MSG_FUNCTION", CollateralConstants.RT20_PURPOSE_EXIT_ENTRY);
			tempSp.put("SEND_OR_RECEIVE", KSPConstants.SENDER);
			tempSp.put("ACC_OID", toAccOid);
			ServiceExecuter.execute(tempSp);

			// Saklama Hesabının MKK Sicil Numarası Olmalıdır
			tempSp.clear();
			tempSp.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_MBR_ACCNO);
			tempSp.put("MEMBER_ID", toMemberCode);
			tempSp.put("ACC_NO", toAccNo);
			tempSp = ServiceExecuter.execute(tempSp);
			if (tempSp.isEmpty())
				throw new KSPException(Y134_errorCode, "Saklama Hesabının MKK Sicil Numarası Olmalıdır.!");

			// Aktarılan Hesabının MKK Sicil Numarası Olmalıdır
			tempSp.clear();
			tempSp.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_MBR_ACCNO);
			tempSp.put("MEMBER_ID", newMemberCode);
			tempSp.put("ACC_NO", newAccNo);
			SP spNewInv = ServiceExecuter.execute(tempSp);

			// Isin,Mic
			tempSp.clear();
			tempSp.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
			tempSp.put("MIC", micKodu);
			tempSp.put("ISIN", isinKodu);
			tempSp = ServiceExecuter.execute(tempSp);
			if (!tempSp.isEmpty())
				isinMicOid = tempSp.get("ISIN_MIC_OID").toString();
			else
				throw new KSPException(H086_errorCode, "Sistem Hatası. Kıymet Sistemde Tanımlı Değil!.");

			if (spFromInv.getSize("LIST") == spNewInv.getSize("LIST")) {
				String fromInv;
				String toInv;
				HashSet<String> invSet = new HashSet<String>();
				for (int i = 0; i < spFromInv.getSize("LIST"); i++) {
					fromInv = spFromInv.getAsString("LIST", i, "REG_NO");
					invSet.add(fromInv);
				}

				for (int i = 0; i < spNewInv.getSize("LIST"); i++) {
					toInv = spNewInv.getAsString("LIST", i, "REG_NO");
					if (invSet.add(toInv)) {
						throw new KSPException(RT64_errorCode);
					}
				}
			}
			else
				throw new KSPException(RT64_errorCode);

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

			String plListOid = CollateralUtil.findPlList(plRef, plReason, toSubOid, fromMemberOid, toMemberOid, fromAccOid, toAccOid, toAccOid);
			PlBalance plBalance = null;
			if (StringUtils.isEmpty(plListOid))
				throw new KSPException(RT59_errorCode, "Aktarım yapılacak Rehin Teminat kaydı bulunamadı.");
			else {
				plBalance = CollateralUtil.investorAccountListExist(plListOid, isinMicOid, addDefOid);
				if (null == plBalance)
					throw new KSPException(RT59_errorCode, "Aktarım yapılacak Rehin Teminat kaydı bulunamadı.");
				else {
					if (plBalance.getPlBalance().compareTo(new BigDecimal(amount)) < 0)
						throw new KSPException(B056_errorCode, "");
				}
			}

			try {
				session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(plBalance);
				session.refresh(plBalance);
			}
			catch (HibernateException e) {
				throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu başka bir kullanıcı tarafından değiştirildi.");
			}

			if (CollateralUtil.isPlExitFlagY(plBalance.getObjid()))
				throw new KSPException(RT26_errorCode, "PL_EXIT_FLAG = Y ise rehin teminat çıkış işlemi yapılamaz");

			// Kıymet sınıfı DİBS ise, Rehin Teminat girilecek adet küsuratlı
			// olamaz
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
			plEntry.setAccountByPlRcvAccIdOid(toAccOid);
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
			tempSp.put("MKK_INST_FROM_MEMBER_OID", toMemberOid);
			tempSp.put("MKK_INST_TO_MEMBER_OID", fromMemberOid);
			tempSp.put("MKK_INST_FROM_ACC_OID", toAccOid);
			tempSp.put("MKK_INST_TO_ACC_OID", fromAccOid);
			tempSp.put("MKK_INST_ISINMIC_OID", isinMicOid);
			tempSp.put("MKK_INST_FROM_SUB_OID", toSubOid);
			tempSp.put("MKK_INST_TO_SUB_OID", fromSubOid);
			tempSp.put("MKK_INST_CSD_PRIORITY", csdType.toString());
			tempSp.put("MKK_INST_MSG_SEQ_NO", msgSequence);
			tempSp.put("MKK_INST_MSG_ID_OID", msgIdOid);
			tempSp.put("MKK_INST_STATUS", KSPConstants.GERCEKLESTI);
			tempSp = ServiceExecuter.execute(tempSp);

			plEntry.setInstOid(tempSp.getAsString("MKK_INST_OID"));

			session.update(plEntry);
			session.flush();

			// Update elus balance log entry record
			CollateralUtil.updateElusEntryRecord(plEntry.getPlContractno(), tempSp.getAsString("MKK_INST_OID"), false);

			plBalance.setPlBalance(plBalance.getPlBalance().subtract(plEntry.getAmount()));
			session.update(plBalance);
			session.flush();

			PlEntry plEntryGr = new PlEntry();
			plEntryGr.setPlComment(TEMINAT_DEVIR);
			plEntryGr.setMsgIdOid(msgIdOid);
			plEntryGr.setMsgSeqNo(Long.parseLong(orderRowNo));
			plEntryGr.setValorDate(valorDate);
			plEntryGr.setPlType(RT_GIRIS);
			plEntryGr.setPlContractno(plRef);
			plEntryGr.setPlReason(plNewReason);
			plEntryGr.setMemberBySdrMbrIdOid(newMemberOid);
			plEntryGr.setMemberByRcvMbrIdOid(toMemberOid);
			plEntryGr.setAccountByRcvAccIdOid(toAccOid);
			plEntryGr.setAccountBySdrAccIdOid(newAccOid);
			plEntryGr.setAmount(new BigDecimal(amount));
			plEntryGr.setIsinsMicOid(isinMicOid);
			plEntryGr.setSecAdditionalDefOid(addDefOid);
			plEntryGr.setSdrSubaccNoOid(newSubOid);
			plEntryGr.setRcvSubaccNoOid(toSubOid);
			plEntryGr.setOpStat(KABUL_ONAY);
			plEntryGr.setAccountByPlRcvAccIdOid(toAccOid);

			tempSp.clear();
			tempSp.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);
			tempSp.put("MKK_INST_ID", HibernateUtil.sequenceGenerator("SEQ_INSTRUCTION_ID"));
			tempSp.put("MKK_INST_SEQ_NO", instSeqNo);
			tempSp.put("MKK_INST_CODE_OID", instCodeOidAKT);
			tempSp.put("MKK_INST_DATE", instDate);
			tempSp.put("MKK_INST_ADD_DEF_CODE_OID", addDefCodeOid);
			tempSp.put("MKK_INST_STATUS", KSPConstants.GERCEKLESTI);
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
			tempSp.put("MKK_INST_TO_MEMBER_OID", toMemberOid);
			tempSp.put("MKK_INST_FROM_ACC_OID", newAccOid);
			tempSp.put("MKK_INST_TO_ACC_OID", toAccOid);
			tempSp.put("MKK_INST_ISINMIC_OID", isinMicOid);
			tempSp.put("MKK_INST_FROM_SUB_OID", newSubOid);
			tempSp.put("MKK_INST_TO_SUB_OID", toSubOid);
			tempSp.put("MKK_INST_CSD_PRIORITY", csdType.toString());
			tempSp.put("MKK_INST_MSG_SEQ_NO", msgSequence);
			tempSp.put("MKK_INST_MSG_ID_OID", msgIdOid);
			tempSp = ServiceExecuter.execute(tempSp);

			tempSp.clear();
			tempSp.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);
			tempSp.put("MKK_INST_ID", HibernateUtil.sequenceGenerator("SEQ_INSTRUCTION_ID"));
			tempSp.put("MKK_INST_SEQ_NO", instSeqNo);
			tempSp.put("MKK_INST_CODE_OID", instCodeOidKTTRN);
			tempSp.put("MKK_INST_DATE", instDate);
			tempSp.put("MKK_INST_ADD_DEF_CODE_OID", addDefCodeOid);
			tempSp.put("MKK_INST_STATUS", KSPConstants.GERCEKLESTI);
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
			session.save(secTrans);

			plEntry.setInstOid(tempSp.getAsString("MKK_INST_OID"));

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

			PlBalance plBal = CollateralUtil.investorAccountListExist(plOid, plEntryGr.getIsinsMicOid(), plEntryGr.getSecAdditionalDefOid());

			if (plBal != null) {
				plBal.setPlBalance(plEntryGr.getAmount().add(plBal.getPlBalance()));
				session.update(plBal);
				session.flush();
			}
			else {
				plBal = new PlBalance();
				plBal.setBalDate(new MKKDateTime(true).toDateString());
				plBal.setIsinsMicOid(plEntryGr.getIsinsMicOid());
				plBal.setPlBalance(plEntryGr.getAmount());
				plBal.setSecAdditionalDefOid(plEntryGr.getSecAdditionalDefOid());
				plBal.setPlOid(plOid);
				session.save(plBal);
				session.flush();
			}

			tempSp.clear();
			tempSp.put("ERROR_CODE", ErrorConstants._0000_errorCode);
			tempSp.put("SENDER_REFERENCE", inSp.getAsString("SENDER_REFERENCE"));
			tempSp.put("ORDER_INDEX", orderRowNo);
			tempSp.put("MESSAGE_OID", msgIdOid);
			tempSp.put("MESSAGE_ID", msgId);
			tempSp.put("SENDER_MEMBER", senderMember);
			tempSp.put("TYPE", "RT");
			tempSp.put("PURPOSE", RT50_REQUEST_BACKUP_MBR_TRANSFER_OF_COLLATERAL);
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
			inSp.put("ERROR_CODE", new KSPException(e).getCode());
			inSp.put("ERROR_DETAILS", new KSPException(e).getMessage());
			inSp.put("ORDER_INDEX", inSp.getAsString("MKK_RT_ORDER_NO"));
			inSp.put("MESSAGE_OID", inSp.getAsString("MKK_RT_MSG_ID_OID"));
			inSp.put("MESSAGE_ID", inSp.getAsString("MKK_RT_MSG_ID"));
			inSp.put("SENDER_MEMBER", inSp.getAsString("MKK_RT_SENDER_MEMBER"));
			inSp.put("REFERANS", inSp.getAsString("MKK_RT_REF"));
			inSp.put("SENDER", inSp.getAsString("MKK_RT_SENDER"));
			inSp.put("VALOR_TARIHI", inSp.getAsString("MKK_RT_VALOR_DATE"));
			inSp.put("PURPOSE", RT50_REQUEST_BACKUP_MBR_TRANSFER_OF_COLLATERAL);
			inSp.put("TYPE", KSPConstants.REHIN_TEMINAT);
			CollateralUtil.makeCollateralNotification(inSp);
			ExceptionHandler.throwException(e);
		}
		finally {
		}
		return new SP();
	}
}