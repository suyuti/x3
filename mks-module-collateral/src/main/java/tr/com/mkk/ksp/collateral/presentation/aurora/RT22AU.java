package tr.com.mkk.ksp.collateral.presentation.aurora;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_CHECK;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_EMIR_SIRA_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_EXP;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_MKK_MSJ_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_MSG_FUNCTION_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_MSG_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_MSG_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_SENDER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_SENDER_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_INDEX;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_TABLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_REFERENCE;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.ksp.collateral.internal.CollateralConstants;
import tr.com.mkk.ksp.collateral.internal.CollateralUtil;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

/**
 * Rehin/Teminat çıkış onay işlemleri için yazılmış bir sınıftır
 * 
 * @author vdogan
 * @ex-author gerdogdu
 */
public class RT22AU extends AuroraScreenUI implements ErrorConstants, KSPConstants {

	/**
	 * Ekran Üzerinden Rehin/Teminat çıkış onay işlevini gerçekleştirir
	 * 
	 * @param inBag
	 * @return CSBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_RT22_APPROVE)
	public static CSBag approve(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		
		try {
			int totalSize = inBag.getSize(PARAM_KEY_ORDER_TABLE);
			if (totalSize == 0)
				ExceptionHandler.throwCSException(CollateralConstants.MSG_CHECK_RETRY);

			boolean check = false;
			for (int i = 0; i < totalSize; i++) {
				if (inBag.get(PARAM_KEY_ORDER_TABLE, i, PARAM_KEY_MKK_RT_CHECK).toString().equals("1")
						&& !inBag.get(PARAM_KEY_ORDER_TABLE, i, PARAM_KEY_MKK_RT_MKK_MSJ_NO).toString().equals("0")) {
					check = true;
					break;
				}
			}

			if (!check)
				ExceptionHandler.throwCSException(CollateralConstants.MSG_CHECK_ITEM);

			SP spOut = createMessage(inBag, KSPConstants.REHIN_TEMINAT, CollateralConstants.RT22_PURPOSE_APPROVE);

			SP orderRelParam = new SP();
			orderRelParam.setServiceName(MksServiceEnum.MKK_RT_EXIT_PL_APPROVE);
			orderRelParam.put(PARAM_KEY_MKK_RT_SENDER, CSSession.getSession().getSessionParameter(CS_SESSION_PARAM_KEY_CORE_USER_CODE).toString());
			orderRelParam.put(PARAM_KEY_MKK_RT_SENDER_MEMBER, CSSession.getSession().getSessionParameter(CS_SESSION_PARAM_KEY_CORE_ORGANIZATION_ID).toString());
			orderRelParam.put(PARAM_KEY_MKK_RT_MSG_ID_OID, spOut.getAsString(MESSAGE_PARAM_MESSAGE_OID));
			orderRelParam.put(PARAM_KEY_MKK_RT_MSG_ID, spOut.getAsString(MESSAGE_PARAM_MESSAGE_ID));
			orderRelParam.put(PARAM_KEY_MKK_RT_MSG_FUNCTION_OID, spOut.getAsString(MESSAGE_PARAM_MSG_FUNCTION_OID));
			orderRelParam.put(PARAM_KEY_SENDER_REFERENCE, "");
			orderRelParam.put(PARAM_KEY_MKK_RT_TYPE, KSPConstants.REHIN_TEMINAT);
			orderRelParam.put(PARAM_KEY_MKK_RT_PURPOSE, CollateralConstants.RT22_PURPOSE_APPROVE);

			String serviceResult;
			StringBuilder errorMessageBuilder = new StringBuilder();
			
			// Get Order Related Information
			for (int i = 0; i < totalSize; i++) {
				if (inBag.get(PARAM_KEY_ORDER_TABLE, i, PARAM_KEY_MKK_RT_CHECK).toString().equals("1")) {
					orderRelParam.put(PARAM_KEY_ORDER_INDEX, i + 1);
					orderRelParam.put(PARAM_KEY_MKK_RT_MKK_MSJ_NO, inBag.get(PARAM_KEY_ORDER_TABLE, i, PARAM_KEY_MKK_RT_MKK_MSJ_NO).toString());
					orderRelParam.put(PARAM_KEY_MKK_RT_EMIR_SIRA_NO, inBag.get(PARAM_KEY_ORDER_TABLE, i, PARAM_KEY_MKK_RT_EMIR_SIRA_NO).toString());

					serviceResult = CollateralUtil.executeInNewTxWithNotification(orderRelParam, 
							   CollateralConstants.RT22_PURPOSE_APPROVE_TVS,
							   inBag.get(PARAM_KEY_ORDER_TABLE, i, PARAM_KEY_MKK_RT_MKK_MSJ_NO).toString(), 
							   inBag.get(PARAM_KEY_ORDER_TABLE, i, PARAM_KEY_MKK_RT_EMIR_SIRA_NO).toString(), 
							   "", // CANCEL_EXP
							   "", // CORRECT_EXP
							   i);

					if (StringUtils.isNotEmpty(serviceResult))
						errorMessageBuilder.append(serviceResult);
					
				}
			}

			if (errorMessageBuilder.length() == 0)
				createScreenMessage(outBag, orderRelParam.getAsString(PARAM_KEY_MKK_RT_MSG_ID) + " Referans Numarası ile Onay İşlemleriniz Gerçekleştirilmiştir");
			else
				createScreenMessage(outBag, CollateralUtil.getErrorMessage(orderRelParam.getAsString(PARAM_KEY_MKK_RT_MSG_ID), errorMessageBuilder));
		}
		catch (Exception e) {
			handleException(e);
		}
		
		return outBag;
	}

	/**
	 * Ekran Üzerinden Rehin/Teminat çıkış iptal işlevini gerçekleştirir
	 * 
	 * @param inBag
	 * @return CSBag
	 * @throws CSException
	 */

