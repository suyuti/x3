package tr.com.mkk.mks.rest.api.v1.ttd.turib.service;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CONTRACT_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_INDEX;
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
import tr.com.mkk.mks.rest.api.v1.ttd.turib.model.CancelContractRequest;
import tr.com.mkk.mks.rest.api.v1.ttd.turib.model.CancelContractResponse;

@Path("ttd/turib")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2025-10-17T10:49:32.331140095Z[GMT]")
public class CancelContractApi implements KSPConstants {

	@POST
	@Path("/cancel-contract")
	@Consumes({ "application/json" })
	@Produces({ "application/json" })
	@Operation(summary = "CancelContractServiceApi", description = "Turib İşlem Defteri Sözleşme Değişiklik İptal Servisi", tags = { "TTD" })
	@ApiResponses(value = {
	@ApiResponse(responseCode = "200", description = "Successfully retrieved the response", content = @Content(mediaType = "application/json", schema = @Schema(implementation = CancelContractResponse.class))),
	@ApiResponse(responseCode = "400", description = "Bad Request", content = @Content(mediaType = "application/json", schema = @Schema(implementation = GenericError.class))),
	@ApiResponse(responseCode = "500", description = "Internal Server Error", content = @Content(mediaType = "application/json", schema = @Schema(implementation = MkkFaultResponse.class))) })
	public @Valid @NotNull Response cancelContract(@Valid @NotNull @Parameter(in = ParameterIn.DEFAULT, description = "", required = true) CancelContractRequest request) {

		Response response = null;
		ResponseHeader responseHeader = new ResponseHeader();
		CancelContractResponse cancelContractResponse = new CancelContractResponse();

		try {
			String requestMessage = new Gson().toJson(request);
			SP messageSP = ApiUtil.createMessage(request.getRequestHeader(), responseHeader, requestMessage, ApiType.CANCEL_CONTRACT_SERVICE_API);

			SP serviceSP = new SP(messageSP);
			serviceSP.setServiceName(MksServiceEnum.TURIB_CANCEL_CONTRACT);
			serviceSP.put(PARAM_KEY_CONTRACT_NO, request.getContractNo());
			serviceSP.put(PARAM_KEY_ORDER_INDEX, ORDER_INDEX_1);
			
			ServiceExecuter.executeOIInNewTx(serviceSP);
			
			cancelContractResponse.setResponseHeader(responseHeader);
			cancelContractResponse.setResponseCode(ApiUtil.getResponseType(null).getResponseCode());
			cancelContractResponse.setResponseDesc(ApiUtil.getResponseType(null).getResponseDesc());

			response = Response.ok().entity(cancelContractResponse).build();
		} catch (KSPException e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			cancelContractResponse.setResponseHeader(responseHeader);
			cancelContractResponse.setResponseCode(ApiUtil.getResponseType(e).getResponseCode());
			cancelContractResponse.setResponseDesc(ApiUtil.getResponseType(e).getResponseDesc());
			response = Response.ok().entity(cancelContractResponse).build();
		} catch (Exception e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			MkkFaultResponse fault = ApiUtil.getMkkFaultResponse(responseHeader, e);
			response = Response.serverError().entity(fault).build();
		} finally {
			ApiUtil.updateMessage(responseHeader.getMessageId(), responseHeader.getSenderReference(), response, ApiType.CANCEL_CONTRACT_SERVICE_API);
		}

		return response;
	}
}