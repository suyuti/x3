package tr.com.mkk.ksp.integration.model;

import java.util.List;
import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonProperty;

public class MaliyeRestQueryDPResponse {
	
	@JsonProperty("durum")
	private Durum durum = null;
	
	@JsonProperty("vkn")
	private String vkn = null;
	
	@JsonProperty("tckn")
	private String tckn = null;
	
	@JsonProperty("ad")
	private String ad = null;
	
	@JsonProperty("soyad")
	private String soyad = null;
	
	@JsonProperty("vergiDairesiAdi")
	private String vergiDairesiAdi = null;
	
	@JsonProperty("vergiDairesiKodu")
	private String vergiDairesiKodu = null;
	
	@JsonProperty("sirketinTuru")
	private String sirketinTuru = null;
	
	@JsonProperty("faalTerkDurumu")
	private String faalTerkDurumu = null;
	
	@JsonProperty("nACEFaaliyetKoduveTanimi")
	private List<NAceFaaliyetKoduVeTanimi> nACEFaaliyetKoduveTanimi = null;
	
	@JsonProperty("adresBilgileri")
	private List<AdresBilgileri> adresBilgileri = null;
	
	@JsonProperty("iseBaslamaTarihi")
	private String iseBaslamaTarihi = null;
	
	@JsonProperty("isiBirakmaTarihi")
	private String isiBirakmaTarihi = null;
	
	@JsonProperty("kimlikUnvani")
	private String kimlikUnvani = null;
	
	@JsonProperty("unvan")
	private String unvan = null;
	
	@JsonProperty("kimlikPotansiyel")
	private String kimlikPotansiyel = null;
	
	public MaliyeRestQueryDPResponse durum(Durum durum) {
		this.durum = durum;
		return this;
	}
	
	public MaliyeRestQueryDPResponse vkn(String vkn) {
		this.vkn = vkn;
		return this;
	}
	
	public MaliyeRestQueryDPResponse tckn(String tckn) {
		this.tckn = tckn;
		return this;
	}
	
	public MaliyeRestQueryDPResponse ad(String ad) {
		this.ad = ad;
		return this;
	}
	
	public MaliyeRestQueryDPResponse soyad(String soyad) {
		this.soyad = soyad;
		return this;
	}
	
	public MaliyeRestQueryDPResponse vergiDairesiAdi(String vergiDairesiAdi) {
		this.vergiDairesiAdi = vergiDairesiAdi;
		return this;
	}
	
	public MaliyeRestQueryDPResponse vergiDairesiKodu(String vergiDairesiKodu) {
		this.vergiDairesiKodu = vergiDairesiKodu;
		return this;
	}
	
	public MaliyeRestQueryDPResponse sirketinTuru(String sirketinTuru) {
		this.sirketinTuru = sirketinTuru;
		return this;
	}
	
	public MaliyeRestQueryDPResponse faalTerkDurumu(String faalTerkDurumu) {
		this.faalTerkDurumu = faalTerkDurumu;
		return this;
	}
	
	public MaliyeRestQueryDPResponse nAceFaaliyetKoduVeTanimi(List<NAceFaaliyetKoduVeTanimi> nAceFaaliyetKoduVeTanimi) {
		this.nACEFaaliyetKoduveTanimi = nAceFaaliyetKoduVeTanimi;
		return this;
	}
	
	public MaliyeRestQueryDPResponse adresBilgileri(List<AdresBilgileri> adresBilgileri) {
		this.adresBilgileri = adresBilgileri;
		return this;
	}
	
	public MaliyeRestQueryDPResponse iseBaslamaTarihi(String iseBaslamaTarihi) {
		this.iseBaslamaTarihi = iseBaslamaTarihi;
		return this;
	}
	
	public MaliyeRestQueryDPResponse isiBirakmaTarihi(String isiBirakmaTarihi) {
		this.isiBirakmaTarihi = isiBirakmaTarihi;
		return this;
	}
	
	public MaliyeRestQueryDPResponse kimlikUnvani(String kimlikUnvani) {
		this.kimlikUnvani = kimlikUnvani;
		return this;
	}
	
	public MaliyeRestQueryDPResponse unvan(String unvan) {
		this.unvan = unvan;
		return this;
	}
	
	public MaliyeRestQueryDPResponse kimlikPotansiyel(String kimlikPotansiyel) {
		this.kimlikPotansiyel = kimlikPotansiyel;
		return this;
	}
	
	/**
	 * Get durum
	 * 
	 * @return durum
	 **/
	@JsonProperty("durum")
	public Durum getDurum() {
		return durum;
	}
	
	/**
	 * Get vkn
	 * 
	 * @return vkn
	 **/
	@JsonProperty("vkn")
	public String getVkn() {
		return vkn;
	}
	
