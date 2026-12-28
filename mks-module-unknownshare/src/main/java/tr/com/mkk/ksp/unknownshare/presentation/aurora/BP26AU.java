package tr.com.mkk.ksp.unknownshare.presentation.aurora;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.paging.HibernatePage;
import tr.com.mkk.ksp.common.paging.Page;
import tr.com.mkk.ksp.common.paging.PageFactory;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.unknownshare.internal.UnknownShareConstants;
import tr.com.mkk.ksp.unknownshare.internal.UnknownShareUtil;
import tr.com.mkk.ksp.unknownshare.orm.UnknownShare;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * Bilinmeyen Paylar kapsamında yer alan "Dönüşüm Bilgilerinin İletilmesi" ekranı için ekran fonksiyonlarının karşılandığı class.
 * 
 * @author vdogan
 * @ex-author cparlak
 */

public class BP26AU extends AuroraScreenUI {

	/**
	 * Onay/İptal için gönderilmiş Dönüşüm bilgilerini ekrana getiren metot.
	 * 
	 * @param inBag Kullanıcı bilgilerini içeren {@link tr.com.mkk.aurora.auroracore.utility.CSBag CSBag} tipindeki paket.
	 * @return outBag Onay/İptal bekleyen Dönüşüm bilgilerini içeren {@link tr.com.mkk.aurora.auroracore.utility.CSBag CSBag} tipindeki paket.
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_BP26_GET_BP_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_BP26_GET_BP_LIST)
 public static CSBag getBPList(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Session session = null;
		try {
			int pageSize = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode("UNKNOWNSHARE_BP10_PAGESIZE", "0").getKeyValue());
			String opType = inBag.get("OP_TYPE").toString();
			int pageNumber = inBag.get("PAGE_NUMBER").toInteger();
			int pageCount = inBag.get("PAGE_COUNT").toInteger();
			String mbrId = inBag.get("MBR_ID").toString();
			String sqlStr = "select us from UnknownShare as us where us.rcvMbrOid =:rcvMbrOid and us.opStat=:status"
					+ " order by us.refNo";
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery(sqlStr);
			query.setParameter("rcvMbrOid", UnknownShareUtil.getMemberById(mbrId, KSPConstants.SENDER).getAsString("MBR_OID"));
			if (inBag.get("STATUS").toString().equals(KSPConstants.BP_CANCEL_REQUEST_APPROVE))
				query.setParameter("status", KSPConstants.BP_CANCEL_REQUEST_APPROVE);
			else if (inBag.get("STATUS").toString().equals(KSPConstants.BP_FIRST_ACCEPT))
				query.setParameter("status", KSPConstants.BP_FIRST_ACCEPT);
			else if (inBag.get("STATUS").toString().equals(KSPConstants.BP_FIRST_REFUSE))
				query.setParameter("status", KSPConstants.BP_FIRST_REFUSE);
			else
				ExceptionHandler.throwCSException("Lütfen listenecek kayıtlar için seçenek giriniz!");
			if (UnknownShareConstants.firstPage.equals(opType))
				pageNumber = 1;
			else if (UnknownShareConstants.nextPage.equals(opType) && pageNumber < pageCount)
				pageNumber = pageNumber + 1;
			else if (UnknownShareConstants.prevPage.equals(opType) && 1 != pageNumber)
				pageNumber = pageNumber - 1;
			else if (UnknownShareConstants.lastPage.equals(opType))
				pageNumber = pageCount;
			outBag.put("PAGE_NUMBER", pageNumber);
			Page page = PageFactory.getFactory(PageFactory.FACTORY_TYPE_HIBERNATE).createPage(query, pageNumber, pageSize);
			if (UnknownShareConstants.firstPage.equals(opType)) {
				int totalPages = ((HibernatePage) page).getPageCount();
				if (totalPages == 0)
					pageCount = 1;
				if (totalPages > 0)
					pageCount = totalPages;
			}
			outBag.put("PAGE_COUNT", pageCount);
			List list = page.getContent();
			for (int i = 0; i < list.size(); i++) {
				UnknownShare us = (UnknownShare) list.get(i);
				String rcvMbrOid = us.getRcvMbrOid();
				String rcvMbrId = UnknownShareUtil.getMemberByOid(rcvMbrOid).getAsString("MBR_ID");
				String accIdOid = us.getInvAccIdOid();
				String accNo = UnknownShareUtil.getAccountByOid(accIdOid).getAsString("ACC_NO");
				SP invSP = new SP();
				try {
					invSP = UnknownShareUtil.getInvestorByAccOid(accIdOid);
				}
				catch (KSPException e) {
					MkkLogger.log(MkkLevel.INFO, null, e);
				}
				if (!(us.getIsinMicOid() == null)) {
					outBag.put("OTABLE", (pageNumber - 1) * pageSize + i, "ISIN",
							UnknownShareUtil.getSecurityByOid(us.getIsinMicOid()).getAsString("ISIN"));
					outBag.put("OTABLE", (pageNumber - 1) * pageSize + i, "MIC",
							UnknownShareUtil.getMicFromIsinMicOid(us.getIsinMicOid().toString()));
				}
				else {
					ExceptionHandler.throwCSException("İlgili emire ilişkin ISIN MIC bulunamadı.");
				}
				String secAddDef = us.getAddDefOid();
				if (!(secAddDef == null)) {
					outBag.put("OTABLE", (pageNumber - 1) * pageSize + i, "ADD_DEF",
							UnknownShareUtil.getSecAddDefByOid(secAddDef).get("ADD_DEF_CODE").toString());
				}
				else {
					ExceptionHandler.throwCSException("İlgili emire ilişkin ek tanım bulunamadı.");
				}
				outBag.put("OTABLE", (pageNumber - 1) * pageSize + i, "REF_NO", us.getRefNo().toString());
				outBag.put("OTABLE", (pageNumber - 1) * pageSize + i, "MBR_ID", rcvMbrId);
				outBag.put("OTABLE", (pageNumber - 1) * pageSize + i, "ACC_NO", accNo);
				outBag.put("OTABLE", (pageNumber - 1) * pageSize + i, "AMOUNT", us.getAmount().toString());
				outBag.put("OTABLE", (pageNumber - 1) * pageSize + i, "APPROVAL_DATE", us.getApprovalDate().toString());
				if (!invSP.isEmpty()) {
					outBag.put("OTABLE", (pageNumber - 1) * pageSize + i, "REG_NO", invSP.getAsString("LIST", 0, "REG_NO"));
					if (invSP.getSize("LIST") > 1)
						outBag.put("OTABLE", (pageNumber - 1) * pageSize + i, "REG_NO", invSP.getAsString("LIST", 0, "REG_NO") + "M");
					if (!(invSP.getAsString("LIST", 0, "FIRST_NAME").equals("") && invSP.getAsString("LIST", 0, "LAST_NAME").equals("")))
						outBag.put("OTABLE", (pageNumber - 1) * pageSize + i, "NAME",
								invSP.getAsString("LIST", 0, "FIRST_NAME") + " " + invSP.getAsString("LIST", 0, "LAST_NAME"));
					else
						outBag.put("OTABLE", (pageNumber - 1) * pageSize + i, "NAME", invSP.getAsString("LIST", 0, "TITLE"));
				}
				else {
					outBag.put("OTABLE", (pageNumber - 1) * pageSize + i, "REG_NO", " ");
					outBag.put("OTABLE", (pageNumber - 1) * pageSize + i, "NAME", " ");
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
	 * Onaylanmış Pay Dönüşüm bilgileri iptal giriş emirlerini sisteme kaydetmek üzere karşılayan metot.
	 * 
	 * @param inBag Ekrandan tablo içerisinden iptal giriş işlemi için seçilmiş olan kaydın bilgilerini içeren {@link tr.com.mkk.aurora.auroracore.utility.CSBag CSBag} tipindeki paket.
	 * @return outBag iptal giriş durumuna çevrilmek istenen kaydın durum bilgilerini içeren {@link tr.com.mkk.aurora.auroracore.utility.CSBag CSBag} tipindeki paket.
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_BP26_FIRST_ACCEPT_REFUSE)
 public static CSBag firstAcceptOrRefuse(CSBag inBag) throws CSException {

		int tableSize = inBag.getSize("ITABLE");
		boolean selected = false;
		CSBag outBag = new CSBag();
		SP spin = new SP();
		SP orderResult = new SP();
		int orderIndex = 1;

		try {

			for (int i = 0; i < tableSize; i++) {
				if (inBag.get("ITABLE", i, "SELECT").toString().equals("1")) {
					selected = true;
					break;
				}
				else
					continue;
			}

			if (!selected)
				ExceptionHandler.throwCSException("Herhangi bir kayıt seçilmiş olmalıdır.");

			String button = inBag.get("BUTTON").toString();
			if (StringUtils.isEmpty(button))
				ExceptionHandler.throwCSException("Emir Tipi tanımsız");

			spin.putAll(createMessage(inBag, KSPConstants.BILINMEYEN_PAYLAR, button.equals("ILK_KABUL") ? UnknownShareConstants.PURPOSE_BP26_CANCEL_REQUEST_FIRST_ACCEPT
					: UnknownShareConstants.PURPOSE_BP26_CANCEL_REQUEST_FIRST_REFUSE, CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString()));

			spin.put("Page", inBag.get("Page").toString());
			spin.put("All", inBag.get("All").toString());
			if (button.equals("ILK_KABUL")) {
				for (int i = 0; i < tableSize; i++) {
					if (inBag.get("ITABLE", i, "SELECT").toString().equals("1")) {
						spin.put("REF_NO", inBag.get("ITABLE", i, "REF_NO").toString());
						orderResult.put("LIST", orderIndex, "ERROR_CODE", ErrorConstants._0000_errorCode);

						try {
							spin.put("ORDER_INDEX", orderIndex);
							spin.setServiceName(MksServiceEnum.BP26_CANCEL_REQUEST_FIRST_ACCEPT);
							ServiceExecuter.executeInNewTx(spin);
							orderResult.put("LIST", orderIndex, "ERROR_CODE", ErrorConstants._0000_errorCode);
							orderResult.put("LIST", orderIndex, "ERROR_DESC", "Emir sisteme başarı ile kaydedilmiştir.");
							orderResult.put("LIST", orderIndex, "REF_NO", spin.getAsString("REF_NO"));

						}
						catch (KSPException e) {
							orderResult.put("LIST", orderIndex, "ERROR_CODE", e.getCode());
							orderResult.put("LIST", orderIndex, "ERROR_DESC", e.getMessage());

							makeNotification(spin, e.getCode(), e.getMessage(), String.valueOf(orderIndex), true);
						}
						orderIndex++;
					}
				}
			}
			else if (button.equals("ILK_RED")) {
				for (int i = 0; i < tableSize; i++) {
					if (inBag.get("ITABLE", i, "SELECT").toString().equals("1")) {
						spin.put("REF_NO", inBag.get("ITABLE", i, "REF_NO").toString());
						orderResult.put("LIST", orderIndex, "ERROR_CODE", ErrorConstants._0000_errorCode);

						try {
							spin.put("ORDER_INDEX", orderIndex);
							spin.setServiceName(MksServiceEnum.BP26_CANCEL_REQUEST_FIRST_REFUSE);
							ServiceExecuter.executeInNewTx(spin);
							orderResult.put("LIST", orderIndex, "ERROR_CODE", ErrorConstants._0000_errorCode);
							orderResult.put("LIST", orderIndex, "ERROR_DESC", "Emir sisteme başarı ile kaydedilmiştir.");

						}
						catch (KSPException e) {
							orderResult.put("LIST", orderIndex, "ERROR_CODE", e.getCode());
							orderResult.put("LIST", orderIndex, "ERROR_DESC", e.getMessage());

							makeNotification(spin, e.getCode(), e.getMessage(), String.valueOf(orderIndex), true);
						}
						orderIndex++;
					}
				}
			}
			else {
				ExceptionHandler.throwCSException("Basılmış olan buton algılanamadı.");
			}

			StringBuilder refNo = new StringBuilder();
			String refNoStr = "AND SDE.UNKNOWN_REF_NO IN (";
			String msg = " Mesajınız " + spin.getAsString("MESSAGE_ID") + " mesaj numarası ile sistemimize kaydedilmiştir." + "\n";
			for (int j = 1; j < orderResult.getSize("LIST"); j++) {
				msg = msg + j + ". emrin sonucu:  " + orderResult.getAsString("LIST", j, "ERROR_CODE") + "   "
						+ orderResult.getAsString("LIST", j, "ERROR_DESC") + "\n";
				if (orderResult.existsKey("LIST", j, "REF_NO")) {
					if (refNo.toString().equals(""))
						refNo.append("'" + orderResult.getAsString("LIST", j, "REF_NO") + "'");
					else
						refNo.append(",'" + orderResult.getAsString("LIST", j, "REF_NO") + "'");
				}
			}
			outBag.put("Page", spin.get("Page").toString());
			outBag.put("All", spin.get("All").toString());
			outBag.put("Fark", "5");
			outBag.put("REF_NO", refNo.toString());
			refNoStr = refNoStr + refNo + ")";
			outBag.put("EXTRA", refNoStr);

			createSuccessScreenMessage(outBag, spin.getAsString("MESSAGE_ID"), msg);
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	/**
	 * Onaylanmış Pay Dönüşüm bilgileri iptal giriş emirlerini sisteme kaydetmek üzere karşılayan metot.
	 * 
	 * @param inBag Ekrandan tablo içerisinden iptal giriş işlemi için seçilmiş olan kaydın bilgilerini içeren {@link tr.com.mkk.aurora.auroracore.utility.CSBag CSBag} tipindeki paket.
	 * @return outBag iptal giriş durumuna çevrilmek istenen kaydın durum bilgilerini içeren {@link tr.com.mkk.aurora.auroracore.utility.CSBag CSBag} tipindeki paket.
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_BP26_ACCEPT_REFUSE)
 public static CSBag acceptOrRefuse(CSBag inBag) throws CSException {
		int typeCount = inBag.getSize("ITABLE");
		boolean selected = false;
		CSBag outBag = new CSBag();
		SP spin = new SP();
		SP orderResult = new SP();
		int orderIndex = 1;

		try {

			for (int i = 0; i < typeCount; i++) {
				if (inBag.get("ITABLE", i, "SELECT").toString().equals("1")) {
					selected = true;
					break;
				}
				else
					continue;
			}
			if (!selected)
				ExceptionHandler.throwCSException("Herhangi bir kayıt seçilmiş olmalıdır.");

			String button = inBag.get("BUTTON").toString();
			if (StringUtils.isEmpty(button))
				ExceptionHandler.throwCSException("Emir Tipi tanımsız");

			spin.putAll(createMessage(inBag, KSPConstants.BILINMEYEN_PAYLAR, button.equals("KABUL")
					? UnknownShareConstants.PURPOSE_BP28_CANCEL_REQUEST_ACCEPT : UnknownShareConstants.PURPOSE_BP28_CANCEL_REQUEST_REFUSE,
					CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString()));

			spin.put("Page", inBag.get("Page").toString());
			spin.put("All", inBag.get("All").toString());
			if (button.equals("KABUL")) {
				for (int i = 0; i < typeCount; i++) {
					if (inBag.get("ITABLE", i, "SELECT").toString().equals("1")) {
						spin.put("REF_NO", inBag.get("ITABLE", i, "REF_NO").toString());
						orderResult.put("LIST", orderIndex, "ERROR_CODE", ErrorConstants._0000_errorCode);

						try {
							spin.put("ORDER_INDEX", orderIndex);
							spin.setServiceName(MksServiceEnum.BP26_CANCEL_REQUEST_ACCEPT);
							ServiceExecuter.executeInNewTx(spin);
							orderResult.put("LIST", orderIndex, "ERROR_CODE", ErrorConstants._0000_errorCode);
							orderResult.put("LIST", orderIndex, "ERROR_DESC", "Emir sisteme başarı ile kaydedilmiştir.");
							orderResult.put("LIST", orderIndex, "REF_NO", spin.getAsString("REF_NO"));

						}
						catch (KSPException e) {
							orderResult.put("LIST", orderIndex, "ERROR_CODE", e.getCode());
							orderResult.put("LIST", orderIndex, "ERROR_DESC", e.getMessage());

							makeNotification(spin, e.getCode(), e.getMessage(), String.valueOf(orderIndex), true);
						}
						orderIndex++;
					}
				}
			}
			else if (button.equals("RED")) {
				for (int i = 0; i < typeCount; i++) {
					if (inBag.get("ITABLE", i, "SELECT").toString().equals("1")) {
						spin.put("REF_NO", inBag.get("ITABLE", i, "REF_NO").toString());
						orderResult.put("LIST", orderIndex, "ERROR_CODE", ErrorConstants._0000_errorCode);

						try {
							spin.put("ORDER_INDEX", orderIndex);
							spin.setServiceName(MksServiceEnum.BP26_CANCEL_REQUEST_REFUSE);
							ServiceExecuter.executeInNewTx(spin);
							orderResult.put("LIST", orderIndex, "ERROR_CODE", ErrorConstants._0000_errorCode);
							orderResult.put("LIST", orderIndex, "ERROR_DESC", "Emir sisteme başarı ile kaydedilmiştir.");

						}
						catch (KSPException e) {
							orderResult.put("LIST", orderIndex, "ERROR_CODE", e.getCode());
							orderResult.put("LIST", orderIndex, "ERROR_DESC", e.getMessage());

							makeNotification(spin, e.getCode(), e.getMessage(), String.valueOf(orderIndex), true);
						}
						orderIndex++;
					}
				}
			}
			else {
				ExceptionHandler.throwCSException("Basılmış olan buton algılanamadı.");
			}
			StringBuilder refNo = new StringBuilder();
			String refNoStr = "AND SDE.UNKNOWN_REF_NO IN (";
			String msg = " Mesajınız " + spin.getAsString("MESSAGE_ID") + " mesaj numarası ile sistemimize kaydedilmiştir." + "\n";
			for (int j = 1; j < orderResult.getSize("LIST"); j++) {
				msg = msg + j + ". emrin sonucu:   " + orderResult.getAsString("LIST", j, "ERROR_CODE") + "   "
						+ orderResult.getAsString("LIST", j, "ERROR_DESC") + "\n";
				if (orderResult.existsKey("LIST", j, "REF_NO")) {
					if (refNo.toString().equals(""))
						refNo.append("'" + orderResult.getAsString("LIST", j, "REF_NO") + "'");
					else
						refNo.append(",'" + orderResult.getAsString("LIST", j, "REF_NO") + "'");
				}
			}
			outBag.put("Page", spin.get("Page").toString());
			outBag.put("All", spin.get("All").toString());
			outBag.put("Fark", "5");
			outBag.put("REF_NO", refNo.toString());
			refNoStr = refNoStr + refNo.toString() + ")";
			outBag.put("EXTRA", refNoStr);

			createSuccessScreenMessage(outBag, spin.getAsString("MESSAGE_ID"), msg);
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	public static void validate(CSBag inBag) throws CSException {
		if (StringUtils.isEmpty(inBag.get("ISR_MBR_ID").toString()))
			ExceptionHandler.throwCSException("Validation Error in BP10AU: İhraçcı üye kodu bilgisi dolu olmalıdır.");
		if (StringUtils.isEmpty(inBag.get("RCV_MBR_ID").toString()))
			ExceptionHandler.throwCSException("Validation Error in BP10AU: Alıcı üye Kodu bilgisi dolu olmalıdır.");
		if (StringUtils.isEmpty(inBag.get("ISIN").toString()))
			ExceptionHandler.throwCSException("Validation Error in BP10AU: ISIN bilgisi dolu olmalıdır.");
		if (StringUtils.isEmpty(inBag.get("MIC").toString()))
			ExceptionHandler.throwCSException("Validation Error in BP10AU: MIC bilgisi dolu olmalıdır.");
		if (StringUtils.isEmpty(inBag.get("ADD_DEF").toString()))
			ExceptionHandler.throwCSException("Validation Error in BP10AU: Ek tanım bilgisi dolu olmalıdır.");
		if (StringUtils.isEmpty(inBag.get("INV_ACC_NO").toString()))
			ExceptionHandler.throwCSException("Validation Error in BP10AU: Yatırımcı hesap numarası bilgisi dolu olmalıdır.");
		if (StringUtils.isEmpty(inBag.get("SHARE_AMOUNT").toString()))
			ExceptionHandler.throwCSException("Validation Error in BP10AU: Pay Adeti bilgisi dolu olmalıdır.");
	}
}
