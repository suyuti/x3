package tr.com.mkk.ksp.dibs;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.dibs.internal.DIBSConstants;
import tr.com.mkk.ksp.dibs.internal.DIBSUtil;

@Component(name = MksComponent.Dibs)
public class MT40 {

	/**
	 * TCMB ile anlık bakiye mutabakatı
	 * 
	 * @Batch
	 */
	@MksService(serviceName = MksServiceEnum.DIBS_MT40_TCMB_DIBS_BALANCE)
	public SP processMT40Batch(SP spIn) throws KSPException {
		SP spout = new SP();
		try {
			String isinCode;
			BigDecimal dolasimBakiye;
			BigDecimal tcmbBalance;
			SP notifSP = new SP();
			int orderIndex = 1;

			List<SP> mkkBalances = DIBSUtil.getMKKBalances();
			spIn.put(KSPConstants.JOB_QUERY_SIZE, mkkBalances.size());

			Map<String, BigDecimal> tcmbBalances = getTCMBBalances();

			for (SP mkkBalance : mkkBalances) {
				isinCode = mkkBalance.getAsString("ISIN");
				dolasimBakiye = mkkBalance.get("DOLASIM_BAKIYE").toBigDecimal();
				tcmbBalance = tcmbBalances.get(isinCode);

				if (dolasimBakiye != null && tcmbBalance != null && dolasimBakiye.compareTo(tcmbBalance) != 0) {
					notifSP.put("TM40_FARK_LISTESI", orderIndex, "ISIN", isinCode);
					notifSP.put("TM40_FARK_LISTESI", orderIndex, "TCMB_BAKIYE", tcmbBalance);
					notifSP.put("TM40_FARK_LISTESI", orderIndex, "MKS_BAKIYE", dolasimBakiye);
					notifSP.put("TM40_FARK_LISTESI", orderIndex, "FARK", dolasimBakiye.subtract(tcmbBalance).abs());

					orderIndex++;
				}
			}

			DIBSUtil.makeNotification(ErrorConstants._0000_errorCode,
					String.valueOf(orderIndex++),
					spIn.getAsString("MESSAGE_OID"),
			        DIBSConstants.MT40_PURPOSE_DIFFERENCE_NOTIF, "",
					KSPConstants.MKK_CODE,
					notifSP, true);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spout;
	}

	private Map<String, BigDecimal> getTCMBBalances() throws KSPException {
		SP spSecQuery = new SP();
		spSecQuery.setServiceName(MksServiceEnum.KAS_EMKT_KIYMET_VARILIK_BILGI_SORGU);
		spSecQuery.put("KIYMET_KODU", "");
		spSecQuery = ServiceExecuter.execute(spSecQuery);

		Map<String, BigDecimal> tcmbBalances = new HashMap<>();
		for (int k = 0; k < spSecQuery.getSize("KIYMET_VARLIK_BILGI_LIST"); k++)
			tcmbBalances.put(spSecQuery.getAsString("KIYMET_VARLIK_BILGI_LIST", k, "KIYMET_KODU"), spSecQuery.get("KIYMET_VARLIK_BILGI_LIST", k, "KALAN_MIKTAR").toBigDecimal());

		return tcmbBalances;
	}
}