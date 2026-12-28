package tr.com.mkk.ksp.collateral;
import static tr.com.mkk.ksp.collateral.internal.CollateralConstants.ILK_KABUL;
import static tr.com.mkk.ksp.collateral.internal.CollateralConstants.ILK_RED;
import static tr.com.mkk.ksp.collateral.internal.CollateralConstants.KABUL_DUZELTME;
import static tr.com.mkk.ksp.collateral.internal.CollateralConstants.KABUL_ONAY;
import static tr.com.mkk.ksp.collateral.internal.CollateralConstants.RED_ONAY;

import java.math.BigDecimal;
import java.util.Iterator;

import org.hibernate.HibernateException;
import org.hibernate.LockMode;
import org.hibernate.LockOptions;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.collateral.internal.CollateralConstants;
import tr.com.mkk.ksp.collateral.internal.CollateralUtil;
import tr.com.mkk.ksp.collateral.orm.PlBalance;
import tr.com.mkk.ksp.collateral.orm.PlEntry;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

/**
 * Girilmiş RT Bilgisinin Kabul Onay/Red Onay/Güncelleme Yapılması İşlemi işlemi
 * için yazılmış sınıf.
 * 
 * @author vdogan
 * @ex-author aguner
 * @param inSp
 * @return SP
 * @throws KSPException
 * @author gerdogdu
 */
@Component(name = MksComponent.Collateral)
public final class RT16 implements ErrorConstants {

