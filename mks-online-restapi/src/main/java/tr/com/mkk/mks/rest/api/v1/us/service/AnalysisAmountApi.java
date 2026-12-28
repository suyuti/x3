package tr.com.mkk.mks.rest.api.v1.us.service;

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
import tr.com.mkk.ksp.common.intface.ErrorConstants;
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
import tr.com.mkk.mks.rest.api.v1.us.model.AnalysisAmountRequest;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OP_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_INDEX;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BRANCH_CODE;



@Path("us")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class AnalysisAmountApi implements KSPConstants{

	@POST
	@Path("/analysis-amount")
	@Operation(summary = "ELUS ANALİZ ARTTIRIM AZALTIM SERVİSİ", description = "Elus Analiz Arttırım Azaltım Servisi", tags = { "Analysis Amount Services" })
	@ApiResponses(value = {
	@ApiResponse(responseCode = "200", description = "Successfully retrieved the response"	, content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = MkkResponse.class))),
	@ApiResponse(responseCode = "400", description = "Bad Request"							, content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = GenericError.class))),
	@ApiResponse(responseCode = "500", description = "Internal Server Error"				, content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = MkkFaultResponse.class))) })
	public @Valid @NotNull Response analysisAmount(@Valid @NotNull @Parameter(in = ParameterIn.DEFAULT, description = "", required = true) AnalysisAmountRequest message) {
		
		Response response = null;
		MkkResponse mkkResponse = null;
		ResponseHeader responseHeader = new ResponseHeader();
		
		try {
			SP messageSP = ApiUtil.createMessage(message.getRequestHeader(), responseHeader, new Gson().toJson(message), ApiType.US_ANALYSIS_AMOUNT_API);
			SP spIn = new SP(messageSP);
			
			
			spIn.put(KSPConstants.MESSAGE_PARAM_PURPOSE, ELUS_US16_NEW);
			
			if (message.getIncredAmount().equals(ZERO))
				throw new KSPException(ErrorConstants.US221_errorCode, "Arttırım/Azaltım miktarı 0'dan farklı olmalıdır.");
			
			if (message.getProcessType().equals(ONE)) {
				spIn.put(PARAM_KEY_OP_TYPE, INCREASE);
			} else {
				spIn.put(PARAM_KEY_OP_TYPE, DECREASE);
			}
			
			spIn.put(PARAM_KEY_MBR_ID, message.getLwMemberCode());
			spIn.put(PARAM_KEY_BRANCH_CODE, message.getLwBranchCode());
			spIn.put(PARAM_KEY_ISIN, message.getIsin());
			spIn.put(PARAM_KEY_AMOUNT, message.getIncredAmount());
			spIn.put(PARAM_KEY_ORDER_INDEX, ORDER_INDEX_1);
			spIn.setServiceName(MksServiceEnum.OI_ELUS_AMOUNT_PROCESS);

			ServiceExecuter.executeOIInNewTx(spIn);
			
			response = Response.ok().entity(ApiUtil.getMkkResponse(responseHeader, null)).build();
		
		} catch (KSPException e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			mkkResponse = ApiUtil.getMkkResponse(responseHeader, e);
			response = Response.ok().entity(mkkResponse).build();
		} catch (Exception e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			MkkFaultResponse fault = ApiUtil.getMkkFaultResponse(responseHeader, e);
			response = Response.serverError().entity(fault).build();
		}		
		finally {
			ApiUtil.updateMessage(responseHeader.getMessageId(), responseHeader.getSenderReference(), response, ApiType.US_ANALYSIS_AMOUNT_API);
		}
		return response;
	}
}
