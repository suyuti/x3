package tr.com.mkk.mks.rest.api.v1.ttd.turib.service;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DEBIT_AND_CREDIT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REMAINDER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_VL_END_DATE;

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
import tr.com.mkk.mks.rest.api.v1.ttd.turib.model.UnrealizedDebtReceivableInquiry;
import tr.com.mkk.mks.rest.api.v1.ttd.turib.model.UnrealizedDebtReceivableInquiryRequest;
import tr.com.mkk.mks.rest.api.v1.ttd.turib.model.UnrealizedDebtReceivableInquiryResponse;

@Path("ttd/turib")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2023-10-12T10:49:32.331140095Z[GMT]")
public class UnrealizedDebtReceivableInquiryApi implements KSPConstants {

	@POST
	@Path("/unrealizedDebtReceivableInquiry")
	@Consumes({ "application/json" })
	@Produces({ "application/json" })
	@Operation(summary = "UnrealizedDebtReceivableInquiryApi", description = "Gerçekleşmeyen Borç Alacak Sorgulama", tags = { "TTD" })
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "Successfully retrieved the response", content = @Content(mediaType = "application/json", schema = @Schema(implementation = UnrealizedDebtReceivableInquiryResponse.class))),
	        @ApiResponse(responseCode = "400", description = "Bad Request", content = @Content(mediaType = "application/json", schema = @Schema(implementation = GenericError.class))),
	        @ApiResponse(responseCode = "500", description = "Internal Server Error", content = @Content(mediaType = "application/json", schema = @Schema(implementation = MkkFaultResponse.class))) })
	public @Valid @NotNull Response unrealizedDebtReceivableInquiryResponse(@Valid @NotNull @Parameter(in = ParameterIn.DEFAULT, description = "", required = true) UnrealizedDebtReceivableInquiryRequest request) {

		Response response = null;
		ResponseHeader responseHeader = new ResponseHeader();
		UnrealizedDebtReceivableInquiryResponse unrealizedDebtReceivableInquiryResponse = new UnrealizedDebtReceivableInquiryResponse();

		try {
			String requestMessage = new Gson().toJson(request);
			SP messageSP = ApiUtil.createMessage(request.getRequestHeader(), responseHeader, requestMessage, ApiType.UNREALIZED_DEBT_RECEIVABLE_INQUIRY_API);

			SP serviceSP = new SP(messageSP);
			serviceSP.setServiceName(MksServiceEnum.TURIB_GET_UNREALIZED_DEBT_RECEIVABLE_INQUIRY);
			serviceSP.put(PARAM_KEY_ISIN, request.getIsin());
			serviceSP.put(PARAM_KEY_VL_END_DATE, request.getValorEndDate());

			SP spOut = ServiceExecuter.executeOIInNewTx(serviceSP);

			unrealizedDebtReceivableInquiryResponse.setResponseHeader(responseHeader);
			unrealizedDebtReceivableInquiryResponse.setResponse(ApiUtil.getResponseType(null));
			
			List<UnrealizedDebtReceivableInquiry> unrealizedDebtReceivableInquiryList = new ArrayList<>();
			
			for (int i = 0; i < spOut.getSize(PARAM_KEY_LIST); i++) {
			
				UnrealizedDebtReceivableInquiry unrealizedDebtReceivableInquiry = new UnrealizedDebtReceivableInquiry();

				unrealizedDebtReceivableInquiry.setAddDefCode(spOut.getAsString(PARAM_KEY_LIST, i, PARAM_KEY_ADD_DEF_CODE));
				unrealizedDebtReceivableInquiry.setDebitAndCredit(spOut.getAsString(PARAM_KEY_LIST, i, PARAM_KEY_DEBIT_AND_CREDIT));
				unrealizedDebtReceivableInquiry.setIsin(spOut.getAsString(PARAM_KEY_LIST, i, PARAM_KEY_ISIN));
				unrealizedDebtReceivableInquiry.setMbrAccNo(spOut.getAsString(PARAM_KEY_LIST, i, PARAM_KEY_MBR_ACC_NO));
				unrealizedDebtReceivableInquiry.setMbrId(spOut.getAsString(PARAM_KEY_LIST, i, PARAM_KEY_MBR_ID));
				unrealizedDebtReceivableInquiry.setVlEndDate(spOut.getAsString(PARAM_KEY_LIST, i, PARAM_KEY_VL_END_DATE));
				unrealizedDebtReceivableInquiry.setRemainder(spOut.getAsString(PARAM_KEY_LIST, i, PARAM_KEY_REMAINDER));
				
				unrealizedDebtReceivableInquiryList.add(unrealizedDebtReceivableInquiry);
			}

			unrealizedDebtReceivableInquiryResponse.setUnrealizedDebtReceivableInquiryList(unrealizedDebtReceivableInquiryList);

			response = Response.ok().entity(unrealizedDebtReceivableInquiryResponse).build();
		}
		catch (KSPException e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			unrealizedDebtReceivableInquiryResponse.setResponseHeader(responseHeader);
			unrealizedDebtReceivableInquiryResponse.setResponse(ApiUtil.getResponseType(e));
			unrealizedDebtReceivableInquiryResponse.setUnrealizedDebtReceivableInquiryList(new ArrayList<>());
			response = Response.ok().entity(unrealizedDebtReceivableInquiryResponse).build();
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			MkkFaultResponse fault = ApiUtil.getMkkFaultResponse(responseHeader, e);
			response = Response.serverError().entity(fault).build();
		}
		finally {
			ApiUtil.updateMessage(responseHeader.getMessageId(), responseHeader.getSenderReference(), response, ApiType.UNREALIZED_DEBT_RECEIVABLE_INQUIRY_API);
		}

		return response;
	}
}