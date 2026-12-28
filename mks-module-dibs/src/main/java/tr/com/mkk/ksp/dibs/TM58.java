package tr.com.mkk.ksp.dibs;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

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
import tr.com.mkk.ksp.dibs.internal.DIBSConstants;
import tr.com.mkk.ksp.dibs.internal.DIBSUtil;
import tr.com.mkk.ksp.dibs.orm.DIBSAnuiteDesc;
import tr.com.mkk.ksp.dibs.orm.DIBSAnuiteGuncelleme;
import tr.com.mkk.ksp.dibs.orm.DIBSCoupon;
import tr.com.mkk.ksp.dibs.orm.DIBSCouponGuncelleme;
import tr.com.mkk.ksp.dibs.orm.DIBSDesc;
import tr.com.mkk.ksp.dibs.orm.DIBSGuncelleme;
import tr.com.mkk.ksp.dibs.orm.DIBSTuru;
import tr.com.mkk.ksp.securities.orm.Isin;

@Component(name = MksComponent.Dibs)
public class TM58 {

	/**
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.DIBS_MENKUL_KIYMET_TM58_EMKT_APPROVE)
	public static SP processTM58_APPROVE(SP spin) throws KSPException {

		Session session = null;
		SP spout = new SP();
		Iterator it = null;
		DIBSGuncelleme dibsGunc = null;

		ArrayList faizOdemeTarihiListesi = null;
		int dateIndexInSortList = 0;

		SP privilage = DIBSUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(spin);
		if (privilage.isEmpty()) {
			throw new KSPException(ErrorConstants.MY04_errorCode, "Kullanıcının işlem yetkisi olmalıdır.");
		}
		try {
			session = HibernateUtil.getSession();

			Query q_upds = session.createQuery("select dg from DIBSGuncelleme dg " +
					"where dg.objid = :objid ");
			q_upds.setParameter("objid", spin.getAsString("DIBS_GUNC_OBJID"));
			it = q_upds.iterate();
			if (it.hasNext())
				dibsGunc = (DIBSGuncelleme) it.next();
			else
				throw new KSPException(ErrorConstants.TM531_errorCode, "DIBS_UPDS listesinde aynı bilgilere sahip GR veya TG durum kodunda kayıt olmalıdır.");

			if (dibsGunc != null) {
				if (!(dibsGunc.getDurumKodu().equals(DIBSConstants.DIBS_DURUM_KODU_GIRIS) || dibsGunc.getDurumKodu().equals(DIBSConstants.DIBS_DURUM_KODU_TANIMLAMA_GIRIS)))
					throw new KSPException(ErrorConstants.TM531_errorCode,
							"DIBS_UPDS listesinde aynı bilgilere sahip GR veya TG durum kodunda kayıt olmalıdır.");

				SP isinSp = DIBSUtil.getIsinByIsinOid(dibsGunc.getIsinOid());
				// DIBS-143
				if (dibsGunc.getDibsTuru() != null) {
					String sqlStr = "select dt " +
							"from DIBSSecTypeDibsTuruRels dsdr, DIBSTuru dt, SecType st " +
							"where dsdr.secTypeOid = st.objid " +
							"and dsdr.dibsTuruOid = dt.objid " +
							"and st.secTypeCode = :secTypeCode ";
					Query<?> queryR = session.createQuery(sqlStr);
					queryR.setParameter("secTypeCode", isinSp.getAsString("DET_CLASS_CODE"));
					List listR = queryR.list();
					boolean correct = false;
					for (int i = 0; i < listR.size(); i++) {
						DIBSTuru dt = (DIBSTuru) listR.get(i);
						if (dt.getObjid().equals(dibsGunc.getDibsTuru())) {
							correct = true;
						}
					}
					if (!correct) {
						throw new KSPException(ErrorConstants.TM532_errorCode, "Kıymet türü dibs türü ile uyumlu olmalıdır.");
					}
				}

				String selection = spin.getAsString("SELECTION");

				dibsGunc.setDurumKodu(DIBSConstants.DIBS_DURUM_KODU_ONAY);
				session.update(dibsGunc);
				session.flush();

				DIBSDesc dibsDesc = null;
				if (selection.equals("UPDATE"))
					dibsDesc = DIBSUtil.getDibsDescByIsinOid(dibsGunc.getIsinOid());
				else // ENTER
					dibsDesc = new DIBSDesc();

				Isin isin = session.get(Isin.class, dibsGunc.getIsinOid());

				/**
				 * ISINS_IMICS_OP_LOGS tablosuna kayıt atılır.
				 */
				SP isinOpLogSP = new SP();
				isinOpLogSP.put("ISIN_MIC_OID", isin.getIsinsMics().getObjid());
				isinOpLogSP.put("MSG_ID_OID", spin.getAsString("MESSAGE_OID"));
				isinOpLogSP.put("LOG_FIELD_NAME", "KUPON_SAYISI");
				isinOpLogSP.put("OLD_VALUE", (null != isin.getKuponSayisi() ? isin.getKuponSayisi().toString() : ""));
				isinOpLogSP.put("NEW_VALUE", dibsGunc.getKuponSayisi());
				isinOpLogSP.setServiceName(MksServiceEnum.CREATE_ISINS_IMICS_OP_LOG);
				ServiceExecuter.execute(isinOpLogSP);

