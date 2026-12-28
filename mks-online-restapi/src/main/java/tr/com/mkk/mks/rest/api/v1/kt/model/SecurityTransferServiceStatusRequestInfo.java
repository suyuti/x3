package tr.com.mkk.mks.rest.api.v1.kt.model;

import java.util.Objects;

import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;

public class SecurityTransferServiceStatusRequestInfo {

	private String processDate = null;
	private String valueDate = null;
	private String queryType = null;
	private String receiverMember = null;
	private String sdrMember = null;
	private String opStat = null;

	@JsonProperty("processDate")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	@NotNull
	@Pattern(regexp = "(19([0-9]{2})|2([0-9]{3}))(0[1-9]|1[0-2])(0[1-9]|[1,2][0-9]|3[0-1])")
	public String getProcessDate() {
		return this.processDate;
	}

	public void setProcessDate(String processDate) {
		this.processDate = processDate;
	}

	@JsonProperty("valueDate")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	@NotNull
	@Pattern(regexp = "(19([0-9]{2})|2([0-9]{3}))(0[1-9]|1[0-2])(0[1-9]|[1,2][0-9]|3[0-1])")
	public String getValueDate() {
		return this.valueDate;
	}

	public void setValueDate(String valueDate) {
		this.valueDate = valueDate;
	}

	@JsonProperty("queryType")
	@NotNull
	@Pattern(regexp = "^[SR]$")
	public String getQueryType() {
		return this.queryType;
	}

	public void setQueryType(String queryType) {
		this.queryType = queryType;
	}

	@JsonProperty("receiverMember")
	@Pattern(regexp = "[A-Z0-9]*")
	@Size(min = 3, max = 8)
	public String getReceiverMember() {
		return this.receiverMember;
	}

	public void setReceiverMember(String receiverMember) {
		this.receiverMember = receiverMember;
	}

	@JsonProperty("sdrMember")
	@Pattern(regexp = "[A-Z0-9]*")
	@Size(min = 3, max = 8)
	public String getSdrMember() {
		return this.sdrMember;
	}

	public void setSdrMember(String sdrMember) {
		this.sdrMember = sdrMember;
	}

	@JsonProperty("opStat")
	@Pattern(regexp = "^[A-Z]{1,2}$")
	public String getOpStat() {
		return this.opStat;
	}

	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}
		SecurityTransferServiceStatusRequestInfo securityTransferServiceStatusRequestInfo = (SecurityTransferServiceStatusRequestInfo) o;
		return Objects.equals(this.processDate, securityTransferServiceStatusRequestInfo.processDate)
						&& Objects.equals(this.valueDate, securityTransferServiceStatusRequestInfo.valueDate)
						&& Objects.equals(this.queryType, securityTransferServiceStatusRequestInfo.queryType)
						&& Objects.equals(this.receiverMember, securityTransferServiceStatusRequestInfo.receiverMember)
						&& Objects.equals(this.sdrMember, securityTransferServiceStatusRequestInfo.sdrMember)
						&& Objects.equals(this.opStat, securityTransferServiceStatusRequestInfo.opStat);
	}

	@Override
	public int hashCode() {
		return Objects.hash(processDate, valueDate, queryType, receiverMember, sdrMember, opStat);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class SecurityTransferServiceStatusRequestInfo {\n");

		sb.append("    processDate: ").append(toIndentedString(processDate)).append("\n");
		sb.append("    valueDate: ").append(toIndentedString(valueDate)).append("\n");
		sb.append("    queryType: ").append(toIndentedString(queryType)).append("\n");
		sb.append("    receiverMember: ").append(toIndentedString(receiverMember)).append("\n");
		sb.append("    sdrMember: ").append(toIndentedString(sdrMember)).append("\n");
		sb.append("    opStat: ").append(toIndentedString(opStat)).append("\n");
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
