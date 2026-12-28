package tr.com.mkk.ksp.rightusing.presentation.aurora;

import java.math.BigDecimal;
import java.util.Iterator;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.paging.HibernatePage;
import tr.com.mkk.ksp.common.paging.Page;
import tr.com.mkk.ksp.common.paging.PageFactory;
import tr.com.mkk.ksp.common.paging.PagingNavigator;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.SPUtil;
import tr.com.mkk.ksp.rightusing.internal.RightUsingConstants;
import tr.com.mkk.ksp.rightusing.internal.RightUsingUtil;
import tr.com.mkk.ksp.rightusing.orm.RightUsingInfo;
import tr.com.mkk.ksp.rightusing.orm.RuInfoWithPrice;
import tr.com.mkk.ksp.rightusing.orm.RuWpInvestor;

/**
 * Bedelli Karşılıklarını yatıran yatırımcı giriş ve Onay EKRANları ile ilgili işlemler yapılır
 * 
 * @author hpekgoz
 */
public class HK24AU extends AuroraScreenUI {

	/**
	 * Yeni bedelli karşılığını yatıran yatırımcı kayıt işlemini yapar.
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_HK24_CREATE)
 public static CSBag create(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP spIn = new SP();

		try {

			boolean sentSelectedValue = false;
			if (inBag.get("USE_ALL").toString().equals("0")) {
				for (int i = 0; i < inBag.getSize("TABLE"); i++) {
					if ((inBag.get("TABLE", i, "KULLANILACAK_BALANCE").toBigDecimal().compareTo(new BigDecimal("0")) > 0
							&& inBag.get("PURPOSE").toString().equals("1"))
							|| (inBag.get("TABLE", i, "OLD_WP_INV_BALANCE").toBigDecimal().compareTo(new BigDecimal("0")) > 0
									&& inBag.get("PURPOSE").toString().equals("2"))) {
						sentSelectedValue = true;
						break;
					}
				}
				outBag = new CSBag();
				if (!sentSelectedValue)
					ExceptionHandler.throwCSException("Kullanılan bakiye 0'dan büyük olmalıdır!");
			}

			String purpose = "";
			if (inBag.get("PURPOSE").toString().equals("1"))
				purpose = RightUsingConstants.PURPOSE_HK24_NEW;
			else
				purpose = RightUsingConstants.PURPOSE_HK24_UPDATE;

			spIn.put("VERSION", KSPConstants.VERSION);
			try {
				SP spOut = new SP();
				SPUtil.copyCSBagIntoSP(inBag, spOut);
				spIn.putAll(spOut);
				spOut = createMessage(inBag, KSPConstants.HAK_KULLANIM, purpose);

				spIn.putAll(spOut);
			}
			catch (KSPException e1) {
				throw e1;
			}

			SP spOut = new SP();
			spIn.put("ORDER_INDEX", 1);
			SP mbrSp = RightUsingUtil.call_ACCOUNT_GET_MEMBER(spIn.getAsString("SENDER_MEMBER"), "", "");
			String mbrOid = mbrSp.getAsString("MBR_OID");
			String mbrClassCode = mbrSp.getAsString("MBR_CLASS_CODE");
			if (inBag.get("USE_ALL").toString().equals("1")) {
				spIn.put("TODAY", new MKKDateTime(true).toDateString());
				spIn.put("NOW", new MKKDateTime(false).toTimeString());
				spIn.put("MBR_CLASS_CODE", mbrClassCode);
				spIn.put("MBR_OID", mbrOid);
				spIn.setServiceName(MksServiceEnum.MKK_HK_HK24_PROCESS_ALL);

				spIn.put("AUTO_APPROVE", true);

				ServiceExecuter.executeInQueue(spIn, JMSConstants.WEBLOGIC_JMS_RIGHTUSING_QUEUE);

				createSuccessScreenMessage(outBag, spIn.getAsString("MESSAGE_ID"), "İşleminiz " + spIn.getAsString("MESSAGE_ID")
						+ " mesaj numarası ile sistemimize kaydedilmiştir.\nSonuçları RP048 Hak Kullanım İşlem Raporu ve RP169 Hata Almış Bedelli Hak Kullanım Raporundan takip edilmelidir.");
				return outBag;
			}

			SP newSp = new SP();
			newSp.put("IN_SP", spIn);
			boolean giristeHataOldu = false;
			StringBuilder screenMessage = new StringBuilder();
			for (int i = 0; i < inBag.getSize("TABLE"); i++) {
				if ((inBag.get("TABLE", i, "KULLANILACAK_BALANCE").toBigDecimal().compareTo(new BigDecimal("0")) > 0
						&& inBag.get("PURPOSE").toString().equals("1"))) {
					spIn.put("ACC_NO", spIn.getAsString("ACC_NO"));
					spIn.put("SUB_ACC_ID", spIn.getAsString("TABLE", i, "SUB_ACCOUNT"));
					spIn.put("COMMENT", spIn.getAsString("TABLE", i, "COMMENT"));
					spIn.put("ADD_DEF", spIn.getAsString("TABLE", i, "ADD_DEF_CODE"));
					spIn.put("BALANCE", spIn.getAsString("TABLE", i, "KULLANILACAK_BALANCE"));
					spIn.put("ORDER_INDEX", i + 1);
					if (spIn.getAsString("TABLE", i, "SUB_ACCOUNT").equals(KSPConstants.HACZ))
						spIn.put("HC_LIST_OID", spIn.getAsString("TABLE", i, "HC_LIST_OID"));

					if (spIn.getAsString("TABLE", i, "SUB_ACCOUNT").equals(KSPConstants.REHIN_ALINAN_KIYMETLER)
							|| spIn.getAsString("TABLE", i, "SUB_ACCOUNT").equals(KSPConstants.REHIN_VERILEN_KIYMETLER))
						spIn.put("PL_LIST_OID", spIn.getAsString("TABLE", i, "PL_LIST_OID"));
					spIn.setServiceName(MksServiceEnum.MKK_HK_24_PROCESS_NEW);
					newSp.put("AUTO_APPROVE", true);
					try {
						spOut = ServiceExecuter.executeInNewTx(spIn);
						int index = newSp.getSize("REFERENCES");
						newSp.put("REFERENCES", index, "REF_NO", spOut.getAsString("REF_NO"));
						newSp.put("REFERENCES", index, "ORDER_INDEX", spOut.getAsString("ORDER_INDEX"));
					}
					catch (Exception e) {
						screenMessage.append(String.valueOf(i + 1)
								+ ". satırda hata hata alındı. Hata:"
								+ e.getLocalizedMessage() + "\n");
						giristeHataOldu = true;
					}

				}
				else if (inBag.get("TABLE", i, "OLD_WP_INV_BALANCE").toBigDecimal().compareTo(new BigDecimal("0")) > 0
						&& inBag.get("PURPOSE").toString().equals("2")) {
					spIn.put("REF_NO", inBag.get("REF_NO").toString());
					spIn.put("ACC_NO", spIn.getAsString("ACC_NO"));
					spIn.put("SUB_ACC_ID", spIn.getAsString("TABLE", i, "SUB_ACCOUNT"));
					spIn.put("COMMENT", spIn.getAsString("TABLE", i, "COMMENT"));
					spIn.put("ADD_DEF", spIn.getAsString("TABLE", i, "ADD_DEF_CODE"));
					spIn.put("BALANCE", spIn.getAsString("TABLE", i, "OLD_WP_INV_BALANCE"));
					spIn.put("ORDER_INDEX", i + 1);

					if (spIn.getAsString("TABLE", i, "SUB_ACCOUNT").equals(KSPConstants.HACZ))
						spIn.put("HC_LIST_OID", spIn.getAsString("TABLE", i, "HC_LIST_OID"));

					if (spIn.getAsString("TABLE", i, "SUB_ACCOUNT").equals(KSPConstants.REHIN_ALINAN_KIYMETLER)
							|| spIn.getAsString("TABLE", i, "SUB_ACCOUNT").equals(KSPConstants.REHIN_VERILEN_KIYMETLER))
						spIn.put("PL_LIST_OID", spIn.getAsString("TABLE", i, "PL_LIST_OID"));

					spIn.setServiceName(MksServiceEnum.MKK_HK_24_PROCESS_UPDATE);
					newSp.put("AUTO_APPROVE", true);
					spOut = ServiceExecuter.executeInNewTx(spIn);
				}
			}

			if (newSp.getSize("REFERENCES") != 0) {
				SP onaySP = new SP();
				onaySP.putAll(newSp.get("IN_SP").toSP());
				try {
					SP privilage = askForPrivilage(inBag, spIn.getAsString("TYPE"), RightUsingConstants.PURPOSE_HK24_APPROVE, false);

					if (privilage.existsKey("AUTH_ID_OID")) {
						for (int j = 0; j < newSp.getSize("REFERENCES"); j++) {
							onaySP.put("REF_NO", newSp.getAsString("REFERENCES", j, "REF_NO"));
							onaySP.put("ORDER_INDEX", newSp.getAsString("REFERENCES", j, "ORDER_INDEX"));
							onaySP.put("AUTO_APPROVE", true);
							onaySP.setServiceName(CacheUtil.getGeneralParamByKeyCode("HK2428_ONAY_TIP", "1").getKeyValue().equals("1") ? MksServiceEnum.MKK_HK_HK24_PROCESS_APPROVE_ALL
									: MksServiceEnum.SERVICE_HK_24_PROCESS_APPROVE_FOR_BATCH);
							ServiceExecuter.execute(onaySP);
						}
					}
				}
				catch (KSPException ex) {
					ExceptionHandler.throwException(ex);
				}

				StringBuilder refNos = new StringBuilder();
				for (int i = 0; i < newSp.getSize("REFERENCES"); i++) {
					refNos.append(newSp.getAsString("REFERENCES", i, "REF_NO"));
					refNos.append(", ");
				}

				if (refNos.length() != 0) {

					createSuccessScreenMessage(outBag, spIn.getAsString("MESSAGE_ID"), screenMessage.toString() + "İşleminiz " + spIn.getAsString("MESSAGE_ID") + " mesaj numarası ve "
							+ refNos.substring(0, refNos.length() - 2) + " "
							+ (newSp.getSize("REFERENCES") == 1 ? "referansı"
									: "referansları")
							+ " ile sistemimize kaydedilmiştir.\nSonuçları RP048 Hak Kullanım İşlem Raporu ve RP169 Hata Almış Bedelli Hak Kullanım Raporundan takip edilmelidir.");
				}
				else {

					createSuccessScreenMessage(outBag, spIn.getAsString("MESSAGE_ID"), "İşleminiz " + screenMessage.toString()
							+ spIn.getAsString(
									"MESSAGE_ID")
							+ " mesaj numarası ile sistemimize kaydedilmiştir.\nSonuçları RP048 Hak Kullanım İşlem Raporu ve RP169 Hata Almış Bedelli Hak Kullanım Raporundan takip edilmelidir.");
				}

				return outBag;
			}

			if (spOut.existsKey("REF_NO")) {

				createSuccessScreenMessage(outBag, spIn.getAsString("MESSAGE_ID"), "İşleminiz " + spOut.getAsString("REF_NO") + " Hak Kullanım referans numarası ve "
						+ spIn.getAsString(
								"MESSAGE_ID")
						+ " mesaj numarası ile sistemimize kaydedilmiştir.\nSonuçları RP048 Hak Kullanım İşlem Raporu ve RP169 Hata Almış Bedelli Hak Kullanım Raporundan takip edilmelidir.");
			}
			else if (giristeHataOldu) {
				ExceptionHandler.throwCSException(screenMessage.toString());
			}

		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * Onay ekranındaki tablonun doldurulması için gerekli bilgileri döner.
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_HK24_LIST_RU, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_HK24_LIST_RU)
 public static CSBag listRU(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Session session = null;
		try {
			String opType = inBag.get("OP_TYPE").toString();
			int pageNumber = inBag.get("PAGE_NUMBER").toInteger();
			int pageCount = inBag.get("PAGE_COUNT").toInteger();
			String akMbrId = inBag.get("AK_MBR_ID").toString();
			String akMbrIdOid = "";
			if (!akMbrId.equals("")) {
				akMbrIdOid = null;
				SP akMbrIdOidSP = RightUsingUtil.call_ACCOUNT_GET_MEMBER(akMbrId, "", "");
				if (akMbrIdOidSP.existsKey("MBR_OID"))
					akMbrIdOid = akMbrIdOidSP.getAsString("MBR_OID");
			}

			String isinMicOid;
			if (inBag.existsBagKey("ISIN") && inBag.existsBagKey("MIC") && !inBag.get("ISIN").toString().equals("")
					&& !inBag.get("MIC").toString().equals(""))
				isinMicOid = RightUsingUtil.getIsinMicOid(inBag.get("ISIN").toString(), inBag.get("MIC").toString());
			else
				isinMicOid = "";

			String addDefCodeOid;
			if (inBag.existsBagKey("ADD_DEF_CODE") && !inBag.get("ADD_DEF_CODE").toString().equals(""))
				addDefCodeOid = RightUsingUtil.getAddDefOid(inBag.get("ADD_DEF_CODE").toString());
			else
				addDefCodeOid = "";

			String opStat;
			if (inBag.existsBagKey("OP_STAT") && !inBag.get("OP_STAT").toString().equals("") && !inBag.get("OP_STAT").toString().equals("ALL"))
				opStat = inBag.get("OP_STAT").toString();
			else
				opStat = RightUsingConstants.GIRIS;

			if (inBag.existsBagKey("OP_STAT") && (inBag.get("OP_STAT").toString().equals("") || inBag.get("OP_STAT").toString().equals("ALL")))
				opStat = "";

			String accNo1 = "";
			if (inBag.existsBagKey("ACC_NO1") && !inBag.get("ACC_NO1").toString().equals(""))
				accNo1 = inBag.get("ACC_NO1").toString();

			String accNo2 = "";
			if (inBag.existsBagKey("ACC_NO2") && !inBag.get("ACC_NO2").toString().equals(""))
				accNo2 = inBag.get("ACC_NO2").toString();

			String queryStr = "";
			if (!accNo1.equals("") || !accNo2.equals(""))
				queryStr = "select ruWPInv,ruInfo,ruWP " +
						" from RuWpInvestor ruWPInv, RightUsingInfo ruInfo, RuInfoWithPrice ruWP, AccsInMbr aim" +
						" where ruWPInv.ruRefOid=ruInfo.objid and" +
						" aim.account.objid = ruWPInv.accIdOid and" +
						" ruInfo.objid=ruWP.ruRefOid and" +
						" ruWP.ruRuchanIsinMicOid like :isinMicOid and ruWPInv.mbrIdOid = :akMbrIdOid and " +
						" ruWPInv.addDefCodeOid like :addDefCodeOid and ruWPInv.opStat like :opStat " +
						" and to_char(ruWP.ruLastDate, 'YYYYMMDD') >= :today" +
						" and aim.mbrAccNo between nvl(:accNo1, ' ') and nvl(:accNo2, 'ZZZZZZZZZZ')" +
						" and ruWPInv.processType = :processType " +
						" order by to_number(ruWPInv.refNo) asc";
			else
				queryStr = "select ruWPInv,ruInfo,ruWP " +
						" from RuWpInvestor ruWPInv, RightUsingInfo ruInfo, RuInfoWithPrice ruWP" +
						" where ruWPInv.ruRefOid=ruInfo.objid and" +
						" ruInfo.objid=ruWP.ruRefOid and" +
						" ruWP.ruRuchanIsinMicOid like :isinMicOid and ruWPInv.mbrIdOid = :akMbrIdOid and " +
						" ruWPInv.addDefCodeOid like :addDefCodeOid and ruWPInv.opStat like :opStat " +
						" and to_char(ruWP.ruLastDate, 'YYYYMMDD') >= :today " +
						" and ruWPInv.processType = :processType " +
						" order by to_number(ruWPInv.refNo) asc";

			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery(queryStr);

			query.setParameter("isinMicOid", isinMicOid.equals("") ? "%" : isinMicOid);
			query.setParameter("akMbrIdOid", akMbrIdOid);
			query.setParameter("addDefCodeOid", addDefCodeOid.equals("") ? "%" : addDefCodeOid);
			query.setParameter("opStat", opStat.equals("") ? "%" : opStat);
			query.setParameter("today", new MKKDateTime(true).toDateString());
			query.setParameter("processType", RightUsingConstants.processTypeHK24);

			if (!accNo1.equals("") || !accNo2.equals("")) {
				query.setParameter("accNo1", accNo1);
				query.setParameter("accNo2", accNo2);
			}
			if (PagingNavigator.FIRST.toString().equals(opType))
				pageNumber = 1;
			else if (PagingNavigator.NEXT.toString().equals(opType) && pageNumber < pageCount)
				pageNumber = pageNumber + 1;
			else if (PagingNavigator.PREV.toString().equals(opType) && 1 != pageNumber)
				pageNumber = pageNumber - 1;
			else if (PagingNavigator.LAST.toString().equals(opType))
				pageNumber = pageCount;
			outBag.put("PAGE_NUMBER", pageNumber);
			Page page = PageFactory.getFactory(PageFactory.FACTORY_TYPE_HIBERNATE).createPage(query, pageNumber, RightUsingConstants.PAGE_SIZE);
			if (RightUsingConstants.firstPage.equals(opType)) {
				int totalPages = ((HibernatePage) page).getPageCount();
				if (totalPages == 0)
					pageCount = 1;
				if (totalPages > 0)
					pageCount = totalPages;
			}

			outBag.put("PAGE_COUNT", pageCount);
			List<Object[]> list = page.getContent();
			Object[] row;
			for (int i = 0; i < list.size(); i++) {
				row = list.get(i);
				if (row != null) {
					RuWpInvestor ruwInv = (RuWpInvestor) row[0];
					RuInfoWithPrice ruwPrice = (RuInfoWithPrice) row[2];

					BigDecimal yatirilmasiGerekenTl = ruwInv.getBalance()
							.multiply(ruwPrice.getRuRatio().divide(new BigDecimal(100), 12, BigDecimal.ROUND_DOWN))
							.setScale(3, BigDecimal.ROUND_DOWN);
					yatirilmasiGerekenTl = yatirilmasiGerekenTl.multiply(ruwPrice.getRuPrice());
					yatirilmasiGerekenTl = yatirilmasiGerekenTl.setScale(2, BigDecimal.ROUND_UP);

					SP accSp = RightUsingUtil.getAccountFromOid(ruwInv.getAccIdOid());
					String mbrId = accSp.getAsString("MEMBER_ID");

					outBag.put("TABLE", (pageNumber - 1) * RightUsingConstants.PAGE_SIZE + i, "REF_NO", ruwInv.getRefNo());
					outBag.put("TABLE", (pageNumber - 1) * RightUsingConstants.PAGE_SIZE + i, "BALANCE", ruwInv.getBalance().toString());
					outBag.put("TABLE", (pageNumber - 1) * RightUsingConstants.PAGE_SIZE + i, "EXPLANATION", ruwInv.getExplanation());
					outBag.put("TABLE", (pageNumber - 1) * RightUsingConstants.PAGE_SIZE + i, "KULLANIM_BEDELI", ruwPrice.getRuPrice().toString());
					SP tmpSP = RightUsingUtil.getIsinMicFromOid(ruwPrice.getRuRuchanIsinMicOid());
					outBag.put("TABLE", (pageNumber - 1) * RightUsingConstants.PAGE_SIZE + i, "MIC", tmpSP.getAsString("MIC"));
					outBag.put("TABLE", (pageNumber - 1) * RightUsingConstants.PAGE_SIZE + i, "ISIN", tmpSP.getAsString("ISIN"));
					outBag.put("TABLE", (pageNumber - 1) * RightUsingConstants.PAGE_SIZE + i, "ADD_DEF",
							RightUsingUtil.getAddDefCode(ruwInv.getAddDefCodeOid()));
					outBag.put("TABLE", (pageNumber - 1) * RightUsingConstants.PAGE_SIZE + i, "BEDELLI_RATIO", ruwPrice.getRuRatio().toString());
					outBag.put("TABLE", (pageNumber - 1) * RightUsingConstants.PAGE_SIZE + i, "OPSTAT", ruwInv.getOpStat());
					outBag.put("TABLE", (pageNumber - 1) * RightUsingConstants.PAGE_SIZE + i, "MBR_ID", mbrId);
					outBag.put("TABLE", (pageNumber - 1) * RightUsingConstants.PAGE_SIZE + i, "ACC_NO",
							RightUsingUtil.getAccountNoFromOid(ruwInv.getAccIdOid()));
					outBag.put("TABLE", (pageNumber - 1) * RightUsingConstants.PAGE_SIZE + i, "SUB_ACC_ID",
							RightUsingUtil.getSubAccountFromOid(ruwInv.getSubAccOid()));
					outBag.put("TABLE", (pageNumber - 1) * RightUsingConstants.PAGE_SIZE + i, "BEDELLI_LUD", ruwPrice.getRuLastDate());
					outBag.put("TABLE", (pageNumber - 1) * RightUsingConstants.PAGE_SIZE + i, "EXP", ruwInv.getExplanation());
					outBag.put("TABLE", (pageNumber - 1) * RightUsingConstants.PAGE_SIZE + i, "CASH_AMOUNT", yatirilmasiGerekenTl.toString());
					outBag.put("TABLE", (pageNumber - 1) * RightUsingConstants.PAGE_SIZE + i, "VERILEN_KIYMET_ADEDI",
							ruwInv.getBalance().multiply(ruwPrice.getRuRatio().divide(new BigDecimal(100), 12, BigDecimal.ROUND_DOWN))
									.setScale(3, BigDecimal.ROUND_DOWN).toString());
					outBag.put("TABLE", (pageNumber - 1) * RightUsingConstants.PAGE_SIZE + i, "RU_INFO_OID", ruwInv.getRuRefOid());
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
	 * Onay ekranındaki Onay ve İptal İşlemlerini yapar.
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_HK24_RU_APPROVE_OR_CANCEL)
 public static CSBag approveOrCancelSelected(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP spIn = new SP();

		try {

			String purpose = "";
			if (inBag.get("PROCESS_TYPE").toString().equals("1"))
				purpose = RightUsingConstants.PURPOSE_HK24_APPROVE;
			else
				purpose = RightUsingConstants.PURPOSE_HK24_CANCEL;

			spIn.put("VERSION", KSPConstants.VERSION);

			SP spOut = createMessage(inBag, KSPConstants.HAK_KULLANIM, purpose);

			spIn.putAll(spOut);
			int count = inBag.getSize("TABLE");
			int tableIndex = 0;

			RuWpInvestor ruWpInvestor;
			for (int i = 0; i < count; i++) {
				if (inBag.get("TABLE", i, "IS_SELECTED").toString().equals("1")) {

					ruWpInvestor = getRuWpInvestor(inBag.get("TABLE", i, "REF_NO").toString());

					if (ruWpInvestor == null || !ruWpInvestor.getOpStat().equals(RightUsingConstants.GIRIS))
						throw new KSPException(ErrorConstants.TM145_errorCode,
								"Bedelli Karşılıklarını Yatıran Yatırımcı Referans numarasına ait kaydın durum kodu= 'GR' olmalıdır");
				}
			}

			for (int i = 0; i < count; i++) {
				if (inBag.get("TABLE", i, "IS_SELECTED").toString().equals("1")) {
					tableIndex++;
					spIn.put("ORDER_INDEX", tableIndex);
					spIn.put("REF_NO", inBag.get("TABLE", i, "REF_NO").toString());
					spIn.put("RU_INFO_OID", inBag.get("TABLE", i, "RU_INFO_OID").toString());
					int orderIndex = spIn.getSize("REFERENCE_ALL");
					spIn.put("REFERENCE_ALL", orderIndex, "REF_NO", inBag.get("TABLE", i, "REF_NO").toString());
					spIn.put("REFERENCE_ALL", orderIndex, "ORDER_INDEX", i + 1);
					spIn.put("REFERENCE_ALL", orderIndex, "CSV_ROW", (i + 1) + "," + inBag.get("TABLE", i, "ACC_NO") + ","
							+ inBag.get("TABLE", i, "SUB_ACC_ID") + "," + inBag.get("TABLE", i, "ADD_DEF") + ","
							+ inBag.get("TABLE", i, "BALANCE") + "," + inBag.get("TABLE", i, "EXP"));
				}
			}

			if (tableIndex == 0)
				ExceptionHandler.throwCSException("Onaylamak veya iptal etmek için kayıt seçiniz.");
			spIn.put("RU_INFO_CHECK", false);
			spIn.put("KANAL", KSPConstants.FOP_MSG_CHANNEL_SCREEN);
			spIn.put("WP_INVS_STATUS", RightUsingConstants.INQUEUE);
			spIn.setServiceName(MksServiceEnum.SERVICE_HK_24_MULTI_UPDATE_WP_INVS_STATUS);
			ServiceExecuter.executeInNewTx(spIn);

			spIn.setServiceName(MksServiceEnum.MKK_HK_24_PROCESS_APPROVE_RECORDS);
			ServiceExecuter.executeInQueue(spIn, JMSConstants.WEBLOGIC_JMS_RIGHTUSING_QUEUE);

			createSuccessScreenMessage(outBag, spIn.getAsString("MESSAGE_ID"));
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	/**
	 * Giriş Ekranına değişiklik için kayıt geldiği zaman daha önceden girilmiş olan bilgileri döner.
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_HK24_LIST_ONE_HK, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_HK24_LIST_ONE_HK)
 public static CSBag listOneHK(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Session session = null;
		try {
			if (inBag.get("REF_NO").toString().equals("") || inBag.get("REF_NO") == null)
				return outBag;

			String refNo = inBag.get("REF_NO").toString();
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery(
					"select ruWP, ruInfo, ruWPInv from RuInfoWithPrice ruWP, RightUsingInfo ruInfo, RuWpInvestor ruWPInv where ruInfo.objid=ruWP.ruRefOid and ruWPInv.ruRefOid=ruInfo.objid and ruWPInv.refNo=:refNo");
			query.setParameter("refNo", refNo);

			List list = query.list();

			if (list.size() != 0) {
				Object[] row = (Object[]) list.get(0);
				if (row != null) {
					RuInfoWithPrice ruWP = (RuInfoWithPrice) row[0];
					RightUsingInfo ruInfo = (RightUsingInfo) row[1];
					RuWpInvestor ruWPInv = (RuWpInvestor) row[2];

					SP accSp = RightUsingUtil.getAccountFromOid(ruWPInv.getAccIdOid());
					String mbrId = accSp.getAsString("MEMBER_ID");

					outBag.put("HAK_KULLANIM_TARIHI", ruInfo.getCapIncDate());
					outBag.put("ISLEM_TARIHI", ruInfo.getTransDate());
					outBag.put("SON_KULLANIM_TARIHI", ruWP.getRuLastDate());
					outBag.put("SON_KULLANIM_SAATI", ruWP.getRuLastTime());
					outBag.put("BEDELLI_ORANI", ruWP.getRuRatio().toString());
					outBag.put("KULLANIM_BEDELI", ruWP.getRuPrice().toString());
					outBag.put("VERILEN_KIYMET_ISIN", RightUsingUtil.getIsinMicFromOid(ruWP.getRuIsinMicOid()).getAsString("ISIN"));
					outBag.put("BEDELLI_ISIN", RightUsingUtil.getIsinMicFromOid(ruWP.getRuIsinMicOid()).getAsString("ISIN"));
					outBag.put("BEDELLI_ADD_DEF", RightUsingUtil.getAddDefCode(ruInfo.getAddDefOid()));
					outBag.put("HAK_KULLANIM_REF_NO", ruInfo.getRefNo());
					outBag.put("REF_NO", inBag.get("REF_NO").toString());
					outBag.put("MEMBER_ID", mbrId);

					outBag.put("VERILEN_MIC", RightUsingUtil.getIsinMicFromOid(ruWP.getRuIsinMicOid()).getAsString("MIC"));
					outBag.put("VERILEN_ISIN_TITLE",
							RightUsingUtil.getIsinDescription(RightUsingUtil.getIsinMicFromOid(ruWP.getRuIsinMicOid()).getAsString("ISIN_OID")));
					outBag.put("MIC", RightUsingUtil.getIsinMicFromOid(ruInfo.getIsinMicOid()).getAsString("MIC"));
					outBag.put("ISIN_TITLE",
							RightUsingUtil.getIsinDescription(RightUsingUtil.getIsinMicFromOid(ruInfo.getIsinMicOid()).getAsString("ISIN_OID")));
					outBag.put("RUCHAN_ISIN", RightUsingUtil.getIsinMicFromOid(ruWP.getRuRuchanIsinMicOid()).getAsString("ISIN"));
					outBag.put("RUCHAN_MIC", RightUsingUtil.getIsinMicFromOid(ruWP.getRuRuchanIsinMicOid()).getAsString("MIC"));
					outBag.put("RUCHAN_ISIN_TITLE", RightUsingUtil
							.getIsinDescription(RightUsingUtil.getIsinMicFromOid(ruWP.getRuRuchanIsinMicOid()).getAsString("ISIN_OID")));
					outBag.put("ACC_NO", RightUsingUtil.getAccountNoFromOid(ruWPInv.getAccIdOid()));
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

	@AuroraService(serviceName = AuroraServiceEnum.MKK_HK_HK24_CALCULATE_BALANCE, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_HK_HK24_CALCULATE_BALANCE)
 public static CSBag calculateBalance(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Session session = null;
		Iterator balIter = null;
		String mbrId = CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString();

		if (inBag.get("HAK_KULLANDIRIM_REF_NO").toString().equals(""))
			return new CSBag();

		try {
			session = HibernateUtil.getSession();

			Query<?> query = session.createQuery("select ruwp.ruRuchanIsinMicOid from RightUsingInfo ruinfo, RuInfoWithPrice ruwp " +
					"where ruinfo.objid=ruwp.ruRefOid and ruinfo.refNo=:refNo");
			query.setParameter("refNo", inBag.get("HAK_KULLANDIRIM_REF_NO").toString());
			List list = query.list();

			String isinMicOid = "";
			if (list.size() > 0)
				isinMicOid = list.get(0).toString();

			Query balQuery = session
					.createQuery("select bal.balance, sacc.subAccCode "
							+ "from AccsInMbr aim, Balance bal, "
							+ "SubAccount sacc "
							+ "where bal.isLast = 'E' "
							+ "and bal.balance >0 "
							+ "and aim.account.objid=bal.accountOid "
							+ "and aim.memberByMbrIdOid.mbrId=:mbrId "
							+ "and bal.isinMicOid = :isinMicOid "
							+ "and sacc.objid = bal.subAccountOid");

			balQuery.setParameter("mbrId", mbrId);
			balQuery.setParameter("isinMicOid", isinMicOid);
			balIter = balQuery.iterate();

			BigDecimal totalRBalance = new BigDecimal("0");
			BigDecimal totalTl = new BigDecimal("0");
			BigDecimal totalBalance = new BigDecimal("0");

			for (balIter = balQuery.iterate(); balIter.hasNext();) {
				Object[] row = (Object[]) balIter.next();
				BigDecimal balance = new BigDecimal(row[0].toString());
				String subAccCode = row[1].toString();

				if (!subAccCode.equals(KSPConstants.HACZ) &&
						!subAccCode.equals(KSPConstants.REHIN_ALINAN_KIYMETLER) &&
						!subAccCode.equals(KSPConstants.REHIN_VERILEN_KIYMETLER)) {
					if (balance.compareTo(new BigDecimal("0")) <= 0)
						continue;

					totalRBalance = totalRBalance.add(balance);

					BigDecimal yatirilmasiGerekenTl = balance
							.multiply(inBag.get("WP_RATIO").toBigDecimal().divide(new BigDecimal(100), 6, BigDecimal.ROUND_HALF_UP))
							.multiply(inBag.get("WP_PRICE").toBigDecimal());
					yatirilmasiGerekenTl = yatirilmasiGerekenTl.setScale(2, BigDecimal.ROUND_UP);

					totalTl = totalTl.add(yatirilmasiGerekenTl);

					BigDecimal kiymetAdedi = balance
							.multiply(inBag.get("WP_RATIO").toBigDecimal().divide(new BigDecimal(100), 12, BigDecimal.ROUND_DOWN));
					kiymetAdedi = kiymetAdedi.setScale(3, BigDecimal.ROUND_DOWN);

					totalBalance = totalBalance.add(kiymetAdedi);
				}
			}

			String mbrOid = null;
			SP mbrOidSP = RightUsingUtil.call_ACCOUNT_GET_MEMBER(mbrId, "", "");
			if (mbrOidSP.existsKey("MBR_OID"))
				mbrOid = mbrOidSP.getAsString("MBR_OID");

			SP distSp = new SP();
			distSp.setServiceName(MksServiceEnum.MKK_FIND_DISTLIST_BY_MBR_ISIN);
			distSp.put("MKK_HC_MBR_OID", mbrOid);
			distSp.put("MKK_HC_ISIN_MIC_OID", isinMicOid);
			distSp = ServiceExecuter.execute(distSp);

			for (int i = 0; i < distSp.getSize("LIST"); i++) {
				if (distSp.get("LIST", i, "BALANCE").toBigDecimal().compareTo(new BigDecimal("0")) <= 0)
					continue;

				BigDecimal balance = distSp.get("LIST", i, "BALANCE").toBigDecimal();
				totalRBalance = totalRBalance.add(balance);

				BigDecimal yatirilmasiGerekenTl = balance
						.multiply(inBag.get("WP_RATIO").toBigDecimal().divide(new BigDecimal(100), 6, BigDecimal.ROUND_HALF_UP))
						.multiply(inBag.get("WP_PRICE").toBigDecimal());
				yatirilmasiGerekenTl = yatirilmasiGerekenTl.setScale(2, BigDecimal.ROUND_UP);

				totalTl = totalTl.add(yatirilmasiGerekenTl);

				BigDecimal kiymetAdedi = balance
						.multiply(inBag.get("WP_RATIO").toBigDecimal().divide(new BigDecimal(100), 12, BigDecimal.ROUND_DOWN));
				kiymetAdedi = kiymetAdedi.setScale(3, BigDecimal.ROUND_DOWN);

				totalBalance = totalBalance.add(kiymetAdedi);
			}

			SP plSp = new SP();
			plSp.setServiceName(MksServiceEnum.MKK_GET_PLBALANCE_BY_ISIN_MBR);
			plSp.put("RCV_MBR_OID", mbrOid);
			plSp.put("ISIN_MIC_OID", isinMicOid);
			plSp = ServiceExecuter.execute(plSp);

			for (int i = 0; i < plSp.getSize("BALANCE"); i++) {
				if (plSp.get("BALANCE", i, "BALANCE").toBigDecimal().compareTo(new BigDecimal("0")) <= 0)
					continue;

				BigDecimal balance = plSp.get("BALANCE", i, "BALANCE").toBigDecimal();
				totalRBalance = totalRBalance.add(balance);

				BigDecimal yatirilmasiGerekenTl = balance
						.multiply(inBag.get("WP_RATIO").toBigDecimal().divide(new BigDecimal(100), 6, BigDecimal.ROUND_HALF_UP))
						.multiply(inBag.get("WP_PRICE").toBigDecimal());
				yatirilmasiGerekenTl = yatirilmasiGerekenTl.setScale(2, BigDecimal.ROUND_UP);

				totalTl = totalTl.add(yatirilmasiGerekenTl);

				BigDecimal kiymetAdedi = balance
						.multiply(inBag.get("WP_RATIO").toBigDecimal().divide(new BigDecimal(100), 12, BigDecimal.ROUND_DOWN));
				kiymetAdedi = kiymetAdedi.setScale(3, BigDecimal.ROUND_DOWN);

				totalBalance = totalBalance.add(kiymetAdedi);

			}

			SP mbrSp = RightUsingUtil.call_ACCOUNT_GET_MEMBER(mbrId, "", "");
			String mbrIdOid = mbrSp.getAsString("MBR_OID");
			BigDecimal cashBalance = RightUsingUtil.getBankAccBalance(mbrIdOid,
					RightUsingUtil.getCurrencyOid(RightUsingConstants.defaultCurrency4HK24));

			outBag.put("NAKIT_BAKIYE", cashBalance.toString());
			outBag.put("TOTAL_R_BALANCE", totalRBalance.toString());
			outBag.put("TOTAL_BALANCE", totalBalance.toString());
			outBag.put("TOTAL_TL_AMOUNT", totalTl.toString());

		}
		catch (Exception e) {
			handleException(e);
		}
		finally {

		}

		return outBag;
	}

	@SuppressWarnings("unchecked")
	private static RuWpInvestor getRuWpInvestor(String refNo) throws KSPException {
		Iterator<RuWpInvestor> it = null;
		try {
			Query<RuWpInvestor> query = HibernateUtil.getSession().createQuery("select r from RuWpInvestor r where r.refNo=:refNo");
			query.setParameter("refNo", refNo);
			it = query.iterate();
			if (it.hasNext())
				return it.next();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);
		}

		return null;
	}
}