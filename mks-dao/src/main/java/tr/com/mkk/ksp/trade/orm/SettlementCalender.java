package tr.com.mkk.ksp.trade.orm;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Convert;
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

import tr.com.mkk.dao.hibernate.converter.DateStringConverter;

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "SETTLEMENT_CALENDER")
@Where(clause = "RECORD_STATUS='A'")
public class SettlementCalender implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[SETTLEMENT_CALENDER] tablosundaki [SETTLEMENT_DATE] kolonu zorunlu bir alandır.")
	@Column(name = "SETTLEMENT_DATE")
	@Convert(converter = DateStringConverter.class)
	private String settlementDate;

	@Column(name = "EXCH_TRAN_DATE")
	@Convert(converter = DateStringConverter.class)
	private String exchTranDate;

	@NotNull(message = "[SETTLEMENT_CALENDER] tablosundaki [MIC_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MIC_OID")
	private String micOid;

	@Column(name = "XMARKET_CODE_OID")
	private String marketOid;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** full constructor */
	public SettlementCalender(String settlementDate, String exchTranDate, String micOid, String marketOid, String recordStatus) {
		this.settlementDate = settlementDate;
		this.exchTranDate = exchTranDate;
		this.micOid = micOid;
		this.marketOid = marketOid;
		this.recordStatus = recordStatus;
	}

	/** default constructor */
	public SettlementCalender() {
	}

	/** minimal constructor */
	public SettlementCalender(String settlementDate) {
		this.settlementDate = settlementDate;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getSettlementDate() {
		return this.settlementDate;
	}

	public void setSettlementDate(String settlementDate) {
		this.settlementDate = settlementDate;
	}

	public String getExchTranDate() {
		return this.exchTranDate;
	}

	public void setExchTranDate(String exchTranDate) {
		this.exchTranDate = exchTranDate;
	}

	public String getMicOid() {
		return this.micOid;
	}

	public void setMicOid(String micOid) {
		this.micOid = micOid;
	}

	public String getMarketOid() {
		return this.marketOid;
	}

	public void setMarketOid(String marketOid) {
		this.marketOid = marketOid;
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
		if (!(other instanceof SettlementCalender))
			return false;
		SettlementCalender castOther = (SettlementCalender) other;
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
