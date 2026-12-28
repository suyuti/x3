package tr.com.mkk.ksp.securities.orm;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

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

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "LMT_OPERATIONS")
@Where(clause = "RECORD_STATUS='A'")
public class LmtOperation implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "ISIN_MIC_OID")
	private String isinMicOid;
	
	@Column(name = "SPAN_REF")
	private String spanRef;

	@Column(name = "AMOUNT")
	private BigDecimal amount;

	@Column(name = "OP_DATE")
	private Date opDate;

	@Column(name = "MSG_ID_OID")
	private String msgIdOid;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "LMT_ISSUE_LIMIT_OID")
	private LmtIssueLimit issueLimit;

	public LmtOperation() {
	}

	public LmtOperation(String objid, LmtIssueLimit issueLimit,
	        String isinMicOid, String spanRef, BigDecimal amount,
	        Date opDate, String recordStatus) {
		super();
		this.objid = objid;
		this.issueLimit = issueLimit;
		this.spanRef = spanRef;
		this.isinMicOid = isinMicOid;
		this.amount = amount;
		this.opDate = opDate;
		this.recordStatus = recordStatus;
	}

	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public LmtIssueLimit getIssueLimit() {
		return issueLimit;
	}

	public void setIssueLimit(LmtIssueLimit issueLimit) {
		this.issueLimit = issueLimit;
	}

	public String getIsinMicOid() {
		return isinMicOid;
	}

	public void setIsinMicOid(String isinMicOid) {
		this.isinMicOid = isinMicOid;
	}

	public BigDecimal getAmount() {
		return amount;
	}

	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}

	public Date getOpDate() {
		return opDate;
	}

	public void setOpDate(Date opDate) {
		this.opDate = opDate;
	}

	public String getRecordStatus() {
		return recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String getMsgIdOid() {
		return msgIdOid;
	}

	public void setMsgIdOid(String msgIdOid) {
		this.msgIdOid = msgIdOid;
	}

	public String getSpanRef() {
		return spanRef;
	}

	public void setSpanRef(String spanRef) {
		this.spanRef = spanRef;
	}
}
