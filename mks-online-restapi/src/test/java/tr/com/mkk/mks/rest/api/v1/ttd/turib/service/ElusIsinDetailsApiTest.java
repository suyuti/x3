package tr.com.mkk.mks.rest.api.v1.ttd.turib.service;

import static org.junit.Assert.assertEquals;

import java.util.UUID;

import org.junit.Before;
import org.junit.Test;

import io.restassured.response.Response;
import tr.com.mkk.mks.rest.api.util.ApiTestBase;
import tr.com.mkk.mks.rest.api.v1.model.RequestHeader;
import tr.com.mkk.mks.rest.api.v1.ttd.turib.model.ElusIsinDetailsRequest;
import tr.com.mkk.mks.rest.api.v1.ttd.turib.model.ElusIsinDetailsResponse;

public class ElusIsinDetailsApiTest {

	private static final String BASE_URL = "http://127.0.0.1:7001/api/v1";
	private static final String END_POINT = "/ttd/turib/elus-isin-details";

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

			ElusIsinDetailsRequest elusIsinDetailsRequest = new ElusIsinDetailsRequest();
			elusIsinDetailsRequest.setRequestHeader(header);
			elusIsinDetailsRequest.setCreationDate("20250818");
			elusIsinDetailsRequest.setLdMbrId("TRBKKLD");
			elusIsinDetailsRequest.setSecTypeCode("ARP");
			elusIsinDetailsRequest.setOnlyHasBalance("Y");

			Response response = ApiTestBase.sendPostRequest(END_POINT, elusIsinDetailsRequest);

			ApiTestBase.logResponse(response);

			assertEquals(200, response.getStatusCode());
			assertEquals("0000", response.as(ElusIsinDetailsResponse.class).getResponse().getResponseCode());

		} catch (Exception e) {
			throw new AssertionError("Test Başarılı Oldu : " + e.getMessage(), e);
		}

	}

	@Test
	public void test2() {
		try {

			RequestHeader header = new RequestHeader();

			header.setSenderReference(UUID.randomUUID().toString());
			header.setSenderMember("ACA");
			header.setSender("ACA991");

			ElusIsinDetailsRequest elusIsinDetailsRequest = new ElusIsinDetailsRequest();
			elusIsinDetailsRequest.setRequestHeader(header);
			// getElusIsinDetailsRequest.setCreationDate("20250818");
			// getElusIsinDetailsRequest.setLdMbrId("TRBKKLD");
			// getElusIsinDetailsRequest.setSecTypeCode("ARP");
			elusIsinDetailsRequest.setOnlyHasBalance("");

			Response response = ApiTestBase.sendPostRequest(END_POINT, elusIsinDetailsRequest);

			ApiTestBase.logResponse(response);

			assertEquals(400, response.getStatusCode());

		} catch (Exception e) {
			throw new AssertionError("Test Başarısız Oldu : " + e.getMessage(), e);
		}
	}
}
