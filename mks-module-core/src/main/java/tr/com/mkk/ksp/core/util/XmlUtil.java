/**
 * 
 */
package tr.com.mkk.ksp.core.util;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.io.Serializable;
import java.io.StringReader;
import java.io.StringWriter;
import java.io.UnsupportedEncodingException;
import java.net.URL;
import java.text.CharacterIterator;
import java.text.StringCharacterIterator;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBException;
import javax.xml.bind.Unmarshaller;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.parsers.SAXParser;
import javax.xml.parsers.SAXParserFactory;
import javax.xml.soap.MessageFactory;
import javax.xml.soap.MimeHeaders;
import javax.xml.soap.SOAPException;
import javax.xml.soap.SOAPMessage;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Result;
import javax.xml.transform.Source;
import javax.xml.transform.Templates;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerConfigurationException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import javax.xml.transform.stream.StreamSource;

import org.apache.commons.lang3.StringUtils;
import org.dom4j.Document;
import org.dom4j.DocumentException;
import org.dom4j.DocumentFactory;
import org.dom4j.Element;
import org.dom4j.ElementHandler;
import org.dom4j.ElementPath;
import org.dom4j.io.SAXContentHandler;
import org.jaxen.JaxenException;
import org.jaxen.NamespaceContext;
import org.jaxen.Navigator;
import org.jaxen.XPath;
import org.jaxen.dom.DOMXPath;
import org.jaxen.function.StringFunction;
import org.w3c.dom.Node;
import org.xml.sax.EntityResolver;
import org.xml.sax.ErrorHandler;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;
import org.xml.sax.SAXNotRecognizedException;
import org.xml.sax.SAXNotSupportedException;
import org.xml.sax.SAXParseException;
import org.xml.sax.XMLFilter;
import org.xml.sax.XMLReader;
import org.xml.sax.helpers.DefaultHandler;
import org.xml.sax.helpers.XMLReaderFactory;

import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.core.constants.BaseErrorConstants;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.notification.orm.NotificationSimpleTemplate;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * @author merden
 * 
 */
public class XmlUtil {

	public static final String CONTENT_TYPE_SOAP_XML = "application/soap+xml;charset=UTF-8;";
	public static final String CONTENT_TYPE_TEXT_XML = "text/xml;charset=UTF-8;";
	public static final String ENCODING_UTF8 = "UTF-8";
	
	/*** XML READER UTIL VARIABLES - START ***/
	
	private static final String SAX_STRING_INTERNING = "http://xml.org/sax/features/string-interning";
	private static final String SAX_NAMESPACE_PREFIXES = "http://xml.org/sax/features/namespace-prefixes";
	private static final String SAX_NAMESPACES = "http://xml.org/sax/features/namespaces";
	private static final String SAX_DECL_HANDLER = "http://xml.org/sax/properties/declaration-handler";
	private static final String SAX_LEXICAL_HANDLER = "http://xml.org/sax/properties/lexical-handler";
	private static final String SAX_LEXICALHANDLER = "http://xml.org/sax/handlers/LexicalHandler";

	/** <code>DocumentFactory</code> used to create new document objects */
	private DocumentFactory factory;

	/** <code>XMLReader</code> used to parse the SAX events */
	private XMLReader xmlReader;

	/** Whether validation should occur */
	private boolean validating;

	/** DispatchHandler to call when each <code>Element</code> is encountered */
	private DispatchHandler dispatchHandler;

	/** ErrorHandler class to use */
	private ErrorHandler errorHandler;

	/** The entity resolver */
	private EntityResolver entityResolver;

	/** Should element & attribute names and namespace URIs be interned? */
	private boolean stringInternEnabled = true;

	/** Should internal DTD declarations be expanded into a List in the DTD */
	private boolean includeInternalDTDDeclarations = false;

	/** Should external DTD declarations be expanded into a List in the DTD */
	private boolean includeExternalDTDDeclarations = false;

	/** Whether adjacent text nodes should be merged */
	private boolean mergeAdjacentText = false;

	/** Holds value of property stripWhitespaceText. */
	private boolean stripWhitespaceText = false;

	/** Should we ignore comments */
	private boolean ignoreComments = false;

	/** Encoding of InputSource - null means system default encoding */
	private String encoding = null;

	/** The SAX filter used to filter SAX events */
	private XMLFilter xmlFilter;
	
	/*** XML READER UTIL VARIABLES - END ***/
	
	/*** XML READER UTIL CONSTRUCTOR - START ***/
	
	public XmlUtil(boolean validating) {
		this.validating = validating;
	}

	public XmlUtil(DocumentFactory factory) {
		this.factory = factory;
	}

	public XmlUtil(DocumentFactory factory, boolean validating) {
		this.factory = factory;
		this.validating = validating;
	}

	public XmlUtil(XMLReader xmlReader) {
		this.xmlReader = xmlReader;
	}

	public XmlUtil(XMLReader xmlReader, boolean validating) {
		this.xmlReader = xmlReader;
		this.validating = validating;
	}

	public XmlUtil(String xmlReaderClassName) throws SAXException {
		if (xmlReaderClassName != null) {
			this.xmlReader = XMLReaderFactory
					.createXMLReader(xmlReaderClassName);
		}
	}

	public XmlUtil(String xmlReaderClassName, boolean validating)
			throws SAXException {
		if (xmlReaderClassName != null) {
			this.xmlReader = XMLReaderFactory
					.createXMLReader(xmlReaderClassName);
		}

		this.validating = validating;
	}
	
