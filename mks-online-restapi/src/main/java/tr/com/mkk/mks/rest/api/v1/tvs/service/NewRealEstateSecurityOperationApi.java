package tr.com.mkk.mks.rest.api.v1.tvs.service;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PROCESS_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACCOUNT_NUMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SUB_ACCOUNT_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MIC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AMOUNT;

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
import tr.com.mkk.mks.rest.api.v1.model.MkkResponse;
import tr.com.mkk.mks.rest.api.v1.model.ResponseHeader;
import tr.com.mkk.mks.rest.api.v1.ttd.tvs.model.NewRealEstateSecurityOperationRequest;

@Path("tvs")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class NewRealEstateSecurityOperationApi {

	@POST
	@Path("/new-real-estate-security")
	@Consumes({ "application/json" })
	@Produces({ "application/json" })
	@Operation(summary = "NewRealEstateSecurityOperation Service", description = "Taşınmaz Teminat Sertifikası Servisi", tags = { "Real Estate Security" })
	@ApiResponses(value = {
	@ApiResponse(responseCode = "200", description = "Successfully retrieved the response", content = @Content(mediaType = "application/json", schema = @Schema(implementation = MkkResponse.class))),
	@ApiResponse(responseCode = "400", description = "Bad Request", content = @Content(mediaType = "application/json", schema = @Schema(implementation = GenericError.class))),
	@ApiResponse(responseCode = "500", description = "Error", content = @Content(mediaType = "application/json", schema = @Schema(implementation = MkkFaultResponse.class))) })
	public @Valid @NotNull Response  newRealEstateSecurityOperation(@Valid @NotNull @Parameter(in = ParameterIn.DEFAULT, description = "", required = true) NewRealEstateSecurityOperationRequest message) {

		Response response = null;
		ResponseHeader responseHeader = new ResponseHeader();
		try {

			String requestMessage = new Gson().toJson(message);

			SP messageSP = ApiUtil.createMessage(message.getRequestHeader(), responseHeader, requestMessage, ApiType.NEW_REAL_ESTATE_SECURITY_OPERATION_API);
			
			SP spin = new SP(messageSP);
			spin.setServiceName(MksServiceEnum.NEW_REAL_ESTATE_SECURITY_OPERATION);
			spin.put(PARAM_KEY_PROCESS_TYPE, message.getRealEstateSecurityList().getProcessType());
			spin.put(PARAM_KEY_ACCOUNT_NUMBER, message.getRealEstateSecurityList().getAccountNumber());
			spin.put(PARAM_KEY_SUB_ACCOUNT_CODE, message.getRealEstateSecurityList().getSubAccCode());
			spin.put(PARAM_KEY_MIC, message.getRealEstateSecurityList().getMic());
			spin.put(PARAM_KEY_ISIN, message.getRealEstateSecurityList().getIsin());
			spin.put(PARAM_KEY_ISIN_DESC, message.getRealEstateSecurityList().getIsinDesc());
			spin.put(PARAM_KEY_ADD_DEF_CODE, message.getRealEstateSecurityList().getaddDefCode());
			spin.put(PARAM_KEY_AMOUNT, message.getRealEstateSecurityList().getAmount());
			
			ServiceExecuter.executeOIInNewTx(spin);

			MkkResponse mkkResponse = ApiUtil.getMkkResponse(responseHeader, null);
			response = Response.ok().entity(mkkResponse).build();

		} catch (KSPException e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			MkkResponse mkkResponse = ApiUtil.getMkkResponse(responseHeader, e);
			response = Response.ok().entity(mkkResponse).build();
		} catch (Exception e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			MkkFaultResponse fault = ApiUtil.getMkkFaultResponse(responseHeader, e);
			response = Response.serverError().entity(fault).build();
		} finally {
			ApiUtil.updateMessage(responseHeader.getMessageId(), responseHeader.getSenderReference(), response,	ApiType.NEW_REAL_ESTATE_SECURITY_OPERATION_API);
		}
		return response;
	}
}
