package tr.com.mkk.ksp.exchangeban.orm;

import java.io.Serializable;
import java.math.BigDecimal;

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
@Table(name = "EXCHANGE_BAN_LOGS")
@Where(clause = "RECORD_STATUS='A'")
public class ExchangeBanLog implements Serializable {

	private static final long serialVersionUID = 1L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** nullable persistent field */
	@NotNull(message = "[EXCHANGE_BAN_LOGS] tablosundaki [MSG_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MSG_ID_OID")
	private String msgIdOid;

	/** nullable persistent field */
	@Column(name = "OLD_VALUE")
	private String oldValue;

	/** nullable persistent field */
	@Column(name = "NEW_VALUE")
	private String newValue;

	/** nullable persistent field */
	@NotNull(message = "[EXCHANGE_BAN_LOGS] tablosundaki [UPDATED_FIELD_SEQ_NO] kolonu zorunlu bir alandır.")
	@Column(name = "UPDATED_FIELD_SEQ_NO")
	private BigDecimal updatedFieldSeqNo;

	/** persistent field */
	@ManyToOne(optional = false)
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "EXCH_BAN_OID")
	private ExchangeBan exchangeBan;

	/** persistent field */
	@ManyToOne(optional = false)
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "UPDATED_FIELD_OID")
	private ExchBanLogFieldMapping updatedField;

	/** full constructor */
	public ExchangeBanLog(String msgIdOid, String oldValue, String newValue, BigDecimal updatedFieldSeqNo,
	        tr.com.mkk.ksp.exchangeban.orm.ExchangeBan exchangeBan,
	        tr.com.mkk.ksp.exchangeban.orm.ExchBanLogFieldMapping updatedField) {
		this.msgIdOid = msgIdOid;
		this.oldValue = oldValue;
		this.newValue = newValue;
		this.updatedFieldSeqNo = updatedFieldSeqNo;
		this.exchangeBan = exchangeBan;
		this.updatedField = updatedField;
	}

	/** default constructor */
	public ExchangeBanLog() {
	}

	/** minimal constructor */
	public ExchangeBanLog(tr.com.mkk.ksp.exchangeban.orm.ExchangeBan exchangeBan,
	        tr.com.mkk.ksp.exchangeban.orm.ExchBanLogFieldMapping updatedField) {
		this.exchangeBan = exchangeBan;
		this.updatedField = updatedField;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getMsgIdOid() {
		return this.msgIdOid;
	}

	public void setMsgIdOid(String msgIdOid) {
		this.msgIdOid = msgIdOid;
	}

	public String getOldValue() {
		return this.oldValue;
	}

	public void setOldValue(String oldValue) {
		this.oldValue = oldValue;
	}

	public String getNewValue() {
		return this.newValue;
	}

	public void setNewValue(String newValue) {
		this.newValue = newValue;
	}

	public BigDecimal getUpdatedFieldSeqNo() {
		return this.updatedFieldSeqNo;
	}

	public void setUpdatedFieldSeqNo(BigDecimal updatedFieldSeqNo) {
		this.updatedFieldSeqNo = updatedFieldSeqNo;
	}

	public tr.com.mkk.ksp.exchangeban.orm.ExchangeBan getExchangeBan() {
		return this.exchangeBan;
	}

	public void setExchangeBan(tr.com.mkk.ksp.exchangeban.orm.ExchangeBan exchangeBan) {
		this.exchangeBan = exchangeBan;
	}

	public tr.com.mkk.ksp.exchangeban.orm.ExchBanLogFieldMapping getUpdatedField() {
		return this.updatedField;
	}

	public void setUpdatedField(tr.com.mkk.ksp.exchangeban.orm.ExchBanLogFieldMapping updatedField) {
		this.updatedField = updatedField;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof ExchangeBanLog))
			return false;
		ExchangeBanLog castOther = (ExchangeBanLog) other;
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