	/*** XML READER UTIL CONSTRUCTOR - END ***/

	public XmlUtil() {
		
	}

	public static String convertCDATAxml(String xml) {
		return "<![CDATA[" + xml + "]]>";
	}

	public static String replaceForXML(String aText, String c) {
		final StringBuilder result = new StringBuilder();
		final StringCharacterIterator iterator = new StringCharacterIterator(aText);
		char anychar = iterator.current();
		while (anychar != CharacterIterator.DONE) {
			if (anychar == '<') {
				result.append(c);
			}
			else if (anychar == '>') {
				result.append(c);
			}
			else if (anychar == '\"') {
				result.append(c);
			}
			else if (anychar == '\'') {
				result.append(c);
			}
			else if (anychar == '&') {
				result.append(c);
			}
			else {
				result.append(anychar);
			}
			anychar = iterator.next();
		}
		return result.toString();
	}

	@SuppressWarnings("unchecked")
	public static <T> T unmarshallerForMersis(Class<T> clazz, String response) throws IOException, SOAPException, JAXBException {
		return unmarshaller(clazz, response, CONTENT_TYPE_TEXT_XML);
	}

	@SuppressWarnings("unchecked")
	public static <T> T unmarshaller(Class<T> clazz, String response) throws IOException, SOAPException, JAXBException {
		return unmarshaller(clazz, response, CONTENT_TYPE_SOAP_XML);
	}

	@SuppressWarnings("unchecked")
	public static <T> T unmarshaller(Class<T> clazz, String response, String contentType) throws IOException, SOAPException, JAXBException {
		MimeHeaders mimeHeaders = new MimeHeaders();
		mimeHeaders.setHeader("Content-Type", contentType);
		SOAPMessage message = MessageFactory.newInstance().createMessage(mimeHeaders, new ByteArrayInputStream(response.getBytes(ENCODING_UTF8)));
		Unmarshaller unmarshaller = JAXBContext.newInstance(clazz).createUnmarshaller();
		return (T) unmarshaller.unmarshal(message.getSOAPBody().extractContentAsDocument());
	}

	public static boolean hasXMLCharacter(String content) {
		String[] matches = new String[] { "<", ">", "\"", "'", "&" };

		for (String s : matches) {
			if (content.contains(s)) {
				return true;
			}
		}
		return false;
	}

