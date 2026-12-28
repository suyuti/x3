package tr.com.mkk.ksp.account.presentation.aurora;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.internal.AccountConstants;
import tr.com.mkk.ksp.account.internal.AccountUtil;
import tr.com.mkk.ksp.account.orm.Account;
import tr.com.mkk.ksp.account.orm.AccountClass;
import tr.com.mkk.ksp.account.orm.AccountIdentity;
import tr.com.mkk.ksp.account.orm.Investor;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.util.SPUtil;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.ksp.securities.orm.NCMCode;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

public class TH10AU extends AuroraScreenUI implements KSPConstants, ErrorConstants {

	/**
	 * SERVICE : MKK_TM26_GET_INVESTORS
	 * 
	 * @param inBag
	 * @return oBag (Investors in table)
	 * @throws CSException
	 */
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TM26_GET_INVESTORS, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_TM26_GET_INVESTORS)
 public static CSBag getInvestors(CSBag inBag) throws CSException {
		CSBag oBag = new CSBag();
		try {
			String mbrId = inBag.get("MEMBER_ID").toString();
			String accNo = inBag.get("ACC_NO").toString();

			String senderMember = CSSession.getSession().getSessionParameter(KSPConstants.CS_SESSION_PARAM_KEY_CORE_ORGANIZATION_ID).toString();
			String userType = CSSession.getSession().getSessionParameter(KSPConstants.CS_SESSION_PARAM_KEY_CORE_USER_TYPE).toString();

			// Pentest: WLUPG-1211 >> MKK üyesinden giriş yapılmamış veya MKK kullanıcısı değilse sadece giriş yapılan üye ile sorgulama yapılması
			if(!(senderMember.equals(KSPConstants.MKK_CODE) || userType.equals(KSPConstants.MKK_KULLANICISI)))
				mbrId = senderMember;
			
			if (StringUtils.isBlank(accNo)) {
				MkkLogger.log(MkkLevel.WARN, "getInvestors >> Hesap No boş gönderilmiştir. mbrId:" + mbrId + ", accNo:" + accNo);
				return oBag;
			}

			Account account = AccountUtil.getAccount(mbrId, accNo, true);
			if (account == null) {
				MkkLogger.log(MkkLevel.WARN, "getInvestors >> Üye+Hesap için tanımlı hesap bulunamamıştır. mbrId:" + mbrId + ", accNo:" + accNo);
				return oBag;
			}

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select accIdentity from AccountIdentity as accIdentity");
			queryBuilder.append(" where accIdentity.member.mbrId  = :mbrId");
			queryBuilder.append("   and accIdentity.account.objid = :accOid");

			Session session = HibernateUtil.getSession();
			Query<AccountIdentity> query = session.createQuery(queryBuilder.toString());
			query.setParameter("mbrId", mbrId);
			query.setParameter("accOid", account.getObjid());

			Date matchDate;
			Investor investor;
			BigDecimal partnerPct;

			List<AccountIdentity> accountIdentityList = query.list();

			int i = 0;
			for (AccountIdentity accountIdentity : accountIdentityList) {
				investor = accountIdentity.getInvestor();
				partnerPct = accountIdentity.getPartnerPct();
				matchDate = accountIdentity.getMatchDate();

				oBag.put("TABLE", i, "OID", investor.getObjid());
				oBag.put("TABLE", i, "DOGUM_TARIHI", investor.getBirthDate());
				oBag.put("TABLE", i, "DOGUM_YERI", investor.getBirthPlace());
				oBag.put("TABLE", i, "ULKE", investor.getCountry() != null ? investor.getCountry().getCountryCode() : "");
				oBag.put("TABLE", i, "BABA_ADI", investor.getFatherName());
				oBag.put("TABLE", i, "ADI", investor.getFirstName());
				oBag.put("TABLE", i, "UYRUK", investor.getForeignFlg());
				oBag.put("TABLE", i, "CINSIYETI", investor.getGender());
				oBag.put("TABLE", i, "KIMLIK_TIPI", investor.getGercekTuzel());
				oBag.put("TABLE", i, "TC_KIMLIK_NO", investor.getMernis() != null ? investor.getMernis().toString() : "");
				oBag.put("TABLE", i, "KIMLIK_SERI", investor.getIdSerial());
				oBag.put("TABLE", i, "KIMLIK_SERI_NO", investor.getIdSerialNo());
				oBag.put("TABLE", i, "SOYADI", investor.getLastName());
				oBag.put("TABLE", i, "ANNE_ADI", investor.getMotherName());
				oBag.put("TABLE", i, "MKK_SICIL_NO", investor.getRegistryNo());
				oBag.put("TABLE", i, "SEKTOR", investor.getSector() != null ? investor.getSector().getSectorCode() : "");
				oBag.put("TABLE", i, "ALT_SEKTOR", investor.getSubSector() != null ? investor.getSubSector().getSubSectorCode() + "" : "");
				oBag.put("TABLE", i, "SEKTOR_DESC", investor.getSector() != null ? investor.getSector().getSectorDesc() : "");
				oBag.put("TABLE", i, "ALT_SEKTOR_DESC", investor.getSubSector() != null ? investor.getSubSector().getSubSectorDesc() + "" : "");
				oBag.put("TABLE", i, "SWIFT_KODU", investor.getLei());
				oBag.put("TABLE", i, "VERGI_KIMLIK_NO", investor.getTaxNo());
				oBag.put("TABLE", i, "VERGI_DAIRESI", investor.getTaxDept());
				oBag.put("TABLE", i, "MUKELLEF_TURU", investor.getTaxpayerType());
				oBag.put("TABLE", i, "UNVANI", investor.getTitle());
				oBag.put("TABLE", i, "ORTAKLIK_ORANI", partnerPct.toString());
				oBag.put("TABLE", i, "MK_FLAG", StringUtils.equals(investor.getMkFlag(), "1"));
				if (matchDate != null)
					oBag.put("TABLE", i, "MATCH_DATE", MKKDateTimeUtil.formatAsDateTimeSlash(matchDate));

				i++;
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return oBag;
	}

	/**
	 * SERVICE : MKK_TM26_DELETE
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TM26_DELETE)
 public static CSBag delete(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			// mesajın ms10 a gönderilmesi
			SP spIn = createMessage(inBag, KSPConstants.HESAP, AccountConstants.PURPOSE_DELETE_ACCOUNT);
			// mesajın işlenmesi
			spIn.put("MEMBER_ID", inBag.get("MBR_ID").toString());
			spIn.put("ACC_NO", inBag.get("ACC_NO").toString());
			spIn.put("SENDER", inBag.get("SENDER").toString());
			spIn.put("ACC_CLASS", inBag.existsBagKey("ACC_CLASS") ? inBag.get("ACC_CLASS").toString() : "");

			spIn.setServiceName(MksServiceEnum.ACCOUNT_DELETE_ACC);
			ServiceExecuter.execute(spIn);
			createScreenMessage(outBag, "Mesajınız " + spIn.getAsString("MESSAGE_ID") + " Referans Numarası ile Kaydedilmiştir.");
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * SERVICE : MKK_TM26_UPDATE
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TM26_UPDATE)
 public static CSBag update(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			// mesajın ms10 a gönderilmesi
			SP spIn = createMessage(inBag, KSPConstants.HESAP, AccountConstants.PURPOSE_UPDATE_ACCOUNT);
			// mesajın işlenmesi
			spIn.put("ORDER_INDEX", -1);
			spIn.put("MEMBER_ID", inBag.get("MEMBER_ID").toString());
			spIn.put("CUSTD_MEMBER_ID", inBag.get("CUSTD_MEMBER_ID").toString());
			spIn.put("ACC_NO", inBag.get("ACC_NO").toString());
			spIn.put("IBAN", inBag.get("IBAN").toString());
			spIn.put("SENDER", inBag.get("SENDER").toString());
			spIn.put("VOB", inBag.get("VOB").toString());
			spIn.put("ACC_PROCESS_STATUS", inBag.get("ACC_PROCESS_STATUS").toString());
			spIn.put("ACC_BAN_STATUS", inBag.get("ACC_BAN_STATUS").toString());
			spIn.put("ACC_JOINT_TYPE", inBag.get("ACC_JOINT_TYPE").toString());
			spIn.put("NCM", inBag.get("NCM").toString());
			spIn.put("FROM_SCREEN", true);
			String accountClass = inBag.get("ACC_CLASS").toString();
			if (accountClass.equals(PRTFY_YTRMC_SKLM_HSB) || accountClass.equals(PRTFY_YNTM_ISLEMCI_SKLM_HSB)) {
				spIn.put("PORTFOLIO_CODE", inBag.get("PORTFOLIO_CODE").toString());
			}
			if (accountClass.equals(YTRMC_FONU_SKLM_HSB) || accountClass.equals(YTRMC_FONU_ISLEMCI_SKLM_HSB)) {
				spIn.put("INVESTMENT_FUND_MEMBER_CODE", inBag.get("INVESTMENT_FUND_MEMBER_CODE").toString());
			}
			if (accountClass.equals(YTRMC_ORTK_ISLEMCI_SKLM_HSB) || accountClass.equals(YTRM_ORTK_SKLM_HSB)) {
				spIn.put("TRUST_COMPANY_MEMBER_CODE", inBag.get("TRUST_COMPANY_MEMBER_CODE").toString());
			}
			spIn.put("YATIRIMCI_BLOKAJ", inBag.get("YATIRIMCI_BLOKAJ").toString());
			spIn.setServiceName(MksServiceEnum.ACCOUNT_UPDATE_ACC);
			ServiceExecuter.execute(spIn);
			createScreenMessage(outBag, "Mesajınız " + spIn.getAsString("MESSAGE_ID") + " Referans Numarası ile Kaydedilmiştir.");
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * SERVICE : MKK_TM26_SAVE
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TM26_SAVE)
 public static CSBag save(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			// mesajın ms10 a gönderilmesi
			SP spIn = createMessage(inBag, KSPConstants.HESAP, AccountConstants.PURPOSE_NEW_ACCOUNT);
			// MESAJIN İŞLENMESİ
			spIn.put("ORDER_INDEX", -1);
			spIn.put("MEMBER_ID", inBag.get("MEMBER_ID").toString());
			spIn.put("ACC_NO", inBag.get("ACC_NO").toString());
			spIn.put("IBAN", inBag.get("IBAN").toString());
			spIn.put("ACC_OPEN_REASON_CODE", inBag.get("ACC_OPEN_REASON_CODE").toString());
			spIn.put("ACC_PROCESS_STATUS", inBag.get("ACC_PROCESS_STATUS").toString());
			spIn.put("ACC_BAN_STATUS", inBag.get("ACC_BAN_STATUS").toString());
			spIn.put("VOB", inBag.get("VOB").toString());
			spIn.put("NCM", inBag.get("NCM").toString());

			String accountClass = inBag.get("ACC_CLASS").toString();
			spIn.put("ACC_CLASS", accountClass);
			if (accountClass.equals(ACENTE_ISLEMCI_SKLM_HSB) || accountClass.equals(YTRMC_FONU_ISLEMCI_SKLM_HSB)
					|| accountClass.equals(PRTFY_YNTM_ISLEMCI_SKLM_HSB) || accountClass.equals(YTRMC_ORTK_ISLEMCI_SKLM_HSB)) {
				spIn.put("CUSTD_MEMBER_ID", inBag.get("CUSTD_MEMBER_ID").toString());
			}
			if (accountClass.equals(PRTFY_YTRMC_SKLM_HSB) || accountClass.equals(PRTFY_YNTM_ISLEMCI_SKLM_HSB)) {// 2,9
				spIn.put("PORTFOLIO_CODE", inBag.get("PORTFOLIO_CODE").toString());
			}
			if (accountClass.equals(YTRMC_FONU_SKLM_HSB) || accountClass.equals(YTRMC_FONU_ISLEMCI_SKLM_HSB)) {// 3,8
				spIn.put("INVESTMENT_FUND_MEMBER_CODE", inBag.get("INVESTMENT_FUND_MEMBER_CODE").toString());// yatırım
																												// fonu
			}
			if (accountClass.equals(YTRMC_ORTK_ISLEMCI_SKLM_HSB) || accountClass.equals(YTRM_ORTK_SKLM_HSB)) {// 11,10
				spIn.put("TRUST_COMPANY_MEMBER_CODE", inBag.get("TRUST_COMPANY_MEMBER_CODE").toString());// yatırım
																											// ortaklığı
			}

			String registeredBearedAccount = inBag.get("REGISTERED_BEARED_ACC").toString();
			spIn.put("REGISTERED_BEARED_ACC", registeredBearedAccount);
			String jointType = inBag.get("ACC_JOINT_TYPE").toString();
			spIn.put("ACC_JOINT_TYPE", jointType);

			spIn.put("YATIRIMCI_BLOKAJ", inBag.get("YATIRIMCI_BLOKAJ").toString());
			spIn.put("PAIR_DELETED_ACC", inBag.get("PAIR_DELETED_ACC").toString());
			spIn.setServiceName(MksServiceEnum.ACCOUNT_OPEN_ACC);
			SP returnSP = ServiceExecuter.execute(spIn);
			if (returnSP.existsKey("ACC_IS_DELETED")) {
				CSBag tempBag = SPUtil.copySPIntoCSBag(returnSP);
				return tempBag;
			}
			if (accountClass.equals(AccountUtil.YTRMC_FONU_ISLEMCI_SKLM_HSB) || accountClass.equals(AccountUtil.YTRMC_ORTK_ISLEMCI_SKLM_HSB)) {
				SP tempSP = AccountUtil.getRegNoByAcc(spIn);
				outBag.put("REG_NO", tempSP.getAsString("REG_NO"));
				outBag.put("TITLE", tempSP.getAsString("TITLE"));
			}
			createScreenMessage(outBag, "Mesajınız " + spIn.getAsString("MESSAGE_ID") + " Referans Numarası ile Kaydedilmiştir.");
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	/**
	 * SERVICE : MKK_TM26_GET_CUST_MEMBER İlgili yatırım fonu takas üye kodunun saklamacısını verir (takas üye kodu = ? and accClass = YTRMC_FONU_SKLM_HSB(3) ) İlgili yatırım ortaklığı takas üye
	 * kodunun saklamacısını verir (takas üye kodu = ? and accClass = YTRM_ORTK_SKLM_HSB(11) )
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TM26_GET_CUST_MEMBER, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_TM26_GET_CUST_MEMBER)
 public static CSBag getCustMember(CSBag inBag) throws CSException {
		CSBag oBag = new CSBag();
		try {

			String chMemberCode = inBag.get("CH_MEMBER_CODE").toString();
			String accClass = inBag.get("ACC_CLASS").toString();

			Member custMbr = AccountUtil.getMbrIdByClassAndCode(accClass, chMemberCode);

			String custMbrId = "";
			String custMbrName = "";
			if (custMbr != null) {
				custMbrId = custMbr.getMbrId();
				custMbrName = custMbr.getTitle();
			}
			oBag.put("CUSTD_MEMBER_ID", custMbrId);
			oBag.put("CUSTD_MEMBER_NAME", custMbrName);

		}
		catch (Exception e) {
			handleException(e);
		}

		return oBag;
	}

	/**
	 * SERVICE : MKK_TM26_GET_PORTFY_DESC Üyede tanımlı portföy koduna ait açıklmayı verir
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TM26_GET_PORTFY_DESC, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_TM26_GET_PORTFY_DESC)
 public static CSBag getPortfyDesc(CSBag inBag) throws CSException {
		CSBag oBag = new CSBag();
		try {

			String mbrId = inBag.get("MBR_ID").toString();
			String prtfyCode = inBag.get("PORTFY_CODE").toString();

			String prtfDesc = AccountUtil.call_SECURITIES_GET_PORTF_DESC(mbrId, prtfyCode);

			oBag.put("PORTFY_DESC", prtfDesc);

		}
		catch (Exception e) {
			handleException(e);
		}

		return oBag;
	}

	/**
	 * SERVICE : MKK_TM26_GET_ACC_CLASS_FOR_COMBO Üyenin görebileceği hesap sınıflarını comboya doldurur.
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TM26_GET_ACC_CLASS_FOR_COMBO, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_TM26_GET_ACC_CLASS_FOR_COMBO)
 public static CSBag getAccClassforCombo(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Session session = null;
		try {
			String memberID = inBag.get("MEMBER_ID").toString();
			session = HibernateUtil.getSession();

			Query<?> query = session.createQuery(
					"select accMbrClassRel.accountClass " +
							"from AccMbrClassRelation accMbrClassRel, Member mbr " +
							"where accMbrClassRel.memberClass.objid=mbr.memberClass.objid " +
							"and mbr.mbrId=:memberID " +
							"order by to_number(accMbrClassRel.accountClass.accClass)");
			query.setParameter("memberID", memberID);
			List list = query.list();

			HashMap map = new HashMap();
			for (int i = 0; i < list.size(); ++i) {
				AccountClass accClass = (AccountClass) list.get(i);

				if (map.containsKey(accClass.getAccClass())) {
					// skip already done stuff
					continue;
				}

				map.put(accClass.getAccClass(), null);
				outBag.put("ACC_CLASS", i, 0, accClass.getAccClass());
				outBag.put("ACC_CLASS", i, 1, accClass.getAccClass() + " - " + accClass.getAccClassDesc());
				HibernateUtil.evict(accClass);
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		finally {

		}

		return outBag;
	}

	/*
	 * SERVICE : TH10_GET_NCM_CODE
	 */
	@AuroraService(serviceName = AuroraServiceEnum.TH10_GET_NCM_CODE, messagePurpose = AuroraPurposeEnum.PURPOSE_TH10_GET_NCM_CODE)
 public static CSBag getAccounts(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Session session = null;
		try {
			String memberID = inBag.get("MEMBER_ID").toString();
			String mbrAccNo = inBag.get("ACC_NO").toString();
			session = HibernateUtil.getSession();

			Query<?> query = session.createQuery(
					"select ncm " +
							"from AccsInMbr acc, Member mbr,NCMCode ncm " +
							"where acc.mbrAccNo = :mbrAccNo and acc.memberByMbrIdOid = mbr.objid and mbr.mbrId = :mbrId and ncm.objid = acc.account.ncm");
			query.setParameter("mbrId", memberID);
			query.setParameter("mbrAccNo", mbrAccNo);
			List list = query.list();
			if (list.size() > 0) {
				NCMCode ncm = (NCMCode) list.get(0);
				outBag.put("NCM_CODE", ncm.getNcmCode());
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		finally {
		}
		return outBag;
	}

	/*
	 * SERVICE : MKK_GET_NCM_CODES
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_GET_NCM_CODES, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_GET_NCM_CODES)
 public static CSBag getNcmCode(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Session session = null;
		try {
			session = HibernateUtil.getSession();

			Query<?> query = session.createQuery(
					"select ncm from NCMCode ncm order by ncm.ncmCode desc");

			List<?> list = query.list();
			for (int i = 0; i < list.size(); ++i) {
				NCMCode ncm = (NCMCode) list.get(i);
				outBag.put("NCM_CODE", i, 0, ncm.getNcmCode());
				outBag.put("NCM_CODE", i, 1, ncm.getNcmCode() + " - " + ncm.getNcmDesc());
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		finally {

		}

		return outBag;
	}

	/**
	 * SERVICE : MKK_TH10_SHOW_VOB
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TH10_SHOW_VOB, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_TH10_SHOW_VOB)
 public static CSBag showVobField(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			String vobActivationDate = CacheUtil.getGeneralParamByKeyCode("ACCOUNT_VOB_ACTIVATION_DATE", "20991010").getKeyValue();
			MKKDateTime vobDate = new MKKDateTime(vobActivationDate);
			MKKDateTime today = new MKKDateTime(true);

			outBag.put("SHOW_VOB", !MKKDateTimeUtil.isBeforeDate(today, vobDate));
		}
		catch (KSPException e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
			outBag.put("SHOW_VOB", true);
		}

		return outBag;
	}
	
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TH10_GET_VOB_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_TH10_GET_VOB_LIST)
	public static CSBag getVobList(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			Map<String, List<String>> codeToExchanges = AccountUtil.getVOBListFromGeneralParam();

			List<Map.Entry<String, List<String>>> entryList = new ArrayList<>(codeToExchanges.entrySet());

			for (int i = 0; i < entryList.size(); i++) {
				Map.Entry<String, List<String>> entry = entryList.get(i);
				outBag.put("VOB_CODE", i, 0, entry.getKey());
				outBag.put("VOB_CODE", i, 1, String.join(", ", entry.getValue()));
			}
		}
		catch (KSPException e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
		}

		return outBag;

	}
}


