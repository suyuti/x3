package tr.com.mkk.ksp.bistech.orm;

import java.math.BigDecimal;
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
@DynamicUpdate
@DynamicInsert
@Table(name = "BISTECH_ACC_BALANCE_INFOS")
@Where(clause = "RECORD_STATUS='A'")
public class BistechAccBalanceInfos implements java.io.Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 851479756735389430L;
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "MBR_ID_OID")
	private String mbrIdOid;

	@Column(name = "ACC_NO")
	private String accNo;

	@Column(name = "ISIN_MIC_OID")
	private String isinMicOid;

	@Column(name = "AMOUNT")
	private BigDecimal amount;

	@Column(name = "BALANCE_DATE")
	private Date balanceDate;

	@Column(name = "MSG_ID_OID")
	private String msgIdOid;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	public BistechAccBalanceInfos() {
	}

	public BistechAccBalanceInfos(String objid, String mbrIdOid, String accNo, String isinMicOid, BigDecimal amount, String recordStatus) {
		this.objid = objid;
		this.mbrIdOid = mbrIdOid;
		this.accNo = accNo;
		this.isinMicOid = isinMicOid;
		this.amount = amount;
		this.recordStatus = recordStatus;
	}

	public String getObjid() {
		return objid;
	}

	public String getMbrIdOid() {
		return mbrIdOid;
	}

	public void setMbrIdOid(String mbrIdOid) {
		this.mbrIdOid = mbrIdOid;
	}

	public String getAccNo() {
		return accNo;
	}

	public void setAccNo(String accNo) {
		this.accNo = accNo;
	}

	public String getIsinMicOid() {
		return isinMicOid;
	}

	public void setIsinMicOid(String isinMicOid) {
		this.isinMicOid = isinMicOid;
	}

	public BigDecimal getAmount() {
		return amount;
	}

	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}

	public String getRecordStatus() {
		return recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public Date getBalanceDate() {
		return balanceDate;
	}

	public void setBalanceDate(Date balanceDate) {
		this.balanceDate = balanceDate;
	}

	public String getMsgIdOid() {
		return msgIdOid;
	}

	public void setMsgIdOid(String msgIdOid) {
		this.msgIdOid = msgIdOid;
	}

}
