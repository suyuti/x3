package tr.com.mkk.ksp.integration.model;

import java.util.Objects;

public class GibRequest {
	
	private String vkn = null;
	
	private String kullaniciKodu = null;
	
	public GibRequest vkn(String vkn) {
		this.vkn = vkn;
		return this;
	}
	
	public GibRequest kullaniciKodu(String kullaniciKodu) {
		this.kullaniciKodu = kullaniciKodu;
		return this;
	}

	public String getVkn() {
		return vkn;
	}

	public String getKullaniciKodu() {
		return kullaniciKodu;
	}

	public void setVkn(String vkn) {
		this.vkn = vkn;
	}

	public void setKullaniciKodu(String kullaniciKodu) {
		this.kullaniciKodu = kullaniciKodu;
	}
	
	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}
		GibRequest gibRequest = (GibRequest) o;
		return Objects.equals(this.vkn, gibRequest.vkn)
				&& Objects.equals(this.kullaniciKodu, gibRequest.kullaniciKodu);
	}

	@Override
	public int hashCode() {
		return Objects.hash(vkn, kullaniciKodu);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class GibRequest {\n");

		sb.append("    vkn: ").append(toIndentedString(vkn)).append("\n");
		sb.append("    kullaniciKodu: ").append(toIndentedString(kullaniciKodu)).append("\n");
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
