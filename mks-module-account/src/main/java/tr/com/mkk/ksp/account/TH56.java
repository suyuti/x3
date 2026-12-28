package tr.com.mkk.ksp.account;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.accesscontrol.orm.InvestorLoginLog;
import tr.com.mkk.ksp.account.internal.AccountConstants;
import tr.com.mkk.ksp.account.internal.AccountUtil;
import tr.com.mkk.ksp.account.internal.InvestorUtil;
import tr.com.mkk.ksp.account.orm.AccStatNotif;
import tr.com.mkk.ksp.account.orm.Account;
import tr.com.mkk.ksp.account.orm.AccountIdentity;
import tr.com.mkk.ksp.account.orm.AccountLogOperation;
import tr.com.mkk.ksp.account.orm.AccountUpdate;
import tr.com.mkk.ksp.account.orm.AccsInMbr;
import tr.com.mkk.ksp.account.orm.Address;
import tr.com.mkk.ksp.account.orm.City;
import tr.com.mkk.ksp.account.orm.DeletedAccountsInvestors;
import tr.com.mkk.ksp.account.orm.GrossSettlementInvestors;
import tr.com.mkk.ksp.account.orm.InvLogFieldMapping;
import tr.com.mkk.ksp.account.orm.InvLogOperation;
import tr.com.mkk.ksp.account.orm.InvMergeRegistry;
import tr.com.mkk.ksp.account.orm.InvMergeUpdate;
import tr.com.mkk.ksp.account.orm.InvRegPasswdReq;
import tr.com.mkk.ksp.account.orm.Investor;
import tr.com.mkk.ksp.account.orm.InvestorMkkUpdate;
import tr.com.mkk.ksp.account.orm.InvestorUpdate;
import tr.com.mkk.ksp.account.orm.PrintMergeRegistry;
import tr.com.mkk.ksp.account.orm.Proxy;
import tr.com.mkk.ksp.account.orm.ProxyEntry;
import tr.com.mkk.ksp.bankrupt.orm.Tasfiye;
import tr.com.mkk.ksp.common.MessageDetailUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.csv.CsvReader;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.InvLogFieldMappingModel;
import tr.com.mkk.ksp.securities.orm.ExemptInvestor;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * TH56 SİCİL BİRLEŞTİRME
 */
@Component(name = MksComponent.Account)
public class TH56 implements KSPConstants, ErrorConstants {

