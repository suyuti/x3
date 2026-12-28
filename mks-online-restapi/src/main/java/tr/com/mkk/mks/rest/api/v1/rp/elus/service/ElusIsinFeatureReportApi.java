package tr.com.mkk.mks.rest.api.v1.rp.elus.service;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LD_MBR_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BRANCH_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LAST_DEPOSIT_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PAGE_KEY;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TABLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_HARVERST_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CLASS_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_COMM_UNIT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_COMM_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_GROUP_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEC_TYPE_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEC_CLASS_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SUB_GROUP_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LD_MEMBER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_STOCK_CODE_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORIGIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IS_LAST_PAGE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEC_STAT;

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
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;
import tr.com.mkk.mks.rest.api.util.ApiType;
import tr.com.mkk.mks.rest.api.util.ApiUtil;
import tr.com.mkk.mks.rest.api.v1.model.GenericError;
import tr.com.mkk.mks.rest.api.v1.model.MkkFaultResponse;
import tr.com.mkk.mks.rest.api.v1.model.ResponseHeader;
import tr.com.mkk.mks.rest.api.v1.rp.elus.model.ElusIsinFeatureReportRequest;
import tr.com.mkk.mks.rest.api.v1.rp.elus.model.ElusIsinFeatureReportResponse;
import tr.com.mkk.mks.rest.api.v1.rp.elus.model.ElusIsinFeatureReportResponseInfo;



