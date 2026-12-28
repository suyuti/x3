package tr.com.mkk.ksp.ecommodity.orm;

import java.io.Serializable;
import java.math.BigDecimal;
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
@Table(name = "EC_LDWH_DETAILS")
@Where(clause = "RECORD_STATUS='A'")
public class ECLdwhDetail implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[EC_LDWH_DETAILS] tablosundaki [MBR_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MBR_ID_OID")
	private String mbrIdOid;

	@Column(name = "WAREHOUSE_SHORT_NAME")
	private String shortName;

	@Column(name = "WAREHOUSE_CAPACITY")
	private BigDecimal capacity;

	@NotNull(message = "[EC_LDWH_DETAILS] tablosundaki [OP_STAT] kolonu zorunlu bir alandır.")
	@Column(name = "OP_STAT")
	private String opStat;

	@NotNull(message = "[EC_LDWH_DETAILS] tablosundaki [OP_DATE] kolonu zorunlu bir alandır.")
	@Column(name = "OP_DATE")
	private Date opDate;

	@Column(name = "LICENCE_START_DATE")
	private Date startDate;

	@Column(name = "LICENCE_END_DATE")
	private Date endDate;

	@Column(name = "MSG_ID_OID")
	private String msgIdOid;

	@Column(name = "SEC_TYPE_CODES")
	private String secTypeCodes;

	@Column(name = "EC_DEFINITION")
	private String ecDefinition;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@Column(name = "LICENCE_NUMBER")
	private String licenceNumber;

	/** full constructor */
	public ECLdwhDetail(String mbrIdOid, String secTypeCodes, BigDecimal capacity, String opStat, Date opDate, Date startDate, Date endDate, String msgIdOid,
	        String shortName, String recordStatus) {
		this.mbrIdOid = mbrIdOid;
		this.secTypeCodes = secTypeCodes;
		this.capacity = capacity;
		this.opStat = opStat;
		this.opDate = opDate;
		this.msgIdOid = msgIdOid;
		this.shortName = shortName;
		this.recordStatus = recordStatus;
		this.startDate = startDate;
		this.endDate = endDate;
		this.licenceNumber = licenceNumber;
	}

	/** default constructor */
	public ECLdwhDetail() {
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

	public String getSecTypeCodes() {
		return this.secTypeCodes;
	}

	public void setSecTypeCodes(String secTypeCodes) {
		this.secTypeCodes = secTypeCodes;
	}

	public BigDecimal getCapacity() {
		return this.capacity;
	}

	public void setCapacity(BigDecimal capacity) {
		this.capacity = capacity;
	}

	public String getOpStat() {
		return this.opStat;
	}

	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}

	public Date getOpDate() {
		return this.opDate;
	}

	public void setOpDate(Date opDate) {
		this.opDate = opDate;
	}

	public Date getStartDate() {
		return this.startDate;
	}

	public void setStartDate(Date startDate) {
		this.startDate = startDate;
	}

	public Date getEndDate() {
		return this.endDate;
	}

	public void setEndDate(Date endDate) {
		this.endDate = endDate;
	}

	public String getMsgIdOid() {
		return this.msgIdOid;
	}

	public void setMsgIdOid(String msgIdOid) {
		this.msgIdOid = msgIdOid;
	}

	public String getShortName() {
		return this.shortName;
	}

	public void setShortName(String shortName) {
		this.shortName = shortName;
	}

	public String getEcDefinition() {
		return this.ecDefinition;
	}

	public void setEcDefinition(String ecDefinition) {
		this.ecDefinition = ecDefinition;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String getLicenceNumber() {
		return this.licenceNumber;
	}

	public void setLicenceNumber(String licenceNumber) {
		this.licenceNumber = licenceNumber;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof ECLdwhDetail))
			return false;
		ECLdwhDetail castOther = (ECLdwhDetail) other;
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
