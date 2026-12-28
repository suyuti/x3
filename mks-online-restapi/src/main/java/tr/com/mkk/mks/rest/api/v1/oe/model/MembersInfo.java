package tr.com.mkk.mks.rest.api.v1.oe.model;

import java.util.Objects;

public class MembersInfo {

	private String keyCode = null;
	private String title = null;
	private String country = null;
	private String aloMkk = null;

	public String getKeyCode() {
		return keyCode;
	}

	public void setKeyCode(String keyCode) {
		this.keyCode = keyCode;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getCountry() {
		return country;
	}

	public void setCountry(String country) {
		this.country = country;
	}

	public String getAloMkk() {
		return aloMkk;
	}

	public void setaloMkk(String aloMkk) {
		this.aloMkk = aloMkk;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}
		MembersInfo membersInfo = (MembersInfo) o;
		return Objects.equals(this.keyCode, membersInfo.keyCode) 
						&& Objects.equals(this.title, membersInfo.title)
						&& Objects.equals(this.country, membersInfo.country)
						&& Objects.equals(this.aloMkk, membersInfo.aloMkk);
	}
	
	@Override
	public int hashCode() {
		return Objects.hash(keyCode, title, country, aloMkk);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class MembersInfo {\n");

		sb.append("    keyCode: ").append(toIndentedString(keyCode)).append("\n");
		sb.append("    title: ").append(toIndentedString(title)).append("\n");
		sb.append("    country: ").append(toIndentedString(country)).append("\n");
		sb.append("    aloMkk: ").append(toIndentedString(aloMkk)).append("\n");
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
