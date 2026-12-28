package tr.com.mkk.ksp.trade.presentation.aurora;

import org.apache.velocity.runtime.parser.node.MathUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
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

public class OI12RAU extends AuroraScreenUI {

	/**
	 * description
	 * 
	 * @param inBag
	 * @return outBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_OI12R_LISTELE, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_OI12R_LISTELE)
 public static CSBag listele(CSBag inBag) throws CSException {

		if (!inBag.existsBagKey("UYE") || "".equals(inBag.get("UYE").toString())) {
			ExceptionHandler.throwCSException("Üye kodu zorunludur!");
		}

		int page = inBag.existsBagKey("PAGE") ? inBag.get("PAGE").toInteger().intValue() : 1;
		String listType = inBag.existsBagKey("LIST_TYPE") ? inBag.get("LIST_TYPE").toString() : "NEW";

		CSBag outBag = null, tmpBag = null;

		try {

			if ("NEW".equals(listType)) {// yeni sorgu gerceklestir, sonucu
											// sessionda sakla
				SP sp = new SP();
				sp.put("UYE", inBag.get("UYE").toString());
				sp.put("HESAP", inBag.get("HESAP").toString());
				sp.put("ISIN", inBag.get("ISIN").toString());

				sp.setServiceName(MksServiceEnum.OI10R_LIST_GR_REPO);

				tmpBag = SPUtil.copySPIntoCSBag(ServiceExecuter.execute(sp));

				CSSession.getSession().setSessionParameter("OI12Bag", tmpBag);

				page = 1;
			}
			else {// uye hesap isin islem_tipi bilgileri gormezden gelinir,
					// cunku yeni sorgu atilmiyor, sessiondan alınıyor
				tmpBag = new CSBag();
				tmpBag.impose(CSSession.getSession().getSessionParameter("OI12Bag").toString().toCharArray());
			}

			// ALL degerini hesapla
			int tableSize = tmpBag.existsBagKey("TABLE") ? tmpBag.getSize("TABLE") : 0;
			int allPageCount = 0;
			if (tableSize <= KSPConstants.pageSize) {
				allPageCount = 1;
			}
			else {
				Number castPageCount = Math.ceil(MathUtils.divide(tableSize, KSPConstants.pageSize).doubleValue());
				
				allPageCount = castPageCount.intValue();
			}

			// alinacak sayfayi belirle
			if ("FIRST".equals(listType)) {
				page = 1;
			}
			else if ("PREV".equals(listType)) {
				if (page > 1)
					page--;
			}
			else if ("NEXT".equals(listType)) {
				if (page < allPageCount)
					page++;
			}
			else if ("LAST".equals(listType)) {
				page = allPageCount;
			}

			outBag = new CSBag();
			int i, j;
			for (i = (page - 1) * KSPConstants.pageSize, j = 0; (i < page * KSPConstants.pageSize && i < tableSize); i++, j++) {
				// bag.put ("RESULT_TABLE", i, "COL_"+l, outBag.get
				// ("RESULT_TABLE", i+pageInc, "COL_"+l).toString ());
				outBag.put("TABLE", j, "GON_UYE", tmpBag.get("TABLE", i, "GON_UYE"));
				outBag.put("TABLE", j, "GON_HESAP", tmpBag.get("TABLE", i, "GON_HESAP"));
				outBag.put("TABLE", j, "ALAN_UYE", tmpBag.get("TABLE", i, "ALAN_UYE"));
				outBag.put("TABLE", j, "ALAN_HESAP", tmpBag.get("TABLE", i, "ALAN_HESAP"));
				outBag.put("TABLE", j, "MIC", tmpBag.get("TABLE", i, "MIC"));
				outBag.put("TABLE", j, "ISIN", tmpBag.get("TABLE", i, "ISIN"));
				outBag.put("TABLE", j, "EK_TANIM", tmpBag.get("TABLE", i, "EK_TANIM"));
				outBag.put("TABLE", j, "ADET", tmpBag.get("TABLE", i, "ADET"));
				outBag.put("TABLE", j, "OID", tmpBag.get("TABLE", i, "OSBA_OID"));
				outBag.put("TABLE", j, "FON_KODU", tmpBag.get("TABLE", i, "FON_KODU"));
			}

			outBag.put("ALL", allPageCount);
			outBag.put("PAGE", page);
			outBag.put("ROW_COUNT", j);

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
	@AuroraService(serviceName = AuroraServiceEnum.MKK_OI12R_ONAYLA)
 public static CSBag onayla(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {

			String prps = TradeConstants.PURPOSE_OI12_REPO_ONAY;
			boolean selected = false;
			StringBuilder sb = new StringBuilder();
			SP spin = new SP();

			spin.putAll(createMessage(inBag, TradeConstants.OI_MESSAGE_TYPE, prps));
			int rowCount = Integer.parseInt(inBag.get("ROW_COUNT").toString());
			for (int i = 0; i < inBag.getSize("TABLE"); i++) {

				if (inBag.get("TABLE", i, "SELECT").toString().equals("1") && rowCount > i) {
					selected = true;
					try {
						spin.put("GON_UYE", inBag.get("TABLE", i, "GON_UYE").toString());
						spin.put("GON_HESAP", inBag.get("TABLE", i, "GON_HESAP").toString());
						spin.put("ALAN_UYE", inBag.get("TABLE", i, "ALAN_UYE").toString());
						spin.put("ALAN_HESAP", inBag.get("TABLE", i, "ALAN_HESAP").toString());
						spin.put("FON_KODU", inBag.get("TABLE", i, "FON_KODU").toString());

						SPUtil.copyValuesIntoSP(inBag, spin, "TABLE", i, new String[] { "EK_TANIM", "ISIN", "MIC", "ADET" });
						spin.put("PURPOSE", TradeConstants.PURPOSE_OI12_REPO_ONAY);
						spin.put("OSBA_OID", inBag.get("TABLE", i, "OID").toString());

						spin.setServiceName(MksServiceEnum.OI10R_APPROVE_REPO);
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
			outBag.put("CORE_MESSAGE", screenMessage);
			outBag.put("CORE_INFO_MESSAGE_ID", KSPConstants.AURORA_CORE_INFO_MESSAGE_ID);

		}
		catch (KSPException e) {
			handleException(e);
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
	@AuroraService(serviceName = AuroraServiceEnum.MKK_OI12R_IPTAL_ET)
 public static CSBag iptalEt(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {

			String prps = TradeConstants.PURPOSE_OI12_REPO_IPTAL;

			boolean selected = false;
			StringBuilder sb = new StringBuilder();
			SP spin = new SP();

			/** MESAJLASMA */
			spin.putAll(createMessage(inBag, TradeConstants.OI_MESSAGE_TYPE, prps));

