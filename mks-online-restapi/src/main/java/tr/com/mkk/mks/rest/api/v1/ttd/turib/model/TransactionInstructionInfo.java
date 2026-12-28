package tr.com.mkk.mks.rest.api.v1.ttd.turib.model;

import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * TransactionInstructionInfo
 */
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2025-08-12T16:24:06.771947934Z[GMT]")
public class TransactionInstructionInfo {
	@JsonProperty("instructionTime")
	private String instructionTime = null;

	@JsonProperty("amount")
	private String amount = null;

	@JsonProperty("sendSubAccNo")
	private String sendSubAccNo = null;

	@JsonProperty("rcvMemberCode")
	private String rcvMemberCode = null;

	@JsonProperty("rcvSubAccNo")
	private String rcvSubAccNo = null;

	@JsonProperty("instructionDate")
	private String instructionDate = null;

	@JsonProperty("valueDate")
	private String valueDate = null;

	@JsonProperty("instructionCode")
	private String instructionCode = null;

	@JsonProperty("rcvAccNo")
	private String rcvAccNo = null;

	@JsonProperty("addDefCode")
	private String addDefCode = null;

	@JsonProperty("sendAccNo")
	private String sendAccNo = null;

	@JsonProperty("senderMember")
	private String senderMember = null;

	@JsonProperty("instructionId")
	private String instructionId = null;

	@JsonProperty("instructionStat")
	private String instructionStat = null;

	@JsonProperty("isin")
	private String isin = null;

	public TransactionInstructionInfo instructionTime(String instructionTime) {
		this.instructionTime = instructionTime;
		return this;
	}

	/**
	 * HHMMSS
	 * 
	 * @return instructionTime
	 **/
	@JsonProperty("instructionTime")
	@Schema(description = "HHMMSS")
	public String getInstructionTime() {
		return instructionTime;
	}

	public void setInstructionTime(String instructionTime) {
		this.instructionTime = instructionTime;
	}

	public TransactionInstructionInfo amount(String amount) {
		this.amount = amount;
		return this;
	}

	/**
	 * Bakiye
	 * 
	 * @return amount
	 **/
	@JsonProperty("amount")
	@Schema(description = "Bakiye")
	public String getAmount() {
		return amount;
	}

	public void setAmount(String amount) {
		this.amount = amount;
	}

	public TransactionInstructionInfo sendSubAccNo(String sendSubAccNo) {
		this.sendSubAccNo = sendSubAccNo;
		return this;
	}

	/**
	 * Get sendSubAccNo
	 * 
	 * @return sendSubAccNo
	 **/
	@JsonProperty("sendSubAccNo")
	@Schema(description = "")
	public String getSendSubAccNo() {
		return sendSubAccNo;
	}

	public void setSendSubAccNo(String sendSubAccNo) {
		this.sendSubAccNo = sendSubAccNo;
	}

	public TransactionInstructionInfo rcvMemberCode(String rcvMemberCode) {
		this.rcvMemberCode = rcvMemberCode;
		return this;
	}

	/**
	 * Get rcvMemberCode
	 * 
	 * @return rcvMemberCode
	 **/
	@JsonProperty("rcvMemberCode")
	@Schema(description = "")
	public String getRcvMemberCode() {
		return rcvMemberCode;
	}

	public void setRcvMemberCode(String rcvMemberCode) {
		this.rcvMemberCode = rcvMemberCode;
	}

	public TransactionInstructionInfo rcvSubAccNo(String rcvSubAccNo) {
		this.rcvSubAccNo = rcvSubAccNo;
		return this;
	}

	/**
	 * Get rcvSubAccNo
	 * 
	 * @return rcvSubAccNo
	 **/
	@JsonProperty("rcvSubAccNo")
	@Schema(description = "")
	public String getRcvSubAccNo() {
		return rcvSubAccNo;
	}

	public void setRcvSubAccNo(String rcvSubAccNo) {
		this.rcvSubAccNo = rcvSubAccNo;
	}

	public TransactionInstructionInfo instructionDate(String instructionDate) {
		this.instructionDate = instructionDate;
		return this;
	}

	/**
	 * YYYYMMDD
	 * 
	 * @return instructionDate
	 **/
	@JsonProperty("instructionDate")
	@Schema(description = "YYYYMMDD")
	public String getInstructionDate() {
		return instructionDate;
	}

	public void setInstructionDate(String instructionDate) {
		this.instructionDate = instructionDate;
	}

	public TransactionInstructionInfo valueDate(String valueDate) {
		this.valueDate = valueDate;
		return this;
	}

	/**
	 * YYYYMMDD
	 * 
	 * @return valueDate
	 **/
	@JsonProperty("valueDate")
	@Schema(description = "YYYYMMDD")
	public String getValueDate() {
		return valueDate;
	}

	public void setValueDate(String valueDate) {
		this.valueDate = valueDate;
	}

	public TransactionInstructionInfo instructionCode(String instructionCode) {
		this.instructionCode = instructionCode;
		return this;
	}

	/**
	 * Get instructionCode
	 * 
	 * @return instructionCode
	 **/
	@JsonProperty("instructionCode")
	@Schema(description = "")
	public String getInstructionCode() {
		return instructionCode;
	}

	public void setInstructionCode(String instructionCode) {
		this.instructionCode = instructionCode;
	}

	public TransactionInstructionInfo rcvAccNo(String rcvAccNo) {
		this.rcvAccNo = rcvAccNo;
		return this;
	}

	/**
	 * Get rcvAccNo
	 * 
	 * @return rcvAccNo
	 **/
	@JsonProperty("rcvAccNo")
	@Schema(description = "")
	public String getRcvAccNo() {
		return rcvAccNo;
	}

