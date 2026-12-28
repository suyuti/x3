package tr.com.mkk.mks.rest.api.v1.inv.service;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_REFERENCE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SOYADI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TC_KIMLIK_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DOGUM_TARIHI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_UNVANI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_VERGI_KIMLIK_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_VERGI_DAIRESI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SWIFT_KODU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ULKE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_UYRUK;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KIMLIK_TIPI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MUKELLEF_TURU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADRES_IRTIBAT_ADRES_TURU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADRES_IRTIBAT_CEP;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADRES_IRTIBAT_EMAIL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADRES_IRTIBAT_SEMT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADRES_IRTIBAT_MAHALLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADRES_IRTIBAT_ADRES1;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADRES_IRTIBAT_ADRES2;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADRES_IRTIBAT_ADRES3;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADRES_IRTIBAT_POSTA_KODU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BABA_ADI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ANNE_ADI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DOGUM_YERI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CINSIYETI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_YABANCI_KIMLIK_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KIMLIK_SERI_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MK_FLAG;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEKTOR;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ALT_SEKTOR;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADRES_IRTIBAT_ILCE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADRES_IRTIBAT_IL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADRES_IRTIBAT_ULKE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADRES_IRTIBAT_YABANCI_IL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADRES_IRTIBAT_FAX;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADRES_IRTIBAT_WEB;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADRES_IRTIBAT_YABANCI_BOLGE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADRES_IRTIBAT_TEL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SICIL_KAYIT_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TICARET_SICIL_DAIRESI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SICIL_KAYIT_TARIHI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RD_VERGI_NO_SELECTED;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RD_YABANCI_KMLK_NO_SELECTED;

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
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;
import tr.com.mkk.mks.rest.api.util.ApiType;
import tr.com.mkk.mks.rest.api.util.ApiUtil;
import tr.com.mkk.mks.rest.api.v1.inv.model.CreateInvestorServiceRequest;
import tr.com.mkk.mks.rest.api.v1.model.GenericError;
import tr.com.mkk.mks.rest.api.v1.model.MkkFaultResponse;
import tr.com.mkk.mks.rest.api.v1.model.MkkResponse;
import tr.com.mkk.mks.rest.api.v1.model.ResponseHeader;

@Path("inv")
public class CreateInvestorApi {

