package tr.com.mkk.mks.rest.api.v1.ttd.turib.model;

import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonProperty;

public class MemberAdressInfo {

	@JsonProperty("memberAddress")
	private String memberAddress = null;

	@JsonProperty("memberAddressDistrict")
	private String memberAddressDistrict = null;

	@JsonProperty("memberAddressCity")
	private String memberAddressCity = null;
	
	/**
	 * 
	 * @param memberAddress
	 * @return
	 */
	public MemberAdressInfo memberAddress(String memberAddress) {
		this.memberAddress = memberAddress;
		return this;
	}
	
	/**
	 * 
	 * @param memberAddressDistrict
	 * @return
	 */
	public MemberAdressInfo memberAddressDistrict(String memberAddressDistrict) {
		this.memberAddressDistrict = memberAddressDistrict;
		return this;
	}
	
	/**
	 * 
	 * @param memberAddressCity
	 * @return
	 */
	public MemberAdressInfo memberAddressCity(String memberAddressCity) {
		this.memberAddressCity = memberAddressCity;
		return this;
	}

	public String getMemberAddress() {
		return memberAddress;
	}
	
	public String getMemberAddressDistrict() {
		return memberAddressDistrict;
	}
	
	public String getMemberAddressCity() {
		return memberAddressCity;
	}

	public void setMemberAddress(String memberAddress) {
		this.memberAddress = memberAddress;
	}

	public void setMemberAddressDistrict(String memberAddressDistrict) {
		this.memberAddressDistrict = memberAddressDistrict;
	}

	public void setMemberAddressCity(String memberAddressCity) {
		this.memberAddressCity = memberAddressCity;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}

		MemberAdressInfo memberAdressInfo = (MemberAdressInfo) o;

		return Objects.equals(this.memberAddress, memberAdressInfo.memberAddress)
						&& Objects.equals(this.memberAddressDistrict, memberAdressInfo.memberAddressDistrict)
						&& Objects.equals(this.memberAddressCity, memberAdressInfo.memberAddressCity);
	}

	@Override
	public int hashCode() {
		return Objects.hash(memberAddress, memberAddressDistrict, memberAddressCity);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class MemberAdressInfo {\n");

		sb.append("    memberAddress: ").append(toIndentedString(memberAddress)).append("\n");
		sb.append("    memberAddressDistrict: ").append(toIndentedString(memberAddressDistrict)).append("\n");
		sb.append("    memberAddressCity: ").append(toIndentedString(memberAddressCity)).append("\n");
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
