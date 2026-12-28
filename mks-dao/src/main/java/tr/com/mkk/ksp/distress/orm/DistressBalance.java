package tr.com.mkk.ksp.distress.orm;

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
@Table(name = "DIST_BALANCES")
@Where(clause = "RECORD_STATUS='A'")
public class DistressBalance implements Serializable {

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
	@NotNull(message = "[DIST_BALANCES] tablosundaki [DIST_LIST_OID] kolonu zorunlu bir alandır.")
	@Column(name = "DIST_LIST_OID")
	private String distListOid;

	/** nullable persistent field */
	@NotNull(message = "[DIST_BALANCES] tablosundaki [ISIN_MIC_OID] kolonu zorunlu bir alandır.")
	@Column(name = "ISIN_MIC_OID")
	private String isinsMicOid;

	/** nullable persistent field */
	@NotNull(message = "[DIST_BALANCES] tablosundaki [ADD_DEF_CODE_OID] kolonu zorunlu bir alandır.")
	@Column(name = "ADD_DEF_CODE_OID")
	private String secAddDefOid;

	/** nullable persistent field */
	@NotNull(message = "[DIST_BALANCES] tablosundaki [AMOUNT] kolonu zorunlu bir alandır.")
	@Column(name = "AMOUNT")
	private BigDecimal amount;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** nullable persistent field */
	@Column(name = "USER_CREATED")
	private String userCreated;

	/** full constructor */
	public DistressBalance(String distListOid, String isinsMicOid, String secAddDefOid, BigDecimal amount, String recordStatus, String userCreated) {
		this.distListOid = distListOid;
		this.isinsMicOid = isinsMicOid;
		this.secAddDefOid = secAddDefOid;
		this.amount = amount;
		this.recordStatus = recordStatus;

		this.userCreated = userCreated;
	}

	/** default constructor */
	public DistressBalance() {
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getDistListOid() {
		return this.distListOid;
	}

	public void setDistListOid(String distListOid) {
		this.distListOid = distListOid;
	}

	public String getIsinsMicOid() {
		return this.isinsMicOid;
	}

	public void setIsinsMicOid(String isinsMicOid) {
		this.isinsMicOid = isinsMicOid;
	}

	public String getSecAddDefOid() {
		return this.secAddDefOid;
	}

	public void setSecAddDefOid(String secAddDefOid) {
		this.secAddDefOid = secAddDefOid;
	}

	public BigDecimal getAmount() {
		return this.amount;
	}

	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String getUserCreated() {
		return this.userCreated;
	}

	public void setUserCreated(String userCreated) {
		this.userCreated = userCreated;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof DistressBalance))
			return false;
		DistressBalance castOther = (DistressBalance) other;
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
