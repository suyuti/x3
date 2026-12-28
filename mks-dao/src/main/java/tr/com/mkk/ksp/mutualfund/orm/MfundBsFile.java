package tr.com.mkk.ksp.mutualfund.orm;

import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Clob;
import java.util.Date;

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
@DynamicUpdate
@DynamicInsert
@Table(name = "MFUND_BS_FILE")
@Where(clause = "RECORD_STATUS='A'")
public class MfundBsFile implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "FILE_NAME")
	private String fileName;

	@Column(name = "ISIN_MIC_OID")
	private String isinMicOid;

	@Column(name = "AK_MBR_ID_OID")
	private String akMbrIdOid;

	@Column(name = "IH_MBR_ID_OID")
	private String ihMbrIdOid;

	@Column(name = "BUY_TOTAL_AMOUNT")
	private BigDecimal buyTotalAmount;

	@Column(name = "SELL_TOTAL_AMOUNT")
	private BigDecimal sellTotalAmount;

	@Column(name = "PACKAGE_SIZE")
	private int packageSize;

	@Column(name = "FILE_CONTENT_LOB")
	private Clob fileContentLob;

	@Column(name = "RECORD_DATE")
	private Date recordDate;

	@Column(name = "OP_STAT")
	private String opStat;

	@Column(name = "ENT_MSG_ID_OID")
	private String entMsgIdOid;

	@Column(name = "APP_CANC_MSG_ID_OID")
	private String appCanctMsgIdOid;

	@Column(name = "FIRST_ACPT_REFS_MSG_ID_OID")
	private String firstAcptRefsMsgIdOid;

	@Column(name = "ACPT_REFS_MSG_ID_OID")
	private String acptRefsMsgIdOid;

	@Column(name = "ADD_DEF_CODE_OID")
	private String addDefCodeOid;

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

	public String getIsinMicOid() {
		return isinMicOid;
	}

	public void setIsinMicOid(String isinMicOid) {
		this.isinMicOid = isinMicOid;
	}

	public String getAkMbrIdOid() {
		return akMbrIdOid;
	}

	public void setAkMbrIdOid(String akMbrIdOid) {
		this.akMbrIdOid = akMbrIdOid;
	}

	public String getIhMbrIdOid() {
		return ihMbrIdOid;
	}

	public void setIhMbrIdOid(String ihMbrIdOid) {
		this.ihMbrIdOid = ihMbrIdOid;
	}

	public BigDecimal getBuyTotalAmount() {
		return buyTotalAmount;
	}

	public void setBuyTotalAmount(BigDecimal buyTotalAmount) {
		this.buyTotalAmount = buyTotalAmount;
	}

	public BigDecimal getSellTotalAmount() {
		return sellTotalAmount;
	}

	public void setSellTotalAmount(BigDecimal sellTotalAmount) {
		this.sellTotalAmount = sellTotalAmount;
	}

	public int getPackageSize() {
		return packageSize;
	}

	public void setPackageSize(int packageSize) {
		this.packageSize = packageSize;
	}

	public Clob getFileContentLob() {
		return fileContentLob;
	}

	public void setFileContentLob(Clob fileContentLob) {
		this.fileContentLob = fileContentLob;
	}

	public Date getRecordDate() {
		return recordDate;
	}

	public void setRecordDate(Date recordDate) {
		this.recordDate = recordDate;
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

	public String getFirstAcptRefsMsgIdOid() {
		return firstAcptRefsMsgIdOid;
	}

	public void setFirstAcptRefsMsgIdOid(String firstAcptRefsMsgIdOid) {
		this.firstAcptRefsMsgIdOid = firstAcptRefsMsgIdOid;
	}

	public String getAcptRefsMsgIdOid() {
		return acptRefsMsgIdOid;
	}

	public void setAcptRefsMsgIdOid(String acptRefsMsgIdOid) {
		this.acptRefsMsgIdOid = acptRefsMsgIdOid;
	}

	public String getAddDefCodeOid() {
		return addDefCodeOid;
	}

	public void setAddDefCodeOid(String addDefCodeOid) {
		this.addDefCodeOid = addDefCodeOid;
	}

	public MfundBsFile() {

	}

	public MfundBsFile(String objid, String fileName, Clob fileContentLob, Date recordDate, String opStat, String entMsgIdOid,
	        String appCanctMsgIdOid, String firstAcptRefsMsgIdOid,
	        String acptRefsMsgIdOid) {
		super();
		this.objid = objid;
		this.fileName = fileName;
		this.fileContentLob = fileContentLob;
		this.recordDate = recordDate;
		this.opStat = opStat;
		this.entMsgIdOid = entMsgIdOid;
		this.appCanctMsgIdOid = appCanctMsgIdOid;
		this.firstAcptRefsMsgIdOid = firstAcptRefsMsgIdOid;
		this.acptRefsMsgIdOid = acptRefsMsgIdOid;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof MfundBsFile))
			return false;
		MfundBsFile castOther = (MfundBsFile) other;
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
