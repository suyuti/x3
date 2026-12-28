package tr.com.mkk.ksp.tvsintegration.orm;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;

import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "ACK_MESSAGES")
@Where(clause = "RECORD_STATUS='A'")
public class ConfirmMessages implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[ACK_MESSAGES] tablosundaki [JMSMESSAGEID] kolonu zorunlu bir alandır.")
	@Column(name = "JMSMESSAGEID")
	private String jmsMessageId;

	@NotNull(message = "[ACK_MESSAGES] tablosundaki [JMS_FLAG] kolonu zorunlu bir alandır.")
	@Column(name = "JMS_FLAG")
	private String jmsFlag;

	@NotNull(message = "[ACK_MESSAGES] tablosundaki [REFERENCE_NUMBER] kolonu zorunlu bir alandır.")
	@Column(name = "REFERENCE_NUMBER")
	private String referenceNo;

	/**
	 * @return Returns the jmsFlag.
	 */
	public String getJmsFlag() {
		return jmsFlag;
	}

	/**
	 * @param jmsFlag The jmsFlag to set.
	 */
	public void setJmsFlag(String jmsFlag) {
		this.jmsFlag = jmsFlag;
	}

	/**
	 * @return Returns the jmsMessageId.
	 */
	public String getJmsMessageId() {
		return jmsMessageId;
	}

	/**
	 * @param jmsMessageId The jmsMessageId to set.
	 */
	public void setJmsMessageId(String jmsMessageId) {
		this.jmsMessageId = jmsMessageId;
	}

	/**
	 * 
	 */
	public ConfirmMessages() {
	}

	/**
	 * @return Returns the objid.
	 */
	public String getObjid() {
		return objid;
	}

	/**
	 * @param objid The objid to set.
	 */
	public void setObjid(String objid) {
		this.objid = objid;
	}

	/**
	 * @return Returns the referenceNo.
	 */
	public String getReferenceNo() {
		return referenceNo;
	}

	/**
	 * @param referenceNo The referenceNo to set.
	 */
	public void setReferenceNo(String referenceNo) {
		this.referenceNo = referenceNo;
	}
}
