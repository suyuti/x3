package tr.com.mkk.mks.rest.api.v1.us.ld.service;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.*;
import static tr.com.mkk.ksp.common.intface.KSPConstants.*;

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
import tr.com.mkk.mks.rest.api.v1.us.ld.model.NewExportRequest;
import tr.com.mkk.mks.rest.api.v1.us.ld.model.NewExportResponse;


@Path("us")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2025-04-15T09:28:43.467516195Z[GMT]")
public class NewExportApi {

	/**
	 * @author fcephe
	 * @param message
	 * @return
	 */
	@POST
	@Path("/ld-new-export")
	@Consumes({MediaType.APPLICATION_JSON})
	@Produces({MediaType.APPLICATION_JSON})
	@Operation(summary = "LİSANSLI DEPO İHRAÇ SERVİSİ", description = "Lisanslı Depo İhraç Servisi", tags = { "LD New Export Services" })
	@ApiResponses(value = {
	@ApiResponse(responseCode = "200", description = "Successfully retrieved the response", content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = NewExportResponse.class))),
	@ApiResponse(responseCode = "400", description = "Bad Request", content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = GenericError.class))),
	@ApiResponse(responseCode = "500", description = "Error", content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = MkkFaultResponse.class))) })
	public @Valid @NotNull Response newExport(@Valid @NotNull @Parameter(in = ParameterIn.DEFAULT, description = "", required = true) NewExportRequest message) {

		Response response = null;
		ResponseHeader responseHeader = new ResponseHeader();
		NewExportResponse newExportResponse = new NewExportResponse();

		try {
			String requestMessage = new Gson().toJson(message);

			SP messageSP = ApiUtil.createMessage(message.getRequestHeader(), responseHeader, requestMessage,
							ApiType.LD_NEW_EXPORT_API);
			
			SP spIn = new SP(messageSP);

			spIn.setServiceName(MksServiceEnum.OI_ELUS_NEW_EXPORT);
						
			spIn.put(PARAM_KEY_OP_START_MBR_ID, message.getLwMemberCode());
			spIn.put(PARAM_KEY_BRANCH_CODE, message.getLwBranchCode());
			spIn.put(PARAM_KEY_AK_MBR_ID, message.getInstCode());
			spIn.put(PARAM_KEY_ACC_NO, message.getInvsAccNo());
			spIn.put(PARAM_KEY_MERNIS_TAXNO, message.getDepositMernisTaxNo());
			spIn.put(PARAM_KEY_CUSTODY_TYPE, message.getCustodyType());
			spIn.put(PARAM_KEY_DEPOSIT_DATE, message.getDepositDate());
			spIn.put(PARAM_KEY_ISIN, message.getIsin());
			spIn.put(PARAM_KEY_REASON_OID, EIH);
			spIn.put(PARAM_KEY_AMOUNT, message.getAmount());
			spIn.put(PARAM_KEY_APP_FLAG, message.getAppFlag());
			spIn.put(PARAM_KEY_MIC,MICS_ELUS);
			spIn.put(PARAM_KEY_ORDER_INDEX, ORDER_INDEX_1);

			if (message.getCustodyType().equals(CUSTODY_TYPE_K) && message.getAnalyses() != null) {
				for (int i = 0; i < message.getAnalyses().size(); i++) {
					spIn.put(PARAM_KEY_ANALIZ_TBL, i, PARAM_KEY_PREFIX_A_NAME, message.getAnalyses().get(i).getAnalyseName());
					spIn.put(PARAM_KEY_ANALIZ_TBL, i, PARAM_KEY_PREFIX_A_OID, message.getAnalyses().get(i).getAnalyseResult());
				}
			}

			SP spOut = ServiceExecuter.executeOIInNewTx(spIn);

			newExportResponse.setResponseHeader(responseHeader);
			newExportResponse.setResponse(ApiUtil.getResponseType(null));
			newExportResponse.setElusReference(
					spOut.existsKey(PARAM_KEY_ELUS_REFERENCE) ? spOut.getAsStringNotFound(PARAM_KEY_ELUS_REFERENCE)
							: spOut.getAsStringNotFound(PARAM_KEY_REFERENCE_NO));

			response = Response.ok().entity(newExportResponse).build();

		} catch (KSPException e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			newExportResponse.setResponseHeader(responseHeader);
			newExportResponse.setResponse(ApiUtil.getResponseType(e));
			response = Response.ok().entity(newExportResponse).build();

		} catch (Exception e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			MkkFaultResponse fault = ApiUtil.getMkkFaultResponse(responseHeader, e);
			response = Response.serverError().entity(fault).build();
		} finally {
			ApiUtil.updateMessage(responseHeader.getMessageId(), responseHeader.getSenderReference(), response,
							ApiType.LD_NEW_EXPORT_API);
		}
		return response;
	}
}
