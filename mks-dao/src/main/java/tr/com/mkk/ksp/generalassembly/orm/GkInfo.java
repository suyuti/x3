package tr.com.mkk.ksp.generalassembly.orm;

import java.io.Serializable;
import java.math.BigDecimal;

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
@Table(name = "GK_INFOS")
@Where(clause = "RECORD_STATUS='A'")
public class GkInfo implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[GK_INFOS] tablosundaki [ISSUER_MBR_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "ISSUER_MBR_ID_OID")
	private String issuerMbrOid;

	@NotNull(message = "[GK_INFOS] tablosundaki [ISIN_OID] kolonu zorunlu bir alandır.")
	@Column(name = "ISIN_OID")
	private String isinOid;

	@Column(name = "PLACE")
	private String place;

	@Column(name = "GK_DEFINITION")
	private String gkDef;

	@NotNull(message = "[GK_INFOS] tablosundaki [GK_START_DATE] kolonu zorunlu bir alandır.")
	@Column(name = "GK_START_DATE")
	@Convert(converter = DateStringConverter.class)
	private String startDate;

	@NotNull(message = "[GK_INFOS] tablosundaki [GK_START_TIME] kolonu zorunlu bir alandır.")
	@Column(name = "GK_START_TIME")
	private String startTime;

	@Column(name = "BLKG_APP_START_DATE")
	@Convert(converter = DateStringConverter.class)
	private String blkgAppStartDate;

	@Column(name = "BLKG_APP_START_TIME")
	private String blkgAppStartTime;

	@Column(name = "BLKG_APP_END_DATE")
	@Convert(converter = DateStringConverter.class)
	private String blkgAppEndDate;

	@Column(name = "BLKG_APP_END_TIME")
	private String blkgAppEndTime;

	@Column(name = "BLKG_STOP_END_DATE")
	@Convert(converter = DateStringConverter.class)
	private String blkgStopEndDate;

	@Column(name = "BLKG_STOP_END_TIME")
	private String blkgStopEndTime;

	@Column(name = "BLKG_CANCEL_END_DATE")
	@Convert(converter = DateStringConverter.class)
	private String blkgCancelEndDate;

	@Column(name = "BLKG_CANCEL_END_TIME")
	private String blkgCancelEndTime;

	@NotNull(message = "[GK_INFOS] tablosundaki [GK_REFNO] kolonu zorunlu bir alandır.")
	@Column(name = "GK_REFNO")
	private BigDecimal gkRefNum;

	@Column(name = "OP_STAT")
	private String status;

	@Column(name = "SWIFT_REF_NO")
	private String swiftRefNo;

	@NotNull(message = "[GK_INFOS] tablosundaki [MSG_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MSG_ID_OID")
	private String msgIdOid;

	@Column(name = "GK_TYPE")
	private String gkType;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@Column(name = "KAP_EVENT_ID")
	private String kapEventId;

	/** full constructor */
	public GkInfo(String issuerMbrOid, String isinOid, String place, String gkDef, String startDate, String startTime, String blkgAppStartDate,
	        String blkgAppStartTime, String blkgAppEndDate, String blkgAppEndTime, String blkgStopEndDate, String blkgStopEndTime,
	        BigDecimal gkRefNum, String status, String recordStatus, String gkType, String swiftRefNo) {
		this.issuerMbrOid = issuerMbrOid;
		this.isinOid = isinOid;
		this.place = place;
		this.gkDef = gkDef;
		this.startDate = startDate;
		this.startTime = startTime;
		this.blkgAppStartDate = blkgAppStartDate;
		this.blkgAppStartTime = blkgAppStartTime;
		this.blkgAppEndDate = blkgAppEndDate;
		this.blkgAppEndTime = blkgAppEndTime;
		this.blkgStopEndDate = blkgStopEndDate;
		this.blkgStopEndTime = blkgStopEndTime;
		this.gkRefNum = gkRefNum;
		this.status = status;
		this.recordStatus = recordStatus;
		this.gkType = gkType;
		this.swiftRefNo = swiftRefNo;
	}

	/** default constructor */
	public GkInfo() {
	}

	/** minimal constructor */
	public GkInfo(String issuerMbrOid, String isinOid) {
		this.issuerMbrOid = issuerMbrOid;
		this.isinOid = isinOid;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getIssuerMbrOid() {
		return this.issuerMbrOid;
	}

	public void setIssuerMbrOid(String issuerMbrOid) {
		this.issuerMbrOid = issuerMbrOid;
	}

	public String getIsinOid() {
		return this.isinOid;
	}

	public void setIsinOid(String isinOid) {
		this.isinOid = isinOid;
	}

	public String getPlace() {
		return this.place;
	}

	public void setPlace(String place) {
		this.place = place;
	}

	public String getGkDef() {
		return this.gkDef;
	}

	public void setGkDef(String gkDef) {
		this.gkDef = gkDef;
	}

	public String getStartDate() {
		return this.startDate;
	}

	public void setStartDate(String startDate) {
		this.startDate = startDate;
	}

	public String getStartTime() {
		return this.startTime;
	}

	public void setStartTime(String startTime) {
		this.startTime = startTime;
	}

	public String getBlkgAppStartDate() {
		return this.blkgAppStartDate;
	}

	public void setBlkgAppStartDate(String blkgAppStartDate) {
		this.blkgAppStartDate = blkgAppStartDate;
	}

	public String getBlkgAppStartTime() {
		return this.blkgAppStartTime;
	}

	public void setBlkgAppStartTime(String blkgAppStartTime) {
		this.blkgAppStartTime = blkgAppStartTime;
	}

	public String getBlkgAppEndDate() {
		return this.blkgAppEndDate;
	}

	public void setBlkgAppEndDate(String blkgAppEndDate) {
		this.blkgAppEndDate = blkgAppEndDate;
	}

	public String getBlkgAppEndTime() {
		return this.blkgAppEndTime;
	}

	public void setBlkgAppEndTime(String blkgAppEndTime) {
		this.blkgAppEndTime = blkgAppEndTime;
	}

	public String getBlkgStopEndDate() {
		return this.blkgStopEndDate;
	}

	public void setBlkgStopEndDate(String blkgStopEndDate) {
		this.blkgStopEndDate = blkgStopEndDate;
	}

	public String getBlkgStopEndTime() {
		return this.blkgStopEndTime;
	}

	public void setBlkgStopEndTime(String blkgStopEndTime) {
		this.blkgStopEndTime = blkgStopEndTime;
	}

	public String getBlkgCancelEndDate() {
		return blkgCancelEndDate;
	}

	public void setBlkgCancelEndDate(String blkgCancelEndDate) {
		this.blkgCancelEndDate = blkgCancelEndDate;
	}

	public String getBlkgCancelEndTime() {
		return blkgCancelEndTime;
	}

	public void setBlkgCancelEndTime(String blkgCancelEndTime) {
		this.blkgCancelEndTime = blkgCancelEndTime;
	}

	public BigDecimal getGkRefNum() {
		return this.gkRefNum;
	}

	public void setGkRefNum(BigDecimal gkRefNum) {
		this.gkRefNum = gkRefNum;
	}

	public String getStatus() {
		return this.status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getSwiftRefNo() {
		return this.swiftRefNo;
	}

	public void setSwiftRefNo(String swiftRefNo) {
		this.swiftRefNo = swiftRefNo;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String getGkType() {
		return this.gkType;
	}

	public void setGkType(String gkType) {
		this.gkType = gkType;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof GkInfo))
			return false;
		GkInfo castOther = (GkInfo) other;
		return new EqualsBuilder()
		        .append(this.getObjid(), castOther.getObjid())
		        .isEquals();
	}

	public int hashCode() {
		return new HashCodeBuilder()
		        .append(getObjid())
		        .toHashCode();
	}

	/**
	 * @return Returns the msgIdOid.
	 */
	public String getMsgIdOid() {
		return msgIdOid;
	}

	/**
	 * @param msgIdOid The msgIdOid to set.
	 */
	public void setMsgIdOid(String msgIdOid) {
		this.msgIdOid = msgIdOid;
	}

	public String getKapEventId() {
		return kapEventId;
	}

	public void setKapEventId(String kapEventId) {
		this.kapEventId = kapEventId;
	}

}
