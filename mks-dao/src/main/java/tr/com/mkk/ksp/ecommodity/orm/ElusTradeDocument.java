package tr.com.mkk.ksp.ecommodity.orm;

import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Blob;
import java.sql.Clob;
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
@Table(name = "ELUS_TRADE_DOCUMENT")
@Where(clause = "RECORD_STATUS='A'")
public class ElusTradeDocument implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[ELUS_TRADE_DOCUMENT] tablosundaki [SENDER_MEMBER] kolonu zorunlu bir alandır.")
	@Column(name = "SENDER_MEMBER")
	private String senderMember;

	@NotNull(message = "[ELUS_TRADE_DOCUMENT] tablosundaki [SENDER_REFERENCE] kolonu zorunlu bir alandır.")
	@Column(name = "SENDER_REFERENCE")
	private String senderReference;

	@NotNull(message = "[ELUS_TRADE_DOCUMENT] tablosundaki [PROCESS_DATE] kolonu zorunlu bir alandır.")
	@Column(name = "PROCESS_DATE")
	private String processDate;

	@NotNull(message = "[ELUS_TRADE_DOCUMENT] tablosundaki [MEMBER_CODE] kolonu zorunlu bir alandır.")
	@Column(name = "MEMBER_CODE")
	private String memberCode;

	@NotNull(message = "[ELUS_TRADE_DOCUMENT] tablosundaki [INV_SELLING_OPERATION_NO] kolonu zorunlu bir alandır.")
	@Column(name = "INV_SELLING_OPERATION_NO")
	private String invSellingOperationNo;

	@NotNull(message = "[ELUS_TRADE_DOCUMENT] tablosundaki [INV_SELLING_ACC_NO] kolonu zorunlu bir alandır.")
	@Column(name = "INV_SELLING_ACC_NO")
	private String invSellingAccNo;

	@NotNull(message = "[ELUS_TRADE_DOCUMENT] tablosundaki [INV_BUYING_OPERATION_NO] kolonu zorunlu bir alandır.")
	@Column(name = "INV_BUYING_OPERATION_NO")
	private String invBuyingOperationNo;

	@NotNull(message = "[ELUS_TRADE_DOCUMENT] tablosundaki [INV_BUYING_ACC_NO] kolonu zorunlu bir alandır.")
	@Column(name = "INV_BUYING_ACC_NO")
	private String invBuyingAccNo;

	@NotNull(message = "[ELUS_TRADE_DOCUMENT] tablosundaki [BUYING_IDENTITY_NO] kolonu zorunlu bir alandır.")
	@Column(name = "BUYING_IDENTITY_NO")
	private String buyingIdentityNo;

	@NotNull(message = "[ELUS_TRADE_DOCUMENT] tablosundaki [SELLING_IDENTIY_NO] kolonu zorunlu bir alandır.")
	@Column(name = "SELLING_IDENTIY_NO")
	private String sellingidentityNo;

	@NotNull(message = "[ELUS_TRADE_DOCUMENT] tablosundaki [ISIN] kolonu zorunlu bir alandır.")
	@Column(name = "ISIN")
	private String isin;

	@NotNull(message = "[ELUS_TRADE_DOCUMENT] tablosundaki [LW_MEMBER_CODE] kolonu zorunlu bir alandır.")
	@Column(name = "LW_MEMBER_CODE")
	private String lwMemberCode;

	@NotNull(message = "[ELUS_TRADE_DOCUMENT] tablosundaki [LW_BRANCH_CODE] kolonu zorunlu bir alandır.")
	@Column(name = "LW_BRANCH_CODE")
	private String lwBranchCode;

	@NotNull(message = "[ELUS_TRADE_DOCUMENT] tablosundaki [CONTRACT_NO] kolonu zorunlu bir alandır.")
	@Column(name = "CONTRACT_NO")
	private String contractNo;

	@NotNull(message = "[ELUS_TRADE_DOCUMENT] tablosundaki [QUANTITY] kolonu zorunlu bir alandır.")
	@Column(name = "QUANTITY")
	private String quantity;

	@NotNull(message = "[ELUS_TRADE_DOCUMENT] tablosundaki [UNIT_PRICE] kolonu zorunlu bir alandır.")
	@Column(name = "UNIT_PRICE")
	private BigDecimal unitPrice;

	@NotNull(message = "[ELUS_TRADE_DOCUMENT] tablosundaki [AMOUNT] kolonu zorunlu bir alandır.")
	@Column(name = "AMOUNT")
	private BigDecimal amount;

	@NotNull(message = "[ELUS_TRADE_DOCUMENT] tablosundaki [REGISTRATION_FEE] kolonu zorunlu bir alandır.")
	@Column(name = "REGISTRATION_FEE")
	private String registrationFee;

	@NotNull(message = "[ELUS_TRADE_DOCUMENT] tablosundaki [COMPENSTATE_FUND] kolonu zorunlu bir alandır.")
	@Column(name = "COMPENSTATE_FUND")
	private String compensateFund;

	@NotNull(message = "[ELUS_TRADE_DOCUMENT] tablosundaki [WAREHOUSE_FEE] kolonu zorunlu bir alandır.")
	@Column(name = "WAREHOUSE_FEE")
	private String warehouseFee;

	@NotNull(message = "[ELUS_TRADE_DOCUMENT] tablosundaki [NET_AMOUNT] kolonu zorunlu bir alandır.")
	@Column(name = "NET_AMOUNT")
	private BigDecimal netAmount;

	@Column(name = "REQUEST_XML")
	private Clob requestXml;

	@Column(name = "DOCUMENT")
	private Blob document;

	@Column(name = "IS_DOCUMENT_CREATE")
	private Boolean isDocumentCreate;

	@Column(name = "SELLING_INVESTOR_OID")
	private String sellingInvestorOid;

	@Column(name = "BUYING_INVESTOR_OID")
	private String buyingInvestorOid;

	@Column(name = "INV_SELLING_MBR_ID")
	private String invSellingMbrId;

	@Column(name = "INV_BUYING_MBR_ID")
	private String invBuyingMbrId;

	@Column(name = "OP_STAT")
	private String opStat;

	@Column(name = "FILE_CREATION_DATE")
	private Date fileCreationDate;

	@Column(name = "ULAK_OUTGOING_OID")
	private String ulakOutgoingOid;

	@Column(name = "OP_DATE")
	private Date opDate;

	@Column(name = "PURCHASE_SALE_DOCUMENT_NO")
	private Long purchaseSaleDocumentNo;

	@Column(name = "REQUEST_INFO_ID")
	private String requestInfoId;

	/**
	 * @return the objid
	 */
	public String getObjid() {
		return objid;
	}

	/**
	 * @param objid the objid to set
	 */
	public void setObjid(String objid) {
		this.objid = objid;
	}

	/**
	 * @return the senderMember
	 */
	public String getSenderMember() {
		return senderMember;
	}

	/**
	 * @param senderMember the senderMember to set
	 */
	public void setSenderMember(String senderMember) {
		this.senderMember = senderMember;
	}

	/**
	 * @return the senderReference
	 */
	public String getSenderReference() {
		return senderReference;
	}

	/**
	 * @param senderReference the senderReference to set
	 */
	public void setSenderReference(String senderReference) {
		this.senderReference = senderReference;
	}

	/**
	 * @return the processDate
	 */
	public String getProcessDate() {
		return processDate;
	}

	/**
	 * @param processDate the processDate to set
	 */
	public void setProcessDate(String processDate) {
		this.processDate = processDate;
	}

	/**
	 * @return the invSellingOperationNo
	 */
	public String getInvSellingOperationNo() {
		return invSellingOperationNo;
	}

	/**
	 * @param invSellingOperationNo the invSellingOperationNo to set
	 */
	public void setInvSellingOperationNo(String invSellingOperationNo) {
		this.invSellingOperationNo = invSellingOperationNo;
	}

	/**
	 * @return the invBuyingOperationNo
	 */
	public String getInvBuyingOperationNo() {
		return invBuyingOperationNo;
	}

	/**
	 * @param invBuyingOperationNo the invBuyingOperationNo to set
	 */
	public void setInvBuyingOperationNo(String invBuyingOperationNo) {
		this.invBuyingOperationNo = invBuyingOperationNo;
	}

	/**
	 * @return the buyingIdentityNo
	 */
	public String getBuyingIdentityNo() {
		return buyingIdentityNo;
	}

	/**
	 * @param buyingIdentityNo the buyingIdentityNo to set
	 */
	public void setBuyingIdentityNo(String buyingIdentityNo) {
		this.buyingIdentityNo = buyingIdentityNo;
	}

	/**
	 * @return the sellingidentityNo
	 */
	public String getSellingidentityNo() {
		return sellingidentityNo;
	}

	/**
	 * @param sellingidentityNo the sellingidentityNo to set
	 */
	public void setSellingidentityNo(String sellingidentityNo) {
		this.sellingidentityNo = sellingidentityNo;
	}

	/**
	 * @return the isin
	 */
	public String getIsin() {
		return isin;
	}

	/**
	 * @param isin the isin to set
	 */
	public void setIsin(String isin) {
		this.isin = isin;
	}

	/**
	 * @return the lwMemberCode
	 */
	public String getLwMemberCode() {
		return lwMemberCode;
	}

	/**
	 * @param lwMemberCode the lwMemberCode to set
	 */
	public void setLwMemberCode(String lwMemberCode) {
		this.lwMemberCode = lwMemberCode;
	}

	/**
	 * @return the lwBranchCode
	 */
	public String getLwBranchCode() {
		return lwBranchCode;
	}

	/**
	 * @param lwBranchCode the lwBranchCode to set
	 */
	public void setLwBranchCode(String lwBranchCode) {
		this.lwBranchCode = lwBranchCode;
	}

	/**
	 * @return the contractNo
	 */
	public String getContractNo() {
		return contractNo;
	}

	/**
	 * @param contractNo the contractNo to set
	 */
	public void setContractNo(String contractNo) {
		this.contractNo = contractNo;
	}

	/**
	 * @return the quantity
	 */
	public String getQuantity() {
		return quantity;
	}

	/**
	 * @param quantity the quantity to set
	 */
	public void setQuantity(String quantity) {
		this.quantity = quantity;
	}

	/**
	 * @return the unitPrice
	 */
	public BigDecimal getUnitPrice() {
		return unitPrice;
	}

	/**
	 * @param unitPrice the unitPrice to set
	 */
	public void setUnitPrice(BigDecimal unitPrice) {
		this.unitPrice = unitPrice;
	}

	/**
	 * @return the amount
	 */
	public BigDecimal getAmount() {
		return amount;
	}

	/**
	 * @param amount the amount to set
	 */
	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}

	/**
	 * @return the registrationFee
	 */
	public String getRegistrationFee() {
		return registrationFee;
	}

	/**
	 * @param registrationFee the registrationFee to set
	 */
	public void setRegistrationFee(String registrationFee) {
		this.registrationFee = registrationFee;
	}

	/**
	 * @return the compensateFund
	 */
	public String getCompensateFund() {
		return compensateFund;
	}

	/**
	 * @param compensateFund the compensateFund to set
	 */
	public void setCompensateFund(String compensateFund) {
		this.compensateFund = compensateFund;
	}

	/**
	 * @return the warehouseFee
	 */
	public String getWarehouseFee() {
		return warehouseFee;
	}

	/**
	 * @param warehouseFee the warehouseFee to set
	 */
	public void setWarehouseFee(String warehouseFee) {
		this.warehouseFee = warehouseFee;
	}

	/**
	 * @return the netAmount
	 */
	public BigDecimal getNetAmount() {
		return netAmount;
	}

	/**
	 * @param netAmount the netAmount to set
	 */
	public void setNetAmount(BigDecimal netAmount) {
		this.netAmount = netAmount;
	}

	/**
	 * @return the requestXml
	 */
	public Clob getRequestXml() {
		return requestXml;
	}

	/**
	 * @param requestXml the requestXml to set
	 */
	public void setRequestXml(Clob requestXml) {
		this.requestXml = requestXml;
	}

	/**
	 * @return the document
	 */
	public Blob getDocument() {
		return document;
	}

	/**
	 * @param document the document to set
	 */
	public void setDocument(Blob document) {
		this.document = document;
	}

	/**
	 * @return the isDocumentCreate
	 */
	public Boolean getIsDocumentCreate() {
		return isDocumentCreate;
	}

	/**
	 * @param isDocumentCreate the isDocumentCreate to set
	 */
	public void setIsDocumentCreate(Boolean isDocumentCreate) {
		this.isDocumentCreate = isDocumentCreate;
	}

	/**
	 * @return the opStat
	 */
	public String getOpStat() {
		return opStat;
	}

	/**
	 * @param opStat the opStat to set
	 */
	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}

	/**
	 * @return the fileCreationDate
	 */
	public Date getFileCreationDate() {
		return fileCreationDate;
	}

	/**
	 * @param fileCreationDate the fileCreationDate to set
	 */
	public void setFileCreationDate(Date fileCreationDate) {
		this.fileCreationDate = fileCreationDate;
	}

	/**
	 * @return the opDate
	 */
	public Date getOpDate() {
		return opDate;
	}

	/**
	 * @param opDate the opDate to set
	 */
	public void setOpDate(Date opDate) {
		this.opDate = opDate;
	}

	/**
	 * @return the memberCode
	 */
	public String getMemberCode() {
		return memberCode;
	}

	/**
	 * @param memberCode the memberCode to set
	 */
	public void setMemberCode(String memberCode) {
		this.memberCode = memberCode;
	}

	/**
	 * @return the invSellingAccNo
	 */
	public String getInvSellingAccNo() {
		return invSellingAccNo;
	}

	/**
	 * @param invSellingAccNo the invSellingAccNo to set
	 */
	public void setInvSellingAccNo(String invSellingAccNo) {
		this.invSellingAccNo = invSellingAccNo;
	}

	/**
	 * @return the invBuyingAccNo
	 */
	public String getInvBuyingAccNo() {
		return invBuyingAccNo;
	}

	/**
	 * @param invBuyingAccNo the invBuyingAccNo to set
	 */
	public void setInvBuyingAccNo(String invBuyingAccNo) {
		this.invBuyingAccNo = invBuyingAccNo;
	}

	/**
	 * @return the sellingInvestorOid
	 */
	public String getSellingInvestorOid() {
		return sellingInvestorOid;
	}

	/**
	 * @param sellingInvestorOid the sellingInvestorOid to set
	 */
	public void setSellingInvestorOid(String sellingInvestorOid) {
		this.sellingInvestorOid = sellingInvestorOid;
	}

	/**
	 * @return the buyingInvestorOid
	 */
	public String getBuyingInvestorOid() {
		return buyingInvestorOid;
	}

	/**
	 * @param buyingInvestorOid the buyingInvestorOid to set
	 */
	public void setBuyingInvestorOid(String buyingInvestorOid) {
		this.buyingInvestorOid = buyingInvestorOid;
	}

	/**
	 * @return the ulakOutgoingOid
	 */
	public String getUlakOutgoingOid() {
		return ulakOutgoingOid;
	}

	/**
	 * @param ulakOutgoingOid the ulakOutgoingOid to set
	 */
	public void setUlakOutgoingOid(String ulakOutgoingOid) {
		this.ulakOutgoingOid = ulakOutgoingOid;
	}

	/**
	 * @return the purchaseSaleDocumentNo
	 */
	public Long getPurchaseSaleDocumentNo() {
		return purchaseSaleDocumentNo;
	}

	/**
	 * @param purchaseSaleDocumentNo the purchaseSaleDocumentNo to set
	 */
	public void setPurchaseSaleDocumentNo(Long purchaseSaleDocumentNo) {
		this.purchaseSaleDocumentNo = purchaseSaleDocumentNo;
	}

	/**
	 * @return the invSellingMbrId
	 */
	public String getInvSellingMbrId() {
		return invSellingMbrId;
	}

	/**
	 * @param invSellingMbrId the invSellingMbrId to set
	 */
	public void setInvSellingMbrId(String invSellingMbrId) {
		this.invSellingMbrId = invSellingMbrId;
	}

	/**
	 * @return the invBuyingMbrId
	 */
	public String getInvBuyingMbrId() {
		return invBuyingMbrId;
	}

	/**
	 * @param invBuyingMbrId the invBuyingMbrId to set
	 */
	public void setInvBuyingMbrId(String invBuyingMbrId) {
		this.invBuyingMbrId = invBuyingMbrId;
	}

	/**
	 * @return the RequestInfoId
	 */
	public String getRequestInfoId() {
		return requestInfoId;
	}

	/**
	 * @param RequestInfoId the RequestInfoId to set
	 */
	public void setRequestInfoId(String requestInfoId) {
		this.requestInfoId = requestInfoId;
	}

}
