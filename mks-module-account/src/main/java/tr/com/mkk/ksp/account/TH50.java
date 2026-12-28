package tr.com.mkk.ksp.account;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACCOUNT_CLASS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACCOUNT_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACCS_IN_MBRS_EVICT_TH50;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_CLASS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CH_MBR_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CSV;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CSV_ROW;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CUST_MEMBER_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FROM_CSV;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INV_FUND_MBR_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_FUNCTION;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_FUNCTION_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_INDEX;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PRTF_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RECEIVER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_REFERENCE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEND_OR_RECEIVE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TRUST_COMP_MBR_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_USER_TYPE;

import java.math.BigDecimal;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.internal.AccountConstants;
import tr.com.mkk.ksp.account.internal.AccountUtil;
import tr.com.mkk.ksp.account.orm.Account;
import tr.com.mkk.ksp.account.orm.AccountClass;
import tr.com.mkk.ksp.account.orm.AccountIdentity;
import tr.com.mkk.ksp.account.orm.AccountLogOperation;
import tr.com.mkk.ksp.account.orm.AccountUpdate;
import tr.com.mkk.ksp.account.orm.AccsInMbr;
import tr.com.mkk.ksp.account.orm.CiPool;
import tr.com.mkk.ksp.account.orm.Investor;
import tr.com.mkk.ksp.account.orm.TempAccsInMbr;
import tr.com.mkk.ksp.account.orm.TempInvestor;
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
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * Hesap sinif bilgileri degisiklik
 */
@Component(name = MksComponent.Account)
public class TH50 implements KSPConstants, ErrorConstants {

	public static void process_HESAP_SINIF_BILGILERI_DEGISIKLIK_CSV_validator(SP spin) throws KSPException {
	}

	public static void process_HESAP_SINIF_BILGILERI_DEGISIKLIK_validator(SP spin) throws KSPException {
	}
	
