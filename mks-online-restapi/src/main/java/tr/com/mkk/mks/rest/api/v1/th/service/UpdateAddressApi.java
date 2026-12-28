package tr.com.mkk.mks.rest.api.v1.th.service;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADRES_IRTIBAT_ADRES1;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADRES_IRTIBAT_ADRES2;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADRES_IRTIBAT_ADRES3;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADRES_IRTIBAT_ADRES_TURU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADRES_IRTIBAT_CEP_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADRES_IRTIBAT_EMAIL1;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADRES_IRTIBAT_IL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADRES_IRTIBAT_ILCE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADRES_IRTIBAT_MAHALLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADRES_IRTIBAT_POSTA_KODU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADRES_IRTIBAT_SEMT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADRES_IRTIBAT_ULKE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADRES_IRTIBAT_YABANCI_BOLGE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADRES_IRTIBAT_YABANCI_IL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_SICIL_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_REFERENCE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_INDEX;
import static tr.com.mkk.ksp.common.intface.KSPConstants.ONE;
import static tr.com.mkk.ksp.common.intface.KSPConstants.TURKIYE;
import static tr.com.mkk.ksp.common.intface.KSPConstants.ADRES_ADNKS;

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
import tr.com.mkk.mks.rest.api.v1.th.model.UpdateAddressServiceRequest;

@Path("th")
public class UpdateAddressApi {