	@AuroraService(serviceName = AuroraServiceEnum.MKK_RT22_CANCEL)
	public static CSBag cancel(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			int totalSize = inBag.getSize(PARAM_KEY_ORDER_TABLE);
			if (totalSize == 0)
				ExceptionHandler.throwCSException(CollateralConstants.MSG_CHECK_RETRY);

			boolean check = false;
			for (int i = 0; i < totalSize; i++) {
				if (inBag.get(PARAM_KEY_ORDER_TABLE, i, PARAM_KEY_MKK_RT_CHECK).toString().equals("1")
						&& !inBag.get(PARAM_KEY_ORDER_TABLE, i, PARAM_KEY_MKK_RT_MKK_MSJ_NO).toString().equals("0")) {
					check = true;
					break;
				}
			}

			if (!check)
				ExceptionHandler.throwCSException(CollateralConstants.MSG_CHECK_ITEM);

			SP spOut = createMessage(inBag, KSPConstants.REHIN_TEMINAT, CollateralConstants.RT22_PURPOSE_CANCEL);

			SP orderRelParam = new SP();
			orderRelParam.setServiceName(MksServiceEnum.MKK_RT_EXIT_PL_CANCEL);
			orderRelParam.put(PARAM_KEY_MKK_RT_SENDER, CSSession.getSession().getSessionParameter(CS_SESSION_PARAM_KEY_CORE_USER_CODE).toString());
			orderRelParam.put(PARAM_KEY_MKK_RT_SENDER_MEMBER, CSSession.getSession().getSessionParameter(CS_SESSION_PARAM_KEY_CORE_ORGANIZATION_ID).toString());
			orderRelParam.put(PARAM_KEY_MKK_RT_MSG_ID, spOut.getAsString(MESSAGE_PARAM_MESSAGE_ID));
			orderRelParam.put(PARAM_KEY_MKK_RT_MSG_FUNCTION_OID, spOut.getAsString(MESSAGE_PARAM_MSG_FUNCTION_OID));
			orderRelParam.put(PARAM_KEY_SENDER_REFERENCE, spOut.getAsString(MESSAGE_PARAM_SENDER_REFERENCE));
			orderRelParam.put(PARAM_KEY_MKK_RT_MSG_ID_OID, spOut.getAsString(MESSAGE_PARAM_MESSAGE_OID));
			orderRelParam.put(PARAM_KEY_MKK_RT_TYPE, spOut.getAsString(MESSAGE_PARAM_TYPE));
			orderRelParam.put(PARAM_KEY_MKK_RT_PURPOSE, spOut.getAsString(MESSAGE_PARAM_PURPOSE));

			String serviceResult;
			StringBuilder errorMessageBuilder = new StringBuilder();
			
			// Get Order Related Information
			for (int i = 0; i < totalSize; i++) {
				if (inBag.get(PARAM_KEY_ORDER_TABLE, i, PARAM_KEY_MKK_RT_CHECK).toString().equals("1")) {
					orderRelParam.put(PARAM_KEY_ORDER_INDEX, i + 1);
					orderRelParam.put(PARAM_KEY_MKK_RT_MKK_MSJ_NO, inBag.get(PARAM_KEY_ORDER_TABLE, i, PARAM_KEY_MKK_RT_MKK_MSJ_NO).toString());
					orderRelParam.put(PARAM_KEY_MKK_RT_EMIR_SIRA_NO, inBag.get(PARAM_KEY_ORDER_TABLE, i, PARAM_KEY_MKK_RT_EMIR_SIRA_NO).toString());
					orderRelParam.put(PARAM_KEY_MKK_RT_EXP, inBag.get(PARAM_KEY_ORDER_TABLE, i, PARAM_KEY_MKK_RT_EXP).toString());

					serviceResult = CollateralUtil.executeInNewTxWithNotification(orderRelParam, 
							   "",
							   inBag.get(PARAM_KEY_ORDER_TABLE, i, PARAM_KEY_MKK_RT_MKK_MSJ_NO).toString(), 
							   inBag.get(PARAM_KEY_ORDER_TABLE, i, PARAM_KEY_MKK_RT_EMIR_SIRA_NO).toString(), 
							   inBag.get(PARAM_KEY_ORDER_TABLE, i, PARAM_KEY_MKK_RT_EXP).toString(), // CANCEL_EXP
							   "", // CORRECT_EXP
							   i);

					if (StringUtils.isNotEmpty(serviceResult))
						errorMessageBuilder.append(serviceResult);
				}
			}

			if (errorMessageBuilder.length() == 0)
				createScreenMessage(outBag, orderRelParam.getAsString(PARAM_KEY_MKK_RT_MSG_ID) + " Referans Numarası ile İptal İşlemleriniz Gerçekleştirilmiştir");
			else
				createScreenMessage(outBag, CollateralUtil.getErrorMessage(orderRelParam.getAsString(PARAM_KEY_MKK_RT_MSG_ID), errorMessageBuilder));

		}
		catch (Exception e) {
			handleException(e);
		}
		
