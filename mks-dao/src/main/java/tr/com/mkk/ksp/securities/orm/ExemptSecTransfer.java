package tr.com.mkk.ksp.securities.orm;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;

import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "EXEMPT_SECURITY_TRANSFERS")
@Where(clause = "RECORD_STATUS='A'")
public class ExemptSecTransfer implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[EXEMPT_SECURITY_TRANSFERS] tablosundaki [ISIN_MIC_OID] kolonu zorunlu bir alandır.")
	@Column(name = "ISIN_MIC_OID")
	private String isinMicOid;

	@NotNull(message = "[EXEMPT_SECURITY_TRANSFERS] tablosundaki [END_DATE] kolonu zorunlu bir alandır.")
	@Column(name = "END_DATE")
	private Date endDate;

	@NotNull(message = "[EXEMPT_SECURITY_TRANSFERS] tablosundaki [DESCRIPTION] kolonu zorunlu bir alandır.")
	@Column(name = "DESCRIPTION")
	private String description;

	@NotNull(message = "[EXEMPT_SECURITY_TRANSFERS] tablosundaki [OP_STAT] kolonu zorunlu bir alandır.")
	@Column(name = "OP_STAT")
	private String opStat;

	@NotNull(message = "[EXEMPT_SECURITY_TRANSFERS] tablosundaki [ENTRY_MSG_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "ENTRY_MSG_ID_OID")
	private String entMsgIdOid;

	@Column(name = "APPROVE_MSG_ID_OID")
	private String appMsgIdOid;

	@Column(name = "CANCEL_MSG_ID_OID")
	private String canMsgIdOid;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	public String getAppMsgIdOid() {
		return appMsgIdOid;
	}

	public void setAppMsgIdOid(String appMsgIdOid) {
		this.appMsgIdOid = appMsgIdOid;
	}

	public String getCanMsgIdOid() {
		return canMsgIdOid;
	}

	public void setCanMsgIdOid(String canMsgIdOid) {
		this.canMsgIdOid = canMsgIdOid;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public Date getEndDate() {
		return endDate;
	}

	public void setEndDate(Date endDate) {
		this.endDate = endDate;
	}

	public String getEntMsgIdOid() {
		return entMsgIdOid;
	}

	public void setEntMsgIdOid(String entMsgIdOid) {
		this.entMsgIdOid = entMsgIdOid;
	}

	public String getIsinMicOid() {
		return isinMicOid;
	}

	public void setIsinMicOid(String isinMicOid) {
		this.isinMicOid = isinMicOid;
	}

	public String getOpStat() {
		return opStat;
	}

	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}

	public String getRecordStatus() {
		return recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}
}
