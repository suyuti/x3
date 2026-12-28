package tr.com.mkk.ksp.account;

import java.io.IOException;
import java.math.BigDecimal;
import java.sql.SQLIntegrityConstraintViolationException;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.accesscontrol.orm.MbrUser;
import tr.com.mkk.ksp.account.internal.AccountConstants;
import tr.com.mkk.ksp.account.internal.AccountUtil;
import tr.com.mkk.ksp.account.orm.Account;
import tr.com.mkk.ksp.account.orm.AccountClass;
import tr.com.mkk.ksp.account.orm.AccountIdentity;
import tr.com.mkk.ksp.account.orm.AccountLogOperation;
import tr.com.mkk.ksp.account.orm.AccountUpdate;
import tr.com.mkk.ksp.account.orm.AccsInMbr;
import tr.com.mkk.ksp.account.orm.CiPool;
import tr.com.mkk.ksp.account.orm.DeletedAccounts;
import tr.com.mkk.ksp.account.orm.DeletedAccountsInvestors;
import tr.com.mkk.ksp.common.MessageDetailUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.csv.CsvReader;
import tr.com.mkk.ksp.common.csv.CsvUtil;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.AccountClassModel;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.ksp.securities.orm.NCMCode;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * Yatırımcı hesap açma, güncelleme ve silme işlemleri yapılır.
 * 
 * @author fseyhan
 */
@Component(name = MksComponent.Account)
public class TH10 implements KSPConstants, ErrorConstants {
	/**
	 * Hesap açma geçerlilik kontrolu yapar.
	 * 
	 * @param spin
	 * @throws KSPException
	 */
	public static void openAccValidator(SP spin) throws KSPException {
	}

	/**
	 * SERVICE NAME : ACCOUNT_OPEN_ACC Üyeye bağlı hesap açar.
	 * 
	 * @param spBag girdi parametrelerini tutan HashMap nesnesi
	 * @return çıktı parametrelerini tutan HashMap nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_OPEN_ACC, validatorMethod = "openAccValidator")
	public SP processOrder_OPEN_ACC(SP spin) throws KSPException {

		Session session = null;
		String seqNo = "";
		String mbrId = "";
		String accNo = "";
		String iBAN = "";
		String accOpenRsnCode = "";
		String accPrcssStatus = "";
		String accBanStatus = "";
		String accClass = "";
		String custMbrId = "";
		String prtfCode = "";
		String invsmntFundMemberCode = "";
		String trustCompanyMemberCode = "";
		String accPartnershipType = "";
		String isBearedAcc = "";
		String jointType = "";
		String userCode = "";
		String vOB = "";
		String msgOID = "";
		String sendRef = "";
		String sender = "";
		String sendMember = "";
		String purpose = "";
		String yatirimciBlokaj = "";
		String pairWithDeletedAcc = "";
		String ncmCode = "";

		try {
			session = HibernateUtil.getSession();
			String vobActivationDate = CacheUtil.getGeneralParamByKeyCode("ACCOUNT_VOB_ACTIVATION_DATE", "20991010").getKeyValue();
			MKKDateTime vobDate = new MKKDateTime(vobActivationDate);
			MKKDateTime today = new MKKDateTime(true);
			seqNo = spin.get("ORDER_INDEX").toString();
			mbrId = spin.get("MEMBER_ID").toString();
			accNo = spin.get("ACC_NO").toString();
			iBAN = spin.existsKey("IBAN") ? spin.get("IBAN").toString() : "";
			accOpenRsnCode = spin.get("ACC_OPEN_REASON_CODE").toString();
			accPrcssStatus = spin.get("ACC_PROCESS_STATUS").toString();
			accBanStatus = spin.existsKey("ACC_BAN_STATUS") ? spin.get("ACC_BAN_STATUS").toString() : "";
			accClass = spin.get("ACC_CLASS").toString();
			custMbrId = spin.existsKey("CUSTD_MEMBER_ID") ? spin.get("CUSTD_MEMBER_ID").toString() : mbrId;// default
																											// mbrId
			prtfCode = spin.existsKey("PORTFOLIO_CODE") ? spin.get("PORTFOLIO_CODE").toString() : "";
			invsmntFundMemberCode = spin.existsKey("INVESTMENT_FUND_MEMBER_CODE") ? spin.get("INVESTMENT_FUND_MEMBER_CODE").toString() : "";
			trustCompanyMemberCode = spin.existsKey("TRUST_COMPANY_MEMBER_CODE") ? spin.get("TRUST_COMPANY_MEMBER_CODE").toString() : "";
			isBearedAcc = spin.get("REGISTERED_BEARED_ACC").toString();
			jointType = spin.existsKey("ACC_JOINT_TYPE") ? spin.get("ACC_JOINT_TYPE").toString() : "";
			accPartnershipType = jointType.equals(MUSTEREK_HESAP) ? KSPConstants.ORTAKLIK_TIPI_ORANSAL : "";
			userCode = spin.get("SENDER").toString();
			vOB = spin.existsKey("VOB") ? spin.get("VOB").toString() : "";
			ncmCode = spin.existsKey("NCM") ? spin.get("NCM").toString() : "";
			msgOID = spin.getAsString("MESSAGE_OID");
			sendRef = spin.getAsString("SENDER_REFERENCE");
			sender = spin.getAsString("SENDER");
			sendMember = spin.getAsString("SENDER_MEMBER");
			purpose = spin.getAsString("PURPOSE");
			pairWithDeletedAcc = spin.existsKey("PAIR_DELETED_ACC") ? spin.getAsString("PAIR_DELETED_ACC") : "0";
			yatirimciBlokaj = "";

			MbrUser mbrUser = session.get(MbrUser.class, spin.get("SENDER_USER_OID").toString());
			Member rolVerilenMember = session.get(Member.class, mbrUser.getMbrIdOid());

			if (accClass.equals(YMSK_GLOBAL_HESAP) && !KSPConstants.MKK_CODE.equals(rolVerilenMember.getMbrId()))
				throw new KSPException(TH015_errorCode, "Hesap açım ve eşleştirme sadece MKK kullanıcısı tarafından yapılabilir.");

			if (accClass.equals(PRTFY_YTRMC_SKLM_HSB))
				yatirimciBlokaj = spin.getAsString("YATIRIMCI_BLOKAJ");

			SP authBag = AccountUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(userCode, mbrId, KSPConstants.HESAP, purpose);
			if (authBag.isEmpty()) {
				throw new KSPException(MY04_errorCode, "Kullanıcının hesap açma yetkisi olmalıdır.");
			}
			String userType = AccountUtil.call_ACCESS_CONTROL_GET_DEFINED_USER(userCode);

			SP valBag = new SP();
			valBag.put("MEMBER_ID", mbrId);
			valBag.put("USER_TYPE", userType);
			valBag.put("MSG_TYPE", KSPConstants.HESAP);
			valBag.put("MSG_FUNCTION", AccountConstants.PURPOSE_NEW_ACCOUNT);
			valBag.put("SEND_OR_RECEIVE", SENDER);
			valBag.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);
			SP retBag = ServiceExecuter.execute(valBag);
			String mbrIdOid = retBag.getAsString("MBR_OID");

			if (!accNo.matches("[A-Za-z0-9]{1," + ACC_NO_LENGTH + "}+")) {
				throw new KSPException(Y206_errorCode,
						"Hesap No 15 basamak olmalı ve A-Z aralığında harfler ve 0-9 aralığında rakamlardan oluşmalıdır.");
			}



			/*
			 * Hesap sinifi otomatik havuz hesabi ise TM586 hata mesaji verilir
			 */
			int accClassIntValue = Integer.parseInt(accClass);
			if (accClassIntValue >= Integer.parseInt(AK_TAKAS_HAVUZ_HESABI) && accClassIntValue != Integer.parseInt(YMSK_GLOBAL_HESAP)
					&& accClassIntValue != Integer.parseInt(YURTDISI_IHRAC_HESABI) && accClassIntValue != Integer.parseInt(TVSONBEHALF_HESABI)
					&& accClassIntValue != Integer.parseInt(OSBA_CCP_TEMERRÜT_HESABI) && accClassIntValue != Integer.parseInt(OSBA_NCCP_TEMERRÜT_HESABI)
			        && accClassIntValue != Integer.parseInt(PAY_REPO_TEMERRÜT_HESABI) && accClassIntValue != Integer.parseInt(TVSONBEHALF_NCCP_HESABI)
			        && accClassIntValue != Integer.parseInt(TEMINAT_VARLIKLI_IHRAC))
				throw new KSPException(TM586_errorCode,
						"Söz konusu hesap sınıfları otomatik açılmış olup, manual açılması veya güncellenmesi mümkün değildir.");

