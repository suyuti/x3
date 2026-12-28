package tr.com.mkk.ksp.notification.orm;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import java.io.StringReader;

import javax.xml.transform.Source;
import javax.xml.transform.Templates;
import javax.xml.transform.TransformerConfigurationException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.stream.StreamSource;

import org.apache.commons.lang3.StringUtils;

import freemarker.cache.StringTemplateLoader;
import freemarker.template.Configuration;
import freemarker.template.Template;
import freemarker.template.TemplateExceptionHandler;

public class NotificationSimpleTemplate implements Serializable {

	private static final Configuration cfg = new Configuration(Configuration.VERSION_2_3_22);
	private static final StringTemplateLoader stringTemplateLoader = new StringTemplateLoader();

	public enum TemplateRendererType {
		FREE_MARKER("F"), VELOCITY("V"), XSLT("X");

		private String rendererType;

		private TemplateRendererType(String rendererType) {
			this.rendererType = rendererType;
		}

		public String getRendererType() {
			return rendererType;
		}

		public static TemplateRendererType getTemplateRendererTypeByRendererType(String rendererType) {
			if (StringUtils.isEmpty(rendererType))
				return TemplateRendererType.VELOCITY;

			if (rendererType.equals(FREE_MARKER.getRendererType()))
				return TemplateRendererType.FREE_MARKER;
			else if (rendererType.equals(XSLT.getRendererType()))
				return TemplateRendererType.XSLT;
			else
				return TemplateRendererType.VELOCITY;
		}
	}

	private static final long serialVersionUID = -2973612146422336306L;

	static {
		cfg.setDefaultEncoding("UTF-8");
		cfg.setTemplateExceptionHandler(TemplateExceptionHandler.RETHROW_HANDLER);
		cfg.setTemplateLoader(stringTemplateLoader);
	}

	/** default constructor */
	public NotificationSimpleTemplate() {
	}

	/** identifier field */
	private String objid;

	/** persistent field */
	private String templateCode;

	/** persistent field */
	private String templateDesc;

	/** persistent field */
	private String msgFunctionOid;

	/** persistent field */
	private String template;

	/** persistent field */
	private String language;

	/** persistent field */
	private String ecasType;

	/** persistent field */
	private byte[] attachTemplate;

	/** persistent field */
	private String attachType;

	/** persistent field */
	private String attachFileName;

	private String swiftMessageType;

	private Template freeMarkerTemplate;

	private Templates xsltTemplate;
	
	private String category;

	/** persistent field */
	private TemplateRendererType rendererType;

	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getTemplateCode() {
		return templateCode;
	}

	public void setTemplateCode(String templateCode) {
		this.templateCode = templateCode;
	}

	public String getTemplateDesc() {
		return templateDesc;
	}

	public void setTemplateDesc(String templateDesc) {
		this.templateDesc = templateDesc;
	}

	public String getMsgFunctionOid() {
		return msgFunctionOid;
	}

	public void setMsgFunctionOid(String msgFunctionOid) {
		this.msgFunctionOid = msgFunctionOid;
	}

	public String getLanguage() {
		return language;
	}

	public void setLanguage(String language) {
		this.language = language;
	}

	public String getEcasType() {
		return ecasType;
	}

	public void setEcasType(String ecasType) {
		this.ecasType = ecasType;
	}

	public String getTemplate() {
		if (getRendererType() == TemplateRendererType.FREE_MARKER)
			return getFreemarkerTemplate().toString();
		else
			return template;
	}

	public Template getFreemarkerTemplate() {
		return freeMarkerTemplate;
	}

	public Templates getXSLTTemplate() {
		return xsltTemplate;
	}

	public void setTemplate(String template) {
		this.template = template;
	}

	public byte[] getAttachTemplate() {
		return attachTemplate;
	}

	public void setAttachTemplate(byte[] attachTemplate) {
		this.attachTemplate = attachTemplate;
	}

	public String getAttachType() {
		return attachType;
	}

	public void setAttachType(String attachType) {
		this.attachType = attachType;
	}

	public String getAttachFileName() {
		return attachFileName;
	}

	public void setAttachFileName(String attachFileName) {
		this.attachFileName = attachFileName;
	}

	public String getSwiftMessageType() {
		return swiftMessageType;
	}

	public void setSwiftMessageType(String swiftMessageType) {
		this.swiftMessageType = swiftMessageType;
	}

	public TemplateRendererType getRendererType() {
		if (rendererType == null)
			return TemplateRendererType.VELOCITY;
		else
			return rendererType;
	}

	public void setRendererType(TemplateRendererType rendererType) {
		this.rendererType = rendererType;
	}

	public void setTemplateObject(String templateObject) throws IOException, TransformerConfigurationException {
		if (getRendererType() == TemplateRendererType.FREE_MARKER) {
			this.freeMarkerTemplate = new Template(templateCode, new StringReader(templateObject), cfg);
			return;
		}
		else if (getRendererType() == TemplateRendererType.XSLT) {
			InputStream xslStream = new ByteArrayInputStream(templateObject.getBytes("UTF-8"));
			Source xsltSource = new StreamSource(xslStream);
			TransformerFactory transFact = TransformerFactory.newInstance();
			this.xsltTemplate = transFact.newTemplates(xsltSource);
		}

		setTemplate(templateObject);
	}

	/**
	 * @return the category
	 */
	public String getCategory() {
		return category;
	}

	/**
	 * @param category the category to set
	 */
	public void setCategory(String category) {
		this.category = category;
	}

}