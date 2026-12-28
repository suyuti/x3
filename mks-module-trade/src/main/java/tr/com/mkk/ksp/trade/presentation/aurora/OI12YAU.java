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

public class OI12YAU extends AuroraScreenUI {

	/**
	 * Service Name : MKK_OI12_LISTELE
	 * 
	 * @param inBag
	 * @return outBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_OI12Y_LISTELE, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_OI12Y_LISTELE)
 public static CSBag listele(CSBag inBag) throws CSException {

		if (!inBag.existsBagKey("UYE") || "".equals(inBag.get("UYE").toString())) {
			ExceptionHandler.throwCSException("Üye kodu zorunludur!");
		}

		if (!inBag.existsBagKey("ISLEM_TIPI") || "".equals(inBag.get("ISLEM_TIPI").toString())) {
			ExceptionHandler.throwCSException("İşlem Tipi seçiniz!");
		}

		CSBag tmpBag = null;

		try {

			SP sp = new SP();
			sp.put("ISLEM_TIPI", inBag.get("ISLEM_TIPI").toString());
			sp.put("UYE", inBag.get("UYE").toString());
			sp.put("HESAP", inBag.get("HESAP").toString());
			sp.put("ISIN", inBag.get("ISIN").toString());

			sp.setServiceName(MksServiceEnum.OI110_LIST_GR_OST_BORC_KAPAMA_REPO);

			tmpBag = SPUtil.copySPIntoCSBag(ServiceExecuter.execute(sp));

		}
		catch (KSPException ke) {
			ExceptionHandler.throwCSException(ke);
		}
		return tmpBag;
	}

	/**
	 * MKK_OI12_ONAYLA
	 * 
	 * @param inBag
	 * @return outBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_OI12Y_ONAYLA)
 public static CSBag onayla(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {

			boolean selected = false;
			StringBuilder sb = new StringBuilder();
			SP spin = new SP();

			/** MESAJLASMA */
			spin.putAll(createMessage(inBag, TradeConstants.OI_MESSAGE_TYPE, "OI12_BORC_KAPAMA_ONAY"));

			int rowCount = Integer.parseInt(inBag.get("ROW_COUNT").toString());

			String hesapTipi = "";

			/** SATIRLARI DOLAS */
			for (int i = 0; i < inBag.getSize("TABLE"); i++) {

				if (inBag.get("TABLE", i, "SELECT").toString().equals("1") && rowCount > i) {/*** GECERLI BIR SATIRSA */
					selected = true;

					if ("0".equals(inBag.get("TABLE", i, "ADET").toString()))
						throw new CSException(0, "Adet bilgisi girilmiş olmalıdır!");

					/*** ISLEM BASLA ***/
					try {

						hesapTipi = inBag.get("TABLE", i, "ALAN_HESAP").toString();
						SPUtil.copyValuesIntoSP(inBag, spin, "TABLE", i,
								new String[] { "GON_UYE", "GON_HESAP", "ALAN_UYE", "ALAN_HESAP", "MIC", "ISIN", "EK_TANIM", "ADET", "FON_KODU" });
						spin.put("OSBA_OID", inBag.get("TABLE", i, "OSBA_OID").toString());
						spin.put("INST_CODE", decideInstCode(hesapTipi));
						spin.setServiceName(MksServiceEnum.OI110_APPROVE_OST_BORC_KAPAMA_REPO);
						ServiceExecuter.execute(spin);
					}
					catch (Exception cse) {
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

	/**
	 * MKK_OI12Y_IPTAL_ET
	 * 
	 * @param inBag
	 * @return outBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_OI12Y_IPTAL_ET)
 public static CSBag iptalEt(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {

			boolean selected = false;
			StringBuilder sb = new StringBuilder();
			SP spin = new SP();

			/** MESAJLASMA */
			spin.putAll(createMessage(inBag, TradeConstants.OI_MESSAGE_TYPE, "OI12_BORC_KAPAMA_IPTAL"));

			int rowCount = Integer.parseInt(inBag.get("ROW_COUNT").toString());

			spin.setServiceName(MksServiceEnum.OI110_CANCEL_OST_BORC_KAPAMA_REPO);

			/** SATIRLARI DOLAS */
			for (int i = 0; i < inBag.getSize("TABLE"); i++) {

				if (inBag.get("TABLE", i, "SELECT").toString().equals("1") && rowCount > i) {/**
																								 * GECERLI BIR SATIRSA
																								 */
					selected = true;

					/*** ISLEM BASLA ***/
					try {

						spin.put("OSBA_OID", inBag.get("TABLE", i, "OSBA_OID").toString());

						ServiceExecuter.execute(spin);

					}
					catch (Exception cse) {
						sb.append(String.valueOf(i + 1)).append(". satırda hata nedeniyle kayıtlar işlenmemiştir. Hata:")
								.append(cse.getLocalizedMessage()).append("\n");
					}
					/*** ISLEM BITIR ***/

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
