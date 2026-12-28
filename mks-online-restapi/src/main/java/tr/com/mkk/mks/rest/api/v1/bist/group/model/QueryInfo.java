package tr.com.mkk.mks.rest.api.v1.bist.group.model;

import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonProperty;

public class QueryInfo {

	@JsonProperty("title")
	private String title = null;

	@JsonProperty("taxNo")
	private String taxNo = null;

	@JsonProperty("shortCode")
	private String shortCode = null;

	@JsonProperty("longCode")
	private String longCode = null;

	public QueryInfo title(String title) {
		this.title = title;
		return this;
	}

	public QueryInfo taxNo(String taxNo) {
		this.taxNo = taxNo;
		return this;
	}

	public QueryInfo shortCode(String shortCode) {
		this.shortCode = shortCode;
		return this;
	}

	public QueryInfo longCode(String longCode) {
		this.longCode = longCode;
		return this;
	}

	/**
	 * 
	 * 
	 * @return title
	 **/
	@JsonProperty("title")
	public String getTitle() {
		return title;
	}

	/**
	 * 
	 * 
	 * @return taxNo
	 **/
	@JsonProperty("taxNo")
	public String getTaxNo() {
		return taxNo;
	}

	/**
	 * 
	 * 
	 * @return shortCode
	 **/
	@JsonProperty("shortCode")
	public String getShortCode() {
		return shortCode;
	}

	/**
	 * 
	 * 
	 * @return longCode
	 **/
	@JsonProperty("longCode")
	public String getLongCode() {
		return longCode;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public void setTaxNo(String taxNo) {
		this.taxNo = taxNo;
	}

	public void setShortCode(String shortCode) {
		this.shortCode = shortCode;
	}

	public void setLongCode(String longCode) {
		this.longCode = longCode;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}
		QueryInfo queryInfo = (QueryInfo) o;
		return Objects.equals(this.title, queryInfo.title) && Objects.equals(this.taxNo, queryInfo.taxNo)
				&& Objects.equals(this.shortCode, queryInfo.shortCode)
				&& Objects.equals(this.longCode, queryInfo.longCode);
	}

	@Override
	public int hashCode() {
		return Objects.hash(title, taxNo, shortCode, longCode);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class QueryInfo {\n");

		sb.append("    title: ").append(toIndentedString(title)).append("\n");
		sb.append("    taxNo: ").append(toIndentedString(taxNo)).append("\n");
		sb.append("    shortCode: ").append(toIndentedString(shortCode)).append("\n");
		sb.append("    longCode: ").append(toIndentedString(longCode)).append("\n");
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
