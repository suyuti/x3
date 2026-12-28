package tr.com.mkk.ksp.unknownshare.presentation.aurora;

import java.math.BigDecimal;
import java.util.List;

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

/**
 * Bilinmeyen Paylar kapsamında yer alan "Dönüşüm Bilgilerinin İletilmesi" ekranı için ekran fonksiyonlarının karşılandığı class.
 * 
 * @author vdogan
 * @ex-author buner
 */

public class BP10AU extends AuroraScreenUI {

	/**
	 * Onay/İptal için gönderilmiş Dönüşüm bilgilerini ekrana getiren metot.
	 * 
	 * @param inBag Kullanıcı bilgilerini içeren {@link tr.com.mkk.aurora.auroracore.utility.CSBag CSBag} tipindeki paket.
	 * @return outBag Onay/İptal bekleyen Dönüşüm bilgilerini içeren {@link tr.com.mkk.aurora.auroracore.utility.CSBag CSBag} tipindeki paket.
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_BP10_DETAIL, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_BP10_DETAIL)
 public static CSBag getBP10Detail(CSBag inBag) throws CSException {

		CSBag outBag = new CSBag();
		Session session = null;

		try {
			int pageSize = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode("UNKNOWNSHARE_BP10_PAGESIZE", "0").getKeyValue());
			String opType = inBag.get("OP_TYPE").toString();
			int pageNumber = inBag.get("PAGE_NUMBER").toInteger();
			int pageCount = inBag.get("PAGE_COUNT").toInteger();

			session = HibernateUtil.getSession();

			String sql = "select sc from UnknownShare as sc where sc.opStat=:opStat ";

			if (inBag.get("OP_STAT").toString().equals("GR"))
				sql = sql + " and sc.sdrMbrOid=:mbroid  ";
			else
				sql = sql + " and sc.rcvMbrOid=:mbroid  ";

			Query<?> query = session.createQuery(sql);

			query.setParameter("mbroid",
					UnknownShareUtil.getMemberById(CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString(), KSPConstants.SENDER)
							.getAsString("MBR_OID"));
			query.setParameter("opStat", inBag.get("OP_STAT").toString());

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

			List<?> list = page.getContent();

			for (int i = 0; i < list.size(); i++) {
				UnknownShare mfList = (UnknownShare) list.get(i);
				String msgOid = mfList.getMsgIdOid();
				String rcvMbrOid = mfList.getRcvMbrOid();
				String rcvMbrId = UnknownShareUtil.getMemberByOid(rcvMbrOid).getAsString("MBR_ID");
				String accIdOid = mfList.getInvAccIdOid();
				String accNo = UnknownShareUtil.getAccountByOid(accIdOid).getAsString("ACC_NO");
				String isrMbrOid = mfList.getSdrMbrOid();
				String isrMbrId = UnknownShareUtil.getMemberByOid(isrMbrOid).getAsString("MBR_ID");
				String msgId = UnknownShareUtil.getMessageByOid(msgOid).getAsString("MESSAGE_ID");
				if (!(mfList.getIsinMicOid() == null)) {
					outBag.put("OTABLE", (pageNumber - 1) * pageSize + i, "ISIN",
							UnknownShareUtil.getSecurityByOid(mfList.getIsinMicOid()).getAsString("ISIN"));
				}
				else {
					ExceptionHandler.throwCSException("İlgili emire ilişkin ISIN MIC bulunamadı.");
				}
				String secAddDef = mfList.getAddDefOid();
				if (!(secAddDef == null)) {
					outBag.put("OTABLE", (pageNumber - 1) * pageSize + i, "ADD_DEF",
							UnknownShareUtil.getSecAddDefByOid(secAddDef).get("ADD_DEF_CODE").toString());
				}
				else {
					ExceptionHandler.throwCSException("İlgili emire ilişkin ek tanım bulunamadı.");
				}

				SP vergiSP = UnknownShareUtil.getTaxInfos(msgId, mfList.getMsgSeqNo().toString());

				outBag.put("OTABLE", (pageNumber - 1) * pageSize + i, "SHARE_TRANS_REF", mfList.getRefNo().toString());
				outBag.put("OTABLE", (pageNumber - 1) * pageSize + i, "RCV_MBR_ID", rcvMbrId);
				outBag.put("OTABLE", (pageNumber - 1) * pageSize + i, "INV_ACC_NO", accNo);
				outBag.put("OTABLE", (pageNumber - 1) * pageSize + i, "SHARE_AMOUNT", mfList.getAmount().toString());
				outBag.put("OTABLE", (pageNumber - 1) * pageSize + i, "ISR_MBR_ID", isrMbrId);
				outBag.put("OTABLE", (pageNumber - 1) * pageSize + i, "MSG_NO", msgId);
				outBag.put("OTABLE", (pageNumber - 1) * pageSize + i, "Order", mfList.getMsgSeqNo().toString());
				if (vergiSP.isEmpty()) {
					outBag.put("OTABLE", (pageNumber - 1) * pageSize + i, "INV_TAX_NO", "");
					outBag.put("OTABLE", (pageNumber - 1) * pageSize + i, "SEC_BUY_DATE", "");
					outBag.put("OTABLE", (pageNumber - 1) * pageSize + i, "SEC_BUY_PRICE", "");
					outBag.put("OTABLE", (pageNumber - 1) * pageSize + i, "TAX_RATE", "");
				}
				else {
					outBag.put("OTABLE", (pageNumber - 1) * pageSize + i, "INV_TAX_NO", vergiSP.getAsString("MKK_INST_SEND_INVS_TAX_NO"));
					outBag.put("OTABLE", (pageNumber - 1) * pageSize + i, "SEC_BUY_DATE", vergiSP.getAsString("MKK_INST_PURCHASING_DATE"));
					outBag.put("OTABLE", (pageNumber - 1) * pageSize + i, "SEC_BUY_PRICE", vergiSP.getAsString("MKK_INST_PURCHASING_COST"));
					outBag.put("OTABLE", (pageNumber - 1) * pageSize + i, "TAX_RATE", vergiSP.getAsString("MKK_INST_TAX_RATE"));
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
	 * Dönüşüm bilgileri girilmiş olan verileri sisteme kaydetmek üzere karşılayan metot.
	 * 
	 * @param inBag Ekrandan girilmiş olan dönüşüm bilgilerini içeren {@link tr.com.mkk.aurora.auroracore.utility.CSBag CSBag} tipindeki paket.
	 * @return outBag Sisteme kaydedilecek olan kaydın kaydedilme durum bilgilerini içeren {@link tr.com.mkk.aurora.auroracore.utility.CSBag CSBag} tipindeki paket.
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_BP10_SAVE)
 public static CSBag save(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP spin = new SP();

		try {
			validate(inBag);

			spin.putAll(createMessage(inBag, KSPConstants.BILINMEYEN_PAYLAR, UnknownShareConstants.PURPOSE_NEW_BP10, CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString()));
			spin.put("ISR_MBR_ID", inBag.get("ISR_MBR_ID").toString());
			spin.put("RCV_MBR_ID", inBag.get("RCV_MBR_ID").toString());
			spin.put("ISIN", inBag.get("ISIN").toString());
			spin.put("MIC", inBag.get("MIC").toString());
			spin.put("ADD_DEF", inBag.get("ADD_DEF").toString());
			spin.put("INV_REG_NO", inBag.get("REG_NO").toString());
			spin.put("INV_ACC_NO", inBag.get("INV_ACC_NO").toString());
			spin.put("AMOUNT", inBag.get("SHARE_AMOUNT").toString());
			spin.put("ORDER_INDEX", new BigDecimal(inBag.get("ORDER_NO").toString()));
			spin.put("ORDER_NO", new BigDecimal(inBag.get("ORDER_NO").toString()));

			spin.put("INV_TAX_NO", inBag.get("INV_TAX_NO").toString());
			spin.put("SEC_BUY_DATE", inBag.get("SEC_BUY_DATE").toString());
			spin.put("SEC_BUY_PRICE", inBag.get("SEC_BUY_PRICE").toString());
			spin.put("TAX_RATE", inBag.get("TAX_RATE").toString());

			spin.setServiceName(MksServiceEnum.BP10_NEW);
			SP spGV = ServiceExecuter.execute(spin);

			String refNo = "", refNoStr = "AND SDE.UNKNOWN_REF_NO IN (";

			if (spGV.existsKey("REF_NO") && spGV.existsKey("APPROVED")) {
				if (refNo.equals(""))
					refNo += "'" + spGV.getAsString("REF_NO") + "'";
				else
					refNo += ",'" + spGV.getAsString("REF_NO") + "'";
			}

			String error = ErrorConstants._0000_errorCode;

			createSuccessScreenMessage(outBag, spin.getAsString("MESSAGE_ID"));
			outBag.put("ERROR_CODE", error);
			outBag.put("REF_NO", refNo);
			refNoStr = refNoStr + refNo + ")";
			outBag.put("EXTRA", refNoStr);

			return outBag;

		}
		catch (Exception e) {
			handleException(e);
		}
		return null;
	}

	/**
	 * Dönüşüm bilgileri onay/iptal emirlerini sisteme kaydetmek üzere karşılayan metot.
	 * 
	 * @param inBag Ekrandan tablo içerisinden onay/iptal işlemi için seçilmiş olan kaydın bilgilerini içeren {@link tr.com.mkk.aurora.auroracore.utility.CSBag CSBag} tipindeki paket.
	 * @return outBag Onay/iptal durumuna çevrilmek istenen kaydın durum bilgilerini içeren {@link tr.com.mkk.aurora.auroracore.utility.CSBag CSBag} tipindeki paket.
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_BP10_PROCESS, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_BP10_PROCESS)
 public static CSBag process(CSBag inBag) throws CSException {
		int typeCount = inBag.getSize("ITABLE");
		boolean selected = false;
		for (int i = 0; i < typeCount; i++) {
			if (inBag.get("ITABLE", i, "Choose").toString().equals("1")) {
				selected = true;
				break;
			}
			else
				continue;
		}
		if (!selected)
			ExceptionHandler.throwCSException("Herhangi bir kayıt seçilmiş olmalıdır.");

		CSBag outBag = new CSBag();
		SP spin = new SP();

		try {

			String processType = inBag.get("PROCESS_TYPE").toString();
			String opStat = inBag.get("OP_STAT").toString();
			String purpose = "";

			if (processType.equals("ONAY")) {

				if (opStat.equals("GR"))
					purpose = UnknownShareConstants.PURPOSE_APPROVE_BP10;
				else if (opStat.equals("ON"))
					purpose = UnknownShareConstants.PURPOSE_APPROVE_SHARE_OG;
				else if (opStat.equals("OG"))
					purpose = UnknownShareConstants.PURPOSE_APPROVE_SHARE_OK;

			}
			else if (processType.equals("IPTAL")) {

				if (opStat.equals("GR"))
					purpose = UnknownShareConstants.PURPOSE_CANCEL_BP10;
				else if (opStat.equals("ON"))
					purpose = UnknownShareConstants.PURPOSE_CANCEL_SHARE_OG;
				else if (opStat.equals("OG"))
					purpose = UnknownShareConstants.PURPOSE_CANCEL_SHARE_OK;

			}

			spin.putAll(createMessage(inBag, KSPConstants.BILINMEYEN_PAYLAR, purpose, CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString()));

			SP orderResult = new SP();

			int orderIndex = 1;
			spin.put("PAGE_NUMBER", inBag.get("PAGE_NUMBER").toString());
			spin.put("PAGE_COUNT", inBag.get("PAGE_COUNT").toString());
			spin.put("OP_STAT", inBag.get("OP_STAT").toString());

			if (processType.equals("ONAY")) {

				for (int i = 0; i < typeCount; i++) {
					if (inBag.get("ITABLE", i, "Choose").toString().equals("1")) {
						spin.remove("PURPOSE");
						spin.put("PURPOSE", purpose);
						spin.put("ISR_MBR_ID", inBag.get("ITABLE", i, "ISR_MBR_ID").toString());
						spin.put("REF_NO", inBag.get("ITABLE", i, "SHARE_TRANS_REF").toString());
						spin.put("MESSAGE_ID", inBag.get("ITABLE", i, "MSG_NO").toString());
						spin.put("ORDER_NO", inBag.get("ITABLE", i, "Order").toString());
						orderResult.put("LIST", orderIndex, "ERROR_CODE", ErrorConstants._0000_errorCode);

						try {
							spin.put("ORDER_INDEX", orderIndex);
							spin.setServiceName(MksServiceEnum.BP10_APPROVE);
							SP spGV = ServiceExecuter.executeInNewTx(spin);
							orderResult.put("LIST", orderIndex, "ERROR_CODE", ErrorConstants._0000_errorCode);
							orderResult.put("LIST", orderIndex, "ERROR_DESC", "Emir sisteme başarı ile kaydedilmiştir.");
							orderResult.put("LIST", orderIndex, "MESSAGE_ID", inBag.get("ITABLE", i, "MSG_NO").toString());
							orderResult.put("LIST", orderIndex, "ORDER_NO", inBag.get("ITABLE", i, "Order").toString());
							if (spGV.existsKey("REF_NO"))
								orderResult.put("LIST", orderIndex, "REF_NO", spGV.getAsString("REF_NO"));

						}
						catch (KSPException e) {
							orderResult.put("LIST", orderIndex, "ERROR_CODE", e.getCode());
							orderResult.put("LIST", orderIndex, "ERROR_DESC", e.getMessage());
							orderResult.put("LIST", orderIndex, "MESSAGE_ID", inBag.get("ITABLE", i, "MSG_NO").toString());
							orderResult.put("LIST", orderIndex, "ORDER_NO", inBag.get("ITABLE", i, "Order").toString());

							makeNotification(spin, e.getCode(), e.getMessage(), String.valueOf(orderIndex), true);
						}
						orderIndex++;
					}
				}
			}
			else if (processType.equals("IPTAL")) {
				for (int i = 0; i < typeCount; i++) {
					if (inBag.get("ITABLE", i, "Choose").toString().equals("1")) {
						spin.remove("PURPOSE");
						spin.put("PURPOSE", purpose);
						spin.put("ISR_MBR_ID", inBag.get("ITABLE", i, "ISR_MBR_ID").toString());
						spin.put("RCV_MBR_ID", inBag.get("ITABLE", i, "RCV_MBR_ID").toString());
						spin.put("REF_NO", inBag.get("ITABLE", i, "SHARE_TRANS_REF").toString());
						spin.put("MESSAGE_ID", inBag.get("ITABLE", i, "MSG_NO").toString());
						spin.put("ORDER_NO", inBag.get("ITABLE", i, "Order").toString());
						orderResult.put("LIST", orderIndex, "ERROR_CODE", ErrorConstants._0000_errorCode);

						try {
							spin.put("ORDER_INDEX", orderIndex);
							spin.setServiceName(MksServiceEnum.BP10_CANCEL);
							ServiceExecuter.executeInNewTx(spin);
							orderResult.put("LIST", orderIndex, "ERROR_CODE", ErrorConstants._0000_errorCode);
							orderResult.put("LIST", orderIndex, "ERROR_DESC", "Emir sisteme başarı ile kaydedilmiştir.");
							orderResult.put("LIST", orderIndex, "MESSAGE_ID", inBag.get("ITABLE", i, "MSG_NO").toString());
							orderResult.put("LIST", orderIndex, "ORDER_NO", inBag.get("ITABLE", i, "Order").toString());

						}
						catch (KSPException e) {
							orderResult.put("LIST", orderIndex, "ERROR_CODE", e.getCode());
							orderResult.put("LIST", orderIndex, "ERROR_DESC", e.getMessage());
							orderResult.put("LIST", orderIndex, "MESSAGE_ID", inBag.get("ITABLE", i, "MSG_NO").toString());
							orderResult.put("LIST", orderIndex, "ORDER_NO", inBag.get("ITABLE", i, "Order").toString());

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
				msg = msg + j + ". emrin sonucu:  " + orderResult.getAsString("LIST", j, "MESSAGE_ID") + "   "
						+ orderResult.getAsString("LIST", j, "ORDER_NO") + "   " + orderResult.getAsString("LIST", j, "ERROR_CODE") + "   "
						+ orderResult.getAsString("LIST", j, "ERROR_DESC") + "\n";
				if (orderResult.existsKey("LIST", j, "REF_NO")) {
					if (refNo.toString().equals(""))
						refNo.append("'" + orderResult.getAsString("LIST", j, "REF_NO") + "'");
					else
						refNo.append(",'" + orderResult.getAsString("LIST", j, "REF_NO") + "'");
				}
			}
			outBag.put("PAGE_NUMBER", spin.get("PAGE_NUMBER").toString());
			outBag.put("PAGE_COUNT", spin.get("PAGE_COUNT").toString());
			outBag.put("REF_NO", refNo.toString());
			refNoStr = refNoStr + refNo.toString() + ")";
			outBag.put("EXTRA", refNoStr);
			outBag.put("Fark", "5");

			createSuccessScreenMessage(outBag, spin.getAsString("MESSAGE_ID"), msg);

		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	public static void validate(CSBag inBag) throws CSException {
		if (inBag.get("ISR_MBR_ID") == null || inBag.get("ISR_MBR_ID").toString().trim().equals("")) {
			ExceptionHandler.throwCSException("Validation Error in BP10AU: İhraçcı üye kodu bilgisi dolu olmalıdır.");
		}
		if (inBag.get("RCV_MBR_ID") == null || inBag.get("RCV_MBR_ID").toString().trim().equals("")) {
			ExceptionHandler.throwCSException("Validation Error in BP10AU: Alıcı üye Kodu bilgisi dolu olmalıdır.");
		}
		if (inBag.get("ISIN") == null || inBag.get("ISIN").toString().trim().equals("")) {
			ExceptionHandler.throwCSException("Validation Error in BP10AU: ISIN bilgisi dolu olmalıdır.");
		}
		if (inBag.get("MIC") == null || inBag.get("MIC").toString().trim().equals("")) {
			ExceptionHandler.throwCSException("Validation Error in BP10AU: MIC bilgisi dolu olmalıdır.");
		}
		if (inBag.get("ADD_DEF") == null || inBag.get("ADD_DEF").toString().trim().equals("")) {
			ExceptionHandler.throwCSException("Validation Error in BP10AU: Ek tanım bilgisi dolu olmalıdır.");
		}
		if (inBag.get("INV_ACC_NO") == null || inBag.get("INV_ACC_NO").toString().trim().equals("")) {
			ExceptionHandler.throwCSException("Validation Error in BP10AU: Yatırımcı hesap numarası bilgisi dolu olmalıdır.");
		}
		if (inBag.get("SHARE_AMOUNT") == null || inBag.get("SHARE_AMOUNT").toString().trim().equals("")) {
			ExceptionHandler.throwCSException("Validation Error in BP10AU: Pay Adeti bilgisi dolu olmalıdır.");
		}
	}
}
