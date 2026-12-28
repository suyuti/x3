package tr.com.mkk.ksp.fop.orm;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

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
@Table(name = "FOP_EXT_ACC_BALANCE")
@Where(clause = "RECORD_STATUS='A'")
public class FopExtAccBalance implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "SWIFT_IN_OID")
	private String swiftInOid;

	@Column(name = "MESSAGE_DATE")
	private Date messageDate;

	@Column(name = "ACCOUNT")
	private String account;

	@Column(name = "ISIN_MIC_OID")
	private String isinMicOid;

	@Column(name = "ISIN")
	private String isin;

	@Column(name = "BALANCE")
	private BigDecimal balance;

	@Column(name = "ORDER_NO")
	private BigDecimal orderNo;

	/** default constructor */
	public FopExtAccBalance() {
	}

	public FopExtAccBalance(String objid, String swiftInOid, Date messageDate,
	        String account, String isinMicOid, String isin, BigDecimal balance,
	        BigDecimal orderNo) {
		super();
		this.objid = objid;
		this.swiftInOid = swiftInOid;
		this.messageDate = messageDate;
		this.account = account;
		this.isinMicOid = isinMicOid;
		this.isin = isin;
		this.balance = balance;
		this.orderNo = orderNo;
	}

	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getSwiftInOid() {
		return swiftInOid;
	}

	public void setSwiftInOid(String swiftInOid) {
		this.swiftInOid = swiftInOid;
	}

	public Date getMessageDate() {
		return messageDate;
	}

	public void setMessageDate(Date messageDate) {
		this.messageDate = messageDate;
	}

	public String getAccount() {
		return account;
	}

	public void setAccount(String account) {
		this.account = account;
	}

	public String getIsinMicOid() {
		return isinMicOid;
	}

	public void setIsinMicOid(String isinMicOid) {
		this.isinMicOid = isinMicOid;
	}

	public String getIsin() {
		return isin;
	}

	public void setIsin(String isin) {
		this.isin = isin;
	}

	public BigDecimal getBalance() {
		return balance;
	}

	public void setBalance(BigDecimal balance) {
		this.balance = balance;
	}

	public BigDecimal getOrderNo() {
		return orderNo;
	}

	public void setOrderNo(BigDecimal orderNo) {
		this.orderNo = orderNo;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof FopExtAccBalance))
			return false;
		FopExtAccBalance castOther = (FopExtAccBalance) other;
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
