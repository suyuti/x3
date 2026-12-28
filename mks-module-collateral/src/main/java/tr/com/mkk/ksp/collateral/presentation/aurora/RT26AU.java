package tr.com.mkk.ksp.collateral.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.ksp.collateral.internal.CollateralConstants;
import tr.com.mkk.ksp.collateral.internal.CollateralUtil;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.intface.KSPParameterConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

/**
 * Rehin/Teminat çıkış ile ilgili onay/red işlevlerini yapmak için yazılmış bir sınıftır
 * 
 * @author vdogan
 * @ex-author gerdogdu
 */
public class RT26AU extends AuroraScreenUI implements ErrorConstants {

	/**
	 * İlgili Rehin/Teminat çıkış kabul işlevini gerçekletirir
	 * 
	 * @param inBag
	 * @return CSBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_RT26_ACCEPT)
 public static CSBag accept(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP orderRelParam = new SP();
		try {
			int totalSize = inBag.getSize(KSPParameterConstants.PARAM_KEY_ORDER_TABLE);

			if (totalSize == 0)
				ExceptionHandler.throwCSException(CollateralConstants.MSG_CHECK_RETRY);

			boolean check = false;
			for (int i = 0; i < totalSize; i++) {
				if (inBag.get(KSPParameterConstants.PARAM_KEY_ORDER_TABLE, i, KSPParameterConstants.PARAM_KEY_MKK_RT_CHECK).toString().equals("1")
						&& !inBag.get(KSPParameterConstants.PARAM_KEY_ORDER_TABLE, i, KSPParameterConstants.PARAM_KEY_MKK_RT_MKK_MSJ_NO).toString().equals("0")) {
					check = true;
					break;
				}
			}
			if (!check)
				ExceptionHandler.throwCSException(CollateralConstants.MSG_CHECK_ITEM);

			SP spOut = createMessage(inBag, KSPConstants.REHIN_TEMINAT, CollateralConstants.RT26_PURPOSE_ACCEPT);

			orderRelParam.setServiceName(MksServiceEnum.MKK_RT_EXIT_PL_ACCEPT);
			orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_MSG_ID_OID, spOut.getAsString(KSPParameterConstants.PARAM_KEY_MESSAGE_OID));
			orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_MSG_ID, spOut.getAsString(KSPParameterConstants.PARAM_KEY_MESSAGE_ID));
			orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_SENDER, CSSession.getSession().getSessionParameter(KSPConstants.CS_SESSION_PARAM_KEY_CORE_USER_CODE).toString());
			orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_SENDER_MEMBER, CSSession.getSession().getSessionParameter(KSPConstants.CS_SESSION_PARAM_KEY_CORE_ORGANIZATION_ID).toString());
			orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_MSG_FUNCTION_OID, spOut.getAsString(KSPParameterConstants.PARAM_KEY_MSG_FUNCTION_OID));
			orderRelParam.put(KSPParameterConstants.PARAM_KEY_SENDER_REFERENCE, "");
			orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_TYPE, KSPConstants.REHIN_TEMINAT);
			orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_PURPOSE, CollateralConstants.RT26_PURPOSE_ACCEPT);

			// Get Order Related Information
			StringBuilder errorBuilder = new StringBuilder();
			for (int i = 0; i < totalSize; i++) {
				if (inBag.get(KSPParameterConstants.PARAM_KEY_ORDER_TABLE, i, KSPParameterConstants.PARAM_KEY_MKK_RT_CHECK).toString().equals("1")) {
					orderRelParam.put(KSPParameterConstants.PARAM_KEY_ORDER_INDEX, i + 1);
					orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_MKK_MSJ_NO, inBag.get(KSPParameterConstants.PARAM_KEY_ORDER_TABLE, i, KSPParameterConstants.PARAM_KEY_MKK_RT_MKK_MSJ_NO).toString());
					orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_EMIR_SIRA_NO, inBag.get(KSPParameterConstants.PARAM_KEY_ORDER_TABLE, i, KSPParameterConstants.PARAM_KEY_MKK_RT_EMIR_SIRA_NO).toString());

					errorBuilder.append(
							CollateralUtil.executeInNewTxWithNotification(
									orderRelParam, 
									CollateralConstants.RT26_PURPOSE_ACCEPT_TVS, inBag.get(KSPParameterConstants.PARAM_KEY_ORDER_TABLE, i, KSPParameterConstants.PARAM_KEY_MKK_RT_MKK_MSJ_NO).toString(),
									inBag.get(KSPParameterConstants.PARAM_KEY_ORDER_TABLE, i, KSPParameterConstants.PARAM_KEY_MKK_RT_EMIR_SIRA_NO).toString(), 
									null, 
									null, 
									i
									)
							);
				}
			} // end of for

			if (errorBuilder.toString().isEmpty()) {
				createScreenMessage(outBag, orderRelParam.getAsString(KSPParameterConstants.PARAM_KEY_MKK_RT_MSG_ID) + " Referans Numarası ile Kabul Onay İşlemleriniz Gerçekleştirilmiştir");
			}
			else {
				createScreenMessage(outBag, CollateralConstants.MSG_MESSAGE + orderRelParam.getAsString(KSPParameterConstants.PARAM_KEY_MKK_RT_MSG_ID) + CollateralConstants.MSG_REF_NO_SAVE + "\n" + CollateralConstants.MSG_EXIST_ERROR + "\n" + errorBuilder.toString());
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}// end of save

	/**
	 * Ekran Üzerinden red işlevini gerçekleştirir
	 * 
	 * @param inBag
	 * @return CSBag
	 * @throws CSException
	 */

