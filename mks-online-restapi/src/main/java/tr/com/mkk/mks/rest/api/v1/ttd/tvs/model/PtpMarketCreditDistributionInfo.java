package tr.com.mkk.mks.rest.api.v1.ttd.tvs.model;

import java.util.Objects;

import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.gson.GsonBuilder;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;

@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2023-12-09T09:40:48.082657240Z[GMT]")
public class PtpMarketCreditDistributionInfo {
	
	@JsonProperty("contractNo")
	private String contractNo = null;


	/**
	 * Get contractNo
	 * 
	 * @return contractNo
	 **/
	@JsonProperty("contractNo")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "contract No", example = "23712391")
	@NotNull
	@Pattern(regexp = "[a-zA-Z0-9]{1,20}", message = "contractNo validation failed !!")
	public String getContractNo() {
		return contractNo;
	}

	public void setContractNo(String contractNo) {
		this.contractNo = contractNo;
	}
	
	public PtpMarketCreditDistributionInfo contractNo(String contractNo) {
		this.contractNo = contractNo;
		return this;
	}
	
	

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) 
			return true;

		if (o == null || !Objects.equals(getClass(), o.getClass()))
			return false;

		PtpMarketCreditDistributionInfo secInfo = (PtpMarketCreditDistributionInfo) o;
		return   Objects.equals(this.contractNo	, secInfo.contractNo);
		        
	}

	@Override
	public int hashCode() {
		return Objects.hash(contractNo);
	}

	@Override
	public String toString() {
		return String.format("class %s:%n%s", this.getClass().getSimpleName(), new GsonBuilder().setPrettyPrinting().create().toJson(this));
	}
	
}