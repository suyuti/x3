package tr.com.mkk.ksp.account;

import java.math.BigDecimal;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

import org.hibernate.Session;

import tr.com.mkk.dao.cache.model.ReportInfo;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.internal.AccountConstants;
import tr.com.mkk.ksp.account.internal.AccountUtil;
import tr.com.mkk.ksp.account.internal.AddressUtil;
import tr.com.mkk.ksp.account.orm.Account;
import tr.com.mkk.ksp.account.orm.AccountIdentity;
import tr.com.mkk.ksp.account.orm.AccountLogOperation;
import tr.com.mkk.ksp.account.orm.AccountUpdate;
import tr.com.mkk.ksp.account.orm.AccsInMbr;
import tr.com.mkk.ksp.account.orm.DorAccBalance;
import tr.com.mkk.ksp.account.orm.DormantAccount;
import tr.com.mkk.ksp.account.orm.Investor;
import tr.com.mkk.ksp.common.EntityUtil;
import tr.com.mkk.ksp.common.MessageDetailUtil;
import tr.com.mkk.ksp.common.SettlementCalendarUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.csv.CsvReader;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.ftp.FileUtil;
import tr.com.mkk.ksp.common.ftp.FtpParams;
import tr.com.mkk.ksp.common.ftp.FtpUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.jasper.JasperSPConverter;
import tr.com.mkk.ksp.common.jasper.JasperSPConverterFactory;
import tr.com.mkk.ksp.common.orm.SubAccount;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.conf.ConfigurationFacade;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.ReportDefinitionModel;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * TH104
 * 
 * @author mdemir (@ex-author okayan)
 */
@Component(name = MksComponent.Account)
public class TH104 implements KSPConstants, ErrorConstants {

	/**
	 * ACCOUNT_DORMANT_ACCOUNTS_ENTRY
	 * 
	 * @param spBag girdi parametrelerini tutan HashMap nesnesi
	 * @return çıktı parametrelerini tutan HashMap nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_DORMANT_ACCOUNTS_ENTRY)
	public SP accountDormantEntry(SP spin) throws KSPException {
		Session session = null;
		SP sp = new SP();
		String seqNo = "";
		String msgOID = "";
		String sendRef = "";
		String sendMember = "";
		String eHacizRequestOid = "";
		SP mbrNotifSPAcc = null;
		SP mbrNotifSPPlBlk = null;
		SP spOpTypeHNotif = new SP();
		boolean fromCsv = false;
		try {
			msgOID = spin.getAsString("MESSAGE_OID"); // mesaj referansı -
			// dormant_accounts ->
			// msg_id_oid
			sendRef = spin.getAsString("SENDER_REFERENCE");
			sendMember = spin.getAsString("SENDER_MEMBER");
			String regNo = spin.getAsString("REG_NO");
			String sender = spin.getAsString("GONDEREN"); // bidiren kurum
			String fileNo = spin.getAsString("FILE_NO"); // dosya numarası
			String opType = spin.getAsString("OP_TYPE"); // hukuki işlem türü
			if (spin.existsKey("EHACIZ_ISTEK_OID"))
				eHacizRequestOid = spin.getAsString("EHACIZ_ISTEK_OID");
			BigDecimal amount = spin.get("AMOUNT").toBigDecimal(); // borç
			// tutarı
			boolean emailNotif = spin.get("EMAIL_NOTIF").toBoolean(); // email
			// ile
			// bildirim
			// yap
			if (spin.existsKey("FROM_CSV"))
				fromCsv = spin.get("FROM_CSV").toBoolean(); // email ile
			// bildirim yap
			// işlem tarihi ve işlem saati default olarak atılır.

			SP spService = new SP();
			spService.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
			spService.put("USER_CODE", spin.getAsString("SENDER"));
			SP spOut = ServiceExecuter.execute(spService);
			String mbrUserOid = spOut.getAsString("USER_OID"); // accounts_updates
			// ->
			// mbr_usercode_oid
			String updatedMbrOid = spOut.getAsString("MBR_ID_OID"); // accounts_updates
			// ->
			// updating_mbr_id_oid

			HashMap<String, SP> mbrMapAcc = new HashMap<String, SP>(); // üye
			// bazında
			// bildirim
			// için
			// kullanılır
			HashMap<String, SP> mbrMapPlBlk = new HashMap<String, SP>(); // Rehin
			// gönderen
			// üye
			// +
			// Rehin
			// alan
			// üye
			// +
			// Rehin
			// gönderen
			// hesap
			// bazında
			// bildirim
			// için
			// kullanılır
			session = HibernateUtil.getSession();
			Investor inv = AccountUtil.getInvestorByRegNo(regNo);
			int accNotifIndexAcc = 0;
			int accNotifIndexPlBlk = 0;
			int accNotifIndexPlAcc = 0;

			for (int index = 0; index < spin.getSize("TABLE"); index++) {
				String mbrId = spin.getAsString("TABLE", index, "MBR_ID"); // üye
				String mbrAccNo = spin.getAsString("TABLE", index, "MBR_ACC_NO"); // hesap
				// no
				String accBannedStat = spin.getAsString("TABLE", index, "ACC_BAN_STAT"); // yasaklılık
				// durumu
				String jointAcc = spin.getAsString("TABLE", index, "JOINT_ACC"); // hesap
				// türü
				String partnerPct = spin.getAsString("TABLE", index, "PARTNER_PCT"); // ortaklık
				boolean hChk = spin.get("TABLE", index, "H_CHK").toBoolean(); // hesap
				// checki
				boolean rChk = spin.get("TABLE", index, "R_CHK").toBoolean(); // rehin
				// checki

				AccsInMbr aim = AccountUtil.getAccsInMbr(mbrId, mbrAccNo);

				// Hesap hareketsizleştirme tablosuna (dormant_accounts) yeni
				// kayıt atılır.
				DormantAccount dorAcc = new DormantAccount();
				dorAcc.setMsgIdOid(msgOID);
				dorAcc.setInvestor(inv);
				dorAcc.setAccount(aim.getAccount());
				dorAcc.setSender(sender);
				dorAcc.setFileNo(fileNo);
				dorAcc.setAmount(amount);
				dorAcc.setOpType(opType);
				dorAcc.setOpDate(new MKKDateTime().getDateTime());
				dorAcc.setOpTime(new MKKDateTime(false).toTimeString());
				dorAcc.setAccBannedStat(accBannedStat);
				dorAcc.setControlFlag(Integer.valueOf(AccountConstants.DEFAULT_DOR_ACC_FLAG));
				session.save(dorAcc);
				session.flush();

				/*
				 * Hesap bakiye bildirimi üye bazında yapılır. Formatı aşağıdaki gibidir. ------------------------------------------------------------- -------- Üye Kodu Üye Ünvanı Üye Adres Bilgileri
				 * (Adres, Ülke, İl, İlçe, Posta Kodu) Üye Cevap Tarihi Sicil No Ad Soyad Ünvan Bildiren Kurum Dosya No Borç Tutarı Hukuki İşlem Türü HESAPLAR (Hesap No, Hesap Türü, Ortaklık Yüzdesi,
				 * Alt Hesap, Mic, Isin, Ek tanım, Hesap Bakiyesi) REHİN HESAPLAR (Rehin Gönderen Üye, Rehin Gönderen Hesap, Rehin Gönderen Alt Hesap, Rehin Alan Üye, Rehin Alan Hesap, Rehin Alan Alt
				 * Hesap Rehin Gönderen Hesap Hesap Türü,Rehin Gönderen Hesap Ortaklık Oranı, Mic, Isin, Ek Tanım, Rehin Bakiyesi)
				 */
				if (null != mbrMapAcc.get(mbrId)) {
					mbrNotifSPAcc = mbrMapAcc.get(mbrId);
					accNotifIndexAcc = mbrNotifSPAcc.getSize("ACCOUNTS");
					accNotifIndexPlAcc = mbrNotifSPAcc.getSize("PL_ACCOUNTS");
				}
				else {
					mbrNotifSPAcc = new SP();
					mbrNotifSPAcc.put("MBR_ID", mbrId); // Üye
					mbrNotifSPAcc.put("MBR_TITLE", aim.getMemberByMbrIdOid().getTitle()); // Üye
					// Ünvanı

					SP spAddr = AddressUtil.getMbrAddrDetail(aim.getMemberByMbrIdOid().getObjid()); // Üye
					// adres
					// bilgileri
					if (spAddr.existsKey("ADDRESS"))
						mbrNotifSPAcc.put("ADDRESS", spAddr.getAsString("ADDRESS"));
					if (spAddr.existsKey("COUNTY"))
						mbrNotifSPAcc.put("COUNTY", spAddr.getAsString("COUNTY"));
					if (spAddr.existsKey("CITY"))
						mbrNotifSPAcc.put("CITY", spAddr.getAsString("CITY"));
					if (spAddr.existsKey("COUNTRY"))
						mbrNotifSPAcc.put("COUNTRY", spAddr.getAsString("COUNTRY"));
					if (spAddr.existsKey("POSTAL_CODE"))
						mbrNotifSPAcc.put("POSTAL_CODE", spAddr.getAsString("POSTAL_CODE"));

					mbrNotifSPAcc.put("GONDEREN", sender); // Bildiren kurum
					mbrNotifSPAcc.put("FILE_NO", fileNo); // Dosya numarası

					String opTypeStr = "";
					if ("A".equals(opType)) {
						opTypeStr = "HACİZ";
					}
					else if ("C".equals(opType)) {
						opTypeStr = "İHTİYATİ HACİZ";
					}
					else if ("P".equals(opType)) {
						opTypeStr = "İHTİYATİ TEDBİR(Kıymete Tedbir)";
					}
					else if ("H".equals(opType)) {
						opTypeStr = "İHTİYATİ TEDBİR(Hesaba Tedbir)";
					}
					mbrNotifSPAcc.put("OP_TYPE", opTypeStr); // Hukuki işlem
					// türü (hesap
					// bakiye
					// bildirimi
					// için)

					// Borç tutarı
					if (null != amount && new BigDecimal(0).compareTo(amount) < 0)
						mbrNotifSPAcc.put("AMOUNT", amount);

					String firstName = null != inv.getFirstName() ? inv.getFirstName() : "";
					String lastName = null != inv.getLastName() ? inv.getLastName() : "";
					String title = null != inv.getTitle() ? inv.getTitle() : "";
					String tckn = inv.getMernis() != null ? inv.getMernis().toString() : "";
					String vkn = inv.getTaxNo();

					mbrNotifSPAcc.put("REGISTRY_NO", regNo); // Sicil
					mbrNotifSPAcc.put("FIRST_NAME", firstName); // Ad
					mbrNotifSPAcc.put("LAST_NAME", lastName); // Soyad
					mbrNotifSPAcc.put("TITLE", title); // Ünvan
					mbrNotifSPAcc.put("TCKN", tckn);
					mbrNotifSPAcc.put("VKN", vkn);

					// Üye cevap tarihi (1 sonraki gün için takas tarihi)
					String responseDate = SettlementCalendarUtil.getSettlementDateFirstAfter(MKKDateTimeUtil.addDays(1).toString(), KSPConstants.MICS_XIST, KSPConstants.NAKIT_PIYASASI);
					mbrNotifSPAcc.put("RESPONSE_DATE", responseDate);
					accNotifIndexAcc = 0;
					accNotifIndexPlAcc = 0;
				}