	@POST
	@Path("/create-investor")
	@Consumes(MediaType.APPLICATION_JSON)
	@Produces(MediaType.APPLICATION_JSON)
	@Operation(summary = "Create Investor Service", description = "CreateInvestor - Hesapsız Sicil Oluşturma", tags = {
					"Investor" })
	@ApiResponses(value = {
					@ApiResponse(responseCode = "200", description = "Successfully retrieved the response", content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = MkkResponse.class))),
					@ApiResponse(responseCode = "400", description = "Bad Request", content = @Content(mediaType = "application/json", schema = @Schema(implementation = GenericError.class))),
					@ApiResponse(responseCode = "500", description = "Error", content = @Content(mediaType = "application/json", schema = @Schema(implementation = MkkFaultResponse.class))) })
	public @Valid @NotNull Response createInvestor(
					@Valid @NotNull @Parameter(in = ParameterIn.DEFAULT, description = "", required = true) CreateInvestorServiceRequest message) {
		Response response = null;
		ResponseHeader responseHeader = new ResponseHeader();

		try {
			String requestMessage = new Gson().toJson(message);

			SP messageSP = ApiUtil.createMessage(message.getRequestHeader(), responseHeader, requestMessage, ApiType.CREATE_INVESTOR_OE_SERVICE_API);

			SP spin = new SP(messageSP);
			spin.setServiceName(MksServiceEnum.OI_CREATE_INVESTOR);

			spin.put(PARAM_KEY_MEMBER_ID,        message.getRequestHeader().getSenderMember());
			spin.put(PARAM_KEY_SENDER_REFERENCE, message.getRequestHeader().getSenderReference());
			spin.put(PARAM_KEY_SENDER_MEMBER,    message.getRequestHeader().getSenderMember());
			spin.put(PARAM_KEY_SENDER,           message.getRequestHeader().getSender());

			 int filledCount = 0;
			String nationtype = "";
			String idtype = "";

			if (ApiUtil.isObjectFilled(message.getInvestor().getIdInfo().getDomesticReal())) {
				filledCount++;
				nationtype = KSPConstants.UYRUK_YERLI;
				idtype = KSPConstants.KIMLIK_GERCEK;
				
				spin.put(PARAM_KEY_ADI,          message.getInvestor().getIdInfo().getDomesticReal().getName());
				spin.put(PARAM_KEY_SOYADI,       message.getInvestor().getIdInfo().getDomesticReal().getSurname());
				spin.put(PARAM_KEY_TC_KIMLIK_NO, message.getInvestor().getIdInfo().getDomesticReal().getIdentityNumber());
				spin.put(PARAM_KEY_DOGUM_TARIHI, message.getInvestor().getIdInfo().getDomesticReal().getBirthDate());
				
			} 
			
			if (ApiUtil.isObjectFilled(message.getInvestor().getIdInfo().getDomesticLegal())) {
				filledCount++;
				nationtype = KSPConstants.UYRUK_YERLI;
				idtype = KSPConstants.KIMLIK_TUZEL;
				
				spin.put(PARAM_KEY_UNVANI,          message.getInvestor().getIdInfo().getDomesticLegal().getTitle());
				spin.put(PARAM_KEY_VERGI_KIMLIK_NO, message.getInvestor().getIdInfo().getDomesticLegal().getTaxIdentityNo());
				spin.put(PARAM_KEY_VERGI_DAIRESI,   message.getInvestor().getIdInfo().getDomesticLegal().getTaxDepartment());
				spin.put(PARAM_KEY_SWIFT_KODU,      message.getInvestor().getIdInfo().getDomesticLegal().getLei());
				
			} 
			
			if (ApiUtil.isObjectFilled(message.getInvestor().getIdInfo().getTrust())) {
				filledCount++;
				nationtype = KSPConstants.UYRUK_YERLI;
				idtype = KSPConstants.KIMLIK_YATORTK;
				
				spin.put(PARAM_KEY_UNVANI,          message.getInvestor().getIdInfo().getTrust().getTitle());
				spin.put(PARAM_KEY_VERGI_KIMLIK_NO, message.getInvestor().getIdInfo().getTrust().getTaxIdentityNo());
				spin.put(PARAM_KEY_VERGI_DAIRESI,   message.getInvestor().getIdInfo().getTrust().getTaxDepartment());
				spin.put(PARAM_KEY_SWIFT_KODU,      message.getInvestor().getIdInfo().getTrust().getLei());
				
			}else if (ApiUtil.isObjectFilled(message.getInvestor().getIdInfo().getDomesticFund())) {
				filledCount++;
				nationtype = KSPConstants.UYRUK_YERLI;
				idtype = KSPConstants.KIMLIK_FON;
				
				spin.put(PARAM_KEY_UNVANI,          message.getInvestor().getIdInfo().getDomesticFund().getTitle());
				spin.put(PARAM_KEY_VERGI_KIMLIK_NO, message.getInvestor().getIdInfo().getDomesticFund().getTaxIdentityNo());
				spin.put(PARAM_KEY_VERGI_DAIRESI,   message.getInvestor().getIdInfo().getDomesticFund().getTaxDepartment());
				spin.put(PARAM_KEY_SWIFT_KODU,      message.getInvestor().getIdInfo().getDomesticFund().getLei());
				
			}
			if (ApiUtil.isObjectFilled(message.getInvestor().getIdInfo().getDomesticOther())) {
				filledCount++;
				nationtype = KSPConstants.UYRUK_YERLI;
				idtype = KSPConstants.KIMLIK_DIGER;
				
				spin.put(PARAM_KEY_UNVANI,          message.getInvestor().getIdInfo().getDomesticOther().getTitle());
				spin.put(PARAM_KEY_VERGI_KIMLIK_NO, message.getInvestor().getIdInfo().getDomesticOther().getTaxIdentityNo());
				spin.put(PARAM_KEY_VERGI_DAIRESI,   message.getInvestor().getIdInfo().getDomesticOther().getTaxDepartment());
				spin.put(PARAM_KEY_SWIFT_KODU,      message.getInvestor().getIdInfo().getDomesticOther().getLei());
				spin.put(PARAM_KEY_ULKE, KSPConstants.TURKIYE);
				
				
			}
			if (ApiUtil.isObjectFilled(message.getInvestor().getIdInfo().getForeignReal())) {
				filledCount++;
				nationtype = KSPConstants.UYRUK_YABANCI;
				idtype = KSPConstants.KIMLIK_GERCEK;
				
				spin.put(PARAM_KEY_ADI,               message.getInvestor().getIdInfo().getForeignReal().getName());
				spin.put(PARAM_KEY_SOYADI,            message.getInvestor().getIdInfo().getForeignReal().getSurname());
				spin.put(PARAM_KEY_BABA_ADI,          message.getInvestor().getIdInfo().getForeignReal().getFatherName());
				spin.put(PARAM_KEY_ANNE_ADI,          message.getInvestor().getIdInfo().getForeignReal().getMotherName());
				spin.put(PARAM_KEY_ULKE,              message.getInvestor().getIdInfo().getForeignReal().getCountryCode());
				spin.put(PARAM_KEY_DOGUM_YERI,        message.getInvestor().getIdInfo().getForeignReal().getBirthPlace());
				spin.put(PARAM_KEY_DOGUM_TARIHI,      message.getInvestor().getIdInfo().getForeignReal().getBirthDate());
				spin.put(PARAM_KEY_CINSIYETI,         message.getInvestor().getIdInfo().getForeignReal().getGender());
			
				
				String foreignIdentityNo = message.getInvestor().getIdInfo().getForeignReal().getForeignIdentityNo();
				String  taxIdentityNo = message.getInvestor().getIdInfo().getForeignReal().getTaxIdentityNo();
				
				spin.put(PARAM_KEY_YABANCI_KIMLIK_NO, foreignIdentityNo);
				spin.put(PARAM_KEY_VERGI_KIMLIK_NO, taxIdentityNo);
				if (StringUtils.isNotBlank(taxIdentityNo))
					spin.put(PARAM_KEY_RD_VERGI_NO_SELECTED, KSPConstants.ONE);
				else
					spin.put(PARAM_KEY_RD_VERGI_NO_SELECTED, KSPConstants.ZERO);
				
				
				if (StringUtils.isNotBlank(foreignIdentityNo))
					spin.put(PARAM_KEY_RD_YABANCI_KMLK_NO_SELECTED, KSPConstants.ONE);
				else
					spin.put(PARAM_KEY_RD_YABANCI_KMLK_NO_SELECTED, KSPConstants.ZERO);
				
				
				spin.put(PARAM_KEY_KIMLIK_SERI_NO,    message.getInvestor().getIdInfo().getForeignReal().getIdentityNo());
				
				String blueCard =  message.getInvestor().getIdInfo().getForeignReal().getBlueCard();
				
				if (StringUtils.equals(blueCard, KSPConstants.EVET))
					spin.put(PARAM_KEY_MK_FLAG, KSPConstants.ONE);
				else
					spin.put(PARAM_KEY_MK_FLAG, KSPConstants.ZERO);

			}
			if (ApiUtil.isObjectFilled(message.getInvestor().getIdInfo().getForeignLegal())) {
				filledCount++;
				nationtype = KSPConstants.UYRUK_YABANCI; 
				idtype = KSPConstants.KIMLIK_TUZEL;
				
				spin.put(PARAM_KEY_UNVANI,          message.getInvestor().getIdInfo().getForeignLegal().getTitle());
				spin.put(PARAM_KEY_SEKTOR,          message.getInvestor().getIdInfo().getForeignLegal().getSectorCode());
				spin.put(PARAM_KEY_ALT_SEKTOR,      message.getInvestor().getIdInfo().getForeignLegal().getSubSectorCode());
				spin.put(PARAM_KEY_VERGI_KIMLIK_NO, message.getInvestor().getIdInfo().getForeignLegal().getTaxIdentityNo());
				spin.put(PARAM_KEY_VERGI_DAIRESI,   message.getInvestor().getIdInfo().getForeignLegal().getTaxDepartment());
				spin.put(PARAM_KEY_SWIFT_KODU,      message.getInvestor().getIdInfo().getForeignLegal().getLei());
				spin.put(PARAM_KEY_ULKE,            message.getInvestor().getIdInfo().getForeignLegal().getCountryCode());
				
			}
			
			if (ApiUtil.isObjectFilled(message.getInvestor().getIdInfo().getForeignFund())) {
				filledCount++;
				nationtype = KSPConstants.UYRUK_YABANCI; 
				idtype =  KSPConstants.KIMLIK_FON; 
				
				spin.put(PARAM_KEY_UNVANI,          message.getInvestor().getIdInfo().getForeignFund().getTitle());
				spin.put(PARAM_KEY_VERGI_KIMLIK_NO, message.getInvestor().getIdInfo().getForeignFund().getTaxIdentityNo());
				spin.put(PARAM_KEY_VERGI_DAIRESI,   message.getInvestor().getIdInfo().getForeignFund().getTaxDepartment());
				spin.put(PARAM_KEY_SWIFT_KODU,      message.getInvestor().getIdInfo().getForeignFund().getLei());
				spin.put(PARAM_KEY_ULKE,            message.getInvestor().getIdInfo().getForeignFund().getCountryCode());
				
			}    
			
			if (ApiUtil.isObjectFilled(message.getInvestor().getIdInfo().getForeignOther())) {
				filledCount++;
				nationtype = KSPConstants.UYRUK_YABANCI; 
				idtype     = KSPConstants.KIMLIK_DIGER; 
				
				spin.put(PARAM_KEY_UNVANI,          message.getInvestor().getIdInfo().getForeignOther().getTitle());
				spin.put(PARAM_KEY_VERGI_KIMLIK_NO, message.getInvestor().getIdInfo().getForeignOther().getTaxIdentityNo());
				spin.put(PARAM_KEY_VERGI_DAIRESI,   message.getInvestor().getIdInfo().getForeignOther().getTaxDepartment());
				spin.put(PARAM_KEY_ULKE,            message.getInvestor().getIdInfo().getForeignOther().getCountryCode());
				spin.put(PARAM_KEY_SWIFT_KODU,      message.getInvestor().getIdInfo().getForeignOther().getLei());
			} 

			spin.put(PARAM_KEY_UYRUK, nationtype);
			spin.put(PARAM_KEY_KIMLIK_TIPI, idtype);
			spin.put(PARAM_KEY_MUKELLEF_TURU, message.getInvestor().getTaxPayerType());

			 if (filledCount > 1) {
					throw new KSPException(ErrorConstants.TH251_errorCode, "Birden fazla kimlik tipi girildi. Sadece bir tanesi girilmeli.");
			 }
			
			
				String adresstyaddressType = message.getInvestor().getAddress().getAddressType();
				
				if (ApiUtil.isObjectFilled(message.getInvestor().getAddress())) {
				
				
				spin.put(PARAM_KEY_ADRES_IRTIBAT_ADRES_TURU, adresstyaddressType);
				spin.put(PARAM_KEY_ADRES_IRTIBAT_CEP,     message.getInvestor().getAddress().getCellTelephoneNumber());
				spin.put(PARAM_KEY_ADRES_IRTIBAT_EMAIL,   message.getInvestor().getAddress().getEmailAddress());
				spin.put(PARAM_KEY_ADRES_IRTIBAT_SEMT,    message.getInvestor().getAddress().getDistrict());
				spin.put(PARAM_KEY_ADRES_IRTIBAT_MAHALLE, message.getInvestor().getAddress().getWard());
				spin.put(PARAM_KEY_ADRES_IRTIBAT_ADRES1,  message.getInvestor().getAddress().getAddress1());
				spin.put(PARAM_KEY_ADRES_IRTIBAT_ADRES2,  message.getInvestor().getAddress().getAddress2());
				spin.put(PARAM_KEY_ADRES_IRTIBAT_ADRES3,  message.getInvestor().getAddress().getAddress3());
				
				spin.put(PARAM_KEY_ADRES_IRTIBAT_TEL,         "");
				spin.put(PARAM_KEY_ADRES_IRTIBAT_FAX,         "");
				spin.put(PARAM_KEY_ADRES_IRTIBAT_WEB,         "");
				spin.put(PARAM_KEY_ADRES_IRTIBAT_POSTA_KODU,  "");
				spin.put(PARAM_KEY_ADRES_IRTIBAT_ILCE,        "");
				spin.put(PARAM_KEY_ADRES_IRTIBAT_IL,          "");
				spin.put(PARAM_KEY_TICARET_SICIL_DAIRESI,"");
				spin.put(PARAM_KEY_SICIL_KAYIT_TARIHI,"");
				spin.put(PARAM_KEY_SICIL_KAYIT_NO,"");
				spin.put(PARAM_KEY_SEKTOR,"");
				spin.put(PARAM_KEY_ALT_SEKTOR,"");
				
				if(	StringUtils.equals(adresstyaddressType,          KSPConstants.ADRES_TURU_ADNKS) ) 
					spin.put(PARAM_KEY_ADRES_IRTIBAT_ULKE,       KSPConstants.TURKIYE);
				else
					spin.put(PARAM_KEY_ADRES_IRTIBAT_ULKE,       "");
				
				if (ApiUtil.isObjectFilled(message.getInvestor().getAddress().getDomesticAddress())) {
					spin.put(PARAM_KEY_ADRES_IRTIBAT_POSTA_KODU, message.getInvestor().getAddress().getDomesticAddress().getPostalCode());
					spin.put(PARAM_KEY_ADRES_IRTIBAT_ILCE,       message.getInvestor().getAddress().getDomesticAddress().getTownship());
					spin.put(PARAM_KEY_ADRES_IRTIBAT_IL,         message.getInvestor().getAddress().getDomesticAddress().getCity());
					spin.put(PARAM_KEY_ADRES_IRTIBAT_ULKE,       KSPConstants.TURKIYE);
				}
				if (ApiUtil.isObjectFilled(message.getInvestor().getAddress().getForeignAddress())) {
					spin.put(PARAM_KEY_ADRES_IRTIBAT_ULKE,          message.getInvestor().getAddress().getForeignAddress().getCountryCode());
					spin.put(PARAM_KEY_ADRES_IRTIBAT_POSTA_KODU,    message.getInvestor().getAddress().getForeignAddress().getPostalCode());
					spin.put(PARAM_KEY_ADRES_IRTIBAT_ILCE,          message.getInvestor().getAddress().getForeignAddress().getTownship());
					spin.put(PARAM_KEY_ADRES_IRTIBAT_YABANCI_IL,    message.getInvestor().getAddress().getForeignAddress().getCity());
					spin.put(PARAM_KEY_ADRES_IRTIBAT_YABANCI_BOLGE, message.getInvestor().getAddress().getForeignAddress().getRegion());
				}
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
			ApiUtil.updateMessage(responseHeader.getMessageId(), responseHeader.getSenderReference(), response,
							ApiType.CREATE_INVESTOR_OE_SERVICE_API);
		}
		return response;
	}


}
