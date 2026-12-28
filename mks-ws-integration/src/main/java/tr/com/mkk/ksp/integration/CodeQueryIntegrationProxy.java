package tr.com.mkk.ksp.integration;

import java.io.StringReader;
import java.util.List;
import java.util.Map;

import org.jaxen.JaxenException;
import org.jaxen.SimpleNamespaceContext;
import org.w3c.dom.Node;
import org.xml.sax.InputSource;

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
import tr.com.mkk.ksp.integration.util.WsUtil;
import tr.com.mkk.ksp.notification.orm.NotificationSimpleTemplate.TemplateRendererType;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * @author merden
 */

@Component(name = MksComponent.WS_Integration)
public class CodeQueryIntegrationProxy {
	
	private static final SimpleNamespaceContext bistNsContext;

	private static String bistCodeQuerySoapURL = "BIST_CODE_QUERY_SOAP_URL";
	private static String tvsCodeQuerySoapURL = "TVS_CODE_QUERY_SOAP_URL";

	private static String bistCodeQueryTemplate = "BIST_CODE_QUERY_TEMPLATE";
	private static String tvsCodeQueryMemberTemplate = "TVS_CODE_QUERY_MEMBER_TEMPLATE";
	private static String tvsCodeQuerySecurityTemplate = "TVS_CODE_QUERY_SECURITY_TEMPLATE";

	
	private static final String bistResultXpath = "//soapenv:Envelope/soapenv:Body/ns1:companyDetailResponse/companyDetailReturn/soap:Envelope/soap:Body/*";
	private static final String bistResultQueryXpath = "//QueryInfoList/*";

	static {
		bistNsContext = new SimpleNamespaceContext();
		bistNsContext.addNamespace("soap", "http://schemas.xmlsoap.org/soap/envelope/");
		bistNsContext.addNamespace("soapenv", "http://schemas.xmlsoap.org/soap/envelope/");
		bistNsContext.addNamespace("encodingStyle", "http://schemas.xmlsoap.org/soap/encoding/");
		bistNsContext.addNamespace("xsd", "http://www.w3.org/2001/XMLSchema");
		bistNsContext.addNamespace("xsi", "http://www.w3.org/2001/XMLSchema-instance");
		bistNsContext.addNamespace("ns1", "http://cfc.add_options.v16");
		bistNsContext.addNamespace("ns2", "http://xml.apache.org/xml-soap");
	}
	
	
	@MksService(serviceName = MksServiceEnum.OI_TVS_CODE_QUERY)
	public SP codeQueryForTVS(SP spIn) throws KSPException {
		
		String message = "";
		SP reqSP = new SP();
		SP retSP = null;
		try {
			HttpUtil httpUtil = new HttpUtil();
			reqSP.putAll(spIn);
			reqSP.put("SENDER_MEMBER", KSPConstants.MKK_CODE);
			message = reqSP.fillTemplate(
			        new NotificationTemplateModel().findNotificationTemplateByTemplateCode(reqSP.existsKey("FOR_MEMBER") ? tvsCodeQueryMemberTemplate : tvsCodeQuerySecurityTemplate).getTemplate(),
			        TemplateRendererType.VELOCITY);
			MkkLogger.log(MkkLevel.INFO, "codeQueryForTVS sorgusu : " + CacheUtil.getGeneralParamByKeyCode(tvsCodeQuerySoapURL).getKeyValue()
					+ " adresine bu mesaj yollandi : " + message);
			retSP = httpUtil.postStringMessageGetSP(CacheUtil.getGeneralParamByKeyCode(tvsCodeQuerySoapURL).getKeyValue(), message,null,"", 30000);
			WsUtil.checkErrors(retSP);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return retSP;
	}
	
	@MksService(serviceName = MksServiceEnum.OI_BIST_CODE_QUERY)
	public SP codeQueryForBIST(SP spIn) throws KSPException {
		String message = "";
		SP reqSP = new SP();
		SP retSP = null;
		
		String xmlResponse = null;

		Node documentNode = null;
		try {
			HttpUtil httpUtil = new HttpUtil();
			reqSP.putAll(spIn);
			reqSP.put("SENDER_MEMBER", KSPConstants.MKK_CODE);

			message = reqSP.fillTemplate(new NotificationTemplateModel().findNotificationTemplateByTemplateCode(bistCodeQueryTemplate).getTemplate(), TemplateRendererType.VELOCITY);
			MkkLogger.log(MkkLevel.INFO, "codeQueryForBIST sorgusu : " + CacheUtil.getGeneralParamByKeyCode(bistCodeQuerySoapURL).getKeyValue()
					+ " adresine bu mesaj yollandi : " + message);
			xmlResponse  = httpUtil.postStringMessage(CacheUtil.getGeneralParamByKeyCode(bistCodeQuerySoapURL).getKeyValue(), message,null,"", 30000);
		
			documentNode = XmlUtil.getDocumentWithParser(new InputSource(new StringReader(xmlResponse)), Boolean.TRUE);
			
			xmlResponse = getResponseByXpath(documentNode);
			
			List<Node> queryList = XmlUtil.selectNodesByXpath(xmlResponse, bistNsContext, bistResultQueryXpath);
			
			Map<String, String> resultMap; 
			retSP = new SP();
			int i =0;
			for(Node query : queryList) {
				resultMap = XmlUtil.getAllContentValueByXpath(query, bistNsContext, "*");
				if(resultMap != null) {
					retSP.put("CODE_LIST",i,"TITLE",resultMap.get("title"));
					retSP.put("CODE_LIST",i,"SHORT_CODE",resultMap.get("shortCode"));
					retSP.put("CODE_LIST",i,"LONG_CODE",resultMap.get("longCode"));
					retSP.put("CODE_LIST",i,"TAX_NO",resultMap.get("taxNo"));
					i++;
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return retSP;
	}
	

	private static String getResponseByXpath(Node documentNode) throws JaxenException, KSPException {
		return XmlUtil.getXMLContentByXpath(documentNode, bistNsContext, bistResultXpath);
	}
}