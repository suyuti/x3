/**
 * @author skilic
 * @since 2025-05-25
 */
package tr.com.mkk.mks.rest.api.v1.th.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;

/**
 * MatchIdentitiesServiceRequestMatchParticipants
 */
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2025-06-17T16:17:48.018915683Z[GMT]")
public class MatchIdentitiesServiceRequestMatchParticipants {
	@JsonProperty("accountParticipant")
	private List<MatchIdentitiesServiceRequestAccountParticipant> accountParticipant = new ArrayList<MatchIdentitiesServiceRequestAccountParticipant>();

	public MatchIdentitiesServiceRequestMatchParticipants accountParticipant(
					List<MatchIdentitiesServiceRequestAccountParticipant> accountParticipant) {
		this.accountParticipant = accountParticipant;
		return this;
	}

	public MatchIdentitiesServiceRequestMatchParticipants addAccountParticipantItem(
					MatchIdentitiesServiceRequestAccountParticipant accountParticipantItem) {
		this.accountParticipant.add(accountParticipantItem);
		return this;
	}

	/**
	 * Get accountParticipant
	 * 
	 * @return accountParticipant
	 **/
	@JsonProperty("accountParticipant")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	@NotNull(message = "may not be null") 
	@Valid
	@Size(min = 1, message = "may not be null")
	public List<MatchIdentitiesServiceRequestAccountParticipant> getAccountParticipant() {
		return accountParticipant;
	}

	public void setAccountParticipant(List<MatchIdentitiesServiceRequestAccountParticipant> accountParticipant) {
		this.accountParticipant = accountParticipant;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}
		MatchIdentitiesServiceRequestMatchParticipants matchIdentitiesServiceRequestMatchParticipants = (MatchIdentitiesServiceRequestMatchParticipants) o;
		return Objects.equals(this.accountParticipant,
						matchIdentitiesServiceRequestMatchParticipants.accountParticipant);
	}

	@Override
	public int hashCode() {
		return Objects.hash(accountParticipant);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class MatchIdentitiesServiceRequestMatchParticipants {\n");

		sb.append("    accountParticipant: ").append(toIndentedString(accountParticipant)).append("\n");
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
