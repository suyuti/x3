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

public class EM26AU extends AuroraScreenUI {

	/**
	 * MKK_EM26_EMKT_SECURITIES_QUERY
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 * @throws Exception
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_EM26_EMKT_SECURITIES_QUERY)
 public static CSBag emktSecuritiesQuery(CSBag inBag) throws CSException, KSPException {
		CSBag outBag = new CSBag();

		try {
			createMessage(inBag, KSPConstants.EMKT, EmktConstants.PURPOSE_EM26_EMKT_SECURITIES_QUERY);

			SP spSecQuery = new SP();
			spSecQuery.put("KIYMET_KODU", inBag.get("ISIN").toString());
			spSecQuery.setServiceName(MksServiceEnum.KAS_EMKT_KIYMET_VARILIK_BILGI_SORGU);
			spSecQuery = ServiceExecuter.execute(spSecQuery);

			for (int k = 0; k < spSecQuery.getSize("KIYMET_VARLIK_BILGI_LIST"); k++) {
				outBag.put("KIYMET_VARLIK_BILGI_LIST", k, "KATILIMCI_KODU", spSecQuery.getAsString("KATILIMCI_KODU"));
				outBag.put("KIYMET_VARLIK_BILGI_LIST", k, "DEPO_KODU", spSecQuery.getAsString("KIYMET_VARLIK_BILGI_LIST", k, "DEPO_KODU"));
				outBag.put("KIYMET_VARLIK_BILGI_LIST", k, "KIYMET_KODU", spSecQuery.getAsString("KIYMET_VARLIK_BILGI_LIST", k, "KIYMET_KODU"));
				outBag.put("KIYMET_VARLIK_BILGI_LIST", k, "GUNBASI_MIKTARI", spSecQuery.getAsString("KIYMET_VARLIK_BILGI_LIST", k, "GUNBASI_MIKTARI"));
				outBag.put("KIYMET_VARLIK_BILGI_LIST", k, "ALACAKLANDIRILAN_MIKTAR", spSecQuery.getAsString("KIYMET_VARLIK_BILGI_LIST", k, "ALACAKLANDIRILAN_MIKTAR"));
				outBag.put("KIYMET_VARLIK_BILGI_LIST", k, "BORCLANDIRILAN_MIKTAR", spSecQuery.getAsString("KIYMET_VARLIK_BILGI_LIST", k, "BORCLANDIRILAN_MIKTAR"));
				outBag.put("KIYMET_VARLIK_BILGI_LIST", k, "DONDURULMUS_MIKTAR", spSecQuery.getAsString("KIYMET_VARLIK_BILGI_LIST", k, "DONDURULMUS_MIKTAR"));
				outBag.put("KIYMET_VARLIK_BILGI_LIST", k, "KALAN_MIKTAR", spSecQuery.getAsString("KIYMET_VARLIK_BILGI_LIST", k, "KALAN_MIKTAR"));
			}
		}
		catch (KSPException e) {
			ExceptionHandler.throwCSException(e);
		}

		return outBag;
	}
}