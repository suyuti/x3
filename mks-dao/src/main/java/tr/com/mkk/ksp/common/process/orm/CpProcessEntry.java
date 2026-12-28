package tr.com.mkk.ksp.common.process.orm;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.Fetch;
import org.hibernate.annotations.FetchMode;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Type;
import org.hibernate.annotations.Where;

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "CP_PROCESS_ENTRIES")
@Where(clause = "RECORD_STATUS='A'")
public class CpProcessEntry implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "ORDER_NO")
	private Integer orderNo;

	@Column(name = "IS_ERROR_OCCURED")
	private Boolean isErrorOccured;

	@Column(name = "IS_UPDATED")
	private Boolean isUpdated;

	@Column(name = "OP_STAT")
	private String opStat;

	@Column(name = "MBR_ID_OID")
	private String mbrIdOid;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@Column(name = "MSG_ID_OID")
	private String msgIdOid;

	@Column(name = "REQUEST_TYPE")
	private String requestType;

	@Column(name = "RECEIVED_DATE")
	private Date receivedDate;

	@Column(name = "XML_CONTENT")
	@Type(type = "tr.com.mkk.dao.hibernate.user.type.OracleXmlType")
	private String xmlContent;

	@Column(name = "UPDATED_XML_CONTENT")
	@Type(type = "tr.com.mkk.dao.hibernate.user.type.OracleXmlType")
	private String updatedXmlContent;

	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "STEP_DEF_OID")
	private CpStepDefinition stepDefinition;

	public CpProcessEntry() {
	}

	public CpProcessEntry(String objid) {
		this.objid = objid;
	}

	public CpProcessEntry(CpStepDefinition stepDefinition, Integer orderNo, Boolean isErrorOccured, String opStat, String xmlContent, String mbrIdOid,
	        String msgIdOid, String requestType, Date receivedDate) {
		super();
		this.stepDefinition = stepDefinition;
		this.orderNo = orderNo;
		this.isErrorOccured = isErrorOccured;
		this.opStat = opStat;
		this.xmlContent = xmlContent;
		this.mbrIdOid = mbrIdOid;
		this.msgIdOid = msgIdOid;
		this.requestType = requestType;
		this.receivedDate = receivedDate;
	}

	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public CpStepDefinition getStepDefinition() {
		return stepDefinition;
	}

	public void setStepDefinition(CpStepDefinition stepDefinition) {
		this.stepDefinition = stepDefinition;
	}

	public Integer getOrderNo() {
		return orderNo;
	}

	public void setOrderNo(Integer orderNo) {
		this.orderNo = orderNo;
	}

	public Boolean getIsErrorOccured() {
		return isErrorOccured;
	}

	public void setIsErrorOccured(Boolean isErrorOccured) {
		this.isErrorOccured = isErrorOccured;
	}

	public String getOpStat() {
		return opStat;
	}

	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}

	public String getXmlContent() {
		return xmlContent;
	}

	public void setXmlContent(String xmlContent) {
		this.xmlContent = xmlContent;
	}

	public Boolean getIsUpdated() {
		return isUpdated;
	}

	public void setIsUpdated(Boolean isUpdated) {
		this.isUpdated = isUpdated;
	}

	public String getUpdatedXmlContent() {
		return updatedXmlContent;
	}

	public void setUpdatedXmlContent(String updatedXmlContent) {
		this.updatedXmlContent = updatedXmlContent;
	}

	public String getMbrIdOid() {
		return mbrIdOid;
	}

	public void setMbrIdOid(String mbrIdOid) {
		this.mbrIdOid = mbrIdOid;
	}

	public String getMsgIdOid() {
		return msgIdOid;
	}

	public void setMsgIdOid(String msgIdOid) {
		this.msgIdOid = msgIdOid;
	}

	public String getRequestType() {
		return requestType;
	}

	public void setRequestType(String requestType) {
		this.requestType = requestType;
	}

	public Date getReceivedDate() {
		return receivedDate;
	}

	public void setReceivedDate(Date receivedDate) {
		this.receivedDate = receivedDate;
	}

	public String getRecordStatus() {
		return recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof CpProcessEntry))
			return false;

		CpProcessEntry castOther = (CpProcessEntry) other;
		return new EqualsBuilder()
		        .append(this.getObjid(), castOther.getObjid())
		        .isEquals();
	}

	public int hashCode() {
		return new HashCodeBuilder()
		        .append(getObjid())
		        .toHashCode();
	}
}