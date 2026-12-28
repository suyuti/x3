package tr.com.mkk.ksp.securities.orm;

import java.io.Serializable;
import java.math.BigDecimal;

import javax.persistence.Column;
import javax.persistence.Convert;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;

import tr.com.mkk.dao.hibernate.converter.DateStringConverter;

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "OPPOSES_LOGS")
@Where(clause = "RECORD_STATUS='A'")
public class OpposesLog implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "NOTIF_DATE")
	@Convert(converter = DateStringConverter.class)
	private String notificationDate;

	@Column(name = "COURT_NAME")
	private String courtName;

	@Column(name = "MBR_ID_OID")
	private String mbrIdOid;

	@Column(name = "INV_ACC_ID_OID")
	private String invAccIdOid;

	@Column(name = "OPPOSE_REFNO")
	private BigDecimal opposeRefNo;

	@Column(name = "FILE_NO")
	private String fileNo;

	@Column(name = "OPPOSE_STAT")
	private String statCode;

	@Column(name = "SEC_STAT")
	private String secStat;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	public OpposesLog() {
	}

	public OpposesLog(String objid, String notificationDate, String courtName, String mbrIdOid, String invAccIdOid, BigDecimal opposeRefNo,
	        String statCode, String fileNo, String recordStatus, String secStat) {
		this.objid = objid;
		this.notificationDate = notificationDate;
		this.courtName = courtName;
		this.mbrIdOid = mbrIdOid;
		this.invAccIdOid = invAccIdOid;
		this.opposeRefNo = opposeRefNo;
		this.statCode = statCode;
		this.fileNo = fileNo;
		this.recordStatus = recordStatus;
		this.secStat = secStat;
	}

	public String getCourtName() {
		return courtName;
	}

	public void setCourtName(String courtName) {
		this.courtName = courtName;
	}

	public String getFileNo() {
		return fileNo;
	}

	public void setFileNo(String fileNo) {
		this.fileNo = fileNo;
	}

	public String getInvAccIdOid() {
		return invAccIdOid;
	}

	public void setInvAccIdOid(String invAccIdOid) {
		this.invAccIdOid = invAccIdOid;
	}

	public String getMbrIdOid() {
		return mbrIdOid;
	}

	public void setMbrIdOid(String mbrIdOid) {
		this.mbrIdOid = mbrIdOid;
	}

	public String getNotificationDate() {
		return notificationDate;
	}

	public void setNotificationDate(String notificationDate) {
		this.notificationDate = notificationDate;
	}

	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public BigDecimal getOpposeRefNo() {
		return opposeRefNo;
	}

	public void setOpposeRefNo(BigDecimal opposeRefNo) {
		this.opposeRefNo = opposeRefNo;
	}

	public String getRecordStatus() {
		return recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String getSecStat() {
		return secStat;
	}

	public void setSecStat(String secStat) {
		this.secStat = secStat;
	}

	public String getStatCode() {
		return statCode;
	}

	public void setStatCode(String statCode) {
		this.statCode = statCode;
	}

}
