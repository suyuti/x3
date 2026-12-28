package tr.com.mkk.ksp.erec.presentation.aurora;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACIKLAMA;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AE_BASLANGIC_TARIHI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AE_BITIS_TARIHI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AE_IFA_BASLANGIC_TARIHI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AE_IFA_BITIS_TARIHI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AE_VAZGECME_SON_TARIHI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BORSA_ISLEM_SIRASI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CP_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DIFF_TABLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DOVIZ_KODU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DURUM_KODU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EK_ODEME_ORAN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EK_ODEME_TARIH;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ENTRY_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FAIZ_ODEME_TARIHI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_GMS_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_GUNC_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IFA_KURU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IFA_ODEME_MIKTARI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IHRACCI_UYE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IHRAC_TARIHI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ITFA_ODM_KATSAYI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KIYMET_NEVI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KIYMET_SINIFI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KIYMET_TIPI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KUPON_SAYISI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KURUL_KAYIT_TARIHI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LOAD;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ODEME_BILGILERI_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ODEME_ORANI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ODEME_TURU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OP_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PRIM_ORANI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PROCESS_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PROJE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PROJE_ADI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PROJE_KODU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SATIS_SEKLI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SATIS_VAADI_SURESI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEC_CLASS_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEC_TYPE_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SELECTION;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TAKSITLI_IFA_ODEME_TARIHI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TAKSITLI_ODEME_BILGILERI_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TE_IFA_BASLANGIC_TARIHI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TE_IFA_BITIS_TARIHI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TE_ODEME_TARIHI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_VADE_BASLANGIC_TARIHI;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ISIN_CODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ISIN_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_PROJECT_CODE;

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
import tr.com.mkk.ksp.common.orm.Currency;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.util.SPUtil;
import tr.com.mkk.ksp.erec.GS16;
import tr.com.mkk.ksp.erec.internal.ErecConstants;
import tr.com.mkk.ksp.erec.internal.ErecUtil;
import tr.com.mkk.ksp.erec.orm.GmsCouponDesc;
import tr.com.mkk.ksp.erec.orm.GmsDesc;
import tr.com.mkk.ksp.erec.orm.GmsProjectDescription;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.ksp.securities.orm.Isin;
import tr.com.mkk.ksp.securities.orm.IsinsMic;
import tr.com.mkk.ksp.securities.orm.TaksitliItfaEntries;

/**
 * @author scelik
 */

public class GS16AU extends AuroraScreenUI {

