package tr.com.mkk.ksp.securities.presentation.aurora;

import java.math.BigDecimal;
import java.util.List;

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
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.MemberModel;
import tr.com.mkk.ksp.core.util.SPUtil;
import tr.com.mkk.ksp.securities.internal.IsinParamMappingUtil;
import tr.com.mkk.ksp.securities.internal.SecuritiesConstants;
import tr.com.mkk.ksp.securities.internal.SecuritiesUtil;
import tr.com.mkk.ksp.securities.orm.IsinsMic;
import tr.com.mkk.ksp.securities.orm.SecurityEntry;

public class TM11AU extends AuroraScreenUI {
	private static final String SILINDI = "SİLİNDİ";

	@AuroraService(serviceName = AuroraServiceEnum.MKK_SECURITIES_TM11AU_GET_SECURITY_ENTRY_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_SECURITIES_TM11AU_GET_SECURITY_ENTRY_LIST)
 public static CSBag getSecurityEntryList(CSBag inBag) throws CSException, KSPException {
		CSBag outBag = new CSBag();
		Session session = null;
		try {
			session = HibernateUtil.getSession();

			String mbrId = CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString();

			String q = "select e from SecurityEntry e where e.opStat =:opStat ";
			if (!("".equals(inBag.get("ISIN").toString())))
				q = q + " and  e.isin =:isin ";

			if (!mbrId.equals(KSPConstants.MKK_CODE))
				q = q + " and  e.mbrIdOid =:mbrIdOid ";

			Query<?> query = session.createQuery(q);
			query.setParameter("opStat", inBag.get("OP_STAT").toString());

			if (!("".equals(inBag.get("ISIN").toString())))
				query.setParameter("isin", inBag.get("ISIN").toString());

			if (!mbrId.equals(KSPConstants.MKK_CODE))
				query.setParameter("mbrIdOid", new MemberModel().findByMbrId(mbrId).getObjid());

			List list = query.list();
			for (int i = 0; i < list.size(); i++) {
				SecurityEntry entry = (SecurityEntry) list.get(i);
				outBag.put("LIST", i, "OBJID", null != entry.getObjid() ? entry.getObjid() : "");
				outBag.put("LIST", i, "ISIN", null != entry.getIsin() ? entry.getIsin() : "");
				outBag.put("LIST", i, "KIYMET_TURU", null != entry.getDetClassCode() ? entry.getDetClassCode() : "");
				String kiymetSinifi = SecuritiesUtil.getSecClass(new SP().put("SEC_TYPE_CODE", entry.getDetClassCode()))
						.getAsString("SEC_CLASS_CODE");
				outBag.put("LIST", i, "SEC_CLASS", kiymetSinifi);
				if (("Fon".equals(kiymetSinifi) || ("BYF".equals(kiymetSinifi)))) {
					outBag.put("LIST", i, "SERMAYE_TAVANI", null != entry.getRegCapitalCeiling() ? entry.getRegCapitalCeiling().toString() : "");
				}
				else {
					outBag.put("LIST", i, "SERMAYE_TAVANI", "");
				}
				SP m = SecuritiesUtil.getMember(entry.getMbrIdOid(), "");
				outBag.put("LIST", i, "KURUM_KODU", null != m.getAsString("MBR_ID") ? m.getAsString("MBR_ID") : "");
				outBag.put("LIST", i, "VADE_TARIHI", null != entry.getVadesi() ? entry.getVadesi() : "");
				outBag.put("LIST", i, "ALO_MKK", null != entry.getAlomkk() ? entry.getAlomkk().toString() : "");
				outBag.put("LIST", i, "IVR", null != entry.getIvrCode() ? entry.getIvrCode() : "");
				outBag.put("LIST", i, "KIYMET_YONETICISI", null != entry.getKiymetYoneticisi() ? entry.getKiymetYoneticisi() : "");
				outBag.put("LIST", i, "KAYDI_DEGER", null != entry.getRegValue() ? entry.getRegValue().toString() : "");
				outBag.put("LIST", i, "YasaklılıkDurumu", null != entry.getSecBanStat() ? entry.getSecBanStat() : "");
				outBag.put("LIST", i, "Borsa", null != entry.getExchCode() ? entry.getExchCode() : "");
				outBag.put("LIST", i, "TakasKodu", null != entry.getChSecCode() ? entry.getChSecCode() : "");
				outBag.put("LIST", i, "TakasGrubu", null != entry.getGroupCode() ? entry.getGroupCode() : "");
				outBag.put("LIST", i, "JOINTDECLARATIONCODE", null != entry.getJointDeclarationCode() ? entry.getJointDeclarationCode() : "");
				outBag.put("LIST", i, "KIYMETDURUMU", null != entry.getSecStat() ? entry.getSecStat() : "");
				Currency curr = SecuritiesUtil.getCurrCode(entry.getCurrCode());
				outBag.put("LIST", i, "DOVIZKODU", null != curr.getCurrencyCode() ? curr.getCurrencyCode() : "");
				outBag.put("LIST", i, "PIYASA", null != entry.getXmarket() ? entry.getXmarket().getXmarketCode() : "");
				outBag.put("LIST", i, "EnAzIslemAdedi", null != entry.getMinOpNumber() ? entry.getMinOpNumber().toString() : "");
				outBag.put("LIST", i, "KomisyondaDolasım", null != entry.getCommissionState() ? entry.getCommissionState() : "");
				outBag.put("LIST", i, "ISIN_MIC_OID", null != entry.getMic().getMic() ? entry.getMic().getMic() : "");
				outBag.put("LIST", i, "CFI", null != entry.getCfi() ? entry.getCfi() : "");
				outBag.put("LIST", i, "LEI", null != entry.getLei() ? entry.getLei() : "");
				outBag.put("LIST", i, "MENKUL_KIYMET", null != entry.getIsinDesc() ? entry.getIsinDesc() : "");
				outBag.put("LIST", i, "TERTIP_GRUBU", null != entry.getSeriesGroup() ? entry.getSeriesGroup() : "");
				outBag.put("LIST", i, "BAGLI_GRUP", null != entry.getBagliGrupDesc() ? entry.getBagliGrupDesc() : "");
				outBag.put("LIST", i, "SERMAYE_TURU", null != entry.getSermayeTuru() ? entry.getSermayeTuru() : "");
				outBag.put("LIST", i, "IHRAC_TARIHI", null != entry.getExportDate() ? new MKKDateTime(entry.getExportDate()).toString() : "");
				outBag.put("LIST", i, "SERMAYE_NORM", null != entry.getCapital() ? entry.getCapital().toString() : "");
				outBag.put("LIST", i, "TTSG_TARIH", null != entry.getTtsgDate() ? entry.getTtsgDate() : "");
				outBag.put("LIST", i, "TTSG_NO", null != entry.getTtsgNo() ? entry.getTtsgNo() : "");
				outBag.put("LIST", i, "TAHSISLI", null != entry.getSatisSekli() ? entry.getSatisSekli().toString() : "");
				outBag.put("LIST", i, "ODEME_TURU", StringUtils.isNotBlank(entry.getOdemeTuru()) ? entry.getOdemeTuru().toString() : "");
				outBag.put("LIST", i, "KUPON_SAYISI", null != entry.getKuponSayisi() ? entry.getKuponSayisi().toString() : "");
				outBag.put("LIST", i, "TAKSIT_SAYISI", null != entry.getTaksitSayisi() ? entry.getTaksitSayisi().toString() : "");
				outBag.put("LIST", i, "MARKET_TYPE", null != entry.getMarketType() ? entry.getMarketType() : "");
				outBag.put("LIST", i, "VADE_BASLANGIC_TARIHI", null != entry.getMaturityStartDate()
						? MKKDateTimeUtil.formatAsDateDot(MKKDateTimeUtil.parseMKKDateFormattedString(entry.getMaturityStartDate())) : "");
				outBag.put("LIST", i, "IHR_DOVIZ_KURU", null != entry.getIhracDovizKuru() ? entry.getIhracDovizKuru().toString() : "");
				outBag.put("LIST", i, "SATIS_SEKLI", null != entry.getSatisSekli() ? entry.getSatisSekli().toString() : "");
				outBag.put("LIST", i, "SALE_PLACE", null != entry.getSalePlace() ? entry.getSalePlace().toString() : "");
				outBag.put("LIST", i, "KAYDI_IHRAC", null != entry.getKaydiIhrac() ? entry.getKaydiIhrac().toString() : "");
				outBag.put("LIST", i, "YYF_CODE", null != entry.getYyfCode() ? SecuritiesUtil.getYyfCode(entry.getYyfCode()).getYyfCode().toString() : "");
				outBag.put("LIST", i, "KURUL_KAYIT_UCRETI", null != entry.getRegFeeType() ? entry.getRegFeeType().toString() : "");
				outBag.put("LIST", i, "ISIN_NEDEN", null != entry.getKitleFonlama() ? entry.getKitleFonlama() : "");
				outBag.put("LIST", i, "SPAN_REF", null != entry.getSpanRef() ? entry.getSpanRef() : "");
				outBag.put("LIST", i, "PROJECT_START_DATE", null != entry.getProjectStartDate() ? entry.getProjectStartDate() : "");
				outBag.put("LIST", i, "PROJECT_ID", null != entry.getProjectId() ? entry.getProjectId() : "");

				if (null != entry.getValidity())
					outBag.put("LIST", i, "VALIDITY", MKKDateTimeUtil.formatAsMKKDate(entry.getValidity()));
				else
					outBag.put("LIST", i, "VALIDITY", "");
				if (null != entry.getInvalidity())
					outBag.put("LIST", i, "INVALIDITY", MKKDateTimeUtil.formatAsMKKDate(entry.getInvalidity()));
				else
					outBag.put("LIST", i, "INVALIDITY", "");

			}
		}
		catch (Exception e) {
			handleException(e);
		}
		finally {

		}
		return outBag;
	}

