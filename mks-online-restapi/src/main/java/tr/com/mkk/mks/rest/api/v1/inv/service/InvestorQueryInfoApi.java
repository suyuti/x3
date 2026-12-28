package tr.com.mkk.mks.rest.api.v1.inv.service;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BIRTH_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FATHER_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FIRST_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FOREIGN_FLAG;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_GERCEK_TUZEL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LAST_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MERNIS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_QUALIFICATION_STAT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REG_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TAX_DEPARTMENT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TAX_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TITLE;

import java.util.ArrayList;
import java.util.List;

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
import tr.com.mkk.mks.rest.api.v1.inv.model.InvestorInfoServiceResult;
import tr.com.mkk.mks.rest.api.v1.inv.model.InvestorResultInfoServiceRequest;
import tr.com.mkk.mks.rest.api.v1.inv.model.InvestorResultInfoServiceResponse;
import tr.com.mkk.mks.rest.api.v1.model.GenericError;
import tr.com.mkk.mks.rest.api.v1.model.MkkFaultResponse;
import tr.com.mkk.mks.rest.api.v1.model.ResponseHeader;

@Path("inv")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class InvestorQueryInfoApi {
	@POST
	@Path("/investor-query-info")
	@Consumes({ "application/json" })
	@Produces({ "application/json" })
	@Operation(summary = "InvestorServiceResultInfo Service", description = "Yatırımcı Sorgulama Servisi", tags = { "Investor" })
	@ApiResponses(value = {
					@ApiResponse(responseCode = "200", description = "Successfully retrieved the response", content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = InvestorResultInfoServiceResponse.class))),
					@ApiResponse(responseCode = "400", description = "Bad Request", content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = GenericError.class))),
					@ApiResponse(responseCode = "500", description = "Error", content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = MkkFaultResponse.class))) })
	public @Valid @NotNull Response getInvestorQueryInfo(
					@Valid @NotNull @Parameter(in = ParameterIn.DEFAULT, description = "", required = true) InvestorResultInfoServiceRequest message) {
		Response response = null;
		ResponseHeader responseHeader = new ResponseHeader();
		InvestorResultInfoServiceResponse investorResultInfoResponse = new InvestorResultInfoServiceResponse();
		try {

			String requestMessage = new Gson().toJson(message);

			SP messageSP = ApiUtil.createMessage(message.getRequestHeader(), responseHeader, requestMessage, ApiType.INV_QUERY_INFO_OE_SERVICE_API);

			String identityNumber = message.getIdentityNumber();
			String accountNumber  = message.getAccountNumber();
			String taxIdentityNo  = message.getTaxIdentityNo();
			String memberId       = message.getMemberId();

			validateRequestParams(identityNumber, accountNumber, memberId, taxIdentityNo);

			SP spIn = new SP(messageSP);
			
			spIn.setServiceName(MksServiceEnum.OI_GET_INVESTORS_INFO);
			spIn.put(PARAM_KEY_TAX_NO,    taxIdentityNo);
			spIn.put(PARAM_KEY_MEMBER_ID, memberId);
			spIn.put(PARAM_KEY_MERNIS,    identityNumber);
			spIn.put(PARAM_KEY_ACC_NO,    accountNumber);
			spIn.put(PARAM_KEY_SENDER_MEMBER, message.getRequestHeader().getSenderMember());
			
			SP spOut = ServiceExecuter.executeOIInNewTx(spIn);

			investorResultInfoResponse.setResponseHeader(responseHeader);
			investorResultInfoResponse.setResponse(ApiUtil.getResponseType(null));

			List<InvestorInfoServiceResult> responseInfoList = new ArrayList<>();

			for (int i = 0; i < spOut.getSize(PARAM_KEY_LIST); i++) {
				InvestorInfoServiceResult invInfoServiceResult = new InvestorInfoServiceResult();

				String name          = spOut.getAsString(PARAM_KEY_LIST, i, PARAM_KEY_FIRST_NAME);
				String title         = spOut.getAsString(PARAM_KEY_LIST, i, PARAM_KEY_TITLE);
				String idType        = spOut.getAsString(PARAM_KEY_LIST, i, PARAM_KEY_GERCEK_TUZEL);
				String nation        = spOut.getAsString(PARAM_KEY_LIST, i, PARAM_KEY_FOREIGN_FLAG);
				identityNumber       = spOut.getAsString(PARAM_KEY_LIST, i, PARAM_KEY_MERNIS);
				taxIdentityNo        = spOut.getAsString(PARAM_KEY_LIST, i, PARAM_KEY_TAX_NO);
				String surname       = spOut.getAsString(PARAM_KEY_LIST, i, PARAM_KEY_LAST_NAME);
				String birthDate     = spOut.getAsString(PARAM_KEY_LIST, i, PARAM_KEY_BIRTH_DATE);
				String fatherName    = spOut.getAsString(PARAM_KEY_LIST, i, PARAM_KEY_FATHER_NAME);
				String taxDepartment = spOut.getAsString(PARAM_KEY_LIST, i, PARAM_KEY_TAX_DEPARTMENT);

				invInfoServiceResult.setIdType(idType);
				invInfoServiceResult.setNation(nation);

				if (isDomesticReal(nation, idType)) {
					title = taxIdentityNo = taxDepartment = fatherName = "";
				} else if (isInstitutionalOrFundOrOther(nation, idType)) {
					name = surname = fatherName = identityNumber = birthDate = "";
				} else if (isDomesticOther(nation, idType)) {
					name = surname = fatherName = identityNumber = "";
				} else if (isForeignReal(nation, idType)) {
					title = "";
				}

				invInfoServiceResult.setTaxDepartment(taxDepartment);
				invInfoServiceResult.setFatherName(fatherName);
				invInfoServiceResult.setName(name);
				invInfoServiceResult.setMernis(identityNumber);
				invInfoServiceResult.setSurname(surname);
				invInfoServiceResult.setTitle(title);
				invInfoServiceResult.setQualificationStat( spOut.getAsString(PARAM_KEY_LIST, i, PARAM_KEY_QUALIFICATION_STAT));
				invInfoServiceResult.setRegistryNumber(spOut.getAsString(PARAM_KEY_LIST, i, PARAM_KEY_REG_NO));
				invInfoServiceResult.setTaxIdentityNo(taxIdentityNo);
				invInfoServiceResult.setBirthDate(birthDate);
				responseInfoList.add(invInfoServiceResult);
			}

			investorResultInfoResponse.setInvestorInfoServiceResultList(responseInfoList);
			response = Response.ok().entity(investorResultInfoResponse).build();

		} catch (KSPException e) {
			MkkLogger.log(MkkLevel.ERROR, e);

			investorResultInfoResponse.setResponseHeader(responseHeader);
			investorResultInfoResponse.setResponse(ApiUtil.getResponseType(e));
			investorResultInfoResponse.setInvestorInfoServiceResultList(new ArrayList<>());
			response = Response.ok().entity(investorResultInfoResponse).build();
		} catch (Exception e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			MkkFaultResponse fault = ApiUtil.getMkkFaultResponse(responseHeader, e);
			response = Response.serverError().entity(fault).build();
		} finally {
			ApiUtil.updateMessage(responseHeader.getMessageId(), responseHeader.getSenderReference(), response,
							ApiType.INV_QUERY_INFO_OE_SERVICE_API);
		}
		return response;
	}

	private boolean isDomesticReal(String nation, String idType) {
		return KSPConstants.NATION_DOMESTIC.equals(nation) && KSPConstants.IDTYPE_REAL.equals(idType);
	}

	private boolean isInstitutionalOrFundOrOther(String nation, String idType) {
		return (KSPConstants.IDTYPE_LEGAL.equals(idType) || KSPConstants.IDTYPE_FUND.equals(idType))
						|| (KSPConstants.NATION_FOREIGN.equals(nation) && KSPConstants.IDTYPE_OTHER.equals(idType))
						|| KSPConstants.IDTYPE_TRUST.equals(idType);
	}

	private boolean isDomesticOther(String nation, String idType) {
		return KSPConstants.NATION_DOMESTIC.equals(nation) && KSPConstants.IDTYPE_OTHER.equals(idType);
	}

	private boolean isForeignReal(String nation, String idType) {
		return KSPConstants.NATION_FOREIGN.equals(nation) && KSPConstants.IDTYPE_REAL.equals(idType);
	}

	private void validateRequestParams(String identityNumber, String accountNumber, String memberId, String taxIdentityNo) throws KSPException {
		boolean hasIdentity = identityNumber != null;
		boolean hasAccount = accountNumber != null;
		boolean hasMember = memberId != null;
		boolean hasTax = taxIdentityNo != null;

		if (isValidCombination(hasAccount, hasMember, hasIdentity, hasTax)) 
			return;

		handleInvalidCombinations(hasAccount, hasMember, hasIdentity, hasTax);
	}

	private boolean isValidCombination(boolean hasAccount, boolean hasMember, boolean hasIdentity, boolean hasTax) {
		if (hasAccount && hasMember && !hasIdentity && !hasTax) 
			return true;
		if (hasIdentity && !hasAccount && !hasMember && !hasTax) 
			return true;
		
		return hasTax && !hasAccount && !hasMember && !hasIdentity;
	}

	private void handleInvalidCombinations(boolean hasAccount, boolean hasMember, boolean hasIdentity, boolean hasTax) throws KSPException {

		if (hasAccount || hasMember) {
		    if (!(hasAccount && hasMember)) {
		        throw new KSPException(ErrorConstants.TH246_errorCode, "Hesap numarası ve üye kodu birlikte gönderilmelidir.");
		    }
		    if (hasIdentity || hasTax) {
		        throw new KSPException(ErrorConstants.TH247_errorCode, "Hesap numarası ve üye kodu gönderildiğinde TC/Yabancı Kimlik numarası ve Vergi kimlik numarası gönderilmemelidir.");
		    }
		} else {
		    if (!hasIdentity && !hasTax) {
		        throw new KSPException(ErrorConstants.TH250_errorCode, "Sorgulama için gerekli bilgiler sağlanmadı.");
		    }
		}

		if (hasIdentity && hasTax) {
		    throw new KSPException(ErrorConstants.TH248_errorCode, "TC/Yabancı kimlik numarası gönderildiğinde diğer sorgulama parametreleri gönderilmemelidir.");
		}

		if (hasTax) {
		    throw new KSPException(ErrorConstants.TH249_errorCode, "Vergi kimlik numarası gönderildiğinde diğer sorgulama parametreleri gönderilmemelidir.");
		}

	    throw new KSPException(ErrorConstants.TH250_errorCode, "Hesap bilgileri eksik. Ya hesap numarası ve üye kodu birlikte gönderilmeli ya da sadece kimlik/vergi numarası gönderilmelidir.");

	}
}
