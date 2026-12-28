package tr.com.mkk.ksp.mutualfund.orm;

import java.io.Serializable;
import java.math.BigDecimal;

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
@Table(name = "MFUND_BS_BATCH_PACKAGES")
@Where(clause = "RECORD_STATUS='A'")
public class MfundBsBatchPackage implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** persistent field */
	@NotNull(message = "[MFUND_BS_BATCH_PACKAGES] tablosundaki [PACKAGE_NAME] kolonu zorunlu bir alandır.")
	@Column(name = "PACKAGE_NAME")
	private String packageName;

	/** persistent field */
	@Column(name = "STATUS_CODE")
	private String statusCode;

	/** persistent field */
	@NotNull(message = "[MFUND_BS_BATCH_PACKAGES] tablosundaki [PACKAGE_SIZE] kolonu zorunlu bir alandır.")
	@Column(name = "PACKAGE_SIZE")
	private int packageSize;

	/** persistent field */
	@Column(name = "ISIN_MIC_OID")
	private String isinMicOid;

	/** nullable persistent field */
	@Column(name = "TOTAL_AMOUNT")
	private BigDecimal totalAmount;

	/** full constructor */
	public MfundBsBatchPackage(String packageName, String statusCode, int packageSize, String isinMicOid, BigDecimal totalAmount) {
		this.packageName = packageName;
		this.statusCode = statusCode;
		this.packageSize = packageSize;
		this.isinMicOid = isinMicOid;
		this.totalAmount = totalAmount;
	}

	/** default constructor */
	public MfundBsBatchPackage() {
	}

	/** minimal constructor */
	public MfundBsBatchPackage(String packageName, String statusCode, int packageSize, String isinMicOid) {
		this.packageName = packageName;
		this.statusCode = statusCode;
		this.packageSize = packageSize;
		this.isinMicOid = isinMicOid;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getPackageName() {
		return this.packageName;
	}

	public void setPackageName(String packageName) {
		this.packageName = packageName;
	}

	public String getStatusCode() {
		return this.statusCode;
	}

	public void setStatusCode(String statusCode) {
		this.statusCode = statusCode;
	}

	public int getPackageSize() {
		return this.packageSize;
	}

	public void setPackageSize(int packageSize) {
		this.packageSize = packageSize;
	}

	public String getIsinMicOid() {
		return this.isinMicOid;
	}

	public void setIsinMicOid(String isinMicOid) {
		this.isinMicOid = isinMicOid;
	}

	public BigDecimal getTotalAmount() {
		return this.totalAmount;
	}

	public void setTotalAmount(BigDecimal totalAmount) {
		this.totalAmount = totalAmount;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof MfundBsBatchPackage))
			return false;
		MfundBsBatchPackage castOther = (MfundBsBatchPackage) other;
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
