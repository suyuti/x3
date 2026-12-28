package tr.com.mkk.mks.rest.api.v1.async.other.model;

import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;

public class SenderInfo {

	@JsonProperty("senderName")
	private String senderName = null;

	@JsonProperty("senderIdentityNo")
	private String senderIdentityNo = null;

	public SenderInfo senderName(String senderName) {
		this.senderName = senderName;
		return this;
	}

	public SenderInfo senderIdentityNo(String senderIdentityNo) {
		this.senderIdentityNo = senderIdentityNo;
		return this;
	}

	/**
	 * Get senderName
	 * 
	 * @return senderName
	 **/
	@JsonProperty("senderName")
	@Schema(description = "((.){1,50})?")
	public String getSenderName() {
		return senderName;
	}

	/**
	 * Get senderIdentityNo
	 * 
	 * @return senderIdentityNo
	 **/
	@JsonProperty("senderIdentityNo")
	@Schema(description = "[0-9]{10,11}")
	public String getSenderIdentityNo() {
		return senderIdentityNo;
	}

	public void setSenderName(String senderName) {
		this.senderName = senderName;
	}

	public void setSenderIdentityNo(String senderIdentityNo) {
		this.senderIdentityNo = senderIdentityNo;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}
		SenderInfo senderInfo = (SenderInfo) o;
		return Objects.equals(this.senderName, senderInfo.senderName)
				&& Objects.equals(this.senderIdentityNo, senderInfo.senderIdentityNo);
	}

	@Override
	public int hashCode() {
		return Objects.hash(senderName, senderIdentityNo);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class SenderInfo {\n");

		sb.append("    senderName: ").append(toIndentedString(senderName)).append("\n");
		sb.append("    senderIdentityNo: ").append(toIndentedString(senderIdentityNo)).append("\n");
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
