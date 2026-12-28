package tr.com.mkk.ksp.tvsintegration.executer;

import java.io.StringReader;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.xml.sax.InputSource;

import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.BaseConstants;
import tr.com.mkk.ksp.core.constants.BaseErrorConstants;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.MessageExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.XmlUtil;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

public class TVSMessageExecuter extends MessageExecuter {

	public TVSMessageExecuter(int channel, String executeType, String msgExecuteQueue) {
		super(channel, executeType, msgExecuteQueue);
	}

	public SP process(SP spIn) throws KSPException {

		SP executionSP = new SP();
		SP accessContSP = new SP();

		try {

			executionSP.putAll(spIn);
			accessContSP = doAccessControl(spIn);

			executionSP.put("MESSAGE_ID", accessContSP.getAsString("MESSAGE_ID"));
			executionSP.put("MESSAGE_OID", accessContSP.getAsString("MESSAGE_OID"));
			executionSP.put("MSG_FUNCTION_OID", accessContSP.getAsString("MSG_FUNCTION_OID"));
			executionSP.put("SENDER_TYPE", accessContSP.getAsString("SENDER_TYPE"));
			executionSP.put("SENDER_MEMBER_OID", accessContSP.getAsString("SENDER_MEMBER_OID"));
			executionSP.put("MSG_CHANNEL", channel.getId());
			executionSP.setServiceName(MksServiceEnum.valueOf(spIn.getAsString("TYPE") + "_WS_HANDLER"));

			execute(executionSP);

		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
			doErrorNotification(executionSP, new KSPException(e), spIn.existsKey("SENDER_REFERENCE") ? spIn.getAsString("SENDER_REFERENCE") : "", BaseConstants.SOAP_FAULT_PURPOSE, true);
		}

		return accessContSP;
	}

	protected void execute(SP spIn) throws KSPException {

		checkHeaderValidation(spIn);
		doActualExecution(spIn);
	}

	public static void checkHeaderValidation(SP spIn) throws KSPException {
		validateHeader(spIn, getHeaderSP(spIn.getAsString("XML")));
	}

	public static void validateHeader(SP spIn, SP headerSP) throws KSPException {
		if (!(spIn.getAsString("TYPE").equals(headerSP.getAsString("Type"))))
			throw new KSPException(BaseErrorConstants.X005_errorCode, "");

		if (!(spIn.getAsString("PURPOSE").equals(headerSP.getAsString("Function"))))
			throw new KSPException(BaseErrorConstants.X005_errorCode, "");

		if (!(spIn.getAsString("SENDER").equals(headerSP.getAsString("Sender"))))
			throw new KSPException(BaseErrorConstants.X005_errorCode, "");

		if (!(spIn.getAsString("SENDER_MEMBER").equals(headerSP.getAsString("SenderMember"))))
			throw new KSPException(BaseErrorConstants.X005_errorCode, "");

		if (!(spIn.getAsString("SENDER_REFERENCE").equals(headerSP.getAsString("SenderReference"))))
			throw new KSPException(BaseErrorConstants.X005_errorCode, "");

		if (!(spIn.getAsString("PREPARATION_DATE").equals(headerSP.getAsString("PreperationDate"))))
			throw new KSPException(BaseErrorConstants.X005_errorCode, "");
	}

	public static SP getHeaderSP(String xml) throws KSPException {

		SP headerSP = null;
		try {

			Document doc = XmlUtil.getDocumentWithParser(new InputSource(new StringReader(xml)), Boolean.FALSE);

			doc.getDocumentElement().normalize();

			Node nNode = doc.getElementsByTagName("RootMsg").item(0).getFirstChild();

			headerSP = new SP();

			do {
				if (nNode.getNodeType() == Node.ELEMENT_NODE) {

					Element eElement = (Element) nNode;
					String key = eElement.getNodeName().split(":")[1];
					headerSP.put(key, eElement.getTextContent());
				}

			}
			while ((nNode = nNode.getNextSibling()) != null);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return headerSP;
	}
}