	@POST
	@Path("/update-address")
	@Consumes(MediaType.APPLICATION_JSON)
	@Produces(MediaType.APPLICATION_JSON)
	@Operation(summary = "Update Address Service", description = "Yatırımcı Adres Güncelleme (UpdateAddress) Servisi", tags = { "UpdateAddress" })
	@ApiResponses(value = { @ApiResponse(responseCode = "200", description = "Successfully retrieved the response", content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = MkkResponse.class))),
	@ApiResponse(responseCode = "400", description = "Bad Request", content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = GenericError.class))),
	@ApiResponse(responseCode = "500", description = "Error", content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = MkkFaultResponse.class))) })
	public @Valid @NotNull Response updateAddress(@Valid @NotNull @Parameter(in = ParameterIn.DEFAULT, description = "", required = true) UpdateAddressServiceRequest message) {
		Response response = null;
		ResponseHeader responseHeader = new ResponseHeader();

		try {
			String requestMessage = new Gson().toJson(message);

			SP messageSP = ApiUtil.createMessage(message.getRequestHeader(), responseHeader, requestMessage, ApiType.UPDATE_ADDRESS_API);

			SP spin = new SP(messageSP);
			
			if(message.getAddress().getDomesticAddress() != null && message.getAddress().getForeignAddress() != null) {
				throw new KSPException(ErrorConstants.TH253_errorCode, "Birden fazla adres tipi girildi. Sadece bir tanesi girilmelidir.");
			}
			
			if(!message.getAddress().getAddressType().equals(ADRES_ADNKS) && message.getAddress().getDomesticAddress() == null && message.getAddress().getForeignAddress() == null) {
				throw new KSPException(ErrorConstants.TH255_errorCode, "Adres tipi A değil ise domesticAddress veya foreignAddress'den birisi dolu olmalıdır.");
			}
			
			spin.setServiceName(MksServiceEnum.OI_UPDATE_ADDRESS);
			spin.put(PARAM_KEY_SENDER_REFERENCE, message.getRequestHeader().getSenderReference());
			spin.put(PARAM_KEY_SENDER_MEMBER, message.getRequestHeader().getSenderMember());
			spin.put(PARAM_KEY_SENDER, message.getRequestHeader().getSender());
			
			spin.put(PARAM_KEY_MEMBER_ID, message.getMemberCode());
			spin.put(PARAM_KEY_MKK_SICIL_NO, message.getRegistryNumber());
			
			//address
			spin.put(PARAM_KEY_ADRES_IRTIBAT_ADRES_TURU, message.getAddress().getAddressType());
			spin.put(PARAM_KEY_ADRES_IRTIBAT_CEP_NO, message.getAddress().getCellTelephoneNumber());
			spin.put(PARAM_KEY_ADRES_IRTIBAT_EMAIL1, message.getAddress().getEmailAddress());
			spin.put(PARAM_KEY_ADRES_IRTIBAT_SEMT, message.getAddress().getDistrict());
			spin.put(PARAM_KEY_ADRES_IRTIBAT_MAHALLE, message.getAddress().getWard());
			spin.put(PARAM_KEY_ADRES_IRTIBAT_ADRES1, message.getAddress().getAddress1());
			spin.put(PARAM_KEY_ADRES_IRTIBAT_ADRES2, message.getAddress().getAddress2());
			spin.put(PARAM_KEY_ADRES_IRTIBAT_ADRES3, message.getAddress().getAddress3());
			 
			if(message.getAddress().getDomesticAddress() != null) {
				//domesticAddress
				spin.put(PARAM_KEY_ADRES_IRTIBAT_POSTA_KODU, (message.getAddress().getDomesticAddress() != null ? message.getAddress().getDomesticAddress().getPostalCode() : ""));
				spin.put(PARAM_KEY_ADRES_IRTIBAT_ILCE, (message.getAddress().getDomesticAddress() != null ? message.getAddress().getDomesticAddress().getTownship() : ""));
				spin.put(PARAM_KEY_ADRES_IRTIBAT_IL, (message.getAddress().getDomesticAddress() != null ? message.getAddress().getDomesticAddress().getCity() : ""));
			} else {
				spin.put(PARAM_KEY_ADRES_IRTIBAT_ILCE, "");
				spin.put(PARAM_KEY_ADRES_IRTIBAT_IL,"");
			}
			
			if(message.getAddress().getForeignAddress() != null) {
				//foreignAddress
				spin.put(PARAM_KEY_ADRES_IRTIBAT_ULKE, (message.getAddress().getForeignAddress() != null ? message.getAddress().getForeignAddress().getCountryCode() : ""));
				spin.put(PARAM_KEY_ADRES_IRTIBAT_POSTA_KODU, (message.getAddress().getForeignAddress() != null ? message.getAddress().getForeignAddress().getPostalCode() : ""));
				spin.put(PARAM_KEY_ADRES_IRTIBAT_YABANCI_IL, (message.getAddress().getForeignAddress() != null ? message.getAddress().getForeignAddress().getCity() : ""));
				spin.put(PARAM_KEY_ADRES_IRTIBAT_YABANCI_BOLGE, (message.getAddress().getForeignAddress() != null ? message.getAddress().getForeignAddress().getRegion() : ""));
				
			}
			
			if ((message.getAddress().getAddressType().equals(ADRES_ADNKS)
					|| message.getAddress().getDomesticAddress() != null)
					|| (!message.getAddress().getAddressType().equals(ADRES_ADNKS)
							&& message.getAddress().getDomesticAddress() != null
							&& message.getAddress().getForeignAddress() == null)) {
				spin.put(PARAM_KEY_ADRES_IRTIBAT_ULKE, TURKIYE);
			}
			spin.put(PARAM_KEY_ORDER_INDEX, ONE);
			
			ServiceExecuter.executeOIInNewTx(spin);

			MkkResponse mkkResponse = ApiUtil.getMkkResponse(responseHeader, null);
			response = Response.ok().entity(mkkResponse).build();

		} catch (KSPException e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			MkkResponse mkkResponse = ApiUtil.getMkkResponse(responseHeader, e);
			response = Response.ok().entity(mkkResponse).build();
		} catch (Exception e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			MkkFaultResponse fault = ApiUtil.getMkkFaultResponse(responseHeader, e);
			response = Response.serverError().entity(fault).build();
		} finally {
			ApiUtil.updateMessage(responseHeader.getMessageId(), responseHeader.getSenderReference(), response, ApiType.UPDATE_ADDRESS_API);
		}
		return response;
	} 
}