			if (MKKDateTimeUtil.isBeforeDate(today, vobDate))
				vOB = "N";

			if (!(AccountUtil.getVOBListFromGeneralParam().containsKey(vOB))) {
				throw new KSPException(TM370_errorCode);
			}

			if (!(accPrcssStatus.equals("A") || accPrcssStatus.equals("S") || accPrcssStatus.equals("P"))) {
				throw new KSPException(X002_errorCode, "Hesap işlem durumu 'A', 'S' ve 'P' değerlerini alabilir.");
			}

			Account acc = AccountUtil.getAccount(mbrId, accNo, true);
			if (acc != null) {
				throw new KSPException(Y025_errorCode, "Yatırımcı hesap numarası üyeye bağlı hesaplar arasında tanımlı olmamalıdır");
			}

			DeletedAccounts delAcc = AccountUtil.getDeletedMbrAccNo(mbrIdOid, accNo);
			if (delAcc != null) {
				String reusabilityPeriod = CacheUtil.getGeneralParamByKeyCode("DELETED_ACCOUNT_REUSABILITY_PERIOD", "10").getKeyValue();
				MKKDateTime deleteDate = new MKKDateTime(MKKDateTimeUtil.parseMKKDateFormattedString(delAcc.getDeleteDate()));
				if (MKKDateTimeUtil.isAfterDate(MKKDateTimeUtil.addYears(deleteDate, Integer.parseInt(reusabilityPeriod)), new MKKDateTime(true))) {
					if (!isBearedAcc.equals(HESAP_TIPI_NAMA)) {
						if ((accClassIntValue == Integer.parseInt(HALKA_ARZ) || accClassIntValue == Integer.parseInt(ACENTE_ISLEMCI_SKLM_HSB)
						        || accClassIntValue == Integer.parseInt(PRTFY_YNTM_ISLEMCI_SKLM_HSB)) && delAcc.getAccountClass().getAccClass().equals(YTRMC_SKLM_HSB))
							pairWithDeletedAcc = "0";
						else
							pairWithDeletedAcc = "1";
					}
					else {
						if (!pairWithDeletedAcc.equals("1")) {

							if (spin.existsKey("FROM_CSV")) {
								pairWithDeletedAcc = "1";
							}
							else {
								SP resultSP = new SP();
								resultSP.put("ACC_IS_DELETED", "1");
								return resultSP;
							}
						}
					}
				}
				delAcc.setRecordStatus(KSPConstants.STATUS_DELETED);
				session.update(delAcc);
			}

			if (StringUtils.isNotBlank(iBAN)) {
				if (iBAN.length() > 26)
					throw new KSPException(TM599_errorCode,
							"IBAN Numarası TR ile başlamalı, A-Z,0-9 karakterlerinden oluşmalı ve 26 hane uzunluğunda olmalıdır.");
				if (!iBAN.matches("TR[a-zA-Z0-9]{24}"))
					throw new KSPException(TM599_errorCode,
							"IBAN Numarası TR ile başlamalı, A-Z,0-9 karakterlerinden oluşmalı ve 26 hane uzunluğunda olmalıdır.");
				SP temp = new SP();
				temp.put("IBAN", iBAN);
				temp.setServiceName(MksServiceEnum.COMMONS_VALIDATE_IBAN);
				ServiceExecuter.execute(temp);
			}

			if (StringUtils.isNotBlank(iBAN)) {
				if (AccountUtil.isIBANExist(iBAN))
					throw new KSPException(Y070_errorCode, "IBAN kodu tanimli olmamalidir.");
			}

			// Y318 Yalnızca üye tipi banka olan üyeler IBAN iletebilmektedir
			// kontrolü
			SP memberSP = new SP();
			memberSP.put("OID", mbrIdOid);
			memberSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			memberSP = ServiceExecuter.execute(memberSP);
			if (!memberSP.getAsString("MBR_CLASS_CODE").equals(KSPConstants.ARACI_KURULUS) && StringUtils.isNotBlank(iBAN))
				throw new KSPException(Y318_errorCode, "Yalnızca üye tipi banka olan üyeler IBAN iletebilmektedir.");
			else if (!(memberSP.getAsString("MBR_TYPE_CODE").equals(KSPConstants.BANKA)
					|| memberSP.getAsString("MBR_TYPE_CODE").equals(KSPConstants.KATILIM_BANKASI))
					&& StringUtils.isNotBlank(iBAN))
				throw new KSPException(Y318_errorCode, "Yalnızca üye tipi banka olan üyeler IBAN iletebilmektedir.");

			if (!(accOpenRsnCode.equals(NDN_KODU_NORMAL) || accOpenRsnCode.equals(NDN_KODU_DEVIR) || accOpenRsnCode.equals(NDN_KODU_HALKA_ARZ))) {
				throw new KSPException(Y108_errorCode, "Hesap açma neden kodu; normal, devir veya halka arz olmalıdır.");
			}

			String tmp = spin.existsKey("YATIRIMCI_BLOKAJ") ? spin.getAsString("YATIRIMCI_BLOKAJ") : "";
			if (accClass.equals(PRTFY_YTRMC_SKLM_HSB)) {
				if (!(tmp.equals(EVET) || tmp.equals(HAYIR)))
					throw new KSPException(TM385_errorCode, "Yatırımcı blokaj sahasindaki değer, 2 sınıfındaki hesaplar için E veya H olmalıdır.");
			}
			else {
				if (!tmp.equals(""))
					throw new KSPException(TM385_errorCode, "Yatırımcı blokaj sahasindaki değer, 2 sınıfı dışındaki hesaplar için boş olmalıdır.");
			}

