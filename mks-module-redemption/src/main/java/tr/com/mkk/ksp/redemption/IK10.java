package tr.com.mkk.ksp.redemption;

import java.math.BigDecimal;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.dibs.orm.DibsTCMBMKKBakiye;
import tr.com.mkk.ksp.redemption.internal.RedemptionConstants;
import tr.com.mkk.ksp.redemption.internal.RedemptionUtil;
import tr.com.mkk.ksp.redemption.orm.OdemeYapilacakKiymet;
import tr.com.mkk.ksp.redemption.orm.OdemeYapilacakKiymetMiktari;
import tr.com.mkk.ksp.redemption.orm.TCMBBilgileri;

@Component(name = MksComponent.Redemption)
public class IK10 implements KSPConstants, ErrorConstants {

	@MksService(serviceName = MksServiceEnum.EMKT_IK10_IDENTIFY_ITFA_HOLDERS)
	public SP identifyItfaHolders(SP spIn) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			String odemeYapilacakKiymetOid = spIn.getAsString("ODEME_YAPILACAK_KIYMET_OID");
			String msgIdOid = spIn.getAsString("MESSAGE_OID");
			OdemeYapilacakKiymet odemeYapilacakKiymet = RedemptionUtil.getOdemeYapilacakKiymet(odemeYapilacakKiymetOid);
			String isinMicOid = odemeYapilacakKiymet.getIsinMicOid();
			String currencyCodeOid = RedemptionUtil.call_SECURITIES_GET_DEFINED_ISIN_MIC(isinMicOid).getAsString("CURR_CODE_OID");
			String currency = RedemptionUtil.getCurrencyCode(isinMicOid, currencyCodeOid);
			String takasEftOid = RedemptionUtil.call_ACCOUNT_GET_BANK_BY_EFT_CODE(TAKASBANK_EFT_CODE).getAsString("BANK_OID");

			String odemeYapilacakHesapNo = RedemptionUtil.call_MB_GET_CORRBANK_ACCOUNT_BY_ACC_CLASS_AND_EXCHANGE_CODE("14", currency)
					.getAsString("ACCOUNT_NO");

			SP spBranch = RedemptionUtil.call_ACCOUNT_GET_BANK_BRANCH(TAKASBANK_EFT_CODE, MKK_BANK_BRANCH_CODE);
			String mkkBranchOid = spBranch.getAsString("BANK_BRANCH_OID");
			SP balanceSP = RedemptionUtil.call_GET_ISIN_MIC_BALANCE_OF_MEMBERS(isinMicOid);
			DibsTCMBMKKBakiye tcmbBakiye = RedemptionUtil.getTcmbRecord(isinMicOid, new MKKDateTime(true).toDateString());
			boolean hasError = false;
			if (null == tcmbBakiye)
				hasError = true;

			BigDecimal totalIsinMicBalance = BigDecimal.valueOf(0);

			for (int i = 0; i < balanceSP.getSize("BALANCE"); i++) {
				if (balanceSP.get("BALANCE", i, "BALANCE").toBigDecimal().compareTo(BigDecimal.valueOf(0)) > 0)
					if (!RedemptionUtil.call_ACCOUNT_GET_MEMBER("", balanceSP.getAsString("BALANCE", i, "MEMBER_ID_OID")).getAsString("MBR_ID")
							.equals(TCMB_CODE))
						totalIsinMicBalance = totalIsinMicBalance.add(balanceSP.get("BALANCE", i, "BALANCE").toBigDecimal());
			}

			if (hasError == false) {

				if (totalIsinMicBalance.compareTo(tcmbBakiye.getKalanMiktar()) != 0) {
					SP notifSP = new SP();
					if (odemeYapilacakKiymet.getIslemTuru().equals(RedemptionConstants.ISLEM_TURU_KUPON))
						notifSP.put("PURPOSE", RedemptionConstants.PURPOSE_DIBS_RECONCILIATION_ERROR_NOTIF_FOR_COUPON_PAYMENT);
					else
						notifSP.put("PURPOSE", RedemptionConstants.PURPOSE_DIBS_RECONCILIATION_ERROR_NOTIF_FOR_REDEMPTION);
					notifSP.put("TYPE", KSPConstants.ITFA);
					notifSP.put("ISIN", RedemptionUtil.getIsinByIsinMicOid(isinMicOid).getIsin());
					notifSP.put("ISIN_MIC_OID", isinMicOid);
					notifSP.put("PROCESS_TYPE", odemeYapilacakKiymet.getIslemTuru());
					notifSP.put("KALAN_MIKTAR", tcmbBakiye.getKalanMiktar());
					notifSP.put("TOTAL_KIYMET_BAKIYESI", totalIsinMicBalance);
					notifSP.put("FARK", totalIsinMicBalance.compareTo(tcmbBakiye.getKalanMiktar()) > 0
							? totalIsinMicBalance.subtract(tcmbBakiye.getKalanMiktar()) : tcmbBakiye.getKalanMiktar().subtract(totalIsinMicBalance));
					RedemptionUtil.call_NOTIFICATION(notifSP, "1", ErrorConstants._0000_errorCode, "", true);
					throw new KSPException(ErrorConstants.IK67_errorCode, "");
				}
			}

