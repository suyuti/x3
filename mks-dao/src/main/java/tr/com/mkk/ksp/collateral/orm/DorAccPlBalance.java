package tr.com.mkk.ksp.collateral.orm;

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
@Table(name = "DOR_ACC_PL_BALANCE")
@Where(clause = "RECORD_STATUS='A'")
public class DorAccPlBalance implements Serializable {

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
	@NotNull(message = "[DOR_ACC_PL_BALANCE] tablosundaki [PL_BALANCE] kolonu zorunlu bir alandır.")
	@Column(name = "PL_BALANCE")
	private BigDecimal plBalance;

	/** nullable persistent field */
	@NotNull(message = "[DOR_ACC_PL_BALANCE] tablosundaki [DOR_ACC_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "DOR_ACC_ID_OID")
	private String dorAccOid;

	/** nullable persistent field */
	@NotNull(message = "[DOR_ACC_PL_BALANCE] tablosundaki [PL_BALANCE_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "PL_BALANCE_ID_OID")
	private String plBalanceOid;

	/** nullable persistent field */
	@NotNull(message = "[DOR_ACC_PL_BALANCE] tablosundaki [PL_RCV_SUB_ACC_CODE_OID] kolonu zorunlu bir alandır.")
	@Column(name = "PL_RCV_SUB_ACC_CODE_OID")
	private String plRcvSubAccOid;

	/** nullable persistent field */
	@NotNull(message = "[DOR_ACC_PL_BALANCE] tablosundaki [OP_STAT] kolonu zorunlu bir alandır.")
	@Column(name = "OP_STAT")
	private String opStat;

	/** nullable persistent field */
	@Column(name = "CANCEL_MSG_ID_OID")
	private String cancelMsgOid;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** full constructor */
	public DorAccPlBalance(BigDecimal plBalance, String balDate, String recordStatus,
	        String dorAccOid, String plBalanceOid, String plRcvSubAccOid, String opStat) {

		this.plBalance = plBalance;
		this.recordStatus = recordStatus;
		this.dorAccOid = dorAccOid;
		this.plBalanceOid = plBalanceOid;
		this.plRcvSubAccOid = plRcvSubAccOid;
		this.opStat = opStat;
	}

	/** default constructor */
	public DorAccPlBalance() {
	}

	/** minimal constructor */
	public DorAccPlBalance(String dorAccOid, String plBalanceOid, String plRcvSubAccOid, String opStat, BigDecimal plBalance) {
		this.dorAccOid = dorAccOid;
		this.plBalanceOid = plBalanceOid;
		this.plRcvSubAccOid = plRcvSubAccOid;
		this.opStat = opStat;
		this.plBalance = plBalance;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	/**
	 * @return Returns the cancelMsgOid.
	 */
	public String getCancelMsgOid() {
		return cancelMsgOid;
	}

	/**
	 * @param cancelMsgOid The cancelMsgOid to set.
	 */
	public void setCancelMsgOid(String cancelMsgOid) {
		this.cancelMsgOid = cancelMsgOid;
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
	 * @return Returns the plBalanceOid.
	 */
	public String getPlBalanceOid() {
		return plBalanceOid;
	}

	/**
	 * @param plBalanceOid The plBalanceOid to set.
	 */
	public void setPlBalanceOid(String plBalanceOid) {
		this.plBalanceOid = plBalanceOid;
	}

	/**
	 * @return Returns the plRcvSubAccOid.
	 */
	public String getPlRcvSubAccOid() {
		return plRcvSubAccOid;
	}

	/**
	 * @param plRcvSubAccOid The plRcvSubAccOid to set.
	 */
	public void setPlRcvSubAccOid(String plRcvSubAccOid) {
		this.plRcvSubAccOid = plRcvSubAccOid;
	}

	public BigDecimal getPlBalance() {
		return this.plBalance;
	}

	public void setPlBalance(BigDecimal plBalance) {
		this.plBalance = plBalance;
	}

	public String getRecordStatus() {
		return this.recordStatus;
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
		if (!(other instanceof DorAccPlBalance))
			return false;
		DorAccPlBalance castOther = (DorAccPlBalance) other;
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
