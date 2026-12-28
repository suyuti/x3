package tr.com.mkk.mks.rest.api.v1.bist.group.service;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TITLE;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TAX_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SHORT_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LONG_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CODE_LIST;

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
import tr.com.mkk.mks.rest.api.v1.bist.group.model.QueryInfo;
import tr.com.mkk.mks.rest.api.v1.bist.group.model.CodeQueryRequest;
import tr.com.mkk.mks.rest.api.v1.bist.group.model.CodeQueryResponse;
import tr.com.mkk.mks.rest.api.v1.model.GenericError;
import tr.com.mkk.mks.rest.api.v1.model.MkkFaultResponse;
import tr.com.mkk.mks.rest.api.v1.model.MkkResponse;
import tr.com.mkk.mks.rest.api.v1.model.ResponseHeader;

@Path("bist-group")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class CodeQueryApi {

	@POST
	@Path("/code-query")
	@Consumes({ "application/json" })
	@Produces({ "application/json" })
	@Operation(summary = "Code Query Service", description = "Kod Sorgulama Servisi", tags = { "BIST GROUP" })
	@ApiResponses(value = {
	@ApiResponse(responseCode = "200", description = "Successfully retrieved the response", content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = CodeQueryResponse.class))),
	@ApiResponse(responseCode = "400", description = "Bad Request", content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = GenericError.class))),
	@ApiResponse(responseCode = "500", description = "Error", content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = MkkFaultResponse.class))) })
	public @Valid @NotNull Response codeQuery(@Valid @NotNull @Parameter(in = ParameterIn.DEFAULT, description = "", required = true) CodeQueryRequest message) {

		Response response = null;
		ResponseHeader responseHeader = new ResponseHeader();
		CodeQueryResponse codeQueryResponse = new CodeQueryResponse();

		try {
			String requestMessage = new Gson().toJson(message);

			SP messageSP = ApiUtil.createMessage(message.getRequestHeader(), responseHeader, requestMessage, ApiType.CODE_QUERY_API);
			SP spIn = new SP(messageSP);

			spIn.setServiceName(MksServiceEnum.OI_MKK_CODE_QUERY);
			spIn.put(PARAM_KEY_TITLE, message.getTitle());
			spIn.put(PARAM_KEY_TAX_NO, message.getTaxNo());
			spIn.put(PARAM_KEY_SHORT_CODE, message.getShortCode());
			spIn.put(PARAM_KEY_LONG_CODE, message.getLongCode());

			SP spout = ServiceExecuter.executeOIInNewTx(spIn);

			codeQueryResponse.setResponseHeader(responseHeader);
			codeQueryResponse.setResponse(ApiUtil.getResponseType(null));
			QueryInfo info = new QueryInfo();
			info.setTaxNo(spout.getAsStringNotFound(PARAM_KEY_CODE_LIST, 0, PARAM_KEY_TAX_NO));
			info.setTitle(spout.getAsStringNotFound(PARAM_KEY_CODE_LIST, 0, PARAM_KEY_TITLE));
			info.setShortCode(spout.getAsStringNotFound(PARAM_KEY_CODE_LIST, 0, PARAM_KEY_SHORT_CODE));
			info.setLongCode(spout.getAsStringNotFound(PARAM_KEY_CODE_LIST, 0, PARAM_KEY_LONG_CODE));

			codeQueryResponse.setQueryInfo(info);

			response = Response.ok().entity(codeQueryResponse).build();

		} catch (KSPException e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			MkkResponse mkkResponse = ApiUtil.getMkkResponse(responseHeader, e);
			response = Response.ok().entity(mkkResponse).build();

		} catch (Exception e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			MkkFaultResponse fault = ApiUtil.getMkkFaultResponse(responseHeader, e);
			response = Response.serverError().entity(fault).build();

		} finally {
			ApiUtil.updateMessage(responseHeader.getMessageId(), responseHeader.getSenderReference(), response,	ApiType.CODE_QUERY_API);
		}

		return response;

	}
}
