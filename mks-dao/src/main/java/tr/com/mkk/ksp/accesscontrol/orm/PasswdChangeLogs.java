package tr.com.mkk.ksp.accesscontrol.orm;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;

/**
 * @author Hibernate CodeGenerator
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "PASSWD_CHANGE_LOGS")
@Where(clause = "RECORD_STATUS='A'")
public class PasswdChangeLogs implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** nullable persistent field */
	@Column(name = "USERCODE")
	private String userCode;

	/** nullable persistent field */
	@Column(name = "NAME")
	private String name;

	@Column(name = "MODULE")
	private String module;

	@Column(name = "REGISTRY_NO")
	private String regNo;

	@Column(name = "MSG_ID_OID")
	private String msgIdOid;

	/** nullable persistent field */
	@Column(name = "CHANGE_DATE")
	private Date changeDate;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	public PasswdChangeLogs() {

	}

	public PasswdChangeLogs(String userCode, String regNo, String name, String module, Date changeDate, String msgIdOid) {
		this.userCode = userCode;
		this.regNo = regNo;
		this.module = module;
		this.name = name;
		this.msgIdOid = msgIdOid;
		this.changeDate = changeDate;
	}

	public Date getChangeDate() {
		return changeDate;
	}

	public void setChangeDate(Date changeDate) {
		this.changeDate = changeDate;
	}

	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getRecordStatus() {
		return recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String getUserCode() {
		return userCode;
	}

	public void setUserCode(String userCode) {
		this.userCode = userCode;
	}

	public String getModule() {
		return module;
	}

	public void setModule(String module) {
		this.module = module;
	}

	public String getMsgIdOid() {
		return msgIdOid;
	}

	public void setMsgIdOid(String msgIdOid) {
		this.msgIdOid = msgIdOid;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getRegNo() {
		return regNo;
	}

	public void setRegNo(String regNo) {
		this.regNo = regNo;
	}

}
