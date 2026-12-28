package tr.com.mkk.mks.rest.api.v1.ttd.tvs.service;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_CODE;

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
import tr.com.mkk.mks.rest.api.v1.model.MkkResponse;
import tr.com.mkk.mks.rest.api.v1.model.ResponseHeader;
import tr.com.mkk.mks.rest.api.v1.ttd.tvs.model.OrgMarketNetMbrDebtInfo;
import tr.com.mkk.mks.rest.api.v1.ttd.tvs.model.OrgMarketNetMbrDebtService;


@Path("ttd/tvs")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2023-10-12T10:49:32.331140095Z[GMT]")
public class OrgMarketNetMbrDebtsApi  implements KSPConstants{

	@POST
	@Path("/orgMarketNetMbrDebts")
	@Consumes({ "application/json" })
	@Produces({ "application/json" })
	@Operation(summary = "OrgMarketNetMemberDebtsServiceApi", description = "Organized Market Member Based Net Debts Api", tags = { "TTD TAKASBANK"})
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "Successfully retrieved the response"	, content = @Content(mediaType = "application/json", schema = @Schema(implementation = MkkResponse.class))),
	        @ApiResponse(responseCode = "400", description = "Bad Request"							, content = @Content(mediaType = "application/json", schema = @Schema(implementation = GenericError.class))),
	        @ApiResponse(responseCode = "500", description = "Internal Server Error"				, content = @Content(mediaType = "application/json", schema = @Schema(implementation = MkkFaultResponse.class))) })
	public @Valid @NotNull Response makeOrgMarketDebitPayment(@Valid @NotNull @Parameter(in = ParameterIn.DEFAULT, description = "", required = true) OrgMarketNetMbrDebtService message) {
		
		Response response = null;
		ResponseHeader responseHeader = new ResponseHeader();
		try {	
			String requestMessage = new Gson().toJson(message);
			SP messageSP = ApiUtil.createMessage(message.getRequestHeader(), responseHeader, requestMessage, ApiType.ORG_MARKET_NET_MBR_DEBTS_API); 
			
			SP serviceSP = new SP(messageSP);
			serviceSP.setServiceName(MksServiceEnum.TURIB_PROCESS_NET_MBR_DEBTS_FOR_ORG_MARKET);
			
			OrgMarketNetMbrDebtInfo debtPaymentInfo = message.getNetMbrDebtInfo();
			
			serviceSP.put(PARAM_KEY_MEMBER_CODE	, debtPaymentInfo.getMemberCode());
			serviceSP.put(PARAM_KEY_ISIN		, debtPaymentInfo.getIsin());
			serviceSP.put(PARAM_KEY_ADD_DEF_CODE, debtPaymentInfo.getAddDefCode());
			serviceSP.put(PARAM_KEY_AMOUNT		, debtPaymentInfo.getAmount());
			
			ServiceExecuter.executeOIInNewTx(serviceSP);

			MkkResponse mkkResponse = ApiUtil.getMkkResponse(responseHeader, null);
			
			response = Response.ok().entity(mkkResponse).build();
		}
		catch (KSPException e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			MkkResponse mkkResponse = ApiUtil.getMkkResponse(responseHeader, e);
			response = Response.ok().entity(mkkResponse).build();
		}		
		catch (Exception e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			MkkFaultResponse fault = ApiUtil.getMkkFaultResponse(responseHeader, e);
			response = Response.serverError().entity(fault).build();
		}
		finally {
			ApiUtil.updateMessage(responseHeader.getMessageId(), responseHeader.getSenderReference(), response, ApiType.ORG_MARKET_NET_MBR_DEBTS_API);	
		}
		
		return response;
    }
}