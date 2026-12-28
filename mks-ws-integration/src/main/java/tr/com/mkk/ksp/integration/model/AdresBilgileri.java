package tr.com.mkk.ksp.integration.model;

import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonProperty;

public class AdresBilgileri {
	
	@JsonProperty("adresTipi")
	private String adresTipi = null;
	
	@JsonProperty("adresTipiAciklamasi")
	private String adresTipiAciklamasi = null;
	
	@JsonProperty("mahalleSemt")
	private String mahalleSemt = null;
	
	@JsonProperty("koy")
	private String koy = null;
	
	@JsonProperty("caddeSokak")
	private String caddeSokak = null;
	
	@JsonProperty("disKapiNo")
	private String disKapiNo = null;
	
	@JsonProperty("icKapiNo")
	private String icKapiNo = null;
	
	@JsonProperty("beldeBucak")
	private String beldeBucak = null;
	
	@JsonProperty("ilceAdi")
	private String ilceAdi = null;
	
	@JsonProperty("ilAdi")
	private String ilAdi = null;
	
	@JsonProperty("ilKodu")
	private String ilKodu = null;
	
	@JsonProperty("ilceKodu")
	private String ilceKodu = null;
	
	public AdresBilgileri adresTipi(String adresTipi) {
		this.adresTipi = adresTipi;
		return this;
	}
	
	public AdresBilgileri adresTipiAciklamasi(String adresTipiAciklamasi) {
		this.adresTipiAciklamasi = adresTipiAciklamasi;
		return this;
	}
	
	public AdresBilgileri mahalleSemt(String mahalleSemt) {
		this.mahalleSemt = mahalleSemt;
		return this;
	}
	
	public AdresBilgileri koy(String koy) {
		this.koy = koy;
		return this;
	}
	
	public AdresBilgileri caddeSokak(String caddeSokak) {
		this.caddeSokak = caddeSokak;
		return this;
	}
	
	public AdresBilgileri disKapiNo(String disKapiNo) {
		this.disKapiNo = disKapiNo;
		return this;
	}
	
	public AdresBilgileri icKapiNo(String icKapiNo) {
		this.icKapiNo = icKapiNo;
		return this;
	}
	
	public AdresBilgileri beldeBucak(String beldeBucak) {
		this.beldeBucak = beldeBucak;
		return this;
	}
	
	public AdresBilgileri ilceAdi(String ilceAdi) {
		this.ilceAdi = ilceAdi;
		return this;
	}
	
	public AdresBilgileri ilAdi(String ilAdi) {
		this.ilAdi = ilAdi;
		return this;
	}
	
	public AdresBilgileri ilKodu(String ilKodu) {
		this.ilKodu = ilKodu;
		return this;
	}
	
	public AdresBilgileri ilceKodu(String ilceKodu) {
		this.ilceKodu = ilceKodu;
		return this;
	}
	
	/**
	 * Get adresTipi
	 * 
	 * @return adresTipi
	 **/
	@JsonProperty("adresTipi")
	public String getAdresTipi() {
		return adresTipi;
	}
	
	/**
	 * Get adresTipiAciklamasi
	 * 
	 * @return adresTipiAciklamasi
	 **/
	@JsonProperty("adresTipiAciklamasi")
	public String getAdresTipiAciklamasi() {
		return adresTipiAciklamasi;
	}
	
	/**
	 * Get mahalleSemt
	 * 
	 * @return mahalleSemt
	 **/
	@JsonProperty("mahalleSemt")
	public String getMahalleSemt() {
		return mahalleSemt;
	}
	
	/**
	 * Get koy
	 * 
	 * @return koy
	 **/
	@JsonProperty("koy")
	public String getKoy() {
		return koy;
	}
	
	/**
	 * Get caddeSokak
	 * 
	 * @return caddeSokak
	 **/
	@JsonProperty("caddeSokak")
	public String getCaddeSokak() {
		return caddeSokak;
	}
	
	/**
	 * Get disKapiNo
	 * 
	 * @return disKapiNo
	 **/
	@JsonProperty("disKapiNo")
	public String getDisKapiNo() {
		return disKapiNo;
	}
	
	/**
	 * Get icKapiNo
	 * 
	 * @return icKapiNo
	 **/
	@JsonProperty("icKapiNo")
	public String getIcKapiNo() {
		return icKapiNo;
	}
	
	/**
	 * Get beldeBucak
	 * 
	 * @return beldeBucak
	 **/
	@JsonProperty("beldeBucak")
	public String getBeldeBucak() {
		return beldeBucak;
	}
	
