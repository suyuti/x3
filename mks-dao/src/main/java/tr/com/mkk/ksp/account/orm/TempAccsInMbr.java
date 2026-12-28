package tr.com.mkk.ksp.account.orm;

import java.io.Serializable;
import java.util.Date;
import java.util.Set;

import javax.persistence.Column;
import javax.persistence.Convert;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.OneToMany;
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

/**
 * @author Hibernate CodeGenerator
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "TEMP_ACCS_IN_MBRS")
@Where(clause = "RECORD_STATUS='A'")
public class TempAccsInMbr implements Serializable {

	private static final long serialVersionUID = 1L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** nullable persistent field */
	@Column(name = "MSG_ID_OID")
	private String msgIdOid;

	/** nullable persistent field */
	@Column(name = "MSG_DATE")
	@Convert(converter = DateStringConverter.class)
	private String msgDate;

	/** nullable persistent field */
	@Column(name = "OP_STAT")
	private String opStat;

	/** nullable persistent field */
	@NotNull(message = "[TEMP_ACCS_IN_MBRS] tablosundaki [MBR_ID] kolonu zorunlu bir alandır.")
	@Column(name = "MBR_ID")
	private String mbrId;

	/** nullable persistent field */
	@NotNull(message = "[TEMP_ACCS_IN_MBRS] tablosundaki [MBR_ACC_NO] kolonu zorunlu bir alandır.")
	@Column(name = "MBR_ACC_NO")
	private String mbrAccNo;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** persistent field */
	@OneToMany(mappedBy = "accMbr")
	@Where(clause = "RECORD_STATUS='A'")
	private Set<TempInvestor> investors;

	/** full constructor */
	public TempAccsInMbr(String msgIdOid, String msgDate, String opStat, String mbrId, String mbrAccNo, String recordStatus, 
	          Set investors) {
		this.msgIdOid = msgIdOid;
		this.msgDate = msgDate;
		this.opStat = opStat;
		this.mbrId = mbrId;
		this.mbrAccNo = mbrAccNo;
		this.recordStatus = recordStatus;

		this.investors = investors;
	}

	/** default constructor */
	public TempAccsInMbr() {
	}

	/** minimal constructor */
	public TempAccsInMbr(Set investors) {
		this.investors = investors;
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

	public String getMsgDate() {
		return this.msgDate;
	}

	public void setMsgDate(String msgDate) {
		this.msgDate = msgDate;
	}

	public String getOpStat() {
		return this.opStat;
	}

	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}

	public String getMbrId() {
		return this.mbrId;
	}

	public void setMbrId(String mbrId) {
		this.mbrId = mbrId;
	}

	public String getMbrAccNo() {
		return this.mbrAccNo;
	}

	public void setMbrAccNo(String mbrAccNo) {
		this.mbrAccNo = mbrAccNo;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public Set getInvestors() {
		return this.investors;
	}

	public void setInvestors(Set investors) {
		this.investors = investors;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof TempAccsInMbr))
			return false;
		TempAccsInMbr castOther = (TempAccsInMbr) other;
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
