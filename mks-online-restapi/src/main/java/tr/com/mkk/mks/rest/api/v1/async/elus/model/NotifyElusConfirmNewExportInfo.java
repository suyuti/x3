package tr.com.mkk.mks.rest.api.v1.async.elus.model;

import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * NotifyElusConfirmNewExportInfo
 */
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2023-07-06T11:22:14.516148951Z[GMT]")
public class NotifyElusConfirmNewExportInfo {

	@JsonProperty("akMbrId")
	private String akMbrId = null;

	@JsonProperty("commGroup")
	private String commGroup = null;

	@JsonProperty("amount")
	private String amount = null;

	@JsonProperty("commSubGroup")
	private String commSubGroup = null;

	@JsonProperty("messageId")
	private String messageId = null;

	@JsonProperty("entrySenderReference")
	private String entrySenderReference = null;

	@JsonProperty("senderReference")
	private String senderReference = null;

	@JsonProperty("reference")
	private String reference = null;

	@JsonProperty("branchCode")
	private String branchCode = null;

	@JsonProperty("ldMbrId")
	private String ldMbrId = null;

	@JsonProperty("custodyType")
	private String custodyType = null;

	@JsonProperty("commType")
	private String commType = null;

	@JsonProperty("mernisTaxNo")
	private String mernisTaxNo = null;

	@JsonProperty("nameTitle")
	private String nameTitle = null;

	@JsonProperty("commClass")
	private String commClass = null;

	@JsonProperty("accNo")
	private String accNo = null;

	@JsonProperty("ldMbrIdTitle")
	private String ldMbrIdTitle = null;

	@JsonProperty("isin")
	private String isin = null;

	@JsonProperty("depositDate")
	private String depositDate = null;

	@JsonProperty("akMbrIdtitle")
	private String akMbrIdtitle = null;

	@JsonProperty("elusReference")
	private String elusReference = null;

	@JsonProperty("preparationDate")
	private String preparationDate = null;

	public NotifyElusConfirmNewExportInfo akMbrId(String akMbrId) {
		this.akMbrId = akMbrId;
		return this;
	}

	public NotifyElusConfirmNewExportInfo commGroup(String commGroup) {
		this.commGroup = commGroup;
		return this;
	}

	public NotifyElusConfirmNewExportInfo amount(String amount) {
		this.amount = amount;
		return this;
	}

	public NotifyElusConfirmNewExportInfo commSubGroup(String commSubGroup) {
		this.commSubGroup = commSubGroup;
		return this;
	}

	public NotifyElusConfirmNewExportInfo messageId(String messageId) {
		this.messageId = messageId;
		return this;
	}

	public NotifyElusConfirmNewExportInfo entrySenderReference(String entrySenderReference) {
		this.entrySenderReference = entrySenderReference;
		return this;
	}

	public NotifyElusConfirmNewExportInfo senderReference(String senderReference) {
		this.senderReference = senderReference;
		return this;
	}

	public NotifyElusConfirmNewExportInfo reference(String reference) {
		this.reference = reference;
		return this;
	}

	public NotifyElusConfirmNewExportInfo branchCode(String branchCode) {
		this.branchCode = branchCode;
		return this;
	}

	public NotifyElusConfirmNewExportInfo ldMbrId(String ldMbrId) {
		this.ldMbrId = ldMbrId;
		return this;
	}

	public NotifyElusConfirmNewExportInfo custodyType(String custodyType) {
		this.custodyType = custodyType;
		return this;
	}

	public NotifyElusConfirmNewExportInfo commType(String commType) {
		this.commType = commType;
		return this;
	}

	public NotifyElusConfirmNewExportInfo mernisTaxNo(String mernisTaxNo) {
		this.mernisTaxNo = mernisTaxNo;
		return this;
	}

	public NotifyElusConfirmNewExportInfo nameTitle(String nameTitle) {
		this.nameTitle = nameTitle;
		return this;
	}

	public NotifyElusConfirmNewExportInfo commClass(String commClass) {
		this.commClass = commClass;
		return this;
	}

	public NotifyElusConfirmNewExportInfo accNo(String accNo) {
		this.accNo = accNo;
		return this;
	}

	public NotifyElusConfirmNewExportInfo ldMbrIdTitle(String ldMbrIdTitle) {
		this.ldMbrIdTitle = ldMbrIdTitle;
		return this;
	}