	/**
	 * Get tckn
	 * 
	 * @return tckn
	 **/
	@JsonProperty("tckn")
	public String getTckn() {
		return tckn;
	}
	
	/**
	 * Get ad
	 * 
	 * @return ad
	 **/
	@JsonProperty("ad")
	public String getAd() {
		return ad;
	}
	
	/**
	 * Get soyad
	 * 
	 * @return soyad
	 **/
	@JsonProperty("soyad")
	public String getSoyad() {
		return soyad;
	}
	
	/**
	 * Get vergiDairesiAdi
	 * 
	 * @return vergiDairesiAdi
	 **/
	@JsonProperty("vergiDairesiAdi")
	public String getVergiDairesiAdi() {
		return vergiDairesiAdi;
	}
	
	/**
	 * Get vergiDairesiKodu
	 * 
	 * @return vergiDairesiKodu
	 **/
	@JsonProperty("vergiDairesiKodu")
	public String getVergiDairesiKodu() {
		return vergiDairesiKodu;
	}
	
	/**
	 * Get sirketinTuru
	 * 
	 * @return sirketinTuru
	 **/
	@JsonProperty("sirketinTuru")
	public String getSirketinTuru() {
		return sirketinTuru;
	}
	
	/**
	 * Get faalTerkDurumu
	 * 
	 * @return faalTerkDurumu
	 **/
	@JsonProperty("faalTerkDurumu")
	public String getFaalTerkDurumu() {
		return faalTerkDurumu;
	}
	
	/**
	 * Get nAceFaaliyetKoduVeTanimi
	 * 
	 * @return nAceFaaliyetKoduVeTanimi
	 **/
	@JsonProperty("nACEFaaliyetKoduveTanimi")
	public List<NAceFaaliyetKoduVeTanimi> getNAceFaaliyetKoduVeTanimi() {
		return nACEFaaliyetKoduveTanimi;
	}
	
	/**
	 * Get adresBilgileri
	 * 
	 * @return adresBilgileri
	 **/
	@JsonProperty("adresBilgileri")
	public List<AdresBilgileri> getAdresBilgileri() {
		return adresBilgileri;
	}
	
	/**
	 * Get iseBaslamaTarihi
	 * 
	 * @return iseBaslamaTarihi
	 **/
	@JsonProperty("iseBaslamaTarihi")
	public String getIseBaslamaTarihi() {
		return iseBaslamaTarihi;
	}
	
	/**
	 * Get isiBirakmaTarihi
	 * 
	 * @return isiBirakmaTarihi
	 **/
	@JsonProperty("isiBirakmaTarihi")
	public String getIsiBirakmaTarihi() {
		return isiBirakmaTarihi;
	}
	
	/**
	 * Get kimlikUnvani
	 * 
	 * @return kimlikUnvani
	 **/
	@JsonProperty("kimlikUnvani")
	public String getKimlikUnvani() {
		return kimlikUnvani;
	}
	
	/**
	 * Get unvan
	 * 
	 * @return unvan
	 **/
	@JsonProperty("unvan")
	public String getUnvan() {
		return unvan;
	}
	
	/**
	 * Get kimlikPotansiyel
	 * 
	 * @return kimlikPotansiyel
	 **/
	@JsonProperty("kimlikPotansiyel")
	public String getKimlikPotansiyel() {
		return kimlikPotansiyel;
	}

	public void setDurum(Durum durum) {
		this.durum = durum;
	}

	public void setVkn(String vkn) {
		this.vkn = vkn;
	}

	public void setTckn(String tckn) {
		this.tckn = tckn;
	}

	public void setAd(String ad) {
		this.ad = ad;
	}

	public void setSoyad(String soyad) {
		this.soyad = soyad;
	}

	public void setVergiDairesiAdi(String vergiDairesiAdi) {
		this.vergiDairesiAdi = vergiDairesiAdi;
	}

	public void setVergiDairesiKodu(String vergiDairesiKodu) {
		this.vergiDairesiKodu = vergiDairesiKodu;
	}

	public void setSirketinTuru(String sirketinTuru) {
		this.sirketinTuru = sirketinTuru;
	}

	public void setFaalTerkDurumu(String faalTerkDurumu) {
		this.faalTerkDurumu = faalTerkDurumu;
	}

	public void setnAceFaaliyetKoduVeTanimi(List<NAceFaaliyetKoduVeTanimi> nAceFaaliyetKoduVeTanimi) {
		this.nACEFaaliyetKoduveTanimi = nAceFaaliyetKoduVeTanimi;
	}

	public void setAdresBilgileri(List<AdresBilgileri> adresBilgileri) {
		this.adresBilgileri = adresBilgileri;
	}

