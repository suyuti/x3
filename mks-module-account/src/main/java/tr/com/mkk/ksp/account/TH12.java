package tr.com.mkk.ksp.account;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.internal.AccountConstants;
import tr.com.mkk.ksp.account.internal.AccountUtil;
import tr.com.mkk.ksp.account.orm.Account;
import tr.com.mkk.ksp.account.orm.AccountLogOperation;
import tr.com.mkk.ksp.account.orm.AccountUpdate;
import tr.com.mkk.ksp.account.orm.AccsInMbr;
import tr.com.mkk.ksp.account.orm.TempAccsInMbr;
import tr.com.mkk.ksp.account.orm.TempAddress;
import tr.com.mkk.ksp.account.orm.TempInvestor;
import tr.com.mkk.ksp.common.JdbcUtil;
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
import tr.com.mkk.ksp.core.constants.BaseConstants;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.ksp.securities.orm.NCMCode;

/**
 * Yatırımcı hesap güncelleme işlemleri yapılır.
 * 
 * @author fseyhan, surav
 */
@Component(name = MksComponent.Account)
public class TH12 implements KSPConstants, ErrorConstants {
	/**
	 * Hesap güncelleme geçerlilik kontrolu yapar.
	 * 
	 * @param spin
	 * @throws KSPException
	 */
	public static void updateAccValidator(SP spin) throws KSPException {
	}

	/**
	 * Tanımlı olan hesap bilgilerini günceller.
	 * 
	 * @param spBag girdi parametrelerini tutan HashMap nesnesi
	 * @return çıktı parametrelerini tutan HashMap nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_UPDATE_ACC, validatorMethod = "updateAccValidator", queueName = "ACCOUNT_QUEUE")
	public SP processOrder_UPDATE_ACC(SP spBag) throws KSPException {
		Session session = null;
		String seqNo = "";
		String msgOID = "";
		String purpose = "";
		String sendRef = "";
		String sendMember = "";
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet result = null;
		try {
			session = HibernateUtil.getSession();

			msgOID = spBag.getAsString("MESSAGE_OID");
			sendMember = spBag.getAsString("SENDER_MEMBER");
			purpose = spBag.getAsString("PURPOSE");
			seqNo = spBag.existsKey("ORDER_INDEX") ? spBag.get("ORDER_INDEX").toString() : "0";
			sendRef = spBag.existsKey("SENDER_REFERENCE") ? spBag.getAsString("SENDER_REFERENCE") : "";

			String mbrId = spBag.get("MEMBER_ID").toString();
			String accNo = spBag.get("ACC_NO").toString();
			String ncmCode = spBag.existsKey("NCM") ? spBag.get("NCM").toString() : "";

			String accPrcssStatus = spBag.existsKey("ACC_PROCESS_STATUS") ? spBag.get("ACC_PROCESS_STATUS").toString() : "";
			String custMbrId = spBag.existsKey("CUSTD_MEMBER_ID") ? spBag.get("CUSTD_MEMBER_ID").toString() : "";
			String iBAN = spBag.existsKey("IBAN") ? spBag.get("IBAN").toString() : "";
			String msgChannel = spBag.existsKey("MSG_CHANNEL") ? spBag.get("MSG_CHANNEL").toString() : "";
			String accBanStatus = spBag.existsKey("ACC_BAN_STATUS") ? spBag.get("ACC_BAN_STATUS").toString() : "";
			String prtfCode = spBag.existsKey("PORTFOLIO_CODE") ? spBag.get("PORTFOLIO_CODE").toString() : "";
			String invsmntFundMemberCode = spBag.existsKey("INVESTMENT_FUND_MEMBER_CODE") ? spBag.get("INVESTMENT_FUND_MEMBER_CODE").toString() : "";
			String trustCompanyMemberCode = spBag.existsKey("TRUST_COMPANY_MEMBER_CODE") ? spBag.get("TRUST_COMPANY_MEMBER_CODE").toString() : "";
			String userCode = spBag.get("SENDER").toString();
			String vOB = spBag.existsKey("VOB") ? spBag.get("VOB").toString() : "";
			boolean noChangeNcm = StringUtils.isEmpty(ncmCode) && !spBag.existsKey("FROM_SCREEN") ? true : false;

			Account acc = AccountUtil.getAccount(mbrId, accNo, true);

			if (acc == null) {
				throw new KSPException(Y001_errorCode, "Yatırımcı hesap numarası üyeye bağlı hesaplar arasında tanımlı olmalıdır");
			}

			/*
			 * PRT-16875 issuesuna istinaden asagidaki 3 alanda benzer degisiklikler yapilmistir. WS'e gelen XML'de bu alanlar bulunmadigi icin eger hesabin mevcut degeri null degil ise mevcut deger
			 * korunur, mevcut deger null ise bosluk atilir
			 */

			String yatirimciBlokaj = spBag.existsKey("YATIRIMCI_BLOKAJ") ? spBag.get("YATIRIMCI_BLOKAJ").toString()
					: null != acc.getYatirimciBlokaj() ? acc.getYatirimciBlokaj() : "";
			String accJointType = spBag.existsKey("ACC_JOINT_TYPE") ? spBag.get("ACC_JOINT_TYPE").toString()
					: null != acc.getJointAcc() ? acc.getJointAcc() : "";
			String accPrtnrType = accJointType.equals(MUSTEREK_HESAP) ? ORTAKLIK_TIPI_ORANSAL : "";
			SP authBag = AccountUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(userCode, mbrId, KSPConstants.HESAP, purpose);
			if (!sendMember.equals(KSPConstants.TAKASBANK_CODE)) {
				if (!(!StringUtils.equals(acc.getAccBannedStat(), accBanStatus) && sendMember.equals(KSPConstants.MKK_CODE) && StringUtils.equals(acc.getAccOpStat(), accPrcssStatus))) {
					if (authBag.isEmpty()) {
						throw new KSPException(MY04_errorCode, "Kullanıcının hesap güncelleme yetkisi olmalıdır.");
					}
				}
			}
			String userType = AccountUtil.call_ACCESS_CONTROL_GET_DEFINED_USER(userCode);

