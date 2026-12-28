package tr.com.mkk.oi.util;

import javax.xml.bind.annotation.XmlElement;

import tr.com.mkk.ws.schemas.messagequery.MessageQueryResponseIntType;

public class MessageQueryResponseDocumentRoot {
	public MessageQueryResponseDocumentRoot() {
	}

	@XmlElement(name = "MessageQueryResponseInt", namespace = "http://ws.mkk.com.tr/schemas/MessageQuery")
	private MessageQueryResponseIntType messageQueryResponseIntType;

	public MessageQueryResponseIntType getMessageQueryResponseIntType() {
		return messageQueryResponseIntType;
	}

	public void setMessageQueryResponseIntType(MessageQueryResponseIntType messageQueryResponseIntType) {
		this.messageQueryResponseIntType = messageQueryResponseIntType;
	}
}