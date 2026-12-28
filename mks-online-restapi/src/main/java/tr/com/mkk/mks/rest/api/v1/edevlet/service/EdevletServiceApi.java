package tr.com.mkk.mks.rest.api.v1.edevlet.service;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACCOUNT_OWNER_MERNIS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BENEFICIARY_MERNIS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_QUERY_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TEXT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TITLE;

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
import tr.com.mkk.ksp.common.orm.ErrorCode;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.model.ErrorCodeModel;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;
import tr.com.mkk.mks.rest.api.util.ApiType;
import tr.com.mkk.mks.rest.api.util.ApiUtil;
import tr.com.mkk.mks.rest.api.v1.edevlet.model.BeneficiaryOrAccountOwnerRequest;
import tr.com.mkk.mks.rest.api.v1.edevlet.model.BeneficiaryOrAccountOwnerResponse;
import tr.com.mkk.mks.rest.api.v1.edevlet.model.MemberInfos;
import tr.com.mkk.mks.rest.api.v1.edevlet.model.ServiceAgreementRequest;
import tr.com.mkk.mks.rest.api.v1.edevlet.model.ServiceAgreementResponse;
import tr.com.mkk.mks.rest.api.v1.model.GenericError;
import tr.com.mkk.mks.rest.api.v1.model.MkkFaultResponse;
import tr.com.mkk.mks.rest.api.v1.model.ResponseHeader;
import tr.com.mkk.mks.rest.api.v1.model.ResponseType;

@Path("edevlet")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2023-10-12T10:49:32.331140095Z[GMT]")
public class EdevletServiceApi {

