package tr.com.mkk.ksp.trade.presentation.aurora;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.base.KSPException;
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
import tr.com.mkk.ksp.trade.internal.TradeConstants;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

public class OI10YAU extends AuroraScreenUI {

	/**
	 * service Name : MKK_OI10Y_LISTELE
	 * 
	 * @param inBag
	 * @return outBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_OI10Y_LISTELE, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_OI10Y_LISTELE)
 public static CSBag listele(CSBag inBag) throws CSException {
		createRemoteCallLog(inBag);
		CSBag outBag = null;
		try {
			SP sp = new SP();
			SPUtil.copyCSBagIntoSP(inBag, sp);
			sp.setServiceName(MksServiceEnum.OI110_GET_BALANCES_SEC_OST);
			outBag = SPUtil.copySPIntoCSBag(ServiceExecuter.execute(sp));
		}
		catch (KSPException ke) {
			ExceptionHandler.throwCSException(ke);
		}
		return outBag;
	}

	/**
	 * Service name:MKK_OI10Y_EKLE
	 * 
	 * @param inBag
	 * @return outBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_OI10Y_EKLE, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_OI10Y_EKLE)
 public static CSBag ekle(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			boolean selected = false;
			StringBuilder sb = new StringBuilder();
			SP spin = new SP();
			String hesapTipi = inBag.existsBagKey("ALAN_HESAP") ? inBag.get("ALAN_HESAP").toString() : "";

			if (!TradeConstants.HESAP_NO_OTH.equals(hesapTipi) && !TradeConstants.HESAP_NO_OTHNC.equals(hesapTipi)) {
				ExceptionHandler.throwCSException("Hesap No Tipi Seçilmek Zorunludur !");
			}

			spin.putAll(createMessage(inBag, TradeConstants.OI_MESSAGE_TYPE, "OI10_BORC_KAPAMA_GIRIS"));
			spin = SPUtil.copyValuesIntoSP(inBag, spin, new String[] { "ALAN_UYE", "ALAN_HESAP", "ALAN_ALT_HESAP", "ISLEM_TIPI" });

			for (int i = 0; i < inBag.getSize("TABLE"); i++) {
				if (inBag.get("TABLE", i, "SELECT").toString().equals("1")) {/*** GECERLI BIR SATIRSA ISLEM BASLA ***/
					selected = true;
					try {

						if ("0".equals(inBag.get("TABLE", i, "ADET").toString()))
							throw new CSException(0, "Adet bilgisi girilmiş olmalıdır!");

						spin.put("INST_CODE", decideInstCode(hesapTipi));
						spin.put("GON_UYE", inBag.get("TABLE", i, "UYE").toString());
						spin.put("GON_HESAP", inBag.get("TABLE", i, "HESAP").toString());
						spin.put("GON_ALT_HESAP", inBag.get("TABLE", i, "ALT_HESAP").toString());
						spin = SPUtil.copyValuesIntoSP(inBag, spin, "TABLE", i, new String[] { "EK_TANIM", "ISIN", "MIC", "ADET" });
						spin.setServiceName(MksServiceEnum.OI110_GIRIS_KAYDET);
						ServiceExecuter.execute(spin);
					}
					catch (Exception cse) {
						MkkLogger.log(MkkLevel.WARN, cse);
						sb.append(String.valueOf(i + 1)).append(". satırda hata nedeniyle kayıtlar işlenmemiştir. Hata:")
								.append(cse.getLocalizedMessage()).append("\n");
					}
				}
			}
			// HIC KAYIT SECILMEDI
			if (!selected) {
				ExceptionHandler.throwCSException("Ekranın sol tarafından en az bir kaydı seçiniz.");
			}
			if (StringUtils.isNotBlank(sb.toString())) {
				createScreenMessage(outBag, sb.toString());
			}
			else
				createSuccessScreenMessage(outBag);
		}
		catch (KSPException e) {
			handleException(e);
		}

		return outBag;
	}

	// BORC KAPAMA
	public static String decideInstCode(String hesapTipi) throws Exception {
		String instCode = "";
		if (TradeConstants.HESAP_NO_OTH.equals(hesapTipi))
			instCode = KSPConstants.OZEL_SEKTOR_BORC_KAPAMA_TALIMATI;
		else if (TradeConstants.HESAP_NO_OTHNC.equals(hesapTipi))
			instCode = KSPConstants.OZEL_SEKTOR_BORC_KAPAMA_TALIMATI_OTHNC;
		else
			instCode = KSPConstants.OZEL_SEKTOR_BORC_KAPAMA_TALIMATI;

		return instCode;

	}

}
