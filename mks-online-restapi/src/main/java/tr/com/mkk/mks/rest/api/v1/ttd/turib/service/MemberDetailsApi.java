package tr.com.mkk.mks.rest.api.v1.ttd.turib.service;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LICENCE_NUMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_TYPE_CODE;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MEMBER_DETAIL_MEMBER_CONTACT_INFO;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MEMBER_DETAIL_WAREHOUSE_INFO;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MEMBER_DETAIL_COUNTY_CODE;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MEMBER_DETAIL_LICENCE_INFO;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MEMBER_DETAIL_MEMBER_ADDRESS_INFO;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MEMBER_DETAIL_BRANCH_INFO_LIST;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MEMBER_DETAIL_IGNORED_LIST_TAG;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MEMBER_DETAIL_BRANCH_INFO;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MEMBER_DETAIL_ADDRESS_INFO;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MEMBER_DETAIL_ADDRESS;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MEMBER_DETAIL_CITY_CODE;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MEMBER_DETAIL_CONTACT_INFO;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MEMBER_DETAIL_PHONE;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MEMBER_DETAIL_EMAIL;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.*;

import java.util.ArrayList;
import java.util.HashMap;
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
import tr.com.mkk.mks.rest.api.v1.ttd.turib.model.AdressInfo;
import tr.com.mkk.mks.rest.api.v1.ttd.turib.model.BranchCapacity;
import tr.com.mkk.mks.rest.api.v1.ttd.turib.model.BranchInfo;
import tr.com.mkk.mks.rest.api.v1.ttd.turib.model.BranchSubCapacity;
import tr.com.mkk.mks.rest.api.v1.ttd.turib.model.ContactInfo;
import tr.com.mkk.mks.rest.api.v1.ttd.turib.model.LicenceInfo;
import tr.com.mkk.mks.rest.api.v1.ttd.turib.model.MemberAdressInfo;
import tr.com.mkk.mks.rest.api.v1.ttd.turib.model.MemberContactInfo;
import tr.com.mkk.mks.rest.api.v1.ttd.turib.model.MemberDetailsRequest;
import tr.com.mkk.mks.rest.api.v1.ttd.turib.model.MemberDetailsResponse;
import tr.com.mkk.mks.rest.api.v1.ttd.turib.model.WarehouseInfo;

@Path("ttd/common")
public class MemberDetailsApi {

