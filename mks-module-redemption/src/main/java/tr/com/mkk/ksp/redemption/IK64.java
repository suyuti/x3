package tr.com.mkk.ksp.redemption;

import java.math.BigDecimal;

import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.redemption.internal.RedemptionConstants;
import tr.com.mkk.ksp.redemption.internal.RedemptionUtil;
import tr.com.mkk.ksp.redemption.orm.OdemeBilgileri;
import tr.com.mkk.ksp.redemption.orm.OdemeYapilacakKiymet;
import tr.com.mkk.ksp.redemption.orm.OdemeYapilmayacaklar;

/**
 * @author mcopur
 *
 */
@Component(name = MksComponent.Redemption)
public class IK64 {

	@MksService(serviceName = MksServiceEnum.DIBS_ITFA_IK64_CREATE)
	public SP process(SP spin) throws KSPException {
		SP spout = new SP();
		Session session = null;
		SP newOdemeYapilacakKiymet = new SP();
		int orderSum = 0;
		try {
			session = HibernateUtil.getSession();
			SP temp = new SP();

			temp = new SP();
			temp.setServiceName(MksServiceEnum.DIBS_MENKULKIYMET_GET_DIBS_COUPONS_BY_SECCLASS_EKODEME_TARIHI);
			temp.put("SEC_CLASS_CODE", KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL);
			temp.put("EK_ODEME_TARIHI", new MKKDateTime(true).toDateString());
			temp = ServiceExecuter.execute(temp);

			for (int i = 0; i < temp.getSize("DC_LIST"); i++) {
				orderSum++;
				SP isinMicSp = new SP();
				isinMicSp.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
				isinMicSp.put("ISIN_OID", temp.getAsString("DC_LIST", i, "ISIN_OID"));
				isinMicSp.put("MIC", KSPConstants.MICS_XIST);
				isinMicSp = ServiceExecuter.execute(isinMicSp);

				OdemeYapilacakKiymet oldOdemeYapilacakKiymet = RedemptionUtil.getOdemeYapilacakKiymetByIsinAndVade(isinMicSp.getAsString("ISIN_MIC_OID"),
						temp.getAsString("DC_LIST", i, "FAIZ_ODEME_TARIHI"));
				RedemptionUtil.deleteOdemeYapilacakKiymet(isinMicSp.getAsString("ISIN_MIC_OID"), RedemptionConstants.ISLEM_TURU_EK_ODEME,
						new MKKDateTime(true).toDateString(), RedemptionConstants.ODEME_YAPILACAK_KIYMET_GIRIS);
				newOdemeYapilacakKiymet.clear();
				newOdemeYapilacakKiymet.put("ISIN_MIC_OID", oldOdemeYapilacakKiymet.getIsinMicOid());
				newOdemeYapilacakKiymet.put("VADE_TARIHI", new MKKDateTime(true).toDateString());
				newOdemeYapilacakKiymet.put("ISLEM_TURU", RedemptionConstants.ISLEM_TURU_EK_ODEME);
				newOdemeYapilacakKiymet.put("OP_STAT", RedemptionConstants.ODEME_YAPILACAK_KIYMET_GIRIS);
				newOdemeYapilacakKiymet.put("TCMB_RAPOR_FLAG", oldOdemeYapilacakKiymet.getTcmbRaporFlag() != null ? oldOdemeYapilacakKiymet.getTcmbRaporFlag() : "");
				newOdemeYapilacakKiymet.put("VARANT_SON_ISLEM_TARIH", oldOdemeYapilacakKiymet.getVarantSonIslemTarihi() != null ? oldOdemeYapilacakKiymet.getVarantSonIslemTarihi().toString() : "");
				newOdemeYapilacakKiymet.setServiceName(MksServiceEnum.DIBS_CREATE_ODEME_YAPILACAK_KIYMET);
				SP odemeYapilacakKiymetOid = ServiceExecuter.execute(newOdemeYapilacakKiymet);
				RedemptionUtil.deleteOdemeBilgileriIK64(odemeYapilacakKiymetOid.getAsString("OYK_OID"), oldOdemeYapilacakKiymet.getIsinMicOid());
				createDibsOdemeBilgileri(spin.getAsString("MESSAGE_OID"), oldOdemeYapilacakKiymet, odemeYapilacakKiymetOid.getAsString("OYK_OID"), oldOdemeYapilacakKiymet.getIsinMicOid(),
						temp.get("DC_LIST", i, "EK_ODEME_ORAN").toBigDecimal());
			}

			temp.setServiceName(MksServiceEnum.DIBS_MENKULKIYMET_GET_VDMK_COUPONS_BY_SECCLASS_EKODEME_TARIHI);
			temp.put("SEC_CLASS_CODE", KSPConstants.SECURITY_CLASS_CODE_VDK);
			temp.put("EK_ODEME_TARIHI", new MKKDateTime(true).toDateString());
			temp = ServiceExecuter.execute(temp);

			for (int i = 0; i < temp.getSize("VDMK_LIST"); i++) {
				orderSum++;
				SP isinMicSp = new SP();
				isinMicSp.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
				isinMicSp.put("ISIN_OID", temp.getAsString("VDMK_LIST", i, "ISIN_OID"));
				isinMicSp.put("MIC", KSPConstants.MICS_XIST);
				isinMicSp = ServiceExecuter.execute(isinMicSp);

				OdemeYapilacakKiymet oldOdemeYapilacakKiymet = RedemptionUtil.getOdemeYapilacakKiymetByIsinAndVade(isinMicSp.getAsString("ISIN_MIC_OID"),
						temp.getAsString("VDMK_LIST", i, "FAIZ_ODEME_TARIHI"));
				RedemptionUtil.deleteOdemeYapilacakKiymet(isinMicSp.getAsString("ISIN_MIC_OID"), RedemptionConstants.ISLEM_TURU_EK_ODEME,
						new MKKDateTime(true).toDateString(), RedemptionConstants.ODEME_YAPILACAK_KIYMET_GIRIS);
				newOdemeYapilacakKiymet.clear();
				newOdemeYapilacakKiymet.put("ISIN_MIC_OID", oldOdemeYapilacakKiymet.getIsinMicOid());
				newOdemeYapilacakKiymet.put("VADE_TARIHI", new MKKDateTime(true).toDateString());
				newOdemeYapilacakKiymet.put("ISLEM_TURU", RedemptionConstants.ISLEM_TURU_EK_ODEME);
				newOdemeYapilacakKiymet.put("OP_STAT", RedemptionConstants.ODEME_YAPILACAK_KIYMET_GIRIS);
				newOdemeYapilacakKiymet.put("TCMB_RAPOR_FLAG", oldOdemeYapilacakKiymet.getTcmbRaporFlag() != null ? oldOdemeYapilacakKiymet.getTcmbRaporFlag() : "");
				newOdemeYapilacakKiymet.put("VARANT_SON_ISLEM_TARIH", oldOdemeYapilacakKiymet.getVarantSonIslemTarihi() != null ? oldOdemeYapilacakKiymet.getVarantSonIslemTarihi().toString() : "");
				newOdemeYapilacakKiymet.setServiceName(MksServiceEnum.DIBS_CREATE_ODEME_YAPILACAK_KIYMET);
				SP odemeYapilacakKiymetOid = ServiceExecuter.execute(newOdemeYapilacakKiymet);
				RedemptionUtil.deleteOdemeBilgileriIK64(odemeYapilacakKiymetOid.getAsString("OYK_OID"), oldOdemeYapilacakKiymet.getIsinMicOid());
				createDibsOdemeBilgileri(spin.getAsString("MESSAGE_OID"), oldOdemeYapilacakKiymet, odemeYapilacakKiymetOid.getAsString("OYK_OID"), oldOdemeYapilacakKiymet.getIsinMicOid(),
						temp.get("VDMK_LIST", i, "EK_ODEME_ORAN").toBigDecimal());
			}

			session.flush();

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			spin.put(KSPConstants.JOB_QUERY_SIZE, orderSum);
		}
		return spout;
	}

