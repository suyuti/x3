package tr.com.mkk.ksp.trade.orm;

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
@Table(name = "II_CI_POLICY")
@Where(clause = "RECORD_STATUS='A'")
public class IiCiPolicy implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	@Column(name = "OBJID")
	private String oid;

	@NotNull(message = "[II_CI_POLICY] tablosundaki [CSD_ACC_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "CSD_ACC_ID_OID")
	private String csdAccIdOid;

	@Column(name = "AUTO_TRANS")
	private String autoTrans;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@NotNull(message = "[II_CI_POLICY] tablosundaki [FOR_MBR_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "FOR_MBR_ID_OID")
	private String memberByForMbrIdOid;

	@NotNull(message = "[II_CI_POLICY] tablosundaki [MBR_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MBR_ID_OID")
	private String memberByMbrIdOid;

	/** full constructor */
	public IiCiPolicy(String csdAccIdOid, String autoTrans, String recordStatus, String memberByForMbrIdOid, String memberByMbrIdOid) {
		this.csdAccIdOid = csdAccIdOid;
		this.autoTrans = autoTrans;
		this.recordStatus = recordStatus;
		this.memberByForMbrIdOid = memberByForMbrIdOid;
		this.memberByMbrIdOid = memberByMbrIdOid;
	}

	/** default constructor */
	public IiCiPolicy() {
	}

	/** minimal constructor */
	public IiCiPolicy(String csdAccIdOid) {
		this.csdAccIdOid = csdAccIdOid;
	}

	public String getOid() {
		return this.oid;
	}

	public void setOid(String oid) {
		this.oid = oid;
	}

	public String getCsdAccIdOid() {
		return this.csdAccIdOid;
	}

	public void setCsdAccIdOid(String csdAccIdOid) {
		this.csdAccIdOid = csdAccIdOid;
	}

	public String getAutoTrans() {
		return this.autoTrans;
	}

	public void setAutoTrans(String autoTrans) {
		this.autoTrans = autoTrans;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String getMemberByForMbrIdOid() {
		return this.memberByForMbrIdOid;
	}

	public void setMemberByForMbrIdOid(String memberByForMbrIdOid) {
		this.memberByForMbrIdOid = memberByForMbrIdOid;
	}

	public String getMemberByMbrIdOid() {
		return this.memberByMbrIdOid;
	}

	public void setMemberByMbrIdOid(String memberByMbrIdOid) {
		this.memberByMbrIdOid = memberByMbrIdOid;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("oid", getOid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof IiCiPolicy))
			return false;
		IiCiPolicy castOther = (IiCiPolicy) other;
		return new EqualsBuilder()
		        .append(this.getOid(), castOther.getOid())
		        .isEquals();
	}

	public int hashCode() {
		return new HashCodeBuilder()
		        .append(getOid())
		        .toHashCode();
	}

}
