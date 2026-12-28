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
@Table(name = "SEC_GROSS_DIVIDEND")
@Where(clause = "RECORD_STATUS='A'")
public class GrossDividend implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[SEC_GROSS_DIVIDEND] tablosundaki [CSD_ACC_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "CSD_ACC_ID_OID")
	private String accIdOid;

	@Column(name = "MBR_USERCODE_OID")
	private String mbrUserOid;

	@NotNull(message = "[SEC_GROSS_DIVIDEND] tablosundaki [GDR_REFNO] kolonu zorunlu bir alandır.")
	@Column(name = "GDR_REFNO")
	private String refNo;

	@NotNull(message = "[SEC_GROSS_DIVIDEND] tablosundaki [OP_STAT] kolonu zorunlu bir alandır.")
	@Column(name = "OP_STAT")
	private String opStat;

	@Column(name = "REPR_FLAG")
	private String reprFlag;

	@NotNull(message = "[SEC_GROSS_DIVIDEND] tablosundaki [TAX_NO] kolonu zorunlu bir alandır.")
	@Column(name = "TAX_NO")
	private String taxNo;

	@NotNull(message = "[SEC_GROSS_DIVIDEND] tablosundaki [TAX_DEPT] kolonu zorunlu bir alandır.")
	@Column(name = "TAX_DEPT")
	private String taxDept;

	@Column(name = "TITLE")
	private String title;

	@Column(name = "REPR_TITLE")
	private String reprTitle;

	@Column(name = "COUNTRY_CODE_OID")
	private String countryCodeOid;

	@NotNull(message = "[SEC_GROSS_DIVIDEND] tablosundaki [ADDRESS] kolonu zorunlu bir alandır.")
	@Column(name = "ADDRESS")
	private String address;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** full constructor */
	public GrossDividend(String accIdOid, String mbrUserOid, String refNo, String opStat, String reprFlag, String taxNo, String taxDept, String title,
	        String reprTitle, String countryCodeOid, String address, String recordStatus) {
		this.accIdOid = accIdOid;
		this.mbrUserOid = mbrUserOid;
		this.refNo = refNo;
		this.opStat = opStat;
		this.reprFlag = reprFlag;
		this.taxNo = taxNo;
		this.taxDept = taxDept;
		this.title = title;
		this.reprTitle = reprTitle;
		this.countryCodeOid = countryCodeOid;
		this.address = address;
		this.recordStatus = recordStatus;
	}

	/** default constructor */
	public GrossDividend() {
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getAccIdOid() {
		return this.accIdOid;
	}

	public void setAccIdOid(String accIdOid) {
		this.accIdOid = accIdOid;
	}

	public String getMbrUserOid() {
		return this.mbrUserOid;
	}

	public void setMbrUserOid(String mbrUserOid) {
		this.mbrUserOid = mbrUserOid;
	}

	public String getRefNo() {
		return this.refNo;
	}

	public void setRefNo(String refNo) {
		this.refNo = refNo;
	}

	public String getOpStat() {
		return this.opStat;
	}

	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}

	public String getReprFlag() {
		return this.reprFlag;
	}

	public void setReprFlag(String reprFlag) {
		this.reprFlag = reprFlag;
	}

	public String getTaxNo() {
		return this.taxNo;
	}

	public void setTaxNo(String taxNo) {
		this.taxNo = taxNo;
	}

	public String getTaxDept() {
		return this.taxDept;
	}

	public void setTaxDept(String taxDept) {
		this.taxDept = taxDept;
	}

	public String getTitle() {
		return this.title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getReprTitle() {
		return this.reprTitle;
	}

	public void setReprTitle(String reprTitle) {
		this.reprTitle = reprTitle;
	}

	public String getCountryCodeOid() {
		return this.countryCodeOid;
	}

	public void setCountryCodeOid(String countryCodeOid) {
		this.countryCodeOid = countryCodeOid;
	}

	public String getAddress() {
		return this.address;
	}

	public void setAddress(String address) {
		this.address = address;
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
		if (!(other instanceof GrossDividend))
			return false;
		GrossDividend castOther = (GrossDividend) other;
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
