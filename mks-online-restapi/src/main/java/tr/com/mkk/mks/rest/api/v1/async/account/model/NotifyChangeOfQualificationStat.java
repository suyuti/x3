package tr.com.mkk.mks.rest.api.v1.async.account.model;

import java.util.Objects;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;
import tr.com.mkk.mks.rest.api.v1.model.ResponseHeader;

/**
 * NotifyChangeOfQualificationStat
 */
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2025-02-11T11:22:14.516148951Z[GMT]")
public class NotifyChangeOfQualificationStat {

	@JsonProperty("responseHeader")
	private ResponseHeader responseHeader = null;

	@JsonProperty("registryNo")
	private String registryNo = null;
	
	@JsonProperty("qualificationStat")
	private String qualificationStat = null;

	public NotifyChangeOfQualificationStat responseHeader(ResponseHeader responseHeader) {
		this.responseHeader = responseHeader;
		return this;
	}
	
	public NotifyChangeOfQualificationStat registryNo(String registryNo) {
		this.registryNo = registryNo;
		return this;
	}
	
	public NotifyChangeOfQualificationStat v(String qualificationStat) {
		this.qualificationStat = qualificationStat;
		return this;
	}

	/**
	 * Get responseHeader
	 * 
	 * @return responseHeader
	 **/
	@JsonProperty("responseHeader")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	@NotNull
	@Valid
	public ResponseHeader getResponseHeader() {
		return responseHeader;
	}

	/**
	 * Get registryNo
	 * 
	 * @return registryNo
	 **/
	@JsonProperty("registryNo")
	@Schema(description = "")
	public String getRegistryNo() {
		return registryNo;
	}
	
	/**
	 * Get qualificationStat
	 * 
	 * @return qualificationStat
	 **/
	@JsonProperty("qualificationStat")
	@Schema(description = "")
	public String getQualificationStat() {
		return qualificationStat;
	}
	
	public void setResponseHeader(ResponseHeader responseHeader) {
		this.responseHeader = responseHeader;
	}

	public void setRegistryNo(String registryNo) {
		this.registryNo = registryNo;
	}
	
	public void setQualificationStat(String qualificationStat) {
		this.qualificationStat = qualificationStat;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}
		NotifyChangeOfQualificationStat notifyChangeOfQualificationStat = (NotifyChangeOfQualificationStat) o;
		return Objects.equals(this.responseHeader, notifyChangeOfQualificationStat.responseHeader)
				&& Objects.equals(this.registryNo, notifyChangeOfQualificationStat.registryNo)
				&& Objects.equals(this.qualificationStat, notifyChangeOfQualificationStat.qualificationStat);
	}

	@Override
	public int hashCode() {
		return Objects.hash(responseHeader, registryNo, qualificationStat);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class NotifyChangeOfQualificationStat {\n");

		sb.append("    responseHeader: ").append(toIndentedString(responseHeader)).append("\n");
		sb.append("    registryNo: ").append(toIndentedString(registryNo)).append("\n");
		sb.append("    qualificationStat: ").append(toIndentedString(qualificationStat)).append("\n");
		sb.append("}");
		return sb.toString();
	}

	/**
	 * Convert the given object to string with each line indented by 4 spaces (except the first line).
	 */
	private String toIndentedString(java.lang.Object o) {
		if (o == null) {
			return "null";
		}
		return o.toString().replace("\n", "\n    ");
	}
}
