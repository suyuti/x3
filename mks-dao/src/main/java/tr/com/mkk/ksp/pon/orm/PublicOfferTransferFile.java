package tr.com.mkk.ksp.pon.orm;

import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Clob;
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
@Table(name = "PUBOFF_TRANS_FILE")
@Where(clause = "RECORD_STATUS='A'")
public class PublicOfferTransferFile implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "FILE_NAME")
	private String fileName;

	@Column(name = "PROCESS_DATE")
	private Date processDate;

	@Column(name = "MBR_ID_OID")
	private String mbrIdOid;

	@Column(name = "SDR_ACC_ID_OID")
	private String sdrAccIdOid;

	@Column(name = "ISIN_MIC_OID")
	private String isinMicOid;

	@Column(name = "ADD_DEF_CODE_OID")
	private String addDefCodeOid;

	@Column(name = "FILE_CONTENT")
	private Clob fileContent;

	@Column(name = "OP_STAT")
	private String opStat;

	@Column(name = "ENT_MSG_ID_OID")
	private String entMsgIdOid;

	@Column(name = "APP_CANC_MSG_ID_OID")
	private String appCanctMsgIdOid;

	@Column(name = "TOTAL_AMOUNT")
	private BigDecimal totalAmount;

	@Column(name = "PACKAGE_SIZE")
	private int packageSize;
	
	@Column(name = "VALOR_DATE")
	private Date valorDate;

	public PublicOfferTransferFile() {

	}

	public PublicOfferTransferFile(String objid, String fileName, Date processDate, String mbrIdOid, String sdrAccIdOid, String isinMicOid, String addDefCodeOid, Clob fileContent, String opStat,
	        String entMsgIdOid, String appCanctMsgIdOid, BigDecimal totalAmount, int packageSize, Date valorDate) {
		super();
		this.objid = objid;
		this.fileName = fileName;
		this.processDate = processDate;
		this.mbrIdOid = mbrIdOid;
		this.sdrAccIdOid = sdrAccIdOid;
		this.isinMicOid = isinMicOid;
		this.addDefCodeOid = addDefCodeOid;
		this.fileContent = fileContent;
		this.opStat = opStat;
		this.entMsgIdOid = entMsgIdOid;
		this.appCanctMsgIdOid = appCanctMsgIdOid;
		this.totalAmount = totalAmount;
		this.packageSize = packageSize;
		this.valorDate = valorDate;
	}

	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getFileName() {
		return fileName;
	}

	public void setFileName(String fileName) {
		this.fileName = fileName;
	}

	public Date getProcessDate() {
		return processDate;
	}

	public void setProcessDate(Date processDate) {
		this.processDate = processDate;
	}

	public String getMbrIdOid() {
		return mbrIdOid;
	}

	public void setMbrIdOid(String mbrIdOid) {
		this.mbrIdOid = mbrIdOid;
	}

	public String getSdrAccIdOid() {
		return sdrAccIdOid;
	}

	public void setSdrAccIdOid(String sdrAccIdOid) {
		this.sdrAccIdOid = sdrAccIdOid;
	}

	public String getIsinMicOid() {
		return isinMicOid;
	}

	public void setIsinMicOid(String isinMicOid) {
		this.isinMicOid = isinMicOid;
	}

	public String getAddDefCodeOid() {
		return addDefCodeOid;
	}

	public void setAddDefCodeOid(String addDefCodeOid) {
		this.addDefCodeOid = addDefCodeOid;
	}

	public Clob getFileContent() {
		return fileContent;
	}

	public void setFileContent(Clob fileContent) {
		this.fileContent = fileContent;
	}

	public String getOpStat() {
		return opStat;
	}

	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}

	public String getEntMsgIdOid() {
		return entMsgIdOid;
	}

	public void setEntMsgIdOid(String entMsgIdOid) {
		this.entMsgIdOid = entMsgIdOid;
	}

	public String getAppCanctMsgIdOid() {
		return appCanctMsgIdOid;
	}

	public void setAppCanctMsgIdOid(String appCanctMsgIdOid) {
		this.appCanctMsgIdOid = appCanctMsgIdOid;
	}

	public BigDecimal getTotalAmount() {
		return totalAmount;
	}

	public void setTotalAmount(BigDecimal totalAmount) {
		this.totalAmount = totalAmount;
	}

	public int getPackageSize() {
		return packageSize;
	}

	public void setPackageSize(int packageSize) {
		this.packageSize = packageSize;
	}
	
	public Date getValorDate() {
		return valorDate;
	}

	public void setValorDate(Date valorDate) {
		this.valorDate = valorDate;
	}

}
