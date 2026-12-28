package tr.com.mkk.mks.rest.api.v1.ttd.turib.model;

import java.util.Objects;

import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;

/**
 * TevNewBlockageInfo
 */
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2025-08-20T11:27:13.509270345Z[GMT]")
public class TevNewBlockageInfo {
	@JsonProperty("orderId")
	private String orderId = null;

	@JsonProperty("mbrCode")
	private String mbrCode = null;

	@JsonProperty("accNo")
	private String accNo = null;

	@JsonProperty("isin")
	private String isin = null;

	@JsonProperty("addDef")
	private String addDef = null;

	@JsonProperty("amount")
	private String amount = null;

	public TevNewBlockageInfo orderId(String orderId) {
		this.orderId = orderId;
		return this;
	}

	/**
	 * İşlem Numarası (Unique id)
	 * 
	 * @return orderId
	 **/
	@JsonProperty("orderId")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "İşlem Numarası (Unique id)")
	@NotNull
	@Pattern(regexp = "^[0-9]{1,50}$")
	public String getOrderId() {
		return orderId;
	}

	public void setOrderId(String orderId) {
		this.orderId = orderId;
	}

	public TevNewBlockageInfo mbrCode(String mbrCode) {
		this.mbrCode = mbrCode;
		return this;
	}

	/**
	 * Üye Kodu
	 * 
	 * @return mbrCode
	 **/
	@JsonProperty("mbrCode")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "Üye Kodu")
	@NotNull
	@Pattern(regexp = "^[A-Z0-9]{3,8}$")
	public String getMbrCode() {
		return mbrCode;
	}

	public void setMbrCode(String mbrCode) {
		this.mbrCode = mbrCode;
	}

	public TevNewBlockageInfo accNo(String accNo) {
		this.accNo = accNo;
		return this;
	}

	/**
	 * Hesap No
	 * 
	 * @return accNo
	 **/
	@JsonProperty("accNo")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "Hesap No")
	@NotNull
	@Pattern(regexp = "^[A-Z0-9]{1,15}$")
	public String getAccNo() {
		return accNo;
	}

	public void setAccNo(String accNo) {
		this.accNo = accNo;
	}

	public TevNewBlockageInfo isin(String isin) {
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
	@Pattern(regexp = "^[A-Z0-9]{12}$")
	public String getIsin() {
		return isin;
	}

	public void setIsin(String isin) {
		this.isin = isin;
	}

	public TevNewBlockageInfo addDef(String addDef) {
		this.addDef = addDef;
		return this;
	}

	/**
	 * Ek Tanım
	 * 
	 * @return addDef
	 **/
	@JsonProperty("addDef")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "Ek Tanım")
	@NotNull
	@Pattern(regexp = "^[a-zA-Z0-9]{1,9}$")
	public String getAddDef() {
		return addDef;
	}

	public void setAddDef(String addDef) {
		this.addDef = addDef;
	}

	public TevNewBlockageInfo amount(String amount) {
		this.amount = amount;
		return this;
	}

	/**
	 * Adet
	 * 
	 * @return amount
	 **/
	@JsonProperty("amount")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "Adet")
	@NotNull
	@Pattern(regexp = "[0-9]{1,17}([.][0-9]{1,3})?")
	public String getAmount() {
		return amount;
	}

	public void setAmount(String amount) {
		this.amount = amount;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}
		TevNewBlockageInfo tevNewBlockageInfo = (TevNewBlockageInfo) o;
		return Objects.equals(this.orderId, tevNewBlockageInfo.orderId)
						&& Objects.equals(this.mbrCode, tevNewBlockageInfo.mbrCode)
						&& Objects.equals(this.accNo, tevNewBlockageInfo.accNo)
						&& Objects.equals(this.isin, tevNewBlockageInfo.isin)
						&& Objects.equals(this.addDef, tevNewBlockageInfo.addDef)
						&& Objects.equals(this.amount, tevNewBlockageInfo.amount);
	}

	@Override
	public int hashCode() {
		return Objects.hash(orderId, mbrCode, accNo, isin, addDef, amount);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class TevNewBlockageInfo {\n");

		sb.append("    orderId: ").append(toIndentedString(orderId)).append("\n");
		sb.append("    mbrCode: ").append(toIndentedString(mbrCode)).append("\n");
		sb.append("    accNo: ").append(toIndentedString(accNo)).append("\n");
		sb.append("    isin: ").append(toIndentedString(isin)).append("\n");
		sb.append("    addDef: ").append(toIndentedString(addDef)).append("\n");
		sb.append("    amount: ").append(toIndentedString(amount)).append("\n");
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
