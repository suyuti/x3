package tr.com.mkk.mks.rest.api.v1.th.service;

import static tr.com.mkk.ksp.common.intface.KSPConstants.ORDER_INDEX_1;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_REFERENCE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_USER_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEND_OR_RECEIVE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_INDEX;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MERNIS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TAX_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INVESTOR_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REG_NO;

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
import tr.com.mkk.mks.rest.api.v1.model.MkkResponse;
import tr.com.mkk.mks.rest.api.v1.model.ResponseHeader;
import tr.com.mkk.mks.rest.api.v1.th.model.ValidateAccountInfo;
import tr.com.mkk.mks.rest.api.v1.th.model.ValidateAccountRequest;
import tr.com.mkk.mks.rest.api.v1.th.model.ValidateAccountResponse;

@Path("th")
public class ValidateAccountApi {

	@POST
	@Path("/validate-account")
	@Consumes(MediaType.APPLICATION_JSON)
	@Produces(MediaType.APPLICATION_JSON)
	@Operation(summary = "Account Operations Service", description = "Hesap Doğrulama Servisi", tags = { "ValidateAccount" })
	@ApiResponses(value = {
	@ApiResponse(responseCode = "200", description = "Successfully retrieved the response", content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = ValidateAccountResponse.class))),
	@ApiResponse(responseCode = "400", description = "Bad Request", content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = GenericError.class))),
	@ApiResponse(responseCode = "500", description = "Error", content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = MkkFaultResponse.class))) })
	public @Valid @NotNull Response validateAccount(@Valid @NotNull @Parameter(in = ParameterIn.DEFAULT, description = "", required = true) ValidateAccountRequest message) {
		Response response = null;
		ResponseHeader responseHeader = new ResponseHeader();
		ValidateAccountResponse validateAccountResponse = new ValidateAccountResponse();

		try {
			String requestMessage = new Gson().toJson(message);

			SP messageSP = ApiUtil.createMessage(message.getRequestHeader(), responseHeader, requestMessage, ApiType.VALIDATE_ACCOUNT_API);

			SP spin = new SP(messageSP);
			spin.setServiceName(MksServiceEnum.OI_VALIDATE_ACCOUNT);

			spin.put(PARAM_KEY_SENDER_REFERENCE, message.getRequestHeader().getSenderReference());
			spin.put(PARAM_KEY_SENDER_MEMBER, message.getRequestHeader().getSenderMember());
			spin.put(PARAM_KEY_SENDER, message.getRequestHeader().getSender());
			spin.put(PARAM_KEY_MEMBER_ID, message.getInstCode());
			spin.put(PARAM_KEY_ACC_NO, message.getInvsAccNo());
			spin.put(PARAM_KEY_USER_TYPE, "W");
			spin.put(PARAM_KEY_SEND_OR_RECEIVE,"S");
			spin.put(PARAM_KEY_ORDER_INDEX, ORDER_INDEX_1);
			
			if(message.getIdentityNumber() != null) {
				spin.put(PARAM_KEY_MERNIS, message.getIdentityNumber());
			}
			if(message.getTaxIdentityNo() != null) {
				spin.put(PARAM_KEY_TAX_NO, message.getTaxIdentityNo());
			}
			
			SP spout = ServiceExecuter.executeOIInNewTx(spin);
			List<ValidateAccountInfo> list = new ArrayList<ValidateAccountInfo>();
			for (int i = 0; i < spout.getSize(PARAM_KEY_INVESTOR_LIST); i++) {
				ValidateAccountInfo info = new ValidateAccountInfo();
				info.setRegNo((spout.getAsStringNotFound(PARAM_KEY_INVESTOR_LIST, i, PARAM_KEY_REG_NO)));
				list.add(info);
			}

			validateAccountResponse.setInvestorList(list);
			validateAccountResponse.setResponseHeader(responseHeader);
			validateAccountResponse.setResponse(ApiUtil.getResponseType(null));

			response = Response.ok().entity(validateAccountResponse).build();

		} catch (KSPException e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			MkkResponse mkkResponse = ApiUtil.getMkkResponse(responseHeader, e);
			response = Response.ok().entity(mkkResponse).build();
		} catch (Exception e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			MkkFaultResponse fault = ApiUtil.getMkkFaultResponse(responseHeader, e);
			response = Response.serverError().entity(fault).build();
		} finally {
			ApiUtil.updateMessage(responseHeader.getMessageId(), responseHeader.getSenderReference(), response,	ApiType.VALIDATE_ACCOUNT_API);
		}
		return response;
	}
}
