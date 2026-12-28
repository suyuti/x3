package tr.com.mkk.mks.rest.api.v1.ttd.turib.model;

import java.util.Objects;

import javax.validation.constraints.Pattern;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;

public class BranchSubCapacity {

	@JsonProperty("ecommodityType")
	private String ecommodityType = null;

	@JsonProperty("capacity")
	private String capacity = null;

	@JsonProperty("ecommodityUnit")
	private String ecommodityUnit = null;
	
	/**
	 * 
	 * @param ecommodityType
	 * @return
	 */
	public BranchSubCapacity ecommodityType(String ecommodityType) {
		this.ecommodityType = ecommodityType;
		return this;
	}
	
	/**
	 * 
	 * @param capacity
	 * @return
	 */
	public BranchSubCapacity capacity(String capacity) {
		this.capacity = capacity;
		return this;
	}
	
	/**
	 * 
	 * @param ecommodityUnit
	 * @return
	 */
	public BranchSubCapacity ecommodityUnit(String ecommodityUnit) {
		this.ecommodityUnit = ecommodityUnit;
		return this;
	}

	/**
	 * Get ecommodityType
	 * 
	 * @return ecommodityType
	 **/
	@JsonProperty("ecommodityType")
	@Schema(description = "")
	@Pattern(regexp = "")
	public String getEcommodityType() {
		return ecommodityType;
	}

	/**
	 * Get capacity
	 * 
	 * @return capacity
	 **/
	@JsonProperty("capacity")
	@Schema(description = "")
	@Pattern(regexp = "")
	public String getCapacity() {
		return capacity;
	}

	/**
	 * Get ecommodityUnit
	 * 
	 * @return ecommodityUnit
	 **/
	@JsonProperty("ecommodityUnit")
	@Schema(description = "")
	@Pattern(regexp = "")
	public String getEcommodityUnit() {
		return ecommodityUnit;
	}

	public void setEcommodityType(String ecommodityType) {
		this.ecommodityType = ecommodityType;
	}

	public void setCapacity(String capacity) {
		this.capacity = capacity;
	}

	public void setEcommodityUnit(String ecommodityUnit) {
		this.ecommodityUnit = ecommodityUnit;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}

		BranchSubCapacity branchSubCapacityInfo = (BranchSubCapacity) o;
		return Objects.equals(this.ecommodityType, branchSubCapacityInfo.ecommodityType)
				&& Objects.equals(this.capacity, branchSubCapacityInfo.capacity)
				&& Objects.equals(this.ecommodityUnit, branchSubCapacityInfo.ecommodityUnit);
	}

	@Override
	public int hashCode() {
		return Objects.hash(ecommodityType, capacity, ecommodityUnit);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class BranchSubCapacity {\n");

		sb.append("    ecommodityType: ").append(toIndentedString(ecommodityType)).append("\n");
		sb.append("    capacity: ").append(toIndentedString(capacity)).append("\n");
		sb.append("    ecommodityUnit: ").append(toIndentedString(ecommodityUnit)).append("\n");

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
