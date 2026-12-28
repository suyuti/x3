
/**
 * @author skilic
 * @since 2025-05-25
 */
package tr.com.mkk.mks.rest.api.v1.inv.service;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ALT_SEKTOR_KODU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ANNE_ADI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BABA_ADI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CHECK_MERNIS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CINSIYETI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DOGUM_TARIHI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FOREIGN_BIRTH_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DOMESTIC_BIRTH_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DOGUM_YERI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KIMLIK_SERI_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KIMLIK_TIPI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_SICIL_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MUKELLEF_TURU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEKTOR_KODU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_REFERENCE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SOYADI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SWIFT_KODU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ULKE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_UNVANI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_UYRUK;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_VERGI_DAIRESI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_VERGI_KIMLIK_NO;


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
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;
import tr.com.mkk.mks.rest.api.util.ApiType;
import tr.com.mkk.mks.rest.api.util.ApiUtil;
import tr.com.mkk.mks.rest.api.v1.inv.model.UpdateInvestorServiceRequest;
import tr.com.mkk.mks.rest.api.v1.model.GenericError;
import tr.com.mkk.mks.rest.api.v1.model.MkkFaultResponse;
import tr.com.mkk.mks.rest.api.v1.model.MkkResponse;
import tr.com.mkk.mks.rest.api.v1.model.ResponseHeader;

@Path("inv")
public class UpdateInvestorApi {

