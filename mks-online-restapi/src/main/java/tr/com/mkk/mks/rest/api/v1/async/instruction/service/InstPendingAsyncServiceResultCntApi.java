package tr.com.mkk.mks.rest.api.v1.async.instruction.service;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_API_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PENDING_RESULT_COUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PROCESS_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SERVICE_NAME;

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
import tr.com.mkk.mks.rest.api.v1.async.model.PendingAsyncResultCntService;
import tr.com.mkk.mks.rest.api.v1.async.model.PendingAsyncResultCntServiceResponse;
import tr.com.mkk.mks.rest.api.v1.async.model.PendingAsyncServiceResultCnt;
import tr.com.mkk.mks.rest.api.v1.async.model.PendingAsyncServiceResultCntResponse;
import tr.com.mkk.mks.rest.api.v1.model.GenericError;
import tr.com.mkk.mks.rest.api.v1.model.MkkFaultResponse;
import tr.com.mkk.mks.rest.api.v1.model.ResponseHeader;
import tr.com.mkk.mks.rest.api.v1.model.ResponseType;


@Path("async")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2023-04-17T13:20:32.331140095Z[GMT]")
public class InstPendingAsyncServiceResultCntApi  {

    @POST
    @Path("/instPendingAsyncServiceResultCnt")
    @Consumes({ "application/json" })
    @Produces({ "application/json" })
    @Operation(summary = "InstPendingAsyncServiceResultCnt", description = "Asenkron Bekleyen Mesaj Sayısı Sorgulama Servisi", tags={ "Async Instruction Result Query" })
    @ApiResponses(value = { 
        @ApiResponse(responseCode = "200", description = "Successfully retrieved the response", content = @Content(mediaType = "application/json", schema = @Schema(implementation = PendingAsyncResultCntServiceResponse.class))),
        @ApiResponse(responseCode = "400", description = "Bad Request", content = @Content(mediaType = "application/json", schema = @Schema(implementation = GenericError.class))),
        @ApiResponse(responseCode = "500", description = "Error", content = @Content(mediaType = "application/json", schema = @Schema(implementation = MkkFaultResponse.class)))})
    public @Valid @NotNull Response instPendingAsyncServiceResultCnt(@Valid @NotNull @Parameter(in = ParameterIn.DEFAULT, description = "" ,required=true) PendingAsyncResultCntService message)
    {
		Response response = null;
		ResponseHeader responseHeader = new ResponseHeader();
		PendingAsyncResultCntServiceResponse instPendingAsyncResultCntServiceResponse = new PendingAsyncResultCntServiceResponse();
		try {
			String requestMessage = new Gson().toJson(message);
			
			SP messageSP = ApiUtil.createMessage(message.getRequestHeader(), responseHeader, requestMessage, ApiType.INST_PENDING_ASYNC_SERVICE_RESULT_CNT_API);
			SP spin = new SP(messageSP);
			spin.setServiceName(MksServiceEnum.OI_GET_PENDING_ASYNC_SERVICE_RESULT_COUNT);
			
			PendingAsyncServiceResultCnt  pendingAsyncServiceResultCnt = message.getPendingAsyncServiceResultCnt();
			spin.put(PARAM_KEY_MBR_ID,pendingAsyncServiceResultCnt.getMemberId());
			spin.put(PARAM_KEY_PROCESS_DATE,pendingAsyncServiceResultCnt.getProcessDate());
			spin.put(PARAM_KEY_SERVICE_NAME, Objects.isNull(pendingAsyncServiceResultCnt.getServiceName()) ?"":pendingAsyncServiceResultCnt.getServiceName().validateToString(KSPConstants.INSTRUCTION));
			spin.put(PARAM_API_TYPE, ApiUtil.REST);

			SP spOut = ServiceExecuter.executeOIInNewTx(spin);
			
			PendingAsyncServiceResultCntResponse pendingAsyncServiceResultCntResponse = new PendingAsyncServiceResultCntResponse();
			pendingAsyncServiceResultCntResponse.setPendingResultCount(spOut.getAsString(PARAM_KEY_PENDING_RESULT_COUNT));
			pendingAsyncServiceResultCntResponse.setResponseCode(ApiUtil.SUCCESS_CODE);
			pendingAsyncServiceResultCntResponse.setResponseDesc(ApiUtil.SUCCESS);
			
			instPendingAsyncResultCntServiceResponse.setResponseHeader(responseHeader);
			instPendingAsyncResultCntServiceResponse.setResponse(pendingAsyncServiceResultCntResponse);
	 
		 
			response = Response.ok().entity(instPendingAsyncResultCntServiceResponse).build();
		}
		catch (KSPException e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			instPendingAsyncResultCntServiceResponse.setResponseHeader(responseHeader);
			PendingAsyncServiceResultCntResponse pendingAsyncServiceResultCntResponse = new PendingAsyncServiceResultCntResponse();
			ResponseType mkkResponse = ApiUtil.getResponseType(e);
			pendingAsyncServiceResultCntResponse.setResponseCode(mkkResponse.getResponseCode());
			pendingAsyncServiceResultCntResponse.setResponseDesc(mkkResponse.getResponseDesc());
			instPendingAsyncResultCntServiceResponse.setResponse(pendingAsyncServiceResultCntResponse);
			response = Response.ok().entity(instPendingAsyncResultCntServiceResponse).build();
		}		
		catch (Exception e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			MkkFaultResponse fault = ApiUtil.getMkkFaultResponse(responseHeader, e);
			response = Response.serverError().entity(fault).build();
		}
		finally {
			ApiUtil.updateMessage(responseHeader.getMessageId(), responseHeader.getSenderReference(), response, ApiType.INST_PENDING_ASYNC_SERVICE_RESULT_CNT_API);		
		}
		
		return response;

    }
}