	@MksService(serviceName = MksServiceEnum.ACCOUNT_HESAP_SINIF_BILGILERI_DEGISIKLIK, validatorMethod = "process_HESAP_SINIF_BILGILERI_DEGISIKLIK_validator")
	public SP process_HESAP_SINIF_BILGILERI_DEGISIKLIK(SP spin) throws KSPException {
		Session session = null;

		String msgOid = spin.getAsString(PARAM_KEY_MESSAGE_OID);
		String purpose = spin.getAsString(PARAM_KEY_PURPOSE);
		String sendRef = spin.getAsString(PARAM_KEY_SENDER_REFERENCE);
		String sendMember = spin.getAsString(PARAM_KEY_SENDER_MEMBER);
		String seqNo = spin.getAsString(PARAM_KEY_ORDER_INDEX);
		String mbrId = spin.getAsString(PARAM_KEY_MEMBER_ID);
		String accNo = spin.getAsString(PARAM_KEY_ACCOUNT_NO);
		String accClass = spin.getAsString(PARAM_KEY_ACCOUNT_CLASS);
		String custMbrId = spin.getAsString(PARAM_KEY_CUST_MEMBER_ID);
		String prtfCode = spin.getAsString(PARAM_KEY_PRTF_CODE);
		String invsmntFundMemberCode = spin.getAsString(PARAM_KEY_INV_FUND_MBR_CODE);
		String trustCompanyMemberCode = spin.getAsString(PARAM_KEY_TRUST_COMP_MBR_CODE);
		String userCode = spin.get(PARAM_KEY_SENDER).toString();

		String[] takasUyeKoduTutulanSiniflar = { "2", "3", "8", "9", "10", "11" };
		String[] takasUyeKoduTutulmayanSiniflar = { "1", "4", "5", "6", "7" };
		String[] saklamaciUyeKoduOlmayanSiniflar = { "1", "2", "4", "6" };
		String[] saklamaciUyeKoduOlanSiniflar = { "7", "8", "9", "11" };

		try {
			SP authBag = AccountUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(userCode, mbrId, KSPConstants.HESAP, purpose);
			if (authBag.isEmpty()) {
				throw new KSPException(MY04_errorCode, "Kullanıcının hesap sınıf değiştirme yetkisi olmalıdır.");
			}

			String chMemberCode = null;
			// TH50.4.a. sonradan speke eklendi
			Date dateControl = MKKDateTimeUtil.parseMKKDateFormattedString(CacheUtil.getGeneralParamByKeyCode(AccountConstants.ACCOUNT_TH50_DATE_CONTROL).getKeyValue());
			if (dateControl.before(new MKKDateTime().getDateTime())) {
				throw new KSPException(TM378_errorCode, "Güncel Tarih 31/10/2005 tarihden küçük veya eşit olmalıdır.");
			}

			// TH50.4.a.
			SP valBag = new SP();
			valBag.put(PARAM_KEY_MEMBER_ID, mbrId);
			valBag.put(PARAM_KEY_USER_TYPE, spin.getAsString(PARAM_KEY_SENDER_TYPE));
			valBag.put(PARAM_KEY_MSG_TYPE, KSPConstants.HESAP);
			valBag.put(PARAM_KEY_MSG_FUNCTION, AccountConstants.PURPOSE_KIMLIK_BILGILERI_TAMAMLAMA_CSV);
			valBag.put(PARAM_KEY_SEND_OR_RECEIVE, SENDER);
			valBag.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);
			SP retBag = ServiceExecuter.execute(valBag);

			String mbrIdOid = retBag.getAsString(PARAM_KEY_MBR_OID);

			// TH50.4.b.
			valBag = new SP();
			valBag.put(PARAM_KEY_ACC_NO, accNo);
			valBag.put(PARAM_KEY_MEMBER_ID, mbrId);
			valBag.put(PARAM_KEY_USER_TYPE, spin.getAsString(PARAM_KEY_SENDER_TYPE));
			valBag.put(PARAM_KEY_MSG_TYPE, KSPConstants.HESAP);
			valBag.put(PARAM_KEY_MSG_FUNCTION, AccountConstants.PURPOSE_KIMLIK_BILGILERI_TAMAMLAMA_CSV);
			valBag.put(PARAM_KEY_SEND_OR_RECEIVE, SENDER);
			SP spout = AccountUtil.validateAccount(valBag);

			session = HibernateUtil.getSession();

			// TH50.4.c.
			Query<?> query = session.createQuery("select aim from AccsInMbr aim where aim.memberByMbrIdOid.mbrId = :member and aim.mbrAccNo = :account ");
			query.setParameter("account", accNo);
			query.setParameter("member", mbrId);
			List list = query.list();
			AccsInMbr aim = null;
			if (list.isEmpty()) {
				throw new KSPException(TM114_errorCode, "Hesap mesajdaki üyede açık olmalıdır.");
			}
			else {
				aim = (AccsInMbr) list.get(0);
				chMemberCode = aim.getChMbrCode();
			}

			Account account = session.get(Account.class, spout.getAsString(PARAM_KEY_ACC_OID));

			if (account.getAccountClass().getAccClass().equals(accClass))
				throw new KSPException(TM844_errorCode, "Herhangi bir değişiklik yapılmamıştır.");

			if (!mbrId.equals(custMbrId) && !custMbrId.equals("")) {

				valBag.put(PARAM_KEY_MEMBER_ID, custMbrId);
				valBag.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);
				ServiceExecuter.execute(valBag);

				if (!(accClass.equals(ACENTE_ISLEMCI_SKLM_HSB) || accClass.equals(YTRMC_FONU_ISLEMCI_SKLM_HSB)
						|| accClass.equals(PRTFY_YNTM_ISLEMCI_SKLM_HSB) || accClass.equals(YTRMC_ORTK_ISLEMCI_SKLM_HSB))) {
					throw new KSPException(Y091_errorCode, "Hesap sınıfı 7,8,9 veya 11 olmalıdır.");
				}

				if (accClass.equals(ACENTE_ISLEMCI_SKLM_HSB) && AccountUtil.getAccByAKSKClass(mbrId, custMbrId, ACENTE_ISLEMCI_SKLM_HSB,false) != null) {
					throw new KSPException(U007_errorCode,
							"AK’da aynı saklamacı üye koduna ait tanımlanmış aynı hesap cinsinden başka bir yatırımcı hesabı olmamalıdır.");
				}
			}
			else if (custMbrId.equals("")) {
				if ((accClass.equals(ACENTE_ISLEMCI_SKLM_HSB) || accClass.equals(YTRMC_FONU_ISLEMCI_SKLM_HSB)
						|| accClass.equals(PRTFY_YNTM_ISLEMCI_SKLM_HSB) || accClass.equals(YTRMC_ORTK_ISLEMCI_SKLM_HSB))) {
					throw new KSPException(TM428_errorCode, "Hesap Sınıfı 7,8,9 veya 11 ise Saklamacı üye kodu bildirilmelidir.");
				}
			}
			else {
				if (accClass.equals(ACENTE_ISLEMCI_SKLM_HSB) || accClass.equals(YTRMC_FONU_ISLEMCI_SKLM_HSB)
						|| accClass.equals(YTRMC_ORTK_ISLEMCI_SKLM_HSB)) {
					throw new KSPException(Y109_errorCode, "Üye kodu ve saklamacı üye kodu aynı ise, hesap sınıfı 7,8 veya 11 olmamalıdır.");
				}
			}

