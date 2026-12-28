package tr.com.mkk.ksp.collateral.orm;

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

/**
 * @author Hibernate CodeGenerator
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "PL_LIST")
@Where(clause = "RECORD_STATUS='A'")
public class PlList implements Serializable {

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
	@Column(name = "PL_CONTRACTNO")
	private String plContractno;

	/** nullable persistent field */
	@NotNull(message = "[PL_LIST] tablosundaki [PL_REASON] kolonu zorunlu bir alandır.")
	@Column(name = "PL_REASON")
	private String plReason;

	/** nullable persistent field */
	@NotNull(message = "[PL_LIST] tablosundaki [RCV_SUBACC_NO_OID] kolonu zorunlu bir alandır.")
	@Column(name = "RCV_SUBACC_NO_OID")
	private String rcvSubaccNoOid;

	/** nullable persistent field */
	@Column(name = "SDR_SUBACC_NO_OID")
	private String sdrSubaccNoOid;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** persistent field */
	@NotNull(message = "[PL_LIST] tablosundaki [SDR_MBR_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "SDR_MBR_ID_OID")
	private String memberBySdrMbrIdOid;

	/** persistent field */
	@NotNull(message = "[PL_LIST] tablosundaki [RCV_MBR_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "RCV_MBR_ID_OID")
	private String memberByRcvMbrIdOid;

	/** persistent field */
	@NotNull(message = "[PL_LIST] tablosundaki [SDR_ACC_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "SDR_ACC_ID_OID")
	private String accountBySdrAccIdOid;

	/** persistent field */
	@NotNull(message = "[PL_LIST] tablosundaki [RCV_ACC_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "RCV_ACC_ID_OID")
	private String accountByRcvAccIdOid;

	/** persistent field */
	@NotNull(message = "[PL_LIST] tablosundaki [PL_RCV_ACC_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "PL_RCV_ACC_ID_OID")
	private String accountByPlRcvAccIdOid;

	/** full constructor */
	public PlList(String plContractno, String plReason, String rcvSubaccNoOid, String sdrSubaccNoOid, String recordStatus, String memberBySdrMbrIdOid,
	        String memberByRcvMbrIdOid, String accountBySdrAccIdOid, String accountByRcvAccIdOid, String accountByPlRcvAccIdOid) {
		this.plContractno = plContractno;
		this.plReason = plReason;
		this.rcvSubaccNoOid = rcvSubaccNoOid;
		this.sdrSubaccNoOid = sdrSubaccNoOid;
		this.recordStatus = recordStatus;
		this.memberBySdrMbrIdOid = memberBySdrMbrIdOid;
		this.memberByRcvMbrIdOid = memberByRcvMbrIdOid;
		this.accountBySdrAccIdOid = accountBySdrAccIdOid;
		this.accountByRcvAccIdOid = accountByRcvAccIdOid;
		this.accountByPlRcvAccIdOid = accountByPlRcvAccIdOid;
	}

	/** default constructor */
	public PlList() {
	}

	/** minimal constructor */
	public PlList(String memberBySdrMbrIdOid, String memberByRcvMbrIdOid, String accountBySdrAccIdOid, String accountByRcvAccIdOid,
	        String accountByPlRcvAccIdOid) {
		this.memberBySdrMbrIdOid = memberBySdrMbrIdOid;
		this.memberByRcvMbrIdOid = memberByRcvMbrIdOid;
		this.accountBySdrAccIdOid = accountBySdrAccIdOid;
		this.accountByRcvAccIdOid = accountByRcvAccIdOid;
		this.accountByPlRcvAccIdOid = accountByPlRcvAccIdOid;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getPlContractno() {
		return this.plContractno;
	}

	public void setPlContractno(String plContractno) {
		this.plContractno = plContractno;
	}

	public String getPlReason() {
		return this.plReason;
	}

	public void setPlReason(String plReason) {
		this.plReason = plReason;
	}

	public String getRcvSubaccNoOid() {
		return this.rcvSubaccNoOid;
	}

	public void setRcvSubaccNoOid(String rcvSubaccNoOid) {
		this.rcvSubaccNoOid = rcvSubaccNoOid;
	}

	public String getSdrSubaccNoOid() {
		return this.sdrSubaccNoOid;
	}

	public void setSdrSubaccNoOid(String sdrSubaccNoOid) {
		this.sdrSubaccNoOid = sdrSubaccNoOid;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String getMemberBySdrMbrIdOid() {
		return this.memberBySdrMbrIdOid;
	}

	public void setMemberBySdrMbrIdOid(String memberBySdrMbrIdOid) {
		this.memberBySdrMbrIdOid = memberBySdrMbrIdOid;
	}

	public String getMemberByRcvMbrIdOid() {
		return this.memberByRcvMbrIdOid;
	}

	public void setMemberByRcvMbrIdOid(String memberByRcvMbrIdOid) {
		this.memberByRcvMbrIdOid = memberByRcvMbrIdOid;
	}

	public String getAccountBySdrAccIdOid() {
		return this.accountBySdrAccIdOid;
	}

	public void setAccountBySdrAccIdOid(String accountBySdrAccIdOid) {
		this.accountBySdrAccIdOid = accountBySdrAccIdOid;
	}

	public String getAccountByRcvAccIdOid() {
		return this.accountByRcvAccIdOid;
	}

	public void setAccountByRcvAccIdOid(String accountByRcvAccIdOid) {
		this.accountByRcvAccIdOid = accountByRcvAccIdOid;
	}

	public String getAccountByPlRcvAccIdOid() {
		return accountByPlRcvAccIdOid;
	}

	public void setAccountByPlRcvAccIdOid(String accountByPlRcvAccIdOid) {
		this.accountByPlRcvAccIdOid = accountByPlRcvAccIdOid;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof PlList))
			return false;
		PlList castOther = (PlList) other;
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
