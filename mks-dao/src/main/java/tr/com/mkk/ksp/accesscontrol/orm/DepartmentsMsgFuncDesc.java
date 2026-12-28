package tr.com.mkk.ksp.accesscontrol.orm;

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

/**
 * @author Hibernate CodeGenerator
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "DEPT_MSG_FUNC_DESC")
@Where(clause = "RECORD_STATUS='A'")
public class DepartmentsMsgFuncDesc implements Serializable {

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

	@Column(name = "MSG_ID_OID")
	private String msgIdOid;

	@Column(name = "UPDATE_MSG_ID_OID")
	private String updateMsgIdOid;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@Column(name = "ENTRY_MSG_ID_OID")
	private String entryMsgIdOid;

	@Column(name = "TIME_LIMIT")
	private BigDecimal timeLimit;

	@Column(name = "AP_FLAG")
	private String apFlag;

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String string) {
		this.recordStatus = string;
	}

	public String getMsgIdOid() {
		return this.msgIdOid;
	}

	public void setMsgIdOid(String msgIdOid) {
		this.msgIdOid = msgIdOid;
	}

	public String getEntryMsgIdOid() {
		return this.entryMsgIdOid;
	}

	public void setEntryMsgIdOid(String entryMsgIdOid) {
		this.entryMsgIdOid = entryMsgIdOid;
	}

	public MsgFunction getMsgFunction() {
		return this.msgFunction;
	}

	public void setMsgFunction(MsgFunction msgFunction) {
		this.msgFunction = msgFunction;
	}

	public Department getDepartment() {
		return this.department;
	}

	public void setDepartment(Department department) {
		this.department = department;
	}

	public BigDecimal getTimeLimit() {
		return timeLimit;
	}

	public void setTimeLimit(BigDecimal timeLimit) {
		this.timeLimit = timeLimit;
	}

	public String getApFlag() {
		return apFlag;
	}

	public void setApFlag(String apFlag) {
		this.apFlag = apFlag;
	}

	public String getUpdateMsgIdOid() {
		return updateMsgIdOid;
	}

	public void setUpdateMsgIdOid(String updateMsgIdOid) {
		this.updateMsgIdOid = updateMsgIdOid;
	}

}