			int rowCount = Integer.parseInt(inBag.get("ROW_COUNT").toString());

			spin.setServiceName(MksServiceEnum.OI10R_CANCEL_REPO);

			/** SATIRLARI DOLAS */
			for (int i = 0; i < inBag.getSize("TABLE"); i++) {

				if (inBag.get("TABLE", i, "SELECT").toString().equals("1") && rowCount > i) {/*** GECERLI BIR SATIRSA */
					selected = true;

					/*** ISLEM BASLA ***/
					try {

						SPUtil.copyValuesIntoSP(inBag, spin, "TABLE", i,
								new String[] { "GON_UYE", "GON_HESAP", "ALAN_UYE", "ALAN_HESAP", "MIC", "ISIN", "EK_TANIM", "ADET", "FON_KODU" });
						spin.put("OSBA_OID", inBag.get("TABLE", i, "OID").toString());

						ServiceExecuter.execute(spin);

					}
					catch (Exception cse) {
						sb.append(String.valueOf(i + 1)).append(". satırda hata nedeniyle kayıtlar işlenmemiştir. Hata:")
								.append(cse.getLocalizedMessage()).append("\n");
					}
					/*** ISLEM BITIR ***/

				}
			}

			if (!selected) {// HIC KAYIT SECILMEDI
				ExceptionHandler.throwCSException("Ekranın sol tarafından en az bir kaydı seçiniz.");
			}
			if (sb.length() > 0) {// HATALI KAYITA RASTLANDI
				ExceptionHandler.throwCSException(sb.toString());
			}

			String screenMessage = "İşleminiz " + spin.getAsString("MESSAGE_ID") + " Referans Numarası ile kaydedilmiştir.\n";
			outBag.put("CORE_MESSAGE", screenMessage);
			outBag.put("CORE_INFO_MESSAGE_ID", KSPConstants.AURORA_CORE_INFO_MESSAGE_ID);

		}
		catch (KSPException e) {
			handleException(e);
		}

		return outBag;

	}
}
