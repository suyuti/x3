package tr.com.mkk.mks.rest.api.v1.ha.service;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CSV_CONTENT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FILE_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IS_REST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MAX_ROW;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_FUNCTION_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PREPARATION_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RECEIVED_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_MEMBER;

import java.util.HashMap;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import javax.ws.rs.Consumes;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

import org.apache.commons.lang3.StringUtils;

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
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.intface.KSPParameterConstants;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.model.MemberModel;
import tr.com.mkk.ksp.core.model.MsgFunctionModel;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;
import tr.com.mkk.mks.rest.api.util.ApiType;
import tr.com.mkk.mks.rest.api.util.ApiUtil;
import tr.com.mkk.mks.rest.api.v1.ha.model.Order;
import tr.com.mkk.mks.rest.api.v1.ha.model.PublicOfferingOrder;
import tr.com.mkk.mks.rest.api.v1.model.GenericError;
import tr.com.mkk.mks.rest.api.v1.model.MkkFaultResponse;
import tr.com.mkk.mks.rest.api.v1.model.MkkResponse;
import tr.com.mkk.mks.rest.api.v1.model.ResponseHeader;

@Path("ha")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2023-04-17T13:20:32.331140095Z[GMT]")
public class PublicOfferingOrderApi {

	
	@POST
	@Path("/publicOfferingOrder")
	@Consumes({ "application/json" })
	@Produces({ "application/json" })
	@Operation(summary = "PublicOfferingOrder Service", description = "Halka Arz Emir İletim  Rest Servisi", tags = { "HA Public Offering" })
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "Successfully retrieved the response", content = @Content(mediaType = "application/json", schema = @Schema(implementation = MkkResponse.class))),
	        @ApiResponse(responseCode = "400", description = "Bad Request", content = @Content(mediaType = "application/json", schema = @Schema(implementation = GenericError.class))),
	        @ApiResponse(responseCode = "500", description = "Error", content = @Content(mediaType = "application/json", schema = @Schema(implementation = MkkFaultResponse.class))) })
	public @Valid @NotNull Response publicOfferingOrder(@Valid @NotNull @Parameter(in = ParameterIn.DEFAULT, description = "", required = true) PublicOfferingOrder message) {
		Response response = null;
		ResponseHeader responseHeader = new ResponseHeader();
		try {
			String requestMessage = new Gson().toJson(message);

			SP messageSP = ApiUtil.createMessage(message.getRequestHeader(), responseHeader, requestMessage, ApiType.PUBLIC_OFFERING_ORDER_API);
			
			String mbrId = message.getMbrCode().trim();
			
			Member member = new MemberModel().findByMbrId(mbrId);
			if(member == null)
				throw new KSPException(ErrorConstants.U067_errorCode, "Üye kodu tanımlı olmalıdır.");
			
			ApiUtil.callAccessControlAskForPrivilage(message.getRequestHeader().getSender(), mbrId, ApiType.PUBLIC_OFFERING_ORDER_API.getMsgType(),KSPConstants.HA52_PUBOFF_TRANS_FILE_BATCH_CSV);

			SP spin = new SP(messageSP);
			
			spin.put(PARAM_KEY_SENDER_MEMBER, mbrId);

			if (!StringUtils.equals(message.getProcessDate(), new MKKDateTime(true).toDateString()))
				throw new KSPException(ErrorConstants.T028_errorCode, "Tarih güncel tarihe eşit olmalıdır.");

			spin.put(PARAM_KEY_RECEIVED_DATE, messageSP.getAsString(PARAM_KEY_PREPARATION_DATE));

			String csvFileName = "%s_%s_%s_%s";
			String csvFormatter = "%s,%s,%s%n";
			String csvHeaderFormatter = "%s,%s,%s,%s,%s,%s%n";

			String csvHeader = String.format(csvHeaderFormatter, message.getProcessDate(),message.getMbrCode().trim(), message.getSdrInvsAccNo().trim(),
			        message.getMic().trim(), message.getIsin().trim(), (StringUtils.isNotBlank(message.getAddDefCode()) ?  message.getAddDefCode().trim() : "A"));

			SP isinSP = ServiceExecuter.executeOIInNewTx(new SP().put(PARAM_KEY_ISIN, message.getIsin().trim())
			        .setServiceName(MksServiceEnum.SECURITIES_GET_ISIN));

			if (!isinSP.existsAndNotBlank(PARAM_KEY_MBR_ID_OID))
				throw new KSPException(ErrorConstants.H049_errorCode, "ISIN kodu tanımlı olmalıdır.");

			spin.put(PARAM_KEY_FILE_NAME, String.format(csvFileName, message.getMbrCode(), message.getIsin().trim(), message.getProcessDate().trim(), responseHeader.getMessageId()));

			StringBuilder csvContentBuilder = new StringBuilder();
			csvContentBuilder.append(csvHeader);

			int size = message.getOrdersInfo().getOrders().size();

			int maxRows = Integer.parseInt(CacheUtil.getGeneralParamValue(PublicOfferingConstant.GP_OI_HA50_MAX_ROW, "2000"));

			if (size > maxRows)
				throw new KSPException(ErrorConstants.YF91_errorCode, "En fazla iletilebilecek emir adedi aşıldı, kayıt sayısını kontrol ediniz.");

			HashMap<String, String> controlMap = new HashMap<String, String>();
			String controlKey = "";

			for (Order order : message.getOrdersInfo().getOrders()) {
				controlKey = order.getInvAccNo();
				if (controlMap.containsKey(controlKey)) {
					throw new KSPException(ErrorConstants.YF85_errorCode, "Aynı Hesap No bilgisi ile aynı dosya içerisinde ikinci bir emir olamaz, Mükerrer emir no: {0}",
					        new String[] { order.getOrderSeqNo() });
				}
				else {
					controlMap.put(controlKey, "");
				}
				csvContentBuilder.append(String.format(csvFormatter, order.getOrderSeqNo(), order.getInvAccNo(), order.getAmount()));
			}

			spin.setServiceName(MksServiceEnum.MKS_CSV_EXECUTER);
			spin.put(PARAM_KEY_MSG_FUNCTION_OID, new MsgFunctionModel().findByMsgFunction(KSPConstants.HA50_SAVE_PUBLIC_OFFER_TRANSFER_FILE_CSV).getObjid());
			spin.put(PARAM_KEY_MAX_ROW, maxRows);
			spin.put(PARAM_KEY_IS_REST, true);
			spin.put(PARAM_KEY_CSV_CONTENT, csvContentBuilder.toString());

			SP spOut = ServiceExecuter.executeOIInNewTx(spin);
			
			MkkResponse mkkResponse = ApiUtil.getMkkResponse(responseHeader, spOut.existsAndNotBlank(KSPParameterConstants.PARAM_KEY_ERROR_DESC) ? new Exception(spOut.getAsString(KSPParameterConstants.PARAM_KEY_ERROR_DESC)): null);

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
			ApiUtil.updateMessage(responseHeader.getMessageId(), responseHeader.getSenderReference(), response, ApiType.PUBLIC_OFFERING_ORDER_API);
		}

		return response;
	}
}