	/**
	 * ACCOUNT_GET_INVESTOR_MERGE_REGISTRY Sicil birleştirme girişin olup olmadığını kontrol eder.
	 * 
	 * @param spBag girdi parametrelerini tutan HashMap nesnesi input : OLD_REG_NO, NEW_REG_NO
	 * @return çıktı parametrelerini tutan HashMap nesnesi output : EXISTS
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_GET_INVESTOR_MERGE_REGISTRY)
	public SP getInvMergeRegistry(SP spin) throws KSPException {
		Session session = null;
		SP sp = new SP();
		boolean exists = false;
		try {
			String oldRegNo = spin.existsKey("OLD_REG_NO") ? spin.getAsString("OLD_REG_NO") : "";
			String newRegNo = spin.existsKey("NEW_REG_NO") ? spin.getAsString("NEW_REG_NO") : "";
			session = HibernateUtil.getSession();
			String sql = "select imr from InvMergeRegistry imr where " +
					"imr.opStat = :opStat ";
			if (!"".equals(oldRegNo)) {
				sql += "and imr.oldInvestor.registryNo = :oldRegNo ";
			}

			if (!"".equals(newRegNo)) {
				sql += "and imr.newInvestor.registryNo = :newRegNo ";
			}

			Query<?> query = session.createQuery(sql);
			query.setParameter("opStat", SICIL_BIRLESTIRME_GIRIS);
			if (!"".equals(oldRegNo)) {
				query.setParameter("oldRegNo", Integer.parseInt(oldRegNo));
			}
			if (!"".equals(newRegNo)) {
				query.setParameter("newRegNo", Integer.parseInt(newRegNo));
			}

			List list = query.list();
			InvMergeRegistry inv = null;
			if (list.size() > 0) {
				exists = true;
			}

			if (spin.existsKey("MAX_RESULT_COUNT") && list.size() > 0) {
				inv = (InvMergeRegistry) list.get(0);
				sp.put("OLD_REG_NO", inv.getOldInvestor().getRegistryNo());
				sp.put("OLD_IDENTITY_TYPE", inv.getOldInvestor().getGercekTuzel());
				sp.put("OLD_NATIONALITY", inv.getOldInvestor().getForeignFlg());
				sp.put("OLD_FIRST_NAME", inv.getOldInvestor().getFirstName());
				sp.put("OLD_LAST_NAME", inv.getOldInvestor().getLastName());
				sp.put("OLD_TITLE", inv.getOldInvestor().getTitle());
				sp.put("OLD_TAX_NO", inv.getOldInvestor().getTaxNo());
				sp.put("OLD_EX_TAX_NO", inv.getOldInvestor().getOldTaxNo());
				sp.put("OLD_MERNIS", inv.getOldInvestor().getMernis());
				sp.put("OLD_FATHER_NAME", inv.getOldInvestor().getFatherName());
				sp.put("OLD_MOTHER_NAME", inv.getOldInvestor().getMotherName());
				sp.put("OLD_BIRTH_DATE", inv.getOldInvestor().getBirthDate());
				sp.put("OLD_BIRTH_PLACE", inv.getOldInvestor().getBirthPlace());
				sp.put("OLD_TAX_DEPT", inv.getOldInvestor().getTaxDept());

				sp.put("NEW_TAX_DEPT", inv.getNewInvestor().getTaxDept());
				sp.put("NEW_REG_NO", inv.getNewInvestor().getRegistryNo());
				sp.put("NEW_NATIONALITY", inv.getNewInvestor().getForeignFlg());
				sp.put("NEW_IDENTITY_TYPE", inv.getNewInvestor().getGercekTuzel());
				sp.put("NEW_FIRST_NAME", inv.getNewInvestor().getFirstName());
				sp.put("NEW_LAST_NAME", inv.getNewInvestor().getLastName());
				sp.put("NEW_TITLE", inv.getNewInvestor().getTitle());
				sp.put("NEW_TAX_NO", inv.getNewInvestor().getTaxNo());
				sp.put("NEW_EX_TAX_NO", inv.getNewInvestor().getOldTaxNo());
				sp.put("NEW_MERNIS", inv.getNewInvestor().getMernis());
				sp.put("NEW_FATHER_NAME", inv.getNewInvestor().getFatherName());
				sp.put("NEW_MOTHER_NAME", inv.getNewInvestor().getMotherName());
				sp.put("NEW_BIRTH_DATE", inv.getNewInvestor().getBirthDate());
				sp.put("NEW_BIRTH_PLACE", inv.getNewInvestor().getBirthPlace());
				sp.put("HACIZ_KONTROL", inv.getNoDistressControl());
				sp.put("ISLEM_YASAGI_KONTROL", inv.getNoExchangeBanControl());
				sp.put("KIMLIK_TIPI_KONTROL", inv.getNoIdentityTypeControl());
			}
			else
				for (int i = 0; i < list.size(); i++) {
					inv = (InvMergeRegistry) list.get(i);
					sp.put("TABLE", i, "ORDER_INDEX", i + 1);
					sp.put("TABLE", i, "OLD_REG_NO", inv.getOldInvestor().getRegistryNo());
					sp.put("TABLE", i, "OLD_NATIONALITY", inv.getOldInvestor().getForeignFlg());
					sp.put("TABLE", i, "OLD_IDENTITY_TYPE", inv.getOldInvestor().getGercekTuzel());
					sp.put("TABLE", i, "OLD_FIRST_NAME", inv.getOldInvestor().getFirstName());
					sp.put("TABLE", i, "OLD_LAST_NAME", inv.getOldInvestor().getLastName());
					sp.put("TABLE", i, "OLD_TITLE", inv.getOldInvestor().getTitle());
					sp.put("TABLE", i, "OLD_TAX_NO", inv.getOldInvestor().getTaxNo());
					sp.put("TABLE", i, "OLD_MERNIS", inv.getOldInvestor().getMernis());
					sp.put("TABLE", i, "OLD_FATHER_NAME", inv.getOldInvestor().getFatherName());
					sp.put("TABLE", i, "OLD_MOTHER_NAME", inv.getOldInvestor().getMotherName());
					sp.put("TABLE", i, "OLD_BIRTH_DATE", inv.getOldInvestor().getBirthDate());
					sp.put("TABLE", i, "OLD_BIRTH_PLACE", inv.getOldInvestor().getBirthPlace());
					sp.put("TABLE", i, "OLD_TAX_DEPT", inv.getOldInvestor().getTaxDept());
					sp.put("TABLE", i, "NEW_REG_NO", inv.getNewInvestor().getRegistryNo());
					sp.put("TABLE", i, "NEW_NATIONALITY", inv.getNewInvestor().getForeignFlg());
					sp.put("TABLE", i, "NEW_IDENTITY_TYPE", inv.getNewInvestor().getGercekTuzel());
					sp.put("TABLE", i, "NEW_FIRST_NAME", inv.getNewInvestor().getFirstName());
					sp.put("TABLE", i, "NEW_LAST_NAME", inv.getNewInvestor().getLastName());
					sp.put("TABLE", i, "NEW_TITLE", inv.getNewInvestor().getTitle());
					sp.put("TABLE", i, "NEW_TAX_NO", inv.getNewInvestor().getTaxNo());
					sp.put("TABLE", i, "NEW_MERNIS", inv.getNewInvestor().getMernis());
					sp.put("TABLE", i, "NEW_FATHER_NAME", inv.getNewInvestor().getFatherName());
					sp.put("TABLE", i, "NEW_MOTHER_NAME", inv.getNewInvestor().getMotherName());
					sp.put("TABLE", i, "NEW_BIRTH_DATE", inv.getNewInvestor().getBirthDate());
					sp.put("TABLE", i, "NEW_BIRTH_PLACE", inv.getNewInvestor().getBirthPlace());
					sp.put("TABLE", i, "NEW_TAX_DEPT", inv.getNewInvestor().getTaxDept());
					sp.put("TABLE", i, "HACIZ_KONTROL", inv.getNoDistressControl());
					sp.put("TABLE", i, "ISLEM_YASAGI_KONTROL", inv.getNoExchangeBanControl());
					sp.put("TABLE", i, "KIMLIK_TIPI_KONTROL", inv.getNoIdentityTypeControl());
				}

			sp.put("EXISTS", exists);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return sp;
	}

	/**
	 * ACCOUNT_NEW_INVESTOR_MERGE_REGISTRY
	 * 
	 * @param spBag girdi parametrelerini tutan HashMap nesnesi input : OLD_REG_NO,NEW_REG_NO
	 * @return çıktı parametrelerini tutan HashMap nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_NEW_INVESTOR_MERGE_REGISTRY)
	public SP saveInvMergeRegistry(SP spin) throws KSPException {
		Session session = null;
		InvMergeRegistry invMergeRegistry = null;
		String msgOID = spin.getAsString("MESSAGE_OID");
		String seqNo = (spin.existsKey("ORDER_INDEX")) ? spin.getAsString("ORDER_INDEX") : "1";
		String sendRef = "";
		String sendMember = "";
		String purpose = "";
		try {
			session = HibernateUtil.getSession();
			invMergeRegistry = new InvMergeRegistry();
			String oldRegNo = spin.getAsString("OLD_REG_NO");
			String newRegNo = spin.getAsString("NEW_REG_NO");
			boolean hacizKontrolYapilmasin = spin.getAsString("HACIZ_KONTROL").equals("0") ? false : true;
			boolean islemYasagiKontrolYapilmasin = spin.getAsString("ISLEM_YASAGI_KONTROL").equals("0") ? false : true;
			boolean kimlikTipiKontrolYapilmasin = spin.getAsString("KIMLIK_TIPI_KONTROL").equals("0") ? false : true;

			sendRef = spin.getAsString("SENDER_REFERENCE");
			sendMember = spin.getAsString("SENDER_MEMBER");
			purpose = spin.getAsString("PURPOSE");

			SP spService = new SP();
			spService.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
			spService.put("USER_CODE", spin.getAsString("SENDER"));
			SP spOut = ServiceExecuter.execute(spService);
			String mbrUserOid = spOut.getAsString("USER_OID");

			if (null != oldRegNo && oldRegNo.equals(newRegNo)) {
				throw new KSPException(Y300_errorCode, "Eski ve yeni sicil aynı olmamalıdır");
			}

			Investor oldInvestor = getInvestorByRegNo(oldRegNo);
			if (null == oldInvestor)
				throw new KSPException(Y123_errorCode, "Sicil Numarası yatırımcı listesinde tanımlı olmalıdır");
			Investor newInvestor = getInvestorByRegNo(newRegNo);
			if (null == newInvestor)
				throw new KSPException(Y123_errorCode, "Sicil Numarası yatırımcı listesinde tanımlı olmalıdır");

			if (!kimlikTipiKontrolYapilmasin && (!oldInvestor.getGercekTuzel().equals(newInvestor.getGercekTuzel()) || !oldInvestor.getForeignFlg().equals(newInvestor.getForeignFlg())))
				throw new KSPException(Y312_errorCode, "Eski ve Yeni sicilin Uyruk ve Kimlik tipi aynı olmalıdır.");

			// Eski ve Yeni sicil için GR durumunda kayıt olmamalıdır.
			checkY222(oldInvestor.getObjid(), newInvestor.getObjid());

			List list = AccountUtil.getTempInvestorsByRegNo(oldInvestor.getRegistryNo());
			if (list.size() > 0) {
				throw new KSPException(TM477_errorCode, "Eski sicille ilgili temp_investors listesinde record_status= 'A' olan kayıt olmamalıdır.");
			}

			SP spBankruptUpdate = AccountUtil.call_SERVICE_IF_BANKRUPT_UPDATE_REGNO(oldInvestor.getObjid(), newInvestor.getObjid(), false);
			if (spBankruptUpdate.existsKey("EXIST") && spBankruptUpdate.get("EXIST").toBoolean()) {
				throw new KSPException(TM476_errorCode, "Eski veya yeni sicil için iflas(Op_stat= GN,ON,GR) kaydı bulunmamalıdır");
			}

			SP spBPUpdate = AccountUtil.call_BP_UPDATE_REGISTRY_NO_OID_GET_OBJID(oldInvestor.getObjid(), newInvestor.getObjid(), false);
			if (spBPUpdate.existsKey("EXIST") && spBPUpdate.get("EXIST").toBoolean()) {
				throw new KSPException(TM478_errorCode, "Eski sicille ilgili giriş durumunda bilinmeyen pay dönüşüm kaydı olmamalıdır");
			}

			if (!islemYasagiKontrolYapilmasin)
				if (INVESTOR_BANNED.equals(oldInvestor.getInvStat()) ||
						INVESTOR_BANNED.equals(newInvestor.getInvStat()) || AccountUtil.isRegisterBanned(oldInvestor.getObjid()) || AccountUtil.isRegisterBanned(newInvestor.getObjid())) {
					throw new KSPException(TM479_errorCode, "Eski veya yeni sicille ilgili işlem yasağı kaydı olmamalıdır");
				}

			if (!hacizKontrolYapilmasin) {
				SP spHCUpdate = AccountUtil.call_HC_UPDATE_REGISTRY_NO_OID(oldInvestor.getObjid(), newInvestor.getObjid(), false);
				if (spHCUpdate.existsKey("EXIST") && spHCUpdate.get("EXIST").toBoolean()) {
					throw new KSPException(TM480_errorCode, "Eski sicille ilgili giriş durumunda bilinmeyen pay dönüşüm kaydı olmamalıdır");
				}
			}

			if (AccountUtil.isMusterekHesapExist(oldInvestor.getObjid(), newInvestor.getObjid()))
				throw new KSPException(ErrorConstants.TM679_errorCode, "Eski ve yeni sicilin birbiri ile ortak hesabı bulunmamalıdır.");

			invMergeRegistry.setOldInvestor(oldInvestor);
			invMergeRegistry.setNewInvestor(newInvestor);
			invMergeRegistry.setNoDistressControl(spin.getAsString("HACIZ_KONTROL"));
			invMergeRegistry.setNoExchangeBanControl(spin.getAsString("ISLEM_YASAGI_KONTROL"));
			invMergeRegistry.setNoIdentityTypeControl(spin.getAsString("KIMLIK_TIPI_KONTROL"));
			invMergeRegistry.setOpStat(SICIL_BIRLESTIRME_GIRIS);
			invMergeRegistry.setMbrUserOid(mbrUserOid);
			session.save(invMergeRegistry);
			session.flush();

			if (spin.existsKey("FROM_CSV")) {
				String mbrID = spin.get("SENDER_MEMBER").toString();
				String userCode = spin.get("SENDER").toString();
				SP authBag = AccountUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(userCode, mbrID, KSPConstants.HESAP,
						AccountConstants.PURPOSE_CONFIRM_MERGE_REGISTRY);
				if (!authBag.isEmpty()) {
					spin.setServiceName(MksServiceEnum.ACCOUNT_CONFIRM_INVESTOR_MERGE_REGISTRIES);
					ServiceExecuter.execute(spin);
				}
				String csvRow = spin.getAsString("CSV_ROW");
				MessageDetailUtil.createMessageDetailWithNewTrx(msgOID, seqNo, csvRow, null);
			}

		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, msgOID + "/" + seqNo + " : Hata alindi", e);

			if (spin.existsKey("FROM_CSV")) {
				String csvRow = spin.getAsString("CSV_ROW");
				MessageDetailUtil.createMessageDetailWithNewTrx(msgOID, seqNo, csvRow, new KSPException(e));
				AccountUtil.makeNotification(new KSPException(e).getCode(), seqNo, msgOID, purpose, sendRef, sendMember, spin, true);
			}
			ExceptionHandler.throwException(e);
		}

		return null;
	}

	/**
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.ACCOUNT_CONFIRM_INVESTOR_MERGE_REGISTRIES)
	public SP confirmInvMergeRegistryNew(SP spin) throws KSPException {
		
		Iterator<Address> oldAddresses = null;
		Iterator<ProxyEntry> itProxyEntries = null;
		Iterator<AccStatNotif> itAccStatNotif = null;
		Iterator<InvestorUpdate> itInvestorUpdate = null;
		Iterator<ExemptInvestor> itExemptInvestor = null;
		Iterator<InvestorMkkUpdate> itInvMKKUpdate = null;
		Iterator<InvRegPasswdReq> itInvReqPasswdReq = null;
		Iterator<AccountIdentity> itAccountIdentities = null;
		Iterator<DeletedAccountsInvestors> delAccIterator = null;

		try {
			String msgOID = spin.getAsString("MESSAGE_OID");
			BigDecimal msgSeqNo = new BigDecimal("1");
			String sendMember = spin.getAsString("SENDER_MEMBER");
			String oldRegNo = spin.getAsString("OLD_REG_NO");
			String newRegNo = spin.getAsString("NEW_REG_NO");
			boolean hacizKontrolYapilmasin = spin.getAsString("HACIZ_KONTROL").equals("0") ? false : true;
			boolean islemYasagiKontrolYapilmasin = spin.getAsString("ISLEM_YASAGI_KONTROL").equals("0") ? false : true;
			boolean fromTH41 = spin.existsKey("FROM_TH41") ? (spin.getAsString("FROM_TH41").equals("0") ? false : true) : false;

			Session session = HibernateUtil.getSession();
			InvMergeRegistry invMergeRegistry = AccountUtil.getInvMergeRegistry(oldRegNo, newRegNo);
			if (null == invMergeRegistry) {
				throw new KSPException(Y223_errorCode, "Sicil Birleştirme logunda onaylanacak kaydın durum kodu GR olmalıdır.");
			}

			Investor oldInvestor = invMergeRegistry.getOldInvestor();
			Investor newInvestor = invMergeRegistry.getNewInvestor();

			List list = AccountUtil.getTempInvestorsByRegNo(oldInvestor.getRegistryNo());
			if (list.size() > 0) {
				throw new KSPException(TM477_errorCode, "Eski sicille ilgili temp_investors listesinde record_status= 'A' olan kayıt olmamalıdır.");
			}

			SP spBankruptUpdate = AccountUtil.call_SERVICE_IF_BANKRUPT_UPDATE_REGNO(oldInvestor.getObjid(), newInvestor.getObjid(), true);
			if (spBankruptUpdate.existsKey("EXIST") && spBankruptUpdate.get("EXIST").toBoolean()) {
				throw new KSPException(TM476_errorCode, "Eski veya yeni sicil için iflas(Op_stat= GN,ON,GR) kaydı bulunmamalıdır");
			}

			SP insiderSP = new SP();
			insiderSP.setServiceName(MksServiceEnum.INSIDER_UPDATE_REGISTRY_OID);
			ServiceExecuter.execute(insiderSP.put("REGISTRY_OID", oldInvestor.getObjid()).put("NEW_REGISTRY_OID", newInvestor.getObjid()).put("MESSAGE_OID", msgOID));

			SP spBPUpdate = AccountUtil.call_BP_UPDATE_REGISTRY_NO_OID_GET_OBJID(oldInvestor.getObjid(), newInvestor.getObjid(), true);
			if (spBPUpdate.existsKey("EXIST") && spBPUpdate.get("EXIST").toBoolean()) {
				throw new KSPException(TM478_errorCode, "Eski sicille ilgili giriş durumunda bilinmeyen pay dönüşüm kaydı olmamalıdır");
			}

			if (!islemYasagiKontrolYapilmasin)
				if (INVESTOR_BANNED.equals(oldInvestor.getInvStat()) ||
				        INVESTOR_BANNED.equals(newInvestor.getInvStat()) || AccountUtil.isRegisterBanned(oldInvestor.getObjid()) || AccountUtil.isRegisterBanned(newInvestor.getObjid())) {
					throw new KSPException(TM479_errorCode, "Eski veya yeni sicille ilgili işlem yasağı kaydı olmamalıdır");
				}

			SP spHCUpdate = AccountUtil.call_HC_UPDATE_REGISTRY_NO_OID(oldInvestor.getObjid(), newInvestor.getObjid(), true);
			if (!hacizKontrolYapilmasin) {
				if (spHCUpdate.existsKey("EXIST") && spHCUpdate.get("EXIST").toBoolean()) {
					throw new KSPException(TM480_errorCode, "Eski ve yeni sicille ilgili haciz kaydı olmamalıdır");
				}
			}

			if (AccountUtil.isMusterekHesapExist(oldInvestor.getObjid(), newInvestor.getObjid()))
				throw new KSPException(ErrorConstants.TM679_errorCode, "Eski ve yeni sicilin birbiri ile ortak hesabı bulunmamalıdır.");

			BigDecimal orderNo = new BigDecimal(AccountUtil.generateOrderNo());

			SP addressSP = new SP();
			addressSP.put("INV_OID", newInvestor.getObjid());
			addressSP.setServiceName(MksServiceEnum.ACCOUNT_GET_ADDRESS_OF_INVESTOR);
			addressSP = ServiceExecuter.execute(addressSP);

			String addressTxt = "";

			if (addressSP.existsAndNotBlank("ADDRESS1"))
				addressTxt = addressSP.getAsString("ADDRESS1");
			if (addressSP.existsAndNotBlank("ADDRESS2"))
				addressTxt += addressSP.getAsString("ADDRESS2");
			if (addressSP.existsAndNotBlank("ADDRESS3"))
				addressTxt += addressSP.getAsString("ADDRESS3");

			PrintMergeRegistry printMergeRegistry = new PrintMergeRegistry();
			printMergeRegistry.setOrderNo(orderNo);
			printMergeRegistry.setOldRegNo(new BigDecimal(oldInvestor.getRegistryNo()));
			printMergeRegistry.setNewRegNo(new BigDecimal(newInvestor.getRegistryNo()));
			printMergeRegistry.setMbrUserCodeOid(invMergeRegistry.getMbrUserOid());
			printMergeRegistry.setReqDate(new MKKDateTime(true).toString());
			printMergeRegistry.setReqTime(new MKKDateTime(false).toTimeString(":"));
			printMergeRegistry.setPrintStat(AccountConstants.STAT_HAYIR);
			printMergeRegistry.setArrivalStat(AccountConstants.STAT_BILINMIYOR);
			if (addressSP.existsAndNotBlank("COUNTY_CODE_OID"))
				printMergeRegistry.setCountyCodeOid(addressSP.getAsString("COUNTY_CODE_OID"));
			printMergeRegistry.setAddress(addressTxt);

			session.save(printMergeRegistry);
			session.flush();

			SP spService = new SP();
			spService.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
			spService.put("USER_CODE", spin.getAsString("SENDER"));
			SP spOut = ServiceExecuter.execute(spService);
			String appMbrUserOid = spOut.getAsString("USER_OID");
			String entMbrUserOid = invMergeRegistry.getMbrUserOid();
			invMergeRegistry.setMbrUserOid(appMbrUserOid);
			invMergeRegistry.setOpStat(SICIL_BIRLESTIRME_ONAY);

			boolean isAccInMbrTitleChanged = false;
			String accInMbrTitle = "";
			String accInMbrTitleOldInv = "";
			if ((oldInvestor.getFirstName() != null && !oldInvestor.getFirstName().equals(newInvestor.getFirstName())) ||
			        (oldInvestor.getLastName() != null && !oldInvestor.getLastName().equals(newInvestor.getLastName())) ||
			        (oldInvestor.getTitle() != null && !oldInvestor.getTitle().equals(newInvestor.getTitle()))) {
				isAccInMbrTitleChanged = true;
				if (null != newInvestor.getTitle()) {
					accInMbrTitle = newInvestor.getTitle();
				}
				else {
					accInMbrTitle = (null != newInvestor.getFirstName() ? newInvestor.getFirstName() : "") + " "
					        + (null != newInvestor.getLastName() ? newInvestor.getLastName() : "");
				}
				if (null != oldInvestor.getTitle()) {
					accInMbrTitleOldInv = oldInvestor.getTitle();
				}
				else {
					accInMbrTitleOldInv = (null != oldInvestor.getFirstName() ? oldInvestor.getFirstName() : "") + " "
					        + (null != oldInvestor.getLastName() ? oldInvestor.getLastName() : "");
				}
			}
			spin.put("NEW_INVESTOR_TITLE", accInMbrTitle);
			spin.put("OLD_INVESTOR_TITLE", accInMbrTitleOldInv);

			InvLogOperation oldLogOp = null;

			if (!spin.existsKey("FROM_CSV"))
				oldLogOp = AccountUtil.getInvLogOperation(AccountConstants.INV_LOG_OP_TH56_OLD_INVESTOR);
			else
				oldLogOp = AccountUtil.getInvLogOperation(AccountConstants.INV_LOG_OP_TH56_CSV_OLD_INVESTOR);
			InvLogOperation newLogOp = null;
			if (!spin.existsKey("FROM_CSV"))
				newLogOp = AccountUtil.getInvLogOperation(AccountConstants.INV_LOG_OP_TH56_NEW_INVESTOR);
			else
				newLogOp = AccountUtil.getInvLogOperation(AccountConstants.INV_LOG_OP_TH56_CSV_NEW_INVESTOR);

			if (null != oldInvestor.getOldTaxNo() && !"".equals(oldInvestor.getOldTaxNo())) {
				if (null == newInvestor.getOldTaxNo() || "".equals(newInvestor.getOldTaxNo())) {
					newInvestor.setOldTaxNo(oldInvestor.getOldTaxNo());
					InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_OLD_TAX_NO);
					AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, newInvestor, null, updatedFieldRegNo, null,
					        oldInvestor.getOldTaxNo(), newLogOp);
				}
			}

			Set<AccountIdentity> accIdSet = oldInvestor.getAccountIdentities();
			itAccountIdentities = accIdSet.iterator();
			boolean jointAdded = false;
			String csdAccIdOid = "";
			Account vobAccount = null;
			BigDecimal partnerPcpVob = null;
			AccountIdentity accountIdentity;
			while (itAccountIdentities.hasNext()) {
				accountIdentity = itAccountIdentities.next();

				csdAccIdOid = accountIdentity.getAccount().getObjid();
				if (accountIdentity.getAccount().getVob() != null && !accountIdentity.getAccount().getVob().equals(HAYIR)) {
					vobAccount = accountIdentity.getAccount();
					partnerPcpVob = accountIdentity.getPartnerPct();
				}

				AccountUpdate au = new AccountUpdate();
				au.setMbrUserOid(appMbrUserOid);
				au.setMsgIdOid(msgOID);
				au.setUpdatedMemberByMbrIdOid(AccountUtil.getMember(sendMember));
				AccountLogOperation logOp = null;
				if (spin.existsKey("FROM_CSV"))
					logOp = AccountUtil.getAccLogOperation(AccountConstants.ACC_LOG_OP_TH56_CSV);
				else
					logOp = AccountUtil.getAccLogOperation(AccountConstants.ACC_LOG_OP_TH56);

				au.setOperation(logOp);
				au.setAccInMbr(accountIdentity.getAccount().getAccsInMbrs());
				au.setOldInvestor(oldInvestor);
				au.setNewInvestor(newInvestor);
				session.save(au);

				accountIdentity.setInvestor(newInvestor);
				session.update(accountIdentity);
				saveInvMergeUpdate(invMergeRegistry, "ACCOUNT_IDENTITIES", accountIdentity.getObjid());
				if (isAccInMbrTitleChanged) {
					Account acc = accountIdentity.getAccount();
					if (MUSTEREK_HESAP.equals(acc.getJointAcc()) && !jointAdded) {
						accInMbrTitle += " (müsterek)";
						jointAdded = true;
					}
					if (acc.getAccsInMbrs() != null) {
						AccsInMbr aim = acc.getAccsInMbrs();
						if (accInMbrTitle.length() > 100) {
							accInMbrTitle = accInMbrTitle.substring(0, 100);
						}

						aim.setTitle(accInMbrTitle);
						session.update(aim);
						saveInvMergeUpdate(invMergeRegistry, "ACCS_IN_MBRS", aim.getObjid());
					}
				}
			}

			Query<AccStatNotif> queryAccStatNotifs = session.createQuery("select accStat from AccStatNotif as accStat where accStat.investor.objid = :regNoOid ");
			queryAccStatNotifs.setParameter("regNoOid", oldInvestor.getObjid());
			itAccStatNotif = queryAccStatNotifs.iterate();
			while (itAccStatNotif.hasNext()) {
				AccStatNotif accStatNotif = (AccStatNotif) itAccStatNotif.next();
				accStatNotif.setInvestor(newInvestor);
				session.update(accStatNotif);
				saveInvMergeUpdate(invMergeRegistry, "ACC_STAT_NOTIFS", accStatNotif.getObjid());
			}

			session.flush();

			SP autoBlockages = AccountUtil.call_YB_AB_UPDATE_REGISTRY_NO_OID_GET_OBJID(oldInvestor.getObjid(), newInvestor.getObjid());
			for (int i = 0; i < autoBlockages.getSize("TABLE"); i++) {
				saveInvMergeUpdate(invMergeRegistry, "AUTO_BLOCKAGES", autoBlockages.getAsString("TABLE", i, "AB_OBJID"));
			}

			SP spInvRegLoginLogs = AccountUtil.call_ACCESS_CONTROL_MERGE_INVESTOR_LOGIN_LOGS(oldInvestor.getObjid(), newInvestor.getObjid());
			for (int i = 0; i < spInvRegLoginLogs.getSize("TABLE"); i++) {
				saveInvMergeUpdate(invMergeRegistry, "INVESTOR_LOGIN_LOGS", spInvRegLoginLogs.getAsString("TABLE", i, "LOGIN_LOG_OBJID"));
			}

			SP spJointDecEntries = AccountUtil.call_UPDATE_JOINT_DEC_ENT_REG_NO_OID(oldInvestor.getObjid(), newInvestor.getObjid());
			for (int i = 0; i < spJointDecEntries.getSize("TABLE"); i++) {
				saveInvMergeUpdate(invMergeRegistry, "JOINT_DECLARATION_ENTRIES", spJointDecEntries.getAsString("TABLE", i, "WA_OBJID"));
			}

			SP spJointDec = AccountUtil.call_UPDATE_JOINT_DEC_REG_NO_OID(oldInvestor.getObjid(), newInvestor.getObjid());
			for (int i = 0; i < spJointDec.getSize("TABLE"); i++) {
				saveInvMergeUpdate(invMergeRegistry, "JOINT_DECLARATIONS", spJointDec.getAsString("TABLE", i, "WA_OBJID"));
			}

			oldInvestor.setRecordStatus(STATUS_DELETED);
			session.update(oldInvestor);
			session.flush();

			/** Update NewAccountNotif records */
			Query gsiQuery = session.createQuery("select gsi from GrossSettlementInvestors as gsi where gsi.investor.objid = :regNoOid ");
			gsiQuery.setParameter("regNoOid", oldInvestor.getObjid());
			List<GrossSettlementInvestors> gsiList = gsiQuery.list();
			for (GrossSettlementInvestors gsi : gsiList) {
				gsi.setInvestor(newInvestor);
				session.update(gsi);
			}

