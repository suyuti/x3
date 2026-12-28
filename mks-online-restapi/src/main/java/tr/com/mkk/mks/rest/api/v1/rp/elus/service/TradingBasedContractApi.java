package tr.com.mkk.mks.rest.api.v1.rp.elus.service;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.*;

import java.util.ArrayList;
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
import tr.com.mkk.mks.rest.api.v1.us.model.TradingBasedContractRequest;
import tr.com.mkk.mks.rest.api.v1.us.model.TradingBasedContractResponse;
import tr.com.mkk.mks.rest.api.v1.us.model.TradingBasedContractTradingInfo;


@Path("rp")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class TradingBasedContractApi {

	@POST
	@Path("/elus/trading-based-contract")
	@Consumes({ "application/json" })
	@Produces({ "application/json" })
	@Operation(
					summary = "Sözleşme Bazında Elüs Alım Satım Raporu Servisi", 
					description = "Sözleşme Bazında Elüs Alım Satım Raporu Servisi",
					tags = {"Reports" })
	@ApiResponses(value = {
					@ApiResponse(responseCode = "200",
									description = "Successfully retrieved the response", 
									content = @Content(mediaType = MediaType.APPLICATION_JSON,
									schema = @Schema(implementation = TradingBasedContractResponse.class))),
					@ApiResponse(responseCode = "400",
									description = "Bad Request",
									content = @Content(mediaType = MediaType.APPLICATION_JSON,
									schema = @Schema(implementation = GenericError.class))),
					@ApiResponse(responseCode = "500",
									description = "Error",
									content = @Content(mediaType = MediaType.APPLICATION_JSON,
									schema = @Schema(implementation = MkkFaultResponse.class))) })
	public @Valid @NotNull Response cancelRequest(
					@Valid @NotNull @Parameter(in = ParameterIn.DEFAULT, description = "", required = true) TradingBasedContractRequest message) {
		
		Response response = null;
		ResponseHeader responseHeader = new ResponseHeader();
		TradingBasedContractResponse tradingBasedContractResponse = new TradingBasedContractResponse();
		try {
			
			SP messageSP = ApiUtil.createMessage(message.getRequestHeader(), responseHeader, new Gson().toJson(message), ApiType.RP420_ELUS_TRADING_REPORT_OE_API);

			tradingBasedContractResponse.setResponseHeader(responseHeader);
			tradingBasedContractResponse.setResponse(ApiUtil.getResponseType(null));

			SP spIn = new SP(messageSP);
			spIn.setServiceName(MksServiceEnum.US150_TRADING_BASED_CONTRACT);
			spIn.put(PARAM_KEY_SETTLEMENT_START_DATE, message.getExchStartDate());
			spIn.put(PARAM_KEY_SETTLEMENT_END_DATE, message.getExchEndDate());
			spIn.put(PARAM_KEY_MEMBER_ID, spIn.getAsString(PARAM_KEY_SENDER_MEMBER));
			spIn.put(PARAM_KEY_ACC_NO, message.getAccountNo());
			spIn.put(PARAM_KEY_ISIN_CODE, message.getIsin());
			spIn.put(PARAM_KEY_TRANSFER_TYPE, message.getTransactionType());
			
			SP spOut=ServiceExecuter.executeOIInNewTx(spIn);
			
			for (int i = 0; i < spOut.getSize(PARAM_KEY_TABLE); i++) {
				TradingBasedContractTradingInfo tradingInfo=new TradingBasedContractTradingInfo();
				
				tradingInfo.setTransactionDate(spOut.getAsString(PARAM_KEY_TABLE, i, PARAM_KEY_TRANSACTION_DATE));
				tradingInfo.setSettlementDate(spOut.getAsString( PARAM_KEY_TABLE, i, PARAM_KEY_SETTLEMENT_DATE));
				tradingInfo.setContractNo(spOut.getAsString(     PARAM_KEY_TABLE, i, PARAM_KEY_CONTRACT_NO));
				tradingInfo.setProcessTime(spOut.getAsString(    PARAM_KEY_TABLE, i, PARAM_KEY_PROCESS_TIME));
				tradingInfo.setSellerMbrId(spOut.getAsString(    PARAM_KEY_TABLE, i, PARAM_KEY_SELLER_MEMBER_ID));
				tradingInfo.setSellerAccNo(spOut.getAsString(    PARAM_KEY_TABLE, i, PARAM_KEY_SELLER_ACC_NO));
				tradingInfo.setBuyerAccNo(spOut.getAsString(     PARAM_KEY_TABLE, i, PARAM_KEY_BUYER_ACC_NO));
				tradingInfo.setBuyerMbrId(spOut.getAsString(     PARAM_KEY_TABLE, i, PARAM_KEY_BUYER_MEMBER_ID));
				tradingInfo.setErrorCodeDesc(spOut.getAsString(  PARAM_KEY_TABLE, i, PARAM_KEY_ERROR_DESC));
				tradingInfo.setIsin(spOut.getAsString(           PARAM_KEY_TABLE, i, PARAM_KEY_ISIN));
				tradingInfo.setAddDefCode(spOut.getAsString(     PARAM_KEY_TABLE, i, PARAM_KEY_ADD_DEF_CODE));
				tradingInfo.setAmount(spOut.getAsString(         PARAM_KEY_TABLE, i, PARAM_KEY_AMOUNT));
				tradingInfo.setOpStat(spOut.getAsString(         PARAM_KEY_TABLE, i, PARAM_KEY_OP_STAT));
				tradingInfo.setContractType(spOut.getAsString(   PARAM_KEY_TABLE, i, PARAM_KEY_CONTRACT_TYPE));
 
				tradingBasedContractResponse.addTradingInfosItem(tradingInfo);
			}
	
			response = Response.ok().entity(tradingBasedContractResponse).build();
		} catch (KSPException e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			tradingBasedContractResponse.setResponseHeader(responseHeader);
			tradingBasedContractResponse.setResponse(ApiUtil.getResponseType(e));
			tradingBasedContractResponse.setTradingInfos(new ArrayList<>());
			response = Response.ok().entity(tradingBasedContractResponse).build();
		} catch (Exception e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			MkkFaultResponse fault = ApiUtil.getMkkFaultResponse(responseHeader, e);
			response = Response.serverError().entity(fault).build();
		} finally {
			ApiUtil.updateMessage(responseHeader.getMessageId(), responseHeader.getSenderReference(), response, ApiType.RP420_ELUS_TRADING_REPORT_OE_API);
		}
		return response;
	}

}
