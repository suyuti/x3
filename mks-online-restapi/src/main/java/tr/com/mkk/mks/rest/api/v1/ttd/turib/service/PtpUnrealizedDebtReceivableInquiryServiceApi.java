package tr.com.mkk.mks.rest.api.v1.ttd.turib.service;
 
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LIST; 
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CONTRACT_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AGREEMENT_DATE;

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
import tr.com.mkk.mks.rest.api.v1.ttd.turib.model.PtpUnrealizedDebtReceivableInquiryResponse;
import tr.com.mkk.mks.rest.api.v1.ttd.turib.model.PtpUnrealizedDebtReceivableInquiryResult;
import tr.com.mkk.mks.rest.api.v1.ttd.turib.model.PtpUnrealizedDebtReceivableInquiryResultType;

@Path("ttd/turib")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2023-10-12T10:49:32.331140095Z[GMT]")
public class PtpUnrealizedDebtReceivableInquiryServiceApi implements KSPConstants {

	@POST
	@Path("/ptpUnrealizedDebtReceivableInquiry")
	@Consumes({ "application/json" })
	@Produces({ "application/json" })
	@Operation(summary = "PtpUnrealizedDebtReceivableInquiryServiceApi", description = "Turib Birebir Gerçekleşmeyen Borç Alacak Sorgulama", tags = { "TTD" })
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "Successfully retrieved the response", content = @Content(mediaType = "application/json", schema = @Schema(implementation = PtpUnrealizedDebtReceivableInquiryResponse.class))),
	        @ApiResponse(responseCode = "400", description = "Bad Request", content = @Content(mediaType = "application/json", schema = @Schema(implementation = GenericError.class))),
	        @ApiResponse(responseCode = "500", description = "Internal Server Error", content = @Content(mediaType = "application/json", schema = @Schema(implementation = MkkFaultResponse.class))) })
	public @Valid @NotNull Response unrealizedDebtReceivableInquiryResponse(@Valid @NotNull @Parameter(in = ParameterIn.DEFAULT, description = "", required = true) PtpUnrealizedDebtReceivableInquiryResult request) {

		Response response = null;
		ResponseHeader responseHeader = new ResponseHeader();
		PtpUnrealizedDebtReceivableInquiryResponse ptpUnrealizedDebtReceivableInquiryResponse = new PtpUnrealizedDebtReceivableInquiryResponse();

		try {
			String requestMessage = new Gson().toJson(request);
			SP messageSP = ApiUtil.createMessage(request.getRequestHeader(), responseHeader, requestMessage, ApiType.PTP_UNREALIZED_DEBT_RECEIVABLE_INQUIRY_API);

			SP serviceSP = new SP(messageSP);
			serviceSP.setServiceName(MksServiceEnum.TURIB_GET_PTP_UNREALIZED_DEBT_RECEIVABLE_INQUIRY);
		

			SP spOut = ServiceExecuter.executeOIInNewTx(serviceSP);

			ptpUnrealizedDebtReceivableInquiryResponse.setResponseHeader(responseHeader);
			ptpUnrealizedDebtReceivableInquiryResponse.setResponse(ApiUtil.getResponseType(null));
			
			List<PtpUnrealizedDebtReceivableInquiryResultType> ptpUnrealizedDebtRecvInquiryList = new ArrayList<>();
			
			for (int i = 0; i < spOut.getSize(PARAM_KEY_LIST); i++) {
				PtpUnrealizedDebtReceivableInquiryResultType ptpUnrealizedDebtReceivableInquiryResultType = new PtpUnrealizedDebtReceivableInquiryResultType();
				ptpUnrealizedDebtReceivableInquiryResultType.setAgreementDate(spOut.getAsString(PARAM_KEY_LIST, i, PARAM_KEY_AGREEMENT_DATE));
				ptpUnrealizedDebtReceivableInquiryResultType.setContractNo(spOut.getAsString(PARAM_KEY_LIST, i, PARAM_KEY_CONTRACT_NO));
 
				ptpUnrealizedDebtRecvInquiryList.add(ptpUnrealizedDebtReceivableInquiryResultType);
			}

			ptpUnrealizedDebtReceivableInquiryResponse.setPtpUnrealizedDebtRecvInquiryList(ptpUnrealizedDebtRecvInquiryList);
			response = Response.ok().entity(ptpUnrealizedDebtReceivableInquiryResponse).build();
		}
		catch (KSPException e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			ptpUnrealizedDebtReceivableInquiryResponse.setResponseHeader(responseHeader);
			ptpUnrealizedDebtReceivableInquiryResponse.setResponse(ApiUtil.getResponseType(e));
			ptpUnrealizedDebtReceivableInquiryResponse.setPtpUnrealizedDebtRecvInquiryList(new ArrayList<>());
			response = Response.ok().entity(ptpUnrealizedDebtReceivableInquiryResponse).build();
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			MkkFaultResponse fault = ApiUtil.getMkkFaultResponse(responseHeader, e);
			response = Response.serverError().entity(fault).build();
		}
		finally {
			ApiUtil.updateMessage(responseHeader.getMessageId(), responseHeader.getSenderReference(), response, ApiType.PTP_UNREALIZED_DEBT_RECEIVABLE_INQUIRY_API);
		}

		return response;
	}
}