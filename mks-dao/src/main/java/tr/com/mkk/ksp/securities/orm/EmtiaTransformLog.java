package tr.com.mkk.ksp.securities.orm;

import java.io.Serializable;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;

import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.Fetch;
import org.hibernate.annotations.FetchMode;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "EMTIA_TRANSFORM_LOGS")
@Where(clause = "RECORD_STATUS='A'")
public class EmtiaTransformLog implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[EMTIA_TRANSFORMS] tablosundaki [MSG_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MSG_ID_OID")
	private String msgIdOid;

	@Column(name = "OLD_OP_STAT")
	private String oldOpStat;

	@Column(name = "NEW_OP_STAT")
	private String newOpStat;

	@ManyToOne(optional = false, cascade = { CascadeType.DETACH })
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "EMTIA_TRANS_OID")
	private EmtiaTransform emtiaTransform;

	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getMsgIdOid() {
		return msgIdOid;
	}

	public void setMsgIdOid(String msgIdOid) {
		this.msgIdOid = msgIdOid;
	}

	public String getOldOpStat() {
		return oldOpStat;
	}

	public void setOldOpStat(String oldOpStat) {
		this.oldOpStat = oldOpStat;
	}

	public String getNewOpStat() {
		return newOpStat;
	}

	public void setNewOpStat(String newOpStat) {
		this.newOpStat = newOpStat;
	}

	public EmtiaTransform getEmtiaTransform() {
		return emtiaTransform;
	}

	public void setEmtiaTransform(EmtiaTransform emtiaTransform) {
		this.emtiaTransform = emtiaTransform;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof EmtiaTransformLog))
			return false;

		EmtiaTransformLog castOther = (EmtiaTransformLog) other;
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