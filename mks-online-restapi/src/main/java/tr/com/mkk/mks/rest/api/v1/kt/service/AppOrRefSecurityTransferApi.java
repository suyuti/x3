package tr.com.mkk.mks.rest.api.v1.kt.service;


import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_APP_OR_REF;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REFUSE_REASON;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEQ_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RELATED_MSG_ID;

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
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.model.MemberModel;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;
import tr.com.mkk.mks.rest.api.util.ApiType;
import tr.com.mkk.mks.rest.api.util.ApiUtil;
import tr.com.mkk.mks.rest.api.v1.kt.model.AppOrRefSecurityTransfer;
import tr.com.mkk.mks.rest.api.v1.model.GenericError;
import tr.com.mkk.mks.rest.api.v1.model.MkkFaultResponse;
import tr.com.mkk.mks.rest.api.v1.model.MkkResponse;
import tr.com.mkk.mks.rest.api.v1.model.ResponseHeader;


@Path("kt")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2023-04-17T13:20:32.331140095Z[GMT]")
public class AppOrRefSecurityTransferApi  implements KSPConstants{
	private static final String PURPOSE_OI_APP_OR_REF_SEC_TRANS = "OI_APP_OR_REF_SEC_TRANS";
	@POST
    @Path("/security-transfer/approve-refuse")
    @Consumes({ "application/json" })
    @Produces({ "application/json" })
    @Operation(summary = "approve-refuse-security-transfer Servisi", description = "Kurum Dışı Kıymet Transferinde Alan Üyenin Onay/Red İşlemini gerçekleştirir.", tags={ "KT Security Transfer" })
    @ApiResponses(value = { 
        @ApiResponse(responseCode = "200", description = "Successfully retrieved the response", content = @Content(mediaType = "application/json", schema = @Schema(implementation = MkkResponse.class))),
        @ApiResponse(responseCode = "400", description = "Bad Request", content = @Content(mediaType = "application/json", schema = @Schema(implementation = GenericError.class))),
        @ApiResponse(responseCode = "500", description = "Error", content = @Content(mediaType = "application/json", schema = @Schema(implementation = MkkFaultResponse.class)))})
    public @Valid @NotNull Response appOrRefSecurityTransfer(@Valid @NotNull @Parameter(in = ParameterIn.DEFAULT, description = "" ,required=true) AppOrRefSecurityTransfer message)
    {
    	Response response = null;
		ResponseHeader responseHeader = new ResponseHeader();
		try {	
			String requestMessage = new Gson().toJson(message);
			
			SP messageSP = ApiUtil.createMessage(message.getRequestHeader(), responseHeader, requestMessage, ApiType.APP_OR_REF_SECURITY_TRANSFER_API);
			String mbrId = message.getMbrId();
			
			Member member = new MemberModel().findByMbrId(mbrId);
			if(member == null)
				throw new KSPException(ErrorConstants.U067_errorCode, "Üye kodu tanımlı olmalıdır.");
			ApiUtil.callAccessControlAskForPrivilage(message.getRequestHeader().getSender(), mbrId, ApiType.APP_OR_REF_SECURITY_TRANSFER_API.getMsgType(), PURPOSE_OI_APP_OR_REF_SEC_TRANS);

			SP spin = new SP(messageSP);
			spin.setServiceName(MksServiceEnum.KT_APP_OR_REF_SECURITY_TRANSFER);
			spin.put(PARAM_KEY_RELATED_MSG_ID, message.getMessageId());
			
			spin.put(PARAM_KEY_SEQ_NO, message.getSeqNo());
			spin.put(PARAM_KEY_MBR_ID, mbrId);
			spin.put(PARAM_KEY_REFUSE_REASON, message.getRefuseReason());
			spin.put(PARAM_KEY_APP_OR_REF, message.getAppOrRef());
			spin.put(PARAM_KEY_SENDER, messageSP.getAsString(PARAM_KEY_SENDER));

			ServiceExecuter.executeOIInNewTx(spin);

			MkkResponse mkkResponse = ApiUtil.getMkkResponse(responseHeader, null);
			response = Response.ok().entity(mkkResponse).build();
		}
		catch (KSPException e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			MkkResponse mkkResponse = ApiUtil.getMkkResponse(responseHeader, e);
			response = Response.ok().entity(mkkResponse).build();
		}		
		catch (Exception e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			MkkFaultResponse fault = ApiUtil.getMkkFaultResponse(responseHeader, e);
			response = Response.serverError().entity(fault).build();
		}
		finally {
			ApiUtil.updateMessage(responseHeader.getMessageId(), responseHeader.getSenderReference(), response, ApiType.APP_OR_REF_SECURITY_TRANSFER_API);		
		}
		return response;
    }
}
