/*
 * Created on 25.Sub.2004
 *
 */
package tr.com.mkk.ksp.securities.presentation.aurora;

import java.math.BigDecimal;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.orm.Currency;
import tr.com.mkk.ksp.common.paging.HibernatePage;
import tr.com.mkk.ksp.common.paging.Page;
import tr.com.mkk.ksp.common.paging.PageFactory;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.securities.internal.SecuritiesConstants;
import tr.com.mkk.ksp.securities.internal.SecuritiesUtil;
import tr.com.mkk.ksp.securities.orm.DenominationEntries;

/**
 * Kupur işlemleri kapsamında yer alan "Kupur Onay/Iptal" ekranı ısın ekran fonksiyonlarının karşılandığı class.
 * 
 * @author ergul
 */
public class TM22AU extends AuroraScreenUI {

	private static final String TM22_PURPOSE = "MENKUL_KIYMET_KUPUR_ONAY_IPTAL";

	/**
	 * MKK_TM22_SORGULA Girilen parametrelere gore Kupur bilgisi sorgulanır
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TM22_SORGULA, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_TM22_SORGULA)
 public static CSBag sorgula(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Session session = null;
		BigDecimal NominalToplam = new BigDecimal(0);
		String opType = inBag.get("OP_TYPE").toString();
		int pageNumber = inBag.get("PAGE_NUMBER").toInteger();
		int pageCount = inBag.get("PAGE_COUNT").toInteger();
		try {
			session = HibernateUtil.getSession();
			String sorgu = "select distinct deno from DenominationEntries as deno, Isin as isin, SecAdditionalDef as sad " +
					"where deno.addDefCodeOid = sad.objid and deno.isinOid = isin.objid and deno.statusCode = 'GR' and ";
			sorgu = createSorguString(inBag, sorgu);
			Query<?> query = session.createQuery(sorgu);
			if (inBag.get("ISIN").toString().trim().length() > 0) {
				query.setParameter("isin", inBag.get("ISIN").toString());
			}
			if (inBag.get("TERTIBI").toString().trim().length() > 0) {
				query.setParameter("series", inBag.get("TERTIBI").toString());
			}
			if (inBag.get("TERTIPGRUBU").toString().trim().length() > 0) {
				query.setParameter("seriesGroup", inBag.get("TERTIPGRUBU").toString());
			}
			if (inBag.get("EKTANIMKODU").toString().trim().length() > 0) {
				query.setParameter("addDefCode", inBag.get("EKTANIMKODU").toString());
			}
			if (inBag.get("REF_NO").toString().trim().length() > 0) {
				query.setParameter("refNo", inBag.get("REF_NO").toString());
			}
			if (SecuritiesConstants.firstPage.equals(opType))
				pageNumber = 1;
			else if (SecuritiesConstants.nextPage.equals(opType) && pageNumber < pageCount)
				pageNumber = pageNumber + 1;
			else if (SecuritiesConstants.prevPage.equals(opType) && 1 != pageNumber)
				pageNumber = pageNumber - 1;
			else if (SecuritiesConstants.lastPage.equals(opType))
				pageNumber = pageCount;
			outBag.put("PAGE_NUMBER", pageNumber);
			Page page = PageFactory.getFactory(PageFactory.FACTORY_TYPE_HIBERNATE).createPage(query, pageNumber, KSPConstants.pageSize);
			if (SecuritiesConstants.firstPage.equals(opType)) {
				int totalPages = ((HibernatePage) page).getPageCount();
				if (totalPages == 0)
					pageCount = 1;
				if (totalPages > 0)
					pageCount = totalPages;
			}

			outBag.put("PAGE_COUNT", pageCount);
			List list = page.getContent();

			for (int i = 0; i < list.size(); i++) {
				DenominationEntries denEntries = (DenominationEntries) list.get(i);
				Currency curr = null;
				if (denEntries.getCurrCodeOid() != null) {
					curr = CacheHelper.getCacheByOid(denEntries.getCurrCodeOid(), Currency.class);
					if (curr == null)
						throw (new KSPException(ErrorConstants.TM223_errorCode, "Currency tanımlı değil"));
				}

				if (denEntries.getNominal() != null)
					NominalToplam = NominalToplam.add(denEntries.getNominal().setScale(3, BigDecimal.ROUND_DOWN));
				NominalToplam = NominalToplam.setScale(3, BigDecimal.ROUND_DOWN);
				outBag.put("TBLSONUC", (pageNumber - 1) * KSPConstants.pageSize + i, "ISIN",
						SecuritiesUtil._getIsin("", denEntries.getIsinOid()).getIsin());
				outBag.put("TBLSONUC", (pageNumber - 1) * KSPConstants.pageSize + i, "EKTANIM", (denEntries.getAddDefCodeOid() != null
						? "" + SecuritiesUtil.getDefinedAddDef(denEntries.getAddDefCodeOid(), "").getAddDefCode() : null));
				outBag.put("TBLSONUC", (pageNumber - 1) * KSPConstants.pageSize + i, "TERTIBI",
						(denEntries.getSeries() != null ? "" + denEntries.getSeries() : null));
				outBag.put("TBLSONUC", (pageNumber - 1) * KSPConstants.pageSize + i, "TERTIPGRUBU",
						(denEntries.getSeriesGroup() != null ? "" + denEntries.getSeriesGroup() : null));
				outBag.put("TBLSONUC", (pageNumber - 1) * KSPConstants.pageSize + i, "REF_NO", denEntries.getRefNo());
				outBag.put("TBLSONUC", (pageNumber - 1) * KSPConstants.pageSize + i, "KUPUR", "" + denEntries.getKupur());
				outBag.put("TBLSONUC", (pageNumber - 1) * KSPConstants.pageSize + i, "NAMAHAMILINE", denEntries.getNomineeBearer());
				outBag.put("TBLSONUC", (pageNumber - 1) * KSPConstants.pageSize + i, "TEMETTUKUPONNO",
						null != denEntries.getDividentCouponno() ? denEntries.getDividentCouponno().toString() : "");
				outBag.put("TBLSONUC", (pageNumber - 1) * KSPConstants.pageSize + i, "RUCHANKUPONNO",
						null != denEntries.getPreemptiveCouponno() ? denEntries.getPreemptiveCouponno().toString() : "");
				outBag.put("TBLSONUC", (pageNumber - 1) * KSPConstants.pageSize + i, "IPTALDURUMU", denEntries.getCancelStat());
				outBag.put("TBLSONUC", (pageNumber - 1) * KSPConstants.pageSize + i, "IMHADURUMU", denEntries.getDestructionStat());
				outBag.put("TBLSONUC", (pageNumber - 1) * KSPConstants.pageSize + i, "SPKKAYITDURUMU", denEntries.getCmbRecStat());
				outBag.put("TBLSONUC", (pageNumber - 1) * KSPConstants.pageSize + i, "KAYDILESMEDURUMU", denEntries.getDematerializationStat());
				outBag.put("TBLSONUC", (pageNumber - 1) * KSPConstants.pageSize + i, "ILKSERINO", "" + denEntries.getStartSerialno());
				outBag.put("TBLSONUC", (pageNumber - 1) * KSPConstants.pageSize + i, "SONSERINO", "" + denEntries.getEndSerialno());
				outBag.put("TBLSONUC", (pageNumber - 1) * KSPConstants.pageSize + i, "ADET", "" + denEntries.getAmount());
				outBag.put("TBLSONUC", (pageNumber - 1) * KSPConstants.pageSize + i, "KIYMET_DURUMU", denEntries.getPaymentBanStat());
				outBag.put("TBLSONUC", (pageNumber - 1) * KSPConstants.pageSize + i, "NOMINAL",
						"" + denEntries.getNominal().setScale(3, BigDecimal.ROUND_DOWN));
				outBag.put("TBLSONUC", (pageNumber - 1) * KSPConstants.pageSize + i, "STATUS_CODE", denEntries.getStatusCode());
				if (denEntries.getCurrCodeOid() != null)
					outBag.put("TBLSONUC", (pageNumber - 1) * KSPConstants.pageSize + i, "CURR_CODE", curr.getCurrencyCode());
				else
					outBag.put("TBLSONUC", (pageNumber - 1) * KSPConstants.pageSize + i, "CURR_CODE", "");
			}
			NominalToplam = NominalToplam.setScale(3, BigDecimal.ROUND_DOWN);
			outBag.put("NOMINAL_TOPLAM", NominalToplam.toString());

		}
		catch (Exception e) {
			handleException(e);
		}
		finally {

		}

		return outBag;
	}

	/**
	 * Kupur bilgi sorgulama ısın ilgili sorgu stringi oluşturulur
	 * 
	 * @param inBag
	 * @param sorgu
	 * @return
	 * @throws CSException
	 */
	private static String createSorguString(CSBag inBag, String sorgu)
			throws CSException {
		if (inBag.get("ISIN").toString().trim().length() > 0) {
			sorgu = sorgu + "deno.isinOid=isin.objid  and isin.isin =:isin and  ";
		}
		if (inBag.get("TERTIBI").toString().trim().length() > 0) {
			sorgu = sorgu + "deno.series =:series  and  ";
		}
		if (inBag.get("TERTIPGRUBU").toString().trim().length() > 0) {
			sorgu = sorgu + "deno.seriesGroup =:seriesGroup  and ";
		}
		if (inBag.get("EKTANIMKODU").toString().trim().length() > 0) {
			sorgu = sorgu + "deno.addDefCodeOid = sad.objid and sad.addDefCode =:addDefCode  and ";
		}
		if (inBag.get("REF_NO").toString().trim().length() > 0) {
			sorgu = sorgu + "deno.refNo =:refNo  and ";
		}

		sorgu = sorgu.substring(0, sorgu.length() - 5);
		sorgu = sorgu + " order by deno.refNo ";

		return sorgu;
	}