	/**
	 * MKK_RT_NEW_PL_ACCEPT
	 * 
	 * İlk Kabul ALmış Olan Kayıtların Kabul Edilmesi İçin Yazılmış Bir
	 * Servistir.
	 * 
	 * @param inSp
	 * @return SP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MKK_RT_NEW_PL_ACCEPT)
	public SP processOrder_NEW_PL_ACCEPT(SP inSp) throws KSPException {
		Session session = null;
		Iterator iterator = null;
		SP tempSp = new SP();
		try {
			session = HibernateUtil.getSession();

			String relatedMsgId = inSp.getAsString("MKK_RT_MKK_MSJ_NO");
			String acceptedOrderNo = inSp.getAsString("MKK_RT_EMIR_SIRA_NO");
			String sender = inSp.getAsString("MKK_RT_SENDER");
			String senderMember = inSp.getAsString("MKK_RT_SENDER_MEMBER");
			String refMessageOid = "";

			tempSp = new SP();
			tempSp.put("USER_CODE", sender);
			tempSp.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);

			String userType = ServiceExecuter.execute(tempSp).getAsString("USER_TYPE");

			String talimatId = HibernateUtil.sequenceGenerator("SEQ_INSTRUCTION_ID");

			tempSp.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_MESSAGE);
			tempSp.put("MESSAGE_ID", relatedMsgId);
			tempSp = ServiceExecuter.execute(tempSp);
			if (!tempSp.isEmpty())
				refMessageOid = tempSp.get("MESSAGE_OID").toString();
			else
				throw new KSPException(MF31_errorCode, "Sistem Hatası. Kabul Edilecek Referans Numarası Sistemde Bulunamadı!.");

			PlEntry plEntry = CollateralUtil.findOrderStatus(refMessageOid, acceptedOrderNo);

			// Saklamacı Uye Kodunu alalim
			tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			tempSp.put("OID", plEntry.getMemberByRcvMbrIdOid());
			tempSp = ServiceExecuter.execute(tempSp);
			String rcvMbrId = tempSp.get("MBR_ID").toString();

			// Gönderen Kullanıcının Saklamacı Üyede İşlem Yapma Yetkisi
			// Olmalıdır;
			tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
			tempSp.put("USER_CODE", sender);
			tempSp.put("MBR_ID", rcvMbrId);
			tempSp.put("MSG_TYPE", KSPConstants.REHIN_TEMINAT);
			tempSp.put("MSG_PURPOSE", CollateralConstants.RT16_PURPOSE_ACCEPT);
			tempSp = ServiceExecuter.execute(tempSp);
			if (tempSp.isEmpty())
				throw new KSPException(MY04_errorCode,
						"Gönderen Kullanıcının Bu İşlemi Yapmaya Yetkisi Yoktur!.");

			try {
				session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(plEntry);
				session.refresh(plEntry);
			}
			catch (HibernateException e) {
				throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu başka bir kullanıcı tarafından değiştirildi.");
			}

			String msgIdOid = plEntry.getMsgIdOid();
			String fromMemberOid = plEntry.getMemberBySdrMbrIdOid();
			String toMemberOid = plEntry.getMemberByRcvMbrIdOid();
			String fromAccountOid = plEntry.getAccountBySdrAccIdOid();
			String toAccountOid = plEntry.getAccountByRcvAccIdOid();
			String plRecAccOid = plEntry.getAccountByPlRcvAccIdOid();
			String isinMicOid = plEntry.getIsinsMicOid();
			String plRef = plEntry.getPlContractno();
			String plReason = plEntry.getPlReason();
			String explanation = plEntry.getPlComment();
			String addDefOid = plEntry.getSecAdditionalDefOid();
			String toSubAccOid = plEntry.getRcvSubaccNoOid();
			String fromSubAccOid = plEntry.getSdrSubaccNoOid();

			// ToMember Kodunu alalim
			tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			tempSp.put("OID", toMemberOid);
			tempSp = ServiceExecuter.execute(tempSp);
			String toMbrCode = tempSp.get("MBR_ID").toString();

			// Valör Tarihi Güncel Tarihe Eşit veya Büyük Olmalıdır
			String valorDate = plEntry.getValorDate();
			if (!MKKDateTimeUtil.isEqualsDate(new MKKDateTime(valorDate), new MKKDateTime(true)))
				throw new KSPException(T094_errorCode, "Valör Tarihi Güncel Tarihe Eşit Olmalıdır");

			// Emir Durumu İlk Kabul Olmalıdır
			if (!plEntry.getOpStat().equals(ILK_KABUL))
				throw new KSPException(M030_errorCode, "Emir Durumu İlk Kabul Olmalıdır");

			// Mesajdaki İlgili Üye Kontrolü
			tempSp.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);
			tempSp.put("USER_TYPE", userType);
			tempSp.put("MSG_TYPE", KSPConstants.REHIN_TEMINAT);
			tempSp.put("MSG_FUNCTION", CollateralConstants.RT16_PURPOSE_ACCEPT);
			tempSp.put("SEND_OR_RECEIVE", KSPConstants.SENDER);
			tempSp.put("MBR_OID", fromMemberOid);
			tempSp = ServiceExecuter.execute(tempSp);
			String fromMbrId = tempSp.getAsString("MBR_ID");

			// Gönderen Hesap Kontrolü
			tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_ACCOUNT);
			tempSp.put("USER_TYPE", userType);
			tempSp.put("MSG_TYPE", KSPConstants.REHIN_TEMINAT);
			tempSp.put("MSG_FUNCTION", CollateralConstants.RT16_PURPOSE_ACCEPT);
			tempSp.put("SEND_OR_RECEIVE", KSPConstants.SENDER);
			tempSp.put("ACC_OID", plEntry.getAccountBySdrAccIdOid());
			tempSp = ServiceExecuter.execute(tempSp);

			// Alan Hesap Kontrolü
			tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_ACCOUNT);
			tempSp.put("USER_TYPE", userType);
			tempSp.put("MSG_TYPE", KSPConstants.REHIN_TEMINAT);
			tempSp.put("MSG_FUNCTION", CollateralConstants.RT16_PURPOSE_ACCEPT);
			tempSp.put("SEND_OR_RECEIVE", KSPConstants.RECEIVER);
			tempSp.put("ACC_OID", plEntry.getAccountByRcvAccIdOid());
			tempSp = ServiceExecuter.execute(tempSp);

			// MIC+ISIN Kodu Tanımlı Olmalıdır
			tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_ISIN_MIC);
			tempSp.put("ISIN_MIC_OID", plEntry.getIsinsMicOid());
			tempSp.put("USER_TYPE", userType);
			tempSp.put("MSG_TYPE", KSPConstants.REHIN_TEMINAT);
			tempSp.put("MSG_FUNCTION", CollateralConstants.RT16_PURPOSE_ACCEPT);
			ServiceExecuter.execute(tempSp);

			// Ek Tanım Tanımlı Olmalıdır
			tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_SEC_ADDEF);
			tempSp.put("ADD_DEF_OID", plEntry.getSecAdditionalDefOid());
			tempSp.put("USER_TYPE", userType);
			tempSp.put("MSG_TYPE", KSPConstants.REHIN_TEMINAT);
			tempSp.put("MSG_FUNCTION", CollateralConstants.RT16_PURPOSE_ACCEPT);
			tempSp.put("SENDER_RECEIVER", KSPConstants.RECEIVER);
			tempSp.put("MBR_OID", fromMemberOid);
			ServiceExecuter.execute(tempSp);

			tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.MKK_INST_FIND_INST_CODE);
			tempSp.put("MKK_INST_CODE", KSPConstants.REHIN_TEMINAT_AKTARIM_TALIMATI);
			tempSp = ServiceExecuter.execute(tempSp);

			// Talimat Oluşturalım
			String instId = talimatId; // Talimat Numarası Servisten Alınacak
			String instSeqNo = Integer.toString(1);
			String instCodeOid = tempSp.getAsString("MKK_INST_CODE_OID");
			String instDate = new MKKDateTime(true).toDateString();
			String addDefCodeOid = plEntry.getSecAdditionalDefOid();
			String instStatus = KSPConstants.ANLIK;
			String instTime = new MKKDateTime(false).toTimeString();
			BigDecimal amount = plEntry.getAmount();
			String startDate = new MKKDateTime(valorDate).toString();
			String startTime = KSPConstants.DEFAULT_INST_START_TIME;
			String endDate = new MKKDateTime(valorDate).toString();
			String endTime = KSPConstants.DEFAULT_INST_END_TIME;
			String pieced = "N";
			BigDecimal priority = new BigDecimal("50");
			BigDecimal csdType = new BigDecimal("0");
			BigDecimal msgSequence = new BigDecimal(plEntry.getMsgSeqNo());

			tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_CODE);
			tempSp.put("subAccCode", KSPConstants.TRANSFER_EDILECEK_KIYMETLER);
			tempSp = ServiceExecuter.execute(tempSp);
			String fromSubOid = "";
			if (!tempSp.isEmpty())
				fromSubOid = tempSp.get("subAccOid").toString();
			else
				throw new KSPException(TM44_errorCode, "Sistem Hatası. Gönderilecek Alt Hesap Sistemde Tanımlı Değil!.");

			tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);
			tempSp.put("MKK_INST_ID", instId);
			tempSp.put("MKK_INST_SEQ_NO", instSeqNo);
			tempSp.put("MKK_INST_CODE_OID", instCodeOid);
			tempSp.put("MKK_INST_DATE", instDate);
			tempSp.put("MKK_INST_ADD_DEF_CODE_OID", addDefCodeOid);
			tempSp.put("MKK_INST_STATUS", instStatus);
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
			tempSp.put("MKK_INST_TO_MEMBER_OID", toMemberOid);
			tempSp.put("MKK_INST_FROM_ACC_OID", fromAccountOid);
			tempSp.put("MKK_INST_TO_ACC_OID", toAccountOid);
			tempSp.put("MKK_INST_ISINMIC_OID", isinMicOid);
			tempSp.put("MKK_INST_FROM_SUB_OID", fromSubOid);
			tempSp.put("MKK_INST_TO_SUB_OID", plEntry.getRcvSubaccNoOid());
			tempSp.put("MKK_INST_CSD_PRIORITY", csdType.toString());
			tempSp.put("MKK_INST_MSG_SEQ_NO", msgSequence);
			tempSp.put("MKK_INST_MSG_ID_OID", msgIdOid);

			tempSp = ServiceExecuter.execute(tempSp);

			plEntry.setOpStat(KABUL_ONAY);
			plEntry.setInstOid(tempSp.getAsString("MKK_INST_OID"));

			session.update(plEntry);
			session.flush();

			String plListOid = CollateralUtil.findPlList(plEntry);

			PlBalance plBalance = CollateralUtil.investorAccountListExist(plListOid, plEntry.getIsinsMicOid(), plEntry.getSecAdditionalDefOid());

			if (plBalance != null) {
				plBalance.setPlBalance(plEntry.getAmount().add(plBalance.getPlBalance()));
				session.update(plBalance);
				session.flush();
			}
			else {
				plBalance = new PlBalance();
				plBalance.setBalDate(new MKKDateTime(true).toDateString());
				plBalance.setIsinsMicOid(plEntry.getIsinsMicOid());
				plBalance.setPlBalance(plEntry.getAmount());
				plBalance.setRecordStatus(KSPConstants.STATUS_ACTIVE);
				plBalance.setSecAdditionalDefOid(plEntry.getSecAdditionalDefOid());
				plBalance.setPlOid(plListOid);

				session.save(plBalance);
				session.flush();
			}

			tempSp = new SP();
			tempSp.put("ERROR_CODE", ErrorConstants._0000_errorCode);
			tempSp.put("SENDER_REFERENCE", inSp.getAsString("SENDER_REFERENCE"));
			tempSp.put("ORDER_INDEX", inSp.getAsString("ORDER_INDEX"));
			tempSp.put("MESSAGE_OID", inSp.getAsString("MKK_RT_MSG_ID_OID"));
			tempSp.put("MESSAGE_ID", inSp.getAsString("MKK_RT_MKK_MSJ_NO"));
			tempSp.put("MSG_FUNCTION_OID", inSp.getAsString("MKK_RT_MSG_FUNCTION_OID"));
			tempSp.put("SENDER_MEMBER", senderMember);
			tempSp.put("MESAJ_NO", relatedMsgId);
			tempSp.put("EMIR_SIRA_NO", acceptedOrderNo);
			tempSp.put("TYPE", inSp.getAsString("MKK_RT_TYPE"));
			tempSp.put("PURPOSE", inSp.getAsString("MKK_RT_PURPOSE"));
			tempSp.put("GONDEREN_UYE_KODU", CollateralUtil.getMbrCodeFromOid(fromMemberOid));
			tempSp.put("SAKLAMACI_UYE_KODU", CollateralUtil.getMbrCodeFromOid(toMemberOid));
			tempSp.put("VALOR_TARIHI", valorDate);
			tempSp.put("SAKLAMA_HESAP", CollateralUtil.getAccFromMbrAccOid(toMbrCode, toAccountOid));
			tempSp.put("ALAN_HESAP", CollateralUtil.getAccFromMbrAccOid(toMbrCode, plRecAccOid));
			tempSp.put("SAKLAMA_ALT_HESAP", CollateralUtil.getSubAccCodeFromOid(toSubAccOid));
			tempSp.put("REFERANS", plRef);
			tempSp.put("NEDEN", plReason);
			tempSp.put("MIC", CollateralUtil.getMicFromIsinMicOid(isinMicOid));
			tempSp.put("ISIN", CollateralUtil.getIsinFromIsinMicOid(isinMicOid));
			tempSp.put("EK_TANIM", CollateralUtil.getAddDefCodeFromOid(addDefOid));
			tempSp.put("GONDEREN_HESAP", CollateralUtil.getAccFromMbrAccOid(fromMbrId, fromAccountOid));
			tempSp.put("GONDEREN_ALT_HESAP", CollateralUtil.getSubAccCodeFromOid(fromSubAccOid));
			tempSp.put("ADET", amount);
			tempSp.put("ACIKLAMA", explanation);

			CollateralUtil.makeCollateralNotificationInTx(tempSp);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(iterator);

		}
		return new SP();
	}// end of method processOrderFirstAccept

	/**
	 * MKK_RT_NEW_PL_REFUSE
	 * 
	 * İlk Red Almış Olan Kayıtların Reddedilmesi İçin Yazılmış Bir Servistir.
	 * 
	 * @param inSp
	 * @return SP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MKK_RT_NEW_PL_REFUSE)
	public SP processOrder_NEW_PL_REFUSE(SP inSp) throws KSPException {
		Session session = null;
		Iterator iterator = null;
		SP tempSp = new SP();
		try {
			session = HibernateUtil.getSession();

			String relatedMsgId = inSp.getAsString("MKK_RT_MKK_MSJ_NO");
			String refusedOrderNo = inSp.getAsString("MKK_RT_EMIR_SIRA_NO");
			String refusedExp = inSp.getAsString("MKK_RT_EXP");
			String msgIdOid = inSp.getAsString("MKK_RT_MSG_ID_OID");
			String sender = inSp.getAsString("MKK_RT_SENDER");
			String senderMember = inSp.getAsString("MKK_RT_SENDER_MEMBER");
			String refMessageOid = "";

			tempSp.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_MESSAGE);
			tempSp.put("MESSAGE_ID", relatedMsgId);
			tempSp = ServiceExecuter.execute(tempSp);
			if (!tempSp.isEmpty())
				refMessageOid = tempSp.get("MESSAGE_OID").toString();
			else
				throw new KSPException(MF31_errorCode, "Sistem Hatası. Red Edilmek İstenen Referans Numarası Sistemde Bulunamadı!.");

			PlEntry plEntry = CollateralUtil.findOrderStatus(refMessageOid, refusedOrderNo);

			// Saklamacı Uye Kodunu alalim
			tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			tempSp.put("OID", plEntry.getMemberByRcvMbrIdOid());
			tempSp = ServiceExecuter.execute(tempSp);
			String rcvMbrId = tempSp.get("MBR_ID").toString();

			// Gönderen Kullanıcının Saklamacı Üyede İşlem Yapma Yetkisi
			// Olmalıdır;
			tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
			tempSp.put("USER_CODE", sender);
			tempSp.put("MBR_ID", rcvMbrId);
			tempSp.put("MSG_TYPE", KSPConstants.REHIN_TEMINAT);
			tempSp.put("MSG_PURPOSE", CollateralConstants.RT16_PURPOSE_REFUSE);
			tempSp = ServiceExecuter.execute(tempSp);
			if (tempSp.isEmpty())
				throw new KSPException(MY04_errorCode,
						"Gönderen Kullanıcının Bu İşlemi Yapmaya Yetkisi Yoktur!.");

			try {

				session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(plEntry);
				session.refresh(plEntry);

			}
			catch (HibernateException e) {
				throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu başka bir kullanıcı tarafından değiştirildi.");
			}

			String fromMemberOid = plEntry.getMemberBySdrMbrIdOid();
			String toMemberOid = plEntry.getMemberByRcvMbrIdOid();
			String fromAccountOid = plEntry.getAccountBySdrAccIdOid();
			String toAccountOid = plEntry.getAccountByRcvAccIdOid();
			String plRecAccOid = plEntry.getAccountByPlRcvAccIdOid();
			String isinMicOid = plEntry.getIsinsMicOid();
			String plRef = plEntry.getPlContractno();
			String plReason = plEntry.getPlReason();
			String explanation = plEntry.getPlComment();
			String addDefOid = plEntry.getSecAdditionalDefOid();
			String toSubAccOid = plEntry.getRcvSubaccNoOid();
			String fromSubAccOid = plEntry.getSdrSubaccNoOid();
			String valorDate = plEntry.getValorDate();
			BigDecimal amount = plEntry.getAmount();

			// ToMember Kodunu alalim
			tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			tempSp.put("OID", toMemberOid);
			tempSp = ServiceExecuter.execute(tempSp);
			String toMbrCode = tempSp.get("MBR_ID").toString();

			// FromMember Kodunu alalim
			tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			tempSp.put("OID", fromMemberOid);
			tempSp = ServiceExecuter.execute(tempSp);
			String fromMbrId = tempSp.get("MBR_ID").toString();

			// Emir Durumu RG Olmalıdır
			if (!plEntry.getOpStat().equals(ILK_RED))
				throw new KSPException(MF21_errorCode, "Emir Durumu RG Olmalıdır");

			// Talimat İptal İşlemleri
			tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.MKK_INST_FIND_INSTRUCTION_BY_MSGOID);
			tempSp.put("MKK_INST_MSG_OID", plEntry.getMsgIdOid());
			tempSp.put("MKK_INST_SEQ_NO", Long.toString(plEntry.getMsgSeqNo()));
			tempSp = ServiceExecuter.execute(tempSp);

			int i = tempSp.getSize("INST_TABLE");
			for (int j = 0; j < i; j++) {
				tempSp.setServiceName(MksServiceEnum.MKK_INST_CANCEL_INSTRUCTION);
				tempSp.put("MKK_INST_CANCEL_OID", tempSp.get("INST_TABLE", j, "INST_OID").toString());
				tempSp.put("MKK_INST_CANCEL_TYPE", KSPConstants.KALAN_IPTAL);
				tempSp.put("MKK_INST_MSG_ID_OID", msgIdOid);

				ServiceExecuter.execute(tempSp);
			}

			tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.MKK_INST_FIND_INST_CODE);
			tempSp.put("MKK_INST_CODE", KSPConstants.REHIN_TEMINAT_BLOKAJ_IPTAL_TALIMATI);
			tempSp = ServiceExecuter.execute(tempSp);

			String iptalTalimatId = HibernateUtil.sequenceGenerator("SEQ_INSTRUCTION_ID");
			String instSeqNo = Integer.toString(1);
			String instCode = tempSp.getAsString("MKK_INST_CODE_OID");
			BigDecimal csdType = new BigDecimal("0");

			tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_CODE);
			tempSp.put("subAccCode", KSPConstants.TRANSFER_EDILECEK_KIYMETLER);
			tempSp = ServiceExecuter.execute(tempSp);
			String fromSubOid = tempSp.get("subAccOid").toString();

			tempSp = new SP();
			tempSp.put("MKK_INST_ID", iptalTalimatId);
			tempSp.put("MKK_INST_SEQ_NO", instSeqNo);
			tempSp.put("MKK_INST_CODE_OID", instCode);
			tempSp.put("MKK_INST_DATE", (new MKKDateTime(true)).toString());
			tempSp.put("MKK_INST_ADD_DEF_CODE_OID", plEntry.getSecAdditionalDefOid());
			tempSp.put("MKK_INST_STATUS", KSPConstants.ANLIK);
			tempSp.put("MKK_INST_TIME", new MKKDateTime(false).toTimeString());
			tempSp.put("MKK_INST_AMOUNT", amount);
			tempSp.put("MKK_INST_REMAINDER", amount);
			tempSp.put("MKK_INST_START_DATE", new MKKDateTime(plEntry.getValorDate()).toString());
			tempSp.put("MKK_INST_START_TIME", KSPConstants.DEFAULT_INST_START_TIME);
			tempSp.put("MKK_INST_END_DATE", new MKKDateTime(plEntry.getValorDate()).toString());
			tempSp.put("MKK_INST_END_TIME", KSPConstants.DEFAULT_INST_END_TIME);
			tempSp.put("MKK_INST_PIECED", "N");
			tempSp.put("MKK_INST_PRIORITY", new BigDecimal("50"));
			tempSp.put("MKK_INST_FROM_MEMBER_OID", plEntry.getMemberBySdrMbrIdOid());
			tempSp.put("MKK_INST_TO_MEMBER_OID", plEntry.getMemberBySdrMbrIdOid());
			tempSp.put("MKK_INST_FROM_ACC_OID", plEntry.getAccountBySdrAccIdOid());
			tempSp.put("MKK_INST_TO_ACC_OID", plEntry.getAccountBySdrAccIdOid());
			tempSp.put("MKK_INST_ISINMIC_OID", isinMicOid);
			tempSp.put("MKK_INST_FROM_SUB_OID", fromSubOid);
			tempSp.put("MKK_INST_TO_SUB_OID", plEntry.getSdrSubaccNoOid());
			tempSp.put("MKK_INST_CSD_PRIORITY", csdType.toString());
			tempSp.put("MKK_INST_MSG_SEQ_NO", new BigDecimal(plEntry.getMsgSeqNo()));
			tempSp.put("MKK_INST_MSG_ID_OID", msgIdOid);

			tempSp.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);

			tempSp = ServiceExecuter.execute(tempSp);

			plEntry.setOpStat(RED_ONAY);
			plEntry.setPlComment(refusedExp);

			session.update(plEntry);
			session.flush();

			tempSp = new SP();
			tempSp.put("ERROR_CODE", ErrorConstants._0000_errorCode);
			tempSp.put("SENDER_REFERENCE", inSp.getAsString("SENDER_REFERENCE"));
			tempSp.put("ORDER_INDEX", inSp.getAsString("ORDER_INDEX"));
			tempSp.put("MESSAGE_OID", inSp.getAsString("MKK_RT_MSG_ID_OID"));
			tempSp.put("MESSAGE_ID", inSp.getAsString("MKK_RT_MKK_MSJ_NO"));
			tempSp.put("MSG_FUNCTION_OID", inSp.getAsString("MKK_RT_MSG_FUNCTION_OID"));
			tempSp.put("SENDER_MEMBER", senderMember);
			tempSp.put("MESAJ_NO", relatedMsgId);
			tempSp.put("EMIR_SIRA_NO", refusedOrderNo);
			tempSp.put("CANCEL_EXP", refusedExp);
			tempSp.put("TYPE", inSp.getAsString("MKK_RT_TYPE"));
			tempSp.put("PURPOSE", inSp.getAsString("MKK_RT_PURPOSE"));
			tempSp.put("GONDEREN_UYE_KODU", CollateralUtil.getMbrCodeFromOid(fromMemberOid));
			tempSp.put("SAKLAMACI_UYE_KODU", CollateralUtil.getMbrCodeFromOid(toMemberOid));
			tempSp.put("VALOR_TARIHI", valorDate);
			tempSp.put("SAKLAMA_HESAP", CollateralUtil.getAccFromMbrAccOid(toMbrCode, toAccountOid));
			tempSp.put("SAKLAMA_ALT_HESAP", CollateralUtil.getSubAccCodeFromOid(toSubAccOid));
			tempSp.put("ALAN_HESAP", CollateralUtil.getAccFromMbrAccOid(toMbrCode, plRecAccOid));
			tempSp.put("REFERANS", plRef);
			tempSp.put("NEDEN", plReason);
			tempSp.put("MIC", CollateralUtil.getMicFromIsinMicOid(isinMicOid));
			tempSp.put("ISIN", CollateralUtil.getIsinFromIsinMicOid(isinMicOid));
			tempSp.put("EK_TANIM", CollateralUtil.getAddDefCodeFromOid(addDefOid));
			tempSp.put("GONDEREN_HESAP", CollateralUtil.getAccFromMbrAccOid(fromMbrId, fromAccountOid));
			tempSp.put("GONDEREN_ALT_HESAP", CollateralUtil.getSubAccCodeFromOid(fromSubAccOid));
			tempSp.put("ADET", amount);
			tempSp.put("ACIKLAMA", explanation);

			CollateralUtil.makeCollateralNotificationInTx(tempSp);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(iterator);

		}
		return new SP();
	}// end of method processOrderFirstRefuse

	/**
	 * MKK_RT_NEW_PL_FINAL_CORRECTION
	 * 
	 * Gelen Kayıtı Düzeltmeye Göndermek İçin Yazılmış Bir Servistir.
	 * 
	 * @param inSp
	 * @return SP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MKK_RT_NEW_PL_FINAL_CORRECTION)
	public SP processOrder_NEW_PL_FINAL_CORRECTION(SP inSp) throws KSPException {
		Session session = null;
		Iterator iterator = null;
		SP tempSp = new SP();
		try {
			session = HibernateUtil.getSession();

			String relatedMsgId = inSp.getAsString("MKK_RT_MKK_MSJ_NO");
			String correctedOrderNo = inSp.getAsString("MKK_RT_EMIR_SIRA_NO");
			String sender = inSp.getAsString("MKK_RT_SENDER");
			String senderMember = inSp.getAsString("MKK_RT_SENDER_MEMBER");
			String expl = inSp.getAsString("MKK_RT_EXP");
			String refMessageOid = "";

			tempSp.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_MESSAGE);
			tempSp.put("MESSAGE_ID", relatedMsgId);
			tempSp = ServiceExecuter.execute(tempSp);
			if (!tempSp.isEmpty())
				refMessageOid = tempSp.get("MESSAGE_OID").toString();
			else
				throw new KSPException(MF31_errorCode, "Sistem Hatası. Düzeltilecek Referans Numarası Sistemde Bulunamadı!.");

			PlEntry plEntry = CollateralUtil.findOrderStatus(refMessageOid, correctedOrderNo);

			// Saklamacı Uye Kodunu alalim
			tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			tempSp.put("OID", plEntry.getMemberByRcvMbrIdOid());
			tempSp = ServiceExecuter.execute(tempSp);
			String rcvMbrId = tempSp.get("MBR_ID").toString();

			// Gönderen Kullanıcının Saklamacı Üyede İşlem Yapma Yetkisi
			// Olmalıdır;
			tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
			tempSp.put("USER_CODE", sender);
			tempSp.put("MBR_ID", rcvMbrId);
			tempSp.put("MSG_TYPE", KSPConstants.REHIN_TEMINAT);
			tempSp.put("MSG_PURPOSE", CollateralConstants.RT16_PURPOSE_CORRECTION);
			tempSp = ServiceExecuter.execute(tempSp);
			if (tempSp.isEmpty())
				throw new KSPException(MY04_errorCode,
						"Gönderen Kullanıcının Bu İşlemi Yapmaya Yetkisi Yoktur!.");

			// PlEntry i lock layalim
			try {

				session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(plEntry);
				session.refresh(plEntry);

			}
			catch (HibernateException e) {
				throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu başka bir kullanıcı tarafından değiştirildi.");
			}

			String fromMemberOid = plEntry.getMemberBySdrMbrIdOid();
			String toMemberOid = plEntry.getMemberByRcvMbrIdOid();
			String fromAccountOid = plEntry.getAccountBySdrAccIdOid();
			String toAccountOid = plEntry.getAccountByRcvAccIdOid();
			String plRecAccOid = plEntry.getAccountByPlRcvAccIdOid();
			String isinMicOid = plEntry.getIsinsMicOid();
			String plRef = plEntry.getPlContractno();
			String plReason = plEntry.getPlReason();
			String explanation = plEntry.getPlComment();
			String addDefOid = plEntry.getSecAdditionalDefOid();
			String toSubAccOid = plEntry.getRcvSubaccNoOid();
			String fromSubAccOid = plEntry.getSdrSubaccNoOid();
			String valorDate = plEntry.getValorDate();
			BigDecimal amount = plEntry.getAmount();

			// ToMember Kodunu alalim
			tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			tempSp.put("OID", toMemberOid);
			tempSp = ServiceExecuter.execute(tempSp);
			String toMbrCode = tempSp.get("MBR_ID").toString();

			// FromMember Kodunu alalim
			tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			tempSp.put("OID", fromMemberOid);
			tempSp = ServiceExecuter.execute(tempSp);
			String fromMbrId = tempSp.get("MBR_ID").toString();

			// Emir Sıra Numarasının Durumu İlk Kabul veya İlk Red Olmalıdır.
			if (!(plEntry.getOpStat().equals(ILK_KABUL) || plEntry.getOpStat().equals(ILK_RED)))
				throw new KSPException(M029_errorCode, "Gönderilen Emirin Durumu İlk Kabul veya İlk Red Olmalıdr");

			plEntry.setOpStat(KABUL_DUZELTME);
			plEntry.setPlComment(expl);

			session.update(plEntry);
			session.flush();

			tempSp = new SP();
			tempSp.put("ERROR_CODE", ErrorConstants._0000_errorCode);
			tempSp.put("SENDER_REFERENCE", inSp.getAsString("SENDER_REFERENCE"));
			tempSp.put("ORDER_INDEX", inSp.getAsString("ORDER_INDEX"));
			tempSp.put("MESSAGE_OID", inSp.getAsString("MKK_RT_MSG_ID_OID"));
			tempSp.put("MESSAGE_ID", inSp.getAsString("MKK_RT_MKK_MSJ_NO"));
			tempSp.put("MSG_FUNCTION_OID", inSp.getAsString("MKK_RT_MSG_FUNCTION_OID"));
			tempSp.put("SENDER_MEMBER", senderMember);
			tempSp.put("MESAJ_NO", relatedMsgId);
			tempSp.put("EMIR_SIRA_NO", correctedOrderNo);
			tempSp.put("CORRECT_EXP", expl);
			tempSp.put("TYPE", inSp.getAsString("MKK_RT_TYPE"));
			tempSp.put("PURPOSE", inSp.getAsString("MKK_RT_PURPOSE"));
			tempSp.put("GONDEREN_UYE_KODU", CollateralUtil.getMbrCodeFromOid(fromMemberOid));
			tempSp.put("SAKLAMACI_UYE_KODU", CollateralUtil.getMbrCodeFromOid(toMemberOid));
			tempSp.put("VALOR_TARIHI", valorDate);
			tempSp.put("SAKLAMA_HESAP", CollateralUtil.getAccFromMbrAccOid(toMbrCode, toAccountOid));
			tempSp.put("SAKLAMA_ALT_HESAP", CollateralUtil.getSubAccCodeFromOid(toSubAccOid));
			tempSp.put("ALAN_HESAP", CollateralUtil.getAccFromMbrAccOid(toMbrCode, plRecAccOid));
			tempSp.put("REFERANS", plRef);
			tempSp.put("NEDEN", plReason);
			tempSp.put("MIC", CollateralUtil.getMicFromIsinMicOid(isinMicOid));
			tempSp.put("ISIN", CollateralUtil.getIsinFromIsinMicOid(isinMicOid));
			tempSp.put("EK_TANIM", CollateralUtil.getAddDefCodeFromOid(addDefOid));
			tempSp.put("GONDEREN_HESAP", CollateralUtil.getAccFromMbrAccOid(fromMbrId, fromAccountOid));
			tempSp.put("GONDEREN_ALT_HESAP", CollateralUtil.getSubAccCodeFromOid(fromSubAccOid));
			tempSp.put("ADET", amount);
			tempSp.put("ACIKLAMA", explanation);

			CollateralUtil.makeCollateralNotificationInTx(tempSp);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(iterator);

		}
		return new SP();
	}// end of method
}// end of class