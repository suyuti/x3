package tr.com.mkk.ksp.securities.orm;

import java.io.Serializable;
import java.util.Date;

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
@Table(name = "SEC_NOM_BEARER_ENTRIES")
@Where(clause = "RECORD_STATUS='A'")
public class SecNomBearerEntry implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[SEC_NOM_BEARER_ENTRIES] tablosundaki [ISIN_MIC_OID] kolonu zorunlu bir alandır.")
	@Column(name = "ISIN_MIC_OID")
	private String isinMicOid;

	@NotNull(message = "[SEC_NOM_BEARER_ENTRIES] tablosundaki [NOM_BEARER] kolonu zorunlu bir alandır.")
	@Column(name = "NOM_BEARER")
	private String nomBearer;

	@Column(name = "MIX_DATE")
	private Date mixDate;

	@NotNull(message = "[SEC_NOM_BEARER_ENTRIES] tablosundaki [ENTRY_MSG_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "ENTRY_MSG_ID_OID")
	private String entMsgIdOid;

	@Column(name = "APPROVE_MSG_ID_OID")
	private String appMsgIdOid;

	@NotNull(message = "[SEC_NOM_BEARER_ENTRIES] tablosundaki [OP_STAT] kolonu zorunlu bir alandır.")
	@Column(name = "OP_STAT")
	private String opStat;

	/** default constructor */
	public SecNomBearerEntry() {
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
	public String getEntMsgIdOid() {
		return entMsgIdOid;
	}

	/**
	 * @param entMsgIdOid The entMsgIdOid to set.
	 */
	public void setEntMsgIdOid(String entMsgIdOid) {
		this.entMsgIdOid = entMsgIdOid;
	}

	/**
	 * @return Returns the isinMicOid.
	 */
	public String getIsinMicOid() {
		return isinMicOid;
	}

	/**
	 * @param isinMicOid The isinMicOid to set.
	 */
	public void setIsinMicOid(String isinMicOid) {
		this.isinMicOid = isinMicOid;
	}

	/**
	 * @return Returns the karisimTarihi.
	 */
	public Date getMixDate() {
		return mixDate;
	}

	/**
	 * @param karisimTarihi The karisimTarihi to set.
	 */
	public void setMixDate(Date mixDate) {
		this.mixDate = mixDate;
	}

	/**
	 * @return Returns the nomBearer.
	 */
	public String getNomBearer() {
		return nomBearer;
	}

	/**
	 * @param nomBearer The nomBearer to set.
	 */
	public void setNomBearer(String nomBearer) {
		this.nomBearer = nomBearer;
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

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof SecNomBearerEntry))
			return false;
		SecNomBearerEntry castOther = (SecNomBearerEntry) other;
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