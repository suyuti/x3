package tr.com.mkk.mks.rest.api.v1.tob.service;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MERNIS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TAX_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REFERENCE;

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
import tr.com.mkk.ksp.common.intface.KspServiceParamConstants;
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
import tr.com.mkk.mks.rest.api.v1.tob.model.ExportControlRequest;
import tr.com.mkk.mks.rest.api.v1.tob.model.ExportControlResponse;
import tr.com.mkk.mks.rest.api.v1.tob.model.ExportInfo;

@Path("tob")
public class ExportControlApi {
	@SuppressWarnings("unchecked")
	@POST
	@Path("/export-control")
	@Consumes(MediaType.APPLICATION_JSON)
	@Produces(MediaType.APPLICATION_JSON)
	@Operation(summary = "TOB Export Control", description = "TOB İhraç Formu Kontrol Servisi", tags = { "TOB" })
	@ApiResponses(value = {
	@ApiResponse(responseCode = "200", description = "Successfully retrieved the response", content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = ExportControlResponse.class))),
	@ApiResponse(responseCode = "400", description = "Bad Request", content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = GenericError.class))),
	@ApiResponse(responseCode = "500", description = "Error", content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = MkkFaultResponse.class))) })
	public @Valid @NotNull Response exportControl(@Valid @NotNull @Parameter(in = ParameterIn.DEFAULT, description = "", required = true) ExportControlRequest message) {
		Response response = null;
		ResponseHeader responseHeader = new ResponseHeader();
		ExportControlResponse exportInfoResponse = new ExportControlResponse();

		try {
			String requestMessage = new Gson().toJson(message);
			SP messageSP = ApiUtil.createMessage(message.getRequestHeader(), responseHeader, requestMessage, ApiType.EXPORT_CONTROL_API);

			SP spin = new SP(messageSP);
			spin.setServiceName(MksServiceEnum.OI_TOB_EC_EXPORT_CONTROL);

			spin.put(PARAM_KEY_MERNIS, message.getIdentity());
			spin.put(PARAM_KEY_TAX_NO, message.getTaxNo());
			spin.put(PARAM_KEY_REFERENCE, message.getElusExportReference());
			SP spout = ServiceExecuter.executeOIInNewTx(spin);

			List<ExportInfo> exportInfoList = new ArrayList<>();

			if (spout.existsKey(KspServiceParamConstants.SERVICE_PARAM_REQUEST_EXPORT)) {

				@SuppressWarnings("rawtypes")
				ArrayList resultList = spout.getAsObject(KspServiceParamConstants.SERVICE_PARAM_REQUEST_EXPORT,
						ArrayList.class);

				for (int i = 0; i < resultList.size(); i++) {
					HashMap<String, String> row = (HashMap<String, String>) resultList.get(i);

					ExportInfo exportInfo = new ExportInfo();

					exportInfo.setMernis(row.get(KspServiceParamConstants.SERVICE_KEY_MERNIS));
					exportInfo.setTaxNo(row.get(KspServiceParamConstants.SERVICE_KEY_TAX_NO));
					exportInfo.setElusExportReference(row.get(KspServiceParamConstants.SERVICE_KEY_ELUS_EXPORT_REFERENCE));
					exportInfo.setNameSurnameTitle(row.get(KspServiceParamConstants.SERVICE_KEY_NAME_SURNAME_TITLE));
					exportInfo.setIsin(row.get(KspServiceParamConstants.SERVICE_KEY_ISIN));
					exportInfo.setIsinDesc(row.get(KspServiceParamConstants.SERVICE_KEY_ISIN_DESC));
					exportInfo.setSecType(row.get(KspServiceParamConstants.SERVICE_KEY_SEC_TYPE));
					exportInfo.setHarvestPeriod(row.get(KspServiceParamConstants.SERVICE_KEY_HARVEST_PERIOD));
					exportInfo.setLastDepositDate(row.get(KspServiceParamConstants.SERVICE_KEY_LAST_DEPOSIT_DATE));
					exportInfo.setExportAmount(row.get(KspServiceParamConstants.SERVICE_KEY_EXPORT_AMOUNT));
					exportInfo.setMemberCode(row.get(KspServiceParamConstants.SERVICE_KEY_MEMBER_CODE));
					exportInfo.setMemberTitle(row.get(KspServiceParamConstants.SERVICE_KEY_MEMBER_TITLE));
					exportInfo.setAccountNo(row.get(KspServiceParamConstants.SERVICE_KEY_ACCOUNT_NO));
					exportInfo.setAccountJointType(row.get(KspServiceParamConstants.SERVICE_KEY_ACCOUNT_JOINT_TYPE));
					exportInfo.setExportDate(row.get(KspServiceParamConstants.SERVICE_KEY_EXPORT_DATE));

					exportInfoList.add(exportInfo);
				}
			}
			exportInfoResponse.setResponseHeader(responseHeader);
			exportInfoResponse.setResponse(ApiUtil.getResponseType(null));
			exportInfoResponse.setExportInfo(exportInfoList);
			response = Response.ok().entity(exportInfoResponse).build();
		} catch (KSPException e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			MkkResponse mkkResponse = ApiUtil.getMkkResponse(responseHeader, e);
			response = Response.ok().entity(mkkResponse).build();
		} catch (Exception e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			MkkFaultResponse fault = ApiUtil.getMkkFaultResponse(responseHeader, e);
			response = Response.serverError().entity(fault).build();
		} finally {
			ApiUtil.updateMessage(responseHeader.getMessageId(), responseHeader.getSenderReference(), response,	ApiType.EXPORT_CONTROL_API);
		}
		return response;
	}
}
