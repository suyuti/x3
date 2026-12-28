package tr.com.mkk.ksp.account;

import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.internal.AccountConstants;
import tr.com.mkk.ksp.account.internal.AccountUtil;
import tr.com.mkk.ksp.account.internal.AddressUtil;
import tr.com.mkk.ksp.account.orm.Account;
import tr.com.mkk.ksp.account.orm.AccountIdentity;
import tr.com.mkk.ksp.account.orm.AccountUpdate;
import tr.com.mkk.ksp.account.orm.AccsInMbr;
import tr.com.mkk.ksp.account.orm.DeletedAccounts;
import tr.com.mkk.ksp.account.orm.DeletedAccountsInvestors;
import tr.com.mkk.ksp.account.orm.Investor;
import tr.com.mkk.ksp.account.orm.InvestorInVisible;
import tr.com.mkk.ksp.account.orm.Proxy;
import tr.com.mkk.ksp.account.orm.ProxyEntry;
import tr.com.mkk.ksp.account.orm.QualifyInvs;
import tr.com.mkk.ksp.account.orm.TempAccsInMbr;
import tr.com.mkk.ksp.account.orm.TempAddress;
import tr.com.mkk.ksp.account.orm.TempInvestor;
import tr.com.mkk.ksp.common.MessageDetailUtil;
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
 * Yatırımcı hesap silme işlemleri yapılır.
 * 
 * @author fseyhan, surav
 */
@Component(name = MksComponent.Account)
public class TH13 implements KSPConstants, ErrorConstants {
	/**
	 * Hesap silme geçerlilik kontrolu yapar.
	 * 
	 * @param spin
	 * @throws KSPException
	 */
	public static void deleteAccValidator(SP spin) throws KSPException {
	}

	/**
	 * Tanımlı olan bir hesabı siler. Silinecek hesaba ilişkin talimat, bakiye, borsa işlemi, intifa tanımı, rehin teminat, bilinmeyen paylar kaydı bulunmamalıdır.
	 * 
	 * @param spBag girdi parametrelerini tutan HashMap nesnesi
	 * @return çıktı parametrelerini tutan HashMap nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_DELETE_ACC, validatorMethod = "deleteAccValidator", queueName = "ACCOUNT_QUEUE")
	public SP processOrder_DELETE_ACC(SP spIn) throws KSPException {
		Session session = null;
		String seqNo = "";
		String msgOID = "";
		String purpose = "";
		String sendRef = "";
		String sendMember = "";
		try {

			String mbrId = spIn.get("MEMBER_ID").toString();
			String accNo = spIn.get("ACC_NO").toString();
			String userCode = spIn.get("SENDER").toString();
			msgOID = spIn.getAsString("MESSAGE_OID");
			String msgFuncOid = spIn.existsKey("MSG_FUNCTION_OID") ? spIn.getAsString("MSG_FUNCTION_OID") : AccountConstants.PURPOSE_DELETE_INV_NOTIF_CHOICES;
			sendRef = spIn.getAsString("SENDER_REFERENCE");
			sendMember = spIn.getAsString("SENDER_MEMBER");
			purpose = spIn.getAsString("PURPOSE");
			seqNo = spIn.existsKey("ORDER_INDEX") ? spIn.getAsString("ORDER_INDEX") : "";

			String accClass = spIn.existsKey("ACC_CLASS") ? spIn.getAsString("ACC_CLASS") : "";

			/*
			 * 7 sinifinda hesap olusturulurken, saklamaci uyede 16 ve 26 hesaplar otomatik olarak olusturulur. Bu durumda 7 sinifli hesap silinirken 16 ve 26 hesaplarin saklamaci uyeden otomatik
			 * olarak silinmesi gerekmektedir. Yalniz yetki kontrolunde takilacaktir. Bu yuzden 16 ve 26 hesaplari sadece 7 hesabi acan uye silebilir ve yetki kontrolu sadece bu durum icin
			 * kaldirilmalidir.
			 */
			if (!(accClass.equals(SK_NETLESTIRME_HAVUZU) || accClass.equals(SK_TEMERRUT_HAVUZU))) {
				SP authBag = AccountUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(userCode, mbrId, KSPConstants.HESAP, purpose);
				if (authBag.isEmpty()) {
					throw new KSPException(MY04_errorCode, "Kullanıcının hesap silme yetkisi olmalıdır.");
				}
			}

