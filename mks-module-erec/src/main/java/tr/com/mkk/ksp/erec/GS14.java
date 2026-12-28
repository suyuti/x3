package tr.com.mkk.ksp.erec;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACIKLAMA;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AE_BASLANGIC_TARIHI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AE_BITIS_TARIHI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AE_IFA_BASLANGIC_TARIHI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AE_IFA_BITIS_TARIHI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AE_VAZGECME_SON_TARIHI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BORSA_ISLEM_SIRASI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CP_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EK_ODEME_ORAN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EK_ODEME_TARIH;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FAIZ_ODEME_TARIHI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IFA_KURU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IFA_ODEME_MIKTARI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IHRACCI_UYE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INDEX;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INSTALMENT_COUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ITFA_ODM_KATSAYI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KIYMET_NEVI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KUPON_SAYISI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KURUL_KARAR_TOPLANTI_TARIHI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ODEME_BILGILERI_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ODEME_ORANI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PRIM_ORANI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PROCESS_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PROJE_ADI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SATIS_VAASI_BASVURU_SURESI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SELECTED;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SWIFT_PROCESS_REF;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TAKSITLI_IFA_ODEME_TARIHI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TAKSITLI_ODEME_BILGILERI_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TE_IFA_BASLANGIC_TARIHI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TE_IFA_BITIS_TARIHI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TE_ODEME_TARIHI;

import java.math.BigDecimal;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.erec.internal.ErecConstants;
import tr.com.mkk.ksp.erec.internal.ErecUtil;
import tr.com.mkk.ksp.erec.orm.GmsCouponDesc;
import tr.com.mkk.ksp.erec.orm.GmsDesc;
import tr.com.mkk.ksp.securities.orm.TaksitliItfaEntries;

/**
 * @author scelik
 *
 */

@Component(name = MksComponent.Erec)
public class GS14 {
	