			if (accClass.equals(ACENTE_ISLEMCI_SKLM_HSB)) {
				SP spMbr = new SP();
				spMbr.put("MEMBER_ID", custMbrId);
				spMbr.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
				spMbr = ServiceExecuter.execute(spMbr);
				if (spMbr.isEmpty())
					throw new KSPException(TM571_errorCode, "Hesap sınıfı 7 ise, saklamacı üye kodu tanımlı olmalıdır");

				if (!AccountUtil.hasAccMbrClassRelation(custMbrId, SK_NETLESTIRME_HAVUZU))
					throw new KSPException(TM88_errorCode, "Hesap sınıfı ile üye sınıfı uyumlu olmalıdır.");
				if (!AccountUtil.hasAccMbrClassRelation(custMbrId, SK_TEMERRUT_HAVUZU))
					throw new KSPException(TM88_errorCode, "Hesap sınıfı ile üye sınıfı uyumlu olmalıdır.");
			}

			if (!AccountUtil.hasAccMbrClassRelation(mbrId, accClass))
				throw new KSPException(TM88_errorCode, "Hesap sınıfı ile üye sınıfı uyumlu olmalıdır.");

			if (!mbrId.equals(custMbrId)) { // AK != SK
				valBag.put("MEMBER_ID", custMbrId);
				valBag.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);
				ServiceExecuter.execute(valBag);

				if (!(accClass.equals(ACENTE_ISLEMCI_SKLM_HSB) || accClass.equals(YTRMC_FONU_ISLEMCI_SKLM_HSB)
						|| accClass.equals(PRTFY_YNTM_ISLEMCI_SKLM_HSB) || accClass.equals(YTRMC_ORTK_ISLEMCI_SKLM_HSB))) {
					throw new KSPException(Y091_errorCode, "Hesap sınıfı 7,8,9 veya 11 olmalıdır.");
				}

