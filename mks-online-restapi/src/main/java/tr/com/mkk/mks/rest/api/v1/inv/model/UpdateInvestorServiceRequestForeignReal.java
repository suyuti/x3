
/**
 * @author skilic
 * @since 2025-05-25
 */
package tr.com.mkk.mks.rest.api.v1.inv.model;

import java.util.Objects;

import javax.validation.Valid;
import javax.validation.constraints.Pattern;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * UpdateInvestorServiceRequestForeignReal
 */
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2025-05-03T03:18:19.138982689Z[GMT]")
public class UpdateInvestorServiceRequestForeignReal {
	
	@JsonProperty("taxpayerType")
	private String taxpayerType = null;

	@JsonProperty("mernisQuery")
	private String mernisQuery = null;
	
	@JsonProperty("birthDate")
	private String birthDate = null;

	@JsonProperty("foreignRealInfo")
	private UpdateInvestorServiceRequestForeignRealForeignRealInfo foreignRealInfo = null;

	public UpdateInvestorServiceRequestForeignReal taxpayerType(String taxpayerType) {
		this.taxpayerType = taxpayerType;
		return this;
	}
	
	public UpdateInvestorServiceRequestForeignReal mernisQuery(String mernisQuery) {
		this.mernisQuery = mernisQuery;
		return this;
	}
	
	public UpdateInvestorServiceRequestForeignReal birthDate(String birthDate) {
		this.birthDate = birthDate;
		return this;
	}

	public UpdateInvestorServiceRequestForeignReal foreignRealInfo(
			UpdateInvestorServiceRequestForeignRealForeignRealInfo foreignRealInfo) {
		this.foreignRealInfo = foreignRealInfo;
		return this;
	}

	/**
	 * Vergi Mükellef Türü (L)imited&#x3D;Dar, (U)nlimited&#x3D;Tam
	 * 
	 * @return taxpayerType
	 **/
	@JsonProperty("taxpayerType")
	@Schema(description = "Vergi Mükellef Türü (L)imited=Dar, (U)nlimited=Tam")
	@Pattern(regexp = "^[LU]?$")
	@Valid
	public String getTaxpayerType() {
		return taxpayerType;
	}
	
	/**
	 * Yerli/ Yabancı Gerçek yatırımcılar için, Mernis bilgilerinde değişiklik olması durumunda gönderilir.
	 * 
	 * @return mernisQuery
	 **/
	@JsonProperty("mernisQuery")
	@Schema(description = "Yerli/ Yabancı Gerçek yatırımcılar için, Mernis bilgilerinde değişiklik olması durumunda gönderilir.")
	@Pattern(regexp = "[Y]")
	@Valid
	public String getMernisQuery() {
		return mernisQuery;
	}
	
	/**
	 * @return birthDate
	 **/
	@JsonProperty("birthDate")
	@Schema(description = "Yatırımcının Doğum Tarihi")
	@Pattern(regexp = "(19([0-9]{2})|2([0-9]{3}))(0[1-9]|1[0-2])(0[1-9]|[1,2][0-9]|3[0-1])")
	@Valid
	public String getBirthDate() {
		return birthDate;
	}
	
	/**
	 * Get foreignRealInfo
	 * 
	 * @return foreignRealInfo
	 **/
	@JsonProperty("foreignRealInfo")
	@Schema(description = "")
	@Valid
	public UpdateInvestorServiceRequestForeignRealForeignRealInfo getForeignRealInfo() {
		return foreignRealInfo;
	}

	public void setTaxpayerType(String taxpayerType) {
		this.taxpayerType = taxpayerType;
	}

	public void setMernisQuery(String mernisQuery) {
		this.mernisQuery = mernisQuery;
	}
	
	public void setBirthDate(String birthDate) {
		this.birthDate = birthDate;
	}

	public void setForeignRealInfo(UpdateInvestorServiceRequestForeignRealForeignRealInfo foreignRealInfo) {
		this.foreignRealInfo = foreignRealInfo;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}
		UpdateInvestorServiceRequestForeignReal updateInvestorServiceRequestForeignReal = (UpdateInvestorServiceRequestForeignReal) o;
		return Objects.equals(this.taxpayerType, updateInvestorServiceRequestForeignReal.taxpayerType)
				&& Objects.equals(this.mernisQuery, updateInvestorServiceRequestForeignReal.mernisQuery)
				&& Objects.equals(this.birthDate, updateInvestorServiceRequestForeignReal.birthDate)
				&& Objects.equals(this.foreignRealInfo, updateInvestorServiceRequestForeignReal.foreignRealInfo);
	}

	@Override
	public int hashCode() {
		return Objects.hash(taxpayerType, mernisQuery, birthDate, foreignRealInfo);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class UpdateInvestorServiceRequestForeignReal {\n");

		sb.append("    taxpayerType: ").append(toIndentedString(taxpayerType)).append("\n");
		sb.append("    mernisQuery: ").append(toIndentedString(mernisQuery)).append("\n");
		sb.append("    birthDate: ").append(toIndentedString(birthDate)).append("\n");
		sb.append("    foreignRealInfo: ").append(toIndentedString(foreignRealInfo)).append("\n");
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
