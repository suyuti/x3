package tr.com.mkk.ksp.account;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.apache.commons.lang3.ArrayUtils;
import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.internal.AccountConstants;
import tr.com.mkk.ksp.account.internal.AccountUtil;
import tr.com.mkk.ksp.account.mernis.MernisUtil;
import tr.com.mkk.ksp.account.orm.AccountIdentity;
import tr.com.mkk.ksp.account.orm.Address;
import tr.com.mkk.ksp.account.orm.City;
import tr.com.mkk.ksp.account.orm.County;
import tr.com.mkk.ksp.account.orm.Investor;
import tr.com.mkk.ksp.account.orm.TempAddress;
import tr.com.mkk.ksp.common.MessageDetailUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.csv.CsvReader;
import tr.com.mkk.ksp.common.csv.CsvUtil;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * Tanımlı olan yatırımcılara ait adres bilgilerini günceller.
 * 
 * @author fseyhan
 */
@Component(name = MksComponent.Account)
public class TH34 implements KSPConstants, ErrorConstants {

	/**
	 * Adres değişikliği geçerlilik kontrolünü yapar.
	 * 
	 * @param spin
	 * @throws KSPException
	 */
	public static void updateAddressValidator(SP spin) throws KSPException {
	}

	public static void processOrder_UPDATE_ADDRESS_CSV_validator(SP spin) throws KSPException {
	}

