package tr.com.mkk.ksp.common;

import java.io.OutputStream;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map.Entry;

import javax.wsdl.Binding;
import javax.wsdl.BindingOperation;
import javax.wsdl.Definition;
import javax.wsdl.extensions.ExtensibilityElement;
import javax.wsdl.extensions.soap.SOAPOperation;
import javax.wsdl.extensions.soap12.SOAP12Operation;
import javax.wsdl.factory.WSDLFactory;
import javax.wsdl.xml.WSDLReader;
import javax.xml.bind.JAXBContext;
import javax.xml.bind.Marshaller;
import javax.xml.namespace.QName;
import javax.xml.soap.MessageFactory;
import javax.xml.soap.SOAPMessage;

import org.w3c.dom.Document;

import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.XmlUtil;

public class SoapUtil {

	private SoapUtil() {}

	public static void writeSoapMessage(Object instance, OutputStream outputStream) throws KSPException {
		try {
			Document document = XmlUtil.getDocument();
			Marshaller marshaller = JAXBContext.newInstance(instance.getClass()).createMarshaller();
			marshaller.setProperty(Marshaller.JAXB_FRAGMENT, true);
			marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, Boolean.TRUE);
			marshaller.marshal(instance, document);

			SOAPMessage soapMessage = MessageFactory.newInstance().createMessage();
			soapMessage.getSOAPBody().addDocument(document);
			soapMessage.writeTo(outputStream);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	public static Definition getDefinition(String wsdl) throws KSPException {
		try {
			WSDLFactory factory = WSDLFactory.newInstance();
			WSDLReader reader = factory.newWSDLReader();
			return reader.readWSDL(wsdl);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}

	public static BindingOperation getBindingOperation(Definition definition, String serviceName, String namespaceURI, String localPart) {
		Binding binding = definition.getBinding(new QName(namespaceURI, localPart));
		return binding.getBindingOperation(serviceName, null, null);
	}

	@SuppressWarnings("rawtypes")
	public static String getSOAPActionUri(BindingOperation operation) {
		List extensions = operation.getExtensibilityElements();
		if (extensions != null) {
			for (int i = 0; i < extensions.size(); i++) {
				ExtensibilityElement extElement = (ExtensibilityElement) extensions.get(i);
				if (extElement instanceof SOAPOperation) {
					SOAPOperation soapOp = (SOAPOperation) extElement;

					return soapOp.getSoapActionURI();
				}
				else if (extElement instanceof SOAP12Operation) {
					SOAP12Operation soapOp = (SOAP12Operation) extElement;
					return soapOp.getSoapActionURI();
				}
			}
		}
		return null;
	}

	@SuppressWarnings("unchecked")
	public static QName getQname(Definition definition) {
		QName qname = null;
		LinkedHashMap<QName, Binding> obj = (LinkedHashMap<QName, Binding>) definition.getBindings();
		for (Entry<QName, Binding> entry : obj.entrySet()) {
			qname = entry.getKey();
		}
		return qname;
	}

	@SuppressWarnings("unchecked")
	public static Binding getBinding(Definition definition) {
		Binding binding = null;
		LinkedHashMap<QName, Binding> obj = (LinkedHashMap<QName, Binding>) definition.getBindings();
		for (Entry<QName, Binding> entry : obj.entrySet()) {
			binding = entry.getValue();
		}
		return binding;
	}

}