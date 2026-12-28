/**
 * @author skilic
 * @since 2025-05-25
 */
package tr.com.mkk.mks.rest.api.v1.th.service;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADRES_IRTIBAT_ADRES1;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADRES_IRTIBAT_ADRES2;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADRES_IRTIBAT_ADRES3;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADRES_IRTIBAT_ADRES_TURU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADRES_IRTIBAT_CEP;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADRES_IRTIBAT_EMAIL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADRES_IRTIBAT_FAX;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADRES_IRTIBAT_IL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADRES_IRTIBAT_ILCE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADRES_IRTIBAT_MAHALLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADRES_IRTIBAT_POSTA_KODU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADRES_IRTIBAT_SEMT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADRES_IRTIBAT_TEL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADRES_IRTIBAT_ULKE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADRES_IRTIBAT_WEB;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADRES_IRTIBAT_YABANCI_BOLGE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADRES_IRTIBAT_YABANCI_IL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ALT_SEKTOR;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ANNE_ADI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BABA_ADI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CINSIYETI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CUSTOMER_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DOGUM_TARIHI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DOGUM_YERI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KIMLIK_SERI_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KIMLIK_TIPI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_SICIL_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MK_FLAG;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MUKELLEF_TURU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORTAKLIK_ORANI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RD_VERGI_NO_SELECTED;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RD_YABANCI_KMLK_NO_SELECTED;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEKTOR;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_REFERENCE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SICIL_KAYIT_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SICIL_KAYIT_TARIHI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SOYADI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SWIFT_KODU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TABLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TC_KIMLIK_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TICARET_SICIL_DAIRESI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ULKE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_UNVANI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_UYRUK;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_VERGI_DAIRESI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_VERGI_KIMLIK_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_YABANCI_KIMLIK_NO;

import java.util.List;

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
import tr.com.mkk.ksp.common.intface.KSPParameterConstants;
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
import tr.com.mkk.mks.rest.api.v1.th.model.MatchIdentitiesServiceRequest;
import tr.com.mkk.mks.rest.api.v1.th.model.MatchIdentitiesServiceRequestAccountParticipant;

@Path("th")
public class MatchIdentitiesApi {

