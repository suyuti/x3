package tr.com.mkk.mks.rest.api.v1.hc.model;

import java.util.Objects;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;

public class Distress {
	
	@JsonProperty("distMemberCode")
	private String distMemberCode = null;
	
	@JsonProperty("distAccNo")
	private String distAccNo = null;
	
	@JsonProperty("distSubAccNo")
	private String distSubAccNo = null;
	
	@JsonProperty("mic")
	private String mic = null;
	
	@JsonProperty("isin")
	private String isin = null;
	
	@JsonProperty("secAddDefCode")
	private String secAddDefCode = null;
	
	@JsonProperty("amount")
	private String amount = null;
	
	public Distress distMemberCode(String distMemberCode) {
		this.distMemberCode = distMemberCode;
		return this;
	}
	
	public Distress distAccNo(String distAccNo) {
		this.distAccNo = distAccNo;
		return this;
	}
	
	public Distress distSubAccNo(String distSubAccNo) {
		this.distSubAccNo = distSubAccNo;
		return this;
	}
	
	public Distress mic(String mic) {
		this.mic = mic;
		return this;
	}
	
	public Distress isin(String isin) {
		this.isin = isin;
		return this;
	}
	
	public Distress secAddDefCode(String secAddDefCode) {
		this.secAddDefCode = secAddDefCode;
		return this;
	}
	
	public Distress amount(String amount) {
		this.amount = amount;
		return this;
	}
	
	/**
	 * Get distMemberCode
	 * 
	 * @return distMemberCode
	 **/
	@JsonProperty("distMemberCode")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	@Valid
	@NotNull
	@Pattern(regexp="^[A-Z0-9]{3,8}$")
	public String getDistMemberCode() {
		return distMemberCode;
	}
	
	/**
	 * Get distAccNo
	 * 
	 * @return distAccNo
	 **/
	@JsonProperty("distAccNo")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	@Valid
	@NotNull
	@Pattern(regexp="^[A-Z0-9]{1,15}$")
	public String getDistAccNo() {
		return distAccNo;
	}
	
	/**
	 * Get distSubAccNo
	 * 
	 * @return distSubAccNo
	 **/
	@JsonProperty("distSubAccNo")
	@Schema(description = "")
	@Valid
	@Pattern(regexp="^[A-Za-z]{4}$")
	public String getDistSubAccNo() {
		return distSubAccNo;
	}
	
	/**
	 * Get mic
	 * 
	 * @return mic
	 **/
	@JsonProperty("mic")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	@Valid
	@NotNull
	@Pattern(regexp="^[A-Za-z]{4}$")
	public String getMic() {
		return mic;
	}
	
	/**
	 * Get isin
	 * 
	 * @return isin
	 **/
	@JsonProperty("isin")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	@Valid
	@NotNull
	@Pattern(regexp="^[A-Z0-9]{12}$")
	public String getIsin() {
		return isin;
	}
	
	/**
	 * Get secAddDefCode
	 * 
	 * @return secAddDefCode
	 **/
	@JsonProperty("secAddDefCode")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	@Valid
	@NotNull
	@Pattern(regexp="^[A-Za-z0-9]{1,9}$")
	public String getSecAddDefCode() {
		return secAddDefCode;
	}
	
	/**
	 * Get amount
	 * 
	 * @return amount
	 **/
	@JsonProperty("amount")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	@Valid
	@NotNull
	@Pattern(regexp="^(0|[1-9]\\d{0,16})(\\.\\d{1,2})?$")
	public String getAmount() {
		return amount;
	}
	
	public void setDistMemberCode(String distMemberCode) {
		this.distMemberCode = distMemberCode;
	}
	
	public void setDistAccNo(String distAccNo) {
		this.distAccNo = distAccNo;
	}
	
	public void setDistSubAccNo(String distSubAccNo) {
		this.distSubAccNo = distSubAccNo;
	}
	
	public void setMic(String mic) {
		this.mic = mic;
	}
	
	public void setIsin(String isin) {
		this.isin = isin;
	}
	
	public void setSecAddDefCode(String secAddDefCode) {
		this.secAddDefCode = secAddDefCode;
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

		Distress distress = (Distress) o;
		return Objects.equals(this.distMemberCode, distress.distMemberCode)
						&& Objects.equals(this.distAccNo, distress.distAccNo)
						&& Objects.equals(this.distSubAccNo, distress.distSubAccNo)
						&& Objects.equals(this.mic, distress.mic)
						&& Objects.equals(this.isin, distress.isin)
						&& Objects.equals(this.secAddDefCode, distress.secAddDefCode)
						&& Objects.equals(this.amount, distress.amount);
	}

	@Override
	public int hashCode() {
		return Objects.hash(distMemberCode, distAccNo, distSubAccNo, mic, isin, secAddDefCode, amount);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class Distress {\n");

		sb.append("    distMemberCode: ").append(toIndentedString(distMemberCode)).append("\n");
		sb.append("    distAccNo: ").append(toIndentedString(distAccNo)).append("\n");
		sb.append("    distSubAccNo: ").append(toIndentedString(distSubAccNo)).append("\n");
		sb.append("    mic: ").append(toIndentedString(mic)).append("\n");
		sb.append("    isin: ").append(toIndentedString(isin)).append("\n");
		sb.append("    secAddDefCode: ").append(toIndentedString(secAddDefCode)).append("\n");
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
