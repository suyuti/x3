package tr.com.mkk.mks.rest.api.v1.ds.service;

import static org.junit.Assert.assertEquals;

import java.util.UUID;

import org.junit.Before;
import org.junit.Test;

import io.restassured.response.Response;
import tr.com.mkk.mks.rest.api.util.ApiTestBase;
import tr.com.mkk.mks.rest.api.v1.ds.model.GetPysclDelRequest;
import tr.com.mkk.mks.rest.api.v1.ds.model.GetPysclDelRequestResponse;
import tr.com.mkk.mks.rest.api.v1.model.RequestHeader;

public class GetPysclDelRequestApiTest {

	private static final String BASE_URL = "http://127.0.0.1:7001/api/v1";
	private static final String END_POINT = "/ds/get-pyscl-del-request";

	@Before
	public void setUp() {
		ApiTestBase.setBaseUrl(BASE_URL);
	}

	@Test
	public void test1() {
		try {

			GetPysclDelRequest request = new GetPysclDelRequest();
			RequestHeader header = new RequestHeader();
			header.setSenderReference(UUID.randomUUID().toString());
			header.setSenderMember("TRBRSLD");
			header.setSender("TRBRSLD991");
			request.setRequestHeader(header);
			request.setRequestDate("20230516");
			request.setRequestStat("ON");

			Response response = ApiTestBase.sendPostRequest(END_POINT, request);

			// Yanıtı Logla
			ApiTestBase.logResponse(response);

			assertEquals(200, response.getStatusCode());
			assertEquals("RP007", response.as(GetPysclDelRequestResponse.class).getResponse().getResponseCode());

		} catch (Exception e) {
			throw new AssertionError("Test Başarız Oldu : " + e.getMessage(), e);
		}
	}

	@Test
	public void test2() {
		try {

			GetPysclDelRequest request = new GetPysclDelRequest();
			RequestHeader header = new RequestHeader();
			header.setSenderReference(UUID.randomUUID().toString());
			header.setSenderMember("TRBRSLD");
			header.setSender("TRBRSLD991");
			request.setRequestHeader(header);

			Response response = ApiTestBase.sendPostRequest(END_POINT, request);

			// Yanıtı Logla
			ApiTestBase.logResponse(response);

			assertEquals(400, response.getStatusCode());

		} catch (Exception e) {
			throw new AssertionError(" Test Başarız Oldu : " + e.getMessage(), e);
		}
	}
}
