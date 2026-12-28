package tr.com.mkk.mks.rest.api.v1.ttd.turib.model;

import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;

public class NotifyFirstDateOfIssueInfo {

	@JsonProperty("isin")
	private String isin = null;
	
	public NotifyFirstDateOfIssueInfo isin(String isin) {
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
		if (Objects.equals(this, o))
			return true;
		if (o == null || !Objects.equals(getClass(), o.getClass()))
			return false;
		NotifyFirstDateOfIssueInfo notifyFirstDateOfIssueInfo = (NotifyFirstDateOfIssueInfo) o;
		return Objects.equals(this.isin, notifyFirstDateOfIssueInfo.isin);

	}

	@Override
	public int hashCode() {
		return Objects.hash(isin);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class NotifyFirstDateOfIssueInfo {\n");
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
