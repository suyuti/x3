package tr.com.mkk.ksp.redemption;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.redemption.internal.RedemptionConstants;
import tr.com.mkk.ksp.redemption.internal.RedemptionUtil;
import tr.com.mkk.ksp.redemption.orm.OdemeYapilacakKiymet;
import tr.com.mkk.ksp.redemption.orm.OdemeYapilacakKiymetMiktari;
import tr.com.mkk.ksp.redemption.orm.TCMBBilgileri;
import tr.com.mkk.ksp.securities.orm.IsinsMic;

@Component(name = MksComponent.Redemption)
public class IK60 implements KSPConstants, ErrorConstants {

	@MksService(serviceName = MksServiceEnum.DIBS_ITFA_IK60_PAYMENT)
	public SP newDibsCouponPaymentIsin(SP spIn) throws KSPException {
		SP spOut = new SP();
		Session session = null;
		String isins = null;
		int orderSum = 0;
		try {
			Date tomorrow = MKKDateTimeUtil.addDays(1).getTime();

			session = HibernateUtil.getSession();
			if (spIn.existsKey("ISIN"))
				isins = RedemptionUtil.splitText(spIn.getAsString("ISIN"));

			String s = ("select im from  " +
					"SecClasses sc, " +
					"IsinsMic im, " +
					"SecType st " +
					"where im.isin.vadesi = :tomorrow " +
					"and sc.secClassCode ='DB' " +
					"and st.secTypeCode = im.isin.detClassCode " +
					"and st.secClassCodeOid = sc.objid ");
			if (spIn.existsKey("ISIN"))
				s += " and im.isin.isin in(" + isins + ") ";

			Query<?> query = session.createQuery(s);
			query.setParameter("tomorrow", tomorrow);

			List<?> list = query.list();
			orderSum += list.size();
			process(list, spIn, RedemptionConstants.ISLEM_TURU_ITFA);

			String str = ("select im from  " +
					"SecClasses sc, " +
					"IsinsMic im, " +
					"DIBSCoupon dc, " +
					"SecType st " +
					"where dc.faizOdemeTarihi = :tomorrow " +
					"and sc.secClassCode ='DB' " +
					"and st.secTypeCode = im.isin.detClassCode " +
					"and dc.isinOid = im.isin.objid " +
					"and st.secClassCodeOid = sc.objid ");
			if (spIn.existsKey("ISIN"))
				str += " and im.isin.isin in(" + isins + ") ";

			Query q = session.createQuery(str);
			q.setDate("tomorrow", tomorrow);

			list = q.list();
			orderSum += list.size();
			process(list, spIn, RedemptionConstants.ISLEM_TURU_KUPON);
		}
		catch (KSPException e) {
			throw e;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		spIn.put(KSPConstants.JOB_QUERY_SIZE, orderSum);

		return spOut;
	}

	public SP process(List list, SP spIn, String islemTuru) throws KSPException {
		SP spOut = new SP();
		Session session = null;
		String isinMicOid = "";
		OdemeYapilacakKiymet odemeYapKiymet = null;
		SP spBranch = RedemptionUtil.call_ACCOUNT_GET_BANK_BRANCH(TAKASBANK_EFT_CODE, MKK_BANK_BRANCH_CODE);
		String mkkBranchOid = spBranch.getAsString("BANK_BRANCH_OID");
		String msgIdOid = spIn.getAsString("MESSAGE_OID");
		try {
			session = HibernateUtil.getSession();

			for (int k = 0; k < list.size(); k++) {
				IsinsMic im = (IsinsMic) list.get(k);
				isinMicOid = im.getObjid();

				odemeYapKiymet = new OdemeYapilacakKiymet();
				odemeYapKiymet.setIsinMicOid(isinMicOid);
				odemeYapKiymet.setVadeTarihi(MKKDateTimeUtil.parseMKKDateFormattedString(MKKDateTimeUtil.addDays(1).toDateString()));
				Date date = MKKDateTimeUtil.parseMKKDateFormattedString(new MKKDateTime(true).toDateString());
				odemeYapKiymet.setMesajTarihi(date);
				odemeYapKiymet.setIslemTuru(islemTuru);
				odemeYapKiymet.setOpStat("GR");
				odemeYapKiymet.setTcmbRaporFlag(RedemptionConstants.TCMB_RAPOR_FLAG_FALSE);
				odemeYapKiymet.setRefNo(RedemptionUtil.generateReferenceNo(RedemptionConstants.SEQUENCE_ODEME_YAPILACAK_KIYMET));

				session.save(odemeYapKiymet);
				session.flush();

				String currencyCodeOid = RedemptionUtil.call_SECURITIES_GET_DEFINED_ISIN_MIC(isinMicOid).getAsString("CURR_CODE_OID");
				String currency = RedemptionUtil.getCurrencyCode(isinMicOid, currencyCodeOid);
				String takasEftOid = RedemptionUtil.call_ACCOUNT_GET_BANK_BY_EFT_CODE(TAKASBANK_EFT_CODE).getAsString("BANK_OID");
				String odemeYapilacakHesapNo = RedemptionUtil.call_MB_GET_CORRBANK_ACCOUNT_BY_ACC_CLASS_AND_EXCHANGE_CODE("14", currency)
						.getAsString("ACCOUNT_NO");

				SP balanceSP = RedemptionUtil.call_GET_ISIN_MIC_BALANCE_OF_MEMBERS(isinMicOid);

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
					TCMBBilgileriGuncelle(amount, bankOid, mkkBranchOid, odemeYapHesapNo, odemeYapKiymet);
				}
				OdemeYapilacakKiymetMiktari kiymetMiktari = new OdemeYapilacakKiymetMiktari();
				kiymetMiktari.setDepoKodu(RedemptionConstants.IK60_DEPO_KODU);
				kiymetMiktari.setMiktar(totalAmount);
				kiymetMiktari.setOdemeYapilacakKiymet(odemeYapKiymet);
				session.save(kiymetMiktari);
				session.flush();
				List<?> kiymetMiktarlari = RedemptionUtil.getOdemeYapilacakKiymetMiktari(odemeYapKiymet.getObjid());
				BigDecimal toplamMiktar = new BigDecimal(0);
				for (int i = 0; i < kiymetMiktarlari.size(); i++) {
					OdemeYapilacakKiymetMiktari oykm = (OdemeYapilacakKiymetMiktari) kiymetMiktarlari.get(i);
					toplamMiktar = toplamMiktar.add(oykm.getMiktar());
				}
				if (totalAmount.compareTo(toplamMiktar) == 0) {
					odemeYapKiymet.setTcmbRaporFlag(RedemptionConstants.TCMB_RAPOR_FLAG_TRUE);
					session.update(odemeYapKiymet);
				}
				else {
					odemeYapKiymet.setTcmbRaporFlag(RedemptionConstants.TCMB_RAPOR_FLAG_FALSE);
					session.update(odemeYapKiymet);
				}
				session.flush();
			}
		}
		catch (KSPException e) {
			throw e;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spOut;
	}

	public static void TCMBBilgileriGuncelle(BigDecimal nominal, String bankOid, String bankBranchoid, String hesapNo,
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
		List<?> list = query.list();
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
