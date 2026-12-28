/**
 * @author skilic
 * @since 2025-05-25
 */
package tr.com.mkk.mks.rest.api.v1.th.model;

import java.util.Objects;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;

/**
 * MatchIdentitiesServiceRequestMatch
 */
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2025-06-17T16:17:48.018915683Z[GMT]")
public class MatchIdentitiesServiceRequestMatch {
	@JsonProperty("memberCode")
	private String memberCode = null;

	@JsonProperty("accountNumber")
	private String accountNumber = null;

	@JsonProperty("participants")
	private MatchIdentitiesServiceRequestMatchParticipants participants = null;

	public MatchIdentitiesServiceRequestMatch memberCode(String memberCode) {
		this.memberCode = memberCode;
		return this;
	}

	/**
	 * Get memberCode
	 * 
	 * @return memberCode
	 **/
	@JsonProperty("memberCode")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "Kimlik eşleştirilecek yatırımcının hesabının bulunduğu üye kodu")
	@Pattern( regexp = "^[A-Z0-9]{3,8}$",  message = "Kimlik eşleştirilecek yatırımcının hesabının bulunduğu üye kodu alanı 3 ile 8 karakter arasında ve yalnızca büyük harf ve rakamlardan oluşmalıdır." )
	@NotNull
	public String getMemberCode() {
		return memberCode;
	}

	public void setMemberCode(String memberCode) {
		this.memberCode = memberCode;
	}

	public MatchIdentitiesServiceRequestMatch accountNumber(String accountNumber) {
		this.accountNumber = accountNumber;
		return this;
	}

	/**
	 * Get accountNumber
	 * 
	 * @return accountNumber
	 **/
	@JsonProperty("accountNumber")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "Kimlik eşleştirilecek yatırımcı hesap numarası")
	@Pattern(regexp = "^[A-Z0-9]{1,15}$",  message = "Hesap numarası 1 ile 15 karakter arasında ve yalnızca büyük harf ve rakamlardan oluşmalıdır." )
	@NotNull
	public String getAccountNumber() {
		return accountNumber;
	}

	public void setAccountNumber(String accountNumber) {
		this.accountNumber = accountNumber;
	}

	public MatchIdentitiesServiceRequestMatch participants(
					MatchIdentitiesServiceRequestMatchParticipants participants) {
		this.participants = participants;
		return this;
	}

	/**
	 * Get participants
	 * 
	 * @return participants
	 **/
	@JsonProperty("participants")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	@NotNull
	@Valid
	public MatchIdentitiesServiceRequestMatchParticipants getParticipants() {
		return participants;
	}

	public void setParticipants(MatchIdentitiesServiceRequestMatchParticipants participants) {
		this.participants = participants;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}
		MatchIdentitiesServiceRequestMatch matchIdentitiesServiceRequestMatch = (MatchIdentitiesServiceRequestMatch) o;
		return Objects.equals(this.memberCode, matchIdentitiesServiceRequestMatch.memberCode)
						&& Objects.equals(this.accountNumber, matchIdentitiesServiceRequestMatch.accountNumber)
						&& Objects.equals(this.participants, matchIdentitiesServiceRequestMatch.participants);
	}

	@Override
	public int hashCode() {
		return Objects.hash(memberCode, accountNumber, participants);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class MatchIdentitiesServiceRequestMatch {\n");

		sb.append("    memberCode: ").append(toIndentedString(memberCode)).append("\n");
		sb.append("    accountNumber: ").append(toIndentedString(accountNumber)).append("\n");
		sb.append("    participants: ").append(toIndentedString(participants)).append("\n");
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
