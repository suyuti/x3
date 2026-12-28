/*
 * Created on Jan 2, 2004
 *
 */
package tr.com.mkk.ksp.securities;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FROM_KAP;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEC_ENTRY_OID;

import java.math.BigDecimal;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.HibernateException;
import org.hibernate.LockMode;
import org.hibernate.LockOptions;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.intface.KSPParameterConstants;
import tr.com.mkk.ksp.common.orm.Currency;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.CurrencyModel;
import tr.com.mkk.ksp.securities.internal.SecuritiesConstants;
import tr.com.mkk.ksp.securities.internal.SecuritiesUtil;
import tr.com.mkk.ksp.securities.internal.UsufructConstants;
import tr.com.mkk.ksp.securities.orm.Isin;
import tr.com.mkk.ksp.securities.orm.IsinsMic;
import tr.com.mkk.ksp.securities.orm.LmtIssueSubLimit;
import tr.com.mkk.ksp.securities.orm.Mic;
import tr.com.mkk.ksp.securities.orm.SecurityEntry;
import tr.com.mkk.ksp.securities.orm.Xmarket;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * Menkul Kıymet kod tanımlaması
 */
@Component(name = MksComponent.Securities)
public class TM10 {
	private static final char OPSIYONLAR = 'O';
	private static final char VADELI_ISLEMLER = 'F';

	/**
	 * <b>Servis adi: </b>SECURITIES_UPDATE_ISIN <br>
	 * <b>Amac: </b>Kıymet güncelleme işmei için yazılmış bir servistir. <br>
	 * <b>Spect: </b>Menkul Kıymet Tanımlamaları->TM10 Menkul Kıymet Kod Tanımlaması <br>
	 * <b>Input: </b>ISIN, CFI, IHRACCI_UYE_KODU, SENDER_TYPE, TYPE, PURPOSE, ALOMKK, IVR_KODU, VADESI, TTSG_DATE, KIYMET_ACIKLAMASI, KIYMET_TIPI, SERMAYE, KIYMET_YONETICISI, SERMAYE_TIPI, TTSG_NO,
	 * BAGLI_GRUP, SERMAYE_TAVANI, REG_VALUE <br>
	 * <b>Output:</b>-
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SECURITIES_UPDATE_ISIN)
	public SP updateIsin(SP spin) throws Exception {

		Session session = null;
		boolean isFromKap = spin.existsAndNotBlank(PARAM_KEY_FROM_KAP);

		try {/// burayı ac
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select entry from SecurityEntry entry where entry.isin =:isin ");
			query.setParameter("isin", spin.getAsString("ISIN"));
			List it = query.list();
			// SECURITY_ENTRIES tablosundaki ilgili kayda ISIN_MIC bilgileri de
			// atılır

			for (int j = 0; j < it.size(); j++) {
				SecurityEntry entry = (SecurityEntry) it.get(j);
				if (entry.getOpStat().equals(SecuritiesConstants.STAT_GUNCELLEME) || entry.getOpStat().equals(SecuritiesConstants.STAT_SILME_GIRIS))
					throw new KSPException(ErrorConstants.TM23_errorCode,
					        "Güncellenecek olan kaydın KIYMET_ENTRIES tablosunda GN veya SG durumunda bekleyen kaydı bulunmamalıdır");
			}

			// Güncellenmek istenen ISIN bilgileri okunuyor....
			Isin isin = SecuritiesUtil._getIsin(spin.getAsString("ISIN"), "");

			// Update edilecek kayıt, birbirini ezme durumunu engellemek için
			// kilitlenir.
			try {
				session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(isin);
				session.refresh(isin);
			}
			catch (HibernateException e) {
				throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu başka bir kullanıcı tarafından değiştirildi.");
			}

			/**
			 * İlgili ISIN için IsınMic tablosunda kayıt olmamalıdır.
			 */
			Query q = session.createQuery("select isinmic from IsinsMic as isinmic where isinmic.isin.isin =:isin ");
			q.setParameter("isin", isin.getIsin());
			List iter = q.list();

			// HER ISIN_MIC için aşağıdaki kontroller yapılmalıdır...

			for (int j = 0; j < iter.size(); j++) {
				IsinsMic isinMic = (IsinsMic) iter.get(0);

				if (spin.get("DETAYSINIFLANDIRMA").toString().charAt(0) == VADELI_ISLEMLER
				        || spin.get("DETAYSINIFLANDIRMA").toString().charAt(0) == OPSIYONLAR) {
					if (!isin.getDetClassCode().equals(spin.getAsString("KIYMET_TIPI"))) {
						if ((spin.get("TakasKodu") != null && isinMic.getChSecCode() == null) ||

						        (spin.get("TakasKodu") == null && isinMic.getChSecCode() != null) ||

						        (spin.get("TakasKodu") != null && isinMic.getChSecCode() != null
						                && !spin.get("TakasKodu").toString().equals(isinMic.getChSecCode()))) {

							// takas kodu güncelleniyor demek

							/*
							 * # ACCOUNT_GET_ACCNO_AND_MBRID # input : ACC_CLASS ,CH_MBR_CODE # output : ACCOUNT_NO, MEMBER_ID # heasp s?n?f? ve takas üye kodu verilen hesab? ve üyesini döner #
							 */
							SP accountClassSP = new SP();
							SP accountClassSPout = null;
							accountClassSP.put("CH_MBR_CODE", isinMic.getChSecCode());
							accountClassSP.put("ACC_CLASS", "3");
							accountClassSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MBRACC_BY_CLASS_AND_CODE);

							accountClassSPout = ServiceExecuter.execute(accountClassSP);
							accountClassSP.putAll(accountClassSPout);

							if (accountClassSP.existsKey("ACCOUNT_NO")) {
								throw new KSPException(ErrorConstants.H072_errorCode,
								        "Yatırım Fonu yada Yatırım ortaklığı ise; Takas Üye koduna sahip açık hesap (3,8,10,11 hesap sınıflı) olmamalıdır.");
							}

							accountClassSP = new SP();
							accountClassSPout = null;
							accountClassSP.put("CH_MBR_CODE", isinMic.getChSecCode());
							accountClassSP.put("ACC_CLASS", "8");
							accountClassSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MBRACC_BY_CLASS_AND_CODE);

							accountClassSPout = ServiceExecuter.execute(accountClassSP);
							accountClassSP.putAll(accountClassSPout);

							if (accountClassSP.existsKey("ACCOUNT_NO")) {
								throw new KSPException(ErrorConstants.H072_errorCode,
								        "Yatırım Fonu yada Yatırım ortaklığı ise; Takas Üye koduna sahip açık hesap (3,8,10,11 hesap sınıflı) olmamalıdır.");
							}

							accountClassSP = new SP();
							accountClassSPout = null;
							accountClassSP.put("CH_MBR_CODE", isinMic.getChSecCode());
							accountClassSP.put("ACC_CLASS", "10");
							accountClassSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MBRACC_BY_CLASS_AND_CODE);

							accountClassSPout = ServiceExecuter.execute(accountClassSP);
							accountClassSP.putAll(accountClassSPout);

							if (accountClassSP.existsKey("ACCOUNT_NO")) {
								throw new KSPException(ErrorConstants.H072_errorCode,
								        "Yatırım Fonu yada Yatırım ortaklığı ise; Takas Üye koduna sahip açık hesap (3,8,10,11 hesap sınıflı) olmamalıdır.");
							}

							accountClassSP = new SP();
							accountClassSPout = null;
							accountClassSP.put("CH_MBR_CODE", isinMic.getChSecCode());
							accountClassSP.put("ACC_CLASS", "11");
							accountClassSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MBRACC_BY_CLASS_AND_CODE);

							accountClassSPout = ServiceExecuter.execute(accountClassSP);
							accountClassSP.putAll(accountClassSPout);

