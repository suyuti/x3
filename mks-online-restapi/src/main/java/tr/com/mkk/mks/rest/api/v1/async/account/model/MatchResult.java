package tr.com.mkk.mks.rest.api.v1.async.account.model;

import java.util.List;
import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * MatchResult
 */
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2025-02-11T11:22:14.516148951Z[GMT]")
public class MatchResult {

	@JsonProperty("memberCode")
	private String memberCode = null;

	@JsonProperty("accountNo")
	private String accountNo = null;

	@JsonProperty("accountState")
	private String accountState = null;
	
	@JsonProperty("participants")
	private List<Participant> participants = null;
	
	@JsonProperty("failedParticipant")
	private FailedParticipant failedParticipant = null;
	
	public MatchResult memberCode(String memberCode) {
		this.memberCode = memberCode;
		return this;
	}
	
	public MatchResult accountNo(String accountNo) {
		this.accountNo = accountNo;
		return this;
	}
	
	public MatchResult accountState(String accountState) {
		this.accountState = accountState;
		return this;
	}
	
	public MatchResult participants(List<Participant> participants) {
		this.participants = participants;
		return this;
	}
	
	public MatchResult failedParticipant(FailedParticipant failedParticipant) {
		this.failedParticipant = failedParticipant;
		return this;
	}
	
	/**
	 * Get memberCode
	 * 
	 * @return memberCode
	 **/
	@JsonProperty("memberCode")
	@Schema(description = "")
	public String getMemberCode() {
		return memberCode;
	}
	
	/**
	 * Get accountNo
	 * 
	 * @return accountNo
	 **/
	@JsonProperty("accountNo")
	@Schema(description = "")
	public String getAccountNo() {
		return accountNo;
	}
	
	/**
	 * Get accountState
	 * 
	 * @return accountState
	 **/
	@JsonProperty("accountState")
	@Schema(description = "")
	public String getAccountState() {
		return accountState;
	}
	
	/**
	 * Get participant
	 * 
	 * @return participant
	 **/
	@JsonProperty("participants")
	@Schema(description = "")
	public List<Participant> getParticipants() {
		return participants;
	}
	
	/**
	 * Get failedParticipant
	 * 
	 * @return failedParticipant
	 **/
	@JsonProperty("failedParticipant")
	@Schema(description = "")
	public FailedParticipant getFailedParticipant() {
		return failedParticipant;
	}
	
	public void setMemberCode(String memberCode) {
		this.memberCode = memberCode;
	}
	
	public void setAccountNo(String accountNo) {
		this.accountNo = accountNo;
	}
	
	public void setAccountState(String accountState) {
		this.accountState = accountState;
	}
	
	public void setParticipants(List<Participant> participants) {
		this.participants = participants;
	}
	
	public void setFailedParticipant(FailedParticipant failedParticipant) {
		this.failedParticipant = failedParticipant;
	}
	
	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}
		MatchResult matchResult = (MatchResult) o;
		return Objects.equals(this.memberCode, matchResult.memberCode)
				&& Objects.equals(this.accountNo, matchResult.accountNo)
				&& Objects.equals(this.accountState, matchResult.accountState)
				&& Objects.equals(this.participants, matchResult.participants)
				&& Objects.equals(this.failedParticipant, matchResult.failedParticipant);
	}

	@Override
	public int hashCode() {
		return Objects.hash(memberCode, accountNo, accountState, participants, failedParticipant);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class MatchResult {\n");

		sb.append("    memberCode: ").append(toIndentedString(memberCode)).append("\n");
		sb.append("    accountNo: ").append(toIndentedString(accountNo)).append("\n");
		sb.append("    accountState: ").append(toIndentedString(accountState)).append("\n");
		sb.append("    participants: ").append(toIndentedString(participants)).append("\n");
		sb.append("    failedParticipant: ").append(toIndentedString(failedParticipant)).append("\n");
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