		return outBag;
	}

	/**
	 * Ekran Üzerinden Rehin/Teminat çıkış güncelle işlevini gerçekleştirir
	 * 
	 * @param inBag
	 * @return CSBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_RT22_UPDATE)
	public static CSBag update(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			int totalSize = inBag.getSize(PARAM_KEY_ORDER_TABLE);
			if (totalSize == 0)
				ExceptionHandler.throwCSException(CollateralConstants.MSG_CHECK_RETRY);

			boolean check = false;
			for (int i = 0; i < totalSize; i++) {
				if (inBag.get(PARAM_KEY_ORDER_TABLE, i, PARAM_KEY_MKK_RT_CHECK).toString().equals("1")
						&& !inBag.get(PARAM_KEY_ORDER_TABLE, i, PARAM_KEY_MKK_RT_MKK_MSJ_NO).toString().equals("0")) {
					check = true;
					break;
				}
			}

			if (!check)
				ExceptionHandler.throwCSException(CollateralConstants.MSG_CHECK_ITEM);

			SP spOut = createMessage(inBag, KSPConstants.REHIN_TEMINAT, CollateralConstants.RT22_PURPOSE_CORRECTION);

			SP orderRelParam = new SP();
			orderRelParam.setServiceName(MksServiceEnum.MKK_RT_EXIT_PL_FIRST_CORRECTION);
			orderRelParam.put(PARAM_KEY_MKK_RT_MSG_ID, spOut.getAsString(MESSAGE_PARAM_MESSAGE_ID));
			orderRelParam.put(PARAM_KEY_MKK_RT_SENDER_MEMBER, CSSession.getSession().getSessionParameter(CS_SESSION_PARAM_KEY_CORE_ORGANIZATION_ID).toString());
			orderRelParam.put(PARAM_KEY_MKK_RT_SENDER, CSSession.getSession().getSessionParameter(CS_SESSION_PARAM_KEY_CORE_USER_CODE).toString());
			orderRelParam.put(PARAM_KEY_MKK_RT_MSG_FUNCTION_OID, spOut.getAsString(MESSAGE_PARAM_MSG_FUNCTION_OID));
			orderRelParam.put(PARAM_KEY_SENDER_REFERENCE, spOut.getAsString(MESSAGE_PARAM_SENDER_REFERENCE));
			orderRelParam.put(PARAM_KEY_MKK_RT_MSG_ID_OID, spOut.getAsString(MESSAGE_PARAM_MESSAGE_OID));
			orderRelParam.put(PARAM_KEY_MKK_RT_TYPE, spOut.getAsString(MESSAGE_PARAM_TYPE));
			orderRelParam.put(PARAM_KEY_MKK_RT_PURPOSE, spOut.getAsString(MESSAGE_PARAM_PURPOSE));

			String serviceResult;
			StringBuilder errorMessageBuilder = new StringBuilder();
			
			// Get Order Related Information
			for (int i = 0; i < totalSize; i++) {
				if (inBag.get(PARAM_KEY_ORDER_TABLE, i, PARAM_KEY_MKK_RT_CHECK).toString().equals("1")) {
					orderRelParam.put(PARAM_KEY_ORDER_INDEX, i + 1);
					orderRelParam.put(PARAM_KEY_MKK_RT_MKK_MSJ_NO, inBag.get(PARAM_KEY_ORDER_TABLE, i, PARAM_KEY_MKK_RT_MKK_MSJ_NO).toString());
					orderRelParam.put(PARAM_KEY_MKK_RT_EMIR_SIRA_NO, inBag.get(PARAM_KEY_ORDER_TABLE, i, PARAM_KEY_MKK_RT_EMIR_SIRA_NO).toString());
					orderRelParam.put(PARAM_KEY_MKK_RT_EXP, inBag.get(PARAM_KEY_ORDER_TABLE, i, PARAM_KEY_MKK_RT_EXP).toString());

					serviceResult = CollateralUtil.executeInNewTxWithNotification(orderRelParam, 
							   "",
							   inBag.get(PARAM_KEY_ORDER_TABLE, i, PARAM_KEY_MKK_RT_MKK_MSJ_NO).toString(), 
							   inBag.get(PARAM_KEY_ORDER_TABLE, i, PARAM_KEY_MKK_RT_EMIR_SIRA_NO).toString(), 
							   "", // CANCEL_EXP
							   inBag.get(PARAM_KEY_ORDER_TABLE, i, PARAM_KEY_MKK_RT_EXP).toString(), // CORRECT_EXP
							   i);

					if (StringUtils.isNotEmpty(serviceResult))
						errorMessageBuilder.append(serviceResult);
				}
			}

			if (errorMessageBuilder.length() == 0)
				createScreenMessage(outBag, orderRelParam.getAsString(PARAM_KEY_MKK_RT_MSG_ID) + " Referans Numarası ile Düzeltme İşlemleriniz Gerçekleştirilmiştir");
			else
				createScreenMessage(outBag, CollateralUtil.getErrorMessage(orderRelParam.getAsString(PARAM_KEY_MKK_RT_MSG_ID), errorMessageBuilder));
			
		}
		catch (Exception e) {
			handleException(e);
		}
		
		return outBag;
	}

	/**
	 * Onaylanacak veya İptal Edilecek Olan Emir Listesindeki Kayıtları Ekrana Getirir.
	 * 
	 * @author gerdogdu
	 * @param inBag
	 * @return outBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_RT22_SHOW_EXIT_ORDER_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_RT22_SHOW_EXIT_ORDER_LIST)
	public static CSBag showRtExitOrderList(CSBag inBag) throws CSException {
		return CollateralUtil.getRtExitOrderList(inBag, new String[] { CollateralConstants.GIRIS, CollateralConstants.ONAY_DUZELTME });
	}
}