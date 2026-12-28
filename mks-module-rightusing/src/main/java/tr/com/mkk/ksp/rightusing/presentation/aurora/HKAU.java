/*
 * Created on 23.Haz.2005
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.rightusing.presentation.aurora;

import java.math.BigDecimal;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.SettlementCalendarUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.rightusing.internal.RightUsingConstants;
import tr.com.mkk.ksp.rightusing.internal.RightUsingUtil;
import tr.com.mkk.ksp.rightusing.orm.RightUsingInfo;
import tr.com.mkk.ksp.rightusing.orm.RuInfoWithPrice;
import tr.com.mkk.ksp.rightusing.orm.RuWpInvestor;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * @author hpekgoz
 *
 *         To change the template for this generated type comment go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
public class HKAU extends AuroraScreenUI {
	public static final int maxResultCount = 1000;

	/**
	 * Gönderilen Üye için, tarih gönderilirse gönderilen tarihten önce, tarih gönderilmezse sadece güncel tarih için kullanılmayı bekleyen rüçhan kıymet olup olmadığını, eğer var ise bu kıymeti, son
	 * kullanma tarihini ve son kullanma saatini döner.
	 * 
	 * @return UYARI_VAR true/false
	 * @return "RU_INFOS", i, "ISIN_CODE"
	 * @return "RU_INFOS", i, "LAST_USE_DATE"
	 * @return "RU_INFOS", i, "LAST_USE_TIME"
	 * @throws KSPException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_HK_GET_ENDING_RIGHT_USING)
 public static CSBag getEndingRightUsing(CSBag inBag) throws CSException {
		CSBag returnBag = new CSBag();
		String lastUseDate = inBag.existsBagKey("LAST_USE_DATE") ? inBag.get("LAST_USE_DATE").toString() : new MKKDateTime(true).toDateString();
		String mbrClassCode = CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_CLASS").toString();
		String mbrId = CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString();
		Session session = null;

		try {

			String mbrOid = null;
			SP mbrOidSP = RightUsingUtil.call_ACCOUNT_GET_MEMBER(mbrId, "", "");
			if (mbrOidSP.existsKey("MBR_OID"))
				mbrOid = mbrOidSP.getAsString("MBR_OID");

			session = HibernateUtil.getSession();
			Query wpQuery = session.createQuery(
					"select ruwp,ruinfo from RuInfoWithPrice ruwp, RightUsingInfo ruinfo where ruwp.ruRefOid = ruinfo.objid and ruinfo.opStat in ('OL', 'OK') and to_char(ruwp.ruLastDate, 'YYYYMMDD') <= :lastUseDate and to_char(ruwp.ruLastDate, 'YYYYMMDD') >= :today and ruwp.ruLastTime>:now");
			wpQuery.setParameter("lastUseDate", new MKKDateTime(lastUseDate).toString());
			wpQuery.setParameter("now", new MKKDateTime(false).toTimeString());
			wpQuery.setParameter("today", new MKKDateTime(true).toDateString());
			List wpList = wpQuery.list();

			returnBag.put("UYARI_VAR", "0");
			if (wpList.size() == 0) {
				return returnBag;
			}

			int index = 0;
			for (int i = 0; i < wpList.size(); i++) {
				Object[] objectArray = (Object[]) wpList.get(i);
				RuInfoWithPrice ruwp = (RuInfoWithPrice) objectArray[0];
				RightUsingInfo ruinfo = (RightUsingInfo) objectArray[1];
				String isinMicOid = ruwp.getRuRuchanIsinMicOid();

				if (KSPConstants.ARACI_KURULUS.equals(mbrClassCode) || mbrOid.equals(ruinfo.getMbrIdOid())) {
					returnBag.put("UYARI_VAR", "1");
					returnBag.put("RU_INFOS", index, "ISIN_CODE", RightUsingUtil.getIsinMicFromOid(isinMicOid).getAsString("ISIN"));
					returnBag.put("RU_INFOS", index, "LAST_USE_DATE", ruwp.getRuLastDate());
					returnBag.put("RU_INFOS", index, "LAST_USE_TIME", ruwp.getRuLastTime());
					index++;
				}
			}

		}
		catch (Exception e) {
			handleException(e);
		}
		finally {

		}
		return returnBag;
	}

	/**
	 * MKK_HK_CALCULATE
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_HK_CALCULATE, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_HK_CALCULATE)
 public static CSBag calc(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		try {

			BigDecimal bedelliPrice = inBag.get("BEDELLI_PRICE").toBigDecimal();
			BigDecimal bedelliRatio = inBag.get("BEDELLI_RATIO").toBigDecimal();
			BigDecimal kullanilanBakiye = inBag.get("KULLANILAN_BAKIYE").toBigDecimal();

			BigDecimal kiymetAdedi = (bedelliRatio.divide(new BigDecimal("100"), 8, BigDecimal.ROUND_DOWN)).multiply(kullanilanBakiye);
			kiymetAdedi = kiymetAdedi.setScale(3, BigDecimal.ROUND_DOWN);

			BigDecimal kullanilanTutar = kiymetAdedi.multiply(bedelliPrice);
			kullanilanTutar = kullanilanTutar.setScale(2, BigDecimal.ROUND_UP);

			outBag.put("KIYMET_ADEDI", kiymetAdedi.toString());
			outBag.put("KULLANILAN_TUTAR", kullanilanTutar.toString());

		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;

	}

	/**
	 * Giriş Ekranında gerekli olan alanlar (Hak Kullandırım RefNo, Üye, Hesap, Alt Hesap, Ek Tanım) girildiği zaman girilen bilgilere ait kıymet ve nakit bakiyesini döner.
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_HK_GET_BALANCE, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_HK_GET_BALANCE)
 public static CSBag getBalance(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Session session = null;
		try {

			if (inBag.get("REF_NO").toString().equals("") || inBag.get("REF_NO") == null)
				return outBag;

			if (inBag.get("MBR_ID").toString().equals("") || inBag.get("MBR_ID") == null)
				return outBag;

			String mbrId = inBag.get("MBR_ID").toString();
			String refNo = inBag.get("REF_NO").toString();
			String mbrOid = null;
			SP mbrOidSP = RightUsingUtil.call_ACCOUNT_GET_MEMBER(mbrId, "", "");
			if (mbrOidSP.existsKey("MBR_OID"))
				mbrOid = mbrOidSP.getAsString("MBR_OID");

			String accNo = inBag.get("ACC_NO").toString();

			SP mbrSp = RightUsingUtil.call_ACCOUNT_GET_MEMBER(mbrId, "", "");
			String mbrIdOid = mbrSp.getAsString("MBR_OID");
			BigDecimal cashBalance;

			cashBalance = RightUsingUtil.getBankAccBalance(mbrIdOid, RightUsingUtil.getCurrencyOid(RightUsingConstants.defaultCurrency4HK24));

			outBag.put("NAKIT_BAKIYE", cashBalance.toString());

			if (accNo.equals(""))
				return outBag;

			String accOid = RightUsingUtil.getAccountOid(mbrId, accNo);
			if (accOid == null)
				return outBag;

			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery(
					"select ruWP, ruInfo from RuInfoWithPrice ruWP, RightUsingInfo ruInfo where ruInfo.objid=ruWP.ruRefOid and ruInfo.refNo=:refNo");
			query.setParameter("refNo", refNo);

			List list = query.list();

			if (list.size() != 0) {
				Object[] row = (Object[]) list.get(0);
				if (row != null) {
					RuInfoWithPrice ruWP = (RuInfoWithPrice) row[0];
					RightUsingInfo ruInfo = (RightUsingInfo) row[1];
					SP spBalance = getAccountBalancesForAccAndIsin(accOid, ruWP.getRuRuchanIsinMicOid(), ruInfo.getAddDefOid());
					int balanceCount = spBalance.get("BALANCE_COUNT").toInteger();

					if (inBag.existsBagKey("WP_INV_REF_NO")) // bilgiler update
																// icin
																// gonderiliyor.
					{
						int tableIndex = 0;


						query = session.createQuery("select ruWpInv from RuWpInvestor ruWpInv where ruWpInv.refNo = :refNo");
						query.setParameter("refNo", inBag.get("WP_INV_REF_NO").toString());
						List wpInvList = query.list();


						for (int i = 0; i < wpInvList.size(); i++) {
							RuWpInvestor ruWpInv = (RuWpInvestor) wpInvList.get(i);
							String subAccCode = RightUsingUtil.getSubAccountFromOid(ruWpInv.getSubAccOid());// spBalance.getAsString("BALANCE",i,"SUBACCOUNT_OID"));
							String addDefCode = RightUsingUtil.getAddDefCode(ruWpInv.getAddDefCodeOid());// spBalance.getAsString("BALANCE",i,"ADD_DEF_CODE_OID"));
							outBag.put("TABLE", tableIndex, "SUB_ACCOUNT", subAccCode);
							outBag.put("TABLE", tableIndex, "ADD_DEF_CODE", addDefCode);
							SP ruchanBalanceSp = RightUsingUtil.getAccountBalance(ruWpInv.getAccIdOid(), ruWpInv.getSubAccOid(),
									ruWpInv.getAddDefCodeOid(), ruWP.getRuRuchanIsinMicOid());
							outBag.put("TABLE", tableIndex, "BALANCE",
									ruchanBalanceSp.existsKey("BALANCE") ? ruchanBalanceSp.get("BALANCE").toString() : "0");// spBalance.getAsString("BALANCE",i,"BALANCE"));
							outBag.put("TABLE", tableIndex, "OLD_WP_INV_BALANCE", ruWpInv.getBalance().toString());
							outBag.put("TABLE", tableIndex, "RU_INFOS_OID", ruWpInv.getRuRefOid());
							outBag.put("TABLE", tableIndex, "COMMENT", ruWpInv.getExplanation());
							outBag.put("TABLE", tableIndex, "PL_LIST_OID", ruWpInv.getPlListOid());
							outBag.put("TABLE", tableIndex, "HC_LIST_OID", ruWpInv.getHcListOid());
							tableIndex++;


							if (tableIndex == maxResultCount)
								break;// Ekranda listelenecek olan maxRowCount'a
										// ulaşıldı. bundan sonraki kayıtları
										// listeleme. gerekli ise rapor olarak
										// alınabilir.
						}
					}
					else {// bilgiler giris icin gonderiliyor.
						int tableIndex = 0;


						for (int i = 0; i < balanceCount; i++) {
							String mbrOidFromAcc = null;
							SP mbrOidFromAccSP = RightUsingUtil.call_ACCOUNT_GET_MEMBER("", "", spBalance.getAsString("BALANCE", i, "ACCOUNT_OID"));
							if (mbrOidFromAccSP.existsKey("MBR_OID"))
								mbrOidFromAcc = mbrOidFromAccSP.getAsString("MBR_OID");

							if (spBalance.get("BALANCE", i, "BALANCE").toBigDecimal().compareTo(new BigDecimal(0)) > 0 &&
									mbrOidFromAcc.equals(mbrOid)) {
								String subAccCode = RightUsingUtil.getSubAccountFromOid(spBalance.getAsString("BALANCE", i, "SUBACCOUNT_OID"));
								String addDefCode = RightUsingUtil.getAddDefCode(spBalance.getAsString("BALANCE", i, "ADD_DEF_CODE_OID"));

								if (!subAccCode.equals(KSPConstants.REHIN_ALINAN_KIYMETLER) &&
										!subAccCode.equals(KSPConstants.REHIN_VERILEN_KIYMETLER) &&
										!subAccCode.equals(KSPConstants.HACZ)) {
									outBag.put("TABLE", tableIndex, "SUB_ACCOUNT", subAccCode);
									outBag.put("TABLE", tableIndex, "ADD_DEF_CODE", addDefCode);
									outBag.put("TABLE", tableIndex, "BALANCE", spBalance.getAsString("BALANCE", i, "BALANCE"));


									query = session.createQuery(
											"select ruWpInv.ruRefOid, sum(ruWpInv.balance) from RuWpInvestor ruWpInv where ruWpInv.accIdOid =:accIdOid and ruWpInv.subAccOid=:subAccOid and ruWpInv.addDefCodeOid=:addDefCodeOid and ruWpInv.opStat=:opStat and ruWpInv.ruRefOid=:ruRefOid and ruWpInv.processType = '"
													+ RightUsingConstants.processTypeHK24 + "' group by ruWpInv.ruRefOid");
									query.setParameter("accIdOid", spBalance.getAsString("BALANCE", i, "ACCOUNT_OID"));
									query.setParameter("subAccOid", spBalance.getAsString("BALANCE", i, "SUBACCOUNT_OID"));
									query.setParameter("addDefCodeOid", spBalance.getAsString("BALANCE", i, "ADD_DEF_CODE_OID"));
									query.setParameter("ruRefOid", ruInfo.getObjid());
									query.setParameter("opStat", RightUsingConstants.GIRIS);
									List list1 = query.list();


									if (list1.size() > 0) {
										Object[] row1 = (Object[]) list1.get(0);
										String ruRefOid = row1[0].toString();
										BigDecimal balance = new BigDecimal(row1[1].toString());
										outBag.put("TABLE", tableIndex, "OLD_WP_INV_BALANCE", balance.toString());
										outBag.put("TABLE", tableIndex, "RU_INFOS_OID", ruRefOid);
									}


									tableIndex++;
									if (tableIndex == maxResultCount)
										break;// Ekranda listelenecek olan
												// maxRowCount'a ulaşıldı.
												// bundan sonraki kayıtları
												// listeleme. gerekli ise rapor
												// olarak alınabilir.
								}
								else if (subAccCode.equals(KSPConstants.REHIN_ALINAN_KIYMETLER) ||
										subAccCode.equals(KSPConstants.REHIN_VERILEN_KIYMETLER)) {
									SP plSp = RightUsingUtil.findAccountRelatedPlListForRcvAcc(spBalance.getAsString("BALANCE", i, "ACCOUNT_OID"),
											spBalance.getAsString("BALANCE", i, "ISIN_MIC_OID"),
											spBalance.getAsString("BALANCE", i, "ADD_DEF_CODE_OID"));

									for (int l = 0; l < plSp.getSize("BALANCE"); l++) {
										if (plSp.getAsString("BALANCE", l, "PL_LIST_RCV_SUBACCOUNT_OID")
												.equals(spBalance.getAsString("BALANCE", i, "SUBACCOUNT_OID"))) {
											outBag.put("TABLE", tableIndex, "ACC_NO", accNo);
											outBag.put("TABLE", tableIndex, "SUB_ACCOUNT", subAccCode);
											outBag.put("TABLE", tableIndex, "ADD_DEF_CODE", addDefCode);
											outBag.put("TABLE", tableIndex, "BALANCE", plSp.getAsString("BALANCE", l, "PL_BALANCE"));
											outBag.put("TABLE", tableIndex, "PL_LIST_OID", plSp.getAsString("BALANCE", l, "PL_LIST_OID"));


											query = session.createQuery(
													"select ruWpInv.ruRefOid, sum(ruWpInv.balance) from RuWpInvestor ruWpInv where ruWpInv.accIdOid =:accIdOid and ruWpInv.subAccOid=:subAccOid and ruWpInv.addDefCodeOid=:addDefCodeOid and ruWpInv.opStat=:opStat and ruWpInv.ruRefOid=:ruRefOid and ruWpInv.processType = '"
															+ RightUsingConstants.processTypeHK24 + "' group by ruWpInv.ruRefOid");
											query.setParameter("accIdOid", spBalance.getAsString("BALANCE", i, "ACCOUNT_OID"));
											query.setParameter("subAccOid", spBalance.getAsString("BALANCE", i, "SUBACCOUNT_OID"));
											query.setParameter("addDefCodeOid", spBalance.getAsString("BALANCE", i, "ADD_DEF_CODE_OID"));
											query.setParameter("ruRefOid", ruInfo.getObjid());
											query.setParameter("opStat", RightUsingConstants.GIRIS);
											List list1 = query.list();


											if (list1.size() > 0) {
												Object[] row1 = (Object[]) list1.get(0);
												String ruRefOid = row1[0].toString();
												BigDecimal balance = new BigDecimal(row1[1].toString());
												outBag.put("TABLE", i, "OLD_WP_INV_BALANCE", balance.toString());
												outBag.put("TABLE", i, "RU_INFOS_OID", ruRefOid);
											}
											tableIndex++;
											if (tableIndex == maxResultCount)
												break;// Ekranda listelenecek
														// olan maxRowCount'a
														// ulaşıldı. bundan
														// sonraki kayıtları
														// listeleme. gerekli
														// ise rapor olarak
														// alınabilir.
										}
									}
								}
								else if (subAccCode.equals(KSPConstants.HACZ)) {
									SP hcSp = RightUsingUtil.getHcListByAccOid(spBalance.getAsString("BALANCE", i, "ACCOUNT_OID"));

									for (int l = 0; l < hcSp.getSize("TABLE"); l++) {
										String isinMicOid = RightUsingUtil.getIsinMicOid(inBag.get("ISIN").toString(), inBag.get("MIC").toString());
										String addDefOid = spBalance.getAsString("BALANCE", i, "ADD_DEF_CODE_OID");

										if (isinMicOid.equals(hcSp.getAsString("TABLE", l, "MKK_HC_ISIN_MIC_OID")) &&
												addDefOid.equals(hcSp.getAsString("TABLE", l, "MKK_HC_ADD_DEF_OID"))) {
											outBag.put("TABLE", tableIndex, "ACC_NO", accNo);
											outBag.put("TABLE", tableIndex, "SUB_ACCOUNT", subAccCode);
											outBag.put("TABLE", tableIndex, "ADD_DEF_CODE", addDefCode);
											outBag.put("TABLE", tableIndex, "BALANCE", hcSp.getAsString("TABLE", l, "MKK_HC_AMOUNT"));
											outBag.put("TABLE", tableIndex, "HC_LIST_OID", hcSp.getAsString("TABLE", l, "MKK_HC_LIST_OID"));


											query = session.createQuery(
													"select ruWpInv.ruRefOid, sum(ruWpInv.balance) from RuWpInvestor ruWpInv where ruWpInv.accIdOid =:accIdOid and ruWpInv.subAccOid=:subAccOid and ruWpInv.addDefCodeOid=:addDefCodeOid and ruWpInv.opStat=:opStat and ruWpInv.ruRefOid=:ruRefOid and ruWpInv.processType = '"
															+ RightUsingConstants.processTypeHK24 + "' group by ruWpInv.ruRefOid");
											query.setParameter("accIdOid", spBalance.getAsString("BALANCE", i, "ACCOUNT_OID"));
											query.setParameter("subAccOid", spBalance.getAsString("BALANCE", i, "SUBACCOUNT_OID"));
											query.setParameter("addDefCodeOid", spBalance.getAsString("BALANCE", i, "ADD_DEF_CODE_OID"));
											query.setParameter("ruRefOid", ruInfo.getObjid());
											query.setParameter("opStat", RightUsingConstants.GIRIS);
											List list1 = query.list();


											if (list1.size() > 0) {
												Object[] row1 = (Object[]) list1.get(0);
												String ruRefOid = row1[0].toString();
												BigDecimal balance = new BigDecimal(row1[1].toString());
												outBag.put("TABLE", i, "OLD_WP_INV_BALANCE", balance.toString());
												outBag.put("TABLE", i, "RU_INFOS_OID", ruRefOid);
											}
											tableIndex++;
											if (tableIndex == maxResultCount)
												break;// Ekranda listelenecek
														// olan maxRowCount'a
														// ulaşıldı. bundan
														// sonraki kayıtları
														// listeleme. gerekli
														// ise rapor olarak
														// alınabilir.
										}
									}
								}
							}
						}
					}

				}
				else
					return new CSBag();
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
	 * Hesap, isinMic ve ek tanım alıp SP olarak hesap bakiyelerini döner.
	 * 
	 * @param accOid
	 * @param isinMicOid
	 * @param addDefOid
	 * @return
	 * @throws KSPException
	 */
	public static SP getAccountBalancesForAccAndIsin(String accOid, String isinMicOid, String addDefOid) throws KSPException {
		SP spIn = new SP();
		spIn.put("ISINMIC_OID", isinMicOid);
		spIn.put("ACCOUNT_OID", accOid);
		String addDefCode;
		addDefCode = RightUsingUtil.getAddDefCode(addDefOid);
		if (StringUtils.isEmpty(addDefCode) && !addDefCode.equals(RightUsingConstants.RIGHT_USING_ADD_DEF))
			spIn.put("ADD_DEF_CODE_OID", addDefOid);

		spIn.put("GET_ALL_BALANCES", "");

		spIn.setServiceName(MksServiceEnum.INSTRUCTION_GET_BALANCE);
		return ServiceExecuter.execute(spIn);
	}

	/**
	 * MKK_HK_GET_BY_REF_NO Giriş Ekranında Hak Kullandırım refNo seçildiği zaman o Ref No'lu Hak kullandırım ile ilgili bilgileri döner.
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_HK_GET_BY_REF_NO, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_HK_GET_BY_REF_NO)
 public static CSBag getByRefNo(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Session session = null;
		try {
			if (inBag.get("REF_NO").toString().equals("") || inBag.get("REF_NO") == null)
				return outBag;

			String refNo = inBag.get("REF_NO").toString();
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery(
					"select ruWP, ruInfo from RuInfoWithPrice ruWP, RightUsingInfo ruInfo where ruWP.ruRefOid=ruInfo.objid and ruInfo.refNo=:refNo");
			query.setParameter("refNo", refNo);
			List list = query.list();
			if (list.size() != 0) {
				Object[] row = (Object[]) list.get(0);
				if (row != null) {
					RuInfoWithPrice ruWP = (RuInfoWithPrice) row[0];
					RightUsingInfo ruInfo = (RightUsingInfo) row[1];

					outBag.put("HAK_KULLANIM_TARIHI", ruInfo.getCapIncDate());
					outBag.put("ISLEM_TARIHI", ruInfo.getTransDate());
					outBag.put("SON_KULLANIM_TARIHI", ruWP.getRuLastDate());
					outBag.put("SON_KULLANIM_SAATI", ruWP.getRuLastTime());
					outBag.put("BEDELLI_ORANI", ruWP.getRuRatio().toString());
					outBag.put("KULLANIM_BEDELI", ruWP.getRuPrice().toString());
					outBag.put("VERILEN_KIYMET_ISIN", RightUsingUtil.getIsinMicFromOid(ruWP.getRuIsinMicOid()).getAsString("ISIN"));
					outBag.put("VERILEN_MIC", RightUsingUtil.getIsinMicFromOid(ruWP.getRuIsinMicOid()).getAsString("MIC"));
					outBag.put("VERILEN_ISIN_TITLE",
							RightUsingUtil.getIsinDescription(RightUsingUtil.getIsinMicFromOid(ruWP.getRuIsinMicOid()).getAsString("ISIN_OID")));
					outBag.put("BEDELLI_ISIN", RightUsingUtil.getIsinMicFromOid(ruInfo.getIsinMicOid()).getAsString("ISIN"));
					outBag.put("MIC", RightUsingUtil.getIsinMicFromOid(ruInfo.getIsinMicOid()).getAsString("MIC"));
					outBag.put("ISIN_TITLE",
							RightUsingUtil.getIsinDescription(RightUsingUtil.getIsinMicFromOid(ruInfo.getIsinMicOid()).getAsString("ISIN_OID")));
					outBag.put("RUCHAN_ISIN", RightUsingUtil.getIsinMicFromOid(ruWP.getRuRuchanIsinMicOid()).getAsString("ISIN"));
					outBag.put("RUCHAN_MIC", RightUsingUtil.getIsinMicFromOid(ruWP.getRuRuchanIsinMicOid()).getAsString("MIC"));
					outBag.put("RUCHAN_ISIN_TITLE", RightUsingUtil
							.getIsinDescription(RightUsingUtil.getIsinMicFromOid(ruWP.getRuRuchanIsinMicOid()).getAsString("ISIN_OID")));
					outBag.put("BEDELLI_ADD_DEF", RightUsingUtil.getAddDefCode(ruInfo.getAddDefOid()));
				}
			}
			MkkLogger.log(MkkLevel.INFO, "HKAU.getByRefNo sona erdi, sonuclar bellege yuklendi");
		}
		catch (KSPException e) {
			handleException(e);
		}
		catch (Exception e) {
			handleException(e);
		}
		finally {

		}

		return outBag;
	}

	/**
	 * MKK_HK_HK_GET_HC_DETAILS
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_HK_GET_HC_DETAILS, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_HK_GET_HC_DETAILS)
 public static CSBag getHcDetails(CSBag inBag) throws CSException {
		SP plSp;
		CSBag outBag = new CSBag();
		int selIndex = inBag.get("ROW_NUM").toInteger();

		try {
			if (!inBag.existsBagKey("TABLE"))
				return outBag;

			if (selIndex < 0)
				ExceptionHandler.throwCSException("Detayını görüntülemek istediğiniz kaydı seçiniz");

			if (!(inBag.get("TABLE", selIndex, "SUB_ACCOUNT").toString().equals(KSPConstants.HACZ)))
				ExceptionHandler.throwCSException("Haciz detaylarını görüntülemek istediğiniz kaydın Alt Hesabı 'HACİZ' olmalıdır");

			plSp = RightUsingUtil.getDistressListByOid(inBag.get("TABLE", selIndex, "HC_LIST_OID").toString());

			if (!plSp.isEmpty()) {

				String mbrId = null;
				SP mbrIdSP = RightUsingUtil.call_ACCOUNT_GET_MEMBER("", plSp.getAsString("MKK_HC_FROM_MBR_OID"), "");
				if (mbrIdSP.existsKey("MBR_ID"))
					mbrId = mbrIdSP.getAsString("MBR_ID");

				outBag.put("TABLE", 0, "SDR_MBR_ID", mbrId);
				outBag.put("TABLE", 0, "SDR_ACC_NO", RightUsingUtil.getAccountNoFromOid(plSp.getAsString("MKK_HC_ACC_OID")));
				outBag.put("TABLE", 0, "SDR_SUB_ACC", RightUsingUtil.getSubAccountFromOid(plSp.getAsString("MKK_HC_SUB_ACC_OID")));
				outBag.put("TABLE", 0, "RCV_MBR_ID", inBag.get("MBR_ID").toString());
				outBag.put("TABLE", 0, "RCV_ACC_NO", inBag.get("ACC_NO").toString());
				outBag.put("TABLE", 0, "RCV_SUB_ACC", inBag.get("TABLE", selIndex, "SUB_ACCOUNT").toString());
				outBag.put("TABLE", 0, "HC_REFERENCE_NO", plSp.getAsString("MKK_HC_REFERENCE_NO"));
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * MKK_HK_GET_PL_BALANCES
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_HK_GET_PL_BALANCES, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_HK_GET_PL_BALANCES)
 public static CSBag getPlBalances(CSBag inBag) throws CSException {
		SP plSp;
		CSBag outBag = new CSBag();
		int selIndex = inBag.get("ROW_NUM").toInteger();

		try {
			if (!inBag.existsBagKey("TABLE", selIndex, "PL_LIST_OID"))
				return outBag;

			if (inBag.existsBagKey("TABLE", selIndex, "SUB_ACC_CODE"))
				inBag.put("TABLE", selIndex, "SUB_ACCOUNT", inBag.get("TABLE", selIndex, "SUB_ACC_CODE").toString());

			if (selIndex < 0)
				ExceptionHandler.throwCSException("Detayını görüntülemek istediğiniz kaydı seçiniz");

			if (!(inBag.get("TABLE", selIndex, "SUB_ACCOUNT").toString().equals(KSPConstants.REHIN_ALINAN_KIYMETLER)
					|| inBag.get("TABLE", selIndex, "SUB_ACCOUNT").toString().equals(KSPConstants.REHIN_VERILEN_KIYMETLER)))
				ExceptionHandler.throwCSException(
						"Rehin detaylarını görüntülemek istediğiniz kaydın Alt Hesabı 'Rehin Alınan Kıymetler Alt Hesabı' ya da 'Rehin Verilen Kıymetler Alt Hesabı' olmalıdır");

			plSp = RightUsingUtil.findPlListInformationByOid(inBag.get("TABLE", selIndex, "PL_LIST_OID").toString());

			if (!plSp.isEmpty()) {
				String sdrMbrId = null;
				SP sdrMbrIdSP = RightUsingUtil.call_ACCOUNT_GET_MEMBER("", plSp.getAsString("SENDER_MEMBER"), "");
				if (sdrMbrIdSP.existsKey("MBR_ID"))
					sdrMbrId = sdrMbrIdSP.getAsString("MBR_ID");
				outBag.put("TABLE", 0, "SDR_MBR_ID", sdrMbrId);

				outBag.put("TABLE", 0, "SDR_ACC_NO", RightUsingUtil.getAccountNoFromOid(plSp.getAsString("SENDER_ACCOUNT")));

				String rcvMbrId = null;
				SP rcvMbrIdSP = RightUsingUtil.call_ACCOUNT_GET_MEMBER("", plSp.getAsString("RCV_MEMBER"), "");
				if (rcvMbrIdSP.existsKey("MBR_ID"))
					rcvMbrId = rcvMbrIdSP.getAsString("MBR_ID");

				outBag.put("TABLE", 0, "RCV_MBR_ID", rcvMbrId);

				outBag.put("TABLE", 0, "RCV_ACC_NO", RightUsingUtil.getAccountNoFromOid(plSp.getAsString("RCV_ACCOUNT")));
				outBag.put("TABLE", 0, "RCV_SUBACC", RightUsingUtil.getSubAccountFromOid(plSp.getAsString("RCV_SUBACCOUNT")));
				outBag.put("TABLE", 0, "PL_RCV_ACCOUNT", RightUsingUtil.getAccountNoFromOid(plSp.getAsString("PL_RCV_ACCOUNT")));
				outBag.put("TABLE", 0, "PL_REF", plSp.getAsString("CONTRACT_NO"));
				outBag.put("TABLE", 0, "PL_REASON", plSp.getAsString("REASON"));
				outBag.put("TABLE", 0, "PL_LIST_OID", inBag.get("TABLE", selIndex, "PL_LIST_OID").toString());
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * MKK_HK_GET_TWO_WORKING_DAY_BEFORE
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_HK_GET_TWO_WORKING_DAY_BEFORE, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_HK_GET_TWO_WORKING_DAY_BEFORE)
 public static CSBag getDate(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		String sSettlementDate = new MKKDateTime(true).toDateString();
		try {
			String today = new MKKDateTime(true).toDateString();
			sSettlementDate = SettlementCalendarUtil.getExchangeDateNdayBeforeAfter(today, KSPConstants.MICS_XIST, KSPConstants.HISSE_SENEDI_PIYASASI, KSPConstants.NDAY_BEFORE, 2);

			outBag.put("DATE", sSettlementDate);
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * MKK_HK_GET_DATE_FOR_RP078 Giriş Ekranında Hak Kullandırım refNo seçildiği zaman o Ref No'lu Hak kullandırım ile ilgili bilgileri döner.
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_HK_GET_DATE_FOR_RP078, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_HK_GET_DATE_FOR_RP078)
 public static CSBag getDateForRP078(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Session session = null;
		String kayitTarihi = "", sqlString = "", islemTarihi = "";
		try {
			String islemTipi = inBag.get("ISLEM_TIPI").toString();
			String member = inBag.get("MEMBER").toString();
			session = HibernateUtil.getSession();
			if (!KSPConstants.MKK_CODE.equals("member")) {
				if (islemTipi.equals(RightUsingConstants.PROCESS_TYPE_BEDELLI))
					sqlString = ("select  ruInfo.capIncDate,ruInfo.transDate from RuInfoWithPrice ruWP, RightUsingInfo ruInfo,Member m where ruWP.ruRefOid=ruInfo.objid and ruInfo.opStat in(:OL,:OK) and ruInfo.mbrIdOid = m.objid and m.mbrId = :member order by  ruInfo.capIncDate desc");
				else if (islemTipi.equals(RightUsingConstants.PROCESS_TYPE_BEDELSIZ))
					sqlString = ("select  ruInfo.capIncDate, ruInfo.transDate from RuInfoWOPrice ruWop, RightUsingInfo ruInfo,Member m where ruWop.ruRefOid=ruInfo.objid and ruInfo.opStat in(:OL,:OK) and ruInfo.mbrIdOid = m.objid and m.mbrId = :member order by  ruInfo.capIncDate desc");
				else if (islemTipi.equals(RightUsingConstants.PROCESS_TYPE_TEMETTU_GENEL)
						|| islemTipi.equals(RightUsingConstants.PROCESS_TYPE_TEMETTU_BRUT))
					sqlString = ("select  ruInfo.capIncDate , ruInfo.transDate from RuInfoDivident rud, RightUsingInfo ruInfo,Member m where rud.ruRefOid=ruInfo.objid and ruInfo.opStat in(:OL,:OK) and ruInfo.mbrIdOid = m.objid and m.mbrId = :member order by  ruInfo.capIncDate desc");
				else if (islemTipi.equals(RightUsingConstants.PROCESS_TYPE_ORTAKLIK))
					sqlString = ("select  ruInfo.capIncDate , ruInfo.transDate from SecRuSqueezeOut rud, RightUsingInfo ruInfo,Member m where rud.ruRefOid=ruInfo.objid and ruInfo.opStat in(:OL,:OK) and ruInfo.mbrIdOid = m.objid and m.mbrId = :member order by  ruInfo.capIncDate desc");
				Query<?> query = session.createQuery(sqlString);
				query.setParameter("member", member);
				query.setParameter("OL", RightUsingConstants.KAYIT_TARIHI_ISLEMLERI_YAPILDI);
				query.setParameter("OK", RightUsingConstants.ISLEM_TARIHI_ISLEMLERI_YAPILDI);
				List list = query.list();
				if (list.size() != 0) {
					Object[] row = (Object[]) list.get(0);
					if (row != null) {
						kayitTarihi = row[0].toString();
						islemTarihi = row[1].toString();
						outBag.put("KAYIT_TARIHI", kayitTarihi);
						outBag.put("ISLEM_TARIHI", islemTarihi);
					}
					else {
						outBag.put("KAYIT_TARIHI", "");
						outBag.put("ISLEM_TARIHI", "");
					}
				}
				else {
					outBag.put("KAYIT_TARIHI", "");
					outBag.put("ISLEM_TARIHI", "");
				}
			}
			else {
				outBag.put("KAYIT_TARIHI", "");
				outBag.put("ISLEM_TARIHI", "");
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