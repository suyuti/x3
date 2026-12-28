package tr.com.mkk.ksp.account;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

import org.apache.commons.lang3.ArrayUtils;
import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.internal.AccountUtil;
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
import tr.com.mkk.ksp.core.model.MemberModel;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Account)
public class TH51CSV {

	@MksService(serviceName = MksServiceEnum.UPDATE_OR_ADD_ADDRESS_ADNKS_SICIL_TH51_CSV)
	public SP updateAdnksAddressSicilNo(SP spIn) throws KSPException {
		CsvReader csv = null;
		String csvRow = "";
		try {
			String csvString = spIn.getAsString("CSV");
			String messageOid = spIn.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID);

			csv = CsvReader.parse(csvString);

			if (csv != null) {
				SP serviceSP = new SP(spIn);
				serviceSP.remove("CSV");
				serviceSP.setServiceName(MksServiceEnum.ACCOUNT_ADD_UPDATE_ADDRESS);

				String siraNo = "";
				HashMap registryMap = new HashMap();
				while (csv.readRecord()) {
					try {
						csvRow = csv.getRawRecord();

						siraNo = csv.get(0);
						String mkkSicilNo = csv.get(1);
						if (registryMap.containsKey(mkkSicilNo))
							throw new KSPException(ErrorConstants.TH009_errorCode);
						else
							registryMap.put(mkkSicilNo, mkkSicilNo);

						SP invSp = new SP();
						invSp.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_REGNO);
						invSp.put("CRI_REG_NO", mkkSicilNo);
						invSp.put("INV_STAT", KSPConstants.HEPSI);
						invSp = ServiceExecuter.execute(invSp);
						if (!invSp.existsKey("INV_OID"))
							throw new KSPException(ErrorConstants.TH008_errorCode, "mkk Sicil Numarasına ait invester tablosunda kayıt bulunamadı.");

						if (StringUtils.equals(invSp.getAsString("FOREIGN_FLAG"), KSPConstants.UYRUK_YERLI) && StringUtils.equals(invSp.getAsString("GERCEK_TUZEL"), KSPConstants.UYRUK_YABANCI)) {
							serviceSP.put("ORDER_INDEX", siraNo);
							serviceSP.put("MKK_SICIL_NO", mkkSicilNo);
							serviceSP.put("ADRES_IRTIBAT_ADRES_TURU", csv.get(2));
							serviceSP.put("ADRES_IRTIBAT_ADRES1", csv.get(3));
							serviceSP.put("ADRES_IRTIBAT_ADRES2", csv.get(4));
							serviceSP.put("ADRES_IRTIBAT_ADRES3", csv.get(5));
							serviceSP.put("ADRES_IRTIBAT_IL", csv.get(6));
							serviceSP.put("ADRES_IRTIBAT_ILCE", csv.get(7));
							serviceSP.put("ADRES_IRTIBAT_SEMT", csv.get(8));
							serviceSP.put("ADRES_IRTIBAT_MAHALLE", csv.get(9));
							serviceSP.put("ADRES_IRTIBAT_YABANCI_IL", csv.get(10));
							serviceSP.put("ADRES_IRTIBAT_YABANCI_BOLGE", csv.get(11));
							serviceSP.put("ADRES_IRTIBAT_ULKE", csv.get(12));
							serviceSP.put("ADRES_IRTIBAT_POSTA_KODU", csv.get(13));
							serviceSP.put("ADRES_IRTIBAT_CEP_NO", csv.get(14));
							serviceSP.put("ADRES_IRTIBAT_EMAIL1", csv.get(15));
							serviceSP.put("CSV_ROW", csvRow);

							ServiceExecuter.executeInQueue(serviceSP, JMSConstants.WEBLOGIC_JMS_ACCOUNT_QUEUE);
						}
						else {
							KSPException ex = new KSPException(ErrorConstants.TH007_errorCode, "TH007: Yatırımcın tipi yerli gerçek olmalıdır.  bu hatayı verip bir sonraki satıra geçebilirsin");
							MessageDetailUtil.createMessageDetailWithNewTrx(messageOid, siraNo, csvRow, ex);
							continue;
						}
					}
					catch (Exception e) {
						MessageDetailUtil.createMessageDetailWithNewTrx(messageOid, siraNo, csvRow, e);
					}
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			if (csv != null)
				csv.close();
		}

		return new SP();
	}

