package tr.com.mkk.ksp.notification.presentation.aurora;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ATTACH_FILE_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ATTACH_TEMPLATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ATTACH_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ECAS_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LANGUAGE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MODIFICATION_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_FUNCTION;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_FUNC_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_TYPE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_NOTTEMPLATES;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_INDEX;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PROCESS_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RENDERER_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEARCH_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SORGULA;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TEMPLATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TEMPLATE_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TEMPLATE_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CATEGORY;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.ksp.accesscontrol.orm.MsgFunction;
import tr.com.mkk.ksp.common.Base64Util;
import tr.com.mkk.ksp.common.MsgFunctionUtil;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.NotificationTemplateModel;
import tr.com.mkk.ksp.core.util.XmlUtil;
import tr.com.mkk.ksp.notification.BS12;
import tr.com.mkk.ksp.notification.internal.BSConstants;
import tr.com.mkk.ksp.notification.internal.BSUtil;
import tr.com.mkk.ksp.notification.orm.NotificationSimpleTemplate;
import tr.com.mkk.ksp.notification.orm.NotificationSimpleTemplate.TemplateRendererType;
import tr.com.mkk.ksp.notification.orm.NotificationTemplate;

/**
 * 
 * @author osenkal
 *
 */
public class BS12AU extends AuroraScreenUI {

