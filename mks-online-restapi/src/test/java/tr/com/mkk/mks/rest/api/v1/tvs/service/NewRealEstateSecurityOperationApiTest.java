package tr.com.mkk.mks.rest.api.v1.tvs.service;

import static org.junit.Assert.assertEquals;

import java.util.UUID;

import org.junit.Before;
import org.junit.Test;

import io.restassured.response.Response;
import tr.com.mkk.mks.rest.api.util.ApiTestBase;
import tr.com.mkk.mks.rest.api.v1.model.MkkResponse;
import tr.com.mkk.mks.rest.api.v1.model.RequestHeader;
import tr.com.mkk.mks.rest.api.v1.ttd.tvs.model.NewRealEstateSecurityOperationRequest;
import tr.com.mkk.mks.rest.api.v1.tvs.model.RealEstateSecurity;

public class NewRealEstateSecurityOperationApiTest {

	private static final String BASE_URL = "http://127.0.0.1:7001/api/v1";
	private static final String END_POINT = "/tvs/new-real-estate-security";

	@Before
	public void setUp() {
		ApiTestBase.setBaseUrl(BASE_URL);
	}

	@Test
	public void test1() {
		try {

			RequestHeader header = new RequestHeader();

			header.setSenderReference(UUID.randomUUID().toString());
			header.setSenderMember("ACA");
			header.setSender("ACA991");

			NewRealEstateSecurityOperationRequest newRealEstateSecurityOperationRequest = new NewRealEstateSecurityOperationRequest();
			RealEstateSecurity realEstateSecurityList = new RealEstateSecurity();
			newRealEstateSecurityOperationRequest.setRequestHeader(header);
			realEstateSecurityList.setProcessType("I");
			realEstateSecurityList.setAccountNumber("66016");
			realEstateSecurityList.setSubAccCode("SERB");
			realEstateSecurityList.setMic("XIST");
			realEstateSecurityList.setIsin("TRMEMIN12345");
			realEstateSecurityList.setIsinDesc("122345678941");
			realEstateSecurityList.setaddDefCode("A");
			realEstateSecurityList.setAmount("10");
			newRealEstateSecurityOperationRequest.setRealEstateSecurityList(realEstateSecurityList);
			
			Response response = ApiTestBase.sendPostRequest(END_POINT, newRealEstateSecurityOperationRequest);

			ApiTestBase.logResponse(response);

			assertEquals(200, response.getStatusCode());
			assertEquals("0000", response.as(MkkResponse.class).getResponseCode()); 
			
		} catch (Exception e) {
			throw new AssertionError("Test Başarılı Oldu : " + e.getMessage(), e);
		}

	}

	// Status Code : 400
		@Test
		public void test2() {
			try {

				RequestHeader header = new RequestHeader();

				header.setSenderReference(UUID.randomUUID().toString());
				header.setSenderMember("ACA");
				header.setSender("ACA991");

				NewRealEstateSecurityOperationRequest newRealEstateSecurityOperationRequest = new NewRealEstateSecurityOperationRequest();
				RealEstateSecurity realEstateSecurityList = new RealEstateSecurity();
				newRealEstateSecurityOperationRequest.setRequestHeader(header);
				realEstateSecurityList.setProcessType("ON");
				realEstateSecurityList.setAccountNumber("66016");
				realEstateSecurityList.setSubAccCode("SERB");
				//realEstateSecurityList.setMic("XIST");
				realEstateSecurityList.setIsin("TRMEMIN12345");
				realEstateSecurityList.setIsinDesc("122345678941");
				realEstateSecurityList.setaddDefCode("A");
				realEstateSecurityList.setAmount("10");
				newRealEstateSecurityOperationRequest.setRealEstateSecurityList(realEstateSecurityList);
				
				Response response = ApiTestBase.sendPostRequest(END_POINT, newRealEstateSecurityOperationRequest);

				ApiTestBase.logResponse(response);
				
				assertEquals(400, response.getStatusCode());
				
			} catch (Exception e) {
				throw new AssertionError("Test Başarısız Oldu : " + e.getMessage(), e);
			}
		}
		 
}
