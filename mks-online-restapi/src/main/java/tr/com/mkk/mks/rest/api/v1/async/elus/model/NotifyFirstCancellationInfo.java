package tr.com.mkk.mks.rest.api.v1.async.elus.model;

import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * NotifyFirstCancellationInfo
 */
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2023-07-06T11:22:14.516148951Z[GMT]")
public class NotifyFirstCancellationInfo {

	@JsonProperty("referenceNo")
	private String referenceNo = null;

	@JsonProperty("isin")
	private String isin = null;

	@JsonProperty("custodyType")
	private String custodyType = null;

	@JsonProperty("reason")
	private String reason = null;

	@JsonProperty("lwMemberCode")
	private String lwMemberCode = null;

	@JsonProperty("lwBranchCode")
	private String lwBranchCode = null;

	@JsonProperty("processDate")
	private String processDate = null;

	@JsonProperty("instCode")
	private String instCode = null;

	@JsonProperty("invsAccNo")
	private String invsAccNo = null;

	@JsonProperty("opStartMemberCode")
	private String opStartMemberCode = null;

	@JsonProperty("amount")
	private String amount = null;
	
	@JsonProperty("addDefCode")
	private String addDefCode = null;
	
	@JsonProperty("elusReference")
	private String elusReference = null;

	public NotifyFirstCancellationInfo referenceNo(String referenceNo) {
		this.referenceNo = referenceNo;
		return this;
	}

	public NotifyFirstCancellationInfo isin(String isin) {
		this.isin = isin;
		return this;
	}

	public NotifyFirstCancellationInfo custodyType(String custodyType) {
		this.custodyType = custodyType;
		return this;
	}

	public NotifyFirstCancellationInfo reason(String reason) {
		this.reason = reason;
		return this;
	}

	public NotifyFirstCancellationInfo lwMemberCode(String lwMemberCode) {
		this.lwMemberCode = lwMemberCode;
		return this;
	}

	public NotifyFirstCancellationInfo lwBranchCode(String lwBranchCode) {
		this.lwBranchCode = lwBranchCode;
		return this;
	}

	public NotifyFirstCancellationInfo processDate(String processDate) {
		this.processDate = processDate;
		return this;
	}

	public NotifyFirstCancellationInfo instCode(String instCode) {
		this.instCode = instCode;
		return this;
	}

	public NotifyFirstCancellationInfo invsAccNo(String invsAccNo) {
		this.invsAccNo = invsAccNo;
		return this;
	}

	public NotifyFirstCancellationInfo opStartMemberCode(String opStartMemberCode) {
		this.opStartMemberCode = opStartMemberCode;
		return this;
	}

	public NotifyFirstCancellationInfo amount(String amount) {
		this.amount = amount;
		return this;
	}
	
	public NotifyFirstCancellationInfo addDefCode(String addDefCode) {
		this.addDefCode = addDefCode;
		return this;
	}
	
	public NotifyFirstCancellationInfo elusReference(String elusReference) {
		this.elusReference = elusReference;
		return this;
	}