	/**
	 * @servicename MKK_SECURITIES_TM11AU_GET_ISIN_ENTRY_LIST Bu servis ilgili kiymet icin, guncelleme girisi ile simdiki alanlari karsilastirir
	 * @param inBag
	 * @return
	 * @throws CSException
	 * @throws KSPException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_SECURITIES_TM11AU_GET_ISIN_ENTRY_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_SECURITIES_TM11AU_GET_ISIN_ENTRY_LIST)
 public static CSBag getIsinEntryList(CSBag inBag) throws CSException, KSPException {
		CSBag outBag = new CSBag();
		try {

			if (!SPUtil.existsInCSBagAndNotBlank(inBag, "ISIN"))
				return outBag;

			String isin = inBag.get("ISIN").toString();

			SecurityEntry entry = getSecurityEntry(isin, SecuritiesConstants.STAT_GUNCELLEME);
			IsinsMic isinMic = getIsinMic(isin);


			putIntoOutbag(outBag, "LIST", "OBJID", formatPair("", entry.getObjid()));
			putIntoOutbag(outBag, "LIST", "ISIN", formatPair(isinMic.getIsin().getIsin(), entry.getIsin()));
			putIntoOutbag(outBag, "LIST", "KIYMET_TURU", formatPair(isinMic.getIsin().getDetClassCode(), entry.getDetClassCode()));
			putIntoOutbag(outBag, "LIST", "KURUM_KODU",
					formatPair(SecuritiesUtil.getMember(isinMic.getIsin().getMbrIdOid(), "").getAsString("MBR_ID"),
							SecuritiesUtil.getMember(entry.getMbrIdOid(), "").getAsString("MBR_ID")));
			putIntoOutbag(outBag, "LIST", "IHR_DOVIZ_KURU",
					formatPair(isinMic.getIsin().getIhracDovizKuru() == null ? "" : isinMic.getIsin().getIhracDovizKuru().toString(),
							entry.getIhracDovizKuru() == null ? "" : entry.getIhracDovizKuru().toString()));
			String ks1 = SecuritiesUtil.getSecClass(new SP().put("SEC_TYPE_CODE", isinMic.getIsin().getDetClassCode())).getAsString("SEC_CLASS_CODE");
			String ks2 = SecuritiesUtil.getSecClass(new SP().put("SEC_TYPE_CODE", entry.getDetClassCode())).getAsString("SEC_CLASS_CODE");
			putIntoOutbag(outBag, "LIST", "SEC_CLASS", formatPair(ks1, ks2));

			BigDecimal sermayeTavani1 = ("Fon".equals(ks1) || ("BYF".equals(ks1))) ? isinMic.getIsin().getRegCapitalCeiling() : null;
			BigDecimal sermayeTavani2 = ("Fon".equals(ks2) || ("BYF".equals(ks2))) ? entry.getRegCapitalCeiling() : null;

			putIntoOutbag(outBag, "LIST", "SERMAYE_TAVANI", formatPair(toStr(sermayeTavani1), toStr(sermayeTavani2)));
			putIntoOutbag(outBag, "LIST", "VADE_TARIHI", formatPair(isinMic.getIsin().getVadesi() == null ? ""
					: MKKDateTimeUtil.formatAsDateDot(MKKDateTimeUtil.parseMKKDateFormattedString(isinMic.getIsin().getVadesi())),
					entry.getVadesi() == null ? "" : MKKDateTimeUtil.formatAsDateDot(MKKDateTimeUtil.parseMKKDateFormattedString(entry.getVadesi()))));
			putIntoOutbag(outBag, "LIST", "ALO_MKK", formatPair(toStr(isinMic.getIsin().getAlomkk()), toStr(entry.getAlomkk())));
			putIntoOutbag(outBag, "LIST", "IVR", formatPair(isinMic.getIsin().getIvrCode(), entry.getIvrCode()));
			putIntoOutbag(outBag, "LIST", "KIYMET_YONETICISI", formatPair(isinMic.getIsin().getKiymetYoneticisi(), entry.getKiymetYoneticisi()));
			putIntoOutbag(outBag, "LIST", "KAYDI_DEGER", formatPair(toStr(isinMic.getIsin().getRegValue()), toStr(entry.getRegValue())));
			putIntoOutbag(outBag, "LIST", "YasaklılıkDurumu", formatPair(isinMic.getSecBanStat(), entry.getSecBanStat()));
			putIntoOutbag(outBag, "LIST", "Borsa", formatPair(isinMic.getExchCode(), entry.getExchCode()));
			putIntoOutbag(outBag, "LIST", "TakasKodu", formatPair(isinMic.getChSecCode(), entry.getChSecCode()));
			putIntoOutbag(outBag, "LIST", "TakasGrubu", formatPair(isinMic.getGroupCode(), entry.getGroupCode()));
			putIntoOutbag(outBag, "LIST", "JOINTDECLARATIONCODE", formatPair(isinMic.getJointDeclarationCode(), entry.getJointDeclarationCode()));
			putIntoOutbag(outBag, "LIST", "KIYMETDURUMU", formatPair(isinMic.getSecStat(), entry.getSecStat()));
			putIntoOutbag(outBag, "LIST", "VADE_BASLANGIC_TARIHI", formatPair(isinMic.getIsin().getMaturityStartDate() == null ? ""
					: MKKDateTimeUtil.formatAsDateDot(MKKDateTimeUtil.parseMKKDateFormattedString(isinMic.getIsin().getMaturityStartDate())),
					entry.getMaturityStartDate() == null ? ""
							: MKKDateTimeUtil.formatAsDateDot(MKKDateTimeUtil.parseMKKDateFormattedString(entry.getMaturityStartDate()))));

			Currency c1 = SecuritiesUtil.getCurrCode(isinMic.getCurrCode());
			Currency c2 = SecuritiesUtil.getCurrCode(entry.getCurrCode());
			putIntoOutbag(outBag, "LIST", "DOVIZKODU", formatPair(c1.getCurrencyCode(), c2.getCurrencyCode()));

			if (!StringUtils.isEmpty(null == isinMic.getXmarket() ? "" : isinMic.getXmarket().getXmarketCode())
					&& !StringUtils.isEmpty(null == entry.getXmarket() ? "" : entry.getXmarket().getXmarketCode())) {
				putIntoOutbag(outBag, "LIST", "PIYASA", formatPair(isinMic.getXmarket().getXmarketCode(), entry.getXmarket().getXmarketCode()));
			}

			putIntoOutbag(outBag, "LIST", "EnAzIslemAdedi", formatPair(toStr(isinMic.getMinOpNumber()), toStr(entry.getMinOpNumber())));
			putIntoOutbag(outBag, "LIST", "KomisyondaDolasım", formatPair(isinMic.getCommissionState(), entry.getCommissionState()));
			putIntoOutbag(outBag, "LIST", "ISIN_MIC_OID", formatPair(isinMic.getMic().getMic(), entry.getMic().getMic()));
			putIntoOutbag(outBag, "LIST", "CFI", formatPair(isinMic.getIsin().getCfi(), entry.getCfi()));
			putIntoOutbag(outBag, "LIST", "LEI", formatPair(isinMic.getIsin().getLei(), entry.getLei()));
			putIntoOutbag(outBag, "LIST", "MENKUL_KIYMET", formatPair(isinMic.getIsin().getIsinDesc(), entry.getIsinDesc()));
			putIntoOutbag(outBag, "LIST", "TERTIP_GRUBU", formatPair(isinMic.getIsin().getSeriesGroup(), entry.getSeriesGroup()));
			putIntoOutbag(outBag, "LIST", "BAGLI_GRUP", formatPair(isinMic.getIsin().getBagliGrupDesc(), entry.getBagliGrupDesc()));
			putIntoOutbag(outBag, "LIST", "SERMAYE_TURU", formatPair(isinMic.getIsin().getSermayeTuru(), entry.getSermayeTuru()));
			putIntoOutbag(outBag, "LIST", "SERMAYE_NORM", formatPair2(toStr(isinMic.getIsin().getCapital()), toStr(entry.getCapital())));
			putIntoOutbag(outBag, "LIST", "KUPON_SAYISI", formatPair(toStr(isinMic.getIsin().getKuponSayisi()), toStr(entry.getKuponSayisi())));
			putIntoOutbag(outBag, "LIST", "TAKSIT_SAYISI", formatPair(toStr(isinMic.getIsin().getTaksitSayisi()), toStr(entry.getTaksitSayisi())));
			putIntoOutbag(outBag, "LIST", "MARKET_TYPE", formatPair(toStr(isinMic.getIsin().getMarketType()), toStr(entry.getMarketType())));
			putIntoOutbag(outBag, "LIST", "KURUL_KAYIT_UCRETI", formatPair(toStr(isinMic.getIsin().getRegFeeType()), toStr(entry.getRegFeeType())));
			putIntoOutbag(outBag, "LIST", "ODEME_TURU", formatPair(toStr(isinMic.getIsin().getOdemeTuru()), toStr(entry.getOdemeTuru())));
			putIntoOutbag(outBag, "LIST", "TTSG_TARIH", formatPair(isinMic.getIsin().getTtsgDate() == null ? ""
					: MKKDateTimeUtil.formatAsDateDot(MKKDateTimeUtil.parseMKKDateFormattedString(isinMic.getIsin().getTtsgDate())),
					entry.getTtsgDate() == null ? "" : MKKDateTimeUtil.formatAsDateDot(MKKDateTimeUtil.parseMKKDateFormattedString(entry.getTtsgDate()))));
			putIntoOutbag(outBag, "LIST", "IHRAC_TARIHI", formatPair(
					isinMic.getIsin().getExportDate() != null ? MKKDateTimeUtil.formatAsDateDot(isinMic.getIsin().getExportDate()) : "",
					entry.getExportDate() != null ? MKKDateTimeUtil.formatAsDateDot(entry.getExportDate()) : ""));
			putIntoOutbag(outBag, "LIST", "TTSG_NO", formatPair(isinMic.getIsin().getTtsgNo(), entry.getTtsgNo()));
			putIntoOutbag(outBag, "LIST", "TAHSISLI", formatPair(isinMic.getIsin().getSatisSekli(), entry.getSatisSekli()));
			putIntoOutbag(outBag, "LIST", "VALIDITY",
					formatPair(isinMic.getValidity() == null ? "" : MKKDateTimeUtil.formatAsDateDot(isinMic.getValidity()),
							entry.getValidity() == null ? "" : MKKDateTimeUtil.formatAsDateDot(entry.getValidity())));
			putIntoOutbag(outBag, "LIST", "INVALIDITY",
					formatPair(isinMic.getInvalidity() == null ? "" : MKKDateTimeUtil.formatAsDateDot(isinMic.getInvalidity()),
							entry.getInvalidity() == null ? "" : MKKDateTimeUtil.formatAsDateDot(entry.getInvalidity())));
			putIntoOutbag(outBag, "LIST", "SALE_PLACE", formatPair(isinMic.getIsin().getSalePlace(), entry.getSalePlace()));
			putIntoOutbag(outBag, "LIST", "YYF_CODE",
					formatPair(isinMic.getIsin().getYyfCodeOid() == null ? "" : SecuritiesUtil.getYyfCode(toStr(isinMic.getIsin().getYyfCodeOid())).getYyfCode(),
							entry.getYyfCode() == null ? "" : SecuritiesUtil.getYyfCode(toStr(entry.getYyfCode())).getYyfCode()));
			putIntoOutbag(outBag, "LIST", "KAYDI_IHRAC", formatPair(isinMic.getIsin().getKaydiIhrac(), entry.getKaydiIhrac()));

			putIntoOutbag(outBag, "LIST", "ISIN_NEDEN", formatPair(isinMic.getIsin().getKitleFonlama(), entry.getKitleFonlama()));
			putIntoOutbag(outBag, "LIST", "SPAN_REF", formatPair(isinMic.getIsin().getSpanRef(), entry.getSpanRef()));
			
			putIntoOutbag(outBag, "LIST", "PROJECT_START_DATE", formatPair(isinMic.getIsin().getProjectStartDate(), entry.getProjectStartDate()));
			putIntoOutbag(outBag, "LIST", "PROJECT_ID", formatPair(isinMic.getIsin().getProjectId(), entry.getProjectId()));



		}
		catch (Exception e) {
			handleException(e);
		}
		finally {

		}
		return outBag;
	}

	private static String toStr(Object obj) {
		return obj == null ? "" : obj.toString();
	}

	private static IsinsMic getIsinMic(String isin) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			Query q = session.createQuery("select isin from IsinsMic as isin where isin.isin.isin =:isin ");
			q.setParameter("isin", isin);
			List list = q.list();
			if (list.size() > 0)
				return (IsinsMic) list.get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}

	private static SecurityEntry getSecurityEntry(String isin,
			String opStat) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			Query<?> query = session.createQuery(" select entry from SecurityEntry entry where entry.isin =:isin and entry.opStat= :opStat");
			query.setParameter("isin", isin);
			query.setParameter("opStat", opStat);
			List list = query.list();
			if (list.size() > 0)
				return (SecurityEntry) list.get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}

	private static void putIntoOutbag(CSBag outBag, String table,
			String key, String[] pair/* {current,candidate} */) {
		outBag.put(table, 0, key, pair[1]);
		outBag.put(table, 1, key, pair[0]);
	}

	/**
	 * 
	 * @param currentVal
	 * @param candidateVal
	 * @return String[]{formattedCurrent, formattedCandidate}
	 */
	private static String[] formatPair(String currentVal, String candidateVal) {

		boolean isCurrentEmpty = StringUtils.isEmpty(currentVal);
		boolean isCandidateEmpty = StringUtils.isEmpty(candidateVal);

		if (isCurrentEmpty && isCandidateEmpty) {
			return new String[] { "", "" };
		}
		else if (isCurrentEmpty && !isCandidateEmpty) {
			return new String[] { "", candidateVal };
		}
		else if (!isCurrentEmpty && isCandidateEmpty) {
			return new String[] { currentVal, SILINDI };
		}
		else {
			if (candidateVal.equals(currentVal))
				return new String[] { currentVal, "" };
			else
				return new String[] { currentVal, candidateVal };
		}

	}

	private static String[] formatPair2(String currentVal, String candidateVal) {

		boolean isCurrentEmpty = StringUtils.isEmpty(currentVal);
		boolean isCandidateEmpty = StringUtils.isEmpty(candidateVal);
		if (isCurrentEmpty && isCandidateEmpty) {
			return new String[] { "", "" };
		}
		else if (isCurrentEmpty && !isCandidateEmpty) {
			return new String[] { "", candidateVal };
		}
		else if (!isCurrentEmpty && isCandidateEmpty) {
			return new String[] { currentVal, "" };
		}
		else {
			if (candidateVal.equals(currentVal))
				return new String[] { currentVal, currentVal };
			else
				return new String[] { currentVal, candidateVal };
		}

	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_SECURITIES_TM11AU_PROCESS)
 public static CSBag process(CSBag inBag) throws CSException, KSPException {
		CSBag outBag = new CSBag();

		try {
			String purpose = "", messageText = "";

			if (inBag.get("PURPOSE").toString().equals("APPROVE")) {
				purpose = SecuritiesConstants.PURPOSE_APPROVE;
			}
			else if (inBag.get("PURPOSE").toString().equals("CANCEL"))
				purpose = SecuritiesConstants.PURPOSE_CANCEL;

			SP message = createMessage(inBag, KSPConstants.KIYMET_TANIMLAMA, purpose);


			boolean check = false;
			for (int i = 0; i < inBag.getSize("TABLE"); ++i) {
				if (inBag.get("TABLE", i, "CHECK").toBoolean()) {
					check = true;
					break;
				}
			}
			if (!check) {
				createScreenMessage(outBag, "Herhangi bir kayıt seçilmedi.");

				return outBag;
			}

			for (int i = 0; i < inBag.getSize("TABLE"); ++i) {
				if (inBag.get("TABLE", i, "CHECK").toBoolean()) {
					try {
						messageText += i + 1;
						if (inBag.get("PURPOSE").toString().equals("APPROVE")) {

							if (!inBag.get("ISLEM").toString().equals("SG")
									&& (inBag.get("TABLE", i, "SEC_CLASS").toString().equals(SecuritiesConstants.SECURITY_TYPE_HAKLAR)
											|| inBag.get("TABLE", i, "SEC_CLASS").toString().equals(SecuritiesConstants.SECURITY_TYPE_HISSE_SENEDI))
									&& inBag.get("TABLE", i, "JOINTDECLARATIONCODE").toString().equals("")) {
								throw new KSPException(ErrorConstants.TM965_errorCode,
										"Kıymet sınıfı HS veya HK ise fiili dolaşım grup kodu girilmelidir");
							}

							if (!inBag.get("ISLEM").toString().equals("SG")
									&& (!(inBag.get("TABLE", i, "SEC_CLASS").toString().equals(SecuritiesConstants.SECURITY_TYPE_HAKLAR)
											|| inBag.get("TABLE", i, "SEC_CLASS").toString().equals(SecuritiesConstants.SECURITY_TYPE_HISSE_SENEDI)))
									&& !inBag.get("TABLE", i, "JOINTDECLARATIONCODE").toString().equals("")) {
								throw new KSPException(ErrorConstants.TM966_errorCode,
										"Kıymet sınıfı HS veya HK değil ise fiili dolaşım grup kodu girilmemelidir.");
							}
							if (!inBag.get("ISLEM").toString().equals("SG")
									&& (inBag.get("TABLE", i, "SEC_CLASS").toString().equals(KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL)
											|| inBag.get("TABLE", i, "SEC_CLASS").toString().equals(KSPConstants.SECURITY_CLASS_CODE_VDK))
									|| inBag.get("TABLE", i, "SEC_CLASS").toString().equals(SecuritiesConstants.SECURITY_TYPE_FON)) {

								if (StringUtils.equals(SecuritiesConstants.ODEME_TURU_TL_ODEMELI, inBag.get("TABLE", i, "ODEME_TURU").toString())
										&& !StringUtils.equals(KSPConstants.CURR_CODE_TRY, inBag.get("TABLE", i, "DOVIZKODU").toString())) {
									throw new KSPException(ErrorConstants.TM653_errorCode,
											"Ödeme Türü TL ödemeli ise Döviz Kodu Türk Lirası girilmelidir.");
								}
								if (!StringUtils.equals(SecuritiesConstants.ODEME_TURU_TL_ODEMELI, inBag.get("TABLE", i, "ODEME_TURU").toString())
										&& (StringUtils.equals(KSPConstants.CURR_CODE_TRY, inBag.get("TABLE", i, "DOVIZKODU").toString())
												|| StringUtils.equals(KSPConstants.CURR_CODE_TRL, inBag.get("TABLE", i, "DOVIZKODU").toString()))) {
									throw new KSPException(ErrorConstants.TM654_errorCode,
											"Ödeme Türü Döviz Ödemeli veya Dövize Endeksli ise Döviz Kodu Türk Lirası girilmemelidir.");
								}
							}
							if (SecuritiesConstants.SECURITY_TYPE_HISSE_SENEDI.equals(inBag.get("TABLE", i, "KIYMET_TURU").toString())
									&& KSPConstants.TAKAS_GRUP_KODU_ESKI.equals(inBag.get("TABLE", i, "TakasGrubu").toString()) &&
									!"E".equals(inBag.get("TABLE", i, "JOINTDECLARATIONCODE").toString()))
								throw new KSPException(ErrorConstants.H400_errorCode, "");
							if (SecuritiesConstants.SECURITY_TYPE_HISSE_SENEDI.equals(inBag.get("TABLE", i, "KIYMET_TURU").toString())
									&& KSPConstants.TAKAS_GRUP_KODU_MAKBUZ.equals(inBag.get("TABLE", i, "TakasGrubu").toString()) &&
									!("M".equals(inBag.get("TABLE", i, "JOINTDECLARATIONCODE").toString())
											|| "IM".equals(inBag.get("TABLE", i, "JOINTDECLARATIONCODE").toString())))
								throw new KSPException(ErrorConstants.H401_errorCode, "");
							if (SecuritiesConstants.SECURITY_TYPE_HISSE_SENEDI.equals(inBag.get("TABLE", i, "KIYMET_TURU").toString())
									&& KSPConstants.TAKAS_GRUP_KODU_IMTIYAZ.equals(inBag.get("TABLE", i, "TakasGrubu").toString()) &&
									!"I".equals(inBag.get("TABLE", i, "JOINTDECLARATIONCODE").toString()))
								throw new KSPException(ErrorConstants.H402_errorCode, "");
							if (SecuritiesConstants.SECURITY_TYPE_HAKLAR.equals(inBag.get("TABLE", i, "KIYMET_TURU").toString())
									&& KSPConstants.TAKAS_GRUP_KODU_RUCHAN.equals(inBag.get("TABLE", i, "TakasGrubu").toString()) &&
									!("R".equals(inBag.get("TABLE", i, "JOINTDECLARATIONCODE").toString())
											|| "IR".equals(inBag.get("TABLE", i, "JOINTDECLARATIONCODE").toString())))
								throw new KSPException(ErrorConstants.H403_errorCode, "");
						}

						SP temp = new SP();
						temp.putAll(message);
						temp.put("OBJID", inBag.get("TABLE", i, "OBJID").toString());
						temp.put("ISIN", inBag.get("TABLE", i, "ISIN").toString());
						temp.put("ISLEM", inBag.get("ISLEM").toString());
						temp.put("IHRACCI_UYE_KODU", inBag.get("UYE").toString());
						if (inBag.get("TABLE", i, "ISIN").toString().equals("")) {
							ExceptionHandler.throwCSException("Yapmak istediğiniz işlem için  bir ISIN seçilmelidir.");
						}
						temp.put("KIYMET_TURU", inBag.get("TABLE", i, "KIYMET_TURU").toString());
						temp.put("VADE_TARIHI", inBag.get("TABLE", i, "VADE_TARIHI").toString());

						temp.put("SERMAYE_TAVANI", inBag.get("TABLE", i, "SERMAYE_TAVANI").toString());

						if (inBag.get("PURPOSE").toString().equals("APPROVE")) {
							temp.put("KIYMET_SINIFI", inBag.get("TABLE", i, "SEC_CLASS").toString());

							// giriş onay işleminde tablodaki bütüm alanlar için
							// ayrı ayrı isin log atılacak
							temp.put(IsinParamMappingUtil.FIELD_MIC, inBag.get("TABLE", i, "ISIN_MIC_OID").toString());
							temp.put(IsinParamMappingUtil.FIELD_CFI, inBag.get("TABLE", i, "CFI").toString());
							temp.put(IsinParamMappingUtil.FIELD_LEI, inBag.get("TABLE", i, "LEI").toString());
							temp.put(IsinParamMappingUtil.FIELD_DET_CLASS_CODE, inBag.get("TABLE", i, "KIYMET_TURU").toString());
							temp.put(IsinParamMappingUtil.FIELD_MBR_ID, inBag.get("TABLE", i, "KURUM_KODU").toString());
							temp.put(IsinParamMappingUtil.FIELD_IHRAC_TARIHI, inBag.get("TABLE", i, "IHRAC_TARIHI").toString());
							temp.put(IsinParamMappingUtil.FIELD_VADESI, inBag.get("TABLE", i, "VADE_TARIHI").toString());
							temp.put(IsinParamMappingUtil.FIELD_ALOMKK, inBag.get("TABLE", i, "ALO_MKK").toString());
							temp.put(IsinParamMappingUtil.FIELD_IVR_CODE, inBag.get("TABLE", i, "IVR").toString());
							temp.put(IsinParamMappingUtil.FIELD_KIYMET_YONETICISI, inBag.get("TABLE", i, "KIYMET_YONETICISI").toString());
							temp.put(IsinParamMappingUtil.FIELD_REG_VALUE, inBag.get("TABLE", i, "KAYDI_DEGER").toString());
							temp.put(IsinParamMappingUtil.FIELD_BAGLI_GRUP_DESC, inBag.get("TABLE", i, "BAGLI_GRUP").toString());
							temp.put(IsinParamMappingUtil.FIELD_PRIV_PLACEMENT_FLAG, inBag.get("TABLE", i, "TAHSISLI").toString());
							temp.put(IsinParamMappingUtil.FIELD_ISIN_DESC, inBag.get("TABLE", i, "MENKUL_KIYMET").toString());
							temp.put(IsinParamMappingUtil.FIELD_SERIES_GROUP, inBag.get("TABLE", i, "TERTIP_GRUBU").toString());
							temp.put(IsinParamMappingUtil.FIELD_SERMAYE_TURU, inBag.get("TABLE", i, "SERMAYE_TURU").toString());
							temp.put(IsinParamMappingUtil.FIELD_REG_CAPITAL_CEILING, inBag.get("TABLE", i, "SERMAYE_TAVANI").toString());
							temp.put(IsinParamMappingUtil.FIELD_CAPITAL, inBag.get("TABLE", i, "SERMAYE_NORM").toString());
							temp.put(IsinParamMappingUtil.FIELD_TTSG_DATE, inBag.get("TABLE", i, "TTSG_TARIH").toString());
							temp.put(IsinParamMappingUtil.FIELD_TTSG_NO, inBag.get("TABLE", i, "TTSG_NO").toString());
							temp.put(IsinParamMappingUtil.FIELD_SEC_BAN_STAT, inBag.get("TABLE", i, "YasaklılıkDurumu").toString());
							temp.put(IsinParamMappingUtil.FIELD_EXCH_CODE, inBag.get("TABLE", i, "Borsa").toString());
							temp.put(IsinParamMappingUtil.FIELD_CH_SEC_CODE, inBag.get("TABLE", i, "TakasKodu").toString());
							temp.put(IsinParamMappingUtil.FIELD_GROUP_CODE, inBag.get("TABLE", i, "TakasGrubu").toString());
							temp.put(IsinParamMappingUtil.FIELD_ODEME_TURU, inBag.get("TABLE", i, "ODEME_TURU").toString());
							temp.put(IsinParamMappingUtil.FIELD_KUPON_SAYISI, inBag.get("TABLE", i, "KUPON_SAYISI").toString());
							temp.put(IsinParamMappingUtil.FIELD_TAKSIT_SAYISI, inBag.get("TABLE", i, "TAKSIT_SAYISI").toString());
							temp.put(IsinParamMappingUtil.FIELD_JOINT_DECLARATION_CODE, inBag.get("TABLE", i, "JOINTDECLARATIONCODE").toString());
							temp.put(IsinParamMappingUtil.FIELD_SEC_STAT, inBag.get("TABLE", i, "KIYMETDURUMU").toString());
							temp.put(IsinParamMappingUtil.FIELD_CURR_CODE, inBag.get("TABLE", i, "DOVIZKODU").toString());
							temp.put(IsinParamMappingUtil.FIELD_XMARKET_CODE, inBag.get("TABLE", i, "PIYASA").toString());
							temp.put(IsinParamMappingUtil.FIELD_MIN_OP_NUMBER, inBag.get("TABLE", i, "EnAzIslemAdedi").toString());
							temp.put(IsinParamMappingUtil.FIELD_VALIDITY, inBag.get("TABLE", i, "VALIDITY").toString());
							temp.put(IsinParamMappingUtil.FIELD_COMMISSION_STATE, inBag.get("TABLE", i, "KomisyondaDolasım").toString());
							temp.put(IsinParamMappingUtil.FIELD_INVALIDITY, inBag.get("TABLE", i, "INVALIDITY").toString());
							temp.put(IsinParamMappingUtil.FIELD_SEC_CLASS, inBag.get("TABLE", i, "SEC_CLASS").toString());
							temp.put(IsinParamMappingUtil.FIELD_MARKET_TYPE, inBag.get("TABLE", i, "MARKET_TYPE").toString());
							temp.put(IsinParamMappingUtil.FIELD_VADE_BASLANGIC_TARIHI, inBag.get("TABLE", i, "VADE_BASLANGIC_TARIHI").toString());
							temp.put(IsinParamMappingUtil.FIELD_IHR_DOVIZ_KURU, inBag.get("TABLE", i, "IHR_DOVIZ_KURU").toString());
							temp.put(IsinParamMappingUtil.FIELD_SALE_PLACE, inBag.get("TABLE", i, "SALE_PLACE").toString());
							temp.put(IsinParamMappingUtil.FIELD_KAYDI_IHRAC, inBag.get("TABLE", i, "KAYDI_IHRAC").toString());
							temp.put(IsinParamMappingUtil.FIELD_YYF_CODE, inBag.get("TABLE", i, "YYF_CODE").toString());
							temp.put(IsinParamMappingUtil.FIELD_KURUL_KAYIT_UCRETI, inBag.get("TABLE", i, "KURUL_KAYIT_UCRETI").toString());
							temp.put(IsinParamMappingUtil.FIELD_ISIN_NEDEN, inBag.get("TABLE", i, "ISIN_NEDEN").toString());
							temp.put(IsinParamMappingUtil.FIELD_PROJECT_START_DATE, inBag.get("TABLE", i, "PROJECT_START_DATE").toString());
							temp.put(IsinParamMappingUtil.FIELD_PROJECT_ID, inBag.get("TABLE", i, "PROJECT_ID").toString());

							if (StringUtils.isEmpty(inBag.get("TABLE", i, "VADE_BASLANGIC_TARIHI").toString()) && (StringUtils
									.equals(KSPConstants.SECURITY_CLASS_CODE_VDK, inBag.get("TABLE", i, "SEC_CLASS").toString())
									|| StringUtils.equals(KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL, inBag.get("TABLE", i, "SEC_CLASS").toString())))
								ExceptionHandler.throwCSException("Kıymet sınıfı OST veya VDK ise Vade Başlangıç Tarihi zorunludur");

							temp.setServiceName(MksServiceEnum.SERVICE_SECURITIES_ISIN_MIC_APPROVE);
						}
						else if (inBag.get("PURPOSE").toString().equals("CANCEL")) {
							temp.setServiceName(MksServiceEnum.SERVICE_SECURITIES_ISIN_MIC_CANCEL);
						}
						ServiceExecuter.executeInNewTx(temp);
						messageText += ".kayıt başarılı olarak sisteme kaydedilmiştir.\n";
					}
					catch (KSPException e) {
						messageText += ".kayıt " + e.getCode() + ": " + e.getMessage() + "hatasını almıştır.\n";
					}

				}
			}

			createScreenMessage(outBag, "Mesajınız " + messageText + message.getAsString("MESSAGE_ID") + " Referans Numarası ile Kaydedilmiştir.");
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

}
