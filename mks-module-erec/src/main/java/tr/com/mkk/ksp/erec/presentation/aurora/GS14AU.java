package tr.com.mkk.ksp.erec.presentation.aurora;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.orm.Currency;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.SPUtil;
import tr.com.mkk.ksp.erec.GS14;
import tr.com.mkk.ksp.erec.internal.ErecConstants;
import tr.com.mkk.ksp.erec.internal.ErecUtil;
import tr.com.mkk.ksp.erec.orm.GmsCouponDesc;
import tr.com.mkk.ksp.erec.orm.GmsDesc;
import tr.com.mkk.ksp.securities.orm.Isin;
import tr.com.mkk.ksp.securities.orm.IsinsMic;
import tr.com.mkk.ksp.securities.orm.TaksitliItfa;

/**
 * @author scelik
 */

public class GS14AU extends AuroraScreenUI {

	/**
	 * GMS_GS14_PROCESS
	 * 
	 * @param inbag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.GMS_GS14_PROCESS, messagePurpose = AuroraPurposeEnum.PURPOSE_GMS_GS14_PROCESS)
 public static CSBag gmsProcess(CSBag inBag) throws CSException {
		CSBag bagout = new CSBag();
		SP spout = new SP();
		String type = inBag.get("PROCESS_TYPE").toString();
		String isin = inBag.get("ISIN").toString();
		String proje = inBag.existsBagKey("PROJE_ADI") ? inBag.get("PROJE_ADI").toString() : "";

		try {
			if (type.equals(ErecConstants.GMS_LOAD)) {

				String isinOid = "";
				SP isinSp = new SP();
				try {
					isinSp.put("ISIN", isin);
					isinSp.setServiceName(MksServiceEnum.SECURITIES_GET_ISIN);
					isinSp = ServiceExecuter.execute(isinSp);
					isinOid = isinSp.getAsString("ISIN_OID");
				}
				catch (Exception e) {
					ExceptionHandler.throwCSException("ISIN Kodu alımında hata!");
				}

				getIsinDetails(isinOid).copyTo(bagout);
				getGmsDetails(isin, proje).copyTo(bagout);
				getTaksitliItfaDetails(isinOid).copyTo(bagout);

			}
			else {
				if (type.equals(ErecConstants.GMS_NEW)) {
					String purpose = ErecConstants.PURPOSE_GM14_NEW_GMS_INFO;
					SPUtil.copyCSBagIntoSP(inBag, spout);
					spout.putAll(createMessage(inBag, KSPConstants.GS, purpose));
				}
				else if (type.equals(ErecConstants.GMS_UPDATE)) {
					String purpose = ErecConstants.PURPOSE_GM14_UPDATE_GMS_INFO;
					SPUtil.copyCSBagIntoSP(inBag, spout);
					spout.putAll(createMessage(inBag, KSPConstants.GS, purpose));
				}
				GS14.process(spout);
				createSuccessScreenMessage(bagout, spout.getAsString("MESSAGE_ID"));
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return bagout;
	}

	private static CSBag getIsinDetails(String isinOid) throws Exception {

		CSBag bagout = new CSBag();
		Session session = HibernateUtil.getSession();
		Isin isn = session.get(Isin.class, isinOid);
		IsinsMic isinMic = isn.getIsinsMics();

		if (null != isinMic) {
			Currency curr = session.get(Currency.class, isinMic.getCurrCode());
			bagout.put("DOVIZ_KODU", curr.getCurrencyCode());
		}

		bagout.put("ISIN", isn.getIsin());

		if (isn.getIsinDesc() != null) {
			bagout.put("KIYMET_ADI", isn.getIsinDesc());
		}
		SP secClassSp = new SP();
		secClassSp.put("SEC_TYPE_CODE", isn.getDetClassCode());
		secClassSp.setServiceName(MksServiceEnum.SEC_GET_SEC_CLASS);
		secClassSp = ServiceExecuter.execute(secClassSp);

		if (!StringUtils.isEmpty(secClassSp.getAsString("SEC_CLASS_CODE"))) {
			bagout.put("KIYMET_SINIFI", secClassSp.getAsString("SEC_CLASS_CODE"));
		}

		if (isn.getDetClassCode() != null) {
			bagout.put("KIYMET_TIPI", isn.getDetClassCode());
		}
		if (isn.getSatisSekli() != null)
			bagout.put("SATIS_SEKLI", isn.getSatisSekli());

		if (isn.getExportDate() != null)
			bagout.put("IHRAC_TARIHI", MKKDateTimeUtil.formatAsMKKDate(isn.getExportDate()));

		if (isn.getCapital() != null)
			bagout.put("UYE_IHRAC_LIMITI", isn.getCapital().toString());

		if (isn.getKuponSayisi() != null) {
			bagout.put("KUPON_SAYISI", isn.getKuponSayisi().toString());
		}
		if (isn.getOdemeTuru() != null) {
			bagout.put("ODEME_TURU", isn.getOdemeTuru());
		}
		if (isn.getMaturityStartDate() != null) {
			bagout.put("VADE_BASLANGIC_TARIHI", isn.getMaturityStartDate());
		}

		SP memberSp = new SP();
		memberSp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
		memberSp.put("OID", isn.getMbrIdOid());
		memberSp = ServiceExecuter.execute(memberSp);
		bagout.put("IHRACCI_UYE", memberSp.getAsString("MBR_ID"));

		return bagout;

	}

	private static CSBag getGmsDetails(String isin, String proje) throws Exception {

		CSBag bagout = new CSBag();
		Session session = HibernateUtil.getSession();

		String[] opStatList = new String[] { ErecConstants.OP_STAT_GIRIS_ONAY };
		GmsDesc gmsDesc = ErecUtil.getGMSIsinDetails(proje, isin, opStatList, ErecConstants.OP_TYPE_AKTIF);
		if (null != gmsDesc) {
			bagout.put("ENABLE_UPDATE", "T");
			bagout.put("ACIKLAMA", null != gmsDesc.getAciklama() ? gmsDesc.getAciklama() : "");
			bagout.put("BORSA_ISLEM_SIRASI", null != gmsDesc.getBorsaIslemSirasi() ? gmsDesc.getBorsaIslemSirasi() : "");
			bagout.put("IFA_KURU", null != gmsDesc.getIfaKuru() ? gmsDesc.getIfaKuru().toString() : "");
			bagout.put("KIYMET_NEVI", null != gmsDesc.getKiymetNevi() ? gmsDesc.getKiymetNevi() : "");
			bagout.put("KURUL_KAYIT_TARIHI", null != gmsDesc.getKurulKararToplantiTarihi() ? MKKDateTimeUtil.formatAsMKKDate(gmsDesc.getKurulKararToplantiTarihi()) : "");
			bagout.put("SATIS_VAADI_SURESI", null != gmsDesc.getSatisVaadiSuresi() ? gmsDesc.getSatisVaadiSuresi().toString() : "");
			bagout.put("AE_BASLANGIC_TARIHI", null != gmsDesc.getAsliEdimBaslangicTarihi() ? MKKDateTimeUtil.formatAsMKKDate(gmsDesc.getAsliEdimBaslangicTarihi()) : "");
			bagout.put("AE_BITIS_TARIHI", null != gmsDesc.getAsliEdimBitisTarihi() ? MKKDateTimeUtil.formatAsMKKDate(gmsDesc.getAsliEdimBitisTarihi()) : "");
			bagout.put("AE_IFA_BASLANGIC_TARIHI", null != gmsDesc.getAsliEdimIfaBaslangicTarihi() ? MKKDateTimeUtil.formatAsMKKDate(gmsDesc.getAsliEdimIfaBaslangicTarihi()) : "");
			bagout.put("AE_IFA_BITIS_TARIHI", null != gmsDesc.getAsliEdimIfaBitisTarihi() ? MKKDateTimeUtil.formatAsMKKDate(gmsDesc.getAsliEdimIfaBitisTarihi()) : "");
			bagout.put("AE_VAZGECME_SON_TARIHI", null != gmsDesc.getAsliEdimVazgecmeTarihi() ? MKKDateTimeUtil.formatAsMKKDate(gmsDesc.getAsliEdimVazgecmeTarihi()) : "");
			bagout.put("TE_IFA_BASLANGIC_TARIHI", null != gmsDesc.getTaliEdimIfaBaslangicTarihi() ? MKKDateTimeUtil.formatAsMKKDate(gmsDesc.getTaliEdimIfaBaslangicTarihi()) : "");
			bagout.put("TE_IFA_BITIS_TARIHI", null != gmsDesc.getTaliEdimIfaBitisTarihi() ? MKKDateTimeUtil.formatAsMKKDate(gmsDesc.getTaliEdimIfaBitisTarihi()) : "");
			bagout.put("TE_ODEME_TARIHI", null != gmsDesc.getTaliEdimOdemeTarihi() ? MKKDateTimeUtil.formatAsMKKDate(gmsDesc.getTaliEdimOdemeTarihi()) : "");
			bagout.put("ITFA_ODM_KATSAYI", null != gmsDesc.getItfaOdmKatsayi() ? gmsDesc.getItfaOdmKatsayi().toString() : "");

		}

		Query<?> query = session.createQuery("select gmsCp from GmsCouponDesc gmsCp, Isin isin "
				+ "where gmsCp.isinOid = isin.objid "
				+ "and isin.isin = :isin "
				+ "and gmsCp.opType = :opType "
				+ "and gmsCp.opStat = :opStat ");
		query.setParameter("isin", isin);
		query.setParameter("opType", ErecConstants.OP_TYPE_AKTIF);
		query.setParameter("opStat", ErecConstants.OP_STAT_GIRIS_ONAY);

		List list = query.list();

		for (int i = 0; i < list.size(); i++) {
			GmsCouponDesc gmsCp = (GmsCouponDesc) list.get(i);
			bagout.put("ODEME_BILGILERI_LIST", i, "CP_OBJID", gmsCp.getObjid());
			bagout.put("ODEME_BILGILERI_LIST", i, "FAIZ_ODEME_TARIHI", gmsCp.getFaizOdemeTarihi() != null ? MKKDateTimeUtil.formatAsMKKDate(gmsCp.getFaizOdemeTarihi()) : "");
			bagout.put("ODEME_BILGILERI_LIST", i, "EK_ODEME_TARIH", gmsCp.getEkOdemeTarihi() != null ? MKKDateTimeUtil.formatAsMKKDate(gmsCp.getEkOdemeTarihi()) : "");
			bagout.put("ODEME_BILGILERI_LIST", i, "PRIM_ORANI", gmsCp.getFaizOrani() != null ? gmsCp.getFaizOrani().toString() : "");
			bagout.put("ODEME_BILGILERI_LIST", i, "EK_ODEME_ORAN", gmsCp.getEkOdemeOrani() != null ? gmsCp.getEkOdemeOrani().toString() : "");
			bagout.put("ODEME_BILGILERI_LIST", i, "IFA_KURU", gmsCp.getIfaKuru() != null ? gmsCp.getIfaKuru().toString() : "");
		}

		return bagout;
	}

	private static CSBag getTaksitliItfaDetails(String isinOid) throws Exception {

		Session session = HibernateUtil.getSession();
		CSBag bagout = new CSBag();
		Query<?> query = session.createQuery("select tItfa from TaksitliItfa tItfa where tItfa.isinOid = :isinOid ");
		query.setParameter("isinOid", isinOid);

		List list = query.list();

		for (int i = 0; i < list.size(); i++) {
			TaksitliItfa tItfa = (TaksitliItfa) list.get(i);
			bagout.put("TAKSITLI_ODEME_BILGILERI_LIST", i, "CP_OBJID", tItfa.getObjid());
			bagout.put("TAKSITLI_ODEME_BILGILERI_LIST", i, "TAKSITLI_IFA_ODEME_TARIHI", tItfa.getOdemeTarihi() != null ? MKKDateTimeUtil.formatAsMKKDate(tItfa.getOdemeTarihi()) : "");
			bagout.put("TAKSITLI_ODEME_BILGILERI_LIST", i, "ODEME_ORANI", tItfa.getOdemeOrani() != null ? tItfa.getOdemeOrani().toString() : "");
			bagout.put("TAKSITLI_ODEME_BILGILERI_LIST", i, "IFA_ODEME_MIKTARI", tItfa.getOdemeMiktari() != null ? tItfa.getOdemeMiktari().toString() : "");
			bagout.put("TAKSITLI_ODEME_BILGILERI_LIST", i, "IFA_KURU", tItfa.getOdemeDovizKuru() != null ? tItfa.getOdemeDovizKuru().toString() : "");
			bagout.put("TAKSITLI_IFA", true);
		}

		return bagout;
	}

}