	@POST
	@Path("/match-identities")
	@Consumes(MediaType.APPLICATION_JSON)
	@Produces(MediaType.APPLICATION_JSON)
	@Operation(summary = "Match Identities Service", description = "MatchIdentities Kimlik Eşleştirme Servisi", tags = { "MatchIdentities" })
	@ApiResponses(value = {
	@ApiResponse(responseCode = "200", description = "Successfully retrieved the response", content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = MkkResponse.class))),
	@ApiResponse(responseCode = "400", description = "Bad Request", content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = GenericError.class))),
	@ApiResponse(responseCode = "500", description = "Error", content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = MkkFaultResponse.class))) })
	public @Valid @NotNull Response matchIdentities(@Valid @NotNull @Parameter(in = ParameterIn.DEFAULT, description = "", required = true) MatchIdentitiesServiceRequest message) {
		Response response = null;
		ResponseHeader responseHeader = new ResponseHeader();

		try {
			String requestMessage = new Gson().toJson(message);

			SP messageSP = ApiUtil.createMessage(message.getRequestHeader(), responseHeader, requestMessage, ApiType.MATCH_IDENTITIES_API);

			SP spin = new SP(messageSP);
			spin.setServiceName(MksServiceEnum.OI_MATCH_IDENTITIES);

			spin.put(PARAM_KEY_SENDER_REFERENCE, message.getRequestHeader().getSenderReference());
			spin.put(PARAM_KEY_SENDER_MEMBER,    message.getRequestHeader().getSenderMember());
			spin.put(PARAM_KEY_SENDER,           message.getRequestHeader().getSender());
			spin.put(PARAM_KEY_MEMBER_ID,        message.getMatch().getMemberCode());
			spin.put(PARAM_KEY_ACC_NO,           message.getMatch().getAccountNumber());

			List<MatchIdentitiesServiceRequestAccountParticipant> participants = message.getMatch().getParticipants().getAccountParticipant();
			if (participants != null) {
				for (int index = 0; index < participants.size(); index++) {
					MatchIdentitiesServiceRequestAccountParticipant p = participants.get(index);

					spin.put(PARAM_KEY_TABLE, index, PARAM_KEY_CUSTOMER_ID,    p.getCustomerId());
					spin.put(PARAM_KEY_TABLE, index, PARAM_KEY_MKK_SICIL_NO,   p.getRegistryNumber());
					spin.put(PARAM_KEY_TABLE, index, PARAM_KEY_MUKELLEF_TURU,  p.getTaxpayerType());
					spin.put(PARAM_KEY_TABLE, index, PARAM_KEY_ORTAKLIK_ORANI, p.getPartnershipRatio());

					int filledCount = 0;
					String nationtype = "";
					String idtype = "";

					if (ApiUtil.isObjectFilled(p.getParticipant().getDomesticReal())) {

						filledCount++;
						nationtype = KSPConstants.UYRUK_YERLI;
						idtype = KSPConstants.KIMLIK_GERCEK;

						spin.put(PARAM_KEY_TABLE, index, PARAM_KEY_ADI,          p.getParticipant().getDomesticReal().getName());
						spin.put(PARAM_KEY_TABLE, index, PARAM_KEY_SOYADI,       p.getParticipant().getDomesticReal().getSurname());
						spin.put(PARAM_KEY_TABLE, index, PARAM_KEY_TC_KIMLIK_NO, p.getParticipant().getDomesticReal().getIdentityNumber());
						spin.put(PARAM_KEY_TABLE, index, PARAM_KEY_DOGUM_TARIHI, p.getParticipant().getDomesticReal().getBirthDate());
					}
					if (ApiUtil.isObjectFilled(p.getParticipant().getDomesticLegal())) {
						filledCount++;
						nationtype = KSPConstants.UYRUK_YERLI;
						idtype = KSPConstants.KIMLIK_TUZEL;

						spin.put(PARAM_KEY_TABLE, index, PARAM_KEY_UNVANI,          p.getParticipant().getDomesticLegal().getTitle());
						spin.put(PARAM_KEY_TABLE, index, PARAM_KEY_VERGI_KIMLIK_NO, p.getParticipant().getDomesticLegal().getTaxIdentityNo());
						spin.put(PARAM_KEY_TABLE, index, PARAM_KEY_VERGI_DAIRESI,   p.getParticipant().getDomesticLegal().getTaxDepartment());
						spin.put(PARAM_KEY_TABLE, index, PARAM_KEY_SWIFT_KODU,      p.getParticipant().getDomesticLegal().getLei());
					}
					if (ApiUtil.isObjectFilled(p.getParticipant().getTrust())) {
						filledCount++;
						nationtype = KSPConstants.UYRUK_YERLI;
						idtype = KSPConstants.KIMLIK_YATORTK;

						spin.put(PARAM_KEY_TABLE, index, PARAM_KEY_UNVANI,          p.getParticipant().getTrust().getTitle());
						spin.put(PARAM_KEY_TABLE, index, PARAM_KEY_VERGI_KIMLIK_NO, p.getParticipant().getTrust().getTaxIdentityNo());
						spin.put(PARAM_KEY_TABLE, index, PARAM_KEY_VERGI_DAIRESI,   p.getParticipant().getTrust().getTaxDepartment());
						spin.put(PARAM_KEY_TABLE, index, PARAM_KEY_SWIFT_KODU,      p.getParticipant().getTrust().getLei());
					}
					if (ApiUtil.isObjectFilled(p.getParticipant().getForeignLegal())) {
						filledCount++;
						nationtype = KSPConstants.UYRUK_YABANCI;
						idtype = KSPConstants.KIMLIK_TUZEL;

						spin.put(PARAM_KEY_TABLE, index, PARAM_KEY_UNVANI,          p.getParticipant().getForeignLegal().getTitle());
						spin.put(PARAM_KEY_TABLE, index, PARAM_KEY_SEKTOR,          p.getParticipant().getForeignLegal().getSectorCode());
						spin.put(PARAM_KEY_TABLE, index, PARAM_KEY_ALT_SEKTOR,      p.getParticipant().getForeignLegal().getSubSectorCode());
						spin.put(PARAM_KEY_TABLE, index, PARAM_KEY_VERGI_KIMLIK_NO, p.getParticipant().getForeignLegal().getTaxIdentityNo());
						spin.put(PARAM_KEY_TABLE, index, PARAM_KEY_VERGI_DAIRESI,   p.getParticipant().getForeignLegal().getTaxDepartment());
						spin.put(PARAM_KEY_TABLE, index, PARAM_KEY_SWIFT_KODU,      p.getParticipant().getForeignLegal().getLei());
						spin.put(PARAM_KEY_TABLE, index, PARAM_KEY_ULKE,            p.getParticipant().getForeignLegal().getCountryCode());
					}
					if (ApiUtil.isObjectFilled(p.getParticipant().getForeignReal())) {
						filledCount++;
						nationtype = KSPConstants.UYRUK_YABANCI;
						idtype = KSPConstants.KIMLIK_GERCEK;
						
						String  taxIdentityNo =  p.getParticipant().getForeignReal().getTaxIdentityNo();
						
						if (StringUtils.isNotBlank(taxIdentityNo))
							spin.put(PARAM_KEY_TABLE, index, PARAM_KEY_RD_VERGI_NO_SELECTED, KSPConstants.ONE);
						else
							spin.put(PARAM_KEY_TABLE, index, PARAM_KEY_RD_VERGI_NO_SELECTED, KSPConstants.ZERO);
						
						String foreignIdentityNo =p.getParticipant().getForeignReal().getForeignIdentityNo();
					
						if (StringUtils.isNotBlank(foreignIdentityNo))
							spin.put(PARAM_KEY_TABLE, index, PARAM_KEY_RD_YABANCI_KMLK_NO_SELECTED, KSPConstants.ONE);
						else
							spin.put(PARAM_KEY_TABLE, index, PARAM_KEY_RD_YABANCI_KMLK_NO_SELECTED, KSPConstants.ZERO);
						
						String blueCard =  p.getParticipant().getForeignReal().getBlueCard();

						if (StringUtils.equals(blueCard, KSPConstants.EVET))
							spin.put(PARAM_KEY_TABLE, index, PARAM_KEY_MK_FLAG, KSPConstants.ONE);
						else
							spin.put(PARAM_KEY_TABLE, index, PARAM_KEY_MK_FLAG, KSPConstants.ZERO);
						
						spin.put(PARAM_KEY_TABLE, index, PARAM_KEY_ADI,                p.getParticipant().getForeignReal().getName());
						spin.put(PARAM_KEY_TABLE, index, PARAM_KEY_SOYADI,             p.getParticipant().getForeignReal().getSurname());
						spin.put(PARAM_KEY_TABLE, index, PARAM_KEY_BABA_ADI,           p.getParticipant().getForeignReal().getFatherName());
						spin.put(PARAM_KEY_TABLE, index, PARAM_KEY_ANNE_ADI,           p.getParticipant().getForeignReal().getMotherName());
						spin.put(PARAM_KEY_TABLE, index, PARAM_KEY_ULKE,               p.getParticipant().getForeignReal().getCountryCode());
						spin.put(PARAM_KEY_TABLE, index, PARAM_KEY_DOGUM_YERI,         p.getParticipant().getForeignReal().getBirthPlace());
						spin.put(PARAM_KEY_TABLE, index, PARAM_KEY_DOGUM_TARIHI,       p.getParticipant().getForeignReal().getBirthDate());
						spin.put(PARAM_KEY_TABLE, index, PARAM_KEY_CINSIYETI,          p.getParticipant().getForeignReal().getGender());
						spin.put(PARAM_KEY_TABLE, index, PARAM_KEY_KIMLIK_SERI_NO,     p.getParticipant().getForeignReal().getIdentityNo());
						spin.put(PARAM_KEY_TABLE, index, PARAM_KEY_YABANCI_KIMLIK_NO,  foreignIdentityNo);
						spin.put(PARAM_KEY_TABLE, index, PARAM_KEY_VERGI_KIMLIK_NO,    taxIdentityNo);
						spin.put(PARAM_KEY_TABLE, index, PARAM_KEY_MK_FLAG,            blueCard);// default olarak
					}
					if (ApiUtil.isObjectFilled(p.getParticipant().getDomesticFund())) {
						filledCount++;
						nationtype = KSPConstants.UYRUK_YERLI;
						idtype = KSPConstants.KIMLIK_FON;

						spin.put(PARAM_KEY_TABLE, index, PARAM_KEY_UNVANI,           p.getParticipant().getDomesticFund().getTitle());
						spin.put(PARAM_KEY_TABLE, index, PARAM_KEY_VERGI_KIMLIK_NO,  p.getParticipant().getDomesticFund().getTaxIdentityNo());
						spin.put(PARAM_KEY_TABLE, index, PARAM_KEY_VERGI_DAIRESI,    p.getParticipant().getDomesticFund().getTaxDepartment());
						spin.put(PARAM_KEY_TABLE, index, PARAM_KEY_SWIFT_KODU,       p.getParticipant().getDomesticFund().getLei());
					}
					if (ApiUtil.isObjectFilled(p.getParticipant().getForeignFund())) {
						filledCount++;
						nationtype = KSPConstants.UYRUK_YABANCI;
						idtype = KSPConstants.KIMLIK_FON;

						spin.put(PARAM_KEY_TABLE, index, PARAM_KEY_UNVANI,           p.getParticipant().getForeignFund().getTitle());
						spin.put(PARAM_KEY_TABLE, index, PARAM_KEY_VERGI_KIMLIK_NO,  p.getParticipant().getForeignFund().getTaxIdentityNo());
						spin.put(PARAM_KEY_TABLE, index, PARAM_KEY_VERGI_DAIRESI,    p.getParticipant().getForeignFund().getTaxDepartment());
						spin.put(PARAM_KEY_TABLE, index, PARAM_KEY_SWIFT_KODU,       p.getParticipant().getForeignFund().getLei());
						spin.put(PARAM_KEY_TABLE, index, PARAM_KEY_ULKE,             p.getParticipant().getForeignFund().getCountryCode());
					}
					if (ApiUtil.isObjectFilled(p.getParticipant().getDomesticOther())) {
						filledCount++;
						nationtype = KSPConstants.UYRUK_YERLI;
						idtype = KSPConstants.KIMLIK_DIGER;
						
						spin.put(PARAM_KEY_TABLE, index, PARAM_KEY_UNVANI,          p.getParticipant().getDomesticOther().getTitle());
						spin.put(PARAM_KEY_TABLE, index, PARAM_KEY_VERGI_KIMLIK_NO, p.getParticipant().getDomesticOther().getTaxIdentityNo());
						spin.put(PARAM_KEY_TABLE, index, PARAM_KEY_VERGI_DAIRESI,   p.getParticipant().getDomesticOther().getTaxDepartment());
						spin.put(PARAM_KEY_TABLE, index, PARAM_KEY_SWIFT_KODU,      p.getParticipant().getDomesticOther().getLei());
						spin.put(PARAM_KEY_TABLE, index, PARAM_KEY_ULKE, KSPConstants.TURKIYE);
					}

					if (ApiUtil.isObjectFilled(p.getParticipant().getForeignOther())) {
						filledCount++;
						nationtype = KSPConstants.UYRUK_YABANCI;
						idtype = KSPConstants.KIMLIK_DIGER;

						spin.put(PARAM_KEY_TABLE, index, PARAM_KEY_UNVANI,          p.getParticipant().getForeignOther().getTitle());
						spin.put(PARAM_KEY_TABLE, index, PARAM_KEY_VERGI_KIMLIK_NO, p.getParticipant().getForeignOther().getTaxIdentityNo());
						spin.put(PARAM_KEY_TABLE, index, PARAM_KEY_VERGI_DAIRESI,   p.getParticipant().getForeignOther().getTaxDepartment());
						spin.put(PARAM_KEY_TABLE, index, PARAM_KEY_ULKE,            p.getParticipant().getForeignOther().getCountryCode());
						spin.put(PARAM_KEY_TABLE, index, PARAM_KEY_SWIFT_KODU,      p.getParticipant().getForeignOther().getLei());
					}

					spin.put(PARAM_KEY_TABLE, index, PARAM_KEY_UYRUK, nationtype);
					spin.put(PARAM_KEY_TABLE, index, PARAM_KEY_KIMLIK_TIPI, idtype);

					if (filledCount > 1) {
						throw new KSPException(ErrorConstants.TH251_errorCode, "Birden fazla kimlik tipi girildi. Sadece bir tanesi girilmeli.");
					}
					
					String adresstyaddressType = p.getAddress().getAddressType();
					
					if (ApiUtil.isObjectFilled(p.getAddress())) {
						
						spin.put(PARAM_KEY_TABLE, index, PARAM_KEY_ADRES_IRTIBAT_ADRES_TURU,  adresstyaddressType);
						spin.put(PARAM_KEY_TABLE, index, PARAM_KEY_ADRES_IRTIBAT_CEP,         p.getAddress().getCellTelephoneNumber());
						spin.put(PARAM_KEY_TABLE, index, PARAM_KEY_ADRES_IRTIBAT_EMAIL,       p.getAddress().getEmailAddress());
						spin.put(PARAM_KEY_TABLE, index, PARAM_KEY_ADRES_IRTIBAT_SEMT,        p.getAddress().getDistrict());
						spin.put(PARAM_KEY_TABLE, index, PARAM_KEY_ADRES_IRTIBAT_MAHALLE,     p.getAddress().getWard());
						spin.put(PARAM_KEY_TABLE, index, PARAM_KEY_ADRES_IRTIBAT_ADRES1,      p.getAddress().getAddress1());
						spin.put(PARAM_KEY_TABLE, index, PARAM_KEY_ADRES_IRTIBAT_ADRES2,      p.getAddress().getAddress2());
						spin.put(PARAM_KEY_TABLE, index, PARAM_KEY_ADRES_IRTIBAT_ADRES3,      p.getAddress().getAddress3());
						
						spin.put(PARAM_KEY_TABLE, index, PARAM_KEY_ADRES_IRTIBAT_TEL,         "");
						spin.put(PARAM_KEY_TABLE, index, PARAM_KEY_ADRES_IRTIBAT_FAX,         "");
						spin.put(PARAM_KEY_TABLE, index, PARAM_KEY_ADRES_IRTIBAT_WEB,         "");
						spin.put(PARAM_KEY_TABLE, index, PARAM_KEY_ADRES_IRTIBAT_POSTA_KODU,  "");
						spin.put(PARAM_KEY_TABLE, index, PARAM_KEY_ADRES_IRTIBAT_ILCE,        "");
						spin.put(PARAM_KEY_TABLE, index, PARAM_KEY_ADRES_IRTIBAT_IL,          "");
						spin.put(PARAM_KEY_TABLE, index, PARAM_KEY_TICARET_SICIL_DAIRESI,     "");
						spin.put(PARAM_KEY_TABLE, index, PARAM_KEY_SICIL_KAYIT_TARIHI,        "");
						spin.put(PARAM_KEY_TABLE, index, PARAM_KEY_SICIL_KAYIT_NO,            "");
						spin.put(PARAM_KEY_TABLE, index, PARAM_KEY_SEKTOR,                    "");
						spin.put(PARAM_KEY_TABLE, index, PARAM_KEY_ALT_SEKTOR,                "");
						
						
						if(	StringUtils.equals(adresstyaddressType,          KSPConstants.ADRES_TURU_ADNKS) ) 
							spin.put(PARAM_KEY_TABLE, index, PARAM_KEY_ADRES_IRTIBAT_ULKE,       KSPConstants.TURKIYE);
						else
							spin.put(PARAM_KEY_TABLE, index, PARAM_KEY_ADRES_IRTIBAT_ULKE,       "");
						
						
						
						if (ApiUtil.isObjectFilled(p.getAddress().getDomesticAddress())) {

							spin.put(PARAM_KEY_TABLE, index, PARAM_KEY_ADRES_IRTIBAT_POSTA_KODU, p.getAddress().getDomesticAddress().getPostalCode());
							spin.put(PARAM_KEY_TABLE, index, PARAM_KEY_ADRES_IRTIBAT_ILCE,       p.getAddress().getDomesticAddress().getTownship());
							spin.put(PARAM_KEY_TABLE, index, PARAM_KEY_ADRES_IRTIBAT_IL,         p.getAddress().getDomesticAddress().getCity());
							spin.put(PARAM_KEY_TABLE, index, PARAM_KEY_ADRES_IRTIBAT_ULKE,       KSPConstants.TURKIYE);
						}
						
						if (ApiUtil.isObjectFilled(p.getAddress().getForeignAddress())) {
							// foreignAddress
							spin.put(PARAM_KEY_TABLE, index, PARAM_KEY_ADRES_IRTIBAT_ULKE,          p.getAddress().getForeignAddress().getCountryCode());
							spin.put(PARAM_KEY_TABLE, index, PARAM_KEY_ADRES_IRTIBAT_POSTA_KODU,    p.getAddress().getForeignAddress().getPostalCode());
							spin.put(PARAM_KEY_TABLE, index, PARAM_KEY_ADRES_IRTIBAT_YABANCI_IL,    p.getAddress().getForeignAddress().getCity());
							spin.put(PARAM_KEY_TABLE, index, PARAM_KEY_ADRES_IRTIBAT_YABANCI_BOLGE, p.getAddress().getForeignAddress().getRegion());
						}
					}
					}
			}

			SP spOut = ServiceExecuter.executeOIInNewTx(spin);

			MkkResponse mkkResponse = ApiUtil.getMkkResponse(responseHeader,
							spOut.existsAndNotBlank(KSPParameterConstants.PARAM_KEY_ERROR_DESC) ? new Exception(spOut .getAsString(KSPParameterConstants.PARAM_KEY_ERROR_DESC)) : null);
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
			ApiUtil.updateMessage(responseHeader.getMessageId(), responseHeader.getSenderReference(), response, ApiType.MATCH_IDENTITIES_API);
		}
		return response;
	}

}
