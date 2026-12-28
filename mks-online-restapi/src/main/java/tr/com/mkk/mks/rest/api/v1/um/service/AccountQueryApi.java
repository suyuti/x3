package tr.com.mkk.mks.rest.api.v1.um.service;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MASAK_SERVICES;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IDENTITY_NUMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TAX_IDENTITY_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACCOUNT_INFO_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACCOUNT_NUMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_TITLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RETURN_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RETURN_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_HESAP_DURUMU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORTAK_HESAP;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORTAKLIK_PAYI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_HESAP_ACILIS_TARIHI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_HESAP_KAPANIS_TARIHI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_SICIL_NUMARASI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ARACI_KURUM_VERGI_NUMARASI;

import java.util.ArrayList;
import java.util.Arrays;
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
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;
import tr.com.mkk.mks.rest.api.util.ApiType;
import tr.com.mkk.mks.rest.api.util.ApiUtil;
import tr.com.mkk.mks.rest.api.v1.model.GenericError;
import tr.com.mkk.mks.rest.api.v1.model.MkkFaultResponse;
import tr.com.mkk.mks.rest.api.v1.model.ResponseHeader;
import tr.com.mkk.mks.rest.api.v1.um.model.AccountInfo;
import tr.com.mkk.mks.rest.api.v1.um.model.AccountQueryRequest;
import tr.com.mkk.mks.rest.api.v1.um.model.AccountQueryResponse;


@Path("um")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2025-07-10T09:28:43.467516195Z[GMT]")
public class AccountQueryApi {

	/**
	 * @author fcephe
	 * @param message
	 * @return
	 */
	@POST
	@Path("/account-query")
	@Consumes({MediaType.APPLICATION_JSON})
	@Produces({MediaType.APPLICATION_JSON})
	@Operation(summary = "MASAK HESAP SORGULAMA SERVİSİ", description = "MASAK Hesap Sorgulama Servisi", tags = { "MASAK Services" })
	@ApiResponses(value = {
	@ApiResponse(responseCode = "200", description = "Successfully retrieved the response", content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = AccountQueryResponse.class))),
	@ApiResponse(responseCode = "400", description = "Bad Request", content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = GenericError.class))),
	@ApiResponse(responseCode = "500", description = "Error", content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = MkkFaultResponse.class))) })
	public @Valid @NotNull Response accountQuery(@Valid @NotNull @Parameter(in = ParameterIn.DEFAULT, description = "", required = true) AccountQueryRequest message) {

		Response response = null;
		ResponseHeader responseHeader = new ResponseHeader();
		AccountQueryResponse accountQueryResponse = new AccountQueryResponse();

		try {
			String requestMessage = new Gson().toJson(message);
			
			SP messageSP = ApiUtil.createMessage(message.getRequestHeader(), responseHeader, requestMessage, ApiType.UM_ACCOUNT_QUERY_API);

			SP spIn = new SP(messageSP);
			
			String authMember = CacheUtil.getGeneralParamByKeyCode(PARAM_KEY_MASAK_SERVICES, "MASAK").getKeyValue();
			List<String> authMemberList = Arrays.asList(authMember.trim().split(","));

			if (!authMemberList.contains(message.getRequestHeader().getSenderMember())) {
				throw new KSPException(ErrorConstants.Y350_errorCode, "Gönderilen üye kodu ile sorgulama yapılamamaktadır.");
			}

			spIn.setServiceName(MksServiceEnum.OI_GET_ACCOUNT_INFO_LIST);
			
			spIn.put(PARAM_KEY_IDENTITY_NUMBER, message.getIdentityNumber());
			spIn.put(PARAM_KEY_TAX_IDENTITY_NO, message.getTaxIdentityNo());

			SP spOut = ServiceExecuter.executeOIInNewTx(spIn);	
			List<AccountInfo> list = new ArrayList<AccountInfo>();
			for (int i = 0; i < spOut.getSize(PARAM_KEY_ACCOUNT_INFO_LIST); i++) {
				AccountInfo info = new AccountInfo();
				info.setMemberCode(spOut.getAsStringNotFound(PARAM_KEY_ACCOUNT_INFO_LIST, i, PARAM_KEY_MEMBER_CODE));
				info.setAccountNumber(spOut.getAsStringNotFound(PARAM_KEY_ACCOUNT_INFO_LIST, i, PARAM_KEY_ACCOUNT_NUMBER));
				info.setMemberTitle(spOut.getAsStringNotFound(PARAM_KEY_ACCOUNT_INFO_LIST, i, PARAM_KEY_MEMBER_TITLE));
				info.setAccStat(spOut.getAsStringNotFound(PARAM_KEY_ACCOUNT_INFO_LIST, i, PARAM_KEY_HESAP_DURUMU));
				info.setIsPartnerAccount(spOut.getAsStringNotFound(PARAM_KEY_ACCOUNT_INFO_LIST, i, PARAM_KEY_ORTAK_HESAP));
				info.setPartnerPct(spOut.getAsStringNotFound(PARAM_KEY_ACCOUNT_INFO_LIST, i, PARAM_KEY_ORTAKLIK_PAYI));
				info.setAccOpeningDate(spOut.getAsStringNotFound(PARAM_KEY_ACCOUNT_INFO_LIST, i, PARAM_KEY_HESAP_ACILIS_TARIHI));
				info.setAccClosingDate(spOut.getAsStringNotFound(PARAM_KEY_ACCOUNT_INFO_LIST, i, PARAM_KEY_HESAP_KAPANIS_TARIHI));
				info.setRegistryNumber(spOut.getAsStringNotFound(PARAM_KEY_ACCOUNT_INFO_LIST, i, PARAM_KEY_MKK_SICIL_NUMARASI));
				info.setTaxNo(spOut.getAsStringNotFound(PARAM_KEY_ACCOUNT_INFO_LIST, i,	PARAM_KEY_ARACI_KURUM_VERGI_NUMARASI));
				list.add(info);
			}
			accountQueryResponse.setAccountList(list);

			accountQueryResponse.setResponse(ApiUtil.getResponseType(
					spOut.getAsStringNotFound(PARAM_KEY_RETURN_CODE),
					spOut.getAsStringNotFound(PARAM_KEY_RETURN_DESC)));

			accountQueryResponse.setResponseHeader(responseHeader);
			response = Response.ok().entity(accountQueryResponse).build();

		} catch (KSPException e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			accountQueryResponse.setResponseHeader(responseHeader);
			accountQueryResponse.setResponse(ApiUtil.getResponseType(e));
			response = Response.ok().entity(accountQueryResponse).build();

		} catch (Exception e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			MkkFaultResponse fault = ApiUtil.getMkkFaultResponse(responseHeader, e);
			response = Response.serverError().entity(fault).build();
		} finally {
			ApiUtil.updateMessage(responseHeader.getMessageId(), responseHeader.getSenderReference(), response, ApiType.UM_ACCOUNT_QUERY_API);
		}
		return response;
	}
}
