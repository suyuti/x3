package tr.com.mkk.ksp.accesscontrol.orm;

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
@Table(name = "DEPT_MSG_AUTH")
@Where(clause = "RECORD_STATUS='A'")
public class DeptMsgAut implements Serializable {

	private static final long serialVersionUID = 1L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "DEPARTMENT_OID")
	private Department department;
	
	/** persistent field */
	@ManyToOne(optional = false)
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "MSG_FUNCTION_OID")
	private MsgFunction msgFunction;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;



	public DeptMsgAut(Department department, MsgFunction msgFunction, String recordStatus) {
		super();
		this.department = department;
		this.msgFunction = msgFunction;
		this.recordStatus = recordStatus;
	}

	/** default constructor */
	public DeptMsgAut() {
	}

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

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

}