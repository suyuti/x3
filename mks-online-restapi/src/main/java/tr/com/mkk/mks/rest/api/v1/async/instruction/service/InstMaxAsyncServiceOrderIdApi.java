package tr.com.mkk.mks.rest.api.v1.async.instruction.service;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_API_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PROCESS_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SERVICE_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SMAX_ORDER_ID;

import java.util.Objects;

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
import tr.com.mkk.mks.rest.api.v1.async.model.MaxAsyncOrderIdService;
import tr.com.mkk.mks.rest.api.v1.async.model.MaxAsyncOrderIdServiceResponse;
import tr.com.mkk.mks.rest.api.v1.async.model.MaxAsyncServiceOrderIdResponse;
import tr.com.mkk.mks.rest.api.v1.async.model.MaxAsyncServiceOrderIdResult;
import tr.com.mkk.mks.rest.api.v1.model.GenericError;
import tr.com.mkk.mks.rest.api.v1.model.MkkFaultResponse;
import tr.com.mkk.mks.rest.api.v1.model.ResponseHeader;
import tr.com.mkk.mks.rest.api.v1.model.ResponseType;


@Path("async")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2023-04-17T13:20:32.331140095Z[GMT]")
public class InstMaxAsyncServiceOrderIdApi  {

    @POST
    @Path("/instMaxAsyncServiceOrderId")
    @Consumes({ "application/json" })
    @Produces({ "application/json" })
    @Operation(summary = "InstMaxAsyncServiceOrderId", description = "Asenkron Maksimum Sıra Numarası Sorgulama Servisi", tags={ "Async Instruction Result Query" })
    @ApiResponses(value = { 
        @ApiResponse(responseCode = "200", description = "Successfully retrieved the response", content = @Content(mediaType = "application/json", schema = @Schema(implementation = MaxAsyncOrderIdServiceResponse.class))),
        @ApiResponse(responseCode = "400", description = "Bad Request", content = @Content(mediaType = "application/json", schema = @Schema(implementation = GenericError.class))),
        @ApiResponse(responseCode = "500", description = "Error", content = @Content(mediaType = "application/json", schema = @Schema(implementation = MkkFaultResponse.class)))})
    public @Valid @NotNull Response instMaxAsyncServiceOrderId(@Valid @NotNull @Parameter(in = ParameterIn.DEFAULT, description = "" ,required=true) MaxAsyncOrderIdService message)
    {
		Response response = null;
		ResponseHeader responseHeader = new ResponseHeader();
		MaxAsyncOrderIdServiceResponse instMaxAsyncOrderIdServiceResponse = new MaxAsyncOrderIdServiceResponse();
		try {
			String requestMessage = new Gson().toJson(message);
			
			SP messageSP = ApiUtil.createMessage(message.getRequestHeader(), responseHeader, requestMessage, ApiType.INST_MAX_ASYNC_SERVICE_ORDER_ID_API);
			SP spin = new SP(messageSP);
			spin.setServiceName(MksServiceEnum.OI_GET_MAX_ASYNC_SERVICE_ORDER_ID);
			
			MaxAsyncServiceOrderIdResult maxAsyncServiceOrderIdResult = message.getMaxAsyncServiceOrderIdResult();
			spin.put(PARAM_KEY_MBR_ID,maxAsyncServiceOrderIdResult.getMemberId());
			spin.put(PARAM_KEY_PROCESS_DATE,maxAsyncServiceOrderIdResult.getProcessDate());
			spin.put(PARAM_KEY_SERVICE_NAME, Objects.isNull(maxAsyncServiceOrderIdResult.getServiceName()) ?"":maxAsyncServiceOrderIdResult.getServiceName().validateToString(KSPConstants.INSTRUCTION));
			spin.put(PARAM_API_TYPE, ApiUtil.REST);
			SP spOut = ServiceExecuter.executeOIInNewTx(spin);
			
			MaxAsyncServiceOrderIdResponse maxAsyncServiceOrderIdResponse = new MaxAsyncServiceOrderIdResponse();
			maxAsyncServiceOrderIdResponse.setMaxOrderId(spOut.get(PARAM_KEY_SMAX_ORDER_ID).toBigDecimal());
			maxAsyncServiceOrderIdResponse.setResponseCode(ApiUtil.SUCCESS_CODE);
			maxAsyncServiceOrderIdResponse.setResponseDesc(ApiUtil.SUCCESS);
			
			instMaxAsyncOrderIdServiceResponse.setResponseHeader(responseHeader);
			instMaxAsyncOrderIdServiceResponse.setResponse(maxAsyncServiceOrderIdResponse);
	 
		 
			response = Response.ok().entity(instMaxAsyncOrderIdServiceResponse).build();
		}
		catch (KSPException e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			instMaxAsyncOrderIdServiceResponse.setResponseHeader(responseHeader);
			MaxAsyncServiceOrderIdResponse maxAsyncServiceOrderIdResponse = new MaxAsyncServiceOrderIdResponse();
			ResponseType mkkResponse = ApiUtil.getResponseType(e);
			maxAsyncServiceOrderIdResponse.setResponseCode(mkkResponse.getResponseCode());
			maxAsyncServiceOrderIdResponse.setResponseDesc(mkkResponse.getResponseDesc());
			instMaxAsyncOrderIdServiceResponse.setResponse(maxAsyncServiceOrderIdResponse);
			response = Response.ok().entity(instMaxAsyncOrderIdServiceResponse).build();
		}		
		catch (Exception e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			MkkFaultResponse fault = ApiUtil.getMkkFaultResponse(responseHeader, e);
			response = Response.serverError().entity(fault).build();
		}
		finally {
			ApiUtil.updateMessage(responseHeader.getMessageId(), responseHeader.getSenderReference(), response, ApiType.INST_MAX_ASYNC_SERVICE_ORDER_ID_API);		
		}
		
		return response;

    }
}
