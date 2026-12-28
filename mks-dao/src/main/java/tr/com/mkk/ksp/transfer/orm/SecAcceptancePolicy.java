package tr.com.mkk.ksp.transfer.orm;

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
@Table(name = "SEC_ACCEPTANCE_POLICY")
@Where(clause = "RECORD_STATUS='A'")
public class SecAcceptancePolicy implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "DIRECT_SEC_TRANS")
	private String directSecTrans;

	@Column(name = "DIRECT_APPROVAL")
	private String directApproval;

	@Column(name = "CA_TRANS_ACCPT")
	private String caTransAccpt;

	@Column(name = "INV_VISIBLE")
	private String invVisible;

	@Column(name = "MIX_TRANS_ACCPT")
	private String mixTransAccpt;

	@Column(name = "KUO_BORC_KABUL")
	private String kuoBorcKabul;

	@Column(name = "POLICY_CHANGE_DATE")
	private Date policyChangeDate;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@NotNull(message = "[SEC_ACCEPTANCE_POLICY] tablosundaki [FOR_MBR_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "FOR_MBR_ID_OID")
	private String memberByForMbrIdOid;

	@NotNull(message = "[SEC_ACCEPTANCE_POLICY] tablosundaki [MBR_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MBR_ID_OID")
	private String memberByMbrIdOid;

	/** full constructor */
	public SecAcceptancePolicy(String directSecTrans, String directApproval, String caTransAccpt, String invVisible,
	        String mixTransAccpt, String kuoBorcKabul, String memberByForMbrIdOid, String memberByMbrIdOid) {
		this.directSecTrans = directSecTrans;
		this.directApproval = directApproval;
		this.caTransAccpt = caTransAccpt;
		this.invVisible = invVisible;
		this.mixTransAccpt = mixTransAccpt;
		this.kuoBorcKabul = kuoBorcKabul;
		this.memberByForMbrIdOid = memberByForMbrIdOid;
		this.memberByMbrIdOid = memberByMbrIdOid;
	}

	/** default constructor */
	public SecAcceptancePolicy() {
	}

	/** minimal constructor */
	public SecAcceptancePolicy(String memberByForMbrIdOid, String memberByMbrIdOid) {

		this.memberByForMbrIdOid = memberByForMbrIdOid;
		this.memberByMbrIdOid = memberByMbrIdOid;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getDirectSecTrans() {
		return this.directSecTrans;
	}

	public void setDirectSecTrans(String directSecTrans) {
		this.directSecTrans = directSecTrans;
	}

	public String getDirectApproval() {
		return this.directApproval;
	}

	public void setDirectApproval(String directApproval) {
		this.directApproval = directApproval;
	}

	public String getCaTransAccpt() {
		return this.caTransAccpt;
	}

	/**
	 * @return Returns the policyChangeDate.
	 */
	public java.util.Date getPolicyChangeDate() {
		return policyChangeDate;
	}

	/**
	 * @param policyChangeDate The policyChangeDate to set.
	 */
	public void setPolicyChangeDate(java.util.Date policyChangeDate) {
		this.policyChangeDate = policyChangeDate;
	}

	public void setCaTransAccpt(String caTransAccpt) {
		this.caTransAccpt = caTransAccpt;
	}

	public String getInvVisible() {
		return this.invVisible;
	}

	public void setInvVisible(String invVisible) {
		this.invVisible = invVisible;
	}

	public String getMixTransAccpt() {
		return this.mixTransAccpt;
	}

	public void setMixTransAccpt(String mixTransAccpt) {
		this.mixTransAccpt = mixTransAccpt;
	}

	public String getKuoBorcKabul() {
		return this.kuoBorcKabul;
	}

	public void setKuoBorcKabul(String kuoBorcKabul) {
		this.kuoBorcKabul = kuoBorcKabul;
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
		if (!(other instanceof SecAcceptancePolicy))
			return false;
		SecAcceptancePolicy castOther = (SecAcceptancePolicy) other;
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
