/*
 * Created on 25.Sub.2004
 *
 */
package tr.com.mkk.ksp.securities.presentation.aurora;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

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
import tr.com.mkk.ksp.core.model.CurrencyModel;
import tr.com.mkk.ksp.securities.internal.SecuritiesConstants;
import tr.com.mkk.ksp.securities.internal.SecuritiesUtil;
import tr.com.mkk.ksp.securities.orm.DenomUpdateEntry;
import tr.com.mkk.ksp.securities.orm.Denomination;
import tr.com.mkk.ksp.securities.orm.DenominationEntries;

/**
 * Kupur bilgilerinin guncellenmesi
 * 
 * @author dcopur
 * @author Ozlem Atas
 */
public class TM16AU extends AuroraScreenUI {

	/**
	 * Girilen parametrelere gore Kupur bilgisi sorgulanır
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TM16_SORGULA_000)
 public static CSBag sorgula(CSBag inBag) throws CSException {
		int pageCount = inBag.get("PAGE_COUNT").toInteger();
		int pageNumber = inBag.get("PAGE_NUMBER").toInteger();
		String pageType = inBag.get("OP_TYPE").toString();
		CSBag outBag = new CSBag();
		Session session = null;
		String processType = inBag.existsBagKey("PROCESS_TYPE") ? inBag.get("PROCESS_TYPE").toString() : "";
		String listType = inBag.existsBagKey("LIST_TYPE") ? inBag.get("LIST_TYPE").toString() : "";
		try {
			session = HibernateUtil.getSession();

			/**
			 * İlgili mesajı gönderenin göndermeye yetkisi var mı?
			 **/
			SP hasPrivilegeSP = askForPrivilage(inBag, KSPConstants.KIYMET_TANIMLAMA, SecuritiesConstants.PURPOSE_TM16_UPDATE, false);

			if (hasPrivilegeSP.existsKey("AUTH_ID_OID"))
				outBag.put("UPDATE_PRIVILEGE", "Y");
			else
				outBag.put("UPDATE_PRIVILEGE", "N");

			if (StringUtils.isEmpty(inBag.get("ISIN").toString())
					&& StringUtils.isEmpty(inBag.get("TERTIBI").toString())
					|| StringUtils.isEmpty(inBag.get("ISIN").toString())
							&& StringUtils.isEmpty(inBag.get("KUPUR").toString()))
				ExceptionHandler.throwCSException(
						new KSPException(ErrorConstants.TM060_errorCode
								+ ": ISIN&Tertib veya ISIN&Küpür bilgileri girilerek sorgulanmalıdır."));

			String sorgu = "";
			if (processType.equals("ENTRY")) {
				sorgu = "select distinct deno from Denomination as deno, Isin as isin, SecAdditionalDef as sad " +
						"where deno.secAdditionalDef = sad.objid " +
						"and deno.isin = isin.objid and  ";
			}
			else if (processType.equals("APP_CAN")) {
				sorgu = "select distinct deno from DenominationEntries as deno, Isin as isin, SecAdditionalDef as sad " +
						"where deno.addDefCodeOid = sad.objid " +
						"and deno.isinOid = isin.objid and  ";
			}
			if (processType.equals("APP_CAN")) {
				if (listType.equals("KB"))
					sorgu += "deno.statusCode = 'BG' and ";
				else if (listType.equals("TG"))
					sorgu += "deno.statusCode = 'GG' and ";
			}
			sorgu = createSorguString(inBag, sorgu, processType);

			Query<?> query = session.createQuery(sorgu);

			// Query parametreleri set ediliyor...

			if (inBag.get("ISIN").toString().trim().length() > 0) {
				query.setParameter("isin", inBag.get("ISIN").toString());
			}
			if (inBag.get("ILKSERINO").toString().trim().length() > 0) {
				query.setParameter("startSerialno", inBag.get("ILKSERINO").toBigDecimal());
			}
			if (inBag.get("SONSERINO").toString().trim().length() > 0) {
				query.setParameter("endSerialno", inBag.get("SONSERINO").toBigDecimal());
			}
			if (inBag.get("IMHADURUMU").toString().trim().length() > 0) {
				query.setParameter("destructionStat", inBag.get("IMHADURUMU").toString());
			}
			if (inBag.get("SPKKAYITDURUMU").toString().trim().length() > 0) {
				query.setParameter("cmbRecStat", inBag.get("SPKKAYITDURUMU").toString());
			}
			if (inBag.get("HAMILMINAMILMI").toString().trim().length() > 0) {
				query.setParameter("nomineeBearer", inBag.get("HAMILMINAMILMI").toString());
			}
			if (inBag.get("ADET").toString().trim().length() > 0) {
				query.setParameter("amount", inBag.get("ADET").toBigDecimal());
			}
			if (inBag.get("IPTALDURUMU").toString().trim().length() > 0) {
				query.setParameter("cancelStat", inBag.get("IPTALDURUMU").toString());
			}
			if (inBag.get("TEMETTUKUPONNO").toString().trim().length() > 0) {
				query.setParameter("dividentCouponno", inBag.get("TEMETTUKUPONNO").toBigDecimal());
			}
			if (inBag.get("TERTIBI").toString().trim().length() > 0) {
				query.setParameter("series", inBag.get("TERTIBI").toString());
			}
			if (inBag.get("TERTIPGRUBU").toString().trim().length() > 0) {
				query.setParameter("seriesGroup", inBag.get("TERTIPGRUBU").toString());
			}
			if (inBag.get("RUCHANKUPONNO").toString().trim().length() > 0) {
				query.setParameter("preemptiveCouponno", inBag.get("RUCHANKUPONNO").toBigDecimal());
			}
			if (inBag.get("KAYDILESMEDURUMU").toString().trim().length() > 0) {
				query.setParameter("dematerializationStat", inBag.get("KAYDILESMEDURUMU").toString());
			}
			if (inBag.get("EKTANIMKODU").toString().trim().length() > 0) {
				query.setParameter("addDefCode", inBag.get("EKTANIMKODU").toString());
			}
			if (inBag.get("OPPOSEDURUMU").toString().trim().length() > 0) {
				query.setParameter("paymentBanStat", inBag.get("OPPOSEDURUMU").toString());
			}
			if (inBag.get("KUPUR").toString().trim().length() > 0) {
				query.setParameter("kupur", inBag.get("KUPUR").toBigDecimal());
			}
			if (inBag.get("PARABIRIMI").toString().trim().length() > 0) {

				Currency curr = new CurrencyModel().findByCurrencyCode(inBag.get("PARABIRIMI").toString());

				if (curr == null)
					throw (new KSPException(ErrorConstants.TM223_errorCode, "Currency tanımlı değil"));

				query.setParameter("currCode", curr.getCurrencyCode());
			}

			if ("FIRST".equals(pageType) || "".equals(pageType))
				pageNumber = 1;
			else if ("NEXT".equals(pageType) && pageNumber < pageCount)
				pageNumber = pageNumber + 1;
			else if ("PREV".equals(pageType) && 1 != pageNumber)
				pageNumber = pageNumber - 1;
			else if ("LAST".equals(pageType))
				pageNumber = pageCount;

