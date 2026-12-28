package tr.com.mkk.mks.rest.api.v1.ttd.turib.model;

import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonProperty;

public class ErrorInfo {

	@JsonProperty("errorDesc")
	private String errorDesc = null;

	@JsonProperty("errorCode")
	private String errorCode = null;

	/**
	 * 
	 * @param errorDesc
	 * @return
	 */
	public ErrorInfo errorDesc(String errorDesc) {
		this.errorDesc = errorDesc;
		return this;
	}

	/**
	 * 
	 * @param errorCode
	 * @return
	 */
	public ErrorInfo errorCode(String errorCode) {
		this.errorCode = errorCode;
		return this;
	}

	/**
	 * Get errorDesc
	 * 
	 * @return errorDesc
	 **/
	@JsonProperty("errorDesc")
	public String getErrorDesc() {
		return errorDesc;
	}

	/**
	 * Get errorCode
	 * 
	 * @return errorCode
	 **/
	@JsonProperty("errorCode")
	public String getErrorCode() {
		return errorCode;
	}

	/**
	 * 
	 * @param errorDesc
	 */
	public void setErrorDesc(String errorDesc) {
		this.errorDesc = errorDesc;
	}

	/**
	 * 
	 * @param errorCode
	 */
	public void setErrorCode(String errorCode) {
		this.errorCode = errorCode;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o))
			return true;

		if (o == null || !Objects.equals(getClass(), o.getClass()))
			return false;

		ErrorInfo errorInfo = (ErrorInfo) o;
		return Objects.equals(this.errorDesc, errorInfo.errorDesc)
				&& Objects.equals(this.errorCode, errorInfo.errorCode);
	}

	@Override
	public int hashCode() {
		return Objects.hash(errorDesc, errorCode);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();

		sb.append("class ErrorInfo {\n");
		sb.append("    errorDesc: ").append(toIndentedString(errorDesc)).append("\n");
		sb.append("    errorCode: ").append(toIndentedString(errorCode)).append("\n");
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
