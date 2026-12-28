package tr.com.mkk.mks.rest.api.v1.test.service;


import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACCOUNT_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MIC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SUB_ACC_NO;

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
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;
import tr.com.mkk.mks.rest.api.util.ApiType;
import tr.com.mkk.mks.rest.api.util.ApiUtil;
import tr.com.mkk.mks.rest.api.v1.model.GenericError;
import tr.com.mkk.mks.rest.api.v1.model.MkkFaultResponse;
import tr.com.mkk.mks.rest.api.v1.model.ResponseHeader;
import tr.com.mkk.mks.rest.api.v1.test.model.Balance;
import tr.com.mkk.mks.rest.api.v1.test.model.BalanceList;
import tr.com.mkk.mks.rest.api.v1.test.model.GetBalanceService;
import tr.com.mkk.mks.rest.api.v1.test.model.GetBalanceServiceResponse;


@Path("test")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2023-04-17T13:20:32.331140095Z[GMT]")
public class GetBalanceServiceApi  {

    @POST
    @Path("/getBalances")
    @Consumes({ "application/json" })
    @Produces({ "application/json" })
    @Operation(summary = "GetBalanceService", description = "", tags={ "Test Tool" })
    @ApiResponses(value = { 
        @ApiResponse(responseCode = "200", description = "Successfully retrieved the response", content = @Content(mediaType = "application/json", schema = @Schema(implementation = GetBalanceServiceResponse.class))),
        @ApiResponse(responseCode = "400", description = "Bad Request", content = @Content(mediaType = "application/json", schema = @Schema(implementation = GenericError.class))),
        @ApiResponse(responseCode = "500", description = "Error", content = @Content(mediaType = "application/json", schema = @Schema(implementation = MkkFaultResponse.class)))})
    public @Valid @NotNull Response getBalanceService(@Valid @NotNull @Parameter(in = ParameterIn.DEFAULT, description = "" ,required=true) GetBalanceService message)
    {
		Response response = null;
		ResponseHeader responseHeader = new ResponseHeader();
		GetBalanceServiceResponse balanceServiceResponse = new GetBalanceServiceResponse();
		try {
			String requestMessage = new Gson().toJson(message);
			
			SP messageSP = ApiUtil.createMessage(message.getRequestHeader(), responseHeader, requestMessage, ApiType.GET_BALANCES_API);
		
			//Yetki Kontrolü
			ApiUtil.callAccessControlAskForPrivilage(message.getRequestHeader().getSender(), message.getMbrId(), ApiType.GET_BALANCES_API);
			
			SP spin = new SP(messageSP);
			spin.setServiceName(MksServiceEnum.TEST_MKK_GET_BALANCES);
								
			spin.put(PARAM_KEY_MBR_ID, message.getMbrId());
			spin.put(PARAM_KEY_ACCOUNT_NO, message.getAccountNo());
			
			SP spOut = ServiceExecuter.executeOIInNewTx(spin);
			
			balanceServiceResponse.setResponseHeader(responseHeader);
			balanceServiceResponse.setResponse(ApiUtil.getResponseType(null));
			
			BalanceList balanceList = new BalanceList();
			
			Balance balance; 
			
			for(int i=0; i<spOut.getSize(PARAM_KEY_LIST);i++) {
				balance = new Balance();
				balance.setAccountNo(spOut.getAsString(PARAM_KEY_LIST, i, PARAM_KEY_ACCOUNT_NO));
				balance.setAddDefCode(spOut.getAsString(PARAM_KEY_LIST, i, PARAM_KEY_ADD_DEF_CODE));
				balance.setAmount(spOut.get(PARAM_KEY_LIST, i, PARAM_KEY_AMOUNT).toBigDecimal());
				balance.setIsin(spOut.getAsString(PARAM_KEY_LIST, i, PARAM_KEY_ISIN));
				balance.setMbrId(spOut.getAsString(PARAM_KEY_LIST, i, PARAM_KEY_MBR_ID));
				balance.setMic(spOut.getAsString(PARAM_KEY_LIST, i, PARAM_KEY_MIC));
				balance.setSubAccount(spOut.getAsString(PARAM_KEY_LIST, i, PARAM_KEY_SUB_ACC_NO));
				balanceList.addBalanceListItem(balance);
			}
			
			balanceServiceResponse.setBalances(balanceList);
			
			response = Response.ok().entity(balanceServiceResponse).build();
		}
		catch (KSPException e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			balanceServiceResponse.setResponseHeader(responseHeader);
			balanceServiceResponse.setResponse(ApiUtil.getResponseType(e));
			balanceServiceResponse.setBalances(new BalanceList());
			response = Response.ok().entity(balanceServiceResponse).build();
		}		
		catch (Exception e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			MkkFaultResponse fault = ApiUtil.getMkkFaultResponse(responseHeader, e);
			response = Response.serverError().entity(fault).build();
		}
		finally {
			ApiUtil.updateMessage(responseHeader.getMessageId(), responseHeader.getSenderReference(), response, ApiType.GET_BALANCES_API);		
		}
		
		return response;

    }
}
