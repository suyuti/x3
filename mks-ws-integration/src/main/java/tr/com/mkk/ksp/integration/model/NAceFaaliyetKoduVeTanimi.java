package tr.com.mkk.ksp.integration.model;

import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonProperty;

public class NAceFaaliyetKoduVeTanimi {
	
	@JsonProperty("faaliyetAdi")
	private String faaliyetAdi = null;
	
	@JsonProperty("faaliyetKodu")
	private String faaliyetKodu = null;
	
	@JsonProperty("sira")
	private String sira = null;
	
	public NAceFaaliyetKoduVeTanimi faaliyetAdi(String faaliyetAdi) {
		this.faaliyetAdi = faaliyetAdi;
		return this;
	}
	
	public NAceFaaliyetKoduVeTanimi faaliyetKodu(String faaliyetKodu) {
		this.faaliyetKodu = faaliyetKodu;
		return this;
	}
	
	public NAceFaaliyetKoduVeTanimi sira(String sira) {
		this.sira = sira;
		return this;
	}
	
	/**
	 * Get faaliyetAdi
	 * 
	 * @return faaliyetAdi
	 **/
	@JsonProperty("faaliyetAdi")
	public String getFaaliyetAdi() {
		return faaliyetAdi;
	}
	
	/**
	 * Get faaliyetKodu
	 * 
	 * @return faaliyetKodu
	 **/
	@JsonProperty("faaliyetKodu")
	public String getFaaliyetKodu() {
		return faaliyetKodu;
	}
	
	/**
	 * Get sira
	 * 
	 * @return sira
	 **/
	@JsonProperty("sira")
	public String getSira() {
		return sira;
	}
	
	public void setFaaliyetAdi(String faaliyetAdi) {
		this.faaliyetAdi = faaliyetAdi;
	}
	
	public void setFaaliyetKodu(String faaliyetKodu) {
		this.faaliyetKodu = faaliyetKodu;
	}
	
	public void setSira(String sira) {
		this.sira = sira;
	}
	
	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}
		NAceFaaliyetKoduVeTanimi nAceFaaliyetKoduVeTanimi = (NAceFaaliyetKoduVeTanimi) o;
		return Objects.equals(this.faaliyetAdi, nAceFaaliyetKoduVeTanimi.faaliyetAdi)
				&& Objects.equals(this.faaliyetKodu, nAceFaaliyetKoduVeTanimi.faaliyetKodu)
				&& Objects.equals(this.sira, nAceFaaliyetKoduVeTanimi.sira);
	}

	@Override
	public int hashCode() {
		return Objects.hash(faaliyetAdi, faaliyetKodu, sira);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class NAceFaaliyetKoduVeTanimi {\n");

		sb.append("    faaliyetAdi: ").append(toIndentedString(faaliyetAdi)).append("\n");
		sb.append("    faaliyetKodu: ").append(toIndentedString(faaliyetKodu)).append("\n");
		sb.append("    sira: ").append(toIndentedString(sira)).append("\n");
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