	/**
	 * GMS_GS16_PROCESS
	 * 
	 * @param inbag
	 * @return
	 * @throws CSException
	 */
	@SuppressWarnings({ "unchecked" })
	@AuroraService(serviceName = AuroraServiceEnum.GMS_GS16_PROCESS, messagePurpose = AuroraPurposeEnum.PURPOSE_GMS_GS16_PROCESS)
	public static CSBag gmsApproveProcess(CSBag inBag) throws CSException {
		Session session = null;
		CSBag bagout = new CSBag();
		SP spout = new SP();
		String type = inBag.get(PARAM_KEY_PROCESS_TYPE).toString();
		String isinCode = inBag.existsBagKey(PARAM_KEY_ISIN) ? inBag.get(PARAM_KEY_ISIN).toString() : "";
		String isinOid = inBag.existsBagKey(PARAM_KEY_ISIN_OID) ? inBag.get(PARAM_KEY_ISIN_OID).toString() : "";
		String projectName = inBag.existsBagKey(PARAM_KEY_PROJE_ADI) ? inBag.get(PARAM_KEY_PROJE_ADI).toString() : "";

		try {
			session = HibernateUtil.getSession();

			if (type.equals(PARAM_KEY_LOAD)) {

				StringBuilder queryBuilder = new StringBuilder();
				queryBuilder.append("select gmsDesc");
				queryBuilder.append("  from GmsDesc gmsDesc, GmsProjectDescription project, Isin isin");
				queryBuilder.append(" where gmsDesc.projeOid = project.objid");
				queryBuilder.append("   and gmsDesc.isinOid = isin.objid");
				queryBuilder.append("   and project.projectId like nvl(:projectCode, '%')");
				queryBuilder.append("   and isin.isin like nvl(:isinCode, '%')");
				queryBuilder.append("   and gmsDesc.opType = 'A'");
				queryBuilder.append("   and gmsDesc.opStat in ('GR','GN')");

				Query<GmsDesc> query = session.createQuery(queryBuilder.toString());
				query.setParameter(QUERY_PARAM_ISIN_CODE, isinCode);
				query.setParameter(QUERY_PARAM_PROJECT_CODE, projectName);

				List<GmsDesc> list = query.list();
				GmsDesc gmsDesc = null;
				Isin isin = null;
				IsinsMic isinMic = null;
				GmsProjectDescription proje = null;
				Member mbr = null;
				SP secClassSp = new SP();
				for (int i = 0; i < list.size(); i++) {
					gmsDesc = list.get(i);
					isin = session.get(Isin.class, gmsDesc.getIsinOid());
					isinMic = isin.getIsinsMics();
					proje = session.get(GmsProjectDescription.class, gmsDesc.getProjeOid());
					bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_ISIN, isin.getIsin());
					bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_PROJE, proje.getProjectName());
					bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_PROJE_KODU, proje.getProjectId());
					bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_SATIS_SEKLI, null != isin.getSatisSekli() ? isin.getSatisSekli() : "");
					bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_VADE_BASLANGIC_TARIHI, null != isin.getMaturityStartDate() ? isin.getMaturityStartDate() : "");
					bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_KUPON_SAYISI, null != isin.getKuponSayisi() ? isin.getKuponSayisi().toString() : "");
					bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_IHRAC_TARIHI, null != isin.getExportDate() ? MKKDateTimeUtil.formatAsMKKDate(isin.getExportDate()) : "");
					bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_KIYMET_TIPI, null != isin.getDetClassCode() ? isin.getDetClassCode() : "");
					bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_ODEME_TURU, null != isin.getOdemeTuru() ? isin.getOdemeTuru() : "");
					bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_BORSA_ISLEM_SIRASI, null != gmsDesc.getBorsaIslemSirasi() ? gmsDesc.getBorsaIslemSirasi() : "");
					bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_KIYMET_NEVI, null != gmsDesc.getKiymetNevi() ? gmsDesc.getKiymetNevi() : "");
					bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_TE_ODEME_TARIHI, null != gmsDesc.getTaliEdimOdemeTarihi() ? MKKDateTimeUtil.formatAsMKKDate(gmsDesc.getTaliEdimOdemeTarihi()) : "");
					bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_AE_BASLANGIC_TARIHI,
					        null != gmsDesc.getAsliEdimBaslangicTarihi() ? MKKDateTimeUtil.formatAsMKKDate(gmsDesc.getAsliEdimBaslangicTarihi()) : "");
					bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_AE_BITIS_TARIHI, null != gmsDesc.getAsliEdimBitisTarihi() ? MKKDateTimeUtil.formatAsMKKDate(gmsDesc.getAsliEdimBitisTarihi()) : "");
					bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_SATIS_VAADI_SURESI, null != gmsDesc.getSatisVaadiSuresi() ? gmsDesc.getSatisVaadiSuresi().toString() : "");
					bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_ACIKLAMA, null != gmsDesc.getAciklama() ? gmsDesc.getAciklama() : "");
					bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_KURUL_KAYIT_TARIHI,
					        null != gmsDesc.getKurulKararToplantiTarihi() ? MKKDateTimeUtil.formatAsMKKDate(gmsDesc.getKurulKararToplantiTarihi()) : "");
					bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_IFA_KURU, null != gmsDesc.getIfaKuru() ? gmsDesc.getIfaKuru().toString() : "");
					bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_AE_VAZGECME_SON_TARIHI,
					        null != gmsDesc.getAsliEdimVazgecmeTarihi() ? MKKDateTimeUtil.formatAsMKKDate(gmsDesc.getAsliEdimVazgecmeTarihi()) : "");
					bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_AE_IFA_BASLANGIC_TARIHI,
							null != gmsDesc.getAsliEdimIfaBaslangicTarihi() ? MKKDateTimeUtil.formatAsMKKDate(gmsDesc.getAsliEdimIfaBaslangicTarihi()) : "");
					bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_AE_IFA_BITIS_TARIHI,
					        null != gmsDesc.getAsliEdimIfaBitisTarihi() ? MKKDateTimeUtil.formatAsMKKDate(gmsDesc.getAsliEdimIfaBitisTarihi()) : "");
					bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_TE_IFA_BASLANGIC_TARIHI,
							null != gmsDesc.getTaliEdimIfaBaslangicTarihi() ? MKKDateTimeUtil.formatAsMKKDate(gmsDesc.getTaliEdimIfaBaslangicTarihi()) : "");
					bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_TE_IFA_BITIS_TARIHI,
					        null != gmsDesc.getTaliEdimIfaBitisTarihi() ? MKKDateTimeUtil.formatAsMKKDate(gmsDesc.getTaliEdimIfaBitisTarihi()) : "");

					mbr = session.get(Member.class, isin.getMbrIdOid());
					bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_IHRACCI_UYE, mbr.getMbrId());
					bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_ITFA_ODM_KATSAYI, null != gmsDesc.getItfaOdmKatsayi() ? gmsDesc.getItfaOdmKatsayi().toString() : "");

					secClassSp.put(PARAM_KEY_SEC_TYPE_CODE, isin.getDetClassCode());
					secClassSp.setServiceName(MksServiceEnum.SEC_GET_SEC_CLASS);
					secClassSp = ServiceExecuter.execute(secClassSp);
					if (!StringUtils.isEmpty(secClassSp.getAsString(PARAM_KEY_SEC_CLASS_CODE))) {
						bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_KIYMET_SINIFI, secClassSp.getAsString(PARAM_KEY_SEC_CLASS_CODE));
					}

					if (null != isinMic) {
						Currency curr = session.get(Currency.class, isinMic.getCurrCode());
						bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_DOVIZ_KODU, curr.getCurrencyCode());
					}
					else
						bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_DOVIZ_KODU, "");

					if (gmsDesc.getOpStat().equals("GR") && gmsDesc.getOpType().equals("A"))
						bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_OP_TYPE, "Tanım");
					else if (gmsDesc.getOpStat().equals("GN") && gmsDesc.getOpType().equals("A"))
						bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_OP_TYPE, "Düzeltme");

					bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_ISIN_OID, isin.getObjid());
					bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_OBJID, gmsDesc.getObjid());
					bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_DURUM_KODU, gmsDesc.getOpStat());
					bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_ENTRY_MESSAGE_OID, gmsDesc.getEntMsgIdOid());

				}
			}
			else if (type.equals("LOAD_CP")) {

				StringBuilder queryBuilder = new StringBuilder();
				queryBuilder.append("select gmsCp");
				queryBuilder.append("  from GmsCouponDesc gmsCp, Isin isin");
				queryBuilder.append(" where gmsCp.isinOid = isin.objid");
				queryBuilder.append("   and isin.isin = :isin");
				queryBuilder.append("   and gmsCp.opType = 'A'");
				queryBuilder.append("   and gmsCp.opStat in ('GR','GN')");

				Query<GmsCouponDesc> queryGmsCouponDesc = session.createQuery(queryBuilder.toString());
				queryGmsCouponDesc.setParameter(QUERY_PARAM_ISIN, isinCode);

				List<GmsCouponDesc> gmsCouponDescList = queryGmsCouponDesc.list();

				for (int i = 0; i < gmsCouponDescList.size(); i++) {
					GmsCouponDesc gmsCp = gmsCouponDescList.get(i);
					bagout.put(PARAM_KEY_ODEME_BILGILERI_LIST, i, PARAM_KEY_CP_OBJID, gmsCp.getObjid());
					bagout.put(PARAM_KEY_ODEME_BILGILERI_LIST, i, PARAM_KEY_FAIZ_ODEME_TARIHI, gmsCp.getFaizOdemeTarihi() != null ? MKKDateTimeUtil.formatAsMKKDate(gmsCp.getFaizOdemeTarihi()) : "");
					bagout.put(PARAM_KEY_ODEME_BILGILERI_LIST, i, PARAM_KEY_EK_ODEME_TARIH, gmsCp.getEkOdemeTarihi() != null ? MKKDateTimeUtil.formatAsMKKDate(gmsCp.getEkOdemeTarihi()) : "");
					bagout.put(PARAM_KEY_ODEME_BILGILERI_LIST, i, PARAM_KEY_PRIM_ORANI, gmsCp.getFaizOrani() != null ? gmsCp.getFaizOrani().toString() : "");
					bagout.put(PARAM_KEY_ODEME_BILGILERI_LIST, i, PARAM_KEY_EK_ODEME_ORAN, gmsCp.getEkOdemeOrani() != null ? gmsCp.getEkOdemeOrani().toString() : "");
					bagout.put(PARAM_KEY_ODEME_BILGILERI_LIST, i, PARAM_KEY_IFA_KURU, gmsCp.getIfaKuru() != null ? gmsCp.getIfaKuru().toString() : "");
				}

				Query<TaksitliItfaEntries> queryTaksitliItfaEntries = session.createQuery("select tItfa from TaksitliItfaEntries tItfa where tItfa.isinOid = :isinOid AND tItfa.opStat in ('GR','GN') ");
				queryTaksitliItfaEntries.setParameter(QUERY_PARAM_ISIN_OID, isinOid);

				List<TaksitliItfaEntries> taksitliItfaEntriesList = queryTaksitliItfaEntries.list();

				for (int i = 0; i < taksitliItfaEntriesList.size(); i++) {
					TaksitliItfaEntries tItfa = taksitliItfaEntriesList.get(i);
					bagout.put(PARAM_KEY_TAKSITLI_ODEME_BILGILERI_LIST, i, PARAM_KEY_CP_OBJID, tItfa.getObjid());
					bagout.put(PARAM_KEY_TAKSITLI_ODEME_BILGILERI_LIST, i, PARAM_KEY_TAKSITLI_IFA_ODEME_TARIHI,
					        tItfa.getOdemeTarihi() != null ? MKKDateTimeUtil.formatAsMKKDate(tItfa.getOdemeTarihi()) : "");
					bagout.put(PARAM_KEY_TAKSITLI_ODEME_BILGILERI_LIST, i, PARAM_KEY_ODEME_ORANI, tItfa.getOdemeOrani() != null ? tItfa.getOdemeOrani().toString() : "");
					bagout.put(PARAM_KEY_TAKSITLI_ODEME_BILGILERI_LIST, i, PARAM_KEY_IFA_ODEME_MIKTARI, tItfa.getOdemeMiktari() != null ? tItfa.getOdemeMiktari().toString() : "");
					bagout.put(PARAM_KEY_TAKSITLI_ODEME_BILGILERI_LIST, i, PARAM_KEY_IFA_KURU, tItfa.getOdemeDovizKuru() != null ? tItfa.getOdemeDovizKuru().toString() : "");
				}

			}
			else {

				if (type.equals(ErecConstants.GMS_APPROVE)) {
					String purpose = ErecConstants.PURPOSE_GM16_APPROVE_GMS_INFO;
					SPUtil.copyCSBagIntoSP(inBag, spout);
					spout.putAll(createMessage(inBag, KSPConstants.GS, purpose));
				}
				else if (type.equals(ErecConstants.GMS_CANCEL)) {
					String purpose = ErecConstants.PURPOSE_GM16_CANCEL_GMS_INFO;
					SPUtil.copyCSBagIntoSP(inBag, spout);
					spout.putAll(createMessage(inBag, KSPConstants.GS, purpose));
				}

				boolean selected = false;
				for (int i = 0; i < inBag.getSize(PARAM_KEY_GUNC_LIST); i++) {
					if (inBag.get(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_SELECTION).toString().equals("1")) {
						selected = true;
						spout.put(PARAM_KEY_GMS_OBJID, inBag.get(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_OBJID).toString());
						spout.put(PARAM_KEY_PROJE_KODU, inBag.get(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_PROJE_KODU).toString());
						spout.put(PARAM_KEY_ISIN, inBag.get(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_ISIN).toString());
						spout.put(PARAM_KEY_OP_TYPE, inBag.get(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_OP_TYPE).toString());

						if (type.equals(ErecConstants.GMS_APPROVE))
							GS16.processApprove(spout);
						else if (type.equals(ErecConstants.GMS_CANCEL))
							GS16.processCancel(spout);
					}
					if (selected) {
						createSuccessScreenMessage(bagout, spout.getAsString(PARAM_KEY_MESSAGE_ID));
					}
					else {
						createScreenMessage(bagout, "İşlem yapılması için en az bir kayıt seçilmelidir. \nMesaj Id : " + spout.getAsString(PARAM_KEY_MESSAGE_ID));
					}
				}
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		return bagout;

	}

	@AuroraService(serviceName = AuroraServiceEnum.GMS_GS16_GET_DIFF_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_GMS_GS16_GET_DIFF_LIST)
	public static CSBag getDiffList(CSBag inBag) throws CSException {
		Session session = null;
		CSBag bagout = new CSBag();
		try {
			String type = inBag.get(PARAM_KEY_TYPE).toString();
			String isinKodu = inBag.existsBagKey(PARAM_KEY_ISIN) ? inBag.get(PARAM_KEY_ISIN).toString() : "";
			String projeAdi = inBag.existsBagKey(PARAM_KEY_PROJE_ADI) ? inBag.get(PARAM_KEY_PROJE_ADI).toString() : "";
			String projeKodu = inBag.existsBagKey(PARAM_KEY_PROJE_KODU) ? inBag.get(PARAM_KEY_PROJE_KODU).toString() : "";
			session = HibernateUtil.getSession();
			if (type.equals("Düzeltme")) {

				if (!SPUtil.existsInCSBagAndNotBlank(inBag, PARAM_KEY_ISIN))
					return bagout;
				String[] mopStatList = new String[] { ErecConstants.OP_STAT_GIRIS_ONAY };
				String[] uopStatList = new String[] { ErecConstants.OP_STAT_GUNCELLEME };
				GmsDesc main = ErecUtil.getGMSIsinDetails(projeKodu, isinKodu, mopStatList, ErecConstants.OP_TYPE_AKTIF);
				GmsDesc update = ErecUtil.getGMSIsinDetails(projeKodu, isinKodu, uopStatList, ErecConstants.OP_TYPE_AKTIF);

				Isin isin = session.get(Isin.class, update.getIsinOid());
				IsinsMic isinMic = isin.getIsinsMics();

				putIntoOutbag(bagout, PARAM_KEY_DIFF_TABLE, PARAM_KEY_OP_TYPE, formatPair("Eski", "Yeni"));
				putIntoOutbag(bagout, PARAM_KEY_DIFF_TABLE, PARAM_KEY_ISIN, formatPair(isin.getIsin(), isin.getIsin()));
				putIntoOutbag(bagout, PARAM_KEY_DIFF_TABLE, PARAM_KEY_PROJE, formatPair(projeAdi, projeAdi));
				putIntoOutbag(bagout, PARAM_KEY_DIFF_TABLE, PARAM_KEY_KUPON_SAYISI, formatPair(null != isin.getKuponSayisi() ? isin.getKuponSayisi().toString() : "",
								null != isin.getKuponSayisi() ? isin.getKuponSayisi().toString() : ""));

				if (null != isinMic) {
					Currency curr = session.get(Currency.class, isinMic.getCurrCode());
					putIntoOutbag(bagout, PARAM_KEY_DIFF_TABLE, PARAM_KEY_DOVIZ_KODU, formatPair(curr.getCurrencyCode(), curr.getCurrencyCode()));
				}

				putIntoOutbag(bagout, PARAM_KEY_DIFF_TABLE, PARAM_KEY_SATIS_SEKLI, formatPair(isin.getSatisSekli(), isin.getSatisSekli()));

				putIntoOutbag(bagout, PARAM_KEY_DIFF_TABLE, PARAM_KEY_VADE_BASLANGIC_TARIHI, formatPair(null != isin.getMaturityStartDate() ? isin.getMaturityStartDate() : "",
						null != isin.getMaturityStartDate() ? isin.getMaturityStartDate() : ""));

				putIntoOutbag(bagout, PARAM_KEY_DIFF_TABLE, PARAM_KEY_IHRAC_TARIHI, formatPair(null != isin.getExportDate() ? MKKDateTimeUtil.formatAsMKKDate(isin.getExportDate()) : "",
						null != isin.getExportDate() ? MKKDateTimeUtil.formatAsMKKDate(isin.getExportDate()) : ""));

				putIntoOutbag(bagout, PARAM_KEY_DIFF_TABLE, PARAM_KEY_KIYMET_TIPI, formatPair(null != isin.getDetClassCode() ? isin.getDetClassCode() : "",
						null != isin.getDetClassCode() ? isin.getDetClassCode() : ""));

				putIntoOutbag(bagout, PARAM_KEY_DIFF_TABLE, PARAM_KEY_ODEME_TURU, formatPair(null != isin.getOdemeTuru() ? isin.getOdemeTuru() : "",
						null != isin.getOdemeTuru() ? isin.getOdemeTuru() : ""));

				putIntoOutbag(bagout, PARAM_KEY_DIFF_TABLE, PARAM_KEY_BORSA_ISLEM_SIRASI, formatPair(null != main.getBorsaIslemSirasi() ? main.getBorsaIslemSirasi() : "",
						null != update.getBorsaIslemSirasi() ? update.getBorsaIslemSirasi() : ""));

				putIntoOutbag(bagout, PARAM_KEY_DIFF_TABLE, PARAM_KEY_KIYMET_NEVI, formatPair(null != main.getKiymetNevi() ? main.getKiymetNevi() : "",
						null != update.getKiymetNevi() ? update.getKiymetNevi() : ""));

				putIntoOutbag(bagout, PARAM_KEY_DIFF_TABLE, PARAM_KEY_TE_ODEME_TARIHI,
				        formatPair(null != main.getTaliEdimOdemeTarihi() ? MKKDateTimeUtil.formatAsMKKDate(main.getTaliEdimOdemeTarihi()) : "",
						null != update.getTaliEdimOdemeTarihi() ? MKKDateTimeUtil.formatAsMKKDate(update.getTaliEdimOdemeTarihi()) : ""));

				putIntoOutbag(bagout, PARAM_KEY_DIFF_TABLE, PARAM_KEY_AE_BASLANGIC_TARIHI,
						formatPair(null != main.getAsliEdimBaslangicTarihi() ? MKKDateTimeUtil.formatAsMKKDate(main.getAsliEdimBaslangicTarihi()) : "",
								null != update.getAsliEdimBaslangicTarihi() ? MKKDateTimeUtil.formatAsMKKDate(update.getAsliEdimBaslangicTarihi()) : ""));

				putIntoOutbag(bagout, PARAM_KEY_DIFF_TABLE, PARAM_KEY_AE_BITIS_TARIHI,
				        formatPair(null != main.getAsliEdimBitisTarihi() ? MKKDateTimeUtil.formatAsMKKDate(main.getAsliEdimBitisTarihi()) : "",
						null != update.getAsliEdimBitisTarihi() ? MKKDateTimeUtil.formatAsMKKDate(update.getAsliEdimBitisTarihi()) : ""));

				putIntoOutbag(bagout, PARAM_KEY_DIFF_TABLE, PARAM_KEY_SATIS_VAADI_SURESI, formatPair(null != main.getSatisVaadiSuresi() ? main.getSatisVaadiSuresi().toString() : "",
						null != update.getSatisVaadiSuresi() ? update.getSatisVaadiSuresi().toString() : ""));

				putIntoOutbag(bagout, PARAM_KEY_DIFF_TABLE, PARAM_KEY_ACIKLAMA, formatPair(null != main.getAciklama() ? main.getAciklama() : "",
						null != update.getAciklama() ? update.getAciklama() : ""));

				putIntoOutbag(bagout, PARAM_KEY_DIFF_TABLE, PARAM_KEY_KURUL_KAYIT_TARIHI,
						formatPair(null != main.getKurulKararToplantiTarihi() ? MKKDateTimeUtil.formatAsMKKDate(main.getKurulKararToplantiTarihi()) : "",
								null != update.getKurulKararToplantiTarihi() ? MKKDateTimeUtil.formatAsMKKDate(update.getKurulKararToplantiTarihi()) : ""));

				putIntoOutbag(bagout, PARAM_KEY_DIFF_TABLE, PARAM_KEY_IFA_KURU, formatPair(null != main.getIfaKuru() ? main.getIfaKuru().toString() : "",
						null != update.getIfaKuru() ? update.getIfaKuru().toString() : ""));

				putIntoOutbag(bagout, PARAM_KEY_DIFF_TABLE, PARAM_KEY_AE_VAZGECME_SON_TARIHI,
						formatPair(null != main.getAsliEdimVazgecmeTarihi() ? MKKDateTimeUtil.formatAsMKKDate(main.getAsliEdimVazgecmeTarihi()) : "",
								null != update.getAsliEdimVazgecmeTarihi() ? MKKDateTimeUtil.formatAsMKKDate(update.getAsliEdimVazgecmeTarihi()) : ""));

				putIntoOutbag(bagout, PARAM_KEY_DIFF_TABLE, PARAM_KEY_AE_IFA_BASLANGIC_TARIHI,
						formatPair(null != main.getAsliEdimIfaBaslangicTarihi() ? MKKDateTimeUtil.formatAsMKKDate(main.getAsliEdimIfaBaslangicTarihi()) : "",
								null != update.getAsliEdimIfaBaslangicTarihi() ? MKKDateTimeUtil.formatAsMKKDate(update.getAsliEdimIfaBaslangicTarihi()) : ""));

				putIntoOutbag(bagout, PARAM_KEY_DIFF_TABLE, PARAM_KEY_AE_IFA_BITIS_TARIHI,
				        formatPair(null != main.getAsliEdimIfaBitisTarihi() ? MKKDateTimeUtil.formatAsMKKDate(main.getAsliEdimIfaBitisTarihi()) : "",
						null != update.getAsliEdimIfaBitisTarihi() ? MKKDateTimeUtil.formatAsMKKDate(update.getAsliEdimIfaBitisTarihi()) : ""));

				putIntoOutbag(bagout, PARAM_KEY_DIFF_TABLE, PARAM_KEY_TE_IFA_BASLANGIC_TARIHI,
						formatPair(null != main.getTaliEdimIfaBaslangicTarihi() ? MKKDateTimeUtil.formatAsMKKDate(main.getTaliEdimIfaBaslangicTarihi()) : "",
								null != update.getTaliEdimIfaBaslangicTarihi() ? MKKDateTimeUtil.formatAsMKKDate(update.getTaliEdimIfaBaslangicTarihi()) : ""));

				putIntoOutbag(bagout, PARAM_KEY_DIFF_TABLE, PARAM_KEY_TE_IFA_BITIS_TARIHI,
				        formatPair(null != main.getTaliEdimIfaBitisTarihi() ? MKKDateTimeUtil.formatAsMKKDate(main.getTaliEdimIfaBitisTarihi()) : "",
						null != update.getTaliEdimIfaBitisTarihi() ? MKKDateTimeUtil.formatAsMKKDate(update.getTaliEdimIfaBitisTarihi()) : ""));
				
				Member mbr = session.get(Member.class, isin.getMbrIdOid());
				putIntoOutbag(bagout, PARAM_KEY_DIFF_TABLE, PARAM_KEY_IHRACCI_UYE, formatPair(mbr.getMbrId(), mbr.getMbrId()));

				putIntoOutbag(bagout, PARAM_KEY_DIFF_TABLE, PARAM_KEY_ITFA_ODM_KATSAYI, formatPair(null != main.getItfaOdmKatsayi() ? main.getItfaOdmKatsayi().toString() : "",
						null != update.getItfaOdmKatsayi() ? update.getItfaOdmKatsayi().toString() : ""));
				
				SP secClassSp = new SP();
				secClassSp.put(PARAM_KEY_SEC_TYPE_CODE, isin.getDetClassCode());
				secClassSp.setServiceName(MksServiceEnum.SEC_GET_SEC_CLASS);
				secClassSp = ServiceExecuter.execute(secClassSp);
				if (!StringUtils.isEmpty(secClassSp.getAsString(PARAM_KEY_SEC_CLASS_CODE))) {
					putIntoOutbag(bagout, PARAM_KEY_DIFF_TABLE, PARAM_KEY_KIYMET_SINIFI,
					        formatPair(secClassSp.getAsString(PARAM_KEY_SEC_CLASS_CODE), secClassSp.getAsString(PARAM_KEY_SEC_CLASS_CODE)));
				}

			}
			else {
				return bagout;
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		return bagout;
	}

	private static void putIntoOutbag(CSBag outBag, String table,
			String key, String[] pair) {
		outBag.put(table, 0, key, pair[1]);
		outBag.put(table, 1, key, pair[0]);
	}

	private static String[] formatPair(String currentVal, String candidateVal) {

		boolean isCurrentEmpty = StringUtils.isEmpty(currentVal);
		boolean isCandidateEmpty = StringUtils.isEmpty(candidateVal);

		if (isCurrentEmpty && isCandidateEmpty) {
			return new String[] { "", "" };
		}
		else if (isCurrentEmpty) {
			return new String[] { "", candidateVal };
		}
		else if (isCandidateEmpty) {
			return new String[] { currentVal, SILINDI };
		}
		else {
			if (candidateVal.equals(currentVal))
				return new String[] { currentVal, "" };
			else
				return new String[] { currentVal, candidateVal };
		}

	}

	private static final String SILINDI = "SİLİNDİ";

}