			SP valBag = new SP();
			valBag.put("MEMBER_ID", mbrId);
			valBag.put("ACC_NO", accNo);
			valBag.put("USER_TYPE", userType);
			valBag.put("MSG_TYPE", KSPConstants.HESAP);
			valBag.put("MSG_FUNCTION", AccountConstants.PURPOSE_UPDATE_ACCOUNT);
			valBag.put("SEND_OR_RECEIVE", SENDER);
			// VALIDATE ACCOUNT
			AccountUtil.validateAccount(valBag);
			session.refresh(acc);

			// hesap sınıfını bul
			String accClass = acc.getAccountClass().getAccClass();

			if (spBag.existsKey("ONLINE_INTEGRATION") && !(accClass.equals("1") || accClass.equals("2") || accClass.equals("4") || accClass.equals("6")))
				throw new KSPException(TH976_errorCode,
						"TH976:Online Entegrasyon kanalından sadece Hesap Sınıfı 1, 2, 4, 6 olan hesaplar güncellenebilir.");

			/*
			 * Hesap sinifi otomatik havuz hesabi ise TM586 hata mesaji verilir
			 */
			int accClassIntValue = Integer.parseInt(accClass);
			if (accClassIntValue >= Integer.parseInt(AK_TAKAS_HAVUZ_HESABI) && accClassIntValue != Integer.parseInt(YMSK_GLOBAL_HESAP) && accClassIntValue != Integer.parseInt(TEMINAT_VARLIKLI_IHRAC))
				throw new KSPException(TM586_errorCode,
						"Söz konusu hesap sınıfları otomatik açılmış olup, manual açılması veya güncellenmesi mümkün değildir.");

			// eski VOB değeri
			String preVOB = acc.getVob() == null ? "" : acc.getVob();
			MKKDateTime today = new MKKDateTime(true);
			String vobActivationDate = CacheUtil.getGeneralParamByKeyCode("ACCOUNT_VOB_ACTIVATION_DATE", "20991010").getKeyValue();
			MKKDateTime vobDate = new MKKDateTime(vobActivationDate);

			if (acc.getAccType().equals(HESAP_TIPI_HAMILINE) && !vOB.equals(HAYIR))
				throw new KSPException(TM725_errorCode, "Hesap hamiline ise VOB bilgisi evet olmamalıdır.");

			if (!vOB.equals(HAYIR) && MKKDateTimeUtil.isBeforeDate(today, vobDate))
				throw new KSPException(TM719_errorCode, "Hesabın VOB bilgisi evet olmamalıdır.");

			if (StringUtils.isNotBlank(iBAN)) {
				SP memberSP = new SP();
				memberSP.put("MEMBER_ID", mbrId);
				memberSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
				memberSP = ServiceExecuter.execute(memberSP);

				// Y318 Yalnızca üye tipi banka olan üyeler IBAN iletebilmektedir kontrolü
				if (!memberSP.getAsString("MBR_CLASS_CODE").equals(KSPConstants.ARACI_KURULUS)
						|| !(memberSP.getAsString("MBR_TYPE_CODE").equals(KSPConstants.BANKA) || memberSP.getAsString("MBR_TYPE_CODE").equals(KSPConstants.KATILIM_BANKASI)))
					throw new KSPException(Y318_errorCode, "Yalnızca üye tipi banka olan üyeler IBAN iletebilmektedir.");

				AccsInMbr aim = AccountUtil.getAccsInMbr(mbrId, accNo);
				boolean isIBANExists = AccountUtil.isIBANExist(iBAN);
				if (isIBANExists && (((aim.getIban() != null) && !aim.getIban().equals(iBAN)) || (aim.getIban() == null))) {
					// if ( (aim.getIban() != null) && !
					// aim.getIban().equals(iBAN) && isIBANExists) {
					throw new KSPException(Y070_errorCode, "IBAN Kodu sistemde tanımlı olmamalıdır.");
				}

				SP temp = new SP();
				temp.put("IBAN", iBAN);
				temp.setServiceName(MksServiceEnum.COMMONS_VALIDATE_IBAN);
				ServiceExecuter.execute(temp);
			}

			if (!(iBAN.equals(IBAN_DELETE_CHAR) && spBag.existsKey("FROM_CSV"))) {
				if (!iBAN.equals("")) {
					if (iBAN.length() > 26)
						throw new KSPException(TM599_errorCode,
								"IBAN Numarası TR ile başlamalı, A-Z,0-9 karakterlerinden oluşmalı ve 26 hane uzunluğunda olmalıdır.");
					if (!iBAN.matches("TR[a-zA-Z0-9]{24}"))
						throw new KSPException(TM599_errorCode,
								"IBAN Numarası TR ile başlamalı, A-Z,0-9 karakterlerinden oluşmalı ve 26 hane uzunluğunda olmalıdır.");
				}
			}

			String tmp = spBag.existsKey("YATIRIMCI_BLOKAJ") ? spBag.getAsString("YATIRIMCI_BLOKAJ") : "";
			if (accClass.equals(PRTFY_YTRMC_SKLM_HSB)) {
				if (spBag.existsKey("FROM_CSV")) {
					if (!(tmp.equals("") || tmp.equals(EVET) || tmp.equals(HAYIR))) {
						throw new KSPException(TM385_errorCode,
								"Yatırımcı blokaj sahasindaki değer, 2 sınıfındaki hesaplar için E veya H olmalıdır.");
					}
				}
				else if (!(tmp.equals("") || tmp.equals(EVET) || tmp.equals(HAYIR)))
					throw new KSPException(TM385_errorCode, "Yatırımcı blokaj sahasindaki değer, 2 sınıfındaki hesaplar için E veya H olmalıdır.");
			}
			else {
				if (!tmp.equals(""))
					throw new KSPException(TM385_errorCode, "Yatırımcı blokaj sahasindaki değer, 2 sınıfı dışındaki hesaplar için boş olmalıdır.");
			}

