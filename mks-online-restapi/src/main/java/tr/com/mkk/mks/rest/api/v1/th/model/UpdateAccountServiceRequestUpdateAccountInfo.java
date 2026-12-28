package tr.com.mkk.mks.rest.api.v1.th.model;

import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;

import javax.validation.Valid;
import javax.validation.constraints.*;

/**
 * UpdateAccountServiceRequestUpdateAccountInfo
 */
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2025-04-27T05:09:53.215870636Z[GMT]")
public class UpdateAccountServiceRequestUpdateAccountInfo {
	
	@JsonProperty("instCode")
	private String instCode = null;

	@JsonProperty("invsAccNo")
	private String invsAccNo = null;

	@JsonProperty("processStatus")
	private String processStatus = null;

	@JsonProperty("iban")
	private String iban = null;

	@JsonProperty("accountJointType")
	private String accountJointType = null;

	@JsonProperty("invsBlockage")
	private String invsBlockage = null;

	@JsonProperty("derivative")
	private String derivative = null;

	@JsonProperty("ncm")
	private String ncm = null;

	public UpdateAccountServiceRequestUpdateAccountInfo instCode(String instCode) {
		this.instCode = instCode;
		return this;
	}
	
	public UpdateAccountServiceRequestUpdateAccountInfo invsAccNo(String invsAccNo) {
		this.invsAccNo = invsAccNo;
		return this;
	}
	
	public UpdateAccountServiceRequestUpdateAccountInfo processStatus(String processStatus) {
		this.processStatus = processStatus;
		return this;
	}
	
	public UpdateAccountServiceRequestUpdateAccountInfo iban(String iban) {
		this.iban = iban;
		return this;
	}
	
	public UpdateAccountServiceRequestUpdateAccountInfo accountJointType(String accountJointType) {
		this.accountJointType = accountJointType;
		return this;
	}
	
	public UpdateAccountServiceRequestUpdateAccountInfo invsBlockage(String invsBlockage) {
		this.invsBlockage = invsBlockage;
		return this;
	}
	
	public UpdateAccountServiceRequestUpdateAccountInfo derivative(String derivative) {
		this.derivative = derivative;
		return this;
	}
	
	public UpdateAccountServiceRequestUpdateAccountInfo ncm(String ncm) {
		this.ncm = ncm;
		return this;
	}
	
