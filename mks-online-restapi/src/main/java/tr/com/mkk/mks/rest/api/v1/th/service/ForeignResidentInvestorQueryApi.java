package tr.com.mkk.mks.rest.api.v1.th.service;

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
import tr.com.mkk.mks.rest.api.v1.th.model.ForeignResidentInvestorBalanceRequest;
import tr.com.mkk.mks.rest.api.v1.th.model.ForeignResidentInvestorBalanceResponse;
import tr.com.mkk.mks.rest.api.v1.th.model.ForeignResidentInvestorRequest;
import tr.com.mkk.mks.rest.api.v1.th.model.ForeignResidentInvestorResponse;
import tr.com.mkk.mks.rest.api.v1.th.model.ForeignResidentInvestorResponseBalances;
import tr.com.mkk.mks.rest.api.v1.th.model.ForeignResidentInvestorResponseBalancesBalanceList;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INVESTOR_REGISTRY_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IS_FOREIGN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MIC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PROCESS_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TABLE;


@Path("th")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class ForeignResidentInvestorQueryApi {
	
	@POST
	@Path("/resident-abroad-info")
	@Consumes({ "application/json" })
	@Produces({ "application/json" })
	@Operation(
					summary = "Resident Abroad Info Service", 
					description = "Yurtdışı yerleşik yatırımcı sorgulama servisi",
					operationId = "residentAbroadService", tags = { "Resident Abroad Service" })
	@ApiResponses(value = {
					@ApiResponse( 
									responseCode = "200",
									description = "Successfully retrieved the response",
									content = @Content(mediaType = "application/json",
									schema = @Schema(implementation = ForeignResidentInvestorResponse.class))),
					@ApiResponse(
									responseCode = "400", 
									description = "Bad Request", 
									content = @Content(mediaType = "application/json", 
									schema = @Schema(implementation = GenericError.class))),
					@ApiResponse(
									responseCode = "500", 
									description = "Error", 
									content = @Content(mediaType = "application/json", 
									schema = @Schema(implementation = MkkFaultResponse.class))) })
	public @Valid @NotNull Response isForeignResidentInvestor(
					@Valid 
					@NotNull 
					@Parameter(in = ParameterIn.DEFAULT, description = "", required = true) ForeignResidentInvestorRequest message) 
	{

		Response response = null;
		ResponseHeader responseHeader = new ResponseHeader();
		ForeignResidentInvestorResponse foreignResident = new ForeignResidentInvestorResponse();
		try {

			SP messageSP = ApiUtil.createMessage(message.getRequestHeader(), responseHeader, new Gson().toJson(message),ApiType.RESIDENT_ABROAD_INV_INFO_OE_SERVICE_API);
			
			SP spin = new SP(messageSP);
			spin.setServiceName(MksServiceEnum.IS_FOREIGN_RESIDENT_INVESTOR);

			spin.put(PARAM_KEY_INVESTOR_REGISTRY_NO, message.getRegistryNumber());

			SP spOut = ServiceExecuter.executeOIInNewTx(spin);

			foreignResident.setResponseHeader(responseHeader);
			foreignResident.setResponse(ApiUtil.getResponseType(null));

			foreignResident.setIsResidentAbroad(spOut.get(PARAM_KEY_IS_FOREIGN).toBoolean());

			response = Response.ok().entity(foreignResident).build();
		} catch (KSPException e) {
			MkkLogger.log(MkkLevel.ERROR, e);		
			foreignResident.setIsResidentAbroad(null);
			foreignResident.setResponseHeader(responseHeader);
			foreignResident.setResponse(ApiUtil.getResponseType(e));			
			response = Response.ok().entity(foreignResident).build();
			
		} catch (Exception e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			MkkFaultResponse fault = ApiUtil.getMkkFaultResponse(responseHeader, e);
			response = Response.serverError().entity(fault).build();
		} finally {
			ApiUtil.updateMessage(responseHeader.getMessageId(), responseHeader.getSenderReference(), response,
							ApiType.RESIDENT_ABROAD_INV_INFO_OE_SERVICE_API);
		}
		return response;
	}
	
	@POST
	@Path("/resident-abroad-balance")
	@Consumes({ "application/json" })
	@Produces({ "application/json" })
	@Operation(
					summary = "Resident Abroad Balance Info Service", 
					description = "Yurtdışı yerleşik yatırımcı bakiye sorgulama servisi",
					operationId = "residentAbroadBalanceService", tags = { "Resident Abroad Service" })
	@ApiResponses(value = {
					@ApiResponse( 
									responseCode = "200",
									description = "Successfully retrieved the response",
									content = @Content(mediaType = "application/json",
									schema = @Schema(implementation = ForeignResidentInvestorBalanceResponse.class))),
					@ApiResponse(
									responseCode = "400", 
									description = "Bad Request", 
									content = @Content(mediaType = "application/json", 
									schema = @Schema(implementation = GenericError.class))),
					@ApiResponse(
									responseCode = "500", 
									description = "Error", 
									content = @Content(mediaType = "application/json", 
									schema = @Schema(implementation = MkkFaultResponse.class))) })
	public @Valid @NotNull Response foreignResidentInvestorBalance(
					@Valid 
					@NotNull 
					@Parameter(in = ParameterIn.DEFAULT, description = "", required = true) ForeignResidentInvestorBalanceRequest message) 
	{

		Response response = null;
		ResponseHeader responseHeader = new ResponseHeader();
		ForeignResidentInvestorBalanceResponse foreignResidentBalance = new ForeignResidentInvestorBalanceResponse();
		ForeignResidentInvestorResponseBalances balances=new ForeignResidentInvestorResponseBalances();
		try {

			SP messageSP = ApiUtil.createMessage(message.getRequestHeader(), responseHeader, new Gson().toJson(message),ApiType.RESIDENT_ABROAD_INV_BALANCE_OE_SERVICE_API);

			SP spin = new SP(messageSP);
			spin.setServiceName(MksServiceEnum.FOREIGN_RESIDENT_INVESTOR_BALANCE);

			spin.put(PARAM_KEY_PROCESS_DATE, message.getProcessDate());
			spin.put(PARAM_KEY_MEMBER_CODE, message.getMemberCode());
			spin.put(PARAM_KEY_ISIN, message.getIsin());
			spin.put(PARAM_KEY_ADD_DEF_CODE, message.getAddDefCode());
			
			SP spOut = ServiceExecuter.executeOIInNewTx(spin);
			
			for (int i = 0; i < spOut.getSize(PARAM_KEY_TABLE); i++) {
				ForeignResidentInvestorResponseBalancesBalanceList balanceItem=new ForeignResidentInvestorResponseBalancesBalanceList();
				
				balanceItem.setAddDefCode( spOut.getAsString(PARAM_KEY_TABLE, i, PARAM_KEY_ADD_DEF_CODE));
				balanceItem.setAmount(	   spOut.getAsString(PARAM_KEY_TABLE, i, PARAM_KEY_AMOUNT));
				balanceItem.setMic(        spOut.getAsString(PARAM_KEY_TABLE, i, PARAM_KEY_MIC));
				
				balances.addBalanceListItem(balanceItem);
			}
			
			foreignResidentBalance.setResponseHeader(responseHeader);
			foreignResidentBalance.setResponse(ApiUtil.getResponseType(null));
			foreignResidentBalance.setBalances(balances);

			response = Response.ok().entity(foreignResidentBalance).build();
		} catch (KSPException e) {
			MkkLogger.log(MkkLevel.ERROR, e);		
			foreignResidentBalance.setBalances(balances);
			foreignResidentBalance.setResponseHeader(responseHeader);
			foreignResidentBalance.setResponse(ApiUtil.getResponseType(e));			
			response = Response.ok().entity(foreignResidentBalance).build();
			
		} catch (Exception e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			MkkFaultResponse fault = ApiUtil.getMkkFaultResponse(responseHeader, e);
			response = Response.serverError().entity(fault).build();
		} finally {
			ApiUtil.updateMessage(responseHeader.getMessageId(), responseHeader.getSenderReference(), response,
							ApiType.RESIDENT_ABROAD_INV_BALANCE_OE_SERVICE_API);
		}
		return response;
	}
	
	
}
