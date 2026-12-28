package tr.com.mkk.mks.rest.api.v1.sgk.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import javax.validation.Valid;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;

public class ShaBilgileri {

	@JsonProperty("sha")
	private List<Sha> sha = new ArrayList<>();

	public ShaBilgileri sha(List<Sha> sha) {
		this.sha = sha;
		return this;
	}

	public ShaBilgileri addShaItem(Sha shaItem) {
		this.sha.add(shaItem);
		return this;
	}

	@JsonProperty("sha")
	@Schema(description = "")
	@Valid
	public List<Sha> getSha() {
		return sha;
	}

	public void setSha(List<Sha> sha) {
		this.sha = sha;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}
		ShaBilgileri shaBilgileri = (ShaBilgileri) o;
		return Objects.equals(this.sha, shaBilgileri.sha);
	}

	@Override
	public int hashCode() {
		return Objects.hash(sha);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class ShaBilgileri {\n");

		sb.append("    sha: ").append(toIndentedString(sha)).append("\n");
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
