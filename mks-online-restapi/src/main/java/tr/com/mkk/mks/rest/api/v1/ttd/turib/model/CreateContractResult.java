package tr.com.mkk.mks.rest.api.v1.ttd.turib.model;

import java.util.List;
import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonProperty;

public class CreateContractResult {

	@JsonProperty("contractNo")
	private String contractNo = null;

	@JsonProperty("depoDayCountList")
	private List<DepoDayCountInfo> depoDayCountList = null;

	@JsonProperty("errorList")
	private List<ErrorInfo> errorList = null;

	/**
	 * 
	 * @param contractNo
	 * @return
	 */
	public CreateContractResult contractNo(String contractNo) {
		this.contractNo = contractNo;
		return this;
	}

	/**
	 * 
	 * @param depoDayCountList
	 * @return
	 */
	public CreateContractResult depoDayCountList(List<DepoDayCountInfo> depoDayCountList) {
		this.depoDayCountList = depoDayCountList;
		return this;
	}

	/**
	 * 
	 * @param errorList
	 * @return
	 */
	public CreateContractResult errorList(List<ErrorInfo> errorList) {
		this.errorList = errorList;
		return this;
	}

	/**
	 * Get contractNo
	 * 
	 * @return contractNo
	 **/
	@JsonProperty("contractNo")
	public String getContractNo() {
		return contractNo;
	}

	/**
	 * Get depoDayCountList
	 * 
	 * @return depoDayCountList
	 **/
	@JsonProperty("depoDayCountList")
	public List<DepoDayCountInfo> getDepoDayCountList() {
		return depoDayCountList;
	}

	/**
	 * Get errorList
	 * 
	 * @return errorList
	 **/
	@JsonProperty("errorList")
	public List<ErrorInfo> getErrorList() {
		return errorList;
	}

	/**
	 * 
	 * @param contractNo
	 */
	public void setContractNo(String contractNo) {
		this.contractNo = contractNo;
	}

	/**
	 * 
	 * @param depoDayCountList
	 */
	public void setDepoDayCountList(List<DepoDayCountInfo> depoDayCountList) {
		this.depoDayCountList = depoDayCountList;
	}

	/**
	 * 
	 * @param errorList
	 */
	public void setErrorList(List<ErrorInfo> errorList) {
		this.errorList = errorList;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o))
			return true;

		if (o == null || !Objects.equals(getClass(), o.getClass()))
			return false;

		CreateContractResult createContractResult = (CreateContractResult) o;
		return Objects.equals(this.contractNo, createContractResult.contractNo)
				&& Objects.equals(this.depoDayCountList, createContractResult.depoDayCountList)
				&& Objects.equals(this.errorList, createContractResult.errorList);
	}

	@Override
	public int hashCode() {
		return Objects.hash(contractNo, depoDayCountList, errorList);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();

		sb.append("class CreateContractResult {\n");
		sb.append("    contractNo: ").append(toIndentedString(contractNo)).append("\n");
		sb.append("    depoDayCountList: ").append(toIndentedString(depoDayCountList)).append("\n");
		sb.append("    errorList: ").append(toIndentedString(errorList)).append("\n");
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
