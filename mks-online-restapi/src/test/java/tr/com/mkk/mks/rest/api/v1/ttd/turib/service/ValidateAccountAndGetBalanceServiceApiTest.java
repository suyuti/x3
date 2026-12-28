package tr.com.mkk.mks.rest.api.v1.ttd.turib.service;

import static org.junit.Assert.assertEquals;

import java.util.UUID;

import org.junit.Before;
import org.junit.Test;

import io.restassured.response.Response;
import tr.com.mkk.mks.rest.api.util.ApiTestBase;
import tr.com.mkk.mks.rest.api.v1.model.MkkResponse;
import tr.com.mkk.mks.rest.api.v1.model.RequestHeader;
import tr.com.mkk.mks.rest.api.v1.ttd.turib.model.ValAccAndGetBalInfo;
import tr.com.mkk.mks.rest.api.v1.ttd.turib.model.ValidateAccountAndGetBalanceRequest;
public class ValidateAccountAndGetBalanceServiceApiTest {
	private static final String BASE_URL = "http://127.0.0.1:7001/api/v1/";
	private static final String END_POINT = "/ttd/turib/validate-account-and-get-balance";

	@Before
	public void setUp() {
		ApiTestBase.setBaseUrl(BASE_URL);
	}

	//Status Code : 200
	@Test
	public void test1() {
		try {

			RequestHeader header = new RequestHeader();

			header.setSenderReference(UUID.randomUUID().toString());
			header.setSenderMember("TIB");
			header.setSender("TIB991");

			ValidateAccountAndGetBalanceRequest validateAccountAndGetBalanceRequest = new ValidateAccountAndGetBalanceRequest();	
			ValAccAndGetBalInfo info = new ValAccAndGetBalInfo();

			validateAccountAndGetBalanceRequest.setRequestHeader(header);
			info.setMemberCode("MKK");
			info.setIsin("TRMVK4WWWWW6");
			info.setAccountNo("18110R6ACA38831");
			info.setAddDefCode("A");
			info.setMarket("S");
			validateAccountAndGetBalanceRequest.setValAccAndGetBalInfo(info);

			Response response = ApiTestBase.sendPostRequest(END_POINT, validateAccountAndGetBalanceRequest);

			ApiTestBase.logResponse(response);

			assertEquals(200, response.getStatusCode());
			assertEquals("US210", response.as(MkkResponse.class).getResponseCode());

		} catch (Exception e) {
			throw new AssertionError("Test Başarız Oldu : " + e.getMessage(), e);
		}
	}
	
	// Status Code : 400
		@Test
		public void test2() {
			try {

				RequestHeader header = new RequestHeader();

				header.setSenderReference(UUID.randomUUID().toString());
				header.setSenderMember("TIB");
				header.setSender("TIB991");

				ValidateAccountAndGetBalanceRequest validateAccountAndGetBalanceRequest = new ValidateAccountAndGetBalanceRequest();
				
				ValAccAndGetBalInfo info = new ValAccAndGetBalInfo();

				validateAccountAndGetBalanceRequest.setRequestHeader(header);
				info.setMemberCode("MKK");
				info.setIsin("TRVK4WWWsWW6");
				info.setAccountNo("18110R6ACA38831");
				info.setAddDefCode("A");
				info.setMarket("S");
				validateAccountAndGetBalanceRequest.setValAccAndGetBalInfo(info);

				Response response = ApiTestBase.sendPostRequest(END_POINT, validateAccountAndGetBalanceRequest);

				ApiTestBase.logResponse(response);
				assertEquals(400, response.getStatusCode());

			} catch (Exception e) {
				throw new AssertionError("Test Başarız Oldu : " + e.getMessage(), e);
			}
		}

}
