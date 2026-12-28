package tr.com.mkk.ksp.dibs;

import java.math.BigDecimal;
import java.util.List;

import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.dibs.internal.DIBSConstants;
import tr.com.mkk.ksp.dibs.internal.DIBSUtil;
import tr.com.mkk.ksp.dibs.orm.DIBSAnuiteDesc;
import tr.com.mkk.ksp.dibs.orm.DIBSAnuiteGuncelleme;
import tr.com.mkk.ksp.dibs.orm.DIBSCouponGuncelleme;
import tr.com.mkk.ksp.dibs.orm.DIBSDesc;
import tr.com.mkk.ksp.dibs.orm.DIBSGuncelleme;

@Component(name = MksComponent.Dibs)
public class TM56 {

	public static SP processTM56DibsUpdateEntry(SP spin) throws KSPException {
		Session session = null;
		SP spout = new SP();
		SP privilage = DIBSUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(spin);
		if (privilage.isEmpty()) {
			throw new KSPException(ErrorConstants.MY04_errorCode, "Kullanıcının işlem yetkisi olmalıdır.");
		}
		try {
			session = HibernateUtil.getSession();
			String isinCode = spin.getAsString("ISIN");
			SP isinSp = DIBSUtil.getIsinByIsinCode(isinCode);
			if (isinSp == null)
				throw new KSPException(ErrorConstants.H049_errorCode, "ISIN kodu tanımlı olmalıdır", new String[] { isinCode });
			if (DIBSUtil.getDibsGuncByIsinOidDurumKodu(isinSp.getAsString("ISIN_OID"),
			        DIBSConstants.DIBS_DURUM_KODU_GIRIS) != null)
				throw new KSPException(ErrorConstants.TM530_errorCode,
						"DIBS_UPDS listesinde aynı bilgilere sahip GR durum kodunda kayıt olmamalıdır.");
			DIBSGuncelleme dibsGunc = DIBSUtil.getDibsGuncByIsinOidDurumKodu(isinSp.getAsString("ISIN_OID"),
			        DIBSConstants.DIBS_DURUM_KODU_DUZELTME);

			DIBSDesc dibsDesc = null;

			if (dibsGunc == null) {
				dibsDesc = DIBSUtil.getDibsDescByIsinOid(isinSp.getAsString("ISIN_OID"));
				dibsGunc = new DIBSGuncelleme();
			}
			else {
				List listDCG = DIBSUtil.getDibsCpGuncByIsinOidDurumKodu(isinSp.getAsString("ISIN_OID"),
				        DIBSConstants.DIBS_DURUM_KODU_DUZELTME);
				if (listDCG != null) {
					for (int k = 0; k < listDCG.size(); k++) {
						DIBSCouponGuncelleme dibsCpGunc = (DIBSCouponGuncelleme) listDCG.get(k);
						dibsCpGunc.setRecordStatus(KSPConstants.STATUS_DELETED);
						session.update(dibsCpGunc);
					}
				}
			}
			String stripCode = spin.getAsString("STRIP_ISIN");
			if (stripCode.equals("")) {
				if (spin.getAsString("KIYMET_NEVI").equals("ANP") || spin.getAsString("KIYMET_NEVI").equals("KPN"))
					throw new KSPException(ErrorConstants.MY44_errorCode, "Kıymet Nev-i Anapara ya da Kupon ise STRIP ÜST ISIN KODU boş olamaz");
			}
			else {
				SP stripIsin = DIBSUtil.getIsinByIsinCode(stripCode);
				if (!stripIsin.existsKey("ISIN_OID"))
					throw new KSPException(ErrorConstants.H049_errorCode, "ISIN kodu tanımlı olmalıdır", new String[] { stripCode });
				if (DIBSUtil.isStripKiymetNevi(stripIsin.getAsString("ISIN_OID")))
					throw new KSPException(ErrorConstants.MY45_errorCode,
							"Kıymet Nev-i Anapara ya da Kupon olan ISIN, STRIP ÜST ISIN KODU olarak girilemez");

				dibsGunc.setStripIsinOid(stripIsin.getAsString("ISIN_OID"));
			}

			dibsGunc.setAciklama(spin.getAsString("ACIKLAMA"));
			if (spin.existsAndNotBlank("DIBS_TURU"))
				dibsGunc.setDibsTuru(DIBSUtil.getDibsTuruByCode(spin.getAsString("DIBS_TURU")).getObjid());
			dibsGunc.setDispSayGost(spin.getAsString("DISP_SAY_GOST"));
			dibsGunc.setDurumKodu(DIBSConstants.DIBS_DURUM_KODU_GIRIS);

			if (dibsDesc != null) {
				if (!(dibsDesc.getFaizOrani() == null && spin.get("FAIZ_ORANI").toBigDecimal().compareTo(new BigDecimal(0)) == 0))
					dibsGunc.setFaizOrani(spin.get("FAIZ_ORANI").toBigDecimal());
				else {
					if (dibsDesc.getFaizOrani() != null && dibsDesc.getFaizOrani().compareTo(new BigDecimal(0)) == 0
							&& spin.get("FAIZ_ORANI").toBigDecimal().compareTo(new BigDecimal(0)) == 0)
						dibsGunc.setFaizOrani(spin.get("FAIZ_ORANI").toBigDecimal());
				}
			}
			else {
				if (!(dibsGunc.getFaizOrani() == null && spin.get("FAIZ_ORANI").toBigDecimal().compareTo(new BigDecimal(0)) == 0))
					dibsGunc.setFaizOrani(spin.get("FAIZ_ORANI").toBigDecimal());
				else {
					if (dibsGunc.getFaizOrani() != null && dibsGunc.getFaizOrani().compareTo(new BigDecimal(0)) == 0
							&& spin.get("FAIZ_ORANI").toBigDecimal().compareTo(new BigDecimal(0)) == 0)
						dibsGunc.setFaizOrani(spin.get("FAIZ_ORANI").toBigDecimal());
				}
			}

			dibsGunc.setFaizOraniDegismezi(spin.getAsString("FAIZ_ORANI_DEGISMEZI"));
			dibsGunc.setFaizOraniTuru(spin.getAsString("FAIZ_ORANI_TURU"));
			dibsGunc.setFiyatlandirmaTabani(new BigDecimal(spin.getAsString("FIYATLANDIRMA_TABANI")));
			dibsGunc.setGecersizlikGost(spin.getAsString("GECERSIZLIK_GOST"));
			dibsGunc.setIhracTarihi(MKKDateTimeUtil.parseMKKDateFormattedString(spin.getAsString("IHRAC_TARIHI")));
			dibsGunc.setIsinOid(isinSp.getAsString("ISIN_OID"));

			if (dibsDesc != null) {
				if (spin.existsKey("ITFA_KURU")) {
					if (!(dibsDesc.getItfaKuru() == null && spin.get("ITFA_KURU").toBigDecimal().compareTo(new BigDecimal(0)) == 0))
						dibsGunc.setItfaKuru(spin.get("ITFA_KURU").toBigDecimal());
					else {
						if (dibsDesc.getItfaKuru() != null && dibsDesc.getItfaKuru().compareTo(new BigDecimal(0)) == 0
								&& spin.get("ITFA_KURU").toBigDecimal().compareTo(new BigDecimal(0)) == 0)
							dibsGunc.setItfaKuru(spin.get("ITFA_KURU").toBigDecimal());
					}
				}
			}
			else {
				if (spin.existsKey("ITFA_KURU")) {
					if (!(dibsGunc.getItfaKuru() == null && spin.get("ITFA_KURU").toBigDecimal().compareTo(new BigDecimal(0)) == 0))
						dibsGunc.setItfaKuru(spin.get("ITFA_KURU").toBigDecimal());
					else {
						if (dibsGunc.getItfaKuru() != null && dibsGunc.getItfaKuru().compareTo(new BigDecimal(0)) == 0
								&& spin.get("ITFA_KURU").toBigDecimal().compareTo(new BigDecimal(0)) == 0)
							dibsGunc.setItfaKuru(spin.get("ITFA_KURU").toBigDecimal());
					}
				}
			}
			if (spin.existsKey("KIYMET_ADI"))
				dibsGunc.setKiymetAdi(spin.getAsString("KIYMET_ADI"));
			dibsGunc.setKiymetNevi(spin.getAsString("KIYMET_NEVI"));
			dibsGunc.setKuponSayisi(new BigDecimal(spin.getAsString("KUPON_SAYISI")));
			dibsGunc.setKuponSikligi(spin.getAsString("KUPON_SIKLIGI"));
			if (spin.existsKey("SATILMAZLIK_GOST"))
				dibsGunc.setSatilmazlikGost(spin.getAsString("SATILMAZLIK_GOST"));
			dibsGunc.setVergiOrani(new BigDecimal(spin.getAsString("VERGI_ORANI")));
			dibsGunc.setRecordStatus(KSPConstants.STATUS_ACTIVE);

			session.saveOrUpdate(dibsGunc);
			spin.put("DIBS_GUNC_OBJID", dibsGunc.getObjid());

			for (int i = 0; i < spin.getSize("COUPON_LIST"); i++) {
				DIBSCouponGuncelleme dibsCp = new DIBSCouponGuncelleme();
				dibsCp.setIsinOid(dibsGunc.getIsinOid());
				dibsCp.setBildGost(spin.getAsString("COUPON_LIST", i, "BILD_GOST"));
				dibsCp.setSilGost(spin.getAsString("COUPON_LIST", i, "SIL_GOST"));
				if (spin.existsAndNotBlank("COUPON_LIST", i, "FAIZ_ODEME_TARIHI"))
					dibsCp.setFaizOdemeTarihi(MKKDateTimeUtil.parseMKKDateFormattedString(spin.getAsString("COUPON_LIST", i, "FAIZ_ODEME_TARIHI")));
				if (spin.existsAndNotBlank("COUPON_LIST", i, "FAIZ_ORANI"))
					dibsCp.setFaizOrani(spin.get("COUPON_LIST", i, "FAIZ_ORANI").toBigDecimal());
				if (spin.existsAndNotBlank("COUPON_LIST", i, "DOVIZ_KURU"))
					dibsCp.setItfaKuru(spin.get("COUPON_LIST", i, "DOVIZ_KURU").toBigDecimal());
				dibsCp.setDurumKodu(DIBSConstants.DIBS_DURUM_KODU_GIRIS);
				session.save(dibsCp);

				spin.put("DIBS_CP_GUNC", i, "CP_OBJID", dibsCp.getObjid());
			}

			for (int i = 0; i < spin.getSize("ANUITE_LIST"); i++) {
				DIBSAnuiteDesc dibsAn = null;
				if (spin.existsAndNotBlank("ANUITE_LIST", i, "AN_OBJID"))
					dibsAn = DIBSUtil.getDibsAnbyObjid(spin.getAsString("ANUITE_LIST", i, "AN_OBJID"));
				else
					dibsAn = new DIBSAnuiteDesc();
				dibsAn.setIsinOid(dibsGunc.getIsinOid());
				dibsAn.setDibsDescOid(dibsDesc.getObjid());
				if (spin.existsAndNotBlank("ANUITE_LIST", i, "PAYMENT_DATE"))
					dibsAn.setPaymentDate(MKKDateTimeUtil.parseMKKDateFormattedString(spin.getAsString("ANUITE_LIST", i, "PAYMENT_DATE")));
				if (spin.existsAndNotBlank("ANUITE_LIST", i, "PAYMENT_RATE"))
					dibsAn.setPaymentRate(spin.get("ANUITE_LIST", i, "PAYMENT_RATE").toBigDecimal());
				if (spin.existsAndNotBlank("ANUITE_LIST", i, "CURRENCY_RATE"))
					dibsAn.setCurrencyRate(spin.get("ANUITE_LIST", i, "CURRENCY_RATE").toBigDecimal());

				session.saveOrUpdate(dibsAn);

				spin.put("DIBS_ANUITE", i, "AN_OBJID", dibsAn.getObjid());

			}

			session.flush();

			DIBSUtil.call_NOTIFICATION(spin, "1", ErrorConstants._0000_errorCode, "Mesaj başarıyla işlenmiştir.", true);

			// spin.put("PURPOSE", DIBSConstants.TM58_APPROVE_PURPOSE);
			// spin.put("SELECTION", "UPDATE");
			// SP appPrivilage = DIBSSecuritiesUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(spin);
			// if (appPrivilage.existsKey("AUTH_ID_OID")) {
			// TM58.processTM58_APPROVE(spin);
			// }
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spout;
	}

	@MksService(serviceName = MksServiceEnum.SECURITIES_TM56_NEW_SEC_DEFINITION)
	public static SP dibsInsertEntry(SP spin) throws KSPException {
		Session session = null;
		SP spout = new SP();
		SP privilage = DIBSUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(spin);
		if (privilage.isEmpty()) {
			throw new KSPException(ErrorConstants.MY04_errorCode, "Kullanıcının işlem yetkisi olmalıdır.");
		}
		try {
			session = HibernateUtil.getSession();
			String isinCode = spin.getAsString("ISIN");
			SP isinSp = DIBSUtil.getIsinByIsinCode(isinCode);

			if (isinSp == null)
				throw new KSPException(ErrorConstants.H049_errorCode, "ISIN kodu tanımlı olmalıdır", new String[] { isinCode });

			if (DIBSUtil.getDibsGuncByIsinOidDurumKodu(isinSp.getAsString("ISIN_OID"),
			        DIBSConstants.DIBS_DURUM_KODU_TANIMLAMA_GIRIS) != null)
				throw new KSPException(ErrorConstants.TM883_errorCode,
						"DIBS_UPDS listesinde aynı bilgilere sahip TG durum kodunda kayıt olmamalıdır.");

			if (DIBSUtil.getDibsDescByIsinOid(isinSp.getAsString("ISIN_OID")) != null)
				throw new KSPException(ErrorConstants.TM882_errorCode,
						"DIBS_DESC listesinde aynı ISIN'a ait olmamalıdır.");

			DIBSGuncelleme dibsGunc = new DIBSGuncelleme();

			String stripCode = spin.getAsString("STRIP_ISIN");
			if (stripCode.equals("")) {
				if (spin.getAsString("KIYMET_NEVI").equals("ANP") || spin.getAsString("KIYMET_NEVI").equals("KPN"))
					throw new KSPException(ErrorConstants.MY44_errorCode, "Kıymet Nev-i Anapara ya da Kupon ise STRIP ÜST ISIN KODU boş olamaz");
			}
			else {
				SP stripIsin = DIBSUtil.getIsinByIsinCode(stripCode);
				if (!stripIsin.existsKey("ISIN_OID"))
					throw new KSPException(ErrorConstants.H049_errorCode, "ISIN kodu tanımlı olmalıdır", new String[] { stripCode });
				if (DIBSUtil.isStripKiymetNevi(stripIsin.getAsString("ISIN_OID")))
					throw new KSPException(ErrorConstants.MY45_errorCode,
							"Kıymet Nev-i Anapara ya da Kupon olan ISIN, STRIP ÜST ISIN KODU olarak girilemez");

				dibsGunc.setStripIsinOid(stripIsin.getAsString("ISIN_OID"));
			}

			dibsGunc.setAciklama(spin.getAsString("ACIKLAMA"));
			if (spin.existsAndNotBlank("DIBS_TURU"))
				dibsGunc.setDibsTuru(DIBSUtil.getDibsTuruByCode(spin.getAsString("DIBS_TURU")).getObjid());
			dibsGunc.setDispSayGost(spin.getAsString("DISP_SAY_GOST"));
			dibsGunc.setDurumKodu(DIBSConstants.DIBS_DURUM_KODU_TANIMLAMA_GIRIS);

			if (spin.existsKey("FAIZ_ORANI") && !(spin.get("FAIZ_ORANI").toBigDecimal().compareTo(new BigDecimal(0)) == 0))
				dibsGunc.setFaizOrani(spin.get("FAIZ_ORANI").toBigDecimal());

			dibsGunc.setFaizOraniDegismezi(spin.getAsString("FAIZ_ORANI_DEGISMEZI"));
			dibsGunc.setFaizOraniTuru(spin.getAsString("FAIZ_ORANI_TURU"));
			dibsGunc.setFiyatlandirmaTabani(new BigDecimal(spin.getAsString("FIYATLANDIRMA_TABANI")));
			dibsGunc.setGecersizlikGost(spin.getAsString("GECERSIZLIK_GOST"));
			dibsGunc.setIhracTarihi(MKKDateTimeUtil.parseMKKDateFormattedString(spin.getAsString("IHRAC_TARIHI")));
			dibsGunc.setIsinOid(isinSp.getAsString("ISIN_OID"));

			if (spin.existsKey("ITFA_KURU") && !(spin.get("ITFA_KURU").toBigDecimal().compareTo(new BigDecimal(0)) == 0))
				dibsGunc.setItfaKuru(spin.get("ITFA_KURU").toBigDecimal());

			if (spin.existsKey("KIYMET_ADI"))
				dibsGunc.setKiymetAdi(spin.getAsString("KIYMET_ADI"));

			dibsGunc.setKiymetNevi(spin.getAsString("KIYMET_NEVI"));
			dibsGunc.setKuponSayisi(new BigDecimal(spin.getAsString("KUPON_SAYISI")));
			dibsGunc.setKuponSikligi(spin.getAsString("KUPON_SIKLIGI"));
			if (spin.existsKey("SATILMAZLIK_GOST"))
				dibsGunc.setSatilmazlikGost(spin.getAsString("SATILMAZLIK_GOST"));
			dibsGunc.setVergiOrani(new BigDecimal(spin.getAsString("VERGI_ORANI")));
			dibsGunc.setRecordStatus(KSPConstants.STATUS_ACTIVE);

			session.saveOrUpdate(dibsGunc);
			spin.put("DIBS_GUNC_OBJID", dibsGunc.getObjid());

			for (int i = 0; i < spin.getSize("COUPON_LIST"); i++) {
				DIBSCouponGuncelleme dibsCp = new DIBSCouponGuncelleme();
				dibsCp.setIsinOid(dibsGunc.getIsinOid());
				dibsCp.setBildGost(spin.getAsString("COUPON_LIST", i, "BILD_GOST"));
				dibsCp.setSilGost(spin.getAsString("COUPON_LIST", i, "SIL_GOST"));
				if (spin.existsAndNotBlank("COUPON_LIST", i, "FAIZ_ODEME_TARIHI"))
					dibsCp.setFaizOdemeTarihi(MKKDateTimeUtil.parseMKKDateFormattedString(spin.getAsString("COUPON_LIST", i, "FAIZ_ODEME_TARIHI")));
				if (spin.existsAndNotBlank("COUPON_LIST", i, "FAIZ_ORANI"))
					dibsCp.setFaizOrani(spin.get("COUPON_LIST", i, "FAIZ_ORANI").toBigDecimal());
				if (spin.existsAndNotBlank("COUPON_LIST", i, "DOVIZ_KURU"))
					dibsCp.setItfaKuru(spin.get("COUPON_LIST", i, "DOVIZ_KURU").toBigDecimal());
				dibsCp.setDurumKodu(DIBSConstants.DIBS_DURUM_KODU_TANIMLAMA_GIRIS);
				session.save(dibsCp);

				spin.put("DIBS_CP_GUNC", i, "CP_OBJID", dibsCp.getObjid());
			}

			for (int i = 0; i < spin.getSize("ANUITE_LIST"); i++) {
				DIBSAnuiteGuncelleme dibsAn = new DIBSAnuiteGuncelleme();
				dibsAn.setIsinOid(dibsGunc.getIsinOid());
				dibsAn.setDibsUpdsOid(dibsGunc.getObjid());
				if (spin.existsAndNotBlank("ANUITE_LIST", i, "PAYMENT_DATE"))
					dibsAn.setPaymentDate(MKKDateTimeUtil.parseMKKDateFormattedString(spin.getAsString("ANUITE_LIST", i, "PAYMENT_DATE")));
				if (spin.existsAndNotBlank("ANUITE_LIST", i, "PAYMENT_RATE"))
					dibsAn.setPaymentRate(spin.get("ANUITE_LIST", i, "PAYMENT_RATE").toBigDecimal());
				if (spin.existsAndNotBlank("ANUITE_LIST", i, "CURRENCY_RATE"))
					dibsAn.setCurrencyRate(spin.get("ANUITE_LIST", i, "CURRENCY_RATE").toBigDecimal());

				dibsAn.setOpStat(DIBSConstants.DIBS_DURUM_KODU_TANIMLAMA_GIRIS);

				session.saveOrUpdate(dibsAn);

				spin.put("DIBS_ANUITE", i, "AN_OBJID", dibsAn.getObjid());

			}

			session.flush();

			DIBSUtil.call_NOTIFICATION(spin, "1", ErrorConstants._0000_errorCode, "Mesaj başarıyla işlenmiştir.", true);

			spin.put("PURPOSE", DIBSConstants.TM58_APPROVE_DEFINION_PURPOSE);
			spin.put("SELECTION", "ENTER");
			SP appPrivilage = DIBSUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(spin);
			if (appPrivilage.existsKey("AUTH_ID_OID")) {
				TM58.processTM58_APPROVE(spin);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spout;
	}

}
