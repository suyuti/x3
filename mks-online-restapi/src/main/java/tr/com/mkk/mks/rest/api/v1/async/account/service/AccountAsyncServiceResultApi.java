package tr.com.mkk.mks.rest.api.v1.async.account.service;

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
import tr.com.mkk.mks.rest.api.v1.async.account.model.AccountAsyncResultServiceResponse;
import tr.com.mkk.mks.rest.api.v1.async.account.model.AccountAsyncServiceResultResponse;
import tr.com.mkk.mks.rest.api.v1.async.model.AsyncResultService;
import tr.com.mkk.mks.rest.api.v1.async.model.AsyncServiceName;
import tr.com.mkk.mks.rest.api.v1.async.model.AsyncServiceResult;
import tr.com.mkk.mks.rest.api.v1.model.GenericError;
import tr.com.mkk.mks.rest.api.v1.model.MkkFaultResponse;
import tr.com.mkk.mks.rest.api.v1.model.ResponseHeader;
import tr.com.mkk.mks.rest.api.v1.model.ResponseType;


@Path("async-th")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2025-01-09T13:20:32.331140095Z[GMT]")
public class AccountAsyncServiceResultApi  {

    @POST
    @Path("/accountAsyncServiceResult")
    @Consumes({ MediaType.APPLICATION_JSON })
    @Produces({ MediaType.APPLICATION_JSON })
    @Operation(summary = "AccountAsyncServiceResult Service ", description = "Account Asenkron İşlem Sonucu Mesaj Sorgulama Servisi", tags={ "Account Async Result Query" })
    @ApiResponses(value = { 
    @ApiResponse(responseCode = "200", description = "Successfully retrieved the response", content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = AccountAsyncResultServiceResponse.class))),
    @ApiResponse(responseCode = "400", description = "Bad Request", content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = GenericError.class))),
    @ApiResponse(responseCode = "500", description = "Error", content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = MkkFaultResponse.class)))})
    public @Valid @NotNull Response accountAsyncServiceResult(@Valid @NotNull @Parameter(in = ParameterIn.DEFAULT, description = "" ,required=true) AsyncResultService message)
    {
		Response response = null;
		ResponseHeader responseHeader = new ResponseHeader();
		AccountAsyncResultServiceResponse accountAsyncResultServiceResponse = new AccountAsyncResultServiceResponse();
		try {
			String requestMessage = new Gson().toJson(message);
			
			SP messageSP = ApiUtil.createMessage(message.getRequestHeader(), responseHeader, requestMessage, ApiType.ACCOUNT_ASYNC_SERVICE_RESULT_API);
			
			SP spin = new SP(messageSP);
			spin.setServiceName(MksServiceEnum.OI_GET_ASYNC_SERVICE_RESULT);
			
			AsyncServiceResult accountAsynServiceType = message.getAsyncServiceResult();
		 
			spin.put(PARAM_KEY_REFERENCE_KEY, accountAsynServiceType.getReferenceKey());
			spin.put(PARAM_KEY_PROCESS_DATE, accountAsynServiceType.getProcessDate());
			spin.put(PARAM_KEY_ORDER_ID, accountAsynServiceType.getOrderId());
			spin.put(PARAM_KEY_MBR_ID, accountAsynServiceType.getMemberId());
			spin.put(PARAM_KEY_SERVICE_NAME, Objects.isNull(accountAsynServiceType.getServiceName()) ? ""
					: accountAsynServiceType.getServiceName().validateToString(KSPConstants.ACCOUNT));
			spin.put(PARAM_API_TYPE, ApiUtil.REST);

		 	SP spOut = ServiceExecuter.executeOIInNewTx(spin);
			
			accountAsyncResultServiceResponse.setResponseHeader(responseHeader);
			
			AccountAsyncServiceResultResponse accountAsyncServiceResultResponse = new AccountAsyncServiceResultResponse();
		
			String serviceResult = spOut.getAsString(PARAM_KEY_SERVICE_RESULT);
			
			AsyncServiceName.setServiceResultByServiceNameForAccount(accountAsyncServiceResultResponse, serviceResult,
					spOut.getAsString(PARAM_KEY_SERVICE_NAME));
			
			accountAsyncServiceResultResponse.setMemberId(spOut.getAsString(PARAM_KEY_MBR_ID));
			accountAsyncServiceResultResponse.setOrderId(spOut.get(PARAM_KEY_ORDER_ID).toBigDecimal());
			accountAsyncServiceResultResponse.setProcessDate(spOut.getAsString(PARAM_KEY_PROCESS_DATE));
			accountAsyncServiceResultResponse.setReferenceKey(spOut.getAsString(PARAM_KEY_REFERENCE_KEY));
			accountAsyncServiceResultResponse.setResponseCode(ApiUtil.SUCCESS_CODE);
			accountAsyncServiceResultResponse.setResponseDesc(ApiUtil.SUCCESS);
			accountAsyncServiceResultResponse.setServiceName(spOut.getAsString(PARAM_KEY_SERVICE_NAME));
			accountAsyncResultServiceResponse.setResponse(accountAsyncServiceResultResponse);
 
			response = Response.ok().entity(accountAsyncResultServiceResponse).build();
		}
		catch (KSPException e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			accountAsyncResultServiceResponse.setResponseHeader(responseHeader);
			AccountAsyncServiceResultResponse accountAsyncServiceResultResponse = new AccountAsyncServiceResultResponse();
			ResponseType mkkResponse = ApiUtil.getResponseType(e);
			accountAsyncServiceResultResponse.setResponseCode(mkkResponse.getResponseCode());
			accountAsyncServiceResultResponse.setResponseDesc(mkkResponse.getResponseDesc());
			accountAsyncResultServiceResponse.setResponse(accountAsyncServiceResultResponse);
			response = Response.ok().entity(accountAsyncResultServiceResponse).build();
		}		
		catch (Exception e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			MkkFaultResponse fault = ApiUtil.getMkkFaultResponse(responseHeader, e);
			response = Response.serverError().entity(fault).build();
		}
		finally {
			ApiUtil.updateMessage(responseHeader.getMessageId(), responseHeader.getSenderReference(), response,
					ApiType.ACCOUNT_ASYNC_SERVICE_RESULT_API);
		}
		
		return response;
    }
}