			session.flush();

			/**
			 * Yerli gerçek yatırımcılar için yapılan işlemler
			 */
			if ((oldInvestor.getGercekTuzel().equals(KSPConstants.KIMLIK_GERCEK)
			        && oldInvestor.getForeignFlg().equals(KSPConstants.UYRUK_YERLI)) &&
			        (newInvestor.getGercekTuzel().equals(KSPConstants.KIMLIK_GERCEK)
			                && newInvestor.getForeignFlg().equals(KSPConstants.UYRUK_YERLI))) {
				if (newInvestor.getMernis() == null && oldInvestor.getMernis() != null) {
					newInvestor.setMernis(oldInvestor.getMernis());
					InvLogFieldMapping updatedFieldRegNo2 = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_MERNIS);
					AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, newInvestor, null, updatedFieldRegNo2, null,
					        oldInvestor.getMernis().toString(), newLogOp);
					InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_TAX_NO);
					AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, newInvestor, null, updatedFieldRegNo, newInvestor.getTaxNo(),
					        oldInvestor.getMernis().toString(), newLogOp);
					newInvestor.setTaxNo(oldInvestor.getMernis().toString());
				}
			}
			if ((oldInvestor.getGercekTuzel().equals(KSPConstants.KIMLIK_DIGER)
			        && oldInvestor.getForeignFlg().equals(KSPConstants.UYRUK_YERLI)) &&
			        (newInvestor.getGercekTuzel().equals(KSPConstants.KIMLIK_DIGER)
			                && newInvestor.getForeignFlg().equals(KSPConstants.UYRUK_YERLI))) {
				if ((StringUtils.isEmpty(newInvestor.getTaxNo())) && (StringUtils.isNotEmpty(oldInvestor.getTaxNo()))) {
					newInvestor.setTaxNo(oldInvestor.getTaxNo());
					InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_TAX_NO);
					AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, newInvestor, null, updatedFieldRegNo, null, oldInvestor.getTaxNo(),
					        newLogOp);
				}
			}
			if ((oldInvestor.getGercekTuzel().equals(KSPConstants.KIMLIK_FON)
			        && oldInvestor.getForeignFlg().equals(KSPConstants.UYRUK_YERLI)) &&
			        (newInvestor.getGercekTuzel().equals(KSPConstants.KIMLIK_FON)
			                && newInvestor.getForeignFlg().equals(KSPConstants.UYRUK_YERLI))) {
				if ((StringUtils.isEmpty(newInvestor.getTaxNo())) && (StringUtils.isNotEmpty(oldInvestor.getTaxNo()))) {
					newInvestor.setTaxNo(oldInvestor.getTaxNo());
					InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_TAX_NO);
					AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, newInvestor, null, updatedFieldRegNo, null, oldInvestor.getTaxNo(),
					        newLogOp);
				}
			}
			if ((oldInvestor.getGercekTuzel().equals(KSPConstants.KIMLIK_TUZEL)
			        && oldInvestor.getForeignFlg().equals(KSPConstants.UYRUK_YERLI)) &&
			        (newInvestor.getGercekTuzel().equals(KSPConstants.KIMLIK_TUZEL)
			                && newInvestor.getForeignFlg().equals(KSPConstants.UYRUK_YERLI))) {
				if ((StringUtils.isEmpty(newInvestor.getTaxNo())) && (StringUtils.isNotEmpty(oldInvestor.getTaxNo()))) {
					newInvestor.setTaxNo(oldInvestor.getTaxNo());
					InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_TAX_NO);
					AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, newInvestor, null, updatedFieldRegNo, null, oldInvestor.getTaxNo(),
					        newLogOp);
				}
			}
			if ((oldInvestor.getGercekTuzel().equals(KSPConstants.KIMLIK_YATORTK)
			        && oldInvestor.getForeignFlg().equals(KSPConstants.UYRUK_YERLI)) &&
			        (newInvestor.getGercekTuzel().equals(KSPConstants.KIMLIK_YATORTK)
			                && newInvestor.getForeignFlg().equals(KSPConstants.UYRUK_YERLI))) {
				if ((StringUtils.isEmpty(newInvestor.getTaxNo())) && (StringUtils.isNotEmpty(oldInvestor.getTaxNo()))) {
					newInvestor.setTaxNo(oldInvestor.getTaxNo());
					InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_TAX_NO);
					AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, newInvestor, null, updatedFieldRegNo, null, oldInvestor.getTaxNo(),
					        newLogOp);
				}
			}

			/**
			 * Yabancı gerçek yatırımcılar için yapılan işlemler
			 */
			if ((oldInvestor.getGercekTuzel().equals(KSPConstants.KIMLIK_GERCEK)
			        && oldInvestor.getForeignFlg().equals(KSPConstants.UYRUK_YABANCI)) &&
			        (newInvestor.getGercekTuzel().equals(KSPConstants.KIMLIK_GERCEK)
			                && newInvestor.getForeignFlg().equals(KSPConstants.UYRUK_YABANCI))) {
				if (newInvestor.getMernis() == null && oldInvestor.getMernis() != null) {
					newInvestor.setMernis(oldInvestor.getMernis());
					InvLogFieldMapping updatedFieldRegNo2 = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_MERNIS);
					AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, newInvestor, null, updatedFieldRegNo2, null,
					        oldInvestor.getMernis().toString(), newLogOp);
					if (StringUtils.isNotEmpty(newInvestor.getTaxNo())) {
						if (newInvestor.getTaxNo().length() < 11) {
							InvLogFieldMapping updatedFieldRegNo3 = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_OLD_TAX_NO);
							AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, newInvestor, null, updatedFieldRegNo3,
							        newInvestor.getOldTaxNo(), newInvestor.getTaxNo(), newLogOp);
							newInvestor.setOldTaxNo(newInvestor.getTaxNo());
						}
					}
					InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_TAX_NO);
					AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, newInvestor, null, updatedFieldRegNo, newInvestor.getTaxNo(),
					        oldInvestor.getMernis().toString(), newLogOp);
					newInvestor.setTaxNo(oldInvestor.getMernis().toString());
				}
				if (newInvestor.getMernis() == null && oldInvestor.getMernis() == null) {
					if (StringUtils.isEmpty(newInvestor.getTaxNo()) && StringUtils.isNotEmpty(oldInvestor.getTaxNo())) {
						newInvestor.setTaxNo(oldInvestor.getTaxNo());
						InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_TAX_NO);
						AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, newInvestor, null, updatedFieldRegNo, null,
						        oldInvestor.getTaxNo(), newLogOp);
					}
				}
			}

			if ((oldInvestor.getGercekTuzel().equals(KSPConstants.KIMLIK_FON)
			        && oldInvestor.getForeignFlg().equals(KSPConstants.UYRUK_YABANCI)) &&
			        (newInvestor.getGercekTuzel().equals(KSPConstants.KIMLIK_FON)
			                && newInvestor.getForeignFlg().equals(KSPConstants.UYRUK_YABANCI))
			        || (oldInvestor.getGercekTuzel().equals(KSPConstants.KIMLIK_TUZEL)
			                && oldInvestor.getForeignFlg().equals(KSPConstants.UYRUK_YABANCI)) &&
			                (newInvestor.getGercekTuzel().equals(KSPConstants.KIMLIK_TUZEL)
			                        && newInvestor.getForeignFlg().equals(KSPConstants.UYRUK_YABANCI))
			        || (oldInvestor.getGercekTuzel().equals(KSPConstants.KIMLIK_YATORTK)
			                && oldInvestor.getForeignFlg().equals(KSPConstants.UYRUK_YABANCI)) &&
			                (newInvestor.getGercekTuzel().equals(KSPConstants.KIMLIK_YATORTK)
			                        && newInvestor.getForeignFlg().equals(KSPConstants.UYRUK_YABANCI))
			        || (oldInvestor.getGercekTuzel().equals(KSPConstants.KIMLIK_DIGER)
			                && oldInvestor.getForeignFlg().equals(KSPConstants.UYRUK_YABANCI)) &&
			                (newInvestor.getGercekTuzel().equals(KSPConstants.KIMLIK_DIGER)
			                        && newInvestor.getForeignFlg().equals(KSPConstants.UYRUK_YABANCI))) {
				if (newInvestor.getMernis() == null && oldInvestor.getMernis() != null) {
					if (StringUtils.isNotEmpty(newInvestor.getTaxNo())) {
						if (newInvestor.getTaxNo().length() < 11) {
							InvLogFieldMapping updatedFieldRegNo3 = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_OLD_TAX_NO);
							AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, newInvestor, null, updatedFieldRegNo3,
							        newInvestor.getOldTaxNo(), newInvestor.getTaxNo(), newLogOp);
							newInvestor.setOldTaxNo(newInvestor.getTaxNo());
						}
					}
					InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_TAX_NO);
					AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, newInvestor, null, updatedFieldRegNo, newInvestor.getTaxNo(),
					        oldInvestor.getMernis().toString(), newLogOp);
					newInvestor.setTaxNo(oldInvestor.getMernis().toString());
				}

				if (newInvestor.getMernis() == null && oldInvestor.getMernis() == null) {
					if (StringUtils.isEmpty(newInvestor.getTaxNo()) && StringUtils.isNotEmpty(oldInvestor.getTaxNo())) {
						newInvestor.setTaxNo(oldInvestor.getTaxNo());
						InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_TAX_NO);
						AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, newInvestor, null, updatedFieldRegNo, null,
						        oldInvestor.getTaxNo(), newLogOp);
					}
				}
			}

			SP exchangeSP = new SP();
			exchangeSP.putAll(spin);
			SP spExchangeBans = AccountUtil.call_SERVICE_EXCHANGEBAN_UPDATE_REGISTRY_NO_OID(oldInvestor.getObjid(), oldInvestor.getRegistryNo(), oldInvestor.getFirstName(),
			        oldInvestor.getLastName(), oldInvestor.getMernis() == null ? "" : oldInvestor.getMernis().toString(), oldInvestor.getFatherName(),
			        oldInvestor.getMotherName(), oldInvestor.getBirthDate(), oldInvestor.getTitle(), oldInvestor.getTaxNo(),
			        newInvestor.getObjid(), newInvestor.getRegistryNo(), newInvestor.getFirstName(), newInvestor.getLastName(),
			        newInvestor.getMernis() == null ? "" : newInvestor.getMernis().toString(), newInvestor.getFatherName(), newInvestor.getMotherName(),
			        newInvestor.getBirthDate(), newInvestor.getTitle(), oldInvestor.getTaxNo(), "", exchangeSP, AccountConstants.PROCESS_MERGE);
			for (int i = 0; i < spExchangeBans.getSize("TABLE_EXCHANGE_BANS"); i++) {
				saveInvMergeUpdate(invMergeRegistry, "EXCHANGE_BANS", spExchangeBans.getAsString("TABLE_EXCHANGE_BANS", i, "OBJID"));
			}

			SP spNotifChoice = AccountUtil.call_SERVICE_NOTIFICATION_UPDATE_INV_NOTIF_CHOICE(oldInvestor.getObjid(), newInvestor.getObjid());
			for (int i = 0; i < spNotifChoice.getSize("TABLE"); i++) {
				saveInvMergeUpdate(invMergeRegistry, "INV_NOTIF_CHOICES", spNotifChoice.getAsString("TABLE", i, "OBJID"));
			}

			Query<InvRegPasswdReq> queryInvRegPasswdReqs = session.createQuery("select invReq from InvRegPasswdReq as invReq " +
			        "where invReq.RegistryNoOid.objid = :regNoOid " +
			        "and (not (invReq.OpStat = :opStat " +
			        "and invReq.PassPrintStat = :printStat) " +
			        "or (invReq.OpStat = :opStat2 " +
			        "and invReq.PassPrintStat = :printStat))");
			queryInvRegPasswdReqs.setParameter("regNoOid", oldInvestor.getObjid());
			queryInvRegPasswdReqs.setParameter("opStat", OP_STAT_AKTIF);
			queryInvRegPasswdReqs.setParameter("printStat", STAT_HAYIR);
			queryInvRegPasswdReqs.setParameter("opStat2", OP_STAT_PASIF);
			itInvReqPasswdReq = queryInvRegPasswdReqs.iterate();
			while (itInvReqPasswdReq.hasNext()) {
				InvRegPasswdReq invRegPasswdReq = itInvReqPasswdReq.next();
				invRegPasswdReq.setRegistryNoOid(newInvestor);
				session.update(invRegPasswdReq);

				saveInvMergeUpdate(invMergeRegistry, "INV_REG_PASSWD_REQ", invRegPasswdReq.getObjid());
			}

			session.flush();

			Query<InvestorUpdate> queryInvUpdate = session.createQuery("select inv from InvestorUpdate as inv where inv.regNoOid.objid = :regNoOid ");
			queryInvUpdate.setParameter("regNoOid", oldInvestor.getObjid());
			itInvestorUpdate = queryInvUpdate.iterate();
			while (itInvestorUpdate.hasNext()) {
				InvestorUpdate invUpdate = (InvestorUpdate) itInvestorUpdate.next();
				invUpdate.setRegNoOid(newInvestor);
				session.update(invUpdate);
				saveInvMergeUpdate(invMergeRegistry, "INVESTORS_UPDATE", invUpdate.getObjid());
			}

			session.flush();

			if (fromTH41) {
				String invUpOid = spin.getAsString("INV_UPDATE_OID");
				InvestorUpdate invUpdate = session.get(InvestorUpdate.class, invUpOid);
				invUpdate.setStatusCode("IP");
				invUpdate.setDescription("sicil birleştirme");
				invUpdate.setCancelMsgIdOid(msgOID);
				session.update(invUpdate);
			}

			session.flush();

			Query<InvestorMkkUpdate> queryInvMkkUpdate = session.createQuery("select inv from InvestorMkkUpdate as inv where inv.investor.objid = :regNoOid ");
			queryInvMkkUpdate.setParameter("regNoOid", oldInvestor.getObjid());
			itInvMKKUpdate = queryInvMkkUpdate.iterate();
			while (itInvMKKUpdate.hasNext()) {
				InvestorMkkUpdate invMkkUpdate = (InvestorMkkUpdate) itInvMKKUpdate.next();
				invMkkUpdate.setRecordStatus(STATUS_DELETED);
				session.update(invMkkUpdate);
				saveInvMergeUpdate(invMergeRegistry, "INVESTORS_MKK_UPDATE", invMkkUpdate.getObjid());
			}

			session.flush();			

			for (int i = 0; i < spBPUpdate.getSize("TABLE"); i++) {
				saveInvMergeUpdate(invMergeRegistry, "UNKNOWN_INV_SHARES", spBPUpdate.getAsString("TABLE", i, "OBJID"));
			}

			for (int i = 0; i < spHCUpdate.getSize("DIST_INFOS"); i++) {
				saveInvMergeUpdate(invMergeRegistry, "DIST_INFOS", spHCUpdate.getAsString("DIST_INFOS", i, "OBJID"));
			}

			for (int i = 0; i < spHCUpdate.getSize("DIST_LISTS"); i++) {
				saveInvMergeUpdate(invMergeRegistry, "DIST_LISTS", spHCUpdate.getAsString("DIST_LISTS", i, "OBJID"));
			}

			for (int i = 0; i < spHCUpdate.getSize("DIST_RMV_INFOS"); i++) {
				saveInvMergeUpdate(invMergeRegistry, "DIST_RMV_INFOS", spHCUpdate.getAsString("DIST_RMV_INFOS", i, "OBJID"));
			}

			SP spAddDefCodeTrans = AccountUtil.call_BP_ADDDEFCODETRANS_UPDATE_REGISTRY_NO_OID(oldInvestor.getObjid(), newInvestor.getObjid());
			for (int i = 0; i < spAddDefCodeTrans.getSize("TABLE"); i++) {
				saveInvMergeUpdate(invMergeRegistry, "ADD_DEF_CODE_TRANS", spAddDefCodeTrans.getAsString("TABLE", i, "OBJID"));
			}

			Query exInvQuery = session.createQuery("select exInv from ExemptInvestor exInv where exInv.regNoOid=:regNoOid");
			exInvQuery.setParameter("regNoOid", oldInvestor.getObjid());

			itExemptInvestor = exInvQuery.iterate();
			ExemptInvestor exInv = null;
			while (itExemptInvestor.hasNext()) {
				exInv = itExemptInvestor.next();
				exInv.setRegNoOid(newInvestor.getObjid());
				session.update(exInv);
				saveInvMergeUpdate(invMergeRegistry, "EXEMPT_INVESTORS", exInv.getObjid());
			}

			session.flush();

			for (int i = 0; i < spBankruptUpdate.getSize("TABLE"); i++) {
				saveInvMergeUpdate(invMergeRegistry, "BANKRUPTS", spBankruptUpdate.getAsString("TABLE", i, "OBJID"));
			}

			SP spInvestorPasswordInfos = AccountUtil.call_ACCESS_CONTROL_MERGE_INVESTOR_PASSWORD_INFO(oldInvestor.getObjid(), newInvestor.getObjid());
			if (spInvestorPasswordInfos.existsKey("INVESTOR_PASSWORD_INFO_OID"))
				saveInvMergeUpdate(invMergeRegistry, "INVESTOR_PASSWORD_INFOS", spInvestorPasswordInfos.getAsString("INVESTOR_PASSWORD_INFO_OID"));

			SP spInvestorPasswordInfoLogs = AccountUtil.call_ACCESS_CONTROL_MERGE_INVESTOR_PASSWORD_INFO_LOGS(oldInvestor.getObjid(), newInvestor.getObjid());
			for (int i = 0; i < spInvestorPasswordInfoLogs.getSize("TABLE"); i++)
				saveInvMergeUpdate(invMergeRegistry, "INVESTOR_PASSWORD_INFO_LOGS", spInvestorPasswordInfoLogs.getAsString("TABLE", i, "PASSWORD_LOG_OBJID"));

			// Adresi silmeden vob bildirimi yap
			if (vobAccount != null)
				vobMergeRegnoNotification(newInvestor, oldInvestor, vobAccount, partnerPcpVob, AccountConstants.VOB_MERGE_REGNO, msgOID, "", sendMember);

			// Vekalet kaydı güncelleme
			Query qquery = session.createQuery("select pe from Proxy p, ProxyEntry pe where p.registryNoOid = :registryNoOid and pe.proxy.objid = p.objid ");
			qquery.setParameter("registryNoOid", oldInvestor.getObjid());
			itProxyEntries = qquery.iterate();
			Proxy proxy = null;
			ProxyEntry proxyEntry = null;
			while (itProxyEntries.hasNext()) {
				proxyEntry = itProxyEntries.next();
				proxy = proxyEntry.getProxy();

				TH162.createProxyLog(AccountConstants.PROXY_LOG_REGISTRY_NO, String.valueOf(oldInvestor.getRegistryNo()),
				        String.valueOf(newInvestor.getRegistryNo()), "SB", msgOID, proxy.getCsdAccIdOid(), proxy.getMember().getObjid(),
				        newInvestor.getObjid(), proxy.getObjid(), false);

				proxy.setRegistryNoOid(newInvestor.getObjid());
				session.update(proxy);

				proxyEntry.setRegistryNoOid(newInvestor.getObjid());
				session.update(proxyEntry);
			}

			session.flush();			

			oldAddresses = oldInvestor.getAddress().iterator();
			while (oldAddresses.hasNext()) {
				Address address = oldAddresses.next();
				AccountUtil.createAddressesLogs("", address, msgOID, msgOID, csdAccIdOid, msgSeqNo, msgSeqNo);
				address.setRecordStatus(STATUS_DELETED);
				session.update(address);

				saveInvMergeUpdate(invMergeRegistry, "ADDRESSES", address.getObjid());
			}

			session.flush();

			String qStr = "select dai from DeletedAccountsInvestors dai where dai.investor.objid =:invOid";
			Query<DeletedAccountsInvestors> query = session.createQuery(qStr);
			query.setParameter("invOid", oldInvestor.getObjid());
			delAccIterator = query.iterate();
			while (delAccIterator.hasNext()) {
				DeletedAccountsInvestors delAccInv = delAccIterator.next();
				delAccInv.setInvestor(newInvestor);
				session.update(delAccInv);
			}

			session.update(invMergeRegistry);
			session.flush();

			updateTasfiyeForRegistryNoOid(oldInvestor.getObjid(), newInvestor.getObjid());

			InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_REGISTRY_NO);
			// old investor
			AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, oldInvestor, null, updatedFieldRegNo, oldRegNo, newRegNo, oldLogOp);
			// new investor
			AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, newInvestor, null, updatedFieldRegNo, oldRegNo, newRegNo, newLogOp);

			List<UpdatedField> updatedFieldList = findUpdatedFieldsOfInvestor(oldInvestor, newInvestor);
			for (int i = 0; i < updatedFieldList.size(); i++) {
				UpdatedField upField = updatedFieldList.get(i);
				AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, oldInvestor, null, upField.fieldMapping, upField.oldValue, upField.newValue, oldLogOp);
			}

			session.flush();

			AccountUtil.makeNotification(_0000_errorCode, "1", msgOID, spin.getAsString("PURPOSE"), spin.getAsString("SENDER_REFERENCE"), sendMember, spin, false);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(itAccStatNotif);
			HibernateUtil.closeIterator(itProxyEntries);
			HibernateUtil.closeIterator(itInvReqPasswdReq);
			HibernateUtil.closeIterator(itInvestorUpdate);
			HibernateUtil.closeIterator(itAccountIdentities);
			HibernateUtil.closeIterator(oldAddresses);
			HibernateUtil.closeIterator(delAccIterator);
			HibernateUtil.closeIterator(itExemptInvestor);
			HibernateUtil.closeIterator(itInvMKKUpdate);
		}

		return null;
	}

	public static void vobMergeRegnoNotification(Investor investor, Investor oldInvestor, Account acc, BigDecimal partnerPcpVob, String purpose,
			String messageOid, String senderRef, String senderMember) throws KSPException {
		try {
			SP notifSP = new SP();
			notifSP.put("VERSION", KSPConstants.VERSION);
			notifSP.put("ORN", oldInvestor.getRegistryNo());
			notifSP.put("RN", investor.getRegistryNo());
			notifSP.put("DF", investor.getForeignFlg());
			notifSP.put("PIT", investor.getGercekTuzel());
			notifSP.put("TT", investor.getTaxpayerType());
			notifSP.put("IS", investor.getInvStat());
			if (partnerPcpVob != null)
				notifSP.put("PR", partnerPcpVob);

			SP addressSP = new SP();
			addressSP.setServiceName(MksServiceEnum.ACCOUNT_GET_ADDRESS_OF_INVESTOR);
			addressSP.put("INV_OID", investor.getObjid());
			addressSP = ServiceExecuter.execute(addressSP);

			if (addressSP.existsKey("ADDRESS_TYPE") && StringUtils.isNotEmpty(addressSP.getAsString("ADDRESS_TYPE")))
				notifSP.put("AT", addressSP.getAsString("ADDRESS_TYPE"));
			if (addressSP.existsKey("ADDRESS1") && StringUtils.isNotEmpty(addressSP.getAsString("ADDRESS1")))
				notifSP.put("APO", addressSP.getAsString("ADDRESS1"));
			if (addressSP.existsKey("COUNTRY_CODE") && StringUtils.isNotEmpty(addressSP.getAsString("COUNTRY_CODE")))
				notifSP.put("CC", addressSP.getAsString("COUNTRY_CODE"));
			if (addressSP.existsKey("ADDRESS2") && StringUtils.isNotEmpty(addressSP.getAsString("ADDRESS2")))
				notifSP.put("APS", addressSP.getAsString("ADDRESS2"));
			if (addressSP.existsKey("ADDRESS3") && StringUtils.isNotEmpty(addressSP.getAsString("ADDRESS3")))
				notifSP.put("APT", addressSP.getAsString("ADDRESS3"));
			if (addressSP.existsKey("DISTRICT") && StringUtils.isNotEmpty(addressSP.getAsString("DISTRICT")))
				notifSP.put("D", addressSP.getAsString("DISTRICT"));
			if (addressSP.existsKey("TOWNSHIP") && StringUtils.isNotEmpty(addressSP.getAsString("TOWNSHIP")))
				notifSP.put("T", addressSP.getAsString("TOWNSHIP"));
			if (addressSP.existsKey("POSTAL_CODE") && StringUtils.isNotEmpty(addressSP.getAsString("POSTAL_CODE")))
				notifSP.put("PC", addressSP.getAsString("POSTAL_CODE"));
			if (addressSP.existsKey("STATE") && StringUtils.isNotEmpty(addressSP.getAsString("STATE")))
				notifSP.put("S", addressSP.getAsString("STATE"));
			if (addressSP.existsKey("TEL") && StringUtils.isNotEmpty(addressSP.getAsString("TEL")))
				notifSP.put("TN", addressSP.getAsString("TEL"));
			if (addressSP.existsKey("FAX") && StringUtils.isNotEmpty(addressSP.getAsString("FAX")))
				notifSP.put("FN", addressSP.getAsString("FAX"));
			if (addressSP.existsKey("MOBILE") && StringUtils.isNotEmpty(addressSP.getAsString("MOBILE")))
				notifSP.put("CTN", addressSP.getAsString("MOBILE"));
			if (addressSP.existsKey("EMAIL1") && StringUtils.isNotEmpty(addressSP.getAsString("EMAIL1")))
				notifSP.put("E1", addressSP.getAsString("EMAIL1"));
			if (addressSP.existsKey("EMAIL2") && StringUtils.isNotEmpty(addressSP.getAsString("EMAIL2")))
				notifSP.put("E2", addressSP.getAsString("EMAIL2"));
			if (addressSP.existsKey("EMAIL3") && StringUtils.isNotEmpty(addressSP.getAsString("EMAIL3")))
				notifSP.put("E3", addressSP.getAsString("EMAIL3"));
			if (addressSP.existsKey("CITY_CODE") && StringUtils.isNotEmpty(addressSP.getAsString("CITY_CODE"))) {
				notifSP.put("C", addressSP.getAsString("CITY_CODE").length() < 2 ? "0" + addressSP.getAsString("CITY_CODE")
						: addressSP.getAsString("CITY_CODE"));
			}
			if (addressSP.existsKey("CITY_NAME") && StringUtils.isNotEmpty(addressSP.getAsString("CITY_NAME")))
				notifSP.put("FC", addressSP.getAsString("CITY_NAME"));
			if (addressSP.existsKey("WARD") && StringUtils.isNotEmpty(addressSP.getAsString("WARD")))
				notifSP.put("W", addressSP.getAsString("WARD"));

			if (StringUtils.isNotEmpty(investor.getFirstName()))
				notifSP.put("N", investor.getFirstName());
			if (StringUtils.isNotEmpty(investor.getLastName()))
				notifSP.put("SN", investor.getLastName());
			if (StringUtils.isNotEmpty(investor.getFirstName()))
				notifSP.put("BD", investor.getBirthDate());
			if (investor.getMernis() != null && investor.getMernis().toString().length() == 11)
				notifSP.put("INo", investor.getMernis());
			if (StringUtils.isNotEmpty(investor.getTaxNo()))
				notifSP.put("TINo", investor.getTaxNo());
			if (StringUtils.isNotEmpty(investor.getBirthPlace()))
				notifSP.put("BP", investor.getBirthPlace());
			if (StringUtils.isNotEmpty(investor.getFatherName()))
				notifSP.put("FNa", investor.getFatherName());
			if (StringUtils.isNotEmpty(investor.getMotherName()))
				notifSP.put("MNa", investor.getMotherName());
			if (StringUtils.isNotEmpty(investor.getVolumeNo()))
				notifSP.put("VNo", investor.getVolumeNo());
			if (StringUtils.isNotEmpty(investor.getFamilyRowNo()))
				notifSP.put("FRNo", investor.getFamilyRowNo());
			if (StringUtils.isNotEmpty(investor.getRowNo()))
				notifSP.put("RNo", investor.getRowNo());
			if (StringUtils.isNotEmpty(investor.getNufKayitMahKoy()))
				notifSP.put("NKMK", investor.getNufKayitMahKoy());
			if (StringUtils.isNotEmpty(investor.getNufKayitIlce()))
				notifSP.put("NKic", investor.getNufKayitIlce());
			if (investor.getNufKayitIl() != 0)
				notifSP.put("NKil",
						investor.getNufKayitIl() < 10 ? "0" + String.valueOf(investor.getNufKayitIl()) : String.valueOf(investor.getNufKayitIl()));
			if (StringUtils.isNotEmpty(investor.getGender()))
				notifSP.put("G", investor.getGender());
			if (StringUtils.isNotEmpty(investor.getTitle()))
				notifSP.put("Title", investor.getTitle());
			if (StringUtils.isNotEmpty(investor.getTaxDept()))
				notifSP.put("TD", investor.getTaxDept());
			if (StringUtils.isNotEmpty(investor.getLei()))
				notifSP.put("SBIC", investor.getLei());
			if (investor.getCountry() != null)
				notifSP.put("CCC", investor.getCountry().getCountryCode());
			AccountUtil.makeNotification(_0000_errorCode, "1", messageOid, purpose, senderRef, senderMember, notifSP, false);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
	}

	/**
	 * ACCOUNT_CANCEL_INVESTOR_MERGE_REGISTRY
	 * 
	 * @param spBag girdi parametrelerini tutan HashMap nesnesi input : OLD_REG_NO,NEW_REG_NO
	 * @return çıktı parametrelerini tutan HashMap nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_CANCEL_INVESTOR_MERGE_REGISTRY)
	public SP cancelInvMergeRegistry(SP spin) throws KSPException {
		Session session = null;
		InvMergeRegistry invMergeRegistry = null;
		try {
			String oldRegNo = spin.getAsString("OLD_REG_NO");
			String newRegNo = spin.getAsString("NEW_REG_NO");
			session = HibernateUtil.getSession();
			invMergeRegistry = AccountUtil.getInvMergeRegistry(oldRegNo, newRegNo);
			if (null == invMergeRegistry) {
				throw new KSPException(Y223_errorCode, "Sicil Birleştirme logunda onaylanacak kaydın durum kodu GR olmalıdır.");
			}

			SP spService = new SP();
			spService.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
			spService.put("USER_CODE", spin.getAsString("SENDER"));
			SP spOut = ServiceExecuter.execute(spService);
			String mbrUserOid = spOut.getAsString("USER_OID");

			invMergeRegistry.setMbrUserOid(mbrUserOid);
			invMergeRegistry.setOpStat(SICIL_BIRLESTIRME_IPTAL);
			session.update(invMergeRegistry);
			session.flush();

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return null;
	}

	private static void checkY222(String oldRegNoOid, String newRegNoOid) throws Exception {

		Session session = HibernateUtil.getSession();
		String sql = "select imr from InvMergeRegistry imr where " +
				"imr.opStat = :opStat " +
				"and (imr.oldInvestor.objid = :oldRegNoOid " +
				"or imr.oldInvestor.objid = :newRegNoOid " +
				"or imr.newInvestor.objid = :oldRegNoOid " +
				"or imr.newInvestor.objid = :newRegNoOid) ";

		Query<?> query = session.createQuery(sql);
		query.setParameter("opStat", SICIL_BIRLESTIRME_GIRIS);
		query.setParameter("oldRegNoOid", oldRegNoOid);
		query.setParameter("newRegNoOid", newRegNoOid);

		Iterator it = query.iterate();
		if (it.hasNext()) {
			throw new KSPException(Y222_errorCode, "Sicil Birleştirme logunda eski ve yeni sicil için GR durumunda kayıt olmamalıdır.");
		}
	}

	private static void saveInvMergeUpdate(InvMergeRegistry invMergeRegistry, String tableName, String updatedOid) throws Exception {
		Session session = HibernateUtil.getSession();
		InvMergeUpdate invMergeUpdate = new InvMergeUpdate();
		invMergeUpdate.setInvMergeRegistry(invMergeRegistry);
		invMergeUpdate.setTableName(tableName);
		invMergeUpdate.setUpdatedOid(updatedOid);
		session.save(invMergeUpdate);
	}

	private static List findUpdatedFieldsOfInvestor(Investor oldInvestor, Investor newInvestor) throws Exception {
		List list = new ArrayList();
		// BirthDate
		if (isValueChanged(oldInvestor.getBirthDate(), newInvestor.getBirthDate())) {
			list.add(new UpdatedField(new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_BIRTH_DATE),
					oldInvestor.getBirthDate(), newInvestor.getBirthDate()));
		}

		// BirthPlace
		if (isValueChanged(oldInvestor.getBirthPlace(), newInvestor.getBirthPlace())) {
			list.add(new UpdatedField(new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_BIRTH_PLACE),
					oldInvestor.getBirthPlace(), newInvestor.getBirthPlace()));
		}

		// BloodType
		if (isValueChanged(oldInvestor.getBloodType(), newInvestor.getBloodType())) {
			list.add(new UpdatedField(new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_BLOOD_TYPE),
					oldInvestor.getBloodType(), newInvestor.getBloodType()));
		}

		// CH_MBR_CODE
		if (isValueChanged(oldInvestor.getChMbrCode(), newInvestor.getChMbrCode())) {
			list.add(new UpdatedField(new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_CH_MBR_CODE),
					oldInvestor.getChMbrCode(), newInvestor.getChMbrCode()));
		}

		// CITY
		if (isValueChanged(oldInvestor.getCity(), newInvestor.getCity())) {
			String oldValue = null != oldInvestor.getCity() ? oldInvestor.getCity().getCityDesc() : null;
			String newValue = null != newInvestor.getCity() ? newInvestor.getCity().getCityDesc() : null;
			list.add(new UpdatedField(new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_CITY),
					oldValue, newValue));
		}

		// COUNTRY
		if (isValueChanged(oldInvestor.getCountry(), newInvestor.getCountry())) {
			String oldValue = null != oldInvestor.getCountry() ? oldInvestor.getCountry().getCountryDesc() : null;
			String newValue = null != newInvestor.getCountry() ? newInvestor.getCountry().getCountryDesc() : null;
			list.add(new UpdatedField(new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_COUNTRY),
					oldValue, newValue));
		}

		// FAMILY_ROW_NO
		if (isValueChanged(oldInvestor.getFamilyRowNo(), newInvestor.getFamilyRowNo())) {
			list.add(new UpdatedField(new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_FAMILY_ROW_NO),
					oldInvestor.getFamilyRowNo(), newInvestor.getFamilyRowNo()));
		}

		// FATHER_NAME
		if (isValueChanged(oldInvestor.getFatherName(), newInvestor.getFatherName())) {
			list.add(new UpdatedField(new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_FATHER_NAME),
					oldInvestor.getFatherName(), newInvestor.getFatherName()));
		}

		// FIRST_NAME
		if (isValueChanged(oldInvestor.getFirstName(), newInvestor.getFirstName())) {
			list.add(new UpdatedField(new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_FIRST_NAME),
					oldInvestor.getFirstName(), newInvestor.getFirstName()));
		}

		// FOREIGN_FLAG
		if (isValueChanged(oldInvestor.getForeignFlg(), newInvestor.getForeignFlg())) {
			list.add(new UpdatedField(new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_FOREIGN_FLAG),
					oldInvestor.getForeignFlg(), newInvestor.getForeignFlg()));
		}

		// GENDER
		if (isValueChanged(oldInvestor.getGender(), newInvestor.getGender())) {
			list.add(new UpdatedField(new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_GENDER),
					oldInvestor.getGender(), newInvestor.getGender()));
		}

		// GERCEK_TUZEL
		if (isValueChanged(oldInvestor.getGercekTuzel(), newInvestor.getGercekTuzel())) {
			list.add(new UpdatedField(new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_GERCEK_TUZEL),
					oldInvestor.getGercekTuzel(), newInvestor.getGercekTuzel()));
		}

		// IDENTITY_TYPE
		if (isValueChanged(oldInvestor.getIdentityType(), newInvestor.getIdentityType())) {
			list.add(new UpdatedField(new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_IDENTITY_TYPE),
					oldInvestor.getIdentityType(), newInvestor.getIdentityType()));
		}

		// ID_SERIAL
		if (isValueChanged(oldInvestor.getIdSerial(), newInvestor.getIdSerial())) {
			list.add(new UpdatedField(new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_ID_SERIAL),
					oldInvestor.getIdSerial(), newInvestor.getIdSerial()));
		}

		// ID_SERIAL_NO
		if (isValueChanged(oldInvestor.getIdSerialNo(), newInvestor.getIdSerialNo())) {
			list.add(new UpdatedField(new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_ID_SERIAL_NO),
					oldInvestor.getIdSerialNo(), newInvestor.getIdSerialNo()));
		}

		// INV_STAT
		if (isValueChanged(oldInvestor.getInvStat(), newInvestor.getInvStat())) {
			list.add(new UpdatedField(new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_INV_STAT),
					oldInvestor.getInvStat(), newInvestor.getInvStat()));
		}

		// ISSUED_AT
		if (isValueChanged(oldInvestor.getIssuedAt(), newInvestor.getIssuedAt())) {
			list.add(new UpdatedField(new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_ISSUED_AT),
					oldInvestor.getIssuedAt(), newInvestor.getIssuedAt()));
		}

		// LAST_NAME
		if (isValueChanged(oldInvestor.getLastName(), newInvestor.getLastName())) {
			list.add(new UpdatedField(new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_LAST_NAME),
					oldInvestor.getLastName(), newInvestor.getLastName()));
		}

		// MAIDEN_LAST_NAME
		if (isValueChanged(oldInvestor.getMaidenLastname(), newInvestor.getMaidenLastname())) {
			list.add(new UpdatedField(new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_MAIDEN_LAST_NAME),
					oldInvestor.getMaidenLastname(), newInvestor.getMaidenLastname()));
		}

		// MARITAL_STATUS
		if (isValueChanged(oldInvestor.getMaritalStat(), newInvestor.getMaritalStat())) {
			list.add(new UpdatedField(new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_MARITAL_STATUS),
					oldInvestor.getMaritalStat(), newInvestor.getMaritalStat()));
		}

		// MERNIS
		if (isValueChanged(oldInvestor.getMernis(), newInvestor.getMernis())) {
			String oldValue = null != oldInvestor.getMernis() ? oldInvestor.getMernis().toString() : null;
			String newValue = null != newInvestor.getMernis() ? newInvestor.getMernis().toString() : null;

			list.add(new UpdatedField(new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_MERNIS),
					oldValue, newValue));
		}

		// MOTHER_NAME
		if (isValueChanged(oldInvestor.getMotherName(), newInvestor.getMotherName())) {
			list.add(new UpdatedField(new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_MOTHER_NAME),
					oldInvestor.getMotherName(), newInvestor.getMotherName()));
		}

		// NUFUS_KAYIT_ILCE
		if (isValueChanged(oldInvestor.getNufKayitIlce(), newInvestor.getNufKayitIlce())) {
			list.add(new UpdatedField(new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_NUFUS_KAYIT_ILCE),
					oldInvestor.getNufKayitIlce(), newInvestor.getNufKayitIlce()));
		}

		// NUFUS_KAYIT_IL
		if (isValueChanged(Integer.valueOf(oldInvestor.getNufKayitIl()), Integer.valueOf(newInvestor.getNufKayitIl()))) {
			City oldCity = AccountUtil.getCityByCode(oldInvestor.getNufKayitIl() + "");
			City newCity = AccountUtil.getCityByCode(newInvestor.getNufKayitIl() + "");
			String oldValue = null != oldCity ? oldCity.getCityDesc() : null;
			String newValue = null != newCity ? newCity.getCityDesc() : null;
			list.add(new UpdatedField(new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_NUFUS_KAYIT_IL),
					oldValue, newValue));
		}

		// NUFUS_KAYIT_MAH_KOY
		if (isValueChanged(oldInvestor.getNufKayitMahKoy(), newInvestor.getNufKayitMahKoy())) {
			list.add(new UpdatedField(new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_NUFUS_KAYIT_MAH_KOY),
					oldInvestor.getNufKayitMahKoy(), newInvestor.getNufKayitMahKoy()));
		}

		// REASON_OF_ISSUE
		if (isValueChanged(oldInvestor.getReasonOfIssue(), newInvestor.getReasonOfIssue())) {
			list.add(new UpdatedField(new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_REASON_OF_ISSUE),
					oldInvestor.getReasonOfIssue(), newInvestor.getReasonOfIssue()));
		}

		// REG_CREATOR_MEMBER
		if (isValueChanged(oldInvestor.getRegistryCreatorMember(), newInvestor.getRegistryCreatorMember())) {
			String oldValue = null != oldInvestor.getRegistryCreatorMember() ? oldInvestor.getRegistryCreatorMember().getMbrId() : null;
			String newValue = null != newInvestor.getRegistryCreatorMember() ? newInvestor.getRegistryCreatorMember().getMbrId() : null;

			list.add(new UpdatedField(new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_REG_CREATOR_MEMBER),
					oldValue, newValue));
		}

		// REG_NO_DATE
		if (isValueChanged(oldInvestor.getRegNoDate(), newInvestor.getRegNoDate())) {
			String oldValue = null != oldInvestor.getRegNoDate() ? MKKDateTimeUtil.formatAsMKKDate(oldInvestor.getRegNoDate()) : null;
			String newValue = null != newInvestor.getRegNoDate() ? MKKDateTimeUtil.formatAsMKKDate(newInvestor.getRegNoDate()) : null;

			list.add(new UpdatedField(new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_REG_NO_DATE),
					oldValue, newValue));
		}

		// REG_NO_UPDATE_DATE
		if (isValueChanged(oldInvestor.getRegNoUpdateDate(), newInvestor.getRegNoUpdateDate())) {
			String oldValue = null != oldInvestor.getRegNoDate() ? MKKDateTimeUtil.formatAsMKKDate(oldInvestor.getRegNoUpdateDate()) : null;
			String newValue = null != newInvestor.getRegNoDate() ? MKKDateTimeUtil.formatAsMKKDate(newInvestor.getRegNoUpdateDate()) : null;

			list.add(new UpdatedField(new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_REG_NO_UPDATE_DATE),
					oldValue, newValue));
		}

		// RELIGION
		if (isValueChanged(oldInvestor.getReligion(), newInvestor.getReligion())) {
			list.add(new UpdatedField(new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_RELIGION),
					oldInvestor.getReligion(), newInvestor.getReligion()));
		}

		// ROW_NO
		if (isValueChanged(oldInvestor.getRowNo(), newInvestor.getRowNo())) {
			list.add(new UpdatedField(new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_ROW_NO),
					oldInvestor.getRowNo(), newInvestor.getRowNo()));
		}

		// SECTOR
		if (isValueChanged(oldInvestor.getSector(), newInvestor.getSector())) {
			String oldValue = null != oldInvestor.getSector() ? oldInvestor.getSector().getSectorDesc() : null;
			String newValue = null != newInvestor.getSector() ? newInvestor.getSector().getSectorDesc() : null;

			list.add(new UpdatedField(new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_SECTOR),
					oldValue, newValue));
		}

		// SUB_SECTOR
		if (isValueChanged(oldInvestor.getSubSector(), newInvestor.getSubSector())) {
			String oldValue = null != oldInvestor.getSubSector() ? oldInvestor.getSubSector().getSubSectorDesc() : null;
			String newValue = null != newInvestor.getSubSector() ? newInvestor.getSubSector().getSubSectorDesc() : null;

			list.add(new UpdatedField(new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_SUB_SECTOR),
					oldValue, newValue));
		}

		// SWIFT
		if (isValueChanged(oldInvestor.getLei(), newInvestor.getLei())) {
			list.add(new UpdatedField(new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_SWIFT),
					oldInvestor.getLei(), newInvestor.getLei()));
		}

		// TAX_DEPT
		if (isValueChanged(oldInvestor.getTaxDept(), newInvestor.getTaxDept())) {
			list.add(new UpdatedField(new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_TAX_DEPT),
					oldInvestor.getTaxDept(), newInvestor.getTaxDept()));
		}

		// TAX_NO
		if (isValueChanged(oldInvestor.getTaxNo(), newInvestor.getTaxNo())) {
			list.add(new UpdatedField(new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_TAX_NO),
					oldInvestor.getTaxNo(), newInvestor.getTaxNo()));
		}

		// TAX_PAYER_TYPE
		if (isValueChanged(oldInvestor.getTaxpayerType(), newInvestor.getTaxpayerType())) {
			list.add(new UpdatedField(new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_TAX_PAYER_TYPE),
					oldInvestor.getTaxpayerType(), newInvestor.getTaxpayerType()));
		}

		// TITLE
		if (isValueChanged(oldInvestor.getTitle(), newInvestor.getTitle())) {
			list.add(new UpdatedField(new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_TITLE),
					oldInvestor.getTitle(), newInvestor.getTitle()));
		}


		// VERILIS_TARIHI
		if (isValueChanged(oldInvestor.getVerilisTarihi(), newInvestor.getVerilisTarihi())) {
			list.add(new UpdatedField(new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_VERILIS_TARIHI),
					oldInvestor.getVerilisTarihi(), newInvestor.getVerilisTarihi()));
		}

		// VOLUME_NO
		if (isValueChanged(oldInvestor.getVolumeNo(), newInvestor.getVolumeNo())) {
			list.add(new UpdatedField(new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_VOLUME_NO),
					oldInvestor.getVolumeNo(), newInvestor.getVolumeNo()));
		}

		return list;
	}

	private static boolean isValueChanged(Object oldValue, Object newValue) {
		if ((null != oldValue && !oldValue.equals(newValue)) ||
				(null != newValue && !newValue.equals(oldValue))) {
			return true;
		}
		return false;
	}

	/**
	 * ACCOUNT_INV_MERGE_REGISTRY_CSV
	 * 
	 * @param spBag girdi parametrelerini tutan HashMap nesnesi
	 * @return çıktı parametrelerini tutan HashMap nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_INV_MERGE_REGISTRY_CSV)
	public SP invMergeRegistryCSV(SP spin) throws KSPException {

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
		CsvReader csv = CsvReader.parse(csvString);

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
		HashSet oldRegNoSet = new HashSet();
		HashSet newRegNoSet = new HashSet();

		try {
			if (csv != null) {
				while (csv.readRecord()) {
					// 1,12345710,12345711
					String seqNo = csv.get(0); // Order Index
					String oldRegNo = csv.get(1); // oldRegNo
					String newRegNo = csv.get(2); // newRegNo

					// CSV Logging
					String csvRow = csv.getRawRecord();
					if (oldRegNoSet.contains(oldRegNo) || newRegNoSet.contains(oldRegNo)) {
						KSPException kse = new KSPException(TM550_errorCode, "");
						MessageDetailUtil.createMessageDetailWithNewTrx(msgOID, seqNo, csvRow, kse);
						continue;
					}

					if (oldRegNoSet.contains(newRegNo) || newRegNoSet.contains(newRegNo)) {
						KSPException kse = new KSPException(TM551_errorCode, "");
						MessageDetailUtil.createMessageDetailWithNewTrx(msgOID, seqNo, csvRow, kse);
						continue;
					}
					oldRegNoSet.add(oldRegNo);
					newRegNoSet.add(newRegNo);

					spService.put("CSV_ROW", csvRow);
					spService.put("ORDER_INDEX", seqNo);
					spService.put("OLD_REG_NO", oldRegNo);
					spService.put("NEW_REG_NO", newRegNo);
					spService.put("FROM_CSV", "true");
					spService.put("HACIZ_KONTROL", "0");
					spService.put("ISLEM_YASAGI_KONTROL", "0");
					spService.put("KIMLIK_TIPI_KONTROL", "0");

					spService.setServiceName(MksServiceEnum.ACCOUNT_NEW_INVESTOR_MERGE_REGISTRY);
					ServiceExecuter.executeInQueue(spService, JMSConstants.WEBLOGIC_JMS_ACCOUNT_QUEUE);
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			if (csv != null) {
				csv.close();
			}
		}

		return new SP();
	}

	private static void updateTasfiyeForRegistryNoOid(String oldRegistryNoOid, String newRegistryOid) throws KSPException {

		List tasfiyeList = null;

		try {
			Session session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select tasfiye from Tasfiye tasfiye where tasfiye.regNoOid =:regNoOid ");
			query.setParameter("regNoOid", oldRegistryNoOid);
			tasfiyeList = query.list();

			for (Iterator iter = tasfiyeList.iterator(); iter.hasNext();) {
				Tasfiye tasfiye = (Tasfiye) iter.next();
				tasfiye.setRegNoOid(newRegistryOid);

				session.update(tasfiye);
			}

			session.flush();
		}
		catch (Exception he) {
			ExceptionHandler.throwException(he);
		}
	}

	/**
	 * MKK sicil numarası aracılığıyla yatırımcıyı bulur
	 * 
	 * @param session
	 * @param criRegisterNumber yatırımcı MKK sicil numarası
	 * @param invStat kimlik durumu
	 * @return yatırımcı nesnesi
	 * @throws KSPException
	 */
	public static Investor getInvestorByRegNo(String criRegisterNumber) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			Query<Investor> query = session.createQuery("select inv from Investor as inv where inv.registryNo = :criRegisterNumber ");
			query.setParameter("criRegisterNumber", Integer.parseInt(criRegisterNumber));
			List<Investor> list = query.list();
			if (list.size() > 0) {
				return list.get(0);
			}
			else {
				return null;
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}

	public static SP determineOldAndNewRegNo(String regNo1, String regNo2) throws KSPException {
		SP spOut = new SP();
		Iterator<InvRegPasswdReq> iterator = null;

		String oldRegNo = "";
		String newRegNo = "";
		try {
			InvestorLoginLog regLogin1 = AccountUtil.getInvestorLastLoginInfo(regNo1, false);
			InvestorLoginLog regLogin2 = AccountUtil.getInvestorLastLoginInfo(regNo2, false);

			if (regLogin1 != null && regLogin2 != null) {

				Date loginDate1 = regLogin1.getLoginDate();
				Date loginDate2 = regLogin2.getLoginDate();

				if (loginDate1.equals(loginDate2)) {

					if (new BigDecimal(regNo1).compareTo(new BigDecimal(regNo2)) > 0) {
						oldRegNo = regNo2;
						newRegNo = regNo1;
					}
					else {
						oldRegNo = regNo1;
						newRegNo = regNo2;
					}
				}
				else if (loginDate1.after(loginDate2)) {
					oldRegNo = regNo2;
					newRegNo = regNo1;
				}
				else {
					oldRegNo = regNo1;
					newRegNo = regNo2;
				}
			}
			else if (regLogin1 != null) {
				oldRegNo = regNo2;
				newRegNo = regNo1;
			}
			else if (regLogin2 != null) {
				oldRegNo = regNo1;
				newRegNo = regNo2;
			}
			else {
				InvRegPasswdReq reqRegNo1 = getInvestorPasswordRequestInfo(regNo1);
				InvRegPasswdReq reqRegNo2 = getInvestorPasswordRequestInfo(regNo2);

				if (null == reqRegNo1 && null == reqRegNo2) {
					if (new BigDecimal(regNo1).compareTo(new BigDecimal(regNo2)) > 0) {
						oldRegNo = regNo2;
						newRegNo = regNo1;
					}
					else {
						oldRegNo = regNo1;
						newRegNo = regNo2;
					}
				}
				else if (null == reqRegNo1 && null != reqRegNo2) {
					oldRegNo = regNo1;
					newRegNo = regNo2;
				}
				else if (null != reqRegNo1 && null == reqRegNo2) {
					oldRegNo = regNo2;
					newRegNo = regNo1;
				}
				else if (null != reqRegNo1 && null != reqRegNo2) {
					if (reqRegNo1.getPassPrintStat().equals(STAT_HAYIR) && reqRegNo2.getPassPrintStat().equals(STAT_HAYIR)) {
						if (new BigDecimal(regNo1).compareTo(new BigDecimal(regNo2)) > 0) {
							oldRegNo = regNo2;
							newRegNo = regNo1;
						}
						else {
							oldRegNo = regNo1;
							newRegNo = regNo2;
						}
					}
					else if (!reqRegNo1.getPassPrintStat().equals(STAT_HAYIR) && reqRegNo2.getPassPrintStat().equals(STAT_HAYIR)) {
						oldRegNo = regNo2;
						newRegNo = regNo1;
					}
					else if (reqRegNo1.getPassPrintStat().equals(STAT_HAYIR) && !reqRegNo2.getPassPrintStat().equals(STAT_HAYIR)) {
						oldRegNo = regNo1;
						newRegNo = regNo2;
					}
					else if (!reqRegNo1.getPassPrintStat().equals(STAT_HAYIR) && !reqRegNo2.getPassPrintStat().equals(STAT_HAYIR)) {

						Date passPrintDate1 = MKKDateTimeUtil.parseMKKDateFormattedString(reqRegNo1.getPassPrintDate());
						Date passPrintDate2 = MKKDateTimeUtil.parseMKKDateFormattedString(reqRegNo2.getPassPrintDate());

						if (passPrintDate1.equals(passPrintDate2)) {
							if (new BigDecimal(regNo1).compareTo(new BigDecimal(regNo2)) > 0) {
								oldRegNo = regNo2;
								newRegNo = regNo1;
							}
							else {
								oldRegNo = regNo1;
								newRegNo = regNo2;
							}
						}
						else if (passPrintDate1.after(passPrintDate2)) {
							oldRegNo = regNo2;
							newRegNo = regNo1;
						}
						else {
							oldRegNo = regNo1;
							newRegNo = regNo2;
						}
					}
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(iterator);
		}

		spOut.put("OLD_REG_NO", oldRegNo);
		spOut.put("NEW_REG_NO", newRegNo);

		return spOut;
	}

	@SuppressWarnings("unchecked")
	private static InvRegPasswdReq getInvestorPasswordRequestInfo(String registryNo) throws KSPException {
		Iterator<InvRegPasswdReq> iterator = null;
		try {
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select req from InvRegPasswdReq as req");
			queryBuilder.append(" where (");
			queryBuilder.append("         (req.PassPrintStat in ('E', 'H') and req.OpStat= 'A')");
			queryBuilder.append("         or ");
			queryBuilder.append("         (req.PassPrintStat = 'X' and req.ClassCode='WEB' and req.OpStat= 'A')");
			queryBuilder.append("       )");
			queryBuilder.append(" and req.RegistryNoOid.registryNo = :registryNo");

			Query<InvRegPasswdReq> queryPasswdReq = HibernateUtil.getSession().createQuery(queryBuilder.toString());
			queryPasswdReq.setParameter("registryNo", Integer.parseInt(registryNo));
			iterator = queryPasswdReq.iterate();
			if (iterator.hasNext())
				return iterator.next();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(iterator);
		}

		return null;
	}
}

class UpdatedField {
	InvLogFieldMapping fieldMapping;
	String oldValue;
	String newValue;

	public UpdatedField(InvLogFieldMapping fieldMapping, String oldValue, String newValue) {
		this.fieldMapping = fieldMapping;
		this.oldValue = oldValue;
		this.newValue = newValue;
	}
}