				dibsDesc.setAciklama(dibsGunc.getAciklama());
				dibsDesc.setDibsTuru(dibsGunc.getDibsTuru());
				dibsDesc.setDispSayGost(dibsGunc.getDispSayGost());
				dibsDesc.setFaizOrani(dibsGunc.getFaizOrani());
				dibsDesc.setIsinOid(dibsGunc.getIsinOid());

				dibsDesc.setFaizOraniDegismezi(dibsGunc.getFaizOraniDegismezi());
				dibsDesc.setFaizOraniTuru(dibsGunc.getFaizOraniTuru());
				dibsDesc.setFiyatlandirmaTabani(dibsGunc.getFiyatlandirmaTabani());
				dibsDesc.setGecersizlikGost(dibsGunc.getGecersizlikGost());
				dibsDesc.setIhracTarihi(dibsGunc.getIhracTarihi());
				dibsDesc.setItfaKuru(dibsGunc.getItfaKuru());

				dibsDesc.setKiymetAdi(dibsGunc.getKiymetAdi());
				dibsDesc.setKiymetNevi(dibsGunc.getKiymetNevi());
				dibsDesc.setKuponSikligi(dibsGunc.getKuponSikligi());
				dibsDesc.setSatilmazlikGost(dibsGunc.getSatilmazlikGost());
				// dibsDesc.setVadeTarihi(dibsGunc.getVadeTarihi());
				dibsDesc.setVergiOrani(dibsGunc.getVergiOrani());
				dibsDesc.setStripIsinOid(dibsGunc.getStripIsinOid());
				session.saveOrUpdate(dibsDesc);

				isin.setKuponSayisi(dibsGunc.getKuponSayisi());
				session.update(isin);

				session.flush();

				HashMap relDibsCouponOidMap = new HashMap();
				Query<?> query = session.createQuery("select dc from DIBSCoupon dc " +
						"where dc.isinOid = :isinOid ");
				query.setParameter("isinOid", dibsDesc.getIsinOid());
				List list = query.list();
				for (int k = 0; k < list.size(); k++) {
					DIBSCoupon dibsCp = (DIBSCoupon) list.get(k);
					dibsCp.setRecordStatus(KSPConstants.STATUS_DELETED);
					session.update(dibsCp);

					relDibsCouponOidMap.put(dibsCp.getFaizOdemeTarihi(), dibsCp.getObjid());
				}
				session.flush();