				if (accClass.equals(ACENTE_ISLEMCI_SKLM_HSB) && AccountUtil.getAccByAKSKClass(mbrId, custMbrId, ACENTE_ISLEMCI_SKLM_HSB) != null) {
					throw new KSPException(U007_errorCode,
							"AK’da aynı saklamacı üye koduna ait tanımlanmış aynı hesap cinsinden başka bir yatırımcı hesabı olmamalıdır.");
				}

			}
			else { // AK == SK
				if (accClass.equals(ACENTE_ISLEMCI_SKLM_HSB) || accClass.equals(YTRMC_FONU_ISLEMCI_SKLM_HSB)
						|| accClass.equals(YTRMC_ORTK_ISLEMCI_SKLM_HSB)) {
					throw new KSPException(Y109_errorCode, "Üye kodu ve saklamacı üye kodu aynı ise, hesap sınıfı 7,8 veya 11 olmamalıdır.");
				}
			}

			if (accClass.equals(AK_PORTFOY_HESABI) || accClass.equals(IHRACCI_ORTAK_HESABI)) {
				if (!isBearedAcc.equals(HESAP_TIPI_NAMA)) {
					throw new KSPException(Y172_errorCode, "Hesap sınıfı 4,6 ise Hesap Tipi Nama olmalıdır.");
				}
			}

			if (accClass.equals(PRTFY_YTRMC_SKLM_HSB) || accClass.equals(PRTFY_YNTM_ISLEMCI_SKLM_HSB)) {// 2,9
				String prtfMbrIdOid = "";

				if (prtfCode.equals("")) {
					throw new KSPException(Y110_errorCode, "Hesap sınıfı 2 veya 9 ise portföy kodu dolu olmalıdır.");
				}
				else {
					if (!AccountUtil.call_SECURITIES_PORTF_CODE_DEFINED(prtfCode)) {
						throw new KSPException(TM359_errorCode,
								"Hesap Sınıfı 2 veya 9 ise Portföy kodu sahası MBR_PORTFOLIOS tablosunda tanımlanmış olmalıdır.");
					}

					if (accClass.equals(PRTFY_YTRMC_SKLM_HSB)) {
						prtfMbrIdOid = mbrIdOid;
					}
					else {
						prtfMbrIdOid = AccountUtil.getMember(custMbrId).getObjid();
					}

					if (!AccountUtil.call_SECURITIES_PORTFCODE_DEFINED_BYMEMBER(prtfCode, prtfMbrIdOid))
						throw new KSPException(TM390_errorCode,
								"Hesap Sınıfı 2 veya 9 ise Portföy kodu sahası MBR_PORTFOLIOS tablosunda hesabın açılmış olduğu üye için tanımlanmış olmalıdır.");
				}

			}
			else {
				if (!prtfCode.equals("")) {
					throw new KSPException(Y110_errorCode, "Hesap sınıfı 2 veya 9 değilse portföy kodu boş olmalıdır.");
				}
			}

			if (accClass.equals(PRTFY_YNTM_ISLEMCI_SKLM_HSB)) {
				if (AccountUtil.getMbrAccByClassAndCodeAndCustMbrId(mbrId, PRTFY_YNTM_ISLEMCI_SKLM_HSB, prtfCode, custMbrId) != null) {
					throw new KSPException(Y094_errorCode,
							"Hesap sınıfı 9 için üyede bulunan hesaplar arasında aynı saklamacı kodu ve aynı portföy koduna sahip 9 sınıflı hesap olmamalıdır.");
				}
				if (!AccountUtil.getAccountFromAccountIdentities(custMbrId, prtfCode)) {
					throw new KSPException(TM704_errorCode,
							"Hesap sınıfı 9 ise, saklamacı üye altında aynı portföy koduna sahip 2 sınıflı en az bir adet eşleşmiş hesap olmalıdır.");
				}
			}

			if (accClass.equals(YTRMC_FONU_SKLM_HSB) // 3,4,8,10,11
					|| accClass.equals(AK_PORTFOY_HESABI)
					|| accClass.equals(YTRM_ORTK_SKLM_HSB)
					|| accClass.equals(YTRMC_FONU_ISLEMCI_SKLM_HSB)
					|| accClass.equals(YTRMC_ORTK_ISLEMCI_SKLM_HSB)) {
				if (!jointType.equals(TEKIL_HESAP)) {
					throw new KSPException(TM361_errorCode, "Hesap sınıfı 1,2,6 disinda ise hesap tekil olmalıdır.");
				}
			}

			if (isBearedAcc.equals(HESAP_TIPI_HAMILINE) && (!jointType.equals(""))) {
				throw new KSPException(TM368_errorCode, "Hesap hamiline ise hesap türü ve hesap şifresi bildirilmemelidir");
			}

			if (accClass.equals(YTRMC_FONU_SKLM_HSB) || accClass.equals(YTRMC_FONU_ISLEMCI_SKLM_HSB)) {
				if (invsmntFundMemberCode.equals("")) {
					throw new KSPException(Y111_errorCode, "Hesap sınıfı 3 veya 8 ise yatırım fonu takas üye kodu dolu olmalıdır.");
				}
			}
			else {
				if (!invsmntFundMemberCode.equals("")) {
					throw new KSPException(Y111_errorCode, "Hesap sınıfı 3 veya 8 değilse yatırım fonu takas üye kodu boş olmalıdır.");
				}
			}

			if (accClass.equals(YTRMC_FONU_SKLM_HSB)) {// 3
				if (AccountUtil.getMbrAccByClassAndCode("", YTRMC_FONU_SKLM_HSB, invsmntFundMemberCode) != null) {
					throw new KSPException(Y112_errorCode,
							"Hesap sınıfı 3 için sistemde bulunan hesaplar arasında aynı yatırım fonu takas üye koduna sahip YTRMC_FONU_SKLM_HSB(3) hesap olmamalıdır.");
				}
			}
			if (accClass.equals(YTRMC_FONU_ISLEMCI_SKLM_HSB)) {// 8
				Member sysCustMbr = AccountUtil.getMbrIdByClassAndCode(YTRMC_FONU_SKLM_HSB, invsmntFundMemberCode);
				String sysCustMbrId = sysCustMbr != null ? sysCustMbr.getMbrId() : "";
				if (!custMbrId.equals(sysCustMbrId)) {
					throw new KSPException(Y153_errorCode,
							"Hesap sınıfı 8 için saklamacı üye kodu bilgisi sistemden bulunana (üye kodu aynı yatırım fonu takas üye koduna sahip, 3 hesap sınıfında açılmış bulunan hesabın açıldığı üye kodu) eşit olmalıdır.");
				}
				
				Account account = AccountUtil.getMbrAccByClassAndCode(custMbrId, YTRMC_FONU_SKLM_HSB, invsmntFundMemberCode);
				if (account == null || account.getAccountIdentities().isEmpty()) {
					throw new KSPException(TM363_errorCode,
							"Hesap sınıfı 8 için, aynı yatırım fonu takas üye koduna sahip 3 hesap sınıfında açılmış bulunan hesap eşleşmiş olmalıdır.");
				}
			}

			if (accClass.equals(YTRMC_ORTK_ISLEMCI_SKLM_HSB) || accClass.equals(YTRM_ORTK_SKLM_HSB)) {// 10
																										// ,
																										// 11
				if (trustCompanyMemberCode.equals("")) {
					throw new KSPException(Y113_errorCode, "Hesap sınıfı 10 veya 11 ise yatırım ortaklığı takas üye kodu dolu olmalıdır.");
				}
			}
			else {
				if (!trustCompanyMemberCode.equals("")) {
					throw new KSPException(Y113_errorCode, "Hesap sınıfı 10 veya 11 değilse yatırım ortaklığı takas üye kodu boş olmalıdır.");
				}
			}

			if (accClass.equals(YTRMC_ORTK_ISLEMCI_SKLM_HSB)) {// 11
				Member sysCustMbr = AccountUtil.getMbrIdByClassAndCode(YTRM_ORTK_SKLM_HSB, trustCompanyMemberCode);// 10
				String sysCustMbrId = sysCustMbr != null ? sysCustMbr.getMbrId() : "";
				if (!custMbrId.equals(sysCustMbrId)) {
					throw new KSPException(Y154_errorCode,
							"Hesap sınıfı 11 için saklamacı üye kodu bilgisi sistemden bulunana (üye kodu aynı yatırım fonu takas üye koduna sahip, 10 hesap sınıfında açılmış bulunan hesabın açıldığı üye kodu) eşit olmalıdır.");
				}

				Account account = AccountUtil.getMbrAccByClassAndCode(custMbrId, YTRM_ORTK_SKLM_HSB, trustCompanyMemberCode);
				if (account == null || account.getAccountIdentities().isEmpty()) {
					throw new KSPException(TM364_errorCode,
							"Hesap sınıfı 11 için, aynı yatırım ortaklığı takas üye koduna sahip 10 hesap sınıfında açılmış bulunan hesap eşleşmiş olmalıdır.");
				}
			}

			if (!(isBearedAcc.equals(HESAP_TIPI_NAMA) || isBearedAcc.equals(HESAP_TIPI_HAMILINE))) {
				throw new KSPException(TM87_errorCode, "Hesap tipi nama veya hamiline olmalıdır.");
			}
			if (isBearedAcc.equals(HESAP_TIPI_NAMA)) {
				if (!(jointType.equals(TEKIL_HESAP) || jointType.equals(MUSTEREK_HESAP))) {
					throw new KSPException(TM86_errorCode, "Hesap tipi nama ise, hesap bağlantı türü tekil veya müşterek olmalıdır.");
				}
				if (jointType.equals(MUSTEREK_HESAP)) {
					if (!(accPartnershipType.equals(ORTAKLIK_TIPI_ORANSAL) || accPartnershipType.equals(ORTAKLIK_TIPI_MUTESELSIL))) {
						throw new KSPException(TM373_errorCode, "Hesap türü müşterek ise, hesap ortaklık türü oransal veya müteselsil olmalıdır.");
					}
				}
			}

			if (!(accClass.equals(YTRMC_SKLM_HSB)
					|| accClass.equals(PRTFY_YTRMC_SKLM_HSB)
					|| accClass.equals(YTRMC_FONU_SKLM_HSB)
					|| accClass.equals(AK_PORTFOY_HESABI)
					|| accClass.equals(IHRACCI_ORTAK_HESABI)
					|| accClass.equals(YTRM_ORTK_SKLM_HSB)
					|| accClass.equals(YTRMC_FONU_ISLEMCI_SKLM_HSB)
					|| accClass.equals(YTRMC_ORTK_ISLEMCI_SKLM_HSB)
			        || accClass.equals(YURTDISI_IHRAC_HESABI)
			        || accClass.equals(TEMINAT_VARLIKLI_IHRAC))) {
				// Hesap sınıfı 1,2,3,4,6,10,58 değil ise hesap tipi bilgisi
				// alınmaz. Hesap tipi hamiline olur.
				isBearedAcc = HESAP_TIPI_HAMILINE;
				accBanStatus = NORMAL_ISLEM_YAPABILIR;
			}
			else {
				isBearedAcc = HESAP_TIPI_NAMA;
				accBanStatus = KIMLIKSIZ;
			}

			if (accClass.equals(YMSK_GLOBAL_HESAP)) {
				isBearedAcc = HESAP_TIPI_NAMA;
				accBanStatus = KIMLIKSIZ;
			}
			
			

			if (vOB == null ||!(AccountUtil.getVOBListFromGeneralParam().containsKey(vOB))) {
				throw new KSPException(TM370_errorCode);
			}
			if (isBearedAcc.equals(HESAP_TIPI_HAMILINE) && !vOB.equals(HAYIR))
				throw new KSPException(TM725_errorCode);

			if (!vOB.equals(HAYIR) && MKKDateTimeUtil.isBeforeDate(today, vobDate))
				throw new KSPException(TM719_errorCode, "Hesabın VOB bilgisi evet olmamalıdır.");

			if (vOB.equals(HAYIR) && StringUtils.isNotBlank(ncmCode))
				throw new KSPException(TM847_errorCode);
			NCMCode ncm = null;
			if (StringUtils.isNotBlank(ncmCode)) {
				ncm = AccountUtil.getNCMCode(ncmCode);
				if (null == ncm && !vOB.equals(HAYIR))
					throw new KSPException(TM848_errorCode);
			}

			SP spService = new SP();
			spService.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
			spService.put("USER_CODE", userCode);
			SP spOut = ServiceExecuter.execute(spService);
			String mbrUserOid = spOut.getAsString("USER_OID");

			Account account = create(mbrId, accNo, iBAN, accOpenRsnCode, accPrcssStatus, accBanStatus, accClass, custMbrId, prtfCode,
					invsmntFundMemberCode, trustCompanyMemberCode, accPartnershipType, isBearedAcc, jointType, vOB, yatirimciBlokaj, null != ncm ? ncm.getObjid() : "");

			if (null != account) {
				AccountUpdate accUpdate = new AccountUpdate();
				AccsInMbr aim = AccountUtil.getAccsInMbr(mbrId, accNo);
				accUpdate.setAccInMbr(aim);
				accUpdate.setNewAccBannedStat(account.getAccBannedStat());
				accUpdate.setNewAccDormantStat(account.getAccDormantStat());
				accUpdate.setNewAccOpStat(account.getAccOpStat());
				accUpdate.setNewAccountClass(account.getAccountClass());
				accUpdate.setNewPartnershipType(account.getAccPartnershipType());
				accUpdate.setNewYatirimciBlokaj(account.getYatirimciBlokaj());
				accUpdate.setNewVob(account.getVob());
				accUpdate.setNewReasonCode(account.getReasonCode());
				accUpdate.setNewJointAcc(account.getJointAcc());
				accUpdate.setNewAccOpStat(account.getAccOpStat());
				accUpdate.setUpdatedMemberByMbrIdOid(AccountUtil.getMember(sendMember));
				accUpdate.setMbrUserOid(mbrUserOid);
				accUpdate.setMsgIdOid(msgOID);
				accUpdate.setNewNcmCodeOid(null != ncm ? ncm.getObjid() : "");
				AccountLogOperation logOp = null;
				if (spin.existsKey("FROM_CSV")) {
					logOp = AccountUtil.getAccLogOperation(AccountConstants.ACC_LOG_OP_TH10_CSV);
				}
				else {
					logOp = AccountUtil.getAccLogOperation(AccountConstants.ACC_LOG_OP_TH10);
				}
				accUpdate.setOperation(logOp);
				session.save(accUpdate);

				if (pairWithDeletedAcc.equals("1"))
					pairWithDeletedAccsInv(account, delAcc, msgOID, seqNo, sender, sendMember, spin.existsKey("FROM_CSV"));

				if (spin.existsKey("FROM_CSV")) {
					String csvRow = spin.getAsString("CSV_ROW");
					MessageDetailUtil.createMessageDetailWithNewTrx(msgOID, seqNo, csvRow, null);
				}
				AccountUtil.makeNotification(_0000_errorCode, seqNo, msgOID, purpose, sendRef, sendMember, spin, false);

				session.flush();
			}
		}
		catch (Exception e) {
			if (spin.existsKey("FROM_CSV")) {
				String csvRow = spin.getAsString("CSV_ROW");
				MessageDetailUtil.createMessageDetailWithNewTrx(msgOID, seqNo, csvRow, e);
				AccountUtil.makeNotification(new KSPException(e).getCode(), seqNo, msgOID, purpose, sendRef, sendMember, spin, true);
			}

			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	/**
	 * Hesap yaratılır. İşlemci hesabı(7) açılırken, saklamcı kurum netleştirme havuz hesabı(16) otomatik olarak açılır.
	 * 
	 * @param mbrId
	 * @param accNo
	 * @param iBAN
	 * @param accOpenRsnCode
	 * @param accPrcssStatus
	 * @param accBanStatus
	 * @param accClass
	 * @param custMbrId
	 * @param prtfCode
	 * @param invsmntFundMemberCode
	 * @param trustCompanyMemberCode
	 * @param accPartnershipType
	 * @param isBearedAcc
	 * @param jointType
	 * @param vOB
	 * @return yaratılan hesap sınıfı
	 * @throws KSPException
	 */
	public static Account create(
			String mbrId,
			String accNo,
			String iBAN,
			String accOpenRsnCode,
			String accPrcssStatus,
			String accBanStatus,
			String accClass,
			String custMbrId,
			String prtfCode,
			String invsmntFundMemberCode,
			String trustCompanyMemberCode,
			String accPartnershipType,
			String isBearedAcc,
			String jointType,
			String vOB,
			String yatirimciBlokaj,
			String ncm) throws KSPException {

		Account account = null;
		Session session = null;
		try {
			Account acc = AccountUtil.getAccount(mbrId, accNo, true);
			if (null != acc) {
				MkkLogger.log(MkkLevel.WARN, "TH992: mbrId [ " + mbrId + " ] accNo [ " + accNo + " ]");
				throw new KSPException(TH992_errorCode, "Aynı Üye Hesap için kayıt girilemez.");
			}

			session = HibernateUtil.getSession();

			account = new Account();
			if (accClass.equals(ACENTE_ISLEMCI_SKLM_HSB)) {
				// create Account (ACCOUNTS)
				account.setCsdAccId(new BigDecimal(AccountUtil.getAccId()));
				account.setAccOpeningRsn(accOpenRsnCode);
				account.setAccBannedStat(NORMAL_ISLEM_YAPABILIR); // hesap
																	// yasaklılık
																	// durumu
				account.setJointAcc(jointType); // (TEKIL_HESAP); //hesap türü
												// (tekil,müşterek)
				account.setOpeningDate(new MKKDateTime(true).toDateString());// closingDate
				// null
				account.setAccOpStat(NORMAL);// hesap işlem durumu
				account.setAccPartnershipType(accPartnershipType);// oransal,
																	// muteselsil
				account.setAccType(HESAP_TIPI_HAMILINE); // hesap tipi
															// (nama,hamiline)
				account.setAccDormantStat(HESAP_HAREKETLI_HAMILINE_HESAP);
				account.setReasonCode(AccountUtil.getReasonCode(accOpenRsnCode));
				account.setAutoBlokageFlag(HAYIR);// Otomatik blokaj: N
				account.setPreferenceFlag(HAYIR);// Referanslı sistem tercihi :
													// N
				account.setVob(vOB);
				account.setNcm(ncm);
				account.setYatirimciBlokaj(yatirimciBlokaj);
				account.setRecordStatus(STATUS_ACTIVE);
				String accOid = ServiceExecuter.executeInNewTx(new SP().setServiceName(MksServiceEnum.ACCOUNT_GET_ACC_CLASS).put("ACC_CLASS", accClass))
						.getAsString("ACC_CLASS_OID");
				AccountClass accoutClass = session.get(AccountClass.class, accOid);
				account.setAccountClass(accoutClass);
				session.save(account);

				// create AccountInMember (ACCS_IN_MBRS)
				AccsInMbr accInMbr = new AccsInMbr();
				accInMbr.setMbrAccNo(accNo);
				accInMbr.setMbrAccStat(HESAP_ISLEM_DURUM_NORMAL);
				accInMbr.setIban(iBAN);
				accInMbr.setOpeningDate(new MKKDateTime(true).toDateString());
				if (accClass.equals(PRTFY_YTRMC_SKLM_HSB) || accClass.equals(PRTFY_YNTM_ISLEMCI_SKLM_HSB)) {
					accInMbr.setChMbrCode(prtfCode);
				}
				else if (accClass.equals(YTRMC_FONU_SKLM_HSB) || accClass.equals(YTRMC_FONU_ISLEMCI_SKLM_HSB)) {
					accInMbr.setChMbrCode(invsmntFundMemberCode);
				}
				else if (accClass.equals(YTRMC_ORTK_ISLEMCI_SKLM_HSB) || accClass.equals(YTRM_ORTK_SKLM_HSB)) {
					accInMbr.setChMbrCode(trustCompanyMemberCode);
				}
				Member mbr = AccountUtil.getMember(mbrId);
				Member custMbr = AccountUtil.getMember(custMbrId);
				accInMbr.setMemberByMbrIdOid(mbr);
				accInMbr.setMemberByCustdMbrIdOid(custMbr);
				accInMbr.setAccount(account);
				accInMbr.setRecordStatus(STATUS_ACTIVE);
				session.save(accInMbr);
				session.flush();
				// Saklamacı kurum için 16 numaralı hesap açılır.
				// recursive call
				Account poolAcc_16 = create(custMbrId, mbrId + "NETHVZ", "", NDN_KODU_NORMAL, NORMAL, NORMAL_ISLEM_YAPABILIR, SK_NETLESTIRME_HAVUZU,
						custMbrId, "", "", "", "", HESAP_TIPI_HAMILINE, TEKIL_HESAP, HAYIR, "0", ncm);

				// create CI_POOL
				CiPool ciPool_16 = new CiPool();
				ciPool_16.setIiMember(mbr);// aracı kurum
				ciPool_16.setCiMember(custMbr);// saklamacı kurum
				ciPool_16.setIiCiAccount(account);// aracı kurum işlemci hesabı
													// (acc_class = 7)
				ciPool_16.setCiPoolAccount(poolAcc_16);// saklamacı kurum
														// netleştirme havuzu
				ciPool_16.setRecordStatus(STATUS_ACTIVE);
				session.save(ciPool_16);

				// Saklamacı kurum için 26 numaralı hesap açılır.
				// recursive call
				Account poolAcc_26 = create(custMbrId, mbrId + "TEMHVZ", "", NDN_KODU_NORMAL, NORMAL, NORMAL_ISLEM_YAPABILIR, SK_TEMERRUT_HAVUZU,
						custMbrId, "", "", "", "", HESAP_TIPI_HAMILINE, TEKIL_HESAP, HAYIR, "0", ncm);

				// create CI_POOL
				CiPool ciPool_26 = new CiPool();
				ciPool_26.setIiMember(mbr);// aracı kurum
				ciPool_26.setCiMember(custMbr);// saklamacı kurum
				ciPool_26.setIiCiAccount(account);// aracı kurum işlemci hesabı
													// (acc_class = 7)
				ciPool_26.setCiPoolAccount(poolAcc_26);// saklamacı kurum
														// netleştirme havuzu
				ciPool_26.setRecordStatus(STATUS_ACTIVE);
				session.save(ciPool_26);
				session.flush();
			}
			else {
				// create Account (ACCOUNTS)
				account.setCsdAccId(new BigDecimal(AccountUtil.getAccId()));
				account.setAccOpeningRsn(accOpenRsnCode);
				account.setAccBannedStat(accBanStatus); // hesap yasaklılık
														// durumu
				account.setJointAcc(jointType); // hesap türü (tekil,müşterek)
				account.setOpeningDate(new MKKDateTime(true).toDateString());// closingDate
				// null
				account.setAccOpStat(accPrcssStatus);// hesap işlem durumu
				account.setAccPartnershipType(accPartnershipType);// oransal,
																	// muteselsil
				account.setAccType(isBearedAcc); // hesap tipi (nama,hamiline)
				account.setReasonCode(AccountUtil.getReasonCode(accOpenRsnCode));
				account.setAutoBlokageFlag(HAYIR);// Otomatik blokaj: N
				account.setPreferenceFlag(HAYIR);// Referanslı sistem tercihi :
													// N
				account.setVob(vOB);
				account.setNcm(ncm);
				account.setRecordStatus(STATUS_ACTIVE);
				account.setYatirimciBlokaj(yatirimciBlokaj);
				String accOid = ServiceExecuter.executeInNewTx(new SP().setServiceName(MksServiceEnum.ACCOUNT_GET_ACC_CLASS).put("ACC_CLASS", accClass))
						.getAsString("ACC_CLASS_OID");
				AccountClass accoutClass = session.get(AccountClass.class, accOid);
				account.setAccountClass(accoutClass);

				if (isBearedAcc.equalsIgnoreCase(HESAP_TIPI_HAMILINE) || accClass.equals(KSPConstants.TVSONBEHALF_HESABI)
						|| accClass.equals(KSPConstants.OSBA_CCP_TEMERRÜT_HESABI) || accClass.equals(KSPConstants.OSBA_NCCP_TEMERRÜT_HESABI))
					account.setAccDormantStat(HESAP_HAREKETLI_HAMILINE_HESAP);

				else if (isBearedAcc.equalsIgnoreCase(HESAP_TIPI_NAMA))
					account.setAccDormantStat(HESAP_HAREKETSIZ_KIMLIKSIZ_HESAP);

				session.save(account);

				// create AccountInMember (ACCS_IN_MBRS)
				AccsInMbr accInMbr = new AccsInMbr();
				accInMbr.setMbrAccNo(accNo);
				accInMbr.setMbrAccStat(HESAP_ISLEM_DURUM_NORMAL);
				accInMbr.setIban(iBAN);
				accInMbr.setOpeningDate(new MKKDateTime(true).toDateString());
				if (accClass.equals(PRTFY_YTRMC_SKLM_HSB) || accClass.equals(PRTFY_YNTM_ISLEMCI_SKLM_HSB)) {
					accInMbr.setChMbrCode(prtfCode);
				}
				else if (accClass.equals(YTRMC_FONU_SKLM_HSB) || accClass.equals(YTRMC_FONU_ISLEMCI_SKLM_HSB)) {
					accInMbr.setChMbrCode(invsmntFundMemberCode);
				}
				else if (accClass.equals(YTRMC_ORTK_ISLEMCI_SKLM_HSB) || accClass.equals(YTRM_ORTK_SKLM_HSB)) {
					accInMbr.setChMbrCode(trustCompanyMemberCode);
				}
				accInMbr.setMemberByMbrIdOid(AccountUtil.getMember(mbrId));
				accInMbr.setMemberByCustdMbrIdOid(AccountUtil.getMember(custMbrId));
				accInMbr.setAccount(account);
				accInMbr.setRecordStatus(STATUS_ACTIVE);
				try {
					session.save(accInMbr);
					session.flush();
				}
				catch (Exception e) {
					if (e.getCause() instanceof SQLIntegrityConstraintViolationException) {
						MkkLogger.log(MkkLevel.WARN, "TH10 >> Y014 error: ", e);
						throw new KSPException(Y014_errorCode, "Yatırımcı hesap numarası üyeye bağlı hesaplar arasında tanımlı olmamalıdır.");
					}
					else {
						ExceptionHandler.throwException(e);
					}
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return account;
	}

	/**
	 * CSV dosyasinda gelen her bir satırı hesap yaratmak için asenkron queue ya atar. Dosyada format hatası varsa işlem yapmadan hata döner. Hata yoksa tüm emirler asenkron queue'da toplanmis olur.
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_OPEN_ACCOUNT_CSV)
	public SP process_OPEN_ACC_CSV(SP spin) throws KSPException {
		SP spout = new SP();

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
		int csvRowCount = CsvUtil.getCsvRowCount(csvString);

		if (spin.existsKey("CSV"))
			spin.remove("CSV");

		AccountUtil.call_ACCESS_CONTROL_UPDATE_MESSAGE_ORDER_COUNT(msgOID, String.valueOf(csvRowCount));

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
		spService.put("SENDER_USER_OID", spin.getAsString("SENDER_USER_OID"));

		try {
			while (csv.readRecord()) {
				// 1,EKN,12345710,R,N,I,,10,BUM,,BMO,,A
				String seqNo = csv.get(0);// Order Index
				String mbrId = csv.get(1);// Hesap açan üye kodu
				String accNo = csv.get(2).toUpperCase();// Açılacak Hesap
														// Numarası
				String accOpenRsnCode = csv.get(3);// Hesap Açma Neden
													// Kodu(N/D/H): N:Normal,
													// D:Devir, H:Halka Arz
				String jointType = csv.get(4);// Hesap Türü (I/J): I:Tekil,
												// J:Müşterek
				String accClass = csv.get(5);// Hesap Sınıfı:
				String custMbrId = csv.get(6);// Saklamacı Üye Kodu: hesap
												// sınıfı 7, 8, 9, 10 için
												// girilecektir
				String invsmntFundMemberCode = csv.get(7);// Yatırım fonu
															// Takas Üye Kodu:
															// Hesap sınıfı 3
															// ve 8 için
															// girilecektir.
				String trustCompanyMemberCode = csv.get(8);// Yatırım
															// ortaklığı
															// takas üye
															// kodu: Hesap
															// Sınıfı 10 ve
															// 11 için
															// girilecektir.
				String prtfCode = csv.get(9);// Portföy Kodu : Hesap sınıfı
												// 2 ve 9 için girilecektir.
				String accPrcssStatus = csv.get(10);// Hesap işlem durumu
													// (A/S/P) : A:Aktif,
													// P:Pasif, S:Geçici
													// işlem yapamaz
				String vOB = csv.get(11);// VOB
				String accBanStatus = KIMLIKSIZ;
				String iBAN = csv.get(13);
				String ncm = csv.get(14);
				String registeredBearedAcc = "";// Hesap Tipi (R/B): R:Nama,
												// B:Hamiline
				String yatirimciBlokaj = csv.get(12); // Yatırımcı Blokaj 2
														// sinif icin

				AccountClass accountClass = new AccountClassModel().findAccountClassByCode(accClass);
				registeredBearedAcc = accountClass.getNomineeBearer();

				spService.put("ORDER_INDEX", seqNo);
				spService.put("MEMBER_ID", mbrId);
				spService.put("ACC_NO", accNo);
				spService.put("IBAN", iBAN);
				spService.put("ACC_OPEN_REASON_CODE", accOpenRsnCode);
				spService.put("ACC_PROCESS_STATUS", accPrcssStatus);
				spService.put("ACC_BAN_STATUS", accBanStatus);
				spService.put("VOB", vOB);
				spService.put("NCM", ncm);

				spService.put("ACC_CLASS", accClass);
				if (accClass.equals(ACENTE_ISLEMCI_SKLM_HSB) || accClass.equals(YTRMC_FONU_ISLEMCI_SKLM_HSB)
						|| accClass.equals(PRTFY_YNTM_ISLEMCI_SKLM_HSB) || accClass.equals(YTRMC_ORTK_ISLEMCI_SKLM_HSB)) {
					spService.put("CUSTD_MEMBER_ID", custMbrId);
				}
				else if (spService.existsKey("CUSTD_MEMBER_ID"))
					spService.remove("CUSTD_MEMBER_ID");

				if (accClass.equals(PRTFY_YTRMC_SKLM_HSB) || accClass.equals(PRTFY_YNTM_ISLEMCI_SKLM_HSB)) {
					spService.put("PORTFOLIO_CODE", prtfCode);
				}
				else if (spService.existsKey("PORTFOLIO_CODE"))
					spService.remove("PORTFOLIO_CODE");

				if (accClass.equals(YTRMC_FONU_SKLM_HSB) || accClass.equals(YTRMC_FONU_ISLEMCI_SKLM_HSB)) {// 3,8
					spService.put("INVESTMENT_FUND_MEMBER_CODE", invsmntFundMemberCode);// yatırım
					// fonu
				}
				else if (spService.existsKey("INVESTMENT_FUND_MEMBER_CODE"))
					spService.remove("INVESTMENT_FUND_MEMBER_CODE");
				if (accClass.equals(YTRMC_ORTK_ISLEMCI_SKLM_HSB) || accClass.equals(YTRM_ORTK_SKLM_HSB)) {// 10,11
					spService.put("TRUST_COMPANY_MEMBER_CODE", trustCompanyMemberCode);// yatırım
					// ortaklığı
				}
				else if (spService.existsKey("TRUST_COMPANY_MEMBER_CODE"))
					spService.remove("TRUST_COMPANY_MEMBER_CODE");

				spService.put("REGISTERED_BEARED_ACC", registeredBearedAcc);

				if (jointType.equals(MUSTEREK_HESAP)) {
					spService.put("ACC_PARTNERSHIP_TYPE", ORTAKLIK_TIPI_ORANSAL);
				}
				else if ((jointType.equals(TEKIL_HESAP) || registeredBearedAcc.equals(HESAP_TIPI_HAMILINE))
						&& spService.existsKey("ACC_PARTNERSHIP_TYPE"))
					spService.remove("ACC_PARTNERSHIP_TYPE");

				spService.put("ACC_JOINT_TYPE", jointType);

				if (yatirimciBlokaj.equals("0"))
					yatirimciBlokaj = HAYIR;
				else if (yatirimciBlokaj.equals("1"))
					yatirimciBlokaj = EVET;
				spService.put("YATIRIMCI_BLOKAJ", yatirimciBlokaj);
				spService.setServiceName(MksServiceEnum.ACCOUNT_OPEN_ACC);
				// servisin CSV ile cagrildigini belirtir. Ekrandan gelirken bu
				// parametre sp icinde olmayacaktir.
				spService.put("FROM_CSV", "true");
				spService.put("CSV_ROW", csv.getRawRecord());
				ServiceExecuter.executeInQueue(spService, JMSConstants.WEBLOGIC_JMS_ACCOUNT_QUEUE);

			}
		}
		catch (IOException e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			if (csv != null) {
				csv.close();
			}
		}
		return spout;
	}

	private static void pairWithDeletedAccsInv(Account acc, DeletedAccounts delAcc, String msgOID, String seqNo, String sendRef, String sendMember,
			boolean fromCsv) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			String delAccPartnershipType = (StringUtils.isEmpty(delAcc.getAccPartnershipType())) ? "" : delAcc.getAccPartnershipType();
			String newAccPartnershipType = (StringUtils.isEmpty(acc.getAccPartnershipType())) ? "" : acc.getAccPartnershipType();

			if (seqNo == null || seqNo.equals("") || seqNo.equals("0") || Long.parseLong(seqNo) <= 0)
				seqNo = "1";

			if ((StringUtils.isBlank(delAccPartnershipType) && StringUtils.isNotEmpty(newAccPartnershipType)) ||
					(StringUtils.isEmpty(newAccPartnershipType) && StringUtils.isNotEmpty(delAccPartnershipType)))
				throw new KSPException(TM585_errorCode,
						"Hesap türü daha önceden aynı hesap numarası ile açılmış ve silinmiş olan hesabın türü ile aynı olmalıdır.");

			// 5 7 9 dan farkliysa
			String accClass = acc.getAccountClass().getAccClass();
			String delAccClass = delAcc.getAccountClass().getAccClass();
			boolean isAccountClass579 = false;
			if (delAccClass.equals(accClass)) {
				if (accClass.equals(HALKA_ARZ) || accClass.equals(ACENTE_ISLEMCI_SKLM_HSB) || accClass.equals(PRTFY_YNTM_ISLEMCI_SKLM_HSB)) {
					if ((delAccClass.equals(YTRMC_SKLM_HSB)
							|| delAccClass.equals(PRTFY_YTRMC_SKLM_HSB)
							|| delAccClass.equals(YTRMC_FONU_SKLM_HSB)
							|| delAccClass.equals(AK_PORTFOY_HESABI)
							|| delAccClass.equals(HALKA_ARZ)
							|| delAccClass.equals(IHRACCI_ORTAK_HESABI)
							|| delAccClass.equals(YTRM_ORTK_SKLM_HSB)
							|| delAccClass.equals(YTRMC_FONU_ISLEMCI_SKLM_HSB)
							|| delAccClass.equals(YTRMC_ORTK_ISLEMCI_SKLM_HSB))) {
						throw new KSPException(TM950_errorCode,
								"Hesap sınıfı 5,7 veya 9  ise daha önceden aynı hesap numarası ile açılmış ve silinmiş olan hesabın sınıfı 5,7 veya 9 olmalıdır.");
					}
				}
			}

			if (accClass.equals(HALKA_ARZ) || accClass.equals(ACENTE_ISLEMCI_SKLM_HSB) || accClass.equals(PRTFY_YNTM_ISLEMCI_SKLM_HSB))
				isAccountClass579 = true;

			String qStr = "from DeletedAccountsInvestors dai where dai.deletedAccounts.objid =:delAccOid";
			Query<?> query = session.createQuery(qStr);
			query.setParameter("delAccOid", delAcc.getObjid());
			List list = query.list();
			Member mbr = session.get(Member.class, delAcc.getMbrIdOid());

			if (list.size() == 0 && !isAccountClass579)
				throw new KSPException(TM903_errorCode, "Daha önce silinen hesap numarası için dormant_acc_invs listesinde kayıt olmalıdır.");

			if (KIMLIKSIZ.equals(acc.getAccBannedStat())) {
				acc.setAccBannedStat(NORMAL_ISLEM_YAPABILIR);
			}

			acc.setAccDormantStat(HESAP_HAREKETLI_SICILLI_HESAP);
			session.update(acc);

			AccsInMbr accsInMbr = null;

			for (int i = 0; i < list.size(); i++) {
				DeletedAccountsInvestors delAccInv = (DeletedAccountsInvestors) list.get(i);
				if (delAccInv.getInvestor().getInvStat().equals(PASIF))
					throw new KSPException(TM581_errorCode, "Sicil pasif olmamalıdır.");
				SP spTemp = new SP();
				spTemp.put("INV_OID", delAccInv.getInvestor().getObjid());
				spTemp
						.setServiceName(MksServiceEnum.SERVICE_IF_BANKRUPT_IS_INVESTOR_HAS_RECORD);
				spTemp = ServiceExecuter.execute(spTemp);

				if (spTemp.get("EXIST").toBoolean())
					throw new KSPException(ErrorConstants.TM566_errorCode,
							"Sicil için iflas kaydı bulunduğundan, eşleştirme işlemi yapılamaz");

				spTemp.clear();

				AccountIdentity aIdentity = new AccountIdentity();
				aIdentity.setAccount(acc);
				aIdentity.setInvestor(delAccInv.getInvestor());
				aIdentity.setMatchDate(delAccInv.getMatchDate());
				aIdentity.setMember(mbr);
				aIdentity.setPartnerPct(delAccInv.getPartnerPct());
				aIdentity.setMsgIdOid(msgOID);
				session.save(aIdentity);

				if (i == 0) {
					// Demormalized update of AccsInMbrs for Title
					Query<?> query2 = session.createQuery("select aim "
							+ "from AccsInMbr aim "
							+ "where aim.mbrAccNo = :accountNo "
							+ "and aim.memberByMbrIdOid.objid = :memberOid");
					query2.setParameter("accountNo", delAccInv.getDeletedAccounts().getMbrAccNo());
					query2.setParameter("memberOid", delAccInv.getDeletedAccounts().getMbrIdOid());

					List list2 = query2.list();
					if (list2.size() > 0) {
						accsInMbr = (AccsInMbr) list2.get(0);
						String title = null;
						if (delAccInv.getInvestor().getGercekTuzel().equals(KIMLIK_GERCEK)) {
							title = delAccInv.getInvestor().getFirstName() + " "
									+ delAccInv.getInvestor().getLastName();
						}
						else {
							title = delAccInv.getInvestor().getTitle();
						}

						if (list.size() > 1) {
							title += " (Müşterek)";
						}

						if (title.length() > 100) {
							title = title.substring(0, 100);
						}

						accsInMbr.setTitle(title);
						session.update(accsInMbr);
					}
				}

				AccountUpdate au = new AccountUpdate();
				au.setMbrUserOid(AccountUtil.call_ACCESS_CONTROL_GET_DEFINED_USER_BY_USER_CODE(sendRef).getAsString("USER_OID"));
				au.setMsgIdOid(msgOID);
				au.setUpdatedMemberByMbrIdOid(AccountUtil.getMember(sendMember));
				AccountLogOperation logOp = AccountUtil.getAccLogOperation(
						AccountConstants.ACC_LOG_OP_TH26);
				au.setOperation(logOp);
				au.setAccInMbr(accsInMbr);

				au.setOldInvestor(null);
				au.setNewInvestor(aIdentity.getInvestor());
				au.setOldPartnerPct(null);
				au.setNewPartnerPct(aIdentity.getPartnerPct());
				session.save(au);

				SP notifSP = new SP();
				notifSP.put("MEMBER_ID", sendMember);
				notifSP.put("ACCOUNT_NO", delAccInv.getDeletedAccounts().getMbrAccNo());
				notifSP.put("INVESTOR_FIRST_NAME", delAccInv.getInvestor().getFirstName());
				notifSP.put("INVESTOR_LAST_NAME", delAccInv.getInvestor().getLastName());
				notifSP.put("INVESTOR_TITLE", delAccInv.getInvestor().getTitle());
				notifSP.put("REGISTRY_NO", delAccInv.getInvestor().getRegistryNo());
				notifSP.put("TAX_NO", delAccInv.getInvestor().getTaxNo());
				notifSP.put("ERROR_CODE", _0000_errorCode);
				notifSP.put("TYPE", KSPConstants.HESAP);
				notifSP.put("PURPOSE", AccountConstants.PURPOSE_CREATE_ACCOUNT_IDENTITY);
				notifSP.put("MESSAGE_OID", msgOID);
				notifSP
						.put("MSG_SEQ_NO", seqNo);
				notifSP.put("SENDER_MEMBER", MKK_CODE);
				notifSP.put("SENDER_REFERENCE", "");
				notifSP.put("ORDER_INDEX", seqNo);
				// Default channel Screen
				notifSP.put("MSG_CHANNEL",
						(fromCsv) ? "CSV" : "SCR");
				notifSP.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
				try {
					ServiceExecuter.execute(notifSP);
				}
				catch (Exception e) {
					throw new KSPException(e);
				}
			}
			/**
			 * Vob bildirimi yapılır.
			 */
			if (acc.getVob() != null && !acc.getVob().equals(HAYIR) && accsInMbr != null) {
				SP vobSP = new SP();
				vobSP.put("SEQ_NO", seqNo);
				vobSP.put("MESSAGE_OID", msgOID);
				vobSP.put("SENDER_REFERENCE", sendRef);
				vobSP.put("SENDER_MEMBER", sendMember);
				TH16.vobRegistryNoNotification(accsInMbr.getMemberByMbrIdOid().getMbrId(), accsInMbr.getMbrAccNo(), acc, vobSP);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}
}