	@AuroraService(serviceName = AuroraServiceEnum.MKK_RT26_REFUSE)
 public static CSBag refuse(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP orderRelParam = new SP();
		try {
			int totalSize = inBag.getSize(KSPParameterConstants.PARAM_KEY_ORDER_TABLE);

			if (totalSize == 0)
				ExceptionHandler.throwCSException(CollateralConstants.MSG_CHECK_RETRY);

			boolean check = false;
			for (int i = 0; i < totalSize; i++) {
				if (inBag.get(KSPParameterConstants.PARAM_KEY_ORDER_TABLE, i, KSPParameterConstants.PARAM_KEY_MKK_RT_CHECK).toString().equals("1")
						&& !inBag.get(KSPParameterConstants.PARAM_KEY_ORDER_TABLE, i, KSPParameterConstants.PARAM_KEY_MKK_RT_MKK_MSJ_NO).toString().equals("0")) {
					check = true;
					break;
				}
			}
			if (!check)
				ExceptionHandler.throwCSException(CollateralConstants.MSG_CHECK_ITEM);

			SP spOut = createMessage(inBag, KSPConstants.REHIN_TEMINAT, CollateralConstants.RT26_PURPOSE_REFUSE);

			orderRelParam.setServiceName(MksServiceEnum.MKK_RT_EXIT_PL_REFUSE);
			orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_MSG_ID_OID, spOut.getAsString(KSPParameterConstants.PARAM_KEY_MESSAGE_OID));
			orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_MSG_ID, spOut.getAsString(KSPParameterConstants.PARAM_KEY_MESSAGE_ID));
			orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_SENDER, CSSession.getSession().getSessionParameter(KSPConstants.CS_SESSION_PARAM_KEY_CORE_USER_CODE).toString());
			orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_SENDER_MEMBER, CSSession.getSession().getSessionParameter(KSPConstants.CS_SESSION_PARAM_KEY_CORE_ORGANIZATION_ID).toString());
			orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_MSG_FUNCTION_OID, spOut.getAsString(KSPParameterConstants.PARAM_KEY_MSG_FUNCTION_OID));
			orderRelParam.put(KSPParameterConstants.PARAM_KEY_SENDER_REFERENCE, "");
			orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_TYPE, KSPConstants.REHIN_TEMINAT);
			orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_PURPOSE, CollateralConstants.RT26_PURPOSE_REFUSE);

			// Get Order Related Information
			StringBuilder errorBuilder = new StringBuilder();
			for (int i = 0; i < totalSize; i++) {
				if (inBag.get(KSPParameterConstants.PARAM_KEY_ORDER_TABLE, i, KSPParameterConstants.PARAM_KEY_MKK_RT_CHECK).toString().equals("1")) {
					orderRelParam.put(KSPParameterConstants.PARAM_KEY_ORDER_INDEX, i + 1);
					orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_MKK_MSJ_NO, inBag.get(KSPParameterConstants.PARAM_KEY_ORDER_TABLE, i, KSPParameterConstants.PARAM_KEY_MKK_RT_MKK_MSJ_NO).toString());
					orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_EMIR_SIRA_NO, inBag.get(KSPParameterConstants.PARAM_KEY_ORDER_TABLE, i, KSPParameterConstants.PARAM_KEY_MKK_RT_EMIR_SIRA_NO).toString());
					orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_EXP, inBag.get(KSPParameterConstants.PARAM_KEY_ORDER_TABLE, i, KSPParameterConstants.PARAM_KEY_MKK_RT_EXP).toString());

					errorBuilder.append(
							CollateralUtil.executeInNewTxWithNotification(
									orderRelParam, 
									null, 
									inBag.get(KSPParameterConstants.PARAM_KEY_ORDER_TABLE, i, KSPParameterConstants.PARAM_KEY_MKK_RT_MKK_MSJ_NO).toString(),
									inBag.get(KSPParameterConstants.PARAM_KEY_ORDER_TABLE, i, KSPParameterConstants.PARAM_KEY_MKK_RT_EMIR_SIRA_NO).toString(), 
									inBag.get(KSPParameterConstants.PARAM_KEY_ORDER_TABLE, i, KSPParameterConstants.PARAM_KEY_MKK_RT_EXP).toString(),
									null, 
									i
									)
							);
				}
			} // end of for

			if (errorBuilder.toString().isEmpty()) {
				createScreenMessage(outBag, orderRelParam.getAsString(KSPParameterConstants.PARAM_KEY_MKK_RT_MSG_ID) + " Referans Numarası ile Red Onay İşlemleriniz Gerçekleştirilmiştir");
			}
			else {
				createScreenMessage(outBag, CollateralConstants.MSG_MESSAGE + orderRelParam.getAsString(KSPParameterConstants.PARAM_KEY_MKK_RT_MSG_ID) + " Referans Numarası ile Kaydedilmiştir" + "\n" + "Alınan Hatalar: " + "\n" + errorBuilder.toString());
			}

		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}// end of save

	/**
	 * Ekran Üzerinden güncelle işlevini gerçekleştirir
	 * 
	 * @param inBag
	 * @return CSBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_RT26_UPDATE)
 public static CSBag update(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP orderRelParam = new SP();
		try {
			int totalSize = inBag.getSize(KSPParameterConstants.PARAM_KEY_ORDER_TABLE);

			if (totalSize == 0)
				ExceptionHandler.throwCSException(CollateralConstants.MSG_CHECK_RETRY);

			boolean check = false;
			for (int i = 0; i < totalSize; i++) {
				if (inBag.get(KSPParameterConstants.PARAM_KEY_ORDER_TABLE, i, KSPParameterConstants.PARAM_KEY_MKK_RT_CHECK).toString().equals("1")
						&& !inBag.get(KSPParameterConstants.PARAM_KEY_ORDER_TABLE, i, KSPParameterConstants.PARAM_KEY_MKK_RT_MKK_MSJ_NO).toString().equals("0")) {
					check = true;
					break;
				}
			}
			if (!check)
				ExceptionHandler.throwCSException(CollateralConstants.MSG_CHECK_ITEM);

			SP spOut = createMessage(inBag, KSPConstants.REHIN_TEMINAT, CollateralConstants.RT26_PURPOSE_CORRECTION);

			orderRelParam.setServiceName(MksServiceEnum.MKK_RT_EXIT_PL_FINAL_CORRECTION);
			orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_MSG_ID_OID, spOut.getAsString(KSPParameterConstants.PARAM_KEY_MESSAGE_OID));
			orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_MSG_ID, spOut.getAsString(KSPParameterConstants.PARAM_KEY_MESSAGE_ID));
			orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_SENDER, CSSession.getSession().getSessionParameter(KSPConstants.CS_SESSION_PARAM_KEY_CORE_USER_CODE).toString());
			orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_SENDER_MEMBER, CSSession.getSession().getSessionParameter(KSPConstants.CS_SESSION_PARAM_KEY_CORE_ORGANIZATION_ID).toString());
			orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_MSG_FUNCTION_OID, spOut.getAsString(KSPParameterConstants.PARAM_KEY_MSG_FUNCTION_OID));
			orderRelParam.put(KSPParameterConstants.PARAM_KEY_SENDER_REFERENCE, "");
			orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_TYPE, KSPConstants.REHIN_TEMINAT);
			orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_PURPOSE, CollateralConstants.RT26_PURPOSE_CORRECTION);

			// Get Order Related Information
			StringBuilder errorBuilder = new StringBuilder();
			for (int i = 0; i < totalSize; i++) {
				if (inBag.get(KSPParameterConstants.PARAM_KEY_ORDER_TABLE, i, KSPParameterConstants.PARAM_KEY_MKK_RT_CHECK).toString().equals("1")) {
					orderRelParam.put(KSPParameterConstants.PARAM_KEY_ORDER_INDEX, i + 1);
					orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_MKK_MSJ_NO, inBag.get(KSPParameterConstants.PARAM_KEY_ORDER_TABLE, i, KSPParameterConstants.PARAM_KEY_MKK_RT_MKK_MSJ_NO).toString());
					orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_EMIR_SIRA_NO, inBag.get(KSPParameterConstants.PARAM_KEY_ORDER_TABLE, i, KSPParameterConstants.PARAM_KEY_MKK_RT_EMIR_SIRA_NO).toString());
					orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_EXP, inBag.get(KSPParameterConstants.PARAM_KEY_ORDER_TABLE, i, KSPParameterConstants.PARAM_KEY_MKK_RT_EXP).toString());

					errorBuilder.append(
							CollateralUtil.executeInNewTxWithNotification(
									orderRelParam, 
									null, 
									inBag.get(KSPParameterConstants.PARAM_KEY_ORDER_TABLE, i, KSPParameterConstants.PARAM_KEY_MKK_RT_MKK_MSJ_NO).toString(),
									inBag.get(KSPParameterConstants.PARAM_KEY_ORDER_TABLE, i, KSPParameterConstants.PARAM_KEY_MKK_RT_EMIR_SIRA_NO).toString(), 
									null,
									inBag.get(KSPParameterConstants.PARAM_KEY_ORDER_TABLE, i, KSPParameterConstants.PARAM_KEY_MKK_RT_EXP).toString(),
									i
									)
							);
				}
			} // end of for

			if (errorBuilder.toString().isEmpty()) {
				createScreenMessage(outBag, orderRelParam.getAsString(KSPParameterConstants.PARAM_KEY_MKK_RT_MSG_ID) + " Referans Numarası ile Düzeltme İşlemleriniz Gerçekleştirilmiştir");
			}
			else {
				createScreenMessage(outBag, CollateralConstants.MSG_MESSAGE + orderRelParam.getAsString(KSPParameterConstants.PARAM_KEY_MKK_RT_MSG_ID) + CollateralConstants.MSG_REF_NO_SAVE + "\n" + CollateralConstants.MSG_EXIST_ERROR + "\n" + errorBuilder.toString());
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}// end of save

	/**
	 * Kabul veya red edilecek ilgili Rehin/Teminat çıkış bilgisini ekrana getirir
	 * 
	 * @author gerdogdu
	 * @param inBag
	 * @return CSBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_RT26_SHOW_EXIT_FINAL_ORDER_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_RT26_SHOW_EXIT_FINAL_ORDER_LIST)
 public static CSBag showRtExitFinalOrderList(CSBag inBag) throws CSException {
		return CollateralUtil.getRtExitOrderList(inBag, new String[] { CollateralConstants.ILK_KABUL, CollateralConstants.ILK_RED });
	}

}// end of class
