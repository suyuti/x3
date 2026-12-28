package tr.com.mkk.ksp.ecommodity.orm;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;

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
@Table(name = "EC_STOCK_EXCHANGES")
@Where(clause = "RECORD_STATUS='A'")
public class ECStockExchange implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "STOCK_CODE")
	private String stockCode;

	@Column(name = "TVS_STOCK_CODE")
	private String tvsStockCode;

	@Column(name = "STOCK_NAME")
	private String stockName;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@Column(name = "IN_FTP_PARAM")
	private String inFtpParam;

	@Column(name = "OUT_FTP_PARAM")
	private String outFtpParam;

	@Column(name = "IN_PROCESS")
	private Boolean inProcess;

	@Column(name = "OUT_PROCESS")
	private Boolean outProcess;

	/** full constructor */
	public ECStockExchange(String objid, String stockCode, String tvsStockCode, String stockName, String recordStatus) {
		super();
		this.objid = objid;
		this.stockCode = stockCode;
		this.tvsStockCode = tvsStockCode;
		this.stockName = stockName;
		this.recordStatus = recordStatus;
	}

	public ECStockExchange(String stockCode, String stockName, String recordStatus) {
		this.stockCode = stockCode;
		this.stockName = stockName;
		this.recordStatus = recordStatus;
	}

	/** default constructor */
	public ECStockExchange() {
	}

	/** minimal constructor */
	public ECStockExchange(String stockCode, String stockName) {
		this.stockCode = stockCode;
		this.stockName = stockName;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getStockCode() {
		return stockCode;
	}

	public void setStockCode(String stockCode) {
		this.stockCode = stockCode;
	}

	public String getStockName() {
		return stockName;
	}

	public void setStockName(String stockName) {
		this.stockName = stockName;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String getTvsStockCode() {
		return tvsStockCode;
	}

	public void setTvsStockCode(String tvsStockCode) {
		this.tvsStockCode = tvsStockCode;
	}

	public String getInFtpParam() {
		return inFtpParam;
	}

	public void setInFtpParam(String inFtpParam) {
		this.inFtpParam = inFtpParam;
	}

	public String getOutFtpParam() {
		return outFtpParam;
	}

	public void setOutFtpParam(String outFtpParam) {
		this.outFtpParam = outFtpParam;
	}

	public Boolean isInProcess() {
		return inProcess;
	}

	public void setInProcess(Boolean inProcess) {
		this.inProcess = inProcess;
	}

	public Boolean isOutProcess() {
		return outProcess;
	}

	public void setOutProcess(Boolean outProcess) {
		this.outProcess = outProcess;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof ECStockExchange))
			return false;
		ECStockExchange castOther = (ECStockExchange) other;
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