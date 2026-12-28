package tr.com.mkk.mks.rest.api.v1.us.service;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_REFERENCE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TCKN_OR_VKN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AK_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LD_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BRANCH_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CUSTODY_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CANCEL_REF_NO;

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
import tr.com.mkk.mks.rest.api.v1.us.model.NewEcCancellationServiceRequest;
import tr.com.mkk.mks.rest.api.v1.us.model.NewEcCancellationServiceResponse;
import tr.com.mkk.mks.rest.api.v1.model.GenericError;
import tr.com.mkk.mks.rest.api.v1.model.MkkFaultResponse;
import tr.com.mkk.mks.rest.api.v1.model.ResponseHeader;

@Path("us")
public class NewEcCancellationApi {

	@POST
	@Path("/new-ec-cancellation")
	@Consumes(MediaType.APPLICATION_JSON)
	@Produces(MediaType.APPLICATION_JSON)
	@Operation(summary = "New Ec Cancellation Request Service", description = "NewEcCancellation - Elüs İptal İlk Giriş", tags = { "Elus" })
	@ApiResponses(value = {
					@ApiResponse(responseCode = "200", description = "Successfully retrieved the response", content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = NewEcCancellationServiceResponse.class))),
					@ApiResponse(responseCode = "400", description = "Bad Request", content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = GenericError.class))),
					@ApiResponse(responseCode = "500", description = "Error", content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = MkkFaultResponse.class))) })
	public @Valid @NotNull Response newEcCancellation(
					@Valid @NotNull @Parameter(in = ParameterIn.DEFAULT, description = "", required = true) NewEcCancellationServiceRequest message) {
		Response response = null;
		ResponseHeader responseHeader = new ResponseHeader();
		NewEcCancellationServiceResponse newEcCancellationServiceResponse  = new NewEcCancellationServiceResponse();

		try {
			String requestMessage = new Gson().toJson(message);

			SP messageSP = ApiUtil.createMessage(message.getRequestHeader(), responseHeader, requestMessage, ApiType.ELUS_NEW_CANCEL_AK_OE_SERVICE_API);

			SP spin = new SP(messageSP);
			spin.setServiceName(MksServiceEnum.OI_ELUS_US30_CANCEL);
			spin.put(PARAM_KEY_SENDER_REFERENCE, message.getRequestHeader().getSenderReference());
			spin.put(PARAM_KEY_SENDER_MEMBER,    message.getRequestHeader().getSenderMember());
			spin.put(PARAM_KEY_SENDER,           message.getRequestHeader().getSender());
			spin.put(PARAM_KEY_TCKN_OR_VKN,              message.getDepositMernisTaxNo());
			spin.put(PARAM_KEY_AK_MBR_ID,                message.getInstCode());
			spin.put(PARAM_KEY_ACC_NO,                   message.getInvsAccNo());
			spin.put(PARAM_KEY_LD_MBR_ID,                message.getLwMemberCode());
			spin.put(PARAM_KEY_BRANCH_CODE,              message.getLwBranchCode());
			spin.put(PARAM_KEY_ISIN,                     message.getIsin());
			spin.put(PARAM_KEY_CUSTODY_TYPE,             message.getCustodyType());
			spin.put(PARAM_KEY_AMOUNT,                   message.getAmount());
			spin.put(PARAM_KEY_ADD_DEF_CODE,             message.getSecAddDefCode());
			SP spOut = ServiceExecuter.executeOIInNewTx(spin);

			newEcCancellationServiceResponse.setResponseHeader(responseHeader);
			newEcCancellationServiceResponse.setResponse(ApiUtil.getResponseType(null));
			newEcCancellationServiceResponse.setReferenceNo(spOut.getAsStringNotFound(PARAM_KEY_CANCEL_REF_NO));
			
			response = Response.ok().entity(newEcCancellationServiceResponse).build();

		} catch (KSPException e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			newEcCancellationServiceResponse.setResponseHeader(responseHeader);
			newEcCancellationServiceResponse.setResponse(ApiUtil.getResponseType(e));
			response = Response.ok().entity(newEcCancellationServiceResponse).build();
		} catch (Exception e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			MkkFaultResponse fault = ApiUtil.getMkkFaultResponse(responseHeader, e);
			response = Response.serverError().entity(fault).build();
		} finally {
			ApiUtil.updateMessage(responseHeader.getMessageId(), responseHeader.getSenderReference(), response, ApiType.ELUS_NEW_CANCEL_AK_OE_SERVICE_API);
		}
		return response;
	}
}