	/**
	 * <b>Servis adi: </b>ACCOUNT_ADD_UPDATE_ADDRESS <br>
	 * <b>Amac: </b>ADRESSES listesinde o sicile ait iletilen türde adres varsa bildirilen adres bilgileri ile güncellenir.Yoksa Yeni bir kayıt oluşturulur. Aynı kayıt Eski adres bilgisi silinip
	 * yerine yenisi yaratılır. <br>
	 * <b>Spec: </b>TH51 (https://confluence.mkk.com.tr/pages/viewpage.action?pageId=68256242) <br>
	 * 
	 * @param spIn girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@SuppressWarnings({ "rawtypes" })
	@MksService(serviceName = MksServiceEnum.ACCOUNT_ADD_UPDATE_ADDRESS)
	public SP processOrder_ADD_UPDATE_ADDRESS(SP spIn) throws KSPException {
		String orderIndex = "";
		String msgOID = "";
		String sendRef = "";
		String sendMember = "";
		String purpose = "";
		String csvRow = "";
		String siraNo = "";

		try {
			orderIndex = spIn.getAsString("ORDER_INDEX");
			String mkkSicilNo = spIn.get("MKK_SICIL_NO").toString();// MKK Sicil No
			siraNo = spIn.get("ORDER_INDEX").toString();// Sıra No

			Investor investor = AccountUtil.getInvestorByRegNo(mkkSicilNo);

			msgOID = spIn.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID);
			sendRef = spIn.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_REFERENCE);
			sendMember = spIn.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_MEMBER_CODE);
			purpose = spIn.getAsString(KSPConstants.MESSAGE_PARAM_PURPOSE);
			csvRow = spIn.getAsString("CSV_ROW");

			validate(spIn, investor);

			Iterator addList = investor.getAddress().iterator();
			boolean isProcess = false;
			while (addList.hasNext()) {
				Address currentAddress = (Address) addList.next();
				if (StringUtils.equals(KSPConstants.ADRES_IRTIBAT, currentAddress.getAddressClass())) {
					saveOrUpdateAddress(currentAddress, spIn, currentAddress.getMbrIdOid(), msgOID, orderIndex, currentAddress.getRegistryNoOid());
					isProcess = true;
					break;
				}
			}

			if (!isProcess) {
				saveOrUpdateAddress(null, spIn, new MemberModel().findByMbrId(sendMember).getObjid(), msgOID, orderIndex, investor.getObjid());
			}
			else {
				Session session = HibernateUtil.getSession();

				Query<?> query = session.createQuery("select ta from TempAddress as ta " +
				        " where ta.investor.registryNo = :regNo " +
				        " and ta.adnksCheck in ('B','E') ");

				query.setParameter("regNo", Integer.parseInt(mkkSicilNo));
				List<?> list = query.list();
				if (list.size() == 0) {
					query = session.createQuery("select ta from TempAddress as ta " +
					        " where ta.tempInvestor.registryNo = :regNo " +
					        " and ta.adnksCheck in ('B','E') ");

					query.setParameter("regNo", Integer.parseInt(mkkSicilNo));
					list = query.list();
				}
				for (int i = 0; i < list.size(); i++) {
					TempAddress ta = (TempAddress) list.get(i);
					ta.setAdnksCheck(KSPConstants.ADDRESS_ADNKS_MANUAL);
					session.update(ta);
					session.flush();
				}
			}
			MessageDetailUtil.createMessageDetailWithNewTrx(msgOID, siraNo, csvRow, null);

		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, e);
			MessageDetailUtil.createMessageDetailWithNewTrx(msgOID, siraNo, csvRow, e);
			AccountUtil.makeNotification(new KSPException(e).getCode(), orderIndex, msgOID, purpose, sendRef, sendMember, spIn, true);

		}

		return spIn;
	}

	private void saveOrUpdateAddress(Address address, SP spIn, String mbrIdOid, String msgOID, String orderIndex, String investorOid) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			String adres1 = spIn.getAsString("ADRES_IRTIBAT_ADRES1");
			String adres2 = spIn.getAsString("ADRES_IRTIBAT_ADRES2");
			String adres3 = spIn.getAsString("ADRES_IRTIBAT_ADRES3");
			String ilKodu = spIn.getAsString("ADRES_IRTIBAT_IL");
			String ilce = spIn.getAsString("ADRES_IRTIBAT_ILCE");
			String semt = spIn.getAsString("ADRES_IRTIBAT_SEMT");
			String mahalleKoy = spIn.getAsString("ADRES_IRTIBAT_MAHALLE");
			String yabanciIl = spIn.getAsString("ADRES_IRTIBAT_YABANCI_IL");
			String yabanciBolge = spIn.getAsString("ADRES_IRTIBAT_YABANCI_BOLGE");
			String ulkeKodu = spIn.getAsString("ADRES_IRTIBAT_ULKE");
			String postaKodu = spIn.getAsString("ADRES_IRTIBAT_POSTA_KODU");
			String cepTelNo = spIn.getAsString("ADRES_IRTIBAT_CEP_NO");
			String emailAdresi = spIn.getAsString("ADRES_IRTIBAT_EMAIL1");
			String adresTuru = spIn.getAsString("ADRES_IRTIBAT_ADRES_TURU");

			if (address == null) {
				address = new Address();
				address.setAddressClass(KSPConstants.ADRES_IRTIBAT);
			}

			address.setAddress1(adres1);
			address.setAddress2(adres2);
			address.setAddress3(adres3);
			address.setAddressType(adresTuru);
			address.setRegistryNoOid(investorOid);

			if (ulkeKodu.equals(KSPConstants.TURKIYE)) {
				City city = AccountUtil.getCityByCode(ilKodu);
				address.setCityIdOId(city != null ? city.getObjid() : null);
				address.setCityName(null);
				address.setWard(mahalleKoy);
				address.setState(null);

				if (StringUtils.isNotBlank(ilce))
					address.setTownship(ilce);
			}
			else {
				address.setCityName(yabanciIl);
				address.setCityIdOId(null);
				address.setTownship(null);
				address.setWard(null);
				address.setState(yabanciBolge);
			}

			address.setDistrict(semt);
			address.setPostalCode(postaKodu);
			address.setMobile(cepTelNo);
			address.setEmail1(emailAdresi);
			address.setCountryCode(ulkeKodu);
			session.saveOrUpdate(address);
			session.flush();

			AccountUtil.createAddressesLogs(mbrIdOid, address, msgOID, msgOID, null, null, new BigDecimal(orderIndex));
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	public static void validate(SP spin, Investor investor) throws KSPException {
		final int ADRES_LENGTH = 100;
		final int SEMT_LENGTH = 20;
		final int MAHALLE_LENGTH = 50;
		final int POSTA_KODU_TR_LENGTH = 5;
		final int POSTA_KODU_YB_LENGTH = 10;
		final int YABANCI_BOLGE_LENGTH = 50;
		final int YABANCI_IL_LENGTH = 50;
		final int EMAIL_LENGTH = 50;
		final int UYE_KODU_LENGTH = 8;
		final int TEL_TOTAL_LENGTH = 15;
		final int ULKE_LENGTH = 2;
		boolean isRegisterNoUsing = false;
		boolean isRegNoIdenMember = false;
		boolean isAccountIdentityFound = false;
		Session session = null;

		try {
			session = HibernateUtil.getSession();
			String mbrId = spin.existsKey("MEMBER_ID") ? spin.get("MEMBER_ID").toString() : spin.get("SENDER_MEMBER").toString();

			SP authBag = AccountUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(spin.get("SENDER").toString(), mbrId, KSPConstants.HESAP,
			        spin.getAsString("PURPOSE"));
			if (authBag.isEmpty()) {
				throw new KSPException(ErrorConstants.MY04_errorCode, "Kullanıcının üye üzerinde adres değiştirme yetkisi olmalıdır.");
			}

			if (investor == null)
				throw new KSPException(ErrorConstants.TH012_errorCode, "Yatırımcı aktif olmalıdır.");

			AccountIdentity identity = null;
			Query<?> queryAccIden = session.createQuery("select ai from AccountIdentity ai where ai.investor.registryNo = :registryNo ");
			queryAccIden.setParameter("registryNo", investor.getRegistryNo());
			ListIterator<?> list = queryAccIden.list().listIterator();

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
			if (isAccountIdentityFound && !isRegNoIdenMember && !StringUtils.equals(AccountUtil.call_ACCESS_CONTROL_GET_DEFINED_USER(spin.getAsString("SENDER")), KSPConstants.MKK_KULLANICISI)) {
				throw new KSPException(ErrorConstants.TH967_errorCode, "İlgili üyede güncellenmek istenen sicil ile eşleşmiş herhangi bir hesap olmalıdır.");
			}
			if (spin.existsKey("FROM_CSV")) {

				if (mbrId.equals("") || mbrId.length() > UYE_KODU_LENGTH)
					throw new KSPException(ErrorConstants.X002_errorCode, "Üye kodu hatalı");

				if (!spin.getAsString("SENDER_MEMBER").equals(KSPConstants.MKK_CODE) && !mbrId.equals(spin.getAsString("SENDER_MEMBER")))
					throw new KSPException(ErrorConstants.TH333_errorCode, "Üye kodu, mesajı gönderen üye kodu ile aynı olmalıdır.");

				if (!spin.getAsString("ADRES_IRTIBAT_POSTA_KODU").equals("") && ((spin.getAsString("ADRES_IRTIBAT_ULKE").equals("TR")
				        && spin.getAsString("ADRES_IRTIBAT_POSTA_KODU").length() != POSTA_KODU_TR_LENGTH)
				        || (!spin.getAsString("ADRES_IRTIBAT_ULKE").equals("TR")
				                && spin.getAsString("ADRES_IRTIBAT_POSTA_KODU").length() > POSTA_KODU_YB_LENGTH))) {
					throw new KSPException(ErrorConstants.TH321_errorCode,
					        "Posta Kodu bilgisi; Ülke kodu TR ise 5 karakter, Ülke kodu TR değil ise Max.10 karakter girilmelidir.");
				}
			}

			String adressType = spin.getAsString("ADRES_IRTIBAT_ADRES_TURU");
			if (adressType.equals("")
			        || !((adressType.equals(KSPConstants.ADRES_TURU_EV)) || adressType.equals(KSPConstants.ADRES_TURU_IS) || adressType.equals(KSPConstants.ADRES_TURU_DIGER)
			                || adressType.equals(KSPConstants.ADRES_TURU_ADNKS)))
				throw new KSPException(ErrorConstants.X002_errorCode, "Adres Türü bilgisi yanlış");

			if (spin.existsKey("FROM_CSV") && adressType.equals(KSPConstants.ADRES_TURU_ADNKS) && (spin.existsAndNotBlank("ADRES_IRTIBAT_ADRES1") ||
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

			if (!adressType.equals(KSPConstants.ADRES_TURU_ADNKS) && adres1.equals(""))
				throw new KSPException(ErrorConstants.TH979_errorCode, "Adres Türü ADNK değilse, Adres1 alanı zorunludur.");


			if (adres1.equals("") && !adressType.equals(KSPConstants.ADRES_TURU_ADNKS))
				throw new KSPException(ErrorConstants.X002_errorCode, "Adres1 bilgisi yanlış");
			if (!adressType.equals(KSPConstants.ADRES_TURU_ADNKS) && (adres1.length() > ADRES_LENGTH
			        || adres2.length() > ADRES_LENGTH
			        || adres3.length() > ADRES_LENGTH))
				throw new KSPException(ErrorConstants.TM447_errorCode, "Adres1, Adres2, Adres3 sahalarının her biri en fazla 40 karakter olmalıdır.");

			String semt = spin.getAsString("ADRES_IRTIBAT_SEMT");
			if (semt.length() > SEMT_LENGTH && !adressType.equals(KSPConstants.ADRES_TURU_ADNKS))
				throw new KSPException(ErrorConstants.TM317_errorCode, "Semt bilgisi en fazla 20 karakter olmalıdır.");

			String mahKoy = spin.getAsString("ADRES_IRTIBAT_MAHALLE");
			if (mahKoy.length() > MAHALLE_LENGTH && !adressType.equals(KSPConstants.ADRES_TURU_ADNKS))
				throw new KSPException(ErrorConstants.X002_errorCode, "Mahalle/Köy bilgisi en fazla 50 karakter olmalıdır");

			String ilceKodu = spin.getAsString("ADRES_IRTIBAT_ILCE");
			String ilKodu = spin.getAsString("ADRES_IRTIBAT_IL");
			String ulkeKodu = spin.getAsString("ADRES_IRTIBAT_ULKE");

			if (ulkeKodu.equals("") && !adressType.equals(KSPConstants.ADRES_TURU_ADNKS))
				throw new KSPException(ErrorConstants.TM314_errorCode, "Adresteki 'Ülke' bilgisi zorunludur.");
			if (ulkeKodu.length() > ULKE_LENGTH && !adressType.equals(KSPConstants.ADRES_TURU_ADNKS))
				throw new KSPException(ErrorConstants.X002_errorCode, "Ülke kodu max. 2 karakter olmalıdır.");

			String yabanciIl = "";
			String yabanciBolge = "";

			String postaKodu = (spin.existsKey("ADRES_IRTIBAT_POSTA_KODU")) ? spin.getAsString("ADRES_IRTIBAT_POSTA_KODU") : "";
			if (ulkeKodu.equals(KSPConstants.TURKIYE)) {
				if (!adressType.equals(KSPConstants.ADRES_TURU_ADNKS)) {
					City sehir = AccountUtil.getCityByCode(ilKodu);
					if (ilKodu.equals(""))
						throw new KSPException(ErrorConstants.TM315_errorCode, "İrtibat adresindeki 'İl' bilgisi zorunludur.");
					if (sehir == null) {
						throw new KSPException(ErrorConstants.TM227_errorCode, "İrtibat adresindeki 'İl' bilgisi sistemde tanımlı olmalıdır.");
					}
					if (ilceKodu.equals(""))
						throw new KSPException(ErrorConstants.TM316_errorCode, "İrtibat adresindeki 'İlçe' bilgisi zorunludur.");
					County ilce = AccountUtil.getCountyByCode(sehir.getCityCode(), ilceKodu);
					if (ilce == null) {
						throw new KSPException(ErrorConstants.TM230_errorCode, "İrtibat adresindeki 'İlçe' bilgisi sistemde tanımlı olmalıdır.", new String[] { ilceKodu });
					}
					if (!ilce.getCity().equals(sehir)) {
						throw new KSPException(ErrorConstants.TM55_errorCode, "İl ve ilçe uyumlu olmalıdır.");
					}
					if (!postaKodu.equals("") && postaKodu.length() != POSTA_KODU_TR_LENGTH) {
						throw new KSPException(ErrorConstants.TM324_errorCode, "İrtibat adresindeki posta kodu alanının uzunluğu 5 olmalıdır.");
					}
				}
			}
			else {
				yabanciIl = spin.getAsString("ADRES_IRTIBAT_YABANCI_IL");
				yabanciBolge = spin.getAsString("ADRES_IRTIBAT_YABANCI_BOLGE");
				// KSP-8659 issue geregi yabanci bolge zorunlu alan olmaktan
				// cikarildi
				if (yabanciBolge != null && yabanciBolge.length() > YABANCI_BOLGE_LENGTH)
					throw new KSPException(ErrorConstants.X002_errorCode, "yabancı bölge alanının uzunluğu en fazla 50 olmalıdır");
				if (yabanciIl.equals(""))
					throw new KSPException(ErrorConstants.TM431_errorCode, "Ülke Kodu TR degilse yabancı il bilgisi zorunludur");
				if (yabanciIl.length() > YABANCI_IL_LENGTH)
					throw new KSPException(ErrorConstants.X002_errorCode, "yabancı il alanının uzunluğu en fazla 50 olmalıdır");
				if (!postaKodu.equals("") && postaKodu.length() > POSTA_KODU_YB_LENGTH) {
					throw new KSPException(ErrorConstants.TM325_errorCode, "İrtibat adresindeki posta kodu alanının uzunluğu max 10 olmalıdır.");
				}
				if (yabanciIl.length() < 3 || yabanciIl.length() > 50) {
					throw new KSPException(ErrorConstants.TH309_errorCode,
					        "Yabancı İl alanına en az 3 en fazla 50 karakter girilebilir ve küçük harf kullanılmamalıdır.");
				}
			}
			String cepTel = "";

			cepTel = spin.existsKey("ADRES_IRTIBAT_CEP_NO") ? spin.getAsString("ADRES_IRTIBAT_CEP_NO") : "";
			if (cepTel.length() > TEL_TOTAL_LENGTH)
				throw new KSPException(ErrorConstants.TM439_errorCode, "Cep telefon no alanının uzunluğu 15 karakteri geçmemelidir.");

			String email1 = (spin.existsKey("ADRES_IRTIBAT_EMAIL1")) ? spin.getAsString("ADRES_IRTIBAT_EMAIL1") : "";
			if (!email1.equals("") && email1.length() > EMAIL_LENGTH)
				throw new KSPException(ErrorConstants.X002_errorCode, "email alanının uzunluğu en fazla 50 olmalıdır");

			if (adres1.indexOf("\"") > -1 || adres2.indexOf("\"") > -1 || adres3.indexOf("\"") > -1 || semt.indexOf("\"") > -1
			        || mahKoy.indexOf("\"") > -1
			        || ilKodu.indexOf("\"") > -1 || yabanciBolge.indexOf("\"") > -1 || yabanciIl.indexOf("\"") > -1 || postaKodu.indexOf("\"") > -1
			        || cepTel.indexOf("\"") > -1 || email1.indexOf("\"") > -1)
				throw new KSPException(ErrorConstants.TM645_errorCode, "Adres bilgileri içinde tırnak işareti (\") bulunmamalıdır.");

			if (spin.existsKey("ADRES_IRTIBAT_ULKE") && spin.getAsString("ADRES_IRTIBAT_ULKE").equals("XX")) {
				throw new KSPException(ErrorConstants.TM705_errorCode, "Tanımsız ülke kodu iletilmemelidir.");
			}

			String undefinedCounties = CacheUtil.getGeneralParamByKeyCode(KSPConstants.GENERAL_PARAM_UNDEFINED_COUNTIES, "").getKeyValue();
			String undefinedCountyCodes[] = undefinedCounties.trim().split(",");

			if (spin.existsKey("ADRES_IRTIBAT_ILCE") && ArrayUtils.contains(undefinedCountyCodes, spin.getAsString("ADRES_IRTIBAT_ILCE"))) {
				throw new KSPException(ErrorConstants.TM706_errorCode, "Tanımsız ilce kodu iletilmemelidir.");
			}

			if (investor.getInvStat().equals(KSPConstants.PASIF)) {
				throw new KSPException(ErrorConstants.Y124_errorCode, "INVESTORS Listesindeki kaydın durumu “P:Pasif” olmamalıdır.");
			}

			if (spin.existsKey("HESAPNO") && !("".equals(spin.getAsString("HESAPNO")))) {
				if ((ServiceExecuter.execute(new SP().setServiceName(MksServiceEnum.VALIDATE_ACCOUNT_BY_REG_NO).put("REG_NO", investor.getRegistryNo())
				        .put("ACC_NO", spin.getAsString("HESAPNO")).put("MBR_ID", mbrId)).getAsString("RESULT")).equals("FALSE"))
					throw new KSPException(ErrorConstants.Y082_errorCode, "Sicil numarası üye koduna ait olmalıdır.");
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}
}
