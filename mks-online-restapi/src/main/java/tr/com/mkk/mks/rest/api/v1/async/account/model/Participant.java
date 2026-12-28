package tr.com.mkk.mks.rest.api.v1.async.account.model;

import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * Participant
 */
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2025-02-11T11:22:14.516148951Z[GMT]")
public class Participant {
	
	@JsonProperty("customerId")
	private String customerId = null;
	
	@JsonProperty("registryNo")
	private String registryNo = null;
	
	@JsonProperty("qualificationStat")
	private String qualificationStat = null;

	public Participant customerId(String customerId) {
		this.customerId = customerId;
		return this;
	}
	
	public Participant registryNo(String registryNo) {
		this.registryNo = registryNo;
		return this;
	}
	
	public Participant qualificationStat(String qualificationStat) {
		this.qualificationStat = qualificationStat;
		return this;
	}
	
	/**
	 * Get customerId
	 * 
	 * @return customerId
	 **/
	@JsonProperty("customerId")
	@Schema(description = "")
	public String getCustomerId() {
		return customerId;
	}
	
	/**
	 * Get registryNo
	 * 
	 * @return registryNo
	 **/
	@JsonProperty("registryNo")
	@Schema(description = "")
	public String getRegistryNo() {
		return registryNo;
	}
	
	/**
	 * Get qualificationStat
	 * 
	 * @return qualificationStat
	 **/
	@JsonProperty("qualificationStat")
	@Schema(description = "")
	public String getQualificationStat() {
		return qualificationStat;
	}
	
	public void setCustomerId(String customerId) {
		this.customerId = customerId;
	}
	
	public void setRegistryNo(String registryNo) {
		this.registryNo = registryNo;
	}
	
	public void setQualificationStat(String qualificationStat) {
		this.qualificationStat = qualificationStat;
	}
	
	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}
		Participant participant = (Participant) o;
		return Objects.equals(this.customerId, participant.customerId)
				&& Objects.equals(this.registryNo, participant.registryNo)
				&& Objects.equals(this.qualificationStat, participant.qualificationStat);
	}

	@Override
	public int hashCode() {
		return Objects.hash(customerId, registryNo, qualificationStat);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class Participant {\n");

		sb.append("    customerId: ").append(toIndentedString(customerId)).append("\n");
		sb.append("    registryNo: ").append(toIndentedString(registryNo)).append("\n");
		sb.append("    qualificationStat: ").append(toIndentedString(qualificationStat)).append("\n");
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
