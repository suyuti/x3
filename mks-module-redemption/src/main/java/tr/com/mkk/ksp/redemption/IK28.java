package tr.com.mkk.ksp.redemption;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.instruction.orm.Instruction;
import tr.com.mkk.ksp.redemption.internal.RedemptionConstants;
import tr.com.mkk.ksp.redemption.internal.RedemptionUtil;
import tr.com.mkk.ksp.redemption.orm.OdemeYapilacakKiymet;
import tr.com.mkk.ksp.securities.orm.Isin;
import tr.com.mkk.ksp.securities.orm.IsinsMic;

/**
 *
 * Window - Preferences - Java - Code Style - Code Templates
 */
@Component(name = MksComponent.Redemption)
public class IK28 {
	/**
	 * Service Type : MKS service BATCH Service Name: DIBS_ITFA_IK28_BATCH
	 * 
	 * @throws KSPException
	 * @throws CSException Spect : http://confluence.mkk.com.tr/pages/viewpage.action?pageId= 12455025
	 */
	@MksService(serviceName = MksServiceEnum.DIBS_ITFA_IK28_BATCH)
	public SP process(SP spin) throws KSPException {

		SP spout = new SP();
		Session session = null;
		Iterator<?> it = null;
		SP odemeYapilacakKiymet = new SP();
		SP odemeBilgileri = new SP();
		int orderSum = 0;
		try {
			session = HibernateUtil.getSession();
			String detClassCode = null;

			if (spin.existsKey("ISLEM_TURU") && spin.existsKey("ISIN")) {
				SP isinSP = RedemptionUtil.call_GET_DEFINED_ISINMIC(new SP().put("ISIN", spin.getAsString("ISIN")));
				detClassCode = isinSP.getAsString("ISIN_MIC", 0, "DET_CLASS_CODE");
				if (!detClassCode.equals(KSPConstants.SECURITY_TYPE_CODE_GMS)) {
					odemeYapilacakKiymet.put("ISIN_MIC_OID", isinSP.getAsString("ISIN_MIC", 0, "ISIN_MIC_OID"));
					odemeYapilacakKiymet.put("VADE_TARIHI", new MKKDateTime(true).toDateString());
					odemeYapilacakKiymet.put("ISLEM_TURU", spin.getAsString("ISLEM_TURU"));
					odemeYapilacakKiymet.put("OP_STAT", RedemptionConstants.ODEME_YAPILACAK_KIYMET_GIRIS);
					odemeYapilacakKiymet.put("TCMB_RAPOR_FLAG", RedemptionConstants.TCMB_RAPOR_FLAG_TRUE);
					odemeYapilacakKiymet.setServiceName(MksServiceEnum.DIBS_CREATE_ODEME_YAPILACAK_KIYMET);
					SP oykSP = ServiceExecuter.executeInNewTx(odemeYapilacakKiymet);

					orderSum += RedemptionUtil.createOdemeBilgileri(spin.getAsString("MESSAGE_OID"), KSPConstants.SECURITY_CLASS_CODE_VDK, oykSP.getAsString("OYK_OID"));
				}
			}
			else {
				HashMap<String, String> isinMicMap = new HashMap<String, String>();
				SP temp = new SP();

				// TAKSITLI_ITFA listesinde Kıymet Sınıfı= “VDK” olan ve Ödeme
				// Tarihi = Güncel Tarih olan kıymetler bulunarak bu kıymetler için
				// DIBS_ODEME_YAPILACAK_KIYMET listesine aşağıdaki bilgiler ile yeni
				// kayıt eklenir.
				temp.setServiceName(MksServiceEnum.DIBS_MENKULKIYMET_GET_TAKSITLI_ITFA);
				temp.put("SEC_CLASS_CODE", KSPConstants.SECURITY_CLASS_CODE_VDK);
				temp.put("ODEME_TARIHI", new MKKDateTime(true).toDateString());
				temp = ServiceExecuter.execute(temp);

				for (int i = 0; i < temp.getSize("DC_LIST"); i++) {
					orderSum++;
					SP isinMicSp = new SP();
					isinMicSp.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
					isinMicSp.put("ISIN_OID", temp.getAsString("DC_LIST", i, "ISIN_OID"));
					isinMicSp.put("MIC", KSPConstants.MICS_XIST);
					isinMicSp = ServiceExecuter.execute(isinMicSp);

					detClassCode = isinMicSp.getAsString("DET_CLASS_CODE");

					odemeYapilacakKiymet.clear();
					if (!detClassCode.equals(KSPConstants.SECURITY_TYPE_CODE_GMS)) {

						RedemptionUtil.deleteOdemeYapilacakKiymet(isinMicSp.getAsString("ISIN_MIC_OID"), RedemptionConstants.ISLEM_TURU_TAKSITLI_ITFA,
								temp.getAsString("DC_LIST", i, "ODEME_TARIHI"), RedemptionConstants.ODEME_YAPILACAK_KIYMET_GIRIS);

						odemeYapilacakKiymet.put("ISIN_MIC_OID", isinMicSp.getAsString("ISIN_MIC_OID"));
						odemeYapilacakKiymet.put("VADE_TARIHI", temp.getAsString("DC_LIST", i, "ODEME_TARIHI"));
						odemeYapilacakKiymet.put("ISLEM_TURU", RedemptionConstants.ISLEM_TURU_TAKSITLI_ITFA);
						odemeYapilacakKiymet.put("OP_STAT", RedemptionConstants.ODEME_YAPILACAK_KIYMET_GIRIS);
						odemeYapilacakKiymet.put("TCMB_RAPOR_FLAG", RedemptionConstants.TCMB_RAPOR_FLAG_TRUE);
						odemeYapilacakKiymet.setServiceName(MksServiceEnum.DIBS_CREATE_ODEME_YAPILACAK_KIYMET);
						ServiceExecuter.executeInNewTx(odemeYapilacakKiymet);
					}
					isinMicMap.put(isinMicSp.getAsString("ISIN_MIC_OID"), isinMicSp.getAsString("ISIN_MIC_OID"));
				}

				// ISINS listesinde Kıymet Sınıfı= “VDK” olan ve Vade Tarihi= Güncel
				// Tarih olan kıymetler bulunarak
				// bu kıymetler için DIBS_ODEME_YAPILACAK_KIYMET listesine aşağıdaki
				// bilgiler ile yeni kayıt eklenir.
				temp = new SP();
				temp.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
				temp.put("SEC_CLASS_CODE", KSPConstants.SECURITY_CLASS_CODE_VDK);
				temp.put("VADE_TARIHI", new MKKDateTime(true).toDateString());
				temp = ServiceExecuter.execute(temp);

				for (int i = 0; i < temp.getSize("LIST"); i++) {
					orderSum++;

					if (!isinMicMap.containsKey(temp.getAsString("LIST", i, "ISIN_MIC_OID"))) {
						IsinsMic im = session.get(IsinsMic.class, temp.getAsString("LIST", i, "ISIN_MIC_OID"));
						if (!im.getIsin().getDetClassCode().equals(KSPConstants.SECURITY_TYPE_CODE_GMS)) {
							odemeYapilacakKiymet.clear();
							RedemptionUtil.deleteOdemeYapilacakKiymet(temp.getAsString("LIST", i, "ISIN_MIC_OID"), RedemptionConstants.ISLEM_TURU_ITFA,
									temp.getAsString("LIST", i, "VADESI"), RedemptionConstants.ODEME_YAPILACAK_KIYMET_GIRIS);

							odemeYapilacakKiymet.put("ISIN_MIC_OID", temp.getAsString("LIST", i, "ISIN_MIC_OID"));
							odemeYapilacakKiymet.put("VADE_TARIHI", temp.getAsString("LIST", i, "VADESI"));
							odemeYapilacakKiymet.put("ISLEM_TURU", RedemptionConstants.ISLEM_TURU_ITFA);
							odemeYapilacakKiymet.put("OP_STAT", RedemptionConstants.ODEME_YAPILACAK_KIYMET_GIRIS);
							odemeYapilacakKiymet.put("TCMB_RAPOR_FLAG", RedemptionConstants.TCMB_RAPOR_FLAG_TRUE);
							odemeYapilacakKiymet.setServiceName(MksServiceEnum.DIBS_CREATE_ODEME_YAPILACAK_KIYMET);
							ServiceExecuter.executeInNewTx(odemeYapilacakKiymet);
						}
					}
				}

				// VDMK_COUPON_DESC listesinde Kıymet Sınıfı= “VDK” olan ve Faiz
				// Ödeme Tarihi = Güncel Tarih olan
				// kıymetler bulunarak bu kıymetler için DIBS_ODEME_YAPILACAK_KIYMET
				// listesine aşağıdaki bilgiler
				// ile yeni kayıt eklenir.

				temp = new SP();
				temp.setServiceName(MksServiceEnum.DIBS_MENKULKIYMET_GET_VDDMK_COUPON_BY_SECCLASS_FAIZODEME_TARIHI);
				temp.put("SEC_CLASS_CODE", KSPConstants.SECURITY_CLASS_CODE_VDK);
				temp.put("FAIZ_ODEME_TARIHI", new MKKDateTime(true).toDateString());
				temp = ServiceExecuter.execute(temp);

				for (int i = 0; i < temp.getSize("DC_LIST"); i++) {
					orderSum++;
					SP isinMicSp = new SP();
					isinMicSp.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
					isinMicSp.put("ISIN_OID", temp.getAsString("DC_LIST", i, "ISIN_OID"));
					isinMicSp.put("MIC", KSPConstants.MICS_XIST);
					isinMicSp = ServiceExecuter.execute(isinMicSp);

					detClassCode = isinMicSp.getAsString("DET_CLASS_CODE");

					if (!detClassCode.equals(KSPConstants.SECURITY_TYPE_CODE_GMS)) {
						odemeYapilacakKiymet.clear();
						RedemptionUtil.deleteOdemeYapilacakKiymet(isinMicSp.getAsString("ISIN_MIC_OID"), RedemptionConstants.ISLEM_TURU_KUPON,
								temp.getAsString("DC_LIST", i, "FAIZ_ODEME_TARIHI"), RedemptionConstants.ODEME_YAPILACAK_KIYMET_GIRIS);
						odemeYapilacakKiymet.put("ISIN_MIC_OID", isinMicSp.getAsString("ISIN_MIC_OID"));
						odemeYapilacakKiymet.put("VADE_TARIHI", temp.getAsString("DC_LIST", i, "FAIZ_ODEME_TARIHI"));
						odemeYapilacakKiymet.put("ISLEM_TURU", RedemptionConstants.ISLEM_TURU_KUPON);
						odemeYapilacakKiymet.put("OP_STAT", RedemptionConstants.ODEME_YAPILACAK_KIYMET_GIRIS);
						odemeYapilacakKiymet.put("TCMB_RAPOR_FLAG", RedemptionConstants.TCMB_RAPOR_FLAG_TRUE);
						odemeYapilacakKiymet.setServiceName(MksServiceEnum.DIBS_CREATE_ODEME_YAPILACAK_KIYMET);
						ServiceExecuter.executeInNewTx(odemeYapilacakKiymet);
					}
				}
				Query<?> query = session.createQuery("select oyk from OdemeYapilacakKiymet oyk  " +
						"where oyk.vadeTarihi = to_date(:vadeTarihi, 'YYYYMMDD') " +
						"and oyk.opStat = :opStat ");
				query.setParameter("vadeTarihi", new MKKDateTime(true).toDateString());
				query.setParameter("opStat", RedemptionConstants.ODEME_YAPILACAK_KIYMET_GIRIS);
				it = query.iterate();

				String rhnaOid = RedemptionUtil.getSubAccountOidFromCode(KSPConstants.REHIN_ALINAN_KIYMETLER);
				String rhnvOid = RedemptionUtil.getSubAccountOidFromCode(KSPConstants.REHIN_VERILEN_KIYMETLER);

				while (it.hasNext()) {
					orderSum++;
					OdemeYapilacakKiymet oyk = (OdemeYapilacakKiymet) it.next();
					String isinMicOid = oyk.getIsinMicOid();
					IsinsMic isinMic = session.get(IsinsMic.class, isinMicOid);

					detClassCode = isinMic.getIsin().getDetClassCode();

					if (!detClassCode.equals(KSPConstants.SECURITY_TYPE_CODE_GMS)) {

						SP secClassSp = RedemptionUtil.call_SECURITIES_GET_SEC_CLASS_BY_ISIN_MIC_OID(isinMicOid);

						if (secClassSp.existsKey("SEC_CLASS_CODE") && secClassSp.getAsString("SEC_CLASS_CODE").equals(KSPConstants.SECURITY_CLASS_CODE_VDK)) {
							IsinsMic im = session.get(IsinsMic.class, isinMicOid);
							Isin isin = im.getIsin();
							String ihracMbrIdOid = isin.getMbrIdOid();
							String secTypeCodeOid = ServiceExecuter.execute(new SP()
									.setServiceName(MksServiceEnum.SEC_GET_SEC_TYPE).put("SEC_CODE", isin.getDetClassCode())).getAsString("SEC_TYPE_OID");

							RedemptionUtil.call_UPDATE_ISINMIC_SEC_STAT(isinMicOid, KSPConstants.KIYMET_MKK_GECICI_ISLM_YAPAMAZ,
									spin.getAsString("MESSAGE_OID"), true);

							RedemptionUtil.updateEngineIsinMicSecStat(isinMicOid, KSPConstants.KIYMET_MKK_GECICI_ISLM_YAPAMAZ);

							cancelInstructionsByIsinMicOid(isinMicOid, spin.getAsString("MESSAGE_OID"));

							RedemptionUtil.deleteOdemeBilgileri(oyk.getObjid());

							MKKDateTime today = new MKKDateTime(true);
							SP spInvestorIsinBalances = RedemptionUtil.call_GET_ISIN_MIC_BALANCE_OF_INVESTORS_BY_DATE(isinMicOid, MKKDateTimeUtil.addDays(today, -1).toString());

							for (int i = 0; i < spInvestorIsinBalances.getSize("BALANCE"); i++) {
								odemeBilgileri.clear();
								odemeBilgileri.put("ISIN_MIC_OID", isinMicOid);
								odemeBilgileri.put("OYK_OID", oyk.getObjid());
								odemeBilgileri.put("CSD_ACC_ID_OID", spInvestorIsinBalances.getAsString("BALANCE", i, "ACCOUNT_OID"));
								odemeBilgileri.put("SUB_ACC_ID_OID", spInvestorIsinBalances.getAsString("BALANCE", i, "SUBACCOUNT_OID"));
								odemeBilgileri.put("ADD_DEF_CODE_OID", spInvestorIsinBalances.getAsString("BALANCE", i, "ADD_DEF_CODE_OID"));
								odemeBilgileri.put("ACCOUNT_CLASS", RedemptionUtil
										.call_ACCOUNT_GET_ACCOUNT(spInvestorIsinBalances.getAsString("BALANCE", i, "ACCOUNT_OID")).getAsString("ACC_CLASS"));
								odemeBilgileri.put("BALANCE", spInvestorIsinBalances.getAsString("BALANCE", i, "BALANCE"));
								odemeBilgileri.put("SEC_TYPE_CODE_OID", secTypeCodeOid);
								odemeBilgileri.put("IHRAC_MBR_ID_OID", ihracMbrIdOid);
								odemeBilgileri.put("RHNA_OID", rhnaOid);
								odemeBilgileri.put("RHNV_OID", rhnvOid);
								odemeBilgileri.put("MESSAGE_OID", spin.getAsString("MESSAGE_OID"));
								odemeBilgileri.setServiceName(MksServiceEnum.DIBS_CREATE_ODEME_BILGILERI);
								ServiceExecuter.executeInNewTx(odemeBilgileri);
							}
						}
						HibernateUtil.evict(oyk);
					}
				}
			}

			// Ödeme yapılacak hesapların belirlenmesi için ;
			// DIBS_ODEME_YAPILACAK_KIYMET listesinde
			// Vade Tarihi= Güncel Tarih ve Durum Kodu = “GR” olan kayıtlar için
			// aşağıdaki işlemler yapılır.

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			spin.put(KSPConstants.JOB_QUERY_SIZE, orderSum);
		}
		return spout;
	}

	public static SP cancelInstructionsByIsinMicOid(String isinMicOid, String msgIdOid) throws KSPException {
		SP spout = new SP();
		Session session = null;
		try {
			session = HibernateUtil.getSession();

			Query<?> query = session.createQuery("select inst from Instruction inst " +
					" where inst.isinsMicOid =:isinMicOid " +
					" and inst.instStat not in ('IK', 'OK') " +
					" and :date <= concat(to_char(inst.vlEndDate,'yyyymmdd'),to_char(inst.vlEndTime)) ");
			query.setParameter("isinMicOid", isinMicOid);
			query.setParameter("date", new MKKDateTime().toDateTimeString());
			List<?> list = query.list();
			for (int i = 0; i < list.size(); i++) {
				Instruction ins = (Instruction) list.get(i);
				SP temp = new SP();
				temp.setServiceName(MksServiceEnum.MKK_INST_CANCEL_ONLY_INSTRUCTION);
				temp.put("MKK_INST_CANCEL_OID", ins.getObjid());
				temp.put("MKK_INST_CANCEL_TYPE", KSPConstants.KALAN_IPTAL);
				temp.put("MKK_INST_MSG_ID_OID", msgIdOid);
				ServiceExecuter.execute(temp);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spout;
	}

}