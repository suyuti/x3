package tr.com.mkk.ksp.dibs.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.SPUtil;
import tr.com.mkk.ksp.dibs.internal.DIBSConstants;
import tr.com.mkk.ksp.dibs.internal.DIBSUtil;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * Dibs Alım Satım Talep Onay/İptal İşlemleri İçin Aurora Alt Yapısı İle İlgili İşlemler İçin Yazılmış Bir Servistir.
 * 
 * @author oatas
 */
public class DibsAS14AU extends AuroraScreenUI {

	/**
	 * Ekran Üzerinden Güncelle Tuşunu Karşılayan Servistir.
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.DIBS_AS_AS14_UPDATE)
 public static CSBag update(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP orderRelParam = new SP();
		String error = "";

		try {
			int totalSize = inBag.getSize("ORDER_TABLE");

			if (totalSize == 0)
				ExceptionHandler.throwCSException(
						"Lütfen Bir Kayıt Seçerek Tekrar Deneyiniz");

			boolean check = false;
			for (int i = 0; i < totalSize; i++) {
				if (inBag.get("ORDER_TABLE", i, "CHECK").toString()
						.equals("1")) {
					check = true;
					break;
				}
			}

			if (!check)
				ExceptionHandler.throwCSException(
						"İşlem Gerçekleştirmek İçin Lütfen Bir Kayıt Seçiniz");

			SP spOut = createMessage(inBag, KSPConstants.DIBS, DIBSConstants.AS14_PURPOSE_UPDATE);

			orderRelParam.setServiceName(MksServiceEnum.DIBS_ALIMSATIM_AS14_UPDATE);
			orderRelParam.put("MKK_AS_MSG_ID", spOut.get("MESSAGE_ID").toString());
			orderRelParam.put("MKK_AS_SENDER", spOut.getAsString("SENDER"));
			orderRelParam.put("MKK_AS_SENDER_MEMBER", spOut.getAsString("SENDER_MEMBER"));
			orderRelParam.put("MKK_AS_MSG_FUNCTION_OID", spOut.getAsString("MSG_FUNCTION_OID"));
			orderRelParam.put("SENDER_REFERENCE", spOut.getAsString("SENDER_REFERENCE"));
			orderRelParam.put("MKK_AS_MSG_ID_OID", spOut.getAsString("MESSAGE_OID"));
			orderRelParam.put("MKK_AS_TYPE", spOut.getAsString("TYPE"));
			orderRelParam.put("MKK_AS_PURPOSE", spOut.getAsString("PURPOSE"));

			// Get Order Related Information
			for (int i = 0; i < totalSize; i++) {
				if (inBag.get("ORDER_TABLE", i, "CHECK").toString()
						.equals("1")) {
					orderRelParam.put("ORDER_INDEX", i + 1);
					orderRelParam.put("OBJID", inBag.get("ORDER_TABLE", i, "OBJID").toString());

					orderRelParam.put("MBR_ID", inBag.get("MBR_ID").toString());
					orderRelParam.put("MBR_ACC_NO", inBag.get("ORDER_TABLE", i, "MBR_ACC_NO").toString());
					orderRelParam.put("INV_ACC_NO", inBag.get("ORDER_TABLE", i, "INV_ACC_NO").toString());
					orderRelParam.put("MIC", inBag.get("ORDER_TABLE", i, "MIC").toString());
					orderRelParam.put("ISIN", inBag.get("ORDER_TABLE", i, "ISIN").toString());
					orderRelParam.put("ADD_DEF_CODE", inBag.get("ORDER_TABLE", i, "ADD_DEF_CODE").toString());
					orderRelParam.put("PROCESS_TYPE", inBag.get("ORDER_TABLE", i, "PROCESS_TYPE").toString());
					orderRelParam.put("PROCESS_CODE", inBag.get("ORDER_TABLE", i, "PROCESS_CODE").toString());
					orderRelParam.put("AMOUNT", inBag.get("ORDER_TABLE", i, "AMOUNT").toString());
					orderRelParam.put("DESC", inBag.get("ORDER_TABLE", i, "DESC").toString());

					try {
						spOut = ServiceExecuter.executeInNewTx(orderRelParam);
					}
					catch (KSPException e) {
						if ((!e.getCode().equals(tr.com.mkk.ksp.common.intface.ErrorConstants.MY04_errorCode) || e.getCode().equals(ErrorConstants.M080_errorCode))) {
							// Hata kodu güncellenir
							SP errorSP = new SP();
							errorSP.setServiceName(MksServiceEnum.DIBS_ALIMSATIM_SET_ERROR);
							errorSP.put("OBJID", inBag.get("ORDER_TABLE", i, "OBJID").toString());
							errorSP.put("ERROR_CODE", e.getCode());

							ServiceExecuter.executeInNewTx(errorSP);
						}

						// Bildirim Sistemine İletelim
						SP tempSp = new SP();
						tempSp.put("ERROR_CODE", e.getCode());
						tempSp.put("TYPE", KSPConstants.DIBS);
						tempSp.put("PURPOSE", orderRelParam.getAsString("MKK_AS_PURPOSE"));
						tempSp.put("SENDER_REFERENCE", orderRelParam.getAsString("SENDER_REFERENCE"));
						tempSp.put("ORDER_INDEX", orderRelParam.getAsString("ORDER_INDEX"));
						tempSp.put("MESSAGE_OID", orderRelParam.getAsString("MKK_AS_MSG_ID_OID"));
						tempSp.put("MSG_FUNCTION_OID", orderRelParam.getAsString("MKK_AS_MSG_FUNCTION_OID"));
						tempSp.put("SENDER_MEMBER", orderRelParam.getAsString("MKK_AS_SENDER_MEMBER"));

						try {
							makeNotification(tempSp, e, "1", true);
						}
						catch (KSPException e1) {
							MkkLogger.log(MkkLevel.WARN, "update >> error but ignored: " + e1.getMessage());
						}
						error = error.trim() + "Emir :" + (i + 1) + "," + "Error Reason : " + e.getMessage() + ",";
						continue;
					}
				}

			}

			String screenMessage = "";
			if (error.equals("")) {
				screenMessage = orderRelParam.getAsString("MKK_AS_MSG_ID") + " Referans Numarası ile Düzeltme İşlemleriniz Gerçekleştirilmiştir";
			}
			else {
				screenMessage = "Mesajınız " + orderRelParam.getAsString("MKK_AS_MSG_ID") + " Referans Numarası ile Kaydedilmiştir" + "\n" + "Alınan Hatalar: " + "\n" + error;
			}

			createScreenMessage(outBag, screenMessage);

		}
		catch (Exception e) {
			handleException(e);

		}
		return outBag;
	}

	/**
	 * Onaylanacak veya İptal Edilecek Olan Emir Listesindeki Kayıtları Ekrana Getirir.
	 * 
	 * @author merden
	 * @param inBag
	 * @return outBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.DIBS_AS_AS14_ORDER_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_DIBS_AS_AS14_ORDER_LIST)
 public static CSBag showOrderList(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			outBag = SPUtil.copySPIntoCSBag(DIBSUtil.getASTradeOrders(new SP()
					.put("UYE_KODU", inBag.get("UYE_KODU").toString())
					.put("TARIH", inBag.get("TARIH").toString())
			        .put("OP_STAT", DIBSConstants.DIBS_TRADE_ORDERS_OP_STAT_HATA)));
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}
}// end of class
