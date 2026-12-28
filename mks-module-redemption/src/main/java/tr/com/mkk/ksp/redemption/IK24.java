package tr.com.mkk.ksp.redemption;

import java.util.HashMap;

import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.redemption.internal.RedemptionConstants;
import tr.com.mkk.ksp.redemption.internal.RedemptionUtil;

@Component(name = MksComponent.Redemption)
public class IK24 {

	/**
	 * DIBS_ITFA_PROCESS_IDENTIFY_ITFA_HOLDERS
	 * 
	 * @throws KSPException
	 *
	 *             Window - Preferences - Java - Code Style - Code Templates
	 */

	@MksService(serviceName = MksServiceEnum.DIBS_ITFA_PROCESS_IDENTIFY_ITFA_HOLDERS)
	public SP processIdentifyItfaHolders(SP spin) throws KSPException {
		SP spout = new SP();
		SP odemeYapilacakKiymet = new SP();
		int orderSum = 0;
		try {
			SP oykSP;
			if (spin.existsKey("ISLEM_TURU") && spin.existsKey("ISIN")) {
				odemeYapilacakKiymet.put("ISIN_MIC_OID", RedemptionUtil.call_GET_DEFINED_ISINMIC(new SP().put("ISIN", spin.getAsString("ISIN"))).getAsString("ISIN_MIC", 0, "ISIN_MIC_OID"));
				odemeYapilacakKiymet.put("VADE_TARIHI", new MKKDateTime(true).toDateString());
				odemeYapilacakKiymet.put("ISLEM_TURU", spin.getAsString("ISLEM_TURU"));
				odemeYapilacakKiymet.put("OP_STAT", RedemptionConstants.ODEME_YAPILACAK_KIYMET_GIRIS);
				odemeYapilacakKiymet.put("TCMB_RAPOR_FLAG", RedemptionConstants.TCMB_RAPOR_FLAG_TRUE);
				odemeYapilacakKiymet.setServiceName(MksServiceEnum.DIBS_CREATE_ODEME_YAPILACAK_KIYMET);
				oykSP = ServiceExecuter.executeInNewTx(odemeYapilacakKiymet);

				RedemptionUtil.createOdemeBilgileri(spin.getAsString("MESSAGE_OID"), KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL, oykSP.getAsString("OYK_OID"));
			}
			else {
				SP temp = new SP();
				HashMap<String, String> isinMicMap = new HashMap<String, String>();

				temp.setServiceName(MksServiceEnum.DIBS_MENKULKIYMET_GET_TAKSITLI_ITFA);
				temp.put("SEC_CLASS_CODE", KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL);
				temp.put("ODEME_TARIHI", new MKKDateTime(true).toDateString());
				temp = ServiceExecuter.execute(temp);

				for (int i = 0; i < temp.getSize("DC_LIST"); i++) {
					orderSum++;
					SP isinMicSp = new SP();
					isinMicSp.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
					isinMicSp.put("ISIN_OID", temp.getAsString("DC_LIST", i, "ISIN_OID"));
					isinMicSp.put("MIC", KSPConstants.MICS_XIST);
					isinMicSp = ServiceExecuter.execute(isinMicSp);

					odemeYapilacakKiymet.clear();
					RedemptionUtil.deleteOdemeYapilacakKiymet(isinMicSp.getAsString("ISIN_MIC_OID"), RedemptionConstants.ISLEM_TURU_TAKSITLI_ITFA,
							temp.getAsString("DC_LIST", i, "ODEME_TARIHI"), RedemptionConstants.ODEME_YAPILACAK_KIYMET_GIRIS);
					odemeYapilacakKiymet.put("ISIN_MIC_OID", isinMicSp.getAsString("ISIN_MIC_OID"));
					odemeYapilacakKiymet.put("VADE_TARIHI", temp.getAsString("DC_LIST", i, "ODEME_TARIHI"));
					odemeYapilacakKiymet.put("ISLEM_TURU", RedemptionConstants.ISLEM_TURU_TAKSITLI_ITFA);
					odemeYapilacakKiymet.put("OP_STAT", RedemptionConstants.ODEME_YAPILACAK_KIYMET_GIRIS);
					odemeYapilacakKiymet.put("TCMB_RAPOR_FLAG", RedemptionConstants.TCMB_RAPOR_FLAG_TRUE);
					odemeYapilacakKiymet.setServiceName(MksServiceEnum.DIBS_CREATE_ODEME_YAPILACAK_KIYMET);
					oykSP = ServiceExecuter.executeInNewTx(odemeYapilacakKiymet);

					isinMicMap.put(isinMicSp.getAsString("ISIN_MIC_OID"), isinMicSp.getAsString("ISIN_MIC_OID"));

					RedemptionUtil.updateEngineIsinMicSecStat(isinMicSp.getAsString("ISIN_MIC_OID"), KSPConstants.PASIF);

					RedemptionUtil.createOdemeBilgileri(spin.getAsString("MESSAGE_OID"), KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL, oykSP.getAsString("OYK_OID"));
				}

				temp = new SP();
				temp.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
				temp.put("SEC_CLASS_CODE", KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL);
				temp.put("VADE_TARIHI", new MKKDateTime(true).toDateString());
				temp = ServiceExecuter.execute(temp);

				for (int i = 0; i < temp.getSize("LIST"); i++) {

					if (!isinMicMap.containsKey(temp.getAsString("LIST", i, "ISIN_MIC_OID"))) {
						orderSum++;
						odemeYapilacakKiymet.clear();
						RedemptionUtil.deleteOdemeYapilacakKiymet(temp.getAsString("LIST", i, "ISIN_MIC_OID"), RedemptionConstants.ISLEM_TURU_ITFA,
								temp.getAsString("LIST", i, "VADESI"), RedemptionConstants.ODEME_YAPILACAK_KIYMET_GIRIS);
						odemeYapilacakKiymet.put("ISIN_MIC_OID", temp.getAsString("LIST", i, "ISIN_MIC_OID"));
						odemeYapilacakKiymet.put("VADE_TARIHI", temp.getAsString("LIST", i, "VADESI"));
						odemeYapilacakKiymet.put("ISLEM_TURU", RedemptionConstants.ISLEM_TURU_ITFA);
						odemeYapilacakKiymet.put("OP_STAT", RedemptionConstants.ODEME_YAPILACAK_KIYMET_GIRIS);
						odemeYapilacakKiymet.put("TCMB_RAPOR_FLAG", RedemptionConstants.TCMB_RAPOR_FLAG_TRUE);
						odemeYapilacakKiymet.setServiceName(MksServiceEnum.DIBS_CREATE_ODEME_YAPILACAK_KIYMET);
						oykSP = ServiceExecuter.executeInNewTx(odemeYapilacakKiymet);

						RedemptionUtil.createOdemeBilgileri(spin.getAsString("MESSAGE_OID"), KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL, oykSP.getAsString("OYK_OID"));
					}
				}

				temp = new SP();
				temp.setServiceName(MksServiceEnum.DIBS_MENKULKIYMET_GET_DIBS_COUPONS_BY_SECCLASS_FAIZODEME_TARIHI);
				temp.put("SEC_CLASS_CODE", KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL);
				temp.put("FAIZ_ODEME_TARIHI", new MKKDateTime(true).toDateString());
				temp = ServiceExecuter.execute(temp);

				for (int i = 0; i < temp.getSize("DC_LIST"); i++) {
					orderSum++;
					SP isinMicSp = new SP();
					isinMicSp.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
					isinMicSp.put("ISIN_OID", temp.getAsString("DC_LIST", i, "ISIN_OID"));
					isinMicSp.put("MIC", KSPConstants.MICS_XIST);
					isinMicSp = ServiceExecuter.execute(isinMicSp);

					odemeYapilacakKiymet.clear();
					RedemptionUtil.deleteOdemeYapilacakKiymet(isinMicSp.getAsString("ISIN_MIC_OID"), RedemptionConstants.ISLEM_TURU_KUPON,
							temp.getAsString("DC_LIST", i, "FAIZ_ODEME_TARIHI"), RedemptionConstants.ODEME_YAPILACAK_KIYMET_GIRIS);
					odemeYapilacakKiymet.put("ISIN_MIC_OID", isinMicSp.getAsString("ISIN_MIC_OID"));
					odemeYapilacakKiymet.put("VADE_TARIHI", temp.getAsString("DC_LIST", i, "FAIZ_ODEME_TARIHI"));
					odemeYapilacakKiymet.put("ISLEM_TURU", RedemptionConstants.ISLEM_TURU_KUPON);
					odemeYapilacakKiymet.put("OP_STAT", RedemptionConstants.ODEME_YAPILACAK_KIYMET_GIRIS);
					odemeYapilacakKiymet.put("TCMB_RAPOR_FLAG", RedemptionConstants.TCMB_RAPOR_FLAG_TRUE);
					odemeYapilacakKiymet.setServiceName(MksServiceEnum.DIBS_CREATE_ODEME_YAPILACAK_KIYMET);
					oykSP = ServiceExecuter.executeInNewTx(odemeYapilacakKiymet);

					RedemptionUtil.createOdemeBilgileri(spin.getAsString("MESSAGE_OID"), KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL, oykSP.getAsString("OYK_OID"));
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			spin.put(KSPConstants.JOB_QUERY_SIZE, orderSum);
		}
		return spout;
	}
}