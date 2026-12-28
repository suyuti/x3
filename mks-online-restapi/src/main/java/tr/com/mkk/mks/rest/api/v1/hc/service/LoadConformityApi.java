package tr.com.mkk.mks.rest.api.v1.hc.service;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.*;

import java.util.ArrayList;
import java.util.List;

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
import tr.com.mkk.mks.rest.api.v1.hc.model.LoadConformityInfo;
import tr.com.mkk.mks.rest.api.v1.hc.model.LoadConformityRequest;
import tr.com.mkk.mks.rest.api.v1.hc.model.LoadConformityResponse;
import tr.com.mkk.mks.rest.api.v1.model.GenericError;
import tr.com.mkk.mks.rest.api.v1.model.MkkFaultResponse;
import tr.com.mkk.mks.rest.api.v1.model.ResponseHeader;


@Path("hc")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2025-05-13T09:28:43.467516195Z[GMT]")
public class LoadConformityApi {

	/**
	 * @author fcephe
	 * @param message
	 * @return
	 */
	@POST
	@Path("/load-conformity")
	@Consumes({MediaType.APPLICATION_JSON})
	@Produces({MediaType.APPLICATION_JSON})
	@Operation(summary = "MUTABAKAT SORGULAMA SERVİSİ", description = "Mutabakat Sorgulama Servisi", tags = { "HC Services" })
	@ApiResponses(value = {
	@ApiResponse(responseCode = "200", description = "Successfully retrieved the response", content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = LoadConformityResponse.class))),
	@ApiResponse(responseCode = "400", description = "Bad Request", content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = GenericError.class))),
	@ApiResponse(responseCode = "500", description = "Error", content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = MkkFaultResponse.class))) })
	public @Valid @NotNull Response loadConformity(@Valid @NotNull @Parameter(in = ParameterIn.DEFAULT, description = "", required = true) LoadConformityRequest message) {

		Response response = null;
		ResponseHeader responseHeader = new ResponseHeader();
		LoadConformityResponse loadConformityResponse = new LoadConformityResponse();

		try {
			String requestMessage = new Gson().toJson(message);

			SP messageSP = ApiUtil.createMessage(message.getRequestHeader(), responseHeader, requestMessage, ApiType.HC_LOAD_CONFORMITY_API);

			SP spIn = new SP(messageSP);

			spIn.setServiceName(MksServiceEnum.OI_HC_LOAD_CONFORMITY);
						
			spIn.put(PARAM_KEY_MEMBER_CODE, message.getMemberCode());
			spIn.put(PARAM_KEY_ACCOUNT_NO, message.getAccountNo());
			spIn.put(PARAM_KEY_PROCESS_DATE, message.getProcessDate());
			spIn.put(PARAM_KEY_REFERENCE_NO, message.getReferenceNo());
			spIn.put(PARAM_KEY_OP_STAT, message.getOpStat());
			spIn.put(PARAM_KEY_ORDER_INDEX, ORDER_INDEX_1);

			SP spOut = ServiceExecuter.executeOIInNewTx(spIn);
			
			List<LoadConformityInfo> list = new ArrayList<LoadConformityInfo>();
			for (int i = 0; i < spOut.getSize(PARAM_KEY_TABLE); i++) {
				LoadConformityInfo info = new LoadConformityInfo();
				info.setMemberCode(spOut.getAsStringNotFound(PARAM_KEY_TABLE,i,PARAM_KEY_UYE_KODU));
				info.setAccountNo(spOut.getAsStringNotFound(PARAM_KEY_TABLE,i,PARAM_KEY_HESAP_NO));
				info.setProcessDate(spOut.getAsStringNotFound(PARAM_KEY_TABLE, i, PARAM_KEY_ISLEM_TARIHI));
				info.setLevyDistressCause(spOut.getAsStringNotFound(PARAM_KEY_TABLE,i,PARAM_KEY_HACIZ_NEDENI));
				info.setTotalDebts(spOut.getAsStringNotFound(PARAM_KEY_TABLE,i,PARAM_KEY_ALACAK_TUTARI));
				list.add(info);
			}
			
			loadConformityResponse.setLoadConformityList(list);
			loadConformityResponse.setResponseHeader(responseHeader);
			loadConformityResponse.setResponse(ApiUtil.getResponseType(null));
			response = Response.ok().entity(loadConformityResponse).build();
		} catch (KSPException e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			loadConformityResponse.setResponseHeader(responseHeader);
			loadConformityResponse.setResponse(ApiUtil.getResponseType(e));
			response = Response.ok().entity(loadConformityResponse).build();
		} catch (Exception e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			MkkFaultResponse fault = ApiUtil.getMkkFaultResponse(responseHeader, e);
			response = Response.serverError().entity(fault).build();
		} finally {
			ApiUtil.updateMessage(responseHeader.getMessageId(), responseHeader.getSenderReference(), response, ApiType.HC_LOAD_CONFORMITY_API);
		}
		return response;
	}
}