				faizOdemeTarihiListesi = new ArrayList();
				dateIndexInSortList = 0;

				SP dibsCPGuncSP = new SP();
				Query<?> queryDibsCP = session
						.createQuery("select dcg from DIBSCouponGuncelleme dcg where dcg.isinOid = :isinOid and dcg.durumKodu = :durumKodu ");
				queryDibsCP.setParameter("isinOid", isin.getObjid());

				if (selection.equals("UPDATE"))
					queryDibsCP.setParameter("durumKodu", DIBSConstants.DIBS_DURUM_KODU_GIRIS);
				else if (selection.equals("ENTER"))
					queryDibsCP.setParameter("durumKodu", DIBSConstants.DIBS_DURUM_KODU_TANIMLAMA_GIRIS);

				List listDibsCP = queryDibsCP.list();
				for (int i = 0; i < listDibsCP.size(); i++) {
					DIBSCouponGuncelleme dibsCpGunc = (DIBSCouponGuncelleme) listDibsCP.get(i);
					dibsCPGuncSP.put("DIBS_COUPON_GUNC_LIST", i, "FAIZ_ODEME_TARIHI",
							MKKDateTimeUtil.formatAsMKKDate(dibsCpGunc.getFaizOdemeTarihi()));
					dibsCPGuncSP.put("DIBS_COUPON_GUNC_LIST", i, "OBJID", dibsCpGunc.getObjid());
				}

				for (int k = 0; k < dibsCPGuncSP.getSize("DIBS_COUPON_GUNC_LIST"); k++) {
					faizOdemeTarihiListesi.add(new MKKDateTime(dibsCPGuncSP.existsAndNotEmpty("DIBS_COUPON_GUNC_LIST", k, "FAIZ_ODEME_TARIHI")
							? dibsCPGuncSP.getAsString("DIBS_COUPON_GUNC_LIST", k, "FAIZ_ODEME_TARIHI")
							: spin.getAsString("COUPON_LIST", k, "FAIZ_ODEME_TARIHI")).toString());
				}
				Collections.sort(faizOdemeTarihiListesi);

				for (int l = 0; l < dibsCPGuncSP.getSize("DIBS_COUPON_GUNC_LIST"); l++) {
					DIBSCouponGuncelleme dibsCpGunc = session.get(DIBSCouponGuncelleme.class,
							dibsCPGuncSP.getAsString("DIBS_COUPON_GUNC_LIST", l, "OBJID"));

					dibsCpGunc.setDurumKodu(DIBSConstants.DIBS_DURUM_KODU_ONAY);
					dibsCpGunc.setRecordStatus(KSPConstants.STATUS_ACTIVE);
					session.update(dibsCpGunc);

					DIBSCoupon dibsCp = new DIBSCoupon();
					dibsCp.setIsinOid(dibsCpGunc.getIsinOid());
					dibsCp.setBildGost(dibsCpGunc.getBildGost());
					dibsCp.setFaizOdemeTarihi(dibsCpGunc.getFaizOdemeTarihi());
					dibsCp.setFaizOrani(dibsCpGunc.getFaizOrani());
					dibsCp.setItfaKuru(dibsCpGunc.getItfaKuru());
					dibsCp.setSilGost(dibsCpGunc.getSilGost());
					dibsCp.setRelDibsCouponOid(relDibsCouponOidMap.get(dibsCp.getFaizOdemeTarihi()) == null ? ""
							: relDibsCouponOidMap.get(dibsCp.getFaizOdemeTarihi()).toString());
					dibsCp.setRecordStatus(KSPConstants.STATUS_ACTIVE);
					session.save(dibsCp);
					session.flush();

					SP tempSP = new SP();
					tempSP.setServiceName(MksServiceEnum.SECURITIES_CREATE_ITFA_SWIFT_NOTIF_FOR_COUPON);
					tempSP.putAll(spin);

					dateIndexInSortList = faizOdemeTarihiListesi.indexOf(new MKKDateTime(dibsCp.getFaizOdemeTarihi()).toString());

					tempSP.put("FAIZ_ORANI", dibsCp.getFaizOrani());
					tempSP.put("FAIZ_ODEME_TARIHI_ONCEKI",
							dateIndexInSortList == 0
									? (isin.getExportDate() != null
											? new MKKDateTime(isin.getExportDate().toString().substring(0, 10).replaceAll("-", "")).toString() : "")
									: faizOdemeTarihiListesi.get(dateIndexInSortList - 1).toString());
					tempSP.put("FAIZ_ODEME_TARIHI",
							dibsCp.getFaizOdemeTarihi() != null ? new MKKDateTime(dibsCp.getFaizOdemeTarihi()).toDateStringAs("-") : "");
					tempSP.put("ITFA_KURU", dibsCp.getItfaKuru());
					tempSP.put("ISIN_OID", dibsCp.getIsinOid());
					tempSP.put("KIYMET_SINIFI", KSPConstants.SECURITY_CLASS_CODE_DIBS);
					tempSP.put("DIBS_COUPON_NEW_OID", dibsCp.getObjid());
					tempSP.put("OP_STAT", KSPConstants.OP_STAT_GUNCELLEME);
					ServiceExecuter.execute(tempSP);

				}

