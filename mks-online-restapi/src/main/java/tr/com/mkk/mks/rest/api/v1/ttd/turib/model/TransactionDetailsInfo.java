package tr.com.mkk.mks.rest.api.v1.ttd.turib.model;

import java.util.Objects;

import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;

/**
 * TransactionDetailsInfo
 */
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2025-08-12T16:24:06.771947934Z[GMT]")
public class TransactionDetailsInfo {
	@JsonProperty("isin")
	private String isin = null;

	@JsonProperty("plcDetail")
	private String plcDetail = null;

	@JsonProperty("lwMemberCode")
	private String lwMemberCode = null;

	@JsonProperty("valueDate")
	private String valueDate = null;

	public TransactionDetailsInfo isin(String isin) {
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

	public TransactionDetailsInfo plcDetail(String plcDetail) {
		this.plcDetail = plcDetail;
		return this;
	}

	/**
	 * Rehin Detayı (alt hesap kodu RHNV ya da RHNA ise)
	 * 
	 * @return plcDetail
	 **/
	@JsonProperty("plcDetail")
	@Schema(description = "Rehin Detayı (alt hesap kodu RHNV ya da RHNA ise)")
	@Pattern(regexp = "^[GSC]{1}$")
	public String getPlcDetail() {
		return plcDetail;
	}

	public void setPlcDetail(String plcDetail) {
		this.plcDetail = plcDetail;
	}

	public TransactionDetailsInfo lwMemberCode(String lwMemberCode) {
		this.lwMemberCode = lwMemberCode;
		return this;
	}

	/**
	 * LD Üye Kodu (Lisanlı Depo Kodu)
	 * 
	 * @return lwMemberCode
	 **/
	@JsonProperty("lwMemberCode")
	@Schema(description = "LD Üye Kodu (Lisanlı Depo Kodu)")
	@Pattern(regexp = "^[A-Z0-9]{3,8}$")
	public String getLwMemberCode() {
		return lwMemberCode;
	}

	public void setLwMemberCode(String lwMemberCode) {
		this.lwMemberCode = lwMemberCode;
	}

	public TransactionDetailsInfo valueDate(String valueDate) {
		this.valueDate = valueDate;
		return this;
	}

	/**
	 * Transfer Tarihi (YYYYMMDD)
	 * 
	 * @return valueDate
	 **/
	@JsonProperty("valueDate")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "Transfer Tarihi (YYYYMMDD)")
	@NotNull
	@Pattern(regexp = "^[0-9]{8}$")
	public String getValueDate() {
		return valueDate;
	}

	public void setValueDate(String valueDate) {
		this.valueDate = valueDate;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}
		TransactionDetailsInfo transactionDetailsInfo = (TransactionDetailsInfo) o;
		return Objects.equals(this.isin, transactionDetailsInfo.isin)
						&& Objects.equals(this.plcDetail, transactionDetailsInfo.plcDetail)
						&& Objects.equals(this.lwMemberCode, transactionDetailsInfo.lwMemberCode)
						&& Objects.equals(this.valueDate, transactionDetailsInfo.valueDate);
	}

	@Override
	public int hashCode() {
		return Objects.hash(isin, plcDetail, lwMemberCode, valueDate);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class TransactionDetailsInfo {\n");

		sb.append("    isin: ").append(toIndentedString(isin)).append("\n");
		sb.append("    plcDetail: ").append(toIndentedString(plcDetail)).append("\n");
		sb.append("    lwMemberCode: ").append(toIndentedString(lwMemberCode)).append("\n");
		sb.append("    valueDate: ").append(toIndentedString(valueDate)).append("\n");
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
