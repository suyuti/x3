package tr.com.mkk.ksp.ecommodity.orm;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;

import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.Fetch;
import org.hibernate.annotations.FetchMode;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;

import tr.com.mkk.ksp.securities.orm.IsinsMic;
import tr.com.mkk.ksp.securities.orm.SecAdditionalDef;

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "EC_BRANCH_STOCK")
@Where(clause = "RECORD_STATUS='A'")
public class ECBranchStock implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[EC_BRANCH_STOCK] tablosundaki [AMOUNT] kolonu zorunlu bir alandır.")
	@Column(name = "AMOUNT")
	private BigDecimal amount;

	@NotNull(message = "[EC_BRANCH_STOCK] tablosundaki [OP_DATE] kolonu zorunlu bir alandır.")
	@Column(name = "OP_DATE")
	private Date opDate;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@ManyToOne(optional = false)
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "EC_BRANCH_CAPACITY_OID")
	private ECBranchCpcity ecBranchCapacity;

	@ManyToOne(optional = false)
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "ISIN_MIC_OID")
	private IsinsMic isinMic;

	@ManyToOne(optional = false)
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "ADD_DEF_CODE_OID")
	private SecAdditionalDef addDefCode;

	/** full constructor */
	public ECBranchStock(BigDecimal amount, Date opDate, String recordStatus,
	        tr.com.mkk.ksp.ecommodity.orm.ECBranchCpcity ecBranchCapacity, IsinsMic isinMic, SecAdditionalDef addDefCode) {
		this.amount = amount;
		this.opDate = opDate;
		this.recordStatus = recordStatus;
		this.ecBranchCapacity = ecBranchCapacity;
		this.isinMic = isinMic;
		this.addDefCode = addDefCode;
	}

	/** default constructor */
	public ECBranchStock() {
	}

	/** minimal constructor */
	public ECBranchStock(tr.com.mkk.ksp.ecommodity.orm.ECBranchCpcity ecBranchCapacity, IsinsMic isinMic, SecAdditionalDef addDefCode) {
		this.ecBranchCapacity = ecBranchCapacity;
		this.isinMic = isinMic;
		this.addDefCode = addDefCode;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public BigDecimal getAmount() {
		return this.amount;
	}

	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}

	public Date getOpDate() {
		return this.opDate;
	}

	public void setOpDate(Date opDate) {
		this.opDate = opDate;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public tr.com.mkk.ksp.ecommodity.orm.ECBranchCpcity getEcBranchCapacity() {
		return this.ecBranchCapacity;
	}

	public void setEcBranchCapacity(tr.com.mkk.ksp.ecommodity.orm.ECBranchCpcity ecBranchCapacity) {
		this.ecBranchCapacity = ecBranchCapacity;
	}

	public IsinsMic getIsinMic() {
		return this.isinMic;
	}

	public void setIsinMic(IsinsMic isinMic) {
		this.isinMic = isinMic;
	}

	public SecAdditionalDef getAddDefCode() {
		return this.addDefCode;
	}

	public void setAddDefCode(SecAdditionalDef addDefCode) {
		this.addDefCode = addDefCode;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof ECBranchStock))
			return false;
		ECBranchStock castOther = (ECBranchStock) other;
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
