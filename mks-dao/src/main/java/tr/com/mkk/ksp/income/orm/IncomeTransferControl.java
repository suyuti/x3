package tr.com.mkk.ksp.income.orm;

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

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "INC_TRANS_CTRL")
@Where(clause = "RECORD_STATUS='A'")
public class IncomeTransferControl implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[INC_TRANS_CTRL] tablosundaki [FUNC_CODE] kolonu zorunlu bir alandır.")
	@Column(name = "FUNC_CODE")
	private String funcCode;

	@NotNull(message = "[INC_TRANS_CTRL] tablosundaki [MBR_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MBR_ID_OID")
	private String mbrIdOid;

	@NotNull(message = "[INC_TRANS_CTRL] tablosundaki [FLAG] kolonu zorunlu bir alandır.")
	@Column(name = "FLAG")
	private String flag;

	@NotNull(message = "[INC_TRANS_CTRL] tablosundaki [SEQUENCE] kolonu zorunlu bir alandır.")
	@Column(name = "SEQUENCE")
	private BigDecimal sequence;

	@Column(name = "PARAMETER")
	private String parameter;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	public IncomeTransferControl(String objid, String funcCode, String mbrIdOid, String flag,
	        BigDecimal sequence, String parameter, String recordStatus) {
		this.funcCode = funcCode;
		this.mbrIdOid = mbrIdOid;
		this.flag = flag;
		this.sequence = sequence;
		this.parameter = parameter;
		this.recordStatus = recordStatus;
	}

	/** default constructor */
	public IncomeTransferControl() {
	}

	public String getParameter() {
		return parameter;
	}

	public void setParameter(String parameter) {
		this.parameter = parameter;
	}

	public String getFuncCode() {
		return funcCode;
	}

	public void setFuncCode(String funcCode) {
		this.funcCode = funcCode;
	}

	public String getFlag() {
		return flag;
	}

	public void setFlag(String flag) {
		this.flag = flag;
	}

	public String getMbrIdOid() {
		return mbrIdOid;
	}

	public void setMbrIdOid(String mbrIdOid) {
		this.mbrIdOid = mbrIdOid;
	}

	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getRecordStatus() {
		return recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public BigDecimal getSequence() {
		return sequence;
	}

	public void setSequence(BigDecimal sequence) {
		this.sequence = sequence;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof IncomeTransferControl))
			return false;
		IncomeTransferControl castOther = (IncomeTransferControl) other;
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