	public void setRcvAccNo(String rcvAccNo) {
		this.rcvAccNo = rcvAccNo;
	}

	public TransactionInstructionInfo addDefCode(String addDefCode) {
		this.addDefCode = addDefCode;
		return this;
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

	public void setAddDefCode(String addDefCode) {
		this.addDefCode = addDefCode;
	}

	public TransactionInstructionInfo sendAccNo(String sendAccNo) {
		this.sendAccNo = sendAccNo;
		return this;
	}

	/**
	 * Get sendAccNo
	 * 
	 * @return sendAccNo
	 **/
	@JsonProperty("sendAccNo")
	@Schema(description = "")
	public String getSendAccNo() {
		return sendAccNo;
	}

	public void setSendAccNo(String sendAccNo) {
		this.sendAccNo = sendAccNo;
	}

	public TransactionInstructionInfo senderMember(String senderMember) {
		this.senderMember = senderMember;
		return this;
	}

	/**
	 * Get senderMember
	 * 
	 * @return senderMember
	 **/
	@JsonProperty("senderMember")
	@Schema(description = "")
	public String getSenderMember() {
		return senderMember;
	}

	public void setSenderMember(String senderMember) {
		this.senderMember = senderMember;
	}

	public TransactionInstructionInfo instructionId(String instructionId) {
		this.instructionId = instructionId;
		return this;
	}

	/**
	 * Get instructionId
	 * 
	 * @return instructionId
	 **/
	@JsonProperty("instructionId")
	@Schema(description = "")
	public String getInstructionId() {
		return instructionId;
	}

	public void setInstructionId(String instructionId) {
		this.instructionId = instructionId;
	}

	public TransactionInstructionInfo instructionStat(String instructionStat) {
		this.instructionStat = instructionStat;
		return this;
	}

	/**
	 * Get instructionStat
	 * 
	 * @return instructionStat
	 **/
	@JsonProperty("instructionStat")
	@Schema(description = "")
	public String getInstructionStat() {
		return instructionStat;
	}

	public void setInstructionStat(String instructionStat) {
		this.instructionStat = instructionStat;
	}

	public TransactionInstructionInfo isin(String isin) {
		this.isin = isin;
		return this;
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

	public void setIsin(String isin) {
		this.isin = isin;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}
		TransactionInstructionInfo transactionInstructionInfo = (TransactionInstructionInfo) o;
		return Objects.equals(this.instructionTime, transactionInstructionInfo.instructionTime)
						&& Objects.equals(this.amount, transactionInstructionInfo.amount)
						&& Objects.equals(this.sendSubAccNo, transactionInstructionInfo.sendSubAccNo)
						&& Objects.equals(this.rcvMemberCode, transactionInstructionInfo.rcvMemberCode)
						&& Objects.equals(this.rcvSubAccNo, transactionInstructionInfo.rcvSubAccNo)
						&& Objects.equals(this.instructionDate, transactionInstructionInfo.instructionDate)
						&& Objects.equals(this.valueDate, transactionInstructionInfo.valueDate)
						&& Objects.equals(this.instructionCode, transactionInstructionInfo.instructionCode)
						&& Objects.equals(this.rcvAccNo, transactionInstructionInfo.rcvAccNo)
						&& Objects.equals(this.addDefCode, transactionInstructionInfo.addDefCode)
						&& Objects.equals(this.sendAccNo, transactionInstructionInfo.sendAccNo)
						&& Objects.equals(this.senderMember, transactionInstructionInfo.senderMember)
						&& Objects.equals(this.instructionId, transactionInstructionInfo.instructionId)
						&& Objects.equals(this.instructionStat, transactionInstructionInfo.instructionStat)
						&& Objects.equals(this.isin, transactionInstructionInfo.isin);
	}

	@Override
	public int hashCode() {
		return Objects.hash(instructionTime, amount, sendSubAccNo, rcvMemberCode, rcvSubAccNo, instructionDate,
						valueDate, instructionCode, rcvAccNo, addDefCode, sendAccNo, senderMember, instructionId,
						instructionStat, isin);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class TransactionInstructionInfo {\n");

		sb.append("    instructionTime: ").append(toIndentedString(instructionTime)).append("\n");
		sb.append("    amount: ").append(toIndentedString(amount)).append("\n");
		sb.append("    sendSubAccNo: ").append(toIndentedString(sendSubAccNo)).append("\n");
		sb.append("    rcvMemberCode: ").append(toIndentedString(rcvMemberCode)).append("\n");
		sb.append("    rcvSubAccNo: ").append(toIndentedString(rcvSubAccNo)).append("\n");
		sb.append("    instructionDate: ").append(toIndentedString(instructionDate)).append("\n");
		sb.append("    valueDate: ").append(toIndentedString(valueDate)).append("\n");
		sb.append("    instructionCode: ").append(toIndentedString(instructionCode)).append("\n");
		sb.append("    rcvAccNo: ").append(toIndentedString(rcvAccNo)).append("\n");
		sb.append("    addDefCode: ").append(toIndentedString(addDefCode)).append("\n");
		sb.append("    sendAccNo: ").append(toIndentedString(sendAccNo)).append("\n");
		sb.append("    senderMember: ").append(toIndentedString(senderMember)).append("\n");
		sb.append("    instructionId: ").append(toIndentedString(instructionId)).append("\n");
		sb.append("    instructionStat: ").append(toIndentedString(instructionStat)).append("\n");
		sb.append("    isin: ").append(toIndentedString(isin)).append("\n");
		sb.append("}");
		return sb.toString();
	}

	/**
	 * Convert the given object to string with each line indented by 4 spaces (except the first line).
	 */
	private String toIndentedString(java.lang.Object o) {
		if (o == null) {
			return "null";
		}
		return o.toString().replace("\n", "\n    ");
	}
}