				boolean hasAccPlBal = false;
				boolean hasAccBalExceptRHNA = false;

				// Hesap hareketsizleştirme checki seçilmişse
				if (hChk) {
					Account account = aim.getAccount();
					// Hesap yasaklılık durumu "I" (iflas) olmayan hesaplar için
					// hesap hareketsizleştirme işlemi yapılır.
					if (IFLAS.equals(account.getAccBannedStat()))
						throw new KSPException(TM564_errorCode, "Yasaklılık durumu “İflas” olan hesaplar hareketsizleştirilemez");

					// Hesap tablosundaki kaydı "M" (Mkk'da geçici işlem
					// yapamaz) olarak güncellenir.
					String oldAccBannedStat = account.getAccBannedStat();
					account.setAccBannedStat(GECICI_ISLEM_YAPAMAZ);
					String newAccBannedStat = account.getAccBannedStat();
					EntityUtil.saveOrUpdateEntity(account);

					// Hesap tablosunda yapılan güncelleme için hesap log
					// tablosuna (accounts_updates) yeni kayıt atılır.
					AccountUpdate accUpdate = new AccountUpdate();
					accUpdate.setAccInMbr(aim);
					accUpdate.setOldAccBannedStat(oldAccBannedStat);
					accUpdate.setNewAccBannedStat(newAccBannedStat);
					accUpdate.setUpdatedMemberByMbrIdOid(AccountUtil.getMemberByOid(updatedMbrOid));
					accUpdate.setMbrUserOid(mbrUserOid);
					accUpdate.setMsgIdOid(msgOID);
					AccountLogOperation logOp = null;
					if (fromCsv)
						logOp = AccountUtil.getAccLogOperation(AccountConstants.ACC_LOG_OP_TH104_CSV);
					else
						logOp = AccountUtil.getAccLogOperation(AccountConstants.ACC_LOG_OP_TH104);
					accUpdate.setOperation(logOp);
					
					EntityUtil.saveOrUpdateEntity(accUpdate);

					// Hesabın Balances tablosundaki RHNA alt hesapları hariç
					// bakiyeleri çekilir ve hesap hareketsizleştirme bakiye
					// (dor_acc_balance) tablosuna atılır.
					// Eğer RHNA alt hesapları hariç bakiyesi yoksa tabloya
					// kayıt atılmaz.
					SP spBalances = AccountUtil.call_INSTRUCTION_GET_ACCOUNT_BALANCES_BY_ACC_OID(account.getObjid());

					for (int i = 0; i < spBalances.getSize("BALANCE"); i++) {
						String subAccIdOid = spBalances.getAsString("BALANCE", i, "SUBACCOUNT_OID");
						BigDecimal balance = spBalances.get("BALANCE", i, "BALANCE").toBigDecimal();
						String isinMicOid = spBalances.getAsString("BALANCE", i, "ISIN_MIC_OID");
						String addDefCodeOid = spBalances.getAsString("BALANCE", i, "ADD_DEF_CODE_OID");

						SubAccount subAcc = CacheHelper.getCacheByOid(subAccIdOid, SubAccount.class);
						String subAccCode = subAcc.getSubAccCode();

						SP spIsinMic = AccountUtil.call_SECURITIES_GET_DEFINED_ISIN_MIC(isinMicOid);
						SP spAddDef = AccountUtil.call_SECURITIES_GET_DEFINED_ADD_DEF(addDefCodeOid);

						if (!KSPConstants.REHIN_ALINAN_KIYMETLER.equals(subAccCode)) {
							if (new BigDecimal(0).compareTo(balance) < 0) {
								DorAccBalance dorAccBal = new DorAccBalance();
								dorAccBal.setDormantAccount(dorAcc);
								dorAccBal.setSubAccCodeOid(subAccIdOid);
								dorAccBal.setIsinMicOid(isinMicOid);
								dorAccBal.setAddDefCodeOid(addDefCodeOid);
								dorAccBal.setBalance(balance);
								EntityUtil.saveOrUpdateEntity(dorAccBal);

								mbrNotifSPAcc.put("ACCOUNTS", accNotifIndexAcc, "MBR_ACC_NO", mbrAccNo);
								mbrNotifSPAcc.put("ACCOUNTS", accNotifIndexAcc, "JOINT_ACC", MUSTEREK_HESAP.equals(jointAcc) ? "Müşterek" : "Tekil");
								mbrNotifSPAcc.put("ACCOUNTS", accNotifIndexAcc, "PARTNER_PCT", partnerPct);
								mbrNotifSPAcc.put("ACCOUNTS", accNotifIndexAcc, "ADD_DEF_CODE", spAddDef.get("ADD_DEF_CODE"));
								mbrNotifSPAcc.put("ACCOUNTS", accNotifIndexAcc, "SUB_ACCOUNT", subAccCode);
								mbrNotifSPAcc.put("ACCOUNTS", accNotifIndexAcc, "ISIN", spIsinMic.get("ISIN"));
								mbrNotifSPAcc.put("ACCOUNTS", accNotifIndexAcc, "MIC", spIsinMic.get("MIC"));
								mbrNotifSPAcc.put("ACCOUNTS", accNotifIndexAcc, "BALANCE", balance);
								accNotifIndexAcc++;
								hasAccBalExceptRHNA = true;
							}
						}
					}

					// Eğer RHNA hariç hesap bakiyesi yoksa hesap bildiriminde
					// hesap bakiyesi detayları boş gönderilir.
					if (!hasAccBalExceptRHNA) {
						mbrNotifSPAcc.put("ACCOUNTS", accNotifIndexAcc, "MBR_ACC_NO", mbrAccNo);
						mbrNotifSPAcc.put("ACCOUNTS", accNotifIndexAcc, "JOINT_ACC", MUSTEREK_HESAP.equals(jointAcc) ? "Müşterek" : "Tekil");
						mbrNotifSPAcc.put("ACCOUNTS", accNotifIndexAcc, "PARTNER_PCT", partnerPct);
						mbrNotifSPAcc.put("ACCOUNTS", accNotifIndexAcc, "ADD_DEF_CODE", "");
						mbrNotifSPAcc.put("ACCOUNTS", accNotifIndexAcc, "SUB_ACCOUNT", "");
						mbrNotifSPAcc.put("ACCOUNTS", accNotifIndexAcc, "ISIN", "");
						mbrNotifSPAcc.put("ACCOUNTS", accNotifIndexAcc, "MIC", "");
						mbrNotifSPAcc.put("ACCOUNTS", accNotifIndexAcc, "BALANCE", "");
					}

					// hesap hareketsizleştirme flagi update edilir.
					dorAcc.setControlFlag(Integer.valueOf(dorAcc.getControlFlag().intValue() + AccountConstants.ACC_DOR_ACC_FLAG));
					EntityUtil.saveOrUpdateEntity(dorAcc);
				
					if (AccountConstants.HESABA_TEDBIR.equals(opType)) {
						spOpTypeHNotif = TH104_C.prepareNotificationSP(inv.getFirstName() + " " + inv.getLastName(),
						                                               inv.getMernis()    + "/" + inv.getTaxNo(),
						                                               sender,
						                                               fileNo,
						                                               mbrAccNo,
						                                               regNo,
						                                               mbrId,
						                                               AccountConstants.SUBJECT_PARAM_DORMANT_ACCOUNT_OPTYPE_H_NOTIF);

						AccountUtil.makeNotification(_0000_errorCode, seqNo, msgOID, AccountConstants.PURPOSE_NOTIF_DOR_ACC_OP_TYPE_H, sendRef, sendMember, spOpTypeHNotif, false);
					}
				}
				// Rehin Bloke checki seçilmişse rehin bloke işlemleri için
				// servis çağrılır.
				if (rChk) {
					SP spPlBalTemp = new SP();
					SP spPlBal = null;
					spPlBalTemp.setServiceName(MksServiceEnum.MKK_RT_INSERT_DOR_ACC_PL_BALANCE);
					spPlBalTemp.put("ACC_OID", aim.getAccount().getObjid());
					spPlBalTemp.put("DOR_ACC_OID", dorAcc.getObjid());
					spPlBal = ServiceExecuter.execute(spPlBalTemp);

					String plSdrMbrId = "";
					String plRcvMbrId = "";
					String plSdrMbrAccNo = "";
					String plRcvMbrAccNo = "";
					String plSdrSubAccCode = "";
					String plRcvSubAccCode = "";
					String plIsin = "";
					String plMic = "";
					String plAddDefCode = "";
					String plBalance = "";
					String plRcvMbrTitle = "";
					String plSdrJointAccStr = "";

					SP spTemp = new SP();
					SP spTempOut = null;
					String plBlkNotifKey = null;

					for (int i = 0; i < spPlBal.getSize("TABLE"); i++) {
						spTemp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
						spTemp.put("OID", spPlBal.getAsString("TABLE", i, "PL_SENDER_MBR_ID_OID"));
						spTempOut = ServiceExecuter.execute(spTemp);
						plSdrMbrId = spTempOut.getAsString("MBR_ID");
						spTempOut.clear();

						spTemp.put("OID", spPlBal.getAsString("TABLE", i, "PL_RCV_MBR_ID_OID"));
						spTempOut = ServiceExecuter.execute(spTemp);
						plRcvMbrId = spTempOut.getAsString("MBR_ID");
						spTemp.clear();
						spTempOut.clear();

						spTemp.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
						spTemp.put("OID", spPlBal.getAsString("TABLE", i, "PL_SENDER_ACC_ID_OID"));
						spTempOut = ServiceExecuter.execute(spTemp);
						plSdrMbrAccNo = spTempOut.getAsString("ACC_NO");
						spTempOut.clear();

						spTemp.put("OID", spPlBal.getAsString("TABLE", i, "PL_RCV_ACC_ID_OID"));
						spTempOut = ServiceExecuter.execute(spTemp);
						plRcvMbrAccNo = spTempOut.getAsString("ACC_NO");
						spTemp.clear();
						spTempOut.clear();

						SubAccount subAcc = CacheHelper.getCacheByOid(spPlBal.getAsString("TABLE", i, "PL_SENDER_SUB_ACC_OID"), SubAccount.class);
						plSdrSubAccCode = subAcc.getSubAccCode();

						subAcc = CacheHelper.getCacheByOid(spPlBal.getAsString("TABLE", i, "PL_RCV_SUB_ACC_OID"), SubAccount.class);
						plRcvSubAccCode = subAcc.getSubAccCode();

						SP spIsinMic = AccountUtil.call_SECURITIES_GET_DEFINED_ISIN_MIC(spPlBal.getAsString("TABLE", i, "PL_ISIN_MIC_OID"));
						plIsin = spIsinMic.getAsString("ISIN");
						plMic = spIsinMic.getAsString("MIC");

						SP spAddDef = AccountUtil.call_SECURITIES_GET_DEFINED_ADD_DEF(spPlBal.getAsString("TABLE", i, "PL_ADD_DEF_OID"));
						plAddDefCode = spAddDef.getAsString("ADD_DEF_CODE");

						plBalance = spPlBal.getAsString("TABLE", i, "PL_BALANCE");

						plSdrJointAccStr = TEKIL_HESAP.equals(jointAcc) ? "Tekil" : "Müşterek";

						mbrNotifSPAcc.put("PL_ACCOUNTS", accNotifIndexPlAcc, "PL_SENDER_MBR_ID", plSdrMbrId); // Rehin gönderen üye
						mbrNotifSPAcc.put("PL_ACCOUNTS", accNotifIndexPlAcc, "PL_RCV_MBR_ID", plRcvMbrId); // Rehin alan üye
						mbrNotifSPAcc.put("PL_ACCOUNTS", accNotifIndexPlAcc, "PL_SENDER_MBR_ACC_NO", plSdrMbrAccNo); // Rehin gönderen hesap
						mbrNotifSPAcc.put("PL_ACCOUNTS", accNotifIndexPlAcc, "PL_RCV_MBR_ACC_NO", plRcvMbrAccNo); // Rehin alan hesap
						mbrNotifSPAcc.put("PL_ACCOUNTS", accNotifIndexPlAcc, "PL_SENDER_SUB_ACC_CODE", plSdrSubAccCode); // Rehin gönderen alt hesap
						mbrNotifSPAcc.put("PL_ACCOUNTS", accNotifIndexPlAcc, "PL_RCV_SUB_ACC_CODE", plRcvSubAccCode); // Rehin alan alt hesap
						mbrNotifSPAcc.put("PL_ACCOUNTS", accNotifIndexPlAcc, "PL_SDR_ACC_JOINT_TYPE", plSdrJointAccStr); // Rehin gönderen hesap hesap türü
						mbrNotifSPAcc.put("PL_ACCOUNTS", accNotifIndexPlAcc, "PL_SDR_ACC_PRTNR_PCT", partnerPct); // Rehin gönderen hesap ortaklık oranı
						mbrNotifSPAcc.put("PL_ACCOUNTS", accNotifIndexPlAcc, "PL_ISIN", plIsin);
						mbrNotifSPAcc.put("PL_ACCOUNTS", accNotifIndexPlAcc, "PL_MIC", plMic);
						mbrNotifSPAcc.put("PL_ACCOUNTS", accNotifIndexPlAcc, "PL_ADD_DEF_CODE", plAddDefCode);
						mbrNotifSPAcc.put("PL_ACCOUNTS", accNotifIndexPlAcc, "PL_BALANCE", plBalance);
						accNotifIndexPlAcc++;
						hasAccPlBal = true;

						/*
						 * Rehin bakiye bildirimi "Rehin Gönderen Üye, Rehin Alan Üye, Rehin Gönderen Hesap" bazında yapılır. Formatı aşağıdaki gibidir.
						 * ----------------------------------------------------- ---------------- Rehin Saklayan (Alan) Üye Kodu Rehin Saklayan (Alan) Üye Ünvanı Rehin Saklayan (Alan) Üye Adres
						 * Bilgileri (Adres, Ülke, İl, İlçe, Posta Kodu) Üye Cevap Tarihi Sicil No Ad Soyad Ünvan Bildiren Kurum Dosya No Borç Tutarı Hukuki İşlem Türü REHİN HESAPLAR (Rehin Gönderen
						 * Üye, Rehin Gönderen Hesap, Rehin Gönderen Alt Hesap, Rehin Alan Üye, Rehin Alan Hesap, Rehin Alan Alt Hesap Mic, Isin, Ek Tanım, Rehin Bakiyesi)
						 */

						plBlkNotifKey = plSdrMbrId + plRcvMbrId + plSdrMbrAccNo;

						if (null != mbrMapPlBlk.get(plBlkNotifKey)) {
							mbrNotifSPPlBlk = mbrMapPlBlk.get(plBlkNotifKey);
							accNotifIndexPlBlk = mbrNotifSPPlBlk.getSize("PL_ACCOUNTS");
						}
						else {

							mbrNotifSPPlBlk = new SP();
							mbrNotifSPPlBlk.put("RCV_MBR_ID", plRcvMbrId); // SaklayanÜye

							spTemp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
							spTemp.put("MEMBER_ID", plRcvMbrId);
							spTempOut = ServiceExecuter.execute(spTemp);
							plRcvMbrTitle = spTempOut.getAsString("MBR_TITLE");

							mbrNotifSPPlBlk.put("PL_RCV_MBR_TITLE", plRcvMbrTitle); // Saklayan üye ünvanı

							SP spAddr = AddressUtil.getMbrAddrDetail(spPlBal.getAsString("TABLE", i, "PL_RCV_MBR_ID_OID")); // Saklayan ye adres bilgileri
							if (spAddr.existsKey("ADDRESS"))
								mbrNotifSPPlBlk.put("PL_RCV_MBR_ADDRESS", spAddr.getAsString("ADDRESS"));
							if (spAddr.existsKey("COUNTY"))
								mbrNotifSPPlBlk.put("PL_RCV_MBR_COUNTY", spAddr.getAsString("COUNTY"));
							if (spAddr.existsKey("CITY"))
								mbrNotifSPPlBlk.put("PL_RCV_MBR_CITY", spAddr.getAsString("CITY"));
							if (spAddr.existsKey("COUNTRY"))
								mbrNotifSPPlBlk.put("PL_RCV_MBR_COUNTRY", spAddr.getAsString("COUNTRY"));
							if (spAddr.existsKey("POSTAL_CODE"))
								mbrNotifSPPlBlk.put("PL_RCV_MBR_POSTAL_CODE", spAddr.getAsString("POSTAL_CODE"));

							mbrNotifSPPlBlk.put("GONDEREN", sender); // Bildiren kurum
							mbrNotifSPPlBlk.put("FILE_NO", fileNo); // Dosya numarası

							String opTypeStr = "";
							if ("A".equals(opType)) {
								opTypeStr = "HACİZ";
							}
							else if ("C".equals(opType)) {
								opTypeStr = "İHTİYATİ HACİZ";
							}
							else if ("P".equals(opType)) {
								opTypeStr = "İHTİYATİ TEDBİR(Kıymete Tedbir)";
							}
							else if ("H".equals(opType)) {
								opTypeStr = "İHTİYATİ TEDBİR(Hesaba Tedbir)";
							}
							mbrNotifSPPlBlk.put("OP_TYPE", opTypeStr); // Hukuki işlem türü

							if (null != amount && new BigDecimal(0).compareTo(amount) < 0)
								mbrNotifSPPlBlk.put("AMOUNT", amount); // Borç tutarı

							String firstName = null != inv.getFirstName() ? inv.getFirstName() : "";
							String lastName = null != inv.getLastName() ? inv.getLastName() : "";
							String title = null != inv.getTitle() ? inv.getTitle() : "";

							mbrNotifSPPlBlk.put("REGISTRY_NO", regNo); // Sicil
							mbrNotifSPPlBlk.put("FIRST_NAME", firstName); // Ad
							mbrNotifSPPlBlk.put("LAST_NAME", lastName); // Soyad
							mbrNotifSPPlBlk.put("TITLE", title); // Ünvan

							// Üye cevap tarihi (1 sonraki gün için takas tarihi)
							String responseDate = SettlementCalendarUtil.getSettlementDateFirstAfter(MKKDateTimeUtil.addDays(1).toString(), KSPConstants.MICS_XIST, KSPConstants.NAKIT_PIYASASI);
							mbrNotifSPPlBlk.put("RESPONSE_DATE", responseDate);
							accNotifIndexPlBlk = 0;
						}

						mbrNotifSPPlBlk.put("PL_ACCOUNTS", accNotifIndexPlBlk, "PL_SENDER_MBR_ID", plSdrMbrId); // Rehin gönderen üye
						mbrNotifSPPlBlk.put("PL_ACCOUNTS", accNotifIndexPlBlk, "PL_RCV_MBR_ID", plRcvMbrId); // Rehin alan üye
						mbrNotifSPPlBlk.put("PL_ACCOUNTS", accNotifIndexPlBlk, "PL_SENDER_MBR_ACC_NO", plSdrMbrAccNo); // Rehin gönderen hesap
						mbrNotifSPPlBlk.put("PL_ACCOUNTS", accNotifIndexPlBlk, "PL_RCV_MBR_ACC_NO", plRcvMbrAccNo); // Rehin alan hesap
						mbrNotifSPPlBlk.put("PL_ACCOUNTS", accNotifIndexPlBlk, "PL_SENDER_SUB_ACC_CODE", plSdrSubAccCode); // Rehin gönderen alt hesap
						mbrNotifSPPlBlk.put("PL_ACCOUNTS", accNotifIndexPlBlk, "PL_RCV_SUB_ACC_CODE", plRcvSubAccCode); // Rehin alan alt hesap
						mbrNotifSPPlBlk.put("PL_ACCOUNTS", accNotifIndexPlBlk, "PL_ISIN", plIsin);
						mbrNotifSPPlBlk.put("PL_ACCOUNTS", accNotifIndexPlBlk, "PL_MIC", plMic);
						mbrNotifSPPlBlk.put("PL_ACCOUNTS", accNotifIndexPlBlk, "PL_ADD_DEF_CODE", plAddDefCode);
						mbrNotifSPPlBlk.put("PL_ACCOUNTS", accNotifIndexPlBlk, "PL_BALANCE", plBalance);
						accNotifIndexPlBlk++;

						if (null == mbrMapPlBlk.get(plBlkNotifKey))
							mbrMapPlBlk.put(plBlkNotifKey, mbrNotifSPPlBlk);
					}

					if (spPlBal.getSize("TABLE") > 0) {
						dorAcc.setControlFlag(Integer.valueOf(dorAcc.getControlFlag().intValue() + AccountConstants.PL_BLK_DOR_ACC_FLAG));
						
						EntityUtil.saveOrUpdateEntity(dorAcc);
					}

					// Eğer hesabın rehin bakiyesi yoksa rehin detayları boş
					// olan hesap bildirimi yapılır.
					if (!hasAccPlBal) {
						if (hChk) {
							mbrNotifSPAcc.put("PL_ACCOUNTS", accNotifIndexPlAcc, "PL_SENDER_MBR_ID", ""); // Rehin gönderen üye
							mbrNotifSPAcc.put("PL_ACCOUNTS", accNotifIndexPlAcc, "PL_RCV_MBR_ID", ""); // Rehin alan üye
							mbrNotifSPAcc.put("PL_ACCOUNTS", accNotifIndexPlAcc, "PL_SENDER_MBR_ACC_NO", mbrAccNo); // Rehin gönderen hesap
							mbrNotifSPAcc.put("PL_ACCOUNTS", accNotifIndexPlAcc, "PL_RCV_MBR_ACC_NO", ""); // Rehin alan hesap
							mbrNotifSPAcc.put("PL_ACCOUNTS", accNotifIndexPlAcc, "PL_SENDER_SUB_ACC_CODE", ""); // Rehin gönderen alt hesap
							mbrNotifSPAcc.put("PL_ACCOUNTS", accNotifIndexPlAcc, "PL_RCV_SUB_ACC_CODE", ""); // Rehin alan alt hesap
							mbrNotifSPAcc.put("PL_ACCOUNTS", accNotifIndexPlAcc, "PL_SDR_ACC_JOINT_TYPE", ""); // Rehin gönderen hesap hesap türü
							mbrNotifSPAcc.put("PL_ACCOUNTS", accNotifIndexPlAcc, "PL_SDR_ACC_PRTNR_PCT", ""); // Rehin gönderen hesap ortaklık oranı
							mbrNotifSPAcc.put("PL_ACCOUNTS", accNotifIndexPlAcc, "PL_ISIN", plIsin);
							mbrNotifSPAcc.put("PL_ACCOUNTS", accNotifIndexPlAcc, "PL_MIC", plMic);
							mbrNotifSPAcc.put("PL_ACCOUNTS", accNotifIndexPlAcc, "PL_ADD_DEF_CODE", "");
							mbrNotifSPAcc.put("PL_ACCOUNTS", accNotifIndexPlAcc, "PL_BALANCE", "");
						}
					}
				}