	@SuppressWarnings("unchecked")
	public static void validate(SP spin, Investor investor, String mbrObjid) throws KSPException {
		final int ADRES_LENGTH = 100;
		final int SEMT_LENGTH = 20;
		final int MAHALLE_LENGTH = 50;
		final int POSTA_KODU_TR_LENGTH = 5;
		final int POSTA_KODU_YB_LENGTH = 10;
		final int YABANCI_BOLGE_LENGTH = 50;
		final int YABANCI_IL_LENGTH = 50;
		final int EMAIL_LENGTH = 50;
		final int WEB_LENGTH = 100;
		final int UYE_KODU_LENGTH = 8;
		final int TEL_TOTAL_LENGTH = 15;
		final int ULKE_LENGTH = 2;
		boolean isRegisterNoUsing = false;
		boolean isRegNoIdenMember = false;
		boolean isAccountIdentityFound = false;
		Session session = null;

		try {
			session = HibernateUtil.getSession();
			String mbrId = spin.existsKey("MEMBER_ID") ? spin.get("MEMBER_ID").toString() : "";

			SP authBag = AccountUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(spin.get("SENDER").toString(), mbrId, KSPConstants.HESAP,
			        spin.getAsString("PURPOSE"));
			if (authBag.isEmpty()) {
				throw new KSPException(MY04_errorCode, "Kullanıcının üye üzerinde adres değiştirme yetkisi olmalıdır.");
			}

			if (investor == null)
				throw new KSPException(TH012_errorCode, "Yatırımcı aktif olmalıdır.");

			AccountIdentity identity = null;
			Query<AccountIdentity> queryAccIden = session.createQuery("select ai from AccountIdentity ai where ai.investor.registryNo = :registryNo ");
			queryAccIden.setParameter("registryNo", investor.getRegistryNo());
			ListIterator<AccountIdentity> list = queryAccIden.list().listIterator();

			while (list.hasNext()) {

				isAccountIdentityFound = true;
				identity = (AccountIdentity) list.next();
				String iMbrID = identity.getMember().getMbrId();
				if (iMbrID.equals(mbrId)) {
					isRegNoIdenMember = true;
					break;
				}
			}

			Query<?> queryProxies = session.createQuery("select p from Proxy p where p.registryNoOid = :registryNoOid and p.member.mbrId =:mbrId ");
			queryProxies.setParameter("registryNoOid", investor.getObjid());
			queryProxies.setParameter("mbrId", mbrId);
			isRegisterNoUsing = (queryProxies.iterate().hasNext()) ? true : false;

			if (!isRegisterNoUsing) {
				Query<?> queryInsider = session
				        .createQuery("select i from Insider i where i.registryNoOid = :registryNoOid and i.member.mbrId =:mbrId ");
				queryInsider.setParameter("registryNoOid", investor.getObjid());
				queryInsider.setParameter("mbrId", mbrId);
				isRegisterNoUsing = (queryInsider.iterate().hasNext()) ? true : false;
			}

			if (!isRegisterNoUsing) {
				Query<?> queryJointD = session
				        .createQuery("select j from JointDeclaration j where j.registryNoOid = :registryNoOid and j.mbrIdOid=:mbrIdOid ");
				queryJointD.setParameter("registryNoOid", investor.getObjid());
				queryJointD.setParameter("mbrIdOid", mbrObjid);
				isRegisterNoUsing = (queryJointD.iterate().hasNext()) ? true : false;
			}

			if (!isAccountIdentityFound && !isRegisterNoUsing) {
				throw new KSPException(TH969_errorCode,
				        "Sicil herhangi bir hesap ile eşleşmemiş ise vekil ,içsel veya fiili dolaşımda olmayan ortak listelerinin en az birinde aktif kaydı olmalıdır.");
			}

			if (isAccountIdentityFound) {
				if (!isRegNoIdenMember && isRegisterNoUsing) {
					throw new KSPException(TH973_errorCode, "Sicil ile eşleşmiş herhangi bir üyede hesap bulunduğundan, ilgili hesabın bulunduğu üye tarafından güncelleme gerçekleştirilebilir.");
				}
			}
			if (isAccountIdentityFound && !isRegNoIdenMember) {
				throw new KSPException(TH967_errorCode, "İlgili üyede güncellenmek istenen sicil ile eşleşmiş herhangi bir hesap olmalıdır.");
			}
			if (spin.existsKey("FROM_CSV")) {

				if (mbrId.equals("") || mbrId.length() > UYE_KODU_LENGTH)
					throw new KSPException(X002_errorCode, "Üye kodu hatalı");

				if (!spin.getAsString("SENDER_MEMBER").equals(MKK_CODE) && !mbrId.equals(spin.getAsString("SENDER_MEMBER")))
					throw new KSPException(TH333_errorCode, "Üye kodu, mesajı gönderen üye kodu ile aynı olmalıdır.");

				if (!spin.getAsString("ADRES_IRTIBAT_POSTA_KODU").equals("") && ((spin.getAsString("ADRES_IRTIBAT_ULKE").equals("TR")
				        && spin.getAsString("ADRES_IRTIBAT_POSTA_KODU").length() != POSTA_KODU_TR_LENGTH)
				        || (!spin.getAsString("ADRES_IRTIBAT_ULKE").equals("TR")
				                && spin.getAsString("ADRES_IRTIBAT_POSTA_KODU").length() > POSTA_KODU_YB_LENGTH))) {
					throw new KSPException(TH321_errorCode,
					        "Posta Kodu bilgisi; Ülke kodu TR ise 5 karakter, Ülke kodu TR değil ise Max.10 karakter girilmelidir.");
				}
			}

			String adressType = spin.getAsString("ADRES_IRTIBAT_ADRES_TURU");
			if (adressType.equals("")
			        || !((adressType.equals(ADRES_TURU_EV)) || adressType.equals(ADRES_TURU_IS) || adressType.equals(ADRES_TURU_DIGER) || adressType.equals(ADRES_TURU_ADNKS)))
				throw new KSPException(X002_errorCode, "Adres Türü bilgisi yanlış");

			if (adressType.equals(ADRES_TURU_ADNKS) && !(investor.getGercekTuzel().equals(KIMLIK_GERCEK) && investor.getForeignFlg().equals(UYRUK_YERLI)))
				throw new KSPException(TH977_errorCode, "Sadece Yerli Gerçek kimlik tipindeki yatırımcılar için Adres Türü bilgisi ADNK girilebilir.");

			if (spin.existsKey("FROM_CSV") && adressType.equals(ADRES_TURU_ADNKS) && (spin.existsAndNotBlank("ADRES_IRTIBAT_ADRES1") ||
			        spin.existsAndNotBlank("ADRES_IRTIBAT_ADRES2") ||
			        spin.existsAndNotBlank("ADRES_IRTIBAT_ADRES3") ||
			        spin.existsAndNotBlank("ADRES_IRTIBAT_IL") ||
			        spin.existsAndNotBlank("ADRES_IRTIBAT_ILCE") ||
			        spin.existsAndNotBlank("ADRES_IRTIBAT_SEMT") ||
			        spin.existsAndNotBlank("ADRES_IRTIBAT_MAHALLE") ||
			        spin.existsAndNotBlank("ADRES_IRTIBAT_POSTA_KODU")))
				throw new KSPException(ErrorConstants.TH978_errorCode,
				        "Adres Türü ADNKS girildiyse, Ülke, Adres1, Adres2, Adres3, İl, İlçe, Semt, Mahalle/Köy ve Posta Kodu alanlarına bilgi girişi yapılamaz.");

			String adres1 = spin.getAsString("ADRES_IRTIBAT_ADRES1");
			String adres2 = spin.getAsString("ADRES_IRTIBAT_ADRES2");
			String adres3 = spin.getAsString("ADRES_IRTIBAT_ADRES3");

			if (!adressType.equals(ADRES_TURU_ADNKS) && adres1.equals(""))
				throw new KSPException(TH979_errorCode, "Adres Türü ADNK değilse, Adres1 alanı zorunludur.");

			if (!adressType.equals(ADRES_TURU_ADNKS) && (identity.getInvestor().getForeignFlg().equals(UYRUK_YERLI) && identity.getInvestor().getGercekTuzel().equals(KIMLIK_GERCEK)))
				throw new KSPException(TH980_errorCode, "Kimlik Tipi Yerli Gerçek ise Adres Türü bilgisi ADNKS olmalıdır. ");

			if (adres1.equals("") && !adressType.equals(ADRES_TURU_ADNKS))
				throw new KSPException(X002_errorCode, "Adres1 bilgisi yanlış");
			if (!adressType.equals(ADRES_TURU_ADNKS) && (adres1.length() > ADRES_LENGTH
			        || adres2.length() > ADRES_LENGTH
			        || adres3.length() > ADRES_LENGTH))
				throw new KSPException(TM447_errorCode, "Adres1, Adres2, Adres3 sahalarının her biri en fazla 40 karakter olmalıdır.");

			String semt = spin.getAsString("ADRES_IRTIBAT_SEMT");
			if (semt.length() > SEMT_LENGTH && !adressType.equals(ADRES_TURU_ADNKS))
				throw new KSPException(TM317_errorCode, "Semt bilgisi en fazla 20 karakter olmalıdır.");

			String mahKoy = spin.getAsString("ADRES_IRTIBAT_MAHALLE");
			if (mahKoy.length() > MAHALLE_LENGTH && !adressType.equals(ADRES_TURU_ADNKS))
				throw new KSPException(X002_errorCode, "Mahalle/Köy bilgisi en fazla 50 karakter olmalıdır");

			String ilceKodu = spin.getAsString("ADRES_IRTIBAT_ILCE");
			String ilKodu = spin.getAsString("ADRES_IRTIBAT_IL");
			String ulkeKodu = spin.getAsString("ADRES_IRTIBAT_ULKE");

			if (ulkeKodu.equals("") && !adressType.equals(ADRES_TURU_ADNKS))
				throw new KSPException(TM314_errorCode, "Adresteki 'Ülke' bilgisi zorunludur.");
			if (ulkeKodu.length() > ULKE_LENGTH && !adressType.equals(ADRES_TURU_ADNKS))
				throw new KSPException(X002_errorCode, "Ülke kodu max. 2 karakter olmalıdır.");

			String yabanciIl = "";
			String yabanciBolge = "";

			String postaKodu = (spin.existsKey("ADRES_IRTIBAT_POSTA_KODU")) ? spin.getAsString("ADRES_IRTIBAT_POSTA_KODU") : "";
			if (ulkeKodu.equals(TURKIYE)) {
				if (!adressType.equals(ADRES_TURU_ADNKS)) {
					City sehir = AccountUtil.getCityByCode(ilKodu);
					if (ilKodu.equals(""))
						throw new KSPException(TM315_errorCode, "İrtibat adresindeki 'İl' bilgisi zorunludur.");
					if (sehir == null) {
						throw new KSPException(TM227_errorCode, "İrtibat adresindeki 'İl' bilgisi sistemde tanımlı olmalıdır.");
					}
					if (ilceKodu.equals(""))
						throw new KSPException(TM316_errorCode, "İrtibat adresindeki 'İlçe' bilgisi zorunludur.");
					County ilce = AccountUtil.getCountyByCode(sehir.getCityCode(), ilceKodu);
					if (ilce == null) {
						throw new KSPException(TM230_errorCode, "İrtibat adresindeki 'İlçe' bilgisi sistemde tanımlı olmalıdır.", new String[] { ilceKodu });
					}
					if (!ilce.getCity().equals(sehir)) {
						throw new KSPException(TM55_errorCode, "İl ve ilçe uyumlu olmalıdır.");
					}
					if (!postaKodu.equals("") && postaKodu.length() != POSTA_KODU_TR_LENGTH) {
						throw new KSPException(TM324_errorCode, "İrtibat adresindeki posta kodu alanının uzunluğu 5 olmalıdır.");
					}
				}
			}
			else {
				yabanciIl = spin.getAsString("ADRES_IRTIBAT_YABANCI_IL");
				yabanciBolge = spin.getAsString("ADRES_IRTIBAT_YABANCI_BOLGE");
				// KSP-8659 issue geregi yabanci bolge zorunlu alan olmaktan
				// cikarildi
				if (yabanciBolge != null && yabanciBolge.length() > YABANCI_BOLGE_LENGTH)
					throw new KSPException(X002_errorCode, "yabancı bölge alanının uzunluğu en fazla 50 olmalıdır");
				if (yabanciIl.equals(""))
					throw new KSPException(TM431_errorCode, "Ülke Kodu TR degilse yabancı il bilgisi zorunludur");
				if (yabanciIl.length() > YABANCI_IL_LENGTH)
					throw new KSPException(X002_errorCode, "yabancı il alanının uzunluğu en fazla 50 olmalıdır");
				if (!postaKodu.equals("") && postaKodu.length() > POSTA_KODU_YB_LENGTH) {
					throw new KSPException(TM325_errorCode, "İrtibat adresindeki posta kodu alanının uzunluğu max 10 olmalıdır.");
				}
				if (yabanciIl.length() < 3 || yabanciIl.length() > 50) {
					throw new KSPException(TH309_errorCode,
					        "Yabancı İl alanına en az 3 en fazla 50 karakter girilebilir ve küçük harf kullanılmamalıdır.");
				}
			}

			String cepTel = "";

			cepTel = spin.existsKey("ADRES_IRTIBAT_CEP_NO") ? spin.getAsString("ADRES_IRTIBAT_CEP_NO") : "";
			if (cepTel.length() > TEL_TOTAL_LENGTH)
				throw new KSPException(TM439_errorCode, "Cep telefon no alanının uzunluğu 15 karakteri geçmemelidir.");

			String email1 = (spin.existsKey("ADRES_IRTIBAT_EMAIL1")) ? spin.getAsString("ADRES_IRTIBAT_EMAIL1") : "";
			if (!email1.equals("") && email1.length() > EMAIL_LENGTH)
				throw new KSPException(X002_errorCode, "email alanının uzunluğu en fazla 50 olmalıdır");
			if (!email1.equals("")) {
				Pattern p = Pattern.compile(EMAIL_REG_EX);
				Matcher m = p.matcher(email1);
				if (!m.matches())
					throw new KSPException(ErrorConstants.F007_errorCode, "E-mail adresi normlara uygun olmalıdır");
			}

			if (adres1.indexOf("\"") > -1 || adres2.indexOf("\"") > -1 || adres3.indexOf("\"") > -1 || semt.indexOf("\"") > -1
			        || mahKoy.indexOf("\"") > -1
			        || ilKodu.indexOf("\"") > -1 || yabanciBolge.indexOf("\"") > -1 || yabanciIl.indexOf("\"") > -1 || postaKodu.indexOf("\"") > -1
			        || cepTel.indexOf("\"") > -1 || email1.indexOf("\"") > -1)
				throw new KSPException(ErrorConstants.TM645_errorCode, "Adres bilgileri içinde tırnak işareti (\") bulunmamalıdır.");

			if (spin.existsKey("ADRES_IRTIBAT_ULKE") && spin.getAsString("ADRES_IRTIBAT_ULKE").equals("XX")) {
				throw new KSPException(TM705_errorCode, "Tanımsız ülke kodu iletilmemelidir.");
			}

			String undefinedCounties = CacheUtil.getGeneralParamByKeyCode(KSPConstants.GENERAL_PARAM_UNDEFINED_COUNTIES, "").getKeyValue();
			String undefinedCountyCodes[] = undefinedCounties.trim().split(",");

			if (spin.existsKey("ADRES_IRTIBAT_ILCE") && ArrayUtils.contains(undefinedCountyCodes, spin.getAsString("ADRES_IRTIBAT_ILCE"))) {
				throw new KSPException(TM706_errorCode, "Tanımsız ilce kodu iletilmemelidir.");
			}

			if (investor.getInvStat().equals(PASIF)) {
				throw new KSPException(Y124_errorCode, "INVESTORS Listesindeki kaydın durumu “P:Pasif” olmamalıdır.");
			}

			if (spin.existsKey("HESAPNO") && !("".equals(spin.getAsString("HESAPNO")))) {
				if ((ServiceExecuter.execute(new SP().setServiceName(MksServiceEnum.VALIDATE_ACCOUNT_BY_REG_NO).put("REG_NO", investor.getRegistryNo())
				        .put("ACC_NO", spin.getAsString("HESAPNO")).put("MBR_ID", mbrId)).getAsString("RESULT")).equals("FALSE"))
					throw new KSPException(Y082_errorCode, "Sicil numarası üye koduna ait olmalıdır.");
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	/**
	 * <b>Servis adi: </b>ACCOUNT_UPDATE_ADDRESS <br>
	 * <b>Amac: </b>Yatırımcıya ait adres bilgileirni günceller.Eski adres bilgisi silinip yerine yenisi yaratılır. <br>
	 * <b>Spec: </b>TH34 (https://confluence.mkk.com.tr/pages/viewpage.action?pageId=8128125) <br>
	 * <b>Input: MKK_SICIL_NO,MEMBER_ID,ADRES_IRTIBAT_ULKE,HESAPNO,ADRES_IRTIBAT_ILCE, ADRES_IRTIBAT_POSTA_KODU</b> <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>
	 * </ul>
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_UPDATE_ADDRESS, validatorMethod = "updateAddressValidator")
	public SP processOrder_UPDATE_ADDRESS(SP spBag) throws KSPException {
		String seqNo = "";
		String msgOID = "";
		String sendRef = "";
		String sendMember = "";
		String purpose = "";
		try {
			Session session = HibernateUtil.getSession();
			seqNo = spBag.get("ORDER_INDEX").toString();
			
			String mbrId = spBag.existsKey("MEMBER_ID") ? spBag.get("MEMBER_ID").toString() : "";
			String criRegisterNumber = spBag.get("MKK_SICIL_NO").toString(); // MKK Sicil No
			Investor investor = AccountUtil.getInvestorByRegNo(criRegisterNumber);
			Member updMember = AccountUtil.getMember(mbrId);

			msgOID = spBag.getAsString("MESSAGE_OID");
			sendRef = spBag.getAsString("SENDER_REFERENCE");
			sendMember = spBag.getAsString("SENDER_MEMBER");
			purpose = spBag.getAsString("PURPOSE");

			validate(spBag, investor, updMember.getObjid());

			ArrayList<String> accList = new ArrayList<String>();

			if (spBag.existsKey("HESAPNO") && !("".equals(spBag.getAsString("HESAPNO")))) {
				SP outSP = ServiceExecuter.execute(
				        new SP().setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT).put("MEMBER_ID", mbrId).put("ACC_NO", spBag.getAsString("HESAPNO")));
				accList.add(outSP.getAsString("ACC_OID"));
			}

			Address vobAddress = null;
			List list = AccountUtil.getAddressesByRegNoOid(investor.getObjid(), "");
			for (int i = 0; i < list.size(); i++) {
				Address address = (Address) list.get(i);

				if (address.getAddressClass().equals("I")) {

					if (StringUtils.isNotBlank(spBag.get("ADRES_IRTIBAT_CEP_NO").toString())) {
						Pattern p = Pattern.compile(MOBIL_REG_EX);
						Matcher m = p.matcher(spBag.get("ADRES_IRTIBAT_CEP_NO").toString());
						if (!m.matches())
							throw new KSPException(ErrorConstants.TH035_errorCode,
							        "Cep Telefonu en az 10, en fazla 14 nümerik değerden oluşmalıdır. Örnek1: 5357654321 Örnek2: 05357654321 Örnek3: 00905357654321");
					}

					if (!spBag.get("ADRES_IRTIBAT_ADRES_TURU").toString().equals(ADRES_TURU_ADNKS)) {
						vobAddress = address;
						address.setAddressType(spBag.get("ADRES_IRTIBAT_ADRES_TURU").toString());


						if (spBag.existsAndNotBlank("ADRES_IRTIBAT_CEP_NO"))
							address.setMobile(spBag.getAsString("ADRES_IRTIBAT_CEP_NO"));
						
						if (spBag.existsAndNotBlank("ADRES_IRTIBAT_EMAIL1"))
							address.setEmail1(spBag.getAsString("ADRES_IRTIBAT_EMAIL1"));


						if (spBag.existsKey("ADRES_IRTIBAT_POSTA_KODU"))
							address.setPostalCode(spBag.get("ADRES_IRTIBAT_POSTA_KODU").toString());

						String countryCode = spBag.get("ADRES_IRTIBAT_ULKE").toString();
						AccountUtil.getCountry(countryCode);
						address.setDistrict(spBag.get("ADRES_IRTIBAT_SEMT").toString());
						address.setWard(countryCode.equals(TURKIYE) ? spBag.get("ADRES_IRTIBAT_MAHALLE").toString() : null);
						address.setState(countryCode.equals(TURKIYE) ? null : spBag.get("ADRES_IRTIBAT_YABANCI_BOLGE").toString());

						if (spBag.existsKey("ADRES_IRTIBAT_ILCE") && countryCode.equals(TURKIYE))
							address.setTownship(spBag.get("ADRES_IRTIBAT_ILCE").toString());
						else
							address.setTownship(null);
						address.setAddress1(spBag.get("ADRES_IRTIBAT_ADRES1").toString());
						address.setAddress2(spBag.get("ADRES_IRTIBAT_ADRES2").toString());
						address.setAddress3(spBag.get("ADRES_IRTIBAT_ADRES3").toString());

						String cityCode = countryCode.equals(TURKIYE) ? spBag.get("ADRES_IRTIBAT_IL").toString()
						        : spBag.get("ADRES_IRTIBAT_YABANCI_IL").toString();

						if (countryCode.equals(TURKIYE)) {
							City city = AccountUtil.getCityByCode(cityCode);
							address.setCityIdOId(city != null ? city.getObjid() : null);
							address.setCityName(null);
						}
						else {
							address.setCityName(cityCode);
							address.setCityIdOId(null);
						}
						address.setCountryCode(countryCode);
						address.setRecordStatus(STATUS_ACTIVE);
						address.setUpdMbrIdOid(updMember.getObjid());

						session.update(address);
						AccountUtil.createAddressesLogs(updMember.getObjid(), address, msgOID, msgOID,
						        accList.size() == 0 ? null : accList.get(0).toString(), null, new BigDecimal(seqNo));// leaving entry msgidoid null cause this is a single step update process

						session.flush();
						break;
					}
					else if (investor.getForeignFlg().equals(KSPConstants.UYRUK_YERLI) && investor.getGercekTuzel().equals(KSPConstants.KIMLIK_GERCEK)) {
						
						String cepNo = spBag.existsAndNotBlank("ADRES_IRTIBAT_CEP_NO") ? spBag.getAsString("ADRES_IRTIBAT_CEP_NO"): address.getMobile();
						String email = spBag.existsAndNotBlank("ADRES_IRTIBAT_EMAIL1") ? spBag.getAsString("ADRES_IRTIBAT_EMAIL1"): address.getEmail1();
						
						int tcknQueryCount = MernisUtil.getMernisLogQueryCount(investor.getMernis(), "2", mbrId);
						int totalMernisQueryNumber = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode("MERNIS_TOTAL_QUERY_NUMBER", "10").getKeyValue());
						if (tcknQueryCount >= totalMernisQueryNumber)
							throw new KSPException(ErrorConstants.TH010_errorCode, "Bu TCKN için günlük sorgulanabilen değer sayısı aşılmıştır. ");

						String accNoOid = accList.size() == 0 ? "" : accList.get(0).toString();
						if (AccountUtil.isAdnksTempAddressExists(investor)) {
							updateCommAddress(address.getObjid(), updMember.getObjid(), msgOID, seqNo, accNoOid, cepNo, email);

							throw new KSPException(ErrorConstants.TH034_errorCode, "Bu sicil için daha önce adres güncelleme talebi yapılmıştır.");
						}

						boolean isOlderAddressExists = AccountUtil.isOlderAddressExists(investor);

						TempAddress tempAddress = new TempAddress();
						tempAddress.setAddressClass(ADRES_IRTIBAT);
						tempAddress.setAddressType(ADRES_TURU_ADNKS);
						// Daha once olusturulan adres varsa tekrar ADNKS sorgusu yapma
						tempAddress.setAdnksCheck(isOlderAddressExists ? ADRESS_ADNKS_NO : ADRESS_ADNKS_YES);
						tempAddress.setUpdatingAddress(address);

						if (isOlderAddressExists) 
							updateCommAddress(address.getObjid(), updMember.getObjid(), msgOID, seqNo, accNoOid, cepNo, email);
						else {
							tempAddress.setMobile(cepNo);
							tempAddress.setEmail1(email);
						}

						tempAddress.setInvestor(investor);
						tempAddress.setMember(updMember);
						tempAddress.setEntryDate(new MKKDateTime(true).getTime());
						tempAddress.setEntryMsgIdOid(msgOID);
						tempAddress.setEntryMsgSeqNo(new BigDecimal(seqNo));
						tempAddress.setOpStat(KSPConstants.OP_STAT_ONAY);
						tempAddress.setRecordStatus(STATUS_ACTIVE);

						session.save(tempAddress);
						session.flush();
					}

				}
			}

			boolean vob = false;

			Query<?> query = session.createQuery("select ai.account from AccountIdentity ai  where ai.investor.registryNo = :reg_no and ai.account.vob != :vb ");
			query.setParameter("reg_no", investor.getRegistryNo());
			query.setParameter("vb", HAYIR);

			if (query.iterate().hasNext()) {
				vob = true;
			}

			if (vob && vobAddress != null) {
				SP notifSP = new SP();
				notifSP.put("VERSION", KSPConstants.VERSION);
				notifSP.put("RegNo", investor.getRegistryNo());
				if (StringUtils.isNotEmpty(vobAddress.getAddressType()))
					notifSP.put("AddresType", vobAddress.getAddressType());
				if (StringUtils.isNotEmpty(vobAddress.getTel()))
					notifSP.put("TelephoneNumber", vobAddress.getTel());
				if (StringUtils.isNotEmpty(vobAddress.getMobile()))
					notifSP.put("CellTelephoneNumber", vobAddress.getMobile());
				if (StringUtils.isNotEmpty(vobAddress.getFax()))
					notifSP.put("FaxNumber", vobAddress.getFax());
				if (StringUtils.isNotEmpty(vobAddress.getEmail1()))
					notifSP.put("Email1", vobAddress.getEmail1());
				if (StringUtils.isNotEmpty(vobAddress.getEmail2()))
					notifSP.put("Email2", vobAddress.getEmail2());
				if (StringUtils.isNotEmpty(vobAddress.getEmail3()))
					notifSP.put("Email3", vobAddress.getEmail3());
				if (StringUtils.isNotEmpty(vobAddress.getPostalCode()))
					notifSP.put("PostalCode", vobAddress.getPostalCode());
				if (StringUtils.isNotEmpty(vobAddress.getState()))
					notifSP.put("State", vobAddress.getState());
				if (StringUtils.isNotEmpty(vobAddress.getDistrict()))
					notifSP.put("District", vobAddress.getDistrict());
				if (StringUtils.isNotEmpty(vobAddress.getWard()))
					notifSP.put("Ward", vobAddress.getWard());
				if (StringUtils.isNotEmpty(vobAddress.getTownship()))
					notifSP.put("Township", vobAddress.getTownship());
				if (StringUtils.isNotEmpty(vobAddress.getAddress1()))
					notifSP.put("AddressPartOne", vobAddress.getAddress1());
				if (StringUtils.isNotEmpty(vobAddress.getAddress2()))
					notifSP.put("AddressPartSecond", vobAddress.getAddress2());
				if (StringUtils.isNotEmpty(vobAddress.getAddress3()))
					notifSP.put("AddressPartThird", vobAddress.getAddress3());
				if (StringUtils.isNotEmpty(vobAddress.getCityName()))
					notifSP.put("ForeignCity", vobAddress.getCityName());
				if (StringUtils.isNotEmpty(vobAddress.getCountryCode()))
					notifSP.put("CountryCode", vobAddress.getCountryCode());

				City city = CacheHelper.getCacheByOid(vobAddress.getCityIdOId(), City.class);
				if (city != null && city.getCityCode() != null) {
					notifSP.put("City", city.getCityCode().length() < 2 ? "0" + city.getCityCode() : city.getCityCode());
				}
				// Hesabın yeni Adres bigileri bildirim sistemi aracılığıyla
				// Takasbank’a iletilir. a long time ago in a galaxy far far
				// away
				if (!(investor.getGercekTuzel().equals(KIMLIK_GERCEK) && investor.getForeignFlg().equals(UYRUK_YERLI)))
					AccountUtil.makeNotification(_0000_errorCode, (spBag.existsKey("SEQ_NO") ? spBag.getAsString("SEQ_NO") : "1"),
					        spBag.getAsString("MESSAGE_OID"), AccountConstants.VOB_ADDRESS_UPDATE, spBag.getAsString("SENDER_REFERENCE"),
					        spBag.getAsString("SENDER_MEMBER"), notifSP, false);
			}

			spBag.put("ERROR_CODE", _0000_errorCode);
			spBag.put("TYPE", KSPConstants.HESAP);
			spBag.put("PURPOSE", AccountConstants.PURPOSE_UPDATE_ADDRESS);
			spBag.put("ORDER_INDEX", (!seqNo.equals("") && Long.parseLong(seqNo) >= 1) ? spBag.getAsString("ORDER_INDEX") : "1");
			spBag.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
			try {
				ServiceExecuter.execute(spBag);
			}
			catch (Exception e) {
				ExceptionHandler.throwException(e);
			}

			if (spBag.existsKey("FROM_CSV")) {
				String csvRow = spBag.getAsString("CSV_ROW");
				MessageDetailUtil.createMessageDetailWithNewTrx(msgOID, seqNo, csvRow, null);
			}

			session.flush();
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, e);
			if (spBag.existsKey("FROM_CSV")) {
				MessageDetailUtil.createMessageDetailWithNewTrx(msgOID, seqNo, spBag.getAsString("CSV_ROW"), e);
				AccountUtil.makeNotification(new KSPException(e).getCode(), seqNo, msgOID, purpose, sendRef, sendMember, spBag, true);
			}

			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	@MksService(serviceName = MksServiceEnum.ACCOUNT_UPDATE_COMMUNICATION_ADDRESS)
	public SP updateCommunicationAddress(SP spIn) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			String addressOid = spIn.getAsString("ADDRESS_OID");
			String updatedMemberOid = spIn.getAsString("UPDATED_MEMBER_OID");
			String msgOID = spIn.getAsString("MESSAGE_OID");
			String seqNo = spIn.getAsString("SEQ_NO");
			String csdAccIdOid = spIn.getAsString("CSD_ACC_ID_OID");

			Address address = session.get(Address.class, addressOid);

			if (StringUtils.equals(updatedMemberOid, address.getUpdMbrIdOid()) || spIn.existsAndNotBlank("ADRES_IRTIBAT_CEP_NO"))
				address.setMobile(spIn.getAsString("ADRES_IRTIBAT_CEP_NO"));


			if (StringUtils.equals(updatedMemberOid, address.getUpdMbrIdOid()) || spIn.existsAndNotBlank("ADRES_IRTIBAT_EMAIL"))
				address.setEmail1(spIn.getAsString("ADRES_IRTIBAT_EMAIL"));
			address.setUpdMbrIdOid(updatedMemberOid);
			session.update(address);
			session.flush();

			AccountUtil.createAddressesLogs(updatedMemberOid, address, msgOID, msgOID, csdAccIdOid, null, new BigDecimal(seqNo));
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	/**
	 * Adres Degisiklik CSV
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_ADRES_BILGILERI_DEGISIKLIK_CSV, validatorMethod = "processOrder_UPDATE_ADDRESS_CSV_validator")
	public SP processOrder_UPDATE_ADDRESS_CSV(SP spIn) throws KSPException {
		Session session = null;
		SP spout = new SP();

		String msgOID = spIn.getAsString("MESSAGE_OID");
		String messageId = spIn.getAsString("MESSAGE_ID");
		String sendRef = spIn.getAsString("SENDER_REFERENCE");
		String sendMember = spIn.getAsString("SENDER_MEMBER");
		String purpose = spIn.getAsString("PURPOSE");
		String sender = spIn.getAsString("SENDER");
		String csvString = spIn.getAsString("CSV");
		CsvReader csv = null;
		String csvRow = "";

		try {

			session = HibernateUtil.getSession();
			csv = CsvReader.parse(csvString);
			int csvRowCount = CsvUtil.getCsvRowCount(csvString);
			HashSet regNoSet = new HashSet(csvRowCount * 3 / 2);
			AccountUtil.call_ACCESS_CONTROL_UPDATE_MESSAGE_ORDER_COUNT(msgOID, String.valueOf(csvRowCount));

			if (csv != null) {
				while (csv.readRecord()) {

					csvRow = csv.getRawRecord();
					String regNo = csv.get(2);
					String seqNo = csv.get(0);
					String cepTel = csv.get(15);
					String email = csv.get(16);

					if (regNoSet.contains(regNo)) {
						KSPException ex = new KSPException(TM467_errorCode,
						        "Ayni sicil numarasi ile ilgili birden fazla adres güncelleme emri olmamalidir.");
						MessageDetailUtil.createMessageDetailWithNewTrx(msgOID, seqNo, csvRow, ex);
						continue;
					}
					regNoSet.add(regNo);

					SP bag = generateSP(csv);
					bag.put("MESSAGE_OID", msgOID);
					bag.put("MESSAGE_ID", messageId);
					bag.put("SENDER_REFERENCE", sendRef);
					bag.put("SENDER_MEMBER", sendMember);
					bag.put("PURPOSE", purpose);
					bag.put("SENDER", sender);
					bag.put("FROM_CSV", "true");
					bag.put("CSV_ROW", csvRow);
					bag.put("ADRES_IRTIBAT_CEP_NO", cepTel);
					bag.put("ADRES_IRTIBAT_EMAIL1", email);

					bag.setServiceName(MksServiceEnum.ACCOUNT_UPDATE_ADDRESS);
					ServiceExecuter.executeInQueue(bag, JMSConstants.WEBLOGIC_JMS_ACCOUNT_QUEUE);
				}
				session.flush();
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

		csv = null;
		return spout;
	}

	private static SP generateSP(CsvReader csv) throws IOException {

		SP bag = new SP();
		String seqNo = csv.get(0); // 1. Order Index
		String mbrId = csv.get(1); // 2. Hesap açan üye kodu
		String regNo = csv.get(2); // 3. MKK Sicil No
		String adressType = csv.get(3); // 4. Adres Türü (E)v/(I)s/(D)iger
		String adres1 = csv.get(4); // 5. Adres 1
		String adres2 = csv.get(5); // 6. Adres 2
		String adres3 = csv.get(6); // 7. Adres 3
		String semt = csv.get(7); // 8. Semt
		String mahKoy = csv.get(8); // 9. Mahalle Koy
		String ilceKodu = csv.get(9); // 10.ilce kodu
		String ilKodu = csv.get(10); // 11.il kodu
		String yabanciIl = csv.get(11); // 12.yabanci il
		String yabanciBolge = csv.get(12); // 13.yabanci bolge
		String ulkeKodu = csv.get(13); // 14.ulke kodu
		String postaKodu = csv.get(14); // 15.posta kodu
		// String tel = csv.get(15); // 16.Telefon
		// String fax = csv.get(16); // 17.fax
		String cepTel = csv.get(17); // 18.cep tel
		String email = csv.get(18); // 19.Email
		// String web = csv.get(19); // 20.Web

		bag.put("ORDER_INDEX", seqNo);
		bag.put("MEMBER_ID", mbrId);
		bag.put("MKK_SICIL_NO", regNo);
		bag.put("ADRES_IRTIBAT_ADRES_TURU", adressType);
		bag.put("ADRES_IRTIBAT_ADRES1", adres1);
		bag.put("ADRES_IRTIBAT_ADRES2", adres2);
		bag.put("ADRES_IRTIBAT_ADRES3", adres3);
		bag.put("ADRES_IRTIBAT_CEP_NO", cepTel);
		bag.put("ADRES_IRTIBAT_ULKE", ulkeKodu);
		bag.put("ADRES_IRTIBAT_IL", ilKodu);
		bag.put("ADRES_IRTIBAT_YABANCI_IL", yabanciIl);
		bag.put("ADRES_IRTIBAT_ILCE", ilceKodu);
		bag.put("ADRES_IRTIBAT_SEMT", semt);
		bag.put("ADRES_IRTIBAT_MAHALLE", mahKoy);
		bag.put("ADRES_IRTIBAT_YABANCI_BOLGE", yabanciBolge);
		bag.put("ADRES_IRTIBAT_POSTA_KODU", postaKodu);
		bag.put("ADRES_IRTIBAT_EMAIL1", email);

		return bag;
	}

	private static void updateCommAddress(String addressOid, String updMemberOid, String msgOid, String seqNo, String accNoOid, String cepNo, String email) throws KSPException {
		SP updateCommAddressSP = new SP();
		updateCommAddressSP.setServiceName(MksServiceEnum.ACCOUNT_UPDATE_COMMUNICATION_ADDRESS);
		updateCommAddressSP.put("ADDRESS_OID", addressOid);
		updateCommAddressSP.put("UPDATED_MEMBER_OID", updMemberOid);
		updateCommAddressSP.put("MESSAGE_OID", msgOid);
		updateCommAddressSP.put("SEQ_NO", seqNo);
		updateCommAddressSP.put("CSD_ACC_ID_OID", accNoOid);
		updateCommAddressSP.put("ADRES_IRTIBAT_CEP_NO", cepNo);
		updateCommAddressSP.put("ADRES_IRTIBAT_EMAIL", email);

		ServiceExecuter.executeInNewTx(updateCommAddressSP);
	}

}