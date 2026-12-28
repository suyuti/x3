package tr.com.mkk.mks.rest.api.v1.th;

import static org.junit.Assert.assertEquals;

import java.util.UUID;

import org.junit.Before;
import org.junit.Test;

import io.restassured.response.Response;
import tr.com.mkk.mks.rest.api.util.ApiTestBase;
import tr.com.mkk.mks.rest.api.v1.model.MkkResponse;
import tr.com.mkk.mks.rest.api.v1.model.RequestHeader;
import tr.com.mkk.mks.rest.api.v1.th.model.UpdateCancelProxyRequest;

public class UpdateCancelProxyApiTest {

	private static final String BASE_URL = "http://127.0.0.1:7001/api/v1";
	private static final String END_POINT = "/th/update-cancel-proxy";

	@Before
	public void setUp() {
		ApiTestBase.setBaseUrl(BASE_URL);
	}

	// Status Code : 200
	@Test
	public void test1() {
		try {

			RequestHeader header = new RequestHeader();

			header.setSenderReference(UUID.randomUUID().toString());
			header.setSenderMember("TIB");
			header.setSender("TIB991");

			UpdateCancelProxyRequest updateCancelProxyRequest = new UpdateCancelProxyRequest();

			updateCancelProxyRequest.setRequestHeader(header);
			updateCancelProxyRequest.setMemberCode("TIB");
			updateCancelProxyRequest.setAccountNumber("ZVAV4");
			updateCancelProxyRequest.setProcessType("U");
			updateCancelProxyRequest.setProxyExpiryDate("20250505");
			updateCancelProxyRequest.setProxyStartDate("20250505");
			updateCancelProxyRequest.setNewProxyReasonAccountOpening("20250404");
			updateCancelProxyRequest.setNewProxyReasonTrade("20250404");
			updateCancelProxyRequest.setNewProxyReasonOther("20250404");
			updateCancelProxyRequest.setNewProxyStartDate("20250404");
			updateCancelProxyRequest.setNewProxyExpiryDate("20250404");
			updateCancelProxyRequest.setProxyExplanation("açıklama");
			updateCancelProxyRequest.setProxyRegistryNumber("12345678");
			Response response = ApiTestBase.sendPostRequest(END_POINT, updateCancelProxyRequest);

			ApiTestBase.logResponse(response);

			assertEquals(200, response.getStatusCode());
			assertEquals("TM984", response.as(MkkResponse.class).getResponseCode());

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

			UpdateCancelProxyRequest updateCancelProxyRequest = new UpdateCancelProxyRequest();

			updateCancelProxyRequest.setRequestHeader(header);
			updateCancelProxyRequest.setMemberCode("TIB");
			updateCancelProxyRequest.setAccountNumber("ZVAV4");
			// updateCancelProxyRequest.setProcessType("U");
			updateCancelProxyRequest.setProxyExpiryDate("20250505");
			updateCancelProxyRequest.setProxyStartDate("20250505");
			updateCancelProxyRequest.setNewProxyReasonAccountOpening("20250404");
			updateCancelProxyRequest.setNewProxyReasonTrade("20250404");
			updateCancelProxyRequest.setNewProxyReasonOther("20250404");
			updateCancelProxyRequest.setNewProxyStartDate("20250404");
			updateCancelProxyRequest.setNewProxyExpiryDate("20250404");
			updateCancelProxyRequest.setProxyExplanation("açıklama");
			updateCancelProxyRequest.setProxyRegistryNumber("12345678");
			Response response = ApiTestBase.sendPostRequest(END_POINT, updateCancelProxyRequest);

			ApiTestBase.logResponse(response);
			assertEquals(400, response.getStatusCode());

		} catch (Exception e) {
			throw new AssertionError("Test Başarız Oldu : " + e.getMessage(), e);
		}
	}

}
