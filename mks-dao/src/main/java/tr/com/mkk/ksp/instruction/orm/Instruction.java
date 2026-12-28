package tr.com.mkk.ksp.instruction.orm;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import java.util.Set;

import javax.persistence.Column;
import javax.persistence.Convert;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;

import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;

import tr.com.mkk.dao.exception.DaoException;
import tr.com.mkk.dao.hibernate.converter.DateStringConverter;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * @author Hibernate CodeGenerator
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "INSTRUCTIONS")
@Where(clause = "RECORD_STATUS='A'")
public class Instruction implements Serializable, Cloneable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -5054410010134042067L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** identifier field */
	@Column(name = "PROCESS_PACKAGE_OID")
	private String processPackageOid;

	/** persistent field */
	@NotNull(message = "[INSTRUCTIONS] tablosundaki [INST_ID] kolonu zorunlu bir alandır.")
	@Column(name = "INST_ID")
	private long instId;

	/** persistent field */
	@NotNull(message = "[INSTRUCTIONS] tablosundaki [INST_SEQ_NO] kolonu zorunlu bir alandır.")
	@Column(name = "INST_SEQ_NO")
	private long instSeqNo;

	/** nullable persistent field */
	@Column(name = "INST_CODE_OID")
	private String instCodeOid;

	/** nullable persistent field */
	@Column(name = "RELATED_MSG_ID_OID")
	private String relatedMessageIdOid;

	/** nullable persistent field */
	@NotNull(message = "[INSTRUCTIONS] tablosundaki [MSG_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MSG_ID_OID")
	private String msgIdOid;

	/** nullable persistent field */
	@NotNull(message = "[INSTRUCTIONS] tablosundaki [MSG_SEQ_NO] kolonu zorunlu bir alandır.")
	@Column(name = "MSG_SEQ_NO")
	private BigDecimal msgSeqNo;

	/** persistent field */
	@NotNull(message = "[INSTRUCTIONS] tablosundaki [INST_DATE] kolonu zorunlu bir alandır.")
	@Column(name = "INST_DATE")
	@Convert(converter = DateStringConverter.class)
	private String instDate;

	/** persistent field */
	@NotNull(message = "[INSTRUCTIONS] tablosundaki [ADD_DEF_CODE_OID] kolonu zorunlu bir alandır.")
	@Column(name = "ADD_DEF_CODE_OID")
	private String addDefCodeOid;

	/** persistent field */
	@Column(name = "CSD_PRIORITY")
	private BigDecimal csdPriority;

	/** nullable persistent field */
	@Column(name = "INST_STAT")
	private String instStat;

	/** nullable persistent field */
	@Column(name = "INST_TIME")
	private String instTime;

	/** nullable persistent field */
	@Column(name = "AMOUNT")
	private BigDecimal amount;

	/** nullable persistent field */
	@Column(name = "REMAINDER")
	private BigDecimal remainder;

	/** nullable persistent field */
	@Column(name = "VL_START_DATE")
	@Convert(converter = DateStringConverter.class)
	private String vlStartDate;

	/** nullable persistent field */
	@Column(name = "VL_START_TIME")
	private String vlStartTime;

	/** nullable persistent field */
	@Column(name = "VL_END_DATE")
	@Convert(converter = DateStringConverter.class)
	private String vlEndDate;

	/** nullable persistent field */
	@Column(name = "VL_END_TIME")
	private String vlEndTime;

	/** nullable persistent field */
	@Column(name = "PIECED")
	private String pieced;

	/** nullable persistent field */
	@Column(name = "PRIORITY")
	private BigDecimal priority;

	/** nullable persistent field */
	@Column(name = "FROM_MBR_ID_OID")
	private String memberByFromMbrIdOid;

	/** nullable persistent field */
	@Column(name = "TO_MBR_ID_OID")
	private String memberByToMbrIdOid;

	/** nullable persistent field */
	@Column(name = "FROM_CSD_ACC_ID_OID")
	private String accountByFromCsdAccIdOid;

	/** nullable persistent field */
	@Column(name = "TO_CSD_ACC_ID_OID")
	private String accountByToCsdAccIdOid;

	/** persistent field */
	@Column(name = "ISIN_MIC_OID")
	private String isinsMicOid;

	/** persistent field */
	@NotNull(message = "[INSTRUCTIONS] tablosundaki [FROM_SUB_ACC_CODE_OID] kolonu zorunlu bir alandır.")
	@Column(name = "FROM_SUB_ACC_CODE_OID")
	private String subAccountByFromSubAccCodeOid;

	/** persistent field */
	@NotNull(message = "[INSTRUCTIONS] tablosundaki [TO_SUB_ACC_CODE_OID] kolonu zorunlu bir alandır.")
	@Column(name = "TO_SUB_ACC_CODE_OID")
	private String subAccountByToSubAccCodeOid;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** persistent field */
	@OneToMany(mappedBy = "instruction", fetch = FetchType.LAZY)
	private Set<Transaction> transactions;

	@Column(name = "PROCESS_WAIT_TIME")
	private String processWaitTime;

	@Column(name = "TRY_COUNT")
	private String tryCount;

	@Column(name = "OP_DATE")
	private Date opDate;

	@Column(name = "IS_ANALYSED")
	private Integer analysed;

	@Column(name = "BYPASS_PRIORITY")
	private String bypassPriority;

	/** full constructor */
	public Instruction(long instId, int instSeqNo, String instCodeOid, String relatedMessageIdOid, String msgIdOid, BigDecimal msgSeqNo,
	        String instDate, String addDefCodeOid, BigDecimal csdPriority, String instStat, String instTime, BigDecimal amount, BigDecimal remainder,
	        String vlStartDate, String vlStartTime, String vlEndDate, String vlEndTime, String pieced, BigDecimal priority,
	        String memberByFromMbrIdOid, String memberByToMbrIdOid, String accountByFromCsdAccIdOid, String accountByToCsdAccIdOid,
	        String isinsMicOid, String subAccountByFromSubAccCodeOid, String subAccountByToSubAccCodeOid, String recordStatus, Set transactions) {
		this.instId = instId;
		this.instSeqNo = instSeqNo;
		this.instCodeOid = instCodeOid;
		this.relatedMessageIdOid = relatedMessageIdOid;
		this.msgIdOid = msgIdOid;
		this.msgSeqNo = msgSeqNo;
		this.instDate = instDate;
		this.addDefCodeOid = addDefCodeOid;
		this.csdPriority = csdPriority;
		this.instStat = instStat;
		this.instTime = instTime;
		this.amount = amount;
		this.remainder = remainder;
		this.vlStartDate = vlStartDate;
		this.vlStartTime = vlStartTime;
		this.vlEndDate = vlEndDate;
		this.vlEndTime = vlEndTime;
		this.pieced = pieced;
		this.priority = priority;
		this.memberByFromMbrIdOid = memberByFromMbrIdOid;
		this.memberByToMbrIdOid = memberByToMbrIdOid;
		this.accountByFromCsdAccIdOid = accountByFromCsdAccIdOid;
		this.accountByToCsdAccIdOid = accountByToCsdAccIdOid;
		this.isinsMicOid = isinsMicOid;
		this.subAccountByFromSubAccCodeOid = subAccountByFromSubAccCodeOid;
		this.subAccountByToSubAccCodeOid = subAccountByToSubAccCodeOid;
		this.recordStatus = recordStatus;
		this.transactions = transactions;
	}

	/** default constructor */
	public Instruction() {
	}

	/** minimal constructor */
	public Instruction(long instId, int instSeqNo, String instDate, String addDefCodeOid, BigDecimal csdPriority, String isinsMicOid,
	        String subAccountByFromSubAccCodeOid, String subAccountByToSubAccCodeOid, Set transactions) {
		this.instId = instId;
		this.instSeqNo = instSeqNo;
		this.instDate = instDate;
		this.addDefCodeOid = addDefCodeOid;
		this.csdPriority = csdPriority;
		this.isinsMicOid = isinsMicOid;
		this.subAccountByFromSubAccCodeOid = subAccountByFromSubAccCodeOid;
		this.subAccountByToSubAccCodeOid = subAccountByToSubAccCodeOid;
		this.transactions = transactions;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getProcessPackageOid() {
		return processPackageOid;
	}

	public void setProcessPackageOid(String processPackageOid) {
		this.processPackageOid = processPackageOid;
	}

	public long getInstId() {
		return this.instId;
	}

	public void setInstId(long instId) {
		this.instId = instId;
	}

	public long getInstSeqNo() {
		return this.instSeqNo;
	}

	public void setInstSeqNo(long instSeqNo) {
		this.instSeqNo = instSeqNo;
	}

	public String getInstCodeOid() {
		return this.instCodeOid;
	}

	public void setInstCodeOid(String instCodeOid) {
		this.instCodeOid = instCodeOid;
	}

	public String getRelatedMessageIdOid() {
		return this.relatedMessageIdOid;
	}

	public void setRelatedMessageIdOid(String relatedMessageIdOid) {
		this.relatedMessageIdOid = relatedMessageIdOid;
	}

	public String getMsgIdOid() {
		return this.msgIdOid;
	}

	public void setMsgIdOid(String msgIdOid) {
		this.msgIdOid = msgIdOid;
	}

	public BigDecimal getMsgSeqNo() {
		return this.msgSeqNo;
	}

	public void setMsgSeqNo(BigDecimal msgSeqNo) {
		this.msgSeqNo = msgSeqNo;
	}

	public String getInstDate() {
		return this.instDate;
	}

	public void setInstDate(String instDate) {
		this.instDate = instDate;
	}

	public String getAddDefCodeOid() {
		return this.addDefCodeOid;
	}

	public void setAddDefCodeOid(String addDefCodeOid) {
		this.addDefCodeOid = addDefCodeOid;
	}

	public BigDecimal getCsdPriority() {
		return this.csdPriority;
	}

	public void setCsdPriority(BigDecimal csdPriority) {
		this.csdPriority = csdPriority;
	}

	public String getInstStat() {
		return this.instStat;
	}

	public void setInstStat(String instStat) {
		this.instStat = instStat;
	}

	public void setInstStatWithLog(String messageOid, String instStat) throws DaoException {
		InstructionLog instLog = new InstructionLog();
		instLog.setInstructionOid(this.objid);
		instLog.setMessageOid(messageOid);
		instLog.setNewInstStat(instStat);
		instLog.setOldInstStat(this.instStat);
		instLog.setOpDate(new Date());
		HibernateUtil.getSession().save(instLog);
		this.instStat = instStat;
	}

	public String getInstTime() {
		return this.instTime;
	}

	public void setInstTime(String instTime) {
		this.instTime = instTime;
	}

	public BigDecimal getAmount() {
		return this.amount;
	}

	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}

	public BigDecimal getRemainder() {
		return this.remainder;
	}

	public void setRemainder(BigDecimal remainder) {
		this.remainder = remainder;
	}

	public String getVlStartDate() {
		return this.vlStartDate;
	}

	public void setVlStartDate(String vlStartDate) {
		this.vlStartDate = vlStartDate;
	}

	public String getVlStartTime() {
		return this.vlStartTime;
	}

	public void setVlStartTime(String vlStartTime) {
		this.vlStartTime = vlStartTime;
	}

	public String getVlEndDate() {
		return this.vlEndDate;
	}

	public void setVlEndDate(String vlEndDate) {
		this.vlEndDate = vlEndDate;
	}

	public String getVlEndTime() {
		return this.vlEndTime;
	}

	public void setVlEndTime(String vlEndTime) {
		this.vlEndTime = vlEndTime;
	}

	public String getPieced() {
		return this.pieced;
	}

	public void setPieced(String pieced) {
		this.pieced = pieced;
	}

	public BigDecimal getPriority() {
		return this.priority;
	}

	public void setPriority(BigDecimal priority) {
		this.priority = priority;
	}

	public String getMemberByFromMbrIdOid() {
		return this.memberByFromMbrIdOid;
	}

	public void setMemberByFromMbrIdOid(String memberByFromMbrIdOid) {
		this.memberByFromMbrIdOid = memberByFromMbrIdOid;
	}

	public String getMemberByToMbrIdOid() {
		return this.memberByToMbrIdOid;
	}

	public void setMemberByToMbrIdOid(String memberByToMbrIdOid) {
		this.memberByToMbrIdOid = memberByToMbrIdOid;
	}

	public String getAccountByFromCsdAccIdOid() {
		return this.accountByFromCsdAccIdOid;
	}

	public void setAccountByFromCsdAccIdOid(String accountByFromCsdAccIdOid) {
		this.accountByFromCsdAccIdOid = accountByFromCsdAccIdOid;
	}

	public String getAccountByToCsdAccIdOid() {
		return this.accountByToCsdAccIdOid;
	}

	public void setAccountByToCsdAccIdOid(String accountByToCsdAccIdOid) {
		this.accountByToCsdAccIdOid = accountByToCsdAccIdOid;
	}

	public String getIsinsMicOid() {
		return this.isinsMicOid;
	}

	public void setIsinsMicOid(String isinsMicOid) {
		this.isinsMicOid = isinsMicOid;
	}

	public String getSubAccountByFromSubAccCodeOid() {
		return this.subAccountByFromSubAccCodeOid;
	}

	public void setSubAccountByFromSubAccCodeOid(String subAccountByFromSubAccCodeOid) {
		this.subAccountByFromSubAccCodeOid = subAccountByFromSubAccCodeOid;
	}

	public String getSubAccountByToSubAccCodeOid() {
		return this.subAccountByToSubAccCodeOid;
	}

	public void setSubAccountByToSubAccCodeOid(String subAccountByToSubAccCodeOid) {
		this.subAccountByToSubAccCodeOid = subAccountByToSubAccCodeOid;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public Set getTransactions() {
		return this.transactions;
	}

	public void setTransactions(Set transactions) {
		this.transactions = transactions;
	}

	public String getProcessWaitTime() {
		return processWaitTime;
	}

	public void setProcessWaitTime(String processWaitTime) {
		this.processWaitTime = processWaitTime;
	}

	public String getTryCount() {
		return tryCount;
	}

	public void setTryCount(String tryCount) {
		this.tryCount = tryCount;
	}

	public Date getOpDate() {
		return opDate;
	}

	public void setOpDate(Date opDate) {
		this.opDate = opDate;
	}

	public Integer getAnalysed() {
		return analysed;
	}

	public void setAnalysed(Integer analysed) {
		this.analysed = analysed;
	}

	public String getBypassPriority() {
		return bypassPriority;
	}

	public void setBypassPriority(String bypassPriority) {
		this.bypassPriority = bypassPriority;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof Instruction))
			return false;
		Instruction castOther = (Instruction) other;
		return new EqualsBuilder()
		        .append(this.getObjid(), castOther.getObjid())
		        .isEquals();
	}

	public int hashCode() {
		return new HashCodeBuilder()
		        .append(getObjid())
		        .toHashCode();
	}

	public Object clone() {
		try {
			return super.clone();
		}
		catch (CloneNotSupportedException e) {
			MkkLogger.log(MkkLevel.WARN," clone >> Method failed but ignored: "+e.getMessage());
		}
		return null;
	}

}