	public static SP createDibsOdemeBilgileri(String messageOid, OdemeYapilacakKiymet oyk, String newObjid, String isinMicOid, BigDecimal ekOdemeOrani) throws KSPException {
		SP spout = new SP();
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			SP oldDibsOdemeBilgileri = RedemptionUtil.getOdemeBilgileri(oyk.getObjid());

			for (int i = 0; i < oldDibsOdemeBilgileri.getSize("LIST"); i++) {
				String refNo = RedemptionUtil.generateReferenceNo(RedemptionConstants.SEQUENCE_ODEME_BILGILERI);

				OdemeBilgileri newDibsOdemeBilgileri = new OdemeBilgileri();
				newDibsOdemeBilgileri.setIsinMicOid(isinMicOid);
				newDibsOdemeBilgileri.setRefNo(refNo);
				newDibsOdemeBilgileri.setOdemeYapilacakKiymet(
						(OdemeYapilacakKiymet) session.get(OdemeYapilacakKiymet.class, newObjid));
				newDibsOdemeBilgileri.setCsdAccIdOid(oldDibsOdemeBilgileri.getAsString("LIST", i, "ACCOUNT_OID"));
				newDibsOdemeBilgileri.setSubAccountOid(oldDibsOdemeBilgileri.getAsString("LIST", i, "SUBACCOUNT_OID"));
				newDibsOdemeBilgileri.setSecAddDefCodeOid(oldDibsOdemeBilgileri.getAsString("LIST", i, "ADD_DEF_CODE_OID"));
				newDibsOdemeBilgileri.setNominal(oldDibsOdemeBilgileri.get("LIST", i, "AMOUNT").toBigDecimal());
				if (oldDibsOdemeBilgileri.get("LIST", i, "OP_STAT").toString().equals(RedemptionConstants.ODEME_YAPILMAYACAK))
					newDibsOdemeBilgileri.setOpStat(RedemptionConstants.ODEME_YAPILMAYACAK);
				else
					newDibsOdemeBilgileri.setOpStat(RedemptionConstants.ODEME_BILGILERI_GIRIS);
				session.save(newDibsOdemeBilgileri);

				if (oldDibsOdemeBilgileri.get("LIST", i, "OP_STAT").toString().equals(RedemptionConstants.ODEME_YAPILMAYACAK))
					createDibsOdemeYapilmayacaklar(oldDibsOdemeBilgileri.getAsString("LIST", i, "REF_NO"), refNo, messageOid);

				session.flush();
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spout;
	}

	public static SP createDibsOdemeYapilmayacaklar(String oldRefNo, String newRefNo, String messageOid) throws KSPException {
		SP spout = new SP();
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			OdemeYapilmayacaklar oldOdemeYapılmayacaklar = RedemptionUtil.getOdemeYapilmayacak(RedemptionConstants.ODEME_BILGILERI_ONAY, oldRefNo);

			String odemeYapılacakKıymetRefNo = RedemptionUtil.getOdemeBilgisi(RedemptionConstants.ODEME_YAPILMAYACAK, newRefNo).getOdemeYapilacakKiymet().getRefNo();

			OdemeYapilmayacaklar newOdemeYapilmayacaklar = new OdemeYapilmayacaklar();
			newOdemeYapilmayacaklar.setIsinMicOid(oldOdemeYapılmayacaklar.getIsinMicOid());
			newOdemeYapilmayacaklar.setRefNo(odemeYapılacakKıymetRefNo);
			newOdemeYapilmayacaklar.setOpStat(RedemptionConstants.ODEME_BILGILERI_ONAY);
			newOdemeYapilmayacaklar.setIslemTuru(RedemptionConstants.ISLEM_TURU_EK_ODEME);
			newOdemeYapilmayacaklar.setMbrIdOid(oldOdemeYapılmayacaklar.getMbrIdOid());
			newOdemeYapilmayacaklar.setCsdAccIdOid(oldOdemeYapılmayacaklar.getCsdAccIdOid());
			newOdemeYapilmayacaklar.setSubAccountOid(oldOdemeYapılmayacaklar.getSubAccountOid());
			newOdemeYapilmayacaklar.setMsgOid(messageOid);
			newOdemeYapilmayacaklar.setMbrUserOid(oldOdemeYapılmayacaklar.getMbrUserOid());
			newOdemeYapilmayacaklar.setApFlag("A");
			newOdemeYapilmayacaklar.setOdemeBilgileriRefNo(newRefNo);
			newOdemeYapilmayacaklar.setAmount(oldOdemeYapılmayacaklar.getAmount());

			session.save(newOdemeYapilmayacaklar);
			session.flush();
		}

		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spout;
	}
}