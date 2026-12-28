package tr.com.mkk.ksp.management.presentation.aurora;

import java.util.Arrays;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.base.AuroraServiceContent;
import tr.com.mkk.ksp.common.base.AuroraServiceRepository;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.menu.orm.MkkMenuPage;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.BaseConstants;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.MkkMenuPageModel;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

public class MessageCreator extends AuroraScreenUI {

	private static final String MSG_TYPE = "PQ"; // Page Query
	private static final String GENERAL_PARAM_KEY_CHECK_PURPOSE_AUTH = "CHECK_PURPOSE_AUTH";

	/**
	 * SERVICE : MKK_CREATE_MESSAGE
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_CREATE_MESSAGE)
	public static CSBag createMessage(CSBag inBag) throws CSException {
		String serviceName = "";
		// Pentest: WLUPG-1200
		boolean isCheckPurposeAuth = false;
		boolean isSenderReferenceParamExists = false;
		String incomingSenderReferenceParam = null;
		try {
			serviceName = inBag.get("MESSAGE_CREATOR_SERVICE_NAME").toString();

			AuroraServiceContent auroraService = AuroraServiceRepository.getService(serviceName);
			if (auroraService == null)
				return inBag;

			if (auroraService.getMessagePurpose() != null && !auroraService.getMessagePurpose().equals(AuroraPurposeEnum.PURPOSE_EMPTY)) {
				isCheckPurposeAuth = isPurposeMustBeChecked(auroraService.getMessagePurposeStr());

				// Dont use SENDER_REFERENCE param which came from screen
				if(inBag.existsBagKey(KSPConstants.MESSAGE_PARAM_SENDER_REFERENCE)) {
					incomingSenderReferenceParam = inBag.get(KSPConstants.MESSAGE_PARAM_SENDER_REFERENCE).toString();
					inBag.remove(KSPConstants.MESSAGE_PARAM_SENDER_REFERENCE);
					isSenderReferenceParamExists = true;
				}
					
				SP message;
				if (isCheckPurposeAuth)
					message = createMessage(inBag, MSG_TYPE, auroraService.getMessagePurposeStr());
				else
					message = createMessageWithoutCheckAuthentication(inBag, MSG_TYPE, auroraService.getMessagePurposeStr());

				inBag.put("GENERATED_MESSAGE_OID", message.getAsString("MESSAGE_OID"));
			}
		}
		catch (Exception e) {
			if (isCheckPurposeAuth)
				ExceptionHandler.throwCSException(e);

			MkkLogger.log(MkkLevel.ERROR, "[ " + serviceName + " ] Error occured while creating message. ErrorDesc : " + e.getMessage());
		}
		
		if(isSenderReferenceParamExists)
			inBag.put(KSPConstants.MESSAGE_PARAM_SENDER_REFERENCE, incomingSenderReferenceParam);

		return inBag;
	}

	/**
	 * SERVICE : MKK_CHECK_PAGE_AUTH
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_CHECK_PAGE_AUTH)
	public static CSBag checkPageAuth(CSBag inBag) throws CSException {
		try {
			String pageName = inBag.get("PAGE_NAME").toString();
			String destPageName = inBag.get("DEST_PAGE_NAME").toString();

			MkkMenuPage menuPage = new MkkMenuPageModel().findByPageName(pageName);
			if (menuPage != null && menuPage.isAuth()) {
				if (StringUtils.equals(pageName, destPageName))
					inBag.put("CORE_RC", "PAGE_NAME : " + pageName);
				else
					inBag.put("CORE_RC", "SOURCE_PAGE_NAME : " + pageName + "\nDEST_PAGE_NAME   : " + destPageName);

				inBag.put("CORE_SIGN", "");

				createMessage(inBag, menuPage.getMsgType(), menuPage.getMsgPurpose(), null, null, BaseConstants.CHANNEL_INTERNAL, true);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwCSException(e);
		}

		return inBag;
	}

	private static boolean isPurposeMustBeChecked(String purpose) {
		String checkPurposeAuths = CacheUtil.getGeneralParamValue(GENERAL_PARAM_KEY_CHECK_PURPOSE_AUTH, "");
		return Arrays.stream(checkPurposeAuths.split(KSPConstants.GENERAL_PARAM_DELIMITER)).anyMatch(purpose::equals);
	}
}