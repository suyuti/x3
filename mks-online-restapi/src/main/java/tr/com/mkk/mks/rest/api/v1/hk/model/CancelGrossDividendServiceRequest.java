
package tr.com.mkk.mks.rest.api.v1.hk.model;

import java.util.Objects;
import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;
import tr.com.mkk.mks.rest.api.v1.model.RequestHeader;

/**
 * CancelGrossDividendServiceRequest
 */
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2025-05-03T09:25:26.283448015Z[GMT]")
public class CancelGrossDividendServiceRequest {
	@JsonProperty("requestHeader")
	private RequestHeader requestHeader = null;

	@JsonProperty("instCode")
	private String instCode = null;

	@JsonProperty("referenceNo")
	private String referenceNo = null;

	public CancelGrossDividendServiceRequest requestHeader(RequestHeader requestHeader) {
		this.requestHeader = requestHeader;
		return this;
	}

	/**
	 * Get requestHeader
	 * 
	 * @return requestHeader
	 **/
	@JsonProperty("requestHeader")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	@NotNull
	@Valid
	public RequestHeader getRequestHeader() {
		return requestHeader;
	}

	public void setRequestHeader(RequestHeader requestHeader) {
		this.requestHeader = requestHeader;
	}

	public CancelGrossDividendServiceRequest instCode(String instCode) {
		this.instCode = instCode;
		return this;
	}

	/**
	 * Brüt Temettü talebi iptal edilecek Üye Kodu
	 * 
	 * @return instCode
	 **/
	@JsonProperty("instCode")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "Brüt Temettü talebi iptal edilecek Üye Kodu")
	@NotNull
	@Valid
	@Pattern(regexp = "[A-Z0-9]{3,8}")
	public String getInstCode() {
		return instCode;
	}

	public void setInstCode(String instCode) {
		this.instCode = instCode;
	}

	public CancelGrossDividendServiceRequest referenceNo(String referenceNo) {
		this.referenceNo = referenceNo;
		return this;
	}

	/**
	 * Brüt Temettü Talebi iptal edilecek İşlem Referansı
	 * 
	 * @return referenceNo
	 **/
	@JsonProperty("referenceNo")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "Brüt Temettü Talebi iptal edilecek İşlem Referansı")
	@NotNull
	@Valid
	@Pattern(regexp = "[0-9]{1,10}")
	public String getReferenceNo() {
		return referenceNo;
	}

	public void setReferenceNo(String referenceNo) {
		this.referenceNo = referenceNo;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}
		CancelGrossDividendServiceRequest cancelGrossDividendServiceRequest = (CancelGrossDividendServiceRequest) o;
		return Objects.equals(this.requestHeader, cancelGrossDividendServiceRequest.requestHeader)
						&& Objects.equals(this.instCode, cancelGrossDividendServiceRequest.instCode)
						&& Objects.equals(this.referenceNo, cancelGrossDividendServiceRequest.referenceNo);
	}

	@Override
	public int hashCode() {
		return Objects.hash(requestHeader, instCode, referenceNo);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class CancelGrossDividendServiceRequest {\n");

		sb.append("    requestHeader: ").append(toIndentedString(requestHeader)).append("\n");
		sb.append("    instCode: ").append(toIndentedString(instCode)).append("\n");
		sb.append("    referenceNo: ").append(toIndentedString(referenceNo)).append("\n");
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
