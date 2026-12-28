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
import tr.com.mkk.mks.rest.api.v1.rp.elus.model.TradeFaultyOrdersInfo;
import tr.com.mkk.mks.rest.api.v1.rp.elus.model.TradeFaultyOrdersRequest;
import tr.com.mkk.mks.rest.api.v1.rp.elus.model.TradeFaultyOrdersResponse;



@Path("rp")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class TradeFaultyOrdersApi {

	@POST
	@Path("/elus/trade-faulty-orders")
	@Consumes({ "application/json" })
	@Produces({ "application/json" })
	@Operation(
					summary = "Net Takas Hatalı Emirler Rapor Servisi", 
					description = "Net Takas Hatalı Emirler Rapor Servisi",
					tags = {"Reports" })
	@ApiResponses(value = {
					@ApiResponse(responseCode = "200",
									description = "Successfully retrieved the response", 
									content = @Content(mediaType = MediaType.APPLICATION_JSON,
									schema = @Schema(implementation = TradeFaultyOrdersResponse.class))),
					@ApiResponse(responseCode = "400",
									description = "Bad Request",
									content = @Content(mediaType = MediaType.APPLICATION_JSON,
									schema = @Schema(implementation = GenericError.class))),
					@ApiResponse(responseCode = "500",
									description = "Error",
									content = @Content(mediaType = MediaType.APPLICATION_JSON,
									schema = @Schema(implementation = MkkFaultResponse.class))) })
	public @Valid @NotNull Response cancelRequest(
					@Valid @NotNull @Parameter(in = ParameterIn.DEFAULT, description = "", required = true) TradeFaultyOrdersRequest message) {
		
		Response response = null;
		ResponseHeader responseHeader = new ResponseHeader();
		TradeFaultyOrdersResponse tradeFaultyOrdersResponse = new TradeFaultyOrdersResponse();
		try {
			
			SP messageSP = ApiUtil.createMessage(message.getRequestHeader(), responseHeader, new Gson().toJson(message), ApiType.RP421_ELUS_TRADING_ERROR_ORDER_OE_API);

			tradeFaultyOrdersResponse.setResponseHeader(responseHeader);
			tradeFaultyOrdersResponse.setResponse(ApiUtil.getResponseType(null));

			SP spIn = new SP(messageSP);
			spIn.setServiceName(MksServiceEnum.US151_TRADING_FAULTY_ORDERS);
			spIn.put(PARAM_KEY_TRANSACTION_START_DATE, message.getTranStartDate());
			spIn.put(PARAM_KEY_TRANSACTION_END_DATE, message.getTranEndDate());
			spIn.put(PARAM_KEY_DC_FLAG, message.getDcFlag());
			spIn.put(PARAM_KEY_ISIN_CODE, message.getIsin());
			spIn.put(PARAM_KEY_PAGE_KEY, message.getPageKey());
			
			SP spOut=ServiceExecuter.executeOIInNewTx(spIn);
			
			for (int i = 0; i < spOut.getSize(PARAM_KEY_TABLE); i++) {
				TradeFaultyOrdersInfo faultyOrderInfo=new TradeFaultyOrdersInfo();

				faultyOrderInfo.setMemberCode(spOut.getAsStringNotFound(     PARAM_KEY_TABLE, i, PARAM_KEY_MBR_ID));
				faultyOrderInfo.setIsin(spOut.getAsStringNotFound(           PARAM_KEY_TABLE, i, PARAM_KEY_ISIN));
				faultyOrderInfo.setAddDefCode(spOut.getAsStringNotFound(     PARAM_KEY_TABLE, i, PARAM_KEY_ADD_DEF_CODE));
				faultyOrderInfo.setAccountNo(spOut.getAsStringNotFound(      PARAM_KEY_TABLE, i, PARAM_KEY_ACC_NO));
				faultyOrderInfo.setAmount(spOut.getAsStringNotFound(         PARAM_KEY_TABLE, i, PARAM_KEY_AMOUNT));
				faultyOrderInfo.setTransactionType(spOut.getAsStringNotFound(PARAM_KEY_TABLE, i, PARAM_KEY_DC_FLAG));
				faultyOrderInfo.setExchDate(spOut.getAsStringNotFound(       PARAM_KEY_TABLE, i, PARAM_KEY_SETTLEMENT_DATE));								
				faultyOrderInfo.setErrorCode(spOut.getAsStringNotFound(      PARAM_KEY_TABLE, i, PARAM_KEY_ERROR_CODE));
				faultyOrderInfo.setErrorCodeDesc(spOut.getAsStringNotFound(  PARAM_KEY_TABLE, i, PARAM_KEY_ERROR_DESC));

				tradeFaultyOrdersResponse.addTradingErrorOrderInfosItem(faultyOrderInfo);
			}
			
			tradeFaultyOrdersResponse.setPageKey(spOut.getAsString(PARAM_KEY_PAGE_KEY));
			tradeFaultyOrdersResponse.setIsLastPage(spOut.getAsString(PARAM_KEY_IS_LAST_PAGE).equals("1"));
			
			response = Response.ok().entity(tradeFaultyOrdersResponse).build();
		} catch (KSPException e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			tradeFaultyOrdersResponse.setResponseHeader(responseHeader);
			tradeFaultyOrdersResponse.setResponse(ApiUtil.getResponseType(e));
			tradeFaultyOrdersResponse.setTradingErrorOrderInfos(new ArrayList<>());
			response = Response.ok().entity(tradeFaultyOrdersResponse).build();
		} catch (Exception e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			MkkFaultResponse fault = ApiUtil.getMkkFaultResponse(responseHeader, e);
			response = Response.serverError().entity(fault).build();
		} finally {
			ApiUtil.updateMessage(responseHeader.getMessageId(), responseHeader.getSenderReference(), response, ApiType.RP421_ELUS_TRADING_ERROR_ORDER_OE_API);
		}
		return response;
	}
}
