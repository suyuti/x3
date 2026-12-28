package tr.com.mkk.mks.rest.api.v1.th.model;

import java.util.Objects;

import javax.validation.Valid;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;

public class ValidateAccountInfo {

	@JsonProperty("regNo")
	private String regNo = null;

	/**
	 * 
	 * @param regNo
	 * @return
	 */
	public ValidateAccountInfo regNo(String regNo) {
		this.regNo = regNo;
		return this;
	}

	/**
	 * Get regNo
	 * 
	 * @return regNo
	 **/
	@JsonProperty("regNo")
	@Schema(description = "")
	@Valid
	public String getRegNo() {
		return regNo;
	}

	/**
	 * 
	 * @param regNo
	 */
	public void setRegNo(String regNo) {
		this.regNo = regNo;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o))
			return true;

		if (o == null || !Objects.equals(getClass(), o.getClass()))
			return false;

		ValidateAccountInfo validateAccountInfo = (ValidateAccountInfo) o;
		return Objects.equals(this.regNo, validateAccountInfo.regNo);
	}

	@Override
	public int hashCode() {
		return Objects.hash(regNo);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();

		sb.append("class ValidateAccountInfo {\n");
		sb.append("    regNo: ").append(toIndentedString(regNo)).append("\n");
		sb.append("}");

		return sb.toString();
	}

	/**
	 * Convert the given object to string with each line indented by 4 spaces
	 * (except the first line).
	 */
	private String toIndentedString(java.lang.Object o) {
		if (o == null)
			return "null";

		return o.toString().replace("\n", "\n    ");
	}
}
