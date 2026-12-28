package tr.com.mkk.ksp.transfer.orm;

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
@Table(name = "DIRECT_TRANS_EXCEPTIONS")
@Where(clause = "RECORD_STATUS='A'")
public class DirectTransException implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "DIRECT_TRANS_ACCPT")
	private String directTransAccpt;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@NotNull(message = "[DIRECT_TRANS_EXCEPTIONS] tablosundaki [FOR_MBR_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "FOR_MBR_ID_OID")
	private String memberByForMbrIdOid;

	@NotNull(message = "[DIRECT_TRANS_EXCEPTIONS] tablosundaki [MBR_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MBR_ID_OID")
	private String memberByMbrIdOid;

	@NotNull(message = "[DIRECT_TRANS_EXCEPTIONS] tablosundaki [CSD_ACC_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "CSD_ACC_ID_OID")
	private String account;

	/** full constructor */
	public DirectTransException(String directTransAccpt, String memberByForMbrIdOid, String memberByMbrIdOid, String account) {
		this.directTransAccpt = directTransAccpt;
		this.memberByForMbrIdOid = memberByForMbrIdOid;
		this.memberByMbrIdOid = memberByMbrIdOid;
		this.account = account;
	}

	/** default constructor */
	public DirectTransException() {
	}

	/** minimal constructor */
	public DirectTransException(String memberByForMbrIdOid, String memberByMbrIdOid, String account) {
		this.memberByForMbrIdOid = memberByForMbrIdOid;
		this.memberByMbrIdOid = memberByMbrIdOid;
		this.account = account;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getDirectTransAccpt() {
		return this.directTransAccpt;
	}

	public void setDirectTransAccpt(String directTransAccpt) {
		this.directTransAccpt = directTransAccpt;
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

	public String getAccount() {
		return this.account;
	}

	public void setAccount(String account) {
		this.account = account;
	}

	public String getRecordStatus() {
		return recordStatus;
	}

	public void setRecordStatus(String string) {
		recordStatus = string;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof DirectTransException))
			return false;
		DirectTransException castOther = (DirectTransException) other;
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
