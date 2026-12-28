package tr.com.mkk.mks.rest.api.v1.rp.elus.service;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.*;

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
import tr.com.mkk.ksp.common.paging.ApiPageResult;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;
import tr.com.mkk.mks.rest.api.util.ApiType;
import tr.com.mkk.mks.rest.api.util.ApiUtil;
import tr.com.mkk.mks.rest.api.v1.model.GenericError;
import tr.com.mkk.mks.rest.api.v1.model.MkkFaultResponse;
import tr.com.mkk.mks.rest.api.v1.model.ResponseHeader;
import tr.com.mkk.mks.rest.api.v1.rp.elus.model.NetTradeDeptCreditInfoRequest;
import tr.com.mkk.mks.rest.api.v1.rp.elus.model.NetTradeDebtCreditInfoResponse;
import tr.com.mkk.mks.rest.api.v1.rp.elus.model.NetTradeDebtCreditInfoItem;


@Path("rp")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class NetTradeDebtCreditInfoApi {

	@POST
	@Path("/elus/net-trade-debt-credit-info")
	@Produces({ "application/json" })
	@Operation(
					summary = "RP423 Üye Bazında ELÜS Net Takas Borç Alacak Online Servisi ", 
					description = "RP423 Üye Bazında ELÜS Net Takas Borç Alacak Online Servisi ",
					tags = {"Reports" })
	@ApiResponses(value = {
					@ApiResponse(responseCode = "200",
									description = "Successfully retrieved the response", 
									content = @Content(mediaType = MediaType.APPLICATION_JSON,
									schema = @Schema(implementation = NetTradeDebtCreditInfoResponse.class))),
					@ApiResponse(responseCode = "400",
									description = "Bad Request",
									content = @Content(mediaType = MediaType.APPLICATION_JSON,
									schema = @Schema(implementation = GenericError.class))),
					@ApiResponse(responseCode = "500",
									description = "Error",
									content = @Content(mediaType = MediaType.APPLICATION_JSON,
									schema = @Schema(implementation = MkkFaultResponse.class))) })
	public @Valid @NotNull Response netTradeDeptCreditInfo(
					@Valid @NotNull @Parameter(in = ParameterIn.DEFAULT, description = "", required = true) NetTradeDeptCreditInfoRequest message) {
		
		Response response = null;
		ResponseHeader responseHeader = new ResponseHeader();
		NetTradeDebtCreditInfoResponse netTradeDebtCreditInfoResponse = new NetTradeDebtCreditInfoResponse();
		try {
			
			SP messageSP = ApiUtil.createMessage(
							message.getRequestHeader(),
							responseHeader,
							new Gson().toJson(message),
							ApiType.RP423_ELUS_NET_TRADE_DEBT_CREDIT_OE_API);


			netTradeDebtCreditInfoResponse.setResponseHeader(responseHeader);
			netTradeDebtCreditInfoResponse.setResponse(ApiUtil.getResponseType(null));

			SP spIn = new SP(messageSP);
			spIn.setServiceName(MksServiceEnum.US158_RP423_ELUS_NET_TRADE_DEBT_CREDIT);
			
			spIn.put(PARAM_KEY_SETTLEMENT_DATE, message.getExchDate());
			spIn.put(PARAM_KEY_MBR_ID, message.getRequestHeader().getSenderMember());
			spIn.put(PARAM_KEY_ISIN, message.getIsin());
			spIn.put(PARAM_KEY_DC_FLAG, message.getNetDcFlag());
			spIn.put(PARAM_KEY_GET_BALANCE_CHECKED, message.getShowItemsHaveBalance());
						
			SP spOut=ServiceExecuter.executeOIInNewTx(spIn);
			ApiPageResult result=(ApiPageResult)spOut.getAsObject(PARAM_KEY_RESULT);
			
			
			List<NetTradeDebtCreditInfoItem> netTradeDeptCreditInfoList=new ArrayList<>();
			for (int i = 0; i < result.getResultset().size(); i++) {
				Object[] row=result.getResultset().get(i);
				NetTradeDebtCreditInfoItem netTradeDeptCreditInfoItem=new NetTradeDebtCreditInfoItem();
						
				netTradeDeptCreditInfoItem.setExchDate(Tools.defaultEmptyIfNull(row[0]));
				netTradeDeptCreditInfoItem.setMemberCode(Tools.defaultEmptyIfNull(row[1]));
				netTradeDeptCreditInfoItem.setIsin(Tools.defaultEmptyIfNull(row[2]));
				netTradeDeptCreditInfoItem.setAddDefCode(Tools.defaultEmptyIfNull(row[3]));
				netTradeDeptCreditInfoItem.setStartingAmountOfDay(Tools.defaultEmptyIfNull(row[4]));
				netTradeDeptCreditInfoItem.setRemaining(Tools.defaultEmptyIfNull(row[5]));
				netTradeDeptCreditInfoItem.setDcFlag(Tools.defaultEmptyIfNull(row[6]));
            
			netTradeDeptCreditInfoList.add(netTradeDeptCreditInfoItem);
			}			
			netTradeDebtCreditInfoResponse.setNetTradeDebtCreditInfo(netTradeDeptCreditInfoList);
			response = Response.ok().entity(netTradeDebtCreditInfoResponse).build();
		} catch (KSPException e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			netTradeDebtCreditInfoResponse.setResponseHeader(responseHeader);
			netTradeDebtCreditInfoResponse.setResponse(ApiUtil.getResponseType(e));
			netTradeDebtCreditInfoResponse.setNetTradeDebtCreditInfo(new ArrayList<>());
			response = Response.ok().entity(netTradeDebtCreditInfoResponse).build();
		} catch (Exception e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			MkkFaultResponse fault = ApiUtil.getMkkFaultResponse(responseHeader, e);
			response = Response.serverError().entity(fault).build();
		} finally {
			ApiUtil.updateMessage(
							responseHeader.getMessageId(),
							responseHeader.getSenderReference(),
							response,
							ApiType.RP423_ELUS_NET_TRADE_DEBT_CREDIT_OE_API);
		}
		return response;
	}
}
