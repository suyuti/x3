package tr.com.mkk.ksp.income.orm;

import java.io.Serializable;
import java.math.BigDecimal;

import javax.persistence.Column;
import javax.persistence.Convert;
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

import tr.com.mkk.dao.hibernate.converter.DateStringConverter;

@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "INC_ACC_CALCS")
@Where(clause = "RECORD_STATUS='A'")
public class IncomeAccountCalc implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "PROCESS_DATE")
	@Convert(converter = DateStringConverter.class)
	private String processDate;

	@Column(name = "INC_DEF_OID")
	private String incomeDefOid;

	@Column(name = "INC_SEG_OID")
	private String incomeSegOid;

	@Column(name = "CSD_ACC_ID_OID")
	private String csdAccIdOid;

	@Column(name = "GERCEK_TUZEL")
	private String gercekTuzel;

	@Column(name = "MATRAH")
	private BigDecimal matrah;

	@Column(name = "INCOME_AMOUNT")
	private BigDecimal incomeAmount;

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getProcessDate() {
		return this.processDate;
	}

	public void setProcessDate(String processDate) {
		this.processDate = processDate;
	}

	public String getIncomeDefOid() {
		return this.incomeDefOid;
	}

	public void setIncomeDefOid(String incomeDefOid) {
		this.incomeDefOid = incomeDefOid;
	}

	public String getIncomeSegOid() {
		return this.incomeSegOid;
	}

	public void setIncomeSegOid(String incomeSegOid) {
		this.incomeSegOid = incomeSegOid;
	}

	public String getCsdAccIdOid() {
		return this.csdAccIdOid;
	}

	public void setCsdAccIdOid(String csdAccIdOid) {
		this.csdAccIdOid = csdAccIdOid;
	}

	public String getGercekTuzel() {
		return this.gercekTuzel;
	}

	public void setGercekTuzel(String gercekTuzel) {
		this.gercekTuzel = gercekTuzel;
	}

	public BigDecimal getMatrah() {
		return this.matrah;
	}

	public void setMatrah(BigDecimal matrah) {
		this.matrah = matrah;
	}

	public BigDecimal getIncomeAmount() {
		return this.incomeAmount;
	}

	public void setIncomeAmount(BigDecimal incomeAmount) {
		this.incomeAmount = incomeAmount;
	}

	public String toString() {
		return new ToStringBuilder(this)
				.append("objid", getObjid())
				.toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof IncomeAccountCalc))
			return false;
		IncomeAccountCalc castOther = (IncomeAccountCalc) other;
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