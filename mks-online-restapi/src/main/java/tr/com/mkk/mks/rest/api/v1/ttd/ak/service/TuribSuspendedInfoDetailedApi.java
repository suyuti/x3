package tr.com.mkk.mks.rest.api.v1.ttd.ak.service;


import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LD_MBR_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BRANCH_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EC_START_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EC_END_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TABLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PAGE_KEY;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LD_MBR_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BRANCH_CODE_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BRANCH_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EC_BRANCH_SUSPENDED_END_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EC_BRANCH_SUSPENDED_START_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IS_LAST_PAGE;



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
import tr.com.mkk.mks.rest.api.v1.model.ResponseHeader;
import tr.com.mkk.mks.rest.api.v1.ttd.ak.model.TuribSuspendedInfosDetailedRequest;
import tr.com.mkk.mks.rest.api.v1.ttd.ak.model.TuribSuspendedInfosDetailedResponse;
import tr.com.mkk.mks.rest.api.v1.ttd.ak.model.TuribSuspendedListInfo;

@Path("ttd/ak")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class TuribSuspendedInfoDetailedApi {

	@POST
	@Path("/suspended-infos-detailed")
	@Consumes({ "application/json" })
	@Produces({ "application/json" })
	@Operation(summary = "Turib Suspended Infos Detailed Service", description = "Lisanslı depoların askıya alınma bilgilerinin döndüğü online entegrasyon REST servisidir.", tags = { "TTD UPAK-SPAK" })
	@ApiResponses(value = {
					@ApiResponse(responseCode = "200", description = "Successfully retrieved the response", content = @Content(mediaType = "application/json", schema = @Schema(implementation = TuribSuspendedInfosDetailedResponse.class))),
					@ApiResponse(responseCode = "400", description = "Bad Request", content = @Content(mediaType = "application/json", schema = @Schema(implementation = GenericError.class))),
					@ApiResponse(responseCode = "500", description = "Error", content = @Content(mediaType = "application/json", schema = @Schema(implementation = MkkFaultResponse.class))) })
	public @Valid @NotNull Response getSuspendedDetailedInfos( @Valid @NotNull @Parameter(in = ParameterIn.DEFAULT, description = "", required = true) TuribSuspendedInfosDetailedRequest request) {

		Response response = null;
		ResponseHeader responseHeader = new ResponseHeader();
		TuribSuspendedInfosDetailedResponse turibSuspendedInfosDetailedResponse = new TuribSuspendedInfosDetailedResponse();
		try {
			String requestMessage = new Gson().toJson(request);
			ApiUtil.createMessage(
							request.getRequestHeader(),
							responseHeader,
							requestMessage,
							ApiType.OE_LD_SUSPENDED_INFOS_DETAILED_API);
			
			turibSuspendedInfosDetailedResponse.setResponseHeader(responseHeader);
			turibSuspendedInfosDetailedResponse.setResponse(ApiUtil.getResponseType(null));		
			
			SP serviceSP = new SP();
			serviceSP.setServiceName(MksServiceEnum.TURIB_GET_OE_TURIB_LD_SUSPENDED_INFOS_DETAILED);
			serviceSP.put(PARAM_KEY_LD_MBR_CODE,   request.getLdMemberCode());
			serviceSP.put(PARAM_KEY_BRANCH_CODE,   request.getBranchCode());
			serviceSP.put(PARAM_KEY_PAGE_KEY,      request.getPageKey());
			SP spOut = ServiceExecuter.execute(serviceSP);

			List<TuribSuspendedListInfo> featureList = new ArrayList<>();

			for (int i = 0; i < spOut.getSize(PARAM_KEY_TABLE); i++) {
				TuribSuspendedListInfo featureListItem = new TuribSuspendedListInfo();

				featureListItem.setLdMemberCode(    spOut.getAsString(PARAM_KEY_TABLE, i, PARAM_KEY_LD_MBR_CODE));
				featureListItem.setLdMemberDesc(    spOut.getAsString(PARAM_KEY_TABLE, i, PARAM_KEY_LD_MBR_DESC));
				featureListItem.setBranchCode(      spOut.getAsString(PARAM_KEY_TABLE, i, PARAM_KEY_BRANCH_CODE));
				featureListItem.setBranchName(      spOut.getAsString(PARAM_KEY_TABLE, i, PARAM_KEY_BRANCH_CODE_NAME));
				featureListItem.setBranchStatus(    spOut.getAsString(PARAM_KEY_TABLE, i, PARAM_KEY_BRANCH_OP_STAT));
				featureListItem.setLicenceStartDate(spOut.getAsString(PARAM_KEY_TABLE, i, PARAM_KEY_EC_BRANCH_SUSPENDED_START_DATE));
				featureListItem.setLicenceEndDate(  spOut.getAsString(PARAM_KEY_TABLE, i, PARAM_KEY_EC_BRANCH_SUSPENDED_END_DATE));
				featureListItem.setEcStartDate(     spOut.getAsString(PARAM_KEY_TABLE, i, PARAM_KEY_EC_START_DATE));
				featureListItem.setEcEndDate(       spOut.getAsString(PARAM_KEY_TABLE, i, PARAM_KEY_EC_END_DATE));		
			
				featureList.add(featureListItem);
			}
			turibSuspendedInfosDetailedResponse.setLdSuspendedList(featureList);
			turibSuspendedInfosDetailedResponse.setPageKey(spOut.getAsString(PARAM_KEY_PAGE_KEY));
			turibSuspendedInfosDetailedResponse.setIsLastPage(spOut.getAsString(PARAM_KEY_IS_LAST_PAGE).equals("1"));

			response = Response.ok().entity(turibSuspendedInfosDetailedResponse).build();
		} catch (KSPException e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			turibSuspendedInfosDetailedResponse.setResponseHeader(responseHeader);
			turibSuspendedInfosDetailedResponse.setResponse(ApiUtil.getResponseType(e));
			turibSuspendedInfosDetailedResponse.setLdSuspendedList(new ArrayList<>());
			response = Response.ok().entity(turibSuspendedInfosDetailedResponse).build();
		} catch (Exception e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			MkkFaultResponse fault = ApiUtil.getMkkFaultResponse(responseHeader, e);
			response = Response.serverError().entity(fault).build();
		} finally {
			ApiUtil.updateMessage(responseHeader.getMessageId(), responseHeader.getSenderReference(), response, ApiType.OE_LD_SUSPENDED_INFOS_DETAILED_API);
		}
		return response;
	}
}
