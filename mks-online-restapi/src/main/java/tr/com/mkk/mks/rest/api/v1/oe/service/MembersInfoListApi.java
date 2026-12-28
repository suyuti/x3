package tr.com.mkk.mks.rest.api.v1.oe.service;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.*;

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
import tr.com.mkk.mks.rest.api.v1.model.MkkResponse;
import tr.com.mkk.mks.rest.api.v1.model.ResponseHeader;
import tr.com.mkk.mks.rest.api.v1.oe.model.MembersInfo;
import tr.com.mkk.mks.rest.api.v1.oe.model.MembersInfoRequest;
import tr.com.mkk.mks.rest.api.v1.oe.model.MembersInfoResponse;

@Path("oe")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class MembersInfoListApi {

	@POST
	@Path("/members-info-list")
	@Consumes({ "application/json" })
	@Produces({ "application/json" })
	@Operation(summary = "Get Members Info List For API", description = "Üye Bilgi Listesi Servisi", tags = { "OE Services" })
	@ApiResponses(value = {
	@ApiResponse(responseCode = "200", description = "Successfully retrieved the response", content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = MembersInfoResponse.class))),
	@ApiResponse(responseCode = "400", description = "Bad Request", content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = GenericError.class))),
	@ApiResponse(responseCode = "500", description = "Error", content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = MkkFaultResponse.class))) })
	public @Valid @NotNull Response membersList(@Valid @NotNull @Parameter(in = ParameterIn.DEFAULT, description = "", required = true) MembersInfoRequest message) {

		Response response = null;
		ResponseHeader responseHeader = new ResponseHeader();
		MembersInfoResponse getMembersResponse = new MembersInfoResponse();

		try {
			String requestMessage = new Gson().toJson(message);

			SP messageSP = ApiUtil.createMessage(message.getRequestHeader(), responseHeader, requestMessage, ApiType.GET_MEMBERS_FOR_API);
			SP spIn = new SP(messageSP);
			spIn.setServiceName(MksServiceEnum.OI_GET_MEMBERS_FOR_API_CONNECT);

			SP spout = ServiceExecuter.executeOIInNewTx(spIn);

			if (spout.isTotallyEmpty()) {
				throw new KSPException(ErrorConstants.BS040_errorCode, "Kayıt bulunamamıştır.");
			}

			List<MembersInfo> memberInfoList = new ArrayList<MembersInfo>();

			for (int i = 0; i < spout.getSize(PARAM_KEY_MEMBER_LIST); i++) {
				MembersInfo membersInfo = new MembersInfo();
				membersInfo.setKeyCode(spout.getAsStringNotFound(PARAM_KEY_MEMBER_LIST, i, PARAM_KEY_CODE));
				membersInfo.setTitle(spout.getAsStringNotFound(PARAM_KEY_MEMBER_LIST, i, PARAM_KEY_TITLE));
				membersInfo.setCountry(spout.getAsStringNotFound(PARAM_KEY_MEMBER_LIST, i, PARAM_KEY_COUNTRY));
				membersInfo.setaloMkk(spout.getAsStringNotFound(PARAM_KEY_MEMBER_LIST, i, PARAM_KEY_ALO_MKK_CODE));
				memberInfoList.add(membersInfo);
			}

			getMembersResponse.setMembersInfoList(memberInfoList);
			getMembersResponse.setResponseHeader(responseHeader);
			getMembersResponse.setResponse(ApiUtil.getResponseType(null));
			response = Response.ok().entity(getMembersResponse).build();

		} catch (KSPException e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			MkkResponse mkkResponse = ApiUtil.getMkkResponse(responseHeader, e);
			response = Response.ok().entity(mkkResponse).build();

		} catch (Exception e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			MkkFaultResponse fault = ApiUtil.getMkkFaultResponse(responseHeader, e);
			response = Response.serverError().entity(fault).build();

		} finally {
			ApiUtil.updateMessage(responseHeader.getMessageId(), responseHeader.getSenderReference(), response,	ApiType.GET_MEMBERS_FOR_API);
		}
		return response;

	}
}
