package tr.com.mkk.ksp.securities.orm;

import java.io.Serializable;
import java.math.BigDecimal;

import javax.persistence.Column;
import javax.persistence.Convert;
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

import tr.com.mkk.dao.hibernate.converter.DateStringConverter;

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "USUFRUCTS")
@Where(clause = "RECORD_STATUS='A'")
public class Usufruct implements Serializable, Cloneable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "OWNER_ACC_NO_OID")
	private String ownerAccNoOid;

	@Column(name = "USUFRUCTARY_MBR_ID_OID")
	private String usufructMbrIdOid;

	@Column(name = "USUFRUCT_CONTEXT")
	private String usufructContent;

	@Column(name = "MATURITY_DATE")
	@Convert(converter = DateStringConverter.class)
	private String dueDate;

	@Column(name = "ISIN_MIC_OID")
	private String isinMicIdOid;

	@Column(name = "ADD_DEF_CODE_OID")
	private String addDefOid;

	@Column(name = "AMOUNT")
	private BigDecimal nominalUnit;

	@Column(name = "USUFRUCTARY_ACC_ID_OID")
	private String usufructAccNoOid;

	@Column(name = "USUFRUCT_REF_NO")
	private String banRefNo;

	@Column(name = "IS_DISTRESSED")
	private String isDistressed;

	@Column(name = "OWNER_MBR_ID_OID")
	private String ownerMbrIdOid;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** full constructor */
	public Usufruct(String isDistressed, String ownerMbrIdOid, String ownerAccNoOid, String usufructMbrIdOid, String usufructContent, String dueDate,
	        String isinMicIdOid, String addDefOid, BigDecimal nominalUnit, String usufructAccNoOid, String banRefNo, String recordStatus) {
		this.ownerAccNoOid = ownerAccNoOid;
		this.usufructMbrIdOid = usufructMbrIdOid;
		this.usufructContent = usufructContent;
		this.dueDate = dueDate;
		this.isinMicIdOid = isinMicIdOid;
		this.addDefOid = addDefOid;
		this.nominalUnit = nominalUnit;
		this.usufructAccNoOid = usufructAccNoOid;
		this.banRefNo = banRefNo;
		this.recordStatus = recordStatus;
		this.isDistressed = isDistressed;
		this.ownerMbrIdOid = ownerMbrIdOid;
	}

	/** default constructor */
	public Usufruct() {
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getOwnerAccNoOid() {
		return this.ownerAccNoOid;
	}

	public void setOwnerAccNoOid(String ownerAccNoOid) {
		this.ownerAccNoOid = ownerAccNoOid;
	}

	public String getUsufructMbrIdOid() {
		return this.usufructMbrIdOid;
	}

	public void setUsufructMbrIdOid(String usufructMbrIdOid) {
		this.usufructMbrIdOid = usufructMbrIdOid;
	}

	public String getUsufructContent() {
		return this.usufructContent;
	}

	public void setUsufructContent(String usufructContent) {
		this.usufructContent = usufructContent;
	}

	public String getDueDate() {
		return this.dueDate;
	}

	public void setDueDate(String dueDate) {
		this.dueDate = dueDate;
	}

	public String getIsinMicIdOid() {
		return this.isinMicIdOid;
	}

	public void setIsinMicIdOid(String isinMicIdOid) {
		this.isinMicIdOid = isinMicIdOid;
	}

	public String getAddDefOid() {
		return this.addDefOid;
	}

	public void setAddDefOid(String addDefOid) {
		this.addDefOid = addDefOid;
	}

	public BigDecimal getNominalUnit() {
		return this.nominalUnit;
	}

	public void setNominalUnit(BigDecimal nominalUnit) {
		this.nominalUnit = nominalUnit;
	}

	public String getUsufructAccNoOid() {
		return this.usufructAccNoOid;
	}

	public void setUsufructAccNoOid(String usufructAccNoOid) {
		this.usufructAccNoOid = usufructAccNoOid;
	}

	public String getBanRefNo() {
		return this.banRefNo;
	}

	public void setBanRefNo(String banRefNo) {
		this.banRefNo = banRefNo;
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
		if (!(other instanceof Usufruct))
			return false;
		Usufruct castOther = (Usufruct) other;
		return new EqualsBuilder()
		        .append(this.getObjid(), castOther.getObjid())
		        .isEquals();
	}

	public int hashCode() {
		return new HashCodeBuilder()
		        .append(getObjid())
		        .toHashCode();
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see java.lang.Object#clone()
	 */
	public Object clone() throws CloneNotSupportedException {
		return super.clone();
	}

	/**
	 * @return Returns the isDistressed.
	 */
	public String getIsDistressed() {
		return isDistressed;
	}

	/**
	 * @param isDistressed The isDistressed to set.
	 */
	public void setIsDistressed(String isDistressed) {
		this.isDistressed = isDistressed;
	}

	/**
	 * @return Returns the ownerMbrIdOid.
	 */
	public String getOwnerMbrIdOid() {
		return ownerMbrIdOid;
	}

	/**
	 * @param ownerMbrIdOid The ownerMbrIdOid to set.
	 */
	public void setOwnerMbrIdOid(String ownerMbrIdOid) {
		this.ownerMbrIdOid = ownerMbrIdOid;
	}
}
