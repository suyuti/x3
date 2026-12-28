package tr.com.mkk.ksp.accesscontrol.orm;

import java.io.Serializable;
import java.math.BigDecimal;

import javax.persistence.Column;
import javax.persistence.Convert;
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

import tr.com.mkk.dao.hibernate.converter.DateStringConverter;
import tr.com.mkk.ksp.common.orm.Message;

/**
 * @author Hibernate CodeGenerator
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "DEPT_MSG_FUNC_DESC_ENTRIES")
@Where(clause = "RECORD_STATUS='A'")
public class DepartmentsMsgFuncDescEntries implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "DEPARTMENT_OID")
	private Department department;

	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "MSG_FUNC_OID")
	private MsgFunction msgFunction;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "DEPT_MSG_FUNC_OID")
	private DepartmentsMsgFuncDesc deptMsgFunctionDesc;

	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "ENTRANCE_MSG_ID_OID")
	private Message entryMessage;

	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "APPR_REJCT_MSG_ID_OID")
	private Message apprRjctMessage;

	@Column(name = "TIME_LIMIT")
	private BigDecimal timeLimit;

	@Column(name = "OP_STAT")
	private String opStat;

	@Column(name = "OP_TYPE")
	private String opType;

	@Column(name = "OP_DATE")
	@Convert(converter = DateStringConverter.class)
	private String opDate;

	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public Department getDepartment() {
		return department;
	}

	public void setDepartment(Department department) {
		this.department = department;
	}

	public MsgFunction getMsgFunction() {
		return msgFunction;
	}

	public void setMsgFunction(MsgFunction msgFunction) {
		this.msgFunction = msgFunction;
	}

	public String getRecordStatus() {
		return recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public DepartmentsMsgFuncDesc getDeptMsgFunctionDesc() {
		return deptMsgFunctionDesc;
	}

	public void setDeptMsgFunctionDesc(DepartmentsMsgFuncDesc deptMsgFunctionDesc) {
		this.deptMsgFunctionDesc = deptMsgFunctionDesc;
	}

	public Message getEntryMessage() {
		return entryMessage;
	}

	public void setEntryMessage(Message entryMessage) {
		this.entryMessage = entryMessage;
	}

	public Message getApprRjctMessage() {
		return apprRjctMessage;
	}

	public void setApprRjctMessage(Message apprRjctMessage) {
		this.apprRjctMessage = apprRjctMessage;
	}

	public BigDecimal getTimeLimit() {
		return timeLimit;
	}

	public void setTimeLimit(BigDecimal timeLimit) {
		this.timeLimit = timeLimit;
	}

	public String getOpStat() {
		return opStat;
	}

	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}

	public String getOpType() {
		return opType;
	}

	public void setOpType(String opType) {
		this.opType = opType;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public String getOpDate() {
		return opDate;
	}

	public void setOpDate(String opDate) {
		this.opDate = opDate;
	}

}