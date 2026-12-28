
/**
 * @author skilic
 * @since 2025-05-25
 */
package tr.com.mkk.mks.rest.api.v1.inv.model;

import java.util.Objects;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;

/**
 * UpdateInvestorServiceRequestInvestor
 */
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2025-05-03T03:18:19.138982689Z[GMT]")
public class UpdateInvestorServiceRequestInvestor {
	
	@JsonProperty("memberCode")
	private String memberCode = null;

	@JsonProperty("registryNumber")
	private String registryNumber = null;

	@JsonProperty("participant")
	private UpdateInvestorServiceRequestParticipant participant = null;

	public UpdateInvestorServiceRequestInvestor memberCode(String memberCode) {
		this.memberCode = memberCode;
		return this;
	}

	/**
	 * Get memberCode
	 * 
	 * @return memberCode
	 **/
	@JsonProperty("memberCode")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	@NotNull
	@Pattern(regexp = "[A-Z0-9]{3,8}")
	public String getMemberCode() {
		return memberCode;
	}

	public void setMemberCode(String memberCode) {
		this.memberCode = memberCode;
	}

	public UpdateInvestorServiceRequestInvestor registryNumber(String registryNumber) {
		this.registryNumber = registryNumber;
		return this;
	}

	/**
	 * Get registryNumber
	 * 
	 * @return registryNumber
	 **/
	@JsonProperty("registryNumber")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	@NotNull
	@Pattern(regexp = "[0-9]{8}")
	public String getRegistryNumber() {
		return registryNumber;
	}

	public void setRegistryNumber(String registryNumber) {
		this.registryNumber = registryNumber;
	}

	public UpdateInvestorServiceRequestInvestor participant(UpdateInvestorServiceRequestParticipant participant) {
		this.participant = participant;
		return this;
	}

	/**
	 * Get participant
	 * 
	 * @return participant
	 **/
	@JsonProperty("participant")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	@Valid
	@NotNull
	public UpdateInvestorServiceRequestParticipant getParticipant() {
		return participant;
	}

	public void setParticipant(UpdateInvestorServiceRequestParticipant participant) {
		this.participant = participant;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}
		UpdateInvestorServiceRequestInvestor updateInvestorServiceRequestInvestor = (UpdateInvestorServiceRequestInvestor) o;
		return Objects.equals(this.memberCode, updateInvestorServiceRequestInvestor.memberCode)
						&& Objects.equals(this.registryNumber, updateInvestorServiceRequestInvestor.registryNumber)
						&& Objects.equals(this.participant, updateInvestorServiceRequestInvestor.participant);
	}

	@Override
	public int hashCode() {
		return Objects.hash(memberCode, registryNumber, participant);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class UpdateInvestorServiceRequestInvestor {\n");

		sb.append("    memberCode: ").append(toIndentedString(memberCode)).append("\n");
		sb.append("    registryNumber: ").append(toIndentedString(registryNumber)).append("\n");
		sb.append("    participant: ").append(toIndentedString(participant)).append("\n");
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
