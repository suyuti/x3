package tr.com.mkk.ksp.fop.presentation.aurora;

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
import tr.com.mkk.ksp.fop.internal.FopConstants;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

public class KTE14AU extends AuroraScreenUI {
	/**
	 * serviceName : MKK_KTE14_GET_FOP_UNMATCH_LIST
	 * 
	 * @param inBag
	 * @return
	 * @throws Throwable
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_KTE14_GET_FOP_UNMATCH_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_KTE14_GET_FOP_UNMATCH_LIST)
 public static CSBag getFopUnmatchList(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		try {

			SP spin = new SP();

			if (inBag.existsBagKey("TAKAS_YERI"))
				spin.put("TAKAS_YERI", inBag.get("TAKAS_YERI").toString());
			spin.put("INTEXT_FLAG", inBag.get("INTEXT_FLAG").toString());
			spin.put("ISIN", inBag.get("ISIN").toString());
			spin.put("KARSI_UYE", inBag.get("KARSI_UYE").toString());
			spin.put("KARSI_HESAP", inBag.get("KARSI_HESAP").toString());
			spin.put("BAGLANAN_UYE", inBag.get("BAGLANAN_UYE").toString());
			spin.put("BAGLANAN_HESAP", inBag.get("BAGLANAN_HESAP").toString());
			spin.put("ISLEM_REF", inBag.get("ISLEM_REF").toString());
			spin.put("GONDERIM_ALIM", inBag.get("GONDERIM_ALIM").toString());
			spin.put("MSG_ID", inBag.get("MSG_ID").toString());
			spin.setServiceName(MksServiceEnum.FOP_KTE14_GET_FOP_UNMATCH_LIST);

			outBag = SPUtil.copySPIntoCSBag(ServiceExecuter.executeInNewTx(spin));

		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	/**
	 * serviceName : MKK_KTE14_PREPARE_TOCREATE_INSTRUCT
	 * 
	 * @param inBag
	 * @return
	 * @throws Throwable
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_KTE14_PREPARE_TOCREATE_INSTRUCT)
 public static CSBag prepareToCreateInstruct(CSBag inBag) throws CSException {

		CSBag outBag = new CSBag();
		int selectedCount = 0;

		try {
			String intExtFlag = inBag.get("INTEXT_FLAG").toString();
			boolean flagInternal = intExtFlag.equals(KSPConstants.FOP_INTERNAL_FLAG);

			StringBuilder errMsg = new StringBuilder();
			String islemTipi = "";
			String oncelik = "";

			SP spin = new SP();
			SP spout = createMessage(inBag, KSPConstants.KIYMET_TRANSFER_ESLESTIRME, FopConstants.FOP_PURPOSE_NEW_TOCREATE_INSTRUCT);
			spin.putAll(spout);

			int sizeFoplist = inBag.getSize("FOP_LIST");

			for (int i = 0; i < sizeFoplist; i++) {

				if (inBag.get("FOP_LIST", i, "CHECK").toString().equals("1")
						&& StringUtils.isNotEmpty(inBag.get("FOP_LIST", i, "OBJID").toString())) {

					selectedCount++;
					if (selectedCount > 1)
						ExceptionHandler.throwCSException("Karşı talimat işlemi için sadece bir kayıt seçiniz.");

					try {

						oncelik = inBag.get("FOP_LIST", i, "ONCELIK").toString();

						if (inBag.get("FOP_LIST", i, "ISLEM_TIPI").toString().equals(KSPConstants.FOP_MSG_TYPE_SELLER)) {
							islemTipi = KSPConstants.FOP_MSG_TYPE_BUYER;
						}
						else {
							islemTipi = KSPConstants.FOP_MSG_TYPE_SELLER;
							oncelik = "50";
						}

						spin.setServiceName(MksServiceEnum.FOP_KTE14_PREPARE_TOCREATE_INSTRUCT);
						spin.put("OBJID", inBag.get("FOP_LIST", i, "OBJID").toString());
						spin.put("VALOR_TARIHI", inBag.get("FOP_LIST", i, "VALOR_TARIHI").toString());
						spin.put("GONDEREN_REF", inBag.get("FOP_LIST", i, "GONDEREN_REF").toString());
						spin.put("GONDEREN_UYE", inBag.get("FOP_LIST", i, "GONDEREN_UYE").toString());
						spin.put("GONDEREN_HESAP", inBag.get("FOP_LIST", i, "GONDEREN_HESAP").toString());
						spin.put("GONDEREN_ALTHESAP", inBag.get("FOP_LIST", i, "GONDEREN_ALTHESAP").toString());
						spin.put("GONDEREN_VERGI_NO", inBag.get("FOP_LIST", i, "GONDEREN_VERGI_NO").toString());
						spin.put("ALAN_UYE", inBag.get("FOP_LIST", i, "ALAN_UYE").toString());
						spin.put("ALAN_HESAP", inBag.get("FOP_LIST", i, "ALAN_HESAP").toString());
						spin.put("ALAN_ALTHESAP", inBag.get("FOP_LIST", i, "ALAN_ALTHESAP").toString());
						spin.put("ISIN", inBag.get("FOP_LIST", i, "ISIN").toString());
						spin.put("EK_TANIM", inBag.get("FOP_LIST", i, "EK_TANIM").toString());
						spin.put("MIC", inBag.get("FOP_LIST", i, "MIC").toString());
						spin.put("ADET", inBag.get("FOP_LIST", i, "ADET").toString());
						spin.put("GERCEKLESEN_ADET", inBag.get("FOP_LIST", i, "GERCEKLESEN_ADET").toString());
						spin.put("TRANSFER_NEDENI", inBag.get("FOP_LIST", i, "TRANSFER_NEDENI").toString());
						spin.put("PARCALI", inBag.get("FOP_LIST", i, "PARCALI").toString());
						spin.put("ORDER", inBag.get("FOP_LIST", i, "ORDER").toString());
						spin.put("GECERLILIK_TARIHI", inBag.get("FOP_LIST", i, "GECERLILIK_TARIHI").toString());
						spin.put("ALIS_MALIYET", inBag.get("FOP_LIST", i, "ALIS_MALIYET").toString());
						spin.put("ALIS_TARIHI", inBag.get("FOP_LIST", i, "ALIS_TARIHI").toString());
						spin.put("VERGI_ORANI", inBag.get("FOP_LIST", i, "VERGI_ORANI").toString());
						spin.put("ISLEM_TARIHI", inBag.get("FOP_LIST", i, "ISLEM_TARIHI").toString());
						spin.put("ISLEM_REF", "");
						spin.put("ONCELIK", oncelik);
						spin.put("ISLEM_TIPI", islemTipi);
						spin.put("MKK_MESSAGE_NO", inBag.get("FOP_LIST", i, "MKK_MESSAGE_NO").toString());
						spin.put("ISIN_DESC", inBag.get("FOP_LIST", i, "ISIN_DESC").toString());
						spin.put("GONDEREN_UYE_TITLE", inBag.get("FOP_LIST", i, "GONDEREN_UYE_TITLE").toString());
						spin.put("ALAN_UYE_TITLE", inBag.get("FOP_LIST", i, "ALAN_UYE_TITLE").toString());
						spin.put("INTEXT_FLAG_KTE14", intExtFlag);
						spin.put("TAKAS_YERI", !flagInternal ? inBag.get("FOP_LIST", i, "TAKAS_YERI").toString() : "");
						spin.put("FOP_95P", !flagInternal ? inBag.get("FOP_LIST", i, "FOP_95P").toString() : "");
						spin.put("FOP_97A", !flagInternal ? inBag.get("FOP_LIST", i, "FOP_97A").toString() : "");

						outBag = SPUtil.copySPIntoCSBag(ServiceExecuter.executeInNewTx(spin));
					}
					catch (KSPException e) {
						errMsg.append(i + 1 + ". kayıt hata aldı. Hata: " + e.getMessage() + "\n");
					}
				}
			}

			if (errMsg.length() > 0)
				MkkLogger.log(MkkLevel.INFO, errMsg.toString());

			if (selectedCount < 1)
				ExceptionHandler.throwCSException("Karşı talimat işlemi için bir kayıt seçiniz.");
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}
}
