package tr.com.mkk.mks.rest.api.v1.ttd.turib.model;

import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonProperty;

public class MemberContactInfo {

	@JsonProperty("memberPhone")
	private String memberPhone = null;

	@JsonProperty("memberEmail")
	private String memberEmail = null;
	
	/**
	 * 
	 * @param memberPhone
	 * @return
	 */
	public MemberContactInfo memberPhone(String memberPhone) {
		this.memberPhone = memberPhone;
		return this;
	}

	/**
	 * 
	 * @param memberEmail
	 * @return
	 */
	public MemberContactInfo memberEmail(String memberEmail) {
		this.memberEmail = memberEmail;
		return this;
	}

	public String getMemberEmail() {
		return memberEmail;
	}

	public String getMemberPhone() {
		return memberPhone;
	}

	public void setMemberPhone(String memberPhone) {
		this.memberPhone = memberPhone;
	}

	public void setMemberEmail(String memberEmail) {
		this.memberEmail = memberEmail;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}

		MemberContactInfo memberContactInfo = (MemberContactInfo) o;

		return Objects.equals(this.memberPhone, memberContactInfo.memberPhone)
						&& Objects.equals(this.memberEmail, memberContactInfo.memberEmail);
	}

	@Override
	public int hashCode() {
		return Objects.hash(memberPhone, memberEmail);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class MemberContactInfo {\n");

		sb.append("    memberPhone: ").append(toIndentedString(memberPhone)).append("\n");
		sb.append("    memberEmail: ").append(toIndentedString(memberEmail)).append("\n");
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
