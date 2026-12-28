package tr.com.mkk.ksp.management.orm;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.Fetch;
import org.hibernate.annotations.FetchMode;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;

/**
 * @author Hibernate CodeGenerator
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "MESSAGE_SEARCH_MAPPINGS")
@Where(clause = "RECORD_STATUS='A'")
public class MessageSearchMapping implements Serializable {

	private static final long serialVersionUID = 1L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "MESSAGE_CHANNEL_ID")
	private String messageChannelId;

	@Column(name = "MESSAGE_TYPE")
	private String messageType;

	@Column(name = "MESSAGE_FUNCTION")
	private String messageFunction;

	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "CONCEPT_OID")
	private MessageSearchConcept messageSearchConcept;

	@Column(name = "XML_TAG")
	private String xmlTag;

	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getMessageChannelId() {
		return messageChannelId;
	}

	public void setMessageChannelId(String messageChannelId) {
		this.messageChannelId = messageChannelId;
	}

	public String getMessageType() {
		return messageType;
	}

	public void setMessageType(String messageType) {
		this.messageType = messageType;
	}

	public String getMessageFunction() {
		return messageFunction;
	}

	public void setMessageFunction(String messageFunction) {
		this.messageFunction = messageFunction;
	}

	public MessageSearchConcept getMessageSearchConcept() {
		return messageSearchConcept;
	}

	public void setMessageSearchConcept(MessageSearchConcept messageSearchConcept) {
		this.messageSearchConcept = messageSearchConcept;
	}

	public String getXmlTag() {
		return xmlTag;
	}

	public void setXmlTag(String xmlTag) {
		this.xmlTag = xmlTag;
	}
}