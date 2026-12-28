package tr.com.mkk.ksp.securities.orm;

import java.io.Serializable;
import java.math.BigDecimal;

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
@Table(name = "DENOMINATIONS_DESTRUCT_INFO")
@Where(clause = "RECORD_STATUS='A'")
public class DenominationDestructInfo implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[DENOMINATIONS_DESTRUCT_INFO] tablosundaki [ISIN_OID] kolonu zorunlu bir alandır.")
	@Column(name = "ISIN_OID")
	private String isinOid;

	@NotNull(message = "[DENOMINATIONS_DESTRUCT_INFO] tablosundaki [ADD_DEF_CODE_OID] kolonu zorunlu bir alandır.")
	@Column(name = "ADD_DEF_CODE_OID")
	private String secAddDefOid;

	@NotNull(message = "[DENOMINATIONS_DESTRUCT_INFO] tablosundaki [START_SERIALNO] kolonu zorunlu bir alandır.")
	@Column(name = "START_SERIALNO")
	private BigDecimal startSerialNo;

	@NotNull(message = "[DENOMINATIONS_DESTRUCT_INFO] tablosundaki [END_SERIALNO] kolonu zorunlu bir alandır.")
	@Column(name = "END_SERIALNO")
	private BigDecimal endSerialNo;

	@NotNull(message = "[DENOMINATIONS_DESTRUCT_INFO] tablosundaki [SERIES] kolonu zorunlu bir alandır.")
	@Column(name = "SERIES")
	private String series;

	@NotNull(message = "[DENOMINATIONS_DESTRUCT_INFO] tablosundaki [KUPUR] kolonu zorunlu bir alandır.")
	@Column(name = "KUPUR")
	private BigDecimal kupur;

	@Column(name = "SERIES_GROUP")
	private String seriesGroup;

	@NotNull(message = "[DENOMINATIONS_DESTRUCT_INFO] tablosundaki [AMOUNT] kolonu zorunlu bir alandır.")
	@Column(name = "AMOUNT")
	private BigDecimal amount;

	@Column(name = "NOMINEE_BEARER")
	private String nomineeBearer;

	@NotNull(message = "[DENOMINATIONS_DESTRUCT_INFO] tablosundaki [CURR_CODE_OID] kolonu zorunlu bir alandır.")
	@Column(name = "CURR_CODE_OID")
	private String currCodeOid;

	@Column(name = "OP_STAT")
	private String opStat;

	@Column(name = "AP_FLAG")
	private String apFlag;

	@NotNull(message = "[DENOMINATIONS_DESTRUCT_INFO] tablosundaki [MSG_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MSG_ID_OID")
	private String msgIdOid;

	@NotNull(message = "[DENOMINATIONS_DESTRUCT_INFO] tablosundaki [MSG_SEQ_NO] kolonu zorunlu bir alandır.")
	@Column(name = "MSG_SEQ_NO")
	private String msgSeqNo;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	public BigDecimal getAmount() {
		return amount;
	}

	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}

	public String getApFlag() {
		return apFlag;
	}

	public void setApFlag(String apFlag) {
		this.apFlag = apFlag;
	}

	public String getCurrCodeOid() {
		return currCodeOid;
	}

	public void setCurrCodeOid(String currCodeOid) {
		this.currCodeOid = currCodeOid;
	}

	public BigDecimal getEndSerialNo() {
		return endSerialNo;
	}

	public void setEndSerialNo(BigDecimal endSerialNo) {
		this.endSerialNo = endSerialNo;
	}

	public String getIsinOid() {
		return isinOid;
	}

	public void setIsinOid(String isinOid) {
		this.isinOid = isinOid;
	}

	public BigDecimal getKupur() {
		return kupur;
	}

	public void setKupur(BigDecimal kupur) {
		this.kupur = kupur;
	}

	public String getMsgIdOid() {
		return msgIdOid;
	}

	public void setMsgIdOid(String msgIdOid) {
		this.msgIdOid = msgIdOid;
	}

	public String getMsgSeqNo() {
		return msgSeqNo;
	}

	public void setMsgSeqNo(String msgSeqNo) {
		this.msgSeqNo = msgSeqNo;
	}

	public String getNomineeBearer() {
		return nomineeBearer;
	}

	public void setNomineeBearer(String nomineeBearer) {
		this.nomineeBearer = nomineeBearer;
	}

	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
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

	public String getSecAddDefOid() {
		return secAddDefOid;
	}

	public void setSecAddDefOid(String secAddDefOid) {
		this.secAddDefOid = secAddDefOid;
	}

	public String getSeries() {
		return series;
	}

	public void setSeries(String series) {
		this.series = series;
	}

	public String getSeriesGroup() {
		return seriesGroup;
	}

	public void setSeriesGroup(String seriesGroup) {
		this.seriesGroup = seriesGroup;
	}

	public BigDecimal getStartSerialNo() {
		return startSerialNo;
	}

	public void setStartSerialNo(BigDecimal startSerialNo) {
		this.startSerialNo = startSerialNo;
	}

}
