package tr.com.mkk.ksp.trade.presentation.aurora;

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

public class OI10RAU extends AuroraScreenUI {

	/**
	 * description
	 * 
	 * @param inBag
	 * @return outBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_OI10R_LISTELE, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_OI10R_LISTELE)
 public static CSBag listele(CSBag inBag) throws CSException {
		if (!inBag.existsBagKey("UYE") || "".equals(inBag.get("UYE").toString())) {
			ExceptionHandler.throwCSException("Üye kodu zorunludur!");
		}

		if (!inBag.existsBagKey("HESAP") || "".equals(inBag.get("HESAP").toString())) {
			ExceptionHandler.throwCSException("Hesap No zorunludur!");
		}

		if (!inBag.existsBagKey("ALT_HESAP") || !"SERB".equals(inBag.get("ALT_HESAP").toString())) {
			ExceptionHandler.throwCSException("Alt Hesap SERB olmak zorunludur!");
		}

		createRemoteCallLog(inBag);
		CSBag outBag = null;
		try {
			SP sp = new SP();
			SPUtil.copyCSBagIntoSP(inBag, sp);

			sp.setServiceName(MksServiceEnum.OI10R_GET_BALANCES_SEC_OST);

			outBag = SPUtil.copySPIntoCSBag(ServiceExecuter.execute(sp));

		}
		catch (KSPException ke) {
			ExceptionHandler.throwCSException(ke);
		}
		return outBag;
	}

	/**
	 * description
	 * 
	 * @param inBag
	 * @return outBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_OI10R_EKLE, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_OI10R_EKLE)
 public static CSBag ekle(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {

			boolean selected = false;
			StringBuilder sb = new StringBuilder();
			SP spin = new SP();

			String prps = TradeConstants.PURPOSE_OI10_REPO_GIRIS;
			spin.putAll(createMessage(inBag, TradeConstants.OI_MESSAGE_TYPE, prps));

			int rowCount = Integer.parseInt(inBag.get("ROW_COUNT").toString());

			spin = SPUtil.copyValuesIntoSP(inBag, spin, new String[] {
					"ALAN_UYE", "ALAN_HESAP", "ALAN_ALT_HESAP", "FON_KODU" });

			for (int i = 0; i < inBag.getSize("TABLE"); i++) {
				if (inBag.get("TABLE", i, "SELECT").toString().equals("1") && rowCount > i) {
					selected = true;
					try {
						if ("0".equals(inBag.get("TABLE", i, "ADET").toString()))
							throw new CSException(0, "Adet bilgisi girilmiş olmalıdır!");

						spin.put("GON_UYE", inBag.get("TABLE", i, "UYE").toString());
						spin.put("GON_HESAP", inBag.get("TABLE", i, "HESAP").toString());
						spin.put("GON_ALT_HESAP", inBag.get("TABLE", i, "ALT_HESAP").toString());

						spin = SPUtil.copyValuesIntoSP(inBag, spin, "TABLE", i, new String[] { "EK_TANIM", "ISIN", "MIC", "ADET" });

						spin.setServiceName(MksServiceEnum.OI10R_GIRIS_KAYDET);
						ServiceExecuter.execute(spin);

					}
					catch (Exception cse) {
						sb.append(String.valueOf(i + 1)).append(". satırda hata nedeniyle kayıtlar işlenmemiştir. Hata:")
								.append(cse.getLocalizedMessage()).append("\n");
						ExceptionHandler.throwException(cse);
					}
				}
			}

			if (!selected) {// HIC KAYIT SECILMEDI
				ExceptionHandler.throwCSException("Ekranın sol tarafından en az bir kaydı seçiniz.");
			}
			if (sb.length() > 0) {// HATALI KAYITA RASTLANDI
				ExceptionHandler.throwCSException(sb.toString());
			}

			String screenMessage = "İşleminiz " + spin.getAsString("MESSAGE_ID") + " Referans Numarası ile kaydedilmiştir.\n";

			outBag = createScreenMessage(outBag, screenMessage);

		}
		catch (KSPException e) {
			handleException(e);
		}

		return outBag;
	}

}