							if (accountClassSP.existsKey("ACCOUNT_NO")) {
								throw new KSPException(ErrorConstants.H072_errorCode,
								        "Yatırım Fonu yada Yatırım ortaklığı ise; Takas Üye koduna sahip açık hesap (3,8,10,11 hesap sınıflı) olmamalıdır.");
							}
						}
					}
				}
			}

			/**
			 * eğer CFI bilgisi değiştirilmek isteniyorsa kontrol gerekli
			 */
			String cfiString = spin.getAsString("CFI");

			SP memberValidSP = new SP();
			SP memberValidSPout = null;
			String secClassCode = SecuritiesUtil.getSecClass(new SP().put("SEC_TYPE_CODE", spin.getAsString("KIYMET_TIPI")))
			        .getAsString("SEC_CLASS_CODE");
			if (!secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_DIBS)) {

				/**
				 * ACCOUNT_VALIDATE_MEMBER input : (MBR_OID veya MEMBER_ID) ve (USER_TYPE,MSG_TYPE,MSG_FUNCTION,SEND_OR_RECEIVE,MIC_CODE) output : MBR_OID Üye kontrol işlemleri
				 */

				memberValidSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);

				memberValidSP.put("USER_TYPE", spin.getAsString(SecuritiesConstants.MESSAGE_SENDER_USER_TYPE));
				memberValidSP.put("MSG_TYPE", spin.getAsString(SecuritiesConstants.MESSAGE_TYPE_CODE));
				memberValidSP.put("MSG_FUNCTION", KSPConstants.PORTFOY_SAKLAYICI_POPUP);
				memberValidSP.put("SEND_OR_RECEIVE", KSPConstants.SENDER);
				memberValidSP.put("MEMBER_ID",
				        spin.existsAndNotEmpty("KIYMET_YONETICISI") ? spin.getAsString("KIYMET_YONETICISI") : spin.getAsString("IHRACCI_UYE_KODU"));
				memberValidSPout = ServiceExecuter.execute(memberValidSP);
				memberValidSP.put("MSG_FUNCTION", spin.getAsString(SecuritiesConstants.MESSAGE_PURPOSE));
				memberValidSP.put("MEMBER_ID", spin.getAsString("IHRACCI_UYE_KODU"));
				memberValidSPout = ServiceExecuter.execute(memberValidSP);

				memberValidSP.putAll(memberValidSPout);
			}
			else
				memberValidSP.put("MBR_OID", SecuritiesUtil.getMember("", spin.getAsString("IHRACCI_UYE_KODU")).getAsString("MBR_OID"));

			SecurityEntry entry = new SecurityEntry();
			
			if(!isFromKap) {
				if (isin.getAlomkk() != null) {
					if (!isin.getAlomkk().toString().equals(spin.get("ALOMKK").toString())) {
						if (SecuritiesUtil.isDefined(new BigDecimal(spin.get("ALOMKK").toString()), "")) {
							throw new KSPException(ErrorConstants.H006_errorCode, "ALO MKK no tanımlı olmamalıdır.");
						}
					}
				}
				else {
					if (SecuritiesUtil.isDefined(new BigDecimal(spin.get("ALOMKK").toString()), "")) {
						throw new KSPException(ErrorConstants.H006_errorCode, "ALO MKK no tanımlı olmamalıdır.");
					}
				}
				
				entry.setAlomkk(spin.get("ALOMKK").toBigDecimal());
			} 
			else
				entry.setAlomkk(isin.getAlomkk());

			if (isin.getIvrCode() != null && !isin.getIvrCode().equals(spin.get("IVR_KODU").toString())) {
				if (SecuritiesUtil.isDefined(null, spin.get("IVR_KODU").toString())) {
					throw new KSPException(ErrorConstants.H084_errorCode, "IVR Tanımı tanımlı olmamalıdır.");
				}
			}

			if (spin.getAsString("VADESI").length() == 8)
				entry.setVadesi(spin.getAsString("VADESI"));

			if (spin.getAsString("TTSG_DATE").length() == 8) {
				entry.setTtsgDate(spin.getAsString("TTSG_DATE"));
			}
			if (spin.existsKey("VADE_BASLANGIC_TARIHI"))
				entry.setMaturityStartDate(spin.getAsString("VADE_BASLANGIC_TARIHI"));
			entry.setIhracDovizKuru(spin.existsAndNotEmpty("IHR_DOVIZ_KURU") ? new BigDecimal(spin.getAsString("IHR_DOVIZ_KURU")) : null);
			entry.setCfi(cfiString);
			entry.setMbrIdOid(memberValidSP.getAsString("MBR_OID"));
			entry.setIsinDesc(spin.getAsString("KIYMET_ACIKLAMASI"));

			if (spin.getAsString("KIYMET_TIPI").charAt(0) != VADELI_ISLEMLER) {
				entry.setCapital(spin.get("SERMAYE").toBigDecimal());
			}
			else {// fon için hesaplama yapılacak
				entry.setCapital(spin.get("SERMAYE").toBigDecimal().multiply(spin.get("REG_VALUE").toBigDecimal()));
			}

			entry.setIvrCode(spin.get("IVR_KODU").toString());
			entry.setKiymetYoneticisi(spin.getAsString("KIYMET_YONETICISI"));
			entry.setSermayeTuru(spin.getAsString("SERMAYE_TIPI"));
			entry.setTtsgNo(spin.getAsString("TTSG_NO"));
			entry.setBagliGrupDesc(spin.getAsString("BAGLI_GRUP")); // xsd si
			                                                        // düzeltilincen
			                                                        // dom dan
			                                                        // alınacak
			entry.setDetClassCode(spin.getAsString("KIYMET_TIPI"));
			entry.setIsin(spin.getAsString("ISIN"));
			entry.setRegFeeType(spin.existsAndNotBlank("KURUL_KAYIT_UCRETI") ? spin.getAsString("KURUL_KAYIT_UCRETI") : null);
			if (spin.get("SERMAYE_TAVANI") == null || spin.getAsString("SERMAYE_TAVANI").equals("")) {
				entry.setRegCapitalCeiling(new BigDecimal(0));
			}
			else {
				entry.setRegCapitalCeiling(spin.get("SERMAYE_TAVANI").toBigDecimal());
			}

			if (spin.get("REG_VALUE") == null || spin.getAsString("REG_VALUE").equals("")) {
				entry.setRegValue(new BigDecimal("0.001"));
			}
			else {
				entry.setRegValue(spin.get("REG_VALUE").toBigDecimal());
			}

			entry.setSeriesGroup(spin.getAsString("TERTIP_GRUBU"));
			entry.setOpStat(SecuritiesConstants.STAT_GUNCELLEME);
			entry.setSatisSekli(null != spin.get("SATIS_SEKLI") ? spin.get("SATIS_SEKLI").toString() : "");
			entry.setSalePlace(spin.getAsString("SALE_PLACE"));
			if (StringUtils.isNotBlank(spin.getAsString("YYF_CODE")))
				entry.setYyfCode(SecuritiesUtil.getObjid(spin.getAsString("YYF_CODE")).getObjid());
			else
				entry.setYyfCode(null);
			entry.setKaydiIhrac(spin.getAsString("KAYDI_IHRAC"));
			entry.setOdemeTuru(spin.getAsString("ODEME_TURU"));
			if (StringUtils.isNotBlank(spin.get("KUPON_SAYISI").toString()))
				entry.setKuponSayisi(spin.get("KUPON_SAYISI").toBigDecimal());
			else
				entry.setKuponSayisi(null);
			if (StringUtils.isNotBlank(spin.get("TAKSIT_SAYISI").toString()))
				entry.setTaksitSayisi(spin.get("TAKSIT_SAYISI").toBigDecimal());

			entry.setExportDate(spin.existsAndNotBlank("IHRAC_TARIHI") ? new MKKDateTime(spin.getAsString("IHRAC_TARIHI")).getTime() : null);

			if (StringUtils.isNotBlank(spin.get("MARKET_TYPE").toString()))
				entry.setMarketType(spin.getAsString("MARKET_TYPE"));

			if (spin.existsAndNotBlank("LEI")) {
				checkLei(spin.getAsString("LEI"), spin.getAsString("ISIN"), spin.getAsString("SENDER_MEMBER"), spin.getAsString("MESSAGE_OID"));
				entry.setLei(spin.getAsString("LEI"));
			}

			entry.setKitleFonlama(spin.getAsString("ISIN_NEDEN"));
			
			
			if (StringUtils.equals(KSPConstants.SECURITY_CLASS_CODE_VARANT, secClassCode)) {
				String spanRef = spin.getAsString(SecuritiesConstants.SPAN_REF);
				if(StringUtils.isBlank(spanRef))
					throw new KSPException(ErrorConstants.VR24_errorCode,"Varantlar için Tertip Onay Tarihi /Referansı zorunludur");
				
				LmtIssueSubLimit lmtIssueSubLimit = SecuritiesUtil.getLmtIssueSubLimitBySpanReference(spanRef);

				if(lmtIssueSubLimit == null )
					throw new KSPException(ErrorConstants.TM899_errorCode, "Girilen Tertip İhraç Limiti tanımlı olmalıdır.");
				
				HibernateUtil.evict(lmtIssueSubLimit);

				if(isin.getSpanRef() !=null && !StringUtils.equals(spanRef, isin.getSpanRef())) {	
					if(SecuritiesUtil.lmtOperationExist(isin))
						throw new KSPException(ErrorConstants.TM996_errorCode," İlgili ISIN ihraç edilmiş ise Tertip İhraç Limiti alanı güncellenemez.");
				}
				entry.setSpanRef(spin.getAsString(SecuritiesConstants.SPAN_REF));
			}
			
			entry.setIsFromKap(spin.existsAndNotBlank(PARAM_KEY_FROM_KAP) ? KSPConstants.EVET : KSPConstants.HAYIR);
			
			entry.setProjectId(spin.existsAndNotBlank("PROJECT_ID") ? spin.getAsString("PROJECT_ID") : "");
			entry.setProjectStartDate(spin.existsAndNotBlank("PROJECT_START_DATE") ? spin.getAsString("PROJECT_START_DATE") : "");
			
			updateIsinMic(spin, entry);
			
			spin.put(KSPParameterConstants.PARAM_KEY_SEC_ENTRY_OID, entry.getObjid());

			if (!spin.existsKey("DONT_INFO_LOG")) {
				SP temp = new SP();
				temp.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_AUTHORIZED_USERLIST);
				temp.put("MBR_ID", spin.getAsString("SENDER_MEMBER"));
				temp.put("MSG_FUNCTION", SecuritiesConstants.PURPOSE_APPROVE);
				ServiceExecuter.execute(temp);
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return new SP();
	}

	public static SP updateIsinMic(SP spin, SecurityEntry entry) throws KSPException {

		Session session = null;

		try {

			session = HibernateUtil.getSession();

			Isin isin = SecuritiesUtil._getIsin(spin.getAsString("ISIN"), "");
			IsinsMic isinmic = SecuritiesUtil._getDefinedOBj(spin.getAsString("ISIN"), "");

			// Update edilecek kayıt, birbirini ezme durumunu engellemek için
			// kilitlenir.
			try {
				session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(isinmic);
				session.refresh(isinmic);
			}
			catch (HibernateException e) {
				throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu başka bir kullanıcı tarafından değiştirildi.");
			}
			/**
			 * İlgili ISIN + MIC kodu için, sistemde herhangi bir bekleyen talimat, hareket kaydı olmamalıdır. Hata kodu=”TM08”
			 */
			if (!(spin.get("MIC").toString().equals(isinmic.getMic().getMic()))) {

				// İlgili ISIN MIC için bakiye kaydı bulunmamalıdır.

				SP balanceControl = new SP();
				balanceControl.put("ISIN_MIC_OID", isinmic.getObjid());
				balanceControl.setServiceName(MksServiceEnum.INSTRUCTION_GET_BALANCE);

				balanceControl = ServiceExecuter.execute(balanceControl);
				if (balanceControl.existsKey("EXIST")) {
					if (balanceControl.getAsString("EXIST").equals("Y") && !(StringUtils.equals(isinmic.getIsin().getDetClassCode(), KSPConstants.DET_CLASS_CODE_GIRISIM_SERMAYESI_YATIRIM_FONU)
					        || StringUtils.equals(isinmic.getIsin().getDetClassCode(), KSPConstants.DET_CLASS_CODE_GAYRIMENKUL_YATIRIM_FONU))) {
						throw new KSPException(ErrorConstants.TM08_errorCode, "isin, mic adına bakiye mevcut olmamalıdır.");
					}
				}
			}
			Xmarket xmarket = SecuritiesUtil.getDefinedXMarket(spin.getAsString("PIYASA"));

			if (spin.getAsString("DETAYSINIFLANDIRMA").charAt(0) == VADELI_ISLEMLER
			        || spin.getAsString("DETAYSINIFLANDIRMA").charAt(0) == OPSIYONLAR) {
				if (!isin.getDetClassCode().equals(spin.getAsString("DETAYSINIFLANDIRMA"))) {
					if ((spin.get("TakasKodu") != null && isinmic.getChSecCode() == null) ||

					        (spin.get("TakasKodu") == null && isinmic.getChSecCode() != null) ||

					        (spin.get("TakasKodu") != null && isinmic.getChSecCode() != null
					                && !spin.get("TakasKodu").toString().equals(isinmic.getChSecCode()))) {
						// takas kodu güncelleniyor demek
						/*
						 * # ACCOUNT_GET_ACCNO_AND_MBRID # input : ACC_CLASS ,CH_MBR_CODE # output : ACCOUNT_NO, MEMBER_ID # heasp s?n?f? ve takas üye kodu verilen hesab? ve üyesini döner #
						 */
						if (null != isinmic.getChSecCode()) {
							SP accountClassSP = new SP();
							SP accountClassSPout = null;
							accountClassSP.put("CH_MBR_CODE", isinmic.getChSecCode());
							accountClassSP.put("ACC_CLASS", "3");
							accountClassSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MBRACC_BY_CLASS_AND_CODE);

							accountClassSPout = ServiceExecuter.execute(accountClassSP);
							accountClassSP.putAll(accountClassSPout);

							if (accountClassSP.existsKey("ACCOUNT_NO")) {
								throw new KSPException(ErrorConstants.H072_errorCode,
								        "Yatırım Fonu yada Yatırım ortaklığı ise; Takas Üye koduna sahip açık hesap (3,8,10,11 hesap sınıflı) olmamalıdır.");
							}

							accountClassSP = new SP();
							accountClassSPout = null;
							accountClassSP.put("CH_MBR_CODE", isinmic.getChSecCode());
							accountClassSP.put("ACC_CLASS", "8");
							accountClassSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MBRACC_BY_CLASS_AND_CODE);

							accountClassSPout = ServiceExecuter.execute(accountClassSP);
							accountClassSP.putAll(accountClassSPout);

							if (accountClassSP.existsKey("ACCOUNT_NO")) {
								throw new KSPException(ErrorConstants.H072_errorCode,
								        "Yatırım Fonu yada Yatırım ortaklığı ise; Takas Üye koduna sahip açık hesap (3,8,10,11 hesap sınıflı) olmamalıdır.");
							}

							accountClassSP = new SP();
							accountClassSPout = null;
							accountClassSP.put("CH_MBR_CODE", isinmic.getChSecCode());
							accountClassSP.put("ACC_CLASS", "10");
							accountClassSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MBRACC_BY_CLASS_AND_CODE);

							accountClassSPout = ServiceExecuter.execute(accountClassSP);
							accountClassSP.putAll(accountClassSPout);

							if (accountClassSP.existsKey("ACCOUNT_NO")) {
								throw new KSPException(ErrorConstants.H072_errorCode,
								        "Yatırım Fonu yada Yatırım ortaklığı ise; Takas Üye koduna sahip açık hesap (3,8,10,11 hesap sınıflı) olmamalıdır.");
							}

							accountClassSP = new SP();
							accountClassSPout = null;
							accountClassSP.put("CH_MBR_CODE", isinmic.getChSecCode());
							accountClassSP.put("ACC_CLASS", "11");
							accountClassSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MBRACC_BY_CLASS_AND_CODE);

							accountClassSPout = ServiceExecuter.execute(accountClassSP);
							accountClassSP.putAll(accountClassSPout);

							if (accountClassSP.existsKey("ACCOUNT_NO")) {
								throw new KSPException(ErrorConstants.H072_errorCode,
								        "Yatırım Fonu yada Yatırım ortaklığı ise; Takas Üye koduna sahip açık hesap (3,8,10,11 hesap sınıflı) olmamalıdır.");
							}
						}
					}
				}
			}
			entry.setExchCode(spin.getAsString("Borsa"));

			Currency curr = new CurrencyModel().findByCurrencyCode(spin.getAsString("DOVIZKODU"));
			if (curr == null)
				throw (new KSPException(ErrorConstants.TM223_errorCode, "Currency tanımlı değil"));

			entry.setCurrCode(curr.getObjid());
			entry.setGroupCode(spin.getAsString("TakasGrupKodu"));
			entry.setJointDeclarationCode(spin.getAsString("JOINTDECLARATIONCODE"));
			entry.setSecBanStat(spin.getAsString("YasaklilikDurumu"));
			entry.setChSecCode(spin.getAsString("TakasKodu"));
			entry.setSecStat(spin.getAsString("KIYMETDURUMU"));
			entry.setMinOpNumber(spin.get("EnAzIslemAdedi").toBigDecimal());
			entry.setCommissionState(spin.getAsString("COMMISSION_STATE"));
			if (spin.existsAndNotEmpty("VALIDITY"))
				entry.setValidity(MKKDateTimeUtil.parseMKKDateFormattedString(spin.getAsString("VALIDITY")));
			else
				entry.setValidity(null);
			if (spin.existsAndNotEmpty("INVALIDITY"))
				entry.setInvalidity(MKKDateTimeUtil.parseMKKDateFormattedString(spin.getAsString("INVALIDITY")));
			else
				entry.setInvalidity(null);
			entry.setXmarket(xmarket);
			entry.setEntryMsgIdOid(spin.getAsString("MESSAGE_OID"));
			Mic mic = SecuritiesUtil._getDefinedMic(spin.getAsString("MIC"));
			entry.setMic(mic);

			session.save(entry);
			session.flush();

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	/**
	 * <b>Servis adi: </b>SECURITIES_DELETE_ISIN <br>
	 * <b>Amac: </b>Kıymet silme işlemi için yazılmış bir servistir. <br>
	 * <b>Spect: </b>Menkul Kıymet Tanımlamaları->TM10 Menkul Kıymet Kod Tanımlaması <br>
	 * <b>Input: </b>ISIN, DETAYSINIFLANDIRMA <br>
	 * <b>Output:</b>-
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SECURITIES_DELETE_ISIN)
	public SP deleteIsin(SP spin) throws KSPException {

		Session session = null;

		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select entry from SecurityEntry entry where entry.isin =:isin ");
			query.setParameter("isin", spin.getAsString("ISIN"));
			List it = query.list();

			for (int j = 0; j < it.size(); j++) {
				SecurityEntry entry = (SecurityEntry) it.get(j);
				if (entry.getOpStat().equals(SecuritiesConstants.STAT_GUNCELLEME) || entry.getOpStat().equals(SecuritiesConstants.STAT_SILME_GIRIS))
					throw new KSPException(ErrorConstants.TM23_errorCode,
					        "Güncellenecek olan kaydın KIYMET_ENTRIES tablosunda GN veya SG durumunda bekleyen kaydı bulunmamalıdır");
			}

			Isin isin = SecuritiesUtil._getIsin(spin.getAsString("ISIN"), "");

			// Update edilecek kayıt, birbirini ezme durumunu engellemek için
			// kilitlenir.
			try {
				session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(isin);
				session.refresh(isin);
			}
			catch (HibernateException e) {
				throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu başka bir kullanıcı tarafından değiştirildi.");
			}

			/**
			 * İlgili ISIN için IsınMic tablosunda kayıt olmamalıdır.
			 */
			Query q = session.createQuery("select isinmic from IsinsMic as isinmic where isinmic.isin.isin =:isin ");
			q.setParameter("isin", isin.getIsin());
			List iter = q.list();

			// HER ISIN_MIC için aşağıdaki kontroller yapılmalıdır...

			for (int j = 0; j < iter.size(); j++) {
				IsinsMic isinMic = (IsinsMic) iter.get(0);

				// İlgili ISIN MIC için bakiye kaydı bulunmamalıdır.

				SP balanceControl = new SP();
				balanceControl.put("ISIN_MIC_OID", isinMic.getObjid());
				balanceControl.setServiceName(MksServiceEnum.INSTRUCTION_GET_BALANCE);

				balanceControl = ServiceExecuter.execute(balanceControl);

				if (balanceControl.existsKey("EXIST")) {
					if (balanceControl.getAsString("EXIST").equals("Y")) {
						throw new KSPException(ErrorConstants.TM08_errorCode, "isin, mic adına bakiye mevcut olmamalıdır.");
					}
				}

				/**
				 * İlgili ISIN + MIC kodu için, sistemde herhangi bir bekleyen talimat, hareket kaydı olmamalıdır. Hata kodu=”TM08”
				 */
				SP instructionControl = new SP();
				instructionControl.put("MKK_INST_ISIN_MIC_OID", isinMic.getObjid());
				instructionControl.put("MKK_INST_TYPE", "I");

				instructionControl.setServiceName(MksServiceEnum.MKK_INST_FIND_INSTRUCTION_BY_SECURITY);

				instructionControl = ServiceExecuter.execute(instructionControl);

				if (!instructionControl.isEmpty()) {
					throw new KSPException(ErrorConstants.TM08_errorCode, "isin, mic adına bakiye mevcut olmamalıdır.");
				}

				/**
				 * İlgili ISIN + MIC kodu için, sistemde herhangi bir bekleyen talimat, hareket kaydı olmamalıdır. Hata kodu=”TM08”
				 */
				SP transactionControl = new SP();
				transactionControl.put("MKK_INST_ISIN_MIC_OID", isinMic.getObjid());
				transactionControl.put("MKK_INST_TYPE", "T");

				transactionControl.setServiceName(MksServiceEnum.MKK_INST_FIND_INSTRUCTION_BY_SECURITY);

				transactionControl = ServiceExecuter.execute(transactionControl);

				if (!transactionControl.isEmpty()) {
					throw new KSPException(ErrorConstants.TM08_errorCode, "isin, mic adına bakiye mevcut olmamalıdır.");
				}
				if (spin.getAsString("DETAYSINIFLANDIRMA").charAt(0) == VADELI_ISLEMLER
				        || spin.getAsString("DETAYSINIFLANDIRMA").charAt(0) == OPSIYONLAR) {

					/*
					 * # ACCOUNT_GET_ACCNO_AND_MBRID # input : ACC_CLASS ,CH_MBR_CODE # output : ACCOUNT_NO, MEMBER_ID # heasp s?n?f? ve takas üye kodu verilen hesab? ve üyesini döner #
					 */
					SP accountClassSP = new SP();
					SP accountClassSPout = null;
					accountClassSP.put("CH_MBR_CODE", isinMic.getChSecCode());
					accountClassSP.put("ACC_CLASS", "3");
					accountClassSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MBRACC_BY_CLASS_AND_CODE);

					accountClassSPout = ServiceExecuter.execute(accountClassSP);
					accountClassSP.putAll(accountClassSPout);

					if (accountClassSP.existsKey("ACCOUNT_NO")) {
						throw new KSPException(ErrorConstants.H072_errorCode,
						        "Yatırım Fonu yada Yatırım ortaklığı ise; Takas Üye koduna sahip açık hesap (3,8,10,11 hesap sınıflı) olmamalıdır.");
					}

					accountClassSP = new SP();
					accountClassSPout = null;
					accountClassSP.put("CH_MBR_CODE", isinMic.getChSecCode());
					accountClassSP.put("ACC_CLASS", "8");
					accountClassSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MBRACC_BY_CLASS_AND_CODE);

					accountClassSPout = ServiceExecuter.execute(accountClassSP);
					accountClassSP.putAll(accountClassSPout);

					if (accountClassSP.existsKey("ACCOUNT_NO")) {
						throw new KSPException(ErrorConstants.H072_errorCode,
						        "Yatırım Fonu yada Yatırım ortaklığı ise; Takas Üye koduna sahip açık hesap (3,8,10,11 hesap sınıflı) olmamalıdır.");
					}

					accountClassSP = new SP();
					accountClassSPout = null;
					accountClassSP.put("CH_MBR_CODE", isinMic.getChSecCode());
					accountClassSP.put("ACC_CLASS", "10");
					accountClassSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MBRACC_BY_CLASS_AND_CODE);

					accountClassSPout = ServiceExecuter.execute(accountClassSP);
					accountClassSP.putAll(accountClassSPout);

					if (accountClassSP.existsKey("ACCOUNT_NO")) {
						throw new KSPException(ErrorConstants.H072_errorCode,
						        "Yatırım Fonu yada Yatırım ortaklığı ise; Takas Üye koduna sahip açık hesap (3,8,10,11 hesap sınıflı) olmamalıdır.");
					}

					accountClassSP = new SP();
					accountClassSPout = null;
					accountClassSP.put("CH_MBR_CODE", isinMic.getChSecCode());
					accountClassSP.put("ACC_CLASS", "11");
					accountClassSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MBRACC_BY_CLASS_AND_CODE);

					accountClassSPout = ServiceExecuter.execute(accountClassSP);
					accountClassSP.putAll(accountClassSPout);

					if (accountClassSP.existsKey("ACCOUNT_NO")) {
						throw new KSPException(ErrorConstants.H072_errorCode,
						        "Yatırım Fonu yada Yatırım ortaklığı ise; Takas Üye koduna sahip açık hesap (3,8,10,11 hesap sınıflı) olmamalıdır.");
					}

				}

			}

			// DIBS-138
			try {
				SP dibsSp = new SP();
				dibsSp.setServiceName(MksServiceEnum.DIBS_MENKUL_KIYMET_DELETE_DIBS_RECORDS_BY_ISIN_OID);
				dibsSp.put("ISIN_OID", isin.getObjid());
				ServiceExecuter.execute(dibsSp);
			}
			catch (Exception e1) {
				ExceptionHandler.throwException(e1);
			}
			SecurityEntry entry = new SecurityEntry();
			entry.setIsin(spin.getAsString("ISIN"));
			entry.setTtsgDate(isin.getTtsgDate());
			entry.setVadesi(isin.getVadesi());
			entry.setCfi(isin.getCfi());
			entry.setLei(isin.getLei());
			entry.setMbrIdOid(isin.getMbrIdOid());
			entry.setIsinDesc(isin.getIsinDesc());
			entry.setCapital(isin.getCapital());
			entry.setAlomkk(isin.getAlomkk());
			entry.setKiymetYoneticisi(isin.getKiymetYoneticisi());
			entry.setSermayeTuru(isin.getSermayeTuru());
			entry.setTtsgNo(isin.getTtsgNo());
			entry.setBagliGrupDesc(isin.getBagliGrupDesc());
			entry.setDetClassCode(isin.getDetClassCode());
			entry.setRegCapitalCeiling(isin.getRegCapitalCeiling());
			entry.setRegValue(isin.getRegValue());
			entry.setSeriesGroup(isin.getSeriesGroup());
			entry.setSalePlace(isin.getSalePlace());
			entry.setKaydiIhrac(isin.getKaydiIhrac());
			entry.setOdemeTuru(isin.getOdemeTuru());
			entry.setRecordStatus(KSPConstants.STATUS_ACTIVE);
			entry.setOpStat(SecuritiesConstants.STAT_SILME_GIRIS);
			entry.setMaturityStartDate(isin.getMaturityStartDate());
			entry.setIsFromKap(spin.existsAndNotBlank(PARAM_KEY_FROM_KAP) ? KSPConstants.EVET : KSPConstants.HAYIR);
			
			deleteIsinMic(spin, entry);

			if (!spin.existsKey("DONT_INFO_LOG")) {
				SP temp = new SP();
				temp.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_AUTHORIZED_USERLIST);
				temp.put("MBR_ID", spin.getAsString("SENDER_MEMBER"));
				temp.put("MSG_FUNCTION", SecuritiesConstants.PURPOSE_APPROVE);
				ServiceExecuter.execute(temp);

			}
			
			spin.put(PARAM_KEY_SEC_ENTRY_OID, entry.getObjid());
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}

		return new SP();
	}

	/**
	 * <b>Servis adi: </b>SECURITIES_DELETE_ISIN_MIC <br>
	 * <b>Amac: </b>Kıymet isin mic silme işlemi için yazılmış bir servistir. <br>
	 * <b>Spect: </b>Menkul Kıymet Tanımlamaları->TM10 Menkul Kıymet Kod Tanımlaması <br>
	 * <b>Input: </b>ISIN, MIC, SENDER_TYPE, TYPE, PURPOSE, DETAYSINIFLANDIRMA, TAKASKODU, MESSAGE_OID, MSG_FUNCTION_OID <br>
	 * <b>Output:</b>-
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	public static SP deleteIsinMic(SP spin, SecurityEntry entry) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();

			/**
			 * MIC + ISIN kontrolü yapılır. ISIN,MIC,USER_TYPE,MSG_TYPE,MSG_FUNCTION ISIN_MIC_OID
			 */
			SP securitySP = new SP();
			SP securitySPout = null;
			securitySP.put("ISIN", spin.getAsString("ISIN"));
			securitySP.put("MIC", spin.getAsString("MIC"));
			securitySP.put("USER_TYPE", spin.getAsString(UsufructConstants.MESSAGE_SENDER_USER_TYPE));
			securitySP.put("MSG_TYPE", spin.getAsString(UsufructConstants.MESSAGE_TYPE_CODE));
			securitySP.put("MSG_FUNCTION", spin.getAsString(UsufructConstants.MESSAGE_PURPOSE));

			securitySPout = SecuritiesUtil.validateIsinMic(securitySP);
			securitySP.putAll(securitySPout);

			/**
			 * İlgili ISIN MIC için bakiye kaydı bulunmamalıdır.
			 */

			SP balanceControl = new SP();
			balanceControl.put("ISIN_MIC_OID", securitySP.getAsString("ISIN_MIC_OID"));
			balanceControl.setServiceName(MksServiceEnum.INSTRUCTION_GET_BALANCE);

			balanceControl = ServiceExecuter.execute(balanceControl);

			if (balanceControl.existsKey("EXIST")) {
				if (balanceControl.getAsString("EXIST").equals("Y")) {
					throw new KSPException(ErrorConstants.TM08_errorCode, "isin, mic adına bakiye mevcut olmamalıdır.");
				}
			}

			/**
			 * İlgili ISIN + MIC kodu için, sistemde herhangi bir bekleyen talimat, hareket kaydı olmamalıdır. Hata kodu=”TM08”
			 */
			SP instructionControl = new SP();
			instructionControl.put("MKK_INST_ISIN_MIC_OID", securitySP.getAsString("ISIN_MIC_OID"));
			instructionControl.put("MKK_INST_TYPE", "I");

			instructionControl.setServiceName(MksServiceEnum.MKK_INST_FIND_INSTRUCTION_BY_SECURITY);

			instructionControl = ServiceExecuter.execute(instructionControl);

			if (!instructionControl.isEmpty()) {
				throw new KSPException(ErrorConstants.TM08_errorCode, "isin, mic adına bakiye mevcut olmamalıdır.");
			}

			if (spin.getAsString("DETAYSINIFLANDIRMA").charAt(0) == VADELI_ISLEMLER
			        || spin.getAsString("DETAYSINIFLANDIRMA").charAt(0) == OPSIYONLAR) {
				/*
				 * # ACCOUNT_GET_ACCNO_AND_MBRID # input : ACC_CLASS ,CH_MBR_CODE # output : ACCOUNT_NO, MEMBER_ID # heasp s?n?f? ve takas üye kodu verilen hesab? ve üyesini döner #
				 */
				SP accountClassSP = new SP();
				SP accountClassSPout = null;
				accountClassSP.put("CH_MBR_CODE", spin.getAsString("TAKASKODU"));
				accountClassSP.put("ACC_CLASS", "3");
				accountClassSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MBRACC_BY_CLASS_AND_CODE);

				accountClassSPout = ServiceExecuter.execute(accountClassSP);
				accountClassSP.putAll(accountClassSPout);

				if (accountClassSP.existsKey("ACCOUNT_NO")) {
					throw new KSPException(ErrorConstants.H072_errorCode,
					        "Yatırım Fonu yada Yatırım ortaklığı ise; Takas Üye koduna sahip açık hesap (3,8,10,11 hesap sınıflı) olmamalıdır.");
				}

				accountClassSP = new SP();
				accountClassSPout = null;
				accountClassSP.put("CH_MBR_CODE", spin.getAsString("TAKASKODU"));
				accountClassSP.put("ACC_CLASS", "8");
				accountClassSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MBRACC_BY_CLASS_AND_CODE);

				accountClassSPout = ServiceExecuter.execute(accountClassSP);
				accountClassSP.putAll(accountClassSPout);

				if (accountClassSP.existsKey("ACCOUNT_NO")) {
					throw new KSPException(ErrorConstants.H072_errorCode,
					        "Yatırım Fonu yada Yatırım ortaklığı ise; Takas Üye koduna sahip açık hesap (3,8,10,11 hesap sınıflı) olmamalıdır.");
				}

				accountClassSP = new SP();
				accountClassSPout = null;
				accountClassSP.put("CH_MBR_CODE", spin.getAsString("TAKASKODU"));
				accountClassSP.put("ACC_CLASS", "10");
				accountClassSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MBRACC_BY_CLASS_AND_CODE);

				accountClassSPout = ServiceExecuter.execute(accountClassSP);
				accountClassSP.putAll(accountClassSPout);

				if (accountClassSP.existsKey("ACCOUNT_NO")) {
					throw new KSPException(ErrorConstants.H072_errorCode,
					        "Yatırım Fonu yada Yatırım ortaklığı ise; Takas Üye koduna sahip açık hesap (3,8,10,11 hesap sınıflı) olmamalıdır.");
				}

				accountClassSP = new SP();
				accountClassSPout = null;
				accountClassSP.put("CH_MBR_CODE", spin.getAsString("TAKASKODU"));
				accountClassSP.put("ACC_CLASS", "11");
				accountClassSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MBRACC_BY_CLASS_AND_CODE);

				accountClassSPout = ServiceExecuter.execute(accountClassSP);
				accountClassSP.putAll(accountClassSPout);

				if (accountClassSP.existsKey("ACCOUNT_NO")) {
					throw new KSPException(ErrorConstants.H072_errorCode,
					        "Yatırım Fonu yada Yatırım ortaklığı ise; Takas Üye koduna sahip açık hesap (3,8,10,11 hesap sınıflı) olmamalıdır.");
				}

			}
			/**
			 * İlgili ISIN + MIC kodu için, sistemde herhangi bir bekleyen talimat, hareket kaydı olmamalıdır. Hata kodu=”TM08”
			 */
			SP transactionControl = new SP();
			transactionControl.put("MKK_INST_ISIN_MIC_OID", securitySP.getAsString("ISIN_MIC_OID"));
			transactionControl.put("MKK_INST_TYPE", "T");

			transactionControl.setServiceName(MksServiceEnum.MKK_INST_FIND_INSTRUCTION_BY_SECURITY);

			transactionControl = ServiceExecuter.execute(transactionControl);

			if (!transactionControl.isEmpty()) {
				throw new KSPException(ErrorConstants.TM08_errorCode, "isin, mic adına bakiye mevcut olmamalıdır.");
			}

			IsinsMic isinMic = SecuritiesUtil._getDefinedIsinMicByOid(securitySP.getAsString("ISIN_MIC_OID"));
			if (isinMic == null) {
				throw new KSPException(ErrorConstants.H010_errorCode, "isin, mic sistemde tanımlı olmalıdır.");
			}

			// Update edilecek kayıt, birbirini ezme durumunu engellemek için
			// kilitlenir.
			try {
				session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(isinMic);
				session.refresh(isinMic);
			}
			catch (HibernateException e) {
				throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu başka bir kullanıcı tarafından değiştirildi.");
			}
			entry.setExchCode(isinMic.getExchCode());
			entry.setCurrCode(isinMic.getCurrCode());
			entry.setSecBanStat(isinMic.getSecBanStat());
			entry.setChSecCode(isinMic.getChSecCode());
			entry.setSecStat(isinMic.getSecStat());
			entry.setMinOpNumber(isinMic.getMinOpNumber());
			entry.setXmarket(isinMic.getXmarket());
			entry.setRecordStatus(KSPConstants.STATUS_ACTIVE);
			entry.setEntryMsgIdOid(spin.getAsString("MESSAGE_OID"));
			entry.setValidity(isinMic.getValidity());
			entry.setInvalidity(isinMic.getInvalidity());
			entry.setIvrCode(isinMic.getIsin().getIvrCode());
			entry.setAlomkk(isinMic.getIsin().getAlomkk());
			entry.setCfi(isinMic.getIsin().getCfi());
			entry.setMbrIdOid(isinMic.getIsin().getMbrIdOid());
			entry.setTtsgDate(isinMic.getIsin().getTtsgDate());
			entry.setCapital(isinMic.getIsin().getCapital());
			entry.setDetClassCode(isinMic.getIsin().getDetClassCode());
			entry.setBagliGrupDesc(isinMic.getIsin().getBagliGrupDesc());
			entry.setIsinDesc(isinMic.getIsin().getIsinDesc());
			entry.setKiymetYoneticisi(isinMic.getIsin().getKiymetYoneticisi());
			entry.setGroupCode(isinMic.getGroupCode());
			entry.setJointDeclarationCode(isinMic.getJointDeclarationCode());
			entry.setCommissionState(isinMic.getCommissionState());
			Mic mic = SecuritiesUtil._getDefinedMic(spin.getAsString("MIC"));
			entry.setMic(mic);
			session.save(entry);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return new SP();
	}

	/**
	 * <b>Servis adi: </b>SECURITIES_SAVE_ISIN_MIC <br>
	 * <b>Amac: </b>Kıymet isin mic ekleme işlemi için yazılmış bir servistir. <br>
	 * <b>Spect: </b>Menkul Kıymet Tanımlamaları->TM10 Menkul Kıymet Kod Tanımlaması <br>
	 * <b>Input: </b>ISIN, MIC, PIYASA, DOVIZKODU, Borsa, TakasGrupKodu, YasaklilikDurumu, TakasKodu, KIYMETDURUMU, EnAzIslemAdedi <br>
	 * <b>Output:</b>-
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	public static SP saveIsinMic(SP spin, SecurityEntry entry) throws KSPException {
		Session session = null;

		try {
			Mic mic = SecuritiesUtil._getDefinedMic(spin.getAsString("MIC"));
			Xmarket xmarket = SecuritiesUtil.getDefinedXMarket(spin.getAsString("PIYASA"));

			session = HibernateUtil.getSession();

			entry.setExchCode(spin.existsKey("Borsa") ? spin.getAsString("Borsa") : "");

			Currency curr = new CurrencyModel().findByCurrencyCode(spin.getAsString("DOVIZKODU"));
			if (curr == null)
				throw (new KSPException(ErrorConstants.TM223_errorCode, "Currency tanımlı değil"));

			entry.setCurrCode(curr.getObjid());
			entry.setGroupCode(spin.existsKey("TakasGrupKodu") ? spin.getAsString("TakasGrupKodu") : "");
			entry.setJointDeclarationCode(spin.existsKey("JOINTDECLARATIONCODE") ? spin.getAsString("JOINTDECLARATIONCODE") : "");
			if (spin.existsKey("YasaklilikDurumu") && StringUtils.equals(spin.getAsString("YasaklilikDurumu"), "M"))
				entry.setSecBanStat(KSPConstants.BORSA_ISLEM_YASAGI);
			else
				entry.setSecBanStat(spin.existsKey("YasaklilikDurumu") ? spin.getAsString("YasaklilikDurumu") : "");

			entry.setChSecCode(spin.existsKey("TakasKodu") ? spin.getAsString("TakasKodu") : "");
			if (spin.existsKey("KIYMETDURUMU") && StringUtils.equals(spin.getAsString("KIYMETDURUMU"), KSPConstants.ACTIVE))
				entry.setSecStat(KSPConstants.AKTIF);
			else if (spin.existsKey("KIYMETDURUMU") && StringUtils.equals(spin.getAsString("KIYMETDURUMU"), KSPConstants.PASSIVE))
				entry.setSecStat(KSPConstants.PASIF);
			else
				entry.setSecStat(spin.existsKey("KIYMETDURUMU") ? spin.getAsString("KIYMETDURUMU") : "");

			if (!spin.getAsString("EnAzIslemAdedi").equals(""))
				entry.setMinOpNumber(spin.get("EnAzIslemAdedi").toBigDecimal());
			if (StringUtils.equals(spin.getAsString("COMMISSION_STATE"), KSPConstants.STAT_EVET))
				entry.setCommissionState(KSPConstants.EVET);
			else if (StringUtils.equals(spin.getAsString("COMMISSION_STATE"), KSPConstants.STAT_HAYIR))
				entry.setCommissionState(KSPConstants.HAYIR);
			else
				entry.setCommissionState(spin.getAsString("COMMISSION_STATE"));
			if (spin.existsAndNotBlank("VALIDITY"))
				entry.setValidity(MKKDateTimeUtil.parseMKKDateFormattedString(spin.getAsString("VALIDITY")));

			if (spin.existsAndNotBlank("INVALIDITY"))
				entry.setInvalidity(MKKDateTimeUtil.parseMKKDateFormattedString(spin.getAsString("INVALIDITY")));

			entry.setMic(mic);

			entry.setXmarket(xmarket);
			entry.setRecordStatus(KSPConstants.STATUS_ACTIVE);
			entry.setEntryMsgIdOid(spin.existsKey("MESSAGE_OID") ? spin.getAsString("MESSAGE_OID") : spin.getAsString("MSG_ID_OID"));
			session.save(entry);
			session.flush();
			HibernateUtil.evict(entry);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}

		return new SP();
	}

	/**
	 * <b>Servis adi: </b>SECURITIES_SAVE_ISIN <br>
	 * <b>Amac: </b>Kıymet ekleme işlemi için yazılmış bir servistir. <br>
	 * <b>Spect: </b>Menkul Kıymet Tanımlamaları->TM10 Menkul Kıymet Kod Tanımlaması <br>
	 * <b>Input: </b>ISIN, CFI, IHRACCI_UYE_KODU, SENDER_TYPE, TYPE, PURPOSE, ALOMKK, IVR_KODU,VADESI, TTSG_DATE, KIYMET_ACIKLAMASI, SERMAYE, KIYMET_YONETICISI, SERMAYE_TIPI, TTSG_NO, BAGLI_GRUP,
	 * KIYMET_TIPI, SERMAYE_TAVANI, REG_VALUE <br>
	 * <b>Output:</b>-
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SECURITIES_SAVE_ISIN)
	public SP newIsin(SP spin) throws KSPException {
		Session session = null;

		try {

			session = HibernateUtil.getSession();

			Query<?> query = session.createQuery("select 1 from SecurityEntry as entry where entry.isin =:isin and entry.opStat= :opStat ");
			query.setParameter("isin", spin.getAsString("ISIN"));
			query.setParameter("opStat", SecuritiesConstants.STAT_GIRIS);
			// SECURITY_ENTRIES tablosundaki ilgili kayda ISIN_MIC bilgileri de
			// atılır

			if (!query.list().isEmpty()) {
				throw new KSPException(ErrorConstants.TM22_errorCode,
				        "Girişi yapılacak kaydın KIYMET_ENTRIES tablosunda GR durumunda bekleyen kaydı bulunmamalıdır.");
			}

			// Giris degilse uyeyi id'sinden bul
			String cfiString = spin.getAsString("CFI");

			SP memberValidSP = new SP();
			SP memberValidSPout = null;
			String secClassCode = SecuritiesUtil.getSecClass(new SP().put("SEC_TYPE_CODE", spin.getAsString("KIYMET_TIPI")))
			        .getAsString("SEC_CLASS_CODE");
			if (!secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_DIBS)) {

				/**
				 * ACCOUNT_VALIDATE_MEMBER input : (MBR_OID veya MEMBER_ID) ve (USER_TYPE,MSG_TYPE,MSG_FUNCTION,SEND_OR_RECEIVE,MIC_CODE) output : MBR_OID Üye kontrol işlemleri
				 */

				memberValidSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);
				memberValidSP.put("USER_TYPE", spin.getAsString(SecuritiesConstants.MESSAGE_SENDER_USER_TYPE));
				memberValidSP.put("MSG_TYPE", spin.getAsString(SecuritiesConstants.MESSAGE_TYPE_CODE));
				memberValidSP.put("MSG_FUNCTION", KSPConstants.PORTFOY_SAKLAYICI_POPUP);
				memberValidSP.put("SEND_OR_RECEIVE", KSPConstants.SENDER);

				memberValidSP.put("MEMBER_ID",
				        spin.existsAndNotEmpty("KIYMET_YONETICISI") ? spin.getAsString("KIYMET_YONETICISI") : spin.getAsString("IHRACCI_UYE_KODU"));
				memberValidSPout = ServiceExecuter.execute(memberValidSP);
				memberValidSP.put("MSG_FUNCTION", spin.getAsString(SecuritiesConstants.MESSAGE_PURPOSE));
				memberValidSP.put("MEMBER_ID", spin.getAsString("IHRACCI_UYE_KODU"));
				memberValidSPout = ServiceExecuter.execute(memberValidSP);
				memberValidSP.putAll(memberValidSPout);
			}
			else
				memberValidSP.put("MBR_OID", SecuritiesUtil.getMember("", spin.getAsString("IHRACCI_UYE_KODU")).getAsString("MBR_OID"));

			/**
			 * Ivr tanım MENKUL KIYMET listesinde tanımlı olmamalıdır. Hata kodu = "H084”
			 */
			if (SecuritiesUtil.isDefined(null, spin.get("IVR_KODU").toString())) {
				throw new KSPException(ErrorConstants.H084_errorCode, "IVR Kodu tanımlı olmamalıdır.");
			}

			SecurityEntry entry = new SecurityEntry();

			// isin bilgilerinin kaydedildiği kısım
			entry.setIsin(spin.getAsString("ISIN"));
			if (spin.get("VADESI").toString().length() == 8)
				entry.setVadesi(spin.getAsString("VADESI"));

			if (spin.existsAndNotBlank("TTSG_DATE") && spin.getAsString("TTSG_DATE").length() == 8) {
				entry.setTtsgDate(spin.getAsString("TTSG_DATE"));
			}

			BigDecimal aloMKK = new BigDecimal(Long.valueOf(HibernateUtil.sequenceGenerator("SEQ_ALO_MKK_CODE_TM10")).toString());
			if (spin.existsKey("VADE_BASLANGIC_TARIHI"))
				entry.setMaturityStartDate(spin.getAsString("VADE_BASLANGIC_TARIHI"));
			entry.setIhracDovizKuru(spin.existsAndNotBlank("IHR_DOVIZ_KURU") ? new BigDecimal(spin.getAsString("IHR_DOVIZ_KURU")) : null);
			entry.setCfi(cfiString);
			entry.setMbrIdOid(memberValidSP.getAsString("MBR_OID"));
			entry.setIsinDesc(spin.existsKey("KIYMET_ACIKLAMASI") ? spin.getAsString("KIYMET_ACIKLAMASI") : "");
			entry.setCapital(spin.existsKey("SERMAYE") ? spin.get("SERMAYE").toBigDecimal() : new BigDecimal(""));
			entry.setAlomkk(aloMKK);
			entry.setIvrCode(spin.get("IVR_KODU").toString());
			entry.setKiymetYoneticisi(spin.existsKey("KIYMET_YONETICISI") ? spin.getAsString("KIYMET_YONETICISI") : "");

			if (spin.existsAndNotBlank("LEI")) {
				checkLei(spin.getAsString("LEI"), null, spin.getAsString("SENDER_MEMBER"), spin.getAsString("MESSAGE_OID"));
				entry.setLei(spin.getAsString("LEI"));
			}


			SP control = new SP();
			control.setServiceName(MksServiceEnum.SEC_GET_SEC_TYPE);
			control.put("SEC_CODE", spin.getAsString("KIYMET_TIPI"));
			control = ServiceExecuter.execute(control);
			String secClassOid = control.getAsString("SEC_CLASS_OID");
			control.clear();
			control.setServiceName(MksServiceEnum.SEC_GET_SEC_CLASS);
			control.put("SEC_CLASS_OID", secClassOid);
			control = ServiceExecuter.execute(control);
			
			
			if (StringUtils.equals(KSPConstants.SECURITY_CLASS_CODE_VARANT, control.getAsString("SEC_CLASS_CODE"))) {
				String spanRef = spin.getAsString(SecuritiesConstants.SPAN_REF);
				if(StringUtils.isBlank(spanRef))
					throw new KSPException(ErrorConstants.VR24_errorCode,"Varantlar için Tertip Onay Tarihi /Referansı zorunludur");
			
				LmtIssueSubLimit lmtIssueSubLimit = SecuritiesUtil.getLmtIssueSubLimitBySpanReference(spanRef);

				if(lmtIssueSubLimit == null )
					throw new KSPException(ErrorConstants.TM899_errorCode, "Girilen Tertip İhraç Limiti tanımlı olmalıdır.");
				
				HibernateUtil.evict(lmtIssueSubLimit);
				
				entry.setSpanRef(spin.getAsString(SecuritiesConstants.SPAN_REF));
			}

			if (spin.existsKey("FROM_CSV") && (StringUtils.equals(KSPConstants.SECURITY_CLASS_CODE_VARANT, control.getAsString("SEC_CLASS_CODE")) ||
			        StringUtils.equals(KSPConstants.SECURITY_CLASS_CODE_EUS, control.getAsString("SEC_CLASS_CODE"))))
				entry.setSermayeTuru(KSPConstants.SERMAYE_TURU_KAYITLI);
			
			else
				entry.setSermayeTuru(spin.existsKey("SERMAYE_TIPI") ? spin.getAsString("SERMAYE_TIPI") : "");
			if (spin.existsAndNotBlank("TTSG_NO"))
				entry.setTtsgNo(spin.getAsString("TTSG_NO"));

			entry.setBagliGrupDesc(spin.existsKey("BAGLI_GRUP") ? spin.getAsString("BAGLI_GRUP") : "");
			entry.setDetClassCode(spin.getAsString("KIYMET_TIPI"));
			entry.setRegCapitalCeiling(spin.existsKey("SERMAYE_TAVANI") ? spin.get("SERMAYE_TAVANI").toBigDecimal() : new BigDecimal(0));
			entry.setRegValue(spin.get("REG_VALUE").toBigDecimal());
			entry.setOpStat(SecuritiesConstants.STAT_GIRIS);
			if (StringUtils.equals(KSPConstants.SECURITY_CLASS_CODE_DBA, control.getAsString("SEC_CLASS_CODE")))
				entry.setOdemeTuru(KSPConstants.DOVIZ_ODEMELI);
			else
				entry.setOdemeTuru(spin.existsKey("ODEME_TURU") ? spin.getAsString("ODEME_TURU") : "");
			if (spin.existsAndNotBlank("KUPON_SAYISI"))
				entry.setKuponSayisi(spin.get("KUPON_SAYISI").toBigDecimal());
			else
				entry.setKuponSayisi(null);
			if (spin.existsAndNotBlank("TAKSIT_SAYISI"))
				entry.setTaksitSayisi(spin.get("TAKSIT_SAYISI").toBigDecimal());
			if (spin.existsAndNotBlank("TERTIP_GRUBU"))
				entry.setSeriesGroup(spin.getAsString("TERTIP_GRUBU"));
			entry.setSatisSekli(null != spin.get("SATIS_SEKLI") ? spin.get("SATIS_SEKLI").toString() : "");
			entry.setSalePlace(spin.getAsString("SALE_PLACE"));
			if (spin.existsAndNotBlank("YYF_CODE"))
				entry.setYyfCode(SecuritiesUtil.getObjid(spin.getAsString("YYF_CODE")).getObjid());
			else
				entry.setYyfCode(null);
			entry.setKaydiIhrac(spin.existsAndNotBlank("KAYDI_IHRAC") ? spin.getAsString("KAYDI_IHRAC") : "");
			entry.setExportDate(spin.existsAndNotBlank("IHRAC_TARIHI") ? new MKKDateTime(spin.getAsString("IHRAC_TARIHI")).getTime() : null);
			entry.setRegFeeType(spin.existsAndNotBlank("KURUL_KAYIT_UCRETI") ? spin.getAsString("KURUL_KAYIT_UCRETI") : null);
			entry.setKitleFonlama(spin.existsAndNotBlank("ISIN_NEDEN") ? spin.getAsString("ISIN_NEDEN") : "");

			if (StringUtils.isNotBlank(spin.get("MARKET_TYPE").toString()))
				entry.setMarketType(spin.getAsString("MARKET_TYPE"));
			if (!spin.existsKey("DONT_INFO_LOG")) {
				SP temp = new SP();
				temp.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_AUTHORIZED_USERLIST);
				temp.put("MBR_ID", spin.getAsString("SENDER_MEMBER"));
				temp.put("MSG_FUNCTION", SecuritiesConstants.PURPOSE_APPROVE);
				ServiceExecuter.execute(temp);
			}
			
			entry.setIsFromKap(spin.existsAndNotBlank(PARAM_KEY_FROM_KAP) ? KSPConstants.EVET : KSPConstants.HAYIR);
			
			entry.setProjectId(spin.existsAndNotBlank("PROJECT_ID") ? spin.getAsString("PROJECT_ID") : "");
			entry.setProjectStartDate(spin.existsAndNotBlank("PROJECT_START_DATE") ? spin.getAsString("PROJECT_START_DATE") : "");

			// ISIN_MIC kayıtları atılır
			saveIsinMic(spin, entry);
			
			spin.put(PARAM_KEY_SEC_ENTRY_OID, entry.getObjid());
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return new SP();
	}


	private void checkLei(String lei, String isin, String mbrId, String msgOid) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> querySecLei = session.createQuery("select 1 from SecurityEntry as entry where entry.opStat in ( :opStat1, :opStat3  ) and entry.lei= :lei ");

			querySecLei.setParameter("opStat1", SecuritiesConstants.STAT_GIRIS);
			querySecLei.setParameter("opStat3", SecuritiesConstants.STAT_GUNCELLEME);
			querySecLei.setParameter("lei", lei);
			// SECURITY_ENTRIES tablosundaki ilgili kayda ISIN_MIC bilgileri de
			// atılır

			if (!querySecLei.list().isEmpty()) {
				throw new KSPException(ErrorConstants.TM16_errorCode,
				        "Giriş yapılan kayıt için LEI kodu farklı bir kayıtta GR veya GN  durumunda bulunmamalıdır.");
			}

			String queryStr = "select isin from Isin as isin  where isin.lei = :lei ";
			if (!StringUtils.isBlank(isin))
				queryStr += "  and isin.isin != :isin ";
			Query<?> queryLei = session.createQuery(queryStr);
			queryLei.setParameter("lei", lei);
			if (!StringUtils.isBlank(isin))
				queryLei.setParameter("isin", isin);
			if (!queryLei.list().isEmpty()) {// AS44 Bu sicil numarasına ait GrossSettlementInvestors tablosunda başka bir kayıt bulunmaktadır
				throw new KSPException(ErrorConstants.TM14_errorCode, "Girilen LEI kodu başka bir kayıtta bulunmaktadır.");
			}

			SP leiSP = new SP();
			leiSP.setServiceName(MksServiceEnum.COMMONS_VALIDATE_LEI_FROM_API);
			leiSP.put("LEI", lei);
			leiSP.put("MBR_ID", mbrId);
			leiSP.put("MESSAGE_OID", msgOid);
			ServiceExecuter.execute(leiSP);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

	}
	public static CSBag getSecTypes(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			String secTypes[] = CacheUtil.getGeneralParamByKeyCode("IK58_SEC_TYPES", "").getKeyValue().split(",");
			for (int i = 0; i < secTypes.length; i++) {
				String key = secTypes[i].trim();
				outBag.put("SEC_TYPES", i, "0", key);
				outBag.put("SEC_TYPES", i, "1", key);
			}
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
			ExceptionHandler.throwCSException(e);
		}
		return outBag;
	}
	
	@MksService(serviceName = MksServiceEnum.SECURITIES_TM10_DELETE_ALL_RECORDS_RELATIONAL_TO_KAP)
	public SP deleteAllRecordsRelationalToKap(SP spIn) throws KSPException {
		try {
			// Isin, IsinMic, DIBSDesc, DIBSGuncelleme, DIBSCoupon, DIBSCouponGuncelleme, OSTDesc, OSTCouponDesc, VDMKDesc, 
			// VDMKCouponDesc, VarantDesc, FonDesc, FonDescEntry, FonCouponDesc, FonCouponDescEntry, EngineIsinsMic tablolarındaki ilgili kayıtları siler
			// IsinsImicsOpLog tablosuna kayıt atılmaktadır.
			
			SP secDeleteIsinSP = new SP(spIn);
			secDeleteIsinSP.setServiceName(MksServiceEnum.SECURITIES_DELETE_ISIN);
			secDeleteIsinSP.put(PARAM_KEY_ISIN, spIn.getAsString(PARAM_KEY_ISIN));
			ServiceExecuter.execute(secDeleteIsinSP);
			
			SP approveDeleteIsinSP = new SP(spIn);
			approveDeleteIsinSP.put(PARAM_KEY_ISIN, spIn.getAsString(PARAM_KEY_ISIN));
			approveDeleteIsinSP.put(PARAM_KEY_OBJID, secDeleteIsinSP.getAsString(PARAM_KEY_SEC_ENTRY_OID));
			TM11.approveDeleteIsin(approveDeleteIsinSP);
		}
		catch (Exception ex) {
			ExceptionHandler.throwException(ex);
		}
		return new SP();
	}
	
}