				if (selection.equals("ENTER")) {

					SP tempSP = new SP();
					String secClassCode = DIBSUtil.getSecClassBySecTypeCode(isin.getDetClassCode()).getAsString("SEC_CLASS_CODE");
					tempSP.setServiceName(MksServiceEnum.SECURITIES_CREATE_ITFA_SWIFT_NOTIF_FOR_ISIN);
					tempSP.putAll(spin);
					tempSP.put("VADE_TARIHI", isin.getVadesi() != null ? isin.getVadesi() : "");
					tempSP.put("ISIN_VADESI_NEW", isin.getVadesi() != null ? isin.getVadesi() : "");
					tempSP.put("ISIN_VADESI_OLD", isinSp.existsAndNotEmpty("VADESI") ? isinSp.getAsString("VADESI") : "");
					tempSP.put("SEC_CLASS_CODE_NEW", secClassCode);
					tempSP.put("SEC_CLASS_CODE_OLD", "");
					tempSP.put("SEC_CLASS_CODE", secClassCode);
					tempSP.put("ISIN_OID", isin.getObjid());
					tempSP.put("ISIN", isin.getIsin());
					tempSP.put("KIYMET_SINIFI", KSPConstants.SECURITY_CLASS_CODE_DIBS);
					tempSP.put("FAIZ_ODEME_TARIHI", new MKKDateTime(isin.getVadesi()).toDateStringAs("-"));
					tempSP.put("OP_STAT", KSPConstants.OP_STAT_GIRIS);
					ServiceExecuter.execute(tempSP);

					Query<DIBSAnuiteGuncelleme> queryDibsAnuite = session.createQuery("select d from DIBSAnuiteGuncelleme d where d.isinOid = :isinOid and d.opStat = :durumKodu ");
					queryDibsAnuite.setParameter("durumKodu", DIBSConstants.DIBS_DURUM_KODU_TANIMLAMA_GIRIS);
					queryDibsAnuite.setParameter("isinOid", isin.getObjid());

					List<DIBSAnuiteGuncelleme> listDIBSAnuiteGuncelleme = queryDibsAnuite.list();

					DIBSAnuiteGuncelleme dibsAnuiteGunc;

					for (int i = 0; i < listDIBSAnuiteGuncelleme.size(); i++) {
						dibsAnuiteGunc = (DIBSAnuiteGuncelleme) listDIBSAnuiteGuncelleme.get(i);

						dibsAnuiteGunc.setOpStat(DIBSConstants.DIBS_DURUM_KODU_ONAY);
						session.update(dibsAnuiteGunc);

						dibsDesc = DIBSUtil.getDibsDescByIsinOid(dibsGunc.getIsinOid());

						DIBSAnuiteDesc dibsAnDesc = new DIBSAnuiteDesc();
						dibsAnDesc.setCurrencyRate(dibsAnuiteGunc.getCurrencyRate());
						dibsAnDesc.setIsinOid(dibsAnuiteGunc.getIsinOid());
						dibsAnDesc.setDibsDescOid(dibsDesc.getObjid());
						dibsAnDesc.setPaymentDate(dibsAnuiteGunc.getPaymentDate());
						dibsAnDesc.setPaymentRate(dibsAnuiteGunc.getPaymentRate());
						dibsAnDesc.setRecordStatus(KSPConstants.STATUS_ACTIVE);
						session.save(dibsAnDesc);
						session.flush();

					}
					/**
					 * ISINS_IMICS_OP_LOGS tablosuna kayıt atılır.
					 */
					isinOpLogSP.put("ISIN_OID", isin.getObjid());
					isinOpLogSP.put("ISIN_MIC_OID", isin.getIsinsMics().getObjid());
					isinOpLogSP.put("MSG_ID_OID", spin.getAsString("MESSAGE_OID"));
					isinOpLogSP.put("LOG_FIELD_NAME", "RECORD_STATUS");
					isinOpLogSP.put("OLD_VALUE", "");
					isinOpLogSP.put("NEW_VALUE", "TANIMLANDI");
					isinOpLogSP.setServiceName(MksServiceEnum.CREATE_ISINS_IMICS_OP_LOG);
					ServiceExecuter.execute(isinOpLogSP);
				}

			}
			DIBSUtil.call_NOTIFICATION(spin, "1", ErrorConstants._0000_errorCode, "Mesaj başarıyla işlenmiştir.", true);
		}
		catch (Exception e)

		{
			ExceptionHandler.throwException(e);
		}
		finally

		{
			HibernateUtil.closeIterator(it);

		}
		return spout;

	}

	public static SP processTM58_CANCEL(SP spin) throws KSPException {
		Session session = null;
		SP spout = new SP();
		Iterator it = null;
		DIBSGuncelleme dibsGunc = null;

		SP privilage = DIBSUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(spin);
		if (privilage.isEmpty()) {
			throw new KSPException(ErrorConstants.MY04_errorCode, "Kullanıcının işlem yetkisi olmalıdır.");
		}
		try {
			session = HibernateUtil.getSession();

			Query q_upds = session.createQuery("select dg from DIBSGuncelleme dg " +
					"where dg.objid = :objid ");
			q_upds.setParameter("objid", spin.getAsString("DIBS_GUNC_OBJID"));
			it = q_upds.iterate();
			if (it.hasNext())
				dibsGunc = (DIBSGuncelleme) it.next();
			else
				throw new KSPException(ErrorConstants.TM531_errorCode, "DIBS_UPDS listesinde aynı bilgilere sahip GR veya TG durum kodunda kayıt olmalıdır.");

			if (dibsGunc != null) {
				if (!(dibsGunc.getDurumKodu().equals(DIBSConstants.DIBS_DURUM_KODU_GIRIS) || dibsGunc.getDurumKodu().equals(DIBSConstants.DIBS_DURUM_KODU_TANIMLAMA_GIRIS)))
					throw new KSPException(ErrorConstants.TM531_errorCode,
							"DIBS_UPDS listesinde aynı bilgilere sahip GR veya TG durum kodunda kayıt olmalıdır.");

				dibsGunc.setDurumKodu(DIBSConstants.DIBS_DURUM_KODU_IPTAL);
				dibsGunc.setRecordStatus(KSPConstants.STATUS_ACTIVE);
				session.update(dibsGunc);

				Query<?> query = session.createQuery("select dcg from DIBSCouponGuncelleme dcg " +
						"where dcg.isinOid = :isinOid ");
				query.setParameter("isinOid", dibsGunc.getIsinOid());
				List list = query.list();
				for (int k = 0; k < list.size(); k++) {
					DIBSCouponGuncelleme dibsCpGunc = (DIBSCouponGuncelleme) list.get(k);
					dibsCpGunc.setDurumKodu(DIBSConstants.DIBS_DURUM_KODU_IPTAL);
					dibsCpGunc.setRecordStatus(KSPConstants.STATUS_ACTIVE);
					session.update(dibsCpGunc);
				}

				query = session.createQuery("select dag from DIBSAnuiteGuncelleme dag " +
						"where dag.isinOid = :isinOid ");
				query.setParameter("isinOid", dibsGunc.getIsinOid());
				List listAn = query.list();
				for (int k = 0; k < listAn.size(); k++) {
					DIBSAnuiteGuncelleme dibsAnGunc = (DIBSAnuiteGuncelleme) listAn.get(k);
					dibsAnGunc.setOpStat(DIBSConstants.DIBS_DURUM_KODU_IPTAL);
					dibsAnGunc.setRecordStatus(KSPConstants.STATUS_ACTIVE);
					session.update(dibsAnGunc);
				}

				session.flush();
			}
			DIBSUtil.call_NOTIFICATION(spin, "1", ErrorConstants._0000_errorCode, "Mesaj başarıyla işlenmiştir.", true);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);

		}
		return spout;
	}

	public static SP processTM58_CORRECT(SP spin) throws KSPException {
		Session session = null;
		SP spout = new SP();
		Iterator it = null;
		DIBSGuncelleme dibsGunc = null;

		SP privilage = DIBSUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(spin);
		if (privilage.isEmpty()) {
			throw new KSPException(ErrorConstants.MY04_errorCode, "Kullanıcının işlem yetkisi olmalıdır.");
		}
		try {
			session = HibernateUtil.getSession();
			Query q_upds = session.createQuery("select dg from DIBSGuncelleme dg " +
					"where dg.objid = :objid ");
			q_upds.setParameter("objid", spin.getAsString("DIBS_GUNC_OBJID"));
			it = q_upds.iterate();
			if (it.hasNext())
				dibsGunc = (DIBSGuncelleme) it.next();
			else
				throw new KSPException(ErrorConstants.TM531_errorCode, "DIBS_UPDS listesinde aynı bilgilere sahip GR durum kodunda kayıt olmalıdır.");

			if (dibsGunc != null) {
				if (!dibsGunc.getDurumKodu().equals(DIBSConstants.DIBS_DURUM_KODU_GIRIS))
					throw new KSPException(ErrorConstants.TM531_errorCode,
							"DIBS_UPDS listesinde aynı bilgilere sahip GR durum kodunda kayıt olmalıdır.");

				dibsGunc.setDurumKodu(DIBSConstants.DIBS_DURUM_KODU_DUZELTME);
				dibsGunc.setRecordStatus(KSPConstants.STATUS_ACTIVE);
				session.update(dibsGunc);

				Query<?> query = session.createQuery("select dcg from DIBSCouponGuncelleme dcg " +
						"where dcg.isinOid = :isinOid ");
				query.setParameter("isinOid", dibsGunc.getIsinOid());
				List list = query.list();
				for (int k = 0; k < list.size(); k++) {
					DIBSCouponGuncelleme dibsCpGunc = (DIBSCouponGuncelleme) list.get(k);
					dibsCpGunc.setDurumKodu(DIBSConstants.DIBS_DURUM_KODU_DUZELTME);
					dibsCpGunc.setRecordStatus(KSPConstants.STATUS_ACTIVE);
					session.update(dibsCpGunc);
				}
				session.flush();
			}
			DIBSUtil.call_NOTIFICATION(spin, "1", ErrorConstants._0000_errorCode, "Mesaj başarıyla işlenmiştir.", true);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);

		}
		return spout;
	}
}