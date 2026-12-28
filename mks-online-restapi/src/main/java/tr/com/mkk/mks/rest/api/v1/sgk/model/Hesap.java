package tr.com.mkk.mks.rest.api.v1.sgk.model;

import java.math.BigDecimal;
import java.util.Objects;

import javax.validation.Valid;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;

public class Hesap {

	@JsonProperty("blokeTutar")
	private BigDecimal blokeTutar = null;

	@JsonProperty("hesapID")
	private String hesapID = null;

	@JsonProperty("hesapNo")
	private String hesapNo = null;

	@JsonProperty("kiymet")
	private Kiymet kiymet = null;

	@JsonProperty("shabilgileri")
	private ShaBilgileri shabilgileri = null;

	@JsonProperty("subeAd")
	private String subeAd = null;

	@JsonProperty("subeKod")
	private String subeKod = null;

	@JsonProperty("turKod")
	private String turKod = null;

	@JsonProperty("vadeBitisTar")
	private String vadeBitisTar = null;

	public Hesap blokeTutar(BigDecimal blokeTutar) {
		this.blokeTutar = blokeTutar;
		return this;
	}

	@JsonProperty("blokeTutar")
	@Schema(description = "")
	@Valid
	public BigDecimal getBlokeTutar() {
		return blokeTutar;
	}

	public void setBlokeTutar(BigDecimal blokeTutar) {
		this.blokeTutar = blokeTutar;
	}

	public Hesap hesapID(String hesapID) {
		this.hesapID = hesapID;
		return this;
	}

	@JsonProperty("hesapID")
	@Schema(description = "")
	@Valid
	public String getHesapID() {
		return hesapID;
	}

	public void setHesapID(String hesapID) {
		this.hesapID = hesapID;
	}

	public Hesap hesapNo(String hesapNo) {
		this.hesapNo = hesapNo;
		return this;
	}

	@JsonProperty("hesapNo")
	@Schema(description = "")
	@Valid
	public String getHesapNo() {
		return hesapNo;
	}

	public void setHesapNo(String hesapNo) {
		this.hesapNo = hesapNo;
	}

	public Hesap kiymet(Kiymet kiymet) {
		this.kiymet = kiymet;
		return this;
	}

	@JsonProperty("kiymet")
	@Schema(description = "")
	@Valid
	public Kiymet getKiymet() {
		return kiymet;
	}

	public void setKiymet(Kiymet kiymet) {
		this.kiymet = kiymet;
	}

	public Hesap shabilgileri(ShaBilgileri shabilgileri) {
		this.shabilgileri = shabilgileri;
		return this;
	}

	@JsonProperty("shabilgileri")
	@Schema(description = "")
	@Valid
	public ShaBilgileri getShabilgileri() {
		return shabilgileri;
	}

	public void setShabilgileri(ShaBilgileri shabilgileri) {
		this.shabilgileri = shabilgileri;
	}

	public Hesap subeAd(String subeAd) {
		this.subeAd = subeAd;
		return this;
	}

	@JsonProperty("subeAd")
	@Schema(description = "")
	@Valid
	public String getSubeAd() {
		return subeAd;
	}

	public void setSubeAd(String subeAd) {
		this.subeAd = subeAd;
	}

	public Hesap subeKod(String subeKod) {
		this.subeKod = subeKod;
		return this;
	}

	@JsonProperty("subeKod")
	@Schema(description = "")
	@Valid
	public String getSubeKod() {
		return subeKod;
	}

	public void setSubeKod(String subeKod) {
		this.subeKod = subeKod;
	}

	public Hesap turKod(String turKod) {
		this.turKod = turKod;
		return this;
	}

	@JsonProperty("turKod")
	@Schema(description = "")
	@Valid
	public String getTurKod() {
		return turKod;
	}

	public void setTurKod(String turKod) {
		this.turKod = turKod;
	}

	public Hesap vadeBitisTar(String vadeBitisTar) {
		this.vadeBitisTar = vadeBitisTar;
		return this;
	}

	@JsonProperty("vadeBitisTar")
	@Schema(description = "")
	@Valid
	public String getVadeBitisTar() {
		return vadeBitisTar;
	}

	public void setVadeBitisTar(String vadeBitisTar) {
		this.vadeBitisTar = vadeBitisTar;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}
		Hesap hesap = (Hesap) o;
		return Objects.equals(this.blokeTutar, hesap.blokeTutar)
				&& Objects.equals(this.hesapID, hesap.hesapID)
				&& Objects.equals(this.hesapNo, hesap.hesapNo)
				&& Objects.equals(this.kiymet, hesap.kiymet)
				&& Objects.equals(this.shabilgileri, hesap.shabilgileri)
				&& Objects.equals(this.subeAd, hesap.subeAd)
				&& Objects.equals(this.subeKod, hesap.subeKod)
				&& Objects.equals(this.turKod, hesap.turKod)
				&& Objects.equals(this.vadeBitisTar, hesap.vadeBitisTar);
	}

	@Override
	public int hashCode() {
		return Objects.hash(blokeTutar, hesapID, hesapNo, kiymet, shabilgileri, subeAd, subeKod, turKod, vadeBitisTar);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class Hesap {\n");

		sb.append("    blokeTutar: ").append(toIndentedString(blokeTutar)).append("\n");
		sb.append("    hesapID: ").append(toIndentedString(hesapID)).append("\n");
		sb.append("    hesapNo: ").append(toIndentedString(hesapNo)).append("\n");
		sb.append("    kiymet: ").append(toIndentedString(kiymet)).append("\n");
		sb.append("    shabilgileri: ").append(toIndentedString(shabilgileri)).append("\n");
		sb.append("    subeAd: ").append(toIndentedString(subeAd)).append("\n");
		sb.append("    subeKod: ").append(toIndentedString(subeKod)).append("\n");
		sb.append("    turKod: ").append(toIndentedString(turKod)).append("\n");
		sb.append("    vadeBitisTar: ").append(toIndentedString(vadeBitisTar)).append("\n");
		sb.append("}");
		return sb.toString();
	}

	private String toIndentedString(java.lang.Object o) {
		if (o == null) {
			return "null";
		}
		return o.toString().replace("\n", "\n    ");
	}
}
