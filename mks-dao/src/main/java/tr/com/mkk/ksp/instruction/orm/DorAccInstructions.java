package tr.com.mkk.ksp.instruction.orm;

import java.io.Serializable;
import java.math.BigDecimal;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;

import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;
import org.apache.commons.lang3.builder.ToStringBuilder;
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
@Table(name = "DOR_ACC_INSTRUCTIONS")
@Where(clause = "RECORD_STATUS='A'")
public class DorAccInstructions implements Serializable {

	private static final long serialVersionUID = 1L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[DOR_ACC_INSTRUCTIONS] tablosundaki [DOR_ACC_OID] kolonu zorunlu bir alandır.")
	@Column(name = "DOR_ACC_OID")
	private String dorAccOid;

	@NotNull(message = "[DOR_ACC_INSTRUCTIONS] tablosundaki [INST_OID] kolonu zorunlu bir alandır.")
	@Column(name = "INST_OID")
	private String instOid;

	@NotNull(message = "[DOR_ACC_INSTRUCTIONS] tablosundaki [INST_STAT] kolonu zorunlu bir alandır.")
	@Column(name = "INST_STAT")
	private String instStat;

	@NotNull(message = "[DOR_ACC_INSTRUCTIONS] tablosundaki [REMAINDER] kolonu zorunlu bir alandır.")
	@Column(name = "REMAINDER")
	private BigDecimal remainder;

	@NotNull(message = "[DOR_ACC_INSTRUCTIONS] tablosundaki [OP_STAT] kolonu zorunlu bir alandır.")
	@Column(name = "OP_STAT")
	private String opStat;

	@Column(name = "CANCEL_MSG_OID")
	private String cancelMsgIdOid;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** default constructor */
	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	/**
	 * @return Returns the cancelMsgIdOid.
	 */
	public String getCancelMsgIdOid() {
		return cancelMsgIdOid;
	}

	/**
	 * @param cancelMsgIdOid The cancelMsgIdOid to set.
	 */
	public void setCancelMsgIdOid(String cancelMsgIdOid) {
		this.cancelMsgIdOid = cancelMsgIdOid;
	}

	/**
	 * @return Returns the dorAccOid.
	 */
	public String getDorAccOid() {
		return dorAccOid;
	}

	/**
	 * @param dorAccOid The dorAccOid to set.
	 */
	public void setDorAccOid(String dorAccOid) {
		this.dorAccOid = dorAccOid;
	}

	/**
	 * @return Returns the instOid.
	 */
	public String getInstOid() {
		return instOid;
	}

	/**
	 * @param instOid The instOid to set.
	 */
	public void setInstOid(String instOid) {
		this.instOid = instOid;
	}

	/**
	 * @return Returns the instStat.
	 */
	public String getInstStat() {
		return instStat;
	}

	/**
	 * @param instStat The instStat to set.
	 */
	public void setInstStat(String instStat) {
		this.instStat = instStat;
	}

	/**
	 * @return Returns the opStat.
	 */
	public String getOpStat() {
		return opStat;
	}

	/**
	 * @param opStat The opStat to set.
	 */
	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}

	/**
	 * @return Returns the recordStatus.
	 */
	public String getRecordStatus() {
		return recordStatus;
	}

	/**
	 * @param recordStatus The recordStatus to set.
	 */
	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	/**
	 * @return Returns the remainder.
	 */
	public BigDecimal getRemainder() {
		return remainder;
	}

	/**
	 * @param remainder The remainder to set.
	 */
	public void setRemainder(BigDecimal remainder) {
		this.remainder = remainder;
	}

	public DorAccInstructions() {
	}

	public DorAccInstructions(String dorAccOid, String instOid,
	        String insStat, String opStat,
	        BigDecimal remainder) {
		this.dorAccOid = dorAccOid;
		this.instOid = instOid;
		this.instStat = insStat;
		this.opStat = opStat;
		this.remainder = remainder;
	}

	public boolean equals(Object other) {
		if (!(other instanceof DorAccInstructions))
			return false;
		DorAccInstructions castOther = (DorAccInstructions) other;
		return new EqualsBuilder()
		        .append(this.getObjid(), castOther.getObjid())
		        .isEquals();
	}

	public int hashCode() {
		return new HashCodeBuilder()
		        .append(getObjid())
		        .toHashCode();
	}

	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}
}
