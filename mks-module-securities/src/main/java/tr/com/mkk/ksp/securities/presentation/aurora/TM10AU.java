package tr.com.mkk.ksp.securities.presentation.aurora;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.orm.Currency;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.securities.internal.SecuritiesConstants;
import tr.com.mkk.ksp.securities.internal.SecuritiesUtil;
import tr.com.mkk.ksp.securities.orm.Isin;
import tr.com.mkk.ksp.securities.orm.IsinsMic;
import tr.com.mkk.ksp.securities.orm.Xmarket;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

public class TM10AU extends AuroraScreenUI {

	/**
	 * Kıymet değerlerini getirir
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TM10_GET_VALUES)
 public static CSBag getValues(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Session session = null;

		try {
			
			
			if(inBag.existsBagKey("GET_LEI")) {			
				
				SP spMessageRegister = null;
				try {
					// Mesaj kayıt işlemi..
					spMessageRegister = createMessage(inBag, KSPConstants.KIYMET_TANIMLAMA, SecuritiesConstants.PURPOSE_NEW_ISIN);
				}
				catch (Exception e) {
					ExceptionHandler.throwCSException(e);
				}
				
				SP leiSP = new SP();
				leiSP.setServiceName(MksServiceEnum.COMMONS_VALIDATE_LEI_FROM_API);
				leiSP.put("LEI", inBag.get("LEI").toString());
				leiSP.put("MBR_ID", spMessageRegister.getAsString("SENDER_MEMBER"));
				leiSP.put("MESSAGE_OID", spMessageRegister.getAsString("MESSAGE_OID"));
				leiSP = ServiceExecuter.execute(leiSP);
				outBag.put("LEI", leiSP.getAsString("LEI"));
				outBag.put("LEGAL_NAME", leiSP.getAsString("LEGAL_NAME"));
				return outBag;
			}
			
			
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select isin from Isin as isin where isin.isin =:isin");
			query.setParameter("isin", inBag.get("ISIN").toString());
			Iterator iter = query.iterate();
			Isin isin = new Isin();
			BigDecimal cikarilmisPay = new BigDecimal(0);
			if (iter.hasNext()) {
				isin = (Isin) iter.next();
			}
			outBag.put("ISIN", isin.getIsin());
			outBag.put("Vadesi", isin.getVadesi());
			outBag.put("VADE_BASLANGIC_TARIHI", isin.getMaturityStartDate());
			outBag.put("IHR_DOVIZ_KURU", null != isin.getIhracDovizKuru() ? isin.getIhracDovizKuru().toString() : "");
			if (isin.getAlomkk() != null)
				outBag.put("AloMKKNo", isin.getAlomkk().toString());
			else
				outBag.put("AloMKKNo", "");
			outBag.put("IVR_KODU", isin.getIvrCode());
			outBag.put("KIYMETYONETICISI", isin.getKiymetYoneticisi());
			outBag.put("CFI", isin.getCfi());
			outBag.put("LEI", isin.getLei());
			outBag.put("MenkulKiymetTanim", isin.getIsinDesc());
			outBag.put("SERMAYETURU", isin.getSermayeTuru());
			outBag.put("MARKET_TYPE", isin.getMarketType());
			outBag.put("BAGLIGRUP", isin.getBagliGrupDesc());
			outBag.put("DETAYSINIFLANDIRMA", isin.getDetClassCode());
			outBag.put("ODEME_TURU", StringUtils.isNotBlank(isin.getOdemeTuru()) ? isin.getOdemeTuru() : "");
			outBag.put("KUPON_SAYISI", null != isin.getKuponSayisi() ? isin.getKuponSayisi().toString() : "");
			outBag.put("TAKSIT_SAYISI", null != isin.getTaksitSayisi() ? isin.getTaksitSayisi().toString() : "");
			outBag.put("SALE_PLACE", isin.getSalePlace());
			outBag.put("ISIN_NEDEN", isin.getKitleFonlama());
			outBag.put("KAYDI_IHRAC", isin.getKaydiIhrac());
			outBag.put("KURUL_KAYIT_UCRETI", null != isin.getRegFeeType() ? isin.getRegFeeType() : "");
			if (isin.getYyfCodeOid() != null)
				outBag.put("YYF_CODE", SecuritiesUtil.getYyfCode(isin.getYyfCodeOid()).getYyfCode().toString());
			else
				outBag.put("YYF_CODE", "");
			if (isin.getSeriesGroup() != null)
				outBag.put("TERTIP_GRUBU", isin.getSeriesGroup());
			else
				outBag.put("TERTIP_GRUBU", "");

			outBag.put("KIYMET_SINIFI",
					SecuritiesUtil.getSecClass(new SP().put("SEC_TYPE_CODE", isin.getDetClassCode())).getAsString("SEC_CLASS_CODE"));

			if (isin.getRegValue() != null) {
				outBag.put("REG_VALUE", isin.getRegValue().toString());
			}
			else {
				outBag.put("REG_VALUE", "0.001");
			}
			
			outBag.put(SecuritiesConstants.SPAN_REF, isin.getSpanRef());


			if (isin.getSermayeTuru() != null) {
				if (isin.getSermayeTuru().equals("2")) {
					if (StringUtils.equals(KSPConstants.SECURITY_CLASS_CODE_EUS, outBag.get("KIYMET_SINIFI").toString()))
						outBag.put("SERMAYETURU", "");
					else
						outBag.put("SERMAYETURU", "2");
					outBag.put("VALSERMAYETURU", "2");
					if (isin.getTtsgDate() != null)
						outBag.put("KAYITLITTSGTARIH", isin.getTtsgDate());
					if (isin.getTtsgNo() != null)
						outBag.put("KAYITLITTSGNO", isin.getTtsgNo());
					if (isin.getCapital() != null) {
						cikarilmisPay = new BigDecimal(isin.getCapital().toString()).divide(new BigDecimal(isin.getRegValue().toString()),
								BigDecimal.ROUND_UP);
						if (isin.getDetClassCode().charAt(0) == 'F')
							outBag.put("SERMAYETAVANI", cikarilmisPay.toString());
						else
							outBag.put("SERMAYETAVANI", isin.getCapital().toString());
					}

					outBag.put("SERMAYETAV", (null == isin.getRegCapitalCeiling()) ? " " : isin.getRegCapitalCeiling().toString());
				}
				else {
					outBag.put("SERMAYETURU", "1");
					outBag.put("VALSERMAYETURU", "1");
					if (isin.getTtsgDate() != null)
						outBag.put("ODENMISTTSGTARIG", isin.getTtsgDate());
					if (isin.getTtsgNo() != null)
						outBag.put("ODENMISTTSGNO", isin.getTtsgNo());
					if (isin.getCapital() != null)
						outBag.put("ODENMISSERMAYE", isin.getCapital().toString());

				}
			}
			else {
				outBag.put("SERMAYETURU", "");
				outBag.put("VALSERMAYETURU", "");
				outBag.put("KAYITLITTSGTARIH", "");
				outBag.put("KAYITLITTSGNO", "");
				outBag.put("SERMAYETAVANI", "");
				outBag.put("SERMAYETAV", "");
				outBag.put("ODENMISTTSGTARIG", "");
				outBag.put("ODENMISTTSGNO", "");
				outBag.put("ODENMISSERMAYE", "");
			}

			// İhraçcı Satılabilir Paylar havuzu bakiyesi...

			BigDecimal balance = null;
			try {
				balance = getPoolBalance(isin.getIsin(), isin.getMbrIdOid());
				outBag.put("SATILABILIR_PAY_ADET", balance.toString());
				if (isin.getSermayeTuru().equals("2"))
					outBag.put("DOLASIMDAKI_PAY_ADET", cikarilmisPay.subtract(balance).toString());
				else
					outBag.put("DOLASIMDAKI_PAY_ADET", isin.getCapital().subtract(balance).toString());

			}
			catch (Exception e1) {

				outBag.put("HAVUZ_HESAP_UYARISI", "İLGİLİ KIYMETİN HAVUZ HESABI BULUNAMADI");
				outBag.put("SATILABILIR_PAY_ADET", "0");
				outBag.put("DOLASIMDAKI_PAY_ADET", "0");
			}

			query = session.createQuery("select isinmic from IsinsMic as isinmic where isinmic.isin.isin =:isin");
			query.setParameter("isin", isin.getIsin());
			iter = query.iterate();
			int index = 0;

			Currency currency = null;
			while (iter.hasNext()) {
				IsinsMic isinmic = (IsinsMic) iter.next();

				currency = CacheHelper.getCacheByOid(isinmic.getCurrCode(), Currency.class);

				if (currency == null)
					throw (new KSPException(ErrorConstants.TM223_errorCode, "Currency tanımlı değil"));

				outBag.put("PARAMETRELER", index, "MIC", isinmic.getMic().getMic());
				outBag.put("PARAMETRELER", index, "TakasKodu", isinmic.getChSecCode());
				outBag.put("PARAMETRELER", index, "DOVIZKODU", currency.getCurrencyCode());
				if (isinmic.getXmarket() != null)
					outBag.put("PARAMETRELER", index, "PIYASA", isinmic.getXmarket().getXmarketCode());
				outBag.put("PARAMETRELER", index, "YasaklilikDurumu", isinmic.getSecBanStat());
				outBag.put("PARAMETRELER", index, "TakasGrupKodu", isinmic.getGroupCode());
				outBag.put("PARAMETRELER", index, "JOINTDECLARATIONCODE", isinmic.getJointDeclarationCode());
				outBag.put("PARAMETRELER", index, "KIYMETDURUMU", isinmic.getSecStat());
				outBag.put("PARAMETRELER", index, "Borsa", isinmic.getExchCode());
				outBag.put("Borsa", isinmic.getExchCode());

				if (isinmic.getMinOpNumber() != null)
					outBag.put("PARAMETRELER", index, "EnAzIslemAdedi", isinmic.getMinOpNumber().toString());
				if (isinmic.getCommissionState() != null)
					outBag.put("PARAMETRELER", index, "COMMISSION_STATE", isinmic.getCommissionState());
				if (isinmic.getValidity() != null)
					outBag.put("PARAMETRELER", index, "VALIDITY", MKKDateTimeUtil.formatAsMKKDate(isinmic.getValidity()));
				if (isinmic.getInvalidity() != null)
					outBag.put("PARAMETRELER", index, "INVALIDITY", MKKDateTimeUtil.formatAsMKKDate(isinmic.getInvalidity()));

				++index;
			}
			outBag.put("TAHSISLI", StringUtils.defaultString(isin.getSatisSekli()));
			outBag.put("IHRAC_TARIHI", isin.getExportDate() == null ? "" : new MKKDateTime(isin.getExportDate()).toString());
			outBag.put("PROJECT_ID", isin.getProjectId());
			outBag.put("PROJECT_START_DATE", isin.getProjectStartDate());
			if (isin.getMbrIdOid() != null) {

				SP memberSp = new SP();
				memberSp.put("OID", isin.getMbrIdOid());
				memberSp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
				memberSp = ServiceExecuter.execute(memberSp);

				if (memberSp.existsKey("MBR_ID"))
					outBag.put("IhracciUyeKodu", memberSp.getAsString("MBR_ID"));
			}
			else {
				outBag.put("IhracciUyeKodu", "");
			}

		}
		catch (Exception e) {
			handleException(e);
		}
		finally {

		}
		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_TM10AU_GET_FAUND, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_TM10AU_GET_FAUND)
 public static CSBag getFaund(CSBag inBag) throws CSException {
		Session session = null;
		CSBag outBag = new CSBag();
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select yyf.yyfCode, yyf.yyfName from YYFFaund yyf order by yyf.yyfCode ");
			List list = query.list();
			Object[] row = null;
			for (int i = 0; i < list.size(); i++) {
				row = (Object[]) list.get(i);
				outBag.put("LIST_YYF", i, 0, row[0].toString());
				outBag.put("LIST_YYF", i, 1, row[0].toString() + " - " + row[1].toString());
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwCSException("Yabancı Fon Kurucusu combo doldurmada hata alındı.");
		}
		finally {

		}
		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_TM10_GET_GIP_SIP, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_TM10_GET_GIP_SIP)
 public static CSBag getGipSipInfo(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Session session = null;
		String output = "";
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery(
					"select isin from Isin isin, Member m  where isin.mbrIdOid = m.objid and m.mbrId = :mbrIdOid and isin.detClassCode in(:hisse, :haklar)");
			query.setParameter("mbrIdOid", inBag.get("KURUM_KODU").toString());
			query.setParameter("hisse", KSPConstants.SECURITY_CLASS_CODE_HS);
			query.setParameter("haklar", KSPConstants.SECURITY_CLASS_CODE_HAKLAR);
			Iterator iter = query.iterate();
			Isin isin = null;
			while (iter.hasNext()) {
				isin = (Isin) iter.next();
				if (StringUtils.equals(isin.getMarketType(), KSPConstants.SERBEST_ISLEM_PLATFORMU)
						|| StringUtils.equals(isin.getMarketType(), KSPConstants.GELISEN_ISLETMELER_PLATFORMU)
						|| StringUtils.equals(isin.getMarketType(), KSPConstants.HALKA_ARZ_OLUNMUS_ORTAKLIKLAR)) {
					output = isin.getMarketType();
					break;
				}
				HibernateUtil.evict(isin);
			}
			outBag.put("OUTPUT", output);
		}
		catch (Exception e) {
			handleException(e);
		}
		finally {

		}

		return outBag;
	}

	/**
	 * Isın ekleme, ilgili servis çağrılır
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */

