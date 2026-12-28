package tr.com.mkk.mks.rest.api.v1.hc.service;

import static tr.com.mkk.ksp.common.intface.KSPConstants.ORDER_INDEX_1;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_INDEX;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TABLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EXPLANATION;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_HC_ACIKLAMA;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACCOUNT_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MIC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TRANSFER_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TAX_OFFICE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_HC_KARAR;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REG_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_HBN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DIST_RMV_FILE_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DIST_RMV_EXEC_OFFICE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_HC_ALACAK_MIKTARI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DIST_RMV_REASON_FLAG;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SECURITY_MEMBER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_HC_ARACI_KURUM;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_HC_YATIRIMCI_HESAP;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_HC_YATIRIMCI_ALT_HESAP;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_HC_MIC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_HC_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_HC_EK_TANIM;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_HC_HACZE_ADET;
import static tr.com.mkk.ksp.common.intface.KSPConstants.ONE;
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
import tr.com.mkk.mks.rest.api.v1.hc.model.DistressProcessRequest;
import tr.com.mkk.mks.rest.api.v1.model.GenericError;
import tr.com.mkk.mks.rest.api.v1.model.MkkFaultResponse;
import tr.com.mkk.mks.rest.api.v1.model.MkkResponse;
import tr.com.mkk.mks.rest.api.v1.model.ResponseHeader;

@Path("hc")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2025-06-02T15:28:43.467516195Z[GMT]")
public class DistressProcessApi {