			Page pageListResult = PageFactory.getFactory(PageFactory.FACTORY_TYPE_HIBERNATE).createPage(query, pageNumber, KSPConstants.pageSize);

			if ("FIRST".equals(pageType) || "".equals(pageType)) {
				int totalPages = ((HibernatePage) pageListResult).getPageCount();
				if (totalPages == 0)
					pageCount = 1;
				if (totalPages > 0)
					pageCount = totalPages;
			}
			outBag.put("PAGE_COUNT", pageCount);
			outBag.put("PAGE_NUMBER", pageNumber);

			List list = pageListResult.getContent();

			for (int i = 0; i < list.size(); i++) {
				if (processType.equals("ENTRY")) {
					Denomination defs = (Denomination) list.get(i);

					Currency curr = null;
					if (defs.getCurrCode() != null) {
						curr = CacheHelper.getCacheByOid(defs.getCurrCode(), Currency.class);
					}

					outBag.put("TBLSONUC", i, "ISIN", SecuritiesUtil._getIsin("", defs.getIsin()).getIsin());
					outBag.put("TBLSONUC", i, "EKTANIM", (defs.getSecAdditionalDef() != null
							? "" + SecuritiesUtil.getDefinedAddDef(defs.getSecAdditionalDef(), "").getAddDefCode() : null));
					outBag.put("TBLSONUC", i, "TERTIP", (defs.getSeries() != null ? "" + defs.getSeries() : null));
					outBag.put("TBLSONUC", i, "KUPUR", "" + defs.getKupur());
					outBag.put("TBLSONUC", i, "TERTIPGRUBU", (defs.getSeriesGroup() != null ? "" + defs.getSeriesGroup() : null));
					outBag.put("TBLSONUC", i, "NAMAHAMILINE", defs.getNomineeBearer());
					outBag.put("TBLSONUC", i, "TEMETTUKUPONNO", defs.getDividentCouponno() != null ? defs.getDividentCouponno().toString() : null);
					outBag.put("TBLSONUC", i, "RUCHANKUPONNO", defs.getPreemptiveCouponno() != null ? defs.getPreemptiveCouponno().toString() : null);
					outBag.put("TBLSONUC", i, "IPTALDURUMU", defs.getCancelStat());
					outBag.put("TBLSONUC", i, "IMHADURUMU", defs.getDestructionStat());
					outBag.put("TBLSONUC", i, "SPKKAYITDURUMU", defs.getCmbRecStat());
					outBag.put("TBLSONUC", i, "KAYDILESMEDURUMU", defs.getDematerializationStat());
					outBag.put("TBLSONUC", i, "ILKSERINO", "" + (defs.getStartSerialno() != null ? defs.getStartSerialno().toString() : ""));
					outBag.put("TBLSONUC", i, "SONSERINO", "" + (defs.getEndSerialno() != null ? defs.getEndSerialno().toString() : ""));
					outBag.put("TBLSONUC", i, "ADET", "" + defs.getAmount());
					outBag.put("TBLSONUC", i, "OPPOSE", defs.getPaymentBanStat());
					outBag.put("TBLSONUC", i, "KIYMETDURUMUACIKLAMA", defs.getPaymentBanStatDesc());
					outBag.put("TBLSONUC", i, "DENOM_OID", defs.getObjid());
					if (defs.getCurrCode() != null && curr != null)
						outBag.put("TBLSONUC", i, "CURR_CODE", curr.getCurrencyCode());
					else
						outBag.put("TBLSONUC", i, "CURR_CODE", "");
				}
				else if (processType.equals("APP_CAN")) {
					DenominationEntries defs = (DenominationEntries) list.get(i);
					Currency curr = null;
					if (defs.getCurrCodeOid() != null) {
						curr = CacheHelper.getCacheByOid(defs.getCurrCodeOid(), Currency.class);
					}

					outBag.put("TBLSONUC", i, "ISIN", SecuritiesUtil._getIsin("", defs.getIsinOid()).getIsin());
					outBag.put("TBLSONUC", i, "EKTANIM", (defs.getAddDefCodeOid() != null
							? "" + SecuritiesUtil.getDefinedAddDef(defs.getAddDefCodeOid(), "").getAddDefCode() : null));
					outBag.put("TBLSONUC", i, "TERTIP", (defs.getSeries() != null ? "" + defs.getSeries() : null));
					outBag.put("TBLSONUC", i, "KUPUR", "" + defs.getKupur());
					outBag.put("TBLSONUC", i, "TERTIPGRUBU", (defs.getSeriesGroup() != null ? "" + defs.getSeriesGroup() : null));
					outBag.put("TBLSONUC", i, "NAMAHAMILINE", defs.getNomineeBearer());
					outBag.put("TBLSONUC", i, "TEMETTUKUPONNO", defs.getDividentCouponno() != null ? defs.getDividentCouponno().toString() : null);
					outBag.put("TBLSONUC", i, "RUCHANKUPONNO", defs.getPreemptiveCouponno() != null ? defs.getPreemptiveCouponno().toString() : null);
					outBag.put("TBLSONUC", i, "IPTALDURUMU", defs.getCancelStat());
					outBag.put("TBLSONUC", i, "IMHADURUMU", defs.getDestructionStat());
					outBag.put("TBLSONUC", i, "SPKKAYITDURUMU", defs.getCmbRecStat());
					outBag.put("TBLSONUC", i, "KAYDILESMEDURUMU", defs.getDematerializationStat());
					outBag.put("TBLSONUC", i, "ILKSERINO", "" + defs.getStartSerialno());
					outBag.put("TBLSONUC", i, "SONSERINO", "" + defs.getEndSerialno());
					outBag.put("TBLSONUC", i, "ADET", "" + defs.getAmount());
					outBag.put("TBLSONUC", i, "OPPOSE", defs.getPaymentBanStat());
					outBag.put("TBLSONUC", i, "KIYMETDURUMUACIKLAMA", defs.getPaymentBanStatDesc());
					if (defs.getCurrCodeOid() != null && curr != null)
						outBag.put("TBLSONUC", i, "CURR_CODE", curr.getCurrencyCode());
					else
						outBag.put("TBLSONUC", i, "CURR_CODE", "");
					outBag.put("TBLSONUC", i, "REFNO", "" + defs.getRefNo());
					outBag.put("TBLSONUC", i, "DENOM_OID", defs.getDenomOid());
				}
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
	 * Küpür bilgi sorgulama için ilgili sorgu stringi oluşturulur
	 * 
	 * @param inBag
	 * @param sorgu
	 * @return
	 * @throws CSException
	 */
	private static String createSorguString(CSBag inBag, String sorgu, String processType)
			throws CSException {
		if (inBag.get("ISIN").toString().trim().length() > 0) {
			if (processType.equals("ENTRY"))
				sorgu = sorgu + "deno.isin=isin.objid  and isin.isin =:isin and  ";
			else if (processType.equals("APP_CAN"))
				sorgu = sorgu + "deno.isinOid=isin.objid  and isin.isin =:isin and  ";
		}
		if (inBag.get("ILKSERINO").toString().trim().length() > 0) {
			sorgu = sorgu + "deno.startSerialno =:startSerialno  and  ";
		}
		if (inBag.get("SONSERINO").toString().trim().length() > 0) {
			sorgu = sorgu + "deno.endSerialno =:endSerialno  and  ";
		}
		if (inBag.get("IMHADURUMU").toString().trim().length() > 0) {
			sorgu = sorgu + "deno.destructionStat =:destructionStat  and  ";
		}
		if (inBag.get("SPKKAYITDURUMU").toString().trim().length() > 0) {
			sorgu = sorgu + "deno.cmbRecStat =:cmbRecStat  and  ";
		}
		if (inBag.get("HAMILMINAMILMI").toString().trim().length() > 0) {
			sorgu = sorgu + "deno.nomineeBearer =:nomineeBearer  and  ";
		}
		if (inBag.get("ADET").toString().trim().length() > 0) {
			sorgu = sorgu + "deno.amount =:amount  and ";
		}
		if (inBag.get("IPTALDURUMU").toString().trim().length() > 0) {
			sorgu = sorgu + "deno.cancelStat =:cancelStat  and  ";
		}
		if (inBag.get("TEMETTUKUPONNO").toString().trim().length() > 0) {
			sorgu = sorgu + "deno.dividentCouponno =:dividentCouponno  and ";
		}
		if (inBag.get("TERTIBI").toString().trim().length() > 0) {
			sorgu = sorgu + "deno.series =:series  and  ";
		}
		if (inBag.get("TERTIPGRUBU").toString().trim().length() > 0) {
			sorgu = sorgu + "deno.seriesGroup =:seriesGroup  and ";
		}
		if (inBag.get("RUCHANKUPONNO").toString().trim().length() > 0) {
			sorgu = sorgu + "deno.preemptiveCouponno =:preemptiveCouponno  and ";
		}
		if (inBag.get("KAYDILESMEDURUMU").toString().trim().length() > 0) {
			sorgu = sorgu + "deno.dematerializationStat =:dematerializationStat  and ";
		}
		if (inBag.get("EKTANIMKODU").toString().trim().length() > 0) {
			if (processType.equals("ENTRY"))
				sorgu = sorgu + "deno.secAdditionalDef=sad.objid and sad.addDefCode =:addDefCode  and ";
			else if (processType.equals("APP_CAN"))
				sorgu = sorgu + "deno.addDefCodeOid=sad.objid and sad.addDefCode =:addDefCode  and ";
		}
		if (inBag.get("OPPOSEDURUMU").toString().trim().length() > 0) {
			sorgu = sorgu + "deno.paymentBanStat =:paymentBanStat  and ";
		}
		if (inBag.get("KUPUR").toString().trim().length() > 0) {
			sorgu = sorgu + "deno.kupur =:kupur  and ";
		}
		if (inBag.get("PARABIRIMI").toString().trim().length() > 0) {
			if (processType.equals("ENTRY"))
				sorgu = sorgu + "deno.currCode =:currCode  and ";
			else if (processType.equals("APP_CAN"))
				sorgu = sorgu + "deno.currCodeOid =:currCode  and ";
		}
		if (sorgu.length() >= 6)
			sorgu = sorgu.substring(0, sorgu.length() - 6);
		sorgu = sorgu + " order by deno.startSerialno ";

		return sorgu;
	}

	/**
	 * MKK_TM16_CREATE_000 Küpür güncelleme işlemi için ilgili servis çağırılır Küpür bölme onay
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TM16_CREATE_000)
 public static CSBag create(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP spMessageRegister = null;
		String messageID = "";
		String processType = inBag.existsBagKey("PROCESS_TYPE") ? inBag.get("PROCESS_TYPE").toString() : "";
		String purpose = "";
		if (processType.equals("ENTRY"))
			purpose = SecuritiesConstants.PURPOSE_TM16_ENTRY;
		else if (processType.equals("APP_CAN"))
			purpose = SecuritiesConstants.PURPOSE_TM16_APP_CAN;
		try {
			// Mesaj kayıt işlemi..
			spMessageRegister = createMessage(inBag, KSPConstants.KIYMET_TANIMLAMA, purpose);
			messageID = spMessageRegister.getAsString("MESSAGE_ID");
		}
		catch (KSPException e1) {
			ExceptionHandler.throwCSException(e1);
		}

		// mesajın ms10 a gönderilmesi
		SP spin = new SP();

		// mesajın kaydından dönen bilgilerin kaydedilmesi
		spin.putAll(spMessageRegister);
		try {
			boolean checked = false;
			// mesajın işlenmesi
			for (int i = 0; i < inBag.getSize("KUPURLER"); ++i) {
				if (inBag.get("KUPURLER", i, "CHECK").toString().equals("1")) {
					checked = true;
					// mesajın işlenmesi
					spin.setServiceName(MksServiceEnum.SECURITIES_UPDATE_DENOMINATION);
					spin.put("ISIN", inBag.get("ISIN").toString());
					spin.put("EKTANIMKODU", inBag.get("EKTANIMKODU").toString());
					spin.put("ILKSERINO", inBag.get("ILKSERINO").toString());
					spin.put("SONSERINO", inBag.get("SONSERINO").toString());
					spin.put("TERTIBI", inBag.get("TERTIBI").toString());
					if (inBag.existsBagKey("TERTIPGRUBU") && inBag.get("TERTIPGRUBU") != null) {
						spin.put("TERTIPGRUBU", inBag.get("TERTIPGRUBU").toString());
					}
					spin.put("KUPUR", inBag.get("KUPUR").toString());
					spin.put("ADET", inBag.get("ADET").toString());
					spin.put("HAMILMINAMILMI", inBag.get("HAMILMINAMILMI").toString());
					spin.put("TEMETTUKUPONNO", inBag.get("TEMETTUKUPONNO").toString());
					spin.put("RUCHANKUPONNO", inBag.get("RUCHANKUPONNO").toString());
					spin.put("IPTALDURUMU", inBag.get("IPTALDURUMU").toString());
					spin.put("IMHADURUMU", inBag.get("IMHADURUMU").toString());
					spin.put("KAYDILESMEDURUMU", inBag.get("KAYDILESMEDURUMU").toString());
					spin.put("SPKKAYITDURUMU", inBag.get("SPKKAYITDURUMU").toString());
					spin.put("OPPOSEDURUMU", inBag.get("OPPOSEDURUMU").toString());
					spin.put("PARABIRIMI", inBag.get("PARABIRIMI").toString());
					spin.put("KIYMETDURUMUACIKLAMA", inBag.get("KIYMETDURUMUACIKLAMA").toString());
					spin.put("DENOM_OID", inBag.get("KUPURLER", i, "DENOM_OID").toString());
					spin.put("ORDER_INDEX", 0);
					spin.put("PROCESS_TYPE", processType);

					/**
					 * Sistemde ilgili kriterlere göre bölünecek küpür var mı kontrolu yapılıyor.
					 */
					Denomination old = SecuritiesUtil._getDenominationInfo(spin);
					if (old == null) {
						throw new KSPException(ErrorConstants.H008_errorCode,
								"ISIN kodu,tertibi,tertib grubu ,küpür ,baş seri no ve bitiş seri no arasında sistemde kayıt olmalıdır.");
					}

					/**
					 * TM16 daki servisde giriş durumunda kayıt varmı kontrolunde gerekli olacak.
					 */
					spin.put("OLD_ILKSERINO", old.getStartSerialno());
					spin.put("OLD_SONSERINO", old.getEndSerialno());
					spin.put("DENOM_OID", old.getObjid());
					Currency curr = null;
					if (inBag.get("PARABIRIMI").toString().trim().length() > 0) {

						curr = new CurrencyModel().findByCurrencyCode(inBag.get("PARABIRIMI").toString());
						if (curr == null) {
							throw new KSPException(ErrorConstants.TM352_errorCode, "Doviz kodu tanımlı değil", new String[] { spin.getAsString("PARABIRIMI") });
						}
					}

					if (processType.equals("APP_CAN")) {
						spin.put("REFNO", inBag.get("KUPURLER", i, "REFNO").toString());
						spin.put("WORK_TYPE", inBag.get("WORK_TYPE").toString());
					}

					ServiceExecuter.execute(spin);

					makeNotification(spin, ErrorConstants._0000_errorCode, KSPConstants.NOTIFY_SUCCESS_MESSAGE, spin.getAsString("ORDER_INDEX"), false);
				}
			}
			if (checked) {
				outBag.put("SUCCESS", "T");
				createSuccessScreenMessage(outBag, messageID);
			}
			else {
				outBag.put("SUCCESS", "F");
				createScreenMessage(outBag, "Küpür bölme için tablodan satır seçilmelidir!!!");
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * MKK_TM16_UPDATE_ALL_000 : ekrandan update onay-giriş butonuna basılınca çalışır
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TM16_UPDATE_ALL_000)
 public static CSBag updateMultiDeno(CSBag inBag) throws CSException {

		CSBag outBag = new CSBag();
		SP spMessageRegister = null;
		String messageID = "";
		String processType = inBag.existsBagKey("PROCESS_TYPE") ? inBag.get("PROCESS_TYPE").toString() : "";
		String purpose = "";
		if (processType.equals("ENTRY"))
			purpose = SecuritiesConstants.PURPOSE_TM16_ENTRY;
		else if (processType.equals("APP_CAN"))
			purpose = SecuritiesConstants.PURPOSE_TM16_APP_CAN;
		try {
			// Mesaj kayıt işlemi..
			spMessageRegister = createMessage(inBag, KSPConstants.KIYMET_TANIMLAMA, purpose);
			messageID = spMessageRegister.getAsString("MESSAGE_ID");
		}
		catch (KSPException e1) {
			ExceptionHandler.throwCSException(e1);
		}

		// mesajın ms10 a gönderilmesi
		SP spin = new SP();

		// mesajın kaydından dönen bilgilerin kaydedilmesi
		spin.putAll(spMessageRegister);
		boolean checked = false;
		// mesajın işlenmesi
		try {
			for (int i = 0; i < inBag.getSize("KUPURLER"); ++i) {
				if (inBag.get("KUPURLER", i, "CHECK").toString().equals("1")) {
					if ((!inBag.get("ILKSERINO").toString().equals("") || !inBag.get("SONSERINO").toString().equals(""))
							&& (!inBag.get("KUPURLER", i, "ILKSERINO").toString().equals(inBag.get("ILKSERINO").toString()) ||
									!inBag.get("KUPURLER", i, "SONSERINO").toString().equals(inBag.get("SONSERINO").toString())))
						ExceptionHandler.throwCSException("Tablo Güncellemede Baslangıç ve Bitiş Seri Numarası Alanları Değiştirilemez");

					if ((inBag.get("KUPURLER", i, "OPPOSE").toString().equals(KSPConstants.IPTAL_DURUM)
							&& inBag.get("OPPOSEDURUMU").toString().equals(KSPConstants.UYARI_DURUM)) ||
							(inBag.get("KUPURLER", i, "OPPOSE").toString().equals(KSPConstants.UYARI_DURUM)
									&& inBag.get("OPPOSEDURUMU").toString().equals(KSPConstants.IPTAL_DURUM)))
						ExceptionHandler.throwCSException("Kıymet Durumunda İptal-Uyarı veya Uyarı-İptal dönüşümü yapılamaz.");

					if (!(inBag.get("KUPURLER", i, "OPPOSE").toString().equals(KSPConstants.NORMAL_DURUM)) &&
							!(inBag.get("KUPURLER", i, "OPPOSE").toString().equals(KSPConstants.OPPOSE_DURUM)) &&
							(inBag.get("OPPOSEDURUMU").toString().equals(KSPConstants.OPPOSE_DURUM)))
						ExceptionHandler.throwCSException("Kıymet Durumu Oppose durumuna güncellenemez.");

					if ((inBag.get("KUPURLER", i, "OPPOSE").toString().equals(KSPConstants.OPPOSE_DURUM)))
						if (inBag.get("OPPOSEDURUMU").toString().equals(KSPConstants.UYARI_DURUM))
							ExceptionHandler.throwCSException("Kıymet Durumu Uyarı durumuna güncellenemez.");

					checked = true;
					spin.put("PROCESS_TYPE", processType);
					spin.put("ISIN", inBag.get("KUPURLER", i, "ISIN").toString());
					spin.put("ILKSERINO", inBag.get("KUPURLER", i, "ILKSERINO").toString());
					spin.put("SONSERINO", inBag.get("KUPURLER", i, "SONSERINO").toString());
					spin.put("TERTIBI", inBag.get("KUPURLER", i, "TERTIP").toString());
					spin.put("TERTIPGRUBU", inBag.get("KUPURLER", i, "TERTIPGRUBU").toString());
					spin.put("KUPUR", inBag.get("KUPURLER", i, "KUPUR").toString());
					spin.put("PARABIRIMI", inBag.get("KUPURLER", i, "CURR_CODE").toString());
					spin.put("KIYMETDURUMUACIKLAMA", inBag.get("KUPURLER", i, "KIYMETDURUMUACIKLAMA").toString());
					spin.put("DENOM_OID", inBag.get("KUPURLER", i, "DENOM_OID").toString());
					spin.put("NAMAHAMILINE", inBag.get("KUPURLER", i, "NAMAHAMILINE").toString());

					/**
					 * İlgili kayıt denominations tablosunda var mı kontrolu.
					 */
					/**
					 * Sistemde ilgili kriterlere göre bölünecek küpür var mı kontrolu yapılıyor.
					 */
					SP temp = new SP();
					temp.put("DENOM_OID", inBag.get("KUPURLER", i, "DENOM_OID").toString());
					Denomination old = SecuritiesUtil._getDenominationInfo(temp);

					if (null == old) {
						throw new KSPException(ErrorConstants.H008_errorCode,
								"ISIN kodu,tertibi,tertib grubu ,kupur ,bas seri no ve bitis seri no arasında sistemde kayıt olmalıdır.");
					}

					spin.put("OLD_ILKSERINO", old.getStartSerialno());
					spin.put("OLD_SONSERINO", old.getEndSerialno());
					if (processType.equals("ENTRY")) {
						spin.put("NEW_ISIN", inBag.get("ISIN").toString());
						spin.put("NEW_ILKSERINO", inBag.get("ILKSERINO").toString());
						spin.put("NEW_SONSERINO", inBag.get("SONSERINO").toString());
						spin.put("NEW_TERTIBI", inBag.get("TERTIP").toString());
						spin.put("NEW_TERTIPGRUBU", inBag.get("TERTIPGRUBU").toString());
						spin.put("NEW_KUPUR", inBag.get("KUPUR").toString());
						spin.put("NEW_PARABIRIMI", inBag.get("PARABIRIMI").toString());
						spin.put("NEW_TEMETTUKUPONNO", inBag.get("TEMETTUKUPONNO").toString());
						spin.put("NEW_RUCHANKUPONNO", inBag.get("RUCHANKUPONNO").toString());
						spin.put("NEW_KIYMETDURUMUACIKLAMA", inBag.get("KIYMETDURUMUACIKLAMA").toString());

						if (inBag.get("IPTALDURUMU").toString().length() > 0)
							spin.put("IPTALDURUMU", inBag.get("IPTALDURUMU").toString());
						else
							spin.put("IPTALDURUMU", inBag.get("KUPURLER", i, "IPTALDURUMU").toString());

						if (inBag.get("IMHADURUMU").toString().length() > 0)
							spin.put("IMHADURUMU", inBag.get("IMHADURUMU").toString());
						else
							spin.put("IMHADURUMU", inBag.get("KUPURLER", i, "IMHADURUMU").toString());

						if (inBag.get("HAMILMINAMILMI").toString().length() > 0)
							spin.put("HAMILMINAMILMI", inBag.get("HAMILMINAMILMI").toString());
						else
							spin.put("HAMILMINAMILMI", inBag.get("KUPURLER", i, "NAMAHAMILINE").toString());

						if (inBag.get("KAYDILESMEDURUMU").toString().length() > 0)
							spin.put("KAYDILESMEDURUMU", inBag.get("KAYDILESMEDURUMU").toString());
						else
							spin.put("KAYDILESMEDURUMU", inBag.get("KUPURLER", i, "KAYDILESMEDURUMU").toString());

						if (inBag.get("SPKKAYITDURUMU").toString().length() > 0)
							spin.put("SPKKAYITDURUMU", inBag.get("SPKKAYITDURUMU").toString());
						else
							spin.put("SPKKAYITDURUMU", inBag.get("KUPURLER", i, "SPKKAYITDURUMU").toString());

						if (inBag.get("OPPOSEDURUMU").toString().length() > 0)
							spin.put("OPPOSEDURUMU", inBag.get("OPPOSEDURUMU").toString());
						else
							spin.put("OPPOSEDURUMU", inBag.get("KUPURLER", i, "OPPOSE").toString());

						if (inBag.get("EKTANIMKODU").toString().length() > 0)
							spin.put("EKTANIMKODU", inBag.get("EKTANIMKODU").toString());
						else
							spin.put("EKTANIMKODU", inBag.get("KUPURLER", i, "EKTANIM").toString());
					}
					else if (processType.equals("APP_CAN")) {
						if (inBag.get("IS_GUNCEL").toString().equals("1")) {
							spin.put("NEW_ISIN", inBag.get("ISIN").toString());
							spin.put("NEW_ILKSERINO", inBag.get("ILKSERINO").toString());
							spin.put("NEW_SONSERINO", inBag.get("SONSERINO").toString());
							spin.put("NEW_TERTIBI", inBag.get("TERTIP").toString());
							spin.put("NEW_TERTIPGRUBU", inBag.get("TERTIPGRUBU").toString());
							spin.put("NEW_KUPUR", inBag.get("KUPUR").toString());
							spin.put("NEW_PARABIRIMI", inBag.get("PARABIRIMI").toString());
							spin.put("NEW_TEMETTUKUPONNO", inBag.get("TEMETTUKUPONNO").toString());
							spin.put("NEW_RUCHANKUPONNO", inBag.get("RUCHANKUPONNO").toString());
							spin.put("NEW_KIYMETDURUMUACIKLAMA", inBag.get("KIYMETDURUMUACIKLAMA").toString());
						}
						else {
							spin.put("NEW_ISIN", inBag.get("KUPURLER", i, "ISIN").toString());
							spin.put("NEW_ILKSERINO", inBag.get("KUPURLER", i, "ILKSERINO").toString());
							spin.put("NEW_SONSERINO", inBag.get("KUPURLER", i, "SONSERINO").toString());
							spin.put("NEW_TERTIBI", inBag.get("KUPURLER", i, "TERTIP").toString());
							spin.put("NEW_TERTIPGRUBU", inBag.get("KUPURLER", i, "TERTIPGRUBU").toString());
							spin.put("NEW_KUPUR", inBag.get("KUPURLER", i, "KUPUR").toString());
							spin.put("NEW_PARABIRIMI", inBag.get("KUPURLER", i, "CURR_CODE").toString());
							spin.put("NEW_TEMETTUKUPONNO", inBag.get("KUPURLER", i, "TEMETTUKUPONNO").toString());
							spin.put("NEW_RUCHANKUPONNO", inBag.get("KUPURLER", i, "RUCHANKUPONNO").toString());
							spin.put("NEW_KIYMETDURUMUACIKLAMA", inBag.get("KUPURLER", i, "KIYMETDURUMUACIKLAMA").toString());
						}
						if (inBag.get("IS_GUNCEL").toString().equals("1") && inBag.get("IPTALDURUMU").toString().length() > 0)
							spin.put("IPTALDURUMU", inBag.get("IPTALDURUMU").toString());
						else
							spin.put("IPTALDURUMU", inBag.get("KUPURLER", i, "IPTALDURUMU").toString());

						if (inBag.get("IS_GUNCEL").toString().equals("1") && inBag.get("IMHADURUMU").toString().length() > 0)
							spin.put("IMHADURUMU", inBag.get("IMHADURUMU").toString());
						else
							spin.put("IMHADURUMU", inBag.get("KUPURLER", i, "IMHADURUMU").toString());

						if (inBag.get("IS_GUNCEL").toString().equals("1") && inBag.get("HAMILMINAMILMI").toString().length() > 0)
							spin.put("HAMILMINAMILMI", inBag.get("HAMILMINAMILMI").toString());
						else
							spin.put("HAMILMINAMILMI", inBag.get("KUPURLER", i, "NAMAHAMILINE").toString());

						if (inBag.get("IS_GUNCEL").toString().equals("1") && inBag.get("KAYDILESMEDURUMU").toString().length() > 0)
							spin.put("KAYDILESMEDURUMU", inBag.get("KAYDILESMEDURUMU").toString());
						else
							spin.put("KAYDILESMEDURUMU", inBag.get("KUPURLER", i, "KAYDILESMEDURUMU").toString());

						if (inBag.get("IS_GUNCEL").toString().equals("1") && inBag.get("SPKKAYITDURUMU").toString().length() > 0)
							spin.put("SPKKAYITDURUMU", inBag.get("SPKKAYITDURUMU").toString());
						else
							spin.put("SPKKAYITDURUMU", inBag.get("KUPURLER", i, "SPKKAYITDURUMU").toString());

						if (inBag.get("IS_GUNCEL").toString().equals("1") && inBag.get("OPPOSEDURUMU").toString().length() > 0)
							spin.put("OPPOSEDURUMU", inBag.get("OPPOSEDURUMU").toString());
						else
							spin.put("OPPOSEDURUMU", inBag.get("KUPURLER", i, "OPPOSE").toString());

						if (inBag.get("IS_GUNCEL").toString().equals("1") && inBag.get("EKTANIMKODU").toString().length() > 0)
							spin.put("EKTANIMKODU", inBag.get("EKTANIMKODU").toString());
						else
							spin.put("EKTANIMKODU", inBag.get("KUPURLER", i, "EKTANIM").toString());
					}

					spin.put("ADET", inBag.get("KUPURLER", i, "ADET").toString());
					spin.put("TEMETTUKUPONNO", inBag.get("KUPURLER", i, "TEMETTUKUPONNO").toString());
					spin.put("RUCHANKUPONNO", inBag.get("KUPURLER", i, "RUCHANKUPONNO").toString());
					spin.put("ORDER_INDEX", i);

					if (processType.equals("APP_CAN")) {
						spin.put("REFNO", inBag.get("KUPURLER", i, "REFNO").toString());
						spin.put("WORK_TYPE", inBag.get("WORK_TYPE").toString());
						spin.put("DENOM_OID", inBag.get("KUPURLER", i, "DENOM_OID").toString());
						spin.put("IS_CHANGE", inBag.get("IS_GUNCEL").toString());
					}

					try {
						spin.setServiceName(MksServiceEnum.SECURITIES_UPDATE_MULTI_DENOMINATION);
						ServiceExecuter.execute(spin);
						makeNotification(spin, ErrorConstants._0000_errorCode, KSPConstants.NOTIFY_SUCCESS_MESSAGE, spin.getAsString("ORDER_INDEX"), false);
					}
					catch (KSPException e) {
						ExceptionHandler.throwCSException(e);
					}
				}
				if (checked) {
					outBag.put("SUCCESS", "T");
					createSuccessScreenMessage(outBag, messageID);
				}
				else {
					outBag.put("SUCCESS", "F");
					createScreenMessage(outBag, "Tablo Güncelleme için tablodan satır seçilmelidir!!!");
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwCSException(e);
		}
		return outBag;
	}

	/**
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TM16_UPDATE_ALL)
 public static CSBag updateAll(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP spMessageRegister = null;

		try {
			// Mesaj kayıt işlemi..
			spMessageRegister = createMessage(inBag, KSPConstants.KIYMET_TANIMLAMA, SecuritiesConstants.PURPOSE_UPDATE_DENOMINATION);
		}
		catch (KSPException e1) {
			ExceptionHandler.throwCSException(e1);
		}

		// mesajın ms10 a gönderilmesi
		SP spin = new SP();

		// mesajın kaydından dönen bilgilerin kaydedilmesi
		spin.putAll(spMessageRegister);

		// mesajın işlenmesi
		for (int i = 0; i < inBag.getSize("KUPURLER"); ++i) {

			if ((!inBag.get("ILKSERINO").toString().equals("") || !inBag.get("SONSERINO").toString().equals(""))
					&& (!inBag.get("KUPURLER", i, "ILKSERINO").toString().equals(inBag.get("ILKSERINO").toString()) ||
							!inBag.get("KUPURLER", i, "SONSERINO").toString().equals(inBag.get("SONSERINO").toString())))
				ExceptionHandler.throwCSException("Tablo Güncellemede Baslangıç ve Bitiş Seri Numarası Alanları Değiştirilemez");

			spin.setServiceName(MksServiceEnum.SECURITIES_UPDATE_MULTI_DENOMINATION);
			spin.put("ISIN", inBag.get("KUPURLER", i, "ISIN").toString());
			spin.put("ILKSERINO", inBag.get("KUPURLER", i, "ILKSERINO").toString());
			spin.put("SONSERINO", inBag.get("KUPURLER", i, "SONSERINO").toString());
			spin.put("TERTIBI", inBag.get("KUPURLER", i, "TERTIP").toString());
			spin.put("TERTIPGRUBU", inBag.get("KUPURLER", i, "TERTIPGRUBU").toString());
			spin.put("KUPUR", inBag.get("KUPURLER", i, "KUPUR").toString());
			spin.put("PARABIRIMI", inBag.get("KUPURLER", i, "CURR_CODE").toString());
			spin.put("KIYMETDURUMUACIKLAMA", inBag.get("KUPURLER", i, "KIYMETDURUMUACIKLAMA").toString());

			spin.put("NEW_ISIN", inBag.get("ISIN").toString());
			spin.put("NEW_ILKSERINO", inBag.get("ILKSERINO").toString());
			spin.put("NEW_SONSERINO", inBag.get("SONSERINO").toString());
			spin.put("NEW_TERTIBI", inBag.get("TERTIP").toString());
			spin.put("NEW_TERTIPGRUBU", inBag.get("TERTIPGRUBU").toString());
			spin.put("NEW_KUPUR", inBag.get("KUPUR").toString());
			spin.put("NEW_PARABIRIMI", inBag.get("PARABIRIMI").toString());
			spin.put("NEW_TEMETTUKUPONNO", inBag.get("TEMETTUKUPONNO").toString());
			spin.put("NEW_RUCHANKUPONNO", inBag.get("RUCHANKUPONNO").toString());
			spin.put("NEW_KIYMETDURUMUACIKLAMA", inBag.get("KIYMETDURUMUACIKLAMA").toString());
			spin.put("DENOM_OID", inBag.get("KUPURLER", i, "DENOM_OID").toString());
			spin.put("ADET", inBag.get("KUPURLER", i, "ADET").toString());
			spin.put("TEMETTUKUPONNO", inBag.get("KUPURLER", i, "TEMETTUKUPONNO").toString());
			spin.put("RUCHANKUPONNO", inBag.get("KUPURLER", i, "RUCHANKUPONNO").toString());
			spin.put("ORDER_INDEX", i);

			if (inBag.get("IPTALDURUMU").toString().length() > 0)
				spin.put("IPTALDURUMU", inBag.get("IPTALDURUMU").toString());
			else
				spin.put("IPTALDURUMU", inBag.get("KUPURLER", i, "IPTALDURUMU").toString());

			if (inBag.get("IMHADURUMU").toString().length() > 0)
				spin.put("IMHADURUMU", inBag.get("IMHADURUMU").toString());
			else
				spin.put("IMHADURUMU", inBag.get("KUPURLER", i, "IMHADURUMU").toString());

			if (inBag.get("HAMILMINAMILMI").toString().length() > 0)
				spin.put("HAMILMINAMILMI", inBag.get("HAMILMINAMILMI").toString());
			else
				spin.put("HAMILMINAMILMI", inBag.get("KUPURLER", i, "NAMAHAMILINE").toString());

			if (inBag.get("KAYDILESMEDURUMU").toString().length() > 0)
				spin.put("KAYDILESMEDURUMU", inBag.get("KAYDILESMEDURUMU").toString());
			else
				spin.put("KAYDILESMEDURUMU", inBag.get("KUPURLER", i, "KAYDILESMEDURUMU").toString());

			if (inBag.get("SPKKAYITDURUMU").toString().length() > 0)
				spin.put("SPKKAYITDURUMU", inBag.get("SPKKAYITDURUMU").toString());
			else
				spin.put("SPKKAYITDURUMU", inBag.get("KUPURLER", i, "SPKKAYITDURUMU").toString());

			if (inBag.get("OPPOSEDURUMU").toString().length() > 0)
				spin.put("OPPOSEDURUMU", inBag.get("OPPOSEDURUMU").toString());
			else
				spin.put("OPPOSEDURUMU", inBag.get("KUPURLER", i, "OPPOSE").toString());

			if (inBag.get("EKTANIMKODU").toString().length() > 0)
				spin.put("EKTANIMKODU", inBag.get("EKTANIMKODU").toString());
			else
				spin.put("EKTANIMKODU", inBag.get("KUPURLER", i, "EKTANIM").toString());

			try {

				ServiceExecuter.execute(spin);

				makeNotification(spin, ErrorConstants._0000_errorCode, KSPConstants.NOTIFY_SUCCESS_MESSAGE, spin.getAsString("ORDER_INDEX"), false);

				createSuccessScreenMessage(outBag, spMessageRegister.getAsString("MESSAGE_ID"));
			}
			catch (KSPException e) {
				handleException(e);
			}
		}

		return outBag;
	}

	/**
	 * TOPLU KUPUR GUNCELLEME MKK_TM16_UPDATE_ALL_111
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TM16_UPDATE_ALL_111, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_TM16_UPDATE_ALL_111)
 public static CSBag updateAllDenominations(CSBag inBag) throws CSException {
		Session session = null;
		CSBag outBag = new CSBag();
		String ISIN = inBag.get("ISIN").toString();

		String TEMETTU_KUPON_NO = inBag.get("TEMETTU_KUPON_NO").toString();
		String RUCHAN_KUPON_NO = inBag.get("RUCHAN_KUPON_NO").toString();
		String NAMA_HAMILINE = inBag.get("NAMA_HAMILINE").toString();
		String IPTAL_DURUMU = inBag.get("IPTAL_DURUMU").toString();
		String IMHA_DURUMU = inBag.get("IMHA_DURUMU").toString();
		String SPK_KAYIT_DURUMU = inBag.get("SPK_KAYIT_DURUMU").toString();
		String KAYDILESME_DURUMU = inBag.get("KAYDILESME_DURUMU").toString();

		String processType = inBag.existsBagKey("PROCESS_TYPE") ? inBag.get("PROCESS_TYPE").toString() : "";
		String workType = inBag.existsBagKey("WORK_TYPE") ? inBag.get("WORK_TYPE").toString() : "";
		String purpose = "";
		if (processType.equals("ENTRY"))
			purpose = SecuritiesConstants.PURPOSE_TM16_UPDATE_ALL_ENTRY;
		else if (processType.equals("APP_CAN"))
			purpose = SecuritiesConstants.PURPOSE_TM16_UPDATE_ALL_APP_CAN;

		if (processType.equals("APP_CAN") && workType.equals("LOAD")) {
			try {
				/**
				 * İlgili mesajı gönderenin göndermeye yetkisi var mı?
				 **/
				SP hasPrivilegeSP = askForPrivilage(inBag, KSPConstants.KIYMET_TANIMLAMA, SecuritiesConstants.PURPOSE_TM16_UPDATE_ALL_UPDATE, false);

				if (hasPrivilegeSP.existsKey("AUTH_ID_OID"))
					outBag.put("UPDATE_PRIVILEGE", "Y");
				else
					outBag.put("UPDATE_PRIVILEGE", "N");

				session = HibernateUtil.getSession();
				Query<?> query = session.createQuery("select due, isn.isin from DenomUpdateEntry due, Isin isn " +
						"where due.opStat = 'GR' " +
						"and due.isinOid = isn.objid ");
				List lst = query.list();
				for (int k = 0; k < lst.size(); k++) {
					Object[] obj = (Object[]) lst.get(k);
					DenomUpdateEntry due = (DenomUpdateEntry) obj[0];
					outBag.put("TABLE", k, "ISIN", obj[1].toString());
					outBag.put("TABLE", k, "TKN", due.getDividentCouponno());
					outBag.put("TABLE", k, "RKN", due.getPreemptiveCouponno());
					outBag.put("TABLE", k, "NH", due.getNomineeBearer());
					outBag.put("TABLE", k, "DD", due.getCancelStat());
					outBag.put("TABLE", k, "ID", due.getDestructionStat());
					outBag.put("TABLE", k, "SKD", due.getCmbRecStat());
					outBag.put("TABLE", k, "KD", due.getDematerializationStat());
					outBag.put("TABLE", k, "REFNO", due.getRefNo());
				}
			}
			catch (Exception e) {
				handleException(e);
			}
			finally {

			}
		}
		else {
			if (ISIN.equals(""))
				ExceptionHandler.throwCSException("ISIN bilgisi dolu olmalıdır");
			if (TEMETTU_KUPON_NO.equals("") && RUCHAN_KUPON_NO.equals("") && NAMA_HAMILINE.equals("") && IPTAL_DURUMU.equals("")
					&& IMHA_DURUMU.equals("") && SPK_KAYIT_DURUMU.equals("") && KAYDILESME_DURUMU.equals(""))
				ExceptionHandler.throwCSException("Değişkenlerden en az biri girilmelidir");

			SP spMessageRegister = null;
			try {
				// Mesaj kayıt işlemi..
				spMessageRegister = createMessage(inBag, KSPConstants.KIYMET_TANIMLAMA, purpose);
			}
			catch (KSPException e1) {
				ExceptionHandler.throwCSException(e1);
			}

			// mesajın ms10 a gönderilmesi
			SP spin = new SP();

			// mesajın kaydından dönen bilgilerin kaydedilmesi
			spin.putAll(spMessageRegister);

			spin.setServiceName(MksServiceEnum.SECURITIES_UPDATE_ALL_DENOMINATION);
			spin.put("ISIN", inBag.get("ISIN").toString());
			spin.put("TEMETTU_KUPON_NO", inBag.get("TEMETTU_KUPON_NO").toString());
			spin.put("RUCHAN_KUPON_NO", inBag.get("RUCHAN_KUPON_NO").toString());
			spin.put("NAMA_HAMILINE", inBag.get("NAMA_HAMILINE").toString());
			spin.put("IPTAL_DURUMU", inBag.get("IPTAL_DURUMU").toString());
			spin.put("IMHA_DURUMU", inBag.get("IMHA_DURUMU").toString());
			spin.put("SPK_KAYIT_DURUMU", inBag.get("SPK_KAYIT_DURUMU").toString());
			spin.put("KAYDILESME_DURUMU", inBag.get("KAYDILESME_DURUMU").toString());
			spin.put("PROCESS_TYPE", processType);
			if (processType.equals("APP_CAN")) {
				spin.put("REFNO", inBag.get("REFNO").toString());
				spin.put("WORK_TYPE", workType);
			}

			try {
				ServiceExecuter.execute(spin);

				makeNotification(spin, ErrorConstants._0000_errorCode, KSPConstants.NOTIFY_SUCCESS_MESSAGE, "1", false);

				createSuccessScreenMessage(outBag, spMessageRegister.getAsString("MESSAGE_ID"));
			}
			catch (KSPException e) {
				handleException(e);
			}
		}
		return outBag;
	}

	/**
	 * TM16 onay-iptal ekranına eski ve yeni bilgileri gönderir. SECURITIES_TM16_GET_DIFF adlı aurora servisini sunar.
	 * 
	 * @input DENOM_OID
	 * @return a denominations record whose objid is DENOM_OID.
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TM16_GET_DIFF, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_TM16_GET_DIFF)
 public static CSBag getDiff(CSBag inBag) throws CSException {
		CSBag bag = new CSBag();
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Denomination denomination = null;

			String denomOid = (null != inBag.get("DENOM_OID")) ? inBag.get("DENOM_OID").toString() : "";

			if (!"".equals(denomOid))
				denomination = session.get(Denomination.class, denomOid);

			Currency currency = null;
			if (null != denomination) {
				if (denomination.getCurrCode() != null) {

					currency = CacheHelper.getCacheByOid(denomination.getCurrCode(), Currency.class);
					if (currency == null)
						throw (new KSPException(ErrorConstants.TM223_errorCode, "Currency tanımlı değil"));

				}
				bag.put("OTABLE", 0, "ISIN", inBag.get("ISIN"));
				bag.put("OTABLE", 0, "EKTANIM", inBag.get("EKTANIM"));
				bag.put("OTABLE", 0, "TERTIP", inBag.get("TERTIP"));
				bag.put("OTABLE", 0, "KUPUR", inBag.get("KUPUR"));
				bag.put("OTABLE", 0, "TERTIPGRUBU", inBag.get("TERTIPGRUBU"));
				bag.put("OTABLE", 0, "NAMAHAMILINE", inBag.get("NAMAHAMILINE"));
				bag.put("OTABLE", 0, "TEMETTUKUPONNO", inBag.get("TEMETTUKUPONNO"));
				bag.put("OTABLE", 0, "RUCHANKUPONNO", inBag.get("RUCHANKUPONNO"));
				bag.put("OTABLE", 0, "IPTALDURUMU", inBag.get("IPTALDURUMU"));
				bag.put("OTABLE", 0, "IMHADURUMU", inBag.get("IMHADURUMU"));
				bag.put("OTABLE", 0, "SPKKAYITDURUMU", inBag.get("SPKKAYITDURUMU"));
				bag.put("OTABLE", 0, "KAYDILESMEDURUMU", inBag.get("KAYDILESMEDURUMU"));
				bag.put("OTABLE", 0, "ILKSERINO", inBag.get("ILKSERINO"));
				bag.put("OTABLE", 0, "SONSERINO", inBag.get("SONSERINO"));
				bag.put("OTABLE", 0, "ADET", inBag.get("ADET"));
				bag.put("OTABLE", 0, "OPPOSE", inBag.get("OPPOSE"));
				bag.put("OTABLE", 0, "CURR_CODE", inBag.get("CURR_CODE"));
				bag.put("OTABLE", 0, "KIYMETDURUMUACIKLAMA", inBag.get("KIYMETDURUMUACIKLAMA"));

				bag.put("OTABLE", 1, "ISIN", SecuritiesUtil._getIsin("", denomination.getIsin()).getIsin());
				bag.put("OTABLE", 1, "EKTANIM", SecuritiesUtil.getDefinedAddDef(denomination.getSecAdditionalDef(), "").getAddDefCode());
				bag.put("OTABLE", 1, "TERTIP", denomination.getSeries());
				bag.put("OTABLE", 1, "KUPUR", denomination.getKupur() != null ? denomination.getKupur().toString() : null);
				bag.put("OTABLE", 1, "TERTIPGRUBU", denomination.getSeriesGroup());
				bag.put("OTABLE", 1, "NAMAHAMILINE", denomination.getNomineeBearer());
				bag.put("OTABLE", 1, "TEMETTUKUPONNO",
						denomination.getDividentCouponno() != null ? denomination.getDividentCouponno().toString() : null);
				bag.put("OTABLE", 1, "RUCHANKUPONNO",
						denomination.getPreemptiveCouponno() != null ? denomination.getPreemptiveCouponno().toString() : null);
				bag.put("OTABLE", 1, "IPTALDURUMU", denomination.getCancelStat());
				bag.put("OTABLE", 1, "IMHADURUMU", denomination.getDestructionStat());
				bag.put("OTABLE", 1, "SPKKAYITDURUMU", denomination.getCmbRecStat());
				bag.put("OTABLE", 1, "KAYDILESMEDURUMU", denomination.getDematerializationStat());
				bag.put("OTABLE", 1, "ILKSERINO", denomination.getStartSerialno() != null ? denomination.getStartSerialno().toString() : null);
				bag.put("OTABLE", 1, "SONSERINO", denomination.getEndSerialno() != null ? denomination.getEndSerialno().toString() : null);
				bag.put("OTABLE", 1, "ADET", denomination.getAmount() != null ? denomination.getAmount().toString() : null);
				bag.put("OTABLE", 1, "OPPOSE", denomination.getPaymentBanStat());
				bag.put("OTABLE", 1, "CURR_CODE", currency != null ? currency.getCurrencyCode() : "");
				bag.put("OTABLE", 1, "KIYMETDURUMUACIKLAMA", denomination.getPaymentBanStatDesc());

			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return bag;
	}

}
