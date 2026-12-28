package tr.com.mkk.ksp.dibs;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.dibs.internal.DIBSUtil;
import tr.com.mkk.ksp.dibs.orm.DIBSCoupon;
import tr.com.mkk.ksp.securities.orm.Isin;

/**
 * EMKT_DIBS_MENKULKIYMET_YENI_KUPON
 */
@Component(name = MksComponent.Dibs)
public class TM55 {

	@MksService(serviceName = MksServiceEnum.EMKT_DIBS_MENKULKIYMET_YENI_KUPON)
	public SP createDibsCoupon(SP spin) throws KSPException {

		SP spout = new SP();
		Session session = null;
		ArrayList faizOdemeTarihiListesi = null;
		int dateIndexInSortList = 0;

		try {

			session = HibernateUtil.getSession();

			faizOdemeTarihiListesi = new ArrayList();
			dateIndexInSortList = 0;

			for (int k = 0; k < spin.getSize("KUPON_BILGI_LIST"); k++) {
				faizOdemeTarihiListesi
						.add(new MKKDateTime(MKKDateTimeUtil.formatDIBSDateEMKT(spin.getAsString("KUPON_BILGI_LIST", k, "FAIZ_ODEME_TARIHI"))).toString());
			}
			Collections.sort(faizOdemeTarihiListesi);

			for (int i = 0; i < spin.getSize("KUPON_BILGI_LIST"); i++) {
				String kiymetKodu = spin.getAsString("KUPON_BILGI_LIST", i, "KIYMET_KODU").trim();
				String faizOdemeTarihi = spin.getAsString("KUPON_BILGI_LIST", i, "FAIZ_ODEME_TARIHI");
				String bildirildiGost = spin.getAsString("KUPON_BILGI_LIST", i, "BILDIRILDI_GOSTERGESI");
				String faizOrani = spin.getAsString("KUPON_BILGI_LIST", i, "FAIZ_ORANI");

				if (MKKDateTimeUtil.formatDIBSDateEMKT(faizOdemeTarihi).before(new MKKDateTime().getDateTime())) // Faiz
																						// Ödeme
																						// Tarihi
																						// güncel
																						// tarihten
																						// küçük
																						// olamaz.
					continue;

				SP kiymetSp = DIBSUtil.getIsinByIsinCode(kiymetKodu);

				if (!(kiymetSp.existsKey("ISIN") && !kiymetSp.getAsString("ISIN").equals("")))
					throw new KSPException(ErrorConstants.H049_errorCode, "ISIN kodu tanımlı olmalıdır.");

				String isinOid = kiymetSp.getAsString("ISIN_OID");
				Date faizOdemeTrh = MKKDateTimeUtil.formatDIBSDateEMKT(faizOdemeTarihi);

				Isin isin = session.get(Isin.class, isinOid);

				Query<?> query = session
						.createQuery("select dc from DIBSCoupon dc where dc.isinOid = :isinOid and dc.faizOdemeTarihi = :faizOdemeTarihi");
				query.setParameter("isinOid", isinOid);
				query.setParameter("faizOdemeTarihi", faizOdemeTrh);
				List list = query.list();

				if (list.size() > 0) {
					DIBSCoupon dibsCoupon = (DIBSCoupon) list.get(0);

					boolean doSwiftNotif = false;
					if ((StringUtils.isNotBlank(faizOrani) && dibsCoupon.getFaizOrani().compareTo(new BigDecimal(faizOrani)) != 0)
							|| (!MKKDateTimeUtil.isEqualsDate(new MKKDateTime(dibsCoupon.getFaizOdemeTarihi()), new MKKDateTime(faizOdemeTrh)))) {
						doSwiftNotif = true;
					}

					if (StringUtils.isNotBlank(faizOrani)) {
						dibsCoupon.setFaizOrani(new BigDecimal(faizOrani));
					}
					dibsCoupon.setFaizOdemeTarihi(faizOdemeTrh);
					dibsCoupon.setRelDibsCouponOid(dibsCoupon.getObjid());
					session.update(dibsCoupon);
					session.flush();

					if (doSwiftNotif) {

						dateIndexInSortList = faizOdemeTarihiListesi.indexOf(new MKKDateTime(dibsCoupon.getFaizOdemeTarihi()).toString());

						SP tempSP = new SP();
						tempSP.setServiceName(MksServiceEnum.SECURITIES_CREATE_ITFA_SWIFT_NOTIF_FOR_COUPON);
						tempSP.putAll(spin);
						tempSP.put("FAIZ_ODEME_TARIHI_ONCEKI",
								dateIndexInSortList == 0
										? (isin.getExportDate() != null
												? new MKKDateTime(isin.getExportDate().toString().substring(0, 10).replaceAll("-", "")).toString() : "")
										: faizOdemeTarihiListesi.get(dateIndexInSortList - 1).toString());
						tempSP.put("ISIN", kiymetKodu);
						tempSP.put("FAIZ_ORANI", dibsCoupon.getFaizOrani());
						tempSP.put("FAIZ_ODEME_TARIHI",
								dibsCoupon.getFaizOdemeTarihi() != null ? new MKKDateTime(dibsCoupon.getFaizOdemeTarihi()).toDateStringAs("-") : "");
						tempSP.put("ITFA_KURU", dibsCoupon.getItfaKuru());
						tempSP.put("ISIN_OID", dibsCoupon.getIsinOid());
						tempSP.put("KIYMET_SINIFI", KSPConstants.SECURITY_CLASS_CODE_DIBS);
						tempSP.put("DIBS_COUPON_NEW_OID", dibsCoupon.getObjid());
						tempSP.put("OP_STAT", KSPConstants.OP_STAT_GUNCELLEME);
						ServiceExecuter.execute(tempSP);
					}
				}
				else {
					DIBSCoupon dibsCoupon = new DIBSCoupon();
					dibsCoupon.setIsinOid(isinOid);
					dibsCoupon.setBildGost(bildirildiGost);
					dibsCoupon.setFaizOdemeTarihi(faizOdemeTrh);
					if (StringUtils.isNotBlank(faizOrani))
						dibsCoupon.setFaizOrani(new BigDecimal(faizOrani));
					dibsCoupon.setItfaKuru(new BigDecimal("0"));
					dibsCoupon.setRecordStatus(KSPConstants.STATUS_ACTIVE);
					session.save(dibsCoupon);
					session.flush();

					dateIndexInSortList = faizOdemeTarihiListesi.indexOf(new MKKDateTime(dibsCoupon.getFaizOdemeTarihi()).toString());

					SP tempSP = new SP();
					tempSP.setServiceName(MksServiceEnum.SECURITIES_CREATE_ITFA_SWIFT_NOTIF_FOR_COUPON);
					tempSP.putAll(spin);
					tempSP.put("FAIZ_ODEME_TARIHI_ONCEKI",
							dateIndexInSortList == 0
									? (isin.getExportDate() != null
											? new MKKDateTime(isin.getExportDate().toString().substring(0, 10).replaceAll("-", "")).toString() : "")
									: faizOdemeTarihiListesi.get(dateIndexInSortList - 1).toString());
					tempSP.put("ISIN", kiymetKodu);
					tempSP.put("FAIZ_ORANI", dibsCoupon.getFaizOrani());
					tempSP.put("FAIZ_ODEME_TARIHI",
							dibsCoupon.getFaizOdemeTarihi() != null ? new MKKDateTime(dibsCoupon.getFaizOdemeTarihi()).toDateStringAs("-") : "");
					tempSP.put("ITFA_KURU", dibsCoupon.getItfaKuru());
					tempSP.put("ISIN_OID", dibsCoupon.getIsinOid());
					tempSP.put("KIYMET_SINIFI", KSPConstants.SECURITY_CLASS_CODE_DIBS);
					tempSP.put("DIBS_COUPON_NEW_OID", dibsCoupon.getObjid());
					tempSP.put("OP_STAT", KSPConstants.OP_STAT_GUNCELLEME);
					ServiceExecuter.execute(tempSP);
				}
				session.flush();

				DIBSUtil.call_NOTIFICATION(spin, "1", ErrorConstants._0000_errorCode, "Mesaj başarıyla işlenmiştir.", true);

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