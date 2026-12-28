package tr.com.mkk.ksp.dvpe.orm;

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
@Table(name = "SVE_DTLS")
@Where(clause = "RECORD_STATUS='A'")
public class SVEDetail implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "CORRBANK_MBR")
	private String corrBankMbr;

	@Column(name = "CORRBANK_ACC")
	private String corrBankAcc;

	@Column(name = "CORRBANK_BRCH")
	private String corrBankBranch;

	@Column(name = "EMKT_MBR_OID")
	private String emktMbrOid;

	@Column(name = "EMKT_ACC")
	private String emktAcc;

	@Column(name = "EMKT_BRNC_OID")
	private String emktBrncOid;

	@Column(name = "EMKT_DEPO_ID")
	private String emktDepoId;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** full constructor */
	public SVEDetail(String corrBankMbr, String corrBankAcc, String corrBankBranch, String emktMbrOid, String emktAcc, String emktBrncOid,
	        String emktDepoId, String recordStatus) {
		this.corrBankMbr = corrBankMbr;
		this.corrBankAcc = corrBankAcc;
		this.corrBankBranch = corrBankBranch;
		this.emktMbrOid = emktMbrOid;
		this.emktAcc = emktAcc;
		this.emktBrncOid = emktBrncOid;
		this.emktDepoId = emktDepoId;
		this.recordStatus = recordStatus;
	}

	/** default constructor */
	public SVEDetail() {
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getCorrBankMbr() {
		return this.corrBankMbr;
	}

	public void setCorrBankMbr(String corrBankMbr) {
		this.corrBankMbr = corrBankMbr;
	}

	public String getCorrBankAcc() {
		return this.corrBankAcc;
	}

	public void setCorrBankAcc(String corrBankAcc) {
		this.corrBankAcc = corrBankAcc;
	}

	public String getCorrBankBranch() {
		return this.corrBankBranch;
	}

	public void setCorrBankBranch(String corrBankBranch) {
		this.corrBankBranch = corrBankBranch;
	}

	public String getEmktMbrOid() {
		return this.emktMbrOid;
	}

	public void setEmktMbrOid(String emktMbrOid) {
		this.emktMbrOid = emktMbrOid;
	}

	public String getEmktAcc() {
		return this.emktAcc;
	}

	public void setEmktAcc(String emktAcc) {
		this.emktAcc = emktAcc;
	}

	public String getEmktBrncOid() {
		return this.emktBrncOid;
	}

	public void setEmktBrncOid(String emktBrncOid) {
		this.emktBrncOid = emktBrncOid;
	}

	public String getEmktDepoId() {
		return this.emktDepoId;
	}

	public void setEmktDepoId(String emktDepoId) {
		this.emktDepoId = emktDepoId;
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
		if (!(other instanceof SVEDetail))
			return false;
		SVEDetail castOther = (SVEDetail) other;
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