	@POST
	@Path("/beneficiaryOrAccountOwnerAccountsInq")
	@Consumes({ "application/json" })
	@Produces({ "application/json" })
	@Operation(summary = "BeneficiaryOrAccountOwnerServiceApi", description = "Varis Muris Yatırımcı Hesapları Kurum Listesi Sorgulama", tags = { "EDEVLET" })
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "Successfully retrieved the response", content = @Content(mediaType = "application/json", schema = @Schema(implementation = BeneficiaryOrAccountOwnerResponse.class))),
	        @ApiResponse(responseCode = "400", description = "Bad Request", content = @Content(mediaType = "application/json", schema = @Schema(implementation = GenericError.class))),
	        @ApiResponse(responseCode = "500", description = "Internal Server Error", content = @Content(mediaType = "application/json", schema = @Schema(implementation = MkkFaultResponse.class))) })
	public @Valid @NotNull Response beneficiaryOrAccountOwnerService(@Valid @NotNull @Parameter(in = ParameterIn.DEFAULT, description = "", required = true) BeneficiaryOrAccountOwnerRequest request) {

		Response response = null;
		ResponseHeader responseHeader = new ResponseHeader();
		BeneficiaryOrAccountOwnerResponse beneficiaryOrAccountOwnerResponse = new BeneficiaryOrAccountOwnerResponse();

		try {
			String requestMessage = new Gson().toJson(request);
			
			MkkLogger.log(MkkLevel.INFO, "BeneficiaryOrAccountOwnerServiceApi >> Sender Reference: " + request.getRequestHeader().getSenderReference() + " BeneficiaryMernis: " + request.getBeneficiaryMernis() + " AccountOwnerMernis: " + request.getAccountOwnerMernis());
			
			SP messageSP = ApiUtil.createMessage(request.getRequestHeader(), responseHeader, requestMessage, ApiType.BENEFICIARY_OR_ACCOUNT_OWNER_SERVICE_API);

			SP serviceSP = new SP(messageSP);
			serviceSP.setServiceName(MksServiceEnum.GET_MEMBERS_BALANCE_LIST_FOR_EDEVLET);
			serviceSP.put(PARAM_KEY_BENEFICIARY_MERNIS, request.getBeneficiaryMernis());
			serviceSP.put(PARAM_KEY_ACCOUNT_OWNER_MERNIS, request.getAccountOwnerMernis());
			SP spOut = ServiceExecuter.executeOIInNewTx(serviceSP);

			beneficiaryOrAccountOwnerResponse.setResponseHeader(responseHeader);
			beneficiaryOrAccountOwnerResponse.setResponse(ApiUtil.getResponseType(null));
			
			List<MemberInfos> memberInfosList = new ArrayList<>();
			
			for (int i = 0; i < spOut.getSize(PARAM_KEY_LIST); i++) {
			
				MemberInfos memberInfos = new MemberInfos();
				 
				memberInfos.setMbrId(spOut.getAsString(PARAM_KEY_LIST, i, PARAM_KEY_MBR_ID));
				memberInfos.setTitle(spOut.getAsString(PARAM_KEY_LIST, i, PARAM_KEY_TITLE));

				memberInfosList.add(memberInfos);
			}
			beneficiaryOrAccountOwnerResponse.setMemberInfoList(memberInfosList);
			response = Response.ok().entity(beneficiaryOrAccountOwnerResponse).build();
		}
		catch (KSPException e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			
			ErrorCode errorCode = new ErrorCodeModel().findByErrorCode(e.getCode());

			ResponseType mkkResponse = ApiUtil.getResponseType(e);
			mkkResponse.setResponseCode(errorCode.getErrorCode());
			mkkResponse.setResponseDesc(errorCode.getErrorDesc());
			
			beneficiaryOrAccountOwnerResponse.setResponse(mkkResponse);
			beneficiaryOrAccountOwnerResponse.setResponseHeader(responseHeader);
			beneficiaryOrAccountOwnerResponse.setMemberInfoList(new ArrayList<>());
			response = Response.ok().entity(beneficiaryOrAccountOwnerResponse).build();
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			MkkFaultResponse fault = ApiUtil.getMkkFaultResponse(responseHeader, e);
			response = Response.serverError().entity(fault).build();
		}
		finally {
			ApiUtil.updateMessage(responseHeader.getMessageId(), responseHeader.getSenderReference(), response, ApiType.BENEFICIARY_OR_ACCOUNT_OWNER_SERVICE_API);
		}

		return response;
	}
	
	@POST
	@Path("/serviceAgreement")
	@Consumes({ "application/json" })
	@Produces({ "application/json" })
	@Operation(summary = "ServiceAgreementApi", description = "Edevlet Servis Kulanım Koşulları", tags = { "EDEVLET" })
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "Successfully retrieved the response", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ServiceAgreementResponse.class))),
	        @ApiResponse(responseCode = "400", description = "Bad Request", content = @Content(mediaType = "application/json", schema = @Schema(implementation = GenericError.class))),
	        @ApiResponse(responseCode = "500", description = "Internal Server Error", content = @Content(mediaType = "application/json", schema = @Schema(implementation = MkkFaultResponse.class))) })
	public @Valid @NotNull Response serviceAgreement(@Valid @NotNull @Parameter(in = ParameterIn.DEFAULT, description = "", required = true) ServiceAgreementRequest request) {

		Response response = null;
		ResponseHeader responseHeader = new ResponseHeader();
		ServiceAgreementResponse serviceAgreementResponse = new ServiceAgreementResponse();

		try {
			String requestMessage = new Gson().toJson(request);
			
			
			SP messageSP = ApiUtil.createMessage(request.getRequestHeader(), responseHeader, requestMessage, ApiType.SERVICE_AGREEMENT_API);

			SP serviceSP = new SP(messageSP);
			serviceSP.setServiceName(MksServiceEnum.GET_MEMBERS_BALANCE_LIST_FOR_EDEVLET);
			serviceSP.put(PARAM_KEY_QUERY_TYPE, request.getQueryType());
			SP spOut = ServiceExecuter.executeOIInNewTx(serviceSP);

			serviceAgreementResponse.setResponseHeader(responseHeader);
			serviceAgreementResponse.setResponse(ApiUtil.getResponseType(null));
			
			serviceAgreementResponse.setText(spOut.getAsString(PARAM_KEY_TEXT));
			
			response = Response.ok().entity(serviceAgreementResponse).build();
		}
		catch (KSPException e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			serviceAgreementResponse.setResponseHeader(responseHeader);
			serviceAgreementResponse.setResponse(ApiUtil.getResponseType(e));
			serviceAgreementResponse.setText("");
			response = Response.ok().entity(serviceAgreementResponse).build();
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			MkkFaultResponse fault = ApiUtil.getMkkFaultResponse(responseHeader, e);
			response = Response.serverError().entity(fault).build();
		}
		finally {
			ApiUtil.updateMessage(responseHeader.getMessageId(), responseHeader.getSenderReference(), response, ApiType.SERVICE_AGREEMENT_API);
		}

		return response;
	}
}
