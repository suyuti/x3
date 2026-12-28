package tr.com.mkk.mks.rest.api.v1.sgk.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;
import tr.com.mkk.mks.rest.api.v1.model.ResponseHeader;
import tr.com.mkk.mks.rest.api.v1.model.ResponseType;

public class GuncelSHABilgisiResponse {

	@JsonProperty("responseHeader")
	private ResponseHeader responseHeader = null;

	@JsonProperty("response")
	private ResponseType response = null;

	@JsonProperty("hesapListesi")
	private List<Hesap> hesapListesi = new ArrayList<>();

	public GuncelSHABilgisiResponse responseHeader(ResponseHeader responseHeader) {
		this.responseHeader = responseHeader;
		return this;
	}

	@JsonProperty("responseHeader")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	@NotNull
	@Valid
	public ResponseHeader getResponseHeader() {
		return responseHeader;
	}

	public void setResponseHeader(ResponseHeader responseHeader) {
		this.responseHeader = responseHeader;
	}

	public GuncelSHABilgisiResponse response(ResponseType response) {
		this.response = response;
		return this;
	}

	@JsonProperty("response")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	@NotNull
	@Valid
	public ResponseType getResponse() {
		return response;
	}

	public void setResponse(ResponseType response) {
		this.response = response;
	}

	public GuncelSHABilgisiResponse hesapListesi(List<Hesap> hesapListesi) {
		this.hesapListesi = hesapListesi;
		return this;
	}

	public GuncelSHABilgisiResponse addHesapListItem(Hesap hesapListItem) {
		this.hesapListesi.add(hesapListItem);
		return this;
	}

	@JsonProperty("hesapListesi")
	@Schema(description = "")
	@Valid
	public List<Hesap> getHesapListesi() {
		return hesapListesi;
	}

	public void setHesapListesi(List<Hesap> hesapListesi) {
		this.hesapListesi = hesapListesi;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}
		GuncelSHABilgisiResponse guncelSHABilgisiResponse = (GuncelSHABilgisiResponse) o;
		return Objects.equals(this.responseHeader, guncelSHABilgisiResponse.responseHeader)
				&& Objects.equals(this.response, guncelSHABilgisiResponse.response)
				&& Objects.equals(this.hesapListesi, guncelSHABilgisiResponse.hesapListesi);
	}

	@Override
	public int hashCode() {
		return Objects.hash(responseHeader, response, hesapListesi);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class GuncelSHABilgisiResponse {\n");

		sb.append("    responseHeader: ").append(toIndentedString(responseHeader)).append("\n");
		sb.append("    response: ").append(toIndentedString(response)).append("\n");
		sb.append("    hesapListesi: ").append(toIndentedString(hesapListesi)).append("\n");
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