	@SuppressWarnings("unchecked")
	@POST
	@Path("/member-details")
	@Consumes(MediaType.APPLICATION_JSON)
	@Produces(MediaType.APPLICATION_JSON)
	@Operation(summary = "Get Member Details", description = "TURIB Üye Detay Bilgileri Servisi", tags = { "TTD" })
	@ApiResponses(value = {
	@ApiResponse(responseCode = "200", description = "Successfully retrieved the response", content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = MemberDetailsResponse.class))),
	@ApiResponse(responseCode = "400", description = "Bad Request", content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = GenericError.class))),
	@ApiResponse(responseCode = "500", description = "Error", content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = MkkFaultResponse.class))) })
	public @Valid @NotNull Response memberDetails(@Valid @NotNull @Parameter(in = ParameterIn.DEFAULT, description = "", required = true) MemberDetailsRequest message) {
		Response response = null;
		ResponseHeader responseHeader = new ResponseHeader();
		MemberDetailsResponse memberDetailsResponse = new MemberDetailsResponse();
		try {
			String requestMessage = new Gson().toJson(message);
			SP messageSP = ApiUtil.createMessage(message.getRequestHeader(), responseHeader, requestMessage, ApiType.GET_MEMBER_DETAILS_API);

			SP spin = new SP(messageSP);
			spin.setServiceName(MksServiceEnum.OI_ELUS_TURIB_WAREHOUSE_BRANCH_INFO);

			spin.put(PARAM_KEY_MEMBER_CODE, message.getMemberCode());
			spin.put(PARAM_KEY_MEMBER_TYPE_CODE, message.getMemberTypeCode());
			spin.put(PARAM_KEY_LICENCE_NUMBER, message.getLicenceNumber());

			SP spout = ServiceExecuter.executeOIInNewTx(spin);
			memberDetailsResponse.setResponseHeader(responseHeader);
			memberDetailsResponse.setResponse(ApiUtil.getResponseType(null));

			if (spout.existsKey(MEMBER_DETAIL_WAREHOUSE_INFO)) {

				ArrayList<Object> resultList = spout.getAsObject(MEMBER_DETAIL_WAREHOUSE_INFO, ArrayList.class);

				List<WarehouseInfo> warehouseInfos = new ArrayList<WarehouseInfo>();
				for (int i = 0; i < resultList.size(); i++) {
					HashMap<String, Object> row = (HashMap<String, Object>) resultList.get(i);
					WarehouseInfo warehouseInfo = new WarehouseInfo();

					warehouseInfo.setMemberCode(row.get(QUERY_PARAM_MEMBER_CODE).toString());
					warehouseInfo.setMemberTitle(row.get(QUERY_PARAM_MEMBER_TITLE).toString());

					// memberContactInfo
					MemberContactInfo memberContactInfoItem = new MemberContactInfo();
					ArrayList<HashMap<String, String>> memberContactInfo = (ArrayList<HashMap<String, String>>) row.get(MEMBER_DETAIL_MEMBER_CONTACT_INFO);

					memberContactInfoItem.setMemberEmail(memberContactInfo.get(0).get(QUERY_PARAM_MEMBER_EMAIL));
					memberContactInfoItem.setMemberPhone(memberContactInfo.get(0).get(QUERY_PARAM_MEMBER_PHONE));
					warehouseInfo.setMemberContactInfo(memberContactInfoItem);

					// memberAddressInfo
					MemberAdressInfo memberAdressInfoItem = new MemberAdressInfo();
					ArrayList<HashMap<String, String>> memberAddressInfo = (ArrayList<HashMap<String, String>>) row.get(MEMBER_DETAIL_MEMBER_ADDRESS_INFO);

					memberAdressInfoItem.setMemberAddress(memberAddressInfo.get(0).get(QUERY_PARAM_MEMBER_ADDRESS));
					memberAdressInfoItem.setMemberAddressDistrict(memberAddressInfo.get(0).get(QUERY_PARAM_MEMBER_ADDRESS_DISTRICT));
					memberAdressInfoItem.setMemberAddressCity(memberAddressInfo.get(0).get(QUERY_PARAM_MEMBER_ADDRESS_CITY));
					warehouseInfo.setMemberAdressInfo(memberAdressInfoItem);

					// licenceInfo
					LicenceInfo licenceInfoItem = new LicenceInfo();
					ArrayList<HashMap<String, String>> licenceInfo = (ArrayList<HashMap<String, String>>) row.get(MEMBER_DETAIL_LICENCE_INFO);

					licenceInfoItem.setLicenceStartDate(licenceInfo.get(0).get(QUERY_PARAM_LICENCE_START_DATE));
					licenceInfoItem.setLicenceEndDate(licenceInfo.get(0).get(QUERY_PARAM_LICENCE_END_DATE));
					licenceInfoItem.setSecurityTypeCode(licenceInfo.get(0).get(QUERY_PARAM_SECURITY_TYPE_CODE));
					licenceInfoItem.setTotalCapacity(licenceInfo.get(0).get(QUERY_PARAM_TOTAL_CAPACITY));
					licenceInfoItem.setLicenceNumber(licenceInfo.get(0).get(QUERY_PARAM_LICENCE_NUMBER));
					warehouseInfo.setLicenceInfo(licenceInfoItem);

					warehouseInfo.setMemberStatus(row.get(QUERY_PARAM_MEMBER_STATUS).toString());
					warehouseInfo.setMemberType(row.get(QUERY_PARAM_MEMBER_TYPE).toString());

					ArrayList<Object> branchInfoListRaw = (ArrayList<Object>) row.get(MEMBER_DETAIL_BRANCH_INFO_LIST);

					List<BranchInfo> branchInfos = new ArrayList<BranchInfo>();

					for (int j = 0; j < branchInfoListRaw.size(); j++) {
						HashMap<String, Object> branchMap = (HashMap<String, Object>) branchInfoListRaw.get(j);

						ArrayList<HashMap<String, Object>> ignoredList = (ArrayList<HashMap<String, Object>>) branchMap.get(MEMBER_DETAIL_IGNORED_LIST_TAG);

						for (int a = 0; a < ignoredList.size(); a++) {
							HashMap<String, Object> ignoredItem = ignoredList.get(a);
							ArrayList<HashMap<String, Object>> branchList = (ArrayList<HashMap<String, Object>>) ignoredItem.get(MEMBER_DETAIL_BRANCH_INFO);

							//branchInfo
							if (branchList != null) {
								for (HashMap<String, Object> branch : branchList) {
									BranchInfo branchInfo = new BranchInfo();
									branchInfo.setBranchCode(branch.get(QUERY_PARAM_BRANCH_CODE).toString());
									branchInfo.setMinistryBranchCode(branch.get(QUERY_PARAM_MINISTRY_BRANCH_CODE).toString());
									branchInfo.setBranchTitle(branch.get(QUERY_PARAM_BRANCH_TITLE).toString());
									branchInfo.setBranchInspectorTitle(branch.get(QUERY_PARAM_BRANCH_INSPECTOR_TITLE).toString());
									branchInfo.setBranchAuthUser(branch.get(QUERY_PARAM_BRANCH_AUTH_USER).toString());
									branchInfo.setBranchStatus(branch.get(QUERY_PARAM_BRANCH_STATUS).toString());
									branchInfo.setBranchInspector(branch.get(QUERY_PARAM_BRANCH_INSPECTOR).toString());
									branchInfo.setBranchCapacity(branch.get(QUERY_PARAM_BRANCH_CAPACITY).toString());
									branchInfo.setTvsCode(branch.get(QUERY_PARAM_TVS_CODE).toString());

									// adresInfo
									Object addressObj = branch.get(MEMBER_DETAIL_ADDRESS_INFO);

									if (addressObj instanceof ArrayList) {

										ArrayList<HashMap<String, String>> addressList = (ArrayList<HashMap<String, String>>) addressObj;
										HashMap<String, String> address = addressList.get(0);
										AdressInfo addressInfo = new AdressInfo();
										addressInfo.setCountyCode(address.get(MEMBER_DETAIL_COUNTY_CODE));
										addressInfo.setAddress(address.get(MEMBER_DETAIL_ADDRESS));
										addressInfo.setCityCode(address.get(MEMBER_DETAIL_CITY_CODE));
										branchInfo.setAdressInfo(addressInfo);
									}

									// contactInfo
									Object contactObj = branch.get(MEMBER_DETAIL_CONTACT_INFO);
									if (contactObj instanceof ArrayList) {
										ArrayList<HashMap<String, String>> contactList = (ArrayList<HashMap<String, String>>) contactObj;
										if (!contactList.isEmpty()) {
											HashMap<String, String> contact = contactList.get(0);
											ContactInfo contactInfo = new ContactInfo();
											contactInfo.setPhone(contact.get(MEMBER_DETAIL_PHONE));
											contactInfo.setEmail(contact.get(MEMBER_DETAIL_EMAIL));
											branchInfo.setContactInfo(contactInfo);
										}
									}

									// branchCapacityList
									Object branchCapacityListObj = branch.get(QUERY_PARAM_BRANCH_CAPACITY_LIST);
									ArrayList<HashMap<String, String>> branchCapacityList = (ArrayList<HashMap<String, String>>) branchCapacityListObj;

									List<BranchCapacity> branchCapacities = new ArrayList<BranchCapacity>();
									if (branchCapacityList != null) {
										for (HashMap<String, String> branchCapacityInfo : branchCapacityList) {

											Object branchCapacityInfoObj = branchCapacityInfo.get(QUERY_PARAM_BRANCH_CAPACITY_INFO);
											ArrayList<HashMap<String, String>> branchCapInfoList = (ArrayList<HashMap<String, String>>) branchCapacityInfoObj;

											//branchCapacity
											if (branchCapInfoList != null) {
												for (HashMap<String, String> branchCapInfo : branchCapInfoList) {
													BranchCapacity branchCapacity = new BranchCapacity();

													branchCapacity.setSecurityType(branchCapInfo.get(QUERY_PARAM_SECURITY_TYPE_CODE));
													branchCapacity.setSecurityTypeDesc(branchCapInfo.get(QUERY_PARAM_SECURITY_TYPE_DESC));
													branchCapacity.setBranchSecurityCapacity(branchCapInfo.get(QUERY_PARAM_BRANCH_SECURITY_CAPACITY));

													Object branchSubCapacityListObj = branchCapInfo.get(QUERY_PARAM_BRANCH_SUB_CAPACITY_LIST);
													ArrayList<HashMap<String, String>> branchSubCapacityList = (ArrayList<HashMap<String, String>>) branchSubCapacityListObj;
													// branchSubCapacityList for içinde burda dönecek
													List<BranchSubCapacity> branchSubCapacities = new ArrayList<BranchSubCapacity>();

													if (branchSubCapacityList != null) {
														for (HashMap<String, String> branchSubCapacityInfo : branchSubCapacityList) {

															Object branchSubCapacityInfoObj = branchSubCapacityInfo.get(QUERY_PARAM_BRANCH_SUB_CAPACITY_INFO);
															ArrayList<HashMap<String, String>> branchSubCapInfoList = (ArrayList<HashMap<String, String>>) branchSubCapacityInfoObj;

															//branchSubCapacity
															if (branchSubCapInfoList != null) {
																for (HashMap<String, String> branchSubCapInfo : branchSubCapInfoList) {
																	BranchSubCapacity branchSubCapacity = new BranchSubCapacity();
																	branchSubCapacity.setCapacity(branchSubCapInfo.get(QUERY_PARAM_CAPACITY));
																	branchSubCapacity.setEcommodityType(branchSubCapInfo.get(QUERY_PARAM_ECOMMODITY_TYPE));
																	branchSubCapacity.setEcommodityUnit(branchSubCapInfo.get(QUERY_PARAM_ECOMMODITY_UNIT));
																	branchSubCapacities.add(branchSubCapacity);
																}
															}
														}
													}
													branchCapacity.setBranchSubCapacityList(branchSubCapacities);
													branchCapacities.add(branchCapacity);
												}
											}
										}
										branchInfo.setBranchCapacityList(branchCapacities);
									}
									branchInfos.add(branchInfo);
								}
							}
							warehouseInfo.setBranchInfoList(branchInfos);
						}
					}
					warehouseInfos.add(warehouseInfo);
				}
				memberDetailsResponse.setWarehouseInfoList(warehouseInfos);
			}
			response = Response.ok().entity(memberDetailsResponse).build();
		} catch (KSPException e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			MkkResponse mkkResponse = ApiUtil.getMkkResponse(responseHeader, e);
			response = Response.ok().entity(mkkResponse).build();
		} catch (Exception e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			MkkFaultResponse fault = ApiUtil.getMkkFaultResponse(responseHeader, e);
			response = Response.serverError().entity(fault).build();
		} finally {
			ApiUtil.updateMessage(responseHeader.getMessageId(), responseHeader.getSenderReference(), response,	ApiType.GET_MEMBER_DETAILS_API);
		}
		return response;
	}
}