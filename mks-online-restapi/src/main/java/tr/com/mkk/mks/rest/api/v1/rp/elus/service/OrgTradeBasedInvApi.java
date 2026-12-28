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
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;
import tr.com.mkk.mks.rest.api.util.ApiType;
import tr.com.mkk.mks.rest.api.util.ApiUtil;
import tr.com.mkk.mks.rest.api.v1.model.GenericError;
import tr.com.mkk.mks.rest.api.v1.model.MkkFaultResponse;
import tr.com.mkk.mks.rest.api.v1.model.ResponseHeader;
import tr.com.mkk.mks.rest.api.v1.rp.elus.model.OrgMarketTradingInfo;
import tr.com.mkk.mks.rest.api.v1.rp.elus.model.OrgTradeBasedInvRequest;
import tr.com.mkk.mks.rest.api.v1.rp.elus.model.OrgTradeBasedInvResponse;


@Path("rp")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class OrgTradeBasedInvApi {

	@POST
	@Path("/elus/org-trade-based-inv")
	@Consumes({ "application/json" })
	@Produces({ "application/json" })
	@Operation(
					summary = "RP422 YATIRIMCI BAZINDA ELÜS ORGANİZE PİYASA ALIM SATIM RAPORU ", 
					description = "RP422 YATIRIMCI BAZINDA ELÜS ORGANİZE PİYASA ALIM SATIM RAPORU ",
					tags = {"Reports" })
	@ApiResponses(value = {
					@ApiResponse(responseCode = "200",
									description = "Successfully retrieved the response", 
									content = @Content(mediaType = MediaType.APPLICATION_JSON,
									schema = @Schema(implementation = OrgTradeBasedInvResponse.class))),
					@ApiResponse(responseCode = "400",
									description = "Bad Request",
									content = @Content(mediaType = MediaType.APPLICATION_JSON,
									schema = @Schema(implementation = GenericError.class))),
					@ApiResponse(responseCode = "500",
									description = "Error",
									content = @Content(mediaType = MediaType.APPLICATION_JSON,
									schema = @Schema(implementation = MkkFaultResponse.class))) })
	public @Valid @NotNull Response tradeBasedInv(
					@Valid @NotNull @Parameter(in = ParameterIn.DEFAULT, description = "", required = true) OrgTradeBasedInvRequest message) {
		
		Response response = null;
		ResponseHeader responseHeader = new ResponseHeader();
		OrgTradeBasedInvResponse orgTradeBasedInvResponse = new OrgTradeBasedInvResponse();
		try {
			
			SP messageSP = ApiUtil.createMessage(
							message.getRequestHeader(),
							responseHeader,
							new Gson().toJson(message),
							ApiType.RP422_ELUS_ORG_MARKET_TRADING_OE_API);

			orgTradeBasedInvResponse.setResponseHeader(responseHeader);
			orgTradeBasedInvResponse.setResponse(ApiUtil.getResponseType(null));

			SP spIn = new SP(messageSP);
			spIn.setServiceName(MksServiceEnum.US157_ORG_TRADE_BASED_INV);
			
			spIn.put(PARAM_KEY_SETTLEMENT_DATE,message.getExchDate());                            
			spIn.put(PARAM_KEY_MBR_ID,message.getRequestHeader().getSenderMember());                                     
			spIn.put(PARAM_KEY_ISIN,message.getIsin());                                       
			spIn.put(PARAM_KEY_ACC_NO,message.getAccountNo());                                     
			spIn.put(PARAM_KEY_DC_FLAG,message.getNetDcFlag());                                    
			spIn.put(PARAM_KEY_GET_BALANCE_CHECKED, message.getShowItemsHaveBalance());
						
			SP spOut=ServiceExecuter.executeOIInNewTx(spIn);
			List<OrgMarketTradingInfo> orgMarketTradingInfoList=new ArrayList<>();
			for (int i = 0; i < spOut.getSize(PARAM_KEY_TABLE); i++) {
				OrgMarketTradingInfo orgMarketTradingInfo=new OrgMarketTradingInfo();
						
			orgMarketTradingInfo.setExchDate(spOut.getAsStringNotFound(           PARAM_KEY_TABLE, i, PARAM_KEY_SETTLEMENT_DATE        ));
			orgMarketTradingInfo.setMemberCode(spOut.getAsStringNotFound(         PARAM_KEY_TABLE, i, PARAM_KEY_MBR_ID                 ));
			orgMarketTradingInfo.setAccountNo(spOut.getAsStringNotFound(          PARAM_KEY_TABLE, i, PARAM_KEY_ACC_NO                 ));
			orgMarketTradingInfo.setIsin(spOut.getAsStringNotFound(               PARAM_KEY_TABLE, i, PARAM_KEY_ISIN                   ));
			orgMarketTradingInfo.setAddDefCode(spOut.getAsStringNotFound(         PARAM_KEY_TABLE, i, PARAM_KEY_ADD_DEF_CODE           ));
			orgMarketTradingInfo.setStartingAmountOfDay(spOut.getAsStringNotFound(PARAM_KEY_TABLE, i, PARAM_KEY_STARTING_AMOUNT_OF_DAY ));
			orgMarketTradingInfo.setRemaining(spOut.getAsStringNotFound(          PARAM_KEY_TABLE, i, PARAM_KEY_REMAINDER_AMOUNT       ));
			orgMarketTradingInfo.setDcFlag(spOut.getAsStringNotFound(             PARAM_KEY_TABLE, i, PARAM_KEY_DC_FLAG                ));
            
			orgMarketTradingInfoList.add(orgMarketTradingInfo);
			}
			orgTradeBasedInvResponse.setOrgMarketTradingInfo(orgMarketTradingInfoList);
			response = Response.ok().entity(orgTradeBasedInvResponse).build();
		} catch (KSPException e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			orgTradeBasedInvResponse.setResponseHeader(responseHeader);
			orgTradeBasedInvResponse.setResponse(ApiUtil.getResponseType(e));
			orgTradeBasedInvResponse.setOrgMarketTradingInfo(new ArrayList<>());
			response = Response.ok().entity(orgTradeBasedInvResponse).build();
		} catch (Exception e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			MkkFaultResponse fault = ApiUtil.getMkkFaultResponse(responseHeader, e);
			response = Response.serverError().entity(fault).build();
		} finally {
			ApiUtil.updateMessage(
							responseHeader.getMessageId(),
							responseHeader.getSenderReference(),
							response,
							ApiType.RP422_ELUS_ORG_MARKET_TRADING_OE_API);
		}
		return response;
	}
}