	/**
	 * @author fcephe
	 * @param message
	 * @return
	 */
	@POST
	@Path("/distress-process")
	@Consumes({ MediaType.APPLICATION_JSON })
	@Produces({ MediaType.APPLICATION_JSON })
	@Operation(summary = "HACİZ KOYMA/KALDIRMA SERVİSİ", description = "Haciz Koyma/Kaldırma Servisi", tags = { "HC Services" })
	@ApiResponses(value = {
	@ApiResponse(responseCode = "200", description = "Successfully retrieved the response", content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = MkkResponse.class))),
	@ApiResponse(responseCode = "400", description = "Bad Request", content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = GenericError.class))),
	@ApiResponse(responseCode = "500", description = "Error", content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = MkkFaultResponse.class))) })
	public @Valid @NotNull Response distressProcess(@Valid @NotNull @Parameter(in = ParameterIn.DEFAULT, description = "", required = true) DistressProcessRequest message) {

		Response response = null;
		ResponseHeader responseHeader = new ResponseHeader();
		MkkResponse mkkResponse = new MkkResponse();

		try {
			String requestMessage = new Gson().toJson(message);

			SP messageSP = null;

			SP spIn = null;

			if (message.getProcessType().equals(ONE)) {
				messageSP = ApiUtil.createMessage(message.getRequestHeader(), responseHeader, requestMessage, ApiType.HC_DISTRESS_PROCESS_API_NEW_DISTRESS);
				spIn = new SP(messageSP);
				spIn.setServiceName(MksServiceEnum.OI_HC_NEW_DISTRESS);
				spIn.put(PARAM_KEY_MKK_HC_ACIKLAMA, message.getExplanation());

				for (int i = 0; i < message.getDistressRecs().size(); i++) {
					spIn.put(PARAM_KEY_TABLE, i, PARAM_KEY_MKK_HC_ARACI_KURUM, message.getDistressRecs().get(i).getDistMemberCode());
					spIn.put(PARAM_KEY_TABLE, i, PARAM_KEY_MKK_HC_YATIRIMCI_HESAP, message.getDistressRecs().get(i).getDistAccNo());
					spIn.put(PARAM_KEY_TABLE, i, PARAM_KEY_MKK_HC_YATIRIMCI_ALT_HESAP, message.getDistressRecs().get(i).getDistSubAccNo());
					spIn.put(PARAM_KEY_TABLE, i, PARAM_KEY_MKK_HC_MIC, message.getDistressRecs().get(i).getMic());
					spIn.put(PARAM_KEY_TABLE, i, PARAM_KEY_MKK_HC_ISIN, message.getDistressRecs().get(i).getIsin());
					spIn.put(PARAM_KEY_TABLE, i, PARAM_KEY_MKK_HC_EK_TANIM, message.getDistressRecs().get(i).getSecAddDefCode());
					spIn.put(PARAM_KEY_TABLE, i, PARAM_KEY_MKK_HC_HACZE_ADET, message.getDistressRecs().get(i).getAmount());
				}
			} else {
				messageSP = ApiUtil.createMessage(message.getRequestHeader(), responseHeader, requestMessage, ApiType.HC_DISTRESS_PROCESS_API_REMOVE_DISTRESS);
				spIn = new SP(messageSP);
				spIn.setServiceName(MksServiceEnum.OI_HC_REMOVE_DISTRESS);
				spIn.put(PARAM_KEY_EXPLANATION, message.getExplanation());

				for (int i = 0; i < message.getDistressRecs().size(); i++) {
					spIn.put(PARAM_KEY_LIST, i, PARAM_KEY_SECURITY_MEMBER_CODE, message.getDistressRecs().get(i).getDistMemberCode());
					spIn.put(PARAM_KEY_LIST, i, PARAM_KEY_ACCOUNT_NO, message.getDistressRecs().get(i).getDistAccNo());
					spIn.put(PARAM_KEY_LIST, i, PARAM_KEY_MIC, message.getDistressRecs().get(i).getMic());
					spIn.put(PARAM_KEY_LIST, i, PARAM_KEY_ISIN, message.getDistressRecs().get(i).getIsin());
					spIn.put(PARAM_KEY_LIST, i, PARAM_KEY_ADD_DEF_CODE, message.getDistressRecs().get(i).getSecAddDefCode());
					spIn.put(PARAM_KEY_LIST, i, PARAM_KEY_AMOUNT, message.getDistressRecs().get(i).getAmount());
				}
			}

			spIn.put(PARAM_KEY_TRANSFER_TYPE, message.getProcessType());
			spIn.put(PARAM_KEY_HBN, message.getLevyDistressFileNo());
			spIn.put(PARAM_KEY_TAX_OFFICE, message.getLevyDistressNotifyAgency());
			spIn.put(PARAM_KEY_DIST_RMV_FILE_NO, message.getFileNo());
			spIn.put(PARAM_KEY_DIST_RMV_EXEC_OFFICE, message.getNotifyAgency());
			spIn.put(PARAM_KEY_MKK_HC_ALACAK_MIKTARI, message.getTotalDebts());
			spIn.put(PARAM_KEY_MKK_HC_KARAR, message.getOrder());
			spIn.put(PARAM_KEY_DIST_RMV_REASON_FLAG, message.getLevyDistressCause());
			spIn.put(PARAM_KEY_REG_NO, message.getDistInvsRegNo());

			spIn.put(PARAM_KEY_ORDER_INDEX, ORDER_INDEX_1);

			ServiceExecuter.executeOIInNewTx(spIn);

			response = Response.ok().entity(ApiUtil.getMkkResponse(responseHeader, null)).build();
		} catch (KSPException e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			mkkResponse = ApiUtil.getMkkResponse(responseHeader, e);
			response = Response.ok().entity(mkkResponse).build();
		} catch (Exception e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			MkkFaultResponse fault = ApiUtil.getMkkFaultResponse(responseHeader, e);
			response = Response.serverError().entity(fault).build();
		} finally {
			ApiUtil.updateMessage(responseHeader.getMessageId(), responseHeader.getSenderReference(), response, (message.getProcessType().equals(ONE) ? ApiType.HC_DISTRESS_PROCESS_API_NEW_DISTRESS : ApiType.HC_DISTRESS_PROCESS_API_REMOVE_DISTRESS));
		}
		return response;
	}
}
