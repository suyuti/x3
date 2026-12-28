package tr.com.mkk.ksp.securities.orm;

import java.io.Serializable;
import java.math.BigDecimal;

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
@Table(name = "LMT_ISSUE_SUB_LIMITS")
@Where(clause = "RECORD_STATUS='A'")
public class LmtIssueSubLimit implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "SPAN_REF")
	private String spanRef;

	@Column(name = "SUB_LIMIT_PCS")
	private BigDecimal subLimitPcs;
	
	@Column(name = "RELATED_OBJID")
	private String relatedObjid;

	@Column(name = "OP_STAT")
	private String opStat;

	@Column(name = "SUB_LIMIT_REMAINDER")
	private BigDecimal subLimitRemainder;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "LMT_ISSUE_LIMIT_OID")
	private LmtIssueLimit lmtIssueLimit;

	/** Default constructor */
	public LmtIssueSubLimit() {
		
	}

	public LmtIssueSubLimit(String objid, String spanRef, BigDecimal subLimitPcs, 
			String opStat, BigDecimal subLimitRemainder, String recordStatus, LmtIssueLimit lmtIssueLimit) {
		super();
		this.objid = objid;
		this.spanRef = spanRef;
		this.subLimitPcs = subLimitPcs;
		this.opStat = opStat;
		this.subLimitRemainder = subLimitRemainder;
		this.lmtIssueLimit = lmtIssueLimit;
		this.recordStatus = recordStatus;
	}

	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getRelatedObjid() {
		return relatedObjid;
	}

	public void setRelatedObjid(String relatedObjid) {
		this.relatedObjid = relatedObjid;
	}

	public String getSpanRef() {
		return spanRef;
	}

	public void setSpanRef(String spanRef) {
		this.spanRef = spanRef;
	}

	public BigDecimal getSubLimitPcs() {
		return subLimitPcs;
	}

	public void setSubLimitPcs(BigDecimal subLimitPcs) {
		this.subLimitPcs = subLimitPcs;
	}

	public String getOpStat() {
		return opStat;
	}

	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}

	public BigDecimal getSubLimitRemainder() {
		return subLimitRemainder;
	}

	public void setSubLimitRemainder(BigDecimal subLimitRemainder) {
		this.subLimitRemainder = subLimitRemainder;
	}

	public String getRecordStatus() {
		return recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public LmtIssueLimit getLmtIssueLimit() {
		return lmtIssueLimit;
	}

	public void setLmtIssueLimit(LmtIssueLimit lmtIssueLimit) {
		this.lmtIssueLimit = lmtIssueLimit;
	}




}