			if (!accPrcssStatus.equals("")) {
				if (!(accPrcssStatus.equals(GECICI) || accPrcssStatus.equals(NORMAL) || accPrcssStatus.equals(KAPALI))) {
					throw new KSPException(Y115_errorCode, "Bildirildiyse, Hesap İşlem durumu S, A veya P olmalıdır.0");
				}

				if (accPrcssStatus.equals(KAPALI)) {

					BigDecimal sumBalance = AccountUtil.call_INSTRUCTION_GET_BALANCE(acc.getObjid());
					if (!(sumBalance.compareTo(new BigDecimal(-1)) == 0 || sumBalance.compareTo(new BigDecimal(0)) == 0)) {
						throw new KSPException(B024_errorCode, "Hesabın Bakiyesi olmamalıdır");
					}
					if (AccountUtil.call_MKK_RT_IS_ACCOUNT_IN_PL_ENTRY(acc.getObjid())) {
						throw new KSPException(TM89_errorCode,
								"Kapatılmak istenen hesap RT İşlem Listesinde “gönderen hesap” olarak yer almamalıdır");
					}

					if (ServiceExecuter
							.execute(new SP().setServiceName(MksServiceEnum.MKK_INST_IS_ACC_ALIVE_IN_INST).put("MKK_INST_ACC_OID", acc.getObjid()))
							.get("MKK_INST_EXIST").toBoolean()) {
						throw new KSPException(Y116_errorCode, "Sistemde, kapatılmak istenen hesabın yer aldığı yaşayan talimat olmamalıdır");
					}

					AccsInMbr aim = AccountUtil.getAccsInMbr(mbrId, accNo);
					Member mem = AccountUtil.getMember(mbrId);
					Query<?> query = session.createQuery("select oc from OhspContractMap oc " +
							"where oc.lendMbrCodeOid =:lendMbrCodeOid " +
							"and oc.lendAccountNoOid =:lendAccountNoOid " +
							"and oc.contractStateCode =:contractStateCode ");
					query.setParameter("lendMbrCodeOid", mem.getObjid());
					query.setParameter("lendAccountNoOid", aim.getAccount().getObjid());
					query.setParameter("contractStateCode", KSPConstants.OHSP_CONTRACT_STATE_OPEN);
					List list = query.list();
					if (list.size() > 0) {
						throw new KSPException(ErrorConstants.TM009_errorCode,
								"Açık ödünce konu bir hesabın AK hesap işlem durumunun P-Kapalı olarak güncellenemez.");
					}
				}
			}

			if (accPrcssStatus.equals(GECICI) && acc.getAccOpStat().equals(NORMAL)) {
				// A -> değişikliği
				SP spout = ServiceExecuter.execute(new SP().setServiceName(MksServiceEnum.MKK_INST_FIND_INSTRUCTION_BY_ACCOUNT_OID)
						.put("ACC_OID", acc.getObjid()).put("FROM_TH12", "true"));
				if (spout.existsKey("INST_TABLE", 0, "INST_OID")) {
					throw new KSPException(TM366_errorCode, "Hesaba ait çıkış bekleyen yaşayan talimat olmamalıdır.");
				}
			}

