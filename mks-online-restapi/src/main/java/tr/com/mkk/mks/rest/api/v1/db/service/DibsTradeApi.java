package tr.com.mkk.mks.rest.api.v1.db.service;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.*;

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
import tr.com.mkk.mks.rest.api.v1.db.model.DibsTradeRequest;
import tr.com.mkk.mks.rest.api.v1.model.GenericError;
import tr.com.mkk.mks.rest.api.v1.model.MkkFaultResponse;
import tr.com.mkk.mks.rest.api.v1.model.MkkResponse;
import tr.com.mkk.mks.rest.api.v1.model.ResponseHeader;

@Path("db")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class DibsTradeApi {
	@POST
	@Path("/dibs-trade")
	@Consumes({ MediaType.APPLICATION_JSON })
	@Produces({ MediaType.APPLICATION_JSON })
	@Operation(summary = "DİBS ALIM SATIM SERVİSİ", description = "Dibs Alım Satım Servisi", tags = {"DB Services" })
	@ApiResponses(value = {
	@ApiResponse(responseCode = "200", description = "Successfully retrieved the response", content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = MkkResponse.class))),
	@ApiResponse(responseCode = "400", description = "Bad Request", content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = GenericError.class))),
	@ApiResponse(responseCode = "500", description = "Error", content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = MkkFaultResponse.class))) })
	public @Valid @NotNull Response dibsTrade(@Valid @NotNull @Parameter(in = ParameterIn.DEFAULT, description = "", required = true) DibsTradeRequest message) {

		Response response = null;
		ResponseHeader responseHeader = new ResponseHeader();
		MkkResponse mkkResponse = new MkkResponse();
		

		try {
			String requestMessage = new Gson().toJson(message);

			SP messageSP = ApiUtil.createMessage(message.getRequestHeader(), responseHeader, requestMessage, ApiType.DB_DIBS_TRANSFER_API);

			SP spin = new SP(messageSP);
			spin.setServiceName(MksServiceEnum.OI_DIBS_CREATE_TRADE);

			spin.put(PARAM_KEY_MBR_ID, message.getMemberCode());
			spin.put(PARAM_KEY_MBR_ACC_NO, message.getTradeAccNo());
			spin.put(PARAM_KEY_INV_ACC_NO, message.getInvestorAccNo());
			spin.put(PARAM_KEY_ISIN_CODE, message.getIsin());
			spin.put(PARAM_KEY_AS_FLAG, message.getTradeType());
			spin.put(PARAM_KEY_OPER_TYPE, message.getProcessType());
			spin.put(PARAM_KEY_AMOUNT, message.getAmount());
			spin.put(PARAM_KEY_DESC, message.getExplanation());
			spin.put(PARAM_KEY_MIC_CODE,"XIST");
			spin.put(PARAM_KEY_ADD_DEF_CODE,"A");
			spin.put(PARAM_KEY_ORDER_INDEX, "1");

			ServiceExecuter.executeOIInNewTx(spin);

			response = Response.ok().entity(ApiUtil.getMkkResponse(responseHeader, null)).build();

		} catch (KSPException e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			mkkResponse = ApiUtil.getMkkResponse(responseHeader, e);
			response = Response.ok().entity(mkkResponse).build();
		} catch (Exception e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			MkkFaultResponse fault = ApiUtil.getMkkFaultResponse(responseHeader, e);
			response = Response.serverError().entity(fault).build();
		} finally {
			ApiUtil.updateMessage(responseHeader.getMessageId(), responseHeader.getSenderReference(), response,	ApiType.DB_DIBS_TRANSFER_API);
		}
		return response;
	}

}
