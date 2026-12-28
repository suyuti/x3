package tr.com.mkk.mks.rest.api.v1.sgk.model;

import java.math.BigDecimal;
import java.util.Objects;

import javax.validation.Valid;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;

public class Kiymet {

	@JsonProperty("altHesap")
	private String altHesap = null;

	@JsonProperty("ekTanim")
	private String ekTanim = null;

	@JsonProperty("kiymetKod")
	private String kiymetKod = null;

	@JsonProperty("kiymetTuru")
	private String kiymetTuru = null;

	@JsonProperty("miktar")
	private BigDecimal miktar = null;

	@JsonProperty("uyeKod")
	private String uyeKod = null;

	public Kiymet altHesap(String altHesap) {
		this.altHesap = altHesap;
		return this;
	}

	@JsonProperty("altHesap")
	@Schema(description = "")
	@Valid
	public String getAltHesap() {
		return altHesap;
	}

	public void setAltHesap(String altHesap) {
		this.altHesap = altHesap;
	}

	public Kiymet ekTanim(String ekTanim) {
		this.ekTanim = ekTanim;
		return this;
	}

	@JsonProperty("ekTanim")
	@Schema(description = "")
	@Valid
	public String getEkTanim() {
		return ekTanim;
	}

	public void setEkTanim(String ekTanim) {
		this.ekTanim = ekTanim;
	}

	public Kiymet kiymetKod(String kiymetKod) {
		this.kiymetKod = kiymetKod;
		return this;
	}

	@JsonProperty("kiymetKod")
	@Schema(description = "")
	@Valid
	public String getKiymetKod() {
		return kiymetKod;
	}

	public void setKiymetKod(String kiymetKod) {
		this.kiymetKod = kiymetKod;
	}

	public Kiymet kiymetTuru(String kiymetTuru) {
		this.kiymetTuru = kiymetTuru;
		return this;
	}

	@JsonProperty("kiymetTuru")
	@Schema(description = "")
	@Valid
	public String getKiymetTuru() {
		return kiymetTuru;
	}

	public void setKiymetTuru(String kiymetTuru) {
		this.kiymetTuru = kiymetTuru;
	}

	public Kiymet miktar(BigDecimal miktar) {
		this.miktar = miktar;
		return this;
	}

	@JsonProperty("miktar")
	@Schema(description = "")
	@Valid
	public BigDecimal getMiktar() {
		return miktar;
	}

	public void setMiktar(BigDecimal miktar) {
		this.miktar = miktar;
	}

	public Kiymet uyeKod(String uyeKod) {
		this.uyeKod = uyeKod;
		return this;
	}

	@JsonProperty("uyeKod")
	@Schema(description = "")
	@Valid
	public String getUyeKod() {
		return uyeKod;
	}

	public void setUyeKod(String uyeKod) {
		this.uyeKod = uyeKod;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}
		Kiymet kiymet = (Kiymet) o;
		return Objects.equals(this.altHesap, kiymet.altHesap)
				&& Objects.equals(this.ekTanim, kiymet.ekTanim)
				&& Objects.equals(this.kiymetKod, kiymet.kiymetKod)
				&& Objects.equals(this.kiymetTuru, kiymet.kiymetTuru)
				&& Objects.equals(this.miktar, kiymet.miktar)
				&& Objects.equals(this.uyeKod, kiymet.uyeKod);
	}

	@Override
	public int hashCode() {
		return Objects.hash(altHesap, ekTanim, kiymetKod, kiymetTuru, miktar, uyeKod);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class Kiymet {\n");

		sb.append("    altHesap: ").append(toIndentedString(altHesap)).append("\n");
		sb.append("    ekTanim: ").append(toIndentedString(ekTanim)).append("\n");
		sb.append("    kiymetKod: ").append(toIndentedString(kiymetKod)).append("\n");
		sb.append("    kiymetTuru: ").append(toIndentedString(kiymetTuru)).append("\n");
		sb.append("    miktar: ").append(toIndentedString(miktar)).append("\n");
		sb.append("    uyeKod: ").append(toIndentedString(uyeKod)).append("\n");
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
