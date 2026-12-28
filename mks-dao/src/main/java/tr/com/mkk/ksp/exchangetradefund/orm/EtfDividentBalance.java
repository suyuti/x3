package tr.com.mkk.ksp.exchangetradefund.orm;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "ETF_DIVIDENT_BALANCES")
@Where(clause = "RECORD_STATUS='A'")
public class EtfDividentBalance implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "MBR_ID")
	private String mbrId;

	@Column(name = "MBR_ACC_NO")
	private String mbrAccNo;

	@Column(name = "SENDER_MBR_ID")
	private String senderMbrId;

	@Column(name = "SENDER_ACC_NO")
	private String senderAccNo;

	@Column(name = "OP_DATE")
	private Date opDate;

	@Column(name = "OP_TYPE")
	private String opType;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	public EtfDividentBalance() {

	}

	public EtfDividentBalance(String objid, String mbrId, String mbrAccNo, String senderMbrId, String senderAccNo, Date opDate, String opType,
	        String recordStatus) {
		this.objid = objid;
		this.mbrId = mbrId;
		this.mbrAccNo = mbrAccNo;
		this.senderMbrId = senderMbrId;
		this.senderAccNo = senderAccNo;
		this.opDate = opDate;
		this.opType = opType;
		this.recordStatus = recordStatus;
	}

	public String getMbrAccNo() {
		return mbrAccNo;
	}

	public void setMbrAccNo(String mbrAccNo) {
		this.mbrAccNo = mbrAccNo;
	}

	public String getMbrId() {
		return mbrId;
	}

	public void setMbrId(String mbrId) {
		this.mbrId = mbrId;
	}

	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public Date getOpDate() {
		return opDate;
	}

	public void setOpDate(Date opDate) {
		this.opDate = opDate;
	}

	public String getOpType() {
		return opType;
	}

	public void setOpType(String opType) {
		this.opType = opType;
	}

	public String getRecordStatus() {
		return recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String getSenderAccNo() {
		return senderAccNo;
	}

	public void setSenderAccNo(String senderAccNo) {
		this.senderAccNo = senderAccNo;
	}

	public String getSenderMbrId() {
		return senderMbrId;
	}

	public void setSenderMbrId(String senderMbrId) {
		this.senderMbrId = senderMbrId;
	}

}
