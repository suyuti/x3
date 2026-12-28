package tr.com.mkk.ksp.dibs.presentation.aurora;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.SPUtil;
import tr.com.mkk.ksp.dibs.TM56;
import tr.com.mkk.ksp.dibs.internal.DIBSConstants;
import tr.com.mkk.ksp.dibs.internal.DIBSUtil;
import tr.com.mkk.ksp.dibs.orm.DIBSAnuiteDesc;
import tr.com.mkk.ksp.dibs.orm.DIBSCoupon;
import tr.com.mkk.ksp.dibs.orm.DIBSCouponGuncelleme;
import tr.com.mkk.ksp.dibs.orm.DIBSDesc;
import tr.com.mkk.ksp.dibs.orm.DIBSGuncelleme;
import tr.com.mkk.ksp.dibs.orm.DIBSTuru;
import tr.com.mkk.ksp.securities.orm.Isin;

public class TM56AU extends AuroraScreenUI {

	/**
	 * DIBS_EMKT_AURORA_MENKULKIYMET_TM56_PROCESS
	 * 
	 * @param inbag
	 * @return
	 * @throws CSException
	 */
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.DIBS_EMKT_AURORA_MENKULKIYMET_TM56_PROCESS, messagePurpose = AuroraPurposeEnum.PURPOSE_DIBS_EMKT_AURORA_MENKULKIYMET_TM56_PROCESS)
 public static CSBag dibsTM56Process(CSBag inbag) throws CSException {
		Session session = null;
		CSBag bagout = new CSBag();
		SP spout = new SP();

		try {
			session = HibernateUtil.getSession();

			String type = inbag.get("PROCESS_TYPE").toString();

			if (type.equals("PAGE_LOAD")) {
				Query<DIBSTuru> query_DT = session.createQuery("select dt from DIBSTuru dt ");

				DIBSTuru dt;
				List<DIBSTuru> list_DT = query_DT.list();
				for (int k = 0; k < list_DT.size(); k++) {
					dt = list_DT.get(k);
					bagout.put("DIBS_TURU_CMB_LIST", k, 0, dt.getObjid());
					bagout.put("DIBS_TURU_CMB_LIST", k, 1, dt.getDibsTuruDesc());
				}
			}

			String isinOid = "";
			SP isinSp = null;
			try {
				isinSp = DIBSUtil.getIsinByIsinCode(inbag.get("ISIN").toString());
				isinOid = isinSp.getAsString("ISIN_OID");
			}
			catch (Exception e) {
				ExceptionHandler.throwCSException("ISIN Kodu alımında hata!");
			}

			if (type.equals("LOAD")) {

				Query<DIBSGuncelleme> query = session.createQuery("select dg from DIBSGuncelleme dg where dg.durumKodu = :durumKodu and dg.isinOid = :isinOid ");
				query.setParameter("durumKodu", DIBSConstants.DIBS_DURUM_KODU_DUZELTME);
				query.setParameter("isinOid", isinOid);

				DIBSGuncelleme dibsGunc;
				List<DIBSGuncelleme> list = query.list();
				if (list.size() == 1) {
					dibsGunc = list.get(0);
					bagout.put("ISIN", isinSp.getAsString("ISIN"));
					bagout.put("FAIZ_ORANI_TURU", dibsGunc.getFaizOraniTuru());
					bagout.put("FAIZ_ORANI_DEGISMEZI", dibsGunc.getFaizOraniDegismezi());
					bagout.put("KIYMET_NEVI", dibsGunc.getKiymetNevi());
					bagout.put("ACIKLAMA", dibsGunc.getAciklama());
					bagout.put("GECERSIZLIK_GOST", dibsGunc.getGecersizlikGost());
					bagout.put("DISP_SAY_GOST", dibsGunc.getDispSayGost());
					bagout.put("SATILMAZLIK_GOST", dibsGunc.getSatilmazlikGost());
					bagout.put("VERGI_ORANI", dibsGunc.getVergiOrani() != null ? dibsGunc.getVergiOrani().toString() : "");
					bagout.put("KUPON_SAYISI", dibsGunc.getKuponSayisi().toString());
					bagout.put("KUPON_SIKLIGI", dibsGunc.getKuponSikligi());
					bagout.put("KIYMET_ADI", dibsGunc.getKiymetAdi());
					bagout.put("OBJID", dibsGunc.getObjid());

					if (dibsGunc.getStripIsinOid() != null) {
						SP stripSp = new SP();
						stripSp = DIBSUtil.getIsinByIsinOid(dibsGunc.getStripIsinOid());
						bagout.put("STRIP_ISIN", stripSp.getAsString("ISIN"));
					}
					else
						bagout.put("STRIP_ISIN", "");

					if (dibsGunc.getIhracTarihi() != null)
						bagout.put("IHRAC_TARIHI", MKKDateTimeUtil.formatAsMKKDate(dibsGunc.getIhracTarihi()));

					if (dibsGunc.getFiyatlandirmaTabani() != null)
						bagout.put("FIYATLANDIRMA_TABANI", dibsGunc.getFiyatlandirmaTabani().toString());

					if (dibsGunc.getDibsTuru() != null)
						bagout.put("DIBS_TURU", DIBSUtil.getDibsTuruByOid(dibsGunc.getDibsTuru()).getDibsTuruCode());
					else
						bagout.put("DIBS_TURU", "-1");

					if (dibsGunc.getItfaKuru() != null)
						bagout.put("ITFA_KURU", dibsGunc.getItfaKuru().toString());

					if (dibsGunc.getFaizOrani() != null)
						bagout.put("FAIZ_ORANI", dibsGunc.getFaizOrani().toString());

					Query<DIBSCouponGuncelleme> queryCouponGuncelleme = session.createQuery("select dcg from DIBSCouponGuncelleme dcg where dcg.isinOid = :isinOid ");
					queryCouponGuncelleme.setParameter("isinOid", isinOid);

					DIBSCouponGuncelleme dibsCpGunc;
					List<DIBSCouponGuncelleme> listDIBSCouponGuncelleme = queryCouponGuncelleme.list();
					for (int i = 0; i < listDIBSCouponGuncelleme.size(); i++) {
						dibsCpGunc = (DIBSCouponGuncelleme) listDIBSCouponGuncelleme.get(i);
						bagout.put("COUPON_LIST", i, "BILD_GOST", dibsCpGunc.getBildGost());
						bagout.put("COUPON_LIST", i, "SIL_GOST", dibsCpGunc.getSilGost());
						bagout.put("COUPON_LIST", i, "CP_OBJID", dibsCpGunc.getObjid());
						if (dibsCpGunc.getFaizOdemeTarihi() != null)
							bagout.put("COUPON_LIST", i, "FAIZ_ODEME_TARIHI", MKKDateTimeUtil.formatAsMKKDate(dibsCpGunc.getFaizOdemeTarihi()));

						if (dibsCpGunc.getFaizOrani() != null)
							bagout.put("COUPON_LIST", i, "FAIZ_ORANI", dibsCpGunc.getFaizOrani().toString());

						if (dibsCpGunc.getItfaKuru() != null)
							bagout.put("COUPON_LIST", i, "DOVIZ_KURU", dibsCpGunc.getItfaKuru().toString());
					}

					Query<DIBSAnuiteDesc> query2 = session.createQuery("select dba from DIBSAnuiteDesc dba where dba.isinOid = :isinOid ");
					query2.setParameter("isinOid", isinOid);

					DIBSAnuiteDesc dibsAnuite;
					List<DIBSAnuiteDesc> listDIBSAnuiteDesc = query2.list();
					for (int i = 0; i < listDIBSAnuiteDesc.size(); i++) {
						dibsAnuite = listDIBSAnuiteDesc.get(i);
						bagout.put("ANUITE_LIST", i, "AN_OBJID", dibsAnuite.getObjid());
						if (dibsAnuite.getPaymentDate() != null)
							bagout.put("ANUITE_LIST", i, "PAYMENT_DATE", dibsAnuite.getPaymentDate().toString());

						if (dibsAnuite.getPaymentRate() != null)
							bagout.put("ANUITE_LIST", i, "PAYMENT_RATE", dibsAnuite.getPaymentRate().toString());

						if (dibsAnuite.getCurrencyRate() != null)
							bagout.put("ANUITE_LIST", i, "CURRENCY_RATE", dibsAnuite.getCurrencyRate().toString());
					}
				}
				else {
					Query<DIBSDesc> queryDesc = session.createQuery("select dd from DIBSDesc dd where dd.isinOid = :isinOid ");
					queryDesc.setParameter("isinOid", isinOid);
					Isin isin = session.get(Isin.class, isinOid);
					List<DIBSDesc> listDIBSDesc = queryDesc.list();
					if (listDIBSDesc.size() == 1) {
						DIBSDesc dibsDesc = listDIBSDesc.get(0);
						bagout.put("ISIN", isinSp.getAsString("ISIN"));
						bagout.put("KIYMET_NEVI", dibsDesc.getKiymetNevi());
						bagout.put("FAIZ_ORANI_TURU", dibsDesc.getFaizOraniTuru());
						bagout.put("FAIZ_ORANI_DEGISMEZI", dibsDesc.getFaizOraniDegismezi());
						bagout.put("ACIKLAMA", dibsDesc.getAciklama());
						bagout.put("GECERSIZLIK_GOST", dibsDesc.getGecersizlikGost());
						bagout.put("DISP_SAY_GOST", dibsDesc.getDispSayGost());
						bagout.put("SATILMAZLIK_GOST", dibsDesc.getSatilmazlikGost());
						bagout.put("VERGI_ORANI", dibsDesc.getVergiOrani() != null ? dibsDesc.getVergiOrani().toString() : "");
						bagout.put("KUPON_SAYISI", isin.getKuponSayisi().toString());
						bagout.put("KUPON_SIKLIGI", dibsDesc.getKuponSikligi());
						bagout.put("KIYMET_ADI", dibsDesc.getKiymetAdi());
						bagout.put("OBJID", dibsDesc.getObjid());

						if (dibsDesc.getStripIsinOid() != null) {
							SP stripSp = new SP();
							stripSp = DIBSUtil.getIsinByIsinOid(dibsDesc.getStripIsinOid());
							bagout.put("STRIP_ISIN", stripSp.getAsString("ISIN"));
						}

						if (dibsDesc.getIhracTarihi() != null)
							bagout.put("IHRAC_TARIHI", MKKDateTimeUtil.formatAsMKKDate(dibsDesc.getIhracTarihi()));

						if (dibsDesc.getFiyatlandirmaTabani() != null)
							bagout.put("FIYATLANDIRMA_TABANI", dibsDesc.getFiyatlandirmaTabani().toString());

						if (dibsDesc.getDibsTuru() != null)
							bagout.put("DIBS_TURU", DIBSUtil.getDibsTuruByOid(dibsDesc.getDibsTuru()).getDibsTuruCode());
						else
							bagout.put("DIBS_TURU", "-1");

						if (dibsDesc.getItfaKuru() != null)
							bagout.put("ITFA_KURU", dibsDesc.getItfaKuru().toString());

						if (dibsDesc.getFaizOrani() != null)
							bagout.put("FAIZ_ORANI", dibsDesc.getFaizOrani().toString());

						Query<DIBSCoupon> queryDIBSCoupon = session.createQuery("select dc from DIBSCoupon dc where dc.isinOid = :isinOid ");
						queryDIBSCoupon.setParameter("isinOid", isinOid);

						DIBSCoupon dibsCp;
						List<DIBSCoupon> listDIBSCoupon = queryDIBSCoupon.list();
						for (int i = 0; i < listDIBSCoupon.size(); i++) {
							dibsCp = listDIBSCoupon.get(i);
							bagout.put("COUPON_LIST", i, "BILD_GOST", dibsCp.getBildGost());
							bagout.put("COUPON_LIST", i, "SIL_GOST", dibsCp.getSilGost());
							bagout.put("COUPON_LIST", i, "CP_OBJID", dibsCp.getObjid());

							if (dibsCp.getFaizOdemeTarihi() != null)
								bagout.put("COUPON_LIST", i, "FAIZ_ODEME_TARIHI", MKKDateTimeUtil.formatAsMKKDate(dibsCp.getFaizOdemeTarihi()));

							if (dibsCp.getFaizOrani() != null)
								bagout.put("COUPON_LIST", i, "FAIZ_ORANI", dibsCp.getFaizOrani().toString());

							if (dibsCp.getItfaKuru() != null)
								bagout.put("COUPON_LIST", i, "DOVIZ_KURU", dibsCp.getItfaKuru().toString());
						}

						Query<DIBSAnuiteDesc> query2 = session.createQuery("select dba from DIBSAnuiteDesc dba where dba.isinOid = :isinOid ");
						query2.setParameter("isinOid", isinOid);
						List<DIBSAnuiteDesc> list2 = query2.list();
						DIBSAnuiteDesc dibsAnuite;
						for (int i = 0; i < list2.size(); i++) {
							dibsAnuite = list2.get(i);
							bagout.put("ANUITE_LIST", i, "AN_OBJID", dibsAnuite.getObjid());
							if (dibsAnuite.getPaymentDate() != null)
								bagout.put("ANUITE_LIST", i, "PAYMENT_DATE", MKKDateTimeUtil.formatAsMKKDate(dibsAnuite.getPaymentDate()));

							if (dibsAnuite.getPaymentRate() != null)
								bagout.put("ANUITE_LIST", i, "PAYMENT_RATE", dibsAnuite.getPaymentRate().toString());

							if (dibsAnuite.getCurrencyRate() != null)
								bagout.put("ANUITE_LIST", i, "CURRENCY_RATE", dibsAnuite.getCurrencyRate().toString());
						}
					}
					else {
						bagout.put("ISIN", inbag.get("ISIN").toString());
					}
				}

				bagout.put("SEC_TYPE_CODE", isinSp.getAsString("DET_CLASS_CODE"));
			}
			else if (type.equals("UPDATE")) {

				Query<DIBSGuncelleme> query = session.createQuery("select dg from DIBSGuncelleme dg where dg.durumKodu = :durumKodu and dg.isinOid = :isinOid ");
				query.setParameter("durumKodu", DIBSConstants.DIBS_DURUM_KODU_DUZELTME);
				query.setParameter("isinOid", isinOid);

				List<DIBSGuncelleme> list = query.list();
				if (list.size() == 0) {
					Query<DIBSDesc> queryDIBSDesc = session.createQuery("select dd from DIBSDesc dd where dd.isinOid = :isinOid ");
					queryDIBSDesc.setParameter("isinOid", isinOid);
					List<DIBSDesc> listDIBSDesc = queryDIBSDesc.list();
					if (listDIBSDesc.size() == 0) {
						type = "INSERT";
					}
				}

				String purpose = "";
				if (type.equals("UPDATE")) {
					purpose = DIBSConstants.TM56_PURPOSE;
					SPUtil.copyCSBagIntoSP(inbag, spout);
					spout.putAll(createMessage(inbag, KSPConstants.KIYMET_TANIMLAMA, purpose));

					TM56.processTM56DibsUpdateEntry(spout);

					createSuccessScreenMessage(bagout, spout.getAsString("MESSAGE_ID"));
				}
				else if (type.equals("INSERT")) {
					purpose = DIBSConstants.TM56_INSERT_PURPOSE;

					SPUtil.copyCSBagIntoSP(inbag, spout);

					spout.putAll(createMessage(inbag, KSPConstants.KIYMET_TANIMLAMA, purpose));
					spout.setServiceName(MksServiceEnum.SECURITIES_TM56_NEW_SEC_DEFINITION);

					ServiceExecuter.execute(spout);
					createSuccessScreenMessage(bagout, spout.getAsString("MESSAGE_ID"));

				}
				else
					ExceptionHandler.throwCSException("Giriş veya Güncelleme dışında işlem yapılamaz.");
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return bagout;
	}

	/**
	 * DIBS_TURU combosunu dolduran servis. DIBS_EMKT_MENKULKIYMET_FILL_DIBS_TURU_COMBO
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.DIBS_EMKT_MENKULKIYMET_FILL_DIBS_TURU_COMBO, messagePurpose = AuroraPurposeEnum.PURPOSE_DIBS_EMKT_MENKULKIYMET_FILL_DIBS_TURU_COMBO)
 public static CSBag fillDibsTuruCombo(CSBag inBag) throws CSException {
		Session session = null;
		CSBag outBag = new CSBag();
		String secTypeOid = "", secTypeCode = "";
		try {
			if (inBag.existsBagKey("SEC_TYPE_OID") && !inBag.get("SEC_TYPE_OID").toString().equals(""))
				secTypeOid = inBag.get("SEC_TYPE_OID").toString();

			if (inBag.existsBagKey("SEC_TYPE_CODE") && !inBag.get("SEC_TYPE_CODE").toString().equals(""))
				secTypeCode = inBag.get("SEC_TYPE_CODE").toString();

			StringBuilder queryBuilder = new StringBuilder();
			if ("".equals(secTypeOid) && "".equals(secTypeCode))
				queryBuilder.append("select dt.dibsTuruCode, dt.dibsTuruDesc from DIBSTuru dt ");
			else {
				queryBuilder.append("select dt.dibsTuruCode, dt.dibsTuruDesc ");
				queryBuilder.append("  from DIBSSecTypeDibsTuruRels dsdr, DIBSTuru dt, SecType st ");
				queryBuilder.append(" where dsdr.secTypeOid = st.objid ");
				queryBuilder.append("   and dsdr.dibsTuruOid = dt.objid ");
			}

			if (StringUtils.isNotEmpty(secTypeOid))
				queryBuilder.append(" and st.objid = :secTypeOid ");

			if (StringUtils.isNotEmpty(secTypeCode))
				queryBuilder.append(" and st.secTypeCode = :secTypeCode ");

			queryBuilder.append(" order by dt.dibsTuruDesc ");

			session = HibernateUtil.getSession();

			Query<Object[]> query = session.createQuery(queryBuilder.toString());
			if (!secTypeOid.equals(""))
				query.setParameter("secTypeOid", secTypeOid);

			if (!secTypeCode.equals(""))
				query.setParameter("secTypeCode", secTypeCode);

			List<Object[]> list = query.list();
			for (int i = 0; i < list.size(); i++) {
				Object[] obj = list.get(i);
				outBag.put("LIST", i, 0, obj[0].toString());
				outBag.put("LIST", i, 1, obj[1].toString());
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}
}