	public static SP process(SP spin) throws KSPException {

		Session session = null;
		SP spout = new SP();

		String isinCode = spin.getAsString(PARAM_KEY_ISIN);
		String ihracciUye = spin.getAsString(PARAM_KEY_IHRACCI_UYE);
		String projectCode = null != spin.getAsString(PARAM_KEY_PROJE_ADI) ? spin.getAsString(PARAM_KEY_PROJE_ADI) : "";
		String type = spin.getAsString(PARAM_KEY_PROCESS_TYPE);
		String aeBaslangicTarihi = spin.getAsString(PARAM_KEY_AE_BASLANGIC_TARIHI);
		String aeBitisTarihi = spin.getAsString(PARAM_KEY_AE_BITIS_TARIHI);
		String aeIfaBaslangicTarihi = spin.getAsString(PARAM_KEY_AE_IFA_BASLANGIC_TARIHI);
		String aeIfaBitisTarihi = spin.getAsString(PARAM_KEY_AE_IFA_BITIS_TARIHI);
		String teIfaBaslangicTarihi = spin.getAsString(PARAM_KEY_TE_IFA_BASLANGIC_TARIHI);
		String teIfaBitisTarihi = spin.getAsString(PARAM_KEY_TE_IFA_BITIS_TARIHI);
		int kuponSayisi = StringUtils.isNotBlank(spin.getAsString(PARAM_KEY_KUPON_SAYISI)) ? spin.get(PARAM_KEY_KUPON_SAYISI).toInteger() : 0;

		try {
			session = HibernateUtil.getSession();

			SP isinSp = new SP();
			isinSp.put(PARAM_KEY_ISIN, isinCode);
			isinSp.setServiceName(MksServiceEnum.SECURITIES_GET_ISIN);
			isinSp = ServiceExecuter.execute(isinSp);

			if (!isinSp.existsKey(PARAM_KEY_ISIN_OID))
				throw new KSPException(ErrorConstants.H049_errorCode, "ISIN kodu tanımlı olmalıdır", new String[] { isinCode });

			String isinOid = isinSp.getAsString(PARAM_KEY_ISIN_OID);

			SP memberSp = new SP();
			memberSp.put(PARAM_KEY_MEMBER_ID, ihracciUye);
			memberSp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			memberSp = ServiceExecuter.execute(memberSp);

			if (!memberSp.existsKey(PARAM_KEY_MBR_OID))
				throw new KSPException(ErrorConstants.TM413_errorCode, "Üye kodu tanımlı olmalıdır.");

			if (type.equals(ErecConstants.GMS_NEW)) {
				String[] opStatList = new String[] { ErecConstants.OP_STAT_GIRIS, ErecConstants.OP_STAT_GIRIS_ONAY };
				GmsDesc gms = ErecUtil.getGMSIsinDetails(projectCode, isinCode, opStatList, ErecConstants.OP_TYPE_AKTIF);
				if (gms != null)
					throw new KSPException(ErrorConstants.GS011_errorCode, "GMS_DESC listelerinde ISIN kodu için  durum kodu GR/ON olan kayıt olmamalıdır.");
			}
			else if (type.equals(ErecConstants.GMS_UPDATE)) {
				String[] opStatList = new String[] { ErecConstants.OP_STAT_GUNCELLEME };
				GmsDesc gms = ErecUtil.getGMSIsinDetails(projectCode, isinCode, opStatList, ErecConstants.OP_TYPE_AKTIF);
				if (gms != null)
					throw new KSPException(ErrorConstants.GS014_errorCode, "GMS_DESC listelerinde ISIN kodu için  durum kodu GN olan kayıt olmamalıdır.");
			}

			if (type.equals(ErecConstants.GMS_NEW) || type.equals(ErecConstants.GMS_UPDATE)) {
				if (!(MKKDateTimeUtil.isBeforeDate(new MKKDateTime(aeBaslangicTarihi), new MKKDateTime(aeBitisTarihi))))
					throw new KSPException(ErrorConstants.GS50_errorCode, "Asli Edim Başlangıç Tarihi, Asli Edim Bitiş Tarihinden önce olmalıdır.");

				if (!(MKKDateTimeUtil.isBeforeDate(new MKKDateTime(aeIfaBaslangicTarihi), new MKKDateTime(aeIfaBitisTarihi))))
					throw new KSPException(ErrorConstants.GS50_errorCode, "Asli Edim İfa Başlangıç Tarihi, Asli Edim İfa Bitiş Tarihinden önce olmalıdır.");

				if (!(MKKDateTimeUtil.isBeforeDate(new MKKDateTime(teIfaBaslangicTarihi), new MKKDateTime(teIfaBitisTarihi))))
					throw new KSPException(ErrorConstants.GS50_errorCode, "Tali Edim Ifa Başlangıç Tarihi, Tali Edim Ifa Bitiş Tarihinden önce olmalıdır.");
			}

			int instalmentCount = isinSp.get(PARAM_KEY_INSTALMENT_COUNT).toInteger();
			if (spin.getSize(PARAM_KEY_TAKSITLI_ODEME_BILGILERI_LIST) != instalmentCount)
				throw new KSPException(ErrorConstants.GS013_errorCode, "Taksitli İtfa Ödeme Tarihleri tablosundaki kayıt sayısı ile kıymete ait taksit sayısı eşit olmalıdır");

			int counter = 0;
			for (int i = 0; i < spin.getSize(PARAM_KEY_ODEME_BILGILERI_LIST); i++) {
				if (spin.existsAndNotBlank(PARAM_KEY_ODEME_BILGILERI_LIST, i, PARAM_KEY_FAIZ_ODEME_TARIHI))
					counter++;
			}
			if ((0 != kuponSayisi && kuponSayisi != counter) || (0 == kuponSayisi && counter > 0))
				throw new KSPException(ErrorConstants.TM881_errorCode, "Kupon Sayısı kadar Kupon Faiz Ödeme Tarihi bilgisi girilmelidir.");

			GmsDesc gmsDesc = null;
			if (type.equals(ErecConstants.GMS_NEW))
				gmsDesc = ErecUtil.getGMSIsinDetails(projectCode, isinCode, null, "");
			else
				gmsDesc = new GmsDesc();

			gmsDesc.setIsinOid(isinOid);
			if (spin.existsKey(PARAM_KEY_BORSA_ISLEM_SIRASI))
				gmsDesc.setBorsaIslemSirasi(spin.getAsString(PARAM_KEY_BORSA_ISLEM_SIRASI));
			if (spin.existsKey(PARAM_KEY_KIYMET_NEVI))
				gmsDesc.setKiymetNevi(spin.getAsString(PARAM_KEY_KIYMET_NEVI));
			if (spin.existsKey(PARAM_KEY_SATIS_VAASI_BASVURU_SURESI))
				gmsDesc.setSatisVaadiSuresi(new BigDecimal(spin.getAsString(PARAM_KEY_SATIS_VAASI_BASVURU_SURESI)));
			if (spin.existsKey(PARAM_KEY_IFA_KURU))
				gmsDesc.setIfaKuru(new BigDecimal(spin.getAsString(PARAM_KEY_IFA_KURU)));
			if (spin.existsKey(PARAM_KEY_TE_ODEME_TARIHI))
				gmsDesc.setTaliEdimOdemeTarihi(MKKDateTimeUtil.parseMKKDateFormattedString(spin.getAsString(PARAM_KEY_TE_ODEME_TARIHI)));
			if (spin.existsKey(PARAM_KEY_TE_IFA_BASLANGIC_TARIHI))
				gmsDesc.setTaliEdimIfaBaslangicTarihi(MKKDateTimeUtil.parseMKKDateFormattedString(spin.getAsString(PARAM_KEY_TE_IFA_BASLANGIC_TARIHI)));
			if (spin.existsKey(PARAM_KEY_TE_IFA_BITIS_TARIHI))
				gmsDesc.setTaliEdimIfaBitisTarihi(MKKDateTimeUtil.parseMKKDateFormattedString(spin.getAsString(PARAM_KEY_TE_IFA_BITIS_TARIHI)));
			if (spin.existsKey(PARAM_KEY_AE_BASLANGIC_TARIHI))
				gmsDesc.setAsliEdimBaslangicTarihi(MKKDateTimeUtil.parseMKKDateFormattedString(spin.getAsString(PARAM_KEY_AE_BASLANGIC_TARIHI)));
			if (spin.existsKey(PARAM_KEY_AE_BITIS_TARIHI))
				gmsDesc.setAsliEdimBitisTarihi(MKKDateTimeUtil.parseMKKDateFormattedString(spin.getAsString(PARAM_KEY_AE_BITIS_TARIHI)));
			if (spin.existsKey(PARAM_KEY_AE_VAZGECME_SON_TARIHI))
				gmsDesc.setAsliEdimVazgecmeTarihi(MKKDateTimeUtil.parseMKKDateFormattedString(spin.getAsString(PARAM_KEY_AE_VAZGECME_SON_TARIHI)));
			if (spin.existsKey(PARAM_KEY_AE_IFA_BASLANGIC_TARIHI))
				gmsDesc.setAsliEdimIfaBaslangicTarihi(MKKDateTimeUtil.parseMKKDateFormattedString(spin.getAsString(PARAM_KEY_AE_IFA_BASLANGIC_TARIHI)));
			if (spin.existsKey(PARAM_KEY_AE_IFA_BITIS_TARIHI))
				gmsDesc.setAsliEdimIfaBitisTarihi(MKKDateTimeUtil.parseMKKDateFormattedString(spin.getAsString(PARAM_KEY_AE_IFA_BITIS_TARIHI)));
			if (spin.existsKey(PARAM_KEY_KURUL_KARAR_TOPLANTI_TARIHI))
				gmsDesc.setKurulKararToplantiTarihi(MKKDateTimeUtil.parseMKKDateFormattedString(spin.getAsString(PARAM_KEY_KURUL_KARAR_TOPLANTI_TARIHI)));
			if (spin.existsKey(PARAM_KEY_ACIKLAMA))
				gmsDesc.setAciklama(spin.getAsString(PARAM_KEY_ACIKLAMA));
			if (spin.existsKey(PARAM_KEY_ITFA_ODM_KATSAYI))
				gmsDesc.setItfaOdmKatsayi(new BigDecimal(spin.getAsString(PARAM_KEY_ITFA_ODM_KATSAYI)));

			gmsDesc.setRecordStatus(KSPConstants.ACTIVE);
			gmsDesc.setEntMsgIdOid(spin.getAsString(PARAM_KEY_MESSAGE_OID));
			gmsDesc.setAppMsgIdOid("");
			gmsDesc.setOpType(ErecConstants.OP_TYPE_AKTIF);

			if (type.equals(ErecConstants.GMS_NEW))
				gmsDesc.setOpStat(ErecConstants.OP_STAT_GIRIS);
			else if (type.equals(ErecConstants.GMS_UPDATE)) {
				gmsDesc.setProjeOid(ErecUtil.getProjectInfo(projectCode).getObjid());
				gmsDesc.setOpStat(ErecConstants.OP_STAT_GUNCELLEME);
			}

			session.save(gmsDesc);

			for (int i = 0; i < spin.getSize(PARAM_KEY_ODEME_BILGILERI_LIST); i++) {
				
				spin.put(PARAM_KEY_ISIN_OID, isinOid);
				
				if (spin.existAndEqualsX(PARAM_KEY_ODEME_BILGILERI_LIST, i, PARAM_KEY_SELECTED, "1")) {

					spin.put(PARAM_KEY_INDEX, i);
					spin.setServiceName(MksServiceEnum.GS14_SAVE_GMS_COUPON_DESC);
					ServiceExecuter.execute(spin);

				}
			}


			for (int i = 0; i < spin.getSize(PARAM_KEY_TAKSITLI_ODEME_BILGILERI_LIST); i++) {
				spin.put(PARAM_KEY_ISIN_OID, isinOid);
				if (spin.existAndEqualsX(PARAM_KEY_TAKSITLI_ODEME_BILGILERI_LIST, i, PARAM_KEY_SELECTED, "1")) {

					spin.put(PARAM_KEY_INDEX, i);
					spin.setServiceName(MksServiceEnum.GS14_SAVE_TAKSITLI_ITFA_ENTRY);
					ServiceExecuter.execute(spin);

				}
			}

			ErecUtil.makeNotification(spin, "1", ErrorConstants._0000_errorCode, "", false);
			if (type.equals(ErecConstants.GMS_NEW))
				ErecUtil.createSwiftNotif(gmsDesc, spin, ErecConstants.PURPOSE_MT564NEWK_GMS);
			else if (type.equals(ErecConstants.GMS_UPDATE))
				ErecUtil.createSwiftNotif(gmsDesc, spin, ErecConstants.PURPOSE_MT564UPDK_GMS);

			if (spin.existsKey(PARAM_KEY_SWIFT_PROCESS_REF)) {
				gmsDesc.setSwiftRefNo(spin.getAsString(PARAM_KEY_SWIFT_PROCESS_REF));
				session.update(gmsDesc);
				session.flush();
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spout;
	}

	@MksService(serviceName = MksServiceEnum.GS14_SAVE_TAKSITLI_ITFA_ENTRY)
	public SP saveTaksitliItfaEntry(SP spIn) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			TaksitliItfaEntries taksitliItfaEntry = new TaksitliItfaEntries();

			int index = Integer.parseInt(spIn.getAsString(PARAM_KEY_INDEX));

			if ((spIn.existsAndNotBlank(PARAM_KEY_TAKSITLI_ODEME_BILGILERI_LIST, index, "ODEME_ORANI") || spIn.existsAndNotBlank(PARAM_KEY_TAKSITLI_ODEME_BILGILERI_LIST, index, "IFA_KURU"))
			        && !spIn.existsAndNotBlank(PARAM_KEY_TAKSITLI_ODEME_BILGILERI_LIST, index, "TAKSITLI_IFA_ODEME_TARIHI")) {
				throw new KSPException(ErrorConstants.GS015_errorCode, "Taksitli İfada Ödeme Oranı veya Ödeme Kurundan Biri Dolu Olduğunda Ödeme Tarihi Boş Olmamaldır.");
			}

			if (spIn.existsAndNotBlank(PARAM_KEY_TAKSITLI_ODEME_BILGILERI_LIST, index, PARAM_KEY_TAKSITLI_IFA_ODEME_TARIHI))
				taksitliItfaEntry.setOdemeTarihi(MKKDateTimeUtil.parseMKKDateFormattedString(spIn.getAsString(PARAM_KEY_TAKSITLI_ODEME_BILGILERI_LIST, index, PARAM_KEY_TAKSITLI_IFA_ODEME_TARIHI)));
			if (spIn.existsAndNotBlank(PARAM_KEY_TAKSITLI_ODEME_BILGILERI_LIST, index, PARAM_KEY_ODEME_ORANI))
				taksitliItfaEntry.setOdemeOrani(spIn.get(PARAM_KEY_TAKSITLI_ODEME_BILGILERI_LIST, index, PARAM_KEY_ODEME_ORANI).toBigDecimal());
			if (spIn.existsAndNotBlank(PARAM_KEY_TAKSITLI_ODEME_BILGILERI_LIST, index, PARAM_KEY_IFA_KURU))
				taksitliItfaEntry.setOdemeDovizKuru(spIn.get(PARAM_KEY_TAKSITLI_ODEME_BILGILERI_LIST, index, PARAM_KEY_IFA_KURU).toBigDecimal());
			if (spIn.existsAndNotBlank(PARAM_KEY_TAKSITLI_ODEME_BILGILERI_LIST, index, PARAM_KEY_IFA_ODEME_MIKTARI))
				taksitliItfaEntry.setOdemeMiktari(spIn.get(PARAM_KEY_TAKSITLI_ODEME_BILGILERI_LIST, index, PARAM_KEY_IFA_ODEME_MIKTARI).toBigDecimal());

			taksitliItfaEntry.setEntMsgIdOid(spIn.getAsString(PARAM_KEY_MESSAGE_OID));
			taksitliItfaEntry.setAppCanMsgIdOid("");
			taksitliItfaEntry.setRecordStatus(KSPConstants.STATUS_ACTIVE);

			String processType = spIn.getAsString(PARAM_KEY_PROCESS_TYPE);

			if (processType.equals(ErecConstants.GMS_NEW)) {
				taksitliItfaEntry.setOpStat(ErecConstants.OP_STAT_GIRIS);
			}
			else if (processType.equals(ErecConstants.GMS_UPDATE)) {
				taksitliItfaEntry.setOpStat(ErecConstants.OP_STAT_GUNCELLEME);
				taksitliItfaEntry.setTaksitliItfaOid(spIn.getAsString(PARAM_KEY_TAKSITLI_ODEME_BILGILERI_LIST, index, PARAM_KEY_CP_OBJID));
			}

			session.save(taksitliItfaEntry);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}

	@MksService(serviceName = MksServiceEnum.GS14_SAVE_GMS_COUPON_DESC)
	public SP saveGmsCouponDesc(SP spIn) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			GmsCouponDesc gmsCouponDesc = new GmsCouponDesc();
			gmsCouponDesc.setIsinOid(spIn.getAsString(PARAM_KEY_ISIN_OID));

			int index = Integer.parseInt(spIn.getAsString(PARAM_KEY_INDEX));

			if (spIn.existsAndNotBlank(PARAM_KEY_ODEME_BILGILERI_LIST, index, PARAM_KEY_FAIZ_ODEME_TARIHI)
			        && MKKDateTimeUtil.isBeforeDate(new MKKDateTime(spIn.getAsString(PARAM_KEY_ODEME_BILGILERI_LIST, index, PARAM_KEY_FAIZ_ODEME_TARIHI)), new MKKDateTime(true)))
					throw new KSPException(ErrorConstants.TM610_errorCode, "Faiz ödeme tarihi güncel tarihten küçük olmamalıdır.");

			gmsCouponDesc.setFaizOdemeTarihi(MKKDateTimeUtil.parseMKKDateFormattedString(spIn.getAsString(PARAM_KEY_ODEME_BILGILERI_LIST, index, PARAM_KEY_FAIZ_ODEME_TARIHI)));
			if (spIn.existsAndNotBlank(PARAM_KEY_ODEME_BILGILERI_LIST, index, PARAM_KEY_PRIM_ORANI))
				gmsCouponDesc.setFaizOrani(spIn.get(PARAM_KEY_ODEME_BILGILERI_LIST, index, PARAM_KEY_PRIM_ORANI).toBigDecimal());
			if (spIn.existsAndNotBlank(PARAM_KEY_ODEME_BILGILERI_LIST, index, PARAM_KEY_IFA_KURU))
				gmsCouponDesc.setIfaKuru(spIn.get(PARAM_KEY_ODEME_BILGILERI_LIST, index, PARAM_KEY_IFA_KURU).toBigDecimal());
			if (spIn.existsAndNotBlank(PARAM_KEY_ODEME_BILGILERI_LIST, index, PARAM_KEY_EK_ODEME_TARIH))
				gmsCouponDesc.setEkOdemeTarihi(MKKDateTimeUtil.parseMKKDateFormattedString(spIn.getAsString(PARAM_KEY_ODEME_BILGILERI_LIST, index, PARAM_KEY_EK_ODEME_TARIH)));
			if (spIn.existsAndNotBlank(PARAM_KEY_ODEME_BILGILERI_LIST, index, PARAM_KEY_EK_ODEME_ORAN))
				gmsCouponDesc.setEkOdemeOrani(spIn.get(PARAM_KEY_ODEME_BILGILERI_LIST, index, PARAM_KEY_EK_ODEME_ORAN).toBigDecimal());

			gmsCouponDesc.setEntMsgIdOid(spIn.getAsString(PARAM_KEY_MESSAGE_OID));
			gmsCouponDesc.setAppMsgIdOid("");
			gmsCouponDesc.setOpType(ErecConstants.OP_TYPE_AKTIF);
			gmsCouponDesc.setRecordStatus(KSPConstants.STATUS_ACTIVE);

			String processType = spIn.getAsString(PARAM_KEY_PROCESS_TYPE);

			if (processType.equals(ErecConstants.GMS_NEW)) {
				gmsCouponDesc.setOpStat(ErecConstants.OP_STAT_GIRIS);
			}
			else if (processType.equals(ErecConstants.GMS_UPDATE)) {
				gmsCouponDesc.setOpStat(ErecConstants.OP_STAT_GUNCELLEME);
				gmsCouponDesc.setGmsCouponDescOid(spIn.getAsString(PARAM_KEY_ODEME_BILGILERI_LIST, index, PARAM_KEY_CP_OBJID));
			}
			
			session.save(gmsCouponDesc);
			session.flush();

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}

}