			if (!accBanStatus.equals("")) {
				if (!(accBanStatus.equals(NORMAL_ISLEM_YAPABILIR) || accBanStatus.equals(GECICI_ISLEM_YAPAMAZ) ||
						accBanStatus.equals(IFLAS) || accBanStatus.equals(TASFIYE) ||
						accBanStatus.equals(KIMLIKSIZ) || accBanStatus.equals(ISLEM_YASAKLI))) {
					throw new KSPException(Y117_errorCode, "Bildirildiyse, Hesap yasaklılık durumu M,N,T,I,K veya Y olmalıdır.");
				}
				if (accBanStatus.equals(KIMLIKSIZ)) {
					if (acc.getAccountIdentities().size() > 0 || AccountUtil.getTempAccInMbr(mbrId, accNo, "") != null) {
						throw new KSPException(Y157_errorCode,
								"Bildirilen yasaklılık durumu “K:Kimliksiz” ise ACCOUNT_IDENTITIES veya EŞLEŞME BEKLEYEN HESAP (TEMP ACCOUNT IN MEMBERS) listesinde hesap için kayıt bulunmamalıdır.");
					}
				}
			}
			if (!prtfCode.equals("")) {
				if (!AccountUtil.call_SECURITIES_PORTF_CODE_DEFINED(prtfCode)) {
					throw new KSPException(TM359_errorCode,
							"Hesap Sınıfı 2 veya 9 ise Portföy kodu sahası MBR_PORTFOLIOS tablosunda tanımlanmış olmalıdır.");
				}
				String prtfMbrIdOid = "";
				if (accClass.equals(PRTFY_YTRMC_SKLM_HSB)) {
					prtfMbrIdOid = AccountUtil.getMember(mbrId).getObjid();
				}
				else {
					prtfMbrIdOid = AccountUtil.getMember(custMbrId).getObjid();
				}

				if (!AccountUtil.call_SECURITIES_PORTFCODE_DEFINED_BYMEMBER(prtfCode, prtfMbrIdOid))
					throw new KSPException(TM390_errorCode,
							"Hesap Sınıfı 2 veya 9 ise Portföy kodu sahası MBR_PORTFOLIOS tablosunda hesabın açılmış olduğu üye için tanımlanmış olmalıdır.");

				// Eger hesap sinifi degistirilmek istenmisse yapilacak
				// Hesap sinifi degistirilmek istenmedigi halde Y094 hatasina
				// girmektedir.
				// Bu yuzden bu kontroller hesap sinif degisikligi istenmemisse
				// yapilmayacak
				if (!acc.getAccountClass().getAccClass().equals(accClass) && !accClass.equals("")) {
					if (!(accClass.equals(PRTFY_YTRMC_SKLM_HSB) || accClass.equals(PRTFY_YNTM_ISLEMCI_SKLM_HSB))) {// 2,9
						throw new KSPException(Y119_errorCode, "Portföy kodu bildirildiyse Hesap sınıfı 2 veya 9 olmalıdır.");
					}

					if (accClass.equals(PRTFY_YNTM_ISLEMCI_SKLM_HSB)) {// 9
						if (AccountUtil.getMbrAccByClassAndCodeAndCustMbrId(mbrId, PRTFY_YNTM_ISLEMCI_SKLM_HSB, prtfCode, custMbrId) != null) {
							throw new KSPException(Y094_errorCode,
									"Hesap sınıfı 9 için üyede bulunan hesaplar arasında aynı saklamacı kodu ve aynı portföy koduna sahip 9 sınıflı hesap olmamalıdır..");
						}
					}
				}

			}
			if (!invsmntFundMemberCode.equals("")) {
				// Eger hesap sinifi degistirilmek istenmisse yapilacak
				// Hesap sinifi degistirilmek istenmedigi halde Y122 hatasina
				// girmektedir.
				// Bu yuzden bu kontroller hesap sinif degisikligi istenmemisse
				// yapilmayacak
				if (!acc.getAccountClass().getAccClass().equals(accClass) && !accClass.equals("")) {
					if (!(accClass.equals(YTRMC_FONU_SKLM_HSB) || accClass.equals(YTRMC_FONU_ISLEMCI_SKLM_HSB))) {// 3,8
						throw new KSPException(Y120_errorCode, "Yatırım fonu takas üye kodu bildirildiyse hesap sınıfı 3 veya 8 olmalıdır.");
					}

					if (accClass.equals(YTRMC_FONU_SKLM_HSB)) {
						if (AccountUtil.getMbrAccByClassAndCode("", YTRMC_FONU_SKLM_HSB, invsmntFundMemberCode) != null) {
							throw new KSPException(Y122_errorCode,
									"Hesap sınıfı 3 için sistemde bulunan hesaplar arasında aynı yatırım fonu takas üye koduna sahip YTRMC_FONU_SKLM_HSB(3) hesap olmamalıdır.");
						}
					}
					if (accClass.equals(YTRMC_FONU_ISLEMCI_SKLM_HSB)) {
						Member sysCustMbr = AccountUtil.getMbrIdByClassAndCode(YTRMC_FONU_SKLM_HSB, invsmntFundMemberCode);
						String sysCustMbrId = sysCustMbr != null ? sysCustMbr.getMbrId() : "";
						if (!custMbrId.equals(sysCustMbrId)) {
							throw new KSPException(Y153_errorCode,
									"Hesap sınıfı 8 için saklamacı üye kodu bilgisi sistemden bulunana (üye kodu aynı yatırım fonu takas üye koduna sahip, 3 hesap sınıfında açılmış bulunan hesabın açıldığı üye kodu) eşit olmalıdır.");
						}
						if (AccountUtil.getMbrAccByClassAndCode(mbrId, YTRMC_FONU_ISLEMCI_SKLM_HSB, invsmntFundMemberCode) != null) {
							throw new KSPException(Y122_errorCode,
									"Hesap sınıfı 8 için üyede bulunan hesaplar arasında, aynı yatırım fonu takas üye koduna sahip YTRMC_FONU_ISLEMCI_SKLM_HSB(8) hesap olmamalıdır.");
						}
						Account account = AccountUtil.getMbrAccByClassAndCode(custMbrId, YTRMC_FONU_SKLM_HSB, invsmntFundMemberCode);
						if (account == null || account.getAccountIdentities().isEmpty()) {
							throw new KSPException(TM363_errorCode,
									"Hesap sınıfı 8 için, aynı yatırım fonu takas üye koduna sahip 3 hesap sınıfında açılmış bulunan hesap eşleşmiş olmalıdır.");
						}
					}
				}
			}

