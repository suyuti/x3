package tr.com.mkk.ksp.securities.orm;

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

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "VOTING_RIGHT_ENTRIES")
@Where(clause = "RECORD_STATUS='A'")
public class VotingRightEntries implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "APP_MSG_ID_OID")
	private String appMsgIdOid;

	@Column(name = "ENTRY_MSG_ID_OID")
	private String entryMsgIdOid;

	@NotNull(message = "[VOTING_RIGHT_ENTRIES] tablosundaki [ISIN] kolonu zorunlu bir alandır.")
	@Column(name = "ISIN")
	private String isin;

	@NotNull(message = "[VOTING_RIGHT_ENTRIES] tablosundaki [MBR_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MBR_ID_OID")
	private String mbrIdOid;

	@Column(name = "VOTING_RIGHT_VALUE")
	private BigDecimal votingRightValue;

	@Column(name = "OP_STAT")
	private String opStat;

	/** default constructor */
	public VotingRightEntries() {
	}

	/**
	 * @return Returns the appMsgIdOid.
	 */
	public String getAppMsgIdOid() {
		return appMsgIdOid;
	}

	/**
	 * @param appMsgIdOid The appMsgIdOid to set.
	 */
	public void setAppMsgIdOid(String appMsgIdOid) {
		this.appMsgIdOid = appMsgIdOid;
	}

	/**
	 * @return Returns the entMsgIdOid.
	 */
	public String getEntryMsgIdOid() {
		return entryMsgIdOid;
	}

	/**
	 * @param entMsgIdOid The entMsgIdOid to set.
	 */
	public void setEntryMsgIdOid(String entMsgIdOid) {
		this.entryMsgIdOid = entMsgIdOid;
	}

	/**
	 * @return Returns the isinMicOid.
	 */
	public String getIsin() {
		return isin;
	}

	/**
	 * @param isinMicOid The isinMicOid to set.
	 */
	public void setIsin(String isin) {
		this.isin = isin;
	}

	/**
	 * @return Returns the nomBearer.
	 */
	public String getMbrIdOid() {
		return mbrIdOid;
	}

	/**
	 * @param nomBearer The nomBearer to set.
	 */
	public void setMbrIdOid(String mbrIdOid) {
		this.mbrIdOid = mbrIdOid;
	}

	/**
	 * @return Returns the objid.
	 */
	public String getObjid() {
		return objid;
	}

	/**
	 * @param objid The objid to set.
	 */
	public void setObjid(String objid) {
		this.objid = objid;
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
	public BigDecimal getVotingRightValue() {
		return votingRightValue;
	}

	/**
	 * @param recordStatus The recordStatus to set.
	 */
	public void setVotingRightValue(BigDecimal votingRightValue) {
		this.votingRightValue = votingRightValue;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof VotingRightEntries))
			return false;
		VotingRightEntries castOther = (VotingRightEntries) other;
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