	/**
	 * 
	 * AURORA Servis: MKK_BS12_GETONENOTIFICATIONTEMPLATEDEF_000 Şablon tanımları tablosunda bir satır seçildiğinde, satırın detayını göstermek için kullanılır.
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_BS12_GETONENOTIFICATIONTEMPLATEDEF_000, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_BS12_GETONENOTIFICATIONTEMPLATEDEF_000)
	public static CSBag getOneNotificationTemplateDef(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		String oid = inBag.get(PARAM_KEY_OID).toString();
		try {
			NotificationSimpleTemplate notTemplate = CacheHelper.getCacheByOid(oid, NotificationTemplate.class, NotificationSimpleTemplate.class);
			outBag.put(PARAM_KEY_OID, notTemplate.getObjid());
			outBag.put(PARAM_KEY_TEMPLATE_CODE, notTemplate.getTemplateCode());
			outBag.put(PARAM_KEY_TEMPLATE_DESC, notTemplate.getTemplateDesc());

			String msgFunctionOid = notTemplate.getMsgFunctionOid();
			String msgType = "";
			String msgFuncCode = "";

			SP spMsgFunc = null;
			if (msgFunctionOid != null) {
				spMsgFunc = BSUtil.getDefinedMsgFunc(notTemplate.getMsgFunctionOid());
				msgType = BSUtil.getDefinedMsgTypeCode(spMsgFunc.getAsString(PARAM_KEY_MSG_TYPE_OID));
				msgFuncCode = spMsgFunc.getAsString(PARAM_KEY_MSG_FUNC_CODE);
			}

			outBag.put(PARAM_KEY_MSG_TYPE, msgType);
			outBag.put(PARAM_KEY_MSG_FUNCTION, msgFuncCode);
			outBag.put(PARAM_KEY_TEMPLATE, notTemplate.getTemplate());
			outBag.put(PARAM_KEY_ATTACH_TEMPLATE, notTemplate.getAttachTemplate() != null ? Base64Util.getBase64Encoder(notTemplate.getAttachTemplate()) : "");
			outBag.put(PARAM_KEY_ATTACH_TYPE, notTemplate.getAttachType());
			outBag.put(PARAM_KEY_ATTACH_FILE_NAME, notTemplate.getAttachFileName());
			outBag.put(PARAM_KEY_RENDERER_TYPE, notTemplate.getRendererType().getRendererType());
			outBag.put(PARAM_KEY_LANGUAGE, notTemplate.getLanguage());
			outBag.put(PARAM_KEY_ECAS_TYPE, notTemplate.getEcasType());
			outBag.put(PARAM_KEY_CATEGORY, notTemplate.getCategory());

		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * 
	 * AURORA Servis: MKK_BS12_SAVE_000 Şablon tanımlarını ekleme-güncelleme-silme için yazılmış servistir.
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_BS12_SAVE_000, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_BS12_SAVE_000)
	public static CSBag create(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		String msgId = "";
		SP spIn = new SP();
		try {
			// PROCESS_TYPE key'i hangi butona basildigini tutar
			String processType = inBag.get(PARAM_KEY_PROCESS_TYPE).toString();

			if (!processType.equals("2") && TemplateRendererType.XSLT.getRendererType().equals(inBag.get(PARAM_KEY_RENDERER_TYPE).toString())) {
				// Test xslt template
				try {
					XmlUtil.createXSLTTemplate(inBag.get(PARAM_KEY_TEMPLATE).toString());
				}
				catch (Exception e) {
					ExceptionHandler.throwCSException("Şablonda hata bulunmaktadır !\n" + e.getMessage());
				}
			}

			// Oncelikle mesaj alinma islemi yapilir
			String msgFunction = "";
			if (processType.equals("0")) {
				msgFunction = BSConstants.PURPOSE_NEW_TEMPLATE;
			}
			else if (processType.equals("1")) {
				msgFunction = BSConstants.PURPOSE_UPDATE_TEMPLATE;
			}
			else if (processType.equals("2")) {
				msgFunction = BSConstants.PURPOSE_DELETE_TEMPLATE;
			}

			spIn.impose(inBag.expose());

			spIn.putAll(createMessage(inBag, KSPConstants.BILDIRIM, msgFunction, CSSession.getSession().getSessionParameter(KSPConstants.CS_SESSION_PARAM_KEY_CORE_ORGANIZATION_ID).toString()));

			msgId = spIn.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_ID);

			spIn.put(PARAM_KEY_ORDER_INDEX, 1);
			spIn.put(PARAM_KEY_MSG_TYPE, inBag.get(PARAM_KEY_MSG_TYPE).toString());
			spIn.put(PARAM_KEY_MSG_FUNCTION, inBag.get(PARAM_KEY_MSG_FUNCTION).toString());
			spIn.put(PARAM_KEY_ATTACH_TYPE, inBag.get(PARAM_KEY_ATTACH_TYPE).toString());
			spIn.put(PARAM_KEY_ATTACH_TEMPLATE, inBag.get(PARAM_KEY_ATTACH_TEMPLATE).toString());
			spIn.put(PARAM_KEY_ATTACH_FILE_NAME, inBag.get(PARAM_KEY_ATTACH_FILE_NAME).toString());
			spIn.put(PARAM_KEY_TEMPLATE, inBag.get(PARAM_KEY_TEMPLATE).toString());
			spIn.put(PARAM_KEY_TEMPLATE_CODE, inBag.get(PARAM_KEY_TEMPLATE_CODE).toString());
			spIn.put(PARAM_KEY_TEMPLATE_DESC, inBag.get(PARAM_KEY_TEMPLATE_DESC).toString());
			spIn.put(PARAM_KEY_RENDERER_TYPE, inBag.get(PARAM_KEY_RENDERER_TYPE).toString());
			spIn.put(PARAM_KEY_LANGUAGE, inBag.get(PARAM_KEY_LANGUAGE).toString());
			spIn.put(PARAM_KEY_ECAS_TYPE, inBag.get(PARAM_KEY_ECAS_TYPE).toString());
			spIn.put(PARAM_KEY_CATEGORY, inBag.get(PARAM_KEY_CATEGORY).toString());

			// Eger Ekle butonuna basildiysa
			if (processType.equals("0")) {
				spIn.put(PARAM_KEY_MODIFICATION_TYPE, KSPConstants.AU_PROCESS_TYPE_CREATE);
				BS12.templateModificationDispatcher(spIn);

				CacheUtil.refreshCache(NotificationTemplate.class, spIn.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID));
			}
			// Eger Guncelle butonuna basildiysa
			else if (processType.equals("1")) {
				spIn.put(PARAM_KEY_MODIFICATION_TYPE, KSPConstants.AU_PROCESS_TYPE_UPDATE);
				BS12.templateModificationDispatcher(spIn);

				CacheUtil.refreshCache(NotificationTemplate.class, spIn.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID));
			}
			// Eger Sil butonuna basildiysa
			else if (processType.equals("2")) {
				NotificationSimpleTemplate notTemplate = new NotificationTemplateModel().findNotificationTemplateByTemplateCode(inBag.get(PARAM_KEY_TEMPLATE_CODE).toString());
				if (notTemplate == null)
					ExceptionHandler.throwCSException("İlgili şablon kodu bulunamamıştır.");

				spIn.put(PARAM_KEY_MODIFICATION_TYPE, KSPConstants.AU_PROCESS_TYPE_DELETE);
				BS12.templateModificationDispatcher(spIn);

				CacheUtil.refreshCacheWithClear(NotificationTemplate.class, spIn.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID));
			}

			createSuccessScreenMessage(outBag, msgId);

		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * 
	 * AURORA Servis: MKK_BS12_GETNOTIFICATIONTEMPLATEDEFS_000 Daha önceden yapılmış olan şablon tanımlarını tablo halinde listeler.
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_BS12_GETNOTIFICATIONTEMPLATEDEFS_000, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_BS12_GETNOTIFICATIONTEMPLATEDEFS_000)
	public static CSBag getNotificationTemplateDefs(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		List<NotificationSimpleTemplate> notifTemplateList = new ArrayList<>();

		boolean search = inBag.existsBagKey(PARAM_KEY_SORGULA);
		String searchParam = inBag.existsBagKey(PARAM_KEY_SEARCH_TYPE) ? inBag.get(PARAM_KEY_SEARCH_TYPE).toString() : null;
		String templateCode = inBag.existsBagKey(PARAM_KEY_TEMPLATE_CODE) ? inBag.get(PARAM_KEY_TEMPLATE_CODE).toString() : null;
		String msgFunction = inBag.existsBagKey(PARAM_KEY_MSG_FUNCTION) ? inBag.get(PARAM_KEY_MSG_FUNCTION).toString() : null;
		String msgType = inBag.existsBagKey(PARAM_KEY_MSG_TYPE) ? inBag.get(PARAM_KEY_MSG_TYPE).toString() : null;

		ArrayList<String> msgFunctionOidList = new ArrayList<>();
		try {
			if (search) {
				NotificationTemplateModel notTemplateModel = new NotificationTemplateModel();
				
				if (templateCode != null) {
					notifTemplateList.add(notTemplateModel.findNotificationTemplateByTemplateCode(templateCode));
				}
				else {
					if (msgFunction != null && msgType != null)
						msgFunctionOidList.add(BSUtil.getDefinedMsgFuncOid(msgType, msgFunction));
					else if (msgType != null)
						msgFunctionOidList = new MsgFunctionUtil().getMsgFunctionObjidListByMsgType(msgType);

					if (msgFunctionOidList != null) {
						for (String msgFunctionOid : msgFunctionOidList) {
							notifTemplateList.add(notTemplateModel.findNotificationTemplateByMsgFunctionOid(msgFunctionOid));
						}
					}
				}
			}
			else {
				notifTemplateList = CacheHelper.getCacheAllListByCacheName(NotificationTemplate.class, NotificationSimpleTemplate.class);
			}

			// Sorting templates
			notifTemplateList.sort((n1, n2) -> n1.getTemplateCode().compareTo(n2.getTemplateCode()));
			
			int index = 0;
			MsgFunction messageFunction = null;
			for (NotificationSimpleTemplate notifTemplate : notifTemplateList) {
				if (!StringUtils.isBlank(searchParam) && !notifTemplate.getTemplateCode().toUpperCase().contains(searchParam.toUpperCase()))
					continue;

				if (notifTemplate.getMsgFunctionOid() != null)
					messageFunction = CacheHelper.getCacheByOid(notifTemplate.getMsgFunctionOid(), MsgFunction.class);

				outBag.put(PARAM_KEY_NOTTEMPLATES, index, PARAM_KEY_OID, notifTemplate.getObjid());
				outBag.put(PARAM_KEY_NOTTEMPLATES, index, PARAM_KEY_TEMPLATE_CODE, notifTemplate.getTemplateCode());
				outBag.put(PARAM_KEY_NOTTEMPLATES, index, PARAM_KEY_TEMPLATE_DESC, notifTemplate.getTemplateDesc());

				if (messageFunction != null) {
					outBag.put(PARAM_KEY_NOTTEMPLATES, index, PARAM_KEY_MSG_FUNCTION, messageFunction.getMsgFunction());
					if (messageFunction.getMsgType() != null)
						outBag.put(PARAM_KEY_NOTTEMPLATES, index, PARAM_KEY_MSG_TYPE, messageFunction.getMsgType().getMsgType());
					else
						outBag.put(PARAM_KEY_NOTTEMPLATES, index, PARAM_KEY_MSG_TYPE, "");
				}
				else
					outBag.put(PARAM_KEY_NOTTEMPLATES, index, PARAM_KEY_MSG_FUNCTION, "");

				outBag.put(PARAM_KEY_NOTTEMPLATES, index, PARAM_KEY_ATTACH_TEMPLATE, notifTemplate.getAttachTemplate() != null ? Base64Util.getBase64Encoder(notifTemplate.getAttachTemplate()) : "");
				outBag.put(PARAM_KEY_NOTTEMPLATES, index, PARAM_KEY_ATTACH_TYPE, notifTemplate.getAttachType());
				outBag.put(PARAM_KEY_NOTTEMPLATES, index, PARAM_KEY_ATTACH_FILE_NAME, notifTemplate.getAttachFileName());
				outBag.put(PARAM_KEY_NOTTEMPLATES, index, PARAM_KEY_RENDERER_TYPE, notifTemplate.getRendererType().getRendererType());
				outBag.put(PARAM_KEY_NOTTEMPLATES, index, PARAM_KEY_LANGUAGE, notifTemplate.getLanguage());
				outBag.put(PARAM_KEY_NOTTEMPLATES, index, PARAM_KEY_ECAS_TYPE, notifTemplate.getEcasType());
				outBag.put(PARAM_KEY_NOTTEMPLATES, index, PARAM_KEY_CATEGORY, notifTemplate.getCategory());
				index++;
			}

		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}
}
