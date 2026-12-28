package tr.com.mkk.ksp.rightusing.orm;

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
@Table(name = "MAHSUP_UW_INVS")
@Where(clause = "RECORD_STATUS='A'")
public class MahsupUWInvestor implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[MAHSUP_UW_INVS] tablosundaki [MBR_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MBR_ID_OID")
	private String mbrIdOid;

	@Column(name = "INV_ACC_ID_OID")
	private String invAccOid;

	@NotNull(message = "[MAHSUP_UW_INVS] tablosundaki [MIC_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MIC_OID")
	private String micOid;

	@Column(name = "ISIN_OID")
	private String isinOid;

	@Column(name = "ADD_DEF_CODE_OID")
	private String addDefOid;

	@Column(name = "MAHSUP_REF_NO")
	private String refNo;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** full constructor */
	public MahsupUWInvestor(String mbrIdOid, String invAccOid, String micOid, String isinOid, String addDefOid, String refNo, String recordStatus) {
		this.mbrIdOid = mbrIdOid;
		this.invAccOid = invAccOid;
		this.micOid = micOid;
		this.isinOid = isinOid;
		this.addDefOid = addDefOid;
		this.refNo = refNo;
		this.recordStatus = recordStatus;
	}

	/** default constructor */
	public MahsupUWInvestor() {
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getMbrIdOid() {
		return this.mbrIdOid;
	}

	public void setMbrIdOid(String mbrIdOid) {
		this.mbrIdOid = mbrIdOid;
	}

	public String getInvAccOid() {
		return this.invAccOid;
	}

	public void setInvAccOid(String invAccOid) {
		this.invAccOid = invAccOid;
	}

	public String getMicOid() {
		return this.micOid;
	}

	public void setMicOid(String micOid) {
		this.micOid = micOid;
	}

	public String getIsinOid() {
		return this.isinOid;
	}

	public void setIsinOid(String isinOid) {
		this.isinOid = isinOid;
	}

	public String getAddDefOid() {
		return this.addDefOid;
	}

	public void setAddDefOid(String addDefOid) {
		this.addDefOid = addDefOid;
	}

	public String getRefNo() {
		return this.refNo;
	}

	public void setRefNo(String refNo) {
		this.refNo = refNo;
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
		if (!(other instanceof MahsupUWInvestor))
			return false;
		MahsupUWInvestor castOther = (MahsupUWInvestor) other;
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
