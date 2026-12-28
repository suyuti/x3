package tr.com.mkk.mks.rest.api.v1.ttd.turib.model;

import java.util.List;
import java.util.Objects;

import javax.validation.constraints.Pattern;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;

public class BranchCapacity {

	@JsonProperty("securityType")
	private String securityType = null;

	@JsonProperty("securityTypeDesc")
	private String securityTypeDesc = null;

	@JsonProperty("branchSecurityCapacity")
	private String branchSecurityCapacity = null;

	@JsonProperty("branchSubCapacityList")
	private List<BranchSubCapacity> branchSubCapacityList = null;
	
	/**
	 * 
	 * @param securityType
	 * @return
	 */
	public BranchCapacity securityType(String securityType) {
		this.securityType = securityType;
		return this;
	}
	
	/**
	 * 
	 * @param securityTypeDesc
	 * @return
	 */
	public BranchCapacity securityTypeDesc(String securityTypeDesc) {
		this.securityTypeDesc = securityTypeDesc;
		return this;
	}
	
	/**
	 * 
	 * @param branchSecurityCapacity
	 * @return
	 */
	public BranchCapacity branchSecurityCapacity(String branchSecurityCapacity) {
		this.branchSecurityCapacity = branchSecurityCapacity;
		return this;
	}
	
	/**
	 * 
	 * @param branchSubCapacityList
	 * @return
	 */
	public BranchCapacity branchSubCapacityList(List<BranchSubCapacity> branchSubCapacityList) {
		this.branchSubCapacityList = branchSubCapacityList;
		return this;
	}

	/**
	 * Get securityType
	 * 
	 * @return securityType
	 **/
	@JsonProperty("securityType")
	@Schema(description = "Kıymet Tip Kodu")
	@Pattern(regexp = "")
	public String getSecurityType() {
		return securityType;
	}

	/**
	 * Get securityTypeDesc
	 * 
	 * @return securityTypeDesc
	 **/
	@JsonProperty("securityTypeDesc")
	@Schema(description = "Kıymet Tip Açıklama")
	@Pattern(regexp = "")
	public String getSecurityTypeDesc() {
		return securityTypeDesc;
	}

	/**
	 * Get branchSecurityCapacity
	 * 
	 * @return branchSecurityCapacity
	 **/
	@JsonProperty("branchSecurityCapacity")
	@Schema(description = "Şube Kapasite Miktar")
	@Pattern(regexp = "")
	public String getBranchSecurityCapacity() {
		return branchSecurityCapacity;
	}

	/**
	 * Get branchSubCapacityList
	 * 
	 * @return branchSubCapacityList
	 **/
	@JsonProperty("branchSubCapacityList")
	@Schema(description = "Şube Alt Kapasite Miktar")
	@Pattern(regexp = "")
	public List<BranchSubCapacity> getBranchSubCapacityList() {
		return branchSubCapacityList;
	}

	public void setSecurityType(String securityType) {
		this.securityType = securityType;
	}

	public void setSecurityTypeDesc(String securityTypeDesc) {
		this.securityTypeDesc = securityTypeDesc;
	}

	public void setBranchSecurityCapacity(String branchSecurityCapacity) {
		this.branchSecurityCapacity = branchSecurityCapacity;
	}

	public void setBranchSubCapacityList(List<BranchSubCapacity> branchSubCapacityList) {
		this.branchSubCapacityList = branchSubCapacityList;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}

		BranchCapacity branchCapacity = (BranchCapacity) o;
		return Objects.equals(this.securityType, branchCapacity.securityType)
				&& Objects.equals(this.securityTypeDesc, branchCapacity.securityTypeDesc)
				&& Objects.equals(this.branchSecurityCapacity, branchCapacity.branchSecurityCapacity)
				&& Objects.equals(this.branchSubCapacityList, branchCapacity.branchSubCapacityList);
	}

	@Override
	public int hashCode() {
		return Objects.hash(securityType, securityTypeDesc, branchSecurityCapacity, branchSubCapacityList);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class BranchCapacity {\n");

		sb.append("    securityType: ").append(toIndentedString(securityType)).append("\n");
		sb.append("    securityTypeDesc: ").append(toIndentedString(securityTypeDesc)).append("\n");
		sb.append("    branchSecurityCapacity: ").append(toIndentedString(branchSecurityCapacity)).append("\n");
		sb.append("    branchSubCapacityList: ").append(toIndentedString(branchSubCapacityList)).append("\n");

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
