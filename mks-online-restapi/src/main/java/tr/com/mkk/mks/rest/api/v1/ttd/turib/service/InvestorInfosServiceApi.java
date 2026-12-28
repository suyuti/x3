package tr.com.mkk.mks.rest.api.v1.ttd.turib.service;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACCOUNT_NUMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_UYE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_HESAP_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SICIL_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AD;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SOYAD;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_UNVAN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISTIRAK_ORANI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TCKN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_VKN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_UYRUK;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KIMLIK_TIPI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADRES1;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADRES2;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADRES3;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BOLGE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ILCE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_POSTA_KODU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ILCE_KODU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IL_KODU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ULKE_KODU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TELEFON;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DERIVATIVE_TVP;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DOGUM_TARIHI;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import javax.ws.rs.Consumes;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

import com.google.gson.Gson;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;
import tr.com.mkk.mks.rest.api.util.ApiType;
import tr.com.mkk.mks.rest.api.util.ApiUtil;
import tr.com.mkk.mks.rest.api.v1.model.GenericError;
import tr.com.mkk.mks.rest.api.v1.model.MkkFaultResponse;
import tr.com.mkk.mks.rest.api.v1.model.ResponseHeader;
import tr.com.mkk.mks.rest.api.v1.ttd.turib.model.InvestorInfos;
import tr.com.mkk.mks.rest.api.v1.ttd.turib.model.InvestorInfosRequest;
import tr.com.mkk.mks.rest.api.v1.ttd.turib.model.InvestorInfosResponse;

@Path("ttd/turib")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2023-10-12T10:49:32.331140095Z[GMT]")
public class InvestorInfosServiceApi implements KSPConstants {