	/**
	 * Güncellenmek istenen hesabın bulunduğu Üye Kodu
	 * 
	 * @return instCode
	 **/
	@JsonProperty("instCode")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "Güncellenmek istenen hesabın bulunduğu Üye Kodu")
	@NotNull
	@Pattern(regexp = "[A-Z0-9]{3,8}")
	@Valid
	public String getInstCode() {
		return instCode;
	}
	
	/**
	 * Güncellenmek istenen Hesap Numarası
	 * 
	 * @return invsAccNo
	 **/
	@JsonProperty("invsAccNo")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "Güncellenmek istenen Hesap Numarası")
	@NotNull
	@Pattern(regexp = "[A-Z0-9]{1,15}")
	@Valid
	public String getInvsAccNo() {
		return invsAccNo;
	}
	
	/**
	 * Hesap İşlem Durumu
	 * 
	 * @return processStatus
	 **/
	@JsonProperty("processStatus")
	@Schema(description = "Hesap İşlem Durumu")
	@Pattern(regexp = "^[SAP]$")
	@Valid
	public String getProcessStatus() {
		return processStatus;
	}
	
	/**
	 * İBAN
	 * 
	 * @return iban
	 **/
	@JsonProperty("iban")
	@Schema(description = "IBAN")
	@Pattern(regexp = "[A-Z0-9]{1,26}")
	@Valid
	public String getIban() {
		return iban;
	}
	
	/**
	 * Hesap Türü
	 * 
	 * @return accountJointType
	 **/
	@JsonProperty("accountJointType")
	@Schema(description = "Hesap Türü")
	@Pattern(regexp = "^[IJ]$")
	@Valid
	public String getAccountJointType() {
		return accountJointType;
	}
	
	/**
	 * Yatırımcı Blokajı
	 * 
	 * @return invsBlockage
	 **/
	@JsonProperty("invsBlockage")
	@Schema(description = "Yatırımcı Blokajı ")
	@Pattern(regexp = "^[YN]$")
	@Valid
	public String getInvsBlockage() {
		return invsBlockage;
	}
	
	/**
	 * Türev
	 * 
	 * @return derivative
	 **/
	@JsonProperty("derivative")
	@Schema(description = "Türev")
	@Pattern(regexp = "^[YNKTHOPRLMVFGA]$")
	@Valid
	public String getDerivative() {
		return derivative;
	}
	
	/**
	 * Hesabın bağlı olduğu NCM üye kodu
	 * 
	 * @return ncm
	 **/
	@JsonProperty("ncm")
	@Schema(description = "Hesabın bağlı olduğu  NCM üye kodu ")
	@Pattern(regexp = "[A-Z0-9]{0,8}")
	@Valid
	public String getNcm() {
		return ncm;
	}

	public void setInstCode(String instCode) {
		this.instCode = instCode;
	}

	public void setInvsAccNo(String invsAccNo) {
		this.invsAccNo = invsAccNo;
	}

	public void setProcessStatus(String processStatus) {
		this.processStatus = processStatus;
	}

	public void setIban(String iban) {
		this.iban = iban;
	}

	public void setAccountJointType(String accountJointType) {
		this.accountJointType = accountJointType;
	}

	public void setInvsBlockage(String invsBlockage) {
		this.invsBlockage = invsBlockage;
	}

	public void setDerivative(String derivative) {
		this.derivative = derivative;
	}

	public void setNcm(String ncm) {
		this.ncm = ncm;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}
		UpdateAccountServiceRequestUpdateAccountInfo updateAccountServiceRequestUpdateAccountInfo = (UpdateAccountServiceRequestUpdateAccountInfo) o;
		return Objects.equals(this.instCode, updateAccountServiceRequestUpdateAccountInfo.instCode)
				&& Objects.equals(this.invsAccNo, updateAccountServiceRequestUpdateAccountInfo.invsAccNo)
				&& Objects.equals(this.processStatus, updateAccountServiceRequestUpdateAccountInfo.processStatus)
				&& Objects.equals(this.iban, updateAccountServiceRequestUpdateAccountInfo.iban)
				&& Objects.equals(this.accountJointType, updateAccountServiceRequestUpdateAccountInfo.accountJointType)
				&& Objects.equals(this.invsBlockage, updateAccountServiceRequestUpdateAccountInfo.invsBlockage)
				&& Objects.equals(this.derivative, updateAccountServiceRequestUpdateAccountInfo.derivative)
				&& Objects.equals(this.ncm, updateAccountServiceRequestUpdateAccountInfo.ncm);
	}

	@Override
	public int hashCode() {
		return Objects.hash(instCode, invsAccNo, processStatus, iban, accountJointType, invsBlockage, derivative, ncm);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class UpdateAccountServiceRequestUpdateAccountInfo {\n");

		sb.append("    instCode: ").append(toIndentedString(instCode)).append("\n");
		sb.append("    invsAccNo: ").append(toIndentedString(invsAccNo)).append("\n");
		sb.append("    processStatus: ").append(toIndentedString(processStatus)).append("\n");
		sb.append("    iban: ").append(toIndentedString(iban)).append("\n");
		sb.append("    accountJointType: ").append(toIndentedString(accountJointType)).append("\n");
		sb.append("    invsBlockage: ").append(toIndentedString(invsBlockage)).append("\n");
		sb.append("    derivative: ").append(toIndentedString(derivative)).append("\n");
		sb.append("    ncm: ").append(toIndentedString(ncm)).append("\n");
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
