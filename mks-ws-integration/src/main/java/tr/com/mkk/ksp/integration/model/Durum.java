package tr.com.mkk.ksp.integration.model;

import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Durum {
	
	@JsonProperty("durumKodu")
	private String durumKodu = null;
	
	@JsonProperty("durumKodAciklamasi")
	private String durumKodAciklamasi = null;
	
	@JsonProperty("hataDetayBilgisi")
	private String hataDetayBilgisi = null;
	
	@JsonProperty("sonuc")
	private Boolean sonuc = null;
	
	public Durum durumKodu(String durumKodu) {
		this.durumKodu = durumKodu;
		return this;
	}
	
	public Durum durumKodAciklamasi(String durumKodAciklamasi) {
		this.durumKodAciklamasi = durumKodAciklamasi;
		return this;
	}
	
	public Durum hataDetayBilgisi(String hataDetayBilgisi) {
		this.hataDetayBilgisi = hataDetayBilgisi;
		return this;
	}
	
	public Durum sonuc(Boolean sonuc) {
		this.sonuc = sonuc;
		return this;
	}
	
	/**
	 * Get durumKodu
	 * 
	 * @return durumKodu
	 **/
	@JsonProperty("durumKodu")
	public String getDurumKodu() {
		return durumKodu;
	}
	
	/**
	 * Get durumKodAciklamasi
	 * 
	 * @return durumKodAciklamasi
	 **/
	@JsonProperty("durumKodAciklamasi")
	public String getDurumKodAciklamasi() {
		return durumKodAciklamasi;
	}
	
	/**
	 * Get hataDetayBilgisi
	 * 
	 * @return hataDetayBilgisi
	 **/
	@JsonProperty("hataDetayBilgisi")
	public String getHataDetayBilgisi() {
		return hataDetayBilgisi;
	}
	
	/**
	 * Get sonuc
	 * 
	 * @return sonuc
	 **/
	@JsonProperty("sonuc")
	public Boolean getSonuc() {
		return sonuc;
	}
	
	public void setDurumKodu(String durumKodu) {
		this.durumKodu = durumKodu;
	}
	
	public void setDurumKodAciklamasi(String durumKodAciklamasi) {
		this.durumKodAciklamasi = durumKodAciklamasi;
	}
	
	public void setHataDetayBilgisi(String hataDetayBilgisi) {
		this.hataDetayBilgisi = hataDetayBilgisi;
	}
	
	public void setSonuc(Boolean sonuc) {
		this.sonuc = sonuc;
	}
	
	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}
		Durum durum = (Durum) o;
		return Objects.equals(this.durumKodu, durum.durumKodu)
				&& Objects.equals(this.durumKodAciklamasi, durum.durumKodAciklamasi)
				&& Objects.equals(this.hataDetayBilgisi, durum.hataDetayBilgisi)
				&& Objects.equals(this.sonuc, durum.sonuc);
	}

	@Override
	public int hashCode() {
		return Objects.hash(durumKodu, durumKodAciklamasi, hataDetayBilgisi, sonuc);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class Durum {\n");

		sb.append("    durumKodu: ").append(toIndentedString(durumKodu)).append("\n");
		sb.append("    durumKodAciklamasi: ").append(toIndentedString(durumKodAciklamasi)).append("\n");
		sb.append("    hataDetayBilgisi: ").append(toIndentedString(hataDetayBilgisi)).append("\n");
		sb.append("    sonuc: ").append(toIndentedString(sonuc)).append("\n");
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
