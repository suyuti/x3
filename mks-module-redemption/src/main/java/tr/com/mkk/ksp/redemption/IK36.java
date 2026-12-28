/**
 * 
 */
package tr.com.mkk.ksp.redemption;

import java.text.ParseException;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.SettlementCalendarUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.redemption.internal.RedemptionConstants;
import tr.com.mkk.ksp.redemption.internal.RedemptionUtil;
import tr.com.mkk.ksp.redemption.orm.VarantKiymetItfaDetay;
import tr.com.mkk.ksp.securities.orm.VarantDesc;
import tr.com.mkk.ksp.trade.orm.SettlementCalender;

@Component(name = MksComponent.Redemption)
public class IK36 {

	/**
	 * DIBS_ITFA_IK36_BATCH_DETERMINE_INVESTOR_LIST
	 * 
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.DIBS_ITFA_IK36_BATCH_DETERMINE_INVESTOR_LIST)
	public SP redemptionDetermineInvestorListBatch(SP spin)
			throws KSPException, CSException {

		Session session = null;
		SP spOldBalance = null;
		SP spBalance = null;
		SP spIsinMics = null;
		SP odemeYapilacakKiymet = new SP();
		SP odemeBilgileri = new SP();
		int orderSum = 0;

		try {
			session = HibernateUtil.getSession();

			String todayStr = new MKKDateTime(true).toDateString();

			if (SettlementCalendarUtil.isExchangeDateDefined(todayStr, KSPConstants.MICS_XIST, KSPConstants.HISSE_SENEDI_PIYASASI)) {

				String prevSettlementDate = SettlementCalendarUtil.getExchTranDateFirstBefore(todayStr, KSPConstants.MICS_XIST, KSPConstants.HISSE_SENEDI_PIYASASI);

				List<SettlementCalender> exchTranDateList = SettlementCalendarUtil.getExchTranDateList(prevSettlementDate, KSPConstants.MICS_XIST, KSPConstants.HISSE_SENEDI_PIYASASI);

				String islemTarihi = null;
				for (SettlementCalender exchTranDate : exchTranDateList) {

					islemTarihi = exchTranDate.getExchTranDate();
					/**
					 * VARANT_DESC tablosunda son islem tarihi = islem tarihi olan kayıtlar çekilir.
					 */
					Query<VarantDesc> query_v = session.createQuery("select vd from VarantDesc vd " +
							"where vd.sonIslemTarihi = to_date(:sonIslemTarihi,'YYYYMMDD') " +
							"and vd.itfaYontemCesidi in (:itfaYontemCesidi, :itfaYontemCesidi2) " +
							"and vd.opStat = 'ON' ");
					query_v.setParameter("sonIslemTarihi", islemTarihi);
					query_v.setParameter("itfaYontemCesidi", RedemptionConstants.ITFA_YONTEM_KIYMET_ODEME);
					query_v.setParameter("itfaYontemCesidi2", RedemptionConstants.ITFA_YONTEM_NAKIT_KIYMET_ODEME);
					List<VarantDesc> vdList = query_v.list();

