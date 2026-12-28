package tr.com.mkk.mks.rest.api.v1.ttd.turib.service;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACCOUNT_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MARKET;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_BALANCE;

import java.math.BigDecimal;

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
import tr.com.mkk.mks.rest.api.v1.ttd.turib.model.AccountBalanceControlInfo;
import tr.com.mkk.mks.rest.api.v1.ttd.turib.model.ValidateAccountAndGetBalanceRequest;
import tr.com.mkk.mks.rest.api.v1.ttd.turib.model.ValidateAccountAndGetBalanceResponse;


@Path("ttd/turib")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2023-04-17T13:20:32.331140095Z[GMT]")
public class ValidateAccountAndGetBalanceServiceApi implements KSPConstants {
	@SuppressWarnings("resource")
	@POST
	@Path("/validate-account-and-get-balance")
	@Consumes({ "application/json" })
	@Produces({ "application/json" })
	@Operation(summary = "ValidateAccountAndGetBalanceServiceApi", description = "Hesap Bakiye Kontrol Servisi ", tags = {
					"TTD" })
	@ApiResponses(value = {
					@ApiResponse(responseCode = "200", description = "Successfully retrieved the response", content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = ValidateAccountAndGetBalanceResponse.class))),
					@ApiResponse(responseCode = "400", description = "Bad Request", content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = GenericError.class))),
					@ApiResponse(responseCode = "500", description = "Error", content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = MkkFaultResponse.class))) })
	public @Valid @NotNull Response prohibitedInvestors(
					@Valid @NotNull @Parameter(in = ParameterIn.DEFAULT, description = "", required = true) ValidateAccountAndGetBalanceRequest message) {
		Response response = null;
		ResponseHeader responseHeader = new ResponseHeader();
		ValidateAccountAndGetBalanceResponse validateAccountAndGetBalanceResponse = new ValidateAccountAndGetBalanceResponse();
		AccountBalanceControlInfo accountBalanceControlInfo = new AccountBalanceControlInfo();
		try {
			String requestMessage = new Gson().toJson(message);
			SP messageSP = ApiUtil.createMessage(message.getRequestHeader(), responseHeader, requestMessage, ApiType.VALIDATE_ACCOUNT_AND_GET_BALANCE_SERVICE_API);

			SP spin = new SP(messageSP);
			spin.put(PARAM_KEY_ADD_DEF_CODE, message.getValAccAndGetBalInfo().getAddDefCode());
			spin.put(PARAM_KEY_ISIN, message.getValAccAndGetBalInfo().getIsin());
			spin.put(PARAM_KEY_MARKET, message.getValAccAndGetBalInfo().getMarket());
			spin.put(PARAM_KEY_MEMBER_CODE, message.getValAccAndGetBalInfo().getMemberCode());
			spin.put(PARAM_KEY_ACCOUNT_NO, message.getValAccAndGetBalInfo().getAccountNo());
			spin.setServiceName(MksServiceEnum.OI_ELUS_TURIB_ACCOUNT_BALANCE_CONTROL);
			SP spOut = ServiceExecuter.executeOIInNewTx(spin);

			validateAccountAndGetBalanceResponse.setResponseHeader(responseHeader);
			validateAccountAndGetBalanceResponse.setResponse(ApiUtil.getResponseType(null));
			
			if (spOut.existsAndNotBlank(QUERY_PARAM_BALANCE)){
				accountBalanceControlInfo.setBalance(new BigDecimal(spOut.get(QUERY_PARAM_BALANCE).toString()));
			}

			validateAccountAndGetBalanceResponse.setAccountBalanceControlInfo(accountBalanceControlInfo);
			response = Response.ok().entity(validateAccountAndGetBalanceResponse).build();

		} catch (KSPException e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			validateAccountAndGetBalanceResponse.setResponseHeader(responseHeader);
			validateAccountAndGetBalanceResponse.setResponse(ApiUtil.getResponseType(e));

			validateAccountAndGetBalanceResponse.setAccountBalanceControlInfo(new AccountBalanceControlInfo());
			response = Response.ok().entity(validateAccountAndGetBalanceResponse).build();
		} catch (Exception e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			MkkFaultResponse fault = ApiUtil.getMkkFaultResponse(responseHeader, e);
			response = Response.serverError().entity(fault).build();
		} finally {
			ApiUtil.updateMessage(responseHeader.getMessageId(), responseHeader.getSenderReference(), response, ApiType.VALIDATE_ACCOUNT_AND_GET_BALANCE_SERVICE_API);
		}

		return response;
	}
}