	public NotifyElusConfirmNewExportInfo isin(String isin) {
		this.isin = isin;
		return this;
	}

	public NotifyElusConfirmNewExportInfo depositDate(String depositDate) {
		this.depositDate = depositDate;
		return this;
	}

	public NotifyElusConfirmNewExportInfo akMbrIdtitle(String akMbrIdtitle) {
		this.akMbrIdtitle = akMbrIdtitle;
		return this;
	}

	public NotifyElusConfirmNewExportInfo elusReference(String elusReference) {
		this.elusReference = elusReference;
		return this;
	}

	public NotifyElusConfirmNewExportInfo preparationDate(String preparationDate) {
		this.preparationDate = preparationDate;
		return this;
	}

	/**
	 * Get akMbrId
	 * 
	 * @return akMbrId
	 **/
	@JsonProperty("akMbrId")
	@Schema(description = "")
	public String getAkMbrId() {
		return akMbrId;
	}

	/**
	 * Get commGroup
	 * 
	 * @return commGroup
	 **/
	@JsonProperty("commGroup")
	@Schema(description = "")
	public String getCommGroup() {
		return commGroup;
	}

	/**
	 * Get amount
	 * 
	 * @return amount
	 **/
	@JsonProperty("amount")
	@Schema(description = "")
	public String getAmount() {
		return amount;
	}

	/**
	 * Get commSubGroup
	 * 
	 * @return commSubGroup
	 **/
	@JsonProperty("commSubGroup")
	@Schema(description = "")
	public String getCommSubGroup() {
		return commSubGroup;
	}

	/**
	 * Get messageId
	 * 
	 * @return messageId
	 **/
	@JsonProperty("messageId")
	@Schema(description = "")
	public String getMessageId() {
		return messageId;
	}

	/**
	 * Get entrySenderReference
	 * 
	 * @return entrySenderReference
	 **/
	@JsonProperty("entrySenderReference")
	@Schema(description = "")
	public String getEntrySenderReference() {
		return entrySenderReference;
	}

	/**
	 * Get senderReference
	 * 
	 * @return senderReference
	 **/
	@JsonProperty("senderReference")
	@Schema(description = "")
	public String getSenderReference() {
		return senderReference;
	}

	/**
	 * Get reference
	 * 
	 * @return reference
	 **/
	@JsonProperty("reference")
	@Schema(description = "")
	public String getReference() {
		return reference;
	}

	/**
	 * Get branchCode
	 * 
	 * @return branchCode
	 **/
	@JsonProperty("branchCode")
	@Schema(description = "")
	public String getBranchCode() {
		return branchCode;
	}

	/**
	 * Get ldMbrId
	 * 
	 * @return ldMbrId
	 **/
	@JsonProperty("ldMbrId")
	@Schema(description = "")
	public String getLdMbrId() {
		return ldMbrId;
	}

	/**
	 * Get custodyType
	 * 
	 * @return custodyType
	 **/
	@JsonProperty("custodyType")
	@Schema(description = "")
	public String getCustodyType() {
		return custodyType;
	}

	/**
	 * Get commType
	 * 
	 * @return commType
	 **/
	@JsonProperty("commType")
	@Schema(description = "")
	public String getCommType() {
		return commType;
	}

	/**
	 * Get mernisTaxNo
	 * 
	 * @return mernisTaxNo
	 **/
	@JsonProperty("mernisTaxNo")
	@Schema(description = "")
	public String getMernisTaxNo() {
		return mernisTaxNo;
	}

	/**
	 * Get nameTitle
	 * 
	 * @return nameTitle
	 **/
	@JsonProperty("nameTitle")
	@Schema(description = "")
	public String getNameTitle() {
		return nameTitle;
	}

	/**
	 * Get commClass
	 * 
	 * @return commClass
	 **/
	@JsonProperty("commClass")
	@Schema(description = "")
	public String getCommClass() {
		return commClass;
	}

	/**
	 * Get accNo
	 * 
	 * @return accNo
	 **/
	@JsonProperty("accNo")
	@Schema(description = "")
	public String getAccNo() {
		return accNo;
	}

