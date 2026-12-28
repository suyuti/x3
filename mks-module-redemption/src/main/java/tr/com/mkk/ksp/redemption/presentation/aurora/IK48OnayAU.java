package tr.com.mkk.ksp.redemption.presentation.aurora;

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
import tr.com.mkk.ksp.redemption.internal.RedemptionConstants;

public class IK48OnayAU extends AuroraScreenUI {

	/**
	 * MKK_DIBS_ITFA_IK48_ONAY_ONAYLA
	 * 
	 * @param inBag
	 * @return outBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_DIBS_ITFA_IK48_ONAY_ONAYLA)
 public static CSBag onayla(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP sp = new SP();

		boolean acceptableRecord = false, errorMessage = false;
		String screenMessage = "";

		try {
			String islem = inBag.get("ISLEM").toString();
			String purpose = "OI".equals(islem) ? RedemptionConstants.PURPOSE_IK48_ONAY__ONAY_IPTALI
					: "IOI".equals(islem) ? RedemptionConstants.PURPOSE_IK48_ONAY__IPTAL_ONAYININ_IPTALI : "";

			if ("".equals(purpose)) {
				ExceptionHandler.throwCSException("Bir işlem seçiniz!");
			}

			askForPrivilage(inBag, KSPConstants.ITFA, purpose, true);

			sp.putAll(createMessage(inBag, KSPConstants.ITFA, purpose));

			boolean isSelected = false;

			int rowCount = Integer.parseInt(inBag.get("ROW_COUNT").toString());

			for (int i = 0; i < inBag.getSize("TABLE"); ++i) {

				isSelected = inBag.get("TABLE", i, "SELECT").toString().equals("1");
				if (isSelected && rowCount > i) {

					acceptableRecord = true;

					try {

						sp.setServiceName(MksServiceEnum.IK48_ONAYLA);
						sp.put("ISLEM", inBag.get("ISLEM").toString());
						sp.put("ISLEM_TURU", inBag.get("TABLE", i, "ISLEM_TURU").toString());
						sp.put("UYE", inBag.get("TABLE", i, "UYE").toString());
						sp.put("HESAP", inBag.get("TABLE", i, "HESAP").toString());
						sp.put("ALT_HESAP", inBag.get("TABLE", i, "ALT_HESAP").toString());
						sp.put("ISIN", inBag.get("TABLE", i, "ISIN").toString());
						sp.put("BAKIYE", inBag.get("TABLE", i, "BAKIYE").toString());
						sp.put("REF_NO", inBag.get("TABLE", i, "REF_NO").toString());
						sp.put("OB_REF_NO", inBag.get("TABLE", i, "OB_REF_NO").toString());
						sp.put("BAKIYE_IPTAL", inBag.get("TABLE", i, "BAKIYE_IPTAL").toString());

						ServiceExecuter.executeInNewTx(sp);

					}
					catch (Exception cse) {
						screenMessage += String.valueOf(i + 1)
								+ ". satırda hata nedeniyle kayıtlar işlenmemiştir. Hata:"
								+ cse.getLocalizedMessage() + "\n";
						errorMessage = true;
					}
				}
			}

			if (acceptableRecord)
				screenMessage = "İşleminiz " + sp.getAsString("MESSAGE_ID") + " Referans Numarası ile kaydedilmiştir." + "\n" + screenMessage;
			else
				ExceptionHandler.throwCSException("Geçerli bir kayıt seçiniz!");

			if (!errorMessage) {
				screenMessage += "\nUYARI: IK14 ITFA/KUPON ODEME GIRIS ekranında yer alan 'Ödeme Tutarı Hesaplama' işlemini yapınız!";
				createScreenMessage(outBag, screenMessage);
			}
			else {
				ExceptionHandler.throwCSException(screenMessage);
			}
		}
		catch (Exception cse) {
			ExceptionHandler.throwCSException(cse);
		}

		return outBag;

	}

	/**
	 * MKK_DIBS_ITFA_IK48_ONAY_LISTELE
	 * 
	 * @param inBag
	 * @return outBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_DIBS_ITFA_IK48_ONAY_LISTELE, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_DIBS_ITFA_IK48_ONAY_LISTELE)
 public static CSBag listele(CSBag inBag) throws CSException {
		CSBag outBag = null;

		try {

			SP sp = new SP();

			if (!inBag.existsBagKey("ISLEM")
					|| "".equals(inBag.get("ISLEM").toString())) {
				ExceptionHandler.throwCSException("Bir işlem seçiniz!");
			}

			sp.setServiceName(MksServiceEnum.IK48_ONAY_BEKLEYEN_LISTELE);

			sp.put("ISLEM", inBag.get("ISLEM").toString());
			sp.put("UYE", inBag.get("UYE").toString());
			sp.put("HESAP", inBag.get("HESAP").toString());
			sp.put("ALT_HESAP", inBag.get("ALT_HESAP").toString());
			sp.put("REF_NO", inBag.get("REF_NO").toString());
			outBag = SPUtil.copySPIntoCSBag(ServiceExecuter.execute(sp));

		}
		catch (KSPException ke) {
			ExceptionHandler.throwCSException(ke);
		}
		return outBag;
	}

	/**
	 * MKK_DIBS_ITFA_IK48_ONAY_IPTAL
	 * 
	 * @param inBag
	 * @return outBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_DIBS_ITFA_IK48_ONAY_IPTAL)
 public static CSBag iptalEt(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP sp = new SP();

		boolean acceptableRecord = false, errorMessage = false;
		String screenMessage = "";

		try {

			String islem = inBag.get("ISLEM").toString();
			String purpose = "OI".equals(islem) ? RedemptionConstants.PURPOSE_IK48_IPTAL__ONAY_IPTALI
					: "IOI".equals(islem) ? RedemptionConstants.PURPOSE_IK48_IPTAL__IPTAL_ONAYININ_IPTALI
							: "";

			if ("".equals(purpose)) {
				ExceptionHandler.throwCSException("Bir işlem seçiniz!");
			}

			askForPrivilage(inBag, KSPConstants.ITFA, purpose, true);
			sp.putAll(createMessage(inBag, KSPConstants.ITFA, purpose));

			boolean isSelected = false;
			int rowCount = Integer.parseInt(inBag.get("ROW_COUNT").toString());

			for (int i = 0; i < inBag.getSize("TABLE"); ++i) {

				isSelected = inBag.get("TABLE", i, "SELECT").toString().equals("1");
				if (isSelected && rowCount > i) {

					acceptableRecord = true;
					try {

						sp.setServiceName(MksServiceEnum.IK48_IPTAL_ET);
						sp.put("ISLEM", inBag.get("ISLEM").toString());
						sp.put("ISLEM_TURU", inBag.get("TABLE", i, "ISLEM_TURU").toString());
						sp.put("UYE", inBag.get("TABLE", i, "UYE").toString());
						sp.put("HESAP", inBag.get("TABLE", i, "HESAP").toString());
						sp.put("ALT_HESAP", inBag.get("TABLE", i, "ALT_HESAP").toString());
						sp.put("ISIN", inBag.get("TABLE", i, "ISIN").toString());
						sp.put("BAKIYE", inBag.get("TABLE", i, "BAKIYE").toString());
						sp.put("REF_NO", inBag.get("TABLE", i, "REF_NO").toString());
						sp.put("IPTAL_MIKTARI", inBag.get("TABLE", i, "BAKIYE_IPTAL").toString());
						sp.put("OB_REF_NO", inBag.get("TABLE", i, "OB_REF_NO").toString());
						ServiceExecuter.execute(sp);

					}
					catch (Exception cse) {
						screenMessage += String.valueOf(i + 1)
								+ ". satırda hata nedeniyle kayıtlar işlenmemiştir. Hata:"
								+ cse.getLocalizedMessage() + "\n";
						errorMessage = true;
					}
				}
			}

			if (acceptableRecord)
				screenMessage = "İşleminiz " + sp.getAsString("MESSAGE_ID")
						+ " Referans Numarası ile kaydedilmiştir." + "\n" + screenMessage;
			else
				ExceptionHandler.throwCSException("Geçerli bir kayıt seçiniz!");

			if (!errorMessage) {
				createScreenMessage(outBag, screenMessage);
			}
			else {
				ExceptionHandler.throwCSException(screenMessage);
			}
		}
		catch (Exception cse) {
			ExceptionHandler.throwCSException(cse);
		}

		return outBag;
	}
}
