package tr.com.mkk.ksp.instruction.orm;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;

import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;

import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * @author Hibernate CodeGenerator
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "INST_STAT_LOGS")
@Where(clause = "RECORD_STATUS='A'")
public class InstructionLog implements Serializable, Cloneable {

	private static final long serialVersionUID = -5054410010134042067L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "INSTRUCTION_OID")
	private String instructionOid;

	@Column(name = "MESSAGE_OID")
	private String messageOid;

	@Column(name = "OLD_INST_STAT")
	private String oldInstStat;

	@Column(name = "NEW_INST_STAT")
	private String newInstStat;

	@Column(name = "OP_DATE")
	private Date opDate;

	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getInstructionOid() {
		return instructionOid;
	}

	public void setInstructionOid(String instructionOid) {
		this.instructionOid = instructionOid;
	}

	public String getMessageOid() {
		return messageOid;
	}

	public void setMessageOid(String messageOid) {
		this.messageOid = messageOid;
	}

	public String getOldInstStat() {
		return oldInstStat;
	}

	public void setOldInstStat(String oldInstStat) {
		this.oldInstStat = oldInstStat;
	}

	public String getNewInstStat() {
		return newInstStat;
	}

	public void setNewInstStat(String newInstStat) {
		this.newInstStat = newInstStat;
	}

	public Date getOpDate() {
		return opDate;
	}

	public void setOpDate(Date opDate) {
		this.opDate = opDate;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof InstructionLog))
			return false;
		InstructionLog castOther = (InstructionLog) other;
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