	public static Node getXMLNode(String message) throws KSPException {
		try {
			DocumentBuilderFactory documentFactory = DocumentBuilderFactory.newInstance();
			documentFactory.setNamespaceAware(true);
			DocumentBuilder builder = documentFactory.newDocumentBuilder();

			return builder.parse(new InputSource(new StringReader(message)));
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}

	public static org.w3c.dom.Element createElement(org.w3c.dom.Document doc, String key) {
		return createElement(doc, key, null);
	}

	public static org.w3c.dom.Element createElement(org.w3c.dom.Document doc, String key, String value) {
		org.w3c.dom.Element element = doc.createElement(key);
		if (!StringUtils.isEmpty(value))
			element.appendChild(doc.createTextNode(value));

		return element;
	}

	public static String transformXMLToString(Node doc, boolean showXMLDeclaration) throws KSPException {
		if (doc != null) {
			try (StringWriter writer = new StringWriter()) {
				TransformerFactory transformerFactory = TransformerFactory.newInstance();
				Transformer transformer = transformerFactory.newTransformer();
				if (showXMLDeclaration)
					transformer.setOutputProperty(OutputKeys.OMIT_XML_DECLARATION, "yes");
				transformer.setOutputProperty(OutputKeys.ENCODING, ENCODING_UTF8);
				DOMSource source = new DOMSource(doc);
				StreamResult result = new StreamResult(writer);
				writer.flush();
				writer.close();
				transformer.transform(source, result);

				return writer.getBuffer().toString();
			}
			catch (Exception e) {
				throw (new KSPException(BaseErrorConstants.X001_errorCode, "Error occured when transform to XML !", e));
			}
		}

		return null;
	}

	public static Templates createXSLTTemplate(String template) throws TransformerConfigurationException, UnsupportedEncodingException {
		InputStream xslStream = new ByteArrayInputStream(template.getBytes(ENCODING_UTF8));
		Source xsltSource = new StreamSource(xslStream);
		TransformerFactory transFact = TransformerFactory.newInstance();
		return transFact.newTemplates(xsltSource);
	}

	// XPath operations
	public static String getXMLContentByXpath(Node documentNode, NamespaceContext nsContext, String xpathExpression) throws JaxenException, KSPException {
		return XmlUtil.transformXMLToString((Node) selectSingleNodeByXpath(documentNode, nsContext, xpathExpression), false);
	}

	public static HashMap<String, String> getAllContentValueByXpath(String message, NamespaceContext nsContext, String xpathExpression) throws KSPException {
		try {
			return getAllContentValueByXpath(getXMLNode(message), nsContext, xpathExpression);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}

	public static HashMap<String, String> getAllContentValueByXpath(Node documentNode, NamespaceContext nsContext, String xpathExpression) throws JaxenException {
		HashMap<String, String> resultMap = new HashMap<>();
		List<Node> resultList = selectNodesByXpath(documentNode, nsContext, xpathExpression);
		for (Node node : resultList)
			resultMap.put(node.getLocalName(), node.getTextContent());

		return resultMap;
	}

	public static String getFieldValueByXpath(Node documentNode, NamespaceContext nsContext, String xpathExpression) throws JaxenException {
		Node result = selectSingleNodeByXpath(documentNode, nsContext, xpathExpression);
		Navigator navigator = new DOMXPath(xpathExpression).getNavigator();

		return StringFunction.evaluate(result, navigator).trim();
	}

	public static Node selectSingleNodeByXpath(Node documentNode, NamespaceContext nsContext, String xpathExpression) throws JaxenException {
		return (Node) prepareXPathObj(nsContext, xpathExpression).selectSingleNode(documentNode);
	}

	@SuppressWarnings("unchecked")
	public static List<Node> selectNodesByXpath(String xmlMessage, NamespaceContext nsContext, String xpathExpression) throws KSPException {
		try {
			return prepareXPathObj(nsContext, xpathExpression).selectNodes(getXMLNode(xmlMessage));
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}

	@SuppressWarnings("unchecked")
	public static List<Node> selectNodesByXpath(Node documentNode, NamespaceContext nsContext, String xpathExpression) throws JaxenException {
		return prepareXPathObj(nsContext, xpathExpression).selectNodes(documentNode);
	}

	public static String parseXMLMessageByXSLT(String xmlMessage, NotificationSimpleTemplate template) throws KSPException {
		if (StringUtils.isNotEmpty(xmlMessage)) {
			try (StringWriter writer = new StringWriter()) {
				Templates xsltTemplate = template.getXSLTTemplate();
				Transformer transformer = xsltTemplate.newTransformer();
				transformer.transform(new StreamSource(new StringReader(xmlMessage)), new StreamResult(writer));
				writer.flush();
				writer.close();
				return writer.getBuffer().toString();
			}
			catch (Exception e) {
				ExceptionHandler.throwException(e);
			}
		}

		return null;
	}

	private static XPath prepareXPathObj(NamespaceContext nsContext, String xpathExpression) throws JaxenException {
		XPath xpath = new DOMXPath(xpathExpression);
		if (nsContext != null)
			xpath.setNamespaceContext(nsContext);

		return xpath;
	}

	public static String formatXMLContent(String xmlStr) {
		try {
			
			TransformerFactory transformerFactory = TransformerFactory.newInstance();
			transformerFactory.setAttribute("indent-number", "2");
			Transformer transformer = transformerFactory.newTransformer();
			transformer.setOutputProperty(OutputKeys.INDENT, "yes");

			StreamResult result = new StreamResult(new StringWriter());
			transformer.transform(new StreamSource(new StringReader(xmlStr)), result);
			return result.getWriter().toString();
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "Can't format xml source !! Return unformatted version. xmlStr" + xmlStr);
			return xmlStr;
		}
	}

	public static String xmlToCSV(String xsl, String xml) throws Exception {
		DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
		DocumentBuilder builder = factory.newDocumentBuilder();
		org.w3c.dom.Document document = builder.parse(new InputSource(new StringReader(xml)));

		StreamSource stylesource = new StreamSource(new StringReader(xsl));
		Transformer transformer = TransformerFactory.newInstance().newTransformer(stylesource);
		Source source = new DOMSource(document);
		StringWriter sw = new StringWriter();
		Result outputTarget = new StreamResult(sw);
		transformer.transform(source, outputTarget);
		return sw.toString();
	}

	public static org.w3c.dom.Document getDocumentWithParser(InputSource inputSource, boolean namespaceAware) throws ParserConfigurationException, SAXException, IOException {
		DocumentBuilderFactory documentBuilderFactory = DocumentBuilderFactory.newInstance();
		if (namespaceAware) {
			documentBuilderFactory.setNamespaceAware(true);
		}
		DocumentBuilder builder = documentBuilderFactory.newDocumentBuilder();
		return builder.parse(inputSource);
	}

	public static org.w3c.dom.Document getDocumentWithParser(ByteArrayInputStream byteArrayInputStream) throws ParserConfigurationException, SAXException, IOException {
		DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
		DocumentBuilder builder = factory.newDocumentBuilder();
		return builder.parse(byteArrayInputStream);
	}

	public static org.w3c.dom.Document getDocument() throws ParserConfigurationException, SAXException, IOException {
		DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
		DocumentBuilder builder = factory.newDocumentBuilder();
		return builder.newDocument();
	}
	
	/*** XML READER UTIL METHODS and CLASS - START ***/	
	
	/**
	 * Allows a SAX property to be set on the underlying SAX parser. This can be
	 * useful to set parser-specific properties such as the location of schema
	 * or DTD resources. Though use this method with caution as it has the
	 * possibility of breaking the standard behaviour. An alternative to calling
	 * this method is to correctly configure an XMLReader object instance and
	 * call the {@link #setXMLReader(XMLReader)}method
	 * 
	 * @param name is the SAX property name
	 * @param value is the value of the SAX property
	 * 
	 * @throws SAXException if the XMLReader could not be created or the
	 *             property could not be changed.
	 */
	public void setProperty(String name, Object value) throws SAXException {
		getXMLReader().setProperty(name, value);
	}

	/**
	 * Sets a SAX feature on the underlying SAX parser. This can be useful to
	 * set parser-specific features. Though use this method with caution as it
	 * has the possibility of breaking the standard behaviour. An alternative to
	 * calling this method is to correctly configure an XMLReader object
	 * instance and call the {@link #setXMLReader(XMLReader)}method
	 * 
	 * @param name is the SAX feature name
	 * @param value is the value of the SAX feature
	 * 
	 * @throws SAXException if the XMLReader could not be created or the feature
	 *             could not be changed.
	 */
	public void setFeature(String name, boolean value) throws SAXException {
		getXMLReader().setFeature(name, value);
	}

	/**
	 * <p>
	 * Reads a Document from the given <code>File</code>
	 * </p>
	 * 
	 * @param file is the <code>File</code> to read from.
	 * 
	 * @return the newly created Document instance
	 * 
	 * @throws DocumentException if an error occurs during parsing.
	 */
	public Document read(File file) throws DocumentException {
		try {
			/*
			 * We cannot convert the file to an URL because if the filename
			 * contains '#' characters, there will be problems with the URL in
			 * the InputSource (because a URL like
			 * http://myhost.com/index#anchor is treated the same as
			 * http://myhost.com/index) Thanks to Christian Oetterli
			 */
			InputSource source = new InputSource(new FileInputStream(file));
			if (this.encoding != null) {
				source.setEncoding(this.encoding);
			}
			String path = file.getAbsolutePath();

			if (path != null) {
				// Code taken from Ant FileUtils
				StringBuilder sb = new StringBuilder("file://");

				// add an extra slash for filesystems with drive-specifiers
				if (!path.startsWith(File.separator)) {
					sb.append("/");
				}

				path = path.replace('\\', '/');
				sb.append(path);

				source.setSystemId(sb.toString());
			}

			return read(source);
		}
		catch (FileNotFoundException e) {
			throw new DocumentException(e.getMessage(), e);
		}
	}

	/**
	 * <p>
	 * Reads a Document from the given <code>URL</code> using SAX
	 * </p>
	 * 
	 * @param url <code>URL</code> to read from.
	 * 
	 * @return the newly created Document instance
	 * 
	 * @throws DocumentException if an error occurs during parsing.
	 */
	public Document read(URL url) throws DocumentException {
		String systemID = url.toExternalForm();

		InputSource source = new InputSource(systemID);
		if (this.encoding != null) {
			source.setEncoding(this.encoding);
		}

		return read(source);
	}

	/**
	 * <p>
	 * Reads a Document from the given URL or filename using SAX.
	 * </p>
	 * 
	 * <p>
	 * If the systemId contains a <code>':'</code> character then it is assumed
	 * to be a URL otherwise its assumed to be a file name. If you want finer
	 * grained control over this mechansim then please explicitly pass in either
	 * a {@link URL}or a {@link File}instance instead of a {@link String} to
	 * denote the source of the document.
	 * </p>
	 * 
	 * @param systemId is a URL for a document or a file name.
	 * 
	 * @return the newly created Document instance
	 * 
	 * @throws DocumentException if an error occurs during parsing.
	 */
	public Document read(String systemId) throws DocumentException {
		InputSource source = new InputSource(systemId);
		if (this.encoding != null) {
			source.setEncoding(this.encoding);
		}

		return read(source);
	}

	/**
	 * <p>
	 * Reads a Document from the given stream using SAX
	 * </p>
	 * 
	 * @param in <code>InputStream</code> to read from.
	 * 
	 * @return the newly created Document instance
	 * 
	 * @throws DocumentException if an error occurs during parsing.
	 */
	public Document read(InputStream in) throws DocumentException {
		InputSource source = new InputSource(in);
		if (this.encoding != null) {
			source.setEncoding(this.encoding);
		}

		return read(source);
	}

	/**
	 * <p>
	 * Reads a Document from the given <code>Reader</code> using SAX
	 * </p>
	 * 
	 * @param reader is the reader for the input
	 * 
	 * @return the newly created Document instance
	 * 
	 * @throws DocumentException if an error occurs during parsing.
	 */
	public Document read(Reader reader) throws DocumentException {
		InputSource source = new InputSource(reader);
		if (this.encoding != null) {
			source.setEncoding(this.encoding);
		}

		return read(source);
	}

	/**
	 * <p>
	 * Reads a Document from the given stream using SAX
	 * </p>
	 * 
	 * @param in <code>InputStream</code> to read from.
	 * @param systemId is the URI for the input
	 * 
	 * @return the newly created Document instance
	 * 
	 * @throws DocumentException if an error occurs during parsing.
	 */
	public Document read(InputStream in, String systemId)
			throws DocumentException {
		InputSource source = new InputSource(in);
		source.setSystemId(systemId);
		if (this.encoding != null) {
			source.setEncoding(this.encoding);
		}

		return read(source);
	}

	/**
	 * <p>
	 * Reads a Document from the given <code>Reader</code> using SAX
	 * </p>
	 * 
	 * @param reader is the reader for the input
	 * @param systemId is the URI for the input
	 * 
	 * @return the newly created Document instance
	 * 
	 * @throws DocumentException if an error occurs during parsing.
	 */
	public Document read(Reader reader, String systemId)
			throws DocumentException {
		InputSource source = new InputSource(reader);
		source.setSystemId(systemId);
		if (this.encoding != null) {
			source.setEncoding(this.encoding);
		}

		return read(source);
	}

	/**
	 * <p>
	 * Reads a Document from the given <code>InputSource</code> using SAX
	 * </p>
	 * 
	 * @param in <code>InputSource</code> to read from.
	 * 
	 * @return the newly created Document instance
	 * 
	 * @throws DocumentException if an error occurs during parsing.
	 */
	public Document read(InputSource in) throws DocumentException {
		try {
			XMLReader reader = getXMLReader();

			reader = installXMLFilter(reader);

			EntityResolver thatEntityResolver = this.entityResolver;

			if (thatEntityResolver == null) {
				thatEntityResolver = createDefaultEntityResolver(in
						.getSystemId());
				this.entityResolver = thatEntityResolver;
			}

			reader.setEntityResolver(thatEntityResolver);

			SAXContentHandler contentHandler = createContentHandler(reader);
			contentHandler.setEntityResolver(thatEntityResolver);
			contentHandler.setInputSource(in);

			boolean internal = isIncludeInternalDTDDeclarations();
			boolean external = isIncludeExternalDTDDeclarations();

			contentHandler.setIncludeInternalDTDDeclarations(internal);
			contentHandler.setIncludeExternalDTDDeclarations(external);
			contentHandler.setMergeAdjacentText(isMergeAdjacentText());
			contentHandler.setStripWhitespaceText(isStripWhitespaceText());
			contentHandler.setIgnoreComments(isIgnoreComments());
			reader.setContentHandler(contentHandler);

			configureReader(reader, contentHandler);

			reader.parse(in);

			return contentHandler.getDocument();
		}
		catch (Exception e) {
			if (e instanceof SAXParseException) {
				SAXParseException parseException = (SAXParseException) e;
				String systemId = parseException.getSystemId();

				if (systemId == null) {
					systemId = "";
				}

				String message = "Error on line "
						+ parseException.getLineNumber() + " of document "
						+ systemId + " : " + parseException.getMessage();

				throw new DocumentException(message, e);
			}
			else {
				throw new DocumentException(e.getMessage(), e);
			}
		}
	}

	// Properties
	// -------------------------------------------------------------------------

	/**
	 * DOCUMENT ME!
	 * 
	 * @return the validation mode, true if validating will be done otherwise
	 *         false.
	 */
	public boolean isValidating() {
		return validating;
	}

	/**
	 * Sets the validation mode.
	 * 
	 * @param validation indicates whether or not validation should occur.
	 */
	public void setValidation(boolean validation) {
		this.validating = validation;
	}

	/**
	 * DOCUMENT ME!
	 * 
	 * @return whether internal DTD declarations should be expanded into the
	 *         DocumentType object or not.
	 */
	public boolean isIncludeInternalDTDDeclarations() {
		return includeInternalDTDDeclarations;
	}

	/**
	 * Sets whether internal DTD declarations should be expanded into the
	 * DocumentType object or not.
	 * 
	 * @param include whether or not DTD declarations should be expanded and
	 *            included into the DocumentType object.
	 */
	public void setIncludeInternalDTDDeclarations(boolean include) {
		this.includeInternalDTDDeclarations = include;
	}

	/**
	 * DOCUMENT ME!
	 * 
	 * @return whether external DTD declarations should be expanded into the
	 *         DocumentType object or not.
	 */
	public boolean isIncludeExternalDTDDeclarations() {
		return includeExternalDTDDeclarations;
	}

	/**
	 * Sets whether DTD external declarations should be expanded into the
	 * DocumentType object or not.
	 * 
	 * @param include whether or not DTD declarations should be expanded and
	 *            included into the DocumentType object.
	 */
	public void setIncludeExternalDTDDeclarations(boolean include) {
		this.includeExternalDTDDeclarations = include;
	}

	/**
	 * Sets whether String interning is enabled or disabled for element &
	 * attribute names and namespace URIs. This proprety is enabled by default.
	 * 
	 * @return DOCUMENT ME!
	 */
	public boolean isStringInternEnabled() {
		return stringInternEnabled;
	}

	/**
	 * Sets whether String interning is enabled or disabled for element &
	 * attribute names and namespace URIs
	 * 
	 * @param stringInternEnabled DOCUMENT ME!
	 */
	public void setStringInternEnabled(boolean stringInternEnabled) {
		this.stringInternEnabled = stringInternEnabled;
	}

	/**
	 * Returns whether adjacent text nodes should be merged together.
	 * 
	 * @return Value of property mergeAdjacentText.
	 */
	public boolean isMergeAdjacentText() {
		return mergeAdjacentText;
	}

	/**
	 * Sets whether or not adjacent text nodes should be merged together when
	 * parsing.
	 * 
	 * @param mergeAdjacentText New value of property mergeAdjacentText.
	 */
	public void setMergeAdjacentText(boolean mergeAdjacentText) {
		this.mergeAdjacentText = mergeAdjacentText;
	}

	/**
	 * Sets whether whitespace between element start and end tags should be
	 * ignored
	 * 
	 * @return Value of property stripWhitespaceText.
	 */
	public boolean isStripWhitespaceText() {
		return stripWhitespaceText;
	}

	/**
	 * Sets whether whitespace between element start and end tags should be
	 * ignored.
	 * 
	 * @param stripWhitespaceText New value of property stripWhitespaceText.
	 */
	public void setStripWhitespaceText(boolean stripWhitespaceText) {
		this.stripWhitespaceText = stripWhitespaceText;
	}

	/**
	 * Returns whether we should ignore comments or not.
	 * 
	 * @return boolean
	 */
	public boolean isIgnoreComments() {
		return ignoreComments;
	}

	/**
	 * Sets whether we should ignore comments or not.
	 * 
	 * @param ignoreComments whether we should ignore comments or not.
	 */
	public void setIgnoreComments(boolean ignoreComments) {
		this.ignoreComments = ignoreComments;
	}

	/**
	 * DOCUMENT ME!
	 * 
	 * @return the <code>DocumentFactory</code> used to create document objects
	 */
	public DocumentFactory getDocumentFactory() {
		if (factory == null) {
			factory = DocumentFactory.getInstance();
		}

		return factory;
	}

	/**
	 * <p>
	 * This sets the <code>DocumentFactory</code> used to create new documents.
	 * This method allows the building of custom DOM4J tree objects to be
	 * implemented easily using a custom derivation of {@link DocumentFactory}
	 * </p>
	 * 
	 * @param documentFactory <code>DocumentFactory</code> used to create DOM4J
	 *            objects
	 */
	public void setDocumentFactory(DocumentFactory documentFactory) {
		this.factory = documentFactory;
	}

	/**
	 * DOCUMENT ME!
	 * 
	 * @return the <code>ErrorHandler</code> used by SAX
	 */
	public ErrorHandler getErrorHandler() {
		return errorHandler;
	}

	/**
	 * Sets the <code>ErrorHandler</code> used by the SAX <code>XMLReader</code>
	 * .
	 * 
	 * @param errorHandler is the <code>ErrorHandler</code> used by SAX
	 */
	public void setErrorHandler(ErrorHandler errorHandler) {
		this.errorHandler = errorHandler;
	}

	/**
	 * Returns the current entity resolver used to resolve entities
	 * 
	 * @return DOCUMENT ME!
	 */
	public EntityResolver getEntityResolver() {
		return entityResolver;
	}

	/**
	 * Sets the entity resolver used to resolve entities.
	 * 
	 * @param entityResolver DOCUMENT ME!
	 */
	public void setEntityResolver(EntityResolver entityResolver) {
		this.entityResolver = entityResolver;
	}

	/**
	 * DOCUMENT ME!
	 * 
	 * @return the <code>XMLReader</code> used to parse SAX events
	 * 
	 * @throws SAXException DOCUMENT ME!
	 */
	public XMLReader getXMLReader() throws SAXException {
		if (xmlReader == null) {
			xmlReader = createXMLReader();
		}

		return xmlReader;
	}

	/**
	 * Sets the <code>XMLReader</code> used to parse SAX events
	 * 
	 * @param reader is the <code>XMLReader</code> to parse SAX events
	 */
	public void setXMLReader(XMLReader reader) {
		this.xmlReader = reader;
	}

	/**
	 * Returns encoding used for InputSource (null means system default
	 * encoding)
	 * 
	 * @return encoding used for InputSource
	 * 
	 */
	public String getEncoding() {
		return encoding;
	}

	/**
	 * Sets encoding used for InputSource (null means system default encoding)
	 * 
	 * @param encoding is encoding used for InputSource
	 */
	public void setEncoding(String encoding) {
		this.encoding = encoding;
	}

	/**
	 * Sets the class name of the <code>XMLReader</code> to be used to parse SAX
	 * events.
	 * 
	 * @param xmlReaderClassName is the class name of the <code>XMLReader</code>
	 *            to parse SAX events
	 * 
	 * @throws SAXException DOCUMENT ME!
	 */
	public void setXMLReaderClassName(String xmlReaderClassName)
			throws SAXException {
		setXMLReader(XMLReaderFactory.createXMLReader(xmlReaderClassName));
	}

	/**
	 * Adds the <code>ElementHandler</code> to be called when the specified path
	 * is encounted.
	 * 
	 * @param path is the path to be handled
	 * @param handler is the <code>ElementHandler</code> to be called by the
	 *            event based processor.
	 */
	public void addHandler(String path, ElementHandler handler) {
		getDispatchHandler().addHandler(path, handler);
	}

	/**
	 * Removes the <code>ElementHandler</code> from the event based processor,
	 * for the specified path.
	 * 
	 * @param path is the path to remove the <code>ElementHandler</code> for.
	 */
	public void removeHandler(String path) {
		getDispatchHandler().removeHandler(path);
	}

	/**
	 * When multiple <code>ElementHandler</code> instances have been registered,
	 * this will set a default <code>ElementHandler</code> to be called for any
	 * path which does <b>NOT </b> have a handler registered.
	 * 
	 * @param handler is the <code>ElementHandler</code> to be called by the
	 *            event based processor.
	 */
	public void setDefaultHandler(ElementHandler handler) {
		getDispatchHandler().setDefaultHandler(handler);
	}

	/**
	 * This method clears out all the existing handlers and default handler
	 * setting things back as if no handler existed. Useful when reusing an
	 * object instance.
	 */
	public void resetHandlers() {
		getDispatchHandler().resetHandlers();
	}

	/**
	 * Returns the SAX filter being used to filter SAX events.
	 * 
	 * @return the SAX filter being used or null if no SAX filter is installed
	 */
	public XMLFilter getXMLFilter() {
		return xmlFilter;
	}

	/**
	 * Sets the SAX filter to be used when filtering SAX events
	 * 
	 * @param filter is the SAX filter to use or null to disable filtering
	 */
	public void setXMLFilter(XMLFilter filter) {
		this.xmlFilter = filter;
	}

	// Implementation methods
	// -------------------------------------------------------------------------

	/**
	 * Installs any XMLFilter objects required to allow the SAX event stream to
	 * be filtered and preprocessed before it gets to dom4j.
	 * 
	 * @param reader DOCUMENT ME!
	 * 
	 * @return the new XMLFilter if applicable or the original XMLReader if no
	 *         filter is being used.
	 */
	protected XMLReader installXMLFilter(XMLReader reader) {
		XMLFilter filter = getXMLFilter();

		if (filter != null) {
			// find the root XMLFilter
			XMLFilter root = filter;

			while (true) {
				XMLReader parent = root.getParent();

				if (parent instanceof XMLFilter) {
					root = (XMLFilter) parent;
				}
				else {
					break;
				}
			}

			root.setParent(reader);

			return filter;
		}

		return reader;
	}

	protected DispatchHandler getDispatchHandler() {
		if (dispatchHandler == null) {
			dispatchHandler = new DispatchHandler();
		}

		return dispatchHandler;
	}

	protected void setDispatchHandler(DispatchHandler dispatchHandler) {
		this.dispatchHandler = dispatchHandler;
	}

	/**
	 * Factory Method to allow alternate methods of creating and configuring
	 * XMLReader objects
	 * 
	 * @return DOCUMENT ME!
	 * 
	 * @throws SAXException DOCUMENT ME!
	 */
	protected XMLReader createXMLReader() throws SAXException {
		return SAXHelper.createXMLReader(isValidating());
	}

	/**
	 * Configures the XMLReader before use
	 * 
	 * @param reader DOCUMENT ME!
	 * @param handler DOCUMENT ME!
	 * 
	 * @throws DocumentException DOCUMENT ME!
	 */
	protected void configureReader(XMLReader reader, DefaultHandler handler)
			throws DocumentException {
		// configure lexical handling
		SAXHelper.setParserProperty(reader, SAX_LEXICALHANDLER, handler);

		// try alternate property just in case
		SAXHelper.setParserProperty(reader, SAX_LEXICAL_HANDLER, handler);

		// register the DeclHandler
		if (includeInternalDTDDeclarations || includeExternalDTDDeclarations) {
			SAXHelper.setParserProperty(reader, SAX_DECL_HANDLER, handler);
		}

		// configure namespace support
		SAXHelper.setParserFeature(reader, SAX_NAMESPACES, true);

		SAXHelper.setParserFeature(reader, SAX_NAMESPACE_PREFIXES, false);

		// string interning
		SAXHelper.setParserFeature(reader, SAX_STRING_INTERNING,
				isStringInternEnabled());

		SAXHelper.setParserFeature(reader,
				"http://xml.org/sax/features/use-locator2", true);

		try {
			// configure validation support
			reader.setFeature("http://xml.org/sax/features/validation",
					isValidating());

			if (errorHandler != null) {
				reader.setErrorHandler(errorHandler);
			}
			else {
				reader.setErrorHandler(handler);
			}
		}
		catch (Exception e) {
			if (isValidating()) {
				throw new DocumentException("Validation not supported for"
						+ " XMLReader: " + reader, e);
			}
		}
	}

	protected SAXContentHandler createContentHandler(XMLReader reader) {
		return new SAXContentHandler(getDocumentFactory(), dispatchHandler);
	}

	protected EntityResolver createDefaultEntityResolver(String systemId) {
		String prefix = null;

		if ((systemId != null) && (systemId.length() > 0)) {
			int idx = systemId.lastIndexOf('/');

			if (idx > 0) {
				prefix = systemId.substring(0, idx + 1);
			}
		}

		return new SAXEntityResolver(prefix);
	}

	protected static class SAXEntityResolver implements EntityResolver,
			Serializable {
		/**
		 * 
		 */
		private static final long serialVersionUID = 1L;
		protected String uriPrefix;

		public SAXEntityResolver(String uriPrefix) {
			this.uriPrefix = uriPrefix;
		}

		public InputSource resolveEntity(String publicId, String systemId) {
			// try create a relative URI reader...
			if ((systemId != null) && (systemId.length() > 0)) {
				if ((uriPrefix != null) && (systemId.indexOf(':') <= 0)) {
					systemId = uriPrefix + systemId;
				}
			}

			return new InputSource(systemId);
		}
	}

}

class DispatchHandler implements ElementHandler {
	/** Whether the parser is at the root element or not */
	private boolean atRoot;

	/** The current path in the XML tree (i.e. /a/b/c) */
	private String path;

	/** maintains a stack of previously encountered paths */
	private ArrayList pathStack;

	/** maintains a stack of previously encountered handlers */
	private ArrayList handlerStack;

	/**
	 * <code>HashMap</code> maintains the mapping between element paths and
	 * handlers
	 */
	private HashMap handlers;

	/**
	 * <code>ElementHandler</code> to use by default for element paths with no
	 * handlers registered
	 */
	private ElementHandler defaultHandler;

	public DispatchHandler() {
		atRoot = true;
		path = "/";
		pathStack = new ArrayList();
		handlerStack = new ArrayList();
		handlers = new HashMap();
	}

	/**
	 * Adds the <code>ElementHandler</code> to be called when the specified path
	 * is encounted.
	 * 
	 * @param handlerPath is the path to be handled
	 * @param handler is the <code>ElementHandler</code> to be called by the
	 *            event based processor.
	 */
	public void addHandler(String handlerPath, ElementHandler handler) {
		handlers.put(handlerPath, handler);
	}

	/**
	 * Removes the <code>ElementHandler</code> from the event based processor,
	 * for the specified path.
	 * 
	 * @param handlerPath is the path to remove the <code>ElementHandler</code>
	 *            for.
	 * 
	 * @return DOCUMENT ME!
	 */
	public ElementHandler removeHandler(String handlerPath) {
		return (ElementHandler) handlers.remove(handlerPath);
	}

	/**
	 * DOCUMENT ME!
	 * 
	 * @param handlerPath DOCUMENT ME!
	 * 
	 * @return true when an <code>ElementHandler</code> is registered for the
	 *         specified path.
	 */
	public boolean containsHandler(String handlerPath) {
		return handlers.containsKey(handlerPath);
	}

	/**
	 * Get the registered {@link ElementHandler}for the specified path.
	 * 
	 * @param handlerPath XML path to get the handler for
	 * 
	 * @return the registered handler
	 */
	public ElementHandler getHandler(String handlerPath) {
		return (ElementHandler) handlers.get(handlerPath);
	}

	public int getActiveHandlerCount() {
		return handlerStack.size();
	}

	public void setDefaultHandler(ElementHandler handler) {
		defaultHandler = handler;
	}

	/**
	 * Used to remove all the Element Handlers and return things back to the way
	 * they were when object was created.
	 */
	public void resetHandlers() {
		atRoot = true;
		path = "/";
		pathStack.clear();
		handlerStack.clear();
		handlers.clear();
		defaultHandler = null;
	}

	/**
	 * DOCUMENT ME!
	 * 
	 * @return the current path for the parse
	 */
	public String getPath() {
		return path;
	}

	// The following methods implement the ElementHandler interface
	public void onStart(ElementPath elementPath) {
		Element element = elementPath.getCurrent();

		// Save the location of the last (i.e. parent) path
		pathStack.add(path);

		// Calculate the new path
		if (atRoot) {
			path = path + element.getName();
			atRoot = false;
		}
		else {
			path = path + "/" + element.getName();
		}

		if ((handlers != null) && (handlers.containsKey(path))) {
			// The current node has a handler associated with it.
			// Find the handler and save it on the handler stack.
			ElementHandler handler = (ElementHandler) handlers.get(path);
			handlerStack.add(handler);

			// Call the handlers onStart method.
			handler.onStart(elementPath);
		}
		else {
			// No handler is associated with this node, so use the
			// defaultHandler it it exists.
			if (handlerStack.isEmpty() && (defaultHandler != null)) {
				defaultHandler.onStart(elementPath);
			}
		}
	}

	public void onEnd(ElementPath elementPath) {
		if ((handlers != null) && (handlers.containsKey(path))) {
			// This node has a handler associated with it.
			// Find the handler and pop it from the handler stack.
			ElementHandler handler = (ElementHandler) handlers.get(path);
			handlerStack.remove(handlerStack.size() - 1);

			// Call the handlers onEnd method
			handler.onEnd(elementPath);
		}
		else {
			// No handler is associated with this node, so use the
			// defaultHandler it it exists.
			if (handlerStack.isEmpty() && (defaultHandler != null)) {
				defaultHandler.onEnd(elementPath);
			}
		}

		// Set path back to its parent
		path = (String) pathStack.remove(pathStack.size() - 1);

		if (pathStack.size() == 0) {
			atRoot = true;
		}
	}
}

class SAXHelper {
	private static boolean loggedWarning = true;

	protected SAXHelper() {
	}

	public static boolean setParserProperty(XMLReader reader,
			String propertyName, Object value) {
		try {
			reader.setProperty(propertyName, value);

			return true;
		}
		catch (SAXNotSupportedException | SAXNotRecognizedException e) {
			MkkLogger.log(MkkLevel.WARN, "setParserProperty >> error but ignored: " + e.getMessage());
		}

		return false;
	}

	public static boolean setParserFeature(XMLReader reader,
			String featureName, boolean value) {
		try {
			reader.setFeature(featureName, value);

			return true;
		}
		catch (SAXNotSupportedException | SAXNotRecognizedException e) {
			MkkLogger.log(MkkLevel.WARN, "setParserFeature >> error but ignored: " + e.getMessage());
		}

		return false;
	}

	public static XMLReader createXMLReader(boolean validating)
			throws SAXException {
		XMLReader reader = null;

		if (reader == null) {
			reader = createXMLReaderViaJAXP(validating, true);
		}

		if (reader == null) {
			try {
				reader = XMLReaderFactory.createXMLReader();
			}
			catch (Exception e) {

				throw new SAXException(e);
			}
		}

		if (reader == null) {
			throw new SAXException("Couldn't create SAX reader");
		}

		return reader;
	}

	protected static XMLReader createXMLReaderViaJAXP(boolean validating,
			boolean namespaceAware) {
		// try use JAXP to load the XMLReader...
		try {
			return JAXPHelper.createXMLReader(validating, namespaceAware);
		}
		catch (Throwable e) {
			if (!loggedWarning) {
				loggedWarning = true;

				if (isVerboseErrorReporting()) {
					MkkLogger.log(MkkLevel.WARN, e);
				}
			}
		}

		return null;
	}

	protected static boolean isVerboseErrorReporting() {
		try {
			String flag = System.getProperty("org.dom4j.verbose");

			if ((flag != null) && flag.equalsIgnoreCase("true")) {
				return true;
			}
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "isVerboseErrorReporting >> error but ignored: " + e.getMessage());
		}

		return true;
	}
}

class JAXPHelper {
	protected JAXPHelper() {
	}

	public static XMLReader createXMLReader(boolean validating,
			boolean namespaceAware) throws Exception {
		SAXParserFactory factory = SAXParserFactory.newInstance();
		factory.setValidating(validating);
		factory.setNamespaceAware(namespaceAware);

		SAXParser parser = factory.newSAXParser();

		return parser.getXMLReader();
	}

	public static org.w3c.dom.Document createDocument(boolean validating,
			boolean namespaceAware) throws Exception {
		DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
		factory.setValidating(validating);
		factory.setNamespaceAware(namespaceAware);

		DocumentBuilder builder = factory.newDocumentBuilder();

		return builder.newDocument();
	}
}

/*** XML READER UTIL METHODS and CLASS - START ***/