	/**
	 * Get ldMbrIdTitle
	 * 
	 * @return ldMbrIdTitle
	 **/
	@JsonProperty("ldMbrIdTitle")
	@Schema(description = "")
	public String getLdMbrIdTitle() {
		return ldMbrIdTitle;
	}

	/**
	 * Get isin
	 * 
	 * @return isin
	 **/
	@JsonProperty("isin")
	@Schema(description = "")
	public String getIsin() {
		return isin;
	}

	/**
	 * Get depositDate
	 * 
	 * @return depositDate
	 **/
	@JsonProperty("depositDate")
	@Schema(description = "")
	public String getDepositDate() {
		return depositDate;
	}

	/**
	 * Get akMbrIdtitle
	 * 
	 * @return akMbrIdtitle
	 **/
	@JsonProperty("akMbrIdtitle")
	@Schema(description = "")
	public String getAkMbrIdtitle() {
		return akMbrIdtitle;
	}

	/**
	 * Get elusReference
	 * 
	 * @return elusReference
	 **/
	@JsonProperty("elusReference")
	@Schema(description = "")
	public String getElusReference() {
		return elusReference;
	}

	/**
	 * Get preparationDate
	 * 
	 * @return preparationDate
	 **/
	@JsonProperty("preparationDate")
	@Schema(description = "")
	public String getPreparationDate() {
		return preparationDate;
	}

	public void setAkMbrId(String akMbrId) {
		this.akMbrId = akMbrId;
	}

	public void setCommGroup(String commGroup) {
		this.commGroup = commGroup;
	}

	public void setAmount(String amount) {
		this.amount = amount;
	}

	public void setCommSubGroup(String commSubGroup) {
		this.commSubGroup = commSubGroup;
	}

	public void setMessageId(String messageId) {
		this.messageId = messageId;
	}

	public void setEntrySenderReference(String entrySenderReference) {
		this.entrySenderReference = entrySenderReference;
	}

	public void setSenderReference(String senderReference) {
		this.senderReference = senderReference;
	}

	public void setReference(String reference) {
		this.reference = reference;
	}

	public void setBranchCode(String branchCode) {
		this.branchCode = branchCode;
	}

	public void setLdMbrId(String ldMbrId) {
		this.ldMbrId = ldMbrId;
	}

	public void setCustodyType(String custodyType) {
		this.custodyType = custodyType;
	}

	public void setCommType(String commType) {
		this.commType = commType;
	}

	public void setMernisTaxNo(String mernisTaxNo) {
		this.mernisTaxNo = mernisTaxNo;
	}

	public void setNameTitle(String nameTitle) {
		this.nameTitle = nameTitle;
	}

	public void setCommClass(String commClass) {
		this.commClass = commClass;
	}

	public void setAccNo(String accNo) {
		this.accNo = accNo;
	}

	public void setLdMbrIdTitle(String ldMbrIdTitle) {
		this.ldMbrIdTitle = ldMbrIdTitle;
	}

	public void setIsin(String isin) {
		this.isin = isin;
	}

	public void setDepositDate(String depositDate) {
		this.depositDate = depositDate;
	}

	public void setAkMbrIdtitle(String akMbrIdtitle) {
		this.akMbrIdtitle = akMbrIdtitle;
	}

	public void setElusReference(String elusReference) {
		this.elusReference = elusReference;
	}

