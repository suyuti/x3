package tr.com.mkk.mks.rest.api.v1.tvs.model;

import java.util.Objects;

import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;

public class RealEstateSecurity {

	@JsonProperty("processType")
	private String processType = null;

	@JsonProperty("accountNumber")
	private String accountNumber = null;

	@JsonProperty("subAccCode")
	private String subAccCode = null;

	@JsonProperty("mic")
	private String mic = null;

	@JsonProperty("isin")
	private String isin = null;

	@JsonProperty("isinDesc")
	private String isinDesc = null;

	@JsonProperty("addDefCode")
	private String addDefCode = null;

	@JsonProperty("amount")
	private String amount = null;

	public RealEstateSecurity processType(String processType) {
		this.processType = processType;
		return this;
	}
	
	/**
	 * 
	 * 
	 * @return processType
	 **/
	@JsonProperty("processType")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	@Pattern(regexp = "^[ID]$")
	@NotNull
	public String getProcessType() {
		return processType;
	}

	public void setProcessType(String processType) {
		this.processType = processType;
	}

	public RealEstateSecurity accountNumber(String accountNumber) {
		this.accountNumber = accountNumber;
		return this;
	}

	/**
	 * 
	 * 
	 * @return accountNumber
	 **/
	@JsonProperty("accountNumber")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "Hesap No")
	@NotNull
	@Pattern(regexp = "^[A-Z0-9]{1,15}$")
	public String getAccountNumber() {
		return accountNumber;
	}

	public void setAccountNumber(String accountNumber) {
		this.accountNumber = accountNumber;
	}

	public RealEstateSecurity subAccCode(String subAccCode) {
		this.subAccCode = subAccCode;
		return this;
	}

	/**
	 * 
	 * 
	 * @return subAccCode
	 **/
	@JsonProperty("subAccCode")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	@NotNull
	@Pattern(regexp = "^[A-Z]{4}$")
	public String getSubAccCode() {
		return subAccCode;
	}

	public void setSubAccCode(String subAccCode) {
		this.subAccCode = subAccCode;
	}

	public RealEstateSecurity mic(String mic) {
		this.mic = mic;
		return this;
	}

	/**
	 * 
	 * 
	 * @return mic
	 **/
	@JsonProperty("mic")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	@NotNull
	@Pattern(regexp = "^[A-Z]{4}$")
	public String getMic() {
		return mic;
	}

	public void setMic(String mic) {
		this.mic = mic;
	}

	public RealEstateSecurity isin(String isin) {
		this.isin = isin;
		return this;
	}

	/**
	 * 
	 * 
	 * @return isin
	 **/
	@JsonProperty("isin")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "ISIN")
	@NotNull
	@Pattern(regexp = "^[A-Z0-9]{12}$")
	public String getIsin() {
		return isin;
	}

	public void setIsin(String isin) {
		this.isin = isin;
	}

	public RealEstateSecurity isinDesc(String isinDesc) {
		this.isinDesc = isinDesc;
		return this;
	}

	/**
	 * 
	 * 
	 * @return isinDesc
	 **/
	@JsonProperty("isinDesc")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	@NotNull
	public String getIsinDesc() {
		return isinDesc;
	}

	public void setIsinDesc(String isinDesc) {
		this.isinDesc = isinDesc;
	}

	public RealEstateSecurity addDefCode(String addDefCode) {
		this.addDefCode = addDefCode;
		return this;
	}

	/**
	 * 
	 * 
	 * @return addDefCode
	 **/
	@JsonProperty("addDefCode")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "Ek Tanım")
	@NotNull
	@Pattern(regexp = "^[a-zA-Z0-9]{1,9}$")
	public String getaddDefCode() {
		return addDefCode;
	}

	public void setaddDefCode(String addDefCode) {
		this.addDefCode = addDefCode;
	}

	public RealEstateSecurity amount(String amount) {
		this.amount = amount;
		return this;
	}

	/**
	 * 
	 * 
	 * @return amount
	 **/
	@JsonProperty("amount")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "Adet")
	@NotNull
	@Pattern(regexp = "[0-9]{1,17}([.][0-9]{1,3})?")
	public String getAmount() {
		return amount;
	}

	public void setAmount(String amount) {
		this.amount = amount;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}
		RealEstateSecurity realEstateSecurity = (RealEstateSecurity) o;
		return Objects.equals(this.processType, realEstateSecurity.processType)
						&& Objects.equals(this.accountNumber, realEstateSecurity.accountNumber)
						&& Objects.equals(this.subAccCode, realEstateSecurity.subAccCode)
						&& Objects.equals(this.mic, realEstateSecurity.mic)
						&& Objects.equals(this.isin, realEstateSecurity.isin)
						&& Objects.equals(this.isinDesc, realEstateSecurity.isinDesc)
						&& Objects.equals(this.addDefCode, realEstateSecurity.addDefCode)
						&& Objects.equals(this.amount, realEstateSecurity.amount);

	}

	@Override
	public int hashCode() {
		return Objects.hash(processType, accountNumber, subAccCode, mic, isin, isinDesc, addDefCode, amount);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class RealEstateSecurity {\n");

		sb.append("    processType: ").append(toIndentedString(isin)).append("\n");
		sb.append("    accountNumber: ").append(toIndentedString(accountNumber)).append("\n");
		sb.append("    subAccCode: ").append(toIndentedString(subAccCode)).append("\n");
		sb.append("    mic: ").append(toIndentedString(mic)).append("\n");
		sb.append("    isin: ").append(toIndentedString(isin)).append("\n");
		sb.append("    isinDesc: ").append(toIndentedString(isinDesc)).append("\n");
		sb.append("    addDefCode: ").append(toIndentedString(addDefCode)).append("\n");
		sb.append("    amount: ").append(toIndentedString(amount)).append("\n");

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
