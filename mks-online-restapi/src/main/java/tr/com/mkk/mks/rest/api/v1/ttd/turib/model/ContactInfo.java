package tr.com.mkk.mks.rest.api.v1.ttd.turib.model;

import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonProperty;

public class ContactInfo {

	@JsonProperty("phone")
	private String phone = null;

	@JsonProperty("email")
	private String email = null;
	
	/**
	 * 
	 * @param phone
	 * @return
	 */
	public ContactInfo phone(String phone) {
		this.phone = phone;
		return this;
	}
	
	/**
	 * 
	 * @param email
	 * @return
	 */
	public ContactInfo email(String email) {
		this.email = email;
		return this;
	}

	public String getPhone() {
		return phone;
	}
	
	public String getEmail() {
		return email;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}

		ContactInfo contactInfo = (ContactInfo) o;

		return Objects.equals(this.phone, contactInfo.phone) && Objects.equals(this.email, contactInfo.email);
	}

	@Override
	public int hashCode() {
		return Objects.hash(phone, email);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class ContactInfo {\n");

		sb.append("    phone: ").append(toIndentedString(phone)).append("\n");
		sb.append("    email: ").append(toIndentedString(email)).append("\n");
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