	@POST
	@Path("/update-investor")
	@Consumes(MediaType.APPLICATION_JSON)
	@Produces(MediaType.APPLICATION_JSON)
	@Operation(summary = "Update Investor Service", description = "UpdateInvestor - Yatırımcı Kimlik Bilgilrti Güncelleme", tags = { "Investor" })
	@ApiResponses(value = {
	@ApiResponse(responseCode = "200", description = "Successfully retrieved the response", content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = MkkResponse.class))),
	@ApiResponse(responseCode = "400", description = "Bad Request", content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = GenericError.class))),
	@ApiResponse(responseCode = "500", description = "Error", content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = MkkFaultResponse.class))) })
	public @Valid @NotNull Response updateInvestor( @Valid @NotNull @Parameter(in = ParameterIn.DEFAULT, description = "", required = true) UpdateInvestorServiceRequest message) {
		Response response = null;
		ResponseHeader responseHeader = new ResponseHeader();

		try {
			String requestMessage = new Gson().toJson(message);

			SP messageSP = ApiUtil.createMessage(message.getRequestHeader(), responseHeader, requestMessage, ApiType.UPDATE_INVESTOR_OE_SERVICE_API);

			SP spin = new SP(messageSP);
			spin.setServiceName(MksServiceEnum.OI_UPDATE_INVESTOR);

	
			spin.put(PARAM_KEY_SENDER_REFERENCE, message.getRequestHeader().getSenderReference());
			spin.put(PARAM_KEY_SENDER_MEMBER,    message.getRequestHeader().getSenderMember());
			spin.put(PARAM_KEY_SENDER,           message.getRequestHeader().getSender());
			spin.put(PARAM_KEY_MEMBER_ID,        message.getInvestor().getMemberCode());
			spin.put(PARAM_KEY_MKK_SICIL_NO,     message.getInvestor().getRegistryNumber());


			int filledCount = 0;
			String nationtype = "";
			String idtype = "";

			if (ApiUtil.isObjectFilled(message.getInvestor().getParticipant().getDomesticReal())) {
				filledCount++;
				nationtype = KSPConstants.UYRUK_YERLI;
				idtype     = KSPConstants.KIMLIK_GERCEK;
				
				spin.put(PARAM_KEY_MUKELLEF_TURU, message.getInvestor().getParticipant().getDomesticReal().getTaxpayerType());
				if (message.getInvestor().getParticipant().getDomesticReal().getMernisQuery() != null)
					spin.put(PARAM_KEY_CHECK_MERNIS,
							message.getInvestor().getParticipant().getDomesticReal().getMernisQuery());
				
				spin.put(PARAM_KEY_DOMESTIC_BIRTH_DATE, message.getInvestor().getParticipant().getDomesticReal().getBirthDate());
			}

			if (ApiUtil.isObjectFilled(message.getInvestor().getParticipant().getDomesticLegal())) {
				filledCount++;
				nationtype = KSPConstants.UYRUK_YERLI;
				idtype     = KSPConstants.KIMLIK_TUZEL;
				
				spin.put(PARAM_KEY_MUKELLEF_TURU,   message.getInvestor().getParticipant().getDomesticLegal().getTaxpayerType());
				spin.put(PARAM_KEY_VERGI_KIMLIK_NO, message.getInvestor().getParticipant().getDomesticLegal().getTaxIdentityNo());
				spin.put(PARAM_KEY_VERGI_DAIRESI,   message.getInvestor().getParticipant().getDomesticLegal().getTaxDepartment());
				spin.put(PARAM_KEY_UNVANI,          message.getInvestor().getParticipant().getDomesticLegal().getTitle());
				spin.put(PARAM_KEY_SEKTOR_KODU,     message.getInvestor().getParticipant().getDomesticLegal().getSectorCode());
				spin.put(PARAM_KEY_ALT_SEKTOR_KODU, message.getInvestor().getParticipant().getDomesticLegal().getSubSectorCode());
				spin.put(PARAM_KEY_SWIFT_KODU,      message.getInvestor().getParticipant().getDomesticLegal().getLei());
 
			}

			if (ApiUtil.isObjectFilled(message.getInvestor().getParticipant().getTrust())) {
				filledCount++;
				nationtype = KSPConstants.UYRUK_YERLI;
				idtype     = KSPConstants.KIMLIK_YATORTK;
				
				spin.put(PARAM_KEY_MUKELLEF_TURU,   message.getInvestor().getParticipant().getTrust().getTaxpayerType());
				spin.put(PARAM_KEY_VERGI_KIMLIK_NO, message.getInvestor().getParticipant().getTrust().getTaxIdentityNo());
				spin.put(PARAM_KEY_VERGI_DAIRESI,   message.getInvestor().getParticipant().getTrust().getTaxDepartment());
				spin.put(PARAM_KEY_UNVANI,          message.getInvestor().getParticipant().getTrust().getTitle());
				spin.put(PARAM_KEY_SWIFT_KODU,      message.getInvestor().getParticipant().getTrust().getLei());
				 

			} else if (ApiUtil.isObjectFilled(message.getInvestor().getParticipant().getDomesticFund())) {
				filledCount++;
				nationtype = KSPConstants.UYRUK_YERLI;
				idtype     = KSPConstants.KIMLIK_FON;
				
				spin.put(PARAM_KEY_MUKELLEF_TURU,   message.getInvestor().getParticipant().getDomesticFund().getTaxpayerType());
				spin.put(PARAM_KEY_VERGI_KIMLIK_NO, message.getInvestor().getParticipant().getDomesticFund().getTaxIdentityNo());
				spin.put(PARAM_KEY_UNVANI,          message.getInvestor().getParticipant().getDomesticFund().getTitle());
				spin.put(PARAM_KEY_VERGI_DAIRESI,   message.getInvestor().getParticipant().getDomesticFund().getTaxDepartment());
				spin.put(PARAM_KEY_SWIFT_KODU,      message.getInvestor().getParticipant().getDomesticFund().getLei());
				 

			}
			if (ApiUtil.isObjectFilled(message.getInvestor().getParticipant().getDomesticOther())) {
				filledCount++;
				nationtype = KSPConstants.UYRUK_YERLI;
				idtype     = KSPConstants.KIMLIK_DIGER;
				
 				spin.put(PARAM_KEY_MUKELLEF_TURU,   message.getInvestor().getParticipant().getDomesticOther().getTaxpayerType());
				spin.put(PARAM_KEY_VERGI_KIMLIK_NO, message.getInvestor().getParticipant().getDomesticOther().getTaxIdentityNo());
				spin.put(PARAM_KEY_UNVANI,          message.getInvestor().getParticipant().getDomesticOther().getTitle());
				spin.put(PARAM_KEY_VERGI_DAIRESI,   message.getInvestor().getParticipant().getDomesticOther().getTaxDepartment());
				spin.put(PARAM_KEY_SWIFT_KODU,      message.getInvestor().getParticipant().getDomesticOther().getLei());
				 

			}
			if (ApiUtil.isObjectFilled(message.getInvestor().getParticipant().getForeignReal())) {
				filledCount++;
				nationtype = KSPConstants.UYRUK_YABANCI;
				idtype = KSPConstants.KIMLIK_GERCEK;

				spin.put(PARAM_KEY_MUKELLEF_TURU,
						message.getInvestor().getParticipant().getForeignReal().getTaxpayerType());
				if (message.getInvestor().getParticipant().getForeignReal().getMernisQuery() != null)
					spin.put(PARAM_KEY_CHECK_MERNIS,
							message.getInvestor().getParticipant().getForeignReal().getMernisQuery());

				if (ApiUtil
						.isObjectFilled(message.getInvestor().getParticipant().getForeignReal().getForeignRealInfo())) {
					spin.put(PARAM_KEY_VERGI_KIMLIK_NO, message.getInvestor().getParticipant().getForeignReal().getForeignRealInfo().getTaxIdentityNo());
					spin.put(PARAM_KEY_ADI, message.getInvestor().getParticipant().getForeignReal().getForeignRealInfo().getName());
					spin.put(PARAM_KEY_SOYADI, message.getInvestor().getParticipant().getForeignReal().getForeignRealInfo().getSurname());
					spin.put(PARAM_KEY_DOGUM_TARIHI, message.getInvestor().getParticipant().getForeignReal().getForeignRealInfo().getBirthDate());
					spin.put(PARAM_KEY_DOGUM_YERI, message.getInvestor().getParticipant().getForeignReal().getForeignRealInfo().getBirthPlace());
					spin.put(PARAM_KEY_KIMLIK_SERI_NO, message.getInvestor().getParticipant().getForeignReal().getForeignRealInfo().getIdentityNo());
					spin.put(PARAM_KEY_BABA_ADI, message.getInvestor().getParticipant().getForeignReal().getForeignRealInfo().getFatherName());
					spin.put(PARAM_KEY_ANNE_ADI, message.getInvestor().getParticipant().getForeignReal().getForeignRealInfo().getMotherName());
					spin.put(PARAM_KEY_ULKE, message.getInvestor().getParticipant().getForeignReal().getForeignRealInfo().getCountryCode());
					spin.put(PARAM_KEY_CINSIYETI, message.getInvestor().getParticipant().getForeignReal().getForeignRealInfo().getGender());
				} else {
					spin.put(PARAM_KEY_VERGI_KIMLIK_NO, "");
					spin.put(PARAM_KEY_ADI, "");
					spin.put(PARAM_KEY_SOYADI, "");
					spin.put(PARAM_KEY_DOGUM_TARIHI, "");
					spin.put(PARAM_KEY_DOGUM_YERI, "");
					spin.put(PARAM_KEY_KIMLIK_SERI_NO, "");
					spin.put(PARAM_KEY_BABA_ADI, "");
					spin.put(PARAM_KEY_ANNE_ADI, "");
					spin.put(PARAM_KEY_ULKE, "");
					spin.put(PARAM_KEY_CINSIYETI, "");
				}

				spin.put(PARAM_KEY_FOREIGN_BIRTH_DATE, message.getInvestor().getParticipant().getForeignReal().getBirthDate());
			}
			if (ApiUtil.isObjectFilled(message.getInvestor().getParticipant().getForeignLegal())) {
				filledCount++;
				nationtype = KSPConstants.UYRUK_YABANCI;
				idtype     = KSPConstants.KIMLIK_TUZEL;
				
				spin.put(PARAM_KEY_MUKELLEF_TURU,   message.getInvestor().getParticipant().getForeignLegal().getTaxpayerType());
				spin.put(PARAM_KEY_MUKELLEF_TURU,   message.getInvestor().getParticipant().getForeignLegal().getTaxpayerType());
				spin.put(PARAM_KEY_VERGI_KIMLIK_NO, message.getInvestor().getParticipant().getForeignLegal().getTaxIdentityNo());
				spin.put(PARAM_KEY_UNVANI,          message.getInvestor().getParticipant().getForeignLegal().getTitle());
				spin.put(PARAM_KEY_VERGI_DAIRESI,   message.getInvestor().getParticipant().getForeignLegal().getTaxDepartment());
				spin.put(PARAM_KEY_SWIFT_KODU,      message.getInvestor().getParticipant().getForeignLegal().getLei());
				spin.put(PARAM_KEY_SEKTOR_KODU,     message.getInvestor().getParticipant().getForeignLegal().getSectorCode());
				spin.put(PARAM_KEY_ALT_SEKTOR_KODU, message.getInvestor().getParticipant().getForeignLegal().getSubSectorCode());
				spin.put(PARAM_KEY_ULKE,            message.getInvestor().getParticipant().getForeignLegal().getCountryCode());
				 
			}

			if (ApiUtil.isObjectFilled(message.getInvestor().getParticipant().getForeignFund())) {
				filledCount++;
				nationtype = KSPConstants.UYRUK_YABANCI;
				idtype     = KSPConstants.KIMLIK_FON;
			
				spin.put(PARAM_KEY_MUKELLEF_TURU,   message.getInvestor().getParticipant().getForeignFund().getTaxpayerType());
				spin.put(PARAM_KEY_VERGI_KIMLIK_NO, message.getInvestor().getParticipant().getForeignFund().getTaxIdentityNo());
				spin.put(PARAM_KEY_UNVANI,          message.getInvestor().getParticipant().getForeignFund().getTitle());
				spin.put(PARAM_KEY_VERGI_DAIRESI,   message.getInvestor().getParticipant().getForeignFund().getTaxDepartment());
				spin.put(PARAM_KEY_SWIFT_KODU,      message.getInvestor().getParticipant().getForeignFund().getLei());
				spin.put(PARAM_KEY_ULKE,            message.getInvestor().getParticipant().getForeignFund().getCountryCode());
				 

			}

			if (ApiUtil.isObjectFilled(message.getInvestor().getParticipant().getForeignOther())) {
				filledCount++;
				nationtype = KSPConstants.UYRUK_YABANCI;
				idtype     = KSPConstants.KIMLIK_DIGER;
				
				spin.put(PARAM_KEY_MUKELLEF_TURU,   message.getInvestor().getParticipant().getForeignOther().getTaxpayerType());
				spin.put(PARAM_KEY_VERGI_KIMLIK_NO, message.getInvestor().getParticipant().getForeignOther().getTaxIdentityNo());
				spin.put(PARAM_KEY_UNVANI,          message.getInvestor().getParticipant().getForeignOther().getTitle());
				spin.put(PARAM_KEY_VERGI_DAIRESI,   message.getInvestor().getParticipant().getForeignOther().getTaxDepartment());
				spin.put(PARAM_KEY_ULKE,            message.getInvestor().getParticipant().getForeignOther().getCountryCode());
				spin.put(PARAM_KEY_SWIFT_KODU,      message.getInvestor().getParticipant().getForeignOther().getLei());
				 

			}

			spin.put(PARAM_KEY_UYRUK, nationtype);
			spin.put(PARAM_KEY_KIMLIK_TIPI, idtype);

			if (filledCount > 1) {
				throw new KSPException(ErrorConstants.TH251_errorCode, "Birden fazla kimlik tipi girildi. Sadece bir tanesi girilmeli.");
			}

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
			ApiUtil.updateMessage(responseHeader.getMessageId(), responseHeader.getSenderReference(), response, ApiType.UPDATE_INVESTOR_OE_SERVICE_API);
		}
		return response;
	}
 
}
