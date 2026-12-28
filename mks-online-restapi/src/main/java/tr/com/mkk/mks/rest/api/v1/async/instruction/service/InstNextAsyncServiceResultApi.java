package tr.com.mkk.mks.rest.api.v1.async.instruction.service;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_API_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PROCESS_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REFERENCE_KEY;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SERVICE_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SERVICE_RESULT;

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
import tr.com.mkk.mks.rest.api.v1.async.instruction.model.InstructionReturn;
import tr.com.mkk.mks.rest.api.v1.async.instruction.model.NextAsyncResultServiceResponse;
import tr.com.mkk.mks.rest.api.v1.async.instruction.model.NextAsyncServiceResultResponse;
import tr.com.mkk.mks.rest.api.v1.async.model.NextAsyncResultService;
import tr.com.mkk.mks.rest.api.v1.async.model.NextAsyncServiceResult;
import tr.com.mkk.mks.rest.api.v1.model.GenericError;
import tr.com.mkk.mks.rest.api.v1.model.MkkFaultResponse;
import tr.com.mkk.mks.rest.api.v1.model.ResponseHeader;
import tr.com.mkk.mks.rest.api.v1.model.ResponseType;


@Path("async")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2023-04-17T13:20:32.331140095Z[GMT]")
public class InstNextAsyncServiceResultApi  {

    @POST
    @Path("/instNextAsyncServiceResult")
    @Consumes({ "application/json" })
    @Produces({ "application/json" })
    @Operation(summary = "InstNextAsyncServiceResult Service ", description = "Sıradaki Mesajı Sorgulama Servisi", tags={ "Async Instruction Result Query" })
    @ApiResponses(value = { 
        @ApiResponse(responseCode = "200", description = "Successfully retrieved the response", content = @Content(mediaType = "application/json", schema = @Schema(implementation = NextAsyncResultServiceResponse.class))),
        @ApiResponse(responseCode = "400", description = "Bad Request", content = @Content(mediaType = "application/json", schema = @Schema(implementation = GenericError.class))),
        @ApiResponse(responseCode = "500", description = "Error", content = @Content(mediaType = "application/json", schema = @Schema(implementation = MkkFaultResponse.class)))})
    public @Valid @NotNull Response instNextAsyncServiceResult(@Valid @NotNull @Parameter(in = ParameterIn.DEFAULT, description = "" ,required=true) NextAsyncResultService message)  
    {
		Response response = null;
		ResponseHeader responseHeader = new ResponseHeader();
		NextAsyncResultServiceResponse instNextAsyncResultServiceResponse = new NextAsyncResultServiceResponse();
		try {
			String requestMessage = new Gson().toJson(message);
			SP messageSP = ApiUtil.createMessage(message.getRequestHeader(), responseHeader, requestMessage, ApiType.INST_NEXT_ASYNC_SERVICE_RESULT_API);
 
			
			SP spin = new SP(messageSP);
			spin.setServiceName(MksServiceEnum.OI_GET_NEXT_ASYNC_SERVICE_RESULT);
		
			NextAsyncServiceResult  nextAsyncServiceResult = message.getNextAsyncServiceResult();

			String serviceName = Objects.isNull(nextAsyncServiceResult.getServiceName()) ?"":nextAsyncServiceResult.getServiceName().validateToString(KSPConstants.INSTRUCTION);
			
			
			spin.put(PARAM_KEY_PROCESS_DATE, nextAsyncServiceResult.getProcessDate());
			spin.put(PARAM_KEY_ORDER_ID,nextAsyncServiceResult.getOrderId());
			spin.put(PARAM_KEY_MBR_ID,nextAsyncServiceResult.getMemberId());
			spin.put(PARAM_KEY_SERVICE_NAME, serviceName);
			spin.put(PARAM_API_TYPE, ApiUtil.REST);
			SP spOut = ServiceExecuter.executeOIInNewTx(spin);
			String serviceResult = spOut.getAsString(PARAM_KEY_SERVICE_RESULT);
 
		 	instNextAsyncResultServiceResponse.setResponseHeader(responseHeader);
			
			InstructionReturn instructionReturn = ApiUtil.objectsFromJson(serviceResult, InstructionReturn.class);
		 	NextAsyncServiceResultResponse  nextAsyncServiceResultResponse = new NextAsyncServiceResultResponse();
		 	nextAsyncServiceResultResponse.setInstructionReturn(instructionReturn);
		 	nextAsyncServiceResultResponse.setMemberId(spOut.getAsString(PARAM_KEY_MBR_ID));
		 	nextAsyncServiceResultResponse.setOrderId(spOut.get(PARAM_KEY_ORDER_ID).toBigDecimal());
		 	nextAsyncServiceResultResponse.setProcessDate(spOut.getAsString(PARAM_KEY_PROCESS_DATE));
		 	nextAsyncServiceResultResponse.setReferenceKey(spOut.getAsString(PARAM_KEY_REFERENCE_KEY));
		 	nextAsyncServiceResultResponse.setResponseCode(ApiUtil.SUCCESS_CODE);
		 	nextAsyncServiceResultResponse.setResponseDesc(ApiUtil.SUCCESS);
		 	nextAsyncServiceResultResponse.setServiceName(serviceName);
		 	instNextAsyncResultServiceResponse.setResponse(nextAsyncServiceResultResponse);
	 
			response = Response.ok().entity(instNextAsyncResultServiceResponse).build();
		}
		catch (KSPException e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			instNextAsyncResultServiceResponse.setResponseHeader(responseHeader);
			NextAsyncServiceResultResponse  nextAsyncServiceResultResponse = new NextAsyncServiceResultResponse();
			ResponseType mkkResponse = ApiUtil.getResponseType(e);
			nextAsyncServiceResultResponse.setResponseCode(mkkResponse.getResponseCode());
			nextAsyncServiceResultResponse.setResponseDesc(mkkResponse.getResponseDesc());
			instNextAsyncResultServiceResponse.setResponse(nextAsyncServiceResultResponse);
			response = Response.ok().entity(instNextAsyncResultServiceResponse).build();
		}		
		catch (Exception e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			MkkFaultResponse fault = ApiUtil.getMkkFaultResponse(responseHeader, e);
			response = Response.serverError().entity(fault).build();
		}
		finally {
			ApiUtil.updateMessage(responseHeader.getMessageId(), responseHeader.getSenderReference(), response, ApiType.INST_NEXT_ASYNC_SERVICE_RESULT_API);
		}
		
		return response;
    }
}
