package tr.com.mkk.mks.rest.api.v1.tvs.service;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IDENTITY_NUMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ACC_NO;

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
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;
import tr.com.mkk.mks.rest.api.util.ApiType;
import tr.com.mkk.mks.rest.api.util.ApiUtil;
import tr.com.mkk.mks.rest.api.v1.model.GenericError;
import tr.com.mkk.mks.rest.api.v1.model.MkkFaultResponse;
import tr.com.mkk.mks.rest.api.v1.model.ResponseHeader;
import tr.com.mkk.mks.rest.api.v1.tvs.model.AccountInfo;
import tr.com.mkk.mks.rest.api.v1.tvs.model.AccountListByMernisRequest;
import tr.com.mkk.mks.rest.api.v1.tvs.model.AccountListByMernisResponse;

@Path("tvs")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class AccountListByMernisApi {

	@POST
	@Path("/account-list-by-mernis")
	@Consumes({ "application/json" })
	@Produces({ "application/json" })
	@Operation(summary = "AccountListByMernis Service", description = "YTM - Hesap Listesi Sorgulama Servisi", tags = { "YTM" })
	@ApiResponses(value = {
	@ApiResponse(responseCode = "200", description = "Successfully retrieved the response", content = @Content(mediaType = "application/json", schema = @Schema(implementation = AccountListByMernisResponse.class))),
	@ApiResponse(responseCode = "400", description = "Bad Request", content = @Content(mediaType = "application/json", schema = @Schema(implementation = GenericError.class))),
	@ApiResponse(responseCode = "500", description = "Error", content = @Content(mediaType = "application/json", schema = @Schema(implementation = MkkFaultResponse.class))) })
	public @Valid @NotNull Response accountListByMernis(@Valid @NotNull @Parameter(in = ParameterIn.DEFAULT, description = "", required = true) AccountListByMernisRequest message) {

		Response response = null;
		ResponseHeader responseHeader = new ResponseHeader();
		AccountListByMernisResponse accountListByMernisResponse = new AccountListByMernisResponse();
		try {

			String requestMessage = new Gson().toJson(message);
			SP messageSP = ApiUtil.createMessage(message.getRequestHeader(), responseHeader, requestMessage, ApiType.ACCOUNT_LIST_BY_MERNIS_API);

			SP spin = new SP(messageSP);
			spin.setServiceName(MksServiceEnum.ACCOUNT_LIST_BY_MERNIS);
			spin.put(PARAM_KEY_IDENTITY_NUMBER, message.getIdentityNumber());

			SP spOut = ServiceExecuter.executeOIInNewTx(spin);	
			List<AccountInfo> list = new ArrayList<AccountInfo>();
			
			if (spOut.getSize(PARAM_KEY_LIST) == 0)
				throw new KSPException(ErrorConstants.BS040_errorCode, " Kayıt bulunamamıştır.");
			
			for (int i = 0; i < spOut.getSize(PARAM_KEY_LIST); i++) {
				AccountInfo info = new AccountInfo();
				info.setAccountNumber(spOut.getAsStringNotFound(PARAM_KEY_LIST, i, PARAM_KEY_MBR_ACC_NO));
				info.setMbrId(spOut.getAsStringNotFound(PARAM_KEY_LIST, i, PARAM_KEY_MBR_ID));
				list.add(info);
			}
			accountListByMernisResponse.setAccountList(list);
			accountListByMernisResponse.setResponse(ApiUtil.getResponseType(null));
			accountListByMernisResponse.setResponseHeader(responseHeader);
			response = Response.ok().entity(accountListByMernisResponse).build();

		} catch (KSPException e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			accountListByMernisResponse.setResponseHeader(responseHeader);
			accountListByMernisResponse.setResponse(ApiUtil.getResponseType(e));
			response = Response.ok().entity(accountListByMernisResponse).build();

		} catch (Exception e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			MkkFaultResponse fault = ApiUtil.getMkkFaultResponse(responseHeader, e);
			response = Response.serverError().entity(fault).build();
		} finally {
			ApiUtil.updateMessage(responseHeader.getMessageId(), responseHeader.getSenderReference(), response,	ApiType.ACCOUNT_LIST_BY_MERNIS_API);
		}
		return response;
	}
}