	public void setIseBaslamaTarihi(String iseBaslamaTarihi) {
		this.iseBaslamaTarihi = iseBaslamaTarihi;
	}

	public void setIsiBirakmaTarihi(String isiBirakmaTarihi) {
		this.isiBirakmaTarihi = isiBirakmaTarihi;
	}

	public void setKimlikUnvani(String kimlikUnvani) {
		this.kimlikUnvani = kimlikUnvani;
	}

	public void setUnvan(String unvan) {
		this.unvan = unvan;
	}

	public void setKimlikPotansiyel(String kimlikPotansiyel) {
		this.kimlikPotansiyel = kimlikPotansiyel;
	}
	
	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}
		MaliyeRestQueryDPResponse maliyeRestQueryDPResponse = (MaliyeRestQueryDPResponse) o;
		return Objects.equals(this.durum, maliyeRestQueryDPResponse.durum)
				&& Objects.equals(this.vkn, maliyeRestQueryDPResponse.vkn)
				&& Objects.equals(this.tckn, maliyeRestQueryDPResponse.tckn)
				&& Objects.equals(this.ad, maliyeRestQueryDPResponse.ad)
				&& Objects.equals(this.soyad, maliyeRestQueryDPResponse.soyad)
				&& Objects.equals(this.vergiDairesiAdi, maliyeRestQueryDPResponse.vergiDairesiAdi)
				&& Objects.equals(this.vergiDairesiKodu, maliyeRestQueryDPResponse.vergiDairesiKodu)
				&& Objects.equals(this.sirketinTuru, maliyeRestQueryDPResponse.sirketinTuru)
				&& Objects.equals(this.faalTerkDurumu, maliyeRestQueryDPResponse.faalTerkDurumu)
				&& Objects.equals(this.nACEFaaliyetKoduveTanimi, maliyeRestQueryDPResponse.nACEFaaliyetKoduveTanimi)
				&& Objects.equals(this.adresBilgileri, maliyeRestQueryDPResponse.adresBilgileri)
				&& Objects.equals(this.iseBaslamaTarihi, maliyeRestQueryDPResponse.iseBaslamaTarihi)
				&& Objects.equals(this.isiBirakmaTarihi, maliyeRestQueryDPResponse.isiBirakmaTarihi)
				&& Objects.equals(this.kimlikUnvani, maliyeRestQueryDPResponse.kimlikUnvani)
				&& Objects.equals(this.unvan, maliyeRestQueryDPResponse.unvan)
				&& Objects.equals(this.kimlikPotansiyel, maliyeRestQueryDPResponse.kimlikPotansiyel);
	}

	@Override
	public int hashCode() {
		return Objects.hash(durum, vkn, tckn, ad, soyad, vergiDairesiAdi, vergiDairesiKodu, sirketinTuru,
				faalTerkDurumu, nACEFaaliyetKoduveTanimi, adresBilgileri, iseBaslamaTarihi, isiBirakmaTarihi,
				kimlikUnvani, unvan, kimlikPotansiyel);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class MaliyeRestQueryDPResponse {\n");

		sb.append("    durum: ").append(toIndentedString(durum)).append("\n");
		sb.append("    vkn: ").append(toIndentedString(vkn)).append("\n");
		sb.append("    tckn: ").append(toIndentedString(tckn)).append("\n");
		sb.append("    ad: ").append(toIndentedString(ad)).append("\n");
		sb.append("    soyad: ").append(toIndentedString(soyad)).append("\n");
		sb.append("    vergiDairesiAdi: ").append(toIndentedString(vergiDairesiAdi)).append("\n");
		sb.append("    vergiDairesiKodu: ").append(toIndentedString(vergiDairesiKodu)).append("\n");
		sb.append("    sirketinTuru: ").append(toIndentedString(sirketinTuru)).append("\n");
		sb.append("    faalTerkDurumu: ").append(toIndentedString(faalTerkDurumu)).append("\n");
		sb.append("    nAceFaaliyetKoduVeTanimi: ").append(toIndentedString(nACEFaaliyetKoduveTanimi)).append("\n");
		sb.append("    adresBilgileri: ").append(toIndentedString(adresBilgileri)).append("\n");
		sb.append("    iseBaslamaTarihi: ").append(toIndentedString(iseBaslamaTarihi)).append("\n");
		sb.append("    isiBirakmaTarihi: ").append(toIndentedString(isiBirakmaTarihi)).append("\n");
		sb.append("    kimlikUnvani: ").append(toIndentedString(kimlikUnvani)).append("\n");
		sb.append("    unvan: ").append(toIndentedString(unvan)).append("\n");
		sb.append("    kimlikPotansiyel: ").append(toIndentedString(kimlikPotansiyel)).append("\n");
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