	/**
	 * Kupur işlemleri kapsamında Onay veya Iptal Bekleyen statulerindeki kayıtları yapılan seçime gore ekrana getiren metot.
	 * 
	 * @param inBag Kullanıcı ve ekran fonksiyonu bilgilerini içeren {@link tr.com.mkk.aurora.auroracore.utility.CSBag CSBag} tipindeki paket.
	 * @return outBag Ekrandan gelen fonksiyona gore sistemde kayıtlı olan kupur onay/iptal bilgilerini içeren {@link tr.com.mkk.aurora.auroracore.utility.CSBag CSBag} tipindeki paket.
	 * @throws CSException Kupur Onay/Iptal yapılır, ilgili servis çağırılır Servis Adı: MKK_APPROVE_CANCEL_KUPUR
	 * @param inBag
	 * @return
	 * @throws CSException
	 */

	@AuroraService(serviceName = AuroraServiceEnum.MKK_APPROVE_CANCEL_KUPUR)
 public static CSBag approveCancelKupur(CSBag inBag) throws CSException {
		SP spOut = new SP();
		CSBag outBag = new CSBag();
		boolean sel = false;
		SP spMessageRegister = null;
		try {
			spMessageRegister = createMessage(inBag, KSPConstants.KIYMET_TANIMLAMA, TM22_PURPOSE);
		}
		catch (KSPException e1) {
			ExceptionHandler.throwCSException(e1);
		}
		spOut.putAll(spMessageRegister);
		try {

			for (int i = 0; i < inBag.getSize("TABLE"); i++) {
				if (inBag.get("TABLE", i, "CHECK").toString().equals("1")) {
					sel = true;
					spOut.put("REF_NO", inBag.get("TABLE", i, "REF_NO").toString());
					spOut.put("ISIN", inBag.get("TABLE", i, "ISIN").toString());
					if (inBag.get("TABLE", i, "EKTANIM") != null && StringUtils.isNotBlank(inBag.get("TABLE", i, "EKTANIM").toString()))
						spOut.put("EKTANIM", inBag.get("TABLE", i, "EKTANIM").toString());
					if (inBag.get("TABLE", i, "TERTIBI") != null && StringUtils.isNotBlank(inBag.get("TABLE", i, "TERTIBI").toString()))
						spOut.put("TERTIBI", inBag.get("TABLE", i, "TERTIBI").toString());
					if (inBag.get("TABLE", i, "TERTIPGRUBU") != null && StringUtils.isNotBlank(inBag.get("TABLE", i, "TERTIPGRUBU").toString()))
						spOut.put("TERTIPGRUBU", inBag.get("TABLE", i, "TERTIPGRUBU").toString());
					spOut.put("KUPUR", inBag.get("TABLE", i, "KUPUR").toString());
					if (inBag.get("TABLE", i, "ADET") != null && StringUtils.isNotBlank(inBag.get("TABLE", i, "ADET").toString()))
						spOut.put("ADET", inBag.get("TABLE", i, "ADET").toString());
					if (inBag.get("TABLE", i, "NAMAHAMILINE") != null && StringUtils.isNotBlank(inBag.get("TABLE", i, "NAMAHAMILINE").toString()))
						spOut.put("NAMAHAMILINE", inBag.get("TABLE", i, "NAMAHAMILINE").toString());
					if (inBag.get("TABLE", i, "TEMETTUKUPONNO") != null && StringUtils.isNotBlank(inBag.get("TABLE", i, "TEMETTUKUPONNO").toString()))
						spOut.put("TEMETTUKUPONNO", inBag.get("TABLE", i, "TEMETTUKUPONNO").toString());
					if (inBag.get("TABLE", i, "RUCHANKUPONNO") != null && StringUtils.isNotBlank(inBag.get("TABLE", i, "RUCHANKUPONNO").toString()))
						spOut.put("RUCHANKUPONNO", inBag.get("TABLE", i, "RUCHANKUPONNO").toString());
					if (inBag.get("TABLE", i, "IPTALDURUMU") != null && StringUtils.isNotBlank(inBag.get("TABLE", i, "IPTALDURUMU").toString()))
						spOut.put("IPTALDURUMU", inBag.get("TABLE", i, "IPTALDURUMU").toString());
					if (inBag.get("TABLE", i, "IMHADURUMU") != null && StringUtils.isNotBlank(inBag.get("TABLE", i, "IMHADURUMU").toString()))
						spOut.put("IMHADURUMU", inBag.get("TABLE", i, "IMHADURUMU").toString());
					if (inBag.get("TABLE", i, "SPKKAYITDURUMU") != null && StringUtils.isNotBlank(inBag.get("TABLE", i, "SPKKAYITDURUMU").toString()))
						spOut.put("SPKKAYITDURUMU", inBag.get("TABLE", i, "SPKKAYITDURUMU").toString());
					if (inBag.get("TABLE", i, "KAYDILESMEDURUMU") != null
							&& StringUtils.isNotBlank(inBag.get("TABLE", i, "KAYDILESMEDURUMU").toString()))
						spOut.put("KAYDILESMEDURUMU", inBag.get("TABLE", i, "KAYDILESMEDURUMU").toString());
					spOut.put("ILKSERINO", inBag.get("TABLE", i, "ILKSERINO").toString());
					spOut.put("SONSERINO", inBag.get("TABLE", i, "SONSERINO").toString());
					if (inBag.get("TABLE", i, "KIYMET_DURUMU") != null && StringUtils.isNotBlank(inBag.get("TABLE", i, "KIYMET_DURUMU").toString()))
						spOut.put("KIYMET_DURUMU", inBag.get("TABLE", i, "KIYMET_DURUMU").toString());
					if (inBag.get("TABLE", i, "CURR_CODE") != null && StringUtils.isNotBlank(inBag.get("TABLE", i, "CURR_CODE").toString()))
						spOut.put("CURR_CODE", inBag.get("TABLE", i, "CURR_CODE").toString());
					if (inBag.get("TABLE", i, "NOMINAL") != null && StringUtils.isNotBlank(inBag.get("TABLE", i, "NOMINAL").toString()))
						spOut.put("NOMINAL", inBag.get("TABLE", i, "NOMINAL").toString());
					spOut.put("STATUS_CODE", inBag.get("TABLE", i, "STATUS_CODE").toString());
					if (inBag.get("VAL_BUTTON").toString().equals("ONAY"))
						spOut.setServiceName(MksServiceEnum.SECURITIES_APPROVE_KUPUR);
					if (inBag.get("VAL_BUTTON").toString().equals("IPTAL"))
						spOut.setServiceName(MksServiceEnum.SECURITIES_CANCEL_KUPUR);
					ServiceExecuter.execute(spOut);
				}
			}
			if (!sel) {
				createScreenMessage(outBag, "Mesajınız " + spOut.getAsString("MESSAGE_ID") + "Onay/İptal işlevi için en az bir veri seçilmelidir.");
				

			}
			else {
				createScreenMessage(outBag, "Mesajınız " + spOut.getAsString("MESSAGE_ID") + " Referans Numarası ile Kaydedilmiştir.");
				
			}
		}
		catch (KSPException e) {
			handleException(e);
		}
		return outBag;
	}
}
