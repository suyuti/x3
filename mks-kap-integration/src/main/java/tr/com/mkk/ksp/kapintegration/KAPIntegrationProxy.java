package tr.com.mkk.ksp.kapintegration;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_XML_BODY;

import org.jaxen.SimpleNamespaceContext;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.HttpUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.NotificationTemplateModel;
import tr.com.mkk.ksp.core.util.XmlUtil;
import tr.com.mkk.ksp.kapintegration.internal.KAPConstants;
import tr.com.mkk.ksp.notification.orm.NotificationSimpleTemplate;
import tr.com.mkk.ksp.notification.orm.NotificationSimpleTemplate.TemplateRendererType;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * @author memek
 */
@Component(name = MksComponent.WS_Integration)
public class KAPIntegrationProxy {

	private static final SimpleNamespaceContext kapNSContext;
	private static final String KAP_SENDER_REF_PREFIX = "KAP_";
	private static final String SEQUENCE_KAP_SENDER_REFERENCE = "SEQ_KAP_SENDER_REFERENCE";
	private static final String SWIFT_PROCESS_REF_XPATH_EXP = "/soap:Envelope/soap:Body/ns2:GetSwiftDetailResponse/ns2:SwiftDetailResult/ns2:swiftProcessRef";

	static {
		kapNSContext = new SimpleNamespaceContext();
		kapNSContext.addNamespace("types", "http://kap.mkk.com.tr/schema/types");
		kapNSContext.addNamespace("ns2", "http://kap.mkk.com.tr/schema/Mkk");
		kapNSContext.addNamespace("soap", "http://schemas.xmlsoap.org/soap/envelope/");
	}

	@MksService(serviceName = MksServiceEnum.KAP4_GET_KAP_NEXT_NEWS_BY_TYPE)
	public SP getNextKapNewsByType(SP spIn) throws KSPException {
		SP spout = new SP();
		try {
			String destination = CacheUtil.getGeneralParamByKeyCode(KAPConstants.GENERAL_PARAM_KAP4_WEBSERVICE_URL, "https://kapdev.mkk.com.tr/kap/services/mkk").getKeyValue();
			NotificationSimpleTemplate notifTemplate = new NotificationTemplateModel().findNotificationTemplateByTemplateCode(KAPConstants.GENERAL_PARAM_KAP4_GET_NEXT_NEWS_BY_TYPE_TEMPLATE);
			String requestMessage = spIn.fillTemplate(notifTemplate);
			int connTimeOut = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode(KSPConstants.CONNECTION_TIME_OUT_FOR_KAP, "36000").getKeyValue());
			int readTimeOut = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode(KSPConstants.READ_TIME_OUT_FOR_KAP, "36000").getKeyValue());

			String responseMessage = new HttpUtil().postStringMessage(destination, requestMessage, "", "", connTimeOut, readTimeOut);
			spout.put(PARAM_KEY_XML_BODY, responseMessage);
		}
		catch (Exception e) {
			if (spIn.existsAndNotBlank(KSPConstants.MESSAGE_PARAM_SENDER_REFERENCE))
				MkkLogger.log(MkkLevel.WARN, spIn.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_REFERENCE).concat(" referansi ile web servis cagriminda hata alinmistir."));

			ExceptionHandler.throwException(e);
		}

		return spout;

	}

	@MksService(serviceName = MksServiceEnum.KAP4_GET_SWIFT_DETAIL)
	public SP getSwiftDetail(SP spIn) throws KSPException {
		SP spout = new SP();
		String swiftProcessRef = "";

		String senderReference = getKapSenderReference();
		String eventID = null;
		if (spIn.existsAndNotEmpty("EVENT_ID"))
			eventID = spIn.getAsString("EVENT_ID");

		try {
			MkkLogger.log(MkkLevel.INFO, senderReference.concat(" referansi ile KAP mesaji aliniyor.").concat(eventID != null ? (" EVENT_ID : ".concat(eventID)) : ""));

			spIn.put("SENDER_REFERENCE", senderReference);
			spIn.put("SENDER_MEMBER", KSPConstants.MKK_CODE);
			String destination = CacheUtil.getGeneralParamByKeyCode(KAPConstants.GENERAL_PARAM_KAP4_WEBSERVICE_URL, "https://kapdev.mkk.com.tr/kap/services/mkk").getKeyValue();
			String templateName = CacheUtil.getGeneralParamByKeyCode(KAPConstants.GENERAL_PARAM_KAP4_GET_RU_INFO_SWIFT_DETAIL_TEMPLATE, "KAP4_GET_RU_INFO_SWIFT_DETAIL_TEMPLATE").getKeyValue();
			String requestMessage = spIn.fillTemplate(templateName, TemplateRendererType.XSLT);
			int connTimeOut = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode(KSPConstants.CONNECTION_TIME_OUT_FOR_KAP, "36000").getKeyValue());
			int readTimeOut = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode(KSPConstants.READ_TIME_OUT_FOR_KAP, "36000").getKeyValue());

			MkkLogger.log(MkkLevel.INFO, senderReference.concat("getSwiftDetail.requestMessage : ").concat(requestMessage));
			
			String responseMessage = new HttpUtil().postStringMessage(destination, requestMessage, "", "", connTimeOut, readTimeOut);

			swiftProcessRef = XmlUtil.getFieldValueByXpath(XmlUtil.getXMLNode(responseMessage), kapNSContext, SWIFT_PROCESS_REF_XPATH_EXP);
			spout.put("SWIFT_PROCESS_REF_NO", swiftProcessRef);
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, senderReference.concat(" referansi ile web servis cagriminda hata alinmistir."));

			ExceptionHandler.throwException(e);
		}

		return spout;

	}

	private static String getKapSenderReference() throws KSPException {
		try {
			return KAP_SENDER_REF_PREFIX.concat(HibernateUtil.sequenceGenerator(SEQUENCE_KAP_SENDER_REFERENCE));
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return "";
	}
}