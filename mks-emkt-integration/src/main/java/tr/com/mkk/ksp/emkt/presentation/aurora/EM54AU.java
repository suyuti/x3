package tr.com.mkk.ksp.emkt.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.emkt.internal.EmktConstants;

public class EM54AU extends AuroraScreenUI {

	/**
	 * MKK_EM54_EMKT_SECURITIES_QUERY
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 * @throws Exception
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_EM54_EMKT_SECURITIES_QUERY)
 public static CSBag emktSecuritiesQuery(CSBag inBag) throws CSException, KSPException {
		CSBag outBag = new CSBag();
		try {
			createMessage(inBag, KSPConstants.EMKT, EmktConstants.PURPOSE_EM54_EMKT_SECURITIES_QUERY);

			String isin = inBag.get("ISIN").toString();

			SP spSecQuery = new SP();
			spSecQuery.put("KIYMET_KODU", isin);
			spSecQuery.setServiceName(MksServiceEnum.KAS_EMKT_KIYMET_BILGI_SORGU);
			spSecQuery = ServiceExecuter.execute(spSecQuery);

			for (int k = 0; k < spSecQuery.getSize("KIYMET_BILGI_LIST"); k++) {
				outBag.put("KIYMET_LIST", k, "KIYMET_KODU", spSecQuery.getAsString("KIYMET_BILGI_LIST", k, "KIYMET_KODU"));
				outBag.put("KIYMET_LIST", k, "KIYMET_TURU", spSecQuery.getAsString("KIYMET_BILGI_LIST", k, "KIYMET_TURU"));
				outBag.put("KIYMET_LIST", k, "IHRAC_TARIHI", spSecQuery.getAsString("KIYMET_BILGI_LIST", k, "IHRAC_TARIHI"));
				outBag.put("KIYMET_LIST", k, "KIYMET_ADI", spSecQuery.getAsString("KIYMET_BILGI_LIST", k, "KIYMET_ADI"));
				outBag.put("KIYMET_LIST", k, "VADE_TARIHI", spSecQuery.getAsString("KIYMET_BILGI_LIST", k, "VADE_TARIHI"));
				outBag.put("KIYMET_LIST", k, "PARA_BIRIMI", spSecQuery.getAsString("KIYMET_BILGI_LIST", k, "PARA_BIRIMI"));
				outBag.put("KIYMET_LIST", k, "GECERSIZLIK_GOSTERGESI", spSecQuery.getAsString("KIYMET_BILGI_LIST", k, "GECERSIZLIK_GOSTERGESI"));
				outBag.put("KIYMET_LIST", k, "DIS_SAY_GOSTERGESI", spSecQuery.getAsString("KIYMET_BILGI_LIST", k, "DISPONIBILITEYE_SAYILIRLIK_GOSTERGESI"));
				outBag.put("KIYMET_LIST", k, "SATILAMAZLIK_GOSTERGESI", spSecQuery.getAsString("KIYMET_BILGI_LIST", k, "SATILAMAZLIK_GOSTERGESI"));
				outBag.put("KIYMET_LIST", k, "VERGI_ORANI", spSecQuery.getAsString("KIYMET_BILGI_LIST", k, "VERGI_ORANI"));
				outBag.put("KIYMET_LIST", k, "KUPON_SAYISI", spSecQuery.getAsString("KIYMET_BILGI_LIST", k, "KUPON_SAYISI"));
				outBag.put("KIYMET_LIST", k, "KUPON_SIKLIGI", spSecQuery.getAsString("KIYMET_BILGI_LIST", k, "KUPON_SIKLIGI"));
				outBag.put("KIYMET_LIST", k, "FAIZ_ORANI_TURU", spSecQuery.getAsString("KIYMET_BILGI_LIST", k, "FAIZ_ORANI_TURU"));
				outBag.put("KIYMET_LIST", k, "FAIZ_ORANI_DEGISMEZI", spSecQuery.getAsString("KIYMET_BILGI_LIST", k, "FAIZ_ORANI_DEGISMEZI"));
				outBag.put("KIYMET_LIST", k, "FIYATLANDIRMA_TABANI", spSecQuery.getAsString("KIYMET_BILGI_LIST", k, "FIYATLANDIRMA_TABANI"));
				outBag.put("KIYMET_LIST", k, "ACIKLAMA", spSecQuery.getAsString("KIYMET_BILGI_LIST", k, "ACIKLAMA"));
			}

			spSecQuery = new SP();
			spSecQuery.put("KIYMET_KODU", isin);
			spSecQuery.setServiceName(MksServiceEnum.KAS_EMKT_KUPON_BILGI_SORGU);
			spSecQuery = ServiceExecuter.execute(spSecQuery);

			for (int k = 0; k < spSecQuery.getSize("KUPON_BILGI_LIST"); k++) {
				outBag.put("KUPON_LIST", k, "FAIZ_ODEME_TARIHI", spSecQuery.getAsString("KUPON_BILGI_LIST", k, "FAIZ_ODEME_TARIHI"));
				outBag.put("KUPON_LIST", k, "BILDIRILDI_GOSTERGESI", spSecQuery.getAsString("KUPON_BILGI_LIST", k, "BILDIRILDI_GOSTERGESI"));
				outBag.put("KUPON_LIST", k, "FAIZ_ORANI", spSecQuery.getAsString("KUPON_BILGI_LIST", k, "FAIZ_ORANI"));
			}
		}
		catch (KSPException e) {
			ExceptionHandler.throwCSException(e);
		}

		return outBag;
	}
}
