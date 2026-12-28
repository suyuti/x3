package tr.com.mkk.ksp.income.orm;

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

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "INC_INSTCODE_RELATIONS")
@Where(clause = "RECORD_STATUS='A'")
public class IncomeDefInstCodeRelation implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[INC_INSTCODE_RELATIONS] tablosundaki [INC_CODE_OID] kolonu zorunlu bir alandır.")
	@Column(name = "INC_CODE_OID")
	private String incomeDefOid;

	@NotNull(message = "[INC_INSTCODE_RELATIONS] tablosundaki [INST_CODE_OID] kolonu zorunlu bir alandır.")
	@Column(name = "INST_CODE_OID")
	private String instCodeOid;

	@NotNull(message = "[INC_INSTCODE_RELATIONS] tablosundaki [SEND_RCV] kolonu zorunlu bir alandır.")
	@Column(name = "SEND_RCV")
	private String sendRcv;

	@NotNull(message = "[INC_INSTCODE_RELATIONS] tablosundaki [MBR_INOUT_SEP] kolonu zorunlu bir alandır.")
	@Column(name = "MBR_INOUT_SEP")
	private String mbrInOutSep;

	@NotNull(message = "[INC_INSTCODE_RELATIONS] tablosundaki [CUST_SUBACC_SEP] kolonu zorunlu bir alandır.")
	@Column(name = "CUST_SUBACC_SEP")
	private String custSubAccSep;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** full constructor */
	public IncomeDefInstCodeRelation(String incomeDefOid, String instCodeOid, String sendRcv, String mbrInOutSep, String custSubAccSep) {
		this.incomeDefOid = incomeDefOid;
		this.instCodeOid = instCodeOid;
		this.sendRcv = sendRcv;
		this.mbrInOutSep = mbrInOutSep;
		this.custSubAccSep = custSubAccSep;
	}

	/** default constructor */
	public IncomeDefInstCodeRelation() {
	}

	public String getRecordStatus() {
		return recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String getCustSubAccSep() {
		return custSubAccSep;
	}

	public void setCustSubAccSep(String custSubAccSep) {
		this.custSubAccSep = custSubAccSep;
	}

	public String getIncomeDefOid() {
		return incomeDefOid;
	}

	public void setIncomeDefOid(String incomeDefOid) {
		this.incomeDefOid = incomeDefOid;
	}

	public String getInstCodeOid() {
		return instCodeOid;
	}

	public void setInstCodeOid(String instCodeOid) {
		this.instCodeOid = instCodeOid;
	}

	public String getMbrInOutSep() {
		return mbrInOutSep;
	}

	public void setMbrInOutSep(String mbrInOutSep) {
		this.mbrInOutSep = mbrInOutSep;
	}

	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getSendRcv() {
		return sendRcv;
	}

	public void setSendRcv(String sendRcv) {
		this.sendRcv = sendRcv;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof IncomeDefInstCodeRelation))
			return false;
		IncomeDefInstCodeRelation castOther = (IncomeDefInstCodeRelation) other;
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