@Path("rp")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class ElusIsinFeatureReportApi {

	@POST
	@Path("/elus/isin-features")
	@Consumes({ "application/json" })
	@Produces({ "application/json" })
	@Operation(summary = "Elus Isin Feature Report Service", description = "Elus Isin Rapor Servisi", tags = {"Reports" })
	@ApiResponses(value = {
					@ApiResponse(responseCode = "200", description = "Successfully retrieved the response", content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = ElusIsinFeatureReportResponse.class))),
					@ApiResponse(responseCode = "400", description = "Bad Request", content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = GenericError.class))),
					@ApiResponse(responseCode = "500", description = "Error", content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = MkkFaultResponse.class))) })
	public @Valid @NotNull Response getElusIsinFeatureReport(
					@Valid @NotNull @Parameter(in = ParameterIn.DEFAULT, description = "", required = true) ElusIsinFeatureReportRequest message) {

		Response response = null;
		ResponseHeader responseHeader = new ResponseHeader();
		ElusIsinFeatureReportResponse reportResponse = new ElusIsinFeatureReportResponse();
		try {

			ApiUtil.createMessage(message.getRequestHeader(), responseHeader, new Gson().toJson(message),
							ApiType.ELUS_ISIN_FEATURE_REPORT_SERVICE_API);

			ApiUtil.callAccessControlAskForPrivilage(message.getRequestHeader().getSender(),
							message.getRequestHeader().getSenderMember(),
							ApiType.ELUS_ISIN_FEATURE_REPORT_SERVICE_API.getMsgType(),
							ApiType.ELUS_ISIN_FEATURE_REPORT_SERVICE_API.getMsgFunction());

			reportResponse.setResponseHeader(responseHeader);
			reportResponse.setResponse(ApiUtil.getResponseType(null));
			SP spin = new SP();
			spin.setServiceName(MksServiceEnum.ELUS_ISIN_FEATURE_REPORT);
			
			spin.put(PARAM_KEY_LD_MBR_CODE,       message.getLdMemberCode());
			spin.put(PARAM_KEY_BRANCH_CODE,       message.getBranchCode());
			spin.put(PARAM_KEY_ISIN,              message.getIsin());
			spin.put(PARAM_KEY_LAST_DEPOSIT_DATE, message.getLastDepositDate());
			spin.put(PARAM_KEY_PAGE_KEY,          Tools.defaultEmptyIfNull(message.getPageKey()));

			SP spOut = ServiceExecuter.execute(spin);

			List<ElusIsinFeatureReportResponseInfo> featureList = new ArrayList<>();

			for (int i = 0; i < spOut.getSize(PARAM_KEY_TABLE); i++) {
				ElusIsinFeatureReportResponseInfo featureListItem = new ElusIsinFeatureReportResponseInfo();

				featureListItem.setLastDepositDate(spOut.getAsString(PARAM_KEY_TABLE, i,PARAM_KEY_LAST_DEPOSIT_DATE));
				featureListItem.setHarvestDate(spOut.getAsString(    PARAM_KEY_TABLE, i,PARAM_KEY_HARVERST_DATE));
				featureListItem.setClassDesc(    spOut.getAsString(  PARAM_KEY_TABLE, i,PARAM_KEY_CLASS_DESC));
				featureListItem.setCommUnit(spOut.getAsString(       PARAM_KEY_TABLE, i,PARAM_KEY_COMM_UNIT));
				featureListItem.setCommDesc(spOut.getAsString(       PARAM_KEY_TABLE, i,PARAM_KEY_COMM_DESC));
				featureListItem.setBranchCode(spOut.getAsString(     PARAM_KEY_TABLE, i,PARAM_KEY_BRANCH_CODE));
				featureListItem.setGroupDesc(spOut.getAsString(      PARAM_KEY_TABLE, i,PARAM_KEY_GROUP_DESC));
				featureListItem.setSecTypeDesc(spOut.getAsString(    PARAM_KEY_TABLE, i,PARAM_KEY_SEC_TYPE_DESC));
				featureListItem.setSecClassCode(spOut.getAsString(   PARAM_KEY_TABLE, i,PARAM_KEY_SEC_CLASS_CODE));
				featureListItem.setSubGroupDesc(spOut.getAsString(   PARAM_KEY_TABLE, i,PARAM_KEY_SUB_GROUP_DESC));
				featureListItem.setIsin(spOut.getAsString(           PARAM_KEY_TABLE, i,PARAM_KEY_ISIN));
				featureListItem.setIsinDesc(spOut.getAsString(       PARAM_KEY_TABLE, i,PARAM_KEY_ISIN_DESC));
				featureListItem.setLdMemberCode(spOut.getAsString(   PARAM_KEY_TABLE, i,PARAM_KEY_LD_MEMBER_CODE));
				featureListItem.setStockCodeDesc(spOut.getAsString(  PARAM_KEY_TABLE, i,PARAM_KEY_STOCK_CODE_DESC));
				featureListItem.setOrigin(spOut.getAsString(         PARAM_KEY_TABLE, i,PARAM_KEY_ORIGIN));
				featureListItem.setSecStat(spOut.getAsString(        PARAM_KEY_TABLE, i,PARAM_KEY_SEC_STAT));

				featureList.add(featureListItem);
			}
			reportResponse.setElusIsinFeatureList(featureList);
			reportResponse.setPageKey(spOut.getAsString(PARAM_KEY_PAGE_KEY));
			reportResponse.setIsLastPage(spOut.getAsString(PARAM_KEY_IS_LAST_PAGE).equals("1"));

			response = Response.ok().entity(reportResponse).build();
			
		} catch (KSPException e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			reportResponse.setResponseHeader(responseHeader);
			reportResponse.setResponse(ApiUtil.getResponseType(e));
			reportResponse.setElusIsinFeatureList(new ArrayList<>());
			response = Response.ok().entity(reportResponse).build();
		} catch (Exception e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			MkkFaultResponse fault = ApiUtil.getMkkFaultResponse(responseHeader, e);
			response = Response.serverError().entity(fault).build();
		} finally {
			ApiUtil.updateMessage(responseHeader.getMessageId(), responseHeader.getSenderReference(), response,
							ApiType.ELUS_ISIN_FEATURE_REPORT_SERVICE_API);
		}
		return response;
	}
}