			String userType = AccountUtil.call_ACCESS_CONTROL_GET_DEFINED_USER(userCode);

			SP valBag = new SP();
			valBag.put("MEMBER_ID", mbrId);
			valBag.put("USER_TYPE", userType);
			valBag.put("MSG_TYPE", KSPConstants.HESAP);
			valBag.put("MSG_FUNCTION", AccountConstants.PURPOSE_DELETE_ACCOUNT);
			valBag.put("SEND_OR_RECEIVE", SENDER);

			valBag.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);
			valBag = ServiceExecuter.execute(valBag);

			String mbrIdOid = valBag.getAsString("MBR_OID");
			Date now = new MKKDateTime().getDateTime();
			session = HibernateUtil.getSession();
			Account acc = AccountUtil.getAccount(mbrId, accNo, false);
			if (acc == null)
				throw new KSPException(Y001_errorCode, "Hesap tanımlı olmalıdır.");
			else {
				if (acc.getVob() != null && !acc.getVob().equals(HAYIR) && AccountUtil.hasRegistry(acc.getObjid()).getAsString("STATUS").equals(EVET)) {
					throw new KSPException(TM719_errorCode, "Hesabın VOB bilgisi Evet olmamalıdır.");
				}
			}

			if (acc.getAccountClass().getAccClass().equals(PRTFY_YTRMC_SKLM_HSB)) {
				// AccountsInMbr tablosundan kodu bul
				if (acc.getAccsInMbrs() != null) {
					AccsInMbr accsInMbr = acc.getAccsInMbrs();
					if (isChMbrExists(PRTFY_YNTM_ISLEMCI_SKLM_HSB, accsInMbr.getMemberByMbrIdOid().getMbrId(), accsInMbr.getChMbrCode())) {
						SP spAcc = new SP();
						spAcc.setServiceName(MksServiceEnum.ACCOUNT_GET_MBRACC_BY_CLASS);
						spAcc.put("MEMBER_ID", mbrId);
						spAcc.put("ACC_CLASS", PRTFY_YTRMC_SKLM_HSB);
						spAcc.put("CH_MBR_CODE", accsInMbr.getChMbrCode());
						SP spOut = ServiceExecuter.execute(spAcc);
						if (spOut.getSize("LIST") == 1)
							throw new KSPException(TM387_errorCode,
							        "Silinecek hesap sinifi '2' ise üyede aynı portfoy koduna sahip baska '2' sinifli hesap yok ise  '9' sinifinda hesap olmamalidir");
					}
				}
			}

			if (acc.getAccountClass().getAccClass().equals(SK_NETLESTIRME_HAVUZU) || acc.getAccountClass().getAccClass().equals(SK_TEMERRUT_HAVUZU)) {
				String mbrPool = "";
				if (acc.getAccountClass().getAccClass().equals(SK_NETLESTIRME_HAVUZU)) {
					mbrPool = accNo.substring(0, accNo.indexOf("NETHVZ")); // XYZNETHVZ
																			// -->
																			// XYZ
				}
				else {
					mbrPool = accNo.substring(0, accNo.indexOf("TEMHVZ")); // XYZTEMHVZ
																			// -->
																			// XYZ
				}
				String accOpenMbrId = spIn.existsKey("ACC_OPEN_MBR_ID") ? spIn.getAsString("ACC_OPEN_MBR_ID") : ""; // ACC_OPEN_MBR_ID

				if (!mbrPool.equals(accOpenMbrId)) {
					throw new KSPException(TM429_errorCode,
							"Silinecek hesap sınıfı 16 veya 26 ise kullanıcı üye kodu Hesap No'da 'NETHVZ' veya 'TEMHVZ' den önce gelen üye kodu olmalidir.");
				}
			}

			Object[] accIdList = acc.getAccountIdentities().toArray();
			AccountIdentity accIdentity = null;
			for (int i = 0; i < accIdList.length; i++) {
				accIdentity = (AccountIdentity) accIdList[i];

				// TM568 kontrolu
				SP invUpdateSp = new SP();
				invUpdateSp.put("REGISTRY_NO_OID", accIdentity.getInvestor().getObjid());
				invUpdateSp.setServiceName(MksServiceEnum.ACCOUNT_CONTROL_INV_UPDATE_WITH_STATUS_GR);
				ServiceExecuter.execute(invUpdateSp);

				// TM569 kontrolu
				SP invMkkUpdateSp = new SP();
				invMkkUpdateSp.put("REGISTRY_NO_OID", accIdentity.getInvestor().getObjid());
				invMkkUpdateSp.setServiceName(MksServiceEnum.ACCOUNT_CONTROL_INV_MKK_UPDATE_WITH_STATUS_GR);
				ServiceExecuter.execute(invMkkUpdateSp);

				// TM570 kontrolu
				SP invMergeRegisterySp = new SP();
				invMergeRegisterySp.put("REGISTRY_NO_OID", accIdentity.getInvestor().getObjid());
				invMergeRegisterySp.setServiceName(MksServiceEnum.ACCOUNT_CONTROL_INV_MERGE_REGISTERY_WITH_STATUS_GR);
				ServiceExecuter.execute(invMergeRegisterySp);

			}

			if (acc.getAccountClass().getAccClass().equals(ACENTE_ISLEMCI_SKLM_HSB)) {
				// spectlerde 7 hesap diye geçen hesap!

				// 16 Hesap da silinir.
				SP sp = new SP();
				sp.setServiceName(MksServiceEnum.ACCOUNT_DELETE_ACC);
				sp.put("MEMBER_ID", acc.getAccsInMbrs().getMemberByCustdMbrIdOid().getMbrId());
				sp.put("ACC_NO", mbrId + "NETHVZ");
				sp.put("SENDER", userCode);
				sp.put("MESSAGE_OID", msgOID);
				sp.put("SENDER_REFERENCE", sendRef);
				sp.put("SENDER_MEMBER", sendMember);
				sp.put("PURPOSE", purpose);
				sp.put("ACC_CLASS", SK_NETLESTIRME_HAVUZU);
				sp.put("ACC_OPEN_MBR_ID", mbrId); // 7 hesabi acan üye kodu
				ServiceExecuter.execute(sp);

				// Saklamacı kurum için 26 numaralı hesap da silinir.
				sp.setServiceName(MksServiceEnum.ACCOUNT_DELETE_ACC);
				sp.put("MEMBER_ID", (acc.getAccsInMbrs()).getMemberByCustdMbrIdOid().getMbrId());
				sp.put("ACC_NO", mbrId + "TEMHVZ");
				sp.put("SENDER", userCode);
				sp.put("MESSAGE_OID", msgOID);
				sp.put("SENDER_REFERENCE", sendRef);
				sp.put("SENDER_MEMBER", sendMember);
				sp.put("PURPOSE", purpose);
				sp.put("ACC_CLASS", SK_TEMERRUT_HAVUZU);
				sp.put("ACC_OPEN_MBR_ID", mbrId); // 7 hesabi acan üye kodu
				ServiceExecuter.execute(sp);
			}

			// Henüz kimlik almayan nama hesaplar kolayca silinir
			TempAccsInMbr tempAccsInMbr = AccountUtil.getTempAccInMbr(mbrId, accNo, "");
			if (tempAccsInMbr != null) {
				List<TempInvestor> tempInvestorList = AccountUtil.getTempInvestors(tempAccsInMbr);
				for (TempInvestor tempInvestor : tempInvestorList) {
					List<TempAddress> tempAddressList = AddressUtil.getAddresses(tempInvestor);
					for (TempAddress tempAddress : tempAddressList) {// MAX 2
						// temp adres kayıtlarını sil
						tempAddress.setRecordStatus(STATUS_DELETED);
						session.update(tempAddress);
					}
					// temp kimlik kayıtlarını sil
					tempInvestor.setRecordStatus(STATUS_DELETED);
					session.update(tempInvestor);


				}

				// temp üye hesap kaydını sil
				tempAccsInMbr.setRecordStatus(STATUS_DELETED);
				session.update(tempAccsInMbr);
			}

			// TH13.4.c
			controlAccDependency(acc.getObjid(), acc.getOpeningDate(), mbrId, accNo);

			// TH13.4.d.
			if (acc.getAccountClass().getAccClass().equals(PRTFY_YTRMC_SKLM_HSB)) {
				// AccountsInMbr tablosundan kodu bul
				if (acc.getAccsInMbrs() != null) {
					AccsInMbr accsInMbr = acc.getAccsInMbrs();
					if (isChMbrExists(PRTFY_YNTM_ISLEMCI_SKLM_HSB, accsInMbr.getMemberByMbrIdOid().getMbrId(), accsInMbr.getChMbrCode())) {
						SP spAcc = new SP();
						spAcc.setServiceName(MksServiceEnum.ACCOUNT_GET_MBRACC_BY_CLASS);
						spAcc.put("MEMBER_ID", mbrId);
						spAcc.put("ACC_CLASS", PRTFY_YTRMC_SKLM_HSB);
						spAcc.put("CH_MBR_CODE", accsInMbr.getChMbrCode());
						SP spOut = ServiceExecuter.execute(spAcc);
						if (spOut.getSize("LIST") == 1)
							throw new KSPException(TM387_errorCode,
									"Silinecek hesap sinifi '2' ise üyede aynı portfoy koduna sahip baska '2' sinifli hesap yok ise  '9' sinifinda hesap olmamalidir");
					}
				}
			}

			// TH13.4.e.
			if (acc.getAccountClass().getAccClass().equals(YTRMC_FONU_SKLM_HSB)) {
				// AccountsInMbr tablosundan kodu bul
				if (acc.getAccsInMbrs() != null) {
					AccsInMbr accsInMbr = acc.getAccsInMbrs();
					if (isChMbrExists(YTRMC_FONU_ISLEMCI_SKLM_HSB, "%", accsInMbr.getChMbrCode())) {
						throw new KSPException(TM388_errorCode,
								"Silinecek hesap sınıfı “3” ise sistemde aynı yatırım fonu takas üye koduna sahip “8” sınıfında hesap olmamalıdır.");
					}
				}
			}

			// TH13.4.f.
			if (acc.getAccountClass().getAccClass().equals(YTRM_ORTK_SKLM_HSB)) {
				// AccountsInMbr tablosundan kodu bul
				if (acc.getAccsInMbrs() != null) {
					AccsInMbr accsInMbr = acc.getAccsInMbrs();
					if (isChMbrExists(YTRMC_ORTK_ISLEMCI_SKLM_HSB, "%", accsInMbr.getChMbrCode())) {
						throw new KSPException(TM389_errorCode,
								"Silinecek hesap sınıfı “10” ise sistemde aynı yatırım ortaklığı takas üye koduna sahip “11” sınıfında hesap olmamalıdır.");
					}
				}
			}


			// AccInMbr, Account, AccIdentites,
			// Investor,InvestorInVisible,ProxyEntry ve Adres bilgileri silinir
			Query<?> query = null;

			if (acc.getAccsInMbrs() != null) {
				AccsInMbr accsInMbr = acc.getAccsInMbrs();

				String csdAccIdOid = accsInMbr.getAccount().getObjid().toString();

				// PRT-20703
				query = session.createQuery("select invIn from InvestorInVisible invIn where invIn.accOid =:csdAccIdOid ");
				query.setParameter("csdAccIdOid", csdAccIdOid);

				ListIterator iterinvInVisible = query.list().listIterator();
				while (iterinvInVisible.hasNext()) {
					InvestorInVisible invInVisible = (InvestorInVisible) iterinvInVisible.next();
					invInVisible.setRecordStatus(STATUS_DELETED);
					session.update(invInVisible);
				}

				query = session.createQuery("select pEnt from ProxyEntry pEnt where pEnt.csdAccIdOid =:csdAccIdOid ");
				query.setParameter("csdAccIdOid", csdAccIdOid);

				ListIterator iterProxyEntry = query.list().listIterator();
				while (iterProxyEntry.hasNext()) {
					ProxyEntry proxyEntry = (ProxyEntry) iterProxyEntry.next();
					proxyEntry.setRecordStatus(STATUS_DELETED);
					session.update(proxyEntry);
				}

				query = session.createQuery("select p from Proxy p where p.csdAccIdOid =:csdAccIdOid ");
				query.setParameter("csdAccIdOid", csdAccIdOid);

				ListIterator iterProxy = query.list().listIterator();
				while (iterProxy.hasNext()) {
					Proxy proxy = (Proxy) iterProxy.next();
					proxy.setRecordStatus(STATUS_DELETED);
					session.update(proxy);
				}

				query = session.createQuery("select qInvs from QualifyInvs qInvs where qInvs.account.objid =:csdAccIdOid ");
				query.setParameter("csdAccIdOid", csdAccIdOid);

				ListIterator iterQualifyInvs = query.list().listIterator();
				while (iterQualifyInvs.hasNext()) {
					QualifyInvs qualifyInvs = (QualifyInvs) iterQualifyInvs.next();
					qualifyInvs.setAccount(null);
					session.update(qualifyInvs);
				}

				accsInMbr.setRecordStatus(STATUS_DELETED);
				accsInMbr.setClosingDate(MKKDateTimeUtil.formatAsMKKDate(now));
				accsInMbr.setClosingTime(now);
				session.update(accsInMbr);// AccInMbr sil
			}

			// create Account Update record
			SP spService = new SP();
			spService.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
			spService.put("USER_CODE", spIn.getAsString("SENDER"));
			SP spOut = ServiceExecuter.execute(spService);
			String mbrUserOid = spOut.getAsString("USER_OID");

			Iterator iterAccIden = acc.getAccountIdentities().iterator();
			boolean accIdentityExist = iterAccIden.hasNext();

			if (accIdentityExist) {
				DeletedAccounts delAccount = new DeletedAccounts();
				delAccount.setMbrAccNo(accNo);
				delAccount.setDeleteDate(new MKKDateTime(true).toDateString());
				delAccount.setDeleteTime(new MKKDateTime(false).toTimeString(":"));
				delAccount.setMbrIdOid(mbrIdOid);
				delAccount.setMsgIdOid(msgOID);
				delAccount.setAccPartnershipType(acc.getAccPartnershipType());
				delAccount.setAccountClass(acc.getAccountClass());
				if (spIn.existsKey("FROM_CSV"))
					delAccount.setProcessType(AccountConstants.ACC_LOG_OP_TH13CSV);
				else
					delAccount.setProcessType(AccountConstants.ACC_LOG_OP_TH13);
				delAccount.setRecordStatus(STATUS_ACTIVE);
				session.save(delAccount);

				while (iterAccIden.hasNext()) {
					accIdentity = (AccountIdentity) iterAccIden.next();
					accIdentity.setRecordStatus(STATUS_DELETED);
					session.update(accIdentity);// accIdentity sil

					// investor silinmeyecek
					DeletedAccountsInvestors deletedAccountsInvestors = new DeletedAccountsInvestors();
					deletedAccountsInvestors.setDeletedAccounts(delAccount);
					deletedAccountsInvestors.setInvestor(accIdentity.getInvestor());
					deletedAccountsInvestors.setMatchDate(accIdentity.getMatchDate());
					deletedAccountsInvestors.setPartnerPct(accIdentity.getPartnerPct());
					session.save(deletedAccountsInvestors);

					// Create AccountUpdate record
					createAccountUpdateRecordForDelete(msgOID, mbrUserOid, sendMember, accIdentity.getInvestor(), acc.getAccsInMbrs(), spIn.existsKey("FROM_CSV"));
				}
			}
			else {
				// Create AccountUpdate record
				createAccountUpdateRecordForDelete(msgOID, mbrUserOid, sendMember, null, acc.getAccsInMbrs(), spIn.existsKey("FROM_CSV"));
			}

			acc.setRecordStatus(STATUS_DELETED);
			acc.setClosingDate(MKKDateTimeUtil.formatAsMKKDate(now));
			acc.setClosingTime(now);
			session.update(acc);// acc sil

			AccountUtil.makeNotification(_0000_errorCode, "1", msgOID, purpose, sendRef, sendMember, null, false);

			if (spIn.existsKey("FROM_CSV")) {
				String csvRow = spIn.getAsString("CSV_ROW");
				MessageDetailUtil.createMessageDetailWithNewTrx(msgOID, seqNo, csvRow, null);
			}

			session.flush();

		}
		catch (KSPException e) {
			if (spIn.existsKey("FROM_CSV")) {
				String csvRow = spIn.getAsString("CSV_ROW");
				MessageDetailUtil.createMessageDetailWithNewTrx(msgOID, seqNo, csvRow, e);
				AccountUtil.makeNotification(e.getCode(), seqNo, msgOID, purpose, sendRef, sendMember, spIn, true);
			}
			ExceptionHandler.throwException(e);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return new SP();
	}

	/**
	 * gonderilen hesap sinifinda portföy koduna sahip hesap var mi kontrolu uye gonderilirse uyede, gonderilmezse sistemde bu kontrolu yapar. bulunuyorsa <b>true</b><br>
	 * bulunmuyorsa <b>false</b> döndürür.
	 * 
	 * @param accClass
	 * @param member
	 * @return
	 * @throws KSPException
	 */
	private static boolean isChMbrExists(String accClass, String member, String code) throws KSPException {
		try {
			SP service = new SP();
			service.put("ACC_CLASS", accClass);
			service.put("CH_MBR_CODE", code);
			if (null != member && !"".equals(member) && !"%".equals(member))
				service.put("MEMBER_ID", member);
			SP spOut = AccountUtil.getMbrAccByClassAndCode(service);
			if (spOut.existsKey("ACC_OID")) {
				return true;
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return false;
	}

	/**
	 * Silinecek hesaba ilişkin talimat, bakiye, borsa işlemi, intifa tanımı, rehin teminat kaydı olup olmadığını kontrol eder.
	 * 
	 * @param accOid hesap oid
	 * @param openDate hesap açma tarihi
	 * @param mbrId üye kodu
	 * @param accNo hesap numarası
	 * @throws KSPException
	 */
	public static void controlAccDependency(String accOid, String openDate, String mbrId, String accNo) throws KSPException {
		Session session = null;

		try {
			session = HibernateUtil.getSession();

			String sql = "select bal from Balance bal " +
					"where bal.accountOid=:accOID and bal.isLast = 'E'";

			Query<?> query = session.createQuery(sql);
			query.setParameter("accOID", accOid);
			List list = query.list();

			if (list.size() > 0) {
				throw new KSPException(Y161_errorCode, "Hesaba ait bakiye bulunmamalıdır.");
			}

			if (AccountUtil.call_AS_HAS_INV_SETT_DC_RECORD(openDate, mbrId, accNo)) {
				throw new KSPException(Y161_errorCode, "Hesaba ait borsa işlemi bulunmamalıdır.");
			}
			if (AccountUtil.call_MKK_RT_IS_ACCOUNT_IN_PL_ENTRY(accOid)) {
				throw new KSPException(Y161_errorCode, "Hesaba ait rehin teminat işlemi bulunmamalıdır.");
			}
			if (AccountUtil.call_USUFRUCT_GET_USUFRUCT_BY_USUFRCUT_ACC_NO_OID(accOid)) {
				throw new KSPException(Y161_errorCode, "Hesaba ait intifa işlemi bulunmamalıdır.");
			}
			if (AccountUtil.call_UNKNOWNSHARE_IS_ACCOUNT_AVAILABLE(accOid)) {
				throw new KSPException(Y161_errorCode, "Hesaba ait bilinmeyen paylar işlemi  bulunmamalıdır.");
			}
			if (AccountUtil.call_TRANSFER_IS_ACCOUNT_AVAILABLE(accOid)) {
				throw new KSPException(Y161_errorCode, "Hesaba ait kıymet transfer işlemi  bulunmamalıdır.");
			}
			if (AccountUtil.call_MUTUALFUND_IS_ACCOUNT_AVAILABLE(accOid)) {
				throw new KSPException(Y161_errorCode, " Hesaba ilişkin yatırım fonu işlem kaydi bulunmamalıdır.");
			}

			if (AccountUtil.call_HK_HAS_GROSS_DIVIDEND_REQUEST(accOid)) {
				throw new KSPException(Y161_errorCode, "Hesaba ait brüt temettü kaydı  bulunmamalıdır.");
			}
			Query qry = session.createQuery("select fo from FopOrder fo " +
					"where fo.fopType not in (:cancel,:rejected) " +
					"and (fo.sdrInvAccOid = :accOid or fo.rcvInvAccOid = :accOid) ");
			qry.setParameter("accOid", accOid);
			qry.setParameter("cancel", FOP_TYPE_CANCEL);
			qry.setParameter("rejected", FOP_TYPE_REJECTED);
			Iterator it = qry.iterate();
			if (it.hasNext())
				throw new KSPException(Y161_errorCode, " Hesaba ilişkin yatırım fonu işlem kaydi bulunmamalıdır.");
			else {
				Query q = session.createQuery("select foe from FopOrderEntry foe " +
						"where foe.opStat =:giris " +
						"and (foe.sdrInvAccOid = :accOid or foe.rcvInvAccOid = :accOid) ");
				q.setParameter("accOid", accOid);
				q.setParameter("giris", KSPConstants.OP_STAT_GIRIS);
				Iterator iter = q.iterate();
				if (iter.hasNext())
					throw new KSPException(Y161_errorCode, " Hesaba ilişkin yatırım fonu işlem kaydi bulunmamalıdır.");
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}

	}

	private void createAccountUpdateRecordForDelete(String msgOid, String mbrUserOid, String senderMember, Investor investor, AccsInMbr account, boolean isFromCSV) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			AccountUpdate accountUpdate = new AccountUpdate();
			accountUpdate.setMbrUserOid(mbrUserOid);
			accountUpdate.setUpdatedMemberByMbrIdOid(AccountUtil.getMember(senderMember));
			accountUpdate.setMsgIdOid(msgOid);
			accountUpdate.setOldAccRecStat(STATUS_ACTIVE);
			accountUpdate.setNewAccRecStat(STATUS_DELETED);
			accountUpdate.setAccInMbr(account);
			if (investor != null)
				accountUpdate.setOldInvestor(investor);

			if (isFromCSV)
				accountUpdate.setOperation(AccountUtil.getAccLogOperation(AccountConstants.ACC_LOG_OP_TH13CSV));
			else
				accountUpdate.setOperation(AccountUtil.getAccLogOperation(AccountConstants.ACC_LOG_OP_TH13));

			session.save(accountUpdate);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}
}