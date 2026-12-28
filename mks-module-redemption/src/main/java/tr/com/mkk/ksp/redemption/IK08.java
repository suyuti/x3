package tr.com.mkk.ksp.redemption;

import java.math.BigDecimal;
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
import tr.com.mkk.ksp.redemption.internal.RedemptionConstants;
import tr.com.mkk.ksp.redemption.internal.RedemptionUtil;
import tr.com.mkk.ksp.redemption.orm.OdemeYapilacakKiymet;
import tr.com.mkk.ksp.redemption.orm.OdemeYapilacakKiymetMiktari;

@Component(name = MksComponent.Redemption)
public class IK08 implements KSPConstants, ErrorConstants {

	/**
	 * EMKT_NEW_DIBS_REDEMPTION
	 */
	@MksService(serviceName = MksServiceEnum.EMKT_NEW_DIBS_REDEMPTION)
	public SP newDibsRedemptionIsin(SP spIn) throws KSPException {
		SP spOut = new SP();
		Session session = null;
		try {
			String isin = spIn.getAsString("KIYMET_KODU");
			String vadeTarihi = spIn.getAsString("GERI_ODEME_TARIHI");
			String messageNo = spIn.getAsString("SORGU_NUMARASI");

			SP spIsinMic = RedemptionUtil.call_SECURITIES_GET_DEFINED_ISIN_MIC(isin, MICS_XIST);
			if (!spIsinMic.existsKey("ISIN_MIC_OID")) {
				throw new KSPException(H001_errorCode, "");
			}
			String isinMicOid = spIsinMic.getAsString("ISIN_MIC_OID");

			session = HibernateUtil.getSession();
			OdemeYapilacakKiymet odemeYapKiymet = new OdemeYapilacakKiymet();
			odemeYapKiymet.setRefNo(RedemptionUtil.generateReferenceNo(RedemptionConstants.SEQUENCE_ODEME_YAPILACAK_KIYMET));
			odemeYapKiymet.setIsinMicOid(isinMicOid);
			odemeYapKiymet.setVadeTarihi(MKKDateTimeUtil.formatDIBSDateEMKT(vadeTarihi));
			odemeYapKiymet.setIslemTuru(RedemptionConstants.ISLEM_TURU_ITFA);
			odemeYapKiymet.setOpStat(RedemptionConstants.ODEME_YAPILACAK_KIYMET_GIRIS);
			odemeYapKiymet.setTcmbRaporFlag(RedemptionConstants.TCMB_RAPOR_FLAG_FALSE);
			odemeYapKiymet.setMesajNo(messageNo);
			Date date = MKKDateTimeUtil.parseMKKDateFormattedString(new MKKDateTime(true).toDateString());
			odemeYapKiymet.setMesajTarihi(date);
			session.save(odemeYapKiymet);
			session.flush();

			Query<?> query = session.createQuery("select oyk from OdemeYapilacakKiymet as oyk " +
					"where oyk.opStat = :opStat " +
					"and oyk.mesajTarihi = to_date(:msgDate,'yyyymmdd') " +
					"and oyk.mesajNo = :msgNo ");
			query.setParameter("opStat", RedemptionConstants.ODEME_YAPILACAK_KIYMET_GIRIS);
			query.setParameter("msgDate", new MKKDateTime(true).toDateString());
			query.setParameter("msgNo", messageNo);
			List list = query.list();
			if (list.size() != 1)
				throw new KSPException(IK15_errorCode, "");

			String depoKodu = "";
			BigDecimal miktar;
			for (int k = 0; k < spIn.getSize("KIYMET_DEPO_BILGI_LIST"); k++) {
				if (!StringUtils.isEmpty(spIn.getAsString("KIYMET_DEPO_BILGI_LIST", k, "DEPO_KODU"))) {
					depoKodu = spIn.getAsString("KIYMET_DEPO_BILGI_LIST", k, "DEPO_KODU");
					if (spIn.get("KIYMET_DEPO_BILGI_LIST", k, "MIKTAR").toBigDecimal().compareTo(new BigDecimal(0)) == 1) {
						miktar = spIn.get("KIYMET_DEPO_BILGI_LIST", k, "MIKTAR").toBigDecimal();
						OdemeYapilacakKiymetMiktari kiymetMiktari = new OdemeYapilacakKiymetMiktari();
						kiymetMiktari.setDepoKodu(depoKodu);
						kiymetMiktari.setMiktar(miktar);
						kiymetMiktari.setOdemeYapilacakKiymet(odemeYapKiymet);
						session.save(kiymetMiktari);
						session.flush();
					}
				}
			}
			SP spService = new SP();
			spService.setServiceName(MksServiceEnum.EMKT_IK10_IDENTIFY_ITFA_HOLDERS);
			spService.put("ODEME_YAPILACAK_KIYMET_OID", odemeYapKiymet.getObjid());
			spService.put("MESSAGE_OID", spIn.getAsString("MESSAGE_OID"));
			spService.put("EMKT_GELEN_OBJID", spIn.getAsString("EMKT_GELEN_OBJID"));
			ServiceExecuter.execute(spService);
		}
		catch (KSPException e) {
			throw e;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spOut;
	}

	/**
	 * EMKT_NEW_DIBS_COUPON_PAYMENT
	 */
	@MksService(serviceName = MksServiceEnum.EMKT_NEW_DIBS_COUPON_PAYMENT)
	public SP newDibsCouponPaymentIsin(SP spIn) throws KSPException {
		SP spOut = new SP();
		Session session = null;
		try {
			spOut.put("MESSAGE_OID", spIn.getAsString("MESSAGE_OID"));

			String mbrID = spIn.get("SENDER_MEMBER").toString();
			String userCode = spIn.get("SENDER").toString();
			SP authBag = RedemptionUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(userCode, mbrID, KSPConstants.ITFA,
					RedemptionConstants.PURPOSE_NEW_DIBS_COUPON_PAYMENT);
			if (authBag.isEmpty()) {
				throw new KSPException(MY04_errorCode, "Mesajı gönderen kullanıcının yetkisi olmalıdır.");
			}
			String isin = spIn.getAsString("KIYMET_KODU");
			String vadeTarihi = spIn.getAsString("FAIZ_ODEME_TARIHI");
			String messageNo = spIn.getAsString("SORGU_NUMARASI");

			SP spIsinMic = RedemptionUtil.call_SECURITIES_GET_DEFINED_ISIN_MIC(isin, MICS_XIST);
			if (!spIsinMic.existsKey("ISIN_MIC_OID")) {
				throw new KSPException(H001_errorCode, "");
			}
			String isinMicOid = spIsinMic.getAsString("ISIN_MIC_OID");

			session = HibernateUtil.getSession();
			OdemeYapilacakKiymet odemeYapKiymet = new OdemeYapilacakKiymet();
			odemeYapKiymet.setRefNo(RedemptionUtil.generateReferenceNo(RedemptionConstants.SEQUENCE_ODEME_YAPILACAK_KIYMET));
			odemeYapKiymet.setIsinMicOid(isinMicOid);
			odemeYapKiymet.setVadeTarihi(MKKDateTimeUtil.formatDIBSDateEMKT(vadeTarihi));
			odemeYapKiymet.setIslemTuru(RedemptionConstants.ISLEM_TURU_KUPON);
			odemeYapKiymet.setOpStat(RedemptionConstants.ODEME_YAPILACAK_KIYMET_GIRIS);
			odemeYapKiymet.setTcmbRaporFlag(RedemptionConstants.TCMB_RAPOR_FLAG_FALSE);
			odemeYapKiymet.setMesajNo(messageNo);
			Date date = MKKDateTimeUtil.parseMKKDateFormattedString(new MKKDateTime(true).toDateString());
			odemeYapKiymet.setMesajTarihi(date);
			session.save(odemeYapKiymet);
			session.flush();

			Query<?> query = session.createQuery("select oyk from OdemeYapilacakKiymet as oyk " +
					"where oyk.opStat = :opStat " +
					"and oyk.mesajTarihi = to_date(:msgDate,'yyyymmdd') " +
					"and oyk.mesajNo = :msgNo ");
			query.setParameter("opStat", RedemptionConstants.ODEME_YAPILACAK_KIYMET_GIRIS);
			query.setParameter("msgDate", new MKKDateTime(true).toDateString());
			query.setParameter("msgNo", messageNo);
			List list = query.list();
			if (list.size() != 1)
				throw new KSPException(IK15_errorCode, "");

			String depoKodu = "";
			BigDecimal miktar;
			for (int k = 0; k < spIn.getSize("KIYMET_DEPO_BILGI_LIST"); k++) {
				if (!StringUtils.isEmpty(spIn.getAsString("KIYMET_DEPO_BILGI_LIST", k, "DEPO_KODU"))) {
					depoKodu = spIn.getAsString("KIYMET_DEPO_BILGI_LIST", k, "DEPO_KODU");
					if (spIn.get("KIYMET_DEPO_BILGI_LIST", k, "MIKTAR").toBigDecimal().compareTo(new BigDecimal(0)) == 1) {
						miktar = spIn.get("KIYMET_DEPO_BILGI_LIST", k, "MIKTAR").toBigDecimal();
						OdemeYapilacakKiymetMiktari kiymetMiktari = new OdemeYapilacakKiymetMiktari();
						kiymetMiktari.setDepoKodu(depoKodu);
						kiymetMiktari.setMiktar(miktar);
						kiymetMiktari.setOdemeYapilacakKiymet(odemeYapKiymet);
						session.save(kiymetMiktari);
						session.flush();
					}
				}
			}
			SP spService = new SP();
			spService.put("ODEME_YAPILACAK_KIYMET_OID", odemeYapKiymet.getObjid());
			spService.put("MESSAGE_OID", spIn.getAsString("MESSAGE_OID"));
			spService.put("EMKT_GELEN_OBJID", spIn.getAsString("EMKT_GELEN_OBJID"));
			spService.setServiceName(MksServiceEnum.EMKT_IK10_IDENTIFY_ITFA_HOLDERS);
			ServiceExecuter.execute(spService);
		}
		catch (KSPException e) {
			throw e;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spOut;
	}
}