	@POST
	@Path("/investorInfos")
	@Consumes({ "application/json" })
	@Produces({ "application/json" })
	@Operation(summary = "InvestorInfosServiceApi", description = "Turib Yatırımcı Bilgileri Sorgulama", tags = { "TTD" })
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "Successfully retrieved the response", content = @Content(mediaType = "application/json", schema = @Schema(implementation = InvestorInfosResponse.class))),
	        @ApiResponse(responseCode = "400", description = "Bad Request", content = @Content(mediaType = "application/json", schema = @Schema(implementation = GenericError.class))),
	        @ApiResponse(responseCode = "500", description = "Internal Server Error", content = @Content(mediaType = "application/json", schema = @Schema(implementation = MkkFaultResponse.class))) })
	public @Valid @NotNull Response investorInfosResponse(@Valid @NotNull @Parameter(in = ParameterIn.DEFAULT, description = "", required = true) InvestorInfosRequest request) {

		Response response = null;
		ResponseHeader responseHeader = new ResponseHeader();
		InvestorInfosResponse investorInfosResponse = new InvestorInfosResponse();

		try {
			String requestMessage = new Gson().toJson(request);
			SP messageSP = ApiUtil.createMessage(request.getRequestHeader(), responseHeader, requestMessage, ApiType.INVESTOR_INFOS_SERVICE_API);
			
			SP serviceSP = new SP(messageSP);
			serviceSP.setServiceName(MksServiceEnum.TURIB_MBR_CODES_FOR_INVESTORINFOS);
			serviceSP.put(PARAM_KEY_MEMBER_CODE, request.getMemberCode());
			serviceSP.put(PARAM_KEY_ACCOUNT_NUMBER, request.getAccountNumber());
			if(request.getDerivativeTvp() != null)
				serviceSP.put(PARAM_KEY_DERIVATIVE_TVP, request.getDerivativeTvp());
			SP spOut = ServiceExecuter.executeOIInNewTx(serviceSP);

			investorInfosResponse.setResponseHeader(responseHeader);
			investorInfosResponse.setResponse(ApiUtil.getResponseType(null));
			
			List<InvestorInfos> investorInfosList = new ArrayList<>();
			
			for (int i = 0; i < spOut.getSize(PARAM_KEY_LIST); i++) {
			
				InvestorInfos investorInfos = new InvestorInfos();
				 
				investorInfos.setMemberCode         (spOut.getAsString(PARAM_KEY_LIST, i, PARAM_KEY_UYE));
				investorInfos.setAccountNumber      (spOut.getAsString(PARAM_KEY_LIST, i, PARAM_KEY_HESAP_NO));
				investorInfos.setRegistryNumber     (spOut.getAsString(PARAM_KEY_LIST, i, PARAM_KEY_SICIL_NO));
				investorInfos.setName               (spOut.getAsString(PARAM_KEY_LIST, i, PARAM_KEY_AD));
				investorInfos.setSurname            (spOut.getAsString(PARAM_KEY_LIST, i, PARAM_KEY_SOYAD));
				investorInfos.setTitle              (spOut.getAsString(PARAM_KEY_LIST, i, PARAM_KEY_UNVAN));
				investorInfos.setPartnershipRatio   (new BigDecimal(spOut.getAsString(PARAM_KEY_LIST, i, PARAM_KEY_ISTIRAK_ORANI)));
				investorInfos.setIdentityNumber     (spOut.getAsString(PARAM_KEY_LIST, i, PARAM_KEY_TCKN));
				investorInfos.setTaxIdentityNumber  (spOut.getAsString(PARAM_KEY_LIST, i, PARAM_KEY_VKN));
				investorInfos.setBirthDate          (spOut.getAsString(PARAM_KEY_LIST, i, PARAM_KEY_DOGUM_TARIHI));
				investorInfos.setNationality        (spOut.getAsString(PARAM_KEY_LIST, i, PARAM_KEY_UYRUK));
				investorInfos.setIdType             (spOut.getAsString(PARAM_KEY_LIST, i, PARAM_KEY_KIMLIK_TIPI));
				investorInfos.setAddress1           (spOut.getAsString(PARAM_KEY_LIST, i, PARAM_KEY_ADRES1));
				investorInfos.setAddress2           (spOut.getAsString(PARAM_KEY_LIST, i, PARAM_KEY_ADRES2));
				investorInfos.setAddress3           (spOut.getAsString(PARAM_KEY_LIST, i, PARAM_KEY_ADRES3));
				investorInfos.setWard               (spOut.getAsString(PARAM_KEY_LIST, i, PARAM_KEY_BOLGE));
				investorInfos.setDistrict           (spOut.getAsString(PARAM_KEY_LIST, i, PARAM_KEY_ILCE));
				investorInfos.setPostalCode         (spOut.getAsString(PARAM_KEY_LIST, i, PARAM_KEY_POSTA_KODU));
				investorInfos.setTownshipCode       (spOut.getAsString(PARAM_KEY_LIST, i, PARAM_KEY_ILCE_KODU));
				investorInfos.setCityCode           (spOut.getAsString(PARAM_KEY_LIST, i, PARAM_KEY_IL_KODU));
				investorInfos.setCountryCode        (spOut.getAsString(PARAM_KEY_LIST, i, PARAM_KEY_ULKE_KODU));
				investorInfos.setPhoneNumber        (spOut.getAsString(PARAM_KEY_LIST, i, PARAM_KEY_TELEFON));
				
				investorInfosList.add(investorInfos);
			}

			investorInfosResponse.setInvestorInfosList(investorInfosList);

			response = Response.ok().entity(investorInfosResponse).build();
		}
		catch (KSPException e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			investorInfosResponse.setResponseHeader(responseHeader);
			investorInfosResponse.setResponse(ApiUtil.getResponseType(e));
			investorInfosResponse.setInvestorInfosList(new ArrayList<>());
			response = Response.ok().entity(investorInfosResponse).build();
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			MkkFaultResponse fault = ApiUtil.getMkkFaultResponse(responseHeader, e);
			response = Response.serverError().entity(fault).build();
		}
		finally {
			ApiUtil.updateMessage(responseHeader.getMessageId(), responseHeader.getSenderReference(), response, ApiType.INVESTOR_INFOS_SERVICE_API);
		}

		return response;
	}
}