package tr.com.mkk.mks.rest.api.v1.ttd.turib.service;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.*;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.*;
import java.util.ArrayList;
import java.util.HashMap;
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
import tr.com.mkk.mks.rest.api.v1.ttd.turib.model.EcTuribNotifyFirstDateOfIssueInfo;
import tr.com.mkk.mks.rest.api.v1.ttd.turib.model.ElusNotifyFirstDateOfIssueReturnRequest;
import tr.com.mkk.mks.rest.api.v1.ttd.turib.model.ElusNotifyFirstDateOfIssueReturnResponse;

@Path("ttd/turib")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class ElusNotifyFirstDateOfIssueReturnApi {

	@POST
	@Path("/notify-first-issue-date")
	@Consumes({ "application/json" })
	@Produces({ "application/json" })
	@Operation(summary = "ELUS Notify First Date Of Issue", description = "ELUS İlk İhraç Tarihi Bildirim Servisi", tags = { "TURIB" })
	@ApiResponses(value = {
	@ApiResponse(responseCode = "200", description = "Successfully retrieved the response", content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = ElusNotifyFirstDateOfIssueReturnResponse.class))),
	@ApiResponse(responseCode = "400", description = "Bad Request", content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = GenericError.class))),
	@ApiResponse(responseCode = "500", description = "Error", content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = MkkFaultResponse.class))) })
	public @Valid @NotNull Response elusNotifyFirstDateOfIssue(@Valid @NotNull @Parameter(in = ParameterIn.DEFAULT, description = "", required = true) ElusNotifyFirstDateOfIssueReturnRequest message) {

		Response response = null;
		ResponseHeader responseHeader = new ResponseHeader();
		ElusNotifyFirstDateOfIssueReturnResponse elusNotifyFirstDateOfIssueReturnResponse = new ElusNotifyFirstDateOfIssueReturnResponse();
		try {

			String requestMessage = new Gson().toJson(message);

			SP messageSP = ApiUtil.createMessage(message.getRequestHeader(), responseHeader, requestMessage, ApiType.ELUS_NOTIFY_FIRST_DATE_OF_ISSUE);
			SP spIn = new SP(messageSP);

			spIn.setServiceName(MksServiceEnum.OI_ELUS_EC_TURIB_NOTIFY_FIRST_DATE_OF_ISSUE);
			spIn.put(PARAM_KEY_ISIN, message.getNotifyFirstDateOfIssueInfo().getIsin());

			SP spout = ServiceExecuter.executeOIInNewTx(spIn);
			elusNotifyFirstDateOfIssueReturnResponse.setResponseHeader(responseHeader);
			elusNotifyFirstDateOfIssueReturnResponse.setResponse(ApiUtil.getResponseType(null));

			ArrayList<?> resultList = spout.existsAndNotBlank(QUERY_PARAM_EC_TURIB_NOTIFY_FIST_DATE_OF_ISSUE_INFO) ? spout.getAsObject(QUERY_PARAM_EC_TURIB_NOTIFY_FIST_DATE_OF_ISSUE_INFO, ArrayList.class) : new ArrayList<Object>();
			List<EcTuribNotifyFirstDateOfIssueInfo> ecTuribNotifyFirstDateOfIssueInfoList = new ArrayList<>();
			for (int i = 0; i < resultList.size(); i++) {
				@SuppressWarnings("unchecked")
				HashMap<String, String> row = (HashMap<String, String>) resultList.get(i);
				EcTuribNotifyFirstDateOfIssueInfo ecTuribNotifyFirstDateOfIssueInfoitem = new EcTuribNotifyFirstDateOfIssueInfo();
				ecTuribNotifyFirstDateOfIssueInfoitem.setIsin(row.get(QUERY_PARAM_ISIN));
				ecTuribNotifyFirstDateOfIssueInfoitem.setLastDepositDate(row.get(QUERY_PARAM_LAST_DEPOSIT_DATE));
				ecTuribNotifyFirstDateOfIssueInfoitem.setFirstIssueDate(row.get(QUERY_PARAM_FIRST_ISSUE_DATE));
				ecTuribNotifyFirstDateOfIssueInfoList.add(ecTuribNotifyFirstDateOfIssueInfoitem);

			}
			elusNotifyFirstDateOfIssueReturnResponse.setEcTuribNotifyFirstDateOfIssueInfoList(ecTuribNotifyFirstDateOfIssueInfoList);
			response = Response.ok().entity(elusNotifyFirstDateOfIssueReturnResponse).build();
		} catch (KSPException e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			MkkResponse mkkResponse = ApiUtil.getMkkResponse(responseHeader, e);
			response = Response.ok().entity(mkkResponse).build();

		} catch (Exception e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			MkkFaultResponse fault = ApiUtil.getMkkFaultResponse(responseHeader, e);
			response = Response.serverError().entity(fault).build();

		} finally {
			ApiUtil.updateMessage(responseHeader.getMessageId(), responseHeader.getSenderReference(), response,	ApiType.ELUS_NOTIFY_FIRST_DATE_OF_ISSUE);
		}

		return response;

	}
}