	/**
	 * Get referenceNo
	 * 
	 * @return referenceNo
	 **/
	@JsonProperty("referenceNo")
	@Schema(description = "")
	public String getReferenceNo() {
		return referenceNo;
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
	 * Get reason
	 * 
	 * @return reason
	 **/
	@JsonProperty("reason")
	@Schema(description = "")
	public String getReason() {
		return reason;
	}

	/**
	 * Get lwMemberCode
	 * 
	 * @return lwMemberCode
	 **/
	@JsonProperty("lwMemberCode")
	@Schema(description = "")
	public String getLwMemberCode() {
		return lwMemberCode;
	}

	/**
	 * Get lwBranchCode
	 * 
	 * @return lwBranchCode
	 **/
	@JsonProperty("lwBranchCode")
	@Schema(description = "")
	public String getLwBranchCode() {
		return lwBranchCode;
	}

	/**
	 * Get processDate
	 * 
	 * @return processDate
	 **/
	@JsonProperty("processDate")
	@Schema(description = "")
	public String getProcessDate() {
		return processDate;
	}

	/**
	 * Get instCode
	 * 
	 * @return instCode
	 **/
	@JsonProperty("instCode")
	@Schema(description = "")
	public String getInstCode() {
		return instCode;
	}

	/**
	 * Get invsAccNo
	 * 
	 * @return invsAccNo
	 **/
	@JsonProperty("invsAccNo")
	@Schema(description = "")
	public String getInvsAccNo() {
		return invsAccNo;
	}

	/**
	 * Get opStartMemberCode
	 * 
	 * @return opStartMemberCode
	 **/
	@JsonProperty("opStartMemberCode")
	@Schema(description = "")
	public String getOpStartMemberCode() {
		return opStartMemberCode;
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
	 * Get addDefCode
	 * 
	 * @return addDefCode
	 **/
	@JsonProperty("addDefCode")
	@Schema(description = "")
	public String getAddDefCode() {
		return addDefCode;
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

	public void setReferenceNo(String referenceNo) {
		this.referenceNo = referenceNo;
	}

	public void setIsin(String isin) {
		this.isin = isin;
	}

	public void setCustodyType(String custodyType) {
		this.custodyType = custodyType;
	}

	public void setReason(String reason) {
		this.reason = reason;
	}

	public void setLwMemberCode(String lwMemberCode) {
		this.lwMemberCode = lwMemberCode;
	}

	public void setLwBranchCode(String lwBranchCode) {
		this.lwBranchCode = lwBranchCode;
	}

	public void setProcessDate(String processDate) {
		this.processDate = processDate;
	}

	public void setInstCode(String instCode) {
		this.instCode = instCode;
	}

	public void setInvsAccNo(String invsAccNo) {
		this.invsAccNo = invsAccNo;
	}

	public void setOpStartMemberCode(String opStartMemberCode) {
		this.opStartMemberCode = opStartMemberCode;
	}

	public void setAmount(String amount) {
		this.amount = amount;
	}
	
	public void setAddDefCode(String addDefCode) {
		this.addDefCode = addDefCode;
	}
	
	public void setElusReference(String elusReference) {
		this.elusReference = elusReference;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}
		NotifyFirstCancellationInfo notifyFirstCancellationInfo = (NotifyFirstCancellationInfo) o;
		return Objects.equals(this.referenceNo, notifyFirstCancellationInfo.referenceNo)
				&& Objects.equals(this.isin, notifyFirstCancellationInfo.isin)
				&& Objects.equals(this.custodyType, notifyFirstCancellationInfo.custodyType)
				&& Objects.equals(this.reason, notifyFirstCancellationInfo.reason)
				&& Objects.equals(this.lwMemberCode, notifyFirstCancellationInfo.lwMemberCode)
				&& Objects.equals(this.lwBranchCode, notifyFirstCancellationInfo.lwBranchCode)
				&& Objects.equals(this.processDate, notifyFirstCancellationInfo.processDate)
				&& Objects.equals(this.instCode, notifyFirstCancellationInfo.instCode)
				&& Objects.equals(this.invsAccNo, notifyFirstCancellationInfo.invsAccNo)
				&& Objects.equals(this.opStartMemberCode, notifyFirstCancellationInfo.opStartMemberCode)
				&& Objects.equals(this.amount, notifyFirstCancellationInfo.amount)
				&& Objects.equals(this.addDefCode, notifyFirstCancellationInfo.addDefCode)
				&& Objects.equals(this.elusReference, notifyFirstCancellationInfo.elusReference);
	}

	@Override
	public int hashCode() {
		return Objects.hash(referenceNo, isin, custodyType, reason, lwMemberCode, lwBranchCode, processDate, instCode,
				invsAccNo, opStartMemberCode, amount, addDefCode, elusReference);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class NotifyFirstCancellationInfo {\n");

		sb.append("    referenceNo: ").append(toIndentedString(referenceNo)).append("\n");
		sb.append("    isin: ").append(toIndentedString(isin)).append("\n");
		sb.append("    custodyType: ").append(toIndentedString(custodyType)).append("\n");
		sb.append("    reason: ").append(toIndentedString(reason)).append("\n");
		sb.append("    lwMemberCode: ").append(toIndentedString(lwMemberCode)).append("\n");
		sb.append("    lwBranchCode: ").append(toIndentedString(lwBranchCode)).append("\n");
		sb.append("    processDate: ").append(toIndentedString(processDate)).append("\n");
		sb.append("    instCode: ").append(toIndentedString(instCode)).append("\n");
		sb.append("    invsAccNo: ").append(toIndentedString(invsAccNo)).append("\n");
		sb.append("    opStartMemberCode: ").append(toIndentedString(opStartMemberCode)).append("\n");
		sb.append("    amount: ").append(toIndentedString(amount)).append("\n");
		sb.append("    addDefCode: ").append(toIndentedString(addDefCode)).append("\n");
		sb.append("    elusReference: ").append(toIndentedString(elusReference)).append("\n");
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
