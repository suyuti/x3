package tr.com.mkk.ksp.distress.orm;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Convert;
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

import tr.com.mkk.dao.hibernate.converter.DateStringConverter;

/**
 * @author Hibernate CodeGenerator
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "OFCL_AUCTN_PRNT_LIST")
@Where(clause = "RECORD_STATUS='A'")
public class OfficialActuonPrintList implements Serializable {

	private static final long serialVersionUID = 1L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** persistent field */
	@NotNull(message = "[OFCL_AUCTN_PRNT_LIST] tablosundaki [PRINT_DATE] kolonu zorunlu bir alandır.")
	@Column(name = "PRINT_DATE")
	@Convert(converter = DateStringConverter.class)
	private String printDate;

	/** persistent field */
	@NotNull(message = "[OFCL_AUCTN_PRNT_LIST] tablosundaki [MSG_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MSG_ID_OID")
	private String msgIdOid;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** persistent field */
	@ManyToOne(optional = false)
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "DIST_INFO_OID")
	private DistressInformation distInfo;

	/** full constructor */
	public OfficialActuonPrintList(String printDate, String msgIdOid, String recordStatus,
	        tr.com.mkk.ksp.distress.orm.DistressInformation distInfo) {
		this.printDate = printDate;
		this.msgIdOid = msgIdOid;
		this.recordStatus = recordStatus;
		this.distInfo = distInfo;
	}

	/** default constructor */
	public OfficialActuonPrintList() {
	}

	/** minimal constructor */
	public OfficialActuonPrintList(String printDate, String msgIdOid, tr.com.mkk.ksp.distress.orm.DistressInformation distInfo) {
		this.printDate = printDate;
		this.msgIdOid = msgIdOid;
		this.distInfo = distInfo;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getPrintDate() {
		return this.printDate;
	}

	public void setPrintDate(String printDate) {
		this.printDate = printDate;
	}

	public String getMsgIdOid() {
		return this.msgIdOid;
	}

	public void setMsgIdOid(String msgIdOid) {
		this.msgIdOid = msgIdOid;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public tr.com.mkk.ksp.distress.orm.DistressInformation getDistInfo() {
		return this.distInfo;
	}

	public void setDistInfo(tr.com.mkk.ksp.distress.orm.DistressInformation distInfo) {
		this.distInfo = distInfo;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof OfficialActuonPrintList))
			return false;
		OfficialActuonPrintList castOther = (OfficialActuonPrintList) other;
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
