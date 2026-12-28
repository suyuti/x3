package tr.com.mkk.ksp.exchangeban.orm;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;

import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;

@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "exch_ban_cancel_types")
@Where(clause = "RECORD_STATUS='A'")
public class ExchangeBanCancelType implements Serializable {

	private static final long serialVersionUID = 1L;
	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** persistent field */
	@Column(name = "BAN_CANCEL_CODE")
	private String banCancelTypeCode;

	/** nullable persistent field */
	@Column(name = "BAN_CANCEL_DESC")
	private String banCancelDesc;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** full constructor */
	public ExchangeBanCancelType(String banTypeCode, String banDesc, String recordStatus) {
		this.banCancelTypeCode = banTypeCode;
		this.banCancelDesc = banDesc;
		this.recordStatus = recordStatus;
	}

	/** default constructor */
	public ExchangeBanCancelType() {
	}

	/** minimal constructor */
	public ExchangeBanCancelType(String banTypeCode) {
		this.banCancelTypeCode = banTypeCode;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getBanCancelTypeCode() {
		return this.banCancelTypeCode;
	}

	public void setBanCancelTypeCode(String banTypeCode) {
		this.banCancelTypeCode = banTypeCode;
	}

	public String getBanCancelDesc() {
		return this.banCancelDesc;
	}

	public void setBanCancelDesc(String banDesc) {
		this.banCancelDesc = banDesc;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public boolean equals(Object other) {
		if (!(other instanceof ExchangeBanCancelType))
			return false;
		ExchangeBanCancelType castOther = (ExchangeBanCancelType) other;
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
