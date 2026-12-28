package tr.com.mkk.ksp.cash.orm;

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
@Table(name = "CORRBANK_ACC_BALANCE_INFOS")
@Where(clause = "RECORD_STATUS='A'")
public class CorrBankAccBalanceInfos implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "CORRBANK_ACC_OID")
	private String corrBankAccOid;

	@Column(name = "TOTAL_BALANCE")
	private BigDecimal totalBalance;

	@Column(name = "CURR_CODE_OID")
	private String currCodeOid;

	@Column(name = "MSG_ID_OID")
	private String msgIdOid;

	@Column(name = "BALANCE_DATE")
	@Convert(converter = DateStringConverter.class)
	private String balanceDate;

	@Column(name = "BALANCE_TIME")
	private String balanceTime;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** full constructor */
	public CorrBankAccBalanceInfos(String objid, String corrBankAccOid,
	        BigDecimal totalBalance, String currCodeOid, String msgIdOid,
	        String balanceDate, String balanceTime, String recordStatus) {
		this.objid = objid;
		this.corrBankAccOid = corrBankAccOid;
		this.totalBalance = totalBalance;
		this.currCodeOid = currCodeOid;
		this.msgIdOid = msgIdOid;
		this.balanceDate = balanceDate;
		this.balanceTime = balanceTime;
		this.recordStatus = recordStatus;
	}

	/** default constructor */
	public CorrBankAccBalanceInfos() {
	}

	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getCorrBankAccOid() {
		return corrBankAccOid;
	}

	public void setCorrBankAccOid(String corrBankAccOid) {
		this.corrBankAccOid = corrBankAccOid;
	}

	public BigDecimal getTotalBalance() {
		return totalBalance;
	}

	public void setTotalBalance(BigDecimal totalBalance) {
		this.totalBalance = totalBalance;
	}

	public String getCurrCodeOid() {
		return currCodeOid;
	}

	public void setCurrCodeOid(String currCodeOid) {
		this.currCodeOid = currCodeOid;
	}

	public String getMsgIdOid() {
		return msgIdOid;
	}

	public void setMsgIdOid(String msgIdOid) {
		this.msgIdOid = msgIdOid;
	}

	public String getBalanceDate() {
		return balanceDate;
	}

	public void setBalanceDate(String balanceDate) {
		this.balanceDate = balanceDate;
	}

	public String getBalanceTime() {
		return balanceTime;
	}

	public void setBalanceTime(String balanceTime) {
		this.balanceTime = balanceTime;
	}

	public String getRecordStatus() {
		return recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

}