	@AuroraService(serviceName = AuroraServiceEnum.MKK_TM10_SAVE_ISIN)
 public static CSBag saveIsin(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		validateNewIsin(inBag);
		
		boolean fromTM12 = inBag.existsBagKey("FROM_TM12");

		SP spMessageRegister = null;
		try {
			// Mesaj kayıt işlemi..
			spMessageRegister = createMessage(inBag, KSPConstants.KIYMET_TANIMLAMA, (fromTM12 ? SecuritiesConstants.PURPOSE_TM12_NEW_ISIN : SecuritiesConstants.PURPOSE_NEW_ISIN));
		}
		catch (Exception e) {
			ExceptionHandler.throwCSException(e);
		}

		// mesajın ms10 a gönderilmesi
		SP spin = new SP();

		// mesajın kaydından dönen bilgilerin kaydedilmesi
		spin.putAll(spMessageRegister);

		if (inBag.getSize("PARAMETRELER") == 0)
			ExceptionHandler.throwCSException("Parametre Bilgileri Girilmelidir.");
		
		if (fromTM12 && StringUtils.equals(inBag.get("KIYMET_SINIFI").toString(),KSPConstants.SECURITY_CLASS_CODE_FON) || StringUtils.equals(inBag.get("KIYMET_SINIFI").toString(),KSPConstants.SECURITY_CLASS_CODE_BORSA_YATIRIM_FONU))
			if (StringUtils.isBlank(inBag.get("LEI").toString()))
				ExceptionHandler.throwCSException("Kıymet türü Fon ve Borsa Yatırım Fonu(BYF) olan kıymetler için LEI kodu bilgisi zorunludur.");

		if(StringUtils.equals(inBag.get("KIYMET_SINIFI").toString(),KSPConstants.SECURITY_CLASS_CODE_VARANT) && StringUtils.isBlank(inBag.get("SPAN_REF").toString()))
			ExceptionHandler.throwCSException("Varantlar için Tertip Onay Tarihi /Referansı zorunludur");
		
		if (StringUtils.isEmpty(inBag.get("VADE_BASLANGIC_TARIHI").toString())
				&& (StringUtils.equals(KSPConstants.SECURITY_CLASS_CODE_VDK, inBag.get("KIYMET_SINIFI").toString())
						|| StringUtils.equals(KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL, inBag.get("KIYMET_SINIFI").toString())))
			ExceptionHandler.throwCSException("Kıymet sınıfı OST veya VDK ise Vade Başlangıç Tarihi zorunludur");
		if (inBag.get("IHR_DOVIZ_KURU").toBigDecimal().compareTo(new BigDecimal("0")) != 0
				&& inBag.get("PARAMETRELER", 0, "DOVIZKODU").toString().equals(KSPConstants.CURR_CODE_TRY)
				&& (StringUtils.equals(inBag.get("KIYMET_SINIFI").toString(), KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL)
						|| StringUtils.equals(inBag.get("KIYMET_SINIFI").toString(), KSPConstants.SECURITY_CLASS_CODE_VDK)))
			ExceptionHandler.throwCSException("Kıymetin döviz kodu TRY ise döviz kuru girilemez.");
		if (StringUtils.isEmpty(inBag.get("SATIS_SEKLI").toString())
				&& (StringUtils.equals(inBag.get("KIYMET_SINIFI").toString(), KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL)
						|| StringUtils.equals(inBag.get("KIYMET_SINIFI").toString(), KSPConstants.SECURITY_CLASS_CODE_VDK)))
			ExceptionHandler.throwCSException("OST, VDK kıymet sınıfları için Satış Şekli girilmesi zorunludur.");
		if (inBag.get("IHR_DOVIZ_KURU").toBigDecimal().compareTo(new BigDecimal("0")) == 0
				&& !inBag.get("PARAMETRELER", 0, "DOVIZKODU").toString().equals(KSPConstants.CURR_CODE_TRY)
				&& (StringUtils.equals(inBag.get("KIYMET_SINIFI").toString(), KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL)
						|| StringUtils.equals(inBag.get("KIYMET_SINIFI").toString(), KSPConstants.SECURITY_CLASS_CODE_VDK)))
			ExceptionHandler.throwCSException("Kıymetin döviz kodu TRY değilse döviz kuru girmek zorunludur.");

		spin.put("IHR_DOVIZ_KURU", inBag.get("IHR_DOVIZ_KURU").toString());
		spin.put("ISIN", inBag.get("ISIN").toString());
		spin.put("CFI", inBag.get("CFI").toString());
		spin.put("LEI", inBag.get("LEI").toString());
		spin.put("KIYMET_TIPI", inBag.get("DETAYSINIFLANDIRMA").toString());
		spin.put("IHRACCI_UYE_KODU", inBag.get("IhracciUyeKodu").toString());
		spin.put("KIYMET_YONETICISI", inBag.get("KIYMETYONETICISI").toString().equals("") ? "" : inBag.get("KIYMETYONETICISI").toString());
		spin.put("KIYMET_ACIKLAMASI", inBag.get("MenkulKiymetTanim").toString());
		spin.put("SATIS_SEKLI", inBag.get("TAHSISLI").toString());
		spin.put("SALE_PLACE", inBag.get("SALE_PLACE").toString());
		spin.put("YYF_CODE", inBag.get("YYF_CODE").toString());
		spin.put("KAYDI_IHRAC", inBag.get("KAYDI_IHRAC").toString().equals("") ? "" : inBag.get("KAYDI_IHRAC").toString());
		spin.put("IHRAC_TARIHI", inBag.get("IHRAC_TARIHI").toString());
		spin.put("KIYMET_SINIFI", inBag.get("KIYMET_SINIFI").toString());
		spin.put("ODEME_TURU", inBag.get("ODEME_TURU").toString());
		spin.put("KUPON_SAYISI", inBag.get("KUPON_SAYISI").toString());
		spin.put("TAKSIT_SAYISI", inBag.get("TAKSIT_SAYISI").toString());
		spin.put("MARKET_TYPE", inBag.get("MARKET_TYPE").toString());
		spin.put("VADE_BASLANGIC_TARIHI", inBag.get("VADE_BASLANGIC_TARIHI").toString());
		spin.put("KURUL_KAYIT_UCRETI", inBag.get("KURUL_KAYIT_UCRETI").toString());
		spin.put("ISIN_NEDEN", inBag.get("ISIN_NEDEN").toString());
		spin.put("SPAN_REF", inBag.get("SPAN_REF").toString());


		if (inBag.get("DETAYSINIFLANDIRMA").toString().charAt(0) == 'F') {

			BigDecimal dolasimPay = null;
			BigDecimal satilabilirPay = null;
			BigDecimal sermaye = null;
			if (inBag.get("SERMAYETURU").toString().equals(SecuritiesConstants.KAYITLI_SERMAYE)) {

				dolasimPay = inBag.get("DOLASIM_PAY_ADEDI").toBigDecimal();
				satilabilirPay = inBag.get("SATILABILIR_PAY_ADEDI").toBigDecimal();
				sermaye = dolasimPay.add(satilabilirPay);

				spin.put("SERMAYE_TIPI", inBag.get("SERMAYETURU").toString());
				spin.put("SERMAYE", sermaye.toString());
				spin.put("SERMAYE_TAVANI", inBag.get("SERMAYETAVANI").toString());
				spin.put("TTSG_NO", inBag.get("KAYITLITTSGNO").toString());
				spin.put("TTSG_DATE", inBag.get("KAYITLITTSGTARIH").toString());
			}
		}
		else {
			if (inBag.get("SERMAYETURU").toString().equals(SecuritiesConstants.KAYITLI_SERMAYE)) {
				spin.put("SERMAYE_TIPI", inBag.get("SERMAYETURU").toString());
				spin.put("SERMAYE", inBag.get("SERMAYE").toString());
				spin.put("SERMAYE_TAVANI", inBag.get("SERMAYETAVANI").toString());
				spin.put("TTSG_NO", inBag.get("KAYITLITTSGNO").toString());
				spin.put("TTSG_DATE", inBag.get("KAYITLITTSGTARIH").toString());
			}
			else {
				spin.put("SERMAYE_TIPI", inBag.get("SERMAYETURU").toString());
				spin.put("SERMAYE", inBag.get("ODENMISSERMAYE").toString());
				spin.put("SERMAYE_TAVANI", "0");
				spin.put("TTSG_NO", inBag.get("ODENMISTTSGNO").toString());
				spin.put("TTSG_DATE", inBag.get("ODENMISTTSGTARIG").toString());
			}
		}

		spin.put("VADESI", inBag.get("VADESI").toString());
		spin.put("IVR_KODU", inBag.get("IVR_KODU").toString());
		spin.put("BAGLI_GRUP", inBag.get("BAGLIGRUP").toString());
		spin.put("REG_VALUE", inBag.get("REG_VALUE").toString());
		spin.put("TERTIP_GRUBU", inBag.get("TERTIP_GRUBU").toString());
		spin.put("ORDER_INDEX", 0);
		
		spin.put("PROJECT_START_DATE", inBag.get("PROJECT_START_DATE").toString());
		spin.put("PROJECT_ID", inBag.get("PROJECT_ID").toString());
		
		spin.setServiceName(MksServiceEnum.SECURITIES_SAVE_ISIN);

		saveIsinMic(inBag, spin);
		try {
			ServiceExecuter.execute(spin);

			makeNotification(spin, ErrorConstants._0000_errorCode, KSPConstants.NOTIFY_SUCCESS_MESSAGE, "1", false);

			createScreenMessage(outBag, " Mesajınız " + spMessageRegister.getAsString("MESSAGE_ID") + " mesaj numarası ile sistemimize kaydedilmiştir."
			        + "\n" + KSPConstants.NOTIFY_SUCCESS_MESSAGE);

		}
		catch (KSPException e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * Isın mic ekleme, ilgili servis çağrılır
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TM10_SAVE_ISIN_MIC, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_TM10_SAVE_ISIN_MIC)
 public static CSBag saveIsinMic(CSBag inBag, SP spin) throws CSException {
		CSBag outBag = new CSBag();

		validateSaveIsinMic(inBag);

		// mesajın ms10 a gönderilmesi

		int orderSize = 0;

		for (int i = 0; i < inBag.getSize("PARAMETRELER"); ++i) {

			try {
				if (inBag.get("PARAMETRELER", i, "COMMISSION_STATE").toString().equals(""))
					ExceptionHandler.throwCSException("Kıymet için Kot Dışı Komisyon durumu seçilmesi zorunludur.");
				if (inBag.get("PARAMETRELER", i, "COMMISSION_STATE").toString().equals("Y") &&
						(inBag.get("PARAMETRELER", i, "VALIDITY").toString().equals("")
								|| !inBag.get("PARAMETRELER", i, "INVALIDITY").toString().equals("")))
					ExceptionHandler.throwCSException(
							"Kot Dışı Komisyon durumu E-Evet olan kıymet için Geçerlilik Tarihi'nin Dolu, Geçerlilik İptal Tarihinin Boş olması zorunludur.");
				if (!inBag.get("PARAMETRELER", i, "VALIDITY").toString().equals("")
						&& !inBag.get("PARAMETRELER", i, "INVALIDITY").toString().equals(""))
					if (MKKDateTimeUtil.isBeforeDate(new MKKDateTime(inBag.get("PARAMETRELER", i, "INVALIDITY").toString()), new MKKDateTime(inBag.get("PARAMETRELER", i, "VALIDITY").toString())))
						ExceptionHandler.throwCSException("Kıymet için Geçerlilik İptal Tarihi, Geçerlilik Tarihi'nden küçük olamaz.");

				spin.put("ISIN", inBag.get("ISIN").toString());
				spin.put("MIC", inBag.get("PARAMETRELER", 0, "MIC").toString());
				spin.put("DOVIZKODU", inBag.get("PARAMETRELER", i, "DOVIZKODU").toString());
				spin.put("Borsa", inBag.get("PARAMETRELER", i, "Borsa").toString());
				spin.put("TakasKodu", inBag.get("PARAMETRELER", i, "TakasKodu").toString());
				spin.put("TakasGrupKodu", inBag.get("PARAMETRELER", i, "TakasGrupKodu").toString());
				spin.put("JOINTDECLARATIONCODE", inBag.get("PARAMETRELER", i, "JOINTDECLARATIONCODE").toString());
				spin.put("YasaklilikDurumu", inBag.get("PARAMETRELER", i, "YasaklilikDurumu").toString());
				spin.put("KIYMETDURUMU", inBag.get("PARAMETRELER", i, "KIYMETDURUMU").toString());
				spin.put("PIYASA", inBag.get("PARAMETRELER", i, "PIYASA").toString());
				spin.put("EnAzIslemAdedi", inBag.get("PARAMETRELER", i, "EnAzIslemAdedi").toString());
				spin.put("COMMISSION_STATE", inBag.get("PARAMETRELER", i, "COMMISSION_STATE").toString());

				if (!("".equals(inBag.get("PARAMETRELER", i, "VALIDITY").toString()))) {
					spin.put("VALIDITY", new MKKDateTime(inBag.get("PARAMETRELER", i, "VALIDITY").toString()).toString());
				}
				else {
					spin.put("VALIDITY", "");
				}
				if (!("".equals(inBag.get("PARAMETRELER", i, "INVALIDITY").toString()))) {
					spin.put("INVALIDITY", new MKKDateTime(inBag.get("PARAMETRELER", i, "INVALIDITY").toString()).toString());
				}
				else {
					spin.put("INVALIDITY", "");
				}
				spin.put("ORDER_INDEX", orderSize++);

				makeNotification(spin, ErrorConstants._0000_errorCode, KSPConstants.NOTIFY_SUCCESS_MESSAGE, "1", false);
			}
			catch (Exception e) {
				handleException(e);
			}
		}

		return outBag;
	}

	/**
	 * Kıymet güncelleme, ilgili servis çağrılır
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 * @throws KSPException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TM10_UPDATE_ISIN)
 public static CSBag updateIsin(CSBag inBag) throws CSException, KSPException {
		CSBag outBag = new CSBag();
		String isin = inBag.get("ISIN").toString();
		validateUpdateIsin(inBag);

		boolean fromTM12 = inBag.existsBagKey("FROM_TM12");

		SP spMessageRegister = null;
		try {
			// Mesaj kayıt işlemi..
			spMessageRegister = createMessage(inBag, KSPConstants.KIYMET_TANIMLAMA, (fromTM12 ? SecuritiesConstants.PURPOSE_TM12_UPDATE_ISIN : SecuritiesConstants.PURPOSE_UPDATE_ISIN));
		}
		catch (Exception e) {
			ExceptionHandler.throwCSException(e);
		}

		// mesajın ms10 a gönderilmesi
		SP spin = new SP();

		// mesajın kaydından dönen bilgilerin kaydedilmesi
		spin.putAll(spMessageRegister);
		
		if (fromTM12 && StringUtils.equals(inBag.get("KIYMET_SINIFI").toString(),KSPConstants.SECURITY_CLASS_CODE_FON) || StringUtils.equals(inBag.get("KIYMET_SINIFI").toString(),KSPConstants.SECURITY_CLASS_CODE_BORSA_YATIRIM_FONU))
			if (StringUtils.isBlank(inBag.get("LEI").toString()))
				ExceptionHandler.throwCSException("Kıymet türü Fon ve Borsa Yatırım Fonu(BYF) olan kıymetler için LEI kodu bilgisi zorunludur.");

		if(StringUtils.equals(inBag.get("KIYMET_SINIFI").toString(),KSPConstants.SECURITY_CLASS_CODE_VARANT) && StringUtils.isBlank(inBag.get("SPAN_REF").toString()))
				ExceptionHandler.throwCSException("Varantlar için Tertip Onay Tarihi /Referansı zorunludur");
		
		if (StringUtils.isEmpty(inBag.get("VADE_BASLANGIC_TARIHI").toString())
		        && (StringUtils.equals(KSPConstants.SECURITY_CLASS_CODE_VDK, inBag.get("KIYMET_SINIFI").toString())
		                || StringUtils.equals(KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL, inBag.get("KIYMET_SINIFI").toString())))
			ExceptionHandler.throwCSException("Kıymet sınıfı OST veya VDK ise Vade Başlangıç Tarihi zorunludur");
		if (inBag.get("IHR_DOVIZ_KURU").toBigDecimal().compareTo(new BigDecimal("0")) != 0
		        && inBag.get("PARAMETRELER", 0, "DOVIZKODU").toString().equals(KSPConstants.CURR_CODE_TRY)
		        && (StringUtils.equals(KSPConstants.SECURITY_CLASS_CODE_VDK, inBag.get("KIYMET_SINIFI").toString())
		                || StringUtils.equals(KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL, inBag.get("KIYMET_SINIFI").toString())))
			ExceptionHandler.throwCSException("Kıymetin döviz kodu TRY ise döviz kuru girilemez.");
		if (inBag.get("IHR_DOVIZ_KURU").toBigDecimal().compareTo(new BigDecimal("0")) == 0
		        && !inBag.get("PARAMETRELER", 0, "DOVIZKODU").toString().equals(KSPConstants.CURR_CODE_TRY)
				&& (StringUtils.equals(KSPConstants.SECURITY_CLASS_CODE_VDK, inBag.get("KIYMET_SINIFI").toString())
						|| StringUtils.equals(KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL, inBag.get("KIYMET_SINIFI").toString())))
			ExceptionHandler.throwCSException("Kıymetin döviz kodu TRY değilse döviz kuru girmek zorunludur.");

		spin.put("IHR_DOVIZ_KURU", inBag.get("IHR_DOVIZ_KURU").toString());
		spin.put("ISIN", isin);
		spin.put("CFI", inBag.get("CFI").toString());
		spin.put("LEI", inBag.get("LEI").toString());
		spin.put("VADESI", inBag.get("VADESI").toString());
		spin.put("KIYMET_TIPI", inBag.get("DETAYSINIFLANDIRMA").toString());
		spin.put("KIYMET_SINIFI", inBag.get("KIYMET_SINIFI").toString());
		spin.put("IHRACCI_UYE_KODU", inBag.get("IhracciUyeKodu").toString());
		spin.put("KIYMET_YONETICISI", inBag.get("KIYMETYONETICISI").toString().equals("") ? "" : inBag.get("KIYMETYONETICISI").toString());
		spin.put("KIYMET_ACIKLAMASI", inBag.get("MenkulKiymetTanim").toString());
		spin.put("SATIS_SEKLI", inBag.get("TAHSISLI").toString());
		spin.put("YYF_CODE", inBag.get("YYF_CODE").toString());
		spin.put("SALE_PLACE", inBag.get("SALE_PLACE").toString());
		spin.put("KAYDI_IHRAC", inBag.get("KAYDI_IHRAC").toString());
		spin.put("IHRAC_TARIHI", inBag.get("IHRAC_TARIHI").toString());
		spin.put("ODEME_TURU", inBag.get("ODEME_TURU").toString());
		spin.put("KUPON_SAYISI", inBag.get("KUPON_SAYISI").toString());
		spin.put("TAKSIT_SAYISI", inBag.get("TAKSIT_SAYISI").toString());
		spin.put("MARKET_TYPE", inBag.get("MARKET_TYPE").toString());
		spin.put("VADE_BASLANGIC_TARIHI", inBag.get("VADE_BASLANGIC_TARIHI").toString());
		spin.put("KURUL_KAYIT_UCRETI", inBag.get("KURUL_KAYIT_UCRETI").toString());
		spin.put("ISIN_NEDEN", inBag.get("ISIN_NEDEN").toString());
		spin.put("SPAN_REF", inBag.get("SPAN_REF").toString());



		for (int i = 0; i < inBag.getSize("PARAMETRELER"); ++i) {
			spin.put("TakasKodu", inBag.get("PARAMETRELER", i, "TakasKodu").toString());
		}
		if (inBag.get("SERMAYETURU").toString().equals(SecuritiesConstants.KAYITLI_SERMAYE)) {
			spin.put("SERMAYE_TIPI", inBag.get("SERMAYETURU").toString());
			spin.put("SERMAYE", inBag.get("SERMAYETAVANI").toString());
			spin.put("SERMAYE_TAVANI", inBag.get("SERMAYETAV").toString());
			spin.put("TTSG_NO", inBag.get("KAYITLITTSGNO").toString());
			spin.put("TTSG_DATE", inBag.get("KAYITLITTSGTARIH").toString());
			MkkLogger.log(MkkLevel.INFO, "TM10AU FON_KAYITLI_SERMAYE:" + inBag.get("SERMAYETAVANI").toString());
		}
		else if (inBag.get("SERMAYETURU").toString().equals(SecuritiesConstants.ESAS)) {
			spin.put("SERMAYE_TIPI", inBag.get("SERMAYETURU").toString());
			spin.put("SERMAYE", inBag.get("ODENMISSERMAYE").toString());
			spin.put("SERMAYE_TAVANI", "0");
			spin.put("TTSG_NO", inBag.get("ODENMISTTSGNO").toString());
			spin.put("TTSG_DATE", inBag.get("ODENMISTTSGTARIG").toString());
			MkkLogger.log(MkkLevel.INFO, "TM10AU FON_SERMAYE:" + inBag.get("ODENMISSERMAYE").toString());
		}
		else {
			Isin i = SecuritiesUtil._getIsin(isin, "");
			spin.put("SERMAYE_TIPI", null != i.getSermayeTuru() ? i.getSermayeTuru() : "");
			spin.put("SERMAYE", inBag.get("SERMAYETAVANI").toString());
			spin.put("SERMAYE_TAVANI", inBag.get("SERMAYETAV").toString());
			spin.put("TTSG_NO", inBag.get("KAYITLITTSGNO").toString());
			spin.put("TTSG_DATE", inBag.get("KAYITLITTSGTARIH").toString());
			MkkLogger.log(MkkLevel.INFO,
					"TM10AU KAYITLI_SERMAYE:" + inBag.get("SERMAYETAVANI").toString() + "SERMAYE_TURU : " + inBag.get("SERMAYE_TURU").toString() + "SERMAYE_TIPI:" + spin.getAsString("SERMAYE_TIPI"));
		}
		spin.put("ALOMKK", inBag.get("AloMKKNo").toString());
		spin.put("IVR_KODU", inBag.get("IVR_KODU").toString());
		spin.put("BAGLI_GRUP", inBag.get("BAGLIGRUP").toString());
		spin.put("ORDER_INDEX", 0);
		spin.put("REG_VALUE", inBag.get("REG_VALUE").toString());
		spin.put("TERTIP_GRUBU", inBag.get("TERTIP_GRUBU").toString());
		
		spin.put("PROJECT_START_DATE", inBag.get("PROJECT_START_DATE").toString());
		spin.put("PROJECT_ID", inBag.get("PROJECT_ID").toString());
		
		spin.setServiceName(MksServiceEnum.SECURITIES_UPDATE_ISIN);
		updateIsinMic(inBag, spin);
		try {
			ServiceExecuter.execute(spin);

			makeNotification(spin, ErrorConstants._0000_errorCode, KSPConstants.NOTIFY_SUCCESS_MESSAGE, "1", false);

			createScreenMessage(outBag,
					" Mesajınız " + spMessageRegister.getAsString("MESSAGE_ID") + " mesaj numarası ile sistemimize kaydedilmiştir." + "\n");

		}
		catch (Exception e) {

			handleException(e);
		}

		return outBag;
	}

	/**
	 * Isin mic güncelleme, ilgili servis çağrılır
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TM10_UPDATE_ISIN_MIC, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_TM10_UPDATE_ISIN_MIC)
 public static CSBag updateIsinMic(CSBag inBag, SP spin) throws CSException {
		CSBag outBag = new CSBag();

		validateUpdateIsinMic(inBag);

		int orderSize = 0;

		for (int i = 0; i < inBag.getSize("PARAMETRELER"); ++i) {
			try {
				IsinsMic isinmic = SecuritiesUtil._getDefinedOBj(inBag.get("ISIN").toString(), "");

				if (inBag.get("PARAMETRELER", i, "COMMISSION_STATE").toString().equals(""))
					ExceptionHandler.throwCSException("Kıymet için Kot Dışı Komisyon durumu seçilmesi zorunludur.");
				if (inBag.get("PARAMETRELER", i, "COMMISSION_STATE").toString().equals("Y") &&
						(inBag.get("PARAMETRELER", i, "VALIDITY").toString().equals("")
								|| !inBag.get("PARAMETRELER", i, "INVALIDITY").toString().equals("")))
					ExceptionHandler.throwCSException(
							"Kot Dışı Komisyon durumu H-Hayır'dan E-Evet'e dönüştürülecek kıymet için Geçerlilik Tarihi'nin Dolu, Geçerlilik İptal Tarihinin Boş olması zorunludur.");
				if (isinmic.getCommissionState().equals("Y") && inBag.get("PARAMETRELER", i, "COMMISSION_STATE").toString().equals("N") &&
						(inBag.get("PARAMETRELER", i, "VALIDITY").toString().equals("")
								|| inBag.get("PARAMETRELER", i, "INVALIDITY").toString().equals("")))
					ExceptionHandler.throwCSException(
							"Kot Dışı Komisyon durumu E-Evet'den H-Hayır'a ddönüştürülecek kıymet için Geçerlilik ve Geçerlilik İptal Tarihi Girilmesi zorunludur.");
				if (!inBag.get("PARAMETRELER", i, "VALIDITY").toString().equals("")
						&& !inBag.get("PARAMETRELER", i, "INVALIDITY").toString().equals(""))
					if (MKKDateTimeUtil.isBeforeDate(new MKKDateTime(inBag.get("PARAMETRELER", i, "INVALIDITY").toString()), new MKKDateTime(inBag.get("PARAMETRELER", i, "VALIDITY").toString())))
						ExceptionHandler.throwCSException("Kıymet için Geçerlilik İptal Tarihi, Geçerlilik Tarihi'nden küçük olamaz.");

				spin.put("ISIN", inBag.get("ISIN").toString());
				spin.put("DOVIZKODU", inBag.get("PARAMETRELER", i, "DOVIZKODU").toString());
				spin.put("Borsa", inBag.get("PARAMETRELER", i, "Borsa").toString());
				spin.put("TakasKodu", inBag.get("PARAMETRELER", i, "TakasKodu").toString());
				spin.put("TakasGrupKodu", inBag.get("PARAMETRELER", i, "TakasGrupKodu").toString());
				spin.put("JOINTDECLARATIONCODE", inBag.get("PARAMETRELER", i, "JOINTDECLARATIONCODE").toString());
				spin.put("MIC", inBag.get("PARAMETRELER", i, "MIC").toString());
				spin.put("YasaklilikDurumu", inBag.get("PARAMETRELER", i, "YasaklilikDurumu").toString());
				spin.put("KIYMETDURUMU", inBag.get("PARAMETRELER", i, "KIYMETDURUMU").toString());
				spin.put("PIYASA", inBag.get("PARAMETRELER", i, "PIYASA").toString());
				spin.put("EnAzIslemAdedi", inBag.get("PARAMETRELER", i, "EnAzIslemAdedi").toString());
				spin.put("COMMISSION_STATE", inBag.get("PARAMETRELER", i, "COMMISSION_STATE").toString());
				spin.put("VALIDITY", inBag.get("PARAMETRELER", i, "VALIDITY").toString());
				spin.put("INVALIDITY", inBag.get("PARAMETRELER", i, "INVALIDITY").toString());
				spin.put("DETAYSINIFLANDIRMA", inBag.get("DETAYSINIFLANDIRMA").toString());
				spin.put("BagliDetaySiniflandirma", inBag.get("BagliDetaySiniflandirma").toString());
				spin.put("ODEME_TURU", inBag.get("ODEME_TURU").toString());
				spin.put("KUPON_SAYISI", inBag.get("KUPON_SAYISI").toString());
				spin.put("TAKSIT_SAYISI", inBag.get("TAKSIT_SAYISI").toString());
				spin.put("MARKET_TYPE", inBag.get("MARKET_TYPE").toString());
				spin.put("ORDER_INDEX", orderSize);

				++orderSize;

				makeNotification(spin, ErrorConstants._0000_errorCode, KSPConstants.NOTIFY_SUCCESS_MESSAGE, "1", false);
			}
			catch (KSPException e) {
				ExceptionHandler.throwCSException("ISIN MIC güncellemesi başarılmadı." + "\n" + "Tanımlanmada " + e.getCode() + " hatası alındı."
						+ "\n" + "Hatanın nedeni: " + e.getMessage());
			}

		}
		return outBag;
	}

	/**
	 * kıymet silme işlemi, ilgili sevis çağrılır
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TM10_DELETE_ISIN)
 public static CSBag deleteIsin(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		boolean fromTM12 = inBag.existsBagKey("FROM_TM12");

		SP spMessageRegister = null;
		try {
			// Mesaj kayıt işlemi..
			spMessageRegister = createMessage(inBag, KSPConstants.KIYMET_TANIMLAMA, (fromTM12 ? SecuritiesConstants.PURPOSE_TM12_DELETE_ISIN : SecuritiesConstants.PURPOSE_DELETE_ISIN));
		}
		catch (Exception e) {
			ExceptionHandler.throwCSException(e);
		}

		// mesajın ms10 a gönderilmesi
		SP spin = new SP();

		// mesajın kaydından dönen bilgilerin kaydedilmesi
		spin.putAll(spMessageRegister);

		// mesajın işlenmesi
		spin.setServiceName(MksServiceEnum.SECURITIES_DELETE_ISIN);
		spin.put("ISIN", inBag.get("ISIN").toString());
		spin.put("DETAYSINIFLANDIRMA", inBag.get("DETAYSINIFLANDIRMA").toString());
		deleteIsinMic(inBag, spin);
		try {
			ServiceExecuter.execute(spin);

			makeNotification(spin, ErrorConstants._0000_errorCode, KSPConstants.NOTIFY_SUCCESS_MESSAGE, "1", false);

			createScreenMessage(outBag,
					" Mesajınız " + spMessageRegister.getAsString("MESSAGE_ID") + " mesaj numarası ile sistemimize kaydedilmiştir." + "\n");

		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * İsin mic silme, ilgili servis çağrılır
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TM10_DELETE_ISIN_MIC)
 public static CSBag deleteIsinMic(CSBag inBag, SP spin) throws CSException {
		CSBag outBag = new CSBag();

		validateDeleteIsinMic(inBag);

		boolean fromTM12 = inBag.existsBagKey("FROM_TM12");

		SP spMessageRegister = null;
		String messageId = "";
		try {
			// Mesaj kayıt işlemi..
			spMessageRegister = createMessage(inBag, KSPConstants.KIYMET_TANIMLAMA, (fromTM12 ? SecuritiesConstants.PURPOSE_TM12_DELETE_MIC_ISIN : SecuritiesConstants.PURPOSE_DELETE_MIC_ISIN));
			messageId = spMessageRegister.getAsString("MESSAGE_ID");
		}
		catch (Exception e) {
			ExceptionHandler.throwCSException(e);
		}

		// mesajın kaydından dönen bilgilerin kaydedilmesi
		spin.putAll(spMessageRegister);

		String msg = "";
		int orderSize = 0;

		// mesajın işlenmesi
		for (int i = 0; i < inBag.getSize("PARAMETRELER"); ++i) {

			spin.put("ISIN", inBag.get("ISIN").toString());
			spin.put("DETAYSINIFLANDIRMA", inBag.get("DETAYSINIFLANDIRMA").toString());
			spin.put("TAKASKODU", inBag.get("PARAMETRELER", i, "TakasKodu").toString());
			spin.put("MIC", inBag.get("PARAMETRELER", i, "MIC").toString());
			spin.put("ORDER_INDEX", orderSize);
			try {
				makeNotification(spin, ErrorConstants._0000_errorCode, KSPConstants.NOTIFY_SUCCESS_MESSAGE, "1", false);
			}
			catch (Exception e) {
				handleException(e);
			}

			++orderSize;
		}

		if (msg.length() == 0) {
			if (orderSize > 0) {
				createScreenMessage(outBag, " Mesajınız " + messageId + " mesaj numarası ile sistemimize kaydedilmiştir." + "\n");
			}
		}
		else {
			createScreenMessage(outBag, " Mesajınız " + messageId + " mesaj numarası ile sistemimize kaydedilmiştir." + "\n" + msg);
		}

		return outBag;
	}

	/**
	 * isin mic silme ekran kotrolleri yapılır
	 * 
	 * @param inBag
	 * @throws CSException
	 */
	protected static void validateDeleteIsinMic(CSBag inBag) throws CSException {
		try {
			if (!inBag.existsBagKey("PARAMETRELER")) {
				ExceptionHandler.throwCSException("MIC bilgilerini giriniz.");
			}

			if (inBag.get("ISIN") == null || inBag.get("ISIN").toString().equals("")) {
				ExceptionHandler.throwCSException("ISIN bilgisi dolu olmalıdır.");
			}
			else if (inBag.get("ISIN").toString().length() != 12) {
				ExceptionHandler.throwCSException("isin kodu 12 karekter olmalıdır");
			}

			Isin isin = SecuritiesUtil._getIsin(inBag.get("ISIN").toString(), "");
			if (isin == null)
				ExceptionHandler.throwCSException("Tanımsız ISIN kodu");

			for (int i = 0; i < inBag.getSize("PARAMETRELER"); ++i) {

				if (inBag.get("PARAMETRELER", i, "MIC") == null || inBag.get("PARAMETRELER", i, "MIC").toString().equals("")) {
					ExceptionHandler.throwCSException("MIC bilgisi dolu olmalıdır.");
				}
				else if (inBag.get("PARAMETRELER", i, "MIC").toString().length() != 4) {
					ExceptionHandler.throwCSException("MIC kodu 4 karekter olmalıdır");
				}
				else if (SecuritiesUtil._getDefinedMic(inBag.get("PARAMETRELER", i, "MIC").toString()) == null)
					ExceptionHandler.throwCSException("Tanımsız MIC kodu");

			}
		}
		catch (Exception e) {
			handleException(e);
		}

	}

	/**
	 * İhraçcı Satılabilir Paylar Havuzu nun bakiyesini döndürür..
	 * 
	 * @param isin
	 * @param memberOid
	 * @return
	 * @throws CSException
	 */
	public static BigDecimal getPoolBalance(String isin, String memberOid) throws CSException {
		BigDecimal issuerMemberAccountBalance = new BigDecimal(0);
		try {

			/**
			 * Emir tipi yeni giriş ise ihraçcı havuz hesabının bakiyesi, eğer emir tipi iptal ise iptal edilmek istenen yatırımcının hesabındaki bakiye görüntülenecek.
			 */

			// İhraçcı üye İhraçcı Havuz hesabı
			/**
			 * ACCOUNT_GET_MBRACC_BY_CLASS input : (MEMBER_ID,MEMBER_OID), ACC_CLASS output : ACC_OID Üyenin verilen sınıftaki hesabını döner
			 */
			SP issuerMemberAccountSP = new SP();
			SP issuerMemberAccountSPOut = null;
			issuerMemberAccountSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MBRACC_BY_CLASS);
			issuerMemberAccountSP.put("MEMBER_OID", memberOid);
			issuerMemberAccountSP.put("ACC_CLASS", KSPConstants.IHRACCI_STLBLR_PYLR_HSB);

			issuerMemberAccountSPOut = ServiceExecuter.execute(issuerMemberAccountSP);
			if (issuerMemberAccountSPOut.isEmpty()) {
				ExceptionHandler.throwCSException(" İhraçcı Satılabilir Paylar havuz hesabı bulunmadı.");
			}

			issuerMemberAccountSP.putAll(issuerMemberAccountSPOut);

			// İhraçcı üye İhraçcı Havuz hesabı bakiyesi

			/**
			 * # INSTRUCTION_GET_ACCOUNT_BALANCES # # inputs: ACCOUNT_OID # or ACCOUNT_OID, SUBACCOUNT_OID # outputs: BALANCE_COUNT # # BALANCE, (i), OID # BALANCE, (i), ADD_DEF_CODE_OID # BALANCE,
			 * (i), ACCOUNT_OID # BALANCE, (i), SUBACCOUNT_OID # BALANCE, (i), ISIN_MIC_OID # BALANCE, (i), BALANCE
			 */
			SP issuerMemberBalanceSP = new SP();
			SP issuerMemberBalanceSPOut = null;
			issuerMemberBalanceSP.setServiceName(MksServiceEnum.INSTRUCTION_GET_BALANCE);
			issuerMemberBalanceSP.put("ACCOUNT_OID", issuerMemberAccountSP.getAsString("ACC_OID"));
			issuerMemberBalanceSP.put("GET_ALL_BALANCES", "");

			issuerMemberBalanceSPOut = ServiceExecuter.execute(issuerMemberBalanceSP);
			if (issuerMemberBalanceSPOut.isEmpty()) {
				ExceptionHandler.throwCSException(" İhraçcı üye havuz hesabından bakiye bilgisi bulunamadı.");
			}

			issuerMemberBalanceSP.putAll(issuerMemberBalanceSPOut);

			int size = ServiceExecuter.execute(new SP().setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC).put("ISIN", isin))
					.getSize("ISIN_MIC");

			for (int i = 0; i < size; i++) {
				for (int j = 0; j < issuerMemberBalanceSP.getSize("BALANCE"); j++) {
					if (issuerMemberBalanceSP.getAsString("BALANCE", j, "ISIN_MIC_OID")
							.equals(ServiceExecuter.execute(new SP().setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC).put("ISIN", isin))
									.getAsString("ISIN_MIC", i, "ISIN_MIC_OID"))) {
						issuerMemberAccountBalance = issuerMemberAccountBalance
								.add(new BigDecimal(issuerMemberBalanceSP.getAsString("BALANCE", j, "BALANCE")));
					}
				}

			}
		}
		catch (Exception e) {
			handleException(e);
		}
		return issuerMemberAccountBalance;
	}

	/**
	 * Kıymet ekleme ekran kontrolleri yapılır
	 * 
	 * @param inBag
	 * @throws CSException
	 */
	private static void validateNewIsin(CSBag inBag) throws CSException {

		try {
			boolean fromTM12 = inBag.existsBagKey("FROM_TM12");
			
			if (inBag.get("ISIN") == null || inBag.get("ISIN").toString().equals("")) {
				ExceptionHandler.throwCSException("ISIN bilgisi dolu olmalıdır.");
			}
			else if (inBag.get("ISIN").toString().length() != 12) {
				ExceptionHandler.throwCSException("isin kodu 12 karekter olmalıdır");
			}

			String isinLastChar = inBag.get("ISIN").toString().substring(inBag.get("ISIN").toString().length() - 1,
					inBag.get("ISIN").toString().length());

			if (!(isinLastChar.equals("0")
					|| isinLastChar.equals("1")
					|| isinLastChar.equals("2")
					|| isinLastChar.equals("3")
					|| isinLastChar.equals("4")
					|| isinLastChar.equals("5")
					|| isinLastChar.equals("6")
					|| isinLastChar.equals("7")
					|| isinLastChar.equals("8")
					|| isinLastChar.equals("9"))) {
				ExceptionHandler.throwCSException("Tanımlanmak istenen ISIN'ının son karakteri nümerik olmalıdır");
			}

			Isin isinOld = SecuritiesUtil._getIsin(inBag.get("ISIN").toString(), "");
			if (!(isinOld == null))
				ExceptionHandler.throwCSException("Daha önceden tanımlanmış bir ISIN tanımlanamaz");

			String isin = inBag.get("ISIN").toString();
			if (isin.length() != 12) {
				ExceptionHandler.throwCSException("isin uzunluğu 12 karekter olmalıdır.");
			}
			else if (isin.charAt(0) == '0' || isin.charAt(0) == '1'
					|| isin.charAt(0) == '2' || isin.charAt(0) == '3'
					|| isin.charAt(0) == '4' || isin.charAt(0) == '5'
					|| isin.charAt(0) == '6' || isin.charAt(0) == '7'
					|| isin.charAt(0) == '8' || isin.charAt(0) == '9') {
				ExceptionHandler.throwCSException(
						"isin kodunun ilk 2 karekteri numerik olamaz");

			}
			else if (isin.charAt(1) == '0' || isin.charAt(1) == '1'
					|| isin.charAt(1) == '2' || isin.charAt(1) == '3'
					|| isin.charAt(1) == '4' || isin.charAt(1) == '5'
					|| isin.charAt(1) == '6' || isin.charAt(1) == '7'
					|| isin.charAt(1) == '8' || isin.charAt(1) == '9') {
				ExceptionHandler.throwCSException(
						"isin kodunun ilk 2 karekteri numerik olamaz");

			}
			else if (!(isin.charAt(11) == '0') && !(isin.charAt(11) == '1')
					&& !(isin.charAt(11) == '2') && !(isin.charAt(11) == '3')
					&& !(isin.charAt(11) == '4') && !(isin.charAt(11) == '5')
					&& !(isin.charAt(11) == '6') && !(isin.charAt(11) == '7')
					&& !(isin.charAt(11) == '8') && !(isin.charAt(11) == '9')) {
				ExceptionHandler.throwCSException(
						"isin kodunun son karekteri numerik olmalıdır");

			}

			SecuritiesUtil.isinControl(inBag.get("ISIN").toString());

			if (inBag.get("CFI") == null || inBag.get("CFI").toString().equals("")) {
				ExceptionHandler.throwCSException("CFI bilgisi dolu olmalıdır");
			}
			if (inBag.get("REG_VALUE") == null || inBag.get("REG_VALUE").toString().equals("")) {
				ExceptionHandler.throwCSException("Kaydi Değer bilgisi dolu olmalıdır");
			}
			if (new BigDecimal(inBag.get("REG_VALUE").toString()).compareTo(new BigDecimal(0)) == 0) {
				ExceptionHandler.throwCSException("Kaydi Değer bilgisi sıfırdan büyük olmalıdır");
			}
			if (inBag.get("DETAYSINIFLANDIRMA") == null || inBag.get("DETAYSINIFLANDIRMA").toString().equals("")) {
				ExceptionHandler.throwCSException("Kıymet Tipi bilgisi dolu olmalıdır");
			}
			if (!SecuritiesUtil.isSecurityTypeDefined(inBag.get("DETAYSINIFLANDIRMA").toString())) {
				throw new CSException(1, "Kıymet türü tanımlı değil.");
			}
			
			List<String> secTypeForKF = Arrays.stream(CacheUtil.getGeneralParamByKeyCode("TM10_SEC_TYPE_FOR_KF").getKeyValue().split(",")).map(String::trim).collect(Collectors.toList());

			if (inBag.get("SATIS_SEKLI").toString().equals("K") && !secTypeForKF.contains(inBag.get("DETAYSINIFLANDIRMA").toString()))
				ExceptionHandler.throwCSException("Satış şekli kitle fonlaması ise belirlenen kıymet türü seçilmelidir.");
			
			// VARANT kıymetler için CFI kontrolü yapılmayacak...
			// VDK Kıymetleri için de CFI kontrolü yapılmayacak...
			String secClassCode = SecuritiesUtil.getSecClass(new SP()
					.put("SEC_TYPE_CODE", inBag.get("DETAYSINIFLANDIRMA").toString()))
					.getAsString("SEC_CLASS_CODE");

			if (inBag.get("IhracciUyeKodu") == null || inBag.get("IhracciUyeKodu").toString().equals("")) {
				ExceptionHandler.throwCSException("Kurum Kodu bilgisi dolu olmalıdır");
			}
			else if ((inBag.get("MenkulKiymetTanim") == null || inBag.get("MenkulKiymetTanim").toString().trim().equals(""))
					&& (!(inBag.get("KIYMET_SINIFI").toString().trim().equals(KSPConstants.SECURITY_CLASS_CODE_DIBS)
							|| inBag.get("KIYMET_SINIFI").toString().trim().equals(KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL)))) {
				ExceptionHandler.throwCSException("Menkul Kıymet Tanım alanına bilgi girişi zorunludur");
			}
			else if ((inBag.get("MenkulKiymetTanim").toString().length() < 3)
					&& (!(inBag.get("KIYMET_SINIFI").toString().trim().equals(KSPConstants.SECURITY_CLASS_CODE_DIBS)
							|| inBag.get("KIYMET_SINIFI").toString().trim().equals(KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL)))) {
				ExceptionHandler.throwCSException("Menkul Kıymet Tanım alanı en az 3 karakter olmalıdır");
			}
			else if (inBag.get("IVR_KODU") == null || inBag.get("IVR_KODU").toString().equals("")) {
				ExceptionHandler.throwCSException("IVR Tanımı bilgisi dolu olmalıdır");
			}
			else if (inBag.get("KAYITLITTSGNO") == null) {
				ExceptionHandler.throwCSException("Türk Ticaret Sicil Gazete No bilgisi dolu olmalıdır");
			}
			else if (inBag.get("KAYITLITTSGTARIH") == null) {
				ExceptionHandler.throwCSException("Türk Ticaret Sicil Gazete Tarih bilgisi dolu olmalıdır");
			}

			if (SecuritiesConstants.SECURITY_TYPE_OSF.equals(inBag.get("DETAYSINIFLANDIRMA").toString())
					|| SecuritiesConstants.SECURITY_TYPE_PSB.equals(inBag.get("DETAYSINIFLANDIRMA").toString())
					|| KSPConstants.SECURITY_CLASS_CODE_VDK.equals(inBag.get("DETAYSINIFLANDIRMA").toString())
					|| SecuritiesConstants.SECURITY_TYPE_OBB.equals(inBag.get("DETAYSINIFLANDIRMA").toString())
					|| SecuritiesConstants.SECURITY_TYPE_KFT.equals(inBag.get("DETAYSINIFLANDIRMA").toString())
					|| SecuritiesConstants.SECURITY_TYPE_KFB.equals(inBag.get("DETAYSINIFLANDIRMA").toString())
					|| SecuritiesConstants.SECURITY_TYPE_DBA.equals(inBag.get("DETAYSINIFLANDIRMA").toString())) {
				if (StringUtils.isEmpty(inBag.get("VADESI").toString())) {
					ExceptionHandler.throwCSException("Kıymet Türü OBB, PSB, OSF, VDK, KFT, KFB veya DBA ise vadesi dolu olmalıdır!");
				}
			}

			if(fromTM12) {
				String ihracciUyeKodu = inBag.get("IhracciUyeKodu").toString();
				String[] members = CacheUtil.getGeneralParamValue(SecuritiesConstants.GENERAL_PARAM_TM66_MEMBER_LIST, "TRAKBNK,TRISMEN").split(KSPConstants.GENERAL_PARAM_DELIMITER);
				List<String> memberList = Arrays.asList(members);
				String userType = CSSession.getSession().getSessionParameter(KSPConstants.CS_SESSION_PARAM_KEY_CORE_USER_TYPE).toString();
				if((!userType.equals(KSPConstants.MKK_KULLANICISI)) && 
						(secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_VDK) || secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL)) && 
						(!memberList.contains(ihracciUyeKodu))) {
					ExceptionHandler.throwCSException("OST ve VDK kıymet sınıfları için yetkiniz yoktur.");
				}
			}
			
			if (!(secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_VDK) ||
					secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL) ||
					secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_VARANT) ||
					secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_DIBS))) {
				if (inBag.get("SERMAYETURU") == null || inBag.get("SERMAYETURU").toString().equals(""))
					ExceptionHandler.throwCSException("Sermaye Türü bilgisi dolu olmalıdır");
				if (!secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_EUS) && (inBag.get("SERMAYETURU").toString().equals(SecuritiesConstants.KAYITLI_SERMAYE))) {
					if (StringUtils.isEmpty(inBag.get("SERMAYE").toString()) || inBag.get("SERMAYE").toString().equals("0.000")) {
						if (!(inBag.get("DETAYSINIFLANDIRMA").toString().equals("HK") || inBag.get("DETAYSINIFLANDIRMA").toString().charAt(0) == 'F'
								|| inBag.get("DETAYSINIFLANDIRMA").toString().equals("HS")
								|| inBag.get("KIYMET_SINIFI").toString().equals(KSPConstants.SECURITY_CLASS_CODE_DIBS)
								|| inBag.get("KIYMET_SINIFI").toString().equals(KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL)
								|| inBag.get("KIYMET_SINIFI").toString().equals(KSPConstants.SECURITY_CLASS_CODE_VDK))) {
							ExceptionHandler.throwCSException("Sermaye bilgisi dolu olmalıdır");
						}

					}

				}
				else {
					if (!secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_EUS)
							&& (StringUtils.isEmpty(inBag.get("ODENMISSERMAYE").toString()) || inBag.get("ODENMISSERMAYE").toString().equals("0.000")))
						if (!(inBag.get("DETAYSINIFLANDIRMA").toString().equals("HK") || inBag.get("DETAYSINIFLANDIRMA").toString().charAt(0) == 'F'
								|| inBag.get("DETAYSINIFLANDIRMA").toString().equals("HS")
								|| inBag.get("KIYMET_SINIFI").toString().equals(KSPConstants.SECURITY_CLASS_CODE_DIBS)
								|| inBag.get("KIYMET_SINIFI").toString().equals(KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL)								
								|| inBag.get("KIYMET_SINIFI").toString().equals(KSPConstants.SECURITY_CLASS_CODE_VDK))) {
							ExceptionHandler.throwCSException("Ödenmiş Sermaye bilgisi dolu olmalıdır");
						}
				}
			}

			if (inBag.existsBagKey("DETAYSINIFLANDIRMA")) {
				// Kıymet türü FON ise Kayıtlı sermaye zorunlu
				if (inBag.get("DETAYSINIFLANDIRMA").toString().charAt(0) == 'F') {
					if (!inBag.get("SERMAYETURU").toString().equals(SecuritiesConstants.KAYITLI_SERMAYE)) {
						ExceptionHandler.throwCSException("Kıymet türü FON seçildiği halde sermaye türü Kayıtlı Sermaye seçilmemiş.");
					}
				}
			}
			else {
				ExceptionHandler.throwCSException("Kıymet türü bilgisi alınamadı.");
			}

			if (!(inBag.get("DETAYSINIFLANDIRMA").toString().charAt(0) == 'F')
					&& !(inBag.get("DETAYSINIFLANDIRMA").toString().equals("HK"))) {

				if (inBag.get("SERMAYETURU").toString().equals(SecuritiesConstants.KAYITLI_SERMAYE)) {
					if (inBag.get("SERMAYETAVANI").toString().equals("")) {
						ExceptionHandler.throwCSException(
								"Kıymet türü FON yada HAKLAR dışında iken Kayıtlı Sermaye seçildiği durumda Sermaye tavanı bilgisi girilmelidir.");
					}
				}
				else {
					if (inBag.get("ODENMISSERMAYE").toString().equals("") && !inBag.get("KIYMET_SINIFI").toString().equals(KSPConstants.SECURITY_CLASS_CODE_VARANT)) {
						ExceptionHandler.throwCSException(
								"Kıymet türü FON yada HAKLAR dışında iken Esas Sermaye seçildiği durumda Ödenmiş Sermaye bilgisi girilmelidir.");
					}
				}
			}

			// Sermaye Türü Kayıtlı ise
			if (inBag.get("KAYITLITTSGTARIH").toString().length() == 8) {
				// "Türk Ticaret Sicil Gazetesi kayıt tarihi güncel tarihten
				// küçük olmalıdır. T082
				if (!MKKDateTimeUtil.isBeforeDate(new MKKDateTime(inBag.get("KAYITLITTSGTARIH").toString()), new MKKDateTime(true)))
					ExceptionHandler.throwCSException("Türk Ticaret Sicil Gazetesi kayıt tarihi güncel tarihten küçük olmalıdır.");
			}
			// Sermaye Türü Esas ise
			if (inBag.get("ODENMISTTSGTARIG").toString().length() == 8) {
				// "Türk Ticaret Sicil Gazetesi kayıt tarihi güncel tarihten
				// küçük olmalıdır. T082
				if (!MKKDateTimeUtil.isBeforeDate(new MKKDateTime(inBag.get("ODENMISTTSGTARIG").toString()), new MKKDateTime(true)))
					ExceptionHandler.throwCSException("Türk Ticaret Sicil Gazetesi kayıt tarihi güncel tarihten küçük olmalıdır.");
			}

			for (int k = 0; k < inBag.getSize("PARAMETRELER"); k++) {

				if (SecuritiesConstants.SECURITY_TYPE_HISSE_SENEDI.equals(inBag.get("DETAYSINIFLANDIRMA").toString())
						&& KSPConstants.TAKAS_GRUP_KODU_ESKI.equals(inBag.get("PARAMETRELER", k, "TakasGrupKodu").toString()) &&
						!"E".equals(inBag.get("PARAMETRELER", k, "JOINTDECLARATIONCODE").toString()))
					throw new KSPException(ErrorConstants.H400_errorCode, "");
				if (SecuritiesConstants.SECURITY_TYPE_HISSE_SENEDI.equals(inBag.get("DETAYSINIFLANDIRMA").toString())
						&& KSPConstants.TAKAS_GRUP_KODU_MAKBUZ.equals(inBag.get("PARAMETRELER", k, "TakasGrupKodu").toString()) &&
						!("M".equals(inBag.get("PARAMETRELER", k, "JOINTDECLARATIONCODE").toString())
								|| "IM".equals(inBag.get("PARAMETRELER", k, "JOINTDECLARATIONCODE").toString())))
					throw new KSPException(ErrorConstants.H401_errorCode, "");
				if (SecuritiesConstants.SECURITY_TYPE_HISSE_SENEDI.equals(inBag.get("DETAYSINIFLANDIRMA").toString())
						&& KSPConstants.TAKAS_GRUP_KODU_IMTIYAZ.equals(inBag.get("PARAMETRELER", k, "TakasGrupKodu").toString()) &&
						!"I".equals(inBag.get("PARAMETRELER", k, "JOINTDECLARATIONCODE").toString()))
					throw new KSPException(ErrorConstants.H402_errorCode, "");
				if (SecuritiesConstants.SECURITY_TYPE_HAKLAR.equals(inBag.get("DETAYSINIFLANDIRMA").toString())
						&& KSPConstants.TAKAS_GRUP_KODU_RUCHAN.equals(inBag.get("PARAMETRELER", k, "TakasGrupKodu").toString()) &&
						!("R".equals(inBag.get("PARAMETRELER", k, "JOINTDECLARATIONCODE").toString())
								|| "IR".equals(inBag.get("PARAMETRELER", k, "JOINTDECLARATIONCODE").toString())))
					throw new KSPException(ErrorConstants.H403_errorCode, "");

				if ((inBag.get("KIYMET_SINIFI").toString().equals(SecuritiesConstants.SECURITY_TYPE_HAKLAR)
						|| inBag.get("KIYMET_SINIFI").toString().equals(SecuritiesConstants.SECURITY_TYPE_HISSE_SENEDI))
						&& inBag.get("PARAMETRELER", k, "JOINTDECLARATIONCODE").toString().equals("")) {
					throw new KSPException(ErrorConstants.TM965_errorCode, "Kıymet sınıfı HS veya HK ise fiili dolaşım grup kodu girilmelidir");
				}

				if ((!(inBag.get("KIYMET_SINIFI").toString().equals(SecuritiesConstants.SECURITY_TYPE_HAKLAR)
						|| inBag.get("KIYMET_SINIFI").toString().equals(SecuritiesConstants.SECURITY_TYPE_HISSE_SENEDI)))
						&& !inBag.get("PARAMETRELER", k, "JOINTDECLARATIONCODE").toString().equals("")) {
					throw new KSPException(ErrorConstants.TM966_errorCode,
							"Kıymet sınıfı HS veya HK değil ise fiili dolaşım grup kodu girilmemelidir.");
				}

				if ((inBag.get("KIYMET_SINIFI").toString().equals(KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL)
						|| inBag.get("KIYMET_SINIFI").toString().equals(KSPConstants.SECURITY_CLASS_CODE_VDK))
						|| inBag.get("KIYMET_SINIFI").toString().equals(SecuritiesConstants.SECURITY_TYPE_FON)) {

					if (StringUtils.isBlank(inBag.get("ODEME_TURU").toString()))
						ExceptionHandler.throwCSException("Kıymet Sınıfı OST, VDK ya da FON ise ödeme türü girilmelidir!");

					if (StringUtils.equals(SecuritiesConstants.ODEME_TURU_TL_ODEMELI, inBag.get("ODEME_TURU").toString())
							&& !StringUtils.equals(KSPConstants.CURR_CODE_TRY, inBag.get("PARAMETRELER", k, "DOVIZKODU").toString())) {
						throw new KSPException(ErrorConstants.TM653_errorCode, "Ödeme Türü TL ödemeli ise Döviz Kodu Türk Lirası girilmelidir.");
					}
					if (!StringUtils.equals(SecuritiesConstants.ODEME_TURU_TL_ODEMELI, inBag.get("ODEME_TURU").toString())
							&& (StringUtils.equals(KSPConstants.CURR_CODE_TRY, inBag.get("PARAMETRELER", k, "DOVIZKODU").toString())
									|| StringUtils.equals(KSPConstants.CURR_CODE_TRL, inBag.get("PARAMETRELER", k, "DOVIZKODU").toString()))) {
						throw new KSPException(ErrorConstants.TM654_errorCode,
								"Ödeme Türü Döviz Ödemeli veya Dövize Endeksli ise Döviz Kodu Türk Lirası girilmemelidir.");
					}
				}
				
				if (fromTM12 &&
				        (StringUtils.equals(KSPConstants.SECURITY_CLASS_CODE_FON, secClassCode) || StringUtils.equals(KSPConstants.SECURITY_CLASS_CODE_BORSA_YATIRIM_FONU, secClassCode))) {

					if (StringUtils.isEmpty(inBag.get("PARAMETRELER", k, "Borsa").toString()))
						ExceptionHandler.throwCSException("Borsa Kodu girilmesi zorunludur.");

					if (StringUtils.isEmpty(inBag.get("PARAMETRELER", k, "TakasKodu").toString()))
						ExceptionHandler.throwCSException("Takas Kodu girilmesi zorunludur.");
				}
			}

			if ((secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_VDK)
					|| secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL)) && inBag.get("SALE_PLACE").toString().equals("")) {
				ExceptionHandler.throwCSException("OST, VDK kıymet sınıfları için Satış Yeri girilmesi zorunludur.");
			}
			if ((secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_VDK)
					|| secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL)) && inBag.get("KAYDI_IHRAC").toString().equals("")) {
				ExceptionHandler.throwCSException("OST, VDK kıymet sınıfları için Kaydi İhraç girilmesi zorunludur.");
			}
			if ((secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_VDK)
					|| secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL)) && inBag.get("SATIS_SEKLI").toString().equals("")) {
				ExceptionHandler.throwCSException("OST, VDK kıymet sınıfları için Satış Şekli girilmesi zorunludur.");
			}

			if (fromTM12) {

				if (StringUtils.equals(KSPConstants.SECURITY_CLASS_CODE_FON, secClassCode)
				        && StringUtils.equals(inBag.get("DETAYSINIFLANDIRMA").toString(), KSPConstants.DET_CLASS_CODE_YABANCI_YATIRIM_FONU) && StringUtils.isEmpty(inBag.get("YYF_CODE").toString()))
					ExceptionHandler.throwCSException("Yabancı Fon Kurucusu Seçilmelidir.");
				if (StringUtils.equals(KSPConstants.SECURITY_CLASS_CODE_FON, secClassCode) && StringUtils.isEmpty(inBag.get("KIYMETYONETICISI").toString()))
					ExceptionHandler.throwCSException("Portföy Saklayıcısı bilgisi girilmesi zorunludur.");

				if (StringUtils.equals(KSPConstants.SECURITY_CLASS_CODE_FON, secClassCode) || StringUtils.equals(KSPConstants.SECURITY_CLASS_CODE_BORSA_YATIRIM_FONU, secClassCode)) {
					if (StringUtils.isEmpty(inBag.get("IHRAC_TARIHI").toString()))
						ExceptionHandler.throwCSException("İhraç Tarihi boş geçilemez.");
					else if (MKKDateTimeUtil.isBeforeDate(new MKKDateTime(inBag.get("IHRAC_TARIHI").toString()), new MKKDateTime(true)))
						ExceptionHandler.throwCSException("İhraç Tarihi geçmiş tarihli girilemez.");

					if (StringUtils.isNotBlank(inBag.get("Vadesi").toString())
					        && MKKDateTimeUtil.isLessThanOrEqualToDate(new MKKDateTime(inBag.get("Vadesi").toString()), new MKKDateTime(true)))
						ExceptionHandler.throwCSException("Vade Tarihi güncel tarihten büyük girilmelidir.");
				}
			}
		}
		catch (KSPException e) {
			handleException(e);
		}

	}

	/**
	 * Kıymet güncelleme kontrolleri ekran bazında yapılır
	 * 
	 * @param inBag
	 * @throws CSException
	 */
	private static void validateUpdateIsin(CSBag inBag) throws CSException {

		try {
			boolean fromTM12 = inBag.existsBagKey("FROM_TM12");

			if (inBag.existsBagKey("DETAYSINIFLANDIRMA")) {
				if (inBag.get("DETAYSINIFLANDIRMA").toString().charAt(0) == 'F') {
					inBag.put("SERMAYETURU", SecuritiesConstants.KAYITLI_SERMAYE);
				}
			}

			if (inBag.get("ISIN") == null || inBag.get("ISIN").toString().equals("")) {
				ExceptionHandler.throwCSException("ISIN bilgisi dolu olmalıdır.");
			}
			else if (inBag.get("ISIN").toString().length() != 12) {
				ExceptionHandler.throwCSException("isin kodu 12 karekter olmalıdır");
			}

			String isinLastChar = inBag.get("ISIN").toString().substring(inBag.get("ISIN").toString().length() - 1,
					inBag.get("ISIN").toString().length());

			if (!(isinLastChar.equals("0")
					|| isinLastChar.equals("1")
					|| isinLastChar.equals("2")
					|| isinLastChar.equals("3")
					|| isinLastChar.equals("4")
					|| isinLastChar.equals("5")
					|| isinLastChar.equals("6")
					|| isinLastChar.equals("7")
					|| isinLastChar.equals("8")
					|| isinLastChar.equals("9"))) {
				ExceptionHandler.throwCSException("Tanımlanmak istenen ISIN'ının son karakteri nümerik olamaz");
			}

			Isin isinOld = SecuritiesUtil._getIsin(inBag.get("ISIN").toString(), "");
			if (isinOld == null)
				ExceptionHandler.throwCSException("Daha önceden tanımlanmış bir ISIN olmalıdır");

			String isin = inBag.get("ISIN").toString();
			if (isin.length() != 12) {
				ExceptionHandler.throwCSException("isin uzunluğu 12 karekter olmalıdır.");
			}
			else if (isin.charAt(0) == '0' || isin.charAt(0) == '1'
					|| isin.charAt(0) == '2' || isin.charAt(0) == '3'
					|| isin.charAt(0) == '4' || isin.charAt(0) == '5'
					|| isin.charAt(0) == '6' || isin.charAt(0) == '7'
					|| isin.charAt(0) == '8' || isin.charAt(0) == '9') {
				ExceptionHandler.throwCSException(
						"isin kodunun ilk 2 karekteri numerik olamaz");

			}
			else if (isin.charAt(1) == '0' || isin.charAt(1) == '1'
					|| isin.charAt(1) == '2' || isin.charAt(1) == '3'
					|| isin.charAt(1) == '4' || isin.charAt(1) == '5'
					|| isin.charAt(1) == '6' || isin.charAt(1) == '7'
					|| isin.charAt(1) == '8' || isin.charAt(1) == '9') {
				ExceptionHandler.throwCSException(
						"isin kodunun ilk 2 karekteri numerik olamaz");

			}
			else if (!(isin.charAt(11) == '0') && !(isin.charAt(11) == '1')
					&& !(isin.charAt(11) == '2') && !(isin.charAt(11) == '3')
					&& !(isin.charAt(11) == '4') && !(isin.charAt(11) == '5')
					&& !(isin.charAt(11) == '6') && !(isin.charAt(11) == '7')
					&& !(isin.charAt(11) == '8') && !(isin.charAt(11) == '9')) {
				ExceptionHandler.throwCSException(
						"isin kodunun son karekteri numerik olmalıdır");

			}

			SecuritiesUtil.isinControl(inBag.get("ISIN").toString());

			if (inBag.get("CFI") == null || inBag.get("CFI").toString().equals("")) {
				ExceptionHandler.throwCSException("CFI bilgisi dolu olmalıdır");
			}
			else if (inBag.get("REG_VALUE") == null || inBag.get("REG_VALUE").toString().equals("")) {
				ExceptionHandler.throwCSException("CFI bilgisi dolu olmalıdır");
			}
			if (inBag.get("REG_VALUE") == null || inBag.get("REG_VALUE").toString().equals("")) {
				ExceptionHandler.throwCSException("Kaydi Değer bilgisi dolu olmalıdır");
			}
			if (new BigDecimal(inBag.get("REG_VALUE").toString()).compareTo(new BigDecimal(0)) == 0) {
				ExceptionHandler.throwCSException("Kaydi Değer bilgisi sıfırdan büyük olmalıdır");
			}
			else if (inBag.get("DETAYSINIFLANDIRMA") == null || inBag.get("DETAYSINIFLANDIRMA").toString().equals("")) {
				ExceptionHandler.throwCSException("Kıymet Tipi bilgisi dolu olmalıdır");
			}
			else if (!SecuritiesUtil.isSecurityTypeDefined(inBag.get("DETAYSINIFLANDIRMA").toString())) {
				throw new CSException(1, "Kıymet türü tanımlı değil.");
			}

			// VARANT kıymetler için CFI kontrolü yapılmayacak...
			String secClassCode = SecuritiesUtil.getSecClass(new SP().put("SEC_TYPE_CODE", inBag.get("DETAYSINIFLANDIRMA").toString()))
					.getAsString("SEC_CLASS_CODE");

			/**
			 * if (inBag.get("KIYMET_SINIFI").toString().equals(SecuritiesConstants .SECURITY_TYPE_VR)){ if (inBag.get("VADESI") == null || inBag.get("VADESI").toString().length()==0 ) {
			 * ExceptionHandler.throwCSException( "Kıymet varant ise vadesi alanı dolu olmalıdır."); } }
			 */
			if (SecuritiesConstants.SECURITY_TYPE_OSF.equals(inBag.get("DETAYSINIFLANDIRMA").toString())
					|| SecuritiesConstants.SECURITY_TYPE_PSB.equals(inBag.get("DETAYSINIFLANDIRMA").toString())
					|| KSPConstants.SECURITY_CLASS_CODE_VDK.equals(inBag.get("DETAYSINIFLANDIRMA").toString())
					|| SecuritiesConstants.SECURITY_TYPE_OBB.equals(inBag.get("DETAYSINIFLANDIRMA").toString())
					|| SecuritiesConstants.SECURITY_TYPE_KFT.equals(inBag.get("DETAYSINIFLANDIRMA").toString())
					|| SecuritiesConstants.SECURITY_TYPE_KFB.equals(inBag.get("DETAYSINIFLANDIRMA").toString())
					|| SecuritiesConstants.SECURITY_TYPE_DBA.equals(inBag.get("DETAYSINIFLANDIRMA").toString())) {
				if (StringUtils.isEmpty(inBag.get("VADESI").toString())) {
					ExceptionHandler.throwCSException("Kıymet Türü OBB, PSB, OSF, VDK, KFT, KFB veya DBA ise vadesi dolu olmalıdır!");
				}
			}
			
			List<String> secTypeForKF = Arrays.stream(CacheUtil.getGeneralParamByKeyCode("TM10_SEC_TYPE_FOR_KF").getKeyValue().split(",")).map(String::trim).collect(Collectors.toList());

			if (inBag.get("SATIS_SEKLI").toString().equals("K") && !secTypeForKF.contains(inBag.get("DETAYSINIFLANDIRMA").toString()))
				ExceptionHandler.throwCSException("Satış şekli kitle fonlaması ise belirlenen kıymet türü seçilmelidir.");

			if (inBag.get("IhracciUyeKodu") == null || inBag.get("IhracciUyeKodu").toString().equals("")) {
				ExceptionHandler.throwCSException("Kurum Kodu bilgisi dolu olmalıdır");
			}
			else if ((inBag.get("MenkulKiymetTanim") == null || inBag.get("MenkulKiymetTanim").toString().trim().equals(""))
					&& (!(inBag.get("KIYMET_SINIFI").toString().trim().equals(KSPConstants.SECURITY_CLASS_CODE_DIBS)
							|| inBag.get("KIYMET_SINIFI").toString().trim().equals(KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL)))) {
				ExceptionHandler.throwCSException("Menkul Kıymet Tanım alanına bilgi girişi zorunludur");
			}
			else if ((inBag.get("MenkulKiymetTanim").toString().length() < 3)
					&& (!(inBag.get("KIYMET_SINIFI").toString().trim().equals(KSPConstants.SECURITY_CLASS_CODE_DIBS)
							|| inBag.get("KIYMET_SINIFI").toString().trim().equals(KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL)))) {
				ExceptionHandler.throwCSException("Menkul Kıymet Tanım alanı en az 3 karakter olmalıdır");
			}
			else if (inBag.get("AloMKKNo") == null || inBag.get("AloMKKNo").toString().equals("")) {
				ExceptionHandler.throwCSException("ALO MKK bilgisi dolu olmalıdır");
			}
			else if (inBag.get("IVR_KODU") == null || inBag.get("IVR_KODU").toString().equals("")) {
				ExceptionHandler.throwCSException("IVR Tanımı bilgisi dolu olmalıdır");
			}
			else if (inBag.get("KAYITLITTSGNO") == null) {
				ExceptionHandler.throwCSException("Türk Ticaret Sicil Gazete No bilgisi dolu olmalıdır");
			}
			else if (inBag.get("KAYITLITTSGTARIH") == null) {
				ExceptionHandler.throwCSException("Türk Ticaret Sicil Gazete Tarih bilgisi dolu olmalıdır");
			}
			/*
			 * else if ((inBag.get("CFI").toString().charAt(0) == 'D') || (inBag.get("CFI").toString().charAt(0) == 'O') || (inBag.get("CFI").toString().charAt(0) == 'F')) { if (inBag.get("VADESI") ==
			 * null || inBag.get("VADESI").toString().length()==0) { ExceptionHandler.throwCSException("VADE bilgisi dolu olmalıdır"); } /*if (inBag.get("VADESI").toCSDate().before(new CSDate())) {
			 * ExceptionHandler.throwCSException( "VADE tarihi güncel tarihten büyük olmalıdır"); }
			 * 
			 * }
			 */

			if (!(secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_VDK) ||
					secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL) ||
					secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_VARANT) ||
					secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_DIBS))) {

				if (!secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_EUS) && (inBag.get("SERMAYETURU") == null || inBag.get("SERMAYETURU").toString().equals(""))) {
					ExceptionHandler.throwCSException("Sermaye Türü bilgisi dolu olmalıdır");
				}

				if (inBag.get("SERMAYETURU").toString().equals(SecuritiesConstants.KAYITLI_SERMAYE)) {
					if (StringUtils.isEmpty(inBag.get("SERMAYETAVANI").toString()) || inBag.get("SERMAYETAVANI").toString().equals("0.000")) {
						if (!(inBag.get("DETAYSINIFLANDIRMA").toString().equals("HK") || inBag.get("DETAYSINIFLANDIRMA").toString().charAt(0) == 'F'
								|| inBag.get("DETAYSINIFLANDIRMA").toString().equals("HS")
								|| inBag.get("KIYMET_SINIFI").toString().equals(KSPConstants.SECURITY_CLASS_CODE_VARANT)
								|| inBag.get("KIYMET_SINIFI").toString().equals(KSPConstants.SECURITY_CLASS_CODE_VDK)
								|| inBag.get("KIYMET_SINIFI").toString().equals(KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL)))
							ExceptionHandler.throwCSException("Sermaye bilgisi dolu olmalıdır");
					}

				}
				else {
					if (!secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_EUS)
							&& (StringUtils.isEmpty(inBag.get("ODENMISSERMAYE").toString()) || inBag.get("ODENMISSERMAYE").toString().equals("0.000")))
						if (!(inBag.get("DETAYSINIFLANDIRMA").toString().equals("HK") || inBag.get("DETAYSINIFLANDIRMA").toString().charAt(0) == 'F'
								|| inBag.get("DETAYSINIFLANDIRMA").toString().equals("HS")
								|| inBag.get("KIYMET_SINIFI").toString().equals(KSPConstants.SECURITY_CLASS_CODE_VARANT)
								|| inBag.get("KIYMET_SINIFI").toString().equals(KSPConstants.SECURITY_CLASS_CODE_VDK)
								|| inBag.get("KIYMET_SINIFI").toString().equals(KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL))) {
							ExceptionHandler.throwCSException("Ödenmiş Sermaye bilgisi dolu olmalıdır");
						}
				}
			}

			if (inBag.existsBagKey("DETAYSINIFLANDIRMA")) {
				// Kıymet türü FON ise Kayıtlı sermaye zorunlu
				if (inBag.get("DETAYSINIFLANDIRMA").toString().charAt(0) == 'F') {
					if (!inBag.get("SERMAYETURU").toString().equals(SecuritiesConstants.KAYITLI_SERMAYE)) {
						ExceptionHandler.throwCSException("Kıymet türü FON seçildiği halde sermaye türü Kayıtlı Sermaye seçilmemiş.");
					}
				}
			}
			else {
				ExceptionHandler.throwCSException("Kıymet türü bilgisi alınamadı.");
			}

			if (!(inBag.get("DETAYSINIFLANDIRMA").toString().charAt(0) == 'F')
					&& !(inBag.get("DETAYSINIFLANDIRMA").toString().equals("HK"))) {

				if (inBag.get("SERMAYETURU").toString().equals(SecuritiesConstants.KAYITLI_SERMAYE)) {
					if (inBag.get("SERMAYETAVANI").toString().equals("")) {
						ExceptionHandler.throwCSException(
								"Kıymet türü FON yada HAKLAR dışında iken Kayıtlı Sermaye seçildiği durumda Sermaye tavanı bilgisi girilmelidir.");
					}
				}
				else {
					if (inBag.get("ODENMISSERMAYE").toString().equals("") && !inBag.get("KIYMET_SINIFI").toString().equals(KSPConstants.SECURITY_CLASS_CODE_VARANT)) {
						ExceptionHandler.throwCSException(
								"Kıymet türü FON yada HAKLAR dışında iken Esas Sermaye seçildiği durumda Ödenmiş Sermaye bilgisi girilmelidir.");
					}
				}
			}

			// Sermaye Türü Kayıtlı ise
			if (inBag.get("KAYITLITTSGTARIH").toString().length() == 8) {
				// "Türk Ticaret Sicil Gazetesi kayıt tarihi güncel tarihten
				// küçük olmalıdır. T082
				if (!MKKDateTimeUtil.isBeforeDate(new MKKDateTime(inBag.get("KAYITLITTSGTARIH").toString()), new MKKDateTime(true)))
					ExceptionHandler.throwCSException("Türk Ticaret Sicil Gazetesi kayıt tarihi güncel tarihten küçük olmalıdır.");
			}
			// Sermaye Türü Esas ise
			if (inBag.get("ODENMISTTSGTARIG").toString().length() == 8) {
				// "Türk Ticaret Sicil Gazetesi kayıt tarihi güncel tarihten
				// küçük olmalıdır. T082
				if (!MKKDateTimeUtil.isBeforeDate(new MKKDateTime(inBag.get("ODENMISTTSGTARIG").toString()), new MKKDateTime(true)))
					ExceptionHandler.throwCSException("Türk Ticaret Sicil Gazetesi kayıt tarihi güncel tarihten küçük olmalıdır.");
			}

			int size = ServiceExecuter.execute(new SP().setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC).put("ISIN", isin))
					.getSize("ISIN_MIC");
			if (size > 0) {
				for (int i = 0; i < size; i++) {
					// Isinmic kaydı için isinmic giriş kontrolleri yapılır
					if (inBag.get("DETAYSINIFLANDIRMA").toString().equals(SecuritiesConstants.SECURITY_TYPE_HAKLAR)) {
						if ((!(SecuritiesConstants.TAKAS_GRUP_CODE_RUCHAN.equals(inBag.get("PARAMETRELER", 0, "TakasGrupKodu").toString())
								|| inBag.get("PARAMETRELER", 0, "TakasGrupKodu").toString().equals(SecuritiesConstants.TAKAS_GRUP_CODE_MAKBUZ)))
								&& (!(inBag.get("PARAMETRELER", 0, "TakasGrupKodu").toString().equals(""))
										|| inBag.get("PARAMETRELER", 0, "TakasGrupKodu").toString() == null)) {
							ExceptionHandler.throwCSException("Kıymet türü HAKLAR seçili iken Takas grup kodu Rüçhan yada Makbuz olmalıdır.");
						}
					}
				} // end for
			}

			for (int k = 0; k < inBag.getSize("PARAMETRELER"); k++) {

				if ((inBag.get("KIYMET_SINIFI").toString().equals(SecuritiesConstants.SECURITY_TYPE_HAKLAR)
						|| inBag.get("KIYMET_SINIFI").toString().equals(SecuritiesConstants.SECURITY_TYPE_HISSE_SENEDI))
						&& inBag.get("PARAMETRELER", k, "JOINTDECLARATIONCODE").toString().equals("")) {
					throw new KSPException(ErrorConstants.TM965_errorCode, "Kıymet sınıfı HS veya HK ise fiili dolaşım grup kodu girilmelidir");
				}

				if ((!(inBag.get("KIYMET_SINIFI").toString().equals(SecuritiesConstants.SECURITY_TYPE_HAKLAR)
						|| inBag.get("KIYMET_SINIFI").toString().equals(SecuritiesConstants.SECURITY_TYPE_HISSE_SENEDI)))
						&& !inBag.get("PARAMETRELER", k, "JOINTDECLARATIONCODE").toString().equals("")) {
					throw new KSPException(ErrorConstants.TM966_errorCode,
							"Kıymet sınıfı HS veya HK değil ise fiili dolaşım grup kodu girilmemelidir.");
				}

				if ((inBag.get("KIYMET_SINIFI").toString().equals(KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL)
						|| inBag.get("KIYMET_SINIFI").toString().equals(KSPConstants.SECURITY_CLASS_CODE_VDK))
						|| inBag.get("KIYMET_SINIFI").toString().equals(SecuritiesConstants.SECURITY_TYPE_FON)) {

					if (StringUtils.isBlank(inBag.get("ODEME_TURU").toString()))
						ExceptionHandler.throwCSException("Kıymet Sınıfı OST, VDK ya da FON ise ödeme türü girilmelidir!");

					if (StringUtils.equals(SecuritiesConstants.ODEME_TURU_TL_ODEMELI, inBag.get("ODEME_TURU").toString())
							&& !StringUtils.equals(KSPConstants.CURR_CODE_TRY, inBag.get("PARAMETRELER", k, "DOVIZKODU").toString())) {
						throw new KSPException(ErrorConstants.TM653_errorCode, "Ödeme Türü TL ödemeli ise Döviz Kodu Türk Lirası girilmelidir.");
					}
					if (!StringUtils.equals(SecuritiesConstants.ODEME_TURU_TL_ODEMELI, inBag.get("ODEME_TURU").toString())
							&& (StringUtils.equals(KSPConstants.CURR_CODE_TRY, inBag.get("PARAMETRELER", k, "DOVIZKODU").toString())
									|| StringUtils.equals(KSPConstants.CURR_CODE_TRL, inBag.get("PARAMETRELER", k, "DOVIZKODU").toString()))) {
						throw new KSPException(ErrorConstants.TM654_errorCode,
								"Ödeme Türü Döviz Ödemeli veya Dövize Endeksli ise Döviz Kodu Türk Lirası girilmemelidir.");
					}
				}

				if (SecuritiesConstants.SECURITY_TYPE_HISSE_SENEDI.equals(inBag.get("DETAYSINIFLANDIRMA").toString())
						&& KSPConstants.TAKAS_GRUP_KODU_ESKI.equals(inBag.get("PARAMETRELER", k, "TakasGrupKodu").toString()) &&
						!"E".equals(inBag.get("PARAMETRELER", k, "JOINTDECLARATIONCODE").toString()))
					throw new KSPException(ErrorConstants.H400_errorCode, "");
				if (SecuritiesConstants.SECURITY_TYPE_HISSE_SENEDI.equals(inBag.get("DETAYSINIFLANDIRMA").toString())
						&& KSPConstants.TAKAS_GRUP_KODU_MAKBUZ.equals(inBag.get("PARAMETRELER", k, "TakasGrupKodu").toString()) &&
						!("M".equals(inBag.get("PARAMETRELER", k, "JOINTDECLARATIONCODE").toString())
								|| "IM".equals(inBag.get("PARAMETRELER", k, "JOINTDECLARATIONCODE").toString())))
					throw new KSPException(ErrorConstants.H401_errorCode, "");
				if (SecuritiesConstants.SECURITY_TYPE_HISSE_SENEDI.equals(inBag.get("DETAYSINIFLANDIRMA").toString())
						&& KSPConstants.TAKAS_GRUP_KODU_IMTIYAZ.equals(inBag.get("PARAMETRELER", k, "TakasGrupKodu").toString()) &&
						!"I".equals(inBag.get("PARAMETRELER", k, "JOINTDECLARATIONCODE").toString()))
					throw new KSPException(ErrorConstants.H402_errorCode, "");
				if (SecuritiesConstants.SECURITY_TYPE_HAKLAR.equals(inBag.get("DETAYSINIFLANDIRMA").toString())
						&& KSPConstants.TAKAS_GRUP_KODU_RUCHAN.equals(inBag.get("PARAMETRELER", k, "TakasGrupKodu").toString()) &&
						!("R".equals(inBag.get("PARAMETRELER", k, "JOINTDECLARATIONCODE").toString())
								|| "IR".equals(inBag.get("PARAMETRELER", k, "JOINTDECLARATIONCODE").toString())))
					throw new KSPException(ErrorConstants.H403_errorCode, "");

				if (fromTM12 &&
				        (StringUtils.equals(KSPConstants.SECURITY_CLASS_CODE_FON, secClassCode) || StringUtils.equals(KSPConstants.SECURITY_CLASS_CODE_BORSA_YATIRIM_FONU, secClassCode))) {

					if (StringUtils.isEmpty(inBag.get("PARAMETRELER", k, "Borsa").toString()))
						ExceptionHandler.throwCSException("Borsa Kodu girilmesi zorunludur.");

					if (StringUtils.isEmpty(inBag.get("PARAMETRELER", k, "TakasKodu").toString()))
						ExceptionHandler.throwCSException("Takas Kodu girilmesi zorunludur.");
				}
			}

			if (secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_VDK)
					|| secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL)) {

				if (inBag.get("SALE_PLACE").toString().equals("")) {
					ExceptionHandler.throwCSException("OST, VDK ve VR kıymet sınıfları için Satış Yeri girilmesi zorunludur.");
				}
				if (inBag.get("KAYDI_IHRAC").toString().equals("")) {
					ExceptionHandler.throwCSException("OST, VDK ve VR kıymet sınıfları için Kaydi İhraç girilmesi zorunludur.");
				}
				if (inBag.get("SATIS_SEKLI").toString().equals("")) {
					ExceptionHandler.throwCSException("OST, VDK ve VR kıymet sınıfları için Satış Şekli girilmesi zorunludur.");
				}
			}

			if (fromTM12) {
				if (StringUtils.equals(KSPConstants.SECURITY_CLASS_CODE_FON, secClassCode) && StringUtils.isEmpty(inBag.get("KIYMETYONETICISI").toString()))
					ExceptionHandler.throwCSException("Portföy Saklayıcısı bilgisi girilmesi zorunludur.");

				if (StringUtils.equals(KSPConstants.SECURITY_CLASS_CODE_BORSA_YATIRIM_FONU, secClassCode)) {

					if (StringUtils.isNotBlank(inBag.get("Vadesi").toString())
					        && MKKDateTimeUtil.isLessThanOrEqualToDate(new MKKDateTime(inBag.get("Vadesi").toString()), new MKKDateTime(true)))
						ExceptionHandler.throwCSException("Vade Tarihi güncel tarihten büyük girilmelidir.");
				}
			}
		}
		catch (KSPException e) {
			handleException(e);
		}

	}

	/**
	 * isinmic güncelleme ekran kontrolleri yapılır
	 * 
	 * @param inBag
	 * @throws CSException
	 */
	protected static void validateUpdateIsinMic(CSBag inBag) throws CSException {

		try {
			if (!inBag.existsBagKey("PARAMETRELER")) {
				ExceptionHandler.throwCSException("MIC bilgilerini giriniz.");
			}
			if (inBag.get("ISIN") == null || inBag.get("ISIN").toString().equals("")) {
				ExceptionHandler.throwCSException("ISIN bilgisi dolu olmalıdır.");
			}
			else if (inBag.get("ISIN").toString().length() != 12) {
				ExceptionHandler.throwCSException("isin kodu 12 karekter olmalıdır");
			}

			Isin isin = SecuritiesUtil._getIsin(inBag.get("ISIN").toString(), "");
			if (isin == null)
				ExceptionHandler.throwCSException("Tanımsız ISIN kodu");

			for (int i = 0; i < inBag.getSize("PARAMETRELER"); ++i) {

				if (inBag.get("PARAMETRELER", i, "MIC") == null || inBag.get("PARAMETRELER", i, "MIC").toString().equals("")) {
					ExceptionHandler.throwCSException("MIC bilgisi dolu olmalıdır.");
				}
				else if (inBag.get("PARAMETRELER", i, "MIC").toString().length() != 4) {
					ExceptionHandler.throwCSException("MIC kodu 4 karekter olmalıdır");
				}
				else if (SecuritiesUtil._getDefinedMic(inBag.get("PARAMETRELER", i, "MIC").toString()) == null)
					ExceptionHandler.throwCSException("Tanımsız MIC kodu");

				IsinsMic isinMic = SecuritiesUtil._getDefinedOBj(inBag.get("ISIN").toString(), "");

				if (isinMic == null)
					ExceptionHandler.throwCSException("isin, mic sistemde tanımlı olmalıdır.");

				else if (inBag.get("PARAMETRELER", i, "DOVIZKODU") == null || inBag.get("PARAMETRELER", i, "DOVIZKODU").toString().equals(""))
					ExceptionHandler.throwCSException("Döviz Kodu bilgisi dolu olmalıdır");
				else if (inBag.get("PARAMETRELER", i, "YasaklilikDurumu") == null
						|| inBag.get("PARAMETRELER", i, "YasaklilikDurumu").toString().equals(""))
					ExceptionHandler.throwCSException("Yasaklilik Durumu  bilgisi dolu olmalıdır");

				else if (inBag.get("PARAMETRELER", i, "KIYMETDURUMU") == null || inBag.get("PARAMETRELER", i, "KIYMETDURUMU").toString().equals(""))
					ExceptionHandler.throwCSException("Kıymet Durumu bilgisi dolu olmalıdır");

				else if (inBag.get("PARAMETRELER", i, "EnAzIslemAdedi") == null
						|| inBag.get("PARAMETRELER", i, "EnAzIslemAdedi").toString().equals(""))
					ExceptionHandler.throwCSException("En Az Islem Adedi bilgisi dolu olmalıdır");

				if (!(inBag.get("DETAYSINIFLANDIRMA").toString().charAt(0) == 'F')) {
					if (inBag.get("PARAMETRELER", i, "PIYASA") == null || inBag.get("PARAMETRELER", i, "PIYASA").toString().equals(""))
						ExceptionHandler.throwCSException("Piyasa bilgisi dolu olmalıdır");

				}
				String secClassCode = SecuritiesUtil.getSecClass(new SP().put("SEC_TYPE_CODE", isin.getDetClassCode())).getAsString("SEC_CLASS_CODE");
				if (!secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_DIBS) && !secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL)) {
					if (inBag.get("PARAMETRELER", i, "TakasGrupKodu") == null || inBag.get("PARAMETRELER", i, "TakasGrupKodu").toString().equals(""))
						ExceptionHandler.throwCSException("Takas Grup Kodu bilgisi dolu olmalıdır");
				}
				// Takas grup kodu kontrolü
				String takasGrupKodu = inBag.get("PARAMETRELER", i, "TakasGrupKodu").toString();

				if (SecuritiesUtil.getIsinMicGroupCode(new SP().put("CODE", takasGrupKodu)).isEmpty()) {
					ExceptionHandler.throwCSException("Takas grup kodu tanımsız.");
				}
				// Takas grup kodu kontrolü
				// Kıymet türü haklar ise
				if (inBag.get("DETAYSINIFLANDIRMA").toString().equals(SecuritiesConstants.SECURITY_TYPE_HAKLAR)) {
					if ((!(takasGrupKodu.equals(SecuritiesConstants.TAKAS_GRUP_CODE_RUCHAN)
							|| takasGrupKodu.equals(SecuritiesConstants.TAKAS_GRUP_CODE_MAKBUZ)))
							&& (!takasGrupKodu.equals(""))) {
						ExceptionHandler.throwCSException("Takas grup kodu Kıymet türü HAKLAR seçili iken Rüçhan yada Makbuz olmalıdır.");
					}
				}

				// Kıymet türü FON ise
				if (!inBag.get("KIYMET_SINIFI").toString().equals(SecuritiesConstants.SECURITY_TYPE_FON)) {

					// Kıymet türü FON değilse zorunlu
					if (inBag.get("PARAMETRELER", i, "PIYASA") == null || inBag.get("PARAMETRELER", i, "PIYASA").toString().equals(""))
						ExceptionHandler.throwCSException("Piyasa bilgisi dolu olmalıdır");

					Xmarket xmarket = SecuritiesUtil.getDefinedXMarket(inBag.get("PARAMETRELER", i, "PIYASA").toString());
					if (xmarket == null) {
						ExceptionHandler.throwCSException("PIYASA kodu sistemde tanımlı olmalıdır.");
					}

				}

				if ((!takasGrupKodu.equals("")) && !(inBag.get("PARAMETRELER", i, "Borsa").toString() == null
						|| inBag.get("PARAMETRELER", i, "Borsa").toString().equals(""))) {
					if (!isinMic.getMic().getMic().equals(inBag.get("PARAMETRELER", i, "MIC").toString())
							|| !inBag.get("PARAMETRELER", i, "Borsa").toString().equals(isinMic.getExchCode())
							|| !takasGrupKodu.equals(isinMic.getGroupCode()))

					{
						if (SecuritiesUtil._isMicAndBorsaDefined(inBag.get("PARAMETRELER", i, "MIC").toString(),
								inBag.get("PARAMETRELER", i, "Borsa").toString(),
								takasGrupKodu)) {
							throw new KSPException(ErrorConstants.H012_errorCode,
									"MIC Kodu + Borsa Kodu+ Takas Grup Kodu, (Borsa kodu ve Takas grup kodu boş değil ise) sistemde tanımlı olmamalıdır.");
						}
					}
				}
				if ((!(takasGrupKodu.equals(""))) && !(inBag.get("PARAMETRELER", i, "Borsa").toString() == null
						|| inBag.get("PARAMETRELER", i, "Borsa").toString().equals(""))) {
					if (!isinMic.getMic().getMic().equals(inBag.get("PARAMETRELER", i, "MIC").toString())
							|| !inBag.get("PARAMETRELER", i, "TakasKodu").toString().equals(isinMic.getChSecCode())
							|| !takasGrupKodu.equals(isinMic.getGroupCode())) {
						if (SecuritiesUtil._isMicAndTakasAndGrupDefined(inBag.get("PARAMETRELER", i, "MIC").toString(),
								inBag.get("PARAMETRELER", i, "TakasKodu").toString(), takasGrupKodu)) {
							throw new KSPException(ErrorConstants.H007_errorCode,
									"MIC Kodu +Takas kodu + Takas Grup Kodu, sistemde tanımlı olmamalıdır.");
						}
					}
				}

				if ((inBag.get("KIYMET_SINIFI").toString().equals(KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL)
						|| inBag.get("KIYMET_SINIFI").toString().equals(KSPConstants.SECURITY_CLASS_CODE_VDK))
						|| inBag.get("KIYMET_SINIFI").toString().equals(SecuritiesConstants.SECURITY_TYPE_FON)) {

					if (StringUtils.equals(SecuritiesConstants.ODEME_TURU_TL_ODEMELI, inBag.get("ODEME_TURU").toString())
							&& !StringUtils.equals(KSPConstants.CURR_CODE_TRY, inBag.get("PARAMETRELER", i, "DOVIZKODU").toString())) {
						throw new KSPException(ErrorConstants.TM653_errorCode, "Ödeme Türü TL ödemeli ise Döviz Kodu Türk Lirası girilmelidir.");
					}
					if (!StringUtils.equals(SecuritiesConstants.ODEME_TURU_TL_ODEMELI, inBag.get("ODEME_TURU").toString())
							&& (StringUtils.equals(KSPConstants.CURR_CODE_TRY, inBag.get("PARAMETRELER", i, "DOVIZKODU").toString())
									|| StringUtils.equals(KSPConstants.CURR_CODE_TRL, inBag.get("PARAMETRELER", i, "DOVIZKODU").toString()))) {
						throw new KSPException(ErrorConstants.TM654_errorCode,
								"Ödeme Türü Döviz Ödemeli veya Dövize Endeksli ise Döviz Kodu Türk Lirası girilmemelidir.");
					}
				}
			}
		}
		catch (Exception e) {
			handleException(e);
		}

	}

	/**
	 * Isinmic ekleme ekran kontrolleri yapılır
	 * 
	 * @param inBag
	 * @throws CSException
	 */
	protected static void validateSaveIsinMic(CSBag inBag) throws CSException {
		try {
			if (!inBag.existsBagKey("PARAMETRELER")) {
				ExceptionHandler.throwCSException("MIC bilgilerini giriniz.");
			}

			if (inBag.get("ISIN") == null || inBag.get("ISIN").toString().equals("")) {
				ExceptionHandler.throwCSException("ISIN bilgisi dolu olmalıdır.");
			}
			else if (inBag.get("ISIN").toString().length() != 12) {
				ExceptionHandler.throwCSException("isin kodu 12 karekter olmalıdır");
			}

			for (int i = 0; i < inBag.getSize("PARAMETRELER"); ++i) {

				if (inBag.get("PARAMETRELER", i, "MIC") == null || inBag.get("PARAMETRELER", i, "MIC").toString().equals("")) {
					ExceptionHandler.throwCSException("MIC bilgisi dolu olmalıdır.");
				}
				else if (inBag.get("PARAMETRELER", i, "MIC").toString().length() != 4) {
					ExceptionHandler.throwCSException("MIC kodu 4 karekter olmalıdır");
				}
				else if (SecuritiesUtil._getDefinedMic(inBag.get("PARAMETRELER", i, "MIC").toString()) == null)
					ExceptionHandler.throwCSException("Tanımsız MIC kodu");

				else if (!(SecuritiesUtil._getDefinedOBj(inBag.get("ISIN").toString(), inBag.get("PARAMETRELER", i, "MIC").toString()) == null))
					ExceptionHandler.throwCSException("isin, mic sistemde tanımlı olmamalıdır.");

				else if (inBag.get("PARAMETRELER", i, "DOVIZKODU") == null || inBag.get("PARAMETRELER", i, "DOVIZKODU").toString().equals(""))
					ExceptionHandler.throwCSException("Döviz Kodu bilgisi dolu olmalıdır");

				else if (inBag.get("PARAMETRELER", i, "YasaklilikDurumu") == null
						|| inBag.get("PARAMETRELER", i, "YasaklilikDurumu").toString().equals(""))
					ExceptionHandler.throwCSException("Yasaklilik Durumu  bilgisi dolu olmalıdır");

				else if (inBag.get("PARAMETRELER", i, "KIYMETDURUMU") == null || inBag.get("PARAMETRELER", i, "KIYMETDURUMU").toString().equals(""))
					ExceptionHandler.throwCSException("Kıymet Durumu bilgisi dolu olmalıdır");

				else if (inBag.get("PARAMETRELER", i, "EnAzIslemAdedi") == null
						|| inBag.get("PARAMETRELER", i, "EnAzIslemAdedi").toString().equals(""))
					ExceptionHandler.throwCSException("En Az Islem Adedi bilgisi dolu olmalıdır");

				String secClassCode = SecuritiesUtil.getSecClass(new SP().put("SEC_TYPE_CODE", inBag.get("DETAYSINIFLANDIRMA").toString()))
						.getAsString("SEC_CLASS_CODE");
				if (!secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_DIBS) && !secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL)) {
					if (inBag.get("PARAMETRELER", i, "TakasGrupKodu") == null || inBag.get("PARAMETRELER", i, "TakasGrupKodu").toString().equals(""))
						ExceptionHandler.throwCSException("Takas Grup Kodu bilgisi dolu olmalıdır");
				}

				// Takas grup kodu kontrolü
				String takasGrupKodu = inBag.get("PARAMETRELER", i, "TakasGrupKodu").toString();

				if (SecuritiesUtil.getIsinMicGroupCode(new SP().put("CODE", takasGrupKodu)).isEmpty()) {
					ExceptionHandler.throwCSException("Takas grup kodu tanımsız.");
				}
				// Takas grup kodu kontrolü
				// Kıymet türü haklar ise

				if ((inBag.get("DETAYSINIFLANDIRMA").toString().equals(SecuritiesConstants.SECURITY_TYPE_HAKLAR)) && !(takasGrupKodu.equals(""))) {
					if (!(takasGrupKodu.equals(SecuritiesConstants.TAKAS_GRUP_CODE_RUCHAN)
							|| takasGrupKodu.equals(SecuritiesConstants.TAKAS_GRUP_CODE_MAKBUZ))) {
						ExceptionHandler.throwCSException("Takas grup kodu Kıymet türü HAKLAR seçili iken Rüçhan yada Makbuz olmalıdır.");
					}
				}

				// Kıymet türü ve Kıymet sınıfı FON ise
				if (!(inBag.get("KIYMET_SINIFI").toString().equals(SecuritiesConstants.SECURITY_TYPE_FON)
						&& (!(takasGrupKodu.equals("")) || takasGrupKodu == null))) {
					// Kıymet türü FON değilse zorunlu
					if (inBag.get("PARAMETRELER", i, "PIYASA") == null || inBag.get("PARAMETRELER", i, "PIYASA").toString().equals(""))
						ExceptionHandler.throwCSException("Piyasa bilgisi dolu olmalıdır");

					Xmarket xmarket = SecuritiesUtil.getDefinedXMarket(inBag.get("PARAMETRELER", i, "PIYASA").toString());
					if (xmarket == null) {
						ExceptionHandler.throwCSException("PIYASA kodu sistemde tanımlı olmalıdır.");
					}

				}

				if ((SecuritiesUtil._isMicAndBorsaDefined(inBag.get("PARAMETRELER", i, "MIC").toString(),
						inBag.get("PARAMETRELER", i, "Borsa").toString(),
						takasGrupKodu)) && (!(takasGrupKodu.equals("")))) {

					throw new KSPException(ErrorConstants.H012_errorCode,
							"MIC Kodu + Borsa Kodu+ Takas Grup Kodu, (Borsa kodu ve Takas grup kodu boş değil ise) sistemde tanımlı olmamalıdır.");
				}

				if (SecuritiesUtil._isMicAndTakasAndGrupDefined(inBag.get("PARAMETRELER", i, "MIC").toString(),
						inBag.get("PARAMETRELER", i, "TakasKodu").toString(), takasGrupKodu) && (!(takasGrupKodu.equals("")))) {
					throw new KSPException(ErrorConstants.H007_errorCode, "MIC Kodu +Takas kodu + Takas Grup Kodu, sistemde tanımlı olmamalıdır.");
				}

				if ((inBag.get("KIYMET_SINIFI").toString().equals(KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL)
						|| inBag.get("KIYMET_SINIFI").toString().equals(KSPConstants.SECURITY_CLASS_CODE_VDK))
						|| inBag.get("KIYMET_SINIFI").toString().equals(SecuritiesConstants.SECURITY_TYPE_FON)) {

					if (StringUtils.equals(SecuritiesConstants.ODEME_TURU_TL_ODEMELI, inBag.get("ODEME_TURU").toString())
							&& !StringUtils.equals(KSPConstants.CURR_CODE_TRY, inBag.get("PARAMETRELER", i, "DOVIZKODU").toString())) {
						throw new KSPException(ErrorConstants.TM653_errorCode, "Ödeme Türü TL ödemeli ise Döviz Kodu Türk Lirası girilmelidir.");
					}
					if (!StringUtils.equals(SecuritiesConstants.ODEME_TURU_TL_ODEMELI, inBag.get("ODEME_TURU").toString())
							&& (StringUtils.equals(KSPConstants.CURR_CODE_TRY, inBag.get("PARAMETRELER", i, "DOVIZKODU").toString())
									|| StringUtils.equals(KSPConstants.CURR_CODE_TRL, inBag.get("PARAMETRELER", i, "DOVIZKODU").toString()))) {
						throw new KSPException(ErrorConstants.TM654_errorCode,
								"Ödeme Türü Döviz Ödemeli veya Dövize Endeksli ise Döviz Kodu Türk Lirası girilmemelidir.");
					}
				}
			}
		}
		catch (Exception e) {
			handleException(e);
		}

	}

	/**
	 * <b>Servis adi: </b> MKK_GET_SEC_TYPE_CODE <br>
	 * <b>Amac: </b>Tanımlı olan tüm kıymet türleri ve DARPHANE_SEC_TYPES adlı genel parametredeki tanımlı olan tüm kıymet türlerini döndürür. <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>- <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li><b>LIST</b>: SEC_TYPE_CODE - SEC_TYPE_DESC
	 * </ul>
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_GET_SEC_TYPE_CODE, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_GET_SEC_TYPE_CODE)
	 public static CSBag getSecTypeCode(CSBag inBag) throws CSException {
			CSBag outBag = new CSBag();

			Session session = null;
			try {
				session = HibernateUtil.getSession();
				StringBuilder queryBuilder = new StringBuilder();
				queryBuilder.append("select st.secTypeCode, st.secTypeDesc, sc.secClassCode ");
				queryBuilder.append("from SecType st, SecClasses sc where st.secClassCodeOid = sc.objid ");
				
				if(inBag.existsBagKey("SEC_CLASS_CODE") && StringUtils.isNotBlank(inBag.get("SEC_CLASS_CODE").toString()))
					queryBuilder.append("and sc.secClassCode = :secClassCode ");
					
				queryBuilder.append("order by st.secTypeCode");
				
				Query<?> query = session.createQuery(queryBuilder.toString());
				
				if(inBag.existsBagKey("SEC_CLASS_CODE") && StringUtils.isNotBlank(inBag.get("SEC_CLASS_CODE").toString()))
					query.setParameter("secClassCode", inBag.get("SEC_CLASS_CODE").toString());

				List list = query.list();

				for (int i = 0; i < list.size(); i++) {
					Object[] obj = (Object[]) list.get(i);
					outBag.put("LIST", i, 0, obj[0].toString());
					outBag.put("LIST", i, 1, obj[1].toString());

					outBag.put("LIST2", i, 0, obj[0].toString());
					outBag.put("LIST2", i, 1, obj[2].toString());
				}
			}
			catch (Exception e) {
				handleException(e);
			}

			return outBag;
		}
}