			RedemptionUtil.call_UPDATE_ISINMIC_SEC_STAT(isinMicOid, KIYMET_MKK_GECICI_ISLM_YAPAMAZ, msgIdOid, true);
			RedemptionUtil.call_CANCEL_WAITING_ONLY_INSTRUCTIONS(isinMicOid, spIn.getAsString("MESSAGE_OID"));
			BigDecimal totalAmount = BigDecimal.valueOf(0);
			for (int i = 0; i < balanceSP.getSize("BALANCE"); i++) {
				BigDecimal amount = balanceSP.get("BALANCE", i, "BALANCE").toBigDecimal();

				SP spMember = RedemptionUtil.call_ACCOUNT_GET_MEMBER("", balanceSP.getAsString("BALANCE", i, "MEMBER_ID_OID"));

				if (!(amount.compareTo(new BigDecimal("0")) > 0) || spMember.getAsString("MBR_ID").equals(TCMB_CODE))
					continue;

				totalAmount = totalAmount.add(amount);
				String uyeTipi = spMember.getAsString("MBR_TYPE_CODE");
				String uyeTuru = spMember.getAsString("MBR_CLASS_CODE");
				String eftOid = spMember.getAsString("EMKT_BANK_CODE_OID");
				String bankOid = eftOid;
				String odemeYapHesapNo = "0";

				if ((uyeTuru.equals(DIGER) && (uyeTipi.equals(TAKAS)))) {
					bankOid = eftOid;
				}
				else if (uyeTuru.equals(ARACI_KURULUS) && ((uyeTipi.equals(BANKA)) || uyeTipi.equals(KATILIM_BANKASI))) {
					if (null != eftOid) {
						bankOid = eftOid;
					}
					else {
						bankOid = takasEftOid;
						odemeYapHesapNo = odemeYapilacakHesapNo;
					}
				}
				else if (uyeTuru.equals(ARACI_KURULUS) && uyeTipi.equals(YMSK)) {
					if (StringUtils.equals(takasEftOid, eftOid)) {
						bankOid = takasEftOid;
						odemeYapHesapNo = odemeYapilacakHesapNo;
					}
				}
				else {
					bankOid = takasEftOid;
					odemeYapHesapNo = odemeYapilacakHesapNo;
				}
				TCMBBilgileriGuncelle(amount, bankOid, mkkBranchOid, odemeYapHesapNo, odemeYapilacakKiymet);
			}
			List kiymetMiktarlari = RedemptionUtil.getOdemeYapilacakKiymetMiktari(odemeYapilacakKiymet.getObjid());
			BigDecimal toplamMiktar = new BigDecimal(0);
			for (int i = 0; i < kiymetMiktarlari.size(); i++) {
				OdemeYapilacakKiymetMiktari oykm = (OdemeYapilacakKiymetMiktari) kiymetMiktarlari.get(i);
				toplamMiktar = toplamMiktar.add(oykm.getMiktar());
			}
			if (totalAmount.compareTo(toplamMiktar) == 0) {
				odemeYapilacakKiymet.setTcmbRaporFlag(RedemptionConstants.TCMB_RAPOR_FLAG_TRUE);
				session.update(odemeYapilacakKiymet);
			}
			else {
				odemeYapilacakKiymet.setTcmbRaporFlag(RedemptionConstants.TCMB_RAPOR_FLAG_FALSE);
				session.update(odemeYapilacakKiymet);
			}
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return null;
	}

	private static void TCMBBilgileriGuncelle(BigDecimal nominal, String bankOid, String bankBranchoid, String hesapNo,
			OdemeYapilacakKiymet odemeYapilacakKiymet) throws Exception {
		Session session = HibernateUtil.getSession();
		Query<?> query = session.createQuery("select tcmbBil from TCMBBilgileri as tcmbBil " +
				"where tcmbBil.odemeYapilacakKiymet.objid = :odemeYapilacakKiymetOid " +
				"and tcmbBil.bankOid = :bankOid " +
				"and tcmbBil.bankBranchOid = :bankBranchOid " +
				"and tcmbBil.hesapNo = :hesapNo ");
		query.setParameter("odemeYapilacakKiymetOid", odemeYapilacakKiymet.getObjid());
		query.setParameter("bankOid", bankOid);
		query.setParameter("bankBranchOid", bankBranchoid);
		query.setParameter("hesapNo", hesapNo);
		List list = query.list();
		TCMBBilgileri tcmbBilgileri = null;
		boolean updateTCMBBilgileri = false;
		if (list.size() > 0) {
			tcmbBilgileri = (TCMBBilgileri) list.get(0);
			updateTCMBBilgileri = true;
		}
		else {
			tcmbBilgileri = new TCMBBilgileri();
		}
		tcmbBilgileri.setOdemeYapilacakKiymet(odemeYapilacakKiymet);
		tcmbBilgileri.setIsinMicOid(odemeYapilacakKiymet.getIsinMicOid());
		tcmbBilgileri.setVadeTarihi(odemeYapilacakKiymet.getVadeTarihi());
		tcmbBilgileri.setIslemTuru(odemeYapilacakKiymet.getIslemTuru());
		tcmbBilgileri.setBankOid(bankOid);
		tcmbBilgileri.setBankBranchOid(bankBranchoid);
		tcmbBilgileri.setHesapNo(hesapNo);
		if (updateTCMBBilgileri) {
			tcmbBilgileri.setToplamNominal(tcmbBilgileri.getToplamNominal().add(nominal));
			session.update(tcmbBilgileri);
		}
		else {
			tcmbBilgileri.setToplamNominal(nominal);
			session.save(tcmbBilgileri);
		}
		session.flush();
	}
}