package tr.com.mkk.ksp.unknownshare.orm;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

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
@Table(name = "ADD_DEF_CODE_TRANS")
@Where(clause = "RECORD_STATUS='A'")
public class AddDefCodeTrans implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "MSG_ID_OID")
	private String msgIdOid;

	@Column(name = "MSG_SEQ_NO")
	private BigDecimal msgSeqNo;

	@Column(name = "MBR_ID_OID")
	private String mbrIdOid;

	@Column(name = "INV_ACC_ID_OID")
	private String invAccIdOid;

	@Column(name = "INV_SUB_ACC_ID_OID")
	private String invSubAccIdOid;

	@NotNull(message = "[ADD_DEF_CODE_TRANS] tablosundaki [ISIN_MIC_OID] kolonu zorunlu bir alandır.")
	@Column(name = "ISIN_MIC_OID")
	private String isinMicOid;

	@NotNull(message = "[ADD_DEF_CODE_TRANS] tablosundaki [OLD_ISIN_MIC_OID] kolonu zorunlu bir alandır.")
	@Column(name = "OLD_ISIN_MIC_OID")
	private String oldIsinMicOid;

	@Column(name = "OLD_ADD_DEF_CODE_OID")
	private String oldAddDefOid;

	@Column(name = "ADD_DEF_CODE_OID")
	private String addDefOid;

	@Column(name = "AMOUNT")
	private BigDecimal Amount;

	@Column(name = "TRANSFORM_DATE")
	@Convert(converter = DateStringConverter.class)
	private String transformDate;

	@Column(name = "TRANSFORM_REF_NO")
	private BigDecimal refNo;

	@Column(name = "OP_STAT")
	private String opStat;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@Column(name = "REGISTRY_NO_OID")
	private String regNoIdOid;

	@Column(name = "PL_RET_REF_NO")
	private String plRetRefNo;

	@Column(name = "AK_TRANSF_APP_DATE")
	@Convert(converter = DateStringConverter.class)
	private String akTransfAppDate;

	@Column(name = "KAP_PUB_DATE")
	private Date kapPubDate;

	@Column(name = "AK_TRANSF_APP_TIME")
	private String akTransfAppTime;

	@Column(name = "REG_PRICE")
	private BigDecimal regPrice;

	@Column(name = "FIN_OP_PRICE")
	private BigDecimal finOpPrice;

	@Column(name = "SELLING_PERIOD")
	private String sellingPeriod;

	@Column(name = "TALIMAT_KODU")
	private String talimatKodu;

	@Column(name = "PL_LIST_OID")
	private String plListOid;

	@Column(name = "ERROR_CODE")
	private String errorCode;

	@Column(name = "DEBIT_CONSTR")
	private String debitConstraint;

	@Column(name = "SWIFT_PROCESS_REF")
	private String swiftProcessRef;

	@Column(name = "SOURCE")
	private String source;

	@Column(name = "RHNA_INV_OID")
	private String rhnaInvOid;

	@Column(name = "KAP_EVENT_ID")
	private String kapEventId;
	
	@Column(name = "SALES_FORM")
	private String salesForm;
	
	@Column(name = "DESCRIPTION")
	private String description;

	/** full constructor */
	public AddDefCodeTrans(String msgIdOid, BigDecimal msgSeqNo, String mbrIdOid, String invAccIdOid, String invSubAccIdOid, String isinMicOid,
	        String oldIsinMicOid, String oldAddDefOid, String addDefOid, BigDecimal Amount, String transformDate, BigDecimal refNo, String opStat,
	        String recordStatus, String regNoIdOid, String plRetRefNo, String akTransfAppDate, BigDecimal regPrice, BigDecimal finOpPrice,
	        String sellingPeriod, String talimatKodu, String plListOid, String errorCode, String debitConstraint, String akTransfAppTime,
	        Date kapPubDate, String rhnaInvOid, String description) {
		this.msgIdOid = msgIdOid;
		this.msgSeqNo = msgSeqNo;
		this.mbrIdOid = mbrIdOid;
		this.invAccIdOid = invAccIdOid;
		this.invSubAccIdOid = invSubAccIdOid;
		this.isinMicOid = isinMicOid;
		this.oldIsinMicOid = oldIsinMicOid;
		this.oldAddDefOid = oldAddDefOid;
		this.addDefOid = addDefOid;
		this.Amount = Amount;
		this.transformDate = transformDate;
		this.refNo = refNo;
		this.opStat = opStat;
		this.recordStatus = recordStatus;
		this.regNoIdOid = regNoIdOid;
		this.plRetRefNo = plRetRefNo;
		this.akTransfAppDate = akTransfAppDate;
		this.regPrice = regPrice;
		this.finOpPrice = finOpPrice;
		this.sellingPeriod = sellingPeriod;
		this.talimatKodu = talimatKodu;
		this.plListOid = plListOid;
		this.errorCode = errorCode;
		this.debitConstraint = debitConstraint;
		this.akTransfAppTime = akTransfAppTime;
		this.kapPubDate = kapPubDate;
		this.rhnaInvOid = rhnaInvOid;
		this.description = description;
	}

	/** default constructor */
	public AddDefCodeTrans() {
	}

	/** minimal constructor */
	public AddDefCodeTrans(String isinMicOid, String oldIsinMicOid) {
		this.isinMicOid = isinMicOid;
		this.oldIsinMicOid = oldIsinMicOid;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getMsgIdOid() {
		return this.msgIdOid;
	}

	public void setMsgIdOid(String msgIdOid) {
		this.msgIdOid = msgIdOid;
	}

	public BigDecimal getMsgSeqNo() {
		return this.msgSeqNo;
	}

	public void setMsgSeqNo(BigDecimal msgSeqNo) {
		this.msgSeqNo = msgSeqNo;
	}

	public String getMbrIdOid() {
		return this.mbrIdOid;
	}

	public void setMbrIdOid(String mbrIdOid) {
		this.mbrIdOid = mbrIdOid;
	}

	public String getInvAccIdOid() {
		return this.invAccIdOid;
	}

	public void setInvAccIdOid(String invAccIdOid) {
		this.invAccIdOid = invAccIdOid;
	}

	public String getInvSubAccIdOid() {
		return this.invSubAccIdOid;
	}

	public void setInvSubAccIdOid(String invSubAccIdOid) {
		this.invSubAccIdOid = invSubAccIdOid;
	}

	public String getIsinMicOid() {
		return this.isinMicOid;
	}

	public void setIsinMicOid(String isinMicOid) {
		this.isinMicOid = isinMicOid;
	}

	public String getOldIsinMicOid() {
		return this.oldIsinMicOid;
	}

	public void setOldIsinMicOid(String oldIsinMicOid) {
		this.oldIsinMicOid = oldIsinMicOid;
	}

	public String getOldAddDefOid() {
		return this.oldAddDefOid;
	}

	public void setOldAddDefOid(String oldAddDefOid) {
		this.oldAddDefOid = oldAddDefOid;
	}

	public String getAddDefOid() {
		return this.addDefOid;
	}

	public void setAddDefOid(String addDefOid) {
		this.addDefOid = addDefOid;
	}

	public BigDecimal getAmount() {
		return this.Amount;
	}

	public void setAmount(BigDecimal Amount) {
		this.Amount = Amount;
	}

	public String getTransformDate() {
		return this.transformDate;
	}

	public void setTransformDate(String transformDate) {
		this.transformDate = transformDate;
	}

	public BigDecimal getRefNo() {
		return this.refNo;
	}

	public void setRefNo(BigDecimal refNo) {
		this.refNo = refNo;
	}

	public String getOpStat() {
		return this.opStat;
	}

	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String getRegNoIdOid() {
		return this.regNoIdOid;
	}

	public void setRegNoIdOid(String regNoIdOid) {
		this.regNoIdOid = regNoIdOid;
	}

	public String getPlRetRefNo() {
		return this.plRetRefNo;
	}

	public void setPlRetRefNo(String plRetRefNo) {
		this.plRetRefNo = plRetRefNo;
	}

	public String getAkTransfAppDate() {
		return this.akTransfAppDate;
	}

	public void setAkTransfAppDate(String akTransfAppDate) {
		this.akTransfAppDate = akTransfAppDate;
	}

	public String getAkTransfAppTime() {
		return akTransfAppTime;
	}

	public void setAkTransfAppTime(String akTransfAppTime) {
		this.akTransfAppTime = akTransfAppTime;
	}

	public BigDecimal getRegPrice() {
		return this.regPrice;
	}

	public void setRegPrice(BigDecimal regPrice) {
		this.regPrice = regPrice;
	}

	public BigDecimal getFinOpPrice() {
		return this.finOpPrice;
	}

	public void setFinOpPrice(BigDecimal finOpPrice) {
		this.finOpPrice = finOpPrice;
	}

	public String getSellingPeriod() {
		return this.sellingPeriod;
	}

	public void setSellingPeriod(String sellingPeriod) {
		this.sellingPeriod = sellingPeriod;
	}

	public String getTalimatKodu() {
		return this.talimatKodu;
	}

	public void setTalimatKodu(String talimatKodu) {
		this.talimatKodu = talimatKodu;
	}

	public String getPlListOid() {
		return this.plListOid;
	}

	public void setPlListOid(String plListOid) {
		this.plListOid = plListOid;
	}

	public String getErrorCode() {
		return this.errorCode;
	}

	public void setErrorCode(String errorCode) {
		this.errorCode = errorCode;
	}

	public String getDebitConstraint() {
		return this.debitConstraint;
	}

	public void setDebitConstraint(String debitConstraint) {
		this.debitConstraint = debitConstraint;
	}

	public Date getKapPubDate() {
		return kapPubDate;
	}

	public void setKapPubDate(Date kapPubDate) {
		this.kapPubDate = kapPubDate;
	}

	public String getSwiftProcessRef() {
		return swiftProcessRef;
	}

	public void setSwiftProcessRef(String swiftProcessRef) {
		this.swiftProcessRef = swiftProcessRef;
	}

	public String getSource() {
		return source;
	}

	public void setSource(String source) {
		this.source = source;
	}

	public String getRhnaInvOid() {
		return rhnaInvOid;
	}

	public void setRhnaInvOid(String rhnaInvOid) {
		this.rhnaInvOid = rhnaInvOid;
	}

	public String getKapEventId() {
		return kapEventId;
	}

	public void setKapEventId(String kapEventId) {
		this.kapEventId = kapEventId;
	}
	
	public String getSalesForm() {
		return this.salesForm;
	}

	public void setSalesForm(String salesForm) {
		this.salesForm = salesForm;
	}

	public String getDescription() {
		return this.description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof AddDefCodeTrans))
			return false;
		AddDefCodeTrans castOther = (AddDefCodeTrans) other;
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