			if (accClass.equals(PRTFY_YTRMC_SKLM_HSB) || accClass.equals(PRTFY_YNTM_ISLEMCI_SKLM_HSB)) {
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

			String oldAccClass = account.getAccountClass().getAccClass();
			if ((accClass.equals(YTRMC_SKLM_HSB)
					|| accClass.equals(PRTFY_YTRMC_SKLM_HSB)
					|| accClass.equals(YTRMC_FONU_SKLM_HSB)
					|| accClass.equals(AK_PORTFOY_HESABI)
					|| accClass.equals(IHRACCI_ORTAK_HESABI)
					|| accClass.equals(YTRMC_FONU_ISLEMCI_SKLM_HSB)
					|| accClass.equals(YTRM_ORTK_SKLM_HSB)
					|| accClass.equals(YTRMC_ORTK_ISLEMCI_SKLM_HSB))
					&& (oldAccClass.equals(HALKA_ARZ)
							|| oldAccClass.equals(ACENTE_ISLEMCI_SKLM_HSB)
							|| oldAccClass.equals(PRTFY_YNTM_ISLEMCI_SKLM_HSB))) {
				throw new KSPException(TM511_errorCode, "Hesap sınıfı 1,2,3,4,5,6,10 ise mevcut hesap sınıfı 5,7,9 olmamalıdır");
			}

			if (accClass.equals(PRTFY_YNTM_ISLEMCI_SKLM_HSB) && AccountUtil.getMbrAccByClassAndCodeAndCustMbrId(mbrId, PRTFY_YNTM_ISLEMCI_SKLM_HSB, prtfCode, custMbrId, false) != null) {
					throw new KSPException(Y094_errorCode,
							"Hesap sınıfı 9 için üyede bulunan hesaplar arasında aynı portföy koduna sahip Portföy Yönetim İşlemci Saklamacının Hesabı(9) olmamalıdır.");
				}
			 

			if ((accClass.equals(YTRMC_FONU_SKLM_HSB) || accClass.equals(AK_PORTFOY_HESABI) || accClass.equals(YTRM_ORTK_SKLM_HSB)) && !account.getJointAcc().equals(TEKIL_HESAP)) {
					throw new KSPException(TM361_errorCode, "Hesap sınıfı 3,4 veya 10 ise hesap tekil olmalıdır.");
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

			if (accClass.equals(AK_PORTFOY_HESABI) || accClass.equals(HALKA_ARZ) || accClass.equals(ACENTE_ISLEMCI_SKLM_HSB)
					|| accClass.equals(PRTFY_YNTM_ISLEMCI_SKLM_HSB)) {
				list = getAccountIdentities(account.getObjid());
				if (list != null && !list.isEmpty()) {
					for (int i = 0; i < list.size(); i++) {
						Investor investor = ((AccountIdentity) list.get(i)).getInvestor();
						if (investor != null
								&& !(investor.getGercekTuzel().equals(KIMLIK_TUZEL) || investor.getGercekTuzel().equals(KIMLIK_YATORTK))) {
							throw new KSPException(Y190_errorCode, "Eşleştrilen hesabın sınıfı 4, 5, 7 veya 9 ise kimlik tipi tüzel olmalıdır.");
						}
					}
				}

				list = AccountUtil.getTempInvestors(mbrId, accNo);
				if (list != null && !list.isEmpty()) {
					for (int i = 0; i < list.size(); i++) {
						TempInvestor tempInvestor = (TempInvestor) list.get(i);
						if (tempInvestor != null && !tempInvestor.getGercekTuzel().equals(KIMLIK_TUZEL)) {
							throw new KSPException(Y190_errorCode, "Eşleştrilen hesabın sınıfı 4, 5, 7 veya 9 ise kimlik tipi tüzel olmalıdır.");
						}
					}
				}

			}

			list = getAccountIdentities(account.getObjid());
			if (list != null && !list.isEmpty()) {
				for (int i = 0; i < list.size(); i++) {
					Investor investor = ((AccountIdentity) list.get(i)).getInvestor();
					if (investor != null && investor.getForeignFlg().equals(UYRUK_YABANCI)) {
						if (!(accClass.equals(YTRMC_SKLM_HSB) || accClass.equals(PRTFY_YTRMC_SKLM_HSB) || accClass.equals(IHRACCI_ORTAK_HESABI)))
							throw new KSPException(Y314_errorCode, "Hesabın Uyruk bilgisi Yabancı ise mevcut hesap sınıfı 3,4,5,7,8,9,10,11 olamaz.");
					}
				}
			}

			if (!account.getAccountIdentities().isEmpty() && (oldAccClass.equals(YTRMC_SKLM_HSB)
						|| oldAccClass.equals(PRTFY_YTRMC_SKLM_HSB)
						|| oldAccClass.equals(AK_PORTFOY_HESABI)
						|| oldAccClass.equals(IHRACCI_ORTAK_HESABI)
						|| oldAccClass.equals(YTRMC_FONU_ISLEMCI_SKLM_HSB)
						|| oldAccClass.equals(YTRM_ORTK_SKLM_HSB)
						|| oldAccClass.equals(YTRMC_ORTK_ISLEMCI_SKLM_HSB))
						&& (accClass.equals(HALKA_ARZ)
								|| accClass.equals(ACENTE_ISLEMCI_SKLM_HSB)
								|| accClass.equals(PRTFY_YNTM_ISLEMCI_SKLM_HSB))) {
					String preVOB = account.getVob() == null ? "" : account.getVob();
					if (preVOB.equals(EVET)) {
						throw new KSPException(TM807_errorCode,
								"Eşleşmiş hesaplar için; Hesap sınıfı 1,2,4,6,8,10,11 den 5,7,9 a çevriliyor ise; VOB bilgisi evet olamaz.");
					}

				}
			 

			if (oldAccClass.equals(YTRMC_SKLM_HSB) || oldAccClass.equals(PRTFY_YTRMC_SKLM_HSB) || oldAccClass.equals(AK_PORTFOY_HESABI)
					|| oldAccClass.equals(IHRACCI_ORTAK_HESABI)) {

				if (accClass.equals(YTRMC_FONU_SKLM_HSB) || accClass.equals(ACENTE_ISLEMCI_SKLM_HSB) || accClass.equals(YTRMC_FONU_ISLEMCI_SKLM_HSB)
						||
						accClass.equals(PRTFY_YNTM_ISLEMCI_SKLM_HSB) || accClass.equals(YTRM_ORTK_SKLM_HSB)
						|| accClass.equals(YTRMC_ORTK_ISLEMCI_SKLM_HSB)) {

				}
			}

			if (accClass.equals(YTRM_ORTK_SKLM_HSB)) {
				list = getAccountIdentities(account.getObjid());

				if (list != null && !list.isEmpty()) {
					for (int i = 0; i < list.size(); i++) {
						Investor investor = ((AccountIdentity) list.get(i)).getInvestor();
						if (investor != null && !(investor.getGercekTuzel().equals(KIMLIK_YATORTK)))
							throw new KSPException(TM832_errorCode,
									"Mevcut hesap sınıfı 10 ise , dönüştürülecek hesabın sicilinin kimlik tipi YO(Yatırım Ortaklığı) olmalıdır.");
					}
				}
			}

			if (accClass.equals(YTRMC_FONU_SKLM_HSB)) {
				list = getAccountIdentities(account.getObjid());

				if (list != null && !list.isEmpty()) {
					for (int i = 0; i < list.size(); i++) {
						Investor investor = ((AccountIdentity) list.get(i)).getInvestor();
						if (investor != null && !(investor.getGercekTuzel().equals(KIMLIK_FON)))
							throw new KSPException(TM833_errorCode,
									"Mevcut hesap sınıfı 3 ise , dönüştürülecek hesabın sicilinin kimlik tipi Fon olmalıdır.");
					}
				}
			}

			if (accClass.equals(YTRMC_FONU_ISLEMCI_SKLM_HSB)) {
				Account accTVS = AccountUtil.getMbrAccByClassAndCode(TAKASBANK_CODE, YTRMC_FONU_SKLM_HSB, invsmntFundMemberCode, false);
				List tvsAiList = getAccountIdentities(accTVS.getObjid());

				List aiList = getAccountIdentities(account.getObjid());

				for (Iterator iter = tvsAiList.iterator(); iter.hasNext();) {
					AccountIdentity element = (AccountIdentity) iter.next();
					for (Iterator iterator = aiList.iterator(); iterator.hasNext();) {
						AccountIdentity investor = (AccountIdentity) iterator.next();
						if (!investor.getInvestor().getObjid().equals(element.getInvestor().getObjid()))
							throw new KSPException(TM714_errorCode,
									"Hesap sınıfı 8 için, TVS üyesinin altında aynı yatırım fonu takas üye koduna sahip 3 hesap sınıfında açılmış bulunan hesabın sicili ile aynı olmalıdır.");
					}
				}
			}

			if (accClass.equals(YTRMC_ORTK_ISLEMCI_SKLM_HSB)) {
				Member sysCustMbr = AccountUtil.getMbrIdByClassAndCode(YTRM_ORTK_SKLM_HSB, trustCompanyMemberCode, false);
				String sysCustMbrId = sysCustMbr != null ? sysCustMbr.getMbrId() : "";

				if (!custMbrId.equals(sysCustMbrId)) {
					throw new KSPException(Y154_errorCode,
							"Hesap sınıfı 11 için saklamacı üye kodu bilgisi sistemden bulunana (üye kodu aynı yatırım fonu takas üye koduna sahip, 10 hesap sınıfında açılmış bulunan hesabın açıldığı üye kodu) eşit olmalıdır.");
				}

				Account account2 = AccountUtil.getMbrAccByClassAndCode(custMbrId, YTRM_ORTK_SKLM_HSB, trustCompanyMemberCode, false);

				if (account2 == null || account2.getAccountIdentities().isEmpty()) {
					throw new KSPException(TM364_errorCode,
							"Hesap sınıfı 11 için, aynı yatırım ortaklığı takas üye koduna sahip 10 hesap sınıfında açılmış bulunan hesap eşleşmiş olmalıdır.");
				}
			}

			if (accClass.equals(YTRMC_ORTK_ISLEMCI_SKLM_HSB)) {
				Account accTVS = AccountUtil.getMbrAccByClassAndCode(TAKASBANK_CODE, YTRM_ORTK_SKLM_HSB, trustCompanyMemberCode, false);
				List tvsInvestorsList = getAccountIdentities(accTVS.getObjid());

				List investorList = getAccountIdentities(account.getObjid());

				for (Iterator iter = tvsInvestorsList.iterator(); iter.hasNext();) {
					Investor element = ((AccountIdentity) iter.next()).getInvestor();
					for (Iterator iterator = investorList.iterator(); iterator.hasNext();) {
						Investor investor = ((AccountIdentity) iterator.next()).getInvestor();
						if (!investor.getObjid().equals(element.getObjid()))
							throw new KSPException(TM715_errorCode,
									"Hesap sınıfı 11 için, TVS üyesinin altında aynı yatırım ortaklığı takas üye koduna sahip 10 hesap sınıfında açılmış bulunan hesabın sicili ile eşleştirilmelidir.");
					}
				}
			}

			if (accClass.equals(YTRMC_FONU_SKLM_HSB) && AccountUtil.getMbrAccByClassAndCode("", YTRMC_FONU_SKLM_HSB, invsmntFundMemberCode, false) != null) {
					throw new KSPException(Y112_errorCode,
							"Hesap sınıfı 3 için sistemde bulunan hesaplar arasında aynı yatırım fonu takas üye koduna sahip YTRMC_FONU_SKLM_HSB(3) hesap olmamalıdır.");
				}
		 

			if (accClass.equals(AK_PORTFOY_HESABI)) {
				String mbrTitle = aim.getMemberByMbrIdOid().getTitle();
				List investorList = getAccountIdentities(account.getObjid());

				for (Iterator iterator = investorList.iterator(); iterator.hasNext();) {
					Investor investor = ((AccountIdentity) iterator.next()).getInvestor();
					if (!investor.getTitle().equals(mbrTitle))
						throw new KSPException(Y189_errorCode,
								"Hesap sınıfı 4  (AK Portföy hesabı)  ise kimliğin unvanı ile hesabın tanımlı olduğu üyenin unvanı aynı olmalıdır.");
				}
			}

			if (accClass.equals(YTRMC_FONU_ISLEMCI_SKLM_HSB)) {
				Member sysCustMbr = AccountUtil.getMbrIdByClassAndCode(YTRMC_FONU_SKLM_HSB, invsmntFundMemberCode, false);
				String sysCustMbrId = sysCustMbr != null ? sysCustMbr.getMbrId() : "";
				if (!custMbrId.equals(sysCustMbrId)) {
					throw new KSPException(Y153_errorCode,
							"Hesap sınıfı 8 için saklamacı üye kodu bilgisi sistemden bulunana (üye kodu aynı yatırım fonu takas üye koduna sahip, 3 hesap sınıfında açılmış bulunan hesabın açıldığı üye kodu) eşit olmalıdır.");
				}

				Account account2 = AccountUtil.getMbrAccByClassAndCode(custMbrId, YTRMC_FONU_SKLM_HSB, invsmntFundMemberCode, false);
				if (account2 == null || account2.getAccountIdentities().isEmpty()) {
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

			if (accClass.equals(PRTFY_YNTM_ISLEMCI_SKLM_HSB)) {
				Account acc = AccountUtil.getMbrAccByClassAndCode(custMbrId, PRTFY_YTRMC_SKLM_HSB, prtfCode, false);
				if (acc == null || acc.getAccountIdentities().isEmpty()) {
					throw new KSPException(TM704_errorCode,
							"Hesap sınıfı 9 ise, saklamacı üye altında aynı portföy koduna sahip 2 sınıflı en az bir adet eşleşmiş hesap olmalıdır.");
				}
			}
				

			if (!AccountUtil.hasAccMbrClassRelation(mbrId, accClass)) {
				throw new KSPException(TM88_errorCode, "Hesap sınıfı ile üye sınıfı uyumlu olmalıdır.");

			}

			if (accClass.equals(ACENTE_ISLEMCI_SKLM_HSB)) {
				if (!AccountUtil.hasAccMbrClassRelation(custMbrId, SK_NETLESTIRME_HAVUZU))
					throw new KSPException(TM88_errorCode, "Hesap sınıfı ile üye sınıfı uyumlu olmalıdır.");
				if (!AccountUtil.hasAccMbrClassRelation(custMbrId, SK_TEMERRUT_HAVUZU))
					throw new KSPException(TM88_errorCode, "Hesap sınıfı ile üye sınıfı uyumlu olmalıdır.");
			}
 
			if (account.getAccountClass().getAccClass().equals(YTRMC_FONU_SKLM_HSB) && hasRelationByCode(YTRMC_FONU_ISLEMCI_SKLM_HSB, chMemberCode))
					throw new KSPException(TM382_errorCode, "Hesabın mevcut sınıfı 3 ise hesapla ilişkili 8 sınıfında hesap olmamalıdır.");

			if (account.getAccountClass().getAccClass().equals(YTRM_ORTK_SKLM_HSB) && hasRelationByCode(YTRMC_ORTK_ISLEMCI_SKLM_HSB, chMemberCode))
					throw new KSPException(TM384_errorCode, "Hesabın mevcut sınıfı 10 ise hesapla ilişkili 11 sınıfında hesap olmamalıdır.");

			SP spService = new SP();
			spService.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_MESSAGE);
			spService.put(PARAM_KEY_MESSAGE_OID, msgOid);
			SP spOut = ServiceExecuter.execute(spService);
			String mbrUserOid = spOut.getAsString("SENDER_USER_OID");
			String updatedMbrOid = spOut.getAsString("SENDER_MEMBER_OID");

			AccountUpdate au = new AccountUpdate();
			au.setMbrUserOid(mbrUserOid);
			au.setMsgIdOid(msgOid);
			au.setUpdatedMemberByMbrIdOid(AccountUtil.getMemberByOid(updatedMbrOid));
			AccountLogOperation logOp = AccountUtil.getAccLogOperation(AccountConstants.ACC_LOG_OP_TH50);
			au.setOperation(logOp);
			au.setAccInMbr(aim);

			if ((accClass.equals(HALKA_ARZ)
					|| accClass.equals(ACENTE_ISLEMCI_SKLM_HSB)
					|| accClass.equals(PRTFY_YNTM_ISLEMCI_SKLM_HSB))) {

				list = getAccountIdentities(account.getObjid());
				if (list != null && !list.isEmpty()) {
					for (int i = 0; i < list.size(); i++) {
						AccountIdentity ai = (AccountIdentity) list.get(i);

						ai.setRecordStatus(STATUS_DELETED);
						au.setOldInvestor(ai.getInvestor());
						session.update(ai);
					}
				}
			}

			if ((accClass.equals(HALKA_ARZ)
					|| accClass.equals(ACENTE_ISLEMCI_SKLM_HSB)
					|| accClass.equals(PRTFY_YNTM_ISLEMCI_SKLM_HSB))) {

				if (!NORMAL_ISLEM_YAPABILIR.equals(account.getAccBannedStat())) {
					au.setOldAccBannedStat(account.getAccBannedStat());
					au.setNewAccBannedStat(NORMAL_ISLEM_YAPABILIR);
				}

				au.setOldAccDormantStat(account.getAccDormantStat());

				account.setAccType(HESAP_TIPI_HAMILINE);
				account.setAccBannedStat(NORMAL_ISLEM_YAPABILIR);
				account.setAccDormantStat(HESAP_HAREKETLI_HAMILINE_HESAP);

				au.setNewAccDormantStat(HESAP_HAREKETLI_HAMILINE_HESAP);
				au.setOldJointAcc(account.getJointAcc());
				au.setNewJointAcc("");
				account.setJointAcc("");
				
				aim.setTitle("");	
				session.update(aim);

				TempAccsInMbr taim = AccountUtil.getTempAccInMbr(mbrId, accNo);
				if (taim != null) {
					Iterator iter = taim.getInvestors().iterator();
					while (iter.hasNext()) {
						TempInvestor ti = (TempInvestor) iter.next();
						ti.setRecordStatus(STATUS_DELETED);
						session.update(ti);
					}
					taim.setRecordStatus(STATUS_DELETED);
					session.update(taim);
				}
			}
			else {

				account.setAccType(HESAP_TIPI_NAMA);
			}

			if (account.getAccountClass().getAccClass().equals(ACENTE_ISLEMCI_SKLM_HSB)) {
				List list16 = AccountUtil.getAccByCustAndAccNo(aim.getMemberByCustdMbrIdOid().getMbrId(), aim.getMemberByMbrIdOid().getMbrId() + "NETHVZ");
				List list26 = AccountUtil.getAccByCustAndAccNo(aim.getMemberByCustdMbrIdOid().getMbrId(), aim.getMemberByMbrIdOid().getMbrId() + "TEMHVZ");
				deleteAccountAndAim(list16, aim.getMemberByMbrIdOid().getMbrId() + "NETHVZ", aim.getMemberByCustdMbrIdOid().getMbrId());
				deleteAccountAndAim(list26, aim.getMemberByMbrIdOid().getMbrId() + "TEMHVZ", aim.getMemberByCustdMbrIdOid().getMbrId());

			}
			Member mbr = AccountUtil.getMember(mbrId);
			Member custMbr = AccountUtil.getMember(custMbrId);

			if (accClass.equals(PRTFY_YTRMC_SKLM_HSB)) {
				if (!HAYIR.equals(account.getYatirimciBlokaj())) {
					au.setOldYatirimciBlokaj(account.getYatirimciBlokaj());
					au.setNewYatirimciBlokaj(HAYIR);
				}
				account.setYatirimciBlokaj(HAYIR);
			}

			if (accClass.equals(ACENTE_ISLEMCI_SKLM_HSB)) {
				if (!NORMAL.equals(account.getAccOpStat())) {
					au.setOldAccOpStat(account.getAccOpStat());
					au.setNewAccOpStat(NORMAL);
				}

				account.setAccOpStat(NORMAL);
				account.setAccType(HESAP_TIPI_HAMILINE);
				account.setJointAcc(TEKIL_HESAP);
				session.update(account);

				Account poolAcc16 = create(custMbrId, mbrId + "NETHVZ", "", NDN_KODU_NORMAL, NORMAL, NORMAL_ISLEM_YAPABILIR, SK_NETLESTIRME_HAVUZU,
						custMbrId, "", "", "", "", HESAP_TIPI_HAMILINE, TEKIL_HESAP, "", HAYIR);

				CiPool ciPool16 = new CiPool();
				ciPool16.setIiMember(mbr);
				ciPool16.setCiMember(custMbr);
				ciPool16.setIiCiAccount(account);
				ciPool16.setCiPoolAccount(poolAcc16);
				ciPool16.setRecordStatus(STATUS_ACTIVE);
				session.save(ciPool16);
				session.flush();

				Account poolAcc26 = create(custMbrId, mbrId + "TEMHVZ", "", NDN_KODU_NORMAL, NORMAL, NORMAL_ISLEM_YAPABILIR, SK_TEMERRUT_HAVUZU,
						custMbrId, "", "", "", "", HESAP_TIPI_HAMILINE, TEKIL_HESAP, "", HAYIR);

				CiPool ciPool26 = new CiPool();
				ciPool26.setIiMember(mbr);
				ciPool26.setCiMember(custMbr);
				ciPool26.setIiCiAccount(account);
				ciPool26.setCiPoolAccount(poolAcc26);
				ciPool26.setRecordStatus(STATUS_ACTIVE);
				session.save(ciPool26);
				session.flush();
			}

			// Güncellemeler
			if (custMbr != null) {
				if (!custMbr.equals(aim.getMemberByCustdMbrIdOid())) {
					if (contains(saklamaciUyeKoduOlmayanSiniflar, oldAccClass))
						au.setOldCustMember(null);
					else
						au.setOldCustMember(aim.getMemberByCustdMbrIdOid());
					au.setNewCustMember(custMbr);
				}
				aim.setMemberByCustdMbrIdOid(custMbr);
			}
			else if (contains(saklamaciUyeKoduOlanSiniflar, oldAccClass)) {
				au.setOldCustMember(aim.getMemberByCustdMbrIdOid());
				au.setNewCustMember(mbr);

				aim.setMemberByCustdMbrIdOid(mbr);
			}

			if (contains(takasUyeKoduTutulanSiniflar, oldAccClass) && contains(takasUyeKoduTutulmayanSiniflar, accClass)) {
				au.setOldChMbrCode(aim.getChMbrCode());
				au.setNewChMbrCode("");
			}

			if (!prtfCode.equals("") && (accClass.equals(PRTFY_YTRMC_SKLM_HSB) || accClass.equals(PRTFY_YNTM_ISLEMCI_SKLM_HSB))) {
				if (!prtfCode.equals(aim.getChMbrCode())) {
					au.setOldChMbrCode(aim.getChMbrCode());
					au.setNewChMbrCode(prtfCode);
				}
				aim.setChMbrCode(prtfCode);
			}
			else if (!invsmntFundMemberCode.equals("") && (accClass.equals(YTRMC_FONU_SKLM_HSB) || accClass.equals(YTRMC_FONU_ISLEMCI_SKLM_HSB))) {
				if (!invsmntFundMemberCode.equals(aim.getChMbrCode())) {
					au.setOldChMbrCode(aim.getChMbrCode());
					au.setNewChMbrCode(invsmntFundMemberCode);
				}
				aim.setChMbrCode(invsmntFundMemberCode);
			}
			else if (!trustCompanyMemberCode.equals("") && (accClass.equals(YTRMC_ORTK_ISLEMCI_SKLM_HSB) || accClass.equals(YTRM_ORTK_SKLM_HSB))) {
				if (!trustCompanyMemberCode.equals(aim.getChMbrCode())) {
					au.setOldChMbrCode(aim.getChMbrCode());
					au.setNewChMbrCode(trustCompanyMemberCode);
				}
				aim.setChMbrCode(trustCompanyMemberCode);
			}
			String accOid = ServiceExecuter.executeInNewTx(new SP().setServiceName(MksServiceEnum.ACCOUNT_GET_ACC_CLASS).put(PARAM_KEY_ACC_CLASS, accClass))
					.getAsString("ACC_CLASS_OID");
			AccountClass accoutClass = session.get(AccountClass.class, accOid);
			if (!accClass.equals(account.getAccountClass().getAccClass())) {
				au.setOldAccountClass(account.getAccountClass());
				au.setNewAccountClass(accoutClass);
			}
			account.setAccountClass(accoutClass);
			session.update(aim);
			session.update(account);
			session.save(au);

			if (spin.existsKey(PARAM_KEY_FROM_CSV)) {
				String csvRow = spin.getAsString(PARAM_KEY_CSV_ROW);
				MessageDetailUtil.createMessageDetailWithNewTrx(msgOid, seqNo, csvRow, null);
			}
			AccountUtil.makeNotification(_0000_errorCode, seqNo, msgOid, purpose, sendRef, sendMember, spin, false);
			session.flush();

		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "Exception occured !", e);
			if (spin.existsKey(PARAM_KEY_FROM_CSV)) {
				String csvRow = spin.getAsString(PARAM_KEY_CSV_ROW);
				MessageDetailUtil.createMessageDetailWithNewTrx(msgOid, seqNo, csvRow, e);
				AccountUtil.makeNotification(new KSPException(e).getCode(), seqNo, msgOid, purpose, sendRef, sendMember, spin, true);
			}

			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	/**
	 * ACCOUNT_HESAP_SINIF_BILGILERI_DEGISIKLIK_CSV
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */

	@MksService(serviceName = MksServiceEnum.ACCOUNT_HESAP_SINIF_BILGILERI_DEGISIKLIK_CSV, validatorMethod = "process_HESAP_SINIF_BILGILERI_DEGISIKLIK_CSV_validator")
	public SP process_HESAP_SINIF_BILGILERI_DEGISIKLIK_CSV(SP spin) throws KSPException {
		SP spout = new SP();

		String msgOID = spin.getAsString(PARAM_KEY_MESSAGE_OID);
		String messageId = spin.getAsString(PARAM_KEY_MESSAGE_ID);
		String sender = spin.getAsString(PARAM_KEY_SENDER);
		String sendRef = spin.getAsString(PARAM_KEY_SENDER_REFERENCE);
		String sendMember = spin.getAsString(PARAM_KEY_SENDER_MEMBER);
		String purpose = spin.getAsString(PARAM_KEY_PURPOSE);
		String type = spin.getAsString(PARAM_KEY_TYPE);
		String receiver = spin.getAsString(PARAM_KEY_RECEIVER);
		String senderType = spin.getAsString(PARAM_KEY_SENDER_TYPE);
		String csvString = spin.getAsString(PARAM_KEY_CSV);

		CsvReader csv = CsvReader.parse(csvString);
		int csvRowCount = CsvUtil.getCsvRowCount(csvString);

		try {
			AccountUtil.call_ACCESS_CONTROL_UPDATE_MESSAGE_ORDER_COUNT(msgOID, String.valueOf(csvRowCount));

			SP spService = new SP();
			spService.put(PARAM_KEY_MESSAGE_OID, msgOID);
			spService.put(PARAM_KEY_MESSAGE_ID, messageId);
			spService.put(PARAM_KEY_SENDER, sender);
			spService.put(PARAM_KEY_RECEIVER, receiver);
			spService.put(PARAM_KEY_PURPOSE, purpose);
			spService.put(PARAM_KEY_TYPE, type);
			spService.put(PARAM_KEY_SENDER_TYPE, senderType);
			spService.put(PARAM_KEY_SENDER_REFERENCE, sendRef);
			spService.put(PARAM_KEY_SENDER_MEMBER, sendMember);

			while (csv.readRecord()) {
				String seqNo = csv.get(0);
				String mbrId = csv.get(1).toUpperCase();
				String accNo = csv.get(2).toUpperCase();
				String accClass = csv.get(3);
				String custMbrId = csv.get(4).toUpperCase();
				String prtfCode = csv.get(5);
				String invsmntFundMemberCode = csv.get(6).toUpperCase();
				String trustCompanyMemberCode = csv.get(7).toUpperCase();

				spService.put(PARAM_KEY_FROM_CSV, "true");
				spService.put(PARAM_KEY_ORDER_INDEX, seqNo);
				spService.put(PARAM_KEY_MEMBER_ID, mbrId);
				spService.put(PARAM_KEY_ACCOUNT_NO, accNo);
				spService.put(PARAM_KEY_ACCOUNT_CLASS, accClass);
				spService.put(PARAM_KEY_CUST_MEMBER_ID, custMbrId);
				spService.put(PARAM_KEY_PRTF_CODE, prtfCode);
				spService.put(PARAM_KEY_INV_FUND_MBR_CODE, invsmntFundMemberCode);
				spService.put(PARAM_KEY_TRUST_COMP_MBR_CODE, trustCompanyMemberCode);
				spService.put(PARAM_KEY_CSV_ROW, csv.getRawRecord());
				spService.put(PARAM_KEY_MSG_FUNCTION_OID, spin.getAsString(PARAM_KEY_MSG_FUNCTION_OID));
				spService.setServiceName(MksServiceEnum.ACCOUNT_HESAP_SINIF_BILGILERI_DEGISIKLIK);
				ServiceExecuter.executeInNewTx(spService);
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

		return spout;
	}

	/**
	 * Sistemde hesap ile iliskili x sınıfında hesap var mi?
	 * 
	 * @param accClass
	 * @param member
	 * @param code
	 * @return
	 * @throws KSPException
	 */
	private static boolean hasRelationByCode(String accClass, String chMbrCode) throws KSPException {
		try {
			SP service = new SP();
			service.put(PARAM_KEY_ACC_CLASS, accClass);
			service.put(PARAM_KEY_CH_MBR_CODE, chMbrCode);
			service.put(PARAM_KEY_ACCS_IN_MBRS_EVICT_TH50, "");
			SP spOut = AccountUtil.getMbrAccByClassAndCode(service);
			if (spOut.existsKey(PARAM_KEY_ACC_OID)) {
				return true;
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);

		}
		return false;
	}

	/**
	 * Hesap ile onceden iliskilendirilmis 16 ve 26 hesaplarini (list) siler. Ayrica bu hesaplara bagli CI_POOLS tablosundaki kayitlari siler.
	 * 
	 * @param list
	 * @throws KSPException
	 */
	public static void deleteAccountAndAim(List list, String accNo, String custMbrID) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			for (int i = 0; i < list.size(); i++) {
				Account acc = (Account) list.get(i);
				// TH50.6.a.ii
				Query<?> query = session.createQuery(
						"from CiPool ci " +
								"where ci.ciPoolAccount.objid = :ciPoolAccount");
				query.setParameter("ciPoolAccount", acc.getObjid());
				List listCiPool = query.list();
				for (int iCiPool = 0; iCiPool < listCiPool.size(); iCiPool++) {
					CiPool ciPool = (CiPool) listCiPool.get(iCiPool);
					ciPool.setRecordStatus(STATUS_DELETED);
				}
				acc.setRecordStatus(STATUS_DELETED);
			}

			AccsInMbr aim = AccountUtil.getAccsInMbr(custMbrID, accNo);
			aim.setRecordStatus(STATUS_DELETED);
		}
		catch (Exception ex) {
			throw new KSPException(ex);
		}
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
	 * @param aloMKKPassWord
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
			String aloMKKPassWord,
			String vOB) throws KSPException {

		Session session = null;
		Account account = null;
		try {
			account = new Account();
			account.setCsdAccId(new BigDecimal(AccountUtil.getAccId()));
			account.setAccOpeningRsn(accOpenRsnCode);
			account.setAccBannedStat(accBanStatus);
			account.setJointAcc(jointType);
			account.setOpeningDate(new MKKDateTime(true).toDateString());
			account.setAccOpStat(accPrcssStatus);
			account.setAccPartnershipType(accPartnershipType);
			account.setAccType(isBearedAcc);
			account.setReasonCode(AccountUtil.getReasonCode(accOpenRsnCode));
			account.setAutoBlokageFlag(HAYIR);
			account.setPreferenceFlag(HAYIR);
			account.setAloMKKPassword(aloMKKPassWord);
			account.setVob(vOB);
			account.setRecordStatus(STATUS_ACTIVE);
			session = HibernateUtil.getSession();
			String accOid = ServiceExecuter.executeInNewTx(new SP().setServiceName(MksServiceEnum.ACCOUNT_GET_ACC_CLASS).put(PARAM_KEY_ACC_CLASS, accClass))
					.getAsString("ACC_CLASS_OID");
			AccountClass accoutClass = session.get(AccountClass.class, accOid);
			account.setAccountClass(accoutClass);
			session.save(account);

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

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		} 
		return account;
	}

	private static List getAccountIdentities(String accountObjId) {
		List list = null;
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery(
					"from AccountIdentity ai " +
							"where ai.account.objid = :account");
			query.setParameter("account", accountObjId);

			list = query.list();
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);

		}
		return list;
	}

	private static boolean contains(String[] siniflar, String sinif) {
		for (int i = 0; i < siniflar.length; i++) {
			if (siniflar[i].equals(sinif))
				return true;
		}
		return false;
	}
}