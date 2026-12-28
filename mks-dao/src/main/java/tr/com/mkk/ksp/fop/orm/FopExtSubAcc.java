package tr.com.mkk.ksp.fop.orm;

import java.io.Serializable;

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

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "FOP_EXT_SUB_ACCS")
@Where(clause = "RECORD_STATUS='A'")
public class FopExtSubAcc implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "MBR_ID_OID")
	private String mbrIdOid;

	@Column(name = "FOP_EXT_SUB_ACC_CODE")
	private String fopExtSubAccCode;

	@Column(name = "FOP_EXT_ACC_OID")
	private String fopExtAccOid;

	/** default constructor */
	public FopExtSubAcc() {
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getMbrIdOid() {
		return mbrIdOid;
	}

	public void setMbrIdOid(String mbrIdOid) {
		this.mbrIdOid = mbrIdOid;
	}

	public String getFopExtSubAccCode() {
		return fopExtSubAccCode;
	}

	public void setFopExtSubAccCode(String fopExtSubAccCode) {
		this.fopExtSubAccCode = fopExtSubAccCode;
	}

	public String getFopExtAccOid() {
		return fopExtAccOid;
	}

	public void setFopExtAccOid(String fopExtAccOid) {
		this.fopExtAccOid = fopExtAccOid;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof FopExtSubAcc))
			return false;
		FopExtSubAcc castOther = (FopExtSubAcc) other;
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
