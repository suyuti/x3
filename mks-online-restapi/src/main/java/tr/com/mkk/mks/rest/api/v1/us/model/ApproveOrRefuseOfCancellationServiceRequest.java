
package tr.com.mkk.mks.rest.api.v1.us.model;

import java.util.Objects;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;
import tr.com.mkk.mks.rest.api.v1.model.RequestHeader;

/**
 * ApproveOrRefuseOfCancellationServiceRequest
 */
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2025-05-03T11:02:11.756381971Z[GMT]")
public class ApproveOrRefuseOfCancellationServiceRequest {
	@JsonProperty("requestHeader")
	private RequestHeader requestHeader = null;

	@JsonProperty("lwMemberCode")
	private String lwMemberCode = null;

	@JsonProperty("lwBranchCode")
	private String lwBranchCode = null;

	@JsonProperty("instCode")
	private String instCode = null;

	@JsonProperty("invsAccNo")
	private String invsAccNo = null;

	@JsonProperty("isin")
	private String isin = null;

	@JsonProperty("referenceNo")
	private String referenceNo = null;

	@JsonProperty("processType")
	private String processType = null;

	public ApproveOrRefuseOfCancellationServiceRequest requestHeader(RequestHeader requestHeader) {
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

	public ApproveOrRefuseOfCancellationServiceRequest lwMemberCode(String lwMemberCode) {
		this.lwMemberCode = lwMemberCode;
		return this;
	}

	/**
	 * LD Üye Kodu
	 * 
	 * @return lwMemberCode
	 **/
	@JsonProperty("lwMemberCode")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "LD Üye Kodu")
	@NotNull
	@Pattern(regexp = "^[A-Z0-9]{3,8}$")
	public String getLwMemberCode() {
		return lwMemberCode;
	}

	public void setLwMemberCode(String lwMemberCode) {
		this.lwMemberCode = lwMemberCode;
	}

	public ApproveOrRefuseOfCancellationServiceRequest lwBranchCode(String lwBranchCode) {
		this.lwBranchCode = lwBranchCode;
		return this;
	}

	/**
	 * LD Şube Kodu
	 * 
	 * @return lwBranchCode
	 **/
	@JsonProperty("lwBranchCode")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "LD Şube Kodu")
	@NotNull
	@Pattern(regexp="^[A-Z0-9]{1,15}$")
	public String getLwBranchCode() {
		return lwBranchCode;
	}

	public void setLwBranchCode(String lwBranchCode) {
		this.lwBranchCode = lwBranchCode;
	}

	public ApproveOrRefuseOfCancellationServiceRequest instCode(String instCode) {
		this.instCode = instCode;
		return this;
	}

	/**
	 * Aracı Kurum Kodu
	 * 
	 * @return instCode
	 **/
	@JsonProperty("instCode")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "Aracı Kurum Kodu")
	@Pattern(regexp="^[A-Z0-9]{3,8}$") 
	@NotNull
	public String getInstCode() {
		return instCode;
	}

	public void setInstCode(String instCode) {
		this.instCode = instCode;
	}

	public ApproveOrRefuseOfCancellationServiceRequest invsAccNo(String invsAccNo) {
		this.invsAccNo = invsAccNo;
		return this;
	}

	/**
	 * Aracı Kurum Hesap Numarası
	 * 
	 * @return invsAccNo
	 **/
	@JsonProperty("invsAccNo")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "Aracı Kurum Hesap Numarası")
	@Pattern(regexp = "^[A-Z0-9]{1,15}$")
	@NotNull
	public String getInvsAccNo() {
		return invsAccNo;
	}

	public void setInvsAccNo(String invsAccNo) {
		this.invsAccNo = invsAccNo;
	}

	public ApproveOrRefuseOfCancellationServiceRequest isin(String isin) {
		this.isin = isin;
		return this;
	}

	/**
	 * ISIN
	 * 
	 * @return isin
	 **/
	@JsonProperty("isin")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "ISIN")
	@NotNull
	@Pattern(regexp="^[A-Z0-9]{12}$")
	public String getIsin() {
		return isin;
	}

	public void setIsin(String isin) {
		this.isin = isin;
	}

	public ApproveOrRefuseOfCancellationServiceRequest referenceNo(String referenceNo) {
		this.referenceNo = referenceNo;
		return this;
	}

	/**
	 * İptal işlemine ait Referans Numarası
	 * 
	 * @return referenceNo
	 **/
	@JsonProperty("referenceNo")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "İptal işlemine ait Referans Numarası")
	@NotNull
	@Pattern(regexp = "^[0-9]{1,10}$")
	public String getReferenceNo() {
		return referenceNo;
	}

	public void setReferenceNo(String referenceNo) {
		this.referenceNo = referenceNo;
	}

	public ApproveOrRefuseOfCancellationServiceRequest processType(String processType) {
		this.processType = processType;
		return this;
	}

	/**
	 * İşlem Tipi
	 * 
	 * @return processType
	 **/
	@JsonProperty("processType")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "İşlem Tipi: ON, RO veya OI olmalıdır.")
	@Pattern(regexp = "^(ON|RO|OI)$", message = "Geçersiz İşlem Tipi: ON, RO veya OI olmalıdır.")
	@NotNull
	public String getProcessType() {
		return processType;
	}

	public void setProcessType(String processType) {
		this.processType = processType;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}
		ApproveOrRefuseOfCancellationServiceRequest approveOrRefuseOfCancellationServiceRequest = (ApproveOrRefuseOfCancellationServiceRequest) o;
		return Objects.equals(this.requestHeader, approveOrRefuseOfCancellationServiceRequest.requestHeader)
						&& Objects.equals(this.lwMemberCode, approveOrRefuseOfCancellationServiceRequest.lwMemberCode)
						&& Objects.equals(this.lwBranchCode, approveOrRefuseOfCancellationServiceRequest.lwBranchCode)
						&& Objects.equals(this.instCode, approveOrRefuseOfCancellationServiceRequest.instCode)
						&& Objects.equals(this.invsAccNo, approveOrRefuseOfCancellationServiceRequest.invsAccNo)
						&& Objects.equals(this.isin, approveOrRefuseOfCancellationServiceRequest.isin)
						&& Objects.equals(this.referenceNo, approveOrRefuseOfCancellationServiceRequest.referenceNo)
						&& Objects.equals(this.processType, approveOrRefuseOfCancellationServiceRequest.processType);
	}

	@Override
	public int hashCode() {
		return Objects.hash(requestHeader, lwMemberCode, lwBranchCode, instCode, invsAccNo, isin, referenceNo,
						processType);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class ApproveOrRefuseOfCancellationServiceRequest {\n");

		sb.append("    requestHeader: ").append(toIndentedString(requestHeader)).append("\n");
		sb.append("    lwMemberCode: ").append(toIndentedString(lwMemberCode)).append("\n");
		sb.append("    lwBranchCode: ").append(toIndentedString(lwBranchCode)).append("\n");
		sb.append("    instCode: ").append(toIndentedString(instCode)).append("\n");
		sb.append("    invsAccNo: ").append(toIndentedString(invsAccNo)).append("\n");
		sb.append("    isin: ").append(toIndentedString(isin)).append("\n");
		sb.append("    referenceNo: ").append(toIndentedString(referenceNo)).append("\n");
		sb.append("    processType: ").append(toIndentedString(processType)).append("\n");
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