			if (!trustCompanyMemberCode.equals("")) {// yatırım ortaklığı takas
														// üye kodu
				// Eger hesap sinifi degistirilmek istenmisse yapilacak
				// Hesap sinifi degistirilmek istenmedigi halde Y114 hatasina
				// girmektedir.
				// Bu yuzden bu kontroller hesap sinif degisikligi istenmemisse
				// yapilmayacak
				if (!acc.getAccountClass().getAccClass().equals(accClass) && !accClass.equals("")) {
					if (!(accClass.equals(YTRMC_ORTK_ISLEMCI_SKLM_HSB) || accClass.equals(YTRM_ORTK_SKLM_HSB))) {// 10,11
						throw new KSPException(Y121_errorCode, "Yatırım Ortaklığı Takas Üye Kodu bildirildiyse Hesap sınıfı 10 veya 11 olmalıdır.");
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
				}
			}

			// Hesap türü veya ortaklık türü sahalarında güncelleme yapılmışsa
			// (PRT-12887)
			String oldAccJointType = null != acc.getJointAcc() ? acc.getJointAcc() : "";
			String oldAccPrtnrType = null != acc.getAccPartnershipType() ? acc.getAccPartnershipType() : "";

			boolean sicilAlmamis = true;
			boolean musterekTekSicil = true;

			if (!"".equals(accJointType) && !accJointType.equals(oldAccJointType)) {
				Iterator it = acc.getAccountIdentities().iterator();
				if (it.hasNext())
					sicilAlmamis = false;
				if (TEKIL_HESAP.equals(accJointType)) {
					if (acc.getAccountIdentities().size() > 1)
						musterekTekSicil = false;
				}
				if (!sicilAlmamis && !musterekTekSicil)
					throw new KSPException(TM613_errorCode, "Hesap sicil almamış olmalıdır.");
			}
			if (!accPrtnrType.equals("") && !accPrtnrType.equals(oldAccPrtnrType)) {

				Iterator it = acc.getAccountIdentities().iterator();
				if (it.hasNext())
					throw new KSPException(TM613_errorCode, "Hesap sicil almamış olmalıdır.");
			}

			if (!"".equals(accJointType) && (!accJointType.equals(oldAccJointType) || !accPrtnrType.equals(oldAccPrtnrType))) {
				// Hesap yasaklılık durumu kimliksiz (K) veya normal işlem
				// yapabilir (N) olmalıdır.
				String accBannedStat = null != acc.getAccBannedStat() ? acc.getAccBannedStat() : "";
				if (!(KIMLIKSIZ.equals(accBannedStat) || NORMAL_ISLEM_YAPABILIR.equals(accBannedStat)))
					throw new KSPException(TM614_errorCode, "Hesap yasaklılık durumu ‘kimliksiz’ veya ‘normal işlem yapabilir’ olmalıdır.");
			}

			// Hesap hamiline ise hesap türü bildirilmemelidir. Hata Kodu=
			// "TM368"
			if (acc.getAccType().equalsIgnoreCase(HESAP_TIPI_HAMILINE) && !accJointType.equalsIgnoreCase("")) {
				throw new KSPException(TM368_errorCode, "Hesap hamiline ise hesap türü ve hesap şifresi bildirilmemelidir.");
			}
			// csv den gelenler için, ortaklık türü girildiği halde Hesap
			// ortaklık türü boşsa veya hesap türü I-J dn farklı ise
			if (spBag.existsKey("FROM_CSV")) {
				if ("".equals(accJointType) && !"".equals(accPrtnrType))
					throw new KSPException(TM86_errorCode, "");
				if (!(TEKIL_HESAP.equals(accJointType) || MUSTEREK_HESAP.equals(accJointType) || "".equals(accJointType)))
					throw new KSPException(TM86_errorCode, "");
			}

			SP spService = new SP();
			spService.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
			spService.put("USER_CODE", spBag.getAsString("SENDER"));
			SP spOut = ServiceExecuter.execute(spService);
			String mbrUserOid = spOut.getAsString("USER_OID");
			if (!vOB.equals(HAYIR) && MKKDateTimeUtil.isBeforeDate(today, vobDate))
				throw new KSPException(TM719_errorCode);

			if (vOB.equals(HAYIR) && StringUtils.isNotBlank(ncmCode))
				throw new KSPException(TM847_errorCode);

			NCMCode ncm = null;
			if (StringUtils.isNotBlank(ncmCode)) {
				ncm = AccountUtil.getNCMCode(ncmCode);
				if (null == ncm && !vOB.equals(HAYIR))
					throw new KSPException(TM848_errorCode);

			}

			// Update Account
			update(mbrId, custMbrId, accNo, iBAN, accPrcssStatus, accBanStatus, prtfCode, invsmntFundMemberCode, trustCompanyMemberCode, vOB,
					yatirimciBlokaj, msgOID, spBag.existsKey("FROM_CSV"), spBag.existsKey("FROM_VOB_TVS"), sendMember, mbrUserOid, accJointType, accPrtnrType, msgChannel,
					null != ncm ? ncm.getObjid() : "", noChangeNcm);

			AccountUtil.makeNotification(_0000_errorCode, seqNo, msgOID, purpose, sendRef, sendMember, spBag, false);

			if (StringUtils.isNotEmpty(vOB) && !vOB.equals(HAYIR) && acc.getAccDormantStat().equals(HESAP_HAREKETLI_SICILLI_HESAP)) {
				if (!preVOB.equals(vOB)) {
					// VOB İşlemi sahası EVET olarak değiştirildi
					TH16.vobRegistryNoNotification(mbrId, accNo, acc, spBag);
				}
			}

			if (accClass.equals(YTRM_ORTK_SKLM_HSB) && accPrcssStatus.equals(KAPALI)) {
				AccsInMbr aim = AccountUtil.getAccsInMbr(mbrId, accNo);
				String chMbrCode = aim.getChMbrCode();
				String sqlStr = " select /*+LEADING(aclass) INDEX(aim I_ACCSINMBR_CSDACCID)*/ "
						+ " mem.mbr_id  "
						+ " from accs_in_mbrs aim, "
						+ " accounts acc, "
						+ " account_classes aclass, "
						+ " members mem "
						+ " where     aim.record_status = 'A' "
						+ " and aclass.record_status = 'A' "
						+ " and acc.record_status = 'A' "
						+ " and mem.record_status = 'A' "
						+ " and aim.mbr_id_oid = mem.objid "
						+ " and (    (    aclass.acc_class = '11' "
						+ " and aim.csd_acc_id_oid = acc.objid "
						+ " and acc.acc_class_oid = aclass.objid) "
						+ " and (aim.ch_mbr_code = ?) "
						+ " and (acc.acc_op_stat <> 'P' and aim.csd_acc_id_oid = acc.objid)) "
						+ " group by mem.mbr_id ";
				conn = JdbcUtil.getConnection(KSPConstants.MKKDS);
				pstmt = conn.prepareStatement(sqlStr);
				pstmt.setString(1, chMbrCode);
				result = pstmt.executeQuery();
				while (result.next()) {
					String memberId = result.getString(1);
					SP notifSp = new SP();
					notifSp.put("TYPE", KSPConstants.HESAP);
					notifSp.put("MEMBER_ID", memberId);
					notifSp.put("ACC_NO", accNo);
					notifSp.put("CH_MBR_CODE", aim.getChMbrCode());
					AccountUtil.makeNotification(_0000_errorCode, "1", spBag.getAsString("MESSAGE_OID"),
							AccountConstants.PURPOSE_TH12_CHMBRCODE_NOTIF, sendRef, sendMember, notifSp, false);
				}
			}

			if (!StringUtils.equals(AccountConstants.PURPOSE_UPDATE_VOB_OF_ACCOUNT, purpose)) {
				if (!preVOB.equals(HAYIR) && vOB.equals(HAYIR) && AccountUtil.hasRegistry(acc.getObjid()).getAsString("STATUS").equals(EVET)) {
					throw new KSPException(TM726_errorCode, "VOB bilgisi evet ise hayır olarak güncellenemez!");
				}
			}

			if (spBag.existsKey("FROM_CSV")) {
				String csvRow = spBag.getAsString("CSV_ROW");
				MessageDetailUtil.createMessageDetailWithNewTrx(msgOID, seqNo, csvRow, null);
			}

			session.flush();

		}
		catch (KSPException e) {
			if (spBag.existsKey("FROM_CSV")) {
				String csvRow = spBag.getAsString("CSV_ROW");
				MessageDetailUtil.createMessageDetailWithNewTrx(msgOID, seqNo, csvRow, e);
				AccountUtil.makeNotification(e.getCode(), seqNo, msgOID, purpose, sendRef, sendMember, spBag, true);
			}

			ExceptionHandler.throwException(e);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

			JdbcUtil.close(result);
			JdbcUtil.close(pstmt);
			JdbcUtil.close(conn);
		}
		return new SP();
	}

	private static void update(String mbrId,
			String custMbrId,
			String accNo,
			String iBAN,
			String accPrcssStatus,
			String accBanStatus,
			String prtfCode,
			String invsmntFundMemberCode,
			String trustCompanyMemberCode,
			String vOB,
			String yatirimciBlokaj,
			String msgOid,
			boolean fromCSV,
			boolean fromTVSForVOB,
			String sendMember,
			String mbrUserOid,
			String accJointType,
			String accPrtnrType,
			String msgChannel, String ncm, boolean noChangeNcm) throws KSPException {
		Session session = null;
		try {

			session = HibernateUtil.getSession();
			boolean updated = false;
			AccountUpdate au = new AccountUpdate();
			au.setMbrUserOid(mbrUserOid);
			au.setUpdatedMemberByMbrIdOid(AccountUtil.getMember(sendMember));
			au.setMsgIdOid(msgOid);
			AccountLogOperation logOp = null;

			if (fromCSV)
				logOp = AccountUtil.getAccLogOperation(AccountConstants.ACC_LOG_OP_TH12CSV);
			else if (fromTVSForVOB)
				logOp = AccountUtil.getAccLogOperation(AccountConstants.ACC_LOG_OP_VOB_TVS_UPDATE);
			else
				logOp = AccountUtil.getAccLogOperation(AccountConstants.ACC_LOG_OP_TH12);

			au.setOperation(logOp);

			boolean isAccBanStatUpdated = false;

			// update Account (ACCOUNTS)
			Account account = AccountUtil.getAccount(mbrId, accNo, false);
			String accClass = account.getAccountClass().getAccClass();
			String accNcm = null != account.getNcm() ? account.getNcm() : "";
			String oldAccJointType = null != account.getJointAcc() ? account.getJointAcc() : "";
			String oldAccPrtnrType = null != account.getAccPartnershipType() ? account.getAccPartnershipType() : "";

			if (!accBanStatus.equals("") && !accBanStatus.equals(account.getAccBannedStat()) && sendMember.equals(MKK_CODE)) {
				au.setOldAccBannedStat(account.getAccBannedStat());
				account.setAccBannedStat(accBanStatus);

				if (null != account.getAccBannedStat() && account.getAccBannedStat().equalsIgnoreCase(NORMAL_ISLEM_YAPABILIR)) {
					String newAccDormantStat = AccountUtil.updateAccDormantStatWithAccIdentities(account);
					String oldAccDormantStat = account.getAccDormantStat();

					account.setAccDormantStat(newAccDormantStat);
					if (null != oldAccDormantStat && !oldAccDormantStat.equals(newAccDormantStat)) {
						au.setOldAccDormantStat(oldAccDormantStat);
						au.setNewAccDormantStat(newAccDormantStat);
					}
				}

				au.setNewAccBannedStat(accBanStatus);
				isAccBanStatUpdated = true;
				updated = true;
			}
			if (!accPrcssStatus.equals("") && !accPrcssStatus.equals(account.getAccOpStat())) {
				au.setOldAccOpStat(account.getAccOpStat());
				account.setAccOpStat(accPrcssStatus);
				au.setNewAccOpStat(accPrcssStatus);
				updated = true;
			}
			if (!noChangeNcm)
				if (vOB.equals(account.getVob()) && !StringUtils.equals(ncm, accNcm))
					throw new KSPException(TH990_errorCode);

			if (!vOB.equals("") && !vOB.equals(account.getVob())) {
				au.setOldVob(account.getVob());
				account.setVob(vOB);
				au.setNewVob(vOB);
				updated = true;
				if (!ncm.equals(account.getNcm())) {
					au.setOldNcmCodeOid(account.getNcm());
					account.setNcm(ncm);
					au.setNewNcmCodeOid(ncm);
					updated = true;
				}
			}

			if (!yatirimciBlokaj.equals("") && !yatirimciBlokaj.equals(account.getYatirimciBlokaj())) {
				au.setOldYatirimciBlokaj(account.getYatirimciBlokaj());
				account.setYatirimciBlokaj(yatirimciBlokaj);
				au.setNewYatirimciBlokaj(yatirimciBlokaj);
				updated = true;
			}
			session.update(account);

			// update AccountInMember (ACCS_IN_MBRS)
			AccsInMbr accInMbr = AccountUtil.getAccsInMbr(mbrId, accNo);
			boolean fromOI = StringUtils.equals(msgChannel, String.valueOf(BaseConstants.CHANNEL_ONLINE_INTEGRATION).toString());

			String accIban = accInMbr.getIban() == null ? "" : accInMbr.getIban();
			if (!iBAN.equals(accIban)) {
				if ((!fromCSV && !fromOI) || ((fromCSV || fromOI) && (iBAN.equals(IBAN_DELETE_CHAR) || !iBAN.equals("")))) {
					au.setOldIban(accInMbr.getIban());
					if (iBAN.equals(IBAN_DELETE_CHAR)) // CSV den IBAN degerini
														// silebilmek icin
						accInMbr.setIban(null);
					else
						accInMbr.setIban(iBAN);
					au.setNewIban(accInMbr.getIban());
					updated = true;
				}
			}

			au.setAccInMbr(accInMbr);
			// au.setUpdatedMemberByMbrIdOid(accInMbr.getMemberByMbrIdOid());

			if (!fromCSV) {
				if (accClass.equals(PRTFY_YTRMC_SKLM_HSB) || accClass.equals(PRTFY_YNTM_ISLEMCI_SKLM_HSB)) {
					if (!prtfCode.equals(accInMbr.getChMbrCode())) {
						au.setOldChMbrCode(accInMbr.getChMbrCode());
						au.setNewChMbrCode(prtfCode);
						accInMbr.setChMbrCode(prtfCode);
						updated = true;
					}
				}
				else if (accClass.equals(YTRMC_FONU_SKLM_HSB) || accClass.equals(YTRMC_FONU_ISLEMCI_SKLM_HSB)) {
					if (!invsmntFundMemberCode.equals(accInMbr.getChMbrCode())) {
						au.setOldChMbrCode(accInMbr.getChMbrCode());
						au.setNewChMbrCode(invsmntFundMemberCode);
						accInMbr.setChMbrCode(invsmntFundMemberCode);
						updated = true;
					}
					accInMbr.setMemberByCustdMbrIdOid(AccountUtil.getMember(custMbrId));
				}
				else if (accClass.equals(YTRMC_ORTK_ISLEMCI_SKLM_HSB) || accClass.equals(YTRM_ORTK_SKLM_HSB)) {
					if (!trustCompanyMemberCode.equals(accInMbr.getChMbrCode())) {
						au.setOldChMbrCode(accInMbr.getChMbrCode());
						au.setNewChMbrCode(trustCompanyMemberCode);
						accInMbr.setChMbrCode(trustCompanyMemberCode);
						updated = true;
					}
					accInMbr.setMemberByCustdMbrIdOid(AccountUtil.getMember(custMbrId));
				}
				// Hesap türü ve ortaklık türü değişikliğini account_updates'e
				// at
				if (!accJointType.equals(oldAccJointType)) {
					au.setOldJointAcc(account.getJointAcc());
					account.setJointAcc(accJointType);
					au.setNewJointAcc(account.getJointAcc());
					updated = true;
				}

				if (!accPrtnrType.equals(oldAccPrtnrType)) {
					au.setOldPartnershipType(account.getAccPartnershipType());
					account.setAccPartnershipType(accPrtnrType);
					au.setNewPartnershipType(account.getAccPartnershipType());
					updated = true;
				}
			}

			session.update(accInMbr);

			if ((!"".equals(accJointType) && !accJointType.equals(oldAccJointType))
					|| (!"".equals(accPrtnrType) && !accPrtnrType.equals(oldAccPrtnrType))) {

				String sqlStr = "SELECT taim from TempAccsInMbr taim " +
						"where taim.mbrId = :mbrId " +
						"and taim.mbrAccNo = :mbrAccNo ";

				Query<?> query = session.createQuery(sqlStr);
				query.setParameter("mbrId", mbrId);
				query.setParameter("mbrAccNo", accNo);
				Iterator it = query.iterate();
				TempAccsInMbr tempAccsInMbr = null;
				TempInvestor tempInvestor = null;
				TempAddress tempAdress = null;

				// Temp_accs_in_mbrs kayıtlarını bul ve sil
				while (it.hasNext()) {
					tempAccsInMbr = (TempAccsInMbr) it.next();
					tempAccsInMbr.setRecordStatus(STATUS_DELETED);
					session.update(tempAccsInMbr);

					Iterator itTaim = tempAccsInMbr.getInvestors().iterator();

					// temp_investors kayıtlarını bul ve sil
					while (itTaim.hasNext()) {
						tempInvestor = (TempInvestor) itTaim.next();
						tempInvestor.setRecordStatus(STATUS_DELETED);
						session.update(tempInvestor);

						Iterator itTadrr = tempInvestor.getAddress().iterator();

						// temp_addresses kayıtlarını bul ve sil
						while (itTadrr.hasNext()) {
							tempAdress = (TempAddress) itTadrr.next();
							tempAdress.setRecordStatus(STATUS_DELETED);
							session.update(tempAdress);
						}
					}
				}

				// Hesap yasaklılık durumu (acc_banned_stat) N "normal" ise K
				// "kimliksiz" olarak güncelle ve account_updates tablosuna log
				// kaydı at (PRT-12887)
				if (!isAccBanStatUpdated) {
					if (account.getAccountIdentities().size() == 0)
						if (NORMAL_ISLEM_YAPABILIR.equals(account.getAccBannedStat())) {
							au.setOldAccBannedStat(NORMAL_ISLEM_YAPABILIR);
							account.setAccBannedStat(KIMLIKSIZ);
							au.setNewAccBannedStat(KIMLIKSIZ);

							au.setOldAccDormantStat(account.getAccDormantStat());
							au.setNewAccDormantStat(HESAP_HAREKETSIZ_KIMLIKSIZ_HESAP);
							account.setAccDormantStat(HESAP_HAREKETSIZ_KIMLIKSIZ_HESAP);

							updated = true;
						}
				}
				else
					throw new KSPException(TM615_errorCode, "Hesap türü sahasında güncelleme yapıldıysa, hesap yasaklılık durumu güncellenemez.");

				session.update(account);
			}
			// Hesap türü ve ortaklık türü değişikliğini account_updates'e at
			if (fromCSV) {
				if ((!"".equals(accJointType) || !"".equals(accPrtnrType))) {// her
																				// ikisi
																				// de
																				// null
																				// değilse

					if (!accJointType.equals(oldAccJointType)) {
						au.setOldJointAcc(account.getJointAcc());
						account.setJointAcc(accJointType);
						au.setNewJointAcc(account.getJointAcc());
						updated = true;
					}

					if (!accPrtnrType.equals(oldAccPrtnrType)) {
						if (TEKIL_HESAP.equals(accJointType))
							accPrtnrType = null;
						au.setOldPartnershipType(account.getAccPartnershipType());
						account.setAccPartnershipType(accPrtnrType);
						au.setNewPartnershipType(account.getAccPartnershipType());
						updated = true;
					}
					session.update(account);
				}
			}

			if (!updated)
				throw new KSPException(ErrorConstants.Y305_errorCode, "");
			session.save(au);
			session.flush();

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
	}

	/**
	 * <b>Servis adi: </b>ACCOUNT_UPDATE_ACCOUNT_CSV <br>
	 * <b>Amac: </b>Hesap bilgileri degisiklik CSV. <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>CSV <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>LIST
	 * </ul>
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_UPDATE_ACCOUNT_CSV)
	public SP processOrder_UPDATE_ACC_CSV(SP spIn) throws KSPException {
		Session session = null;
		SP spout = new SP();
		// PURPOSE SPECIFIC MESSAGE PROCESSING IF ANY....
		String msgOID = spIn.getAsString("MESSAGE_OID");
		String messageId = spIn.getAsString("MESSAGE_ID");
		String sendRef = spIn.getAsString("SENDER_REFERENCE");
		String sendMember = spIn.getAsString("SENDER_MEMBER");
		String purpose = spIn.getAsString("PURPOSE");
		String sender = spIn.getAsString("SENDER");
		CsvReader csv = null;
		String csvRow = null;

		try {
			csv = CsvReader.parse(spIn.getAsString("CSV"));
			session = HibernateUtil.getSession();
			int csvRowCount = CsvUtil.getCsvRowCount(spIn.getAsString("CSV"));

			// PROCESS ORDERS.
			HashSet set = new HashSet(csvRowCount * 3 / 2);

			int maxCsvRow = Integer.parseInt(
					CacheUtil.getGeneralParamByKeyCode(AccountConstants.ACCOUNT_TH12_CSV_MAX_ROW_COUNT, DEFAULT_CSV_MAX_ROW_COUNT).getKeyValue());

			// csv max emir sayısı kontrolü
			if (csvRowCount > maxCsvRow) {
				throw new KSPException(ErrorConstants.X006_errorCode, "CSV satır sayısı fazla");
			}

			HashMap controlMap = new HashMap();
			String key = "";

			while (csv.readRecord()) {
				// validate row
				String seqNo = csv.get(0);// Order Index
				if (set.contains(seqNo)) {
					throw new KSPException(ErrorConstants.M068_errorCode,
							"Mesaj içerisinde aynı mesaj ve emir numarasına sahip başka bir emir olmamalıdır.");
				}
				set.add(seqNo);

				key = csv.get(1).trim() + csv.get(2).trim();

				if (controlMap.containsKey(key))
					throw new KSPException(ErrorConstants.M088_errorCode,
							"CSV dosyasında  üye ve hesap numarası aynı olan birden fazla emir olmamalıdır. Hata kodu = 'M088'");
				else
					controlMap.put(key, "");
			}

			AccountUtil.call_ACCESS_CONTROL_UPDATE_MESSAGE_ORDER_COUNT(msgOID, String.valueOf(csvRowCount));

			csv = CsvReader.parse(spIn.getAsString("CSV"));
			while (csv.readRecord()) {

				SP bag = new SP();
				bag.put("MESSAGE_OID", msgOID);
				bag.put("MESSAGE_ID", messageId);
				bag.put("SENDER_REFERENCE", sendRef);
				bag.put("SENDER_MEMBER", sendMember);
				bag.put("PURPOSE", purpose);
				bag.put("SENDER", sender);
				bag.put("FROM_CSV", "true");
				bag.put("ORDER_INDEX", csv.get(0));
				bag.put("MEMBER_ID", csv.get(1));
				bag.put("ACC_NO", csv.get(2));
				bag.put("ACC_PROCESS_STATUS", csv.get(3));
				bag.put("IBAN", csv.get(4));
				bag.put("YATIRIMCI_BLOKAJ", csv.get(5));
				bag.put("ACC_JOINT_TYPE", csv.get(6));
				bag.put("VOB", csv.get(7));
				String ncm = csv.get(8);
				bag.put("NCM", ncm);
				if (StringUtils.isEmpty(ncm))
					bag.put("NO_CHANGE_NCM", true);

				// Hesap İşlem durumu D : Delete ise hesap silme işlemi
				// yapilacak.
				if (csv.get(3).equals("D")) {
					bag.put("PURPOSE", AccountConstants.PURPOSE_DELETE_ACCOUNT);
					bag.setServiceName(MksServiceEnum.ACCOUNT_DELETE_ACC);
				}
				else
					bag.setServiceName(MksServiceEnum.ACCOUNT_UPDATE_ACC);

				// CSV Logging
				csvRow = csv.getRawRecord();
				bag.put("CSV_ROW", csvRow);
				ServiceExecuter.executeInQueue(bag, JMSConstants.WEBLOGIC_JMS_ACCOUNT_QUEUE);
			}

			session.flush();
		}
		catch (Exception e) {
			AccountUtil.makeNotification(new KSPException(e).getCode(), "1", msgOID, purpose, sendRef, sendMember, spIn, true);
			if (csv != null) {
				csvRow = csv.getRawRecord();
				MessageDetailUtil.createMessageDetailWithNewTrx(msgOID, "1", csvRow, e);
			}
		}
		finally {
			if (csv != null) {
				csv.close();
			}
		}
		return spout;
	}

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

}// end class