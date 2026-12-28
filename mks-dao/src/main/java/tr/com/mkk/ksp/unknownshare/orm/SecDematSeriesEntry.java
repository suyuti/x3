package tr.com.mkk.ksp.unknownshare.orm;

import java.io.Serializable;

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
@Table(name = "SEC_DEMAT_SERIES_ENTRY")
@Where(clause = "RECORD_STATUS='A'")
public class SecDematSeriesEntry implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[SEC_DEMAT_SERIES_ENTRY] tablosundaki [MSG_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MSG_ID_OID")
	private String msgIdOid;

	@Column(name = "CANCEL_MSG_ID_OID")
	private String cancelMsgIdOid;

	@NotNull(message = "[SEC_DEMAT_SERIES_ENTRY] tablosundaki [ISIN_MIC_OID] kolonu zorunlu bir alandır.")
	@Column(name = "ISIN_MIC_OID")
	private String isinMicOid;

	@NotNull(message = "[SEC_DEMAT_SERIES_ENTRY] tablosundaki [SERIES] kolonu zorunlu bir alandır.")
	@Column(name = "SERIES")
	private String tertip;

	@NotNull(message = "[SEC_DEMAT_SERIES_ENTRY] tablosundaki [OP_STAT] kolonu zorunlu bir alandır.")
	@Column(name = "OP_STAT")
	private String opStat;

	@NotNull(message = "[SEC_DEMAT_SERIES_ENTRY] tablosundaki [ISSUER_MBR_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "ISSUER_MBR_ID_OID")
	private String issuerMbrOid;

	/** default constructor */
	public SecDematSeriesEntry() {
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getMsgIdOid() {
		return this.msgIdOid;
	}

	public void setMsgIdOid(String msgIdOid) {
		this.msgIdOid = msgIdOid;
	}

	public String getIsinMicOid() {
		return this.isinMicOid;
	}

	public void setIsinMicOid(String isinMicOid) {
		this.isinMicOid = isinMicOid;
	}

	public String getOpStat() {
		return this.opStat;
	}

	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}

	/**
	 * @return Returns the issuerMbrOid.
	 */
	public String getIssuerMbrOid() {
		return issuerMbrOid;
	}

	/**
	 * @param issuerMbrOid The issuerMbrOid to set.
	 */
	public void setIssuerMbrOid(String issuerMbrOid) {
		this.issuerMbrOid = issuerMbrOid;
	}

	public String getTertip() {
		return tertip;
	}

	public void setTertip(String tertip) {
		this.tertip = tertip;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof SecDematSeriesEntry))
			return false;
		SecDematSeriesEntry castOther = (SecDematSeriesEntry) other;
		return new EqualsBuilder()
		        .append(this.getObjid(), castOther.getObjid())
		        .isEquals();
	}

	public int hashCode() {
		return new HashCodeBuilder()
		        .append(getObjid())
		        .toHashCode();
	}

	public String getCancelMsgIdOid() {
		return cancelMsgIdOid;
	}

	public void setCancelMsgIdOid(String cancelMsgIdOid) {
		this.cancelMsgIdOid = cancelMsgIdOid;
	}

}
