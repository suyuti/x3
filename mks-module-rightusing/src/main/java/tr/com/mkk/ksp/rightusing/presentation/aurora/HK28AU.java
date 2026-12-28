package tr.com.mkk.ksp.rightusing.presentation.aurora;

import java.math.BigDecimal;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.orm.AccsInMbr;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.SPUtil;
import tr.com.mkk.ksp.rightusing.HK28;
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
public class HK28AU extends AuroraScreenUI {

	private static int maxResultCount = 1000;

	/**
	 * Yeni bedelli karşılığını yatıran yatırımcı kayıt işlemini yapar.
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_HK_HK28_CREATE)
 public static CSBag create(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP spSendParams = new SP();

		SP spOut = new SP();

		String refNos = "";
		try {

			SPUtil.copyCSBagIntoSP(inBag, spOut);
			String purpose = "";

			if (inBag.get("PURPOSE").toString().equals("1"))
				purpose = RightUsingConstants.PURPOSE_HK28_NEW;
			else
				purpose = RightUsingConstants.PURPOSE_HK28_UPDATE;

			spOut = createMessage(inBag, KSPConstants.HAK_KULLANIM, purpose);

			spSendParams.putAll(spOut);

			int refNoCount = 0;
			for (int i = 0; i < inBag.getSize("TABLE"); i++) {
				if (purpose.equals(RightUsingConstants.PURPOSE_HK28_NEW)) {
					if (inBag.get("TABLE", i, "KULLANILACAK_BALANCE").toBigDecimal().compareTo(new BigDecimal("0")) == 0)
						continue;

					if (inBag.get("TABLE", i, "KULLANILACAK_BALANCE").toBigDecimal().compareTo(new BigDecimal("0")) < 0)
						ExceptionHandler.throwCSException("Kullanılacak miktar 0'dan büyük olmalıdır.");

					spSendParams.put("HK_REF_NO", inBag.get("HK_REF_NO").toString());
					spSendParams.put("MBR_ID", inBag.get("MBR_ID").toString());
					spSendParams.put("MIC", inBag.get("MIC").toString());
					spSendParams.put("RUCHAN_ISIN", inBag.get("RUCHAN_ISIN").toString());
					spSendParams.put("SERMAYE_AVANSI", inBag.get("SERMAYE_AVANSI").toString());
					spSendParams.put("ACC_NO", inBag.get("ACC_NO").toString());
					spSendParams.put("SUB_ACC_CODE", inBag.get("TABLE", i, "SUB_ACCOUNT").toString());
					spSendParams.put("ADD_DEF_CODE", inBag.get("TABLE", i, "ADD_DEF_CODE").toString());
					spSendParams.put("AMOUNT", inBag.get("TABLE", i, "KULLANILACAK_BALANCE").toString());
					spSendParams.put("COMMENT", inBag.get("TABLE", i, "COMMENT").toString());

					if (!inBag.get("TABLE", i, "PL_LIST_OID").toString().equals(""))
						spSendParams.put("PL_LIST_OID", inBag.get("TABLE", i, "PL_LIST_OID").toString());

					if (!inBag.get("TABLE", i, "HC_LIST_OID").toString().equals(""))
						spSendParams.put("HC_LIST_OID", inBag.get("TABLE", i, "HC_LIST_OID").toString());

					SP outSp = HK28.processOrderNew(spSendParams);
					refNos += outSp.getAsString("REF_NO");
					refNos += ",";
					refNoCount++;
				}
				else {
					if (inBag.get("TABLE", i, "OLD_WP_INV_BALANCE").toBigDecimal().compareTo(new BigDecimal("0")) == 0)
						continue;

					if (inBag.get("TABLE", i, "OLD_WP_INV_BALANCE").toBigDecimal().compareTo(new BigDecimal("0")) < 0)
						ExceptionHandler.throwCSException("Kullanılacak miktar 0'dan büyük olmalıdır.");

					spSendParams.put("WP_INV_REFNO", inBag.get("REF_NO").toString());
					spSendParams.put("MBR_ID", inBag.get("MBR_ID").toString());
					spSendParams.put("ACC_NO", inBag.get("ACC_NO").toString());
					spSendParams.put("SUB_ACC_CODE", inBag.get("TABLE", i, "SUB_ACCOUNT").toString());
					spSendParams.put("RUCHAN_ISIN", inBag.get("RUCHAN_ISIN").toString());
					spSendParams.put("SERMAYE_AVANSI", inBag.get("SERMAYE_AVANSI").toString());
					spSendParams.put("ADD_DEF_CODE", inBag.get("TABLE", i, "ADD_DEF_CODE").toString());
					spSendParams.put("AMOUNT", inBag.get("TABLE", i, "OLD_WP_INV_BALANCE").toString());
					spSendParams.put("COMMENT", inBag.get("TABLE", i, "COMMENT").toString());
					spSendParams.put("MIC", inBag.get("MIC").toString());

					if (!inBag.get("TABLE", i, "PL_LIST_OID").toString().equals(""))
						spSendParams.put("PL_LIST_OID", inBag.get("TABLE", i, "PL_LIST_OID").toString());

					if (!inBag.get("TABLE", i, "HC_LIST_OID").toString().equals(""))
						spSendParams.put("HC_LIST_OID", inBag.get("TABLE", i, "HC_LIST_OID").toString());

					HK28.processOrderUpdate(spSendParams);
				}
			}

			if (refNoCount != 0) {

				createSuccessScreenMessage(outBag, spOut.getAsString("MESSAGE_ID"),
						"İşleminiz " + spOut.getAsString("MESSAGE_ID") + " mesaj numarası ve " + refNos.substring(0, refNos.length() - 1) + " "
								+ (refNoCount == 1 ? "referansı"
										: "referansları")
								+ " ile sistemimize kaydedilmiştir.\nSonuçları RP048 Hak Kullanım İşlem Raporu ve RP169 Hata Almış Bedelli Hak Kullanım Raporundan takip edilmelidir.");
			}
			else {

				createSuccessScreenMessage(outBag, spOut.getAsString("MESSAGE_ID"), "İşleminiz " + spOut.getAsString("MESSAGE_ID")
						+ " mesaj numarası ile sistemimize kaydedilmiştir.\nSonuçları RP048 Hak Kullanım İşlem Raporu ve RP169 Hata Almış Bedelli Hak Kullanım Raporundan takip edilmelidir.");
			}

		}
		catch (KSPException ex) {
			ExceptionHandler.throwCSException(ex);
		}

		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_HK_HK28_APRROVE)
 public static CSBag approve(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP spIn = new SP();

		try {

			boolean sentSelectedValue = false;
			for (int i = 0; i < inBag.getSize("TABLE"); i++) {
				if (inBag.get("TABLE", i, "IS_SELECTED").toBoolean()) {
					sentSelectedValue = true;
					break;
				}
			}

			if (!sentSelectedValue)
				return outBag;

			String purpose = "";
			if (inBag.get("PROCESS_TYPE").toString().equals("1"))
				purpose = RightUsingConstants.PURPOSE_HK28_APPROVE;
			else
				purpose = RightUsingConstants.PURPOSE_HK28_CANCEL;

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

			spIn.put("ORDER_INDEX", 1);

			int count = inBag.getSize("TABLE");
			int tableIndex = 0;

			for (int i = 0; i < count; i++) {
				if (inBag.get("TABLE", i, "IS_SELECTED").toString().equals("1")) {
					if (!inBag.get("TABLE", i, "OPSTAT").toString().equals(RightUsingConstants.GIRIS))
						throw new KSPException(ErrorConstants.TM145_errorCode,
								"Bedelli Karşılıklarını Yatıran Yatırımcı Referans numarasına ait kaydın durum kodu= 'GR' olmalıdır");
				}
			}

			for (int i = 0; i < count; i++) {
				if (inBag.get("TABLE", i, "IS_SELECTED").toString().equals("1")) {
					tableIndex++;
					spIn.put("ORDER_INDEX", tableIndex);
					spIn.put("REF_NO", inBag.get("TABLE", i, "REF_NO").toString());
					if (inBag.get("PROCESS_TYPE").toString().equals("1")) {
						HK28.processOrderApprove(spIn);
					}
					else {
						HK28.processOrderCancel(spIn);
					}
				}
			}


			createSuccessScreenMessage(outBag, spIn.getAsString("MESSAGE_ID"));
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
	@AuroraService(serviceName = AuroraServiceEnum.MKK_HK_HK28_LIST_RU, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_HK_HK28_LIST_RU)
 public static CSBag listRU(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Session session = null;
		try {

			String akMbrId = inBag.get("AK_MBR_ID").toString();
			boolean akMbrExists = !"".equals(akMbrId);

			String akMbrIdOid = "";

			if (inBag.get("REF_NO").toString().equals("") && inBag.get("IS_PAGE_LOAD").toString().equals("0")) {
				ExceptionHandler.throwCSException("Hakkullanim Refno girilmelidir");
			}

			if (akMbrExists) {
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
				queryStr = "select ruWPInv,ruInfo,ruWP,aim " +
						" from RuWpInvestor ruWPInv, RightUsingInfo ruInfo, RuInfoWithPrice ruWP, AccsInMbr aim " +
						" where ruWPInv.ruRefOid=ruInfo.objid and" +
						" aim.account.objid = ruWPInv.accIdOid and" +
						" ruInfo.objid=ruWP.ruRefOid " +
						" and ruWP.ruRuchanIsinMicOid like :isinMicOid " +
						(akMbrExists ? " and ruWPInv.mbrIdOid = :akMbrIdOid " : "") +
						" and ruWPInv.addDefCodeOid like :addDefCodeOid and ruWPInv.opStat like :opStat " +
						" and to_char(ruWP.ruLastDate, 'YYYYMMDD') >= :today" +
						" and aim.mbrAccNo between nvl(:accNo1, ' ') and nvl(:accNo2, 'ZZZZZZZZZZ')" +
						" and ruWPInv.processType = '" + RightUsingConstants.processTypeHK28 + "'" +
						" order by to_number(ruWPInv.refNo) asc";
			else
				queryStr = "select ruWPInv,ruInfo,ruWP,aim " +
						" from RuWpInvestor ruWPInv, RightUsingInfo ruInfo, RuInfoWithPrice ruWP, AccsInMbr aim " +
						" where ruWPInv.ruRefOid=ruInfo.objid and" +
						" aim.account.objid = ruWPInv.accIdOid and" +
						" ruInfo.objid=ruWP.ruRefOid and" +
						" ruWP.ruRuchanIsinMicOid like :isinMicOid and " +
						(akMbrExists ? " ruWPInv.mbrIdOid = :akMbrIdOid and " : "") +
						" ruWPInv.addDefCodeOid like :addDefCodeOid and ruWPInv.opStat like :opStat " +
						" and to_char(ruWP.ruLastDate, 'YYYYMMDD') >= :today " +
						" and ruWPInv.processType = '" + RightUsingConstants.processTypeHK28 + "'" +
						" order by to_number(ruWPInv.refNo) asc";

			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery(queryStr);

			query.setMaxResults(maxResultCount);
			query.setParameter("isinMicOid", isinMicOid.equals("") ? "%" : isinMicOid);
			if (akMbrExists)
				query.setParameter("akMbrIdOid", akMbrIdOid);
			query.setParameter("addDefCodeOid", addDefCodeOid.equals("") ? "%" : addDefCodeOid);
			query.setParameter("opStat", opStat.equals("") ? "%" : opStat);
			query.setParameter("today", new MKKDateTime(true).toDateString());

			if (!accNo1.equals("") || !accNo2.equals("")) {
				query.setParameter("accNo1", accNo1);
				query.setParameter("accNo2", accNo2);
			}

			List it = query.list();

			for (int i = 0; i < it.size(); i++) {
				Object[] row = (Object[]) it.get(i);
				if (row != null) {
					RuWpInvestor ruwInv = (RuWpInvestor) row[0];
					RuInfoWithPrice ruwPrice = (RuInfoWithPrice) row[2];
					AccsInMbr aim = (AccsInMbr) row[3];

					BigDecimal yatirilmasiGerekenTl = ruwInv.getBalance()
							.multiply(ruwPrice.getRuRatio().divide(new BigDecimal(100), 12, BigDecimal.ROUND_DOWN))
							.setScale(3, BigDecimal.ROUND_DOWN);
					yatirilmasiGerekenTl = yatirilmasiGerekenTl.multiply(ruwPrice.getRuPrice());
					yatirilmasiGerekenTl = yatirilmasiGerekenTl.setScale(2, BigDecimal.ROUND_UP);

					SP accSp = RightUsingUtil.getAccountFromOid(ruwInv.getAccIdOid());
					String mbrId = accSp.getAsString("MEMBER_ID");

					outBag.put("TABLE", i, "REF_NO", ruwInv.getRefNo());
					outBag.put("TABLE", i, "BALANCE", ruwInv.getBalance().toString());
					outBag.put("TABLE", i, "EXPLANATION", ruwInv.getExplanation());
					outBag.put("TABLE", i, "KULLANIM_BEDELI", ruwPrice.getRuPrice().toString());
					SP tmpSP = RightUsingUtil.getIsinMicFromOid(ruwPrice.getRuRuchanIsinMicOid());
					outBag.put("TABLE", i, "MIC", tmpSP.getAsString("MIC"));
					outBag.put("TABLE", i, "ISIN", tmpSP.getAsString("ISIN"));
					outBag.put("TABLE", i, "ADD_DEF", RightUsingUtil.getAddDefCode(ruwInv.getAddDefCodeOid()));
					outBag.put("TABLE", i, "BEDELLI_RATIO", ruwPrice.getRuRatio().toString());
					outBag.put("TABLE", i, "OPSTAT", ruwInv.getOpStat());
					outBag.put("TABLE", i, "MBR_ID", mbrId);
					outBag.put("TABLE", i, "ACC_NO", RightUsingUtil.getAccountNoFromOid(ruwInv.getAccIdOid()));
					outBag.put("TABLE", i, "SUB_ACC_ID", RightUsingUtil.getSubAccountFromOid(ruwInv.getSubAccOid()));
					outBag.put("TABLE", i, "BEDELLI_LUD", ruwPrice.getRuLastDate());
					outBag.put("TABLE", i, "EXP", ruwInv.getExplanation());
					outBag.put("TABLE", i, "CASH_AMOUNT", yatirilmasiGerekenTl.toString());
					outBag.put("TABLE", i, "TITLE", aim.getTitle());
					outBag.put("TABLE", i, "VERILEN_KIYMET_ADEDI",
							ruwInv.getBalance().multiply(ruwPrice.getRuRatio().divide(new BigDecimal(100), 12, BigDecimal.ROUND_DOWN))
									.setScale(3, BigDecimal.ROUND_DOWN).toString());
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
	 * Giriş Ekranına değişiklik için kayıt geldiği zaman daha önceden girilmiş olan bilgileri döner.
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_HK28_LIST_ONE_HK, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_HK28_LIST_ONE_HK)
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
					outBag.put("CAPITAL_ADVANCE", ruWPInv.getSermayeAvansi().equals(RightUsingConstants.sermayeAvansiEvet) ? 1 : 0);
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
}