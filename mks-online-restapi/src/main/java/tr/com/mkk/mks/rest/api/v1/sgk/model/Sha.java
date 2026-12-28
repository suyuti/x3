package tr.com.mkk.mks.rest.api.v1.sgk.model;

import java.math.BigDecimal;
import java.util.Objects;

import javax.validation.Valid;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;

public class Sha {

	@JsonProperty("aciklama")
	private String aciklama = null;

	@JsonProperty("shakod")
	private Integer shakod = null;

	@JsonProperty("shasira")
	private Integer shasira = null;

	@JsonProperty("tutar")
	private BigDecimal tutar = null;

	public Sha aciklama(String aciklama) {
		this.aciklama = aciklama;
		return this;
	}

	@JsonProperty("aciklama")
	@Schema(description = "")
	@Valid
	public String getAciklama() {
		return aciklama;
	}

	public void setAciklama(String aciklama) {
		this.aciklama = aciklama;
	}

	public Sha shakod(Integer shakod) {
		this.shakod = shakod;
		return this;
	}

	@JsonProperty("shakod")
	@Schema(description = "")
	@Valid
	public Integer getShakod() {
		return shakod;
	}

	public void setShakod(Integer shakod) {
		this.shakod = shakod;
	}

	public Sha shasira(Integer shasira) {
		this.shasira = shasira;
		return this;
	}

	@JsonProperty("shasira")
	@Schema(description = "")
	@Valid
	public Integer getShasira() {
		return shasira;
	}

	public void setShasira(Integer shasira) {
		this.shasira = shasira;
	}

	public Sha tutar(BigDecimal tutar) {
		this.tutar = tutar;
		return this;
	}

	@JsonProperty("tutar")
	@Schema(description = "")
	@Valid
	public BigDecimal getTutar() {
		return tutar;
	}

	public void setTutar(BigDecimal tutar) {
		this.tutar = tutar;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}
		Sha sha = (Sha) o;
		return Objects.equals(this.aciklama, sha.aciklama)
				&& Objects.equals(this.shakod, sha.shakod)
				&& Objects.equals(this.shasira, sha.shasira)
				&& Objects.equals(this.tutar, sha.tutar);
	}

	@Override
	public int hashCode() {
		return Objects.hash(aciklama, shakod, shasira, tutar);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class Sha {\n");

		sb.append("    aciklama: ").append(toIndentedString(aciklama)).append("\n");
		sb.append("    shakod: ").append(toIndentedString(shakod)).append("\n");
		sb.append("    shasira: ").append(toIndentedString(shasira)).append("\n");
		sb.append("    tutar: ").append(toIndentedString(tutar)).append("\n");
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
