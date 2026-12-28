package tr.com.mkk.mks.rest.api.v1.sgk.service;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_HESAP_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_HESAP_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_HESAP_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_HIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SGK_KOD;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.lang3.StringUtils;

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
import tr.com.mkk.ksp.common.intface.KSPParameterConstants;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;
import tr.com.mkk.mks.rest.api.util.ApiType;
import tr.com.mkk.mks.rest.api.util.ApiUtil;
import tr.com.mkk.mks.rest.api.v1.model.GenericError;
import tr.com.mkk.mks.rest.api.v1.model.MkkFaultResponse;
import tr.com.mkk.mks.rest.api.v1.model.ResponseHeader;
import tr.com.mkk.mks.rest.api.v1.sgk.model.GuncelSHABilgisiRequest;
import tr.com.mkk.mks.rest.api.v1.sgk.model.GuncelSHABilgisiResponse;
import tr.com.mkk.mks.rest.api.v1.sgk.model.Hesap;
import tr.com.mkk.mks.rest.api.v1.sgk.model.Kiymet;
import tr.com.mkk.mks.rest.api.v1.sgk.model.Sha;
import tr.com.mkk.mks.rest.api.v1.sgk.model.ShaBilgileri;

@Path("sgk")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class GuncelSHABilgisiApi {

	private static final String TAG_NAME_SHA = "sha";

	@POST
	@Path("/guncelSHABilgisi")
	@Consumes({ MediaType.APPLICATION_JSON })
	@Produces({ MediaType.APPLICATION_JSON })
	@Operation(summary = "GÜNCEL SHA BİLGİSİ SORGULAMA SERVİSİ", description = "Güncel SHA Bilgisi Sorgulama Servisi", tags = { "HC Services" })
	@ApiResponses(value = {
	@ApiResponse(responseCode = "200", description = "Successfully retrieved the response", content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = GuncelSHABilgisiResponse.class))),
	@ApiResponse(responseCode = "400", description = "Bad Request", content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = GenericError.class))),
	@ApiResponse(responseCode = "500", description = "Error", content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = MkkFaultResponse.class))) })
	public @Valid @NotNull Response guncelSHABilgisi(@Valid @NotNull @Parameter(in = ParameterIn.DEFAULT, description = "", required = true) GuncelSHABilgisiRequest message) {

		Response response = null;
		ResponseHeader responseHeader = new ResponseHeader();
		GuncelSHABilgisiResponse guncelSHABilgisiResponse = new GuncelSHABilgisiResponse();

		try {
			String requestMessage = new Gson().toJson(message);

			SP messageSP = ApiUtil.createMessageForSgk(
							message.getRequestHeader(),
							responseHeader,
							requestMessage,
							ApiType.HC_GUNCEL_SHA_BILGISI_API,
							true);
			
			SP spIn = new SP(messageSP);

			spIn.setServiceName(MksServiceEnum.OI_HC_GET_CURRENT_SHA_INFO);

			spIn.put(PARAM_KEY_HESAP_ID, message.getHesapId());
			spIn.put(PARAM_KEY_HESAP_NO, message.getHesapNo());
			spIn.put(PARAM_KEY_HIN, message.getHin());
			spIn.put(PARAM_KEY_SGK_KOD, message.getSgkKod());

			SP spOut = ServiceExecuter.executeOIInNewTx(spIn);

			guncelSHABilgisiResponse.setResponseHeader(responseHeader);
			guncelSHABilgisiResponse.setResponse(ApiUtil.getResponseType(null));
			setHesapListesi(spOut, guncelSHABilgisiResponse);

			response = Response.ok().entity(guncelSHABilgisiResponse).build();
		} catch (KSPException e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			guncelSHABilgisiResponse.setResponseHeader(responseHeader);
			guncelSHABilgisiResponse.setResponse(ApiUtil.getResponseType(e));
			guncelSHABilgisiResponse.setHesapListesi(new ArrayList<>());
			response = Response.ok().entity(guncelSHABilgisiResponse).build();
		} catch (Exception e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			MkkFaultResponse fault = ApiUtil.getMkkFaultResponse(responseHeader, e);
			response = Response.serverError().entity(fault).build();
		} finally {
			ApiUtil.updateMessage(responseHeader.getMessageId(), responseHeader.getSenderReference(), response, ApiType.HC_GUNCEL_SHA_BILGISI_API);
		}
		return response;
	}

	@SuppressWarnings("unchecked")
	private void setHesapListesi(SP spOut, GuncelSHABilgisiResponse guncelSHABilgisiResponse) throws KSPException {
		if (!spOut.existsAndNotBlank(PARAM_KEY_HESAP_LIST)) {
			return;
		}

		List<Hesap> hesapListesi = new ArrayList<>();
		ArrayList<HashMap<Object, Object>> hesapRows = spOut.getAsObject(PARAM_KEY_HESAP_LIST, ArrayList.class);

		for (HashMap<Object, Object> row : hesapRows) {
			Hesap hesap = new Hesap();
			hesap.setHesapID(Tools.defaultEmptyIfNull(row.get(KSPParameterConstants.PARAM_KEY_HESAP_ID)));
			hesap.setHesapNo(Tools.defaultEmptyIfNull(row.get(KSPParameterConstants.PARAM_KEY_HESAP_NO)));
			hesap.setBlokeTutar(toBigDecimal(row.get(KSPParameterConstants.PARAM_KEY_BLOKE_TUTAR)));
			hesap.setSubeAd(Tools.defaultEmptyIfNull(row.get(KSPParameterConstants.PARAM_KEY_SUBE_ADI)));
			hesap.setSubeKod(Tools.defaultEmptyIfNull(row.get(KSPParameterConstants.PARAM_KEY_SUBE_KODU)));
			hesap.setTurKod(Tools.defaultEmptyIfNull(row.get(KSPParameterConstants.PARAM_KEY_TUR_KOD)));
			hesap.setVadeBitisTar(Tools.defaultEmptyIfNull(row.get(KSPParameterConstants.PARAM_KEY_VADE_BITIS_TARIHI)));
			hesap.setKiymet(getKiymet(row.get(KSPParameterConstants.PARAM_KEY_KIYMET)));
			hesap.setShabilgileri(getShaBilgileri(row.get(KSPParameterConstants.PARAM_KEY_SHA_BILGILERI)));
			hesapListesi.add(hesap);
		}

		guncelSHABilgisiResponse.setHesapListesi(hesapListesi);
	}

	@SuppressWarnings("unchecked")
	private Kiymet getKiymet(Object kiymetObj) {
		Kiymet kiymet = new Kiymet();
		if (!(kiymetObj instanceof HashMap)) {
			return kiymet;
		}
		HashMap<Object, Object> map = (HashMap<Object, Object>) kiymetObj;
		kiymet.setAltHesap(Tools.defaultEmptyIfNull(map.get(KSPParameterConstants.PARAM_KEY_ALT_HESAP)));
		kiymet.setEkTanim(Tools.defaultEmptyIfNull(map.get(KSPParameterConstants.PARAM_KEY_EK_TANIM)));
		kiymet.setKiymetKod(Tools.defaultEmptyIfNull(map.get(KSPParameterConstants.PARAM_KEY_KIYMET_KOD)));
		kiymet.setKiymetTuru(Tools.defaultEmptyIfNull(map.get(KSPParameterConstants.PARAM_KEY_KIYMET_TURU)));
		kiymet.setMiktar(toBigDecimal(map.get(KSPParameterConstants.PARAM_KEY_MIKTAR)));
		kiymet.setUyeKod(Tools.defaultEmptyIfNull(map.get(KSPParameterConstants.PARAM_KEY_UYE_KODU)));
		return kiymet;
	}

	@SuppressWarnings("unchecked")
	private ShaBilgileri getShaBilgileri(Object shaBilgileriObj) {
		ShaBilgileri shaBilgileri = new ShaBilgileri();
		if (!(shaBilgileriObj instanceof HashMap)) {
			return shaBilgileri;
		}
		HashMap<Object, Object> map = (HashMap<Object, Object>) shaBilgileriObj;
		Object shaObj = map.get(TAG_NAME_SHA);
		if (!(shaObj instanceof ArrayList)) {
			return shaBilgileri;
		}

		List<Sha> shaList = new ArrayList<>();
		for (Object item : (ArrayList<Object>) shaObj) {
			if (!(item instanceof HashMap)) {
				continue;
			}
			HashMap<Object, Object> shaMap = (HashMap<Object, Object>) item;
			Sha sha = new Sha();
			sha.setAciklama(Tools.defaultEmptyIfNull(shaMap.get(KSPParameterConstants.PARAM_KEY_ACIKLAMA)));
			sha.setShakod(toInteger(shaMap.get(KSPParameterConstants.PARAM_KEY_SHA_KOD)));
			sha.setShasira(toInteger(shaMap.get(KSPParameterConstants.PARAM_KEY_SHA_SIRA)));
			sha.setTutar(toBigDecimal(shaMap.get(KSPParameterConstants.PARAM_KEY_TUTAR)));
			shaList.add(sha);
		}
		shaBilgileri.setSha(shaList);
		return shaBilgileri;
	}

	private BigDecimal toBigDecimal(Object value) {
		String str = Tools.defaultEmptyIfNull(value);
		return StringUtils.isBlank(str) ? null : new BigDecimal(str.trim());
	}

	private Integer toInteger(Object value) {
		String str = Tools.defaultEmptyIfNull(value); 
		return StringUtils.isBlank(str) ? null : new BigDecimal(str.trim()).intValue();
	}
}
