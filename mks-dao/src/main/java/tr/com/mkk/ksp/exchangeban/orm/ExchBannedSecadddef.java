package tr.com.mkk.ksp.exchangeban.orm;

import java.io.Serializable;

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

/**
 * @author Hibernate CodeGenerator
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "EXCH_BANNED_SECADDDEFS")
@Where(clause = "RECORD_STATUS='A'")
public class ExchBannedSecadddef implements Serializable {

	private static final long serialVersionUID = 1L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** persistent field */
	@NotNull(message = "[EXCH_BANNED_SECADDDEFS] tablosundaki [ADD_DEF_REF_NO] kolonu zorunlu bir alandır.")
	@Column(name = "ADD_DEF_REF_NO")
	private String addDefRefNo;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** persistent field */
	@ManyToOne(optional = false)
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "BAN_NO_OID")
	private ExchangeBan exchangeBan;

	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "RELATED_EXCH_BAN_OID")
	private ExchangeBan relExchangeBan;

	/** full constructor */
	public ExchBannedSecadddef(String addDefRefNo, String recordStatus, tr.com.mkk.ksp.exchangeban.orm.ExchangeBan exchangeBan,
	        tr.com.mkk.ksp.exchangeban.orm.ExchangeBan relExchangeBan) {
		this.addDefRefNo = addDefRefNo;
		this.recordStatus = recordStatus;
		this.exchangeBan = exchangeBan;
		this.relExchangeBan = relExchangeBan;
	}

	/** default constructor */
	public ExchBannedSecadddef() {
	}

	/** minimal constructor */
	public ExchBannedSecadddef(String addDefRefNo, tr.com.mkk.ksp.exchangeban.orm.ExchangeBan exchangeBan) {
		this.addDefRefNo = addDefRefNo;
		this.exchangeBan = exchangeBan;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getAddDefRefNo() {
		return this.addDefRefNo;
	}

	public void setAddDefRefNo(String addDefRefNo) {
		this.addDefRefNo = addDefRefNo;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public tr.com.mkk.ksp.exchangeban.orm.ExchangeBan getExchangeBan() {
		return this.exchangeBan;
	}

	public void setExchangeBan(tr.com.mkk.ksp.exchangeban.orm.ExchangeBan exchangeBan) {
		this.exchangeBan = exchangeBan;
	}

	public tr.com.mkk.ksp.exchangeban.orm.ExchangeBan getRelExchangeBan() {
		return this.relExchangeBan;
	}

	public void setRelExchangeBan(tr.com.mkk.ksp.exchangeban.orm.ExchangeBan relExchangeBan) {
		this.relExchangeBan = relExchangeBan;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof ExchBannedSecadddef))
			return false;
		ExchBannedSecadddef castOther = (ExchBannedSecadddef) other;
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
