/*
 * Created on Jan 29, 2004
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.management;

import java.util.Iterator;

import javax.wsdl.BindingOperation;
import javax.wsdl.Definition;
import javax.xml.namespace.QName;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.id.UUIDHexGenerator;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSCaller;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.accesscontrol.orm.MessageChannel;
import tr.com.mkk.ksp.common.HttpUtil;
import tr.com.mkk.ksp.common.SoapUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.MksServiceContent;
import tr.com.mkk.ksp.common.base.MksServiceRepository;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.enums.Services;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.intface.KSPParameterConstants;
import tr.com.mkk.ksp.common.orm.ErrorCode;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.BaseConstants;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.MessageChannelModel;
import tr.com.mkk.ksp.core.model.NotificationTemplateModel;
import tr.com.mkk.ksp.core.util.SPUtil;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.ivr.executer.IVRMessageExecuter;
import tr.com.mkk.ksp.management.internal.ManagementConstants;
import tr.com.mkk.ksp.management.internal.ManagementUtil;
import tr.com.mkk.ksp.notification.orm.NotificationSimpleTemplate;
import tr.com.mkk.ksp.tvsintegration.executer.TVSMessageExecuter;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * 
 * To change the template for this generated type comment go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
public class XMLTest implements ManagementConstants {

	/**
	 * 
	 * Calistirilan mesajin sonucu bildirim sistemindeki log'lardan takip edilebilir. Bu metod verilen bir sender reference icin bildirim sistemine atilan log'lari getirir ve bu sayede mesajin basari
	 * durumuna ait sonuclar gorulebilir. Bu metod test ekrani tarafindan cagirilmaktadir.
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_XMLTEST_GETTESTRESULTS, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_XMLTEST_GETTESTRESULTS)
	public static CSBag getTestResults(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		String senderReference = inBag.get("SENDER_REFERENCE").toString();

		try {
			SP spIn = new SP();
			spIn.setServiceName(MksServiceEnum.NOTIFICATION_GET_TEST_RESULTS);
			spIn.put("SENDER_REFERENCE", senderReference);
			SP spOut = ServiceExecuter.execute(spIn);

			int index = 0;
			for (int i = 0; i < spOut.getSize("TABLE"); i++) {
				if (spOut.existsKey("TABLE", index, "MESSAGE_OID"))
					outBag.put("TABLE", index, "MessageId", getMsgIdFromOid(spOut.getAsString("TABLE",
					        index, "MESSAGE_OID")));
				else
					outBag.put("TABLE", index, "MessageId", "");

				outBag.put("TABLE", index, "OrderIndex", spOut.getAsString(
				        "TABLE", index, "ORDER_INDEX"));
				ErrorCode err = CacheHelper.getCacheByOid(spOut.getAsString("TABLE", index, "ERROR_CODE_OID"), ErrorCode.class);
				outBag.put("TABLE", index, "ResultCode", err.getErrorCode());
				outBag.put("TABLE", index, "ResultDetails", err.getErrorDesc());
				index++;
			}
		}
		catch (Exception e) {
			throw new CSException(e);
		}
		return outBag;
	}

	/**
	 * 
	 * Test ekraninda her seferinde unique bir sender reference girilmesi gerekmektedir. Bu metod unique sender reference uretir ve uretilen deger test ekraninda kullanilir.
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_XMLTEST_GENERATESENDERREFERENCE)
	public static CSBag generateSenderReference(CSBag inBag) throws CSException {
		String refType = inBag.get("REFERENCE_TYPE").toString();
		CSBag outBag = new CSBag();

		if (refType.equals("0")) {
			String tm = Long.toString(System.currentTimeMillis());
			if (tm.length() > 32)
				tm = tm.substring(0, 32);
			outBag.put("SENDER_REFERENCE", tm);
		}
		else {
			String id = (String) (new UUIDHexGenerator()).generate(null, null);
			outBag.put("SENDER_REFERENCE", id);
		}
		return outBag;
	}

	/**
	 * Kanal bilgilerini döndürür
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException MKK_TEST_GET_ALL_CHANNELS
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TEST_GET_ALL_CHANNELS)
	public static CSBag getChannelInfos(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Object[] channels = CacheHelper.getCacheAllByCacheName(MessageChannel.class);
		try {
			for (int index = 0; index < channels.length; index++) {
				MessageChannel channel = (MessageChannel) channels[index];
				if (channel.getId() == BaseConstants.CHANNEL_MOM
				        || channel.getId() == BaseConstants.CHANNEL_IVR
				        || channel.getId() == BaseConstants.CHANNEL_BISTECH
				        || channel.getId() == BaseConstants.CHANNEL_KAP
				        || channel.getId() == BaseConstants.CHANNEL_SWIFT
				        || channel.getId() == BaseConstants.CHANNEL_TURIB_INTEGRATION
				        || channel.getId() == BaseConstants.CHANNEL_MINT_INTEGRATION) {
					outBag.put("CHANNELS", index, 0, channel.getId());
					outBag.put("CHANNELS", index, 1, channel.getName());
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwCSException(e);
		}
		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_XMLTEST_WSDL_NAME)
	public static CSBag getServicesNames(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			int index = 0;
			for (Services wsdlName : Services.values()) {
				outBag.put(WSDL_NAME_LIST, index, 0, wsdlName.getServiceName());
				outBag.put(WSDL_NAME_LIST, index, 1, wsdlName.getServiceGroup().getServiceGroupName() + " - " + wsdlName.getServiceName());
				index++;
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwCSException(e);
		}
		return outBag;
	}

	/**
	 * 
	 * Test ekranindan girilen xml mesajini yine ayni ekranda girilen senderReference gibi alanlarla birlestirip SOAP mesaji olusturur ve mesaji karsilayacak servlete gonderir. Servlet mesaj
	 * alinmasinda bir hata olmasi durumunda bunu SOAPFault olarak doner. Eger mesaj alinma islemi gerceklesirse, mesajin basari durumu sender reference ile bildirim sisteminden veya test ekraninin
	 * alt kismindaki tablodan takip edilebilir.
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 * @throws KSPException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_XMLTEST_TEST_000, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_XMLTEST_TEST_000)
	public static CSBag test(CSBag inBag) throws CSException, KSPException {
		CSBag outBag = new CSBag();

		String testChannel = inBag.get("CHANNEL").toString();
		if (StringUtils.isEmpty(testChannel))
			throw new CSException(0, "Kanal bilgisi girilmelidir.");

		// Get the channel of selected type to aquire its definitions
		MessageChannel channel = new MessageChannelModel().findById(testChannel);
		SP serviceSP = new SP();
		SPUtil.copyCSBagIntoSP(inBag, serviceSP);
		serviceSP.put("MSG_CHANNEL", BaseConstants.CHANNEL_MOM);
		serviceSP.put("PREPARATION_DATE", serviceSP.getAsString("PREP_DATE"));
		serviceSP.put("RECEIVED_DATE", new MKKDateTime(true).toDateString());
		serviceSP.put("SENDER_REFERENCE", serviceSP.getAsString("SENDER_REF"));
		try {
			if (channel.getId() == BaseConstants.CHANNEL_MOM) {
				TVSMessageExecuter executer = new TVSMessageExecuter(channel.getId(), "", "");
				serviceSP.put("VERSION", BaseConstants.VERSION);
				serviceSP.put("XML", serviceSP.getAsString("MESSAGE"));
				executer.process(serviceSP);
			}
			else if (channel.getId() == BaseConstants.CHANNEL_IVR) {
				serviceSP.put("OPERATIONS", serviceSP.getAsString("MESSAGE"));
				serviceSP.remove("MESSAGE");
				serviceSP.put("VERSION", BaseConstants.VERSION);
				serviceSP.put("MSG_CHANNEL", BaseConstants.CHANNEL_IVR);
				IVRMessageExecuter executer = new IVRMessageExecuter(BaseConstants.CHANNEL_IVR);
				SP result = executer.process(serviceSP);
				outBag.put("RESPONSE_MSG", fillIVRTemplate(result));
			}
			else if (channel.getId() == BaseConstants.CHANNEL_BISTECH) {
				serviceSP.setServiceName(MksServiceEnum.BISTECH_SAVE_MQ_MESSAGE);
				SP result = ServiceExecuter.execute(serviceSP);
				outBag.put("RESPONSE_MSG", "Mesaj başarılı bir şekilde veritabanına yazılmıştır.\n\nBistech Sender Reference : "
				        + result.getAsString("SENDER_REFERENCE"));
				outBag.put("NASDAQ_SENDER_REF", result.getAsString("SENDER_REFERENCE"));
			}
			else if (channel.getId() == BaseConstants.CHANNEL_SWIFT) {
				serviceSP.put("MSG_CHANNEL", BaseConstants.CHANNEL_SWIFT);
				serviceSP.put("XML", serviceSP.getAsString("MESSAGE"));
				serviceSP.setServiceName(MksServiceEnum.SWIFT_CALL_PROCESS_MESSAGE);
				ServiceExecuter.execute(serviceSP);
			}
			else if (channel.getId() == BaseConstants.CHANNEL_KAP) {
				serviceSP.put("EXECUTE_MESSAGE", false);
				serviceSP.remove("SENDER_REFERENCE");
				serviceSP.remove("RECEIVED_DATE");
				serviceSP.setServiceName(MksServiceEnum.KAP4_SAVE_KAP_CA_MESSAGE);
				SP result = ServiceExecuter.execute(serviceSP);

				String processResult = "Mesaj veritabanına yazılmıştır.";
				if (result.existsAndNotEmpty("RESULT_DESC"))
					processResult = result.getAsString("RESULT_DESC");

				outBag.put("RESPONSE_MSG", processResult + "\n\n" + "Sender Reference: " + result.getAsString("SENDER_REFERENCE"));
			}
			else if (channel.getId() == BaseConstants.CHANNEL_TURIB_INTEGRATION) {
				postSoapMessage(serviceSP, outBag, ManagementConstants.TURIB_DATAPOWER_INTEGRATION_URL,
				        ManagementConstants.TURIB_NOTIF_TEMPLATE_CODE, ManagementConstants.CONN_TIME_OUT_FOR_TURIB_DP_INTEGRATION);
			}
			else if (channel.getId() == BaseConstants.CHANNEL_MINT_INTEGRATION) {
				postSoapMessage(serviceSP, outBag, ManagementConstants.MINT_DATAPOWER_INTEGRATION_URL,
				        ManagementConstants.MINT_NOTIF_TEMPLATE_CODE, ManagementConstants.CONN_TIME_OUT_FOR_MINT_DP_INTEGRATION);
			}
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, Tools.stackTraceToString(e));
			ExceptionHandler.throwCSException(e);
		}
		return outBag;
	}

	// MKK_TEST_SP_TEST
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TEST_SP_TEST, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_TEST_SP_TEST)
	public static CSBag testSP(CSBag inBag) throws CSException, KSPException {
		CSBag outBag = new CSBag();

		SP sp = new SP();
		SP spOut = new SP();

		try {
			String spType = inBag.get("SP_TYPE").toString();

			if (spType.equals("1") || spType.equals("3")) {
				sp.convertXmlToSP(inBag.get("SP").toString());
			}
			else {
				CSBag cb = new CSBag();

				int ind = 0;
				for (int i = 0; i < inBag.getSize("PARAMS"); i++) {
					if (!inBag.get("PARAMS", i, "TABLE_NAME").toString().equals("")) {
						cb.put("PARAMS", ind, "TABLE_NAME", inBag.get("PARAMS", i, "TABLE_NAME").toString());
						cb.put("PARAMS", ind, "PARAM_NAME", inBag.get("PARAMS", i, "PARAM_NAME").toString());
						cb.put("PARAMS", ind, "PARAM_VALUE", inBag.get("PARAMS", i, "PARAM_VALUE").toString());
						ind++;
					}
					else {
						sp.put(inBag.get("PARAMS", i, "PARAM_NAME").toString(), inBag.get("PARAMS", i, "PARAM_VALUE").toString());
					}
				}
				CSBag cs = new CSBag();
				while (cb.existsBagKey("PARAMS", 0, "TABLE_NAME")) {
					int index = 0;
					int k = 0;
					sp.put(cb.get("PARAMS", 0, "TABLE_NAME").toString(), index, cb.get("PARAMS", 0, "PARAM_NAME").toString(),
					        cb.get("PARAMS", 0, "PARAM_VALUE").toString());
					index++;
					for (int j = 1; j < cb.getSize("PARAMS"); j++) {
						if (cb.get("PARAMS", 0, "TABLE_NAME").toString().equals(cb.get("PARAMS", j, "TABLE_NAME").toString())) {
							sp.put(cb.get("PARAMS", j, "TABLE_NAME").toString(), index, cb.get("PARAMS", j, "PARAM_NAME").toString(),
							        cb.get("PARAMS", j, "PARAM_VALUE").toString());
							index++;
						}
						else {
							cs.put("PARAMS", k, "TABLE_NAME", cb.get("PARAMS", j, "TABLE_NAME").toString());
							cs.put("PARAMS", k, "PARAM_NAME", cb.get("PARAMS", j, "PARAM_NAME").toString());
							cs.put("PARAMS", k, "PARAM_VALUE", cb.get("PARAMS", j, "PARAM_VALUE").toString());
							k++;
						}
					}
					cb.clear();
					if (k != 0) {
						cb.clear();
						cs.copyTo(cb);
					}
				}
			}

			if (spType.equals("3") || spType.equals("4")) { // aurora service
				if (spType.equals("3"))
					inBag.put("SERVICE_NAME", sp.getServiceName());
				sp.put("MSG_CHANNEL", BaseConstants.CHANNEL_TEST_UNSIGNED);
				outBag.put("RETURN_SP", CSCaller.callWithNewTransaction(inBag.get("SERVICE_NAME").toString(), SPUtil.copySPIntoCSBag(sp)).toString());
			}
			else { // mks servis

				if (StringUtils.isEmpty(sp.getServiceName()))
					sp.setServiceName(inBag.get("SERVICE_NAME").toString());
				MksServiceContent mksServiceContent = MksServiceRepository.getService(sp.getServiceName());
				if (StringUtils.isNotBlank(mksServiceContent.getQueueName())) {
					ServiceExecuter.executeInQueue(sp);
					outBag.put("RETURN_SP", "");
				}
				else {
					spOut = ServiceExecuter.execute(sp);
					outBag.put("RETURN_SP", spOut.toString());
				}

			}

		}
		catch (Exception e) {
			ExceptionHandler.throwCSException(e);
		}
		return outBag;
	}

	// MKK_TEST_LIST_SERVICES
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TEST_LIST_SERVICES)
	public static CSBag listServices(CSBag inBag) throws CSException, KSPException {
		CSBag outBag = new CSBag();
		CSBag auroraCompBag = new CSBag();
		SP sp = new SP();
		String modul = inBag.get("MODUL").toString();
		String bagType = inBag.get("SP_TYPE").toString();

		try {
			if (bagType.equals("3")) {
				auroraCompBag = CSCaller.call("AURORA_DICT_COMPONENT_SERVICE_LIST_FOR_COMBO", new CSBag().put("CORE_COMPONENTOID", inBag.get("MODUL").toString()));
				for (int i = 0; i < auroraCompBag.getSize("CORE_LIST"); i++) {
					outBag.put("SERVICES", i, 0, auroraCompBag.get("CORE_LIST", i, 1));
					outBag.put("SERVICES", i, 1, auroraCompBag.get("CORE_LIST", i, 1));
				}
			}
			else {
				sp = MksServiceRepository.listModulCacheServices(modul);
				for (int i = 0; i < sp.getSize("SERVICES"); i++) {
					outBag.put("SERVICES", i, 0, sp.getAsString("SERVICES", i, "SERVICE_NAME"));
					outBag.put("SERVICES", i, 1, sp.getAsString("SERVICES", i, "SERVICE_NAME"));
				}
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwCSException(e);
		}

		return outBag;
	}

	// MKK_TEST_LIST_MODULNAMES
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TEST_LIST_MODULNAMES)
	public static CSBag listModulNames(CSBag inBag) throws CSException {

		CSBag outBag = new CSBag();
		CSBag auroraCompBag = new CSBag();

		String bagType = inBag.get("SP_TYPE").toString();

		try {
			if (bagType.equals("3")) {
				auroraCompBag = CSCaller.call("AURORA_DICT_COMPONENT_LIST_FOR_COMBO", new CSBag().put("CORE_COMPONENTGROUPOID", "02sa1izdott7ve18"));
				for (int i = 0; i < auroraCompBag.getSize("CORE_LIST"); i++) {
					outBag.put("MODULS", i, 0, auroraCompBag.get("CORE_LIST", i, 0));
					outBag.put("MODULS", i, 1, auroraCompBag.get("CORE_LIST", i, 1));
				}
			}
			else {
				int i = 0;
				Iterator<?> modul = KSPConstants.modulNames.iterator();
				while (modul.hasNext()) {
					String modulName = modul.next().toString();
					outBag.put("MODULS", i, 0, modulName);
					outBag.put("MODULS", i, 1, modulName);
					i++;
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwCSException(e);
		}

		return outBag;
	}

	// MKK_TEST_SP_DETAIL
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TEST_SP_DETAIL)
	public static CSBag spDetail(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP sp = new SP();

		try {
			sp.impose(inBag.get("SP").toString().toCharArray());
			outBag.put("SP", sp.toString());
		}
		catch (Exception e) {
			ExceptionHandler.throwCSException(e);
		}
		return outBag;
	}

	/**
	 * 
	 * ACCESS_CONTROL_GET_MESSAGE servisini çağırır.
	 * 
	 * @param msgOid
	 * @return
	 * @throws KSPException
	 */
	public static String getMsgIdFromOid(String msgOid) throws KSPException {
		SP spIn = new SP();
		spIn.put("MESSAGE_OID", msgOid);
		spIn.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_MESSAGE);
		SP spOut = ServiceExecuter.execute(spIn);
		if (spOut.existsKey("MESSAGE_ID"))
			return spOut.getAsString("MESSAGE_ID");
		return null;
	}

	private static String fillIVRTemplate(SP templateSP) throws KSPException {
		NotificationSimpleTemplate template = null;
		if (templateSP.existsAndNotBlank(KSPConstants.MESSAGE_PARAM_MSG_FUNCTION_OID))
			template = new NotificationTemplateModel().findNotificationTemplateByMsgFunctionOid(templateSP.getAsString(KSPConstants.MESSAGE_PARAM_MSG_FUNCTION_OID));

		try {
			if (null == template)
				throw new KSPException(ErrorConstants.XS010_errorCode, "Servise ait dönüş cevabı bulunamadı.");

			return templateSP.fillTemplate(template);
		}
		catch (KSPException e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}

	private static void postSoapMessage(SP spIn, CSBag inBag, String gpIntegrationUrl, String templateCode, String gpTimeOut) throws KSPException {
		try {
			String serviceName = spIn.getAsString(KSPConstants.MESSAGE_PARAM_SERVICE_NAME);
			if (StringUtils.isNotEmpty(serviceName)) {
				String integrationUrl = CacheUtil.getGeneralParamByKeyCode(gpIntegrationUrl).getKeyValue();
				String groupServiceName = Services.getServiceGroupNameFromServiceName(serviceName);
				String serverUrl = integrationUrl + groupServiceName;
				String wsdl = integrationUrl + groupServiceName + "?wsdl";

				Definition definition = SoapUtil.getDefinition(wsdl);
				QName qname = SoapUtil.getQname(definition);
				BindingOperation bindingOperation = SoapUtil.getBindingOperation(definition, serviceName, qname.getNamespaceURI(), qname.getLocalPart());
				String soapAction = SoapUtil.getSOAPActionUri(bindingOperation);

				int timeOut = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode(gpTimeOut, "36000").getKeyValue());

				spIn.put(SOAP_REQUEST, spIn.getAsString(KSPParameterConstants.PARAM_KEY_MESSAGE));
				spIn.put(GROUP_SERVICE_NAME, groupServiceName);

				String soapRequest = "";
				NotificationSimpleTemplate template = new NotificationTemplateModel().findNotificationTemplateByTemplateCode(templateCode);
				if (template != null) {
					soapRequest = spIn.fillTemplate(template);
				}
				else {
					throw new KSPException(ErrorConstants.TM063_errorCode, "Servise ait template bulunamadı.");
				}

				SP xmlSP = new SP();
				xmlSP.put(KSPParameterConstants.PARAM_KEY_MESSAGE, soapRequest);
				ManagementUtil.xmlValidate(xmlSP);

				String response = new HttpUtil().postStringMessage(serverUrl, soapRequest, soapAction, "", timeOut);
				inBag.put(KSPParameterConstants.PARAM_KEY_RESPONSE_MSG, response);
			}
			else {
				throw new KSPException(ErrorConstants.XS010_errorCode, "Servis tanımı bulunamadı.");
			}
		}
		catch (KSPException e) {
			ExceptionHandler.throwException(e);
		}
	}
}