package tr.com.mkk.mks.rest.api.v1.ttd.turib.model;

import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonProperty;

public class EcTuribNotifyFirstDateOfIssueInfo {

	@JsonProperty("isin")
	private String isin = null;

	@JsonProperty("lastDepositDate")
	private String lastDepositDate = null;

	@JsonProperty("firstIssueDate")
	private String firstIssueDate = null;

	public String getIsin() {
		return isin;
	}

	public void setIsin(String isin) {
		this.isin = isin;
	}

	public String getLastDepositDate() {
		return lastDepositDate;
	}

	public void setLastDepositDate(String lastDepositDate) {
		this.lastDepositDate = lastDepositDate;
	}

	public String getFirstIssueDate() {
		return firstIssueDate;
	}

	public void setFirstIssueDate(String firstIssueDate) {
		this.firstIssueDate = firstIssueDate;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o))
			return true;
		if (o == null || !Objects.equals(getClass(), o.getClass()))
			return false;
		EcTuribNotifyFirstDateOfIssueInfo ecTuribNotifyFirstDateOfIssueInfo = (EcTuribNotifyFirstDateOfIssueInfo) o;
		return Objects.equals(this.isin, ecTuribNotifyFirstDateOfIssueInfo.isin)
						&& Objects.equals(this.lastDepositDate, ecTuribNotifyFirstDateOfIssueInfo.lastDepositDate)
						&& Objects.equals(this.firstIssueDate, ecTuribNotifyFirstDateOfIssueInfo.firstIssueDate);

	}

	@Override
	public int hashCode() {
		return Objects.hash(isin, lastDepositDate, firstIssueDate);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class EcTuribNotifyFirstDateOfIssueReturnInfo {\n");
		sb.append("    isin: ").append(toIndentedString(isin)).append("\n");
		sb.append("    lastDepositDate: ").append(toIndentedString(isin)).append("\n");
		sb.append("    firstIssueDate: ").append(toIndentedString(isin)).append("\n");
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
