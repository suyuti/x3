package tr.com.mkk.ksp.rightusing.presentation.aurora;

import java.math.BigDecimal;
import java.util.Iterator;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.SettlementCalendarUtil;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.SPUtil;
import tr.com.mkk.ksp.rightusing.internal.RightUsingConstants;
import tr.com.mkk.ksp.rightusing.internal.RightUsingUtil;
import tr.com.mkk.ksp.rightusing.orm.RightUsingInfo;
import tr.com.mkk.ksp.rightusing.orm.RuInfoCapDecrease;
import tr.com.mkk.ksp.rightusing.orm.RuInfoDivident;
import tr.com.mkk.ksp.rightusing.orm.RuInfoWOPrice;
import tr.com.mkk.ksp.rightusing.orm.RuInfoWithPrice;
import tr.com.mkk.ksp.rightusing.orm.SecRuSqueezeOut;

/**
 * Hak Kullanım Giriş EKRANI ile ilgili işlemler yapılır
 * 
 * @author merden
 */

public class HK14YAU extends AuroraScreenUI {

	/**
	 * Onay ekranından değişiklik isteği geldiği zaman Giriş ekranına ilgili kaydın bilgilerini getirir.
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_HK14Y_BRINGONERUDEF, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_HK14Y_BRINGONERUDEF)
 public static CSBag bringOneRUDef(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		String refNo = inBag.get("REF_NO").toString();

		Session session = null;
		Iterator it = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select ruInfo from RightUsingInfo ruInfo where ruInfo.refNo=:refNo");
			query.setParameter("refNo", refNo);
			it = query.iterate();

			if (it.hasNext()) {
				RightUsingInfo ruInfo = (RightUsingInfo) it.next();

				String ruMbrId = null;
				SP ruMbrIdSP = RightUsingUtil.call_ACCOUNT_GET_MEMBER("", ruInfo.getMbrIdOid(), "");
				if (ruMbrIdSP.existsKey("MBR_ID"))
					ruMbrId = ruMbrIdSP.getAsString("MBR_ID");
				outBag.put("RU_MBR_ID", ruMbrId);

				SP spIsinMic = RightUsingUtil.getIsinMicFromOid(ruInfo.getIsinMicOid());
				outBag.put("RU_ISIN", spIsinMic.getAsString("ISIN"));
				outBag.put("RU_ADD_DEF", RightUsingUtil.getAddDefCode(ruInfo.getAddDefOid()));
				outBag.put("RU_DATE", ruInfo.getCapIncDate().toString());
				outBag.put("TRANSACTION_DATE", ruInfo.getTransDate().toString());
				outBag.put("IS_BEDELLI_NEV_NAMA", false);
				outBag.put("IS_BEDELLI_NEV_HAMILINE", false);
				outBag.put("IS_BEDELSIZ_NEV_NAMA", false);
				outBag.put("IS_BEDELSIZ_NEV_HAMILINE", false);

				if (StringUtils.equals(ruInfo.getMahsup(), KSPConstants.EVET))
					outBag.put("MAHSUP_YES", true);
				else
					outBag.put("MAHSUP_YES", false);

				if (StringUtils.equals(ruInfo.getHasInfoWp(), KSPConstants.EVET)) {
					Query ruwpQuery = session.createQuery("select ruiwp from RuInfoWithPrice ruiwp where ruiwp.ruRefOid=:ruRefOid");
					ruwpQuery.setParameter("ruRefOid", ruInfo.getObjid());
					it = ruwpQuery.iterate();
					if (it.hasNext()) {
						RuInfoWithPrice ruwp = (RuInfoWithPrice) it.next();
						outBag.put("IS_BEDELLI", 1);
						if (ruwp.getBankBranchOid() != null) {
							SP bankSp = RightUsingUtil.call_GET_BANK("", ruwp.getBankCodeOid());
							SP branchSp = RightUsingUtil.getBranch(ruwp.getBankBranchOid());
							outBag.put("BEDELLI_BANK_CODE", bankSp.getAsString("BANK_CODE"));
							outBag.put("BEDELLI_BANK_NAME", bankSp.getAsString("BANK_NAME"));
							outBag.put("BEDELLI_BANK_ACC_NO", ruwp.getBankAccNo());
							outBag.put("BEDELLI_BANK_BRANCH", branchSp.getAsString("BANK_BRANCH_CODE"));
							outBag.put("BEDELLI_BANK_BRANCH_NAME", branchSp.getAsString("BANK_BRANCH_NAME"));
						}
						outBag.put("BEDELLI_COUPON_NO", ruwp.getCouponNo());
						String bearer = ruInfo.getNewNomineeBearer();
						if (null != bearer) {
							if (bearer.equals(RightUsingConstants.NAMA)) {
								outBag.put("IS_BEDELLI_NEV_NAMA", true);
							}
							else if (bearer.equals(RightUsingConstants.HAMILINE)) {
								outBag.put("IS_BEDELLI_NEV_HAMILINE", true);
							}
						}

						outBag.put("BEDELLI_INC_AMOUNT", ruwp.getIncAmount().toString());
						outBag.put("BEDELLI_LAST_TIME", ruwp.getRuLastTime());

						spIsinMic = RightUsingUtil.getIsinMicFromOid(ruwp.getRuIsinMicOid());
						outBag.put("BEDELLI_ISIN", spIsinMic.existsAndNotEmpty("ISIN") ? spIsinMic.getAsString("ISIN") : "");

						outBag.put("BEDELLI_LAST_DATE", ruwp.getRuLastDate());
						outBag.put("BEDELLI_PRICE", ruwp.getRuPrice().toString());
						outBag.put("BEDELLI_RATIO", ruwp.getRuRatio().toString());

						spIsinMic = RightUsingUtil.getIsinMicFromOid(ruwp.getRuRuchanIsinMicOid());
						outBag.put("BEDELLI_RUCHAN_ISIN", spIsinMic.existsAndNotEmpty("ISIN") ? spIsinMic.getAsString("ISIN") : "");
					}
				}
				else
					outBag.put("IS_BEDELLI", 0);

				if (StringUtils.equals(ruInfo.getHasInfoWop(), KSPConstants.EVET) || StringUtils.equals(ruInfo.getHasInfoWopII(), KSPConstants.EVET)) {

					Query ruwopQuery = session.createQuery("select ruwop from RuInfoWOPrice ruwop where ruwop.ruRefOid=:ruRefOid");
					ruwopQuery.setParameter("ruRefOid", ruInfo.getObjid());
					it = ruwopQuery.iterate();

					Query ruwopQuerySum = session.createQuery(
							"select sum(ruwop.incAmount), sum(ruwop.ruRatio), sum(ruwop.temettuRuRatio), sum(ruwop.otherRuRatio), sum(ruwop.wopdAppreciationProceed), "
									+
									"sum(ruwop.wopdEmissionPremium), sum(ruwop.wopdIncreasedCostFund), sum(ruwop.wopdOther), sum(ruwop.wopdProfitForPeriod), sum(ruwop.wopdProfitOfPsRpSold), sum(ruwop.wopdRetainedEarnings), "
									+
									"sum(ruwop.wopdRevaluationFund), sum(ruwop.wopdInflationEquityAdjust), sum(ruwop.wopdSpecialFunds), sum(ruwop.wopdGrowthFunds), sum(ruwop.wopdOtherCapitalReserves),"
									+
									" sum(ruwop.wopdOtherProfitReserves), sum(ruwop.worpProfitLastYear) from RuInfoWOPrice ruwop where ruwop.ruRefOid=:ruRefOid");
					ruwopQuerySum.setParameter("ruRefOid", ruInfo.getObjid());
					Iterator itSum = ruwopQuerySum.iterate();

					if (it.hasNext()) {
						RuInfoWOPrice ruwop = (RuInfoWOPrice) it.next();
						Object[] objectSum = (Object[]) itSum.next();
						outBag.put("IS_BEDELSIZ", 1);
						outBag.put("BEDELSIZ_COUPON_NO", ruwop.getCouponNo());

						outBag.put("BEDELSIZ_INC_AMOUNT", String.valueOf((BigDecimal) objectSum[0]));

						RightUsingInfo tmpRightUsingInfo = session.get(RightUsingInfo.class, ruwop.getRuRefOid());
						outBag.put("BEDELSIZ_ADD_DEF_CODE", RightUsingUtil.getAddDefCode(tmpRightUsingInfo.getAddDefOid()));

						spIsinMic = RightUsingUtil.getIsinMicFromOid(ruwop.getRuIsinMicOid());
						outBag.put("BEDELSIZ_ISIN", spIsinMic.existsAndNotBlank("ISIN") ? spIsinMic.getAsString("ISIN") : "");
						outBag.put("BEDELSIZ_RATIO", (((BigDecimal) objectSum[2] != null ? (BigDecimal) objectSum[2] : new BigDecimal("0"))
								.add((BigDecimal) objectSum[3] != null ? (BigDecimal) objectSum[3] : new BigDecimal("0"))).toString());
						outBag.put("BEDELSIZ_TEMETTU_RATIO", String.valueOf((BigDecimal) objectSum[2]));
						outBag.put("BEDELSIZ_OTHER_RATIO", String.valueOf((BigDecimal) objectSum[3]));

						String bearer = ruInfo.getNewNomineeBearer();
						if (null != bearer) {
							if (bearer.equals(RightUsingConstants.NAMA)) {
								outBag.put("IS_BEDELSIZ_NEV_NAMA", true);
							}
							else if (bearer.equals(RightUsingConstants.HAMILINE)) {
								outBag.put("IS_BEDELSIZ_NEV_HAMILINE", true);
							}
						}
						// BEDELSIZ AYRINTILARI
						outBag.put("BEDELSIZ_DETAY_DEGER_ARTIS", String.valueOf((BigDecimal) objectSum[4]));
						outBag.put("BEDELSIZ_DETAY_EMISYON_PIRIM", String.valueOf((BigDecimal) objectSum[5]));
						outBag.put("BEDELSIZ_DETAY_MALIYET_ARTIS", String.valueOf((BigDecimal) objectSum[6]));
						outBag.put("BEDELSIZ_DETAY_DIGER", String.valueOf((BigDecimal) objectSum[7]));
						outBag.put("BEDELSIZ_DETAY_DONEM_KAR", String.valueOf((BigDecimal) objectSum[8]));
						outBag.put("BEDELSIZ_DETAY_ISTIRAK_GM", String.valueOf((BigDecimal) objectSum[9]));
						outBag.put("BEDELSIZ_DETAY_YEDEK_AKCE", String.valueOf((BigDecimal) objectSum[10]));
						outBag.put("BEDELSIZ_DETAY_YENIDEN_DEGER", String.valueOf((BigDecimal) objectSum[11]));
						outBag.put("BEDELSIZ_DETAY_OZSERMAYE_EMISYON", String.valueOf((BigDecimal) objectSum[12]));
						outBag.put("BEDELSIZ_DETAY_OZEL_FONLAR", String.valueOf((BigDecimal) objectSum[13]));
						outBag.put("BEDELSIZ_DETAY_DEGER_ARTIS_FONLARI", String.valueOf((BigDecimal) objectSum[14]));
						outBag.put("BEDELSIZ_DETAY_DIGER_SERMAYE_YEDEKLERI", String.valueOf((BigDecimal) objectSum[15]));
						outBag.put("BEDELSIZ_DETAY_DIGER_KAR_YEDEKLERI", String.valueOf((BigDecimal) objectSum[16]));
						outBag.put("BEDELSIZ_DETAY_GECMIS_YIL_KARLARI", String.valueOf((BigDecimal) objectSum[17]));
					}
				}
				else
					outBag.put("IS_BEDELSIZ", 0);

				if (StringUtils.equals(ruInfo.getHasCapDecrease(), KSPConstants.EVET)) {

					Query rucdQuery = session.createQuery("select rucd from RuInfoCapDecrease rucd where rucd.ruRefOid=:ruRefOid");
					rucdQuery.setParameter("ruRefOid", ruInfo.getObjid());
					it = rucdQuery.iterate();
					if (it.hasNext()) {
						RuInfoCapDecrease rucd = (RuInfoCapDecrease) it.next();
						outBag.put("IS_SERMAYE_AZALTIM", 1);
						outBag.put("CAP_DEC_AMOUNT", rucd.getCapDecAmount().toString());
						outBag.put("CAP_DEC_RATIO", rucd.getCapDecRatio().toString());
					}
				}
				else
					outBag.put("IS_SERMAYE_AZALTIM", 0);

				if (StringUtils.equals(ruInfo.getHasInfoDivident(), KSPConstants.EVET)) {

					Query dividQuery = session.createQuery("select rudiv from RuInfoDivident rudiv where rudiv.ruRefOid=:ruRefOid");
					dividQuery.setParameter("ruRefOid", ruInfo.getObjid());
					it = dividQuery.iterate();
					if (it.hasNext()) {
						RuInfoDivident rudiv = (RuInfoDivident) it.next();
						outBag.put("IS_TEMETTU", 1);
						outBag.put("DIVIDENT_RATIO", rudiv.getDividentRatio().toString());
						outBag.put("DIVIDENT_BRUT_RATIO", rudiv.getDividentBrutRatio().toString());
						outBag.put("TEMETTU_COUPON_NO", rudiv.getCouponNo());
					}
				}
				else
					outBag.put("IS_TEMETTU", 0);

				if (StringUtils.equals(ruInfo.getHasSqueezeOut(), KSPConstants.EVET)) {

					Query squeezeOutQuery = session.createQuery("select ruSqu from SecRuSqueezeOut ruSqu where ruSqu.ruRefOid=:ruRefOid");
					squeezeOutQuery.setParameter("ruRefOid", ruInfo.getObjid());
					it = squeezeOutQuery.iterate();
					if (it.hasNext()) {
						SecRuSqueezeOut ruSqu = (SecRuSqueezeOut) it.next();
						outBag.put("IS_ORTAKLIKTAN_CIKARMA", 1);
						outBag.put("SQU_OUT_AMOUNT", ruSqu.getSquOutAmount().toString());
						outBag.put("SQU_OUT_NET_RATIO", ruSqu.getSquOutNetRatio().toString());
						outBag.put("SQU_OUT_DECREASE_RATIO", ruSqu.getSquOutDecreaseRatio().toString());
					}
				}
				else
					outBag.put("IS_ORTAKLIKTAN_CIKARMA", 0);

			}
			else
				ExceptionHandler.throwCSException("Girdiğiniz referans numarasına ait hak kullanım tanımı bulunmamaktadır");
		}
		catch (Exception e) {
			handleException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);

		}
		return outBag;
	}

	/**
	 * Hak Kullanım Giriş ve Değişiklik işlemlerini yapar.
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_HK14Y_CREATE, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_HK14Y_CREATE)
 public static CSBag create(CSBag inBag) throws CSException {

		CSBag outBag = new CSBag();
		SP spIn = new SP();

		try {
			String processType = inBag.get("PROCESS_TYPE").toString();
			String purpose = "";
			if (processType.equals("1")) // Yeni
				purpose = RightUsingConstants.PURPOSE_NEW_RU_INFO;
			else if (processType.equals("2")) { // Guncelle
				if (inBag.get("CALLER_PAGE").toString().equals("HK14Y"))
					purpose = RightUsingConstants.PURPOSE_UPDATE_RU_INFO_IHR;
				else if (inBag.get("CALLER_PAGE").toString().equals("HK15Y"))
					purpose = RightUsingConstants.PURPOSE_UPDATE_RU_INFO;
			}

			SP spOut = new SP();
			SPUtil.copyCSBagIntoSP(inBag, spOut);
			spIn.putAll(spOut);

			if (spIn.get("IS_BEDELSIZ").toBoolean()) {
				if (spIn.existsKey("BEDELSIZ_COUPON_NO")) {
					String bedelsizKn = spIn.getAsString("BEDELSIZ_COUPON_NO");
					if (null != bedelsizKn) {
						if (bedelsizKn.indexOf(" ") != -1) {
							ExceptionHandler.throwCSException("Kupon No alanina bosluk girmeyiniz.");
						}
					}
				}
			}

			if (spIn.get("IS_BEDELLI").toBoolean()) {
				if (spIn.existsKey("BEDELLI_COUPON_NO")) {
					String bedelliKn = spIn.getAsString("BEDELLI_COUPON_NO");
					if (null != bedelliKn) {
						if (bedelliKn.indexOf(" ") != -1) {
							ExceptionHandler.throwCSException("Kupon No alanina bosluk girmeyiniz.");
						}
					}
				}
			}

			spOut = createMessage(inBag, KSPConstants.HAK_KULLANIM, purpose);

			spIn.putAll(spOut);
			spIn.put("ORDER_INDEX", 1);
			spOut = new SP();
			String message = "";
			if (processType.equals("1")) // Yeni
			{
				spIn.setServiceName(MksServiceEnum.MKK_HK_14Y_PROCESS_ORDER_NEW);// "MKK_HK_14_PROCESS_ORDER_NEW");
				spOut = ServiceExecuter.execute(spIn);
				spOut.put("MAHSUP", spIn.get("MAHSUP_YES").toBoolean() ? "EVET" : "HAYIR");
				message = spOut.get("EXIST").toBoolean() ? "\nHak Kullanım yapılan kıymetin imtiyazlı kıymeti mevcuttur!" : "";
			}
			else if (processType.equals("2")) // Guncelle
			{
				if (inBag.get("CALLER_PAGE").toString().equals("HK14Y"))
					spIn.setServiceName(MksServiceEnum.MKK_HK_14Y_PROCESS_ORDER_UPDATE);
				else if (inBag.get("CALLER_PAGE").toString().equals("HK15Y"))
					spIn.setServiceName(MksServiceEnum.MKK_HK_15Y_PROCESS_ORDER_UPDATE);
				spOut = ServiceExecuter.execute(spIn);
				spOut.put("MAHSUP", spIn.get("MAHSUP_YES").toBoolean() ? "EVET" : "HAYIR");
				message = spOut.get("EXIST").toBoolean() ? "\nHak Kullanım yapılan kıymetin imtiyazlı kıymeti mevcuttur!" : "";
			}

			createSuccessScreenMessage(outBag, spIn.getAsString("MESSAGE_ID"), "İşleminiz " + spOut.getAsString("NEW_REF_NO") + " Hak Kullanım referans numarası ve " + spIn.getAsString("MESSAGE_ID")
					+ " mesaj numarası ile sistemimize kaydedilmiştir" + message);

		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_HK14Y_RU_EXISTS, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_HK14Y_RU_EXISTS)
 public static CSBag ruExists(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Session session = null;
		Iterator it = null;
		try {
			session = HibernateUtil.getSession();
			String mic = "";
			String isin = "";
			String ruDate = "";
			if (inBag.existsBagKey("MIC") && inBag.existsBagKey("ISIN") && inBag.existsBagKey("RU_DATE")) {
				mic = inBag.get("MIC").toString();
				isin = inBag.get("ISIN").toString();
				ruDate = inBag.get("RU_DATE").toString();
			}
			else {
				int selected = 0;
				for (int i = 0; i < inBag.getSize("TABLE"); i++) {
					if (inBag.get("TABLE", i, "IS_SELECTED").toString().equals("1")) {
						selected++;
						if (selected > 1)
							ExceptionHandler.throwCSException("Bu işlem için lütfen bir kayıt seçiniz!");
						mic = inBag.get("TABLE", i, "RU_MIC").toString();
						isin = inBag.get("TABLE", i, "RU_ISIN").toString();
						ruDate = inBag.get("TABLE", i, "RU_DATE").toString();
					}
				}
			}
			String isinMicOid = RightUsingUtil.getIsinMicOid(isin, mic);
			Query<?> query = session.createQuery("select ruInfo from RightUsingInfo ruInfo where ruInfo.isinMicOid=:isinMicOid " +
					"and ruInfo.opStat=:opStat " +
					"and ruInfo.capIncDate=to_date(:capIncDate , 'YYYYMMDD')");
			query.setParameter("isinMicOid", isinMicOid);
			query.setParameter("opStat", RightUsingConstants.KAYIT_TARIHI_ISLEMLERI_YAPILDI);
			query.setParameter("capIncDate", ruDate);
			it = query.iterate();
			if (it.hasNext()) {
				outBag.put("RU_EXISTS", "Y");
			}
			else {
				outBag.put("RU_EXISTS", "N");
			}

		}
		catch (Exception e) {
			handleException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);

		}

		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_HK14Y_GET_SETTLEMENT_DATE, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_HK14Y_GET_SETTLEMENT_DATE)
 public static CSBag getSettlementDate(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			String ruDate = inBag.get("RU_DATE").toString();
			String transDate = SettlementCalendarUtil.getSettlementDate(ruDate, KSPConstants.MICS_XIST, KSPConstants.HISSE_SENEDI_PIYASASI);
			if (null != transDate)
				outBag.put("TRANS_DATE", transDate);
			else
				outBag.put("TRANS_DATE", "");

		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}
}