					if (!vdList.isEmpty()) {
						for (VarantDesc vd : vdList) {

							spIsinMics = RedemptionUtil.call_SECURITIES_GET_DEFINED_ISIN_MIC(vd.getIsin().getIsin(), "XIST");

							odemeYapilacakKiymet.clear();
							String vadeTarihi = MKKDateTimeUtil.formatAsMKKDate(vd.getItfaVadeTarihi());
							RedemptionUtil.deleteOdemeYapilacakKiymet(spIsinMics.getAsString("ISIN_MIC_OID"), RedemptionConstants.STATUS_DELETED,
									vadeTarihi, RedemptionConstants.ODEME_YAPILACAK_KIYMET_GIRIS);
							odemeYapilacakKiymet.put("ISIN_MIC_OID", spIsinMics.getAsString("ISIN_MIC_OID"));
							odemeYapilacakKiymet.put("VADE_TARIHI", vadeTarihi);
							odemeYapilacakKiymet.put("VARANT_SON_ISLEM_TARIHI",
									null != vd.getNakavtTarihi() ? MKKDateTimeUtil.formatAsMKKDate(vd.getNakavtTarihi())
											: MKKDateTimeUtil.formatAsMKKDate(vd.getSonIslemTarihi()));
							odemeYapilacakKiymet.put("ISLEM_TURU", RedemptionConstants.STATUS_DELETED);
							odemeYapilacakKiymet.put("OP_STAT", RedemptionConstants.ODEME_YAPILACAK_KIYMET_GIRIS);
							odemeYapilacakKiymet.put("TCMB_RAPOR_FLAG", RedemptionConstants.TCMB_RAPOR_FLAG_TRUE);
							odemeYapilacakKiymet.setServiceName(MksServiceEnum.DIBS_CREATE_ODEME_YAPILACAK_KIYMET);
							SP oykSP = ServiceExecuter.executeInNewTx(odemeYapilacakKiymet);

							RedemptionUtil.call_UPDATE_ISINMIC_SEC_STAT(spIsinMics.getAsString("ISIN_MIC_OID"),
									KSPConstants.KIYMET_MKK_GECICI_ISLM_YAPAMAZ, spin.getAsString("MESSAGE_OID"), true);

							RedemptionUtil.call_CANCEL_WAITING_ONLY_INSTRUCTIONS(spIsinMics.getAsString("ISIN_MIC_OID"), spin.getAsString("MESSAGE_OID"));

							spOldBalance = getIsinMicOldBalances(spIsinMics.getAsString("ISIN_MIC_OID"));

							RedemptionUtil.deleteOdemeBilgileri(oykSP.getAsString("OYK_OID"));

							if (null != spOldBalance) {

								for (int j = 0; j < spOldBalance.getSize("BALANCE"); j++) {

									String subAccCodeOid = spOldBalance.getAsString("BALANCE", j, "SUB_ACC_CODE_OID");
									String subAccCode = RedemptionUtil.getSubAccountFromOid(subAccCodeOid).getAsString("subAccCode");

									if (KSPConstants.HACZ.equals(subAccCode)
											|| KSPConstants.REHIN_ALINAN_KIYMETLER.equals(subAccCode)
											|| KSPConstants.REHIN_VERILEN_KIYMETLER.equals(subAccCode)) {

										Query<?> query = session
												.createQuery("select vkid from VarantKiymetItfaDetay vkid where vkid.varantDescOid = :varantDescOid ");
										query.setParameter("varantDescOid", vd.getObjid());
										List vkidList = query.list();

										for (int k = 0; k < vkidList.size(); k++) {

											orderSum++;

											VarantKiymetItfaDetay vkid = (VarantKiymetItfaDetay) vkidList.get(k);

											odemeBilgileri.clear();

											String isinMicOid = RedemptionUtil
													.call_SECURITIES_GET_DEFINED_ISIN_MIC_BY_ISIN_OID(vkid
															.getRedemptionIsinOid(), "XIST")
													.getAsString("ISIN_MIC_OID");

											String secTypeCodeOid = ServiceExecuter.execute(new SP()
													.setServiceName(MksServiceEnum.SEC_GET_SEC_TYPE).put("SEC_CODE", vd.getIsin().getDetClassCode()))
													.getAsString("SEC_TYPE_OID");

											odemeBilgileri.put("ISIN_MIC_OID", isinMicOid);
											odemeBilgileri.put("OYK_OID", oykSP.getAsString("OYK_OID"));
											odemeBilgileri.put("VKID_RATIO", vkid.getRatio());
											odemeBilgileri.put("CSD_ACC_ID_OID", spOldBalance.getAsString("BALANCE", j, "CSD_ACC_ID_OID"));
											odemeBilgileri.put("SUB_ACC_ID_OID", subAccCodeOid);
											odemeBilgileri.put("NOMINAL", spOldBalance.getAsString("BALANCE", j, "BALANCE").equals("") ? "0"
													: spOldBalance.getAsString("BALANCE", j, "BALANCE"));
											odemeBilgileri.put("SEC_TYPE_CODE_OID", secTypeCodeOid);
											odemeBilgileri.put("IHRAC_MBR_ID_OID", vd.getIsin().getMbrIdOid());
											odemeBilgileri.put("DIST_LIST_OD", spOldBalance.getAsString("BALANCE", j, "DIST_LIST_OID"));
											odemeBilgileri.put("PL_LIST_OD", spOldBalance.getAsString("BALANCE", j, "PL_LIST_OID"));
											odemeBilgileri.put("SUB_ACC_CODE", subAccCode);
											odemeBilgileri.put("MBR_ID_OID", spOldBalance.getAsString("BALANCE", j, "MBR_ID_OID"));
											odemeBilgileri.put("MESSAGE_OID", spin.getAsString("MESSAGE_OID"));
											odemeBilgileri.setServiceName(MksServiceEnum.DIBS_CREATE_ODEME_BILGILERI_IK36);
											ServiceExecuter.executeInNewTx(odemeBilgileri);

										}
										session.flush();
									}
								}
							}

							spBalance = getIsinMicBalances(spIsinMics.getAsString("ISIN_MIC_OID"));

							if (null != spBalance) {

								for (int j = 0; j < spBalance.getSize("BALANCE"); j++) {

									String subAccCode = RedemptionUtil.getSubAccountFromOid(spBalance.getAsString("BALANCE", j, "SUBACCOUNT_OID"))
											.getAsString("subAccCode");

									if (!KSPConstants.HACZ.equals(subAccCode)
											&& !KSPConstants.REHIN_ALINAN_KIYMETLER.equals(subAccCode)
											&& !KSPConstants.REHIN_VERILEN_KIYMETLER.equals(subAccCode)) {

										Query<?> query = session
												.createQuery("select vkid from VarantKiymetItfaDetay vkid where vkid.varantDescOid = :varantDescOid ");
										query.setParameter("varantDescOid", vd.getObjid());
										List vkidList = query.list();

										for (int k = 0; k < vkidList.size(); k++) {
											orderSum++;
											VarantKiymetItfaDetay vkid = (VarantKiymetItfaDetay) vkidList.get(k);

											odemeBilgileri.clear();

											String isinMicOid = RedemptionUtil
													.call_SECURITIES_GET_DEFINED_ISIN_MIC_BY_ISIN_OID(vkid
															.getRedemptionIsinOid(), "XIST")
													.getAsString("ISIN_MIC_OID");

											String secTypeCodeOid = ServiceExecuter.execute(new SP()
													.setServiceName(MksServiceEnum.SEC_GET_SEC_TYPE).put("SEC_CODE", vd.getIsin().getDetClassCode()))
													.getAsString("SEC_TYPE_OID");

											odemeBilgileri.put("ISIN_MIC_OID", isinMicOid);
											odemeBilgileri.put("OYK_OID", oykSP.getAsString("OYK_OID"));
											odemeBilgileri.put("VKID_RATIO", vkid.getRatio());
											odemeBilgileri.put("CSD_ACC_ID_OID", spBalance.getAsString("BALANCE", j, "ACCOUNT_OID"));
											odemeBilgileri.put("SUB_ACC_ID_OID", spBalance.getAsString("BALANCE", j, "SUBACCOUNT_OID"));
											odemeBilgileri.put("NOMINAL", spBalance.getAsString("BALANCE", j, "BALANCE").equals("") ? "0"
													: spBalance.getAsString("BALANCE", j, "BALANCE"));
											odemeBilgileri.put("SEC_TYPE_CODE_OID", secTypeCodeOid);
											odemeBilgileri.put("IHRAC_MBR_ID_OID", vd.getIsin().getMbrIdOid());
											odemeBilgileri.put("BALANCE_OID", spBalance.getAsString("BALANCE", j, "OID"));
											odemeBilgileri.put("BALANCE", spBalance.getAsString("BALANCE", j, "BALANCE"));
											odemeBilgileri.put("SUB_ACC_CODE", subAccCode);
											odemeBilgileri.put("MESSAGE_OID", spin.getAsString("MESSAGE_OID"));
											odemeBilgileri.setServiceName(MksServiceEnum.DIBS_CREATE_ODEME_BILGILERI_IK36);
											ServiceExecuter.executeInNewTx(odemeBilgileri);
										}
										session.flush();
									}
								}
							}
							session.flush();

							Query<?> query = session.createQuery("select vkid from VarantKiymetItfaDetay vkid where vkid.varantDescOid = :varantDescOid ");
							query.setParameter("varantDescOid", vd.getObjid());
							List vkidList = query.list();

							String memberIdFromOid = null;
							SP sdrMbrIdOidSP = RedemptionUtil.call_ACCOUNT_GET_MEMBER("", vd.getIsin().getMbrIdOid());
							if (sdrMbrIdOidSP.existsKey("MBR_ID"))
								memberIdFromOid = sdrMbrIdOidSP.getAsString("MBR_ID");

							spin.put("ISSUER_MBR_ID", memberIdFromOid);
							spin.put("MIC", "XIST");
							spin.put("ISIN", vd.getIsin().getIsin());
							spin.put("ITFA_TARIHI", MKKDateTimeUtil.formatAsMKKDate(vd.getItfaVadeTarihi()));
							spin.put("PURPOSE", RedemptionConstants.PURPOSE_IK36_BATCH);
							spin.put("SENDER_MEMBER", KSPConstants.MKK_CODE);
							spin.put("TYPE", KSPConstants.BATCH_MSG_TYPE);
							String[] isins = { "", "", "", "", "", "", "", "", "", "" };
							String[] ratios = { "", "", "", "", "", "", "", "", "", "" };
							String[] mics = { "", "", "", "", "", "", "", "", "", "" };

							for (int k = 0; k < vkidList.size() && k < 10; k++) {
								orderSum++;
								VarantKiymetItfaDetay vkid = (VarantKiymetItfaDetay) vkidList.get(k);
								isins[k] = RedemptionUtil.getIsinCode(vkid.getRedemptionIsinOid());
								ratios[k] = null == vkid.getRatio() ? "" : vkid.getRatio().toString();
								mics[k] = "XIST";
							}

							for (int k = 0; k < 10; k++) {
								spin.put("ISIN" + String.valueOf(k + 1), isins[k]);
								spin.put("ORAN" + String.valueOf(k + 1), ratios[k]);
								spin.put("MIC" + String.valueOf(k + 1), mics[k]);
							}
							RedemptionUtil.call_NOTIFICATION(spin, "1", RedemptionUtil._0000_errorCode, "İşlem başarıyla tamamlanmıştır.", true);
						}
					}
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			spin.put(KSPConstants.JOB_QUERY_SIZE, orderSum);
		}
		return spin;
	}

	/**
	 * t-1. gündeki old balances kayıtlarını isinmic'e göre döner
	 * 
	 * @throws KSPException
	 * 
	 * @throws ParseException
	 */
	public static SP getIsinMicOldBalances(String isinMicOid) throws KSPException {
		SP sp = null;
		Calendar calendar = Calendar.getInstance();
		calendar.add(Calendar.DATE, -1);

		try {
			Date balanceDate = MKKDateTimeUtil.parseMKKDateFormattedString(MKKDateTimeUtil.formatAsMKKDate(calendar.getTime()));
			sp = new SP().setServiceName(MksServiceEnum.DIBS_ITFA_GET_ISINMIC_OLD_BALANCES)
					.put("ISIN_MIC_OID", isinMicOid).put("BALANCE_DATE", MKKDateTimeUtil.formatAsMKKDate(balanceDate));
			sp = ServiceExecuter.execute(sp);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return sp;
	}

	/**
	 * t-1. gündeki balances kayıtlarını döner
	 * 
	 * @throws KSPException
	 * 
	 * @throws ParseException
	 */
	public static SP getIsinMicBalances(String isinMicOid) throws KSPException {
		SP sp = null;
		Calendar calendar = Calendar.getInstance();
		calendar.add(Calendar.DATE, -1);

		try {
			Date balanceDate = MKKDateTimeUtil.parseMKKDateFormattedString(MKKDateTimeUtil.formatAsMKKDate(calendar.getTime()));
			sp = RedemptionUtil.call_GET_ISIN_MIC_BALANCE_OF_INVESTORS_BY_DATE(isinMicOid, MKKDateTimeUtil.formatAsMKKDate(balanceDate));
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return sp;
	}

}