				// Herhangi check seçilmişse talimat bloke işlemleri için servis
				// çağırılır.
				SP spInstTemp = new SP();
				SP spInst;
				spInstTemp.setServiceName(MksServiceEnum.INSTRUCTION_LOG_DOR_ACC_INSTRUCTIONS);
				spInstTemp.put("DOR_ACC_OID", dorAcc.getObjid());
				spInstTemp.put("FROM_CSD_ACC_ID_OID", aim.getAccount().getObjid());
				spInstTemp.put("MESSAGE_OID", msgOID);
				spInst = ServiceExecuter.execute(spInstTemp);

				if (spInst.existsKey("EXIST")) {
					dorAcc.setControlFlag(Integer.valueOf(dorAcc.getControlFlag().intValue() + AccountConstants.INST_DOR_ACC_FLAG));
					EntityUtil.saveOrUpdateEntity(dorAcc);
				}

				if (null == mbrMapAcc.get(mbrId)) {
					mbrMapAcc.put(mbrId, mbrNotifSPAcc);
				}
			}

			session.flush();

			String purposeAccNotif = null;
			String purposePlBlkNotif = null;
			if (emailNotif) {
				purposeAccNotif = AccountConstants.PURPOSE_NOTIF_ACCOUNT_DOR_ACC;
				purposePlBlkNotif = AccountConstants.PURPOSE_NOTIF_PL_BLK_DOR_ACC;
			}
			else {
				purposeAccNotif = AccountConstants.PURPOSE_NOTIF_ACCOUNT_DOR_ACC_NO_EMAIL;
				purposePlBlkNotif = AccountConstants.PURPOSE_NOTIF_PL_BLK_DOR_ACC_NO_EMAIL;
			}

			Iterator<SP> it = mbrMapAcc.values().iterator();
			while (it.hasNext()) {
				SP spNotif = it.next();
				if (spNotif.getSize("ACCOUNTS") > 0 || spNotif.getSize("PL_ACCOUNTS") > 0) {
					spNotif.put("SUBJECT_PARAM", AccountConstants.SUBJECT_PARAM_TH104_NOTIF_ACCOUNT_DOR_ACC);
					AccountUtil.makeNotification(_0000_errorCode, seqNo, msgOID, purposeAccNotif, sendRef, sendMember, spNotif, false);
				}
			}

			it = mbrMapPlBlk.values().iterator();
			while (it.hasNext()) {
				SP spNotif = it.next();
				AccountUtil.makeNotification(_0000_errorCode, seqNo, msgOID, purposePlBlkNotif, sendRef, sendMember, spNotif, false);
			}

			// ONLINE_MUTABAKAT
			String onlineConformFlag = "";
			try {
				onlineConformFlag = CacheUtil.getGeneralParamByKeyCode("TH104_ONLINE_CONFORMITY", "F").getKeyValue();
			}
			catch (Exception e) {
				MkkLogger.log(MkkLevel.WARN, null, e);
			}
			if (emailNotif) {
				if (onlineConformFlag.equals("T")) {
					it = mbrMapAcc.values().iterator();
					while (it.hasNext()) {
						SP temp = it.next();
						temp.setServiceName(MksServiceEnum.HC_MAKE_DISTRESS_CONFORMITY_BY_TH104);
						temp.put("MSG_SUBJECT", "TEYİD(MUTABAKAT) BİLDİRİMİ");
						temp.put("TYPE", KSPConstants.HESAP);
						temp.put("PURPOSE", purposeAccNotif);
						temp.put("MESSAGE_OID", msgOID);
						if (!eHacizRequestOid.equals(""))
							temp.put("EHACIZ_ISTEK_OID", eHacizRequestOid);
						temp.put("SENDER_MEMBER", sendMember);
						temp.put("SENDER", spin.getAsString("SENDER"));
						temp.put("SENDER_REFERENCE", sendRef);
						temp.put("ORDER_INDEX", seqNo);
						if (spin.existsKey("DIST_TYPE"))
							temp.put("DIST_TYPE", spin.getAsString("DIST_TYPE"));
						if (temp.getSize("ACCOUNTS") > 0 || temp.getSize("PL_ACCOUNTS") > 0)
							ServiceExecuter.execute(temp);
					}
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return sp;
	}

	/**
	 * <b>Servis adi: </b>ACCOUNT_DORMANT_ACCOUNTS_ENTRY_CSV <br>
	 * <b>Amac: </b> Hesap hareketsizleştirme csv <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b> <br>
	 * <b>Output:</b>
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_DORMANT_ACCOUNTS_ENTRY_CSV)
	public SP accountDormantEntryCSV(SP spin) throws KSPException {
		CsvReader csv = null;
		try {
			String msgOID = spin.getAsString("MESSAGE_OID");
			String messageId = spin.getAsString("MESSAGE_ID");
			String sendRef = spin.getAsString("SENDER_REFERENCE");
			String sendMember = spin.getAsString("SENDER_MEMBER");
			String purpose = spin.getAsString("PURPOSE");
			String csvString = spin.getAsString("CSV");
			String sender = spin.getAsString("SENDER");
			String type = spin.getAsString("TYPE");
			String receiver = spin.getAsString("RECEIVER");
			String senderType = spin.getAsString("SENDER_TYPE");

			csv = CsvReader.parse(csvString);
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

			// Mesaj gönderen kullanıcının yetkisi kontrol edilir
			SP authBag = AccountUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(sender, sendMember, KSPConstants.HESAP, purpose);
			if (authBag.isEmpty()) {
				throw new KSPException(ErrorConstants.MY04_errorCode, "Mesajı gönderen kullanıcının, mesaj bazında yetkisi olmalıdır.");
			}

			HashSet<String> siciller = new HashSet<String>();
			HashSet<String> sicillerHatali = new HashSet<String>();
			HashSet<String> emirNoList = new HashSet<String>();

			while (csv.readRecord()) {
				String emirNo = csv.get(0);
				String regNo = csv.get(1);

				// emir no kontrolü
				if (!emirNoList.add(emirNo)) {
					throw new KSPException(ErrorConstants.M068_errorCode, "Aynı emir numarasına sahip iki emir olamaz");
				}

				// Eğer çekilen sicil, siciller listesinde varsa hatalı siciller
				// listesine atılır.
				if (!(null == regNo || "".equals(regNo))) {

					if (!siciller.contains(regNo))
						siciller.add(regNo);
					else if (!sicillerHatali.contains(regNo))
						sicillerHatali.add(regNo);
				}
			}

			csv = CsvReader.parse(csvString);
			while (csv.readRecord()) {
				// 1,14083075,BILDIREN KURUM,DOSYA ADI,A,123.123,E
				String seqNo = csv.get(0); // Order Index
				String regNo = csv.get(1); // sicil no
				String senderInst = csv.get(2); // bildiren kurum
				String fileNo = csv.get(3); // dosya numarası
				String opType = csv.get(4); // hukuki işlem türü
				String borcTutar = csv.get(5); // borç tutarı
				String bildirim = csv.get(6); // email ile bildirim

				// CSV Logging
				String csvRow = csv.getRawRecord();

				spService.put("CSV_ROW", csvRow);

				// Hatalar RP 128'den kontrol edilebilir.
				// Hata kontrolü sırası :
				// 1) Hatalı sicil kontrolü
				// 2) Ortak CSV kontrolü
				// 3) Hukuki işlem kontrolü
				if (sicillerHatali.contains(regNo)) {
					KSPException ex = new KSPException(ErrorConstants.TM558_errorCode,
							"Bir sicil numarası aynı dosya içinde sadece 1 kez bulunmalıdır.");
					MessageDetailUtil.createMessageDetailWithNewTrx(msgOID, seqNo, csvRow, ex);
					continue;
				}

				if ("A".equals(opType) || "C".equals(opType)) {

					BigDecimal borc = null;

					if (null == borcTutar || "".equals(borcTutar)) {
						KSPException ex = new KSPException(ErrorConstants.TM557_errorCode,
								"Borç Tutarı alanı, hukuki işlemin türü Haciz(A) veya İhtiyati Haciz(C) ise zorunlu, İhtiyati Tedbir(P) ise opsiyoneldir.");
						MessageDetailUtil.createMessageDetailWithNewTrx(msgOID, seqNo, csvRow, ex);
						continue;
					}
					else {
						try {
							borc = new BigDecimal(borcTutar);
						}
						catch (NumberFormatException e) {
							KSPException ex = new KSPException(ErrorConstants.TM556_errorCode, "Borç Tutarı alanı nümerik olmalıdır.");
							MessageDetailUtil.createMessageDetailWithNewTrx(msgOID, seqNo, csvRow, ex);
							continue;
						}

						if (borc.compareTo(new BigDecimal(0)) <= 0) {
							KSPException ex = new KSPException(ErrorConstants.TM557_errorCode,
									"Borç Tutarı alanı, hukuki işlemin türü Haciz(A) veya İhtiyati Haciz(C) ise zorunlu, İhtiyati Tedbir(P) ise opsiyoneldir.");
							MessageDetailUtil.createMessageDetailWithNewTrx(msgOID, seqNo, csvRow, ex);
							continue;
						}
					}
				}

				spService.put("ORDER_INDEX", seqNo);
				spService.put("REG_NO", regNo);
				spService.put("GONDEREN", senderInst);
				spService.put("FILE_NO", fileNo);
				spService.put("OP_TYPE", opType);

				if (null == borcTutar || "".equals(borcTutar)) {
					spService.put("AMOUNT", new BigDecimal(0));
				}
				else
					spService.put("AMOUNT", borcTutar);

				if ("E".equals(bildirim))
					spService.put("EMAIL_NOTIF", true);
				else if ("H".equals(bildirim))
					spService.put("EMAIL_NOTIF", false);

				spService.setServiceName(MksServiceEnum.INV_ACCOUNT_DORMANTS);
				ServiceExecuter.executeInQueue(spService, JMSConstants.WEBLOGIC_JMS_ACCOUNT_QUEUE);
			}

			return new SP();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			if (csv != null) {
				csv.close();
			}
		}

		return null;
	}

	/**
	 * <b>Servis adi: </b>INV_ACCOUNT_DORMANTS <br>
	 * <b>Amac: </b> Sicile ait tüm hesapları bularak her hesap için hesap hareketleştirme işlemini yapan servisi çağırır <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b> <br>
	 * <b>Output:</b>
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.INV_ACCOUNT_DORMANTS)
	public SP invAccountDormants(SP spin) throws KSPException {
		String seqNo = spin.getAsString("ORDER_INDEX"); // sıra no
		String regNo = spin.getAsString("REG_NO"); // sicil no
		String msgOID = spin.getAsString("MESSAGE_OID");
		String csvRow = spin.getAsString("CSV_ROW");
		String opType = spin.getAsString("OP_TYPE");
		SP spout = new SP();

		try {
			Investor inv = AccountUtil.getInvestorByRegNo(regNo);

			if (null == inv) {
				KSPException ex = new KSPException(ErrorConstants.Y123_errorCode, "Sicil Numarası yatırımcı listesinde tanımlı olmalıdır.");
				MessageDetailUtil.createMessageDetailWithNewTrx(msgOID, seqNo, csvRow, ex);
				return spout;
			}

			Iterator accIdentities = inv.getAccountIdentities().iterator();

			spout.putAll(spin);
			int index = 0;

			if (!accIdentities.hasNext()) {
				KSPException ex = new KSPException(ErrorConstants.TM561_errorCode, "Sicile ait hesap numarası bulunmamaktadır.");
				MessageDetailUtil.createMessageDetailWithNewTrx(msgOID, seqNo, csvRow, ex);
				return spout;
			}

			AccountIdentity accIdentity;
			AccsInMbr aim;
			boolean hasBalance;
			boolean hasPlBalance;
			while (accIdentities.hasNext()) {
				accIdentity = (AccountIdentity) accIdentities.next();
				aim = accIdentity.getAccount().getAccsInMbrs();

				if (opType.equals("H")) {
					hasBalance = true;
					hasPlBalance = true;
				}
				else {
					hasBalance = AccountUtil.hasAccountBalance(aim.getAccount().getObjid());
					hasPlBalance = AccountUtil.hasAccountPlBalance(aim.getAccount().getObjid());
				}

				if (hasBalance || hasPlBalance) {
					spout.put("TABLE", index, "JOINT_ACC", accIdentity.getAccount().getJointAcc());
					spout.put("TABLE", index, "MBR_ID", aim.getMemberByMbrIdOid().getMbrId());
					spout.put("TABLE", index, "MBR_ACC_NO", aim.getMbrAccNo());
					spout.put("TABLE", index, "ACC_BAN_STAT", accIdentity.getAccount().getAccBannedStat());
					spout.put("TABLE", index, "PARTNER_PCT", accIdentity.getPartnerPct());
					spout.put("TABLE", index, "H_CHK", hasBalance);
					spout.put("TABLE", index, "R_CHK", hasPlBalance);
					index++;
				}
			}

			spout.setServiceName(MksServiceEnum.ACCOUNT_DORMANT_ACCOUNTS_ENTRY);
			spout.put("FROM_CSV", true);
			ServiceExecuter.execute(spout);

			MessageDetailUtil.createMessageDetailWithNewTrx(msgOID, seqNo, csvRow, null);
		}
		catch (KSPException e) {
			MessageDetailUtil.createMessageDetailWithNewTrx(msgOID, seqNo, csvRow, e);
			ExceptionHandler.throwException(e);
		}
		catch (Exception e) {
			MessageDetailUtil.createMessageDetailWithNewTrx(msgOID, seqNo, csvRow, new KSPException(e));
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spout;
	}

	/**
	 * <b>Servis adi: </b>ACCOUNT_TH104_CREATE_PDF_REPORTS <br>
	 * <b>Amac: </b> Sicile ait tüm hesapları bularak her hesap için hesap hareketleştirme işlemini yapan servisi çağırır <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b> <br>
	 * <b>Output:</b>
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_TH104_CREATE_PDF_REPORTS, queueName = "REPORT_QUEUE")
	public SP createPDFReportsOnBackground(SP spin) throws KSPException {
		String userCode = spin.getAsString("USER_CODE"); // sıra no
		String regNo = spin.getAsString("REGISTRY_NO"); // sicil no
		String reportName = spin.getAsString("REPORT_NAME");
		String reportTitle = "";
		String member = spin.getAsString("MEMBER");
		String maxRow = "200";

		ReportInfo reportDef = new ReportDefinitionModel().findByReportName(reportName);
		if (reportDef != null)
			reportTitle = reportDef.getReportDefinition().getReportDesc();

		SP spout = new SP();
		boolean fromCSV = spin.existsKey("FROM_CSV");
		try {
			/**
			 * Is kontrolu - Sicil Numarası yatırımcı listesinde tanımlı olmalıdır.
			 **/
			if (null == AccountUtil.getInvestorByRegNo(regNo)) {
				KSPException kse = new KSPException(ErrorConstants.Y123_errorCode, "Sicil Numarası yatırımcı listesinde tanımlı olmalıdır.");
				throw kse;
			}

			SP spReportCaller = new SP();
			spReportCaller.setServiceName(MksServiceEnum.SERVICE_COMMON_CREATE_REPORT);
			spReportCaller.put("REPORT_NAME", reportName);
			spReportCaller.put("MKKSICILNO", regNo);
			spReportCaller.putAll(spin);
			SP spReportResult = ServiceExecuter.executeInNewTx(spReportCaller);

			if (spReportResult.getSize("CORE_DATA") == 0)
				throw new KSPException(ErrorConstants.U096_errorCode, "Rapor boştur");

			String jrxmlRootPath = ConfigurationFacade.getInstance().getProperty("jrxmlRootPath", "", "report");
			String reportFile = reportName + ".jrxml";
			SP params = new SP();
			params.put("REPORT_MAX_SCREEN_ROWS", maxRow);
			params.put("REPORT_MEMBER", member);
			params.put("REPORT_USER", userCode);
			params.put("REPORT_TITLE", reportTitle);
			params.put("SICIL_NO", regNo);
			params.putAll(spin);
			params.remove("FROM_CSV");
			JasperSPConverter jasperSPConv = JasperSPConverterFactory.getInstance().getJasperSPConverter(jrxmlRootPath + reportFile);
			byte[] report = jasperSPConv.exportToPdf(jrxmlRootPath + reportFile, params, spReportResult, "CORE_DATA");
			String orderIndex = "00000";
			if (fromCSV) {
				orderIndex = orderIndex + spin.getAsString("ORDER_INDEX");
				orderIndex = orderIndex.substring(spin.getAsString("ORDER_INDEX").length());
			}
			Date date = new MKKDateTime(true).getTime();
			String fileName = MKKDateTimeUtil.formatAsMKKDate(date) + "_" + userCode + "_" + orderIndex + "_" + MKKDateTimeUtil.formatAsTime(date)
					+ "_" + reportName + "_" + regNo + ".pdf";

			FileUtil.writeTextToFile(fileName, new String(report, KSPConstants.ENCODING_ISO_8859_9), null);
			FtpUtil.copyTempFileToFTP(FtpParams.FTP_HOST_GLOIN, fileName);

			if (fromCSV)
				MessageDetailUtil.createMessageDetailWithNewTrx(spin.getAsString("MESSAGE_OID"), spin.getAsString("ORDER_INDEX"),
						spin.getAsString("CSV_ROW"), null);
		}
		catch (KSPException e) {
			MkkLogger.log(MkkLevel.WARN, e);
			notifyException(spin, e);
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, e);
			notifyException(spin, new KSPException(e));
		}

		return spout;
	}

	/**
	 * Alinan hatanin bildirim servisine gonderilmesi ve CSV islemi ise CSV logunun atilmasini saglar.
	 * 
	 * @param sp SP
	 * @param e KSPException
	 * @throws KSPException
	 */
	private static void notifyException(SP sp, KSPException e) throws KSPException {
		if (sp.existsKey("FROM_CSV"))
			MessageDetailUtil.createMessageDetailWithNewTrx(sp.getAsString("MESSAGE_OID"),
					sp.getAsString("ORDER_INDEX"),
					sp.getAsString("CSV_ROW"), e);
		SP notif = new SP();
		notif.put("ERROR_CODE", _0000_errorCode);
		notif.put("MESSAGE_OID", sp.get("MESSAGE_OID"));
		notif.put("TYPE", KSPConstants.HESAP);
		notif.put("PURPOSE", AccountConstants.PURPOSE_TH104_CREATE_PDF_REPORT);
		notif.put("USER_CODE", sp.getAsString("USER_CODE"));
		notif.put("REGISTRY_NO", sp.getAsString("REGISTRY_NO"));
		notif.put("REPORT_NAME", sp.getAsString("REPORT_NAME"));
		notif.put("SYS_DATE", MKKDateTimeUtil.formatAsDateTimeSlash());
		notif.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
		ServiceExecuter.executeInNewTx(notif);
	}

	@MksService(serviceName = MksServiceEnum.ACCOUNT_TH104_EXECUTE_ONE_ROW, queueName = "REPORT_QUEUE")
	public SP executeOneRowCSV(SP spin) throws KSPException {

		SP spService = new SP();
		try {
			String[] csvRow = spin.getAsString("CSV_ROW").split(",");
			String seqNo = csvRow[0];
			String regNo = csvRow[1];
			String reportCode = csvRow[2];
			String fileNo = null != csvRow[3] ? csvRow[3] : "";
			String reportedMember = csvRow[4];
			String docNo = csvRow[5];
			String reason = csvRow[6];
			spService.putAll(spin);
			spService.put("ORDER_INDEX", seqNo);
			spService.put("CSV_ROW", spin.getAsString("CSV_ROW"));
			spService.put("REGISTRY_NO", regNo);
			spService.put("REPORT_NAME", reportCode);
			spService.put("REPORT_CLASS", reportCode);
			spService.put("FROM_CSV", "true");
			spService.put("USER_CODE", spin.getAsString("SENDER"));
			spService.put("DOSYA_NO", fileNo);
			spService.put("BILDIREN_KURUM", reportedMember);
			spService.put("EVRAK_NO", docNo);
			spService.put("REPORT_REASON", reason);
			spService.put("HC10_DOCUMENT_NO", CacheUtil.getGeneralParamByKeyCode("HC10_DOCUMENT_NO_PREFIX").getKeyValue());
			addReportCriterias(spService, reportCode);
			spService.setServiceName(MksServiceEnum.ACCOUNT_TH104_CREATE_PDF_REPORTS);
			ServiceExecuter.executeInNewTx(spService);
		}
		catch (

		Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spService;
	}

	/**
	 * ACCOUNT_TH104_CREATE_PDF_REPORTS_CSV
	 * 
	 * @param spBag girdi parametrelerini tutan HashMap nesnesi
	 * @return çıktı parametrelerini tutan HashMap nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_TH104_CREATE_PDF_REPORTS_CSV)
	public SP createPDFReportsOnBackgroundCSV(SP spin) throws KSPException {
		String msgOID = spin.getAsString("MESSAGE_OID");
		String messageId = spin.getAsString("MESSAGE_ID");
		String sendRef = spin.getAsString("SENDER_REFERENCE");
		String sendMember = spin.getAsString("SENDER_MEMBER");
		String purpose = spin.getAsString("PURPOSE");
		String sender = spin.getAsString("SENDER");
		String type = spin.getAsString("TYPE");
		String receiver = spin.getAsString("RECEIVER");
		String senderType = spin.getAsString("SENDER_TYPE");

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
		spService.put("MEMBER", sendMember);
		spService.put("CSV_REPORT", spin.getAsString("CSV"));
		try {
			// Mesaj gönderen kullanıcının yetkisi kontrol edilir
			SP authBag = AccountUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(sender, sendMember, KSPConstants.HESAP, purpose);
			if (authBag.isEmpty()) {
				KSPException kse = new KSPException(ErrorConstants.MY04_errorCode,
						"Mesajı gönderen kullanıcının, mesaj bazında yetkisi olmalıdır.");
				MessageDetailUtil.createMessageDetailWithNewTrx(msgOID, null, null, kse);
				throw kse;
			}

			spService.setServiceName(MksServiceEnum.ACCOUNT_TH104_EXECUTE_ONE_ROW);
			ServiceExecuter.executeInQueue(spService);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}

	private static void addReportCriterias(SP in, String reportName) throws KSPException {
		in.put("FROM", "0");
		in.put("CHK_SELECT", "0");
		in.put("REPORT_CODE", reportName);
		String date = new MKKDateTime(true).toDateString();
		if (reportName.equals("RP021")) {
			in.put("MBR_ACC_NO", "0");
			in.put("MBR_ACC_NO2", "ZZZZZZZZZZZZZZZ");
			in.put("SICILLI", 0);
			in.put("OPENING_DATE1", "19000101");
			in.put("OPENING_DATE2", date);
		}
		else if (reportName.equals("RP019")) {
			in.put("MBR_ACC_NO", "0");
			in.put("MBR_ACC_NO2", "ZZZZZZZZZZZZZZZ");
			/**
			 * Asagidaki 2 satir rapor kriterlerinde gosterilmesi icin eklendi
			 **/
			in.put("HESAP_NO", "0");
			in.put("HESAP_NO2", "ZZZZZZZZZZZZZZZ");
			in.put("SICILLI", 1);
			in.put("OPENING_DATE1", "19000101");
			in.put("OPENING_DATE2", date);
		}
		else if (reportName.equals("RP172")) {
			in.put("MBR_ACC_NO", "");
			in.put("BALANCE_1", "0.000");
			in.put("BALANCE_2", "999999999999999.000");
			in.put("KRITER_TARIH", date);
			in.put("TARIH", date);
		}
		else if (reportName.equals("RP020")) {
			in.put("GUNCEL", "1");
			in.put("SICILLI", "1");
		}
		else if (reportName.equals("RP308")) {
			in.put("TARIH", date);
			in.put("BAKIYELI_MI", "1");
			in.put("ADRESLI_MI", "1");
			in.put("BALANCE_1", "0.000");
			in.put("BALANCE_2", "999999999999999.000");
			in.put("KIMLIKLI_MI", "0");
		}
		else if (reportName.equals("RP339") || reportName.equals("RP226")) {
			in.put("DIST_RMV_FLAG", "H");
			in.put("MKKSICILNO", in.getAsString("REGISTRY_NO"));
		}
	}
}