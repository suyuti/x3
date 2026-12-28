package tr.com.mkk.mks.rest.api.v1.ttd.tvs.service;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACCOUNT_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BALANCE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_MEMBER;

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
import tr.com.mkk.mks.rest.api.v1.ttd.tvs.model.AccountBalanceInfo;
import tr.com.mkk.mks.rest.api.v1.ttd.tvs.model.ConformityQueryServiceRequest;
import tr.com.mkk.mks.rest.api.v1.ttd.tvs.model.ConformityQueryServiceResponse;

@Path("ttd/tvs")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2023-04-17T13:20:32.331140095Z[GMT]")
public class ConformityQueryServiceApi implements KSPConstants{
	
	@POST
	@Path("/conformityQuery")
	@Consumes({ "application/json" })
	@Produces({ "application/json" })
	@Operation(summary = "ConformityQueryServiceApi", description = "ELÜS Mutabakat Servisi", tags = { "TTD TVS Conformity Query"})
    @ApiResponses(value = { 
            @ApiResponse(responseCode = "200", description = "Successfully retrieved the response", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ConformityQueryServiceResponse.class))),
            @ApiResponse(responseCode = "400", description = "Bad Request", content = @Content(mediaType = "application/json", schema = @Schema(implementation = GenericError.class))),
            @ApiResponse(responseCode = "500", description = "Error", content = @Content(mediaType = "application/json", schema = @Schema(implementation = MkkFaultResponse.class)))})
	public @Valid @NotNull Response conformityQuery(@Valid @NotNull @Parameter(in = ParameterIn.DEFAULT, description = "", required = true) ConformityQueryServiceRequest message)
	{
		Response response = null;
		ResponseHeader responseHeader = new ResponseHeader();
		ConformityQueryServiceResponse conformityQueryServiceResponse = new ConformityQueryServiceResponse();
		try {
			
				String requestMessage 		= new Gson().toJson(message);			
				SP messageSP 				= ApiUtil.createMessage(message.getRequestHeader() ,responseHeader, requestMessage, ApiType.CONFORMITY_QUERY_SERVICE_API);
			
					SP spin = new SP(messageSP);
					spin.setServiceName(MksServiceEnum.TTD_TVS_EC_COMFORMITY_QUERY);
														
					spin.put(PARAM_KEY_ACCOUNT_NO, message.getAccountNo());
					spin.put(PARAM_KEY_SENDER_MEMBER, message.getRequestHeader().getSenderMember());
												
					SP spOut = ServiceExecuter.executeOIInNewTx(spin);
													
					conformityQueryServiceResponse.setResponseHeader(responseHeader);
					conformityQueryServiceResponse.setResponse(ApiUtil.getResponseType(null));
				
					AccountBalanceInfo accountBalanceInfo;
					
					List<AccountBalanceInfo> accountBalanceInfoList = new ArrayList<>();
					
					for(int i=0;i<spOut.getSize(PARAM_KEY_LIST);i++) {
						
						accountBalanceInfo = new AccountBalanceInfo();
			
						accountBalanceInfo.setAccountNo(spOut.getAsString(PARAM_KEY_LIST,i,PARAM_KEY_ACCOUNT_NO));
						accountBalanceInfo.setIsin(spOut.getAsString(PARAM_KEY_LIST,i,PARAM_KEY_ISIN));	
						accountBalanceInfo.setAddDefCode(spOut.getAsString(PARAM_KEY_LIST,i,PARAM_KEY_ADD_DEF_CODE));	
						accountBalanceInfo.setBalance(spOut.get(PARAM_KEY_LIST,i,PARAM_KEY_BALANCE).toBigDecimal());
						accountBalanceInfoList.add(accountBalanceInfo);
					}
					
					conformityQueryServiceResponse.setAccountBalanceInfoList(accountBalanceInfoList);
					response = Response.ok().entity(conformityQueryServiceResponse).build();					
					
		}
		catch (KSPException e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			conformityQueryServiceResponse.setResponseHeader(responseHeader);
			conformityQueryServiceResponse.setResponse(ApiUtil.getResponseType(e));
			conformityQueryServiceResponse.setAccountBalanceInfoList(new ArrayList<AccountBalanceInfo>());
			response = Response.ok().entity(conformityQueryServiceResponse).build();
		}		
		catch (Exception e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			MkkFaultResponse fault = ApiUtil.getMkkFaultResponse(responseHeader, e);
			response = Response.serverError().entity(fault).build();
		}
		finally {
			ApiUtil.updateMessage(responseHeader.getMessageId(), responseHeader.getSenderReference(), response, ApiType.CONFORMITY_QUERY_SERVICE_API);
		}	
		
		return response;
	}

	
	
	
	
}