	/**
	 * Get ilceAdi
	 * 
	 * @return ilceAdi
	 **/
	@JsonProperty("ilceAdi")
	public String getIlceAdi() {
		return ilceAdi;
	}
	
	/**
	 * Get ilAdi
	 * 
	 * @return ilAdi
	 **/
	@JsonProperty("ilAdi")
	public String getIlAdi() {
		return ilAdi;
	}
	
	/**
	 * Get ilKodu
	 * 
	 * @return ilKodu
	 **/
	@JsonProperty("ilKodu")
	public String getIlKodu() {
		return ilKodu;
	}
	
	/**
	 * Get ilceKodu
	 * 
	 * @return ilceKodu
	 **/
	@JsonProperty("ilceKodu")
	public String getIlceKodu() {
		return ilceKodu;
	}

	public void setAdresTipi(String adresTipi) {
		this.adresTipi = adresTipi;
	}

	public void setAdresTipiAciklamasi(String adresTipiAciklamasi) {
		this.adresTipiAciklamasi = adresTipiAciklamasi;
	}

	public void setMahalleSemt(String mahalleSemt) {
		this.mahalleSemt = mahalleSemt;
	}

	public void setKoy(String koy) {
		this.koy = koy;
	}

	public void setCaddeSokak(String caddeSokak) {
		this.caddeSokak = caddeSokak;
	}

	public void setDisKapiNo(String disKapiNo) {
		this.disKapiNo = disKapiNo;
	}

	public void setIcKapiNo(String icKapiNo) {
		this.icKapiNo = icKapiNo;
	}

	public void setBeldeBucak(String beldeBucak) {
		this.beldeBucak = beldeBucak;
	}

	public void setIlceAdi(String ilceAdi) {
		this.ilceAdi = ilceAdi;
	}

	public void setIlAdi(String ilAdi) {
		this.ilAdi = ilAdi;
	}

	public void setIlKodu(String ilKodu) {
		this.ilKodu = ilKodu;
	}

	public void setIlceKodu(String ilceKodu) {
		this.ilceKodu = ilceKodu;
	}
	
	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}
		AdresBilgileri adresBilgileri = (AdresBilgileri) o;
		return Objects.equals(this.adresTipi, adresBilgileri.adresTipi)
				&& Objects.equals(this.adresTipiAciklamasi, adresBilgileri.adresTipiAciklamasi)
				&& Objects.equals(this.mahalleSemt, adresBilgileri.mahalleSemt)
				&& Objects.equals(this.koy, adresBilgileri.koy)
				&& Objects.equals(this.caddeSokak, adresBilgileri.caddeSokak)
				&& Objects.equals(this.disKapiNo, adresBilgileri.disKapiNo)
				&& Objects.equals(this.icKapiNo, adresBilgileri.icKapiNo)
				&& Objects.equals(this.beldeBucak, adresBilgileri.beldeBucak)
				&& Objects.equals(this.ilceAdi, adresBilgileri.ilceAdi)
				&& Objects.equals(this.ilAdi, adresBilgileri.ilAdi)
				&& Objects.equals(this.ilKodu, adresBilgileri.ilKodu)
				&& Objects.equals(this.ilceKodu, adresBilgileri.ilceKodu);
	}

	@Override
	public int hashCode() {
		return Objects.hash(adresTipi, adresTipiAciklamasi, mahalleSemt, koy, caddeSokak, disKapiNo, icKapiNo,
				beldeBucak, ilceAdi, ilAdi, ilKodu, ilceKodu);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class AdresBilgileri {\n");

		sb.append("    adresTipi: ").append(toIndentedString(adresTipi)).append("\n");
		sb.append("    adresTipiAciklamasi: ").append(toIndentedString(adresTipiAciklamasi)).append("\n");
		sb.append("    mahalleSemt: ").append(toIndentedString(mahalleSemt)).append("\n");
		sb.append("    koy: ").append(toIndentedString(koy)).append("\n");
		sb.append("    caddeSokak: ").append(toIndentedString(caddeSokak)).append("\n");
		sb.append("    disKapiNo: ").append(toIndentedString(disKapiNo)).append("\n");
		sb.append("    icKapiNo: ").append(toIndentedString(icKapiNo)).append("\n");
		sb.append("    beldeBucak: ").append(toIndentedString(beldeBucak)).append("\n");
		sb.append("    ilceAdi: ").append(toIndentedString(ilceAdi)).append("\n");
		sb.append("    ilAdi: ").append(toIndentedString(ilAdi)).append("\n");
		sb.append("    ilKodu: ").append(toIndentedString(ilKodu)).append("\n");
		sb.append("    ilceKodu: ").append(toIndentedString(ilceKodu)).append("\n");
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
