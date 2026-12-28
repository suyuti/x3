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
@Table(name = "PL_BATCH_PACKAGES")
@Where(clause = "RECORD_STATUS='A'")
public class PlBatchPackage implements Serializable {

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
	@NotNull(message = "[PL_BATCH_PACKAGES] tablosundaki [PACKAGE_NAME] kolonu zorunlu bir alandır.")
	@Column(name = "PACKAGE_NAME")
	private String packageName;

	/** persistent field */
	@NotNull(message = "[PL_BATCH_PACKAGES] tablosundaki [STATUS_CODE] kolonu zorunlu bir alandır.")
	@Column(name = "STATUS_CODE")
	private String statusCode;

	/** persistent field */
	@NotNull(message = "[PL_BATCH_PACKAGES] tablosundaki [PACKAGE_SIZE] kolonu zorunlu bir alandır.")
	@Column(name = "PACKAGE_SIZE")
	private int packageSize;

	/** persistent field */
	@Column(name = "MSG_ID_OID")
	private String msgIdOid;

	/** full constructor */
	public PlBatchPackage(String packageName, String statusCode, int packageSize, String msgIdOid) {
		this.packageName = packageName;
		this.statusCode = statusCode;
		this.packageSize = packageSize;
		this.msgIdOid = msgIdOid;
	}

	/** default constructor */
	public PlBatchPackage() {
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

	public String getMsgIdOid() {
		return msgIdOid;
	}

	public void setMsgIdOid(String msgIdOid) {
		this.msgIdOid = msgIdOid;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof PlBatchPackage))
			return false;
		PlBatchPackage castOther = (PlBatchPackage) other;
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