	public void setPreparationDate(String preparationDate) {
		this.preparationDate = preparationDate;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}
		NotifyElusConfirmNewExportInfo notifyElusConfirmNewExportInfo = (NotifyElusConfirmNewExportInfo) o;
		return Objects.equals(this.akMbrId, notifyElusConfirmNewExportInfo.akMbrId)
				&& Objects.equals(this.commGroup, notifyElusConfirmNewExportInfo.commGroup)
				&& Objects.equals(this.amount, notifyElusConfirmNewExportInfo.amount)
				&& Objects.equals(this.commSubGroup, notifyElusConfirmNewExportInfo.commSubGroup)
				&& Objects.equals(this.messageId, notifyElusConfirmNewExportInfo.messageId)
				&& Objects.equals(this.entrySenderReference, notifyElusConfirmNewExportInfo.entrySenderReference)
				&& Objects.equals(this.senderReference, notifyElusConfirmNewExportInfo.senderReference)
				&& Objects.equals(this.reference, notifyElusConfirmNewExportInfo.reference)
				&& Objects.equals(this.branchCode, notifyElusConfirmNewExportInfo.branchCode)
				&& Objects.equals(this.ldMbrId, notifyElusConfirmNewExportInfo.ldMbrId)
				&& Objects.equals(this.custodyType, notifyElusConfirmNewExportInfo.custodyType)
				&& Objects.equals(this.commType, notifyElusConfirmNewExportInfo.commType)
				&& Objects.equals(this.mernisTaxNo, notifyElusConfirmNewExportInfo.mernisTaxNo)
				&& Objects.equals(this.nameTitle, notifyElusConfirmNewExportInfo.nameTitle)
				&& Objects.equals(this.commClass, notifyElusConfirmNewExportInfo.commClass)
				&& Objects.equals(this.accNo, notifyElusConfirmNewExportInfo.accNo)
				&& Objects.equals(this.ldMbrIdTitle, notifyElusConfirmNewExportInfo.ldMbrIdTitle)
				&& Objects.equals(this.isin, notifyElusConfirmNewExportInfo.isin)
				&& Objects.equals(this.depositDate, notifyElusConfirmNewExportInfo.depositDate)
				&& Objects.equals(this.akMbrIdtitle, notifyElusConfirmNewExportInfo.akMbrIdtitle)
				&& Objects.equals(this.elusReference, notifyElusConfirmNewExportInfo.elusReference)
				&& Objects.equals(this.preparationDate, notifyElusConfirmNewExportInfo.preparationDate);
	}

	@Override
	public int hashCode() {
		return Objects.hash(akMbrId, commGroup, amount, commSubGroup, messageId, entrySenderReference, senderReference,
				reference, branchCode, ldMbrId, custodyType, commType, mernisTaxNo, nameTitle, commClass, accNo,
				ldMbrIdTitle, isin, depositDate, akMbrIdtitle, elusReference, preparationDate);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class NotifyElusConfirmNewExportInfo {\n");

		sb.append("    akMbrId: ").append(toIndentedString(akMbrId)).append("\n");
		sb.append("    commGroup: ").append(toIndentedString(commGroup)).append("\n");
		sb.append("    amount: ").append(toIndentedString(amount)).append("\n");
		sb.append("    commSubGroup: ").append(toIndentedString(commSubGroup)).append("\n");
		sb.append("    messageId: ").append(toIndentedString(messageId)).append("\n");
		sb.append("    entrySenderReference: ").append(toIndentedString(entrySenderReference)).append("\n");
		sb.append("    senderReference: ").append(toIndentedString(senderReference)).append("\n");
		sb.append("    reference: ").append(toIndentedString(reference)).append("\n");
		sb.append("    branchCode: ").append(toIndentedString(branchCode)).append("\n");
		sb.append("    ldMbrId: ").append(toIndentedString(ldMbrId)).append("\n");
		sb.append("    custodyType: ").append(toIndentedString(custodyType)).append("\n");
		sb.append("    commType: ").append(toIndentedString(commType)).append("\n");
		sb.append("    mernisTaxNo: ").append(toIndentedString(mernisTaxNo)).append("\n");
		sb.append("    nameTitle: ").append(toIndentedString(nameTitle)).append("\n");
		sb.append("    commClass: ").append(toIndentedString(commClass)).append("\n");
		sb.append("    accNo: ").append(toIndentedString(accNo)).append("\n");
		sb.append("    ldMbrIdTitle: ").append(toIndentedString(ldMbrIdTitle)).append("\n");
		sb.append("    isin: ").append(toIndentedString(isin)).append("\n");
		sb.append("    depositDate: ").append(toIndentedString(depositDate)).append("\n");
		sb.append("    akMbrIdtitle: ").append(toIndentedString(akMbrIdtitle)).append("\n");
		sb.append("    elusReference: ").append(toIndentedString(elusReference)).append("\n");
		sb.append("    preparationDate: ").append(toIndentedString(preparationDate)).append("\n");
		sb.append("}");
		return sb.toString();
	}

	/**
	 * Convert the given object to string with each line indented by 4 spaces
	 * (except the first line).
	 */
	private String toIndentedString(java.lang.Object o) {
		if (o == null) {
			return "null";
		}
		return o.toString().replace("\n", "\n    ");
	}
}
