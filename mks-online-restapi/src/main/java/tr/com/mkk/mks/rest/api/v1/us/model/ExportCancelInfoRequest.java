package tr.com.mkk.mks.rest.api.v1.us.model;

import java.util.Objects;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;
import tr.com.mkk.mks.rest.api.v1.model.RequestHeader;

/**
 * @author fcephe
 * ExportCancelInfoRequest
 */
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2024-11-19T17:16:23.577672333Z[GMT]")
public class ExportCancelInfoRequest {
	
	@JsonProperty("requestHeader")
	private RequestHeader requestHeader = null;
	
	@JsonProperty("referenceNo")
	private String referenceNo = null;
	
	@JsonProperty("queryMemberType")
	private String queryMemberType = null;
	
	@JsonProperty("ldMemberCode")
	private String ldMemberCode = null;
	
	@JsonProperty("bhMemberCode")
	private String bhMemberCode = null;
	
	/**
	 * 
	 * @param requestHeader
	 * @return
	 */
	public ExportCancelInfoRequest requestHeader(RequestHeader requestHeader) {
		this.requestHeader = requestHeader;
		return this;
	}
	
	/**
	 * 
	 * @param referenceNo
	 * @return
	 */
	public ExportCancelInfoRequest referenceNo(String referenceNo) {
		this.referenceNo = referenceNo;
		return this;
	}
	
	/**
	 * 
	 * @param queryMemberType
	 * @return
	 */
	public ExportCancelInfoRequest queryMemberType(String queryMemberType) {
		this.queryMemberType = queryMemberType;
		return this;
	}
	
	/**
	 * 
	 * @param ldMemberCode
	 * @return
	 */
	public ExportCancelInfoRequest ldMemberCode(String ldMemberCode) {
		this.ldMemberCode = ldMemberCode;
		return this;
	}
	
	/**
	 * 
	 * @param bhMemberCode
	 * @return
	 */
	public ExportCancelInfoRequest bhMemberCode(String bhMemberCode) {
		this.bhMemberCode = bhMemberCode;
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

	/**
	 * 
	 * @param requestHeader
	 */
	public void setRequestHeader(RequestHeader requestHeader) {
		this.requestHeader = requestHeader;
	}

	/**
	 * ELÜS İptal Referans Numarası
	 * 
	 * @return referenceNo
	 **/
	@JsonProperty("referenceNo")
	@Schema(example = "30000", requiredMode = RequiredMode.REQUIRED, description = "ELÜS İptal Referans Numarası")
	@NotNull
	@Pattern(regexp = "^[A-Za-z0-9]{1,10}$")
	@Size(min = 1, max = 10)
	public String getReferenceNo() {
		return referenceNo;
	}

	/**
	 * 
	 * @param referenceNo
	 */
	public void setReferenceNo(String referenceNo) {
		this.referenceNo = referenceNo;
	}

	/**
	 * Sorgulama yapan üye tipi bilgisidir.
	 * 
	 * @return queryMemberType
	 **/
	@JsonProperty("queryMemberType")
	@Schema(example = "B", requiredMode = RequiredMode.REQUIRED, description = "Sorgulama yapan üye tipi bilgisidir.")
	@NotNull
	@Pattern(regexp = "^[LB]$")
	@Size(min = 1, max = 1)
	public String getQueryMemberType() {
		return queryMemberType;
	}

	/**
	 * 
	 * @param queryMemberType
	 */
	public void setQueryMemberType(String queryMemberType) {
		this.queryMemberType = queryMemberType;
	}

	/**
	 * ReferenceNo’ya ait Lisanslı Depo kurum kodu bilgisidir.
	 * 
	 * @return ldMemberCode
	 **/
	@JsonProperty("ldMemberCode")
	@Schema(example = "TRASLDS", description = "ReferenceNo’ya ait Lisanslı Depo kurum kodu bilgisidir.")
	@Pattern(regexp = "^[A-Z0-9]{3,8}$")
	@Size(min = 3, max = 8)
	public String getLdMemberCode() {
		return ldMemberCode;
	}

	/**
	 * 
	 * @param ldMemberCode
	 */
	public void setLdMemberCode(String ldMemberCode) {
		this.ldMemberCode = ldMemberCode;
	}

	/**
	 * ReferenceNo’ya ait Aracı Kurum kodu bilgisidir.
	 * 
	 * @return bhMemberCode
	 **/
	@JsonProperty("bhMemberCode")
	@Schema(example = "TRASLDS", description = "ReferenceNo’ya ait Aracı Kurum kodu bilgisidir.")
	@Pattern(regexp = "^[A-Z0-9]{3,8}$")
	@Size(min = 3, max = 8)
	public String getBhMemberCode() {
		return bhMemberCode;
	}

	/**
	 * 
	 * @param bhMemberCode
	 */
	public void setBhMemberCode(String bhMemberCode) {
		this.bhMemberCode = bhMemberCode;
	}

	@Override
	public int hashCode() {
		return Objects.hash(bhMemberCode, ldMemberCode, queryMemberType, referenceNo, requestHeader);
	}

	@Override
	public boolean equals(Object obj) {
		if (Objects.equals(this, obj)) {
			return true;
		}
		if (obj == null || !Objects.equals(getClass(), obj.getClass())) {
			return false;
		}
		ExportCancelInfoRequest exportCancelInfoRequest = (ExportCancelInfoRequest) obj;
		return Objects.equals(this.requestHeader, exportCancelInfoRequest.requestHeader)
						&& Objects.equals(this.referenceNo, exportCancelInfoRequest.referenceNo)
						&& Objects.equals(this.queryMemberType, exportCancelInfoRequest.queryMemberType)
						&& Objects.equals(this.ldMemberCode, exportCancelInfoRequest.ldMemberCode)
						&& Objects.equals(this.bhMemberCode, exportCancelInfoRequest.bhMemberCode);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class ExportCancelInfoRequest {\n");

		sb.append("    requestHeader: ").append(toIndentedString(requestHeader)).append("\n");
		sb.append("    referenceNo: ").append(toIndentedString(referenceNo)).append("\n");
		sb.append("    queryMemberType: ").append(toIndentedString(queryMemberType)).append("\n");
		sb.append("    ldMemberCode: ").append(toIndentedString(ldMemberCode)).append("\n");
		sb.append("    bhMemberCode: ").append(toIndentedString(bhMemberCode)).append("\n");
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
