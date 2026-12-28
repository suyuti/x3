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

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PROXY_UYE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PROXY_HESAP_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PROXY_SICIL_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PROXY_BAS_TARIH_ORIGINAL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PROXY_BIT_TARIH_ORIGINAL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PROXY_KONU_H;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PROXY_KONU_A;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PROXY_KONU_D;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PROXY_BAS_TARIH;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PROXY_BIT_TARIH;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PROXY_ACIKLAMA;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_INDEX;
import static tr.com.mkk.ksp.common.intface.KSPConstants.ORDER_INDEX_1;

import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;
import tr.com.mkk.mks.rest.api.util.ApiType;
import tr.com.mkk.mks.rest.api.util.ApiUtil;
import tr.com.mkk.mks.rest.api.v1.model.GenericError;
import tr.com.mkk.mks.rest.api.v1.model.MkkFaultResponse;
import tr.com.mkk.mks.rest.api.v1.model.MkkResponse;
import tr.com.mkk.mks.rest.api.v1.model.ResponseHeader;
import tr.com.mkk.mks.rest.api.v1.th.model.UpdateCancelProxyRequest;

@Path("th")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class UpdateCancelProxyApi {

	@POST
	@Path("/update-cancel-proxy")
	@Consumes({ "application/json" })
	@Produces({ "application/json" })
	@Operation(summary = "Update Cancel Proxy Service", description = "Vekil Güncelleme/İptal Servisi", tags = { "Investor" })
	@ApiResponses(value = {
	@ApiResponse(responseCode = "200", description = "Successfully retrieved the response", content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = MkkResponse.class))),
	@ApiResponse(responseCode = "400", description = "Bad Request", content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = GenericError.class))),
	@ApiResponse(responseCode = "500", description = "Error", content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = MkkFaultResponse.class))) })
	public @Valid @NotNull Response updateCancelProxy(@Valid @NotNull @Parameter(in = ParameterIn.DEFAULT, description = "", required = true) UpdateCancelProxyRequest message) {

		Response response = null;
		ResponseHeader responseHeader = new ResponseHeader();

		try {

			String requestMessage = new Gson().toJson(message);

			SP messageSP = ApiUtil.createMessage(message.getRequestHeader(), responseHeader, requestMessage, ApiType.UPDATE_CANCEL_PROXY_API);

			SP spIn = new SP(messageSP);

			spIn.put(PARAM_KEY_PROXY_UYE, message.getMemberCode());
			spIn.put(PARAM_KEY_PROXY_HESAP_NO, message.getAccountNumber());
			spIn.put(PARAM_KEY_PROXY_SICIL_NO, message.getProxyRegistryNumber());
			spIn.put(PARAM_KEY_PROXY_BAS_TARIH_ORIGINAL, message.getProxyStartDate());
			spIn.put(PARAM_KEY_PROXY_BIT_TARIH_ORIGINAL, message.getProxyExpiryDate());
			spIn.put(PARAM_KEY_PROXY_KONU_H,
					(message.getNewProxyReasonAccountOpening() != null
							? (message.getNewProxyReasonAccountOpening().equals(KSPConstants.EVET) ? "1" : "0")
							: ""));
			spIn.put(PARAM_KEY_PROXY_KONU_A,
					(message.getNewProxyReasonTrade() != null
							? (message.getNewProxyReasonTrade().equals(KSPConstants.EVET) ? "1" : "0")
							: ""));
			spIn.put(PARAM_KEY_PROXY_KONU_D,
					(message.getNewProxyReasonOther() != null
							? (message.getNewProxyReasonOther().equals(KSPConstants.EVET) ? "1" : "0")
							: ""));
			spIn.put(PARAM_KEY_PROXY_BAS_TARIH, message.getNewProxyStartDate());
			spIn.put(PARAM_KEY_PROXY_BIT_TARIH, (message.getNewProxyExpiryDate() != null && message.getNewProxyExpiryDate().isEmpty()) ? "00000000" : message.getNewProxyExpiryDate());
			spIn.put(PARAM_KEY_PROXY_ACIKLAMA, message.getProxyExplanation());
			spIn.put(PARAM_KEY_ORDER_INDEX, ORDER_INDEX_1);

			if (message.getProcessType().toString().equals("U")) // Update
				spIn.setServiceName(MksServiceEnum.OI_UPDATE_PROXY);
			else if (message.getProcessType().toString().equals("C")) // Delete
				spIn.setServiceName(MksServiceEnum.OI_DELETE_PROXY);
			
			ServiceExecuter.executeOIInNewTx(spIn);
			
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
			ApiUtil.updateMessage(responseHeader.getMessageId(), responseHeader.getSenderReference(), response, ApiType.UPDATE_CANCEL_PROXY_API);
		}

		return response;

	}

}
