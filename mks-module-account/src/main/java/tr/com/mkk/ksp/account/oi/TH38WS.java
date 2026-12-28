package tr.com.mkk.ksp.account.oi;

import java.util.Iterator;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.internal.AccountUtil;
import tr.com.mkk.ksp.account.internal.InvestorUtil;
import tr.com.mkk.ksp.account.mernis.MaliyeUtil;
import tr.com.mkk.ksp.account.mernis.TaxIdentityInfo;
import tr.com.mkk.ksp.account.orm.AccountIdentity;
import tr.com.mkk.ksp.account.orm.AccsInMbr;
import tr.com.mkk.ksp.account.orm.Investor;
import tr.com.mkk.ksp.account.orm.InvestorUpdate;
import tr.com.mkk.ksp.account.presentation.aurora.TH40AU;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.OnlineService;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.member.orm.SubSector;

import static  tr.com.mkk.ksp.common.intface.KSPParameterConstants.*;

@Component(name = MksComponent.Account)
public class TH38WS implements KSPConstants, ErrorConstants {

	/**
	 * <b>Servis adi: </b>OI_UPDATE_INVESTOR <br>
	 * <b>Amac: </b>Online Entegrasyon projesi ile sicil bilgilerini güncellemek için kullanılır. <br>
	 * <b>Input: </b> MESSAGE_OID,SENDER_REFERENCE,SENDER,SENDER_MEMBER, PURPOSE ORDER_INDEX,MEMBER_ID, <br>
	 * <b>Output:</b>
	 * </ul>
	 * 
	 * @param sp girdi parametrelerini tutan SP nesnesi
	 * @return spOut çikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 * @author okayan
	 */
	@OnlineService
	@MksService(serviceName = MksServiceEnum.OI_UPDATE_INVESTOR)
	public SP updateInvestorInfo(SP spIn) throws KSPException {

		SP sp = null;
		try {
			spIn.put("FROM_OI", true);
			
			setBirthDateParam(spIn);

			sp = new SP(spIn);

			String mbrID = spIn.get("MEMBER_ID").toString();
			String criRegisterNo = spIn.get("MKK_SICIL_NO").toString();
			String mbrAccNo = "";

			if (!InvestorUtil.isInvestorDefinedInMbr(criRegisterNo, mbrID)) {
				throw new KSPException(Y001_errorCode, "Yatırımcı sicil numarası üye koduna ait olmalıdır.");
			}

			InvestorUpdate investorUpdate = AccountUtil.getInvestorUpdate(mbrID, criRegisterNo, DEGISIKLIK_TAMAM, DEGISIKLIK_IPTAL);
			if (investorUpdate != null)
				throw new KSPException(Y175_errorCode,
						"MKK SİCİL BİLGİ DEĞİŞİKLİK Listesinde sicil numarası için durumu “OK” veya “IP” olmayan bir kayıt olmamalıdır.");

			Investor inv = AccountUtil.getInvestorByRegNo(criRegisterNo, null);
			if (null == inv || inv.getInvStat().equalsIgnoreCase(PASIF))
				throw new KSPException(Y309_errorCode, "Sicil 'Pasif' veya Hesap MKK'da işlem yapamaz olmamalıdır.");
			Iterator<?> it = inv.getAccountIdentities().iterator();
			while (it.hasNext()) {
				AccountIdentity ai = (AccountIdentity) it.next();
				if (mbrID.equals(ai.getMember().getMbrId())) {
					sp.put("ORTAKLIK_ORANI", ai.getPartnerPct());
					if (ai.getAccount().getAccsInMbrs() != null) {
						AccsInMbr aim = ai.getAccount().getAccsInMbrs();
						if (aim.getMemberByMbrIdOid().equals(ai.getMember()) && aim.getAccount().equals(ai.getAccount())) {
							mbrAccNo = aim.getMbrAccNo();
							break;
						}
					}
					break;
				}
			}
			String domReal = spIn.getAsString("UYRUK");
			String real = spIn.getAsString("KIMLIK_TIPI");// Kimlik tipi :
															// Gerçek,Tüzel,Fon,YatOrtk,Diğer

			if (!(domReal.equals(inv.getForeignFlg()) && real.equals(inv.getGercekTuzel())))
				throw new KSPException(ErrorConstants.TH967_errorCode,
						"Sicile ait Uyruk+Kimlik Tipi ile mesajda gönderilen Uyruk+Kimlik Tipi uyumlu olmalıdır.");

			String taxPayerType = null;
			boolean anyChange = false;
			if (spIn.existsKey("MUKELLEF_TURU")) {
				taxPayerType = spIn.getAsString("MUKELLEF_TURU");
				if (!taxPayerType.equals(inv.getTaxpayerType())) {
					anyChange = true;
				}
			}
			else
				taxPayerType = inv.getTaxpayerType();
			sp.put("MUKELLEF_TURU", taxPayerType);

			if (spIn.existsKey("CHECK_MERNIS")) {
				if (null == inv.getMernis()) {
					throw new KSPException(ErrorConstants.TH968_errorCode,
							"'Mernis Bilgileri Değişiklik' için TC /Yabancı Kimlik No bildirilmiş olmalıdır");
				}
				sp.put("CHECK_MERNIS", true);
				sp.put("TC_KIMLIK_NO", inv.getMernis());
				sp.put("CHECK_MERNIS", true);
				anyChange = true;
			}
			else {

				if (null != inv.getMernis() && domReal.equals(UYRUK_YABANCI) && real.equals(KIMLIK_GERCEK)) {
					throw new KSPException(ErrorConstants.TH974_errorCode,
							"Sicil için YKN bilgisi mevcut olduğundan 'Mernis Bilgilerinde Değişiklik Var' seçilmiş olmalıdır.");
				}

				if (!(spIn.existsAndNotBlank("UYRUK") && spIn.existsAndNotBlank("KIMLIK_TIPI")))
					throw new KSPException(ErrorConstants.TH967_errorCode,
							"Sicile ait Uyruk+Kimlik Tipi ile mesajda gönderilen Uyruk+Kimlik Tipi uyumlu olmalıdır.");

				if (spIn.existsAndNotBlank("VERGI_KIMLIK_NO") && !spIn.getAsString("VERGI_KIMLIK_NO").equals(inv.getTaxNo())) {
					anyChange = true;
					TaxIdentityInfo maliye = MaliyeUtil.maliyeQueryDP(spIn.getAsString("VERGI_KIMLIK_NO"));
					if (StringUtils.isNotBlank(maliye.getErrDesc())) {
						throw new KSPException(Y065_errorCode, "MALIYE tablosunda böyle bir kayıt yoktur.");
					}
					sp.put("VERGI_KIMLIK_NO", spIn.getAsString("VERGI_KIMLIK_NO"));
				}
				else
					sp.put("VERGI_KIMLIK_NO", inv.getTaxNo() != null ? inv.getTaxNo() : "");

				if (spIn.existsAndNotBlank("VERGI_DAIRESI") && !spIn.getAsString("VERGI_DAIRESI").equals(inv.getTaxDept())) {
					anyChange = true;
					sp.put("VERGI_DAIRESI", spIn.getAsString("VERGI_DAIRESI"));
				}
				else
					sp.put("VERGI_DAIRESI", inv.getTaxDept() != null ? inv.getTaxDept() : "");

				if (spIn.existsAndNotBlank("UNVANI") && !spIn.getAsString("UNVANI").equals(inv.getTitle())) {
					anyChange = true;
					if (AccountUtil.getInvestorByTitle(spIn.getAsString("UNVANI"), "") != null) {
						throw new KSPException(Y167_errorCode, "Unvan değiştirildiyse INVESTORS Listesinde aynı unvan olmamalıdır.");
					}
					sp.put("UNVANI", spIn.getAsString("UNVANI"));
				}
				else
					sp.put("UNVANI", inv.getTitle() != null ? inv.getTitle() : "");

				String sectorCode = spIn.getAsStringNotFound("SEKTOR_KODU");
				String subSectorCode = spIn.getAsStringNotFound("ALT_SEKTOR_KODU");
				if ((StringUtils.isNotBlank(sectorCode) && StringUtils.isBlank(subSectorCode)) || (StringUtils.isBlank(sectorCode) && StringUtils.isNotBlank(subSectorCode))) {
					throw new KSPException(TH416_errorCode, "Sektör kodu girildiğinde alt sektör kodu dolu olmalıdır.");
				}

				if (StringUtils.isNotBlank(sectorCode)) {
					if (inv.getSector() == null || !sectorCode.equals(inv.getSector().getSectorCode()))
						anyChange = true;
					if (null == AccountUtil.getSector(sectorCode))
						throw new KSPException(ErrorConstants.TM211_errorCode, " Sektör kodu SECTORS listesinde tanımlı olmalıdır.");
					sp.put("SEKTOR", sectorCode);

					if (StringUtils.isNotBlank(subSectorCode)) {
						SubSector subSector = AccountUtil.getSubSector(sectorCode, subSectorCode);
						if (null == subSector)
							throw new KSPException(ErrorConstants.TM215_errorCode, "Alt Sektör kodu SUB_SECTORS listesinde tanımlı olmalıdır");
						sp.put("ALT_SEKTOR", subSectorCode);
						if (inv.getSubSector() == null || !subSectorCode.equals(inv.getSubSector().getSubSectorCode() + ""))
							anyChange = true;
					}
				}
				else {
					sp.put("SEKTOR", inv.getSector() != null ? inv.getSector().getSectorCode() : "");
					sp.put("ALT_SEKTOR", inv.getSubSector() != null ? inv.getSubSector().getSubSectorCode() + "" : "");
				}

				if (spIn.existsAndNotBlank("SWIFT_KODU") && !spIn.getAsString("SWIFT_KODU").equals(inv.getLei())) {
					anyChange = true;
					sp.put("SWIFT_KODU", spIn.getAsString("SWIFT_KODU"));
				}
				else
					sp.put("SWIFT_KODU", inv.getLei() != null ? inv.getLei() : "");

				if (spIn.existsAndNotBlank("ADI") && !spIn.getAsString("ADI").equals(inv.getFirstName())) {
					anyChange = true;
					sp.put("ADI", spIn.getAsString("ADI"));
				}
				else
					sp.put("ADI", inv.getFirstName() != null ? inv.getFirstName() : "");

				if (spIn.existsAndNotBlank("SOYADI") && !spIn.getAsString("SOYADI").equals(inv.getLastName())) {
					anyChange = true;
					sp.put("SOYADI", spIn.getAsString("SOYADI"));
				}
				else
					sp.put("SOYADI", inv.getLastName() != null ? inv.getLastName() : "");

				if (spIn.existsAndNotBlank("KIMLIK_SERI_NO") && !spIn.getAsString("KIMLIK_SERI_NO").equals(inv.getIdSerialNo())) {
					anyChange = true;
					sp.put("KIMLIK_SERI_NO", spIn.getAsString("KIMLIK_SERI_NO"));
				}
				else
					sp.put("KIMLIK_SERI_NO", inv.getIdSerialNo() != null ? inv.getIdSerialNo() : "");

				if (spIn.existsAndNotBlank("BABA_ADI") && !spIn.getAsString("BABA_ADI").equals(inv.getFatherName())) {
					anyChange = true;
					sp.put("BABA_ADI", spIn.getAsString("BABA_ADI"));
				}
				else
					sp.put("BABA_ADI", inv.getFatherName() != null ? inv.getFatherName() : "");

				if (spIn.existsAndNotBlank("ANNE_ADI") && !spIn.getAsString("ANNE_ADI").equals(inv.getMotherName())) {
					anyChange = true;
					sp.put("ANNE_ADI", spIn.getAsString("ANNE_ADI"));
				}
				else
					sp.put("ANNE_ADI", inv.getMotherName() != null ? inv.getMotherName() : "");

				if (spIn.existsAndNotBlank("ULKE")) {
					String countryCode = spIn.getAsString("ULKE");
					if (UYRUK_YABANCI.equals(domReal) && countryCode.equals(TURKIYE)) {
						throw new KSPException(TM817_errorCode, "Uyruk Yabancı seçildi ise Ülke bilgisi Türkiye seçilemez.");
					}
					// Country code control
					AccountUtil.getCountry(countryCode);
					if (inv.getCountry() == null || !countryCode.equals(inv.getCountry().getCountryCode() + ""))
						anyChange = true;
					sp.put("ULKE", countryCode);
				}
				else {
					if (domReal.equals(UYRUK_YABANCI) && (real.equals(KIMLIK_TUZEL) || real.equals(KIMLIK_FON) || real.equals(KIMLIK_DIGER))) {
						throw new KSPException(TM597_errorCode, "Uyrugu yabanci, kimlik tipi tuzel,fon ve diger ise ulke kodu bos gecilemez.");
					}
					sp.put("ULKE", inv.getCountry() != null ? inv.getCountry().getCountryCode() + "" : "");
				}

				if (spIn.existsAndNotBlank("DOGUM_YERI") && !spIn.getAsString("DOGUM_YERI").equals(inv.getBirthPlace())) {
					anyChange = true;
					sp.put("DOGUM_YERI", spIn.getAsString("DOGUM_YERI"));
				}
				else
					sp.put("DOGUM_YERI", inv.getBirthPlace() != null ? inv.getBirthPlace() : "");

				if (spIn.existsAndNotBlank("DOGUM_TARIHI") && !spIn.getAsString("DOGUM_TARIHI").equals(inv.getBirthDate())) {
					anyChange = true;
					sp.put("DOGUM_TARIHI", spIn.getAsString("DOGUM_TARIHI"));
				}
				else
					sp.put("DOGUM_TARIHI", inv.getBirthDate() != null ? inv.getBirthDate() : "");

				if (spIn.existsAndNotBlank("CINSIYETI") && !spIn.getAsString("CINSIYETI").equals(inv.getGender())) {
					anyChange = true;
					sp.put("CINSIYETI", spIn.getAsString("CINSIYETI"));
				}
				else
					sp.put("CINSIYETI", inv.getGender() != null ? inv.getGender() : "");

				if (spIn.existsAndNotBlank("YABANCI_KIMLIK_NO")) {
					if (inv.getMernis() == null || !spIn.getAsString("YABANCI_KIMLIK_NO").equals(inv.getMernis().toString()))
						anyChange = true;
					sp.put("YABANCI_KIMLIK_NO", spIn.getAsString("YABANCI_KIMLIK_NO"));
				}
				else
					sp.put("YABANCI_KIMLIK_NO", inv.getMernis() != null ? inv.getMernis().toString() : "");

			}

			if (!anyChange)
				throw new KSPException(Y305_errorCode, "Hiçbir değişiklik yapılmadı");

			if (!spIn.existsKey("CHECK_MERNIS") && domReal.equals(UYRUK_YABANCI) && real.equals(KIMLIK_GERCEK)) {
				Investor tmpInvestor = AccountUtil.getInvestorForeignReal(
						spIn.getAsString("ADI"),
						spIn.getAsString("SOYADI"),
						spIn.getAsString("BABA_ADI"),
						spIn.getAsString("ANNE_ADI"),
						spIn.getAsString("ULKE"),
						spIn.getAsString("DOGUM_YERI"),
						spIn.getAsString("DOGUM_TARIHI"),
						spIn.getAsString("CINSIYETI"),
						"");
				if (tmpInvestor != null && tmpInvestor.getRegistryNo() != (Integer.parseInt(spIn.getAsString("MKK_SICIL_NO")))) {
					throw new KSPException(Y178_errorCode,
							"Yabancı gerçek kişiye ait bir sicilde değişiklik yapıldıysa sistemde aynı verilere sahip bir yabancı gerçek kişi olmamalıdır.");
				}
			}

			// SERVICE CALL
			sp.setServiceName(MksServiceEnum.ACCOUNT_UPDATE_REG_INVESTOR);
			ServiceExecuter.execute(sp);

			/**
			 * Vergi no sahasında değişiklik yapılmadıysa ve kimlik yerli gerçek değil ise ve kullanıcının sicil bilgileri değişiklik onay işlemine yetkisi var ise kayıt onaylanmaya çalışılır.
			 */

			try {
				CSBag csBag = new CSBag();
				csBag.put("USER_TYPE", ARACI_KURULUS_KULLANICISI);
				csBag.put("SENDER", sp.getAsString("SENDER"));
				csBag.put("SENDER_MEMBER", sp.getAsString("SENDER_MEMBER"));
				csBag.put("ACC_NO", mbrAccNo);
				csBag.put("MBR_ID", mbrID);
				csBag.put("FROM_TH38", "true");
				csBag.put("FROM_OI", "true");
				csBag.put("TABLE", 0, "MKK_SICIL_NO", criRegisterNo);
				csBag.put("TABLE", 0, "UYRUK", sp.getAsString("UYRUK"));
				csBag.put("TABLE", 0, "KIMLIK_TIPI", sp.getAsString("KIMLIK_TIPI"));
				TH40AU.updateInvestorConfirm(csBag);
			}
			catch (CSException e) {
				int index = e.getMessage().indexOf(":");
				if (index > 0) {
					String errorCode = e.getMessage().substring(0, index);
					String errorDesc = e.getMessage().substring(index + 1);
					throw (new KSPException(errorCode, errorDesc));
				}
				throw (new KSPException(e.getMessage()));
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}

		return new SP();
	}
    
	@SuppressWarnings("unchecked")
	private void setBirthDateParam(SP spIn) throws KSPException {
		try {
			
			String birthDate = "";
			String foreignBirthDate = spIn.getAsStringNotFound(PARAM_KEY_FOREIGN_BIRTH_DATE);
			String domesticBirthDate = spIn.getAsStringNotFound(PARAM_KEY_DOMESTIC_BIRTH_DATE);
			String uyruk= spIn.getAsStringNotFound(PARAM_KEY_UYRUK);
			String kimlikTipi= spIn.getAsStringNotFound(PARAM_KEY_KIMLIK_TIPI);

			if (StringUtils.isNotBlank(domesticBirthDate) && uyruk.equals("D") && kimlikTipi.equals("R"))
				birthDate = domesticBirthDate;

			if (StringUtils.isNotBlank(foreignBirthDate)&& uyruk.equals("R") && kimlikTipi.equals("R"))
				birthDate = foreignBirthDate;

			if (StringUtils.isBlank(domesticBirthDate) && StringUtils.isBlank(foreignBirthDate)) {
				Session session = HibernateUtil.getSession();
				Query<Investor> query = session
								.createQuery("select inv from Investor as inv where inv.registryNo = :registryNo");

				query.setParameter("registryNo", Integer.parseInt(spIn.getAsString(PARAM_KEY_MKK_SICIL_NO)));

				List<Investor> list = query.list();
				if (!list.isEmpty()) {
					birthDate = list.get(0).getBirthDate();
				} else {
					throw new KSPException(ErrorConstants.DB059_errorCode,
									"Doğum tarihi bilgisi gönderimi zorunludur.");
				}
			}
			spIn.put(PARAM_KEY_NEW_BIRTH_DATE, birthDate);
		} catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}
}