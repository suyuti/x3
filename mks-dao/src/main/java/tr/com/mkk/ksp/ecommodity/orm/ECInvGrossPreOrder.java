package tr.com.mkk.ksp.ecommodity.orm;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Convert;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;

import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.Fetch;
import org.hibernate.annotations.FetchMode;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;

import tr.com.mkk.dao.hibernate.converter.DateStringConverter;

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "EC_INV_GROSS_PRE_ORDERS")
@Where(clause = "RECORD_STATUS='A'")
public class ECInvGrossPreOrder implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "CONTRACT_NO")
	private String contractNo;

	@Column(name = "CONTRACT_TYPE")
	private String contractType;

	@Column(name = "SETTLEMENT_DATE")
	@Convert(converter = DateStringConverter.class)
	private String settlementDate;

	@Column(name = "TRANSACTION_DATE")
	@Convert(converter = DateStringConverter.class)
	private String transactionDate;

	@Column(name = "SELLER_MBR_ID_OID")
	private String sellerMbrIdOid;

	@Column(name = "SELLER_CSD_ACC_ID_OID")
	private String sellerCsdAccIdOid;

	@Column(name = "BUYER_MBR_ID_OID")
	private String buyerMbrIdOid;

	@Column(name = "BUYER_CSD_ACC_ID_OID")
	private String buyerCsdAccIdOid;

	@Column(name = "ISIN_MIC_OID")
	private String isinMicOid;

	@Column(name = "ADD_DEF_CODE_OID")
	private String addDefCodeOid;

	@Column(name = "AMOUNT")
	private BigDecimal amount;

	@Column(name = "INST_OID")
	private String instOid;

	@Column(name = "CANCEL_INST_OID")
	private String cancelInstOid;
	
	@Column(name = "DEPO_DAY_COUNT_EXISTS")
	private String depoDayCountExists;
	
	@Column(name = "OP_STAT")
	private String opStat; 
	
	@Column(name = "PTP_MSG_ID_OID")
	private String ptpMsgIdOid;
	
	@Column(name = "ERROR_CODE_OID")
	private String errorCodeOid;

	@OneToMany(mappedBy = "preOrder", fetch = FetchType.EAGER, cascade = CascadeType.ALL)
	@Fetch(FetchMode.JOIN)
	@Where(clause = "RECORD_STATUS='A'")
	private List<ECInvGrossPreOrderDgs> preOrderDGS;
	
	public ECInvGrossPreOrder() {
		preOrderDGS = new ArrayList<>();
	}

	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getContractNo() {
		return contractNo;
	}

	public void setContractNo(String contractNo) {
		this.contractNo = contractNo;
	}

	public String getContractType() {
		return contractType;
	}

	public void setContractType(String contractType) {
		this.contractType = contractType;
	}

	public String getSettlementDate() {
		return settlementDate;
	}

	public void setSettlementDate(String settlementDate) {
		this.settlementDate = settlementDate;
	}

	public String getTransactionDate() {
		return transactionDate;
	}

	public void setTransactionDate(String transactionDate) {
		this.transactionDate = transactionDate;
	}

	public String getSellerMbrIdOid() {
		return sellerMbrIdOid;
	}

	public void setSellerMbrIdOid(String sellerMbrIdOid) {
		this.sellerMbrIdOid = sellerMbrIdOid;
	}

	public String getSellerCsdAccIdOid() {
		return sellerCsdAccIdOid;
	}

	public void setSellerCsdAccIdOid(String sellerCsdAccIdOid) {
		this.sellerCsdAccIdOid = sellerCsdAccIdOid;
	}

	public String getBuyerMbrIdOid() {
		return buyerMbrIdOid;
	}

	public void setBuyerMbrIdOid(String buyerMbrIdOid) {
		this.buyerMbrIdOid = buyerMbrIdOid;
	}

	public String getBuyerCsdAccIdOid() {
		return buyerCsdAccIdOid;
	}

	public void setBuyerCsdAccIdOid(String buyerCsdAccIdOid) {
		this.buyerCsdAccIdOid = buyerCsdAccIdOid;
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

	public BigDecimal getAmount() {
		return amount;
	}

	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}

	public String getInstOid() {
		return instOid;
	}

	public void setInstOid(String instOid) {
		this.instOid = instOid;
	}

	public String getCancelInstOid() {
		return cancelInstOid;
	}

	public void setCancelInstOid(String cancelInstOid) {
		this.cancelInstOid = cancelInstOid;
	}
	
	public String getDepoDayCountExists() {
		return depoDayCountExists;
	}

	public void setDepoDayCountExists(String depoDayCountExists) {
		this.depoDayCountExists = depoDayCountExists;
	}

	public String getOpStat() {
		return opStat;
	}

	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}

	public String getPtpMsgIdOid() {
		return ptpMsgIdOid;
	}

	public void setPtpMsgIdOid(String ptpMsgIdOid) {
		this.ptpMsgIdOid = ptpMsgIdOid;
	}

	public List<ECInvGrossPreOrderDgs> getPreOrderDGS() {
		return preOrderDGS;
	}

	public void setPreOrderDGS(List<ECInvGrossPreOrderDgs> preOrderDGS) {
		this.preOrderDGS = preOrderDGS;
	}
	
	public String getErrorCodeOid() {
		return errorCodeOid;
	}

	public void setErrorCodeOid(String errorCodeOid) {
		this.errorCodeOid = errorCodeOid;
	}
	
	public void addPreOrderDGS(ECInvGrossPreOrderDgs preOrderDGS) {
		this.preOrderDGS.add(preOrderDGS);
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof ECInvGrossPreOrder))
			return false;
		ECInvGrossPreOrder castOther = (ECInvGrossPreOrder) other;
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